package corpora.modid.entity;

import corpora.modid.Corpora;
import corpora.modid.entity.custom.ShellEntity;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;

/*
* Make my monster grow!!!!
* or ya know, just exist.
* */
public class ModEntities {

    public static final EntityType<ShellEntity> SHELL = register(
            EntityType.Builder.of(ShellEntity::new, MobCategory.MISC)
                    .sized(0.6f, 1.8f)
    );

    private static <T extends Entity> EntityType<T> register(EntityType.Builder<T> builder) {
        ResourceKey<EntityType<?>> key = ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(Corpora.MOD_ID, "shell"));
        return Registry.register(BuiltInRegistries.ENTITY_TYPE, key, builder.build(key));
    }

    public static void registerModEntityTypes() {
        Corpora.LOGGER.info("Registering EntityTypes for " + Corpora.MOD_ID);
    }

    public static void registerAttributes() {
        FabricDefaultAttributeRegistry.register(SHELL, ShellEntity.createAttributes());
    }
}