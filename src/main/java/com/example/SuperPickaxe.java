package com.example;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;

public class SuperPickaxe implements ModInitializer {
    public static final String MOD_ID = "superpickaxe";

    // Материал кирки: прочность 4062, скорость 500.0F (мгновенно как в Avaritia), урон 4.0F, зачаровываемость 22
    public static final ToolMaterial HYPER_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
            4062,
            500.0F,
            4.0F,
            22,
            ToolMaterial.NETHERITE.repairItems()
    );

    public static final ResourceKey<Item> HYPER_PICKAXE_KEY = ResourceKey.create(
            Registries.ITEM,
            Identifier.fromNamespaceAndPath(MOD_ID, "hyper_pickaxe")
    );

    public static final Item HYPER_PICKAXE = Registry.register(
            BuiltInRegistries.ITEM,
            HYPER_PICKAXE_KEY,
            new Item(new Item.Properties()
                    .setId(HYPER_PICKAXE_KEY)
                    .pickaxe(HYPER_MATERIAL, 1.0F, -2.8F)
                    .fireResistant())
    );

    @Override
    public void onInitialize() {
        // Добавляем кирку во вкладку "Инструменты" в креативе
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries -> {
            entries.accept(HYPER_PICKAXE);
        });
    }
}
