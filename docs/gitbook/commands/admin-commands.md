# Admin Commands

The main command is `/beastwithdraw`. Its default aliases are `/bw` and `/bwa`,
configured at `config.yml -> Settings.Aliases`. All admin subcommands below can
run from the console. Omit the leading `/` there.

## Command Reference

| Command | Subcommand alias | Permission | Purpose |
| --- | --- | --- | --- |
| `/beastwithdraw help [page]` | `?` | Admin command/help access | Show available commands. |
| `/beastwithdraw give <player> <id> <amount> [stack] [tax] [signer] [-override <id>] [-s]` | — | `BeastWithdraw.admin.give` | Create notes for one online player. |
| `/beastwithdraw giveall <id> <amount> [stack] [tax] [signer] [-override <id>] [-s]` | — | `BeastWithdraw.admin.giveall` | Create notes for every player currently online. |
| `/beastwithdraw reload` | `rl` | `BeastWithdraw.admin.reload` | Reload configs, handlers, listeners, and registered commands. |
| `/beastwithdraw debug [on\|off\|reset\|status]` | `dbg` | `BeastWithdraw.admin.debug` | Control console transaction logging for the current session. |
| `/beastwithdraw doctor` | `check` | `BeastWithdraw.admin.doctor` | Report common configuration problems. |
| `/beastwithdraw version` | `ver` | `BeastWithdraw.admin.version` | Show version, Free/Plus edition, and official download links. |

The root command is associated with `BeastWithdraw.Admin`, but it is not a
declared permission group that grants all subcommands. Assign the exact nodes
needed by staff. See [Permissions](../permissions.md).

## Creating Notes

Admin give commands create reward items without taking a balance from the
sender or recipient. They do not run the player's normal withdrawal limits,
fees, or required-item checks. The recipient still needs permission to redeem
the note, and redemption policies apply when it is used.

| Argument | Meaning |
| --- | --- |
| `player` | An online player receiving the notes. |
| `id` | A loaded note handler ID from the table below. Use tab completion for the current server's IDs. |
| `amount` | Numeric value of each note. Use a positive amount appropriate for that currency. `all` is not accepted. |
| `stack` | Positive number of notes. Defaults to `1`. |
| `tax` | Percentage stored on the notes, from `0` to `100`. Defaults to `0`. |
| `signer` | Optional single-word owner/signer text, such as `EventReward`. |
| `-override <id>` | Plus: force a configured `Settings.AmountOverrides` entry for the note's appearance. |
| `-s` | Suppress recipient reward messages. The sender still receives confirmation. |

Keep numeric optional arguments in order. To specify a tax, include a stack
value first. A signer containing spaces is not supported. An admin-created
note uses the **server-note** appearance even when signer text is supplied.
The signer can still appear through `%player%` in that appearance's text.

Examples:

```text
/beastwithdraw give Alex cashnote 1000
/beastwithdraw give Alex cashnote 250 4 5 EventReward
/beastwithdraw giveall tokens 100 1 0 VoteReward -s
/beastwithdraw give Alex cashnote 500 1 0 EventReward -override Large -s
```

The last example requires Plus and an amount override named `Large` in the
CashNote configuration. A forced override selects visuals. It does not change
the note's stored amount. Unknown override IDs are rejected.

The parser also accepts `-silent` or `silent` for `-s`, and `-ao` or
`-amountoverride` for `-override`. Inline forms are `override:<id>`,
`override=<id>`, `amountoverride:<id>`, and `amountoverride=<id>`.

## Note Type IDs

| Type | Admin ID | Edition |
| --- | --- | --- |
| Experience bottle | `xpbottle` | Free and Plus |
| Vault money | `cashnote` | Free and Plus |
| BeastTokens | The currency ID, such as `tokens`, `gems`, or `shards` | Free and Plus |
| BeastLifeSteal hearts | `heartwithdraw` | Plus |
| BeastMcMMORedeem credits | `mcmmoredeemcredits` | Plus |
| BeastMcMMORedeem skill progress | `mcmmoredeemskillcredits` | Plus |
| PlayerPoints | `playerpointsnote` | Plus |

An integration must be enabled and available before its ID can be used. The
BeastTokens ID has **no `withdraw` suffix**: use `gems`, not `gemswithdraw`.
Changing command aliases does not change the stored note type ID.

## Creating mcMMO Skill Notes — Plus

Skill notes insert the skill name before the amount:

```text
/beastwithdraw give <player> mcmmoredeemskillcredits <skill> <amount> [stack] [tax] [signer] [-override <id>] [-s]
/beastwithdraw giveall mcmmoredeemskillcredits <skill> <amount> [stack] [tax] [signer] [-override <id>] [-s]

/beastwithdraw give Alex mcmmoredeemskillcredits mining 10 1 0 EventReward
```

Skill-note support must be enabled. Use tab completion to select a supported
skill, and use whole amounts. General credit notes use `mcmmoredeemcredits`
without a skill argument.

## Debug Logging

`/beastwithdraw debug` with no option toggles console transaction output.
`on` and `off` set a temporary override, `status` shows the effective/configured
state, and `reset` returns to the config setting. `default` is also accepted
as an alias for `reset`. The override lasts until restart or plugin reload.

This command does not edit `config.yml`, enable file logging, or bypass the
global and per-type logging switches. Permanent console output is configured
at `Settings.Logs.Console.Enabled`. See [Configuration](../getting-started/configuration.md).

## Diagnostics and Reloading

Run `/beastwithdraw doctor` after editing GUI sizes, slots, materials,
required items, amount limits, or per-type commands. It reports issues. It
does not repair files or replace a runtime test of your setup.

Use `/beastwithdraw reload` to load edited plugin settings and rebuild the
plugin's command registrations. Check [Common Issues](../troubleshooting/common-issues.md)
if a command is absent or a menu cannot open.
