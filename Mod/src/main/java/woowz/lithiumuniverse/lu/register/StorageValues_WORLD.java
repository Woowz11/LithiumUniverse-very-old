package woowz.lithiumuniverse.lu.register;

import com.mojang.logging.LogUtils;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.datafix.DataFixTypes;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.storage.DimensionDataStorage;
import org.checkerframework.checker.nullness.qual.NonNull;
import woowz.lithiumuniverse.lu.S;

public class StorageValues_WORLD extends SavedData {
    private int TEST = 0;
    public int GetTest(){return this.TEST;}
    public void SetTest(int value){this.TEST = value; this.setDirty();}


    public CompoundTag save(CompoundTag tag, HolderLookup.Provider provider) {
        tag.putInt("test", TEST);
        return tag;
    }

    public StorageValues_WORLD load(CompoundTag tag, HolderLookup.Provider provider){
        StorageValues_WORLD data = this.create();

        data.TEST = tag.getInt("test");

        return data;
    }

    /*=================================================================*/

    public StorageValues_WORLD create(){
        return new StorageValues_WORLD();
    }

    public void LoadAllData(@NonNull DimensionDataStorage DDS){
        DDS.computeIfAbsent(new Factory<StorageValues_WORLD>(this::create, this::load, DataFixTypes.LEVEL), S.ModID);
    }

    public static DimensionDataStorage DDS;
    private static StorageValues_WORLD LoadedStorage = null;
    public static StorageValues_WORLD LOADSTORAGE(ServerLevel level){
        DDS = level.getDataStorage();
        StorageValues_WORLD Storage = new StorageValues_WORLD();
        Storage.LoadAllData(DDS);
        LoadedStorage = Storage;
        return Storage;
    }
    public static StorageValues_WORLD LOADSTORAGE(){
        if(LoadedStorage!=null){
            return LoadedStorage;
        }else{
            LogUtils.getLogger().error("StorageValues_WORLD don't created!");
            return null;
        }
    }
}
