# Note Depositor

The depositor lets players place existing notes in an inventory and redeem them
with one button. It requires **BeastWithdraw Plus**. The Free edition does not
register depositor commands or create the depositor manager.

## Open The Shared Depositor

The default command is `/depositnotes`. Its aliases are `/depositor`,
`/depositnote`, and `/deposite`.

Edit `plugins/BeastWithdraw/deposit-settings.yml`:

```yaml
Enabled: true
Command:
  Name: "depositnotes"
  Aliases:
    - "depositor"
    - "depositnote"
    - "deposite"
AcceptedTypes:
  Mode: ALL
  Types: []
```

Players need `BeastWithdraw.Depositor.Use` to open the shared menu. This opening
permission defaults to `true`. Depositing still requires each note type's
ordinary `Redeem` permission. Access to the menu does not grant access to every
currency. The depositor processes the inserted stacks without requiring the
separate permission used for sneak-right-click stacked redemption.

`AcceptedTypes.Mode: ALL` accepts every loaded BeastWithdraw note type. Use
`SPECIFIC` with a list of IDs to limit the shared menu:

```yaml
AcceptedTypes:
  Mode: SPECIFIC
  Types:
    - CashNote
    - XpBottle
    - tokens
```

Use note type IDs such as `heartwithdraw`, `McMMORedeemCredits`,
`McMMORedeemSkillCredits`, or a BeastTokens currency ID, rather than a permission
root or a display name. This list controls the shared depositor only.

## Depositing Notes

![Note Depositor with an XP bottle and a signed Tokens note in the input slots and an emerald Deposit button at the top](../assets/images/beastwithdraw-note-depositor.png)

1. Open the menu and put notes in its open input slots.
2. Click the Deposit button.
3. Check the per-currency result and any skipped-item messages.

The depositor accepts recognised BeastWithdraw notes with valid note data and
an allowed type. Ordinary items and unsupported note types cannot be placed in
the input field through normal menu interactions.

Redemption applies each note's tax and checks its permission, expiry, and
applicable world restrictions. Expired notes are destroyed. A blocked or failed
deposit does not count as a successful redemption. Cash notes use verified
Vault transactions. Heart notes respect capacity and can be partially redeemed.
The mcMMO integration checks capacity and skill rules.

Unredeemed items remain available in the menu or are returned when it closes.
On close, remaining input items return to the player's inventory. Overflow is
dropped at the player. `GUI.CloseAfterDeposit: true` closes the menu after at
least one note is successfully deposited, so other unredeemed input items are
returned at that point.

Shared feedback comes from `Lang/<language>.yml -> Depositor.*`. Messages can
report invalid items, unsupported types, missing permission, failed
transactions, full balances, and world restrictions. Expiry feedback follows
the note's [expiry policy](../notes/policies.md).

## Layout

All slot numbers are **one-based**. The bundled shared layout uses:

| Setting | Default |
| --- | --- |
| `GUI.Size` | `54` slots. |
| `GUI.DepositSlots` | `11–17`, `20–26`, and `29–35`: a centered 21-slot field. |
| `GUI.Items.DepositButton.Slot` | `5`, top-middle. |
| `GUI.Items.CloseButton.Slot` | `50`, bottom-middle. |
| `GUI.CloseAfterDeposit` | `true`. |

Configure `GUI.Title`, the buttons under `GUI.Items`, and the background under
`GUI.EmptySlot`. Input slots and action buttons take precedence over filler
items. Keep buttons outside the input field and run `/beastwithdraw doctor`
after changing positions.

## Per-Type Depositors

Each loaded note type has a sibling `Withdraws/<type-folder>/Depositor.yml`.
These files are disabled by default. Enabling one registers a direct command
that accepts **only that type**, regardless of the shared `AcceptedTypes` list.

For example, edit `Withdraws/CashNote/Depositor.yml`:

```yaml
Enabled: true
Command:
  Name: "cashnotedeposit"
  Aliases:
    - "cashdepositor"
    - "cashdepositnotes"
GUI:
  Title: "&8Cash Note Depositor"
  CloseAfterDeposit: false
```

Per-type `GUI.*` values override `deposit-settings.yml`. Missing values fall
back to the shared layout. Enabling a direct profile does not require the
shared `/depositnotes` profile to be enabled.

Opening permissions use the public currency permission root plus
`.Depositor.Use`, for example:

```text
BeastWithdraw.CashNote.Depositor.Use
BeastWithdraw.XpBottle.Depositor.Use
BeastWithdraw.BeastTokens.<currency_id>.Depositor.Use
BeastWithdraw.BeastLifeSteal.Depositor.Use
BeastWithdraw.BeastMcMMORedeem.Depositor.Use
BeastWithdraw.PlayerPointsNote.Depositor.Use
```

These permissions are fixed in code. The direct menu's opening permission is
separate from `BeastWithdraw.Depositor.Use`, and the note's `Redeem` permission
is still checked. See the [command list](../commands/player-commands.md) for
the default command names.

## Separate mcMMO Skill Depositor

Ordinary BeastMcMMORedeem credits use `Withdraws/BeastMcMMORedeem/Depositor.yml`.
Skill-bound notes have a separate file:

```text
Withdraws/BeastMcMMORedeem/Depositer-Skills.yml
```

The spelling **`Depositer-Skills.yml`** is intentional. Set its `Enabled` value
to `true` to register `/mcmmoskilldeposit`, with aliases
`/mcmmoskilldepositor` and `/mcmmoskilldepositnotes`. Its opening permission is
`BeastWithdraw.BeastMcMMORedeem.Depositor.Skill.Use`. It accepts skill-bound
notes and restores their stored skill progress, rather than adding unrestricted
redeem credits.

## Sounds And Animation

The shared `Sounds` section controls click and menu-open sounds.
`Animations.Open.Enabled` defaults to `false`. The animation section supports
the same reveal orders, staged placeholders, timing, click locking, and sounds
as the [withdraw menu](withdraw.md#sounds-fillers-and-opening-animation).

Fillers support `ALL`, `BORDER`, `TOP`, `BOTTOM`, `TOP_BOTTOM`, `LEFT`, `RIGHT`,
`SIDES`, `RECTANGLE`, and `CHECKERBOARD`. Temporary animation filler items are
not returned to players when the menu closes.

Reload with `/beastwithdraw reload` after changing the command, accepted types,
layout, or animation settings. If a valid note cannot be deposited, check its
loaded integration, redemption permission, world policy, expiry, and remaining
balance capacity before changing its item appearance.
