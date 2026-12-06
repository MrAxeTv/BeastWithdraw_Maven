# Common Setup Flow

Start with one currency and test the complete withdrawal and redemption flow before adding menus or policies.

## Set up cash notes

1. Install Vault and an economy provider. Restart the server so Vault can discover the provider.
2. In `config.yml`, confirm `Settings.Withdraws.CashNote.Enabled: true`.
3. Open `Withdraws/CashNote/Withdraw.yml` and set `Settings.Min`, `Settings.Max`, and `Settings.MaxStackSize`. Review the fee and redeem tax before testing.
4. Run `/beastwithdraw reload` and test `/cashnote 100` with a non-admin account that has sufficient balance and the [cash-note permissions](../permissions.md).
5. Redeem the note and confirm the resulting balance. Check the [transaction logs](configuration.md#transaction-logs) if the account received less than the stored amount.

To set up a BeastTokens currency instead, follow the [BeastTokens integration](../hooks/overview.md) and edit its generated currency folder.

## Add Plus menus and policies

1. Confirm `/beastwithdraw version` identifies the Plus edition.
2. Open the [withdraw menu](../menus/withdraw.md) with `/withdrawmenu` and create a note. Place the resulting note in the [depositor](../menus/depositor.md) with `/depositnotes`, then confirm the deposit.
3. Enable one [policy](../notes/policies.md) in the note type's `Withdraw.yml`, reload, and test both an allowed and a blocked action.

For example, to disable cash withdrawals in a lobby while still allowing players to redeem cash notes there, use this section in `Withdraws/CashNote/Withdraw.yml`:

```yaml
Settings:
  WorldRestrictions:
    Enabled: true
    AllowedWorlds: []
    BlockedWorlds: [lobby]
    DisableWithdraw: true
    DisableRedeem: false
```

If you change menu slots or types, run `/beastwithdraw doctor` to check the configuration. Use the [troubleshooting guide](../troubleshooting/common-issues.md) if a command, currency, or menu is missing.
