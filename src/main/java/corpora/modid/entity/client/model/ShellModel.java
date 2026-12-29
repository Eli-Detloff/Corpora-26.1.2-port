package corpora.modid.entity.client.model;

import corpora.modid.Corpora;
import corpora.modid.entity.client.render.ShellEntityRenderState;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.Identifier;

/*
* I ended up using a but of AI here to convert the
* file so it works with a human skin. I did it awhile
* ago so I don't remember what the exact issue was, but
* it was pretty annoying. Something to do with block bench.
*/

public class ShellModel extends EntityModel<ShellEntityRenderState> {

    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(
                    Identifier.fromNamespaceAndPath(Corpora.MOD_ID, "shellmodel"),
                    "main"
            );

    private final ModelPart waist;
    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart rightArm;
    private final ModelPart leftArm;
    private final ModelPart rightLeg;
    private final ModelPart leftLeg;

    public ShellModel(ModelPart root) {
        super(root);

        this.waist = root.getChild("Waist");
        this.head = this.waist.getChild("Head");
        this.body = this.waist.getChild("Body");

        this.rightArm = this.waist.getChild("Right_Arm");
        this.leftArm = this.waist.getChild("Left_Arm");

        this.rightLeg = root.getChild("Right_Leg");
        this.leftLeg = root.getChild("Left_Leg");
    }

    public static LayerDefinition createBodyLayer() {

        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        PartDefinition waist = root.addOrReplaceChild("Waist",
                CubeListBuilder.create(),
                PartPose.offset(0.0F, 12.0F, 0.0F));

        waist.addOrReplaceChild("Head",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-4, -8, -4, 8, 8, 8)
                        .texOffs(32, 0)
                        .addBox(-4, -8, -4, 8, 8, 8, new CubeDeformation(0.5F)),
                PartPose.offset(0, -12, 0));

        waist.addOrReplaceChild("Body",
                CubeListBuilder.create()
                        .texOffs(16, 16)
                        .addBox(-4, 0, -2, 8, 12, 4)
                        .texOffs(16, 32)
                        .addBox(-4, 0, -2, 8, 12, 4, new CubeDeformation(0.25F)),
                PartPose.offset(0, -12, 0));

        waist.addOrReplaceChild("Right_Arm",
                CubeListBuilder.create()
                        .texOffs(40, 16)
                        .addBox(-3, -2, -2, 4, 12, 4)
                        .texOffs(40, 32)
                        .addBox(-3, -2, -2, 4, 12, 4, new CubeDeformation(0.25F)),
                PartPose.offset(-5, -10, 0));

        waist.addOrReplaceChild("Left_Arm",
                CubeListBuilder.create()
                        .texOffs(32, 48)
                        .addBox(-1, -2, -2, 4, 12, 4)
                        .texOffs(48, 48)
                        .addBox(-1, -2, -2, 4, 12, 4, new CubeDeformation(0.25F)),
                PartPose.offset(5, -10, 0));

        root.addOrReplaceChild("Right_Leg",
                CubeListBuilder.create()
                        .texOffs(0, 16)
                        .addBox(-2, 0, -2, 4, 12, 4)
                        .texOffs(0, 32)
                        .addBox(-2, 0, -2, 4, 12, 4, new CubeDeformation(0.25F)),
                PartPose.offset(-1.9F, 12, 0));

        root.addOrReplaceChild("Left_Leg",
                CubeListBuilder.create()
                        .texOffs(16, 48)
                        .addBox(-2, 0, -2, 4, 12, 4)
                        .texOffs(0, 48)
                        .addBox(-2, 0, -2, 4, 12, 4, new CubeDeformation(0.25F)),
                PartPose.offset(1.9F, 12, 0));

        return LayerDefinition.create(mesh, 64, 64);
    }


}