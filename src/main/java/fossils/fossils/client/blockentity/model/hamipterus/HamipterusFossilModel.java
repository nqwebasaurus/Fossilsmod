package fossils.fossils.client.blockentity.model.hamipterus;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class HamipterusFossilModel extends SkullModelBase {
	private final ModelPart fossil;
	private final ModelPart root;
	private final ModelPart chest1;
	private final ModelPart neck1;
	private final ModelPart neck5;
	private final ModelPart neck;
	private final ModelPart neck2;
	private final ModelPart neck3;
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

	public HamipterusFossilModel(ModelPart root) {
		this.fossil = root.getChild("fossil");
		this.root = this.fossil.getChild("root");
		this.chest1 = this.root.getChild("chest1");
		this.neck1 = this.chest1.getChild("neck1");
		this.neck5 = this.neck1.getChild("neck5");
		this.neck = this.neck5.getChild("neck");
		this.neck2 = this.neck.getChild("neck2");
		this.neck3 = this.neck2.getChild("neck3");
		this.head = this.neck3.getChild("head");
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

		PartDefinition root = fossil.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -28.054F, 0.9051F, 0.2618F, 0.0F, 0.0F));

		PartDefinition chest1 = root.addOrReplaceChild("chest1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0357F, -3.8835F, -1.1034F, -1.028F, 0.0F, 0.0F));

		PartDefinition cube_r1 = chest1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(100, 112).addBox(-1.0765F, -3.4588F, -0.0411F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.5408F, 7.1922F, 3.9659F, 1.789F, 0.0F, 0.0F));

		PartDefinition cube_r2 = chest1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(120, 6).addBox(-1.0765F, -2.9606F, -1.939F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5408F, 7.1922F, 3.9659F, 1.1781F, 0.0F, 0.0F));

		PartDefinition cube_r3 = chest1.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(110, 119).addBox(-1.0765F, 0.3205F, -2.7371F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 7.1922F, 3.9659F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r4 = chest1.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(10, 114).addBox(-1.0765F, -2.7806F, -0.206F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 7.1922F, 3.9659F, -1.3439F, 0.0F, 0.0F));

		PartDefinition cube_r5 = chest1.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(118, 79).addBox(-1.0765F, -3.281F, 0.1257F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 7.1922F, 3.9659F, -1.213F, 0.0F, 0.0F));

		PartDefinition cube_r6 = chest1.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(53, 98).addBox(-1.0765F, -1.2056F, -1.2494F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 7.1922F, 3.9659F, -1.3875F, 0.0F, 0.0F));

		PartDefinition cube_r7 = chest1.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(115, 10).addBox(-1.0765F, -1.0328F, -2.3023F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5408F, 7.1922F, 3.9659F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r8 = chest1.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(101, 68).mirror().addBox(-5.2026F, -1.8495F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.1169F, 0.4135F, -1.503F));

		PartDefinition cube_r9 = chest1.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(112, 103).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.3121F, 0.299F, -0.9565F));

		PartDefinition cube_r10 = chest1.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(10, 121).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.4538F, 0.0831F, -0.446F));

		PartDefinition cube_r11 = chest1.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(33, 105).mirror().addBox(-0.474F, -0.991F, -2.095F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 7.1922F, 3.9659F, 0.0823F, -0.3045F, -0.0247F));

		PartDefinition cube_r12 = chest1.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(117, 95).mirror().addBox(-0.1131F, -1.3595F, -0.8832F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 7.1922F, 3.9659F, 0.3123F, 0.0408F, -1.17F));

		PartDefinition cube_r13 = chest1.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(120, 12).mirror().addBox(-0.189F, -0.0165F, -1.614F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 7.1922F, 3.9659F, -0.6851F, -0.1088F, -1.2779F));

		PartDefinition cube_r14 = chest1.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(26, 106).mirror().addBox(-1.3611F, -0.7786F, -0.2332F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false)
				.texOffs(74, 102).mirror().addBox(-1.3611F, -0.7786F, 1.0668F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 7.1922F, 3.9659F, 0.1254F, -0.0795F, 0.5622F));

		PartDefinition cube_r15 = chest1.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(74, 102).addBox(0.3611F, -0.7786F, 1.0668F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F))
				.texOffs(26, 106).addBox(0.3611F, -0.7786F, -0.2332F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 7.1922F, 3.9659F, 0.1254F, 0.0795F, -0.5622F));

		PartDefinition cube_r16 = chest1.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(98, 37).addBox(-1.5765F, -1.0073F, 1.7668F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.006F))
				.texOffs(98, 37).addBox(-1.5765F, -1.0073F, -0.2332F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 7.1922F, 3.9659F, 0.1484F, 0.0F, 0.0F));

		PartDefinition cube_r17 = chest1.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(120, 12).addBox(-0.811F, -0.0165F, -1.614F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 7.1922F, 3.9659F, -0.6851F, 0.1088F, 1.2779F));

		PartDefinition cube_r18 = chest1.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(117, 95).addBox(-0.8869F, -1.3595F, -0.8832F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 7.1922F, 3.9659F, 0.3123F, -0.0408F, 1.17F));

		PartDefinition cube_r19 = chest1.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(33, 105).addBox(-0.526F, -0.991F, -2.095F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.5408F, 7.1922F, 3.9659F, 0.0823F, 0.3045F, 0.0247F));

		PartDefinition cube_r20 = chest1.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(113, 20).addBox(-0.0357F, -0.4F, -1.9F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1684F, 1.8969F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r21 = chest1.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(10, 121).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.4538F, -0.0831F, 0.446F));

		PartDefinition cube_r22 = chest1.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(112, 103).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.3121F, -0.299F, 0.9565F));

		PartDefinition cube_r23 = chest1.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(101, 68).addBox(2.2026F, -1.8495F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.1169F, -0.4135F, 1.503F));

		PartDefinition cube_r24 = chest1.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(106, 57).addBox(-0.5357F, -0.3123F, 0.6852F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.4212F, -0.7096F, 0.1047F, 0.0F, 0.0F));

		PartDefinition neck1 = chest1.addOrReplaceChild("neck1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.4982F, -0.0053F, 0.2399F, 0.0942F, 0.091F));

		PartDefinition cube_r25 = neck1.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(120, 9).addBox(-0.5357F, -0.9F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4445F, -0.5867F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck5 = neck1.addOrReplaceChild("neck5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.4445F, -0.9867F, -0.1292F, 0.0752F, 0.0442F));

		PartDefinition cube_r26 = neck5.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(39, 74).addBox(-0.0357F, -1.0F, -0.3F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.719F, -1.614F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r27 = neck5.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(94, 0).addBox(-0.5357F, -0.9F, -3.3F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.4F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck = neck5.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1858F, -2.7405F, -0.164F, 0.0688F, 0.0537F));

		PartDefinition cube_r28 = neck.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(94, 5).addBox(-0.5357F, -0.8258F, -3.0016F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1044F, -0.0591F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r29 = neck.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(40, 44).addBox(-0.0357F, -0.7F, -0.6F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.3475F, -1.2722F, -0.1571F, 0.0F, 0.0F));

		PartDefinition neck2 = neck.addOrReplaceChild("neck2", CubeListBuilder.create().texOffs(95, 49).addBox(-0.5357F, -0.8178F, -2.9187F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.6562F, -3.0807F, -0.2925F, 0.059F, 0.0643F));

		PartDefinition cube_r30 = neck2.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(23, 58).addBox(0.0F, -0.6F, -1.3F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -1.3696F, -1.6769F, 0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r31 = neck2.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(19, 70).addBox(0.0F, -0.9F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -0.9759F, -0.3944F, 0.0349F, 0.0F, 0.0F));

		PartDefinition neck3 = neck2.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.7476F, -2.7614F, 0.2402F, 0.0189F, 0.0393F));

		PartDefinition cube_r32 = neck3.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(39, 77).addBox(0.0F, -1.2F, -0.6F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, 0.1034F, -1.3168F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r33 = neck3.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(97, 70).addBox(-0.5357F, -0.3F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 0.202F, -0.4517F, -0.0873F, 0.0F, 0.0F));

		PartDefinition head = neck3.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.2629F, -2.6243F, 1.6304F, -0.0132F, 0.2178F));

		PartDefinition cube_r34 = head.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(28, 94).addBox(-0.5F, -2.5477F, -1.9482F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.5357F, 0.7102F, -3.8777F, -0.8465F, 0.0F, 0.0F));

		PartDefinition cube_r35 = head.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(97, 54).addBox(-1.0F, -2.6F, -1.4F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.0357F, -0.667F, -0.1511F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r36 = head.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(55, 93).addBox(-1.0F, 0.2F, 0.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.009F))
				.texOffs(5, 93).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.0357F, -4.6128F, -0.8171F, -1.8239F, 0.0F, 0.0F));

		PartDefinition cube_r37 = head.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(89, 37).addBox(-1.0F, -2.2F, -2.1F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.0357F, -1.6639F, -0.0727F, -0.5149F, 0.0F, 0.0F));

		PartDefinition cube_r38 = head.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(76, 98).addBox(-1.0F, -1.7F, -1.4F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.0357F, 0.2966F, 0.1161F, -0.5149F, 0.0F, 0.0F));

		PartDefinition cube_r39 = head.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(67, 98).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.0357F, 0.2966F, 0.1161F, 0.2705F, 0.0F, 0.0F));

		PartDefinition cube_r40 = head.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(55, 87).addBox(-1.0F, -0.9F, -2.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.0357F, -1.8225F, -0.732F, 1.4486F, 0.0F, 0.0F));

		PartDefinition cube_r41 = head.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(39, 81).addBox(-1.0F, -1.5F, -2.0F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.0357F, -1.9935F, -2.7901F, 2.8013F, 0.0F, 0.0F));

		PartDefinition cube_r42 = head.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(86, 92).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, 0.3265F, -3.5233F, 1.6232F, 0.0F, 0.0F));

		PartDefinition cube_r43 = head.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(43, 34).addBox(-0.5F, -0.4856F, -12.7996F, 1.0F, 1.0F, 14.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(-0.0357F, -1.163F, -4.2264F, -0.5018F, 0.0F, 0.0F));

		PartDefinition cube_r44 = head.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(28, 82).addBox(-0.5F, -9.85F, -0.175F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -7.3368F, -11.2948F, 1.1781F, 0.0F, 0.0F));

		PartDefinition cube_r45 = head.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(85, 98).addBox(-0.5F, -4.85F, -0.175F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, -6.4648F, -8.529F, 1.2654F, 0.0F, 0.0F));

		PartDefinition cube_r46 = head.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(5, 119).addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, -2.0373F, 2.4805F, 0.7243F, 0.0F, 0.0F));

		PartDefinition cube_r47 = head.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(0, 119).addBox(-0.5F, -0.45F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -2.4329F, 2.5397F, -0.1484F, 0.0F, 0.0F));

		PartDefinition cube_r48 = head.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(12, 109).addBox(-0.5F, -0.15F, -0.85F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, -2.8243F, 3.12F, -0.9774F, 0.0F, 0.0F));

		PartDefinition cube_r49 = head.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(115, 118).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -3.4662F, 3.3991F, -1.9809F, 0.0F, 0.0F));

		PartDefinition cube_r50 = head.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(105, 93).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, -4.0785F, 3.0598F, -2.6354F, 0.0F, 0.0F));

		PartDefinition cube_r51 = head.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(40, 100).addBox(-0.5F, -1.0F, -0.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(-0.0357F, -1.5327F, 0.2626F, 2.1642F, 0.0F, 0.0F));

		PartDefinition cube_r52 = head.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(95, 42).addBox(-0.5F, -3.85F, -1.85F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.0357F, -4.7563F, 1.5008F, 2.7314F, 0.0F, 0.0F));

		PartDefinition cube_r53 = head.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(77, 92).addBox(-0.5F, -0.15F, -2.15F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, -4.3153F, -0.284F, 1.4224F, 0.0F, 0.0F));

		PartDefinition cube_r54 = head.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(60, 98).addBox(-0.5F, -0.15F, -1.85F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -5.582F, -1.8637F, 1.2479F, 0.0F, 0.0F));

		PartDefinition cube_r55 = head.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(19, 108).addBox(-0.5F, -0.15F, -0.85F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -6.258F, -4.4777F, 1.3177F, 0.0F, 0.0F));

		PartDefinition cube_r56 = head.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(74, 42).addBox(-0.5F, -1.45F, -0.175F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -6.3349F, -7.9433F, 1.3526F, 0.0F, 0.0F));

		PartDefinition cube_r57 = head.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(113, 78).addBox(-0.5F, -1.8F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(-0.0357F, -6.3618F, -2.4127F, -2.4347F, 0.0F, 0.0F));

		PartDefinition cube_r58 = head.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(100, 91).addBox(-0.5F, -4.8F, -0.8F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.0357F, -6.5292F, -7.0487F, -1.7366F, 0.0F, 0.0F));

		PartDefinition cube_r59 = head.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(61, 104).addBox(-0.5F, -3.8F, -1.1F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(-0.0357F, -6.8815F, -9.4416F, -1.8413F, 0.0F, 0.0F));

		PartDefinition cube_r60 = head.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(109, 32).addBox(-0.5F, -2.6F, -1.1F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.0357F, -7.757F, -11.7833F, -1.9286F, 0.0F, 0.0F));

		PartDefinition cube_r61 = head.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(33, 100).addBox(-0.5F, -1.9F, -1.075F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(-0.0357F, -8.6181F, -13.5884F, -2.0159F, 0.0F, 0.0F));

		PartDefinition cube_r62 = head.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(12, 100).addBox(-0.5F, -1.2F, -1.575F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.0357F, -8.5517F, -14.084F, -2.234F, 0.0F, 0.0F));

		PartDefinition cube_r63 = head.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(5, 98).addBox(-0.5F, -1.5F, -1.1F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(-0.0357F, -10.0634F, -15.0623F, -2.3213F, 0.0F, 0.0F));

		PartDefinition cube_r64 = head.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(39, 88).addBox(-0.5F, -1.3962F, -3.6118F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.0357F, -9.6667F, -18.0302F, -2.4696F, 0.0F, 0.0F));

		PartDefinition cube_r65 = head.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(90, 109).addBox(-0.5F, 0.7887F, 0.7762F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.0357F, -9.6667F, -18.0302F, 2.3911F, 0.0F, 0.0F));

		PartDefinition cube_r66 = head.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(94, 25).addBox(-0.5F, -1.8533F, 1.0072F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(-0.0357F, -9.6667F, -18.0302F, 0.9861F, 0.0F, 0.0F));

		PartDefinition cube_r67 = head.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(17, 113).addBox(-0.5F, -4.3572F, -1.1313F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -9.6667F, -18.0302F, -0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r68 = head.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(103, 12).addBox(-0.5F, -1.0017F, -4.3853F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1503F)), PartPose.offsetAndRotation(-0.0357F, -9.6667F, -18.0302F, -1.3788F, 0.0F, 0.0F));

		PartDefinition cube_r69 = head.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(42, 64).addBox(-0.5F, -2.85F, -3.85F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(-0.0357F, -13.3939F, -19.2177F, 2.7663F, 0.0F, 0.0F));

		PartDefinition cube_r70 = head.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(110, 112).addBox(-0.5F, -1.85F, -0.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, -13.8531F, -18.6894F, -2.426F, 0.0F, 0.0F));

		PartDefinition cube_r71 = head.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(28, 99).addBox(-0.5F, -4.8828F, -0.3179F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(-0.0357F, -13.133F, -23.5097F, -2.0071F, 0.0F, 0.0F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0015F, -0.0737F, -3.8627F, -0.575F, -0.0006F, -0.0013F));

		PartDefinition cube_r72 = jaw.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(25, 118).mirror().addBox(-0.0748F, 0.4419F, -0.1088F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(30, 118).mirror().addBox(-0.0748F, 1.1419F, -0.1088F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.9825F, 0.7918F, -2.1915F, 1.7028F, -0.0289F, -0.0046F));

		PartDefinition cube_r73 = jaw.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(33, 91).mirror().addBox(-0.0748F, -0.8593F, -0.2209F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.9825F, 0.7918F, -2.1915F, 0.1844F, -0.0289F, -0.0046F));

		PartDefinition cube_r74 = jaw.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(67, 102).mirror().addBox(-0.0748F, -0.8258F, -1.8643F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.9825F, 0.7918F, -2.1915F, 0.2326F, -0.0638F, -0.0046F));

		PartDefinition cube_r75 = jaw.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(19, 74).mirror().addBox(-0.0177F, -0.9039F, -7.3431F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9825F, 0.7918F, -2.1915F, 0.2848F, -0.0289F, -0.0046F));

		PartDefinition cube_r76 = jaw.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(35, 118).mirror().addBox(-0.077F, 1.1684F, -1.5384F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.9825F, 0.7918F, -2.1915F, 2.3922F, -0.0291F, -0.0021F));

		PartDefinition cube_r77 = jaw.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(103, 8).mirror().addBox(-0.077F, -0.3847F, -3.7336F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.155F)).mirror(false), PartPose.offsetAndRotation(-0.9825F, 0.7918F, -2.1915F, -3.062F, -0.0291F, -0.0021F));

		PartDefinition cube_r78 = jaw.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(108, 82).mirror().addBox(-0.077F, -2.7467F, -0.405F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9825F, 0.7918F, -2.1915F, -1.4039F, -0.0291F, -0.0021F));

		PartDefinition cube_r79 = jaw.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(94, 20).mirror().addBox(-0.077F, -0.3163F, -2.0501F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9825F, 0.7918F, -2.1915F, 0.3022F, -0.064F, -0.0021F));

		PartDefinition cube_r80 = jaw.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(0, 70).mirror().addBox(-0.0198F, -0.2534F, -9.591F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9825F, 0.7918F, -2.1915F, 0.2804F, -0.0291F, -0.0021F));

		PartDefinition cube_r81 = jaw.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(105, 112).mirror().addBox(-0.6613F, 0.1791F, 2.7016F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.0311F, 1.7491F, -3.3105F, 0.0607F, -0.0525F, 0.005F));

		PartDefinition cube_r82 = jaw.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(90, 61).mirror().addBox(-0.2306F, -0.1171F, -1.1202F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.0311F, 1.7491F, -3.3105F, -0.0428F, -0.2092F, -0.0047F));

		PartDefinition cube_r83 = jaw.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(105, 101).mirror().addBox(-0.0198F, -1.015F, -10.5509F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9825F, 0.7918F, -2.1915F, 0.3676F, -0.0291F, -0.0021F));

		PartDefinition cube_r84 = jaw.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(106, 70).mirror().addBox(-0.0198F, -1.9183F, -11.8381F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9825F, 0.7918F, -2.1915F, 0.4549F, -0.0291F, -0.0021F));

		PartDefinition cube_r85 = jaw.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(59, 80).mirror().addBox(-0.0177F, -1.2169F, -12.0034F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(112, 91).mirror().addBox(-0.0177F, -1.9651F, -9.9969F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(112, 95).mirror().addBox(-0.0177F, -2.1651F, -11.4969F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.9825F, 0.7918F, -2.1915F, 0.3284F, -0.0289F, -0.0046F));

		PartDefinition cube_r86 = jaw.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(81, 7).mirror().addBox(-0.0177F, 0.0241F, -16.6768F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9825F, 0.7918F, -2.1915F, 0.2237F, -0.0289F, -0.0046F));

		PartDefinition cube_r87 = jaw.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(103, 4).mirror().addBox(-0.2858F, -0.1904F, -1.997F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.7733F, 5.0914F, -20.8414F, 0.1551F, -0.2907F, -0.0048F));

		PartDefinition cube_r88 = jaw.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(103, 0).mirror().addBox(-0.2858F, 0.0904F, -1.8711F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.7733F, 5.0914F, -20.8414F, -0.002F, -0.2907F, -0.0048F));

		PartDefinition cube_r89 = jaw.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(94, 10).mirror().addBox(-0.8537F, -0.2679F, -2.719F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(0.3266F, 5.0914F, -17.8414F, 0.1092F, 0.1892F, -0.0047F));

		PartDefinition cube_r90 = jaw.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(117, 86).mirror().addBox(-0.0177F, 12.1309F, 0.0463F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(117, 89).mirror().addBox(-0.0177F, 11.5309F, 0.0463F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(108, 63).mirror().addBox(-0.0177F, 11.1309F, -0.2537F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9825F, 0.7918F, -2.1915F, -1.286F, -0.0289F, -0.0046F));

		PartDefinition cube_r91 = jaw.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(114, 105).mirror().addBox(-0.0177F, -1.2333F, -8.3536F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.9825F, 0.7918F, -2.1915F, 0.2411F, -0.0289F, -0.0046F));

		PartDefinition cube_r92 = jaw.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(0, 115).mirror().addBox(-0.4F, -0.1754F, 3.5905F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(5, 112).mirror().addBox(-0.425F, -0.2754F, 2.1905F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.3024F, 4.2556F, -18.8296F, 0.3103F, 0.0202F, -0.3536F));

		PartDefinition cube_r93 = jaw.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(110, 10).mirror().addBox(-0.7807F, -2.0329F, -1.6502F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(57, 110).mirror().addBox(-0.7807F, -1.8329F, -0.7502F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(0.3266F, 5.0914F, -17.8414F, 0.2333F, 0.2246F, -0.3631F));

		PartDefinition cube_r94 = jaw.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(112, 87).mirror().addBox(-0.7807F, -2.264F, -2.6069F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(0.3266F, 5.0914F, -17.8414F, 0.1897F, 0.2246F, -0.3631F));

		PartDefinition cube_r95 = jaw.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(52, 108).mirror().addBox(-0.3982F, -1.8659F, -1.1784F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.7733F, 5.0914F, -20.8414F, 0.3587F, -0.2252F, -0.3631F));

		PartDefinition cube_r96 = jaw.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(24, 110).mirror().addBox(-0.3982F, -2.4348F, -2.1816F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.7733F, 5.0914F, -20.8414F, 0.7078F, -0.2252F, -0.3631F));

		PartDefinition cube_r97 = jaw.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(10, 118).mirror().addBox(-0.2248F, -0.2815F, -0.8869F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.7733F, 5.0914F, -20.2414F, 0.1532F, 0.102F, -0.0046F));

		PartDefinition cube_r98 = jaw.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(94, 15).mirror().addBox(-0.8537F, -0.677F, -2.7203F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(0.3266F, 5.0914F, -17.8414F, 0.1528F, 0.1892F, -0.0047F));

		PartDefinition cube_r99 = jaw.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(117, 92).mirror().addBox(-0.2248F, 0.0167F, -0.8707F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.7733F, 5.0914F, -20.2414F, 0.1096F, 0.102F, -0.0046F));

		PartDefinition cube_r100 = jaw.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(5, 87).mirror().addBox(-0.0177F, 2.2868F, -16.0781F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9825F, 0.7918F, -2.1915F, 0.1102F, -0.0289F, -0.0046F));

		PartDefinition cube_r101 = jaw.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(62, 110).mirror().addBox(-0.5F, -1.0F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.3861F, 4.7624F, -22.4764F, 0.5158F, -0.3782F, -0.4511F));

		PartDefinition cube_r102 = jaw.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(67, 110).mirror().addBox(-0.5F, -1.1F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.7504F, 4.7456F, -21.0155F, 0.1785F, -0.0989F, -0.3279F));

		PartDefinition cube_r103 = jaw.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(72, 110).mirror().addBox(-0.5F, -1.0F, -0.425F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(0, 111).mirror().addBox(-0.5F, -1.0F, 0.275F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.2091F, 4.4209F, -17.5063F, 0.2284F, 0.0972F, -0.3934F));

		PartDefinition cube_r104 = jaw.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(90, 61).addBox(0.2306F, -0.1171F, -1.1202F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0372F, 1.7491F, -3.3105F, -0.0428F, 0.2092F, 0.0047F));

		PartDefinition cube_r105 = jaw.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(105, 112).addBox(0.6613F, 0.1791F, 2.7016F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0372F, 1.7491F, -3.3105F, 0.0607F, 0.0525F, -0.005F));

		PartDefinition cube_r106 = jaw.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(106, 70).addBox(-0.9802F, -1.9183F, -11.8381F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -2.1915F, 0.4549F, 0.0291F, 0.0021F));

		PartDefinition cube_r107 = jaw.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(105, 101).addBox(-0.9802F, -1.015F, -10.5509F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -2.1915F, 0.3676F, 0.0291F, 0.0021F));

		PartDefinition cube_r108 = jaw.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(0, 70).addBox(-0.9802F, -0.2534F, -9.591F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -2.1915F, 0.2804F, 0.0291F, 0.0021F));

		PartDefinition cube_r109 = jaw.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(94, 20).addBox(-0.923F, -0.3163F, -2.0501F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -2.1915F, 0.3022F, 0.064F, 0.0021F));

		PartDefinition cube_r110 = jaw.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(108, 82).addBox(-0.923F, -2.7467F, -0.405F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -2.1915F, -1.4039F, 0.0291F, 0.0021F));

		PartDefinition cube_r111 = jaw.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(103, 8).addBox(-0.923F, -0.3847F, -3.7336F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -2.1915F, -3.062F, 0.0291F, 0.0021F));

		PartDefinition cube_r112 = jaw.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(35, 118).addBox(-0.923F, 1.1684F, -1.5384F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -2.1915F, 2.3922F, 0.0291F, 0.0021F));

		PartDefinition cube_r113 = jaw.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(30, 118).addBox(-0.9252F, 1.1419F, -0.1088F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F))
				.texOffs(25, 118).addBox(-0.9252F, 0.4419F, -0.1088F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -2.1915F, 1.7028F, 0.0289F, 0.0046F));

		PartDefinition cube_r114 = jaw.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(108, 63).addBox(-0.9823F, 11.1309F, -0.2537F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.143F))
				.texOffs(117, 89).addBox(-0.9823F, 11.5309F, 0.0463F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F))
				.texOffs(117, 86).addBox(-0.9823F, 12.1309F, 0.0463F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -2.1915F, -1.286F, 0.0289F, 0.0046F));

		PartDefinition cube_r115 = jaw.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(117, 92).addBox(-0.7752F, 0.0167F, -0.8707F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.705F, 5.0914F, -20.2414F, 0.1096F, -0.102F, 0.0046F));

		PartDefinition cube_r116 = jaw.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(5, 87).addBox(-0.9823F, 2.2868F, -16.0781F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -2.1915F, 0.1102F, 0.0289F, 0.0046F));

		PartDefinition cube_r117 = jaw.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(94, 10).addBox(-0.1464F, -0.2679F, -2.719F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.395F, 5.0914F, -17.8414F, 0.1092F, -0.1892F, 0.0047F));

		PartDefinition cube_r118 = jaw.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(103, 0).addBox(-0.7142F, 0.0904F, -1.8711F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.705F, 5.0914F, -20.8414F, -0.002F, 0.2907F, 0.0048F));

		PartDefinition cube_r119 = jaw.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(94, 15).addBox(-0.1464F, -0.677F, -2.7203F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.395F, 5.0914F, -17.8414F, 0.1528F, -0.1892F, 0.0047F));

		PartDefinition cube_r120 = jaw.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(10, 118).addBox(-0.7752F, -0.2815F, -0.8869F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.705F, 5.0914F, -20.2414F, 0.1532F, -0.102F, 0.0046F));

		PartDefinition cube_r121 = jaw.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(103, 4).addBox(-0.7142F, -0.1904F, -1.997F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.705F, 5.0914F, -20.8414F, 0.1551F, 0.2907F, 0.0048F));

		PartDefinition cube_r122 = jaw.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(81, 14).addBox(-0.5F, -0.5F, -4.6F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.0516F, 4.9752F, -18.2185F, 0.1538F, -0.0056F, -0.0007F));

		PartDefinition cube_r123 = jaw.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(81, 7).addBox(-0.9823F, 0.0241F, -16.6768F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -2.1915F, 0.2237F, 0.0289F, 0.0046F));

		PartDefinition cube_r124 = jaw.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(62, 110).addBox(-0.5F, -1.0F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.3177F, 4.7624F, -22.4764F, 0.5158F, 0.3782F, 0.4511F));

		PartDefinition cube_r125 = jaw.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(24, 110).addBox(-0.6018F, -2.4348F, -2.1816F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.705F, 5.0914F, -20.8414F, 0.7078F, 0.2252F, 0.3631F));

		PartDefinition cube_r126 = jaw.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(67, 110).addBox(-0.5F, -1.1F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.6821F, 4.7456F, -21.0155F, 0.1785F, 0.0989F, 0.3279F));

		PartDefinition cube_r127 = jaw.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(52, 108).addBox(-0.6018F, -1.8659F, -1.1784F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.705F, 5.0914F, -20.8414F, 0.3587F, 0.2252F, 0.3631F));

		PartDefinition cube_r128 = jaw.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(112, 87).addBox(-0.2193F, -2.264F, -2.6069F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.395F, 5.0914F, -17.8414F, 0.1897F, -0.2246F, 0.3631F));

		PartDefinition cube_r129 = jaw.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(0, 111).addBox(-0.5F, -1.0F, 0.275F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(72, 110).addBox(-0.5F, -1.0F, -0.425F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.1407F, 4.4209F, -17.5063F, 0.2284F, -0.0972F, 0.3934F));

		PartDefinition cube_r130 = jaw.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(57, 110).addBox(-0.2193F, -1.8329F, -0.7502F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(110, 10).addBox(-0.2193F, -2.0329F, -1.6502F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.395F, 5.0914F, -17.8414F, 0.2333F, -0.2246F, 0.3631F));

		PartDefinition cube_r131 = jaw.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(5, 112).addBox(-0.575F, -0.2754F, 2.1905F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(0, 115).addBox(-0.6F, -0.1754F, 3.5905F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.234F, 4.2556F, -18.8296F, 0.3103F, -0.0202F, 0.3536F));

		PartDefinition cube_r132 = jaw.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(112, 95).addBox(-0.9823F, -2.1651F, -11.4969F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(112, 91).addBox(-0.9823F, -1.9651F, -9.9969F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(59, 80).addBox(-0.9823F, -1.2169F, -12.0034F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -2.1915F, 0.3284F, 0.0289F, 0.0046F));

		PartDefinition cube_r133 = jaw.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(114, 105).addBox(-0.9823F, -1.2333F, -8.3536F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -2.1915F, 0.2411F, 0.0289F, 0.0046F));

		PartDefinition cube_r134 = jaw.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(19, 74).addBox(-0.9823F, -0.9039F, -7.3431F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -2.1915F, 0.2848F, 0.0289F, 0.0046F));

		PartDefinition cube_r135 = jaw.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(67, 102).addBox(-0.9252F, -0.8258F, -1.8643F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -2.1915F, 0.2326F, 0.0638F, 0.0046F));

		PartDefinition cube_r136 = jaw.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(33, 91).addBox(-0.9252F, -0.8593F, -0.2209F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -2.1915F, 0.1844F, 0.0289F, 0.0046F));

		PartDefinition leftFace = head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3693F, -10.615F, -35.8902F, 0.0F, 0.0175F, 0.0F));

		PartDefinition cube_r137 = leftFace.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(111, 49).addBox(-0.5F, -1.9F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.3138F, 8.7158F, 36.0163F, 0.1484F, -0.026F, -0.0034F));

		PartDefinition cube_r138 = leftFace.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(120, 110).addBox(-0.3425F, -0.8824F, 0.7698F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.1932F, 8.0078F, 34.5006F, -0.4276F, -0.026F, -0.0034F));

		PartDefinition cube_r139 = leftFace.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(15, 117).addBox(-0.3425F, -1.9424F, -0.8229F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.1932F, 8.0078F, 34.5006F, -1.5184F, -0.026F, -0.0034F));

		PartDefinition cube_r140 = leftFace.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(116, 49).addBox(-0.3425F, -0.6148F, -2.011F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.1932F, 8.0078F, 34.5006F, -2.4521F, -0.026F, -0.0034F));

		PartDefinition cube_r141 = leftFace.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(103, 16).addBox(-0.3425F, -2.5317F, -1.0629F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.093F)), PartPose.offsetAndRotation(0.1932F, 8.0078F, 34.5006F, 1.8239F, -0.026F, -0.0034F));

		PartDefinition cube_r142 = leftFace.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(106, 74).addBox(-0.5F, 0.0F, -1.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.086F))
				.texOffs(73, 106).addBox(-0.5F, -0.5F, -0.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(0.3598F, 8.0864F, 34.1622F, -2.8885F, -0.026F, -0.0034F));

		PartDefinition cube_r143 = leftFace.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(115, 24).addBox(-0.3925F, 0.1198F, -0.5939F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(114, 109).addBox(-0.6675F, 0.1198F, -0.5939F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(0.1932F, 8.0078F, 34.5006F, 2.7751F, -0.026F, -0.0034F));

		PartDefinition cube_r144 = leftFace.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(45, 120).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.3122F, 6.5717F, 35.7973F, 2.7402F, -0.026F, -0.0034F));

		PartDefinition cube_r145 = leftFace.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(97, 80).addBox(-0.4997F, -0.9975F, -1.694F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.5497F, 10.2307F, 34.8779F, 0.4232F, 0.0F, 0.0F));

		PartDefinition cube_r146 = leftFace.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(117, 27).addBox(-0.5F, -0.7F, 0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F))
				.texOffs(97, 75).addBox(-0.5F, -0.5F, -1.3F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.55F, 10.0561F, 34.7757F, 0.2225F, 0.0F, 0.0F));

		PartDefinition cube_r147 = leftFace.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(115, 16).addBox(-0.5F, -1.7F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.55F, 9.8203F, 36.7597F, 1.0908F, 0.0F, 0.0F));

		PartDefinition cube_r148 = leftFace.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(95, 107).addBox(-0.4997F, -1.7694F, -0.5194F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.296F)), PartPose.offsetAndRotation(0.5497F, 10.2307F, 34.8779F, 1.693F, 0.0F, 0.0F));

		PartDefinition cube_r149 = leftFace.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(105, 97).addBox(-0.818F, 3.9477F, -13.9978F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4747F, -1.8408F, 12.9496F, 2.2808F, -0.0239F, -0.066F));

		PartDefinition cube_r150 = leftFace.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(117, 67).addBox(-0.8F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.7607F, 6.0478F, 32.9409F, -2.7601F, 0.0465F, 0.0207F));

		PartDefinition cube_r151 = leftFace.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(47, 117).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.3818F, 5.5855F, 32.6365F, 2.1618F, 0.0948F, -0.1013F));

		PartDefinition cube_r152 = leftFace.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(42, 117).addBox(-0.5F, -0.5F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.342F, 5.5269F, 32.283F, 0.8092F, 0.0948F, -0.1013F));

		PartDefinition cube_r153 = leftFace.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(100, 98).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.342F, 5.5269F, 32.283F, 1.2019F, 0.0948F, -0.1013F));

		PartDefinition cube_r154 = leftFace.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(95, 100).addBox(-0.5F, -0.9713F, -0.5476F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.0598F, 4.8201F, 30.0816F, 1.368F, -0.0762F, -0.0661F));

		PartDefinition cube_r155 = leftFace.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(27, 114).addBox(-0.5F, -2.5232F, -0.639F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.0598F, 4.8201F, 30.0816F, 1.2458F, -0.0762F, -0.0661F));

		PartDefinition cube_r156 = leftFace.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(109, 41).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.2259F, 3.863F, 25.7364F, 1.5478F, -0.0239F, -0.066F));

		PartDefinition cube_r157 = leftFace.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(106, 53).addBox(-0.5F, -0.375F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.3252F, 4.6904F, 23.8768F, 1.3733F, -0.0239F, -0.066F));

		PartDefinition cube_r158 = leftFace.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(22, 114).addBox(-0.818F, 9.9947F, -8.3419F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4747F, -1.8408F, 12.9496F, 1.7223F, -0.0239F, -0.066F));

		PartDefinition cube_r159 = leftFace.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(110, 6).addBox(-0.818F, 10.4226F, -6.7096F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.4747F, -1.8408F, 12.9496F, 1.5391F, -0.0239F, -0.066F));

		PartDefinition cube_r160 = leftFace.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(84, 42).addBox(-0.818F, 0.8487F, -16.6984F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.198F))
				.texOffs(105, 116).addBox(-0.818F, 1.6219F, -21.7357F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.4747F, -1.8408F, 12.9496F, 2.499F, -0.0239F, -0.066F));

		PartDefinition cube_r161 = leftFace.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(0, 58).addBox(-0.818F, -2.0412F, -22.734F, 1.0F, 1.0F, 10.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.4747F, -1.8408F, 12.9496F, 2.6735F, -0.0239F, -0.066F));

		PartDefinition cube_r162 = leftFace.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(100, 116).addBox(-0.7825F, -0.7418F, -0.2515F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(1.0779F, -1.4012F, 13.5674F, -0.5222F, -0.0702F, -0.142F));

		PartDefinition cube_r163 = leftFace.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(102, 33).addBox(-0.5014F, -0.8899F, -0.9481F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.5019F, -1.5942F, 12.8271F, -0.5807F, 0.2516F, -0.3353F));

		PartDefinition cube_r164 = leftFace.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(84, 48).addBox(-0.125F, -0.525F, -1.25F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.1762F, -0.8346F, 14.8779F, -0.5331F, -0.1834F, 0.0835F));

		PartDefinition cube_r165 = leftFace.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(5, 80).addBox(-0.818F, -0.6277F, 2.5685F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.4747F, -1.8408F, 12.9496F, -0.5291F, -0.0239F, -0.066F));

		PartDefinition cube_r166 = leftFace.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(101, 64).addBox(-0.818F, -1.0325F, 2.0582F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.4747F, -1.8408F, 12.9496F, -0.7037F, -0.0239F, -0.066F));

		PartDefinition cube_r167 = leftFace.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(101, 85).addBox(-0.818F, -1.8479F, 2.7866F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4747F, -1.8408F, 12.9496F, -0.9218F, -0.0239F, -0.066F));

		PartDefinition cube_r168 = leftFace.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(83, 116).addBox(-0.818F, -5.5046F, -0.8303F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.4747F, -1.8408F, 12.9496F, -2.2745F, -0.0239F, -0.066F));

		PartDefinition cube_r169 = leftFace.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(64, 93).addBox(-0.818F, -0.0321F, -7.0871F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.196F))
				.texOffs(102, 41).addBox(-0.818F, -0.6321F, -7.0871F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.4747F, -1.8408F, 12.9496F, 2.5252F, -0.0239F, -0.066F));

		PartDefinition cube_r170 = leftFace.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(38, 109).addBox(-0.5508F, -1.9145F, -0.1851F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.5019F, -1.5942F, 12.8271F, 2.2058F, 0.1019F, -0.5201F));

		PartDefinition cube_r171 = leftFace.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(33, 109).addBox(-0.5099F, -1.6961F, -0.8742F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.5019F, -1.5942F, 12.8271F, 2.3345F, 0.0668F, -0.546F));

		PartDefinition cube_r172 = leftFace.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(85, 109).addBox(-0.8517F, -1.7879F, -0.7702F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(1.0779F, -1.4012F, 13.5674F, 2.3094F, -0.1791F, -0.3007F));

		PartDefinition cube_r173 = leftFace.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(80, 109).addBox(-0.5F, -1.4F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.7131F, -0.3671F, 14.2573F, 2.2985F, -0.2499F, -0.2231F));

		PartDefinition cube_r174 = leftFace.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(53, 114).addBox(-0.35F, -1.2261F, -0.3513F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.4232F, 0.373F, 15.0729F, 2.4875F, -0.1914F, -0.2895F));

		PartDefinition cube_r175 = leftFace.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(114, 40).addBox(-0.475F, -1.1261F, -1.1013F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(37, 114).addBox(-0.5F, -0.9261F, -1.8763F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.3982F, 0.373F, 15.1979F, 2.4875F, -0.1914F, -0.2895F));

		PartDefinition cube_r176 = leftFace.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(114, 36).addBox(-0.5F, -1.0464F, -2.5775F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(114, 32).addBox(-0.5F, -1.0464F, -3.2775F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(32, 114).addBox(-0.5F, -0.9464F, -3.9775F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.3982F, 0.373F, 15.1979F, 2.5748F, -0.1914F, -0.2895F));

		PartDefinition cube_r177 = leftFace.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(117, 3).addBox(-0.5F, -0.9F, -6.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(117, 0).addBox(-0.5F, -0.95F, -5.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(78, 114).addBox(-0.5F, -1.0F, -4.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(73, 114).addBox(-0.5F, -1.0F, -3.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(68, 114).addBox(-0.5F, -1.0F, -1.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(63, 114).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.3368F, 3.757F, 20.8213F, 2.6561F, -0.0239F, -0.066F));

		PartDefinition cube_r178 = leftFace.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(58, 114).addBox(-0.5F, -0.9F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.3373F, 3.2071F, 19.2891F, 2.6124F, -0.0239F, -0.066F));

		PartDefinition cube_r179 = leftFace.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(81, 21).addBox(-0.818F, -1.0883F, -10.6402F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4747F, -1.8408F, 12.9496F, 2.7084F, -0.0239F, -0.066F));

		PartDefinition cube_r180 = leftFace.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(86, 79).addBox(-0.818F, -0.5115F, -10.6402F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.19F))
				.texOffs(66, 87).addBox(-0.818F, -1.1115F, -10.6402F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.4747F, -1.8408F, 12.9496F, 2.595F, -0.0239F, -0.066F));

		PartDefinition cube_r181 = leftFace.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(90, 98).addBox(-0.85F, -2.5F, -0.85F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.1753F, 3.8483F, 29.1257F, 1.3753F, -0.0991F, -0.3849F));

		PartDefinition cube_r182 = leftFace.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(108, 20).addBox(-0.85F, -0.15F, -0.85F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.1353F, 4.3569F, 31.4196F, 1.3428F, -0.1122F, -0.3821F));

		PartDefinition cube_r183 = leftFace.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(110, 116).addBox(-0.85F, -0.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.2474F, 2.6945F, 24.9973F, 0.2812F, -1.2847F, 0.864F));

		PartDefinition cube_r184 = leftFace.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(47, 108).addBox(-0.85F, -0.5F, -0.85F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.2415F, 2.7997F, 25.331F, 1.2938F, -0.1316F, -0.377F));

		PartDefinition cube_r185 = leftFace.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(54, 50).addBox(-0.818F, -1.4547F, -15.6188F, 1.0F, 1.0F, 11.0F, new CubeDeformation(-0.193F))
				.texOffs(86, 73).addBox(-0.818F, -2.0547F, -13.9938F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.4747F, -1.8408F, 12.9496F, 2.8044F, -0.0239F, -0.066F));

		PartDefinition cube_r186 = leftFace.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(100, 105).addBox(-0.8F, -0.7F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.6952F, 7.4222F, 36.5853F, -0.5585F, -0.3789F, 0.2173F));

		PartDefinition cube_r187 = leftFace.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(92, 85).addBox(-0.818F, -1.4753F, -13.202F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.4747F, -1.8408F, 12.9496F, 2.6299F, -0.0239F, -0.066F));

		PartDefinition cube_r188 = leftFace.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(120, 113).addBox(-0.5F, -0.5F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.3914F, 8.2292F, 32.8878F, -1.9809F, -0.0256F, -0.0057F));

		PartDefinition cube_r189 = leftFace.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(115, 115).addBox(-0.5F, -0.9F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.3914F, 8.2292F, 32.8878F, -0.4101F, -0.0256F, -0.0057F));

		PartDefinition cube_r190 = leftFace.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(115, 112).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.3876F, 7.3353F, 32.8429F, 0.8553F, -0.026F, -0.0034F));

		PartDefinition cube_r191 = leftFace.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(93, 120).addBox(-0.3425F, -0.4271F, 0.502F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.1978F, 7.877F, 34.2322F, 1.9897F, -0.026F, -0.0034F));

		PartDefinition cube_r192 = leftFace.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(116, 46).addBox(-0.5F, -0.9F, -1.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F))
				.texOffs(5, 116).addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.3538F, 6.4034F, 34.098F, -3.0019F, -0.026F, -0.0034F));

		PartDefinition cube_r193 = leftFace.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(107, 105).addBox(-0.7F, -0.625F, -1.675F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5393F, 9.4963F, 37.2215F, -1.9479F, -0.2318F, -0.3831F));

		PartDefinition rightFace = head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2979F, -10.615F, -35.8902F, 0.0F, -0.0175F, 0.0F));

		PartDefinition cube_r194 = rightFace.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(111, 49).mirror().addBox(-0.5F, -1.9F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.3138F, 8.7158F, 36.0163F, 0.1484F, 0.026F, 0.0034F));

		PartDefinition cube_r195 = rightFace.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(120, 110).mirror().addBox(-0.6575F, -0.8824F, 0.7698F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(-0.1932F, 8.0078F, 34.5006F, -0.4276F, 0.026F, 0.0034F));

		PartDefinition cube_r196 = rightFace.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(15, 117).mirror().addBox(-0.6575F, -1.9424F, -0.8229F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.1932F, 8.0078F, 34.5006F, -1.5184F, 0.026F, 0.0034F));

		PartDefinition cube_r197 = rightFace.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(116, 49).mirror().addBox(-0.6575F, -0.6148F, -2.011F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.1932F, 8.0078F, 34.5006F, -2.4521F, 0.026F, 0.0034F));

		PartDefinition cube_r198 = rightFace.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(103, 16).mirror().addBox(-0.6575F, -2.5317F, -1.0629F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.093F)).mirror(false), PartPose.offsetAndRotation(-0.1932F, 8.0078F, 34.5006F, 1.8239F, 0.026F, 0.0034F));

		PartDefinition cube_r199 = rightFace.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(106, 74).mirror().addBox(-0.5F, 0.0F, -1.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.086F)).mirror(false)
				.texOffs(73, 106).mirror().addBox(-0.5F, -0.5F, -0.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(-0.3598F, 8.0864F, 34.1622F, -2.8885F, 0.026F, 0.0034F));

		PartDefinition cube_r200 = rightFace.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(115, 24).mirror().addBox(-0.6075F, 0.1198F, -0.5939F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(114, 109).mirror().addBox(-0.3325F, 0.1198F, -0.5939F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.25F)).mirror(false), PartPose.offsetAndRotation(-0.1932F, 8.0078F, 34.5006F, 2.7751F, 0.026F, 0.0034F));

		PartDefinition cube_r201 = rightFace.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(45, 120).mirror().addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.3122F, 6.5717F, 35.7973F, 2.7402F, 0.026F, 0.0034F));

		PartDefinition cube_r202 = rightFace.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(97, 80).mirror().addBox(-0.5003F, -0.9975F, -1.694F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.5497F, 10.2307F, 34.8779F, 0.4232F, 0.0F, 0.0F));

		PartDefinition cube_r203 = rightFace.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(117, 27).mirror().addBox(-0.5F, -0.7F, 0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false)
				.texOffs(97, 75).mirror().addBox(-0.5F, -0.5F, -1.3F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.55F, 10.0561F, 34.7757F, 0.2225F, 0.0F, 0.0F));

		PartDefinition cube_r204 = rightFace.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(115, 16).mirror().addBox(-0.5F, -1.7F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.55F, 9.8203F, 36.7597F, 1.0908F, 0.0F, 0.0F));

		PartDefinition cube_r205 = rightFace.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(95, 107).mirror().addBox(-0.5003F, -1.7694F, -0.5194F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.296F)).mirror(false), PartPose.offsetAndRotation(-0.5497F, 10.2307F, 34.8779F, 1.693F, 0.0F, 0.0F));

		PartDefinition cube_r206 = rightFace.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(105, 97).mirror().addBox(-0.182F, 3.9477F, -13.9978F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.4747F, -1.8408F, 12.9496F, 2.2808F, 0.0239F, 0.066F));

		PartDefinition cube_r207 = rightFace.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(117, 67).mirror().addBox(-0.2F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.7607F, 6.0478F, 32.9409F, -2.7601F, -0.0465F, -0.0207F));

		PartDefinition cube_r208 = rightFace.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(47, 117).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.3818F, 5.5855F, 32.6365F, 2.1618F, -0.0948F, 0.1013F));

		PartDefinition cube_r209 = rightFace.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(42, 117).mirror().addBox(-0.5F, -0.5F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.342F, 5.5269F, 32.283F, 0.8092F, -0.0948F, 0.1013F));

		PartDefinition cube_r210 = rightFace.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(100, 98).mirror().addBox(-0.5F, -4.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.342F, 5.5269F, 32.283F, 1.2019F, -0.0948F, 0.1013F));

		PartDefinition cube_r211 = rightFace.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(95, 100).mirror().addBox(-0.5F, -0.9713F, -0.5476F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.0598F, 4.8201F, 30.0816F, 1.368F, 0.0762F, 0.0661F));

		PartDefinition cube_r212 = rightFace.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(27, 114).mirror().addBox(-0.5F, -2.5232F, -0.639F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.0598F, 4.8201F, 30.0816F, 1.2458F, 0.0762F, 0.0661F));

		PartDefinition cube_r213 = rightFace.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(109, 41).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.2259F, 3.863F, 25.7364F, 1.5478F, 0.0239F, 0.066F));

		PartDefinition cube_r214 = rightFace.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(106, 53).mirror().addBox(-0.5F, -0.375F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.3252F, 4.6904F, 23.8768F, 1.3733F, 0.0239F, 0.066F));

		PartDefinition cube_r215 = rightFace.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(22, 114).mirror().addBox(-0.182F, 9.9947F, -8.3419F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.4747F, -1.8408F, 12.9496F, 1.7223F, 0.0239F, 0.066F));

		PartDefinition cube_r216 = rightFace.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(110, 6).mirror().addBox(-0.182F, 10.4226F, -6.7096F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.4747F, -1.8408F, 12.9496F, 1.5391F, 0.0239F, 0.066F));

		PartDefinition cube_r217 = rightFace.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(84, 42).mirror().addBox(-0.182F, 0.8487F, -16.6984F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(105, 116).mirror().addBox(-0.182F, 1.6219F, -21.7357F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.4747F, -1.8408F, 12.9496F, 2.499F, 0.0239F, 0.066F));

		PartDefinition cube_r218 = rightFace.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(0, 58).mirror().addBox(-0.182F, -2.0412F, -22.734F, 1.0F, 1.0F, 10.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.4747F, -1.8408F, 12.9496F, 2.6735F, 0.0239F, 0.066F));

		PartDefinition cube_r219 = rightFace.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(100, 116).mirror().addBox(-0.2175F, -0.7418F, -0.2515F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-1.0779F, -1.4012F, 13.5674F, -0.5222F, 0.0702F, 0.142F));

		PartDefinition cube_r220 = rightFace.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(102, 33).mirror().addBox(-0.4986F, -0.8899F, -0.9481F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.5019F, -1.5942F, 12.8271F, -0.5807F, -0.2516F, 0.3353F));

		PartDefinition cube_r221 = rightFace.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(84, 48).mirror().addBox(-0.875F, -0.525F, -1.25F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.1762F, -0.8346F, 14.8779F, -0.5331F, 0.1834F, -0.0835F));

		PartDefinition cube_r222 = rightFace.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(5, 80).mirror().addBox(-0.182F, -0.6277F, 2.5685F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.4747F, -1.8408F, 12.9496F, -0.5291F, 0.0239F, 0.066F));

		PartDefinition cube_r223 = rightFace.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(101, 64).mirror().addBox(-0.182F, -1.0325F, 2.0582F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.4747F, -1.8408F, 12.9496F, -0.7037F, 0.0239F, 0.066F));

		PartDefinition cube_r224 = rightFace.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(101, 85).mirror().addBox(-0.182F, -1.8479F, 2.7866F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4747F, -1.8408F, 12.9496F, -0.9218F, 0.0239F, 0.066F));

		PartDefinition cube_r225 = rightFace.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(83, 116).mirror().addBox(-0.182F, -5.5046F, -0.8303F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.4747F, -1.8408F, 12.9496F, -2.2745F, 0.0239F, 0.066F));

		PartDefinition cube_r226 = rightFace.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(64, 93).mirror().addBox(-0.182F, -0.0321F, -7.0871F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.196F)).mirror(false)
				.texOffs(102, 41).mirror().addBox(-0.182F, -0.6321F, -7.0871F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.4747F, -1.8408F, 12.9496F, 2.5252F, 0.0239F, 0.066F));

		PartDefinition cube_r227 = rightFace.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(38, 109).mirror().addBox(-0.4492F, -1.9145F, -0.1851F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.5019F, -1.5942F, 12.8271F, 2.2058F, -0.1019F, 0.5201F));

		PartDefinition cube_r228 = rightFace.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(33, 109).mirror().addBox(-0.4901F, -1.6961F, -0.8742F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.5019F, -1.5942F, 12.8271F, 2.3345F, -0.0668F, 0.546F));

		PartDefinition cube_r229 = rightFace.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(85, 109).mirror().addBox(-0.1483F, -1.7879F, -0.7702F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-1.0779F, -1.4012F, 13.5674F, 2.3094F, 0.1791F, 0.3007F));

		PartDefinition cube_r230 = rightFace.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(80, 109).mirror().addBox(-0.5F, -1.4F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.7131F, -0.3671F, 14.2573F, 2.2985F, 0.2499F, 0.2231F));

		PartDefinition cube_r231 = rightFace.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(53, 114).mirror().addBox(-0.65F, -1.2261F, -0.3513F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.4232F, 0.373F, 15.0729F, 2.4875F, 0.1914F, 0.2895F));

		PartDefinition cube_r232 = rightFace.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(114, 40).mirror().addBox(-0.525F, -1.1261F, -1.1013F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(37, 114).mirror().addBox(-0.5F, -0.9261F, -1.8763F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.3982F, 0.373F, 15.1979F, 2.4875F, 0.1914F, 0.2895F));

		PartDefinition cube_r233 = rightFace.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(114, 36).mirror().addBox(-0.5F, -1.0464F, -2.5775F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(114, 32).mirror().addBox(-0.5F, -1.0464F, -3.2775F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(32, 114).mirror().addBox(-0.5F, -0.9464F, -3.9775F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.3982F, 0.373F, 15.1979F, 2.5748F, 0.1914F, 0.2895F));

		PartDefinition cube_r234 = rightFace.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(117, 3).mirror().addBox(-0.5F, -0.9F, -6.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(117, 0).mirror().addBox(-0.5F, -0.95F, -5.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(78, 114).mirror().addBox(-0.5F, -1.0F, -4.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(73, 114).mirror().addBox(-0.5F, -1.0F, -3.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(68, 114).mirror().addBox(-0.5F, -1.0F, -1.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(63, 114).mirror().addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.3368F, 3.757F, 20.8213F, 2.6561F, 0.0239F, 0.066F));

		PartDefinition cube_r235 = rightFace.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(58, 114).mirror().addBox(-0.5F, -0.9F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.3373F, 3.2071F, 19.2891F, 2.6124F, 0.0239F, 0.066F));

		PartDefinition cube_r236 = rightFace.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(81, 21).mirror().addBox(-0.182F, -1.0883F, -10.6402F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.4747F, -1.8408F, 12.9496F, 2.7084F, 0.0239F, 0.066F));

		PartDefinition cube_r237 = rightFace.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(86, 79).mirror().addBox(-0.182F, -0.5115F, -10.6402F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.19F)).mirror(false)
				.texOffs(66, 87).mirror().addBox(-0.182F, -1.1115F, -10.6402F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.4747F, -1.8408F, 12.9496F, 2.595F, 0.0239F, 0.066F));

		PartDefinition cube_r238 = rightFace.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(90, 98).mirror().addBox(-0.15F, -2.5F, -0.85F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-0.1753F, 3.8483F, 29.1257F, 1.3753F, 0.0991F, 0.3849F));

		PartDefinition cube_r239 = rightFace.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(108, 20).mirror().addBox(-0.15F, -0.15F, -0.85F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-0.1353F, 4.3569F, 31.4196F, 1.3428F, 0.1122F, 0.3821F));

		PartDefinition cube_r240 = rightFace.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(110, 116).mirror().addBox(-0.15F, -0.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-0.2474F, 2.6945F, 24.9973F, 0.2812F, 1.2847F, -0.864F));

		PartDefinition cube_r241 = rightFace.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(47, 108).mirror().addBox(-0.15F, -0.5F, -0.85F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-0.2415F, 2.7997F, 25.331F, 1.2938F, 0.1316F, 0.377F));

		PartDefinition cube_r242 = rightFace.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(54, 50).mirror().addBox(-0.182F, -1.4547F, -15.6188F, 1.0F, 1.0F, 11.0F, new CubeDeformation(-0.193F)).mirror(false)
				.texOffs(86, 73).mirror().addBox(-0.182F, -2.0547F, -13.9938F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.4747F, -1.8408F, 12.9496F, 2.8044F, 0.0239F, 0.066F));

		PartDefinition cube_r243 = rightFace.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(100, 105).mirror().addBox(-0.2F, -0.7F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.6952F, 7.4222F, 36.5853F, -0.5585F, 0.3789F, -0.2173F));

		PartDefinition cube_r244 = rightFace.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(92, 85).mirror().addBox(-0.182F, -1.4753F, -13.202F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.4747F, -1.8408F, 12.9496F, 2.6299F, 0.0239F, 0.066F));

		PartDefinition cube_r245 = rightFace.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(120, 113).mirror().addBox(-0.5F, -0.5F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.3914F, 8.2292F, 32.8878F, -1.9809F, 0.0256F, 0.0057F));

		PartDefinition cube_r246 = rightFace.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(115, 115).mirror().addBox(-0.5F, -0.9F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.3914F, 8.2292F, 32.8878F, -0.4101F, 0.0256F, 0.0057F));

		PartDefinition cube_r247 = rightFace.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(115, 112).mirror().addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.3876F, 7.3353F, 32.8429F, 0.8553F, 0.026F, 0.0034F));

		PartDefinition cube_r248 = rightFace.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(93, 120).mirror().addBox(-0.6575F, -0.4271F, 0.502F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.1978F, 7.877F, 34.2322F, 1.9897F, 0.026F, 0.0034F));

		PartDefinition cube_r249 = rightFace.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(116, 46).mirror().addBox(-0.5F, -0.9F, -1.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false)
				.texOffs(5, 116).mirror().addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.3538F, 6.4034F, 34.098F, -3.0019F, 0.026F, 0.0034F));

		PartDefinition cube_r250 = rightFace.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(107, 105).mirror().addBox(-0.3F, -0.625F, -1.675F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.5393F, 9.4963F, 37.2215F, -1.9479F, 0.2318F, 0.3831F));

		PartDefinition leftwing1 = chest1.addOrReplaceChild("leftwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(3.2854F, 3.8561F, 1.5019F, 2.325F, -0.7478F, -1.5148F));

		PartDefinition cube_r251 = leftwing1.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(100, 109).addBox(0.1F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.8925F, -0.548F, -0.212F, -1.1373F, 0.4249F, 0.1885F));

		PartDefinition cube_r252 = leftwing1.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(90, 67).addBox(-1.5F, -0.4F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(7.8857F, 0.129F, -1.8464F, -1.1532F, 0.3375F, 0.1459F));

		PartDefinition cube_r253 = leftwing1.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(79, 58).addBox(0.0F, 0.0F, -0.5F, 6.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(4.8925F, -0.548F, -0.212F, -1.159F, 0.2975F, 0.1274F));

		PartDefinition cube_r254 = leftwing1.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(84, 54).addBox(-2.5F, -0.7F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(2.3435F, -0.5682F, -0.163F, -1.1611F, 0.2815F, 0.1201F));

		PartDefinition cube_r255 = leftwing1.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(119, 104).addBox(-0.275F, -1.225F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F))
				.texOffs(119, 101).addBox(-0.275F, -0.525F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.7468F, -1.0001F, 0.8796F, -1.1695F, -0.2013F, -0.0846F));

		PartDefinition cube_r256 = leftwing1.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(120, 15).addBox(0.975F, -1.025F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F))
				.texOffs(110, 0).addBox(-0.025F, -1.025F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.8827F, -0.7926F, 0.3786F, -1.0751F, 0.6358F, 0.3107F));

		PartDefinition cube_r257 = leftwing1.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(15, 120).addBox(0.175F, 0.175F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.3159F, -0.6508F, 0.0364F, -1.1767F, -0.0806F, -0.0335F));

		PartDefinition cube_r258 = leftwing1.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(90, 114).addBox(-0.1F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0698F, -0.8267F, 0.4611F, -0.879F, -0.9275F, -0.5853F));

		PartDefinition cube_r259 = leftwing1.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(108, 25).addBox(-0.8F, -1.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.746F, -0.6893F, 0.1293F, 1.0483F, 0.6968F, 2.7876F));

		PartDefinition cube_r260 = leftwing1.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(82, 119).addBox(-0.4F, -0.4F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(1.0694F, -0.0167F, -1.4946F, -0.3611F, 1.1494F, 1.1784F));

		PartDefinition cube_r261 = leftwing1.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(20, 118).addBox(-0.5F, -0.3F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.8216F, -0.2394F, -0.957F, -1.0121F, 0.7642F, 0.4082F));

		PartDefinition leftwing2 = leftwing1.addOrReplaceChild("leftwing2", CubeListBuilder.create().texOffs(76, 17).addBox(-1.3789F, -0.0386F, -0.1429F, 1.0F, 15.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.026F, 0.2515F, -3.0399F, -2.3184F, -0.1747F, -2.7307F));

		PartDefinition cube_r262 = leftwing2.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(34, 74).addBox(-0.5F, -7.5F, -0.5F, 1.0F, 15.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.1789F, 7.4614F, -0.4429F, 0.0F, 0.0F, 0.0175F));

		PartDefinition cube_r263 = leftwing2.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(48, 94).addBox(-1.5825F, -7.2336F, -0.5694F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.4364F, 14.9119F, 0.461F, 0.0F, -1.5708F, 0.2531F));

		PartDefinition cube_r264 = leftwing2.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(95, 117).addBox(-1.5825F, -0.7179F, -0.5068F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.4364F, 14.9119F, 0.461F, 0.0F, -1.5708F, 0.3927F));

		PartDefinition leftwing3 = leftwing2.addOrReplaceChild("leftwing3", CubeListBuilder.create().texOffs(50, 81).addBox(-1.1096F, 0.6238F, 0.049F, 1.0F, 11.0F, 1.0F, new CubeDeformation(-0.11F))
				.texOffs(81, 73).addBox(-0.6096F, 0.6238F, 0.049F, 1.0F, 11.0F, 1.0F, new CubeDeformation(-0.115F)), PartPose.offsetAndRotation(-0.3088F, 14.8866F, -0.6467F, -0.1135F, 0.0825F, 0.4156F));

		PartDefinition cube_r265 = leftwing3.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(106, 78).addBox(-0.2F, -0.8F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(-0.6096F, 0.9238F, 0.549F, 0.0F, 0.0F, -0.48F));

		PartDefinition lefthand2 = leftwing3.addOrReplaceChild("lefthand2", CubeListBuilder.create().texOffs(27, 44).addBox(-1.0495F, -0.3636F, -0.0678F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0596F, 11.2678F, -0.0195F, 0.0392F, -0.3407F, -0.0537F));

		PartDefinition leftwing4 = leftwing3.addOrReplaceChild("leftwing4", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.8355F, 10.7323F, 0.6227F, 1.5903F, 0.0799F, -0.4823F));

		PartDefinition cube_r266 = leftwing4.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(0, 0).addBox(-0.425F, -0.55F, -9.5F, 1.0F, 1.0F, 20.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.3799F, -0.0164F, 8.846F, 0.0F, 0.0F, 0.6981F));

		PartDefinition leftwing5 = leftwing4.addOrReplaceChild("leftwing5", CubeListBuilder.create().texOffs(43, 0).addBox(-0.3057F, -0.7945F, -0.1036F, 1.0F, 1.0F, 15.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.6412F, 0.0909F, 19.1417F, 0.1793F, 0.176F, 0.7383F));

		PartDefinition leftwing6 = leftwing5.addOrReplaceChild("leftwing6", CubeListBuilder.create().texOffs(0, 44).addBox(-0.1991F, -0.8283F, -0.087F, 1.0F, 1.0F, 12.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.1295F, 0.0676F, 14.7709F, 0.1924F, -0.0112F, -0.0577F));

		PartDefinition leftwing7 = leftwing6.addOrReplaceChild("leftwing7", CubeListBuilder.create().texOffs(54, 63).addBox(0.0972F, -0.5773F, 0.0002F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.355F, -0.2506F, 11.6945F, 0.0865F, 0.0005F, -0.0114F));

		PartDefinition rightwing1 = chest1.addOrReplaceChild("rightwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.3569F, 3.8561F, 1.5019F, 0.3038F, 1.0617F, -0.5602F));

		PartDefinition cube_r267 = rightwing1.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(107, 109).addBox(-2.1F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8925F, -0.548F, -0.212F, -1.1373F, -0.4249F, -0.1885F));

		PartDefinition cube_r268 = rightwing1.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(94, 30).addBox(-2.5F, -0.4F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-7.8857F, 0.129F, -1.8464F, -1.1532F, -0.3375F, -0.1459F));

		PartDefinition cube_r269 = rightwing1.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(81, 70).addBox(-6.0F, 0.0F, -0.5F, 6.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-4.8925F, -0.548F, -0.212F, -1.159F, -0.2975F, -0.1274F));

		PartDefinition cube_r270 = rightwing1.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(89, 34).addBox(-2.5F, -0.7F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-2.3435F, -0.5682F, -0.163F, -1.1611F, -0.2815F, -0.1201F));

		PartDefinition cube_r271 = rightwing1.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(119, 107).addBox(-0.725F, -1.225F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F))
				.texOffs(105, 119).addBox(-0.725F, -0.525F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.7468F, -1.0001F, 0.8796F, -1.1695F, 0.2013F, 0.0846F));

		PartDefinition cube_r272 = rightwing1.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(40, 120).addBox(-1.975F, -1.025F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F))
				.texOffs(110, 3).addBox(-1.975F, -1.025F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.8827F, -0.7926F, 0.3786F, -1.0751F, -0.6358F, -0.3107F));

		PartDefinition cube_r273 = rightwing1.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(120, 23).addBox(-1.175F, 0.175F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.3159F, -0.6508F, 0.0364F, -1.1767F, 0.0806F, 0.0335F));

		PartDefinition cube_r274 = rightwing1.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(115, 6).addBox(-0.9F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0698F, -0.8267F, 0.4611F, -0.879F, 0.9275F, 0.5853F));

		PartDefinition cube_r275 = rightwing1.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(109, 46).addBox(-1.2F, -1.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.746F, -0.6893F, 0.1293F, 1.0483F, -0.6968F, -2.7876F));

		PartDefinition cube_r276 = rightwing1.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(100, 119).addBox(-0.6F, -0.4F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-1.0694F, -0.0167F, -1.4946F, -0.3611F, -1.1494F, -1.1784F));

		PartDefinition cube_r277 = rightwing1.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(118, 20).addBox(-0.5F, -0.3F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.8216F, -0.2394F, -0.957F, -1.0121F, -0.7642F, -0.4082F));

		PartDefinition rightwing2 = rightwing1.addOrReplaceChild("rightwing2", CubeListBuilder.create().texOffs(76, 70).addBox(0.3789F, -0.0386F, -0.1429F, 1.0F, 15.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.026F, 0.2515F, -3.0399F, -2.3056F, -0.0514F, 2.9369F));

		PartDefinition cube_r278 = rightwing2.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(76, 0).addBox(-0.5F, -7.5F, -0.5F, 1.0F, 15.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.1789F, 7.4614F, -0.4429F, 0.0F, 0.0F, -0.0175F));

		PartDefinition cube_r279 = rightwing2.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(23, 95).addBox(0.5825F, -7.2336F, -0.5694F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(-0.4364F, 14.9119F, 0.461F, 0.0F, 1.5708F, -0.2531F));

		PartDefinition cube_r280 = rightwing2.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(117, 98).addBox(0.5825F, -0.7179F, -0.5068F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(-0.4364F, 14.9119F, 0.461F, 0.0F, 1.5708F, -0.3927F));

		PartDefinition rightwing3 = rightwing2.addOrReplaceChild("rightwing3", CubeListBuilder.create().texOffs(18, 82).addBox(0.1096F, 0.6238F, 0.049F, 1.0F, 11.0F, 1.0F, new CubeDeformation(-0.11F))
				.texOffs(23, 82).addBox(-0.3904F, 0.6238F, 0.049F, 1.0F, 11.0F, 1.0F, new CubeDeformation(-0.115F)), PartPose.offsetAndRotation(0.3088F, 14.8866F, -0.6467F, -0.1098F, -0.0874F, -0.4591F));

		PartDefinition cube_r281 = rightwing3.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(107, 37).addBox(-1.8F, -0.8F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(0.6096F, 0.9238F, 0.549F, 0.0F, 0.0F, 0.48F));

		PartDefinition righthand2 = rightwing3.addOrReplaceChild("righthand2", CubeListBuilder.create().texOffs(81, 28).addBox(-0.9505F, -0.3636F, -0.0678F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0596F, 11.2678F, -0.0195F, -0.6301F, 0.362F, -0.3643F));

		PartDefinition rightwing4 = rightwing3.addOrReplaceChild("rightwing4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.8355F, 10.7323F, 0.6227F, 1.6039F, -0.0753F, 0.3073F));

		PartDefinition cube_r282 = rightwing4.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(0, 22).addBox(-0.575F, -0.55F, -9.5F, 1.0F, 1.0F, 20.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.3799F, -0.0164F, 8.846F, 0.0F, 0.0F, -0.6981F));

		PartDefinition rightwing5 = rightwing4.addOrReplaceChild("rightwing5", CubeListBuilder.create().texOffs(43, 17).addBox(-0.6943F, -0.7945F, -0.1036F, 1.0F, 1.0F, 15.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.6412F, 0.0909F, 19.1417F, 0.1793F, -0.176F, -0.7383F));

		PartDefinition rightwing6 = rightwing5.addOrReplaceChild("rightwing6", CubeListBuilder.create().texOffs(27, 50).addBox(-0.8009F, -0.8283F, -0.087F, 1.0F, 1.0F, 12.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.1295F, 0.0676F, 14.7709F, 0.1924F, 0.0112F, 0.0577F));

		PartDefinition rightwing7 = rightwing6.addOrReplaceChild("rightwing7", CubeListBuilder.create().texOffs(23, 64).addBox(-1.0972F, -0.5773F, 0.0002F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.355F, -0.2506F, 11.6945F, 0.0865F, -0.0005F, 0.0114F));

		PartDefinition body = chest1.addOrReplaceChild("body", CubeListBuilder.create().texOffs(81, 86).addBox(-0.5357F, -0.5081F, -0.0684F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.3212F, 1.9887F, -0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r283 = body.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(73, 70).addBox(-0.0357F, -0.4778F, -0.0744F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4157F, 2.8999F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r284 = body.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(99, 59).addBox(-0.0357F, -0.4656F, -1.5744F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4157F, 1.4999F, 0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r285 = body.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(120, 18).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.4002F, 0.0533F, -0.2752F));

		PartDefinition cube_r286 = body.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(110, 14).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.2789F, 0.2468F, -0.791F));

		PartDefinition cube_r287 = body.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(79, 61).mirror().addBox(-5.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.1164F, 0.3523F, -1.3287F));

		PartDefinition cube_r288 = body.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(106, 61).mirror().addBox(-5.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.1245F, 0.3772F, -1.3784F));

		PartDefinition cube_r289 = body.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(114, 44).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.2988F, 0.2643F, -0.8385F));

		PartDefinition cube_r290 = body.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(20, 121).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.4257F, 0.0591F, -0.3264F));

		PartDefinition cube_r291 = body.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(20, 121).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.4257F, -0.0591F, 0.3264F));

		PartDefinition cube_r292 = body.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(114, 44).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.2988F, -0.2643F, 0.8385F));

		PartDefinition cube_r293 = body.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(106, 61).addBox(2.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.1245F, -0.3772F, 1.3784F));

		PartDefinition cube_r294 = body.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(79, 61).addBox(2.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.1164F, -0.3523F, 1.3287F));

		PartDefinition cube_r295 = body.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(110, 14).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.2789F, -0.2468F, 0.791F));

		PartDefinition cube_r296 = body.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(120, 18).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.4002F, -0.0533F, 0.2752F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.1157F, 3.8999F, 0.205F, -0.0918F, -0.0935F));

		PartDefinition cube_r297 = body2.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(25, 121).mirror().addBox(-3.2026F, -1.8494F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.1294F, 0.4209F, -1.3937F));

		PartDefinition cube_r298 = body2.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(30, 121).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.4659F, 0.0768F, -0.3409F));

		PartDefinition cube_r299 = body2.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(83, 114).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.3263F, 0.2994F, -0.8481F));

		PartDefinition cube_r300 = body2.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(83, 114).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.3263F, -0.2994F, 0.8481F));

		PartDefinition cube_r301 = body2.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(30, 121).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.4659F, -0.0768F, 0.3409F));

		PartDefinition cube_r302 = body2.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(25, 121).addBox(2.2026F, -1.8494F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.1294F, -0.4209F, 1.3937F));

		PartDefinition cube_r303 = body2.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(72, 83).addBox(-0.0357F, -0.4924F, -0.7182F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0024F, -0.2539F, 1.7496F, -0.0523F, 0.0012F, -0.0018F));

		PartDefinition cube_r304 = body2.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(37, 95).addBox(-0.5357F, 0.0076F, 0.0318F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.0872F, 0.0012F, -0.0018F));

		PartDefinition body3 = body2.addOrReplaceChild("body3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.2457F, 2.9524F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r305 = body3.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(72, 80).addBox(-0.0357F, -0.2924F, 0.0318F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(102, 45).addBox(-0.5357F, 0.0076F, 0.0318F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.0872F, 0.0012F, -0.0018F));

		PartDefinition cube_r306 = body3.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(42, 73).addBox(-1.5F, -1.2F, -1.5F, 3.0F, 2.0F, 5.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.0352F, 5.3677F, -0.1205F, 0.2618F, 0.0014F, -0.0017F));

		PartDefinition cube_r307 = body3.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(120, 116).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.1076F, 0.4127F, 0.5392F, 0.1027F, -0.4224F));

		PartDefinition cube_r308 = body3.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(110, 68).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.1076F, 0.4127F, 0.3807F, 0.3572F, -0.9187F));

		PartDefinition cube_r309 = body3.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(94, 59).mirror().addBox(-1.8322F, -0.5004F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0326F, 2.4127F, 0.2611F, 0.1727F, -1.1082F));

		PartDefinition cube_r310 = body3.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(119, 42).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0326F, 2.4127F, 0.3485F, -0.0025F, -0.59F));

		PartDefinition cube_r311 = body3.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(119, 42).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0326F, 2.4127F, 0.3485F, 0.0025F, 0.59F));

		PartDefinition cube_r312 = body3.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(94, 59).addBox(0.8322F, -0.5004F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0326F, 2.4127F, 0.2611F, -0.1727F, 1.1082F));

		PartDefinition cube_r313 = body3.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(110, 68).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.1076F, 0.4127F, 0.3807F, -0.3572F, 0.9187F));

		PartDefinition cube_r314 = body3.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(120, 116).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.1076F, 0.4127F, 0.5392F, -0.1027F, 0.4224F));

		PartDefinition body1 = body3.addOrReplaceChild("body1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.0819F, 2.0442F, -0.0292F, -0.1301F, -0.0451F));

		PartDefinition cube_r315 = body1.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(77, 87).addBox(0.0009F, -0.224F, 0.4266F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(55, 84).addBox(0.0009F, -0.224F, -1.5734F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(55, 81).addBox(0.0009F, -0.224F, -3.5734F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0366F, 0.0548F, 3.5255F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r316 = body1.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(120, 118).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2996F, 2.3858F, 0.2508F, 0.1423F, -0.5969F));

		PartDefinition cube_r317 = body1.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(120, 120).mirror().addBox(-0.9711F, 0.103F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.3996F, 4.3858F, 0.1885F, 0.0943F, -0.5834F));

		PartDefinition cube_r318 = body1.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(120, 120).addBox(-0.0289F, 0.103F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.3996F, 4.3858F, 0.1885F, -0.0943F, 0.5834F));

		PartDefinition cube_r319 = body1.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(120, 118).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2996F, 2.3858F, 0.2508F, -0.1423F, 0.5969F));

		PartDefinition cube_r320 = body1.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(74, 34).addBox(-0.5357F, -0.1F, -3.4F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0723F, 3.3588F, -0.0349F, 0.0F, 0.0F));

		PartDefinition tail1 = body1.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(14, 95).addBox(-0.5357F, -0.5778F, -0.0329F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.6441F, 5.9475F, -0.0986F, 0.0F, 0.0F));

		PartDefinition leftleg1 = body1.addOrReplaceChild("leftleg1", CubeListBuilder.create().texOffs(103, 22).addBox(-0.2279F, -0.2807F, -0.4086F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(2.3397F, 2.0888F, 3.3336F, 0.5128F, 0.0608F, -0.1137F));

		PartDefinition cube_r321 = leftleg1.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(57, 118).addBox(-0.5F, -0.5F, -0.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.2721F, 7.194F, 1.0519F, -0.7418F, 0.0F, 0.0F));

		PartDefinition cube_r322 = leftleg1.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(118, 55).addBox(-0.5F, 0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F))
				.texOffs(118, 52).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2721F, 6.366F, -0.0853F, 0.32F, 0.0219F, -0.0034F));

		PartDefinition cube_r323 = leftleg1.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(52, 118).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.2721F, 5.8239F, -0.1857F, 0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r324 = leftleg1.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(48, 113).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2721F, 3.8403F, -0.3992F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r325 = leftleg1.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(43, 113).addBox(-0.5F, -0.5F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2721F, -0.5497F, -0.1292F, 0.8901F, 0.0F, 0.0F));

		PartDefinition leftleg2 = leftleg1.addOrReplaceChild("leftleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.9668F, 7.8188F, 0.9541F, 0.7433F, 0.0609F, 0.2316F));

		PartDefinition cube_r326 = leftleg2.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(95, 91).addBox(-0.85F, -2.0F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(79, 42).addBox(-0.05F, -2.0F, -0.5F, 1.0F, 14.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0191F, 1.5921F, -0.1464F, 3.0543F, 0.0F, 3.1416F));

		PartDefinition leftfoot = leftleg2.addOrReplaceChild("leftfoot", CubeListBuilder.create().texOffs(59, 73).addBox(-1.0F, -0.5F, -5.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9831F, 13.1992F, 1.0424F, -0.1631F, -0.1569F, 0.0072F));

		PartDefinition leftlegwing2 = leftleg2.addOrReplaceChild("leftlegwing2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4691F, 0.0921F, 0.4536F, -0.0141F, 0.0F, 0.0F));

		PartDefinition leftlegwing1 = leftleg1.addOrReplaceChild("leftlegwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5279F, -0.2807F, 1.0914F, 0.1367F, 0.0F, 0.0F));

		PartDefinition rightleg1 = body1.addOrReplaceChild("rightleg1", CubeListBuilder.create().texOffs(0, 105).addBox(-0.7721F, -0.2807F, -0.4086F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-2.4112F, 2.0888F, 3.3336F, -0.0544F, -0.0608F, 0.1137F));

		PartDefinition cube_r327 = rightleg1.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(119, 39).addBox(-0.5F, -0.5F, -0.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.2721F, 7.194F, 1.0519F, -0.7418F, 0.0F, 0.0F));

		PartDefinition cube_r328 = rightleg1.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(119, 36).addBox(-0.5F, 0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F))
				.texOffs(119, 33).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2721F, 6.366F, -0.0853F, 0.32F, -0.0219F, 0.0034F));

		PartDefinition cube_r329 = rightleg1.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(119, 30).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-0.2721F, 5.8239F, -0.1857F, 0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r330 = rightleg1.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(95, 113).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2721F, 3.8403F, -0.3992F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r331 = rightleg1.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(113, 82).addBox(-0.5F, -0.5F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2721F, -0.5497F, -0.1292F, 0.8901F, 0.0F, 0.0F));

		PartDefinition rightleg2 = rightleg1.addOrReplaceChild("rightleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.9668F, 7.8188F, 0.9541F, 0.6091F, -0.0495F, -0.2462F));

		PartDefinition cube_r332 = rightleg2.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(0, 96).addBox(-0.15F, -2.0F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(0, 80).addBox(-0.95F, -2.0F, -0.5F, 1.0F, 14.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0191F, 1.5921F, -0.1464F, 3.0543F, 0.0F, -3.1416F));

		PartDefinition rightfoot = rightleg2.addOrReplaceChild("rightfoot", CubeListBuilder.create().texOffs(73, 63).addBox(-2.0F, -0.5F, -5.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9948F, 13.5951F, 1.0984F, 0.1423F, 0.1569F, -0.0072F));

		PartDefinition rightlegwing2 = rightleg2.addOrReplaceChild("rightlegwing2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4691F, 0.0921F, 0.4536F, -0.0141F, 0.0F, 0.0F));

		PartDefinition rightlegwing1 = rightleg1.addOrReplaceChild("rightlegwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5279F, -0.2807F, 1.0914F, 0.1367F, 0.0F, 0.0F));

		PartDefinition bone2 = body1.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.4F, 0.4488F, 3.1739F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r333 = bone2.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(113, 63).addBox(-0.5F, -0.912F, -0.5243F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.0F, -0.983F, 1.4186F, 1.8326F, 0.0F, 0.0F));

		PartDefinition cube_r334 = bone2.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(113, 57).addBox(-0.5F, -2.0298F, -0.3249F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.0F, -0.983F, 1.4186F, 2.5307F, 0.0F, 0.0F));

		PartDefinition cube_r335 = bone2.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(77, 118).addBox(-0.5F, -0.475F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-1.0691F, 1.8976F, 2.0865F, -2.4348F, -0.3222F, 0.4341F));

		PartDefinition cube_r336 = bone2.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(105, 28).addBox(-0.8952F, -0.5051F, -0.0296F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.025F, 1.1002F, 1.3661F, -1.2567F, -0.3222F, 0.4341F));

		PartDefinition cube_r337 = bone2.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(118, 76).addBox(-0.8952F, -1.5986F, -0.7405F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F)), PartPose.offsetAndRotation(0.025F, 1.1002F, 1.3661F, -2.7403F, -0.3222F, 0.4341F));

		PartDefinition cube_r338 = bone2.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(12, 105).addBox(-0.8952F, -0.5233F, -1.9233F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.025F, 1.1002F, 1.3661F, 2.6703F, -0.3222F, 0.4341F));

		PartDefinition cube_r339 = bone2.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(118, 73).addBox(-0.8952F, -0.3689F, -0.896F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.025F, 1.1002F, 1.3661F, 2.4608F, -0.3222F, 0.4341F));

		PartDefinition cube_r340 = bone2.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(113, 74).addBox(-0.9886F, -0.7921F, -0.6524F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.108F))
				.texOffs(113, 70).addBox(-0.9886F, -0.7921F, -1.2524F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.5F, 0.6253F, 0.3661F, 2.1233F, -0.1932F, 0.2455F));

		PartDefinition cube_r341 = bone2.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(72, 118).addBox(-0.5F, -0.5728F, -0.7496F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.1672F, 4.229F, -0.2353F, 1.405F, 0.3054F, -0.2443F));

		PartDefinition cube_r342 = bone2.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(118, 70).addBox(-0.5F, -0.8173F, 0.045F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.1672F, 4.229F, -0.2353F, 2.7576F, 0.3054F, -0.2443F));

		PartDefinition cube_r343 = bone2.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(54, 104).addBox(-0.5F, -0.4202F, -0.777F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.1672F, 4.229F, -0.2353F, -3.1067F, 0.3054F, -0.2443F));

		PartDefinition cube_r344 = bone2.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(108, 16).addBox(-0.5F, -0.7544F, -1.5771F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.1672F, 4.229F, -0.2353F, -2.5831F, 0.3054F, -0.2443F));

		PartDefinition cube_r345 = bone2.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(104, 49).addBox(-0.8804F, -0.7235F, 0.0139F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.1686F, 1.3632F, 0.5289F, -1.3325F, -0.1932F, 0.5073F));

		PartDefinition cube_r346 = bone2.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(105, 89).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.093F)), PartPose.offsetAndRotation(-1.4477F, 2.9317F, 1.8739F, 2.8214F, -0.1932F, 0.5073F));

		PartDefinition cube_r347 = bone2.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(113, 53).addBox(-0.5F, -0.8F, 0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.093F)), PartPose.offsetAndRotation(-1.0615F, 2.3803F, 1.5177F, -2.24F, -0.1932F, 0.5073F));

		PartDefinition cube_r348 = bone2.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(47, 104).addBox(-0.5F, -0.75F, -0.825F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-0.6463F, 1.9965F, 0.6158F, -1.9346F, -0.1932F, 0.5073F));

		PartDefinition cube_r349 = bone2.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(19, 104).addBox(-0.8804F, -0.3452F, 0.0039F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.1686F, 1.3632F, 0.5289F, -1.507F, -0.1932F, 0.5073F));

		PartDefinition cube_r350 = bone2.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(67, 118).addBox(-0.9F, -0.325F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)), PartPose.offsetAndRotation(0.4244F, 1.024F, -0.2161F, -0.6487F, -0.0304F, -0.0149F));

		PartDefinition cube_r351 = bone2.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(88, 118).addBox(-0.9F, -0.5F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.4244F, 1.024F, -0.2161F, -0.9977F, -0.0304F, -0.0149F));

		PartDefinition cube_r352 = bone2.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(118, 64).addBox(-0.9886F, 0.2024F, -0.0762F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.5F, 0.6253F, 0.3661F, -1.027F, -0.1932F, 0.2455F));

		PartDefinition cube_r353 = bone2.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(112, 28).addBox(-0.425F, -1.0F, -0.6F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.2809F, 0.4747F, -3.2671F, 1.6381F, -0.2606F, 0.0105F));

		PartDefinition cube_r354 = bone2.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(5, 104).addBox(-0.5F, -0.3003F, -0.6895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.4014F, -0.0873F, 0.0F));

		PartDefinition cube_r355 = bone2.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(5, 108).addBox(-0.5F, -0.7003F, -1.7895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, 0.1222F, -0.0873F, 0.0F));

		PartDefinition cube_r356 = bone2.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(62, 118).addBox(-0.5F, -0.9329F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, 0.699F, -0.0957F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r357 = bone2.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(118, 61).addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r358 = bone2.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(118, 58).addBox(-0.9886F, -0.1148F, -0.5722F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.5F, 0.6253F, 0.3661F, 0.1162F, -0.1932F, 0.2455F));

		PartDefinition bone3 = body1.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.4715F, 0.4488F, 3.1739F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r359 = bone3.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(113, 63).mirror().addBox(-0.5F, -0.912F, -0.5243F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.983F, 1.4186F, 1.8326F, 0.0F, 0.0F));

		PartDefinition cube_r360 = bone3.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(113, 57).mirror().addBox(-0.5F, -2.0298F, -0.3249F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.983F, 1.4186F, 2.5307F, 0.0F, 0.0F));

		PartDefinition cube_r361 = bone3.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(77, 118).mirror().addBox(-0.5F, -0.475F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(1.0691F, 1.8976F, 2.0865F, -2.4348F, 0.3222F, -0.4341F));

		PartDefinition cube_r362 = bone3.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(105, 28).mirror().addBox(-0.1048F, -0.5051F, -0.0296F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1002F, 1.3661F, -1.2567F, 0.3222F, -0.4341F));

		PartDefinition cube_r363 = bone3.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(118, 76).mirror().addBox(-0.1048F, -1.5986F, -0.7405F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1002F, 1.3661F, -2.7403F, 0.3222F, -0.4341F));

		PartDefinition cube_r364 = bone3.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(12, 105).mirror().addBox(-0.1048F, -0.5233F, -1.9233F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1002F, 1.3661F, 2.6703F, 0.3222F, -0.4341F));

		PartDefinition cube_r365 = bone3.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(118, 73).mirror().addBox(-0.1048F, -0.3689F, -0.896F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1002F, 1.3661F, 2.4608F, 0.3222F, -0.4341F));

		PartDefinition cube_r366 = bone3.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(113, 74).mirror().addBox(-0.0114F, -0.7921F, -0.6524F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.108F)).mirror(false)
				.texOffs(113, 70).mirror().addBox(-0.0114F, -0.7921F, -1.2524F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6253F, 0.3661F, 2.1233F, 0.1932F, -0.2455F));

		PartDefinition cube_r367 = bone3.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(72, 118).mirror().addBox(-0.5F, -0.5728F, -0.7496F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 4.229F, -0.2353F, 1.405F, -0.3054F, 0.2443F));

		PartDefinition cube_r368 = bone3.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(118, 70).mirror().addBox(-0.5F, -0.8173F, 0.045F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 4.229F, -0.2353F, 2.7576F, -0.3054F, 0.2443F));

		PartDefinition cube_r369 = bone3.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(54, 104).mirror().addBox(-0.5F, -0.4202F, -0.777F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 4.229F, -0.2353F, -3.1067F, -0.3054F, 0.2443F));

		PartDefinition cube_r370 = bone3.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(108, 16).mirror().addBox(-0.5F, -0.7544F, -1.5771F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 4.229F, -0.2353F, -2.5831F, -0.3054F, 0.2443F));

		PartDefinition cube_r371 = bone3.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(104, 49).mirror().addBox(-0.1196F, -0.7235F, 0.0139F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.1686F, 1.3632F, 0.5289F, -1.3325F, 0.1932F, -0.5073F));

		PartDefinition cube_r372 = bone3.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(105, 89).mirror().addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.093F)).mirror(false), PartPose.offsetAndRotation(1.4477F, 2.9317F, 1.8739F, 2.8214F, 0.1932F, -0.5073F));

		PartDefinition cube_r373 = bone3.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(113, 53).mirror().addBox(-0.5F, -0.8F, 0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.093F)).mirror(false), PartPose.offsetAndRotation(1.0615F, 2.3803F, 1.5177F, -2.24F, 0.1932F, -0.5073F));

		PartDefinition cube_r374 = bone3.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(47, 104).mirror().addBox(-0.5F, -0.75F, -0.825F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(0.6463F, 1.9965F, 0.6158F, -1.9346F, 0.1932F, -0.5073F));

		PartDefinition cube_r375 = bone3.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(19, 104).mirror().addBox(-0.1196F, -0.3452F, 0.0039F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.1686F, 1.3632F, 0.5289F, -1.507F, 0.1932F, -0.5073F));

		PartDefinition cube_r376 = bone3.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(67, 118).mirror().addBox(-0.1F, -0.325F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)).mirror(false), PartPose.offsetAndRotation(-0.4244F, 1.024F, -0.2161F, -0.6487F, 0.0304F, 0.0149F));

		PartDefinition cube_r377 = bone3.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(88, 118).mirror().addBox(-0.1F, -0.5F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.4244F, 1.024F, -0.2161F, -0.9977F, 0.0304F, 0.0149F));

		PartDefinition cube_r378 = bone3.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(118, 64).mirror().addBox(-0.0114F, 0.2024F, -0.0762F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6253F, 0.3661F, -1.027F, 0.1932F, -0.2455F));

		PartDefinition cube_r379 = bone3.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(112, 28).mirror().addBox(-0.575F, -1.0F, -0.6F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.2809F, 0.4747F, -3.2671F, 1.6381F, 0.2606F, -0.0105F));

		PartDefinition cube_r380 = bone3.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(5, 104).mirror().addBox(-0.5F, -0.3003F, -0.6895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.4014F, 0.0873F, 0.0F));

		PartDefinition cube_r381 = bone3.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(5, 108).mirror().addBox(-0.5F, -0.7003F, -1.7895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, 0.1222F, 0.0873F, 0.0F));

		PartDefinition cube_r382 = bone3.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(62, 118).mirror().addBox(-0.5F, -0.9329F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.699F, -0.0957F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r383 = bone3.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(118, 61).mirror().addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r384 = bone3.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(118, 58).mirror().addBox(-0.0114F, -0.1148F, -0.5722F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6253F, 0.3661F, 0.1162F, 0.1932F, -0.2455F));

		PartDefinition bone = chest1.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(1.7781F, 0.6275F, 1.6612F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r385 = bone.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(81, 0).addBox(-0.1F, -0.5F, -3.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0987F, 3.7102F, -0.2631F, 2.1747F, -0.1362F, 0.4506F));

		PartDefinition cube_r386 = bone.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(88, 105).addBox(-0.5F, 0.5F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-0.1101F, -1.1666F, 2.9807F, 0.1005F, 0.0851F, -0.4847F));

		PartDefinition cube_r387 = bone.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(66, 106).addBox(-0.5F, 0.4F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(-0.0406F, -0.7335F, 1.3353F, 0.2751F, 0.0851F, -0.4847F));

		PartDefinition cube_r388 = bone.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(81, 105).addBox(-0.5768F, -0.3534F, 0.5223F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.3908F, 0.0072F, 0.8597F, 0.1878F, 0.0851F, -0.4847F));

		PartDefinition cube_r389 = bone.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(112, 99).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.8546F, 1.9289F, -1.0592F, -3.0158F, 0.1714F, -0.4248F));

		PartDefinition cube_r390 = bone.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(40, 105).addBox(-0.5F, -0.275F, -1.525F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(0.3219F, 0.7775F, -1.1222F, -3.1031F, 0.1714F, -0.4248F));

		PartDefinition cube_r391 = bone.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(118, 82).addBox(-0.5F, -0.65F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.3851F, 0.7797F, -0.7947F, -1.0087F, 0.1714F, -0.4248F));

		PartDefinition bone4 = chest1.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.8496F, 0.6275F, 1.6612F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r392 = bone4.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(81, 0).mirror().addBox(-0.9F, -0.5F, -3.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0987F, 3.7102F, -0.2631F, 2.1747F, 0.1362F, -0.4506F));

		PartDefinition cube_r393 = bone4.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(88, 105).mirror().addBox(-0.5F, 0.5F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(0.1101F, -1.1666F, 2.9807F, 0.1005F, -0.0851F, 0.4847F));

		PartDefinition cube_r394 = bone4.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(66, 106).mirror().addBox(-0.5F, 0.4F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)).mirror(false), PartPose.offsetAndRotation(0.0406F, -0.7335F, 1.3353F, 0.2751F, -0.0851F, 0.4847F));

		PartDefinition cube_r395 = bone4.addOrReplaceChild("cube_r395", CubeListBuilder.create().texOffs(81, 105).mirror().addBox(-0.4232F, -0.3534F, 0.5223F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.3908F, 0.0072F, 0.8597F, 0.1878F, -0.0851F, 0.4847F));

		PartDefinition cube_r396 = bone4.addOrReplaceChild("cube_r396", CubeListBuilder.create().texOffs(112, 99).mirror().addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.8546F, 1.9289F, -1.0592F, -3.0158F, -0.1714F, 0.4248F));

		PartDefinition cube_r397 = bone4.addOrReplaceChild("cube_r397", CubeListBuilder.create().texOffs(40, 105).mirror().addBox(-0.5F, -0.275F, -1.525F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(-0.3219F, 0.7775F, -1.1222F, -3.1031F, -0.1714F, 0.4248F));

		PartDefinition cube_r398 = bone4.addOrReplaceChild("cube_r398", CubeListBuilder.create().texOffs(118, 82).mirror().addBox(-0.5F, -0.65F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.3851F, 0.7797F, -0.7947F, -1.0087F, -0.1714F, 0.4248F));

		return LayerDefinition.create(meshdefinition, 128, 128);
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