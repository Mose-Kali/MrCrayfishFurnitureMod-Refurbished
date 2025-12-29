package com.mrcrayfish.furniture.refurbished.blockentity;

import net.minecraft.client.multiplayer.ClientChunkCache;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerChunkCache;
import net.minecraft.world.level.block.state.BlockState;

public class ForgeElectricityGeneratorBlockEntity extends ElectricityGeneratorBlockEntity{
    public ForgeElectricityGeneratorBlockEntity(BlockPos pos, BlockState state) {
        super(pos, state);
    }

    @Override
    public void setNodeOverloaded(boolean overloaded) {
        this.overloaded = overloaded;
        if (this.level != null && ( this.level.getChunkSource() instanceof ClientChunkCache || this.level.getChunkSource() instanceof ServerChunkCache))
            this.setChanged();
    }


}
