BeastWithdraw XP Bottle Amount Overrides test pack
Target: Minecraft Java Edition 26.2 (resource-pack format 88.0)

Mappings
========
CustomModelData 0-9   -> vanilla experience bottle
CustomModelData 10-19 -> large XP bottle
CustomModelData 20+   -> premium XP bottle

The range behavior above matches Minecraft's range_dispatch model selection.
BeastWithdraw's example configuration assigns exactly 10 and 20.

Plugin test
===========
1. Put BeastWithdraw-ResourcePack-26.2-Test.zip in the client's resourcepacks folder.
2. Enable the pack in Options -> Resource Packs.
3. Set this in plugins/BeastWithdraw/Withdraws/XpBottle/Withdraw.yml:

   Settings:
     AmountOverrides:
       Enabled: true

4. Restart the server/plugin so the configuration is reloaded.
5. Create or give XP bottles at these amounts:
   - below 1000 XP: vanilla bottle
   - 1000 through 4999 XP: large bottle (CustomModelData 10)
   - 5000 XP or more: premium bottle (CustomModelData 20)

Forced override examples
========================
/BeastWithdraw give <player> XpBottle 10 -override large
/BeastWithdraw give <player> XpBottle 10 -override premium

Vanilla client-only model checks
================================
/give @s minecraft:experience_bottle[minecraft:custom_model_data={floats:[10.0]}]
/give @s minecraft:experience_bottle[minecraft:custom_model_data={floats:[20.0]}]
