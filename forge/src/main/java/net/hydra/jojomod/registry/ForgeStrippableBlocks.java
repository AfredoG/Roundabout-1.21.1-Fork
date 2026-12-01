package net.hydra.jojomod.registry;

import net.neoforged.fml.common.EventBusSubscriber;
import net.hydra.jojomod.Roundabout;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;

@EventBusSubscriber(
        modid = Roundabout.MOD_ID,
        bus = EventBusSubscriber.Bus.FORGE
)
public class ForgeStrippableBlocks {

    @SubscribeEvent
    public static void onAxeStrip(net.neoforged.neoforge.event.level.BlockEvent.BlockToolModificationEvent event) {

        if (event.getToolAction() != ItemAbilities.AXE_STRIP) {
            return;
        }

        BlockState state = event.getState();

        if (state.is(ForgeBlocks.GINKGO_LOG.get())) {

            event.setFinalState(
                    ForgeBlocks.STRIPPED_GINKGO_LOG.get()
                            .defaultBlockState()
                            .setValue(
                                    RotatedPillarBlock.AXIS,
                                    state.getValue(RotatedPillarBlock.AXIS)
                            )
            );

        } else if (state.is(ForgeBlocks.GINKGO_WOOD.get())) {

            event.setFinalState(
                    ForgeBlocks.STRIPPED_GINKGO_WOOD.get()
                            .defaultBlockState()
                            .setValue(
                                    RotatedPillarBlock.AXIS,
                                    state.getValue(RotatedPillarBlock.AXIS)
                            )
            );
        }
    }
}