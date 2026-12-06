# Integrations

BeastWithdraw turns supported balances into physical notes. Install the
integrations you use, then enable their systems in `config.yml`.
Enabling a configuration switch does not install its dependency or unlock a
Plus feature in the Free edition.

## Required Library And Optional Hooks

| Plugin or system | Availability | Purpose |
| --- | --- | --- |
| [BeastLib](https://modrinth.com/plugin/beastlib) | Required in both editions. | Shared configuration, item, command, and feature services. The current runtime guard requires `1.6.23` or newer. |
| [BeastTokens](https://www.spigotmc.org/resources/beasttokens-custom-currency.20806/) | Free and Plus. | One withdrawal system per enabled writable currency. |
| BeastLifeSteal | Plus. | Heart withdrawal and redemption with capacity and elimination rules. |
| [BeastMcMMORedeem](https://modrinth.com/plugin/beastmcmmoredeem) | Plus. | Credit notes and optional notes bound to individual mcMMO skills. |
| [Vault](https://github.com/MilkBowl/Vault) and an economy provider | Free and Plus. | Cash notes. Vault needs a registered economy service, such as [EssentialsX](https://essentialsx.net/). |
| [Shopkeepers](https://www.spigotmc.org/resources/shopkeepers.80756/) | Plus. | Signer-compatible withdrawal-note inputs in Shopkeepers trades. |
| [Multiverse](https://github.com/Multiverse/Multiverse-Core) and other Bukkit world managers | No dedicated dependency required. | Their loaded Bukkit world names can be used in Plus world-restriction lists. |
| [PlayerPoints](https://modrinth.com/plugin/playerpoints) | Plus. | PlayerPoints withdrawal and redemption. |

XP bottles do not need an economy plugin. They use the player's Minecraft
experience points. See [first installation](../getting-started/first-install.md)
for the server/runtime requirements and [note types](../notes/overview.md)
for commands and configuration folders.

## Enable The Systems You Use

The main switches are:

```text
Settings.Withdraws.XpBottle.Enabled
Settings.Withdraws.CashNote.Enabled
Settings.Withdraws.BeastTokens.Enabled
Settings.Withdraws.BeastLifeSteal.Enabled
Settings.Withdraws.BeastMcMMORedeem.Enabled
Settings.Withdraws.PlayerPointsNote.Enabled
```

They live in `plugins/BeastWithdraw/config.yml`. XP bottles and cash notes are
enabled in the bundled defaults. The optional currency hooks are disabled.
Use `/beastwithdraw reload` after editing configuration. When installing or
upgrading a dependency JAR, restart the server so its classes and services load
in the normal plugin order.

Missing or unavailable integrations are reported during startup. Check those
messages before troubleshooting a missing command. A dependency may itself
require a newer server or Java version than BeastWithdraw's basic note features.
The presence of a hook is not a claim that every dependency release works on
every Minecraft version.

## BeastTokens Currencies

Enable `Settings.Withdraws.BeastTokens.Enabled`, then choose which currencies
are handled:

```yaml
Settings:
  Withdraws:
    BeastTokens:
      Enabled: true
      Currencies:
        DefaultEnabled: false
        Overrides:
          Tokens: true
          Gems: true
```

Merge this fragment into the existing `Settings` section. It enables only the
listed currencies. With `DefaultEnabled: true`, unlisted writable currencies
are enabled unless an override sets them to `false`. Read-only currencies are
not registered as withdrawal systems.

Each currency receives `Withdraws/<CurrencyId>/Withdraw.yml` and
`Withdraws/<CurrencyId>/Depositor.yml`. For example, `Tokens` uses
`/tokenswithdraw`, and `Gems` uses `/gemswithdraw`. Admin note IDs are `tokens`
and `gems`, without the `withdraw` suffix. Generated currency files initialise
their symbol and amount format from the BeastTokens currency settings.

Supported BeastTokens versions can delegate `/<currency> withdraw` to the
matching BeastWithdraw command. A currency excluded from the hook is not
handled by that bridge. BeastTokens' own native reward/drop notes and its
`/BeastTokensAdmin givenote` output still belong to BeastTokens' redemption
system. They are not interchangeable with BeastWithdraw notes.

## BeastLifeSteal Hearts

Enable `Settings.Withdraws.BeastLifeSteal.Enabled` in a Plus build. Heart
settings live in `Withdraws/BeastLifeSteal/Withdraw.yml`. The internal note ID
is `heartwithdraw`, while permissions use `BeastWithdraw.BeastLifeSteal.*`.

Heart withdrawal follows the configured grace-period, lethal-withdrawal, and
confirmation rules. Redemption respects the player's available heart capacity.
When only part of a note can be redeemed, the heart integration preserves the
unredeemed value rather than silently discarding it. See
[player commands](../commands/player-commands.md) and
[note policies](../notes/policies.md).

## BeastMcMMORedeem Credits And Skills

Enable `Settings.Withdraws.BeastMcMMORedeem.Enabled` in a Plus build. The
BeastMcMMORedeem credit API must be available. Installing mcMMO alone does not
provide that API.

| Configuration file | Purpose |
| --- | --- |
| `Withdraws/BeastMcMMORedeem/Withdraw.yml` | Unrestricted credit balance notes. |
| `Withdraws/BeastMcMMORedeem/Depositor.yml` | Optional credit-only depositor. |
| `Withdraws/BeastMcMMORedeem/Withdraw-Skill.yml` | Skill-bound notes, including `Settings.Enabled`. |
| `Withdraws/BeastMcMMORedeem/Depositer-Skills.yml` | Optional skill-note depositor. |

Skill exchange additionally requires BeastMcMMORedeem's skill-note exchange
support to be enabled. It removes existing progress from the selected mcMMO
skill and creates a note bound to that skill. It does not convert arbitrary
skill progress into freely assignable credits. The integration checks balance
capacity before consuming notes. The [withdraw menu](../menus/withdraw.md)
can provide a credit/skill selector when the player has skill-withdraw access.

## Shopkeepers Trading

Install Shopkeepers and use a Plus build, then leave or set:

```yaml
Settings:
  VillagerTrade:
    Allow: false
    AllowShopKeeperPlugin: true
```

The signer-compatible hook is separate from the general villager-trading
setting. Confirm the startup message that the Shopkeepers hook was enabled.
If hook initialisation fails, the server log contains its reason. The source
currently compiles against the Shopkeepers `2.27.0` API. This is a build
dependency version, not a guarantee for every Shopkeepers release.

Inside a Shopkeepers trading inventory, the hook temporarily matches notes
while ignoring only signer status, signer identity, and lore differences.
Material, display name, stored value, note type, tax, custom model data, skill
or currency identity, and other item data must still match the offer.

The original signed item is restored when removed from the trading input.
When a player shop receives it, the hook supplies the original signed item.
It does not rewrite stored shop offers or results, or change ordinary inventory
stacking. Expired notes are removed, and notes blocked by the applicable redeem
world policy cannot complete a trade.

## Worlds, Placeholders And Other Item Plugins

Plus world rules compare Bukkit world names without depending on a particular
world-management plugin. Configure the whitelist, blacklist, and separate
withdraw/redeem switches under `Settings.WorldRestrictions` in each note's
configuration. See [world restrictions](../notes/policies.md).

BeastWithdraw's documented `%...%` values are built-in message, note, or menu
placeholders. This source does not register a BeastWithdraw PlaceholderAPI
expansion. See [placeholders](../placeholders.md) for the supported contexts.

Other plugins that store, transport, edit, or stack notes must preserve their
custom NBT data. Matching a note's display name or lore alone does not preserve
its identity or value. Test the actual storage/trading workflow before offering
it to players.

## PlayerPoints

Enable `Settings.Withdraws.PlayerPointsNote.Enabled` with PlayerPoints installed
and a Plus build. Its settings use `Withdraws/PlayerPointsNote/Withdraw.yml`,
and its permission root is `BeastWithdraw.PlayerPointsNote`. The shared and
per-type menus use the same note rules as the command and direct-redemption
paths.
