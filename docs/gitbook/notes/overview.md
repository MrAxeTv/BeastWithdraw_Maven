# Notes and Withdraw Types

BeastWithdraw turns a player's balance into an item that can be stored, traded,
and redeemed later. Each note stores its type, value, and tax in custom item
data. Its display name and lore describe that value. Renaming an ordinary item
does not create a valid note.

Enable the types you need in `config.yml -> Settings.Withdraws`, then edit each
type's own file under `plugins/BeastWithdraw/Withdraws/`. A required integration
must also be installed and enabled. See [integration setup](../hooks/overview.md)
and the [configuration guide](../getting-started/configuration.md).

## Available Types

Paths below are relative to `plugins/BeastWithdraw/Withdraws/`.

| Note family | Edition | Balance used | Configuration |
| --- | --- | --- | --- |
| XP bottles | Free and Plus | Vanilla experience points | `XpBottle/Withdraw.yml` |
| Cash notes | Free and Plus | The economy registered with Vault | `CashNote/Withdraw.yml` |
| BeastTokens currency notes | Free and Plus | The selected BeastTokens currency | `<CurrencyId>/Withdraw.yml`, such as `Tokens/Withdraw.yml` |
| BeastLifeSteal heart notes | Plus | BeastLifeSteal's stored hearts | `BeastLifeSteal/Withdraw.yml` |
| BeastMcMMORedeem credit notes | Plus | Unspent BeastMcMMORedeem credits | `BeastMcMMORedeem/Withdraw.yml` |
| BeastMcMMORedeem skill notes | Plus | Progress from one named mcMMO skill | `BeastMcMMORedeem/Withdraw-Skill.yml` |
| PlayerPoints notes | Plus | The player's PlayerPoints balance | `PlayerPointsNote/Withdraw.yml` |

BeastWithdraw creates a separate note system for each hooked BeastTokens currency. The
`BeastTokens/Withdraw.yml` bundled resource is a template. Edit the generated
currency folder on your server. Native BeastTokens reward notes still belong
to BeastTokens and retain its redemption flow.

Skill notes keep their skill identity when traded and restore that skill when
redeemed. They require skill-note exchange in BeastMcMMORedeem and
`Withdraw-Skill.yml -> Settings.Enabled: true`. Disabling skill notes does not
disable ordinary credit withdrawals.

## Withdraw and Redeem

For example, `/cashnote 100 4` creates four notes worth 100 each. The amount is
the value **per note**. The optional stack argument is the number of notes.
The player pays the total note value and any enabled withdrawal fee.

Right-click a note to redeem it. Sneak and right-click to redeem the held stack
when the player has that type's `Redeem.Stacked` permission. Without that
permission, the ordinary single-note behavior applies. Plus users can also use
the [withdraw menu](../menus/withdraw.md) and
[depositor menu](../menus/depositor.md).

Withdraw, withdraw-all, redeem, and stacked-redeem permissions are separate.
For cash notes they are:

```text
BeastWithdraw.CashNote.Withdraw
BeastWithdraw.CashNote.Withdraw.All
BeastWithdraw.CashNote.Redeem
BeastWithdraw.CashNote.Redeem.Stacked
```

See [player commands](../commands/player-commands.md) for each command's syntax
and [permissions](../permissions.md) for the other permission roots. Heart
withdrawals use their own amount and optional `confirm` syntax.

## Set Amount and Stack Limits

Merge this example into a cash-note configuration:

```yaml
Settings:
  Min: 25
  Max: 10000
  MaxStackSize: 64
  DisableDecimals: false
```

`Min` and `Max` apply to each note's value. `MaxStackSize` limits how many notes
one withdrawal creates. To limit a player's total withdrawals over time, use a
[rolling withdrawal limit](policies.md#rolling-withdrawal-limits).

XP is stored as whole points. The XP handler enforces
`Settings.DisableDecimals: true` when loading its configuration. Heart and
skill-note values also use whole units. Changing the number format changes
presentation, not the balance unit.

## Fees and Tax

A withdrawal fee is charged when notes are created. Redemption tax is recorded
on the note when it is issued and deducted when it is redeemed.

```yaml
Settings:
  Charges:
    Fee:
      Enabled: true
      Cost: 10
  Tax:
    Percentage: 5
    Lore:
      - "&7Redemption tax: &c%tax%"
```

With these cash-note settings, four notes worth 100 cost 440 to withdraw:
400 in note value plus four fees of 10. Redeeming all four pays 380 after the
stored 5% tax. Fees use the same balance as the withdrawal. Whole-unit note
types can round tax upward per note, so test small values when setting a tax.

`BeastWithdraw.CashNote.ByPass.Fee` skips the creation fee.
`BeastWithdraw.CashNote.ByPass.Tax` makes the player's newly withdrawn cash
notes tax-free. The tax bypass is evaluated when issuing a note. It does not
remove tax already stored on a note someone later redeems. Changing
`Tax.Percentage` also leaves previously issued notes' stored tax unchanged.

Heart configurations ship with tax at 0 and fees disabled. Their grace-period,
capacity, and lethal-withdrawal rules need separate consideration from cash
fees.

## Permission-Based Amount Groups

Enable `PermissionNotes` to give selected players different per-note limits
and tax. For example:

```yaml
Settings:
  PermissionNotes:
    Enabled: true
    Vip:
      Min: 10
      Max: 50000
      Tax:
        Percentage: 2
```

For cash notes, assign `BeastWithdraw.CashNote.PermissionNotes.Vip`. Players
without a matching group use `Settings.Min`, `Settings.Max`, and
`Settings.Tax.Percentage`.

Prefer one applicable group per player. If several groups match, the last
matching group in configuration order supplies the limits and tax. The current
group lookup checks whether a permission is **set**, so remove a group node to
stop applying it. Explicitly setting that node to false still marks it as set.
Use the top-level `Settings.MaxStackSize` for stack limits: the command path
does not apply the `MaxStackSize` fields present in some bundled group examples.

## XP and Heart Behavior

XP bottles default to `Settings.AutoCollect: true`, which credits experience
directly. With `AutoCollect: false` and an experience-bottle item, redemption
throws a bottle that releases the stored XP. A different configured material
uses direct collection.

`Settings.DropOnDeath` can turn a percentage of a player's XP into a dropped
bottle. It also requires `BeastWithdraw.XpBottle.Drop`. Set
`Settings.DropPercentage` from 1 to 100. Successful conversion replaces the
normal XP drop. Enabled world restrictions and rolling caps also apply to this
creation path.

Heart notes use BeastLifeSteal's available heart capacity. Tax-free heart
notes can be partially redeemed, leaving a note for the remainder. By default,
lethal withdrawals are blocked. The heart configuration exposes
`AllowLethalWithdraw`, `RequireConfirmOnLethal`, `BlockDuringGracePeriod`, and
`CheckInventorySpace` under `Settings`.

Keep custom item data intact when configuring storage, stacking, or item
management plugins. Changing a note's appearance does not invalidate existing
notes, but changing its amount NBT key can prevent older notes from being read.
BeastTokens uses its currency's `NoteItem.NBTKey` from BeastTokens, rather than a
separate `Settings.NBTKey` in BeastWithdraw.

Continue with [item customization](customization.md),
[expiry and world policies](policies.md), or [placeholders](../placeholders.md).
