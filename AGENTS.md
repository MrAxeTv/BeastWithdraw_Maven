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
  - [`res/descriptions/BeastWithdraw-Modrinth-Description.md`](./res/descriptions/BeastWithdraw-Modrinth-Description.md)
  - [`res/descriptions/BeastWithdraw-Spigot-Description.bbcode`](./res/descriptions/BeastWithdraw-Spigot-Description.bbcode)
  - [`res/descriptions/BeastWithdrawPlus-Spigot-Description.bbcode`](./res/descriptions/BeastWithdrawPlus-Spigot-Description.bbcode)
  - [`res/descriptions/BeastWithdrawPlus-BuiltByBit-Description.bbcode`](./res/descriptions/BeastWithdrawPlus-BuiltByBit-Description.bbcode)
  - [`res/descriptions/BeastWithdraw-CurseForge-Description.md`](./res/descriptions/BeastWithdraw-CurseForge-Description.md)
  - [`res/descriptions/resource-pack/BeastWithdraw-ResourcePack-Modrinth-Description.md`](./res/descriptions/resource-pack/BeastWithdraw-ResourcePack-Modrinth-Description.md)
  - [`res/descriptions/resource-pack/BeastWithdraw-ResourcePack-CurseForge-Description.md`](./res/descriptions/resource-pack/BeastWithdraw-ResourcePack-CurseForge-Description.md)
  - [`res/descriptions/resource-pack/BeastWithdraw-ResourcePack-Patreon-Launch-Post.md`](./res/descriptions/resource-pack/BeastWithdraw-ResourcePack-Patreon-Launch-Post.md)
- Link third-party integrations to their official marketplace or project page when one is available.
- Embed links directly in the names of MrAxeTv/Beast plugins and point each name to its corresponding listing on the marketplace used by that description. If that marketplace has no listing, use the plugin's official public listing elsewhere; never invent a URL.
- In feature and integration lists, prioritize first-party Beast plugins and place PlayerPoints last.
- Keep new marketplace screenshots and artwork in [`res/marketplace-media`](./res/marketplace-media), push them to GitHub with the matching description changes, and embed their `raw.githubusercontent.com` URLs instead of maintaining separate marketplace copies. Preserve already-published media paths unless every live description is updated at the same time.
- Do not use AI-generated or AI-edited promotional images in the BuiltByBit description; its marketplace policy prohibits them when they depict product visuals.
- Do not prepare or publish this AI-assisted resource pack on Planet Minecraft while its submission rules prohibit AI-generated content that replaces the creator's own work.

## Verification

- After changing code, run `mvn package` from the repository root/main pom before finishing the task.
- Report the build result in the final response.
