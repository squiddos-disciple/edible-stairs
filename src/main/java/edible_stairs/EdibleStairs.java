package com.ediblestairs;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.component.Consumables;
import net.minecraft.world.level.block.StairBlock;

public class EdibleStairs implements ModInitializer {
    @Override
    public void onInitialize() {
        DefaultItemComponentEvents.MODIFY.register(context -> {
            context.modify(
                item -> item instanceof BlockItem blockItem && blockItem.getBlock() instanceof StairBlock,
                (builder, item) -> {
                    builder.set(DataComponents.FOOD, new FoodProperties.Builder()
                        .nutrition(4)
                        .saturationModifier(0.6f)
                        .build());
                    builder.set(DataComponents.CONSUMABLE, Consumables.DEFAULT_FOOD);
                }
            );
        });
    }
}
