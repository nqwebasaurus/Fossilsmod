package fossils.fossils.client.blockentity.model.anhanguera;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class AnhangueraFossilModel extends SkullModelBase {
	private final ModelPart fossil;
	private final ModelPart root;
	private final ModelPart chest1;
	private final ModelPart neck1;
	private final ModelPart neck5;
	private final ModelPart neck;
	private final ModelPart neck2;
	private final ModelPart neck3;
	private final ModelPart neck4;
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
	private final ModelPart tail2;
	private final ModelPart tail3;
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

	public AnhangueraFossilModel(ModelPart root) {
		this.fossil = root.getChild("fossil");
		this.root = this.fossil.getChild("root");
		this.chest1 = this.root.getChild("chest1");
		this.neck1 = this.chest1.getChild("neck1");
		this.neck5 = this.neck1.getChild("neck5");
		this.neck = this.neck5.getChild("neck");
		this.neck2 = this.neck.getChild("neck2");
		this.neck3 = this.neck2.getChild("neck3");
		this.neck4 = this.neck3.getChild("neck4");
		this.head = this.neck4.getChild("head");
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
		this.tail2 = this.tail1.getChild("tail2");
		this.tail3 = this.tail2.getChild("tail3");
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

		PartDefinition chest1 = root.addOrReplaceChild("chest1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0357F, -5.1836F, 0.5967F, 0.6301F, 0.0F, 0.0F));

		PartDefinition cube_r1 = chest1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(72, 123).addBox(-1.0765F, -3.4588F, -0.0411F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.5408F, 6.5922F, 4.3659F, 1.789F, 0.0F, 0.0F));

		PartDefinition cube_r2 = chest1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(133, 11).addBox(-1.0765F, -2.9606F, -1.939F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5408F, 6.5922F, 4.3659F, 1.1781F, 0.0F, 0.0F));

		PartDefinition cube_r3 = chest1.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(132, 30).addBox(-1.0765F, 0.3205F, -2.7371F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 6.5922F, 4.3659F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r4 = chest1.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(43, 125).addBox(-1.0765F, -2.7806F, -0.206F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 6.5922F, 4.3659F, -1.3439F, 0.0F, 0.0F));

		PartDefinition cube_r5 = chest1.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(130, 59).addBox(-1.0765F, -3.281F, 0.1257F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 6.5922F, 4.3659F, -1.213F, 0.0F, 0.0F));

		PartDefinition cube_r6 = chest1.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(112, 17).addBox(-1.0765F, -1.2056F, -1.2494F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 6.5922F, 4.3659F, -1.3875F, 0.0F, 0.0F));

		PartDefinition cube_r7 = chest1.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(110, 126).addBox(-1.0765F, -1.0329F, -2.3023F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5408F, 6.5922F, 4.3659F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r8 = chest1.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(115, 35).mirror().addBox(-5.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.1169F, 0.4135F, -1.503F));

		PartDefinition cube_r9 = chest1.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(125, 104).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.3121F, 0.299F, -0.9565F));

		PartDefinition cube_r10 = chest1.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(104, 38).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.4538F, 0.0831F, -0.446F));

		PartDefinition cube_r11 = chest1.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(0, 120).mirror().addBox(-0.474F, -0.991F, -2.095F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 6.5922F, 4.3659F, 0.0823F, -0.3045F, -0.0247F));

		PartDefinition cube_r12 = chest1.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(58, 130).mirror().addBox(-0.1131F, -1.3595F, -0.8832F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 6.5922F, 4.3659F, 0.3123F, 0.0408F, -1.17F));

		PartDefinition cube_r13 = chest1.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(32, 133).mirror().addBox(-0.189F, -0.0165F, -1.614F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 6.5922F, 4.3659F, -0.6851F, -0.1088F, -1.2779F));

		PartDefinition cube_r14 = chest1.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(14, 118).mirror().addBox(-1.3611F, -0.7786F, -0.2332F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false)
				.texOffs(40, 118).mirror().addBox(-1.3611F, -0.7786F, 1.0668F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 6.5922F, 4.3659F, 0.1254F, -0.0795F, 0.5622F));

		PartDefinition cube_r15 = chest1.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(40, 118).addBox(0.3611F, -0.7786F, 1.0668F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F))
				.texOffs(14, 118).addBox(0.3611F, -0.7786F, -0.2332F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 6.5922F, 4.3659F, 0.1254F, 0.0795F, -0.5622F));

		PartDefinition cube_r16 = chest1.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(104, 33).addBox(-1.5765F, -1.0073F, -0.2332F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 6.5922F, 4.3659F, 0.1484F, 0.0F, 0.0F));

		PartDefinition cube_r17 = chest1.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(32, 133).addBox(-0.811F, -0.0165F, -1.614F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 6.5922F, 4.3659F, -0.6851F, 0.1088F, 1.2779F));

		PartDefinition cube_r18 = chest1.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(58, 130).addBox(-0.8869F, -1.3595F, -0.8832F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 6.5922F, 4.3659F, 0.3123F, -0.0408F, 1.17F));

		PartDefinition cube_r19 = chest1.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(0, 120).addBox(-0.526F, -0.991F, -2.095F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.5408F, 6.5922F, 4.3659F, 0.0823F, 0.3045F, 0.0247F));

		PartDefinition cube_r20 = chest1.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(45, 62).addBox(-0.0357F, -1.3F, -0.9F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1684F, 1.8969F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r21 = chest1.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(104, 38).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.4538F, -0.0831F, 0.446F));

		PartDefinition cube_r22 = chest1.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(125, 104).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.3121F, -0.299F, 0.9565F));

		PartDefinition cube_r23 = chest1.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(115, 35).addBox(2.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.1169F, -0.4135F, 1.503F));

		PartDefinition cube_r24 = chest1.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(115, 31).addBox(-0.5357F, -0.3123F, 0.6852F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.4212F, -0.7096F, 0.1047F, 0.0F, 0.0F));

		PartDefinition neck1 = chest1.addOrReplaceChild("neck1", CubeListBuilder.create().texOffs(98, 133).addBox(-0.0357F, -1.9877F, -1.1802F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4982F, -0.0053F, 0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r25 = neck1.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(106, 116).addBox(-0.5357F, -0.9F, -1.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4445F, -0.5867F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck5 = neck1.addOrReplaceChild("neck5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.4445F, -1.9867F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r26 = neck5.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(56, 113).addBox(-0.0357F, -1.4F, -0.1F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.719F, -1.614F, 0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r27 = neck5.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(66, 115).addBox(-0.5357F, -0.9F, -2.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.4F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck = neck5.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1358F, -1.6905F, 0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r28 = neck.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(85, 106).addBox(-0.5357F, -0.8258F, -3.0016F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1044F, -0.0591F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r29 = neck.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(45, 50).addBox(-0.0357F, -1.2F, -1.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.3475F, -1.2722F, -0.1571F, 0.0F, 0.0F));

		PartDefinition neck2 = neck.addOrReplaceChild("neck2", CubeListBuilder.create().texOffs(99, 116).addBox(-0.5357F, -0.8178F, -1.9187F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.6562F, -3.0807F, -0.2508F, 0.0F, 0.0F));

		PartDefinition cube_r30 = neck2.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(45, 58).addBox(0.0F, -1.2F, -1.3F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -0.9759F, -0.3944F, 0.0349F, 0.0F, 0.0F));

		PartDefinition neck3 = neck2.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.7476F, -1.9614F, 0.0653F, 0.0F, 0.0F));

		PartDefinition cube_r31 = neck3.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(45, 54).addBox(0.0F, -1.525F, -0.6F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, 0.1034F, -1.3168F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r32 = neck3.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(15, 108).addBox(-0.5357F, -0.3F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 0.202F, -0.4517F, -0.0873F, 0.0F, 0.0F));

		PartDefinition neck4 = neck3.addOrReplaceChild("neck4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.25F, -2.95F, 0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r33 = neck4.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(77, 110).addBox(0.0F, -1.3F, -0.6F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, 0.1034F, -0.3168F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r34 = neck4.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(118, 50).addBox(-0.5357F, -0.3F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.202F, -0.4517F, -0.0873F, 0.0F, 0.0F));

		PartDefinition head = neck4.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.5871F, -1.6436F, 0.7156F, 0.0F, 0.0F));

		PartDefinition cube_r35 = head.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(119, 110).addBox(-1.0F, -1.0F, -0.575F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.0357F, -1.3264F, -4.2139F, -0.9338F, 0.0F, 0.0F));

		PartDefinition cube_r36 = head.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(68, 110).addBox(-1.0F, 0.375F, 0.625F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.009F))
				.texOffs(110, 38).addBox(-1.0F, 0.0F, 0.625F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.0357F, -4.6128F, -0.8171F, -1.8239F, 0.0F, 0.0F));

		PartDefinition cube_r37 = head.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(109, 60).addBox(-1.0F, -1.2F, -0.975F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.0357F, -2.4853F, -0.7822F, -0.5585F, 0.0F, 0.0F));

		PartDefinition cube_r38 = head.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(118, 120).addBox(-1.8F, -0.2F, -0.8F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.9643F, -0.4011F, 0.564F, -0.452F, 0.7642F, 0.9589F));

		PartDefinition cube_r39 = head.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(112, 13).addBox(-1.0F, -1.25F, -1.85F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.0357F, 0.2966F, -0.4839F, -0.8639F, 0.0F, 0.0F));

		PartDefinition cube_r40 = head.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(99, 40).addBox(-1.0F, -1.1F, -1.5F, 2.0F, 3.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.0357F, -1.3362F, -2.0278F, 1.5359F, 0.0F, 0.0F));

		PartDefinition cube_r41 = head.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(104, 27).addBox(-1.0F, -1.0F, -1.5F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.0357F, -1.4221F, -2.6743F, 2.7663F, 0.0F, 0.0F));

		PartDefinition cube_r42 = head.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(109, 50).addBox(-1.0F, -1.025F, 0.1F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, 0.3265F, -3.5233F, 1.6755F, 0.0F, 0.0F));

		PartDefinition cube_r43 = head.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(35, 87).addBox(-0.5F, -0.1856F, -7.7997F, 1.0F, 1.0F, 9.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(-0.0357F, -1.163F, -4.2264F, -0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r44 = head.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(70, 100).addBox(-0.5F, 4.2226F, -0.9888F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -14.457F, -20.6833F, 0.8814F, 0.0F, 0.0F));

		PartDefinition cube_r45 = head.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(132, 120).addBox(-0.5F, -0.4284F, -0.6966F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, -1.4013F, 1.2363F, 0.4625F, 0.0F, 0.0F));

		PartDefinition cube_r46 = head.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(132, 102).addBox(-0.5F, -0.7466F, -0.4284F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(-0.0357F, -1.4013F, 1.2363F, -0.5411F, 0.0F, 0.0F));

		PartDefinition cube_r47 = head.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(126, 68).addBox(-0.5F, 0.85F, -0.875F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(-0.0357F, -1.5243F, 1.92F, -0.8465F, 0.0F, 0.0F));

		PartDefinition cube_r48 = head.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(119, 73).addBox(-0.5F, -0.7F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -2.3172F, 2.0432F, -2.6354F, 0.0F, 0.0F));

		PartDefinition cube_r49 = head.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(119, 77).addBox(-0.847F, -0.847F, -0.153F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.3113F, -3.3972F, 0.9658F, -2.1991F, 0.0F, 0.0F));

		PartDefinition cube_r50 = head.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(121, 41).addBox(-0.847F, -0.847F, -0.853F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.1887F, -3.704F, 0.3367F, 1.2654F, 0.0F, 0.0F));

		PartDefinition cube_r51 = head.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(121, 13).addBox(-0.847F, -0.847F, -0.153F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.1887F, -3.3972F, 0.9658F, 2.6878F, 0.0F, 0.0F));

		PartDefinition cube_r52 = head.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(119, 69).addBox(-0.5F, -0.5F, -0.175F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, -2.7057F, 1.7286F, -2.4609F, 0.0F, 0.0F));

		PartDefinition cube_r53 = head.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(112, 106).addBox(-0.5F, -1.5F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(-0.0357F, -1.5327F, 0.2626F, 1.5097F, 0.0F, 0.0F));

		PartDefinition cube_r54 = head.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(91, 100).addBox(-0.5F, -0.9F, -2.825F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.5357F, -4.0527F, -1.2333F, 1.3701F, 0.0F, 0.0F));

		PartDefinition cube_r55 = head.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(28, 105).addBox(-0.5F, -1.5F, -0.95F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.5357F, -3.3766F, -2.1271F, 1.2915F, 0.0F, 0.0F));

		PartDefinition cube_r56 = head.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(120, 8).addBox(-0.5F, -1.6F, -1.05F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(-0.0357F, -4.1666F, -4.7506F, -1.8762F, 0.0F, 0.0F));

		PartDefinition cube_r57 = head.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(28, 116).addBox(-0.5F, -1.6727F, -0.6915F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.0357F, -5.4686F, -7.234F, -1.9635F, 0.0F, 0.0F));

		PartDefinition cube_r58 = head.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(80, 115).addBox(-0.5F, 0.8038F, -0.4593F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(-0.0357F, -5.4686F, -7.234F, -2.0682F, 0.0F, 0.0F));

		PartDefinition cube_r59 = head.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(14, 113).addBox(-0.857F, -1.857F, -1.843F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(0.3213F, -7.6736F, -13.4747F, -2.2602F, 0.0F, 0.0F));

		PartDefinition cube_r60 = head.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(112, 111).addBox(-0.857F, -1.857F, -0.143F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.3213F, -10.0763F, -13.3908F, -2.3911F, 0.0F, 0.0F));

		PartDefinition cube_r61 = head.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(118, 54).addBox(-0.857F, -0.857F, -0.143F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(0.3213F, -10.5798F, -13.8771F, -2.3736F, 0.0F, 0.0F));

		PartDefinition cube_r62 = head.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(21, 116).addBox(-0.857F, -0.857F, -0.143F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.3213F, -11.0482F, -14.3973F, -2.3038F, 0.0F, 0.0F));

		PartDefinition cube_r63 = head.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(0, 124).addBox(-0.5F, -0.3856F, 0.4286F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.0357F, -9.5101F, -14.7765F, 2.522F, 0.0F, 0.0F));

		PartDefinition cube_r64 = head.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(0, 116).addBox(-0.86F, -0.86F, -1.86F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(0.3243F, -11.4494F, -14.9536F, 0.9861F, 0.0F, 0.0F));

		PartDefinition cube_r65 = head.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(122, 123).addBox(-0.85F, -0.15F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(0.3243F, -11.8468F, -15.554F, -0.4102F, 0.0F, 0.0F));

		PartDefinition cube_r66 = head.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(112, 23).addBox(-0.8497F, -0.1753F, -0.1503F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.3243F, -12.1259F, -16.1959F, -2.0071F, 0.0F, 0.0F));

		PartDefinition cube_r67 = head.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(125, 58).addBox(-0.847F, 0.903F, -0.353F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(57, 125).addBox(-0.847F, -1.897F, -0.153F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(0.3243F, -13.0499F, -19.5732F, 1.0385F, 0.0F, 0.0F));

		PartDefinition cube_r68 = head.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(125, 54).addBox(-0.847F, -1.847F, -0.153F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(0.3243F, -12.3605F, -18.3547F, 1.0559F, 0.0F, 0.0F));

		PartDefinition cube_r69 = head.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(125, 50).addBox(-0.847F, -1.853F, -0.8527F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(0.3243F, -12.7234F, -17.4205F, 1.1606F, 0.0F, 0.0F));

		PartDefinition cube_r70 = head.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(59, 112).addBox(-0.847F, -1.847F, -1.153F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(0.3243F, -12.4109F, -16.8071F, 2.6791F, 0.0F, 0.0F));

		PartDefinition cube_r71 = head.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(51, 113).addBox(-0.5F, -4.7581F, -0.179F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(-0.0357F, -14.457F, -20.6833F, -2.3038F, 0.0F, 0.0F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0008F, 0.2123F, -4.5247F, -0.8107F, -0.0006F, -0.0013F));

		PartDefinition cube_r72 = jaw.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(127, 96).mirror().addBox(-0.0722F, 0.548F, -0.829F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(0, 128).mirror().addBox(-0.0722F, 1.248F, -0.829F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 0.1418F, -2.3915F, 1.6854F, -0.029F, -0.0041F));

		PartDefinition cube_r73 = jaw.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(62, 127).mirror().addBox(-0.0722F, -0.1345F, -0.1527F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 0.1418F, -2.3915F, 0.1669F, -0.029F, -0.0041F));

		PartDefinition cube_r74 = jaw.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(113, 65).mirror().addBox(-0.0748F, -0.8258F, -1.8643F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(103, 106).mirror().addBox(-0.0748F, -0.4258F, -1.8643F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 0.7918F, -2.1915F, 0.2326F, -0.0638F, -0.0046F));

		PartDefinition cube_r75 = jaw.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(94, 50).mirror().addBox(0.0286F, -0.2546F, -5.8082F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 0.7918F, -3.7915F, 0.2149F, -0.0292F, -0.0026F));

		PartDefinition cube_r76 = jaw.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(97, 93).mirror().addBox(-0.5F, -0.2F, -4.9F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-0.2933F, 1.9336F, -9.2354F, 0.1887F, -0.0292F, -0.0026F));

		PartDefinition cube_r77 = jaw.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(128, 89).mirror().addBox(0.0286F, -0.4764F, -8.0006F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(131, 47).mirror().addBox(0.0286F, -0.4764F, -7.0006F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(131, 68).mirror().addBox(0.0286F, -0.4264F, -6.1005F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(131, 71).mirror().addBox(0.0286F, -0.4264F, -5.4005F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(73, 131).mirror().addBox(0.0286F, -0.4264F, -4.4005F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 0.7918F, -3.7915F, 0.1713F, -0.0292F, -0.0026F));

		PartDefinition cube_r78 = jaw.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(126, 106).mirror().addBox(0.0286F, -1.2493F, -8.9831F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(7, 123).mirror().addBox(0.0286F, -1.3493F, -10.1831F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 0.7918F, -3.7915F, 0.2585F, -0.0292F, -0.0026F));

		PartDefinition cube_r79 = jaw.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(117, 123).mirror().addBox(-0.5578F, -1.5503F, -11.3015F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(127, 24).mirror().addBox(-0.6328F, -1.9503F, -12.4015F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 0.7918F, -3.7915F, 0.2448F, -0.004F, -0.3541F));

		PartDefinition cube_r80 = jaw.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(126, 92).mirror().addBox(0.1949F, -1.8575F, 0.9363F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 4.8918F, -19.2915F, 0.2501F, 0.2308F, -0.3593F));

		PartDefinition cube_r81 = jaw.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(120, 100).mirror().addBox(0.1569F, -1.3523F, -14.6107F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(127, 4).mirror().addBox(0.1569F, -0.8523F, -13.6107F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 0.7918F, -3.7915F, 0.1638F, 0.0702F, -0.3988F));

		PartDefinition cube_r82 = jaw.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(14, 122).mirror().addBox(0.1949F, -2.1017F, 0.1892F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(26, 122).mirror().addBox(0.1949F, -1.9017F, -0.3108F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 4.8918F, -19.2915F, 0.2064F, 0.2308F, -0.3593F));

		PartDefinition cube_r83 = jaw.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(95, 120).mirror().addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.5676F, 3.2105F, -20.8095F, 0.3287F, -0.2946F, -0.3104F));

		PartDefinition cube_r84 = jaw.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(5, 127).mirror().addBox(-0.5F, -1.2F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.8417F, 3.4722F, -19.503F, 0.2394F, -0.164F, -0.3015F));

		PartDefinition cube_r85 = jaw.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(122, 4).mirror().addBox(0.2183F, -1.5657F, -1.0517F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 3.7918F, -21.3915F, 0.7214F, -0.2946F, -0.3104F));

		PartDefinition cube_r86 = jaw.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(33, 120).mirror().addBox(0.1976F, -1.562F, -0.7803F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 3.7918F, -21.3915F, 0.5235F, -0.4616F, -0.3649F));

		PartDefinition cube_r87 = jaw.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(80, 100).mirror().addBox(-0.5F, -0.2F, -3.9F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.1578F, 2.8283F, -13.7951F, 0.1887F, -0.0292F, -0.0026F));

		PartDefinition cube_r88 = jaw.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(15, 98).mirror().addBox(0.4543F, -1.2107F, -2.5483F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 4.8918F, -19.2915F, -0.0033F, 0.0056F, 0.0008F));

		PartDefinition cube_r89 = jaw.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(73, 115).mirror().addBox(0.3686F, -0.1732F, -0.4778F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 3.7918F, -21.3915F, -0.0633F, -0.2852F, 0.0574F));

		PartDefinition cube_r90 = jaw.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(128, 41).mirror().addBox(-0.2377F, -0.1546F, 1.3103F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 3.7918F, -21.3915F, -0.0572F, 0.0988F, -0.0258F));

		PartDefinition cube_r91 = jaw.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(109, 55).mirror().addBox(0.0038F, -1.1301F, -0.117F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 4.8918F, -19.2915F, 0.2055F, 0.1893F, -0.0014F));

		PartDefinition cube_r92 = jaw.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(113, 98).mirror().addBox(0.3686F, -0.1224F, -0.3673F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 3.7918F, -21.3915F, -0.2204F, -0.2852F, 0.0574F));

		PartDefinition cube_r93 = jaw.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(111, 8).mirror().addBox(0.0038F, -0.8341F, -0.1379F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 4.8918F, -19.2915F, 0.127F, 0.1893F, -0.0014F));

		PartDefinition cube_r94 = jaw.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(77, 128).mirror().addBox(-0.2377F, 0.0476F, 1.33F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 3.7918F, -21.3915F, -0.1009F, 0.0988F, -0.0258F));

		PartDefinition cube_r95 = jaw.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(9, 111).mirror().addBox(-0.5F, -2.5F, -0.55F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(-0.1361F, 3.9332F, -14.4426F, -1.4082F, -0.0292F, -0.0026F));

		PartDefinition cube_r96 = jaw.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(120, 0).mirror().addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.155F)).mirror(false), PartPose.offsetAndRotation(-0.6262F, 0.441F, 0.0205F, 2.942F, -0.0291F, -0.0016F));

		PartDefinition cube_r97 = jaw.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(120, 64).mirror().addBox(-0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.6097F, 0.8664F, -0.5236F, -1.3515F, -0.0291F, -0.0016F));

		PartDefinition cube_r98 = jaw.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(94, 106).mirror().addBox(-0.077F, -0.0663F, -2.0501F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 0.7918F, -2.1915F, 0.2586F, -0.064F, -0.0021F));

		PartDefinition cube_r99 = jaw.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(56, 87).mirror().addBox(0.0267F, 0.3641F, -8.0541F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 0.7918F, -3.7915F, 0.2105F, -0.0292F, -0.0001F));

		PartDefinition cube_r100 = jaw.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(57, 121).mirror().addBox(-0.6613F, 0.1791F, 2.7016F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.0326F, 1.7491F, -3.3105F, 0.0607F, -0.0525F, 0.005F));

		PartDefinition cube_r101 = jaw.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(59, 106).mirror().addBox(-0.2306F, -0.1171F, -1.1202F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.0326F, 1.7491F, -3.3105F, -0.0428F, -0.2092F, -0.0047F));

		PartDefinition cube_r102 = jaw.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(59, 100).mirror().addBox(-0.5F, -0.175F, -3.85F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.4448F, 0.551F, -3.9788F, 0.2762F, -0.0638F, -0.0046F));

		PartDefinition cube_r103 = jaw.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(38, 122).mirror().addBox(-0.5F, -1.9F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.2039F, 3.8572F, -12.1254F, -1.3253F, -0.0292F, -0.0026F));

		PartDefinition cube_r104 = jaw.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(112, 122).mirror().addBox(-0.5F, -0.2F, -0.55F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.1361F, 3.9332F, -14.4426F, -1.2337F, -0.0292F, -0.0026F));

		PartDefinition cube_r105 = jaw.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(127, 122).mirror().addBox(-0.5F, -0.1F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-0.0991F, 3.9525F, -15.7068F, -1.0068F, -0.0292F, -0.0026F));

		PartDefinition cube_r106 = jaw.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(131, 18).mirror().addBox(-0.5F, -0.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.089F, 4.945F, -15.9664F, -1.0941F, -0.0292F, -0.0026F));

		PartDefinition cube_r107 = jaw.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(126, 20).mirror().addBox(-0.5F, -1.85F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-0.07F, 5.2661F, -16.5881F, 0.2585F, -0.0292F, -0.0026F));

		PartDefinition cube_r108 = jaw.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(7, 119).mirror().addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.0498F, 5.445F, -17.2645F, 1.6112F, -0.0292F, -0.0026F));

		PartDefinition cube_r109 = jaw.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(24, 126).mirror().addBox(-0.5F, -0.15F, -0.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-0.0293F, 5.4732F, -17.9637F, 3.0511F, -0.0292F, -0.0026F));

		PartDefinition cube_r110 = jaw.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(131, 21).mirror().addBox(-0.5F, -0.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.0091F, 5.4099F, -18.6605F, -1.7486F, -0.0292F, -0.0026F));

		PartDefinition cube_r111 = jaw.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(131, 34).mirror().addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(0.0107F, 5.2861F, -19.3492F, -0.3523F, -0.0292F, -0.0026F));

		PartDefinition cube_r112 = jaw.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(131, 37).mirror().addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(131, 44).mirror().addBox(-0.5F, -1.55F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(0.0292F, 5.0445F, -20.0059F, 1.1748F, -0.0292F, -0.0026F));

		PartDefinition cube_r113 = jaw.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(119, 23).mirror().addBox(-0.15F, -0.85F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.4853F, 4.671F, -17.5043F, 0.2084F, 0.092F, 0.5634F));

		PartDefinition cube_r114 = jaw.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(128, 80).mirror().addBox(-0.15F, -0.85F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.8729F, 4.8666F, -19.661F, -0.0719F, 0.1215F, 0.2366F));

		PartDefinition cube_r115 = jaw.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(51, 132).mirror().addBox(-0.15F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.8303F, 4.9058F, -19.3067F, 1.2119F, 0.092F, 0.5634F));

		PartDefinition cube_r116 = jaw.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(113, 102).mirror().addBox(-0.15F, -0.85F, -0.95F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.6502F, 4.6497F, -20.8525F, -0.2861F, -0.2192F, 0.3192F));

		PartDefinition cube_r117 = jaw.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(59, 106).addBox(0.2306F, -0.1171F, -1.1202F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0372F, 1.7491F, -3.3105F, -0.0428F, 0.2092F, 0.0047F));

		PartDefinition cube_r118 = jaw.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(57, 121).addBox(0.6613F, 0.1791F, 2.7016F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0372F, 1.7491F, -3.3105F, 0.0607F, 0.0525F, -0.005F));

		PartDefinition cube_r119 = jaw.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(56, 87).addBox(-1.0267F, 0.3641F, -8.0541F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -3.7915F, 0.2105F, 0.0292F, 0.0001F));

		PartDefinition cube_r120 = jaw.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(94, 106).addBox(-0.923F, -0.0663F, -2.0501F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -2.1915F, 0.2586F, 0.064F, 0.0021F));

		PartDefinition cube_r121 = jaw.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(120, 64).addBox(-0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.5398F, 0.8664F, -0.5236F, -1.3515F, 0.0291F, 0.0016F));

		PartDefinition cube_r122 = jaw.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(120, 0).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(0.5564F, 0.441F, 0.0205F, 2.942F, 0.0291F, 0.0016F));

		PartDefinition cube_r123 = jaw.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(0, 128).addBox(-0.9278F, 1.248F, -0.829F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F))
				.texOffs(127, 96).addBox(-0.9278F, 0.548F, -0.829F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 0.1418F, -2.3915F, 1.6854F, 0.029F, 0.0041F));

		PartDefinition cube_r124 = jaw.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(38, 122).addBox(-0.5F, -1.9F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.134F, 3.8572F, -12.1254F, -1.3253F, 0.0292F, 0.0026F));

		PartDefinition cube_r125 = jaw.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(131, 44).addBox(-0.5F, -1.55F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F))
				.texOffs(131, 37).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.0991F, 5.0445F, -20.0059F, 1.1748F, 0.0292F, 0.0026F));

		PartDefinition cube_r126 = jaw.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(131, 34).addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.0806F, 5.2861F, -19.3492F, -0.3523F, 0.0292F, 0.0026F));

		PartDefinition cube_r127 = jaw.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(131, 21).addBox(-0.5F, -0.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.0608F, 5.4099F, -18.6605F, -1.7486F, 0.0292F, 0.0026F));

		PartDefinition cube_r128 = jaw.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(24, 126).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(-0.0406F, 5.4732F, -17.9637F, 3.0511F, 0.0292F, 0.0026F));

		PartDefinition cube_r129 = jaw.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(7, 119).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.0201F, 5.445F, -17.2645F, 1.6112F, 0.0292F, 0.0026F));

		PartDefinition cube_r130 = jaw.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(126, 20).addBox(-0.5F, -1.85F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(0.0001F, 5.2661F, -16.5881F, 0.2585F, 0.0292F, 0.0026F));

		PartDefinition cube_r131 = jaw.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(131, 18).addBox(-0.5F, -0.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.0191F, 4.945F, -15.9664F, -1.0941F, 0.0292F, 0.0026F));

		PartDefinition cube_r132 = jaw.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(127, 122).addBox(-0.5F, -0.1F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(0.0292F, 3.9525F, -15.7068F, -1.0068F, 0.0292F, 0.0026F));

		PartDefinition cube_r133 = jaw.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(112, 122).addBox(-0.5F, -0.2F, -0.55F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.0662F, 3.9332F, -14.4426F, -1.2337F, 0.0292F, 0.0026F));

		PartDefinition cube_r134 = jaw.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(9, 111).addBox(-0.5F, -2.5F, -0.55F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(0.0662F, 3.9332F, -14.4426F, -1.4082F, 0.0292F, 0.0026F));

		PartDefinition cube_r135 = jaw.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(128, 80).addBox(-0.85F, -0.85F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.803F, 4.8666F, -19.661F, -0.0719F, -0.1215F, -0.2366F));

		PartDefinition cube_r136 = jaw.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(77, 128).addBox(-0.7623F, 0.0476F, 1.33F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(0.9141F, 3.7918F, -21.3915F, -0.1009F, -0.0988F, 0.0258F));

		PartDefinition cube_r137 = jaw.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(51, 132).addBox(-0.85F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.7604F, 4.9058F, -19.3067F, 1.2119F, -0.092F, -0.5634F));

		PartDefinition cube_r138 = jaw.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(119, 23).addBox(-0.85F, -0.85F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.4155F, 4.671F, -17.5043F, 0.2084F, -0.092F, -0.5634F));

		PartDefinition cube_r139 = jaw.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(111, 8).addBox(-1.0038F, -0.8341F, -0.1379F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 4.8918F, -19.2915F, 0.127F, -0.1893F, 0.0014F));

		PartDefinition cube_r140 = jaw.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(113, 102).addBox(-0.85F, -0.85F, -0.95F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.5803F, 4.6497F, -20.8525F, -0.2861F, 0.2192F, -0.3192F));

		PartDefinition cube_r141 = jaw.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(113, 98).addBox(-1.3686F, -0.1224F, -0.3673F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 3.7918F, -21.3915F, -0.2204F, 0.2852F, -0.0574F));

		PartDefinition cube_r142 = jaw.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(109, 55).addBox(-1.0038F, -1.1301F, -0.117F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(0.9141F, 4.8918F, -19.2915F, 0.2055F, -0.1893F, 0.0014F));

		PartDefinition cube_r143 = jaw.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(128, 41).addBox(-0.7623F, -0.1546F, 1.3103F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 3.7918F, -21.3915F, -0.0572F, -0.0988F, 0.0258F));

		PartDefinition cube_r144 = jaw.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(73, 115).addBox(-1.3686F, -0.1732F, -0.4778F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(0.9141F, 3.7918F, -21.3915F, -0.0633F, 0.2852F, -0.0574F));

		PartDefinition cube_r145 = jaw.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(15, 98).addBox(-1.4543F, -1.2107F, -2.5483F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 4.8918F, -19.2915F, -0.0033F, -0.0056F, -0.0008F));

		PartDefinition cube_r146 = jaw.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(80, 100).addBox(-0.5F, -0.2F, -3.9F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.088F, 2.8283F, -13.7951F, 0.1887F, 0.0292F, 0.0026F));

		PartDefinition cube_r147 = jaw.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(33, 120).addBox(-1.1976F, -1.562F, -0.7803F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, 3.7918F, -21.3915F, 0.5235F, 0.4616F, 0.3649F));

		PartDefinition cube_r148 = jaw.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(122, 4).addBox(-1.2183F, -1.5657F, -1.0517F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, 3.7918F, -21.3915F, 0.7214F, 0.2946F, 0.3104F));

		PartDefinition cube_r149 = jaw.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(5, 127).addBox(-0.5F, -1.2F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.7718F, 3.4722F, -19.503F, 0.2394F, 0.164F, 0.3015F));

		PartDefinition cube_r150 = jaw.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(95, 120).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.4977F, 3.2105F, -20.8095F, 0.3287F, 0.2946F, 0.3104F));

		PartDefinition cube_r151 = jaw.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(26, 122).addBox(-1.1949F, -1.9017F, -0.3108F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(14, 122).addBox(-1.1949F, -2.1017F, 0.1892F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, 4.8918F, -19.2915F, 0.2064F, -0.2308F, 0.3593F));

		PartDefinition cube_r152 = jaw.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(127, 4).addBox(-1.1569F, -0.8523F, -13.6107F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(120, 100).addBox(-1.1569F, -1.3523F, -14.6107F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -3.7915F, 0.1638F, -0.0702F, 0.3988F));

		PartDefinition cube_r153 = jaw.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(126, 92).addBox(-1.1949F, -1.8575F, 0.9363F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, 4.8918F, -19.2915F, 0.2501F, -0.2308F, 0.3593F));

		PartDefinition cube_r154 = jaw.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(127, 24).addBox(-0.3672F, -1.9503F, -12.4015F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(117, 123).addBox(-0.4422F, -1.5503F, -11.3015F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -3.7915F, 0.2448F, 0.004F, 0.3541F));

		PartDefinition cube_r155 = jaw.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(7, 123).addBox(-1.0286F, -1.3493F, -10.1831F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(126, 106).addBox(-1.0286F, -1.2493F, -8.9831F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -3.7915F, 0.2585F, 0.0292F, 0.0026F));

		PartDefinition cube_r156 = jaw.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(73, 131).addBox(-1.0286F, -0.4264F, -4.4005F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(131, 71).addBox(-1.0286F, -0.4264F, -5.4005F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(131, 68).addBox(-1.0286F, -0.4264F, -6.1005F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(131, 47).addBox(-1.0286F, -0.4764F, -7.0006F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(128, 89).addBox(-1.0286F, -0.4764F, -8.0006F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -3.7915F, 0.1713F, 0.0292F, 0.0026F));

		PartDefinition cube_r157 = jaw.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(97, 93).addBox(-0.5F, -0.2F, -4.9F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(0.2234F, 1.9336F, -9.2354F, 0.1887F, 0.0292F, 0.0026F));

		PartDefinition cube_r158 = jaw.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(94, 50).addBox(-1.0286F, -0.2546F, -5.8082F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -3.7915F, 0.2149F, 0.0292F, 0.0026F));

		PartDefinition cube_r159 = jaw.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(59, 100).addBox(-0.5F, -0.175F, -3.85F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.3749F, 0.551F, -3.9788F, 0.2762F, 0.0638F, 0.0046F));

		PartDefinition cube_r160 = jaw.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(103, 106).addBox(-0.9252F, -0.4258F, -1.8643F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.148F))
				.texOffs(113, 65).addBox(-0.9252F, -0.8258F, -1.8643F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -2.1915F, 0.2326F, 0.0638F, 0.0046F));

		PartDefinition cube_r161 = jaw.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(62, 127).addBox(-0.9278F, -0.1345F, -0.1527F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.9141F, 0.1418F, -2.3915F, 0.1669F, 0.029F, 0.0041F));

		PartDefinition leftFace = head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3693F, -10.615F, -35.8902F, 0.0F, 0.0175F, 0.0F));

		PartDefinition cube_r162 = leftFace.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(130, 99).addBox(-0.5F, -0.7028F, -1.5763F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(92, 116).addBox(-0.5F, -0.7028F, -1.1763F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.55F, 10.0412F, 34.1567F, 0.3534F, -0.0131F, 0.0F));

		PartDefinition cube_r163 = leftFace.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(63, 119).addBox(-0.5F, 0.2F, -1.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F))
				.texOffs(115, 27).addBox(-0.5F, -0.2F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5006F, 9.3678F, 33.305F, -2.9147F, -0.026F, -0.0034F));

		PartDefinition cube_r164 = leftFace.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(27, 132).addBox(-0.5F, 0.15F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F))
				.texOffs(132, 24).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4589F, 9.008F, 34.8635F, 2.0813F, -0.026F, -0.0034F));

		PartDefinition cube_r165 = leftFace.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(15, 132).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.5162F, 9.4772F, 32.7153F, -1.3875F, -0.026F, -0.0034F));

		PartDefinition cube_r166 = leftFace.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(132, 3).addBox(-0.5F, 0.1F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F))
				.texOffs(132, 0).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.5244F, 8.4905F, 32.2722F, -0.1658F, -0.026F, -0.0034F));

		PartDefinition cube_r167 = leftFace.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(131, 109).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5116F, 8.0813F, 32.7108F, 0.7505F, -0.026F, -0.0034F));

		PartDefinition cube_r168 = leftFace.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(131, 106).addBox(-0.5F, -0.7F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5019F, 8.3645F, 33.1228F, 0.9687F, -0.026F, -0.0034F));

		PartDefinition cube_r169 = leftFace.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(119, 46).addBox(-0.5F, -0.8F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.503F, 8.1772F, 33.0527F, -2.7838F, -0.026F, -0.0034F));

		PartDefinition cube_r170 = leftFace.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(126, 37).addBox(-0.5F, -1.8F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5005F, 7.5775F, 33.0736F, -1.6057F, -0.026F, -0.0034F));

		PartDefinition cube_r171 = leftFace.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(118, 116).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4899F, 7.0831F, 33.4133F, -0.6021F, -0.026F, -0.0034F));

		PartDefinition cube_r172 = leftFace.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(131, 92).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4746F, 6.873F, 33.9752F, 0.3578F, -0.026F, -0.0034F));

		PartDefinition cube_r173 = leftFace.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(131, 77).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4589F, 6.7895F, 34.5691F, 1.7105F, -0.026F, -0.0034F));

		PartDefinition cube_r174 = leftFace.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(131, 74).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4441F, 6.9143F, 35.1558F, 2.9322F, -0.026F, -0.0034F));

		PartDefinition cube_r175 = leftFace.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(0, 131).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4305F, 7.139F, 35.7119F, -1.9547F, -0.026F, -0.0034F));

		PartDefinition cube_r176 = leftFace.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(127, 130).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.4263F, 7.6914F, 35.9463F, -1.1693F, -0.026F, -0.0034F));

		PartDefinition cube_r177 = leftFace.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(130, 125).addBox(-0.5F, -0.8F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(34, 130).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4399F, 8.1774F, 35.4842F, -0.2967F, -0.026F, -0.0034F));

		PartDefinition cube_r178 = leftFace.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(22, 130).addBox(-0.3925F, -0.2802F, -0.894F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(10, 130).addBox(-0.6675F, -0.2802F, -0.894F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.25F)), PartPose.offsetAndRotation(0.2182F, 7.9578F, 34.0755F, 2.7751F, -0.026F, -0.0034F));

		PartDefinition cube_r179 = leftFace.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(103, 111).addBox(-0.5F, -0.4314F, -1.512F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.55F, 10.0412F, 34.1567F, 0.1527F, -0.0131F, 0.0F));

		PartDefinition cube_r180 = leftFace.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(97, 130).addBox(-0.5F, -0.0185F, -1.4837F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.306F))
				.texOffs(68, 130).addBox(-0.5F, -0.0185F, -1.2837F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.55F, 10.0412F, 34.1567F, 2.8536F, -0.0131F, 0.0F));

		PartDefinition cube_r181 = leftFace.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(130, 8).addBox(-0.5F, -0.0591F, -0.072F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.55F, 10.0412F, 34.1567F, 1.3701F, -0.0131F, 0.0F));

		PartDefinition cube_r182 = leftFace.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(85, 116).addBox(-0.818F, 4.0977F, -13.9978F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4747F, -1.8408F, 12.9496F, 2.2808F, -0.0239F, -0.066F));

		PartDefinition cube_r183 = leftFace.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(102, 129).addBox(-0.8F, -0.875F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.7607F, 6.7478F, 32.9159F, -3.0659F, 0.0498F, 0.0005F));

		PartDefinition cube_r184 = leftFace.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(92, 129).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.3818F, 6.2855F, 32.6115F, 1.953F, 0.0713F, -0.1223F));

		PartDefinition cube_r185 = leftFace.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(97, 127).addBox(-0.5F, -0.5F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.342F, 6.2269F, 32.258F, 0.8092F, 0.0948F, -0.1013F));

		PartDefinition cube_r186 = leftFace.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(31, 125).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.342F, 6.2269F, 32.258F, 1.2019F, 0.0948F, -0.1013F));

		PartDefinition cube_r187 = leftFace.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(47, 120).addBox(-0.452F, 4.4329F, -0.4923F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.2156F, 3.8555F, 24.6416F, 1.2769F, -0.0207F, -0.0606F));

		PartDefinition cube_r188 = leftFace.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(118, 58).addBox(-0.4708F, 0.0904F, -3.6318F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.2156F, 3.8555F, 24.6416F, 2.6906F, -0.0197F, -0.0617F));

		PartDefinition cube_r189 = leftFace.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(72, 127).addBox(-0.4708F, 3.2434F, -0.2699F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.2156F, 3.8555F, 24.6416F, 1.2245F, -0.0197F, -0.0617F));

		PartDefinition cube_r190 = leftFace.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(67, 127).addBox(-0.4937F, 3.8417F, -0.3394F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.2156F, 3.8555F, 24.6416F, 1.2418F, -0.0152F, -0.0659F));

		PartDefinition cube_r191 = leftFace.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(87, 129).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.2283F, 3.7789F, 25.396F, 1.4156F, -0.0119F, -0.063F));

		PartDefinition cube_r192 = leftFace.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(82, 129).addBox(-0.818F, 10.4947F, -7.8169F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4747F, -1.8408F, 12.9496F, 1.7223F, -0.0239F, -0.066F));

		PartDefinition cube_r193 = leftFace.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(112, 130).addBox(-0.5F, -0.2F, -1.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F))
				.texOffs(107, 130).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.4224F, 7.4121F, 27.3631F, 2.6383F, -0.0147F, -0.0662F));

		PartDefinition cube_r194 = leftFace.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(110, 93).addBox(-0.5F, -0.2F, -2.8F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.3703F, 5.9276F, 25.2292F, 2.5338F, -0.0216F, -0.0661F));

		PartDefinition cube_r195 = leftFace.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(33, 116).addBox(-0.5F, -0.5F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.3165F, 4.6736F, 24.1926F, 2.4467F, -0.0274F, -0.0655F));

		PartDefinition cube_r196 = leftFace.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(107, 133).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.5271F, 10.8498F, 31.1434F, 2.6283F, 0.0268F, -0.0494F));

		PartDefinition cube_r197 = leftFace.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(93, 133).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.195F)), PartPose.offsetAndRotation(0.5072F, 10.1714F, 31.6528F, -3.0004F, 0.0268F, -0.0494F));

		PartDefinition cube_r198 = leftFace.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(133, 89).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.4735F, 9.6431F, 31.3704F, -2.6513F, 0.0268F, -0.0494F));

		PartDefinition cube_r199 = leftFace.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(133, 86).addBox(-0.5F, -0.65F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.4479F, 9.2123F, 31.2085F, -2.564F, 0.0268F, -0.0494F));

		PartDefinition cube_r200 = leftFace.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(53, 129).addBox(-0.5F, -0.55F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.4479F, 9.2123F, 31.2085F, -2.9567F, 0.0268F, -0.0494F));

		PartDefinition cube_r201 = leftFace.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(103, 75).addBox(-0.5F, -0.375F, -4.2F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.4141F, 7.5598F, 28.069F, 2.5429F, -0.0325F, -0.0646F));

		PartDefinition cube_r202 = leftFace.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(122, 130).addBox(-0.8F, -0.2F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(1.0126F, -2.4655F, 16.4419F, -0.6979F, 0.3112F, 0.3348F));

		PartDefinition cube_r203 = leftFace.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(41, 129).addBox(-0.1917F, -0.7072F, 1.1289F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.4747F, -3.1408F, 14.8496F, -0.7479F, -0.1003F, -0.1227F));

		PartDefinition cube_r204 = leftFace.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(119, 93).addBox(-0.8F, -0.2F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.6937F, -3.154F, 15.6857F, -0.6091F, 0.5759F, 0.1166F));

		PartDefinition cube_r205 = leftFace.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(70, 119).addBox(-0.7377F, -0.7669F, -0.3505F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.4747F, -3.1408F, 14.8496F, -0.798F, 0.1717F, -0.3811F));

		PartDefinition cube_r206 = leftFace.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(29, 129).addBox(-0.5861F, -0.6982F, -1.6039F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.6305F, -1.0189F, 17.1131F, -0.7849F, -0.1214F, 0.1196F));

		PartDefinition cube_r207 = leftFace.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(42, 114).addBox(-0.5861F, -0.5557F, -1.4974F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.6305F, -1.0189F, 17.1131F, -1.0031F, -0.1214F, 0.1196F));

		PartDefinition cube_r208 = leftFace.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(19, 125).addBox(-0.5F, -1.8F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.5047F, -0.6447F, 17.0597F, -2.3208F, -0.1255F, 0.1159F));

		PartDefinition cube_r209 = leftFace.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(103, 81).addBox(-0.8F, -0.8F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.7474F, -1.1283F, 18.0348F, 2.4506F, 0.1605F, 0.4538F));

		PartDefinition cube_r210 = leftFace.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(102, 100).addBox(-0.5861F, -0.1263F, -2.6129F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.6305F, -1.0189F, 17.1131F, 2.4439F, -0.1214F, 0.1196F));

		PartDefinition cube_r211 = leftFace.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(127, 0).addBox(-0.45F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.1248F, -3.3689F, 14.6964F, 1.4842F, -0.1859F, -0.5139F));

		PartDefinition cube_r212 = leftFace.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(52, 121).addBox(-0.5F, -1.8F, -0.55F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(1.0092F, -1.9613F, 15.1219F, 2.4637F, -0.0516F, -0.5475F));

		PartDefinition cube_r213 = leftFace.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(125, 64).addBox(-0.75F, -1.6358F, -0.9799F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.5997F, -3.1408F, 14.8496F, 2.3328F, -0.0516F, -0.5475F));

		PartDefinition cube_r214 = leftFace.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(107, 120).addBox(-0.75F, -1.8358F, -0.4799F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.5997F, -3.1408F, 14.8496F, 1.9837F, -0.0516F, -0.5475F));

		PartDefinition cube_r215 = leftFace.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(36, 126).addBox(-0.5F, -0.6F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9942F, -1.8001F, 15.6943F, 2.4354F, -0.2415F, -0.2539F));

		PartDefinition cube_r216 = leftFace.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(126, 110).addBox(-0.5492F, -0.9481F, 0.5308F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(82, 125).addBox(-0.5742F, -1.5481F, -0.6442F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(125, 8).addBox(-0.5742F, -1.4481F, -0.0442F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.6305F, -1.0189F, 17.1131F, 2.4278F, -0.3041F, -0.0952F));

		PartDefinition cube_r217 = leftFace.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(130, 117).addBox(-0.5F, -0.625F, -8.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(117, 130).addBox(-0.5F, -0.65F, -7.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(130, 114).addBox(-0.5F, -0.6F, -7.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(17, 129).addBox(-0.5F, -0.5F, -6.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(133, 40).addBox(-0.5F, -0.35F, -5.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(20, 133).addBox(-0.5F, -0.45F, -5.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(129, 15).addBox(-0.5F, -0.3F, -4.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(77, 124).addBox(-0.5F, -0.2F, -3.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(87, 125).addBox(-0.5F, -0.1F, -2.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(92, 125).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(124, 16).addBox(-0.5F, -0.1F, -1.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.3368F, 3.757F, 20.8213F, 2.6561F, -0.0239F, -0.066F));

		PartDefinition cube_r218 = leftFace.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(12, 126).addBox(-0.5F, -1.5F, 3.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(125, 116).addBox(-0.5F, -1.3F, 1.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(105, 125).addBox(-0.5F, -1.2F, 0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(125, 100).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.236F, 2.0969F, 20.4552F, 2.5252F, -0.0239F, -0.066F));

		PartDefinition cube_r219 = leftFace.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(28, 98).addBox(-0.4727F, -0.8296F, -0.204F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.1843F, 4.0705F, 27.1403F, 2.7332F, -0.008F, -0.0641F));

		PartDefinition cube_r220 = leftFace.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(0, 111).addBox(-0.5F, -0.2F, -0.6F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.199F)), PartPose.offsetAndRotation(0.2416F, 1.6266F, 19.6519F, 2.4512F, -0.0308F, -0.0649F));

		PartDefinition cube_r221 = leftFace.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(111, 0).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.29F, 3.487F, 22.0049F, 2.473F, -0.0308F, -0.0649F));

		PartDefinition cube_r222 = leftFace.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(99, 14).addBox(-0.5F, -1.1F, -1.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.193F))
				.texOffs(94, 58).addBox(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.1851F, 1.7426F, 21.7287F, 2.5341F, -0.0308F, -0.0649F));

		PartDefinition cube_r223 = leftFace.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(21, 120).addBox(-0.8F, -0.15F, -0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.6111F, 6.026F, 32.8088F, -1.8769F, 0.0658F, -0.0263F));

		PartDefinition cube_r224 = leftFace.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(37, 105).addBox(-0.5F, -0.2F, -2.9F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.2887F, 3.4291F, 21.9233F, 2.5254F, -0.0308F, -0.0649F));

		PartDefinition cube_r225 = leftFace.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(5, 131).addBox(-0.847F, -0.847F, -0.153F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(0.5372F, 7.2178F, 36.871F, 2.4485F, 0.5609F, -0.5067F));

		PartDefinition rightFace = head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2979F, -10.615F, -35.8902F, 0.0F, -0.0175F, 0.0F));

		PartDefinition cube_r226 = rightFace.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(130, 99).mirror().addBox(-0.5F, -0.7028F, -1.5763F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(92, 116).mirror().addBox(-0.5F, -0.7028F, -1.1763F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.55F, 10.0412F, 34.1567F, 0.3534F, 0.0131F, 0.0F));

		PartDefinition cube_r227 = rightFace.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(63, 119).mirror().addBox(-0.5F, 0.2F, -1.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)).mirror(false)
				.texOffs(115, 27).mirror().addBox(-0.5F, -0.2F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.5006F, 9.3678F, 33.305F, -2.9147F, 0.026F, 0.0034F));

		PartDefinition cube_r228 = rightFace.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(27, 132).mirror().addBox(-0.5F, 0.15F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false)
				.texOffs(132, 24).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.4589F, 9.008F, 34.8635F, 2.0813F, 0.026F, 0.0034F));

		PartDefinition cube_r229 = rightFace.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(15, 132).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.5162F, 9.4772F, 32.7153F, -1.3875F, 0.026F, 0.0034F));

		PartDefinition cube_r230 = rightFace.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(132, 3).mirror().addBox(-0.5F, 0.1F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(132, 0).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.5244F, 8.4905F, 32.2722F, -0.1658F, 0.026F, 0.0034F));

		PartDefinition cube_r231 = rightFace.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(131, 109).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.5116F, 8.0813F, 32.7108F, 0.7505F, 0.026F, 0.0034F));

		PartDefinition cube_r232 = rightFace.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(131, 106).mirror().addBox(-0.5F, -0.7F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.5019F, 8.3645F, 33.1228F, 0.9687F, 0.026F, 0.0034F));

		PartDefinition cube_r233 = rightFace.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(119, 46).mirror().addBox(-0.5F, -0.8F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.503F, 8.1772F, 33.0527F, -2.7838F, 0.026F, 0.0034F));

		PartDefinition cube_r234 = rightFace.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(126, 37).mirror().addBox(-0.5F, -1.8F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.5005F, 7.5775F, 33.0736F, -1.6057F, 0.026F, 0.0034F));

		PartDefinition cube_r235 = rightFace.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(118, 116).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4899F, 7.0831F, 33.4133F, -0.6021F, 0.026F, 0.0034F));

		PartDefinition cube_r236 = rightFace.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(131, 92).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.4746F, 6.873F, 33.9752F, 0.3578F, 0.026F, 0.0034F));

		PartDefinition cube_r237 = rightFace.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(131, 77).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4589F, 6.7895F, 34.5691F, 1.7105F, 0.026F, 0.0034F));

		PartDefinition cube_r238 = rightFace.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(131, 74).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.4441F, 6.9143F, 35.1558F, 2.9322F, 0.026F, 0.0034F));

		PartDefinition cube_r239 = rightFace.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(0, 131).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4305F, 7.139F, 35.7119F, -1.9547F, 0.026F, 0.0034F));

		PartDefinition cube_r240 = rightFace.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(127, 130).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.4263F, 7.6914F, 35.9463F, -1.1693F, 0.026F, 0.0034F));

		PartDefinition cube_r241 = rightFace.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(130, 125).mirror().addBox(-0.5F, -0.8F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(34, 130).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4399F, 8.1774F, 35.4842F, -0.2967F, 0.026F, 0.0034F));

		PartDefinition cube_r242 = rightFace.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(22, 130).mirror().addBox(-0.6075F, -0.2802F, -0.894F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(10, 130).mirror().addBox(-0.3325F, -0.2802F, -0.894F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.25F)).mirror(false), PartPose.offsetAndRotation(-0.2182F, 7.9578F, 34.0755F, 2.7751F, 0.026F, 0.0034F));

		PartDefinition cube_r243 = rightFace.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(103, 111).mirror().addBox(-0.5F, -0.4314F, -1.512F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.55F, 10.0412F, 34.1567F, 0.1527F, 0.0131F, 0.0F));

		PartDefinition cube_r244 = rightFace.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(97, 130).mirror().addBox(-0.5F, -0.0185F, -1.4837F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.306F)).mirror(false)
				.texOffs(68, 130).mirror().addBox(-0.5F, -0.0185F, -1.2837F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.55F, 10.0412F, 34.1567F, 2.8536F, 0.0131F, 0.0F));

		PartDefinition cube_r245 = rightFace.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(130, 8).mirror().addBox(-0.5F, -0.0591F, -0.072F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.55F, 10.0412F, 34.1567F, 1.3701F, 0.0131F, 0.0F));

		PartDefinition cube_r246 = rightFace.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(85, 116).mirror().addBox(-0.182F, 4.0977F, -13.9978F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.4747F, -1.8408F, 12.9496F, 2.2808F, 0.0239F, 0.066F));

		PartDefinition cube_r247 = rightFace.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(102, 129).mirror().addBox(-0.2F, -0.875F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.7607F, 6.7478F, 32.9159F, -3.0659F, -0.0498F, -0.0005F));

		PartDefinition cube_r248 = rightFace.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(92, 129).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.3818F, 6.2855F, 32.6115F, 1.953F, -0.0713F, 0.1223F));

		PartDefinition cube_r249 = rightFace.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(97, 127).mirror().addBox(-0.5F, -0.5F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.342F, 6.2269F, 32.258F, 0.8092F, -0.0948F, 0.1013F));

		PartDefinition cube_r250 = rightFace.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(31, 125).mirror().addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.342F, 6.2269F, 32.258F, 1.2019F, -0.0948F, 0.1013F));

		PartDefinition cube_r251 = rightFace.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(47, 120).mirror().addBox(-0.548F, 4.4329F, -0.4923F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.2156F, 3.8555F, 24.6416F, 1.2769F, 0.0207F, 0.0606F));

		PartDefinition cube_r252 = rightFace.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(118, 58).mirror().addBox(-0.5292F, 0.0904F, -3.6318F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.2156F, 3.8555F, 24.6416F, 2.6906F, 0.0197F, 0.0617F));

		PartDefinition cube_r253 = rightFace.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(72, 127).mirror().addBox(-0.5292F, 3.2434F, -0.2699F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.2156F, 3.8555F, 24.6416F, 1.2245F, 0.0197F, 0.0617F));

		PartDefinition cube_r254 = rightFace.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(67, 127).mirror().addBox(-0.5062F, 3.8417F, -0.3394F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.2156F, 3.8555F, 24.6416F, 1.2418F, 0.0152F, 0.0659F));

		PartDefinition cube_r255 = rightFace.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(87, 129).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.2283F, 3.7789F, 25.396F, 1.4156F, 0.0119F, 0.063F));

		PartDefinition cube_r256 = rightFace.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(82, 129).mirror().addBox(-0.182F, 10.4947F, -7.8169F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.4747F, -1.8408F, 12.9496F, 1.7223F, 0.0239F, 0.066F));

		PartDefinition cube_r257 = rightFace.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(112, 130).mirror().addBox(-0.5F, -0.2F, -1.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(107, 130).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.4224F, 7.4121F, 27.3631F, 2.6383F, 0.0147F, 0.0662F));

		PartDefinition cube_r258 = rightFace.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(110, 93).mirror().addBox(-0.5F, -0.2F, -2.8F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.3703F, 5.9276F, 25.2292F, 2.5338F, 0.0216F, 0.0661F));

		PartDefinition cube_r259 = rightFace.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(33, 116).mirror().addBox(-0.5F, -0.5F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.3165F, 4.6736F, 24.1926F, 2.4467F, 0.0274F, 0.0655F));

		PartDefinition cube_r260 = rightFace.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(107, 133).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.5271F, 10.8498F, 31.1434F, 2.6283F, -0.0268F, 0.0494F));

		PartDefinition cube_r261 = rightFace.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(93, 133).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.195F)).mirror(false), PartPose.offsetAndRotation(-0.5072F, 10.1714F, 31.6528F, -3.0004F, -0.0268F, 0.0494F));

		PartDefinition cube_r262 = rightFace.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(133, 89).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.4735F, 9.6431F, 31.3704F, -2.6513F, -0.0268F, 0.0494F));

		PartDefinition cube_r263 = rightFace.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(133, 86).mirror().addBox(-0.5F, -0.65F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.4479F, 9.2123F, 31.2085F, -2.564F, -0.0268F, 0.0494F));

		PartDefinition cube_r264 = rightFace.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(53, 129).mirror().addBox(-0.5F, -0.55F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.4479F, 9.2123F, 31.2085F, -2.9567F, -0.0268F, 0.0494F));

		PartDefinition cube_r265 = rightFace.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(103, 75).mirror().addBox(-0.5F, -0.375F, -4.2F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.4141F, 7.5598F, 28.069F, 2.5429F, 0.0325F, 0.0646F));

		PartDefinition cube_r266 = rightFace.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(122, 130).mirror().addBox(-0.2F, -0.2F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-1.0126F, -2.4655F, 16.4419F, -0.6979F, -0.3112F, -0.3348F));

		PartDefinition cube_r267 = rightFace.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(41, 129).mirror().addBox(-0.8083F, -0.7072F, 1.1289F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.4747F, -3.1408F, 14.8496F, -0.7479F, 0.1003F, 0.1227F));

		PartDefinition cube_r268 = rightFace.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(119, 93).mirror().addBox(-0.2F, -0.2F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.6937F, -3.154F, 15.6857F, -0.6091F, -0.5759F, -0.1166F));

		PartDefinition cube_r269 = rightFace.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(70, 119).mirror().addBox(-0.2623F, -0.7669F, -0.3505F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.4747F, -3.1408F, 14.8496F, -0.798F, -0.1717F, 0.3811F));

		PartDefinition cube_r270 = rightFace.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(29, 129).mirror().addBox(-0.4138F, -0.6982F, -1.6039F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.6305F, -1.0189F, 17.1131F, -0.7849F, 0.1214F, -0.1196F));

		PartDefinition cube_r271 = rightFace.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(42, 114).mirror().addBox(-0.4138F, -0.5557F, -1.4974F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.6305F, -1.0189F, 17.1131F, -1.0031F, 0.1214F, -0.1196F));

		PartDefinition cube_r272 = rightFace.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(19, 125).mirror().addBox(-0.5F, -1.8F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.5047F, -0.6447F, 17.0597F, -2.3208F, 0.1255F, -0.1159F));

		PartDefinition cube_r273 = rightFace.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(103, 81).mirror().addBox(-0.2F, -0.8F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.7474F, -1.1283F, 18.0348F, 2.4506F, -0.1605F, -0.4538F));

		PartDefinition cube_r274 = rightFace.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(102, 100).mirror().addBox(-0.4138F, -0.1263F, -2.6129F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.6305F, -1.0189F, 17.1131F, 2.4439F, 0.1214F, -0.1196F));

		PartDefinition cube_r275 = rightFace.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(127, 0).mirror().addBox(-0.55F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.1248F, -3.3689F, 14.6964F, 1.4842F, 0.1859F, 0.5139F));

		PartDefinition cube_r276 = rightFace.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(52, 121).mirror().addBox(-0.5F, -1.8F, -0.55F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-1.0092F, -1.9613F, 15.1219F, 2.4637F, 0.0516F, 0.5475F));

		PartDefinition cube_r277 = rightFace.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(125, 64).mirror().addBox(-0.25F, -1.6358F, -0.9799F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.5997F, -3.1408F, 14.8496F, 2.3328F, 0.0516F, 0.5475F));

		PartDefinition cube_r278 = rightFace.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(107, 120).mirror().addBox(-0.25F, -1.8358F, -0.4799F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.5997F, -3.1408F, 14.8496F, 1.9837F, 0.0516F, 0.5475F));

		PartDefinition cube_r279 = rightFace.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(36, 126).mirror().addBox(-0.5F, -0.6F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.9942F, -1.8001F, 15.6943F, 2.4354F, 0.2415F, 0.2539F));

		PartDefinition cube_r280 = rightFace.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(126, 110).mirror().addBox(-0.4508F, -0.9481F, 0.5308F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(82, 125).mirror().addBox(-0.4258F, -1.5481F, -0.6442F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(125, 8).mirror().addBox(-0.4258F, -1.4481F, -0.0442F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.6305F, -1.0189F, 17.1131F, 2.4278F, 0.3041F, 0.0952F));

		PartDefinition cube_r281 = rightFace.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(130, 117).mirror().addBox(-0.5F, -0.625F, -8.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(117, 130).mirror().addBox(-0.5F, -0.65F, -7.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(130, 114).mirror().addBox(-0.5F, -0.6F, -7.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(17, 129).mirror().addBox(-0.5F, -0.5F, -6.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(133, 40).mirror().addBox(-0.5F, -0.35F, -5.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(20, 133).mirror().addBox(-0.5F, -0.45F, -5.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(129, 15).mirror().addBox(-0.5F, -0.3F, -4.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(77, 124).mirror().addBox(-0.5F, -0.2F, -3.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(87, 125).mirror().addBox(-0.5F, -0.1F, -2.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(92, 125).mirror().addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(124, 16).mirror().addBox(-0.5F, -0.1F, -1.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.3368F, 3.757F, 20.8213F, 2.6561F, 0.0239F, 0.066F));

		PartDefinition cube_r282 = rightFace.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(12, 126).mirror().addBox(-0.5F, -1.5F, 3.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(125, 116).mirror().addBox(-0.5F, -1.3F, 1.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(105, 125).mirror().addBox(-0.5F, -1.2F, 0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(125, 100).mirror().addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.236F, 2.0969F, 20.4552F, 2.5252F, 0.0239F, 0.066F));

		PartDefinition cube_r283 = rightFace.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(28, 98).mirror().addBox(-0.5273F, -0.8296F, -0.204F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.1843F, 4.0705F, 27.1403F, 2.7332F, 0.008F, 0.0641F));

		PartDefinition cube_r284 = rightFace.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(0, 111).mirror().addBox(-0.5F, -0.2F, -0.6F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.199F)).mirror(false), PartPose.offsetAndRotation(-0.2416F, 1.6266F, 19.6519F, 2.4512F, 0.0308F, 0.0649F));

		PartDefinition cube_r285 = rightFace.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(111, 0).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.29F, 3.487F, 22.0049F, 2.473F, 0.0308F, 0.0649F));

		PartDefinition cube_r286 = rightFace.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(99, 14).mirror().addBox(-0.5F, -1.1F, -1.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.193F)).mirror(false)
				.texOffs(94, 58).mirror().addBox(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.1851F, 1.7426F, 21.7287F, 2.5341F, 0.0308F, 0.0649F));

		PartDefinition cube_r287 = rightFace.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(21, 120).mirror().addBox(-0.2F, -0.15F, -0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.6111F, 6.026F, 32.8088F, -1.8769F, -0.0658F, 0.0263F));

		PartDefinition cube_r288 = rightFace.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(37, 105).mirror().addBox(-0.5F, -0.2F, -2.9F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.2887F, 3.4291F, 21.9233F, 2.5254F, 0.0308F, 0.0649F));

		PartDefinition cube_r289 = rightFace.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(5, 131).mirror().addBox(-0.153F, -0.847F, -0.153F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)).mirror(false), PartPose.offsetAndRotation(-0.5372F, 7.2178F, 36.871F, 2.4485F, -0.5609F, 0.5067F));

		PartDefinition leftwing1 = chest1.addOrReplaceChild("leftwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(4.8786F, 3.3446F, -0.3065F, 0.944F, -1.3429F, -1.2276F));

		PartDefinition cube_r290 = leftwing1.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(120, 97).addBox(0.1F, 0.8F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.8925F, -0.548F, -0.212F, -1.1373F, 0.4249F, 0.1885F));

		PartDefinition cube_r291 = leftwing1.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(110, 43).addBox(-2.05F, -0.525F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(7.8866F, 0.662F, -3.1332F, -1.1207F, 0.4959F, 0.226F));

		PartDefinition cube_r292 = leftwing1.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(94, 66).addBox(-5.2F, -0.3F, -0.5F, 8.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(7.325F, 0.2881F, -2.2304F, -1.1466F, 0.3773F, 0.1649F));

		PartDefinition cube_r293 = leftwing1.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(99, 47).addBox(-2.5F, -0.3F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(2.3435F, -0.5682F, -0.163F, -1.1339F, 0.4407F, 0.1966F));

		PartDefinition cube_r294 = leftwing1.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(44, 133).addBox(-0.575F, -1.425F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F))
				.texOffs(132, 128).addBox(-0.575F, -0.725F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.7468F, -1.0001F, 0.8796F, -1.0208F, 0.7493F, 0.3956F));

		PartDefinition cube_r295 = leftwing1.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(83, 132).addBox(0.975F, -1.025F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F))
				.texOffs(77, 121).addBox(-0.025F, -1.2F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.8827F, -0.7926F, 0.3786F, -1.0751F, 0.6358F, 0.3107F));

		PartDefinition cube_r296 = leftwing1.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(128, 83).addBox(0.175F, 0.175F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.3159F, -0.6508F, 0.0364F, -1.1767F, -0.0806F, -0.0335F));

		PartDefinition cube_r297 = leftwing1.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(126, 46).addBox(0.075F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0698F, -0.8267F, 0.461F, -1.0751F, -0.6358F, -0.3107F));

		PartDefinition cube_r298 = leftwing1.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(121, 84).addBox(-0.525F, -2.15F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.746F, -0.6893F, 0.1293F, 1.0483F, 0.6968F, 2.7876F));

		PartDefinition cube_r299 = leftwing1.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(126, 72).addBox(-0.5F, -1.3F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.8216F, -0.2394F, -0.957F, -1.0121F, 0.7642F, 0.4082F));

		PartDefinition leftwing2 = leftwing1.addOrReplaceChild("leftwing2", CubeListBuilder.create().texOffs(75, 87).addBox(-1.3789F, -0.0386F, -0.7429F, 1.0F, 18.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.026F, 0.2515F, -3.0399F, -2.341F, -0.9367F, -2.3173F));

		PartDefinition cube_r300 = leftwing2.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(5, 91).addBox(0.4F, -7.5F, -0.5F, 1.0F, 18.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.1789F, 7.4614F, -0.4429F, 0.0F, 0.0F, 0.0218F));

		PartDefinition cube_r301 = leftwing2.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(113, 116).addBox(-1.5824F, -4.2336F, -0.5694F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.8364F, 18.9119F, 0.461F, 0.0F, -1.5708F, 0.1658F));

		PartDefinition cube_r302 = leftwing2.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(132, 27).addBox(-1.5824F, -0.7179F, -0.5068F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.8364F, 18.9119F, 0.461F, 0.0F, -1.5708F, 0.3054F));

		PartDefinition leftwing3 = leftwing2.addOrReplaceChild("leftwing3", CubeListBuilder.create().texOffs(35, 73).addBox(-1.1096F, 0.6238F, 0.049F, 1.0F, 11.0F, 1.0F, new CubeDeformation(-0.11F))
				.texOffs(40, 73).addBox(-0.6096F, 0.6238F, 0.049F, 1.0F, 11.0F, 1.0F, new CubeDeformation(-0.115F)), PartPose.offsetAndRotation(-0.381F, 18.6513F, -0.6609F, 0.1346F, 0.0394F, 2.6483F));

		PartDefinition cube_r303 = leftwing3.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(114, 81).addBox(-0.2F, -0.8F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(-0.6096F, 0.9238F, 0.549F, 0.0F, 0.0F, -0.48F));

		PartDefinition lefthand2 = leftwing3.addOrReplaceChild("lefthand2", CubeListBuilder.create().texOffs(94, 0).addBox(-2.0495F, -0.3636F, -0.0678F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3564F, 11.232F, 0.3813F, -1.0944F, -0.3216F, -0.796F));

		PartDefinition leftwing4 = leftwing3.addOrReplaceChild("leftwing4", CubeListBuilder.create().texOffs(49, 0).addBox(-0.8049F, -0.5664F, 0.146F, 1.0F, 1.0F, 21.0F, new CubeDeformation(0.0F))
				.texOffs(49, 23).addBox(-1.2049F, -0.5664F, 0.146F, 1.0F, 1.0F, 21.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.8355F, 10.7323F, 0.6227F, 1.6964F, 0.435F, -2.9746F));

		PartDefinition leftwing5 = leftwing4.addOrReplaceChild("leftwing5", CubeListBuilder.create().texOffs(0, 0).addBox(-0.3057F, -0.7945F, -0.1036F, 1.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6287F, 0.263F, 21.1596F, 0.0327F, 0.1624F, -0.0054F));

		PartDefinition leftwing6 = leftwing5.addOrReplaceChild("leftwing6", CubeListBuilder.create().texOffs(45, 69).addBox(-0.1991F, -0.8283F, -0.087F, 1.0F, 1.0F, 16.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0899F, 0.1854F, 22.9152F, 0.1092F, 0.2029F, 0.0069F));

		PartDefinition leftwing7 = leftwing6.addOrReplaceChild("leftwing7", CubeListBuilder.create().texOffs(80, 69).addBox(-0.3027F, -0.5905F, -0.0992F, 1.0F, 1.0F, 10.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0694F, -0.1951F, 15.7813F, 0.0886F, 0.2178F, 0.0F));

		PartDefinition rightwing1 = chest1.addOrReplaceChild("rightwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.0755F, 3.6943F, 0.232F, 1.4099F, 1.0484F, 1.3987F));

		PartDefinition cube_r304 = rightwing1.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(100, 120).addBox(-2.1F, 0.8F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8925F, -0.548F, -0.212F, -1.1373F, -0.4249F, -0.1885F));

		PartDefinition cube_r305 = rightwing1.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(111, 5).addBox(-1.95F, -0.525F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-7.8866F, 0.662F, -3.1332F, -1.1207F, -0.4959F, -0.226F));

		PartDefinition cube_r306 = rightwing1.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(56, 97).addBox(-2.8F, -0.3F, -0.5F, 8.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-7.325F, 0.2881F, -2.2304F, -1.1466F, -0.3773F, -0.1649F));

		PartDefinition cube_r307 = rightwing1.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(15, 105).addBox(-2.5F, -0.3F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-2.3435F, -0.5682F, -0.1631F, -1.1339F, -0.4407F, -0.1966F));

		PartDefinition cube_r308 = rightwing1.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(66, 133).addBox(-0.425F, -1.425F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F))
				.texOffs(132, 131).addBox(-0.425F, -0.725F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.7468F, -1.0001F, 0.8796F, -1.0208F, -0.7493F, -0.3956F));

		PartDefinition cube_r309 = rightwing1.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(88, 132).addBox(-1.975F, -1.025F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F))
				.texOffs(121, 81).addBox(-1.975F, -1.2F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.8827F, -0.7926F, 0.3786F, -1.0751F, -0.6358F, -0.3107F));

		PartDefinition cube_r310 = rightwing1.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(128, 86).addBox(-1.175F, 0.175F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.3159F, -0.6509F, 0.0364F, -1.1767F, 0.0806F, 0.0335F));

		PartDefinition cube_r311 = rightwing1.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(48, 126).addBox(-1.075F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0698F, -0.8267F, 0.461F, -1.0751F, 0.6358F, 0.3107F));

		PartDefinition cube_r312 = rightwing1.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(121, 87).addBox(-1.475F, -2.15F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.746F, -0.6893F, 0.1293F, 1.0483F, -0.6968F, -2.7876F));

		PartDefinition cube_r313 = rightwing1.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(126, 76).addBox(-0.5F, -1.3F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.8216F, -0.2394F, -0.957F, -1.0121F, -0.7642F, -0.4082F));

		PartDefinition rightwing2 = rightwing1.addOrReplaceChild("rightwing2", CubeListBuilder.create().texOffs(0, 91).addBox(0.3789F, -0.0386F, -0.7429F, 1.0F, 18.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.026F, 0.2515F, -3.0399F, -2.3971F, 0.9991F, 2.0316F));

		PartDefinition cube_r314 = rightwing2.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(10, 91).addBox(-1.4F, -7.5F, -0.5F, 1.0F, 18.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.1789F, 7.4614F, -0.4429F, 0.0F, 0.0F, -0.0218F));

		PartDefinition cube_r315 = rightwing2.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(119, 17).addBox(0.5824F, -4.2336F, -0.5694F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(-0.8364F, 18.9119F, 0.461F, 0.0F, 1.5708F, -0.1658F));

		PartDefinition cube_r316 = rightwing2.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(78, 132).addBox(0.5824F, -0.7179F, -0.5068F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(-0.8364F, 18.9119F, 0.461F, 0.0F, 1.5708F, -0.3054F));

		PartDefinition rightwing3 = rightwing2.addOrReplaceChild("rightwing3", CubeListBuilder.create().texOffs(99, 27).addBox(0.1096F, 0.6238F, 0.049F, 1.0F, 11.0F, 1.0F, new CubeDeformation(-0.11F))
				.texOffs(54, 100).addBox(-0.3904F, 0.6238F, 0.049F, 1.0F, 11.0F, 1.0F, new CubeDeformation(-0.115F)), PartPose.offsetAndRotation(0.381F, 18.6513F, -0.6609F, 0.1328F, -0.0452F, -2.605F));

		PartDefinition cube_r317 = rightwing3.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(114, 89).addBox(-1.8F, -0.8F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(0.6096F, 0.9238F, 0.549F, 0.0F, 0.0F, 0.48F));

		PartDefinition righthand2 = rightwing3.addOrReplaceChild("righthand2", CubeListBuilder.create().texOffs(94, 7).addBox(-0.9505F, -0.3636F, -0.0678F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3564F, 11.232F, 0.3813F, -1.0589F, 0.3698F, 0.6593F));

		PartDefinition rightwing4 = rightwing3.addOrReplaceChild("rightwing4", CubeListBuilder.create().texOffs(49, 46).addBox(-0.1951F, -0.5664F, 0.146F, 1.0F, 1.0F, 21.0F, new CubeDeformation(0.0F))
				.texOffs(0, 50).addBox(0.2049F, -0.5664F, 0.146F, 1.0F, 1.0F, 21.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.8355F, 10.7323F, 0.6227F, 1.8649F, -0.4818F, 2.8614F));

		PartDefinition rightwing5 = rightwing4.addOrReplaceChild("rightwing5", CubeListBuilder.create().texOffs(0, 25).addBox(-0.6943F, -0.7945F, -0.1036F, 1.0F, 1.0F, 23.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6287F, 0.263F, 21.1596F, 0.0759F, -0.1189F, 0.0088F));

		PartDefinition rightwing6 = rightwing5.addOrReplaceChild("rightwing6", CubeListBuilder.create().texOffs(0, 73).addBox(-0.8009F, -0.8283F, -0.087F, 1.0F, 1.0F, 16.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0899F, 0.1854F, 22.9152F, 0.1528F, -0.2029F, -0.0069F));

		PartDefinition rightwing7 = rightwing6.addOrReplaceChild("rightwing7", CubeListBuilder.create().texOffs(80, 81).addBox(-0.6973F, -0.5905F, -0.0992F, 1.0F, 1.0F, 10.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0694F, -0.1951F, 15.7813F, 0.0886F, -0.2178F, 0.0F));

		PartDefinition body = chest1.addOrReplaceChild("body", CubeListBuilder.create().texOffs(103, 87).addBox(-0.5357F, -0.5081F, -0.0684F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3212F, 1.9887F, 0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r318 = body.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(51, 105).addBox(-0.0357F, -1.3278F, -0.0744F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4157F, 2.8999F, -0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r319 = body.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(32, 91).addBox(-0.0357F, -1.4656F, -0.5744F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4157F, 1.4999F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r320 = body.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(131, 112).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0377F, 3.465F, 0.4002F, 0.0533F, -0.2752F));

		PartDefinition cube_r321 = body.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(119, 114).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0377F, 3.465F, 0.2789F, 0.2468F, -0.791F));

		PartDefinition cube_r322 = body.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(124, 35).mirror().addBox(-4.2026F, -1.8495F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0377F, 3.465F, 0.1164F, 0.3523F, -1.3287F));

		PartDefinition cube_r323 = body.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(118, 62).mirror().addBox(-5.2026F, -1.8495F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0377F, 1.465F, 0.1245F, 0.3772F, -1.3784F));

		PartDefinition cube_r324 = body.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(125, 120).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0377F, 1.465F, 0.2988F, 0.2643F, -0.8385F));

		PartDefinition cube_r325 = body.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(0, 134).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0377F, 1.465F, 0.4257F, 0.0591F, -0.3264F));

		PartDefinition cube_r326 = body.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(0, 134).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0377F, 1.465F, 0.4257F, -0.0591F, 0.3264F));

		PartDefinition cube_r327 = body.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(125, 120).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0377F, 1.465F, 0.2988F, -0.2643F, 0.8385F));

		PartDefinition cube_r328 = body.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(118, 62).addBox(2.2026F, -1.8495F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0377F, 1.465F, 0.1245F, -0.3772F, 1.3784F));

		PartDefinition cube_r329 = body.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(124, 35).addBox(2.2026F, -1.8495F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0377F, 3.465F, 0.1164F, -0.3523F, 1.3287F));

		PartDefinition cube_r330 = body.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(119, 114).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0377F, 3.465F, 0.2789F, -0.2468F, 0.791F));

		PartDefinition cube_r331 = body.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(131, 112).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0377F, 3.465F, 0.4002F, -0.0533F, 0.2752F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.1157F, 3.8999F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r332 = body2.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(122, 133).mirror().addBox(-3.2026F, -1.8495F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.1294F, 0.4209F, -1.3937F));

		PartDefinition cube_r333 = body2.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(127, 133).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.4659F, 0.0768F, -0.3409F));

		PartDefinition cube_r334 = body2.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(121, 90).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.3263F, 0.2994F, -0.8481F));

		PartDefinition cube_r335 = body2.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(121, 90).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.3263F, -0.2994F, 0.8481F));

		PartDefinition cube_r336 = body2.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(127, 133).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.4659F, -0.0768F, 0.3409F));

		PartDefinition cube_r337 = body2.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(122, 133).addBox(2.2026F, -1.8495F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.1294F, -0.4209F, 1.3937F));

		PartDefinition cube_r338 = body2.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(51, 109).addBox(-0.0357F, -0.9924F, -0.7182F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0024F, -0.2539F, 1.7496F, -0.1571F, 0.0012F, -0.0018F));

		PartDefinition cube_r339 = body2.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(94, 111).addBox(-0.5357F, 0.0076F, 0.0318F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.0872F, 0.0012F, -0.0018F));

		PartDefinition body3 = body2.addOrReplaceChild("body3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.2457F, 2.9524F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r340 = body3.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(45, 66).addBox(-0.0357F, -0.8924F, 0.0318F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.1222F, 0.0012F, -0.0018F));

		PartDefinition cube_r341 = body3.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(99, 21).addBox(-1.5F, -1.6F, 0.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.0352F, 5.3677F, -0.1205F, 0.5236F, 0.0014F, -0.0017F));

		PartDefinition cube_r342 = body3.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(132, 6).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.1076F, 0.4128F, 0.5392F, 0.1027F, -0.4224F));

		PartDefinition cube_r343 = body3.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(121, 44).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.1076F, 0.4128F, 0.3807F, 0.3572F, -0.9187F));

		PartDefinition cube_r344 = body3.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(132, 123).mirror().addBox(-1.8322F, -0.5004F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0326F, 2.4128F, 0.2611F, 0.1727F, -1.1082F));

		PartDefinition cube_r345 = body3.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(112, 133).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0326F, 2.4128F, 0.3485F, -0.0025F, -0.59F));

		PartDefinition cube_r346 = body3.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(112, 133).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0326F, 2.4128F, 0.3485F, 0.0025F, 0.59F));

		PartDefinition cube_r347 = body3.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(132, 123).addBox(0.8322F, -0.5004F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0326F, 2.4128F, 0.2611F, -0.1727F, 1.1082F));

		PartDefinition cube_r348 = body3.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(121, 44).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.1076F, 0.4128F, 0.3807F, -0.3572F, 0.9187F));

		PartDefinition cube_r349 = body3.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(132, 6).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.1076F, 0.4128F, 0.5392F, -0.1027F, 0.4224F));

		PartDefinition cube_r350 = body3.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(56, 117).addBox(-0.5357F, 0.0076F, 0.0318F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.0872F, 0.0012F, -0.0018F));

		PartDefinition body1 = body3.addOrReplaceChild("body1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.0819F, 2.0442F, -0.2152F, 0.0F, 0.0F));

		PartDefinition cube_r351 = body1.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(24, 108).addBox(0.0009F, -0.6773F, 0.0192F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0366F, 0.0548F, 1.9255F, -0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r352 = body1.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(32, 95).addBox(0.0009F, -0.524F, -3.5734F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0366F, 0.0548F, 3.5255F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r353 = body1.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(117, 133).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2996F, 2.3858F, 0.2508F, 0.1423F, -0.5969F));

		PartDefinition cube_r354 = body1.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(117, 133).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2996F, 2.3858F, 0.2508F, -0.1423F, 0.5969F));

		PartDefinition cube_r355 = body1.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(103, 69).addBox(-0.5357F, -0.1F, -3.4F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0723F, 3.3588F, -0.0349F, 0.0F, 0.0F));

		PartDefinition tail1 = body1.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(24, 111).addBox(-0.5357F, -0.5778F, -0.0329F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.5691F, 3.8725F, -0.1859F, 0.0F, 0.0F));

		PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(33, 111).addBox(-0.5357F, -0.9778F, -0.0329F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4F, 3.0F, 0.4363F, 0.0F, 0.0F));

		PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(85, 111).addBox(-0.5357F, -0.9778F, -0.0329F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.1309F, 0.0F, 0.0F));

		PartDefinition leftleg1 = body1.addOrReplaceChild("leftleg1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.2341F, 1.0393F, 2.6064F, 1.4002F, 0.3109F, -0.0347F));

		PartDefinition cube_r356 = leftleg1.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(85, 120).addBox(-0.51F, 5.681F, -1.9876F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.2237F, 0.0974F, 0.7408F, 0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r357 = leftleg1.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(122, 27).addBox(-0.51F, 3.896F, -1.2211F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2237F, 0.0974F, 0.7408F, 0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r358 = leftleg1.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(62, 123).addBox(-0.5F, -0.5F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2138F, -0.1909F, 0.2141F, 0.8901F, 0.0F, 0.0F));

		PartDefinition cube_r359 = leftleg1.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(114, 69).addBox(-0.51F, -0.0193F, -0.8062F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.2237F, 0.0974F, 0.7408F, 0.1309F, 0.0F, 0.0F));

		PartDefinition leftleg2 = leftleg1.addOrReplaceChild("leftleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.7729F, 9.1536F, 2.807F, 0.5251F, 0.0609F, 0.2316F));

		PartDefinition cube_r360 = leftleg2.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(46, 105).addBox(-0.85F, -2.0F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(94, 14).addBox(-0.05F, -2.0F, -0.5F, 1.0F, 16.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0191F, 1.5921F, -0.1464F, 3.0543F, 0.0F, 3.1416F));

		PartDefinition leftfoot = leftleg2.addOrReplaceChild("leftfoot", CubeListBuilder.create().texOffs(15, 91).addBox(-1.0F, -0.5F, -5.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0241F, 15.2536F, 1.2089F, 1.3204F, -0.1569F, 0.0072F));

		PartDefinition leftlegwing2 = leftleg2.addOrReplaceChild("leftlegwing2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4691F, 0.0921F, 0.4536F, -0.0141F, 0.0F, 0.0F));

		PartDefinition leftlegwing1 = leftleg1.addOrReplaceChild("leftlegwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5862F, 0.0781F, 1.4346F, 0.1367F, 0.0F, 0.0F));

		PartDefinition rightleg1 = body1.addOrReplaceChild("rightleg1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3055F, 1.0393F, 2.6064F, 1.32F, -0.3153F, 0.0258F));

		PartDefinition cube_r361 = rightleg1.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(90, 120).addBox(-0.49F, 5.681F, -1.9876F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-0.2237F, 0.0974F, 0.7408F, 0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r362 = rightleg1.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(122, 31).addBox(-0.49F, 3.896F, -1.2211F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2237F, 0.0974F, 0.7408F, 0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r363 = rightleg1.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(67, 123).addBox(-0.5F, -0.5F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2138F, -0.1909F, 0.2141F, 0.8901F, 0.0F, 0.0F));

		PartDefinition cube_r364 = rightleg1.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(114, 75).addBox(-0.49F, -0.0193F, -0.8062F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.2237F, 0.0974F, 0.7408F, 0.1309F, 0.0F, 0.0F));

		PartDefinition rightleg2 = rightleg1.addOrReplaceChild("rightleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.7729F, 9.1536F, 2.807F, 0.5688F, -0.0609F, -0.2316F));

		PartDefinition cube_r365 = rightleg2.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(80, 106).addBox(-0.15F, -2.0F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(94, 32).addBox(-0.95F, -2.0F, -0.5F, 1.0F, 16.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0191F, 1.5921F, -0.1464F, 3.0543F, 0.0F, -3.1416F));

		PartDefinition rightfoot = rightleg2.addOrReplaceChild("rightfoot", CubeListBuilder.create().texOffs(80, 93).addBox(-2.0F, -0.5F, -5.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0241F, 15.2536F, 1.2089F, 0.8405F, 0.1569F, -0.0072F));

		PartDefinition rightlegwing2 = rightleg2.addOrReplaceChild("rightlegwing2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4691F, 0.0921F, 0.4536F, -0.0141F, 0.0F, 0.0F));

		PartDefinition rightlegwing1 = rightleg1.addOrReplaceChild("rightlegwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5862F, 0.0781F, 1.4346F, 0.1367F, 0.0F, 0.0F));

		PartDefinition bone2 = body1.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.4F, 0.3272F, 2.4845F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r366 = bone2.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(133, 83).addBox(-0.5F, -0.612F, -0.9993F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F))
				.texOffs(133, 80).addBox(-0.5F, -1.112F, -0.9993F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.0F, -0.983F, 1.4186F, 1.8326F, 0.0F, 0.0F));

		PartDefinition cube_r367 = bone2.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(127, 31).addBox(-0.5F, -1.7298F, -0.3249F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.0F, -0.983F, 1.4186F, 2.5307F, 0.0F, 0.0F));

		PartDefinition cube_r368 = bone2.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(130, 65).addBox(-0.8952F, -0.5051F, 0.2704F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)), PartPose.offsetAndRotation(0.025F, 1.1002F, 1.3661F, -0.7768F, -0.3222F, 0.4341F));

		PartDefinition cube_r369 = bone2.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(130, 56).addBox(-0.8952F, -0.3051F, 0.2704F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.025F, 1.1002F, 1.3661F, -1.2567F, -0.3222F, 0.4341F));

		PartDefinition cube_r370 = bone2.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(130, 53).addBox(-0.8952F, -0.6233F, -0.6233F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.025F, 1.1002F, 1.3661F, 2.6703F, -0.3222F, 0.4341F));

		PartDefinition cube_r371 = bone2.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(63, 130).addBox(-0.9886F, -0.4421F, -1.2523F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F))
				.texOffs(120, 127).addBox(-0.9886F, -0.4421F, -0.6524F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)), PartPose.offsetAndRotation(0.5F, 0.6253F, 0.3661F, 2.516F, -0.1932F, 0.2455F));

		PartDefinition cube_r372 = bone2.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(115, 127).addBox(-0.9886F, -0.8422F, -0.6524F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F))
				.texOffs(130, 50).addBox(-0.9886F, -0.8422F, -1.2523F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.5F, 0.6253F, 0.3661F, 2.1233F, -0.1932F, 0.2455F));

		PartDefinition cube_r373 = bone2.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(127, 28).addBox(-0.5F, -0.8173F, 0.045F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.0672F, 3.229F, 0.3647F, -2.141F, 0.3054F, 0.2444F));

		PartDefinition cube_r374 = bone2.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(112, 46).addBox(-0.5F, -0.4202F, -0.7769F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.0672F, 3.229F, 0.3647F, -1.7221F, 0.3054F, 0.2444F));

		PartDefinition cube_r375 = bone2.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(10, 133).addBox(-0.8804F, -0.7235F, 0.0139F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)), PartPose.offsetAndRotation(0.1686F, 1.3632F, 0.5289F, -1.3325F, -0.1932F, 0.5073F));

		PartDefinition cube_r376 = bone2.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(46, 130).addBox(-0.5F, 0.2F, 0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)), PartPose.offsetAndRotation(-1.0615F, 2.3803F, 1.5177F, -2.24F, -0.1932F, 0.5073F));

		PartDefinition cube_r377 = bone2.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(75, 107).addBox(-0.8804F, -0.5452F, 0.8039F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F))
				.texOffs(125, 127).addBox(-0.8804F, -0.5452F, 0.0039F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.1686F, 1.3632F, 0.5289F, -1.507F, -0.1932F, 0.5073F));

		PartDefinition cube_r378 = bone2.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(128, 12).addBox(-0.9F, -0.875F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.4244F, 1.024F, -0.2161F, -0.5614F, -0.0304F, -0.0149F));

		PartDefinition cube_r379 = bone2.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(132, 95).addBox(-0.425F, 0.0F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.2809F, 0.4747F, -3.2671F, 1.6381F, -0.2606F, 0.0105F));

		PartDefinition cube_r380 = bone2.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(119, 106).addBox(-0.5F, -0.7003F, -1.7895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, 0.1222F, -0.0873F, 0.0F));

		PartDefinition cube_r381 = bone2.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(61, 133).addBox(-0.5F, -0.9329F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, 0.699F, -0.0956F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r382 = bone2.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(56, 133).addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 0.2182F, 0.0F, 0.0F));

		PartDefinition bone3 = body1.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.4715F, 0.3272F, 2.4845F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r383 = bone3.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(133, 83).mirror().addBox(-0.5F, -0.612F, -0.9993F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)).mirror(false)
				.texOffs(133, 80).mirror().addBox(-0.5F, -1.112F, -0.9993F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.983F, 1.4186F, 1.8326F, 0.0F, 0.0F));

		PartDefinition cube_r384 = bone3.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(127, 31).mirror().addBox(-0.5F, -1.7298F, -0.3249F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.983F, 1.4186F, 2.5307F, 0.0F, 0.0F));

		PartDefinition cube_r385 = bone3.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(130, 65).mirror().addBox(-0.1048F, -0.5051F, 0.2704F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1002F, 1.3661F, -0.7768F, 0.3222F, -0.4341F));

		PartDefinition cube_r386 = bone3.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(130, 56).mirror().addBox(-0.1048F, -0.3051F, 0.2704F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1002F, 1.3661F, -1.2567F, 0.3222F, -0.4341F));

		PartDefinition cube_r387 = bone3.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(130, 53).mirror().addBox(-0.1048F, -0.6233F, -0.6233F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1002F, 1.3661F, 2.6703F, 0.3222F, -0.4341F));

		PartDefinition cube_r388 = bone3.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(63, 130).mirror().addBox(-0.0114F, -0.4421F, -1.2523F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false)
				.texOffs(120, 127).mirror().addBox(-0.0114F, -0.4421F, -0.6524F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6253F, 0.3661F, 2.516F, 0.1932F, -0.2455F));

		PartDefinition cube_r389 = bone3.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(115, 127).mirror().addBox(-0.0114F, -0.8422F, -0.6524F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)).mirror(false)
				.texOffs(130, 50).mirror().addBox(-0.0114F, -0.8422F, -1.2523F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6253F, 0.3661F, 2.1233F, 0.1932F, -0.2455F));

		PartDefinition cube_r390 = bone3.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(127, 28).mirror().addBox(-0.5F, -0.8173F, 0.045F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.0672F, 3.229F, 0.3647F, -2.141F, -0.3054F, -0.2444F));

		PartDefinition cube_r391 = bone3.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(112, 46).mirror().addBox(-0.5F, -0.4202F, -0.7769F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.0672F, 3.229F, 0.3647F, -1.7221F, -0.3054F, -0.2444F));

		PartDefinition cube_r392 = bone3.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(10, 133).mirror().addBox(-0.1196F, -0.7235F, 0.0139F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)).mirror(false), PartPose.offsetAndRotation(-0.1686F, 1.3632F, 0.5289F, -1.3325F, 0.1932F, -0.5073F));

		PartDefinition cube_r393 = bone3.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(46, 130).mirror().addBox(-0.5F, 0.2F, 0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)).mirror(false), PartPose.offsetAndRotation(1.0615F, 2.3803F, 1.5177F, -2.24F, 0.1932F, -0.5073F));

		PartDefinition cube_r394 = bone3.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(75, 107).mirror().addBox(-0.1196F, -0.5452F, 0.8039F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)).mirror(false)
				.texOffs(125, 127).mirror().addBox(-0.1196F, -0.5452F, 0.0039F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.1686F, 1.3632F, 0.5289F, -1.507F, 0.1932F, -0.5073F));

		PartDefinition cube_r395 = bone3.addOrReplaceChild("cube_r395", CubeListBuilder.create().texOffs(128, 12).mirror().addBox(-0.1F, -0.875F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.4244F, 1.024F, -0.2161F, -0.5614F, 0.0304F, 0.0149F));

		PartDefinition cube_r396 = bone3.addOrReplaceChild("cube_r396", CubeListBuilder.create().texOffs(132, 95).mirror().addBox(-0.575F, 0.0F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.2809F, 0.4747F, -3.2671F, 1.6381F, 0.2606F, -0.0105F));

		PartDefinition cube_r397 = bone3.addOrReplaceChild("cube_r397", CubeListBuilder.create().texOffs(119, 106).mirror().addBox(-0.5F, -0.7003F, -1.7895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, 0.1222F, 0.0873F, 0.0F));

		PartDefinition cube_r398 = bone3.addOrReplaceChild("cube_r398", CubeListBuilder.create().texOffs(61, 133).mirror().addBox(-0.5F, -0.9329F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.699F, -0.0956F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r399 = bone3.addOrReplaceChild("cube_r399", CubeListBuilder.create().texOffs(56, 133).mirror().addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 0.2182F, 0.0F, 0.0F));

		PartDefinition bone = chest1.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(1.7781F, 0.5926F, 1.2627F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r400 = bone.addOrReplaceChild("cube_r400", CubeListBuilder.create().texOffs(41, 98).addBox(-0.6F, -0.5F, -3.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0987F, 3.7103F, -0.2631F, 2.1747F, -0.1362F, 0.4506F));

		PartDefinition cube_r401 = bone.addOrReplaceChild("cube_r401", CubeListBuilder.create().texOffs(119, 37).addBox(-0.3708F, -0.4412F, 0.7786F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(0.3851F, 1.0797F, -1.4947F, 0.5272F, 0.2112F, -0.4472F));

		PartDefinition cube_r402 = bone.addOrReplaceChild("cube_r402", CubeListBuilder.create().texOffs(114, 85).addBox(-0.3708F, -0.6715F, 2.4951F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.3851F, 1.0797F, -1.4947F, 0.4399F, 0.2112F, -0.4472F));

		PartDefinition cube_r403 = bone.addOrReplaceChild("cube_r403", CubeListBuilder.create().texOffs(102, 132).addBox(-0.5341F, -0.6218F, -0.6486F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.3851F, 1.0797F, -1.4947F, -3.0569F, 0.2795F, -0.3653F));

		PartDefinition cube_r404 = bone.addOrReplaceChild("cube_r404", CubeListBuilder.create().texOffs(39, 132).addBox(-0.5F, -0.55F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(0.2593F, 0.835F, -1.4759F, -3.0133F, 0.2795F, -0.3653F));

		PartDefinition cube_r405 = bone.addOrReplaceChild("cube_r405", CubeListBuilder.create().texOffs(130, 62).addBox(-0.5341F, -0.4169F, -1.1908F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(0.3851F, 1.0797F, -1.4947F, -2.6642F, 0.2795F, -0.3653F));

		PartDefinition cube_r406 = bone.addOrReplaceChild("cube_r406", CubeListBuilder.create().texOffs(100, 123).addBox(-0.5341F, -1.3167F, 0.005F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.3851F, 1.0797F, -1.4947F, -0.7443F, 0.2795F, -0.3653F));

		PartDefinition bone4 = chest1.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.8496F, 0.5926F, 1.2627F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r407 = bone4.addOrReplaceChild("cube_r407", CubeListBuilder.create().texOffs(41, 98).mirror().addBox(-0.4F, -0.5F, -3.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0987F, 3.7103F, -0.2631F, 2.1747F, 0.1362F, -0.4506F));

		PartDefinition cube_r408 = bone4.addOrReplaceChild("cube_r408", CubeListBuilder.create().texOffs(119, 37).mirror().addBox(-0.6292F, -0.4412F, 0.7786F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)).mirror(false), PartPose.offsetAndRotation(-0.3851F, 1.0797F, -1.4947F, 0.5272F, -0.2112F, 0.4472F));

		PartDefinition cube_r409 = bone4.addOrReplaceChild("cube_r409", CubeListBuilder.create().texOffs(114, 85).mirror().addBox(-0.6292F, -0.6715F, 2.4951F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.3851F, 1.0797F, -1.4947F, 0.4399F, -0.2112F, 0.4472F));

		PartDefinition cube_r410 = bone4.addOrReplaceChild("cube_r410", CubeListBuilder.create().texOffs(102, 132).mirror().addBox(-0.4659F, -0.6218F, -0.6486F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.3851F, 1.0797F, -1.4947F, -3.0569F, -0.2795F, 0.3653F));

		PartDefinition cube_r411 = bone4.addOrReplaceChild("cube_r411", CubeListBuilder.create().texOffs(39, 132).mirror().addBox(-0.5F, -0.55F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(-0.2593F, 0.835F, -1.4759F, -3.0133F, -0.2795F, 0.3653F));

		PartDefinition cube_r412 = bone4.addOrReplaceChild("cube_r412", CubeListBuilder.create().texOffs(130, 62).mirror().addBox(-0.4659F, -0.4169F, -1.1908F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(-0.3851F, 1.0797F, -1.4947F, -2.6642F, -0.2795F, 0.3653F));

		PartDefinition cube_r413 = bone4.addOrReplaceChild("cube_r413", CubeListBuilder.create().texOffs(100, 123).mirror().addBox(-0.4659F, -1.3167F, 0.005F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.3851F, 1.0797F, -1.4947F, -0.7443F, -0.2795F, 0.3653F));

		return LayerDefinition.create(meshdefinition, 140, 140);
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