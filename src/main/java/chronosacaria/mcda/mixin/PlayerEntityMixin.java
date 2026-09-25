package chronosacaria.mcda.mixin;

import chronosacaria.mcda.api.interfaces.IMcdaBooleans;
import chronosacaria.mcda.api.interfaces.IMcdaCooldowns;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin
        extends LivingEntity
        implements IMcdaBooleans, IMcdaCooldowns {

    protected PlayerEntityMixin(EntityType<? extends LivingEntity> entityType, World world) {
        super(entityType, world);
    }

    @SuppressWarnings("WrongEntityDataParameterClass")
    private static final TrackedData<Boolean> FIRE_TRAIL = DataTracker.registerData(PlayerEntity.class, TrackedDataHandlerRegistry.BOOLEAN);

    // TRAVELCORE: оставшиеся тики перезарядки эффектов брони
    @Unique
    private static final String NIMBLE_TURTLE_COOLDOWN_KEY = "mcda_nimble_turtle_cooldown";
    @Unique
    private static final String FALSE_IDOL_COOLDOWN_KEY = "mcda_false_idol_cooldown";
    @Unique
    private int mcda$nimbleTurtleCooldown = 0;
    @Unique
    private int mcda$falseIdolCooldown = 0;

    @Override
    public DataTracker getDataTracker(){ return dataTracker; }

    @Inject(method = "tick", at = @At("HEAD"))
    private void mcda$tickArmorCooldowns(CallbackInfo ci) {
        if (this.getWorld().isClient)
            return;
        if (mcda$nimbleTurtleCooldown > 0)
            mcda$nimbleTurtleCooldown--;
        if (mcda$falseIdolCooldown > 0)
            mcda$falseIdolCooldown--;
    }

    @Inject(method = "initDataTracker", at = @At("TAIL"))
    protected void mcda$injectInitDataTracker(CallbackInfo ci) {
        dataTracker.startTracking(FIRE_TRAIL, false);
    }

    @Inject(method = "writeCustomDataToNbt", at = @At("TAIL"))
    public void mcda$injectWriteCustomDataToNbt(NbtCompound nbt, CallbackInfo ci) {
        nbt.putBoolean("fire_trail_boolean", isFireTrailEnabled());
        nbt.putInt(NIMBLE_TURTLE_COOLDOWN_KEY, mcda$nimbleTurtleCooldown);
        nbt.putInt(FALSE_IDOL_COOLDOWN_KEY, mcda$falseIdolCooldown);
    }

    @Inject(method = "readCustomDataFromNbt", at = @At("RETURN"))
    public void mcda$injectReadCustomDataFromNbt(NbtCompound nbt, CallbackInfo ci) {
        setFireTrailEnabled(nbt.getBoolean("fire_trail_boolean"));
        // getInt возвращает 0, если ключа нет (старые сохранения)
        mcda$nimbleTurtleCooldown = Math.max(0, nbt.getInt(NIMBLE_TURTLE_COOLDOWN_KEY));
        mcda$falseIdolCooldown = Math.max(0, nbt.getInt(FALSE_IDOL_COOLDOWN_KEY));
    }

    @Override
    public boolean isFireTrailEnabled() {
        return dataTracker.get(FIRE_TRAIL);
    }

    @Override
    public void setFireTrailEnabled(boolean fireTrailEnabled) {
        dataTracker.set(FIRE_TRAIL, fireTrailEnabled);
    }

    @Override
    public int getMcdaNimbleTurtleCooldown() {
        return mcda$nimbleTurtleCooldown;
    }

    @Override
    public void setMcdaNimbleTurtleCooldown(int ticks) {
        mcda$nimbleTurtleCooldown = Math.max(0, ticks);
    }

    @Override
    public int getMcdaFalseIdolCooldown() {
        return mcda$falseIdolCooldown;
    }

    @Override
    public void setMcdaFalseIdolCooldown(int ticks) {
        mcda$falseIdolCooldown = Math.max(0, ticks);
    }
}
