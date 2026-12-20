package fossils.fossils.client.blockentity.model.spinosaurus;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class SpinosaurusFossilModel extends SkullModelBase {
	private final ModelPart fossil;
	private final ModelPart hips;
	private final ModelPart rightthigh;
	private final ModelPart rightshin;
	private final ModelPart rightankle;
	private final ModelPart rightfoot;
	private final ModelPart righttoes;
	private final ModelPart leftthigh;
	private final ModelPart leftshin;
	private final ModelPart leftankle;
	private final ModelPart leftfoot;
	private final ModelPart lefttoes;
	private final ModelPart body;
	private final ModelPart chest;
	private final ModelPart rightupperarm;
	private final ModelPart rightlowerarm;
	private final ModelPart righthand;
	private final ModelPart rightouterfingers;
	private final ModelPart rightthumb;
	private final ModelPart rightthumbclaw;
	private final ModelPart leftupperarm;
	private final ModelPart leftlowerarm;
	private final ModelPart lefthand;
	private final ModelPart leftouterfingers;
	private final ModelPart leftthumb;
	private final ModelPart leftthumbclaw;
	private final ModelPart neck5;
	private final ModelPart neck4;
	private final ModelPart neck3;
	private final ModelPart neck2;
	private final ModelPart neck;
	private final ModelPart neck6;
	private final ModelPart head;
	private final ModelPart leftFace;
	private final ModelPart rightFace;
	private final ModelPart jaw;
	private final ModelPart leftAngularSurangular;
	private final ModelPart leftDentary;
	private final ModelPart rightAngularSurangular;
	private final ModelPart rightDentary;
	private final ModelPart tail;
	private final ModelPart tail2;
	private final ModelPart tail3;
	private final ModelPart tail4;
	private final ModelPart tail5;
	private final ModelPart tail6;
	private final ModelPart tail7;

	public SpinosaurusFossilModel(ModelPart root) {
		this.fossil = root.getChild("fossil");
		this.hips = this.fossil.getChild("hips");
		this.rightthigh = this.hips.getChild("rightthigh");
		this.rightshin = this.rightthigh.getChild("rightshin");
		this.rightankle = this.rightshin.getChild("rightankle");
		this.rightfoot = this.rightankle.getChild("rightfoot");
		this.righttoes = this.rightfoot.getChild("righttoes");
		this.leftthigh = this.hips.getChild("leftthigh");
		this.leftshin = this.leftthigh.getChild("leftshin");
		this.leftankle = this.leftshin.getChild("leftankle");
		this.leftfoot = this.leftankle.getChild("leftfoot");
		this.lefttoes = this.leftfoot.getChild("lefttoes");
		this.body = this.hips.getChild("body");
		this.chest = this.body.getChild("chest");
		this.rightupperarm = this.chest.getChild("rightupperarm");
		this.rightlowerarm = this.rightupperarm.getChild("rightlowerarm");
		this.righthand = this.rightlowerarm.getChild("righthand");
		this.rightouterfingers = this.righthand.getChild("rightouterfingers");
		this.rightthumb = this.righthand.getChild("rightthumb");
		this.rightthumbclaw = this.rightthumb.getChild("rightthumbclaw");
		this.leftupperarm = this.chest.getChild("leftupperarm");
		this.leftlowerarm = this.leftupperarm.getChild("leftlowerarm");
		this.lefthand = this.leftlowerarm.getChild("lefthand");
		this.leftouterfingers = this.lefthand.getChild("leftouterfingers");
		this.leftthumb = this.lefthand.getChild("leftthumb");
		this.leftthumbclaw = this.leftthumb.getChild("leftthumbclaw");
		this.neck5 = this.chest.getChild("neck5");
		this.neck4 = this.neck5.getChild("neck4");
		this.neck3 = this.neck4.getChild("neck3");
		this.neck2 = this.neck3.getChild("neck2");
		this.neck = this.neck2.getChild("neck");
		this.neck6 = this.neck.getChild("neck6");
		this.head = this.neck6.getChild("head");
		this.leftFace = this.head.getChild("leftFace");
		this.rightFace = this.head.getChild("rightFace");
		this.jaw = this.head.getChild("jaw");
		this.leftAngularSurangular = this.jaw.getChild("leftAngularSurangular");
		this.leftDentary = this.leftAngularSurangular.getChild("leftDentary");
		this.rightAngularSurangular = this.jaw.getChild("rightAngularSurangular");
		this.rightDentary = this.rightAngularSurangular.getChild("rightDentary");
		this.tail = this.hips.getChild("tail");
		this.tail2 = this.tail.getChild("tail2");
		this.tail3 = this.tail2.getChild("tail3");
		this.tail4 = this.tail3.getChild("tail4");
		this.tail5 = this.tail4.getChild("tail5");
		this.tail6 = this.tail5.getChild("tail6");
		this.tail7 = this.tail6.getChild("tail7");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition fossil = partdefinition.addOrReplaceChild("fossil", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition hips = fossil.addOrReplaceChild("hips", CubeListBuilder.create().texOffs(91, 107).addBox(2.1F, -5.4582F, 0.1702F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.003F))
				.texOffs(91, 107).mirror().addBox(-3.1F, -5.4582F, 0.1702F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.0F, -30.9F, -2.5F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r1 = hips.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(136, 7).mirror().addBox(0.3367F, 6.1109F, -1.8093F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.8438F, 1.947F, 4.2489F, 0.6576F, -0.013F, -0.1093F));

		PartDefinition cube_r2 = hips.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(136, 26).mirror().addBox(-0.2058F, 5.5782F, 2.4604F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0408F, 1.8782F, 1.256F, -0.9582F, 0.0273F, -0.0656F));

		PartDefinition cube_r3 = hips.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(127, 6).mirror().addBox(-0.2058F, 6.3902F, -4.8322F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-1.0408F, 1.8782F, 1.256F, 0.0453F, 0.0273F, -0.0656F));

		PartDefinition cube_r4 = hips.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(98, 143).mirror().addBox(-0.5214F, 2.3211F, -0.5198F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.8438F, 1.947F, 4.2489F, 0.4545F, 0.0617F, -0.2061F));

		PartDefinition cube_r5 = hips.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(153, 132).mirror().addBox(-0.365F, -0.8812F, -0.854F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false)
				.texOffs(148, 72).mirror().addBox(-0.365F, -1.0812F, -1.454F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-1.8438F, 1.947F, 4.2489F, 0.7664F, -0.0295F, -0.2104F));

		PartDefinition cube_r6 = hips.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(133, 80).mirror().addBox(-0.5F, -2.0F, -0.7F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-2.1133F, 0.0759F, 0.4219F, 0.0914F, -0.0315F, -0.2599F));

		PartDefinition cube_r7 = hips.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(112, 75).mirror().addBox(0.2319F, -3.0417F, -4.3011F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-3.0F, -1.58F, 1.3F, 0.5907F, 0.2256F, -0.0241F));

		PartDefinition cube_r8 = hips.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(67, 114).mirror().addBox(0.0522F, -2.2966F, 3.1719F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-3.0F, -1.58F, 1.3F, -0.1921F, -0.0434F, 0.0046F));

		PartDefinition cube_r9 = hips.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(109, 0).mirror().addBox(-0.0519F, -0.0847F, 0.0525F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-3.0F, -5.38F, 4.1F, -0.3143F, -0.0434F, 0.0046F));

		PartDefinition cube_r10 = hips.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(88, 137).mirror().addBox(0.0522F, -6.6502F, 2.6841F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-3.0F, -1.58F, 1.3F, -0.8204F, -0.0434F, 0.0046F));

		PartDefinition cube_r11 = hips.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(56, 121).mirror().addBox(0.2319F, -5.4597F, -4.5353F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-3.0F, -1.58F, 1.3F, 0.547F, 0.2256F, -0.0241F));

		PartDefinition cube_r12 = hips.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(124, 82).mirror().addBox(0.2319F, -3.8573F, -4.1112F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-3.0F, -1.58F, 1.3F, -0.0202F, 0.2256F, -0.0241F));

		PartDefinition cube_r13 = hips.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(70, 58).mirror().addBox(0.9F, -0.4F, -5.6F, 3.0F, 0.0F, 14.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(70, 58).addBox(4.1F, -0.4F, -5.6F, 3.0F, 0.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.0F, -1.18F, 1.3F, -0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r14 = hips.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(70, 106).mirror().addBox(-0.1F, -2.0015F, -1.5756F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(70, 106).addBox(5.1F, -2.0015F, -1.5756F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-3.0F, -1.58F, 1.3F, -0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r15 = hips.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(103, 21).mirror().addBox(-0.5F, -2.2F, -2.0F, 1.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.0996F, 0.3838F, 2.5088F, -0.0482F, -0.0315F, -0.2599F));

		PartDefinition cube_r16 = hips.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(129, 12).mirror().addBox(-1.1059F, -1.085F, -1.1708F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0408F, 1.8782F, 1.256F, -0.3385F, -0.035F, -0.169F));

		PartDefinition cube_r17 = hips.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(146, 96).mirror().addBox(-1.1473F, 2.3021F, 0.8888F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-1.0408F, 1.8782F, 1.256F, -0.7307F, -0.039F, -0.1681F));

		PartDefinition cube_r18 = hips.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(88, 142).mirror().addBox(-1.1473F, 2.9017F, -0.694F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0408F, 1.8782F, 1.256F, -0.4864F, -0.039F, -0.1681F));

		PartDefinition cube_r19 = hips.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(150, 6).mirror().addBox(-0.365F, -0.2466F, 0.2164F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-1.8438F, 1.947F, 4.2489F, 0.2253F, -0.0295F, -0.2104F));

		PartDefinition cube_r20 = hips.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(108, 143).mirror().addBox(-0.5214F, 2.3162F, -0.4214F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.8438F, 1.947F, 4.2489F, 0.5243F, 0.0617F, -0.2061F));

		PartDefinition cube_r21 = hips.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(112, 75).addBox(-1.2319F, -3.0417F, -4.3011F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(3.0F, -1.58F, 1.3F, 0.5907F, -0.2256F, 0.0241F));

		PartDefinition cube_r22 = hips.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(67, 114).addBox(-1.0522F, -2.2966F, 3.1719F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(3.0F, -1.58F, 1.3F, -0.1921F, 0.0434F, -0.0046F));

		PartDefinition cube_r23 = hips.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(109, 0).addBox(-0.9481F, -0.0847F, 0.0525F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -5.38F, 4.1F, -0.3143F, 0.0434F, -0.0046F));

		PartDefinition cube_r24 = hips.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(88, 137).addBox(-1.0522F, -6.6502F, 2.6841F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(3.0F, -1.58F, 1.3F, -0.8204F, 0.0434F, -0.0046F));

		PartDefinition cube_r25 = hips.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(56, 121).addBox(-1.2319F, -5.4597F, -4.5353F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0F, -1.58F, 1.3F, 0.547F, -0.2256F, 0.0241F));

		PartDefinition cube_r26 = hips.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(124, 82).addBox(-1.2319F, -3.8573F, -4.1112F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(3.0F, -1.58F, 1.3F, -0.0202F, -0.2256F, 0.0241F));

		PartDefinition cube_r27 = hips.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(133, 80).addBox(-0.5F, -2.0F, -0.7F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(2.1133F, 0.0759F, 0.4219F, 0.0914F, 0.0315F, 0.2599F));

		PartDefinition cube_r28 = hips.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(103, 21).addBox(-0.5F, -2.2F, -2.0F, 1.0F, 4.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.0996F, 0.3838F, 2.5088F, -0.0482F, 0.0315F, 0.2599F));

		PartDefinition cube_r29 = hips.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(78, 152).addBox(0.006F, -5.2789F, 0.6613F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -4.2894F, 9.5613F, -0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r30 = hips.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(110, 158).addBox(0.003F, -3.0225F, 0.5992F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -1.4894F, 9.0613F, -0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r31 = hips.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(147, 128).addBox(0.003F, -2.9658F, -1.9849F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -1.4894F, 8.6613F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r32 = hips.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(158, 102).addBox(0.0F, -2.5F, -0.8F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.003F, -5.6184F, 8.8885F, -0.3752F, 0.0F, 0.0F));

		PartDefinition cube_r33 = hips.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(57, 154).addBox(0.006F, -8.3347F, -2.581F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -0.7894F, 6.5613F, -0.637F, 0.0F, 0.0F));

		PartDefinition cube_r34 = hips.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(104, 154).addBox(0.0F, -2.0F, -0.6F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.006F, -8.1334F, 9.6537F, -0.5323F, 0.0F, 0.0F));

		PartDefinition cube_r35 = hips.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(151, 146).addBox(0.0F, -4.9386F, -1.3365F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -0.7894F, 6.5613F, -0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r36 = hips.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(66, 161).addBox(0.006F, -9.7116F, 0.5871F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -1.7894F, 6.9613F, -0.288F, 0.0F, 0.0F));

		PartDefinition cube_r37 = hips.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(15, 161).addBox(0.006F, -3.1874F, 0.5938F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -0.7894F, 6.5613F, 0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r38 = hips.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(12, 161).addBox(0.006F, -0.0312F, 0.0656F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -5.1894F, 3.9613F, 0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r39 = hips.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(85, 132).addBox(0.006F, -8.9584F, -1.0377F, 0.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -9.6894F, 8.3613F, -0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r40 = hips.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(57, 146).addBox(0.0F, -4.3F, -0.6F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -14.4626F, 9.1919F, -0.2531F, 0.0F, 0.0F));

		PartDefinition cube_r41 = hips.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(111, 153).addBox(0.0F, -5.6514F, -1.2276F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -1.3894F, 3.5613F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r42 = hips.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(96, 154).addBox(0.009F, -3.893F, -1.0391F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -6.1894F, 6.7613F, -0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r43 = hips.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(157, 67).addBox(0.006F, -2.8832F, -0.0941F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -6.9894F, 4.9613F, -0.7069F, 0.0F, 0.0F));

		PartDefinition cube_r44 = hips.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(145, 79).addBox(0.0F, -3.0F, -0.6F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.002F, -10.1139F, 7.6373F, -0.3752F, 0.0F, 0.0F));

		PartDefinition cube_r45 = hips.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(152, 21).addBox(0.006F, -5.7971F, -0.0658F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -1.3894F, 3.5613F, -0.2531F, 0.0F, 0.0F));

		PartDefinition cube_r46 = hips.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(81, 143).addBox(0.003F, -3.8766F, -0.1381F, 0.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -2.0894F, 3.8613F, -0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r47 = hips.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(68, 143).addBox(0.003F, -3.8766F, -0.1381F, 0.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -2.3894F, 1.1613F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r48 = hips.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(152, 26).addBox(0.006F, -0.4144F, -1.8788F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -7.4894F, 3.6613F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r49 = hips.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(65, 135).addBox(0.001F, -7.9008F, -0.1103F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -8.9894F, 2.9613F, -0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r50 = hips.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(127, 49).addBox(0.006F, -0.3087F, -0.3303F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -8.8894F, 3.2613F, -0.9163F, 0.0F, 0.0F));

		PartDefinition cube_r51 = hips.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(46, 139).addBox(0.009F, -7.0357F, -0.8914F, 0.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -7.4894F, 3.7613F, -0.3752F, 0.0F, 0.0F));

		PartDefinition cube_r52 = hips.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(153, 77).addBox(0.0F, -2.0374F, -0.0533F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -6.1894F, 1.1613F, -0.3142F, 0.0F, 0.0F));

		PartDefinition cube_r53 = hips.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(58, 136).addBox(0.0F, -7.0593F, -0.2063F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -14.4894F, 5.2613F, -0.2531F, 0.0F, 0.0F));

		PartDefinition cube_r54 = hips.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(49, 139).addBox(0.006F, -7.1745F, -0.9352F, 0.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -13.8894F, 6.2613F, -0.3403F, 0.0F, 0.0F));

		PartDefinition cube_r55 = hips.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(132, 59).addBox(-0.003F, -5.8532F, -1.9452F, 0.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -20.6894F, 8.6613F, -0.4014F, 0.0F, 0.0F));

		PartDefinition cube_r56 = hips.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(160, 97).addBox(0.006F, -3.8276F, 0.4988F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -2.3894F, 1.1613F, 0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r57 = hips.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(90, 160).addBox(0.006F, -3.6779F, 0.2042F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -2.7894F, -1.0387F, 0.1833F, 0.0F, 0.0F));

		PartDefinition cube_r58 = hips.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(78, 114).addBox(-0.003F, -10.1764F, -0.0233F, 0.0F, 10.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -23.7894F, 3.1613F, -0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r59 = hips.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(62, 129).addBox(0.006F, -8.9376F, -0.9335F, 0.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -14.8894F, 2.9613F, -0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r60 = hips.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(100, 123).addBox(0.0F, -9.0941F, -1.347F, 0.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -14.8894F, 2.9613F, -0.1833F, 0.0F, 0.0F));

		PartDefinition cube_r61 = hips.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(153, 72).addBox(0.0F, -5.3086F, -1.6709F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -2.7894F, -1.0387F, -0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r62 = hips.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(34, 139).addBox(0.009F, -12.657F, -0.241F, 0.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -2.7894F, -1.0387F, -0.2705F, 0.0F, 0.0F));

		PartDefinition cube_r63 = hips.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(93, 160).addBox(0.006F, -6.2943F, -3.5478F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -2.7894F, -1.0387F, -0.7243F, 0.0F, 0.0F));

		PartDefinition cube_r64 = hips.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(42, 143).addBox(0.001F, -6.2309F, -0.2324F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -9.0894F, 0.1613F, -0.288F, 0.0F, 0.0F));

		PartDefinition cube_r65 = hips.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(96, 160).addBox(0.006F, -0.0516F, -0.8591F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -8.3894F, 0.9613F, -0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r66 = hips.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(37, 143).addBox(0.003F, -3.8678F, -0.3389F, 0.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -2.7894F, -1.0387F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r67 = hips.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(127, 59).addBox(-0.003F, -32.9865F, -1.3736F, 0.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -3.0894F, -2.5387F, -0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r68 = hips.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(30, 109).addBox(0.006F, -14.1656F, -0.9843F, 0.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -15.1894F, -0.4387F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r69 = hips.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(88, 106).addBox(0.0F, -14.7169F, -0.2171F, 0.0F, 15.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -14.8894F, -1.6387F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r70 = hips.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(152, 127).addBox(0.0F, -0.1446F, 0.0079F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -8.5894F, -4.0387F, -0.2967F, 0.0F, 0.0F));

		PartDefinition cube_r71 = hips.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(31, 139).addBox(0.009F, -0.0509F, -0.9168F, 0.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -15.2894F, -0.4387F, -0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r72 = hips.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(160, 82).addBox(0.006F, 0.0427F, -0.0085F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -6.8894F, -4.5387F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r73 = hips.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(160, 66).addBox(0.006F, -1.8961F, 0.0778F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -8.8894F, -4.0387F, -0.6894F, 0.0F, 0.0F));

		PartDefinition cube_r74 = hips.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(24, 143).addBox(0.001F, -0.4487F, 0.1044F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -15.1894F, -1.8387F, -0.2705F, 0.0F, 0.0F));

		PartDefinition cube_r75 = hips.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(152, 98).addBox(0.006F, -1.9265F, -1.9414F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -6.9894F, -2.0387F, 0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r76 = hips.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(19, 143).addBox(0.003F, 1.8114F, -2.2997F, 0.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -8.6894F, -1.5387F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r77 = hips.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(129, 12).addBox(0.1059F, -1.085F, -1.1708F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0408F, 1.8782F, 1.256F, -0.3385F, 0.035F, 0.169F));

		PartDefinition cube_r78 = hips.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(146, 96).addBox(0.1473F, 2.3021F, 0.8888F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(1.0408F, 1.8782F, 1.256F, -0.7307F, 0.039F, 0.1681F));

		PartDefinition cube_r79 = hips.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(88, 142).addBox(0.1473F, 2.9017F, -0.694F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0408F, 1.8782F, 1.256F, -0.4864F, 0.039F, 0.1681F));

		PartDefinition cube_r80 = hips.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(127, 6).addBox(-0.7942F, 6.3902F, -4.8322F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(1.0408F, 1.8782F, 1.256F, 0.0453F, -0.0273F, 0.0656F));

		PartDefinition cube_r81 = hips.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(136, 26).addBox(-0.7942F, 5.5782F, 2.4604F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0408F, 1.8782F, 1.256F, -0.9582F, -0.0273F, 0.0656F));

		PartDefinition cube_r82 = hips.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(136, 7).addBox(-1.3367F, 6.1109F, -1.8093F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8438F, 1.947F, 4.2489F, 0.6576F, 0.013F, 0.1093F));

		PartDefinition cube_r83 = hips.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(150, 6).addBox(-0.635F, -0.2466F, 0.2164F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(1.8438F, 1.947F, 4.2489F, 0.2253F, 0.0295F, 0.2104F));

		PartDefinition cube_r84 = hips.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(153, 132).addBox(-0.635F, -0.8812F, -0.854F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.003F))
				.texOffs(148, 72).addBox(-0.635F, -1.0812F, -1.454F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(1.8438F, 1.947F, 4.2489F, 0.7664F, 0.0295F, 0.2104F));

		PartDefinition cube_r85 = hips.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(98, 143).addBox(-0.4786F, 2.3211F, -0.5198F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8438F, 1.947F, 4.2489F, 0.4545F, -0.0617F, 0.2061F));

		PartDefinition cube_r86 = hips.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(108, 143).addBox(-0.4786F, 2.3162F, -0.4214F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8438F, 1.947F, 4.2489F, 0.5243F, -0.0617F, 0.2061F));

		PartDefinition cube_r87 = hips.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(0, 41).addBox(-1.0F, -0.1F, 1.0F, 2.0F, 2.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.4F, -5.2F, -0.1396F, 0.0F, 0.0F));

		PartDefinition rightthigh = hips.addOrReplaceChild("rightthigh", CubeListBuilder.create(), PartPose.offsetAndRotation(4.2564F, -0.152F, 2.436F, -0.4897F, -0.011F, -0.041F));

		PartDefinition cube_r88 = rightthigh.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(113, 82).addBox(-1.0F, 2.5331F, -0.1938F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.15F))
				.texOffs(23, 125).addBox(-1.0F, -0.1669F, -0.1938F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.6896F, 6.0017F, -1.9346F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r89 = rightthigh.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(108, 120).addBox(-2.0F, -1.9F, -0.8F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.6877F, 0.5639F, -0.1101F, -0.218F, -0.0092F, -0.0003F));

		PartDefinition cube_r90 = rightthigh.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(39, 131).addBox(-0.6057F, -0.8616F, -0.7311F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.7934F, 2.1053F, -0.3963F, -0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r91 = rightthigh.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(129, 116).addBox(-1.1057F, -0.0655F, -0.0856F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.164F)), PartPose.offsetAndRotation(0.7934F, 3.9053F, -1.9963F, -0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r92 = rightthigh.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(122, 122).addBox(-1.1057F, -0.1016F, -0.2458F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.159F)), PartPose.offsetAndRotation(0.7934F, 0.3053F, -1.2963F, -0.1484F, 0.0F, 0.0F));

		PartDefinition cube_r93 = rightthigh.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(118, 8).addBox(-1.1057F, -0.7642F, -0.914F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.16F)), PartPose.offsetAndRotation(0.7934F, 2.1053F, -0.3963F, -0.2182F, 0.0F, 0.0F));

		PartDefinition rightshin = rightthigh.addOrReplaceChild("rightshin", CubeListBuilder.create().texOffs(48, 123).addBox(-1.4328F, 3.7572F, -0.1204F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.3473F, 10.5461F, -0.9976F, 0.735F, 0.0F, 0.0424F));

		PartDefinition cube_r94 = rightshin.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(34, 102).addBox(0.4019F, -5.0022F, -0.5049F, 1.0F, 14.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.4653F, 6.7215F, -0.0683F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r95 = rightshin.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(86, 12).addBox(-1.0F, -0.7F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.016F)), PartPose.offsetAndRotation(-0.4328F, 2.2252F, 0.1624F, -0.192F, 0.0F, 0.0F));

		PartDefinition cube_r96 = rightshin.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(129, 129).addBox(-1.0F, -1.8F, -0.6F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.4328F, 3.2573F, -0.4765F, -0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r97 = rightshin.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(40, 90).addBox(-1.8981F, -0.1026F, 0.0282F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4653F, 2.2215F, -1.8683F, 0.2967F, 0.0F, 0.0F));

		PartDefinition cube_r98 = rightshin.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(122, 104).addBox(-1.8981F, -0.1873F, -1.765F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4653F, 3.8215F, 0.7317F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r99 = rightshin.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(129, 102).addBox(-1.0F, -2.5F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.4328F, 13.1592F, -0.3374F, -0.1396F, 0.0F, 0.0F));

		PartDefinition cube_r100 = rightshin.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(55, 129).addBox(-1.8981F, 6.8954F, -0.2512F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4653F, 3.8215F, 0.7317F, -0.0873F, 0.0F, 0.0F));

		PartDefinition rightankle = rightshin.addOrReplaceChild("rightankle", CubeListBuilder.create().texOffs(118, 37).addBox(-1.471F, 0.0843F, -0.3824F, 3.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(16, 117).addBox(-1.471F, 0.0843F, -0.9824F, 3.0F, 6.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.0282F, 15.7806F, -0.12F, -0.2438F, 0.0F, 0.0F));

		PartDefinition rightfoot = rightankle.addOrReplaceChild("rightfoot", CubeListBuilder.create().texOffs(0, 99).addBox(-1.971F, -0.1695F, -2.9994F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.4862F, -0.2121F, 0.1747F, 0.0F, 0.0F));

		PartDefinition righttoes = rightfoot.addOrReplaceChild("righttoes", CubeListBuilder.create().texOffs(50, 87).addBox(-2.471F, -0.8558F, -6.0231F, 5.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.6962F, -2.1762F));

		PartDefinition leftthigh = hips.addOrReplaceChild("leftthigh", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.2564F, -0.152F, 2.436F, 0.4702F, 0.011F, 0.041F));

		PartDefinition cube_r101 = leftthigh.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(113, 89).addBox(-1.0F, 2.5331F, -0.1938F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.15F))
				.texOffs(125, 69).addBox(-1.0F, -0.1669F, -0.1938F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.6896F, 6.0017F, -1.9346F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r102 = leftthigh.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(0, 121).addBox(-1.0F, -1.9F, -0.8F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.6877F, 0.5639F, -0.1101F, -0.218F, 0.0092F, 0.0003F));

		PartDefinition cube_r103 = leftthigh.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(131, 49).addBox(-0.3943F, -0.8616F, -0.7311F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.7934F, 2.1053F, -0.3963F, -0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r104 = leftthigh.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(23, 131).addBox(-0.8943F, -0.0655F, -0.0856F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.164F)), PartPose.offsetAndRotation(-0.7934F, 3.9053F, -1.9963F, -0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r105 = leftthigh.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(123, 75).addBox(-0.8943F, -0.1016F, -0.2458F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.159F)), PartPose.offsetAndRotation(-0.7934F, 0.3053F, -1.2963F, -0.1484F, 0.0F, 0.0F));

		PartDefinition cube_r106 = leftthigh.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(118, 29).addBox(-0.8943F, -0.7642F, -0.914F, 2.0F, 5.0F, 2.0F, new CubeDeformation(-0.16F)), PartPose.offsetAndRotation(-0.7934F, 2.1053F, -0.3963F, -0.2182F, 0.0F, 0.0F));

		PartDefinition leftshin = leftthigh.addOrReplaceChild("leftshin", CubeListBuilder.create().texOffs(83, 123).addBox(-0.5672F, 3.7572F, -0.1204F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.3473F, 10.5461F, -0.9976F, 0.4732F, 0.0F, -0.0424F));

		PartDefinition cube_r107 = leftshin.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(83, 106).addBox(-1.4019F, -5.0022F, -0.5049F, 1.0F, 14.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.4653F, 6.7215F, -0.0683F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r108 = leftshin.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(89, 35).addBox(-1.0F, -0.7F, -2.0F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.016F)), PartPose.offsetAndRotation(0.4328F, 2.2252F, 0.1624F, -0.192F, 0.0F, 0.0F));

		PartDefinition cube_r109 = leftshin.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(131, 0).addBox(-1.0F, -1.8F, -0.6F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.4328F, 3.2573F, -0.4765F, -0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r110 = leftshin.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(125, 21).addBox(-0.1018F, -0.1026F, 0.0282F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4653F, 2.2215F, -1.8683F, 0.2967F, 0.0F, 0.0F));

		PartDefinition cube_r111 = leftshin.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(122, 113).addBox(-0.1018F, -0.1873F, -1.765F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4653F, 3.8215F, 0.7317F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r112 = leftshin.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(122, 129).addBox(-1.0F, -2.5F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.4328F, 13.1592F, -0.3374F, -0.1396F, 0.0F, 0.0F));

		PartDefinition cube_r113 = leftshin.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(129, 109).addBox(-0.1018F, 6.8954F, -0.2512F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4653F, 3.8215F, 0.7317F, -0.0873F, 0.0F, 0.0F));

		PartDefinition leftankle = leftshin.addOrReplaceChild("leftankle", CubeListBuilder.create().texOffs(118, 45).addBox(-1.529F, 0.0843F, -0.3824F, 3.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(117, 96).addBox(-1.529F, 0.0843F, -0.9824F, 3.0F, 6.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.0282F, 15.7806F, -0.12F, -0.6802F, 0.0F, 0.0F));

		PartDefinition leftfoot = leftankle.addOrReplaceChild("leftfoot", CubeListBuilder.create().texOffs(17, 102).addBox(-2.029F, -0.1695F, -2.9994F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.4862F, -0.2121F, 0.7856F, 0.0F, 0.0F));

		PartDefinition lefttoes = leftfoot.addOrReplaceChild("lefttoes", CubeListBuilder.create().texOffs(73, 87).addBox(-2.529F, -0.8558F, -6.0231F, 5.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.6962F, -2.1762F, -0.829F, 0.0F, 0.0F));

		PartDefinition body = hips.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -3.0F, -4.2F, -0.01F, -0.1751F, -0.0412F));

		PartDefinition cube_r114 = body.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(0, 59).addBox(-4.0F, -4.1759F, -9.8724F, 8.0F, 4.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 13.7547F, -16.8428F, -0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r115 = body.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -4.252F, -14.8842F, 8.0F, 4.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 14.3547F, -1.8428F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r116 = body.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(72, 39).mirror().addBox(-9.8986F, -3.0846F, -0.7069F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, -0.2281F, -16.801F, 0.0039F, 0.2873F, -1.4575F));

		PartDefinition cube_r117 = body.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(153, 82).mirror().addBox(-2.0502F, 0.0673F, -0.6931F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, -0.2281F, -16.801F, 0.2309F, 0.1638F, -0.5235F));

		PartDefinition cube_r118 = body.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(143, 87).mirror().addBox(-4.9186F, -0.7221F, -0.7069F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, -0.2281F, -16.801F, 0.15F, 0.246F, -0.9159F));

		PartDefinition cube_r119 = body.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(72, 35).mirror().addBox(-10.8986F, -3.0846F, -0.7069F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.0719F, -19.801F, 0.0039F, 0.2873F, -1.4575F));

		PartDefinition cube_r120 = body.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(153, 63).mirror().addBox(-2.0502F, 0.0673F, -0.6931F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.0719F, -19.801F, 0.2309F, 0.1638F, -0.5235F));

		PartDefinition cube_r121 = body.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(143, 28).mirror().addBox(-4.9186F, -0.7221F, -0.7069F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.0719F, -19.801F, 0.15F, 0.246F, -0.9159F));

		PartDefinition cube_r122 = body.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(142, 109).mirror().addBox(-4.9186F, -0.7221F, -0.7069F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.2719F, -23.801F, 0.1832F, 0.2874F, -0.9072F));

		PartDefinition cube_r123 = body.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(51, 18).mirror().addBox(-10.8986F, -3.0846F, -0.7069F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.2719F, -23.801F, 0.0102F, 0.3393F, -1.4556F));

		PartDefinition cube_r124 = body.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(152, 50).mirror().addBox(-2.0502F, 0.0673F, -0.6931F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.2719F, -23.801F, 0.2771F, 0.1898F, -0.5154F));

		PartDefinition cube_r125 = body.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(141, 46).mirror().addBox(-4.9654F, -0.6946F, -0.0924F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.246F, -2.8587F, 0.0085F, -0.0165F, -1.0703F));

		PartDefinition cube_r126 = body.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(152, 48).mirror().addBox(-2.0789F, 0.1098F, -0.0784F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.246F, -2.8587F, 0.0002F, -0.0252F, -0.6776F));

		PartDefinition cube_r127 = body.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(138, 132).mirror().addBox(-4.887F, -0.7443F, -0.4815F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.046F, -6.2588F, -0.0095F, -0.0056F, -0.9855F));

		PartDefinition cube_r128 = body.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(145, 23).mirror().addBox(-2.028F, 0.0343F, -0.4679F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.046F, -6.2588F, -0.0123F, -0.0082F, -0.5928F));

		PartDefinition cube_r129 = body.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(21, 88).mirror().addBox(-4.8601F, -3.0881F, -0.4815F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.046F, -6.2588F, -0.0054F, -0.0097F, -1.5091F));

		PartDefinition cube_r130 = body.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(137, 64).mirror().addBox(-4.8757F, -0.7506F, -0.6856F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, -0.154F, -9.8588F, 0.0419F, 0.0861F, -0.9498F));

		PartDefinition cube_r131 = body.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(120, 6).mirror().addBox(-2.0214F, 0.0244F, -0.6721F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, -0.154F, -9.8588F, 0.0703F, 0.0568F, -0.5571F));

		PartDefinition cube_r132 = body.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(137, 66).mirror().addBox(-6.8472F, -3.0879F, -0.6856F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, -0.154F, -9.8588F, -0.0068F, 0.0955F, -1.4755F));

		PartDefinition cube_r133 = body.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(138, 130).mirror().addBox(-4.9362F, -0.711F, -0.6063F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, -0.354F, -13.3588F, 0.0665F, 0.133F, -0.9311F));

		PartDefinition cube_r134 = body.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(120, 59).mirror().addBox(-2.0616F, 0.0841F, -0.5924F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, -0.354F, -13.3588F, 0.111F, 0.0908F, -0.5381F));

		PartDefinition cube_r135 = body.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(97, 83).mirror().addBox(-8.9194F, -3.0838F, -0.6063F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, -0.354F, -13.3588F, -0.0093F, 0.1483F, -1.4598F));

		PartDefinition cube_r136 = body.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(72, 39).addBox(3.8986F, -3.0846F, -0.7069F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -0.2281F, -16.801F, 0.0039F, -0.2873F, 1.4575F));

		PartDefinition cube_r137 = body.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(143, 87).addBox(1.9186F, -0.7221F, -0.7069F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -0.2281F, -16.801F, 0.15F, -0.246F, 0.9159F));

		PartDefinition cube_r138 = body.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(153, 82).addBox(0.0502F, 0.0673F, -0.6931F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -0.2281F, -16.801F, 0.2309F, -0.1638F, 0.5235F));

		PartDefinition cube_r139 = body.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(35, 41).addBox(-1.0F, -0.3443F, -6.1957F, 2.0F, 2.0F, 15.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.6F, -8.8F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r140 = body.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(141, 46).addBox(1.9655F, -0.6946F, -0.0924F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.246F, -2.8587F, 0.0085F, 0.0165F, 1.0703F));

		PartDefinition cube_r141 = body.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(152, 48).addBox(0.0789F, 0.1098F, -0.0784F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.246F, -2.8587F, 0.0002F, 0.0252F, 0.6776F));

		PartDefinition cube_r142 = body.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(138, 132).addBox(1.887F, -0.7443F, -0.4815F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.046F, -6.2588F, -0.0095F, 0.0056F, 0.9855F));

		PartDefinition cube_r143 = body.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(145, 23).addBox(0.028F, 0.0343F, -0.4679F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.046F, -6.2588F, -0.0123F, 0.0082F, 0.5928F));

		PartDefinition cube_r144 = body.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(21, 88).addBox(3.8601F, -3.0881F, -0.4815F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.046F, -6.2588F, -0.0054F, 0.0097F, 1.5091F));

		PartDefinition cube_r145 = body.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(137, 64).addBox(1.8757F, -0.7506F, -0.6856F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -0.154F, -9.8588F, 0.0419F, -0.0861F, 0.9498F));

		PartDefinition cube_r146 = body.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(120, 6).addBox(0.0214F, 0.0244F, -0.6721F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -0.154F, -9.8588F, 0.0703F, -0.0568F, 0.5571F));

		PartDefinition cube_r147 = body.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(137, 66).addBox(3.8472F, -3.0879F, -0.6856F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -0.154F, -9.8588F, -0.0068F, -0.0955F, 1.4755F));

		PartDefinition cube_r148 = body.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(27, 147).addBox(-0.002F, -5.5948F, -0.8917F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -26.4894F, -0.5387F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r149 = body.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(6, 148).addBox(-0.003F, -5.6227F, 0.0081F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -26.4894F, -2.1387F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r150 = body.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(73, 136).addBox(0.006F, -4.8293F, -0.1503F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -0.4894F, -3.4387F, 0.2094F, 0.0F, 0.0F));

		PartDefinition cube_r151 = body.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(105, 113).addBox(0.0F, -12.9757F, -0.9964F, 0.0F, 13.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.003F, -13.493F, -0.7447F, -0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r152 = body.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(13, 106).addBox(0.0F, 0.0421F, 0.0441F, 0.0F, 15.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -26.6894F, -2.1387F, -0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r153 = body.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(121, 152).addBox(0.0F, -1.0F, -1.1F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -5.7945F, -3.3992F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r154 = body.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(64, 145).addBox(0.009F, -13.1359F, -1.3898F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -0.4894F, -2.9387F, -0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r155 = body.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(87, 158).addBox(0.006F, -7.912F, -4.2097F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -0.4894F, -2.9387F, -0.4974F, 0.0F, 0.0F));

		PartDefinition cube_r156 = body.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(8, 139).addBox(0.0F, -3.5F, -0.4F, 0.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.002F, -9.5725F, -2.6996F, -0.2705F, 0.0F, 0.0F));

		PartDefinition cube_r157 = body.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(152, 84).addBox(0.006F, -1.8487F, -1.9983F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -5.8894F, -1.5387F, -0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r158 = body.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(129, 134).addBox(0.003F, -0.1442F, -1.9985F, 0.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -5.7894F, -1.5387F, 0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r159 = body.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(63, 160).addBox(0.0F, -1.0F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.497F, -2.2885F, 0.2793F, 0.0F, 0.0F));

		PartDefinition cube_r160 = body.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(160, 62).addBox(0.003F, -7.3149F, 3.6091F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -0.9894F, -5.9387F, 0.6021F, 0.0F, 0.0F));

		PartDefinition cube_r161 = body.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(108, 134).addBox(0.003F, -5.0817F, -1.0892F, 0.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -0.9894F, -5.9387F, -0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r162 = body.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(73, 152).addBox(0.006F, -6.7306F, 0.0299F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -0.9894F, -5.9387F, 0.1833F, 0.0F, 0.0F));

		PartDefinition cube_r163 = body.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(0, 139).addBox(0.001F, -4.5093F, -1.4108F, 0.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -8.3894F, -5.9387F, -0.1833F, 0.0F, 0.0F));

		PartDefinition cube_r164 = body.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(84, 158).addBox(0.006F, -7.55F, -4.3183F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -0.9894F, -5.9387F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r165 = body.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(129, 151).addBox(0.009F, -4.2723F, -0.6326F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -8.3894F, -5.9387F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r166 = body.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(152, 110).addBox(0.0F, -0.0355F, -0.0236F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -6.7894F, -8.1387F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r167 = body.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(102, 107).addBox(0.0F, -14.0968F, -1.3502F, 0.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -12.6894F, -5.1387F, 0.096F, 0.0F, 0.0F));

		PartDefinition cube_r168 = body.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(27, 109).addBox(0.006F, -13.9355F, -1.0317F, 0.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -12.6894F, -5.1387F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r169 = body.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(14, 139).addBox(0.006F, -0.1201F, -0.027F, 0.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -4.7894F, -8.2387F, 0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r170 = body.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(142, 102).addBox(-0.002F, -3.631F, -1.8149F, 0.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -26.4894F, -5.9387F, 0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r171 = body.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(138, 123).addBox(-0.002F, 1.9127F, -1.5541F, 0.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -31.8894F, -12.3387F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r172 = body.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(116, 151).addBox(0.009F, -3.592F, 1.8865F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -0.9894F, -10.6387F, 0.7156F, 0.0F, 0.0F));

		PartDefinition cube_r173 = body.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(50, 107).addBox(0.006F, -25.3763F, 1.9734F, 0.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -0.9894F, -10.6387F, 0.1484F, 0.0F, 0.0F));

		PartDefinition cube_r174 = body.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(53, 107).addBox(0.0F, -25.3646F, 2.2496F, 0.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -0.9894F, -10.6387F, 0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r175 = body.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(152, 31).addBox(0.0F, -6.0567F, -0.2782F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -0.9894F, -10.6387F, 0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r176 = body.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(126, 151).addBox(0.009F, -11.6077F, 0.776F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -0.9894F, -10.6387F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r177 = body.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(158, 77).addBox(0.006F, -7.8514F, -3.6865F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -0.9894F, -10.6387F, -0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r178 = body.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(103, 144).addBox(0.001F, -11.9395F, -0.6469F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -0.9894F, -10.6387F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r179 = body.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(152, 67).addBox(0.006F, -6.6392F, 0.7239F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -0.9894F, -10.6387F, 0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r180 = body.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(68, 134).addBox(0.003F, -5.1366F, -0.3914F, 0.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -0.9894F, -10.6387F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r181 = body.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(55, 160).addBox(0.003F, -6.9491F, 4.206F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -0.9894F, -10.6387F, 0.5498F, 0.0F, 0.0F));

		PartDefinition cube_r182 = body.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(47, 160).addBox(0.003F, -6.8882F, 4.2853F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -0.9894F, -14.1387F, 0.6545F, 0.0F, 0.0F));

		PartDefinition cube_r183 = body.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(103, 128).addBox(0.003F, -5.134F, -0.2914F, 0.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -0.9894F, -14.1387F, 0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r184 = body.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(150, 122).addBox(0.006F, -6.6159F, 0.8212F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -0.9894F, -14.1387F, 0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r185 = body.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(73, 144).addBox(0.0F, -2.5F, -0.6F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.002F, -10.4084F, -14.6618F, 0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r186 = body.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(158, 72).addBox(0.0F, -1.9F, -0.9F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.003F, -7.5296F, -14.6788F, -0.3403F, 0.0F, 0.0F));

		PartDefinition cube_r187 = body.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(151, 56).addBox(0.009F, -4.6698F, -0.1598F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -7.9894F, -14.1387F, 0.1484F, 0.0F, 0.0F));

		PartDefinition cube_r188 = body.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(151, 93).addBox(0.006F, -0.0497F, -0.006F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -4.7894F, -15.3387F, 0.8203F, 0.0F, 0.0F));

		PartDefinition cube_r189 = body.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(151, 43).addBox(0.0F, -7.4797F, 0.2066F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, 0.5106F, -14.1387F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r190 = body.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(119, 104).addBox(0.0F, 0.0142F, -0.0888F, 0.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -23.9894F, -18.8387F, 0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r191 = body.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(119, 118).addBox(0.006F, -11.9271F, -0.8843F, 0.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -12.7894F, -14.1387F, 0.2531F, 0.0F, 0.0F));

		PartDefinition cube_r192 = body.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(127, 39).addBox(-0.002F, -6.9664F, -0.1168F, 0.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -23.8894F, -18.7387F, 0.2443F, 0.0F, 0.0F));

		PartDefinition cube_r193 = body.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(138, 116).addBox(-0.002F, -2.4F, -1.0F, 0.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.003F, -24.8894F, -24.5387F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r194 = body.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(36, 118).addBox(-0.003F, -12.175F, 0.0314F, 0.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -12.1741F, -19.7423F, 0.4625F, 0.0F, 0.0F));

		PartDefinition cube_r195 = body.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(33, 118).addBox(0.003F, -11.8651F, -0.9297F, 0.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -12.7741F, -18.8423F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r196 = body.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(52, 144).addBox(-0.003F, -0.1262F, -0.0885F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.4741F, -19.1423F, 0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r197 = body.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(44, 160).addBox(0.0F, 0.0444F, -1.0106F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.003F, -8.193F, -16.8407F, 0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r198 = body.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(160, 27).addBox(-0.003F, -1.1F, -1.1F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.003F, -8.8929F, -17.3407F, 0.7243F, 0.0F, 0.0F));

		PartDefinition cube_r199 = body.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(41, 158).addBox(0.003F, -3.0262F, -0.0885F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -7.4741F, -19.1423F, -0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r200 = body.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(42, 151).addBox(-0.002F, -0.3788F, -1.1417F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(151, 36).addBox(0.006F, -0.0788F, -0.9417F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -12.5741F, -18.7423F, 0.3229F, 0.0F, 0.0F));

		PartDefinition cube_r201 = body.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(133, 87).addBox(0.0F, -5.2196F, 0.0218F, 0.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8741F, -17.8423F, 0.096F, 0.0F, 0.0F));

		PartDefinition cube_r202 = body.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(136, 150).addBox(-0.003F, -0.0226F, -0.5489F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -23.5741F, -29.1423F, 0.4276F, 0.0F, 0.0F));

		PartDefinition cube_r203 = body.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(3, 144).addBox(0.003F, -0.0611F, -0.9721F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -16.7741F, -25.1423F, 0.4276F, 0.0F, 0.0F));

		PartDefinition cube_r204 = body.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(157, 155).addBox(0.0F, 4.8231F, -1.2521F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -23.5741F, -29.1423F, 0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r205 = body.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(23, 151).addBox(0.006F, -4.9331F, -1.0208F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -6.8741F, -20.7423F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r206 = body.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(23, 158).addBox(0.003F, -5.952F, -0.692F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.3741F, -21.7423F, 0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r207 = body.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(3, 127).addBox(0.0F, -6.1929F, -0.8603F, 0.0F, 7.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5741F, -20.1423F, 0.2705F, 0.0F, 0.0F));

		PartDefinition cube_r208 = body.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(146, 146).addBox(0.0F, -3.0929F, -0.8603F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2741F, -24.1423F, 0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r209 = body.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(29, 156).addBox(0.003F, -3.9999F, -0.003F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.6741F, -26.2423F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r210 = body.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(130, 143).addBox(0.003F, -0.0237F, -1.0008F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.003F, -8.6535F, -25.9574F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r211 = body.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(135, 157).addBox(-0.003F, -2.074F, -0.4699F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.0741F, -24.8423F, 0.4974F, 0.0F, 0.0F));

		PartDefinition cube_r212 = body.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(133, 150).addBox(0.0F, -4.995F, -0.8936F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.5741F, -26.0423F, 0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r213 = body.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(28, 138).addBox(-0.003F, -6.9437F, 0.1009F, 0.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -12.2741F, -29.6423F, 0.4276F, 0.0F, 0.0F));

		PartDefinition cube_r214 = body.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(138, 130).addBox(1.9362F, -0.711F, -0.6063F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -0.354F, -13.3588F, 0.0665F, -0.133F, 0.9311F));

		PartDefinition cube_r215 = body.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(143, 28).addBox(1.9186F, -0.7221F, -0.7069F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.0719F, -19.801F, 0.15F, -0.246F, 0.9159F));

		PartDefinition cube_r216 = body.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(153, 63).addBox(0.0502F, 0.0673F, -0.6931F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.0719F, -19.801F, 0.2309F, -0.1638F, 0.5235F));

		PartDefinition cube_r217 = body.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(72, 35).addBox(3.8986F, -3.0846F, -0.7069F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.0719F, -19.801F, 0.0039F, -0.2873F, 1.4575F));

		PartDefinition cube_r218 = body.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(142, 109).addBox(1.9186F, -0.7221F, -0.7069F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.2719F, -23.801F, 0.1832F, -0.2874F, 0.9072F));

		PartDefinition cube_r219 = body.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(51, 18).addBox(3.8986F, -3.0846F, -0.7069F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.2719F, -23.801F, 0.0102F, -0.3393F, 1.4556F));

		PartDefinition cube_r220 = body.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(152, 50).addBox(0.0502F, 0.0673F, -0.6931F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.2719F, -23.801F, 0.2771F, -0.1898F, 0.5154F));

		PartDefinition cube_r221 = body.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(120, 59).addBox(0.0616F, 0.0841F, -0.5924F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -0.354F, -13.3588F, 0.111F, -0.0908F, 0.5381F));

		PartDefinition cube_r222 = body.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(97, 83).addBox(3.9194F, -3.0838F, -0.6063F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, -0.354F, -13.3588F, -0.0093F, -0.1483F, 1.4598F));

		PartDefinition cube_r223 = body.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(70, 73).addBox(-1.0F, -0.3338F, -10.8959F, 2.0F, 2.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.9F, -15.1F, 0.0873F, 0.0F, 0.0F));

		PartDefinition chest = body.addOrReplaceChild("chest", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.2929F, -25.9521F, -0.1523F, -0.1349F, -0.0288F));

		PartDefinition cube_r224 = chest.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(154, 155).addBox(0.003F, -6.9357F, 0.305F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.067F, -1.5901F, 0.5498F, 0.0F, 0.0F));

		PartDefinition cube_r225 = chest.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(81, 150).addBox(0.0F, -15.6675F, 2.0425F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.067F, -1.5901F, 0.7592F, 0.0F, 0.0F));

		PartDefinition cube_r226 = chest.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(0, 156).addBox(0.0F, -10.8109F, 1.4818F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.067F, -1.5901F, 0.7069F, 0.0F, 0.0F));

		PartDefinition cube_r227 = chest.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(6, 156).addBox(-0.003F, -6.5365F, 2.3969F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.067F, -1.5901F, 0.8465F, 0.0F, 0.0F));

		PartDefinition cube_r228 = chest.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(138, 87).addBox(0.0F, -4.0929F, -0.8603F, 0.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.067F, -1.5901F, 0.1833F, 0.0F, 0.0F));

		PartDefinition cube_r229 = chest.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(155, 117).addBox(-0.002F, -0.0373F, -0.0113F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -5.167F, -7.7901F, 0.4276F, 0.0F, 0.0F));

		PartDefinition cube_r230 = chest.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(95, 128).addBox(0.002F, 0.0155F, -0.4186F, 0.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -8.967F, -10.8901F, 0.7418F, 0.0F, 0.0F));

		PartDefinition cube_r231 = chest.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(155, 103).addBox(-0.003F, -3.9751F, -1.0426F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.267F, -4.1901F, 0.829F, 0.0F, 0.0F));

		PartDefinition cube_r232 = chest.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(3, 137).addBox(0.0F, -4.2631F, -0.0771F, 0.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.133F, -5.8901F, 0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r233 = chest.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(11, 123).mirror().addBox(-0.0025F, -0.1883F, -0.5786F, 0.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.1089F, 10.9336F, -2.3613F, 2.035F, 0.2183F, -1.5872F));

		PartDefinition cube_r234 = chest.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(118, 61).mirror().addBox(-0.8957F, -2.2266F, -1.1635F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.3045F, 9.5669F, -9.5282F, 0.7472F, -0.4058F, -1.1256F));

		PartDefinition cube_r235 = chest.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(126, 96).mirror().addBox(-1.2933F, -2.4492F, -2.0013F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-3.6913F, 8.435F, -8.3392F, 0.4607F, -0.352F, -0.5639F));

		PartDefinition cube_r236 = chest.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(132, 44).mirror().addBox(-5.0F, -0.3F, -3.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(132, 44).addBox(6.2F, -0.3F, -3.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1F, 4.6916F, -6.7371F, 0.7941F, 0.0F, 0.0F));

		PartDefinition cube_r237 = chest.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(103, 12).mirror().addBox(-0.9962F, 0.0294F, -0.0022F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-5.1F, 3.0916F, -6.0371F, 0.7087F, 0.0663F, 0.0568F));

		PartDefinition cube_r238 = chest.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(153, 65).mirror().addBox(-2.0041F, 0.0486F, -0.5316F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 2.3791F, -9.4489F, 0.5153F, 0.315F, -0.6472F));

		PartDefinition cube_r239 = chest.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(135, 100).mirror().addBox(-7.8566F, -3.0601F, -0.5451F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 2.3791F, -9.4489F, 0.0433F, 0.5998F, -1.6322F));

		PartDefinition cube_r240 = chest.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(143, 30).mirror().addBox(-4.87F, -0.7219F, -0.5451F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 2.3791F, -9.4489F, 0.363F, 0.4904F, -1.0302F));

		PartDefinition cube_r241 = chest.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(143, 26).mirror().addBox(-4.87F, -0.7219F, -0.5451F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 1.8791F, -7.2489F, 0.3235F, 0.4302F, -1.0478F));

		PartDefinition cube_r242 = chest.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(97, 85).mirror().addBox(-8.8566F, -3.0601F, -0.5451F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 1.8791F, -7.2489F, 0.0483F, 0.5302F, -1.6295F));

		PartDefinition cube_r243 = chest.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(152, 115).mirror().addBox(-2.0041F, 0.0486F, -0.5316F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 1.8791F, -7.2489F, 0.4574F, 0.2724F, -0.664F));

		PartDefinition cube_r244 = chest.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(143, 21).mirror().addBox(-4.8159F, -0.7781F, -0.6222F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 1.2791F, -4.6489F, 0.3134F, 0.4362F, -0.9654F));

		PartDefinition cube_r245 = chest.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(72, 37).mirror().addBox(-9.7816F, -3.0818F, -0.6222F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 1.2791F, -4.6489F, 0.0356F, 0.5301F, -1.5493F));

		PartDefinition cube_r246 = chest.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(152, 91).mirror().addBox(-1.9762F, -0.0239F, -0.609F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 1.2791F, -4.6489F, 0.4509F, 0.2814F, -0.5791F));

		PartDefinition cube_r247 = chest.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(143, 19).mirror().addBox(-4.7693F, -0.819F, -1.0651F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.3791F, -0.7489F, 0.2755F, 0.3966F, -0.9286F));

		PartDefinition cube_r248 = chest.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(51, 20).mirror().addBox(-10.7208F, -3.0939F, -1.0651F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.3791F, -0.7489F, 0.0272F, 0.478F, -1.5013F));

		PartDefinition cube_r249 = chest.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(152, 89).mirror().addBox(-1.9517F, -0.0789F, -1.0522F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 0.3791F, -0.7489F, 0.4021F, 0.2578F, -0.54F));

		PartDefinition cube_r250 = chest.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(0, 106).mirror().addBox(-5.0F, -0.3F, -3.2F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.005F)).mirror(false)
				.texOffs(0, 106).addBox(6.2F, -0.3F, -3.2F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-1.1F, 4.6916F, -6.7371F, 0.9687F, 0.0F, 0.0F));

		PartDefinition cube_r251 = chest.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(124, 89).mirror().addBox(-1.0934F, -1.5F, -1.3912F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-4.1544F, 8.2085F, -8.1835F, 1.0716F, -0.352F, -0.5639F));

		PartDefinition cube_r252 = chest.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(108, 126).mirror().addBox(-0.8957F, -2.4936F, 0.4316F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-1.3045F, 9.5669F, -9.5282F, 1.4017F, -0.4058F, -1.1256F));

		PartDefinition cube_r253 = chest.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(78, 136).mirror().addBox(-0.0895F, -0.0493F, -0.4073F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.1089F, 10.9336F, -3.1613F, 2.1365F, 0.187F, -1.6031F));

		PartDefinition cube_r254 = chest.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(101, 152).mirror().addBox(0.0817F, 0.3646F, -1.0405F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.7089F, 11.2336F, -4.1613F, 2.3707F, 0.2431F, -1.4659F));

		PartDefinition cube_r255 = chest.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(60, 156).mirror().addBox(0.0773F, -0.4272F, -0.4298F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.7089F, 11.2336F, -4.1613F, 2.7175F, 0.4017F, -1.2882F));

		PartDefinition cube_r256 = chest.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(143, 30).addBox(1.8699F, -0.7219F, -0.5451F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 2.3791F, -9.4489F, 0.363F, -0.4904F, 1.0302F));

		PartDefinition cube_r257 = chest.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(135, 100).addBox(3.8566F, -3.0601F, -0.5451F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 2.3791F, -9.4489F, 0.0433F, -0.5998F, 1.6322F));

		PartDefinition cube_r258 = chest.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(153, 65).addBox(0.0041F, 0.0486F, -0.5316F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 2.3791F, -9.4489F, 0.5153F, -0.315F, 0.6472F));

		PartDefinition cube_r259 = chest.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(143, 26).addBox(1.8699F, -0.7219F, -0.5451F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 1.8791F, -7.2489F, 0.3235F, -0.4302F, 1.0478F));

		PartDefinition cube_r260 = chest.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(97, 85).addBox(3.8566F, -3.0601F, -0.5451F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 1.8791F, -7.2489F, 0.0483F, -0.5302F, 1.6295F));

		PartDefinition cube_r261 = chest.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(152, 115).addBox(0.0041F, 0.0486F, -0.5316F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 1.8791F, -7.2489F, 0.4574F, -0.2724F, 0.664F));

		PartDefinition cube_r262 = chest.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(143, 21).addBox(1.8159F, -0.7781F, -0.6222F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 1.2791F, -4.6489F, 0.3134F, -0.4362F, 0.9654F));

		PartDefinition cube_r263 = chest.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(72, 37).addBox(3.7816F, -3.0818F, -0.6222F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 1.2791F, -4.6489F, 0.0356F, -0.5301F, 1.5493F));

		PartDefinition cube_r264 = chest.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(152, 91).addBox(-0.0238F, -0.0239F, -0.609F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 1.2791F, -4.6489F, 0.4509F, -0.2814F, 0.5791F));

		PartDefinition cube_r265 = chest.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(143, 19).addBox(1.7693F, -0.819F, -1.0651F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.3791F, -0.7489F, 0.2755F, -0.3966F, 0.9286F));

		PartDefinition cube_r266 = chest.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(51, 20).addBox(3.7208F, -3.0939F, -1.0651F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.3791F, -0.7489F, 0.0272F, -0.478F, 1.5013F));

		PartDefinition cube_r267 = chest.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(152, 89).addBox(-0.0483F, -0.0789F, -1.0522F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 0.3791F, -0.7489F, 0.4021F, -0.2578F, 0.54F));

		PartDefinition cube_r268 = chest.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(132, 157).addBox(0.0F, -2.9893F, -0.9798F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.433F, -8.8901F, 0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r269 = chest.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(70, 150).addBox(-0.002F, -3.0326F, -1.0487F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.167F, -7.3901F, 0.5149F, 0.0F, 0.0F));

		PartDefinition cube_r270 = chest.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(160, 23).addBox(0.002F, -1.4718F, -0.9754F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.933F, -6.8901F, -0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r271 = chest.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(107, 154).addBox(0.0F, -3.1718F, -0.9754F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.933F, -6.8901F, 0.1833F, 0.0F, 0.0F));

		PartDefinition cube_r272 = chest.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(103, 12).addBox(-0.0038F, 0.0294F, -0.0022F, 1.0F, 2.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.1F, 3.0916F, -6.0371F, 0.7087F, -0.0663F, -0.0568F));

		PartDefinition cube_r273 = chest.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(126, 96).addBox(0.2933F, -2.4492F, -2.0013F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.6913F, 8.435F, -8.3392F, 0.4607F, 0.352F, 0.5639F));

		PartDefinition cube_r274 = chest.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(124, 89).addBox(0.0934F, -1.5F, -1.3912F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(4.1544F, 8.2085F, -8.1835F, 1.0716F, 0.352F, 0.5639F));

		PartDefinition cube_r275 = chest.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(118, 61).addBox(-0.1043F, -2.2266F, -1.1635F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3045F, 9.5669F, -9.5282F, 0.7472F, 0.4058F, 1.1256F));

		PartDefinition cube_r276 = chest.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(108, 126).addBox(-0.1043F, -2.4936F, 0.4316F, 1.0F, 5.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(1.3045F, 9.5669F, -9.5282F, 1.4017F, 0.4058F, 1.1256F));

		PartDefinition cube_r277 = chest.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(11, 123).addBox(0.0025F, -0.1883F, -0.5786F, 0.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1089F, 10.9336F, -2.3613F, 2.035F, -0.2183F, 1.5872F));

		PartDefinition cube_r278 = chest.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(78, 136).addBox(0.0895F, -0.0493F, -0.4073F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1089F, 10.9336F, -3.1613F, 2.1365F, -0.187F, 1.6031F));

		PartDefinition cube_r279 = chest.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(101, 152).addBox(-0.0817F, 0.3646F, -1.0405F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7089F, 11.2336F, -4.1613F, 2.3707F, -0.2431F, 1.4659F));

		PartDefinition cube_r280 = chest.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(60, 156).addBox(-0.0773F, -0.4272F, -0.4298F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7089F, 11.2336F, -4.1613F, 2.7175F, -0.4017F, 1.2882F));

		PartDefinition cube_r281 = chest.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(132, 75).addBox(-0.5F, 0.4F, 0.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F))
				.texOffs(112, 69).addBox(-1.0F, 0.4F, -3.5F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 10.3188F, -5.3643F, -0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r282 = chest.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(0, 74).addBox(-1.0F, -0.029F, -2.2955F, 2.0F, 2.0F, 11.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 1.333F, -8.5901F, 0.2182F, 0.0F, 0.0F));

		PartDefinition rightupperarm = chest.addOrReplaceChild("rightupperarm", CubeListBuilder.create(), PartPose.offsetAndRotation(5.2409F, 9.5951F, -6.5735F, 0.3783F, -0.2537F, -0.6675F));

		PartDefinition cube_r283 = rightupperarm.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(157, 11).addBox(-0.5F, -0.6F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.7074F, 2.8545F, -0.9067F, 1.117F, -0.5411F, 0.0F));

		PartDefinition cube_r284 = rightupperarm.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(131, 121).addBox(-0.5F, -1.8025F, -0.9687F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2799F, 1.2807F, -0.1953F, -0.1571F, -0.5411F, 0.0F));

		PartDefinition cube_r285 = rightupperarm.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(134, 136).addBox(-0.5F, 1.0F, -1.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.004F))
				.texOffs(121, 146).addBox(-0.5F, -3.0F, -0.4F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2799F, 6.4389F, 0.2865F, 0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r286 = rightupperarm.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(147, 0).addBox(-0.5F, -2.7F, -0.9F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.2799F, 6.4389F, 0.2865F, 0.0873F, 0.0F, 0.0F));

		PartDefinition rightlowerarm = rightupperarm.addOrReplaceChild("rightlowerarm", CubeListBuilder.create().texOffs(139, 154).addBox(-0.996F, 1.3782F, -1.4129F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F))
				.texOffs(86, 149).addBox(-0.996F, -0.3218F, 0.2871F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(144, 59).addBox(-0.996F, 2.6782F, -0.1129F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3221F, 10.4607F, -0.8235F, -0.9986F, -0.4156F, 0.3079F));

		PartDefinition cube_r287 = rightlowerarm.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(146, 134).addBox(-0.5F, -0.6F, -1.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.496F, -0.8218F, 1.2871F, 0.7679F, 0.0F, 0.0F));

		PartDefinition cube_r288 = rightlowerarm.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(145, 32).addBox(-0.5F, -1.0F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.496F, -0.8218F, 1.2871F, 0.5061F, 0.0F, 0.0F));

		PartDefinition cube_r289 = rightlowerarm.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(156, 146).addBox(-1.0293F, -1.8247F, -0.8759F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0332F, 1.3317F, -0.5358F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r290 = rightlowerarm.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(116, 156).addBox(12.7707F, -2.3536F, 0.7228F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-13.7668F, 2.0317F, -2.0358F, 0.1745F, 0.0F, 0.0F));

		PartDefinition righthand = rightlowerarm.addOrReplaceChild("righthand", CubeListBuilder.create().texOffs(68, 121).addBox(-1.2068F, 0.2228F, -1.3144F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1483F, 3.6598F, -0.1985F, 0.0F, 0.0F, 0.1698F));

		PartDefinition rightouterfingers = righthand.addOrReplaceChild("rightouterfingers", CubeListBuilder.create().texOffs(116, 21).addBox(-1.2339F, 0.0216F, -1.5144F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0166F, 3.167F, 0.2F, 0.0F, 0.0F, 0.3821F));

		PartDefinition rightthumb = righthand.addOrReplaceChild("rightthumb", CubeListBuilder.create().texOffs(106, 149).addBox(-0.8319F, -0.0409F, -0.4248F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5907F, 0.2958F, -1.1037F, -0.5308F, 0.0F, 0.2122F));

		PartDefinition rightthumbclaw = rightthumb.addOrReplaceChild("rightthumbclaw", CubeListBuilder.create().texOffs(39, 138).addBox(-1.5722F, 1.3754F, -6.6728F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6055F, 1.5369F, 6.2759F, -0.0213F, 0.0F, 0.6793F));

		PartDefinition leftupperarm = chest.addOrReplaceChild("leftupperarm", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.2409F, 9.5951F, -6.5735F, 0.0219F, 0.5959F, 0.6709F));

		PartDefinition cube_r291 = leftupperarm.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(15, 157).addBox(-0.5F, -0.6F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.7074F, 2.8545F, -0.9067F, 1.117F, 0.5411F, 0.0F));

		PartDefinition cube_r292 = leftupperarm.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(14, 132).addBox(-0.5F, -1.8025F, -0.9687F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2799F, 1.2807F, -0.1953F, -0.1571F, 0.5411F, 0.0F));

		PartDefinition cube_r293 = leftupperarm.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(137, 59).addBox(-0.5F, 1.0F, -1.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.004F))
				.texOffs(147, 12).addBox(-0.5F, -3.0F, -0.4F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2799F, 6.4389F, 0.2865F, 0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r294 = leftupperarm.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(147, 102).addBox(-0.5F, -2.7F, -0.9F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.2799F, 6.4389F, 0.2865F, 0.0873F, 0.0F, 0.0F));

		PartDefinition leftlowerarm = leftupperarm.addOrReplaceChild("leftlowerarm", CubeListBuilder.create().texOffs(156, 43).addBox(-0.004F, 1.3782F, -1.4129F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F))
				.texOffs(96, 149).addBox(-0.004F, -0.3218F, 0.2871F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(146, 63).addBox(-0.004F, 2.6782F, -0.1129F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3221F, 10.4607F, -0.8235F, -0.8949F, 0.2491F, -0.1345F));

		PartDefinition cube_r295 = leftlowerarm.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(146, 142).addBox(-0.5F, -0.6F, -1.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.496F, -0.8218F, 1.2871F, 0.7679F, 0.0F, 0.0F));

		PartDefinition cube_r296 = leftlowerarm.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(145, 111).addBox(-0.5F, -1.0F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.496F, -0.8218F, 1.2871F, 0.5061F, 0.0F, 0.0F));

		PartDefinition cube_r297 = leftlowerarm.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(157, 0).addBox(0.0293F, -1.8247F, -0.8759F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.0332F, 1.3317F, -0.5358F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r298 = leftlowerarm.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(156, 137).addBox(-13.7707F, -2.3536F, 0.7228F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(13.7668F, 2.0317F, -2.0358F, 0.1745F, 0.0F, 0.0F));

		PartDefinition lefthand = leftlowerarm.addOrReplaceChild("lefthand", CubeListBuilder.create().texOffs(91, 121).addBox(0.2068F, 0.2228F, -1.3144F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1483F, 3.6598F, -0.1985F, 0.0F, 0.0F, -0.1698F));

		PartDefinition leftouterfingers = lefthand.addOrReplaceChild("leftouterfingers", CubeListBuilder.create().texOffs(39, 116).addBox(0.2339F, 0.0216F, -1.5144F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0166F, 3.167F, 0.2F, 0.0F, 0.0F, -0.3821F));

		PartDefinition leftthumb = lefthand.addOrReplaceChild("leftthumb", CubeListBuilder.create().texOffs(140, 149).addBox(-0.1681F, -0.0409F, -0.4248F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5907F, 0.2958F, -1.1037F, -0.5308F, 0.0F, -0.2122F));

		PartDefinition leftthumbclaw = leftthumb.addOrReplaceChild("leftthumbclaw", CubeListBuilder.create().texOffs(134, 141).addBox(-0.4278F, 1.3754F, -6.6728F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6055F, 1.5369F, 6.2759F, -0.0213F, 0.0F, -0.6793F));

		PartDefinition neck5 = chest.addOrReplaceChild("neck5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 2.633F, -10.4901F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r299 = neck5.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(157, 127).addBox(-0.5F, -2.8186F, -0.8148F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.9F, 0.3F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r300 = neck5.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(121, 157).addBox(-0.5F, -2.5008F, -0.7786F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -1.3F, -1.7F, -0.1396F, 0.0F, 0.0F));

		PartDefinition cube_r301 = neck5.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(74, 157).addBox(-0.5F, -2.5286F, 0.8866F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(0, 88).addBox(-1.5F, -0.1286F, -2.1134F, 2.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -2.0F, -5.3F, -0.2269F, 0.0F, 0.0F));

		PartDefinition cube_r302 = neck5.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(71, 157).addBox(-0.5F, -2.3663F, -0.0265F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -2.5F, -6.3F, -0.4538F, 0.0F, 0.0F));

		PartDefinition cube_r303 = neck5.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(143, 116).mirror().addBox(-4.0694F, -0.865F, -0.5011F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -1.354F, -6.2087F, 0.4005F, 0.4756F, -1.2721F));

		PartDefinition cube_r304 = neck5.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(154, 60).mirror().addBox(-1.319F, -0.39F, -0.4929F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -1.354F, -6.2087F, 0.5418F, 0.289F, -0.8986F));

		PartDefinition cube_r305 = neck5.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(154, 58).mirror().addBox(-5.0917F, -2.7839F, -0.5011F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -1.354F, -6.2087F, 0.0868F, 0.6063F, -1.8668F));

		PartDefinition cube_r306 = neck5.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(154, 56).mirror().addBox(-1.319F, -0.39F, -0.4929F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.754F, -4.2087F, 0.5193F, 0.2616F, -0.9047F));

		PartDefinition cube_r307 = neck5.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(143, 91).mirror().addBox(-4.0694F, -0.865F, -0.5011F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.754F, -4.2087F, 0.3891F, 0.4422F, -1.2771F));

		PartDefinition cube_r308 = neck5.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(154, 41).mirror().addBox(-5.0917F, -2.7839F, -0.5011F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.754F, -4.2087F, 0.0989F, 0.5729F, -1.8601F));

		PartDefinition cube_r309 = neck5.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(153, 144).mirror().addBox(-1.5928F, -0.3427F, -0.3231F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.254F, -2.4087F, 0.5465F, 0.3337F, -0.6895F));

		PartDefinition cube_r310 = neck5.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(143, 89).mirror().addBox(-6.2968F, -2.9731F, -0.3332F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.254F, -2.4087F, 0.0441F, 0.6349F, -1.684F));

		PartDefinition cube_r311 = neck5.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(138, 94).mirror().addBox(-4.3417F, -0.9263F, -0.3332F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.254F, -2.4087F, 0.3864F, 0.5189F, -1.0711F));

		PartDefinition cube_r312 = neck5.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(154, 58).addBox(3.0917F, -2.7839F, -0.5011F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -1.354F, -6.2087F, 0.0868F, -0.6063F, 1.8668F));

		PartDefinition cube_r313 = neck5.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(154, 60).addBox(-0.681F, -0.39F, -0.4929F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -1.354F, -6.2087F, 0.5418F, -0.289F, 0.8986F));

		PartDefinition cube_r314 = neck5.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(143, 116).addBox(1.0694F, -0.865F, -0.5011F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -1.354F, -6.2087F, 0.4005F, -0.4756F, 1.2721F));

		PartDefinition cube_r315 = neck5.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(154, 56).addBox(-0.681F, -0.39F, -0.4929F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.754F, -4.2087F, 0.5193F, -0.2616F, 0.9047F));

		PartDefinition cube_r316 = neck5.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(143, 91).addBox(1.0694F, -0.865F, -0.5011F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.754F, -4.2087F, 0.3891F, -0.4422F, 1.2771F));

		PartDefinition cube_r317 = neck5.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(154, 41).addBox(3.0917F, -2.7839F, -0.5011F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.754F, -4.2087F, 0.0989F, -0.5729F, 1.8601F));

		PartDefinition cube_r318 = neck5.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(153, 144).addBox(-0.4072F, -0.3427F, -0.3231F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.254F, -2.4087F, 0.5465F, -0.3337F, 0.6895F));

		PartDefinition cube_r319 = neck5.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(143, 89).addBox(3.2968F, -2.9731F, -0.3332F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.254F, -2.4087F, 0.0441F, -0.6349F, 1.684F));

		PartDefinition cube_r320 = neck5.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(138, 94).addBox(1.3417F, -0.9263F, -0.3332F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.254F, -2.4087F, 0.3864F, -0.5189F, 1.0711F));

		PartDefinition neck4 = neck5.addOrReplaceChild("neck4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -1.4796F, -7.2215F, -0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r321 = neck4.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(157, 109).addBox(-0.5F, -3.3F, 2.0F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(148, 159).addBox(-0.5F, -2.7F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(103, 31).addBox(-1.5F, -1.0F, -1.0F, 2.0F, 2.0F, 5.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.5F, -2.6202F, -2.8267F, -0.733F, 0.0F, 0.0F));

		PartDefinition cube_r322 = neck4.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(136, 5).mirror().addBox(-5.0495F, -0.8363F, -0.5251F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -2.7742F, -2.8355F, 0.2304F, 0.3267F, -1.4072F));

		PartDefinition cube_r323 = neck4.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(158, 107).mirror().addBox(-1.2898F, -0.3711F, -0.517F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -2.7742F, -2.8355F, 0.3347F, 0.2092F, -1.0182F));

		PartDefinition cube_r324 = neck4.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(135, 98).mirror().addBox(-5.0495F, -0.8363F, -0.5251F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -1.0742F, -1.1355F, 0.2557F, 0.4644F, -1.3974F));

		PartDefinition cube_r325 = neck4.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(129, 19).mirror().addBox(-1.2898F, -0.3711F, -0.517F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -1.0742F, -1.1355F, 0.412F, 0.3273F, -0.9977F));

		PartDefinition cube_r326 = neck4.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(158, 107).addBox(0.2898F, -0.3711F, -0.517F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -2.7742F, -2.8355F, 0.3347F, -0.2092F, 1.0182F));

		PartDefinition cube_r327 = neck4.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(136, 5).addBox(1.0495F, -0.8363F, -0.5251F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -2.7742F, -2.8355F, 0.2304F, -0.3267F, 1.4072F));

		PartDefinition cube_r328 = neck4.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(135, 98).addBox(1.0495F, -0.8363F, -0.5251F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -1.0742F, -1.1355F, 0.2557F, -0.4644F, 1.3974F));

		PartDefinition cube_r329 = neck4.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(129, 19).addBox(0.2898F, -0.3711F, -0.517F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -1.0742F, -1.1355F, 0.412F, -0.3273F, 0.9977F));

		PartDefinition neck3 = neck4.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -3.0255F, -3.3525F, -0.2921F, -0.1564F, 0.0982F));

		PartDefinition cube_r330 = neck3.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(157, 97).addBox(-0.5F, -2.0657F, 2.0647F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(81, 157).addBox(-0.5F, -2.7657F, 0.0647F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -3.7103F, -1.8155F, -0.8727F, 0.0F, 0.0F));

		PartDefinition cube_r331 = neck3.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(103, 137).addBox(-0.5F, -3.9713F, -0.1053F, 0.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -5.8103F, -3.7155F, -0.9425F, 0.0F, 0.0F));

		PartDefinition cube_r332 = neck3.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(158, 135).mirror().addBox(-1.033F, 0.0487F, -0.6053F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -1.3487F, -1.183F, 0.3922F, 0.2979F, -1.0038F));

		PartDefinition cube_r333 = neck3.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(159, 39).mirror().addBox(-1.033F, 0.0487F, -0.6053F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -2.8487F, -2.383F, 0.3254F, 0.1943F, -1.02F));

		PartDefinition cube_r334 = neck3.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(159, 50).mirror().addBox(-1.033F, 0.0487F, -0.6053F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -4.8487F, -3.983F, 0.3069F, 0.1645F, -1.0233F));

		PartDefinition cube_r335 = neck3.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(143, 159).mirror().addBox(-1.033F, 0.0487F, -0.6053F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -6.9487F, -5.783F, 0.3441F, 0.224F, -1.0162F));

		PartDefinition cube_r336 = neck3.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(136, 13).mirror().addBox(-4.9723F, -0.3501F, -0.6123F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -6.9487F, -5.783F, 0.2334F, 0.344F, -1.4062F));

		PartDefinition cube_r337 = neck3.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(21, 136).mirror().addBox(-4.9723F, -0.3501F, -0.6123F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -4.8487F, -3.983F, 0.2215F, 0.2751F, -1.4098F));

		PartDefinition cube_r338 = neck3.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(136, 17).mirror().addBox(-4.9723F, -0.3501F, -0.6123F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -2.8487F, -2.383F, 0.2274F, 0.3095F, -1.4081F));

		PartDefinition cube_r339 = neck3.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(136, 15).mirror().addBox(-4.9723F, -0.3501F, -0.6123F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -1.3487F, -1.183F, 0.2491F, 0.43F, -1.4002F));

		PartDefinition cube_r340 = neck3.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(136, 13).addBox(0.9724F, -0.3501F, -0.6123F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -6.9487F, -5.783F, 0.2334F, -0.344F, 1.4062F));

		PartDefinition cube_r341 = neck3.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(143, 159).addBox(0.033F, 0.0487F, -0.6053F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -6.9487F, -5.783F, 0.3441F, -0.224F, 1.0162F));

		PartDefinition cube_r342 = neck3.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(21, 136).addBox(0.9724F, -0.3501F, -0.6123F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -4.8487F, -3.983F, 0.2215F, -0.2751F, 1.4098F));

		PartDefinition cube_r343 = neck3.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(159, 50).addBox(0.033F, 0.0487F, -0.6053F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -4.8487F, -3.983F, 0.3069F, -0.1645F, 1.0233F));

		PartDefinition cube_r344 = neck3.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(136, 17).addBox(0.9724F, -0.3501F, -0.6123F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -2.8487F, -2.383F, 0.2274F, -0.3095F, 1.4081F));

		PartDefinition cube_r345 = neck3.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(159, 39).addBox(0.033F, 0.0487F, -0.6053F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -2.8487F, -2.383F, 0.3254F, -0.1943F, 1.02F));

		PartDefinition cube_r346 = neck3.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(158, 135).addBox(0.033F, 0.0487F, -0.6053F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -1.3487F, -1.183F, 0.3922F, -0.2979F, 1.0038F));

		PartDefinition cube_r347 = neck3.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(136, 15).addBox(0.9724F, -0.3501F, -0.6123F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -1.3487F, -1.183F, 0.2491F, -0.43F, 1.4002F));

		PartDefinition cube_r348 = neck3.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(53, 136).addBox(-0.5F, -4.1293F, -4.9121F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(27, 77).addBox(-1.0F, 0.3707F, -4.9121F, 1.0F, 2.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -4.7103F, -2.2155F, -0.8727F, 0.0F, 0.0F));

		PartDefinition neck2 = neck3.addOrReplaceChild("neck2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -7.6103F, -5.9155F, -0.2325F, -0.2008F, -0.0831F));

		PartDefinition cube_r349 = neck2.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(90, 128).addBox(0.0F, -5.2803F, 0.0283F, 0.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.2105F, -2.7426F, -0.4887F, 0.0F, 0.0F));

		PartDefinition cube_r350 = neck2.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(77, 127).addBox(0.0F, -5.3517F, -2.1501F, 0.0F, 6.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.4106F, -3.5426F, -0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r351 = neck2.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(159, 150).mirror().addBox(-1.033F, 0.0487F, -0.6053F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.1385F, -1.8675F, 0.4956F, 0.4435F, -0.9661F));

		PartDefinition cube_r352 = neck2.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(159, 152).mirror().addBox(-1.033F, 0.0487F, -0.6053F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.9385F, -4.8675F, 0.6015F, 0.5705F, -0.9146F));

		PartDefinition cube_r353 = neck2.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(134, 24).mirror().addBox(-4.9723F, -0.3501F, -0.6123F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.9385F, -4.8675F, 0.3251F, 0.7557F, -1.3572F));

		PartDefinition cube_r354 = neck2.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(135, 96).mirror().addBox(-4.9723F, -0.3501F, -0.6123F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.1385F, -1.8675F, 0.2848F, 0.6018F, -1.3825F));

		PartDefinition cube_r355 = neck2.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(134, 24).addBox(0.9724F, -0.3501F, -0.6123F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.9385F, -4.8675F, 0.3251F, -0.7557F, 1.3572F));

		PartDefinition cube_r356 = neck2.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(159, 152).addBox(0.033F, 0.0487F, -0.6053F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.9385F, -4.8675F, 0.6015F, -0.5705F, 0.9146F));

		PartDefinition cube_r357 = neck2.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(135, 96).addBox(0.9724F, -0.3501F, -0.6123F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.1385F, -1.8675F, 0.2848F, -0.6018F, 1.3825F));

		PartDefinition cube_r358 = neck2.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(159, 150).addBox(0.033F, 0.0487F, -0.6053F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.1385F, -1.8675F, 0.4956F, -0.4435F, 0.9661F));

		PartDefinition cube_r359 = neck2.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(50, 77).addBox(-1.0F, -0.1F, -3.0F, 1.0F, 2.0F, 7.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.5F, -1.4F, -3.7F, -0.2443F, 0.0F, 0.0F));

		PartDefinition neck = neck2.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -1.3F, -6.6F, 0.2474F, -0.0849F, -0.0275F));

		PartDefinition cube_r360 = neck.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(98, 135).addBox(0.0F, -4.8592F, -0.4606F, 0.0F, 5.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5578F, -1.3884F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r361 = neck.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(20, 150).addBox(0.0F, -4.0936F, -0.3868F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5578F, -3.5884F, 0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r362 = neck.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(105, 61).addBox(-0.5F, -0.4168F, -1.0513F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0993F, -3.8738F, 0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r363 = neck.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(160, 31).mirror().addBox(-1.033F, 0.0488F, -0.6053F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.0378F, -1.1413F, 0.6961F, 0.6653F, -0.8597F));

		PartDefinition cube_r364 = neck.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(160, 70).mirror().addBox(-1.033F, 0.0488F, -0.6053F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.2622F, -3.5413F, 0.8227F, 0.7674F, -0.7764F));

		PartDefinition cube_r365 = neck.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(160, 86).mirror().addBox(-1.033F, 0.0488F, -0.6053F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7622F, -5.5413F, 0.9754F, 0.8597F, -0.6652F));

		PartDefinition cube_r366 = neck.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(160, 109).mirror().addBox(-1.033F, 0.0488F, -0.6053F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 2.1622F, -8.0413F, 1.4164F, 1.0016F, -0.3086F));

		PartDefinition cube_r367 = neck.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(134, 134).mirror().addBox(-4.9723F, -0.3501F, -0.6123F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 2.1622F, -8.0413F, 1.1468F, 1.3836F, -0.5932F));

		PartDefinition cube_r368 = neck.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(134, 70).mirror().addBox(-4.9723F, -0.3501F, -0.6123F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.7622F, -5.5413F, 0.5254F, 1.1413F, -1.1912F));

		PartDefinition cube_r369 = neck.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(134, 68).mirror().addBox(-4.9723F, -0.3501F, -0.6123F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.2622F, -3.5413F, 0.4283F, 1.0094F, -1.2768F));

		PartDefinition cube_r370 = neck.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(134, 72).mirror().addBox(-4.9723F, -0.3501F, -0.6123F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.0378F, -1.1413F, 0.3654F, 0.8747F, -1.3278F));

		PartDefinition cube_r371 = neck.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(134, 134).addBox(0.9724F, -0.3501F, -0.6123F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 2.1622F, -8.0413F, 1.1468F, -1.3836F, 0.5932F));

		PartDefinition cube_r372 = neck.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(160, 109).addBox(0.033F, 0.0488F, -0.6053F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 2.1622F, -8.0413F, 1.4164F, -1.0016F, 0.3086F));

		PartDefinition cube_r373 = neck.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(134, 70).addBox(0.9724F, -0.3501F, -0.6123F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7622F, -5.5413F, 0.5254F, -1.1413F, 1.1912F));

		PartDefinition cube_r374 = neck.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(160, 86).addBox(0.033F, 0.0488F, -0.6053F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.7622F, -5.5413F, 0.9754F, -0.8597F, 0.6652F));

		PartDefinition cube_r375 = neck.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(134, 68).addBox(0.9724F, -0.3501F, -0.6123F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.2622F, -3.5413F, 0.4283F, -1.0094F, 1.2768F));

		PartDefinition cube_r376 = neck.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(160, 70).addBox(0.033F, 0.0488F, -0.6053F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.2622F, -3.5413F, 0.8227F, -0.7674F, 0.7764F));

		PartDefinition cube_r377 = neck.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(134, 72).addBox(0.9724F, -0.3501F, -0.6123F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.0378F, -1.1413F, 0.3654F, -0.8747F, 1.3278F));

		PartDefinition cube_r378 = neck.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(160, 31).addBox(0.033F, 0.0488F, -0.6053F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.0378F, -1.1413F, 0.6961F, -0.6653F, 0.8597F));

		PartDefinition neck6 = neck.addOrReplaceChild("neck6", CubeListBuilder.create().texOffs(74, 96).addBox(-1.0F, -1.0F, -7.0F, 1.0F, 2.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.5628F, -4.5376F, 0.7174F, 0.0736F, 0.0466F));

		PartDefinition cube_r379 = neck6.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(141, 143).addBox(0.0F, -1.5F, -1.0F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -2.1343F, -3.5212F, -0.2967F, 0.0F, 0.0F));

		PartDefinition cube_r380 = neck6.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(113, 138).addBox(-0.5F, -3.7F, -1.0F, 0.0F, 4.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.9F, -1.0F, -0.384F, 0.0F, 0.0F));

		PartDefinition head = neck6.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, -0.9205F, -6.4596F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r381 = head.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(110, 9).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 14.6069F, -17.9766F, 1.4399F, 0.0F, 0.0F));

		PartDefinition cube_r382 = head.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(109, 8).addBox(-1.5F, 0.1F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 14.7951F, -19.4513F, 0.9599F, 0.0F, 0.0F));

		PartDefinition cube_r383 = head.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(136, 112).addBox(-2.0F, 0.0107F, -0.1286F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(1.0F, 15.7F, -19.9F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r384 = head.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(103, 47).addBox(-1.0F, -1.0626F, -0.0082F, 2.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 12.5F, -14.7F, 0.7156F, 0.0F, 0.0F));

		PartDefinition cube_r385 = head.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(27, 44).addBox(-1.0F, 0.056F, -0.0592F, 2.0F, 1.0F, 7.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 11.7F, -16.8F, 0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r386 = head.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(136, 32).addBox(-1.0F, -0.8749F, -0.823F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, 12.5F, -15.9F, 0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r387 = head.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(145, 48).addBox(-1.0F, 0.0336F, 0.0164F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -6.0F, 0.6632F, 0.0F, 0.0F));

		PartDefinition cube_r388 = head.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(40, 96).addBox(-0.5F, -2.059F, -0.0474F, 1.0F, 3.0F, 7.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 6.5F, -9.2F, 0.8203F, 0.0F, 0.0F));

		PartDefinition cube_r389 = head.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(39, 124).addBox(-0.5F, 0.0256F, 0.0678F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 7.1F, -12.9F, 0.7505F, 0.0F, 0.0F));

		PartDefinition cube_r390 = head.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(103, 39).addBox(-0.5F, 0.0256F, -5.9322F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.0F, 7.1F, -12.9F, 0.7679F, 0.0F, 0.0F));

		PartDefinition cube_r391 = head.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(90, 44).addBox(-0.5F, -0.05F, -3.9F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, 1.9257F, -8.7936F, 1.0734F, 0.0F, 0.0F));

		PartDefinition cube_r392 = head.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(141, 41).addBox(-0.5F, -1.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, 1.015F, -7.047F, 0.9861F, 0.0F, 0.0F));

		PartDefinition cube_r393 = head.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(127, 27).addBox(-0.5F, -0.1348F, -2.6022F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(0.0F, -0.8F, -6.9F, 0.9948F, 0.0F, 0.0F));

		PartDefinition cube_r394 = head.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(154, 151).addBox(-0.5F, -1.0959F, -0.8316F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -0.8F, -5.7F, 0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r395 = head.addOrReplaceChild("cube_r395", CubeListBuilder.create().texOffs(138, 49).addBox(-0.5F, -0.0706F, 0.136F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 3.6F, -7.3F, 1.1519F, 0.0F, 0.0F));

		PartDefinition cube_r396 = head.addOrReplaceChild("cube_r396", CubeListBuilder.create().texOffs(28, 74).addBox(0.0F, -1.0F, -2.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(131, 56).addBox(-1.0F, -1.0F, -1.0F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -0.7F, -3.1F, 0.5411F, 0.0F, 0.0F));

		PartDefinition cube_r397 = head.addOrReplaceChild("cube_r397", CubeListBuilder.create().texOffs(39, 107).addBox(-1.0F, -0.0536F, -0.8884F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-1.0F, -1.5F, -2.8F, 0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r398 = head.addOrReplaceChild("cube_r398", CubeListBuilder.create().texOffs(145, 68).addBox(-1.2483F, -0.7212F, -0.7659F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.7483F, -1.5709F, -1.6803F, 0.8639F, 0.0F, 0.0F));

		PartDefinition cube_r399 = head.addOrReplaceChild("cube_r399", CubeListBuilder.create().texOffs(124, 158).addBox(-1.2483F, -0.5662F, -1.1336F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.7483F, -1.5709F, -1.6803F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r400 = head.addOrReplaceChild("cube_r400", CubeListBuilder.create().texOffs(118, 16).addBox(-1.7483F, 0.085F, -1.5083F, 2.0F, 1.0F, 3.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.7483F, -1.5709F, -1.6803F, 1.7366F, 0.0F, 0.0F));

		PartDefinition cube_r401 = head.addOrReplaceChild("cube_r401", CubeListBuilder.create().texOffs(91, 97).addBox(-1.0F, 0.0F, -2.9F, 4.0F, 6.0F, 3.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-1.0F, -0.7F, 0.0F, 0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r402 = head.addOrReplaceChild("cube_r402", CubeListBuilder.create().texOffs(97, 73).addBox(-1.0F, 0.0F, -2.9F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-1.0F, -0.7F, 0.0F, -0.2967F, 0.0F, 0.0F));

		PartDefinition leftFace = head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offset(0.7483F, -1.5709F, -1.6803F));

		PartDefinition cube_r403 = leftFace.addOrReplaceChild("cube_r403", CubeListBuilder.create().texOffs(158, 132).addBox(-0.98F, -4.8832F, -5.094F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(138, 158).addBox(-0.98F, -4.8832F, -4.594F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.3517F, 12.0709F, -11.2197F, -1.4583F, 0.1736F, -0.1063F));

		PartDefinition cube_r404 = leftFace.addOrReplaceChild("cube_r404", CubeListBuilder.create().texOffs(141, 36).addBox(-0.9261F, -0.6298F, -1.5769F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 2.8174F, 0.7368F, 0.1245F));

		PartDefinition cube_r405 = leftFace.addOrReplaceChild("cube_r405", CubeListBuilder.create().texOffs(149, 52).addBox(1.7F, -0.0119F, -2.0654F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7483F, 0.8709F, 1.6803F, -0.2967F, 0.0F, 0.0F));

		PartDefinition cube_r406 = leftFace.addOrReplaceChild("cube_r406", CubeListBuilder.create().texOffs(109, 114).addBox(-3.0F, -11.2624F, 9.5057F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.005F))
				.texOffs(93, 59).addBox(-1.0F, -10.2624F, 7.5057F, 1.0F, 6.0F, 3.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.3517F, 12.0709F, -11.2197F, 0.0339F, 0.1736F, -0.1063F));

		PartDefinition cube_r407 = leftFace.addOrReplaceChild("cube_r407", CubeListBuilder.create().texOffs(159, 89).addBox(-0.5817F, -0.2395F, -1.0101F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.5734F, 2.7625F, -2.8337F, -0.4818F, 0.2403F, -0.0636F));

		PartDefinition cube_r408 = leftFace.addOrReplaceChild("cube_r408", CubeListBuilder.create().texOffs(50, 157).addBox(-0.5817F, -0.0698F, -1.2386F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.5734F, 2.7625F, -2.8337F, 0.2164F, 0.2403F, -0.0636F));

		PartDefinition cube_r409 = leftFace.addOrReplaceChild("cube_r409", CubeListBuilder.create().texOffs(91, 156).addBox(-0.5817F, -1.8951F, -1.0529F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.5734F, 2.7625F, -2.8337F, -0.8134F, 0.2403F, -0.0636F));

		PartDefinition cube_r410 = leftFace.addOrReplaceChild("cube_r410", CubeListBuilder.create().texOffs(156, 141).addBox(-0.5817F, -0.627F, 0.4407F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(136, 36).addBox(-0.3617F, -0.627F, 0.4407F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5734F, 2.7625F, -2.8337F, 0.7487F, 0.2403F, -0.0636F));

		PartDefinition cube_r411 = leftFace.addOrReplaceChild("cube_r411", CubeListBuilder.create().texOffs(148, 78).addBox(-0.5817F, -1.7354F, 0.2538F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.5734F, 2.7625F, -2.8337F, -0.4643F, 0.2403F, -0.0636F));

		PartDefinition cube_r412 = leftFace.addOrReplaceChild("cube_r412", CubeListBuilder.create().texOffs(152, 16).addBox(-0.5918F, -1.9519F, -0.2678F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5734F, 2.7625F, -2.8337F, -0.5865F, 0.2403F, -0.0636F));

		PartDefinition cube_r413 = leftFace.addOrReplaceChild("cube_r413", CubeListBuilder.create().texOffs(25, 94).addBox(-0.5F, -2.0F, -9.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(21, 90).addBox(-0.5F, -2.0F, -5.0F, 1.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3352F, 4.8369F, -4.0393F, 0.8106F, 0.1736F, -0.1063F));

		PartDefinition cube_r414 = leftFace.addOrReplaceChild("cube_r414", CubeListBuilder.create().texOffs(86, 74).addBox(-2.0F, -3.8589F, 6.6306F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.3517F, 12.0709F, -11.2197F, 0.4179F, 0.1736F, -0.1063F));

		PartDefinition cube_r415 = leftFace.addOrReplaceChild("cube_r415", CubeListBuilder.create().texOffs(141, 136).addBox(-0.98F, -10.1465F, 1.3542F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.3517F, 12.0709F, -11.2197F, -0.4548F, 0.1736F, -0.1063F));

		PartDefinition cube_r416 = leftFace.addOrReplaceChild("cube_r416", CubeListBuilder.create().texOffs(57, 59).addBox(-1.0F, -1.9377F, -2.905F, 1.0F, 2.0F, 10.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.3517F, 12.0709F, -11.2197F, 0.6972F, 0.1736F, -0.1063F));

		PartDefinition cube_r417 = leftFace.addOrReplaceChild("cube_r417", CubeListBuilder.create().texOffs(157, 33).addBox(-0.88F, -3.6448F, -1.9838F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.3517F, 12.0709F, -11.2197F, -0.8475F, 0.1736F, -0.1063F));

		PartDefinition cube_r418 = leftFace.addOrReplaceChild("cube_r418", CubeListBuilder.create().texOffs(57, 96).addBox(-1.0F, -1.9399F, 0.0121F, 1.0F, 2.0F, 7.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.3517F, 12.0709F, -11.2197F, 0.575F, 0.1736F, -0.1063F));

		PartDefinition cube_r419 = leftFace.addOrReplaceChild("cube_r419", CubeListBuilder.create().texOffs(134, 19).addBox(-0.8112F, -0.5331F, -3.0764F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4483F, 13.0924F, -15.0124F, 0.7232F, -0.1486F, -0.0694F));

		PartDefinition cube_r420 = leftFace.addOrReplaceChild("cube_r420", CubeListBuilder.create().texOffs(147, 139).addBox(-0.8F, -0.2F, -1.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(146, 138).addBox(-0.8F, -0.2F, -0.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.1517F, 14.9811F, -17.1064F, 0.5077F, -0.6519F, 0.8286F));

		PartDefinition cube_r421 = leftFace.addOrReplaceChild("cube_r421", CubeListBuilder.create().texOffs(146, 138).addBox(-1.0F, -0.142F, -1.9854F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(0.1517F, 14.3709F, -16.3197F, 0.8029F, 0.0F, 0.0F));

		PartDefinition cube_r422 = leftFace.addOrReplaceChild("cube_r422", CubeListBuilder.create().texOffs(133, 146).addBox(-1.0F, -0.5F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.1517F, 14.7133F, -16.199F, 0.5067F, 0.0458F, 0.0254F));

		PartDefinition cube_r423 = leftFace.addOrReplaceChild("cube_r423", CubeListBuilder.create().texOffs(159, 114).addBox(-1.0F, -0.5F, -0.525F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.2739F, 15.2924F, -17.5063F, 0.8912F, 0.0038F, 0.0078F));

		PartDefinition cube_r424 = leftFace.addOrReplaceChild("cube_r424", CubeListBuilder.create().texOffs(159, 114).addBox(-0.6432F, -1.0584F, -3.7799F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.4483F, 13.0924F, -15.0124F, 0.893F, -0.0972F, -0.0341F));

		PartDefinition cube_r425 = leftFace.addOrReplaceChild("cube_r425", CubeListBuilder.create().texOffs(161, 75).addBox(0.0F, -0.5F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1483F, 17.634F, -16.7561F, 0.9425F, 0.0F, 0.0F));

		PartDefinition cube_r426 = leftFace.addOrReplaceChild("cube_r426", CubeListBuilder.create().texOffs(160, 15).addBox(0.012F, -1.1403F, -0.5136F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0513F, 16.6567F, -16.1563F, 0.7225F, 0.0488F, -0.0724F));

		PartDefinition cube_r427 = leftFace.addOrReplaceChild("cube_r427", CubeListBuilder.create().texOffs(17, 99).addBox(0.0F, -0.4F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0483F, 15.1753F, -15.8589F, 0.7679F, 0.0F, 0.0F));

		PartDefinition cube_r428 = leftFace.addOrReplaceChild("cube_r428", CubeListBuilder.create().texOffs(147, 93).addBox(0.0F, -0.2F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0483F, 14.1466F, -13.9089F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r429 = leftFace.addOrReplaceChild("cube_r429", CubeListBuilder.create().texOffs(68, 18).addBox(0.2F, -0.5739F, 0.4503F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0483F, 14.6451F, -13.5801F, 0.637F, 0.0F, 0.0F));

		PartDefinition cube_r430 = leftFace.addOrReplaceChild("cube_r430", CubeListBuilder.create().texOffs(26, 161).addBox(0.0F, -0.4F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.456F, 9.6827F, -7.6322F, 0.6278F, 0.0298F, -0.0319F));

		PartDefinition cube_r431 = leftFace.addOrReplaceChild("cube_r431", CubeListBuilder.create().texOffs(148, 84).addBox(-0.0332F, 0.3604F, 1.2659F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(110, 83).addBox(-0.2332F, -0.4396F, -0.7341F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4517F, 11.6213F, -10.9736F, 0.75F, 0.0298F, -0.0319F));

		PartDefinition cube_r432 = leftFace.addOrReplaceChild("cube_r432", CubeListBuilder.create().texOffs(15, 126).addBox(-0.803F, 0.112F, -1.9907F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(1.2517F, 1.77F, 1.5327F, -0.3091F, 0.1245F, -0.0838F));

		PartDefinition cube_r433 = leftFace.addOrReplaceChild("cube_r433", CubeListBuilder.create().texOffs(140, 0).addBox(-0.703F, -2.9448F, 2.3565F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(1.2517F, 1.77F, 1.5327F, -2.578F, 0.1245F, -0.0838F));

		PartDefinition cube_r434 = leftFace.addOrReplaceChild("cube_r434", CubeListBuilder.create().texOffs(133, 146).addBox(-0.8F, -0.2F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F))
				.texOffs(133, 146).addBox(-0.8F, -0.2F, 0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.1517F, 14.276F, -16.4414F, 0.3467F, -0.38F, 0.9062F));

		PartDefinition cube_r435 = leftFace.addOrReplaceChild("cube_r435", CubeListBuilder.create().texOffs(133, 146).addBox(-0.8F, -0.2F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.1517F, 14.276F, -16.4414F, 0.3878F, -0.5837F, 0.8179F));

		PartDefinition cube_r436 = leftFace.addOrReplaceChild("cube_r436", CubeListBuilder.create().texOffs(29, 74).addBox(-1.0F, 0.0F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F))
				.texOffs(29, 74).addBox(-1.0F, 0.0F, -1.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(1.2517F, 0.5803F, -2.8776F, 0.6651F, 0.5835F, 0.4079F));

		PartDefinition cube_r437 = leftFace.addOrReplaceChild("cube_r437", CubeListBuilder.create().texOffs(29, 74).addBox(-0.7F, 0.025F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3518F, 1.1327F, -3.7969F, 1.4998F, -0.8114F, -1.5119F));

		PartDefinition cube_r438 = leftFace.addOrReplaceChild("cube_r438", CubeListBuilder.create().texOffs(103, 39).addBox(-1.0F, 0.0256F, -5.9322F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1267F, 8.6709F, -11.2197F, 0.7687F, 0.0408F, 0.0394F));

		PartDefinition cube_r439 = leftFace.addOrReplaceChild("cube_r439", CubeListBuilder.create().texOffs(39, 124).addBox(-1.0F, 0.0F, -3.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2267F, 6.5974F, -8.9586F, 0.7508F, 0.0255F, 0.0238F));

		PartDefinition cube_r440 = leftFace.addOrReplaceChild("cube_r440", CubeListBuilder.create().texOffs(40, 96).addBox(-0.5F, -2.059F, -7.4474F, 1.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0517F, 2.6589F, -2.4729F, 0.8208F, 0.0298F, 0.0319F));

		PartDefinition cube_r441 = leftFace.addOrReplaceChild("cube_r441", CubeListBuilder.create().texOffs(64, 43).addBox(-1.0F, 0.0F, -3.5F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.2517F, 11.1022F, -12.4479F, 0.5713F, -0.4259F, 0.5713F));

		PartDefinition cube_r442 = leftFace.addOrReplaceChild("cube_r442", CubeListBuilder.create().texOffs(110, 58).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.2517F, 13.3519F, -15.129F, -0.8512F, -0.4259F, 0.5713F));

		PartDefinition cube_r443 = leftFace.addOrReplaceChild("cube_r443", CubeListBuilder.create().texOffs(110, 58).addBox(-0.9F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.2517F, 13.3519F, -15.129F, -0.7551F, 0.0376F, 0.0954F));

		PartDefinition cube_r444 = leftFace.addOrReplaceChild("cube_r444", CubeListBuilder.create().texOffs(111, 9).addBox(-1.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2517F, 15.1864F, -16.1658F, 1.5152F, 0.1186F, 1.1312F));

		PartDefinition cube_r445 = leftFace.addOrReplaceChild("cube_r445", CubeListBuilder.create().texOffs(154, 36).addBox(-0.703F, 0.3706F, -2.1467F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2517F, 1.77F, 1.5327F, 0.2494F, 0.1245F, -0.0838F));

		PartDefinition cube_r446 = leftFace.addOrReplaceChild("cube_r446", CubeListBuilder.create().texOffs(143, 118).addBox(-0.703F, 0.115F, -1.4568F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(1.2517F, 1.77F, 1.5327F, -0.4575F, 0.1245F, -0.0838F));

		PartDefinition cube_r447 = leftFace.addOrReplaceChild("cube_r447", CubeListBuilder.create().texOffs(45, 156).addBox(-0.703F, 1.4753F, 2.8468F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(1.2517F, 1.77F, 1.5327F, -1.2254F, 0.1245F, -0.0838F));

		PartDefinition cube_r448 = leftFace.addOrReplaceChild("cube_r448", CubeListBuilder.create().texOffs(140, 80).addBox(-0.803F, -0.2771F, -0.9496F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2517F, 1.77F, 1.5327F, 0.1796F, 0.1245F, -0.0838F));

		PartDefinition cube_r449 = leftFace.addOrReplaceChild("cube_r449", CubeListBuilder.create().texOffs(99, 159).addBox(-0.803F, 3.2051F, 2.9911F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F))
				.texOffs(105, 69).addBox(-0.803F, -0.8591F, -0.3426F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(1.2517F, 1.77F, 1.5327F, -0.6233F, 0.1245F, -0.0838F));

		PartDefinition cube_r450 = leftFace.addOrReplaceChild("cube_r450", CubeListBuilder.create().texOffs(93, 98).addBox(-3.0F, 0.0F, 0.0F, 3.0F, 5.0F, 2.0F, new CubeDeformation(-0.007F))
				.texOffs(93, 97).addBox(-2.0F, -1.0F, 0.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(1.2517F, 1.8962F, -1.2108F, 0.0403F, -1.3525F, -0.0393F));

		PartDefinition cube_r451 = leftFace.addOrReplaceChild("cube_r451", CubeListBuilder.create().texOffs(76, 146).addBox(-0.98F, -10.3428F, -0.8612F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.3517F, 12.0709F, -11.2197F, -0.6729F, 0.1736F, -0.1063F));

		PartDefinition cube_r452 = leftFace.addOrReplaceChild("cube_r452", CubeListBuilder.create().texOffs(94, 98).addBox(0.0F, -0.1F, 0.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.8188F, 1.0133F, -3.1712F, -1.2871F, -0.687F, 1.3899F));

		PartDefinition cube_r453 = leftFace.addOrReplaceChild("cube_r453", CubeListBuilder.create().texOffs(107, 98).addBox(-0.803F, 1.3816F, -2.7443F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(1.2517F, 1.77F, 1.5327F, 0.04F, 0.1245F, -0.0838F));

		PartDefinition cube_r454 = leftFace.addOrReplaceChild("cube_r454", CubeListBuilder.create().texOffs(160, 4).addBox(-0.1332F, -0.3396F, -0.1341F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2517F, 13.0535F, -12.5095F, 0.75F, 0.0298F, -0.0319F));

		PartDefinition rightFace = head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offset(-0.7483F, -1.5709F, -1.6803F));

		PartDefinition cube_r455 = rightFace.addOrReplaceChild("cube_r455", CubeListBuilder.create().texOffs(141, 36).mirror().addBox(-0.0739F, -0.6298F, -1.5769F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.01F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 2.8174F, -0.7368F, -0.1245F));

		PartDefinition cube_r456 = rightFace.addOrReplaceChild("cube_r456", CubeListBuilder.create().texOffs(149, 52).mirror().addBox(-2.7F, -0.0119F, -2.0654F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.7483F, 0.8709F, 1.6803F, -0.2967F, 0.0F, 0.0F));

		PartDefinition cube_r457 = rightFace.addOrReplaceChild("cube_r457", CubeListBuilder.create().texOffs(109, 114).mirror().addBox(0.0F, -11.2624F, 9.5057F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false)
				.texOffs(93, 59).mirror().addBox(0.0F, -10.2624F, 7.5057F, 1.0F, 6.0F, 3.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.3517F, 12.0709F, -11.2197F, 0.0339F, -0.1736F, 0.1063F));

		PartDefinition cube_r458 = rightFace.addOrReplaceChild("cube_r458", CubeListBuilder.create().texOffs(138, 158).mirror().addBox(-0.02F, -4.8832F, -4.594F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false)
				.texOffs(158, 132).mirror().addBox(-0.02F, -4.8832F, -5.094F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3517F, 12.0709F, -11.2197F, -1.4583F, -0.1736F, 0.1063F));

		PartDefinition cube_r459 = rightFace.addOrReplaceChild("cube_r459", CubeListBuilder.create().texOffs(159, 89).mirror().addBox(-0.4183F, -0.2395F, -1.0101F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.5734F, 2.7625F, -2.8337F, -0.4818F, -0.2403F, 0.0636F));

		PartDefinition cube_r460 = rightFace.addOrReplaceChild("cube_r460", CubeListBuilder.create().texOffs(50, 157).mirror().addBox(-0.4183F, -0.0698F, -1.2386F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.5734F, 2.7625F, -2.8337F, 0.2164F, -0.2403F, 0.0636F));

		PartDefinition cube_r461 = rightFace.addOrReplaceChild("cube_r461", CubeListBuilder.create().texOffs(91, 156).mirror().addBox(-0.4183F, -1.8951F, -1.0529F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.5734F, 2.7625F, -2.8337F, -0.8134F, -0.2403F, 0.0636F));

		PartDefinition cube_r462 = rightFace.addOrReplaceChild("cube_r462", CubeListBuilder.create().texOffs(156, 141).mirror().addBox(-0.4183F, -0.627F, 0.4407F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(136, 36).mirror().addBox(-0.6383F, -0.627F, 0.4407F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.5734F, 2.7625F, -2.8337F, 0.7487F, -0.2403F, 0.0636F));

		PartDefinition cube_r463 = rightFace.addOrReplaceChild("cube_r463", CubeListBuilder.create().texOffs(148, 78).mirror().addBox(-0.4183F, -1.7354F, 0.2538F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.5734F, 2.7625F, -2.8337F, -0.4643F, -0.2403F, 0.0636F));

		PartDefinition cube_r464 = rightFace.addOrReplaceChild("cube_r464", CubeListBuilder.create().texOffs(152, 16).mirror().addBox(-0.4082F, -1.9519F, -0.2678F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.5734F, 2.7625F, -2.8337F, -0.5865F, -0.2403F, 0.0636F));

		PartDefinition cube_r465 = rightFace.addOrReplaceChild("cube_r465", CubeListBuilder.create().texOffs(25, 94).mirror().addBox(-0.5F, -2.0F, -9.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(21, 90).mirror().addBox(-0.5F, -2.0F, -5.0F, 1.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3352F, 4.8369F, -4.0393F, 0.8106F, -0.1736F, 0.1063F));

		PartDefinition cube_r466 = rightFace.addOrReplaceChild("cube_r466", CubeListBuilder.create().texOffs(86, 74).mirror().addBox(0.0F, -3.8589F, 6.6306F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.3517F, 12.0709F, -11.2197F, 0.4179F, -0.1736F, 0.1063F));

		PartDefinition cube_r467 = rightFace.addOrReplaceChild("cube_r467", CubeListBuilder.create().texOffs(76, 146).mirror().addBox(-0.02F, -10.3428F, -0.8612F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.3517F, 12.0709F, -11.2197F, -0.6729F, -0.1736F, 0.1063F));

		PartDefinition cube_r468 = rightFace.addOrReplaceChild("cube_r468", CubeListBuilder.create().texOffs(141, 136).mirror().addBox(-0.02F, -10.1465F, 1.3542F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(-0.3517F, 12.0709F, -11.2197F, -0.4548F, -0.1736F, 0.1063F));

		PartDefinition cube_r469 = rightFace.addOrReplaceChild("cube_r469", CubeListBuilder.create().texOffs(57, 59).mirror().addBox(0.0F, -1.9377F, -2.905F, 1.0F, 2.0F, 10.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.3517F, 12.0709F, -11.2197F, 0.6972F, -0.1736F, 0.1063F));

		PartDefinition cube_r470 = rightFace.addOrReplaceChild("cube_r470", CubeListBuilder.create().texOffs(157, 33).mirror().addBox(-0.12F, -3.6448F, -1.9838F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.3517F, 12.0709F, -11.2197F, -0.8475F, -0.1736F, 0.1063F));

		PartDefinition cube_r471 = rightFace.addOrReplaceChild("cube_r471", CubeListBuilder.create().texOffs(57, 96).mirror().addBox(0.0F, -1.9399F, 0.0121F, 1.0F, 2.0F, 7.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.3517F, 12.0709F, -11.2197F, 0.575F, -0.1736F, 0.1063F));

		PartDefinition cube_r472 = rightFace.addOrReplaceChild("cube_r472", CubeListBuilder.create().texOffs(134, 19).mirror().addBox(-0.1888F, -0.5331F, -3.0764F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.4483F, 13.0924F, -15.0124F, 0.7232F, 0.1486F, 0.0694F));

		PartDefinition cube_r473 = rightFace.addOrReplaceChild("cube_r473", CubeListBuilder.create().texOffs(147, 139).mirror().addBox(-0.2F, -0.2F, -1.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(146, 138).mirror().addBox(-0.2F, -0.2F, -0.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.1517F, 14.9811F, -17.1064F, 0.5077F, 0.6519F, -0.8286F));

		PartDefinition cube_r474 = rightFace.addOrReplaceChild("cube_r474", CubeListBuilder.create().texOffs(146, 138).mirror().addBox(0.0F, -0.142F, -1.9854F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(-0.1517F, 14.3709F, -16.3197F, 0.8029F, 0.0F, 0.0F));

		PartDefinition cube_r475 = rightFace.addOrReplaceChild("cube_r475", CubeListBuilder.create().texOffs(133, 146).mirror().addBox(0.0F, -0.5F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.1517F, 14.7133F, -16.199F, 0.5067F, -0.0458F, -0.0254F));

		PartDefinition cube_r476 = rightFace.addOrReplaceChild("cube_r476", CubeListBuilder.create().texOffs(159, 114).mirror().addBox(0.0F, -0.5F, -0.525F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(0.2739F, 15.2924F, -17.5063F, 0.8912F, -0.0038F, -0.0078F));

		PartDefinition cube_r477 = rightFace.addOrReplaceChild("cube_r477", CubeListBuilder.create().texOffs(159, 114).mirror().addBox(-0.3568F, -1.0584F, -3.7799F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(0.4483F, 13.0924F, -15.0124F, 0.893F, 0.0972F, 0.0341F));

		PartDefinition cube_r478 = rightFace.addOrReplaceChild("cube_r478", CubeListBuilder.create().texOffs(161, 75).mirror().addBox(0.0F, -0.5F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1483F, 17.634F, -16.7561F, 0.9425F, 0.0F, 0.0F));

		PartDefinition cube_r479 = rightFace.addOrReplaceChild("cube_r479", CubeListBuilder.create().texOffs(160, 15).mirror().addBox(-0.012F, -1.1403F, -0.5136F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.0513F, 16.6567F, -16.1563F, 0.7225F, -0.0488F, 0.0724F));

		PartDefinition cube_r480 = rightFace.addOrReplaceChild("cube_r480", CubeListBuilder.create().texOffs(17, 99).mirror().addBox(0.0F, -0.4F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0483F, 15.1753F, -15.8589F, 0.7679F, 0.0F, 0.0F));

		PartDefinition cube_r481 = rightFace.addOrReplaceChild("cube_r481", CubeListBuilder.create().texOffs(147, 93).mirror().addBox(0.0F, -0.2F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0483F, 14.1466F, -13.9089F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r482 = rightFace.addOrReplaceChild("cube_r482", CubeListBuilder.create().texOffs(68, 18).mirror().addBox(-0.2F, -0.5739F, 0.4503F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0483F, 14.6451F, -13.5801F, 0.637F, 0.0F, 0.0F));

		PartDefinition cube_r483 = rightFace.addOrReplaceChild("cube_r483", CubeListBuilder.create().texOffs(26, 161).mirror().addBox(0.0F, -0.4F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.456F, 9.6827F, -7.6322F, 0.6278F, -0.0298F, 0.0319F));

		PartDefinition cube_r484 = rightFace.addOrReplaceChild("cube_r484", CubeListBuilder.create().texOffs(148, 84).mirror().addBox(0.0332F, 0.3604F, 1.2659F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(110, 83).mirror().addBox(0.2332F, -0.4396F, -0.7341F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4517F, 11.6213F, -10.9736F, 0.75F, -0.0298F, 0.0319F));

		PartDefinition cube_r485 = rightFace.addOrReplaceChild("cube_r485", CubeListBuilder.create().texOffs(15, 126).mirror().addBox(-0.197F, 0.112F, -1.9907F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-1.2517F, 1.77F, 1.5327F, -0.3091F, -0.1245F, 0.0838F));

		PartDefinition cube_r486 = rightFace.addOrReplaceChild("cube_r486", CubeListBuilder.create().texOffs(140, 0).mirror().addBox(-0.297F, -2.9448F, 2.3565F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.008F)).mirror(false), PartPose.offsetAndRotation(-1.2517F, 1.77F, 1.5327F, -2.578F, -0.1245F, 0.0838F));

		PartDefinition cube_r487 = rightFace.addOrReplaceChild("cube_r487", CubeListBuilder.create().texOffs(133, 146).mirror().addBox(-0.2F, -0.2F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(133, 146).mirror().addBox(-0.2F, -0.2F, 0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.1517F, 14.276F, -16.4414F, 0.3467F, 0.38F, -0.9062F));

		PartDefinition cube_r488 = rightFace.addOrReplaceChild("cube_r488", CubeListBuilder.create().texOffs(133, 146).mirror().addBox(-0.2F, -0.2F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.1517F, 14.276F, -16.4414F, 0.3878F, 0.5837F, -0.8179F));

		PartDefinition cube_r489 = rightFace.addOrReplaceChild("cube_r489", CubeListBuilder.create().texOffs(29, 74).mirror().addBox(0.0F, 0.0F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false)
				.texOffs(29, 74).mirror().addBox(0.0F, 0.0F, -1.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-1.2517F, 0.5803F, -2.8776F, 0.6651F, -0.5835F, -0.4079F));

		PartDefinition cube_r490 = rightFace.addOrReplaceChild("cube_r490", CubeListBuilder.create().texOffs(29, 74).mirror().addBox(-0.3F, 0.025F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3518F, 1.1327F, -3.7969F, 1.4998F, 0.8114F, 1.5119F));

		PartDefinition cube_r491 = rightFace.addOrReplaceChild("cube_r491", CubeListBuilder.create().texOffs(103, 39).mirror().addBox(0.0F, 0.0256F, -5.9322F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.1267F, 8.6709F, -11.2197F, 0.7687F, -0.0408F, -0.0394F));

		PartDefinition cube_r492 = rightFace.addOrReplaceChild("cube_r492", CubeListBuilder.create().texOffs(39, 124).mirror().addBox(0.0F, 0.0F, -3.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2267F, 6.5974F, -8.9586F, 0.7508F, -0.0255F, -0.0238F));

		PartDefinition cube_r493 = rightFace.addOrReplaceChild("cube_r493", CubeListBuilder.create().texOffs(40, 96).mirror().addBox(-0.5F, -2.059F, -7.4474F, 1.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.0517F, 2.6589F, -2.4729F, 0.8208F, -0.0298F, -0.0319F));

		PartDefinition cube_r494 = rightFace.addOrReplaceChild("cube_r494", CubeListBuilder.create().texOffs(64, 43).mirror().addBox(0.0F, 0.0F, -3.5F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.2517F, 11.1022F, -12.4479F, 0.5713F, 0.4259F, -0.5713F));

		PartDefinition cube_r495 = rightFace.addOrReplaceChild("cube_r495", CubeListBuilder.create().texOffs(110, 58).mirror().addBox(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.2517F, 13.3519F, -15.129F, -0.8512F, 0.4259F, -0.5713F));

		PartDefinition cube_r496 = rightFace.addOrReplaceChild("cube_r496", CubeListBuilder.create().texOffs(110, 58).mirror().addBox(-0.1F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.2517F, 13.3519F, -15.129F, -0.7551F, -0.0376F, -0.0954F));

		PartDefinition cube_r497 = rightFace.addOrReplaceChild("cube_r497", CubeListBuilder.create().texOffs(111, 9).mirror().addBox(0.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2517F, 15.1864F, -16.1658F, 1.5152F, -0.1186F, -1.1312F));

		PartDefinition cube_r498 = rightFace.addOrReplaceChild("cube_r498", CubeListBuilder.create().texOffs(154, 36).mirror().addBox(-0.297F, 0.3706F, -2.1467F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.2517F, 1.77F, 1.5327F, 0.2494F, -0.1245F, 0.0838F));

		PartDefinition cube_r499 = rightFace.addOrReplaceChild("cube_r499", CubeListBuilder.create().texOffs(143, 118).mirror().addBox(-0.297F, 0.115F, -1.4568F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-1.2517F, 1.77F, 1.5327F, -0.4575F, -0.1245F, 0.0838F));

		PartDefinition cube_r500 = rightFace.addOrReplaceChild("cube_r500", CubeListBuilder.create().texOffs(45, 156).mirror().addBox(-0.297F, 1.4753F, 2.8468F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-1.2517F, 1.77F, 1.5327F, -1.2254F, -0.1245F, 0.0838F));

		PartDefinition cube_r501 = rightFace.addOrReplaceChild("cube_r501", CubeListBuilder.create().texOffs(140, 80).mirror().addBox(-0.197F, -0.2771F, -0.9496F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.2517F, 1.77F, 1.5327F, 0.1796F, -0.1245F, 0.0838F));

		PartDefinition cube_r502 = rightFace.addOrReplaceChild("cube_r502", CubeListBuilder.create().texOffs(99, 159).mirror().addBox(-0.197F, 3.2051F, 2.9911F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)).mirror(false)
				.texOffs(105, 69).mirror().addBox(-0.197F, -0.8591F, -0.3426F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-1.2517F, 1.77F, 1.5327F, -0.6233F, -0.1245F, 0.0838F));

		PartDefinition cube_r503 = rightFace.addOrReplaceChild("cube_r503", CubeListBuilder.create().texOffs(93, 98).mirror().addBox(0.0F, 0.0F, 0.0F, 3.0F, 5.0F, 2.0F, new CubeDeformation(-0.007F)).mirror(false)
				.texOffs(93, 97).mirror().addBox(0.0F, -1.0F, 0.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-1.2517F, 1.8962F, -1.2108F, 0.0403F, 1.3525F, 0.0393F));

		PartDefinition cube_r504 = rightFace.addOrReplaceChild("cube_r504", CubeListBuilder.create().texOffs(94, 98).mirror().addBox(-2.0F, -0.1F, 0.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.8188F, 1.0133F, -3.1712F, -1.2871F, 0.687F, -1.3899F));

		PartDefinition cube_r505 = rightFace.addOrReplaceChild("cube_r505", CubeListBuilder.create().texOffs(107, 98).mirror().addBox(-0.197F, 1.3816F, -2.7443F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-1.2517F, 1.77F, 1.5327F, 0.04F, -0.1245F, 0.0838F));

		PartDefinition cube_r506 = rightFace.addOrReplaceChild("cube_r506", CubeListBuilder.create().texOffs(160, 4).mirror().addBox(0.1332F, -0.3396F, -0.1341F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2517F, 13.0535F, -12.5095F, 0.75F, -0.0298F, 0.0319F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 5.8392F, 0.7026F, 0.5236F, 0.0F, 0.0F));

		PartDefinition leftAngularSurangular = jaw.addOrReplaceChild("leftAngularSurangular", CubeListBuilder.create(), PartPose.offsetAndRotation(1.7F, 0.3F, -0.5F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r507 = leftAngularSurangular.addOrReplaceChild("cube_r507", CubeListBuilder.create().texOffs(106, 106).addBox(-0.8F, -0.226F, -4.4282F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.8F, -0.5F, 0.7F, 0.1761F, 0.1193F, 0.0266F));

		PartDefinition cube_r508 = leftAngularSurangular.addOrReplaceChild("cube_r508", CubeListBuilder.create().texOffs(56, 114).addBox(-0.8F, -1.5877F, -5.7265F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.8F, -0.5F, 0.7F, 0.9266F, 0.1193F, 0.0266F));

		PartDefinition cube_r509 = leftAngularSurangular.addOrReplaceChild("cube_r509", CubeListBuilder.create().texOffs(32, 132).addBox(-0.8F, -1.4631F, -6.0576F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.8F, -0.5F, 0.7F, 0.4554F, 0.1193F, 0.0266F));

		PartDefinition cube_r510 = leftAngularSurangular.addOrReplaceChild("cube_r510", CubeListBuilder.create().texOffs(148, 118).addBox(-0.8F, -0.0399F, -2.6755F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8F, -0.5F, 0.7F, 0.5601F, 0.1193F, 0.0266F));

		PartDefinition cube_r511 = leftAngularSurangular.addOrReplaceChild("cube_r511", CubeListBuilder.create().texOffs(66, 157).addBox(-0.77F, 4.8935F, 0.064F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.8F, -0.5F, 0.7F, -0.9147F, 0.1193F, 0.0266F));

		PartDefinition cube_r512 = leftAngularSurangular.addOrReplaceChild("cube_r512", CubeListBuilder.create().texOffs(68, 128).addBox(-1.0F, 2.4254F, -2.5774F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3F, 0.8424F, -5.215F, 0.5949F, 0.1155F, 0.0436F));

		PartDefinition cube_r513 = leftAngularSurangular.addOrReplaceChild("cube_r513", CubeListBuilder.create().texOffs(46, 132).addBox(-1.0F, -0.0721F, -1.9385F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.3F, 0.8424F, -5.215F, 0.5425F, 0.1155F, 0.0436F));

		PartDefinition cube_r514 = leftAngularSurangular.addOrReplaceChild("cube_r514", CubeListBuilder.create().texOffs(21, 138).addBox(-0.8F, -0.7989F, -4.1413F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.8F, -0.5F, 0.7F, 0.4379F, 0.1193F, 0.0266F));

		PartDefinition cube_r515 = leftAngularSurangular.addOrReplaceChild("cube_r515", CubeListBuilder.create().texOffs(132, 39).addBox(-0.8F, -0.0404F, -2.2228F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.8F, -0.5F, 0.7F, 0.6299F, 0.1193F, 0.0266F));

		PartDefinition leftDentary = leftAngularSurangular.addOrReplaceChild("leftDentary", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, 2.7F, -3.9F, 0.8727F, 0.0F, 0.0F));

		PartDefinition cube_r516 = leftDentary.addOrReplaceChild("cube_r516", CubeListBuilder.create().texOffs(159, 47).addBox(-0.7F, -0.0394F, -1.0106F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7F, -4.4F, -12.6F, -0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r517 = leftDentary.addOrReplaceChild("cube_r517", CubeListBuilder.create().texOffs(159, 36).addBox(-0.7F, -0.056F, -0.9538F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-1.7F, -3.9F, -11.8F, -0.5411F, 0.0F, 0.0F));

		PartDefinition cube_r518 = leftDentary.addOrReplaceChild("cube_r518", CubeListBuilder.create().texOffs(50, 161).addBox(0.3F, -0.5F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8185F, -3.5344F, -11.319F, -0.194F, 0.0516F, 0.2568F));

		PartDefinition cube_r519 = leftDentary.addOrReplaceChild("cube_r519", CubeListBuilder.create().texOffs(157, 160).addBox(0.2F, -0.7F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5338F, -5.0367F, -12.3782F, -0.3296F, 0.0865F, 0.2474F));

		PartDefinition cube_r520 = leftDentary.addOrReplaceChild("cube_r520", CubeListBuilder.create().texOffs(160, 154).addBox(0.1F, -1.1F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5597F, -4.8064F, -13.7625F, 0.0927F, -0.0248F, 0.2606F));

		PartDefinition cube_r521 = leftDentary.addOrReplaceChild("cube_r521", CubeListBuilder.create().texOffs(161, 44).addBox(0.1F, -0.5F, -1.2F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.5597F, -4.5161F, -14.3995F, 0.4147F, -0.1075F, 0.2392F));

		PartDefinition cube_r522 = leftDentary.addOrReplaceChild("cube_r522", CubeListBuilder.create().texOffs(141, 74).addBox(-0.5F, -1.8304F, -0.1073F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-1.9F, -3.6878F, -15.0479F, -0.925F, 0.0F, 0.0F));

		PartDefinition cube_r523 = leftDentary.addOrReplaceChild("cube_r523", CubeListBuilder.create().texOffs(143, 124).addBox(-0.5F, 0.2F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.9F, -3.4878F, -14.1479F, -0.4712F, 0.0F, 0.0F));

		PartDefinition cube_r524 = leftDentary.addOrReplaceChild("cube_r524", CubeListBuilder.create().texOffs(142, 54).addBox(-0.7F, -1.9117F, -9.9844F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-1.7F, -1.7F, -3.8F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r525 = leftDentary.addOrReplaceChild("cube_r525", CubeListBuilder.create().texOffs(16, 109).addBox(-1.0F, 1.475F, -3.3962F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.4F, -2.8576F, -1.315F, -0.5478F, 0.1212F, -0.0717F));

		PartDefinition cube_r526 = leftDentary.addOrReplaceChild("cube_r526", CubeListBuilder.create().texOffs(127, 33).addBox(-0.1263F, 0.4141F, -1.9119F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-1.7581F, -2.9901F, -5.7876F, -0.3535F, 0.101F, -0.0119F));

		PartDefinition cube_r527 = leftDentary.addOrReplaceChild("cube_r527", CubeListBuilder.create().texOffs(120, 53).addBox(-0.1886F, 0.336F, -6.158F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(120, 0).addBox(-0.1886F, 1.036F, -6.158F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-1.7581F, -2.9901F, -5.7876F, -0.1617F, 0.0595F, 0.02F));

		PartDefinition cube_r528 = leftDentary.addOrReplaceChild("cube_r528", CubeListBuilder.create().texOffs(161, 59).addBox(0.0F, -0.5F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9F, -3.4206F, -3.8597F, -0.1314F, 0.0865F, -0.0114F));

		PartDefinition cube_r529 = leftDentary.addOrReplaceChild("cube_r529", CubeListBuilder.create().texOffs(161, 56).addBox(-0.3F, -0.5F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8F, -3.7808F, -5.8295F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r530 = leftDentary.addOrReplaceChild("cube_r530", CubeListBuilder.create().texOffs(160, 158).addBox(-0.3F, 3.1302F, -4.205F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(161, 41).addBox(-0.4F, 3.7302F, -6.205F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -7.4F, -3.9F, -0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r531 = leftDentary.addOrReplaceChild("cube_r531", CubeListBuilder.create().texOffs(91, 115).addBox(-0.1263F, -0.4428F, -4.2466F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7581F, -2.9901F, -5.7876F, 0.013F, 0.101F, -0.0119F));

		PartDefinition cube_r532 = leftDentary.addOrReplaceChild("cube_r532", CubeListBuilder.create().texOffs(57, 106).addBox(-1.0F, -0.0327F, -4.9019F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.4F, -2.8576F, -1.315F, -0.129F, 0.1212F, -0.0717F));

		PartDefinition rightAngularSurangular = jaw.addOrReplaceChild("rightAngularSurangular", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.7F, 0.3F, -0.5F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r533 = rightAngularSurangular.addOrReplaceChild("cube_r533", CubeListBuilder.create().texOffs(106, 106).mirror().addBox(-0.2F, -0.226F, -4.4282F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.8F, -0.5F, 0.7F, 0.1761F, -0.1193F, -0.0266F));

		PartDefinition cube_r534 = rightAngularSurangular.addOrReplaceChild("cube_r534", CubeListBuilder.create().texOffs(56, 114).mirror().addBox(-0.2F, -1.5877F, -5.7265F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.8F, -0.5F, 0.7F, 0.9266F, -0.1193F, -0.0266F));

		PartDefinition cube_r535 = rightAngularSurangular.addOrReplaceChild("cube_r535", CubeListBuilder.create().texOffs(32, 132).mirror().addBox(-0.2F, -1.4631F, -6.0576F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.8F, -0.5F, 0.7F, 0.4554F, -0.1193F, -0.0266F));

		PartDefinition cube_r536 = rightAngularSurangular.addOrReplaceChild("cube_r536", CubeListBuilder.create().texOffs(148, 118).mirror().addBox(-0.2F, -0.0399F, -2.6755F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.8F, -0.5F, 0.7F, 0.5601F, -0.1193F, -0.0266F));

		PartDefinition cube_r537 = rightAngularSurangular.addOrReplaceChild("cube_r537", CubeListBuilder.create().texOffs(66, 157).mirror().addBox(-0.23F, 4.8935F, 0.064F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.8F, -0.5F, 0.7F, -0.9147F, -0.1193F, -0.0266F));

		PartDefinition cube_r538 = rightAngularSurangular.addOrReplaceChild("cube_r538", CubeListBuilder.create().texOffs(68, 128).mirror().addBox(0.0F, 2.4254F, -2.5774F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3F, 0.8424F, -5.215F, 0.5949F, -0.1155F, -0.0436F));

		PartDefinition cube_r539 = rightAngularSurangular.addOrReplaceChild("cube_r539", CubeListBuilder.create().texOffs(46, 132).mirror().addBox(0.0F, -0.0721F, -1.9385F, 1.0F, 4.0F, 2.0F, new CubeDeformation(0.008F)).mirror(false), PartPose.offsetAndRotation(-0.3F, 0.8424F, -5.215F, 0.5425F, -0.1155F, -0.0436F));

		PartDefinition cube_r540 = rightAngularSurangular.addOrReplaceChild("cube_r540", CubeListBuilder.create().texOffs(21, 138).mirror().addBox(-0.2F, -0.7989F, -4.1413F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.8F, -0.5F, 0.7F, 0.4379F, -0.1193F, -0.0266F));

		PartDefinition cube_r541 = rightAngularSurangular.addOrReplaceChild("cube_r541", CubeListBuilder.create().texOffs(132, 39).mirror().addBox(-0.2F, -0.0404F, -2.2228F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.8F, -0.5F, 0.7F, 0.6299F, -0.1193F, -0.0266F));

		PartDefinition rightDentary = rightAngularSurangular.addOrReplaceChild("rightDentary", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, 2.7F, -3.9F, 0.8727F, 0.0F, 0.0F));

		PartDefinition cube_r542 = rightDentary.addOrReplaceChild("cube_r542", CubeListBuilder.create().texOffs(159, 47).mirror().addBox(-0.3F, -0.0394F, -1.0106F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.7F, -4.4F, -12.6F, -0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r543 = rightDentary.addOrReplaceChild("cube_r543", CubeListBuilder.create().texOffs(159, 36).mirror().addBox(-0.3F, -0.056F, -0.9538F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(1.7F, -3.9F, -11.8F, -0.5411F, 0.0F, 0.0F));

		PartDefinition cube_r544 = rightDentary.addOrReplaceChild("cube_r544", CubeListBuilder.create().texOffs(50, 161).mirror().addBox(-0.3F, -0.5F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.8185F, -3.5344F, -11.319F, -0.194F, -0.0516F, -0.2568F));

		PartDefinition cube_r545 = rightDentary.addOrReplaceChild("cube_r545", CubeListBuilder.create().texOffs(157, 160).mirror().addBox(-0.2F, -0.7F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.5338F, -5.0367F, -12.3782F, -0.3296F, -0.0865F, -0.2474F));

		PartDefinition cube_r546 = rightDentary.addOrReplaceChild("cube_r546", CubeListBuilder.create().texOffs(160, 154).mirror().addBox(-0.1F, -1.1F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.5597F, -4.8064F, -13.7625F, 0.0927F, 0.0248F, -0.2606F));

		PartDefinition cube_r547 = rightDentary.addOrReplaceChild("cube_r547", CubeListBuilder.create().texOffs(161, 44).mirror().addBox(-0.1F, -0.5F, -1.2F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.5597F, -4.5161F, -14.3995F, 0.4147F, 0.1075F, -0.2392F));

		PartDefinition cube_r548 = rightDentary.addOrReplaceChild("cube_r548", CubeListBuilder.create().texOffs(141, 74).mirror().addBox(-0.5F, -1.8304F, -0.1073F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(1.9F, -3.6878F, -15.0479F, -0.925F, 0.0F, 0.0F));

		PartDefinition cube_r549 = rightDentary.addOrReplaceChild("cube_r549", CubeListBuilder.create().texOffs(143, 124).mirror().addBox(-0.5F, 0.2F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(1.9F, -3.4878F, -14.1479F, -0.4712F, 0.0F, 0.0F));

		PartDefinition cube_r550 = rightDentary.addOrReplaceChild("cube_r550", CubeListBuilder.create().texOffs(142, 54).mirror().addBox(-0.3F, -1.9117F, -9.9844F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(1.7F, -1.7F, -3.8F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r551 = rightDentary.addOrReplaceChild("cube_r551", CubeListBuilder.create().texOffs(16, 109).mirror().addBox(0.0F, 1.475F, -3.3962F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.4F, -2.8576F, -1.315F, -0.5478F, -0.1212F, 0.0717F));

		PartDefinition cube_r552 = rightDentary.addOrReplaceChild("cube_r552", CubeListBuilder.create().texOffs(127, 33).mirror().addBox(-0.8737F, 0.4141F, -1.9119F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(1.7581F, -2.9901F, -5.7876F, -0.3535F, -0.101F, 0.0119F));

		PartDefinition cube_r553 = rightDentary.addOrReplaceChild("cube_r553", CubeListBuilder.create().texOffs(120, 53).mirror().addBox(-0.8114F, 0.336F, -6.158F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(120, 0).mirror().addBox(-0.8114F, 1.036F, -6.158F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(1.7581F, -2.9901F, -5.7876F, -0.1617F, -0.0595F, -0.02F));

		PartDefinition cube_r554 = rightDentary.addOrReplaceChild("cube_r554", CubeListBuilder.create().texOffs(161, 59).mirror().addBox(0.0F, -0.5F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.9F, -3.4206F, -3.8597F, -0.1314F, -0.0865F, 0.0114F));

		PartDefinition cube_r555 = rightDentary.addOrReplaceChild("cube_r555", CubeListBuilder.create().texOffs(161, 56).mirror().addBox(0.3F, -0.5F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.8F, -3.7808F, -5.8295F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r556 = rightDentary.addOrReplaceChild("cube_r556", CubeListBuilder.create().texOffs(160, 158).mirror().addBox(0.3F, 3.1302F, -4.205F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(161, 41).mirror().addBox(0.4F, 3.7302F, -6.205F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.0F, -7.4F, -3.9F, -0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r557 = rightDentary.addOrReplaceChild("cube_r557", CubeListBuilder.create().texOffs(91, 115).mirror().addBox(-0.8737F, -0.4428F, -4.2466F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.7581F, -2.9901F, -5.7876F, 0.013F, -0.101F, 0.0119F));

		PartDefinition cube_r558 = rightDentary.addOrReplaceChild("cube_r558", CubeListBuilder.create().texOffs(57, 106).mirror().addBox(0.0F, -0.0327F, -4.9019F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(0.4F, -2.8576F, -1.315F, -0.129F, -0.1212F, 0.0717F));

		PartDefinition tail = hips.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(51, 0).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 15.0F, new CubeDeformation(0.003F))
				.texOffs(155, 9).addBox(1.0F, 0.2437F, 0.0149F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(155, 123).addBox(0.8F, 0.1219F, 3.0075F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(84, 154).addBox(0.7F, 0.1219F, 7.0075F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(155, 125).addBox(0.7F, 0.1219F, 11.0074F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(155, 9).mirror().addBox(-3.0F, 0.2437F, 0.0149F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(155, 123).mirror().addBox(-2.8F, 0.1219F, 3.0075F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(84, 154).mirror().addBox(-2.7F, 0.1219F, 7.0075F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(155, 125).mirror().addBox(-2.7F, 0.1219F, 11.0074F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.2582F, 10.3978F, -0.2608F, 0.3464F, -0.0443F));

		PartDefinition cube_r559 = tail.addOrReplaceChild("cube_r559", CubeListBuilder.create().texOffs(20, 157).addBox(-0.003F, -7.8383F, -1.0263F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.9763F, 14.1185F, -0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r560 = tail.addOrReplaceChild("cube_r560", CubeListBuilder.create().texOffs(35, 157).addBox(0.0F, -3.9897F, -0.1458F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.9763F, 14.1185F, -0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r561 = tail.addOrReplaceChild("cube_r561", CubeListBuilder.create().texOffs(157, 15).addBox(-0.003F, -7.8383F, -1.0263F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.9763F, 10.1185F, -0.4538F, 0.0F, 0.0F));

		PartDefinition cube_r562 = tail.addOrReplaceChild("cube_r562", CubeListBuilder.create().texOffs(157, 27).addBox(0.0F, -3.9897F, -0.1458F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.9763F, 10.1185F, -0.2269F, 0.0F, 0.0F));

		PartDefinition cube_r563 = tail.addOrReplaceChild("cube_r563", CubeListBuilder.create().texOffs(32, 156).addBox(-0.003F, -4.0728F, -0.0785F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -4.8569F, 6.5931F, -0.2531F, 0.0F, 0.0F));

		PartDefinition cube_r564 = tail.addOrReplaceChild("cube_r564", CubeListBuilder.create().texOffs(26, 155).addBox(0.0F, -3.8403F, -0.5745F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0569F, 6.5931F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r565 = tail.addOrReplaceChild("cube_r565", CubeListBuilder.create().texOffs(0, 148).addBox(0.0F, 4.7313F, 10.1825F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(36, 150).addBox(0.0F, 2.4313F, 6.1825F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(160, 19).addBox(0.0F, 0.7464F, 2.4418F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.895F, -0.7173F, 0.6021F, 0.0F, 0.0F));

		PartDefinition cube_r566 = tail.addOrReplaceChild("cube_r566", CubeListBuilder.create().texOffs(67, 77).addBox(0.0F, -7.6747F, -0.7264F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8257F, 2.7076F, -0.1134F, 0.0F, 0.0F));

		PartDefinition tail2 = tail.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(0, 22).addBox(-1.0F, -0.9477F, -0.0007F, 2.0F, 2.0F, 16.0F, new CubeDeformation(0.0F))
				.texOffs(156, 52).addBox(0.6F, 0.0785F, -0.0003F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(156, 54).addBox(0.5F, 0.0785F, 3.9997F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(156, 95).addBox(0.3F, 0.0785F, 7.9997F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(84, 156).addBox(0.1F, 0.0785F, 11.9997F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(156, 52).mirror().addBox(-2.6F, 0.0785F, -0.0003F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(156, 54).mirror().addBox(-2.5F, 0.0785F, 3.9997F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(156, 95).mirror().addBox(-2.3F, 0.0785F, 7.9997F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(84, 156).mirror().addBox(-2.1F, 0.0785F, 11.9997F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.0951F, 14.8991F, 0.2011F, 0.3549F, -0.0577F));

		PartDefinition cube_r567 = tail2.addOrReplaceChild("cube_r567", CubeListBuilder.create().texOffs(63, 153).addBox(0.0F, 1.9998F, 3.7765F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(152, 103).addBox(0.0F, -0.0002F, -0.1235F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.995F, 9.9827F, 0.4974F, 0.0F, 0.0F));

		PartDefinition cube_r568 = tail2.addOrReplaceChild("cube_r568", CubeListBuilder.create().texOffs(30, 148).addBox(-0.003F, -8.8383F, -0.8263F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8812F, 15.2194F, -0.8378F, 0.0F, 0.0F));

		PartDefinition cube_r569 = tail2.addOrReplaceChild("cube_r569", CubeListBuilder.create().texOffs(3, 159).addBox(0.0F, -2.9897F, -0.1458F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8812F, 15.2194F, -0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r570 = tail2.addOrReplaceChild("cube_r570", CubeListBuilder.create().texOffs(151, 158).addBox(0.0F, -2.9897F, -0.1458F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8812F, 11.2194F, -0.6283F, 0.0F, 0.0F));

		PartDefinition cube_r571 = tail2.addOrReplaceChild("cube_r571", CubeListBuilder.create().texOffs(148, 152).addBox(-0.003F, -7.8383F, -0.8263F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8812F, 11.2194F, -0.8552F, 0.0F, 0.0F));

		PartDefinition cube_r572 = tail2.addOrReplaceChild("cube_r572", CubeListBuilder.create().texOffs(145, 152).addBox(-0.003F, -7.8383F, -0.8263F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8812F, 7.2194F, -0.8727F, 0.0F, 0.0F));

		PartDefinition cube_r573 = tail2.addOrReplaceChild("cube_r573", CubeListBuilder.create().texOffs(77, 159).addBox(0.0F, -2.9897F, -0.1458F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8812F, 7.2194F, -0.6458F, 0.0F, 0.0F));

		PartDefinition cube_r574 = tail2.addOrReplaceChild("cube_r574", CubeListBuilder.create().texOffs(38, 157).addBox(0.0F, -3.9897F, -0.1458F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8812F, 3.2194F, -0.576F, 0.0F, 0.0F));

		PartDefinition cube_r575 = tail2.addOrReplaceChild("cube_r575", CubeListBuilder.create().texOffs(157, 21).addBox(-0.003F, -7.8383F, -1.0263F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8812F, 3.2194F, -0.8029F, 0.0F, 0.0F));

		PartDefinition cube_r576 = tail2.addOrReplaceChild("cube_r576", CubeListBuilder.create().texOffs(51, 150).addBox(0.0F, -0.0857F, -0.0595F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.895F, 4.9827F, 0.5149F, 0.0F, 0.0F));

		PartDefinition cube_r577 = tail2.addOrReplaceChild("cube_r577", CubeListBuilder.create().texOffs(39, 150).addBox(0.0F, -0.0884F, -0.0729F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.095F, 0.2827F, 0.5149F, 0.0F, 0.0F));

		PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(37, 22).addBox(-0.5F, -0.865F, 0.0084F, 1.0F, 2.0F, 16.0F, new CubeDeformation(0.003F))
				.texOffs(156, 93).addBox(-0.1F, 0.1263F, 0.0085F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(160, 111).addBox(0.5F, 0.1263F, 4.0085F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(116, 160).addBox(0.4F, 0.1263F, 8.0085F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(160, 127).addBox(0.2F, 0.1263F, 12.0085F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(160, 129).addBox(-0.1F, 0.1263F, 16.0085F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(156, 93).mirror().addBox(-1.9F, 0.1263F, 0.0085F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(160, 111).mirror().addBox(-1.5F, 0.1263F, 4.0085F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(116, 160).mirror().addBox(-1.4F, 0.1263F, 8.0085F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(160, 127).mirror().addBox(-1.2F, 0.1263F, 12.0085F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(160, 129).mirror().addBox(-0.9F, 0.1263F, 16.0085F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.1698F, 15.9994F, -0.2707F, 0.5527F, -0.3378F));

		PartDefinition cube_r578 = tail3.addOrReplaceChild("cube_r578", CubeListBuilder.create().texOffs(17, 150).addBox(0.0F, 19.9849F, 30.3407F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.995F, -23.7173F, 0.6021F, 0.0F, 0.0F));

		PartDefinition cube_r579 = tail3.addOrReplaceChild("cube_r579", CubeListBuilder.create().texOffs(67, 150).addBox(0.0F, -0.0778F, -1.0407F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.795F, 8.6827F, 0.5498F, 0.0F, 0.0F));

		PartDefinition cube_r580 = tail3.addOrReplaceChild("cube_r580", CubeListBuilder.create().texOffs(33, 148).addBox(0.0F, -11.4795F, 0.5033F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8114F, 15.32F, -0.7505F, 0.0F, 0.0F));

		PartDefinition cube_r581 = tail3.addOrReplaceChild("cube_r581", CubeListBuilder.create().texOffs(148, 36).addBox(-0.003F, -5.6476F, -0.2464F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8114F, 15.32F, -0.8901F, 0.0F, 0.0F));

		PartDefinition cube_r582 = tail3.addOrReplaceChild("cube_r582", CubeListBuilder.create().texOffs(65, 121).addBox(-0.003F, -11.5895F, -0.3316F, 0.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8114F, 11.42F, -0.8203F, 0.0F, 0.0F));

		PartDefinition cube_r583 = tail3.addOrReplaceChild("cube_r583", CubeListBuilder.create().texOffs(8, 127).addBox(-0.003F, -9.6143F, -0.3574F, 0.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8114F, 7.52F, -0.8203F, 0.0F, 0.0F));

		PartDefinition cube_r584 = tail3.addOrReplaceChild("cube_r584", CubeListBuilder.create().texOffs(161, 72).addBox(0.0F, -0.6089F, -0.485F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8114F, 3.52F, -0.6632F, 0.0F, 0.0F));

		PartDefinition cube_r585 = tail3.addOrReplaceChild("cube_r585", CubeListBuilder.create().texOffs(118, 132).addBox(-0.003F, -9.3976F, -0.5654F, 0.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8114F, 3.52F, -0.8727F, 0.0F, 0.0F));

		PartDefinition cube_r586 = tail3.addOrReplaceChild("cube_r586", CubeListBuilder.create().texOffs(54, 150).addBox(0.0F, -0.3063F, -0.9149F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.095F, 3.8827F, 0.48F, 0.0F, 0.0F));

		PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create().texOffs(37, 59).addBox(-0.5F, -0.7F, 0.0F, 1.0F, 2.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1502F, 16.0196F, -0.1333F, 0.3891F, -0.2391F));

		PartDefinition cube_r587 = tail4.addOrReplaceChild("cube_r587", CubeListBuilder.create().texOffs(14, 146).addBox(0.0F, 24.6848F, 38.9407F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(127, 143).addBox(0.0F, 22.3848F, 34.9407F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(118, 143).addBox(0.0F, 19.3848F, 30.9407F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.095F, -35.7173F, 0.6021F, 0.0F, 0.0F));

		PartDefinition cube_r588 = tail4.addOrReplaceChild("cube_r588", CubeListBuilder.create().texOffs(113, 145).addBox(-0.003F, -5.8031F, -0.1205F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6612F, 11.2004F, -0.9425F, 0.0F, 0.0F));

		PartDefinition cube_r589 = tail4.addOrReplaceChild("cube_r589", CubeListBuilder.create().texOffs(124, 136).addBox(0.0F, -13.6159F, 0.6496F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6612F, 11.2004F, -0.8029F, 0.0F, 0.0F));

		PartDefinition cube_r590 = tail4.addOrReplaceChild("cube_r590", CubeListBuilder.create().texOffs(48, 148).addBox(-0.003F, -5.8031F, -0.1205F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6612F, 7.2004F, -0.925F, 0.0F, 0.0F));

		PartDefinition cube_r591 = tail4.addOrReplaceChild("cube_r591", CubeListBuilder.create().texOffs(121, 136).addBox(0.0F, -13.6159F, 0.6496F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6612F, 7.2004F, -0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r592 = tail4.addOrReplaceChild("cube_r592", CubeListBuilder.create().texOffs(45, 148).addBox(-0.003F, -5.8031F, -0.1205F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6612F, 3.2004F, -0.925F, 0.0F, 0.0F));

		PartDefinition cube_r593 = tail4.addOrReplaceChild("cube_r593", CubeListBuilder.create().texOffs(136, 102).addBox(0.0F, -13.6159F, 0.6496F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6612F, 3.2004F, -0.7854F, 0.0F, 0.0F));

		PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create().texOffs(72, 18).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 2.0F, 14.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.1797F, 15.0112F, -0.2241F, 0.3926F, -0.2959F));

		PartDefinition cube_r594 = tail5.addOrReplaceChild("cube_r594", CubeListBuilder.create().texOffs(99, 12).addBox(0.0F, -0.8411F, -0.9325F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.2536F, 11.87F, 0.5498F, 0.0F, 0.0F));

		PartDefinition cube_r595 = tail5.addOrReplaceChild("cube_r595", CubeListBuilder.create().texOffs(153, 137).addBox(0.0F, 28.0849F, 43.9407F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.295F, -46.7173F, 0.6021F, 0.0F, 0.0F));

		PartDefinition cube_r596 = tail5.addOrReplaceChild("cube_r596", CubeListBuilder.create().texOffs(151, 151).addBox(-0.003F, -4.8031F, -0.1205F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3815F, 12.1892F, -0.9599F, 0.0F, 0.0F));

		PartDefinition cube_r597 = tail5.addOrReplaceChild("cube_r597", CubeListBuilder.create().texOffs(93, 148).addBox(0.0F, -10.6159F, 0.5496F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3815F, 12.1892F, -0.8203F, 0.0F, 0.0F));

		PartDefinition cube_r598 = tail5.addOrReplaceChild("cube_r598", CubeListBuilder.create().texOffs(95, 139).addBox(-0.003F, -6.8031F, -0.1205F, 0.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5815F, 8.2892F, -0.8901F, 0.0F, 0.0F));

		PartDefinition cube_r599 = tail5.addOrReplaceChild("cube_r599", CubeListBuilder.create().texOffs(12, 154).addBox(0.0F, -11.6159F, 0.8496F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5815F, 8.2892F, -0.7505F, 0.0F, 0.0F));

		PartDefinition cube_r600 = tail5.addOrReplaceChild("cube_r600", CubeListBuilder.create().texOffs(11, 136).addBox(-0.003F, -7.8031F, -0.1205F, 0.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4815F, 4.1892F, -0.8552F, 0.0F, 0.0F));

		PartDefinition cube_r601 = tail5.addOrReplaceChild("cube_r601", CubeListBuilder.create().texOffs(9, 154).addBox(0.0F, -12.6159F, 0.9496F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4815F, 4.1892F, -0.7156F, 0.0F, 0.0F));

		PartDefinition cube_r602 = tail5.addOrReplaceChild("cube_r602", CubeListBuilder.create().texOffs(61, 140).addBox(0.0F, -12.6159F, 0.6496F, 0.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4815F, 0.1892F, -0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r603 = tail5.addOrReplaceChild("cube_r603", CubeListBuilder.create().texOffs(11, 146).addBox(-0.003F, -5.8031F, -0.1205F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4815F, 0.1892F, -0.8378F, 0.0F, 0.0F));

		PartDefinition cube_r604 = tail5.addOrReplaceChild("cube_r604", CubeListBuilder.create().texOffs(60, 149).addBox(0.0F, -0.5434F, -0.0705F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.495F, 1.2827F, 0.637F, 0.0F, 0.0F));

		PartDefinition tail6 = tail5.addOrReplaceChild("tail6", CubeListBuilder.create().texOffs(70, 41).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 15.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0562F, 13.9047F, -0.2316F, 0.0625F, -0.1848F));

		PartDefinition cube_r605 = tail6.addOrReplaceChild("cube_r605", CubeListBuilder.create().texOffs(113, 158).addBox(0.0F, 0.1F, 3.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(157, 84).addBox(0.0F, -0.8F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.693F, 7.027F, 0.2531F, 0.0F, 0.0F));

		PartDefinition cube_r606 = tail6.addOrReplaceChild("cube_r606", CubeListBuilder.create().texOffs(129, 158).addBox(0.0F, -1.5F, -0.6F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.8872F, 2.9941F, 0.5149F, 0.0F, 0.0F));

		PartDefinition cube_r607 = tail6.addOrReplaceChild("cube_r607", CubeListBuilder.create().texOffs(82, 132).addBox(-0.003F, -10.1445F, 1.3709F, 0.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3253F, 8.9845F, -0.7505F, 0.0F, 0.0F));

		PartDefinition cube_r608 = tail6.addOrReplaceChild("cube_r608", CubeListBuilder.create().texOffs(0, 127).addBox(-0.003F, -9.782F, -0.3658F, 0.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3253F, 7.2845F, -0.733F, 0.0F, 0.0F));

		PartDefinition cube_r609 = tail6.addOrReplaceChild("cube_r609", CubeListBuilder.create().texOffs(115, 126).addBox(-0.003F, -9.8031F, -0.1205F, 0.0F, 10.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3253F, 2.9845F, -0.7156F, 0.0F, 0.0F));

		PartDefinition tail7 = tail6.addOrReplaceChild("tail7", CubeListBuilder.create().texOffs(86, 0).addBox(0.0F, -0.5F, 0.0F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -0.0749F, 14.8146F, -0.4012F, 0.0542F, -0.211F));

		PartDefinition cube_r610 = tail7.addOrReplaceChild("cube_r610", CubeListBuilder.create().texOffs(139, 102).addBox(-0.003F, -7.2217F, -0.1049F, 0.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.2503F, -0.0301F, -0.5585F, 0.0F, 0.0F));

		PartDefinition cube_r611 = tail7.addOrReplaceChild("cube_r611", CubeListBuilder.create().texOffs(104, 160).addBox(-0.003F, -2.9846F, 1.4194F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.5503F, 6.0699F, -0.8029F, 0.0F, 0.0F));

		PartDefinition cube_r612 = tail7.addOrReplaceChild("cube_r612", CubeListBuilder.create().texOffs(107, 160).addBox(0.0F, 1.6842F, 3.6547F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(9, 161).addBox(0.0F, 0.3842F, -0.3453F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.3679F, 0.2124F, 0.5323F, 0.0F, 0.0F));

		PartDefinition cube_r613 = tail7.addOrReplaceChild("cube_r613", CubeListBuilder.create().texOffs(3, 152).addBox(-0.003F, -4.374F, -0.0419F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.5503F, 4.0699F, -0.7679F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 166, 166);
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