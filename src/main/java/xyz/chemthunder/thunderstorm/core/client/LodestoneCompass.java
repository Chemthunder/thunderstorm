package xyz.chemthunder.thunderstorm.core.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.GlobalPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.util.EasingType;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Unit;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.LodestoneTracker;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;
import xyz.chemthunder.thunderstorm.core.Thunderstorm;
import xyz.chemthunder.thunderstorm.core.client.model.PlaneModel;
import xyz.chemthunder.thunderstorm.core.index.client.TModelLayerLocations;

/**
 * @author Chemthunder
 */
public abstract class LodestoneCompass {
    public static float scale = 0.0F;

    public static @Nullable GlobalPos last = null;

    public static String lastName = "";

    public static void tick(Minecraft minecraft) {
        if (!minecraft.isPaused()) {
            LocalPlayer localPlayer = minecraft.player;
            if (localPlayer == null) return;

            ItemStack itemStack = localPlayer.getMainHandItem();

            if (!itemStack.isEmpty()) {
                if (itemStack.has(DataComponents.LODESTONE_TRACKER)) {
                    LodestoneTracker lodestoneTracker = itemStack.get(DataComponents.LODESTONE_TRACKER);

                    if (lodestoneTracker != null) {
                        if (lodestoneTracker.target().isPresent()) {
                            last = lodestoneTracker.target().get();

                            if (scale < 1.0F) {
                                scale += 0.05F;
                            }
                        }

                        if (itemStack.getCustomName() != null) {
                            lastName = itemStack.getCustomName().getString();
                        }
                    }
                }
            } else {
                if (scale > 0.0F) {
                    scale -= 0.05F;
                }
            }
        }
    }

    public static void render(PoseStack pose, SubmitNodeCollector node, CameraRenderState cam) {
        Minecraft minecraft = Minecraft.getInstance();

        Player player = minecraft.player;
        if (player == null || last == null) return;

        if (scale > 0) {
            EntityModelSet modelSet = minecraft.getEntityModels();

            Vec3 cPos = cam.pos;

            Level local = minecraft.level;
            if (local == null) return;

            PlaneModel plane = new PlaneModel(modelSet.bakeLayer(TModelLayerLocations.PLANE));

            Vec3 pointVec = new Vec3(last.pos()).add(0.5, 1, 0.5);
            float pointSize = EasingType.IN_OUT_CUBIC.apply(scale) * 0.7F;

            pose.pushPose();

            pose.translate(cPos.vectorTo(pointVec).normalize().scale(2));

            pose.scale(pointSize, pointSize, pointSize);

            pose.rotate(cam.orientation);
            pose.rotate(Axis.XP.rotationDegrees(90));

            pose.pushPose();

            node.submitModel(
                    plane,
                    Unit.INSTANCE,
                    pose,
                    RenderTypes.eyes(Thunderstorm.id("textures/render/ping.png")),
                    LightCoordsUtil.FULL_BRIGHT,
                    OverlayTexture.NO_OVERLAY,
                    0x00
            );

            pose.popPose();

            String text = "waypoint";

            Font font = minecraft.font;

            pose.scale(0.02F, 0.02F, 0.02F);

            pose.rotate(Axis.XP.rotationDegrees(90));

            pose.translate(0, -30, 0);

            pose.translate(-(font.width(text) / 2F), 0, 0);

            node.submitText(
                    pose,
                    0, 0,
                    Component.literal(text).getVisualOrderText(),
                    false,
                    Font.DisplayMode.NORMAL,
                    LightCoordsUtil.FULL_BRIGHT,
                    0xFFffffff,
                    0x00,
                    0x00
            );

            pose.popPose();
        }
    }
}
