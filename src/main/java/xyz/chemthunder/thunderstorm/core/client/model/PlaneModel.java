package xyz.chemthunder.thunderstorm.core.client.model;

import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.rendertype.RenderTypes;

/**
 * @author Chemthunder
 */
public class PlaneModel extends Model.Simple {
    public PlaneModel(ModelPart root) {
        super(root, RenderTypes::entityCutout);
    }

    public static LayerDefinition getLayerDefinition() {
        MeshDefinition mesh = new MeshDefinition();

        mesh.getRoot().addOrReplaceChild(
                "bone",
                CubeListBuilder.create()
                        .texOffs(-16, 0)
                        .addBox(-8.0F, 0.0F, -8.0F, 16.0F, 0.0F, 16.0F, new CubeDeformation(0.0F)),
                PartPose.offset(0.0F, 0.0F, 0.0F)
        );

        return LayerDefinition.create(mesh, 16, 16);
    }
}
