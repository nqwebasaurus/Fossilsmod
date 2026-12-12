package fossils.fossils.client.blockentity.model.zygomaturus;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class ZygomaturusFossilModel extends SkullModelBase {
	private final ModelPart fossil;
	private final ModelPart hips;
	private final ModelPart bone;
	private final ModelPart bone3;
	private final ModelPart leftLeg;
	private final ModelPart leftLeg2;
	private final ModelPart leftLeg3;
	private final ModelPart leftLeg4;
	private final ModelPart rightLeg;
	private final ModelPart rightLeg2;
	private final ModelPart rightLeg3;
	private final ModelPart rightLeg4;
	private final ModelPart body4;
	private final ModelPart body3;
	private final ModelPart body5;
	private final ModelPart body2;
	private final ModelPart body6;
	private final ModelPart chest;
	private final ModelPart chest2;
	private final ModelPart neck3;
	private final ModelPart neck2;
	private final ModelPart neck;
	private final ModelPart head;
	private final ModelPart leftSygomaticarch;
	private final ModelPart rightSygomaticarch;
	private final ModelPart jaw;
	private final ModelPart bone2;
	private final ModelPart bone4;
	private final ModelPart leftArm;
	private final ModelPart leftArm2;
	private final ModelPart leftArm3;
	private final ModelPart leftArm5;
	private final ModelPart leftArm4;
	private final ModelPart rightArm;
	private final ModelPart rightArm2;
	private final ModelPart rightArm3;
	private final ModelPart rightArm5;
	private final ModelPart rightArm4;
	private final ModelPart tail;
	private final ModelPart tail8;
	private final ModelPart tail2;
	private final ModelPart tail4;
	private final ModelPart tail9;
	private final ModelPart tail3;

	public ZygomaturusFossilModel(ModelPart root) {
		this.fossil = root.getChild("fossil");
		this.hips = this.fossil.getChild("hips");
		this.bone = this.hips.getChild("bone");
		this.bone3 = this.hips.getChild("bone3");
		this.leftLeg = this.hips.getChild("leftLeg");
		this.leftLeg2 = this.leftLeg.getChild("leftLeg2");
		this.leftLeg3 = this.leftLeg2.getChild("leftLeg3");
		this.leftLeg4 = this.leftLeg3.getChild("leftLeg4");
		this.rightLeg = this.hips.getChild("rightLeg");
		this.rightLeg2 = this.rightLeg.getChild("rightLeg2");
		this.rightLeg3 = this.rightLeg2.getChild("rightLeg3");
		this.rightLeg4 = this.rightLeg3.getChild("rightLeg4");
		this.body4 = this.hips.getChild("body4");
		this.body3 = this.body4.getChild("body3");
		this.body5 = this.body3.getChild("body5");
		this.body2 = this.body5.getChild("body2");
		this.body6 = this.body2.getChild("body6");
		this.chest = this.body6.getChild("chest");
		this.chest2 = this.chest.getChild("chest2");
		this.neck3 = this.chest2.getChild("neck3");
		this.neck2 = this.neck3.getChild("neck2");
		this.neck = this.neck2.getChild("neck");
		this.head = this.neck.getChild("head");
		this.leftSygomaticarch = this.head.getChild("leftSygomaticarch");
		this.rightSygomaticarch = this.head.getChild("rightSygomaticarch");
		this.jaw = this.head.getChild("jaw");
		this.bone2 = this.chest.getChild("bone2");
		this.bone4 = this.chest.getChild("bone4");
		this.leftArm = this.chest.getChild("leftArm");
		this.leftArm2 = this.leftArm.getChild("leftArm2");
		this.leftArm3 = this.leftArm2.getChild("leftArm3");
		this.leftArm5 = this.leftArm3.getChild("leftArm5");
		this.leftArm4 = this.leftArm3.getChild("leftArm4");
		this.rightArm = this.chest.getChild("rightArm");
		this.rightArm2 = this.rightArm.getChild("rightArm2");
		this.rightArm3 = this.rightArm2.getChild("rightArm3");
		this.rightArm5 = this.rightArm3.getChild("rightArm5");
		this.rightArm4 = this.rightArm3.getChild("rightArm4");
		this.tail = this.hips.getChild("tail");
		this.tail8 = this.tail.getChild("tail8");
		this.tail2 = this.tail8.getChild("tail2");
		this.tail4 = this.tail2.getChild("tail4");
		this.tail9 = this.tail4.getChild("tail9");
		this.tail3 = this.tail9.getChild("tail3");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition fossil = partdefinition.addOrReplaceChild("fossil", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition hips = fossil.addOrReplaceChild("hips", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -33.5233F, 19.8426F, 0.133F, 0.0F, 0.0F));

		PartDefinition cube_r1 = hips.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(87, 7).addBox(-0.1F, -1.0F, -0.6F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.6642F, 3.6052F, -0.9163F, 0.0F, 0.0F));

		PartDefinition cube_r2 = hips.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(80, 139).addBox(0.0F, -3.1903F, -0.042F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.903F, -2.8589F, -0.637F, 0.0F, 0.0F));

		PartDefinition cube_r3 = hips.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(36, 104).addBox(0.0F, -3.3903F, -0.042F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0214F, -4.517F, -0.5934F, 0.0F, 0.0F));

		PartDefinition cube_r4 = hips.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(7, 140).mirror().addBox(-0.5154F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.6364F, -3.6665F, -5.218F, 0.4082F, 0.4221F, 2.1713F));

		PartDefinition cube_r5 = hips.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(12, 140).mirror().addBox(-0.5154F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.6364F, -2.6665F, -3.418F, 0.4082F, 0.4221F, 2.1713F));

		PartDefinition cube_r6 = hips.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(142, 59).mirror().addBox(-0.5154F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.6364F, -1.6665F, -1.618F, 0.4357F, 0.458F, 2.183F));

		PartDefinition cube_r7 = hips.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(23, 134).mirror().addBox(-0.75F, -0.75F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6364F, -3.6665F, -5.218F, -0.0117F, 0.5784F, 1.3374F));

		PartDefinition cube_r8 = hips.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(46, 134).mirror().addBox(-0.75F, -0.75F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6364F, -2.6665F, -3.418F, -0.0117F, 0.5784F, 1.3374F));

		PartDefinition cube_r9 = hips.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(136, 0).mirror().addBox(-0.75F, -0.75F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6364F, -1.6665F, -1.618F, -0.0241F, 0.6208F, 1.3304F));

		PartDefinition cube_r10 = hips.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(142, 59).addBox(-0.4846F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.6364F, -1.6665F, -1.618F, 0.4357F, -0.458F, -2.183F));

		PartDefinition cube_r11 = hips.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(136, 0).addBox(-1.25F, -0.75F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6364F, -1.6665F, -1.618F, -0.0241F, -0.6208F, -1.3304F));

		PartDefinition cube_r12 = hips.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(12, 140).addBox(-0.4846F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.6364F, -2.6665F, -3.418F, 0.4082F, -0.4221F, -2.1713F));

		PartDefinition cube_r13 = hips.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(46, 134).addBox(-1.25F, -0.75F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6364F, -2.6665F, -3.418F, -0.0117F, -0.5784F, -1.3374F));

		PartDefinition cube_r14 = hips.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(7, 140).addBox(-0.4846F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.6364F, -3.6665F, -5.218F, 0.4082F, -0.4221F, -2.1713F));

		PartDefinition cube_r15 = hips.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(23, 134).addBox(-1.25F, -0.75F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6364F, -3.6665F, -5.218F, -0.0117F, -0.5784F, -1.3374F));

		PartDefinition cube_r16 = hips.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(117, 140).addBox(0.0F, -3.4903F, -0.242F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.8904F, -6.0965F, -0.5585F, 0.0F, 0.0F));

		PartDefinition cube_r17 = hips.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(61, 82).addBox(-0.1F, -1.4F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.7711F, 1.848F, -0.9163F, 0.0F, 0.0F));

		PartDefinition cube_r18 = hips.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(99, 145).addBox(-0.1F, -1.0F, 0.2F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(85, 145).addBox(-0.1F, -1.2F, -1.8F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.6086F, 0.9515F, -0.829F, 0.0F, 0.0F));

		PartDefinition cube_r19 = hips.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5627F, -1.9442F, -0.733F, 0.0F, 0.0F));

		PartDefinition cube_r20 = hips.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(61, 0).addBox(-1.0F, -0.2057F, 0.0747F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.0F, -6.4F, -0.5411F, 0.0F, 0.0F));

		PartDefinition bone = hips.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(2.977F, 6.1943F, -2.106F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r21 = bone.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(41, 69).addBox(0.0F, 0.0F, 0.0F, 1.0F, 3.0F, 5.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-1.5594F, -9.4438F, -0.6492F, -0.7586F, -1.2325F, -0.6606F));

		PartDefinition cube_r22 = bone.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(42, 95).addBox(0.0F, -2.6F, -2.7F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.44F, -7.7632F, -0.8165F, -0.1447F, -1.319F, -0.6201F));

		PartDefinition cube_r23 = bone.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(78, 16).addBox(-0.1083F, -2.7141F, -4.8559F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6391F, -6.362F, -1.0435F, -0.9014F, -1.3064F, -0.5515F));

		PartDefinition cube_r24 = bone.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(0, 78).addBox(-0.1F, -2.5F, -2.0F, 1.0F, 5.0F, 4.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.5331F, -5.8385F, -0.326F, -1.3853F, -1.2532F, -1.0068F));

		PartDefinition cube_r25 = bone.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(112, 43).addBox(0.2891F, -0.2945F, 0.4278F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8603F, -8.6951F, -1.6899F, -0.3266F, -1.3708F, -1.6403F));

		PartDefinition cube_r26 = bone.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(105, 99).addBox(0.125F, -2.0F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(1.1455F, -2.459F, 0.6528F, -0.3918F, -0.694F, -1.1834F));

		PartDefinition cube_r27 = bone.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(36, 110).addBox(0.175F, -1.0F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(1.1455F, -2.459F, 0.6528F, -0.5765F, -0.9821F, -1.4493F));

		PartDefinition cube_r28 = bone.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(69, 91).addBox(-0.5F, -0.9F, -1.9F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.5973F, -8.0885F, -0.971F, -0.8457F, -1.1858F, -0.9364F));

		PartDefinition cube_r29 = bone.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(90, 58).addBox(-0.5F, -1.5F, -1.5F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(5.5537F, -7.6071F, -1.2837F, -2.0238F, -1.1858F, -0.9364F));

		PartDefinition cube_r30 = bone.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(74, 32).addBox(-0.5F, -0.175F, -1.5F, 1.0F, 2.0F, 5.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(5.5537F, -7.6071F, -1.2837F, -1.5002F, -1.1858F, -0.9364F));

		PartDefinition cube_r31 = bone.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(11, 98).addBox(-0.1083F, -1.7387F, -4.6911F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(2.6391F, -6.362F, -1.0435F, -0.2905F, -1.3064F, -0.5515F));

		PartDefinition cube_r32 = bone.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(72, 140).addBox(-1.3758F, -0.2922F, -0.4154F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.5692F, 6.2638F, 3.2978F, -0.5059F, 0.184F, 0.5848F));

		PartDefinition cube_r33 = bone.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(7, 126).addBox(-0.3861F, 2.4625F, 2.79F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.4308F, 0.5638F, 2.9978F, -0.5431F, -0.0061F, 0.3119F));

		PartDefinition cube_r34 = bone.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(112, 125).addBox(-0.3861F, 1.7889F, 1.8278F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4308F, 0.5638F, 2.9978F, -0.2377F, -0.0061F, 0.3119F));

		PartDefinition cube_r35 = bone.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(123, 4).addBox(-0.3861F, 0.575F, 1.3498F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.4308F, 0.5638F, 2.9978F, -0.0195F, -0.0061F, 0.3119F));

		PartDefinition cube_r36 = bone.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(11, 105).addBox(-0.5942F, -4.3797F, 2.9135F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5308F, 2.9638F, 2.9978F, 1.1645F, -0.1223F, 0.0874F));

		PartDefinition cube_r37 = bone.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(59, 115).addBox(-0.5942F, -1.6427F, 2.6935F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.005F))
				.texOffs(52, 115).addBox(-0.5942F, -3.7427F, 1.6935F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.5308F, 2.9638F, 2.9978F, 0.7282F, -0.1223F, 0.0874F));

		PartDefinition cube_r38 = bone.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(130, 99).addBox(-2.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.4156F, 2.6605F, 7.4712F, 0.7432F, -0.7383F, 0.6397F));

		PartDefinition cube_r39 = bone.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(45, 115).addBox(-0.5942F, 0.1661F, 2.1898F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5308F, 2.9638F, 2.9978F, 0.99F, -0.1223F, 0.0874F));

		PartDefinition cube_r40 = bone.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(125, 109).addBox(-0.3861F, 3.4565F, -1.823F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.4308F, 0.5638F, 2.9978F, 1.0277F, -0.0061F, 0.3119F));

		PartDefinition cube_r41 = bone.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(114, 102).addBox(-0.3861F, 4.7217F, -3.5988F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.4308F, 0.5638F, 2.9978F, 0.8095F, -0.0061F, 0.3119F));

		PartDefinition cube_r42 = bone.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(144, 41).addBox(-1.3758F, 0.4634F, -0.4991F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.5692F, 6.2638F, 3.2978F, 0.6722F, 0.184F, 0.5848F));

		PartDefinition cube_r43 = bone.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(114, 97).addBox(-1.3758F, 0.498F, -3.051F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.5692F, 6.2638F, 3.2978F, 0.4977F, 0.184F, 0.5848F));

		PartDefinition cube_r44 = bone.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(41, 144).addBox(-1.3758F, -1.8136F, -3.3001F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.5692F, 6.2638F, 3.2978F, 1.1958F, 0.184F, 0.5848F));

		PartDefinition cube_r45 = bone.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(92, 46).addBox(-0.5551F, -0.8217F, -3.1915F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.766F, 4.2844F, -1.6567F, 0.0488F, -0.0354F, 0.3123F));

		PartDefinition cube_r46 = bone.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(130, 114).addBox(-0.5551F, -0.568F, -1.0247F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.766F, 4.2844F, -1.6567F, -0.1694F, -0.0354F, 0.3123F));

		PartDefinition cube_r47 = bone.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(53, 128).addBox(-0.5551F, -1.2331F, -1.1829F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.766F, 4.2844F, -1.6567F, 0.3542F, -0.0354F, 0.3123F));

		PartDefinition cube_r48 = bone.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(48, 128).addBox(-0.5551F, -1.3562F, 0.5905F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.766F, 4.2844F, -1.6567F, 0.1797F, -0.0354F, 0.3123F));

		PartDefinition cube_r49 = bone.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(25, 128).addBox(-1.3758F, -2.1863F, -2.6319F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.5692F, 6.2638F, 3.2978F, 0.0177F, 0.184F, 0.5848F));

		PartDefinition cube_r50 = bone.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(17, 140).addBox(-0.3861F, 1.2409F, -2.3181F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.4308F, 0.5638F, 2.9978F, 0.0678F, -0.0061F, 0.3119F));

		PartDefinition cube_r51 = bone.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(140, 55).addBox(-0.3861F, -1.4324F, -2.719F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.4308F, 0.5638F, 2.9978F, 0.5041F, -0.0061F, 0.3119F));

		PartDefinition cube_r52 = bone.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(89, 128).addBox(-0.3861F, 0.4947F, 1.786F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.4308F, 0.5638F, 2.9978F, -1.7387F, -0.0061F, 0.3119F));

		PartDefinition cube_r53 = bone.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(143, 38).addBox(-0.3861F, -1.3335F, 1.2869F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.4308F, 0.5638F, 2.9978F, -2.812F, -0.0061F, 0.3119F));

		PartDefinition cube_r54 = bone.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(143, 90).addBox(-0.3861F, -2.3294F, 0.0109F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.4308F, 0.5638F, 2.9978F, 2.1622F, -0.0061F, 0.3119F));

		PartDefinition cube_r55 = bone.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(58, 142).addBox(-0.3861F, -3.3639F, -1.9639F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.4308F, 0.5638F, 2.9978F, 0.8968F, -0.0061F, 0.3119F));

		PartDefinition cube_r56 = bone.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(128, 124).addBox(-0.3861F, -3.4464F, -1.8153F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.4308F, 0.5638F, 2.9978F, 0.9404F, -0.0061F, 0.3119F));

		PartDefinition bone3 = hips.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.977F, 6.1943F, -2.106F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r57 = bone3.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(41, 69).mirror().addBox(-1.0F, 0.0F, 0.0F, 1.0F, 3.0F, 5.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(1.5594F, -9.4438F, -0.6492F, -0.7586F, 1.2325F, 0.6606F));

		PartDefinition cube_r58 = bone3.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(42, 95).mirror().addBox(-1.0F, -2.6F, -2.7F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.44F, -7.7632F, -0.8165F, -0.1447F, 1.319F, 0.6201F));

		PartDefinition cube_r59 = bone3.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(78, 16).mirror().addBox(-0.8917F, -2.7141F, -4.8559F, 1.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.6391F, -6.362F, -1.0435F, -0.9014F, 1.3064F, 0.5515F));

		PartDefinition cube_r60 = bone3.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(0, 78).mirror().addBox(-0.9F, -2.5F, -2.0F, 1.0F, 5.0F, 4.0F, new CubeDeformation(0.008F)).mirror(false), PartPose.offsetAndRotation(-0.5331F, -5.8385F, -0.326F, -1.3853F, 1.2532F, 1.0068F));

		PartDefinition cube_r61 = bone3.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(112, 43).mirror().addBox(-1.2891F, -0.2945F, 0.4278F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.8603F, -8.6951F, -1.6899F, -0.3266F, 1.3708F, 1.6403F));

		PartDefinition cube_r62 = bone3.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(105, 99).mirror().addBox(-1.125F, -2.0F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-1.1455F, -2.459F, 0.6528F, -0.3918F, 0.694F, 1.1834F));

		PartDefinition cube_r63 = bone3.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(36, 110).mirror().addBox(-1.175F, -1.0F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-1.1455F, -2.459F, 0.6528F, -0.5765F, 0.9821F, 1.4493F));

		PartDefinition cube_r64 = bone3.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(69, 91).mirror().addBox(-0.5F, -0.9F, -1.9F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-3.5973F, -8.0885F, -0.971F, -0.8457F, 1.1858F, 0.9364F));

		PartDefinition cube_r65 = bone3.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(90, 58).mirror().addBox(-0.5F, -1.5F, -1.5F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-5.5537F, -7.6071F, -1.2837F, -2.0238F, 1.1858F, 0.9364F));

		PartDefinition cube_r66 = bone3.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(74, 32).mirror().addBox(-0.5F, -0.175F, -1.5F, 1.0F, 2.0F, 5.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-5.5537F, -7.6071F, -1.2837F, -1.5002F, 1.1858F, 0.9364F));

		PartDefinition cube_r67 = bone3.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(11, 98).mirror().addBox(-0.8917F, -1.7387F, -4.6911F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-2.6391F, -6.362F, -1.0435F, -0.2905F, 1.3064F, 0.5515F));

		PartDefinition cube_r68 = bone3.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(72, 140).mirror().addBox(0.3758F, -0.2922F, -0.4154F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(0.5692F, 6.2638F, 3.2978F, -0.5059F, -0.184F, -0.5848F));

		PartDefinition cube_r69 = bone3.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(7, 126).mirror().addBox(-0.6139F, 2.4625F, 2.79F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4308F, 0.5638F, 2.9978F, -0.5431F, 0.0061F, -0.3119F));

		PartDefinition cube_r70 = bone3.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(112, 125).mirror().addBox(-0.6139F, 1.7889F, 1.8278F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4308F, 0.5638F, 2.9978F, -0.2377F, 0.0061F, -0.3119F));

		PartDefinition cube_r71 = bone3.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(123, 4).mirror().addBox(-0.6139F, 0.575F, 1.3498F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4308F, 0.5638F, 2.9978F, -0.0195F, 0.0061F, -0.3119F));

		PartDefinition cube_r72 = bone3.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(11, 105).mirror().addBox(-0.4058F, -4.3797F, 2.9135F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5308F, 2.9638F, 2.9978F, 1.1645F, 0.1223F, -0.0874F));

		PartDefinition cube_r73 = bone3.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(59, 115).mirror().addBox(-0.4058F, -1.6427F, 2.6935F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.005F)).mirror(false)
				.texOffs(52, 115).mirror().addBox(-0.4058F, -3.7427F, 1.6935F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.5308F, 2.9638F, 2.9978F, 0.7282F, 0.1223F, -0.0874F));

		PartDefinition cube_r74 = bone3.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(130, 99).mirror().addBox(0.0F, -2.0F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4156F, 2.6605F, 7.4712F, 0.7432F, 0.7383F, -0.6397F));

		PartDefinition cube_r75 = bone3.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(45, 115).mirror().addBox(-0.4058F, 0.1661F, 2.1898F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5308F, 2.9638F, 2.9978F, 0.99F, 0.1223F, -0.0874F));

		PartDefinition cube_r76 = bone3.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(125, 109).mirror().addBox(-0.6139F, 3.4565F, -1.823F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4308F, 0.5638F, 2.9978F, 1.0277F, 0.0061F, -0.3119F));

		PartDefinition cube_r77 = bone3.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(114, 102).mirror().addBox(-0.6139F, 4.7217F, -3.5988F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.4308F, 0.5638F, 2.9978F, 0.8095F, 0.0061F, -0.3119F));

		PartDefinition cube_r78 = bone3.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(144, 41).mirror().addBox(0.3758F, 0.4634F, -0.4991F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.5692F, 6.2638F, 3.2978F, 0.6722F, -0.184F, -0.5848F));

		PartDefinition cube_r79 = bone3.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(114, 97).mirror().addBox(0.3758F, 0.498F, -3.051F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(0.5692F, 6.2638F, 3.2978F, 0.4977F, -0.184F, -0.5848F));

		PartDefinition cube_r80 = bone3.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(41, 144).mirror().addBox(0.3758F, -1.8136F, -3.3001F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(0.5692F, 6.2638F, 3.2978F, 1.1958F, -0.184F, -0.5848F));

		PartDefinition cube_r81 = bone3.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(92, 46).mirror().addBox(-0.4449F, -0.8217F, -3.1915F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.766F, 4.2844F, -1.6567F, 0.0488F, 0.0354F, -0.3123F));

		PartDefinition cube_r82 = bone3.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(130, 114).mirror().addBox(-0.4449F, -0.568F, -1.0247F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.766F, 4.2844F, -1.6567F, -0.1694F, 0.0354F, -0.3123F));

		PartDefinition cube_r83 = bone3.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(53, 128).mirror().addBox(-0.4449F, -1.2331F, -1.1829F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(0.766F, 4.2844F, -1.6567F, 0.3542F, 0.0354F, -0.3123F));

		PartDefinition cube_r84 = bone3.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(48, 128).mirror().addBox(-0.4449F, -1.3562F, 0.5905F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(0.766F, 4.2844F, -1.6567F, 0.1797F, 0.0354F, -0.3123F));

		PartDefinition cube_r85 = bone3.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(25, 128).mirror().addBox(0.3758F, -2.1863F, -2.6319F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(0.5692F, 6.2638F, 3.2978F, 0.0177F, -0.184F, -0.5848F));

		PartDefinition cube_r86 = bone3.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(17, 140).mirror().addBox(-0.6139F, 1.2409F, -2.3181F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4308F, 0.5638F, 2.9978F, 0.0678F, 0.0061F, -0.3119F));

		PartDefinition cube_r87 = bone3.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(140, 55).mirror().addBox(-0.6139F, -1.4324F, -2.719F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4308F, 0.5638F, 2.9978F, 0.5041F, 0.0061F, -0.3119F));

		PartDefinition cube_r88 = bone3.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(89, 128).mirror().addBox(-0.6139F, 0.4947F, 1.786F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4308F, 0.5638F, 2.9978F, -1.7387F, 0.0061F, -0.3119F));

		PartDefinition cube_r89 = bone3.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(143, 38).mirror().addBox(-0.6139F, -1.3335F, 1.2869F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.4308F, 0.5638F, 2.9978F, -2.812F, 0.0061F, -0.3119F));

		PartDefinition cube_r90 = bone3.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(143, 90).mirror().addBox(-0.6139F, -2.3294F, 0.0109F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4308F, 0.5638F, 2.9978F, 2.1622F, 0.0061F, -0.3119F));

		PartDefinition cube_r91 = bone3.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(58, 142).mirror().addBox(-0.6139F, -3.3639F, -1.9639F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.4308F, 0.5638F, 2.9978F, 0.8968F, 0.0061F, -0.3119F));

		PartDefinition cube_r92 = bone3.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(128, 124).mirror().addBox(-0.6139F, -3.4464F, -1.8153F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4308F, 0.5638F, 2.9978F, 0.9404F, 0.0061F, -0.3119F));

		PartDefinition leftLeg = hips.addOrReplaceChild("leftLeg", CubeListBuilder.create(), PartPose.offsetAndRotation(4.6735F, 6.0117F, 0.0379F, -0.0475F, -0.2063F, -0.0522F));

		PartDefinition cube_r93 = leftLeg.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(122, 26).addBox(-1.0F, -1.1F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(2.6F, 18.4232F, -1.0911F, -0.5323F, 0.0F, 0.0F));

		PartDefinition cube_r94 = leftLeg.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(75, 58).addBox(-2.0F, -0.65F, -1.3F, 4.0F, 2.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(2.4F, 15.5937F, 0.4436F, -0.6196F, 0.0F, 0.0F));

		PartDefinition cube_r95 = leftLeg.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(79, 46).addBox(-3.0F, 0.7F, 0.1F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.4F, 14.4929F, -0.3553F, 0.384F, 0.0F, 0.0F));

		PartDefinition cube_r96 = leftLeg.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(0, 132).addBox(-1.8441F, -3.8529F, -0.514F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(3.7973F, 2.8468F, 0.5482F, 0.1775F, 0.3026F, 0.4633F));

		PartDefinition cube_r97 = leftLeg.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(24, 137).addBox(-3.0F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(4.5525F, 4.3632F, 2.4736F, 0.0985F, -0.5472F, -0.0047F));

		PartDefinition cube_r98 = leftLeg.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(91, 122).addBox(-0.1355F, 0.8472F, -0.4481F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(3.7973F, 2.8468F, 0.5482F, 0.1667F, 0.3322F, 0.4675F));

		PartDefinition cube_r99 = leftLeg.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(40, 103).addBox(-1.5357F, -3.5673F, -0.514F, 3.0F, 5.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(3.7973F, 2.8468F, 0.5482F, 0.06F, 0.3445F, 0.0975F));

		PartDefinition cube_r100 = leftLeg.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(98, 0).addBox(-1.5F, -1.0F, -0.3F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2F, 0.7133F, -0.5557F, 0.6545F, 0.0F, 0.0F));

		PartDefinition cube_r101 = leftLeg.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(87, 32).addBox(-1.5F, -4.0F, -2.0F, 3.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2F, 2.5F, 2.0F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r102 = leftLeg.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(24, 85).addBox(-1.5F, -4.7526F, -0.86F, 3.0F, 8.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(2.2F, 12.1247F, 0.688F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r103 = leftLeg.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(105, 105).addBox(-1.5F, 0.0676F, -0.4731F, 3.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(87, 86).addBox(-1.5F, -2.9324F, 0.1269F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(2.2F, 12.1247F, 0.688F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r104 = leftLeg.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(89, 16).addBox(-1.0F, -2.5F, -0.6F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(1.7F, 4.9008F, 1.541F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r105 = leftLeg.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(103, 84).addBox(-3.0F, 1.0F, 0.0F, 3.0F, 5.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(3.7F, 1.5F, 0.0F, 0.0698F, 0.0F, 0.0F));

		PartDefinition leftLeg2 = leftLeg.addOrReplaceChild("leftLeg2", CubeListBuilder.create(), PartPose.offsetAndRotation(2.6326F, 17.9788F, 4.1797F, -0.6631F, -0.1681F, 0.0684F));

		PartDefinition cube_r106 = leftLeg2.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(89, 70).addBox(-1.5F, 0.0F, -1.3F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -0.5839F, -1.1433F, 1.4399F, 0.0F, 0.0F));

		PartDefinition cube_r107 = leftLeg2.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(67, 112).addBox(-1.5F, -1.1F, 0.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.5F, 1.591F, -0.6237F, 0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r108 = leftLeg2.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(111, 37).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-1.0F, 1.1716F, 9.1235F, -1.4835F, 0.0F, 0.0F));

		PartDefinition cube_r109 = leftLeg2.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(94, 117).addBox(-1.5F, -1.1F, 0.575F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.0628F, 6.5093F, -0.829F, 0.0F, 0.0F));

		PartDefinition cube_r110 = leftLeg2.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(144, 93).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(1.5F, 0.3374F, 1.6075F, 0.384F, 0.0F, 0.0F));

		PartDefinition cube_r111 = leftLeg2.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(144, 109).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(1.5F, -1.6607F, 1.6947F, 0.9163F, 0.0F, 0.0F));

		PartDefinition cube_r112 = leftLeg2.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(62, 126).addBox(-0.5F, -1.3F, -1.3F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5F, -0.3925F, 0.9387F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r113 = leftLeg2.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(38, 42).addBox(2.0F, -0.4F, -3.5F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.003F))
				.texOffs(21, 22).addBox(-1.0F, -0.7F, -3.5F, 2.0F, 2.0F, 7.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-1.0F, -0.4372F, 3.5093F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r114 = leftLeg2.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(128, 128).addBox(-1.5F, -0.9F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.687F, 2.1046F, -1.4835F, 0.0F, 0.0F));

		PartDefinition cube_r115 = leftLeg2.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(98, 32).addBox(-1.5F, 0.4F, -1.9F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.5F, -0.1514F, 2.0152F, 0.2618F, 0.0F, 0.0F));

		PartDefinition leftLeg3 = leftLeg2.addOrReplaceChild("leftLeg3", CubeListBuilder.create().texOffs(28, 63).addBox(-2.0F, -0.525F, 0.1F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2668F, 2.2248F, 8.3087F, -1.6079F, 0.329F, 0.2914F));

		PartDefinition cube_r116 = leftLeg3.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(61, 86).addBox(-2.0F, -0.3F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.4F, -0.5532F, -1.0204F, -0.2182F, 0.0F, 0.0F));

		PartDefinition leftLeg4 = leftLeg3.addOrReplaceChild("leftLeg4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.9598F, -0.3635F, 3.7964F, -1.2291F, -0.2542F, 0.2907F));

		PartDefinition cube_r117 = leftLeg4.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(0, 53).addBox(-0.6F, -0.275F, 0.1F, 4.0F, 1.0F, 5.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-2.2F, 0.2F, 0.2F, 0.3568F, 0.2048F, 0.0757F));

		PartDefinition rightLeg = hips.addOrReplaceChild("rightLeg", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.6735F, 6.0117F, 0.0379F, -0.8329F, 0.2063F, 0.0522F));

		PartDefinition cube_r118 = rightLeg.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(62, 122).addBox(-1.0F, -1.1F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-2.6F, 18.4232F, -1.0911F, -0.5323F, 0.0F, 0.0F));

		PartDefinition cube_r119 = rightLeg.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(76, 10).addBox(-2.0F, -0.65F, -1.3F, 4.0F, 2.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-2.4F, 15.5937F, 0.4436F, -0.6196F, 0.0F, 0.0F));

		PartDefinition cube_r120 = rightLeg.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(11, 81).addBox(-1.0F, 0.7F, 0.1F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.4F, 14.4929F, -0.3553F, 0.384F, 0.0F, 0.0F));

		PartDefinition cube_r121 = rightLeg.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(53, 132).addBox(-0.1559F, -3.8529F, -0.514F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-3.7973F, 2.8468F, 0.5482F, 0.1775F, -0.3026F, -0.4633F));

		PartDefinition cube_r122 = rightLeg.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(89, 139).addBox(2.0F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-4.5525F, 4.3632F, 2.4736F, 0.0985F, 0.5472F, 0.0047F));

		PartDefinition cube_r123 = rightLeg.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(98, 122).addBox(-1.8645F, 0.8472F, -0.4481F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-3.7973F, 2.8468F, 0.5482F, 0.1667F, -0.3322F, -0.4675F));

		PartDefinition cube_r124 = rightLeg.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(103, 44).addBox(-1.4643F, -3.5673F, -0.514F, 3.0F, 5.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-3.7973F, 2.8468F, 0.5482F, 0.06F, -0.3445F, -0.0975F));

		PartDefinition cube_r125 = rightLeg.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(98, 16).addBox(-1.5F, -1.0F, -0.3F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2F, 0.7133F, -0.5557F, 0.6545F, 0.0F, 0.0F));

		PartDefinition cube_r126 = rightLeg.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(91, 25).addBox(-1.5F, -4.0F, -2.0F, 3.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2F, 2.5F, 2.0F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r127 = rightLeg.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(33, 85).addBox(-1.5F, -4.7526F, -0.86F, 3.0F, 8.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-2.2F, 12.1247F, 0.688F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r128 = rightLeg.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(91, 106).addBox(-1.5F, 0.0676F, -0.4731F, 3.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(0, 88).addBox(-1.5F, -2.9324F, 0.1269F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-2.2F, 12.1247F, 0.688F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r129 = rightLeg.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(91, 7).addBox(-2.0F, -2.5F, -0.6F, 3.0F, 7.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-1.7F, 4.9008F, 1.541F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r130 = rightLeg.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(27, 104).addBox(0.0F, 1.0F, 0.0F, 3.0F, 5.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-3.7F, 1.5F, 0.0F, 0.0698F, 0.0F, 0.0F));

		PartDefinition rightLeg2 = rightLeg.addOrReplaceChild("rightLeg2", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.6326F, 17.9788F, 4.1797F, -0.3726F, -0.0425F, -0.1238F));

		PartDefinition cube_r131 = rightLeg2.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(91, 39).addBox(-0.5F, 0.0F, -1.3F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.5839F, -1.1433F, 1.4399F, 0.0F, 0.0F));

		PartDefinition cube_r132 = rightLeg2.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(25, 117).addBox(-0.5F, -1.1F, 0.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5F, 1.591F, -0.6237F, 0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r133 = rightLeg2.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(109, 111).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(1.0F, 1.1716F, 9.1235F, -1.4835F, 0.0F, 0.0F));

		PartDefinition cube_r134 = rightLeg2.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(103, 117).addBox(-0.5F, -1.1F, 0.575F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0628F, 6.5093F, -0.829F, 0.0F, 0.0F));

		PartDefinition cube_r135 = rightLeg2.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(145, 72).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-1.5F, 0.3374F, 1.6075F, 0.384F, 0.0F, 0.0F));

		PartDefinition cube_r136 = rightLeg2.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(145, 54).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-1.5F, -1.6607F, 1.6947F, 0.9163F, 0.0F, 0.0F));

		PartDefinition cube_r137 = rightLeg2.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(127, 69).addBox(-0.5F, -1.3F, -1.3F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5F, -0.3925F, 0.9387F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r138 = rightLeg2.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(0, 43).addBox(-3.0F, -0.4F, -3.5F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.003F))
				.texOffs(21, 32).addBox(-1.0F, -0.7F, -3.5F, 2.0F, 2.0F, 7.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(1.0F, -0.4372F, 3.5093F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r139 = rightLeg2.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(131, 74).addBox(-0.5F, -0.9F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.687F, 2.1046F, -1.4835F, 0.0F, 0.0F));

		PartDefinition cube_r140 = rightLeg2.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(0, 103).addBox(-0.5F, 0.4F, -1.9F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.5F, -0.1514F, 2.0152F, 0.2618F, 0.0F, 0.0F));

		PartDefinition rightLeg3 = rightLeg2.addOrReplaceChild("rightLeg3", CubeListBuilder.create().texOffs(45, 63).addBox(-2.0F, -0.525F, 0.1F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2668F, 2.2248F, 8.3087F, -1.4405F, 0.0602F, -0.2388F));

		PartDefinition cube_r141 = rightLeg3.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(74, 86).addBox(-1.0F, -0.3F, -1.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.4F, -0.5532F, -1.0204F, -0.2182F, 0.0F, 0.0F));

		PartDefinition rightLeg4 = rightLeg3.addOrReplaceChild("rightLeg4", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.9598F, -0.3635F, 3.7964F, -0.9784F, 0.2686F, -0.3334F));

		PartDefinition cube_r142 = rightLeg4.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(57, 42).addBox(-3.4F, -0.275F, 0.1F, 4.0F, 1.0F, 5.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(2.2F, 0.2F, 0.2F, 0.3568F, -0.2048F, -0.0757F));

		PartDefinition body4 = hips.addOrReplaceChild("body4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -1.4323F, -6.9906F, -0.1752F, 0.0859F, -0.0152F));

		PartDefinition cube_r143 = body4.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(140, 131).addBox(-0.5F, -3.97F, -0.227F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -1.9966F, -1.3034F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r144 = body4.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(48, 140).mirror().addBox(-0.5154F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4364F, -3.9593F, -4.4774F, 0.2678F, 0.2171F, 2.1269F));

		PartDefinition cube_r145 = body4.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(131, 139).mirror().addBox(-0.5154F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4364F, -3.3343F, -2.5274F, 0.3158F, 0.291F, 2.139F));

		PartDefinition cube_r146 = body4.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(136, 139).mirror().addBox(-0.5154F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4364F, -2.7343F, -0.6274F, 0.3158F, 0.291F, 2.139F));

		PartDefinition cube_r147 = body4.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(134, 64).mirror().addBox(-0.75F, -0.75F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4364F, -3.9593F, -4.4774F, 0.0477F, 0.3399F, 1.3639F));

		PartDefinition cube_r148 = body4.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(132, 8).mirror().addBox(-0.75F, -0.75F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4364F, -3.3343F, -2.5274F, 0.0281F, 0.4252F, 1.3566F));

		PartDefinition cube_r149 = body4.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(132, 111).mirror().addBox(-0.75F, -0.75F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4364F, -2.7343F, -0.6274F, 0.0281F, 0.4252F, 1.3566F));

		PartDefinition cube_r150 = body4.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(132, 111).addBox(-1.25F, -0.75F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4364F, -2.7343F, -0.6274F, 0.0281F, -0.4252F, -1.3566F));

		PartDefinition cube_r151 = body4.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(136, 139).addBox(-0.4846F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.4364F, -2.7343F, -0.6274F, 0.3158F, -0.291F, -2.139F));

		PartDefinition cube_r152 = body4.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(131, 139).addBox(-0.4846F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.4364F, -3.3343F, -2.5274F, 0.3158F, -0.291F, -2.139F));

		PartDefinition cube_r153 = body4.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(132, 8).addBox(-1.25F, -0.75F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4364F, -3.3343F, -2.5274F, 0.0281F, -0.4252F, -1.3566F));

		PartDefinition cube_r154 = body4.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(48, 140).addBox(-0.4846F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.4364F, -3.9593F, -4.4774F, 0.2678F, -0.2171F, -2.1269F));

		PartDefinition cube_r155 = body4.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(134, 64).addBox(-1.25F, -0.75F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4364F, -3.9593F, -4.4774F, 0.0477F, -0.3399F, -1.3639F));

		PartDefinition cube_r156 = body4.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(123, 140).addBox(-0.5F, -3.27F, 0.073F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -3.612F, -5.2997F, -0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r157 = body4.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(120, 140).addBox(-0.5F, -3.77F, 0.0731F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -2.8952F, -3.4325F, -0.4102F, 0.0F, 0.0F));

		PartDefinition cube_r158 = body4.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(19, 52).addBox(-1.0F, -0.07F, 0.073F, 2.0F, 2.0F, 6.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, -3.612F, -5.2997F, -0.3142F, 0.0F, 0.0F));

		PartDefinition body3 = body4.addOrReplaceChild("body3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.9233F, -3.3176F, -5.237F, 0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r159 = body3.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(69, 135).addBox(-0.5F, -3.5406F, -0.2547F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4233F, -0.4413F, -3.7432F, -0.3142F, 0.0F, 0.0F));

		PartDefinition cube_r160 = body3.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(49, 144).addBox(-0.5F, -3.6061F, -0.2558F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4233F, -0.163F, -1.7627F, -0.3142F, 0.0F, 0.0F));

		PartDefinition cube_r161 = body3.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(94, 143).mirror().addBox(-0.5154F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-1.3597F, -1.8416F, -4.9655F, 0.3158F, 0.291F, 2.139F));

		PartDefinition cube_r162 = body3.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(43, 140).mirror().addBox(-0.5154F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-1.3597F, -1.3416F, -3.1155F, 0.2678F, 0.2171F, 2.1269F));

		PartDefinition cube_r163 = body3.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(126, 139).mirror().addBox(-0.5154F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-1.3597F, -1.0416F, -1.1405F, 0.2678F, 0.2171F, 2.1269F));

		PartDefinition cube_r164 = body3.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(141, 137).mirror().addBox(-0.0068F, -0.6813F, -0.3635F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.2467F, -2.0124F, -4.7868F, 0.7402F, -0.0105F, 1.5014F));

		PartDefinition cube_r165 = body3.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(25, 147).mirror().addBox(0.0F, 0.0F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-4.9376F, -1.853F, -2.8173F, 0.8101F, 0.2662F, 1.2117F));

		PartDefinition cube_r166 = body3.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(91, 144).mirror().addBox(0.0F, 0.0F, 0.0F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-6.0807F, -0.9864F, -1.4311F, 0.7967F, 0.4028F, 1.0186F));

		PartDefinition cube_r167 = body3.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(99, 139).mirror().addBox(-1.2228F, 2.7614F, -1.0499F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.1467F, -1.7124F, -3.0868F, 0.9399F, 0.2813F, 1.2232F));

		PartDefinition cube_r168 = body3.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(68, 142).mirror().addBox(-0.0064F, 0.1603F, -0.4856F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.1467F, -1.7124F, -3.0868F, 0.7837F, -0.0074F, 1.5011F));

		PartDefinition cube_r169 = body3.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(50, 78).mirror().addBox(-0.9998F, 2.94F, -0.9964F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.1467F, -1.3124F, -1.1868F, 1.0184F, 0.3646F, 1.4197F));

		PartDefinition cube_r170 = body3.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(144, 99).mirror().addBox(-0.006F, 0.2345F, -0.4174F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.1467F, -1.3124F, -1.1868F, 0.8788F, 0.1293F, 1.6321F));

		PartDefinition cube_r171 = body3.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(19, 33).mirror().addBox(-2.9734F, 4.2794F, 0.5642F, 0.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.0692F, -2.0609F, -4.7247F, 0.61F, 0.4892F, 0.9096F));

		PartDefinition cube_r172 = body3.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(28, 61).mirror().addBox(-1.7384F, 0.0752F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-7.2804F, 3.4566F, 1.3708F, 0.7114F, -0.0271F, 1.8227F));

		PartDefinition cube_r173 = body3.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(125, 114).mirror().addBox(0.2269F, 0.1504F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-7.2804F, 3.4566F, 1.3708F, 0.6945F, 0.1713F, 1.5895F));

		PartDefinition cube_r174 = body3.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(0, 136).mirror().addBox(-0.75F, -0.75F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.3597F, -1.8416F, -4.9655F, 0.0281F, 0.4252F, 1.3566F));

		PartDefinition cube_r175 = body3.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(134, 52).mirror().addBox(-0.75F, -0.75F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.3597F, -1.3416F, -3.1155F, 0.0477F, 0.3399F, 1.3639F));

		PartDefinition cube_r176 = body3.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(54, 69).mirror().addBox(-0.75F, -0.75F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.3597F, -1.0416F, -1.1405F, 0.0477F, 0.3399F, 1.3639F));

		PartDefinition cube_r177 = body3.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(54, 69).addBox(-1.25F, -0.75F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.487F, -1.0416F, -1.1405F, 0.0477F, -0.3399F, -1.3639F));

		PartDefinition cube_r178 = body3.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(126, 139).addBox(-0.4846F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.487F, -1.0416F, -1.1405F, 0.2678F, -0.2171F, -2.1269F));

		PartDefinition cube_r179 = body3.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(43, 140).addBox(-0.4846F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.487F, -1.3416F, -3.1155F, 0.2678F, -0.2171F, -2.1269F));

		PartDefinition cube_r180 = body3.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(134, 52).addBox(-1.25F, -0.75F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.487F, -1.3416F, -3.1155F, 0.0477F, -0.3399F, -1.3639F));

		PartDefinition cube_r181 = body3.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(144, 99).addBox(0.006F, 0.2345F, -0.4174F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3F, -1.3124F, -1.1868F, 0.8788F, -0.1293F, -1.6321F));

		PartDefinition cube_r182 = body3.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(50, 78).addBox(0.9998F, 2.94F, -0.9964F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3F, -1.3124F, -1.1868F, 1.0184F, -0.3646F, -1.4197F));

		PartDefinition cube_r183 = body3.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(68, 142).addBox(0.0064F, 0.1603F, -0.4856F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3F, -1.7124F, -3.0868F, 0.7837F, 0.0074F, -1.5011F));

		PartDefinition cube_r184 = body3.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(99, 139).addBox(1.2228F, 2.7614F, -1.0499F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3F, -1.7124F, -3.0868F, 0.9399F, -0.2813F, -1.2232F));

		PartDefinition cube_r185 = body3.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(141, 137).addBox(0.0068F, -0.6813F, -0.3635F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4F, -2.0124F, -4.7868F, 0.7402F, 0.0105F, -1.5014F));

		PartDefinition cube_r186 = body3.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(25, 147).addBox(0.0F, 0.0F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0909F, -1.853F, -2.8173F, 0.8101F, -0.2662F, -1.2117F));

		PartDefinition cube_r187 = body3.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(19, 33).addBox(2.9734F, 4.2794F, 0.5642F, 0.0F, 4.0F, 0.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2225F, -2.0609F, -4.7247F, 0.61F, -0.4892F, -0.9096F));

		PartDefinition cube_r188 = body3.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(28, 61).addBox(-0.2616F, 0.0752F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.4337F, 3.4566F, 1.3708F, 0.7114F, 0.0271F, -1.8227F));

		PartDefinition cube_r189 = body3.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(125, 114).addBox(-1.2269F, 0.1504F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.4337F, 3.4566F, 1.3708F, 0.6945F, -0.1713F, -1.5895F));

		PartDefinition cube_r190 = body3.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(91, 144).addBox(0.0F, 0.0F, 0.0F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.234F, -0.9864F, -1.4311F, 0.7967F, -0.4028F, -1.0186F));

		PartDefinition cube_r191 = body3.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(94, 143).addBox(-0.4846F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.487F, -1.8416F, -4.9655F, 0.3158F, -0.291F, -2.139F));

		PartDefinition cube_r192 = body3.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(0, 136).addBox(-1.25F, -0.75F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.487F, -1.8416F, -4.9655F, 0.0281F, -0.4252F, -1.3566F));

		PartDefinition cube_r193 = body3.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(66, 135).addBox(-0.5F, -4.0061F, -0.0558F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4233F, -1.0943F, -5.8627F, -0.4014F, 0.0F, 0.0F));

		PartDefinition cube_r194 = body3.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(42, 10).addBox(-1.0F, 0.0939F, -0.0558F, 2.0F, 2.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9233F, -1.2943F, -6.8627F, -0.1222F, 0.0F, 0.0F));

		PartDefinition body5 = body3.addOrReplaceChild("body5", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.9233F, -0.2411F, -6.9487F, -0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r195 = body5.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(24, 78).addBox(-1.0F, -1.0F, -3.9F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r196 = body5.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(51, 95).addBox(-0.5F, -4.8014F, 0.0678F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.8407F, -2.9843F, -0.4014F, 0.0F, 0.0F));

		PartDefinition cube_r197 = body5.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(24, 71).addBox(-0.5F, -4.5014F, -0.0322F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.8896F, -0.8308F, -0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r198 = body5.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(141, 20).mirror().addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.7284F, -1.9761F, 0.2278F, 0.2678F, 0.2171F, 2.1269F));

		PartDefinition cube_r199 = body5.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(36, 141).mirror().addBox(-0.5154F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4364F, -1.7006F, -1.9668F, 0.2916F, 0.2541F, 2.1324F));

		PartDefinition cube_r200 = body5.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(108, 141).mirror().addBox(-0.0068F, -0.6813F, -0.3635F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.4233F, -1.7713F, -1.7382F, 0.6168F, -0.1481F, 1.5256F));

		PartDefinition cube_r201 = body5.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(144, 78).mirror().addBox(-1.916F, 2.699F, -0.4358F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.4233F, -1.7713F, -1.7382F, 0.616F, 0.2273F, 1.0334F));

		PartDefinition cube_r202 = body5.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(30, 136).mirror().addBox(-4.1829F, 4.319F, -0.4358F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.4233F, -1.7713F, -1.7382F, 0.4771F, 0.462F, 0.63F));

		PartDefinition cube_r203 = body5.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(111, 141).mirror().addBox(-4.1829F, 4.319F, -0.4358F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.3233F, -1.7713F, 0.2618F, 0.5367F, 0.5318F, 0.6585F));

		PartDefinition cube_r204 = body5.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(88, 144).mirror().addBox(-1.916F, 2.699F, -0.4358F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.3233F, -1.7713F, 0.2618F, 0.6937F, 0.2713F, 1.0526F));

		PartDefinition cube_r205 = body5.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(114, 141).mirror().addBox(-0.0068F, -0.6813F, -0.3635F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.3233F, -1.7713F, 0.2618F, 0.7049F, -0.1436F, 1.5127F));

		PartDefinition cube_r206 = body5.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(129, 33).mirror().addBox(-3.7577F, 0.7997F, -0.494F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-7.4528F, 8.1339F, 4.5021F, 0.6377F, -0.2407F, 1.6782F));

		PartDefinition cube_r207 = body5.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(143, 0).mirror().addBox(-0.9631F, 0.5348F, -0.494F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-7.4528F, 8.1339F, 4.5021F, 0.6739F, -0.0535F, 1.4338F));

		PartDefinition cube_r208 = body5.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(130, 84).mirror().addBox(0.7137F, 0.9229F, -0.494F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-7.4528F, 8.1339F, 4.5021F, 0.6453F, 0.2165F, 1.0889F));

		PartDefinition cube_r209 = body5.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(107, 97).mirror().addBox(-2.8224F, 0.6385F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-6.3821F, 6.4085F, 6.791F, 0.717F, -0.2498F, 1.6992F));

		PartDefinition cube_r210 = body5.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(137, 50).mirror().addBox(-0.9763F, 0.3617F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-6.3821F, 6.4085F, 6.791F, 0.7508F, -0.0444F, 1.4703F));

		PartDefinition cube_r211 = body5.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(80, 101).mirror().addBox(0.7749F, 0.7604F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-6.3821F, 6.4085F, 6.791F, 0.7168F, 0.2505F, 1.1457F));

		PartDefinition cube_r212 = body5.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(103, 135).mirror().addBox(-0.75F, -0.75F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4364F, -1.7006F, -1.9668F, 0.0381F, 0.3826F, 1.3605F));

		PartDefinition cube_r213 = body5.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(136, 90).mirror().addBox(-1.8F, -0.0007F, -0.5262F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5F, -0.9888F, -0.2259F, 0.0477F, 0.3399F, 1.3639F));

		PartDefinition cube_r214 = body5.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(114, 141).addBox(0.0068F, -0.6813F, -0.3635F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3233F, -1.7713F, 0.2618F, 0.7049F, 0.1436F, -1.5127F));

		PartDefinition cube_r215 = body5.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(88, 144).addBox(1.916F, 2.699F, -0.4358F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3233F, -1.7713F, 0.2618F, 0.6937F, -0.2713F, -1.0526F));

		PartDefinition cube_r216 = body5.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(107, 97).addBox(0.8224F, 0.6385F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.3821F, 6.4085F, 6.791F, 0.717F, 0.2498F, -1.6992F));

		PartDefinition cube_r217 = body5.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(137, 50).addBox(-1.0237F, 0.3617F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.3821F, 6.4085F, 6.791F, 0.7508F, 0.0444F, -1.4703F));

		PartDefinition cube_r218 = body5.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(80, 101).addBox(-2.7749F, 0.7604F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.3821F, 6.4085F, 6.791F, 0.7168F, -0.2505F, -1.1457F));

		PartDefinition cube_r219 = body5.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(111, 141).addBox(4.1829F, 4.319F, -0.4358F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3233F, -1.7713F, 0.2618F, 0.5367F, -0.5318F, -0.6585F));

		PartDefinition cube_r220 = body5.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(108, 141).addBox(0.0068F, -0.6813F, -0.3635F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4233F, -1.7713F, -1.7382F, 0.6168F, 0.1481F, -1.5256F));

		PartDefinition cube_r221 = body5.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(144, 78).addBox(1.916F, 2.699F, -0.4358F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4233F, -1.7713F, -1.7382F, 0.616F, -0.2273F, -1.0334F));

		PartDefinition cube_r222 = body5.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(129, 33).addBox(0.7577F, 0.7997F, -0.494F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.4528F, 8.1339F, 4.5021F, 0.6377F, 0.2407F, -1.6782F));

		PartDefinition cube_r223 = body5.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(143, 0).addBox(-1.0369F, 0.5348F, -0.494F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.4528F, 8.1339F, 4.5021F, 0.6739F, 0.0535F, -1.4338F));

		PartDefinition cube_r224 = body5.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(130, 84).addBox(-3.7137F, 0.9229F, -0.494F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.4528F, 8.1339F, 4.5021F, 0.6453F, -0.2165F, -1.0889F));

		PartDefinition cube_r225 = body5.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(30, 136).addBox(4.1829F, 4.319F, -0.4358F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4233F, -1.7713F, -1.7382F, 0.4771F, -0.462F, -0.63F));

		PartDefinition cube_r226 = body5.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(36, 141).addBox(-0.4846F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.4364F, -1.7006F, -1.9668F, 0.2916F, -0.2541F, -2.1324F));

		PartDefinition cube_r227 = body5.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(103, 135).addBox(-1.25F, -0.75F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4364F, -1.7006F, -1.9668F, 0.0381F, -0.3826F, -1.3605F));

		PartDefinition cube_r228 = body5.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(141, 20).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.7284F, -1.9761F, 0.2278F, 0.2678F, -0.2171F, -2.1269F));

		PartDefinition cube_r229 = body5.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(136, 90).addBox(-0.2F, -0.0007F, -0.5262F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -0.9888F, -0.2259F, 0.0477F, -0.3399F, -1.3639F));

		PartDefinition body2 = body5.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0983F, -3.8751F, 0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r230 = body2.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(63, 135).addBox(-0.5F, -4.4874F, -0.3422F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.5071F, -4.6216F, -0.4102F, 0.0F, 0.0F));

		PartDefinition cube_r231 = body2.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(17, 129).addBox(-0.5F, -4.8874F, -0.2422F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.5212F, -2.8723F, -0.4276F, 0.0F, 0.0F));

		PartDefinition cube_r232 = body2.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(74, 123).addBox(-0.5F, -5.1874F, -0.1422F, 0.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.6233F, -0.9027F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r233 = body2.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(32, 143).mirror().addBox(-0.1411F, -0.2887F, -0.5021F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.5233F, -1.4696F, -3.7631F, 0.3574F, -0.0641F, 1.6086F));

		PartDefinition cube_r234 = body2.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(71, 122).mirror().addBox(-5.4101F, 4.4894F, -0.5621F, 0.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.5233F, -1.4696F, -3.7631F, 0.1235F, 0.3635F, 0.2347F));

		PartDefinition cube_r235 = body2.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(60, 135).mirror().addBox(-2.0922F, 1.7117F, -0.5621F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.5233F, -1.4696F, -3.7631F, 0.3032F, 0.2377F, 0.8244F));

		PartDefinition cube_r236 = body2.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(53, 141).mirror().addBox(-0.5154F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4364F, -1.6988F, 0.0833F, 0.3207F, 0.2983F, 2.1404F));

		PartDefinition cube_r237 = body2.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(141, 63).mirror().addBox(-0.5154F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4364F, -1.5988F, -1.9917F, 0.3207F, 0.2983F, 2.1404F));

		PartDefinition cube_r238 = body2.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(83, 141).mirror().addBox(-0.5154F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4364F, -1.4988F, -3.9917F, 0.3207F, 0.2983F, 2.1404F));

		PartDefinition cube_r239 = body2.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(20, 129).mirror().addBox(-4.1829F, 4.319F, -0.4358F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.4233F, -1.7696F, 0.1369F, 0.3028F, 0.3011F, 0.4386F));

		PartDefinition cube_r240 = body2.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(71, 144).mirror().addBox(-1.916F, 2.699F, -0.4358F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.4233F, -1.7696F, 0.1369F, 0.3993F, 0.1456F, 0.8669F));

		PartDefinition cube_r241 = body2.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(102, 141).mirror().addBox(-0.0068F, -0.6813F, -0.3635F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.4233F, -1.7696F, 0.1369F, 0.39F, -0.1112F, 1.4289F));

		PartDefinition cube_r242 = body2.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(105, 141).mirror().addBox(-0.1153F, -0.1541F, -0.3481F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.4233F, -1.7696F, -1.8631F, 0.3677F, -0.0355F, 1.3435F));

		PartDefinition cube_r243 = body2.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(74, 144).mirror().addBox(-2.3095F, 3.0667F, -0.4327F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.4233F, -1.7696F, -1.8631F, 0.339F, 0.1974F, 0.7696F));

		PartDefinition cube_r244 = body2.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(105, 127).mirror().addBox(-4.6963F, 4.4815F, -0.4327F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.4233F, -1.7696F, -1.8631F, 0.2231F, 0.323F, 0.3272F));

		PartDefinition cube_r245 = body2.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(117, 81).mirror().addBox(6.0656F, 7.5283F, -0.3534F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-8.0F, 7.8896F, 1.7412F, 0.3411F, 0.51F, 0.3667F));

		PartDefinition cube_r246 = body2.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(103, 56).mirror().addBox(4.3951F, 2.2801F, -0.3534F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-8.0F, 7.8896F, 1.7412F, 0.5714F, 0.2112F, 0.9937F));

		PartDefinition cube_r247 = body2.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(103, 66).mirror().addBox(-0.0486F, -0.0069F, -0.3534F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-8.0F, 7.8896F, 1.7412F, 0.6026F, -0.0583F, 1.3934F));

		PartDefinition cube_r248 = body2.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(121, 46).mirror().addBox(6.2363F, 4.8988F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-8.433F, 6.737F, 4.7111F, 0.4411F, 0.321F, 0.7344F));

		PartDefinition cube_r249 = body2.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(89, 84).mirror().addBox(5.7223F, 1.8042F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-8.433F, 6.737F, 4.7111F, 0.5281F, 0.115F, 1.1292F));

		PartDefinition cube_r250 = body2.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(42, 20).mirror().addBox(0.0F, 0.0F, -0.5F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-8.433F, 6.737F, 4.7111F, 0.5379F, -0.0411F, 1.3922F));

		PartDefinition cube_r251 = body2.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(116, 94).mirror().addBox(1.406F, 2.4282F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-5.0386F, 13.9587F, -1.7231F, 0.2565F, 0.5752F, 0.1105F));

		PartDefinition cube_r252 = body2.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(100, 14).mirror().addBox(-2.4063F, 1.0705F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-5.0386F, 13.9587F, -1.7231F, 0.5522F, 0.3068F, 0.7763F));

		PartDefinition cube_r253 = body2.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(116, 56).mirror().addBox(-5.6401F, 2.0607F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-5.0386F, 13.9587F, -1.7231F, 0.6229F, 0.037F, 1.1806F));

		PartDefinition cube_r254 = body2.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(135, 128).mirror().addBox(-0.75F, -0.75F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4364F, -1.4988F, -3.9917F, 0.026F, 0.4338F, 1.3557F));

		PartDefinition cube_r255 = body2.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(135, 125).mirror().addBox(-0.75F, -0.75F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4364F, -1.5988F, -1.9917F, 0.026F, 0.4338F, 1.3557F));

		PartDefinition cube_r256 = body2.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(135, 122).mirror().addBox(-0.75F, -0.75F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4364F, -1.6988F, 0.0833F, 0.026F, 0.4338F, 1.3557F));

		PartDefinition cube_r257 = body2.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(105, 127).addBox(4.6963F, 4.4815F, -0.4327F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4233F, -1.7696F, -1.8631F, 0.2231F, -0.323F, -0.3272F));

		PartDefinition cube_r258 = body2.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(74, 144).addBox(2.3095F, 3.0667F, -0.4327F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4233F, -1.7696F, -1.8631F, 0.339F, -0.1974F, -0.7696F));

		PartDefinition cube_r259 = body2.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(105, 141).addBox(0.1153F, -0.1541F, -0.3481F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4233F, -1.7696F, -1.8631F, 0.3677F, 0.0355F, -1.3435F));

		PartDefinition cube_r260 = body2.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(102, 141).addBox(0.0068F, -0.6813F, -0.3635F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4233F, -1.7696F, 0.1369F, 0.39F, 0.1112F, -1.4289F));

		PartDefinition cube_r261 = body2.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(71, 144).addBox(1.916F, 2.699F, -0.4358F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4233F, -1.7696F, 0.1369F, 0.3993F, -0.1456F, -0.8669F));

		PartDefinition cube_r262 = body2.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(20, 129).addBox(4.1829F, 4.319F, -0.4358F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.4233F, -1.7696F, 0.1369F, 0.3028F, -0.3011F, -0.4386F));

		PartDefinition cube_r263 = body2.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(60, 135).addBox(2.0922F, 1.7117F, -0.5621F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5233F, -1.4696F, -3.7631F, 0.3032F, -0.2377F, -0.8244F));

		PartDefinition cube_r264 = body2.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(116, 94).addBox(-5.406F, 2.4282F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0386F, 13.9587F, -1.7231F, 0.2565F, -0.5752F, -0.1105F));

		PartDefinition cube_r265 = body2.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(100, 14).addBox(-2.5937F, 1.0705F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0386F, 13.9587F, -1.7231F, 0.5522F, -0.3068F, -0.7763F));

		PartDefinition cube_r266 = body2.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(116, 56).addBox(1.6401F, 2.0607F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0386F, 13.9587F, -1.7231F, 0.6229F, -0.037F, -1.1806F));

		PartDefinition cube_r267 = body2.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(71, 122).addBox(5.4101F, 4.4894F, -0.5621F, 0.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5233F, -1.4696F, -3.7631F, 0.1235F, -0.3635F, -0.2347F));

		PartDefinition cube_r268 = body2.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(103, 66).addBox(-4.9514F, -0.0069F, -0.3534F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 7.8896F, 1.7412F, 0.6026F, 0.0583F, -1.3934F));

		PartDefinition cube_r269 = body2.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(103, 56).addBox(-9.3951F, 2.2801F, -0.3534F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 7.8896F, 1.7412F, 0.5714F, -0.2112F, -0.9937F));

		PartDefinition cube_r270 = body2.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(117, 81).addBox(-10.0656F, 7.5283F, -0.3534F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0F, 7.8896F, 1.7412F, 0.3411F, -0.51F, -0.3667F));

		PartDefinition cube_r271 = body2.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(42, 20).addBox(-6.0F, 0.0F, -0.5F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.433F, 6.737F, 4.7111F, 0.5379F, 0.0411F, -1.3922F));

		PartDefinition cube_r272 = body2.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(89, 84).addBox(-7.7223F, 1.8042F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.433F, 6.737F, 4.7111F, 0.5281F, -0.115F, -1.1292F));

		PartDefinition cube_r273 = body2.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(121, 46).addBox(-10.2363F, 4.8988F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.433F, 6.737F, 4.7111F, 0.4411F, -0.321F, -0.7344F));

		PartDefinition cube_r274 = body2.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(76, 114).addBox(-1.0F, -1.0F, 0.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 16.2868F, -5.7429F, -0.5061F, 0.0F, 0.0F));

		PartDefinition cube_r275 = body2.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(32, 143).addBox(0.1411F, -0.2887F, -0.5021F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5233F, -1.4696F, -3.7631F, 0.3574F, 0.0641F, -1.6086F));

		PartDefinition cube_r276 = body2.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(83, 141).addBox(-0.4846F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.4364F, -1.4988F, -3.9917F, 0.3207F, -0.2983F, -2.1404F));

		PartDefinition cube_r277 = body2.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(135, 128).addBox(-1.25F, -0.75F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4364F, -1.4988F, -3.9917F, 0.026F, -0.4338F, -1.3557F));

		PartDefinition cube_r278 = body2.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(135, 125).addBox(-1.25F, -0.75F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4364F, -1.5988F, -1.9917F, 0.026F, -0.4338F, -1.3557F));

		PartDefinition cube_r279 = body2.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(141, 63).addBox(-0.4846F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.4364F, -1.5988F, -1.9917F, 0.3207F, -0.2983F, -2.1404F));

		PartDefinition cube_r280 = body2.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(135, 122).addBox(-1.25F, -0.75F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4364F, -1.6988F, 0.0833F, 0.026F, -0.4338F, -1.3557F));

		PartDefinition cube_r281 = body2.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(53, 141).addBox(-0.4846F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.4364F, -1.6988F, 0.0833F, 0.3207F, -0.2983F, -2.1404F));

		PartDefinition cube_r282 = body2.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(61, 8).addBox(-1.0F, -1.0F, -8.9F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, -0.1F, 3.9F, 0.0524F, 0.0F, 0.0F));

		PartDefinition body6 = body2.addOrReplaceChild("body6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.578F, -5.0888F, -0.1396F, 0.0F, 0.0F));

		PartDefinition cube_r283 = body6.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(46, 144).mirror().addBox(-0.1684F, -0.2888F, -0.4816F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.5233F, -0.4916F, -0.6743F, 0.32F, -0.1306F, 1.5832F));

		PartDefinition cube_r284 = body6.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(108, 127).mirror().addBox(-2.2504F, 1.5012F, -0.5418F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.5233F, -0.4916F, -0.6743F, 0.3094F, 0.1915F, 0.7153F));

		PartDefinition cube_r285 = body6.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(14, 126).mirror().addBox(-5.5085F, 5.5667F, -0.5418F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.5233F, -0.4916F, -0.6743F, 0.1846F, 0.3135F, 0.2259F));

		PartDefinition cube_r286 = body6.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(126, 143).mirror().addBox(-0.5154F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4364F, -0.3959F, -0.9529F, 0.203F, 0.113F, 2.1162F));

		PartDefinition cube_r287 = body6.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(17, 147).mirror().addBox(0.0F, 0.0F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -1.9975F, -1.1388F, -0.1288F, 0.1374F, 0.642F));

		PartDefinition cube_r288 = body6.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(14, 126).addBox(5.5085F, 5.5667F, -0.5418F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5233F, -0.4916F, -0.6743F, 0.1846F, -0.3135F, -0.2259F));

		PartDefinition cube_r289 = body6.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(108, 127).addBox(2.2504F, 1.5012F, -0.5418F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5233F, -0.4916F, -0.6743F, 0.3094F, -0.1915F, -0.7153F));

		PartDefinition cube_r290 = body6.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(46, 144).addBox(0.1684F, -0.2888F, -0.4816F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5233F, -0.4916F, -0.6743F, 0.32F, 0.1306F, -1.5832F));

		PartDefinition cube_r291 = body6.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(126, 143).addBox(-0.4846F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.4364F, -0.3959F, -0.9529F, 0.203F, -0.113F, -2.1162F));

		PartDefinition cube_r292 = body6.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(92, 52).addBox(-1.0F, -0.0401F, -7.1382F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.4366F, 3.9777F, 0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r293 = body6.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(17, 147).addBox(0.0F, 0.0F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.9975F, -1.1388F, -0.1288F, -0.1374F, -0.642F));

		PartDefinition cube_r294 = body6.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(77, 146).addBox(-0.5F, -4.7636F, 0.0067F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.6938F, -1.7671F, -0.2269F, 0.0F, 0.0F));

		PartDefinition chest = body6.addOrReplaceChild("chest", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.1669F, -2.5223F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r295 = chest.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(146, 83).mirror().addBox(-0.1971F, 0.7042F, -0.4247F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0233F, 0.0415F, -2.152F, 0.2364F, -0.2491F, 1.4822F));

		PartDefinition cube_r296 = chest.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(116, 130).mirror().addBox(-2.2633F, 1.4744F, -0.4851F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0233F, 0.0415F, -2.152F, 0.3477F, 0.0525F, 0.6032F));

		PartDefinition cube_r297 = chest.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(77, 139).mirror().addBox(-5.5074F, 5.537F, -0.4851F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0233F, 0.0415F, -2.152F, 0.2857F, 0.2076F, 0.1352F));

		PartDefinition cube_r298 = chest.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(117, 146).mirror().addBox(-0.1642F, 0.7087F, -0.4523F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0233F, -0.8585F, -0.152F, 0.2652F, -0.1719F, 1.5821F));

		PartDefinition cube_r299 = chest.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(132, 56).mirror().addBox(-2.2464F, 1.5032F, -0.5124F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0233F, -0.8585F, -0.152F, 0.3061F, 0.1234F, 0.7055F));

		PartDefinition cube_r300 = chest.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(74, 132).mirror().addBox(-5.506F, 5.5703F, -0.5124F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0233F, -0.8585F, -0.152F, 0.2146F, 0.2518F, 0.225F));

		PartDefinition cube_r301 = chest.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(143, 130).mirror().addBox(-0.5154F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4364F, -0.8627F, -0.2306F, 0.1577F, 0.0383F, 2.1128F));

		PartDefinition cube_r302 = chest.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(131, 143).mirror().addBox(-0.5154F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4364F, 0.1373F, -2.2306F, 0.1577F, 0.0383F, 2.1128F));

		PartDefinition cube_r303 = chest.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(123, 9).mirror().addBox(-1.9F, -0.0749F, -0.1119F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(123, 9).addBox(2.1F, -0.0749F, -0.1119F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.6F, 10.9892F, -2.0872F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r304 = chest.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(139, 9).mirror().addBox(-3.553F, 1.0972F, -0.1119F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.6F, 10.9892F, -2.0872F, -0.1741F, 0.1321F, 0.6429F));

		PartDefinition cube_r305 = chest.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(127, 56).mirror().addBox(-3.6449F, 2.6138F, -0.1119F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.6F, 10.9892F, -2.0872F, -0.0934F, 0.1974F, 1.1252F));

		PartDefinition cube_r306 = chest.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(139, 70).mirror().addBox(-4.6449F, 2.6138F, -0.1119F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.6F, 12.4892F, -0.0872F, -0.1946F, 0.3931F, 1.0956F));

		PartDefinition cube_r307 = chest.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(139, 97).mirror().addBox(-3.553F, 1.0972F, -0.1119F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.6F, 12.4892F, -0.0872F, -0.3543F, 0.2602F, 0.6077F));

		PartDefinition cube_r308 = chest.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(118, 74).mirror().addBox(-1.9F, -0.0749F, -0.1119F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(118, 74).addBox(3.1F, -0.0749F, -0.1119F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6F, 12.4892F, -0.0872F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r309 = chest.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(141, 52).mirror().addBox(-5.219F, 2.3756F, -0.1119F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 13.5892F, 1.9128F, -0.238F, 0.1789F, 0.6331F));

		PartDefinition cube_r310 = chest.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(118, 34).mirror().addBox(-7.5324F, 4.5171F, -0.1119F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 13.5892F, 1.9128F, -0.1285F, 0.2682F, 1.1171F));

		PartDefinition cube_r311 = chest.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(104, 82).mirror().addBox(-4.0F, -0.0749F, -0.1119F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(104, 82).addBox(0.8F, -0.0749F, -0.1119F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9F, 13.5892F, 1.9128F, -0.2967F, 0.0F, 0.0F));

		PartDefinition cube_r312 = chest.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(89, 82).mirror().addBox(-9.5324F, 4.5171F, -0.1119F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 14.5892F, 3.9128F, 0.1991F, 0.0771F, 1.1014F));

		PartDefinition cube_r313 = chest.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(137, 120).mirror().addBox(-5.219F, 2.3756F, -0.1119F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 14.5892F, 3.9128F, 0.1417F, 0.1601F, 0.6251F));

		PartDefinition cube_r314 = chest.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(103, 68).mirror().addBox(-4.0F, -0.0749F, -0.1119F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 14.5892F, 3.9128F, 0.0139F, 0.2129F, -0.0393F));

		PartDefinition cube_r315 = chest.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(14, 147).mirror().addBox(0.0F, 0.0F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -2.4066F, -0.5866F, -0.0402F, 0.1063F, 0.6913F));

		PartDefinition cube_r316 = chest.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(11, 147).mirror().addBox(0.0F, 0.0F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -1.4395F, -2.0246F, -0.132F, 0.1006F, 0.6478F));

		PartDefinition cube_r317 = chest.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(11, 147).addBox(0.0F, 0.0F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.4395F, -2.0246F, -0.132F, -0.1006F, -0.6478F));

		PartDefinition cube_r318 = chest.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(146, 143).addBox(-0.5F, -4.4653F, -0.587F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.0064F, -2.3457F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r319 = chest.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(131, 143).addBox(-0.4846F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.4364F, 0.1373F, -2.2306F, 0.1577F, -0.0383F, -2.1128F));

		PartDefinition cube_r320 = chest.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(143, 130).addBox(-0.4846F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.4364F, -0.8627F, -0.2306F, 0.1577F, -0.0383F, -2.1128F));

		PartDefinition cube_r321 = chest.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(14, 147).addBox(0.0F, 0.0F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.4066F, -0.5866F, -0.0402F, -0.1063F, -0.6913F));

		PartDefinition cube_r322 = chest.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(141, 146).addBox(-0.5F, -4.8653F, -0.087F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.4338F, -0.9738F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r323 = chest.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(11, 87).addBox(-2.0F, -0.185F, -3.3927F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 10.9892F, -1.3872F, -0.829F, 0.0F, 0.0F));

		PartDefinition cube_r324 = chest.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(103, 68).addBox(-1.0F, -0.0749F, -0.1119F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 14.5892F, 3.9128F, 0.0139F, -0.2129F, 0.0393F));

		PartDefinition cube_r325 = chest.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(137, 120).addBox(3.219F, 2.3756F, -0.1119F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 14.5892F, 3.9128F, 0.1417F, -0.1601F, -0.6251F));

		PartDefinition cube_r326 = chest.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(89, 82).addBox(3.5324F, 4.5171F, -0.1119F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 14.5892F, 3.9128F, 0.1991F, -0.0771F, -1.1014F));

		PartDefinition cube_r327 = chest.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(118, 34).addBox(3.5324F, 4.5171F, -0.1119F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9F, 13.5892F, 1.9128F, -0.1285F, -0.2682F, -1.1171F));

		PartDefinition cube_r328 = chest.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(141, 52).addBox(3.219F, 2.3756F, -0.1119F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9F, 13.5892F, 1.9128F, -0.238F, -0.1789F, -0.6331F));

		PartDefinition cube_r329 = chest.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(139, 97).addBox(1.553F, 1.0972F, -0.1119F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6F, 12.4892F, -0.0872F, -0.3543F, -0.2602F, -0.6077F));

		PartDefinition cube_r330 = chest.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(139, 70).addBox(2.6449F, 2.6138F, -0.1119F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6F, 12.4892F, -0.0872F, -0.1946F, -0.3931F, -1.0956F));

		PartDefinition cube_r331 = chest.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(127, 56).addBox(2.6449F, 2.6138F, -0.1119F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6F, 10.9892F, -2.0872F, -0.0934F, -0.1974F, -1.1252F));

		PartDefinition cube_r332 = chest.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(139, 9).addBox(1.553F, 1.0972F, -0.1119F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6F, 10.9892F, -2.0872F, -0.1741F, -0.1321F, -0.6429F));

		PartDefinition cube_r333 = chest.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(40, 32).addBox(-1.0F, -0.3144F, -0.5903F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 10.9892F, -1.3872F, -0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r334 = chest.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(74, 132).addBox(5.506F, 5.5703F, -0.5124F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0233F, -0.8585F, -0.152F, 0.2146F, -0.2518F, -0.225F));

		PartDefinition cube_r335 = chest.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(132, 56).addBox(2.2464F, 1.5032F, -0.5124F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0233F, -0.8585F, -0.152F, 0.3061F, -0.1234F, -0.7055F));

		PartDefinition cube_r336 = chest.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(117, 146).addBox(0.1642F, 0.7087F, -0.4523F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0233F, -0.8585F, -0.152F, 0.2652F, 0.1719F, -1.5821F));

		PartDefinition cube_r337 = chest.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(77, 139).addBox(5.5074F, 5.537F, -0.4851F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0233F, 0.0415F, -2.152F, 0.2857F, -0.2076F, -0.1352F));

		PartDefinition cube_r338 = chest.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(116, 130).addBox(2.2633F, 1.4744F, -0.4851F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0233F, 0.0415F, -2.152F, 0.3477F, -0.0525F, -0.6032F));

		PartDefinition cube_r339 = chest.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(146, 83).addBox(0.1971F, 0.7042F, -0.4247F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0233F, 0.0415F, -2.152F, 0.2364F, 0.2491F, -1.4822F));

		PartDefinition cube_r340 = chest.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(78, 25).addBox(-1.0F, -0.9F, -5.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.2F, 1.1F, 0.4363F, 0.0F, 0.0F));

		PartDefinition chest2 = chest.addOrReplaceChild("chest2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 3.2851F, -2.9861F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r341 = chest2.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(76, 46).addBox(-0.5F, -2.3644F, -0.5794F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.7507F, -2.9815F, 0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r342 = chest2.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(123, 146).mirror().addBox(-0.0609F, 0.0793F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1F, -1.8257F, -4.0021F, 0.3285F, -0.2815F, 0.8845F));

		PartDefinition cube_r343 = chest2.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(136, 143).mirror().addBox(-0.5154F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4364F, -1.8479F, -1.1695F, 0.0215F, -0.1857F, 2.1229F));

		PartDefinition cube_r344 = chest2.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(139, 102).mirror().addBox(-0.5154F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4364F, -0.7478F, -3.0695F, -0.075F, -0.3332F, 2.1477F));

		PartDefinition cube_r345 = chest2.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(8, 147).mirror().addBox(-0.0643F, 0.0766F, -0.1F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1F, -3.0809F, -1.9201F, 0.2695F, -0.1732F, 0.8599F));

		PartDefinition cube_r346 = chest2.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(144, 104).mirror().addBox(-0.2515F, -0.3067F, -0.3978F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0233F, -1.8436F, -1.1659F, 0.2391F, -0.38F, 1.3767F));

		PartDefinition cube_r347 = chest2.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(33, 136).mirror().addBox(-2.2881F, 1.4247F, -0.4583F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0233F, -1.8436F, -1.1659F, 0.45F, -0.0292F, 0.4997F));

		PartDefinition cube_r348 = chest2.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(45, 110).mirror().addBox(-5.506F, 5.4815F, -0.4583F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5808F, -2.6279F, -1.6006F, 0.4159F, 0.1793F, 0.0556F));

		PartDefinition cube_r349 = chest2.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(123, 146).addBox(0.0609F, 0.0793F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1F, -1.8257F, -4.0021F, 0.3285F, 0.2815F, -0.8845F));

		PartDefinition cube_r350 = chest2.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(139, 102).addBox(-0.4846F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.4364F, -0.7478F, -3.0695F, -0.075F, 0.3332F, -2.1477F));

		PartDefinition cube_r351 = chest2.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(144, 104).addBox(0.2515F, -0.3067F, -0.3978F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0233F, -1.8436F, -1.1659F, 0.2391F, 0.38F, -1.3767F));

		PartDefinition cube_r352 = chest2.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(33, 136).addBox(2.2881F, 1.4247F, -0.4583F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0233F, -1.8436F, -1.1659F, 0.45F, 0.0292F, -0.4997F));

		PartDefinition cube_r353 = chest2.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(45, 110).addBox(5.506F, 5.4815F, -0.4583F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5808F, -2.6279F, -1.6006F, 0.4159F, -0.1793F, -0.0556F));

		PartDefinition cube_r354 = chest2.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(136, 143).addBox(-0.4846F, -0.6468F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.4364F, -1.8479F, -1.1695F, 0.0215F, 0.1857F, -2.1229F));

		PartDefinition cube_r355 = chest2.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(8, 147).addBox(0.0643F, 0.0766F, -0.1F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1F, -3.0809F, -1.9201F, 0.2695F, 0.1732F, -0.8599F));

		PartDefinition cube_r356 = chest2.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(120, 146).addBox(0.1F, 0.0F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1F, -5.1196F, -1.9803F, 0.2269F, 0.0F, 0.0F));

		PartDefinition cube_r357 = chest2.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(37, 78).addBox(-1.0F, -0.9F, -9.0F, 2.0F, 2.0F, 4.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, -3.1F, 4.1F, 0.4363F, 0.0F, 0.0F));

		PartDefinition neck3 = chest2.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1009F, -3.5656F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r358 = neck3.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(144, 47).addBox(-0.1F, -2.7722F, 0.0299F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.6588F, -2.116F, 0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r359 = neck3.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(112, 84).addBox(-0.5F, 0.9F, 1.8F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.9F, -4.9F, 0.4014F, 0.0F, 0.0F));

		PartDefinition neck2 = neck3.addOrReplaceChild("neck2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.2195F, -2.6473F, -0.166F, 0.043F, -0.0072F));

		PartDefinition cube_r360 = neck2.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(141, 14).addBox(0.0F, -3.2F, -1.0F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1918F, -0.1548F, 0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r361 = neck2.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(77, 123).addBox(0.0F, -3.3861F, -0.9362F, 0.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.6761F, -3.1188F, 0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r362 = neck2.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(20, 95).addBox(-0.5F, 0.0F, -3.3F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.0F, -0.8F, 0.3316F, 0.0F, 0.0F));

		PartDefinition neck = neck2.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 2.0626F, -3.542F, -0.4157F, 0.0531F, 0.1197F));

		PartDefinition cube_r363 = neck.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(66, 58).addBox(-0.5F, 0.7742F, 1.1409F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.5182F, -4.5372F, 0.5236F, 0.0F, 0.0F));

		PartDefinition head = neck.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 3.2191F, -3.4956F, 0.0436F, 0.1309F, 0.1309F));

		PartDefinition cube_r364 = head.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(57, 49).addBox(-1.5F, -1.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 5.774F, -5.4163F, -0.8203F, 0.0F, 0.0F));

		PartDefinition cube_r365 = head.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(123, 96).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 4.8138F, -5.5612F, 0.1396F, 0.0F, 0.0F));

		PartDefinition cube_r366 = head.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(123, 58).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 3.8461F, -5.4424F, -0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r367 = head.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(126, 136).addBox(-1.0F, -1.2364F, -0.0346F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 8.073F, -5.87F, 2.2864F, 0.0F, 0.0F));

		PartDefinition cube_r368 = head.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(96, 136).addBox(-1.0F, -0.0363F, -0.7567F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 8.073F, -5.87F, -2.426F, 0.0F, 0.0F));

		PartDefinition cube_r369 = head.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(100, 5).addBox(-0.5F, -5.0F, -0.475F, 1.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 10.6192F, -6.3954F, -0.5498F, 0.0F, 0.0F));

		PartDefinition cube_r370 = head.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(142, 122).addBox(-0.5F, -0.6F, -1.275F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.0F, 11.6199F, -5.9848F, -0.7243F, 0.0F, 0.0F));

		PartDefinition cube_r371 = head.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(109, 70).addBox(-0.5F, -2.0F, -3.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 12.4496F, -6.6071F, -1.7279F, 0.0F, 0.0F));

		PartDefinition cube_r372 = head.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(144, 112).addBox(-0.5F, 0.0F, -1.275F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 11.6199F, -5.9848F, -0.3752F, 0.0F, 0.0F));

		PartDefinition cube_r373 = head.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(129, 20).addBox(-1.0F, -2.7022F, -0.9955F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 8.073F, -5.87F, -0.8988F, 0.0F, 0.0F));

		PartDefinition cube_r374 = head.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(114, 63).addBox(-2.0F, -0.7F, 0.3F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.009F))
				.texOffs(114, 53).addBox(-2.0F, -1.2F, 0.3F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, -1.2073F, -2.9316F, 2.33F, 0.0F, 0.0F));

		PartDefinition cube_r375 = head.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(42, 90).addBox(-2.0F, -1.0F, -1.1F, 4.0F, 2.0F, 2.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, -1.2073F, -2.9316F, 2.9845F, 0.0F, 0.0F));

		PartDefinition cube_r376 = head.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(76, 40).addBox(-2.0F, -1.075F, -0.925F, 4.0F, 2.0F, 3.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, -1.0274F, -1.1406F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r377 = head.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(69, 98).addBox(-2.0F, -1.0F, -0.5F, 4.0F, 3.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, -1.1841F, 0.8698F, -0.4102F, 0.0F, 0.0F));

		PartDefinition cube_r378 = head.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(137, 3).addBox(-1.0F, 2.0F, -2.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F))
				.texOffs(66, 49).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 3.0F, 5.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.009F, 1.4376F, -2.9295F, -0.192F, 0.0F, 0.0F));

		PartDefinition cube_r379 = head.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(130, 118).addBox(-0.5F, -1.7F, 0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.009F, 0.4329F, -4.8349F, 0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r380 = head.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(62, 63).addBox(-0.5F, -1.2F, 0.0F, 1.0F, 3.0F, 5.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.009F, 0.4329F, -4.8349F, -0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r381 = head.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(75, 64).addBox(-1.5F, -1.2F, -1.8F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.4712F, -1.5117F, -0.0611F, 0.0F, 0.0F));

		PartDefinition leftSygomaticarch = head.addOrReplaceChild("leftSygomaticarch", CubeListBuilder.create(), PartPose.offset(2.9479F, 6.8548F, 0.3631F));

		PartDefinition cube_r382 = leftSygomaticarch.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(137, 41).addBox(-2.0F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.8743F, 1.815F, -7.9243F, 2.0449F, 0.5141F, 0.2131F));

		PartDefinition cube_r383 = leftSygomaticarch.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(17, 137).addBox(-1.3F, -0.1267F, -0.4994F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-1.9916F, 1.8256F, -7.8592F, 2.2165F, 0.8492F, 0.4807F));

		PartDefinition cube_r384 = leftSygomaticarch.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(144, 115).addBox(-0.5F, -0.5662F, -0.7028F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-2.3979F, 1.5435F, -7.7326F, 1.9809F, -0.0524F, 0.0F));

		PartDefinition cube_r385 = leftSygomaticarch.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(144, 137).addBox(-0.5F, -0.6706F, -0.5057F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-1.7916F, 1.8256F, -7.8592F, 1.85F, 0.0785F, 0.0F));

		PartDefinition cube_r386 = leftSygomaticarch.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(144, 118).addBox(-0.5F, -0.8711F, -0.7727F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-2.3979F, 1.5435F, -7.7326F, 1.8064F, -0.0524F, 0.0F));

		PartDefinition cube_r387 = leftSygomaticarch.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(146, 63).addBox(-1.3F, -0.5F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F))
				.texOffs(146, 8).addBox(-1.0F, -0.5F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-1.3286F, 2.8923F, -8.8879F, 1.5073F, 0.6012F, 1.5348F));

		PartDefinition cube_r388 = leftSygomaticarch.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(146, 5).addBox(-0.45F, -0.5F, -0.575F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-1.9931F, 2.9068F, -8.9433F, 1.0308F, 0.2854F, 0.5151F));

		PartDefinition cube_r389 = leftSygomaticarch.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(7, 131).addBox(-0.5F, -0.7417F, -2.5098F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3979F, 1.5435F, -7.7326F, 0.9687F, -0.0524F, 0.0F));

		PartDefinition cube_r390 = leftSygomaticarch.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(100, 70).addBox(-0.8F, -1.5F, -2.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-2.1258F, 2.0207F, -4.4344F, -0.3464F, 0.581F, 0.7906F));

		PartDefinition cube_r391 = leftSygomaticarch.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(90, 65).addBox(-3.0F, -1.0F, -2.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-1.9479F, 0.3225F, -6.6716F, -2.7363F, 0.5882F, -0.9261F));

		PartDefinition cube_r392 = leftSygomaticarch.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(125, 53).addBox(-3.0F, -0.5F, -1.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-1.9479F, 0.9727F, -7.4222F, 1.9808F, 0.6043F, -0.9178F));

		PartDefinition cube_r393 = leftSygomaticarch.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(20, 101).addBox(-1.0F, -3.0F, -0.1F, 1.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.4479F, 2.1767F, -5.5216F, -0.5243F, 0.3132F, 0.0156F));

		PartDefinition cube_r394 = leftSygomaticarch.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(27, 143).addBox(-0.5F, -1.0F, -0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-2.752F, 3.6314F, -4.7672F, -0.0443F, 0.3132F, 0.0156F));

		PartDefinition cube_r395 = leftSygomaticarch.addOrReplaceChild("cube_r395", CubeListBuilder.create().texOffs(82, 128).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-2.4502F, 4.7159F, -4.4004F, -0.5243F, 0.3132F, 0.0156F));

		PartDefinition cube_r396 = leftSygomaticarch.addOrReplaceChild("cube_r396", CubeListBuilder.create().texOffs(96, 128).addBox(-0.5F, -0.3F, -0.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F))
				.texOffs(30, 132).addBox(-0.5F, 0.1F, -0.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-2.6406F, 5.0059F, -4.9745F, -0.6552F, 0.3132F, 0.0156F));

		PartDefinition cube_r397 = leftSygomaticarch.addOrReplaceChild("cube_r397", CubeListBuilder.create().texOffs(57, 146).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-2.3865F, 6.5496F, -4.1151F, -1.5977F, 0.3132F, 0.0156F));

		PartDefinition cube_r398 = leftSygomaticarch.addOrReplaceChild("cube_r398", CubeListBuilder.create().texOffs(62, 146).addBox(-0.5F, -1.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-2.5625F, 6.3912F, -4.6664F, -0.6552F, 0.3132F, 0.0156F));

		PartDefinition cube_r399 = leftSygomaticarch.addOrReplaceChild("cube_r399", CubeListBuilder.create().texOffs(146, 20).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-2.5625F, 6.3912F, -4.6664F, -0.2625F, 0.3132F, 0.0156F));

		PartDefinition cube_r400 = leftSygomaticarch.addOrReplaceChild("cube_r400", CubeListBuilder.create().texOffs(144, 14).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F))
				.texOffs(91, 103).addBox(-0.5F, -0.8F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-2.8406F, 5.0059F, -4.9745F, -0.6552F, 0.3132F, 0.0156F));

		PartDefinition cube_r401 = leftSygomaticarch.addOrReplaceChild("cube_r401", CubeListBuilder.create().texOffs(136, 35).addBox(0.8939F, -0.1118F, -0.7897F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(1.3009F, 0.8182F, -2.5671F, -0.1059F, -0.8675F, 1.7021F));

		PartDefinition cube_r402 = leftSygomaticarch.addOrReplaceChild("cube_r402", CubeListBuilder.create().texOffs(136, 28).addBox(1.0213F, -0.8756F, -0.7897F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(1.3009F, 0.8182F, -2.5671F, -0.3011F, -0.832F, 1.9614F));

		PartDefinition cube_r403 = leftSygomaticarch.addOrReplaceChild("cube_r403", CubeListBuilder.create().texOffs(10, 144).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8001F, 1.5595F, -2.9081F, 1.0427F, 0.0068F, 0.6682F));

		PartDefinition cube_r404 = leftSygomaticarch.addOrReplaceChild("cube_r404", CubeListBuilder.create().texOffs(5, 144).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8001F, 1.5595F, -2.9081F, 0.6769F, -0.8679F, 1.4317F));

		PartDefinition cube_r405 = leftSygomaticarch.addOrReplaceChild("cube_r405", CubeListBuilder.create().texOffs(137, 47).addBox(-0.7409F, -0.4735F, -0.7897F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3009F, 0.8182F, -2.5671F, 0.1009F, -0.8679F, 1.4317F));

		PartDefinition cube_r406 = leftSygomaticarch.addOrReplaceChild("cube_r406", CubeListBuilder.create().texOffs(125, 66).addBox(-1.0F, 0.0F, -1.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3888F, -0.2119F, -3.3167F, 1.245F, -0.4672F, 1.7465F));

		PartDefinition cube_r407 = leftSygomaticarch.addOrReplaceChild("cube_r407", CubeListBuilder.create().texOffs(44, 137).addBox(-2.4129F, -0.827F, -0.6451F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3009F, 0.8182F, -2.5671F, 0.5468F, -0.4672F, 1.7465F));

		PartDefinition cube_r408 = leftSygomaticarch.addOrReplaceChild("cube_r408", CubeListBuilder.create().texOffs(141, 143).addBox(0.8F, -1.2F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(53, 136).addBox(-0.8F, -2.1F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(1.4896F, -5.3437F, -0.1815F, 1.9347F, -0.8581F, -1.7957F));

		PartDefinition cube_r409 = leftSygomaticarch.addOrReplaceChild("cube_r409", CubeListBuilder.create().texOffs(39, 131).addBox(-1.0F, -1.075F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6316F, -4.6902F, -0.9261F, 1.9178F, -0.8172F, -1.773F));

		PartDefinition cube_r410 = leftSygomaticarch.addOrReplaceChild("cube_r410", CubeListBuilder.create().texOffs(127, 30).addBox(0.0F, 1.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.004F))
				.texOffs(101, 58).addBox(0.0F, 0.0F, 0.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(2.6134F, -2.4106F, -3.4039F, 1.8261F, -0.3995F, -1.6164F));

		PartDefinition cube_r411 = leftSygomaticarch.addOrReplaceChild("cube_r411", CubeListBuilder.create().texOffs(27, 101).addBox(0.0F, 0.0F, -1.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1308F, -2.7328F, -4.2183F, 2.6552F, -0.3995F, -1.6164F));

		PartDefinition cube_r412 = leftSygomaticarch.addOrReplaceChild("cube_r412", CubeListBuilder.create().texOffs(98, 21).addBox(0.0F, 0.0F, -1.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.1308F, -2.7328F, -4.2183F, -2.9473F, -0.3995F, -1.6164F));

		PartDefinition cube_r413 = leftSygomaticarch.addOrReplaceChild("cube_r413", CubeListBuilder.create().texOffs(145, 11).addBox(0.0F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5847F, -1.8493F, -4.6321F, -0.3704F, -1.1899F, 2.024F));

		PartDefinition cube_r414 = leftSygomaticarch.addOrReplaceChild("cube_r414", CubeListBuilder.create().texOffs(35, 145).addBox(-0.5F, -0.5F, -0.575F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9342F, -1.43F, -3.2514F, 0.0764F, -0.205F, 0.1251F));

		PartDefinition cube_r415 = leftSygomaticarch.addOrReplaceChild("cube_r415", CubeListBuilder.create().texOffs(52, 145).addBox(-0.5F, -0.5F, -0.775F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(1.7834F, -1.1817F, -2.6808F, -0.3163F, -0.205F, 0.1251F));

		PartDefinition cube_r416 = leftSygomaticarch.addOrReplaceChild("cube_r416", CubeListBuilder.create().texOffs(145, 31).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.6473F, -1.7001F, -1.7202F, 0.4691F, -0.205F, 0.1251F));

		PartDefinition cube_r417 = leftSygomaticarch.addOrReplaceChild("cube_r417", CubeListBuilder.create().texOffs(145, 24).addBox(-1.0F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.6394F, -2.4086F, -3.4207F, 1.2081F, -0.2166F, 0.1384F));

		PartDefinition cube_r418 = leftSygomaticarch.addOrReplaceChild("cube_r418", CubeListBuilder.create().texOffs(144, 140).addBox(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0773F, -1.7963F, -4.5648F, 0.9588F, -0.9234F, 0.5674F));

		PartDefinition cube_r419 = leftSygomaticarch.addOrReplaceChild("cube_r419", CubeListBuilder.create().texOffs(144, 44).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.9656F, -0.8031F, -4.5297F, 0.5631F, -0.0351F, 1.6828F));

		PartDefinition cube_r420 = leftSygomaticarch.addOrReplaceChild("cube_r420", CubeListBuilder.create().texOffs(144, 2).addBox(-1.0F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(1.473F, -0.8561F, -4.597F, -0.1351F, -0.0351F, 1.6828F));

		PartDefinition cube_r421 = leftSygomaticarch.addOrReplaceChild("cube_r421", CubeListBuilder.create().texOffs(137, 78).addBox(-2.4129F, -0.2189F, -1.0258F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3009F, 0.8182F, -2.5671F, -0.1513F, -0.4672F, 1.7465F));

		PartDefinition cube_r422 = leftSygomaticarch.addOrReplaceChild("cube_r422", CubeListBuilder.create().texOffs(137, 44).addBox(-0.774F, -0.2189F, -0.7897F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(1.3009F, 0.8182F, -2.5671F, -0.2063F, -0.8539F, 1.8344F));

		PartDefinition cube_r423 = leftSygomaticarch.addOrReplaceChild("cube_r423", CubeListBuilder.create().texOffs(134, 67).addBox(0.7657F, -1.1563F, -0.6626F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.1559F, 0.3827F, -3.8999F, -0.5507F, -0.9064F, 1.9339F));

		PartDefinition cube_r424 = leftSygomaticarch.addOrReplaceChild("cube_r424", CubeListBuilder.create().texOffs(144, 17).addBox(0.2483F, -1.2602F, -0.6626F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1559F, 0.3827F, -3.8999F, -0.9887F, -0.2984F, 2.6512F));

		PartDefinition cube_r425 = leftSygomaticarch.addOrReplaceChild("cube_r425", CubeListBuilder.create().texOffs(131, 11).addBox(0.1008F, 0.0991F, -0.928F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1559F, 0.3827F, -3.8999F, -0.1947F, 0.1537F, 2.9647F));

		PartDefinition cube_r426 = leftSygomaticarch.addOrReplaceChild("cube_r426", CubeListBuilder.create().texOffs(129, 0).addBox(0.1008F, -1.3F, -0.6173F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1559F, 0.3827F, -3.8999F, -0.9416F, 0.1468F, 2.9301F));

		PartDefinition cube_r427 = leftSygomaticarch.addOrReplaceChild("cube_r427", CubeListBuilder.create().texOffs(60, 102).addBox(-0.5F, 0.0F, -3.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.657F, -3.6095F, 2.0904F, -1.5586F, 0.2559F, 0.0599F));

		PartDefinition cube_r428 = leftSygomaticarch.addOrReplaceChild("cube_r428", CubeListBuilder.create().texOffs(102, 24).addBox(-0.1F, -2.0F, -3.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.6483F, -2.2403F, 0.949F, -0.7033F, 0.2855F, 0.1659F));

		PartDefinition cube_r429 = leftSygomaticarch.addOrReplaceChild("cube_r429", CubeListBuilder.create().texOffs(116, 4).addBox(-0.0919F, -3.4903F, -0.527F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8578F, -0.0739F, -1.7122F, -0.7319F, -0.0362F, 0.0215F));

		PartDefinition cube_r430 = leftSygomaticarch.addOrReplaceChild("cube_r430", CubeListBuilder.create().texOffs(76, 0).addBox(0.0381F, -3.4903F, -4.1575F, 1.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8578F, -0.0739F, -1.7122F, -0.7584F, 0.2411F, -0.2335F));

		PartDefinition cube_r431 = leftSygomaticarch.addOrReplaceChild("cube_r431", CubeListBuilder.create().texOffs(142, 126).addBox(-0.0236F, 0.431F, -0.3394F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-1.8578F, -0.0739F, -1.7122F, -0.5566F, 0.0513F, 0.1189F));

		PartDefinition cube_r432 = leftSygomaticarch.addOrReplaceChild("cube_r432", CubeListBuilder.create().texOffs(34, 121).addBox(0.0739F, -3.1091F, 0.455F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.8578F, -0.0739F, -1.7122F, -0.8187F, -0.0443F, 0.0295F));

		PartDefinition cube_r433 = leftSygomaticarch.addOrReplaceChild("cube_r433", CubeListBuilder.create().texOffs(120, 36).addBox(-0.5F, -1.5F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.4481F, 1.5425F, -1.4217F, -0.9066F, 0.017F, 0.092F));

		PartDefinition cube_r434 = leftSygomaticarch.addOrReplaceChild("cube_r434", CubeListBuilder.create().texOffs(123, 48).addBox(-0.0236F, 0.0578F, -0.4773F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8578F, -0.0739F, -1.7122F, -0.9057F, 0.0513F, 0.1189F));

		PartDefinition cube_r435 = leftSygomaticarch.addOrReplaceChild("cube_r435", CubeListBuilder.create().texOffs(61, 16).addBox(-0.175F, -0.2F, -0.2F, 5.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.3712F, -7.9183F, -4.6462F, -2.88F, -1.2339F, 2.8048F));

		PartDefinition cube_r436 = leftSygomaticarch.addOrReplaceChild("cube_r436", CubeListBuilder.create().texOffs(112, 117).addBox(1.2922F, -0.3802F, -1.1877F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.3712F, -7.9183F, -4.6462F, -3.0484F, -0.0553F, 2.9247F));

		PartDefinition cube_r437 = leftSygomaticarch.addOrReplaceChild("cube_r437", CubeListBuilder.create().texOffs(116, 66).addBox(1.2922F, -0.3802F, -1.1877F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.3712F, -7.9183F, -4.6462F, -3.0484F, -0.0553F, -3.1404F));

		PartDefinition cube_r438 = leftSygomaticarch.addOrReplaceChild("cube_r438", CubeListBuilder.create().texOffs(122, 76).addBox(-0.175F, -0.2F, -0.2F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.3712F, -7.9183F, -4.6462F, 2.4921F, -1.1583F, -2.2918F));

		PartDefinition cube_r439 = leftSygomaticarch.addOrReplaceChild("cube_r439", CubeListBuilder.create().texOffs(111, 26).addBox(-0.175F, -0.2F, -0.2F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.3712F, -7.9183F, -4.6462F, -2.88F, -1.2339F, 3.0229F));

		PartDefinition cube_r440 = leftSygomaticarch.addOrReplaceChild("cube_r440", CubeListBuilder.create().texOffs(59, 26).addBox(-4.775F, -0.2F, -0.2F, 5.0F, 1.0F, 4.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(2.3659F, -7.5198F, -3.0267F, -0.1073F, -0.0865F, 0.3563F));

		PartDefinition cube_r441 = leftSygomaticarch.addOrReplaceChild("cube_r441", CubeListBuilder.create().texOffs(59, 20).addBox(-4.775F, -0.2F, -0.2F, 5.0F, 1.0F, 4.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(2.3659F, -7.5198F, -3.0267F, -0.0861F, -0.1077F, 0.1381F));

		PartDefinition cube_r442 = leftSygomaticarch.addOrReplaceChild("cube_r442", CubeListBuilder.create().texOffs(89, 136).addBox(-0.175F, -0.2F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.1547F, -8.3088F, -3.653F, 0.1868F, -0.0315F, 0.3422F));

		PartDefinition cube_r443 = leftSygomaticarch.addOrReplaceChild("cube_r443", CubeListBuilder.create().texOffs(127, 39).addBox(-0.175F, -0.2F, -0.2F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0431F, -8.129F, -4.1902F, 0.2045F, -0.4169F, 0.2644F));

		PartDefinition cube_r444 = leftSygomaticarch.addOrReplaceChild("cube_r444", CubeListBuilder.create().texOffs(127, 36).addBox(-0.175F, -0.2F, -0.2F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.3712F, -7.9183F, -4.6462F, 0.2396F, -0.6724F, 0.1972F));

		PartDefinition cube_r445 = leftSygomaticarch.addOrReplaceChild("cube_r445", CubeListBuilder.create().texOffs(89, 77).addBox(-0.175F, -0.2F, -0.2F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.3712F, -7.9183F, -4.6462F, -0.1095F, -0.6724F, 0.1972F));

		PartDefinition cube_r446 = leftSygomaticarch.addOrReplaceChild("cube_r446", CubeListBuilder.create().texOffs(139, 93).addBox(-1.0F, -2.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.7908F, -3.0196F, -5.8071F, -1.1488F, 1.4279F, -2.0155F));

		PartDefinition cube_r447 = leftSygomaticarch.addOrReplaceChild("cube_r447", CubeListBuilder.create().texOffs(107, 11).addBox(-0.975F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.378F, -2.12F, -5.9495F, -0.0143F, 1.4279F, -2.0155F));

		PartDefinition cube_r448 = leftSygomaticarch.addOrReplaceChild("cube_r448", CubeListBuilder.create().texOffs(28, 69).addBox(0.0F, 0.1F, 0.0F, 1.0F, 3.0F, 5.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-2.9389F, -6.4218F, -5.1979F, -0.1038F, 0.0136F, 0.1302F));

		PartDefinition cube_r449 = leftSygomaticarch.addOrReplaceChild("cube_r449", CubeListBuilder.create().texOffs(0, 69).addBox(0.0F, -2.3F, 0.0F, 1.0F, 3.0F, 5.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-2.9389F, -6.4218F, -5.1979F, -0.0832F, 0.0637F, 0.6518F));

		PartDefinition cube_r450 = leftSygomaticarch.addOrReplaceChild("cube_r450", CubeListBuilder.create().texOffs(139, 110).addBox(-0.1886F, -1.5F, -0.5982F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.82F, -1.3734F, -5.2329F, -0.002F, 0.154F, -1.6488F));

		PartDefinition cube_r451 = leftSygomaticarch.addOrReplaceChild("cube_r451", CubeListBuilder.create().texOffs(136, 38).addBox(-2.0F, -1.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.4672F, -1.4936F, -6.1827F, -0.1499F, 0.1933F, -0.2549F));

		PartDefinition cube_r452 = leftSygomaticarch.addOrReplaceChild("cube_r452", CubeListBuilder.create().texOffs(143, 27).addBox(0.0F, -2.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.7051F, -0.5422F, -6.3782F, -0.3314F, -0.1968F, -1.3258F));

		PartDefinition cube_r453 = leftSygomaticarch.addOrReplaceChild("cube_r453", CubeListBuilder.create().texOffs(127, 15).addBox(0.0F, -0.25F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-2.295F, -0.9796F, -5.7922F, -0.4505F, -0.6933F, -1.0026F));

		PartDefinition cube_r454 = leftSygomaticarch.addOrReplaceChild("cube_r454", CubeListBuilder.create().texOffs(139, 106).addBox(0.0F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-2.295F, -0.9796F, -5.7922F, -0.0028F, -0.8059F, -1.6465F));

		PartDefinition cube_r455 = leftSygomaticarch.addOrReplaceChild("cube_r455", CubeListBuilder.create().texOffs(136, 19).addBox(-1.0F, -3.0F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.9389F, -2.7613F, -4.8275F, -0.1665F, -0.074F, -0.5192F));

		PartDefinition rightSygomaticarch = head.addOrReplaceChild("rightSygomaticarch", CubeListBuilder.create(), PartPose.offset(-2.9479F, 6.8548F, 0.3631F));

		PartDefinition cube_r456 = rightSygomaticarch.addOrReplaceChild("cube_r456", CubeListBuilder.create().texOffs(137, 41).mirror().addBox(0.0F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.8743F, 1.815F, -7.9243F, 2.0449F, -0.5141F, -0.2131F));

		PartDefinition cube_r457 = rightSygomaticarch.addOrReplaceChild("cube_r457", CubeListBuilder.create().texOffs(17, 137).mirror().addBox(-0.7F, -0.1267F, -0.4994F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(1.9916F, 1.8256F, -7.8592F, 2.2165F, -0.8492F, -0.4807F));

		PartDefinition cube_r458 = rightSygomaticarch.addOrReplaceChild("cube_r458", CubeListBuilder.create().texOffs(144, 115).mirror().addBox(-0.5F, -0.5662F, -0.7028F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(2.3979F, 1.5435F, -7.7326F, 1.9809F, 0.0524F, 0.0F));

		PartDefinition cube_r459 = rightSygomaticarch.addOrReplaceChild("cube_r459", CubeListBuilder.create().texOffs(144, 137).mirror().addBox(-0.5F, -0.6706F, -0.5057F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(1.7916F, 1.8256F, -7.8592F, 1.85F, -0.0785F, 0.0F));

		PartDefinition cube_r460 = rightSygomaticarch.addOrReplaceChild("cube_r460", CubeListBuilder.create().texOffs(144, 118).mirror().addBox(-0.5F, -0.8711F, -0.7727F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(2.3979F, 1.5435F, -7.7326F, 1.8064F, 0.0524F, 0.0F));

		PartDefinition cube_r461 = rightSygomaticarch.addOrReplaceChild("cube_r461", CubeListBuilder.create().texOffs(146, 63).mirror().addBox(0.3F, -0.5F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false)
				.texOffs(146, 8).mirror().addBox(0.0F, -0.5F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(1.3286F, 2.8923F, -8.8879F, 1.5073F, -0.6012F, -1.5348F));

		PartDefinition cube_r462 = rightSygomaticarch.addOrReplaceChild("cube_r462", CubeListBuilder.create().texOffs(146, 5).mirror().addBox(-0.55F, -0.5F, -0.575F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(1.9931F, 2.9068F, -8.9433F, 1.0308F, -0.2854F, -0.5151F));

		PartDefinition cube_r463 = rightSygomaticarch.addOrReplaceChild("cube_r463", CubeListBuilder.create().texOffs(7, 131).mirror().addBox(-0.5F, -0.7417F, -2.5098F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(2.3979F, 1.5435F, -7.7326F, 0.9687F, 0.0524F, 0.0F));

		PartDefinition cube_r464 = rightSygomaticarch.addOrReplaceChild("cube_r464", CubeListBuilder.create().texOffs(100, 70).mirror().addBox(-0.2F, -1.5F, -2.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(2.1258F, 2.0207F, -4.4344F, -0.3464F, -0.581F, -0.7906F));

		PartDefinition cube_r465 = rightSygomaticarch.addOrReplaceChild("cube_r465", CubeListBuilder.create().texOffs(90, 65).mirror().addBox(0.0F, -1.0F, -2.5F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(1.9479F, 0.3225F, -6.6716F, -2.7363F, -0.5882F, 0.9261F));

		PartDefinition cube_r466 = rightSygomaticarch.addOrReplaceChild("cube_r466", CubeListBuilder.create().texOffs(125, 53).mirror().addBox(0.0F, -0.5F, -1.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(1.9479F, 0.9727F, -7.4222F, 1.9808F, -0.6043F, 0.9178F));

		PartDefinition cube_r467 = rightSygomaticarch.addOrReplaceChild("cube_r467", CubeListBuilder.create().texOffs(20, 101).mirror().addBox(0.0F, -3.0F, -0.1F, 1.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(2.4479F, 2.1767F, -5.5216F, -0.5243F, -0.3132F, -0.0156F));

		PartDefinition cube_r468 = rightSygomaticarch.addOrReplaceChild("cube_r468", CubeListBuilder.create().texOffs(27, 143).mirror().addBox(-0.5F, -1.0F, -0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(2.752F, 3.6314F, -4.7672F, -0.0443F, -0.3132F, -0.0156F));

		PartDefinition cube_r469 = rightSygomaticarch.addOrReplaceChild("cube_r469", CubeListBuilder.create().texOffs(82, 128).mirror().addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(2.4502F, 4.7159F, -4.4004F, -0.5243F, -0.3132F, -0.0156F));

		PartDefinition cube_r470 = rightSygomaticarch.addOrReplaceChild("cube_r470", CubeListBuilder.create().texOffs(96, 128).mirror().addBox(-0.5F, -0.3F, -0.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(30, 132).mirror().addBox(-0.5F, 0.1F, -0.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(2.6406F, 5.0059F, -4.9745F, -0.6552F, -0.3132F, -0.0156F));

		PartDefinition cube_r471 = rightSygomaticarch.addOrReplaceChild("cube_r471", CubeListBuilder.create().texOffs(57, 146).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(2.3865F, 6.5496F, -4.1151F, -1.5977F, -0.3132F, -0.0156F));

		PartDefinition cube_r472 = rightSygomaticarch.addOrReplaceChild("cube_r472", CubeListBuilder.create().texOffs(62, 146).mirror().addBox(-0.5F, -1.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(2.5625F, 6.3912F, -4.6664F, -0.6552F, -0.3132F, -0.0156F));

		PartDefinition cube_r473 = rightSygomaticarch.addOrReplaceChild("cube_r473", CubeListBuilder.create().texOffs(146, 20).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(2.5625F, 6.3912F, -4.6664F, -0.2625F, -0.3132F, -0.0156F));

		PartDefinition cube_r474 = rightSygomaticarch.addOrReplaceChild("cube_r474", CubeListBuilder.create().texOffs(144, 14).mirror().addBox(-0.5F, -0.2F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false)
				.texOffs(91, 103).mirror().addBox(-0.5F, -0.8F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(2.8406F, 5.0059F, -4.9745F, -0.6552F, -0.3132F, -0.0156F));

		PartDefinition cube_r475 = rightSygomaticarch.addOrReplaceChild("cube_r475", CubeListBuilder.create().texOffs(136, 35).mirror().addBox(-2.8939F, -0.1118F, -0.7897F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-1.3009F, 0.8182F, -2.5671F, -0.1059F, 0.8675F, -1.7021F));

		PartDefinition cube_r476 = rightSygomaticarch.addOrReplaceChild("cube_r476", CubeListBuilder.create().texOffs(136, 28).mirror().addBox(-3.0213F, -0.8756F, -0.7897F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-1.3009F, 0.8182F, -2.5671F, -0.3011F, 0.832F, -1.9614F));

		PartDefinition cube_r477 = rightSygomaticarch.addOrReplaceChild("cube_r477", CubeListBuilder.create().texOffs(10, 144).mirror().addBox(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.8001F, 1.5595F, -2.9081F, 1.0427F, -0.0068F, -0.6682F));

		PartDefinition cube_r478 = rightSygomaticarch.addOrReplaceChild("cube_r478", CubeListBuilder.create().texOffs(5, 144).mirror().addBox(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.8001F, 1.5595F, -2.9081F, 0.6769F, 0.8679F, -1.4317F));

		PartDefinition cube_r479 = rightSygomaticarch.addOrReplaceChild("cube_r479", CubeListBuilder.create().texOffs(137, 47).mirror().addBox(-1.2591F, -0.4735F, -0.7897F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.3009F, 0.8182F, -2.5671F, 0.1009F, 0.8679F, -1.4317F));

		PartDefinition cube_r480 = rightSygomaticarch.addOrReplaceChild("cube_r480", CubeListBuilder.create().texOffs(125, 66).mirror().addBox(-2.0F, 0.0F, -1.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.3888F, -0.2119F, -3.3167F, 1.245F, 0.4672F, -1.7465F));

		PartDefinition cube_r481 = rightSygomaticarch.addOrReplaceChild("cube_r481", CubeListBuilder.create().texOffs(44, 137).mirror().addBox(0.4129F, -0.827F, -0.6451F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.3009F, 0.8182F, -2.5671F, 0.5468F, 0.4672F, -1.7465F));

		PartDefinition cube_r482 = rightSygomaticarch.addOrReplaceChild("cube_r482", CubeListBuilder.create().texOffs(141, 143).mirror().addBox(-1.8F, -1.2F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(53, 136).mirror().addBox(-0.2F, -2.1F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-1.4896F, -5.3437F, -0.1815F, 1.9347F, 0.8581F, 1.7957F));

		PartDefinition cube_r483 = rightSygomaticarch.addOrReplaceChild("cube_r483", CubeListBuilder.create().texOffs(39, 131).mirror().addBox(-1.0F, -1.075F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.6316F, -4.6902F, -0.9261F, 1.9178F, 0.8172F, 1.773F));

		PartDefinition cube_r484 = rightSygomaticarch.addOrReplaceChild("cube_r484", CubeListBuilder.create().texOffs(127, 30).mirror().addBox(-3.0F, 1.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false)
				.texOffs(101, 58).mirror().addBox(-5.0F, 0.0F, 0.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-2.6134F, -2.4106F, -3.4039F, 1.8261F, 0.3995F, 1.6164F));

		PartDefinition cube_r485 = rightSygomaticarch.addOrReplaceChild("cube_r485", CubeListBuilder.create().texOffs(27, 101).mirror().addBox(-5.0F, 0.0F, -1.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.1308F, -2.7328F, -4.2183F, 2.6552F, 0.3995F, 1.6164F));

		PartDefinition cube_r486 = rightSygomaticarch.addOrReplaceChild("cube_r486", CubeListBuilder.create().texOffs(98, 21).mirror().addBox(-5.0F, 0.0F, -1.0F, 5.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.1308F, -2.7328F, -4.2183F, -2.9473F, 0.3995F, 1.6164F));

		PartDefinition cube_r487 = rightSygomaticarch.addOrReplaceChild("cube_r487", CubeListBuilder.create().texOffs(145, 11).mirror().addBox(-1.0F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.5847F, -1.8493F, -4.6321F, -0.3704F, 1.1899F, -2.024F));

		PartDefinition cube_r488 = rightSygomaticarch.addOrReplaceChild("cube_r488", CubeListBuilder.create().texOffs(35, 145).mirror().addBox(-0.5F, -0.5F, -0.575F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.9342F, -1.43F, -3.2514F, 0.0764F, 0.205F, -0.1251F));

		PartDefinition cube_r489 = rightSygomaticarch.addOrReplaceChild("cube_r489", CubeListBuilder.create().texOffs(52, 145).mirror().addBox(-0.5F, -0.5F, -0.775F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-1.7834F, -1.1817F, -2.6808F, -0.3163F, 0.205F, -0.1251F));

		PartDefinition cube_r490 = rightSygomaticarch.addOrReplaceChild("cube_r490", CubeListBuilder.create().texOffs(145, 31).mirror().addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.6473F, -1.7001F, -1.7202F, 0.4691F, 0.205F, -0.1251F));

		PartDefinition cube_r491 = rightSygomaticarch.addOrReplaceChild("cube_r491", CubeListBuilder.create().texOffs(145, 24).mirror().addBox(0.0F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.6394F, -2.4086F, -3.4207F, 1.2081F, 0.2166F, -0.1384F));

		PartDefinition cube_r492 = rightSygomaticarch.addOrReplaceChild("cube_r492", CubeListBuilder.create().texOffs(144, 140).mirror().addBox(-1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.0773F, -1.7963F, -4.5648F, 0.9588F, 0.9234F, -0.5674F));

		PartDefinition cube_r493 = rightSygomaticarch.addOrReplaceChild("cube_r493", CubeListBuilder.create().texOffs(144, 44).mirror().addBox(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.9656F, -0.8031F, -4.5297F, 0.5631F, 0.0351F, -1.6828F));

		PartDefinition cube_r494 = rightSygomaticarch.addOrReplaceChild("cube_r494", CubeListBuilder.create().texOffs(144, 2).mirror().addBox(0.0F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-1.473F, -0.8561F, -4.597F, -0.1351F, 0.0351F, -1.6828F));

		PartDefinition cube_r495 = rightSygomaticarch.addOrReplaceChild("cube_r495", CubeListBuilder.create().texOffs(137, 78).mirror().addBox(0.4129F, -0.2189F, -1.0258F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.3009F, 0.8182F, -2.5671F, -0.1513F, 0.4672F, -1.7465F));

		PartDefinition cube_r496 = rightSygomaticarch.addOrReplaceChild("cube_r496", CubeListBuilder.create().texOffs(137, 44).mirror().addBox(-1.226F, -0.2189F, -0.7897F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-1.3009F, 0.8182F, -2.5671F, -0.2063F, 0.8539F, -1.8344F));

		PartDefinition cube_r497 = rightSygomaticarch.addOrReplaceChild("cube_r497", CubeListBuilder.create().texOffs(134, 67).mirror().addBox(-1.7657F, -1.1563F, -0.6626F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(0.1559F, 0.3827F, -3.8999F, -0.5507F, 0.9064F, -1.9339F));

		PartDefinition cube_r498 = rightSygomaticarch.addOrReplaceChild("cube_r498", CubeListBuilder.create().texOffs(144, 17).mirror().addBox(-1.2483F, -1.2602F, -0.6626F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1559F, 0.3827F, -3.8999F, -0.9887F, 0.2984F, -2.6512F));

		PartDefinition cube_r499 = rightSygomaticarch.addOrReplaceChild("cube_r499", CubeListBuilder.create().texOffs(131, 11).mirror().addBox(-2.1008F, 0.0991F, -0.928F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1559F, 0.3827F, -3.8999F, -0.1947F, -0.1537F, -2.9647F));

		PartDefinition cube_r500 = rightSygomaticarch.addOrReplaceChild("cube_r500", CubeListBuilder.create().texOffs(129, 0).mirror().addBox(-2.1008F, -1.3F, -0.6173F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1559F, 0.3827F, -3.8999F, -0.9416F, -0.1468F, -2.9301F));

		PartDefinition cube_r501 = rightSygomaticarch.addOrReplaceChild("cube_r501", CubeListBuilder.create().texOffs(60, 102).mirror().addBox(-0.5F, 0.0F, -3.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.657F, -3.6095F, 2.0904F, -1.5586F, -0.2559F, -0.0599F));

		PartDefinition cube_r502 = rightSygomaticarch.addOrReplaceChild("cube_r502", CubeListBuilder.create().texOffs(102, 24).mirror().addBox(-0.9F, -2.0F, -3.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(2.6483F, -2.2403F, 0.949F, -0.7033F, -0.2855F, -0.1659F));

		PartDefinition cube_r503 = rightSygomaticarch.addOrReplaceChild("cube_r503", CubeListBuilder.create().texOffs(116, 4).mirror().addBox(-0.9081F, -3.4903F, -0.527F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.8578F, -0.0739F, -1.7122F, -0.7319F, 0.0362F, -0.0215F));

		PartDefinition cube_r504 = rightSygomaticarch.addOrReplaceChild("cube_r504", CubeListBuilder.create().texOffs(76, 0).mirror().addBox(-1.0381F, -3.4903F, -4.1575F, 1.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.8578F, -0.0739F, -1.7122F, -0.7584F, -0.2411F, 0.2335F));

		PartDefinition cube_r505 = rightSygomaticarch.addOrReplaceChild("cube_r505", CubeListBuilder.create().texOffs(142, 126).mirror().addBox(-0.9764F, 0.431F, -0.3394F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(1.8578F, -0.0739F, -1.7122F, -0.5566F, -0.0513F, -0.1189F));

		PartDefinition cube_r506 = rightSygomaticarch.addOrReplaceChild("cube_r506", CubeListBuilder.create().texOffs(34, 121).mirror().addBox(-1.0739F, -3.1091F, 0.455F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.8578F, -0.0739F, -1.7122F, -0.8187F, 0.0443F, -0.0295F));

		PartDefinition cube_r507 = rightSygomaticarch.addOrReplaceChild("cube_r507", CubeListBuilder.create().texOffs(120, 36).mirror().addBox(-0.5F, -1.5F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.4481F, 1.5425F, -1.4217F, -0.9066F, -0.017F, -0.092F));

		PartDefinition cube_r508 = rightSygomaticarch.addOrReplaceChild("cube_r508", CubeListBuilder.create().texOffs(123, 48).mirror().addBox(-0.9764F, 0.0578F, -0.4773F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.8578F, -0.0739F, -1.7122F, -0.9057F, -0.0513F, -0.1189F));

		PartDefinition cube_r509 = rightSygomaticarch.addOrReplaceChild("cube_r509", CubeListBuilder.create().texOffs(61, 16).mirror().addBox(-4.825F, -0.2F, -0.2F, 5.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.3712F, -7.9183F, -4.6462F, -2.88F, 1.2339F, -2.8048F));

		PartDefinition cube_r510 = rightSygomaticarch.addOrReplaceChild("cube_r510", CubeListBuilder.create().texOffs(112, 117).mirror().addBox(-3.2922F, -0.3802F, -1.1877F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.3712F, -7.9183F, -4.6462F, -3.0484F, 0.0553F, -2.9247F));

		PartDefinition cube_r511 = rightSygomaticarch.addOrReplaceChild("cube_r511", CubeListBuilder.create().texOffs(116, 66).mirror().addBox(-3.2922F, -0.3802F, -1.1877F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.3712F, -7.9183F, -4.6462F, -3.0484F, 0.0553F, 3.1404F));

		PartDefinition cube_r512 = rightSygomaticarch.addOrReplaceChild("cube_r512", CubeListBuilder.create().texOffs(122, 76).mirror().addBox(-1.825F, -0.2F, -0.2F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.3712F, -7.9183F, -4.6462F, 2.4921F, 1.1583F, 2.2918F));

		PartDefinition cube_r513 = rightSygomaticarch.addOrReplaceChild("cube_r513", CubeListBuilder.create().texOffs(111, 26).mirror().addBox(-2.825F, -0.2F, -0.2F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.3712F, -7.9183F, -4.6462F, -2.88F, 1.2339F, -3.0229F));

		PartDefinition cube_r514 = rightSygomaticarch.addOrReplaceChild("cube_r514", CubeListBuilder.create().texOffs(59, 26).mirror().addBox(-0.225F, -0.2F, -0.2F, 5.0F, 1.0F, 4.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-2.3659F, -7.5198F, -3.0267F, -0.1073F, 0.0865F, -0.3563F));

		PartDefinition cube_r515 = rightSygomaticarch.addOrReplaceChild("cube_r515", CubeListBuilder.create().texOffs(59, 20).mirror().addBox(-0.225F, -0.2F, -0.2F, 5.0F, 1.0F, 4.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-2.3659F, -7.5198F, -3.0267F, -0.0861F, 0.1077F, -0.1381F));

		PartDefinition cube_r516 = rightSygomaticarch.addOrReplaceChild("cube_r516", CubeListBuilder.create().texOffs(89, 136).mirror().addBox(-1.825F, -0.2F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.1547F, -8.3088F, -3.653F, 0.1868F, 0.0315F, -0.3422F));

		PartDefinition cube_r517 = rightSygomaticarch.addOrReplaceChild("cube_r517", CubeListBuilder.create().texOffs(127, 39).mirror().addBox(-2.825F, -0.2F, -0.2F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.0431F, -8.129F, -4.1902F, 0.2045F, 0.4169F, -0.2644F));

		PartDefinition cube_r518 = rightSygomaticarch.addOrReplaceChild("cube_r518", CubeListBuilder.create().texOffs(127, 36).mirror().addBox(-2.825F, -0.2F, -0.2F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.3712F, -7.9183F, -4.6462F, 0.2396F, 0.6724F, -0.1972F));

		PartDefinition cube_r519 = rightSygomaticarch.addOrReplaceChild("cube_r519", CubeListBuilder.create().texOffs(89, 77).mirror().addBox(-2.825F, -0.2F, -0.2F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.3712F, -7.9183F, -4.6462F, -0.1095F, 0.6724F, -0.1972F));

		PartDefinition cube_r520 = rightSygomaticarch.addOrReplaceChild("cube_r520", CubeListBuilder.create().texOffs(139, 93).mirror().addBox(0.0F, -2.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.7908F, -3.0196F, -5.8071F, -1.1488F, -1.4279F, 2.0155F));

		PartDefinition cube_r521 = rightSygomaticarch.addOrReplaceChild("cube_r521", CubeListBuilder.create().texOffs(107, 11).mirror().addBox(-0.025F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.378F, -2.12F, -5.9495F, -0.0143F, -1.4279F, 2.0155F));

		PartDefinition cube_r522 = rightSygomaticarch.addOrReplaceChild("cube_r522", CubeListBuilder.create().texOffs(28, 69).mirror().addBox(-1.0F, 0.1F, 0.0F, 1.0F, 3.0F, 5.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(2.9389F, -6.4218F, -5.1979F, -0.1038F, -0.0136F, -0.1302F));

		PartDefinition cube_r523 = rightSygomaticarch.addOrReplaceChild("cube_r523", CubeListBuilder.create().texOffs(0, 69).mirror().addBox(-1.0F, -2.3F, 0.0F, 1.0F, 3.0F, 5.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(2.9389F, -6.4218F, -5.1979F, -0.0832F, -0.0637F, -0.6518F));

		PartDefinition cube_r524 = rightSygomaticarch.addOrReplaceChild("cube_r524", CubeListBuilder.create().texOffs(139, 110).mirror().addBox(-0.8114F, -1.5F, -0.5982F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.82F, -1.3734F, -5.2329F, -0.002F, -0.154F, 1.6488F));

		PartDefinition cube_r525 = rightSygomaticarch.addOrReplaceChild("cube_r525", CubeListBuilder.create().texOffs(136, 38).mirror().addBox(0.0F, -1.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.4672F, -1.4936F, -6.1827F, -0.1499F, -0.1933F, 0.2549F));

		PartDefinition cube_r526 = rightSygomaticarch.addOrReplaceChild("cube_r526", CubeListBuilder.create().texOffs(143, 27).mirror().addBox(-1.0F, -2.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.7051F, -0.5422F, -6.3782F, -0.3314F, 0.1968F, 1.3258F));

		PartDefinition cube_r527 = rightSygomaticarch.addOrReplaceChild("cube_r527", CubeListBuilder.create().texOffs(127, 15).mirror().addBox(-1.0F, -0.25F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(2.295F, -0.9796F, -5.7922F, -0.4505F, 0.6933F, 1.0026F));

		PartDefinition cube_r528 = rightSygomaticarch.addOrReplaceChild("cube_r528", CubeListBuilder.create().texOffs(139, 106).mirror().addBox(-1.0F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(2.295F, -0.9796F, -5.7922F, -0.0028F, 0.8059F, 1.6465F));

		PartDefinition cube_r529 = rightSygomaticarch.addOrReplaceChild("cube_r529", CubeListBuilder.create().texOffs(136, 19).mirror().addBox(0.0F, -3.0F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.9389F, -2.7613F, -4.8275F, -0.1665F, 0.074F, 0.5192F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.3965F, 1.5867F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r530 = jaw.addOrReplaceChild("cube_r530", CubeListBuilder.create().texOffs(96, 99).mirror().addBox(-0.7967F, -0.1023F, -0.4177F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.014F)).mirror(false), PartPose.offsetAndRotation(-2.3666F, 1.8074F, 1.3365F, -0.5102F, 0.0026F, -0.2434F));

		PartDefinition cube_r531 = jaw.addOrReplaceChild("cube_r531", CubeListBuilder.create().texOffs(123, 99).mirror().addBox(-0.7967F, 1.211F, 0.2783F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(-2.3666F, 1.8074F, 1.3365F, -0.2484F, 0.0026F, -0.2434F));

		PartDefinition cube_r532 = jaw.addOrReplaceChild("cube_r532", CubeListBuilder.create().texOffs(18, 118).mirror().addBox(-0.475F, -2.0F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.008F)).mirror(false), PartPose.offsetAndRotation(-1.8145F, 5.831F, 1.6386F, -0.2008F, -0.0097F, -0.1132F));

		PartDefinition cube_r533 = jaw.addOrReplaceChild("cube_r533", CubeListBuilder.create().texOffs(84, 122).mirror().addBox(-0.5F, -0.1F, 0.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.4324F, 11.3904F, -1.8432F, 1.9226F, 0.051F, -0.1714F));

		PartDefinition cube_r534 = jaw.addOrReplaceChild("cube_r534", CubeListBuilder.create().texOffs(145, 75).mirror().addBox(-0.9502F, -2.8127F, 1.7201F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)).mirror(false)
				.texOffs(20, 146).mirror().addBox(-0.9502F, -2.0127F, 1.7201F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F)).mirror(false), PartPose.offsetAndRotation(-0.4907F, 8.1654F, -1.0256F, -2.8508F, 0.051F, -0.1714F));

		PartDefinition cube_r535 = jaw.addOrReplaceChild("cube_r535", CubeListBuilder.create().texOffs(80, 145).mirror().addBox(-0.9502F, 0.2757F, 2.2031F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.012F)).mirror(false), PartPose.offsetAndRotation(-0.4907F, 8.1654F, -1.0256F, -1.9782F, 0.051F, -0.1714F));

		PartDefinition cube_r536 = jaw.addOrReplaceChild("cube_r536", CubeListBuilder.create().texOffs(0, 146).mirror().addBox(-1.0675F, 0.2844F, 2.8731F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4907F, 8.1654F, -1.0256F, -1.9714F, 0.0142F, -0.2F));

		PartDefinition cube_r537 = jaw.addOrReplaceChild("cube_r537", CubeListBuilder.create().texOffs(119, 129).mirror().addBox(-0.9502F, -0.1562F, -3.5098F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.008F)).mirror(false), PartPose.offsetAndRotation(-0.4907F, 8.1654F, -1.0256F, 0.6835F, 0.051F, -0.1714F));

		PartDefinition cube_r538 = jaw.addOrReplaceChild("cube_r538", CubeListBuilder.create().texOffs(107, 5).mirror().addBox(-0.9502F, -0.5303F, -1.5062F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.004F)).mirror(false)
				.texOffs(100, 111).mirror().addBox(-0.9502F, -1.5303F, -1.6062F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4907F, 8.1654F, -1.0256F, 0.5351F, 0.051F, -0.1714F));

		PartDefinition cube_r539 = jaw.addOrReplaceChild("cube_r539", CubeListBuilder.create().texOffs(18, 124).mirror().addBox(-0.7967F, -1.7489F, -2.904F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.008F)).mirror(false), PartPose.offsetAndRotation(-2.3666F, 1.8074F, 1.3365F, 0.9559F, 0.0026F, -0.2434F));

		PartDefinition cube_r540 = jaw.addOrReplaceChild("cube_r540", CubeListBuilder.create().texOffs(94, 139).mirror().addBox(-0.8514F, -2.4595F, -3.3147F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(-2.3666F, 1.8074F, 1.3365F, 0.565F, -0.0332F, -0.2376F));

		PartDefinition cube_r541 = jaw.addOrReplaceChild("cube_r541", CubeListBuilder.create().texOffs(89, 112).mirror().addBox(-0.7967F, -0.6431F, -2.5497F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.3666F, 1.8074F, 1.3365F, 0.0134F, 0.0026F, -0.2434F));

		PartDefinition cube_r542 = jaw.addOrReplaceChild("cube_r542", CubeListBuilder.create().texOffs(9, 113).mirror().addBox(-0.7967F, 0.2804F, -3.5405F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-2.3666F, 1.8074F, 1.3365F, -0.3793F, 0.0026F, -0.2434F));

		PartDefinition cube_r543 = jaw.addOrReplaceChild("cube_r543", CubeListBuilder.create().texOffs(121, 124).mirror().addBox(-0.7967F, -2.0938F, -2.6475F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-2.3666F, 1.8074F, 1.3365F, 1.0606F, 0.0026F, -0.2434F));

		PartDefinition cube_r544 = jaw.addOrReplaceChild("cube_r544", CubeListBuilder.create().texOffs(118, 70).mirror().addBox(-1.828F, -3.9421F, -1.3034F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false)
				.texOffs(9, 122).mirror().addBox(-1.728F, -3.9421F, -2.1034F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(-2.3666F, 1.8074F, 1.3365F, -0.9814F, 0.0026F, -0.2434F));

		PartDefinition cube_r545 = jaw.addOrReplaceChild("cube_r545", CubeListBuilder.create().texOffs(118, 110).mirror().addBox(-0.828F, -1.3367F, 1.611F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(-2.3666F, 1.8074F, 1.3365F, -0.1524F, 0.0026F, -0.2434F));

		PartDefinition cube_r546 = jaw.addOrReplaceChild("cube_r546", CubeListBuilder.create().texOffs(107, 91).mirror().addBox(-0.828F, -1.7197F, -3.1654F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(102, 37).mirror().addBox(-0.828F, -2.2197F, -2.4654F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-2.3666F, 1.8074F, 1.3365F, -2.2991F, 0.0026F, -0.2434F));

		PartDefinition cube_r547 = jaw.addOrReplaceChild("cube_r547", CubeListBuilder.create().texOffs(48, 122).mirror().addBox(-0.5F, -0.1F, 0.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(55, 122).mirror().addBox(-0.5F, -0.1F, 1.3F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.4673F, 10.3473F, 0.9694F, 2.2717F, 0.051F, -0.1714F));

		PartDefinition cube_r548 = jaw.addOrReplaceChild("cube_r548", CubeListBuilder.create().texOffs(51, 102).mirror().addBox(-0.5F, -0.1F, 0.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(-1.2822F, 8.421F, 3.2592F, 2.4026F, 0.051F, -0.1714F));

		PartDefinition cube_r549 = jaw.addOrReplaceChild("cube_r549", CubeListBuilder.create().texOffs(109, 31).mirror().addBox(-0.5F, -0.1F, 0.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.5589F, 6.2184F, 5.2772F, 2.708F, 0.051F, -0.1714F));

		PartDefinition cube_r550 = jaw.addOrReplaceChild("cube_r550", CubeListBuilder.create().texOffs(77, 136).mirror().addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-3.5495F, 0.4401F, 5.0029F, -1.156F, 0.0026F, -0.2434F));

		PartDefinition cube_r551 = jaw.addOrReplaceChild("cube_r551", CubeListBuilder.create().texOffs(32, 127).mirror().addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-3.3279F, 1.3281F, 5.406F, 0.0221F, 0.0026F, -0.2434F));

		PartDefinition cube_r552 = jaw.addOrReplaceChild("cube_r552", CubeListBuilder.create().texOffs(84, 136).mirror().addBox(0.0F, 0.0F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-3.5753F, 4.4799F, 5.475F, -0.2266F, -0.0788F, -0.5832F));

		PartDefinition cube_r553 = jaw.addOrReplaceChild("cube_r553", CubeListBuilder.create().texOffs(120, 22).mirror().addBox(-1.928F, -3.9421F, -2.4034F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.3666F, 1.8074F, 1.3365F, -1.131F, 0.4059F, -0.9377F));

		PartDefinition cube_r554 = jaw.addOrReplaceChild("cube_r554", CubeListBuilder.create().texOffs(109, 0).mirror().addBox(-1.0F, -0.3F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-3.7413F, -0.7074F, 1.3401F, -0.4919F, -0.1017F, -0.4354F));

		PartDefinition cube_r555 = jaw.addOrReplaceChild("cube_r555", CubeListBuilder.create().texOffs(131, 24).mirror().addBox(-1.0F, 0.0F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-3.2968F, -0.6849F, 2.4087F, -0.7489F, -0.006F, -0.5248F));

		PartDefinition cube_r556 = jaw.addOrReplaceChild("cube_r556", CubeListBuilder.create().texOffs(49, 109).mirror().addBox(-0.9502F, -1.2303F, -0.1062F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.5905F, 7.3515F, -0.2333F, 0.7969F, 0.051F, -0.1714F));

		PartDefinition cube_r557 = jaw.addOrReplaceChild("cube_r557", CubeListBuilder.create().texOffs(82, 132).mirror().addBox(-0.5167F, -0.2366F, -1.7019F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.5593F, 11.0664F, -4.2624F, -3.1023F, -0.0333F, 3.1265F));

		PartDefinition cube_r558 = jaw.addOrReplaceChild("cube_r558", CubeListBuilder.create().texOffs(0, 128).mirror().addBox(-0.5167F, -0.6366F, -1.7019F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.5593F, 11.0664F, -4.2624F, 2.8349F, -0.0668F, 3.0931F));

		PartDefinition cube_r559 = jaw.addOrReplaceChild("cube_r559", CubeListBuilder.create().texOffs(146, 66).mirror().addBox(-0.5167F, -0.2419F, -0.325F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.5593F, 11.0664F, -4.2624F, -2.8849F, -0.0763F, 3.1147F));

		PartDefinition cube_r560 = jaw.addOrReplaceChild("cube_r560", CubeListBuilder.create().texOffs(143, 134).mirror().addBox(-0.5167F, -1.1316F, -0.1465F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.5593F, 11.0664F, -4.2624F, 2.0632F, -0.0763F, 3.1147F));

		PartDefinition cube_r561 = jaw.addOrReplaceChild("cube_r561", CubeListBuilder.create().texOffs(15, 144).mirror().addBox(-0.5167F, -0.6366F, -0.1019F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.5593F, 11.0664F, -4.2624F, 3.0056F, -0.0763F, 3.1147F));

		PartDefinition cube_r562 = jaw.addOrReplaceChild("cube_r562", CubeListBuilder.create().texOffs(102, 77).mirror().addBox(0.0F, -0.1F, 0.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(-1.7742F, 8.5061F, 3.2847F, 2.7369F, 0.6859F, 0.7499F));

		PartDefinition cube_r563 = jaw.addOrReplaceChild("cube_r563", CubeListBuilder.create().texOffs(121, 42).mirror().addBox(0.0F, -1.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.008F)).mirror(false), PartPose.offsetAndRotation(-2.1738F, 6.858F, 1.4346F, -0.1411F, 0.2681F, 0.7311F));

		PartDefinition cube_r564 = jaw.addOrReplaceChild("cube_r564", CubeListBuilder.create().texOffs(102, 37).addBox(-0.172F, -2.2197F, -2.4654F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.006F))
				.texOffs(107, 91).addBox(-0.172F, -1.7197F, -3.1654F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3666F, 1.8074F, 1.3365F, -2.2991F, -0.0026F, 0.2434F));

		PartDefinition cube_r565 = jaw.addOrReplaceChild("cube_r565", CubeListBuilder.create().texOffs(118, 110).addBox(-0.172F, -1.3367F, 1.611F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(2.3666F, 1.8074F, 1.3365F, -0.1524F, -0.0026F, 0.2434F));

		PartDefinition cube_r566 = jaw.addOrReplaceChild("cube_r566", CubeListBuilder.create().texOffs(84, 136).addBox(-1.0F, 0.0F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(3.5753F, 4.4799F, 5.475F, -0.2266F, 0.0788F, 0.5832F));

		PartDefinition cube_r567 = jaw.addOrReplaceChild("cube_r567", CubeListBuilder.create().texOffs(32, 127).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.3279F, 1.3281F, 5.406F, 0.0221F, -0.0026F, 0.2434F));

		PartDefinition cube_r568 = jaw.addOrReplaceChild("cube_r568", CubeListBuilder.create().texOffs(77, 136).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(3.5495F, 0.4401F, 5.0029F, -1.156F, -0.0026F, 0.2434F));

		PartDefinition cube_r569 = jaw.addOrReplaceChild("cube_r569", CubeListBuilder.create().texOffs(131, 24).addBox(0.0F, 0.0F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(3.2968F, -0.6849F, 2.4087F, -0.7489F, 0.006F, 0.5248F));

		PartDefinition cube_r570 = jaw.addOrReplaceChild("cube_r570", CubeListBuilder.create().texOffs(109, 0).addBox(-2.0F, -0.3F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(3.7413F, -0.7074F, 1.3401F, -0.4919F, 0.1017F, 0.4354F));

		PartDefinition cube_r571 = jaw.addOrReplaceChild("cube_r571", CubeListBuilder.create().texOffs(9, 122).addBox(-0.272F, -3.9421F, -2.1034F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.007F))
				.texOffs(118, 70).addBox(-0.172F, -3.9421F, -1.3034F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(2.3666F, 1.8074F, 1.3365F, -0.9814F, -0.0026F, 0.2434F));

		PartDefinition cube_r572 = jaw.addOrReplaceChild("cube_r572", CubeListBuilder.create().texOffs(120, 22).addBox(-0.072F, -3.9421F, -2.4034F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3666F, 1.8074F, 1.3365F, -1.131F, -0.4059F, 0.9377F));

		PartDefinition cube_r573 = jaw.addOrReplaceChild("cube_r573", CubeListBuilder.create().texOffs(121, 124).addBox(-0.2033F, -2.0938F, -2.6475F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(2.3666F, 1.8074F, 1.3365F, 1.0606F, -0.0026F, 0.2434F));

		PartDefinition cube_r574 = jaw.addOrReplaceChild("cube_r574", CubeListBuilder.create().texOffs(9, 113).addBox(-0.2033F, 0.2804F, -3.5405F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(2.3666F, 1.8074F, 1.3365F, -0.3793F, -0.0026F, 0.2434F));

		PartDefinition cube_r575 = jaw.addOrReplaceChild("cube_r575", CubeListBuilder.create().texOffs(89, 112).addBox(-0.2033F, -0.6431F, -2.5497F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3666F, 1.8074F, 1.3365F, 0.0134F, -0.0026F, 0.2434F));

		PartDefinition cube_r576 = jaw.addOrReplaceChild("cube_r576", CubeListBuilder.create().texOffs(94, 139).addBox(-0.1486F, -2.4595F, -3.3147F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(2.3666F, 1.8074F, 1.3365F, 0.565F, 0.0332F, 0.2376F));

		PartDefinition cube_r577 = jaw.addOrReplaceChild("cube_r577", CubeListBuilder.create().texOffs(18, 124).addBox(-0.2033F, -1.7489F, -2.904F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(2.3666F, 1.8074F, 1.3365F, 0.9559F, -0.0026F, 0.2434F));

		PartDefinition cube_r578 = jaw.addOrReplaceChild("cube_r578", CubeListBuilder.create().texOffs(49, 109).addBox(-0.0498F, -1.2303F, -0.1062F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5905F, 7.3515F, -0.2333F, 0.7969F, -0.051F, 0.1714F));

		PartDefinition cube_r579 = jaw.addOrReplaceChild("cube_r579", CubeListBuilder.create().texOffs(100, 111).addBox(-0.0498F, -1.5303F, -1.6062F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F))
				.texOffs(107, 5).addBox(-0.0498F, -0.5303F, -1.5062F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.4907F, 8.1654F, -1.0256F, 0.5351F, -0.051F, 0.1714F));

		PartDefinition cube_r580 = jaw.addOrReplaceChild("cube_r580", CubeListBuilder.create().texOffs(82, 132).addBox(-0.4833F, -0.2366F, -1.7019F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5593F, 11.0664F, -4.2624F, -3.1023F, 0.0333F, -3.1265F));

		PartDefinition cube_r581 = jaw.addOrReplaceChild("cube_r581", CubeListBuilder.create().texOffs(0, 128).addBox(-0.4833F, -0.6366F, -1.7019F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5593F, 11.0664F, -4.2624F, 2.8349F, 0.0668F, -3.0931F));

		PartDefinition cube_r582 = jaw.addOrReplaceChild("cube_r582", CubeListBuilder.create().texOffs(146, 66).addBox(-0.4833F, -0.2419F, -0.325F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.5593F, 11.0664F, -4.2624F, -2.8849F, 0.0763F, -3.1147F));

		PartDefinition cube_r583 = jaw.addOrReplaceChild("cube_r583", CubeListBuilder.create().texOffs(143, 134).addBox(-0.4833F, -1.1316F, -0.1465F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5593F, 11.0664F, -4.2624F, 2.0632F, 0.0763F, -3.1147F));

		PartDefinition cube_r584 = jaw.addOrReplaceChild("cube_r584", CubeListBuilder.create().texOffs(15, 144).addBox(-0.4833F, -0.6366F, -0.1019F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5593F, 11.0664F, -4.2624F, 3.0056F, 0.0763F, -3.1147F));

		PartDefinition cube_r585 = jaw.addOrReplaceChild("cube_r585", CubeListBuilder.create().texOffs(119, 129).addBox(-0.0498F, -0.1562F, -3.5098F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.4907F, 8.1654F, -1.0256F, 0.6835F, -0.051F, 0.1714F));

		PartDefinition cube_r586 = jaw.addOrReplaceChild("cube_r586", CubeListBuilder.create().texOffs(0, 146).addBox(0.0675F, 0.2844F, 2.8731F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4907F, 8.1654F, -1.0256F, -1.9714F, -0.0142F, 0.2F));

		PartDefinition cube_r587 = jaw.addOrReplaceChild("cube_r587", CubeListBuilder.create().texOffs(80, 145).addBox(-0.0498F, 0.2757F, 2.2031F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.012F)), PartPose.offsetAndRotation(0.4907F, 8.1654F, -1.0256F, -1.9782F, -0.051F, 0.1714F));

		PartDefinition cube_r588 = jaw.addOrReplaceChild("cube_r588", CubeListBuilder.create().texOffs(20, 146).addBox(-0.0498F, -2.0127F, 1.7201F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F))
				.texOffs(145, 75).addBox(-0.0498F, -2.8127F, 1.7201F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.4907F, 8.1654F, -1.0256F, -2.8508F, -0.051F, 0.1714F));

		PartDefinition cube_r589 = jaw.addOrReplaceChild("cube_r589", CubeListBuilder.create().texOffs(55, 122).addBox(-0.5F, -0.1F, 1.3F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.009F))
				.texOffs(48, 122).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4673F, 10.3473F, 0.9694F, 2.2717F, -0.051F, 0.1714F));

		PartDefinition cube_r590 = jaw.addOrReplaceChild("cube_r590", CubeListBuilder.create().texOffs(109, 31).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5589F, 6.2184F, 5.2772F, 2.708F, -0.051F, 0.1714F));

		PartDefinition cube_r591 = jaw.addOrReplaceChild("cube_r591", CubeListBuilder.create().texOffs(102, 77).addBox(-2.0F, -0.1F, 0.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(1.7742F, 8.5061F, 3.2847F, 2.7369F, -0.6859F, -0.7499F));

		PartDefinition cube_r592 = jaw.addOrReplaceChild("cube_r592", CubeListBuilder.create().texOffs(51, 102).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(1.2822F, 8.421F, 3.2592F, 2.4026F, -0.051F, 0.1714F));

		PartDefinition cube_r593 = jaw.addOrReplaceChild("cube_r593", CubeListBuilder.create().texOffs(84, 122).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.4324F, 11.3904F, -1.8432F, 1.9226F, -0.051F, 0.1714F));

		PartDefinition cube_r594 = jaw.addOrReplaceChild("cube_r594", CubeListBuilder.create().texOffs(121, 42).addBox(-2.0F, -1.0F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(2.1738F, 6.858F, 1.4346F, -0.1411F, -0.2681F, -0.7311F));

		PartDefinition cube_r595 = jaw.addOrReplaceChild("cube_r595", CubeListBuilder.create().texOffs(18, 118).addBox(-0.525F, -2.0F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(1.8145F, 5.831F, 1.6386F, -0.2008F, 0.0097F, 0.1132F));

		PartDefinition cube_r596 = jaw.addOrReplaceChild("cube_r596", CubeListBuilder.create().texOffs(123, 99).addBox(-0.2033F, 1.211F, 0.2783F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(2.3666F, 1.8074F, 1.3365F, -0.2484F, -0.0026F, 0.2434F));

		PartDefinition cube_r597 = jaw.addOrReplaceChild("cube_r597", CubeListBuilder.create().texOffs(96, 99).addBox(-0.2033F, -0.1023F, -0.4177F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.014F)), PartPose.offsetAndRotation(2.3666F, 1.8074F, 1.3365F, -0.5102F, -0.0026F, 0.2434F));

		PartDefinition bone2 = chest.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(6.8F, 4.0742F, -1.7752F, 0.7243F, 0.2438F, -0.0725F));

		PartDefinition cube_r598 = bone2.addOrReplaceChild("cube_r598", CubeListBuilder.create().texOffs(59, 32).addBox(-0.6837F, -6.1109F, -6.6669F, 1.0F, 2.0F, 6.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.5876F, -2.1347F, 0.5725F, 2.1571F, 0.1168F, -0.0856F));

		PartDefinition cube_r599 = bone2.addOrReplaceChild("cube_r599", CubeListBuilder.create().texOffs(130, 80).addBox(-0.6837F, -1.5718F, -8.9062F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F))
				.texOffs(18, 110).addBox(-0.6837F, -0.7586F, 3.0592F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.5876F, -2.1347F, 0.5725F, 1.5898F, 0.1168F, -0.0856F));

		PartDefinition cube_r600 = bone2.addOrReplaceChild("cube_r600", CubeListBuilder.create().texOffs(0, 123).addBox(-0.6837F, 2.64F, -7.6235F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.5876F, -2.1347F, 0.5725F, 0.979F, 0.1168F, -0.0856F));

		PartDefinition cube_r601 = bone2.addOrReplaceChild("cube_r601", CubeListBuilder.create().texOffs(120, 16).addBox(-1.0F, -2.0F, -0.7F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.3464F, -0.755F, -1.0274F, -0.9483F, -0.0687F, -0.1787F));

		PartDefinition cube_r602 = bone2.addOrReplaceChild("cube_r602", CubeListBuilder.create().texOffs(0, 142).addBox(-0.6641F, -2.4931F, -0.3287F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F))
				.texOffs(125, 104).addBox(-0.6641F, -0.4931F, -0.3287F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.5138F, -1.827F, -1.3497F, -0.9458F, 0.0334F, -0.3203F));

		PartDefinition cube_r603 = bone2.addOrReplaceChild("cube_r603", CubeListBuilder.create().texOffs(22, 142).addBox(-0.6641F, -2.1197F, 0.7385F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5138F, -1.827F, -1.3497F, -0.7276F, 0.0334F, -0.3203F));

		PartDefinition cube_r604 = bone2.addOrReplaceChild("cube_r604", CubeListBuilder.create().texOffs(111, 130).addBox(-0.6641F, -5.5975F, 0.8278F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.5138F, -1.827F, -1.3497F, -0.4658F, 0.0334F, -0.3203F));

		PartDefinition cube_r605 = bone2.addOrReplaceChild("cube_r605", CubeListBuilder.create().texOffs(77, 130).addBox(-0.6641F, -5.4988F, 1.2954F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.5138F, -1.827F, -1.3497F, -0.4222F, 0.0334F, -0.3203F));

		PartDefinition cube_r606 = bone2.addOrReplaceChild("cube_r606", CubeListBuilder.create().texOffs(125, 87).addBox(-0.6641F, 1.1937F, -0.0924F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.5138F, -1.827F, -1.3497F, -1.1203F, 0.0334F, -0.3203F));

		PartDefinition cube_r607 = bone2.addOrReplaceChild("cube_r607", CubeListBuilder.create().texOffs(125, 61).addBox(-0.6641F, 0.6692F, -4.5912F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.5138F, -1.827F, -1.3497F, 0.1887F, 0.0334F, -0.3203F));

		PartDefinition cube_r608 = bone2.addOrReplaceChild("cube_r608", CubeListBuilder.create().texOffs(0, 60).addBox(-0.6837F, 0.3091F, -5.7499F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.5876F, -2.1347F, 0.5725F, 0.1848F, 0.1168F, -0.0856F));

		PartDefinition cube_r609 = bone2.addOrReplaceChild("cube_r609", CubeListBuilder.create().texOffs(51, 52).addBox(-0.6837F, -3.0586F, -2.9421F, 1.0F, 4.0F, 6.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.5876F, -2.1347F, 0.5725F, 1.4938F, 0.1168F, -0.0856F));

		PartDefinition cube_r610 = bone2.addOrReplaceChild("cube_r610", CubeListBuilder.create().texOffs(87, 95).addBox(-0.6837F, 2.03F, 0.8189F, 1.0F, 4.0F, 3.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.5876F, -2.1347F, 0.5725F, 2.7679F, 0.1168F, -0.0856F));

		PartDefinition cube_r611 = bone2.addOrReplaceChild("cube_r611", CubeListBuilder.create().texOffs(105, 122).addBox(-0.6837F, 4.1718F, -5.5853F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.5876F, -2.1347F, 0.5725F, -2.4244F, 0.1168F, -0.0856F));

		PartDefinition cube_r612 = bone2.addOrReplaceChild("cube_r612", CubeListBuilder.create().texOffs(65, 72).addBox(-0.6837F, -2.674F, -8.2965F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5876F, -2.1347F, 0.5725F, -1.5081F, 0.1168F, -0.0856F));

		PartDefinition cube_r613 = bone2.addOrReplaceChild("cube_r613", CubeListBuilder.create().texOffs(42, 85).addBox(-0.4087F, -7.5765F, -4.3103F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.8876F, -2.1347F, 0.5725F, -0.7664F, 0.1168F, -0.0856F));

		PartDefinition cube_r614 = bone2.addOrReplaceChild("cube_r614", CubeListBuilder.create().texOffs(87, 0).addBox(-0.6837F, -5.7891F, 1.4063F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.5876F, -2.1347F, 0.5725F, 0.2808F, 0.1168F, -0.0856F));

		PartDefinition cube_r615 = bone2.addOrReplaceChild("cube_r615", CubeListBuilder.create().texOffs(36, 52).addBox(-0.6837F, -0.6949F, -1.9473F, 1.0F, 4.0F, 6.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.5876F, -2.1347F, 0.5725F, 1.328F, 0.1168F, -0.0856F));

		PartDefinition cube_r616 = bone2.addOrReplaceChild("cube_r616", CubeListBuilder.create().texOffs(15, 61).addBox(-0.6837F, -0.407F, -6.3438F, 1.0F, 4.0F, 5.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.5876F, -2.1347F, 0.5725F, 1.1535F, 0.1168F, -0.0856F));

		PartDefinition cube_r617 = bone2.addOrReplaceChild("cube_r617", CubeListBuilder.create().texOffs(127, 92).addBox(0.4839F, 0.4007F, -0.0187F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.096F, -1.6334F, -3.6018F, 0.0569F, -0.3065F, -2.0047F));

		PartDefinition cube_r618 = bone2.addOrReplaceChild("cube_r618", CubeListBuilder.create().texOffs(39, 128).addBox(-1.7223F, -0.0503F, -0.2096F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.096F, -1.6334F, -3.6018F, -0.2324F, -0.5742F, -1.4995F));

		PartDefinition cube_r619 = bone2.addOrReplaceChild("cube_r619", CubeListBuilder.create().texOffs(135, 60).addBox(-2.8557F, 0.5161F, 0.2092F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.096F, -1.6334F, -3.6018F, -0.6677F, -0.5988F, -0.846F));

		PartDefinition cube_r620 = bone2.addOrReplaceChild("cube_r620", CubeListBuilder.create().texOffs(37, 135).addBox(-1.5F, -0.5F, -1.3F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-2.2755F, 1.9247F, -5.5805F, -1.6868F, 0.1467F, 2.5156F));

		PartDefinition cube_r621 = bone2.addOrReplaceChild("cube_r621", CubeListBuilder.create().texOffs(133, 136).addBox(-1.8F, -0.5F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.968F, 1.2986F, -5.7168F, -1.548F, 0.1854F, -2.9716F));

		PartDefinition cube_r622 = bone2.addOrReplaceChild("cube_r622", CubeListBuilder.create().texOffs(114, 107).addBox(-2.1347F, -0.3365F, -1.2453F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-2.9701F, 1.0188F, -5.5533F, -1.4712F, 0.1583F, -2.5295F));

		PartDefinition cube_r623 = bone2.addOrReplaceChild("cube_r623", CubeListBuilder.create().texOffs(50, 82).addBox(-0.6837F, 2.7511F, -4.2139F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.5876F, -2.1347F, 0.5725F, -0.2864F, 0.1168F, -0.0856F));

		PartDefinition bone4 = chest.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.8F, 4.0742F, -1.7752F, 0.7243F, -0.2438F, 0.0725F));

		PartDefinition cube_r624 = bone4.addOrReplaceChild("cube_r624", CubeListBuilder.create().texOffs(59, 32).mirror().addBox(-0.3163F, -6.1109F, -6.6669F, 1.0F, 2.0F, 6.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.5876F, -2.1347F, 0.5725F, 2.1571F, -0.1168F, 0.0856F));

		PartDefinition cube_r625 = bone4.addOrReplaceChild("cube_r625", CubeListBuilder.create().texOffs(130, 80).mirror().addBox(-0.3163F, -1.5718F, -8.9062F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false)
				.texOffs(18, 110).mirror().addBox(-0.3163F, -0.7586F, 3.0592F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(0.5876F, -2.1347F, 0.5725F, 1.5898F, -0.1168F, 0.0856F));

		PartDefinition cube_r626 = bone4.addOrReplaceChild("cube_r626", CubeListBuilder.create().texOffs(0, 123).mirror().addBox(-0.3163F, 2.64F, -7.6235F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(0.5876F, -2.1347F, 0.5725F, 0.979F, -0.1168F, 0.0856F));

		PartDefinition cube_r627 = bone4.addOrReplaceChild("cube_r627", CubeListBuilder.create().texOffs(120, 16).mirror().addBox(-1.0F, -2.0F, -0.7F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(0.3464F, -0.755F, -1.0274F, -0.9483F, 0.0687F, 0.1787F));

		PartDefinition cube_r628 = bone4.addOrReplaceChild("cube_r628", CubeListBuilder.create().texOffs(0, 142).mirror().addBox(-0.3359F, -2.4931F, -0.3287F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false)
				.texOffs(125, 104).mirror().addBox(-0.3359F, -0.4931F, -0.3287F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.5138F, -1.827F, -1.3497F, -0.9458F, -0.0334F, 0.3203F));

		PartDefinition cube_r629 = bone4.addOrReplaceChild("cube_r629", CubeListBuilder.create().texOffs(22, 142).mirror().addBox(-0.3359F, -2.1197F, 0.7385F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.5138F, -1.827F, -1.3497F, -0.7276F, -0.0334F, 0.3203F));

		PartDefinition cube_r630 = bone4.addOrReplaceChild("cube_r630", CubeListBuilder.create().texOffs(111, 130).mirror().addBox(-0.3359F, -5.5975F, 0.8278F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.5138F, -1.827F, -1.3497F, -0.4658F, -0.0334F, 0.3203F));

		PartDefinition cube_r631 = bone4.addOrReplaceChild("cube_r631", CubeListBuilder.create().texOffs(77, 130).mirror().addBox(-0.3359F, -5.4988F, 1.2954F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.5138F, -1.827F, -1.3497F, -0.4222F, -0.0334F, 0.3203F));

		PartDefinition cube_r632 = bone4.addOrReplaceChild("cube_r632", CubeListBuilder.create().texOffs(125, 87).mirror().addBox(-0.3359F, 1.1937F, -0.0924F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.5138F, -1.827F, -1.3497F, -1.1203F, -0.0334F, 0.3203F));

		PartDefinition cube_r633 = bone4.addOrReplaceChild("cube_r633", CubeListBuilder.create().texOffs(125, 61).mirror().addBox(-0.3359F, 0.6692F, -4.5912F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.5138F, -1.827F, -1.3497F, 0.1887F, -0.0334F, 0.3203F));

		PartDefinition cube_r634 = bone4.addOrReplaceChild("cube_r634", CubeListBuilder.create().texOffs(0, 60).mirror().addBox(-0.3163F, 0.3091F, -5.7499F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(0.5876F, -2.1347F, 0.5725F, 0.1848F, -0.1168F, 0.0856F));

		PartDefinition cube_r635 = bone4.addOrReplaceChild("cube_r635", CubeListBuilder.create().texOffs(51, 52).mirror().addBox(-0.3163F, -3.0586F, -2.9421F, 1.0F, 4.0F, 6.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.5876F, -2.1347F, 0.5725F, 1.4938F, -0.1168F, 0.0856F));

		PartDefinition cube_r636 = bone4.addOrReplaceChild("cube_r636", CubeListBuilder.create().texOffs(87, 95).mirror().addBox(-0.3163F, 2.03F, 0.8189F, 1.0F, 4.0F, 3.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.5876F, -2.1347F, 0.5725F, 2.7679F, -0.1168F, 0.0856F));

		PartDefinition cube_r637 = bone4.addOrReplaceChild("cube_r637", CubeListBuilder.create().texOffs(105, 122).mirror().addBox(-0.3163F, 4.1718F, -5.5853F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(0.5876F, -2.1347F, 0.5725F, -2.4244F, -0.1168F, 0.0856F));

		PartDefinition cube_r638 = bone4.addOrReplaceChild("cube_r638", CubeListBuilder.create().texOffs(65, 72).mirror().addBox(-0.3163F, -2.674F, -8.2965F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5876F, -2.1347F, 0.5725F, -1.5081F, -0.1168F, 0.0856F));

		PartDefinition cube_r639 = bone4.addOrReplaceChild("cube_r639", CubeListBuilder.create().texOffs(42, 85).mirror().addBox(-0.5913F, -7.5765F, -4.3103F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(0.8876F, -2.1347F, 0.5725F, -0.7664F, -0.1168F, 0.0856F));

		PartDefinition cube_r640 = bone4.addOrReplaceChild("cube_r640", CubeListBuilder.create().texOffs(87, 0).mirror().addBox(-0.3163F, -5.7891F, 1.4063F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.5876F, -2.1347F, 0.5725F, 0.2808F, -0.1168F, 0.0856F));

		PartDefinition cube_r641 = bone4.addOrReplaceChild("cube_r641", CubeListBuilder.create().texOffs(36, 52).mirror().addBox(-0.3163F, -0.6949F, -1.9473F, 1.0F, 4.0F, 6.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.5876F, -2.1347F, 0.5725F, 1.328F, -0.1168F, 0.0856F));

		PartDefinition cube_r642 = bone4.addOrReplaceChild("cube_r642", CubeListBuilder.create().texOffs(15, 61).mirror().addBox(-0.3163F, -0.407F, -6.3438F, 1.0F, 4.0F, 5.0F, new CubeDeformation(0.008F)).mirror(false), PartPose.offsetAndRotation(0.5876F, -2.1347F, 0.5725F, 1.1535F, -0.1168F, 0.0856F));

		PartDefinition cube_r643 = bone4.addOrReplaceChild("cube_r643", CubeListBuilder.create().texOffs(127, 92).mirror().addBox(-3.4839F, 0.4007F, -0.0187F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.096F, -1.6334F, -3.6018F, 0.0569F, 0.3065F, 2.0047F));

		PartDefinition cube_r644 = bone4.addOrReplaceChild("cube_r644", CubeListBuilder.create().texOffs(39, 128).mirror().addBox(-1.2777F, -0.0503F, -0.2096F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.096F, -1.6334F, -3.6018F, -0.2324F, 0.5742F, 1.4995F));

		PartDefinition cube_r645 = bone4.addOrReplaceChild("cube_r645", CubeListBuilder.create().texOffs(135, 60).mirror().addBox(0.8557F, 0.5161F, 0.2092F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.096F, -1.6334F, -3.6018F, -0.6677F, 0.5988F, 0.846F));

		PartDefinition cube_r646 = bone4.addOrReplaceChild("cube_r646", CubeListBuilder.create().texOffs(37, 135).mirror().addBox(-0.5F, -0.5F, -1.3F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(2.2755F, 1.9247F, -5.5805F, -1.6868F, -0.1467F, -2.5156F));

		PartDefinition cube_r647 = bone4.addOrReplaceChild("cube_r647", CubeListBuilder.create().texOffs(133, 136).mirror().addBox(-0.2F, -0.5F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(2.968F, 1.2986F, -5.7168F, -1.548F, -0.1854F, 2.9716F));

		PartDefinition cube_r648 = bone4.addOrReplaceChild("cube_r648", CubeListBuilder.create().texOffs(114, 107).mirror().addBox(-1.8653F, -0.3365F, -1.2453F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(2.9701F, 1.0188F, -5.5533F, -1.4712F, -0.1583F, 2.5295F));

		PartDefinition cube_r649 = bone4.addOrReplaceChild("cube_r649", CubeListBuilder.create().texOffs(50, 82).mirror().addBox(-0.3163F, 2.7511F, -4.2139F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(0.5876F, -2.1347F, 0.5725F, -0.2864F, -0.1168F, 0.0856F));

		PartDefinition leftArm = chest.addOrReplaceChild("leftArm", CubeListBuilder.create().texOffs(0, 108).addBox(-1.2F, -1.2F, 5.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(7.7739F, 10.4724F, -3.8414F, -1.2108F, 0.2682F, -0.1405F));

		PartDefinition cube_r650 = leftArm.addOrReplaceChild("cube_r650", CubeListBuilder.create().texOffs(96, 94).addBox(-1.0F, -0.4F, -1.7F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.5F, 0.0041F, 0.5966F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r651 = leftArm.addOrReplaceChild("cube_r651", CubeListBuilder.create().texOffs(75, 119).addBox(-1.0F, -0.2F, 0.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -0.7929F, 0.0649F, -2.0944F, 0.0F, 0.0F));

		PartDefinition cube_r652 = leftArm.addOrReplaceChild("cube_r652", CubeListBuilder.create().texOffs(66, 117).addBox(-1.0F, -0.8F, -1.2F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.5F, -0.7929F, 0.0649F, -1.1781F, 0.0F, 0.0F));

		PartDefinition cube_r653 = leftArm.addOrReplaceChild("cube_r653", CubeListBuilder.create().texOffs(9, 118).addBox(-1.0F, -0.275F, -0.375F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(0.5781F, -0.8993F, 6.8383F, -0.0073F, -0.6941F, -0.0601F));

		PartDefinition cube_r654 = leftArm.addOrReplaceChild("cube_r654", CubeListBuilder.create().texOffs(120, 0).addBox(0.0F, -0.5F, 0.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(1.8335F, -0.7058F, 9.7652F, -3.0572F, -0.7604F, 2.915F));

		PartDefinition cube_r655 = leftArm.addOrReplaceChild("cube_r655", CubeListBuilder.create().texOffs(69, 108).addBox(-3.0F, -0.5F, 0.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(2.099F, -0.0642F, 12.6837F, -1.2024F, -1.3372F, 1.1784F));

		PartDefinition cube_r656 = leftArm.addOrReplaceChild("cube_r656", CubeListBuilder.create().texOffs(103, 61).addBox(-1.8F, -0.5F, -0.6F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2446F, -0.2755F, 11.6644F, -2.5047F, 1.1992F, -2.5529F));

		PartDefinition cube_r657 = leftArm.addOrReplaceChild("cube_r657", CubeListBuilder.create().texOffs(103, 51).addBox(0.0F, -0.5F, -0.6F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-2.3291F, 0.1572F, 13.6152F, -1.3682F, 1.3485F, -1.378F));

		PartDefinition cube_r658 = leftArm.addOrReplaceChild("cube_r658", CubeListBuilder.create().texOffs(121, 120).addBox(-0.6F, -0.5F, -1.325F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8993F, 0.1947F, 13.8798F, -0.3671F, 0.9253F, -0.3128F));

		PartDefinition cube_r659 = leftArm.addOrReplaceChild("cube_r659", CubeListBuilder.create().texOffs(0, 119).addBox(-0.751F, -0.5F, 0.0016F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8502F, -0.0466F, 12.68F, -0.2176F, -0.0018F, -0.0143F));

		PartDefinition cube_r660 = leftArm.addOrReplaceChild("cube_r660", CubeListBuilder.create().texOffs(21, 0).addBox(-0.5014F, -0.3286F, -4.7839F, 1.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1215F, -0.5105F, 9.3213F, -0.0873F, 0.052F, -0.0076F));

		PartDefinition cube_r661 = leftArm.addOrReplaceChild("cube_r661", CubeListBuilder.create().texOffs(42, 0).addBox(-0.9195F, -0.5F, -4.7601F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.2805F, -0.3F, 9.7601F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r662 = leftArm.addOrReplaceChild("cube_r662", CubeListBuilder.create().texOffs(113, 76).addBox(-1.2F, -0.15F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
				.texOffs(113, 11).addBox(-0.5F, -0.15F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.1128F, -1.4727F, 1.6424F, -0.3054F, 0.0873F, 0.0F));

		PartDefinition cube_r663 = leftArm.addOrReplaceChild("cube_r663", CubeListBuilder.create().texOffs(130, 42).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.35F, -2.0452F, 3.5213F, -0.6545F, 0.0873F, 0.0F));

		PartDefinition cube_r664 = leftArm.addOrReplaceChild("cube_r664", CubeListBuilder.create().texOffs(130, 4).addBox(-0.9F, -0.4F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0267F, -1.4F, 2.6274F, 0.2618F, 0.0873F, 0.0F));

		PartDefinition cube_r665 = leftArm.addOrReplaceChild("cube_r665", CubeListBuilder.create().texOffs(0, 11).addBox(-1.5F, -0.6895F, -4.2005F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1215F, -0.5105F, 4.3214F, 0.0F, 0.0524F, 0.0F));

		PartDefinition cube_r666 = leftArm.addOrReplaceChild("cube_r666", CubeListBuilder.create().texOffs(132, 103).addBox(-1.0F, 0.0F, -0.8F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.2F, -0.5755F, 13.1713F, 1.0036F, 0.0F, 0.0F));

		PartDefinition cube_r667 = leftArm.addOrReplaceChild("cube_r667", CubeListBuilder.create().texOffs(79, 52).addBox(-1.0F, -0.5F, -3.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, -0.2605F, 14.0605F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r668 = leftArm.addOrReplaceChild("cube_r668", CubeListBuilder.create().texOffs(0, 33).addBox(-1.2F, -0.7F, 0.5F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.0F, -0.5F, 5.0F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r669 = leftArm.addOrReplaceChild("cube_r669", CubeListBuilder.create().texOffs(12, 135).addBox(0.5F, -3.0F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.006F))
				.texOffs(63, 142).addBox(-0.5F, -2.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.7F, 0.8F, 8.0F, -1.2654F, 0.0F, 0.0F));

		PartDefinition leftArm2 = leftArm.addOrReplaceChild("leftArm2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.899F, -0.9562F, 14.3909F, 0.8259F, -0.5504F, -0.3072F));

		PartDefinition cube_r670 = leftArm2.addOrReplaceChild("cube_r670", CubeListBuilder.create().texOffs(138, 72).addBox(-2.0F, 2.6246F, -1.0218F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F))
				.texOffs(36, 138).addBox(-2.0F, 2.0246F, -1.0218F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(1.0F, -0.4965F, 0.1528F, 0.288F, 0.0F, 0.0349F));

		PartDefinition cube_r671 = leftArm2.addOrReplaceChild("cube_r671", CubeListBuilder.create().texOffs(139, 84).addBox(-1.0F, -1.2F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.0679F, 1.4312F, 0.5537F, 0.3752F, 0.0F, 0.0349F));

		PartDefinition cube_r672 = leftArm2.addOrReplaceChild("cube_r672", CubeListBuilder.create().texOffs(110, 138).addBox(-1.0F, -1.7F, -0.7F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.012F))
				.texOffs(139, 6).addBox(-1.0F, -1.2F, -0.7F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.0679F, 1.4312F, 0.5537F, -0.3665F, 0.0F, 0.0349F));

		PartDefinition cube_r673 = leftArm2.addOrReplaceChild("cube_r673", CubeListBuilder.create().texOffs(133, 132).addBox(-1.0F, -1.1F, -0.3F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.089F, 2.0358F, 0.3695F, 0.0262F, 0.0F, 0.0349F));

		PartDefinition cube_r674 = leftArm2.addOrReplaceChild("cube_r674", CubeListBuilder.create().texOffs(89, 132).addBox(-1.0F, 1.2F, -0.1F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.103F))
				.texOffs(111, 20).addBox(-1.0F, 1.5F, -0.5F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(-0.4072F, 11.1481F, 1.0464F, 0.6545F, 0.0F, 0.0349F));

		PartDefinition cube_r675 = leftArm2.addOrReplaceChild("cube_r675", CubeListBuilder.create().texOffs(137, 99).addBox(-1.0F, -0.725F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(-0.1145F, 2.6783F, -0.9937F, 0.3491F, 0.0F, 0.0349F));

		PartDefinition cube_r676 = leftArm2.addOrReplaceChild("cube_r676", CubeListBuilder.create().texOffs(137, 81).addBox(-1.0F, -0.5F, -0.4F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.1145F, 2.6783F, -0.9937F, -0.4363F, 0.0F, 0.0349F));

		PartDefinition cube_r677 = leftArm2.addOrReplaceChild("cube_r677", CubeListBuilder.create().texOffs(132, 86).addBox(-1.0F, -1.9F, -0.1F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(-0.1836F, 4.6578F, -1.4806F, -0.0436F, 0.0F, 0.0349F));

		PartDefinition cube_r678 = leftArm2.addOrReplaceChild("cube_r678", CubeListBuilder.create().texOffs(126, 132).addBox(-1.0F, -1.9F, -0.1F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.2414F, 6.3983F, -1.0178F, 0.2618F, 0.0F, 0.0349F));

		PartDefinition cube_r679 = leftArm2.addOrReplaceChild("cube_r679", CubeListBuilder.create().texOffs(55, 91).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 9.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(-0.2387F, 6.3224F, -1.1371F, 0.3491F, 0.0F, 0.0349F));

		PartDefinition cube_r680 = leftArm2.addOrReplaceChild("cube_r680", CubeListBuilder.create().texOffs(80, 91).addBox(-1.0F, -0.1F, -0.1F, 2.0F, 8.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.2412F, 6.392F, 0.4199F, 0.3316F, 0.0F, 0.0349F));

		PartDefinition cube_r681 = leftArm2.addOrReplaceChild("cube_r681", CubeListBuilder.create().texOffs(25, 122).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.1739F, 4.4656F, 0.6528F, 0.0873F, 0.0F, 0.0349F));

		PartDefinition leftArm3 = leftArm2.addOrReplaceChild("leftArm3", CubeListBuilder.create().texOffs(13, 71).addBox(-0.6F, -0.8F, -1.0F, 1.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1529F, 14.6395F, 4.5757F, -1.8621F, 0.6399F, -1.9446F));

		PartDefinition leftArm5 = leftArm3.addOrReplaceChild("leftArm5", CubeListBuilder.create().texOffs(100, 106).addBox(-0.6F, -0.2F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.2674F, -0.8421F, -0.48F, 0.0F, 0.0F));

		PartDefinition leftArm4 = leftArm3.addOrReplaceChild("leftArm4", CubeListBuilder.create().texOffs(78, 70).addBox(0.0F, 0.2F, -1.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6F, 4.0F, 0.0F, 0.0F, 0.0F, -0.1309F));

		PartDefinition rightArm = chest.addOrReplaceChild("rightArm", CubeListBuilder.create().texOffs(58, 109).addBox(0.2F, -1.2F, 5.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-7.7739F, 10.4724F, -3.8414F, -0.6436F, -0.2682F, 0.1405F));

		PartDefinition cube_r682 = rightArm.addOrReplaceChild("cube_r682", CubeListBuilder.create().texOffs(0, 98).addBox(-1.0F, -0.4F, -1.7F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.5F, 0.0041F, 0.5966F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r683 = rightArm.addOrReplaceChild("cube_r683", CubeListBuilder.create().texOffs(121, 116).addBox(-1.0F, -0.2F, 0.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.7929F, 0.0649F, -2.0944F, 0.0F, 0.0F));

		PartDefinition cube_r684 = rightArm.addOrReplaceChild("cube_r684", CubeListBuilder.create().texOffs(85, 117).addBox(-1.0F, -0.8F, -1.2F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.5F, -0.7929F, 0.0649F, -1.1781F, 0.0F, 0.0F));

		PartDefinition cube_r685 = rightArm.addOrReplaceChild("cube_r685", CubeListBuilder.create().texOffs(118, 30).addBox(-1.0F, -0.275F, -0.375F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.5781F, -0.8993F, 6.8383F, -0.0073F, 0.6941F, 0.0601F));

		PartDefinition cube_r686 = rightArm.addOrReplaceChild("cube_r686", CubeListBuilder.create().texOffs(112, 121).addBox(-2.0F, -0.5F, 0.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-1.8335F, -0.7058F, 9.7652F, -3.0572F, 0.7604F, -2.915F));

		PartDefinition cube_r687 = rightArm.addOrReplaceChild("cube_r687", CubeListBuilder.create().texOffs(109, 16).addBox(0.0F, -0.5F, 0.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-2.099F, -0.0642F, 12.6837F, -1.2024F, 1.3372F, -1.1784F));

		PartDefinition cube_r688 = rightArm.addOrReplaceChild("cube_r688", CubeListBuilder.create().texOffs(80, 103).addBox(-0.2F, -0.5F, -0.6F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.2446F, -0.2755F, 11.6644F, -2.5047F, -1.1992F, 2.5529F));

		PartDefinition cube_r689 = rightArm.addOrReplaceChild("cube_r689", CubeListBuilder.create().texOffs(69, 103).addBox(-2.0F, -0.5F, -0.6F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(2.3291F, 0.1572F, 13.6152F, -1.3682F, -1.3485F, 1.378F));

		PartDefinition cube_r690 = rightArm.addOrReplaceChild("cube_r690", CubeListBuilder.create().texOffs(122, 11).addBox(-1.4F, -0.5F, -1.325F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8993F, 0.1947F, 13.8798F, -0.3671F, -0.9253F, 0.3128F));

		PartDefinition cube_r691 = rightArm.addOrReplaceChild("cube_r691", CubeListBuilder.create().texOffs(121, 83).addBox(-1.249F, -0.5F, 0.0016F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8502F, -0.0466F, 12.68F, -0.2176F, 0.0018F, 0.0143F));

		PartDefinition cube_r692 = rightArm.addOrReplaceChild("cube_r692", CubeListBuilder.create().texOffs(0, 22).addBox(-0.4986F, -0.3286F, -4.7839F, 1.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1215F, -0.5105F, 9.3213F, -0.0873F, -0.052F, 0.0076F));

		PartDefinition cube_r693 = rightArm.addOrReplaceChild("cube_r693", CubeListBuilder.create().texOffs(19, 42).addBox(-0.0805F, -0.5F, -4.7601F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.2805F, -0.3F, 9.7601F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r694 = rightArm.addOrReplaceChild("cube_r694", CubeListBuilder.create().texOffs(116, 89).addBox(0.2F, -0.15F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
				.texOffs(34, 116).addBox(-0.5F, -0.15F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.1128F, -1.4727F, 1.6424F, -0.3054F, -0.0873F, 0.0F));

		PartDefinition cube_r695 = rightArm.addOrReplaceChild("cube_r695", CubeListBuilder.create().texOffs(67, 131).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.35F, -2.0452F, 3.5213F, -0.6545F, -0.0873F, 0.0F));

		PartDefinition cube_r696 = rightArm.addOrReplaceChild("cube_r696", CubeListBuilder.create().texOffs(60, 131).addBox(-0.1F, -0.4F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0267F, -1.4F, 2.6274F, 0.2618F, -0.0873F, 0.0F));

		PartDefinition cube_r697 = rightArm.addOrReplaceChild("cube_r697", CubeListBuilder.create().texOffs(21, 11).addBox(-0.5F, -0.6895F, -4.2005F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1215F, -0.5105F, 4.3214F, 0.0F, -0.0524F, 0.0F));

		PartDefinition cube_r698 = rightArm.addOrReplaceChild("cube_r698", CubeListBuilder.create().texOffs(132, 107).addBox(-1.0F, 0.0F, -0.8F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.2F, -0.5755F, 13.1713F, 1.0036F, 0.0F, 0.0F));

		PartDefinition cube_r699 = rightArm.addOrReplaceChild("cube_r699", CubeListBuilder.create().texOffs(65, 80).addBox(-1.0F, -0.5F, -3.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, -0.2605F, 14.0605F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r700 = rightArm.addOrReplaceChild("cube_r700", CubeListBuilder.create().texOffs(40, 22).addBox(0.2F, -0.7F, 0.5F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.0F, -0.5F, 5.0F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r701 = rightArm.addOrReplaceChild("cube_r701", CubeListBuilder.create().texOffs(135, 55).addBox(-1.5F, -3.0F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.006F))
				.texOffs(143, 34).addBox(-0.5F, -2.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.7F, 0.8F, 8.0F, -1.2654F, 0.0F, 0.0F));

		PartDefinition rightArm2 = rightArm.addOrReplaceChild("rightArm2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.899F, -0.9562F, 14.3909F, -0.1111F, 0.5557F, 0.102F));

		PartDefinition cube_r702 = rightArm2.addOrReplaceChild("cube_r702", CubeListBuilder.create().texOffs(103, 138).addBox(0.0F, 2.6246F, -1.0218F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F))
				.texOffs(138, 75).addBox(0.0F, 2.0246F, -1.0218F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-1.0F, -0.4965F, 0.1528F, 0.288F, 0.0F, -0.0349F));

		PartDefinition cube_r703 = rightArm2.addOrReplaceChild("cube_r703", CubeListBuilder.create().texOffs(139, 87).addBox(-1.0F, -1.2F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0679F, 1.4312F, 0.5537F, 0.3752F, 0.0F, -0.0349F));

		PartDefinition cube_r704 = rightArm2.addOrReplaceChild("cube_r704", CubeListBuilder.create().texOffs(0, 139).addBox(-1.0F, -1.7F, -0.7F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.012F))
				.texOffs(139, 67).addBox(-1.0F, -1.2F, -0.7F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.0679F, 1.4312F, 0.5537F, -0.3665F, 0.0F, -0.0349F));

		PartDefinition cube_r705 = rightArm2.addOrReplaceChild("cube_r705", CubeListBuilder.create().texOffs(134, 15).addBox(-1.0F, -1.1F, -0.3F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.089F, 2.0358F, 0.3695F, 0.0262F, 0.0F, -0.0349F));

		PartDefinition cube_r706 = rightArm2.addOrReplaceChild("cube_r706", CubeListBuilder.create().texOffs(96, 132).addBox(-1.0F, 1.2F, -0.1F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.103F))
				.texOffs(25, 111).addBox(-1.0F, 1.5F, -0.5F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.4072F, 11.1481F, 1.0464F, 0.6545F, 0.0F, -0.0349F));

		PartDefinition cube_r707 = rightArm2.addOrReplaceChild("cube_r707", CubeListBuilder.create().texOffs(138, 31).addBox(-1.0F, -0.725F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.1145F, 2.6783F, -0.9937F, 0.3491F, 0.0F, -0.0349F));

		PartDefinition cube_r708 = rightArm2.addOrReplaceChild("cube_r708", CubeListBuilder.create().texOffs(138, 24).addBox(-1.0F, -0.5F, -0.4F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.1145F, 2.6783F, -0.9937F, -0.4363F, 0.0F, -0.0349F));

		PartDefinition cube_r709 = rightArm2.addOrReplaceChild("cube_r709", CubeListBuilder.create().texOffs(132, 95).addBox(-1.0F, -1.9F, -0.1F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.1836F, 4.6578F, -1.4806F, -0.0436F, 0.0F, -0.0349F));

		PartDefinition cube_r710 = rightArm2.addOrReplaceChild("cube_r710", CubeListBuilder.create().texOffs(119, 133).addBox(-1.0F, -1.9F, -0.1F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.2414F, 6.3983F, -1.0178F, 0.2618F, 0.0F, -0.0349F));

		PartDefinition cube_r711 = rightArm2.addOrReplaceChild("cube_r711", CubeListBuilder.create().texOffs(62, 91).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 9.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.2387F, 6.3224F, -1.1371F, 0.3491F, 0.0F, -0.0349F));

		PartDefinition cube_r712 = rightArm2.addOrReplaceChild("cube_r712", CubeListBuilder.create().texOffs(96, 84).addBox(-1.0F, -0.1F, -0.1F, 2.0F, 8.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.2412F, 6.392F, 0.4199F, 0.3316F, 0.0F, -0.0349F));

		PartDefinition cube_r713 = rightArm2.addOrReplaceChild("cube_r713", CubeListBuilder.create().texOffs(41, 122).addBox(-1.0F, -2.0F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.1739F, 4.4656F, 0.6528F, 0.0873F, 0.0F, -0.0349F));

		PartDefinition rightArm3 = rightArm2.addOrReplaceChild("rightArm3", CubeListBuilder.create().texOffs(54, 72).addBox(-0.4F, -0.8F, -1.0F, 1.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2157F, 14.8297F, 4.1176F, 2.0466F, -1.1587F, -1.8898F));

		PartDefinition rightArm5 = rightArm3.addOrReplaceChild("rightArm5", CubeListBuilder.create().texOffs(7, 135).addBox(-0.4F, -0.2F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.2674F, -0.8421F, -0.3527F, -0.3326F, -0.7256F));

		PartDefinition rightArm4 = rightArm3.addOrReplaceChild("rightArm4", CubeListBuilder.create().texOffs(78, 78).addBox(-1.0F, 0.2F, -1.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1267F, 3.3848F, 0.0F, 0.0F, 0.0F, -0.9163F));

		PartDefinition tail = hips.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(80, 108).addBox(-0.5F, -0.097F, -0.0571F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.8547F, 3.9261F, -1.2479F, 0.0F, 0.0F));

		PartDefinition cube_r714 = tail.addOrReplaceChild("cube_r714", CubeListBuilder.create().texOffs(5, 147).addBox(-0.1F, -0.7F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.097F, 0.9429F, -0.0436F, 0.0F, 0.0F));

		PartDefinition tail8 = tail.addOrReplaceChild("tail8", CubeListBuilder.create().texOffs(130, 48).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, -0.013F, 2.8857F, -0.2443F, 0.0F, 0.0F));

		PartDefinition tail2 = tail8.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(9, 92).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.0F, -0.037F, 1.9445F, -0.1396F, 0.0F, 0.0F));

		PartDefinition tail4 = tail2.addOrReplaceChild("tail4", CubeListBuilder.create().texOffs(31, 95).addBox(-0.5F, -0.0989F, -0.0747F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.0F, 0.0F, 3.9F, -0.3054F, 0.0F, 0.0F));

		PartDefinition tail9 = tail4.addOrReplaceChild("tail9", CubeListBuilder.create().texOffs(0, 114).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1325F, 3.9371F, -0.0785F, 0.0F, 0.0F));

		PartDefinition tail3 = tail9.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(114, 58).addBox(-0.5F, 0.0F, -0.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.0099F, 3.1558F, -0.0262F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 152, 152);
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