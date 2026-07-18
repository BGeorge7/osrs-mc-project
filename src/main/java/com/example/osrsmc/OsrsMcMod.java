package com.example.osrsmc;

import com.example.osrsmc.registry.ModBlocks;
import com.example.osrsmc.registry.ModItems;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

@Mod(OsrsMcMod.MOD_ID)
public final class OsrsMcMod {
    public static final String MOD_ID = "osrsmc";

    public OsrsMcMod(IEventBus modEventBus) {
        ModBlocks.BLOCKS.register(modEventBus);
        ModItems.ITEMS.register(modEventBus);
        modEventBus.addListener(this::addCreativeTabContents);
    }

    private void addCreativeTabContents(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
            event.accept(ModItems.COPPER_SLATE_ITEM.get());
        }
    }
}
