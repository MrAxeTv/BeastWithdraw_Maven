# Common Issues

Start with `/beastwithdraw version` to confirm the installed edition. Run `/beastwithdraw doctor` to check configuration issues such as invalid slots, amounts, or materials. The [admin command reference](../commands/admin-commands.md) lists the required permissions.

| What you see | What to check |
| --- | --- |
| BeastWithdraw asks for a BeastLib update | Install a compatible [BeastLib release](https://modrinth.com/plugin/beastlib) and restart. An old BeastLib installation can leave only commands that display the update warning. |
| Cash command is missing | Check `Settings.Withdraws.CashNote.Enabled` and whether Vault is enabled. |
| Cash command exists but the balance is unavailable | Check that your economy plugin registers a provider with Vault. Restart after adding or replacing either dependency. |
| A token command is missing | Check the currency is writable and loaded in BeastTokens, then review the [per-currency integration settings](../hooks/overview.md). |
| Withdraw or deposit menu is missing | Confirm Plus, the relevant menu's `Enabled` setting, and the [menu permission](../permissions.md). Per-type commands also have their own enable switches. |
| A command says you lack permission | Check the exact [permission node](../permissions.md) for the loaded type. Test with the affected player's account because an operator may have extra grants. |
| A note cannot be used in a world | Review the type's `Settings.WorldRestrictions` and check both action flags. A blacklist entry takes priority over an allowlist entry. |
| A note vanished when you tried to redeem it | Check whether it had an expiry timestamp. The plugin destroys expired notes on use and reports expiry with the configured message. [Note expiry](../notes/policies.md) |
| A withdrawal amount was refused | Check the type's min/max, the player's balance and any fee, required item matches, and the rolling withdrawal cap on Plus. |
| The redemption amount is lower than the amount on the note | Check the tax stored on the note and confirm how many items were redeemed. Sneak while using the note to redeem a stack if you have the stacked redemption permission. |
| Custom textures show as regular Minecraft items | Confirm Plus, the client resource pack and Minecraft version, material, and model data. [Resource pack setup](../resource-pack.md) |
| Changing the language did not change item names or menus | `Lang/` controls shared chat messages. Edit the appropriate type or menu config to change item or layout text. [Languages](../getting-started/languages.md) |

## Check one transaction

1. Reproduce the issue with one newly created note on a test account.
2. Record the note type, amount, world, player permissions, and exact command or interaction.
3. Enable the [relevant transaction log](../getting-started/configuration.md#transaction-logs) and compare the amount, tax, fee, and resulting balance with the player's message.
4. If the note went through a shop, inventory manager, or storage plugin first, test a note that stayed in the player's inventory. BeastWithdraw needs the item's stored metadata to identify and redeem it.
