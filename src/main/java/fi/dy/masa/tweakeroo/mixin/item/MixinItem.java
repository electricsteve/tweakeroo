package fi.dy.masa.tweakeroo.mixin.item;

import com.llamalad7.mixinextras.sugar.Local;

import net.minecraft.core.component.BlockTransformer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.BlockTransformerMappings;
import net.minecraft.world.item.context.UseOnContext;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import fi.dy.masa.tweakeroo.config.Configs;

@Mixin(Item.class)
public abstract class MixinItem
{
    @Shadow public abstract Item asItem();

    /* // TODO 1.19.3+
    @Inject(method = "getGroup", at = @At("HEAD"), cancellable = true)
    private void overrideItemGroup(CallbackInfoReturnable<net.minecraft.item.ItemGroup> cir)
    {
        if (FeatureToggle.TWEAK_CREATIVE_EXTRA_ITEMS.getBooleanValue())
        {
            net.minecraft.item.ItemGroup group = CreativeExtraItems.getGroupFor((net.minecraft.item.Item) (Object) this);

            if (group != null)
            {
                cir.setReturnValue(group);
            }
        }
    }
    */

    @Inject(method = "useOn", at = @At(value = "RETURN", shift = At.Shift.BEFORE), cancellable = true)
    private void useOnMixin(UseOnContext context, CallbackInfoReturnable<InteractionResult> cir, @Local(name = "blockTransformer") BlockTransformer blockTransformer) {
        if (Configs.Disable.DISABLE_AXE_STRIPPING.getBooleanValue() && blockTransformer != null && blockTransformer.equals(BlockTransformerMappings.AXE)) {
            cir.setReturnValue(InteractionResult.PASS);
            cir.cancel();
        }
        if (Configs.Disable.DISABLE_SHOVEL_PATHING.getBooleanValue() && blockTransformer != null && blockTransformer.equals(BlockTransformerMappings.SHOVEL)) {
            cir.setReturnValue(InteractionResult.PASS);
            cir.cancel();
        }
    }
}
