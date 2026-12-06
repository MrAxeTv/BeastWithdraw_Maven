# First Install

## Requirements

- A Minecraft Java server using Spigot, Paper, or a compatible Bukkit implementation. Check the game versions listed for the release you download. The startup check in this build accepts versions through Minecraft 26.3.
- [BeastLib](https://modrinth.com/plugin/beastlib). The startup check requires at least 1.6.23. This build compiles against 1.7.3, so use 1.7.3 or a compatible newer release for this build.
- Optional [currency integrations](../hooks/overview.md). XP bottles require only BeastLib. Cash notes require Vault and a registered economy provider.

## Install

1. Stop the server. If upgrading, back up `plugins/BeastWithdraw/` and save a copy of the old JAR.
2. Put BeastLib and **one** BeastWithdraw edition in `plugins/`. Free and Plus use the same plugin name and data folder.
3. Install any dependencies for the currencies you want to enable.
4. Start the server and run `/beastwithdraw version` from the console to confirm the installed version and edition.
5. Edit `plugins/BeastWithdraw/config.yml` to enable the [note types](../notes/overview.md) you want. Run `/beastwithdraw reload` to apply the changes. Restart the server when adding or replacing plugin JARs.

## Test one note

1. Join with a test account that has at least 250 raw XP and the [XP withdraw and redeem permissions](../permissions.md).
2. Run `/xpbottle 250` with the default command name. This withdraws 250 points into one bottle.
3. Use the bottle to redeem it. By default, XP is credited directly. If your server disables `Settings.AutoCollect` for standard XP bottles, collect the XP from the thrown bottle.
4. Check the console or transaction log if the amount differs from what you expected. The per-type settings control fees, taxes, and balancing rules.

For ongoing setup, see [Common setup flow](common-setup-flow.md). For upgrade paths and generated files, see [Configuration](configuration.md).
