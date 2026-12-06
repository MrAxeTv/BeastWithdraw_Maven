# Java API

The Bukkit/Spigot implementation exposes this small static integration facade:

```java
me.mraxetv.beastwithdraw.api.BeastWithdrawAPI
```

It provides a **BeastTokens withdrawal bridge**. It is not a general balance,
note-creation, or note-redemption service. The methods below are the public
facade present in this source.

## Compile And Load

Compile against the matching BeastWithdraw server JAR using Maven `provided`
or Gradle `compileOnly`. Do not shade BeastWithdraw classes into your plugin.
This project does not define a standalone BeastWithdraw API module or establish
a public Maven repository for these classes. Use the supplied JAR or a matching
local build rather than assuming a remote Maven coordinate is available.

Declare the server dependency in your integration's `plugin.yml`:

```yaml
depend: [BeastWithdraw]
```

Both editions use the Bukkit plugin name `BeastWithdraw`. For an optional
integration, use `softdepend: [BeastWithdraw]`, check that the plugin is enabled,
and load your BeastWithdraw-specific classes only when the dependency is
present. BeastWithdraw itself requires BeastLib.

## Delegate A BeastTokens Withdrawal

```java
public static boolean handleBeastTokensWithdraw(
        CommandSender sender,
        String currencyId,
        String[] beastTokensArgs)
```

Example inside an already loaded integration, on the server thread:

```java
import me.mraxetv.beastwithdraw.api.BeastWithdrawAPI;
import org.bukkit.entity.Player;

public boolean forwardTokenWithdrawal(Player player) {
    return BeastWithdrawAPI.handleBeastTokensWithdraw(
            player, "Tokens", new String[] {"withdraw", "100", "2"});
}
```

This forwards a request for two notes of `100` Tokens through the registered
BeastWithdraw currency command. The first argument is stripped if it is
`withdraw` or `note`, ignoring case. Arguments already beginning with the
amount can also be passed directly. A `null` or empty argument array becomes
an empty command argument array, allowing the command to show its help.

| Return value | Meaning |
| --- | --- |
| `false` | No matching loaded currency handler or withdrawal command was available. |
| `true` | The request was forwarded to the command. |

{% hint style="warning" %}
`true` is **not a transaction-success receipt**. The command can reject the
request because of permissions, invalid input, insufficient balance, inventory
conditions, or note policies. Do not issue an external reward or debit solely
because this method returned `true`.
{% endhint %}

Use an explicit currency ID. Lookup is case-insensitive. A nonempty unknown ID
does not substitute a different currency. A null/blank lookup selects the
default BeastTokens handler when one exists. Only enabled, registered currency
handlers are available. See [BeastTokens setup](../hooks/overview.md#beasttokens-currencies).

## Forward Tab Completion

```java
public static List<String> tabCompleteBeastTokensWithdraw(
        CommandSender sender,
        String currencyId,
        String[] beastTokensArgs)
```

It strips a leading `withdraw` or `note` in the same way, then delegates to the
matching command's completion method. It returns `null` when the currency or
command is unavailable. An available command with no suggestions returns an
empty list. Preserve that distinction when choosing your own fallback
completions.

## Refresh Currency Handlers

```java
public static boolean refreshBeastTokensCurrencies()
```

Call this after the BeastTokens currency registry changes if your integration
needs BeastWithdraw to rebuild its currency handlers. Existing BeastTokens
withdrawal commands and aliases are unregistered and rebuilt from the current
enabled writable currencies, generating missing per-currency configuration
files as needed.

It returns `false` if BeastWithdraw or its withdraw manager is unavailable.
Otherwise it returns `true` after requesting the refresh. If invoked off the
primary thread, the underlying refresh is scheduled onto the server thread.
The return value does not mean that scheduled work has finished or that any
particular currency was registered.

## Threading And Lifecycle

Run withdrawal delegation and tab completion on the ordinary Bukkit server
thread. They operate on player state, commands, inventories, and external
currency handlers. The facade does not make these operations asynchronous.

Use the facade after BeastWithdraw has enabled. Its reload recreates managers
and handlers, so avoid retaining internal handler objects across reloads or
currency refreshes. The facade resolves the current manager for each call.

For direct player redemption notifications and cancellation, see
[events](events.md). There is no published facade method here to redeem an
arbitrary `ItemStack`, and firing a redeem event manually is not a validated
replacement for the normal player interaction path.
