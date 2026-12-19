package xyz.chemthunder.thunderstorm.core.index.client;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import xyz.chemthunder.thunderstorm.core.Thunderstorm;
import xyz.chemthunder.thunderstorm.core.client.model.PlaneModel;

/**
 * @author Chemthunder
 */
@Environment(EnvType.CLIENT)
public interface TModelLayerLocations {
    ModelLayerLocation PLANE = new ModelLayerLocation(Thunderstorm.id("plane"), "main");

    static void clinit() {
        ModelLayerRegistry.registerModelLayer(PLANE, PlaneModel::getLayerDefinition);
    }
}
