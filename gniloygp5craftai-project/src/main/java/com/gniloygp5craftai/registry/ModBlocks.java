package com.gniloygp5craftai.registry;

import com.gniloygp5craftai.Gniloygp5craftai;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, Gniloygp5craftai.MOD_ID);

    // Пример блока
    public static final RegistryObject<Block> DIGGER_BLOCK = registerBlock("digger_block",
            () -> new Block(BlockBehaviour.Properties.of().strength(3.0f).requiresCorrectToolForDrops()));

    // >>> ВСТАВЛЯТЬ СЮДА: новые блоки
    // public static final RegistryObject<Block> ИМЯ = registerBlock("id_bloka",
    //         () -> new Block(BlockBehaviour.Properties.of().strength(2.0f)));

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        ModItems.ITEMS.register(name, () -> new BlockItem(toReturn.get(), new Item.Properties()));
        return toReturn;
    }

    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
    }
}
