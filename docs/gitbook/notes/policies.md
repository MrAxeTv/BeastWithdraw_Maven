# Expiry, Withdrawal Limits, and Worlds

These policies require Plus and are disabled by default. Configure them per
currency or note type under `Settings` in its `Withdraw.yml`. Skill notes use
`BeastMcMMORedeem/Withdraw-Skill.yml`. For BeastTokens, edit the actual currency
folder such as `Withdraws/Tokens/Withdraw.yml`.

Merge the relevant section into the existing file, then run
`/beastwithdraw reload`. Free builds ignore these policy sections even if their
`Enabled` values are true. See [configuration](../getting-started/configuration.md)
for the file layout.

## Note Expiry

Give newly created notes a seven-day lifetime:

```yaml
Settings:
  NoteExpiry:
    Enabled: true
    Days: 7
    DateFormat: "yyyy-MM-dd HH:mm"
    Lore: "&8[&6Timer&8] &cExpires at: &f%expires_at%"
    Message: "%prefix% &c%stack%x %type% note(s) expired."
    Sound:
      Enabled: true
      Sound: ENTITY_ITEM_BREAK
      Volume: 0.8
      Pitch: 0.8
```

Use a positive whole number of days. Each day is 24 hours. Expiry is stored on
the created item, with the deadline rounded down to the minute so notes issued
in the same minute can share a timestamp. This can shorten the exact lifetime
by less than one minute.

`%expires_at%` shows the stored deadline in the server JVM's local timezone.
`DateFormat` uses Java date/time symbols: `yyyy` is year, `MM` month, `dd` day,
`HH` 24-hour time, and `mm` minute. An invalid pattern falls back to
`yyyy-MM-dd HH:mm` and logs a warning.

For a remaining-time display, use `%time%` or `%expires_in%` in `Lore`. That
countdown is rounded and refreshed while a note is in an online player's
inventory. The global refresh/removal interval is in **config.yml**:

```yaml
Settings:
  NoteExpiry:
    ScanIntervalSeconds: 60
```

The periodic scan is not a grace period. Expiry is also checked on redemption,
depositor processing, XP-bottle dispensing, and supported Shopkeepers trades.
Player inventories are scanned on login as well. Expired notes are removed.
Their value is not deposited. The configured message and sound notify players
when applicable. The scan does not continually search every chest or offline
inventory on the server.

### Existing Notes and Configuration Changes

Notes issued without an expiry timestamp remain valid when expiry is enabled
later. Changing `Days` affects newly created notes. It does not replace existing
deadlines. Disabling expiry stops enforcement while disabled but leaves stored
timestamps intact. Re-enabling it can therefore expire older timestamped notes.

The exact old bundled countdown lore is migrated to the default deadline lore.
Custom lore is preserved. The old global
`Settings.Plus.NoteExpiry.ScanIntervalSeconds` path is migrated to
`Settings.NoteExpiry.ScanIntervalSeconds`. Use the latter in new configurations.

## Rolling Withdrawal Limits

This example caps a player's withdrawals for one type at 100,000 units in a
rolling 24-hour window:

```yaml
Settings:
  WithdrawalLimit:
    Enabled: true
    Amount: 100000
    Window:
      Duration: 1
      Unit: DAYS
    Message: "%prefix% &cLimit reached for %type%. &7Remaining: %remaining% | Try again in: %reset_in%"
```

The cap counts successful withdrawn note value, including every note in a
stack. Fees are not added to that usage. A withdrawal that would exceed the
remaining allowance is rejected rather than reduced automatically. Failed
withdrawals are not recorded, and redeeming a note does not restore allowance.

The window moves with time. It does not reset at midnight. A withdrawal stops
counting once it is older than the configured duration. Supported units are
`MINUTES`, `HOURS`, `DAYS`, `WEEKS`, and `YEARS`. A year is 365 days.

Each player has separate usage for each note type and each BeastTokens
currency. mcMMO credit notes and skill notes have separate ledgers. The skill
ledger is shared across the individual skills. Command withdrawals, GUI
confirmation, and XP death-note creation use the policy. Admin `give` and
`giveAll` issue notes without recording a player withdrawal.

Usage survives reloads and restarts in:

```text
plugins/BeastWithdraw/data/withdrawal-limits.yml
```

Keep that file with your server backups. Enabling the policy starts tracking
new qualifying withdrawals. It does not reconstruct historical activity.
Use a positive `Amount` and `Window.Duration`. A nonpositive or nonfinite cap
blocks withdrawals while enabled. The current loader clamps duration to at
least 1 and treats an unknown unit as days.

See [placeholders](../placeholders.md) for the additional limit-message values.

## World Whitelists and Blacklists

Allow a currency in survival worlds while blocking both withdrawal and
redemption elsewhere:

```yaml
Settings:
  WorldRestrictions:
    Enabled: true
    AllowedWorlds:
      - world
      - world_nether
      - world_the_end
    BlockedWorlds:
      - creative
      - lobby
    DisableWithdraw: true
    DisableRedeem: true
    Message: "%prefix% &cYou cannot %action% %type% notes in %world%."
```

Use actual Bukkit world names, including worlds loaded through a world manager
such as Multiverse. Matching ignores case and surrounding whitespace in the
configured entries. These are exact names, not wildcard patterns or world
display aliases.

`AllowedWorlds` is the whitelist. An empty whitelist allows all worlds except
those in `BlockedWorlds`. A world in the blacklist is blocked even if it is also
whitelisted. Blank entries are ignored.

The action switches decide which operations are blocked in those restricted
worlds:

| Setting | Operations affected when true |
| --- | --- |
| `DisableWithdraw` | Player withdrawal commands, GUI withdrawals, and XP death-note creation |
| `DisableRedeem` | Direct and stacked redemption, depositors, XP-bottle dispensers, and supported Shopkeepers trades |

For a blacklist-only setup, use `AllowedWorlds: []` and list the blocked worlds.
To prevent withdrawals there but let players redeem existing notes, keep
`DisableWithdraw: true` and set `DisableRedeem: false`. A false action switch
allows that action in every world. `Enabled: false` bypasses both restrictions.

The message supports `%world%`, `%allowed_worlds%`, `%blocked_worlds%`, and
`%action%`, along with the usual note placeholders. `%action%` is `withdraw` or
`redeem`. No separate policy-bypass permission is defined.

Older whitelist-only configurations retain their behavior: missing
`BlockedWorlds` is empty, and missing action switches default to true.

After changing a policy, test both a normal player withdrawal and a redemption
in an allowed and a blocked world. Integration setup is covered under
[hooks](../hooks/overview.md).
