# Customize Note Items

Edit the relevant file in `plugins/BeastWithdraw/Withdraws/`, reload with
`/beastwithdraw reload`, and create a fresh note to inspect the result. The
[note overview](overview.md) lists the file for each family.

The base material, text, glow, flags, and transaction sounds are configurable.
Custom model data, skull textures, amount-based item overrides, and required
base items are Plus features.

## Base Appearance

This example gives cash notes a simple paper appearance:

```yaml
Settings:
  Item: PAPER
  Name: "&aBank Note"
  Lore:
    - "&7Value: &f%amount%"
    - "%tax%"
    - "&eRight-click to redeem."
  Glow:
    Enabled: true
    Color: GREEN
  CustomName: "&aBank Note &7x%amount%"
  Flags:
    - HIDE_ENCHANTS
  Sounds:
    Withdraw:
      Enabled: true
      Sound: ENTITY_GENERIC_EXPLODE
      Volume: 1.0
      Pitch: 1.0
    Redeem:
      Enabled: true
      Sound: ENTITY_EXPERIENCE_ORB_PICKUP
      Volume: 1.0
      Pitch: 1.0
```

Choose material, flag, and sound names available on your server version.
`Data` is for legacy material data. `CustomName` is the label shown above a
dropped note. Set it to `""` to disable the label. `Glow.Color` controls the
dropped item's glow color when glow is enabled.

Note text supports legacy `&` colors and the color/gradient syntax used by the
bundled files. [Placeholders](../placeholders.md) supply amounts, signer names,
currencies, and skill names. The `%tax%` lore entry expands the configured
`Settings.Tax.Lore` when tax is present.

### Player and Server Text

`Settings.Player.Name` and `Settings.Player.Lore` override the generic text for
player withdrawals. `Settings.Server.Name` and `Settings.Server.Lore` override
it for staff or console issuance. If a field is missing from those sections, it
inherits the generic `Settings.Name` or `Settings.Lore`.

Fresh configurations already contain these sections. Update or remove their
overrides if changing only the generic name or lore does not change the result.
Admin `give` and `giveAll` use the server display even when a signer argument is
provided. The signer is still available through `%player%`.

## Models and Heads

On Minecraft 1.14+, Plus reads `Settings.CustomModelData`. The optional
[resource pack](../resource-pack.md) maps the bundled values to note textures.
Free builds ignore configured custom models and retain the compatibility
baseline of `0`. A missing or cleared model value also uses `0` on versions
supporting custom model data.

For a textured head in Plus, choose `Item: PLAYER_HEAD` and configure
`Settings.SkullTexture` with a texture value, or use `Settings.SkullName` for a
player skin. The bundled files include a head-texture example. Decide whether
the head should use a skull texture or a resource-pack model as its visual.

## Appearance by Amount

Plus can choose a different style according to the value of each note. This
example uses the optional pack's cash-note models:

```yaml
Settings:
  CustomModelData: 200
  AmountOverrides:
    Enabled: true
    Ranges:
      - Id: Small
        Min: 100
        Max: 499.99
        CustomModelData: 210
        Name: "&aSmall Bank Note"
      - Id: Large
        Min: 1000
        CustomModelData: 230
        Name: "&6Large Bank Note"
        CustomName: "&6Large Bank Note &7x%amount%"
```

Both boundaries are inclusive. Omit `Max` for an open-ended range. A note that
matches no range uses its base appearance. `Min` and `Max` are supported. Older
bundled examples using `min` and `max` are also accepted.

Use non-overlapping ranges for predictable results. If ranges overlap, every
matching range is applied in order and later supplied fields replace earlier
ones. A missing field inherits its existing value.

Ranges can change `Item`, `Data`, `CustomModelData`, `Glow`, `SkullTexture`,
`CustomName`, `Flags`, `Enchants`, `Name`, `Lore`, `Player`, `Server`, and
`Sounds`. A range's generic `Name` or `Lore` applies to both player and server
notes unless that range supplies the corresponding `Player` or `Server` field.
These are appearance overrides. Set withdrawal limits, fees, and tax in their
own sections.

To remove an inherited setting explicitly, use the field's clear value:

| Field | Clear value |
| --- | --- |
| `CustomModelData` or legacy `Data` | `CLEAR` |
| `SkullTexture`, `CustomName`, or `Name` | `""` |
| `Lore` or `Flags` | `[]` |
| `Enchants` | `{}` |
| `Glow` | `false` |
| A sound's `Enabled` | `false` |

Cleared custom model data still becomes the explicit compatibility value `0`.

### Force a Named Style

An administrator can choose an override independently of the note's value:

```text
/beastwithdraw give YourName cashnote 10 1 0 -override Large
```

This creates one cash note worth 10 with the `Large` style. The name after
`-override` is a configured range `Id`, not a model-data number. IDs match
without regard to case. The selected ID stays on the note so dropped-item
effects, redemption sounds, and a recreated partial heart note can retain it.

The [withdraw menu](../menus/withdraw.md) previews the selected note using these
same note settings and automatic amount ranges. Edit the note configuration to
change that preview's material, name, or lore.

## Require an Item to Create Notes

Plus can require paper, bottles, or another configured item before a player
withdraws. Set the global rule under `RequiredItem` in `withdraw-settings.yml`,
or override it in one note configuration:

```yaml
Settings:
  RequiredItem:
    OverrideGlobal: true
    Enabled: true
    Consume: true
    Amount: 1
    AmountPerNote: true
    Match:
      Material: PAPER
      DisplayName: ""
      RequireDisplayName: false
      Lore: []
      RequireLore: false
      CustomModelData: 0
      RequireCustomModelData: false
```

This consumes one paper per note: a stack of four requires four paper. Set
`AmountPerNote: false` to require `Amount` once per transaction, or
`Consume: false` to check the item without removing it.

`OverrideGlobal: false` uses the global rule. With it enabled, supplied
per-type fields override the global values. Missing fields fall back to the
global rule. To exempt a type from a global requirement, set its
`OverrideGlobal: true` and `Enabled: false`.

Material is always matched. `RequireDisplayName`, `RequireLore`, and
`RequireCustomModelData` enable the additional exact matches. The complete
configured lore must match. Optional `Match.Data` selects legacy item data.

Normal withdrawal commands check the player's inventory. The withdraw GUI
checks its configured input slots and returns unused input items on close or
back. This requirement covers player withdrawals, including GUI confirmation.
It is not a crafting recipe or an admin `give` cost.

After editing, run `/beastwithdraw doctor` to check common configuration errors
and test a small withdrawal before using the setup with normal balances.
