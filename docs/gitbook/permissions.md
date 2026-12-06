# Permissions

BeastWithdraw checks separate permissions for withdrawing, redeeming, and
opening menus. Permission names use the public integration roots below, which
can differ from command names and admin note IDs.

## Permission Roots

Replace `<root>` in the next table with one of these values:

| Note type | Permission root | Edition |
| --- | --- | --- |
| XP bottles | `BeastWithdraw.XpBottle` | Free and Plus |
| Vault money | `BeastWithdraw.CashNote` | Free and Plus |
| BeastTokens currency | `BeastWithdraw.BeastTokens.<currency_id>` | Free and Plus |
| BeastLifeSteal hearts | `BeastWithdraw.BeastLifeSteal` | Plus |
| BeastMcMMORedeem credits and skills | `BeastWithdraw.BeastMcMMORedeem` | Plus |
| PlayerPoints | `BeastWithdraw.PlayerPointsNote` | Plus |

For example, the Tokens and Gems currency roots are
`BeastWithdraw.BeastTokens.tokens` and `BeastWithdraw.BeastTokens.gems`.
Granting access to one currency does not automatically grant another.
Do not use the old `BeastWithdraw.heartwithdraw`,
`BeastWithdraw.McMMORedeemCredits`, or `BeastWithdraw.<currency_id>` roots.

## Withdraw and Redeem Permissions

| Permission | What it allows |
| --- | --- |
| `<root>.Withdraw` | Create notes with the player's withdraw command or the withdraw GUI. |
| `<root>.Withdraw.All` | Use `all` in a withdraw command that supports it. Normal withdraw access is still required. The heart command does not accept `all`. |
| `<root>.Redeem` | Redeem that note type, including through the depositor. |
| `<root>.Redeem.Stacked` | Redeem a held stack while sneaking. Normal redeem access is still required. |
| `<root>.ByPass.Fee` | Skip the configured withdrawal fee. |
| `<root>.ByPass.Tax` | Create player-withdrawn notes with zero tax. It does not remove tax already stored on an existing note. |
| `<root>.PermissionNotes.<name>` | Select a configured min/max/tax tier under `Settings.PermissionNotes`. |

Two additional player permissions have specific roles:

| Permission | What it allows |
| --- | --- |
| `BeastWithdraw.BeastMcMMORedeem.Withdraw.Skill` | Withdraw progress from a named mcMMO skill. |
| `BeastWithdraw.XpBottle.Drop` | Create the configured XP bottle on death when `Settings.DropOnDeath` is enabled. |

Permissions do not enable a disabled integration, unlock a Plus feature in a
Free build, or bypass [world restrictions and withdrawal policies](notes/policies.md).

## Menu Permissions — Plus

| Permission | Declared default | Purpose |
| --- | --- | --- |
| `BeastWithdraw.WithdrawGui.Use` | `true` | Open the shared `/withdrawmenu`. |
| `BeastWithdraw.Depositor.Use` | `true` | Open the shared `/depositnotes`. |
| `BeastWithdraw.CashNote.WithdrawGui.Use` | `false` | Open the direct CashNote withdraw menu. |
| `BeastWithdraw.XpBottle.WithdrawGui.Use` | `false` | Open the direct XP withdraw menu. |
| `BeastWithdraw.BeastLifeSteal.WithdrawGui.Use` | `false` | Open the direct heart withdraw menu. |
| `BeastWithdraw.BeastMcMMORedeem.WithdrawGui.Use` | `false` | Open the direct mcMMO credit withdraw menu. |
| `BeastWithdraw.BeastTokens.<currency_id>.WithdrawGui.Use` | Not declared | Open that currency's direct withdraw menu. |
| `BeastWithdraw.PlayerPointsNote.WithdrawGui.Use` | `false` | Open the direct PlayerPoints withdraw menu. |
| `BeastWithdraw.CashNote.Depositor.Use` | `false` | Open the direct CashNote depositor. |
| `BeastWithdraw.XpBottle.Depositor.Use` | `false` | Open the direct XP depositor. |
| `BeastWithdraw.BeastLifeSteal.Depositor.Use` | `false` | Open the direct heart depositor. |
| `BeastWithdraw.BeastMcMMORedeem.Depositor.Use` | `false` | Open the direct mcMMO credit depositor. |
| `BeastWithdraw.BeastMcMMORedeem.Depositor.Skill.Use` | `false` | Open the direct mcMMO skill-note depositor. |
| `BeastWithdraw.BeastTokens.<currency_id>.Depositor.Use` | Not declared | Open that currency's direct depositor. |
| `BeastWithdraw.PlayerPointsNote.Depositor.Use` | `false` | Open the direct PlayerPoints depositor. |

`true` means available by default, `false` means explicitly grant it, and `op`
means operators by default. These are the declarations shipped in `plugin.yml`.
Your permissions plugin can override them. A menu also needs to be enabled in
its configuration. Per-type direct menus start disabled.

The direct-menu nodes apply to the direct commands, not to choosing a type
through the shared menu. Actual transactions still check `.Withdraw` or
`.Redeem`. The depositor checks `.Redeem` for each type. It does not require the
held-item `.Redeem.Stacked` permission for bulk deposits.

## Other Declared Defaults

The following mcMMO nodes explicitly default to `true`:

```text
BeastWithdraw.BeastMcMMORedeem.Withdraw
BeastWithdraw.BeastMcMMORedeem.Withdraw.All
BeastWithdraw.BeastMcMMORedeem.Redeem
BeastWithdraw.BeastMcMMORedeem.Redeem.Stacked
```

These explicitly default to `op`:

```text
BeastWithdraw.BeastMcMMORedeem.Withdraw.Skill
BeastWithdraw.BeastMcMMORedeem.ByPass.Fee
BeastWithdraw.BeastMcMMORedeem.ByPass.Tax
BeastWithdraw.admin.debug
BeastWithdraw.admin.doctor
```

Other transaction nodes, XP death-drop access, configurable permission-note
tiers, and most admin nodes are checked in code but have no explicit default
declaration in BeastWithdraw's `plugin.yml`. They use the server/permission
provider's fallback behavior. Grant them explicitly to intended player or staff
groups rather than assuming they are default-true permissions.

## Admin Permissions

| Permission | Command |
| --- | --- |
| `BeastWithdraw.Admin` | Root admin command permission. |
| `BeastWithdraw.admin.give` | `/beastwithdraw give` |
| `BeastWithdraw.admin.giveall` | `/beastwithdraw giveall` |
| `BeastWithdraw.admin.reload` | `/beastwithdraw reload` |
| `BeastWithdraw.admin.version` | `/beastwithdraw version` |
| `BeastWithdraw.admin.debug` | `/beastwithdraw debug` |
| `BeastWithdraw.admin.doctor` | `/beastwithdraw doctor` |

The plugin does not declare `BeastWithdraw.Admin` as a parent that grants all
admin children, or declare a `BeastWithdraw.*` wildcard. Any wildcard expansion
comes from your permission manager. Give staff the exact subcommand nodes
they need. See [Admin Commands](commands/admin-commands.md) for arguments.

## Permission-Note Tiers

Enable `Settings.PermissionNotes.Enabled` in the relevant withdraw file and
assign a matching tier, for example:

```text
BeastWithdraw.CashNote.PermissionNotes.Small
BeastWithdraw.BeastTokens.gems.PermissionNotes.Medium
```

Use one intended tier per player and type. Matching tiers overwrite the
configured min/max/tax values as they are processed. There is no separate
priority setting.

Current behavior checks whether the exact tier node is **set** for most note
types. An explicit `false` assignment can therefore still select that tier.
Remove the assignment to stop selecting it. mcMMO skill notes instead check
the node's granted value. This distinction applies to permission-note tiers,
not the normal withdraw/redeem permissions.

## Example Player Access

A group that can create and redeem CashNotes, use `all`, and redeem held stacks
needs:

```text
BeastWithdraw.CashNote.Withdraw
BeastWithdraw.CashNote.Withdraw.All
BeastWithdraw.CashNote.Redeem
BeastWithdraw.CashNote.Redeem.Stacked
```

On Plus, the shared menus are already default-true unless your permission
setup revokes them. Add `BeastWithdraw.CashNote.WithdrawGui.Use` or
`BeastWithdraw.CashNote.Depositor.Use` only when you enable and want to grant
the corresponding direct menu commands.
