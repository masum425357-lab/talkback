# Automatic APK build and release

The workflow is configured to start on pushes to `main`. If a push does not start a run, the default-branch watchdog is configured to check for changes on `main` every five minutes; scheduled runs may be delayed.

After a successful build, the workflow uploads the APK and publishes a GitHub Release. For a branch build, the release tag is `v1.0.<run_number>`. After publishing, the cleanup step deletes other releases and their tags.

Check GitHub Actions to verify that the build actually started.
