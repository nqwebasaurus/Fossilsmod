package fossils.fossils.client.blockentity.model.ceratosaurusdentisulcatus;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class CeratosaurusdentisulcatusFossilModel extends SkullModelBase {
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

	public CeratosaurusdentisulcatusFossilModel(ModelPart root) {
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

		PartDefinition hips = fossil.addOrReplaceChild("hips", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -36.2364F, 1.2687F, -0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r1 = hips.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 117).addBox(0.0F, -5.9F, 0.0F, 0.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -1.3545F, 5.8748F, -0.3752F, 0.0F, 0.0F));

		PartDefinition cube_r2 = hips.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(15, 62).addBox(0.0F, 0.0F, 0.0F, 0.0F, 7.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -7.5483F, 1.0121F, -0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r3 = hips.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(52, 18).addBox(0.0F, -5.7F, -3.0F, 0.0F, 7.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.9288F, -2.1361F, -0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r4 = hips.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(27, 13).addBox(-0.5F, -8.7822F, -0.6026F, 1.0F, 1.0F, 11.0F, new CubeDeformation(0.0F))
				.texOffs(0, 13).addBox(-0.5F, -1.9822F, -0.6026F, 1.0F, 2.0F, 12.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.25F, -4.7F, -0.0785F, 0.0F, 0.0F));

		PartDefinition bone3 = hips.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0906F, 2.6282F, -1.0305F, 0.0F, 0.0F, 0.1309F));

		PartDefinition cube_r5 = bone3.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(0, 85).addBox(-0.5827F, 3.7931F, -6.0175F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-1.6656F, -8.5861F, 6.0389F, -0.222F, -0.0321F, -0.4016F));

		PartDefinition cube_r6 = bone3.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(100, 35).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.2667F, -3.8339F, 5.9283F, -3.0581F, -0.0321F, -0.4016F));

		PartDefinition cube_r7 = bone3.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(12, 119).addBox(-0.5F, -1.4F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.3837F, -5.3177F, 6.5074F, 2.1779F, -0.0321F, -0.4016F));

		PartDefinition cube_r8 = bone3.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(17, 131).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.2701F, -3.5685F, 9.0595F, 1.2616F, -0.0321F, -0.4016F));

		PartDefinition cube_r9 = bone3.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(135, 62).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2481F, -3.4561F, 11.0562F, 1.5234F, -0.0321F, -0.4016F));

		PartDefinition cube_r10 = bone3.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(141, 4).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.0122F, -4.0036F, 11.8514F, 0.6507F, -0.0321F, -0.4016F));

		PartDefinition cube_r11 = bone3.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(118, 104).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.7727F, -5.822F, 11.5118F, 0.1707F, -0.0321F, -0.4016F));

		PartDefinition cube_r12 = bone3.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(135, 58).addBox(-0.5F, 0.0F, 1.6F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(56, 112).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-1.1362F, -6.8711F, 9.1608F, -0.4401F, -0.0321F, -0.4016F));

		PartDefinition cube_r13 = bone3.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(114, 0).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3836F, -7.6052F, 7.317F, -0.3965F, -0.0321F, -0.4016F));

		PartDefinition cube_r14 = bone3.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(109, 113).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-1.5317F, -8.1127F, 5.3881F, -0.2656F, -0.0321F, -0.4016F));

		PartDefinition cube_r15 = bone3.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(113, 91).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6462F, -8.5425F, 3.4382F, -0.222F, -0.0321F, -0.4016F));

		PartDefinition cube_r16 = bone3.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(49, 58).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-1.6926F, -8.8146F, 1.4573F, -0.1347F, -0.0321F, -0.4016F));

		PartDefinition cube_r17 = bone3.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(17, 142).addBox(-0.5F, -0.8F, -2.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0183F, -4.7803F, 4.6138F, 0.6876F, -0.0327F, -0.4104F));

		PartDefinition cube_r18 = bone3.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(120, 91).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.4025F, -2.7659F, 4.4121F, -0.8033F, 0.0639F, 0.0248F));

		PartDefinition cube_r19 = bone3.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(89, 117).addBox(-0.5F, 0.2F, -0.8F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.3281F, -2.8842F, 3.2036F, 0.0693F, 0.0639F, 0.0248F));

		PartDefinition cube_r20 = bone3.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(144, 113).addBox(0.1053F, -6.2429F, -1.8116F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F))
				.texOffs(144, 110).addBox(0.1053F, -6.2429F, -2.3116F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.9437F, 2.8058F, 6.3784F, -2.9724F, 0.0311F, -0.0684F));

		PartDefinition cube_r21 = bone3.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(27, 145).addBox(0.1053F, -2.7411F, -5.922F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9437F, 2.8058F, 6.3784F, 2.569F, 0.0311F, -0.0684F));

		PartDefinition cube_r22 = bone3.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(144, 107).addBox(0.1053F, 1.7587F, -6.4207F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.9437F, 2.8058F, 6.3784F, 1.8272F, 0.0311F, -0.0684F));

		PartDefinition cube_r23 = bone3.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(104, 111).addBox(0.1053F, -0.0602F, -0.8212F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.9437F, 2.8058F, 6.3784F, 0.78F, 0.0311F, -0.0684F));

		PartDefinition cube_r24 = bone3.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(140, 36).addBox(-0.5F, -1.0F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.1287F, 0.9308F, 4.2307F, 0.4144F, -0.0723F, 0.1588F));

		PartDefinition cube_r25 = bone3.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(81, 129).addBox(-1.0453F, -4.9239F, -0.1802F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.0015F, 4.1115F, 6.6105F, 0.7199F, -0.0723F, 0.1588F));

		PartDefinition cube_r26 = bone3.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(67, 125).addBox(-0.5043F, -3.3063F, -0.5986F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.452F, 12.0624F, -10.1042F, -1.9067F, -0.0441F, -0.1434F));

		PartDefinition cube_r27 = bone3.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(59, 133).addBox(-0.5043F, -1.8036F, -0.8833F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.016F)), PartPose.offsetAndRotation(0.452F, 12.0624F, -10.1042F, -0.5017F, -0.0441F, -0.1434F));

		PartDefinition cube_r28 = bone3.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(125, 35).addBox(-0.5043F, 0.2803F, -1.1992F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.452F, 12.0624F, -10.1042F, -2.4128F, -0.0441F, -0.1434F));

		PartDefinition cube_r29 = bone3.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(145, 27).addBox(-0.5043F, 0.1368F, -0.7769F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(0.452F, 12.0624F, -10.1042F, -0.109F, -0.0441F, -0.1434F));

		PartDefinition cube_r30 = bone3.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(145, 30).addBox(-0.5043F, -1.4563F, -1.2991F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.452F, 12.0624F, -10.1042F, 1.2F, -0.0441F, -0.1434F));

		PartDefinition cube_r31 = bone3.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(141, 144).addBox(-0.5043F, -1.7928F, 0.7708F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.452F, 12.0624F, -10.1042F, 2.3345F, -0.0441F, -0.1434F));

		PartDefinition cube_r32 = bone3.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(140, 74).addBox(-0.5043F, 0.0172F, 0.8546F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.452F, 12.0624F, -10.1042F, -2.7706F, -0.0441F, -0.1434F));

		PartDefinition cube_r33 = bone3.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(21, 28).addBox(-0.5043F, -3.4122F, 0.1252F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.452F, 12.0624F, -10.1042F, -1.6885F, -0.0441F, -0.1434F));

		PartDefinition cube_r34 = bone3.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(43, 140).addBox(-0.5043F, -1.5457F, 0.3393F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.452F, 12.0624F, -10.1042F, 0.1004F, -0.0441F, -0.1434F));

		PartDefinition cube_r35 = bone3.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(123, 75).addBox(-0.9659F, 4.6854F, -0.4085F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.1681F, 3.9449F, -4.95F, -0.6082F, -0.0186F, -0.0616F));

		PartDefinition cube_r36 = bone3.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(73, 122).addBox(-0.9659F, 4.6327F, -0.0831F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1681F, 3.9449F, -4.95F, -0.678F, -0.0186F, -0.0616F));

		PartDefinition cube_r37 = bone3.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(104, 120).addBox(-0.9659F, -0.2901F, -0.6545F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.1681F, 3.9449F, -4.95F, -0.5558F, -0.0186F, -0.0616F));

		PartDefinition cube_r38 = bone3.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(82, 120).addBox(-0.5F, -2.3F, -1.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.1844F, 0.0673F, -1.4147F, 1.815F, 0.056F, 0.0395F));

		PartDefinition cube_r39 = bone3.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(116, 81).addBox(-0.5F, -2.0F, -1.3F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.1777F, 0.4805F, -1.0033F, 0.2442F, 0.056F, 0.0395F));

		PartDefinition cube_r40 = bone3.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(99, 125).addBox(-0.5F, -1.6F, -0.9F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1394F, 0.2295F, -0.4978F, -0.323F, 0.056F, 0.0395F));

		PartDefinition cube_r41 = bone3.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(123, 82).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.1038F, -2.0114F, -2.5394F, -2.1387F, 0.0661F, 0.018F));

		PartDefinition cube_r42 = bone3.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(122, 25).addBox(-0.5F, -1.5F, -1.475F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.021F, -1.381F, -1.1176F, -0.7424F, 0.0661F, 0.018F));

		PartDefinition cube_r43 = bone3.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(61, 118).addBox(-0.5F, -2.5F, -0.225F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.233F, 1.6456F, -3.8069F, -0.6115F, 0.0661F, 0.018F));

		PartDefinition cube_r44 = bone3.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(56, 118).addBox(-0.8537F, -0.0855F, -0.0583F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.1999F, -0.7846F, -3.2841F, -0.4632F, 0.0661F, 0.018F));

		PartDefinition cube_r45 = bone3.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(123, 109).addBox(-0.5F, -2.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.1546F, 1.9502F, 2.3654F, -1.4142F, 0.0639F, 0.0248F));

		PartDefinition cube_r46 = bone3.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(36, 58).addBox(-0.3844F, -0.3139F, -1.5767F, 1.0F, 6.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0663F, -4.2323F, 0.3987F, -0.1925F, 0.0639F, 0.0248F));

		PartDefinition cube_r47 = bone3.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(42, 119).addBox(-0.5F, -0.1F, -0.6F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.8126F, -6.3317F, -0.6146F, 0.051F, -0.3037F, -0.3808F));

		PartDefinition cube_r48 = bone3.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(35, 119).addBox(-0.5F, 0.8F, -0.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.4743F, -7.0468F, -2.465F, 0.8364F, -0.3037F, -0.3808F));

		PartDefinition cube_r49 = bone3.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(42, 112).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(1.5427F, -2.4562F, -2.9961F, 2.5381F, -0.3037F, -0.3808F));

		PartDefinition cube_r50 = bone3.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(47, 124).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8551F, -3.2138F, -4.8205F, 2.8436F, -0.3037F, -0.3808F));

		PartDefinition cube_r51 = bone3.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(40, 88).addBox(-0.5F, -2.0F, -4.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(1.5712F, -4.8557F, -5.9267F, -2.5233F, -0.3037F, -0.3808F));

		PartDefinition cube_r52 = bone3.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(54, 125).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.832F, -6.714F, -5.9408F, -1.5634F, -0.3037F, -0.3808F));

		PartDefinition cube_r53 = bone3.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(36, 106).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.0957F, -8.0614F, -4.7902F, -0.6471F, -0.3037F, -0.3808F));

		PartDefinition cube_r54 = bone3.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(49, 112).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9343F, -8.7345F, -3.1039F, 0.4874F, -0.3037F, -0.3808F));

		PartDefinition cube_r55 = bone3.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(11, 85).addBox(-0.5F, 0.0F, -4.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.9343F, -8.7345F, -3.1039F, 1.7091F, -0.3037F, -0.3808F));

		PartDefinition cube_r56 = bone3.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(100, 99).addBox(-0.5F, 0.0F, -3.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-1.6897F, -8.8046F, 1.4959F, 0.0311F, -0.0321F, -0.4016F));

		PartDefinition bone5 = hips.addOrReplaceChild("bone5", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.0906F, 2.6282F, -1.0305F, 0.0F, 0.0F, -0.1309F));

		PartDefinition cube_r57 = bone5.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(0, 85).mirror().addBox(-0.4173F, 3.7931F, -6.0175F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(1.6656F, -8.5861F, 6.0389F, -0.222F, 0.0321F, 0.4016F));

		PartDefinition cube_r58 = bone5.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(100, 35).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-0.2667F, -3.8339F, 5.9283F, -3.0581F, 0.0321F, 0.4016F));

		PartDefinition cube_r59 = bone5.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(12, 119).mirror().addBox(-0.5F, -1.4F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.3837F, -5.3177F, 6.5074F, 2.1779F, 0.0321F, 0.4016F));

		PartDefinition cube_r60 = bone5.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(17, 131).mirror().addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-0.2701F, -3.5685F, 9.0595F, 1.2616F, 0.0321F, 0.4016F));

		PartDefinition cube_r61 = bone5.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(135, 62).mirror().addBox(-0.5F, -2.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2481F, -3.4561F, 11.0562F, 1.5234F, 0.0321F, 0.4016F));

		PartDefinition cube_r62 = bone5.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(141, 4).mirror().addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(0.0122F, -4.0036F, 11.8514F, 0.6507F, 0.0321F, 0.4016F));

		PartDefinition cube_r63 = bone5.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(118, 104).mirror().addBox(-0.5F, 0.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(0.7727F, -5.822F, 11.5118F, 0.1707F, 0.0321F, 0.4016F));

		PartDefinition cube_r64 = bone5.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(135, 58).mirror().addBox(-0.5F, 0.0F, 1.6F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(56, 112).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(1.1362F, -6.8711F, 9.1608F, -0.4401F, 0.0321F, 0.4016F));

		PartDefinition cube_r65 = bone5.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(114, 0).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.3836F, -7.6052F, 7.317F, -0.3965F, 0.0321F, 0.4016F));

		PartDefinition cube_r66 = bone5.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(109, 113).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(1.5317F, -8.1127F, 5.3881F, -0.2656F, 0.0321F, 0.4016F));

		PartDefinition cube_r67 = bone5.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(113, 91).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.6462F, -8.5425F, 3.4382F, -0.222F, 0.0321F, 0.4016F));

		PartDefinition cube_r68 = bone5.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(49, 58).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(1.6926F, -8.8146F, 1.4573F, -0.1347F, 0.0321F, 0.4016F));

		PartDefinition cube_r69 = bone5.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(17, 142).mirror().addBox(-0.5F, -0.8F, -2.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0183F, -4.7803F, 4.6138F, 0.6876F, 0.0327F, 0.4104F));

		PartDefinition cube_r70 = bone5.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(120, 91).mirror().addBox(-0.5F, 0.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-0.4025F, -2.7659F, 4.4121F, -0.8033F, -0.0639F, -0.0248F));

		PartDefinition cube_r71 = bone5.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(89, 117).mirror().addBox(-0.5F, 0.2F, -0.8F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.3281F, -2.8842F, 3.2036F, 0.0693F, -0.0639F, -0.0248F));

		PartDefinition cube_r72 = bone5.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(144, 113).mirror().addBox(-1.1054F, -6.2429F, -1.8116F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false)
				.texOffs(144, 110).mirror().addBox(-1.1054F, -6.2429F, -2.3116F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(0.9437F, 2.8058F, 6.3784F, -2.9724F, -0.0311F, 0.0684F));

		PartDefinition cube_r73 = bone5.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(27, 145).mirror().addBox(-1.1054F, -2.7411F, -5.922F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.9437F, 2.8058F, 6.3784F, 2.569F, -0.0311F, 0.0684F));

		PartDefinition cube_r74 = bone5.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(144, 107).mirror().addBox(-1.1054F, 1.7587F, -6.4207F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.9437F, 2.8058F, 6.3784F, 1.8272F, -0.0311F, 0.0684F));

		PartDefinition cube_r75 = bone5.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(104, 111).mirror().addBox(-1.1054F, -0.0602F, -0.8212F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(0.9437F, 2.8058F, 6.3784F, 0.78F, -0.0311F, 0.0684F));

		PartDefinition cube_r76 = bone5.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(140, 36).mirror().addBox(-0.5F, -1.0F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.1287F, 0.9308F, 4.2307F, 0.4144F, 0.0723F, -0.1588F));

		PartDefinition cube_r77 = bone5.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(81, 129).mirror().addBox(0.0453F, -4.9239F, -0.1802F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.0015F, 4.1115F, 6.6105F, 0.7199F, 0.0723F, -0.1588F));

		PartDefinition cube_r78 = bone5.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(67, 125).mirror().addBox(-0.4957F, -3.3063F, -0.5986F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.452F, 12.0624F, -10.1042F, -1.9067F, 0.0441F, 0.1434F));

		PartDefinition cube_r79 = bone5.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(59, 133).mirror().addBox(-0.4957F, -1.8036F, -0.8833F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.016F)).mirror(false), PartPose.offsetAndRotation(-0.452F, 12.0624F, -10.1042F, -0.5017F, 0.0441F, 0.1434F));

		PartDefinition cube_r80 = bone5.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(125, 35).mirror().addBox(-0.4957F, 0.2803F, -1.1992F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-0.452F, 12.0624F, -10.1042F, -2.4128F, 0.0441F, 0.1434F));

		PartDefinition cube_r81 = bone5.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(145, 27).mirror().addBox(-0.4957F, 0.1368F, -0.7769F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.013F)).mirror(false), PartPose.offsetAndRotation(-0.452F, 12.0624F, -10.1042F, -0.109F, 0.0441F, 0.1434F));

		PartDefinition cube_r82 = bone5.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(145, 30).mirror().addBox(-0.4957F, -1.4563F, -1.2991F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.452F, 12.0624F, -10.1042F, 1.2F, 0.0441F, 0.1434F));

		PartDefinition cube_r83 = bone5.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(141, 144).mirror().addBox(-0.4957F, -1.7928F, 0.7708F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.452F, 12.0624F, -10.1042F, 2.3345F, 0.0441F, 0.1434F));

		PartDefinition cube_r84 = bone5.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(140, 74).mirror().addBox(-0.4957F, 0.0172F, 0.8546F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-0.452F, 12.0624F, -10.1042F, -2.7706F, 0.0441F, 0.1434F));

		PartDefinition cube_r85 = bone5.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(21, 28).mirror().addBox(-0.4957F, -3.4122F, 0.1252F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-0.452F, 12.0624F, -10.1042F, -1.6885F, 0.0441F, 0.1434F));

		PartDefinition cube_r86 = bone5.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(43, 140).mirror().addBox(-0.4957F, -1.5457F, 0.3393F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.452F, 12.0624F, -10.1042F, 0.1004F, 0.0441F, 0.1434F));

		PartDefinition cube_r87 = bone5.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(123, 75).mirror().addBox(-0.0341F, 4.6854F, -0.4085F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.1681F, 3.9449F, -4.95F, -0.6082F, 0.0186F, 0.0616F));

		PartDefinition cube_r88 = bone5.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(73, 122).mirror().addBox(-0.0341F, 4.6327F, -0.0831F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.1681F, 3.9449F, -4.95F, -0.678F, 0.0186F, 0.0616F));

		PartDefinition cube_r89 = bone5.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(104, 120).mirror().addBox(-0.0341F, -0.2901F, -0.6545F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.1681F, 3.9449F, -4.95F, -0.5558F, 0.0186F, 0.0616F));

		PartDefinition cube_r90 = bone5.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(82, 120).mirror().addBox(-0.5F, -2.3F, -1.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.1844F, 0.0673F, -1.4147F, 1.815F, -0.056F, -0.0395F));

		PartDefinition cube_r91 = bone5.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(116, 81).mirror().addBox(-0.5F, -2.0F, -1.3F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.1777F, 0.4805F, -1.0033F, 0.2442F, -0.056F, -0.0395F));

		PartDefinition cube_r92 = bone5.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(99, 125).mirror().addBox(-0.5F, -1.6F, -0.9F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1394F, 0.2295F, -0.4978F, -0.323F, -0.056F, -0.0395F));

		PartDefinition cube_r93 = bone5.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(123, 82).mirror().addBox(-0.5F, -2.0F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(0.1038F, -2.0114F, -2.5394F, -2.1387F, -0.0661F, -0.018F));

		PartDefinition cube_r94 = bone5.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(122, 25).mirror().addBox(-0.5F, -1.5F, -1.475F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.021F, -1.381F, -1.1176F, -0.7424F, -0.0661F, -0.018F));

		PartDefinition cube_r95 = bone5.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(61, 118).mirror().addBox(-0.5F, -2.5F, -0.225F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.233F, 1.6456F, -3.8069F, -0.6115F, -0.0661F, -0.018F));

		PartDefinition cube_r96 = bone5.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(56, 118).mirror().addBox(-0.1463F, -0.0855F, -0.0583F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.1999F, -0.7846F, -3.2841F, -0.4632F, -0.0661F, -0.018F));

		PartDefinition cube_r97 = bone5.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(123, 109).mirror().addBox(-0.5F, -2.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.1546F, 1.9502F, 2.3654F, -1.4142F, -0.0639F, -0.0248F));

		PartDefinition cube_r98 = bone5.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(36, 58).mirror().addBox(-0.6156F, -0.3139F, -1.5767F, 1.0F, 6.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.0663F, -4.2323F, 0.3987F, -0.1925F, -0.0639F, -0.0248F));

		PartDefinition cube_r99 = bone5.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(42, 119).mirror().addBox(-0.5F, -0.1F, -0.6F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.8126F, -6.3317F, -0.6146F, 0.051F, 0.3037F, 0.3808F));

		PartDefinition cube_r100 = bone5.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(35, 119).mirror().addBox(-0.5F, 0.8F, -0.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.4743F, -7.0468F, -2.465F, 0.8364F, 0.3037F, 0.3808F));

		PartDefinition cube_r101 = bone5.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(42, 112).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-1.5427F, -2.4562F, -2.9961F, 2.5381F, 0.3037F, 0.3808F));

		PartDefinition cube_r102 = bone5.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(47, 124).mirror().addBox(-0.5F, 0.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.8551F, -3.2138F, -4.8205F, 2.8436F, 0.3037F, 0.3808F));

		PartDefinition cube_r103 = bone5.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(40, 88).mirror().addBox(-0.5F, -2.0F, -4.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-1.5712F, -4.8557F, -5.9267F, -2.5233F, 0.3037F, 0.3808F));

		PartDefinition cube_r104 = bone5.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(54, 125).mirror().addBox(-0.5F, -2.0F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.832F, -6.714F, -5.9408F, -1.5634F, 0.3037F, 0.3808F));

		PartDefinition cube_r105 = bone5.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(36, 106).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.0957F, -8.0614F, -4.7902F, -0.6471F, 0.3037F, 0.3808F));

		PartDefinition cube_r106 = bone5.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(49, 112).mirror().addBox(-0.5F, 0.0F, -2.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.9343F, -8.7345F, -3.1039F, 0.4874F, 0.3037F, 0.3808F));

		PartDefinition cube_r107 = bone5.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(11, 85).mirror().addBox(-0.5F, 0.0F, -4.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.9343F, -8.7345F, -3.1039F, 1.7091F, 0.3037F, 0.3808F));

		PartDefinition cube_r108 = bone5.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(100, 99).mirror().addBox(-0.5F, 0.0F, -3.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(1.6897F, -8.8046F, 1.4959F, 0.0311F, 0.0321F, 0.4016F));

		PartDefinition rightLeg1 = hips.addOrReplaceChild("rightLeg1", CubeListBuilder.create().texOffs(92, 59).addBox(-0.4F, -1.0F, -1.5F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4F, 0.7963F, 0.5205F, -0.7941F, 0.0F, 0.0F));

		PartDefinition cube_r109 = rightLeg1.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(79, 93).addBox(-1.0F, -1.0F, 0.5F, 2.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 6.0598F, -2.6308F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r110 = rightLeg1.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(107, 81).addBox(-1.0F, -1.2F, -0.9F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(1.5F, 13.6195F, -2.2689F, -0.9425F, 0.0F, 0.0F));

		PartDefinition cube_r111 = rightLeg1.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(107, 76).addBox(-1.0F, -2.0F, -0.6F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(1.5F, 13.9613F, -3.8823F, -1.6406F, 0.0F, 0.0F));

		PartDefinition cube_r112 = rightLeg1.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(72, 93).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 8.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(1.5F, 6.0598F, -2.6308F, -0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r113 = rightLeg1.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(128, 39).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(1.5F, 4.1F, -2.2321F, -0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r114 = rightLeg1.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(72, 135).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 4.616F, 0.502F, -3.0369F, 0.0F, 0.0F));

		PartDefinition cube_r115 = rightLeg1.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(109, 128).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(1.5F, 4.6007F, 0.5312F, -0.5149F, 0.0F, 0.0F));

		PartDefinition cube_r116 = rightLeg1.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(76, 103).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, 4.5462F, -1.3371F, -0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r117 = rightLeg1.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(85, 103).addBox(-1.0F, -2.1F, -0.2F, 2.0F, 6.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(1.5F, 3.7291F, -0.8568F, -0.3142F, 0.0F, 0.0F));

		PartDefinition cube_r118 = rightLeg1.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(128, 0).addBox(-1.0F, -1.0F, -1.525F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(1.5F, 2.3527F, -0.948F, -0.8378F, 0.0F, 0.0F));

		PartDefinition rightLeg2 = rightLeg1.addOrReplaceChild("rightLeg2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0F, 15.7685F, -2.8704F, 1.7802F, 0.0F, 0.0F));

		PartDefinition cube_r119 = rightLeg2.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(123, 96).addBox(0.9F, -2.4F, 0.05F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-2.2F, 3.5297F, -0.7222F, 0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r120 = rightLeg2.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(114, 129).addBox(-0.1F, -1.6F, -0.45F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-1.2F, 2.3693F, 0.3041F, -0.3229F, 0.0F, 0.0F));

		PartDefinition cube_r121 = rightLeg2.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(116, 66).addBox(-0.1F, -1.9F, 1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-1.2F, -0.1422F, -2.2528F, -1.1519F, 0.0F, 0.0F));

		PartDefinition cube_r122 = rightLeg2.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(113, 71).addBox(-1.0F, -0.5F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.3F, 1.1272F, -0.5211F, -1.2915F, 0.0F, 0.0F));

		PartDefinition cube_r123 = rightLeg2.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(111, 16).addBox(-0.1F, -0.5F, -1.4F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2F, 0.3526F, 0.2482F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r124 = rightLeg2.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(41, 70).addBox(-0.1F, -1.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2F, 1.2303F, 1.8973F, 0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r125 = rightLeg2.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(36, 101).addBox(-0.1F, -0.5F, -1.2F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-1.2F, 0.3526F, 0.2482F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r126 = rightLeg2.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(68, 114).addBox(-0.1F, -1.0F, -1.25F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-1.2F, 9.6597F, -0.0125F, -0.2531F, 0.0F, 0.0F));

		PartDefinition cube_r127 = rightLeg2.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(86, 93).addBox(-0.1F, 0.0F, -1.0F, 2.0F, 8.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-1.2F, 4.7282F, 0.8127F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r128 = rightLeg2.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(33, 124).addBox(-0.1F, -1.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-1.2F, 3.2078F, 0.3786F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r129 = rightLeg2.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(54, 73).addBox(-1.1F, -7.0F, -0.525F, 2.0F, 12.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.2F, 7.6471F, -0.5117F, -0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r130 = rightLeg2.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(49, 119).addBox(-1.1F, 0.0274F, -1.1625F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4F, 0.1471F, 0.6883F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r131 = rightLeg2.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(25, 107).addBox(-1.1F, -0.0365F, -0.9927F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4F, 4.9718F, 0.5374F, -0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r132 = rightLeg2.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(114, 133).addBox(-1.1F, -0.1724F, -0.457F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(2.4F, 2.1197F, 0.3582F, -0.1222F, 0.0F, 0.0F));

		PartDefinition rightLeg3 = rightLeg2.addOrReplaceChild("rightLeg3", CubeListBuilder.create().texOffs(31, 88).addBox(-1.0F, 0.0554F, -0.5239F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 12.8413F, -1.4011F, -1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r133 = rightLeg3.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(0, 134).addBox(-0.5F, -1.4F, -0.3F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3395F, 5.4006F, 0.9441F, 0.829F, 0.0F, 0.1309F));

		PartDefinition cube_r134 = rightLeg3.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(130, 79).addBox(0.2966F, -2.5522F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-1.9F, 3.5554F, -0.0239F, 0.0F, 0.0F, 0.1309F));

		PartDefinition rightFoot = rightLeg3.addOrReplaceChild("rightFoot", CubeListBuilder.create().texOffs(36, 52).addBox(-1.5F, -0.0746F, -3.9368F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-1.0F, 6.3851F, 0.4448F, 1.501F, 0.0F, 0.0F));

		PartDefinition rightToes = rightFoot.addOrReplaceChild("rightToes", CubeListBuilder.create().texOffs(27, 26).addBox(-2.5F, -0.8F, -5.0F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.7254F, -3.9319F, -0.1708F, 0.0F, 0.0F));

		PartDefinition leftLeg1 = hips.addOrReplaceChild("leftLeg1", CubeListBuilder.create().texOffs(96, 86).addBox(-2.6F, -1.0F, -1.5F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4F, 0.7963F, 0.5205F, 0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r135 = leftLeg1.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(51, 96).addBox(-1.0F, -1.0F, 0.5F, 2.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 6.0598F, -2.6308F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r136 = leftLeg1.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(108, 20).addBox(-1.0F, -1.2F, -0.9F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-1.5F, 13.6195F, -2.2689F, -0.9425F, 0.0F, 0.0F));

		PartDefinition cube_r137 = leftLeg1.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(108, 6).addBox(-1.0F, -2.0F, -0.6F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-1.5F, 13.9613F, -3.8823F, -1.6406F, 0.0F, 0.0F));

		PartDefinition cube_r138 = leftLeg1.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(22, 94).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 8.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-1.5F, 6.0598F, -2.6308F, -0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r139 = leftLeg1.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(129, 71).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-1.5F, 4.1F, -2.2321F, -0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r140 = leftLeg1.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(135, 133).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 4.616F, 0.502F, -3.0369F, 0.0F, 0.0F));

		PartDefinition cube_r141 = leftLeg1.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(72, 129).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-1.5F, 4.6007F, 0.5312F, -0.5149F, 0.0F, 0.0F));

		PartDefinition cube_r142 = leftLeg1.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(7, 104).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, 4.5462F, -1.3371F, -0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r143 = leftLeg1.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(104, 12).addBox(-1.0F, -2.1F, -0.2F, 2.0F, 6.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-1.5F, 3.7291F, -0.8568F, -0.3142F, 0.0F, 0.0F));

		PartDefinition cube_r144 = leftLeg1.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(129, 67).addBox(-1.0F, -1.0F, -1.525F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-1.5F, 2.3527F, -0.948F, -0.8378F, 0.0F, 0.0F));

		PartDefinition leftLeg2 = leftLeg1.addOrReplaceChild("leftLeg2", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.0F, 15.7685F, -2.8704F, 0.8639F, 0.0F, 0.0F));

		PartDefinition cube_r145 = leftLeg2.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(124, 16).addBox(-2.9F, -2.4F, 0.05F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(2.2F, 3.5297F, -0.7222F, 0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r146 = leftLeg2.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(52, 130).addBox(-1.9F, -1.6F, -0.45F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(1.2F, 2.3693F, 0.3041F, -0.3229F, 0.0F, 0.0F));

		PartDefinition cube_r147 = leftLeg2.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(116, 87).addBox(-1.9F, -1.9F, 1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(1.2F, -0.1422F, -2.2528F, -1.1519F, 0.0F, 0.0F));

		PartDefinition cube_r148 = leftLeg2.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(116, 62).addBox(-1.0F, -0.5F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.3F, 1.1272F, -0.5211F, -1.2915F, 0.0F, 0.0F));

		PartDefinition cube_r149 = leftLeg2.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(116, 58).addBox(-1.9F, -0.5F, -1.4F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2F, 0.3526F, 0.2482F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r150 = leftLeg2.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(84, 28).addBox(-1.9F, -1.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2F, 1.2303F, 1.8973F, 0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r151 = leftLeg2.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(103, 56).addBox(-1.9F, -0.5F, -1.2F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(1.2F, 0.3526F, 0.2482F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r152 = leftLeg2.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(28, 116).addBox(-1.9F, -1.0F, -1.25F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(1.2F, 9.6597F, -0.0125F, -0.2531F, 0.0F, 0.0F));

		PartDefinition cube_r153 = leftLeg2.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(29, 97).addBox(-1.9F, 0.0F, -1.0F, 2.0F, 8.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(1.2F, 4.7282F, 0.8127F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r154 = leftLeg2.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(40, 124).addBox(-1.9F, -1.5F, -0.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(1.2F, 3.2078F, 0.3786F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r155 = leftLeg2.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(74, 48).addBox(-0.9F, -7.0F, -0.525F, 2.0F, 12.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.2F, 7.6471F, -0.5117F, -0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r156 = leftLeg2.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(19, 122).addBox(0.1F, 0.0274F, -1.1625F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4F, 0.1471F, 0.6883F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r157 = leftLeg2.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(30, 107).addBox(0.1F, -0.0365F, -0.9927F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4F, 4.9718F, 0.5374F, -0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r158 = leftLeg2.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(5, 134).addBox(0.1F, -0.1724F, -0.457F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-2.4F, 2.1197F, 0.3582F, -0.1222F, 0.0F, 0.0F));

		PartDefinition leftLeg3 = leftLeg2.addOrReplaceChild("leftLeg3", CubeListBuilder.create().texOffs(91, 35).addBox(-2.0F, 0.0554F, -0.5239F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 12.8413F, -1.4011F, -0.48F, 0.0F, 0.0F));

		PartDefinition cube_r159 = leftLeg3.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(134, 9).addBox(-0.5F, -1.4F, -0.3F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3395F, 5.4006F, 0.9441F, 0.829F, 0.0F, -0.1309F));

		PartDefinition cube_r160 = leftLeg3.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(130, 99).addBox(-1.2966F, -2.5522F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(1.9F, 3.5554F, -0.0239F, 0.0F, 0.0F, -0.1309F));

		PartDefinition leftFoot = leftLeg3.addOrReplaceChild("leftFoot", CubeListBuilder.create().texOffs(57, 42).addBox(-4.5F, -0.0746F, -3.9368F, 6.0F, 1.0F, 4.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(1.0F, 6.3851F, 0.4448F, 0.6283F, 0.0F, 0.0F));

		PartDefinition leftToes = leftFoot.addOrReplaceChild("leftToes", CubeListBuilder.create().texOffs(33, 0).addBox(-3.5F, -0.8F, -5.0F, 6.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.7254F, -3.9319F, -0.8689F, 0.0F, 0.0F));

		PartDefinition tail1 = hips.addOrReplaceChild("tail1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.4012F, 6.6174F, -0.1927F, -0.0857F, 0.0167F));

		PartDefinition cube_r161 = tail1.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(64, 133).addBox(0.5F, -0.0129F, -0.0754F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.303F, 1.6579F, 0.8814F, 0.0F, 0.0F));

		PartDefinition cube_r162 = tail1.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(121, 129).addBox(0.5F, 0.0871F, -0.2754F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.5701F, 4.83F, 0.925F, 0.0F, 0.0F));

		PartDefinition cube_r163 = tail1.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(96, 118).addBox(0.5F, -0.1129F, -0.5754F, 0.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -0.0686F, 7.5581F, 0.9687F, 0.0F, 0.0F));

		PartDefinition cube_r164 = tail1.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(64, 125).addBox(0.5F, -5.3323F, 0.9838F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -1.8205F, 5.7818F, -0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r165 = tail1.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(96, 127).addBox(0.5F, -5.5823F, -0.1162F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -1.1425F, 0.855F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r166 = tail1.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(61, 125).addBox(0.5F, -5.0823F, -1.2162F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(125, 59).addBox(0.5F, -5.3823F, 0.7838F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -1.6793F, 3.9874F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r167 = tail1.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(52, 8).addBox(-0.5F, -0.4F, -1.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -7.1467F, -1.1504F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r168 = tail1.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(0, 40).addBox(0.0F, -1.9F, -3.9F, 1.0F, 2.0F, 8.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.5F, 0.3423F, 3.9843F, 0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r169 = tail1.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(74, 73).mirror().addBox(-2.0F, 0.0F, -1.0F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(31, 85).mirror().addBox(-2.0F, 0.0F, -3.0F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.5623F, 3.9423F, 0.1573F, 0.0517F, 0.0082F));

		PartDefinition cube_r170 = tail1.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(31, 85).addBox(0.0F, 0.0F, -3.0F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(74, 73).addBox(0.0F, 0.0F, -1.0F, 2.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.5623F, 3.9423F, 0.1573F, -0.0517F, -0.0082F));

		PartDefinition tail15 = tail1.addOrReplaceChild("tail15", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0977F, -0.4659F, 8.236F, 0.1577F, -0.0862F, -0.0137F));

		PartDefinition cube_r171 = tail15.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(109, 119).addBox(0.0F, -0.2F, 0.0F, 0.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1F, -0.3943F, 3.5672F, 0.925F, 0.0F, 0.0F));

		PartDefinition cube_r172 = tail15.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(78, 122).addBox(0.5F, -0.1129F, -0.5754F, 0.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6F, -0.2117F, 1.4423F, 0.9687F, 0.0F, 0.0F));

		PartDefinition cube_r173 = tail15.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(27, 131).addBox(0.5F, -4.7823F, -0.1162F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6F, -2.2614F, 2.6426F, -0.0305F, 0.0F, 0.0F));

		PartDefinition cube_r174 = tail15.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(7, 126).addBox(0.5F, -5.3073F, -0.2162F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6F, -1.6138F, 0.7877F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r175 = tail15.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(89, 73).mirror().addBox(-2.0F, 0.0F, 5.0F, 2.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6F, -0.1046F, -4.242F, 0.1573F, 0.0517F, 0.0082F));

		PartDefinition cube_r176 = tail15.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(89, 73).addBox(0.0F, 0.0F, 5.0F, 2.0F, 0.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4F, -0.1046F, -4.242F, 0.1573F, -0.0517F, -0.0082F));

		PartDefinition cube_r177 = tail15.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(97, 6).addBox(-0.5F, -0.5F, -3.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.1F, -7.6196F, 1.655F, 0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r178 = tail15.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(41, 73).addBox(0.0F, -1.9F, 4.1F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.6F, 0.8F, -4.2F, 0.1571F, 0.0F, 0.0F));

		PartDefinition tail = tail15.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0962F, -1.6042F, 4.47F, 0.1314F, -0.0865F, -0.0114F));

		PartDefinition cube_r179 = tail.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(44, 34).mirror().addBox(-2.0F, 0.0F, -1.0F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1F, -0.0381F, 0.9544F, 0.1575F, 0.069F, 0.0109F));

		PartDefinition cube_r180 = tail.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(44, 34).addBox(0.0F, 0.0F, -1.0F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1F, -0.0381F, 0.9544F, 0.1575F, -0.069F, -0.0109F));

		PartDefinition cube_r181 = tail.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(0, 70).addBox(-0.5F, -0.7F, -3.5F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -5.8615F, 2.5632F, 0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r182 = tail.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(19, 52).addBox(0.0F, -1.9F, 9.1F, 1.0F, 2.0F, 7.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.5F, 2.4308F, -8.8805F, 0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r183 = tail.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(86, 132).addBox(0.0F, 1.2F, -0.3F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.548F, 6.0799F, 0.8552F, 0.0F, 0.0F));

		PartDefinition cube_r184 = tail.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(115, 119).addBox(0.0F, -0.2F, 0.0F, 0.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.1364F, 3.7429F, 0.8814F, 0.0F, 0.0F));

		PartDefinition cube_r185 = tail.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(112, 119).addBox(0.0F, -0.7F, 0.0F, 0.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.903F, 1.7675F, 0.8814F, 0.0F, 0.0F));

		PartDefinition cube_r186 = tail.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(89, 111).addBox(0.5F, -4.0073F, -0.0162F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -1.4867F, 5.7705F, 0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r187 = tail.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(132, 29).addBox(0.5F, -3.8073F, -0.0162F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -1.6262F, 3.7753F, 0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r188 = tail.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(129, 131).addBox(0.5F, -4.1823F, -0.0162F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -1.2832F, 1.8025F, -0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r189 = tail.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(77, 131).addBox(0.5F, -4.3823F, -0.0162F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -1.0395F, -0.1826F, -0.0524F, 0.0F, 0.0F));

		PartDefinition tail2 = tail.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.4624F, 6.8232F, 0.1853F, -0.1654F, -0.034F));

		PartDefinition cube_r190 = tail2.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(80, 22).addBox(0.0F, -3.4561F, -0.0316F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8424F, 7.0228F, -0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r191 = tail2.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(136, 66).addBox(0.0F, -3.4561F, 0.0684F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0254F, 4.9307F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r192 = tail2.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(95, 135).addBox(0.0F, -3.5061F, -0.1316F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.1823F, 3.1376F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r193 = tail2.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(56, 134).addBox(0.0F, -3.5811F, 0.0684F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.374F, 0.946F, -0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r194 = tail2.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(38, 42).addBox(-0.5F, -1.3F, -1.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.005F))
				.texOffs(19, 42).addBox(-0.5F, -1.9F, -1.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.426F, 1.046F, 0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r195 = tail2.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(132, 117).addBox(0.0F, 0.6F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0741F, 1.94F, 0.7505F, 0.0F, 0.0F));

		PartDefinition cube_r196 = tail2.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(92, 132).addBox(0.0F, -0.4F, -0.5F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.028F, 6.1965F, 0.829F, 0.0F, 0.0F));

		PartDefinition cube_r197 = tail2.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(89, 132).addBox(0.0F, 0.8F, -0.2F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2458F, 3.5777F, 0.7592F, 0.0F, 0.0F));

		PartDefinition cube_r198 = tail2.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(57, 57).mirror().addBox(-0.9F, 0.0F, 1.0F, 1.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6F, -0.4564F, 0.0304F, 0.0175F, 0.0698F, 0.0012F));

		PartDefinition cube_r199 = tail2.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(57, 57).addBox(-0.1F, 0.0F, 1.0F, 1.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, -0.4564F, 0.0304F, 0.0175F, -0.0698F, -0.0012F));

		PartDefinition cube_r200 = tail2.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(57, 48).addBox(-0.5F, -0.7F, -3.0F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.005F))
				.texOffs(57, 48).addBox(-0.5F, -0.7F, -5.0F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.0256F, 3.9513F, -0.1134F, 0.0F, 0.0F));

		PartDefinition tail8 = tail2.addOrReplaceChild("tail8", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.7776F, 8.1476F, 0.0528F, -0.1307F, -0.0069F));

		PartDefinition cube_r201 = tail8.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(61, 94).addBox(-0.5F, -0.6F, -1.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.6615F, 2.3149F, -0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r202 = tail8.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(74, 79).addBox(-0.5F, -1.9F, 7.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.2035F, -7.1016F, 0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r203 = tail8.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(101, 136).addBox(0.0F, -0.2F, -0.5F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0245F, 3.9397F, 0.6196F, 0.0F, 0.0F));

		PartDefinition cube_r204 = tail8.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(98, 136).addBox(0.0F, 0.2F, -0.5F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0846F, 1.901F, 0.6632F, 0.0F, 0.0F));

		PartDefinition cube_r205 = tail8.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(67, 136).addBox(0.0F, 0.3F, -0.5F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.2422F, -0.1152F, 0.7156F, 0.0F, 0.0F));

		PartDefinition cube_r206 = tail8.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(47, 101).addBox(0.0F, -2.5061F, -0.0316F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5965F, 2.8984F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r207 = tail8.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(7, 99).addBox(0.0F, -2.7561F, -0.0316F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5965F, 0.8984F, -0.1134F, 0.0F, 0.0F));

		PartDefinition tail6 = tail8.addOrReplaceChild("tail6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1035F, 4.8984F, 0.0788F, -0.087F, -0.0069F));

		PartDefinition cube_r208 = tail6.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(111, 11).addBox(-0.5F, -0.4F, 0.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, -3.6445F, 1.9132F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r209 = tail6.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(111, 11).addBox(-0.5F, -0.4F, -2.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.6445F, 1.9132F, -0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r210 = tail6.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(93, 14).addBox(-0.5F, -1.9F, 12.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0992F, -12.0061F, 0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r211 = tail6.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(135, 143).addBox(0.0F, 0.2F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3951F, 3.0677F, 0.4887F, 0.0F, 0.0F));

		PartDefinition cube_r212 = tail6.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(34, 142).addBox(0.0F, 0.1F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0427F, 1.0965F, 0.5323F, 0.0F, 0.0F));

		PartDefinition cube_r213 = tail6.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(120, 16).addBox(0.0F, -2.3061F, -0.0316F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.7009F, 1.9939F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r214 = tail6.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(132, 140).addBox(0.0F, -2.4561F, -0.1316F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.7009F, 0.0939F, -0.1222F, 0.0F, 0.0F));

		PartDefinition tail3 = tail6.addOrReplaceChild("tail3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.3267F, 3.9978F, -0.0175F, -0.0873F, 0.0015F));

		PartDefinition cube_r215 = tail3.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(120, 145).addBox(0.0F, -1.7628F, 0.0016F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.834F, 3.8963F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r216 = tail3.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(145, 116).addBox(0.0F, -1.7628F, -0.0984F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.834F, 1.9963F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r217 = tail3.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(145, 55).addBox(0.0F, 0.6F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.1036F, 3.2148F, 0.4887F, 0.0F, 0.0F));

		PartDefinition cube_r218 = tail3.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(145, 33).addBox(0.0F, 0.8F, -0.2F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.1338F, 0.8613F, 0.5411F, 0.0F, 0.0F));

		PartDefinition cube_r219 = tail3.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(121, 54).addBox(0.0F, -1.7128F, -0.9984F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.834F, 0.8963F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r220 = tail3.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(40, 95).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -3.0938F, 0.7795F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r221 = tail3.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(0, 78).addBox(-0.5F, 0.1F, 0.2F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -0.834F, -0.3037F, 0.0524F, 0.0F, 0.0F));

		PartDefinition tail7 = tail3.addOrReplaceChild("tail7", CubeListBuilder.create().texOffs(63, 145).addBox(0.0F, -1.548F, 2.9119F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8489F, 4.9861F, -0.035F, 0.0872F, -0.0031F));

		PartDefinition cube_r222 = tail7.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(96, 65).addBox(-0.5F, -0.6F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -1.8599F, 1.8219F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r223 = tail7.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(93, 93).addBox(-0.5F, 0.1F, 5.2F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 0.0148F, -5.2897F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r224 = tail7.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(60, 145).addBox(0.0F, -1.6128F, 0.0016F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0148F, 0.9103F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r225 = tail7.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(145, 59).addBox(0.0F, 0.8F, -0.2F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4125F, 1.9014F, 0.5323F, 0.0F, 0.0F));

		PartDefinition cube_r226 = tail7.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(57, 145).addBox(0.0F, 0.7F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.6F, 0.2F, 0.5323F, 0.0F, 0.0F));

		PartDefinition tail9 = tail7.addOrReplaceChild("tail9", CubeListBuilder.create().texOffs(145, 72).addBox(0.0F, -1.6547F, 1.0677F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(96, 145).addBox(0.0F, -1.696F, 3.0526F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(75, 31).addBox(0.0F, -1.696F, 5.0526F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.1099F, 3.8437F, -0.035F, 0.0872F, -0.0031F));

		PartDefinition cube_r227 = tail9.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(64, 65).addBox(-0.5F, -0.1F, -6.1F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -2.1941F, 6.0775F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r228 = tail9.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(63, 34).addBox(-0.5F, 0.1F, 9.2F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -0.0951F, -9.1335F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r229 = tail9.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(92, 65).addBox(0.0F, -0.1F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.152F, 4.4886F, 0.4276F, 0.0F, 0.0F));

		PartDefinition cube_r230 = tail9.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(93, 145).addBox(0.0F, 0.2F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3096F, 2.4724F, 0.4887F, 0.0F, 0.0F));

		PartDefinition cube_r231 = tail9.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(145, 76).addBox(0.0F, 0.1F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.5646F, 0.4787F, 0.576F, 0.0F, 0.0F));

		PartDefinition tail4 = tail9.addOrReplaceChild("tail4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.3811F, 5.9106F, 0.0176F, 0.1309F, 0.0023F));

		PartDefinition cube_r232 = tail4.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(103, 61).addBox(0.0F, 2.3F, 5.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(36, 97).addBox(0.0F, 1.4F, 3.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(58, 96).addBox(0.0F, 0.6F, 1.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.5331F, -1.4219F, 0.4276F, 0.0F, 0.0F));

		PartDefinition cube_r233 = tail4.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(97, 108).addBox(0.0F, -0.625F, 3.95F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(25, 104).addBox(0.0F, -0.825F, 1.95F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(78, 45).addBox(0.0F, -0.925F, -0.05F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2899F, 1.042F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r234 = tail4.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(26, 70).addBox(-0.5F, -0.1F, -0.2F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.8201F, 0.2805F, -0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r235 = tail4.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(49, 65).addBox(-0.5F, 0.0F, -0.2F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4209F, 0.2316F, -0.0349F, 0.0F, 0.0F));

		PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create().texOffs(13, 78).addBox(-0.5F, -1.0076F, 0.0188F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 0.7471F, 5.8912F, -0.1577F, 0.0862F, -0.0137F));

		PartDefinition cube_r236 = tail5.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(123, 145).addBox(0.0F, 4.2F, 9.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(145, 96).addBox(0.0F, 3.2F, 7.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2519F, -7.3717F, 0.4276F, 0.0F, 0.0F));

		PartDefinition cube_r237 = tail5.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(128, 51).addBox(0.0F, -0.625F, 7.95F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(125, 67).addBox(0.0F, -0.625F, 5.95F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0371F, -4.8492F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r238 = tail5.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(81, 52).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.0F, -2.0076F, 0.0188F, -0.0698F, 0.0F, 0.0F));

		PartDefinition tail10 = tail5.addOrReplaceChild("tail10", CubeListBuilder.create().texOffs(26, 78).addBox(-0.5F, -0.5698F, -0.0226F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -0.4379F, 5.0414F, -0.1056F, 0.1302F, -0.0138F));

		PartDefinition cube_r239 = tail10.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(145, 37).addBox(0.0F, 5.8F, 11.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(132, 36).addBox(0.0F, 6.5F, 13.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.186F, -12.4132F, 0.4276F, 0.0F, 0.0F));

		PartDefinition tail11 = tail10.addOrReplaceChild("tail11", CubeListBuilder.create().texOffs(78, 31).addBox(-0.5F, -0.5698F, -0.0226F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, -0.0532F, 0.1743F, -0.0092F));

		PartDefinition cube_r240 = tail11.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(145, 127).addBox(0.0F, 8.8F, 19.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(145, 124).addBox(0.0F, 8.1F, 17.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(145, 80).addBox(0.0F, 7.3F, 15.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.186F, -17.4132F, 0.4276F, 0.0F, 0.0F));

		PartDefinition tail12 = tail11.addOrReplaceChild("tail12", CubeListBuilder.create().texOffs(78, 38).addBox(-0.5F, -0.0698F, -0.0226F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -0.5F, 5.0F, -0.1418F, 0.1728F, -0.0245F));

		PartDefinition tail13 = tail12.addOrReplaceChild("tail13", CubeListBuilder.create().texOffs(79, 62).addBox(-0.5F, -0.0698F, -0.0226F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, -0.0894F, 0.2173F, -0.0193F));

		PartDefinition tail14 = tail13.addOrReplaceChild("tail14", CubeListBuilder.create().texOffs(94, 0).addBox(-0.5F, -0.0698F, -0.0226F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, -0.0903F, 0.2608F, -0.0233F));

		PartDefinition bone = tail1.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0F, -8.9064F, 11.5992F));

		PartDefinition body = hips.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -1.1628F, -4.1022F, -0.017F, 0.1745F, 0.0046F));

		PartDefinition cube_r241 = body.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(102, 31).mirror().addBox(-7.6882F, -2.8327F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4821F, -0.2953F, -2.8761F, -0.0284F, -0.0644F, -1.447F));

		PartDefinition cube_r242 = body.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(139, 16).mirror().addBox(-3.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4821F, -0.2953F, -2.8761F, -0.0596F, -0.0376F, -0.8534F));

		PartDefinition cube_r243 = body.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(70, 139).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4821F, -0.2953F, -2.8761F, -0.0699F, -0.0089F, -0.4179F));

		PartDefinition cube_r244 = body.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(70, 139).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5179F, -0.2936F, -2.8829F, -0.0643F, 0.0213F, 0.4214F));

		PartDefinition cube_r245 = body.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(139, 16).addBox(1.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5179F, -0.2936F, -2.8829F, -0.0493F, 0.0465F, 0.8573F));

		PartDefinition cube_r246 = body.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(102, 31).addBox(2.6882F, -2.8327F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5179F, -0.2936F, -2.8829F, -0.0149F, 0.0661F, 1.4513F));

		PartDefinition cube_r247 = body.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(63, 109).addBox(-0.5F, -4.9522F, 1.9886F, 0.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -1.4213F, -5.8697F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r248 = body.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(81, 45).addBox(-1.0F, -6.8F, 2.9F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.005F))
				.texOffs(61, 73).addBox(-1.0F, 0.0F, 2.9F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.5F, -1.669F, -8.7704F, -0.0698F, 0.0F, 0.0F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create().texOffs(0, 28).addBox(-0.5F, -0.2003F, -9.0764F, 1.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.294F, -5.7704F, -0.078F, -0.0368F, 0.0032F));

		PartDefinition cube_r249 = body2.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(84, 111).addBox(0.0F, -5.0018F, -0.2627F, 0.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.181F, -0.7709F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r250 = body2.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(92, 108).addBox(0.0F, -5.1122F, -2.0627F, 0.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.181F, -1.971F, -0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r251 = body2.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(0, 108).addBox(0.0F, -5.0617F, 0.1386F, 0.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1518F, -7.1721F, 0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r252 = body2.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(132, 124).addBox(0.0F, -4.8617F, 0.1386F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0995F, -9.1714F, 0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r253 = body2.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(58, 4).mirror().addBox(-11.6882F, -2.8327F, -0.5F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7497F, -5.9764F, 0.048F, 0.2659F, -1.3916F));

		PartDefinition cube_r254 = body2.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(97, 12).mirror().addBox(-3.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7497F, -5.9764F, 0.19F, 0.1932F, -0.7861F));

		PartDefinition cube_r255 = body2.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(135, 83).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7497F, -5.9764F, 0.253F, 0.0958F, -0.356F));

		PartDefinition cube_r256 = body2.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(135, 103).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7497F, -8.4764F, 0.2928F, 0.1143F, -0.3172F));

		PartDefinition cube_r257 = body2.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(136, 26).mirror().addBox(-3.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7497F, -8.4764F, 0.219F, 0.2265F, -0.7454F));

		PartDefinition cube_r258 = body2.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(52, 32).mirror().addBox(-12.6882F, -2.8327F, -0.5F, 10.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7497F, -8.4764F, 0.0524F, 0.3095F, -1.3556F));

		PartDefinition cube_r259 = body2.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(65, 27).mirror().addBox(-10.6882F, -2.8327F, -0.5F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7997F, -2.9764F, 0.0081F, 0.1767F, -1.4475F));

		PartDefinition cube_r260 = body2.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(136, 49).mirror().addBox(-3.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7997F, -2.9764F, 0.1062F, 0.1417F, -0.8473F));

		PartDefinition cube_r261 = body2.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(136, 51).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7997F, -2.9764F, 0.156F, 0.0838F, -0.4119F));

		PartDefinition cube_r262 = body2.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(79, 69).mirror().addBox(-9.6882F, -2.8327F, -0.5F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7997F, -0.0764F, -0.0069F, 0.0554F, -1.4493F));

		PartDefinition cube_r263 = body2.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(136, 72).mirror().addBox(-3.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7997F, -0.0764F, 0.0253F, 0.0498F, -0.855F));

		PartDefinition cube_r264 = body2.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(137, 53).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7997F, -0.0764F, 0.044F, 0.0345F, -0.4186F));

		PartDefinition cube_r265 = body2.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(137, 53).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7997F, -0.0764F, 0.044F, -0.0345F, 0.4186F));

		PartDefinition cube_r266 = body2.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(136, 72).addBox(1.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7997F, -0.0764F, 0.0253F, -0.0498F, 0.855F));

		PartDefinition cube_r267 = body2.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(79, 69).addBox(2.6881F, -2.8327F, -0.5F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7997F, -0.0764F, -0.0069F, -0.0554F, 1.4493F));

		PartDefinition cube_r268 = body2.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(136, 51).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7997F, -2.9764F, 0.156F, -0.0838F, 0.4119F));

		PartDefinition cube_r269 = body2.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(0, 0).addBox(-3.5F, -3.0F, 0.0F, 7.0F, 3.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 15.8805F, -11.0439F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r270 = body2.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(136, 49).addBox(1.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7997F, -2.9764F, 0.1062F, -0.1417F, 0.8473F));

		PartDefinition cube_r271 = body2.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(65, 27).addBox(2.6881F, -2.8327F, -0.5F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7997F, -2.9764F, 0.0081F, -0.1767F, 1.4475F));

		PartDefinition cube_r272 = body2.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(52, 32).addBox(2.6881F, -2.8327F, -0.5F, 10.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7497F, -8.4764F, 0.0524F, -0.3095F, 1.3556F));

		PartDefinition cube_r273 = body2.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(136, 26).addBox(1.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7497F, -8.4764F, 0.219F, -0.2265F, 0.7454F));

		PartDefinition cube_r274 = body2.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(135, 103).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7497F, -8.4764F, 0.2928F, -0.1143F, 0.3172F));

		PartDefinition cube_r275 = body2.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(135, 83).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7497F, -5.9764F, 0.253F, -0.0958F, 0.356F));

		PartDefinition cube_r276 = body2.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(97, 12).addBox(1.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7497F, -5.9764F, 0.19F, -0.1932F, 0.7861F));

		PartDefinition cube_r277 = body2.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(58, 4).addBox(2.6881F, -2.8327F, -0.5F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7497F, -5.9764F, 0.048F, -0.2659F, 1.3916F));

		PartDefinition cube_r278 = body2.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(0, 51).addBox(-0.5F, -0.675F, -4.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.1003F, -4.0764F, 0.0349F, 0.0F, 0.0F));

		PartDefinition chest = body2.addOrReplaceChild("chest", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.1396F, -9.0331F, 0.0261F, -0.1298F, 0.0016F));

		PartDefinition cube_r279 = chest.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(14, 110).addBox(-0.5F, -0.7F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -5.5943F, -1.3441F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r280 = chest.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(16, 104).addBox(-0.5F, -2.2141F, -0.0945F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 2.0661F, -3.0179F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r281 = chest.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(128, 43).addBox(0.0F, -4.8306F, -0.1325F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0661F, -1.9179F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r282 = chest.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(13, 133).addBox(0.0F, -4.6967F, -0.0424F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0194F, -3.9774F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r283 = chest.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(33, 8).addBox(-4.7922F, -0.2434F, -1.117F, 6.0F, 1.0F, 2.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(1.7922F, 13.2125F, -8.8743F, -0.3142F, 0.0F, 0.0F));

		PartDefinition cube_r284 = chest.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(137, 55).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.8161F, -1.6179F, 0.2616F, 0.0942F, -0.269F));

		PartDefinition cube_r285 = chest.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(137, 85).mirror().addBox(-3.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.8161F, -1.6179F, 0.1986F, 0.1953F, -0.6982F));

		PartDefinition cube_r286 = chest.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(58, 0).mirror().addBox(-12.6882F, -2.8327F, -0.5F, 10.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.8161F, -1.6179F, 0.054F, 0.2725F, -1.3037F));

		PartDefinition cube_r287 = chest.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(58, 2).mirror().addBox(-12.6882F, -2.8327F, -0.5F, 10.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7661F, -3.5179F, 0.0545F, 0.2538F, -1.3574F));

		PartDefinition cube_r288 = chest.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(137, 87).mirror().addBox(-3.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7661F, -3.5179F, 0.1882F, 0.1796F, -0.7539F));

		PartDefinition cube_r289 = chest.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(137, 94).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7661F, -3.5179F, 0.2457F, 0.0842F, -0.3242F));

		PartDefinition cube_r290 = chest.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(58, 6).mirror().addBox(-11.6882F, -2.8327F, -0.5F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 1.1661F, -5.4179F, 0.0658F, 0.25F, -1.3913F));

		PartDefinition cube_r291 = chest.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(137, 96).mirror().addBox(-3.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 1.1661F, -5.4179F, 0.1952F, 0.1703F, -0.7894F));

		PartDefinition cube_r292 = chest.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(137, 105).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 1.1661F, -5.4179F, 0.2481F, 0.0729F, -0.3607F));

		PartDefinition cube_r293 = chest.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(137, 107).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 1.1661F, -7.4179F, 0.2428F, 0.0835F, -0.3797F));

		PartDefinition cube_r294 = chest.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(137, 109).mirror().addBox(-3.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 1.1661F, -7.4179F, 0.1859F, 0.1778F, -0.8096F));

		PartDefinition cube_r295 = chest.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(65, 29).mirror().addBox(-10.6882F, -2.8327F, -0.5F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 1.1661F, -7.4179F, 0.0536F, 0.251F, -1.4129F));

		PartDefinition cube_r296 = chest.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(71, 8).mirror().addBox(-1.5493F, -0.0572F, -5.3262F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.7922F, 13.2125F, -8.8743F, -0.4558F, -0.4373F, 0.2047F));

		PartDefinition cube_r297 = chest.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(65, 29).addBox(2.6881F, -2.8327F, -0.5F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.1661F, -7.4179F, 0.0536F, -0.251F, 1.4129F));

		PartDefinition cube_r298 = chest.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(137, 109).addBox(1.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.1661F, -7.4179F, 0.1859F, -0.1778F, 0.8096F));

		PartDefinition cube_r299 = chest.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(137, 107).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.1661F, -7.4179F, 0.2428F, -0.0835F, 0.3797F));

		PartDefinition cube_r300 = chest.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(10, 133).addBox(0.0F, -4.4927F, 0.0163F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.1882F, -8.0315F, 0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r301 = chest.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(137, 105).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.1661F, -5.4179F, 0.2481F, -0.0729F, 0.3607F));

		PartDefinition cube_r302 = chest.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(137, 96).addBox(1.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.1661F, -5.4179F, 0.1952F, -0.1703F, 0.7894F));

		PartDefinition cube_r303 = chest.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(58, 6).addBox(2.6881F, -2.8327F, -0.5F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.1661F, -5.4179F, 0.0658F, -0.25F, 1.3913F));

		PartDefinition cube_r304 = chest.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(137, 94).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7661F, -3.5179F, 0.2457F, -0.0842F, 0.3242F));

		PartDefinition cube_r305 = chest.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(137, 87).addBox(1.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7661F, -3.5179F, 0.1882F, -0.1796F, 0.7539F));

		PartDefinition cube_r306 = chest.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(58, 2).addBox(2.6881F, -2.8327F, -0.5F, 10.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7661F, -3.5179F, 0.0545F, -0.2538F, 1.3574F));

		PartDefinition cube_r307 = chest.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(58, 0).addBox(2.6881F, -2.8327F, -0.5F, 10.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.8161F, -1.6179F, 0.054F, -0.2725F, 1.3037F));

		PartDefinition cube_r308 = chest.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(137, 85).addBox(1.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.8161F, -1.6179F, 0.1986F, -0.1953F, 0.6982F));

		PartDefinition cube_r309 = chest.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(21, 34).addBox(-3.0F, -2.0F, -5.0F, 6.0F, 2.0F, 5.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 15.9464F, -2.4143F, -0.2531F, 0.0F, 0.0F));

		PartDefinition cube_r310 = chest.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(137, 55).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.8161F, -1.6179F, 0.2616F, -0.0942F, 0.269F));

		PartDefinition cube_r311 = chest.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(132, 131).addBox(0.0F, -4.9127F, -0.0632F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3661F, -6.0179F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r312 = chest.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(71, 8).addBox(-0.4507F, -0.0572F, -5.3262F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7922F, 13.2125F, -8.8743F, -0.4558F, 0.4373F, -0.2047F));

		PartDefinition cube_r313 = chest.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(61, 81).addBox(-2.7922F, -0.0572F, -4.9562F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(1.7922F, 13.2125F, -8.8743F, -0.4102F, 0.0F, 0.0F));

		PartDefinition cube_r314 = chest.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(39, 81).addBox(-0.5F, -0.5F, -0.1F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.0F, -5.1888F, -8.1625F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r315 = chest.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(0, 61).addBox(-0.5F, -0.1119F, -5.8679F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.0F, -0.0339F, -3.1179F, 0.0524F, 0.0F, 0.0F));

		PartDefinition bone2 = chest.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(3.8691F, 7.4876F, -7.0587F, -0.0353F, 0.0981F, -0.1959F));

		PartDefinition cube_r316 = bone2.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(97, 111).addBox(-0.5F, -4.0F, -2.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.3584F, -9.198F, 3.0659F, 2.4086F, -0.0009F, -0.0174F));

		PartDefinition cube_r317 = bone2.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(91, 28).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.4219F, -5.7018F, 0.278F, 1.3614F, -0.0009F, -0.0174F));

		PartDefinition cube_r318 = bone2.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(65, 18).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.4997F, -1.2332F, 0.4392F, 1.1432F, -0.0009F, -0.0174F));

		PartDefinition cube_r319 = bone2.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(125, 30).addBox(-0.5F, -0.5F, -0.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.5137F, -0.6343F, -3.4991F, -1.3875F, -0.0009F, -0.0174F));

		PartDefinition cube_r320 = bone2.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(118, 124).addBox(-0.5F, -2.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.5277F, 0.3098F, -0.8329F, 0.4451F, -0.0009F, -0.0174F));

		PartDefinition cube_r321 = bone2.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(87, 79).addBox(-0.5F, -2.075F, -1.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.5425F, 1.129F, -1.4111F, 0.8814F, -0.0009F, -0.0174F));

		PartDefinition cube_r322 = bone2.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(130, 95).addBox(-1.1114F, -1.6093F, -1.97F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8876F, 3.021F, -2.6742F, 0.1013F, 0.4221F, 0.5083F));

		PartDefinition cube_r323 = bone2.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(135, 29).addBox(-0.5F, -2.5F, 0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.2175F, 3.7942F, -2.4934F, 0.4504F, 0.4221F, 0.5083F));

		PartDefinition cube_r324 = bone2.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(10, 124).addBox(-0.5F, -2.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.9304F, 0.5505F, -7.3959F, -2.2548F, 0.4221F, 0.5083F));

		PartDefinition cube_r325 = bone2.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(124, 5).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.014F)), PartPose.offsetAndRotation(-2.0497F, 2.1465F, -7.8433F, 2.8939F, 0.4221F, 0.5083F));

		PartDefinition cube_r326 = bone2.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(123, 114).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-2.6605F, 3.9088F, -7.1214F, 1.9776F, 0.4221F, 0.5083F));

		PartDefinition cube_r327 = bone2.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(35, 112).addBox(-0.5F, -1.5F, -3.5F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4499F, 2.4804F, -4.3695F, 1.0613F, 0.4221F, 0.5083F));

		PartDefinition cube_r328 = bone2.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(22, 85).addBox(-1.1114F, -4.2749F, -2.6964F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.8876F, 3.021F, -2.6742F, 1.0613F, 0.4221F, 0.5083F));

		PartDefinition bone4 = chest.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.8691F, 7.4876F, -7.0587F, -0.0353F, -0.0981F, 0.1959F));

		PartDefinition cube_r329 = bone4.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(97, 111).mirror().addBox(-0.5F, -4.0F, -2.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.3584F, -9.198F, 3.0659F, 2.4086F, 0.0009F, 0.0174F));

		PartDefinition cube_r330 = bone4.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(91, 28).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.4219F, -5.7018F, 0.278F, 1.3614F, 0.0009F, 0.0174F));

		PartDefinition cube_r331 = bone4.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(65, 18).mirror().addBox(-0.5F, -2.0F, 0.0F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.4997F, -1.2332F, 0.4392F, 1.1432F, 0.0009F, 0.0174F));

		PartDefinition cube_r332 = bone4.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(125, 30).mirror().addBox(-0.5F, -0.5F, -0.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.5137F, -0.6343F, -3.4991F, -1.3875F, 0.0009F, 0.0174F));

		PartDefinition cube_r333 = bone4.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(118, 124).mirror().addBox(-0.5F, -2.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.5277F, 0.3098F, -0.8329F, 0.4451F, 0.0009F, 0.0174F));

		PartDefinition cube_r334 = bone4.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(87, 79).mirror().addBox(-0.5F, -2.075F, -1.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.5425F, 1.129F, -1.4111F, 0.8814F, 0.0009F, 0.0174F));

		PartDefinition cube_r335 = bone4.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(130, 95).mirror().addBox(0.1114F, -1.6093F, -1.97F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.8876F, 3.021F, -2.6742F, 0.1013F, -0.4221F, -0.5083F));

		PartDefinition cube_r336 = bone4.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(135, 29).mirror().addBox(-0.5F, -2.5F, 0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(0.2175F, 3.7942F, -2.4934F, 0.4504F, -0.4221F, -0.5083F));

		PartDefinition cube_r337 = bone4.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(10, 124).mirror().addBox(-0.5F, -2.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(0.9304F, 0.5505F, -7.3959F, -2.2548F, -0.4221F, -0.5083F));

		PartDefinition cube_r338 = bone4.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(124, 5).mirror().addBox(-0.5F, 0.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.014F)).mirror(false), PartPose.offsetAndRotation(2.0497F, 2.1465F, -7.8433F, 2.8939F, -0.4221F, -0.5083F));

		PartDefinition cube_r339 = bone4.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(123, 114).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(2.6605F, 3.9088F, -7.1214F, 1.9776F, -0.4221F, -0.5083F));

		PartDefinition cube_r340 = bone4.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(35, 112).mirror().addBox(-0.5F, -1.5F, -3.5F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.4499F, 2.4804F, -4.3695F, 1.0613F, -0.4221F, -0.5083F));

		PartDefinition cube_r341 = bone4.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(22, 85).mirror().addBox(0.1114F, -4.2749F, -2.6964F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-0.8876F, 3.021F, -2.6742F, 1.0613F, -0.4221F, -0.5083F));

		PartDefinition leftArm1 = chest.addOrReplaceChild("leftArm1", CubeListBuilder.create(), PartPose.offsetAndRotation(5.2403F, 10.8161F, -9.5191F, 0.4887F, 0.2618F, 0.0F));

		PartDefinition cube_r342 = leftArm1.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(144, 83).addBox(-0.5F, -1.6F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(83, 144).addBox(-0.5F, -1.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.2706F, 0.9418F, -0.5192F, -0.06F, -0.7676F, 0.1498F));

		PartDefinition cube_r343 = leftArm1.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(78, 144).addBox(-0.5F, 0.7F, 0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2706F, 0.9418F, -0.5192F, -0.6272F, -0.7676F, 0.1498F));

		PartDefinition cube_r344 = leftArm1.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(135, 33).addBox(-0.5F, -0.7F, -0.175F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2706F, 0.9418F, -0.5192F, -0.2782F, -0.7676F, 0.1498F));

		PartDefinition cube_r345 = leftArm1.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(134, 90).addBox(6.0F, -1.3842F, 0.0838F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.5F, 0.9847F, -1.1107F, -0.2895F, -0.0786F, -0.067F));

		PartDefinition cube_r346 = leftArm1.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(132, 85).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, 3.5586F, -0.2597F, 0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r347 = leftArm1.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(132, 53).addBox(-0.5F, 0.1F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.4219F, -0.1138F, 0.1134F, 0.0F, 0.0F));

		PartDefinition leftArm2 = leftArm1.addOrReplaceChild("leftArm2", CubeListBuilder.create().texOffs(118, 97).addBox(-0.8F, -1.2307F, -0.4734F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(125, 101).addBox(-0.8F, -0.2307F, -1.5734F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2754F, 7.4576F, 0.8083F, -1.3555F, 0.0156F, 0.0164F));

		PartDefinition leftHand = leftArm2.addOrReplaceChild("leftHand", CubeListBuilder.create(), PartPose.offsetAndRotation(0.1491F, 3.7411F, 0.3533F, 0.0F, 0.0F, 0.1745F));

		PartDefinition cube_r348 = leftHand.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(134, 14).addBox(-0.5F, -1.0F, -0.225F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.5F, 1.1742F, 0.3036F, 0.5585F, 0.0F, 0.0F));

		PartDefinition cube_r349 = leftHand.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(0, 99).addBox(0.0F, -2.5F, -0.2F, 1.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 2.5F, -1.4F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r350 = leftHand.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(114, 40).addBox(-1.0F, -0.2F, -0.6F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-1.0F, 0.2032F, -1.2796F, -0.3578F, 0.0F, 0.0F));

		PartDefinition rightArm1 = chest.addOrReplaceChild("rightArm1", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.2403F, 10.8161F, -9.5191F, 0.8378F, -0.2618F, 0.0F));

		PartDefinition cube_r351 = rightArm1.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(144, 104).addBox(-0.5F, -1.6F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(144, 93).addBox(-0.5F, -1.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.2706F, 0.9418F, -0.5192F, -0.06F, 0.7676F, -0.1498F));

		PartDefinition cube_r352 = rightArm1.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(88, 144).addBox(-0.5F, 0.7F, 0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2706F, 0.9418F, -0.5192F, -0.6272F, 0.7676F, -0.1498F));

		PartDefinition cube_r353 = rightArm1.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(136, 4).addBox(-0.5F, -0.7F, -0.175F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2706F, 0.9418F, -0.5192F, -0.2782F, 0.7676F, -0.1498F));

		PartDefinition cube_r354 = rightArm1.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(109, 134).addBox(-7.0F, -1.3842F, 0.0838F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.5F, 0.9847F, -1.1107F, -0.2895F, 0.0786F, 0.067F));

		PartDefinition cube_r355 = rightArm1.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(46, 133).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, 3.5586F, -0.2597F, 0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r356 = rightArm1.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(41, 133).addBox(-0.5F, 0.1F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.4219F, -0.1138F, 0.1134F, 0.0F, 0.0F));

		PartDefinition rightArm2 = rightArm1.addOrReplaceChild("rightArm2", CubeListBuilder.create().texOffs(99, 118).addBox(-0.2F, -1.2307F, -0.4734F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(104, 127).addBox(-0.2F, -0.2307F, -1.5734F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.2754F, 7.4576F, 0.8083F, -1.05F, -0.0156F, -0.0164F));

		PartDefinition rightHand = rightArm2.addOrReplaceChild("rightHand", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.1491F, 3.7411F, 0.3533F, 0.0F, 0.0F, -0.1745F));

		PartDefinition cube_r357 = rightHand.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(51, 134).addBox(-0.5F, -1.0F, -0.225F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.5F, 1.1742F, 0.3036F, 0.5585F, 0.0F, 0.0F));

		PartDefinition cube_r358 = rightHand.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(93, 99).addBox(-1.0F, -2.5F, -0.2F, 1.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 2.5F, -1.4F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r359 = rightHand.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(114, 46).addBox(-1.0F, -0.2F, -0.6F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(1.0F, 0.2032F, -1.2796F, -0.1833F, 0.0F, 0.0F));

		PartDefinition neck1 = chest.addOrReplaceChild("neck1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.2841F, -8.4851F, -0.384F, 0.0F, 0.0F));

		PartDefinition cube_r360 = neck1.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(30, 133).addBox(0.0F, -4.4459F, -0.016F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.6361F, -1.9481F, 0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r361 = neck1.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(139, 70).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 1.282F, -1.3328F, 0.5733F, 0.2062F, -0.3315F));

		PartDefinition cube_r362 = neck1.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(77, 139).mirror().addBox(-3.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 1.282F, -1.3328F, 0.4475F, 0.4224F, -0.7313F));

		PartDefinition cube_r363 = neck1.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(79, 71).mirror().addBox(-9.6882F, -2.8327F, -0.5F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 1.282F, -1.3328F, 0.1186F, 0.5951F, -1.3858F));

		PartDefinition cube_r364 = neck1.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(139, 70).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.282F, -1.3328F, 0.5733F, -0.2062F, 0.3315F));

		PartDefinition cube_r365 = neck1.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(77, 139).addBox(1.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.282F, -1.3328F, 0.4475F, -0.4224F, 0.7313F));

		PartDefinition cube_r366 = neck1.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(79, 71).addBox(2.6881F, -2.8327F, -0.5F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.282F, -1.3328F, 0.1186F, -0.5951F, 1.3858F));

		PartDefinition cube_r367 = neck1.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(144, 67).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -4.5893F, -2.6949F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r368 = neck1.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(104, 92).addBox(-0.5F, -0.7F, 3.1F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 2.4719F, -5.6579F, 0.3142F, 0.0F, 0.0F));

		PartDefinition neck2 = neck1.addOrReplaceChild("neck2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.7438F, -2.3258F, 0.387F, -0.1213F, -0.0493F));

		PartDefinition cube_r369 = neck2.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(38, 133).addBox(0.0F, -4.2816F, 0.0009F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.239F, -1.8122F, -0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r370 = neck2.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(84, 139).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.2617F, -1.607F, 0.3244F, 0.1155F, -0.3716F));

		PartDefinition cube_r371 = neck2.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(139, 89).mirror().addBox(-3.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.2617F, -1.607F, 0.2478F, 0.2406F, -0.7968F));

		PartDefinition cube_r372 = neck2.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(102, 33).mirror().addBox(-7.6882F, -2.8327F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.2617F, -1.607F, 0.0681F, 0.3371F, -1.4087F));

		PartDefinition cube_r373 = neck2.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(84, 139).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.2617F, -1.607F, 0.3244F, -0.1155F, 0.3716F));

		PartDefinition cube_r374 = neck2.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(139, 89).addBox(1.8126F, -0.8452F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.2617F, -1.607F, 0.2478F, -0.2406F, 0.7968F));

		PartDefinition cube_r375 = neck2.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(102, 33).addBox(2.6881F, -2.8327F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.2617F, -1.607F, 0.0681F, -0.3371F, 1.4087F));

		PartDefinition cube_r376 = neck2.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(5, 110).addBox(-0.5F, -1.3F, -1.3F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.9515F, -0.845F, 0.096F, 0.0F, 0.0F));

		PartDefinition cube_r377 = neck2.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(105, 0).addBox(-0.5F, 1.4F, 5.2F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.3859F, -7.7876F, -0.1222F, 0.0F, 0.0F));

		PartDefinition neck5 = neck2.addOrReplaceChild("neck5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.3606F, -2.3471F, -0.2203F, -0.1264F, 0.0341F));

		PartDefinition cube_r378 = neck5.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(144, 64).addBox(-0.5F, -1.2F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -4.487F, -1.0579F, 0.1396F, 0.0F, 0.0F));

		PartDefinition cube_r379 = neck5.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(67, 103).addBox(-0.5F, 1.4F, 3.2F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -2.9754F, -5.9788F, -0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r380 = neck5.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(137, 111).mirror().addBox(-1.7892F, 0.4011F, -0.2462F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.2903F, -2.9743F, 0.2216F, 0.7816F, -1.0141F));

		PartDefinition cube_r381 = neck5.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(15, 75).mirror().addBox(-4.7911F, -0.3926F, -0.2462F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.2903F, -2.9743F, -0.2221F, 0.7815F, -1.6338F));

		PartDefinition cube_r382 = neck5.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(94, 56).mirror().addBox(-4.7911F, -0.3926F, -0.2462F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.2903F, -0.9742F, -0.2088F, 0.6073F, -1.6253F));

		PartDefinition cube_r383 = neck5.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(139, 91).mirror().addBox(-1.7892F, 0.4011F, -0.2462F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.2903F, -0.9742F, 0.1078F, 0.63F, -1.0882F));

		PartDefinition cube_r384 = neck5.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(139, 91).addBox(-0.2108F, 0.4011F, -0.2462F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.2903F, -0.9742F, 0.1078F, -0.63F, 1.0882F));

		PartDefinition cube_r385 = neck5.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(94, 56).addBox(1.7911F, -0.3926F, -0.2462F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.2903F, -0.9742F, -0.2088F, -0.6073F, 1.6253F));

		PartDefinition cube_r386 = neck5.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(15, 75).addBox(1.7911F, -0.3926F, -0.2462F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.2903F, -2.9743F, -0.2221F, -0.7815F, 1.6338F));

		PartDefinition cube_r387 = neck5.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(137, 111).addBox(-0.2108F, 0.4011F, -0.2462F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.2903F, -2.9743F, 0.2216F, -0.7816F, 1.0141F));

		PartDefinition cube_r388 = neck5.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(124, 136).addBox(0.0F, -4.4566F, -0.1491F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6059F, -2.9414F, -0.1396F, 0.0F, 0.0F));

		PartDefinition cube_r389 = neck5.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(131, 14).addBox(0.0F, -4.0566F, -0.1491F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8842F, -0.9608F, -0.0349F, 0.0F, 0.0F));

		PartDefinition neck4 = neck5.addOrReplaceChild("neck4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.0819F, -2.7815F, -0.3467F, -0.0971F, -0.0096F));

		PartDefinition cube_r390 = neck4.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(137, 113).mirror().addBox(-1.7659F, 0.3925F, -0.2552F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.2153F, -1.9127F, 0.6221F, 0.9947F, -0.6856F));

		PartDefinition cube_r391 = neck4.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(137, 115).mirror().addBox(-3.7663F, -0.3906F, -0.2552F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.2153F, -1.9127F, -0.1495F, 1.1066F, -1.5599F));

		PartDefinition cube_r392 = neck4.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(41, 138).mirror().addBox(-1.7659F, 0.3925F, -0.2552F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.2153F, -3.7127F, 0.5741F, 0.972F, -0.7256F));

		PartDefinition cube_r393 = neck4.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(81, 59).mirror().addBox(-4.7663F, -0.3906F, -0.2552F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.2153F, -3.7127F, -0.1503F, 1.0717F, -1.5606F));

		PartDefinition cube_r394 = neck4.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(81, 59).addBox(1.7663F, -0.3906F, -0.2552F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.2153F, -3.7127F, -0.1503F, -1.0717F, 1.5606F));

		PartDefinition cube_r395 = neck4.addOrReplaceChild("cube_r395", CubeListBuilder.create().texOffs(41, 138).addBox(-0.2341F, 0.3925F, -0.2552F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.2153F, -3.7127F, 0.5741F, -0.972F, 0.7256F));

		PartDefinition cube_r396 = neck4.addOrReplaceChild("cube_r396", CubeListBuilder.create().texOffs(137, 115).addBox(1.7663F, -0.3906F, -0.2552F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.2153F, -1.9127F, -0.1495F, -1.1066F, 1.5599F));

		PartDefinition cube_r397 = neck4.addOrReplaceChild("cube_r397", CubeListBuilder.create().texOffs(137, 113).addBox(-0.2341F, 0.3925F, -0.2552F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.2153F, -1.9127F, 0.6221F, -0.9947F, 0.6856F));

		PartDefinition cube_r398 = neck4.addOrReplaceChild("cube_r398", CubeListBuilder.create().texOffs(135, 137).addBox(0.0F, -2.4677F, -0.0582F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.4916F, -3.9211F, -0.1484F, 0.0F, 0.0F));

		PartDefinition cube_r399 = neck4.addOrReplaceChild("cube_r399", CubeListBuilder.create().texOffs(119, 137).addBox(0.0F, -3.0677F, -0.0582F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.2697F, -1.931F, 0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r400 = neck4.addOrReplaceChild("cube_r400", CubeListBuilder.create().texOffs(109, 108).addBox(-0.5F, -0.6F, -0.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.1049F, -3.4733F, 0.2269F, 0.0F, 0.0F));

		PartDefinition cube_r401 = neck4.addOrReplaceChild("cube_r401", CubeListBuilder.create().texOffs(86, 7).addBox(-0.5F, 1.4F, 0.2F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.9504F, -3.9173F, -0.1222F, 0.0F, 0.0F));

		PartDefinition neck3 = neck4.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.5407F, -3.7756F, 0.1463F, -0.1234F, -0.0619F));

		PartDefinition cube_r402 = neck3.addOrReplaceChild("cube_r402", CubeListBuilder.create().texOffs(48, 138).mirror().addBox(-1.8547F, 0.4809F, -0.6322F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, -1.3534F, -3.4609F, 0.416F, 0.6757F, -1.0136F));

		PartDefinition cube_r403 = neck3.addOrReplaceChild("cube_r403", CubeListBuilder.create().texOffs(17, 140).mirror().addBox(-3.8842F, -0.3479F, -0.6322F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, -1.3534F, -3.4609F, 0.0301F, 0.7755F, -1.5857F));

		PartDefinition cube_r404 = neck3.addOrReplaceChild("cube_r404", CubeListBuilder.create().texOffs(104, 138).mirror().addBox(-1.8351F, 0.472F, -0.617F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, -0.6534F, -1.6609F, 0.3306F, 0.5553F, -1.0103F));

		PartDefinition cube_r405 = neck3.addOrReplaceChild("cube_r405", CubeListBuilder.create().texOffs(111, 138).mirror().addBox(-3.8627F, -0.3478F, -0.617F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, -0.6534F, -1.6609F, 0.0339F, 0.6365F, -1.5305F));

		PartDefinition cube_r406 = neck3.addOrReplaceChild("cube_r406", CubeListBuilder.create().texOffs(111, 138).addBox(1.8627F, -0.3478F, -0.617F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -0.6534F, -1.6609F, 0.0339F, -0.6365F, 1.5305F));

		PartDefinition cube_r407 = neck3.addOrReplaceChild("cube_r407", CubeListBuilder.create().texOffs(104, 138).addBox(-0.1649F, 0.472F, -0.617F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -0.6534F, -1.6609F, 0.3306F, -0.5553F, 1.0103F));

		PartDefinition cube_r408 = neck3.addOrReplaceChild("cube_r408", CubeListBuilder.create().texOffs(17, 140).addBox(1.8842F, -0.3479F, -0.6322F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -1.3534F, -3.4609F, 0.0301F, -0.7755F, 1.5857F));

		PartDefinition cube_r409 = neck3.addOrReplaceChild("cube_r409", CubeListBuilder.create().texOffs(48, 138).addBox(-0.1453F, 0.4809F, -0.6322F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -1.3534F, -3.4609F, 0.416F, -0.6757F, 1.0136F));

		PartDefinition cube_r410 = neck3.addOrReplaceChild("cube_r410", CubeListBuilder.create().texOffs(145, 120).addBox(0.5F, -1.9458F, -0.9223F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -2.2414F, -2.3239F, -0.3752F, 0.0F, 0.0F));

		PartDefinition cube_r411 = neck3.addOrReplaceChild("cube_r411", CubeListBuilder.create().texOffs(138, 143).addBox(0.5F, -2.269F, -0.9772F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -1.3795F, -0.4528F, -0.4014F, 0.0F, 0.0F));

		PartDefinition cube_r412 = neck3.addOrReplaceChild("cube_r412", CubeListBuilder.create().texOffs(109, 103).addBox(-0.5F, -1.1F, -2.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -3.4117F, -0.5295F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r413 = neck3.addOrReplaceChild("cube_r413", CubeListBuilder.create().texOffs(74, 86).addBox(0.0F, 1.0F, -5.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.5F, -1.3168F, 1.7621F, -0.48F, 0.0F, 0.0F));

		PartDefinition neck = neck3.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -2.6216F, -3.0653F, -0.3775F, -0.1142F, -0.0466F));

		PartDefinition cube_r414 = neck.addOrReplaceChild("cube_r414", CubeListBuilder.create().texOffs(127, 138).mirror().addBox(-1.6988F, 0.3663F, -0.6156F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 1.4057F, -1.5945F, 0.8154F, 0.9709F, -0.7645F));

		PartDefinition cube_r415 = neck.addOrReplaceChild("cube_r415", CubeListBuilder.create().texOffs(138, 137).mirror().addBox(-3.6944F, -0.3859F, -0.6156F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 1.4057F, -1.5945F, 0.0612F, 1.1726F, -1.6082F));

		PartDefinition cube_r416 = neck.addOrReplaceChild("cube_r416", CubeListBuilder.create().texOffs(138, 137).addBox(1.6944F, -0.3859F, -0.6156F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 1.4057F, -1.5945F, 0.0612F, -1.1726F, 1.6082F));

		PartDefinition cube_r417 = neck.addOrReplaceChild("cube_r417", CubeListBuilder.create().texOffs(143, 139).addBox(0.5F, -2.1207F, -0.1013F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.1331F, -1.8626F, 0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r418 = neck.addOrReplaceChild("cube_r418", CubeListBuilder.create().texOffs(144, 52).addBox(0.0F, -1.2185F, -1.0683F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -1.4894F, 0.0579F, -0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r419 = neck.addOrReplaceChild("cube_r419", CubeListBuilder.create().texOffs(52, 144).addBox(0.0F, -1.4185F, -2.7683F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(105, 44).addBox(0.0F, 1.3815F, -3.2683F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -1.4894F, 0.0579F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r420 = neck.addOrReplaceChild("cube_r420", CubeListBuilder.create().texOffs(127, 138).addBox(-0.3012F, 0.3663F, -0.6156F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 1.4057F, -1.5945F, 0.8154F, -0.9709F, 0.7645F));

		PartDefinition neck6 = neck.addOrReplaceChild("neck6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.1345F, -2.4236F, 0.4728F, -0.0777F, -0.0397F));

		PartDefinition cube_r421 = neck6.addOrReplaceChild("cube_r421", CubeListBuilder.create().texOffs(0, 139).mirror().addBox(-1.6988F, 0.3663F, -0.6156F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.5212F, -1.221F, 0.5806F, 0.7985F, -0.9472F));

		PartDefinition cube_r422 = neck6.addOrReplaceChild("cube_r422", CubeListBuilder.create().texOffs(96, 71).mirror().addBox(-2.6944F, -0.3859F, -0.6156F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.5212F, -1.221F, 0.0756F, 0.9458F, -1.5956F));

		PartDefinition cube_r423 = neck6.addOrReplaceChild("cube_r423", CubeListBuilder.create().texOffs(96, 71).addBox(1.6944F, -0.3859F, -0.6156F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.5212F, -1.221F, 0.0756F, -0.9458F, 1.5956F));

		PartDefinition cube_r424 = neck6.addOrReplaceChild("cube_r424", CubeListBuilder.create().texOffs(13, 144).addBox(0.5F, -1.0207F, 1.7987F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(0, 144).addBox(0.5F, -1.3207F, 3.7987F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -2.074F, -4.6686F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r425 = neck6.addOrReplaceChild("cube_r425", CubeListBuilder.create().texOffs(109, 98).addBox(0.0F, -1.2185F, -3.2683F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.005F))
				.texOffs(85, 86).addBox(0.0F, 1.3815F, -4.2683F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.5F, -2.474F, 0.0314F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r426 = neck6.addOrReplaceChild("cube_r426", CubeListBuilder.create().texOffs(0, 139).addBox(-0.3012F, 0.3663F, -0.6156F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.5212F, -1.221F, 0.5806F, -0.7985F, 0.9472F));

		PartDefinition head = neck6.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.6058F, -3.4138F, -0.0614F, -0.1343F, -0.1274F));

		PartDefinition cube_r427 = head.addOrReplaceChild("cube_r427", CubeListBuilder.create().texOffs(88, 128).addBox(-0.5F, -0.5095F, -0.8587F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.01F, 2.5869F, -15.4091F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r428 = head.addOrReplaceChild("cube_r428", CubeListBuilder.create().texOffs(140, 0).addBox(-0.5F, -0.1F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.01F, 4.251F, -16.1849F, 1.9024F, 0.0F, 0.0F));

		PartDefinition cube_r429 = head.addOrReplaceChild("cube_r429", CubeListBuilder.create().texOffs(129, 25).addBox(-0.5F, -0.9F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.01F, 3.4609F, -16.31F, -2.9845F, 0.0F, 0.0F));

		PartDefinition cube_r430 = head.addOrReplaceChild("cube_r430", CubeListBuilder.create().texOffs(139, 12).addBox(-0.5F, -1.9F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.01F, 2.6623F, -16.2612F, -1.6319F, 0.0F, 0.0F));

		PartDefinition cube_r431 = head.addOrReplaceChild("cube_r431", CubeListBuilder.create().texOffs(121, 0).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.01F, 1.3105F, -15.4534F, 0.7767F, 0.0F, 0.0F));

		PartDefinition cube_r432 = head.addOrReplaceChild("cube_r432", CubeListBuilder.create().texOffs(128, 75).addBox(-0.5F, -1.0418F, -0.9626F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.01F, 2.5869F, -15.4091F, -0.7069F, 0.0F, 0.0F));

		PartDefinition cube_r433 = head.addOrReplaceChild("cube_r433", CubeListBuilder.create().texOffs(22, 144).addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.01F, -0.4421F, -14.1586F, 1.3614F, 0.0F, 0.0F));

		PartDefinition cube_r434 = head.addOrReplaceChild("cube_r434", CubeListBuilder.create().texOffs(3, 144).addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(0.01F, -1.1838F, -13.8589F, 2.7576F, 0.0F, 0.0F));

		PartDefinition cube_r435 = head.addOrReplaceChild("cube_r435", CubeListBuilder.create().texOffs(139, 8).addBox(-0.5F, -1.9F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.007F, -1.8001F, -13.3459F, -2.2602F, 0.0F, 0.0F));

		PartDefinition cube_r436 = head.addOrReplaceChild("cube_r436", CubeListBuilder.create().texOffs(7, 140).addBox(-0.5F, -0.4F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(0.007F, -1.3653F, -11.0631F, 1.4661F, 0.0F, 0.0F));

		PartDefinition cube_r437 = head.addOrReplaceChild("cube_r437", CubeListBuilder.create().texOffs(45, 106).addBox(-0.5F, -0.1F, -2.9F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.007F, -2.1225F, -11.861F, 0.8116F, 0.0F, 0.0F));

		PartDefinition cube_r438 = head.addOrReplaceChild("cube_r438", CubeListBuilder.create().texOffs(37, 144).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.007F, -2.2061F, -12.6566F, -0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r439 = head.addOrReplaceChild("cube_r439", CubeListBuilder.create().texOffs(109, 35).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(0.007F, -2.2061F, -12.6566F, -1.0385F, 0.0F, 0.0F));

		PartDefinition cube_r440 = head.addOrReplaceChild("cube_r440", CubeListBuilder.create().texOffs(81, 0).addBox(-0.5F, -0.15F, -0.1F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 3.3525F, -14.8568F, 0.0079F, 0.0F, 0.0F));

		PartDefinition cube_r441 = head.addOrReplaceChild("cube_r441", CubeListBuilder.create().texOffs(80, 15).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 4.0816F, -9.9251F, 0.2174F, 0.0F, 0.0F));

		PartDefinition cube_r442 = head.addOrReplaceChild("cube_r442", CubeListBuilder.create().texOffs(115, 30).addBox(-1.0F, -0.4F, 0.6375F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.01F))
				.texOffs(102, 71).addBox(-1.0F, -0.4F, -2.3375F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 2.5064F, -3.0706F, 0.0254F, 0.0F, 0.0F));

		PartDefinition cube_r443 = head.addOrReplaceChild("cube_r443", CubeListBuilder.create().texOffs(102, 26).addBox(-1.5F, -0.7F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 1.7975F, -0.8051F, 0.3221F, 0.0F, 0.0F));

		PartDefinition cube_r444 = head.addOrReplaceChild("cube_r444", CubeListBuilder.create().texOffs(38, 129).addBox(-0.5F, -0.8162F, -1.9735F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -1.7283F, -1.6388F, 0.5061F, 0.0F, 0.0F));

		PartDefinition cube_r445 = head.addOrReplaceChild("cube_r445", CubeListBuilder.create().texOffs(45, 129).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.0F, -2.4903F, -2.041F, 1.6842F, 0.0F, 0.0F));

		PartDefinition cube_r446 = head.addOrReplaceChild("cube_r446", CubeListBuilder.create().texOffs(105, 50).addBox(-0.5F, 0.0579F, -3.3717F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -2.3031F, -2.0014F, 0.2554F, 0.0F, 0.0F));

		PartDefinition cube_r447 = head.addOrReplaceChild("cube_r447", CubeListBuilder.create().texOffs(84, 22).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -1.9762F, -3.6841F, -0.0413F, 0.0F, 0.0F));

		PartDefinition cube_r448 = head.addOrReplaceChild("cube_r448", CubeListBuilder.create().texOffs(12, 115).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -1.9762F, -3.6841F, -1.4812F, 0.0F, 0.0F));

		PartDefinition cube_r449 = head.addOrReplaceChild("cube_r449", CubeListBuilder.create().texOffs(94, 50).addBox(-1.5F, -2.675F, -1.3F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.9225F, -0.7572F, 0.2094F, 0.0F, 0.0F));

		PartDefinition leftFace = head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offsetAndRotation(1.972F, 1.3098F, -0.183F, 0.0F, -0.0524F, 0.0F));

		PartDefinition cube_r450 = leftFace.addOrReplaceChild("cube_r450", CubeListBuilder.create().texOffs(59, 138).addBox(-0.7F, -1.225F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(-1.6462F, -2.8925F, -1.5914F, 2.1647F, 1.3004F, -0.3466F));

		PartDefinition cube_r451 = leftFace.addOrReplaceChild("cube_r451", CubeListBuilder.create().texOffs(61, 87).addBox(-0.55F, -0.95F, -2.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(-1.5347F, -2.1826F, -8.5166F, 0.3472F, 0.137F, 0.2083F));

		PartDefinition cube_r452 = leftFace.addOrReplaceChild("cube_r452", CubeListBuilder.create().texOffs(117, 6).addBox(-1.4484F, 1.1851F, 0.7272F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -2.4251F, -3.068F, 0.3088F, 0.138F));

		PartDefinition cube_r453 = leftFace.addOrReplaceChild("cube_r453", CubeListBuilder.create().texOffs(120, 11).addBox(-1.7175F, -0.3019F, -2.7131F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -2.4251F, -1.8505F, 0.1643F, 0.1727F));

		PartDefinition cube_r454 = leftFace.addOrReplaceChild("cube_r454", CubeListBuilder.create().texOffs(135, 79).addBox(-0.9966F, -1.163F, -2.685F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -1.3251F, 1.7761F, 0.1047F, -0.0348F));

		PartDefinition cube_r455 = leftFace.addOrReplaceChild("cube_r455", CubeListBuilder.create().texOffs(141, 18).addBox(-0.9966F, 1.7644F, 0.332F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -1.3251F, 0.3537F, 0.1047F, -0.0348F));

		PartDefinition cube_r456 = leftFace.addOrReplaceChild("cube_r456", CubeListBuilder.create().texOffs(116, 113).addBox(-0.4516F, -1.3647F, -1.9797F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(-0.9267F, -3.2515F, -6.2621F, 1.2396F, 0.211F, 0.2767F));

		PartDefinition cube_r457 = leftFace.addOrReplaceChild("cube_r457", CubeListBuilder.create().texOffs(0, 130).addBox(-0.4516F, 0.5195F, -0.6879F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(-0.9267F, -3.2515F, -6.2621F, 0.7332F, 0.2967F, 0.4555F));

		PartDefinition cube_r458 = leftFace.addOrReplaceChild("cube_r458", CubeListBuilder.create().texOffs(10, 129).addBox(-0.4516F, -0.1258F, -0.2016F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(-0.9267F, -3.2515F, -6.2621F, 0.2969F, 0.2967F, 0.4555F));

		PartDefinition cube_r459 = leftFace.addOrReplaceChild("cube_r459", CubeListBuilder.create().texOffs(139, 66).addBox(-0.4516F, -1.7048F, -0.3433F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(-0.9267F, -3.2515F, -6.2621F, -0.9249F, 0.2967F, 0.4555F));

		PartDefinition cube_r460 = leftFace.addOrReplaceChild("cube_r460", CubeListBuilder.create().texOffs(144, 7).addBox(-0.4576F, -0.3626F, -1.6932F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.9267F, -3.2515F, -6.2621F, -2.1815F, 0.2967F, 0.4555F));

		PartDefinition cube_r461 = leftFace.addOrReplaceChild("cube_r461", CubeListBuilder.create().texOffs(121, 39).addBox(-0.4576F, -1.2033F, -2.205F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(-0.9267F, -3.2515F, -6.2621F, 0.716F, 0.211F, 0.2767F));

		PartDefinition cube_r462 = leftFace.addOrReplaceChild("cube_r462", CubeListBuilder.create().texOffs(138, 139).addBox(-0.4576F, -1.3147F, -0.4357F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(-0.9267F, -3.2515F, -6.2621F, 1.0823F, 0.2967F, 0.4555F));

		PartDefinition cube_r463 = leftFace.addOrReplaceChild("cube_r463", CubeListBuilder.create().texOffs(144, 13).addBox(-0.4576F, -0.0463F, 0.4155F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(-0.9267F, -3.2515F, -6.2621F, 2.3476F, 0.2967F, 0.4555F));

		PartDefinition cube_r464 = leftFace.addOrReplaceChild("cube_r464", CubeListBuilder.create().texOffs(33, 133).addBox(-0.4576F, -1.3565F, -0.7667F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(-0.9267F, -3.2515F, -6.2621F, -3.0193F, 0.2967F, 0.4555F));

		PartDefinition cube_r465 = leftFace.addOrReplaceChild("cube_r465", CubeListBuilder.create().texOffs(121, 44).addBox(-0.9966F, -1.6387F, 0.3697F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -1.3251F, -1.0513F, 0.1047F, -0.0348F));

		PartDefinition cube_r466 = leftFace.addOrReplaceChild("cube_r466", CubeListBuilder.create().texOffs(128, 63).addBox(-0.9966F, 0.8473F, 1.3158F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -1.3251F, -0.1263F, 0.1047F, -0.0348F));

		PartDefinition cube_r467 = leftFace.addOrReplaceChild("cube_r467", CubeListBuilder.create().texOffs(11, 92).addBox(-1.5F, -2.0F, -3.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-1.4646F, -3.0973F, -7.6347F, -3.1136F, 0.1269F, 0.0161F));

		PartDefinition cube_r468 = leftFace.addOrReplaceChild("cube_r468", CubeListBuilder.create().texOffs(107, 66).addBox(-1.5F, -2.5F, 0.2F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-1.3749F, -1.0576F, -6.6746F, 1.7907F, 0.1269F, 0.0161F));

		PartDefinition cube_r469 = leftFace.addOrReplaceChild("cube_r469", CubeListBuilder.create().texOffs(125, 54).addBox(-0.9322F, -1.5828F, -4.8977F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9661F, -1.3224F, -13.8013F, -2.9328F, 0.1559F, -0.015F));

		PartDefinition cube_r470 = leftFace.addOrReplaceChild("cube_r470", CubeListBuilder.create().texOffs(58, 100).addBox(-0.9322F, -3.0923F, -2.9261F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-1.9661F, -1.3224F, -13.8013F, -2.7583F, 0.1559F, -0.015F));

		PartDefinition cube_r471 = leftFace.addOrReplaceChild("cube_r471", CubeListBuilder.create().texOffs(3, 121).addBox(-0.5F, -2.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-2.5758F, 0.138F, -15.2506F, -2.4089F, 0.1341F, -0.015F));

		PartDefinition cube_r472 = leftFace.addOrReplaceChild("cube_r472", CubeListBuilder.create().texOffs(130, 113).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-2.6361F, 0.9775F, -15.7906F, 2.5653F, 0.1341F, -0.015F));

		PartDefinition cube_r473 = leftFace.addOrReplaceChild("cube_r473", CubeListBuilder.create().texOffs(140, 28).addBox(-0.5F, 0.0F, 0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.008F))
				.texOffs(24, 140).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.633F, 2.4706F, -15.9336F, 1.4745F, 0.1341F, -0.015F));

		PartDefinition cube_r474 = leftFace.addOrReplaceChild("cube_r474", CubeListBuilder.create().texOffs(140, 120).addBox(-0.5274F, -0.5847F, -1.547F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-2.387F, 2.358F, -14.3018F, 0.4273F, 0.1341F, -0.015F));

		PartDefinition cube_r475 = leftFace.addOrReplaceChild("cube_r475", CubeListBuilder.create().texOffs(98, 78).addBox(-0.5F, -0.525F, -2.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2521F, 2.6677F, -12.8036F, 3.0326F, 0.1395F, 0.0076F));

		PartDefinition cube_r476 = leftFace.addOrReplaceChild("cube_r476", CubeListBuilder.create().texOffs(130, 109).addBox(-0.5442F, -0.5704F, -1.6199F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-2.3187F, 2.6711F, -14.313F, -1.6525F, 0.1181F, -0.0654F));

		PartDefinition cube_r477 = leftFace.addOrReplaceChild("cube_r477", CubeListBuilder.create().texOffs(140, 117).addBox(-0.5117F, -0.6002F, -1.2663F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.387F, 2.358F, -14.3018F, 0.4447F, 0.1341F, -0.015F));

		PartDefinition cube_r478 = leftFace.addOrReplaceChild("cube_r478", CubeListBuilder.create().texOffs(26, 62).addBox(-0.5F, -3.0F, -1.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-1.6439F, 0.8885F, -8.6587F, 0.527F, 0.1459F, 0.0012F));

		PartDefinition cube_r479 = leftFace.addOrReplaceChild("cube_r479", CubeListBuilder.create().texOffs(131, 21).addBox(-0.32F, 1.2607F, -6.4123F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.9551F, -1.1168F, -10.3742F, 0.3252F, 0.1023F, 0.0409F));

		PartDefinition cube_r480 = leftFace.addOrReplaceChild("cube_r480", CubeListBuilder.create().texOffs(12, 140).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.4721F, 2.3163F, -7.1099F, 0.3318F, 0.1101F, -0.0015F));

		PartDefinition cube_r481 = leftFace.addOrReplaceChild("cube_r481", CubeListBuilder.create().texOffs(135, 121).addBox(-0.4493F, 0.7127F, 5.8224F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(135, 117).addBox(-0.4493F, 1.0127F, 5.0224F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(135, 99).addBox(-0.4493F, 1.1127F, 4.2224F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(80, 135).addBox(-0.4493F, 0.8127F, 3.4224F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(124, 131).addBox(-0.4493F, 0.3127F, 2.6224F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(99, 131).addBox(-0.4493F, 0.2127F, 1.8224F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(67, 131).addBox(-0.4493F, -0.1873F, 1.0224F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(131, 48).addBox(-0.4493F, -0.5873F, 0.2224F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(135, 37).addBox(-0.4493F, -0.0873F, -0.5776F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-2.3187F, 2.6711F, -14.313F, 0.2445F, 0.1101F, -0.0015F));

		PartDefinition cube_r482 = leftFace.addOrReplaceChild("cube_r482", CubeListBuilder.create().texOffs(122, 70).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-1.8862F, -0.6571F, -10.2509F, 0.4517F, 0.1527F, 0.003F));

		PartDefinition cube_r483 = leftFace.addOrReplaceChild("cube_r483", CubeListBuilder.create().texOffs(89, 123).addBox(-0.5F, -2.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8457F, 3.4371F, -9.9106F, -1.346F, 0.1527F, 0.003F));

		PartDefinition cube_r484 = leftFace.addOrReplaceChild("cube_r484", CubeListBuilder.create().texOffs(131, 4).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-1.9977F, 3.3997F, -10.8983F, -0.037F, 0.1527F, 0.003F));

		PartDefinition cube_r485 = leftFace.addOrReplaceChild("cube_r485", CubeListBuilder.create().texOffs(26, 122).addBox(-0.5F, -1.9F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-1.5547F, 3.0024F, -8.0285F, -1.1889F, 0.1527F, 0.003F));

		PartDefinition cube_r486 = leftFace.addOrReplaceChild("cube_r486", CubeListBuilder.create().texOffs(5, 115).addBox(-0.5F, -1.95F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-1.4388F, 1.4636F, -7.0828F, 0.1891F, 0.1526F, -0.0078F));

		PartDefinition cube_r487 = leftFace.addOrReplaceChild("cube_r487", CubeListBuilder.create().texOffs(77, 109).addBox(-1.1886F, -1.1527F, -1.9405F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -2.4251F, -0.1872F, 0.2835F, -0.008F));

		PartDefinition cube_r488 = leftFace.addOrReplaceChild("cube_r488", CubeListBuilder.create().texOffs(52, 87).addBox(-1.1886F, -2.3212F, -4.9198F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -2.4251F, -0.0999F, 0.2835F, -0.008F));

		PartDefinition cube_r489 = leftFace.addOrReplaceChild("cube_r489", CubeListBuilder.create().texOffs(75, 116).addBox(-1.1213F, -2.7383F, -1.997F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(104, 133).addBox(-1.1213F, -2.5574F, -2.4071F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -2.4251F, 0.1653F, 0.3229F, -0.0177F));

		PartDefinition cube_r490 = leftFace.addOrReplaceChild("cube_r490", CubeListBuilder.create().texOffs(107, 61).addBox(-1.0101F, 0.4343F, -1.2212F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -1.3251F, -1.5832F, 0.1088F, -0.049F));

		PartDefinition cube_r491 = leftFace.addOrReplaceChild("cube_r491", CubeListBuilder.create().texOffs(135, 75).addBox(-0.9105F, 0.919F, -1.3424F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -1.3251F, -0.0764F, 0.1923F, -0.0149F));

		PartDefinition cube_r492 = leftFace.addOrReplaceChild("cube_r492", CubeListBuilder.create().texOffs(81, 125).addBox(-0.9859F, 0.3485F, -3.2193F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -1.3251F, -1.5016F, 0.1047F, -0.0348F));

		PartDefinition cube_r493 = leftFace.addOrReplaceChild("cube_r493", CubeListBuilder.create().texOffs(117, 20).addBox(-0.9859F, -1.0166F, -3.0852F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -1.3251F, -1.7023F, 0.1047F, -0.0348F));

		PartDefinition cube_r494 = leftFace.addOrReplaceChild("cube_r494", CubeListBuilder.create().texOffs(68, 144).addBox(-0.9859F, -2.9398F, -1.3389F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -1.3251F, -0.8733F, 0.1047F, -0.0348F));

		PartDefinition cube_r495 = leftFace.addOrReplaceChild("cube_r495", CubeListBuilder.create().texOffs(118, 119).addBox(-0.997F, -1.514F, -0.3485F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -1.3251F, 0.1739F, 0.1047F, -0.0348F));

		PartDefinition cube_r496 = leftFace.addOrReplaceChild("cube_r496", CubeListBuilder.create().texOffs(54, 107).addBox(-0.7562F, -0.3161F, -0.1751F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.19F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -1.3251F, 1.7796F, 0.1047F, -0.0348F));

		PartDefinition cube_r497 = leftFace.addOrReplaceChild("cube_r497", CubeListBuilder.create().texOffs(131, 43).addBox(-0.7592F, -1.1431F, -0.1011F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -1.3251F, 0.4357F, 0.1047F, -0.0348F));

		PartDefinition cube_r498 = leftFace.addOrReplaceChild("cube_r498", CubeListBuilder.create().texOffs(141, 21).addBox(-0.7592F, 0.7631F, -1.6891F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.195F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -1.3251F, 1.352F, 0.1047F, -0.0348F));

		PartDefinition cube_r499 = leftFace.addOrReplaceChild("cube_r499", CubeListBuilder.create().texOffs(107, 86).addBox(-0.7592F, -0.4664F, -2.3329F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -1.3251F, 2.0065F, 0.1047F, -0.0348F));

		PartDefinition cube_r500 = leftFace.addOrReplaceChild("cube_r500", CubeListBuilder.create().texOffs(22, 131).addBox(-0.7592F, -2.3468F, -0.308F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -1.3251F, -2.8804F, 0.1047F, -0.0348F));

		PartDefinition cube_r501 = leftFace.addOrReplaceChild("cube_r501", CubeListBuilder.create().texOffs(125, 87).addBox(-0.7592F, -0.3763F, 0.3953F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -1.3251F, -1.615F, 0.1047F, -0.0348F));

		PartDefinition cube_r502 = leftFace.addOrReplaceChild("cube_r502", CubeListBuilder.create().texOffs(100, 143).addBox(-0.7562F, -1.2641F, 1.8004F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F))
				.texOffs(68, 109).addBox(-0.7562F, -0.6641F, -1.6996F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F))
				.texOffs(94, 44).addBox(-0.7562F, -1.2641F, -1.6996F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.187F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -1.3251F, 1.4567F, 0.1047F, -0.0348F));

		PartDefinition cube_r503 = leftFace.addOrReplaceChild("cube_r503", CubeListBuilder.create().texOffs(130, 105).addBox(-0.7562F, 0.8053F, -1.7397F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -1.3251F, 0.2612F, 0.1047F, -0.0348F));

		PartDefinition cube_r504 = leftFace.addOrReplaceChild("cube_r504", CubeListBuilder.create().texOffs(63, 142).addBox(-0.7562F, 1.4108F, -0.4443F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -1.3251F, -0.3933F, 0.1047F, -0.0348F));

		PartDefinition cube_r505 = leftFace.addOrReplaceChild("cube_r505", CubeListBuilder.create().texOffs(31, 129).addBox(-1.1259F, 1.0729F, -1.7962F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -2.4251F, -0.8695F, 0.288F, 0.005F));

		PartDefinition cube_r506 = leftFace.addOrReplaceChild("cube_r506", CubeListBuilder.create().texOffs(143, 24).addBox(-1.1259F, 0.3559F, -2.5812F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -2.4251F, 0.0904F, 0.288F, 0.005F));

		PartDefinition cube_r507 = leftFace.addOrReplaceChild("cube_r507", CubeListBuilder.create().texOffs(122, 142).addBox(-1.1259F, -0.9892F, -2.9156F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -2.4251F, 0.5704F, 0.288F, 0.005F));

		PartDefinition cube_r508 = leftFace.addOrReplaceChild("cube_r508", CubeListBuilder.create().texOffs(142, 101).addBox(-1.1259F, -3.0605F, -0.3357F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -2.4251F, 1.7048F, 0.288F, 0.005F));

		PartDefinition cube_r509 = leftFace.addOrReplaceChild("cube_r509", CubeListBuilder.create().texOffs(136, 18).addBox(-1.1259F, 0.1228F, 2.1293F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -2.4251F, 3.1011F, 0.288F, 0.005F));

		PartDefinition cube_r510 = leftFace.addOrReplaceChild("cube_r510", CubeListBuilder.create().texOffs(95, 142).addBox(-1.1259F, 2.6792F, -0.1269F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -2.4251F, -2.4403F, 0.288F, 0.005F));

		PartDefinition cube_r511 = leftFace.addOrReplaceChild("cube_r511", CubeListBuilder.create().texOffs(58, 142).addBox(-1.1259F, 1.7368F, -2.4622F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -2.4251F, -1.7422F, 0.288F, 0.005F));

		PartDefinition cube_r512 = leftFace.addOrReplaceChild("cube_r512", CubeListBuilder.create().texOffs(29, 142).addBox(-1.1259F, 0.0105F, -3.0131F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -2.4251F, -1.1313F, 0.288F, 0.005F));

		PartDefinition cube_r513 = leftFace.addOrReplaceChild("cube_r513", CubeListBuilder.create().texOffs(143, 49).addBox(-1.1259F, 0.1192F, -1.9389F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F))
				.texOffs(121, 49).addBox(-1.1259F, -1.7808F, -2.9389F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -2.4251F, -0.0405F, 0.288F, 0.005F));

		PartDefinition cube_r514 = leftFace.addOrReplaceChild("cube_r514", CubeListBuilder.create().texOffs(140, 32).addBox(-0.5061F, -1.1297F, 0.1055F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.542F, -1.0924F, -8.4565F, 0.4408F, 0.1482F, -0.0104F));

		PartDefinition cube_r515 = leftFace.addOrReplaceChild("cube_r515", CubeListBuilder.create().texOffs(115, 143).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-1.2097F, -2.1583F, -6.1757F, 2.9018F, 0.1482F, -0.0104F));

		PartDefinition cube_r516 = leftFace.addOrReplaceChild("cube_r516", CubeListBuilder.create().texOffs(140, 98).addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(-2.4721F, 0.5787F, -15.3262F, 2.5963F, 0.1482F, -0.0104F));

		PartDefinition cube_r517 = leftFace.addOrReplaceChild("cube_r517", CubeListBuilder.create().texOffs(135, 0).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(-2.4209F, 1.6771F, -15.0601F, 2.1949F, 0.1482F, -0.0104F));

		PartDefinition cube_r518 = leftFace.addOrReplaceChild("cube_r518", CubeListBuilder.create().texOffs(140, 80).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-2.4005F, -0.0237F, -14.8046F, -2.2906F, 0.1482F, -0.0104F));

		PartDefinition cube_r519 = leftFace.addOrReplaceChild("cube_r519", CubeListBuilder.create().texOffs(140, 77).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(-2.2983F, -0.3787F, -14.095F, -1.1125F, 0.1482F, -0.0104F));

		PartDefinition cube_r520 = leftFace.addOrReplaceChild("cube_r520", CubeListBuilder.create().texOffs(73, 144).addBox(-0.5F, 0.2F, -4.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-1.6772F, 0.8932F, -10.0236F, -0.3707F, 0.1482F, -0.0104F));

		PartDefinition cube_r521 = leftFace.addOrReplaceChild("cube_r521", CubeListBuilder.create().texOffs(42, 144).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7522F, 0.8932F, -10.0236F, -0.3707F, 0.1482F, -0.0104F));

		PartDefinition cube_r522 = leftFace.addOrReplaceChild("cube_r522", CubeListBuilder.create().texOffs(21, 116).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-1.3086F, 1.2148F, -7.074F, -1.6797F, 0.1482F, -0.0104F));

		PartDefinition cube_r523 = leftFace.addOrReplaceChild("cube_r523", CubeListBuilder.create().texOffs(141, 40).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2409F, 0.359F, -6.5611F, -2.1161F, 0.1482F, -0.0104F));

		PartDefinition cube_r524 = leftFace.addOrReplaceChild("cube_r524", CubeListBuilder.create().texOffs(127, 143).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-1.2034F, -0.5884F, -6.2433F, 2.8145F, 0.1482F, -0.0104F));

		PartDefinition cube_r525 = leftFace.addOrReplaceChild("cube_r525", CubeListBuilder.create().texOffs(110, 143).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3805F, -1.4227F, -7.3714F, 1.7237F, 0.1482F, -0.0104F));

		PartDefinition cube_r526 = leftFace.addOrReplaceChild("cube_r526", CubeListBuilder.create().texOffs(105, 143).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-1.3349F, -2.7482F, -6.9734F, 2.5091F, 0.1482F, -0.0104F));

		PartDefinition cube_r527 = leftFace.addOrReplaceChild("cube_r527", CubeListBuilder.create().texOffs(128, 59).addBox(-0.4971F, 0.7342F, -0.5941F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-1.542F, -1.0924F, -8.4565F, 1.7237F, 0.1482F, -0.0104F));

		PartDefinition cube_r528 = leftFace.addOrReplaceChild("cube_r528", CubeListBuilder.create().texOffs(33, 138).addBox(-0.4981F, -1.0726F, -0.6029F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-1.542F, -1.0924F, -8.4565F, 0.7026F, 0.1482F, -0.0104F));

		PartDefinition cube_r529 = leftFace.addOrReplaceChild("cube_r529", CubeListBuilder.create().texOffs(144, 86).addBox(-0.4981F, 0.4577F, -1.1421F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-1.542F, -1.0924F, -8.4565F, -0.7373F, 0.1482F, -0.0104F));

		PartDefinition cube_r530 = leftFace.addOrReplaceChild("cube_r530", CubeListBuilder.create().texOffs(67, 100).addBox(-0.4981F, -1.3169F, -2.144F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-1.542F, -1.0924F, -8.4565F, 0.9644F, 0.1482F, -0.0104F));

		PartDefinition cube_r531 = leftFace.addOrReplaceChild("cube_r531", CubeListBuilder.create().texOffs(109, 140).addBox(-0.8459F, -2.1019F, 1.7553F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(114, 140).addBox(-1.0709F, -2.1019F, 1.7553F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4629F, 0.0146F, -2.4251F, 1.7485F, 0.288F, 0.005F));

		PartDefinition rightFace = head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.972F, 1.3098F, -0.183F, 0.0F, 0.0524F, 0.0F));

		PartDefinition cube_r532 = rightFace.addOrReplaceChild("cube_r532", CubeListBuilder.create().texOffs(59, 138).mirror().addBox(-0.3F, -1.225F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.01F)).mirror(false), PartPose.offsetAndRotation(1.6462F, -2.8925F, -1.5914F, 2.1647F, -1.3004F, 0.3466F));

		PartDefinition cube_r533 = rightFace.addOrReplaceChild("cube_r533", CubeListBuilder.create().texOffs(61, 87).mirror().addBox(-0.45F, -0.95F, -2.0F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(1.5347F, -2.1826F, -8.5166F, 0.3472F, -0.137F, -0.2083F));

		PartDefinition cube_r534 = rightFace.addOrReplaceChild("cube_r534", CubeListBuilder.create().texOffs(117, 6).mirror().addBox(0.4484F, 1.1851F, 0.7272F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.013F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -2.4251F, -3.068F, -0.3088F, -0.138F));

		PartDefinition cube_r535 = rightFace.addOrReplaceChild("cube_r535", CubeListBuilder.create().texOffs(120, 11).mirror().addBox(0.7175F, -0.3019F, -2.7131F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.01F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -2.4251F, -1.8505F, -0.1643F, -0.1727F));

		PartDefinition cube_r536 = rightFace.addOrReplaceChild("cube_r536", CubeListBuilder.create().texOffs(135, 79).mirror().addBox(-0.0034F, -1.163F, -2.685F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -1.3251F, 1.7761F, -0.1047F, 0.0348F));

		PartDefinition cube_r537 = rightFace.addOrReplaceChild("cube_r537", CubeListBuilder.create().texOffs(141, 18).mirror().addBox(-0.0034F, 1.7644F, 0.332F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -1.3251F, 0.3537F, -0.1047F, 0.0348F));

		PartDefinition cube_r538 = rightFace.addOrReplaceChild("cube_r538", CubeListBuilder.create().texOffs(116, 113).mirror().addBox(-0.5484F, -1.3647F, -1.9797F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(0.9267F, -3.2515F, -6.2621F, 1.2396F, -0.211F, -0.2767F));

		PartDefinition cube_r539 = rightFace.addOrReplaceChild("cube_r539", CubeListBuilder.create().texOffs(0, 130).mirror().addBox(-0.5484F, 0.5195F, -0.6879F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.9267F, -3.2515F, -6.2621F, 0.7332F, -0.2967F, -0.4555F));

		PartDefinition cube_r540 = rightFace.addOrReplaceChild("cube_r540", CubeListBuilder.create().texOffs(10, 129).mirror().addBox(-0.5484F, -0.1258F, -0.2016F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(0.9267F, -3.2515F, -6.2621F, 0.2969F, -0.2967F, -0.4555F));

		PartDefinition cube_r541 = rightFace.addOrReplaceChild("cube_r541", CubeListBuilder.create().texOffs(139, 66).mirror().addBox(-0.5484F, -1.7048F, -0.3433F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(0.9267F, -3.2515F, -6.2621F, -0.9249F, -0.2967F, -0.4555F));

		PartDefinition cube_r542 = rightFace.addOrReplaceChild("cube_r542", CubeListBuilder.create().texOffs(144, 7).mirror().addBox(-0.5424F, -0.3626F, -1.6932F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.9267F, -3.2515F, -6.2621F, -2.1815F, -0.2967F, -0.4555F));

		PartDefinition cube_r543 = rightFace.addOrReplaceChild("cube_r543", CubeListBuilder.create().texOffs(121, 39).mirror().addBox(-0.5424F, -1.2033F, -2.205F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.9267F, -3.2515F, -6.2621F, 0.716F, -0.211F, -0.2767F));

		PartDefinition cube_r544 = rightFace.addOrReplaceChild("cube_r544", CubeListBuilder.create().texOffs(138, 139).mirror().addBox(-0.5424F, -1.3147F, -0.4357F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(0.9267F, -3.2515F, -6.2621F, 1.0823F, -0.2967F, -0.4555F));

		PartDefinition cube_r545 = rightFace.addOrReplaceChild("cube_r545", CubeListBuilder.create().texOffs(144, 13).mirror().addBox(-0.5424F, -0.0463F, 0.4155F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.9267F, -3.2515F, -6.2621F, 2.3476F, -0.2967F, -0.4555F));

		PartDefinition cube_r546 = rightFace.addOrReplaceChild("cube_r546", CubeListBuilder.create().texOffs(33, 133).mirror().addBox(-0.5424F, -1.3565F, -0.7667F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(0.9267F, -3.2515F, -6.2621F, -3.0193F, -0.2967F, -0.4555F));

		PartDefinition cube_r547 = rightFace.addOrReplaceChild("cube_r547", CubeListBuilder.create().texOffs(121, 44).mirror().addBox(-0.0034F, -1.6387F, 0.3697F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -1.3251F, -1.0513F, -0.1047F, 0.0348F));

		PartDefinition cube_r548 = rightFace.addOrReplaceChild("cube_r548", CubeListBuilder.create().texOffs(128, 63).mirror().addBox(-0.0034F, 0.8473F, 1.3158F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -1.3251F, -0.1263F, -0.1047F, 0.0348F));

		PartDefinition cube_r549 = rightFace.addOrReplaceChild("cube_r549", CubeListBuilder.create().texOffs(11, 92).mirror().addBox(-0.5F, -2.0F, -3.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(1.4646F, -3.0973F, -7.6347F, -3.1136F, -0.1269F, -0.0161F));

		PartDefinition cube_r550 = rightFace.addOrReplaceChild("cube_r550", CubeListBuilder.create().texOffs(107, 66).mirror().addBox(-0.5F, -2.5F, 0.2F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(1.3749F, -1.0576F, -6.6746F, 1.7907F, -0.1269F, -0.0161F));

		PartDefinition cube_r551 = rightFace.addOrReplaceChild("cube_r551", CubeListBuilder.create().texOffs(125, 54).mirror().addBox(-0.0678F, -1.5828F, -4.8977F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.9661F, -1.3224F, -13.8013F, -2.9328F, -0.1559F, 0.015F));

		PartDefinition cube_r552 = rightFace.addOrReplaceChild("cube_r552", CubeListBuilder.create().texOffs(58, 100).mirror().addBox(-0.0678F, -3.0923F, -2.9261F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(1.9661F, -1.3224F, -13.8013F, -2.7583F, -0.1559F, 0.015F));

		PartDefinition cube_r553 = rightFace.addOrReplaceChild("cube_r553", CubeListBuilder.create().texOffs(3, 121).mirror().addBox(-0.5F, -2.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(2.5758F, 0.138F, -15.2506F, -2.4089F, -0.1341F, 0.015F));

		PartDefinition cube_r554 = rightFace.addOrReplaceChild("cube_r554", CubeListBuilder.create().texOffs(130, 113).mirror().addBox(-0.5F, 0.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(2.6361F, 0.9775F, -15.7906F, 2.5653F, -0.1341F, 0.015F));

		PartDefinition cube_r555 = rightFace.addOrReplaceChild("cube_r555", CubeListBuilder.create().texOffs(140, 28).mirror().addBox(-0.5F, 0.0F, 0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.008F)).mirror(false)
				.texOffs(24, 140).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(2.633F, 2.4706F, -15.9336F, 1.4745F, -0.1341F, 0.015F));

		PartDefinition cube_r556 = rightFace.addOrReplaceChild("cube_r556", CubeListBuilder.create().texOffs(140, 120).mirror().addBox(-0.4726F, -0.5847F, -1.547F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(2.387F, 2.358F, -14.3018F, 0.4273F, -0.1341F, 0.015F));

		PartDefinition cube_r557 = rightFace.addOrReplaceChild("cube_r557", CubeListBuilder.create().texOffs(98, 78).mirror().addBox(-0.5F, -0.525F, -2.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(2.2521F, 2.6677F, -12.8036F, 3.0326F, -0.1395F, -0.0076F));

		PartDefinition cube_r558 = rightFace.addOrReplaceChild("cube_r558", CubeListBuilder.create().texOffs(130, 109).mirror().addBox(-0.4558F, -0.5704F, -1.6199F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(2.3187F, 2.6711F, -14.313F, -1.6525F, -0.1181F, 0.0654F));

		PartDefinition cube_r559 = rightFace.addOrReplaceChild("cube_r559", CubeListBuilder.create().texOffs(140, 117).mirror().addBox(-0.4883F, -0.6002F, -1.2663F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(2.387F, 2.358F, -14.3018F, 0.4447F, -0.1341F, 0.015F));

		PartDefinition cube_r560 = rightFace.addOrReplaceChild("cube_r560", CubeListBuilder.create().texOffs(26, 62).mirror().addBox(-0.5F, -3.0F, -1.5F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(1.6439F, 0.8885F, -8.6587F, 0.527F, -0.1459F, -0.0012F));

		PartDefinition cube_r561 = rightFace.addOrReplaceChild("cube_r561", CubeListBuilder.create().texOffs(131, 21).mirror().addBox(-0.68F, 1.2607F, -6.4123F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.9551F, -1.1168F, -10.3742F, 0.3252F, -0.1023F, -0.0409F));

		PartDefinition cube_r562 = rightFace.addOrReplaceChild("cube_r562", CubeListBuilder.create().texOffs(12, 140).mirror().addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.4721F, 2.3163F, -7.1099F, 0.3318F, -0.1101F, 0.0015F));

		PartDefinition cube_r563 = rightFace.addOrReplaceChild("cube_r563", CubeListBuilder.create().texOffs(135, 121).mirror().addBox(-0.5507F, 0.7127F, 5.8224F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(135, 117).mirror().addBox(-0.5507F, 1.0127F, 5.0224F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(135, 99).mirror().addBox(-0.5507F, 1.1127F, 4.2224F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(80, 135).mirror().addBox(-0.5507F, 0.8127F, 3.4224F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(124, 131).mirror().addBox(-0.5507F, 0.3127F, 2.6224F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(99, 131).mirror().addBox(-0.5507F, 0.2127F, 1.8224F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(67, 131).mirror().addBox(-0.5507F, -0.1873F, 1.0224F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(131, 48).mirror().addBox(-0.5507F, -0.5873F, 0.2224F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(135, 37).mirror().addBox(-0.5507F, -0.0873F, -0.5776F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(2.3187F, 2.6711F, -14.313F, 0.2445F, -0.1101F, 0.0015F));

		PartDefinition cube_r564 = rightFace.addOrReplaceChild("cube_r564", CubeListBuilder.create().texOffs(122, 70).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(1.8862F, -0.6571F, -10.2509F, 0.4517F, -0.1527F, -0.003F));

		PartDefinition cube_r565 = rightFace.addOrReplaceChild("cube_r565", CubeListBuilder.create().texOffs(89, 123).mirror().addBox(-0.5F, -2.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.8457F, 3.4371F, -9.9106F, -1.346F, -0.1527F, -0.003F));

		PartDefinition cube_r566 = rightFace.addOrReplaceChild("cube_r566", CubeListBuilder.create().texOffs(131, 4).mirror().addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(1.9977F, 3.3997F, -10.8983F, -0.037F, -0.1527F, -0.003F));

		PartDefinition cube_r567 = rightFace.addOrReplaceChild("cube_r567", CubeListBuilder.create().texOffs(26, 122).mirror().addBox(-0.5F, -1.9F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(1.5547F, 3.0024F, -8.0285F, -1.1889F, -0.1527F, -0.003F));

		PartDefinition cube_r568 = rightFace.addOrReplaceChild("cube_r568", CubeListBuilder.create().texOffs(5, 115).mirror().addBox(-0.5F, -1.95F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(1.4388F, 1.4636F, -7.0828F, 0.1891F, -0.1526F, 0.0078F));

		PartDefinition cube_r569 = rightFace.addOrReplaceChild("cube_r569", CubeListBuilder.create().texOffs(77, 109).mirror().addBox(0.1886F, -1.1527F, -1.9405F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -2.4251F, -0.1872F, -0.2835F, 0.008F));

		PartDefinition cube_r570 = rightFace.addOrReplaceChild("cube_r570", CubeListBuilder.create().texOffs(52, 87).mirror().addBox(0.1886F, -2.3212F, -4.9198F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -2.4251F, -0.0999F, -0.2835F, 0.008F));

		PartDefinition cube_r571 = rightFace.addOrReplaceChild("cube_r571", CubeListBuilder.create().texOffs(75, 116).mirror().addBox(0.1213F, -2.7383F, -1.997F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(104, 133).mirror().addBox(0.1213F, -2.5574F, -2.4071F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -2.4251F, 0.1653F, -0.3229F, 0.0177F));

		PartDefinition cube_r572 = rightFace.addOrReplaceChild("cube_r572", CubeListBuilder.create().texOffs(107, 61).mirror().addBox(0.0101F, 0.4343F, -1.2212F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -1.3251F, -1.5832F, -0.1088F, 0.049F));

		PartDefinition cube_r573 = rightFace.addOrReplaceChild("cube_r573", CubeListBuilder.create().texOffs(135, 75).mirror().addBox(-0.0895F, 0.919F, -1.3424F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -1.3251F, -0.0764F, -0.1923F, 0.0149F));

		PartDefinition cube_r574 = rightFace.addOrReplaceChild("cube_r574", CubeListBuilder.create().texOffs(81, 125).mirror().addBox(-0.0141F, 0.3485F, -3.2193F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -1.3251F, -1.5016F, -0.1047F, 0.0348F));

		PartDefinition cube_r575 = rightFace.addOrReplaceChild("cube_r575", CubeListBuilder.create().texOffs(117, 20).mirror().addBox(-0.0141F, -1.0166F, -3.0852F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -1.3251F, -1.7023F, -0.1047F, 0.0348F));

		PartDefinition cube_r576 = rightFace.addOrReplaceChild("cube_r576", CubeListBuilder.create().texOffs(68, 144).mirror().addBox(-0.0141F, -2.9398F, -1.3389F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -1.3251F, -0.8733F, -0.1047F, 0.0348F));

		PartDefinition cube_r577 = rightFace.addOrReplaceChild("cube_r577", CubeListBuilder.create().texOffs(118, 119).mirror().addBox(-0.003F, -1.514F, -0.3485F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -1.3251F, 0.1739F, -0.1047F, 0.0348F));

		PartDefinition cube_r578 = rightFace.addOrReplaceChild("cube_r578", CubeListBuilder.create().texOffs(54, 107).mirror().addBox(-0.2438F, -0.3161F, -0.1751F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.19F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -1.3251F, 1.7796F, -0.1047F, 0.0348F));

		PartDefinition cube_r579 = rightFace.addOrReplaceChild("cube_r579", CubeListBuilder.create().texOffs(131, 43).mirror().addBox(-0.2408F, -1.1431F, -0.1011F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -1.3251F, 0.4357F, -0.1047F, 0.0348F));

		PartDefinition cube_r580 = rightFace.addOrReplaceChild("cube_r580", CubeListBuilder.create().texOffs(141, 21).mirror().addBox(-0.2408F, 0.7631F, -1.6891F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.195F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -1.3251F, 1.352F, -0.1047F, 0.0348F));

		PartDefinition cube_r581 = rightFace.addOrReplaceChild("cube_r581", CubeListBuilder.create().texOffs(107, 86).mirror().addBox(-0.2408F, -0.4664F, -2.3329F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -1.3251F, 2.0065F, -0.1047F, 0.0348F));

		PartDefinition cube_r582 = rightFace.addOrReplaceChild("cube_r582", CubeListBuilder.create().texOffs(22, 131).mirror().addBox(-0.2408F, -2.3468F, -0.308F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -1.3251F, -2.8804F, -0.1047F, 0.0348F));

		PartDefinition cube_r583 = rightFace.addOrReplaceChild("cube_r583", CubeListBuilder.create().texOffs(125, 87).mirror().addBox(-0.2408F, -0.3763F, 0.3953F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -1.3251F, -1.615F, -0.1047F, 0.0348F));

		PartDefinition cube_r584 = rightFace.addOrReplaceChild("cube_r584", CubeListBuilder.create().texOffs(100, 143).mirror().addBox(-0.2438F, -1.2641F, 1.8004F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(68, 109).mirror().addBox(-0.2438F, -0.6641F, -1.6996F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(94, 44).mirror().addBox(-0.2438F, -1.2641F, -1.6996F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.187F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -1.3251F, 1.4567F, -0.1047F, 0.0348F));

		PartDefinition cube_r585 = rightFace.addOrReplaceChild("cube_r585", CubeListBuilder.create().texOffs(130, 105).mirror().addBox(-0.2438F, 0.8053F, -1.7397F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -1.3251F, 0.2612F, -0.1047F, 0.0348F));

		PartDefinition cube_r586 = rightFace.addOrReplaceChild("cube_r586", CubeListBuilder.create().texOffs(63, 142).mirror().addBox(-0.2438F, 1.4108F, -0.4443F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -1.3251F, -0.3933F, -0.1047F, 0.0348F));

		PartDefinition cube_r587 = rightFace.addOrReplaceChild("cube_r587", CubeListBuilder.create().texOffs(31, 129).mirror().addBox(0.1259F, 1.0729F, -1.7962F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -2.4251F, -0.8695F, -0.288F, -0.005F));

		PartDefinition cube_r588 = rightFace.addOrReplaceChild("cube_r588", CubeListBuilder.create().texOffs(143, 24).mirror().addBox(0.1259F, 0.3559F, -2.5812F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -2.4251F, 0.0904F, -0.288F, -0.005F));

		PartDefinition cube_r589 = rightFace.addOrReplaceChild("cube_r589", CubeListBuilder.create().texOffs(122, 142).mirror().addBox(0.1259F, -0.9892F, -2.9156F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -2.4251F, 0.5704F, -0.288F, -0.005F));

		PartDefinition cube_r590 = rightFace.addOrReplaceChild("cube_r590", CubeListBuilder.create().texOffs(142, 101).mirror().addBox(0.1259F, -3.0605F, -0.3357F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -2.4251F, 1.7048F, -0.288F, -0.005F));

		PartDefinition cube_r591 = rightFace.addOrReplaceChild("cube_r591", CubeListBuilder.create().texOffs(136, 18).mirror().addBox(0.1259F, 0.1228F, 2.1293F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -2.4251F, 3.1011F, -0.288F, -0.005F));

		PartDefinition cube_r592 = rightFace.addOrReplaceChild("cube_r592", CubeListBuilder.create().texOffs(95, 142).mirror().addBox(0.1259F, 2.6792F, -0.1269F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -2.4251F, -2.4403F, -0.288F, -0.005F));

		PartDefinition cube_r593 = rightFace.addOrReplaceChild("cube_r593", CubeListBuilder.create().texOffs(58, 142).mirror().addBox(0.1259F, 1.7368F, -2.4622F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -2.4251F, -1.7422F, -0.288F, -0.005F));

		PartDefinition cube_r594 = rightFace.addOrReplaceChild("cube_r594", CubeListBuilder.create().texOffs(29, 142).mirror().addBox(0.1259F, 0.0105F, -3.0131F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -2.4251F, -1.1313F, -0.288F, -0.005F));

		PartDefinition cube_r595 = rightFace.addOrReplaceChild("cube_r595", CubeListBuilder.create().texOffs(143, 49).mirror().addBox(0.1259F, 0.1192F, -1.9389F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false)
				.texOffs(121, 49).mirror().addBox(0.1259F, -1.7808F, -2.9389F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.013F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -2.4251F, -0.0405F, -0.288F, -0.005F));

		PartDefinition cube_r596 = rightFace.addOrReplaceChild("cube_r596", CubeListBuilder.create().texOffs(140, 32).mirror().addBox(-0.4939F, -1.1297F, 0.1055F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.542F, -1.0924F, -8.4565F, 0.4408F, -0.1482F, 0.0104F));

		PartDefinition cube_r597 = rightFace.addOrReplaceChild("cube_r597", CubeListBuilder.create().texOffs(115, 143).mirror().addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(1.2097F, -2.1583F, -6.1757F, 2.9018F, -0.1482F, 0.0104F));

		PartDefinition cube_r598 = rightFace.addOrReplaceChild("cube_r598", CubeListBuilder.create().texOffs(140, 98).mirror().addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(2.4721F, 0.5787F, -15.3262F, 2.5963F, -0.1482F, 0.0104F));

		PartDefinition cube_r599 = rightFace.addOrReplaceChild("cube_r599", CubeListBuilder.create().texOffs(135, 0).mirror().addBox(-0.5F, -0.1F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(2.4209F, 1.6771F, -15.0601F, 2.1949F, -0.1482F, 0.0104F));

		PartDefinition cube_r600 = rightFace.addOrReplaceChild("cube_r600", CubeListBuilder.create().texOffs(140, 80).mirror().addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(2.4005F, -0.0237F, -14.8046F, -2.2906F, -0.1482F, 0.0104F));

		PartDefinition cube_r601 = rightFace.addOrReplaceChild("cube_r601", CubeListBuilder.create().texOffs(140, 77).mirror().addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(2.2983F, -0.3787F, -14.095F, -1.1125F, -0.1482F, 0.0104F));

		PartDefinition cube_r602 = rightFace.addOrReplaceChild("cube_r602", CubeListBuilder.create().texOffs(73, 144).mirror().addBox(-0.5F, 0.2F, -4.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(1.6772F, 0.8932F, -10.0236F, -0.3707F, -0.1482F, 0.0104F));

		PartDefinition cube_r603 = rightFace.addOrReplaceChild("cube_r603", CubeListBuilder.create().texOffs(42, 144).mirror().addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.7522F, 0.8932F, -10.0236F, -0.3707F, -0.1482F, 0.0104F));

		PartDefinition cube_r604 = rightFace.addOrReplaceChild("cube_r604", CubeListBuilder.create().texOffs(21, 116).mirror().addBox(-0.5F, 0.0F, -2.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(1.3086F, 1.2148F, -7.074F, -1.6797F, -0.1482F, 0.0104F));

		PartDefinition cube_r605 = rightFace.addOrReplaceChild("cube_r605", CubeListBuilder.create().texOffs(141, 40).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.2409F, 0.359F, -6.5611F, -2.1161F, -0.1482F, 0.0104F));

		PartDefinition cube_r606 = rightFace.addOrReplaceChild("cube_r606", CubeListBuilder.create().texOffs(127, 143).mirror().addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(1.2034F, -0.5884F, -6.2433F, 2.8145F, -0.1482F, 0.0104F));

		PartDefinition cube_r607 = rightFace.addOrReplaceChild("cube_r607", CubeListBuilder.create().texOffs(110, 143).mirror().addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.3805F, -1.4227F, -7.3714F, 1.7237F, -0.1482F, 0.0104F));

		PartDefinition cube_r608 = rightFace.addOrReplaceChild("cube_r608", CubeListBuilder.create().texOffs(105, 143).mirror().addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(1.3349F, -2.7482F, -6.9734F, 2.5091F, -0.1482F, 0.0104F));

		PartDefinition cube_r609 = rightFace.addOrReplaceChild("cube_r609", CubeListBuilder.create().texOffs(128, 59).mirror().addBox(-0.5029F, 0.7342F, -0.5941F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(1.542F, -1.0924F, -8.4565F, 1.7237F, -0.1482F, 0.0104F));

		PartDefinition cube_r610 = rightFace.addOrReplaceChild("cube_r610", CubeListBuilder.create().texOffs(33, 138).mirror().addBox(-0.5019F, -1.0726F, -0.6029F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(1.542F, -1.0924F, -8.4565F, 0.7026F, -0.1482F, 0.0104F));

		PartDefinition cube_r611 = rightFace.addOrReplaceChild("cube_r611", CubeListBuilder.create().texOffs(144, 86).mirror().addBox(-0.5019F, 0.4577F, -1.1421F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(1.542F, -1.0924F, -8.4565F, -0.7373F, -0.1482F, 0.0104F));

		PartDefinition cube_r612 = rightFace.addOrReplaceChild("cube_r612", CubeListBuilder.create().texOffs(67, 100).mirror().addBox(-0.5019F, -1.3169F, -2.144F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(1.542F, -1.0924F, -8.4565F, 0.9644F, -0.1482F, 0.0104F));

		PartDefinition cube_r613 = rightFace.addOrReplaceChild("cube_r613", CubeListBuilder.create().texOffs(109, 140).mirror().addBox(-0.1541F, -2.1019F, 1.7553F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(114, 140).mirror().addBox(0.0709F, -2.1019F, 1.7553F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4629F, 0.0146F, -2.4251F, 1.7485F, -0.288F, -0.005F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 3.469F, 1.2227F, 0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r614 = jaw.addOrReplaceChild("cube_r614", CubeListBuilder.create().texOffs(140, 123).mirror().addBox(-0.6855F, -1.4423F, -1.4567F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.01F)).mirror(false), PartPose.offsetAndRotation(-1.9648F, 1.4155F, -0.4567F, -0.192F, -0.0873F, 0.0F));

		PartDefinition cube_r615 = jaw.addOrReplaceChild("cube_r615", CubeListBuilder.create().texOffs(125, 119).mirror().addBox(-0.6855F, -0.9205F, -2.1798F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.013F)).mirror(false), PartPose.offsetAndRotation(-1.9648F, 1.4155F, -0.4567F, 0.0175F, -0.0873F, 0.0F));

		PartDefinition cube_r616 = jaw.addOrReplaceChild("cube_r616", CubeListBuilder.create().texOffs(140, 126).mirror().addBox(-0.6855F, -1.6743F, -2.1683F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-1.9648F, 1.4155F, -0.4567F, -0.0175F, -0.0873F, 0.0F));

		PartDefinition cube_r617 = jaw.addOrReplaceChild("cube_r617", CubeListBuilder.create().texOffs(118, 34).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.8544F, -0.4345F, -3.8473F, -0.1309F, -0.0873F, 0.0F));

		PartDefinition cube_r618 = jaw.addOrReplaceChild("cube_r618", CubeListBuilder.create().texOffs(38, 140).mirror().addBox(0.0541F, -0.216F, -0.7332F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-2.4027F, 0.3388F, -3.9377F, -1.3265F, -0.2443F, 0.0F));

		PartDefinition cube_r619 = jaw.addOrReplaceChild("cube_r619", CubeListBuilder.create().texOffs(125, 123).mirror().addBox(0.0541F, -0.3954F, -2.8593F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-2.4027F, 0.3388F, -3.9377F, 0.0698F, -0.2443F, 0.0F));

		PartDefinition cube_r620 = jaw.addOrReplaceChild("cube_r620", CubeListBuilder.create().texOffs(127, 140).mirror().addBox(0.0291F, 1.353F, -2.8605F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(140, 129).mirror().addBox(0.0291F, 1.353F, -1.8605F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-2.4027F, 0.3388F, -3.9377F, 0.0262F, -0.2443F, 0.0F));

		PartDefinition cube_r621 = jaw.addOrReplaceChild("cube_r621", CubeListBuilder.create().texOffs(140, 132).mirror().addBox(0.0083F, -0.3975F, -3.8055F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-2.4027F, 0.3388F, -3.9377F, 0.0742F, -0.2531F, 0.0F));

		PartDefinition cube_r622 = jaw.addOrReplaceChild("cube_r622", CubeListBuilder.create().texOffs(140, 57).mirror().addBox(-1.3169F, 1.3855F, -6.8308F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(53, 140).mirror().addBox(-1.3169F, 1.9161F, -7.6223F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.1027F, 0.3388F, -8.5377F, -0.2227F, -0.065F, 0.0087F));

		PartDefinition cube_r623 = jaw.addOrReplaceChild("cube_r623", CubeListBuilder.create().texOffs(16, 136).mirror().addBox(-1.3169F, 1.0474F, -6.2681F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(21, 136).mirror().addBox(-1.3169F, 1.0474F, -5.4681F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(136, 22).mirror().addBox(-1.3169F, 0.8474F, -4.6681F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(136, 41).mirror().addBox(-1.3169F, 0.8474F, -3.8681F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(136, 45).mirror().addBox(-1.3169F, 1.1474F, -3.0681F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.1027F, 0.3388F, -8.5377F, -0.1355F, -0.065F, 0.0087F));

		PartDefinition cube_r624 = jaw.addOrReplaceChild("cube_r624", CubeListBuilder.create().texOffs(8, 144).mirror().addBox(-1.1126F, 1.5512F, -7.5051F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.1027F, 0.3388F, -8.5377F, -0.0258F, -0.065F, 0.0435F));

		PartDefinition cube_r625 = jaw.addOrReplaceChild("cube_r625", CubeListBuilder.create().texOffs(97, 20).mirror().addBox(-1.1041F, 1.5992F, -7.2067F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.1027F, 0.3388F, -7.9377F, 0.0309F, -0.065F, 0.0435F));

		PartDefinition cube_r626 = jaw.addOrReplaceChild("cube_r626", CubeListBuilder.create().texOffs(0, 126).mirror().addBox(-0.6855F, -1.4928F, -0.5611F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.0148F)).mirror(false), PartPose.offsetAndRotation(-1.9648F, 1.4155F, -0.4567F, 0.0524F, -0.0873F, 0.0F));

		PartDefinition cube_r627 = jaw.addOrReplaceChild("cube_r627", CubeListBuilder.create().texOffs(0, 141).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0153F)).mirror(false), PartPose.offsetAndRotation(-2.2504F, 0.4191F, 0.6792F, 0.2793F, -0.0873F, 0.0F));

		PartDefinition cube_r628 = jaw.addOrReplaceChild("cube_r628", CubeListBuilder.create().texOffs(127, 10).mirror().addBox(0.0541F, 0.5845F, -1.8902F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.016F)).mirror(false)
				.texOffs(17, 127).mirror().addBox(0.0541F, -0.0155F, -1.8902F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.018F)).mirror(false), PartPose.offsetAndRotation(-2.4027F, 0.3388F, -3.9377F, 0.0611F, -0.2443F, 0.0F));

		PartDefinition cube_r629 = jaw.addOrReplaceChild("cube_r629", CubeListBuilder.create().texOffs(48, 140).mirror().addBox(-0.6855F, 1.0876F, -1.0599F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.018F)).mirror(false)
				.texOffs(144, 10).mirror().addBox(-0.6855F, 2.2876F, -1.0599F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0183F)).mirror(false), PartPose.offsetAndRotation(-1.9648F, 1.4155F, -0.4567F, -1.3788F, -0.0873F, 0.0F));

		PartDefinition cube_r630 = jaw.addOrReplaceChild("cube_r630", CubeListBuilder.create().texOffs(116, 75).mirror().addBox(0.0541F, 0.4779F, -2.8673F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.0153F)).mirror(false), PartPose.offsetAndRotation(-2.4027F, 0.3388F, -3.9377F, 0.0087F, -0.2443F, 0.0F));

		PartDefinition cube_r631 = jaw.addOrReplaceChild("cube_r631", CubeListBuilder.create().texOffs(114, 52).mirror().addBox(0.0083F, 0.9453F, -4.1118F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.013F)).mirror(false), PartPose.offsetAndRotation(-2.4027F, 0.3388F, -3.9377F, -0.1833F, -0.2531F, 0.0F));

		PartDefinition cube_r632 = jaw.addOrReplaceChild("cube_r632", CubeListBuilder.create().texOffs(11, 98).mirror().addBox(-0.5F, -0.9F, -3.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.0153F)).mirror(false), PartPose.offsetAndRotation(-0.7102F, 3.6168F, -10.7598F, 0.044F, -0.065F, 0.0435F));

		PartDefinition cube_r633 = jaw.addOrReplaceChild("cube_r633", CubeListBuilder.create().texOffs(74, 62).mirror().addBox(-1.1076F, 2.2718F, -7.8958F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0153F)).mirror(false), PartPose.offsetAndRotation(-0.1027F, 0.3388F, -8.5377F, -0.1218F, -0.065F, 0.0435F));

		PartDefinition cube_r634 = jaw.addOrReplaceChild("cube_r634", CubeListBuilder.create().texOffs(0, 92).mirror().addBox(-0.219F, -0.0466F, 2.6255F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3987F, 4.0192F, -5.6599F, 0.2587F, -0.1995F, 0.0718F));

		PartDefinition cube_r635 = jaw.addOrReplaceChild("cube_r635", CubeListBuilder.create().texOffs(66, 120).mirror().addBox(0.3544F, -0.8758F, -0.2234F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3987F, 4.0192F, -5.6599F, -0.0285F, -0.41F, 0.0114F));

		PartDefinition cube_r636 = jaw.addOrReplaceChild("cube_r636", CubeListBuilder.create().texOffs(47, 144).mirror().addBox(-1.1126F, -5.4163F, -4.9225F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-0.1027F, 0.3388F, -8.5377F, 1.1523F, -0.065F, 0.0435F));

		PartDefinition cube_r637 = jaw.addOrReplaceChild("cube_r637", CubeListBuilder.create().texOffs(145, 0).mirror().addBox(-1.1076F, 6.0018F, -4.9013F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0156F)).mirror(false), PartPose.offsetAndRotation(-0.1027F, 0.3388F, -8.5377F, -0.689F, -0.065F, 0.0435F));

		PartDefinition cube_r638 = jaw.addOrReplaceChild("cube_r638", CubeListBuilder.create().texOffs(16, 145).mirror().addBox(-1.1076F, 4.0579F, 5.218F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0153F)).mirror(false), PartPose.offsetAndRotation(-0.1006F, 0.3231F, -8.5606F, -2.0853F, -0.065F, 0.0435F));

		PartDefinition cube_r639 = jaw.addOrReplaceChild("cube_r639", CubeListBuilder.create().texOffs(140, 61).mirror().addBox(-1.1076F, -4.4551F, 4.9398F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0156F)).mirror(false), PartPose.offsetAndRotation(-0.0987F, 0.3149F, -8.584F, 2.9762F, -0.065F, 0.0435F));

		PartDefinition cube_r640 = jaw.addOrReplaceChild("cube_r640", CubeListBuilder.create().texOffs(113, 25).mirror().addBox(-1.1041F, 2.102F, -3.1583F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.0153F)).mirror(false)
				.texOffs(100, 106).mirror().addBox(-1.1041F, 1.202F, -2.9583F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.015F)).mirror(false), PartPose.offsetAndRotation(-0.1027F, 0.3388F, -7.9377F, 0.1051F, -0.065F, 0.0435F));

		PartDefinition cube_r641 = jaw.addOrReplaceChild("cube_r641", CubeListBuilder.create().texOffs(141, 43).mirror().addBox(0.0083F, 3.4401F, -1.6751F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.4027F, 0.3388F, -3.9377F, -1.1476F, -0.2531F, 0.0F));

		PartDefinition cube_r642 = jaw.addOrReplaceChild("cube_r642", CubeListBuilder.create().texOffs(24, 127).mirror().addBox(-1.2169F, -1.1317F, 0.3916F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.1027F, 0.3388F, -7.9377F, -2.666F, -0.0785F, 0.0F));

		PartDefinition cube_r643 = jaw.addOrReplaceChild("cube_r643", CubeListBuilder.create().texOffs(127, 91).mirror().addBox(-1.2169F, -1.4341F, 2.2234F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.1027F, 0.3388F, -7.9377F, -2.7969F, -0.0785F, 0.0F));

		PartDefinition cube_r644 = jaw.addOrReplaceChild("cube_r644", CubeListBuilder.create().texOffs(141, 46).mirror().addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0156F)).mirror(false), PartPose.offsetAndRotation(-2.3043F, 0.762F, 1.2953F, 0.672F, -0.0873F, 0.0F));

		PartDefinition cube_r645 = jaw.addOrReplaceChild("cube_r645", CubeListBuilder.create().texOffs(135, 125).mirror().addBox(-0.5F, -2.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.015F)).mirror(false), PartPose.offsetAndRotation(-2.2361F, 1.3845F, 0.5157F, 2.0595F, -0.0873F, 0.0F));

		PartDefinition cube_r646 = jaw.addOrReplaceChild("cube_r646", CubeListBuilder.create().texOffs(125, 127).mirror().addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.0153F)).mirror(false), PartPose.offsetAndRotation(-2.0413F, 1.4405F, -1.7112F, 2.234F, -0.0873F, 0.0F));

		PartDefinition cube_r647 = jaw.addOrReplaceChild("cube_r647", CubeListBuilder.create().texOffs(135, 129).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.015F)).mirror(false), PartPose.offsetAndRotation(-2.0283F, 2.829F, -1.8597F, -2.6529F, -0.0873F, 0.0F));

		PartDefinition cube_r648 = jaw.addOrReplaceChild("cube_r648", CubeListBuilder.create().texOffs(124, 21).mirror().addBox(-0.5F, 0.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.0153F)).mirror(false), PartPose.offsetAndRotation(-1.9536F, 3.2876F, -2.7137F, -1.2566F, -0.0873F, 0.0F));

		PartDefinition cube_r649 = jaw.addOrReplaceChild("cube_r649", CubeListBuilder.create().texOffs(118, 109).mirror().addBox(0.0541F, 1.2431F, -1.3399F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.0153F)).mirror(false), PartPose.offsetAndRotation(-2.4027F, 0.3388F, -3.9377F, 0.1833F, -0.2443F, 0.0F));

		PartDefinition cube_r650 = jaw.addOrReplaceChild("cube_r650", CubeListBuilder.create().texOffs(104, 140).mirror().addBox(0.0541F, -1.806F, -3.4022F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0157F)).mirror(false), PartPose.offsetAndRotation(-2.4027F, 0.3388F, -3.9377F, 1.6232F, -0.2443F, 0.0F));

		PartDefinition cube_r651 = jaw.addOrReplaceChild("cube_r651", CubeListBuilder.create().texOffs(70, 141).mirror().addBox(0.0291F, 0.6954F, 0.8446F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.4027F, 0.3388F, -3.9377F, -1.1519F, -0.2443F, 0.0F));

		PartDefinition cube_r652 = jaw.addOrReplaceChild("cube_r652", CubeListBuilder.create().texOffs(75, 141).mirror().addBox(-0.5F, -1.4F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-1.806F, 2.7135F, -4.6872F, -1.1519F, -0.0873F, 0.0F));

		PartDefinition cube_r653 = jaw.addOrReplaceChild("cube_r653", CubeListBuilder.create().texOffs(80, 141).mirror().addBox(0.0291F, -0.1664F, 0.8792F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-2.4027F, 0.3388F, -3.9377F, -1.6755F, -0.2443F, 0.0F));

		PartDefinition cube_r654 = jaw.addOrReplaceChild("cube_r654", CubeListBuilder.create().texOffs(85, 141).mirror().addBox(0.0291F, -1.6779F, 1.0041F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-2.4027F, 0.3388F, -3.9377F, -3.0281F, -0.2443F, 0.0F));

		PartDefinition cube_r655 = jaw.addOrReplaceChild("cube_r655", CubeListBuilder.create().texOffs(90, 141).mirror().addBox(0.0291F, -3.1109F, -0.8593F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-2.4027F, 0.3388F, -3.9377F, 2.0769F, -0.2443F, 0.0F));

		PartDefinition cube_r656 = jaw.addOrReplaceChild("cube_r656", CubeListBuilder.create().texOffs(66, 120).addBox(-0.3544F, -0.8758F, -0.2234F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3987F, 4.0192F, -5.6599F, -0.0285F, 0.41F, -0.0114F));

		PartDefinition cube_r657 = jaw.addOrReplaceChild("cube_r657", CubeListBuilder.create().texOffs(0, 92).addBox(0.219F, -0.0466F, 2.6255F, 0.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3987F, 4.0192F, -5.6599F, 0.2587F, 0.1995F, -0.0718F));

		PartDefinition cube_r658 = jaw.addOrReplaceChild("cube_r658", CubeListBuilder.create().texOffs(140, 61).addBox(0.1076F, -4.4551F, 4.9398F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0156F)), PartPose.offsetAndRotation(0.0987F, 0.3149F, -8.584F, 2.9762F, 0.065F, -0.0435F));

		PartDefinition cube_r659 = jaw.addOrReplaceChild("cube_r659", CubeListBuilder.create().texOffs(16, 145).addBox(0.1076F, 4.0579F, 5.218F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0153F)), PartPose.offsetAndRotation(0.1006F, 0.3231F, -8.5606F, -2.0853F, 0.065F, -0.0435F));

		PartDefinition cube_r660 = jaw.addOrReplaceChild("cube_r660", CubeListBuilder.create().texOffs(145, 0).addBox(0.1076F, 6.0018F, -4.9013F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0156F)), PartPose.offsetAndRotation(0.1027F, 0.3388F, -8.5377F, -0.689F, 0.065F, -0.0435F));

		PartDefinition cube_r661 = jaw.addOrReplaceChild("cube_r661", CubeListBuilder.create().texOffs(74, 62).addBox(0.1076F, 2.2718F, -7.8958F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0153F)), PartPose.offsetAndRotation(0.1027F, 0.3388F, -8.5377F, -0.1218F, 0.065F, -0.0435F));

		PartDefinition cube_r662 = jaw.addOrReplaceChild("cube_r662", CubeListBuilder.create().texOffs(100, 106).addBox(0.1042F, 1.202F, -2.9583F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.015F))
				.texOffs(113, 25).addBox(0.1042F, 2.102F, -3.1583F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.0153F)), PartPose.offsetAndRotation(0.1027F, 0.3388F, -7.9377F, 0.1051F, 0.065F, -0.0435F));

		PartDefinition cube_r663 = jaw.addOrReplaceChild("cube_r663", CubeListBuilder.create().texOffs(11, 98).addBox(-0.5F, -0.9F, -3.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.0153F)), PartPose.offsetAndRotation(0.7102F, 3.6168F, -10.7598F, 0.044F, 0.065F, -0.0435F));

		PartDefinition cube_r664 = jaw.addOrReplaceChild("cube_r664", CubeListBuilder.create().texOffs(114, 52).addBox(-1.0083F, 0.9453F, -4.1118F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(2.4027F, 0.3388F, -3.9377F, -0.1833F, 0.2531F, 0.0F));

		PartDefinition cube_r665 = jaw.addOrReplaceChild("cube_r665", CubeListBuilder.create().texOffs(116, 75).addBox(-1.0541F, 0.4779F, -2.8673F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.0153F)), PartPose.offsetAndRotation(2.4027F, 0.3388F, -3.9377F, 0.0087F, 0.2443F, 0.0F));

		PartDefinition cube_r666 = jaw.addOrReplaceChild("cube_r666", CubeListBuilder.create().texOffs(144, 10).addBox(-0.3145F, 2.2876F, -1.0599F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0183F))
				.texOffs(48, 140).addBox(-0.3145F, 1.0876F, -1.0599F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.018F)), PartPose.offsetAndRotation(1.9648F, 1.4155F, -0.4567F, -1.3788F, 0.0873F, 0.0F));

		PartDefinition cube_r667 = jaw.addOrReplaceChild("cube_r667", CubeListBuilder.create().texOffs(17, 127).addBox(-1.0541F, -0.0155F, -1.8902F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.018F))
				.texOffs(127, 10).addBox(-1.0541F, 0.5845F, -1.8902F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.016F)), PartPose.offsetAndRotation(2.4027F, 0.3388F, -3.9377F, 0.0611F, 0.2443F, 0.0F));

		PartDefinition cube_r668 = jaw.addOrReplaceChild("cube_r668", CubeListBuilder.create().texOffs(104, 140).addBox(-1.0541F, -1.806F, -3.4022F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0157F)), PartPose.offsetAndRotation(2.4027F, 0.3388F, -3.9377F, 1.6232F, 0.2443F, 0.0F));

		PartDefinition cube_r669 = jaw.addOrReplaceChild("cube_r669", CubeListBuilder.create().texOffs(118, 109).addBox(-1.0541F, 1.2431F, -1.3399F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.0153F)), PartPose.offsetAndRotation(2.4027F, 0.3388F, -3.9377F, 0.1833F, 0.2443F, 0.0F));

		PartDefinition cube_r670 = jaw.addOrReplaceChild("cube_r670", CubeListBuilder.create().texOffs(124, 21).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.0153F)), PartPose.offsetAndRotation(1.9536F, 3.2876F, -2.7137F, -1.2566F, 0.0873F, 0.0F));

		PartDefinition cube_r671 = jaw.addOrReplaceChild("cube_r671", CubeListBuilder.create().texOffs(135, 129).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.015F)), PartPose.offsetAndRotation(2.0283F, 2.829F, -1.8597F, -2.6529F, 0.0873F, 0.0F));

		PartDefinition cube_r672 = jaw.addOrReplaceChild("cube_r672", CubeListBuilder.create().texOffs(125, 127).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.0153F)), PartPose.offsetAndRotation(2.0413F, 1.4405F, -1.7112F, 2.234F, 0.0873F, 0.0F));

		PartDefinition cube_r673 = jaw.addOrReplaceChild("cube_r673", CubeListBuilder.create().texOffs(135, 125).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.015F)), PartPose.offsetAndRotation(2.2361F, 1.3845F, 0.5157F, 2.0595F, 0.0873F, 0.0F));

		PartDefinition cube_r674 = jaw.addOrReplaceChild("cube_r674", CubeListBuilder.create().texOffs(141, 46).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0156F)), PartPose.offsetAndRotation(2.3043F, 0.762F, 1.2953F, 0.672F, 0.0873F, 0.0F));

		PartDefinition cube_r675 = jaw.addOrReplaceChild("cube_r675", CubeListBuilder.create().texOffs(0, 141).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.0153F)), PartPose.offsetAndRotation(2.2504F, 0.4191F, 0.6792F, 0.2793F, 0.0873F, 0.0F));

		PartDefinition cube_r676 = jaw.addOrReplaceChild("cube_r676", CubeListBuilder.create().texOffs(0, 126).addBox(-0.3145F, -1.4928F, -0.5611F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.0148F)), PartPose.offsetAndRotation(1.9648F, 1.4155F, -0.4567F, 0.0524F, 0.0873F, 0.0F));

		PartDefinition cube_r677 = jaw.addOrReplaceChild("cube_r677", CubeListBuilder.create().texOffs(97, 20).addBox(0.1042F, 1.5992F, -7.2067F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.1027F, 0.3388F, -7.9377F, 0.0309F, 0.065F, -0.0435F));

		PartDefinition cube_r678 = jaw.addOrReplaceChild("cube_r678", CubeListBuilder.create().texOffs(47, 144).addBox(0.1126F, -5.4163F, -4.9225F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.1027F, 0.3388F, -8.5377F, 1.1523F, 0.065F, -0.0435F));

		PartDefinition cube_r679 = jaw.addOrReplaceChild("cube_r679", CubeListBuilder.create().texOffs(8, 144).addBox(0.1126F, 1.5512F, -7.5051F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1027F, 0.3388F, -8.5377F, -0.0258F, 0.065F, -0.0435F));

		PartDefinition cube_r680 = jaw.addOrReplaceChild("cube_r680", CubeListBuilder.create().texOffs(136, 45).addBox(0.3169F, 1.1474F, -3.0681F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(136, 41).addBox(0.3169F, 0.8474F, -3.8681F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(136, 22).addBox(0.3169F, 0.8474F, -4.6681F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(21, 136).addBox(0.3169F, 1.0474F, -5.4681F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(16, 136).addBox(0.3169F, 1.0474F, -6.2681F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.1027F, 0.3388F, -8.5377F, -0.1355F, 0.065F, -0.0087F));

		PartDefinition cube_r681 = jaw.addOrReplaceChild("cube_r681", CubeListBuilder.create().texOffs(140, 57).addBox(0.3169F, 1.3855F, -6.8308F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(53, 140).addBox(0.3169F, 1.9161F, -7.6223F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.1027F, 0.3388F, -8.5377F, -0.2227F, 0.065F, -0.0087F));

		PartDefinition cube_r682 = jaw.addOrReplaceChild("cube_r682", CubeListBuilder.create().texOffs(127, 91).addBox(0.2169F, -1.4341F, 2.2234F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1027F, 0.3388F, -7.9377F, -2.7969F, 0.0785F, 0.0F));

		PartDefinition cube_r683 = jaw.addOrReplaceChild("cube_r683", CubeListBuilder.create().texOffs(24, 127).addBox(0.2169F, -1.1317F, 0.3916F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.1027F, 0.3388F, -7.9377F, -2.666F, 0.0785F, 0.0F));

		PartDefinition cube_r684 = jaw.addOrReplaceChild("cube_r684", CubeListBuilder.create().texOffs(141, 43).addBox(-1.0083F, 3.4401F, -1.6751F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4027F, 0.3388F, -3.9377F, -1.1476F, 0.2531F, 0.0F));

		PartDefinition cube_r685 = jaw.addOrReplaceChild("cube_r685", CubeListBuilder.create().texOffs(140, 132).addBox(-1.0083F, -0.3975F, -3.8055F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(2.4027F, 0.3388F, -3.9377F, 0.0742F, 0.2531F, 0.0F));

		PartDefinition cube_r686 = jaw.addOrReplaceChild("cube_r686", CubeListBuilder.create().texOffs(90, 141).addBox(-1.0291F, -3.1109F, -0.8593F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(2.4027F, 0.3388F, -3.9377F, 2.0769F, 0.2443F, 0.0F));

		PartDefinition cube_r687 = jaw.addOrReplaceChild("cube_r687", CubeListBuilder.create().texOffs(85, 141).addBox(-1.0291F, -1.6779F, 1.0041F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(2.4027F, 0.3388F, -3.9377F, -3.0281F, 0.2443F, 0.0F));

		PartDefinition cube_r688 = jaw.addOrReplaceChild("cube_r688", CubeListBuilder.create().texOffs(80, 141).addBox(-1.0291F, -0.1664F, 0.8792F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(2.4027F, 0.3388F, -3.9377F, -1.6755F, 0.2443F, 0.0F));

		PartDefinition cube_r689 = jaw.addOrReplaceChild("cube_r689", CubeListBuilder.create().texOffs(75, 141).addBox(-0.5F, -1.4F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(1.806F, 2.7135F, -4.6872F, -1.1519F, 0.0873F, 0.0F));

		PartDefinition cube_r690 = jaw.addOrReplaceChild("cube_r690", CubeListBuilder.create().texOffs(70, 141).addBox(-1.0291F, 0.6954F, 0.8446F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4027F, 0.3388F, -3.9377F, -1.1519F, 0.2443F, 0.0F));

		PartDefinition cube_r691 = jaw.addOrReplaceChild("cube_r691", CubeListBuilder.create().texOffs(140, 129).addBox(-1.0291F, 1.353F, -1.8605F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F))
				.texOffs(127, 140).addBox(-1.0291F, 1.353F, -2.8605F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.4027F, 0.3388F, -3.9377F, 0.0262F, 0.2443F, 0.0F));

		PartDefinition cube_r692 = jaw.addOrReplaceChild("cube_r692", CubeListBuilder.create().texOffs(125, 123).addBox(-1.0541F, -0.3954F, -2.8593F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(2.4027F, 0.3388F, -3.9377F, 0.0698F, 0.2443F, 0.0F));

		PartDefinition cube_r693 = jaw.addOrReplaceChild("cube_r693", CubeListBuilder.create().texOffs(38, 140).addBox(-1.0541F, -0.216F, -0.7332F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(2.4027F, 0.3388F, -3.9377F, -1.3265F, 0.2443F, 0.0F));

		PartDefinition cube_r694 = jaw.addOrReplaceChild("cube_r694", CubeListBuilder.create().texOffs(118, 34).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8544F, -0.4345F, -3.8473F, -0.1309F, 0.0873F, 0.0F));

		PartDefinition cube_r695 = jaw.addOrReplaceChild("cube_r695", CubeListBuilder.create().texOffs(140, 126).addBox(-0.3145F, -1.6743F, -2.1683F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(1.9648F, 1.4155F, -0.4567F, -0.0175F, 0.0873F, 0.0F));

		PartDefinition cube_r696 = jaw.addOrReplaceChild("cube_r696", CubeListBuilder.create().texOffs(125, 119).addBox(-0.3145F, -0.9205F, -2.1798F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(1.9648F, 1.4155F, -0.4567F, 0.0175F, 0.0873F, 0.0F));

		PartDefinition cube_r697 = jaw.addOrReplaceChild("cube_r697", CubeListBuilder.create().texOffs(140, 123).addBox(-0.3145F, -1.4423F, -1.4567F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(1.9648F, 1.4155F, -0.4567F, -0.192F, 0.0873F, 0.0F));

		return LayerDefinition.create(meshdefinition, 150, 150);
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