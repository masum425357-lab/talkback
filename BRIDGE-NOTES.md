# Build bridge notes (Masum Screen Reader / talkback)

Repo: masum425357-lab/talkback (fork of Google TalkBack, app id com.masum.screenreader).

## Problem

- Builds stopped after the last bot commit 666a30f (2026-12-22T22:22Z, "Build status: succeeded").
- Every commit since then (including ping workflow a472984) produced no Actions run and no bot commit.
- ping-status.md (added in a472984) never appeared => Actions is not running in this repo.
- Account-level Actions works: masum-ai-voice-assistant built on 2026-12-23T10:45Z (bot commits 24c1703 running, 93972c0 succeeded).
- So the block is specific to this repo. Possible causes: repo-level Actions disabled, fork workflows paused, or Actions minutes/storage exhausted.

## What exists now

- This repo: .github/workflows/actions-ping.yml (would write ping-status.md) - did not run.
- control repo: .github/workflows/run-commands.yml; commands/delete-talkback.env was pushed but no result file, so that workflow did not run either.
- build-bridge repo: .github/workflows/bridge.yml, cron '*/5 * * * *' plus manual dispatch. Its NOTES.md is optional; this file is the main record.

## How the bridge works

Each run of build-bridge:
1. PUT /repos/masum425357-lab/talkback/actions/permissions with enabled=true, allowed_actions=all.
2. gh workflow run build-release.yml --repo masum425357-lab/talkback --ref master.
3. Writes status.md (time + last 5 runs) and commits it in build-bridge.

Needs secret BRIDGE_TOKEN in build-bridge: fine-grained PAT with Administration read/write and Actions read/write on talkback. Never paste the token in chat.
If the secret is missing, status.md says "BRIDGE_TOKEN secret is missing."

## Manual fix if automation fails

- talkback -> Actions tab -> "I understand my workflows, go ahead and enable them" (fork repos have Actions disabled by default).
- talkback -> Settings -> Actions -> General -> Allow all actions and reusable workflows.
- Billing and plans -> check Actions minutes/storage.
- Last resort: GitHub Support.

## Repo deletion

The GitHub connector has no delete-repo tool. Delete must be done in Settings -> Danger Zone -> Delete this repository (type masum425357-lab/talkback). Archive is the reversible alternative. Back up code first.

## Useful facts

- Branches: main and master; workflows differ. Scheduled workflows only run from the default branch.
- The APK build workflow is build-release.yml on master.
- build-health.md holds older successes (e.g. 4bff750).
- User speaks Bangla; local time Asia/Dhaka (UTC+6).

## Automatic token setup — requested

**স্বয়ংক্রিয় টোকেন ব্যবস্থা** — টোকেন ব্যবস্থাটি সম্পূর্ণ স্বয়ংক্রিয় হতে হবে; প্রতিবার ম্যানুয়ালি টোকেন বসানো যাবে না। একবার GitHub App বা fine-grained PAT সেটআপ হলে bridge নিজেই dispatch চালাবে।

Whenever a trigger commit is pushed to `build-bridge` or `control`, record here that automatic token setup is still required.

Current status: neither bridge can create a token automatically. `build-bridge` needs `BRIDGE_TOKEN`; `control` needs `CONTROL_TOKEN`. Until the repository owner adds one of these secrets, or enables Actions directly in `talkback`, the bridge stops before dispatching the APK build.

Action item: arrange a managed GitHub App or owner-created fine-grained PAT for automatic dispatch. Never paste the token into chat.
