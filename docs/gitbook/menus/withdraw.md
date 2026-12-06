# Withdraw Menu

The withdraw menu lets players choose a currency, adjust a note's value and
stack size, and confirm the withdrawal. It requires **BeastWithdraw Plus**.
The Free edition does not register these menu commands, even when their YAML
settings are enabled.

![Withdraw type selector showing the available note systems](../assets/images/BeastWithdrawPlus-Withdraw-Type-Selector-GUI.png)

[Watch the selector show the balance and command for each note type](../assets/images/beastwithdraw-withdraw-menu.gif).

## Open The Main Menu

The default command is `/withdrawmenu`. Its aliases are `/withdrawgui`,
`/notewithdraw`, and `/withdrawnotes`.

Edit `plugins/BeastWithdraw/withdraw-settings.yml`:

```yaml
Enabled: true
Command:
  Name: "withdrawmenu"
  Aliases:
    - "withdrawgui"
    - "notewithdraw"
    - "withdrawnotes"
AcceptedTypes:
  Mode: ALL
  Types: []
```

The command requires `BeastWithdraw.WithdrawGui.Use`, which defaults to
`true`. Opening the menu does not grant permission to withdraw a currency:
the player's usual currency withdrawal permission is checked on confirmation.
See [permissions](../permissions.md).

`AcceptedTypes.Mode: ALL` shows loaded withdraw systems. To restrict the shared
selector, use an explicit list:

```yaml
AcceptedTypes:
  Mode: SPECIFIC
  Types:
    - CashNote
    - XpBottle
    - tokens
```

Use **note type IDs**, not permission roots: examples include `CashNote`,
`XpBottle`, `heartwithdraw`, `McMMORedeemCredits`, and BeastTokens currency IDs
such as `tokens` or `gems`. A disabled or unavailable integration cannot appear
just because its ID is listed. This list filters the shared menu. It does not
disable ordinary withdrawal commands or separately enabled direct menus.

## Amount And Stack Controls

![Withdraw amount editor with amount, stack, preview and confirm controls](../assets/images/BeastWithdrawPlus-Withdraw-Amount-Editor-GUI.png)

Players select a value **per note** and the number of notes to create. For
example, an amount of `100` and a stack of `3` creates three notes worth `100`
each, before the configured fee and redemption tax are considered.

The amount editor provides add/remove, maximum, reset, stack controls, and a
final confirmation. Confirmation uses the ordinary withdrawal validation path:
permissions, balance, minimum/maximum, inventory space, fees, required items,
world rules, and rolling withdrawal limits still apply. XP amounts are whole
experience points, not Minecraft levels.

| Path in `withdraw-settings.yml` | Purpose |
| --- | --- |
| `Menu.Size`, `Menu.Title` | Shared type selector size and title. |
| `Menu.CenterTypeRows`, `Menu.TypeSlots` | Automatic centered type rows or configured positions. |
| `GUI.Size`, `GUI.Title` | Amount editor size and title. |
| `GUI.AmountEditor.StartingAmount`, `StartingStack` | Initial selection. |
| `GUI.AmountEditor.AdjustmentValues` | Amount changes for the configured click types. |
| `GUI.AmountEditor.StackAdjustmentValues` | Stack-size changes for the configured click types. |
| `GUI.Items.*` | Information, adjustment, reset, maximum, confirm, back, and close controls. |
| `GUI.CloseAfterWithdraw` | Whether a successful withdrawal closes the editor. |
| `GUI.RequiredItemSlots` | Input slots used when a required base item is enabled. |

{% hint style="info" %}
Inventory positions are **one-based**: slot `1` is the top-left slot. Keep
buttons and input slots within the configured size. Run `/beastwithdraw doctor`
after changing a layout.
{% endhint %}

`GUI.Items.AmountItem` previews the actual selected note. Its appearance comes
from that currency's `Settings.*` and `Settings.AmountOverrides.*`, including
the selected amount tier. Change the note configuration to change this preview.
The preview control itself only needs its enabled state and slot. See
[note customization](../notes/customization.md) and
[menu placeholders](../placeholders.md).

## Direct Per-Type Menus

Each currency can register its own menu command. In
`Withdraws/CashNote/Withdraw.yml`, for example:

```yaml
WithdrawGUI:
  Enabled: true
  Command:
    Enabled: true
    Name: "cashnotewithdrawgui"
    Aliases:
      - "cashgui"
      - "moneywithdrawgui"
  GUI:
    Title: "&8Cash Note Withdraw"
    CloseAfterWithdraw: false
```

Both `WithdrawGUI.Enabled` and `WithdrawGUI.Command.Enabled` must be `true` to
register that direct command. These options default to `false`. They do not
prevent the same currency from being selected through `/withdrawmenu`.

Per-type values under `WithdrawGUI.GUI` override the shared `GUI` values.
Missing values fall back to `withdraw-settings.yml`. The main menu also uses
the selected type's profile when it opens the amount editor.

| Default direct command | Opening permission |
| --- | --- |
| `/cashnotewithdrawgui` | `BeastWithdraw.CashNote.WithdrawGui.Use` |
| `/xpbottlewithdrawgui` | `BeastWithdraw.XpBottle.WithdrawGui.Use` |
| `/<currency_id_lower>withdrawgui` | `BeastWithdraw.BeastTokens.<currency_id>.WithdrawGui.Use` |
| `/heartwithdrawgui` | `BeastWithdraw.BeastLifeSteal.WithdrawGui.Use` |
| `/mcmmocreditwithdrawgui` | `BeastWithdraw.BeastMcMMORedeem.WithdrawGui.Use` |
| `/playerpointswithdrawgui` | `BeastWithdraw.PlayerPointsNote.WithdrawGui.Use` |

Opening permissions are fixed in code, not configured through
`Command.Permission`. Grant the appropriate withdrawal permission as well.
The main opening permission and a direct menu's opening permission are separate.

## mcMMO Credit And Skill Selector

With BeastMcMMORedeem enabled, the menu can offer both ordinary redeem credits
and existing mcMMO skill progress. The extra selector appears when:

- BeastMcMMORedeem's skill-note exchange is available and enabled.
- `Withdraws/BeastMcMMORedeem/Withdraw-Skill.yml -> Settings.Enabled` is `true`.
- `withdraw-settings.yml -> Menu.McMMORedeemSkillMenu.Enabled` is `true`.
- The player has `BeastWithdraw.BeastMcMMORedeem.Withdraw.Skill` and at least one
  supported skill is available.

Configure the selector's `SkillOrder`, `SkillSlots`, `SkillIcons`, buttons,
pagination, and title under `Menu.McMMORedeemSkillMenu`. The credit option uses
the credit balance. A skill option shows that skill's balance and produces a
note bound to that skill. The amount editor's Back button returns to the
selector. Skill note appearance and policies come from `Withdraw-Skill.yml`.

Without the skill-selector conditions, the ordinary credit menu remains
available. There is no separate bundled direct skill-withdraw GUI command.
Players select the skill through the BeastMcMMORedeem menu.

## Required Base Items

`withdraw-settings.yml -> RequiredItem` optionally requires an existing item
when creating notes. For example, requiring one paper per note:

```yaml
RequiredItem:
  Enabled: true
  Consume: true
  Amount: 1
  AmountPerNote: true
  Match:
    Material: PAPER
    RequireDisplayName: false
    RequireLore: false
    RequireCustomModelData: false
```

The requirement applies to ordinary withdrawal commands as well as menu
confirmation. `Consume: false` checks possession without consuming the item.
`AmountPerNote: false` requires the amount once per withdrawal instead of once
per created note. A currency can replace the global requirement with
`Settings.RequiredItem.OverrideGlobal: true` and its own
`Settings.RequiredItem.*` values in `Withdraw.yml`.

When enabled, the amount editor accepts matching items in its input slots and
rejects unrelated items. Remaining input items are returned when the player
closes or leaves the editor.

## Sounds, Fillers And Opening Animation

Set `Sounds.Enabled`, `Sounds.Click`, and `Sounds.MenuOpen` in
`withdraw-settings.yml`. `Animations.Open.Enabled` defaults to `false`.
Supported reveal types are `SLIDE_LEFT_TO_RIGHT`, `SLIDE_RIGHT_TO_LEFT`,
`SNAKE`, `DIAGONAL_WAVE`, `CENTER_OUT`, `SPIRAL`, `RANDOM_POP`, and `RAIN`.

Use `Animations.Open.Triggers` to choose the main menu, mcMMO selector, or
amount menu. Timing, items revealed per tick, placeholder items, click locking,
and animation sounds are configurable in the same section. `AnimateEmptySlots`
controls whether the whole top inventory is staged before its contents appear.

`Menu.EmptySlot` and `GUI.EmptySlot` support `ALL`, `BORDER`, `TOP`, `BOTTOM`,
`TOP_BOTTOM`, `LEFT`, `RIGHT`, `SIDES`, `RECTANGLE`, and `CHECKERBOARD` patterns.

After edits, use `/beastwithdraw reload`, then test with a player who has the
intended permissions. See [common issues](../troubleshooting/common-issues.md)
if a command is absent or a note type does not appear.
