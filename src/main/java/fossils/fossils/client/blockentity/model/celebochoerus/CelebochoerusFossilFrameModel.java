package fossils.fossils.client.blockentity.model.celebochoerus;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class CelebochoerusFossilFrameModel extends SkullModelBase {
	private final ModelPart fossil;
	private final ModelPart hips;
	private final ModelPart bone2;
	private final ModelPart bone4;
	private final ModelPart leftLeg6;
	private final ModelPart leftLeg7;
	private final ModelPart leftArm5;
	private final ModelPart leftArm6;
	private final ModelPart leftArmHoof;
	private final ModelPart rightLeg6;
	private final ModelPart rightLeg7;
	private final ModelPart rightArm5;
	private final ModelPart rightArm6;
	private final ModelPart rightArmHoof;
	private final ModelPart body2;
	private final ModelPart body3;
	private final ModelPart body;
	private final ModelPart body4;
	private final ModelPart body5;
	private final ModelPart chest;
	private final ModelPart chest2;
	private final ModelPart leftarm;
	private final ModelPart leftarm2;
	private final ModelPart leftArm3;
	private final ModelPart leftArm4;
	private final ModelPart leftArmHoof2;
	private final ModelPart rightarm;
	private final ModelPart rightarm2;
	private final ModelPart rightArm3;
	private final ModelPart rightArm4;
	private final ModelPart rightArmHoof2;
	private final ModelPart bone;
	private final ModelPart bone3;
	private final ModelPart neck3;
	private final ModelPart neck2;
	private final ModelPart neck;
	private final ModelPart neck4;
	private final ModelPart head;
	private final ModelPart leftFace;
	private final ModelPart rightFace;
	private final ModelPart tusk;
	private final ModelPart tusk2;
	private final ModelPart jaw;
	private final ModelPart tail;
	private final ModelPart tail2;
	private final ModelPart tail3;
	private final ModelPart tail4;
	private final ModelPart tail5;
	private final ModelPart tail6;
	private final ModelPart tail7;
	private final ModelPart tail8;

	public CelebochoerusFossilFrameModel(ModelPart root) {
		this.fossil = root.getChild("fossil");
		this.hips = this.fossil.getChild("hips");
		this.bone2 = this.hips.getChild("bone2");
		this.bone4 = this.hips.getChild("bone4");
		this.leftLeg6 = this.hips.getChild("leftLeg6");
		this.leftLeg7 = this.leftLeg6.getChild("leftLeg7");
		this.leftArm5 = this.leftLeg7.getChild("leftArm5");
		this.leftArm6 = this.leftArm5.getChild("leftArm6");
		this.leftArmHoof = this.leftArm6.getChild("leftArmHoof");
		this.rightLeg6 = this.hips.getChild("rightLeg6");
		this.rightLeg7 = this.rightLeg6.getChild("rightLeg7");
		this.rightArm5 = this.rightLeg7.getChild("rightArm5");
		this.rightArm6 = this.rightArm5.getChild("rightArm6");
		this.rightArmHoof = this.rightArm6.getChild("rightArmHoof");
		this.body2 = this.hips.getChild("body2");
		this.body3 = this.body2.getChild("body3");
		this.body = this.body3.getChild("body");
		this.body4 = this.body.getChild("body4");
		this.body5 = this.body4.getChild("body5");
		this.chest = this.body5.getChild("chest");
		this.chest2 = this.chest.getChild("chest2");
		this.leftarm = this.chest2.getChild("leftarm");
		this.leftarm2 = this.leftarm.getChild("leftarm2");
		this.leftArm3 = this.leftarm2.getChild("leftArm3");
		this.leftArm4 = this.leftArm3.getChild("leftArm4");
		this.leftArmHoof2 = this.leftArm4.getChild("leftArmHoof2");
		this.rightarm = this.chest2.getChild("rightarm");
		this.rightarm2 = this.rightarm.getChild("rightarm2");
		this.rightArm3 = this.rightarm2.getChild("rightArm3");
		this.rightArm4 = this.rightArm3.getChild("rightArm4");
		this.rightArmHoof2 = this.rightArm4.getChild("rightArmHoof2");
		this.bone = this.chest2.getChild("bone");
		this.bone3 = this.chest2.getChild("bone3");
		this.neck3 = this.chest2.getChild("neck3");
		this.neck2 = this.neck3.getChild("neck2");
		this.neck = this.neck2.getChild("neck");
		this.neck4 = this.neck.getChild("neck4");
		this.head = this.neck4.getChild("head");
		this.leftFace = this.head.getChild("leftFace");
		this.rightFace = this.head.getChild("rightFace");
		this.tusk = this.head.getChild("tusk");
		this.tusk2 = this.head.getChild("tusk2");
		this.jaw = this.head.getChild("jaw");
		this.tail = this.hips.getChild("tail");
		this.tail2 = this.tail.getChild("tail2");
		this.tail3 = this.tail2.getChild("tail3");
		this.tail4 = this.tail3.getChild("tail4");
		this.tail5 = this.tail4.getChild("tail5");
		this.tail6 = this.tail5.getChild("tail6");
		this.tail7 = this.tail6.getChild("tail7");
		this.tail8 = this.tail7.getChild("tail8");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition fossil = partdefinition.addOrReplaceChild("fossil", CubeListBuilder.create().texOffs(1, 1).addBox(-0.5F, -26.8F, 10.8F, 1.0F, 27.0F, 1.0F, new CubeDeformation(-0.16F))
				.texOffs(1, 1).addBox(-0.5F, -24.0F, -18.5F, 1.0F, 24.0F, 1.0F, new CubeDeformation(-0.16F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cube_r1 = fossil.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(1, 1).addBox(-2.4F, -4.1F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(1, 1).addBox(3.0F, -3.5F, 28.8F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -18.5F, -18.0F, 0.0F, 0.0F, -1.5708F));

		PartDefinition hips = fossil.addOrReplaceChild("hips", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -27.0925F, 11.709F, -0.2705F, 0.0F, 0.0F));

		PartDefinition cube_r2 = hips.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(41, 22).addBox(-0.5F, 0.725F, -3.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -0.76F, -2.2909F, 0.2793F, 0.0F, 0.0F));

		PartDefinition cube_r3 = hips.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(38, 38).addBox(-0.5F, 0.6F, 1.825F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -0.7F, -4.3F, -0.0698F, 0.0F, 0.0F));

		PartDefinition bone2 = hips.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.6993F, 2.8575F, -1.99F, 0.0146F, 0.1037F, 0.1404F));

		PartDefinition bone4 = hips.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.6993F, 2.8575F, -1.99F, 0.0146F, -0.1037F, -0.1404F));

		PartDefinition leftLeg6 = hips.addOrReplaceChild("leftLeg6", CubeListBuilder.create(), PartPose.offsetAndRotation(3.1F, 4.7325F, 1.6217F, -0.6109F, 0.0F, 0.0F));

		PartDefinition leftLeg7 = leftLeg6.addOrReplaceChild("leftLeg7", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, 8.448F, -0.0901F, 1.7017F, 0.0F, 0.0F));

		PartDefinition leftArm5 = leftLeg7.addOrReplaceChild("leftArm5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4616F, 8.2243F, -2.8216F, -0.9861F, 0.0F, 0.0F));

		PartDefinition leftArm6 = leftArm5.addOrReplaceChild("leftArm6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 6.4073F, 0.1398F, -0.5411F, 0.0F, 0.0F));

		PartDefinition leftArmHoof = leftArm6.addOrReplaceChild("leftArmHoof", CubeListBuilder.create(), PartPose.offset(0.4793F, 2.3267F, 0.2234F));

		PartDefinition rightLeg6 = hips.addOrReplaceChild("rightLeg6", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.1F, 4.7325F, 1.6217F, -0.1309F, 0.0F, 0.0F));

		PartDefinition rightLeg7 = rightLeg6.addOrReplaceChild("rightLeg7", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, 8.448F, -0.0901F, 1.5708F, 0.0F, 0.0F));

		PartDefinition rightArm5 = rightLeg7.addOrReplaceChild("rightArm5", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4616F, 8.2243F, -2.8216F, -1.117F, 0.0F, 0.0F));

		PartDefinition rightArm6 = rightArm5.addOrReplaceChild("rightArm6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 6.4073F, 0.1398F, -0.5847F, 0.0F, 0.0F));

		PartDefinition rightArmHoof = rightArm6.addOrReplaceChild("rightArmHoof", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4793F, 2.3267F, 0.2234F, -0.3054F, 0.0F, 0.0F));

		PartDefinition body2 = hips.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.0437F, -4.9417F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r4 = body2.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 28).addBox(-0.5F, 0.85F, 1.15F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -1.3F, -4.9F, -0.0349F, 0.0F, 0.0F));

		PartDefinition body3 = body2.addOrReplaceChild("body3", CubeListBuilder.create(), PartPose.offset(0.0F, -0.15F, -4.0F));

		PartDefinition cube_r5 = body3.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(29, 11).addBox(-0.5F, 0.85F, 4.475F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(26, 8).addBox(-0.5F, 0.85F, 0.775F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -1.3F, -4.9F, -0.0349F, 0.0F, 0.0F));

		PartDefinition body = body3.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.6876F, -4.0112F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r6 = body.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(0, 22).addBox(-0.5F, 0.45F, -4.05F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -0.2135F, 0.1404F, 0.1745F, 0.0F, 0.0F));

		PartDefinition body4 = body.addOrReplaceChild("body4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1865F, -3.9596F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r7 = body4.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(31, 41).addBox(-0.5F, 0.45F, -4.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F))
				.texOffs(29, 39).addBox(-0.5F, 0.45F, -7.3F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -0.4F, 4.1F, 0.1745F, 0.0F, 0.0F));

		PartDefinition body5 = body4.addOrReplaceChild("body5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.9326F, -2.7499F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r8 = body5.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(18, 45).addBox(-0.5F, 0.325F, -3.025F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.3665F, 0.0F, 0.0F));

		PartDefinition chest = body5.addOrReplaceChild("chest", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.9551F, -2.9564F, -0.1484F, 0.0F, 0.0F));

		PartDefinition cube_r9 = chest.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(3, 9).addBox(-0.5F, 0.5812F, -0.7164F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(0, 6).addBox(-0.5F, 0.5812F, -5.4164F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -0.1F, 0.0F, 0.5847F, 0.0F, 0.0F));

		PartDefinition chest2 = chest.addOrReplaceChild("chest2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 2.6F, -4.0F, 0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r10 = chest2.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(22, 27).addBox(-0.5F, 0.5562F, -7.3164F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -1.7F, 2.5F, 0.5847F, 0.0F, 0.0F));

		PartDefinition leftarm = chest2.addOrReplaceChild("leftarm", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0F, 8.3532F, 0.1383F, -0.5149F, 0.0F, 0.0F));

		PartDefinition leftarm2 = leftarm.addOrReplaceChild("leftarm2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.1616F, 3.4888F, 5.4471F, -0.1309F, 0.0F, 0.0F));

		PartDefinition leftArm3 = leftarm2.addOrReplaceChild("leftArm3", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3F, 7.2815F, 0.2791F, 0.1047F, 0.0F, 0.0F));

		PartDefinition leftArm4 = leftArm3.addOrReplaceChild("leftArm4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 4.8303F, 1.2303F, 0.1134F, 0.0F, 0.0F));

		PartDefinition leftArmHoof2 = leftArm4.addOrReplaceChild("leftArmHoof2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4794F, 2.6267F, 0.0234F, -0.1745F, 0.0F, 0.0F));

		PartDefinition rightarm = chest2.addOrReplaceChild("rightarm", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.0F, 8.3532F, 0.1383F, 0.0524F, 0.0F, 0.0F));

		PartDefinition rightarm2 = rightarm.addOrReplaceChild("rightarm2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.1616F, 3.4888F, 5.4471F, 0.3054F, 0.0F, 0.0F));

		PartDefinition rightArm3 = rightarm2.addOrReplaceChild("rightArm3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.3F, 6.2108F, 0.4004F, -0.7767F, 0.0F, 0.0F));

		PartDefinition rightArm4 = rightArm3.addOrReplaceChild("rightArm4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 4.8303F, 1.2303F, -0.0611F, 0.0F, 0.0F));

		PartDefinition rightArmHoof2 = rightArm4.addOrReplaceChild("rightArmHoof2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4794F, 2.6267F, 0.0234F, -0.0873F, 0.0F, 0.0F));

		PartDefinition bone = chest2.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(3.3339F, 1.721F, -0.5224F, 0.6359F, 0.0269F, -0.083F));

		PartDefinition bone3 = chest2.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.3339F, 1.721F, -0.5224F, 0.6359F, -0.0269F, 0.083F));

		PartDefinition neck3 = chest2.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 2.4705F, -3.033F, 0.9425F, 0.0F, 0.0F));

		PartDefinition cube_r11 = neck3.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(10, 77).addBox(-0.5F, -0.225F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -0.6F, -1.9F, -0.5061F, 0.0F, 0.0F));

		PartDefinition neck2 = neck3.addOrReplaceChild("neck2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -1.0785F, -1.7031F, 0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r12 = neck2.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(47, 32).addBox(-0.5F, 0.5319F, 1.1279F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -3.2F, -1.9F, -0.9687F, 0.0F, 0.0F));

		PartDefinition neck = neck2.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -2.0807F, -1.6276F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r13 = neck.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(65, 83).addBox(-0.5F, 1.9247F, -1.1709F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F))
				.texOffs(65, 83).addBox(-0.5F, -0.5753F, -1.1709F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -1.7F, -2.0F, 0.8727F, 0.0F, 0.0F));

		PartDefinition neck4 = neck.addOrReplaceChild("neck4", CubeListBuilder.create().texOffs(80, 83).addBox(-0.5F, -2.975F, -1.625F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -2.2714F, -1.9639F, 0.9338F, 0.0F, 0.0F));

		PartDefinition head = neck4.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -2.6459F, -0.845F, -1.3526F, 0.0F, 0.0F));

		PartDefinition leftFace = head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offset(0.6359F, 3.8361F, -8.5986F));

		PartDefinition rightFace = head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offset(-0.6359F, 3.8361F, -8.5986F));

		PartDefinition tusk = head.addOrReplaceChild("tusk", CubeListBuilder.create(), PartPose.offsetAndRotation(2.4442F, 2.4203F, -7.9879F, -2.0277F, -0.2011F, -0.8173F));

		PartDefinition tusk2 = head.addOrReplaceChild("tusk2", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.4442F, 2.4203F, -7.9879F, -2.0277F, 0.2011F, 0.8173F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create(), PartPose.offsetAndRotation(1.4465F, 0.2123F, -0.2396F, -0.0392F, 0.0F, 0.0F));

		PartDefinition tail = hips.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.3737F, 0.7249F, -0.4014F, 0.0F, 0.0F));

		PartDefinition cube_r14 = tail.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(1, 70).addBox(-0.5F, -0.85F, 1.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F))
				.texOffs(0, 69).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, 1.5503F, -0.1353F, 0.0873F, 0.0F, 0.0F));

		PartDefinition tail2 = tail.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(76, 0).addBox(-0.5F, 0.6003F, 0.0147F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -0.0914F, 1.7695F, -0.0873F, 0.0F, 0.0F));

		PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(69, 0).addBox(-0.5F, 0.6003F, -0.1853F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F))
				.texOffs(70, 1).addBox(-0.5F, 0.6003F, 1.5147F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, 0.0038F, 1.9129F, -0.0436F, 0.0F, 0.0F));

		PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create().texOffs(7, 69).addBox(-0.5F, -0.3247F, 0.1147F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.2182F, 0.0F, 0.0F));

		PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create().texOffs(69, 8).addBox(-0.5F, -0.3497F, -0.2853F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F))
				.texOffs(70, 9).addBox(-0.5F, -0.3497F, 1.4147F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.2182F, 0.0F, 0.0F));

		PartDefinition tail6 = tail5.addOrReplaceChild("tail6", CubeListBuilder.create().texOffs(14, 69).addBox(-0.5F, -0.2997F, -0.0853F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.3054F, 0.0F, 0.0F));

		PartDefinition tail7 = tail6.addOrReplaceChild("tail7", CubeListBuilder.create().texOffs(21, 69).addBox(-0.5F, -0.4247F, -0.5853F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F))
				.texOffs(22, 70).addBox(-0.5F, -0.4247F, 1.1147F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.3491F, 0.0F, 0.0F));

		PartDefinition tail8 = tail7.addOrReplaceChild("tail8", CubeListBuilder.create().texOffs(65, 69).addBox(-0.5F, -0.4997F, -0.3853F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4363F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 118, 118);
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