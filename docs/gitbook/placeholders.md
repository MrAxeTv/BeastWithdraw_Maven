# Placeholders

BeastWithdraw replaces placeholders in the context that supplies their values.
A token supported in a transaction message is not automatically supported in
every item name, menu title, or language entry. Keep spelling, case, hyphens,
and underscores exactly as shown.

These are built-in replacements and do not require PlaceholderAPI. The current
plugin does not register a public `%beastwithdraw_...%` expansion or pass all
text through arbitrary PlaceholderAPI expansions. BeastTokens' public
placeholders belong to BeastTokens and are separate from this reference.

## Shared Messages and Menu Text

| Placeholder | Meaning | Where supplied |
| --- | --- | --- |
| `%prefix%` | `Prefix` from the active `Lang/<language>.yml`. | Messages sent through the plugin's message helper and GUI text. |
| `%player%` | Player receiving the message or viewing the menu, unless that action already supplied a target name. | Player messages and GUI text. |
| `%type%` | Handler's display/config name. For skill-note text, the selected skill. | Note text, handler-based GUI text, policy messages, and handler-formatted transaction messages. |
| `%type_id%` | Internal note handler ID. | Text processed with a note-handler context. |
| `%withdraw_command%` | That handler's command name, without `/`. | Text processed with a note-handler context. |

The shared depositor has no single currency until a note is processed. Do not
expect `%type%` or a balance to resolve in every shared depositor title or
decorative item. CashNote and XP transaction messages also do not all receive
the handler-metadata pass. Use the transaction-specific tokens below there.

## Number Formatting

In each type's withdraw file, `Settings.Messages.CurrencySymbol` and
`Settings.Messages.Format` control formatted monetary/point values. The format
string supports:

| Placeholder | Meaning |
| --- | --- |
| `%symbol%`, `%currency_symbol%` | Configured currency symbol. |
| `%amount%`, `%currency%` | Number formatted using that type's number settings. |
| `%amount_raw%`, `%currency_raw%` | Raw numeric value without display formatting. |

For example:

```yaml
Settings:
  Messages:
    CurrencySymbol: "&a$"
    Format: "%symbol%%amount%"
```

These are replacements **inside the format string**, not a promise that every
message supports `%currency%` or `%currency_raw%`. See
[Note Customization](notes/customization.md) for number and item settings.

## Note Names and Lore

Use these in `Settings.Name`, `Settings.Lore`, `Settings.Player.*`,
`Settings.Server.*`, and their Plus amount-override equivalents:

| Placeholder | Meaning |
| --- | --- |
| `%player%` | Stored owner/signer text used to create the item. |
| `%amount%` | Formatted value of one note. |
| `%amount_raw%` | Raw value of one note. |
| `%tax%` | Tax percentage stored on the note, displayed as a percentage. |
| `%level-amount%` | XP-level equivalent calculated from the stored amount. Useful for XP bottles. |
| `%type%`, `%type_id%`, `%withdraw_command%` | Handler metadata described above. |

Integration-specific replacements below also apply to their own note text.
`%player%` on an existing item is not a live placeholder for its current holder.

A lore line containing `%tax%` is used as the insertion point for
`Settings.Tax.Lore` when tax is positive. At zero tax, that marker line is
removed. In note text, the percentage display is rounded to a whole percent.
The stored tax value remains separate from the display text.

`Settings.CustomName`, the name over a dropped item, receives note amount and
handler replacements. In that drop-name context `%player%` is the player who
dropped it, and the renderer supplies zero for tax. It is not a live balance
display. Plus skull textures also support `%player%` as the supplied owner name.

## Withdraw and Redeem Messages

These belong to `Settings.Messages` in the relevant withdraw file. Each message
receives only values needed for its action:

| Placeholder | Message context and meaning |
| --- | --- |
| `%amount%` | Withdrawal value per note. For ordinary redeem messages, the per-note credited value after tax. Validation messages may use the requested total instead. |
| `%stack%` | Stack label, empty for one note. For multiple notes, formatted with `Lang/<language>.yml -> PlaceHolder.StackSize`. |
| `%stacked-amount%` | Total withdrawn note value, or total credited value after tax on redemption. |
| `%balance%` | Available balance in help/failure messages, or balance after the completed transaction. |
| `%tax%` | Tax **amount per note** in redeem messages, not the percentage shown in item lore. |
| `%stacked-tax%` | Total tax amount for the redeemed stack. |
| `%fee%` | Withdrawal fee amount in the fee message. |
| `%min-amount%`, `%max-amount%` | Applicable minimum/maximum in their validation messages. |
| `%stack%` in `MaxStackSize` | Numeric maximum stack size, rather than the normal stack label. |
| `%level-amount%`, `%level-tax%` | XP-level equivalents in the XP messages that calculate them. `%level-tax%` is a redeem-message value. |
| `%capacity%` | Remaining redeem capacity in the capacity error message. |
| `%usage%` | Full confirmation command in BeastLifeSteal's `ConfirmRequired` message. `%amount%` there is the total requested hearts. |

mcMMO skill redemption also supplies `%total%` for the total face value before
tax. Its successful redeem messages use `%amount%` for the per-note credited
value and `%stacked-amount%` for the credited total.

Inside `PlaceHolder.StackSize`, `%amount%` means the **number of notes**. The
default `%amount%x ` becomes a label such as `5x `.

## General and Admin Language Messages

These are action-specific values in the active `Lang/<language>.yml`:

| Language entry | Additional replacements |
| --- | --- |
| `Withdraws.CantFind`, `Withdraws.NotOnline` | `%player%`: requested target name. |
| `Withdraws.InvalidNumber` | `%amount%`: the invalid input. |
| `Withdraws.Admin.Given` | `%player%`: recipient, or `everyone` for give-all. `%amount%`: per-note value. `%stack%`: stack label. `%type%`: note ID. |
| `Withdraws.Admin.UnknownAmountOverride` | `%override%`: requested override ID. `%type%`: note ID. |
| `Withdraws.RequiredItem.Missing` | `%amount%`: required item count. `%item%`: required item display name. |

Recipient `Settings.Messages.RewardReceived` messages supply `%amount%`,
`%stack%`, and `%balance%`, plus the handler's integration replacements.

## Withdraw Menus — Plus

The type selector supplies `%type%`, `%type_id%`, `%withdraw_command%`, and
`%balance%` for each type button. The amount editor supplies the following to
its configured controls and text:

| Placeholder | Meaning |
| --- | --- |
| `%selected_amount%`, `%selected_amount_raw%` | Selected value per note, formatted/raw. |
| `%selected_stack%`, `%stack%` | Selected number of notes as a number. |
| `%selected_total%`, `%selected_total_raw%` | Selected amount multiplied by stack, formatted/raw. |
| `%amount%`, `%button_amount%` | Amount for the control's current amount context. Adjustment controls replace `%amount%` with their change size. |
| `%total_amount%`, `%stacked_amount%` | Total selected note value. These use underscores, unlike transaction `%stacked-amount%`. |
| `%balance%`, `%balance_raw%` | Current balance for the selected currency or skill. |
| `%max_amount%`, `%max_amount_raw%` | Maximum selectable value per note for the current stack. |
| `%min_amount%`, `%max_limit%` | Applicable configured/permission minimum and maximum. |
| `%remaining_balance%`, `%remaining%` | Estimated balance after the selected total and withdrawal fee. |
| `%tax%`, `%tax_percent%` | Percentage applied to the created notes. |
| `%tax_amount%`, `%stacked_tax_amount%` | Calculated tax per note / for the selected stack. |
| `%fee%`, `%fee_each%` | Total withdrawal fee / fee for one note. |
| `%required_item_enabled%` | `true` or `false`. |
| `%required_item%`, `%required_amount%` | Required item name and required count for the selected stack. |
| `%change%`, `%change_raw%` | Amount adjustment button's change, formatted/raw. |
| `%stack_change%` | Stack adjustment button's change. `%change%` on that button also means its stack change. |

Lines containing `%required_item%` or `%required_amount%` are hidden when the
selected type does not require an item. The amount preview itself is the
actual note appearance and follows the **note placeholders**, not a separate
GUI item name/lore definition.

The mcMMO credit/skill selector additionally supplies `%skill%`,
`%credit_balance%`, `%skill_balance%`, `%skill_count%`, `%page%`, and
`%max_page%`. Page numbers are one-based. Skill text is empty on the general
credit choice. The selected-skill amount editor also supplies `%skill%`,
`%skill_balance%`, and `%credit_balance%`.

See [Withdraw Menu](menus/withdraw.md) for the corresponding configuration paths.

## Depositor Results — Plus

Successful `Depositor.Deposited` and `Depositor.DepositedAndTax` language
messages are rendered per deposited type:

| Placeholder | Meaning |
| --- | --- |
| `%type%` | Deposited type name. |
| `%notes%`, `%items%` | Number of deposited notes. |
| `%total%` | Total face value before tax. |
| `%tax%` | Total deducted tax. |
| `%amount%` | Total credited amount after tax. |
| `%balance%` | Balance after depositing. |

`Depositor.Skipped*` messages supply `%items%` for the skipped count.
These result values are not automatically available on idle depositor buttons.
See [Depositor](menus/depositor.md).

## BeastTokens Metadata

The following work in BeastTokens note text, currency-aware messages and menus,
and `Settings.CurrencyAliases` templates:

| Placeholder | Meaning |
| --- | --- |
| `%currency_id%`, `%currencyid%` | Original currency ID, such as `Gems`. |
| `%currency_id_lower%` | Lowercase currency ID, such as `gems`. |
| `%currency_name%`, `%currency_display_name%` | Currency display name. |
| `%currency_symbol%`, `%symbol%` | Currency symbol loaded from BeastTokens. |
| `%currency_prefix%` | Currency prefix loaded from BeastTokens. |
| `%currency_withdraw_command%`, `%withdraw_command%` | The currency's BeastWithdraw command without `/`. |

## BeastMcMMORedeem Metadata — Plus

| Placeholder | Meaning |
| --- | --- |
| `%credits_name%` | `mcMMO Redeem Credits`. |
| `%credits_name_lower%` | `mcMMO redeem credits`. |
| `%credits_withdraw_command%` | Configured credit-withdraw command without `/`. |
| `%skill%`, `%SKILL%`, `%type%`, `%TYPE%` | Selected skill name when a skill-note context is supplied. |

## Policy Messages — Plus

All paths below are in the relevant type's withdraw file. Handler metadata
also applies to these policy messages.

| Configuration path | Placeholders |
| --- | --- |
| `Settings.WorldRestrictions.Message` | `%world%`: current world. `%allowed_worlds%` / `%blocked_worlds%`: comma-separated configured lists. `%action%`: `withdraw` or `redeem`. |
| `Settings.WithdrawalLimit.Message` | `%limit%`: window limit. `%used%`: already withdrawn. `%remaining%`: available allowance. `%requested%`: attempted total. `%window%`: window duration. `%reset_in%`: retry delay, or `reduce the amount` when waiting cannot make the requested amount valid. |
| `Settings.NoteExpiry.Lore` | `%time%`, `%expires_in%`: remaining lifetime. `%expires_at%`: expiry date/time using the configured date format and the server JVM's local timezone. |
| `Settings.NoteExpiry.Message` | `%stack%`, `%notes%`: number of expired notes, as a number. |

`%remaining%` in a withdrawal-limit message is the remaining rolling allowance.
In the withdraw editor it means estimated remaining balance. Expiry lore is a
separate rendered line and does not receive every ordinary message replacement.
See [Note Policies](notes/policies.md).
