package com.robertx22.the_harvest.capability;

import com.google.gson.JsonSyntaxException;
import com.robertx22.library_of_exile.utils.LoadSave;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.common.util.INBTSerializable;
import net.minecraft.core.HolderLookup;

public class HarvestEntityCap implements INBTSerializable<CompoundTag> {

    public LivingEntity en;

    public HarvestEntityCap() {
    }

    public static HarvestEntityCap get(LivingEntity entity) {
        return entity.getData(com.robertx22.the_harvest.main.HarvestEntries.ENTITY.get()).init(entity);
    }

    public HarvestEntityCap init(LivingEntity en) {
        this.en = en;
        return this;
    }

    public HarvestEntityData data = new HarvestEntityData();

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
            this.data = LoadSave.loadOrBlank(HarvestEntityData.class, new HarvestEntityData(), nbt, "data", new HarvestEntityData());


        } catch (JsonSyntaxException e) {
            e.printStackTrace();
        }

    }
}
