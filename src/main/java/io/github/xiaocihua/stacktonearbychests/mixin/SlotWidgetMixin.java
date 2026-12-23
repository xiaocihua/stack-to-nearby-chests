package io.github.xiaocihua.stacktonearbychests.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import io.github.xiaocihua.stacktonearbychests.LockedSlots;
import io.github.xiaocihua.stacktonearbychests.ModOptions;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SlotWidget.class)
public abstract class SlotWidgetMixin extends AbstractWidget {
    @Final
    @Shadow
    private Slot slot;

    public SlotWidgetMixin(int x, int y, int width, int height, Component message) {
        super(x, y, width, height, message);
    }

    @WrapOperation(method = "extractWidgetRenderState", at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/GuiGraphicsExtractor;item(Lnet/minecraft/world/item/ItemStack;III)V"))
    private void drawFavoriteItemMarker(GuiGraphicsExtractor instance, ItemStack itemStack, int x, int y, int seed, Operation<Void> original) {
        ModOptions options = ModOptions.get();
        boolean shouldDraw = options.appearance.alwaysShowMarkersForFavoritedItems.booleanValue()
                || options.keymap.showMarkersForFavoritedItemsKey.isPressed()
                || options.keymap.markAsFavoriteKey.isPressed();
        Identifier id = options.appearance.favoriteItemStyle;
        Identifier sprite = Identifier.fromNamespaceAndPath(id.getNamespace(), "textures/item/" + id.getPath() + ".png");

        if (shouldDraw && LockedSlots.isLocked(slot) && LockedSlots.BACKGROUND_FAVORITE_INDICATOR_STYLES.contains(id)) {
            instance.blit(GuiPipeline.TEXTURED, sprite, x, y, 0, 0, 16, 16, 16, 16);
        }

        original.call(instance, itemStack, x, y, seed);

        if (shouldDraw && LockedSlots.isLocked(slot) && LockedSlots.FOREGROUND_FAVORITE_INDICATOR_STYLES.contains(id)) {
            instance.blit(GuiPipeline.TEXTURED, sprite, x, y, 0, 0, 16, 16, 16, 16);
        }
    }
}
