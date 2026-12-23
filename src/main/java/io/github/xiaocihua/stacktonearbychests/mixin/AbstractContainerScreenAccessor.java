package io.github.xiaocihua.stacktonearbychests.mixin;

import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(AbstractContainerScreen.class)
public interface AbstractContainerScreenAccessor {

    @Accessor("leftPos")
    int getX();

    @Accessor("leftPos")
    void setX(int x);

    @Accessor("topPos")
    int getY();

    @Accessor("topPos")
    void setY(int y);

    @Accessor
    int getImageWidth();

    @Accessor
    int getImageHeight();

    @Invoker
    @Nullable
    SlotWidget invokeGetHoveredSlot();
}
