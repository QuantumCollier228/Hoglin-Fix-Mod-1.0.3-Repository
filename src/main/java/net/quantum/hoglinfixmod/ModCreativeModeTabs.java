package net.quantum.hoglinfixmod;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.core.registries.Registries;

public class ModCreativeModeTabs {


    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, HoglinFixMod.MODID);


    public static final RegistryObject<CreativeModeTab> HOGLIN_TAB =
            CREATIVE_MODE_TABS.register("hoglin_tab",
                    () -> CreativeModeTab.builder()
                            .title(Component.translatable("itemGroup.hoglin_tab"))
                            .icon(() -> new ItemStack(ModItems.COOKED_HOGLIN_MEAT.get()))
                            .displayItems((params, output) -> {
                                output.accept(ModItems.RAW_HOGLIN_MEAT.get());
                                output.accept(ModItems.COOKED_HOGLIN_MEAT.get());
                            })
                            .build()
            );
}
