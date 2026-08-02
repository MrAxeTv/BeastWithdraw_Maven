![Main](https://cdn.modrinth.com/data/cached_images/61d50472edd9996945f2add1709f4b0fdedb2280.png)

## Advanced XP, Money & BeastTokens Withdrawal Plugin

⭐ **BeastWithdraw** is a powerful and customizable withdrawal system that lets players convert server balances into physical note items.

Players can withdraw **XP, money, and BeastTokens currencies** into redeemable bottles or notes, all stored safely using **NBT data**.

Perfect for **Survival**, **Prison**, **RPG**, and **Economy** servers that need a simple, safe, and lightweight withdrawal plugin.

## ⚠️ Required Dependency

❗ BeastWithdraw **requires BeastLib 1.6.23 or newer** to run.

**Download BeastLib:** [BeastLib on Modrinth](https://modrinth.com/plugin/beastlib)

## ✨ Free Version Features

- ✅ Withdraw **XP into XP Bottles**
- ✅ Withdraw **money into Cash Notes**
- ✅ Withdraw **BeastTokens currencies** into notes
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

## 🚀 Upgrade to BeastWithdraw Plus

Want the complete premium system with GUIs, extra integrations, and resource-pack visuals?

**Get BeastWithdraw Plus:** [BeastWithdraw Plus on Spigot](https://www.spigotmc.org/resources/beastwithdraw-plus-multy-withdraw.130867/)

### Plus version features

- ⭐ **Withdraw GUI**
- ⭐ **Deposit GUI**
- ⭐ **PlayerPoints notes**
- ⭐ **BeastLifeSteal heart notes**
- ⭐ **BeastMcMMORedeem credit notes**
- ⭐ **mcMMO skill-bound notes**
- ⭐ **Custom model data** on XP, Cash, BeastTokens, and all note types
- ⭐ **Amount-based item overrides** for resource-pack note tiers
- ⭐ **Skull texture note items**
- ⭐ **Required base items** before creating notes
- ⭐ **GUI opening animations**
- ⭐ **GUI click and opening sounds**
- ⭐ **[Shopkeepers integration](https://www.spigotmc.org/resources/shopkeepers.80756/)** for trading signed withdrawal items
- ⭐ Priority support and faster updates

## 🎨 Optional Minecraft 26.2 Resource Pack

BeastWithdraw Plus includes ready-to-use configuration examples for an optional **128×128 Minecraft Java 26.2 resource pack**. It supplies a regular model plus **small, medium, large, premium, and legendary** amount-tier textures for XP bottles, cash notes, BeastTokens, PlayerPoints, heart satchels, mcMMO credits, and mcMMO skill books.

The pack is distributed as a separate optional download. **Custom model data and automatic amount-tier visuals require BeastWithdraw Plus.** Five-tier amount overrides are enabled by default in fresh Plus configurations; servers that do not distribute the pack can disable them per withdraw type.

![BeastWithdraw Plus optional resource-pack item preview](https://raw.githubusercontent.com/MrAxeTv/BeastWithdraw_Maven/master/res/BeastWithdraw-ResourcePack-Preview-Polished.png)

*BeastWithdraw Plus resource-pack preview. Includes Plus-only PlayerPoints, BeastLifeSteal, and BeastMcMMORedeem visuals.*

## ⚖️ Free vs Plus Feature Comparison

<!-- Replace this comment with the comparison image when its public URL is available:
![Comparison of features included with free BeastWithdraw and BeastWithdraw Plus](IMAGE_URL)
-->

Compare the features included with free BeastWithdraw and BeastWithdraw Plus.
![list](https://cdn.modrinth.com/data/cached_images/744e35d9b0f6a1b647594b65381af974790fa480.png)

## 📦 Installation

1. Download `BeastWithdraw.jar`.
2. Place it in your server's `plugins` folder.
3. Install [BeastLib](https://modrinth.com/plugin/beastlib).
4. Install any optional supported plugins you want to use.
5. Restart your server.

The plugin will generate its configuration files automatically.

## 🔌 Supported Plugins

### Required

- [BeastLib](https://modrinth.com/plugin/beastlib)

### Free optional integrations

- Vault
- EssentialsX or another Vault-compatible economy
- [BeastTokens](https://www.spigotmc.org/resources/beasttokens-custom-currency.20806/)

### Plus optional integrations

- PlayerPoints — **Plus version feature**
- BeastLifeSteal — **Plus version feature**
- BeastMcMMORedeem — **Plus version feature**
- [Shopkeepers](https://www.spigotmc.org/resources/shopkeepers.80756/) — **Plus version feature**

## 🎮 Player Commands

### XP Bottles

- `/xpbottle <xp> [stack]` — withdraw a specific amount of XP into bottles.
- `/xpbottle all [stack]` — withdraw all available XP.
- `/xpbottle <levels>L [stack]` — withdraw XP based on levels, for example `/xpbottle 10L`.

### Cash Notes

- `/cashnote <amount> [stack]` — withdraw money into cash notes.
- `/cashnote all [stack]` — withdraw all available money.
- `/withdraw <amount> [stack]` — cash note command alias.
- `/withdraw all [stack]` — withdraw all available money using the alias.

### BeastTokens Currency Notes

BeastWithdraw creates one withdrawal command for each BeastTokens currency.

Examples:

- `/tokenswithdraw <amount> [stack]`
- `/tokenswithdraw all [stack]`
- `/gemswithdraw <amount> [stack]`
- `/gemswithdraw all [stack]`

## 🛠️ Admin Commands

- `/beastwithdraw give <player> <type> <amount> [stack] [tax] [signer] [-s]`
- `/beastwithdraw giveAll <type> <amount> [stack] [tax] [signer] [-s]`
- `/beastwithdraw reload`
- `/beastwithdraw version` — show the installed version, identify the Free or Plus edition, and open the official [Modrinth Free](https://modrinth.com/plugin/beastwithdraw) or [SpigotMC Plus](https://www.spigotmc.org/resources/beastwithdraw-plus-multy-withdraw.130867/) page.
- `/beastwithdraw help`
- `/beastwithdraw doctor`
- `/beastwithdraw debug`

### Free note type IDs

- `XpBottle`
- `CashNote`
- `<beasttokens_currency_id>`

BeastTokens examples:

- `/beastwithdraw give MrAxeTv tokens 100`
- `/beastwithdraw give MrAxeTv gems 500`

## 🔐 Permissions

### Withdraw

- `BeastWithdraw.XpBottle.Withdraw`
- `BeastWithdraw.CashNote.Withdraw`
- `BeastWithdraw.BeastTokens.<currency_id>.Withdraw`

### Withdraw All

- `BeastWithdraw.XpBottle.Withdraw.All`
- `BeastWithdraw.CashNote.Withdraw.All`
- `BeastWithdraw.BeastTokens.<currency_id>.Withdraw.All`

### Redeem

- `BeastWithdraw.XpBottle.Redeem`
- `BeastWithdraw.CashNote.Redeem`
- `BeastWithdraw.BeastTokens.<currency_id>.Redeem`

### Stacked Redeem

- `BeastWithdraw.<type>.Redeem.Stacked`

### Bypass Fee and Tax

- `BeastWithdraw.<type>.ByPass.Fee`
- `BeastWithdraw.<type>.ByPass.Tax`

### Permission Note Groups

- `BeastWithdraw.<type>.PermissionNotes.<group>`

Permission note groups provide permission-based minimum, maximum, and tax settings.

### Admin and Utility

- `BeastWithdraw.Admin`
- `BeastWithdraw.admin.debug`
- `BeastWithdraw.admin.doctor`

### XP Death Drops

- `BeastWithdraw.XpBottle.Drop`

## ⚙️ Customization

Every free note type has its own configuration file:

- `plugins/BeastWithdraw/Withdraws/XpBottle/Withdraw.yml`
- `plugins/BeastWithdraw/Withdraws/CashNote/Withdraw.yml`
- `plugins/BeastWithdraw/Withdraws/BeastTokens/Withdraw.yml`

### Free version customization

- ✅ Item material
- ✅ Display name
- ✅ Lore
- ✅ Glow
- ✅ Item flags
- ✅ Enchants
- ✅ Dropped item name
- ✅ NBT keys
- ✅ Minimum and maximum amounts
- ✅ Stack limits
- ✅ Tax
- ✅ Fees
- ✅ Sounds
- ✅ Messages

### Plus-only customization

- ⭐ Custom model data
- ⭐ Amount-based item overrides
- ⭐ Skull texture note items
- ⭐ Required base items
- ⭐ Withdraw and deposit GUIs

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

[Join the Beast community on Discord](https://discord.gg/a2pdAsPS7G)
