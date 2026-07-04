package corpora.modid.util;

import com.mojang.serialization.Codec;
import corpora.modid.Corpora;
import corpora.modid.util.dataTypes.ShellDataComponent;
import net.minecraft.core.UUIDUtil;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

import java.util.*;

public class EntityRegistryState extends SavedData {

    private Map<UUID, ShellDataComponent> shellMap = new HashMap<>();

    public EntityRegistryState() {}

    public EntityRegistryState(Map<UUID, ShellDataComponent> map) {
        this.shellMap = new HashMap<>(map);
    }

    public static EntityRegistryState get(ServerLevel level) {

        if (level == null) {
            return new EntityRegistryState();
        }
        return level.getDataStorage().computeIfAbsent(TYPE);
    }

    public ShellDataComponent get(UUID uuid) {
        return shellMap.get(uuid);
    }

    public void put(ShellDataComponent shell) {
        if (shell == null || shell.uuid() == null) return;

        shellMap.put(shell.uuid(), shell);
        setDirty();
    }

    public void remove(UUID uuid) {
        if (shellMap.remove(uuid) != null) {
            setDirty();
        }
    }

    public int size() {
        return shellMap.size();
    }

    public int cleanupNullEntries(ServerLevel world) {
        int removed = 0;

        Iterator<Map.Entry<UUID, ShellDataComponent>> iterator = shellMap.entrySet().iterator();

        while (iterator.hasNext()) {
            Map.Entry<UUID, ShellDataComponent> entry = iterator.next();

            UUID uuid = entry.getKey();
            Entity entity = world.getEntity(uuid);

            if (entity == null || entity.isRemoved()) {
                iterator.remove();
                removed++;
            }
        }

        if (removed > 0) {
            setDirty();
        }

        return removed;
    }


    public Collection<ShellDataComponent> getAll() {
        return Collections.unmodifiableCollection(shellMap.values());
    }



    public Map<UUID, ShellDataComponent> saveStorage() {
        return new HashMap<>(shellMap);
    }

    public static final Codec<EntityRegistryState> CODEC =
            Codec.unboundedMap(UUIDUtil.STRING_CODEC, ShellDataComponent.CODEC)
                    .xmap(
                            map -> new EntityRegistryState(new HashMap<>(map)),
                            EntityRegistryState::saveStorage
                    );

    private static final SavedDataType<EntityRegistryState> TYPE = new SavedDataType<>(
            Identifier.fromNamespaceAndPath(Corpora.MOD_ID, "saved_block_data"), // The unique name for this saved data.
            EntityRegistryState::new, // If there's no 'SavedBlockData', yet create one and refresh fields.
            CODEC, // The codec used for serialization/deserialization.
            null // A data fixer, which is not needed here.
    );

}