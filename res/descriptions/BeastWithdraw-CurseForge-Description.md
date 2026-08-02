![BeastWithdraw](https://media.forgecdn.net/attachments/1835/373/3-0-png.png)

# BeastWithdraw

## Advanced XP, Money & [BeastTokens](https://www.spigotmc.org/resources/beasttokens-custom-currency.20806/) Withdrawal Plugin

⭐ [**BeastWithdraw**](https://www.curseforge.com/minecraft/bukkit-plugins/beastwithdraw-multy-withdraw) is a powerful and customizable withdrawal system that lets players convert server balances into physical note items.

Players can withdraw **XP, money, and [BeastTokens](https://www.spigotmc.org/resources/beasttokens-custom-currency.20806/) currencies** into redeemable bottles or notes, all stored safely using **NBT data**.

Perfect for **Survival**, **Prison**, **RPG**, and **Economy** servers that need a simple, safe, and lightweight withdrawal plugin.

## ⚠️ Required Dependency

❗ [BeastWithdraw](https://www.curseforge.com/minecraft/bukkit-plugins/beastwithdraw-multy-withdraw) **requires [BeastLib](https://www.curseforge.com/minecraft/bukkit-plugins/beastlib)** to run.

**Download [BeastLib](https://www.curseforge.com/minecraft/bukkit-plugins/beastlib) on CurseForge.**

## ✨ Free Version Features

- ✅ Withdraw **XP into XP Bottles**
- ✅ Withdraw **money into Cash Notes**
- ✅ Withdraw **[BeastTokens](https://www.spigotmc.org/resources/beasttokens-custom-currency.20806/) currencies** into notes
- ✅ Redeem **single notes** or **entire stacks by sneaking**
- ✅ Configurable **minimum and maximum withdrawal limits**
- ✅ Permission-based **withdrawal limits and note groups**
- ✅ Optional **redeem tax**
- ✅ Optional **withdrawal fee**
- ✅ **Formatted values** in item names, lore, and messages
- ✅ Custom note **material, name, lore, glow, flags, and enchants**
- ✅ Admin-created notes with an optional **signer, stack size, and tax**
- ✅ Safe **NBT storage** for note values and note types
- ✅ Protection against **crafting, grindstone use, villager trading, and unsafe note usage**
- ✅ Configurable **withdrawal and redemption sounds**
- ✅ Drop XP bottles on **player death**
- ✅ Transaction logging to the **console, combined files, and per-type log files**
- ✅ Config doctor command for **invalid materials, invalid limits, and common configuration issues**
- ✅ Update notifications
- ✅ Readable, documented YAML configuration files

More features are actively being added. Suggestions are always welcome!

## 🚀 Upgrade to [BeastWithdraw Plus](https://www.spigotmc.org/resources/beastwithdraw-plus-multy-withdraw.130867/)

Want the complete premium system with GUIs, extra integrations, and resource-pack visuals?

**Get [BeastWithdraw Plus](https://www.spigotmc.org/resources/beastwithdraw-plus-multy-withdraw.130867/) on SpigotMC.**

### Plus version features

- ⭐ **Withdraw GUI**
- ⭐ **Deposit GUI**
- ⭐ **BeastLifeSteal heart notes**
- ⭐ **BeastMcMMORedeem credit notes**
- ⭐ **mcMMO skill-bound notes**
- ⭐ **Custom model data** on XP, Cash, [BeastTokens](https://www.spigotmc.org/resources/beasttokens-custom-currency.20806/), and all note types
- ⭐ **Amount-based item overrides** for resource-pack note tiers
- ⭐ **Skull texture note items**
- ⭐ **Required base items** before creating notes
- ⭐ **GUI opening animations**
- ⭐ **GUI click and opening sounds**
- ⭐ **[Shopkeepers integration](https://www.spigotmc.org/resources/shopkeepers.80756/)** for trading signed withdrawal items
- ⭐ Priority support and faster updates
- ⭐ **PlayerPoints notes**

## 🎨 Optional Minecraft 26.2 Resource Pack

[BeastWithdraw Plus](https://www.spigotmc.org/resources/beastwithdraw-plus-multy-withdraw.130867/) includes ready-to-use configuration examples for an optional **128×128 Minecraft Java 26.2 resource pack**. It supplies a regular model plus **small, medium, large, premium, and legendary** amount-tier textures for XP bottles, cash notes, [BeastTokens](https://www.spigotmc.org/resources/beasttokens-custom-currency.20806/), heart satchels, mcMMO credits, mcMMO skill books, and PlayerPoints vouchers.

The pack is distributed as a separate optional download. **Custom model data and automatic amount-tier visuals require [BeastWithdraw Plus](https://www.spigotmc.org/resources/beastwithdraw-plus-multy-withdraw.130867/).** Five-tier amount overrides are enabled by default in fresh Plus configurations; servers that do not distribute the pack can disable them per withdraw type.

![BeastWithdraw Plus optional resource-pack item preview](https://raw.githubusercontent.com/MrAxeTv/BeastWithdraw_Maven/master/res/BeastWithdraw-ResourcePack-Preview-Polished.png)

*[BeastWithdraw Plus](https://www.spigotmc.org/resources/beastwithdraw-plus-multy-withdraw.130867/) resource-pack preview. Includes Plus-only BeastLifeSteal, BeastMcMMORedeem, and PlayerPoints visuals.*

## ⚖️ Free vs Plus Feature Comparison

![Comparison of features included with free BeastWithdraw and BeastWithdraw Plus](https://cdn.modrinth.com/data/cached_images/744e35d9b0f6a1b647594b65381af974790fa480.png)

## 📦 Installation

1. Download `BeastWithdraw.jar`.
2. Place it in your server's `plugins` folder.
3. Install [BeastLib](https://www.curseforge.com/minecraft/bukkit-plugins/beastlib).
4. Install any optional supported plugins you want to use.
5. Restart your server.

The plugin will generate its configuration files automatically.

## 🔌 Supported Plugins

### Required

- [BeastLib](https://www.curseforge.com/minecraft/bukkit-plugins/beastlib)

### Free optional integrations

- Vault
- EssentialsX or another Vault-compatible economy
- [BeastTokens](https://www.spigotmc.org/resources/beasttokens-custom-currency.20806/)

### Plus optional integrations

- BeastLifeSteal — **Plus version feature**
- BeastMcMMORedeem — **Plus version feature**
- [Shopkeepers](https://www.spigotmc.org/resources/shopkeepers.80756/) — **Plus version feature**
- PlayerPoints — **Plus version feature**

## 🎮 Player Commands

### XP Bottles

```text
/xpbottle <xp> [stack]
/xpbottle all [stack]
/xpbottle <levels>L [stack]
```

Withdraw a specific XP amount, all available XP, or an amount based on levels—for example, `/xpbottle 10L`.

### Cash Notes

```text
/cashnote <amount> [stack]
/cashnote all [stack]
/withdraw <amount> [stack]
/withdraw all [stack]
```

`/withdraw` is an alias for the cash note command.

### [BeastTokens](https://www.spigotmc.org/resources/beasttokens-custom-currency.20806/) Currency Notes

[BeastWithdraw](https://www.curseforge.com/minecraft/bukkit-plugins/beastwithdraw-multy-withdraw) creates one withdrawal command for each [BeastTokens](https://www.spigotmc.org/resources/beasttokens-custom-currency.20806/) currency.

```text
/tokenswithdraw <amount> [stack]
/tokenswithdraw all [stack]
/gemswithdraw <amount> [stack]
/gemswithdraw all [stack]
```

## 🛠️ Admin Commands

```text
/beastwithdraw give <player> <type> <amount> [stack] [tax] [signer] [-s]
/beastwithdraw giveAll <type> <amount> [stack] [tax] [signer] [-s]
/beastwithdraw reload
/beastwithdraw version
/beastwithdraw help
/beastwithdraw doctor
/beastwithdraw debug
```

`/beastwithdraw version` identifies the installed Free or Plus edition and provides clickable links to [BeastWithdraw Free on Modrinth](https://modrinth.com/plugin/beastwithdraw) and [BeastWithdraw Plus on SpigotMC](https://www.spigotmc.org/resources/beastwithdraw-plus-multy-withdraw.130867/).

### Free note type IDs

```text
XpBottle
CashNote
<beasttokens_currency_id>
```

**[BeastTokens](https://www.spigotmc.org/resources/beasttokens-custom-currency.20806/) examples:**

```text
/beastwithdraw give MrAxeTv tokens 100
/beastwithdraw give MrAxeTv gems 500
```

## 🔐 Permissions

### Withdraw

```text
BeastWithdraw.XpBottle.Withdraw
BeastWithdraw.CashNote.Withdraw
BeastWithdraw.BeastTokens.<currency_id>.Withdraw
```

### Withdraw All

```text
BeastWithdraw.XpBottle.Withdraw.All
BeastWithdraw.CashNote.Withdraw.All
BeastWithdraw.BeastTokens.<currency_id>.Withdraw.All
```

### Redeem

```text
BeastWithdraw.XpBottle.Redeem
BeastWithdraw.CashNote.Redeem
BeastWithdraw.BeastTokens.<currency_id>.Redeem
```

### Stacked Redeem

```text
BeastWithdraw.<type>.Redeem.Stacked
```

### Bypass Fee and Tax

```text
BeastWithdraw.<type>.ByPass.Fee
BeastWithdraw.<type>.ByPass.Tax
```

### Permission Note Groups

```text
BeastWithdraw.<type>.PermissionNotes.<group>
```

Permission note groups provide permission-based minimum, maximum, and tax settings.

### Admin and Utility

```text
BeastWithdraw.Admin
BeastWithdraw.admin.debug
BeastWithdraw.admin.doctor
```

### XP Death Drops

```text
BeastWithdraw.XpBottle.Drop
```

## ⚙️ Customization

Every free note type has its own configuration file:

```text
plugins/BeastWithdraw/Withdraws/XpBottle/Withdraw.yml
plugins/BeastWithdraw/Withdraws/CashNote/Withdraw.yml
plugins/BeastWithdraw/Withdraws/BeastTokens/Withdraw.yml
```

### Free version customization

- ✅ Item material
- ✅ Display name and lore
- ✅ Glow, item flags, and enchants
- ✅ Dropped item name
- ✅ NBT keys
- ✅ Minimum and maximum amounts
- ✅ Stack limits
- ✅ Tax and fees
- ✅ Sounds and messages

### Plus-only customization

- ⭐ Custom model data — **Plus version feature**
- ⭐ Amount-based item overrides — **Plus version feature**
- ⭐ Skull texture note items — **Plus version feature**
- ⭐ Required base items — **Plus version feature**
- ⭐ Withdraw and deposit GUIs — **Plus version feature**

## 🛡️ Logging and Safety

- ✅ Console transaction logs
- ✅ Combined log file
- ✅ Separate per-type log files
- ✅ Log rotation
- ✅ Crafting protection
- ✅ Villager trade protection
- ✅ Grindstone protection
- ✅ NBT-based note validation
- ✅ Vault transaction verification for cash notes
- ✅ BigDecimal-safe cash note storage

## ❤️ Support and Community

Need help, found a bug, or have a suggestion?

**Join the Beast community on Discord:** [Click here to join Discord](https://discord.gg/a2pdAsPS7G)
