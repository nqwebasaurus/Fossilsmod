package fossils.fossils.client.blockentity.model.celebochoerus;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class CelebochoerusFossilModel extends SkullModelBase {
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

	public CelebochoerusFossilModel(ModelPart root) {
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

		PartDefinition fossil = partdefinition.addOrReplaceChild("fossil", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition hips = fossil.addOrReplaceChild("hips", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -27.0925F, 11.709F, -0.2705F, 0.0F, 0.0F));

		PartDefinition cube_r1 = hips.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(100, 111).addBox(0.0F, -1.7F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3138F, -5.1382F, 0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r2 = hips.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(28, 84).addBox(0.0F, 0.0F, -2.0F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.5535F, -2.0538F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r3 = hips.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(56, 42).addBox(0.0F, -0.4F, -2.5F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.52F, 0.2575F, -0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r4 = hips.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(11, 25).addBox(-0.5F, 1.1F, -2.9F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, 3.9732F, 0.8866F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r5 = hips.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(41, 22).addBox(-0.5F, 0.0F, -3.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.76F, -2.2909F, 0.2793F, 0.0F, 0.0F));

		PartDefinition cube_r6 = hips.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(38, 38).addBox(-0.5F, -0.2F, 2.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, -0.7F, -4.3F, -0.0698F, 0.0F, 0.0F));

		PartDefinition bone2 = hips.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.6993F, 2.8575F, -1.99F, 0.0146F, 0.1037F, 0.1404F));

		PartDefinition cube_r7 = bone2.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(34, 54).addBox(-0.6439F, -1.6837F, -1.915F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.4416F, -2.4084F, -1.7356F, 0.5064F, -1.0405F, -0.0865F));

		PartDefinition cube_r8 = bone2.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(107, 85).addBox(-0.6439F, 1.2237F, -2.2372F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.4416F, -2.4084F, -1.7356F, -0.7154F, -1.0405F, -0.0865F));

		PartDefinition cube_r9 = bone2.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(10, 95).addBox(-0.6439F, 1.1517F, 0.1281F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.4416F, -2.4084F, -1.7356F, -1.5444F, -1.0405F, -0.0865F));

		PartDefinition cube_r10 = bone2.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(75, 51).addBox(-0.6439F, 0.1475F, -3.3393F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.4416F, -2.4084F, -1.7356F, 0.3318F, -1.0405F, -0.0865F));

		PartDefinition cube_r11 = bone2.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(61, 50).addBox(-0.6439F, 0.1F, -2.3361F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.012F)), PartPose.offsetAndRotation(0.4416F, -2.4084F, -1.7356F, -0.1481F, -1.0405F, -0.0865F));

		PartDefinition cube_r12 = bone2.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(29, 33).addBox(-0.6439F, 0.1463F, -1.1635F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(0.6416F, -2.4084F, -1.7356F, -0.3654F, -0.8477F, -0.0889F));

		PartDefinition cube_r13 = bone2.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(83, 0).addBox(-1.0718F, -2.3759F, 0.762F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.2416F, -3.9084F, -0.8356F, -1.4412F, -0.6101F, 0.0142F));

		PartDefinition cube_r14 = bone2.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(87, 30).addBox(-1.0718F, -2.9768F, -0.0413F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2416F, -3.9084F, -0.8356F, -1.7379F, -0.6101F, 0.0142F));

		PartDefinition cube_r15 = bone2.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(25, 55).addBox(0.0178F, -1.9972F, -0.0094F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6416F, -3.9084F, -2.7356F, -1.5561F, -0.767F, 0.0133F));

		PartDefinition cube_r16 = bone2.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(64, 57).addBox(-1.0302F, -0.7167F, 0.0574F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.6416F, -2.4084F, -1.7356F, -1.172F, -0.5701F, -0.2897F));

		PartDefinition cube_r17 = bone2.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(24, 65).addBox(-1.1426F, -1.3184F, 0.0574F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.6416F, -2.4084F, -1.7356F, -1.2067F, -0.408F, -0.2162F));

		PartDefinition cube_r18 = bone2.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(0, 40).addBox(-1.2102F, -0.3989F, -1.8533F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.0653F, 0.9273F, 0.3453F, -0.2377F, 0.6603F, 1.2923F));

		PartDefinition cube_r19 = bone2.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(9, 39).addBox(-0.6519F, -0.2728F, -2.2833F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.0653F, 0.9273F, 0.3453F, -0.644F, 0.4449F, 0.9254F));

		PartDefinition cube_r20 = bone2.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(30, 103).addBox(-0.5F, -1.176F, 4.652F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.319F, 1.2778F, 0.2743F, -0.1811F, -0.2409F, 0.2841F));

		PartDefinition cube_r21 = bone2.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(84, 42).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6649F, 2.68F, 3.9328F, 1.6951F, -0.2409F, 0.2841F));

		PartDefinition cube_r22 = bone2.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(40, 103).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-1.5077F, 2.0077F, 4.0858F, 0.5606F, -0.2409F, 0.2841F));

		PartDefinition cube_r23 = bone2.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(71, 23).addBox(-0.5F, -0.0747F, 3.7911F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.319F, 1.2778F, 0.2743F, -0.0939F, -0.2409F, 0.2841F));

		PartDefinition cube_r24 = bone2.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(68, 100).addBox(-0.5F, -5.387F, 2.892F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.008F))
				.texOffs(63, 100).addBox(-0.5F, -5.687F, 2.892F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.319F, 1.2778F, 0.2743F, -1.0974F, -0.2409F, 0.2841F));

		PartDefinition cube_r25 = bone2.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(25, 103).addBox(-0.5F, -6.0947F, 1.4537F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.319F, 1.2778F, 0.2743F, -1.2719F, -0.2409F, 0.2841F));

		PartDefinition cube_r26 = bone2.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(20, 103).addBox(-0.5F, 3.448F, 1.3741F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.319F, 1.2778F, 0.2743F, 1.1279F, -0.2409F, 0.2841F));

		PartDefinition cube_r27 = bone2.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(103, 3).addBox(-0.5F, -0.8739F, 3.094F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F))
				.texOffs(3, 103).addBox(-0.5F, -0.8739F, 2.794F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.319F, 1.2778F, 0.2743F, -0.0502F, -0.2409F, 0.2841F));

		PartDefinition cube_r28 = bone2.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(34, 70).addBox(-0.5F, -1.361F, 1.7735F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.319F, 1.2778F, 0.2743F, -0.2248F, -0.2409F, 0.2841F));

		PartDefinition cube_r29 = bone2.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(10, 57).addBox(-0.5F, -1.425F, -0.775F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.6244F, 2.3873F, 0.2016F, -0.7047F, -0.2409F, 0.2841F));

		PartDefinition cube_r30 = bone2.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(35, 103).addBox(-0.5F, -0.2489F, -0.5673F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.319F, 1.2778F, 0.2743F, -0.0066F, -0.2409F, 0.2841F));

		PartDefinition cube_r31 = bone2.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(70, 43).addBox(-0.5F, 0.0511F, -0.0673F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.319F, 1.2778F, 0.2743F, 0.4734F, -0.2409F, 0.2841F));

		PartDefinition cube_r32 = bone2.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(68, 39).addBox(-0.5F, -0.8641F, 0.1958F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.319F, 1.2778F, 0.2743F, 0.037F, -0.2409F, 0.2841F));

		PartDefinition bone4 = hips.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.6993F, 2.8575F, -1.99F, 0.0146F, -0.1037F, -0.1404F));

		PartDefinition cube_r33 = bone4.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(34, 54).mirror().addBox(-0.3561F, -1.6837F, -1.915F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.4416F, -2.4084F, -1.7356F, 0.5064F, 1.0405F, 0.0865F));

		PartDefinition cube_r34 = bone4.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(107, 85).mirror().addBox(-0.3561F, 1.2237F, -2.2372F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.4416F, -2.4084F, -1.7356F, -0.7154F, 1.0405F, 0.0865F));

		PartDefinition cube_r35 = bone4.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(10, 95).mirror().addBox(-0.3561F, 1.1517F, 0.1281F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.4416F, -2.4084F, -1.7356F, -1.5444F, 1.0405F, 0.0865F));

		PartDefinition cube_r36 = bone4.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(75, 51).mirror().addBox(-0.3561F, 0.1475F, -3.3393F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.4416F, -2.4084F, -1.7356F, 0.3318F, 1.0405F, 0.0865F));

		PartDefinition cube_r37 = bone4.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(61, 50).mirror().addBox(-0.3561F, 0.1F, -2.3361F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.012F)).mirror(false), PartPose.offsetAndRotation(-0.4416F, -2.4084F, -1.7356F, -0.1481F, 1.0405F, 0.0865F));

		PartDefinition cube_r38 = bone4.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(29, 33).mirror().addBox(-0.3561F, 0.1463F, -1.1635F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(-0.6416F, -2.4084F, -1.7356F, -0.3654F, 0.8477F, 0.0889F));

		PartDefinition cube_r39 = bone4.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(83, 0).mirror().addBox(0.0718F, -2.3759F, 0.762F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.2416F, -3.9084F, -0.8356F, -1.4412F, 0.6101F, -0.0142F));

		PartDefinition cube_r40 = bone4.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(87, 30).mirror().addBox(0.0718F, -2.9768F, -0.0413F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2416F, -3.9084F, -0.8356F, -1.7379F, 0.6101F, -0.0142F));

		PartDefinition cube_r41 = bone4.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(25, 55).mirror().addBox(-1.0178F, -1.9972F, -0.0094F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6416F, -3.9084F, -2.7356F, -1.5561F, 0.767F, -0.0133F));

		PartDefinition cube_r42 = bone4.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(64, 57).mirror().addBox(0.0302F, -0.7167F, 0.0574F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.6416F, -2.4084F, -1.7356F, -1.172F, 0.5701F, 0.2897F));

		PartDefinition cube_r43 = bone4.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(24, 65).mirror().addBox(0.1426F, -1.3184F, 0.0574F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.6416F, -2.4084F, -1.7356F, -1.2067F, 0.408F, 0.2162F));

		PartDefinition cube_r44 = bone4.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(0, 40).mirror().addBox(0.2102F, -0.3989F, -1.8533F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(0.0653F, 0.9273F, 0.3453F, -0.2377F, -0.6603F, -1.2923F));

		PartDefinition cube_r45 = bone4.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(9, 39).mirror().addBox(-0.3481F, -0.2728F, -2.2833F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(0.0653F, 0.9273F, 0.3453F, -0.644F, -0.4449F, -0.9254F));

		PartDefinition cube_r46 = bone4.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(30, 103).mirror().addBox(-0.5F, -1.176F, 4.652F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(0.319F, 1.2778F, 0.2743F, -0.1811F, 0.2409F, -0.2841F));

		PartDefinition cube_r47 = bone4.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(84, 42).mirror().addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.6649F, 2.68F, 3.9328F, 1.6951F, 0.2409F, -0.2841F));

		PartDefinition cube_r48 = bone4.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(40, 103).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(1.5077F, 2.0077F, 4.0858F, 0.5606F, 0.2409F, -0.2841F));

		PartDefinition cube_r49 = bone4.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(71, 23).mirror().addBox(-0.5F, -0.0747F, 3.7911F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.319F, 1.2778F, 0.2743F, -0.0939F, 0.2409F, -0.2841F));

		PartDefinition cube_r50 = bone4.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(68, 100).mirror().addBox(-0.5F, -5.387F, 2.892F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.008F)).mirror(false)
				.texOffs(63, 100).mirror().addBox(-0.5F, -5.687F, 2.892F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(0.319F, 1.2778F, 0.2743F, -1.0974F, 0.2409F, -0.2841F));

		PartDefinition cube_r51 = bone4.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(25, 103).mirror().addBox(-0.5F, -6.0947F, 1.4537F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.319F, 1.2778F, 0.2743F, -1.2719F, 0.2409F, -0.2841F));

		PartDefinition cube_r52 = bone4.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(20, 103).mirror().addBox(-0.5F, 3.448F, 1.3741F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.319F, 1.2778F, 0.2743F, 1.1279F, 0.2409F, -0.2841F));

		PartDefinition cube_r53 = bone4.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(103, 3).mirror().addBox(-0.5F, -0.8739F, 3.094F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false)
				.texOffs(3, 103).mirror().addBox(-0.5F, -0.8739F, 2.794F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.319F, 1.2778F, 0.2743F, -0.0502F, 0.2409F, -0.2841F));

		PartDefinition cube_r54 = bone4.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(34, 70).mirror().addBox(-0.5F, -1.361F, 1.7735F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.008F)).mirror(false), PartPose.offsetAndRotation(0.319F, 1.2778F, 0.2743F, -0.2248F, 0.2409F, -0.2841F));

		PartDefinition cube_r55 = bone4.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(10, 57).mirror().addBox(-0.5F, -1.425F, -0.775F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.008F)).mirror(false), PartPose.offsetAndRotation(0.6244F, 2.3873F, 0.2016F, -0.7047F, 0.2409F, -0.2841F));

		PartDefinition cube_r56 = bone4.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(35, 103).mirror().addBox(-0.5F, -0.2489F, -0.5673F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.319F, 1.2778F, 0.2743F, -0.0066F, 0.2409F, -0.2841F));

		PartDefinition cube_r57 = bone4.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(70, 43).mirror().addBox(-0.5F, 0.0511F, -0.0673F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(0.319F, 1.2778F, 0.2743F, 0.4734F, 0.2409F, -0.2841F));

		PartDefinition cube_r58 = bone4.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(68, 39).mirror().addBox(-0.5F, -0.8641F, 0.1958F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.319F, 1.2778F, 0.2743F, 0.037F, 0.2409F, -0.2841F));

		PartDefinition leftLeg6 = hips.addOrReplaceChild("leftLeg6", CubeListBuilder.create(), PartPose.offsetAndRotation(3.1F, 4.7325F, 1.6217F, -0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r59 = leftLeg6.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(57, 10).addBox(-1.5F, -2.8884F, -1.384F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(41, 56).addBox(-1.5F, -2.8884F, -0.784F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 2.2272F, -0.1974F, -0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r60 = leftLeg6.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(71, 57).addBox(-1.5F, -0.9547F, -0.6924F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F))
				.texOffs(46, 68).addBox(-1.5F, -0.9547F, -1.2924F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.0F, 0.4255F, -0.7647F, 0.733F, 0.0F, 0.0F));

		PartDefinition cube_r61 = leftLeg6.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(87, 11).addBox(-0.5F, -2.1659F, -0.1848F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 6.4346F, -1.0979F, 0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r62 = leftLeg6.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(91, 71).addBox(-0.5F, -1.864F, -1.172F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 6.4346F, -1.0979F, -0.4014F, 0.0F, 0.0F));

		PartDefinition cube_r63 = leftLeg6.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(41, 70).addBox(-1.0F, -2.0026F, -0.4854F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.014F)), PartPose.offsetAndRotation(0.5F, 3.132F, -1.1969F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r64 = leftLeg6.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(91, 67).addBox(-1.0F, -0.0026F, -0.0104F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.5F, 3.132F, -1.1969F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r65 = leftLeg6.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(20, 83).addBox(-1.0F, -0.6026F, -1.4104F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.5F, 0.9959F, 0.58F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r66 = leftLeg6.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(41, 76).addBox(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 8.3397F, -1.8032F, -0.9425F, 0.0F, 0.0F));

		PartDefinition cube_r67 = leftLeg6.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(82, 39).addBox(-1.0F, -0.4417F, -1.0902F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.005F))
				.texOffs(82, 5).addBox(-1.0F, -0.2417F, -1.0902F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.0F, 6.4346F, -1.0979F, 0.096F, 0.0F, 0.0F));

		PartDefinition cube_r68 = leftLeg6.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(72, 75).addBox(-1.0F, -0.6839F, -0.1774F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 6.4346F, -1.0979F, -0.733F, 0.0F, 0.0F));

		PartDefinition cube_r69 = leftLeg6.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(52, 52).addBox(-1.0F, 0.4945F, -1.4412F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, 6.4346F, -1.0979F, 1.0123F, 0.0F, 0.0F));

		PartDefinition cube_r70 = leftLeg6.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(50, 23).addBox(-1.0F, -1.0372F, -0.5793F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.4346F, -1.0979F, -0.8029F, 0.0F, 0.0F));

		PartDefinition leftLeg7 = leftLeg6.addOrReplaceChild("leftLeg7", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, 8.448F, -0.0901F, 1.7017F, 0.0F, 0.0F));

		PartDefinition cube_r71 = leftLeg7.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(61, 4).addBox(-0.5F, -0.3F, -0.3F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 0.204F, -0.4567F, 1.021F, 0.0F, 0.0F));

		PartDefinition cube_r72 = leftLeg7.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(56, 32).addBox(-0.5F, -0.6734F, -0.1417F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, 0.2226F, -0.5904F, -0.6807F, 0.0F, 0.0F));

		PartDefinition cube_r73 = leftLeg7.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(58, 96).addBox(-0.5F, -2.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 2.6664F, -0.1163F, -0.8029F, 0.0F, 0.0F));

		PartDefinition cube_r74 = leftLeg7.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(55, 109).addBox(-0.5F, -0.9F, -1.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F))
				.texOffs(43, 109).addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(1.0F, 7.5583F, -1.4293F, 0.7243F, 0.0F, 0.0F));

		PartDefinition cube_r75 = leftLeg7.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(60, 109).addBox(-0.5F, -1.6F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F))
				.texOffs(109, 39).addBox(-0.5F, -0.8F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F)), PartPose.offsetAndRotation(1.0F, 7.2273F, -1.9396F, -0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r76 = leftLeg7.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(63, 29).addBox(-0.5F, -0.1F, -0.9F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(1.0F, 4.1959F, 0.5465F, -0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r77 = leftLeg7.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(0, 88).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(1.0F, 2.7623F, 0.8007F, -0.4538F, 0.0F, 0.0F));

		PartDefinition cube_r78 = leftLeg7.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(20, 77).addBox(-0.5F, -4.0F, -1.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.014F)), PartPose.offsetAndRotation(0.0F, 4.8475F, -0.8461F, -0.3229F, 0.0F, 0.0F));

		PartDefinition cube_r79 = leftLeg7.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(5, 77).addBox(-0.5F, 3.9977F, 1.3395F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, 0.2226F, -0.5904F, -0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r80 = leftLeg7.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(52, 84).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.4336F, -1.6305F, -0.2705F, 0.0F, 0.0F));

		PartDefinition cube_r81 = leftLeg7.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(91, 75).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 1.04F, -1.4963F, -0.096F, 0.0F, 0.0F));

		PartDefinition leftArm5 = leftLeg7.addOrReplaceChild("leftArm5", CubeListBuilder.create().texOffs(55, 61).addBox(-0.5F, 1.7955F, -0.4286F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.4616F, 8.2243F, -2.8216F, -0.9861F, 0.0F, 0.0F));

		PartDefinition cube_r82 = leftArm5.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(108, 88).addBox(5.6796F, 1.3667F, -1.3936F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F))
				.texOffs(88, 108).addBox(5.6796F, 1.9667F, -1.3936F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-5.8147F, 4.801F, 0.6481F, 0.6545F, 0.0F, -0.3054F));

		PartDefinition cube_r83 = leftArm5.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(66, 15).addBox(-0.5F, -0.8F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.8476F, 5.3807F, 1.8615F, 1.7439F, 0.0227F, -0.4344F));

		PartDefinition cube_r84 = leftArm5.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(108, 55).addBox(5.6796F, 2.985F, -1.3822F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-6.4138F, 2.9007F, 0.649F, 0.3054F, 0.0F, -0.3054F));

		PartDefinition cube_r85 = leftArm5.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(48, 76).addBox(6.0558F, -0.1521F, -1.3872F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-6.2157F, 0.8861F, 0.831F, 0.0799F, -0.0892F, -0.0308F));

		PartDefinition cube_r86 = leftArm5.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(36, 74).addBox(-0.4851F, -0.3078F, -0.7854F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.3076F, 0.8861F, 0.831F, 0.0799F, 0.0892F, 0.0308F));

		PartDefinition cube_r87 = leftArm5.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(107, 46).addBox(-0.3851F, 1.0922F, -0.7854F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.1094F, 2.9007F, 0.649F, 0.3054F, 0.0F, 0.3054F));

		PartDefinition cube_r88 = leftArm5.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(66, 19).addBox(-0.5F, -0.8F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.7709F, 5.3807F, 1.8615F, 1.7439F, -0.0227F, 0.4344F));

		PartDefinition cube_r89 = leftArm5.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(101, 76).addBox(-0.3851F, 0.3921F, -0.1854F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(45, 103).addBox(-0.3851F, -0.2078F, -0.1854F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.7086F, 4.801F, 0.6481F, 0.6545F, 0.0F, 0.3054F));

		PartDefinition cube_r90 = leftArm5.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(60, 61).addBox(-0.5F, -4.6965F, -0.4052F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.0F, 1.892F, 0.2766F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r91 = leftArm5.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(93, 95).addBox(-0.5F, -2.0965F, -0.7052F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 1.892F, 0.2766F, 0.3054F, 0.0F, 0.0F));

		PartDefinition leftArm6 = leftArm5.addOrReplaceChild("leftArm6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 6.4073F, 0.1398F, -0.5411F, 0.0F, 0.0F));

		PartDefinition cube_r92 = leftArm6.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(58, 92).addBox(6.174F, 0.1848F, 0.5377F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(92, 54).addBox(6.174F, -1.5152F, 0.5377F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-7.026F, -0.1946F, -0.5419F, -0.1133F, 0.1003F, 0.1582F));

		PartDefinition cube_r93 = leftArm6.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(92, 47).addBox(-0.7874F, -0.4252F, 0.0148F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(43, 92).addBox(-0.7874F, 1.2748F, 0.0148F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.5028F, -0.1946F, -0.5419F, -0.1133F, -0.1003F, -0.1582F));

		PartDefinition leftArmHoof = leftArm6.addOrReplaceChild("leftArmHoof", CubeListBuilder.create(), PartPose.offset(0.4793F, 2.3267F, 0.2234F));

		PartDefinition cube_r94 = leftArmHoof.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(108, 106).addBox(5.5467F, 1.5564F, -3.9832F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-7.5054F, -2.5213F, -0.7653F, 0.9077F, -0.0296F, -0.0492F));

		PartDefinition cube_r95 = leftArmHoof.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(8, 108).addBox(6.0898F, 1.5564F, -1.976F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(-7.5054F, -2.5213F, -0.7653F, 0.9142F, 0.1045F, 0.1231F));

		PartDefinition cube_r96 = leftArmHoof.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(77, 43).addBox(6.169F, 1.5793F, -2.943F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(-7.5054F, -2.5213F, -0.7653F, 0.911F, 0.0778F, 0.0885F));

		PartDefinition cube_r97 = leftArmHoof.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(79, 73).addBox(-0.714F, 1.5338F, -3.7049F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(0.0234F, -2.5213F, -0.7653F, 0.911F, -0.0778F, -0.0885F));

		PartDefinition cube_r98 = leftArmHoof.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(13, 107).addBox(-0.6742F, 1.5109F, -3.0188F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(0.0234F, -2.5213F, -0.7653F, 0.9142F, -0.1045F, -0.1231F));

		PartDefinition cube_r99 = leftArmHoof.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(108, 103).addBox(-0.0574F, 1.5109F, -3.6127F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0234F, -2.5213F, -0.7653F, 0.9077F, 0.0296F, 0.0492F));

		PartDefinition rightLeg6 = hips.addOrReplaceChild("rightLeg6", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.1F, 4.7325F, 1.6217F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r100 = rightLeg6.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(24, 60).addBox(-0.5F, -2.8884F, -1.384F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(17, 60).addBox(-0.5F, -2.8884F, -0.784F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 2.2272F, -0.1974F, -0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r101 = rightLeg6.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(75, 35).addBox(-0.5F, -0.9547F, -0.6924F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F))
				.texOffs(75, 4).addBox(-0.5F, -0.9547F, -1.2924F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.0F, 0.4255F, -0.7647F, 0.733F, 0.0F, 0.0F));

		PartDefinition cube_r102 = rightLeg6.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(87, 25).addBox(-0.5F, -2.1659F, -0.1848F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 6.4346F, -1.0979F, 0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r103 = rightLeg6.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(48, 93).addBox(-0.5F, -1.864F, -1.172F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 6.4346F, -1.0979F, -0.4014F, 0.0F, 0.0F));

		PartDefinition cube_r104 = rightLeg6.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(31, 74).addBox(0.0F, -2.0026F, -0.4854F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.014F)), PartPose.offsetAndRotation(-0.5F, 3.132F, -1.1969F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r105 = rightLeg6.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(38, 93).addBox(0.0F, -0.0026F, -0.0104F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.5F, 3.132F, -1.1969F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r106 = rightLeg6.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(85, 83).addBox(0.0F, -0.6026F, -1.4104F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.5F, 0.9959F, 0.58F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r107 = rightLeg6.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(58, 76).addBox(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 8.3397F, -1.8032F, -0.9425F, 0.0F, 0.0F));

		PartDefinition cube_r108 = rightLeg6.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(85, 55).addBox(-1.0F, -0.4417F, -1.0902F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.005F))
				.texOffs(84, 80).addBox(-1.0F, -0.2417F, -1.0902F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.0F, 6.4346F, -1.0979F, 0.096F, 0.0F, 0.0F));

		PartDefinition cube_r109 = rightLeg6.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(76, 8).addBox(-1.0F, -0.6839F, -0.1774F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 6.4346F, -1.0979F, -0.733F, 0.0F, 0.0F));

		PartDefinition cube_r110 = rightLeg6.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(53, 0).addBox(-1.0F, 0.4945F, -1.4412F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, 6.4346F, -1.0979F, 1.0123F, 0.0F, 0.0F));

		PartDefinition cube_r111 = rightLeg6.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(43, 52).addBox(-1.0F, -1.0372F, -0.5793F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.4346F, -1.0979F, -0.8029F, 0.0F, 0.0F));

		PartDefinition rightLeg7 = rightLeg6.addOrReplaceChild("rightLeg7", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, 8.448F, -0.0901F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r112 = rightLeg7.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(39, 61).addBox(-1.5F, -0.3F, -0.3F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 0.204F, -0.4567F, 1.021F, 0.0F, 0.0F));

		PartDefinition cube_r113 = rightLeg7.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(56, 37).addBox(-0.5F, -0.6734F, -0.1417F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, 0.2226F, -0.5904F, -0.6807F, 0.0F, 0.0F));

		PartDefinition cube_r114 = rightLeg7.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(63, 96).addBox(-0.5F, -2.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 2.6664F, -0.1163F, -0.8029F, 0.0F, 0.0F));

		PartDefinition cube_r115 = rightLeg7.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(103, 109).addBox(-0.5F, -0.9F, -1.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F))
				.texOffs(75, 109).addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-1.0F, 7.5583F, -1.4293F, 0.7243F, 0.0F, 0.0F));

		PartDefinition cube_r116 = rightLeg7.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(70, 109).addBox(-0.5F, -1.6F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F))
				.texOffs(65, 109).addBox(-0.5F, -0.8F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F)), PartPose.offsetAndRotation(-1.0F, 7.2273F, -1.9396F, -0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r117 = rightLeg7.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(63, 36).addBox(-0.5F, -0.1F, -0.9F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(-1.0F, 4.1959F, 0.5465F, -0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r118 = rightLeg7.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(88, 0).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-1.0F, 2.7623F, 0.8007F, -0.4538F, 0.0F, 0.0F));

		PartDefinition cube_r119 = rightLeg7.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(65, 77).addBox(-0.5F, -4.0F, -1.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.014F)), PartPose.offsetAndRotation(0.0F, 4.8475F, -0.8461F, -0.3229F, 0.0F, 0.0F));

		PartDefinition cube_r120 = rightLeg7.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(25, 77).addBox(-0.5F, 3.9977F, 1.3395F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, 0.2226F, -0.5904F, -0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r121 = rightLeg7.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(10, 86).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.4336F, -1.6305F, -0.2705F, 0.0F, 0.0F));

		PartDefinition cube_r122 = rightLeg7.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(93, 91).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 1.04F, -1.4963F, -0.096F, 0.0F, 0.0F));

		PartDefinition rightArm5 = rightLeg7.addOrReplaceChild("rightArm5", CubeListBuilder.create().texOffs(7, 62).addBox(-0.5F, 1.7955F, -0.4286F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.4616F, 8.2243F, -2.8216F, -1.117F, 0.0F, 0.0F));

		PartDefinition cube_r123 = rightArm5.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(93, 108).addBox(-6.6796F, 1.3667F, -1.3936F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F))
				.texOffs(108, 91).addBox(-6.6796F, 1.9667F, -1.3936F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(5.8147F, 4.801F, 0.6481F, 0.6545F, 0.0F, 0.3054F));

		PartDefinition cube_r124 = rightArm5.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(68, 35).addBox(-0.5F, -0.8F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.8476F, 5.3807F, 1.8615F, 1.7439F, -0.0227F, 0.4344F));

		PartDefinition cube_r125 = rightArm5.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(83, 108).addBox(-6.6796F, 2.985F, -1.3822F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(6.4138F, 2.9007F, 0.649F, 0.3054F, 0.0F, 0.3054F));

		PartDefinition cube_r126 = rightArm5.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(0, 77).addBox(-7.0558F, -0.1521F, -1.3872F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(6.2157F, 0.8861F, 0.831F, 0.0799F, 0.0892F, 0.0308F));

		PartDefinition cube_r127 = rightArm5.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(53, 74).addBox(-0.5149F, -0.3078F, -0.7854F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.3076F, 0.8861F, 0.831F, 0.0799F, -0.0892F, -0.0308F));

		PartDefinition cube_r128 = rightArm5.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(107, 82).addBox(-0.6149F, 1.0922F, -0.7854F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.1094F, 2.9007F, 0.649F, 0.3054F, 0.0F, -0.3054F));

		PartDefinition cube_r129 = rightArm5.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(68, 4).addBox(-0.5F, -0.8F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.7709F, 5.3807F, 1.8615F, 1.7439F, 0.0227F, -0.4344F));

		PartDefinition cube_r130 = rightArm5.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(102, 25).addBox(-0.6149F, 0.3921F, -0.1854F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(107, 12).addBox(-0.6149F, -0.2078F, -0.1854F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.7086F, 4.801F, 0.6481F, 0.6545F, 0.0F, -0.3054F));

		PartDefinition cube_r131 = rightArm5.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(12, 62).addBox(-0.5F, -4.6965F, -0.4052F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.0F, 1.892F, 0.2766F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r132 = rightArm5.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(5, 96).addBox(-0.5F, -2.0965F, -0.7052F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 1.892F, 0.2766F, 0.3054F, 0.0F, 0.0F));

		PartDefinition rightArm6 = rightArm5.addOrReplaceChild("rightArm6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 6.4073F, 0.1398F, -0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r133 = rightArm6.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(53, 94).addBox(-7.174F, 0.1848F, 0.5377F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(94, 40).addBox(-7.174F, -1.5152F, 0.5377F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(7.026F, -0.1946F, -0.5419F, -0.1133F, -0.1003F, -0.1582F));

		PartDefinition cube_r134 = rightArm6.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(94, 36).addBox(-0.2126F, -0.4252F, 0.0148F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(15, 94).addBox(-0.2126F, 1.2748F, 0.0148F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.5028F, -0.1946F, -0.5419F, -0.1133F, 0.1003F, 0.1582F));

		PartDefinition rightArmHoof = rightArm6.addOrReplaceChild("rightArmHoof", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4793F, 2.3267F, 0.2234F, -0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r135 = rightArmHoof.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(109, 15).addBox(-6.5467F, 1.5564F, -3.9832F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(7.5054F, -2.5213F, -0.7653F, 0.9077F, 0.0296F, 0.0492F));

		PartDefinition cube_r136 = rightArmHoof.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(108, 49).addBox(-7.0898F, 1.5564F, -1.976F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(7.5054F, -2.5213F, -0.7653F, 0.9142F, -0.1045F, -0.1231F));

		PartDefinition cube_r137 = rightArmHoof.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(78, 55).addBox(-7.169F, 1.5793F, -2.943F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(7.5054F, -2.5213F, -0.7653F, 0.911F, -0.0778F, -0.0885F));

		PartDefinition cube_r138 = rightArmHoof.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(80, 16).addBox(-0.286F, 1.5338F, -3.7049F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(-0.0234F, -2.5213F, -0.7653F, 0.911F, 0.0778F, 0.0885F));

		PartDefinition cube_r139 = rightArmHoof.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(107, 24).addBox(-0.3258F, 1.5109F, -3.0188F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(-0.0234F, -2.5213F, -0.7653F, 0.9142F, 0.1045F, 0.1231F));

		PartDefinition cube_r140 = rightArmHoof.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(0, 109).addBox(-0.9426F, 1.5109F, -3.6127F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0234F, -2.5213F, -0.7653F, 0.9077F, -0.0296F, -0.0492F));

		PartDefinition body2 = hips.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.0437F, -4.9417F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r141 = body2.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(0, 56).addBox(0.0F, -1.4577F, -1.018F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.1061F, -0.9F, -0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r142 = body2.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(6, 45).mirror().addBox(-0.3078F, -0.3036F, -0.6209F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5753F, -1.102F, -3.4553F, -2.8972F, 0.0F, -1.885F));

		PartDefinition cube_r143 = body2.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(43, 48).mirror().addBox(0.2F, -0.2F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4675F, -0.4926F, -1.308F, -2.8807F, 0.0491F, -1.8803F));

		PartDefinition cube_r144 = body2.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(43, 48).addBox(-0.2F, -0.2F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4675F, -0.4926F, -1.308F, -2.8807F, -0.0491F, 1.8803F));

		PartDefinition cube_r145 = body2.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(6, 45).addBox(0.3078F, -0.3036F, -0.6209F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5753F, -1.102F, -3.4553F, -2.8972F, 0.0F, 1.885F));

		PartDefinition cube_r146 = body2.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(37, 10).addBox(-0.5753F, -1.7495F, -0.4826F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5753F, -1.102F, -3.4553F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r147 = body2.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(0, 28).addBox(-0.5F, 0.1F, 1.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.012F)), PartPose.offsetAndRotation(0.0F, -1.3F, -4.9F, -0.0349F, 0.0F, 0.0F));

		PartDefinition body3 = body2.addOrReplaceChild("body3", CubeListBuilder.create().texOffs(58, 4).addBox(0.0F, -3.1015F, -3.9379F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -0.15F, -4.0F));

		PartDefinition cube_r148 = body3.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(10, 111).addBox(0.0F, -1.7577F, -1.018F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.1061F, -0.9F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r149 = body3.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(65, 47).mirror().addBox(0.2F, -0.2F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4675F, -0.4926F, -1.308F, -2.8807F, 0.0491F, -1.8803F));

		PartDefinition cube_r150 = body3.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(73, 20).mirror().addBox(-6.0551F, -2.1982F, -0.4625F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4586F, -0.6169F, -3.6161F, 0.0313F, 0.5539F, -1.5108F));

		PartDefinition cube_r151 = body3.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(94, 64).mirror().addBox(-3.7461F, -0.5225F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4586F, -0.6169F, -3.6161F, 0.3038F, 0.4716F, -0.9662F));

		PartDefinition cube_r152 = body3.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(95, 83).mirror().addBox(-1.8218F, -0.0528F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4586F, -0.6169F, -3.6161F, 0.4155F, 0.3789F, -0.6971F));

		PartDefinition cube_r153 = body3.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(65, 47).addBox(-0.2F, -0.2F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4675F, -0.4926F, -1.308F, -2.8807F, -0.0491F, 1.8803F));

		PartDefinition cube_r154 = body3.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(73, 20).addBox(3.0551F, -2.1982F, -0.4625F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4586F, -0.6169F, -3.6161F, 0.0313F, -0.5539F, 1.5108F));

		PartDefinition cube_r155 = body3.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(94, 64).addBox(1.7461F, -0.5225F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4586F, -0.6169F, -3.6161F, 0.3038F, -0.4716F, 0.9662F));

		PartDefinition cube_r156 = body3.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(95, 83).addBox(-0.1782F, -0.0528F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4586F, -0.6169F, -3.6161F, 0.4155F, -0.3789F, 0.6971F));

		PartDefinition cube_r157 = body3.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(26, 8).addBox(-0.5F, 0.1F, 1.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.012F)), PartPose.offsetAndRotation(0.0F, -1.3F, -4.9F, -0.0349F, 0.0F, 0.0F));

		PartDefinition body = body3.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.6876F, -4.0112F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r158 = body.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(22, 25).mirror().addBox(-9.0551F, -2.1982F, -0.4625F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4586F, 0.6707F, -3.4048F, 0.035F, 0.4714F, -1.4326F));

		PartDefinition cube_r159 = body.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(91, 58).mirror().addBox(-3.7461F, -0.5225F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4586F, 0.6707F, -3.4048F, 0.2605F, 0.3989F, -0.9081F));

		PartDefinition cube_r160 = body.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(91, 60).mirror().addBox(-1.8218F, -0.0528F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4586F, 0.6707F, -3.4048F, 0.3547F, 0.3191F, -0.6416F));

		PartDefinition cube_r161 = body.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(37, 8).mirror().addBox(-8.0551F, -2.1982F, -0.4625F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4586F, 0.3707F, -1.4048F, 0.0313F, 0.5539F, -1.4584F));

		PartDefinition cube_r162 = body.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(95, 7).mirror().addBox(-3.7461F, -0.5225F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4586F, 0.3707F, -1.4048F, 0.3038F, 0.4716F, -0.9138F));

		PartDefinition cube_r163 = body.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(95, 9).mirror().addBox(-1.8218F, -0.0528F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4586F, 0.3707F, -1.4048F, 0.4155F, 0.3789F, -0.6447F));

		PartDefinition cube_r164 = body.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(95, 9).addBox(-0.1782F, -0.0528F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4586F, 0.3707F, -1.4048F, 0.4155F, -0.3789F, 0.6447F));

		PartDefinition cube_r165 = body.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(95, 7).addBox(1.7461F, -0.5225F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4586F, 0.3707F, -1.4048F, 0.3038F, -0.4716F, 0.9138F));

		PartDefinition cube_r166 = body.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(37, 8).addBox(3.0551F, -2.1982F, -0.4625F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4586F, 0.3707F, -1.4048F, 0.0313F, -0.5539F, 1.4584F));

		PartDefinition cube_r167 = body.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(91, 60).addBox(-0.1782F, -0.0528F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4586F, 0.6707F, -3.4048F, 0.3547F, -0.3191F, 0.6416F));

		PartDefinition cube_r168 = body.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(91, 58).addBox(1.7461F, -0.5225F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4586F, 0.6707F, -3.4048F, 0.2605F, -0.3989F, 0.9081F));

		PartDefinition cube_r169 = body.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(22, 25).addBox(3.0551F, -2.1982F, -0.4625F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4586F, 0.6707F, -3.4048F, 0.035F, -0.4714F, 1.4326F));

		PartDefinition cube_r170 = body.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(0, 22).addBox(-0.5F, -0.3F, -4.1F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, -0.2135F, 0.1404F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r171 = body.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(80, 106).addBox(0.0F, -2.1939F, -0.146F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1832F, -1.8045F, 0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r172 = body.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(55, 101).addBox(0.0F, -2.6939F, -0.046F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.1865F, -3.8596F, -0.0611F, 0.0F, 0.0F));

		PartDefinition body4 = body.addOrReplaceChild("body4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1865F, -3.9596F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r173 = body4.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(29, 39).addBox(-0.5F, -0.3F, -7.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, -0.4F, 4.1F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r174 = body4.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(90, 20).mirror().addBox(-3.7461F, -0.5225F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4586F, 0.7842F, -1.4452F, 0.1499F, 0.3023F, -0.889F));

		PartDefinition cube_r175 = body4.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(13, 14).mirror().addBox(-10.0551F, -2.1982F, -0.4625F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4586F, 0.7842F, -1.4452F, -0.0117F, 0.3362F, -1.3938F));

		PartDefinition cube_r176 = body4.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(90, 22).mirror().addBox(-1.8218F, -0.0528F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4586F, 0.7842F, -1.4452F, 0.2237F, 0.2534F, -0.6215F));

		PartDefinition cube_r177 = body4.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(90, 22).addBox(-0.1782F, -0.0528F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4586F, 0.7842F, -1.4452F, 0.2237F, -0.2534F, 0.6215F));

		PartDefinition cube_r178 = body4.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(13, 14).addBox(3.0551F, -2.1982F, -0.4625F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4586F, 0.7842F, -1.4452F, -0.0117F, -0.3362F, 1.3938F));

		PartDefinition cube_r179 = body4.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(90, 20).addBox(1.7461F, -0.5225F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4586F, 0.7842F, -1.4452F, 0.1499F, -0.3023F, 0.889F));

		PartDefinition cube_r180 = body4.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(25, 90).addBox(0.0F, -3.5698F, 0.0459F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4F, -2.0F, -0.1833F, 0.0F, 0.0F));

		PartDefinition body5 = body4.addOrReplaceChild("body5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.9326F, -2.7499F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r181 = body5.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(28, 69).addBox(0.0F, -5.4965F, -0.0068F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.7426F, -3.0535F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r182 = body5.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(49, 82).addBox(0.0F, -4.5966F, -0.1068F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.1628F, -1.0751F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r183 = body5.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(92, 11).mirror().addBox(-1.7069F, -0.0305F, -0.0884F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6F, 0.5551F, -0.8564F, 0.2948F, 0.2894F, -0.5673F));

		PartDefinition cube_r184 = body5.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(94, 44).mirror().addBox(-3.6409F, -0.4712F, -0.0884F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6F, 0.5551F, -0.8564F, 0.2097F, 0.3551F, -0.8346F));

		PartDefinition cube_r185 = body5.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(13, 16).mirror().addBox(-9.9854F, -2.1041F, -0.0884F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6F, 0.5551F, -0.8564F, 0.0137F, 0.4099F, -1.3495F));

		PartDefinition cube_r186 = body5.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(13, 18).mirror().addBox(-9.9854F, -2.1041F, -0.0884F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6F, 1.2551F, -2.6564F, 0.0137F, 0.4099F, -1.3321F));

		PartDefinition cube_r187 = body5.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(94, 62).mirror().addBox(-3.6409F, -0.4712F, -0.0884F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6F, 1.2551F, -2.6564F, 0.2097F, 0.3551F, -0.8172F));

		PartDefinition cube_r188 = body5.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(92, 17).mirror().addBox(-1.7069F, -0.0305F, -0.0884F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6F, 1.2551F, -2.6564F, 0.2948F, 0.2894F, -0.5499F));

		PartDefinition cube_r189 = body5.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(92, 17).addBox(-0.2931F, -0.0305F, -0.0884F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 1.2551F, -2.6564F, 0.2948F, -0.2894F, 0.5499F));

		PartDefinition cube_r190 = body5.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(94, 62).addBox(1.6409F, -0.4712F, -0.0884F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 1.2551F, -2.6564F, 0.2097F, -0.3551F, 0.8172F));

		PartDefinition cube_r191 = body5.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(13, 18).addBox(2.9854F, -2.1041F, -0.0884F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 1.2551F, -2.6564F, 0.0137F, -0.4099F, 1.3321F));

		PartDefinition cube_r192 = body5.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(13, 16).addBox(2.9854F, -2.1041F, -0.0884F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 0.5551F, -0.8564F, 0.0137F, -0.4099F, 1.3495F));

		PartDefinition cube_r193 = body5.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(94, 44).addBox(1.6409F, -0.4712F, -0.0884F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 0.5551F, -0.8564F, 0.2097F, -0.3551F, 0.8346F));

		PartDefinition cube_r194 = body5.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(92, 11).addBox(-0.2931F, -0.0305F, -0.0884F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 0.5551F, -0.8564F, 0.2948F, -0.2894F, 0.5673F));

		PartDefinition cube_r195 = body5.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(18, 45).addBox(-0.5F, -0.4F, -3.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.012F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.3665F, 0.0F, 0.0F));

		PartDefinition chest = body5.addOrReplaceChild("chest", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.9551F, -2.9564F, -0.1484F, 0.0F, 0.0F));

		PartDefinition cube_r196 = chest.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(31, 64).addBox(0.0F, -6.6862F, -0.05F, 0.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.9678F, -1.7109F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r197 = chest.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(3, 45).addBox(0.0F, -7.7094F, 0.0268F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.9843F, -3.3994F, 0.2269F, 0.0F, 0.0F));

		PartDefinition cube_r198 = chest.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(25, 2).mirror().addBox(-9.1795F, -2.6157F, -0.785F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 2.0F, -2.5F, -0.0103F, 0.531F, -1.3736F));

		PartDefinition cube_r199 = chest.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(31, 0).mirror().addBox(-0.8F, 0.0F, -0.2F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5109F, 11.2889F, 1.7388F, -0.2008F, 0.0506F, -2.6513F));

		PartDefinition cube_r200 = chest.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(30, 6).mirror().addBox(-0.2F, 0.0F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3793F, 10.903F, 3.0062F, -0.5791F, -0.1558F, -2.7406F));

		PartDefinition cube_r201 = chest.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(21, 4).mirror().addBox(-0.2987F, -0.1589F, -0.5708F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.1569F, 10.6999F, 3.6704F, -0.6822F, -0.3383F, -2.505F));

		PartDefinition cube_r202 = chest.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(13, 6).mirror().addBox(0.0305F, -0.4118F, -0.3781F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.1569F, 10.6999F, 3.6704F, -0.9277F, -0.5281F, -2.4048F));

		PartDefinition cube_r203 = chest.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(89, 5).mirror().addBox(-4.0492F, -0.8354F, -0.785F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 2.0F, -2.5F, 0.2563F, 0.4705F, -0.829F));

		PartDefinition cube_r204 = chest.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(89, 52).mirror().addBox(-2.1956F, -0.2765F, -0.785F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 2.0F, -2.5F, 0.3712F, 0.3891F, -0.555F));

		PartDefinition cube_r205 = chest.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(96, 51).mirror().addBox(-1.8169F, -0.0437F, -0.1189F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 1.3F, -1.35F, 0.3699F, 0.3577F, -0.5246F));

		PartDefinition cube_r206 = chest.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(96, 74).mirror().addBox(-3.7436F, -0.5125F, -0.1189F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 1.3F, -1.35F, 0.2644F, 0.4398F, -0.7946F));

		PartDefinition cube_r207 = chest.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(0, 20).mirror().addBox(-10.0575F, -2.1882F, -0.1189F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 1.3F, -1.35F, 0.015F, 0.5085F, -1.3301F));

		PartDefinition cube_r208 = chest.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(0, 4).mirror().addBox(-0.1067F, -0.3608F, -0.3539F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.1569F, 10.6999F, 3.6704F, -0.799F, -0.7424F, -2.2444F));

		PartDefinition cube_r209 = chest.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(0, 2).mirror().addBox(-0.1219F, -0.3868F, -0.3972F, 11.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.1569F, 10.6999F, 3.6704F, -0.9614F, -0.7644F, -2.0208F));

		PartDefinition cube_r210 = chest.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(75, 47).mirror().addBox(0.0F, -0.5F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-1.5F, 11.1459F, 3.579F, 0.2348F, 0.7279F, 0.1578F));

		PartDefinition cube_r211 = chest.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-0.1219F, -0.3868F, -0.3972F, 14.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.1569F, 10.6999F, 3.6704F, -1.0532F, -0.7816F, -1.8917F));

		PartDefinition cube_r212 = chest.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(0, 20).addBox(3.0575F, -2.1882F, -0.1189F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.3F, -1.35F, 0.015F, -0.5085F, 1.3301F));

		PartDefinition cube_r213 = chest.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(96, 74).addBox(1.7436F, -0.5125F, -0.1189F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.3F, -1.35F, 0.2644F, -0.4398F, 0.7946F));

		PartDefinition cube_r214 = chest.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(96, 51).addBox(-0.1831F, -0.0437F, -0.1189F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.3F, -1.35F, 0.3699F, -0.3577F, 0.5246F));

		PartDefinition cube_r215 = chest.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(89, 52).addBox(0.1956F, -0.2765F, -0.785F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, -2.5F, 0.3712F, -0.3891F, 0.555F));

		PartDefinition cube_r216 = chest.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(89, 5).addBox(2.0492F, -0.8354F, -0.785F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, -2.5F, 0.2563F, -0.4705F, 0.829F));

		PartDefinition cube_r217 = chest.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(0, 0).addBox(-13.8781F, -0.3868F, -0.3972F, 14.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1569F, 10.6999F, 3.6704F, -1.0532F, 0.7816F, 1.8917F));

		PartDefinition cube_r218 = chest.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(0, 2).addBox(-10.8781F, -0.3868F, -0.3972F, 11.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1569F, 10.6999F, 3.6704F, -0.9614F, 0.7644F, 2.0208F));

		PartDefinition cube_r219 = chest.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(0, 4).addBox(-8.8933F, -0.3608F, -0.3539F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1569F, 10.6999F, 3.6704F, -0.799F, 0.7424F, 2.2444F));

		PartDefinition cube_r220 = chest.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(13, 6).addBox(-7.0305F, -0.4118F, -0.3781F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1569F, 10.6999F, 3.6704F, -0.9277F, 0.5281F, 2.4048F));

		PartDefinition cube_r221 = chest.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(21, 4).addBox(-5.7013F, -0.1589F, -0.5708F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1569F, 10.6999F, 3.6704F, -0.6822F, 0.3383F, 2.505F));

		PartDefinition cube_r222 = chest.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(30, 6).addBox(-4.8F, 0.0F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3793F, 10.903F, 3.0062F, -0.5791F, 0.1558F, 2.7406F));

		PartDefinition cube_r223 = chest.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(31, 0).addBox(-4.2F, 0.0F, -0.2F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5109F, 11.2889F, 1.7388F, -0.2008F, -0.0506F, 2.6513F));

		PartDefinition cube_r224 = chest.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(25, 2).addBox(3.1795F, -2.6157F, -0.785F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, -2.5F, -0.0103F, -0.531F, 1.3736F));

		PartDefinition cube_r225 = chest.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(75, 39).addBox(-1.1328F, -0.9549F, 3.0405F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.005F))
				.texOffs(17, 20).addBox(-2.1328F, -0.9549F, 0.0405F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.6328F, 12.1219F, 0.6637F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r226 = chest.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(75, 47).addBox(-1.0F, -0.5F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(1.5F, 11.1459F, 3.579F, 0.2348F, -0.7279F, -0.1578F));

		PartDefinition cube_r227 = chest.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(0, 6).addBox(-0.5F, -0.0938F, -4.9914F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, -0.1F, 0.0F, 0.5847F, 0.0F, 0.0F));

		PartDefinition chest2 = chest.addOrReplaceChild("chest2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 2.6F, -4.0F, 0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r228 = chest2.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(53, 27).mirror().addBox(-0.8F, 0.0F, 0.0F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6228F, 9.1115F, 3.2161F, -0.254F, -0.0718F, -2.5758F));

		PartDefinition cube_r229 = chest2.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(91, 79).mirror().addBox(-2.1956F, -0.2765F, -0.785F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.3F, 0.1F, 0.3323F, 0.3793F, -0.673F));

		PartDefinition cube_r230 = chest2.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(91, 81).mirror().addBox(-4.0492F, -0.8354F, -0.785F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.3F, 0.1F, 0.2206F, 0.4512F, -0.9484F));

		PartDefinition cube_r231 = chest2.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(36, 4).mirror().addBox(-8.1795F, -2.6157F, -0.785F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.3F, 0.1F, -0.0304F, 0.4981F, -1.4869F));

		PartDefinition cube_r232 = chest2.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(95, 85).mirror().addBox(-1.8334F, 0.2017F, -0.7727F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6F, 1.4F, -1.7F, 0.3114F, 0.4121F, -0.7469F));

		PartDefinition cube_r233 = chest2.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(50, 8).mirror().addBox(-7.2355F, -2.0184F, -0.7727F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6F, 1.4F, -1.7F, -0.0727F, 0.5063F, -1.5731F));

		PartDefinition cube_r234 = chest2.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(96, 4).mirror().addBox(-3.8231F, -0.2797F, -0.7727F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6F, 1.4F, -1.7F, 0.1898F, 0.4775F, -1.028F));

		PartDefinition cube_r235 = chest2.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(64, 55).mirror().addBox(-0.3F, 0.0F, 0.0F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5029F, 9.4501F, 1.2038F, -0.234F, -0.0107F, -2.5352F));

		PartDefinition cube_r236 = chest2.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(82, 52).mirror().addBox(-1.9013F, -0.1751F, -0.5051F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-0.4738F, 2.2746F, -3.2803F, 0.2811F, 0.2104F, -0.8768F));

		PartDefinition cube_r237 = chest2.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(56, 47).mirror().addBox(-4.3135F, -1.1121F, -0.5051F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)).mirror(false), PartPose.offsetAndRotation(-0.4738F, 2.2746F, -3.2803F, 0.1235F, 0.3278F, -1.4534F));

		PartDefinition cube_r238 = chest2.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(48, 56).mirror().addBox(-6.2168F, -2.7815F, -0.5051F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-0.4738F, 2.2746F, -3.2803F, -0.0323F, 0.348F, -1.9159F));

		PartDefinition cube_r239 = chest2.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(44, 27).mirror().addBox(0.0F, -0.5F, 0.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 9.3294F, 1.6197F, 0.065F, -0.3484F, -0.0222F));

		PartDefinition cube_r240 = chest2.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(82, 52).addBox(-0.0987F, -0.1751F, -0.5051F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.4738F, 2.2746F, -3.2803F, 0.2811F, -0.2104F, 0.8768F));

		PartDefinition cube_r241 = chest2.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(56, 47).addBox(1.3135F, -1.1121F, -0.5051F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(0.4738F, 2.2746F, -3.2803F, 0.1235F, -0.3278F, 1.4534F));

		PartDefinition cube_r242 = chest2.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(48, 56).addBox(3.2168F, -2.7815F, -0.5051F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.4738F, 2.2746F, -3.2803F, -0.0323F, -0.348F, 1.9159F));

		PartDefinition cube_r243 = chest2.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(68, 47).addBox(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.4453F, -0.2768F, -0.7679F, 0.0F, 0.0F));

		PartDefinition cube_r244 = chest2.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(44, 27).addBox(-1.0F, -0.5F, 0.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.5F, 9.3294F, 1.6197F, 0.065F, 0.3484F, 0.0222F));

		PartDefinition cube_r245 = chest2.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(0, 13).addBox(-1.1328F, -0.1601F, -4.5689F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6328F, 8.8332F, 4.163F, 0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r246 = chest2.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(53, 27).addBox(-3.2F, 0.0F, 0.0F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6228F, 9.1115F, 3.2161F, -0.254F, 0.0718F, 2.5758F));

		PartDefinition cube_r247 = chest2.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(22, 27).addBox(-0.5F, -0.0938F, -6.9914F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, -1.7F, 2.5F, 0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r248 = chest2.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(22, 50).addBox(0.0F, -7.5509F, -0.0133F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.4635F, -2.5402F, 0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r249 = chest2.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(0, 45).addBox(0.0F, -8.4381F, -0.0156F, 0.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3939F, -0.8053F, 0.2705F, 0.0F, 0.0F));

		PartDefinition cube_r250 = chest2.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(64, 55).addBox(-2.7F, 0.0F, 0.0F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5029F, 9.4501F, 1.2038F, -0.234F, 0.0107F, 2.5352F));

		PartDefinition cube_r251 = chest2.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(96, 4).addBox(1.8231F, -0.2797F, -0.7727F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 1.4F, -1.7F, 0.1898F, -0.4775F, 1.028F));

		PartDefinition cube_r252 = chest2.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(50, 8).addBox(3.2355F, -2.0184F, -0.7727F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 1.4F, -1.7F, -0.0727F, -0.5063F, 1.5731F));

		PartDefinition cube_r253 = chest2.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(95, 85).addBox(-0.1666F, 0.2017F, -0.7727F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 1.4F, -1.7F, 0.3114F, -0.4121F, 0.7469F));

		PartDefinition cube_r254 = chest2.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(36, 4).addBox(3.1795F, -2.6157F, -0.785F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3F, 0.1F, -0.0304F, -0.4981F, 1.4869F));

		PartDefinition cube_r255 = chest2.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(91, 81).addBox(2.0492F, -0.8354F, -0.785F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3F, 0.1F, 0.2206F, -0.4512F, 0.9484F));

		PartDefinition cube_r256 = chest2.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(91, 79).addBox(0.1956F, -0.2765F, -0.785F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3F, 0.1F, 0.3323F, -0.3793F, 0.673F));

		PartDefinition leftarm = chest2.addOrReplaceChild("leftarm", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0F, 8.3532F, 0.1383F, -0.5149F, 0.0F, 0.0F));

		PartDefinition cube_r257 = leftarm.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(93, 102).addBox(-0.0018F, -0.0429F, -0.9104F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.5117F, -0.3761F, 0.352F, 1.4398F, 0.0014F, -0.001F));

		PartDefinition cube_r258 = leftarm.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(63, 43).addBox(-0.5F, -1.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F))
				.texOffs(62, 0).addBox(-0.5F, -1.3F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.012F, 1.3308F, -1.0235F, -2.4261F, -0.0015F, -0.0009F));

		PartDefinition cube_r259 = leftarm.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(93, 99).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0184F, 3.5197F, 4.6015F, 1.7627F, -0.0015F, -0.0009F));

		PartDefinition cube_r260 = leftarm.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(88, 99).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.0192F, 4.0046F, 5.4761F, 1.0646F, -0.0015F, -0.0009F));

		PartDefinition cube_r261 = leftarm.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(83, 99).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0197F, 3.0322F, 5.2427F, 0.2355F, -0.0015F, -0.0009F));

		PartDefinition cube_r262 = leftarm.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(99, 40).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.014F)), PartPose.offsetAndRotation(-0.0214F, 2.3439F, 5.9681F, 0.7591F, -0.0015F, -0.0009F));

		PartDefinition cube_r263 = leftarm.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(99, 37).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-0.0206F, 1.859F, 5.0936F, -0.5062F, -0.0015F, -0.0009F));

		PartDefinition cube_r264 = leftarm.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(99, 16).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.014F)), PartPose.offsetAndRotation(-0.0196F, 1.4127F, 4.1987F, -0.4626F, -0.0015F, -0.0009F));

		PartDefinition cube_r265 = leftarm.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(46, 72).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.014F)), PartPose.offsetAndRotation(-0.0185F, 1.0871F, 3.2532F, 2.8884F, -0.0015F, -0.0009F));

		PartDefinition cube_r266 = leftarm.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(99, 34).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-0.0196F, 1.4127F, 4.1987F, -1.9025F, -0.0015F, -0.0009F));

		PartDefinition cube_r267 = leftarm.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(10, 99).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-0.0184F, 1.2133F, 3.2188F, -1.7716F, -0.0015F, -0.0009F));

		PartDefinition cube_r268 = leftarm.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(98, 96).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0169F, 1.187F, 2.2191F, 3.1153F, -0.0015F, -0.0009F));

		PartDefinition cube_r269 = leftarm.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(98, 93).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-0.0146F, 2.286F, 1.329F, 1.6754F, -0.0015F, -0.0009F));

		PartDefinition cube_r270 = leftarm.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(11, 22).addBox(-0.5F, 0.0F, -1.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(102, 31).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.0124F, 2.312F, -0.1707F, -3.1242F, -0.0015F, -0.0009F));

		PartDefinition cube_r271 = leftarm.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(103, 49).addBox(-0.5F, 0.025F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(88, 102).addBox(-0.5F, 0.125F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.0146F, -0.143F, -0.6308F, -0.9862F, -0.0006F, -0.0016F));

		PartDefinition cube_r272 = leftarm.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(102, 85).addBox(0.0F, -1.2F, -1.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.5118F, 0.6465F, 0.7938F, 0.3228F, 0.0014F, -0.001F));

		PartDefinition cube_r273 = leftarm.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(78, 100).addBox(-0.5F, 0.2287F, -0.335F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.0F, 0.4001F, 0.563F, 0.672F, 0.0F, 0.0F));

		PartDefinition leftarm2 = leftarm.addOrReplaceChild("leftarm2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.1616F, 3.4888F, 5.4471F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r274 = leftarm2.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(97, 13).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1064F, 0.1729F, 0.6339F, 1.5708F, -1.2566F, -1.5708F));

		PartDefinition cube_r275 = leftarm2.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(82, 47).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.1064F, 5.6533F, 0.9629F, 1.5708F, -1.4399F, -1.5708F));

		PartDefinition cube_r276 = leftarm2.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(86, 73).addBox(0.0F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1064F, 2.2749F, 0.1943F, 1.5708F, -1.5359F, -1.5708F));

		PartDefinition cube_r277 = leftarm2.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(64, 9).addBox(0.0F, 0.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.4936F, 3.5063F, -0.5333F, 1.5708F, -1.3963F, -1.5708F));

		PartDefinition cube_r278 = leftarm2.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(60, 80).addBox(-0.6F, -0.8F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4936F, 1.2698F, -0.0882F, 1.5708F, -1.501F, -1.5708F));

		PartDefinition cube_r279 = leftarm2.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(67, 88).addBox(-0.325F, -2.9F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6064F, 3.1804F, 0.5036F, -1.5708F, -1.5533F, 1.5708F));

		PartDefinition cube_r280 = leftarm2.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(96, 70).addBox(-0.093F, -1.9885F, -0.4596F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.164F, 0.2563F, 1.596F, 1.5708F, 1.2915F, -1.5708F));

		PartDefinition cube_r281 = leftarm2.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(103, 56).addBox(0.0F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.1236F, -0.9969F, 2.2561F, 1.5708F, 0.0785F, -1.5708F));

		PartDefinition cube_r282 = leftarm2.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(92, 13).addBox(0.157F, -2.9067F, -0.4596F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.164F, -1.7702F, 2.7549F, 1.5708F, 1.1694F, -1.5708F));

		PartDefinition cube_r283 = leftarm2.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(96, 66).addBox(-0.5F, -1.1F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.1236F, -1.0978F, 1.4227F, 1.5708F, 1.2654F, -1.5708F));

		PartDefinition leftArm3 = leftarm2.addOrReplaceChild("leftArm3", CubeListBuilder.create().texOffs(86, 58).addBox(-0.5F, 1.7956F, 0.5714F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.3F, 7.2815F, 0.2791F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r284 = leftArm3.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(98, 108).addBox(5.6796F, 1.3667F, -1.3936F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F))
				.texOffs(109, 36).addBox(5.6796F, 1.9667F, -1.3936F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-5.8147F, 3.801F, 1.5481F, 0.6545F, 0.0F, -0.3054F));

		PartDefinition cube_r285 = leftArm3.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(65, 61).addBox(-0.5F, -0.8F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.8476F, 4.3807F, 2.7615F, 1.7439F, 0.0227F, -0.4344F));

		PartDefinition cube_r286 = leftArm3.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(50, 107).addBox(5.6796F, 2.985F, -1.3822F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-6.4138F, 1.9007F, 1.549F, 0.3054F, 0.0F, -0.3054F));

		PartDefinition cube_r287 = leftArm3.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(43, 87).addBox(6.0558F, -0.1521F, -1.3872F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-6.2157F, 0.8861F, 1.831F, 0.0799F, -0.0892F, -0.0308F));

		PartDefinition cube_r288 = leftArm3.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(84, 63).addBox(-0.4851F, -0.3078F, -0.7854F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.3076F, 0.8861F, 1.831F, 0.0799F, 0.0892F, 0.0308F));

		PartDefinition cube_r289 = leftArm3.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(107, 27).addBox(-0.3851F, 1.0922F, -0.7854F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.1094F, 1.9007F, 1.549F, 0.3054F, 0.0F, 0.3054F));

		PartDefinition cube_r290 = leftArm3.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(0, 65).addBox(-0.5F, -0.8F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.7709F, 4.3807F, 2.7615F, 1.7439F, -0.0227F, 0.4344F));

		PartDefinition cube_r291 = leftArm3.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(101, 43).addBox(-0.3851F, 0.3922F, -0.1854F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(107, 18).addBox(-0.3851F, -0.2078F, -0.1854F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.7086F, 3.801F, 1.5481F, 0.6545F, 0.0F, 0.3054F));

		PartDefinition cube_r292 = leftArm3.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(108, 94).addBox(-0.5F, -1.8965F, -0.7052F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 1.892F, 1.2766F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r293 = leftArm3.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(20, 96).addBox(-0.5F, -2.0965F, -0.7052F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 1.892F, 1.2766F, 0.3054F, 0.0F, 0.0F));

		PartDefinition leftArm4 = leftArm3.addOrReplaceChild("leftArm4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 4.8303F, 1.2303F, 0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r294 = leftArm4.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(53, 90).addBox(6.174F, 0.1848F, 0.5377F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(90, 7).addBox(6.174F, -1.5152F, 0.5377F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-7.026F, 0.1054F, -0.7419F, -0.1133F, 0.1003F, 0.1582F));

		PartDefinition cube_r295 = leftArm4.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(89, 39).addBox(-0.7874F, -0.4252F, 0.0148F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(48, 89).addBox(-0.7874F, 1.2748F, 0.0148F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.5028F, 0.1054F, -0.7419F, -0.1133F, -0.1003F, -0.1582F));

		PartDefinition leftArmHoof2 = leftArm4.addOrReplaceChild("leftArmHoof2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4794F, 2.6267F, 0.0234F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r296 = leftArmHoof2.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(28, 109).addBox(5.5467F, 1.5564F, -3.9832F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-7.5054F, -2.5212F, -0.7653F, 0.9077F, -0.0296F, -0.0492F));

		PartDefinition cube_r297 = leftArmHoof2.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(23, 109).addBox(6.0898F, 1.5564F, -1.976F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(-7.5054F, -2.5212F, -0.7653F, 0.9142F, 0.1045F, 0.1231F));

		PartDefinition cube_r298 = leftArmHoof2.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(80, 30).addBox(6.169F, 1.5793F, -2.943F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(-7.5054F, -2.5212F, -0.7653F, 0.911F, 0.0778F, 0.0885F));

		PartDefinition cube_r299 = leftArmHoof2.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(80, 26).addBox(-0.714F, 1.5338F, -3.7049F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(0.0234F, -2.5212F, -0.7653F, 0.911F, -0.0778F, -0.0885F));

		PartDefinition cube_r300 = leftArmHoof2.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(108, 0).addBox(-0.6742F, 1.5109F, -3.0188F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(0.0234F, -2.5212F, -0.7653F, 0.9142F, -0.1045F, -0.1231F));

		PartDefinition cube_r301 = leftArmHoof2.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(108, 58).addBox(-0.0574F, 1.5109F, -3.6127F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0234F, -2.5212F, -0.7653F, 0.9077F, 0.0296F, 0.0492F));

		PartDefinition rightarm = chest2.addOrReplaceChild("rightarm", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.0F, 8.3532F, 0.1383F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r302 = rightarm.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(107, 6).addBox(-0.9982F, -0.0429F, -0.9104F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5117F, -0.3761F, 0.352F, 1.4398F, -0.0014F, 0.001F));

		PartDefinition cube_r303 = rightarm.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(46, 64).addBox(-0.5F, -1.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F))
				.texOffs(64, 25).addBox(-0.5F, -1.3F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.012F, 1.3308F, -1.0235F, -2.4261F, 0.0015F, 0.0009F));

		PartDefinition cube_r304 = rightarm.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(58, 100).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0184F, 3.5197F, 4.6015F, 1.7627F, 0.0015F, 0.0009F));

		PartDefinition cube_r305 = rightarm.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(45, 100).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0192F, 4.0046F, 5.4761F, 1.0646F, 0.0015F, 0.0009F));

		PartDefinition cube_r306 = rightarm.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(40, 100).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0197F, 3.0322F, 5.2427F, 0.2355F, 0.0015F, 0.0009F));

		PartDefinition cube_r307 = rightarm.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(35, 100).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.014F)), PartPose.offsetAndRotation(0.0214F, 2.3439F, 5.9681F, 0.7591F, 0.0015F, 0.0009F));

		PartDefinition cube_r308 = rightarm.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(30, 100).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0206F, 1.859F, 5.0936F, -0.5062F, 0.0015F, 0.0009F));

		PartDefinition cube_r309 = rightarm.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(25, 100).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.014F)), PartPose.offsetAndRotation(0.0196F, 1.4127F, 4.1987F, -0.4626F, 0.0015F, 0.0009F));

		PartDefinition cube_r310 = rightarm.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(65, 73).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.014F)), PartPose.offsetAndRotation(0.0185F, 1.0871F, 3.2532F, 2.8884F, 0.0015F, 0.0009F));

		PartDefinition cube_r311 = rightarm.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(20, 100).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0196F, 1.4127F, 4.1987F, -1.9025F, 0.0015F, 0.0009F));

		PartDefinition cube_r312 = rightarm.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(5, 100).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0184F, 1.2133F, 3.2188F, -1.7716F, 0.0015F, 0.0009F));

		PartDefinition cube_r313 = rightarm.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(0, 100).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0169F, 1.187F, 2.2191F, 3.1153F, 0.0015F, 0.0009F));

		PartDefinition cube_r314 = rightarm.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(98, 99).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0146F, 2.286F, 1.329F, 1.6754F, 0.0015F, 0.0009F));

		PartDefinition cube_r315 = rightarm.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(17, 57).addBox(-0.5F, 0.0F, -1.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(83, 102).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0124F, 2.312F, -0.1707F, -3.1242F, 0.0015F, 0.0009F));

		PartDefinition cube_r316 = rightarm.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(103, 106).addBox(-0.5F, 0.025F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(75, 106).addBox(-0.5F, 0.125F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0146F, -0.143F, -0.6308F, -0.9862F, 0.0006F, 0.0016F));

		PartDefinition cube_r317 = rightarm.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(106, 74).addBox(-1.0F, -1.2F, -1.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.5118F, 0.6465F, 0.7938F, 0.3228F, -0.0014F, 0.001F));

		PartDefinition cube_r318 = rightarm.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(15, 101).addBox(-0.5F, 0.2287F, -0.335F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.0F, 0.4001F, 0.563F, 0.672F, 0.0F, 0.0F));

		PartDefinition rightarm2 = rightarm.addOrReplaceChild("rightarm2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.1616F, 3.4888F, 5.4471F, 0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r319 = rightarm2.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(97, 19).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1064F, 0.1729F, 0.6339F, 1.5708F, 1.2566F, 1.5708F));

		PartDefinition cube_r320 = rightarm2.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(0, 83).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.1064F, 5.6533F, 0.9629F, 1.5708F, 1.4399F, 1.5708F));

		PartDefinition cube_r321 = rightarm2.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(87, 16).addBox(-1.0F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1064F, 2.2749F, 0.1943F, 1.5708F, 1.5359F, 1.5708F));

		PartDefinition cube_r322 = rightarm2.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(34, 64).addBox(-1.0F, 0.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.4936F, 3.5063F, -0.5333F, 1.5708F, 1.3963F, 1.5708F));

		PartDefinition cube_r323 = rightarm2.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(10, 81).addBox(-0.4F, -0.8F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4936F, 1.2698F, -0.0882F, 1.5708F, 1.501F, 1.5708F));

		PartDefinition cube_r324 = rightarm2.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(72, 88).addBox(-0.675F, -2.9F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6064F, 3.1804F, 0.5036F, -1.5708F, 1.5533F, -1.5708F));

		PartDefinition cube_r325 = rightarm2.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(73, 96).addBox(-0.907F, -1.9885F, -0.4596F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.164F, 0.2563F, 1.596F, 1.5708F, -1.2915F, 1.5708F));

		PartDefinition cube_r326 = rightarm2.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(107, 9).addBox(-1.0F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.1236F, -0.9969F, 2.2561F, 1.5708F, -0.0785F, 1.5708F));

		PartDefinition cube_r327 = rightarm2.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(33, 93).addBox(-1.157F, -2.9067F, -0.4596F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.164F, -1.7702F, 2.7549F, 1.5708F, -1.1694F, 1.5708F));

		PartDefinition cube_r328 = rightarm2.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(68, 96).addBox(-0.5F, -1.1F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.1236F, -1.0978F, 1.4227F, 1.5708F, -1.2654F, 1.5708F));

		PartDefinition rightArm3 = rightarm2.addOrReplaceChild("rightArm3", CubeListBuilder.create().texOffs(86, 68).addBox(-0.5F, 1.7956F, 0.5714F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.3F, 6.2108F, 0.4004F, -0.7767F, 0.0F, 0.0F));

		PartDefinition cube_r329 = rightArm3.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(108, 100).addBox(-6.6796F, 1.3667F, -1.3936F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F))
				.texOffs(38, 109).addBox(-6.6796F, 1.9667F, -1.3936F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(5.8147F, 3.801F, 1.5481F, 0.6545F, 0.0F, 0.3054F));

		PartDefinition cube_r330 = rightArm3.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(65, 65).addBox(-0.5F, -0.8F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.8476F, 4.3807F, 2.7615F, 1.7439F, -0.0227F, 0.4344F));

		PartDefinition cube_r331 = rightArm3.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(107, 52).addBox(-6.6796F, 2.985F, -1.3822F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(6.4138F, 1.9007F, 1.549F, 0.3054F, 0.0F, 0.3054F));

		PartDefinition cube_r332 = rightArm3.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(87, 47).addBox(-7.0558F, -0.1521F, -1.3872F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(6.2157F, 0.8861F, 1.831F, 0.0799F, 0.0892F, 0.0308F));

		PartDefinition cube_r333 = rightArm3.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(57, 85).addBox(-0.5149F, -0.3078F, -0.7854F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.3076F, 0.8861F, 1.831F, 0.0799F, -0.0892F, -0.0308F));

		PartDefinition cube_r334 = rightArm3.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(107, 30).addBox(-0.6149F, 1.0922F, -0.7854F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.1094F, 1.9007F, 1.549F, 0.3054F, 0.0F, -0.3054F));

		PartDefinition cube_r335 = rightArm3.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(17, 65).addBox(-0.5F, -0.8F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.7709F, 4.3807F, 2.7615F, 1.7439F, 0.0227F, -0.4344F));

		PartDefinition cube_r336 = rightArm3.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(50, 101).addBox(-0.6149F, 0.3921F, -0.1854F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(107, 21).addBox(-0.6149F, -0.2078F, -0.1854F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.7086F, 3.801F, 1.5481F, 0.6545F, 0.0F, -0.3054F));

		PartDefinition cube_r337 = rightArm3.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(108, 97).addBox(-0.5F, -1.8965F, -0.7052F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 1.892F, 1.2766F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r338 = rightArm3.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(43, 96).addBox(-0.5F, -2.0965F, -0.7052F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 1.892F, 1.2766F, 0.3054F, 0.0F, 0.0F));

		PartDefinition rightArm4 = rightArm3.addOrReplaceChild("rightArm4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 4.8303F, 1.2303F, -0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r339 = rightArm4.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(90, 83).addBox(-7.174F, 0.1848F, 0.5377F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(15, 90).addBox(-7.174F, -1.5152F, 0.5377F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(7.026F, 0.1054F, -0.7419F, -0.1133F, -0.1003F, -0.1582F));

		PartDefinition cube_r340 = rightArm4.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(89, 43).addBox(-0.2126F, -0.4252F, 0.0148F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(89, 63).addBox(-0.2126F, 1.2748F, 0.0148F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.5028F, 0.1054F, -0.7419F, -0.1133F, 0.1003F, 0.1582F));

		PartDefinition rightArmHoof2 = rightArm4.addOrReplaceChild("rightArmHoof2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4794F, 2.6267F, 0.0234F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r341 = rightArmHoof2.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(109, 33).addBox(-6.5467F, 1.5564F, -3.9832F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(7.5054F, -2.5212F, -0.7653F, 0.9077F, 0.0296F, 0.0492F));

		PartDefinition cube_r342 = rightArmHoof2.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(33, 109).addBox(-7.0898F, 1.5564F, -1.976F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(7.5054F, -2.5212F, -0.7653F, 0.9142F, -0.1045F, -0.1231F));

		PartDefinition cube_r343 = rightArmHoof2.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(37, 80).addBox(-7.169F, 1.5793F, -2.943F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(7.5054F, -2.5212F, -0.7653F, 0.911F, -0.0778F, -0.0885F));

		PartDefinition cube_r344 = rightArmHoof2.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(30, 80).addBox(-0.286F, 1.5338F, -3.7049F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(-0.0234F, -2.5212F, -0.7653F, 0.911F, 0.0778F, 0.0885F));

		PartDefinition cube_r345 = rightArmHoof2.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(108, 3).addBox(-0.3258F, 1.5109F, -3.0188F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(-0.0234F, -2.5212F, -0.7653F, 0.9142F, 0.1045F, 0.1231F));

		PartDefinition cube_r346 = rightArmHoof2.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(108, 77).addBox(-0.9426F, 1.5109F, -3.6127F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0234F, -2.5212F, -0.7653F, 0.9077F, -0.0296F, -0.0492F));

		PartDefinition bone = chest2.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(3.3339F, 1.721F, -0.5224F, 0.6359F, 0.0269F, -0.083F));

		PartDefinition cube_r347 = bone.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(38, 32).addBox(-0.5F, -1.35F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0266F, 4.0865F, -1.8948F, 0.8814F, 0.0F, 0.0F));

		PartDefinition cube_r348 = bone.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(92, 32).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.0286F, -3.7759F, 1.9152F, 0.7505F, 0.0F, 0.0F));

		PartDefinition cube_r349 = bone.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(92, 28).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.0286F, -3.8108F, 0.9158F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r350 = bone.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(20, 33).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0286F, -2.6386F, -1.8457F, -1.1694F, 0.0F, 0.0F));

		PartDefinition cube_r351 = bone.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(33, 84).addBox(-0.5F, -3.0F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.0286F, -2.0939F, -2.6843F, -2.5656F, 0.0F, 0.0F));

		PartDefinition cube_r352 = bone.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(103, 0).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.0286F, -1.2459F, -3.2143F, 2.5831F, 0.0F, 0.0F));

		PartDefinition cube_r353 = bone.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(5, 92).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.0286F, -0.2465F, -3.2492F, 1.5359F, 0.0F, 0.0F));

		PartDefinition cube_r354 = bone.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(41, 10).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.0266F, 1.7058F, -2.8526F, 1.7715F, 0.0F, 0.0F));

		PartDefinition cube_r355 = bone.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(0, 34).addBox(-0.5F, -2.125F, -2.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.0266F, 1.7001F, -0.6883F, 1.3439F, 0.0F, 0.0F));

		PartDefinition cube_r356 = bone.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(30, 20).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3808F, 0.4205F, -0.5168F, 0.6733F, -0.4296F, 0.1955F));

		PartDefinition cube_r357 = bone.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(13, 8).addBox(-0.5F, -0.8F, -3.1F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.339F, 2.1891F, -1.0522F, 0.9677F, -0.2655F, 0.3498F));

		PartDefinition cube_r358 = bone.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(78, 96).addBox(-0.5F, -2.075F, -0.025F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.0266F, 5.7309F, -3.1176F, -0.3403F, 0.0F, 0.0F));

		PartDefinition cube_r359 = bone.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(18, 109).addBox(-0.5F, -0.525F, -1.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0266F, 4.3361F, -2.8842F, 0.6196F, 0.0F, 0.0F));

		PartDefinition cube_r360 = bone.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(47, 42).addBox(-0.5F, -1.35F, -0.9F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.0266F, 4.163F, -2.1226F, 1.2305F, 0.0F, 0.0F));

		PartDefinition cube_r361 = bone.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(47, 37).addBox(-0.5F, -1.2F, -1.8F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.0266F, 4.163F, -2.1226F, 1.0996F, 0.0F, 0.0F));

		PartDefinition cube_r362 = bone.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(18, 40).addBox(2.4F, -0.9961F, -5.1833F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-2.9266F, 0.6729F, 2.6328F, 0.733F, 0.0F, 0.0F));

		PartDefinition cube_r363 = bone.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(11, 31).addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0266F, 2.7882F, 0.2914F, 0.7156F, 0.0F, 0.0F));

		PartDefinition cube_r364 = bone.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(38, 84).addBox(-0.5F, -3.0F, 0.4F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.006F))
				.texOffs(92, 24).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.0176F, -0.3919F, 3.8572F, 0.9687F, 0.0F, 0.0F));

		PartDefinition cube_r365 = bone.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(36, 48).addBox(-0.5F, -1.4F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.0176F, -0.8801F, 2.0346F, 0.7505F, 0.0F, 0.0F));

		PartDefinition cube_r366 = bone.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(30, 14).addBox(2.4F, -2.3812F, -4.3077F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-2.9266F, 0.6729F, 2.6328F, 0.9687F, 0.0F, 0.0F));

		PartDefinition bone3 = chest2.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.3339F, 1.721F, -0.5224F, 0.6359F, -0.0269F, 0.083F));

		PartDefinition cube_r367 = bone3.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(38, 32).mirror().addBox(-0.5F, -1.35F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0266F, 4.0865F, -1.8948F, 0.8814F, 0.0F, 0.0F));

		PartDefinition cube_r368 = bone3.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(92, 32).mirror().addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(0.0286F, -3.7759F, 1.9152F, 0.7505F, 0.0F, 0.0F));

		PartDefinition cube_r369 = bone3.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(92, 28).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.0286F, -3.8108F, 0.9158F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r370 = bone3.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(20, 33).mirror().addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0286F, -2.6386F, -1.8457F, -1.1694F, 0.0F, 0.0F));

		PartDefinition cube_r371 = bone3.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(33, 84).mirror().addBox(-0.5F, -3.0F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.0286F, -2.0939F, -2.6843F, -2.5656F, 0.0F, 0.0F));

		PartDefinition cube_r372 = bone3.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(103, 0).mirror().addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(0.0286F, -1.2459F, -3.2143F, 2.5831F, 0.0F, 0.0F));

		PartDefinition cube_r373 = bone3.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(5, 92).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(0.0286F, -0.2465F, -3.2492F, 1.5359F, 0.0F, 0.0F));

		PartDefinition cube_r374 = bone3.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(41, 10).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.0266F, 1.7058F, -2.8526F, 1.7715F, 0.0F, 0.0F));

		PartDefinition cube_r375 = bone3.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(0, 34).mirror().addBox(-0.5F, -2.125F, -2.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.0266F, 1.7001F, -0.6883F, 1.3439F, 0.0F, 0.0F));

		PartDefinition cube_r376 = bone3.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(30, 20).mirror().addBox(0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.3808F, 0.4205F, -0.5168F, 0.6733F, 0.4296F, -0.1955F));

		PartDefinition cube_r377 = bone3.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(13, 8).mirror().addBox(-0.5F, -0.8F, -3.1F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.339F, 2.1891F, -1.0522F, 0.9677F, 0.2655F, -0.3498F));

		PartDefinition cube_r378 = bone3.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(78, 96).mirror().addBox(-0.5F, -2.075F, -0.025F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(0.0266F, 5.7309F, -3.1176F, -0.3403F, 0.0F, 0.0F));

		PartDefinition cube_r379 = bone3.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(18, 109).mirror().addBox(-0.5F, -0.525F, -1.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0266F, 4.3361F, -2.8842F, 0.6196F, 0.0F, 0.0F));

		PartDefinition cube_r380 = bone3.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(47, 42).mirror().addBox(-0.5F, -1.35F, -0.9F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(0.0266F, 4.163F, -2.1226F, 1.2305F, 0.0F, 0.0F));

		PartDefinition cube_r381 = bone3.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(47, 37).mirror().addBox(-0.5F, -1.2F, -1.8F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(0.0266F, 4.163F, -2.1226F, 1.0996F, 0.0F, 0.0F));

		PartDefinition cube_r382 = bone3.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(18, 40).mirror().addBox(-3.4F, -0.9961F, -5.1833F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(2.9266F, 0.6729F, 2.6328F, 0.733F, 0.0F, 0.0F));

		PartDefinition cube_r383 = bone3.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(11, 31).mirror().addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0266F, 2.7882F, 0.2914F, 0.7156F, 0.0F, 0.0F));

		PartDefinition cube_r384 = bone3.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(38, 84).mirror().addBox(-0.5F, -3.0F, 0.4F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false)
				.texOffs(92, 24).mirror().addBox(-0.5F, -2.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(0.0176F, -0.3919F, 3.8572F, 0.9687F, 0.0F, 0.0F));

		PartDefinition cube_r385 = bone3.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(36, 48).mirror().addBox(-0.5F, -1.4F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(0.0176F, -0.8801F, 2.0346F, 0.7505F, 0.0F, 0.0F));

		PartDefinition cube_r386 = bone3.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(30, 14).mirror().addBox(-3.4F, -2.3812F, -4.3077F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(2.9266F, 0.6729F, 2.6328F, 0.9687F, 0.0F, 0.0F));

		PartDefinition neck3 = chest2.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 2.4705F, -3.033F, 0.9425F, 0.0F, 0.0F));

		PartDefinition cube_r387 = neck3.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(17, 77).addBox(0.0F, -5.6F, 0.0F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.9027F, -0.5948F, -0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r388 = neck3.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(10, 77).addBox(-0.5F, -0.9F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.012F)), PartPose.offsetAndRotation(0.0F, -0.6F, -1.9F, -0.5061F, 0.0F, 0.0F));

		PartDefinition neck2 = neck3.addOrReplaceChild("neck2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -1.0785F, -1.7031F, 0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r389 = neck2.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(0, 103).addBox(0.0F, -2.1874F, -0.9871F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.7579F, -0.7511F, -0.7156F, 0.0F, 0.0F));

		PartDefinition cube_r390 = neck2.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(25, 83).addBox(0.0F, -3.8874F, 0.0129F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.9F, -0.1F, -0.5411F, 0.0F, 0.0F));

		PartDefinition cube_r391 = neck2.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(47, 32).addBox(-0.5F, -0.1681F, 0.9279F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.2F, -1.9F, -0.9687F, 0.0F, 0.0F));

		PartDefinition neck = neck2.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -2.0807F, -1.6276F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r392 = neck.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(20, 92).addBox(0.0F, -1.9851F, -0.2943F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.4F, 1.0123F, 0.0F, 0.0F));

		PartDefinition cube_r393 = neck.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(65, 83).addBox(-0.5F, -0.3753F, -0.4709F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.012F)), PartPose.offsetAndRotation(0.0F, -1.7F, -2.0F, 0.8727F, 0.0F, 0.0F));

		PartDefinition neck4 = neck.addOrReplaceChild("neck4", CubeListBuilder.create().texOffs(80, 83).addBox(-0.5F, -3.0F, -0.9F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.2714F, -1.9639F, 0.9338F, 0.0F, 0.0F));

		PartDefinition cube_r394 = neck4.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(70, 83).addBox(0.0F, -1.0659F, -1.9411F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0453F, 1.2387F, -0.0202F, -0.5235F, 0.0101F));

		PartDefinition cube_r395 = neck4.addOrReplaceChild("cube_r395", CubeListBuilder.create().texOffs(75, 83).addBox(0.0F, -1.0659F, -1.9411F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0453F, 1.2387F, -0.0202F, 0.5235F, -0.0101F));

		PartDefinition head = neck4.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -2.6459F, -0.845F, -1.3526F, 0.0F, 0.0F));

		PartDefinition cube_r396 = head.addOrReplaceChild("cube_r396", CubeListBuilder.create().texOffs(68, 103).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 0.9971F, -10.5116F, -1.2217F, 0.0F, 0.0F));

		PartDefinition cube_r397 = head.addOrReplaceChild("cube_r397", CubeListBuilder.create().texOffs(63, 103).addBox(-0.5F, -0.8F, -1.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(48, 59).addBox(-0.5F, -2.1F, -1.275F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.298F))
				.texOffs(103, 59).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 1.5971F, -11.5508F, -2.618F, 0.0F, 0.0F));

		PartDefinition cube_r398 = head.addOrReplaceChild("cube_r398", CubeListBuilder.create().texOffs(93, 0).addBox(-0.5F, -0.6F, 0.125F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(93, 0).addBox(-0.5F, -0.6F, -0.275F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.0F, 2.4997F, -10.9142F, -1.7453F, 0.0F, 0.0F));

		PartDefinition cube_r399 = head.addOrReplaceChild("cube_r399", CubeListBuilder.create().texOffs(83, 96).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 1.9624F, -12.0268F, 2.2253F, 0.0F, 0.0F));

		PartDefinition cube_r400 = head.addOrReplaceChild("cube_r400", CubeListBuilder.create().texOffs(96, 76).addBox(-0.5F, -0.0601F, 0.3133F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 2.7941F, -12.78F, 0.9599F, 0.0F, 0.0F));

		PartDefinition cube_r401 = head.addOrReplaceChild("cube_r401", CubeListBuilder.create().texOffs(58, 103).addBox(-0.5F, -0.2548F, 0.0327F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(0.0F, 2.7941F, -12.78F, 0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r402 = head.addOrReplaceChild("cube_r402", CubeListBuilder.create().texOffs(106, 62).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 3.501F, -12.0829F, -1.6581F, 0.0F, 0.0F));

		PartDefinition cube_r403 = head.addOrReplaceChild("cube_r403", CubeListBuilder.create().texOffs(60, 106).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 3.2239F, -12.6151F, -0.48F, 0.0F, 0.0F));

		PartDefinition cube_r404 = head.addOrReplaceChild("cube_r404", CubeListBuilder.create().texOffs(106, 68).addBox(-0.5F, -0.348F, -0.1123F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 2.7941F, -12.78F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r405 = head.addOrReplaceChild("cube_r405", CubeListBuilder.create().texOffs(48, 10).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 2.41F, -10.3223F, 0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r406 = head.addOrReplaceChild("cube_r406", CubeListBuilder.create().texOffs(68, 51).addBox(-0.5F, -0.6F, -1.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 2.7722F, -10.1752F, 0.5498F, 0.0F, 0.0F));

		PartDefinition cube_r407 = head.addOrReplaceChild("cube_r407", CubeListBuilder.create().texOffs(83, 8).addBox(-1.0F, -0.975F, -0.925F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.9824F, 0.8328F, -0.3752F, 0.0F, 0.0F));

		PartDefinition cube_r408 = head.addOrReplaceChild("cube_r408", CubeListBuilder.create().texOffs(49, 4).addBox(-1.0F, -0.675F, -1.425F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6416F, 0.2907F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r409 = head.addOrReplaceChild("cube_r409", CubeListBuilder.create().texOffs(50, 19).addBox(-1.0F, -1.15F, -1.95F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.005F))
				.texOffs(13, 50).addBox(-1.0F, -0.95F, -1.95F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.2789F, 1.6478F, 0.9425F, 0.0F, 0.0F));

		PartDefinition cube_r410 = head.addOrReplaceChild("cube_r410", CubeListBuilder.create().texOffs(84, 77).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.8784F, -0.2036F, 0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r411 = head.addOrReplaceChild("cube_r411", CubeListBuilder.create().texOffs(68, 92).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 0.5424F, -8.9683F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r412 = head.addOrReplaceChild("cube_r412", CubeListBuilder.create().texOffs(63, 92).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 0.3516F, -7.9866F, 0.192F, 0.0F, 0.0F));

		PartDefinition cube_r413 = head.addOrReplaceChild("cube_r413", CubeListBuilder.create().texOffs(57, 56).addBox(-0.5F, 0.0F, -1.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -0.0716F, -6.7575F, 0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r414 = head.addOrReplaceChild("cube_r414", CubeListBuilder.create().texOffs(72, 61).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4285F, -6.2752F, 0.637F, 0.0F, 0.0F));

		PartDefinition cube_r415 = head.addOrReplaceChild("cube_r415", CubeListBuilder.create().texOffs(50, 15).addBox(-1.0F, -1.0F, -2.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -0.8352F, -5.3616F, 1.9897F, 0.0F, 0.0F));

		PartDefinition cube_r416 = head.addOrReplaceChild("cube_r416", CubeListBuilder.create().texOffs(58, 72).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.6591F, -3.6982F, -2.7663F, 0.0F, 0.0F));

		PartDefinition cube_r417 = head.addOrReplaceChild("cube_r417", CubeListBuilder.create().texOffs(9, 44).addBox(-1.0F, -2.0F, 0.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -2.1174F, -3.1585F, -2.5482F, 0.0F, 0.0F));

		PartDefinition cube_r418 = head.addOrReplaceChild("cube_r418", CubeListBuilder.create().texOffs(38, 43).addBox(-1.0F, -0.55F, -0.95F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.4197F, -1.5716F, -1.405F, 0.0F, 0.0F));

		PartDefinition cube_r419 = head.addOrReplaceChild("cube_r419", CubeListBuilder.create().texOffs(41, 17).addBox(-1.0F, 0.0F, 0.2F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.0F, -3.0606F, -0.2887F, -1.1868F, 0.0F, 0.0F));

		PartDefinition leftFace = head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offset(0.6359F, 3.8361F, -8.5986F));

		PartDefinition cube_r420 = leftFace.addOrReplaceChild("cube_r420", CubeListBuilder.create().texOffs(73, 16).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.3265F, -1.0415F, 4.2465F, 0.2562F, 0.0832F, -0.0335F));

		PartDefinition cube_r421 = leftFace.addOrReplaceChild("cube_r421", CubeListBuilder.create().texOffs(98, 90).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0268F, -1.015F, -1.4623F, -0.4439F, -0.1159F, -0.442F));

		PartDefinition cube_r422 = leftFace.addOrReplaceChild("cube_r422", CubeListBuilder.create().texOffs(98, 79).addBox(-0.5F, 0.5F, -5.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F))
				.texOffs(47, 47).addBox(-0.4F, -0.1F, -1.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0587F, -1.7069F, 2.5071F, 0.0729F, 0.0832F, -0.0335F));

		PartDefinition cube_r423 = leftFace.addOrReplaceChild("cube_r423", CubeListBuilder.create().texOffs(59, 15).addBox(0.0F, -1.9F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.2115F, -2.8106F, 5.1975F, -1.685F, 0.24F, -0.0614F));

		PartDefinition cube_r424 = leftFace.addOrReplaceChild("cube_r424", CubeListBuilder.create().texOffs(15, 85).addBox(-1.7F, -2.075F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.6665F, -2.5467F, 3.158F, -1.4652F, -0.2146F, 1.2465F));

		PartDefinition cube_r425 = leftFace.addOrReplaceChild("cube_r425", CubeListBuilder.create().texOffs(72, 65).addBox(-1.0F, -2.0F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.6665F, -2.5467F, 3.158F, -1.4668F, -0.1278F, 1.2557F));

		PartDefinition cube_r426 = leftFace.addOrReplaceChild("cube_r426", CubeListBuilder.create().texOffs(30, 97).addBox(-1.0F, -0.825F, 0.425F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(2.524F, -3.8905F, 6.2063F, -0.2851F, 0.0378F, -0.0474F));

		PartDefinition cube_r427 = leftFace.addOrReplaceChild("cube_r427", CubeListBuilder.create().texOffs(97, 28).addBox(-1.0F, -0.925F, -0.575F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(2.524F, -3.8905F, 6.2063F, -1.245F, 0.0378F, -0.0474F));

		PartDefinition cube_r428 = leftFace.addOrReplaceChild("cube_r428", CubeListBuilder.create().texOffs(97, 46).addBox(-1.0415F, -0.2557F, 0.2501F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(2.6581F, -3.1727F, 7.7534F, 1.7586F, -0.1801F, -0.0918F));

		PartDefinition cube_r429 = leftFace.addOrReplaceChild("cube_r429", CubeListBuilder.create().texOffs(98, 59).addBox(-1.1878F, -3.0008F, -0.6358F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(15, 98).addBox(-0.7878F, -3.0008F, -0.6358F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(98, 56).addBox(-1.1878F, -2.4008F, -0.6358F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F))
				.texOffs(98, 0).addBox(-0.7878F, -2.4008F, -0.6358F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(2.6581F, -3.1727F, 7.7534F, -0.6372F, -0.2271F, -0.1051F));

		PartDefinition cube_r430 = leftFace.addOrReplaceChild("cube_r430", CubeListBuilder.create().texOffs(53, 98).addBox(-1.1878F, -1.7887F, -1.0557F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(97, 87).addBox(-0.7878F, -1.7887F, -1.0557F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(2.6581F, -3.1727F, 7.7534F, -0.899F, -0.2271F, -0.1051F));

		PartDefinition cube_r431 = leftFace.addOrReplaceChild("cube_r431", CubeListBuilder.create().texOffs(13, 54).addBox(-1.4224F, -0.6398F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.6639F, -4.4521F, 8.5104F, -0.3665F, -0.3025F, -0.273F));

		PartDefinition cube_r432 = leftFace.addOrReplaceChild("cube_r432", CubeListBuilder.create().texOffs(44, 0).addBox(-2.0F, -1.0F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.0092F, -4.0671F, 7.5981F, -1.6416F, -1.1876F, -0.02F));

		PartDefinition cube_r433 = leftFace.addOrReplaceChild("cube_r433", CubeListBuilder.create().texOffs(53, 29).addBox(-1.5388F, -0.1449F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.6639F, -4.4521F, 8.5104F, -0.9962F, -0.2005F, -0.0239F));

		PartDefinition cube_r434 = leftFace.addOrReplaceChild("cube_r434", CubeListBuilder.create().texOffs(97, 53).addBox(-0.8415F, -1.8775F, 0.4689F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(2.6581F, -3.1727F, 7.7534F, -0.074F, -0.1801F, -0.0918F));

		PartDefinition cube_r435 = leftFace.addOrReplaceChild("cube_r435", CubeListBuilder.create().texOffs(48, 97).addBox(-1.0415F, 0.0626F, 0.2814F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F)), PartPose.offsetAndRotation(2.6581F, -3.1727F, 7.7534F, 1.3223F, -0.1801F, -0.0918F));

		PartDefinition cube_r436 = leftFace.addOrReplaceChild("cube_r436", CubeListBuilder.create().texOffs(35, 97).addBox(-1.0415F, -0.0265F, -0.5104F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(2.6581F, -3.1727F, 7.7534F, 2.0641F, -0.1801F, -0.0918F));

		PartDefinition cube_r437 = leftFace.addOrReplaceChild("cube_r437", CubeListBuilder.create().texOffs(97, 31).addBox(-1.0F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(2.6091F, -2.7027F, 6.9691F, -3.1387F, 0.0378F, -0.0474F));

		PartDefinition cube_r438 = leftFace.addOrReplaceChild("cube_r438", CubeListBuilder.create().texOffs(97, 25).addBox(-1.0F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.524F, -3.8905F, 6.2063F, -1.7861F, 0.0378F, -0.0474F));

		PartDefinition cube_r439 = leftFace.addOrReplaceChild("cube_r439", CubeListBuilder.create().texOffs(25, 97).addBox(-0.5F, -0.425F, -0.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(1.9091F, -3.3079F, 6.0814F, -1.6775F, 0.5852F, -0.1246F));

		PartDefinition cube_r440 = leftFace.addOrReplaceChild("cube_r440", CubeListBuilder.create().texOffs(0, 97).addBox(-0.5F, -0.0366F, -1.089F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.8047F, -4.3262F, 5.7129F, -1.6966F, 0.8053F, -0.403F));

		PartDefinition cube_r441 = leftFace.addOrReplaceChild("cube_r441", CubeListBuilder.create().texOffs(72, 71).addBox(-0.5F, -0.2429F, -1.562F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.8047F, -4.3262F, 5.7129F, -1.1728F, 0.7804F, -0.5863F));

		PartDefinition cube_r442 = leftFace.addOrReplaceChild("cube_r442", CubeListBuilder.create().texOffs(88, 96).addBox(-0.5F, -0.162F, 0.1689F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.8047F, -4.3262F, 5.7129F, -0.6929F, 0.7804F, -0.5863F));

		PartDefinition cube_r443 = leftFace.addOrReplaceChild("cube_r443", CubeListBuilder.create().texOffs(97, 22).addBox(-1.0F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(1.9512F, -3.7077F, 5.3143F, -1.372F, 0.5852F, -0.1246F));

		PartDefinition cube_r444 = leftFace.addOrReplaceChild("cube_r444", CubeListBuilder.create().texOffs(33, 89).addBox(-0.5F, -1.0F, -0.6F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.9379F, -3.1871F, 5.5195F, -1.2163F, 1.2102F, 0.223F));

		PartDefinition cube_r445 = leftFace.addOrReplaceChild("cube_r445", CubeListBuilder.create().texOffs(28, 89).addBox(-0.5F, -1.5F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.4597F, -3.147F, 5.347F, -1.0854F, 1.2102F, 0.223F));

		PartDefinition cube_r446 = leftFace.addOrReplaceChild("cube_r446", CubeListBuilder.create().texOffs(87, 88).addBox(-0.5F, -0.8F, -0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.4597F, -3.097F, 4.922F, -0.9914F, 0.5814F, -0.059F));

		PartDefinition cube_r447 = leftFace.addOrReplaceChild("cube_r447", CubeListBuilder.create().texOffs(59, 20).addBox(-0.3603F, -0.5F, -2.3782F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.9641F, -6.2754F, 6.5816F, 1.5196F, -0.3553F, 1.2805F));

		PartDefinition cube_r448 = leftFace.addOrReplaceChild("cube_r448", CubeListBuilder.create().texOffs(103, 91).addBox(-0.8F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(103, 88).addBox(-0.8F, -0.1F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(103, 79).addBox(-0.8F, 0.5F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.9641F, -6.2754F, 6.5816F, 1.9024F, -0.1396F, -0.0524F));

		PartDefinition cube_r449 = leftFace.addOrReplaceChild("cube_r449", CubeListBuilder.create().texOffs(78, 92).addBox(-0.2F, -0.2F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0014F, -6.9629F, 8.855F, -0.1507F, 0.0224F, 1.2507F));

		PartDefinition cube_r450 = leftFace.addOrReplaceChild("cube_r450", CubeListBuilder.create().texOffs(33, 27).addBox(-1.8F, -0.8F, -2.8F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.7744F, -6.2332F, 10.1506F, 1.0354F, 0.1782F, -0.2074F));

		PartDefinition cube_r451 = leftFace.addOrReplaceChild("cube_r451", CubeListBuilder.create().texOffs(104, 40).addBox(-0.8F, -0.2F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.6218F, -6.5571F, 9.5845F, 0.5233F, 0.1555F, -0.1933F));

		PartDefinition cube_r452 = leftFace.addOrReplaceChild("cube_r452", CubeListBuilder.create().texOffs(102, 46).addBox(-0.85F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.0301F, -6.32F, 10.0611F, 0.8836F, 0.208F, -0.4893F));

		PartDefinition cube_r453 = leftFace.addOrReplaceChild("cube_r453", CubeListBuilder.create().texOffs(104, 37).addBox(-0.8F, -0.2F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.6218F, -6.5571F, 9.5845F, 0.4045F, 0.374F, -0.6374F));

		PartDefinition cube_r454 = leftFace.addOrReplaceChild("cube_r454", CubeListBuilder.create().texOffs(104, 34).addBox(-0.2033F, -0.2261F, -0.8361F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.0833F, -6.9376F, 9.4898F, 0.9596F, 0.1555F, -0.1933F));

		PartDefinition cube_r455 = leftFace.addOrReplaceChild("cube_r455", CubeListBuilder.create().texOffs(104, 15).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2981F, -6.9785F, 8.8968F, -0.0611F, -0.1396F, -0.0524F));

		PartDefinition cube_r456 = leftFace.addOrReplaceChild("cube_r456", CubeListBuilder.create().texOffs(14, 73).addBox(-0.2F, -0.8F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0887F, -6.8735F, 8.2682F, -1.667F, -0.1867F, 1.2767F));

		PartDefinition cube_r457 = leftFace.addOrReplaceChild("cube_r457", CubeListBuilder.create().texOffs(15, 104).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.3853F, -6.8891F, 8.3099F, -1.4137F, -0.1396F, -0.0524F));

		PartDefinition cube_r458 = leftFace.addOrReplaceChild("cube_r458", CubeListBuilder.create().texOffs(32, 59).addBox(-0.2F, -1.8F, -0.8F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.1778F, -6.658F, 7.7154F, 3.0977F, -0.3969F, 1.292F));

		PartDefinition cube_r459 = leftFace.addOrReplaceChild("cube_r459", CubeListBuilder.create().texOffs(103, 103).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4744F, -6.6735F, 7.7571F, -2.7663F, -0.1396F, -0.0524F));

		PartDefinition cube_r460 = leftFace.addOrReplaceChild("cube_r460", CubeListBuilder.create().texOffs(103, 94).addBox(0.2F, -0.2F, -0.05F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(78, 103).addBox(0.2F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.0359F, -6.2023F, 5.9861F, 0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r461 = leftFace.addOrReplaceChild("cube_r461", CubeListBuilder.create().texOffs(103, 97).addBox(-0.2F, -0.2F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.3641F, -6.2388F, 6.2839F, 0.0369F, -0.1165F, 1.2632F));

		PartDefinition cube_r462 = leftFace.addOrReplaceChild("cube_r462", CubeListBuilder.create().texOffs(85, 20).addBox(-0.4F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.1167F, -4.8956F, 4.4186F, -0.9867F, 0.0788F, 0.0194F));

		PartDefinition cube_r463 = leftFace.addOrReplaceChild("cube_r463", CubeListBuilder.create().texOffs(73, 12).addBox(-0.8F, -0.5F, -0.05F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.6609F, -5.7497F, 5.1407F, -1.4325F, 0.3692F, -0.0761F));

		PartDefinition cube_r464 = leftFace.addOrReplaceChild("cube_r464", CubeListBuilder.create().texOffs(7, 73).addBox(-0.8F, -0.2F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.6609F, -5.7497F, 5.1407F, -1.1707F, 0.3692F, -0.0761F));

		PartDefinition cube_r465 = leftFace.addOrReplaceChild("cube_r465", CubeListBuilder.create().texOffs(0, 73).addBox(-0.8F, 0.8F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.8599F, -5.9572F, 5.4484F, -1.0446F, 0.4738F, -0.0432F));

		PartDefinition cube_r466 = leftFace.addOrReplaceChild("cube_r466", CubeListBuilder.create().texOffs(73, 92).addBox(-0.8F, -0.2F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.8599F, -5.9572F, 5.4484F, -0.9504F, 0.3311F, 0.1957F));

		PartDefinition cube_r467 = leftFace.addOrReplaceChild("cube_r467", CubeListBuilder.create().texOffs(103, 100).addBox(-0.2F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.3732F, -6.2455F, 6.0809F, -1.2575F, -0.3423F, 1.2051F));

		PartDefinition cube_r468 = leftFace.addOrReplaceChild("cube_r468", CubeListBuilder.create().texOffs(73, 103).addBox(-0.8F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.9641F, -6.2023F, 5.9861F, -1.1374F, 0.1587F, 0.073F));

		PartDefinition cube_r469 = leftFace.addOrReplaceChild("cube_r469", CubeListBuilder.create().texOffs(38, 89).addBox(-1.0F, -1.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.7123F, -3.7824F, 4.4567F, -0.9637F, 0.0172F, 1.1557F));

		PartDefinition cube_r470 = leftFace.addOrReplaceChild("cube_r470", CubeListBuilder.create().texOffs(82, 88).addBox(-0.5F, -0.9F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.4597F, -3.097F, 4.922F, -1.3841F, 0.5814F, -0.059F));

		PartDefinition cube_r471 = leftFace.addOrReplaceChild("cube_r471", CubeListBuilder.create().texOffs(8, 105).addBox(-0.7134F, -2.0456F, 0.0701F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.0303F, -0.3719F, -2.9771F, -0.4659F, 0.1629F, -0.0531F));

		PartDefinition cube_r472 = leftFace.addOrReplaceChild("cube_r472", CubeListBuilder.create().texOffs(106, 71).addBox(-0.4994F, -0.8343F, -0.3661F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(70, 106).addBox(-0.4994F, -0.8343F, -0.9661F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(50, 104).addBox(-0.4994F, -0.2343F, -0.9661F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0357F, -1.8909F, -1.2209F, 0.021F, 0.2499F, 0.0443F));

		PartDefinition cube_r473 = leftFace.addOrReplaceChild("cube_r473", CubeListBuilder.create().texOffs(88, 92).addBox(-0.7134F, -3.243F, -1.3128F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.0303F, -0.3719F, -2.9771F, -1.5568F, 0.1629F, -0.0531F));

		PartDefinition cube_r474 = leftFace.addOrReplaceChild("cube_r474", CubeListBuilder.create().texOffs(3, 106).addBox(-0.5244F, -0.6273F, -0.2201F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0357F, -1.8909F, -1.2209F, -1.5498F, 0.2499F, 0.0443F));

		PartDefinition cube_r475 = leftFace.addOrReplaceChild("cube_r475", CubeListBuilder.create().texOffs(98, 105).addBox(-0.7134F, -1.9938F, -0.5208F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.0303F, -0.3719F, -2.9771F, -1.0768F, 0.1629F, -0.0531F));

		PartDefinition cube_r476 = leftFace.addOrReplaceChild("cube_r476", CubeListBuilder.create().texOffs(93, 105).addBox(-0.7134F, -0.9605F, -1.4257F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.0303F, -0.3719F, -2.9771F, -2.2549F, 0.1629F, -0.0531F));

		PartDefinition cube_r477 = leftFace.addOrReplaceChild("cube_r477", CubeListBuilder.create().texOffs(88, 105).addBox(-0.7134F, -1.1593F, -0.5776F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.0303F, -0.3719F, -2.9771F, -1.3386F, 0.1629F, -0.0531F));

		PartDefinition cube_r478 = leftFace.addOrReplaceChild("cube_r478", CubeListBuilder.create().texOffs(83, 105).addBox(-0.7134F, -0.681F, -0.7607F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.0303F, -0.3719F, -2.9771F, -2.124F, 0.1629F, -0.0531F));

		PartDefinition cube_r479 = leftFace.addOrReplaceChild("cube_r479", CubeListBuilder.create().texOffs(83, 92).addBox(-0.7134F, -2.2157F, -0.4779F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-0.0303F, -0.3719F, -2.9771F, -0.9023F, 0.1629F, -0.0531F));

		PartDefinition cube_r480 = leftFace.addOrReplaceChild("cube_r480", CubeListBuilder.create().texOffs(0, 93).addBox(-1.0F, -0.5F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.5476F, -2.2414F, 1.185F, -1.4425F, -0.2115F, 1.2458F));

		PartDefinition cube_r481 = leftFace.addOrReplaceChild("cube_r481", CubeListBuilder.create().texOffs(35, 106).addBox(-1.4F, -0.3F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(30, 106).addBox(-0.8F, -0.3F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.3641F, -3.01F, -1.4431F, -1.221F, 0.2608F, 0.0491F));

		PartDefinition cube_r482 = leftFace.addOrReplaceChild("cube_r482", CubeListBuilder.create().texOffs(55, 106).addBox(-0.8F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.2048F, -1.9224F, -3.3717F, -0.6374F, 0.3243F, 0.1362F));

		PartDefinition cube_r483 = leftFace.addOrReplaceChild("cube_r483", CubeListBuilder.create().texOffs(45, 106).addBox(-0.8F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.0649F, -2.2857F, -2.9151F, -0.9069F, 0.2608F, 0.0491F));

		PartDefinition cube_r484 = leftFace.addOrReplaceChild("cube_r484", CubeListBuilder.create().texOffs(106, 43).addBox(-0.8F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0836F, -2.5791F, -2.4133F, -1.0465F, 0.2608F, 0.0491F));

		PartDefinition cube_r485 = leftFace.addOrReplaceChild("cube_r485", CubeListBuilder.create().texOffs(73, 27).addBox(-1.0F, -1.0F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.4647F, -2.5035F, 0.6928F, 0.1454F, 0.16F, -1.4367F));

		PartDefinition cube_r486 = leftFace.addOrReplaceChild("cube_r486", CubeListBuilder.create().texOffs(20, 106).addBox(-1.0F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.5872F, -2.3278F, -0.284F, 1.4107F, 0.16F, -1.4367F));

		PartDefinition cube_r487 = leftFace.addOrReplaceChild("cube_r487", CubeListBuilder.create().texOffs(40, 106).addBox(-0.8F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.2347F, -2.8448F, -1.8969F, -1.0989F, 0.2608F, 0.0491F));

		PartDefinition cube_r488 = leftFace.addOrReplaceChild("cube_r488", CubeListBuilder.create().texOffs(106, 65).addBox(-0.3F, -1.5647F, -0.0569F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.2359F, -1.142F, -4.1813F, -1.6581F, -0.1571F, 0.0F));

		PartDefinition cube_r489 = leftFace.addOrReplaceChild("cube_r489", CubeListBuilder.create().texOffs(65, 106).addBox(-0.3F, -0.4061F, 0.1909F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.2359F, -1.142F, -4.1813F, -0.48F, -0.1571F, 0.0F));

		PartDefinition cube_r490 = leftFace.addOrReplaceChild("cube_r490", CubeListBuilder.create().texOffs(98, 102).addBox(-0.3F, -0.2496F, -0.1297F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.2359F, -1.142F, -4.1813F, 0.1745F, -0.1571F, 0.0F));

		PartDefinition cube_r491 = leftFace.addOrReplaceChild("cube_r491", CubeListBuilder.create().texOffs(3, 55).addBox(-1.0F, -0.025F, -1.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.3641F, -3.9077F, 1.8412F, 0.3262F, -0.0301F, -0.0468F));

		PartDefinition cube_r492 = leftFace.addOrReplaceChild("cube_r492", CubeListBuilder.create().texOffs(25, 106).addBox(-0.975F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.5668F, -2.8191F, -0.3749F, 0.9597F, -1.241F, -0.992F));

		PartDefinition cube_r493 = leftFace.addOrReplaceChild("cube_r493", CubeListBuilder.create().texOffs(21, 73).addBox(-1.0F, -0.025F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.4249F, -3.4614F, 0.5156F, 0.184F, -0.1134F, -0.0626F));

		PartDefinition cube_r494 = leftFace.addOrReplaceChild("cube_r494", CubeListBuilder.create().texOffs(92, 87).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0492F, -2.2207F, 1.2183F, -1.3329F, 0.0665F, -0.0416F));

		PartDefinition cube_r495 = leftFace.addOrReplaceChild("cube_r495", CubeListBuilder.create().texOffs(53, 68).addBox(-0.5F, -4.0F, -1.1F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.1054F, -1.1345F, 1.383F, -1.4202F, 0.0665F, -0.0416F));

		PartDefinition rightFace = head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offset(-0.6359F, 3.8361F, -8.5986F));

		PartDefinition cube_r496 = rightFace.addOrReplaceChild("cube_r496", CubeListBuilder.create().texOffs(73, 16).mirror().addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.3265F, -1.0415F, 4.2465F, 0.2562F, -0.0832F, 0.0335F));

		PartDefinition cube_r497 = rightFace.addOrReplaceChild("cube_r497", CubeListBuilder.create().texOffs(98, 90).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.0268F, -1.015F, -1.4623F, -0.4439F, 0.1159F, 0.442F));

		PartDefinition cube_r498 = rightFace.addOrReplaceChild("cube_r498", CubeListBuilder.create().texOffs(98, 79).mirror().addBox(-0.5F, 0.5F, -5.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false)
				.texOffs(47, 47).mirror().addBox(-0.6F, -0.1F, -1.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.0587F, -1.7069F, 2.5071F, 0.0729F, -0.0832F, 0.0335F));

		PartDefinition cube_r499 = rightFace.addOrReplaceChild("cube_r499", CubeListBuilder.create().texOffs(59, 15).mirror().addBox(-1.0F, -1.9F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.2115F, -2.8106F, 5.1975F, -1.685F, -0.24F, 0.0614F));

		PartDefinition cube_r500 = rightFace.addOrReplaceChild("cube_r500", CubeListBuilder.create().texOffs(15, 85).mirror().addBox(0.7F, -2.075F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.6665F, -2.5467F, 3.158F, -1.4652F, 0.2146F, -1.2465F));

		PartDefinition cube_r501 = rightFace.addOrReplaceChild("cube_r501", CubeListBuilder.create().texOffs(72, 65).mirror().addBox(0.0F, -2.0F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.6665F, -2.5467F, 3.158F, -1.4668F, 0.1278F, -1.2557F));

		PartDefinition cube_r502 = rightFace.addOrReplaceChild("cube_r502", CubeListBuilder.create().texOffs(30, 97).mirror().addBox(0.0F, -0.825F, 0.425F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-2.524F, -3.8905F, 6.2063F, -0.2851F, -0.0378F, 0.0474F));

		PartDefinition cube_r503 = rightFace.addOrReplaceChild("cube_r503", CubeListBuilder.create().texOffs(97, 28).mirror().addBox(0.0F, -0.925F, -0.575F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-2.524F, -3.8905F, 6.2063F, -1.245F, -0.0378F, 0.0474F));

		PartDefinition cube_r504 = rightFace.addOrReplaceChild("cube_r504", CubeListBuilder.create().texOffs(97, 46).mirror().addBox(0.0415F, -0.2557F, 0.2501F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-2.6581F, -3.1727F, 7.7534F, 1.7586F, 0.1801F, 0.0918F));

		PartDefinition cube_r505 = rightFace.addOrReplaceChild("cube_r505", CubeListBuilder.create().texOffs(98, 59).mirror().addBox(0.1878F, -3.0008F, -0.6358F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(15, 98).mirror().addBox(-0.2122F, -3.0008F, -0.6358F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(98, 56).mirror().addBox(0.1878F, -2.4008F, -0.6358F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(98, 0).mirror().addBox(-0.2122F, -2.4008F, -0.6358F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-2.6581F, -3.1727F, 7.7534F, -0.6372F, 0.2271F, 0.1051F));

		PartDefinition cube_r506 = rightFace.addOrReplaceChild("cube_r506", CubeListBuilder.create().texOffs(53, 98).mirror().addBox(0.1878F, -1.7887F, -1.0557F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(97, 87).mirror().addBox(-0.2122F, -1.7887F, -1.0557F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-2.6581F, -3.1727F, 7.7534F, -0.899F, 0.2271F, 0.1051F));

		PartDefinition cube_r507 = rightFace.addOrReplaceChild("cube_r507", CubeListBuilder.create().texOffs(13, 54).mirror().addBox(-1.5776F, -0.6398F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.6639F, -4.4521F, 8.5104F, -0.3665F, 0.3025F, 0.273F));

		PartDefinition cube_r508 = rightFace.addOrReplaceChild("cube_r508", CubeListBuilder.create().texOffs(44, 0).mirror().addBox(-1.0F, -1.0F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.0092F, -4.0671F, 7.5981F, -1.6416F, 1.1876F, 0.02F));

		PartDefinition cube_r509 = rightFace.addOrReplaceChild("cube_r509", CubeListBuilder.create().texOffs(53, 29).mirror().addBox(-1.4612F, -0.1449F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.6639F, -4.4521F, 8.5104F, -0.9962F, 0.2005F, 0.0239F));

		PartDefinition cube_r510 = rightFace.addOrReplaceChild("cube_r510", CubeListBuilder.create().texOffs(97, 53).mirror().addBox(-0.1585F, -1.8775F, 0.4689F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-2.6581F, -3.1727F, 7.7534F, -0.074F, 0.1801F, 0.0918F));

		PartDefinition cube_r511 = rightFace.addOrReplaceChild("cube_r511", CubeListBuilder.create().texOffs(48, 97).mirror().addBox(0.0415F, 0.0626F, 0.2814F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F)).mirror(false), PartPose.offsetAndRotation(-2.6581F, -3.1727F, 7.7534F, 1.3223F, 0.1801F, 0.0918F));

		PartDefinition cube_r512 = rightFace.addOrReplaceChild("cube_r512", CubeListBuilder.create().texOffs(35, 97).mirror().addBox(0.0415F, -0.0265F, -0.5104F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-2.6581F, -3.1727F, 7.7534F, 2.0641F, 0.1801F, 0.0918F));

		PartDefinition cube_r513 = rightFace.addOrReplaceChild("cube_r513", CubeListBuilder.create().texOffs(97, 31).mirror().addBox(0.0F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-2.6091F, -2.7027F, 6.9691F, -3.1387F, -0.0378F, 0.0474F));

		PartDefinition cube_r514 = rightFace.addOrReplaceChild("cube_r514", CubeListBuilder.create().texOffs(97, 25).mirror().addBox(0.0F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.524F, -3.8905F, 6.2063F, -1.7861F, -0.0378F, 0.0474F));

		PartDefinition cube_r515 = rightFace.addOrReplaceChild("cube_r515", CubeListBuilder.create().texOffs(25, 97).mirror().addBox(-0.5F, -0.425F, -0.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-1.9091F, -3.3079F, 6.0814F, -1.6775F, -0.5852F, 0.1246F));

		PartDefinition cube_r516 = rightFace.addOrReplaceChild("cube_r516", CubeListBuilder.create().texOffs(0, 97).mirror().addBox(-0.5F, -0.0366F, -1.089F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.8047F, -4.3262F, 5.7129F, -1.6966F, -0.8053F, 0.403F));

		PartDefinition cube_r517 = rightFace.addOrReplaceChild("cube_r517", CubeListBuilder.create().texOffs(72, 71).mirror().addBox(-0.5F, -0.2429F, -1.562F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.8047F, -4.3262F, 5.7129F, -1.1728F, -0.7804F, 0.5863F));

		PartDefinition cube_r518 = rightFace.addOrReplaceChild("cube_r518", CubeListBuilder.create().texOffs(88, 96).mirror().addBox(-0.5F, -0.162F, 0.1689F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.8047F, -4.3262F, 5.7129F, -0.6929F, -0.7804F, 0.5863F));

		PartDefinition cube_r519 = rightFace.addOrReplaceChild("cube_r519", CubeListBuilder.create().texOffs(97, 22).mirror().addBox(0.0F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-1.9512F, -3.7077F, 5.3143F, -1.372F, -0.5852F, 0.1246F));

		PartDefinition cube_r520 = rightFace.addOrReplaceChild("cube_r520", CubeListBuilder.create().texOffs(33, 89).mirror().addBox(-0.5F, -1.0F, -0.6F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.9379F, -3.1871F, 5.5195F, -1.2163F, -1.2102F, -0.223F));

		PartDefinition cube_r521 = rightFace.addOrReplaceChild("cube_r521", CubeListBuilder.create().texOffs(28, 89).mirror().addBox(-0.5F, -1.5F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.4597F, -3.147F, 5.347F, -1.0854F, -1.2102F, -0.223F));

		PartDefinition cube_r522 = rightFace.addOrReplaceChild("cube_r522", CubeListBuilder.create().texOffs(87, 88).mirror().addBox(-0.5F, -0.8F, -0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.4597F, -3.097F, 4.922F, -0.9914F, -0.5814F, 0.059F));

		PartDefinition cube_r523 = rightFace.addOrReplaceChild("cube_r523", CubeListBuilder.create().texOffs(59, 20).mirror().addBox(-0.6397F, -0.5F, -2.3782F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.9641F, -6.2754F, 6.5816F, 1.5196F, 0.3553F, -1.2805F));

		PartDefinition cube_r524 = rightFace.addOrReplaceChild("cube_r524", CubeListBuilder.create().texOffs(103, 91).mirror().addBox(-0.2F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(103, 88).mirror().addBox(-0.2F, -0.1F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(103, 79).mirror().addBox(-0.2F, 0.5F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.9641F, -6.2754F, 6.5816F, 1.9024F, 0.1396F, 0.0524F));

		PartDefinition cube_r525 = rightFace.addOrReplaceChild("cube_r525", CubeListBuilder.create().texOffs(78, 92).mirror().addBox(-0.8F, -0.2F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.0014F, -6.9629F, 8.855F, -0.1507F, -0.0224F, -1.2507F));

		PartDefinition cube_r526 = rightFace.addOrReplaceChild("cube_r526", CubeListBuilder.create().texOffs(33, 27).mirror().addBox(-0.2F, -0.8F, -2.8F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.7744F, -6.2332F, 10.1506F, 1.0354F, -0.1782F, 0.2074F));

		PartDefinition cube_r527 = rightFace.addOrReplaceChild("cube_r527", CubeListBuilder.create().texOffs(104, 40).mirror().addBox(-0.2F, -0.2F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.6218F, -6.5571F, 9.5845F, 0.5233F, -0.1555F, 0.1933F));

		PartDefinition cube_r528 = rightFace.addOrReplaceChild("cube_r528", CubeListBuilder.create().texOffs(102, 46).mirror().addBox(-0.15F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.0301F, -6.32F, 10.0611F, 0.8836F, -0.208F, 0.4893F));

		PartDefinition cube_r529 = rightFace.addOrReplaceChild("cube_r529", CubeListBuilder.create().texOffs(104, 37).mirror().addBox(-0.2F, -0.2F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.6218F, -6.5571F, 9.5845F, 0.4045F, -0.374F, 0.6374F));

		PartDefinition cube_r530 = rightFace.addOrReplaceChild("cube_r530", CubeListBuilder.create().texOffs(104, 34).mirror().addBox(-0.7967F, -0.2261F, -0.8361F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.0833F, -6.9376F, 9.4898F, 0.9596F, -0.1555F, 0.1933F));

		PartDefinition cube_r531 = rightFace.addOrReplaceChild("cube_r531", CubeListBuilder.create().texOffs(104, 15).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.2981F, -6.9785F, 8.8968F, -0.0611F, 0.1396F, 0.0524F));

		PartDefinition cube_r532 = rightFace.addOrReplaceChild("cube_r532", CubeListBuilder.create().texOffs(14, 73).mirror().addBox(-0.8F, -0.8F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.0887F, -6.8735F, 8.2682F, -1.667F, 0.1867F, -1.2767F));

		PartDefinition cube_r533 = rightFace.addOrReplaceChild("cube_r533", CubeListBuilder.create().texOffs(15, 104).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.3853F, -6.8891F, 8.3099F, -1.4137F, 0.1396F, 0.0524F));

		PartDefinition cube_r534 = rightFace.addOrReplaceChild("cube_r534", CubeListBuilder.create().texOffs(32, 59).mirror().addBox(-0.8F, -1.8F, -0.8F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.1778F, -6.658F, 7.7154F, 3.0977F, 0.3969F, -1.292F));

		PartDefinition cube_r535 = rightFace.addOrReplaceChild("cube_r535", CubeListBuilder.create().texOffs(103, 103).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4744F, -6.6735F, 7.7571F, -2.7663F, 0.1396F, 0.0524F));

		PartDefinition cube_r536 = rightFace.addOrReplaceChild("cube_r536", CubeListBuilder.create().texOffs(103, 94).mirror().addBox(-1.2F, -0.2F, -0.05F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(78, 103).mirror().addBox(-1.2F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.0359F, -6.2023F, 5.9861F, 0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r537 = rightFace.addOrReplaceChild("cube_r537", CubeListBuilder.create().texOffs(103, 97).mirror().addBox(-0.8F, -0.2F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.3641F, -6.2388F, 6.2839F, 0.0369F, 0.1165F, -1.2632F));

		PartDefinition cube_r538 = rightFace.addOrReplaceChild("cube_r538", CubeListBuilder.create().texOffs(85, 20).mirror().addBox(-0.6F, -1.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.1167F, -4.8956F, 4.4186F, -0.9867F, -0.0788F, -0.0194F));

		PartDefinition cube_r539 = rightFace.addOrReplaceChild("cube_r539", CubeListBuilder.create().texOffs(73, 12).mirror().addBox(-0.2F, -0.5F, -0.05F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.6609F, -5.7497F, 5.1407F, -1.4325F, -0.3692F, 0.0761F));

		PartDefinition cube_r540 = rightFace.addOrReplaceChild("cube_r540", CubeListBuilder.create().texOffs(7, 73).mirror().addBox(-0.2F, -0.2F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.6609F, -5.7497F, 5.1407F, -1.1707F, -0.3692F, 0.0761F));

		PartDefinition cube_r541 = rightFace.addOrReplaceChild("cube_r541", CubeListBuilder.create().texOffs(0, 73).mirror().addBox(-0.2F, 0.8F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.8599F, -5.9572F, 5.4484F, -1.0446F, -0.4738F, 0.0432F));

		PartDefinition cube_r542 = rightFace.addOrReplaceChild("cube_r542", CubeListBuilder.create().texOffs(73, 92).mirror().addBox(-0.2F, -0.2F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.8599F, -5.9572F, 5.4484F, -0.9504F, -0.3311F, -0.1957F));

		PartDefinition cube_r543 = rightFace.addOrReplaceChild("cube_r543", CubeListBuilder.create().texOffs(103, 100).mirror().addBox(-0.8F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.3732F, -6.2455F, 6.0809F, -1.2575F, 0.3423F, -1.2051F));

		PartDefinition cube_r544 = rightFace.addOrReplaceChild("cube_r544", CubeListBuilder.create().texOffs(73, 103).mirror().addBox(-0.2F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.9641F, -6.2023F, 5.9861F, -1.1374F, -0.1587F, -0.073F));

		PartDefinition cube_r545 = rightFace.addOrReplaceChild("cube_r545", CubeListBuilder.create().texOffs(38, 89).mirror().addBox(0.0F, -1.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.7123F, -3.7824F, 4.4567F, -0.9637F, -0.0172F, -1.1557F));

		PartDefinition cube_r546 = rightFace.addOrReplaceChild("cube_r546", CubeListBuilder.create().texOffs(82, 88).mirror().addBox(-0.5F, -0.9F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.4597F, -3.097F, 4.922F, -1.3841F, -0.5814F, 0.059F));

		PartDefinition cube_r547 = rightFace.addOrReplaceChild("cube_r547", CubeListBuilder.create().texOffs(8, 105).mirror().addBox(-0.2866F, -2.0456F, 0.0701F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.0303F, -0.3719F, -2.9771F, -0.4659F, -0.1629F, 0.0531F));

		PartDefinition cube_r548 = rightFace.addOrReplaceChild("cube_r548", CubeListBuilder.create().texOffs(106, 71).mirror().addBox(-0.5006F, -0.8343F, -0.3661F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(70, 106).mirror().addBox(-0.5006F, -0.8343F, -0.9661F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(50, 104).mirror().addBox(-0.5006F, -0.2343F, -0.9661F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.0357F, -1.8909F, -1.2209F, 0.021F, -0.2499F, -0.0443F));

		PartDefinition cube_r549 = rightFace.addOrReplaceChild("cube_r549", CubeListBuilder.create().texOffs(88, 92).mirror().addBox(-0.2866F, -3.243F, -1.3128F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.0303F, -0.3719F, -2.9771F, -1.5568F, -0.1629F, 0.0531F));

		PartDefinition cube_r550 = rightFace.addOrReplaceChild("cube_r550", CubeListBuilder.create().texOffs(3, 106).mirror().addBox(-0.4756F, -0.6273F, -0.2201F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.0357F, -1.8909F, -1.2209F, -1.5498F, -0.2499F, -0.0443F));

		PartDefinition cube_r551 = rightFace.addOrReplaceChild("cube_r551", CubeListBuilder.create().texOffs(98, 105).mirror().addBox(-0.2866F, -1.9938F, -0.5208F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.0303F, -0.3719F, -2.9771F, -1.0768F, -0.1629F, 0.0531F));

		PartDefinition cube_r552 = rightFace.addOrReplaceChild("cube_r552", CubeListBuilder.create().texOffs(93, 105).mirror().addBox(-0.2866F, -0.9605F, -1.4257F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.0303F, -0.3719F, -2.9771F, -2.2549F, -0.1629F, 0.0531F));

		PartDefinition cube_r553 = rightFace.addOrReplaceChild("cube_r553", CubeListBuilder.create().texOffs(88, 105).mirror().addBox(-0.2866F, -1.1593F, -0.5776F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.0303F, -0.3719F, -2.9771F, -1.3386F, -0.1629F, 0.0531F));

		PartDefinition cube_r554 = rightFace.addOrReplaceChild("cube_r554", CubeListBuilder.create().texOffs(83, 105).mirror().addBox(-0.2866F, -0.681F, -0.7607F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.0303F, -0.3719F, -2.9771F, -2.124F, -0.1629F, 0.0531F));

		PartDefinition cube_r555 = rightFace.addOrReplaceChild("cube_r555", CubeListBuilder.create().texOffs(83, 92).mirror().addBox(-0.2866F, -2.2157F, -0.4779F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(0.0303F, -0.3719F, -2.9771F, -0.9023F, -0.1629F, 0.0531F));

		PartDefinition cube_r556 = rightFace.addOrReplaceChild("cube_r556", CubeListBuilder.create().texOffs(0, 93).mirror().addBox(0.0F, -0.5F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.5476F, -2.2414F, 1.185F, -1.4425F, 0.2115F, -1.2458F));

		PartDefinition cube_r557 = rightFace.addOrReplaceChild("cube_r557", CubeListBuilder.create().texOffs(35, 106).mirror().addBox(0.4F, -0.3F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(30, 106).mirror().addBox(-0.2F, -0.3F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.3641F, -3.01F, -1.4431F, -1.221F, -0.2608F, -0.0491F));

		PartDefinition cube_r558 = rightFace.addOrReplaceChild("cube_r558", CubeListBuilder.create().texOffs(55, 106).mirror().addBox(-0.2F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.2048F, -1.9224F, -3.3717F, -0.6374F, -0.3243F, -0.1362F));

		PartDefinition cube_r559 = rightFace.addOrReplaceChild("cube_r559", CubeListBuilder.create().texOffs(45, 106).mirror().addBox(-0.2F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.0649F, -2.2857F, -2.9151F, -0.9069F, -0.2608F, -0.0491F));

		PartDefinition cube_r560 = rightFace.addOrReplaceChild("cube_r560", CubeListBuilder.create().texOffs(106, 43).mirror().addBox(-0.2F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.0836F, -2.5791F, -2.4133F, -1.0465F, -0.2608F, -0.0491F));

		PartDefinition cube_r561 = rightFace.addOrReplaceChild("cube_r561", CubeListBuilder.create().texOffs(73, 27).mirror().addBox(0.0F, -1.0F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4647F, -2.5035F, 0.6928F, 0.1454F, -0.16F, 1.4367F));

		PartDefinition cube_r562 = rightFace.addOrReplaceChild("cube_r562", CubeListBuilder.create().texOffs(20, 106).mirror().addBox(0.0F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.5872F, -2.3278F, -0.284F, 1.4107F, -0.16F, 1.4367F));

		PartDefinition cube_r563 = rightFace.addOrReplaceChild("cube_r563", CubeListBuilder.create().texOffs(40, 106).mirror().addBox(-0.2F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.2347F, -2.8448F, -1.8969F, -1.0989F, -0.2608F, -0.0491F));

		PartDefinition cube_r564 = rightFace.addOrReplaceChild("cube_r564", CubeListBuilder.create().texOffs(106, 65).mirror().addBox(-0.7F, -1.5647F, -0.0569F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.2359F, -1.142F, -4.1813F, -1.6581F, 0.1571F, 0.0F));

		PartDefinition cube_r565 = rightFace.addOrReplaceChild("cube_r565", CubeListBuilder.create().texOffs(65, 106).mirror().addBox(-0.7F, -0.4061F, 0.1909F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.2359F, -1.142F, -4.1813F, -0.48F, 0.1571F, 0.0F));

		PartDefinition cube_r566 = rightFace.addOrReplaceChild("cube_r566", CubeListBuilder.create().texOffs(98, 102).mirror().addBox(-0.7F, -0.2496F, -0.1297F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.2359F, -1.142F, -4.1813F, 0.1745F, 0.1571F, 0.0F));

		PartDefinition cube_r567 = rightFace.addOrReplaceChild("cube_r567", CubeListBuilder.create().texOffs(3, 55).mirror().addBox(0.0F, -0.025F, -1.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.3641F, -3.9077F, 1.8412F, 0.3262F, 0.0301F, 0.0468F));

		PartDefinition cube_r568 = rightFace.addOrReplaceChild("cube_r568", CubeListBuilder.create().texOffs(25, 106).mirror().addBox(-0.025F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.5668F, -2.8191F, -0.3749F, 0.9597F, 1.241F, 0.992F));

		PartDefinition cube_r569 = rightFace.addOrReplaceChild("cube_r569", CubeListBuilder.create().texOffs(21, 73).mirror().addBox(0.0F, -0.025F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4249F, -3.4614F, 0.5156F, 0.184F, 0.1134F, 0.0626F));

		PartDefinition cube_r570 = rightFace.addOrReplaceChild("cube_r570", CubeListBuilder.create().texOffs(92, 87).mirror().addBox(-0.5F, -0.5F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.0492F, -2.2207F, 1.2183F, -1.3329F, -0.0665F, 0.0416F));

		PartDefinition cube_r571 = rightFace.addOrReplaceChild("cube_r571", CubeListBuilder.create().texOffs(53, 68).mirror().addBox(-0.5F, -4.0F, -1.1F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.1054F, -1.1345F, 1.383F, -1.4202F, -0.0665F, 0.0416F));

		PartDefinition tusk = head.addOrReplaceChild("tusk", CubeListBuilder.create(), PartPose.offsetAndRotation(2.4442F, 2.4203F, -7.9879F, -2.0277F, -0.2011F, -0.8173F));

		PartDefinition cube_r572 = tusk.addOrReplaceChild("cube_r572", CubeListBuilder.create().texOffs(80, 12).addBox(-0.8577F, -0.023F, -2.0603F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(3.2008F, -1.5392F, -0.7716F, -0.0731F, -0.3221F, -0.2535F));

		PartDefinition cube_r573 = tusk.addOrReplaceChild("cube_r573", CubeListBuilder.create().texOffs(77, 79).addBox(-0.5844F, -0.5185F, -0.7559F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(3.4051F, -1.2861F, -2.0876F, 0.1111F, -0.2712F, -0.3075F));

		PartDefinition cube_r574 = tusk.addOrReplaceChild("cube_r574", CubeListBuilder.create().texOffs(111, 73).addBox(-0.482F, -0.5185F, -0.8142F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(111, 67).addBox(-0.482F, -0.5185F, -0.2142F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(3.4051F, -1.2861F, -2.0876F, 0.1075F, -0.0977F, -0.2881F));

		PartDefinition cube_r575 = tusk.addOrReplaceChild("cube_r575", CubeListBuilder.create().texOffs(95, 111).addBox(-0.8F, -0.5F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(3.6416F, -1.4331F, -4.4538F, -0.1759F, -1.1637F, -0.1149F));

		PartDefinition cube_r576 = tusk.addOrReplaceChild("cube_r576", CubeListBuilder.create().texOffs(90, 111).addBox(-0.8F, -0.5F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(3.8212F, -1.4428F, -3.8814F, -0.2332F, -1.2663F, -0.0538F));

		PartDefinition cube_r577 = tusk.addOrReplaceChild("cube_r577", CubeListBuilder.create().texOffs(85, 111).addBox(-0.2565F, -0.023F, -3.289F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F))
				.texOffs(80, 111).addBox(-0.2565F, -0.023F, -2.689F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(3.2008F, -1.5392F, -0.7716F, -0.0693F, -0.0087F, -0.276F));

		PartDefinition cube_r578 = tusk.addOrReplaceChild("cube_r578", CubeListBuilder.create().texOffs(111, 70).addBox(-0.5247F, -0.023F, -2.1463F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(111, 64).addBox(-0.5247F, -0.023F, -1.5463F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(3.2008F, -1.5392F, -0.7716F, -0.0701F, -0.148F, -0.2663F));

		PartDefinition cube_r579 = tusk.addOrReplaceChild("cube_r579", CubeListBuilder.create().texOffs(111, 61).addBox(-0.1055F, -0.123F, -0.8618F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(3.2008F, -1.5392F, -0.7716F, -0.1571F, 1.1121F, -0.4177F));

		PartDefinition cube_r580 = tusk.addOrReplaceChild("cube_r580", CubeListBuilder.create().texOffs(112, 27).addBox(-1.0884F, -0.103F, 2.0114F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.7508F, -0.5392F, 0.6784F, -2.8773F, 0.7343F, 3.0396F));

		PartDefinition cube_r581 = tusk.addOrReplaceChild("cube_r581", CubeListBuilder.create().texOffs(112, 21).addBox(-2.3223F, -0.103F, -0.8044F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.7508F, -0.5392F, 0.6784F, -2.8911F, -0.6725F, 2.7021F));

		PartDefinition cube_r582 = tusk.addOrReplaceChild("cube_r582", CubeListBuilder.create().texOffs(112, 24).addBox(-0.7246F, -0.103F, -1.6775F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.7508F, -0.5392F, 0.6784F, -0.5365F, -1.1816F, 0.2215F));

		PartDefinition cube_r583 = tusk.addOrReplaceChild("cube_r583", CubeListBuilder.create().texOffs(108, 109).addBox(-0.0638F, -0.134F, -2.1659F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F))
				.texOffs(53, 80).addBox(-0.0638F, -0.134F, -1.7659F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.889F, -0.5744F, 0.6047F, -0.3242F, 1.0847F, -0.7229F));

		PartDefinition cube_r584 = tusk.addOrReplaceChild("cube_r584", CubeListBuilder.create().texOffs(44, 82).addBox(-0.398F, -3.2002F, -0.1F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.009F))
				.texOffs(82, 34).addBox(-0.398F, -3.2002F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.5258F, 0.5907F, -1.3436F, 1.4408F, -0.6481F, -0.7854F));

		PartDefinition cube_r585 = tusk.addOrReplaceChild("cube_r585", CubeListBuilder.create().texOffs(20, 88).addBox(-0.298F, -1.3002F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.5258F, 0.5907F, -1.3436F, 1.4664F, -0.1279F, -0.8508F));

		PartDefinition cube_r586 = tusk.addOrReplaceChild("cube_r586", CubeListBuilder.create().texOffs(62, 88).addBox(-0.8611F, -2.0775F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.5258F, 0.5907F, -1.3436F, -0.7104F, 1.434F, 3.1331F));

		PartDefinition cube_r587 = tusk.addOrReplaceChild("cube_r587", CubeListBuilder.create().texOffs(5, 88).addBox(-0.8611F, -0.9775F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.5258F, 0.5907F, -1.3436F, 1.4245F, 0.7823F, -0.9677F));

		PartDefinition cube_r588 = tusk.addOrReplaceChild("cube_r588", CubeListBuilder.create().texOffs(87, 35).addBox(-1.1693F, -0.9268F, -0.4779F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.702F, 0.0865F, -1.2947F, 0.9552F, 0.6474F, -1.2631F));

		PartDefinition cube_r589 = tusk.addOrReplaceChild("cube_r589", CubeListBuilder.create().texOffs(28, 93).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.4828F, 0.1642F, -1.9625F, 1.0862F, -0.15F, -0.7814F));

		PartDefinition cube_r590 = tusk.addOrReplaceChild("cube_r590", CubeListBuilder.create().texOffs(28, 112).addBox(-0.4762F, -0.134F, -1.7503F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.889F, -0.5744F, 0.6047F, -0.3001F, 1.0432F, -0.6953F));

		PartDefinition cube_r591 = tusk.addOrReplaceChild("cube_r591", CubeListBuilder.create().texOffs(43, 112).addBox(-1.024F, -0.134F, -0.7969F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.889F, -0.5744F, 0.6047F, -0.1525F, -0.2003F, -0.4036F));

		PartDefinition cube_r592 = tusk.addOrReplaceChild("cube_r592", CubeListBuilder.create().texOffs(112, 45).addBox(-0.897F, -0.103F, -0.897F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.7508F, -0.5392F, 0.6784F, -1.0236F, -1.3417F, 0.7303F));

		PartDefinition cube_r593 = tusk.addOrReplaceChild("cube_r593", CubeListBuilder.create().texOffs(38, 112).addBox(-1.0848F, -0.103F, -0.9983F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.7508F, -0.5392F, 0.6784F, -1.666F, -1.3747F, 1.3864F));

		PartDefinition tusk2 = head.addOrReplaceChild("tusk2", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.4442F, 2.4203F, -7.9879F, -2.0277F, 0.2011F, 0.8173F));

		PartDefinition cube_r594 = tusk2.addOrReplaceChild("cube_r594", CubeListBuilder.create().texOffs(80, 12).mirror().addBox(-0.1423F, -0.023F, -2.0603F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-3.2008F, -1.5392F, -0.7716F, -0.0731F, 0.3221F, 0.2535F));

		PartDefinition cube_r595 = tusk2.addOrReplaceChild("cube_r595", CubeListBuilder.create().texOffs(77, 79).mirror().addBox(-0.4156F, -0.5185F, -0.7559F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-3.4051F, -1.2861F, -2.0876F, 0.1111F, 0.2712F, 0.3075F));

		PartDefinition cube_r596 = tusk2.addOrReplaceChild("cube_r596", CubeListBuilder.create().texOffs(111, 73).mirror().addBox(-0.518F, -0.5185F, -0.8142F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(111, 67).mirror().addBox(-0.518F, -0.5185F, -0.2142F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-3.4051F, -1.2861F, -2.0876F, 0.1075F, 0.0977F, 0.2881F));

		PartDefinition cube_r597 = tusk2.addOrReplaceChild("cube_r597", CubeListBuilder.create().texOffs(95, 111).mirror().addBox(-0.2F, -0.5F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-3.6416F, -1.4331F, -4.4538F, -0.1759F, 1.1637F, 0.1149F));

		PartDefinition cube_r598 = tusk2.addOrReplaceChild("cube_r598", CubeListBuilder.create().texOffs(90, 111).mirror().addBox(-0.2F, -0.5F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-3.8212F, -1.4428F, -3.8814F, -0.2332F, 1.2663F, 0.0538F));

		PartDefinition cube_r599 = tusk2.addOrReplaceChild("cube_r599", CubeListBuilder.create().texOffs(85, 111).mirror().addBox(-0.7435F, -0.023F, -3.289F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(80, 111).mirror().addBox(-0.7435F, -0.023F, -2.689F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-3.2008F, -1.5392F, -0.7716F, -0.0693F, 0.0087F, 0.276F));

		PartDefinition cube_r600 = tusk2.addOrReplaceChild("cube_r600", CubeListBuilder.create().texOffs(111, 70).mirror().addBox(-0.4753F, -0.023F, -2.1463F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(111, 64).mirror().addBox(-0.4753F, -0.023F, -1.5463F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-3.2008F, -1.5392F, -0.7716F, -0.0701F, 0.148F, 0.2663F));

		PartDefinition cube_r601 = tusk2.addOrReplaceChild("cube_r601", CubeListBuilder.create().texOffs(111, 61).mirror().addBox(-0.8945F, -0.123F, -0.8618F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-3.2008F, -1.5392F, -0.7716F, -0.1571F, -1.1121F, 0.4177F));

		PartDefinition cube_r602 = tusk2.addOrReplaceChild("cube_r602", CubeListBuilder.create().texOffs(112, 27).mirror().addBox(0.0884F, -0.103F, 2.0114F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.7508F, -0.5392F, 0.6784F, -2.8773F, -0.7343F, -3.0396F));

		PartDefinition cube_r603 = tusk2.addOrReplaceChild("cube_r603", CubeListBuilder.create().texOffs(112, 21).mirror().addBox(1.3223F, -0.103F, -0.8044F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.7508F, -0.5392F, 0.6784F, -2.8911F, 0.6725F, -2.7021F));

		PartDefinition cube_r604 = tusk2.addOrReplaceChild("cube_r604", CubeListBuilder.create().texOffs(112, 24).mirror().addBox(-0.2754F, -0.103F, -1.6775F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.7508F, -0.5392F, 0.6784F, -0.5365F, 1.1816F, -0.2215F));

		PartDefinition cube_r605 = tusk2.addOrReplaceChild("cube_r605", CubeListBuilder.create().texOffs(108, 109).mirror().addBox(-0.9362F, -0.134F, -2.1659F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)).mirror(false)
				.texOffs(53, 80).mirror().addBox(-0.9362F, -0.134F, -1.7659F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.889F, -0.5744F, 0.6047F, -0.3242F, -1.0847F, 0.7229F));

		PartDefinition cube_r606 = tusk2.addOrReplaceChild("cube_r606", CubeListBuilder.create().texOffs(44, 82).mirror().addBox(-0.602F, -3.2002F, -0.1F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false)
				.texOffs(82, 34).mirror().addBox(-0.602F, -3.2002F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.5258F, 0.5907F, -1.3436F, 1.4408F, 0.6481F, 0.7854F));

		PartDefinition cube_r607 = tusk2.addOrReplaceChild("cube_r607", CubeListBuilder.create().texOffs(20, 88).mirror().addBox(-0.702F, -1.3002F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.5258F, 0.5907F, -1.3436F, 1.4664F, 0.1279F, 0.8508F));

		PartDefinition cube_r608 = tusk2.addOrReplaceChild("cube_r608", CubeListBuilder.create().texOffs(62, 88).mirror().addBox(-0.1389F, -2.0775F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.5258F, 0.5907F, -1.3436F, -0.7104F, -1.434F, -3.1331F));

		PartDefinition cube_r609 = tusk2.addOrReplaceChild("cube_r609", CubeListBuilder.create().texOffs(5, 88).mirror().addBox(-0.1389F, -0.9775F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.5258F, 0.5907F, -1.3436F, 1.4245F, -0.7823F, 0.9677F));

		PartDefinition cube_r610 = tusk2.addOrReplaceChild("cube_r610", CubeListBuilder.create().texOffs(87, 35).mirror().addBox(0.1693F, -0.9268F, -0.4779F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.702F, 0.0865F, -1.2947F, 0.9552F, -0.6474F, 1.2631F));

		PartDefinition cube_r611 = tusk2.addOrReplaceChild("cube_r611", CubeListBuilder.create().texOffs(28, 93).mirror().addBox(-0.5F, -0.5F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.4828F, 0.1642F, -1.9625F, 1.0862F, 0.15F, 0.7814F));

		PartDefinition cube_r612 = tusk2.addOrReplaceChild("cube_r612", CubeListBuilder.create().texOffs(28, 112).mirror().addBox(-0.5238F, -0.134F, -1.7503F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.889F, -0.5744F, 0.6047F, -0.3001F, -1.0432F, 0.6953F));

		PartDefinition cube_r613 = tusk2.addOrReplaceChild("cube_r613", CubeListBuilder.create().texOffs(43, 112).mirror().addBox(0.024F, -0.134F, -0.7969F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(-0.889F, -0.5744F, 0.6047F, -0.1525F, 0.2003F, 0.4036F));

		PartDefinition cube_r614 = tusk2.addOrReplaceChild("cube_r614", CubeListBuilder.create().texOffs(112, 45).mirror().addBox(-0.103F, -0.103F, -0.897F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.7508F, -0.5392F, 0.6784F, -1.0236F, 1.3417F, -0.7303F));

		PartDefinition cube_r615 = tusk2.addOrReplaceChild("cube_r615", CubeListBuilder.create().texOffs(38, 112).mirror().addBox(0.0848F, -0.103F, -0.9983F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(-0.7508F, -0.5392F, 0.6784F, -1.666F, 1.3747F, -1.3864F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create(), PartPose.offsetAndRotation(1.4465F, 0.2123F, -0.2396F, -0.0392F, 0.0F, 0.0F));

		PartDefinition cube_r616 = jaw.addOrReplaceChild("cube_r616", CubeListBuilder.create().texOffs(6, 49).mirror().addBox(0.1889F, -0.0138F, 1.4157F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-3.8534F, 0.9666F, -1.2842F, -0.9333F, -0.453F, 0.0039F));

		PartDefinition cube_r617 = jaw.addOrReplaceChild("cube_r617", CubeListBuilder.create().texOffs(5, 83).mirror().addBox(0.188F, -0.3793F, 2.5744F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-3.8534F, 0.9666F, -1.2842F, -1.0467F, -0.453F, 0.0039F));

		PartDefinition cube_r618 = jaw.addOrReplaceChild("cube_r618", CubeListBuilder.create().texOffs(102, 28).mirror().addBox(0.188F, 1.5063F, 1.7986F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false)
				.texOffs(102, 82).mirror().addBox(0.188F, 1.3063F, 1.7986F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-3.8534F, 0.9666F, -1.2842F, -0.1828F, -0.453F, 0.0039F));

		PartDefinition cube_r619 = jaw.addOrReplaceChild("cube_r619", CubeListBuilder.create().texOffs(27, 49).mirror().addBox(0.2013F, -1.4985F, 1.0405F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-3.8534F, 0.9666F, -1.2842F, -1.5703F, -0.453F, 0.0039F));

		PartDefinition cube_r620 = jaw.addOrReplaceChild("cube_r620", CubeListBuilder.create().texOffs(58, 68).mirror().addBox(0.2013F, 0.3409F, -1.2406F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-3.8534F, 0.9666F, -1.2842F, -0.2177F, -0.453F, 0.0039F));

		PartDefinition cube_r621 = jaw.addOrReplaceChild("cube_r621", CubeListBuilder.create().texOffs(27, 44).mirror().addBox(0.2013F, -0.3251F, -1.2449F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-3.8534F, 0.9666F, -1.2842F, 0.3059F, -0.453F, 0.0039F));

		PartDefinition cube_r622 = jaw.addOrReplaceChild("cube_r622", CubeListBuilder.create().texOffs(0, 60).mirror().addBox(0.188F, -2.2032F, 0.1957F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-3.8534F, 0.9666F, -1.2842F, -1.4045F, -0.453F, 0.0039F));

		PartDefinition cube_r623 = jaw.addOrReplaceChild("cube_r623", CubeListBuilder.create().texOffs(73, 31).mirror().addBox(0.188F, -0.5416F, -2.1483F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-3.8534F, 0.9666F, -1.2842F, -2.8444F, -0.453F, 0.0039F));

		PartDefinition cube_r624 = jaw.addOrReplaceChild("cube_r624", CubeListBuilder.create().texOffs(102, 53).mirror().addBox(0.2013F, -1.1375F, -0.6013F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-3.8534F, 0.9666F, -1.2842F, 1.1349F, -0.453F, 0.0039F));

		PartDefinition cube_r625 = jaw.addOrReplaceChild("cube_r625", CubeListBuilder.create().texOffs(39, 66).mirror().addBox(0.8023F, 2.5677F, 1.4897F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false)
				.texOffs(102, 9).mirror().addBox(0.8023F, 5.3751F, 2.2441F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(10, 91).mirror().addBox(0.8023F, 3.5677F, 1.4897F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-3.8534F, 0.9666F, -1.2842F, -1.0002F, -0.2762F, 0.1312F));

		PartDefinition cube_r626 = jaw.addOrReplaceChild("cube_r626", CubeListBuilder.create().texOffs(102, 6).mirror().addBox(0.8023F, 3.25F, 2.7874F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-3.8534F, 0.9666F, -1.2842F, -1.0875F, -0.2762F, 0.1312F));

		PartDefinition cube_r627 = jaw.addOrReplaceChild("cube_r627", CubeListBuilder.create().texOffs(73, 100).mirror().addBox(0.8023F, 3.1434F, -4.9037F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-3.8534F, 0.9666F, -1.2842F, 0.396F, -0.2762F, 0.1312F));

		PartDefinition cube_r628 = jaw.addOrReplaceChild("cube_r628", CubeListBuilder.create().texOffs(10, 102).mirror().addBox(0.8217F, 5.9009F, 2.5272F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-3.8534F, 0.9666F, -1.2842F, -0.9933F, -0.1457F, 0.0422F));

		PartDefinition cube_r629 = jaw.addOrReplaceChild("cube_r629", CubeListBuilder.create().texOffs(101, 62).mirror().addBox(0.8217F, 5.1131F, -5.7637F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-3.8534F, 0.9666F, -1.2842F, 0.1411F, -0.1457F, 0.0422F));

		PartDefinition cube_r630 = jaw.addOrReplaceChild("cube_r630", CubeListBuilder.create().texOffs(48, 110).mirror().addBox(0.8217F, -6.8568F, 5.9155F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-3.8534F, 0.9666F, -1.2842F, -3.1314F, -0.1457F, 0.0422F));

		PartDefinition cube_r631 = jaw.addOrReplaceChild("cube_r631", CubeListBuilder.create().texOffs(102, 12).mirror().addBox(0.8217F, -6.209F, -6.5922F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-3.8534F, 0.9666F, -1.2842F, 1.6247F, -0.1457F, 0.0422F));

		PartDefinition cube_r632 = jaw.addOrReplaceChild("cube_r632", CubeListBuilder.create().texOffs(101, 65).mirror().addBox(0.8023F, 4.5452F, 2.3895F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-3.8534F, 0.9666F, -1.2842F, -1.1748F, -0.2762F, 0.1312F));

		PartDefinition cube_r633 = jaw.addOrReplaceChild("cube_r633", CubeListBuilder.create().texOffs(101, 68).mirror().addBox(0.8217F, -3.7333F, 5.791F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-3.8534F, 0.9666F, -1.2842F, -2.695F, -0.1457F, 0.0422F));

		PartDefinition cube_r634 = jaw.addOrReplaceChild("cube_r634", CubeListBuilder.create().texOffs(101, 71).mirror().addBox(0.8217F, -1.1406F, 5.9406F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-3.8534F, 0.9666F, -1.2842F, -2.3023F, -0.1457F, 0.0422F));

		PartDefinition cube_r635 = jaw.addOrReplaceChild("cube_r635", CubeListBuilder.create().texOffs(112, 18).mirror().addBox(0.8217F, -5.8135F, 5.0575F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-3.8534F, 0.9666F, -1.2842F, -3.0441F, -0.1457F, 0.0422F));

		PartDefinition cube_r636 = jaw.addOrReplaceChild("cube_r636", CubeListBuilder.create().texOffs(77, 88).mirror().addBox(0.8217F, -9.2002F, -3.8321F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-3.8534F, 0.9666F, -1.2842F, 1.965F, -0.1457F, 0.0422F));

		PartDefinition cube_r637 = jaw.addOrReplaceChild("cube_r637", CubeListBuilder.create().texOffs(68, 29).mirror().addBox(0.8023F, 2.0032F, 0.9658F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-3.8534F, 0.9666F, -1.2842F, -1.0439F, -0.2762F, 0.1312F));

		PartDefinition cube_r638 = jaw.addOrReplaceChild("cube_r638", CubeListBuilder.create().texOffs(102, 19).mirror().addBox(0.6217F, 4.9691F, 7.6313F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(102, 22).mirror().addBox(0.6217F, 4.6691F, 7.1313F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-3.8534F, 0.9666F, -1.2842F, -1.8224F, -0.1457F, 0.0422F));

		PartDefinition cube_r639 = jaw.addOrReplaceChild("cube_r639", CubeListBuilder.create().texOffs(112, 52).mirror().addBox(0.0848F, -0.103F, -0.9983F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(-2.9672F, 7.2843F, -6.9177F, -1.2826F, -0.2695F, -1.5151F));

		PartDefinition cube_r640 = jaw.addOrReplaceChild("cube_r640", CubeListBuilder.create().texOffs(53, 112).mirror().addBox(-0.103F, -0.103F, -0.897F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-2.9672F, 7.2843F, -6.9177F, -1.3225F, -0.3066F, -1.3747F));

		PartDefinition cube_r641 = jaw.addOrReplaceChild("cube_r641", CubeListBuilder.create().texOffs(23, 112).mirror().addBox(-0.2754F, -0.103F, -1.6775F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-2.9672F, 7.2843F, -6.9177F, -1.3958F, -0.3526F, -1.1492F));

		PartDefinition cube_r642 = jaw.addOrReplaceChild("cube_r642", CubeListBuilder.create().texOffs(33, 112).mirror().addBox(1.3223F, -0.103F, -0.8044F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(-2.9672F, 7.2843F, -6.9177F, -1.1803F, 0.0354F, -2.3327F));

		PartDefinition cube_r643 = jaw.addOrReplaceChild("cube_r643", CubeListBuilder.create().texOffs(112, 30).mirror().addBox(0.0884F, -0.103F, 2.0114F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-2.9672F, 7.2843F, -6.9177F, -1.5551F, 0.3917F, 2.5067F));

		PartDefinition cube_r644 = jaw.addOrReplaceChild("cube_r644", CubeListBuilder.create().texOffs(0, 112).mirror().addBox(-0.8945F, -0.123F, -0.8618F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-5.3642F, 5.4784F, -7.2304F, -1.8892F, 0.0177F, 1.2456F));

		PartDefinition cube_r645 = jaw.addOrReplaceChild("cube_r645", CubeListBuilder.create().texOffs(112, 12).mirror().addBox(-0.4753F, -0.023F, -1.5463F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(18, 112).mirror().addBox(-0.4753F, -0.023F, -2.1462F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-5.3642F, 5.4784F, -7.2304F, -1.6872F, -0.2975F, 0.0005F));

		PartDefinition cube_r646 = jaw.addOrReplaceChild("cube_r646", CubeListBuilder.create().texOffs(112, 6).mirror().addBox(-0.518F, -0.5185F, -0.2142F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(112, 9).mirror().addBox(-0.518F, -0.5185F, -0.8142F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-5.232F, 4.1452F, -7.4375F, -1.5267F, -0.2731F, 0.0516F));

		PartDefinition cube_r647 = jaw.addOrReplaceChild("cube_r647", CubeListBuilder.create().texOffs(13, 110).mirror().addBox(-0.7435F, -0.023F, -2.689F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-5.3642F, 5.4784F, -7.2304F, -1.7282F, -0.2784F, 0.1448F));

		PartDefinition cube_r648 = jaw.addOrReplaceChild("cube_r648", CubeListBuilder.create().texOffs(77, 65).mirror().addBox(-0.4156F, -0.5185F, -0.7559F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-5.232F, 4.1452F, -7.4375F, -1.4789F, -0.2612F, -0.1289F));

		PartDefinition cube_r649 = jaw.addOrReplaceChild("cube_r649", CubeListBuilder.create().texOffs(78, 22).mirror().addBox(-0.1423F, -0.023F, -2.0603F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-5.3642F, 5.4784F, -7.2304F, -1.6323F, -0.3131F, -0.1817F));

		PartDefinition cube_r650 = jaw.addOrReplaceChild("cube_r650", CubeListBuilder.create().texOffs(79, 59).mirror().addBox(-0.9F, -0.4F, -0.175F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)).mirror(false)
				.texOffs(79, 69).mirror().addBox(-0.9F, -0.7F, -0.175F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-2.8897F, 6.229F, -7.0493F, -1.3199F, -0.3044F, -1.3835F));

		PartDefinition cube_r651 = jaw.addOrReplaceChild("cube_r651", CubeListBuilder.create().texOffs(5, 111).mirror().addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false)
				.texOffs(70, 79).mirror().addBox(-0.5F, -0.2F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)).mirror(false)
				.texOffs(111, 42).mirror().addBox(-0.5F, -0.5F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-2.4329F, 7.2031F, -6.9375F, -1.4086F, -0.3585F, -1.1125F));

		PartDefinition cube_r652 = jaw.addOrReplaceChild("cube_r652", CubeListBuilder.create().texOffs(102, 53).addBox(-1.2013F, -1.1375F, -0.6013F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.9604F, 0.9666F, -1.2842F, 1.1349F, 0.453F, -0.0039F));

		PartDefinition cube_r653 = jaw.addOrReplaceChild("cube_r653", CubeListBuilder.create().texOffs(27, 44).addBox(-1.2013F, -0.3251F, -1.2449F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.9604F, 0.9666F, -1.2842F, 0.3059F, 0.453F, -0.0039F));

		PartDefinition cube_r654 = jaw.addOrReplaceChild("cube_r654", CubeListBuilder.create().texOffs(58, 68).addBox(-1.2013F, 0.3409F, -1.2406F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.9604F, 0.9666F, -1.2842F, -0.2177F, 0.453F, -0.0039F));

		PartDefinition cube_r655 = jaw.addOrReplaceChild("cube_r655", CubeListBuilder.create().texOffs(27, 49).addBox(-1.2013F, -1.4985F, 1.0405F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9604F, 0.9666F, -1.2842F, -1.5703F, 0.453F, -0.0039F));

		PartDefinition cube_r656 = jaw.addOrReplaceChild("cube_r656", CubeListBuilder.create().texOffs(73, 31).addBox(-1.188F, -0.5416F, -2.1483F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9604F, 0.9666F, -1.2842F, -2.8444F, 0.453F, -0.0039F));

		PartDefinition cube_r657 = jaw.addOrReplaceChild("cube_r657", CubeListBuilder.create().texOffs(0, 60).addBox(-1.188F, -2.2032F, 0.1957F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.9604F, 0.9666F, -1.2842F, -1.4045F, 0.453F, -0.0039F));

		PartDefinition cube_r658 = jaw.addOrReplaceChild("cube_r658", CubeListBuilder.create().texOffs(102, 82).addBox(-1.188F, 1.3063F, 1.7986F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(102, 28).addBox(-1.188F, 1.5063F, 1.7986F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.9604F, 0.9666F, -1.2842F, -0.1828F, 0.453F, -0.0039F));

		PartDefinition cube_r659 = jaw.addOrReplaceChild("cube_r659", CubeListBuilder.create().texOffs(5, 83).addBox(-1.188F, -0.3793F, 2.5744F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.9604F, 0.9666F, -1.2842F, -1.0467F, 0.453F, -0.0039F));

		PartDefinition cube_r660 = jaw.addOrReplaceChild("cube_r660", CubeListBuilder.create().texOffs(102, 12).addBox(-1.8217F, -6.209F, -6.5922F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.9604F, 0.9666F, -1.2842F, 1.6247F, 0.1457F, -0.0422F));

		PartDefinition cube_r661 = jaw.addOrReplaceChild("cube_r661", CubeListBuilder.create().texOffs(48, 110).addBox(-1.8217F, -6.8568F, 5.9155F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9604F, 0.9666F, -1.2842F, -3.1314F, 0.1457F, -0.0422F));

		PartDefinition cube_r662 = jaw.addOrReplaceChild("cube_r662", CubeListBuilder.create().texOffs(101, 62).addBox(-1.8217F, 5.1131F, -5.7637F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9604F, 0.9666F, -1.2842F, 0.1411F, 0.1457F, -0.0422F));

		PartDefinition cube_r663 = jaw.addOrReplaceChild("cube_r663", CubeListBuilder.create().texOffs(112, 52).addBox(-1.0848F, -0.103F, -0.9983F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.0741F, 7.2843F, -6.9177F, -1.2826F, 0.2695F, 1.5151F));

		PartDefinition cube_r664 = jaw.addOrReplaceChild("cube_r664", CubeListBuilder.create().texOffs(79, 59).addBox(-0.1F, -0.4F, -0.175F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F))
				.texOffs(79, 69).addBox(-0.1F, -0.7F, -0.175F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(-0.0034F, 6.229F, -7.0493F, -1.3199F, 0.3044F, 1.3835F));

		PartDefinition cube_r665 = jaw.addOrReplaceChild("cube_r665", CubeListBuilder.create().texOffs(5, 111).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F))
				.texOffs(111, 42).addBox(-0.5F, -0.5F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F))
				.texOffs(70, 79).addBox(-0.5F, -0.2F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(-0.4602F, 7.2031F, -6.9375F, -1.4086F, 0.3585F, 1.1125F));

		PartDefinition cube_r666 = jaw.addOrReplaceChild("cube_r666", CubeListBuilder.create().texOffs(53, 112).addBox(-0.897F, -0.103F, -0.897F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0741F, 7.2843F, -6.9177F, -1.3225F, 0.3066F, 1.3747F));

		PartDefinition cube_r667 = jaw.addOrReplaceChild("cube_r667", CubeListBuilder.create().texOffs(23, 112).addBox(-0.7246F, -0.103F, -1.6775F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0741F, 7.2843F, -6.9177F, -1.3958F, 0.3526F, 1.1492F));

		PartDefinition cube_r668 = jaw.addOrReplaceChild("cube_r668", CubeListBuilder.create().texOffs(33, 112).addBox(-2.3223F, -0.103F, -0.8044F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.0741F, 7.2843F, -6.9177F, -1.1803F, -0.0354F, 2.3327F));

		PartDefinition cube_r669 = jaw.addOrReplaceChild("cube_r669", CubeListBuilder.create().texOffs(112, 30).addBox(-1.0884F, -0.103F, 2.0114F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0741F, 7.2843F, -6.9177F, -1.5551F, -0.3917F, -2.5067F));

		PartDefinition cube_r670 = jaw.addOrReplaceChild("cube_r670", CubeListBuilder.create().texOffs(0, 112).addBox(-0.1055F, -0.123F, -0.8618F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(2.4711F, 5.4784F, -7.2304F, -1.8892F, -0.0177F, -1.2456F));

		PartDefinition cube_r671 = jaw.addOrReplaceChild("cube_r671", CubeListBuilder.create().texOffs(112, 12).addBox(-0.5247F, -0.023F, -1.5463F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(18, 112).addBox(-0.5247F, -0.023F, -2.1462F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(2.4711F, 5.4784F, -7.2304F, -1.6872F, 0.2975F, -0.0005F));

		PartDefinition cube_r672 = jaw.addOrReplaceChild("cube_r672", CubeListBuilder.create().texOffs(112, 6).addBox(-0.482F, -0.5185F, -0.2142F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(112, 9).addBox(-0.482F, -0.5185F, -0.8142F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(2.3389F, 4.1452F, -7.4375F, -1.5267F, 0.2731F, -0.0516F));

		PartDefinition cube_r673 = jaw.addOrReplaceChild("cube_r673", CubeListBuilder.create().texOffs(13, 110).addBox(-0.2565F, -0.023F, -2.689F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(2.4711F, 5.4784F, -7.2304F, -1.7282F, 0.2784F, -0.1448F));

		PartDefinition cube_r674 = jaw.addOrReplaceChild("cube_r674", CubeListBuilder.create().texOffs(77, 65).addBox(-0.5844F, -0.5185F, -0.7559F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(2.3389F, 4.1452F, -7.4375F, -1.4789F, 0.2612F, 0.1289F));

		PartDefinition cube_r675 = jaw.addOrReplaceChild("cube_r675", CubeListBuilder.create().texOffs(78, 22).addBox(-0.8577F, -0.023F, -2.0603F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(2.4711F, 5.4784F, -7.2304F, -1.6323F, 0.3131F, 0.1817F));

		PartDefinition cube_r676 = jaw.addOrReplaceChild("cube_r676", CubeListBuilder.create().texOffs(10, 102).addBox(-1.8217F, 5.9009F, 2.5272F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.9604F, 0.9666F, -1.2842F, -0.9933F, 0.1457F, -0.0422F));

		PartDefinition cube_r677 = jaw.addOrReplaceChild("cube_r677", CubeListBuilder.create().texOffs(102, 9).addBox(-1.8023F, 5.3751F, 2.2441F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(10, 91).addBox(-1.8023F, 3.5677F, 1.4897F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.009F))
				.texOffs(39, 66).addBox(-1.8023F, 2.5677F, 1.4897F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.9604F, 0.9666F, -1.2842F, -1.0002F, 0.2762F, -0.1312F));

		PartDefinition cube_r678 = jaw.addOrReplaceChild("cube_r678", CubeListBuilder.create().texOffs(73, 100).addBox(-1.8023F, 3.1434F, -4.9037F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.9604F, 0.9666F, -1.2842F, 0.396F, 0.2762F, -0.1312F));

		PartDefinition cube_r679 = jaw.addOrReplaceChild("cube_r679", CubeListBuilder.create().texOffs(102, 6).addBox(-1.8023F, 3.25F, 2.7874F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.9604F, 0.9666F, -1.2842F, -1.0875F, 0.2762F, -0.1312F));

		PartDefinition cube_r680 = jaw.addOrReplaceChild("cube_r680", CubeListBuilder.create().texOffs(101, 71).addBox(-1.8217F, -1.1406F, 5.9406F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.9604F, 0.9666F, -1.2842F, -2.3023F, 0.1457F, -0.0422F));

		PartDefinition cube_r681 = jaw.addOrReplaceChild("cube_r681", CubeListBuilder.create().texOffs(77, 88).addBox(-1.8217F, -9.2002F, -3.8321F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.9604F, 0.9666F, -1.2842F, 1.965F, 0.1457F, -0.0422F));

		PartDefinition cube_r682 = jaw.addOrReplaceChild("cube_r682", CubeListBuilder.create().texOffs(112, 18).addBox(-1.8217F, -5.8135F, 5.0575F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.9604F, 0.9666F, -1.2842F, -3.0441F, 0.1457F, -0.0422F));

		PartDefinition cube_r683 = jaw.addOrReplaceChild("cube_r683", CubeListBuilder.create().texOffs(101, 68).addBox(-1.8217F, -3.7333F, 5.791F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9604F, 0.9666F, -1.2842F, -2.695F, 0.1457F, -0.0422F));

		PartDefinition cube_r684 = jaw.addOrReplaceChild("cube_r684", CubeListBuilder.create().texOffs(101, 65).addBox(-1.8023F, 4.5452F, 2.3895F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.9604F, 0.9666F, -1.2842F, -1.1748F, 0.2762F, -0.1312F));

		PartDefinition cube_r685 = jaw.addOrReplaceChild("cube_r685", CubeListBuilder.create().texOffs(102, 22).addBox(-1.6217F, 4.6691F, 7.1313F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(102, 19).addBox(-1.6217F, 4.9691F, 7.6313F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.9604F, 0.9666F, -1.2842F, -1.8224F, 0.1457F, -0.0422F));

		PartDefinition cube_r686 = jaw.addOrReplaceChild("cube_r686", CubeListBuilder.create().texOffs(68, 29).addBox(-1.8023F, 2.0032F, 0.9658F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.9604F, 0.9666F, -1.2842F, -1.0439F, 0.2762F, -0.1312F));

		PartDefinition cube_r687 = jaw.addOrReplaceChild("cube_r687", CubeListBuilder.create().texOffs(6, 49).addBox(-1.1889F, -0.0138F, 1.4157F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.9604F, 0.9666F, -1.2842F, -0.9333F, 0.453F, -0.0039F));

		PartDefinition tail = hips.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 69).addBox(-0.5F, -0.1497F, -0.0853F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3737F, 0.7249F, -0.4014F, 0.0F, 0.0F));

		PartDefinition tail2 = tail.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(76, 0).addBox(-0.5F, -0.0497F, 0.0147F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.012F)), PartPose.offsetAndRotation(0.0F, -0.0914F, 1.7695F, -0.0873F, 0.0F, 0.0F));

		PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(69, 0).addBox(-0.5F, -0.0497F, 0.0147F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0038F, 1.9129F, -0.0436F, 0.0F, 0.0F));

		PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create().texOffs(7, 69).addBox(-0.5F, -1.0497F, 0.0147F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.012F)), PartPose.offsetAndRotation(0.0F, 1.0F, 2.0F, 0.2182F, 0.0F, 0.0F));

		PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create().texOffs(69, 8).addBox(-0.5F, -1.0497F, 0.0147F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.2182F, 0.0F, 0.0F));

		PartDefinition tail6 = tail5.addOrReplaceChild("tail6", CubeListBuilder.create().texOffs(14, 69).addBox(-0.5F, -1.0497F, 0.0147F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.012F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.3054F, 0.0F, 0.0F));

		PartDefinition tail7 = tail6.addOrReplaceChild("tail7", CubeListBuilder.create().texOffs(21, 69).addBox(-0.5F, -1.0497F, 0.0147F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.3491F, 0.0F, 0.0F));

		PartDefinition tail8 = tail7.addOrReplaceChild("tail8", CubeListBuilder.create().texOffs(65, 69).addBox(-0.5F, -1.0497F, 0.0147F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.012F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.4363F, 0.0F, 0.0F));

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