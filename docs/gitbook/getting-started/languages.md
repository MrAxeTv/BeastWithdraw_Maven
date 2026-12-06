# Languages

BeastWithdraw bundles 50 locale files for shared chat messages in Free and Plus. On startup or reload, it creates missing bundled files in `plugins/BeastWithdraw/Lang/` and preserves existing customizations.

## Choose a language

Set `Settings.Language.Settings.File` in `config.yml` to the exact filename, including `.yml`. This example uses Croatian:

```yaml
Settings:
  Language:
    Settings:
      File: "hr.yml"
```

Run `/beastwithdraw reload`. If the selected file is missing, the plugin logs a warning and uses `en-US.yml`.

The selection applies server-wide. `ForceLanguage` is reserved for future per-player language selection. Item names, lore, per-type messages, and menu layouts have separate configuration files.

## Available locales

| Locale codes | Locale codes |
| --- | --- |
| `ar`, `bg`, `bs`, `ca`, `cs` | `ja`, `ko`, `lol-US`, `lt`, `lv-LV` |
| `da`, `de`, `el`, `en`, `en-GB` | `mn-MN`, `nl`, `no`, `pl`, `pt` |
| `en-US`, `es`, `et`, `eu`, `fi` | `pt-BR`, `ro`, `ru`, `si-LK`, `sk` |
| `fil-PH`, `fr`, `ga-IE`, `gv-IM`, `he` | `sr`, `sr-CS`, `sv`, `th`, `tr` |
| `hi-IN`, `hr`, `hu`, `is-IS`, `it` | `uk`, `vi`, `zh`, `zh-HK`, `zh-TW` |

`sr.yml` uses Serbian Cyrillic and `sr-CS.yml` uses Serbian Latin. `lol-US.yml` is the playful LOLCAT English variant.

## Customize messages

Edit the chosen file in `Lang/`, or copy a complete bundled file to a new filename and select it. Preserve its YAML keys, technical command arguments, and [placeholders](../placeholders.md) such as `%player%` and `%amount%`. Keep custom files in sync with new message keys when upgrading.

On old installations, the plugin migrates the former top-level `Language.Settings.File` and `Language.Settings.ForceLanguage` settings into the documented `Settings.Language.Settings` section. A legacy `messages.yml` is moved into the selected language file if that target is missing.
