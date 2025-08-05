package io.github.samispoggers.applesplusplus.item

import io.github.samispoggers.applesplusplus.ApplesPlusPlus
import net.minecraft.item.equipment.ArmorMaterial
import net.minecraft.item.equipment.EquipmentAsset
import net.minecraft.item.equipment.EquipmentType
import net.minecraft.registry.Registry
import net.minecraft.registry.RegistryKey
import net.minecraft.sound.SoundEvents
import net.minecraft.util.Identifier
import net.minecraft.util.Util
import java.util.EnumMap

object ModArmorMaterials {
    private val REGISTRY_KEY: RegistryKey<out Registry<EquipmentAsset>> =
        RegistryKey.ofRegistry(Identifier.ofVanilla("equipment_asset"))

    val SADDELMET_KEY: RegistryKey<EquipmentAsset> =
        RegistryKey.of(REGISTRY_KEY, Identifier.of(ApplesPlusPlus.MOD_ID, "saddelmet"))

    val SADDELMET_ARMOR_MATERIAL: ArmorMaterial = ArmorMaterial(
        500,
        Util.make(EnumMap(EquipmentType::class.java)) { map ->
            map[EquipmentType.BOOTS] = 2
            map[EquipmentType.LEGGINGS] = 4
            map[EquipmentType.CHESTPLATE] = 6
            map[EquipmentType.HELMET] = 2
            map[EquipmentType.BODY] = 4
        },
        20,
        SoundEvents.ITEM_ARMOR_EQUIP_LEATHER,
        0F,
        0F,
        null,
        SADDELMET_KEY
    )
}