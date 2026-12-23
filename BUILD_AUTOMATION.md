# Automatic APK build

The `Build and release APK` workflow runs automatically when a commit is pushed to `master`.

## Important: token used for the push

Pushes made with the connected GitHub app/API token may not trigger a new GitHub Actions run. In that case `build-status.md` keeps showing the previous commit.

To make automatic builds start reliably, push the commit with a fine-grained personal access token (PAT) that has:

- Repository access: `masum425357-lab/talkback`
- Contents: Read and write

The PAT is used by the tool or script performing the push. A token stored only inside the workflow cannot cause the workflow to start; the push itself must be authenticated with a token that is allowed to trigger workflows.

## Manual fallback

GitHub -> Actions -> Build and release APK -> Run workflow -> select `master`.
