package fossils.fossils.client.blockentity.model.chaoyangopterus;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class ChaoyangopterusFossilModel extends SkullModelBase {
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

	public ChaoyangopterusFossilModel(ModelPart root) {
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

		PartDefinition cube_r1 = chest1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(100, 35).addBox(-1.0765F, -3.4435F, -0.1032F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, 1.4399F, 0.0F, 0.0F));

		PartDefinition cube_r2 = chest1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(20, 105).addBox(-1.0765F, -2.9124F, -1.9811F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, 0.829F, 0.0F, 0.0F));

		PartDefinition cube_r3 = chest1.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(30, 105).addBox(-1.0765F, 0.3736F, -2.7014F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -0.48F, 0.0F, 0.0F));

		PartDefinition cube_r4 = chest1.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(33, 101).addBox(-1.0765F, -2.7954F, -0.1438F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -1.693F, 0.0F, 0.0F));

		PartDefinition cube_r5 = chest1.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(48, 103).addBox(-1.0765F, -3.2876F, 0.1893F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -1.5621F, 0.0F, 0.0F));

		PartDefinition cube_r6 = chest1.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(85, 56).addBox(-1.0765F, -1.2231F, -1.1879F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -1.7366F, 0.0F, 0.0F));

		PartDefinition cube_r7 = chest1.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(0, 100).addBox(-1.0765F, -0.9744F, -2.2764F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r8 = chest1.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(26, 101).mirror().addBox(-4.2026F, -1.8495F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.1031F, 0.2132F, -1.5072F));

		PartDefinition cube_r9 = chest1.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(99, 44).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.1959F, 0.1334F, -0.9816F));

		PartDefinition cube_r10 = chest1.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(92, 46).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.273F, -0.0043F, -0.4532F));

		PartDefinition cube_r11 = chest1.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(10, 105).mirror().addBox(-0.167F, -1.3301F, -0.8651F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 6.1282F, 2.9671F, 0.173F, -0.28F, -1.1532F));

		PartDefinition cube_r12 = chest1.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(15, 105).mirror().addBox(-0.2404F, -0.0254F, -1.5771F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 6.1282F, 2.9671F, -0.7946F, -0.4418F, -1.2478F));

		PartDefinition cube_r13 = chest1.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(62, 94).mirror().addBox(-1.3284F, -0.7273F, -0.2135F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false)
				.texOffs(0, 96).mirror().addBox(-1.3284F, -0.7273F, 1.0865F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 6.1282F, 2.9671F, -0.1699F, 0.1073F, 0.5581F));

		PartDefinition cube_r14 = chest1.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(0, 96).addBox(0.3284F, -0.7273F, 1.0865F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F))
				.texOffs(62, 94).addBox(0.3284F, -0.7273F, -0.2135F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -0.1699F, -0.1073F, -0.5581F));

		PartDefinition cube_r15 = chest1.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(75, 79).addBox(-1.5765F, -0.9465F, -0.2135F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r16 = chest1.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(15, 105).addBox(-0.7596F, -0.0254F, -1.5771F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -0.7946F, 0.4418F, 1.2478F));

		PartDefinition cube_r17 = chest1.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(10, 105).addBox(-0.833F, -1.3301F, -0.8651F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, 0.173F, 0.28F, 1.1532F));

		PartDefinition cube_r18 = chest1.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(55, 94).addBox(-0.5332F, -0.9317F, -2.0723F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.5408F, 6.1282F, 2.9671F, -0.283F, 0.294F, -0.0841F));

		PartDefinition cube_r19 = chest1.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(54, 59).addBox(-0.0357F, -0.6F, -1.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1684F, 1.8969F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r20 = chest1.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(92, 46).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.273F, 0.0043F, 0.4532F));

		PartDefinition cube_r21 = chest1.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(99, 44).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.1959F, -0.1334F, 0.9816F));

		PartDefinition cube_r22 = chest1.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(26, 101).addBox(2.2026F, -1.8495F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.1031F, -0.2132F, 1.5072F));

		PartDefinition cube_r23 = chest1.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(7, 93).addBox(-0.5357F, -0.3123F, 0.6852F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.4212F, -0.7096F, 0.1047F, 0.0F, 0.0F));

		PartDefinition neck1 = chest1.addOrReplaceChild("neck1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.4982F, -0.0053F, 0.158F, 0.1659F, 0.0698F));

		PartDefinition cube_r24 = neck1.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(30, 41).addBox(-0.0357F, -0.5317F, 0.0483F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4136F, -0.9511F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r25 = neck1.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(94, 87).addBox(-0.5357F, -0.9F, -1.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4445F, -0.5867F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck5 = neck1.addOrReplaceChild("neck5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.4421F, -1.9435F, -0.4051F, 0.2415F, -0.1022F));

		PartDefinition cube_r26 = neck5.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(30, 44).addBox(-0.0357F, -0.7F, 1.4F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.777F, -2.4366F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r27 = neck5.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(41, 92).addBox(-0.5357F, -0.9F, -2.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.4F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck = neck5.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1335F, -1.7418F, -0.1727F, 0.0505F, 0.0354F));

		PartDefinition cube_r28 = neck.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(67, 22).addBox(-0.5357F, -0.8259F, -5.0016F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1044F, -0.0591F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r29 = neck.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(96, 30).addBox(-0.0357F, -0.9F, -1.9F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.3475F, -1.2722F, -0.1571F, 0.0F, 0.0F));

		PartDefinition neck2 = neck.addOrReplaceChild("neck2", CubeListBuilder.create().texOffs(74, 44).addBox(-0.5357F, -0.8178F, -3.9187F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.9631F, -4.991F, -0.3265F, 0.1379F, -0.0009F));

		PartDefinition cube_r30 = neck2.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(97, 46).addBox(0.0F, -0.5F, -0.6F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -1.3696F, -1.6769F, 0.0785F, 0.0F, 0.0F));

		PartDefinition neck3 = neck2.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.3446F, -3.8103F, 0.0632F, 0.1299F, -0.0467F));

		PartDefinition cube_r31 = neck3.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(12, 97).addBox(0.0F, -1.3F, -1.8F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -0.2966F, -1.3168F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r32 = neck3.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(0, 74).addBox(-0.5357F, -0.3F, -3.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -0.198F, -0.4517F, -0.0873F, 0.0F, 0.0F));

		PartDefinition neck4 = neck3.addOrReplaceChild("neck4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0432F, -0.8255F, -3.948F, 0.0927F, 0.1326F, 0.0382F));

		PartDefinition cube_r33 = neck4.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(7, 97).addBox(0.0F, -1.0F, -1.0F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -0.0768F, -2.1508F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r34 = neck4.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(35, 74).addBox(-0.5357F, -0.3F, -9.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.0F, 0.7967F, 5.5443F, -0.0873F, 0.0F, 0.0F));

		PartDefinition neck6 = neck4.addOrReplaceChild("neck6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.2716F, -3.8716F, 0.1719F, -0.0302F, 0.1719F));

		PartDefinition cube_r35 = neck6.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(30, 37).addBox(0.0F, -1.2F, -3.6F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -0.8486F, -0.6445F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r36 = neck6.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(46, 68).addBox(0.0F, -0.9F, -1.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, 0.0318F, -1.6063F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r37 = neck6.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(67, 29).addBox(-0.5357F, -0.3F, -10.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.0F, 0.6967F, 5.5443F, -0.0873F, 0.0F, 0.0F));

		PartDefinition head = neck6.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.1873F, -4.4477F, 2.105F, -0.0622F, 0.3909F));

		PartDefinition cube_r38 = head.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(34, 85).addBox(-0.5F, 0.6F, -1.6F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-1.0357F, 0.7102F, -3.8777F, -1.8937F, 0.0F, 0.0F));

		PartDefinition cube_r39 = head.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(60, 44).addBox(-1.0F, -0.5899F, -1.4475F, 3.0F, 2.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.5357F, 0.4054F, -2.4138F, -2.5656F, 0.0F, 0.0F));

		PartDefinition cube_r40 = head.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(89, 0).addBox(-1.0F, 0.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.5357F, 0.2946F, 0.0269F, 3.0631F, 0.0F, 0.0F));

		PartDefinition cube_r41 = head.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(0, 89).addBox(-1.0F, -0.3F, -1.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F))
				.texOffs(21, 46).addBox(-1.0F, -0.3F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5357F, -0.8408F, -0.0774F, 1.9286F, 0.0F, 0.0F));

		PartDefinition cube_r42 = head.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(80, 12).addBox(-0.5F, -0.625F, 0.725F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-1.0357F, 0.3831F, 0.0583F, 1.5795F, 0.0F, 0.0F));

		PartDefinition cube_r43 = head.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(17, 67).addBox(-1.0F, -0.125F, -2.8F, 3.0F, 3.0F, 3.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.5357F, 0.4396F, -2.6762F, -2.9583F, 0.0F, 0.0F));

		PartDefinition cube_r44 = head.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(18, 86).addBox(-1.0F, -0.0609F, -0.9885F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5357F, -2.5966F, 1.0963F, -0.9687F, 0.0F, 0.0F));

		PartDefinition cube_r45 = head.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(0, 80).addBox(-1.0F, -1.2609F, -0.9885F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.5357F, -2.6267F, 0.0769F, -0.2269F, 0.0F, 0.0F));

		PartDefinition cube_r46 = head.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(65, 0).addBox(-1.0F, -1.5F, -0.725F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.005F))
				.texOffs(53, 86).addBox(-1.0F, 0.0F, 1.7F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F))
				.texOffs(64, 79).addBox(-1.0F, 0.0F, 0.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5357F, -3.3198F, -3.655F, -1.6057F, 0.0F, 0.0F));

		PartDefinition cube_r47 = head.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(78, 7).addBox(-1.0F, -2.0F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.5357F, -3.8443F, -5.8286F, -1.3439F, 0.0F, 0.0F));

		PartDefinition cube_r48 = head.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(17, 59).addBox(-1.0F, -1.1765F, -5.1733F, 3.0F, 2.0F, 5.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.5357F, -2.6267F, 0.0769F, -0.3403F, 0.0F, 0.0F));

		PartDefinition cube_r49 = head.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(64, 73).addBox(-1.0F, 0.9307F, -2.0473F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.0357F, -2.6267F, 0.0769F, -1.3614F, 0.0F, 0.0F));

		PartDefinition cube_r50 = head.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(86, 36).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -0.863F, 5.0486F, -2.8013F, 0.0F, 0.0F));

		PartDefinition cube_r51 = head.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(89, 3).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.0357F, -3.4689F, 2.7718F, 3.002F, 0.0F, 0.0F));

		PartDefinition cube_r52 = head.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(88, 62).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.0357F, -3.5908F, 3.7644F, -3.0194F, 0.0F, 0.0F));

		PartDefinition cube_r53 = head.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(9, 88).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.0357F, 0.4753F, 3.5623F, -2.4086F, 0.0F, 0.0F));

		PartDefinition cube_r54 = head.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(21, 37).addBox(-0.5F, -2.2F, -2.1F, 1.0F, 5.0F, 3.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.0357F, -0.6391F, 1.6628F, -2.1468F, 0.0F, 0.0F));

		PartDefinition cube_r55 = head.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(0, 20).addBox(-0.5F, -0.6856F, -14.7996F, 1.0F, 1.0F, 15.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(-0.0357F, -14.5724F, -10.8522F, -1.1083F, 0.0F, 0.0F));

		PartDefinition cube_r56 = head.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(33, 35).addBox(-0.5F, -0.4856F, -10.7996F, 1.0F, 1.0F, 12.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(-0.0357F, -5.463F, -5.6264F, -1.069F, 0.0F, 0.0F));

		PartDefinition cube_r57 = head.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(106, 55).addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -6.8409F, 4.2079F, 2.1642F, 0.0F, 0.0F));

		PartDefinition cube_r58 = head.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(85, 106).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -0.5689F, 5.6371F, 0.6807F, 0.0F, 0.0F));

		PartDefinition cube_r59 = head.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(96, 24).addBox(-0.5F, -0.45F, -0.85F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -4.0373F, 5.4938F, 0.2443F, 0.0F, 0.0F));

		PartDefinition cube_r60 = head.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(106, 82).addBox(-0.5F, -0.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -4.9828F, 5.1682F, 0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r61 = head.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(80, 106).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -5.6341F, 4.9117F, -1.1956F, 0.0F, 0.0F));

		PartDefinition cube_r62 = head.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(55, 106).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -6.2605F, 4.5993F, -2.6791F, 0.0F, 0.0F));

		PartDefinition cube_r63 = head.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(50, 106).addBox(-0.5F, -0.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -7.3849F, 3.7674F, 0.6807F, 0.0F, 0.0F));

		PartDefinition cube_r64 = head.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(45, 106).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -7.8884F, 3.2811F, -0.8029F, 0.0F, 0.0F));

		PartDefinition cube_r65 = head.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(106, 42).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -8.3702F, 2.7733F, -2.33F, 0.0F, 0.0F));

		PartDefinition cube_r66 = head.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(40, 106).addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -8.806F, 2.2255F, 2.4696F, 0.0F, 0.0F));

		PartDefinition cube_r67 = head.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(106, 27).addBox(-0.5F, -0.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -9.2175F, 1.6592F, 0.9425F, 0.0F, 0.0F));

		PartDefinition cube_r68 = head.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(55, 98).addBox(-0.5F, -0.15F, -0.85F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -10.688F, -0.6052F, 0.9948F, 0.0F, 0.0F));

		PartDefinition cube_r69 = head.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(16, 90).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -12.585F, -4.962F, 1.0123F, 0.0F, 0.0F));

		PartDefinition cube_r70 = head.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(50, 98).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -14.3024F, -7.0454F, 0.8814F, 0.0F, 0.0F));

		PartDefinition cube_r71 = head.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(45, 98).addBox(-0.5F, -0.1097F, -0.2199F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -16.3542F, -8.8631F, 0.7505F, 0.0F, 0.0F));

		PartDefinition cube_r72 = head.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(89, 84).addBox(-0.5F, -0.1097F, -0.2199F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -19.9546F, -11.8842F, 0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r73 = head.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(22, 74).addBox(-0.5F, -0.3097F, -0.62F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.1497F)), PartPose.offsetAndRotation(-0.0357F, -27.8754F, -17.1445F, 0.6283F, 0.0F, 0.0F));

		PartDefinition cube_r74 = head.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(60, 98).addBox(-0.5F, -2.8337F, -0.1144F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(-0.0357F, -30.1138F, -17.8296F, -2.6965F, 0.0F, 0.0F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0018F, -1.1346F, -5.7895F, -1.4695F, -0.0006F, -0.0013F));

		PartDefinition cube_r75 = jaw.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(79, 94).mirror().addBox(-0.0748F, 0.4419F, -1.1088F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(94, 83).mirror().addBox(-0.0748F, 1.1419F, -1.1088F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.4819F, 0.7918F, -3.1915F, 1.7028F, -0.0289F, -0.0046F));

		PartDefinition cube_r76 = jaw.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(101, 28).mirror().addBox(-0.6227F, -1.7259F, -0.2628F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.9402F, 1.6528F, -2.8324F, 0.2716F, -0.0071F, -0.0046F));

		PartDefinition cube_r77 = jaw.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(89, 26).mirror().addBox(-0.6343F, -1.7128F, -1.833F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.9402F, 1.6528F, -2.8324F, 0.215F, -0.042F, -0.0046F));

		PartDefinition cube_r78 = jaw.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(53, 81).mirror().addBox(-0.6191F, -1.048F, -5.6656F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.156F)).mirror(false), PartPose.offsetAndRotation(-0.0643F, 9.3568F, -23.7883F, 0.2105F, -0.0106F, -0.0095F));

		PartDefinition cube_r79 = jaw.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(98, 11).mirror().addBox(-0.5F, -0.15F, -0.15F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-1.1378F, 1.5806F, -0.4155F, 1.9908F, -0.0291F, -0.0021F));

		PartDefinition cube_r80 = jaw.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(40, 96).mirror().addBox(-0.077F, -2.7467F, 0.395F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-1.4819F, 0.7918F, -3.1915F, -1.4039F, -0.0291F, -0.0021F));

		PartDefinition cube_r81 = jaw.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(46, 78).mirror().addBox(-0.6387F, -1.1211F, -1.3466F, 1.0F, 6.0F, 2.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9402F, 1.6528F, -2.8324F, -1.2293F, -0.0422F, -0.0021F));

		PartDefinition cube_r82 = jaw.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(57, 90).mirror().addBox(-0.1515F, -0.3968F, 0.4565F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6612F, 2.6847F, -2.0645F, 0.2354F, -0.0525F, -0.0042F));

		PartDefinition cube_r83 = jaw.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(80, 0).mirror().addBox(-0.0782F, -0.4497F, -3.465F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6612F, 2.6847F, -2.0645F, 0.1355F, -0.2052F, -0.0415F));

		PartDefinition cube_r84 = jaw.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(86, 95).mirror().addBox(-0.5F, -0.85F, -2.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(35, 105).mirror().addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-1.1151F, -0.2037F, -1.3278F, 2.9682F, -0.0289F, -0.0046F));

		PartDefinition cube_r85 = jaw.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(95, 91).mirror().addBox(-0.5F, 0.3F, -0.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.202F, 0.6776F, 1.816F, -2.5296F, -0.0289F, -0.0046F));

		PartDefinition cube_r86 = jaw.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(106, 24).mirror().addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.1912F, -0.3499F, 1.2784F, -1.5697F, -0.0289F, -0.0046F));

		PartDefinition cube_r87 = jaw.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(93, 95).mirror().addBox(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.139F)).mirror(false), PartPose.offsetAndRotation(-1.1147F, 0.891F, -1.1643F, -2.835F, -0.0289F, -0.0046F));

		PartDefinition cube_r88 = jaw.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(27, 89).mirror().addBox(-0.6343F, -1.9861F, -3.24F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.9402F, 1.6528F, -2.8324F, 0.3895F, -0.042F, -0.0046F));

		PartDefinition cube_r89 = jaw.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(65, 7).mirror().addBox(-0.6343F, -2.0937F, -7.8749F, 1.0F, 2.0F, 5.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.9402F, 1.6528F, -2.8324F, 0.4244F, -0.042F, -0.0046F));

		PartDefinition cube_r90 = jaw.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(27, 82).mirror().addBox(-0.6387F, 3.6596F, -1.6845F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9402F, 1.6528F, -2.8324F, -1.1421F, -0.0422F, -0.0021F));

		PartDefinition cube_r91 = jaw.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(62, 84).mirror().addBox(-0.6191F, -1.2926F, -2.9377F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.156F)).mirror(false), PartPose.offsetAndRotation(-0.0643F, 9.3568F, -23.7883F, 0.2977F, -0.0106F, -0.0095F));

		PartDefinition cube_r92 = jaw.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(74, 50).mirror().addBox(-0.678F, -0.8602F, -22.5622F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.156F)).mirror(false), PartPose.offsetAndRotation(-0.9402F, 1.6528F, -2.8324F, 0.3329F, -0.0411F, -0.0095F));

		PartDefinition cube_r93 = jaw.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(33, 20).mirror().addBox(-0.678F, -1.8395F, -18.836F, 1.0F, 1.0F, 13.0F, new CubeDeformation(-0.156F)).mirror(false), PartPose.offsetAndRotation(-0.9402F, 1.6528F, -2.8324F, 0.3853F, -0.0411F, -0.0095F));

		PartDefinition cube_r94 = jaw.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(85, 42).mirror().addBox(-0.6387F, 6.4478F, -3.1828F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9402F, 1.6528F, -2.8324F, -0.9326F, -0.0422F, -0.0021F));

		PartDefinition cube_r95 = jaw.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(89, 31).mirror().addBox(-0.6387F, -0.3427F, -11.1421F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9402F, 1.6528F, -2.8324F, 0.3327F, -0.0422F, -0.0021F));

		PartDefinition cube_r96 = jaw.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(74, 89).mirror().addBox(-0.6387F, -12.8671F, -1.6823F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9402F, 1.6528F, -2.8324F, 1.9035F, -0.0422F, -0.0021F));

		PartDefinition cube_r97 = jaw.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(57, 58).mirror().addBox(-0.6387F, 0.1414F, 7.4596F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(-0.9402F, 1.6528F, -2.8324F, -2.7652F, -0.0422F, -0.0021F));

		PartDefinition cube_r98 = jaw.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(11, 80).mirror().addBox(-0.6387F, 14.0787F, 0.6084F, 1.0F, 5.0F, 2.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9402F, 1.6528F, -2.8324F, -1.3079F, -0.0422F, -0.0021F));

		PartDefinition cube_r99 = jaw.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(69, 96).mirror().addBox(-0.6387F, 18.561F, 2.9245F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9402F, 1.6528F, -2.8324F, -1.3777F, -0.0422F, -0.0021F));

		PartDefinition cube_r100 = jaw.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(86, 71).mirror().addBox(-0.6136F, -0.8165F, -0.6573F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.0643F, 9.3568F, -23.7883F, -1.4476F, -0.0117F, -0.0021F));

		PartDefinition cube_r101 = jaw.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(21, 96).mirror().addBox(-0.6387F, 18.6651F, 1.4468F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(-0.9402F, 1.6528F, -2.8324F, -1.3341F, -0.0422F, -0.0021F));

		PartDefinition cube_r102 = jaw.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(81, 89).mirror().addBox(-0.6387F, -2.2594F, 12.4631F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9402F, 1.6528F, -2.8324F, -2.8525F, -0.0422F, -0.0021F));

		PartDefinition cube_r103 = jaw.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(80, 0).addBox(0.0782F, -0.4497F, -3.465F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5934F, 2.6847F, -2.0645F, 0.1355F, 0.2052F, 0.0415F));

		PartDefinition cube_r104 = jaw.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(57, 90).addBox(0.1515F, -0.3968F, 0.4565F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5934F, 2.6847F, -2.0645F, 0.2354F, 0.0525F, 0.0042F));

		PartDefinition cube_r105 = jaw.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(86, 71).addBox(-0.3864F, -0.8165F, -0.6573F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(-0.0036F, 9.3568F, -23.7883F, -1.4476F, 0.0117F, 0.0021F));

		PartDefinition cube_r106 = jaw.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(21, 96).addBox(-0.3613F, 18.6651F, 1.4468F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(0.8724F, 1.6528F, -2.8324F, -1.3341F, 0.0422F, 0.0021F));

		PartDefinition cube_r107 = jaw.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(69, 96).addBox(-0.3613F, 18.561F, 2.9245F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.8724F, 1.6528F, -2.8324F, -1.3777F, 0.0422F, 0.0021F));

		PartDefinition cube_r108 = jaw.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(11, 80).addBox(-0.3613F, 14.0787F, 0.6084F, 1.0F, 5.0F, 2.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.8724F, 1.6528F, -2.8324F, -1.3079F, 0.0422F, 0.0021F));

		PartDefinition cube_r109 = jaw.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(81, 89).addBox(-0.3613F, -2.2594F, 12.4631F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.8724F, 1.6528F, -2.8324F, -2.8525F, 0.0422F, 0.0021F));

		PartDefinition cube_r110 = jaw.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(57, 58).addBox(-0.3613F, 0.1414F, 7.4596F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(0.8724F, 1.6528F, -2.8324F, -2.7652F, 0.0422F, 0.0021F));

		PartDefinition cube_r111 = jaw.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(74, 89).addBox(-0.3613F, -12.8671F, -1.6823F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.8724F, 1.6528F, -2.8324F, 1.9035F, 0.0422F, 0.0021F));

		PartDefinition cube_r112 = jaw.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(89, 31).addBox(-0.3613F, -0.3427F, -11.1421F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.8724F, 1.6528F, -2.8324F, 0.3327F, 0.0422F, 0.0021F));

		PartDefinition cube_r113 = jaw.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(85, 42).addBox(-0.3613F, 6.4478F, -3.1828F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.8724F, 1.6528F, -2.8324F, -0.9326F, 0.0422F, 0.0021F));

		PartDefinition cube_r114 = jaw.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(27, 82).addBox(-0.3613F, 3.6596F, -1.6845F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.8724F, 1.6528F, -2.8324F, -1.1421F, 0.0422F, 0.0021F));

		PartDefinition cube_r115 = jaw.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(46, 78).addBox(-0.3613F, -1.1211F, -1.3466F, 1.0F, 6.0F, 2.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.8724F, 1.6528F, -2.8324F, -1.2293F, 0.0422F, 0.0021F));

		PartDefinition cube_r116 = jaw.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(40, 96).addBox(-0.923F, -2.7467F, 0.395F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(1.4141F, 0.7918F, -3.1915F, -1.4039F, 0.0291F, 0.0021F));

		PartDefinition cube_r117 = jaw.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(98, 11).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.07F, 1.5806F, -0.4155F, 1.9908F, 0.0291F, 0.0021F));

		PartDefinition cube_r118 = jaw.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(33, 20).addBox(-0.322F, -1.8395F, -18.836F, 1.0F, 1.0F, 13.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(0.8724F, 1.6528F, -2.8324F, 0.3853F, 0.0411F, 0.0095F));

		PartDefinition cube_r119 = jaw.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(74, 50).addBox(-0.322F, -0.8602F, -22.5622F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(0.8724F, 1.6528F, -2.8324F, 0.3329F, 0.0411F, 0.0095F));

		PartDefinition cube_r120 = jaw.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(62, 84).addBox(-0.3809F, -1.2926F, -2.9377F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(-0.0036F, 9.3568F, -23.7883F, 0.2977F, 0.0106F, 0.0095F));

		PartDefinition cube_r121 = jaw.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(53, 81).addBox(-0.3809F, -1.048F, -5.6656F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(-0.0036F, 9.3568F, -23.7883F, 0.2105F, 0.0106F, 0.0095F));

		PartDefinition cube_r122 = jaw.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(106, 24).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.1233F, -0.3499F, 1.2784F, -1.5697F, 0.0289F, 0.0046F));

		PartDefinition cube_r123 = jaw.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(95, 91).addBox(-0.5F, 0.3F, -0.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.1341F, 0.6776F, 1.816F, -2.5296F, 0.0289F, 0.0046F));

		PartDefinition cube_r124 = jaw.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(93, 95).addBox(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.139F)), PartPose.offsetAndRotation(1.0469F, 0.891F, -1.1643F, -2.835F, 0.0289F, 0.0046F));

		PartDefinition cube_r125 = jaw.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(35, 105).addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F))
				.texOffs(86, 95).addBox(-0.5F, -0.85F, -2.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.0472F, -0.2037F, -1.3278F, 2.9682F, 0.0289F, 0.0046F));

		PartDefinition cube_r126 = jaw.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(94, 83).addBox(-0.9252F, 1.1419F, -1.1088F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F))
				.texOffs(79, 94).addBox(-0.9252F, 0.4419F, -1.1088F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.4141F, 0.7918F, -3.1915F, 1.7028F, 0.0289F, 0.0046F));

		PartDefinition cube_r127 = jaw.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(65, 7).addBox(-0.3657F, -2.0937F, -7.8749F, 1.0F, 2.0F, 5.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.8724F, 1.6528F, -2.8324F, 0.4244F, 0.042F, 0.0046F));

		PartDefinition cube_r128 = jaw.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(27, 89).addBox(-0.3657F, -1.9861F, -3.24F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.8724F, 1.6528F, -2.8324F, 0.3895F, 0.042F, 0.0046F));

		PartDefinition cube_r129 = jaw.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(89, 26).addBox(-0.3657F, -1.7128F, -1.833F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.8724F, 1.6528F, -2.8324F, 0.215F, 0.042F, 0.0046F));

		PartDefinition cube_r130 = jaw.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(101, 28).addBox(-0.3773F, -1.7259F, -0.2628F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.8724F, 1.6528F, -2.8324F, 0.2716F, 0.0071F, 0.0046F));

		PartDefinition leftFace = head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3693F, -10.615F, -35.8902F, 0.0F, 0.0175F, 0.0F));

		PartDefinition cube_r131 = leftFace.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(98, 0).addBox(-2.0F, -1.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(1.1932F, 10.091F, 36.7051F, 2.0717F, 0.7536F, 0.365F));

		PartDefinition cube_r132 = leftFace.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(99, 40).addBox(-1.0F, -2.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1861F, 7.4878F, 37.1065F, -1.7786F, -0.4886F, 0.0954F));

		PartDefinition cube_r133 = leftFace.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(5, 102).addBox(-0.5F, -0.9F, -1.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F))
				.texOffs(99, 101).addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.8872F, 6.7302F, 32.8866F, 2.8885F, -0.0262F, 0.0F));

		PartDefinition cube_r134 = leftFace.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(98, 70).addBox(-0.5F, -0.9F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.9088F, 6.7595F, 32.0628F, 1.3614F, -0.0262F, 0.0F));

		PartDefinition cube_r135 = leftFace.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(98, 74).addBox(-0.5F, -1.9F, 0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.093F))
				.texOffs(21, 90).addBox(-0.5F, -3.9F, -0.1F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.8629F, 9.0835F, 33.817F, 0.925F, -0.0262F, 0.0F));

		PartDefinition cube_r136 = leftFace.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(102, 60).addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)), PartPose.offsetAndRotation(0.8442F, 9.4467F, 34.5295F, -0.4712F, -0.0262F, 0.0F));

		PartDefinition cube_r137 = leftFace.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(102, 49).addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.8277F, 8.9542F, 35.1597F, -0.9076F, -0.0262F, 0.0F));

		PartDefinition cube_r138 = leftFace.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(102, 52).addBox(-0.4483F, -1.9282F, -0.6865F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.8233F, 8.5979F, 33.3532F, -1.6493F, -0.0262F, 0.0F));

		PartDefinition cube_r139 = leftFace.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(102, 46).addBox(-0.4483F, -0.716F, -1.9184F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.8233F, 8.5979F, 33.3532F, -2.5831F, -0.0262F, 0.0F));

		PartDefinition cube_r140 = leftFace.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(20, 102).addBox(-0.3983F, 0.1894F, -1.0364F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F))
				.texOffs(10, 102).addBox(-0.6233F, 0.1894F, -1.0364F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.8233F, 8.5979F, 33.3532F, 2.6442F, -0.0262F, 0.0F));

		PartDefinition cube_r141 = leftFace.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(101, 86).addBox(-0.4483F, 0.8504F, -0.6258F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.8233F, 8.5979F, 33.3532F, 2.522F, -0.0262F, 0.0F));

		PartDefinition cube_r142 = leftFace.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(35, 80).addBox(-0.5F, -0.6149F, -1.5228F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(1.075F, 10.0508F, 32.5592F, -0.2574F, -0.0175F, 0.0F));

		PartDefinition cube_r143 = leftFace.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(105, 79).addBox(-0.5F, 0.3417F, 0.3359F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(1.075F, 10.0508F, 32.5592F, 0.5585F, -0.0175F, 0.0F));

		PartDefinition cube_r144 = leftFace.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(105, 76).addBox(-0.5F, 0.75F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F))
				.texOffs(75, 105).addBox(-0.5F, 0.45F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F))
				.texOffs(38, 101).addBox(-0.5F, -1.35F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.298F))
				.texOffs(63, 105).addBox(-0.5F, 0.05F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(1.075F, 10.0508F, 32.5592F, 1.213F, -0.0175F, 0.0F));

		PartDefinition cube_r145 = leftFace.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(92, 56).addBox(-0.5748F, -8.1059F, -24.1101F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.0671F, -17.0912F, 18.4891F, 2.3714F, -0.0177F, -0.0548F));

		PartDefinition cube_r146 = leftFace.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(91, 12).addBox(-0.4455F, -0.2745F, -1.1668F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.0671F, -17.0912F, 18.4891F, 1.883F, -0.027F, -0.0527F));

		PartDefinition cube_r147 = leftFace.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(96, 7).addBox(-0.4455F, -0.3418F, -2.7592F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.0671F, -17.0912F, 18.4891F, 1.9528F, -0.027F, -0.0527F));

		PartDefinition cube_r148 = leftFace.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(95, 60).addBox(-0.4455F, -0.431F, -4.3527F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.0671F, -17.0912F, 18.4891F, 1.9877F, -0.027F, -0.0527F));

		PartDefinition cube_r149 = leftFace.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(21, 49).addBox(-0.4455F, -0.648F, -11.935F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.0671F, -17.0912F, 18.4891F, 2.0401F, -0.027F, -0.0527F));

		PartDefinition cube_r150 = leftFace.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(40, 49).addBox(-0.5F, -1.0F, -2.5F, 1.0F, 2.0F, 7.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.122F, -6.3904F, 26.1105F, 2.2889F, -0.201F, -0.1416F));

		PartDefinition cube_r151 = leftFace.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(0, 48).addBox(-0.8309F, -0.7647F, -0.2073F, 1.0F, 1.0F, 9.0F, new CubeDeformation(-0.205F)), PartPose.offsetAndRotation(0.3621F, -10.1403F, 24.0031F, 2.2104F, -0.201F, -0.1416F));

		PartDefinition cube_r152 = leftFace.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(0, 59).addBox(-0.8309F, -0.8147F, -0.2073F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.4833F, -9.8926F, 23.5861F, 2.1231F, -0.201F, -0.1416F));

		PartDefinition cube_r153 = leftFace.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(57, 49).addBox(-0.8309F, -0.2147F, -0.1074F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.775F, -9.3003F, 22.579F, 2.0358F, -0.201F, -0.1416F));

		PartDefinition cube_r154 = leftFace.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(34, 59).addBox(-0.8309F, -0.2147F, -1.1073F, 1.0F, 2.0F, 6.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.9089F, -5.2416F, 24.7397F, 2.0707F, -0.201F, -0.1416F));

		PartDefinition cube_r155 = leftFace.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(80, 84).addBox(-0.4455F, -0.8528F, -14.5253F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0671F, -17.0912F, 18.4891F, 2.0575F, -0.027F, -0.0527F));

		PartDefinition cube_r156 = leftFace.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(105, 34).addBox(-0.5F, -0.9319F, -0.6647F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.2784F, 6.6303F, 40.4272F, 2.2416F, -0.1146F, -0.0524F));

		PartDefinition cube_r157 = leftFace.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(106, 15).addBox(-0.5F, -0.9219F, -0.3111F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.2784F, 6.6303F, 40.4272F, -0.1146F, -0.1146F, -0.0524F));

		PartDefinition cube_r158 = leftFace.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(105, 95).addBox(-0.5F, -0.4084F, -0.4829F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.2784F, 6.6303F, 40.4272F, 1.0199F, -0.1146F, -0.0524F));

		PartDefinition cube_r159 = leftFace.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(30, 68).addBox(-0.6684F, 0.7642F, -0.1582F, 1.0F, 12.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.3759F, -4.2385F, 27.2111F, 1.0199F, -0.1146F, -0.1397F));

		PartDefinition cube_r160 = leftFace.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(101, 82).addBox(-0.5F, -0.3F, -0.6F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.196F))
				.texOffs(69, 89).addBox(-0.5F, -0.3F, -0.2F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.0798F, -4.7359F, 27.6841F, 0.8715F, -0.1146F, -0.1397F));

		PartDefinition cube_r161 = leftFace.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(65, 101).addBox(-0.6684F, -0.7473F, -0.3169F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.3759F, -4.2385F, 27.2111F, 1.177F, -0.1146F, -0.1397F));

		PartDefinition cube_r162 = leftFace.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(62, 89).addBox(-0.5F, -1.0F, -1.075F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.1914F, -5.0237F, 26.7197F, 1.4511F, -0.201F, -0.1416F));

		PartDefinition cube_r163 = leftFace.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(34, 89).addBox(-0.8309F, -0.1671F, -2.0069F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.9089F, -5.2416F, 24.7397F, 2.0184F, -0.201F, -0.1416F));

		PartDefinition cube_r164 = leftFace.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(85, 16).addBox(-0.4455F, -0.103F, -16.4085F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.0671F, -17.0912F, 18.4891F, 2.0052F, -0.027F, -0.0527F));

		PartDefinition cube_r165 = leftFace.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(71, 84).addBox(-0.4455F, -1.516F, -18.9552F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.0671F, -17.0912F, 18.4891F, 2.0924F, -0.027F, -0.0527F));

		PartDefinition cube_r166 = leftFace.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(101, 20).addBox(-0.5F, 0.125F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(0.4784F, -4.4757F, 25.7338F, 0.4656F, -0.2027F, -0.1441F));

		PartDefinition cube_r167 = leftFace.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(101, 24).addBox(-0.5F, -1.0F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.7492F, -1.8432F, 26.2692F, 0.3347F, -0.2027F, -0.1441F));

		PartDefinition cube_r168 = leftFace.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(101, 16).addBox(-0.5F, 0.2F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.4784F, -4.4757F, 25.7338F, 0.2038F, -0.2027F, -0.1441F));

		PartDefinition cube_r169 = leftFace.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(100, 95).addBox(-0.825F, 0.2645F, -0.2644F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.9089F, -5.2416F, 24.7397F, 0.8147F, -0.2027F, -0.1441F));

		PartDefinition cube_r170 = leftFace.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(77, 62).addBox(-0.4576F, -0.0407F, -21.6218F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0671F, -17.0912F, 18.4891F, 2.0141F, -0.0287F, -0.0551F));

		PartDefinition cube_r171 = leftFace.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(35, 68).addBox(-0.4576F, -0.6684F, -21.3332F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.0671F, -17.0912F, 18.4891F, 2.049F, -0.0287F, -0.0551F));

		PartDefinition cube_r172 = leftFace.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(0, 84).addBox(-0.6052F, -1.6253F, -25.5063F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.0671F, -17.0912F, 18.4891F, 2.085F, -0.0422F, -0.0687F));

		PartDefinition cube_r173 = leftFace.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(89, 8).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.9549F, 3.4477F, 28.382F, 2.0239F, -0.0422F, -0.0687F));

		PartDefinition cube_r174 = leftFace.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(80, 26).addBox(-0.5241F, -1.2209F, -23.8809F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.0671F, -17.0912F, 18.4891F, 2.0759F, -0.0393F, -0.0633F));

		PartDefinition cube_r175 = leftFace.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(92, 42).addBox(-0.2785F, -12.938F, -22.5291F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0671F, -17.0912F, 18.4891F, 2.5856F, -0.0276F, -0.0467F));

		PartDefinition cube_r176 = leftFace.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(86, 79).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.013F, 5.8315F, 31.0219F, 2.8031F, -0.0687F, -0.0322F));

		PartDefinition cube_r177 = leftFace.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(90, 48).addBox(-0.5748F, -5.2084F, -26.1996F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.0671F, -17.0912F, 18.4891F, 2.2361F, -0.0177F, -0.0548F));

		PartDefinition cube_r178 = leftFace.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(80, 31).addBox(-0.5748F, 1.1727F, -26.7138F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0671F, -17.0912F, 18.4891F, 1.9743F, -0.0177F, -0.0548F));

		PartDefinition rightFace = head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2979F, -10.615F, -35.8902F, 0.0F, -0.0175F, 0.0F));

		PartDefinition cube_r179 = rightFace.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(98, 0).mirror().addBox(0.0F, -1.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(-1.1932F, 10.091F, 36.7051F, 2.0717F, -0.7536F, -0.365F));

		PartDefinition cube_r180 = rightFace.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(99, 40).mirror().addBox(0.0F, -2.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.1861F, 7.4878F, 37.1065F, -1.7786F, 0.4886F, -0.0954F));

		PartDefinition cube_r181 = rightFace.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(5, 102).mirror().addBox(-0.5F, -0.9F, -1.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false)
				.texOffs(99, 101).mirror().addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.8872F, 6.7302F, 32.8866F, 2.8885F, 0.0262F, 0.0F));

		PartDefinition cube_r182 = rightFace.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(98, 70).mirror().addBox(-0.5F, -0.9F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.9088F, 6.7595F, 32.0628F, 1.3614F, 0.0262F, 0.0F));

		PartDefinition cube_r183 = rightFace.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(98, 74).mirror().addBox(-0.5F, -1.9F, 0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.093F)).mirror(false)
				.texOffs(21, 90).mirror().addBox(-0.5F, -3.9F, -0.1F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.8629F, 9.0835F, 33.817F, 0.925F, 0.0262F, 0.0F));

		PartDefinition cube_r184 = rightFace.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(102, 60).mirror().addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)).mirror(false), PartPose.offsetAndRotation(-0.8442F, 9.4467F, 34.5295F, -0.4712F, 0.0262F, 0.0F));

		PartDefinition cube_r185 = rightFace.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(102, 49).mirror().addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.8277F, 8.9542F, 35.1597F, -0.9076F, 0.0262F, 0.0F));

		PartDefinition cube_r186 = rightFace.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(102, 52).mirror().addBox(-0.5517F, -1.9282F, -0.6865F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.8233F, 8.5979F, 33.3532F, -1.6493F, 0.0262F, 0.0F));

		PartDefinition cube_r187 = rightFace.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(102, 46).mirror().addBox(-0.5517F, -0.716F, -1.9184F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.8233F, 8.5979F, 33.3532F, -2.5831F, 0.0262F, 0.0F));

		PartDefinition cube_r188 = rightFace.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(20, 102).mirror().addBox(-0.6017F, 0.1894F, -1.0364F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false)
				.texOffs(10, 102).mirror().addBox(-0.3767F, 0.1894F, -1.0364F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)).mirror(false), PartPose.offsetAndRotation(-0.8233F, 8.5979F, 33.3532F, 2.6442F, 0.0262F, 0.0F));

		PartDefinition cube_r189 = rightFace.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(101, 86).mirror().addBox(-0.5517F, 0.8504F, -0.6258F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.8233F, 8.5979F, 33.3532F, 2.522F, 0.0262F, 0.0F));

		PartDefinition cube_r190 = rightFace.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(35, 80).mirror().addBox(-0.5F, -0.6149F, -1.5228F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-1.075F, 10.0508F, 32.5592F, -0.2574F, 0.0175F, 0.0F));

		PartDefinition cube_r191 = rightFace.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(105, 79).mirror().addBox(-0.5F, 0.3417F, 0.3359F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-1.075F, 10.0508F, 32.5592F, 0.5585F, 0.0175F, 0.0F));

		PartDefinition cube_r192 = rightFace.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(105, 76).mirror().addBox(-0.5F, 0.75F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false)
				.texOffs(75, 105).mirror().addBox(-0.5F, 0.45F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false)
				.texOffs(38, 101).mirror().addBox(-0.5F, -1.35F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false)
				.texOffs(63, 105).mirror().addBox(-0.5F, 0.05F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-1.075F, 10.0508F, 32.5592F, 1.213F, 0.0175F, 0.0F));

		PartDefinition cube_r193 = rightFace.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(92, 56).mirror().addBox(-0.4252F, -8.1059F, -24.1101F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.0671F, -17.0912F, 18.4891F, 2.3714F, 0.0177F, 0.0548F));

		PartDefinition cube_r194 = rightFace.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(91, 12).mirror().addBox(-0.5545F, -0.2745F, -1.1668F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.0671F, -17.0912F, 18.4891F, 1.883F, 0.027F, 0.0527F));

		PartDefinition cube_r195 = rightFace.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(96, 7).mirror().addBox(-0.5545F, -0.3418F, -2.7592F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.0671F, -17.0912F, 18.4891F, 1.9528F, 0.027F, 0.0527F));

		PartDefinition cube_r196 = rightFace.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(95, 60).mirror().addBox(-0.5545F, -0.431F, -4.3527F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.0671F, -17.0912F, 18.4891F, 1.9877F, 0.027F, 0.0527F));

		PartDefinition cube_r197 = rightFace.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(21, 49).mirror().addBox(-0.5545F, -0.648F, -11.935F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.0671F, -17.0912F, 18.4891F, 2.0401F, 0.027F, 0.0527F));

		PartDefinition cube_r198 = rightFace.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(40, 49).mirror().addBox(-0.5F, -1.0F, -2.5F, 1.0F, 2.0F, 7.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.122F, -6.3904F, 26.1105F, 2.2889F, 0.201F, 0.1416F));

		PartDefinition cube_r199 = rightFace.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(0, 48).mirror().addBox(-0.1691F, -0.7647F, -0.2073F, 1.0F, 1.0F, 9.0F, new CubeDeformation(-0.205F)).mirror(false), PartPose.offsetAndRotation(-0.3621F, -10.1403F, 24.0031F, 2.2104F, 0.201F, 0.1416F));

		PartDefinition cube_r200 = rightFace.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(0, 59).mirror().addBox(-0.1691F, -0.8147F, -0.2073F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.4833F, -9.8926F, 23.5861F, 2.1231F, 0.201F, 0.1416F));

		PartDefinition cube_r201 = rightFace.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(57, 49).mirror().addBox(-0.1691F, -0.2147F, -0.1074F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.775F, -9.3003F, 22.579F, 2.0358F, 0.201F, 0.1416F));

		PartDefinition cube_r202 = rightFace.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(34, 59).mirror().addBox(-0.1691F, -0.2147F, -1.1073F, 1.0F, 2.0F, 6.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.9089F, -5.2416F, 24.7397F, 2.0707F, 0.201F, 0.1416F));

		PartDefinition cube_r203 = rightFace.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(80, 84).mirror().addBox(-0.5545F, -0.8528F, -14.5253F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.0671F, -17.0912F, 18.4891F, 2.0575F, 0.027F, 0.0527F));

		PartDefinition cube_r204 = rightFace.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(105, 34).mirror().addBox(-0.5F, -0.9319F, -0.6647F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(0.2784F, 6.6303F, 40.4272F, 2.2416F, 0.1146F, 0.0524F));

		PartDefinition cube_r205 = rightFace.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(106, 15).mirror().addBox(-0.5F, -0.9219F, -0.3111F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(0.2784F, 6.6303F, 40.4272F, -0.1146F, 0.1146F, 0.0524F));

		PartDefinition cube_r206 = rightFace.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(105, 95).mirror().addBox(-0.5F, -0.4084F, -0.4829F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(0.2784F, 6.6303F, 40.4272F, 1.0199F, 0.1146F, 0.0524F));

		PartDefinition cube_r207 = rightFace.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(30, 68).mirror().addBox(-0.3316F, 0.7642F, -0.1582F, 1.0F, 12.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.3759F, -4.2385F, 27.2111F, 1.0199F, 0.1146F, 0.1397F));

		PartDefinition cube_r208 = rightFace.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(101, 82).mirror().addBox(-0.5F, -0.3F, -0.6F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false)
				.texOffs(69, 89).mirror().addBox(-0.5F, -0.3F, -0.2F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.0798F, -4.7359F, 27.6841F, 0.8715F, 0.1146F, 0.1397F));

		PartDefinition cube_r209 = rightFace.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(65, 101).mirror().addBox(-0.3316F, -0.7473F, -0.3169F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.3759F, -4.2385F, 27.2111F, 1.177F, 0.1146F, 0.1397F));

		PartDefinition cube_r210 = rightFace.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(62, 89).mirror().addBox(-0.5F, -1.0F, -1.075F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.1914F, -5.0237F, 26.7197F, 1.4511F, 0.201F, 0.1416F));

		PartDefinition cube_r211 = rightFace.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(34, 89).mirror().addBox(-0.1691F, -0.1671F, -2.0069F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.9089F, -5.2416F, 24.7397F, 2.0184F, 0.201F, 0.1416F));

		PartDefinition cube_r212 = rightFace.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(85, 16).mirror().addBox(-0.5545F, -0.103F, -16.4085F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.0671F, -17.0912F, 18.4891F, 2.0052F, 0.027F, 0.0527F));

		PartDefinition cube_r213 = rightFace.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(71, 84).mirror().addBox(-0.5545F, -1.516F, -18.9552F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.0671F, -17.0912F, 18.4891F, 2.0924F, 0.027F, 0.0527F));

		PartDefinition cube_r214 = rightFace.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(101, 20).mirror().addBox(-0.5F, 0.125F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-0.4784F, -4.4757F, 25.7338F, 0.4656F, 0.2027F, 0.1441F));

		PartDefinition cube_r215 = rightFace.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(101, 24).mirror().addBox(-0.5F, -1.0F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.7492F, -1.8432F, 26.2692F, 0.3347F, 0.2027F, 0.1441F));

		PartDefinition cube_r216 = rightFace.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(101, 16).mirror().addBox(-0.5F, 0.2F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.4784F, -4.4757F, 25.7338F, 0.2038F, 0.2027F, 0.1441F));

		PartDefinition cube_r217 = rightFace.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(100, 95).mirror().addBox(-0.175F, 0.2645F, -0.2644F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.9089F, -5.2416F, 24.7397F, 0.8147F, 0.2027F, 0.1441F));

		PartDefinition cube_r218 = rightFace.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(77, 62).mirror().addBox(-0.5424F, -0.0407F, -21.6218F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.0671F, -17.0912F, 18.4891F, 2.0141F, 0.0287F, 0.0551F));

		PartDefinition cube_r219 = rightFace.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(35, 68).mirror().addBox(-0.5424F, -0.6684F, -21.3332F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.0671F, -17.0912F, 18.4891F, 2.049F, 0.0287F, 0.0551F));

		PartDefinition cube_r220 = rightFace.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(0, 84).mirror().addBox(-0.3948F, -1.6253F, -25.5063F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.0671F, -17.0912F, 18.4891F, 2.085F, 0.0422F, 0.0687F));

		PartDefinition cube_r221 = rightFace.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(89, 8).mirror().addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.9549F, 3.4477F, 28.382F, 2.0239F, 0.0422F, 0.0687F));

		PartDefinition cube_r222 = rightFace.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(80, 26).mirror().addBox(-0.4759F, -1.2209F, -23.8809F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.0671F, -17.0912F, 18.4891F, 2.0759F, 0.0393F, 0.0633F));

		PartDefinition cube_r223 = rightFace.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(92, 42).mirror().addBox(-0.7215F, -12.938F, -22.5291F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.0671F, -17.0912F, 18.4891F, 2.5856F, 0.0276F, 0.0467F));

		PartDefinition cube_r224 = rightFace.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(86, 79).mirror().addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.013F, 5.8315F, 31.0219F, 2.8031F, 0.0687F, 0.0322F));

		PartDefinition cube_r225 = rightFace.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(90, 48).mirror().addBox(-0.4252F, -5.2084F, -26.1996F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.0671F, -17.0912F, 18.4891F, 2.2361F, 0.0177F, 0.0548F));

		PartDefinition cube_r226 = rightFace.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(80, 31).mirror().addBox(-0.4252F, 1.1727F, -26.7138F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.0671F, -17.0912F, 18.4891F, 1.9743F, 0.0177F, 0.0548F));

		PartDefinition leftwing1 = chest1.addOrReplaceChild("leftwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(3.0888F, 2.7315F, 0.6375F, 0.2785F, -0.9382F, 0.6414F));

		PartDefinition cube_r227 = leftwing1.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(79, 102).addBox(-0.2F, -0.55F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(8.3285F, -0.0438F, -1.4292F, -1.0688F, 0.6512F, 0.3211F));

		PartDefinition cube_r228 = leftwing1.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(33, 98).addBox(0.0F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.0072F, -0.5578F, -0.1883F, -1.1285F, 0.4644F, 0.209F));

		PartDefinition cube_r229 = leftwing1.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(26, 98).addBox(0.0F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(5.1463F, -0.8383F, 0.4889F, -1.1519F, 0.3454F, 0.1496F));

		PartDefinition cube_r230 = leftwing1.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(77, 68).addBox(-2.5F, -1.5F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(2.3435F, -0.5682F, -0.163F, -1.1611F, 0.2815F, 0.1201F));

		PartDefinition cube_r231 = leftwing1.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(103, 12).addBox(-0.375F, -0.375F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.3902F, -0.6549F, 0.0463F, -1.0409F, 0.7119F, 0.3655F));

		PartDefinition cube_r232 = leftwing1.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(102, 89).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7894F, -0.8445F, 0.5039F, -0.4815F, -1.1243F, -1.0457F));

		PartDefinition cube_r233 = leftwing1.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(97, 67).addBox(-1.0F, -1.1F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(2.1078F, -1.0862F, 1.0874F, 1.1772F, 0.0645F, 3.1148F));

		PartDefinition cube_r234 = leftwing1.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(95, 64).addBox(-0.7F, -0.7F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.746F, -0.6893F, 0.1293F, 1.0483F, 0.6968F, 2.7876F));

		PartDefinition cube_r235 = leftwing1.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(103, 9).addBox(0.0F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6412F, -0.2493F, -0.933F, -0.9005F, 0.9071F, 0.5582F));

		PartDefinition cube_r236 = leftwing1.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(103, 70).addBox(-1.1F, -2.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.1518F, 0.4374F, -2.5909F, -1.1532F, 0.3375F, 0.1459F));

		PartDefinition leftwing2 = leftwing1.addOrReplaceChild("leftwing2", CubeListBuilder.create().texOffs(59, 67).addBox(-1.3789F, -0.0386F, -0.1429F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5354F, 0.8372F, -1.7785F, -2.1751F, -0.1317F, -2.6262F));

		PartDefinition cube_r237 = leftwing2.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(54, 67).addBox(-0.5F, -7.5F, -0.5F, 1.0F, 12.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.1789F, 7.4614F, -0.4429F, 0.0F, 0.0F, 0.0175F));

		PartDefinition cube_r238 = leftwing2.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(102, 63).addBox(-0.5F, -1.4F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F))
				.texOffs(79, 98).addBox(-0.5F, -1.0F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.6153F, 9.9884F, -0.6215F, 0.0F, -1.5708F, 0.384F));

		PartDefinition cube_r239 = leftwing2.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(97, 51).addBox(-1.5824F, -3.2336F, -0.5694F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.4364F, 13.5119F, 0.461F, 0.0F, -1.5708F, 0.2531F));

		PartDefinition cube_r240 = leftwing2.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(58, 103).addBox(-1.5824F, -0.7179F, -0.5068F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.4364F, 13.5119F, 0.461F, 0.0F, -1.5708F, 0.3927F));

		PartDefinition leftwing3 = leftwing2.addOrReplaceChild("leftwing3", CubeListBuilder.create().texOffs(60, 0).addBox(-1.1096F, 0.6238F, 0.049F, 1.0F, 16.0F, 1.0F, new CubeDeformation(-0.11F))
				.texOffs(62, 18).addBox(-0.6096F, 0.6238F, 0.049F, 1.0F, 16.0F, 1.0F, new CubeDeformation(-0.115F)), PartPose.offsetAndRotation(-0.7749F, 12.8099F, -0.3463F, -0.0939F, 0.1043F, 0.6248F));

		PartDefinition cube_r241 = leftwing3.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(0, 92).addBox(-0.2F, -0.8F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(-0.6096F, 0.9238F, 0.549F, 0.0F, 0.0F, -0.48F));

		PartDefinition lefthand2 = leftwing3.addOrReplaceChild("lefthand2", CubeListBuilder.create().texOffs(64, 67).addBox(-1.0495F, -0.3636F, -0.0678F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3595F, 16.2568F, 0.2265F, 0.0374F, -0.3654F, 0.0841F));

		PartDefinition leftwing4 = leftwing3.addOrReplaceChild("leftwing4", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.2373F, 15.3065F, 1.0749F, 1.6435F, 0.0754F, -0.3599F));

		PartDefinition cube_r242 = leftwing4.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(0, 0).addBox(-0.425F, -0.55F, -9.5F, 1.0F, 1.0F, 18.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.3799F, -0.0164F, 8.846F, 0.0F, 0.0F, 0.6981F));

		PartDefinition leftwing5 = leftwing4.addOrReplaceChild("leftwing5", CubeListBuilder.create().texOffs(0, 37).addBox(-0.3057F, -0.7945F, -0.1036F, 1.0F, 1.0F, 9.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.6304F, 0.1112F, 17.265F, 0.2195F, -0.0369F, 0.6904F));

		PartDefinition leftwing6 = leftwing5.addOrReplaceChild("leftwing6", CubeListBuilder.create().texOffs(39, 0).addBox(-0.1991F, -0.8283F, -0.087F, 1.0F, 1.0F, 9.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.087F, 0.0615F, 8.7754F, 0.1931F, 0.083F, -0.0393F));

		PartDefinition leftwing7 = leftwing6.addOrReplaceChild("leftwing7", CubeListBuilder.create().texOffs(67, 15).addBox(-0.4028F, -0.8773F, -0.0998F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.1936F, 0.0491F, 8.7461F, 0.0869F, 0.0874F, -0.0038F));

		PartDefinition rightwing1 = chest1.addOrReplaceChild("rightwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.1603F, 2.7315F, 0.6375F, 0.4038F, 1.1443F, -0.4971F));

		PartDefinition cube_r243 = rightwing1.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(79, 102).mirror().addBox(-0.8F, -0.55F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-8.3285F, -0.0438F, -1.4292F, -1.0688F, -0.6512F, -0.3211F));

		PartDefinition cube_r244 = rightwing1.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(33, 98).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-7.0072F, -0.5578F, -0.1883F, -1.1285F, -0.4644F, -0.209F));

		PartDefinition cube_r245 = rightwing1.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(26, 98).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(-5.1463F, -0.8383F, 0.4889F, -1.1519F, -0.3454F, -0.1496F));

		PartDefinition cube_r246 = rightwing1.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(77, 68).mirror().addBox(-2.5F, -1.5F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)).mirror(false), PartPose.offsetAndRotation(-2.3435F, -0.5682F, -0.163F, -1.1611F, -0.2815F, -0.1201F));

		PartDefinition cube_r247 = rightwing1.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(103, 12).mirror().addBox(-0.625F, -0.375F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)).mirror(false), PartPose.offsetAndRotation(-0.3902F, -0.6549F, 0.0463F, -1.0409F, -0.7119F, -0.3655F));

		PartDefinition cube_r248 = rightwing1.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(102, 89).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.7894F, -0.8445F, 0.5039F, -0.4815F, 1.1243F, 1.0457F));

		PartDefinition cube_r249 = rightwing1.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(97, 67).mirror().addBox(-1.0F, -1.1F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-2.1078F, -1.0862F, 1.0874F, 1.1772F, -0.0645F, -3.1148F));

		PartDefinition cube_r250 = rightwing1.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(95, 64).mirror().addBox(-1.3F, -0.7F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.746F, -0.6893F, 0.1293F, 1.0483F, -0.6968F, -2.7876F));

		PartDefinition cube_r251 = rightwing1.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(103, 9).mirror().addBox(-1.0F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.6412F, -0.2493F, -0.933F, -0.9005F, -0.9071F, -0.5582F));

		PartDefinition cube_r252 = rightwing1.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(103, 70).mirror().addBox(0.1F, -2.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.008F)).mirror(false), PartPose.offsetAndRotation(0.1518F, 0.4374F, -2.5909F, -1.1532F, -0.3375F, -0.1459F));

		PartDefinition rightwing2 = rightwing1.addOrReplaceChild("rightwing2", CubeListBuilder.create().texOffs(59, 67).mirror().addBox(0.3789F, -0.0386F, -0.1429F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-7.5354F, 0.8372F, -1.7785F, -2.3103F, 0.5812F, 2.2523F));

		PartDefinition cube_r253 = rightwing2.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(54, 67).mirror().addBox(-0.5F, -7.5F, -0.5F, 1.0F, 12.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.1789F, 7.4614F, -0.4429F, 0.0F, 0.0F, -0.0175F));

		PartDefinition cube_r254 = rightwing2.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(102, 63).mirror().addBox(-0.5F, -1.4F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)).mirror(false)
				.texOffs(79, 98).mirror().addBox(-0.5F, -1.0F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.6153F, 9.9884F, -0.6215F, 0.0F, 1.5708F, -0.384F));

		PartDefinition cube_r255 = rightwing2.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(97, 51).mirror().addBox(0.5824F, -3.2336F, -0.5694F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.21F)).mirror(false), PartPose.offsetAndRotation(-0.4364F, 13.5119F, 0.461F, 0.0F, 1.5708F, -0.2531F));

		PartDefinition cube_r256 = rightwing2.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(58, 103).mirror().addBox(0.5824F, -0.7179F, -0.5068F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)).mirror(false), PartPose.offsetAndRotation(-0.4364F, 13.5119F, 0.461F, 0.0F, 1.5708F, -0.3927F));

		PartDefinition rightwing3 = rightwing2.addOrReplaceChild("rightwing3", CubeListBuilder.create().texOffs(60, 0).mirror().addBox(0.1096F, 0.6238F, 0.049F, 1.0F, 16.0F, 1.0F, new CubeDeformation(-0.11F)).mirror(false)
				.texOffs(62, 18).mirror().addBox(-0.3904F, 0.6238F, 0.049F, 1.0F, 16.0F, 1.0F, new CubeDeformation(-0.115F)).mirror(false), PartPose.offsetAndRotation(0.7749F, 12.8099F, -0.3463F, 0.026F, -0.1378F, -1.5478F));

		PartDefinition cube_r257 = rightwing3.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(0, 92).mirror().addBox(-1.8F, -0.8F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.095F)).mirror(false), PartPose.offsetAndRotation(0.6096F, 0.9238F, 0.549F, 0.0F, 0.0F, 0.48F));

		PartDefinition righthand2 = rightwing3.addOrReplaceChild("righthand2", CubeListBuilder.create().texOffs(64, 67).mirror().addBox(-0.9505F, -0.3636F, -0.0678F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5471F, 15.8935F, 0.7947F, -1.0535F, 0.3654F, -0.0841F));

		PartDefinition rightwing4 = rightwing3.addOrReplaceChild("rightwing4", CubeListBuilder.create(), PartPose.offsetAndRotation(1.2373F, 15.3065F, 1.0749F, 1.5343F, -0.0878F, 0.6221F));

		PartDefinition cube_r258 = rightwing4.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-0.575F, -0.55F, -9.5F, 1.0F, 1.0F, 18.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.3799F, -0.0164F, 8.846F, 0.0F, 0.0F, -0.6981F));

		PartDefinition rightwing5 = rightwing4.addOrReplaceChild("rightwing5", CubeListBuilder.create().texOffs(0, 37).mirror().addBox(-0.6943F, -0.7945F, -0.1036F, 1.0F, 1.0F, 9.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.6304F, 0.1112F, 17.265F, 0.2195F, 0.0369F, -0.6904F));

		PartDefinition rightwing6 = rightwing5.addOrReplaceChild("rightwing6", CubeListBuilder.create().texOffs(39, 0).mirror().addBox(-0.8009F, -0.8283F, -0.087F, 1.0F, 1.0F, 9.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.087F, 0.0615F, 8.7754F, 0.1931F, -0.083F, 0.0393F));

		PartDefinition rightwing7 = rightwing6.addOrReplaceChild("rightwing7", CubeListBuilder.create().texOffs(67, 15).mirror().addBox(-0.5972F, -0.8773F, -0.0998F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.1936F, 0.0491F, 8.7461F, 0.0869F, -0.0874F, 0.0038F));

		PartDefinition body = chest1.addOrReplaceChild("body", CubeListBuilder.create().texOffs(75, 36).addBox(-0.5357F, -0.5081F, -0.0684F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3212F, 1.9887F, -0.1485F, -0.0432F, 0.0065F));

		PartDefinition cube_r259 = body.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(71, 44).addBox(-0.0357F, -0.5778F, 0.0256F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4157F, 2.8999F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r260 = body.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(54, 62).addBox(-0.0357F, -0.6656F, -0.5744F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4157F, 1.4999F, 0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r261 = body.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(90, 106).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.182F, -0.0091F, -0.2801F));

		PartDefinition cube_r262 = body.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(99, 56).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.1195F, 0.083F, -0.8173F));

		PartDefinition cube_r263 = body.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(75, 42).mirror().addBox(-5.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.062F, 0.1316F, -1.3418F));

		PartDefinition cube_r264 = body.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(77, 71).mirror().addBox(-5.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.089F, 0.1971F, -1.3885F));

		PartDefinition cube_r265 = body.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(99, 58).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.1757F, 0.1264F, -0.8625F));

		PartDefinition cube_r266 = body.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(93, 40).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.2522F, -0.0003F, -0.3315F));

		PartDefinition cube_r267 = body.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(93, 40).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.2522F, 0.0003F, 0.3315F));

		PartDefinition cube_r268 = body.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(99, 58).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.1757F, -0.1264F, 0.8625F));

		PartDefinition cube_r269 = body.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(77, 71).addBox(2.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.089F, -0.1971F, 1.3885F));

		PartDefinition cube_r270 = body.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(75, 42).addBox(2.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.062F, -0.1316F, 1.3418F));

		PartDefinition cube_r271 = body.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(99, 56).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.1195F, -0.083F, 0.8173F));

		PartDefinition cube_r272 = body.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(90, 106).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.182F, 0.0091F, 0.2801F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.1157F, 3.8999F, -0.1489F, -0.0863F, 0.0129F));

		PartDefinition cube_r273 = body2.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(106, 87).mirror().addBox(-3.2026F, -1.8494F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.1009F, 0.2661F, -1.4033F));

		PartDefinition cube_r274 = body2.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(0, 107).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.3179F, 0.0236F, -0.3483F));

		PartDefinition cube_r275 = body2.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(99, 99).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.221F, 0.1801F, -0.8732F));

		PartDefinition cube_r276 = body2.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(99, 99).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.221F, -0.1801F, 0.8732F));

		PartDefinition cube_r277 = body2.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(0, 107).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.3179F, -0.0236F, 0.3483F));

		PartDefinition cube_r278 = body2.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(106, 87).addBox(2.2026F, -1.8494F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.1009F, -0.2661F, 1.4033F));

		PartDefinition cube_r279 = body2.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(46, 71).addBox(-0.0357F, -0.3924F, -0.7182F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0024F, -0.2539F, 1.7496F, -0.0523F, 0.0012F, -0.0018F));

		PartDefinition cube_r280 = body2.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(85, 21).addBox(-0.5357F, 0.0076F, 0.0318F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.0872F, 0.0012F, -0.0018F));

		PartDefinition body3 = body2.addOrReplaceChild("body3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.2457F, 2.9524F, -0.0884F, -0.0949F, -0.0789F));

		PartDefinition cube_r281 = body3.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(13, 71).addBox(-0.0357F, -0.2924F, 0.0318F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(93, 36).addBox(-0.5357F, 0.0076F, 0.0318F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.0872F, 0.0012F, -0.0018F));

		PartDefinition cube_r282 = body3.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(0, 68).addBox(-1.5F, -1.8F, 0.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.0352F, 5.3677F, -0.1205F, 0.2618F, 0.0014F, -0.0017F));

		PartDefinition cube_r283 = body3.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(106, 98).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.1076F, 0.4127F, 0.4595F, 0.0666F, -0.4292F));

		PartDefinition cube_r284 = body3.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(101, 32).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.1076F, 0.4127F, 0.3256F, 0.2873F, -0.9362F));

		PartDefinition cube_r285 = body3.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(105, 37).mirror().addBox(-1.8322F, -0.5004F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0326F, 2.4127F, 0.2611F, 0.1727F, -1.1082F));

		PartDefinition cube_r286 = body3.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(106, 30).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0326F, 2.4127F, 0.3485F, -0.0025F, -0.59F));

		PartDefinition cube_r287 = body3.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(106, 30).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0326F, 2.4127F, 0.3485F, 0.0025F, 0.59F));

		PartDefinition cube_r288 = body3.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(105, 37).addBox(0.8322F, -0.5004F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0326F, 2.4127F, 0.2611F, -0.1727F, 1.1082F));

		PartDefinition cube_r289 = body3.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(101, 32).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.1076F, 0.4127F, 0.3256F, -0.2873F, 0.9362F));

		PartDefinition cube_r290 = body3.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(106, 98).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.1076F, 0.4127F, 0.4595F, -0.0666F, 0.4292F));

		PartDefinition body1 = body3.addOrReplaceChild("body1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.0819F, 2.0442F, -0.0407F, 0.0F, 0.0F));

		PartDefinition cube_r291 = body1.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(43, 87).addBox(0.0009F, -0.224F, -1.5734F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
				.texOffs(13, 68).addBox(0.0009F, -0.224F, -3.5734F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0366F, 0.0548F, 3.5255F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r292 = body1.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(106, 58).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2996F, 2.3858F, 0.2508F, 0.1423F, -0.5969F));

		PartDefinition cube_r293 = body1.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(106, 85).mirror().addBox(-0.9711F, 0.103F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.3996F, 4.3858F, 0.1885F, 0.0943F, -0.5834F));

		PartDefinition cube_r294 = body1.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(106, 85).addBox(-0.0289F, 0.103F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.3996F, 4.3858F, 0.1885F, -0.0943F, 0.5834F));

		PartDefinition cube_r295 = body1.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(106, 58).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2996F, 2.3858F, 0.2508F, -0.1423F, 0.5969F));

		PartDefinition cube_r296 = body1.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(60, 36).addBox(-0.5357F, -0.1F, -3.4F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0723F, 3.3588F, -0.0349F, 0.0F, 0.0F));

		PartDefinition tail1 = body1.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(11, 74).addBox(-0.5357F, -0.5778F, -0.0329F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.6441F, 5.9475F, -0.1859F, 0.0F, 0.0F));

		PartDefinition leftleg1 = body1.addOrReplaceChild("leftleg1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3615F, 2.0163F, 3.8243F, -0.3162F, 0.0608F, -0.1137F));

		PartDefinition cube_r297 = leftleg1.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(25, 106).addBox(-0.5092F, -0.4225F, -0.002F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.2813F, 12.2315F, 3.0278F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r298 = leftleg1.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(103, 3).addBox(-0.4943F, 0.0473F, -0.5222F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F))
				.texOffs(102, 92).addBox(-0.4943F, -0.5527F, -0.5222F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2813F, 12.2315F, 3.0278F, 0.5382F, 0.0221F, 0.0015F));

		PartDefinition cube_r299 = leftleg1.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(103, 73).addBox(-0.5092F, -1.0576F, -0.5295F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.2813F, 12.2315F, 3.0278F, 0.4538F, 0.0F, 0.0F));

		PartDefinition cube_r300 = leftleg1.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(84, 99).addBox(-0.5F, -0.5F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2721F, -0.5497F, -0.1292F, 0.8901F, 0.0F, 0.0F));

		PartDefinition cube_r301 = leftleg1.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(74, 94).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.2721F, 8.1982F, 0.8134F, 0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r302 = leftleg1.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(100, 78).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.2721F, 6.2286F, 0.4661F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r303 = leftleg1.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(85, 48).addBox(-0.5F, -2.0F, -0.3F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.2721F, 2.2193F, 0.5914F, 0.0436F, 0.0F, 0.0F));

		PartDefinition leftleg2 = leftleg1.addOrReplaceChild("leftleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0509F, 12.9566F, 4.0471F, 1.0924F, 0.0609F, 0.2316F));

		PartDefinition cube_r304 = leftleg2.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(80, 16).addBox(-1.15F, -2.0F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(49, 59).addBox(-0.05F, -2.0F, -0.5F, 1.0F, 17.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0191F, 1.5921F, -0.1464F, 3.0543F, 0.0F, 3.1416F));

		PartDefinition leftfoot = leftleg2.addOrReplaceChild("leftfoot", CubeListBuilder.create().texOffs(39, 11).addBox(-1.0F, -0.5F, -7.0F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6229F, 17.0083F, 1.2781F, -0.3835F, -0.1307F, 0.0455F));

		PartDefinition leftlegwing2 = leftleg2.addOrReplaceChild("leftlegwing2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4691F, 0.0921F, 0.4536F, -0.0141F, 0.0F, 0.0F));

		PartDefinition leftlegwing1 = leftleg1.addOrReplaceChild("leftlegwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5279F, -0.2807F, 1.0914F, 0.1367F, 0.0F, 0.0F));

		PartDefinition rightleg1 = body1.addOrReplaceChild("rightleg1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.433F, 2.0163F, 3.8243F, -0.3162F, -0.0608F, 0.1137F));

		PartDefinition cube_r305 = rightleg1.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(25, 106).mirror().addBox(-0.4908F, -0.4225F, -0.002F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.2813F, 12.2315F, 3.0278F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r306 = rightleg1.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(103, 3).mirror().addBox(-0.5057F, 0.0473F, -0.5222F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false)
				.texOffs(102, 92).mirror().addBox(-0.5057F, -0.5527F, -0.5222F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2813F, 12.2315F, 3.0278F, 0.5382F, -0.0221F, -0.0015F));

		PartDefinition cube_r307 = rightleg1.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(103, 73).mirror().addBox(-0.4908F, -1.0576F, -0.5295F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.2813F, 12.2315F, 3.0278F, 0.4538F, 0.0F, 0.0F));

		PartDefinition cube_r308 = rightleg1.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(84, 99).mirror().addBox(-0.5F, -0.5F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2721F, -0.5497F, -0.1292F, 0.8901F, 0.0F, 0.0F));

		PartDefinition cube_r309 = rightleg1.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(74, 94).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-0.2721F, 8.1982F, 0.8134F, 0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r310 = rightleg1.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(100, 78).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-0.2721F, 6.2286F, 0.4661F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r311 = rightleg1.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(85, 48).mirror().addBox(-0.5F, -2.0F, -0.3F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-0.2721F, 2.2193F, 0.5914F, 0.0436F, 0.0F, 0.0F));

		PartDefinition rightleg2 = rightleg1.addOrReplaceChild("rightleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0509F, 12.9566F, 4.0471F, 1.0924F, -0.0609F, -0.2316F));

		PartDefinition cube_r312 = rightleg2.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(80, 16).mirror().addBox(0.15F, -2.0F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(49, 59).mirror().addBox(-0.95F, -2.0F, -0.5F, 1.0F, 17.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0191F, 1.5921F, -0.1464F, 3.0543F, 0.0F, -3.1416F));

		PartDefinition rightfoot = rightleg2.addOrReplaceChild("rightfoot", CubeListBuilder.create().texOffs(39, 11).mirror().addBox(-2.0F, -0.5F, -7.0F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.6229F, 17.0083F, 1.2781F, -0.3835F, 0.1307F, -0.0455F));

		PartDefinition rightlegwing2 = rightleg2.addOrReplaceChild("rightlegwing2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4691F, 0.0921F, 0.4536F, -0.0141F, 0.0F, 0.0F));

		PartDefinition rightlegwing1 = rightleg1.addOrReplaceChild("rightlegwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5279F, -0.2807F, 1.0914F, 0.1367F, 0.0F, 0.0F));

		PartDefinition bone2 = body1.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.4F, 0.8137F, 3.5157F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r313 = bone2.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(103, 6).addBox(-0.5F, -0.575F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, -1.1809F, 1.9928F, 2.7925F, 0.0F, 0.0F));

		PartDefinition cube_r314 = bone2.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(106, 18).addBox(-0.5F, -0.276F, -0.5153F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.0F, -0.9358F, 2.644F, 1.5272F, 0.0F, 0.0F));

		PartDefinition cube_r315 = bone2.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(106, 21).addBox(-0.5F, -0.523F, -0.1001F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -0.9358F, 2.644F, 2.8798F, 0.0F, 0.0F));

		PartDefinition cube_r316 = bone2.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(74, 100).addBox(-0.5F, -2.1695F, -0.0918F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, -0.9358F, 2.644F, 2.7053F, 0.0F, 0.0F));

		PartDefinition cube_r317 = bone2.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(94, 99).addBox(-0.5F, -2.1695F, -0.3918F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.0F, -0.9358F, 2.644F, 2.2253F, 0.0F, 0.0F));

		PartDefinition cube_r318 = bone2.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(15, 102).addBox(-0.5F, -0.475F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-1.0691F, 1.8976F, 2.0865F, -2.4348F, -0.3222F, 0.4341F));

		PartDefinition cube_r319 = bone2.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(88, 91).addBox(-0.8952F, -0.5051F, -0.0296F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.025F, 1.1003F, 1.3661F, -1.2567F, -0.3222F, 0.4341F));

		PartDefinition cube_r320 = bone2.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(5, 105).addBox(-0.8952F, -1.5986F, -0.7405F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F)), PartPose.offsetAndRotation(0.025F, 1.1003F, 1.3661F, -2.7403F, -0.3222F, 0.4341F));

		PartDefinition cube_r321 = bone2.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(48, 94).addBox(-0.8952F, -0.5233F, -1.9233F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.025F, 1.1003F, 1.3661F, 2.6703F, -0.3222F, 0.4341F));

		PartDefinition cube_r322 = bone2.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(105, 0).addBox(-0.8952F, -0.3689F, -0.896F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.025F, 1.1003F, 1.3661F, 2.4608F, -0.3222F, 0.4341F));

		PartDefinition cube_r323 = bone2.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(89, 99).addBox(-0.9886F, -0.7921F, -1.2523F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.5F, 0.6253F, 0.3661F, 2.1233F, -0.1932F, 0.2455F));

		PartDefinition cube_r324 = bone2.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(104, 104).addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r325 = bone2.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(104, 101).addBox(-0.4897F, -0.5759F, -0.705F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.1672F, 3.2672F, -1.4098F, 1.4495F, 0.3157F, -0.2307F));

		PartDefinition cube_r326 = bone2.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(99, 104).addBox(-0.4897F, -0.7744F, 0.0577F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.1672F, 3.2672F, -1.4098F, 2.8022F, 0.3157F, -0.2307F));

		PartDefinition cube_r327 = bone2.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(33, 94).addBox(-0.4897F, -0.3758F, -0.7828F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.1672F, 3.2672F, -1.4098F, -3.0621F, 0.3157F, -0.2307F));

		PartDefinition cube_r328 = bone2.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(26, 94).addBox(-0.4897F, -0.7189F, -1.6043F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.1672F, 3.2672F, -1.4098F, -2.5385F, 0.3157F, -0.2307F));

		PartDefinition cube_r329 = bone2.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(94, 20).addBox(-0.8804F, -0.7235F, 0.0139F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.1686F, 1.3632F, 0.5289F, -1.3325F, -0.1932F, 0.5073F));

		PartDefinition cube_r330 = bone2.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(90, 67).addBox(-0.5F, -0.95F, -0.825F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.093F))
				.texOffs(90, 52).addBox(-0.5F, -0.45F, -0.825F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-0.6463F, 1.9965F, 0.6158F, -1.9346F, -0.1932F, 0.5073F));

		PartDefinition cube_r331 = bone2.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(50, 90).addBox(-0.8804F, 0.0548F, 0.0039F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.1686F, 1.3632F, 0.5289F, -1.507F, -0.1932F, 0.5073F));

		PartDefinition cube_r332 = bone2.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(70, 104).addBox(-0.9F, -0.325F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)), PartPose.offsetAndRotation(0.4244F, 1.024F, -0.2161F, -0.6487F, -0.0304F, -0.0149F));

		PartDefinition cube_r333 = bone2.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(104, 66).addBox(-0.9F, -0.5F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.4244F, 1.024F, -0.2161F, -0.9977F, -0.0304F, -0.0149F));

		PartDefinition cube_r334 = bone2.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(104, 39).addBox(-0.9886F, 0.2024F, -0.0762F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.5F, 0.6253F, 0.3661F, -1.027F, -0.1932F, 0.2455F));

		PartDefinition cube_r335 = bone2.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(43, 103).addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.2847F, -0.2251F, -3.2536F, 1.5508F, -0.2606F, 0.0105F));

		PartDefinition cube_r336 = bone2.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(0, 104).addBox(-0.7327F, -0.6106F, -2.641F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.1047F, -0.2182F, 0.0F));

		PartDefinition cube_r337 = bone2.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(94, 16).addBox(-0.5F, -0.3003F, -1.2895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.4014F, -0.0873F, 0.0F));

		PartDefinition cube_r338 = bone2.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(93, 79).addBox(-0.5F, -0.7003F, -1.8895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.0524F, -0.0873F, 0.0F));

		PartDefinition cube_r339 = bone2.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(94, 103).addBox(-0.5F, -0.9329F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, 0.699F, -0.0957F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r340 = bone2.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(89, 103).addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r341 = bone2.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(84, 103).addBox(-0.9886F, -0.1148F, -0.5722F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.5F, 0.6253F, 0.3661F, 0.1162F, -0.1932F, 0.2455F));

		PartDefinition bone3 = body1.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.4715F, 0.8137F, 3.5157F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r342 = bone3.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(103, 6).mirror().addBox(-0.5F, -0.575F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, -1.1809F, 1.9928F, 2.7925F, 0.0F, 0.0F));

		PartDefinition cube_r343 = bone3.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(106, 18).mirror().addBox(-0.5F, -0.276F, -0.5153F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.9358F, 2.644F, 1.5272F, 0.0F, 0.0F));

		PartDefinition cube_r344 = bone3.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(106, 21).mirror().addBox(-0.5F, -0.523F, -0.1001F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.9358F, 2.644F, 2.8798F, 0.0F, 0.0F));

		PartDefinition cube_r345 = bone3.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(74, 100).mirror().addBox(-0.5F, -2.1695F, -0.0918F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.9358F, 2.644F, 2.7053F, 0.0F, 0.0F));

		PartDefinition cube_r346 = bone3.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(94, 99).mirror().addBox(-0.5F, -2.1695F, -0.3918F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.9358F, 2.644F, 2.2253F, 0.0F, 0.0F));

		PartDefinition cube_r347 = bone3.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(15, 102).mirror().addBox(-0.5F, -0.475F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(1.0691F, 1.8976F, 2.0865F, -2.4348F, 0.3222F, -0.4341F));

		PartDefinition cube_r348 = bone3.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(88, 91).mirror().addBox(-0.1048F, -0.5051F, -0.0296F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1003F, 1.3661F, -1.2567F, 0.3222F, -0.4341F));

		PartDefinition cube_r349 = bone3.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(5, 105).mirror().addBox(-0.1048F, -1.5986F, -0.7405F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1003F, 1.3661F, -2.7403F, 0.3222F, -0.4341F));

		PartDefinition cube_r350 = bone3.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(48, 94).mirror().addBox(-0.1048F, -0.5233F, -1.9233F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1003F, 1.3661F, 2.6703F, 0.3222F, -0.4341F));

		PartDefinition cube_r351 = bone3.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(105, 0).mirror().addBox(-0.1048F, -0.3689F, -0.896F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1003F, 1.3661F, 2.4608F, 0.3222F, -0.4341F));

		PartDefinition cube_r352 = bone3.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(89, 99).mirror().addBox(-0.0114F, -0.7921F, -1.2523F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6253F, 0.3661F, 2.1233F, 0.1932F, -0.2455F));

		PartDefinition cube_r353 = bone3.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(104, 104).mirror().addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r354 = bone3.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(104, 101).mirror().addBox(-0.5103F, -0.5759F, -0.705F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 3.2672F, -1.4098F, 1.4495F, -0.3157F, 0.2307F));

		PartDefinition cube_r355 = bone3.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(99, 104).mirror().addBox(-0.5103F, -0.7744F, 0.0577F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 3.2672F, -1.4098F, 2.8022F, -0.3157F, 0.2307F));

		PartDefinition cube_r356 = bone3.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(33, 94).mirror().addBox(-0.5103F, -0.3758F, -0.7828F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 3.2672F, -1.4098F, -3.0621F, -0.3157F, 0.2307F));

		PartDefinition cube_r357 = bone3.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(26, 94).mirror().addBox(-0.5103F, -0.7189F, -1.6043F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 3.2672F, -1.4098F, -2.5385F, -0.3157F, 0.2307F));

		PartDefinition cube_r358 = bone3.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(94, 20).mirror().addBox(-0.1196F, -0.7235F, 0.0139F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.1686F, 1.3632F, 0.5289F, -1.3325F, 0.1932F, -0.5073F));

		PartDefinition cube_r359 = bone3.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(90, 67).mirror().addBox(-0.5F, -0.95F, -0.825F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.093F)).mirror(false)
				.texOffs(90, 52).mirror().addBox(-0.5F, -0.45F, -0.825F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(0.6463F, 1.9965F, 0.6158F, -1.9346F, 0.1932F, -0.5073F));

		PartDefinition cube_r360 = bone3.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(50, 90).mirror().addBox(-0.1196F, 0.0548F, 0.0039F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.1686F, 1.3632F, 0.5289F, -1.507F, 0.1932F, -0.5073F));

		PartDefinition cube_r361 = bone3.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(70, 104).mirror().addBox(-0.1F, -0.325F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)).mirror(false), PartPose.offsetAndRotation(-0.4244F, 1.024F, -0.2161F, -0.6487F, 0.0304F, 0.0149F));

		PartDefinition cube_r362 = bone3.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(104, 66).mirror().addBox(-0.1F, -0.5F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.4244F, 1.024F, -0.2161F, -0.9977F, 0.0304F, 0.0149F));

		PartDefinition cube_r363 = bone3.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(104, 39).mirror().addBox(-0.0114F, 0.2024F, -0.0762F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6253F, 0.3661F, -1.027F, 0.1932F, -0.2455F));

		PartDefinition cube_r364 = bone3.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(43, 103).mirror().addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.2847F, -0.2251F, -3.2536F, 1.5508F, 0.2606F, -0.0105F));

		PartDefinition cube_r365 = bone3.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(0, 104).mirror().addBox(-0.2673F, -0.6106F, -2.641F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.1047F, 0.2182F, 0.0F));

		PartDefinition cube_r366 = bone3.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(94, 16).mirror().addBox(-0.5F, -0.3003F, -1.2895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.4014F, 0.0873F, 0.0F));

		PartDefinition cube_r367 = bone3.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(93, 79).mirror().addBox(-0.5F, -0.7003F, -1.8895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.0524F, 0.0873F, 0.0F));

		PartDefinition cube_r368 = bone3.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(94, 103).mirror().addBox(-0.5F, -0.9329F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.699F, -0.0957F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r369 = bone3.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(89, 103).mirror().addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r370 = bone3.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(84, 103).mirror().addBox(-0.0114F, -0.1148F, -0.5722F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6253F, 0.3661F, 0.1162F, 0.1932F, -0.2455F));

		PartDefinition bone = chest1.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(1.7781F, 0.7271F, 1.6524F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r371 = bone.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(74, 56).addBox(-0.5F, -0.775F, -1.775F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.5416F, 3.4431F, -0.6737F, 2.0002F, -0.1362F, 0.4506F));

		PartDefinition cube_r372 = bone.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(96, 3).addBox(-0.5067F, -0.4623F, -0.3202F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(0.6511F, 0.4484F, -0.7043F, 0.7633F, -0.0059F, -0.5175F));

		PartDefinition cube_r373 = bone.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(53, 103).addBox(-1.0562F, 3.1502F, 1.0815F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(0.6511F, -0.6516F, 0.1957F, 1.1295F, -0.0666F, -0.5188F));

		PartDefinition cube_r374 = bone.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(75, 73).addBox(-1.0562F, -0.5222F, -0.1169F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(0.6511F, -0.6516F, 0.1957F, -0.0049F, -0.0666F, -0.5188F));

		PartDefinition cube_r375 = bone.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(91, 75).addBox(-0.5F, -0.7F, -1.075F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(1.0893F, 1.4181F, -0.9979F, 1.2428F, 0.1714F, -0.4248F));

		PartDefinition cube_r376 = bone.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(91, 71).addBox(-0.5F, -1.05F, 0.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(1.3987F, 2.4689F, -1.8713F, 0.8501F, 0.1714F, -0.4248F));

		PartDefinition cube_r377 = bone.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(25, 103).addBox(-0.5F, 0.1F, -0.625F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(1.258F, 2.4098F, -2.4714F, 2.5692F, 0.1714F, -0.4248F));

		PartDefinition bone4 = chest1.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.8496F, 0.7271F, 1.6524F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r378 = bone4.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(74, 56).mirror().addBox(-0.5F, -0.775F, -1.775F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.5416F, 3.4431F, -0.6737F, 2.0002F, 0.1362F, -0.4506F));

		PartDefinition cube_r379 = bone4.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(96, 3).mirror().addBox(-0.4933F, -0.4623F, -0.3202F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)).mirror(false), PartPose.offsetAndRotation(-0.6511F, 0.4484F, -0.7043F, 0.7633F, 0.0059F, 0.5175F));

		PartDefinition cube_r380 = bone4.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(53, 103).mirror().addBox(0.0562F, 3.1502F, 1.0815F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(-0.6511F, -0.6516F, 0.1957F, 1.1295F, 0.0666F, 0.5188F));

		PartDefinition cube_r381 = bone4.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(75, 73).mirror().addBox(0.0562F, -0.5222F, -0.1169F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.095F)).mirror(false), PartPose.offsetAndRotation(-0.6511F, -0.6516F, 0.1957F, -0.0049F, 0.0666F, 0.5188F));

		PartDefinition cube_r382 = bone4.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(91, 75).mirror().addBox(-0.5F, -0.7F, -1.075F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-1.0893F, 1.4181F, -0.9979F, 1.2428F, -0.1714F, 0.4248F));

		PartDefinition cube_r383 = bone4.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(91, 71).mirror().addBox(-0.5F, -1.05F, 0.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(-1.3987F, 2.4689F, -1.8713F, 0.8501F, -0.1714F, 0.4248F));

		PartDefinition cube_r384 = bone4.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(25, 103).mirror().addBox(-0.5F, 0.1F, -0.625F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-1.258F, 2.4098F, -2.4714F, 2.5692F, -0.1714F, 0.4248F));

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