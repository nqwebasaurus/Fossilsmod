package fossils.fossils.client.blockentity.model.haliskia;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class HaliskiaFossilModel extends SkullModelBase {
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
	private final ModelPart bone3;
	private final ModelPart rightFace;
	private final ModelPart bone4;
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
	private final ModelPart bone6;
	private final ModelPart bone;
	private final ModelPart bone5;

	public HaliskiaFossilModel(ModelPart root) {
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
		this.bone3 = this.leftFace.getChild("bone3");
		this.rightFace = this.head.getChild("rightFace");
		this.bone4 = this.rightFace.getChild("bone4");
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
		this.bone6 = this.body1.getChild("bone6");
		this.bone = this.chest1.getChild("bone");
		this.bone5 = this.chest1.getChild("bone5");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition fossil = partdefinition.addOrReplaceChild("fossil", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition root = fossil.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -28.054F, 0.9051F, 0.2618F, 0.0F, 0.0F));

		PartDefinition chest1 = root.addOrReplaceChild("chest1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0357F, -7.695F, 1.2696F, -0.2655F, 0.1083F, 0.3782F));

		PartDefinition cube_r1 = chest1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(62, 152).addBox(-1.0765F, -3.4588F, -0.0411F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.5408F, 6.5922F, 4.3659F, 1.789F, 0.0F, 0.0F));

		PartDefinition cube_r2 = chest1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(159, 83).addBox(-1.0765F, -2.9606F, -1.939F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5408F, 6.5922F, 4.3659F, 1.1781F, 0.0F, 0.0F));

		PartDefinition cube_r3 = chest1.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(140, 154).addBox(-1.0765F, 0.3205F, -2.7371F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 6.5922F, 4.3659F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r4 = chest1.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(36, 153).addBox(-1.0765F, -2.7806F, -0.206F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 6.5922F, 4.3659F, -1.3439F, 0.0F, 0.0F));

		PartDefinition cube_r5 = chest1.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(159, 18).addBox(-1.0765F, -3.281F, 0.1257F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 6.5922F, 4.3659F, -1.213F, 0.0F, 0.0F));

		PartDefinition cube_r6 = chest1.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(117, 141).addBox(-1.0765F, -1.2056F, -1.2494F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 6.5922F, 4.3659F, -1.3875F, 0.0F, 0.0F));

		PartDefinition cube_r7 = chest1.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(96, 153).addBox(-1.0765F, -1.0328F, -2.3023F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5408F, 6.5922F, 4.3659F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r8 = chest1.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(142, 10).mirror().addBox(-5.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.1169F, 0.4135F, -1.503F));

		PartDefinition cube_r9 = chest1.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(149, 16).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.3121F, 0.299F, -0.9565F));

		PartDefinition cube_r10 = chest1.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(159, 118).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.4538F, 0.0831F, -0.446F));

		PartDefinition cube_r11 = chest1.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(0, 149).mirror().addBox(-0.474F, -0.991F, -2.095F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 6.5922F, 4.3659F, 0.0823F, -0.3045F, -0.0247F));

		PartDefinition cube_r12 = chest1.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(156, 77).mirror().addBox(-0.1131F, -1.3595F, -0.8832F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 6.5922F, 4.3659F, 0.3123F, 0.0408F, -1.17F));

		PartDefinition cube_r13 = chest1.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(159, 67).mirror().addBox(-0.189F, -0.0165F, -1.614F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 6.5922F, 4.3659F, -0.6851F, -0.1088F, -1.2779F));

		PartDefinition cube_r14 = chest1.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(41, 146).mirror().addBox(-1.3611F, -0.7786F, -0.2332F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false)
				.texOffs(94, 146).mirror().addBox(-1.3611F, -0.7786F, 1.0668F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 6.5922F, 4.3659F, 0.1254F, -0.0795F, 0.5622F));

		PartDefinition cube_r15 = chest1.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(94, 146).addBox(0.3611F, -0.7786F, 1.0668F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F))
				.texOffs(41, 146).addBox(0.3611F, -0.7786F, -0.2332F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 6.5922F, 4.3659F, 0.1254F, 0.0795F, -0.5622F));

		PartDefinition cube_r16 = chest1.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(129, 51).addBox(-1.5765F, -1.0073F, -0.2332F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 6.5922F, 4.3659F, 0.1484F, 0.0F, 0.0F));

		PartDefinition cube_r17 = chest1.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(159, 67).addBox(-0.811F, -0.0165F, -1.614F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 6.5922F, 4.3659F, -0.6851F, 0.1088F, 1.2779F));

		PartDefinition cube_r18 = chest1.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(156, 77).addBox(-0.8869F, -1.3595F, -0.8832F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 6.5922F, 4.3659F, 0.3123F, -0.0408F, 1.17F));

		PartDefinition cube_r19 = chest1.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(0, 149).addBox(-0.526F, -0.991F, -2.095F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.5408F, 6.5922F, 4.3659F, 0.0823F, 0.3045F, 0.0247F));

		PartDefinition cube_r20 = chest1.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(30, 158).addBox(-0.0357F, -1.3F, -0.9F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1684F, 1.8969F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r21 = chest1.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(159, 118).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.4538F, -0.0831F, 0.446F));

		PartDefinition cube_r22 = chest1.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(149, 16).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.3121F, -0.299F, 0.9565F));

		PartDefinition cube_r23 = chest1.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(142, 10).addBox(2.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.1169F, -0.4135F, 1.503F));

		PartDefinition cube_r24 = chest1.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(72, 145).addBox(-0.5357F, -0.3123F, 0.6852F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.4212F, -0.7096F, 0.1047F, 0.0F, 0.0F));

		PartDefinition neck1 = chest1.addOrReplaceChild("neck1", CubeListBuilder.create().texOffs(151, 159).addBox(-0.0357F, -1.9877F, -1.1802F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4982F, -0.0053F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r25 = neck1.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(147, 126).addBox(-0.5357F, -0.9F, -1.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4445F, -0.5867F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck5 = neck1.addOrReplaceChild("neck5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.4445F, -1.9867F, -0.3466F, 0.0969F, 0.0113F));

		PartDefinition cube_r26 = neck5.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(148, 159).addBox(-0.0357F, -1.4F, -0.1F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.719F, -1.614F, 0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r27 = neck5.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(7, 147).addBox(-0.5357F, -0.9F, -2.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.4F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck = neck5.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1358F, -1.6905F, 0.1112F, 0.1255F, 0.0575F));

		PartDefinition cube_r28 = neck.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(64, 139).addBox(-0.5357F, -0.8259F, -3.0016F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1044F, -0.0591F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r29 = neck.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(101, 126).addBox(-0.0357F, -1.2F, -1.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.3475F, -1.2722F, -0.1571F, 0.0F, 0.0F));

		PartDefinition neck2 = neck.addOrReplaceChild("neck2", CubeListBuilder.create().texOffs(147, 122).addBox(-0.5357F, -0.8178F, -1.9187F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.6562F, -3.0807F, -0.2473F, 0.1376F, 0.01F));

		PartDefinition cube_r30 = neck2.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(41, 142).addBox(0.0F, -1.2F, -1.3F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -0.9759F, -0.3944F, 0.0349F, 0.0F, 0.0F));

		PartDefinition neck3 = neck2.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.7476F, -1.9614F, 0.2004F, 0.077F, 0.06F));

		PartDefinition cube_r31 = neck3.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(154, 159).addBox(0.0F, -1.525F, -0.6F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, 0.1034F, -1.3168F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r32 = neck3.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(138, 125).addBox(-0.5357F, -0.3F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 0.202F, -0.4517F, -0.0873F, 0.0F, 0.0F));

		PartDefinition neck4 = neck3.addOrReplaceChild("neck4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.25F, -2.95F, 0.3097F, 0.07F, 0.068F));

		PartDefinition cube_r33 = neck4.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(117, 136).addBox(0.0F, -1.3F, -0.6F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, 0.1034F, -0.3168F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r34 = neck4.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(147, 18).addBox(-0.5357F, -0.3F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 0.202F, -0.4517F, -0.0873F, 0.0F, 0.0F));

		PartDefinition head = neck4.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.4791F, -1.8257F, 0.9742F, 0.1195F, -0.0535F));

		PartDefinition cube_r35 = head.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(130, 148).addBox(-1.0F, -1.0F, -0.575F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.0357F, -1.3265F, -4.2139F, -0.9338F, 0.0F, 0.0F));

		PartDefinition cube_r36 = head.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(97, 142).addBox(-1.0F, -0.2F, -1.775F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.0357F, -2.4853F, -0.7822F, -0.5585F, 0.0F, 0.0F));

		PartDefinition cube_r37 = head.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(106, 142).addBox(-1.0F, -0.6F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.0357F, -1.5718F, -1.2009F, -1.5621F, 0.0F, 0.0F));

		PartDefinition cube_r38 = head.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(33, 132).addBox(-1.0F, -0.85F, -1.85F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.0357F, 0.2966F, -0.4839F, -0.8639F, 0.0F, 0.0F));

		PartDefinition cube_r39 = head.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(149, 78).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.0357F, 0.6518F, -1.0876F, 3.1416F, 0.0F, 0.0F));

		PartDefinition cube_r40 = head.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(44, 136).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.0357F, 0.2292F, -0.1813F, 2.0071F, 0.0F, 0.0F));

		PartDefinition cube_r41 = head.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(22, 132).addBox(-1.0F, -0.875F, -1.5F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.0357F, -1.6646F, -2.6138F, 2.9845F, 0.0F, 0.0F));

		PartDefinition cube_r42 = head.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(108, 136).addBox(-1.0F, -1.025F, -0.025F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, 0.3265F, -3.5233F, 1.4573F, 0.0F, 0.0F));

		PartDefinition cube_r43 = head.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(110, 20).addBox(-0.5F, -0.7F, -7.6F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(-0.0357F, -0.2046F, -5.2761F, -0.685F, 0.0F, 0.0F));

		PartDefinition cube_r44 = head.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(147, 152).addBox(-0.5F, -1.375F, -1.05F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(-0.0357F, -0.5793F, 0.2859F, -1.2828F, 0.0F, 0.0F));

		PartDefinition cube_r45 = head.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(152, 35).addBox(-0.5F, -1.375F, -0.75F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(-0.0357F, -0.5793F, 0.2859F, -0.4974F, 0.0F, 0.0F));

		PartDefinition cube_r46 = head.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(60, 148).addBox(-0.5F, -0.15F, -1.025F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, -1.8256F, 1.338F, -0.672F, 0.0F, 0.0F));

		PartDefinition cube_r47 = head.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(15, 158).addBox(-0.5F, -0.15F, -0.875F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(-0.0357F, -1.6327F, 2.0109F, -0.2793F, 0.0F, 0.0F));

		PartDefinition cube_r48 = head.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(10, 158).addBox(-0.5F, -0.125F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -2.2295F, 1.6452F, -1.021F, 0.0F, 0.0F));

		PartDefinition cube_r49 = head.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(130, 152).addBox(-0.5F, -0.15F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, -3.229F, -0.1957F, -0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r50 = head.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(79, 148).addBox(-0.5F, -0.875F, -1.85F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, -2.9499F, 0.4463F, 1.1606F, 0.0F, 0.0F));

		PartDefinition cube_r51 = head.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(149, 81).addBox(-0.5F, -2.85F, -0.125F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -2.6159F, 1.0614F, 2.6442F, 0.0F, 0.0F));

		PartDefinition cube_r52 = head.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(155, 149).addBox(-0.5F, -0.8F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(-0.0357F, -2.6159F, 1.0614F, -2.1555F, 0.0F, 0.0F));

		PartDefinition cube_r53 = head.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(19, 143).addBox(-0.5F, -2.1F, -1.2F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(-0.0357F, -1.5327F, 0.2626F, 1.5097F, 0.0F, 0.0F));

		PartDefinition cube_r54 = head.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(23, 138).addBox(-0.5F, -0.8F, -1.45F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.003F))
				.texOffs(138, 19).addBox(-0.5F, -1.3F, -1.45F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5357F, -3.3766F, -2.1271F, 1.2217F, 0.0F, 0.0F));

		PartDefinition cube_r55 = head.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(140, 30).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.0357F, -5.9523F, -7.1174F, -1.9111F, 0.0F, 0.0F));

		PartDefinition cube_r56 = head.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(14, 143).addBox(-0.5F, -4.7727F, -0.6415F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.0357F, -5.4687F, -7.234F, -1.9635F, 0.0F, 0.0F));

		PartDefinition cube_r57 = head.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(140, 39).addBox(-0.5F, -0.125F, -1.825F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0227F, -13.3282F, -22.3589F, 1.4617F, 0.0F, 0.0F));

		PartDefinition cube_r58 = head.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(152, 152).addBox(-0.5F, -1.85F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0227F, -8.7838F, -14.3329F, -2.3693F, 0.0F, 0.0F));

		PartDefinition cube_r59 = head.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(0, 138).addBox(-0.5F, -1.35F, -1.15F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(-0.0227F, -9.3278F, -14.7255F, -2.9801F, 0.0F, 0.0F));

		PartDefinition cube_r60 = head.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(125, 125).addBox(-0.5F, -1.85F, -0.15F, 1.0F, 2.0F, 5.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0227F, -11.0145F, -13.7033F, 3.1285F, 0.0F, 0.0F));

		PartDefinition cube_r61 = head.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(149, 96).addBox(-0.5F, -2.85F, -0.85F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0227F, -11.7064F, -13.8098F, 1.7235F, 0.0F, 0.0F));

		PartDefinition cube_r62 = head.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(140, 46).addBox(-0.5F, -0.15F, -2.85F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(-0.0227F, -12.3342F, -14.1194F, 0.4581F, 0.0F, 0.0F));

		PartDefinition cube_r63 = head.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(149, 91).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0227F, -12.7231F, -14.7014F, -0.589F, 0.0F, 0.0F));

		PartDefinition cube_r64 = head.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(140, 13).addBox(-0.5F, -0.825F, -0.15F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(-0.0227F, -12.8835F, -15.3571F, -1.8108F, 0.0F, 0.0F));

		PartDefinition cube_r65 = head.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(149, 86).addBox(-0.5F, -2.825F, -0.825F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0227F, -12.957F, -16.0281F, 3.0325F, 0.0F, 0.0F));

		PartDefinition cube_r66 = head.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(129, 19).addBox(-0.5F, -0.125F, -2.225F, 1.0F, 4.0F, 3.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(-0.0227F, -12.4379F, -19.7403F, 1.549F, 0.0F, 0.0F));

		PartDefinition cube_r67 = head.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(149, 60).addBox(-0.5F, -2.7581F, -0.929F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(-0.0357F, -12.2166F, -23.22F, -2.2515F, 0.0F, 0.0F));

		PartDefinition cube_r68 = head.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(149, 55).addBox(-0.5F, -2.7331F, -0.179F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(-0.0357F, -13.257F, -22.2833F, -2.3038F, 0.0F, 0.0F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0008F, 0.2123F, -4.5247F, -0.5139F, -0.0007F, -0.0012F));

		PartDefinition cube_r69 = jaw.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(154, 97).mirror().addBox(-0.0722F, 0.548F, -0.829F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(154, 127).mirror().addBox(-0.0722F, 1.248F, -0.829F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 0.1418F, -2.3915F, 1.6854F, -0.029F, -0.0041F));

		PartDefinition cube_r70 = jaw.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(154, 88).mirror().addBox(-0.0722F, -0.1345F, -0.1527F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 0.1418F, -2.3915F, 0.1669F, -0.029F, -0.0041F));

		PartDefinition cube_r71 = jaw.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(53, 144).mirror().addBox(-0.0748F, -0.8258F, -1.8643F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(55, 139).mirror().addBox(-0.0748F, -0.4258F, -1.8643F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 0.7918F, -2.1915F, 0.2326F, -0.0638F, -0.0046F));

		PartDefinition cube_r72 = jaw.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(129, 13).mirror().addBox(-0.5F, -0.175F, -3.85F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.4448F, 0.551F, -3.9788F, 0.2762F, -0.0638F, -0.0046F));

		PartDefinition cube_r73 = jaw.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(90, 110).mirror().addBox(0.0345F, -0.212F, -5.6129F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 0.6168F, -3.9915F, 0.2673F, -0.0291F, -0.0041F));

		PartDefinition cube_r74 = jaw.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(127, 44).mirror().addBox(0.1894F, -0.4004F, -4.9506F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 2.2168F, -9.0915F, 0.2586F, -0.029F, -0.0046F));

		PartDefinition cube_r75 = jaw.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(155, 133).mirror().addBox(0.1894F, -0.7218F, -2.628F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 2.2168F, -9.0915F, 0.2411F, -0.029F, -0.0046F));

		PartDefinition cube_r76 = jaw.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(155, 136).mirror().addBox(0.1894F, -1.0119F, -3.5471F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(155, 143).mirror().addBox(0.1894F, -1.1619F, -5.1471F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 2.2168F, -9.0915F, 0.3284F, -0.029F, -0.0046F));

		PartDefinition cube_r77 = jaw.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(55, 154).mirror().addBox(0.1043F, -0.8458F, -0.4118F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.8085F, 3.836F, -15.5851F, 0.1958F, 0.0262F, -0.3533F));

		PartDefinition cube_r78 = jaw.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(14, 150).mirror().addBox(0.2311F, -1.036F, -4.5785F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 3.4168F, -14.3915F, 0.2447F, 0.1038F, -0.3918F));

		PartDefinition cube_r79 = jaw.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(154, 81).mirror().addBox(-0.5F, -0.7F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.3274F, 3.767F, -16.9396F, 0.2883F, 0.1038F, -0.3918F));

		PartDefinition cube_r80 = jaw.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(7, 151).mirror().addBox(0.7293F, -1.509F, -5.3838F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(137, 150).mirror().addBox(0.7293F, -1.109F, -6.1838F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 3.4168F, -14.3915F, 0.291F, 0.2606F, -0.3387F));

		PartDefinition cube_r81 = jaw.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(149, 65).mirror().addBox(-2.2675F, -2.6913F, -7.3663F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 3.4168F, -14.3915F, 0.4149F, -0.267F, -0.3343F));

		PartDefinition cube_r82 = jaw.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(154, 73).mirror().addBox(-1.439F, -1.8601F, -6.8927F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 3.4168F, -14.3915F, 0.3236F, -0.1376F, -0.3142F));

		PartDefinition cube_r83 = jaw.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(31, 151).mirror().addBox(-3.4883F, -3.2658F, -7.1734F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 3.4168F, -14.3915F, 0.6131F, -0.429F, -0.4036F));

		PartDefinition cube_r84 = jaw.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(33, 136).mirror().addBox(0.3274F, -0.1681F, -3.8984F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 3.2168F, -13.6915F, 0.276F, -0.0289F, -0.0052F));

		PartDefinition cube_r85 = jaw.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(129, 0).mirror().addBox(0.4871F, 0.8997F, -8.006F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 3.4168F, -14.3915F, 0.084F, 0.0054F, 0.0013F));

		PartDefinition cube_r86 = jaw.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(149, 12).mirror().addBox(-1.7043F, 1.2757F, -7.676F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 3.4168F, -14.3915F, 0.0276F, -0.2892F, 0.0316F));

		PartDefinition cube_r87 = jaw.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(159, 110).mirror().addBox(0.4834F, 1.2666F, -6.1509F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 3.4168F, -14.3915F, 0.0304F, 0.1006F, -0.0171F));

		PartDefinition cube_r88 = jaw.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(32, 142).mirror().addBox(1.0299F, -0.177F, -5.6985F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 3.4168F, -14.3915F, 0.2944F, 0.1886F, 0.0153F));

		PartDefinition cube_r89 = jaw.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(60, 144).mirror().addBox(-1.7043F, 2.4347F, -7.2501F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 3.4168F, -14.3915F, -0.1295F, -0.2892F, 0.0316F));

		PartDefinition cube_r90 = jaw.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(87, 144).mirror().addBox(-0.8012F, 2.725F, -7.2501F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 3.4168F, -14.3915F, -0.2007F, -0.2459F, 0.2994F));

		PartDefinition cube_r91 = jaw.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(142, 5).mirror().addBox(1.0299F, 0.5618F, -5.7271F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 3.4168F, -14.3915F, 0.2158F, 0.1886F, 0.0153F));

		PartDefinition cube_r92 = jaw.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(145, 27).mirror().addBox(1.6037F, -0.2933F, -5.7271F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 3.4168F, -14.3915F, 0.2822F, 0.0451F, 0.5685F));

		PartDefinition cube_r93 = jaw.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(154, 100).mirror().addBox(1.6037F, -5.2546F, -3.6161F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 3.4168F, -14.3915F, 1.2857F, 0.0451F, 0.5685F));

		PartDefinition cube_r94 = jaw.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(154, 118).mirror().addBox(0.4834F, 1.7929F, -6.0621F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 3.4168F, -14.3915F, -0.0132F, 0.1006F, -0.0171F));

		PartDefinition cube_r95 = jaw.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(154, 103).mirror().addBox(1.1459F, 1.5389F, -6.0621F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 3.4168F, -14.3915F, 0.0134F, 0.1005F, 0.246F));

		PartDefinition cube_r96 = jaw.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(82, 140).mirror().addBox(0.3274F, -1.6844F, 0.4675F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 3.2168F, -13.6915F, -1.3209F, -0.0289F, -0.0052F));

		PartDefinition cube_r97 = jaw.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(151, 8).mirror().addBox(0.3274F, 0.7799F, 0.3104F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 3.2168F, -13.6915F, -1.1464F, -0.0289F, -0.0052F));

		PartDefinition cube_r98 = jaw.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(154, 109).mirror().addBox(0.3274F, -5.7088F, -5.1674F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(155, 146).mirror().addBox(0.3274F, -6.4088F, -4.6174F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 3.4168F, -14.3915F, 1.2621F, -0.0289F, -0.0052F));

		PartDefinition cube_r99 = jaw.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(101, 153).mirror().addBox(0.1894F, 1.4112F, 0.1107F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 2.2168F, -9.0915F, -1.2555F, -0.029F, -0.0046F));

		PartDefinition cube_r100 = jaw.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(124, 144).mirror().addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.155F)).mirror(false), PartPose.offsetAndRotation(-0.6262F, 0.441F, 0.0205F, 2.942F, -0.0291F, -0.0016F));

		PartDefinition cube_r101 = jaw.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(26, 149).mirror().addBox(-0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.6097F, 0.8664F, -0.5236F, -1.3515F, -0.0291F, -0.0016F));

		PartDefinition cube_r102 = jaw.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(88, 139).mirror().addBox(-0.077F, -0.0663F, -2.0501F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 0.7918F, -2.1915F, 0.2586F, -0.064F, -0.0021F));

		PartDefinition cube_r103 = jaw.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(14, 138).mirror().addBox(0.1841F, 0.1856F, -2.5202F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 2.2168F, -9.0915F, 0.2804F, -0.0292F, -0.0021F));

		PartDefinition cube_r104 = jaw.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(150, 133).mirror().addBox(-0.6613F, 0.1791F, 2.7016F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.0326F, 1.7491F, -3.3105F, 0.0607F, -0.0525F, 0.005F));

		PartDefinition cube_r105 = jaw.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(99, 136).mirror().addBox(-0.2306F, -0.1171F, -1.1202F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.0326F, 1.7491F, -3.3105F, -0.0428F, -0.2092F, -0.0047F));

		PartDefinition cube_r106 = jaw.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(110, 30).mirror().addBox(0.0326F, 0.4058F, -5.1586F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.984F, 0.6168F, -3.9915F, 0.2629F, -0.0292F, -0.0016F));

		PartDefinition cube_r107 = jaw.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(154, 112).mirror().addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(0.0562F, 6.5031F, -21.185F, 2.5275F, -0.0289F, -0.0052F));

		PartDefinition cube_r108 = jaw.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(154, 115).mirror().addBox(-0.5F, -0.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(0.0706F, 6.0997F, -21.7569F, -2.4903F, -0.0289F, -0.0052F));

		PartDefinition cube_r109 = jaw.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(118, 154).mirror().addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(0.038F, 6.7158F, -20.5184F, -0.265F, -0.0289F, -0.0052F));

		PartDefinition cube_r110 = jaw.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(143, 139).mirror().addBox(-0.5F, -1.85F, -1.85F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(0.0194F, 6.8993F, -19.8431F, -1.7922F, -0.0289F, -0.0052F));

		PartDefinition cube_r111 = jaw.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(112, 130).mirror().addBox(-0.5F, -0.15F, -1.85F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(-0.0266F, 7.2728F, -18.1853F, 3.0075F, -0.0289F, -0.0052F));

		PartDefinition cube_r112 = jaw.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(51, 158).mirror().addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.0742F, 7.5004F, -16.5012F, 2.0912F, -0.0289F, -0.0052F));

		PartDefinition cube_r113 = jaw.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(149, 111).mirror().addBox(-0.5F, -2.85F, -0.15F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.0935F, 7.1524F, -15.8941F, 1.0876F, -0.0289F, -0.0052F));

		PartDefinition cube_r114 = jaw.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(0, 144).mirror().addBox(-0.5F, -1.85F, -1.85F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.1061F, 6.5326F, -15.5691F, -0.3436F, -0.0289F, -0.0052F));

		PartDefinition cube_r115 = jaw.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(135, 154).mirror().addBox(-0.5F, -0.65F, -0.45F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-0.1169F, 5.1437F, -15.4439F, -0.5617F, -0.0289F, -0.0052F));

		PartDefinition cube_r116 = jaw.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(99, 136).addBox(0.2306F, -0.1171F, -1.1202F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0372F, 1.7491F, -3.3105F, -0.0428F, 0.2092F, 0.0047F));

		PartDefinition cube_r117 = jaw.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(150, 133).addBox(0.6613F, 0.1791F, 2.7016F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0372F, 1.7491F, -3.3105F, 0.0607F, 0.0525F, -0.005F));

		PartDefinition cube_r118 = jaw.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(110, 30).addBox(-1.0326F, 0.4058F, -5.1586F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9141F, 0.6168F, -3.9915F, 0.2629F, 0.0292F, 0.0016F));

		PartDefinition cube_r119 = jaw.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(14, 138).addBox(-1.1841F, 0.1856F, -2.5202F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9141F, 2.2168F, -9.0915F, 0.2804F, 0.0292F, 0.0021F));

		PartDefinition cube_r120 = jaw.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(88, 139).addBox(-0.923F, -0.0663F, -2.0501F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -2.1915F, 0.2586F, 0.064F, 0.0021F));

		PartDefinition cube_r121 = jaw.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(26, 149).addBox(-0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.5398F, 0.8664F, -0.5236F, -1.3515F, 0.0291F, 0.0016F));

		PartDefinition cube_r122 = jaw.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(124, 144).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(0.5564F, 0.441F, 0.0205F, 2.942F, 0.0291F, 0.0016F));

		PartDefinition cube_r123 = jaw.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(154, 127).addBox(-0.9278F, 1.248F, -0.829F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F))
				.texOffs(154, 97).addBox(-0.9278F, 0.548F, -0.829F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 0.1418F, -2.3915F, 1.6854F, 0.029F, 0.0041F));

		PartDefinition cube_r124 = jaw.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(101, 153).addBox(-1.1894F, 1.4112F, 0.1107F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 2.2168F, -9.0915F, -1.2555F, 0.029F, 0.0046F));

		PartDefinition cube_r125 = jaw.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(155, 146).addBox(-1.3274F, -6.4088F, -4.6174F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F))
				.texOffs(154, 109).addBox(-1.3274F, -5.7088F, -5.1674F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 3.4168F, -14.3915F, 1.2621F, 0.0289F, 0.0052F));

		PartDefinition cube_r126 = jaw.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(154, 115).addBox(-0.5F, -0.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.1405F, 6.0997F, -21.7569F, -2.4903F, 0.0289F, 0.0052F));

		PartDefinition cube_r127 = jaw.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(154, 112).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.126F, 6.5031F, -21.185F, 2.5275F, 0.0289F, 0.0052F));

		PartDefinition cube_r128 = jaw.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(135, 154).addBox(-0.5F, -0.65F, -0.45F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(0.047F, 5.1437F, -15.4439F, -0.5617F, 0.0289F, 0.0052F));

		PartDefinition cube_r129 = jaw.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(0, 144).addBox(-0.5F, -1.85F, -1.85F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.0362F, 6.5326F, -15.5691F, -0.3436F, 0.0289F, 0.0052F));

		PartDefinition cube_r130 = jaw.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(149, 111).addBox(-0.5F, -2.85F, -0.15F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.0236F, 7.1524F, -15.8941F, 1.0876F, 0.0289F, 0.0052F));

		PartDefinition cube_r131 = jaw.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(51, 158).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.0043F, 7.5004F, -16.5012F, 2.0912F, 0.0289F, 0.0052F));

		PartDefinition cube_r132 = jaw.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(112, 130).addBox(-0.5F, -0.15F, -1.85F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(-0.0432F, 7.2728F, -18.1853F, 3.0075F, 0.0289F, 0.0052F));

		PartDefinition cube_r133 = jaw.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(143, 139).addBox(-0.5F, -1.85F, -1.85F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.0893F, 6.8993F, -19.8431F, -1.7922F, 0.0289F, 0.0052F));

		PartDefinition cube_r134 = jaw.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(118, 154).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.1079F, 6.7158F, -20.5184F, -0.265F, 0.0289F, 0.0052F));

		PartDefinition cube_r135 = jaw.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(151, 8).addBox(-1.3274F, 0.7799F, 0.3104F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 3.2168F, -13.6915F, -1.1464F, 0.0289F, 0.0052F));

		PartDefinition cube_r136 = jaw.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(82, 140).addBox(-1.3274F, -1.6844F, 0.4675F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(0.9141F, 3.2168F, -13.6915F, -1.3209F, 0.0289F, 0.0052F));

		PartDefinition cube_r137 = jaw.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(154, 103).addBox(-2.1459F, 1.5389F, -6.0621F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 3.4168F, -14.3915F, 0.0134F, -0.1005F, -0.246F));

		PartDefinition cube_r138 = jaw.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(154, 118).addBox(-1.4834F, 1.7929F, -6.0621F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(0.9141F, 3.4168F, -14.3915F, -0.0132F, -0.1006F, 0.0171F));

		PartDefinition cube_r139 = jaw.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(154, 100).addBox(-2.6037F, -5.2546F, -3.6161F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 3.4168F, -14.3915F, 1.2857F, -0.0451F, -0.5685F));

		PartDefinition cube_r140 = jaw.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(145, 27).addBox(-2.6037F, -0.2933F, -5.7271F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 3.4168F, -14.3915F, 0.2822F, -0.0451F, -0.5685F));

		PartDefinition cube_r141 = jaw.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(142, 5).addBox(-2.0299F, 0.5618F, -5.7271F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 3.4168F, -14.3915F, 0.2158F, -0.1886F, -0.0153F));

		PartDefinition cube_r142 = jaw.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(87, 144).addBox(-0.1988F, 2.725F, -7.2501F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 3.4168F, -14.3915F, -0.2007F, 0.2459F, -0.2994F));

		PartDefinition cube_r143 = jaw.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(60, 144).addBox(0.7043F, 2.4347F, -7.2501F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 3.4168F, -14.3915F, -0.1295F, 0.2892F, -0.0316F));

		PartDefinition cube_r144 = jaw.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(32, 142).addBox(-2.0299F, -0.177F, -5.6985F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(0.9141F, 3.4168F, -14.3915F, 0.2944F, -0.1886F, -0.0153F));

		PartDefinition cube_r145 = jaw.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(159, 110).addBox(-1.4834F, 1.2666F, -6.1509F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 3.4168F, -14.3915F, 0.0304F, -0.1006F, 0.0171F));

		PartDefinition cube_r146 = jaw.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(149, 12).addBox(0.7043F, 1.2757F, -7.676F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(0.9141F, 3.4168F, -14.3915F, 0.0276F, 0.2892F, -0.0316F));

		PartDefinition cube_r147 = jaw.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(129, 0).addBox(-1.4871F, 0.8997F, -8.006F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 3.4168F, -14.3915F, 0.084F, -0.0054F, -0.0013F));

		PartDefinition cube_r148 = jaw.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(33, 136).addBox(-1.3274F, -0.1681F, -3.8984F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 3.2168F, -13.6915F, 0.276F, 0.0289F, 0.0052F));

		PartDefinition cube_r149 = jaw.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(31, 151).addBox(2.4883F, -3.2658F, -7.1734F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, 3.4168F, -14.3915F, 0.6131F, 0.429F, 0.4036F));

		PartDefinition cube_r150 = jaw.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(154, 73).addBox(0.439F, -1.8601F, -6.8927F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, 3.4168F, -14.3915F, 0.3236F, 0.1376F, 0.3142F));

		PartDefinition cube_r151 = jaw.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(149, 65).addBox(1.2675F, -2.6913F, -7.3663F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, 3.4168F, -14.3915F, 0.4149F, 0.267F, 0.3343F));

		PartDefinition cube_r152 = jaw.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(137, 150).addBox(-1.7293F, -1.109F, -6.1838F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(7, 151).addBox(-1.7293F, -1.509F, -5.3838F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, 3.4168F, -14.3915F, 0.291F, -0.2606F, 0.3387F));

		PartDefinition cube_r153 = jaw.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(154, 81).addBox(-0.5F, -0.7F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.2575F, 3.767F, -16.9396F, 0.2883F, -0.1038F, 0.3918F));

		PartDefinition cube_r154 = jaw.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(14, 150).addBox(-1.2311F, -1.036F, -4.5785F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, 3.4168F, -14.3915F, 0.2447F, -0.1038F, 0.3918F));

		PartDefinition cube_r155 = jaw.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(55, 154).addBox(-1.1043F, -0.8458F, -0.4118F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.7386F, 3.836F, -15.5851F, 0.1958F, -0.0262F, 0.3533F));

		PartDefinition cube_r156 = jaw.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(155, 143).addBox(-1.1894F, -1.1619F, -5.1471F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(155, 136).addBox(-1.1894F, -1.0119F, -3.5471F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, 2.2168F, -9.0915F, 0.3284F, 0.029F, 0.0046F));

		PartDefinition cube_r157 = jaw.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(155, 133).addBox(-1.1894F, -0.7218F, -2.628F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, 2.2168F, -9.0915F, 0.2411F, 0.029F, 0.0046F));

		PartDefinition cube_r158 = jaw.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(127, 44).addBox(-1.1894F, -0.4004F, -4.9506F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(0.9141F, 2.2168F, -9.0915F, 0.2586F, 0.029F, 0.0046F));

		PartDefinition cube_r159 = jaw.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(90, 110).addBox(-1.0345F, -0.212F, -5.6129F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 0.6168F, -3.9915F, 0.2673F, 0.0291F, 0.0041F));

		PartDefinition cube_r160 = jaw.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(129, 13).addBox(-0.5F, -0.175F, -3.85F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.3749F, 0.551F, -3.9788F, 0.2762F, 0.0638F, 0.0046F));

		PartDefinition cube_r161 = jaw.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(55, 139).addBox(-0.9252F, -0.4258F, -1.8643F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.148F))
				.texOffs(53, 144).addBox(-0.9252F, -0.8258F, -1.8643F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -2.1915F, 0.2326F, 0.0638F, 0.0046F));

		PartDefinition cube_r162 = jaw.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(154, 88).addBox(-0.9278F, -0.1345F, -0.1527F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.9141F, 0.1418F, -2.3915F, 0.1669F, 0.029F, 0.0041F));

		PartDefinition leftFace = head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3693F, -10.615F, -35.8902F, 0.0F, 0.0175F, 0.0F));

		PartDefinition cube_r163 = leftFace.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(101, 130).addBox(-0.5F, -0.3F, -3.7F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.293F)), PartPose.offsetAndRotation(0.5893F, 10.5391F, 31.6016F, -3.0936F, -0.013F, 0.0018F));

		PartDefinition cube_r164 = leftFace.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(54, 130).addBox(-0.5F, -0.3F, -3.7F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.295F)), PartPose.offsetAndRotation(0.5893F, 10.5391F, 31.6016F, -3.0063F, -0.013F, 0.0018F));

		PartDefinition cube_r165 = leftFace.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(53, 148).addBox(-0.5F, -0.3F, -1.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.5893F, 10.5391F, 31.6016F, 2.9976F, -0.013F, 0.0018F));

		PartDefinition cube_r166 = leftFace.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(157, 28).addBox(-0.5F, -0.7F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.5883F, 9.9933F, 31.7504F, -2.6224F, -0.013F, 0.0018F));

		PartDefinition cube_r167 = leftFace.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(157, 25).addBox(-0.5F, -0.3F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.5838F, 9.8419F, 32.1206F, -1.1825F, -0.013F, 0.0018F));

		PartDefinition cube_r168 = leftFace.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(113, 147).addBox(-0.5F, -0.7028F, -0.8763F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.575F, 10.1412F, 32.7567F, 0.1702F, -0.013F, 0.0018F));

		PartDefinition cube_r169 = leftFace.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(84, 152).addBox(-0.5F, -0.3F, -0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.557F, 9.3906F, 34.2488F, -1.3308F, -0.013F, 0.0018F));

		PartDefinition cube_r170 = leftFace.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(0, 157).addBox(-0.5F, -0.3F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.302F)), PartPose.offsetAndRotation(0.5519F, 9.3645F, 34.6479F, 0.0654F, -0.013F, 0.0018F));

		PartDefinition cube_r171 = leftFace.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(155, 156).addBox(-0.5F, -0.7F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.547F, 9.5569F, 34.9985F, 1.069F, -0.013F, 0.0018F));

		PartDefinition cube_r172 = leftFace.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(150, 156).addBox(-0.5F, -0.7F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.302F)), PartPose.offsetAndRotation(0.5432F, 9.8688F, 35.2489F, 2.2471F, -0.013F, 0.0018F));

		PartDefinition cube_r173 = leftFace.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(145, 156).addBox(-0.5F, -0.3F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.5419F, 10.2664F, 35.2924F, -3.0325F, -0.013F, 0.0018F));

		PartDefinition cube_r174 = leftFace.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(156, 130).addBox(-0.5F, -0.3F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.302F)), PartPose.offsetAndRotation(0.5442F, 10.599F, 35.0702F, -2.1599F, -0.013F, 0.0018F));

		PartDefinition cube_r175 = leftFace.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(128, 156).addBox(-0.5F, -0.7F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.5487F, 10.744F, 34.6974F, -1.1999F, -0.013F, 0.0018F));

		PartDefinition cube_r176 = leftFace.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(106, 156).addBox(-0.5F, -0.7F, 0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.302F))
				.texOffs(82, 156).addBox(-0.5F, -0.7F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.559F, 10.7963F, 33.8992F, 0.0654F, -0.013F, 0.0018F));

		PartDefinition cube_r177 = leftFace.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(147, 39).addBox(-0.5F, -0.1314F, -0.5119F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.302F)), PartPose.offsetAndRotation(0.575F, 10.1412F, 32.7567F, -0.0742F, -0.013F, 0.0018F));

		PartDefinition cube_r178 = leftFace.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(25, 158).addBox(-0.5F, -0.75F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.3022F, 4.1162F, 23.029F, 1.4954F, -0.0239F, -0.066F));

		PartDefinition cube_r179 = leftFace.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(156, 22).addBox(-0.818F, 4.1727F, -12.9978F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4747F, -2.3408F, 11.3496F, 2.2808F, -0.0239F, -0.066F));

		PartDefinition cube_r180 = leftFace.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(159, 37).addBox(-0.8F, -0.875F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.7607F, 7.0478F, 32.6159F, -3.0659F, 0.0498F, 0.0005F));

		PartDefinition cube_r181 = leftFace.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(156, 15).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.3818F, 6.5855F, 32.3115F, 1.953F, 0.0713F, -0.1223F));

		PartDefinition cube_r182 = leftFace.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(113, 151).addBox(-0.5F, -1.0F, -0.6F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.342F, 6.5269F, 31.958F, 0.8092F, 0.0948F, -0.1013F));

		PartDefinition cube_r183 = leftFace.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(50, 152).addBox(-0.5789F, 0.0198F, -0.4624F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.2957F, 5.9972F, 30.9901F, 1.1147F, 0.0856F, -0.1106F));

		PartDefinition cube_r184 = leftFace.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(26, 143).addBox(-0.5F, -3.8F, -0.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.2296F, 4.3985F, 28.0591F, 1.2422F, -0.026F, -0.0601F));

		PartDefinition cube_r185 = leftFace.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(67, 144).addBox(-0.5463F, -3.5218F, -0.4625F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.2957F, 5.9972F, 30.9901F, 1.1724F, -0.026F, -0.0601F));

		PartDefinition cube_r186 = leftFace.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(156, 12).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.2283F, 3.2789F, 23.796F, 1.4156F, -0.0119F, -0.063F));

		PartDefinition cube_r187 = leftFace.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(156, 9).addBox(-0.818F, 10.4947F, -7.8169F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4747F, -2.3408F, 11.3496F, 1.7223F, -0.0239F, -0.066F));

		PartDefinition cube_r188 = leftFace.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(105, 122).addBox(-0.5F, -0.475F, -4.5F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.3564F, 5.6789F, 25.0387F, 2.5775F, -0.0216F, -0.0661F));

		PartDefinition cube_r189 = leftFace.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(31, 147).addBox(-0.5F, -0.225F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.3165F, 4.1736F, 22.5926F, 2.4467F, -0.0274F, -0.0655F));

		PartDefinition cube_r190 = leftFace.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(159, 86).addBox(-0.4995F, -0.6006F, -0.1523F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F))
				.texOffs(154, 106).addBox(-0.4995F, -0.6006F, -0.7523F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.4579F, 10.4491F, 31.187F, -3.1313F, 0.0268F, -0.0145F));

		PartDefinition cube_r191 = leftFace.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(159, 101).addBox(-0.4995F, -0.3182F, -0.449F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.195F)), PartPose.offsetAndRotation(0.4579F, 10.4491F, 31.187F, 2.5847F, 0.0268F, -0.0145F));

		PartDefinition cube_r192 = leftFace.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(159, 98).addBox(-0.4995F, -0.1747F, -0.7417F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.4579F, 10.4491F, 31.187F, -2.6513F, 0.0268F, -0.0145F));

		PartDefinition cube_r193 = leftFace.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(159, 80).addBox(-0.5F, -0.325F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.459F, 9.7155F, 31.0879F, -2.8258F, 0.0268F, -0.0494F));

		PartDefinition cube_r194 = leftFace.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(154, 91).addBox(-0.5F, -0.55F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.4479F, 9.2623F, 31.5086F, -2.9567F, 0.0268F, -0.0494F));

		PartDefinition cube_r195 = leftFace.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(43, 130).addBox(-0.5F, -0.375F, -0.3F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.4515F, 9.81F, 31.589F, 2.6127F, -0.0325F, -0.0646F));

		PartDefinition cube_r196 = leftFace.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(154, 85).addBox(-0.3634F, -1.1494F, 1.3728F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.1851F, -2.1324F, 12.8037F, -0.5655F, 0.2643F, 0.3724F));

		PartDefinition cube_r197 = leftFace.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(20, 158).addBox(-0.5648F, -0.2913F, 0.9704F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.8417F, -2.0378F, 13.1827F, -0.7178F, -0.0875F, -0.1321F));

		PartDefinition cube_r198 = leftFace.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(156, 6).addBox(0.1022F, -0.7273F, 1.3728F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.1851F, -2.1324F, 12.8037F, -0.6132F, -0.0828F, -0.135F));

		PartDefinition cube_r199 = leftFace.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(149, 43).addBox(-0.9418F, -0.8327F, -0.017F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.1851F, -2.1324F, 12.8037F, -0.4509F, 0.5544F, 0.2015F));

		PartDefinition cube_r200 = leftFace.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(149, 51).addBox(-1.0387F, -0.3498F, -0.6002F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.8417F, -2.0378F, 13.1827F, -0.79F, 0.2082F, -0.3631F));

		PartDefinition cube_r201 = leftFace.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(149, 47).addBox(-0.5533F, -0.7996F, -0.017F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.1851F, -2.1324F, 12.8037F, -0.6693F, 0.2205F, -0.356F));

		PartDefinition cube_r202 = leftFace.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(29, 155).addBox(0.4187F, -0.2957F, 1.6383F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F))
				.texOffs(5, 155).addBox(0.4187F, -0.7957F, 1.6383F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.1851F, -2.1324F, 12.8037F, -0.6494F, -0.1364F, 0.1021F));

		PartDefinition cube_r203 = leftFace.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(149, 101).addBox(0.4189F, -5.2518F, -0.7693F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F))
				.texOffs(149, 73).addBox(0.4189F, -5.2518F, -0.1693F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.1851F, -2.1324F, 12.8037F, -2.1851F, -0.1399F, 0.0979F));

		PartDefinition cube_r204 = leftFace.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(0, 132).addBox(0.0762F, 0.2047F, -5.8306F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.1851F, -2.1324F, 12.8037F, 2.5727F, 0.1001F, 0.4697F));

		PartDefinition cube_r205 = leftFace.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(125, 133).addBox(0.4187F, -0.2597F, -5.8306F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.1851F, -2.1324F, 12.8037F, 2.5795F, -0.1364F, 0.1021F));

		PartDefinition cube_r206 = leftFace.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(67, 150).addBox(-0.7F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(1.2706F, -0.3207F, 13.6128F, 2.5329F, -0.1404F, -0.2364F));

		PartDefinition cube_r207 = leftFace.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(159, 113).addBox(-0.4457F, -0.9049F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(77, 154).addBox(-0.4457F, -1.7049F, -1.55F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.1851F, -1.9574F, 12.7287F, 2.4482F, 0.019F, -0.5494F));

		PartDefinition cube_r208 = leftFace.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(154, 63).addBox(0.3148F, -2.1577F, -2.6954F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(72, 154).addBox(0.2898F, -1.9577F, -5.1704F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(154, 59).addBox(0.2898F, -1.5577F, -4.4704F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(154, 55).addBox(0.2898F, -1.9577F, -3.6704F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.1851F, -1.9574F, 12.7287F, 2.5683F, -0.2884F, -0.1363F));

		PartDefinition cube_r209 = leftFace.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(156, 3).addBox(-0.5F, -0.5F, -3.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(156, 0).addBox(-0.5F, -0.5F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(45, 152).addBox(-0.5F, -0.7F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.3368F, 3.757F, 20.8213F, 2.6561F, -0.0239F, -0.066F));

		PartDefinition cube_r210 = leftFace.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(149, 106).addBox(-0.6626F, -2.8906F, -6.5493F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(72, 149).addBox(-0.6626F, -3.0906F, -5.7493F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(152, 31).addBox(-0.6626F, -2.1906F, -7.4493F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(152, 27).addBox(-0.6626F, -1.9906F, -8.7493F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.1851F, -1.9574F, 12.7287F, 2.6602F, -0.0148F, -0.0686F));

		PartDefinition cube_r211 = leftFace.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(88, 126).addBox(-0.4727F, -0.7546F, -0.204F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.1843F, 3.5705F, 25.5403F, 2.8205F, -0.008F, -0.0641F));

		PartDefinition cube_r212 = leftFace.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(134, 139).addBox(-0.6057F, -0.8829F, -7.5833F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.199F)), PartPose.offsetAndRotation(0.1851F, -1.9574F, 12.7287F, 2.5862F, -0.0218F, -0.0685F));

		PartDefinition cube_r213 = leftFace.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(125, 139).addBox(-0.5F, -0.575F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.248F, 2.8119F, 19.9805F, 2.6517F, -0.0218F, -0.0685F));

		PartDefinition cube_r214 = leftFace.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(127, 30).addBox(-0.6057F, -1.1403F, -9.7832F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.193F))
				.texOffs(90, 118).addBox(-0.6057F, -0.5403F, -10.1832F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.1851F, -1.9574F, 12.7287F, 2.6691F, -0.0218F, -0.0685F));

		PartDefinition cube_r215 = leftFace.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(86, 148).addBox(-0.5F, -0.6F, -4.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F))
				.texOffs(136, 133).addBox(-0.5F, -0.6F, -2.9F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.2887F, 2.9291F, 20.3233F, 2.6563F, -0.0308F, -0.0649F));

		PartDefinition cube_r216 = leftFace.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(149, 70).addBox(-1.8F, 0.05F, -0.85F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.8679F, 10.4502F, 36.1981F, -0.304F, 0.4348F, 1.1176F));

		PartDefinition cube_r217 = leftFace.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(145, 133).addBox(-0.85F, -0.05F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.5176F, 6.1024F, 31.3479F, -1.965F, 0.0581F, -0.0455F));

		PartDefinition cube_r218 = leftFace.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(149, 116).addBox(-0.85F, -0.55F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.7143F, 6.6315F, 32.629F, -1.9678F, 0.1242F, -0.0685F));

		PartDefinition cube_r219 = leftFace.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(112, 155).addBox(0.0F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.7405F, 7.8068F, 35.4894F, -0.9982F, 0.7817F, -2.7783F));

		PartDefinition cube_r220 = leftFace.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(89, 155).addBox(-0.6F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7242F, 7.6018F, 34.9258F, -0.0687F, 1.2209F, -1.6503F));

		PartDefinition bone3 = leftFace.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offset(0.2182F, 7.9578F, 34.0755F));

		PartDefinition cube_r221 = bone3.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(117, 157).addBox(-0.5F, 0.375F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(99, 157).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.296F, 0.0913F, -1.5843F, -0.5148F, -0.026F, -0.0034F));

		PartDefinition cube_r222 = bone3.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(107, 152).addBox(-0.5F, -1.1F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.209F)), PartPose.offsetAndRotation(0.284F, 0.7464F, -1.0359F, -0.9075F, -0.026F, -0.0034F));

		PartDefinition cube_r223 = bone3.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(94, 157).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2836F, -0.3366F, -1.1639F, 0.7942F, -0.026F, -0.0034F));

		PartDefinition cube_r224 = bone3.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(157, 34).addBox(-0.5F, -1.0F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F))
				.texOffs(34, 157).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2635F, -0.6789F, -0.4342F, 1.885F, -0.026F, -0.0034F));

		PartDefinition cube_r225 = bone3.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(157, 31).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.2485F, -0.5798F, 0.1574F, 2.9758F, -0.026F, -0.0034F));

		PartDefinition cube_r226 = bone3.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(156, 43).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2373F, -0.2187F, 0.6364F, -2.2165F, -0.026F, -0.0034F));

		PartDefinition cube_r227 = bone3.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(5, 158).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.3037F, 1.5981F, -1.6853F, -0.4276F, -0.026F, -0.0034F));

		PartDefinition cube_r228 = bone3.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(157, 152).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.2881F, 1.5667F, -1.0864F, -1.5184F, -0.026F, -0.0034F));

		PartDefinition cube_r229 = bone3.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(157, 139).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2726F, 1.3813F, -0.5159F, -2.8274F, -0.026F, -0.0034F));

		PartDefinition cube_r230 = bone3.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(138, 157).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.2575F, 1.1469F, 0.0362F, 1.9723F, -0.026F, -0.0034F));

		PartDefinition cube_r231 = bone3.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(133, 157).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.243F, 0.8424F, 0.553F, 0.5324F, -0.026F, -0.0034F));

		PartDefinition cube_r232 = bone3.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(122, 157).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.2331F, 0.3336F, 0.8708F, -0.5585F, -0.026F, -0.0034F));

		PartDefinition cube_r233 = bone3.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(41, 156).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.2331F, 0.3336F, 0.8708F, -1.1693F, -0.026F, -0.0034F));

		PartDefinition cube_r234 = bone3.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(154, 124).addBox(-0.2425F, -0.0552F, -0.894F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(123, 154).addBox(-0.5175F, -0.0552F, -0.894F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.025F, 0.6F, -1.0F, 2.7751F, -0.026F, -0.0034F));

		PartDefinition rightFace = head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2979F, -10.615F, -35.8902F, 0.0F, -0.0175F, 0.0F));

		PartDefinition cube_r235 = rightFace.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(101, 130).mirror().addBox(-0.5F, -0.3F, -3.7F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.293F)).mirror(false), PartPose.offsetAndRotation(-0.5893F, 10.5391F, 31.6016F, -3.0936F, 0.013F, -0.0018F));

		PartDefinition cube_r236 = rightFace.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(54, 130).mirror().addBox(-0.5F, -0.3F, -3.7F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.295F)).mirror(false), PartPose.offsetAndRotation(-0.5893F, 10.5391F, 31.6016F, -3.0063F, 0.013F, -0.0018F));

		PartDefinition cube_r237 = rightFace.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(53, 148).mirror().addBox(-0.5F, -0.3F, -1.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.5893F, 10.5391F, 31.6016F, 2.9976F, 0.013F, -0.0018F));

		PartDefinition cube_r238 = rightFace.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(157, 28).mirror().addBox(-0.5F, -0.7F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.5883F, 9.9933F, 31.7504F, -2.6224F, 0.013F, -0.0018F));

		PartDefinition cube_r239 = rightFace.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(157, 25).mirror().addBox(-0.5F, -0.3F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.5838F, 9.8419F, 32.1206F, -1.1825F, 0.013F, -0.0018F));

		PartDefinition cube_r240 = rightFace.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(113, 147).mirror().addBox(-0.5F, -0.7028F, -0.8763F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.575F, 10.1412F, 32.7567F, 0.1702F, 0.013F, -0.0018F));

		PartDefinition cube_r241 = rightFace.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(84, 152).mirror().addBox(-0.5F, -0.3F, -0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.557F, 9.3906F, 34.2488F, -1.3308F, 0.013F, -0.0018F));

		PartDefinition cube_r242 = rightFace.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(0, 157).mirror().addBox(-0.5F, -0.3F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.302F)).mirror(false), PartPose.offsetAndRotation(-0.5519F, 9.3645F, 34.6479F, 0.0654F, 0.013F, -0.0018F));

		PartDefinition cube_r243 = rightFace.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(155, 156).mirror().addBox(-0.5F, -0.7F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.547F, 9.5569F, 34.9985F, 1.069F, 0.013F, -0.0018F));

		PartDefinition cube_r244 = rightFace.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(150, 156).mirror().addBox(-0.5F, -0.7F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.302F)).mirror(false), PartPose.offsetAndRotation(-0.5432F, 9.8688F, 35.2489F, 2.2471F, 0.013F, -0.0018F));

		PartDefinition cube_r245 = rightFace.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(145, 156).mirror().addBox(-0.5F, -0.3F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.5419F, 10.2664F, 35.2924F, -3.0325F, 0.013F, -0.0018F));

		PartDefinition cube_r246 = rightFace.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(156, 130).mirror().addBox(-0.5F, -0.3F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.302F)).mirror(false), PartPose.offsetAndRotation(-0.5442F, 10.599F, 35.0702F, -2.1599F, 0.013F, -0.0018F));

		PartDefinition cube_r247 = rightFace.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(128, 156).mirror().addBox(-0.5F, -0.7F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.5487F, 10.744F, 34.6974F, -1.1999F, 0.013F, -0.0018F));

		PartDefinition cube_r248 = rightFace.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(106, 156).mirror().addBox(-0.5F, -0.7F, 0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.302F)).mirror(false)
				.texOffs(82, 156).mirror().addBox(-0.5F, -0.7F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.559F, 10.7963F, 33.8992F, 0.0654F, 0.013F, -0.0018F));

		PartDefinition cube_r249 = rightFace.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(147, 39).mirror().addBox(-0.5F, -0.1314F, -0.5119F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.302F)).mirror(false), PartPose.offsetAndRotation(-0.575F, 10.1412F, 32.7567F, -0.0742F, 0.013F, -0.0018F));

		PartDefinition cube_r250 = rightFace.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(25, 158).mirror().addBox(-0.5F, -0.75F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.3022F, 4.1162F, 23.029F, 1.4954F, 0.0239F, 0.066F));

		PartDefinition cube_r251 = rightFace.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(156, 22).mirror().addBox(-0.182F, 4.1727F, -12.9978F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.4747F, -2.3408F, 11.3496F, 2.2808F, 0.0239F, 0.066F));

		PartDefinition cube_r252 = rightFace.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(159, 37).mirror().addBox(-0.2F, -0.875F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.7607F, 7.0478F, 32.6159F, -3.0659F, -0.0498F, -0.0005F));

		PartDefinition cube_r253 = rightFace.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(156, 15).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.3818F, 6.5855F, 32.3115F, 1.953F, -0.0713F, 0.1223F));

		PartDefinition cube_r254 = rightFace.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(113, 151).mirror().addBox(-0.5F, -1.0F, -0.6F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.342F, 6.5269F, 31.958F, 0.8092F, -0.0948F, 0.1013F));

		PartDefinition cube_r255 = rightFace.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(50, 152).mirror().addBox(-0.4211F, 0.0198F, -0.4624F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.2957F, 5.9972F, 30.9901F, 1.1147F, -0.0856F, 0.1106F));

		PartDefinition cube_r256 = rightFace.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(26, 143).mirror().addBox(-0.5F, -3.8F, -0.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.2296F, 4.3985F, 28.0591F, 1.2422F, 0.026F, 0.0601F));

		PartDefinition cube_r257 = rightFace.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(67, 144).mirror().addBox(-0.4537F, -3.5218F, -0.4625F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.2957F, 5.9972F, 30.9901F, 1.1724F, 0.026F, 0.0601F));

		PartDefinition cube_r258 = rightFace.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(156, 12).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.2283F, 3.2789F, 23.796F, 1.4156F, 0.0119F, 0.063F));

		PartDefinition cube_r259 = rightFace.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(156, 9).mirror().addBox(-0.182F, 10.4947F, -7.8169F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.4747F, -2.3408F, 11.3496F, 1.7223F, 0.0239F, 0.066F));

		PartDefinition cube_r260 = rightFace.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(105, 122).mirror().addBox(-0.5F, -0.475F, -4.5F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.3564F, 5.6789F, 25.0387F, 2.5775F, 0.0216F, 0.0661F));

		PartDefinition cube_r261 = rightFace.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(31, 147).mirror().addBox(-0.5F, -0.225F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.3165F, 4.1736F, 22.5926F, 2.4467F, 0.0274F, 0.0655F));

		PartDefinition cube_r262 = rightFace.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(159, 86).mirror().addBox(-0.5005F, -0.6006F, -0.1523F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false)
				.texOffs(154, 106).mirror().addBox(-0.5005F, -0.6006F, -0.7523F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.4579F, 10.4491F, 31.187F, -3.1313F, -0.0268F, 0.0145F));

		PartDefinition cube_r263 = rightFace.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(159, 101).mirror().addBox(-0.5005F, -0.3182F, -0.449F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.195F)).mirror(false), PartPose.offsetAndRotation(-0.4579F, 10.4491F, 31.187F, 2.5847F, -0.0268F, 0.0145F));

		PartDefinition cube_r264 = rightFace.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(159, 98).mirror().addBox(-0.5005F, -0.1747F, -0.7417F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.4579F, 10.4491F, 31.187F, -2.6513F, -0.0268F, 0.0145F));

		PartDefinition cube_r265 = rightFace.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(159, 80).mirror().addBox(-0.5F, -0.325F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.459F, 9.7155F, 31.0879F, -2.8258F, -0.0268F, 0.0494F));

		PartDefinition cube_r266 = rightFace.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(154, 91).mirror().addBox(-0.5F, -0.55F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.4479F, 9.2623F, 31.5086F, -2.9567F, -0.0268F, 0.0494F));

		PartDefinition cube_r267 = rightFace.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(43, 130).mirror().addBox(-0.5F, -0.375F, -0.3F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.4515F, 9.81F, 31.589F, 2.6127F, 0.0325F, 0.0646F));

		PartDefinition cube_r268 = rightFace.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(154, 85).mirror().addBox(-0.6366F, -1.1494F, 1.3728F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.1851F, -2.1324F, 12.8037F, -0.5655F, -0.2643F, -0.3724F));

		PartDefinition cube_r269 = rightFace.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(20, 158).mirror().addBox(-0.4352F, -0.2913F, 0.9704F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.8417F, -2.0378F, 13.1827F, -0.7178F, 0.0875F, 0.1321F));

		PartDefinition cube_r270 = rightFace.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(156, 6).mirror().addBox(-1.1022F, -0.7273F, 1.3728F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.1851F, -2.1324F, 12.8037F, -0.6132F, 0.0828F, 0.135F));

		PartDefinition cube_r271 = rightFace.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(149, 43).mirror().addBox(-0.0582F, -0.8327F, -0.017F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.1851F, -2.1324F, 12.8037F, -0.4509F, -0.5544F, -0.2015F));

		PartDefinition cube_r272 = rightFace.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(149, 51).mirror().addBox(0.0387F, -0.3498F, -0.6002F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.8417F, -2.0378F, 13.1827F, -0.79F, -0.2082F, 0.3631F));

		PartDefinition cube_r273 = rightFace.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(149, 47).mirror().addBox(-0.4467F, -0.7996F, -0.017F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.1851F, -2.1324F, 12.8037F, -0.6693F, -0.2205F, 0.356F));

		PartDefinition cube_r274 = rightFace.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(29, 155).mirror().addBox(-1.4187F, -0.2957F, 1.6383F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false)
				.texOffs(5, 155).mirror().addBox(-1.4187F, -0.7957F, 1.6383F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.1851F, -2.1324F, 12.8037F, -0.6494F, 0.1364F, -0.1021F));

		PartDefinition cube_r275 = rightFace.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(149, 101).mirror().addBox(-1.4189F, -5.2518F, -0.7693F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(149, 73).mirror().addBox(-1.4189F, -5.2518F, -0.1693F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.1851F, -2.1324F, 12.8037F, -2.1851F, 0.1399F, -0.0979F));

		PartDefinition cube_r276 = rightFace.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(0, 132).mirror().addBox(-1.0761F, 0.2047F, -5.8306F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.1851F, -2.1324F, 12.8037F, 2.5727F, -0.1001F, -0.4697F));

		PartDefinition cube_r277 = rightFace.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(125, 133).mirror().addBox(-1.4187F, -0.2597F, -5.8306F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.1851F, -2.1324F, 12.8037F, 2.5795F, 0.1364F, -0.1021F));

		PartDefinition cube_r278 = rightFace.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(67, 150).mirror().addBox(-0.3F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-1.2706F, -0.3207F, 13.6128F, 2.5329F, 0.1404F, 0.2364F));

		PartDefinition cube_r279 = rightFace.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(159, 113).mirror().addBox(-0.5543F, -0.9049F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(77, 154).mirror().addBox(-0.5543F, -1.7049F, -1.55F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.1851F, -1.9574F, 12.7287F, 2.4482F, -0.019F, 0.5494F));

		PartDefinition cube_r280 = rightFace.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(154, 63).mirror().addBox(-1.3148F, -2.1577F, -2.6954F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(72, 154).mirror().addBox(-1.2898F, -1.9577F, -5.1704F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(154, 59).mirror().addBox(-1.2898F, -1.5577F, -4.4704F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(154, 55).mirror().addBox(-1.2898F, -1.9577F, -3.6704F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.1851F, -1.9574F, 12.7287F, 2.5683F, 0.2884F, 0.1363F));

		PartDefinition cube_r281 = rightFace.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(156, 3).mirror().addBox(-0.5F, -0.5F, -3.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(156, 0).mirror().addBox(-0.5F, -0.5F, -2.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(45, 152).mirror().addBox(-0.5F, -0.7F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.3368F, 3.757F, 20.8213F, 2.6561F, 0.0239F, 0.066F));

		PartDefinition cube_r282 = rightFace.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(149, 106).mirror().addBox(-0.3374F, -2.8906F, -6.5493F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(72, 149).mirror().addBox(-0.3374F, -3.0906F, -5.7493F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(152, 31).mirror().addBox(-0.3374F, -2.1906F, -7.4493F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(152, 27).mirror().addBox(-0.3374F, -1.9906F, -8.7493F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.1851F, -1.9574F, 12.7287F, 2.6602F, 0.0148F, 0.0686F));

		PartDefinition cube_r283 = rightFace.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(88, 126).mirror().addBox(-0.5273F, -0.7546F, -0.204F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.1843F, 3.5705F, 25.5403F, 2.8205F, 0.008F, 0.0641F));

		PartDefinition cube_r284 = rightFace.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(134, 139).mirror().addBox(-0.3943F, -0.8829F, -7.5833F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.199F)).mirror(false), PartPose.offsetAndRotation(-0.1851F, -1.9574F, 12.7287F, 2.5862F, 0.0218F, 0.0685F));

		PartDefinition cube_r285 = rightFace.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(125, 139).mirror().addBox(-0.5F, -0.575F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.248F, 2.8119F, 19.9805F, 2.6517F, 0.0218F, 0.0685F));

		PartDefinition cube_r286 = rightFace.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(127, 30).mirror().addBox(-0.3943F, -1.1403F, -9.7832F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.193F)).mirror(false)
				.texOffs(90, 118).mirror().addBox(-0.3943F, -0.5403F, -10.1832F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.1851F, -1.9574F, 12.7287F, 2.6691F, 0.0218F, 0.0685F));

		PartDefinition cube_r287 = rightFace.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(86, 148).mirror().addBox(-0.5F, -0.6F, -4.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)).mirror(false)
				.texOffs(136, 133).mirror().addBox(-0.5F, -0.6F, -2.9F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.2887F, 2.9291F, 20.3233F, 2.6563F, 0.0308F, 0.0649F));

		PartDefinition cube_r288 = rightFace.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(149, 70).mirror().addBox(-0.2F, 0.05F, -0.85F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.8679F, 10.4502F, 36.1981F, -0.304F, -0.4348F, -1.1176F));

		PartDefinition cube_r289 = rightFace.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(145, 133).mirror().addBox(-0.15F, -0.05F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.5176F, 6.1024F, 31.3479F, -1.965F, -0.0581F, 0.0455F));

		PartDefinition cube_r290 = rightFace.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(149, 116).mirror().addBox(-0.15F, -0.55F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.7143F, 6.6315F, 32.629F, -1.9678F, -0.1242F, 0.0685F));

		PartDefinition cube_r291 = rightFace.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(112, 155).mirror().addBox(-1.0F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.7405F, 7.8068F, 35.4894F, -0.9982F, -0.7817F, 2.7783F));

		PartDefinition cube_r292 = rightFace.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(89, 155).mirror().addBox(-0.4F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.7242F, 7.6018F, 34.9258F, -0.0687F, -1.2209F, 1.6503F));

		PartDefinition bone4 = rightFace.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offset(-0.2182F, 7.9578F, 34.0755F));

		PartDefinition cube_r293 = bone4.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(117, 157).mirror().addBox(-0.5F, 0.375F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(99, 157).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.296F, 0.0913F, -1.5843F, -0.5148F, 0.026F, 0.0034F));

		PartDefinition cube_r294 = bone4.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(107, 152).mirror().addBox(-0.5F, -1.1F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.209F)).mirror(false), PartPose.offsetAndRotation(-0.284F, 0.7464F, -1.0359F, -0.9075F, 0.026F, 0.0034F));

		PartDefinition cube_r295 = bone4.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(94, 157).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.2836F, -0.3366F, -1.1639F, 0.7942F, 0.026F, 0.0034F));

		PartDefinition cube_r296 = bone4.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(157, 34).mirror().addBox(-0.5F, -1.0F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false)
				.texOffs(34, 157).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.2635F, -0.6789F, -0.4342F, 1.885F, 0.026F, 0.0034F));

		PartDefinition cube_r297 = bone4.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(157, 31).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.2485F, -0.5798F, 0.1574F, 2.9758F, 0.026F, 0.0034F));

		PartDefinition cube_r298 = bone4.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(156, 43).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.2373F, -0.2187F, 0.6364F, -2.2165F, 0.026F, 0.0034F));

		PartDefinition cube_r299 = bone4.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(5, 158).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.3037F, 1.5981F, -1.6853F, -0.4276F, 0.026F, 0.0034F));

		PartDefinition cube_r300 = bone4.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(157, 152).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.2881F, 1.5667F, -1.0864F, -1.5184F, 0.026F, 0.0034F));

		PartDefinition cube_r301 = bone4.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(157, 139).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.2726F, 1.3813F, -0.5159F, -2.8274F, 0.026F, 0.0034F));

		PartDefinition cube_r302 = bone4.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(138, 157).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.2575F, 1.1469F, 0.0362F, 1.9723F, 0.026F, 0.0034F));

		PartDefinition cube_r303 = bone4.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(133, 157).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.243F, 0.8424F, 0.553F, 0.5324F, 0.026F, 0.0034F));

		PartDefinition cube_r304 = bone4.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(122, 157).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.2331F, 0.3336F, 0.8708F, -0.5585F, 0.026F, 0.0034F));

		PartDefinition cube_r305 = bone4.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(41, 156).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.2331F, 0.3336F, 0.8708F, -1.1693F, 0.026F, 0.0034F));

		PartDefinition cube_r306 = bone4.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(154, 124).mirror().addBox(-0.7575F, -0.0552F, -0.894F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false)
				.texOffs(123, 154).mirror().addBox(-0.4825F, -0.0552F, -0.894F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 0.6F, -1.0F, 2.7751F, 0.026F, 0.0034F));

		PartDefinition leftwing1 = chest1.addOrReplaceChild("leftwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.9687F, 1.8755F, -0.0414F, -0.4286F, -0.6287F, 0.2133F));

		PartDefinition cube_r307 = leftwing1.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(139, 122).addBox(0.1F, 0.8F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8269F, 0.7275F, -1.4367F, -1.1373F, 0.4249F, 0.1885F));

		PartDefinition cube_r308 = leftwing1.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(138, 24).addBox(-2.05F, -0.525F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(8.821F, 1.9375F, -4.358F, -1.1207F, 0.4959F, 0.226F));

		PartDefinition cube_r309 = leftwing1.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(110, 53).addBox(-5.2F, -0.3F, -0.5F, 8.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(8.2594F, 1.5636F, -3.4552F, -1.1466F, 0.3773F, 0.1649F));

		PartDefinition cube_r310 = leftwing1.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(129, 27).addBox(-2.5F, -0.3F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(3.2779F, 0.7072F, -1.3878F, -1.1339F, 0.4407F, 0.1966F));

		PartDefinition cube_r311 = leftwing1.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(159, 89).addBox(-0.575F, -1.425F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F))
				.texOffs(159, 58).addBox(-0.575F, -0.725F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.1876F, 0.2754F, -0.3452F, -1.0208F, 0.7493F, 0.3956F));

		PartDefinition cube_r312 = leftwing1.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(75, 158).addBox(0.975F, -1.025F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F))
				.texOffs(149, 130).addBox(-0.025F, -1.2F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0517F, 0.4829F, -0.8462F, -1.0751F, 0.6358F, 0.3107F));

		PartDefinition cube_r313 = leftwing1.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(10, 155).addBox(0.175F, 0.175F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.6185F, 0.6246F, -1.1884F, -1.1767F, -0.0806F, -0.0335F));

		PartDefinition cube_r314 = leftwing1.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(154, 18).addBox(0.075F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0042F, 0.4487F, -0.7637F, -1.0751F, -0.6358F, -0.3107F));

		PartDefinition cube_r315 = leftwing1.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(93, 150).addBox(-0.525F, -2.15F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(1.6804F, 0.5861F, -1.0955F, 1.0483F, 0.6968F, 2.7876F));

		PartDefinition cube_r316 = leftwing1.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(24, 154).addBox(-0.5F, -1.3F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(1.756F, 1.0361F, -2.1817F, -1.0121F, 0.7642F, 0.4082F));

		PartDefinition leftwing2 = leftwing1.addOrReplaceChild("leftwing2", CubeListBuilder.create().texOffs(43, 110).addBox(-1.3789F, -0.0386F, -0.7429F, 1.0F, 18.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(10.9604F, 1.5269F, -4.2647F, -1.9385F, 0.5542F, 2.9685F));

		PartDefinition cube_r317 = leftwing2.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(53, 110).addBox(0.4F, -7.5F, -0.5F, 1.0F, 18.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.1789F, 7.4614F, -0.4429F, 0.0F, 0.0F, 0.0218F));

		PartDefinition cube_r318 = leftwing2.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(120, 148).addBox(-1.5824F, -4.2336F, -0.5694F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.8364F, 18.9119F, 0.461F, 0.0F, -1.5708F, 0.1658F));

		PartDefinition cube_r319 = leftwing2.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(65, 158).addBox(-1.5824F, -0.7179F, -0.5068F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.8364F, 18.9119F, 0.461F, 0.0F, -1.5708F, 0.3054F));

		PartDefinition leftwing3 = leftwing2.addOrReplaceChild("leftwing3", CubeListBuilder.create().texOffs(73, 124).addBox(-1.1096F, 0.6238F, 0.049F, 1.0F, 14.0F, 1.0F, new CubeDeformation(-0.11F))
				.texOffs(78, 124).addBox(-0.6096F, 0.6238F, 0.049F, 1.0F, 14.0F, 1.0F, new CubeDeformation(-0.115F)), PartPose.offsetAndRotation(0.6224F, 18.8656F, -0.8842F, -0.0013F, 0.1286F, 0.334F));

		PartDefinition cube_r320 = leftwing3.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(145, 31).addBox(-0.2F, -0.8F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(-0.6096F, 0.9238F, 0.549F, 0.0F, 0.0F, -0.48F));

		PartDefinition lefthand2 = leftwing3.addOrReplaceChild("lefthand2", CubeListBuilder.create().texOffs(73, 110).addBox(-2.0495F, -0.3636F, -0.0678F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9001F, 13.8568F, 0.058F, -0.9677F, -0.261F, -0.8018F));

		PartDefinition leftwing4 = leftwing3.addOrReplaceChild("leftwing4", CubeListBuilder.create().texOffs(0, 56).addBox(-0.8049F, -0.5664F, 0.146F, 1.0F, 1.0F, 25.0F, new CubeDeformation(0.0F))
				.texOffs(53, 56).addBox(-1.7049F, -0.5664F, 0.146F, 1.0F, 1.0F, 25.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-1.0093F, 13.6242F, 0.2927F, 1.7213F, 0.104F, -2.851F));

		PartDefinition leftwing5 = leftwing4.addOrReplaceChild("leftwing5", CubeListBuilder.create().texOffs(0, 0).addBox(-0.3057F, -0.7945F, -0.1036F, 1.0F, 1.0F, 26.0F, new CubeDeformation(0.0F))
				.texOffs(0, 28).addBox(-0.9057F, -0.7945F, -0.1036F, 1.0F, 1.0F, 26.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.5832F, 0.2194F, 25.1504F, 0.1628F, 0.1279F, -0.0111F));

		PartDefinition leftwing6 = leftwing5.addOrReplaceChild("leftwing6", CubeListBuilder.create().texOffs(106, 56).addBox(-0.0991F, -0.8283F, -0.087F, 1.0F, 1.0F, 20.0F, new CubeDeformation(-0.1F))
				.texOffs(106, 78).addBox(-0.5991F, -0.8283F, -0.087F, 1.0F, 1.0F, 20.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(-0.3199F, 0.1471F, 25.7658F, 0.2401F, 0.2029F, 0.0069F));

		PartDefinition leftwing7 = leftwing6.addOrReplaceChild("leftwing7", CubeListBuilder.create().texOffs(110, 0).addBox(-0.3027F, -0.5905F, -0.0992F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0359F, -0.2415F, 19.7946F, 0.0902F, 0.2874F, 0.0064F));

		PartDefinition rightwing1 = chest1.addOrReplaceChild("rightwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.0402F, 1.8755F, -0.0414F, -0.1284F, 0.7441F, 0.3382F));

		PartDefinition cube_r321 = rightwing1.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(149, 24).addBox(-2.1F, 0.8F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8269F, 0.7275F, -1.4367F, -1.1373F, -0.4249F, -0.1885F));

		PartDefinition cube_r322 = rightwing1.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(138, 130).addBox(-1.95F, -0.525F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-8.821F, 1.9375F, -4.358F, -1.1207F, -0.4959F, -0.226F));

		PartDefinition cube_r323 = rightwing1.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(120, 122).addBox(-2.8F, -0.3F, -0.5F, 8.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-8.2594F, 1.5636F, -3.4552F, -1.1466F, -0.3773F, -0.1649F));

		PartDefinition cube_r324 = rightwing1.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(55, 136).addBox(-2.5F, -0.3F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-3.2779F, 0.7072F, -1.3878F, -1.1339F, -0.4407F, -0.1966F));

		PartDefinition cube_r325 = rightwing1.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(159, 95).addBox(-0.425F, -1.425F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F))
				.texOffs(159, 73).addBox(-0.425F, -0.725F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.1876F, 0.2754F, -0.3452F, -1.0208F, -0.7493F, -0.3956F));

		PartDefinition cube_r326 = rightwing1.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(87, 158).addBox(-1.975F, -1.025F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F))
				.texOffs(38, 150).addBox(-1.975F, -1.2F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.0517F, 0.4829F, -0.8462F, -1.0751F, -0.6358F, -0.3107F));

		PartDefinition cube_r327 = rightwing1.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(67, 155).addBox(-1.175F, 0.175F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.6185F, 0.6246F, -1.1884F, -1.1767F, 0.0806F, 0.0335F));

		PartDefinition cube_r328 = rightwing1.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(19, 154).addBox(-1.075F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0042F, 0.4487F, -0.7637F, -1.0751F, 0.6358F, 0.3107F));

		PartDefinition cube_r329 = rightwing1.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(100, 150).addBox(-1.475F, -2.15F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-1.6804F, 0.5861F, -1.0955F, 1.0483F, -0.6968F, -2.7876F));

		PartDefinition cube_r330 = rightwing1.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(154, 39).addBox(-0.5F, -1.3F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-1.756F, 1.0361F, -2.1817F, -1.0121F, -0.7642F, -0.4082F));

		PartDefinition rightwing2 = rightwing1.addOrReplaceChild("rightwing2", CubeListBuilder.create().texOffs(48, 110).addBox(0.3789F, -0.0386F, -0.7429F, 1.0F, 18.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-10.9604F, 1.5269F, -4.2647F, -1.8305F, -0.4279F, -2.969F));

		PartDefinition cube_r331 = rightwing2.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(58, 110).addBox(-1.4F, -7.5F, -0.5F, 1.0F, 18.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.1789F, 7.4614F, -0.4429F, 0.0F, 0.0F, -0.0218F));

		PartDefinition cube_r332 = rightwing2.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(125, 148).addBox(0.5824F, -4.2336F, -0.5694F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(-0.8364F, 18.9119F, 0.461F, 0.0F, 1.5708F, -0.1658F));

		PartDefinition cube_r333 = rightwing2.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(70, 158).addBox(0.5824F, -0.7179F, -0.5068F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(-0.8364F, 18.9119F, 0.461F, 0.0F, 1.5708F, -0.3054F));

		PartDefinition rightwing3 = rightwing2.addOrReplaceChild("rightwing3", CubeListBuilder.create().texOffs(83, 124).addBox(0.1096F, 0.6238F, 0.049F, 1.0F, 14.0F, 1.0F, new CubeDeformation(-0.11F))
				.texOffs(120, 125).addBox(-0.3904F, 0.6238F, 0.049F, 1.0F, 14.0F, 1.0F, new CubeDeformation(-0.115F)), PartPose.offsetAndRotation(-0.6224F, 18.8656F, -0.9842F, -0.0657F, -0.0455F, -0.386F));

		PartDefinition cube_r334 = rightwing3.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(145, 35).addBox(-1.8F, -0.8F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(0.6096F, 0.9238F, 0.549F, 0.0F, 0.0F, 0.48F));

		PartDefinition righthand2 = rightwing3.addOrReplaceChild("righthand2", CubeListBuilder.create().texOffs(73, 117).addBox(-0.9505F, -0.3636F, -0.0678F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9001F, 13.8568F, 0.408F, -1.4361F, 0.196F, 0.9438F));

		PartDefinition rightwing4 = rightwing3.addOrReplaceChild("rightwing4", CubeListBuilder.create().texOffs(0, 83).addBox(-0.1951F, -0.5664F, 0.146F, 1.0F, 1.0F, 25.0F, new CubeDeformation(0.0F))
				.texOffs(53, 83).addBox(0.7049F, -0.5664F, 0.146F, 1.0F, 1.0F, 25.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(1.0093F, 13.6242F, 0.2927F, 1.7764F, -0.1874F, 3.0498F));

		PartDefinition rightwing5 = rightwing4.addOrReplaceChild("rightwing5", CubeListBuilder.create().texOffs(55, 0).addBox(-0.6943F, -0.7945F, -0.1036F, 1.0F, 1.0F, 26.0F, new CubeDeformation(0.0F))
				.texOffs(55, 28).addBox(-0.0943F, -0.7945F, -0.1036F, 1.0F, 1.0F, 26.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.5832F, 0.2194F, 25.1504F, 0.2064F, -0.1279F, 0.0111F));

		PartDefinition rightwing6 = rightwing5.addOrReplaceChild("rightwing6", CubeListBuilder.create().texOffs(106, 100).addBox(-0.9009F, -0.8283F, -0.087F, 1.0F, 1.0F, 20.0F, new CubeDeformation(-0.1F))
				.texOffs(0, 110).addBox(-0.4009F, -0.8283F, -0.087F, 1.0F, 1.0F, 20.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.3199F, 0.1471F, 25.7658F, 0.1528F, -0.2029F, -0.0069F));

		PartDefinition rightwing7 = rightwing6.addOrReplaceChild("rightwing7", CubeListBuilder.create().texOffs(110, 10).addBox(-0.6973F, -0.5905F, -0.0992F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0359F, -0.2415F, 19.7946F, 0.0902F, -0.2874F, -0.0064F));

		PartDefinition body = chest1.addOrReplaceChild("body", CubeListBuilder.create().texOffs(11, 132).addBox(-0.5357F, -0.5081F, -0.0684F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.3212F, 1.9887F, -0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r335 = body.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(65, 129).addBox(-0.0357F, -1.3278F, -0.0744F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4157F, 2.8999F, -0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r336 = body.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(61, 159).addBox(-0.0357F, -1.4656F, -0.5744F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4157F, 1.4999F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r337 = body.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(159, 116).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.4002F, 0.0533F, -0.2752F));

		PartDefinition cube_r338 = body.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(150, 141).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.2789F, 0.2468F, -0.791F));

		PartDefinition cube_r339 = body.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(19, 152).mirror().addBox(-4.2026F, -1.8494F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.1164F, 0.3523F, -1.3287F));

		PartDefinition cube_r340 = body.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(147, 22).mirror().addBox(-5.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.1245F, 0.3772F, -1.3784F));

		PartDefinition cube_r341 = body.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(89, 153).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.2988F, 0.2643F, -0.8385F));

		PartDefinition cube_r342 = body.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(157, 159).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.4257F, 0.0591F, -0.3264F));

		PartDefinition cube_r343 = body.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(157, 159).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.4257F, -0.0591F, 0.3264F));

		PartDefinition cube_r344 = body.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(89, 153).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.2988F, -0.2643F, 0.8385F));

		PartDefinition cube_r345 = body.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(147, 22).addBox(2.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.1245F, -0.3772F, 1.3784F));

		PartDefinition cube_r346 = body.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(19, 152).addBox(2.2026F, -1.8494F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.1164F, -0.3523F, 1.3287F));

		PartDefinition cube_r347 = body.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(150, 141).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.2789F, -0.2468F, 0.791F));

		PartDefinition cube_r348 = body.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(159, 116).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.4002F, -0.0533F, 0.2752F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.1157F, 3.8999F, -0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r349 = body2.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(127, 159).mirror().addBox(-3.2026F, -1.8494F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.1294F, 0.4209F, -1.3937F));

		PartDefinition cube_r350 = body2.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(143, 159).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.4659F, 0.0768F, -0.3409F));

		PartDefinition cube_r351 = body2.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(77, 152).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.3263F, 0.2994F, -0.8481F));

		PartDefinition cube_r352 = body2.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(77, 152).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.3263F, -0.2994F, 0.8481F));

		PartDefinition cube_r353 = body2.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(143, 159).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.4659F, -0.0768F, 0.3409F));

		PartDefinition cube_r354 = body2.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(127, 159).addBox(2.2026F, -1.8494F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.1294F, -0.4209F, 1.3937F));

		PartDefinition cube_r355 = body2.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(159, 126).addBox(-0.0357F, -0.9924F, -0.7182F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0024F, -0.2539F, 1.7496F, -0.1571F, 0.0012F, -0.0018F));

		PartDefinition cube_r356 = body2.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(142, 0).addBox(-0.5357F, 0.0076F, 0.0318F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.0872F, 0.0012F, -0.0018F));

		PartDefinition body3 = body2.addOrReplaceChild("body3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.2457F, 2.9524F, -0.1396F, 0.0F, 0.0F));

		PartDefinition cube_r357 = body3.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(65, 133).addBox(-0.0357F, -0.8924F, 0.0318F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.1222F, 0.0012F, -0.0018F));

		PartDefinition cube_r358 = body3.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(129, 7).addBox(-1.5F, -1.6F, 0.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.0352F, 5.3677F, -0.1205F, 0.5236F, 0.0014F, -0.0017F));

		PartDefinition cube_r359 = body3.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(159, 120).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.1076F, 0.4127F, 0.5392F, 0.1027F, -0.4224F));

		PartDefinition cube_r360 = body3.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(55, 152).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.1076F, 0.4127F, 0.3807F, 0.3572F, -0.9187F));

		PartDefinition cube_r361 = body3.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(159, 122).mirror().addBox(-1.8322F, -0.5004F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0326F, 2.4127F, 0.2611F, 0.1727F, -1.1082F));

		PartDefinition cube_r362 = body3.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(159, 124).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0326F, 2.4127F, 0.3485F, -0.0025F, -0.59F));

		PartDefinition cube_r363 = body3.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(159, 124).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0326F, 2.4127F, 0.3485F, 0.0025F, 0.59F));

		PartDefinition cube_r364 = body3.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(159, 122).addBox(0.8322F, -0.5004F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0326F, 2.4127F, 0.2611F, -0.1727F, 1.1082F));

		PartDefinition cube_r365 = body3.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(55, 152).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.1076F, 0.4127F, 0.3807F, -0.3572F, 0.9187F));

		PartDefinition cube_r366 = body3.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(159, 120).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.1076F, 0.4127F, 0.5392F, -0.1027F, 0.4224F));

		PartDefinition cube_r367 = body3.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(19, 148).addBox(-0.5357F, 0.0076F, 0.0318F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.0872F, 0.0012F, -0.0018F));

		PartDefinition body1 = body3.addOrReplaceChild("body1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.0819F, 2.0442F, -0.2152F, 0.0F, 0.0F));

		PartDefinition cube_r368 = body1.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(79, 145).addBox(0.0009F, -0.6773F, 0.0192F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0366F, 0.0548F, 1.9255F, -0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r369 = body1.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(142, 27).addBox(0.0009F, -0.524F, -3.5734F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0366F, 0.0548F, 3.5255F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r370 = body1.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(0, 160).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2996F, 2.3858F, 0.2508F, 0.1423F, -0.5969F));

		PartDefinition cube_r371 = body1.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(0, 160).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2996F, 2.3858F, 0.2508F, -0.1423F, 0.5969F));

		PartDefinition cube_r372 = body1.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(88, 133).addBox(-0.5357F, -0.1F, -3.4F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0723F, 3.3588F, -0.0349F, 0.0F, 0.0F));

		PartDefinition tail1 = body1.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(140, 51).addBox(-0.5357F, -0.5778F, -0.0329F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.5691F, 3.8725F, -0.1859F, 0.0F, 0.0F));

		PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(44, 141).addBox(-0.5357F, -0.9778F, -0.0329F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4F, 3.0F, 0.4363F, 0.0F, 0.0F));

		PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(73, 140).addBox(-0.5357F, -0.9778F, -0.0329F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.1309F, 0.0F, 0.0F));

		PartDefinition leftleg1 = body1.addOrReplaceChild("leftleg1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.2341F, 1.3367F, 2.4991F, 1.1352F, 0.5862F, -0.3428F));

		PartDefinition cube_r373 = leftleg1.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(138, 144).addBox(-0.51F, 5.681F, -1.9876F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.2237F, 0.0974F, 0.7408F, 0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r374 = leftleg1.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(142, 150).addBox(-0.51F, 3.896F, -1.2211F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2237F, 0.0974F, 0.7408F, 0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r375 = leftleg1.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(150, 137).addBox(-0.5F, -0.5F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2138F, -0.1909F, 0.2141F, 0.8901F, 0.0F, 0.0F));

		PartDefinition cube_r376 = leftleg1.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(48, 146).addBox(-0.51F, -0.0193F, -0.8062F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.2237F, 0.0974F, 0.7408F, 0.1309F, 0.0F, 0.0F));

		PartDefinition leftleg2 = leftleg1.addOrReplaceChild("leftleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.655F, 9.9433F, 3.4091F, 0.656F, 0.0609F, 0.2316F));

		PartDefinition cube_r377 = leftleg2.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(68, 129).addBox(-0.85F, -2.0F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(63, 110).addBox(-0.05F, -2.0F, -0.5F, 1.0F, 17.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0191F, 1.5921F, -0.1464F, 3.0543F, 0.0F, 3.1416F));

		PartDefinition leftfoot = leftleg2.addOrReplaceChild("leftfoot", CubeListBuilder.create().texOffs(110, 39).addBox(-1.0F, -0.5F, -5.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.008F, 16.2541F, 1.3021F, 1.4513F, -0.1569F, 0.0072F));

		PartDefinition leftlegwing2 = leftleg2.addOrReplaceChild("leftlegwing2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4691F, 0.0921F, 0.4536F, -0.0141F, 0.0F, 0.0F));

		PartDefinition leftlegwing1 = leftleg1.addOrReplaceChild("leftlegwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5862F, 0.0781F, 1.4346F, 0.1367F, 0.0F, 0.0F));

		PartDefinition rightleg1 = body1.addOrReplaceChild("rightleg1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3055F, 1.3367F, 2.4991F, 1.1352F, -0.5862F, 0.3428F));

		PartDefinition cube_r378 = rightleg1.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(143, 144).addBox(-0.49F, 5.681F, -1.9876F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-0.2237F, 0.0974F, 0.7408F, 0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r379 = rightleg1.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(151, 4).addBox(-0.49F, 3.896F, -1.2211F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2237F, 0.0974F, 0.7408F, 0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r380 = rightleg1.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(151, 0).addBox(-0.5F, -0.5F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2138F, -0.1909F, 0.2141F, 0.8901F, 0.0F, 0.0F));

		PartDefinition cube_r381 = rightleg1.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(108, 146).addBox(-0.49F, -0.0193F, -0.8062F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.2237F, 0.0974F, 0.7408F, 0.1309F, 0.0F, 0.0F));

		PartDefinition rightleg2 = rightleg1.addOrReplaceChild("rightleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.655F, 9.9433F, 3.4091F, 0.656F, -0.0609F, -0.2316F));

		PartDefinition cube_r382 = rightleg2.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(9, 138).addBox(-0.15F, -2.0F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(68, 110).addBox(-0.95F, -2.0F, -0.5F, 1.0F, 17.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0191F, 1.5921F, -0.1464F, 3.0543F, 0.0F, -3.1416F));

		PartDefinition rightfoot = rightleg2.addOrReplaceChild("rightfoot", CubeListBuilder.create().texOffs(110, 46).addBox(-2.0F, -0.5F, -5.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.008F, 16.2541F, 1.3021F, 1.4513F, 0.1569F, -0.0072F));

		PartDefinition rightlegwing2 = rightleg2.addOrReplaceChild("rightlegwing2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4691F, 0.0921F, 0.4536F, -0.0141F, 0.0F, 0.0F));

		PartDefinition rightlegwing1 = rightleg1.addOrReplaceChild("rightlegwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5862F, 0.0781F, 1.4346F, 0.1367F, 0.0F, 0.0F));

		PartDefinition bone2 = body1.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.4F, 0.3272F, 2.4845F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r383 = bone2.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(159, 104).addBox(-0.5F, -0.612F, -0.9993F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F))
				.texOffs(104, 159).addBox(-0.5F, -1.112F, -0.9993F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.0F, -0.983F, 1.4186F, 1.8326F, 0.0F, 0.0F));

		PartDefinition cube_r384 = bone2.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(154, 94).addBox(-0.5F, -1.7298F, -0.3249F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.0F, -0.983F, 1.4186F, 2.5307F, 0.0F, 0.0F));

		PartDefinition cube_r385 = bone2.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(156, 70).addBox(-0.8952F, -0.5051F, 0.2704F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)), PartPose.offsetAndRotation(0.025F, 1.1002F, 1.3661F, -0.7768F, -0.3222F, 0.4341F));

		PartDefinition cube_r386 = bone2.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(44, 159).addBox(-0.8952F, -0.3051F, 0.2704F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.025F, 1.1002F, 1.3661F, -1.2567F, -0.3222F, 0.4341F));

		PartDefinition cube_r387 = bone2.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(60, 156).addBox(-0.8952F, -0.6233F, -0.6233F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.025F, 1.1002F, 1.3661F, 2.6703F, -0.3222F, 0.4341F));

		PartDefinition cube_r388 = bone2.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(156, 52).addBox(-0.9886F, -0.4422F, -1.2523F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F))
				.texOffs(159, 64).addBox(-0.9886F, -0.4422F, -0.6524F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)), PartPose.offsetAndRotation(0.5F, 0.6253F, 0.3661F, 2.516F, -0.1932F, 0.2455F));

		PartDefinition cube_r389 = bone2.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(159, 61).addBox(-0.9886F, -0.8422F, -0.6524F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F))
				.texOffs(156, 49).addBox(-0.9886F, -0.8422F, -1.2523F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.5F, 0.6253F, 0.3661F, 2.1233F, -0.1932F, 0.2455F));

		PartDefinition cube_r390 = bone2.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(154, 121).addBox(-0.5F, -0.8173F, 0.045F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.0672F, 3.229F, 0.3647F, -2.141F, 0.3054F, 0.2444F));

		PartDefinition cube_r391 = bone2.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(131, 144).addBox(-0.5F, -0.4202F, -0.777F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.0672F, 3.229F, 0.3647F, -1.7221F, 0.3054F, 0.2444F));

		PartDefinition cube_r392 = bone2.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(159, 92).addBox(-0.8804F, -0.7235F, 0.0139F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)), PartPose.offsetAndRotation(0.1686F, 1.3632F, 0.5289F, -1.3325F, -0.1932F, 0.5073F));

		PartDefinition cube_r393 = bone2.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(111, 158).addBox(-0.5F, 0.2F, 0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)), PartPose.offsetAndRotation(-1.0615F, 2.3803F, 1.5177F, -2.24F, -0.1932F, 0.5073F));

		PartDefinition cube_r394 = bone2.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(154, 67).addBox(-0.8804F, -0.5452F, 0.8039F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F))
				.texOffs(156, 46).addBox(-0.8804F, -0.5452F, 0.0039F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.1686F, 1.3632F, 0.5289F, -1.507F, -0.1932F, 0.5073F));

		PartDefinition cube_r395 = bone2.addOrReplaceChild("cube_r395", CubeListBuilder.create().texOffs(46, 156).addBox(-0.9F, -0.875F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.4244F, 1.024F, -0.2161F, -0.5614F, -0.0304F, -0.0149F));

		PartDefinition cube_r396 = bone2.addOrReplaceChild("cube_r396", CubeListBuilder.create().texOffs(159, 40).addBox(-0.425F, 0.0F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.2809F, 0.4747F, -3.2671F, 1.6381F, -0.2606F, 0.0105F));

		PartDefinition cube_r397 = bone2.addOrReplaceChild("cube_r397", CubeListBuilder.create().texOffs(148, 144).addBox(-0.5F, -0.7003F, -1.7895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, 0.1222F, -0.0873F, 0.0F));

		PartDefinition cube_r398 = bone2.addOrReplaceChild("cube_r398", CubeListBuilder.create().texOffs(80, 159).addBox(-0.5F, -0.9329F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, 0.699F, -0.0957F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r399 = bone2.addOrReplaceChild("cube_r399", CubeListBuilder.create().texOffs(159, 107).addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 0.2182F, 0.0F, 0.0F));

		PartDefinition bone6 = body1.addOrReplaceChild("bone6", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.4715F, 0.3272F, 2.4845F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r400 = bone6.addOrReplaceChild("cube_r400", CubeListBuilder.create().texOffs(159, 104).mirror().addBox(-0.5F, -0.612F, -0.9993F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)).mirror(false)
				.texOffs(104, 159).mirror().addBox(-0.5F, -1.112F, -0.9993F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.983F, 1.4186F, 1.8326F, 0.0F, 0.0F));

		PartDefinition cube_r401 = bone6.addOrReplaceChild("cube_r401", CubeListBuilder.create().texOffs(154, 94).mirror().addBox(-0.5F, -1.7298F, -0.3249F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.983F, 1.4186F, 2.5307F, 0.0F, 0.0F));

		PartDefinition cube_r402 = bone6.addOrReplaceChild("cube_r402", CubeListBuilder.create().texOffs(156, 70).mirror().addBox(-0.1048F, -0.5051F, 0.2704F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1002F, 1.3661F, -0.7768F, 0.3222F, -0.4341F));

		PartDefinition cube_r403 = bone6.addOrReplaceChild("cube_r403", CubeListBuilder.create().texOffs(44, 159).mirror().addBox(-0.1048F, -0.3051F, 0.2704F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1002F, 1.3661F, -1.2567F, 0.3222F, -0.4341F));

		PartDefinition cube_r404 = bone6.addOrReplaceChild("cube_r404", CubeListBuilder.create().texOffs(60, 156).mirror().addBox(-0.1048F, -0.6233F, -0.6233F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1002F, 1.3661F, 2.6703F, 0.3222F, -0.4341F));

		PartDefinition cube_r405 = bone6.addOrReplaceChild("cube_r405", CubeListBuilder.create().texOffs(156, 52).mirror().addBox(-0.0114F, -0.4422F, -1.2523F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false)
				.texOffs(159, 64).mirror().addBox(-0.0114F, -0.4422F, -0.6524F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6253F, 0.3661F, 2.516F, 0.1932F, -0.2455F));

		PartDefinition cube_r406 = bone6.addOrReplaceChild("cube_r406", CubeListBuilder.create().texOffs(159, 61).mirror().addBox(-0.0114F, -0.8422F, -0.6524F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)).mirror(false)
				.texOffs(156, 49).mirror().addBox(-0.0114F, -0.8422F, -1.2523F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6253F, 0.3661F, 2.1233F, 0.1932F, -0.2455F));

		PartDefinition cube_r407 = bone6.addOrReplaceChild("cube_r407", CubeListBuilder.create().texOffs(154, 121).mirror().addBox(-0.5F, -0.8173F, 0.045F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.0672F, 3.229F, 0.3647F, -2.141F, -0.3054F, -0.2444F));

		PartDefinition cube_r408 = bone6.addOrReplaceChild("cube_r408", CubeListBuilder.create().texOffs(131, 144).mirror().addBox(-0.5F, -0.4202F, -0.777F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.0672F, 3.229F, 0.3647F, -1.7221F, -0.3054F, -0.2444F));

		PartDefinition cube_r409 = bone6.addOrReplaceChild("cube_r409", CubeListBuilder.create().texOffs(159, 92).mirror().addBox(-0.1196F, -0.7235F, 0.0139F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)).mirror(false), PartPose.offsetAndRotation(-0.1686F, 1.3632F, 0.5289F, -1.3325F, 0.1932F, -0.5073F));

		PartDefinition cube_r410 = bone6.addOrReplaceChild("cube_r410", CubeListBuilder.create().texOffs(111, 158).mirror().addBox(-0.5F, 0.2F, 0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)).mirror(false), PartPose.offsetAndRotation(1.0615F, 2.3803F, 1.5177F, -2.24F, 0.1932F, -0.5073F));

		PartDefinition cube_r411 = bone6.addOrReplaceChild("cube_r411", CubeListBuilder.create().texOffs(154, 67).mirror().addBox(-0.1196F, -0.5452F, 0.8039F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)).mirror(false)
				.texOffs(156, 46).mirror().addBox(-0.1196F, -0.5452F, 0.0039F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.1686F, 1.3632F, 0.5289F, -1.507F, 0.1932F, -0.5073F));

		PartDefinition cube_r412 = bone6.addOrReplaceChild("cube_r412", CubeListBuilder.create().texOffs(46, 156).mirror().addBox(-0.1F, -0.875F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.4244F, 1.024F, -0.2161F, -0.5614F, 0.0304F, 0.0149F));

		PartDefinition cube_r413 = bone6.addOrReplaceChild("cube_r413", CubeListBuilder.create().texOffs(159, 40).mirror().addBox(-0.575F, 0.0F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.2809F, 0.4747F, -3.2671F, 1.6381F, 0.2606F, -0.0105F));

		PartDefinition cube_r414 = bone6.addOrReplaceChild("cube_r414", CubeListBuilder.create().texOffs(148, 144).mirror().addBox(-0.5F, -0.7003F, -1.7895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, 0.1222F, 0.0873F, 0.0F));

		PartDefinition cube_r415 = bone6.addOrReplaceChild("cube_r415", CubeListBuilder.create().texOffs(80, 159).mirror().addBox(-0.5F, -0.9329F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.699F, -0.0957F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r416 = bone6.addOrReplaceChild("cube_r416", CubeListBuilder.create().texOffs(159, 107).mirror().addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 0.2182F, 0.0F, 0.0F));

		PartDefinition bone = chest1.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(1.7781F, 0.5926F, 1.2627F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r417 = bone.addOrReplaceChild("cube_r417", CubeListBuilder.create().texOffs(127, 37).addBox(-0.6F, -0.5F, -3.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0987F, 3.7102F, -0.2631F, 2.1747F, -0.1362F, 0.4506F));

		PartDefinition cube_r418 = bone.addOrReplaceChild("cube_r418", CubeListBuilder.create().texOffs(148, 148).addBox(-0.3708F, -0.4412F, 0.7786F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(0.3851F, 1.0797F, -1.4947F, 0.5272F, 0.2112F, -0.4472F));

		PartDefinition cube_r419 = bone.addOrReplaceChild("cube_r419", CubeListBuilder.create().texOffs(101, 146).addBox(-0.3708F, -0.6715F, 2.4951F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.3851F, 1.0797F, -1.4947F, 0.4399F, 0.2112F, -0.4472F));

		PartDefinition cube_r420 = bone.addOrReplaceChild("cube_r420", CubeListBuilder.create().texOffs(56, 159).addBox(-0.5341F, -0.6218F, -0.6486F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.3851F, 1.0797F, -1.4947F, -3.0569F, 0.2795F, -0.3653F));

		PartDefinition cube_r421 = bone.addOrReplaceChild("cube_r421", CubeListBuilder.create().texOffs(39, 159).addBox(-0.5F, -0.55F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(0.2593F, 0.835F, -1.4759F, -3.0133F, 0.2795F, -0.3653F));

		PartDefinition cube_r422 = bone.addOrReplaceChild("cube_r422", CubeListBuilder.create().texOffs(159, 55).addBox(-0.5341F, -0.4168F, -1.1909F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(0.3851F, 1.0797F, -1.4947F, -2.6642F, 0.2795F, -0.3653F));

		PartDefinition cube_r423 = bone.addOrReplaceChild("cube_r423", CubeListBuilder.create().texOffs(0, 153).addBox(-0.5341F, -1.3167F, 0.005F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.3851F, 1.0797F, -1.4947F, -0.7443F, 0.2795F, -0.3653F));

		PartDefinition bone5 = chest1.addOrReplaceChild("bone5", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.8496F, 0.5926F, 1.2627F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r424 = bone5.addOrReplaceChild("cube_r424", CubeListBuilder.create().texOffs(127, 37).mirror().addBox(-0.4F, -0.5F, -3.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0987F, 3.7102F, -0.2631F, 2.1747F, 0.1362F, -0.4506F));

		PartDefinition cube_r425 = bone5.addOrReplaceChild("cube_r425", CubeListBuilder.create().texOffs(148, 148).mirror().addBox(-0.6292F, -0.4412F, 0.7786F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)).mirror(false), PartPose.offsetAndRotation(-0.3851F, 1.0797F, -1.4947F, 0.5272F, -0.2112F, 0.4472F));

		PartDefinition cube_r426 = bone5.addOrReplaceChild("cube_r426", CubeListBuilder.create().texOffs(101, 146).mirror().addBox(-0.6292F, -0.6715F, 2.4951F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.3851F, 1.0797F, -1.4947F, 0.4399F, -0.2112F, 0.4472F));

		PartDefinition cube_r427 = bone5.addOrReplaceChild("cube_r427", CubeListBuilder.create().texOffs(56, 159).mirror().addBox(-0.4659F, -0.6218F, -0.6486F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.3851F, 1.0797F, -1.4947F, -3.0569F, -0.2795F, 0.3653F));

		PartDefinition cube_r428 = bone5.addOrReplaceChild("cube_r428", CubeListBuilder.create().texOffs(39, 159).mirror().addBox(-0.5F, -0.55F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(-0.2593F, 0.835F, -1.4759F, -3.0133F, -0.2795F, 0.3653F));

		PartDefinition cube_r429 = bone5.addOrReplaceChild("cube_r429", CubeListBuilder.create().texOffs(159, 55).mirror().addBox(-0.4659F, -0.4168F, -1.1909F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(-0.3851F, 1.0797F, -1.4947F, -2.6642F, -0.2795F, 0.3653F));

		PartDefinition cube_r430 = bone5.addOrReplaceChild("cube_r430", CubeListBuilder.create().texOffs(0, 153).mirror().addBox(-0.4659F, -1.3167F, 0.005F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.3851F, 1.0797F, -1.4947F, -0.7443F, -0.2795F, 0.3653F));

		return LayerDefinition.create(meshdefinition, 167, 167);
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