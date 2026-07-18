package com.example.osrsmc.registry;

import com.example.osrsmc.OsrsMcMod;
import net.minecraft.world.item.BlockItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(OsrsMcMod.MOD_ID);

    public static final DeferredItem<BlockItem> COPPER_SLATE_ITEM =
            ITEMS.registerSimpleBlockItem("copper_slate", ModBlocks.COPPER_SLATE);

    private ModItems() {
    }
}
