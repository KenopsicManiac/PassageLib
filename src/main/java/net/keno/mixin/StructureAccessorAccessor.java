package net.keno.mixin;

import net.minecraft.world.WorldAccess;
import net.minecraft.world.gen.StructureAccessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

// Holy that's a weird name
@Mixin(StructureAccessor.class)
public interface StructureAccessorAccessor {
    @Accessor("world")
    WorldAccess passagelib$getWorld();
}
