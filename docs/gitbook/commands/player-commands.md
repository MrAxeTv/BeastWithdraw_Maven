# Player Commands

Withdraw commands turn part of a player's balance into transferable note items.
Only enabled note types with their required dependency loaded register commands.
The commands on this page must be run by a player. Use [admin give commands](admin-commands.md)
to create notes from the console.

`<...>` means a required argument, `[...]` means an optional argument, and `|`
separates alternatives. Do not type the brackets.

## Withdraw Commands

| Note type | Default command | Default aliases | Edition |
| --- | --- | --- | --- |
| Experience | `/xpbottle <amount\|all> [stack]` | `/xpb`, `/beastxpb`, `/bottle` | Free and Plus |
| Vault money | `/cashnote <amount\|all> [stack]` | `/withdraw`, `/moneywithdraw`, `/moneynote` | Free and Plus |
| BeastTokens currency | `/<currency_id_lower>withdraw <amount\|all> [stack]` | `/<currency_id_lower>note`, `/<currency_id_lower>notes` | Free and Plus |
| BeastLifeSteal hearts | `/heartwithdraw [amount] [stack] [confirm]` | `/withdrawheart`, `/blswithdraw` | Plus |
| BeastMcMMORedeem credits | `/mcmmocreditwithdraw <amount\|all> [stack]` | `/mcmmoctwithdraw`, `/mcmmocreditswithdraw`, `/mcmmocreditsnote` | Plus |
| PlayerPoints | `/playerpointsnote <amount\|all> [stack]` | `/playerpointswithdraw`, `/pointswithdraw` | Plus |

`amount` is the value of **each note**. `stack` is the number of notes, defaults
to `1`, and is limited by the type's `Settings.MaxStackSize`. For example:

```text
/withdraw 100 5
/xpbottle 250 4
/gemswithdraw 50 2
```

These create five money notes worth 100 each, four bottles worth 250 XP each,
and two Gems notes worth 50 each. Fees and required base items may add costs.
The player needs the type's `.Withdraw` permission, and `all` also needs
`.Withdraw.All`. See [Permissions](../permissions.md).

For commands that support `all`, use it with no stack argument for a single note.
Heart withdrawal does not accept `all`. CashNote also supports
`all [stack]` by subtracting the total fee and dividing the remaining balance
between the selected notes. Other commands that support `all` treat it as the available
balance **per note**. Adding a stack greater than one normally fails the balance
check. Min/max limits, fees, and [server policies](../notes/policies.md) still apply.

## XP Levels

XP bottles store whole experience points. The command also accepts a level
suffix:

```text
/xpbottle 5l
```

This converts five levels from the player's current level into their XP-point
value. Minecraft's XP requirement changes by level, so this is not a fixed
number of XP points. Numeric XP amounts must use integer notation, such as
`250`. Decimal input such as `250.5` or `250.0` is rejected rather than truncated.

## BeastTokens Currencies

Each enabled, writable BeastTokens currency gets its own command. For example,
`Tokens` creates `/tokenswithdraw`, and `Gems` creates `/gemswithdraw`.
`Settings.CurrencyAliases` in that currency's generated
`Withdraws/<CurrencyId>/Withdraw.yml` controls the additional aliases.

BeastTokens can also delegate its `/<currency> withdraw ...` subcommand to the
matching BeastWithdraw handler. This entry point uses BeastTokens' command
permissions as well as BeastWithdraw's transaction permissions. Disabling a
currency's BeastWithdraw hook does not enable a native BeastTokens withdrawal
fallback. See [Integrations](../hooks/overview.md).

## BeastLifeSteal Hearts — Plus

Heart withdrawal accepts a positive amount and an optional stack:

```text
/heartwithdraw
/heartwithdraw 1
/heartwithdraw 1 2
```

With no amount, it uses `Settings.DefaultAmount` from
`Withdraws/BeastLifeSteal/Withdraw.yml` (default `1`, with a minimum of `1`).
Use whole heart amounts. `all` is not accepted by the current heart command.

Withdrawals that would eliminate the player are blocked when
`Settings.AllowLethalWithdraw` is `false`, the default. If allowed and
`Settings.RequireConfirmOnLethal` is enabled, repeat the requested withdrawal
with the trailing `confirm` argument:

```text
/heartwithdraw 1 confirm
/heartwithdraw 1 2 confirm
/heartwithdraw confirm
```

The last form confirms a withdrawal of the configured default amount.
`confirm` does not bypass a disabled lethal-withdraw setting. The optional
`Settings.BlockDuringGracePeriod` rule can also block heart withdrawals while
BeastLifeSteal's grace period is active.

## mcMMO Skill Notes — Plus

Use the same credit command with a skill before the amount:

```text
/mcmmocreditwithdraw <skill> <amount|all> [stack]
/mcmmocreditwithdraw mining 10
```

This withdraws existing progress from the selected mcMMO skill, rather than
the general BeastMcMMORedeem credit balance. Skill notes must be enabled in
`Withdraws/BeastMcMMORedeem/Withdraw-Skill.yml`. The player needs
`BeastWithdraw.BeastMcMMORedeem.Withdraw.Skill`. Tab completion lists available
skills. Skill amounts are whole numbers. The `all` form additionally requires
`BeastWithdraw.BeastMcMMORedeem.Withdraw.All`.

## Menus — Plus

| Command | Default aliases | Permission |
| --- | --- | --- |
| `/withdrawmenu` | `/withdrawgui`, `/notewithdraw`, `/withdrawnotes` | `BeastWithdraw.WithdrawGui.Use` |
| `/depositnotes` | `/depositor`, `/depositnote`, `/deposite` | `BeastWithdraw.Depositor.Use` |

The [withdraw menu](../menus/withdraw.md) selects a note type, amount, and stack
before confirming a withdrawal. The [depositor](../menus/depositor.md) accepts
existing notes and redeems them into the player's balance. Opening either
menu does not grant the underlying withdraw/redeem permissions.

Both shared commands are enabled by default in Plus. Their names and aliases
are configured under `Command` in `withdraw-settings.yml` and
`deposit-settings.yml` respectively.

Optional direct menus start disabled:

| Type | Default withdraw-menu command | Default depositor command |
| --- | --- | --- |
| XP | `/xpbottlewithdrawgui` | `/xpbottledeposit` |
| CashNote | `/cashnotewithdrawgui` | `/cashnotedeposit` |
| BeastTokens currency | `/<currency_id_lower>withdrawgui` | `/<currency_id_lower>deposit` |
| BeastLifeSteal | `/heartwithdrawgui` | `/heartwithdrawdeposit` |
| BeastMcMMORedeem credits | `/mcmmocreditwithdrawgui` | `/mcmmocreditdeposit` |
| BeastMcMMORedeem skills | Select a skill in `/withdrawmenu` | `/mcmmoskilldeposit` |
| PlayerPoints | `/playerpointswithdrawgui` | `/playerpointsdeposit` |

Enable direct withdraw commands under `WithdrawGUI.Enabled` and
`WithdrawGUI.Command.Enabled` in the relevant `Withdraw.yml`. Enable a direct
depositor with `Enabled` in its `Depositor.yml`. The skill depositor uses
`Depositer-Skills.yml`. Names and aliases are configurable in those sections.
Reload after editing. The shared menus can still handle a type when its direct
command is disabled.

## Redeeming Without a Command

Right-click a note to redeem it. Sneak while using it to redeem a held stack
when you have the type's `.Redeem.Stacked` permission. XP bottles use their
configured throw or redeem behavior. See [Notes](../notes/overview.md) for
type-specific behavior, tax, expiry, and item handling.
