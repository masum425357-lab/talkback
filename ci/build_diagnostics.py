#!/usr/bin/env python3
import json
import os
import re
from datetime import datetime, timezone
from urllib import error, request

REPO = os.environ["GITHUB_REPOSITORY"]
TOKEN = os.environ["GH_TOKEN"]
API = "https://api.github.com"
WF = "build-release.yml"


def api(path, soft=False):
    req = request.Request(API + path, headers={
        "Authorization": f"Bearer {TOKEN}",
        "Accept": "application/vnd.github+json",
        "X-GitHub-Api-Version": "2022-11-28",
        "User-Agent": "build-diagnostics",
    })
    try:
        with request.urlopen(req, timeout=30) as response:
            return json.load(response)
    except error.HTTPError as exc:
        body = exc.read().decode("utf-8", "replace")[:200]
        if soft:
            return {"_error": f"HTTP {exc.code}: {body}"}
        raise


def short(sha):
    return (sha or "none")[:7]


def read_status():
    if not os.path.exists("build-status.md"):
        return "", "", ""
    text = open("build-status.md", encoding="utf-8").read()
    commit = re.search(r"\|\s*Commit\s*\|\s*`([0-9a-f]{40})`", text)
    state = re.search(r"\|\s*State\s*\|\s*([^|]+)", text)
    run = re.search(r"\|\s*Run\s*\|\s*(https://[^\s|]+)", text)
    return (
        commit.group(1) if commit else "",
        state.group(1).strip() if state else "",
        run.group(1) if run else "",
    )


repo = api(f"/repos/{REPO}", True)
branch = repo.get("default_branch", "master") if isinstance(repo, dict) else "master"
commit = api(f"/repos/{REPO}/commits/{branch}", True)
sha = commit.get("sha", "") if isinstance(commit, dict) else ""
message = ((commit.get("commit") or {}).get("message") or "").splitlines()[0] if sha else ""
author = ((commit.get("author") or {}).get("login") or (commit.get("commit") or {}).get("author", {}).get("name") or "unknown") if sha else "unknown"
committer = ((commit.get("committer") or {}).get("login") or (commit.get("commit") or {}).get("committer", {}).get("name") or "unknown") if sha else "unknown"
commit_time = (commit.get("commit", {}).get("committer", {}).get("date") if sha else None)
files = [item.get("filename", "") for item in commit.get("files", [])] if sha else []

built, state, status_run = read_status()
runs_response = api(f"/actions/workflows/{WF}/runs?per_page=100", True)
runs = runs_response.get("workflow_runs", []) if isinstance(runs_response, dict) else []
runs_sha = [run for run in runs if run.get("head_sha") == sha]
workflow = api(f"/actions/workflows/{WF}", True)
workflow_state = workflow.get("state", "unknown") if isinstance(workflow, dict) and "_error" not in workflow else "unknown"
permissions = api(f"/repos/{REPO}/actions/permissions", True)
actions_enabled = permissions.get("enabled") if isinstance(permissions, dict) and "_error" not in permissions else None

active_states = {"queued", "in_progress", "waiting", "pending", "requested"}
failed_states = {"failure", "timed_out", "cancelled", "action_required", "startup_failure"}
active = next((run for run in runs_sha if run.get("status") in active_states), None)
failed = next((run for run in runs_sha if run.get("conclusion") in failed_states), None)
success = next((run for run in runs_sha if run.get("conclusion") == "success"), None)
bot = any("github-actions" in str(name).lower() or "41898282" in str(name) for name in (author, committer))
skip_ci = bool(re.search(r"\[(skip ci|ci skip|no ci)\]", message, re.I))
auto_prefixes = ("build-status.md", "build-health.md", "build-diagnostics.md", "tts-part-")
auto_only = bool(files) and all(any(name == prefix or name.startswith(prefix) for prefix in auto_prefixes) for name in files)


def failed_step(run_id):
    data = api(f"/actions/runs/{run_id}/jobs?per_page=100", True)
    for job in data.get("jobs", []) if isinstance(data, dict) else []:
        if job.get("conclusion") in failed_states:
            for step in job.get("steps", []):
                if step.get("conclusion") in failed_states:
                    return job.get("name", "job"), step.get("name", "step")
            return job.get("name", "job"), "unknown step"
    return None, None


if not sha:
    title = "Could not read the latest commit"
    reason = "The GitHub API did not return the latest commit for the default branch."
    fixes = ["Check that Actions and the connector token can read repository contents."]
elif built == sha and state.lower() == "succeeded" and not active:
    title = "Healthy"
    reason = f"The build for `{short(sha)}` succeeded and `build-status.md` is current."
    fixes = ["No action needed."]
elif active:
    title = "Build is running"
    reason = f"The build for `{short(sha)}` is currently `{active.get('status')}`."
    fixes = [f"Wait for it: {active.get('html_url')}"]
elif failed:
    job, step = failed_step(failed.get("id"))
    title = "Build ran but failed"
    reason = f"The build for `{short(sha)}` finished as `{failed.get('conclusion')}`."
    if job:
        reason += f" It failed in `{job}` at `{step}`."
    fixes = [f"Open the log: {failed.get('html_url')}", "Fix the failing step, then run the workflow again."]
elif success and built != sha:
    title = "Build succeeded but the status is stale"
    reason = f"The build for `{short(sha)}` succeeded, but `build-status.md` still says `{short(built)}`."
    fixes = ["Check the push permission in `ci/status.sh`.", f"Successful run: {success.get('html_url')}"]
elif not runs_sha:
    if workflow_state in {"disabled_manually", "disabled_inactivity"}:
        title = "Workflow is disabled"
        reason = f"`{WF}` is `{workflow_state}`, so GitHub creates no new runs."
        fixes = ["Actions -> Build and release APK -> Enable workflow."]
    elif actions_enabled is False:
        title = "GitHub Actions is disabled"
        reason = "GitHub Actions is turned off for this repository."
        fixes = ["Settings -> Actions -> General -> Allow all actions."]
    elif skip_ci:
        title = "Build skipped by commit message"
        reason = f"The commit message contains a skip-CI annotation, so the push did not start a build."
        fixes = ["Run Actions -> Build and release APK -> Run workflow manually if needed."]
    elif bot and auto_only:
        title = "No build needed"
        reason = "The latest commit only changed automation or status files, not app code."
        fixes = ["This is expected. A new app-code commit will start a build."]
    elif bot:
        title = "Bot push did not trigger a build"
        reason = f"Commit `{short(sha)}` was pushed by a bot or API token. Such pushes do not emit a new workflow run."
        fixes = ["Run Actions -> Build and release APK -> Run workflow -> master.", "For automatic builds, push with a fine-grained PAT or let the watchdog dispatch the build."]
    else:
        title = "No build run was created for this commit"
        reason = f"Commit `{short(sha)}` exists on `{branch}`, but no run of `{WF}` was created for it. This usually means the push came through the API or a token, or the push event did not match the workflow's branch/tag filters."
        fixes = ["Check that the commit is on `master` and the workflow is enabled.", "Run Actions -> Build and release APK -> Run workflow -> master.", "The watchdog will retry the dispatch on its next run."]
else:
    title = "Unexpected state"
    reason = f"Commit `{short(sha)}`, built commit `{short(built) or 'none'}`, workflow `{workflow_state}`."
    fixes = ["Run the build manually and inspect the log."]

lines = [
    "# Build trigger health",
    "",
    "| Field | Value |",
    "|---|---|",
    f"| Status | {title} |",
    f"| Latest commit | `{short(sha)}` |",
    f"| Last built commit | `{short(built) or 'none'}` |",
    f"| Commit author | `{author}` |",
    f"| Checked (UTC) | {datetime.now(timezone.utc).strftime('%Y-%m-%dT%H:%M:%SZ')} |",
    "",
    "## Root cause",
    "",
    reason,
    "",
    "## Diagnostic checklist",
    "",
    "| Check | Result | Evidence |",
    "|---|---|---|",
]
enabled_text = "unknown" if actions_enabled is None else ("yes" if actions_enabled else "no")
lines.append(f"| Actions enabled | {enabled_text} | workflow state: `{workflow_state}` |")
lines.append(f"| Run exists for this commit | {'yes' if runs_sha else 'no'} | {len(runs_sha)} run(s) |")
lines.append(f"| Commit only changes automation files | {'yes' if auto_only else 'no'} | {len(files)} changed file(s) |")
lines.append(f"| build-status is current | {'yes' if built == sha else 'no'} | built `{short(built) or 'none'}` |")
lines += ["", "## Commit details", ""]
lines.append(f"- Message: `{message or 'unknown'}`")
lines.append(f"- Author / committer: `{author}` / `{committer}`")
lines.append(f"- Commit time: `{commit_time or 'unknown'}`")
if files:
    lines.append("- Changed files: " + ", ".join(f"`{name}`" for name in files[:8]))
else:
    lines.append("- Changed files: unavailable from the API")
lines += ["", "## Recent build runs", "", "| Event | Commit | State | Started | Link |", "|---|---|---|---|---|"]
for run in runs[:5]:
    status = run.get("conclusion") or run.get("status") or "unknown"
    lines.append(f"| {run.get('event', '?')} | `{short(run.get('head_sha'))}` | {status} | {run.get('created_at', '?')} | [Open]({run.get('html_url', '')}) |")
if not runs:
    lines.append("| - | - | No runs | - | - |")
lines += ["", "## Fix", ""]
for index, fix in enumerate(fixes, 1):
    lines.append(f"{index}. {fix}")
lines += ["", "## Note", "", "This report is regenerated by the build watchdog and the scheduled health workflow.", ""]

open("build-health.md", "w", encoding="utf-8").write("\n".join(lines))
print(title)
