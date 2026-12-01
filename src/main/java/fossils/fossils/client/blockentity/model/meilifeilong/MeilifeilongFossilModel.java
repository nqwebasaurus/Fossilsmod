package fossils.fossils.client.blockentity.model.meilifeilong;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class MeilifeilongFossilModel extends SkullModelBase {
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
	private final ModelPart bone3;
	private final ModelPart bone;
	private final ModelPart bone4;

	public MeilifeilongFossilModel(ModelPart root) {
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
		this.bone3 = this.body1.getChild("bone3");
		this.bone = this.chest1.getChild("bone");
		this.bone4 = this.chest1.getChild("bone4");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition fossil = partdefinition.addOrReplaceChild("fossil", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition root = fossil.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -26.054F, 0.9051F, 0.2618F, 0.0F, 0.0F));

		PartDefinition chest1 = root.addOrReplaceChild("chest1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0357F, -9.0218F, -3.5046F, -0.2426F, 0.0F, 0.0F));

		PartDefinition cube_r1 = chest1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(102, 40).addBox(-1.0765F, -3.4435F, -0.1032F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, 1.4399F, 0.0F, 0.0F));

		PartDefinition cube_r2 = chest1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(104, 107).addBox(-1.0765F, -2.9124F, -1.9811F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, 0.829F, 0.0F, 0.0F));

		PartDefinition cube_r3 = chest1.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(25, 108).addBox(-1.0765F, 0.3736F, -2.7014F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -0.48F, 0.0F, 0.0F));

		PartDefinition cube_r4 = chest1.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(103, 18).addBox(-1.0765F, -2.7954F, -0.1438F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -1.693F, 0.0F, 0.0F));

		PartDefinition cube_r5 = chest1.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(106, 68).addBox(-1.0765F, -3.2876F, 0.1893F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -1.5621F, 0.0F, 0.0F));

		PartDefinition cube_r6 = chest1.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(83, 24).addBox(-1.0765F, -1.2231F, -1.1879F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -1.7366F, 0.0F, 0.0F));

		PartDefinition cube_r7 = chest1.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(102, 36).addBox(-1.0765F, -0.9744F, -2.2764F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r8 = chest1.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(103, 16).mirror().addBox(-4.2026F, -1.8495F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.1031F, 0.2132F, -1.5072F));

		PartDefinition cube_r9 = chest1.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(63, 51).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.1959F, 0.1334F, -0.9816F));

		PartDefinition cube_r10 = chest1.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(76, 49).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.273F, -0.0043F, -0.4532F));

		PartDefinition cube_r11 = chest1.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(81, 92).mirror().addBox(-0.4668F, -0.9317F, -2.0723F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 6.1282F, 2.9671F, -0.283F, -0.294F, 0.0841F));

		PartDefinition cube_r12 = chest1.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(107, 99).mirror().addBox(-0.167F, -1.3301F, -0.8651F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 6.1282F, 2.9671F, 0.173F, -0.28F, -1.1532F));

		PartDefinition cube_r13 = chest1.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(107, 102).mirror().addBox(-0.2404F, -0.0254F, -1.5771F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 6.1282F, 2.9671F, -0.7946F, -0.4418F, -1.2478F));

		PartDefinition cube_r14 = chest1.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(94, 8).mirror().addBox(-1.3284F, -0.7273F, -0.2135F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false)
				.texOffs(95, 95).mirror().addBox(-1.3284F, -0.7273F, 1.0865F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 6.1282F, 2.9671F, -0.1699F, 0.1073F, 0.5581F));

		PartDefinition cube_r15 = chest1.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(95, 95).addBox(0.3284F, -0.7273F, 1.0865F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F))
				.texOffs(94, 8).addBox(0.3284F, -0.7273F, -0.2135F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -0.1699F, -0.1073F, -0.5581F));

		PartDefinition cube_r16 = chest1.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(56, 74).addBox(-1.5765F, -0.9465F, -0.2135F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r17 = chest1.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(107, 102).addBox(-0.7596F, -0.0254F, -1.5771F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -0.7946F, 0.4418F, 1.2478F));

		PartDefinition cube_r18 = chest1.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(107, 99).addBox(-0.833F, -1.3301F, -0.8651F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, 0.173F, 0.28F, 1.1532F));

		PartDefinition cube_r19 = chest1.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(81, 92).addBox(-0.5332F, -0.9317F, -2.0723F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -0.283F, 0.294F, -0.0841F));

		PartDefinition cube_r20 = chest1.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(42, 63).addBox(-0.0357F, -0.6F, -1.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1684F, 1.8969F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r21 = chest1.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(76, 49).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.273F, 0.0043F, 0.4532F));

		PartDefinition cube_r22 = chest1.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(63, 51).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.1959F, -0.1334F, 0.9816F));

		PartDefinition cube_r23 = chest1.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(103, 16).addBox(2.2026F, -1.8495F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.1031F, -0.2132F, 1.5072F));

		PartDefinition cube_r24 = chest1.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(91, 53).addBox(-0.5357F, -0.3123F, 0.6852F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.4212F, -0.7096F, 0.1047F, 0.0F, 0.0F));

		PartDefinition neck1 = chest1.addOrReplaceChild("neck1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.4982F, -0.0053F, 0.7156F, 0.0F, 0.0F));

		PartDefinition cube_r25 = neck1.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(22, 52).addBox(-0.0357F, -0.5317F, 0.0483F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4136F, -0.9511F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r26 = neck1.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(95, 40).addBox(-0.5357F, -0.9F, -1.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4445F, -0.5867F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck5 = neck1.addOrReplaceChild("neck5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.4421F, -1.9435F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r27 = neck5.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(42, 57).addBox(-0.0357F, -0.7F, 1.4F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.777F, -2.4366F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r28 = neck5.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(91, 49).addBox(-0.5357F, -0.9F, -2.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.4F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck = neck5.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1335F, -1.7418F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r29 = neck.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(63, 44).addBox(-0.5357F, -0.8259F, -5.0016F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1044F, -0.0591F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r30 = neck.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(98, 0).addBox(-0.0357F, -0.9F, -1.9F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.3475F, -1.2722F, -0.1571F, 0.0F, 0.0F));

		PartDefinition neck2 = neck.addOrReplaceChild("neck2", CubeListBuilder.create().texOffs(69, 15).addBox(-0.5357F, -0.8178F, -3.9187F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.9631F, -4.991F, -0.6784F, 0.0F, 0.0F));

		PartDefinition cube_r31 = neck2.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(98, 48).addBox(0.0F, -0.5F, -0.6F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -1.3696F, -1.6769F, 0.0785F, 0.0F, 0.0F));

		PartDefinition neck3 = neck2.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.3446F, -3.8103F, -0.2838F, 0.0F, 0.0F));

		PartDefinition cube_r32 = neck3.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(26, 98).addBox(0.0F, -1.3F, -1.8F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -0.2966F, -1.3168F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r33 = neck3.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(67, 28).addBox(-0.5357F, -0.3F, -3.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -0.198F, -0.4517F, -0.0873F, 0.0F, 0.0F));

		PartDefinition neck4 = neck3.addOrReplaceChild("neck4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1729F, -3.9859F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r34 = neck4.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(12, 98).addBox(0.0F, -1.0F, -1.0F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -1.0768F, -2.1508F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r35 = neck4.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(67, 68).addBox(-0.5357F, -0.3F, -9.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.0F, -0.2033F, 5.5443F, -0.0873F, 0.0F, 0.0F));

		PartDefinition neck6 = neck4.addOrReplaceChild("neck6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -1.2716F, -3.8716F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r36 = neck6.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(22, 48).addBox(0.0F, -1.2F, -3.6F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -0.8486F, -0.6445F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r37 = neck6.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(42, 60).addBox(0.0F, -0.9F, -1.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, 0.0318F, -1.6063F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r38 = neck6.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(22, 64).addBox(-0.5357F, -0.3F, -10.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.0F, 0.6967F, 5.5443F, -0.0873F, 0.0F, 0.0F));

		PartDefinition head = neck6.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.0528F, -3.6039F, 1.6842F, 0.0F, 0.0F));

		PartDefinition cube_r39 = head.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(82, 0).addBox(-0.5F, 0.0F, -1.4F, 3.0F, 3.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-1.0357F, 0.1102F, -0.8777F, -1.8937F, 0.0F, 0.0F));

		PartDefinition cube_r40 = head.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(73, 7).addBox(-1.0F, 0.0101F, -1.0475F, 3.0F, 2.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.5357F, -0.4799F, 0.8666F, -2.042F, 0.0F, 0.0F));

		PartDefinition cube_r41 = head.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(44, 83).addBox(-1.0F, -0.5899F, -0.4475F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.5357F, -0.1946F, 0.5862F, -2.3475F, 0.0F, 0.0F));

		PartDefinition cube_r42 = head.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(5, 67).addBox(-1.5F, -1.3F, -0.2F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.0357F, -0.3408F, 1.3226F, 1.9286F, 0.0F, 0.0F));

		PartDefinition cube_r43 = head.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(87, 16).addBox(-0.5F, -0.625F, 1.725F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-1.0357F, 0.8831F, 1.4583F, 1.5795F, 0.0F, 0.0F));

		PartDefinition cube_r44 = head.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(35, 83).addBox(-1.0F, -0.0609F, -0.9885F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5357F, -2.0966F, 2.4963F, -0.9687F, 0.0F, 0.0F));

		PartDefinition cube_r45 = head.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(22, 57).addBox(-1.0F, -0.9F, -1.0F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.5357F, -3.9198F, -0.6549F, -1.8675F, 0.0F, 0.0F));

		PartDefinition cube_r46 = head.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(83, 30).addBox(-1.0F, 0.0F, 1.7F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F))
				.texOffs(5, 73).addBox(-1.0F, 0.4F, 0.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5357F, -3.9198F, -0.6549F, -1.6057F, 0.0F, 0.0F));

		PartDefinition cube_r47 = head.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(67, 74).addBox(-1.0F, -1.6F, -0.6F, 3.0F, 2.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.5357F, -4.4443F, -2.8286F, -1.3439F, 0.0F, 0.0F));

		PartDefinition cube_r48 = head.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(71, 57).addBox(-1.5F, -1.05F, -1.05F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.0357F, -3.2191F, 1.8296F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r49 = head.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(69, 61).addBox(-1.5F, -1.7F, -1.1F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.0357F, -3.3606F, 1.0747F, -1.7977F, 0.0F, 0.0F));

		PartDefinition cube_r50 = head.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(94, 12).addBox(-0.5F, 0.525F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -3.1425F, 7.3476F, -2.5831F, 0.0F, 0.0F));

		PartDefinition cube_r51 = head.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(77, 87).addBox(-0.5F, -2.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.0357F, -4.1786F, 4.1493F, 1.5184F, 0.0F, 0.0F));

		PartDefinition cube_r52 = head.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(10, 103).addBox(-0.5F, -2.4F, 0.625F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.0357F, -3.7689F, 5.7718F, 2.6529F, 0.0F, 0.0F));

		PartDefinition cube_r53 = head.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(87, 66).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.0357F, -3.7689F, 5.7718F, 3.002F, 0.0F, 0.0F));

		PartDefinition cube_r54 = head.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(73, 0).addBox(-0.5F, -2.85F, -1.0F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-0.0357F, -3.8908F, 6.7644F, -3.0194F, 0.0F, 0.0F));

		PartDefinition cube_r55 = head.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(15, 108).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.0357F, -3.7032F, 8.1185F, -2.6704F, 0.0F, 0.0F));

		PartDefinition cube_r56 = head.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(87, 76).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.0357F, -1.7181F, 8.3622F, -1.4486F, 0.0F, 0.0F));

		PartDefinition cube_r57 = head.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(56, 79).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.0357F, -0.8186F, 7.271F, -1.6668F, 0.0F, 0.0F));

		PartDefinition cube_r58 = head.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(103, 0).addBox(-0.5F, 0.0F, -1.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.013F))
				.texOffs(5, 108).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.0357F, 1.3941F, 7.8014F, -1.885F, 0.0F, 0.0F));

		PartDefinition cube_r59 = head.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(94, 66).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.0357F, 1.6275F, 6.4066F, -0.6196F, 0.0F, 0.0F));

		PartDefinition cube_r60 = head.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(102, 95).addBox(-0.5F, -1.5F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.0357F, 3.3275F, 6.4087F, -0.4887F, 0.0F, 0.0F));

		PartDefinition cube_r61 = head.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(102, 99).addBox(-0.5F, -2.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.0357F, 4.9757F, 6.3501F, -0.2967F, 0.0F, 0.0F));

		PartDefinition cube_r62 = head.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(79, 102).addBox(-0.5F, -0.2F, -1.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1503F)), PartPose.offsetAndRotation(-0.0357F, 3.3275F, 6.4087F, 0.2094F, 0.0F, 0.0F));

		PartDefinition cube_r63 = head.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(108, 0).addBox(-0.5F, 1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.0357F, 2.1415F, 7.179F, -1.3614F, 0.0F, 0.0F));

		PartDefinition cube_r64 = head.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(87, 71).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, 0.2871F, 6.4297F, -2.7576F, 0.0F, 0.0F));

		PartDefinition cube_r65 = head.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(84, 5).addBox(-0.5F, -2.0F, -2.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.0357F, -0.2283F, 3.6487F, -2.5395F, 0.0F, 0.0F));

		PartDefinition cube_r66 = head.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(84, 87).addBox(-0.5F, 1.2F, -1.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.0357F, -1.2391F, 4.6628F, -1.4486F, 0.0F, 0.0F));

		PartDefinition cube_r67 = head.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(32, 77).addBox(-0.5F, 0.4F, -1.6F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.0357F, -1.2391F, 4.6628F, -2.1468F, 0.0F, 0.0F));

		PartDefinition cube_r68 = head.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(0, 20).addBox(-0.5F, -0.6856F, -11.5997F, 1.0F, 1.0F, 12.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(-0.0357F, -14.9213F, -8.6175F, -1.1606F, 0.0F, 0.0F));

		PartDefinition cube_r69 = head.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(27, 20).addBox(-0.5F, 0.3144F, -10.7996F, 1.0F, 1.0F, 12.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(-0.0357F, -6.063F, -2.6264F, -1.069F, 0.0F, 0.0F));

		PartDefinition cube_r70 = head.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(109, 108).addBox(-0.5F, -0.7468F, 0.5313F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -6.238F, 8.9948F, 2.1817F, 0.0F, 0.0F));

		PartDefinition cube_r71 = head.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(0, 108).addBox(-0.5F, -0.147F, 1.4532F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(70, 87).addBox(-0.5F, -0.147F, -0.1468F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, 2.7693F, 7.8419F, -2.2166F, 0.0F, 0.0F));

		PartDefinition cube_r72 = head.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(74, 102).addBox(-0.5F, -0.147F, -0.1468F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, 2.1822F, 8.2232F, -2.1468F, 0.0F, 0.0F));

		PartDefinition cube_r73 = head.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(41, 77).addBox(-0.5F, -0.147F, -0.1468F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -0.1792F, 9.5321F, -2.0769F, 0.0F, 0.0F));

		PartDefinition cube_r74 = head.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(56, 94).addBox(-0.5F, -0.847F, -0.1468F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -0.8411F, 9.76F, 2.81F, 0.0F, 0.0F));

		PartDefinition cube_r75 = head.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(104, 78).addBox(-0.5F, -1.847F, -0.8468F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -1.5203F, 9.9294F, 1.3265F, 0.0F, 0.0F));

		PartDefinition cube_r76 = head.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(94, 32).addBox(-0.5F, -0.147F, -1.8468F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -2.2158F, 10.0086F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r77 = head.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(31, 100).addBox(-0.5F, -0.147F, -0.1468F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -2.9145F, 9.9659F, -1.5097F, 0.0F, 0.0F));

		PartDefinition cube_r78 = head.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(63, 79).addBox(-0.5F, -0.847F, -0.1468F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -3.6068F, 9.8624F, -2.9932F, 0.0F, 0.0F));

		PartDefinition cube_r79 = head.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(5, 100).addBox(-0.5F, -2.847F, -0.8468F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -4.2875F, 9.699F, 1.8064F, 0.0F, 0.0F));

		PartDefinition cube_r80 = head.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(78, 77).addBox(-0.5F, 0.453F, -2.1218F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, -5.3373F, 8.6438F, 0.2793F, 0.0F, 0.0F));

		PartDefinition cube_r81 = head.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(108, 18).addBox(-0.5F, -0.1788F, -1.8797F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(12, 94).addBox(-0.5F, -0.1788F, -1.1797F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -5.3373F, 8.6438F, 0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r82 = head.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(104, 44).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -6.2341F, 9.0117F, -1.1956F, 0.0F, 0.0F));

		PartDefinition cube_r83 = head.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(109, 105).addBox(-0.5F, -0.161F, -0.1633F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -6.238F, 8.9948F, -2.6616F, 0.0F, 0.0F));

		PartDefinition cube_r84 = head.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(109, 80).addBox(-0.5F, -0.867F, -0.8459F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -7.413F, 8.2948F, 0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r85 = head.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(109, 77).addBox(-0.5F, -0.2166F, -1.5639F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -7.413F, 8.2948F, -0.8727F, 0.0F, 0.0F));

		PartDefinition cube_r86 = head.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(76, 109).addBox(-0.5F, 1.2597F, -0.2782F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -7.413F, 8.2948F, -2.3998F, 0.0F, 0.0F));

		PartDefinition cube_r87 = head.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(71, 109).addBox(-0.5F, -0.1533F, -0.182F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -8.563F, 6.4698F, 2.33F, 0.0F, 0.0F));

		PartDefinition cube_r88 = head.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(109, 44).addBox(-0.5F, -1.487F, -0.1248F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -8.563F, 6.4698F, 0.8029F, 0.0F, 0.0F));

		PartDefinition cube_r89 = head.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(69, 104).addBox(-0.5F, -1.825F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -12.0834F, 3.2923F, 1.1432F, 0.0F, 0.0F));

		PartDefinition cube_r90 = head.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(64, 104).addBox(-0.5F, -1.825F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -11.1451F, 4.7099F, 0.9861F, 0.0F, 0.0F));

		PartDefinition cube_r91 = head.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(104, 28).addBox(-0.5F, -3.1472F, -0.0559F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -8.563F, 6.4698F, 0.8552F, 0.0F, 0.0F));

		PartDefinition cube_r92 = head.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(82, 96).addBox(-0.5F, -0.15F, -0.35F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -13.9482F, -1.4851F, 1.0821F, 0.0F, 0.0F));

		PartDefinition cube_r93 = head.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(97, 99).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -15.211F, -3.7909F, 1.0036F, 0.0F, 0.0F));

		PartDefinition cube_r94 = head.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(92, 99).addBox(-0.5F, -0.1097F, -0.17F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -16.9542F, -5.8631F, 0.8814F, 0.0F, 0.0F));

		PartDefinition cube_r95 = head.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(0, 88).addBox(-0.5F, -0.1097F, -0.495F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -20.5546F, -8.8842F, 0.7679F, 0.0F, 0.0F));

		PartDefinition cube_r96 = head.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(51, 71).addBox(-0.5F, -1.2097F, -0.32F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -26.0754F, -12.9445F, 0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r97 = head.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(59, 100).addBox(-0.5F, -2.8337F, -0.1144F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(-0.0357F, -28.3138F, -13.6296F, -2.6965F, 0.0F, 0.0F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.001F, -1.1551F, -2.8547F, -0.7496F, -0.0006F, -0.0013F));

		PartDefinition cube_r98 = jaw.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(5, 96).mirror().addBox(-0.0748F, -0.1581F, -1.7838F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(96, 16).mirror().addBox(-0.0748F, 0.5419F, -1.7838F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.5016F, 0.0437F, -2.3858F, 1.7901F, -0.0289F, -0.0046F));

		PartDefinition cube_r99 = jaw.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(102, 103).mirror().addBox(-0.6227F, -1.7259F, -0.2628F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.9418F, 1.6528F, -2.5323F, 0.2716F, -0.0071F, -0.0046F));

		PartDefinition cube_r100 = jaw.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(89, 19).mirror().addBox(-0.6343F, -1.7128F, -1.833F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.9418F, 1.6528F, -2.5323F, 0.215F, -0.042F, -0.0046F));

		PartDefinition cube_r101 = jaw.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(28, 89).mirror().addBox(-0.6343F, -1.9861F, -3.24F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9418F, 1.6528F, -2.5323F, 0.3895F, -0.042F, -0.0046F));

		PartDefinition cube_r102 = jaw.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(60, 0).mirror().addBox(-0.6343F, -2.0937F, -7.8749F, 1.0F, 2.0F, 5.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.9418F, 1.6528F, -2.5323F, 0.4244F, -0.042F, -0.0046F));

		PartDefinition cube_r103 = jaw.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(96, 20).mirror().addBox(-0.5F, -0.85F, -2.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-1.1166F, -0.3787F, -1.4278F, 2.9682F, -0.0289F, -0.0046F));

		PartDefinition cube_r104 = jaw.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(33, 96).mirror().addBox(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.139F)).mirror(false), PartPose.offsetAndRotation(-1.1163F, 0.716F, -1.2643F, -2.835F, -0.0289F, -0.0046F));

		PartDefinition cube_r105 = jaw.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(70, 96).mirror().addBox(-0.5F, 0.6F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.2036F, 0.5026F, 1.7161F, -2.5296F, -0.0289F, -0.0046F));

		PartDefinition cube_r106 = jaw.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(109, 27).mirror().addBox(-0.5F, -0.325F, -0.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.154F)).mirror(false), PartPose.offsetAndRotation(-1.1874F, 0.3251F, 1.1294F, -2.2242F, -0.0289F, -0.0046F));

		PartDefinition cube_r107 = jaw.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(60, 15).mirror().addBox(-0.5653F, -0.1193F, -0.7515F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.156F)).mirror(false), PartPose.offsetAndRotation(-0.0658F, 9.8068F, -26.6383F, 0.2454F, -0.0102F, -0.0099F));

		PartDefinition cube_r108 = jaw.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(5, 82).mirror().addBox(-0.5653F, 0.0608F, 1.8768F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.156F)).mirror(false), PartPose.offsetAndRotation(-0.0658F, 9.8068F, -26.6383F, 0.3326F, -0.0102F, -0.0099F));

		PartDefinition cube_r109 = jaw.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(69, 21).mirror().addBox(-0.4126F, 0.2253F, 4.538F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.156F)).mirror(false), PartPose.offsetAndRotation(-0.0658F, 9.8068F, -26.6383F, 0.3679F, -0.0407F, -0.0109F));

		PartDefinition cube_r110 = jaw.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(0, 34).mirror().addBox(-1.2386F, -0.2802F, -10.499F, 1.0F, 2.0F, 11.0F, new CubeDeformation(-0.156F)).mirror(false), PartPose.offsetAndRotation(-0.0658F, 2.9568F, -9.8883F, 0.4551F, -0.0403F, -0.0124F));

		PartDefinition cube_r111 = jaw.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(85, 42).mirror().addBox(-0.077F, -3.5467F, -0.805F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-1.5217F, 1.7758F, -1.5094F, -1.2468F, -0.0291F, -0.0021F));

		PartDefinition cube_r112 = jaw.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(16, 77).mirror().addBox(-0.6387F, -1.1211F, -1.3466F, 1.0F, 6.0F, 2.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9418F, 1.6528F, -2.5323F, -1.2293F, -0.0422F, -0.0021F));

		PartDefinition cube_r113 = jaw.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(80, 12).mirror().addBox(-0.5F, -0.2F, -0.1F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9042F, 1.8162F, -6.7035F, -1.0723F, -0.0422F, -0.0021F));

		PartDefinition cube_r114 = jaw.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(63, 84).mirror().addBox(-0.5F, -1.5F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(-0.7529F, 4.7476F, -10.0163F, -0.9937F, -0.0419F, -0.0051F));

		PartDefinition cube_r115 = jaw.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(87, 11).mirror().addBox(-0.5F, -1.0F, -1.075F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(87, 34).mirror().addBox(-0.5F, -1.0F, -0.675F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-0.6815F, 6.0882F, -11.5561F, 0.359F, -0.0419F, -0.0051F));

		PartDefinition cube_r116 = jaw.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(35, 87).mirror().addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.6103F, 6.6717F, -13.1809F, 1.8861F, -0.0419F, -0.0051F));

		PartDefinition cube_r117 = jaw.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(46, 44).mirror().addBox(-1.2008F, -1.3589F, 0.1104F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(-0.0658F, 2.9568F, -9.8883F, -2.6953F, -0.0419F, -0.0051F));

		PartDefinition cube_r118 = jaw.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(89, 59).mirror().addBox(-1.2008F, -3.2885F, 5.0111F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.0658F, 2.9568F, -9.8883F, -2.7826F, -0.0419F, -0.0051F));

		PartDefinition cube_r119 = jaw.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(28, 83).mirror().addBox(-0.5F, -2.5F, -0.9F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.4103F, 8.0765F, -17.7773F, -1.2816F, -0.0419F, -0.0051F));

		PartDefinition cube_r120 = jaw.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(99, 28).mirror().addBox(-0.5F, -1.85F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.208F, 9.5981F, -20.9626F, -1.4475F, -0.0421F, -0.0036F));

		PartDefinition cube_r121 = jaw.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(77, 96).mirror().addBox(-0.4024F, -8.4147F, 0.1315F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(-0.0658F, 9.8068F, -26.6383F, -1.2991F, -0.0421F, -0.0036F));

		PartDefinition cube_r122 = jaw.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(14, 86).mirror().addBox(-0.5551F, -5.7929F, -0.1602F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.0658F, 9.8068F, -26.6383F, -1.4127F, -0.0116F, -0.0025F));

		PartDefinition cube_r123 = jaw.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(98, 85).mirror().addBox(-0.1515F, -0.3968F, 0.4565F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6628F, 2.6847F, -1.7645F, 0.2354F, -0.0525F, -0.0042F));

		PartDefinition cube_r124 = jaw.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(76, 43).mirror().addBox(-0.0782F, -0.4498F, -3.465F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6628F, 2.6847F, -1.7645F, 0.1355F, -0.2052F, -0.0415F));

		PartDefinition cube_r125 = jaw.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(64, 100).mirror().addBox(-0.5F, -1.85F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.2798F, 9.3892F, -19.277F, -1.3602F, -0.0421F, -0.0036F));

		PartDefinition cube_r126 = jaw.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(88, 95).mirror().addBox(-0.5F, -1.125F, -0.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.715F, 5.293F, -10.8535F, -1.8663F, -0.0419F, -0.0051F));

		PartDefinition cube_r127 = jaw.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(76, 43).addBox(0.0782F, -0.4498F, -3.465F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5934F, 2.6847F, -1.7645F, 0.1355F, 0.2052F, 0.0415F));

		PartDefinition cube_r128 = jaw.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(98, 85).addBox(0.1515F, -0.3968F, 0.4565F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5934F, 2.6847F, -1.7645F, 0.2354F, 0.0525F, 0.0042F));

		PartDefinition cube_r129 = jaw.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(14, 86).addBox(-0.4449F, -5.7929F, -0.1602F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(-0.0036F, 9.8068F, -26.6383F, -1.4127F, 0.0116F, 0.0025F));

		PartDefinition cube_r130 = jaw.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(77, 96).addBox(-0.5976F, -8.4147F, 0.1315F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(-0.0036F, 9.8068F, -26.6383F, -1.2991F, 0.0421F, 0.0036F));

		PartDefinition cube_r131 = jaw.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(64, 100).addBox(-0.5F, -1.85F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.2103F, 9.3892F, -19.277F, -1.3602F, 0.0421F, 0.0036F));

		PartDefinition cube_r132 = jaw.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(99, 28).addBox(-0.5F, -1.85F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.1386F, 9.5981F, -20.9626F, -1.4475F, 0.0421F, 0.0036F));

		PartDefinition cube_r133 = jaw.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(28, 83).addBox(-0.5F, -2.5F, -0.9F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.3409F, 8.0765F, -17.7773F, -1.2816F, 0.0419F, 0.0051F));

		PartDefinition cube_r134 = jaw.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(89, 59).addBox(0.2008F, -3.2885F, 5.0111F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.0036F, 2.9568F, -9.8883F, -2.7826F, 0.0419F, 0.0051F));

		PartDefinition cube_r135 = jaw.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(46, 44).addBox(0.2008F, -1.3589F, 0.1104F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(-0.0036F, 2.9568F, -9.8883F, -2.6953F, 0.0419F, 0.0051F));

		PartDefinition cube_r136 = jaw.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(35, 87).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.5409F, 6.6717F, -13.1809F, 1.8861F, 0.0419F, 0.0051F));

		PartDefinition cube_r137 = jaw.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(87, 34).addBox(-0.5F, -1.0F, -0.675F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.146F))
				.texOffs(87, 11).addBox(-0.5F, -1.0F, -1.075F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.612F, 6.0882F, -11.5561F, 0.359F, 0.0419F, 0.0051F));

		PartDefinition cube_r138 = jaw.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(88, 95).addBox(-0.5F, -1.125F, -0.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.6456F, 5.293F, -10.8535F, -1.8663F, 0.0419F, 0.0051F));

		PartDefinition cube_r139 = jaw.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(63, 84).addBox(-0.5F, -1.5F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(0.6835F, 4.7476F, -10.0163F, -0.9937F, 0.0419F, 0.0051F));

		PartDefinition cube_r140 = jaw.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(80, 12).addBox(-0.5F, -0.2F, -0.1F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.8348F, 1.8162F, -6.7035F, -1.0723F, 0.0422F, 0.0021F));

		PartDefinition cube_r141 = jaw.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(16, 77).addBox(-0.3613F, -1.1211F, -1.3466F, 1.0F, 6.0F, 2.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.8724F, 1.6528F, -2.5323F, -1.2293F, 0.0422F, 0.0021F));

		PartDefinition cube_r142 = jaw.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(85, 42).addBox(-0.923F, -3.5467F, -0.805F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(1.4522F, 1.7758F, -1.5094F, -1.2468F, 0.0291F, 0.0021F));

		PartDefinition cube_r143 = jaw.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(0, 34).addBox(0.2386F, -0.2802F, -10.499F, 1.0F, 2.0F, 11.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(-0.0036F, 2.9568F, -9.8883F, 0.4551F, 0.0403F, 0.0124F));

		PartDefinition cube_r144 = jaw.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(69, 21).addBox(-0.5874F, 0.2253F, 4.538F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(-0.0036F, 9.8068F, -26.6383F, 0.3679F, 0.0407F, 0.0109F));

		PartDefinition cube_r145 = jaw.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(5, 82).addBox(-0.4348F, 0.0608F, 1.8768F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(-0.0036F, 9.8068F, -26.6383F, 0.3326F, 0.0102F, 0.0099F));

		PartDefinition cube_r146 = jaw.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(60, 15).addBox(-0.4348F, -0.1193F, -0.7515F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(-0.0036F, 9.8068F, -26.6383F, 0.2454F, 0.0102F, 0.0099F));

		PartDefinition cube_r147 = jaw.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(109, 27).addBox(-0.5F, -0.325F, -0.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(1.118F, 0.3251F, 1.1294F, -2.2242F, 0.0289F, 0.0046F));

		PartDefinition cube_r148 = jaw.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(70, 96).addBox(-0.5F, 0.6F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.1341F, 0.5026F, 1.7161F, -2.5296F, 0.0289F, 0.0046F));

		PartDefinition cube_r149 = jaw.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(33, 96).addBox(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.139F)), PartPose.offsetAndRotation(1.0469F, 0.716F, -1.2643F, -2.835F, 0.0289F, 0.0046F));

		PartDefinition cube_r150 = jaw.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(96, 20).addBox(-0.5F, -0.85F, -2.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.0472F, -0.3787F, -1.4278F, 2.9682F, 0.0289F, 0.0046F));

		PartDefinition cube_r151 = jaw.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(96, 16).addBox(-0.9252F, 0.5419F, -1.7838F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F))
				.texOffs(5, 96).addBox(-0.9252F, -0.1581F, -1.7838F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.4322F, 0.0437F, -2.3858F, 1.7901F, 0.0289F, 0.0046F));

		PartDefinition cube_r152 = jaw.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(60, 0).addBox(-0.3657F, -2.0937F, -7.8749F, 1.0F, 2.0F, 5.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.8724F, 1.6528F, -2.5323F, 0.4244F, 0.042F, 0.0046F));

		PartDefinition cube_r153 = jaw.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(28, 89).addBox(-0.3657F, -1.9861F, -3.24F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.8724F, 1.6528F, -2.5323F, 0.3895F, 0.042F, 0.0046F));

		PartDefinition cube_r154 = jaw.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(89, 19).addBox(-0.3657F, -1.7128F, -1.833F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.8724F, 1.6528F, -2.5323F, 0.215F, 0.042F, 0.0046F));

		PartDefinition cube_r155 = jaw.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(102, 103).addBox(-0.3773F, -1.7259F, -0.2628F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.8724F, 1.6528F, -2.5323F, 0.2716F, 0.0071F, 0.0046F));

		PartDefinition leftFace = head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3693F, -11.215F, -32.8902F, 0.0F, 0.0175F, 0.0F));

		PartDefinition cube_r156 = leftFace.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(98, 5).addBox(-2.0F, -1.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2266F, 10.348F, 34.7902F, 1.8409F, 0.9616F, 0.151F));

		PartDefinition cube_r157 = leftFace.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(108, 48).addBox(0.0F, -0.5F, 0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F))
				.texOffs(37, 108).addBox(0.0F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.09F, 7.263F, 37.4278F, -0.3637F, 0.1861F, 1.5827F));

		PartDefinition cube_r158 = leftFace.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(19, 95).addBox(0.0F, -0.5F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.2261F, 7.0652F, 37.1078F, -0.4121F, 0.5098F, 1.4428F));

		PartDefinition cube_r159 = leftFace.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(94, 74).addBox(-1.6F, 0.0F, -1.175F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F))
				.texOffs(94, 70).addBox(-1.0F, 0.0F, -1.175F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(1.2113F, 8.1393F, 35.6704F, -1.8607F, 1.1974F, -0.2278F));

		PartDefinition cube_r160 = leftFace.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(5, 78).addBox(-3.0F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(1.2113F, 8.1393F, 35.6704F, -2.1425F, 1.1421F, -0.5334F));

		PartDefinition cube_r161 = leftFace.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(84, 104).addBox(-0.5F, -0.9F, -1.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F))
				.texOffs(104, 82).addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.8872F, 6.7302F, 32.8866F, 2.8885F, -0.0262F, 0.0F));

		PartDefinition cube_r162 = leftFace.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(0, 101).addBox(-0.5F, -0.9F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.9088F, 6.7595F, 32.0628F, 1.3614F, -0.0262F, 0.0F));

		PartDefinition cube_r163 = leftFace.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(69, 100).addBox(-0.5F, -1.9F, 0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.093F))
				.texOffs(90, 39).addBox(-0.5F, -3.9F, -0.1F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.8629F, 9.0835F, 33.8169F, 0.925F, -0.0262F, 0.0F));

		PartDefinition cube_r164 = leftFace.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(41, 105).addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)), PartPose.offsetAndRotation(0.8442F, 9.4467F, 34.5295F, -0.4712F, -0.0262F, 0.0F));

		PartDefinition cube_r165 = leftFace.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(5, 105).addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.8277F, 8.9542F, 35.1597F, -0.9076F, -0.0262F, 0.0F));

		PartDefinition cube_r166 = leftFace.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(27, 105).addBox(-0.4483F, -1.9282F, -0.6865F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.8233F, 8.5979F, 33.3532F, -1.6493F, -0.0262F, 0.0F));

		PartDefinition cube_r167 = leftFace.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(105, 4).addBox(-0.4483F, -0.7159F, -1.9184F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.8233F, 8.5979F, 33.3532F, -2.5831F, -0.0262F, 0.0F));

		PartDefinition cube_r168 = leftFace.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(0, 105).addBox(-0.3983F, 0.1894F, -1.0364F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F))
				.texOffs(94, 104).addBox(-0.6233F, 0.1894F, -1.0364F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.8233F, 8.5979F, 33.3532F, 2.6442F, -0.0262F, 0.0F));

		PartDefinition cube_r169 = leftFace.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(72, 79).addBox(-0.4483F, 0.8504F, -0.6258F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.8233F, 8.5979F, 33.3532F, 2.522F, -0.0262F, 0.0F));

		PartDefinition cube_r170 = leftFace.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(78, 67).addBox(-0.5F, -0.6149F, -1.5228F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(1.075F, 10.0508F, 32.5592F, -0.2574F, -0.0175F, 0.0F));

		PartDefinition cube_r171 = leftFace.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(108, 85).addBox(-0.5F, 0.3417F, 0.3359F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(1.075F, 10.0508F, 32.5592F, 0.5585F, -0.0175F, 0.0F));

		PartDefinition cube_r172 = leftFace.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(66, 108).addBox(-0.5F, 0.75F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F))
				.texOffs(61, 108).addBox(-0.5F, 0.45F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F))
				.texOffs(15, 104).addBox(-0.5F, -1.35F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.298F))
				.texOffs(108, 58).addBox(-0.5F, 0.05F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(1.075F, 10.0508F, 32.5592F, 1.213F, -0.0175F, 0.0F));

		PartDefinition cube_r173 = leftFace.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(95, 36).addBox(-0.5F, -0.65F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.9734F, 4.4421F, 29.3026F, 2.1096F, -0.0177F, -0.0548F));

		PartDefinition cube_r174 = leftFace.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(97, 24).addBox(-1.3214F, -0.4861F, -0.1344F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.9758F, -15.2803F, 19.4829F, 1.8744F, -0.0319F, -0.0498F));

		PartDefinition cube_r175 = leftFace.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(97, 78).addBox(-1.3214F, -0.5925F, -3.3107F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.9089F, -16.8416F, 19.1397F, 1.8569F, -0.0319F, -0.0498F));

		PartDefinition cube_r176 = leftFace.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(97, 44).addBox(-1.3214F, -0.7008F, -4.8951F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.9089F, -16.8416F, 19.1397F, 1.8918F, -0.0319F, -0.0498F));

		PartDefinition cube_r177 = leftFace.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(72, 82).addBox(-0.9073F, -0.1514F, -2.8667F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.9089F, -6.5416F, 22.4397F, 2.0837F, -0.0247F, -0.0538F));

		PartDefinition cube_r178 = leftFace.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(82, 54).addBox(-0.9882F, -0.0543F, -2.7232F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.9089F, -8.7416F, 21.3397F, 1.9965F, -0.0293F, -0.0514F));

		PartDefinition cube_r179 = leftFace.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(71, 51).addBox(-1.3214F, -0.9458F, -8.4625F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.9089F, -16.8416F, 19.1397F, 1.9442F, -0.0319F, -0.0498F));

		PartDefinition cube_r180 = leftFace.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(25, 34).addBox(-0.5F, -1.0F, -4.0F, 1.0F, 2.0F, 9.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0525F, -8.8933F, 23.5566F, 2.202F, -0.1946F, -0.1503F));

		PartDefinition cube_r181 = leftFace.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(46, 34).addBox(-1.3218F, -0.5561F, -8.5708F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.205F)), PartPose.offsetAndRotation(0.9089F, -16.8416F, 19.1397F, 2.148F, -0.2136F, -0.1216F));

		PartDefinition cube_r182 = leftFace.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(56, 53).addBox(-1.3218F, -0.3904F, -8.5257F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.9089F, -16.8416F, 19.1397F, 2.0258F, -0.2136F, -0.1216F));

		PartDefinition cube_r183 = leftFace.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(0, 57).addBox(-1.3218F, -0.1799F, -8.4533F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.9089F, -16.8416F, 19.1397F, 1.9386F, -0.2136F, -0.1216F));

		PartDefinition cube_r184 = leftFace.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(87, 99).addBox(-0.5F, -1.2F, -0.875F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.6091F, -4.2033F, 24.3266F, -2.5976F, -0.1946F, -0.1503F));

		PartDefinition cube_r185 = leftFace.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(101, 32).addBox(-0.5F, -1.8F, -0.6F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.7029F, -1.9626F, 25.5576F, -2.728F, -0.2123F, -0.1095F));

		PartDefinition cube_r186 = leftFace.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(101, 12).addBox(-0.5F, -1.0F, -0.6F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.6305F, -2.7287F, 25.3391F, -2.8594F, -0.1946F, -0.1503F));

		PartDefinition cube_r187 = leftFace.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(101, 8).addBox(-0.5F, -1.0F, -1.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.6091F, -4.2033F, 24.3266F, -2.9903F, -0.1946F, -0.1503F));

		PartDefinition cube_r188 = leftFace.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(5, 87).addBox(-0.5F, -1.0F, -1.2F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.361F, -5.5815F, 24.5246F, 2.8565F, -0.1946F, -0.1503F));

		PartDefinition cube_r189 = leftFace.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(53, 86).addBox(-0.7693F, 0.4148F, -1.8693F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.9089F, -6.5416F, 22.4397F, 2.1148F, -0.1946F, -0.1503F));

		PartDefinition cube_r190 = leftFace.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(23, 77).addBox(-0.8281F, 0.4753F, -2.7275F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.9089F, -8.7416F, 21.3397F, 2.0266F, -0.207F, -0.1327F));

		PartDefinition cube_r191 = leftFace.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(82, 49).addBox(-0.9073F, -0.177F, -4.2674F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.9089F, -6.5416F, 22.4397F, 2.1011F, -0.0247F, -0.0538F));

		PartDefinition cube_r192 = leftFace.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(50, 103).addBox(-0.5F, -1.9319F, -0.6647F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.2284F, 6.1303F, 40.4022F, 2.291F, -0.0724F, 0.0288F));

		PartDefinition cube_r193 = leftFace.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(56, 108).addBox(-0.5F, -0.9219F, -0.3111F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.2284F, 6.1303F, 40.4022F, -0.062F, -0.1117F, -0.006F));

		PartDefinition cube_r194 = leftFace.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(51, 108).addBox(-0.5F, -0.4084F, -0.4829F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.2284F, 6.1303F, 40.4022F, 1.0725F, -0.1117F, -0.006F));

		PartDefinition cube_r195 = leftFace.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(103, 85).addBox(-0.4771F, 11.5067F, 0.0357F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.1202F, -6.5359F, 25.9841F, 0.9782F, -0.0973F, -0.1394F));

		PartDefinition cube_r196 = leftFace.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(17, 99).addBox(-0.7753F, 3.5357F, 1.3634F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F))
				.texOffs(49, 95).addBox(-0.7753F, 2.5357F, 0.7634F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.1179F, 0.8285F, 37.1214F, 0.4546F, -0.0973F, -0.0521F));

		PartDefinition cube_r197 = leftFace.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(103, 89).addBox(-0.7753F, 1.1973F, 0.0507F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.1179F, 0.8285F, 37.1214F, 0.6989F, -0.0973F, -0.0521F));

		PartDefinition cube_r198 = leftFace.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(104, 24).addBox(-0.7753F, -0.327F, -0.1292F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.1179F, 0.8285F, 37.1214F, 0.8211F, -0.0973F, -0.0521F));

		PartDefinition cube_r199 = leftFace.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(0, 95).addBox(-0.4771F, 7.8977F, -1.4899F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(-0.1202F, -6.5359F, 25.9841F, 1.1091F, -0.0973F, -0.1394F));

		PartDefinition cube_r200 = leftFace.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(96, 57).addBox(-0.4771F, 4.3564F, -1.0676F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.1202F, -6.5359F, 25.9841F, 1.0567F, -0.0973F, -0.1394F));

		PartDefinition cube_r201 = leftFace.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(40, 96).addBox(-0.4771F, 0.8114F, -0.7322F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(-0.1202F, -6.5359F, 25.9841F, 0.9825F, -0.0973F, -0.1394F));

		PartDefinition cube_r202 = leftFace.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(103, 48).addBox(-0.4771F, -0.1479F, -0.4721F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.196F))
				.texOffs(0, 79).addBox(-0.4771F, -2.1479F, -0.1971F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.1202F, -6.5359F, 25.9841F, 0.8691F, -0.0973F, -0.1394F));

		PartDefinition cube_r203 = leftFace.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(22, 103).addBox(-0.4771F, -0.8165F, -0.9238F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.1202F, -6.5359F, 25.9841F, 1.1745F, -0.0973F, -0.1394F));

		PartDefinition cube_r204 = leftFace.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(81, 82).addBox(-0.9073F, 0.035F, -6.1292F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.9089F, -6.5416F, 22.4397F, 2.0488F, -0.0247F, -0.0538F));

		PartDefinition cube_r205 = leftFace.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(78, 72).addBox(-0.6052F, -1.6253F, -25.5063F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.0671F, -17.0912F, 18.0141F, 2.085F, -0.0422F, -0.0687F));

		PartDefinition cube_r206 = leftFace.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(60, 8).addBox(-0.5F, -0.55F, -0.25F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.8499F, 1.6572F, 27.479F, 2.0763F, -0.0422F, -0.0687F));

		PartDefinition cube_r207 = leftFace.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(78, 37).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.9549F, 3.4477F, 27.907F, 2.0239F, -0.0422F, -0.0687F));

		PartDefinition cube_r208 = leftFace.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(0, 48).addBox(-0.5241F, -1.2209F, -23.8809F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.0671F, -17.0912F, 18.0141F, 2.0759F, -0.0393F, -0.0633F));

		PartDefinition cube_r209 = leftFace.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(26, 94).addBox(-0.5F, -0.425F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.0124F, 5.1983F, 29.5005F, 2.4111F, -0.0276F, -0.0467F));

		PartDefinition cube_r210 = leftFace.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(96, 89).addBox(-0.5F, -0.6F, -1.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.013F, 5.8315F, 30.5469F, 2.8031F, -0.0687F, -0.0322F));

		PartDefinition cube_r211 = leftFace.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(90, 24).addBox(-0.5748F, -5.2084F, -26.1996F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.0671F, -17.0912F, 18.0141F, 2.2361F, -0.0177F, -0.0548F));

		PartDefinition cube_r212 = leftFace.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(80, 61).addBox(-0.5748F, 1.1727F, -26.7138F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0671F, -17.0912F, 18.0141F, 1.9743F, -0.0177F, -0.0548F));

		PartDefinition rightFace = head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2979F, -11.215F, -32.8902F, 0.0F, -0.0175F, 0.0F));

		PartDefinition cube_r213 = rightFace.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(98, 5).mirror().addBox(0.0F, -1.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.2266F, 10.348F, 34.7902F, 1.8409F, -0.9616F, -0.151F));

		PartDefinition cube_r214 = rightFace.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(108, 48).mirror().addBox(-1.0F, -0.5F, 0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false)
				.texOffs(37, 108).mirror().addBox(-1.0F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.09F, 7.263F, 37.4278F, -0.3637F, -0.1861F, -1.5827F));

		PartDefinition cube_r215 = rightFace.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(19, 95).mirror().addBox(-1.0F, -0.5F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.2261F, 7.0652F, 37.1078F, -0.4121F, -0.5098F, -1.4428F));

		PartDefinition cube_r216 = rightFace.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(94, 74).mirror().addBox(0.6F, 0.0F, -1.175F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false)
				.texOffs(94, 70).mirror().addBox(0.0F, 0.0F, -1.175F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-1.2113F, 8.1393F, 35.6704F, -1.8607F, -1.1974F, 0.2278F));

		PartDefinition cube_r217 = rightFace.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(5, 78).mirror().addBox(0.0F, 0.0F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-1.2113F, 8.1393F, 35.6704F, -2.1425F, -1.1421F, 0.5334F));

		PartDefinition cube_r218 = rightFace.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(84, 104).mirror().addBox(-0.5F, -0.9F, -1.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false)
				.texOffs(104, 82).mirror().addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.8872F, 6.7302F, 32.8866F, 2.8885F, 0.0262F, 0.0F));

		PartDefinition cube_r219 = rightFace.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(0, 101).mirror().addBox(-0.5F, -0.9F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.9088F, 6.7595F, 32.0628F, 1.3614F, 0.0262F, 0.0F));

		PartDefinition cube_r220 = rightFace.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(69, 100).mirror().addBox(-0.5F, -1.9F, 0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.093F)).mirror(false)
				.texOffs(90, 39).mirror().addBox(-0.5F, -3.9F, -0.1F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.8629F, 9.0835F, 33.8169F, 0.925F, 0.0262F, 0.0F));

		PartDefinition cube_r221 = rightFace.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(41, 105).mirror().addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)).mirror(false), PartPose.offsetAndRotation(-0.8442F, 9.4467F, 34.5295F, -0.4712F, 0.0262F, 0.0F));

		PartDefinition cube_r222 = rightFace.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(5, 105).mirror().addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.8277F, 8.9542F, 35.1597F, -0.9076F, 0.0262F, 0.0F));

		PartDefinition cube_r223 = rightFace.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(27, 105).mirror().addBox(-0.5517F, -1.9282F, -0.6865F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.8233F, 8.5979F, 33.3532F, -1.6493F, 0.0262F, 0.0F));

		PartDefinition cube_r224 = rightFace.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(105, 4).mirror().addBox(-0.5517F, -0.7159F, -1.9184F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.8233F, 8.5979F, 33.3532F, -2.5831F, 0.0262F, 0.0F));

		PartDefinition cube_r225 = rightFace.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(0, 105).mirror().addBox(-0.6017F, 0.1894F, -1.0364F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false)
				.texOffs(94, 104).mirror().addBox(-0.3767F, 0.1894F, -1.0364F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)).mirror(false), PartPose.offsetAndRotation(-0.8233F, 8.5979F, 33.3532F, 2.6442F, 0.0262F, 0.0F));

		PartDefinition cube_r226 = rightFace.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(72, 79).mirror().addBox(-0.5517F, 0.8504F, -0.6258F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.8233F, 8.5979F, 33.3532F, 2.522F, 0.0262F, 0.0F));

		PartDefinition cube_r227 = rightFace.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(78, 67).mirror().addBox(-0.5F, -0.6149F, -1.5228F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-1.075F, 10.0508F, 32.5592F, -0.2574F, 0.0175F, 0.0F));

		PartDefinition cube_r228 = rightFace.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(108, 85).mirror().addBox(-0.5F, 0.3417F, 0.3359F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-1.075F, 10.0508F, 32.5592F, 0.5585F, 0.0175F, 0.0F));

		PartDefinition cube_r229 = rightFace.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(66, 108).mirror().addBox(-0.5F, 0.75F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false)
				.texOffs(61, 108).mirror().addBox(-0.5F, 0.45F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false)
				.texOffs(15, 104).mirror().addBox(-0.5F, -1.35F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false)
				.texOffs(108, 58).mirror().addBox(-0.5F, 0.05F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-1.075F, 10.0508F, 32.5592F, 1.213F, 0.0175F, 0.0F));

		PartDefinition cube_r230 = rightFace.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(95, 36).mirror().addBox(-0.5F, -0.65F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.9734F, 4.4421F, 29.3026F, 2.1096F, 0.0177F, 0.0548F));

		PartDefinition cube_r231 = rightFace.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(97, 24).mirror().addBox(0.3214F, -0.4861F, -0.1344F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.9758F, -15.2803F, 19.4829F, 1.8744F, 0.0319F, 0.0498F));

		PartDefinition cube_r232 = rightFace.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(97, 78).mirror().addBox(0.3214F, -0.5925F, -3.3107F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.9089F, -16.8416F, 19.1397F, 1.8569F, 0.0319F, 0.0498F));

		PartDefinition cube_r233 = rightFace.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(97, 44).mirror().addBox(0.3214F, -0.7008F, -4.8951F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.9089F, -16.8416F, 19.1397F, 1.8918F, 0.0319F, 0.0498F));

		PartDefinition cube_r234 = rightFace.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(72, 82).mirror().addBox(-0.0927F, -0.1514F, -2.8667F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.9089F, -6.5416F, 22.4397F, 2.0837F, 0.0247F, 0.0538F));

		PartDefinition cube_r235 = rightFace.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(82, 54).mirror().addBox(-0.0118F, -0.0543F, -2.7232F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.9089F, -8.7416F, 21.3397F, 1.9965F, 0.0293F, 0.0514F));

		PartDefinition cube_r236 = rightFace.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(71, 51).mirror().addBox(0.3214F, -0.9458F, -8.4625F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.9089F, -16.8416F, 19.1397F, 1.9442F, 0.0319F, 0.0498F));

		PartDefinition cube_r237 = rightFace.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(25, 34).mirror().addBox(-0.5F, -1.0F, -4.0F, 1.0F, 2.0F, 9.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.0525F, -8.8933F, 23.5566F, 2.202F, 0.1946F, 0.1503F));

		PartDefinition cube_r238 = rightFace.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(46, 34).mirror().addBox(0.3218F, -0.5561F, -8.5708F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.205F)).mirror(false), PartPose.offsetAndRotation(-0.9089F, -16.8416F, 19.1397F, 2.148F, 0.2136F, 0.1216F));

		PartDefinition cube_r239 = rightFace.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(56, 53).mirror().addBox(0.3218F, -0.3904F, -8.5257F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.9089F, -16.8416F, 19.1397F, 2.0258F, 0.2136F, 0.1216F));

		PartDefinition cube_r240 = rightFace.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(0, 57).mirror().addBox(0.3218F, -0.1799F, -8.4533F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.9089F, -16.8416F, 19.1397F, 1.9386F, 0.2136F, 0.1216F));

		PartDefinition cube_r241 = rightFace.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(87, 99).mirror().addBox(-0.5F, -1.2F, -0.875F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.6091F, -4.2033F, 24.3266F, -2.5976F, 0.1946F, 0.1503F));

		PartDefinition cube_r242 = rightFace.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(101, 32).mirror().addBox(-0.5F, -1.8F, -0.6F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.7029F, -1.9626F, 25.5576F, -2.728F, 0.2123F, 0.1095F));

		PartDefinition cube_r243 = rightFace.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(101, 12).mirror().addBox(-0.5F, -1.0F, -0.6F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.6305F, -2.7287F, 25.3391F, -2.8594F, 0.1946F, 0.1503F));

		PartDefinition cube_r244 = rightFace.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(101, 8).mirror().addBox(-0.5F, -1.0F, -1.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.6091F, -4.2033F, 24.3266F, -2.9903F, 0.1946F, 0.1503F));

		PartDefinition cube_r245 = rightFace.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(5, 87).mirror().addBox(-0.5F, -1.0F, -1.2F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.361F, -5.5815F, 24.5246F, 2.8565F, 0.1946F, 0.1503F));

		PartDefinition cube_r246 = rightFace.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(53, 86).mirror().addBox(-0.2307F, 0.4148F, -1.8693F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.9089F, -6.5416F, 22.4397F, 2.1148F, 0.1946F, 0.1503F));

		PartDefinition cube_r247 = rightFace.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(23, 77).mirror().addBox(-0.1719F, 0.4753F, -2.7275F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.9089F, -8.7416F, 21.3397F, 2.0266F, 0.207F, 0.1327F));

		PartDefinition cube_r248 = rightFace.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(82, 49).mirror().addBox(-0.0927F, -0.177F, -4.2674F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.9089F, -6.5416F, 22.4397F, 2.1011F, 0.0247F, 0.0538F));

		PartDefinition cube_r249 = rightFace.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(50, 103).mirror().addBox(-0.5F, -1.9319F, -0.6647F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(0.2284F, 6.1303F, 40.4022F, 2.291F, 0.0724F, -0.0288F));

		PartDefinition cube_r250 = rightFace.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(56, 108).mirror().addBox(-0.5F, -0.9219F, -0.3111F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(0.2284F, 6.1303F, 40.4022F, -0.062F, 0.1117F, 0.006F));

		PartDefinition cube_r251 = rightFace.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(51, 108).mirror().addBox(-0.5F, -0.4084F, -0.4829F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.2284F, 6.1303F, 40.4022F, 1.0725F, 0.1117F, 0.006F));

		PartDefinition cube_r252 = rightFace.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(103, 85).mirror().addBox(-0.5229F, 11.5067F, 0.0357F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(0.1202F, -6.5359F, 25.9841F, 0.9782F, 0.0973F, 0.1394F));

		PartDefinition cube_r253 = rightFace.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(17, 99).mirror().addBox(-0.2247F, 3.5357F, 1.3634F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(49, 95).mirror().addBox(-0.2247F, 2.5357F, 0.7634F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.1179F, 0.8285F, 37.1214F, 0.4546F, 0.0973F, 0.0521F));

		PartDefinition cube_r254 = rightFace.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(103, 89).mirror().addBox(-0.2247F, 1.1973F, 0.0507F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.1179F, 0.8285F, 37.1214F, 0.6989F, 0.0973F, 0.0521F));

		PartDefinition cube_r255 = rightFace.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(104, 24).mirror().addBox(-0.2247F, -0.327F, -0.1292F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.1179F, 0.8285F, 37.1214F, 0.8211F, 0.0973F, 0.0521F));

		PartDefinition cube_r256 = rightFace.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(0, 95).mirror().addBox(-0.5229F, 7.8977F, -1.4899F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(0.1202F, -6.5359F, 25.9841F, 1.1091F, 0.0973F, 0.1394F));

		PartDefinition cube_r257 = rightFace.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(96, 57).mirror().addBox(-0.5229F, 4.3564F, -1.0676F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(0.1202F, -6.5359F, 25.9841F, 1.0567F, 0.0973F, 0.1394F));

		PartDefinition cube_r258 = rightFace.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(40, 96).mirror().addBox(-0.5229F, 0.8114F, -0.7322F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(0.1202F, -6.5359F, 25.9841F, 0.9825F, 0.0973F, 0.1394F));

		PartDefinition cube_r259 = rightFace.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(103, 48).mirror().addBox(-0.5229F, -0.1479F, -0.4721F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false)
				.texOffs(0, 79).mirror().addBox(-0.5229F, -2.1479F, -0.1971F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(0.1202F, -6.5359F, 25.9841F, 0.8691F, 0.0973F, 0.1394F));

		PartDefinition cube_r260 = rightFace.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(22, 103).mirror().addBox(-0.5229F, -0.8165F, -0.9238F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(0.1202F, -6.5359F, 25.9841F, 1.1745F, 0.0973F, 0.1394F));

		PartDefinition cube_r261 = rightFace.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(81, 82).mirror().addBox(-0.0927F, 0.035F, -6.1292F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.9089F, -6.5416F, 22.4397F, 2.0488F, 0.0247F, 0.0538F));

		PartDefinition cube_r262 = rightFace.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(78, 72).mirror().addBox(-0.3948F, -1.6253F, -25.5063F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.0671F, -17.0912F, 18.0141F, 2.085F, 0.0422F, 0.0687F));

		PartDefinition cube_r263 = rightFace.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(60, 8).mirror().addBox(-0.5F, -0.55F, -0.25F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.8499F, 1.6572F, 27.479F, 2.0763F, 0.0422F, 0.0687F));

		PartDefinition cube_r264 = rightFace.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(78, 37).mirror().addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.9549F, 3.4477F, 27.907F, 2.0239F, 0.0422F, 0.0687F));

		PartDefinition cube_r265 = rightFace.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(0, 48).mirror().addBox(-0.4759F, -1.2209F, -23.8809F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.0671F, -17.0912F, 18.0141F, 2.0759F, 0.0393F, 0.0633F));

		PartDefinition cube_r266 = rightFace.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(26, 94).mirror().addBox(-0.5F, -0.425F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.0124F, 5.1983F, 29.5005F, 2.4111F, 0.0276F, 0.0467F));

		PartDefinition cube_r267 = rightFace.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(96, 89).mirror().addBox(-0.5F, -0.6F, -1.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.013F, 5.8315F, 30.5469F, 2.8031F, 0.0687F, 0.0322F));

		PartDefinition cube_r268 = rightFace.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(90, 24).mirror().addBox(-0.4251F, -5.2084F, -26.1996F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.0671F, -17.0912F, 18.0141F, 2.2361F, 0.0177F, 0.0548F));

		PartDefinition cube_r269 = rightFace.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(80, 61).mirror().addBox(-0.4251F, 1.1727F, -26.7138F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.0671F, -17.0912F, 18.0141F, 1.9743F, 0.0177F, 0.0548F));

		PartDefinition leftwing1 = chest1.addOrReplaceChild("leftwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(3.0888F, 2.7315F, 0.6375F, 0.6708F, -0.1466F, 0.1344F));

		PartDefinition cube_r270 = leftwing1.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(55, 105).addBox(-0.2F, -0.55F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(8.3285F, -0.0438F, -1.4292F, -1.0688F, 0.6512F, 0.3211F));

		PartDefinition cube_r271 = leftwing1.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(98, 63).addBox(0.0F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0072F, -0.5578F, -0.1883F, -1.1285F, 0.4644F, 0.209F));

		PartDefinition cube_r272 = leftwing1.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(98, 53).addBox(0.0F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(5.1463F, -0.8383F, 0.4889F, -1.1519F, 0.3454F, 0.1496F));

		PartDefinition cube_r273 = leftwing1.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(65, 40).addBox(-2.5F, -1.5F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(2.3435F, -0.5682F, -0.163F, -1.1611F, 0.2815F, 0.1201F));

		PartDefinition cube_r274 = leftwing1.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(106, 32).addBox(-0.375F, -0.375F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.3902F, -0.6549F, 0.0463F, -1.0409F, 0.7119F, 0.3655F));

		PartDefinition cube_r275 = leftwing1.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(105, 62).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7894F, -0.8445F, 0.5039F, -0.4815F, -1.1243F, -1.0457F));

		PartDefinition cube_r276 = leftwing1.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(97, 82).addBox(-1.0F, -1.1F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(2.1078F, -1.0862F, 1.0874F, 1.1772F, 0.0645F, 3.1148F));

		PartDefinition cube_r277 = leftwing1.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(73, 12).addBox(-0.7F, -0.7F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.746F, -0.6893F, 0.1293F, 1.0483F, 0.6968F, 2.7876F));

		PartDefinition cube_r278 = leftwing1.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(32, 106).addBox(0.0F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6412F, -0.2493F, -0.933F, -0.9005F, 0.9071F, 0.5582F));

		PartDefinition cube_r279 = leftwing1.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(106, 74).addBox(-1.1F, -2.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.1518F, 0.4374F, -2.5909F, -1.1532F, 0.3375F, 0.1459F));

		PartDefinition leftwing2 = leftwing1.addOrReplaceChild("leftwing2", CubeListBuilder.create().texOffs(0, 65).addBox(-1.3789F, -0.0386F, -0.1429F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5354F, 0.8372F, -1.7785F, -2.1741F, 0.1204F, -2.7992F));

		PartDefinition cube_r280 = leftwing2.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(37, 57).addBox(-0.5F, -7.5F, -0.5F, 1.0F, 12.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.1789F, 7.4614F, -0.4429F, 0.0F, 0.0F, 0.0175F));

		PartDefinition cube_r281 = leftwing2.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(105, 52).addBox(-0.5F, -1.4F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F))
				.texOffs(45, 101).addBox(-0.5F, -1.0F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.6153F, 9.9884F, -0.6215F, 0.0F, -1.5708F, 0.384F));

		PartDefinition cube_r282 = leftwing2.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(54, 98).addBox(-1.5824F, -3.2336F, -0.5694F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.4364F, 13.5119F, 0.461F, 0.0F, -1.5708F, 0.2531F));

		PartDefinition cube_r283 = leftwing2.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(74, 106).addBox(-1.5824F, -0.7179F, -0.5068F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.4364F, 13.5119F, 0.461F, 0.0F, -1.5708F, 0.3927F));

		PartDefinition leftwing3 = leftwing2.addOrReplaceChild("leftwing3", CubeListBuilder.create().texOffs(46, 53).addBox(-1.1096F, 0.6238F, 0.049F, 1.0F, 16.0F, 1.0F, new CubeDeformation(-0.11F))
				.texOffs(51, 53).addBox(-0.6096F, 0.6238F, 0.049F, 1.0F, 16.0F, 1.0F, new CubeDeformation(-0.115F)), PartPose.offsetAndRotation(-0.7749F, 12.8099F, -0.3463F, -0.0939F, 0.1043F, 0.6248F));

		PartDefinition cube_r284 = leftwing3.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(49, 91).addBox(-0.2F, -0.8F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(-0.6096F, 0.9238F, 0.549F, 0.0F, 0.0F, -0.48F));

		PartDefinition lefthand2 = leftwing3.addOrReplaceChild("lefthand2", CubeListBuilder.create().texOffs(54, 28).addBox(-1.0495F, -0.3636F, -0.0678F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3595F, 16.2568F, 0.2265F, -0.0387F, -0.4041F, -0.2906F));

		PartDefinition leftwing4 = leftwing3.addOrReplaceChild("leftwing4", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.2373F, 15.3065F, 1.0749F, 1.5596F, 0.1041F, -1.2359F));

		PartDefinition cube_r285 = leftwing4.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(0, 0).addBox(-0.425F, -0.55F, -9.5F, 1.0F, 1.0F, 18.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.3799F, -0.0164F, 8.846F, 0.0F, 0.0F, 0.6981F));

		PartDefinition leftwing5 = leftwing4.addOrReplaceChild("leftwing5", CubeListBuilder.create().texOffs(39, 0).addBox(-0.3057F, -0.7945F, -0.1036F, 1.0F, 1.0F, 9.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.6304F, 0.1112F, 17.265F, 0.2195F, -0.0369F, 0.6904F));

		PartDefinition leftwing6 = leftwing5.addOrReplaceChild("leftwing6", CubeListBuilder.create().texOffs(25, 46).addBox(-0.1991F, -0.8283F, -0.087F, 1.0F, 1.0F, 9.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.087F, 0.0615F, 8.7754F, 0.1931F, 0.083F, -0.0393F));

		PartDefinition leftwing7 = leftwing6.addOrReplaceChild("leftwing7", CubeListBuilder.create().texOffs(56, 61).addBox(-0.4028F, -0.8773F, -0.0998F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.1936F, 0.0491F, 8.7461F, 0.0869F, 0.0874F, -0.0038F));

		PartDefinition rightwing1 = chest1.addOrReplaceChild("rightwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.1603F, 2.7315F, 0.6375F, 0.7065F, 0.5365F, -0.1247F));

		PartDefinition cube_r286 = rightwing1.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(55, 105).mirror().addBox(-0.8F, -0.55F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-8.3285F, -0.0438F, -1.4292F, -1.0688F, -0.6512F, -0.3211F));

		PartDefinition cube_r287 = rightwing1.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(98, 63).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-7.0072F, -0.5578F, -0.1883F, -1.1285F, -0.4644F, -0.209F));

		PartDefinition cube_r288 = rightwing1.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(98, 53).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(-5.1463F, -0.8383F, 0.4889F, -1.1519F, -0.3454F, -0.1496F));

		PartDefinition cube_r289 = rightwing1.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(65, 40).mirror().addBox(-2.5F, -1.5F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)).mirror(false), PartPose.offsetAndRotation(-2.3435F, -0.5682F, -0.163F, -1.1611F, -0.2815F, -0.1201F));

		PartDefinition cube_r290 = rightwing1.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(106, 32).mirror().addBox(-0.625F, -0.375F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)).mirror(false), PartPose.offsetAndRotation(-0.3902F, -0.6549F, 0.0463F, -1.0409F, -0.7119F, -0.3655F));

		PartDefinition cube_r291 = rightwing1.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(105, 62).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.7894F, -0.8445F, 0.5039F, -0.4815F, 1.1243F, 1.0457F));

		PartDefinition cube_r292 = rightwing1.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(97, 82).mirror().addBox(-1.0F, -1.1F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-2.1078F, -1.0862F, 1.0874F, 1.1772F, -0.0645F, -3.1148F));

		PartDefinition cube_r293 = rightwing1.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(73, 12).mirror().addBox(-1.3F, -0.7F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.746F, -0.6893F, 0.1293F, 1.0483F, -0.6968F, -2.7876F));

		PartDefinition cube_r294 = rightwing1.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(32, 106).mirror().addBox(-1.0F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.6412F, -0.2493F, -0.933F, -0.9005F, -0.9071F, -0.5582F));

		PartDefinition cube_r295 = rightwing1.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(106, 74).mirror().addBox(0.1F, -2.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.008F)).mirror(false), PartPose.offsetAndRotation(0.1518F, 0.4374F, -2.5909F, -1.1532F, -0.3375F, -0.1459F));

		PartDefinition rightwing2 = rightwing1.addOrReplaceChild("rightwing2", CubeListBuilder.create().texOffs(0, 65).mirror().addBox(0.3789F, -0.0386F, -0.1429F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-7.5354F, 0.8372F, -1.7785F, -2.1339F, -0.1563F, 2.8242F));

		PartDefinition cube_r296 = rightwing2.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(37, 57).mirror().addBox(-0.5F, -7.5F, -0.5F, 1.0F, 12.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.1789F, 7.4614F, -0.4429F, 0.0F, 0.0F, -0.0175F));

		PartDefinition cube_r297 = rightwing2.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(105, 52).mirror().addBox(-0.5F, -1.4F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)).mirror(false)
				.texOffs(45, 101).mirror().addBox(-0.5F, -1.0F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.6153F, 9.9884F, -0.6215F, 0.0F, 1.5708F, -0.384F));

		PartDefinition cube_r298 = rightwing2.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(54, 98).mirror().addBox(0.5824F, -3.2336F, -0.5694F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.21F)).mirror(false), PartPose.offsetAndRotation(-0.4364F, 13.5119F, 0.461F, 0.0F, 1.5708F, -0.2531F));

		PartDefinition cube_r299 = rightwing2.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(74, 106).mirror().addBox(0.5824F, -0.7179F, -0.5068F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)).mirror(false), PartPose.offsetAndRotation(-0.4364F, 13.5119F, 0.461F, 0.0F, 1.5708F, -0.3927F));

		PartDefinition rightwing3 = rightwing2.addOrReplaceChild("rightwing3", CubeListBuilder.create().texOffs(46, 53).mirror().addBox(0.1096F, 0.6238F, 0.049F, 1.0F, 16.0F, 1.0F, new CubeDeformation(-0.11F)).mirror(false)
				.texOffs(51, 53).mirror().addBox(-0.3904F, 0.6238F, 0.049F, 1.0F, 16.0F, 1.0F, new CubeDeformation(-0.115F)).mirror(false), PartPose.offsetAndRotation(0.7749F, 12.8099F, -0.3463F, -0.1067F, -0.0911F, -0.494F));

		PartDefinition cube_r300 = rightwing3.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(49, 91).mirror().addBox(-1.8F, -0.8F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.095F)).mirror(false), PartPose.offsetAndRotation(0.6096F, 0.9238F, 0.549F, 0.0F, 0.0F, 0.48F));

		PartDefinition righthand2 = rightwing3.addOrReplaceChild("righthand2", CubeListBuilder.create().texOffs(54, 28).mirror().addBox(-0.9505F, -0.3636F, -0.0678F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.3595F, 16.2568F, 0.2265F, 0.0024F, 0.3892F, 0.2909F));

		PartDefinition rightwing4 = rightwing3.addOrReplaceChild("rightwing4", CubeListBuilder.create(), PartPose.offsetAndRotation(1.2373F, 15.3065F, 1.0749F, 1.1074F, -0.766F, 1.375F));

		PartDefinition cube_r301 = rightwing4.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-0.575F, -0.55F, -9.5F, 1.0F, 1.0F, 18.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.3799F, -0.0164F, 8.846F, 0.0F, 0.0F, -0.6981F));

		PartDefinition rightwing5 = rightwing4.addOrReplaceChild("rightwing5", CubeListBuilder.create().texOffs(39, 0).mirror().addBox(-0.6943F, -0.7945F, -0.1036F, 1.0F, 1.0F, 9.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.6304F, 0.1112F, 17.265F, 0.2195F, 0.0369F, -0.6904F));

		PartDefinition rightwing6 = rightwing5.addOrReplaceChild("rightwing6", CubeListBuilder.create().texOffs(25, 46).mirror().addBox(-0.8009F, -0.8283F, -0.087F, 1.0F, 1.0F, 9.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.087F, 0.0615F, 8.7754F, 0.1931F, -0.083F, 0.0393F));

		PartDefinition rightwing7 = rightwing6.addOrReplaceChild("rightwing7", CubeListBuilder.create().texOffs(56, 61).mirror().addBox(-0.5972F, -0.8773F, -0.0998F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.1936F, 0.0491F, 8.7461F, 0.0869F, -0.0874F, 0.0038F));

		PartDefinition body = chest1.addOrReplaceChild("body", CubeListBuilder.create().texOffs(29, 71).addBox(-0.5357F, -0.5081F, -0.0684F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3212F, 1.9887F, -0.1484F, 0.0F, 0.0F));

		PartDefinition cube_r302 = body.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(83, 34).addBox(-0.0357F, -0.5778F, 0.0256F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4157F, 2.8999F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r303 = body.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(42, 66).addBox(-0.0357F, -0.6656F, -0.5744F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4157F, 1.4999F, 0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r304 = body.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(10, 110).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.182F, -0.0091F, -0.2801F));

		PartDefinition cube_r305 = body.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(82, 59).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.1195F, 0.083F, -0.8173F));

		PartDefinition cube_r306 = body.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(5, 65).mirror().addBox(-5.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.062F, 0.1316F, -1.3418F));

		PartDefinition cube_r307 = body.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(89, 64).mirror().addBox(-5.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.089F, 0.1971F, -1.3885F));

		PartDefinition cube_r308 = body.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(96, 93).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.1757F, 0.1264F, -0.8625F));

		PartDefinition cube_r309 = body.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(91, 57).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.2522F, -0.0003F, -0.3315F));

		PartDefinition cube_r310 = body.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(91, 57).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.2522F, 0.0003F, 0.3315F));

		PartDefinition cube_r311 = body.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(96, 93).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.1757F, -0.1264F, 0.8625F));

		PartDefinition cube_r312 = body.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(89, 64).addBox(2.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.089F, -0.1971F, 1.3885F));

		PartDefinition cube_r313 = body.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(5, 65).addBox(2.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.062F, -0.1316F, 1.3418F));

		PartDefinition cube_r314 = body.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(82, 59).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.1195F, -0.083F, 0.8173F));

		PartDefinition cube_r315 = body.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(10, 110).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.182F, 0.0091F, 0.2801F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.1157F, 3.8999F, -0.1484F, 0.0F, 0.0F));

		PartDefinition cube_r316 = body2.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(110, 5).mirror().addBox(-3.2026F, -1.8494F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.1009F, 0.2661F, -1.4033F));

		PartDefinition cube_r317 = body2.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(20, 110).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.3179F, 0.0236F, -0.3483F));

		PartDefinition cube_r318 = body2.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(101, 60).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.221F, 0.1801F, -0.8732F));

		PartDefinition cube_r319 = body2.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(101, 60).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.221F, -0.1801F, 0.8732F));

		PartDefinition cube_r320 = body2.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(20, 110).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.3179F, -0.0236F, 0.3483F));

		PartDefinition cube_r321 = body2.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(110, 5).addBox(2.2026F, -1.8494F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.1009F, -0.2661F, 1.4033F));

		PartDefinition cube_r322 = body2.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(53, 83).addBox(-0.0357F, -0.3924F, -0.7182F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0024F, -0.2539F, 1.7496F, -0.0523F, 0.0012F, -0.0018F));

		PartDefinition cube_r323 = body2.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(80, 19).addBox(-0.5357F, 0.0076F, 0.0318F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.0872F, 0.0012F, -0.0018F));

		PartDefinition body3 = body2.addOrReplaceChild("body3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.2457F, 2.9524F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r324 = body3.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(80, 24).addBox(-0.0357F, -0.2924F, 0.0318F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(91, 85).addBox(-0.5357F, 0.0076F, 0.0318F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.0872F, 0.0012F, -0.0018F));

		PartDefinition cube_r325 = body3.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(65, 34).addBox(-1.5F, -1.8F, 0.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.0352F, 5.3677F, -0.1205F, 0.2618F, 0.0014F, -0.0017F));

		PartDefinition cube_r326 = body3.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(110, 16).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.1076F, 0.4127F, 0.4595F, 0.0666F, -0.4292F));

		PartDefinition cube_r327 = body3.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(103, 22).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.1076F, 0.4127F, 0.3256F, 0.2873F, -0.9362F));

		PartDefinition cube_r328 = body3.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(108, 91).mirror().addBox(-1.8322F, -0.5004F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0326F, 2.4127F, 0.2611F, 0.1727F, -1.1082F));

		PartDefinition cube_r329 = body3.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(109, 30).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0326F, 2.4127F, 0.3485F, -0.0025F, -0.59F));

		PartDefinition cube_r330 = body3.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(109, 30).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0326F, 2.4127F, 0.3485F, 0.0025F, 0.59F));

		PartDefinition cube_r331 = body3.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(108, 91).addBox(0.8322F, -0.5004F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0326F, 2.4127F, 0.2611F, -0.1727F, 1.1082F));

		PartDefinition cube_r332 = body3.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(103, 22).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.1076F, 0.4127F, 0.3256F, -0.2873F, 0.9362F));

		PartDefinition cube_r333 = body3.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(110, 16).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.1076F, 0.4127F, 0.4595F, -0.0666F, 0.4292F));

		PartDefinition body1 = body3.addOrReplaceChild("body1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.0819F, 2.0442F, -0.0407F, 0.0F, 0.0F));

		PartDefinition cube_r334 = body1.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(42, 87).addBox(0.0009F, -0.224F, -1.5734F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
				.texOffs(18, 67).addBox(0.0009F, -0.224F, -3.5734F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0366F, 0.0548F, 3.5255F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r335 = body1.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(109, 83).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2996F, 2.3858F, 0.2508F, 0.1423F, -0.5969F));

		PartDefinition cube_r336 = body1.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(110, 3).mirror().addBox(-0.9711F, 0.103F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.3996F, 4.3858F, 0.1885F, 0.0943F, -0.5834F));

		PartDefinition cube_r337 = body1.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(110, 3).addBox(-0.0289F, 0.103F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.3996F, 4.3858F, 0.1885F, -0.0943F, 0.5834F));

		PartDefinition cube_r338 = body1.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(109, 83).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2996F, 2.3858F, 0.2508F, -0.1423F, 0.5969F));

		PartDefinition cube_r339 = body1.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(54, 20).addBox(-0.5357F, -0.1F, -3.4F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0723F, 3.3588F, -0.0349F, 0.0F, 0.0F));

		PartDefinition tail1 = body1.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(56, 68).addBox(-0.5357F, -0.5778F, -0.0329F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.6441F, 5.9475F, -0.1859F, 0.0F, 0.0F));

		PartDefinition leftleg1 = body1.addOrReplaceChild("leftleg1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3615F, 2.0163F, 3.8243F, -0.578F, 0.0608F, -0.1137F));

		PartDefinition cube_r340 = leftleg1.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(30, 109).addBox(-0.5092F, -0.4225F, -0.002F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.2813F, 12.2315F, 3.0278F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r341 = leftleg1.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(106, 10).addBox(-0.4943F, 0.0473F, -0.5222F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F))
				.texOffs(106, 7).addBox(-0.4943F, -0.5527F, -0.5222F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2813F, 12.2315F, 3.0278F, 0.5382F, 0.0221F, 0.0015F));

		PartDefinition cube_r342 = leftleg1.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(79, 106).addBox(-0.5092F, -1.0576F, -0.5295F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.2813F, 12.2315F, 3.0278F, 0.4538F, 0.0F, 0.0F));

		PartDefinition cube_r343 = leftleg1.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(101, 66).addBox(-0.5F, -0.5F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2721F, -0.5497F, -0.1292F, 0.8901F, 0.0F, 0.0F));

		PartDefinition cube_r344 = leftleg1.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(91, 89).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.2721F, 8.1982F, 0.8134F, 0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r345 = leftleg1.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(101, 56).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.2721F, 6.2286F, 0.4661F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r346 = leftleg1.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(23, 83).addBox(-0.5F, -2.0F, -0.3F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.2721F, 2.2193F, 0.5914F, 0.0436F, 0.0F, 0.0F));

		PartDefinition leftleg2 = leftleg1.addOrReplaceChild("leftleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0509F, 12.9566F, 4.0471F, 0.9615F, 0.0609F, 0.2316F));

		PartDefinition cube_r347 = leftleg2.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(78, 27).addBox(-1.15F, -2.0F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(17, 48).addBox(-0.05F, -2.0F, -0.5F, 1.0F, 17.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0191F, 1.5921F, -0.1464F, 3.0543F, 0.0F, 3.1416F));

		PartDefinition leftfoot = leftleg2.addOrReplaceChild("leftfoot", CubeListBuilder.create().texOffs(39, 11).addBox(-1.0F, -0.5F, -7.0F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6229F, 17.0083F, 1.2781F, 0.0092F, -0.1307F, 0.0455F));

		PartDefinition leftlegwing2 = leftleg2.addOrReplaceChild("leftlegwing2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4691F, 0.0921F, 0.4536F, -0.0141F, 0.0F, 0.0F));

		PartDefinition leftlegwing1 = leftleg1.addOrReplaceChild("leftlegwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5279F, -0.2807F, 1.0914F, 0.1367F, 0.0F, 0.0F));

		PartDefinition rightleg1 = body1.addOrReplaceChild("rightleg1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.433F, 2.0163F, 3.8243F, -0.0544F, -0.0608F, 0.1137F));

		PartDefinition cube_r348 = rightleg1.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(30, 109).mirror().addBox(-0.4908F, -0.4225F, -0.002F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.2813F, 12.2315F, 3.0278F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r349 = rightleg1.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(106, 10).mirror().addBox(-0.5057F, 0.0473F, -0.5222F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false)
				.texOffs(106, 7).mirror().addBox(-0.5057F, -0.5527F, -0.5222F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2813F, 12.2315F, 3.0278F, 0.5382F, -0.0221F, -0.0015F));

		PartDefinition cube_r350 = rightleg1.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(79, 106).mirror().addBox(-0.4908F, -1.0576F, -0.5295F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.2813F, 12.2315F, 3.0278F, 0.4538F, 0.0F, 0.0F));

		PartDefinition cube_r351 = rightleg1.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(101, 66).mirror().addBox(-0.5F, -0.5F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2721F, -0.5497F, -0.1292F, 0.8901F, 0.0F, 0.0F));

		PartDefinition cube_r352 = rightleg1.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(91, 89).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-0.2721F, 8.1982F, 0.8134F, 0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r353 = rightleg1.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(101, 56).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-0.2721F, 6.2286F, 0.4661F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r354 = rightleg1.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(23, 83).mirror().addBox(-0.5F, -2.0F, -0.3F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-0.2721F, 2.2193F, 0.5914F, 0.0436F, 0.0F, 0.0F));

		PartDefinition rightleg2 = rightleg1.addOrReplaceChild("rightleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0509F, 12.9566F, 4.0471F, 0.9615F, -0.0609F, -0.2316F));

		PartDefinition cube_r355 = rightleg2.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(78, 27).mirror().addBox(0.15F, -2.0F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(17, 48).mirror().addBox(-0.95F, -2.0F, -0.5F, 1.0F, 17.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0191F, 1.5921F, -0.1464F, 3.0543F, 0.0F, -3.1416F));

		PartDefinition rightfoot = rightleg2.addOrReplaceChild("rightfoot", CubeListBuilder.create().texOffs(39, 11).mirror().addBox(-2.0F, -0.5F, -7.0F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.6229F, 17.0083F, 1.2781F, -0.5144F, 0.1307F, -0.0455F));

		PartDefinition rightlegwing2 = rightleg2.addOrReplaceChild("rightlegwing2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4691F, 0.0921F, 0.4536F, -0.0141F, 0.0F, 0.0F));

		PartDefinition rightlegwing1 = rightleg1.addOrReplaceChild("rightlegwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5279F, -0.2807F, 1.0914F, 0.1367F, 0.0F, 0.0F));

		PartDefinition bone2 = body1.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.4F, 0.8137F, 3.5157F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r356 = bone2.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(106, 13).addBox(-0.5F, -0.575F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, -1.1809F, 1.9928F, 2.7925F, 0.0F, 0.0F));

		PartDefinition cube_r357 = bone2.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(108, 88).addBox(-0.5F, -0.276F, -0.5153F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.0F, -0.9358F, 2.644F, 1.5272F, 0.0F, 0.0F));

		PartDefinition cube_r358 = bone2.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(109, 24).addBox(-0.5F, -0.523F, -0.1001F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -0.9358F, 2.644F, 2.8798F, 0.0F, 0.0F));

		PartDefinition cube_r359 = bone2.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(36, 102).addBox(-0.5F, -2.1695F, -0.0918F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, -0.9358F, 2.644F, 2.7053F, 0.0F, 0.0F));

		PartDefinition cube_r360 = bone2.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(101, 74).addBox(-0.5F, -2.1695F, -0.3918F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.0F, -0.9358F, 2.644F, 2.2253F, 0.0F, 0.0F));

		PartDefinition cube_r361 = bone2.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(89, 104).addBox(-0.5F, -0.475F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-1.0691F, 1.8976F, 2.0865F, -2.4348F, -0.3222F, 0.4341F));

		PartDefinition cube_r362 = bone2.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(19, 91).addBox(-0.8952F, -0.5051F, -0.0296F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.025F, 1.1003F, 1.3661F, -1.2567F, -0.3222F, 0.4341F));

		PartDefinition cube_r363 = bone2.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(99, 107).addBox(-0.8952F, -1.5986F, -0.7405F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F)), PartPose.offsetAndRotation(0.025F, 1.1003F, 1.3661F, -2.7403F, -0.3222F, 0.4341F));

		PartDefinition cube_r364 = bone2.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(74, 92).addBox(-0.8952F, -0.5233F, -1.9233F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.025F, 1.1003F, 1.3661F, 2.6703F, -0.3222F, 0.4341F));

		PartDefinition cube_r365 = bone2.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(107, 96).addBox(-0.8952F, -0.3689F, -0.896F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.025F, 1.1003F, 1.3661F, 2.4608F, -0.3222F, 0.4341F));

		PartDefinition cube_r366 = bone2.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(101, 70).addBox(-0.9886F, -0.7921F, -1.2523F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.5F, 0.6253F, 0.3661F, 2.1233F, -0.1932F, 0.2455F));

		PartDefinition cube_r367 = bone2.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(94, 107).addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r368 = bone2.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(107, 93).addBox(-0.4897F, -0.5759F, -0.705F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.1672F, 3.2672F, -1.4098F, 1.4495F, 0.3157F, -0.2307F));

		PartDefinition cube_r369 = bone2.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(89, 107).addBox(-0.4897F, -0.7744F, 0.0577F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.1672F, 3.2672F, -1.4098F, 2.8022F, 0.3157F, -0.2307F));

		PartDefinition cube_r370 = bone2.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(67, 92).addBox(-0.4897F, -0.3758F, -0.7828F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.1672F, 3.2672F, -1.4098F, -3.0621F, 0.3157F, -0.2307F));

		PartDefinition cube_r371 = bone2.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(42, 92).addBox(-0.4897F, -0.7189F, -1.6043F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.1672F, 3.2672F, -1.4098F, -2.5385F, 0.3157F, -0.2307F));

		PartDefinition cube_r372 = bone2.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(35, 92).addBox(-0.8804F, -0.7235F, 0.0139F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.1686F, 1.3632F, 0.5289F, -1.3325F, -0.1932F, 0.5073F));

		PartDefinition cube_r373 = bone2.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(90, 81).addBox(-0.5F, -0.95F, -0.825F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.093F))
				.texOffs(60, 90).addBox(-0.5F, -0.45F, -0.825F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-0.6463F, 1.9965F, 0.6158F, -1.9346F, -0.1932F, 0.5073F));

		PartDefinition cube_r374 = bone2.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(90, 45).addBox(-0.8804F, 0.0548F, 0.0039F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.1686F, 1.3632F, 0.5289F, -1.507F, -0.1932F, 0.5073F));

		PartDefinition cube_r375 = bone2.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(84, 107).addBox(-0.9F, -0.325F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)), PartPose.offsetAndRotation(0.4244F, 1.024F, -0.2161F, -0.6487F, -0.0304F, -0.0149F));

		PartDefinition cube_r376 = bone2.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(46, 107).addBox(-0.9F, -0.5F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.4244F, 1.024F, -0.2161F, -0.9977F, -0.0304F, -0.0149F));

		PartDefinition cube_r377 = bone2.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(107, 41).addBox(-0.9886F, 0.2024F, -0.0762F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.5F, 0.6253F, 0.3661F, -1.027F, -0.1932F, 0.2455F));

		PartDefinition cube_r378 = bone2.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(106, 65).addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.2847F, -0.2251F, -3.2536F, 1.5508F, -0.2606F, 0.0105F));

		PartDefinition cube_r379 = bone2.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(107, 38).addBox(-0.7327F, -0.6106F, -2.641F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.1047F, -0.2182F, 0.0F));

		PartDefinition cube_r380 = bone2.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(92, 28).addBox(-0.5F, -0.3003F, -1.2895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.4014F, -0.0873F, 0.0F));

		PartDefinition cube_r381 = bone2.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(5, 92).addBox(-0.5F, -0.7003F, -1.8895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.0524F, -0.0873F, 0.0F));

		PartDefinition cube_r382 = bone2.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(107, 35).addBox(-0.5F, -0.9329F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, 0.699F, -0.0957F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r383 = bone2.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(20, 107).addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r384 = bone2.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(10, 107).addBox(-0.9886F, -0.1148F, -0.5722F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.5F, 0.6253F, 0.3661F, 0.1162F, -0.1932F, 0.2455F));

		PartDefinition bone3 = body1.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.4715F, 0.8137F, 3.5157F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r385 = bone3.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(106, 13).mirror().addBox(-0.5F, -0.575F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, -1.1809F, 1.9928F, 2.7925F, 0.0F, 0.0F));

		PartDefinition cube_r386 = bone3.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(108, 88).mirror().addBox(-0.5F, -0.276F, -0.5153F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.9358F, 2.644F, 1.5272F, 0.0F, 0.0F));

		PartDefinition cube_r387 = bone3.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(109, 24).mirror().addBox(-0.5F, -0.523F, -0.1001F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.9358F, 2.644F, 2.8798F, 0.0F, 0.0F));

		PartDefinition cube_r388 = bone3.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(36, 102).mirror().addBox(-0.5F, -2.1695F, -0.0918F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.9358F, 2.644F, 2.7053F, 0.0F, 0.0F));

		PartDefinition cube_r389 = bone3.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(101, 74).mirror().addBox(-0.5F, -2.1695F, -0.3918F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.9358F, 2.644F, 2.2253F, 0.0F, 0.0F));

		PartDefinition cube_r390 = bone3.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(89, 104).mirror().addBox(-0.5F, -0.475F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(1.0691F, 1.8976F, 2.0865F, -2.4348F, 0.3222F, -0.4341F));

		PartDefinition cube_r391 = bone3.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(19, 91).mirror().addBox(-0.1048F, -0.5051F, -0.0296F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1003F, 1.3661F, -1.2567F, 0.3222F, -0.4341F));

		PartDefinition cube_r392 = bone3.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(99, 107).mirror().addBox(-0.1048F, -1.5986F, -0.7405F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1003F, 1.3661F, -2.7403F, 0.3222F, -0.4341F));

		PartDefinition cube_r393 = bone3.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(74, 92).mirror().addBox(-0.1048F, -0.5233F, -1.9233F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1003F, 1.3661F, 2.6703F, 0.3222F, -0.4341F));

		PartDefinition cube_r394 = bone3.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(107, 96).mirror().addBox(-0.1048F, -0.3689F, -0.896F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1003F, 1.3661F, 2.4608F, 0.3222F, -0.4341F));

		PartDefinition cube_r395 = bone3.addOrReplaceChild("cube_r395", CubeListBuilder.create().texOffs(101, 70).mirror().addBox(-0.0114F, -0.7921F, -1.2523F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6253F, 0.3661F, 2.1233F, 0.1932F, -0.2455F));

		PartDefinition cube_r396 = bone3.addOrReplaceChild("cube_r396", CubeListBuilder.create().texOffs(94, 107).mirror().addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r397 = bone3.addOrReplaceChild("cube_r397", CubeListBuilder.create().texOffs(107, 93).mirror().addBox(-0.5103F, -0.5759F, -0.705F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 3.2672F, -1.4098F, 1.4495F, -0.3157F, 0.2307F));

		PartDefinition cube_r398 = bone3.addOrReplaceChild("cube_r398", CubeListBuilder.create().texOffs(89, 107).mirror().addBox(-0.5103F, -0.7744F, 0.0577F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 3.2672F, -1.4098F, 2.8022F, -0.3157F, 0.2307F));

		PartDefinition cube_r399 = bone3.addOrReplaceChild("cube_r399", CubeListBuilder.create().texOffs(67, 92).mirror().addBox(-0.5103F, -0.3758F, -0.7828F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 3.2672F, -1.4098F, -3.0621F, -0.3157F, 0.2307F));

		PartDefinition cube_r400 = bone3.addOrReplaceChild("cube_r400", CubeListBuilder.create().texOffs(42, 92).mirror().addBox(-0.5103F, -0.7189F, -1.6043F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 3.2672F, -1.4098F, -2.5385F, -0.3157F, 0.2307F));

		PartDefinition cube_r401 = bone3.addOrReplaceChild("cube_r401", CubeListBuilder.create().texOffs(35, 92).mirror().addBox(-0.1196F, -0.7235F, 0.0139F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.1686F, 1.3632F, 0.5289F, -1.3325F, 0.1932F, -0.5073F));

		PartDefinition cube_r402 = bone3.addOrReplaceChild("cube_r402", CubeListBuilder.create().texOffs(90, 81).mirror().addBox(-0.5F, -0.95F, -0.825F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.093F)).mirror(false)
				.texOffs(60, 90).mirror().addBox(-0.5F, -0.45F, -0.825F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(0.6463F, 1.9965F, 0.6158F, -1.9346F, 0.1932F, -0.5073F));

		PartDefinition cube_r403 = bone3.addOrReplaceChild("cube_r403", CubeListBuilder.create().texOffs(90, 45).mirror().addBox(-0.1196F, 0.0548F, 0.0039F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.1686F, 1.3632F, 0.5289F, -1.507F, 0.1932F, -0.5073F));

		PartDefinition cube_r404 = bone3.addOrReplaceChild("cube_r404", CubeListBuilder.create().texOffs(84, 107).mirror().addBox(-0.1F, -0.325F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)).mirror(false), PartPose.offsetAndRotation(-0.4244F, 1.024F, -0.2161F, -0.6487F, 0.0304F, 0.0149F));

		PartDefinition cube_r405 = bone3.addOrReplaceChild("cube_r405", CubeListBuilder.create().texOffs(46, 107).mirror().addBox(-0.1F, -0.5F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.4244F, 1.024F, -0.2161F, -0.9977F, 0.0304F, 0.0149F));

		PartDefinition cube_r406 = bone3.addOrReplaceChild("cube_r406", CubeListBuilder.create().texOffs(107, 41).mirror().addBox(-0.0114F, 0.2024F, -0.0762F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6253F, 0.3661F, -1.027F, 0.1932F, -0.2455F));

		PartDefinition cube_r407 = bone3.addOrReplaceChild("cube_r407", CubeListBuilder.create().texOffs(106, 65).mirror().addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.2847F, -0.2251F, -3.2536F, 1.5508F, 0.2606F, -0.0105F));

		PartDefinition cube_r408 = bone3.addOrReplaceChild("cube_r408", CubeListBuilder.create().texOffs(107, 38).mirror().addBox(-0.2673F, -0.6106F, -2.641F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.1047F, 0.2182F, 0.0F));

		PartDefinition cube_r409 = bone3.addOrReplaceChild("cube_r409", CubeListBuilder.create().texOffs(92, 28).mirror().addBox(-0.5F, -0.3003F, -1.2895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.4014F, 0.0873F, 0.0F));

		PartDefinition cube_r410 = bone3.addOrReplaceChild("cube_r410", CubeListBuilder.create().texOffs(5, 92).mirror().addBox(-0.5F, -0.7003F, -1.8895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.0524F, 0.0873F, 0.0F));

		PartDefinition cube_r411 = bone3.addOrReplaceChild("cube_r411", CubeListBuilder.create().texOffs(107, 35).mirror().addBox(-0.5F, -0.9329F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.699F, -0.0957F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r412 = bone3.addOrReplaceChild("cube_r412", CubeListBuilder.create().texOffs(20, 107).mirror().addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r413 = bone3.addOrReplaceChild("cube_r413", CubeListBuilder.create().texOffs(10, 107).mirror().addBox(-0.0114F, -0.1148F, -0.5722F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6253F, 0.3661F, 0.1162F, 0.1932F, -0.2455F));

		PartDefinition bone = chest1.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(1.7781F, 0.7271F, 1.6524F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r414 = bone.addOrReplaceChild("cube_r414", CubeListBuilder.create().texOffs(18, 71).addBox(-0.5F, -0.775F, -1.775F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.5416F, 3.4431F, -0.6737F, 2.0002F, -0.1362F, 0.4506F));

		PartDefinition cube_r415 = bone.addOrReplaceChild("cube_r415", CubeListBuilder.create().texOffs(63, 96).addBox(-0.5067F, -0.4623F, -0.3202F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(0.6511F, 0.4484F, -0.7043F, 0.7633F, -0.0059F, -0.5175F));

		PartDefinition cube_r416 = bone.addOrReplaceChild("cube_r416", CubeListBuilder.create().texOffs(106, 71).addBox(-1.0562F, 3.1502F, 1.0815F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(0.6511F, -0.6516F, 0.1957F, 1.1295F, -0.0666F, -0.5188F));

		PartDefinition cube_r417 = bone.addOrReplaceChild("cube_r417", CubeListBuilder.create().texOffs(40, 71).addBox(-1.0562F, -0.5222F, -0.1169F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(0.6511F, -0.6516F, 0.1957F, -0.0049F, -0.0666F, -0.5188F));

		PartDefinition cube_r418 = bone.addOrReplaceChild("cube_r418", CubeListBuilder.create().texOffs(91, 4).addBox(-0.5F, -0.7F, -1.075F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(1.0893F, 1.4181F, -0.9979F, 1.2428F, 0.1714F, -0.4248F));

		PartDefinition cube_r419 = bone.addOrReplaceChild("cube_r419", CubeListBuilder.create().texOffs(91, 0).addBox(-0.5F, -1.05F, 0.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(1.3987F, 2.4689F, -1.8713F, 0.8501F, 0.1714F, -0.4248F));

		PartDefinition cube_r420 = bone.addOrReplaceChild("cube_r420", CubeListBuilder.create().texOffs(106, 55).addBox(-0.5F, 0.1F, -0.625F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(1.258F, 2.4098F, -2.4714F, 2.5692F, 0.1714F, -0.4248F));

		PartDefinition bone4 = chest1.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.8496F, 0.7271F, 1.6524F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r421 = bone4.addOrReplaceChild("cube_r421", CubeListBuilder.create().texOffs(18, 71).mirror().addBox(-0.5F, -0.775F, -1.775F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.5416F, 3.4431F, -0.6737F, 2.0002F, 0.1362F, -0.4506F));

		PartDefinition cube_r422 = bone4.addOrReplaceChild("cube_r422", CubeListBuilder.create().texOffs(63, 96).mirror().addBox(-0.4933F, -0.4623F, -0.3202F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)).mirror(false), PartPose.offsetAndRotation(-0.6511F, 0.4484F, -0.7043F, 0.7633F, 0.0059F, 0.5175F));

		PartDefinition cube_r423 = bone4.addOrReplaceChild("cube_r423", CubeListBuilder.create().texOffs(106, 71).mirror().addBox(0.0562F, 3.1502F, 1.0815F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(-0.6511F, -0.6516F, 0.1957F, 1.1295F, 0.0666F, 0.5188F));

		PartDefinition cube_r424 = bone4.addOrReplaceChild("cube_r424", CubeListBuilder.create().texOffs(40, 71).mirror().addBox(0.0562F, -0.5222F, -0.1169F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.095F)).mirror(false), PartPose.offsetAndRotation(-0.6511F, -0.6516F, 0.1957F, -0.0049F, 0.0666F, 0.5188F));

		PartDefinition cube_r425 = bone4.addOrReplaceChild("cube_r425", CubeListBuilder.create().texOffs(91, 4).mirror().addBox(-0.5F, -0.7F, -1.075F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-1.0893F, 1.4181F, -0.9979F, 1.2428F, -0.1714F, 0.4248F));

		PartDefinition cube_r426 = bone4.addOrReplaceChild("cube_r426", CubeListBuilder.create().texOffs(91, 0).mirror().addBox(-0.5F, -1.05F, 0.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(-1.3987F, 2.4689F, -1.8713F, 0.8501F, -0.1714F, 0.4248F));

		PartDefinition cube_r427 = bone4.addOrReplaceChild("cube_r427", CubeListBuilder.create().texOffs(106, 55).mirror().addBox(-0.5F, 0.1F, -0.625F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-1.258F, 2.4098F, -2.4714F, 2.5692F, -0.1714F, 0.4248F));

		return LayerDefinition.create(meshdefinition, 115, 115);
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