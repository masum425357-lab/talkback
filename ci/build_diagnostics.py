#!/usr/bin/env python3
import json, os, re
from datetime import datetime, timezone
from urllib import request, error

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
        with request.urlopen(req, timeout=30) as r:
            return json.load(r)
    except error.HTTPError as e:
        body = e.read().decode("utf-8", "replace")[:200]
        if soft:
            return {"_error": f"HTTP {e.code}: {body}"}
        raise


def dt(value):
    if not value:
        return None
    return datetime.fromisoformat(value.replace("Z", "+00:00"))


def age_min(value):
    d = dt(value)
    if not d:
        return None
    return int((datetime.now(timezone.utc) - d).total_seconds() // 60)


def short(sha):
    return (sha or "unknown")[:7]


def read_status():
    if not os.path.exists("build-status.md"):
        return "", "", ""
    text = open("build-status.md", encoding="utf-8").read()
    cm = re.search(r"\|\s*Commit\s*\|\s*`([0-9a-f]{40})`", text)
    sm = re.search(r"\|\s*State\s*\|\s*([^|]+)", text)
    rm = re.search(r"\|\s*Run\s*\|\s*(https://[^\s|]+)", text)
    return (cm.group(1) if cm else "", sm.group(1).strip() if sm else "", rm.group(1) if rm else "")


repo = api(f"/repos/{REPO}", True)
branch = repo.get("default_branch", "master") if isinstance(repo, dict) else "master"
commit = api(f"/repos/{REPO}/commits/{branch}", True)
sha = commit.get("sha", "") if isinstance(commit, dict) else ""
msg = ((commit.get("commit") or {}).get("message") or "").splitlines()[0] if sha else ""
author = ((commit.get("author") or {}).get("login") or (commit.get("commit") or {}).get("author", {}).get("name") or "unknown") if sha else "unknown"
committer = ((commit.get("committer") or {}).get("login") or (commit.get("commit") or {}).get("committer", {}).get("name") or "unknown") if sha else "unknown"
commit_time = (commit.get("commit", {}).get("committer", {}).get("date") if sha else None)
files = [f.get("filename", "") for f in commit.get("files", [])] if sha else []

built, state, status_run = read_status()

runs = api(f"/actions/workflows/{WF}/runs?per_page=30", True)
runs = runs.get("workflow_runs", []) if isinstance(runs, dict) else []
runs_sha = [r for r in runs if r.get("head_sha") == sha]
sched = api(f"/actions/workflows/{WF}/runs?event=schedule&per_page=10", True)
sched = sched.get("workflow_runs", []) if isinstance(sched, dict) else []
sched_sha = [r for r in sched if r.get("head_sha") == sha]
wf = api(f"/actions/workflows/{WF}", True)
wf_state = wf.get("state", "unknown") if isinstance(wf, dict) and "_error" not in wf else "unknown"
perms = api(f"/repos/{REPO}/actions/permissions", True)
actions_enabled = perms.get("enabled") if isinstance(perms, dict) and "_error" not in perms else None

active_states = {"queued", "in_progress", "waiting", "pending", "requested"}
fail_conclusions = {"failure", "timed_out", "cancelled", "action_required", "startup_failure"}
active = next((r for r in runs_sha if r.get("status") in active_states), None)
failed = next((r for r in runs_sha if r.get("conclusion") in fail_conclusions), None)
success = next((r for r in runs_sha if r.get("conclusion") == "success"), None)
bot_names = {str(author).lower(), str(committer).lower()}
bot = any("github-actions" in x or "41898282" in x for x in bot_names)
skip_ci = bool(re.search(r"\[(skip ci|ci skip|no ci)\]", msg, re.I))
auto_prefixes = ("build-status.md", "build-health.md", "tts-part-")
auto_only = bool(files) and all(any(f == p or f.startswith(p) for p in auto_prefixes) for f in files)
last_sched = sched[0] if sched else None
last_sched_age = age_min(last_sched.get("created_at")) if last_sched else None


def failed_step(run_id):
    data = api(f"/actions/runs/{run_id}/jobs?per_page=100", True)
    for job in data.get("jobs", []) if isinstance(data, dict) else []:
        if job.get("conclusion") in fail_conclusions:
            for step in job.get("steps", []):
                if step.get("conclusion") in fail_conclusions:
                    return job.get("name", "job"), step.get("name", "step")
            return job.get("name", "job"), "অজানা ধাপ"
    return None, None


if not sha:
    title = "কমিট পড়া যায়নি"
    reason = "GitHub API থেকে সর্বশেষ কমিট পাওয়া যায়নি।"
    fixes = ["Actions সক্রিয় আছে কিনা এবং টোকেনের অনুমতি ঠিক আছে কিনা দেখুন।"]
elif built == sha and state.lower() == "succeeded" and not active:
    title = "স্বাভাবিক"
    reason = f"সর্বশেষ কমিট `{short(sha)}`-এর বিল্ড সফল হয়েছে এবং `build-status.md` হালনাগাদ আছে।"
    fixes = ["কিছু করার দরকার নেই।"]
elif active:
    title = "বিল্ড চলছে"
    reason = f"সর্বশেষ কমিট `{short(sha)}`-এর জন্য বিল্ড এখন `{active.get('status')}` অবস্থায় আছে।"
    fixes = [f"অপেক্ষা করুন: {active.get('html_url')}"]
elif failed:
    job, step = failed_step(failed.get("id"))
    title = "বিল্ড শুরু হয়েছে, কিন্তু ব্যর্থ হয়েছে"
    reason = f"কমিট `{short(sha)}`-এর বিল্ড `{failed.get('conclusion')}` হয়েছে।"
    if job:
        reason += f" ব্যর্থ হয়েছে `{job}` জবের `{step}` ধাপে।"
    fixes = [f"লগ দেখুন: {failed.get('html_url')}", "ব্যর্থ ধাপ ঠিক করে Run workflow চালান।"]
elif success and built != sha:
    title = "বিল্ড সফল, কিন্তু স্ট্যাটাস পুরোনো"
    reason = f"কমিট `{short(sha)}`-এর বিল্ড সফল হয়েছে, কিন্তু `build-status.md`-এ এখনো `{short(built) or 'কোনো কমিট নেই'}` লেখা আছে।"
    fixes = ["`ci/status.sh`-এর push অনুমতি ও `contents: write` যাচাই করুন।", f"সফল রান: {success.get('html_url')}"]
elif not runs_sha:
    if wf_state in {"disabled_manually", "disabled_inactivity"}:
        title = "Workflow নিষ্ক্রিয়"
        reason = f"`{WF}` workflow-এর অবস্থা `{wf_state}`; তাই কোনো নতুন রান তৈরি হচ্ছে না।"
        fixes = ["Actions → Build and release APK → Enable workflow চাপুন।"]
    elif actions_enabled is False:
        title = "Actions বন্ধ"
        reason = "রিপোজিটরিতে GitHub Actions সম্পূর্ণ বন্ধ আছে।"
        fixes = ["Settings → Actions → General → Allow all actions চালু করুন।"]
    elif skip_ci:
        title = "Skip CI"
        reason = f"কমিট মেসেজে `[skip ci]` আছে, তাই push ইভেন্ট বিল্ড চালায়নি।"
        fixes = ["প্রয়োজনে Actions → Run workflow manually চালান।"]
    elif bot and auto_only:
        title = "বিল্ড দরকার নেই"
        reason = "সর্বশেষ কমিটটি শুধু স্ট্যাটাস/অটোমেশন ফাইল বদলেছে; অ্যাপ কোড বদলায়নি।"
        fixes = ["এটি প্রত্যাশিত; নতুন অ্যাপ কোড কমিট করলে বিল্ড হবে।"]
    elif bot:
        title = "Bot-এর push বিল্ড触发 করেনি"
        reason = f"সর্বশেষ কমিট `{short(sha)}` GitHub Actions bot বা API টোকেন দিয়ে push হয়েছে; এমন push `GITHUB_TOKEN` হলে workflow trigger হয় না।"
        fixes = ["Actions → Build and release APK → Run workflow → master চালান।", "স্বয়ংক্রিয় বিল্ডের জন্য fine-grained PAT দিয়ে push করুন।"]
    elif sched_sha:
        sr = sched_sha[0]
        if sr.get("conclusion") == "success":
            title = "Preflight বিল্ড বাদ দিয়েছে"
            reason = f"শিডিউল রান কমিট `{short(sha)}`-এ পৌঁছেছে, কিন্তু preflight `should_build=false` করেছে। সাধারণত `build-status.md`-এর Commit লাইন ভুল পার্স হলে এমন হয়।"
            fixes = ["`build-status.md`-এর Commit সারিতে ৪০ অক্ষরের SHA আছে কিনা দেখুন।", f"রান: {sr.get('html_url')}"]
        else:
            title = "শিডিউল রান ব্যর্থ"
            reason = f"শিডিউল ট্রিগার কমিট `{short(sha)}`-এ এসেছে, কিন্তু রান `{sr.get('conclusion')}` হয়েছে।"
            fixes = [f"লগ দেখুন: {sr.get('html_url')}"]
    elif last_sched and last_sched_age is not None and last_sched_age < 20:
        title = "শিডিউল সক্রিয়, এই কমিটির পালা এখনো আসেনি"
        reason = f"শেষ শিডিউল রান {last_sched_age} মিনিট আগে হয়েছে; GitHub-এর cron best-effort, তাই সর্বশেষ কমিটির জন্য রান এখনো তৈরি হয়নি।"
        fixes = ["কয়েক মিনিট অপেক্ষা করুন, অথবা এখনই Run workflow চালান।"]
    elif last_sched and last_sched_age is not None:
        title = "শিডিউল ট্রিগার চলছে না"
        reason = f"শেষ শিডিউল রান {last_sched_age} মিনিট আগে; ৫ মিনিটের cron এত দেরি করার কথা নয়। GitHub লোডে রান দেরি বা বাদ পড়তে পারে।"
        fixes = ["Run workflow manually চালান।", "ভবিষ্যতে নির্ভরযোগ্যতার জন্য PAT push বা external scheduler ব্যবহার করুন।"]
    elif not sched:
        title = "শিডিউল কখনো চলে না"
        reason = "`build-release.yml`-এর জন্য কোনো scheduled রান পাওয়া যায়নি; workflow-এর schedule trigger কাজ করছে না।"
        fixes = ["Actions → Build and release APK → Run workflow চালিয়ে যাচাই করুন।"]
    else:
        title = "Push ইভেন্ট Actions-এ পৌঁছায়নি"
        reason = f"কমিট `{short(sha)}`-এর জন্য কোনো push বা schedule রান নেই, যদিও workflow সক্রিয়।"
        fixes = ["Run workflow manually চালান।", "PAT দিয়ে push করুন; GITHUB_TOKEN push workflow trigger করে না।"]
else:
    title = "অস্পষ্ট অবস্থা"
    reason = f"কমিট `{short(sha)}`, বিল্ড স্ট্যাটাস `{short(built) or 'খালি'}`, workflow `{wf_state}`। নির্দিষ্ট কোনো কারণ শনাক্ত হয়নি।"
    fixes = ["Run workflow manually চালিয়ে লগ দেখুন।"]

lines = []
lines.append("# Build diagnosis")
lines.append("")
lines.append("| Field | Value |")
lines.append("|---|---|")
lines.append(f"| Status | {title} |")
lines.append(f"| Latest commit | `{short(sha)}` |")
lines.append(f"| Last built commit | `{short(built) or 'none'}` |")
lines.append(f"| Commit author | `{author}` |")
lines.append(f"| Checked (UTC) | {datetime.now(timezone.utc).strftime('%Y-%m-%dT%H:%M:%SZ')} |")
lines.append("")
lines.append("## রুট কারণ")
lines.append("")
lines.append(reason)
lines.append("")
lines.append("## ডায়াগনস্টিক চেকলিস্ট")
lines.append("")
lines.append("| Check | Result | Evidence |")
lines.append("|---|---|---|")
enabled_text = "unknown" if actions_enabled is None else ("yes" if actions_enabled else "no")
lines.append(f"| Actions সক্রিয় | {enabled_text} | workflow state: `{wf_state}` |")
lines.append(f"| এই কমিটির রান | {'yes' if runs_sha else 'no'} | {len(runs_sha)}টি রান |")
lines.append(f"| Push trigger পৌঁছেছে | {'yes' if runs_sha else 'no/inferred'} | author: `{author}` |")
lines.append(f"| ৫-মিনিট শিডিউল জীবিত | {'yes' if last_sched_age is not None and last_sched_age < 20 else 'no'} | শেষ schedule: {str(last_sched_age) + ' min ago' if last_sched_age is not None else 'none'} |")
lines.append(f"| build-status হালনাগাদ | {'yes' if built == sha else 'no'} | built `{short(built) or 'none'}` |")
lines.append("")
lines.append("## কমিটির তথ্য")
lines.append("")
lines.append(f"- Message: `{msg or 'unknown'}`")
lines.append(f"- Author / committer: `{author}` / `{committer}`")
lines.append(f"- Commit time: `{commit_time or 'unknown'}`")
if files:
    lines.append(f"- Changed files: {', '.join('`' + f + '`' for f in files[:8])}")
else:
    lines.append("- Changed files: API থেকে পাওয়া যায়নি")
lines.append("")
lines.append("## শেষ ৫টি বিল্ড রান")
lines.append("")
lines.append("| Event | Commit | State | Started | Link |")
lines.append("|---|---|---|---|---|")
for r in runs[:5]:
    st = r.get("conclusion") or r.get("status") or "unknown"
    lines.append(f"| {r.get('event','?')} | `{short(r.get('head_sha'))}` | {st} | {r.get('created_at','?')} | [খুলুন]({r.get('html_url','')}) |")
if not runs:
    lines.append("| - | - | কোনো রান নেই | - | - |")
lines.append("")
lines.append("## ঠিক করার ধাপ")
lines.append("")
for i, fix in enumerate(fixes, 1):
    lines.append(f"{i}. {fix}")
lines.append("")
lines.append("## নোট")
lines.append("")
lines.append("GitHub-এর scheduled workflow নির্ভুল ঘড়ি নয়; লোড থাকলে ৫ মিনিটের রান দেরি বা বাদ পড়তে পারে। তাই জরুরি বিল্ডে সর্বদা `Run workflow` ব্যবহার করুন।")
lines.append("")

open("build-health.md", "w", encoding="utf-8").write("\n".join(lines))
print(title)
