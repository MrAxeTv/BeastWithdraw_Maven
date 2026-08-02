# BeastWithdraw: Treasury publishing guide

This folder contains the launch copy for the standalone BeastWithdraw resource pack. The recommended public project name is **BeastWithdraw: Treasury**.

## Core metadata

- Title: `BeastWithdraw: Treasury`
- Summary: `42 high-detail tiered item textures for BeastWithdraw Plus—XP, cash, tokens, hearts, mcMMO and PlayerPoints.`
- Project type: Resource Pack
- Minecraft edition/version: Java Edition 26.2
- Pack format: 88.0
- Resolution: 128×128
- Suggested categories: 128x, Items/Miscellaneous, Mod Support
- Primary requirement: BeastWithdraw Plus
- Secondary requirement: BeastLib 1.6.23+
- Suggested Modrinth slug: `beastwithdraw-treasury`
- Suggested version name: `BeastWithdraw Treasury 1.0.0 for Minecraft 26.2`
- Suggested version number: `1.0.0+mc26.2`
- File to upload: `res/BeastWithdraw-Optional-ResourcePack-26.2.zip`

Choose a project license before publishing. If redistribution should remain restricted, select the platform's All Rights Reserved option after confirming that it matches the intended rights and distribution policy.

## Platform decision matrix

| Platform | Publish? | Monetization/discovery | Important rule |
|---|---|---|---|
| Modrinth | Yes—primary listing | Creator Rewards share 75% of advertising revenue; project views and in-app downloads contribute | Upload the file directly, keep metadata accurate, and disclose AI-assisted visuals |
| CurseForge | Yes—secondary listing | Opt-in Rewards Program based on project popularity | Upload directly; external file downloads are forbidden; include an accurate in-game sample and label composed/AI-edited showcases |
| Patreon | Yes—public launch post | Free followers can later convert to paid support; this is not per-click revenue | Replace the Modrinth placeholder after the project is live and set the post to Free access |
| Planet Minecraft | No for this pack | Strong discovery, no equivalent automatic per-click creator payout found | Current rules reject AI-generated submission content, including cover/gallery images; this pack's AI-assisted textures make it unsuitable |
| BuiltByBit | No for this pack | Marketplace sales rather than per-click rewards | Its AI-art policy prohibits AI-generated visual products and product showcase art |

Official policy/reward references checked on 2026-08-02:

- Modrinth [content rules](https://modrinth.com/legal/rules) and [Creator Monetization Program information](https://modrinth.com/legal/cmp-info)
- CurseForge [project moderation policies](https://support.curseforge.com/support/solutions/articles/9000197279-project-and-modpack-moderation-policies), [Rewards Program enrollment](https://support.curseforge.com/support/solutions/articles/9000197709), and [Rewards Program terms](https://support.curseforge.com/support/solutions/articles/9000197898-rewards-program-terms-of-service)
- Patreon [free/public post access](https://support.patreon.com/hc/en-us/articles/37807653033997-Setting-post-access-for-your-Patreon-audience) and [free membership growth](https://support.patreon.com/hc/en-gb/articles/16433886029325-How-free-memberships-can-help-grow-your-community)
- Planet Minecraft [submission rules](https://www.planetminecraft.com/rules)
- BuiltByBit [AI art policy](https://builtbybit.com/wiki/ai-art/)

## Media ready for upload

- Project icon, exactly 400×400: `res/marketplace-media/resource-pack/BeastWithdraw-ResourcePack-Icon-400.png`
- Original live Modrinth icon: `res/marketplace-media/resource-pack/BeastWithdraw-Logo.webp`
- Transparent main logo: `res/marketplace-media/resource-pack/BeastWithdraw-Main.png`
- Beast mascot feature artwork: `res/marketplace-media/resource-pack/BeastWithdraw-Mascot-Feature-Art.jpeg`
- Free-vs-Plus feature comparison: `res/marketplace-media/resource-pack/BeastWithdraw-Free-vs-Plus-Features.png`
- Exact 42-texture grid: `res/BeastWithdraw-Optional-ResourcePack-26.2-Preview.png`
- Composed item-wall showcase: `res/BeastWithdraw-ResourcePack-Preview-Polished.png`

All description images use `raw.githubusercontent.com` URLs so a single repository remains the canonical media source. Do not rename or move a referenced image after publishing without updating the live marketplace descriptions.

## Required final screenshot

Before submitting to CurseForge, capture at least one unedited in-game screenshot that clearly shows several pack items inside Minecraft. CurseForge explicitly requires visual packs to have a sample showing accurate in-game representation. Upload that screenshot to `res/marketplace-media/resource-pack/`, push it to GitHub, add it to the CurseForge gallery, and place it above the composed showcase in the description.

Suggested screenshot setup:

1. Use Minecraft Java 26.2 with the final ZIP enabled.
2. Place regular through legendary variants in item frames or one clean inventory.
3. Keep the HUD or inventory UI visible so the image is unmistakably in-game.
4. Do not use shaders or post-processing that changes how the textures actually render.
5. Give the gallery image a useful title such as `All six XP, cash, and token amount tiers in game`.

The existing wall showcase must stay labeled as composed promotional artwork. The exact texture grid is useful as a second gallery image but should not replace the genuine in-game sample.

## Launch order

1. Create the Modrinth resource-pack project and upload the ZIP.
2. Enroll payment details for Modrinth Creator Rewards if not already configured.
3. Replace `{{MODRINTH_RESOURCE_PACK_URL}}` in the Patreon post with the approved live URL.
4. Capture the required genuine in-game screenshot.
5. Create the CurseForge project, upload the ZIP directly, and opt into its Rewards Program.
6. Publish the free Patreon launch post with the Modrinth download as the primary call to action.
7. Add the new pack link to the existing BeastWithdraw Free and Plus marketplace descriptions after the listing is approved.

Do not use a GitHub ZIP as the primary public download in marketplace copy. Modrinth and CurseForge only credit engagement that occurs through their own project and download flows.
