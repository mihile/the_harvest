package com.robertx22.the_harvest.structure;

import com.robertx22.library_of_exile.utils.LoadSave;
import com.robertx22.the_harvest.main.HarvestMain;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.util.INBTSerializable;
import net.minecraft.core.HolderLookup;

public class HarvestMapCap implements INBTSerializable<CompoundTag> {

    public Level world;

    public HarvestMapCap(Level world) {
        this.world = world;
    }

    public static HarvestMapCap get(Level entity) {
        if (entity instanceof net.minecraft.server.level.ServerLevel sl) {
            return sl.getServer().overworld().getData(com.robertx22.the_harvest.main.HarvestEntries.WORLD_DATA.get()).init(entity);
        }
        return entity.getData(com.robertx22.the_harvest.main.HarvestEntries.WORLD_DATA.get()).init(entity);
    }

    public HarvestMapCap init(Level world) {
        this.world = world;
        return this;
    }

    public HarvestWorldData data = new HarvestWorldData();

    @Override
    public CompoundTag serializeNBT(HolderLookup.Provider provider) {
        var nbt = new CompoundTag();

        try {
            LoadSave.Save(data, nbt, "data");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return nbt;
    }

    @Override
    public void deserializeNBT(HolderLookup.Provider provider, CompoundTag nbt) {

        try {
            this.data = LoadSave.loadOrBlank(HarvestWorldData.class, new HarvestWorldData(), nbt, "data", new HarvestWorldData());

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
