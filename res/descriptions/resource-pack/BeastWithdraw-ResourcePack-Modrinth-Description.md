<!--
PROJECT TITLE: BeastWithdraw: Treasury
SUMMARY: 42 high-detail tiered item textures for BeastWithdraw Plus—XP, cash, tokens, hearts, mcMMO and PlayerPoints.
PROJECT TYPE: Resource Pack
MINECRAFT VERSION: Java Edition 26.2
SUGGESTED CATEGORIES: 128x, Items, Mod Support
LICENSE: Choose the project license in Modrinth before publishing. Do not leave it unset.
-->

# BeastWithdraw: Treasury

## Make every withdrawal look as valuable as it feels.

![BeastWithdraw logo with XP bottle, cash, tokens, and hearts](https://raw.githubusercontent.com/MrAxeTv/BeastWithdraw_Maven/master/res/marketplace-media/resource-pack/BeastWithdraw-Main.png)

**BeastWithdraw: Treasury** is the official optional visual pack for [BeastWithdraw Plus](https://www.spigotmc.org/resources/beastwithdraw-plus-multy-withdraw.130867/). It turns ordinary withdrawal items into a readable progression of bottles, notes, vouchers, satchels, tokens, and enchanted books.

The pack contains **42 high-detail 128×128 textures** across seven withdrawal families. Every family has one regular appearance plus five automatic amount tiers:

**Regular → Small → Medium → Large → Premium → Legendary**

![All 42 BeastWithdraw Treasury item variants arranged by family and tier](https://raw.githubusercontent.com/MrAxeTv/BeastWithdraw_Maven/master/res/BeastWithdraw-ResourcePack-Preview-Polished.png)

*Composited showcase of the included textures. The wall scene is promotional artwork rather than an unedited gameplay screenshot.*

![BeastWithdraw mascot holding XP and currency](https://raw.githubusercontent.com/MrAxeTv/BeastWithdraw_Maven/master/res/marketplace-media/resource-pack/BeastWithdraw-Mascot-Feature-Art.jpeg)

## What changes in game?

When a player creates a note, [BeastWithdraw Plus](https://www.spigotmc.org/resources/beastwithdraw-plus-multy-withdraw.130867/) selects its model from the configured amount range. A 100 XP bottle can look modest, a 1,000 XP bottle can become the large tier, and a top-value withdrawal can carry the legendary model—all while the value remains securely stored and redeemed by BeastWithdraw.

- **XP bottles** — six arcane bottle designs
- **Cash notes** — six banknote and treasury designs
- **[BeastTokens](https://www.spigotmc.org/resources/beasttokens-custom-currency.20806/) notes** — six currency-token designs
- **BeastLifeSteal hearts** — six heart satchels
- **BeastMcMMORedeem credits** — six skill-credit emblems
- **BeastMcMMORedeem skills** — six enchanted skill books
- **[PlayerPoints](https://modrinth.com/plugin/playerpoints) vouchers** — six points vouchers

Only the families backed by plugins installed on your server will be used. PlayerPoints is intentionally listed last because it is one optional integration among the wider BeastWithdraw ecosystem.

## Every included texture

![Exact grid of all 42 128x128 resource-pack textures](https://raw.githubusercontent.com/MrAxeTv/BeastWithdraw_Maven/master/res/BeastWithdraw-Optional-ResourcePack-26.2-Preview.png)

*Direct preview of the texture files included in the downloadable pack.*

## Built for modern Minecraft

- **Minecraft Java Edition 26.2**
- **Resource-pack format 88.0**
- **128×128 item textures**
- **42 included models**
- Uses Minecraft's modern item-definition and `CustomModelData` system
- No OptiFine, CIT mod, shader, or client mod required
- Collision-safe model ranges preserve unrelated paper, player-head, and vanilla item models

## Requirements

This is a visual add-on, not a standalone withdrawal plugin.

1. [BeastWithdraw Plus](https://www.spigotmc.org/resources/beastwithdraw-plus-multy-withdraw.130867/) is required for custom model data and automatic amount overrides.
2. [BeastLib](https://modrinth.com/plugin/beastlib) 1.6.23 or newer is required by BeastWithdraw.
3. Each optional note family requires its matching integration, such as [BeastTokens](https://www.spigotmc.org/resources/beasttokens-custom-currency.20806/) or [PlayerPoints](https://modrinth.com/plugin/playerpoints).

The free [BeastWithdraw](https://modrinth.com/plugin/beastwithdraw) build can create normal XP, cash, and BeastTokens notes, but it deliberately ignores custom model data and amount overrides. **The tiered visuals in this pack require Plus.**

![Feature comparison showing Custom model data and Amount-based item overrides in BeastWithdraw Plus](https://raw.githubusercontent.com/MrAxeTv/BeastWithdraw_Maven/master/res/marketplace-media/resource-pack/BeastWithdraw-Free-vs-Plus-Features.png)

## Install the pack

### Players testing locally

1. Download the ZIP from this project's **Versions** page.
2. Keep the pack zipped and place it in `.minecraft/resourcepacks`.
3. Open **Options → Resource Packs** and enable **BeastWithdraw: Treasury**.
4. Join a server running BeastWithdraw Plus and test a withdrawal.

### Server owners

1. Install [BeastWithdraw Plus](https://www.spigotmc.org/resources/beastwithdraw-plus-multy-withdraw.130867/) and [BeastLib](https://modrinth.com/plugin/beastlib).
2. Install the currency integrations your network uses.
3. Use fresh BeastWithdraw defaults, or merge the current `CustomModelData` and `Settings.AmountOverrides` examples into existing `Withdraw.yml` files.
4. Distribute this resource-pack ZIP to players using your normal server-pack delivery method.
5. Restart the server or use BeastWithdraw's supported reload flow.

Fresh Plus configurations already enable all five amount tiers. Existing configuration files are preserved during updates, so older servers may need to merge the current examples manually.

## Quick test

Create an automatic large-tier XP bottle:

```text
/xpbottle 1000
```

Force the named `large` appearance onto a different value as an administrator:

```text
/bwa give YourName xpbottle 10 1 0 -override large
```

The override expects the configured range ID—such as `small`, `large`, or `legendary`—not the numeric custom-model-data value.

## Model map

| Withdrawal family | Regular | Small | Medium | Large | Premium | Legendary |
|---|---:|---:|---:|---:|---:|---:|
| XP bottle | 100 | 110 | 120 | 130 | 140 | 150 |
| Cash note | 200 | 210 | 220 | 230 | 240 | 250 |
| Heart satchel | 300 | 310 | 320 | 330 | 340 | 350 |
| PlayerPoints voucher | 400 | 410 | 420 | 430 | 440 | 450 |
| mcMMO credit | 500 | 510 | 520 | 530 | 540 | 550 |
| mcMMO skill book | 600 | 610 | 620 | 630 | 640 | 650 |
| BeastTokens note | 700 | 710 | 720 | 730 | 740 | 750 |

Values below a family's first configured amount tier use its regular texture. Server owners can edit every range, name, lore line, and threshold in the matching withdraw configuration.

## Honest compatibility notes

- This release targets **Minecraft Java 26.2**. Older Minecraft versions need a separately built pack.
- The current release does not include animation, emissive layers, custom sounds, or shader effects.
- The pack changes visuals only. BeastWithdraw Plus continues to own note creation, value storage, security, and redemption behavior.

## Visual creation disclosure

The item textures and promotional artwork were created with AI assistance, then selected, organized, mapped, configured, and tested for the BeastWithdraw system. The item-grid image shows the included texture files directly; the wall showcase is a composed promotional preview.

## Support the Beast ecosystem

- [Download BeastWithdraw Free](https://modrinth.com/plugin/beastwithdraw)
- [Get BeastWithdraw Plus](https://www.spigotmc.org/resources/beastwithdraw-plus-multy-withdraw.130867/)
- [Download BeastLib](https://modrinth.com/plugin/beastlib)
- [Explore BeastTokens](https://www.spigotmc.org/resources/beasttokens-custom-currency.20806/)
- [Join the Beast community on Discord](https://discord.gg/a2pdAsPS7G)

If this pack makes your economy feel more alive, follow the project and leave feedback. New visual effects and future-version packs can grow from what server owners actually want to use.
