package xyz.chemthunder.thunderstorm.mixin;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.LodestoneTracker;
import net.minecraft.world.item.component.TooltipProvider;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

import java.util.Optional;
import java.util.function.Consumer;

/**
 * @author Chemthunder
 */
@Mixin(value = LodestoneTracker.class)
public abstract class LodestoneTrackerMixin implements TooltipProvider {
    @Shadow @Final private Optional<GlobalPos> target;

    @Override
    public void addToTooltip(Item.TooltipContext context, Consumer<Component> consumer, TooltipFlag flag, DataComponentGetter components) {
        if (this.target.isPresent()) {
            GlobalPos globalPos = this.target.get();

            BlockPos blockPos = globalPos.pos();

            consumer.accept(Component.empty()
                    .append(Component.literal("Bound to ").withStyle(ChatFormatting.GRAY))
                    .append(Component.literal(blockPos.getX() + "").withStyle(ChatFormatting.YELLOW))
                    .append(Component.literal(", ").withStyle(ChatFormatting.GRAY))
                    .append(Component.literal(blockPos.getY() + "").withStyle(ChatFormatting.YELLOW))
                    .append(Component.literal(", ").withStyle(ChatFormatting.GRAY))
                    .append(Component.literal(blockPos.getZ() + "").withStyle(ChatFormatting.YELLOW))
                    .append(Component.literal("]").withStyle(ChatFormatting.GRAY))
            );

            consumer.accept(Component.literal("In dimension: ").withStyle(ChatFormatting.GRAY).append(Component.literal(globalPos.dimension().identifier().toShortString()).withStyle(ChatFormatting.YELLOW)));
        }
    }
}
