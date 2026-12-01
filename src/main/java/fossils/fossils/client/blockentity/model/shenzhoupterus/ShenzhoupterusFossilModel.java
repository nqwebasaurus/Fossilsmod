package fossils.fossils.client.blockentity.model.shenzhoupterus;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class ShenzhoupterusFossilModel extends SkullModelBase {
	private final ModelPart fossil;
	private final ModelPart root;
	private final ModelPart chest1;
	private final ModelPart neck1;
	private final ModelPart neck5;
	private final ModelPart neck;
	private final ModelPart neck2;
	private final ModelPart neck3;
	private final ModelPart neck4;
	private final ModelPart neck6;
	private final ModelPart head;
	private final ModelPart jaw;
	private final ModelPart leftFace;
	private final ModelPart rightFace;
	private final ModelPart leftwing1;
	private final ModelPart leftwing2;
	private final ModelPart leftwing3;
	private final ModelPart lefthand2;
	private final ModelPart leftwing4;
	private final ModelPart leftwing5;
	private final ModelPart leftwing6;
	private final ModelPart leftwing7;
	private final ModelPart rightwing1;
	private final ModelPart rightwing2;
	private final ModelPart rightwing3;
	private final ModelPart righthand2;
	private final ModelPart rightwing4;
	private final ModelPart rightwing5;
	private final ModelPart rightwing6;
	private final ModelPart rightwing7;
	private final ModelPart body;
	private final ModelPart body2;
	private final ModelPart body3;
	private final ModelPart body1;
	private final ModelPart tail1;
	private final ModelPart leftleg1;
	private final ModelPart leftleg2;
	private final ModelPart leftfoot;
	private final ModelPart leftlegwing2;
	private final ModelPart leftlegwing1;
	private final ModelPart rightleg1;
	private final ModelPart rightleg2;
	private final ModelPart rightfoot;
	private final ModelPart rightlegwing2;
	private final ModelPart rightlegwing1;
	private final ModelPart bone2;
	private final ModelPart bone4;
	private final ModelPart bone;
	private final ModelPart bone3;

	public ShenzhoupterusFossilModel(ModelPart root) {
		this.fossil = root.getChild("fossil");
		this.root = this.fossil.getChild("root");
		this.chest1 = this.root.getChild("chest1");
		this.neck1 = this.chest1.getChild("neck1");
		this.neck5 = this.neck1.getChild("neck5");
		this.neck = this.neck5.getChild("neck");
		this.neck2 = this.neck.getChild("neck2");
		this.neck3 = this.neck2.getChild("neck3");
		this.neck4 = this.neck3.getChild("neck4");
		this.neck6 = this.neck4.getChild("neck6");
		this.head = this.neck6.getChild("head");
		this.jaw = this.head.getChild("jaw");
		this.leftFace = this.head.getChild("leftFace");
		this.rightFace = this.head.getChild("rightFace");
		this.leftwing1 = this.chest1.getChild("leftwing1");
		this.leftwing2 = this.leftwing1.getChild("leftwing2");
		this.leftwing3 = this.leftwing2.getChild("leftwing3");
		this.lefthand2 = this.leftwing3.getChild("lefthand2");
		this.leftwing4 = this.leftwing3.getChild("leftwing4");
		this.leftwing5 = this.leftwing4.getChild("leftwing5");
		this.leftwing6 = this.leftwing5.getChild("leftwing6");
		this.leftwing7 = this.leftwing6.getChild("leftwing7");
		this.rightwing1 = this.chest1.getChild("rightwing1");
		this.rightwing2 = this.rightwing1.getChild("rightwing2");
		this.rightwing3 = this.rightwing2.getChild("rightwing3");
		this.righthand2 = this.rightwing3.getChild("righthand2");
		this.rightwing4 = this.rightwing3.getChild("rightwing4");
		this.rightwing5 = this.rightwing4.getChild("rightwing5");
		this.rightwing6 = this.rightwing5.getChild("rightwing6");
		this.rightwing7 = this.rightwing6.getChild("rightwing7");
		this.body = this.chest1.getChild("body");
		this.body2 = this.body.getChild("body2");
		this.body3 = this.body2.getChild("body3");
		this.body1 = this.body3.getChild("body1");
		this.tail1 = this.body1.getChild("tail1");
		this.leftleg1 = this.body1.getChild("leftleg1");
		this.leftleg2 = this.leftleg1.getChild("leftleg2");
		this.leftfoot = this.leftleg2.getChild("leftfoot");
		this.leftlegwing2 = this.leftleg2.getChild("leftlegwing2");
		this.leftlegwing1 = this.leftleg1.getChild("leftlegwing1");
		this.rightleg1 = this.body1.getChild("rightleg1");
		this.rightleg2 = this.rightleg1.getChild("rightleg2");
		this.rightfoot = this.rightleg2.getChild("rightfoot");
		this.rightlegwing2 = this.rightleg2.getChild("rightlegwing2");
		this.rightlegwing1 = this.rightleg1.getChild("rightlegwing1");
		this.bone2 = this.body1.getChild("bone2");
		this.bone4 = this.body1.getChild("bone4");
		this.bone = this.chest1.getChild("bone");
		this.bone3 = this.chest1.getChild("bone3");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition fossil = partdefinition.addOrReplaceChild("fossil", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition root = fossil.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -26.054F, 0.9051F, 0.2618F, 0.0F, 0.0F));

		PartDefinition chest1 = root.addOrReplaceChild("chest1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0357F, -9.0218F, -3.5046F, 0.2874F, 0.2335F, -0.6642F));

		PartDefinition cube_r1 = chest1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(88, 107).addBox(-1.0765F, -3.4435F, -0.1032F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, 1.4399F, 0.0F, 0.0F));

		PartDefinition cube_r2 = chest1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(111, 69).addBox(-1.0765F, -2.9124F, -1.9811F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, 0.829F, 0.0F, 0.0F));

		PartDefinition cube_r3 = chest1.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(80, 111).addBox(-1.0765F, 0.3736F, -2.7014F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -0.48F, 0.0F, 0.0F));

		PartDefinition cube_r4 = chest1.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(108, 101).addBox(-1.0765F, -2.7954F, -0.1438F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -1.693F, 0.0F, 0.0F));

		PartDefinition cube_r5 = chest1.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(59, 110).addBox(-1.0765F, -3.2876F, 0.1893F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -1.5621F, 0.0F, 0.0F));

		PartDefinition cube_r6 = chest1.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(95, 21).addBox(-1.0765F, -1.2231F, -1.1879F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -1.7366F, 0.0F, 0.0F));

		PartDefinition cube_r7 = chest1.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(83, 107).addBox(-1.0765F, -0.9744F, -2.2764F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r8 = chest1.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(105, 51).mirror().addBox(-4.2026F, -1.8495F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.1031F, 0.2132F, -1.5072F));

		PartDefinition cube_r9 = chest1.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(54, 44).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.1959F, 0.1334F, -0.9816F));

		PartDefinition cube_r10 = chest1.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(60, 78).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.273F, -0.0043F, -0.4532F));

		PartDefinition cube_r11 = chest1.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(64, 102).mirror().addBox(-0.4668F, -0.9317F, -2.0723F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 6.1282F, 2.9671F, -0.283F, -0.294F, 0.0841F));

		PartDefinition cube_r12 = chest1.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(111, 66).mirror().addBox(-0.167F, -1.3301F, -0.8651F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 6.1282F, 2.9671F, 0.173F, -0.28F, -1.1532F));

		PartDefinition cube_r13 = chest1.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(69, 111).mirror().addBox(-0.2404F, -0.0254F, -1.5771F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 6.1282F, 2.9671F, -0.7946F, -0.4418F, -1.2478F));

		PartDefinition cube_r14 = chest1.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(102, 77).mirror().addBox(-1.3284F, -0.7273F, -0.2135F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false)
				.texOffs(103, 53).mirror().addBox(-1.3284F, -0.7273F, 1.0865F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 6.1282F, 2.9671F, -0.1699F, 0.1073F, 0.5581F));

		PartDefinition cube_r15 = chest1.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(103, 53).addBox(0.3284F, -0.7273F, 1.0865F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F))
				.texOffs(102, 77).addBox(0.3284F, -0.7273F, -0.2135F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -0.1699F, -0.1073F, -0.5581F));

		PartDefinition cube_r16 = chest1.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(88, 0).addBox(-1.5765F, -0.9465F, -0.2135F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r17 = chest1.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(69, 111).addBox(-0.7596F, -0.0254F, -1.5771F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -0.7946F, 0.4418F, 1.2478F));

		PartDefinition cube_r18 = chest1.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(111, 66).addBox(-0.833F, -1.3301F, -0.8651F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, 0.173F, 0.28F, 1.1532F));

		PartDefinition cube_r19 = chest1.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(64, 102).addBox(-0.5332F, -0.9317F, -2.0723F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -0.283F, 0.294F, -0.0841F));

		PartDefinition cube_r20 = chest1.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(76, 62).addBox(-0.0357F, -0.6F, -1.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1684F, 1.8969F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r21 = chest1.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(60, 78).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.273F, 0.0043F, 0.4532F));

		PartDefinition cube_r22 = chest1.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(54, 44).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.1959F, -0.1334F, 0.9816F));

		PartDefinition cube_r23 = chest1.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(105, 51).addBox(2.2026F, -1.8495F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.1031F, -0.2132F, 1.5072F));

		PartDefinition cube_r24 = chest1.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(43, 99).addBox(-0.5357F, -0.3123F, 0.6852F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.4212F, -0.7096F, 0.1047F, 0.0F, 0.0F));

		PartDefinition neck1 = chest1.addOrReplaceChild("neck1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.4982F, -0.0053F, 0.1558F, 0.0731F, 0.0995F));

		PartDefinition cube_r25 = neck1.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(13, 71).addBox(-0.0357F, -0.5317F, 0.0483F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4136F, -0.9511F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r26 = neck1.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(17, 103).addBox(-0.5357F, -0.9F, -1.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4445F, -0.5867F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck5 = neck1.addOrReplaceChild("neck5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.4421F, -1.9435F, -0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r27 = neck5.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(71, 39).addBox(-0.0357F, -0.7F, 1.4F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.777F, -2.4366F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r28 = neck5.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(10, 99).addBox(-0.5357F, -0.9F, -2.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.4F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck = neck5.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1335F, -1.7418F, -0.035F, 0.2197F, 0.035F));

		PartDefinition cube_r29 = neck.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(13, 74).addBox(-0.5357F, -0.8259F, -5.0016F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1044F, -0.0591F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r30 = neck.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(103, 97).addBox(-0.0357F, -0.9F, -1.9F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.3475F, -1.2722F, -0.1571F, 0.0F, 0.0F));

		PartDefinition neck2 = neck.addOrReplaceChild("neck2", CubeListBuilder.create().texOffs(60, 80).addBox(-0.5357F, -0.8178F, -3.9187F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.9631F, -4.991F, -0.3269F, 0.1792F, -0.0151F));

		PartDefinition cube_r31 = neck2.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(24, 104).addBox(0.0F, -0.5F, -0.6F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -1.3696F, -1.6769F, 0.0785F, 0.0F, 0.0F));

		PartDefinition neck3 = neck2.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.3446F, -3.8103F, -0.0225F, 0.2181F, -0.0049F));

		PartDefinition cube_r32 = neck3.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(104, 8).addBox(0.0F, -1.3F, -1.8F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -0.2966F, -1.3168F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r33 = neck3.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(79, 62).addBox(-0.5357F, -0.3F, -3.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -0.198F, -0.4517F, -0.0873F, 0.0F, 0.0F));

		PartDefinition neck4 = neck3.addOrReplaceChild("neck4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1729F, -3.9859F, -0.0366F, 0.1761F, 0.0366F));

		PartDefinition cube_r34 = neck4.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(5, 104).addBox(0.0F, -1.0F, -1.0F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -1.0768F, -2.1508F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r35 = neck4.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(79, 74).addBox(-0.5357F, -0.3F, -9.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.0F, -0.2033F, 5.5443F, -0.0873F, 0.0F, 0.0F));

		PartDefinition neck6 = neck4.addOrReplaceChild("neck6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -1.2716F, -3.8716F, 0.1035F, 0.1655F, 0.1035F));

		PartDefinition cube_r36 = neck6.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(13, 67).addBox(0.0F, -1.2F, -3.6F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -0.8486F, -0.6445F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r37 = neck6.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(26, 74).addBox(0.0F, -0.9F, -1.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, 0.0318F, -1.6063F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r38 = neck6.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(74, 39).addBox(-0.5357F, -0.3F, -10.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.0F, 0.6967F, 5.5443F, -0.0873F, 0.0F, 0.0F));

		PartDefinition head = neck6.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0669F, -4.1919F, 1.5097F, 0.0F, 0.0F));

		PartDefinition cube_r39 = head.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(93, 77).addBox(-0.5F, 0.6F, -1.6F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-1.0357F, -0.5898F, -3.4777F, -1.8937F, 0.0F, 0.0F));

		PartDefinition cube_r40 = head.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(75, 20).addBox(-1.0F, -0.5649F, -2.6475F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.5357F, -0.8946F, -2.0138F, -2.2602F, 0.0F, 0.0F));

		PartDefinition cube_r41 = head.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(75, 26).addBox(-1.5F, 0.0F, -3.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.0357F, -0.0199F, -0.8583F, -1.8239F, 0.0F, 0.0F));

		PartDefinition cube_r42 = head.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(77, 0).addBox(-1.5F, -1.5F, -1.9F, 3.0F, 4.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.0357F, -1.5207F, -0.7714F, -3.1329F, 0.0F, 0.0F));

		PartDefinition cube_r43 = head.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(93, 85).addBox(-1.0F, -0.0609F, -0.9885F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.5357F, -1.5966F, 2.0963F, -0.9687F, 0.0F, 0.0F));

		PartDefinition cube_r44 = head.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(51, 65).addBox(-1.5F, -2.0F, -4.0F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -5.6563F, 3.3581F, 1.3614F, 0.0F, 0.0F));

		PartDefinition cube_r45 = head.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(96, 53).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.0357F, -7.656F, 3.393F, 0.5934F, 0.0F, 0.0F));

		PartDefinition cube_r46 = head.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(87, 48).addBox(-1.5F, -1.0F, -0.4F, 3.0F, 2.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.0357F, -6.684F, 1.7758F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r47 = head.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(88, 5).addBox(-1.5F, -0.5F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.0357F, -1.6909F, 1.5141F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r48 = head.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(60, 17).addBox(-1.0F, -2.5F, -0.725F, 3.0F, 3.0F, 4.0F, new CubeDeformation(0.005F))
				.texOffs(93, 81).addBox(-1.0F, 0.0F, 1.7F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F))
				.texOffs(87, 43).addBox(-1.0F, 0.0F, 0.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5357F, -4.6198F, -3.255F, -1.6057F, 0.0F, 0.0F));

		PartDefinition cube_r49 = head.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(60, 0).addBox(-1.0F, -1.8F, -3.7F, 3.0F, 2.0F, 5.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.5357F, -5.1443F, -5.4287F, -1.1694F, 0.0F, 0.0F));

		PartDefinition cube_r50 = head.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(34, 89).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 4.0F, 1.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(-0.0357F, -8.9306F, -1.535F, -0.4276F, 0.0F, 0.0F));

		PartDefinition cube_r51 = head.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(69, 92).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -9.223F, -2.4913F, -0.2967F, 0.0F, 0.0F));

		PartDefinition cube_r52 = head.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(0, 67).addBox(-1.5F, -0.5F, -4.3F, 3.0F, 4.0F, 3.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.0357F, -8.7343F, -1.187F, 0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r53 = head.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(60, 8).addBox(-1.5F, -2.0F, -1.5F, 3.0F, 4.0F, 4.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.0357F, -6.3483F, -0.4406F, -0.3403F, 0.0F, 0.0F));

		PartDefinition cube_r54 = head.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(51, 78).addBox(-0.5F, -1.675F, -2.4F, 1.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -2.0072F, 5.552F, -2.9758F, 0.0F, 0.0F));

		PartDefinition cube_r55 = head.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(61, 44).addBox(-0.5F, -1.825F, -1.7F, 1.0F, 3.0F, 5.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.0357F, -5.2514F, 5.4261F, 3.1416F, 0.0F, 0.0F));

		PartDefinition cube_r56 = head.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(21, 37).addBox(-0.5F, -0.3F, -3.0F, 1.0F, 4.0F, 4.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.0357F, 0.0753F, 3.1623F, -2.8449F, 0.0F, 0.0F));

		PartDefinition cube_r57 = head.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(76, 53).addBox(-0.5F, -2.2F, -2.1F, 1.0F, 5.0F, 3.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.0357F, -1.0391F, 1.2628F, -2.1468F, 0.0F, 0.0F));

		PartDefinition cube_r58 = head.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(0, 20).addBox(-0.5F, -1.1856F, -14.7996F, 1.0F, 1.0F, 15.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(-0.0357F, -14.5724F, -9.5522F, -1.1083F, 0.0F, 0.0F));

		PartDefinition cube_r59 = head.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(33, 20).addBox(-0.5F, -0.4856F, -10.7996F, 1.0F, 1.0F, 12.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(-0.0357F, -5.463F, -4.3264F, -1.1126F, 0.0F, 0.0F));

		PartDefinition cube_r60 = head.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(113, 95).addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -9.1409F, 6.7079F, 2.1642F, 0.0F, 0.0F));

		PartDefinition cube_r61 = head.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(45, 103).addBox(-0.5F, -3.85F, -0.175F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, 0.1095F, 10.9613F, 1.3788F, 0.0F, 0.0F));

		PartDefinition cube_r62 = head.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(37, 83).addBox(-0.5F, -0.8482F, -3.8813F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.0357F, 0.1572F, 10.9446F, -0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r63 = head.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(82, 80).addBox(-0.5F, -0.8482F, -3.8813F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(-0.0357F, 0.1572F, 10.9446F, -0.5149F, 0.0F, 0.0F));

		PartDefinition cube_r64 = head.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(12, 81).addBox(-0.5F, -0.8482F, -3.8813F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.149F)), PartPose.offsetAndRotation(-0.0357F, 0.1572F, 10.9446F, -0.7069F, 0.0F, 0.0F));

		PartDefinition cube_r65 = head.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(71, 80).addBox(-0.5F, -0.8482F, -0.5813F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -2.3892F, 8.8455F, -0.8814F, 0.0F, 0.0F));

		PartDefinition cube_r66 = head.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(113, 107).addBox(-0.5F, -0.1482F, -0.1313F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -2.9661F, 8.449F, 0.6021F, 0.0F, 0.0F));

		PartDefinition cube_r67 = head.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(88, 21).addBox(-0.5F, -0.1482F, -1.8313F, 1.0F, 5.0F, 2.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(-0.0357F, -6.7091F, 8.0367F, 0.2967F, 0.0F, 0.0F));

		PartDefinition cube_r68 = head.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(74, 113).addBox(-0.5F, 0.5493F, -0.8195F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -7.9591F, 7.4117F, 0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r69 = head.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(60, 113).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -7.9591F, 7.4117F, -1.0908F, 0.0F, 0.0F));

		PartDefinition cube_r70 = head.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(55, 113).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -8.5605F, 7.0993F, -2.6791F, 0.0F, 0.0F));

		PartDefinition cube_r71 = head.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(50, 113).addBox(-0.5F, -0.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -9.6849F, 6.2674F, 0.6807F, 0.0F, 0.0F));

		PartDefinition cube_r72 = head.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(106, 13).addBox(-0.5F, -2.85F, -0.85F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -13.4724F, 2.29F, 0.9774F, 0.0F, 0.0F));

		PartDefinition cube_r73 = head.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(20, 109).addBox(-0.5F, -1.85F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -12.3796F, 3.5923F, 0.8727F, 0.0F, 0.0F));

		PartDefinition cube_r74 = head.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(109, 9).addBox(-0.5F, -1.85F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -11.2203F, 4.8356F, 0.8203F, 0.0F, 0.0F));

		PartDefinition cube_r75 = head.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(113, 104).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -10.7253F, 5.3306F, 2.3562F, 0.0F, 0.0F));

		PartDefinition cube_r76 = head.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(113, 101).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -10.2051F, 5.799F, -2.4086F, 0.0F, 0.0F));

		PartDefinition cube_r77 = head.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(45, 113).addBox(-0.5F, -0.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -9.6849F, 6.2674F, -0.8378F, 0.0F, 0.0F));

		PartDefinition cube_r78 = head.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(86, 97).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -16.485F, -3.662F, 1.0123F, 0.0F, 0.0F));

		PartDefinition cube_r79 = head.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(106, 0).addBox(-0.5F, -2.85F, -0.85F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -17.0251F, -3.2167F, 0.9338F, 0.0F, 0.0F));

		PartDefinition cube_r80 = head.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(50, 105).addBox(-0.5F, -5.4355F, -1.1964F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -17.0251F, -3.2167F, 0.8029F, 0.0F, 0.0F));

		PartDefinition cube_r81 = head.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(91, 97).addBox(-0.5F, -10.0771F, -1.4738F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -17.0251F, -3.2167F, 0.7505F, 0.0F, 0.0F));

		PartDefinition cube_r82 = head.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(48, 87).addBox(-0.5F, -9.25F, -0.825F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -23.8091F, -10.436F, 0.7156F, 0.0F, 0.0F));

		PartDefinition cube_r83 = head.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(16, 87).addBox(-0.5F, -7.7337F, -0.5144F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(-0.0357F, -30.1138F, -16.5296F, -2.6965F, 0.0F, 0.0F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0027F, -2.3927F, -5.7807F, -1.535F, -0.0006F, -0.0013F));

		PartDefinition cube_r84 = jaw.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(102, 81).mirror().addBox(-0.1344F, -1.5723F, -1.85F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(102, 85).mirror().addBox(-0.1344F, -0.8723F, -1.85F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.4801F, -0.2082F, -1.2915F, 2.244F, -0.0263F, -0.0129F));

		PartDefinition cube_r85 = jaw.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(54, 34).mirror().addBox(-0.5F, -1.0F, -4.5F, 1.0F, 2.0F, 7.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.8463F, 4.9745F, -6.7828F, 0.6777F, -0.0388F, -0.0167F));

		PartDefinition cube_r86 = jaw.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(31, 103).mirror().addBox(-0.5F, -0.85F, -2.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(90, 111).mirror().addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-1.1133F, -0.2037F, -1.3278F, 2.9682F, -0.0289F, -0.0046F));

		PartDefinition cube_r87 = jaw.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(38, 103).mirror().addBox(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.139F)).mirror(false), PartPose.offsetAndRotation(-1.1129F, 0.891F, -1.1643F, -2.835F, -0.0289F, -0.0046F));

		PartDefinition cube_r88 = jaw.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(96, 103).mirror().addBox(-0.5F, 0.3F, -0.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.2002F, 0.6776F, 1.8161F, -2.5296F, -0.0289F, -0.0046F));

		PartDefinition cube_r89 = jaw.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(95, 111).mirror().addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.1894F, -0.3499F, 1.2784F, -1.5697F, -0.0289F, -0.0046F));

		PartDefinition cube_r90 = jaw.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(5, 93).mirror().addBox(-0.2492F, -0.4105F, -0.1483F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.156F)).mirror(false), PartPose.offsetAndRotation(-0.344F, 18.6096F, -24.4627F, 0.6119F, -0.006F, -0.0129F));

		PartDefinition cube_r91 = jaw.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(33, 34).mirror().addBox(-0.2178F, -1.3969F, -16.984F, 1.0F, 2.0F, 9.0F, new CubeDeformation(-0.156F)).mirror(false), PartPose.offsetAndRotation(-1.3051F, 2.8918F, -3.5915F, 0.6822F, -0.0365F, -0.0211F));

		PartDefinition cube_r92 = jaw.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(105, 36).mirror().addBox(-0.5F, -0.15F, -0.15F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-1.1361F, 1.5805F, -0.4155F, 1.9908F, -0.0291F, -0.0021F));

		PartDefinition cube_r93 = jaw.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(103, 102).mirror().addBox(-0.1344F, -0.7078F, 1.0656F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-1.4801F, -0.2082F, -1.2915F, -1.1071F, -0.0272F, -0.0105F));

		PartDefinition cube_r94 = jaw.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(53, 87).mirror().addBox(-0.1664F, 0.9744F, -0.1151F, 1.0F, 6.0F, 2.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-1.4801F, -0.2082F, -1.2915F, -0.9324F, -0.0397F, -0.0144F));

		PartDefinition cube_r95 = jaw.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(5, 75).mirror().addBox(-0.1664F, 5.8545F, -0.6403F, 1.0F, 7.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-1.4801F, -0.2082F, -1.2915F, -0.8451F, -0.0397F, -0.0144F));

		PartDefinition cube_r96 = jaw.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(21, 92).mirror().addBox(-0.5F, -3.825F, -1.85F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.5449F, 11.7897F, -11.0992F, -0.5048F, -0.0397F, -0.0144F));

		PartDefinition cube_r97 = jaw.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(97, 58).mirror().addBox(-0.1664F, 0.907F, -13.2268F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-1.3051F, 2.8918F, -3.5915F, 0.6297F, -0.0397F, -0.0144F));

		PartDefinition cube_r98 = jaw.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(96, 94).mirror().addBox(-0.7739F, -1.7457F, -0.2646F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.194F, 12.8096F, -12.6627F, 2.1306F, -0.0406F, -0.0116F));

		PartDefinition cube_r99 = jaw.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(42, 56).mirror().addBox(-0.1664F, -1.0162F, 9.5968F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(-1.3051F, 2.8918F, -3.5915F, -2.4683F, -0.0397F, -0.0144F));

		PartDefinition cube_r100 = jaw.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(79, 97).mirror().addBox(-0.7739F, -0.358F, 1.4142F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.194F, 12.8096F, -12.6627F, -2.6254F, -0.0406F, -0.0116F));

		PartDefinition cube_r101 = jaw.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(90, 59).mirror().addBox(-0.7739F, 3.0833F, -1.5816F, 1.0F, 5.0F, 2.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.194F, 12.8096F, -12.6627F, -1.0808F, -0.0406F, -0.0116F));

		PartDefinition cube_r102 = jaw.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(38, 95).mirror().addBox(-0.2415F, -6.3731F, -0.5144F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.344F, 18.6096F, -24.4627F, -1.1508F, -0.0105F, -0.0054F));

		PartDefinition cube_r103 = jaw.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(35, 76).mirror().addBox(-0.1515F, -0.3968F, 0.4565F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6594F, 2.0847F, 0.7355F, 0.3665F, -0.0515F, -0.011F));

		PartDefinition cube_r104 = jaw.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(88, 9).mirror().addBox(-0.0782F, -0.4498F, -3.465F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6594F, 2.0847F, 0.7355F, 0.2689F, -0.198F, -0.0682F));

		PartDefinition cube_r105 = jaw.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(0, 58).mirror().addBox(-0.1492F, -0.1416F, 0.0021F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.156F)).mirror(false)
				.texOffs(79, 102).mirror().addBox(-0.1492F, 0.5584F, 5.0021F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.156F)).mirror(false), PartPose.offsetAndRotation(-0.4763F, 16.9774F, -22.5711F, 0.7124F, -0.0192F, -0.0243F));

		PartDefinition cube_r106 = jaw.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(74, 46).mirror().addBox(-0.0803F, -0.0513F, 2.2695F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.156F)).mirror(false), PartPose.offsetAndRotation(-0.344F, 18.6096F, -24.4627F, 0.6298F, -0.0365F, -0.0211F));

		PartDefinition cube_r107 = jaw.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(88, 9).addBox(0.0782F, -0.4498F, -3.465F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5934F, 2.0847F, 0.7355F, 0.2689F, 0.198F, 0.0682F));

		PartDefinition cube_r108 = jaw.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(35, 76).addBox(0.1515F, -0.3968F, 0.4565F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5934F, 2.0847F, 0.7355F, 0.3665F, 0.0515F, 0.011F));

		PartDefinition cube_r109 = jaw.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(38, 95).addBox(-0.7585F, -6.3731F, -0.5144F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.2779F, 18.6096F, -24.4627F, -1.1508F, 0.0105F, 0.0054F));

		PartDefinition cube_r110 = jaw.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(90, 59).addBox(-0.2261F, 3.0833F, -1.5816F, 1.0F, 5.0F, 2.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.1279F, 12.8096F, -12.6627F, -1.0808F, 0.0406F, 0.0116F));

		PartDefinition cube_r111 = jaw.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(79, 97).addBox(-0.2261F, -0.358F, 1.4142F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.1279F, 12.8096F, -12.6627F, -2.6254F, 0.0406F, 0.0116F));

		PartDefinition cube_r112 = jaw.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(42, 56).addBox(-0.8336F, -1.0162F, 9.5968F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(1.2391F, 2.8918F, -3.5915F, -2.4683F, 0.0397F, 0.0144F));

		PartDefinition cube_r113 = jaw.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(96, 94).addBox(-0.2261F, -1.7457F, -0.2646F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.1279F, 12.8096F, -12.6627F, 2.1306F, 0.0406F, 0.0116F));

		PartDefinition cube_r114 = jaw.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(97, 58).addBox(-0.8336F, 0.907F, -13.2268F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.2391F, 2.8918F, -3.5915F, 0.6297F, 0.0397F, 0.0144F));

		PartDefinition cube_r115 = jaw.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(21, 92).addBox(-0.5F, -3.825F, -1.85F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.4789F, 11.7897F, -11.0992F, -0.5048F, 0.0397F, 0.0144F));

		PartDefinition cube_r116 = jaw.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(5, 75).addBox(-0.8336F, 5.8545F, -0.6403F, 1.0F, 7.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.4141F, -0.2082F, -1.2915F, -0.8451F, 0.0397F, 0.0144F));

		PartDefinition cube_r117 = jaw.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(53, 87).addBox(-0.8336F, 0.9744F, -0.1151F, 1.0F, 6.0F, 2.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(1.4141F, -0.2082F, -1.2915F, -0.9324F, 0.0397F, 0.0144F));

		PartDefinition cube_r118 = jaw.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(103, 102).addBox(-0.8656F, -0.7078F, 1.0656F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(1.4141F, -0.2082F, -1.2915F, -1.1071F, 0.0272F, 0.0105F));

		PartDefinition cube_r119 = jaw.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(105, 36).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.07F, 1.5805F, -0.4155F, 1.9908F, 0.0291F, 0.0021F));

		PartDefinition cube_r120 = jaw.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(33, 34).addBox(-0.7822F, -1.3969F, -16.984F, 1.0F, 2.0F, 9.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(1.2391F, 2.8918F, -3.5915F, 0.6822F, 0.0365F, 0.0211F));

		PartDefinition cube_r121 = jaw.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(74, 46).addBox(-0.9197F, -0.0513F, 2.2695F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(0.2779F, 18.6096F, -24.4627F, 0.6298F, 0.0365F, 0.0211F));

		PartDefinition cube_r122 = jaw.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(79, 102).addBox(-0.8508F, 0.5584F, 5.0021F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.156F))
				.texOffs(0, 58).addBox(-0.8508F, -0.1416F, 0.0021F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(0.4103F, 16.9774F, -22.5711F, 0.7124F, 0.0192F, 0.0243F));

		PartDefinition cube_r123 = jaw.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(5, 93).addBox(-0.7508F, -0.4105F, -0.1483F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(0.2779F, 18.6096F, -24.4627F, 0.6119F, 0.006F, 0.0129F));

		PartDefinition cube_r124 = jaw.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(95, 111).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.1233F, -0.3499F, 1.2784F, -1.5697F, 0.0289F, 0.0046F));

		PartDefinition cube_r125 = jaw.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(96, 103).addBox(-0.5F, 0.3F, -0.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.1341F, 0.6776F, 1.8161F, -2.5296F, 0.0289F, 0.0046F));

		PartDefinition cube_r126 = jaw.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(38, 103).addBox(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.139F)), PartPose.offsetAndRotation(1.0469F, 0.891F, -1.1643F, -2.835F, 0.0289F, 0.0046F));

		PartDefinition cube_r127 = jaw.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(90, 111).addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F))
				.texOffs(31, 103).addBox(-0.5F, -0.85F, -2.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.0472F, -0.2037F, -1.3278F, 2.9682F, 0.0289F, 0.0046F));

		PartDefinition cube_r128 = jaw.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(102, 85).addBox(-0.8656F, -0.8723F, -1.85F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F))
				.texOffs(102, 81).addBox(-0.8656F, -1.5723F, -1.85F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.4141F, -0.2082F, -1.2915F, 2.244F, 0.0263F, 0.0129F));

		PartDefinition cube_r129 = jaw.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(54, 34).addBox(-0.5F, -1.0F, -4.5F, 1.0F, 2.0F, 7.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.7802F, 4.9745F, -6.7828F, 0.6777F, 0.0388F, 0.0167F));

		PartDefinition leftFace = head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3693F, -10.615F, -34.5902F, 0.0F, 0.0175F, 0.0F));

		PartDefinition cube_r130 = leftFace.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(71, 33).addBox(-3.0F, -1.0F, -2.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(1.1783F, 6.915F, 37.5588F, 1.0153F, 1.1656F, -0.5221F));

		PartDefinition cube_r131 = leftFace.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(93, 107).addBox(-1.0F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(1.1704F, 2.959F, 38.0094F, 0.7112F, -0.3076F, 0.0549F));

		PartDefinition cube_r132 = leftFace.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(97, 17).addBox(-3.0F, -1.0F, -1.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(1.171F, 4.9587F, 37.9745F, -0.5487F, 1.1374F, -0.5864F));

		PartDefinition cube_r133 = leftFace.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(51, 72).addBox(-3.0F, -1.0F, -4.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.8854F, 5.0415F, 38.7172F, 1.1056F, 1.3059F, -0.4061F));

		PartDefinition cube_r134 = leftFace.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(97, 14).addBox(-3.0F, -1.0F, -1.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.8854F, 5.0415F, 38.7172F, -0.3867F, 1.3059F, -0.4061F));

		PartDefinition cube_r135 = leftFace.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(111, 72).addBox(-1.0F, -0.5F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(1.1709F, 4.4588F, 37.9832F, -0.0487F, 1.2039F, -0.0457F));

		PartDefinition cube_r136 = leftFace.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(95, 27).addBox(-3.0F, -0.5F, -1.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1858F, 8.9764F, 37.1293F, -0.1452F, 1.2007F, -0.1364F));

		PartDefinition cube_r137 = leftFace.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(10, 107).addBox(-1.0F, -2.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1861F, 7.4878F, 37.1065F, -1.7786F, -0.4886F, 0.0954F));

		PartDefinition cube_r138 = leftFace.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(109, 20).addBox(-0.4317F, 0.0773F, -0.5194F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F))
				.texOffs(106, 30).addBox(-0.4317F, 0.0773F, -0.0194F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.8031F, 7.1968F, 34.9675F, 2.8012F, -0.0261F, 0.0023F));

		PartDefinition cube_r139 = leftFace.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(60, 106).addBox(-0.4317F, -2.5371F, 0.1148F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.8031F, 7.1968F, 34.9675F, 1.2741F, -0.0261F, 0.0023F));

		PartDefinition cube_r140 = leftFace.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(55, 106).addBox(-0.4317F, -0.9281F, -0.2535F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.093F))
				.texOffs(5, 98).addBox(-0.4317F, -2.9281F, -0.8535F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.8031F, 7.1968F, 34.9675F, 0.8377F, -0.0261F, 0.0023F));

		PartDefinition cube_r141 = leftFace.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(109, 86).addBox(-0.4317F, 0.0108F, 0.7263F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)), PartPose.offsetAndRotation(0.8031F, 7.1968F, 34.9675F, -0.5585F, -0.0261F, 0.0023F));

		PartDefinition cube_r142 = leftFace.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(109, 80).addBox(-0.4317F, -0.7619F, 0.9589F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.8031F, 7.1968F, 34.9675F, -0.9949F, -0.0261F, 0.0023F));

		PartDefinition cube_r143 = leftFace.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(109, 83).addBox(-0.4317F, -1.8438F, 0.0234F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.8031F, 7.1968F, 34.9675F, -1.7366F, -0.0261F, 0.0023F));

		PartDefinition cube_r144 = leftFace.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(109, 77).addBox(-0.4317F, -1.2364F, -1.4284F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.8031F, 7.1968F, 34.9675F, -2.6704F, -0.0261F, 0.0023F));

		PartDefinition cube_r145 = leftFace.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(109, 57).addBox(-0.3817F, -0.4934F, -1.2481F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F))
				.texOffs(109, 23).addBox(-0.6067F, -0.4934F, -1.2481F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.8031F, 7.1968F, 34.9675F, 2.5569F, -0.0261F, 0.0023F));

		PartDefinition cube_r146 = leftFace.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(85, 59).addBox(-0.4317F, 0.1985F, -0.9192F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.8031F, 7.1968F, 34.9675F, 2.4347F, -0.0261F, 0.0023F));

		PartDefinition cube_r147 = leftFace.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(87, 37).addBox(-0.5F, -0.6149F, -2.5228F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(1.075F, 9.0508F, 33.2592F, -0.4669F, -0.0171F, 0.0036F));

		PartDefinition cube_r148 = leftFace.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(110, 112).addBox(-0.5F, 0.3417F, 0.3359F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(1.075F, 9.0508F, 33.2592F, 0.349F, -0.0171F, 0.0036F));

		PartDefinition cube_r149 = leftFace.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(105, 112).addBox(-0.5F, 0.75F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F))
				.texOffs(40, 112).addBox(-0.5F, 0.45F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F))
				.texOffs(109, 5).addBox(-0.5F, -1.35F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.298F))
				.texOffs(100, 111).addBox(-0.5F, 0.05F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(1.075F, 9.0508F, 33.2592F, 1.0035F, -0.0171F, 0.0036F));

		PartDefinition cube_r150 = leftFace.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(60, 92).addBox(-0.4944F, -0.6146F, -1.2564F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.9553F, 0.4319F, 28.4733F, 2.1535F, -0.0292F, -0.0497F));

		PartDefinition cube_r151 = leftFace.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(98, 41).addBox(-0.4455F, -0.2745F, -0.1668F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.109F, -19.1404F, 18.0961F, 2.075F, -0.027F, -0.0527F));

		PartDefinition cube_r152 = leftFace.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(103, 93).addBox(-0.4455F, -0.3418F, -2.7592F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.0671F, -20.0912F, 17.7891F, 1.9528F, -0.027F, -0.0527F));

		PartDefinition cube_r153 = leftFace.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(10, 103).addBox(-0.4455F, -0.431F, -4.3527F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.0671F, -20.0912F, 17.7891F, 1.9877F, -0.027F, -0.0527F));

		PartDefinition cube_r154 = leftFace.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(0, 48).addBox(-0.4455F, -0.6481F, -11.935F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.0671F, -20.0912F, 17.7891F, 2.0401F, -0.027F, -0.0527F));

		PartDefinition cube_r155 = leftFace.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(66, 65).addBox(-0.5F, -1.0F, -2.5F, 1.0F, 2.0F, 5.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0486F, -11.2336F, 24.4901F, 2.3064F, -0.201F, -0.1416F));

		PartDefinition cube_r156 = leftFace.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(21, 46).addBox(-0.8309F, -0.7647F, -8.8074F, 1.0F, 1.0F, 9.0F, new CubeDeformation(-0.205F)), PartPose.offsetAndRotation(0.43F, -20.0515F, 18.1855F, 2.2755F, -0.2046F, -0.1367F));

		PartDefinition cube_r157 = leftFace.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(71, 86).addBox(-0.8309F, -0.4147F, -0.2073F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.19F))
				.texOffs(59, 56).addBox(-0.8309F, -0.8147F, -0.2073F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.4833F, -12.8926F, 22.886F, 2.158F, -0.201F, -0.1416F));

		PartDefinition cube_r158 = leftFace.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(19, 57).addBox(-0.8309F, -0.2147F, -0.1073F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.775F, -12.3003F, 21.879F, 2.0358F, -0.201F, -0.1416F));

		PartDefinition cube_r159 = leftFace.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(17, 66).addBox(-0.8309F, -0.2147F, -0.1073F, 1.0F, 2.0F, 5.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.9089F, -8.2416F, 24.0397F, 2.0707F, -0.201F, -0.1416F));

		PartDefinition cube_r160 = leftFace.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(42, 46).addBox(-0.5F, -0.9F, -7.9F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5137F, -9.8474F, 23.268F, 1.9703F, -0.027F, -0.0527F));

		PartDefinition cube_r161 = leftFace.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(85, 111).addBox(-0.5F, -0.9319F, -0.6647F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.2784F, 6.6303F, 40.4272F, 2.2416F, -0.1146F, -0.0524F));

		PartDefinition cube_r162 = leftFace.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(5, 113).addBox(-0.5F, -0.9219F, -0.3111F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.2784F, 6.6303F, 40.4272F, -0.1146F, -0.1146F, -0.0524F));

		PartDefinition cube_r163 = leftFace.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(0, 113).addBox(-0.5F, -0.4084F, -0.4829F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.2784F, 6.6303F, 40.4272F, 1.0199F, -0.1146F, -0.0524F));

		PartDefinition cube_r164 = leftFace.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(0, 105).addBox(-0.7951F, 4.3824F, 0.5395F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.157F, -0.1225F, 39.6408F, 0.3303F, -0.1169F, -0.0309F));

		PartDefinition cube_r165 = leftFace.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(108, 105).addBox(-0.7951F, 2.9454F, -0.2766F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.157F, -0.1225F, 39.6408F, 0.5049F, -0.1169F, -0.0309F));

		PartDefinition cube_r166 = leftFace.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(108, 97).addBox(-0.7951F, 1.3858F, -0.6638F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.157F, -0.1225F, 39.6408F, 0.627F, -0.1169F, -0.0309F));

		PartDefinition cube_r167 = leftFace.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(98, 107).addBox(-0.7951F, -0.2093F, -0.747F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.157F, -0.1225F, 39.6408F, 0.6794F, -0.1169F, -0.0309F));

		PartDefinition cube_r168 = leftFace.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(103, 107).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(-0.1552F, -1.1927F, 38.4515F, 0.8453F, -0.1146F, -0.1397F));

		PartDefinition cube_r169 = leftFace.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(74, 97).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(-0.104F, -3.9017F, 34.7342F, 0.9501F, -0.1146F, -0.1397F));

		PartDefinition cube_r170 = leftFace.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(105, 46).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(-0.0589F, -5.3597F, 32.5819F, 0.985F, -0.1146F, -0.1397F));

		PartDefinition cube_r171 = leftFace.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(33, 95).addBox(-0.6684F, 0.7642F, -0.1582F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.3759F, -8.3385F, 26.711F, 1.0199F, -0.1146F, -0.1397F));

		PartDefinition cube_r172 = leftFace.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(105, 41).addBox(-0.5F, -1.3F, -0.6F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.196F))
				.texOffs(43, 89).addBox(-0.5F, -2.3F, -0.2F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.0798F, -8.8359F, 27.184F, 0.8715F, -0.1146F, -0.1397F));

		PartDefinition cube_r173 = leftFace.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(5, 109).addBox(-0.6684F, -0.7473F, -0.3169F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.3759F, -8.3385F, 26.711F, 1.177F, -0.1146F, -0.1397F));

		PartDefinition cube_r174 = leftFace.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(67, 97).addBox(-0.5F, -1.0F, -1.075F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.1914F, -9.3237F, 25.8197F, 1.4511F, -0.201F, -0.1416F));

		PartDefinition cube_r175 = leftFace.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(60, 97).addBox(-0.8309F, -0.1671F, -2.0069F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.9089F, -9.5416F, 23.8397F, 2.0184F, -0.201F, -0.1416F));

		PartDefinition cube_r176 = leftFace.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(87, 92).addBox(-0.4455F, -0.103F, -16.4085F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.0671F, -21.3912F, 17.5891F, 2.0052F, -0.027F, -0.0527F));

		PartDefinition cube_r177 = leftFace.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(78, 106).addBox(-0.5F, 0.125F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(0.4784F, -8.1757F, 24.5338F, 0.4656F, -0.2027F, -0.1441F));

		PartDefinition cube_r178 = leftFace.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(106, 73).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.4784F, -8.1757F, 24.5338F, 0.2038F, -0.2027F, -0.1441F));

		PartDefinition cube_r179 = leftFace.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(106, 69).addBox(-0.5F, -0.4F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.6291F, -8.3381F, 24.4138F, 0.0185F, -0.204F, -0.0907F));

		PartDefinition cube_r180 = leftFace.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(88, 15).addBox(-0.5046F, -0.9068F, -1.4669F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.9553F, 0.6819F, 27.6733F, 1.9979F, -0.0481F, -0.0647F));

		PartDefinition cube_r181 = leftFace.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(86, 31).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.7122F, -4.01F, 26.3121F, 1.9935F, -0.0481F, -0.0647F));

		PartDefinition cube_r182 = leftFace.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(23, 86).addBox(-0.5F, -0.8F, -3.8F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.7122F, -4.01F, 26.3121F, 2.0459F, -0.0481F, -0.0647F));

		PartDefinition cube_r183 = leftFace.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(85, 53).addBox(-0.5046F, -0.3911F, 1.0743F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.203F))
				.texOffs(26, 80).addBox(-0.5046F, -0.9911F, 1.0743F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.9553F, 0.6819F, 27.6733F, 1.9368F, -0.0481F, -0.0647F));

		PartDefinition cube_r184 = leftFace.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(90, 72).addBox(-0.504F, -0.7153F, 0.1641F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.9553F, 0.6819F, 27.6733F, 1.9888F, -0.0446F, -0.0597F));

		PartDefinition cube_r185 = leftFace.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(17, 99).addBox(-0.4821F, -0.7553F, -1.7936F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.9553F, 0.4319F, 28.4733F, 2.3675F, -0.037F, -0.0396F));

		PartDefinition cube_r186 = leftFace.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(96, 89).addBox(-0.5F, -0.9F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.013F, 2.3343F, 29.4329F, -3.1315F, -0.0741F, -0.0165F));

		PartDefinition cube_r187 = leftFace.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(53, 96).addBox(-0.4944F, -0.8674F, -2.6444F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.9553F, 0.6819F, 27.6733F, 2.149F, -0.0224F, -0.0531F));

		PartDefinition cube_r188 = leftFace.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(104, 33).addBox(-1.8F, -0.7F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F))
				.texOffs(104, 62).addBox(-2.45F, -0.7F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.2098F, 10.0776F, 35.7541F, 2.1875F, 0.8832F, -0.7817F));

		PartDefinition cube_r189 = leftFace.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(97, 30).addBox(-0.25F, -0.7F, -0.2F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.2188F, 11.0613F, 37.4542F, 2.0299F, 0.955F, -0.9796F));

		PartDefinition cube_r190 = leftFace.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(90, 67).addBox(-0.4944F, -0.7566F, -2.7411F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.9553F, 0.6819F, 27.6733F, 1.8872F, -0.0224F, -0.0531F));

		PartDefinition rightFace = head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2979F, -10.615F, -34.5902F, 0.0F, -0.0175F, 0.0F));

		PartDefinition cube_r191 = rightFace.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(71, 33).mirror().addBox(0.0F, -1.0F, -2.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-1.1783F, 6.915F, 37.5588F, 1.0153F, -1.1656F, 0.5221F));

		PartDefinition cube_r192 = rightFace.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(93, 107).mirror().addBox(0.0F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-1.1704F, 2.959F, 38.0094F, 0.7112F, 0.3076F, -0.0549F));

		PartDefinition cube_r193 = rightFace.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(97, 17).mirror().addBox(0.0F, -1.0F, -1.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-1.171F, 4.9587F, 37.9745F, -0.5487F, -1.1374F, 0.5864F));

		PartDefinition cube_r194 = rightFace.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(51, 72).mirror().addBox(0.0F, -1.0F, -4.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.8854F, 5.0415F, 38.7172F, 1.1056F, -1.3059F, 0.4061F));

		PartDefinition cube_r195 = rightFace.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(97, 14).mirror().addBox(0.0F, -1.0F, -1.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.8854F, 5.0415F, 38.7172F, -0.3867F, -1.3059F, 0.4061F));

		PartDefinition cube_r196 = rightFace.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(111, 72).mirror().addBox(0.0F, -0.5F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-1.1709F, 4.4588F, 37.9832F, -0.0487F, -1.2039F, 0.0457F));

		PartDefinition cube_r197 = rightFace.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(95, 27).mirror().addBox(0.0F, -0.5F, -1.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.1858F, 8.9764F, 37.1293F, -0.1452F, -1.2007F, 0.1364F));

		PartDefinition cube_r198 = rightFace.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(10, 107).mirror().addBox(0.0F, -2.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.1861F, 7.4878F, 37.1065F, -1.7786F, 0.4886F, -0.0954F));

		PartDefinition cube_r199 = rightFace.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(109, 20).mirror().addBox(-0.5683F, 0.0773F, -0.5194F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false)
				.texOffs(106, 30).mirror().addBox(-0.5683F, 0.0773F, -0.0194F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.8031F, 7.1968F, 34.9675F, 2.8012F, 0.0261F, -0.0023F));

		PartDefinition cube_r200 = rightFace.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(60, 106).mirror().addBox(-0.5683F, -2.5371F, 0.1148F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.8031F, 7.1968F, 34.9675F, 1.2741F, 0.0261F, -0.0023F));

		PartDefinition cube_r201 = rightFace.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(55, 106).mirror().addBox(-0.5683F, -0.9281F, -0.2535F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.093F)).mirror(false)
				.texOffs(5, 98).mirror().addBox(-0.5683F, -2.9281F, -0.8535F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.8031F, 7.1968F, 34.9675F, 0.8377F, 0.0261F, -0.0023F));

		PartDefinition cube_r202 = rightFace.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(109, 86).mirror().addBox(-0.5683F, 0.0108F, 0.7263F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)).mirror(false), PartPose.offsetAndRotation(-0.8031F, 7.1968F, 34.9675F, -0.5585F, 0.0261F, -0.0023F));

		PartDefinition cube_r203 = rightFace.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(109, 80).mirror().addBox(-0.5683F, -0.7619F, 0.9589F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.8031F, 7.1968F, 34.9675F, -0.9949F, 0.0261F, -0.0023F));

		PartDefinition cube_r204 = rightFace.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(109, 83).mirror().addBox(-0.5683F, -1.8438F, 0.0234F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.8031F, 7.1968F, 34.9675F, -1.7366F, 0.0261F, -0.0023F));

		PartDefinition cube_r205 = rightFace.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(109, 77).mirror().addBox(-0.5683F, -1.2364F, -1.4284F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.8031F, 7.1968F, 34.9675F, -2.6704F, 0.0261F, -0.0023F));

		PartDefinition cube_r206 = rightFace.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(109, 57).mirror().addBox(-0.6183F, -0.4934F, -1.2481F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false)
				.texOffs(109, 23).mirror().addBox(-0.3933F, -0.4934F, -1.2481F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)).mirror(false), PartPose.offsetAndRotation(-0.8031F, 7.1968F, 34.9675F, 2.5569F, 0.0261F, -0.0023F));

		PartDefinition cube_r207 = rightFace.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(85, 59).mirror().addBox(-0.5683F, 0.1985F, -0.9192F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.8031F, 7.1968F, 34.9675F, 2.4347F, 0.0261F, -0.0023F));

		PartDefinition cube_r208 = rightFace.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(87, 37).mirror().addBox(-0.5F, -0.6149F, -2.5228F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-1.075F, 9.0508F, 33.2592F, -0.4669F, 0.0171F, -0.0036F));

		PartDefinition cube_r209 = rightFace.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(110, 112).mirror().addBox(-0.5F, 0.3417F, 0.3359F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-1.075F, 9.0508F, 33.2592F, 0.349F, 0.0171F, -0.0036F));

		PartDefinition cube_r210 = rightFace.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(105, 112).mirror().addBox(-0.5F, 0.75F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false)
				.texOffs(40, 112).mirror().addBox(-0.5F, 0.45F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false)
				.texOffs(109, 5).mirror().addBox(-0.5F, -1.35F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false)
				.texOffs(100, 111).mirror().addBox(-0.5F, 0.05F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-1.075F, 9.0508F, 33.2592F, 1.0035F, 0.0171F, -0.0036F));

		PartDefinition cube_r211 = rightFace.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(60, 92).mirror().addBox(-0.5056F, -0.6146F, -1.2564F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.9553F, 0.4319F, 28.4733F, 2.1535F, 0.0292F, 0.0497F));

		PartDefinition cube_r212 = rightFace.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(98, 41).mirror().addBox(-0.5545F, -0.2745F, -0.1668F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.109F, -19.1404F, 18.0961F, 2.075F, 0.027F, 0.0527F));

		PartDefinition cube_r213 = rightFace.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(103, 93).mirror().addBox(-0.5545F, -0.3418F, -2.7592F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.0671F, -20.0912F, 17.7891F, 1.9528F, 0.027F, 0.0527F));

		PartDefinition cube_r214 = rightFace.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(10, 103).mirror().addBox(-0.5545F, -0.431F, -4.3527F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.0671F, -20.0912F, 17.7891F, 1.9877F, 0.027F, 0.0527F));

		PartDefinition cube_r215 = rightFace.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(0, 48).mirror().addBox(-0.5545F, -0.6481F, -11.935F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.0671F, -20.0912F, 17.7891F, 2.0401F, 0.027F, 0.0527F));

		PartDefinition cube_r216 = rightFace.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(66, 65).mirror().addBox(-0.5F, -1.0F, -2.5F, 1.0F, 2.0F, 5.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.0486F, -11.2336F, 24.4901F, 2.3064F, 0.201F, 0.1416F));

		PartDefinition cube_r217 = rightFace.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(21, 46).mirror().addBox(-0.1691F, -0.7647F, -8.8074F, 1.0F, 1.0F, 9.0F, new CubeDeformation(-0.205F)).mirror(false), PartPose.offsetAndRotation(-0.43F, -20.0515F, 18.1855F, 2.2755F, 0.2046F, 0.1367F));

		PartDefinition cube_r218 = rightFace.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(71, 86).mirror().addBox(-0.1691F, -0.4147F, -0.2073F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.19F)).mirror(false)
				.texOffs(59, 56).mirror().addBox(-0.1691F, -0.8147F, -0.2073F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.4833F, -12.8926F, 22.886F, 2.158F, 0.201F, 0.1416F));

		PartDefinition cube_r219 = rightFace.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(19, 57).mirror().addBox(-0.1691F, -0.2147F, -0.1073F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.775F, -12.3003F, 21.879F, 2.0358F, 0.201F, 0.1416F));

		PartDefinition cube_r220 = rightFace.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(17, 66).mirror().addBox(-0.1691F, -0.2147F, -0.1073F, 1.0F, 2.0F, 5.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.9089F, -8.2416F, 24.0397F, 2.0707F, 0.201F, 0.1416F));

		PartDefinition cube_r221 = rightFace.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(42, 46).mirror().addBox(-0.5F, -0.9F, -7.9F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.5137F, -9.8474F, 23.268F, 1.9703F, 0.027F, 0.0527F));

		PartDefinition cube_r222 = rightFace.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(85, 111).mirror().addBox(-0.5F, -0.9319F, -0.6647F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(0.2784F, 6.6303F, 40.4272F, 2.2416F, 0.1146F, 0.0524F));

		PartDefinition cube_r223 = rightFace.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(5, 113).mirror().addBox(-0.5F, -0.9219F, -0.3111F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(0.2784F, 6.6303F, 40.4272F, -0.1146F, 0.1146F, 0.0524F));

		PartDefinition cube_r224 = rightFace.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(0, 113).mirror().addBox(-0.5F, -0.4084F, -0.4829F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(0.2784F, 6.6303F, 40.4272F, 1.0199F, 0.1146F, 0.0524F));

		PartDefinition cube_r225 = rightFace.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(0, 105).mirror().addBox(-0.2049F, 4.3824F, 0.5395F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.157F, -0.1225F, 39.6408F, 0.3303F, 0.1169F, 0.0309F));

		PartDefinition cube_r226 = rightFace.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(108, 105).mirror().addBox(-0.2049F, 2.9454F, -0.2766F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.157F, -0.1225F, 39.6408F, 0.5049F, 0.1169F, 0.0309F));

		PartDefinition cube_r227 = rightFace.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(108, 97).mirror().addBox(-0.2049F, 1.3858F, -0.6638F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.157F, -0.1225F, 39.6408F, 0.627F, 0.1169F, 0.0309F));

		PartDefinition cube_r228 = rightFace.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(98, 107).mirror().addBox(-0.2049F, -0.2093F, -0.747F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.157F, -0.1225F, 39.6408F, 0.6794F, 0.1169F, 0.0309F));

		PartDefinition cube_r229 = rightFace.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(103, 107).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(0.1552F, -1.1927F, 38.4515F, 0.8453F, 0.1146F, 0.1397F));

		PartDefinition cube_r230 = rightFace.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(74, 97).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(0.104F, -3.9017F, 34.7342F, 0.9501F, 0.1146F, 0.1397F));

		PartDefinition cube_r231 = rightFace.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(105, 46).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(0.0589F, -5.3597F, 32.5819F, 0.985F, 0.1146F, 0.1397F));

		PartDefinition cube_r232 = rightFace.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(33, 95).mirror().addBox(-0.3316F, 0.7642F, -0.1582F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.3759F, -8.3385F, 26.711F, 1.0199F, 0.1146F, 0.1397F));

		PartDefinition cube_r233 = rightFace.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(105, 41).mirror().addBox(-0.5F, -1.3F, -0.6F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false)
				.texOffs(43, 89).mirror().addBox(-0.5F, -2.3F, -0.2F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.0798F, -8.8359F, 27.184F, 0.8715F, 0.1146F, 0.1397F));

		PartDefinition cube_r234 = rightFace.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(5, 109).mirror().addBox(-0.3316F, -0.7473F, -0.3169F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.3759F, -8.3385F, 26.711F, 1.177F, 0.1146F, 0.1397F));

		PartDefinition cube_r235 = rightFace.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(67, 97).mirror().addBox(-0.5F, -1.0F, -1.075F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.1914F, -9.3237F, 25.8197F, 1.4511F, 0.201F, 0.1416F));

		PartDefinition cube_r236 = rightFace.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(60, 97).mirror().addBox(-0.1691F, -0.1671F, -2.0069F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.9089F, -9.5416F, 23.8397F, 2.0184F, 0.201F, 0.1416F));

		PartDefinition cube_r237 = rightFace.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(87, 92).mirror().addBox(-0.5545F, -0.103F, -16.4085F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.0671F, -21.3912F, 17.5891F, 2.0052F, 0.027F, 0.0527F));

		PartDefinition cube_r238 = rightFace.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(78, 106).mirror().addBox(-0.5F, 0.125F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-0.4784F, -8.1757F, 24.5338F, 0.4656F, 0.2027F, 0.1441F));

		PartDefinition cube_r239 = rightFace.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(106, 73).mirror().addBox(-0.5F, 0.2F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.4784F, -8.1757F, 24.5338F, 0.2038F, 0.2027F, 0.1441F));

		PartDefinition cube_r240 = rightFace.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(106, 69).mirror().addBox(-0.5F, -0.4F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.6291F, -8.3381F, 24.4138F, 0.0185F, 0.204F, 0.0907F));

		PartDefinition cube_r241 = rightFace.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(88, 15).mirror().addBox(-0.4954F, -0.9068F, -1.4669F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.9553F, 0.6819F, 27.6733F, 1.9979F, 0.0481F, 0.0647F));

		PartDefinition cube_r242 = rightFace.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(86, 31).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.7122F, -4.01F, 26.3121F, 1.9935F, 0.0481F, 0.0647F));

		PartDefinition cube_r243 = rightFace.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(23, 86).mirror().addBox(-0.5F, -0.8F, -3.8F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.7122F, -4.01F, 26.3121F, 2.0459F, 0.0481F, 0.0647F));

		PartDefinition cube_r244 = rightFace.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(85, 53).mirror().addBox(-0.4954F, -0.3911F, 1.0743F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(26, 80).mirror().addBox(-0.4954F, -0.9911F, 1.0743F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.9553F, 0.6819F, 27.6733F, 1.9368F, 0.0481F, 0.0647F));

		PartDefinition cube_r245 = rightFace.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(90, 72).mirror().addBox(-0.496F, -0.7153F, 0.1641F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.9553F, 0.6819F, 27.6733F, 1.9888F, 0.0446F, 0.0597F));

		PartDefinition cube_r246 = rightFace.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(17, 99).mirror().addBox(-0.5179F, -0.7553F, -1.7936F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.9553F, 0.4319F, 28.4733F, 2.3675F, 0.037F, 0.0396F));

		PartDefinition cube_r247 = rightFace.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(96, 89).mirror().addBox(-0.5F, -0.9F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.013F, 2.3343F, 29.4329F, -3.1315F, 0.0741F, 0.0165F));

		PartDefinition cube_r248 = rightFace.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(53, 96).mirror().addBox(-0.5056F, -0.8674F, -2.6444F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.9553F, 0.6819F, 27.6733F, 2.149F, 0.0224F, 0.0531F));

		PartDefinition cube_r249 = rightFace.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(104, 33).mirror().addBox(-0.2F, -0.7F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)).mirror(false)
				.texOffs(104, 62).mirror().addBox(0.45F, -0.7F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.2098F, 10.0776F, 35.7541F, 2.1875F, -0.8832F, 0.7817F));

		PartDefinition cube_r250 = rightFace.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(97, 30).mirror().addBox(-2.75F, -0.7F, -0.2F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.2188F, 11.0613F, 37.4542F, 2.0299F, -0.955F, 0.9796F));

		PartDefinition cube_r251 = rightFace.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(90, 67).mirror().addBox(-0.5056F, -0.7566F, -2.7411F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.9553F, 0.6819F, 27.6733F, 1.8872F, 0.0224F, 0.0531F));

		PartDefinition leftwing1 = chest1.addOrReplaceChild("leftwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(3.0888F, 2.7315F, 0.6375F, -0.486F, -0.4597F, -0.3009F));

		PartDefinition cube_r252 = leftwing1.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(0, 110).addBox(-0.2F, -0.55F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(8.3285F, -0.0438F, -1.4292F, -1.0688F, 0.6512F, 0.3211F));

		PartDefinition cube_r253 = leftwing1.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(86, 104).addBox(0.0F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0072F, -0.5578F, -0.1883F, -1.1285F, 0.4644F, 0.209F));

		PartDefinition cube_r254 = leftwing1.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(71, 104).addBox(0.0F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(5.1463F, -0.8383F, 0.4889F, -1.1519F, 0.3454F, 0.1496F));

		PartDefinition cube_r255 = leftwing1.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(61, 53).addBox(-2.5F, -1.5F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(2.3435F, -0.5682F, -0.163F, -1.1611F, 0.2815F, 0.1201F));

		PartDefinition cube_r256 = leftwing1.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(49, 110).addBox(-0.375F, -0.375F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.3902F, -0.6549F, 0.0463F, -1.0409F, 0.7119F, 0.3655F));

		PartDefinition cube_r257 = leftwing1.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(110, 36).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7894F, -0.8445F, 0.5039F, -0.4815F, -1.1243F, -1.0457F));

		PartDefinition cube_r258 = leftwing1.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(104, 27).addBox(-1.0F, -1.1F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(2.1078F, -1.0862F, 1.0874F, 1.1772F, 0.0645F, 3.1148F));

		PartDefinition cube_r259 = leftwing1.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(102, 24).addBox(-0.7F, -0.7F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.746F, -0.6893F, 0.1293F, 1.0483F, 0.6968F, 2.7876F));

		PartDefinition cube_r260 = leftwing1.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(110, 48).addBox(0.0F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6412F, -0.2493F, -0.933F, -0.9005F, 0.9071F, 0.5582F));

		PartDefinition cube_r261 = leftwing1.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(110, 89).addBox(-1.1F, -2.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.1518F, 0.4374F, -2.5909F, -1.1532F, 0.3375F, 0.1459F));

		PartDefinition leftwing2 = leftwing1.addOrReplaceChild("leftwing2", CubeListBuilder.create().texOffs(0, 75).addBox(-1.3789F, -0.0386F, -0.1429F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.0488F, 0.1895F, -1.5865F, -2.0019F, 0.6956F, 2.9612F));

		PartDefinition cube_r262 = leftwing2.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(30, 66).addBox(-0.5F, -7.5F, -0.5F, 1.0F, 12.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.1789F, 7.4614F, -0.4429F, 0.0F, 0.0F, 0.0175F));

		PartDefinition cube_r263 = leftwing2.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(108, 109).addBox(-0.5F, -1.4F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F))
				.texOffs(65, 106).addBox(-0.5F, -1.0F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.6153F, 9.9884F, -0.6215F, 0.0F, -1.5708F, 0.384F));

		PartDefinition cube_r264 = leftwing2.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(104, 57).addBox(-1.5824F, -3.2336F, -0.5694F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.4364F, 13.5119F, 0.461F, 0.0F, -1.5708F, 0.2531F));

		PartDefinition cube_r265 = leftwing2.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(75, 110).addBox(-1.5824F, -0.7179F, -0.5068F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.4364F, 13.5119F, 0.461F, 0.0F, -1.5708F, 0.3927F));

		PartDefinition leftwing3 = leftwing2.addOrReplaceChild("leftwing3", CubeListBuilder.create().texOffs(41, 65).addBox(-1.1096F, 0.6238F, 0.049F, 1.0F, 16.0F, 1.0F, new CubeDeformation(-0.11F))
				.texOffs(46, 65).addBox(-0.6096F, 0.6238F, 0.049F, 1.0F, 16.0F, 1.0F, new CubeDeformation(-0.115F)), PartPose.offsetAndRotation(-0.7749F, 12.8099F, -0.3463F, -0.0194F, 0.0911F, 0.494F));

		PartDefinition cube_r266 = leftwing3.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(99, 4).addBox(-0.2F, -0.8F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(-0.6096F, 0.9238F, 0.549F, 0.0F, 0.0F, -0.48F));

		PartDefinition lefthand2 = leftwing3.addOrReplaceChild("lefthand2", CubeListBuilder.create().texOffs(75, 8).addBox(-1.0495F, -0.3636F, -0.0678F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3595F, 16.2568F, 0.2265F, -1.6643F, -0.3654F, 0.0841F));

		PartDefinition leftwing4 = leftwing3.addOrReplaceChild("leftwing4", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.104F, 15.4227F, 0.6835F, 1.6316F, -0.5107F, -2.9701F));

		PartDefinition cube_r267 = leftwing4.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(0, 0).addBox(-0.425F, -0.55F, -9.5F, 1.0F, 1.0F, 18.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.3799F, -0.0164F, 8.846F, 0.0F, 0.0F, 0.6981F));

		PartDefinition leftwing5 = leftwing4.addOrReplaceChild("leftwing5", CubeListBuilder.create().texOffs(0, 37).addBox(-0.3057F, -0.7945F, -0.1036F, 1.0F, 1.0F, 9.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.6304F, 0.1112F, 17.265F, 0.2195F, -0.0369F, 0.6904F));

		PartDefinition leftwing6 = leftwing5.addOrReplaceChild("leftwing6", CubeListBuilder.create().texOffs(39, 0).addBox(-0.1991F, -0.8283F, -0.087F, 1.0F, 1.0F, 9.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.087F, 0.0615F, 8.7754F, 0.1932F, -0.0883F, -0.0727F));

		PartDefinition leftwing7 = leftwing6.addOrReplaceChild("leftwing7", CubeListBuilder.create().texOffs(66, 73).addBox(-0.4028F, -0.8773F, -0.0998F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.1936F, 0.0491F, 8.746F, 0.0878F, -0.1734F, -0.0266F));

		PartDefinition rightwing1 = chest1.addOrReplaceChild("rightwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.1603F, 2.7315F, 0.6375F, -0.1585F, 0.4739F, 0.4489F));

		PartDefinition cube_r268 = rightwing1.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(0, 110).mirror().addBox(-0.8F, -0.55F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-8.3285F, -0.0438F, -1.4292F, -1.0688F, -0.6512F, -0.3211F));

		PartDefinition cube_r269 = rightwing1.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(86, 104).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-7.0072F, -0.5578F, -0.1883F, -1.1285F, -0.4644F, -0.209F));

		PartDefinition cube_r270 = rightwing1.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(71, 104).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(-5.1463F, -0.8383F, 0.4889F, -1.1519F, -0.3454F, -0.1496F));

		PartDefinition cube_r271 = rightwing1.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(61, 53).mirror().addBox(-2.5F, -1.5F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)).mirror(false), PartPose.offsetAndRotation(-2.3435F, -0.5682F, -0.163F, -1.1611F, -0.2815F, -0.1201F));

		PartDefinition cube_r272 = rightwing1.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(49, 110).mirror().addBox(-0.625F, -0.375F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)).mirror(false), PartPose.offsetAndRotation(-0.3902F, -0.6549F, 0.0463F, -1.0409F, -0.7119F, -0.3655F));

		PartDefinition cube_r273 = rightwing1.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(110, 36).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.7894F, -0.8445F, 0.5039F, -0.4815F, 1.1243F, 1.0457F));

		PartDefinition cube_r274 = rightwing1.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(104, 27).mirror().addBox(-1.0F, -1.1F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-2.1078F, -1.0862F, 1.0874F, 1.1772F, -0.0645F, -3.1148F));

		PartDefinition cube_r275 = rightwing1.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(102, 24).mirror().addBox(-1.3F, -0.7F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.746F, -0.6893F, 0.1293F, 1.0483F, -0.6968F, -2.7876F));

		PartDefinition cube_r276 = rightwing1.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(110, 48).mirror().addBox(-1.0F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.6412F, -0.2493F, -0.933F, -0.9005F, -0.9071F, -0.5582F));

		PartDefinition cube_r277 = rightwing1.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(110, 89).mirror().addBox(0.1F, -2.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.008F)).mirror(false), PartPose.offsetAndRotation(0.1518F, 0.4374F, -2.5909F, -1.1532F, -0.3375F, -0.1459F));

		PartDefinition rightwing2 = rightwing1.addOrReplaceChild("rightwing2", CubeListBuilder.create().texOffs(0, 75).mirror().addBox(0.3789F, -0.0386F, -0.1429F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-7.5762F, 0.1711F, -1.99F, -1.8989F, -0.7248F, -2.9184F));

		PartDefinition cube_r278 = rightwing2.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(30, 66).mirror().addBox(-0.5F, -7.5F, -0.5F, 1.0F, 12.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.1789F, 7.4614F, -0.4429F, 0.0F, 0.0F, -0.0175F));

		PartDefinition cube_r279 = rightwing2.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(108, 109).mirror().addBox(-0.5F, -1.4F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)).mirror(false)
				.texOffs(65, 106).mirror().addBox(-0.5F, -1.0F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.6153F, 9.9884F, -0.6215F, 0.0F, 1.5708F, -0.384F));

		PartDefinition cube_r280 = rightwing2.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(104, 57).mirror().addBox(0.5825F, -3.2336F, -0.5694F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.21F)).mirror(false), PartPose.offsetAndRotation(-0.4364F, 13.5119F, 0.461F, 0.0F, 1.5708F, -0.2531F));

		PartDefinition cube_r281 = rightwing2.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(75, 110).mirror().addBox(0.5825F, -0.7179F, -0.5068F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)).mirror(false), PartPose.offsetAndRotation(-0.4364F, 13.5119F, 0.461F, 0.0F, 1.5708F, -0.3927F));

		PartDefinition rightwing3 = rightwing2.addOrReplaceChild("rightwing3", CubeListBuilder.create().texOffs(41, 65).mirror().addBox(0.1096F, 0.6238F, 0.049F, 1.0F, 16.0F, 1.0F, new CubeDeformation(-0.11F)).mirror(false)
				.texOffs(46, 65).mirror().addBox(-0.3904F, 0.6238F, 0.049F, 1.0F, 16.0F, 1.0F, new CubeDeformation(-0.115F)).mirror(false), PartPose.offsetAndRotation(0.7749F, 12.8099F, -0.3463F, -0.1067F, -0.0911F, -0.494F));

		PartDefinition cube_r282 = rightwing3.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(99, 4).mirror().addBox(-1.8F, -0.8F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.095F)).mirror(false), PartPose.offsetAndRotation(0.6096F, 0.9238F, 0.549F, 0.0F, 0.0F, 0.48F));

		PartDefinition righthand2 = rightwing3.addOrReplaceChild("righthand2", CubeListBuilder.create().texOffs(75, 8).mirror().addBox(-0.9505F, -0.3636F, -0.0678F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.3595F, 16.2568F, 0.2265F, -1.3661F, 0.3151F, 0.2827F));

		PartDefinition rightwing4 = rightwing3.addOrReplaceChild("rightwing4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.9311F, 15.3988F, 0.509F, 1.6777F, 0.7311F, -3.053F));

		PartDefinition cube_r283 = rightwing4.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-0.575F, -0.55F, -9.5F, 1.0F, 1.0F, 18.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.3799F, -0.0164F, 8.846F, 0.0F, 0.0F, -0.6981F));

		PartDefinition rightwing5 = rightwing4.addOrReplaceChild("rightwing5", CubeListBuilder.create().texOffs(0, 37).mirror().addBox(-0.6943F, -0.7945F, -0.1036F, 1.0F, 1.0F, 9.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.6304F, 0.1112F, 17.265F, 0.2195F, 0.0369F, -0.6904F));

		PartDefinition rightwing6 = rightwing5.addOrReplaceChild("rightwing6", CubeListBuilder.create().texOffs(39, 0).mirror().addBox(-0.8009F, -0.8283F, -0.087F, 1.0F, 1.0F, 9.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.087F, 0.0615F, 8.7754F, 0.1926F, 0.0454F, 0.0644F));

		PartDefinition rightwing7 = rightwing6.addOrReplaceChild("rightwing7", CubeListBuilder.create().texOffs(66, 73).mirror().addBox(-0.5972F, -0.8773F, -0.0998F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.1936F, 0.0491F, 8.7461F, 0.0878F, 0.1734F, 0.0266F));

		PartDefinition body = chest1.addOrReplaceChild("body", CubeListBuilder.create().texOffs(82, 86).addBox(-0.5357F, -0.5081F, -0.0684F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3212F, 1.9887F, -0.1484F, 0.0F, 0.0F));

		PartDefinition cube_r284 = body.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(48, 83).addBox(-0.0357F, -0.5778F, 0.0256F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4157F, 2.8999F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r285 = body.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(26, 77).addBox(-0.0357F, -0.6656F, -0.5744F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4157F, 1.4999F, 0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r286 = body.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(114, 9).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.182F, -0.0091F, -0.2801F));

		PartDefinition cube_r287 = body.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(5, 85).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.1195F, 0.083F, -0.8173F));

		PartDefinition cube_r288 = body.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(75, 31).mirror().addBox(-5.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.062F, 0.1316F, -1.3418F));

		PartDefinition cube_r289 = body.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(99, 67).mirror().addBox(-5.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.089F, 0.1971F, -1.3885F));

		PartDefinition cube_r290 = body.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(88, 29).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.1757F, 0.1264F, -0.8625F));

		PartDefinition cube_r291 = body.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(111, 3).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.2522F, -0.0003F, -0.3315F));

		PartDefinition cube_r292 = body.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(111, 3).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.2522F, 0.0003F, 0.3315F));

		PartDefinition cube_r293 = body.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(88, 29).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.1757F, -0.1264F, 0.8625F));

		PartDefinition cube_r294 = body.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(99, 67).addBox(2.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.089F, -0.1971F, 1.3885F));

		PartDefinition cube_r295 = body.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(75, 31).addBox(2.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.062F, -0.1316F, 1.3418F));

		PartDefinition cube_r296 = body.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(5, 85).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.1195F, -0.083F, 0.8173F));

		PartDefinition cube_r297 = body.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(114, 9).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.182F, 0.0091F, 0.2801F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.1157F, 3.8999F, -0.1484F, 0.0F, 0.0F));

		PartDefinition cube_r298 = body2.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(114, 7).mirror().addBox(-3.2026F, -1.8494F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.1009F, 0.2661F, -1.4033F));

		PartDefinition cube_r299 = body2.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(114, 11).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.3179F, 0.0236F, -0.3483F));

		PartDefinition cube_r300 = body2.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(104, 65).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.221F, 0.1801F, -0.8732F));

		PartDefinition cube_r301 = body2.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(104, 65).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.221F, -0.1801F, 0.8732F));

		PartDefinition cube_r302 = body2.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(114, 11).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.3179F, -0.0236F, 0.3483F));

		PartDefinition cube_r303 = body2.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(114, 7).addBox(2.2026F, -1.8494F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.1009F, -0.2661F, 1.4033F));

		PartDefinition cube_r304 = body2.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(34, 86).addBox(-0.0357F, -0.3924F, -0.7182F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0024F, -0.2539F, 1.7496F, -0.0523F, 0.0012F, -0.0018F));

		PartDefinition cube_r305 = body2.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(78, 92).addBox(-0.5357F, 0.0076F, 0.0318F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.0872F, 0.0012F, -0.0018F));

		PartDefinition body3 = body2.addOrReplaceChild("body3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.2457F, 2.9524F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r306 = body3.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(23, 81).addBox(-0.0357F, -0.2924F, 0.0318F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(99, 69).addBox(-0.5357F, 0.0076F, 0.0318F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.0872F, 0.0012F, -0.0018F));

		PartDefinition cube_r307 = body3.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(75, 14).addBox(-1.5F, -1.8F, 0.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.0352F, 5.3677F, -0.1205F, 0.2618F, 0.0014F, -0.0017F));

		PartDefinition cube_r308 = body3.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(10, 114).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.1076F, 0.4127F, 0.4595F, 0.0666F, -0.4292F));

		PartDefinition cube_r309 = body3.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(106, 18).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.1076F, 0.4127F, 0.3256F, 0.2873F, -0.9362F));

		PartDefinition cube_r310 = body3.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(111, 75).mirror().addBox(-1.8322F, -0.5004F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0326F, 2.4127F, 0.2611F, 0.1727F, -1.1082F));

		PartDefinition cube_r311 = body3.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(112, 51).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0326F, 2.4127F, 0.3485F, -0.0025F, -0.59F));

		PartDefinition cube_r312 = body3.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(112, 51).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0326F, 2.4127F, 0.3485F, 0.0025F, 0.59F));

		PartDefinition cube_r313 = body3.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(111, 75).addBox(0.8322F, -0.5004F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0326F, 2.4127F, 0.2611F, -0.1727F, 1.1082F));

		PartDefinition cube_r314 = body3.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(106, 18).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.1076F, 0.4127F, 0.3256F, -0.2873F, 0.9362F));

		PartDefinition cube_r315 = body3.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(10, 114).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.1076F, 0.4127F, 0.4595F, -0.0666F, 0.4292F));

		PartDefinition body1 = body3.addOrReplaceChild("body1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.0819F, 2.0442F, -0.0407F, 0.0F, 0.0F));

		PartDefinition cube_r316 = body1.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(97, 9).addBox(0.0009F, -0.224F, -1.5734F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
				.texOffs(37, 80).addBox(0.0009F, -0.224F, -3.5734F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0366F, 0.0548F, 3.5255F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r317 = body1.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(113, 110).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2996F, 2.3858F, 0.2508F, 0.1423F, -0.5969F));

		PartDefinition cube_r318 = body1.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(114, 5).mirror().addBox(-0.9711F, 0.103F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.3996F, 4.3858F, 0.1885F, 0.0943F, -0.5834F));

		PartDefinition cube_r319 = body1.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(114, 5).addBox(-0.0289F, 0.103F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.3996F, 4.3858F, 0.1885F, -0.0943F, 0.5834F));

		PartDefinition cube_r320 = body1.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(113, 110).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2996F, 2.3858F, 0.2508F, -0.1423F, 0.5969F));

		PartDefinition cube_r321 = body1.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(60, 25).addBox(-0.5357F, -0.1F, -3.4F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0723F, 3.3588F, -0.0349F, 0.0F, 0.0F));

		PartDefinition tail1 = body1.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(79, 68).addBox(-0.5357F, -0.5778F, -0.0329F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.6441F, 5.9475F, -0.1859F, 0.0F, 0.0F));

		PartDefinition leftleg1 = body1.addOrReplaceChild("leftleg1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3615F, 2.0163F, 3.8243F, 1.2085F, 0.4806F, -0.4914F));

		PartDefinition cube_r322 = leftleg1.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(113, 98).addBox(-0.5092F, -0.4225F, -0.002F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.2813F, 12.2315F, 3.0278F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r323 = leftleg1.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(110, 42).addBox(-0.4943F, 0.0473F, -0.5222F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F))
				.texOffs(110, 39).addBox(-0.4943F, -0.5527F, -0.5222F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2813F, 12.2315F, 3.0278F, 0.5382F, 0.0221F, 0.0015F));

		PartDefinition cube_r324 = leftleg1.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(110, 92).addBox(-0.5092F, -1.0576F, -0.5295F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.2813F, 12.2315F, 3.0278F, 0.4538F, 0.0F, 0.0F));

		PartDefinition cube_r325 = leftleg1.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(29, 107).addBox(-0.5F, -0.5F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2721F, -0.5497F, -0.1292F, 0.8901F, 0.0F, 0.0F));

		PartDefinition cube_r326 = leftleg1.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(0, 99).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.2721F, 8.1982F, 0.8134F, 0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r327 = leftleg1.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(15, 107).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.2721F, 6.2286F, 0.4661F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r328 = leftleg1.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(28, 92).addBox(-0.5F, -2.0F, -0.3F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.2721F, 2.2193F, 0.5914F, 0.0436F, 0.0F, 0.0F));

		PartDefinition leftleg2 = leftleg1.addOrReplaceChild("leftleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0509F, 12.9566F, 4.0471F, 0.656F, 0.0609F, 0.2316F));

		PartDefinition cube_r329 = leftleg2.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(0, 89).addBox(-1.15F, -2.0F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(36, 57).addBox(-0.05F, -2.0F, -0.5F, 1.0F, 17.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0191F, 1.5921F, -0.1464F, 3.0543F, 0.0F, 3.1416F));

		PartDefinition leftfoot = leftleg2.addOrReplaceChild("leftfoot", CubeListBuilder.create().texOffs(39, 11).addBox(-1.0F, -0.5F, -7.0F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5682F, 16.1223F, 1.1686F, 1.2309F, -0.1307F, 0.0455F));

		PartDefinition leftlegwing2 = leftleg2.addOrReplaceChild("leftlegwing2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4691F, 0.0921F, 0.4536F, -0.0141F, 0.0F, 0.0F));

		PartDefinition leftlegwing1 = leftleg1.addOrReplaceChild("leftlegwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5279F, -0.2807F, 1.0914F, 0.1367F, 0.0F, 0.0F));

		PartDefinition rightleg1 = body1.addOrReplaceChild("rightleg1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.433F, 2.0163F, 3.8243F, 1.2973F, -0.5167F, 0.2711F));

		PartDefinition cube_r330 = rightleg1.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(113, 98).mirror().addBox(-0.4908F, -0.4225F, -0.002F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.2813F, 12.2315F, 3.0278F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r331 = rightleg1.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(110, 42).mirror().addBox(-0.5057F, 0.0473F, -0.5222F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false)
				.texOffs(110, 39).mirror().addBox(-0.5057F, -0.5527F, -0.5222F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2813F, 12.2315F, 3.0278F, 0.5382F, -0.0221F, -0.0015F));

		PartDefinition cube_r332 = rightleg1.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(110, 92).mirror().addBox(-0.4908F, -1.0576F, -0.5295F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.2813F, 12.2315F, 3.0278F, 0.4538F, 0.0F, 0.0F));

		PartDefinition cube_r333 = rightleg1.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(29, 107).mirror().addBox(-0.5F, -0.5F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2721F, -0.5497F, -0.1292F, 0.8901F, 0.0F, 0.0F));

		PartDefinition cube_r334 = rightleg1.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(0, 99).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-0.2721F, 8.1982F, 0.8134F, 0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r335 = rightleg1.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(15, 107).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-0.2721F, 6.2286F, 0.4661F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r336 = rightleg1.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(28, 92).mirror().addBox(-0.5F, -2.0F, -0.3F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-0.2721F, 2.2193F, 0.5914F, 0.0436F, 0.0F, 0.0F));

		PartDefinition rightleg2 = rightleg1.addOrReplaceChild("rightleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0509F, 12.9566F, 4.0471F, 0.6124F, -0.0609F, -0.2316F));

		PartDefinition cube_r337 = rightleg2.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(0, 89).mirror().addBox(0.15F, -2.0F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(36, 57).mirror().addBox(-0.95F, -2.0F, -0.5F, 1.0F, 17.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0191F, 1.5921F, -0.1464F, 3.0543F, 0.0F, -3.1416F));

		PartDefinition rightfoot = rightleg2.addOrReplaceChild("rightfoot", CubeListBuilder.create().texOffs(39, 11).mirror().addBox(-2.0F, -0.5F, -7.0F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5483F, 16.5238F, 0.8785F, 1.0127F, 0.1307F, -0.0455F));

		PartDefinition rightlegwing2 = rightleg2.addOrReplaceChild("rightlegwing2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4691F, 0.0921F, 0.4536F, -0.0141F, 0.0F, 0.0F));

		PartDefinition rightlegwing1 = rightleg1.addOrReplaceChild("rightlegwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5279F, -0.2807F, 1.0914F, 0.1367F, 0.0F, 0.0F));

		PartDefinition bone2 = body1.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.4F, 0.8137F, 3.5157F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r338 = bone2.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(110, 45).addBox(-0.5F, -0.575F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, -1.1809F, 1.9928F, 2.7925F, 0.0F, 0.0F));

		PartDefinition cube_r339 = bone2.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(113, 16).addBox(-0.5F, -0.276F, -0.5153F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.0F, -0.9358F, 2.644F, 1.5272F, 0.0F, 0.0F));

		PartDefinition cube_r340 = bone2.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(20, 113).addBox(-0.5F, -0.523F, -0.1001F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -0.9358F, 2.644F, 2.8798F, 0.0F, 0.0F));

		PartDefinition cube_r341 = bone2.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(70, 107).addBox(-0.5F, -2.1695F, -0.0918F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, -0.9358F, 2.644F, 2.7053F, 0.0F, 0.0F));

		PartDefinition cube_r342 = bone2.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(39, 107).addBox(-0.5F, -2.1695F, -0.3918F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.0F, -0.9358F, 2.644F, 2.2253F, 0.0F, 0.0F));

		PartDefinition cube_r343 = bone2.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(44, 109).addBox(-0.5F, -0.475F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-1.0691F, 1.8976F, 2.0865F, -2.4348F, -0.3222F, 0.4341F));

		PartDefinition cube_r344 = bone2.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(99, 0).addBox(-0.8952F, -0.5051F, -0.0296F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.025F, 1.1003F, 1.3661F, -1.2567F, -0.3222F, 0.4341F));

		PartDefinition cube_r345 = bone2.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(111, 63).addBox(-0.8952F, -1.5986F, -0.7405F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F)), PartPose.offsetAndRotation(0.025F, 1.1003F, 1.3661F, -2.7403F, -0.3222F, 0.4341F));

		PartDefinition cube_r346 = bone2.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(57, 102).addBox(-0.8952F, -0.5233F, -1.9233F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.025F, 1.1003F, 1.3661F, 2.6703F, -0.3222F, 0.4341F));

		PartDefinition cube_r347 = bone2.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(111, 60).addBox(-0.8952F, -0.3689F, -0.896F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.025F, 1.1003F, 1.3661F, 2.4608F, -0.3222F, 0.4341F));

		PartDefinition cube_r348 = bone2.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(34, 107).addBox(-0.9886F, -0.7921F, -1.2523F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.5F, 0.6253F, 0.3661F, 2.1233F, -0.1932F, 0.2455F));

		PartDefinition cube_r349 = bone2.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(35, 111).addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r350 = bone2.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(111, 32).addBox(-0.4897F, -0.5759F, -0.705F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.1672F, 3.2672F, -1.4098F, 1.4495F, 0.3157F, -0.2307F));

		PartDefinition cube_r351 = bone2.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(30, 111).addBox(-0.4897F, -0.7744F, 0.0577F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.1672F, 3.2672F, -1.4098F, 2.8022F, 0.3157F, -0.2307F));

		PartDefinition cube_r352 = bone2.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(102, 20).addBox(-0.4897F, -0.3758F, -0.7828F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.1672F, 3.2672F, -1.4098F, -3.0621F, 0.3157F, -0.2307F));

		PartDefinition cube_r353 = bone2.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(50, 101).addBox(-0.4897F, -0.7189F, -1.6043F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.1672F, 3.2672F, -1.4098F, -2.5385F, 0.3157F, -0.2307F));

		PartDefinition cube_r354 = bone2.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(24, 100).addBox(-0.8804F, -0.7235F, 0.0139F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.1686F, 1.3632F, 0.5289F, -1.3325F, -0.1932F, 0.5073F));

		PartDefinition cube_r355 = bone2.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(98, 37).addBox(-0.5F, -0.95F, -0.825F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.093F))
				.texOffs(97, 63).addBox(-0.5F, -0.45F, -0.825F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-0.6463F, 1.9965F, 0.6158F, -1.9346F, -0.1932F, 0.5073F));

		PartDefinition cube_r356 = bone2.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(97, 33).addBox(-0.8804F, 0.0548F, 0.0039F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.1686F, 1.3632F, 0.5289F, -1.507F, -0.1932F, 0.5073F));

		PartDefinition cube_r357 = bone2.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(111, 29).addBox(-0.9F, -0.325F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)), PartPose.offsetAndRotation(0.4244F, 1.024F, -0.2161F, -0.6487F, -0.0304F, -0.0149F));

		PartDefinition cube_r358 = bone2.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(111, 26).addBox(-0.9F, -0.5F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.4244F, 1.024F, -0.2161F, -0.9977F, -0.0304F, -0.0149F));

		PartDefinition cube_r359 = bone2.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(25, 111).addBox(-0.9886F, 0.2024F, -0.0762F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.5F, 0.6253F, 0.3661F, -1.027F, -0.1932F, 0.2455F));

		PartDefinition cube_r360 = bone2.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(54, 110).addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.2847F, -0.2251F, -3.2536F, 1.5508F, -0.2606F, 0.0105F));

		PartDefinition cube_r361 = bone2.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(15, 111).addBox(-0.7327F, -0.6106F, -2.641F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.1047F, -0.2182F, 0.0F));

		PartDefinition cube_r362 = bone2.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(96, 99).addBox(-0.5F, -0.3003F, -1.2895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.4014F, -0.0873F, 0.0F));

		PartDefinition cube_r363 = bone2.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(99, 73).addBox(-0.5F, -0.7003F, -1.8895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.0524F, -0.0873F, 0.0F));

		PartDefinition cube_r364 = bone2.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(111, 13).addBox(-0.5F, -0.9329F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, 0.699F, -0.0957F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r365 = bone2.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(10, 111).addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r366 = bone2.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(111, 0).addBox(-0.9886F, -0.1148F, -0.5722F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.5F, 0.6253F, 0.3661F, 0.1162F, -0.1932F, 0.2455F));

		PartDefinition bone4 = body1.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.4715F, 0.8137F, 3.5157F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r367 = bone4.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(110, 45).mirror().addBox(-0.5F, -0.575F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, -1.1809F, 1.9928F, 2.7925F, 0.0F, 0.0F));

		PartDefinition cube_r368 = bone4.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(113, 16).mirror().addBox(-0.5F, -0.276F, -0.5153F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.9358F, 2.644F, 1.5272F, 0.0F, 0.0F));

		PartDefinition cube_r369 = bone4.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(20, 113).mirror().addBox(-0.5F, -0.523F, -0.1001F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.9358F, 2.644F, 2.8798F, 0.0F, 0.0F));

		PartDefinition cube_r370 = bone4.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(70, 107).mirror().addBox(-0.5F, -2.1695F, -0.0918F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.9358F, 2.644F, 2.7053F, 0.0F, 0.0F));

		PartDefinition cube_r371 = bone4.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(39, 107).mirror().addBox(-0.5F, -2.1695F, -0.3918F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.9358F, 2.644F, 2.2253F, 0.0F, 0.0F));

		PartDefinition cube_r372 = bone4.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(44, 109).mirror().addBox(-0.5F, -0.475F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(1.0691F, 1.8976F, 2.0865F, -2.4348F, 0.3222F, -0.4341F));

		PartDefinition cube_r373 = bone4.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(99, 0).mirror().addBox(-0.1048F, -0.5051F, -0.0296F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1003F, 1.3661F, -1.2567F, 0.3222F, -0.4341F));

		PartDefinition cube_r374 = bone4.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(111, 63).mirror().addBox(-0.1048F, -1.5986F, -0.7405F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1003F, 1.3661F, -2.7403F, 0.3222F, -0.4341F));

		PartDefinition cube_r375 = bone4.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(57, 102).mirror().addBox(-0.1048F, -0.5233F, -1.9233F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1003F, 1.3661F, 2.6703F, 0.3222F, -0.4341F));

		PartDefinition cube_r376 = bone4.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(111, 60).mirror().addBox(-0.1048F, -0.3689F, -0.896F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1003F, 1.3661F, 2.4608F, 0.3222F, -0.4341F));

		PartDefinition cube_r377 = bone4.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(34, 107).mirror().addBox(-0.0114F, -0.7921F, -1.2523F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6253F, 0.3661F, 2.1233F, 0.1932F, -0.2455F));

		PartDefinition cube_r378 = bone4.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(35, 111).mirror().addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r379 = bone4.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(111, 32).mirror().addBox(-0.5103F, -0.5759F, -0.705F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 3.2672F, -1.4098F, 1.4495F, -0.3157F, 0.2307F));

		PartDefinition cube_r380 = bone4.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(30, 111).mirror().addBox(-0.5103F, -0.7744F, 0.0577F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 3.2672F, -1.4098F, 2.8022F, -0.3157F, 0.2307F));

		PartDefinition cube_r381 = bone4.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(102, 20).mirror().addBox(-0.5103F, -0.3758F, -0.7828F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 3.2672F, -1.4098F, -3.0621F, -0.3157F, 0.2307F));

		PartDefinition cube_r382 = bone4.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(50, 101).mirror().addBox(-0.5103F, -0.7189F, -1.6043F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 3.2672F, -1.4098F, -2.5385F, -0.3157F, 0.2307F));

		PartDefinition cube_r383 = bone4.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(24, 100).mirror().addBox(-0.1196F, -0.7235F, 0.0139F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.1686F, 1.3632F, 0.5289F, -1.3325F, 0.1932F, -0.5073F));

		PartDefinition cube_r384 = bone4.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(98, 37).mirror().addBox(-0.5F, -0.95F, -0.825F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.093F)).mirror(false)
				.texOffs(97, 63).mirror().addBox(-0.5F, -0.45F, -0.825F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(0.6463F, 1.9965F, 0.6158F, -1.9346F, 0.1932F, -0.5073F));

		PartDefinition cube_r385 = bone4.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(97, 33).mirror().addBox(-0.1196F, 0.0548F, 0.0039F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.1686F, 1.3632F, 0.5289F, -1.507F, 0.1932F, -0.5073F));

		PartDefinition cube_r386 = bone4.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(111, 29).mirror().addBox(-0.1F, -0.325F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)).mirror(false), PartPose.offsetAndRotation(-0.4244F, 1.024F, -0.2161F, -0.6487F, 0.0304F, 0.0149F));

		PartDefinition cube_r387 = bone4.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(111, 26).mirror().addBox(-0.1F, -0.5F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.4244F, 1.024F, -0.2161F, -0.9977F, 0.0304F, 0.0149F));

		PartDefinition cube_r388 = bone4.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(25, 111).mirror().addBox(-0.0114F, 0.2024F, -0.0762F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6253F, 0.3661F, -1.027F, 0.1932F, -0.2455F));

		PartDefinition cube_r389 = bone4.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(54, 110).mirror().addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.2847F, -0.2251F, -3.2536F, 1.5508F, 0.2606F, -0.0105F));

		PartDefinition cube_r390 = bone4.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(15, 111).mirror().addBox(-0.2673F, -0.6106F, -2.641F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.1047F, 0.2182F, 0.0F));

		PartDefinition cube_r391 = bone4.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(96, 99).mirror().addBox(-0.5F, -0.3003F, -1.2895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.4014F, 0.0873F, 0.0F));

		PartDefinition cube_r392 = bone4.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(99, 73).mirror().addBox(-0.5F, -0.7003F, -1.8895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.0524F, 0.0873F, 0.0F));

		PartDefinition cube_r393 = bone4.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(111, 13).mirror().addBox(-0.5F, -0.9329F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.699F, -0.0957F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r394 = bone4.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(10, 111).mirror().addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r395 = bone4.addOrReplaceChild("cube_r395", CubeListBuilder.create().texOffs(111, 0).mirror().addBox(-0.0114F, -0.1148F, -0.5722F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6253F, 0.3661F, 0.1162F, 0.1932F, -0.2455F));

		PartDefinition bone = chest1.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(1.7781F, 0.7271F, 1.6524F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r396 = bone.addOrReplaceChild("cube_r396", CubeListBuilder.create().texOffs(60, 86).addBox(-0.5F, -0.775F, -1.775F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.5416F, 3.4431F, -0.6737F, 2.0002F, -0.1362F, 0.4506F));

		PartDefinition cube_r397 = bone.addOrReplaceChild("cube_r397", CubeListBuilder.create().texOffs(103, 89).addBox(-0.5067F, -0.4623F, -0.3202F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(0.6511F, 0.4484F, -0.7043F, 0.7633F, -0.0059F, -0.5175F));

		PartDefinition cube_r398 = bone.addOrReplaceChild("cube_r398", CubeListBuilder.create().texOffs(64, 110).addBox(-1.0562F, 3.1502F, 1.0815F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(0.6511F, -0.6516F, 0.1957F, 1.1295F, -0.0666F, -0.5188F));

		PartDefinition cube_r399 = bone.addOrReplaceChild("cube_r399", CubeListBuilder.create().texOffs(5, 87).addBox(-1.0562F, -0.5222F, -0.1169F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(0.6511F, -0.6516F, 0.1957F, -0.0049F, -0.0666F, -0.5188F));

		PartDefinition cube_r400 = bone.addOrReplaceChild("cube_r400", CubeListBuilder.create().texOffs(98, 49).addBox(-0.5F, -0.7F, -1.075F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(1.0893F, 1.4181F, -0.9979F, 1.2428F, 0.1714F, -0.4248F));

		PartDefinition cube_r401 = bone.addOrReplaceChild("cube_r401", CubeListBuilder.create().texOffs(98, 45).addBox(-0.5F, -1.05F, 0.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(1.3987F, 2.4689F, -1.8713F, 0.8501F, 0.1714F, -0.4248F));

		PartDefinition cube_r402 = bone.addOrReplaceChild("cube_r402", CubeListBuilder.create().texOffs(110, 53).addBox(-0.5F, 0.1F, -0.625F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(1.258F, 2.4098F, -2.4714F, 2.5692F, 0.1714F, -0.4248F));

		PartDefinition bone3 = chest1.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.8496F, 0.7271F, 1.6524F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r403 = bone3.addOrReplaceChild("cube_r403", CubeListBuilder.create().texOffs(60, 86).mirror().addBox(-0.5F, -0.775F, -1.775F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.5416F, 3.4431F, -0.6737F, 2.0002F, 0.1362F, -0.4506F));

		PartDefinition cube_r404 = bone3.addOrReplaceChild("cube_r404", CubeListBuilder.create().texOffs(103, 89).mirror().addBox(-0.4933F, -0.4623F, -0.3202F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)).mirror(false), PartPose.offsetAndRotation(-0.6511F, 0.4484F, -0.7043F, 0.7633F, 0.0059F, 0.5175F));

		PartDefinition cube_r405 = bone3.addOrReplaceChild("cube_r405", CubeListBuilder.create().texOffs(64, 110).mirror().addBox(0.0562F, 3.1502F, 1.0815F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(-0.6511F, -0.6516F, 0.1957F, 1.1295F, 0.0666F, 0.5188F));

		PartDefinition cube_r406 = bone3.addOrReplaceChild("cube_r406", CubeListBuilder.create().texOffs(5, 87).mirror().addBox(0.0562F, -0.5222F, -0.1169F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.095F)).mirror(false), PartPose.offsetAndRotation(-0.6511F, -0.6516F, 0.1957F, -0.0049F, 0.0666F, 0.5188F));

		PartDefinition cube_r407 = bone3.addOrReplaceChild("cube_r407", CubeListBuilder.create().texOffs(98, 49).mirror().addBox(-0.5F, -0.7F, -1.075F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-1.0893F, 1.4181F, -0.9979F, 1.2428F, -0.1714F, 0.4248F));

		PartDefinition cube_r408 = bone3.addOrReplaceChild("cube_r408", CubeListBuilder.create().texOffs(98, 45).mirror().addBox(-0.5F, -1.05F, 0.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(-1.3987F, 2.4689F, -1.8713F, 0.8501F, -0.1714F, 0.4248F));

		PartDefinition cube_r409 = bone3.addOrReplaceChild("cube_r409", CubeListBuilder.create().texOffs(110, 53).mirror().addBox(-0.5F, 0.1F, -0.625F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-1.258F, 2.4098F, -2.4714F, 2.5692F, -0.1714F, 0.4248F));

		return LayerDefinition.create(meshdefinition, 120, 120);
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