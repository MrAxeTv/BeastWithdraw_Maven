# Optional Resource Pack

The repository includes **BeastWithdraw: Treasury**, an optional visual pack
for Minecraft Java **26.2**, resource-pack format **88.0**. It contains 42
128-by-128 item textures: seven note families, each with a regular appearance
and five amount tiers.

The pack's custom models and automatic amount tiers require **BeastWithdraw
Plus**. The plugin still supplies note values, permissions, withdrawal, and
redemption. The resource pack supplies their appearance.

![Composed showcase of the seven BeastWithdraw note families and their six visual tiers](assets/images/BeastWithdraw-ResourcePack-Preview-Polished.png)

*This is composed promotional artwork, not an unedited gameplay screenshot.
The textures and promotional visuals were created with AI assistance.*

## Install and Enable

1. Download the Minecraft 26.2 ZIP from the [BeastWithdraw: Treasury versions
   page](https://modrinth.com/resourcepack/beastwithdraw-treasury/versions).
2. For a local client, put the ZIP in `.minecraft/resourcepacks`, then enable
   it in **Options > Resource Packs**. Server owners can distribute the same
   pack using their normal server resource-pack delivery method.
3. Use the matching materials and custom model data in each note's
   `Withdraw.yml`, or `Withdraw-Skill.yml` for skill notes. Fresh Plus
   configurations already include the regular models and all five tiers.
4. Reload configuration with `/beastwithdraw reload` after editing it, and
   create a new note to check the result.

If packaging the source folder yourself, put `pack.mcmeta` and `assets/` at
the ZIP root, without an extra enclosing directory. The separate
`BeastWithdraw-ResourcePack-26.2-Test` folder is an XP test pack, not the
complete seven-family pack.

Existing server configurations preserve their values. If an older file still
uses model `0` or only some amount ranges, merge the relevant mappings from
the current bundled example. An existing `AmountOverrides.Enabled: false`
is not forcibly turned on during an update.

This pack targets the format stated above. Support for older server versions
in the plugin does not make this same ZIP compatible with older client
resource-pack formats. No OptiFine or other client mod is required for the
targeted pack format. This version does not contain animations, emissive
effects, shaders, or custom sounds.

## Model Map

Use both the matching material and the custom model data value. The numbers
are visual IDs, not the amounts stored on notes.

| Note family | Material | Regular | Small | Medium | Large | Premium | Legendary |
| --- | --- | ---: | ---: | ---: | ---: | ---: | ---: |
| XP bottle | `EXPERIENCE_BOTTLE` | 100 | 110 | 120 | 130 | 140 | 150 |
| Cash note | `PAPER` | 200 | 210 | 220 | 230 | 240 | 250 |
| BeastTokens currency note | `PLAYER_HEAD` | 700 | 710 | 720 | 730 | 740 | 750 |
| BeastLifeSteal heart satchel | `PAPER` | 300 | 310 | 320 | 330 | 340 | 350 |
| BeastMcMMORedeem credit | `EMERALD` | 500 | 510 | 520 | 530 | 540 | 550 |
| BeastMcMMORedeem skill book | `BOOK` | 600 | 610 | 620 | 630 | 640 | 650 |
| PlayerPoints voucher | `LAPIS_LAZULI` | 400 | 410 | 420 | 430 | 440 | 450 |

Only note families whose integrations are enabled will be issued. See
[hooks](hooks/overview.md) for their requirements.

Cash notes and heart satchels share the paper item definition. Exact-value
guards keep these models from replacing unrelated paper model values. The
player-head definition preserves the vanilla head renderer outside the
listed BeastTokens values. If combining this pack with another pack that
changes the same item definitions, merge those definitions so both sets of
models remain available.

## Configure Tiers

For XP bottles, `Settings.CustomModelData: 100` selects the regular model.
Amount overrides choose the other models. For example:

```yaml
Settings:
  Item: EXPERIENCE_BOTTLE
  CustomModelData: 100
  AmountOverrides:
    Enabled: true
    Ranges:
      - Id: Large
        Min: 1000
        Max: 4999.99
        CustomModelData: 130
```

This is a minimal example, not the complete five-tier configuration. Keep or
merge the other ranges if you want all tiers. Values that match no range use
the regular model. Tier thresholds can differ between note families. Use the
amounts appropriate to your economy.

To use only a regular visual, keep its `CustomModelData` and set
`Settings.AmountOverrides.Enabled: false`. If you are not distributing the
pack at all, disable amount overrides and set `CustomModelData: 0` to use the
ordinary item model. More appearance options are covered in
[note customization](notes/customization.md).

## Check the Result

With the fresh XP configuration and enough experience, create an automatic
large-tier bottle:

```text
/xpbottle 1000
```

An administrator can instead force a configured style onto a small value:

```text
/bwa give YourName xpbottle 10 1 0 -override large
```

Here `large` is the configured range ID. The bottle remains worth 10 XP.
Selecting a visual does not change its value.

If a note still looks vanilla, check that the client enabled the complete
pack, the server runs Plus, and both its material and model value match the
table. If the wrong tier appears, check range boundaries, overlapping ranges,
and any forced override on that particular note. Test with a newly created
note after configuration changes. See [configuration](getting-started/configuration.md)
and [player commands](commands/player-commands.md) for the next checks.
