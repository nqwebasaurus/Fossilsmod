package fossils.fossils.client.blockentity.model.guanlong;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class GuanlongFossilModel extends SkullModelBase {
	private final ModelPart fossil;
	private final ModelPart hips;
	private final ModelPart bone3;
	private final ModelPart bone5;
	private final ModelPart rightLeg1;
	private final ModelPart rightLeg2;
	private final ModelPart rightLeg3;
	private final ModelPart rightFoot;
	private final ModelPart rightToes;
	private final ModelPart leftLeg1;
	private final ModelPart leftLeg2;
	private final ModelPart leftLeg3;
	private final ModelPart leftFoot;
	private final ModelPart leftToes;
	private final ModelPart tail1;
	private final ModelPart tail15;
	private final ModelPart tail;
	private final ModelPart tail2;
	private final ModelPart tail8;
	private final ModelPart tail6;
	private final ModelPart tail3;
	private final ModelPart tail7;
	private final ModelPart tail9;
	private final ModelPart tail4;
	private final ModelPart tail5;
	private final ModelPart tail10;
	private final ModelPart tail11;
	private final ModelPart tail12;
	private final ModelPart tail13;
	private final ModelPart tail14;
	private final ModelPart bone;
	private final ModelPart body;
	private final ModelPart body2;
	private final ModelPart chest;
	private final ModelPart bone2;
	private final ModelPart bone4;
	private final ModelPart leftArm1;
	private final ModelPart leftArm2;
	private final ModelPart leftHand;
	private final ModelPart rightArm1;
	private final ModelPart rightArm2;
	private final ModelPart rightHand;
	private final ModelPart neck1;
	private final ModelPart neck2;
	private final ModelPart neck5;
	private final ModelPart neck4;
	private final ModelPart neck3;
	private final ModelPart neck;
	private final ModelPart neck6;
	private final ModelPart head;
	private final ModelPart leftFace;
	private final ModelPart rightFace;
	private final ModelPart jaw;

	public GuanlongFossilModel(ModelPart root) {
		this.fossil = root.getChild("fossil");
		this.hips = this.fossil.getChild("hips");
		this.bone3 = this.hips.getChild("bone3");
		this.bone5 = this.hips.getChild("bone5");
		this.rightLeg1 = this.hips.getChild("rightLeg1");
		this.rightLeg2 = this.rightLeg1.getChild("rightLeg2");
		this.rightLeg3 = this.rightLeg2.getChild("rightLeg3");
		this.rightFoot = this.rightLeg3.getChild("rightFoot");
		this.rightToes = this.rightFoot.getChild("rightToes");
		this.leftLeg1 = this.hips.getChild("leftLeg1");
		this.leftLeg2 = this.leftLeg1.getChild("leftLeg2");
		this.leftLeg3 = this.leftLeg2.getChild("leftLeg3");
		this.leftFoot = this.leftLeg3.getChild("leftFoot");
		this.leftToes = this.leftFoot.getChild("leftToes");
		this.tail1 = this.hips.getChild("tail1");
		this.tail15 = this.tail1.getChild("tail15");
		this.tail = this.tail15.getChild("tail");
		this.tail2 = this.tail.getChild("tail2");
		this.tail8 = this.tail2.getChild("tail8");
		this.tail6 = this.tail8.getChild("tail6");
		this.tail3 = this.tail6.getChild("tail3");
		this.tail7 = this.tail3.getChild("tail7");
		this.tail9 = this.tail7.getChild("tail9");
		this.tail4 = this.tail9.getChild("tail4");
		this.tail5 = this.tail4.getChild("tail5");
		this.tail10 = this.tail5.getChild("tail10");
		this.tail11 = this.tail10.getChild("tail11");
		this.tail12 = this.tail11.getChild("tail12");
		this.tail13 = this.tail12.getChild("tail13");
		this.tail14 = this.tail13.getChild("tail14");
		this.bone = this.tail1.getChild("bone");
		this.body = this.hips.getChild("body");
		this.body2 = this.body.getChild("body2");
		this.chest = this.body2.getChild("chest");
		this.bone2 = this.chest.getChild("bone2");
		this.bone4 = this.chest.getChild("bone4");
		this.leftArm1 = this.chest.getChild("leftArm1");
		this.leftArm2 = this.leftArm1.getChild("leftArm2");
		this.leftHand = this.leftArm2.getChild("leftHand");
		this.rightArm1 = this.chest.getChild("rightArm1");
		this.rightArm2 = this.rightArm1.getChild("rightArm2");
		this.rightHand = this.rightArm2.getChild("rightHand");
		this.neck1 = this.chest.getChild("neck1");
		this.neck2 = this.neck1.getChild("neck2");
		this.neck5 = this.neck2.getChild("neck5");
		this.neck4 = this.neck5.getChild("neck4");
		this.neck3 = this.neck4.getChild("neck3");
		this.neck = this.neck3.getChild("neck");
		this.neck6 = this.neck.getChild("neck6");
		this.head = this.neck6.getChild("head");
		this.leftFace = this.head.getChild("leftFace");
		this.rightFace = this.head.getChild("rightFace");
		this.jaw = this.head.getChild("jaw");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition fossil = partdefinition.addOrReplaceChild("fossil", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition hips = fossil.addOrReplaceChild("hips", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -34.0367F, 1.4223F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r1 = hips.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(34, 115).addBox(0.0F, -2.1807F, -0.0063F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -1.6288F, 3.8639F, -0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r2 = hips.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(5, 99).addBox(0.0F, -2.3F, 3.0F, 0.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(0, 98).addBox(0.0F, -2.3F, 0.0F, 0.0F, 4.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(68, 95).addBox(0.0F, -2.3F, -3.0F, 0.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -1.9288F, -2.1361F, -0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r3 = hips.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, -1.9822F, -0.6026F, 1.0F, 2.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.25F, -4.7F, -0.0785F, 0.0F, 0.0F));

		PartDefinition bone3 = hips.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.8557F, 4.4128F, -2.6305F, 0.0F, 0.0F, 0.1309F));

		PartDefinition cube_r4 = bone3.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(40, 93).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-1.5781F, -8.3848F, 3.4073F, -0.3092F, -0.0321F, -0.4016F));

		PartDefinition cube_r5 = bone3.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(74, 34).addBox(-0.5827F, 3.7931F, -6.0175F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(61, 94).addBox(-0.5827F, 0.7931F, -4.5175F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6656F, -8.5861F, 6.0389F, -0.222F, -0.0321F, -0.4016F));

		PartDefinition cube_r6 = bone3.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(123, 60).addBox(-0.5F, -0.8F, -2.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(99, 102).addBox(-0.5F, -1.7F, -2.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0183F, -4.7803F, 4.6138F, 0.6876F, -0.0327F, -0.4104F));

		PartDefinition cube_r7 = bone3.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(78, 13).addBox(-0.5F, -1.3F, -3.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.331F, -5.3819F, 6.0422F, 0.2949F, -0.0327F, -0.4104F));

		PartDefinition cube_r8 = bone3.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(105, 84).addBox(-0.5F, -0.725F, -3.475F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(64, 79).addBox(-0.5F, -0.225F, -3.475F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.004F))
				.texOffs(47, 120).addBox(-0.5F, -0.925F, -0.475F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6923F, -6.0587F, 7.2816F, -0.1982F, -0.0391F, -0.4053F));

		PartDefinition cube_r9 = bone3.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(0, 93).addBox(-0.5F, 0.0F, -3.7F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.9626F, -6.56F, 8.5761F, -0.3727F, -0.0391F, -0.4053F));

		PartDefinition cube_r10 = bone3.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(124, 32).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.2661F, -0.5825F, 3.1265F, 0.9856F, 0.0639F, 0.0248F));

		PartDefinition cube_r11 = bone3.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(5, 122).addBox(-0.5F, -0.3F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.3042F, -1.3948F, 3.4069F, 0.2875F, 0.0639F, 0.0248F));

		PartDefinition cube_r12 = bone3.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(27, 110).addBox(-0.5F, -1.0F, -0.4F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.3281F, -2.8842F, 3.2036F, 0.0693F, 0.0639F, 0.0248F));

		PartDefinition cube_r13 = bone3.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(22, 72).addBox(-0.5F, -0.5F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.1454F, 4.108F, 8.6484F, 0.3668F, 0.1212F, -0.07F));

		PartDefinition cube_r14 = bone3.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(59, 49).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1454F, 4.108F, 8.6484F, 0.6723F, 0.1212F, -0.07F));

		PartDefinition cube_r15 = bone3.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(87, 101).addBox(-0.7465F, -1.1958F, -0.2261F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.0015F, 2.0115F, 6.6105F, 0.6723F, 0.1212F, -0.07F));

		PartDefinition cube_r16 = bone3.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(118, 103).addBox(-1.0453F, -5.2239F, -0.1802F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F))
				.texOffs(68, 102).addBox(-1.0453F, -4.9239F, -0.1802F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.0015F, 2.0115F, 6.6105F, 0.7199F, -0.0723F, 0.1588F));

		PartDefinition cube_r17 = bone3.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(97, 110).addBox(-0.4257F, -2.3946F, 4.2617F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.346F, 2.3748F, -1.5931F, -1.3887F, 0.0332F, -0.1463F));

		PartDefinition cube_r18 = bone3.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(110, 24).addBox(-0.4257F, 3.1405F, -0.9804F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.016F)), PartPose.offsetAndRotation(-0.346F, 2.3748F, -1.5931F, 0.0163F, 0.0332F, -0.1463F));

		PartDefinition cube_r19 = bone3.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(103, 93).addBox(-0.4257F, -1.2785F, 3.4938F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.346F, 2.3748F, -1.5931F, -1.8948F, 0.0332F, -0.1463F));

		PartDefinition cube_r20 = bone3.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(94, 125).addBox(-0.4257F, 4.6674F, -2.7587F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(-0.346F, 2.3748F, -1.5931F, 0.409F, 0.0332F, -0.1463F));

		PartDefinition cube_r21 = bone3.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(99, 125).addBox(-0.4257F, -2.1978F, -6.1883F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.346F, 2.3748F, -1.5931F, 1.718F, 0.0332F, -0.1463F));

		PartDefinition cube_r22 = bone3.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(74, 125).addBox(-0.4257F, -6.5373F, -0.6234F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.346F, 2.3748F, -1.5931F, 2.8525F, 0.0332F, -0.1463F));

		PartDefinition cube_r23 = bone3.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(120, 125).addBox(-0.4257F, -3.0865F, 4.7044F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.346F, 2.3748F, -1.5931F, -2.2526F, 0.0332F, -0.1463F));

		PartDefinition cube_r24 = bone3.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(5, 106).addBox(-0.4257F, -1.4701F, 4.6729F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.346F, 2.3748F, -1.5931F, -1.1705F, 0.0332F, -0.1463F));

		PartDefinition cube_r25 = bone3.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(42, 114).addBox(-0.4257F, 2.8155F, -2.5917F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.346F, 2.3748F, -1.5931F, 0.4875F, 0.0332F, -0.1463F));

		PartDefinition cube_r26 = bone3.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(108, 62).addBox(-0.4563F, -0.296F, -0.5972F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.346F, 2.3748F, -1.5931F, -0.0797F, 0.0332F, -0.1463F));

		PartDefinition cube_r27 = bone3.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(102, 17).addBox(-0.5F, -2.0F, -0.6F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.1394F, -1.6705F, -0.4978F, -0.323F, 0.056F, 0.0395F));

		PartDefinition cube_r28 = bone3.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(93, 97).addBox(-0.5F, -1.5F, -1.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.021F, -3.281F, -1.1176F, -0.8297F, 0.0661F, 0.018F));

		PartDefinition cube_r29 = bone3.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(54, 94).addBox(-1.0648F, -7.6289F, 0.3687F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.1999F, 3.5154F, -0.8841F, 0.2616F, 0.056F, 0.0395F));

		PartDefinition cube_r30 = bone3.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(19, 31).addBox(-1.0648F, -6.1474F, -1.4754F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.1999F, 3.5154F, -0.8841F, -0.131F, 0.056F, 0.0395F));

		PartDefinition cube_r31 = bone3.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(53, 73).addBox(-0.3844F, -0.3139F, -0.8767F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0663F, -4.2323F, 0.3987F, -0.1925F, 0.0639F, 0.0248F));

		PartDefinition cube_r32 = bone3.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(90, 121).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.5024F, -6.3776F, -4.5651F, -1.7379F, -0.3037F, -0.3808F));

		PartDefinition cube_r33 = bone3.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(85, 121).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.6635F, -5.5379F, -4.0464F, -2.567F, -0.3037F, -0.3808F));

		PartDefinition cube_r34 = bone3.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(121, 75).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.297F, -5.6777F, -3.1265F, -2.8724F, -0.3037F, -0.3808F));

		PartDefinition cube_r35 = bone3.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(100, 77).addBox(-0.5F, -0.7F, -0.3F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.0473F, -6.29F, -2.8324F, 2.32F, -0.3037F, -0.3808F));

		PartDefinition cube_r36 = bone3.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(86, 96).addBox(-0.5F, -0.1F, -0.6F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.8126F, -6.3317F, -0.6146F, 0.051F, -0.3037F, -0.3808F));

		PartDefinition cube_r37 = bone3.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(26, 96).addBox(-0.5F, 0.8F, -0.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.4743F, -7.0468F, -2.465F, 0.8364F, -0.3037F, -0.3808F));

		PartDefinition cube_r38 = bone3.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(97, 72).addBox(-0.5F, -0.5F, -0.2F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.0473F, -6.29F, -2.8324F, 1.7091F, -0.3037F, -0.3808F));

		PartDefinition cube_r39 = bone3.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(101, 62).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.9343F, -8.7345F, -3.1039F, 1.7091F, -0.3037F, -0.3808F));

		PartDefinition cube_r40 = bone3.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(121, 95).addBox(-0.5F, -2.9698F, 0.6392F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F))
				.texOffs(114, 19).addBox(-0.5F, -2.9698F, 1.3392F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7844F, -5.7411F, -4.6457F, 0.2256F, -0.3037F, -0.3808F));

		PartDefinition cube_r41 = bone3.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(12, 82).addBox(-0.5F, 0.0F, -3.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-1.6897F, -8.8046F, 1.4959F, 0.0311F, -0.0321F, -0.4016F));

		PartDefinition bone5 = hips.addOrReplaceChild("bone5", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.8557F, 9.912F, -2.5345F, 0.0F, 0.0F, -0.1309F));

		PartDefinition cube_r42 = bone5.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(40, 93).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(1.5781F, -13.884F, 3.3113F, -0.3092F, 0.0321F, 0.4016F));

		PartDefinition cube_r43 = bone5.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(74, 34).mirror().addBox(-0.4173F, 3.7931F, -6.0175F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(61, 94).mirror().addBox(-0.4173F, 0.7931F, -4.5175F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.6656F, -14.0852F, 5.9429F, -0.222F, 0.0321F, 0.4016F));

		PartDefinition cube_r44 = bone5.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(123, 60).mirror().addBox(-0.5F, -0.8F, -2.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(99, 102).mirror().addBox(-0.5F, -1.7F, -2.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0183F, -10.2794F, 4.5178F, 0.6876F, 0.0327F, 0.4104F));

		PartDefinition cube_r45 = bone5.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(78, 13).mirror().addBox(-0.5F, -1.3F, -3.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(0.331F, -10.8811F, 5.9462F, 0.2949F, 0.0327F, 0.4104F));

		PartDefinition cube_r46 = bone5.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(105, 84).mirror().addBox(-0.5F, -0.725F, -3.475F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(64, 79).mirror().addBox(-0.5F, -0.225F, -3.475F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.004F)).mirror(false)
				.texOffs(47, 120).mirror().addBox(-0.5F, -0.925F, -0.475F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.6923F, -11.5579F, 7.1856F, -0.1982F, 0.0391F, 0.4053F));

		PartDefinition cube_r47 = bone5.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(0, 93).mirror().addBox(-0.5F, 0.0F, -3.7F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.9626F, -12.0591F, 8.4801F, -0.3727F, 0.0391F, 0.4053F));

		PartDefinition cube_r48 = bone5.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(124, 32).mirror().addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-0.2661F, -6.0816F, 3.0305F, 0.9856F, -0.0639F, -0.0248F));

		PartDefinition cube_r49 = bone5.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(5, 122).mirror().addBox(-0.5F, -0.3F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.3042F, -6.894F, 3.3109F, 0.2875F, -0.0639F, -0.0248F));

		PartDefinition cube_r50 = bone5.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(27, 110).mirror().addBox(-0.5F, -1.0F, -0.4F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-0.3281F, -8.3833F, 3.1076F, 0.0693F, -0.0639F, -0.0248F));

		PartDefinition cube_r51 = bone5.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(22, 72).mirror().addBox(-0.5F, -0.5F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.1454F, -1.3911F, 8.5524F, 0.3668F, -0.1212F, 0.07F));

		PartDefinition cube_r52 = bone5.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(59, 49).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.1454F, -1.3911F, 8.5524F, 0.6723F, -0.1212F, 0.07F));

		PartDefinition cube_r53 = bone5.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(87, 101).mirror().addBox(-0.2535F, -1.1958F, -0.2261F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.0015F, -3.4877F, 6.5145F, 0.6723F, -0.1212F, 0.07F));

		PartDefinition cube_r54 = bone5.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(118, 103).mirror().addBox(0.0453F, -5.2239F, -0.1802F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false)
				.texOffs(68, 102).mirror().addBox(0.0453F, -4.9239F, -0.1802F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.0015F, -3.4877F, 6.5145F, 0.7199F, 0.0723F, -0.1588F));

		PartDefinition cube_r55 = bone5.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(97, 110).mirror().addBox(-0.5743F, -2.3946F, 4.2617F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(0.346F, -3.1244F, -1.6891F, -1.3887F, -0.0332F, 0.1463F));

		PartDefinition cube_r56 = bone5.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(110, 24).mirror().addBox(-0.5743F, 3.1405F, -0.9804F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.016F)).mirror(false), PartPose.offsetAndRotation(0.346F, -3.1244F, -1.6891F, 0.0163F, -0.0332F, 0.1463F));

		PartDefinition cube_r57 = bone5.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(103, 93).mirror().addBox(-0.5743F, -1.2785F, 3.4938F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(0.346F, -3.1244F, -1.6891F, -1.8948F, -0.0332F, 0.1463F));

		PartDefinition cube_r58 = bone5.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(94, 125).mirror().addBox(-0.5743F, 4.6674F, -2.7587F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.013F)).mirror(false), PartPose.offsetAndRotation(0.346F, -3.1244F, -1.6891F, 0.409F, -0.0332F, 0.1463F));

		PartDefinition cube_r59 = bone5.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(99, 125).mirror().addBox(-0.5743F, -2.1978F, -6.1883F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(0.346F, -3.1244F, -1.6891F, 1.718F, -0.0332F, 0.1463F));

		PartDefinition cube_r60 = bone5.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(74, 125).mirror().addBox(-0.5743F, -6.5373F, -0.6234F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.346F, -3.1244F, -1.6891F, 2.8525F, -0.0332F, 0.1463F));

		PartDefinition cube_r61 = bone5.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(120, 125).mirror().addBox(-0.5743F, -3.0865F, 4.7044F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(0.346F, -3.1244F, -1.6891F, -2.2526F, -0.0332F, 0.1463F));

		PartDefinition cube_r62 = bone5.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(5, 106).mirror().addBox(-0.5743F, -1.4701F, 4.6729F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(0.346F, -3.1244F, -1.6891F, -1.1705F, -0.0332F, 0.1463F));

		PartDefinition cube_r63 = bone5.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(42, 114).mirror().addBox(-0.5743F, 2.8155F, -2.5917F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(0.346F, -3.1244F, -1.6891F, 0.4875F, -0.0332F, 0.1463F));

		PartDefinition cube_r64 = bone5.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(108, 62).mirror().addBox(-0.5437F, -0.296F, -0.5972F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(0.346F, -3.1244F, -1.6891F, -0.0797F, -0.0332F, 0.1463F));

		PartDefinition cube_r65 = bone5.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(102, 17).mirror().addBox(-0.5F, -2.0F, -0.6F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.1394F, -7.1696F, -0.5938F, -0.323F, -0.056F, -0.0395F));

		PartDefinition cube_r66 = bone5.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(93, 97).mirror().addBox(-0.5F, -1.5F, -1.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.021F, -8.7801F, -1.2136F, -0.8297F, -0.0661F, -0.018F));

		PartDefinition cube_r67 = bone5.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(54, 94).mirror().addBox(0.0648F, -7.6289F, 0.3687F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.1999F, -1.9838F, -0.9801F, 0.2616F, -0.056F, -0.0395F));

		PartDefinition cube_r68 = bone5.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(19, 31).mirror().addBox(0.0648F, -6.1474F, -1.4754F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.1999F, -1.9838F, -0.9801F, -0.131F, -0.056F, -0.0395F));

		PartDefinition cube_r69 = bone5.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(53, 73).mirror().addBox(-0.6156F, -0.3139F, -0.8767F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.0663F, -9.7315F, 0.3027F, -0.1925F, -0.0639F, -0.0248F));

		PartDefinition cube_r70 = bone5.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(90, 121).mirror().addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.5024F, -11.8768F, -4.6611F, -1.7379F, 0.3037F, 0.3808F));

		PartDefinition cube_r71 = bone5.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(85, 121).mirror().addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-0.6635F, -11.0371F, -4.1424F, -2.567F, 0.3037F, 0.3808F));

		PartDefinition cube_r72 = bone5.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(121, 75).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.297F, -11.1769F, -3.2225F, -2.8724F, 0.3037F, 0.3808F));

		PartDefinition cube_r73 = bone5.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(100, 77).mirror().addBox(-0.5F, -0.7F, -0.3F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(0.0473F, -11.7891F, -2.9284F, 2.32F, 0.3037F, 0.3808F));

		PartDefinition cube_r74 = bone5.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(86, 96).mirror().addBox(-0.5F, -0.1F, -0.6F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.8126F, -11.8308F, -0.7106F, 0.051F, 0.3037F, 0.3808F));

		PartDefinition cube_r75 = bone5.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(26, 96).mirror().addBox(-0.5F, 0.8F, -0.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.4743F, -12.546F, -2.561F, 0.8364F, 0.3037F, 0.3808F));

		PartDefinition cube_r76 = bone5.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(97, 72).mirror().addBox(-0.5F, -0.5F, -0.2F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(0.0473F, -11.7891F, -2.9284F, 1.7091F, 0.3037F, 0.3808F));

		PartDefinition cube_r77 = bone5.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(101, 62).mirror().addBox(-0.5F, 0.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.9343F, -14.2337F, -3.1999F, 1.7091F, 0.3037F, 0.3808F));

		PartDefinition cube_r78 = bone5.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(121, 95).mirror().addBox(-0.5F, -2.9698F, 0.6392F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false)
				.texOffs(114, 19).mirror().addBox(-0.5F, -2.9698F, 1.3392F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.7844F, -11.2403F, -4.7417F, 0.2256F, 0.3037F, 0.3808F));

		PartDefinition cube_r79 = bone5.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(12, 82).mirror().addBox(-0.5F, 0.0F, -3.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(1.6897F, -14.3038F, 1.3999F, 0.0311F, 0.0321F, 0.4016F));

		PartDefinition rightLeg1 = hips.addOrReplaceChild("rightLeg1", CubeListBuilder.create().texOffs(77, 47).addBox(-0.4F, -1.0F, -1.5F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4F, 0.6365F, -0.5112F, 0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r80 = rightLeg1.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(111, 72).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(1.5F, 12.8058F, -2.61F, 2.9845F, 0.0F, 0.0F));

		PartDefinition cube_r81 = rightLeg1.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(15, 111).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(1.5F, 13.5004F, -1.8906F, 2.3736F, 0.0F, 0.0F));

		PartDefinition cube_r82 = rightLeg1.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(111, 0).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(1.5F, 13.3096F, -0.909F, 1.7628F, 0.0F, 0.0F));

		PartDefinition cube_r83 = rightLeg1.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(110, 93).addBox(-1.0F, 0.1F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F))
				.texOffs(109, 80).addBox(-1.0F, -0.5F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(1.5F, 12.3242F, -1.4373F, 0.672F, 0.0F, 0.0F));

		PartDefinition cube_r84 = rightLeg1.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(99, 5).addBox(-1.0F, 0.0F, 0.425F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(98, 12).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(1.5F, 10.0467F, -2.8223F, 0.192F, 0.0F, 0.0F));

		PartDefinition cube_r85 = rightLeg1.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(107, 97).addBox(-1.0F, 0.0F, 0.4F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.009F))
				.texOffs(31, 106).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 8.047F, -2.8572F, 0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r86 = rightLeg1.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(98, 84).addBox(-1.0F, -1.0F, 0.4F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(24, 106).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(1.5F, 6.0598F, -2.6308F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r87 = rightLeg1.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(106, 4).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(1.5F, 4.1F, -2.2321F, -0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r88 = rightLeg1.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(39, 104).addBox(-5.1F, -0.5707F, -1.1058F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.6F, 3.3143F, -0.6047F, -0.4625F, 0.0F, 0.0F));

		PartDefinition cube_r89 = rightLeg1.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(87, 89).addBox(-1.0F, -2.5F, -0.7F, 2.0F, 5.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(1.5F, 3.7291F, -0.8568F, -0.3142F, 0.0F, 0.0F));

		PartDefinition cube_r90 = rightLeg1.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(104, 0).addBox(-1.0F, -1.0F, -0.625F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(1.5F, 2.3527F, -0.948F, -0.1833F, 0.0F, 0.0F));

		PartDefinition rightLeg2 = rightLeg1.addOrReplaceChild("rightLeg2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0F, 14.0419F, -1.1476F, 1.3875F, 0.0F, 0.0F));

		PartDefinition cube_r91 = rightLeg2.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(101, 67).addBox(0.9F, -2.4F, 0.05F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-2.2F, 3.5297F, -0.7222F, 0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r92 = rightLeg2.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(107, 76).addBox(-0.1F, -1.6F, -0.45F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-1.2F, 2.3693F, 0.3041F, -0.3229F, 0.0F, 0.0F));

		PartDefinition cube_r93 = rightLeg2.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(94, 93).addBox(-0.1F, -1.9F, 1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-1.2F, -0.1421F, -2.2528F, -1.1519F, 0.0F, 0.0F));

		PartDefinition cube_r94 = rightLeg2.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(94, 35).addBox(-1.0F, -0.5F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.3F, 1.1272F, -0.5211F, -1.2915F, 0.0F, 0.0F));

		PartDefinition cube_r95 = rightLeg2.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(65, 34).addBox(-0.1F, -0.5F, -1.4F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2F, 0.3526F, 0.2482F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r96 = rightLeg2.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(108, 51).addBox(-0.1F, -1.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2F, 1.2304F, 1.8973F, 0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r97 = rightLeg2.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(51, 81).addBox(-0.1F, -0.5F, -1.2F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-1.2F, 0.3526F, 0.2482F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r98 = rightLeg2.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(80, 85).addBox(-0.1F, -1.0F, -1.25F, 2.0F, 7.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-1.2F, 9.6597F, -0.0125F, -0.2531F, 0.0F, 0.0F));

		PartDefinition cube_r99 = rightLeg2.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(65, 0).addBox(-0.1F, 0.0F, -1.0F, 2.0F, 11.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-1.2F, 4.7282F, 0.8127F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r100 = rightLeg2.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(18, 97).addBox(-0.1F, -1.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-1.2F, 3.2079F, 0.3786F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r101 = rightLeg2.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(0, 51).addBox(-1.1F, -7.0F, -0.525F, 2.0F, 15.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.2F, 7.6472F, -0.5117F, -0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r102 = rightLeg2.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(47, 95).addBox(-1.1F, 0.0275F, -1.1625F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4F, 0.1471F, 0.6883F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r103 = rightLeg2.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(7, 75).addBox(-1.1F, -0.0365F, -0.9927F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4F, 4.9718F, 0.5373F, -0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r104 = rightLeg2.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(10, 110).addBox(-1.1F, -0.1725F, -0.457F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(2.4F, 2.1197F, 0.3582F, -0.1222F, 0.0F, 0.0F));

		PartDefinition rightLeg3 = rightLeg2.addOrReplaceChild("rightLeg3", CubeListBuilder.create().texOffs(70, 56).addBox(-1.0F, 0.0554F, -0.5239F, 3.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 15.6594F, -1.9094F, -0.8727F, 0.0F, 0.0F));

		PartDefinition cube_r105 = rightLeg3.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(50, 109).addBox(0.2966F, -0.0473F, 0.0221F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.0958F, 5.0425F, -0.5239F, 0.4363F, 0.0F, 0.1309F));

		PartDefinition cube_r106 = rightLeg3.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(103, 35).addBox(0.2966F, -2.5522F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-1.9F, 3.5554F, -0.0239F, 0.0F, 0.0F, 0.1309F));

		PartDefinition rightFoot = rightLeg3.addOrReplaceChild("rightFoot", CubeListBuilder.create().texOffs(44, 6).addBox(-1.5F, -0.0746F, -3.9368F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-1.0F, 7.8899F, 0.3185F, 1.0647F, 0.0F, 0.0F));

		PartDefinition rightToes = rightFoot.addOrReplaceChild("rightToes", CubeListBuilder.create().texOffs(25, 12).addBox(-2.5F, -0.8F, -5.0F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.7254F, -3.9319F, -0.3017F, 0.0F, 0.0F));

		PartDefinition leftLeg1 = hips.addOrReplaceChild("leftLeg1", CubeListBuilder.create().texOffs(77, 73).addBox(-2.6F, -1.0F, -1.5F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4F, 0.6365F, -0.5112F, -0.8814F, 0.0F, 0.0F));

		PartDefinition cube_r107 = leftLeg1.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(112, 32).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(-1.5F, 12.8058F, -2.61F, 2.9845F, 0.0F, 0.0F));

		PartDefinition cube_r108 = leftLeg1.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(112, 29).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-1.5F, 13.5004F, -1.8906F, 2.3736F, 0.0F, 0.0F));

		PartDefinition cube_r109 = leftLeg1.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(112, 12).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-1.5F, 13.3096F, -0.909F, 1.7628F, 0.0F, 0.0F));

		PartDefinition cube_r110 = leftLeg1.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(0, 112).addBox(-1.0F, 0.1F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F))
				.texOffs(83, 111).addBox(-1.0F, -0.5F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-1.5F, 12.3242F, -1.4373F, 0.672F, 0.0F, 0.0F));

		PartDefinition cube_r111 = leftLeg1.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(47, 100).addBox(-1.0F, 0.0F, 0.425F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(99, 57).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-1.5F, 10.0467F, -2.8223F, 0.192F, 0.0F, 0.0F));

		PartDefinition cube_r112 = leftLeg1.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(108, 8).addBox(-1.0F, 0.0F, 0.4F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.009F))
				.texOffs(107, 20).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 8.047F, -2.8572F, 0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r113 = leftLeg1.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(40, 99).addBox(-1.0F, -1.0F, 0.4F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(107, 16).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-1.5F, 6.0598F, -2.6308F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r114 = leftLeg1.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(15, 107).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-1.5F, 4.1F, -2.2321F, -0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r115 = leftLeg1.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(106, 106).addBox(3.1F, -0.5707F, -1.1058F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.6F, 3.3143F, -0.6047F, -0.4625F, 0.0F, 0.0F));

		PartDefinition cube_r116 = leftLeg1.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(90, 0).addBox(-1.0F, -2.5F, -0.7F, 2.0F, 5.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-1.5F, 3.7291F, -0.8568F, -0.3142F, 0.0F, 0.0F));

		PartDefinition cube_r117 = leftLeg1.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(106, 102).addBox(-1.0F, -1.0F, -0.625F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-1.5F, 2.3527F, -0.948F, -0.1833F, 0.0F, 0.0F));

		PartDefinition leftLeg2 = leftLeg1.addOrReplaceChild("leftLeg2", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.0F, 14.0419F, -1.1476F, 1.2392F, -0.1184F, -0.0137F));

		PartDefinition cube_r118 = leftLeg2.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(80, 101).addBox(-2.9F, -2.4F, 0.05F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(2.2F, 3.5297F, -0.7222F, 0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r119 = leftLeg2.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(108, 35).addBox(-1.9F, -1.6F, -0.45F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(1.2F, 2.3693F, 0.3041F, -0.3229F, 0.0F, 0.0F));

		PartDefinition cube_r120 = leftLeg2.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(9, 95).addBox(-1.9F, -1.9F, 1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(1.2F, -0.1421F, -2.2528F, -1.1519F, 0.0F, 0.0F));

		PartDefinition cube_r121 = leftLeg2.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(94, 89).addBox(-1.0F, -0.5F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.3F, 1.1272F, -0.5211F, -1.2915F, 0.0F, 0.0F));

		PartDefinition cube_r122 = leftLeg2.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(92, 51).addBox(-1.9F, -0.5F, -1.4F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2F, 0.3526F, 0.2482F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r123 = leftLeg2.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(109, 43).addBox(-1.9F, -1.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2F, 1.2304F, 1.8973F, 0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r124 = leftLeg2.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(81, 63).addBox(-1.9F, -0.5F, -1.2F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(1.2F, 0.3526F, 0.2482F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r125 = leftLeg2.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(47, 86).addBox(-1.9F, -1.0F, -1.25F, 2.0F, 7.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(1.2F, 9.6597F, -0.0125F, -0.2531F, 0.0F, 0.0F));

		PartDefinition cube_r126 = leftLeg2.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(72, 0).addBox(-1.9F, 0.0F, -1.0F, 2.0F, 11.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(1.2F, 4.7282F, 0.8127F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r127 = leftLeg2.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(97, 44).addBox(-1.9F, -1.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(1.2F, 3.2079F, 0.3786F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r128 = leftLeg2.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(7, 51).addBox(-0.9F, -7.0F, -0.525F, 2.0F, 15.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.2F, 7.6472F, -0.5117F, -0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r129 = leftLeg2.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(96, 25).addBox(0.1F, 0.0275F, -1.1625F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4F, 0.1471F, 0.6883F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r130 = leftLeg2.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(75, 79).addBox(0.1F, -0.0365F, -0.9927F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4F, 4.9718F, 0.5373F, -0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r131 = leftLeg2.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(22, 110).addBox(0.1F, -0.1725F, -0.457F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-2.4F, 2.1197F, 0.3582F, -0.1222F, 0.0F, 0.0F));

		PartDefinition leftLeg3 = leftLeg2.addOrReplaceChild("leftLeg3", CubeListBuilder.create().texOffs(13, 72).addBox(-2.0F, 0.0554F, -0.5239F, 3.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 15.6594F, -1.9094F, -1.5272F, 0.0F, 0.0F));

		PartDefinition cube_r132 = leftLeg3.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(55, 109).addBox(-1.2966F, -0.0473F, 0.0221F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0958F, 5.0425F, -0.5239F, 0.4363F, 0.0F, -0.1309F));

		PartDefinition cube_r133 = leftLeg3.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(10, 104).addBox(-1.2966F, -2.5522F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(1.9F, 3.5554F, -0.0239F, 0.0F, 0.0F, -0.1309F));

		PartDefinition leftFoot = leftLeg3.addOrReplaceChild("leftFoot", CubeListBuilder.create().texOffs(38, 46).addBox(-4.5F, -0.0746F, -3.9368F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.9788F, 7.9042F, -0.4811F, 1.806F, 0.0272F, -0.0342F));

		PartDefinition leftToes = leftFoot.addOrReplaceChild("leftToes", CubeListBuilder.create().texOffs(25, 20).addBox(-3.5F, -0.8F, -5.0F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.7254F, -3.9319F, -0.3017F, 0.0F, 0.0F));

		PartDefinition tail1 = hips.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.5764F, 4.6027F, -0.2422F, 0.0949F, 0.0211F));

		PartDefinition cube_r134 = tail1.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(25, 121).addBox(0.5F, -2.4129F, -2.2754F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(50, 114).addBox(0.5F, 0.0871F, -0.2754F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.5701F, 4.83F, 1.0559F, 0.0F, 0.0F));

		PartDefinition cube_r135 = tail1.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(47, 114).addBox(0.5F, -0.1129F, -0.5754F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -0.0686F, 7.5581F, 0.8378F, 0.0F, 0.0F));

		PartDefinition cube_r136 = tail1.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(52, 120).addBox(0.5F, -2.2323F, 0.9838F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -1.8205F, 5.7819F, -0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r137 = tail1.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(58, 120).addBox(0.5F, -1.4823F, -3.2162F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(66, 119).addBox(0.5F, -1.6823F, -1.2162F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(30, 117).addBox(0.5F, -2.0823F, 0.7838F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -1.6793F, 3.9874F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r138 = tail1.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(25, 28).addBox(0.0F, -1.9F, -3.9F, 1.0F, 2.0F, 8.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.5F, 0.3423F, 3.9843F, 0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r139 = tail1.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(55, 60).mirror().addBox(-2.0F, 0.0F, -1.0F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(59, 64).mirror().addBox(-2.0F, 0.0F, -3.0F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.5623F, 3.9423F, 0.1573F, 0.0517F, 0.0082F));

		PartDefinition cube_r140 = tail1.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(59, 64).addBox(0.0F, 0.0F, -3.0F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(55, 60).addBox(0.0F, 0.0F, -1.0F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.5623F, 3.9423F, 0.1573F, -0.0517F, -0.0082F));

		PartDefinition tail15 = tail1.addOrReplaceChild("tail15", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, -0.4577F, 8.1843F, 0.047F, 0.1286F, 0.0493F));

		PartDefinition cube_r141 = tail15.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(53, 114).addBox(0.0F, -0.2F, 0.0F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.3943F, 3.5672F, 0.7505F, 0.0F, 0.0F));

		PartDefinition cube_r142 = tail15.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(7, 112).addBox(0.5F, -0.1129F, -0.5754F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2117F, 1.4423F, 0.7941F, 0.0F, 0.0F));

		PartDefinition cube_r143 = tail15.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(127, 107).addBox(0.5F, -1.7823F, -0.1162F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.2614F, 2.6426F, -0.1178F, 0.0F, 0.0F));

		PartDefinition cube_r144 = tail15.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(91, 127).addBox(0.5F, -2.1073F, -0.2162F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.6138F, 0.7877F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r145 = tail15.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(71, 20).mirror().addBox(-2.0F, 0.0F, 5.0F, 2.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.1046F, -4.242F, 0.1573F, 0.0517F, 0.0082F));

		PartDefinition cube_r146 = tail15.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(71, 20).addBox(0.0F, 0.0F, 5.0F, 2.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -0.1046F, -4.242F, 0.1573F, -0.0517F, -0.0082F));

		PartDefinition cube_r147 = tail15.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(29, 60).addBox(0.0F, -1.9F, 4.1F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 0.8F, -4.2F, 0.1571F, 0.0F, 0.0F));

		PartDefinition tail = tail15.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offsetAndRotation(1.5F, -1.6155F, 4.5564F, 0.0088F, 0.0873F, 0.0008F));

		PartDefinition cube_r148 = tail.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(44, 28).mirror().addBox(-2.0F, 0.0F, -1.0F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, -0.0382F, 0.9544F, 0.1575F, 0.069F, 0.0109F));

		PartDefinition cube_r149 = tail.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(44, 28).addBox(0.0F, 0.0F, -1.0F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1F, -0.0382F, 0.9544F, 0.1575F, -0.069F, -0.0109F));

		PartDefinition cube_r150 = tail.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(0, 41).addBox(0.0F, -1.9F, 9.1F, 1.0F, 2.0F, 7.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-1.5F, 2.4308F, -8.8805F, 0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r151 = tail.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(109, 126).addBox(0.0F, 1.2F, -0.3F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -0.548F, 6.0799F, 0.8116F, 0.0F, 0.0F));

		PartDefinition cube_r152 = tail.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(18, 89).addBox(0.0F, -0.2F, 0.0F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.1364F, 3.7429F, 0.7941F, 0.0F, 0.0F));

		PartDefinition cube_r153 = tail.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(14, 51).addBox(0.0F, -0.7F, 0.0F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.903F, 1.7675F, 0.7505F, 0.0F, 0.0F));

		PartDefinition cube_r154 = tail.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(79, 126).addBox(0.5F, -1.8073F, -0.0162F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -1.4867F, 5.7705F, -0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r155 = tail.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(25, 126).addBox(0.5F, -1.3073F, -0.0162F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -1.6262F, 3.7753F, -0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r156 = tail.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(26, 87).addBox(0.5F, -1.4823F, -0.0162F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -1.2832F, 1.8025F, -0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r157 = tail.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(47, 82).addBox(0.5F, -1.5823F, -0.0162F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -1.0395F, -0.1826F, -0.096F, 0.0F, 0.0F));

		PartDefinition tail2 = tail.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.0F, -0.4624F, 6.8232F, 0.176F, -0.1289F, -0.0229F));

		PartDefinition cube_r158 = tail2.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(33, 127).addBox(0.0F, -2.0561F, -0.0316F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8424F, 7.0228F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r159 = tail2.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(127, 22).addBox(0.0F, -1.9561F, 0.0684F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0254F, 4.9307F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r160 = tail2.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(20, 127).addBox(0.0F, -1.7061F, -0.1316F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.1823F, 3.1376F, -0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r161 = tail2.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(127, 6).addBox(0.0F, -1.5811F, 0.0684F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.374F, 0.946F, -0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r162 = tail2.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(19, 39).addBox(-0.5F, -1.3F, -1.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.005F))
				.texOffs(0, 31).addBox(-0.5F, -1.9F, -1.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.426F, 1.046F, 0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r163 = tail2.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(0, 127).addBox(0.0F, 0.6F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0741F, 1.94F, 0.7505F, 0.0F, 0.0F));

		PartDefinition cube_r164 = tail2.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(115, 126).addBox(0.0F, 0.2F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1005F, 6.0433F, 0.8727F, 0.0F, 0.0F));

		PartDefinition cube_r165 = tail2.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(112, 126).addBox(0.0F, 0.9F, -0.2F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2458F, 3.5777F, 0.7592F, 0.0F, 0.0F));

		PartDefinition cube_r166 = tail2.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(17, 49).mirror().addBox(-0.9F, 0.0F, 1.0F, 1.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6F, -0.4564F, 0.0304F, 0.0175F, 0.0698F, 0.0012F));

		PartDefinition cube_r167 = tail2.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(17, 49).addBox(-0.1F, 0.0F, 1.0F, 1.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, -0.4564F, 0.0304F, 0.0175F, -0.0698F, -0.0012F));

		PartDefinition tail8 = tail2.addOrReplaceChild("tail8", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.7776F, 8.1476F, 0.0175F, -0.0873F, -0.0015F));

		PartDefinition cube_r168 = tail8.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(27, 68).addBox(-0.5F, -1.9F, 7.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.2035F, -7.1017F, 0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r169 = tail8.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(127, 88).addBox(0.0F, 0.2F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0245F, 3.9397F, 0.7941F, 0.0F, 0.0F));

		PartDefinition cube_r170 = tail8.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(88, 127).addBox(0.0F, 0.2F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0846F, 1.901F, 0.7505F, 0.0F, 0.0F));

		PartDefinition cube_r171 = tail8.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(85, 127).addBox(0.0F, 0.3F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.2422F, -0.1152F, 0.8029F, 0.0F, 0.0F));

		PartDefinition cube_r172 = tail8.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(126, 95).addBox(0.0F, -1.2061F, -0.0316F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5964F, 2.8984F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r173 = tail8.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(65, 105).addBox(0.0F, -1.2561F, -0.0316F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5964F, 0.8984F, -0.0436F, 0.0F, 0.0F));

		PartDefinition tail6 = tail8.addOrReplaceChild("tail6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1035F, 4.8984F, 0.0797F, -0.174F, -0.0138F));

		PartDefinition cube_r174 = tail6.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(79, 0).addBox(-0.5F, -1.9F, 12.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0992F, -12.0061F, 0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r175 = tail6.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(127, 49).addBox(0.0F, 0.0F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3951F, 3.0677F, 0.576F, 0.0F, 0.0F));

		PartDefinition cube_r176 = tail6.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(127, 45).addBox(0.0F, -0.2F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0426F, 1.0965F, 0.6632F, 0.0F, 0.0F));

		PartDefinition cube_r177 = tail6.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(127, 35).addBox(0.0F, -1.0061F, -0.0316F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.7008F, 1.9939F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r178 = tail6.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(127, 26).addBox(0.0F, -1.0561F, -0.1316F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.7008F, 0.0939F, -0.0349F, 0.0F, 0.0F));

		PartDefinition tail3 = tail6.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(9, 128).addBox(0.0F, -1.3468F, -0.102F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(57, 128).addBox(0.0F, -1.4968F, 1.898F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(128, 59).addBox(0.0F, -1.5968F, 3.898F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3267F, 3.9978F, -0.0176F, -0.1309F, 0.0023F));

		PartDefinition cube_r179 = tail3.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(82, 127).addBox(0.0F, -0.7F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.1036F, 3.2148F, 0.6196F, 0.0F, 0.0F));

		PartDefinition cube_r180 = tail3.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(127, 66).addBox(0.0F, -0.3F, -0.2F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.1338F, 0.8613F, 0.6283F, 0.0F, 0.0F));

		PartDefinition cube_r181 = tail3.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(64, 49).addBox(-0.5F, 0.1F, 0.2F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -0.834F, -0.3037F, 0.0524F, 0.0F, 0.0F));

		PartDefinition tail7 = tail3.addOrReplaceChild("tail7", CubeListBuilder.create().texOffs(15, 128).addBox(0.0F, -0.798F, 0.9119F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(28, 128).addBox(0.0F, -0.748F, 2.9119F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8488F, 4.9861F, -0.0179F, -0.2181F, 0.0039F));

		PartDefinition cube_r182 = tail7.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(79, 6).addBox(-0.5F, 0.1F, 5.2F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 0.0148F, -5.2897F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r183 = tail7.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(12, 128).addBox(0.0F, 0.4F, -0.2F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4125F, 1.9014F, 0.5323F, 0.0F, 0.0F));

		PartDefinition cube_r184 = tail7.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(127, 84).addBox(0.0F, -0.6F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.6F, 0.2F, 0.5323F, 0.0F, 0.0F));

		PartDefinition tail9 = tail7.addOrReplaceChild("tail9", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1099F, 3.8437F, -0.0709F, -0.1741F, 0.0123F));

		PartDefinition cube_r185 = tail9.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(34, 52).addBox(-0.5F, 0.1F, 9.2F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -0.0951F, -9.1335F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r186 = tail9.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(51, 128).addBox(0.0F, -0.625F, 2.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(36, 128).addBox(0.0F, -0.675F, 0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2579F, 0.5682F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r187 = tail9.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(48, 128).addBox(0.0F, -0.2F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.152F, 4.4886F, 0.4276F, 0.0F, 0.0F));

		PartDefinition cube_r188 = tail9.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(128, 41).addBox(0.0F, -0.2F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3096F, 2.4724F, 0.4887F, 0.0F, 0.0F));

		PartDefinition cube_r189 = tail9.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(39, 128).addBox(0.0F, -0.2F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.5646F, 0.4787F, 0.576F, 0.0F, 0.0F));

		PartDefinition tail4 = tail9.addOrReplaceChild("tail4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.3811F, 5.9106F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r190 = tail4.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(128, 56).addBox(0.0F, 2.3F, 5.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(54, 128).addBox(0.0F, 1.4F, 3.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(128, 53).addBox(0.0F, 0.6F, 1.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.5331F, -1.4219F, 0.4276F, 0.0F, 0.0F));

		PartDefinition cube_r191 = tail4.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(49, 52).addBox(-0.5F, 0.0F, -0.2F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4209F, 0.2316F, -0.0349F, 0.0F, 0.0F));

		PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create().texOffs(63, 25).addBox(-0.5F, -1.0076F, 0.0188F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 0.7471F, 5.8912F, -0.1226F, 0.0866F, -0.0107F));

		PartDefinition cube_r192 = tail5.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(34, 49).addBox(0.0F, 3.2F, 7.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2519F, -7.3717F, 0.4276F, 0.0F, 0.0F));

		PartDefinition tail10 = tail5.addOrReplaceChild("tail10", CubeListBuilder.create().texOffs(65, 13).addBox(-0.5F, -0.5698F, -0.0226F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -0.4379F, 5.0414F, -0.0528F, 0.1307F, -0.0069F));

		PartDefinition tail11 = tail10.addOrReplaceChild("tail11", CubeListBuilder.create().texOffs(14, 65).addBox(-0.5F, -0.5698F, -0.0226F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, -0.0542F, 0.2614F, -0.014F));

		PartDefinition tail12 = tail11.addOrReplaceChild("tail12", CubeListBuilder.create().texOffs(55, 66).addBox(-0.5F, -0.0698F, -0.0226F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -0.5F, 5.0F, -0.143F, 0.216F, -0.0308F));

		PartDefinition tail13 = tail12.addOrReplaceChild("tail13", CubeListBuilder.create().texOffs(0, 68).addBox(-0.5F, -0.0698F, -0.0226F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, -0.044F, 0.1308F, -0.0057F));

		PartDefinition tail14 = tail13.addOrReplaceChild("tail14", CubeListBuilder.create().texOffs(14, 57).addBox(-0.5F, -0.0698F, -0.0226F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, -0.088F, 0.1304F, -0.0115F));

		PartDefinition bone = tail1.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0F, -8.9064F, 11.5992F));

		PartDefinition body = hips.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -1.1628F, -4.1022F, 0.0268F, -0.2181F, -0.0058F));

		PartDefinition cube_r193 = body.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(0, 105).addBox(-0.5F, -1.9522F, 1.9886F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -1.4213F, -5.8697F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r194 = body.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(42, 60).addBox(-1.0F, 0.0F, 2.9F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.5F, -1.669F, -8.7704F, -0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r195 = body.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(0, 22).addBox(-2.5F, -5.5381F, 0.8948F, 7.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 14.7465F, -8.7032F, -0.2793F, 0.0F, 0.0F));

		PartDefinition cube_r196 = body.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(115, 91).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.269F, -2.8704F, -0.1688F, -0.0476F, -0.4898F));

		PartDefinition cube_r197 = body.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(116, 81).mirror().addBox(-3.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.269F, -2.8704F, -0.1332F, -0.1143F, -0.9226F));

		PartDefinition cube_r198 = body.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(116, 81).addBox(1.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.269F, -2.8704F, -0.1332F, 0.1143F, 0.9226F));

		PartDefinition cube_r199 = body.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(115, 91).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.269F, -2.8704F, -0.1688F, 0.0476F, 0.4898F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create().texOffs(23, 0).addBox(-0.5F, -0.2003F, -9.0764F, 1.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.294F, -5.7704F, 0.0704F, 0.1306F, 0.0092F));

		PartDefinition cube_r200 = body2.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(73, 105).addBox(0.0F, -2.0018F, -0.2627F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.181F, -0.771F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r201 = body2.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(104, 41).addBox(0.0F, -2.1122F, -2.0627F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.181F, -1.971F, -0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r202 = body2.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(60, 105).addBox(0.0F, -2.0617F, 2.1386F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(127, 115).addBox(0.0F, -1.8617F, 0.1386F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0995F, -9.1714F, 0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r203 = body2.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(77, 53).mirror().addBox(-8.6882F, -2.8327F, -0.5F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7497F, -5.9764F, 0.0385F, 0.2144F, -1.3938F));

		PartDefinition cube_r204 = body2.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(114, 75).mirror().addBox(-3.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7497F, -5.9764F, 0.1526F, 0.156F, -0.7926F));

		PartDefinition cube_r205 = body2.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(114, 77).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7497F, -5.9764F, 0.2037F, 0.0774F, -0.3603F));

		PartDefinition cube_r206 = body2.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(112, 83).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7497F, -8.4764F, 0.2928F, 0.1143F, -0.3172F));

		PartDefinition cube_r207 = body2.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(112, 85).mirror().addBox(-3.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7497F, -8.4764F, 0.219F, 0.2265F, -0.7454F));

		PartDefinition cube_r208 = body2.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(63, 32).mirror().addBox(-9.6882F, -2.8327F, -0.5F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7497F, -8.4764F, 0.0524F, 0.3095F, -1.3556F));

		PartDefinition cube_r209 = body2.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(93, 23).mirror().addBox(-6.6882F, -2.8327F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7997F, -2.9764F, -0.008F, 0.0468F, -1.4493F));

		PartDefinition cube_r210 = body2.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(83, 114).mirror().addBox(-3.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7997F, -2.9764F, 0.0196F, 0.0432F, -0.8553F));

		PartDefinition cube_r211 = body2.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(114, 96).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7997F, -2.9764F, 0.036F, 0.0309F, -0.4188F));

		PartDefinition cube_r212 = body2.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(113, 66).mirror().addBox(-4.6882F, -2.8327F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7997F, -0.0764F, -0.0133F, 0.0035F, -1.4494F));

		PartDefinition cube_r213 = body2.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(116, 43).mirror().addBox(-3.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7997F, -0.0764F, -0.0091F, 0.0103F, -0.8561F));

		PartDefinition cube_r214 = body2.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(116, 79).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7997F, -0.0764F, -0.0039F, 0.0131F, -0.4197F));

		PartDefinition cube_r215 = body2.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(116, 79).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7997F, -0.0764F, -0.0039F, -0.0131F, 0.4197F));

		PartDefinition cube_r216 = body2.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(116, 43).addBox(1.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7997F, -0.0764F, -0.0091F, -0.0103F, 0.8561F));

		PartDefinition cube_r217 = body2.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(113, 66).addBox(2.6881F, -2.8327F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7997F, -0.0764F, -0.0133F, -0.0035F, 1.4494F));

		PartDefinition cube_r218 = body2.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(114, 96).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7997F, -2.9764F, 0.036F, -0.0309F, 0.4188F));

		PartDefinition cube_r219 = body2.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(44, 0).addBox(-3.5F, -2.0F, -3.0F, 7.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 12.9542F, -6.3666F, -0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r220 = body2.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(0, 13).addBox(-3.5F, -3.0F, 0.0F, 7.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 12.9419F, -6.4873F, -0.1833F, 0.0F, 0.0F));

		PartDefinition cube_r221 = body2.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(83, 114).addBox(1.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7997F, -2.9764F, 0.0196F, -0.0432F, 0.8553F));

		PartDefinition cube_r222 = body2.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(93, 23).addBox(2.6881F, -2.8327F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7997F, -2.9764F, -0.008F, -0.0468F, 1.4493F));

		PartDefinition cube_r223 = body2.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(63, 32).addBox(2.6881F, -2.8327F, -0.5F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7497F, -8.4764F, 0.0524F, -0.3095F, 1.3556F));

		PartDefinition cube_r224 = body2.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(112, 85).addBox(1.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7497F, -8.4764F, 0.219F, -0.2265F, 0.7454F));

		PartDefinition cube_r225 = body2.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(112, 83).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7497F, -8.4764F, 0.2928F, -0.1143F, 0.3172F));

		PartDefinition cube_r226 = body2.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(114, 77).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7497F, -5.9764F, 0.2037F, -0.0774F, 0.3603F));

		PartDefinition cube_r227 = body2.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(114, 75).addBox(1.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7497F, -5.9764F, 0.1526F, -0.156F, 0.7926F));

		PartDefinition cube_r228 = body2.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(77, 53).addBox(2.6881F, -2.8327F, -0.5F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7497F, -5.9764F, 0.0385F, -0.2144F, 1.3938F));

		PartDefinition chest = body2.addOrReplaceChild("chest", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.1396F, -9.0331F, 0.0704F, 0.1306F, 0.0092F));

		PartDefinition cube_r229 = chest.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(0, 87).addBox(-0.5F, -2.2141F, -0.0945F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 2.0661F, -3.0179F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r230 = chest.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(55, 120).addBox(0.0F, -1.7306F, -0.1325F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0661F, -1.9179F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r231 = chest.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(128, 62).addBox(0.0F, -1.0967F, -0.0424F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0194F, -3.9774F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r232 = chest.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(59, 45).addBox(-4.829F, -0.1081F, -1.5882F, 6.0F, 1.0F, 2.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(1.829F, 9.7142F, -5.5946F, -0.4887F, 0.0F, 0.0F));

		PartDefinition cube_r233 = chest.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(50, 25).mirror().addBox(-4.6F, 0.0F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.6066F, 10.3926F, -5.1595F, -0.479F, 1.0249F, -0.4582F));

		PartDefinition cube_r234 = chest.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(99, 10).mirror().addBox(-2.3F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.797F, 10.3232F, -5.4835F, -0.6073F, 1.0324F, -0.0811F));

		PartDefinition cube_r235 = chest.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(59, 38).mirror().addBox(-1.7273F, 0.1227F, -5.7478F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.829F, 9.7142F, -5.5946F, -0.6411F, -0.3953F, 0.2798F));

		PartDefinition cube_r236 = chest.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(114, 98).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.8161F, -1.6179F, 0.2616F, 0.0942F, -0.269F));

		PartDefinition cube_r237 = chest.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(112, 114).mirror().addBox(-3.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.8161F, -1.6179F, 0.1986F, 0.1953F, -0.6982F));

		PartDefinition cube_r238 = chest.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(44, 36).mirror().addBox(-11.6882F, -2.8327F, -0.5F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.8161F, -1.6179F, 0.054F, 0.2725F, -1.3037F));

		PartDefinition cube_r239 = chest.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(50, 21).mirror().addBox(-11.6882F, -2.8327F, -0.5F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7661F, -3.5179F, 0.0622F, 0.2879F, -1.3553F));

		PartDefinition cube_r240 = chest.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(0, 115).mirror().addBox(-3.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7661F, -3.5179F, 0.2142F, 0.2035F, -0.749F));

		PartDefinition cube_r241 = chest.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(115, 7).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7661F, -3.5179F, 0.2789F, 0.0953F, -0.3212F));

		PartDefinition cube_r242 = chest.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(50, 23).mirror().addBox(-10.6882F, -2.8327F, -0.5F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 1.1661F, -5.4179F, 0.0857F, 0.353F, -1.3853F));

		PartDefinition cube_r243 = chest.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(115, 9).mirror().addBox(-3.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 1.1661F, -5.4179F, 0.2711F, 0.2441F, -0.7738F));

		PartDefinition cube_r244 = chest.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(20, 115).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 1.1661F, -5.4179F, 0.3466F, 0.1095F, -0.3517F));

		PartDefinition cube_r245 = chest.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(115, 23).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 1.1661F, -7.4179F, 0.3901F, 0.1406F, -0.3632F));

		PartDefinition cube_r246 = chest.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(115, 25).mirror().addBox(-3.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 1.1661F, -7.4179F, 0.2987F, 0.2902F, -0.7834F));

		PartDefinition cube_r247 = chest.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(79, 55).mirror().addBox(-8.6882F, -2.8327F, -0.5F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 1.1661F, -7.4179F, 0.0804F, 0.406F, -1.4042F));

		PartDefinition cube_r248 = chest.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(79, 55).addBox(2.6881F, -2.8327F, -0.5F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.1661F, -7.4179F, 0.0804F, -0.406F, 1.4042F));

		PartDefinition cube_r249 = chest.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(115, 25).addBox(1.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.1661F, -7.4179F, 0.2987F, -0.2902F, 0.7834F));

		PartDefinition cube_r250 = chest.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(115, 23).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.1661F, -7.4179F, 0.3901F, -0.1406F, 0.3632F));

		PartDefinition cube_r251 = chest.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(127, 119).addBox(0.0F, -1.5926F, 0.7163F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3661F, -8.8179F, -0.2967F, 0.0F, 0.0F));

		PartDefinition cube_r252 = chest.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(20, 115).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.1661F, -5.4179F, 0.3466F, -0.1095F, 0.3517F));

		PartDefinition cube_r253 = chest.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(115, 9).addBox(1.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.1661F, -5.4179F, 0.2711F, -0.2441F, 0.7738F));

		PartDefinition cube_r254 = chest.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(50, 23).addBox(2.6881F, -2.8327F, -0.5F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.1661F, -5.4179F, 0.0857F, -0.353F, 1.3853F));

		PartDefinition cube_r255 = chest.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(115, 7).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7661F, -3.5179F, 0.2789F, -0.0953F, 0.3212F));

		PartDefinition cube_r256 = chest.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(0, 115).addBox(1.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7661F, -3.5179F, 0.2142F, -0.2035F, 0.749F));

		PartDefinition cube_r257 = chest.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(50, 21).addBox(2.6881F, -2.8327F, -0.5F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7661F, -3.5179F, 0.0622F, -0.2879F, 1.3553F));

		PartDefinition cube_r258 = chest.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(44, 36).addBox(2.6881F, -2.8327F, -0.5F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.8161F, -1.6179F, 0.054F, -0.2725F, 1.3037F));

		PartDefinition cube_r259 = chest.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(112, 114).addBox(1.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.8161F, -1.6179F, 0.1986F, -0.1953F, 0.6982F));

		PartDefinition cube_r260 = chest.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(38, 39).addBox(-3.0F, -3.5F, -5.5F, 6.0F, 2.0F, 4.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 14.279F, -0.2326F, -0.3403F, 0.0F, 0.0F));

		PartDefinition cube_r261 = chest.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(114, 98).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.8161F, -1.6179F, 0.2616F, -0.0942F, 0.269F));

		PartDefinition cube_r262 = chest.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(60, 128).addBox(0.0F, -1.2127F, -0.0632F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3661F, -6.0179F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r263 = chest.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(59, 38).addBox(-0.2727F, 0.1227F, -5.7478F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.829F, 9.7142F, -5.5946F, -0.6411F, 0.3953F, -0.2798F));

		PartDefinition cube_r264 = chest.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(99, 10).addBox(-0.7F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.797F, 10.3232F, -5.4835F, -0.6073F, -1.0324F, 0.0811F));

		PartDefinition cube_r265 = chest.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(50, 25).addBox(-0.4F, 0.0F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6066F, 10.3926F, -5.1595F, -0.479F, -1.0249F, 0.4582F));

		PartDefinition cube_r266 = chest.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(64, 73).addBox(-2.829F, 0.1227F, -5.4123F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(1.829F, 9.7142F, -5.5946F, -0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r267 = chest.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(50, 12).addBox(-0.5F, -0.1119F, -5.8679F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.0F, -0.0339F, -3.1179F, 0.0524F, 0.0F, 0.0F));

		PartDefinition bone2 = chest.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(3.3575F, 4.5541F, -6.3565F, -0.0353F, 0.0981F, -0.1959F));

		PartDefinition cube_r268 = bone2.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(121, 39).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.451F, -3.8604F, 3.6267F, 1.7802F, -0.0009F, -0.0174F));

		PartDefinition cube_r269 = bone2.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(33, 121).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.4337F, -4.8435F, 3.8089F, 1.3875F, -0.0009F, -0.0174F));

		PartDefinition cube_r270 = bone2.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(68, 66).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4893F, -1.8692F, -0.3324F, 0.8203F, -0.0009F, -0.0174F));

		PartDefinition cube_r271 = bone2.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(80, 79).addBox(-0.5F, -1.075F, -1.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.5425F, 1.129F, -1.4111F, 0.8814F, -0.0009F, -0.0174F));

		PartDefinition cube_r272 = bone2.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(87, 25).addBox(-0.4296F, -0.6006F, -2.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0689F, 3.0977F, -2.6506F, -0.0123F, 0.5095F, 1.4912F));

		PartDefinition cube_r273 = bone2.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(90, 7).addBox(-0.2586F, -1.3693F, -2.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-1.0689F, 3.0977F, -2.6506F, -0.2F, 0.472F, 1.0971F));

		PartDefinition cube_r274 = bone2.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(104, 72).addBox(-1.1114F, -1.6093F, -1.97F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8876F, 3.021F, -2.6742F, 0.1013F, 0.4221F, 0.5083F));

		PartDefinition cube_r275 = bone2.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(118, 58).addBox(-0.5F, -2.5F, 0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.2175F, 3.7942F, -2.4934F, 0.4504F, 0.4221F, 0.5083F));

		PartDefinition cube_r276 = bone2.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(32, 110).addBox(-1.1114F, -2.2749F, -0.6964F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.8876F, 3.021F, -2.6742F, 1.0613F, 0.4221F, 0.5083F));

		PartDefinition bone4 = chest.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.3575F, 4.5541F, -6.3565F, -0.0353F, -0.0981F, 0.1959F));

		PartDefinition cube_r277 = bone4.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(121, 39).mirror().addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.451F, -3.8604F, 3.6267F, 1.7802F, 0.0009F, 0.0174F));

		PartDefinition cube_r278 = bone4.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(33, 121).mirror().addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.4337F, -4.8435F, 3.8089F, 1.3875F, 0.0009F, 0.0174F));

		PartDefinition cube_r279 = bone4.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(68, 66).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4893F, -1.8692F, -0.3324F, 0.8203F, 0.0009F, 0.0174F));

		PartDefinition cube_r280 = bone4.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(80, 79).mirror().addBox(-0.5F, -1.075F, -1.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.5425F, 1.129F, -1.4111F, 0.8814F, 0.0009F, 0.0174F));

		PartDefinition cube_r281 = bone4.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(87, 25).mirror().addBox(-0.5704F, -0.6006F, -2.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.0689F, 3.0977F, -2.6506F, -0.0123F, -0.5095F, -1.4912F));

		PartDefinition cube_r282 = bone4.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(90, 7).mirror().addBox(-0.7414F, -1.3693F, -2.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(1.0689F, 3.0977F, -2.6506F, -0.2F, -0.472F, -1.0971F));

		PartDefinition cube_r283 = bone4.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(104, 72).mirror().addBox(0.1114F, -1.6093F, -1.97F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.8876F, 3.021F, -2.6742F, 0.1013F, -0.4221F, -0.5083F));

		PartDefinition cube_r284 = bone4.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(118, 58).mirror().addBox(-0.5F, -2.5F, 0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(0.2175F, 3.7942F, -2.4934F, 0.4504F, -0.4221F, -0.5083F));

		PartDefinition cube_r285 = bone4.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(32, 110).mirror().addBox(0.1114F, -2.2749F, -0.6964F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.8876F, 3.021F, -2.6742F, 1.0613F, -0.4221F, -0.5083F));

		PartDefinition leftArm1 = chest.addOrReplaceChild("leftArm1", CubeListBuilder.create(), PartPose.offsetAndRotation(4.5159F, 8.6534F, -8.3589F, -0.594F, 0.0789F, -0.671F));

		PartDefinition cube_r286 = leftArm1.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(123, 42).addBox(-0.5F, -1.6F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(123, 3).addBox(-0.5F, -1.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.2706F, 0.9418F, -0.5192F, -0.06F, -0.7676F, 0.1498F));

		PartDefinition cube_r287 = leftArm1.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(123, 0).addBox(-0.5F, 0.7F, 0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2706F, 0.9418F, -0.5192F, -0.6272F, -0.7676F, 0.1498F));

		PartDefinition cube_r288 = leftArm1.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(92, 117).addBox(-0.5F, -0.7F, -0.175F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2706F, 0.9418F, -0.5192F, -0.2782F, -0.7676F, 0.1498F));

		PartDefinition cube_r289 = leftArm1.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(87, 117).addBox(6.0F, -1.3842F, 0.0838F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5F, 0.9847F, -1.1107F, -0.2895F, -0.0786F, -0.067F));

		PartDefinition cube_r290 = leftArm1.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(69, 123).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 6.8628F, 2.116F, 1.6406F, 0.0F, 0.0F));

		PartDefinition cube_r291 = leftArm1.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(123, 63).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.8925F, 1.8741F, 0.2443F, 0.0F, 0.0F));

		PartDefinition cube_r292 = leftArm1.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(107, 110).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, 3.5586F, -0.2597F, 0.4189F, 0.0F, 0.0F));

		PartDefinition cube_r293 = leftArm1.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(102, 110).addBox(-0.5F, 0.1F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.4219F, -0.1138F, 0.1134F, 0.0F, 0.0F));

		PartDefinition leftArm2 = leftArm1.addOrReplaceChild("leftArm2", CubeListBuilder.create().texOffs(69, 85).addBox(-0.8F, -1.2307F, -0.4734F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(74, 91).addBox(-0.8F, -0.2307F, -1.5734F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2713F, 8.357F, 1.49F, -1.1304F, -0.3321F, -0.1109F));

		PartDefinition leftHand = leftArm2.addOrReplaceChild("leftHand", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0924F, 6.9417F, 0.3017F, 0.3054F, 0.0F, 0.1745F));

		PartDefinition cube_r294 = leftHand.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(0, 75).addBox(0.0F, -2.5F, -0.2F, 1.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.5F, -1.4F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r295 = leftHand.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(29, 82).addBox(-1.0F, -0.2F, -0.6F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-1.0F, 0.2031F, -1.2796F, -0.3142F, 0.0F, 0.0F));

		PartDefinition rightArm1 = chest.addOrReplaceChild("rightArm1", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.5159F, 8.6534F, -8.3589F, -0.3094F, -0.6847F, 0.7209F));

		PartDefinition cube_r296 = rightArm1.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(115, 123).addBox(-0.5F, -1.6F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(110, 123).addBox(-0.5F, -1.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.2706F, 0.9418F, -0.5192F, -0.06F, 0.7676F, -0.1498F));

		PartDefinition cube_r297 = rightArm1.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(123, 104).addBox(-0.5F, 0.7F, 0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2706F, 0.9418F, -0.5192F, -0.6272F, 0.7676F, -0.1498F));

		PartDefinition cube_r298 = rightArm1.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(15, 118).addBox(-0.5F, -0.7F, -0.175F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2706F, 0.9418F, -0.5192F, -0.2782F, 0.7676F, -0.1498F));

		PartDefinition cube_r299 = rightArm1.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(5, 118).addBox(-7.0F, -1.3842F, 0.0838F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.5F, 0.9847F, -1.1107F, -0.2895F, 0.0786F, 0.067F));

		PartDefinition cube_r300 = rightArm1.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(123, 101).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 6.8628F, 2.116F, 1.6406F, 0.0F, 0.0F));

		PartDefinition cube_r301 = rightArm1.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(123, 98).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.8925F, 1.8741F, 0.2443F, 0.0F, 0.0F));

		PartDefinition cube_r302 = rightArm1.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(72, 111).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, 3.5586F, -0.2597F, 0.4189F, 0.0F, 0.0F));

		PartDefinition cube_r303 = rightArm1.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(60, 111).addBox(-0.5F, 0.1F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.4219F, -0.1138F, 0.1134F, 0.0F, 0.0F));

		PartDefinition rightArm2 = rightArm1.addOrReplaceChild("rightArm2", CubeListBuilder.create().texOffs(21, 87).addBox(-0.2F, -1.2307F, -0.4734F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(35, 93).addBox(-0.2F, -0.2307F, -1.5734F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.2713F, 8.357F, 1.49F, -1.4576F, 0.7965F, -0.0995F));

		PartDefinition rightHand = rightArm2.addOrReplaceChild("rightHand", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0924F, 6.9417F, 0.3017F, 0.303F, -0.0393F, -0.0496F));

		PartDefinition cube_r304 = rightHand.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(22, 75).addBox(-1.0F, -2.5F, -0.2F, 1.0F, 9.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 2.5F, -1.4F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r305 = rightHand.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(62, 85).addBox(-1.0F, -0.2F, -0.6F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(1.0F, 0.2031F, -1.2796F, -0.4451F, 0.0F, 0.0F));

		PartDefinition neck1 = chest.addOrReplaceChild("neck1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.9969F, -8.8483F, -0.3875F, 0.1166F, -0.0597F));

		PartDefinition cube_r306 = neck1.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(63, 128).addBox(0.0F, -0.8459F, -0.016F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5304F, -1.0177F, 0.3752F, 0.0F, 0.0F));

		PartDefinition cube_r307 = neck1.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(94, 31).mirror().addBox(-6.6882F, -2.8327F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.1692F, -0.2696F, 0.4335F, 1.0111F, -1.3806F));

		PartDefinition cube_r308 = neck1.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(27, 115).mirror().addBox(-3.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.1692F, -0.2696F, 0.9392F, 0.616F, -0.7096F));

		PartDefinition cube_r309 = neck1.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(115, 27).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.1692F, -0.2696F, 1.0506F, 0.2478F, -0.4493F));

		PartDefinition cube_r310 = neck1.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(115, 27).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.1692F, -0.2696F, 1.0506F, -0.2478F, 0.4493F));

		PartDefinition cube_r311 = neck1.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(27, 115).addBox(1.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.1692F, -0.2696F, 0.9392F, -0.616F, 0.7096F));

		PartDefinition cube_r312 = neck1.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(94, 31).addBox(2.6881F, -2.8327F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.1692F, -0.2696F, 0.4335F, -1.0111F, 1.3806F));

		PartDefinition cube_r313 = neck1.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(9, 89).addBox(-0.5F, -0.7F, 3.1F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 1.6719F, -5.6579F, 0.3142F, 0.0F, 0.0F));

		PartDefinition neck2 = neck1.addOrReplaceChild("neck2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.9438F, -2.3258F, 0.4773F, 0.0378F, 0.1174F));

		PartDefinition cube_r314 = neck2.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(128, 78).addBox(0.0F, -0.4816F, -0.0991F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.1431F, -0.7163F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r315 = neck2.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(115, 35).mirror().addBox(-1.9081F, 0.0181F, -0.4755F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.0878F, -0.5629F, 0.7627F, 0.5723F, -0.7164F));

		PartDefinition cube_r316 = neck2.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(94, 33).mirror().addBox(-5.737F, -0.79F, -0.4755F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.0878F, -0.5629F, 0.4552F, 0.8276F, -1.1849F));

		PartDefinition cube_r317 = neck2.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(94, 33).addBox(1.737F, -0.79F, -0.4755F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.0878F, -0.5629F, 0.4552F, -0.8276F, 1.1849F));

		PartDefinition cube_r318 = neck2.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(115, 35).addBox(-0.0919F, 0.0181F, -0.4755F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.0878F, -0.5629F, 0.7627F, -0.5723F, 0.7164F));

		PartDefinition cube_r319 = neck2.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(36, 87).addBox(-0.5F, 1.4F, 5.2F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.3859F, -7.7876F, -0.1222F, 0.0F, 0.0F));

		PartDefinition neck5 = neck2.addOrReplaceChild("neck5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.3606F, -2.3471F, -0.176F, 0.1289F, -0.0229F));

		PartDefinition cube_r320 = neck5.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(89, 12).addBox(-0.5F, 1.4F, 3.2F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -2.9754F, -5.9788F, -0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r321 = neck5.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(94, 55).mirror().addBox(-5.7911F, -0.3926F, -0.2462F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.2903F, -0.9743F, -0.2818F, 1.1642F, -1.6841F));

		PartDefinition cube_r322 = neck5.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(117, 93).mirror().addBox(-1.7892F, 0.4011F, -0.2462F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.2903F, -0.9743F, 0.6495F, 1.0735F, -0.6662F));

		PartDefinition cube_r323 = neck5.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(115, 37).mirror().addBox(-1.7892F, 0.4011F, -0.2462F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.2903F, -2.9742F, 0.531F, 1.0218F, -0.7689F));

		PartDefinition cube_r324 = neck5.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(100, 82).mirror().addBox(-4.7911F, -0.3926F, -0.2462F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.2903F, -2.9742F, -0.2627F, 1.0861F, -1.6669F));

		PartDefinition cube_r325 = neck5.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(100, 82).addBox(1.7911F, -0.3926F, -0.2462F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.2903F, -2.9742F, -0.2627F, -1.0861F, 1.6669F));

		PartDefinition cube_r326 = neck5.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(115, 37).addBox(-0.2108F, 0.4011F, -0.2462F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.2903F, -2.9742F, 0.531F, -1.0218F, 0.7689F));

		PartDefinition cube_r327 = neck5.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(117, 93).addBox(-0.2108F, 0.4011F, -0.2462F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.2903F, -0.9743F, 0.6495F, -1.0735F, 0.6662F));

		PartDefinition cube_r328 = neck5.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(94, 55).addBox(1.7911F, -0.3926F, -0.2462F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.2903F, -0.9743F, -0.2818F, -1.1642F, 1.6841F));

		PartDefinition cube_r329 = neck5.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(128, 70).addBox(0.0F, -1.4566F, -0.1491F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6059F, -2.9414F, -0.2705F, 0.0F, 0.0F));

		PartDefinition cube_r330 = neck5.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(94, 128).addBox(0.0F, -0.6566F, -0.1491F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8842F, -0.9608F, -0.0349F, 0.0F, 0.0F));

		PartDefinition neck4 = neck5.addOrReplaceChild("neck4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.0819F, -2.7815F, -0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r331 = neck4.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(115, 46).mirror().addBox(-1.7659F, 0.3925F, -0.2552F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.2153F, -1.9127F, 0.6221F, 0.9947F, -0.6856F));

		PartDefinition cube_r332 = neck4.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(115, 48).mirror().addBox(-3.7663F, -0.3906F, -0.2552F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.2153F, -1.9127F, -0.1495F, 1.1066F, -1.5599F));

		PartDefinition cube_r333 = neck4.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(115, 50).mirror().addBox(-1.7659F, 0.3925F, -0.2552F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.2153F, -3.7127F, 0.5741F, 0.972F, -0.7256F));

		PartDefinition cube_r334 = neck4.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(103, 29).mirror().addBox(-4.7663F, -0.3906F, -0.2552F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.2153F, -3.7127F, -0.1503F, 1.0717F, -1.5606F));

		PartDefinition cube_r335 = neck4.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(103, 29).addBox(1.7663F, -0.3906F, -0.2552F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.2153F, -3.7127F, -0.1503F, -1.0717F, 1.5606F));

		PartDefinition cube_r336 = neck4.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(115, 50).addBox(-0.2341F, 0.3925F, -0.2552F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.2153F, -3.7127F, 0.5741F, -0.972F, 0.7256F));

		PartDefinition cube_r337 = neck4.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(115, 48).addBox(1.7663F, -0.3906F, -0.2552F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.2153F, -1.9127F, -0.1495F, -1.1066F, 1.5599F));

		PartDefinition cube_r338 = neck4.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(115, 46).addBox(-0.2341F, 0.3925F, -0.2552F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.2153F, -1.9127F, 0.6221F, -0.9947F, 0.6856F));

		PartDefinition cube_r339 = neck4.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(3, 128).addBox(0.0F, -0.9677F, -0.0582F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.4916F, -3.9212F, -0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r340 = neck4.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(128, 0).addBox(0.0F, -0.8677F, -0.0582F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.2697F, -1.931F, 0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r341 = neck4.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(29, 75).addBox(-0.5F, 1.4F, 0.2F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.9504F, -3.9173F, -0.1222F, 0.0F, 0.0F));

		PartDefinition neck3 = neck4.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.5407F, -3.7757F, 0.3187F, 0.1659F, 0.0544F));

		PartDefinition cube_r342 = neck3.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(115, 52).mirror().addBox(-1.8547F, 0.4809F, -0.6322F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, -1.3534F, -3.4609F, 0.416F, 0.6757F, -1.0136F));

		PartDefinition cube_r343 = neck3.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(61, 117).mirror().addBox(-3.8842F, -0.348F, -0.6322F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, -1.3534F, -3.4609F, 0.0301F, 0.7755F, -1.5857F));

		PartDefinition cube_r344 = neck3.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(115, 68).mirror().addBox(-1.8351F, 0.472F, -0.617F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, -0.6534F, -1.6609F, 0.3306F, 0.5553F, -1.0103F));

		PartDefinition cube_r345 = neck3.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(115, 70).mirror().addBox(-3.8627F, -0.3478F, -0.617F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, -0.6534F, -1.6609F, 0.0339F, 0.6365F, -1.5305F));

		PartDefinition cube_r346 = neck3.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(115, 70).addBox(1.8627F, -0.3478F, -0.617F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -0.6534F, -1.6609F, 0.0339F, -0.6365F, 1.5305F));

		PartDefinition cube_r347 = neck3.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(115, 68).addBox(-0.1649F, 0.472F, -0.617F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -0.6534F, -1.6609F, 0.3306F, -0.5553F, 1.0103F));

		PartDefinition cube_r348 = neck3.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(61, 117).addBox(1.8842F, -0.348F, -0.6322F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -1.3534F, -3.4609F, 0.0301F, -0.7755F, 1.5857F));

		PartDefinition cube_r349 = neck3.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(115, 52).addBox(-0.1453F, 0.4809F, -0.6322F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -1.3534F, -3.4609F, 0.416F, -0.6757F, 1.0136F));

		PartDefinition cube_r350 = neck3.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(73, 128).addBox(0.5F, -0.1458F, -1.1223F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -2.6168F, -1.9379F, -0.4189F, 0.0F, 0.0F));

		PartDefinition cube_r351 = neck3.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(6, 128).addBox(0.5F, -0.869F, -0.9772F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -1.3795F, -0.4528F, -0.5323F, 0.0F, 0.0F));

		PartDefinition cube_r352 = neck3.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(40, 75).addBox(0.0F, 1.0F, -5.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.5F, -1.3168F, 1.7621F, -0.48F, 0.0F, 0.0F));

		PartDefinition neck = neck3.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -2.6216F, -3.0653F, -0.0961F, 0.0434F, -0.0042F));

		PartDefinition cube_r353 = neck.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(115, 87).mirror().addBox(-1.6988F, 0.3663F, -0.6156F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 1.4057F, -1.5945F, 0.8154F, 0.9709F, -0.7645F));

		PartDefinition cube_r354 = neck.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(115, 89).mirror().addBox(-3.6944F, -0.3859F, -0.6156F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 1.4057F, -1.5945F, 0.0612F, 1.1726F, -1.6082F));

		PartDefinition cube_r355 = neck.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(115, 89).addBox(1.6944F, -0.3859F, -0.6156F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 1.4057F, -1.5945F, 0.0612F, -1.1726F, 1.6082F));

		PartDefinition cube_r356 = neck.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(76, 128).addBox(0.5F, -0.6207F, -0.1013F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.1331F, -1.8626F, 0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r357 = neck.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(87, 39).addBox(0.0F, 1.3815F, -3.2683F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -1.4894F, 0.0579F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r358 = neck.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(115, 87).addBox(-0.3012F, 0.3663F, -0.6156F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 1.4057F, -1.5945F, 0.8154F, -0.9709F, 0.7645F));

		PartDefinition neck6 = neck.addOrReplaceChild("neck6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.1345F, -2.4236F, 0.384F, 0.0F, 0.0F));

		PartDefinition cube_r359 = neck6.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(90, 115).mirror().addBox(-1.6988F, 0.3663F, -0.6156F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.5212F, -1.221F, 0.5806F, 0.7985F, -0.9472F));

		PartDefinition cube_r360 = neck6.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(80, 32).mirror().addBox(-2.6944F, -0.3859F, -0.6156F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.5212F, -1.221F, 0.0756F, 0.9458F, -1.5956F));

		PartDefinition cube_r361 = neck6.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(80, 32).addBox(1.6944F, -0.3859F, -0.6156F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.5212F, -1.221F, 0.0756F, -0.9458F, 1.5956F));

		PartDefinition cube_r362 = neck6.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(78, 110).addBox(0.5F, 0.0793F, 2.7986F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -2.074F, -4.6685F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r363 = neck6.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(76, 25).addBox(0.0F, 1.3815F, -4.2683F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.5F, -2.474F, 0.0314F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r364 = neck6.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(90, 115).addBox(-0.3012F, 0.3663F, -0.6156F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.5212F, -1.221F, 0.5806F, -0.7985F, 0.9472F));

		PartDefinition head = neck6.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.4246F, -2.5488F, -0.2531F, 0.0F, 0.0F));

		PartDefinition cube_r365 = head.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(88, 73).addBox(-0.5F, -0.1F, -2.9F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.01F, -0.8001F, -10.2933F, 2.1904F, 0.0F, 0.0F));

		PartDefinition cube_r366 = head.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(15, 122).addBox(-0.5F, 0.4F, -1.825F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F))
				.texOffs(106, 54).addBox(-0.5F, -0.1F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.01F, -2.8006F, -4.4976F, 0.9599F, 0.0F, 0.0F));

		PartDefinition cube_r367 = head.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(92, 67).addBox(-0.5F, -0.1F, -2.9F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.01F, -3.8815F, -3.3179F, 0.4625F, 0.0F, 0.0F));

		PartDefinition cube_r368 = head.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(92, 62).addBox(-0.5F, -0.1F, -2.9F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.01F, -3.8815F, -3.3179F, 0.7418F, 0.0F, 0.0F));

		PartDefinition cube_r369 = head.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(122, 7).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.01F, -3.9303F, -4.1164F, -0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r370 = head.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(82, 116).addBox(-0.5F, -1.9F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.01F, -3.4949F, -5.863F, -1.3265F, 0.0F, 0.0F));

		PartDefinition cube_r371 = head.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(110, 88).addBox(-0.5F, -2.9F, -0.9F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.01F, -3.1695F, -6.5938F, -2.7227F, 0.0F, 0.0F));

		PartDefinition cube_r372 = head.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(91, 79).addBox(-0.5F, -0.1F, -2.9F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.01F, -2.8125F, -7.3098F, 2.0333F, 0.0F, 0.0F));

		PartDefinition cube_r373 = head.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(88, 45).addBox(-0.5F, -0.1F, -2.9F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.01F, -1.8454F, -8.8279F, 2.138F, 0.0F, 0.0F));

		PartDefinition cube_r374 = head.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(85, 32).addBox(-0.5F, -0.1F, -2.9F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.01F, 1.0552F, -12.3903F, 2.2951F, 0.0F, 0.0F));

		PartDefinition cube_r375 = head.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(78, 106).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.01F, 2.872F, -14.0998F, -0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r376 = head.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(28, 122).addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.01F, 4.3376F, -14.5902F, -2.7663F, 0.0F, 0.0F));

		PartDefinition cube_r377 = head.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(122, 26).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.01F, 3.5391F, -14.5413F, -1.6319F, 0.0F, 0.0F));

		PartDefinition cube_r378 = head.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(122, 23).addBox(-0.5F, -1.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.01F, 3.0909F, -12.838F, 0.7243F, 0.0F, 0.0F));

		PartDefinition cube_r379 = head.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(10, 99).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.01F, 1.8222F, -13.0127F, -0.7592F, 0.0F, 0.0F));

		PartDefinition cube_r380 = head.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(106, 58).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.01F, 1.6355F, -12.941F, -0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r381 = head.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(116, 39).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.01F, 1.6355F, -12.941F, 0.8116F, 0.0F, 0.0F));

		PartDefinition cube_r382 = head.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(112, 120).addBox(-0.5F, -0.785F, -0.5352F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -0.9955F, -1.6557F, -0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r383 = head.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(105, 12).addBox(-0.5F, 0.1035F, -1.0585F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.0F, -0.9955F, -1.6557F, 0.9425F, 0.0F, 0.0F));

		PartDefinition cube_r384 = head.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(40, 68).addBox(-0.5F, -0.55F, -2.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 3.9915F, -11.7496F, 0.2785F, 0.0F, 0.0F));

		PartDefinition cube_r385 = head.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(79, 57).addBox(-0.5F, -0.5F, -3.9F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 1.9819F, -5.9F, 0.3483F, 0.0F, 0.0F));

		PartDefinition cube_r386 = head.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(37, 83).addBox(-1.0F, -2.075F, -0.625F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.01F))
				.texOffs(36, 82).addBox(-1.0F, -2.075F, -3.6F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 2.9401F, -2.1291F, 0.1563F, 0.0F, 0.0F));

		PartDefinition cube_r387 = head.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(87, 85).addBox(-1.5F, -0.7F, -0.5F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 1.7125F, -1.7016F, 0.0167F, 0.0F, 0.0F));

		PartDefinition cube_r388 = head.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(0, 117).addBox(0.5F, -1.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(-1.0F, -0.5116F, -1.7902F, -0.4078F, 0.0F, 0.0F));

		PartDefinition cube_r389 = head.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(10, 122).addBox(0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(-1.0F, -1.8184F, -1.6457F, 0.683F, 0.0F, 0.0F));

		PartDefinition cube_r390 = head.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(107, 115).addBox(0.5F, 0.6F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(-1.0F, -2.4761F, -2.6087F, -0.0587F, 0.0F, 0.0F));

		PartDefinition cube_r391 = head.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(112, 116).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -1.7107F, -3.6123F, -1.1845F, 0.0F, 0.0F));

		PartDefinition cube_r392 = head.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(102, 115).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -1.8781F, -2.6264F, 0.1682F, 0.0F, 0.0F));

		PartDefinition cube_r393 = head.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(81, 68).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.9225F, -0.7572F, 0.2094F, 0.0F, 0.0F));

		PartDefinition leftFace = head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4617F, 4.5098F, -14.423F, 0.0F, -0.0698F, 0.0F));

		PartDefinition cube_r394 = leftFace.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(118, 54).addBox(-7.1111F, 10.6302F, 4.2869F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 1.3452F, 0.8524F, -1.1627F));

		PartDefinition cube_r395 = leftFace.addOrReplaceChild("cube_r395", CubeListBuilder.create().texOffs(123, 57).addBox(-5.9499F, -0.9704F, -13.0439F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.2396F, 0.2832F, -0.0718F, -2.9415F, -0.0327F, 1.3083F));

		PartDefinition cube_r396 = leftFace.addOrReplaceChild("cube_r396", CubeListBuilder.create().texOffs(20, 117).addBox(-1.1795F, 10.3225F, -2.9631F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.2396F, 0.2832F, -0.0718F, 1.963F, -0.4106F, 1.1909F));

		PartDefinition cube_r397 = leftFace.addOrReplaceChild("cube_r397", CubeListBuilder.create().texOffs(114, 15).addBox(-2.265F, 10.3225F, -0.6615F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.2396F, 0.2832F, -0.0718F, 2.1064F, 0.1718F, 0.1428F));

		PartDefinition cube_r398 = leftFace.addOrReplaceChild("cube_r398", CubeListBuilder.create().texOffs(5, 125).addBox(-4.9618F, -1.3964F, -12.5027F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.2396F, 0.2832F, -0.0718F, -2.9069F, -0.1114F, 1.2908F));

		PartDefinition cube_r399 = leftFace.addOrReplaceChild("cube_r399", CubeListBuilder.create().texOffs(118, 62).addBox(-2.265F, 2.4324F, -12.5027F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.2396F, 0.2832F, -0.0718F, -2.9463F, 0.1718F, 0.1428F));

		PartDefinition cube_r400 = leftFace.addOrReplaceChild("cube_r400", CubeListBuilder.create().texOffs(117, 116).addBox(-2.265F, 3.5052F, -13.0439F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.2396F, 0.2832F, -0.0718F, -3.0336F, 0.1718F, 0.1428F));

		PartDefinition cube_r401 = leftFace.addOrReplaceChild("cube_r401", CubeListBuilder.create().texOffs(25, 117).addBox(-12.3305F, -8.215F, -3.7044F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.2396F, 0.2832F, -0.0718F, -1.7407F, 0.5972F, 1.3044F));

		PartDefinition cube_r402 = leftFace.addOrReplaceChild("cube_r402", CubeListBuilder.create().texOffs(101, 49).addBox(-1.2963F, -8.215F, -12.8096F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.2396F, 0.2832F, -0.0718F, -2.1836F, 0.0861F, 0.1515F));

		PartDefinition cube_r403 = leftFace.addOrReplaceChild("cube_r403", CubeListBuilder.create().texOffs(108, 47).addBox(-0.4625F, -3.3975F, 12.7303F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 0.0046F, 0.1047F, -0.0348F));

		PartDefinition cube_r404 = leftFace.addOrReplaceChild("cube_r404", CubeListBuilder.create().texOffs(54, 86).addBox(-1.1112F, 6.2386F, -1.2416F, 1.0F, 5.0F, 2.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 2.0534F, 0.1232F, 0.0258F));

		PartDefinition cube_r405 = leftFace.addOrReplaceChild("cube_r405", CubeListBuilder.create().texOffs(43, 126).addBox(-1.0748F, -0.4349F, -0.0261F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 0.4445F, 0.1153F, -0.0231F));

		PartDefinition cube_r406 = leftFace.addOrReplaceChild("cube_r406", CubeListBuilder.create().texOffs(103, 25).addBox(-1.0521F, -0.606F, -3.7566F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, -2.8847F, 0.1223F, -0.001F));

		PartDefinition cube_r407 = leftFace.addOrReplaceChild("cube_r407", CubeListBuilder.create().texOffs(80, 120).addBox(-1.0234F, -2.2627F, -0.4585F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, -1.327F, 0.1153F, -0.0231F));

		PartDefinition cube_r408 = leftFace.addOrReplaceChild("cube_r408", CubeListBuilder.create().texOffs(126, 38).addBox(-1.0591F, -0.6427F, 0.4142F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 0.1129F, 0.1153F, -0.0231F));

		PartDefinition cube_r409 = leftFace.addOrReplaceChild("cube_r409", CubeListBuilder.create().texOffs(84, 19).addBox(-1.0521F, -0.9562F, 4.5273F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 0.4576F, 0.1223F, -0.001F));

		PartDefinition cube_r410 = leftFace.addOrReplaceChild("cube_r410", CubeListBuilder.create().texOffs(112, 110).addBox(-1.0546F, -0.5466F, 0.1361F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 0.2551F, 0.1049F, 0.0336F));

		PartDefinition cube_r411 = leftFace.addOrReplaceChild("cube_r411", CubeListBuilder.create().texOffs(97, 115).addBox(-0.9994F, -0.3023F, 1.09F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 0.3075F, 0.1049F, 0.0336F));

		PartDefinition cube_r412 = leftFace.addOrReplaceChild("cube_r412", CubeListBuilder.create().texOffs(113, 101).addBox(-0.9994F, -0.0609F, 1.9487F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 0.3947F, 0.1049F, 0.0336F));

		PartDefinition cube_r413 = leftFace.addOrReplaceChild("cube_r413", CubeListBuilder.create().texOffs(113, 62).addBox(-0.9994F, 0.2916F, 2.8408F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 0.4558F, 0.1049F, 0.0336F));

		PartDefinition cube_r414 = leftFace.addOrReplaceChild("cube_r414", CubeListBuilder.create().texOffs(113, 105).addBox(-0.9994F, 0.6701F, 3.7042F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 0.5256F, 0.1049F, 0.0336F));

		PartDefinition cube_r415 = leftFace.addOrReplaceChild("cube_r415", CubeListBuilder.create().texOffs(77, 115).addBox(-0.9994F, 0.8511F, 4.5881F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 0.5693F, 0.1049F, 0.0336F));

		PartDefinition cube_r416 = leftFace.addOrReplaceChild("cube_r416", CubeListBuilder.create().texOffs(119, 83).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.3524F, -6.6937F, 9.7222F, -0.6632F, 0.0698F, 0.0F));

		PartDefinition cube_r417 = leftFace.addOrReplaceChild("cube_r417", CubeListBuilder.create().texOffs(122, 48).addBox(-0.5F, -0.8F, -2.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F))
				.texOffs(92, 106).addBox(-0.5F, -0.8F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.2188F, -5.8393F, 7.8122F, -2.1904F, 0.0698F, 0.0F));

		PartDefinition cube_r418 = leftFace.addOrReplaceChild("cube_r418", CubeListBuilder.create().texOffs(122, 66).addBox(-0.5F, -0.275F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.253F))
				.texOffs(61, 122).addBox(-0.5F, -0.575F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(0.1966F, -4.6544F, 6.7795F, -0.7069F, 0.0698F, 0.0F));

		PartDefinition cube_r419 = leftFace.addOrReplaceChild("cube_r419", CubeListBuilder.create().texOffs(122, 51).addBox(-0.5F, -0.575F, 0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(0.2655F, -6.4374F, 7.7652F, -1.4923F, 0.0698F, 0.0F));

		PartDefinition cube_r420 = leftFace.addOrReplaceChild("cube_r420", CubeListBuilder.create().texOffs(122, 45).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.2155F, -6.4374F, 7.7652F, -1.4923F, 0.0698F, 0.0F));

		PartDefinition cube_r421 = leftFace.addOrReplaceChild("cube_r421", CubeListBuilder.create().texOffs(38, 122).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.2319F, -6.9898F, 7.9991F, -0.4014F, 0.0698F, 0.0F));

		PartDefinition cube_r422 = leftFace.addOrReplaceChild("cube_r422", CubeListBuilder.create().texOffs(119, 113).addBox(-0.5F, -0.775F, -0.825F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.2901F, -6.8333F, 8.8318F, 0.5585F, 0.0698F, 0.0F));

		PartDefinition cube_r423 = leftFace.addOrReplaceChild("cube_r423", CubeListBuilder.create().texOffs(107, 119).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2657F, -7.3603F, 8.483F, 0.9076F, 0.0698F, 0.0F));

		PartDefinition cube_r424 = leftFace.addOrReplaceChild("cube_r424", CubeListBuilder.create().texOffs(119, 20).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.3012F, -7.6783F, 8.9906F, 2.1293F, 0.0698F, 0.0F));

		PartDefinition cube_r425 = leftFace.addOrReplaceChild("cube_r425", CubeListBuilder.create().texOffs(119, 17).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.3417F, -7.8285F, 9.57F, -2.8885F, 0.0698F, 0.0F));

		PartDefinition cube_r426 = leftFace.addOrReplaceChild("cube_r426", CubeListBuilder.create().texOffs(102, 119).addBox(-0.5F, -0.1F, -0.125F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.3884F, -8.0474F, 10.2375F, -1.3614F, 0.0698F, 0.0F));

		PartDefinition cube_r427 = leftFace.addOrReplaceChild("cube_r427", CubeListBuilder.create().texOffs(97, 119).addBox(-0.5F, -1.3F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(75, 119).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.3366F, -7.3783F, 9.4962F, -0.8378F, 0.0698F, 0.0F));

		PartDefinition cube_r428 = leftFace.addOrReplaceChild("cube_r428", CubeListBuilder.create().texOffs(119, 14).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.3201F, -6.312F, 9.2603F, 0.6894F, 0.0698F, 0.0F));

		PartDefinition cube_r429 = leftFace.addOrReplaceChild("cube_r429", CubeListBuilder.create().texOffs(61, 119).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.263F, -6.5388F, 8.4447F, 2.0857F, 0.0698F, 0.0F));

		PartDefinition cube_r430 = leftFace.addOrReplaceChild("cube_r430", CubeListBuilder.create().texOffs(122, 86).addBox(-0.5F, -0.8F, -2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(74, 122).addBox(-0.5F, -0.8F, -2.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(99, 106).addBox(-0.5F, -0.8F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.0268F, -4.516F, 5.0668F, -2.3126F, 0.0698F, 0.0F));

		PartDefinition cube_r431 = leftFace.addOrReplaceChild("cube_r431", CubeListBuilder.create().texOffs(100, 122).addBox(-0.5F, -0.8F, 0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(95, 122).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.0883F, -4.3189F, 5.9464F, 1.0472F, 0.0698F, 0.0F));

		PartDefinition cube_r432 = leftFace.addOrReplaceChild("cube_r432", CubeListBuilder.create().texOffs(122, 89).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0629F, -3.8429F, 5.5821F, 2.4871F, 0.0698F, 0.0F));

		PartDefinition cube_r433 = leftFace.addOrReplaceChild("cube_r433", CubeListBuilder.create().texOffs(122, 69).addBox(-0.5F, -0.575F, -0.425F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.0507F, -4.244F, 5.4084F, 3.0107F, 0.0698F, 0.0F));

		PartDefinition cube_r434 = leftFace.addOrReplaceChild("cube_r434", CubeListBuilder.create().texOffs(122, 35).addBox(-0.5F, 1.7F, -2.175F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0644F, -6.3552F, 5.6043F, 2.138F, 0.0698F, 0.0F));

		PartDefinition cube_r435 = leftFace.addOrReplaceChild("cube_r435", CubeListBuilder.create().texOffs(29, 57).addBox(-1.269F, 2.1243F, 7.5447F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(69, 120).addBox(-1.269F, 2.0243F, 6.5447F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(10, 115).addBox(-1.269F, 1.0243F, 5.5447F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 0.5695F, 0.1328F, 0.0752F));

		PartDefinition cube_r436 = leftFace.addOrReplaceChild("cube_r436", CubeListBuilder.create().texOffs(15, 114).addBox(-1.2002F, -3.7391F, 2.673F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, -0.2821F, 0.1526F, -0.0078F));

		PartDefinition cube_r437 = leftFace.addOrReplaceChild("cube_r437", CubeListBuilder.create().texOffs(45, 109).addBox(-1.2002F, -5.2992F, -0.4583F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, -1.0675F, 0.1526F, -0.0078F));

		PartDefinition cube_r438 = leftFace.addOrReplaceChild("cube_r438", CubeListBuilder.create().texOffs(37, 112).addBox(-0.5F, -1.2F, -0.45F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1737F, -0.6632F, 1.7328F, -1.0588F, 0.1526F, -0.0078F));

		PartDefinition cube_r439 = leftFace.addOrReplaceChild("cube_r439", CubeListBuilder.create().texOffs(92, 110).addBox(-1.2002F, -6.4481F, 0.0574F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, -1.1897F, 0.1526F, -0.0078F));

		PartDefinition cube_r440 = leftFace.addOrReplaceChild("cube_r440", CubeListBuilder.create().texOffs(97, 0).addBox(-1.2002F, -1.501F, 6.3414F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 0.2938F, 0.1526F, -0.0078F));

		PartDefinition cube_r441 = leftFace.addOrReplaceChild("cube_r441", CubeListBuilder.create().texOffs(73, 100).addBox(-1.2002F, -2.2223F, 8.1788F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 0.2066F, 0.1526F, -0.0078F));

		PartDefinition cube_r442 = leftFace.addOrReplaceChild("cube_r442", CubeListBuilder.create().texOffs(79, 94).addBox(-1.5696F, -4.1451F, 10.2919F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(65, 112).addBox(-1.5696F, -3.9641F, 9.8818F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 0.1677F, 0.192F, -0.0171F));

		PartDefinition cube_r443 = leftFace.addOrReplaceChild("cube_r443", CubeListBuilder.create().texOffs(38, 108).addBox(-1.5804F, -13.0217F, -2.3341F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, -1.4065F, 0.1949F, -0.0346F));

		PartDefinition cube_r444 = leftFace.addOrReplaceChild("cube_r444", CubeListBuilder.create().texOffs(61, 100).addBox(-1.5696F, -3.9028F, 9.868F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 0.0368F, 0.192F, -0.0171F));

		PartDefinition cube_r445 = leftFace.addOrReplaceChild("cube_r445", CubeListBuilder.create().texOffs(25, 101).addBox(-0.4629F, -12.3029F, -9.1721F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, -1.8332F, 0.1047F, -0.0348F));

		PartDefinition cube_r446 = leftFace.addOrReplaceChild("cube_r446", CubeListBuilder.create().texOffs(42, 118).addBox(-0.4656F, -14.1106F, -6.5609F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, -1.615F, 0.1047F, -0.0348F));

		PartDefinition cube_r447 = leftFace.addOrReplaceChild("cube_r447", CubeListBuilder.create().texOffs(124, 29).addBox(-0.4656F, -14.8142F, 4.6916F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, -0.8733F, 0.1047F, -0.0348F));

		PartDefinition cube_r448 = leftFace.addOrReplaceChild("cube_r448", CubeListBuilder.create().texOffs(68, 126).addBox(-0.4656F, 10.1337F, 10.6069F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 1.0902F, 0.1047F, -0.0348F));

		PartDefinition cube_r449 = leftFace.addOrReplaceChild("cube_r449", CubeListBuilder.create().texOffs(100, 97).addBox(-0.4629F, -2.6221F, 12.721F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 0.1739F, 0.1047F, -0.0348F));

		PartDefinition cube_r450 = leftFace.addOrReplaceChild("cube_r450", CubeListBuilder.create().texOffs(89, 124).addBox(-0.2237F, -14.4244F, -1.8998F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(84, 124).addBox(-0.2237F, -14.4244F, -1.2998F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, -1.3707F, 0.1047F, -0.0348F));

		PartDefinition cube_r451 = leftFace.addOrReplaceChild("cube_r451", CubeListBuilder.create().texOffs(124, 81).addBox(-0.2237F, -13.2039F, 4.9863F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(33, 124).addBox(-0.2237F, -13.0039F, 4.9863F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, -0.9169F, 0.1047F, -0.0348F));

		PartDefinition cube_r452 = leftFace.addOrReplaceChild("cube_r452", CubeListBuilder.create().texOffs(93, 18).addBox(-0.2237F, 10.004F, 7.6982F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 1.1775F, 0.1047F, -0.0348F));

		PartDefinition cube_r453 = leftFace.addOrReplaceChild("cube_r453", CubeListBuilder.create().texOffs(58, 125).addBox(-0.2237F, -0.2542F, 12.7035F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 0.2612F, 0.1047F, -0.0348F));

		PartDefinition cube_r454 = leftFace.addOrReplaceChild("cube_r454", CubeListBuilder.create().texOffs(20, 124).addBox(-0.2237F, -3.06F, 12.5157F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 0.043F, 0.1047F, -0.0348F));

		PartDefinition cube_r455 = leftFace.addOrReplaceChild("cube_r455", CubeListBuilder.create().texOffs(28, 125).addBox(-1.5452F, -12.8173F, 0.2308F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, -1.0453F, 0.192F, -0.0171F));

		PartDefinition cube_r456 = leftFace.addOrReplaceChild("cube_r456", CubeListBuilder.create().texOffs(15, 125).addBox(-1.5452F, -8.377F, -9.2348F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, -1.9616F, 0.192F, -0.0171F));

		PartDefinition cube_r457 = leftFace.addOrReplaceChild("cube_r457", CubeListBuilder.create().texOffs(38, 125).addBox(-1.5452F, -0.3935F, -12.0392F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, -2.747F, 0.192F, -0.0171F));

		PartDefinition cube_r458 = leftFace.addOrReplaceChild("cube_r458", CubeListBuilder.create().texOffs(10, 119).addBox(-1.5452F, 9.3635F, -6.8604F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 2.489F, 0.192F, -0.0171F));

		PartDefinition cube_r459 = leftFace.addOrReplaceChild("cube_r459", CubeListBuilder.create().texOffs(104, 125).addBox(-1.5452F, 11.2761F, -2.7549F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 2.0963F, 0.192F, -0.0171F));

		PartDefinition cube_r460 = leftFace.addOrReplaceChild("cube_r460", CubeListBuilder.create().texOffs(10, 125).addBox(-1.5452F, 7.5239F, 9.2539F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 1.0491F, 0.192F, -0.0171F));

		PartDefinition cube_r461 = leftFace.addOrReplaceChild("cube_r461", CubeListBuilder.create().texOffs(123, 72).addBox(-1.5452F, -8.6984F, 9.8874F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, -0.2599F, 0.192F, -0.0171F));

		PartDefinition cube_r462 = leftFace.addOrReplaceChild("cube_r462", CubeListBuilder.create().texOffs(124, 92).addBox(-1.5452F, -12.4846F, 5.1912F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, -0.6963F, 0.192F, -0.0171F));

		PartDefinition cube_r463 = leftFace.addOrReplaceChild("cube_r463", CubeListBuilder.create().texOffs(123, 54).addBox(-1.5452F, -12.2618F, -5.6975F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, -1.5253F, 0.192F, -0.0171F));

		PartDefinition cube_r464 = leftFace.addOrReplaceChild("cube_r464", CubeListBuilder.create().texOffs(119, 32).addBox(-0.5F, 0.8433F, -0.3566F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.2036F, -1.7379F, 1.9052F, -1.1841F, 0.0656F, -0.0011F));

		PartDefinition cube_r465 = leftFace.addOrReplaceChild("cube_r465", CubeListBuilder.create().texOffs(63, 125).addBox(-0.5F, -1.7804F, -0.9307F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.195F)), PartPose.offsetAndRotation(-0.2036F, -1.7379F, 1.9052F, -1.4022F, 0.0656F, -0.0011F));

		PartDefinition cube_r466 = leftFace.addOrReplaceChild("cube_r466", CubeListBuilder.create().texOffs(53, 125).addBox(-0.5F, -0.5634F, -1.7177F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F))
				.texOffs(48, 125).addBox(-0.5F, -0.5634F, -1.1177F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.2036F, -1.7379F, 1.9052F, -2.6676F, 0.0656F, -0.0011F));

		PartDefinition cube_r467 = leftFace.addOrReplaceChild("cube_r467", CubeListBuilder.create().texOffs(108, 68).addBox(-0.5F, -0.5578F, -0.524F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.2036F, -1.7379F, 1.9052F, -2.6851F, 0.0656F, -0.0011F));

		PartDefinition cube_r468 = leftFace.addOrReplaceChild("cube_r468", CubeListBuilder.create().texOffs(118, 106).addBox(-0.5F, 0.7201F, -0.8435F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.2036F, -1.7379F, 1.9052F, -0.8786F, 0.0656F, -0.0011F));

		PartDefinition cube_r469 = leftFace.addOrReplaceChild("cube_r469", CubeListBuilder.create().texOffs(119, 29).addBox(-0.5F, -0.7179F, -1.1962F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.2036F, -1.7379F, 1.9052F, 0.5613F, 0.0656F, -0.0011F));

		PartDefinition cube_r470 = leftFace.addOrReplaceChild("cube_r470", CubeListBuilder.create().texOffs(65, 108).addBox(-0.5F, -0.6673F, -0.669F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.2036F, -1.7379F, 1.9052F, 0.4304F, 0.0656F, -0.0011F));

		PartDefinition cube_r471 = leftFace.addOrReplaceChild("cube_r471", CubeListBuilder.create().texOffs(124, 19).addBox(-0.9074F, 3.7121F, 3.569F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 1.2171F, 0.1485F, 0.0165F));

		PartDefinition cube_r472 = leftFace.addOrReplaceChild("cube_r472", CubeListBuilder.create().texOffs(64, 56).addBox(-1.1616F, -0.4231F, 8.6892F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 0.4761F, 0.1485F, -0.0052F));

		PartDefinition cube_r473 = leftFace.addOrReplaceChild("cube_r473", CubeListBuilder.create().texOffs(124, 16).addBox(-1.1616F, 9.5511F, 0.6842F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 1.916F, 0.1485F, -0.0052F));

		PartDefinition cube_r474 = leftFace.addOrReplaceChild("cube_r474", CubeListBuilder.create().texOffs(119, 11).addBox(-1.1616F, 0.6503F, 7.9383F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(79, 123).addBox(-1.1616F, -0.0497F, 7.9383F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 0.5198F, 0.1485F, -0.0052F));

		PartDefinition cube_r475 = leftFace.addOrReplaceChild("cube_r475", CubeListBuilder.create().texOffs(124, 13).addBox(-1.1616F, -7.2072F, -3.2462F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, -1.5746F, 0.1485F, -0.0052F));

		PartDefinition cube_r476 = leftFace.addOrReplaceChild("cube_r476", CubeListBuilder.create().texOffs(124, 10).addBox(-1.1616F, -7.4766F, 2.6684F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, -0.702F, 0.1485F, -0.0052F));

		PartDefinition cube_r477 = leftFace.addOrReplaceChild("cube_r477", CubeListBuilder.create().texOffs(118, 0).addBox(-1.1616F, -8.8051F, -1.9658F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, -1.4001F, 0.1485F, -0.0052F));

		PartDefinition cube_r478 = leftFace.addOrReplaceChild("cube_r478", CubeListBuilder.create().texOffs(123, 78).addBox(-1.1616F, 0.5808F, -9.8389F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, -2.9273F, 0.1485F, -0.0052F));

		PartDefinition cube_r479 = leftFace.addOrReplaceChild("cube_r479", CubeListBuilder.create().texOffs(103, 89).addBox(-1.1616F, 9.4441F, -2.8193F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 2.1342F, 0.1485F, -0.0052F));

		PartDefinition cube_r480 = leftFace.addOrReplaceChild("cube_r480", CubeListBuilder.create().texOffs(0, 124).addBox(-1.3701F, 11.5154F, 2.3602F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F))
				.texOffs(43, 123).addBox(-1.6951F, 11.5154F, 2.3602F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 1.7472F, 0.192F, -0.0171F));

		PartDefinition cube_r481 = leftFace.addOrReplaceChild("cube_r481", CubeListBuilder.create().texOffs(117, 109).addBox(-0.4629F, -4.5892F, 12.1588F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F))
				.texOffs(54, 100).addBox(-0.4629F, -2.7142F, 12.2588F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.2646F, 0.2832F, -0.0718F, 0.1303F, 0.1047F, -0.0348F));

		PartDefinition rightFace = head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4617F, 4.5098F, -14.423F, 0.0F, 0.0698F, 0.0F));

		PartDefinition cube_r482 = rightFace.addOrReplaceChild("cube_r482", CubeListBuilder.create().texOffs(118, 54).mirror().addBox(6.1111F, 10.6302F, 4.2869F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.01F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 1.3452F, -0.8524F, 1.1627F));

		PartDefinition cube_r483 = rightFace.addOrReplaceChild("cube_r483", CubeListBuilder.create().texOffs(123, 57).mirror().addBox(4.9499F, -0.9704F, -13.0439F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.01F)).mirror(false), PartPose.offsetAndRotation(-0.2396F, 0.2832F, -0.0718F, -2.9415F, 0.0327F, -1.3083F));

		PartDefinition cube_r484 = rightFace.addOrReplaceChild("cube_r484", CubeListBuilder.create().texOffs(20, 117).mirror().addBox(0.1795F, 10.3225F, -2.9631F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.013F)).mirror(false), PartPose.offsetAndRotation(-0.2396F, 0.2832F, -0.0718F, 1.963F, 0.4106F, -1.1909F));

		PartDefinition cube_r485 = rightFace.addOrReplaceChild("cube_r485", CubeListBuilder.create().texOffs(114, 15).mirror().addBox(1.265F, 10.3225F, -0.6615F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.013F)).mirror(false), PartPose.offsetAndRotation(-0.2396F, 0.2832F, -0.0718F, 2.1064F, -0.1718F, -0.1428F));

		PartDefinition cube_r486 = rightFace.addOrReplaceChild("cube_r486", CubeListBuilder.create().texOffs(5, 125).mirror().addBox(3.9618F, -1.3964F, -12.5027F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.013F)).mirror(false), PartPose.offsetAndRotation(-0.2396F, 0.2832F, -0.0718F, -2.9069F, 0.1114F, -1.2908F));

		PartDefinition cube_r487 = rightFace.addOrReplaceChild("cube_r487", CubeListBuilder.create().texOffs(118, 62).mirror().addBox(1.265F, 2.4324F, -12.5027F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.013F)).mirror(false), PartPose.offsetAndRotation(-0.2396F, 0.2832F, -0.0718F, -2.9463F, -0.1718F, -0.1428F));

		PartDefinition cube_r488 = rightFace.addOrReplaceChild("cube_r488", CubeListBuilder.create().texOffs(117, 116).mirror().addBox(1.265F, 3.5052F, -13.0439F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.013F)).mirror(false), PartPose.offsetAndRotation(-0.2396F, 0.2832F, -0.0718F, -3.0336F, -0.1718F, -0.1428F));

		PartDefinition cube_r489 = rightFace.addOrReplaceChild("cube_r489", CubeListBuilder.create().texOffs(25, 117).mirror().addBox(11.3305F, -8.215F, -3.7044F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.01F)).mirror(false), PartPose.offsetAndRotation(-0.2396F, 0.2832F, -0.0718F, -1.7407F, -0.5972F, -1.3044F));

		PartDefinition cube_r490 = rightFace.addOrReplaceChild("cube_r490", CubeListBuilder.create().texOffs(101, 49).mirror().addBox(0.2963F, -8.215F, -12.8096F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.01F)).mirror(false), PartPose.offsetAndRotation(-0.2396F, 0.2832F, -0.0718F, -2.1836F, -0.0861F, -0.1515F));

		PartDefinition cube_r491 = rightFace.addOrReplaceChild("cube_r491", CubeListBuilder.create().texOffs(108, 47).mirror().addBox(-0.5375F, -3.3975F, 12.7303F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 0.0046F, -0.1047F, 0.0348F));

		PartDefinition cube_r492 = rightFace.addOrReplaceChild("cube_r492", CubeListBuilder.create().texOffs(54, 86).mirror().addBox(0.1112F, 6.2386F, -1.2416F, 1.0F, 5.0F, 2.0F, new CubeDeformation(-0.008F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 2.0534F, -0.1232F, -0.0258F));

		PartDefinition cube_r493 = rightFace.addOrReplaceChild("cube_r493", CubeListBuilder.create().texOffs(43, 126).mirror().addBox(0.0748F, -0.4349F, -0.0261F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 0.4445F, -0.1153F, 0.0231F));

		PartDefinition cube_r494 = rightFace.addOrReplaceChild("cube_r494", CubeListBuilder.create().texOffs(103, 25).mirror().addBox(0.0521F, -0.606F, -3.7566F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, -2.8847F, -0.1223F, 0.001F));

		PartDefinition cube_r495 = rightFace.addOrReplaceChild("cube_r495", CubeListBuilder.create().texOffs(80, 120).mirror().addBox(0.0234F, -2.2627F, -0.4585F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, -1.327F, -0.1153F, 0.0231F));

		PartDefinition cube_r496 = rightFace.addOrReplaceChild("cube_r496", CubeListBuilder.create().texOffs(126, 38).mirror().addBox(0.0591F, -0.6427F, 0.4142F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 0.1129F, -0.1153F, 0.0231F));

		PartDefinition cube_r497 = rightFace.addOrReplaceChild("cube_r497", CubeListBuilder.create().texOffs(84, 19).mirror().addBox(0.0521F, -0.9562F, 4.5273F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 0.4576F, -0.1223F, 0.001F));

		PartDefinition cube_r498 = rightFace.addOrReplaceChild("cube_r498", CubeListBuilder.create().texOffs(112, 110).mirror().addBox(0.0546F, -0.5466F, 0.1361F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 0.2551F, -0.1049F, -0.0336F));

		PartDefinition cube_r499 = rightFace.addOrReplaceChild("cube_r499", CubeListBuilder.create().texOffs(97, 115).mirror().addBox(-0.0006F, -0.3023F, 1.09F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 0.3075F, -0.1049F, -0.0336F));

		PartDefinition cube_r500 = rightFace.addOrReplaceChild("cube_r500", CubeListBuilder.create().texOffs(113, 101).mirror().addBox(-0.0006F, -0.0609F, 1.9487F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 0.3947F, -0.1049F, -0.0336F));

		PartDefinition cube_r501 = rightFace.addOrReplaceChild("cube_r501", CubeListBuilder.create().texOffs(113, 62).mirror().addBox(-0.0006F, 0.2916F, 2.8408F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 0.4558F, -0.1049F, -0.0336F));

		PartDefinition cube_r502 = rightFace.addOrReplaceChild("cube_r502", CubeListBuilder.create().texOffs(113, 105).mirror().addBox(-0.0006F, 0.6701F, 3.7042F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 0.5256F, -0.1049F, -0.0336F));

		PartDefinition cube_r503 = rightFace.addOrReplaceChild("cube_r503", CubeListBuilder.create().texOffs(77, 115).mirror().addBox(-0.0006F, 0.8511F, 4.5881F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 0.5693F, -0.1049F, -0.0336F));

		PartDefinition cube_r504 = rightFace.addOrReplaceChild("cube_r504", CubeListBuilder.create().texOffs(119, 83).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.3524F, -6.6937F, 9.7222F, -0.6632F, -0.0698F, 0.0F));

		PartDefinition cube_r505 = rightFace.addOrReplaceChild("cube_r505", CubeListBuilder.create().texOffs(122, 48).mirror().addBox(-0.5F, -0.8F, -2.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false)
				.texOffs(92, 106).mirror().addBox(-0.5F, -0.8F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.2188F, -5.8393F, 7.8122F, -2.1904F, -0.0698F, 0.0F));

		PartDefinition cube_r506 = rightFace.addOrReplaceChild("cube_r506", CubeListBuilder.create().texOffs(122, 66).mirror().addBox(-0.5F, -0.275F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.253F)).mirror(false)
				.texOffs(61, 122).mirror().addBox(-0.5F, -0.575F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F)).mirror(false), PartPose.offsetAndRotation(-0.1966F, -4.6544F, 6.7795F, -0.7069F, -0.0698F, 0.0F));

		PartDefinition cube_r507 = rightFace.addOrReplaceChild("cube_r507", CubeListBuilder.create().texOffs(122, 51).mirror().addBox(-0.5F, -0.575F, 0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F)).mirror(false), PartPose.offsetAndRotation(-0.2655F, -6.4374F, 7.7652F, -1.4923F, -0.0698F, 0.0F));

		PartDefinition cube_r508 = rightFace.addOrReplaceChild("cube_r508", CubeListBuilder.create().texOffs(122, 45).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.2155F, -6.4374F, 7.7652F, -1.4923F, -0.0698F, 0.0F));

		PartDefinition cube_r509 = rightFace.addOrReplaceChild("cube_r509", CubeListBuilder.create().texOffs(38, 122).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.2319F, -6.9898F, 7.9991F, -0.4014F, -0.0698F, 0.0F));

		PartDefinition cube_r510 = rightFace.addOrReplaceChild("cube_r510", CubeListBuilder.create().texOffs(119, 113).mirror().addBox(-0.5F, -0.775F, -0.825F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.2901F, -6.8333F, 8.8318F, 0.5585F, -0.0698F, 0.0F));

		PartDefinition cube_r511 = rightFace.addOrReplaceChild("cube_r511", CubeListBuilder.create().texOffs(107, 119).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.2657F, -7.3603F, 8.483F, 0.9076F, -0.0698F, 0.0F));

		PartDefinition cube_r512 = rightFace.addOrReplaceChild("cube_r512", CubeListBuilder.create().texOffs(119, 20).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.3012F, -7.6783F, 8.9906F, 2.1293F, -0.0698F, 0.0F));

		PartDefinition cube_r513 = rightFace.addOrReplaceChild("cube_r513", CubeListBuilder.create().texOffs(119, 17).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.3417F, -7.8285F, 9.57F, -2.8885F, -0.0698F, 0.0F));

		PartDefinition cube_r514 = rightFace.addOrReplaceChild("cube_r514", CubeListBuilder.create().texOffs(102, 119).mirror().addBox(-0.5F, -0.1F, -0.125F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.3884F, -8.0474F, 10.2375F, -1.3614F, -0.0698F, 0.0F));

		PartDefinition cube_r515 = rightFace.addOrReplaceChild("cube_r515", CubeListBuilder.create().texOffs(97, 119).mirror().addBox(-0.5F, -1.3F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(75, 119).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.3366F, -7.3783F, 9.4962F, -0.8378F, -0.0698F, 0.0F));

		PartDefinition cube_r516 = rightFace.addOrReplaceChild("cube_r516", CubeListBuilder.create().texOffs(119, 14).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.3201F, -6.312F, 9.2603F, 0.6894F, -0.0698F, 0.0F));

		PartDefinition cube_r517 = rightFace.addOrReplaceChild("cube_r517", CubeListBuilder.create().texOffs(61, 119).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.263F, -6.5388F, 8.4447F, 2.0857F, -0.0698F, 0.0F));

		PartDefinition cube_r518 = rightFace.addOrReplaceChild("cube_r518", CubeListBuilder.create().texOffs(122, 86).mirror().addBox(-0.5F, -0.8F, -2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(74, 122).mirror().addBox(-0.5F, -0.8F, -2.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(99, 106).mirror().addBox(-0.5F, -0.8F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.0268F, -4.516F, 5.0668F, -2.3126F, -0.0698F, 0.0F));

		PartDefinition cube_r519 = rightFace.addOrReplaceChild("cube_r519", CubeListBuilder.create().texOffs(100, 122).mirror().addBox(-0.5F, -0.8F, 0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(95, 122).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.0883F, -4.3189F, 5.9464F, 1.0472F, -0.0698F, 0.0F));

		PartDefinition cube_r520 = rightFace.addOrReplaceChild("cube_r520", CubeListBuilder.create().texOffs(122, 89).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.0629F, -3.8429F, 5.5821F, 2.4871F, -0.0698F, 0.0F));

		PartDefinition cube_r521 = rightFace.addOrReplaceChild("cube_r521", CubeListBuilder.create().texOffs(122, 69).mirror().addBox(-0.5F, -0.575F, -0.425F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.0507F, -4.244F, 5.4084F, 3.0107F, -0.0698F, 0.0F));

		PartDefinition cube_r522 = rightFace.addOrReplaceChild("cube_r522", CubeListBuilder.create().texOffs(122, 35).mirror().addBox(-0.5F, 1.7F, -2.175F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.0644F, -6.3552F, 5.6043F, 2.138F, -0.0698F, 0.0F));

		PartDefinition cube_r523 = rightFace.addOrReplaceChild("cube_r523", CubeListBuilder.create().texOffs(29, 57).mirror().addBox(0.269F, 2.1243F, 7.5447F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(69, 120).mirror().addBox(0.269F, 2.0243F, 6.5447F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(10, 115).mirror().addBox(0.269F, 1.0243F, 5.5447F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 0.5695F, -0.1328F, -0.0752F));

		PartDefinition cube_r524 = rightFace.addOrReplaceChild("cube_r524", CubeListBuilder.create().texOffs(15, 114).mirror().addBox(0.2002F, -3.7391F, 2.673F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, -0.2821F, -0.1526F, 0.0078F));

		PartDefinition cube_r525 = rightFace.addOrReplaceChild("cube_r525", CubeListBuilder.create().texOffs(45, 109).mirror().addBox(0.2002F, -5.2992F, -0.4583F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, -1.0675F, -0.1526F, 0.0078F));

		PartDefinition cube_r526 = rightFace.addOrReplaceChild("cube_r526", CubeListBuilder.create().texOffs(37, 112).mirror().addBox(-0.5F, -1.2F, -0.45F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1737F, -0.6632F, 1.7328F, -1.0588F, -0.1526F, 0.0078F));

		PartDefinition cube_r527 = rightFace.addOrReplaceChild("cube_r527", CubeListBuilder.create().texOffs(92, 110).mirror().addBox(0.2002F, -6.4481F, 0.0574F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, -1.1897F, -0.1526F, 0.0078F));

		PartDefinition cube_r528 = rightFace.addOrReplaceChild("cube_r528", CubeListBuilder.create().texOffs(97, 0).mirror().addBox(0.2002F, -1.501F, 6.3414F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 0.2938F, -0.1526F, 0.0078F));

		PartDefinition cube_r529 = rightFace.addOrReplaceChild("cube_r529", CubeListBuilder.create().texOffs(73, 100).mirror().addBox(0.2002F, -2.2223F, 8.1788F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 0.2066F, -0.1526F, 0.0078F));

		PartDefinition cube_r530 = rightFace.addOrReplaceChild("cube_r530", CubeListBuilder.create().texOffs(79, 94).mirror().addBox(0.5696F, -4.1451F, 10.2919F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(65, 112).mirror().addBox(0.5696F, -3.9641F, 9.8818F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 0.1677F, -0.192F, 0.0171F));

		PartDefinition cube_r531 = rightFace.addOrReplaceChild("cube_r531", CubeListBuilder.create().texOffs(38, 108).mirror().addBox(0.5805F, -13.0217F, -2.3341F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, -1.4065F, -0.1949F, 0.0346F));

		PartDefinition cube_r532 = rightFace.addOrReplaceChild("cube_r532", CubeListBuilder.create().texOffs(61, 100).mirror().addBox(0.5696F, -3.9028F, 9.868F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 0.0368F, -0.192F, 0.0171F));

		PartDefinition cube_r533 = rightFace.addOrReplaceChild("cube_r533", CubeListBuilder.create().texOffs(25, 101).mirror().addBox(-0.5371F, -12.3029F, -9.1721F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.008F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, -1.8332F, -0.1047F, 0.0348F));

		PartDefinition cube_r534 = rightFace.addOrReplaceChild("cube_r534", CubeListBuilder.create().texOffs(42, 118).mirror().addBox(-0.5344F, -14.1106F, -6.5609F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, -1.615F, -0.1047F, 0.0348F));

		PartDefinition cube_r535 = rightFace.addOrReplaceChild("cube_r535", CubeListBuilder.create().texOffs(124, 29).mirror().addBox(-0.5344F, -14.8142F, 4.6916F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, -0.8733F, -0.1047F, 0.0348F));

		PartDefinition cube_r536 = rightFace.addOrReplaceChild("cube_r536", CubeListBuilder.create().texOffs(68, 126).mirror().addBox(-0.5344F, 10.1337F, 10.6069F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.013F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 1.0902F, -0.1047F, 0.0348F));

		PartDefinition cube_r537 = rightFace.addOrReplaceChild("cube_r537", CubeListBuilder.create().texOffs(100, 97).mirror().addBox(-0.5371F, -2.6221F, 12.721F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 0.1739F, -0.1047F, 0.0348F));

		PartDefinition cube_r538 = rightFace.addOrReplaceChild("cube_r538", CubeListBuilder.create().texOffs(89, 124).mirror().addBox(-0.7763F, -14.4244F, -1.8998F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(84, 124).mirror().addBox(-0.7763F, -14.4244F, -1.2998F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, -1.3707F, -0.1047F, 0.0348F));

		PartDefinition cube_r539 = rightFace.addOrReplaceChild("cube_r539", CubeListBuilder.create().texOffs(124, 81).mirror().addBox(-0.7763F, -13.2039F, 4.9863F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(33, 124).mirror().addBox(-0.7763F, -13.0039F, 4.9863F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, -0.9169F, -0.1047F, 0.0348F));

		PartDefinition cube_r540 = rightFace.addOrReplaceChild("cube_r540", CubeListBuilder.create().texOffs(93, 18).mirror().addBox(-0.7763F, 10.004F, 7.6982F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 1.1775F, -0.1047F, 0.0348F));

		PartDefinition cube_r541 = rightFace.addOrReplaceChild("cube_r541", CubeListBuilder.create().texOffs(58, 125).mirror().addBox(-0.7763F, -0.2542F, 12.7035F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 0.2612F, -0.1047F, 0.0348F));

		PartDefinition cube_r542 = rightFace.addOrReplaceChild("cube_r542", CubeListBuilder.create().texOffs(20, 124).mirror().addBox(-0.7763F, -3.06F, 12.5157F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 0.043F, -0.1047F, 0.0348F));

		PartDefinition cube_r543 = rightFace.addOrReplaceChild("cube_r543", CubeListBuilder.create().texOffs(28, 125).mirror().addBox(0.5452F, -12.8173F, 0.2308F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, -1.0453F, -0.192F, 0.0171F));

		PartDefinition cube_r544 = rightFace.addOrReplaceChild("cube_r544", CubeListBuilder.create().texOffs(15, 125).mirror().addBox(0.5452F, -8.377F, -9.2348F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, -1.9616F, -0.192F, 0.0171F));

		PartDefinition cube_r545 = rightFace.addOrReplaceChild("cube_r545", CubeListBuilder.create().texOffs(38, 125).mirror().addBox(0.5452F, -0.3935F, -12.0392F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, -2.747F, -0.192F, 0.0171F));

		PartDefinition cube_r546 = rightFace.addOrReplaceChild("cube_r546", CubeListBuilder.create().texOffs(10, 119).mirror().addBox(0.5452F, 9.3635F, -6.8604F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 2.489F, -0.192F, 0.0171F));

		PartDefinition cube_r547 = rightFace.addOrReplaceChild("cube_r547", CubeListBuilder.create().texOffs(104, 125).mirror().addBox(0.5452F, 11.2761F, -2.7549F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 2.0963F, -0.192F, 0.0171F));

		PartDefinition cube_r548 = rightFace.addOrReplaceChild("cube_r548", CubeListBuilder.create().texOffs(10, 125).mirror().addBox(0.5452F, 7.5239F, 9.2539F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 1.0491F, -0.192F, 0.0171F));

		PartDefinition cube_r549 = rightFace.addOrReplaceChild("cube_r549", CubeListBuilder.create().texOffs(123, 72).mirror().addBox(0.5452F, -8.6984F, 9.8874F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, -0.2599F, -0.192F, 0.0171F));

		PartDefinition cube_r550 = rightFace.addOrReplaceChild("cube_r550", CubeListBuilder.create().texOffs(124, 92).mirror().addBox(0.5452F, -12.4846F, 5.1912F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, -0.6963F, -0.192F, 0.0171F));

		PartDefinition cube_r551 = rightFace.addOrReplaceChild("cube_r551", CubeListBuilder.create().texOffs(123, 54).mirror().addBox(0.5452F, -12.2618F, -5.6975F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, -1.5253F, -0.192F, 0.0171F));

		PartDefinition cube_r552 = rightFace.addOrReplaceChild("cube_r552", CubeListBuilder.create().texOffs(119, 32).mirror().addBox(-0.5F, 0.8433F, -0.3566F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.2036F, -1.7379F, 1.9052F, -1.1841F, -0.0656F, 0.0011F));

		PartDefinition cube_r553 = rightFace.addOrReplaceChild("cube_r553", CubeListBuilder.create().texOffs(63, 125).mirror().addBox(-0.5F, -1.7804F, -0.9307F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.195F)).mirror(false), PartPose.offsetAndRotation(0.2036F, -1.7379F, 1.9052F, -1.4022F, -0.0656F, 0.0011F));

		PartDefinition cube_r554 = rightFace.addOrReplaceChild("cube_r554", CubeListBuilder.create().texOffs(53, 125).mirror().addBox(-0.5F, -0.5634F, -1.7177F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(48, 125).mirror().addBox(-0.5F, -0.5634F, -1.1177F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(0.2036F, -1.7379F, 1.9052F, -2.6676F, -0.0656F, 0.0011F));

		PartDefinition cube_r555 = rightFace.addOrReplaceChild("cube_r555", CubeListBuilder.create().texOffs(108, 68).mirror().addBox(-0.5F, -0.5578F, -0.524F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(0.2036F, -1.7379F, 1.9052F, -2.6851F, -0.0656F, 0.0011F));

		PartDefinition cube_r556 = rightFace.addOrReplaceChild("cube_r556", CubeListBuilder.create().texOffs(118, 106).mirror().addBox(-0.5F, 0.7201F, -0.8435F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.2036F, -1.7379F, 1.9052F, -0.8786F, -0.0656F, 0.0011F));

		PartDefinition cube_r557 = rightFace.addOrReplaceChild("cube_r557", CubeListBuilder.create().texOffs(119, 29).mirror().addBox(-0.5F, -0.7179F, -1.1962F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.2036F, -1.7379F, 1.9052F, 0.5613F, -0.0656F, 0.0011F));

		PartDefinition cube_r558 = rightFace.addOrReplaceChild("cube_r558", CubeListBuilder.create().texOffs(65, 108).mirror().addBox(-0.5F, -0.6673F, -0.669F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.2036F, -1.7379F, 1.9052F, 0.4304F, -0.0656F, 0.0011F));

		PartDefinition cube_r559 = rightFace.addOrReplaceChild("cube_r559", CubeListBuilder.create().texOffs(124, 19).mirror().addBox(-0.0926F, 3.7121F, 3.569F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 1.2171F, -0.1485F, -0.0165F));

		PartDefinition cube_r560 = rightFace.addOrReplaceChild("cube_r560", CubeListBuilder.create().texOffs(64, 56).mirror().addBox(0.1616F, -0.4231F, 8.6892F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 0.4761F, -0.1485F, 0.0052F));

		PartDefinition cube_r561 = rightFace.addOrReplaceChild("cube_r561", CubeListBuilder.create().texOffs(124, 16).mirror().addBox(0.1616F, 9.5511F, 0.6842F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 1.916F, -0.1485F, 0.0052F));

		PartDefinition cube_r562 = rightFace.addOrReplaceChild("cube_r562", CubeListBuilder.create().texOffs(119, 11).mirror().addBox(0.1616F, 0.6503F, 7.9383F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(79, 123).mirror().addBox(0.1616F, -0.0497F, 7.9383F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 0.5198F, -0.1485F, 0.0052F));

		PartDefinition cube_r563 = rightFace.addOrReplaceChild("cube_r563", CubeListBuilder.create().texOffs(124, 13).mirror().addBox(0.1616F, -7.2072F, -3.2462F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, -1.5746F, -0.1485F, 0.0052F));

		PartDefinition cube_r564 = rightFace.addOrReplaceChild("cube_r564", CubeListBuilder.create().texOffs(124, 10).mirror().addBox(0.1616F, -7.4766F, 2.6684F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, -0.702F, -0.1485F, 0.0052F));

		PartDefinition cube_r565 = rightFace.addOrReplaceChild("cube_r565", CubeListBuilder.create().texOffs(118, 0).mirror().addBox(0.1616F, -8.8051F, -1.9658F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, -1.4001F, -0.1485F, 0.0052F));

		PartDefinition cube_r566 = rightFace.addOrReplaceChild("cube_r566", CubeListBuilder.create().texOffs(123, 78).mirror().addBox(0.1616F, 0.5808F, -9.8389F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, -2.9273F, -0.1485F, 0.0052F));

		PartDefinition cube_r567 = rightFace.addOrReplaceChild("cube_r567", CubeListBuilder.create().texOffs(103, 89).mirror().addBox(0.1616F, 9.4441F, -2.8193F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 2.1342F, -0.1485F, 0.0052F));

		PartDefinition cube_r568 = rightFace.addOrReplaceChild("cube_r568", CubeListBuilder.create().texOffs(0, 124).mirror().addBox(0.3702F, 11.5154F, 2.3602F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false)
				.texOffs(43, 123).mirror().addBox(0.6952F, 11.5154F, 2.3602F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.2F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 1.7472F, -0.192F, 0.0171F));

		PartDefinition cube_r569 = rightFace.addOrReplaceChild("cube_r569", CubeListBuilder.create().texOffs(117, 109).mirror().addBox(-0.5371F, -4.5892F, 12.1588F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false)
				.texOffs(54, 100).mirror().addBox(-0.5371F, -2.7142F, 12.2588F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.2646F, 0.2832F, -0.0718F, 0.1303F, -0.1047F, 0.0348F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 2.1727F, -0.4929F, 0.7767F, 0.0F, 0.0F));

		PartDefinition cube_r570 = jaw.addOrReplaceChild("cube_r570", CubeListBuilder.create().texOffs(122, 109).mirror().addBox(-0.6855F, -1.4423F, -1.4567F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.01F)).mirror(false), PartPose.offsetAndRotation(-0.8898F, 1.4155F, -0.3567F, -0.192F, -0.0873F, 0.0F));

		PartDefinition cube_r571 = jaw.addOrReplaceChild("cube_r571", CubeListBuilder.create().texOffs(105, 31).mirror().addBox(-0.6855F, -1.1205F, -2.2798F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.013F)).mirror(false), PartPose.offsetAndRotation(-0.8898F, 1.4155F, -0.3567F, 0.0175F, -0.0873F, 0.0F));

		PartDefinition cube_r572 = jaw.addOrReplaceChild("cube_r572", CubeListBuilder.create().texOffs(122, 116).mirror().addBox(-0.6855F, -1.6743F, -2.1683F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-0.8898F, 1.4155F, -0.3567F, -0.0175F, -0.0873F, 0.0F));

		PartDefinition cube_r573 = jaw.addOrReplaceChild("cube_r573", CubeListBuilder.create().texOffs(122, 119).mirror().addBox(-0.6855F, -1.763F, -3.0377F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(122, 122).mirror().addBox(-0.6855F, -1.5881F, -5.4607F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false)
				.texOffs(118, 4).mirror().addBox(-0.7105F, -1.1131F, -3.5607F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false)
				.texOffs(118, 72).mirror().addBox(-0.7105F, -1.1131F, -2.5607F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-0.8898F, 1.4155F, -0.3567F, 0.0262F, -0.0873F, 0.0F));

		PartDefinition cube_r574 = jaw.addOrReplaceChild("cube_r574", CubeListBuilder.create().texOffs(37, 117).mirror().addBox(-0.6855F, 2.8325F, -2.0204F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.8898F, 1.4155F, -0.3567F, -1.4573F, -0.0873F, 0.0F));

		PartDefinition cube_r575 = jaw.addOrReplaceChild("cube_r575", CubeListBuilder.create().texOffs(117, 120).mirror().addBox(-0.6855F, -3.1622F, -5.6702F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.8898F, 1.4155F, -0.3567F, 0.3403F, -0.0873F, 0.0F));

		PartDefinition cube_r576 = jaw.addOrReplaceChild("cube_r576", CubeListBuilder.create().texOffs(85, 107).mirror().addBox(-0.7612F, -2.6085F, -7.8171F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-0.8898F, 1.4155F, -0.3567F, 0.2487F, -0.096F, 0.0F));

		PartDefinition cube_r577 = jaw.addOrReplaceChild("cube_r577", CubeListBuilder.create().texOffs(56, 116).mirror().addBox(-0.6243F, -1.0035F, -13.2672F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(113, 54).mirror().addBox(-0.6243F, -1.0535F, -12.2672F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(113, 58).mirror().addBox(-0.6243F, -1.0535F, -11.3672F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.8898F, 1.4155F, -0.3567F, 0.0131F, -0.0829F, 0.0F));

		PartDefinition cube_r578 = jaw.addOrReplaceChild("cube_r578", CubeListBuilder.create().texOffs(70, 116).mirror().addBox(-0.6243F, -2.1106F, -10.264F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(0, 121).mirror().addBox(-0.6243F, -1.9106F, -9.264F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(20, 121).mirror().addBox(-0.6243F, -2.2106F, -8.264F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(105, 122).mirror().addBox(-0.6243F, -2.0106F, -7.264F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.8898F, 1.4155F, -0.3567F, 0.1004F, -0.0829F, 0.0F));

		PartDefinition cube_r579 = jaw.addOrReplaceChild("cube_r579", CubeListBuilder.create().texOffs(90, 57).mirror().addBox(-0.6894F, -0.9696F, -13.0456F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-0.8898F, 1.4155F, -0.3567F, 0.0785F, -0.0829F, 0.0F));

		PartDefinition cube_r580 = jaw.addOrReplaceChild("cube_r580", CubeListBuilder.create().texOffs(32, 102).mirror().addBox(-0.6844F, -2.3798F, -9.8557F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.8898F, 1.4155F, -0.3567F, 0.2225F, -0.0829F, 0.0F));

		PartDefinition cube_r581 = jaw.addOrReplaceChild("cube_r581", CubeListBuilder.create().texOffs(46, 105).mirror().addBox(-0.6855F, -1.4928F, -0.5611F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.015F)).mirror(false), PartPose.offsetAndRotation(-0.8898F, 1.4155F, -0.3567F, 0.0524F, -0.0873F, 0.0F));

		PartDefinition cube_r582 = jaw.addOrReplaceChild("cube_r582", CubeListBuilder.create().texOffs(26, 91).mirror().addBox(-0.6855F, -1.139F, -1.1137F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.0153F)).mirror(false), PartPose.offsetAndRotation(-0.8898F, 1.4155F, -0.3567F, 0.2793F, -0.0873F, 0.0F));

		PartDefinition cube_r583 = jaw.addOrReplaceChild("cube_r583", CubeListBuilder.create().texOffs(118, 100).mirror().addBox(-0.6855F, -0.6996F, -4.2477F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.018F)).mirror(false)
				.texOffs(92, 102).mirror().addBox(-0.6855F, -1.2996F, -5.2477F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.018F)).mirror(false), PartPose.offsetAndRotation(-0.8898F, 1.4155F, -0.3567F, 0.0611F, -0.0873F, 0.0F));

		PartDefinition cube_r584 = jaw.addOrReplaceChild("cube_r584", CubeListBuilder.create().texOffs(113, 3).mirror().addBox(-0.6855F, 1.0876F, -1.0599F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.018F)).mirror(false)
				.texOffs(124, 112).mirror().addBox(-0.6855F, 2.2876F, -1.0599F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0183F)).mirror(false), PartPose.offsetAndRotation(-0.8898F, 1.4155F, -0.3567F, -1.3788F, -0.0873F, 0.0F));

		PartDefinition cube_r585 = jaw.addOrReplaceChild("cube_r585", CubeListBuilder.create().texOffs(53, 105).mirror().addBox(-0.6855F, -0.4787F, -6.1874F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.0153F)).mirror(false), PartPose.offsetAndRotation(-0.8898F, 1.4155F, -0.3567F, 0.0087F, -0.0873F, 0.0F));

		PartDefinition cube_r586 = jaw.addOrReplaceChild("cube_r586", CubeListBuilder.create().texOffs(109, 39).mirror().addBox(-0.7612F, -0.9612F, -8.062F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.013F)).mirror(false), PartPose.offsetAndRotation(-0.8898F, 1.4155F, -0.3567F, 0.0785F, -0.096F, 0.0F));

		PartDefinition cube_r587 = jaw.addOrReplaceChild("cube_r587", CubeListBuilder.create().texOffs(76, 41).mirror().addBox(-0.6844F, -1.2871F, -11.2698F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.015F)).mirror(false), PartPose.offsetAndRotation(-0.8898F, 1.4155F, -0.3567F, 0.1222F, -0.0829F, 0.0F));

		PartDefinition cube_r588 = jaw.addOrReplaceChild("cube_r588", CubeListBuilder.create().texOffs(126, 75).mirror().addBox(-0.6844F, 11.2282F, -0.7169F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0153F)).mirror(false), PartPose.offsetAndRotation(-0.8898F, 1.4155F, -0.3567F, -1.501F, -0.0829F, 0.0F));

		PartDefinition cube_r589 = jaw.addOrReplaceChild("cube_r589", CubeListBuilder.create().texOffs(17, 102).mirror().addBox(0.8838F, 0.8123F, -4.3129F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.5148F, 1.4155F, -0.4567F, 0.0F, -0.4102F, 0.0F));

		PartDefinition cube_r590 = jaw.addOrReplaceChild("cube_r590", CubeListBuilder.create().texOffs(96, 39).mirror().addBox(1.2518F, 0.3336F, -1.5632F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.5148F, 1.4155F, -0.4567F, 0.2853F, -0.2014F, 0.0665F));

		PartDefinition cube_r591 = jaw.addOrReplaceChild("cube_r591", CubeListBuilder.create().texOffs(125, 125).mirror().addBox(-0.6844F, 0.3478F, -13.157F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0153F)).mirror(false), PartPose.offsetAndRotation(-0.8898F, 1.4155F, -0.3567F, -0.0175F, -0.0829F, 0.0F));

		PartDefinition cube_r592 = jaw.addOrReplaceChild("cube_r592", CubeListBuilder.create().texOffs(96, 39).addBox(-1.2518F, 0.3336F, -1.5632F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5148F, 1.4155F, -0.4567F, 0.2853F, 0.2014F, -0.0665F));

		PartDefinition cube_r593 = jaw.addOrReplaceChild("cube_r593", CubeListBuilder.create().texOffs(17, 102).addBox(-0.8838F, 0.8123F, -4.3129F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.5148F, 1.4155F, -0.4567F, 0.0F, 0.4102F, 0.0F));

		PartDefinition cube_r594 = jaw.addOrReplaceChild("cube_r594", CubeListBuilder.create().texOffs(125, 125).addBox(-0.3156F, 0.3478F, -13.157F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0153F)), PartPose.offsetAndRotation(0.8898F, 1.4155F, -0.3567F, -0.0175F, 0.0829F, 0.0F));

		PartDefinition cube_r595 = jaw.addOrReplaceChild("cube_r595", CubeListBuilder.create().texOffs(126, 75).addBox(-0.3156F, 11.2282F, -0.7169F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0153F)), PartPose.offsetAndRotation(0.8898F, 1.4155F, -0.3567F, -1.501F, 0.0829F, 0.0F));

		PartDefinition cube_r596 = jaw.addOrReplaceChild("cube_r596", CubeListBuilder.create().texOffs(76, 41).addBox(-0.3156F, -1.2871F, -11.2698F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.015F)), PartPose.offsetAndRotation(0.8898F, 1.4155F, -0.3567F, 0.1222F, 0.0829F, 0.0F));

		PartDefinition cube_r597 = jaw.addOrReplaceChild("cube_r597", CubeListBuilder.create().texOffs(109, 39).addBox(-0.2388F, -0.9612F, -8.062F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.8898F, 1.4155F, -0.3567F, 0.0785F, 0.096F, 0.0F));

		PartDefinition cube_r598 = jaw.addOrReplaceChild("cube_r598", CubeListBuilder.create().texOffs(53, 105).addBox(-0.3145F, -0.4787F, -6.1874F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.0153F)), PartPose.offsetAndRotation(0.8898F, 1.4155F, -0.3567F, 0.0087F, 0.0873F, 0.0F));

		PartDefinition cube_r599 = jaw.addOrReplaceChild("cube_r599", CubeListBuilder.create().texOffs(124, 112).addBox(-0.3145F, 2.2876F, -1.0599F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0183F))
				.texOffs(113, 3).addBox(-0.3145F, 1.0876F, -1.0599F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.018F)), PartPose.offsetAndRotation(0.8898F, 1.4155F, -0.3567F, -1.3788F, 0.0873F, 0.0F));

		PartDefinition cube_r600 = jaw.addOrReplaceChild("cube_r600", CubeListBuilder.create().texOffs(92, 102).addBox(-0.3145F, -1.2996F, -5.2477F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.018F))
				.texOffs(118, 100).addBox(-0.3145F, -0.6996F, -4.2477F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.018F)), PartPose.offsetAndRotation(0.8898F, 1.4155F, -0.3567F, 0.0611F, 0.0873F, 0.0F));

		PartDefinition cube_r601 = jaw.addOrReplaceChild("cube_r601", CubeListBuilder.create().texOffs(26, 91).addBox(-0.3145F, -1.139F, -1.1137F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.0153F)), PartPose.offsetAndRotation(0.8898F, 1.4155F, -0.3567F, 0.2793F, 0.0873F, 0.0F));

		PartDefinition cube_r602 = jaw.addOrReplaceChild("cube_r602", CubeListBuilder.create().texOffs(46, 105).addBox(-0.3145F, -1.4928F, -0.5611F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.015F)), PartPose.offsetAndRotation(0.8898F, 1.4155F, -0.3567F, 0.0524F, 0.0873F, 0.0F));

		PartDefinition cube_r603 = jaw.addOrReplaceChild("cube_r603", CubeListBuilder.create().texOffs(32, 102).addBox(-0.3156F, -2.3798F, -9.8557F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.8898F, 1.4155F, -0.3567F, 0.2225F, 0.0829F, 0.0F));

		PartDefinition cube_r604 = jaw.addOrReplaceChild("cube_r604", CubeListBuilder.create().texOffs(90, 57).addBox(-0.3106F, -0.9696F, -13.0456F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.8898F, 1.4155F, -0.3567F, 0.0785F, 0.0829F, 0.0F));

		PartDefinition cube_r605 = jaw.addOrReplaceChild("cube_r605", CubeListBuilder.create().texOffs(105, 122).addBox(-0.3757F, -2.0106F, -7.264F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(20, 121).addBox(-0.3757F, -2.2106F, -8.264F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(0, 121).addBox(-0.3757F, -1.9106F, -9.264F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(70, 116).addBox(-0.3757F, -2.1106F, -10.264F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.8898F, 1.4155F, -0.3567F, 0.1004F, 0.0829F, 0.0F));

		PartDefinition cube_r606 = jaw.addOrReplaceChild("cube_r606", CubeListBuilder.create().texOffs(113, 58).addBox(-0.3757F, -1.0535F, -11.3672F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(113, 54).addBox(-0.3757F, -1.0535F, -12.2672F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(56, 116).addBox(-0.3757F, -1.0035F, -13.2672F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.8898F, 1.4155F, -0.3567F, 0.0131F, 0.0829F, 0.0F));

		PartDefinition cube_r607 = jaw.addOrReplaceChild("cube_r607", CubeListBuilder.create().texOffs(85, 107).addBox(-0.2388F, -2.6085F, -7.8171F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.8898F, 1.4155F, -0.3567F, 0.2487F, 0.096F, 0.0F));

		PartDefinition cube_r608 = jaw.addOrReplaceChild("cube_r608", CubeListBuilder.create().texOffs(117, 120).addBox(-0.3145F, -3.1622F, -5.6702F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8898F, 1.4155F, -0.3567F, 0.3403F, 0.0873F, 0.0F));

		PartDefinition cube_r609 = jaw.addOrReplaceChild("cube_r609", CubeListBuilder.create().texOffs(118, 72).addBox(-0.2895F, -1.1131F, -2.5607F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F))
				.texOffs(118, 4).addBox(-0.2895F, -1.1131F, -3.5607F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F))
				.texOffs(122, 122).addBox(-0.3145F, -1.5881F, -5.4607F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F))
				.texOffs(122, 119).addBox(-0.3145F, -1.763F, -3.0377F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8898F, 1.4155F, -0.3567F, 0.0262F, 0.0873F, 0.0F));

		PartDefinition cube_r610 = jaw.addOrReplaceChild("cube_r610", CubeListBuilder.create().texOffs(37, 117).addBox(-0.3145F, 2.8325F, -2.0204F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.8898F, 1.4155F, -0.3567F, -1.4573F, 0.0873F, 0.0F));

		PartDefinition cube_r611 = jaw.addOrReplaceChild("cube_r611", CubeListBuilder.create().texOffs(122, 116).addBox(-0.3145F, -1.6743F, -2.1683F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.8898F, 1.4155F, -0.3567F, -0.0175F, 0.0873F, 0.0F));

		PartDefinition cube_r612 = jaw.addOrReplaceChild("cube_r612", CubeListBuilder.create().texOffs(105, 31).addBox(-0.3145F, -1.1205F, -2.2798F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.8898F, 1.4155F, -0.3567F, 0.0175F, 0.0873F, 0.0F));

		PartDefinition cube_r613 = jaw.addOrReplaceChild("cube_r613", CubeListBuilder.create().texOffs(122, 109).addBox(-0.3145F, -1.4423F, -1.4567F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.8898F, 1.4155F, -0.3567F, -0.192F, 0.0873F, 0.0F));

		return LayerDefinition.create(meshdefinition, 132, 132);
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