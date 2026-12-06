# Plugin Configuration

Edit the generated files under `plugins/BeastWithdraw/`. Keep the indentation and `ConfigVersion` supplied by the plugin. The examples on this wiki show the keys to edit inside your existing files.

| File or directory | What it controls |
| --- | --- |
| `config.yml` | Enabled note types, language selection, admin aliases, trading and crafting rules, drop behavior, and global logging |
| `Withdraws/<Type>/Withdraw.yml` | A type's command, amounts, fees, tax, visuals, sounds, messages, and Plus policies |
| `Withdraws/<CurrencyId>/Withdraw.yml` | The same settings for one BeastTokens currency, such as `Withdraws/Tokens/Withdraw.yml` |
| `Withdraws/BeastMcMMORedeem/Withdraw-Skill.yml` | Skill notes, separate from the mcMMO credit note settings |
| `withdraw-settings.yml` | Shared [withdraw menu](../menus/withdraw.md) and optional required item rules |
| `deposit-settings.yml` | Shared [depositor](../menus/depositor.md) layout and behavior |
| `Withdraws/<Type>/Depositor.yml` | Per-type depositor overrides. The mcMMO skill profile uses `Depositer-Skills.yml` |
| `Lang/<locale>.yml` | Shared [chat messages](languages.md) |
| `Logs/` | Transaction logs, when enabled |
| `data/withdrawal-limits.yml` | Stored rolling withdrawal history on Plus |

## Enable a note type

For example, to run only the built-in XP notes on a fresh install, leave XP enabled and disable cash in `config.yml`. Optional integrations are off by default.

```yaml
Settings:
  Withdraws:
    XpBottle:
      Enabled: true
    CashNote:
      Enabled: false
```

Run `/beastwithdraw reload`, then open `Withdraws/XpBottle/Withdraw.yml` to adjust the note. For other types, install the corresponding [dependency](../hooks/overview.md) and enable that type first.

## Global rules

| Key in `config.yml` | Effect |
| --- | --- |
| `Settings.WithdrawDropFloor` | Controls whether a withdrawal can drop the note when inventory space is unavailable |
| `Settings.CancelCrafting` | Blocks using notes as crafting ingredients |
| `Settings.VillagerTrade.Allow` | Allows ordinary villager trading with withdraw items when enabled |
| `Settings.VillagerTrade.AllowShopKeeperPlugin` | Enables the separate Shopkeepers matching hook on Plus when Shopkeepers is present |
| `Settings.UpdateNotifications.AdminJoin.Enabled` | Controls update messages shown to admins when they join |
| `Settings.Aliases` | Sets aliases for `/beastwithdraw`, such as `/bw` and `/bwa` |

## Transaction logs

Set `Settings.Logs.Enabled: true` in both `config.yml` and the type's `Withdraw.yml`. Then choose one or more destinations:

- In `config.yml`, `Settings.Logs.Console.Enabled` sends entries to the server console and its `latest.log`.
- In `config.yml`, `Settings.Logs.CombinedFile.Enabled` writes enabled types to `Logs/Combined/latest.log`.
- In the type file, `Settings.Logs.SeparateFile.Enabled` writes that type to `Logs/<Type>/latest.log`.

The plugin rotates existing transaction files on startup. Use `/beastwithdraw debug status` to inspect the console override or `/beastwithdraw debug on` to enable it until the next reload or restart while transaction logging is active.

## Upgrade an existing server

The plugin merges bundled defaults into existing YAML files and migrates older flat type files when the new target does not exist. For example, `Withdraws/CashNote.yml` moves to `Withdraws/CashNote/Withdraw.yml`. Existing `messages.yml` can move into the selected `Lang/` file when that target is missing. Review the generated files after upgrading, then test a withdrawal and redemption with a non-admin account.
