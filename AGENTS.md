# Project Notes For Codex

## Feature Tracking

- Keep [`FEATURE_TRACKER.yml`](./FEATURE_TRACKER.yml) updated whenever a user-facing feature is added or changed.
- Update that file in the same task whenever you add:
  - commands
  - permissions
  - config options
  - major behavior changes
  - logging or storage paths
- Prefer short YAML entries with exact command names, permission nodes, and config paths.
- Treat `FEATURE_TRACKER.yml` as the source file for later wiki preparation.

## Marketplace Description Sync

- Whenever a user-facing feature or integration is added or changed, update all applicable marketplace descriptions in the same task:
  - [`res/BeastWithdraw-Modrinth-Description.md`](./res/BeastWithdraw-Modrinth-Description.md)
  - [`res/BeastWithdraw-Spigot-Description.bbcode`](./res/BeastWithdraw-Spigot-Description.bbcode)
  - [`res/BeastWithdrawPlus-Spigot-Description.bbcode`](./res/BeastWithdrawPlus-Spigot-Description.bbcode)
  - [`res/BeastWithdrawPlus-BuiltByBit-Description.bbcode`](./res/BeastWithdrawPlus-BuiltByBit-Description.bbcode)
  - [`res/BeastWithdraw-CurseForge-Description.md`](./res/BeastWithdraw-CurseForge-Description.md)
- Link third-party integrations to their official marketplace or project page when one is available.
- Keep marketplace screenshots in [`res`](./res), push them to GitHub with the matching description changes, and embed their `raw.githubusercontent.com` URLs instead of uploading separate copies to each marketplace.
- Do not use AI-generated or AI-edited promotional images in the BuiltByBit description; its marketplace policy prohibits them when they depict product visuals.

## Verification

- After changing code, run `mvn package` from the repository root/main pom before finishing the task.
- Report the build result in the final response.
