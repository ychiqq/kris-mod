package com.yachiqq.placeholder_id.datagen;

import com.yachiqq.placeholder_id.ExampleMod;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.client.model.generators.loaders.ObjModelBuilder;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, ExampleMod.MODID, existingFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        ModelFile obj = ObjModelBuilder.begin()
        simpleBlockWithItem(ExampleMod.LAPTOP_BLOCK, ObjModelBuilder.begin());
    }
}
