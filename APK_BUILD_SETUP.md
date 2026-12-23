# APK build trigger setup

## Why builds stop

- Pushes made with a GitHub App or API token do not emit a `push` event, so `build-release.yml` never starts.
- Scheduled workflows (`ensure-build.yml`, `build-health.yml`) have not produced runs in this repository either.

## What is in place now

`build-release.yml` listens to three triggers:

| Trigger | How it starts | Status |
|---|---|---|
| `push` (master, tags `v*`) | A normal git push from the phone or web editor | Works |
| `workflow_dispatch` | Actions -> Build and release APK -> Run workflow | Always works |
| `repository_dispatch` (type `apk-build`) | An external POST to the GitHub API | Works once a PAT is configured |

## One-time setup for automatic builds

1. GitHub -> Settings -> Developer settings -> Personal access tokens (fine-grained) -> Generate new token.
2. Repository access: only `masum425357-lab/talkback`.
3. Permissions: Contents -> Read and write.
4. Copy the token.
5. Open https://cron-job.org and create a free account.
6. Create a cronjob:
   - URL: `https://api.github.com/repos/masum425357-lab/talkback/dispatches`
   - Schedule: every 5 minutes
   - Method: POST
   - Headers: `Authorization: Bearer <TOKEN>` and `Accept: application/vnd.github+json`
   - Body: `{"event_type":"apk-build"}`

After this, every push to master gets built automatically within 5 minutes, no matter which tool made the commit.

## Manual trigger (fastest today)

1. Open the repository Actions tab.
2. Pick Build and release APK on the left.
3. Run workflow -> branch `master` -> Run workflow.
4. A new release `v1.0.<run_number>` with the APK appears in about 5 minutes.

## How to verify a build

- `build-status.md` shows the state, the commit that was built, and the APK file name.
- The Releases page shows the newest APK download.
