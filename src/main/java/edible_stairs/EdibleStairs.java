package com.ediblestairs;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.block.StairsBlock;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ConsumableComponents;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.item.BlockItem;

public class EdibleStairs implements ModInitializer {
    @Override
    public void onInitialize() {
        DefaultItemComponentEvents.MODIFY.register(context -> {
            context.modify(
                item -> item instanceof BlockItem blockItem && blockItem.getBlock() instanceof StairsBlock,
                (builder, item) -> {
                    builder.add(DataComponentTypes.FOOD, new FoodComponent.Builder()
                        .nutrition(4)
                        .saturationModifier(0.6f)
                        .build());
                    builder.add(DataComponentTypes.CONSUMABLE, ConsumableComponents.food().build());
                }
            );
        });
    }
}
	public static ResourceLocation id(String path) {
		return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
	}
}
