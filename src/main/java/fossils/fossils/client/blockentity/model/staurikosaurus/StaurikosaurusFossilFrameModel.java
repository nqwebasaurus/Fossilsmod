package fossils.fossils.client.blockentity.model.staurikosaurus;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class StaurikosaurusFossilFrameModel extends SkullModelBase {
	private final ModelPart fossil;
	private final ModelPart root;
	private final ModelPart basin;
	private final ModelPart body;
	private final ModelPart body2;
	private final ModelPart chest;
	private final ModelPart neck1;
	private final ModelPart neck2;
	private final ModelPart neck3;
	private final ModelPart neck4;
	private final ModelPart head1;
	private final ModelPart jaw1;
	private final ModelPart leftFace;
	private final ModelPart rightFace;
	private final ModelPart upperarm2;
	private final ModelPart lowerarm2;
	private final ModelPart hand2;
	private final ModelPart hand3;
	private final ModelPart hand4;
	private final ModelPart upperarm3;
	private final ModelPart lowerarm3;
	private final ModelPart hand5;
	private final ModelPart hand6;
	private final ModelPart hand7;
	private final ModelPart bone;
	private final ModelPart bone3;
	private final ModelPart tail1;
	private final ModelPart tail2;
	private final ModelPart tail3;
	private final ModelPart tail4;
	private final ModelPart tail5;
	private final ModelPart tail6;
	private final ModelPart tail7;
	private final ModelPart tail8;
	private final ModelPart upperleg1;
	private final ModelPart lowerleg1;
	private final ModelPart feet1;
	private final ModelPart toes1;
	private final ModelPart toes2;
	private final ModelPart upperleg2;
	private final ModelPart lowerleg2;
	private final ModelPart feet2;
	private final ModelPart toes3;
	private final ModelPart toes4;
	private final ModelPart bone2;
	private final ModelPart bone4;

	public StaurikosaurusFossilFrameModel(ModelPart root) {
		this.fossil = root.getChild("fossil");
		this.root = this.fossil.getChild("root");
		this.basin = this.root.getChild("basin");
		this.body = this.basin.getChild("body");
		this.body2 = this.body.getChild("body2");
		this.chest = this.body2.getChild("chest");
		this.neck1 = this.chest.getChild("neck1");
		this.neck2 = this.neck1.getChild("neck2");
		this.neck3 = this.neck2.getChild("neck3");
		this.neck4 = this.neck3.getChild("neck4");
		this.head1 = this.neck4.getChild("head1");
		this.jaw1 = this.head1.getChild("jaw1");
		this.leftFace = this.head1.getChild("leftFace");
		this.rightFace = this.head1.getChild("rightFace");
		this.upperarm2 = this.chest.getChild("upperarm2");
		this.lowerarm2 = this.upperarm2.getChild("lowerarm2");
		this.hand2 = this.lowerarm2.getChild("hand2");
		this.hand3 = this.lowerarm2.getChild("hand3");
		this.hand4 = this.lowerarm2.getChild("hand4");
		this.upperarm3 = this.chest.getChild("upperarm3");
		this.lowerarm3 = this.upperarm3.getChild("lowerarm3");
		this.hand5 = this.lowerarm3.getChild("hand5");
		this.hand6 = this.lowerarm3.getChild("hand6");
		this.hand7 = this.lowerarm3.getChild("hand7");
		this.bone = this.chest.getChild("bone");
		this.bone3 = this.chest.getChild("bone3");
		this.tail1 = this.basin.getChild("tail1");
		this.tail2 = this.tail1.getChild("tail2");
		this.tail3 = this.tail2.getChild("tail3");
		this.tail4 = this.tail3.getChild("tail4");
		this.tail5 = this.tail4.getChild("tail5");
		this.tail6 = this.tail5.getChild("tail6");
		this.tail7 = this.tail6.getChild("tail7");
		this.tail8 = this.tail7.getChild("tail8");
		this.upperleg1 = this.basin.getChild("upperleg1");
		this.lowerleg1 = this.upperleg1.getChild("lowerleg1");
		this.feet1 = this.lowerleg1.getChild("feet1");
		this.toes1 = this.feet1.getChild("toes1");
		this.toes2 = this.toes1.getChild("toes2");
		this.upperleg2 = this.basin.getChild("upperleg2");
		this.lowerleg2 = this.upperleg2.getChild("lowerleg2");
		this.feet2 = this.lowerleg2.getChild("feet2");
		this.toes3 = this.feet2.getChild("toes3");
		this.toes4 = this.toes3.getChild("toes4");
		this.bone2 = this.basin.getChild("bone2");
		this.bone4 = this.basin.getChild("bone4");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition fossil = partdefinition.addOrReplaceChild("fossil", CubeListBuilder.create().texOffs(1, 1).addBox(-0.5F, -27.0F, -0.4F, 1.0F, 27.0F, 1.0F, new CubeDeformation(-0.16F))
				.texOffs(1, 1).addBox(-0.5F, -26.0F, -19.7F, 1.0F, 26.0F, 1.0F, new CubeDeformation(-0.16F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cube_r1 = fossil.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(1, 1).addBox(0.7F, -4.0F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(1, 1).addBox(6.3F, -4.0F, 18.8F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -19.0F, -19.2F, 0.0F, 0.0F, -1.5708F));

		PartDefinition root = fossil.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, -19.0F, 0.0F));

		PartDefinition basin = root.addOrReplaceChild("basin", CubeListBuilder.create(), PartPose.offset(-0.2F, -8.8015F, -0.4651F));

		PartDefinition cube_r2 = basin.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(34, 35).addBox(0.2F, 0.6506F, 9.1202F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(25, 26).addBox(0.2F, 0.6506F, -0.5798F, 1.0F, 2.0F, 10.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.5F, -0.6107F, -3.9205F, -0.0873F, 0.0F, 0.0F));

		PartDefinition body = basin.addOrReplaceChild("body", CubeListBuilder.create().texOffs(50, 10).addBox(-0.3F, 0.6812F, -7.5044F, 1.0F, 2.0F, 7.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -0.6791F, -3.7667F, 0.0087F, 0.0F, 0.0F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create().texOffs(7, 60).addBox(-0.9F, 0.1875F, -5.1159F, 1.0F, 2.0F, 5.0F, new CubeDeformation(-0.15F))
				.texOffs(11, 64).addBox(-0.9F, 0.1875F, -5.8159F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.6F, 0.4686F, -7.1385F, 0.1222F, 0.0F, 0.0F));

		PartDefinition chest = body2.addOrReplaceChild("chest", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, -0.5376F, -4.9586F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r3 = chest.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(19, 50).addBox(-0.5F, -1.0F, -6.9F, 1.0F, 2.0F, 7.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.1F, 1.7782F, -0.4666F, 0.1222F, 0.0173F, 0.0021F));

		PartDefinition neck1 = chest.addOrReplaceChild("neck1", CubeListBuilder.create().texOffs(72, 48).addBox(-0.475F, -0.0056F, -4.1655F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, 1.5694F, -6.7967F, 0.0505F, 0.1743F, 0.0088F));

		PartDefinition neck2 = neck1.addOrReplaceChild("neck2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0603F, -3.8577F, -0.5111F, 0.1737F, -0.0469F));

		PartDefinition cube_r4 = neck2.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(82, 25).addBox(-0.5F, -0.5F, 2.45F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(80, 23).addBox(-0.5F, -0.5F, -0.25F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.025F, 1.0909F, -2.9366F, 0.2182F, 0.0F, 0.0F));

		PartDefinition neck3 = neck2.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, 0.431F, -2.8729F, 0.0994F, 0.1902F, 0.1273F));

		PartDefinition cube_r5 = neck3.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(68, 81).addBox(0.1F, -0.3F, 0.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, 0.8012F, -3.3445F, 0.1222F, 0.0F, 0.0F));

		PartDefinition neck4 = neck3.addOrReplaceChild("neck4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.36F, -2.8054F, 0.0875F, 0.082F, 0.0298F));

		PartDefinition cube_r6 = neck4.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(80, 8).addBox(0.1F, -0.3F, 0.65F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, 0.8012F, -3.3445F, 0.1222F, 0.0F, 0.0F));

		PartDefinition head1 = neck4.addOrReplaceChild("head1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.52F, 0.5047F, -2.8429F, 0.1219F, 0.0885F, -0.2505F));

		PartDefinition jaw1 = head1.addOrReplaceChild("jaw1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.4728F, 0.8854F, 0.5672F, 0.0F, 0.0F));

		PartDefinition leftFace = head1.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offset(-1.4F, 0.9642F, -1.2355F));

		PartDefinition rightFace = head1.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offset(1.56F, 0.9642F, -1.2355F));

		PartDefinition upperarm2 = chest.addOrReplaceChild("upperarm2", CubeListBuilder.create(), PartPose.offsetAndRotation(3.0537F, 6.9238F, -4.0932F, 0.4132F, 0.2534F, -0.1391F));

		PartDefinition lowerarm2 = upperarm2.addOrReplaceChild("lowerarm2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0028F, 6.5535F, 3.6204F, -0.6009F, 0.1456F, 0.013F));

		PartDefinition hand2 = lowerarm2.addOrReplaceChild("hand2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.3409F, 6.0536F, -0.4402F, 0.0709F, -0.0699F, 0.2937F));

		PartDefinition hand3 = lowerarm2.addOrReplaceChild("hand3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0086F, 5.992F, 0.2563F, 0.0794F, -0.06F, 0.1629F));

		PartDefinition hand4 = lowerarm2.addOrReplaceChild("hand4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2005F, 6.2237F, -0.0496F, 0.1582F, -0.0699F, 0.2937F));

		PartDefinition upperarm3 = chest.addOrReplaceChild("upperarm3", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.8537F, 6.9238F, -4.0932F, 0.5004F, -0.2534F, 0.1391F));

		PartDefinition lowerarm3 = upperarm3.addOrReplaceChild("lowerarm3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0028F, 6.5535F, 3.6204F, -0.9499F, -0.1456F, -0.013F));

		PartDefinition hand5 = lowerarm3.addOrReplaceChild("hand5", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3409F, 6.0536F, -0.4402F, 0.0709F, 0.0699F, -0.2937F));

		PartDefinition hand6 = lowerarm3.addOrReplaceChild("hand6", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0086F, 5.992F, 0.2563F, 0.082F, 0.0565F, -0.1194F));

		PartDefinition hand7 = lowerarm3.addOrReplaceChild("hand7", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.2005F, 6.2237F, -0.0496F, 0.1582F, 0.0699F, -0.2937F));

		PartDefinition bone = chest.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(-0.5F, 9.4838F, 1.3422F));

		PartDefinition bone3 = chest.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offset(0.7F, 9.4838F, 1.3422F));

		PartDefinition tail1 = basin.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(19, 39).addBox(0.2F, -0.2772F, -0.3335F, 1.0F, 2.0F, 8.0F, new CubeDeformation(-0.15F))
				.texOffs(26, 46).addBox(0.2F, -0.2772F, 7.3665F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.5F, 1.1873F, 6.0008F, -0.1206F, -0.0866F, 0.0105F));

		PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(0, 39).addBox(0.2F, -0.2101F, -0.291F, 1.0F, 2.0F, 8.0F, new CubeDeformation(-0.15F))
				.texOffs(7, 46).addBox(0.2F, -0.2101F, 7.409F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -0.0351F, 7.8889F, 0.2236F, -0.0851F, -0.0193F));

		PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.2772F, 8.004F, 0.1677F, -0.043F, -0.0073F));

		PartDefinition cube_r7 = tail3.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(48, 26).addBox(-0.5F, -0.5F, -0.2F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.7F, 0.6047F, -0.0717F, -0.0044F, 0.0F, 0.0F));

		PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create().texOffs(0, 13).addBox(0.2F, 0.1668F, -0.4607F, 1.0F, 1.0F, 11.0F, new CubeDeformation(-0.15F))
				.texOffs(9, 22).addBox(0.2F, 0.1668F, 10.2393F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -0.067F, 7.6106F, 0.0369F, -0.1782F, 0.0794F));

		PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.037F, 10.8959F, -0.2298F, 0.2374F, -0.1414F));

		PartDefinition cube_r8 = tail5.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(25, 13).addBox(-0.5F, -0.5F, -0.2F, 1.0F, 1.0F, 11.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.575F, 0.7169F, 0.2393F, 0.0F, 0.0131F, 0.0F));

		PartDefinition tail6 = tail5.addOrReplaceChild("tail6", CubeListBuilder.create().texOffs(0, 26).addBox(0.2F, 0.2418F, -0.0357F, 1.0F, 1.0F, 11.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -0.037F, 10.8959F, -0.1437F, 0.216F, -0.031F));

		PartDefinition tail7 = tail6.addOrReplaceChild("tail7", CubeListBuilder.create().texOffs(57, 42).addBox(0.2F, 0.3168F, -0.1357F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -0.0373F, 10.9716F, -0.1813F, 0.2577F, -0.0467F));

		PartDefinition tail8 = tail7.addOrReplaceChild("tail8", CubeListBuilder.create().texOffs(38, 39).addBox(0.2F, 0.3418F, -0.1857F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, 0.001F, 5.9263F, -0.1562F, 0.3019F, -0.0468F));

		PartDefinition upperleg1 = basin.addOrReplaceChild("upperleg1", CubeListBuilder.create(), PartPose.offsetAndRotation(3.4F, 1.9811F, 0.8218F, -0.0785F, 0.0F, 0.0F));

		PartDefinition lowerleg1 = upperleg1.addOrReplaceChild("lowerleg1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.1F, 11.4417F, -0.4438F, 1.0036F, 0.0F, 0.0F));

		PartDefinition feet1 = lowerleg1.addOrReplaceChild("feet1", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.1F, 13.631F, 0.4592F, -0.9559F, 0.0F, 0.0F));

		PartDefinition toes1 = feet1.addOrReplaceChild("toes1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 5.1583F, 0.0265F, 0.3074F, 0.0F, 0.0F));

		PartDefinition toes2 = toes1.addOrReplaceChild("toes2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0141F, -2.64F, -0.2599F, 0.0F, 0.0F));

		PartDefinition upperleg2 = basin.addOrReplaceChild("upperleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.0F, 1.9811F, 0.8218F, -0.9076F, 0.0F, 0.0F));

		PartDefinition lowerleg2 = upperleg2.addOrReplaceChild("lowerleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.1F, 11.4417F, -0.4438F, 1.4835F, 0.0F, 0.0F));

		PartDefinition feet2 = lowerleg2.addOrReplaceChild("feet2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.1F, 13.631F, 0.4592F, -1.3355F, 0.0F, 0.0F));

		PartDefinition toes3 = feet2.addOrReplaceChild("toes3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 5.1583F, 0.0265F, 1.6163F, 0.0F, 0.0F));

		PartDefinition toes4 = toes3.addOrReplaceChild("toes4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0141F, -2.64F, -0.5217F, 0.0F, 0.0F));

		PartDefinition bone2 = basin.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offset(2.1F, 2.8694F, 0.0452F));

		PartDefinition bone4 = basin.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offset(-1.7F, 2.8694F, 0.0452F));

		return LayerDefinition.create(meshdefinition, 112, 112);
	}

	@Override
	public void setupAnim(float p_170950_, float p_170951_, float p_170952_) {		
		this.fossil.yRot = p_170951_ * ((float)Math.PI / 180F);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		fossil.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}
}