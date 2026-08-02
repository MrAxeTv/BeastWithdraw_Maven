<!--
PROJECT NAME: BeastWithdraw: Treasury
SUMMARY: 42 high-detail tiered item textures for BeastWithdraw Plus—XP, cash, tokens, hearts, mcMMO and PlayerPoints.
GAME TYPE: Resource Packs
MINECRAFT VERSION: Java Edition 26.2
SUGGESTED CATEGORIES: 128x, Miscellaneous, Mod Support
PROJECT AVATAR: res/marketplace-media/resource-pack/BeastWithdraw-ResourcePack-Icon-400.png
IMPORTANT: Upload the ZIP directly to CurseForge. CurseForge does not allow third-party file download links.
-->

# BeastWithdraw: Treasury

## Make every withdrawal look as valuable as it feels.

![BeastWithdraw logo with XP bottle, cash, tokens, and hearts](https://raw.githubusercontent.com/MrAxeTv/BeastWithdraw_Maven/master/res/marketplace-media/resource-pack/BeastWithdraw-Main.png)

**BeastWithdraw: Treasury** is the official optional resource pack for [BeastWithdraw Plus](https://www.spigotmc.org/resources/beastwithdraw-plus-multy-withdraw.130867/). It replaces generic withdrawal items with an instantly recognizable progression of bottles, banknotes, vouchers, heart satchels, tokens, and enchanted books.

Inside are **42 high-detail 128×128 textures**: seven withdrawal families, each with one regular appearance and five automatic amount tiers.

**Regular → Small → Medium → Large → Premium → Legendary**

![All 42 BeastWithdraw Treasury item variants arranged by family and tier](https://raw.githubusercontent.com/MrAxeTv/BeastWithdraw_Maven/master/res/BeastWithdraw-ResourcePack-Preview-Polished.png)

**Showcase disclosure:** this wall scene is composed promotional artwork, not an unedited gameplay screenshot. It uses the included item designs to present the complete collection. See the project's gallery for an accurate in-game sample before downloading.

![BeastWithdraw mascot holding XP and currency](https://raw.githubusercontent.com/MrAxeTv/BeastWithdraw_Maven/master/res/marketplace-media/resource-pack/BeastWithdraw-Mascot-Feature-Art.jpeg)

## Seven complete visual families

- **XP bottles** — six arcane bottle designs
- **Cash notes** — six banknote and treasury designs
- **[BeastTokens](https://www.spigotmc.org/resources/beasttokens-custom-currency.20806/) notes** — six currency-token designs
- **BeastLifeSteal hearts** — six heart satchels
- **BeastMcMMORedeem credits** — six skill-credit emblems
- **BeastMcMMORedeem skills** — six enchanted skill books
- **[PlayerPoints](https://www.spigotmc.org/resources/playerpoints.80745/) vouchers** — six points vouchers

Optional families activate only when their matching server integration is installed.

## Every included texture

![Exact grid of all 42 128x128 resource-pack textures](https://raw.githubusercontent.com/MrAxeTv/BeastWithdraw_Maven/master/res/BeastWithdraw-Optional-ResourcePack-26.2-Preview.png)

*Direct preview of the texture files included in the downloadable pack.*

## Automatic value tiers

[BeastWithdraw Plus](https://www.spigotmc.org/resources/beastwithdraw-plus-multy-withdraw.130867/) reads each note's amount and selects the configured model range automatically. Small withdrawals stay clean and modest; high-value notes become elaborate premium or legendary items. The visual changes, while BeastWithdraw continues to securely store and redeem the real value.

Fresh Plus configurations already contain the regular model mappings and five enabled amount ranges. Existing server files remain untouched during updates and may need the latest examples merged into their `Withdraw.yml` files.

## Compatibility

- **Minecraft Java Edition 26.2**
- **Resource-pack format 88.0**
- **128×128 item textures**
- **42 included models**
- Vanilla modern item definitions and `CustomModelData`
- No OptiFine, CIT mod, shader, or client mod required
- Collision-safe dispatchers protect unrelated paper, player-head, and vanilla item models

This release has no animation, emissive layer, custom sound, or shader effect. Those may be explored in a future edition.

## Requirements

This resource pack is a visual add-on and does not create withdrawal mechanics by itself.

1. [BeastWithdraw Plus](https://www.spigotmc.org/resources/beastwithdraw-plus-multy-withdraw.130867/) provides custom model data and amount-based overrides.
2. [BeastLib](https://www.curseforge.com/minecraft/bukkit-plugins/beastlib) 1.6.23 or newer is required by BeastWithdraw.
3. Optional families require their matching integration, such as [BeastTokens](https://www.spigotmc.org/resources/beasttokens-custom-currency.20806/) or [PlayerPoints](https://www.spigotmc.org/resources/playerpoints.80745/).

The free [BeastWithdraw](https://www.curseforge.com/minecraft/bukkit-plugins/beastwithdraw) build supports normal XP, cash, and BeastTokens notes but intentionally ignores custom model data and amount overrides. **This pack's automatic tier visuals require BeastWithdraw Plus.**

![Feature comparison showing Custom model data and Amount-based item overrides in BeastWithdraw Plus](https://raw.githubusercontent.com/MrAxeTv/BeastWithdraw_Maven/master/res/marketplace-media/resource-pack/BeastWithdraw-Free-vs-Plus-Features.png)

## Installation

### Players

1. Download the release from this project's **Files** tab.
2. Keep the ZIP intact and place it in `.minecraft/resourcepacks`.
3. Open **Options → Resource Packs** and enable **BeastWithdraw: Treasury**.
4. Join a compatible server running BeastWithdraw Plus.

### Server owners

1. Install [BeastWithdraw Plus](https://www.spigotmc.org/resources/beastwithdraw-plus-multy-withdraw.130867/) and [BeastLib](https://www.curseforge.com/minecraft/bukkit-plugins/beastlib).
2. Install any supported currency plugins your server uses.
3. Use fresh BeastWithdraw configuration files, or merge the latest custom-model-data and amount-override examples into existing files.
4. Distribute this same ZIP through your normal server resource-pack system.
5. Restart the server or use BeastWithdraw's supported reload flow.

## Quick test

Automatic large-tier XP bottle:

```text
/xpbottle 1000
```

Force the named `large` override onto another amount:

```text
/bwa give YourName xpbottle 10 1 0 -override large
```

Use the configured range ID after `-override`; do not use the numeric custom-model-data value.

## CustomModelData map

| Family | Regular | Small | Medium | Large | Premium | Legendary |
|---|---:|---:|---:|---:|---:|---:|
| XP bottle | 100 | 110 | 120 | 130 | 140 | 150 |
| Cash note | 200 | 210 | 220 | 230 | 240 | 250 |
| Heart satchel | 300 | 310 | 320 | 330 | 340 | 350 |
| PlayerPoints voucher | 400 | 410 | 420 | 430 | 440 | 450 |
| mcMMO credit | 500 | 510 | 520 | 530 | 540 | 550 |
| mcMMO skill book | 600 | 610 | 620 | 630 | 640 | 650 |
| BeastTokens note | 700 | 710 | 720 | 730 | 740 | 750 |

## AI-assisted visual disclosure

The item textures and promotional artwork were created with AI assistance, then selected, organized, mapped, configured, and tested for BeastWithdraw. The wall image is a composed showcase and is labeled as such; an accurate in-game sample should be included in the CurseForge gallery.

## Links and support

- [BeastWithdraw Free on CurseForge](https://www.curseforge.com/minecraft/bukkit-plugins/beastwithdraw)
- [BeastWithdraw Plus on SpigotMC](https://www.spigotmc.org/resources/beastwithdraw-plus-multy-withdraw.130867/)
- [BeastLib on CurseForge](https://www.curseforge.com/minecraft/bukkit-plugins/beastlib)
- [BeastTokens on SpigotMC](https://www.spigotmc.org/resources/beasttokens-custom-currency.20806/)
- [Join the Beast community on Discord](https://discord.gg/a2pdAsPS7G)

Follow the project for future Minecraft versions and possible animated or emissive editions.
