package fossils.fossils.client.blockentity.model.barbosania;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class BarbosaniaFossilModel extends SkullModelBase {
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

	public BarbosaniaFossilModel(ModelPart root) {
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

		PartDefinition root = fossil.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -29.054F, 0.9051F, 0.2618F, 0.0F, 0.0F));

		PartDefinition chest1 = root.addOrReplaceChild("chest1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0357F, 0.905F, -3.0304F, -0.6353F, 0.0F, 0.0F));

		PartDefinition cube_r1 = chest1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(143, 18).addBox(-1.0765F, -3.4588F, -0.0411F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.5408F, 5.5922F, 3.3659F, 1.4835F, 0.0F, 0.0F));

		PartDefinition cube_r2 = chest1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(149, 126).addBox(-1.0765F, -2.9606F, -1.939F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5408F, 5.5922F, 3.3659F, 0.8727F, 0.0F, 0.0F));

		PartDefinition cube_r3 = chest1.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(147, 120).addBox(-1.0765F, 0.3205F, -2.7371F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 5.5922F, 3.3659F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r4 = chest1.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(143, 14).addBox(-1.0765F, -2.7806F, -0.206F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 5.5922F, 3.3659F, -1.6493F, 0.0F, 0.0F));

		PartDefinition cube_r5 = chest1.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(150, 81).addBox(-1.0765F, -3.281F, 0.1257F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 5.5922F, 3.3659F, -1.5184F, 0.0F, 0.0F));

		PartDefinition cube_r6 = chest1.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(135, 50).addBox(-1.0765F, -1.2056F, -1.2494F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 5.5922F, 3.3659F, -1.693F, 0.0F, 0.0F));

		PartDefinition cube_r7 = chest1.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(143, 10).addBox(-1.0765F, -1.0329F, -2.3023F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5408F, 5.5922F, 3.3659F, -0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r8 = chest1.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(135, 125).mirror().addBox(-5.2026F, -1.8495F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.1169F, 0.4135F, -1.503F));

		PartDefinition cube_r9 = chest1.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(133, 142).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.3121F, 0.299F, -0.9565F));

		PartDefinition cube_r10 = chest1.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(148, 20).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.4538F, 0.0831F, -0.446F));

		PartDefinition cube_r11 = chest1.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(46, 138).mirror().addBox(-0.474F, -0.991F, -2.095F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 5.5922F, 3.3659F, -0.2375F, -0.2974F, 0.0708F));

		PartDefinition cube_r12 = chest1.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(149, 72).mirror().addBox(-0.1131F, -1.3595F, -0.8832F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 5.5922F, 3.3659F, 0.1912F, -0.24F, -1.1579F));

		PartDefinition cube_r13 = chest1.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(149, 123).mirror().addBox(-0.189F, -0.0165F, -1.614F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 5.5922F, 3.3659F, -0.7795F, -0.4004F, -1.2539F));

		PartDefinition cube_r14 = chest1.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(136, 4).mirror().addBox(-1.3611F, -0.7786F, -0.2332F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false)
				.texOffs(53, 138).mirror().addBox(-1.3611F, -0.7786F, 1.0668F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 5.5922F, 3.3659F, -0.1328F, 0.0842F, 0.5616F));

		PartDefinition cube_r15 = chest1.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(53, 138).addBox(0.3611F, -0.7786F, 1.0668F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F))
				.texOffs(136, 4).addBox(0.3611F, -0.7786F, -0.2332F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 5.5922F, 3.3659F, -0.1328F, -0.0842F, -0.5616F));

		PartDefinition cube_r16 = chest1.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(73, 127).addBox(-1.5765F, -1.0073F, -0.2332F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 5.5922F, 3.3659F, -0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r17 = chest1.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(149, 123).addBox(-0.811F, -0.0165F, -1.614F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 5.5922F, 3.3659F, -0.7795F, 0.4004F, 1.2539F));

		PartDefinition cube_r18 = chest1.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(149, 72).addBox(-0.8869F, -1.3595F, -0.8832F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 5.5922F, 3.3659F, 0.1912F, 0.24F, 1.1579F));

		PartDefinition cube_r19 = chest1.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(46, 138).addBox(-0.526F, -0.991F, -2.095F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.5408F, 5.5922F, 3.3659F, -0.2375F, 0.2974F, -0.0708F));

		PartDefinition cube_r20 = chest1.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(46, 134).addBox(-0.0357F, -0.9F, -0.9F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1684F, 1.8969F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r21 = chest1.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(148, 20).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.4538F, -0.0831F, 0.446F));

		PartDefinition cube_r22 = chest1.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(133, 142).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.3121F, -0.299F, 0.9565F));

		PartDefinition cube_r23 = chest1.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(135, 125).addBox(2.2026F, -1.8495F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.1169F, -0.4135F, 1.503F));

		PartDefinition cube_r24 = chest1.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(72, 137).addBox(-0.5357F, -0.3123F, 0.6852F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.4212F, -0.7096F, 0.1047F, 0.0F, 0.0F));

		PartDefinition neck1 = chest1.addOrReplaceChild("neck1", CubeListBuilder.create().texOffs(40, 150).addBox(-0.0357F, -1.3877F, -1.1802F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4982F, -0.0053F, 0.2467F, -0.1362F, -0.0787F));

		PartDefinition cube_r25 = neck1.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(84, 138).addBox(-0.5357F, -0.9F, -1.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4445F, -0.5867F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck5 = neck1.addOrReplaceChild("neck5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.4445F, -1.9867F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r26 = neck5.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(56, 119).addBox(-0.0357F, -1.1F, -0.1F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.719F, -1.614F, 0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r27 = neck5.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(120, 138).addBox(-0.5357F, -0.9F, -2.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.4F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck = neck5.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1358F, -1.6905F, -0.1135F, -0.0872F, 0.0023F));

		PartDefinition cube_r28 = neck.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(132, 31).addBox(-0.5357F, -0.8259F, -3.0016F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1044F, -0.0591F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r29 = neck.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(56, 115).addBox(-0.0357F, -0.9F, -1.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.3475F, -1.2722F, -0.1571F, 0.0F, 0.0F));

		PartDefinition neck2 = neck.addOrReplaceChild("neck2", CubeListBuilder.create().texOffs(136, 116).addBox(-0.5357F, -0.8178F, -1.9187F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.6562F, -3.0807F, -0.6867F, -0.0246F, -0.036F));

		PartDefinition cube_r30 = neck2.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(27, 129).addBox(0.0F, -0.9F, -1.3F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -0.9759F, -0.3943F, 0.0349F, 0.0F, 0.0F));

		PartDefinition neck3 = neck2.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.7476F, -1.9614F, 0.072F, -0.1226F, -0.0634F));

		PartDefinition cube_r31 = neck3.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(27, 125).addBox(0.0F, -1.325F, -0.6F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, 0.1034F, -1.3168F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r32 = neck3.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(131, 133).addBox(-0.5357F, -0.3F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 0.202F, -0.4517F, -0.0873F, 0.0F, 0.0F));

		PartDefinition neck4 = neck3.addOrReplaceChild("neck4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.25F, -2.95F, 0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r33 = neck4.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(68, 142).addBox(0.0F, -1.0F, -0.6F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, 0.1034F, -0.3168F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r34 = neck4.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(148, 45).addBox(-0.5357F, -0.3F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.202F, -0.4517F, -0.0873F, 0.0F, 0.0F));

		PartDefinition head = neck4.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.0461F, -0.8478F, 1.0647F, 0.0F, 0.0F));

		PartDefinition cube_r35 = head.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(135, 109).addBox(-1.0F, -0.6F, -0.125F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.0357F, -1.9264F, -2.2139F, -0.9338F, 0.0F, 0.0F));

		PartDefinition cube_r36 = head.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(51, 123).addBox(-1.0F, -1.1F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.0357F, -2.1718F, 0.7991F, -1.5621F, 0.0F, 0.0F));

		PartDefinition cube_r37 = head.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(134, 46).addBox(-1.0F, -1.25F, -1.85F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.0357F, -0.3034F, 1.5161F, -0.8639F, 0.0F, 0.0F));

		PartDefinition cube_r38 = head.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(106, 139).addBox(-1.0F, 0.2F, 0.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.0357F, 0.0518F, 0.9124F, -3.0543F, 0.0F, 0.0F));

		PartDefinition cube_r39 = head.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(113, 127).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.0357F, -0.3708F, 1.8187F, 1.8151F, 0.0F, 0.0F));

		PartDefinition cube_r40 = head.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(113, 121).addBox(-1.0F, -0.875F, -1.375F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.0357F, -2.2646F, -0.6138F, 2.8536F, 0.0F, 0.0F));

		PartDefinition cube_r41 = head.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(84, 127).addBox(-1.0F, -1.025F, -0.55F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -0.2735F, -1.5233F, 1.7628F, 0.0F, 0.0F));

		PartDefinition cube_r42 = head.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(41, 98).addBox(-0.5F, -0.275F, -7.725F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(-0.0357F, -2.3359F, -5.1406F, -0.3534F, 0.0F, 0.0F));

		PartDefinition cube_r43 = head.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(82, 133).addBox(-0.5F, -0.7F, -2.6F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(-0.0357F, -0.8046F, -3.2761F, -0.5105F, 0.0F, 0.0F));

		PartDefinition cube_r44 = head.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(61, 146).addBox(-0.5F, -0.875F, -0.775F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, -1.9228F, 2.9936F, 0.9425F, 0.0F, 0.0F));

		PartDefinition cube_r45 = head.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(146, 136).addBox(-0.5F, -0.575F, -0.875F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -2.173F, 3.1592F, -0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r46 = head.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(82, 146).addBox(-0.5F, -0.175F, -0.175F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, -2.8659F, 3.5714F, -1.5882F, 0.0F, 0.0F));

		PartDefinition cube_r47 = head.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(0, 140).addBox(-0.5F, -2.8449F, -0.8403F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(-0.0357F, -3.4364F, 2.3272F, 2.7576F, 0.0F, 0.0F));

		PartDefinition cube_r48 = head.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(0, 140).addBox(-0.5F, -2.8449F, -0.1403F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(-0.0357F, -3.4364F, 2.3272F, 2.8623F, 0.0F, 0.0F));

		PartDefinition cube_r49 = head.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(135, 75).addBox(-0.5F, -2.3199F, -1.2653F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(-0.0357F, -3.4077F, 2.2626F, 2.7751F, 0.0F, 0.0F));

		PartDefinition cube_r50 = head.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(147, 22).addBox(-0.5F, -1.5576F, -0.2715F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(-0.0357F, -3.4077F, 2.2626F, -2.0246F, 0.0F, 0.0F));

		PartDefinition cube_r51 = head.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(76, 148).addBox(-0.5F, -0.9143F, -1.6035F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(-0.0357F, -3.4077F, 2.2626F, 1.6406F, 0.0F, 0.0F));

		PartDefinition cube_r52 = head.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(40, 129).addBox(-1.0F, -2.0F, -2.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.0357F, -3.4847F, 2.2478F, 1.2915F, 0.0F, 0.0F));

		PartDefinition cube_r53 = head.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(127, 116).addBox(-1.0F, -2.0F, -2.125F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -4.1687F, 0.3685F, 1.4835F, 0.0F, 0.0F));

		PartDefinition cube_r54 = head.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(111, 146).addBox(-0.5F, 0.55F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F))
				.texOffs(97, 146).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.0357F, -9.879F, -23.4117F, -1.9024F, 0.0F, 0.0F));

		PartDefinition cube_r55 = head.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(141, 138).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.0357F, -9.2698F, -21.8246F, -1.9373F, 0.0F, 0.0F));

		PartDefinition cube_r56 = head.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(41, 134).addBox(-0.5F, 2.0F, -0.65F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -5.7423F, -14.794F, -1.9722F, 0.0F, 0.0F));

		PartDefinition cube_r57 = head.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(0, 131).addBox(-0.5F, -3.5F, -0.925F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.144F)), PartPose.offsetAndRotation(-0.0357F, -5.7423F, -14.794F, -1.885F, 0.0F, 0.0F));

		PartDefinition cube_r58 = head.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(22, 125).addBox(-0.5F, -0.8956F, -0.7602F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.0357F, -4.0459F, -7.0694F, -1.7541F, 0.0F, 0.0F));

		PartDefinition cube_r59 = head.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(96, 135).addBox(-0.5F, -0.0913F, -0.2115F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.0357F, -4.1057F, -1.567F, -1.6668F, 0.0F, 0.0F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0007F, 0.3627F, -1.3842F, -0.1954F, -0.0007F, -0.0012F));

		PartDefinition cube_r60 = jaw.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(148, 11).mirror().addBox(-0.0722F, 0.548F, -0.829F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(148, 17).mirror().addBox(-0.0722F, 1.248F, -0.829F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.9841F, -0.0582F, -3.4915F, 1.6854F, -0.029F, -0.0041F));

		PartDefinition cube_r61 = jaw.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(148, 14).mirror().addBox(-0.0722F, -0.1345F, -0.1527F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.9841F, -0.0582F, -3.4915F, 0.1669F, -0.029F, -0.0041F));

		PartDefinition cube_r62 = jaw.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(136, 12).mirror().addBox(-0.0748F, -0.8258F, -1.8643F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(132, 41).mirror().addBox(-0.0748F, -0.4258F, -1.8643F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.9841F, 0.5918F, -3.2915F, 0.2326F, -0.0638F, -0.0046F));

		PartDefinition cube_r63 = jaw.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(0, 125).mirror().addBox(-0.5F, -0.175F, -3.85F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.4449F, 0.351F, -5.0788F, 0.2762F, -0.0638F, -0.0046F));

		PartDefinition cube_r64 = jaw.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(112, 113).mirror().addBox(0.0345F, -0.212F, -5.6129F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9841F, 0.4168F, -5.0915F, 0.2673F, -0.0291F, -0.0041F));

		PartDefinition cube_r65 = jaw.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(80, 120).mirror().addBox(0.1894F, -0.4004F, -4.9506F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-0.9841F, 2.0168F, -10.1915F, 0.2586F, -0.029F, -0.0046F));

		PartDefinition cube_r66 = jaw.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(63, 142).mirror().addBox(0.1894F, -1.0219F, 1.672F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(142, 75).mirror().addBox(0.1894F, -1.0219F, 0.472F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(84, 142).mirror().addBox(0.1894F, -0.9218F, -0.328F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(89, 142).mirror().addBox(0.1894F, -1.1218F, -1.128F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(148, 31).mirror().addBox(0.1894F, -0.8219F, -2.028F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(148, 34).mirror().addBox(0.1894F, -0.8468F, -3.128F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.9841F, 2.0168F, -10.1915F, 0.2411F, -0.029F, -0.0046F));

		PartDefinition cube_r67 = jaw.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(145, 132).mirror().addBox(0.1894F, -1.3119F, -4.0471F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(146, 37).mirror().addBox(0.1894F, -1.2619F, -5.0471F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.9841F, 2.0168F, -10.1915F, 0.3284F, -0.029F, -0.0046F));

		PartDefinition cube_r68 = jaw.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(46, 142).mirror().addBox(0.1043F, -0.6458F, -0.2118F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.8086F, 3.636F, -16.6851F, 0.1958F, 0.0262F, -0.3533F));

		PartDefinition cube_r69 = jaw.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(5, 140).mirror().addBox(-0.4322F, -1.8109F, -1.657F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.1308F, 4.6736F, -19.6689F, 0.2488F, 0.0887F, -0.4018F));

		PartDefinition cube_r70 = jaw.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(10, 145).mirror().addBox(-0.5F, -0.6F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.3275F, 3.567F, -18.0396F, 0.2883F, 0.1038F, -0.3918F));

		PartDefinition cube_r71 = jaw.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(142, 101).mirror().addBox(-0.3081F, -2.0963F, -3.1008F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.1308F, 4.6736F, -19.6689F, 0.291F, 0.2509F, -0.3697F));

		PartDefinition cube_r72 = jaw.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(140, 90).mirror().addBox(-2.121F, -3.91F, -4.7597F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.1308F, 4.6736F, -19.6689F, 0.3691F, -0.2452F, -0.3221F));

		PartDefinition cube_r73 = jaw.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(15, 145).mirror().addBox(-1.5956F, -2.5957F, -4.4328F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.1308F, 4.6736F, -19.6689F, 0.2793F, -0.115F, -0.308F));

		PartDefinition cube_r74 = jaw.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(140, 56).mirror().addBox(-2.9123F, -4.5565F, -4.594F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.1308F, 4.6736F, -19.6689F, 0.5632F, -0.4101F, -0.3826F));

		PartDefinition cube_r75 = jaw.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(41, 115).mirror().addBox(0.3274F, -0.1681F, -5.8984F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9841F, 3.0168F, -14.7915F, 0.276F, -0.0289F, -0.0052F));

		PartDefinition cube_r76 = jaw.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(119, 31).mirror().addBox(0.4566F, -0.1596F, -2.5966F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9841F, 4.8918F, -22.8915F, 0.0491F, 0.0054F, 0.0011F));

		PartDefinition cube_r77 = jaw.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(127, 138).mirror().addBox(-1.962F, 0.1873F, -5.3894F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-0.1308F, 4.6736F, -19.6689F, -0.0073F, -0.253F, 0.0416F));

		PartDefinition cube_r78 = jaw.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(117, 149).mirror().addBox(-0.5551F, 0.1347F, -4.1211F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.1308F, 4.6736F, -19.6689F, -0.0054F, 0.1348F, -0.0207F));

		PartDefinition cube_r79 = jaw.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(125, 12).mirror().addBox(-0.3514F, -0.465F, -3.5833F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-0.1308F, 4.6736F, -19.6689F, 0.17F, 0.1847F, -0.0081F));

		PartDefinition cube_r80 = jaw.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(134, 138).mirror().addBox(-1.962F, 1.0019F, -5.162F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.1308F, 4.6736F, -19.6689F, -0.1643F, -0.253F, 0.0416F));

		PartDefinition cube_r81 = jaw.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(136, 16).mirror().addBox(-1.421F, 1.4078F, -5.162F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.1308F, 4.6736F, -19.6689F, -0.2242F, -0.2022F, 0.3053F));

		PartDefinition cube_r82 = jaw.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(51, 127).mirror().addBox(-0.3514F, 0.1087F, -3.641F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.1308F, 4.6736F, -19.6689F, 0.0915F, 0.1847F, -0.0081F));

		PartDefinition cube_r83 = jaw.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(5, 136).mirror().addBox(0.3052F, -0.0033F, -3.6527F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.1308F, 4.6736F, -19.6689F, 0.1974F, 0.1401F, 0.5627F));

		PartDefinition cube_r84 = jaw.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(147, 104).mirror().addBox(0.1571F, -3.4611F, -2.5341F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.1308F, 4.6736F, -19.6689F, 1.2751F, 0.0933F, 0.5683F));

		PartDefinition cube_r85 = jaw.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(122, 149).mirror().addBox(-0.5551F, 0.5736F, -4.0837F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-0.1308F, 4.6736F, -19.6689F, -0.049F, 0.1348F, -0.0207F));

		PartDefinition cube_r86 = jaw.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(49, 148).mirror().addBox(-0.1729F, 0.6299F, -4.0837F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.1308F, 4.6736F, -19.6689F, -0.0122F, 0.1429F, 0.2435F));

		PartDefinition cube_r87 = jaw.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(67, 133).mirror().addBox(0.3274F, -1.6844F, 0.4675F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(-0.9841F, 3.0168F, -14.7915F, -1.3209F, -0.0289F, -0.0052F));

		PartDefinition cube_r88 = jaw.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(135, 56).mirror().addBox(-0.5F, -5.0F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.1123F, 4.4837F, -16.0554F, -1.286F, -0.0289F, -0.0052F));

		PartDefinition cube_r89 = jaw.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(142, 64).mirror().addBox(0.1894F, 1.4112F, 0.1107F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9841F, 2.0168F, -10.1915F, -1.2555F, -0.029F, -0.0046F));

		PartDefinition cube_r90 = jaw.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(136, 8).mirror().addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.155F)).mirror(false), PartPose.offsetAndRotation(-0.6264F, 0.241F, -1.0795F, 2.942F, -0.0291F, -0.0016F));

		PartDefinition cube_r91 = jaw.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(140, 85).mirror().addBox(-0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.6098F, 0.6664F, -1.6236F, -1.3515F, -0.0291F, -0.0016F));

		PartDefinition cube_r92 = jaw.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(73, 132).mirror().addBox(-0.077F, -0.0663F, -2.0501F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9841F, 0.5918F, -3.2915F, 0.2586F, -0.064F, -0.0021F));

		PartDefinition cube_r93 = jaw.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(113, 132).mirror().addBox(0.1841F, 0.1856F, -2.5202F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9841F, 2.0168F, -10.1915F, 0.2804F, -0.0292F, -0.0021F));

		PartDefinition cube_r94 = jaw.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(77, 98).mirror().addBox(0.0326F, 0.4059F, -5.1586F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9841F, 0.4168F, -5.0915F, 0.2629F, -0.0292F, -0.0016F));

		PartDefinition cube_r95 = jaw.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(142, 105).mirror().addBox(-0.6613F, 0.1791F, 2.7016F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.0328F, 1.5491F, -4.4105F, 0.0607F, -0.0525F, 0.005F));

		PartDefinition cube_r96 = jaw.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(124, 127).mirror().addBox(-0.2306F, -0.1171F, -1.1202F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.0328F, 1.5491F, -4.4105F, -0.0428F, -0.2092F, -0.0047F));

		PartDefinition cube_r97 = jaw.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(116, 146).mirror().addBox(-0.3496F, -4.7509F, -2.8459F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.1308F, 4.6736F, -19.6689F, 1.2274F, 0.064F, 0.0041F));

		PartDefinition cube_r98 = jaw.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(101, 141).mirror().addBox(-0.5F, -0.15F, -0.8F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.0884F, 5.0103F, -16.7866F, -1.3384F, -0.0289F, -0.0052F));

		PartDefinition cube_r99 = jaw.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(113, 141).mirror().addBox(-0.5F, -0.85F, -0.8F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.0063F, 5.6547F, -19.5102F, -1.3384F, -0.0289F, -0.0052F));

		PartDefinition cube_r100 = jaw.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(39, 146).mirror().addBox(-0.5F, -0.15F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(0.0522F, 6.2124F, -21.4326F, -1.478F, -0.0289F, -0.0052F));

		PartDefinition cube_r101 = jaw.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(146, 41).mirror().addBox(-0.5F, -0.15F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(132, 151).mirror().addBox(-0.5F, 1.55F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(0.1019F, 6.3696F, -23.1246F, -1.8271F, -0.0289F, -0.0052F));

		PartDefinition cube_r102 = jaw.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(94, 142).mirror().addBox(-0.3322F, -1.5817F, -0.7729F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.1308F, 4.6736F, -19.6689F, 0.2052F, 0.0887F, -0.4018F));

		PartDefinition cube_r103 = jaw.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(106, 143).mirror().addBox(-0.3081F, -1.8774F, -2.5659F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.1308F, 4.6736F, -19.6689F, 0.1862F, 0.2509F, -0.3697F));

		PartDefinition cube_r104 = jaw.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(140, 80).mirror().addBox(-1.7799F, -5.5515F, -4.7584F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.1308F, 4.6736F, -19.6689F, 0.7612F, -0.1941F, -0.3535F));

		PartDefinition cube_r105 = jaw.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(116, 146).addBox(-0.6504F, -4.7509F, -2.8459F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.0607F, 4.6736F, -19.6689F, 1.2274F, -0.064F, -0.0041F));

		PartDefinition cube_r106 = jaw.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(124, 127).addBox(0.2306F, -0.1171F, -1.1202F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0372F, 1.5491F, -4.4105F, -0.0428F, 0.2092F, 0.0047F));

		PartDefinition cube_r107 = jaw.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(142, 105).addBox(0.6613F, 0.1791F, 2.7016F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0372F, 1.5491F, -4.4105F, 0.0607F, 0.0525F, -0.005F));

		PartDefinition cube_r108 = jaw.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(77, 98).addBox(-1.0326F, 0.4059F, -5.1586F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9141F, 0.4168F, -5.0915F, 0.2629F, 0.0292F, 0.0016F));

		PartDefinition cube_r109 = jaw.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(113, 132).addBox(-1.1841F, 0.1856F, -2.5202F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9141F, 2.0168F, -10.1915F, 0.2804F, 0.0292F, 0.0021F));

		PartDefinition cube_r110 = jaw.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(73, 132).addBox(-0.923F, -0.0663F, -2.0501F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 0.5918F, -3.2915F, 0.2586F, 0.064F, 0.0021F));

		PartDefinition cube_r111 = jaw.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(140, 85).addBox(-0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.5398F, 0.6664F, -1.6236F, -1.3515F, 0.0291F, 0.0016F));

		PartDefinition cube_r112 = jaw.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(136, 8).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(0.5564F, 0.241F, -1.0795F, 2.942F, 0.0291F, 0.0016F));

		PartDefinition cube_r113 = jaw.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(148, 17).addBox(-0.9278F, 1.248F, -0.829F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F))
				.texOffs(148, 11).addBox(-0.9278F, 0.548F, -0.829F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, -0.0582F, -3.4915F, 1.6854F, 0.029F, 0.0041F));

		PartDefinition cube_r114 = jaw.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(142, 64).addBox(-1.1894F, 1.4112F, 0.1107F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 2.0168F, -10.1915F, -1.2555F, 0.029F, 0.0046F));

		PartDefinition cube_r115 = jaw.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(132, 151).addBox(-0.5F, 1.55F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F))
				.texOffs(146, 41).addBox(-0.5F, -0.15F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.1719F, 6.3696F, -23.1246F, -1.8271F, 0.0289F, 0.0052F));

		PartDefinition cube_r116 = jaw.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(39, 146).addBox(-0.5F, -0.15F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.1222F, 6.2124F, -21.4326F, -1.478F, 0.0289F, 0.0052F));

		PartDefinition cube_r117 = jaw.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(113, 141).addBox(-0.5F, -0.85F, -0.8F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.0637F, 5.6547F, -19.5102F, -1.3384F, 0.0289F, 0.0052F));

		PartDefinition cube_r118 = jaw.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(101, 141).addBox(-0.5F, -0.15F, -0.8F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.0184F, 5.0103F, -16.7866F, -1.3384F, 0.0289F, 0.0052F));

		PartDefinition cube_r119 = jaw.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(135, 56).addBox(-0.5F, -5.0F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.0422F, 4.4837F, -16.0554F, -1.286F, 0.0289F, 0.0052F));

		PartDefinition cube_r120 = jaw.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(67, 133).addBox(-1.3274F, -1.6844F, 0.4675F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(0.9141F, 3.0168F, -14.7915F, -1.3209F, 0.0289F, 0.0052F));

		PartDefinition cube_r121 = jaw.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(49, 148).addBox(-0.8271F, 0.6299F, -4.0837F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.0607F, 4.6736F, -19.6689F, -0.0122F, -0.1429F, -0.2435F));

		PartDefinition cube_r122 = jaw.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(122, 149).addBox(-0.4449F, 0.5736F, -4.0837F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(0.0607F, 4.6736F, -19.6689F, -0.049F, -0.1348F, 0.0207F));

		PartDefinition cube_r123 = jaw.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(147, 104).addBox(-1.1571F, -3.4611F, -2.5341F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.0607F, 4.6736F, -19.6689F, 1.2751F, -0.0933F, -0.5683F));

		PartDefinition cube_r124 = jaw.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(5, 136).addBox(-1.3052F, -0.0033F, -3.6527F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.0607F, 4.6736F, -19.6689F, 0.1974F, -0.1401F, -0.5627F));

		PartDefinition cube_r125 = jaw.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(51, 127).addBox(-0.6486F, 0.1087F, -3.641F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.0607F, 4.6736F, -19.6689F, 0.0915F, -0.1847F, 0.0081F));

		PartDefinition cube_r126 = jaw.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(136, 16).addBox(0.421F, 1.4078F, -5.162F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.0607F, 4.6736F, -19.6689F, -0.2242F, 0.2022F, -0.3053F));

		PartDefinition cube_r127 = jaw.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(134, 138).addBox(0.962F, 1.0019F, -5.162F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.0607F, 4.6736F, -19.6689F, -0.1643F, 0.253F, -0.0416F));

		PartDefinition cube_r128 = jaw.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(125, 12).addBox(-0.6486F, -0.465F, -3.5833F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(0.0607F, 4.6736F, -19.6689F, 0.17F, -0.1847F, 0.0081F));

		PartDefinition cube_r129 = jaw.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(117, 149).addBox(-0.4449F, 0.1347F, -4.1211F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.0607F, 4.6736F, -19.6689F, -0.0054F, -0.1348F, 0.0207F));

		PartDefinition cube_r130 = jaw.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(127, 138).addBox(0.962F, 0.1873F, -5.3894F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(0.0607F, 4.6736F, -19.6689F, -0.0073F, 0.253F, -0.0416F));

		PartDefinition cube_r131 = jaw.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(119, 31).addBox(-1.4566F, -0.1596F, -2.5966F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 4.8918F, -22.8915F, 0.0491F, -0.0054F, -0.0011F));

		PartDefinition cube_r132 = jaw.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(41, 115).addBox(-1.3274F, -0.1681F, -5.8984F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 3.0168F, -14.7915F, 0.276F, 0.0289F, 0.0052F));

		PartDefinition cube_r133 = jaw.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(140, 80).addBox(0.7799F, -5.5515F, -4.7584F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.0607F, 4.6736F, -19.6689F, 0.7612F, 0.1941F, 0.3535F));

		PartDefinition cube_r134 = jaw.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(140, 56).addBox(1.9123F, -4.5565F, -4.594F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.0607F, 4.6736F, -19.6689F, 0.5632F, 0.4101F, 0.3826F));

		PartDefinition cube_r135 = jaw.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(15, 145).addBox(0.5956F, -2.5957F, -4.4328F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.0607F, 4.6736F, -19.6689F, 0.2793F, 0.115F, 0.308F));

		PartDefinition cube_r136 = jaw.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(140, 90).addBox(1.121F, -3.91F, -4.7597F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.0607F, 4.6736F, -19.6689F, 0.3691F, 0.2452F, 0.3221F));

		PartDefinition cube_r137 = jaw.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(106, 143).addBox(-0.6919F, -1.8774F, -2.5659F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.0607F, 4.6736F, -19.6689F, 0.1862F, -0.2509F, 0.3697F));

		PartDefinition cube_r138 = jaw.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(142, 101).addBox(-0.6919F, -2.0963F, -3.1008F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.0607F, 4.6736F, -19.6689F, 0.291F, -0.2509F, 0.3697F));

		PartDefinition cube_r139 = jaw.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(10, 145).addBox(-0.5F, -0.6F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.2575F, 3.567F, -18.0396F, 0.2883F, -0.1038F, 0.3918F));

		PartDefinition cube_r140 = jaw.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(94, 142).addBox(-0.6678F, -1.5817F, -0.7729F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.0607F, 4.6736F, -19.6689F, 0.2052F, -0.0887F, 0.4018F));

		PartDefinition cube_r141 = jaw.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(5, 140).addBox(-0.5678F, -1.8109F, -1.657F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.0607F, 4.6736F, -19.6689F, 0.2488F, -0.0887F, 0.4018F));

		PartDefinition cube_r142 = jaw.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(46, 142).addBox(-1.1043F, -0.6458F, -0.2118F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.7386F, 3.636F, -16.6851F, 0.1958F, -0.0262F, 0.3533F));

		PartDefinition cube_r143 = jaw.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(146, 37).addBox(-1.1894F, -1.2619F, -5.0471F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(145, 132).addBox(-1.1894F, -1.3119F, -4.0471F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, 2.0168F, -10.1915F, 0.3284F, 0.029F, 0.0046F));

		PartDefinition cube_r144 = jaw.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(148, 34).addBox(-1.1894F, -0.8468F, -3.128F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(148, 31).addBox(-1.1894F, -0.8219F, -2.028F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(89, 142).addBox(-1.1894F, -1.1218F, -1.128F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(84, 142).addBox(-1.1894F, -0.9218F, -0.328F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(142, 75).addBox(-1.1894F, -1.0219F, 0.472F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(63, 142).addBox(-1.1894F, -1.0219F, 1.672F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, 2.0168F, -10.1915F, 0.2411F, 0.029F, 0.0046F));

		PartDefinition cube_r145 = jaw.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(80, 120).addBox(-1.1894F, -0.4004F, -4.9506F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(0.9141F, 2.0168F, -10.1915F, 0.2586F, 0.029F, 0.0046F));

		PartDefinition cube_r146 = jaw.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(112, 113).addBox(-1.0345F, -0.212F, -5.6129F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 0.4168F, -5.0915F, 0.2673F, 0.0291F, 0.0041F));

		PartDefinition cube_r147 = jaw.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(0, 125).addBox(-0.5F, -0.175F, -3.85F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.3749F, 0.351F, -5.0788F, 0.2762F, 0.0638F, 0.0046F));

		PartDefinition cube_r148 = jaw.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(132, 41).addBox(-0.9252F, -0.4258F, -1.8643F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.148F))
				.texOffs(136, 12).addBox(-0.9252F, -0.8258F, -1.8643F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 0.5918F, -3.2915F, 0.2326F, 0.0638F, 0.0046F));

		PartDefinition cube_r149 = jaw.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(148, 14).addBox(-0.9278F, -0.1345F, -0.1527F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.9141F, -0.0582F, -3.4915F, 0.1669F, 0.029F, 0.0041F));

		PartDefinition leftFace = head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3693F, -11.215F, -33.8902F, 0.0F, 0.0175F, 0.0F));

		PartDefinition cube_r150 = leftFace.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(150, 90).addBox(-0.5175F, -0.0552F, -0.894F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F))
				.texOffs(101, 150).addBox(-0.2425F, -0.0552F, -0.894F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.2432F, 8.7328F, 33.6756F, 2.7751F, -0.026F, -0.0034F));

		PartDefinition cube_r151 = leftFace.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(87, 146).addBox(-0.5F, -0.2F, -0.875F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.4513F, 8.4664F, 35.5463F, -1.3439F, -0.026F, -0.0034F));

		PartDefinition cube_r152 = leftFace.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(92, 146).addBox(-0.5F, -0.25F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.4513F, 8.4664F, 35.5463F, -0.3403F, -0.026F, -0.0034F));

		PartDefinition cube_r153 = leftFace.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(71, 146).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4659F, 8.977F, 35.3201F, 0.9251F, -0.026F, -0.0034F));

		PartDefinition cube_r154 = leftFace.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(23, 134).addBox(-0.475F, -0.4313F, -1.5119F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.55F, 10.6739F, 33.8952F, 0.24F, -0.013F, -0.0011F));

		PartDefinition cube_r155 = leftFace.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(150, 87).addBox(-0.475F, -0.4999F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.5432F, 10.2986F, 34.3816F, 1.4574F, -0.013F, -0.0011F));

		PartDefinition cube_r156 = leftFace.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(66, 146).addBox(-0.475F, -0.0185F, -1.2838F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F))
				.texOffs(147, 60).addBox(-0.5F, -0.0185F, -1.4837F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.306F)), PartPose.offsetAndRotation(0.55F, 10.6739F, 33.8952F, 2.9409F, -0.013F, -0.0011F));

		PartDefinition cube_r157 = leftFace.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(106, 135).addBox(-0.475F, -0.7027F, -1.1762F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F))
				.texOffs(147, 63).addBox(-0.475F, -0.7027F, -1.5762F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.55F, 10.6739F, 33.8952F, 0.4407F, -0.013F, -0.0011F));

		PartDefinition cube_r158 = leftFace.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(121, 146).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4798F, 9.4578F, 34.9632F, 2.2341F, -0.026F, -0.0034F));

		PartDefinition cube_r159 = leftFace.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(147, 95).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4903F, 9.8229F, 34.491F, -2.7576F, -0.026F, -0.0034F));

		PartDefinition cube_r160 = leftFace.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(136, 148).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5114F, 10.0533F, 33.9414F, -1.4311F, -0.026F, -0.0034F));

		PartDefinition cube_r161 = leftFace.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(107, 149).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5483F, 9.7098F, 32.2436F, 2.1032F, -0.026F, -0.0034F));

		PartDefinition cube_r162 = leftFace.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(102, 147).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.5357F, 10.0053F, 32.7657F, 1.056F, -0.026F, -0.0034F));

		PartDefinition cube_r163 = leftFace.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(150, 56).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5209F, 10.1301F, 33.3524F, -0.2094F, -0.026F, -0.0034F));

		PartDefinition cube_r164 = leftFace.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(56, 146).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4667F, 7.5529F, 34.8329F, -1.9896F, -0.026F, -0.0034F));

		PartDefinition cube_r165 = leftFace.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(147, 107).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4667F, 7.5529F, 34.8329F, 2.9758F, -0.026F, -0.0034F));

		PartDefinition cube_r166 = leftFace.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(147, 50).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(141, 148).addBox(-0.5F, -1.0F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.4817F, 7.4539F, 34.2413F, 1.6407F, -0.026F, -0.0034F));

		PartDefinition cube_r167 = leftFace.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(118, 142).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.4964F, 7.5153F, 33.4498F, 0.6545F, -0.026F, -0.0034F));

		PartDefinition cube_r168 = leftFace.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(146, 139).addBox(-0.5F, 0.0F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F))
				.texOffs(126, 146).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5131F, 7.8764F, 32.9729F, -0.6894F, -0.026F, -0.0034F));

		PartDefinition cube_r169 = leftFace.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(135, 64).addBox(-0.5F, -0.825F, -0.925F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.209F)), PartPose.offsetAndRotation(0.5022F, 8.8792F, 33.6397F, -1.2566F, -0.026F, -0.0034F));

		PartDefinition cube_r170 = leftFace.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(148, 142).addBox(-0.5F, -0.275F, -0.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5217F, 9.1334F, 32.9216F, -1.7366F, -0.026F, -0.0034F));

		PartDefinition cube_r171 = leftFace.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(131, 148).addBox(-0.378F, -6.042F, 2.6484F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.2887F, 8.9291F, 28.5233F, 1.7044F, -0.0097F, -0.0695F));

		PartDefinition cube_r172 = leftFace.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(148, 116).addBox(-0.3324F, -1.2422F, 0.244F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.3336F, 7.1093F, 32.3232F, -2.7689F, 0.0467F, 0.0202F));

		PartDefinition cube_r173 = leftFace.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(142, 50).addBox(-0.3637F, -1.8618F, -1.4062F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.3336F, 7.1093F, 32.3232F, 1.1065F, 0.1195F, -0.064F));

		PartDefinition cube_r174 = leftFace.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(142, 109).addBox(-0.3583F, -2.1445F, -0.9197F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.3336F, 7.1093F, 32.3232F, 1.4116F, 0.1134F, -0.0757F));

		PartDefinition cube_r175 = leftFace.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(19, 139).addBox(-0.5452F, -3.8081F, -0.1744F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.3336F, 7.169F, 26.8208F, 1.399F, -0.0165F, -0.0606F));

		PartDefinition cube_r176 = leftFace.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(79, 138).addBox(-0.5933F, -5.7191F, -0.7974F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.3336F, 7.1093F, 32.3232F, 1.4685F, -0.0081F, -0.0599F));

		PartDefinition cube_r177 = leftFace.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(117, 39).addBox(-0.3701F, -0.6192F, -0.3073F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.2887F, 8.9291F, 28.5233F, 2.7865F, -0.0074F, -0.0692F));

		PartDefinition cube_r178 = leftFace.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(136, 27).addBox(-0.4004F, -1.3256F, 5.1816F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.2887F, 8.9291F, 28.5233F, 2.6557F, -0.0132F, -0.0698F));

		PartDefinition cube_r179 = leftFace.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(147, 101).addBox(-0.3468F, -1.5236F, -1.0095F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F))
				.texOffs(147, 98).addBox(-0.3468F, -1.5236F, -1.6095F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.2887F, 10.3291F, 31.1233F, -3.044F, 0.0279F, -0.0121F));

		PartDefinition cube_r180 = leftFace.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(148, 28).addBox(-0.3468F, -1.1502F, -1.0469F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.195F)), PartPose.offsetAndRotation(0.2887F, 10.3291F, 31.1233F, 2.672F, 0.0279F, -0.0121F));

		PartDefinition cube_r181 = leftFace.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(148, 25).addBox(-0.3468F, -1.1085F, -0.3201F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.2887F, 10.3291F, 31.1233F, -2.564F, 0.0279F, -0.0121F));

		PartDefinition cube_r182 = leftFace.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(147, 75).addBox(-0.3431F, -0.5952F, -0.3789F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.2887F, 10.3291F, 31.1233F, -2.7386F, 0.031F, -0.0468F));

		PartDefinition cube_r183 = leftFace.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(20, 147).addBox(-0.3431F, -0.1655F, -0.6121F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.2887F, 10.3291F, 31.1233F, -2.695F, 0.031F, -0.0468F));

		PartDefinition cube_r184 = leftFace.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(40, 123).addBox(-0.3471F, -0.4796F, -0.895F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.2887F, 10.3291F, 31.1233F, 2.6998F, -0.0267F, -0.0671F));

		PartDefinition cube_r185 = leftFace.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(44, 146).addBox(-0.8237F, -0.8F, -3.3507F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.209F))
				.texOffs(144, 72).addBox(-0.7237F, -0.8F, -3.3507F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.7111F, 3.4473F, 12.9686F, -0.4372F, 0.1563F, 0.4034F));

		PartDefinition cube_r186 = leftFace.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(150, 84).addBox(-0.3933F, -0.6477F, -3.3507F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.7111F, 3.4473F, 12.9686F, -0.4496F, -0.1126F, -0.1469F));

		PartDefinition cube_r187 = leftFace.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(12, 139).addBox(0.2487F, -1.34F, -4.5874F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.7111F, 3.4473F, 12.9686F, -0.2906F, 0.4657F, 0.284F));

		PartDefinition cube_r188 = leftFace.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(136, 20).addBox(0.7129F, -0.5323F, -4.5874F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.7111F, 3.4473F, 12.9686F, -0.4997F, 0.2228F, -0.3145F));

		PartDefinition cube_r189 = leftFace.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(151, 40).addBox(-0.8981F, -0.5248F, -2.9176F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.7111F, 3.4473F, 12.9686F, -0.4955F, -0.2028F, 0.0802F));

		PartDefinition cube_r190 = leftFace.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(72, 141).addBox(-0.9007F, -0.6899F, -0.6628F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.7111F, 3.4473F, 12.9686F, -2.0309F, -0.2057F, 0.0754F));

		PartDefinition cube_r191 = leftFace.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(122, 133).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.209F)), PartPose.offsetAndRotation(0.3468F, 2.6455F, 12.4404F, 2.6878F, 0.0603F, 0.4404F));

		PartDefinition cube_r192 = leftFace.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(125, 18).addBox(-1.171F, -0.2365F, -1.2685F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.7111F, 3.4473F, 12.9686F, 2.6886F, -0.0182F, 0.4786F));

		PartDefinition cube_r193 = leftFace.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(124, 121).addBox(-0.8981F, -0.1325F, -1.2685F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.7111F, 3.4473F, 12.9686F, 2.7333F, -0.2028F, 0.0802F));

		PartDefinition cube_r194 = leftFace.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(58, 142).addBox(0.3117F, -1.8331F, 2.3695F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.7111F, 3.4473F, 12.9686F, 2.5296F, -0.0134F, -0.5144F));

		PartDefinition cube_r195 = leftFace.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(143, 46).addBox(-0.0593F, -4.8024F, 2.7324F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.7111F, 3.4473F, 12.9686F, 1.9131F, -0.1088F, -0.5976F));

		PartDefinition cube_r196 = leftFace.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(143, 26).addBox(0.5367F, -2.8596F, 3.6642F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.7111F, 3.4473F, 12.9686F, 2.4788F, 0.0557F, -0.5392F));

		PartDefinition cube_r197 = leftFace.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(141, 42).addBox(0.5367F, -2.0914F, 3.1886F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.7111F, 3.4473F, 12.9686F, 2.6097F, 0.0557F, -0.5392F));

		PartDefinition cube_r198 = leftFace.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(145, 79).addBox(-0.9393F, -1.0862F, 1.9025F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(145, 56).addBox(-0.9393F, -1.1862F, 1.3025F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.7111F, 3.4473F, 12.9686F, 2.6957F, -0.3151F, -0.1831F));

		PartDefinition cube_r199 = leftFace.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(34, 145).addBox(-0.9393F, -1.0485F, 0.5245F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(29, 145).addBox(-0.9393F, -1.2485F, -0.3755F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.7111F, 3.4473F, 12.9686F, 2.8266F, -0.3151F, -0.1831F));

		PartDefinition cube_r200 = leftFace.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(127, 151).addBox(-0.3726F, -0.6861F, 3.7181F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(74, 151).addBox(-0.3726F, -0.5861F, 5.3181F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(49, 151).addBox(-0.3726F, -0.6861F, 4.6181F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.2887F, 8.9291F, 28.5233F, 2.8651F, -0.0097F, -0.0695F));

		PartDefinition cube_r201 = leftFace.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(138, 144).addBox(-0.4716F, -0.7454F, 5.2975F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(5, 145).addBox(-0.4716F, -1.0204F, 8.1974F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(0, 145).addBox(-0.4716F, -1.0954F, 7.5974F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(143, 144).addBox(-0.4716F, -0.8954F, 7.0974F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(133, 144).addBox(-0.4716F, -0.8454F, 6.2975F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(41, 142).addBox(-0.4716F, -0.8454F, 3.9975F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.3887F, 6.9291F, 21.8233F, 2.8169F, -0.0039F, -0.07F));

		PartDefinition cube_r202 = leftFace.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(144, 128).addBox(-0.4716F, -0.7454F, 2.3974F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.2887F, 6.9291F, 21.8233F, 2.8169F, -0.0039F, -0.07F));

		PartDefinition cube_r203 = leftFace.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(145, 83).addBox(-0.4464F, -0.676F, 0.1269F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.2887F, 6.9291F, 21.8233F, 2.8128F, -0.0133F, -0.0689F));

		PartDefinition cube_r204 = leftFace.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(49, 133).addBox(-0.5F, -0.4F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.2431F, 6.1214F, 22.207F, 2.9771F, 0.0055F, -0.0644F));

		PartDefinition cube_r205 = leftFace.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(97, 113).addBox(0.2637F, 1.2195F, -4.7015F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.199F)), PartPose.offsetAndRotation(-0.3889F, 5.2223F, 12.9686F, 2.7428F, -0.0309F, -0.0626F));

		PartDefinition cube_r206 = leftFace.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(5, 131).addBox(-0.4831F, -0.3173F, 1.5137F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.2887F, 6.9291F, 21.8233F, 2.8084F, -0.0108F, -0.071F));

		PartDefinition cube_r207 = leftFace.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(91, 149).addBox(-0.8F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(96, 149).addBox(-1.4F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.7027F, 7.7303F, 36.1558F, 1.0791F, 0.7888F, -0.4347F));

		PartDefinition cube_r208 = leftFace.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(98, 28).addBox(-0.4831F, 0.1086F, -0.7462F, 1.0F, 1.0F, 9.0F, new CubeDeformation(-0.193F))
				.texOffs(98, 39).addBox(-0.4831F, 0.4336F, -0.5462F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.2887F, 6.9291F, 21.8233F, 2.8258F, -0.0108F, -0.071F));

		PartDefinition cube_r209 = leftFace.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(60, 98).addBox(-0.5F, -0.55F, -1.0F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.1798F, 4.4738F, 17.3097F, 2.782F, -0.0312F, -0.0634F));

		PartDefinition cube_r210 = leftFace.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(135, 121).addBox(-0.4401F, -0.1831F, 5.146F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.2887F, 8.9291F, 28.5233F, 2.8653F, -0.0166F, -0.0699F));

		PartDefinition cube_r211 = leftFace.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(32, 134).addBox(-0.4684F, -0.2745F, -0.2455F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.2887F, 6.9291F, 21.8233F, 2.8131F, -0.0203F, -0.0689F));

		PartDefinition cube_r212 = leftFace.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(140, 98).addBox(-1.8F, -0.15F, -0.85F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.6972F, 10.2138F, 36.472F, -0.4226F, 0.3262F, 0.9198F));

		PartDefinition cube_r213 = leftFace.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(101, 135).addBox(-0.5278F, 1.76F, -0.2114F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.3336F, 7.1093F, 32.3232F, -1.6679F, 0.0681F, -0.0214F));

		PartDefinition cube_r214 = leftFace.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(141, 37).addBox(-0.4011F, -0.1671F, -0.2117F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.3336F, 7.1093F, 32.3232F, -1.6689F, 0.138F, -0.0239F));

		PartDefinition rightFace = head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2979F, -11.215F, -33.8902F, 0.0F, -0.0175F, 0.0F));

		PartDefinition cube_r215 = rightFace.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(150, 90).mirror().addBox(-0.4825F, -0.0552F, -0.894F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)).mirror(false)
				.texOffs(101, 150).mirror().addBox(-0.7575F, -0.0552F, -0.894F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-0.2432F, 8.7328F, 33.6756F, 2.7751F, 0.026F, 0.0034F));

		PartDefinition cube_r216 = rightFace.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(87, 146).mirror().addBox(-0.5F, -0.2F, -0.875F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.4513F, 8.4664F, 35.5463F, -1.3439F, 0.026F, 0.0034F));

		PartDefinition cube_r217 = rightFace.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(92, 146).mirror().addBox(-0.5F, -0.25F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.4513F, 8.4664F, 35.5463F, -0.3403F, 0.026F, 0.0034F));

		PartDefinition cube_r218 = rightFace.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(71, 146).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4659F, 8.977F, 35.3201F, 0.9251F, 0.026F, 0.0034F));

		PartDefinition cube_r219 = rightFace.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(23, 134).mirror().addBox(-0.525F, -0.4313F, -1.5119F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.55F, 10.6739F, 33.8952F, 0.24F, 0.013F, 0.0011F));

		PartDefinition cube_r220 = rightFace.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(150, 87).mirror().addBox(-0.525F, -0.4999F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.5432F, 10.2986F, 34.3816F, 1.4574F, 0.013F, 0.0011F));

		PartDefinition cube_r221 = rightFace.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(66, 146).mirror().addBox(-0.525F, -0.0185F, -1.2838F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false)
				.texOffs(147, 60).mirror().addBox(-0.5F, -0.0185F, -1.4837F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.306F)).mirror(false), PartPose.offsetAndRotation(-0.55F, 10.6739F, 33.8952F, 2.9409F, 0.013F, 0.0011F));

		PartDefinition cube_r222 = rightFace.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(106, 135).mirror().addBox(-0.525F, -0.7027F, -1.1762F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(147, 63).mirror().addBox(-0.525F, -0.7027F, -1.5762F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.55F, 10.6739F, 33.8952F, 0.4407F, 0.013F, 0.0011F));

		PartDefinition cube_r223 = rightFace.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(121, 146).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4798F, 9.4578F, 34.9632F, 2.2341F, 0.026F, 0.0034F));

		PartDefinition cube_r224 = rightFace.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(147, 95).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4903F, 9.8229F, 34.491F, -2.7576F, 0.026F, 0.0034F));

		PartDefinition cube_r225 = rightFace.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(136, 148).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.5114F, 10.0533F, 33.9414F, -1.4311F, 0.026F, 0.0034F));

		PartDefinition cube_r226 = rightFace.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(107, 149).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.5483F, 9.7098F, 32.2436F, 2.1032F, 0.026F, 0.0034F));

		PartDefinition cube_r227 = rightFace.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(102, 147).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 10.0053F, 32.7657F, 1.056F, 0.026F, 0.0034F));

		PartDefinition cube_r228 = rightFace.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(150, 56).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.5209F, 10.1301F, 33.3524F, -0.2094F, 0.026F, 0.0034F));

		PartDefinition cube_r229 = rightFace.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(56, 146).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4667F, 7.5529F, 34.8329F, -1.9896F, 0.026F, 0.0034F));

		PartDefinition cube_r230 = rightFace.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(147, 107).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.4667F, 7.5529F, 34.8329F, 2.9758F, 0.026F, 0.0034F));

		PartDefinition cube_r231 = rightFace.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(147, 50).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(141, 148).mirror().addBox(-0.5F, -1.0F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.4817F, 7.4539F, 34.2413F, 1.6407F, 0.026F, 0.0034F));

		PartDefinition cube_r232 = rightFace.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(118, 142).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.4964F, 7.5153F, 33.4498F, 0.6545F, 0.026F, 0.0034F));

		PartDefinition cube_r233 = rightFace.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(146, 139).mirror().addBox(-0.5F, 0.0F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false)
				.texOffs(126, 146).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.5131F, 7.8764F, 32.9729F, -0.6894F, 0.026F, 0.0034F));

		PartDefinition cube_r234 = rightFace.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(135, 64).mirror().addBox(-0.5F, -0.825F, -0.925F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.209F)).mirror(false), PartPose.offsetAndRotation(-0.5022F, 8.8792F, 33.6397F, -1.2566F, 0.026F, 0.0034F));

		PartDefinition cube_r235 = rightFace.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(148, 142).mirror().addBox(-0.5F, -0.275F, -0.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.5217F, 9.1334F, 32.9216F, -1.7366F, 0.026F, 0.0034F));

		PartDefinition cube_r236 = rightFace.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(131, 148).mirror().addBox(-0.622F, -6.042F, 2.6484F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.2887F, 8.9291F, 28.5233F, 1.7044F, 0.0097F, 0.0695F));

		PartDefinition cube_r237 = rightFace.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(148, 116).mirror().addBox(-0.6676F, -1.2422F, 0.244F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.3336F, 7.1093F, 32.3232F, -2.7689F, -0.0467F, -0.0202F));

		PartDefinition cube_r238 = rightFace.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(142, 50).mirror().addBox(-0.6363F, -1.8618F, -1.4062F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.3336F, 7.1093F, 32.3232F, 1.1065F, -0.1195F, 0.064F));

		PartDefinition cube_r239 = rightFace.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(142, 109).mirror().addBox(-0.6417F, -2.1445F, -0.9197F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.3336F, 7.1093F, 32.3232F, 1.4116F, -0.1134F, 0.0757F));

		PartDefinition cube_r240 = rightFace.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(19, 139).mirror().addBox(-0.4548F, -3.8081F, -0.1744F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.3336F, 7.169F, 26.8208F, 1.399F, 0.0165F, 0.0606F));

		PartDefinition cube_r241 = rightFace.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(79, 138).mirror().addBox(-0.4068F, -5.7191F, -0.7974F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.3336F, 7.1093F, 32.3232F, 1.4685F, 0.0081F, 0.0599F));

		PartDefinition cube_r242 = rightFace.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(117, 39).mirror().addBox(-0.6299F, -0.6192F, -0.3073F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.2887F, 8.9291F, 28.5233F, 2.7865F, 0.0074F, 0.0692F));

		PartDefinition cube_r243 = rightFace.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(136, 27).mirror().addBox(-0.5996F, -1.3256F, 5.1816F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.2887F, 8.9291F, 28.5233F, 2.6557F, 0.0132F, 0.0698F));

		PartDefinition cube_r244 = rightFace.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(147, 101).mirror().addBox(-0.6532F, -1.5236F, -1.0095F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false)
				.texOffs(147, 98).mirror().addBox(-0.6532F, -1.5236F, -1.6095F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.2887F, 10.3291F, 31.1233F, -3.044F, -0.0279F, 0.0121F));

		PartDefinition cube_r245 = rightFace.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(148, 28).mirror().addBox(-0.6532F, -1.1502F, -1.0469F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.195F)).mirror(false), PartPose.offsetAndRotation(-0.2887F, 10.3291F, 31.1233F, 2.672F, -0.0279F, 0.0121F));

		PartDefinition cube_r246 = rightFace.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(148, 25).mirror().addBox(-0.6532F, -1.1085F, -0.3201F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.2887F, 10.3291F, 31.1233F, -2.564F, -0.0279F, 0.0121F));

		PartDefinition cube_r247 = rightFace.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(147, 75).mirror().addBox(-0.6569F, -0.5952F, -0.3789F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.2887F, 10.3291F, 31.1233F, -2.7386F, -0.031F, 0.0468F));

		PartDefinition cube_r248 = rightFace.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(20, 147).mirror().addBox(-0.6569F, -0.1655F, -0.6121F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.2887F, 10.3291F, 31.1233F, -2.695F, -0.031F, 0.0468F));

		PartDefinition cube_r249 = rightFace.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(40, 123).mirror().addBox(-0.6529F, -0.4796F, -0.895F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.2887F, 10.3291F, 31.1233F, 2.6998F, 0.0267F, 0.0671F));

		PartDefinition cube_r250 = rightFace.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(44, 146).mirror().addBox(-0.1763F, -0.8F, -3.3507F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.209F)).mirror(false)
				.texOffs(144, 72).mirror().addBox(-0.2763F, -0.8F, -3.3507F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.7111F, 3.4473F, 12.9686F, -0.4372F, -0.1563F, -0.4034F));

		PartDefinition cube_r251 = rightFace.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(150, 84).mirror().addBox(-0.6067F, -0.6477F, -3.3507F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.7111F, 3.4473F, 12.9686F, -0.4496F, 0.1126F, 0.1469F));

		PartDefinition cube_r252 = rightFace.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(12, 139).mirror().addBox(-1.2487F, -1.34F, -4.5874F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.7111F, 3.4473F, 12.9686F, -0.2906F, -0.4657F, -0.284F));

		PartDefinition cube_r253 = rightFace.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(136, 20).mirror().addBox(-1.7129F, -0.5323F, -4.5874F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.7111F, 3.4473F, 12.9686F, -0.4997F, -0.2228F, 0.3145F));

		PartDefinition cube_r254 = rightFace.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(151, 40).mirror().addBox(-0.1019F, -0.5248F, -2.9176F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.7111F, 3.4473F, 12.9686F, -0.4955F, 0.2028F, -0.0802F));

		PartDefinition cube_r255 = rightFace.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(72, 141).mirror().addBox(-0.0993F, -0.6899F, -0.6628F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.7111F, 3.4473F, 12.9686F, -2.0309F, 0.2057F, -0.0754F));

		PartDefinition cube_r256 = rightFace.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(122, 133).mirror().addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.209F)).mirror(false), PartPose.offsetAndRotation(-0.3468F, 2.6455F, 12.4404F, 2.6878F, -0.0603F, -0.4404F));

		PartDefinition cube_r257 = rightFace.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(125, 18).mirror().addBox(0.171F, -0.2365F, -1.2685F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.7111F, 3.4473F, 12.9686F, 2.6886F, 0.0182F, -0.4786F));

		PartDefinition cube_r258 = rightFace.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(124, 121).mirror().addBox(-0.1019F, -0.1325F, -1.2685F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.7111F, 3.4473F, 12.9686F, 2.7333F, 0.2028F, -0.0802F));

		PartDefinition cube_r259 = rightFace.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(58, 142).mirror().addBox(-1.3117F, -1.8331F, 2.3695F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.7111F, 3.4473F, 12.9686F, 2.5296F, 0.0134F, 0.5144F));

		PartDefinition cube_r260 = rightFace.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(143, 46).mirror().addBox(-0.9407F, -4.8024F, 2.7324F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.7111F, 3.4473F, 12.9686F, 1.9131F, 0.1088F, 0.5976F));

		PartDefinition cube_r261 = rightFace.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(143, 26).mirror().addBox(-1.5367F, -2.8596F, 3.6642F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.7111F, 3.4473F, 12.9686F, 2.4788F, -0.0557F, 0.5392F));

		PartDefinition cube_r262 = rightFace.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(141, 42).mirror().addBox(-1.5367F, -2.0914F, 3.1886F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.7111F, 3.4473F, 12.9686F, 2.6097F, -0.0557F, 0.5392F));

		PartDefinition cube_r263 = rightFace.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(145, 79).mirror().addBox(-0.0607F, -1.0862F, 1.9025F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(145, 56).mirror().addBox(-0.0607F, -1.1862F, 1.3025F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.7111F, 3.4473F, 12.9686F, 2.6957F, 0.3151F, 0.1831F));

		PartDefinition cube_r264 = rightFace.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(34, 145).mirror().addBox(-0.0607F, -1.0485F, 0.5245F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(29, 145).mirror().addBox(-0.0607F, -1.2485F, -0.3755F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.7111F, 3.4473F, 12.9686F, 2.8266F, 0.3151F, 0.1831F));

		PartDefinition cube_r265 = rightFace.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(127, 151).mirror().addBox(-0.6274F, -0.6861F, 3.7181F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(74, 151).mirror().addBox(-0.6274F, -0.5861F, 5.3181F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(49, 151).mirror().addBox(-0.6274F, -0.6861F, 4.6181F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.2887F, 8.9291F, 28.5233F, 2.8651F, 0.0097F, 0.0695F));

		PartDefinition cube_r266 = rightFace.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(138, 144).mirror().addBox(-0.5284F, -0.7454F, 5.2975F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(5, 145).mirror().addBox(-0.5284F, -1.0204F, 8.1974F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(0, 145).mirror().addBox(-0.5284F, -1.0954F, 7.5974F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(143, 144).mirror().addBox(-0.5284F, -0.8954F, 7.0974F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(133, 144).mirror().addBox(-0.5284F, -0.8454F, 6.2975F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(41, 142).mirror().addBox(-0.5284F, -0.8454F, 3.9975F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.3887F, 6.9291F, 21.8233F, 2.8169F, 0.0039F, 0.07F));

		PartDefinition cube_r267 = rightFace.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(144, 128).mirror().addBox(-0.5284F, -0.7454F, 2.3974F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.2887F, 6.9291F, 21.8233F, 2.8169F, 0.0039F, 0.07F));

		PartDefinition cube_r268 = rightFace.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(145, 83).mirror().addBox(-0.5536F, -0.676F, 0.1269F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.2887F, 6.9291F, 21.8233F, 2.8128F, 0.0133F, 0.0689F));

		PartDefinition cube_r269 = rightFace.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(49, 133).mirror().addBox(-0.5F, -0.4F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.2431F, 6.1214F, 22.207F, 2.9771F, -0.0055F, 0.0644F));

		PartDefinition cube_r270 = rightFace.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(97, 113).mirror().addBox(-1.2637F, 1.2195F, -4.7015F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.199F)).mirror(false), PartPose.offsetAndRotation(0.3889F, 5.2223F, 12.9686F, 2.7428F, 0.0309F, 0.0626F));

		PartDefinition cube_r271 = rightFace.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(5, 131).mirror().addBox(-0.5169F, -0.3173F, 1.5137F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.2887F, 6.9291F, 21.8233F, 2.8084F, 0.0108F, 0.071F));

		PartDefinition cube_r272 = rightFace.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(91, 149).mirror().addBox(-0.2F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(96, 149).mirror().addBox(0.4F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.7027F, 7.7303F, 36.1558F, 1.0791F, -0.7888F, 0.4347F));

		PartDefinition cube_r273 = rightFace.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(98, 28).mirror().addBox(-0.5169F, 0.1086F, -0.7462F, 1.0F, 1.0F, 9.0F, new CubeDeformation(-0.193F)).mirror(false)
				.texOffs(98, 39).mirror().addBox(-0.5169F, 0.4336F, -0.5462F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.2887F, 6.9291F, 21.8233F, 2.8258F, 0.0108F, 0.071F));

		PartDefinition cube_r274 = rightFace.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(60, 98).mirror().addBox(-0.5F, -0.55F, -1.0F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.1798F, 4.4738F, 17.3097F, 2.782F, 0.0312F, 0.0634F));

		PartDefinition cube_r275 = rightFace.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(135, 121).mirror().addBox(-0.5599F, -0.1831F, 5.146F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.2887F, 8.9291F, 28.5233F, 2.8653F, 0.0166F, 0.0699F));

		PartDefinition cube_r276 = rightFace.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(32, 134).mirror().addBox(-0.5316F, -0.2745F, -0.2455F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.2887F, 6.9291F, 21.8233F, 2.8131F, 0.0203F, 0.0689F));

		PartDefinition cube_r277 = rightFace.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(140, 98).mirror().addBox(-0.2F, -0.15F, -0.85F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.6972F, 10.2138F, 36.472F, -0.4226F, -0.3262F, -0.9198F));

		PartDefinition cube_r278 = rightFace.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(101, 135).mirror().addBox(-0.4722F, 1.76F, -0.2114F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.3336F, 7.1093F, 32.3232F, -1.6679F, -0.0681F, 0.0214F));

		PartDefinition cube_r279 = rightFace.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(141, 37).mirror().addBox(-0.5989F, -0.1671F, -0.2117F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.3336F, 7.1093F, 32.3232F, -1.6689F, -0.138F, 0.0239F));

		PartDefinition leftwing1 = chest1.addOrReplaceChild("leftwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(3.291F, 2.3635F, -0.4634F, 2.3058F, -1.0299F, -1.6099F));

		PartDefinition cube_r280 = leftwing1.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(141, 31).addBox(0.1F, 0.8F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8269F, 0.7275F, -1.4368F, -1.1373F, 0.4249F, 0.1885F));

		PartDefinition cube_r281 = leftwing1.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(133, 127).addBox(-2.85F, -0.325F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(8.821F, 1.9375F, -4.358F, -1.0976F, 0.5741F, 0.2712F));

		PartDefinition cube_r282 = leftwing1.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(135, 69).addBox(-0.9F, -0.3F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(8.2594F, 1.5636F, -3.4552F, -1.1742F, 0.137F, 0.0571F));

		PartDefinition cube_r283 = leftwing1.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(117, 47).addBox(-4.9F, -0.3F, -0.5F, 7.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(8.2594F, 1.5636F, -3.4552F, -1.1466F, 0.3773F, 0.1649F));

		PartDefinition cube_r284 = leftwing1.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(125, 24).addBox(-2.5F, -0.3F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(3.2779F, 0.7072F, -1.3878F, -1.1339F, 0.4407F, 0.1966F));

		PartDefinition cube_r285 = leftwing1.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(147, 113).addBox(-0.575F, -1.425F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F))
				.texOffs(147, 110).addBox(-0.575F, -0.725F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.1876F, 0.2754F, -0.3452F, -1.0208F, 0.7493F, 0.3956F));

		PartDefinition cube_r286 = leftwing1.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(148, 145).addBox(0.975F, -1.025F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F))
				.texOffs(14, 131).addBox(-0.025F, -1.2F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0517F, 0.4829F, -0.8462F, -1.0751F, 0.6358F, 0.3107F));

		PartDefinition cube_r287 = leftwing1.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(20, 150).addBox(0.175F, 0.175F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.6185F, 0.6246F, -1.1884F, -1.1767F, -0.0806F, -0.0335F));

		PartDefinition cube_r288 = leftwing1.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(128, 142).addBox(0.075F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0042F, 0.4487F, -0.7637F, -1.0751F, -0.6358F, -0.3107F));

		PartDefinition cube_r289 = leftwing1.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(140, 95).addBox(-0.525F, -2.15F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(1.6804F, 0.5861F, -1.0955F, 1.0483F, 0.6968F, 2.7876F));

		PartDefinition cube_r290 = leftwing1.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(123, 142).addBox(-0.5F, -1.3F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(1.756F, 1.0361F, -2.1817F, -1.0121F, 0.7642F, 0.4082F));

		PartDefinition leftwing2 = leftwing1.addOrReplaceChild("leftwing2", CubeListBuilder.create().texOffs(70, 107).addBox(-0.7789F, -0.0386F, -0.7429F, 1.0F, 18.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(11.5804F, 2.3075F, -4.9327F, -2.5868F, -0.6637F, -2.1081F));

		PartDefinition cube_r291 = leftwing2.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(60, 107).addBox(0.4F, -7.5F, -0.5F, 1.0F, 18.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.1789F, 7.4614F, -0.4429F, 0.0F, 0.0F, 0.0218F));

		PartDefinition cube_r292 = leftwing2.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(91, 135).addBox(-0.5F, -4.8F, -0.2F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(2.1298F, 17.8202F, -0.6215F, 0.0F, -1.5708F, 0.4451F));

		PartDefinition cube_r293 = leftwing2.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(142, 120).addBox(-1.5824F, -1.7179F, -0.5068F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.8364F, 18.6119F, 0.461F, 0.0F, -1.5708F, 0.829F));

		PartDefinition leftwing3 = leftwing2.addOrReplaceChild("leftwing3", CubeListBuilder.create().texOffs(103, 121).addBox(-1.1096F, 0.6238F, 0.049F, 1.0F, 12.0F, 1.0F, new CubeDeformation(-0.11F))
				.texOffs(93, 121).addBox(-0.6096F, 0.6238F, 0.049F, 1.0F, 12.0F, 1.0F, new CubeDeformation(-0.115F)), PartPose.offsetAndRotation(0.3609F, 17.8753F, -0.8094F, -0.1696F, 0.1097F, 0.7303F));

		PartDefinition cube_r294 = leftwing3.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(135, 101).addBox(-0.2F, -0.8F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(-0.6096F, 0.9238F, 0.549F, 0.0F, 0.0F, -0.48F));

		PartDefinition lefthand2 = leftwing3.addOrReplaceChild("lefthand2", CubeListBuilder.create().texOffs(41, 108).addBox(-2.0495F, -0.3636F, -0.0678F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7314F, 12.8719F, 0.0948F, 0.0093F, -0.6483F, 0.2505F));

		PartDefinition leftwing4 = leftwing3.addOrReplaceChild("leftwing4", CubeListBuilder.create().texOffs(0, 50).addBox(-0.8049F, -0.5664F, 0.146F, 1.0F, 1.0F, 22.0F, new CubeDeformation(0.0F))
				.texOffs(47, 50).addBox(-1.4049F, -0.5664F, 0.146F, 1.0F, 1.0F, 22.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.4486F, 13.2795F, 0.7474F, 1.5049F, -0.6077F, -0.4665F));

		PartDefinition leftwing5 = leftwing4.addOrReplaceChild("leftwing5", CubeListBuilder.create().texOffs(0, 0).addBox(-0.3057F, -0.7945F, -0.1036F, 1.0F, 1.0F, 23.0F, new CubeDeformation(0.0F))
				.texOffs(0, 25).addBox(-0.9057F, -0.7945F, -0.1036F, 1.0F, 1.0F, 23.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.4754F, 0.211F, 22.0701F, 0.3872F, 0.3001F, 0.0183F));

		PartDefinition leftwing6 = leftwing5.addOrReplaceChild("leftwing6", CubeListBuilder.create().texOffs(94, 50).addBox(-0.0991F, -0.8283F, -0.087F, 1.0F, 1.0F, 19.0F, new CubeDeformation(-0.1F))
				.texOffs(94, 71).addBox(-0.5991F, -0.8283F, -0.087F, 1.0F, 1.0F, 19.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(-0.211F, 0.106F, 22.8202F, 0.2505F, 0.3739F, 0.0433F));

		PartDefinition leftwing7 = leftwing6.addOrReplaceChild("leftwing7", CubeListBuilder.create().texOffs(98, 0).addBox(-0.3027F, -0.5905F, -0.0992F, 1.0F, 1.0F, 12.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.2771F, -0.244F, 18.7354F, 0.2185F, 0.157F, -0.0055F));

		PartDefinition rightwing1 = chest1.addOrReplaceChild("rightwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.3624F, 2.3635F, -0.4634F, 1.499F, 1.4071F, 0.63F));

		PartDefinition cube_r295 = rightwing1.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(141, 34).addBox(-2.1F, 0.8F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.8269F, 0.7275F, -1.4368F, -1.1373F, -0.4249F, -0.1885F));

		PartDefinition cube_r296 = rightwing1.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(133, 130).addBox(-1.15F, -0.325F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-8.821F, 1.9375F, -4.358F, -1.0976F, -0.5741F, -0.2712F));

		PartDefinition cube_r297 = rightwing1.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(135, 72).addBox(-2.1F, -0.3F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-8.2594F, 1.5636F, -3.4552F, -1.1742F, -0.137F, -0.0571F));

		PartDefinition cube_r298 = rightwing1.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(119, 28).addBox(-2.1F, -0.3F, -0.5F, 7.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-8.2594F, 1.5636F, -3.4552F, -1.1466F, -0.3773F, -0.1649F));

		PartDefinition cube_r299 = rightwing1.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(127, 113).addBox(-2.5F, -0.3F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-3.2779F, 0.7072F, -1.3878F, -1.1339F, -0.4407F, -0.1966F));

		PartDefinition cube_r300 = rightwing1.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(148, 8).addBox(-0.425F, -1.425F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F))
				.texOffs(148, 5).addBox(-0.425F, -0.725F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.1876F, 0.2754F, -0.3452F, -1.0208F, -0.7493F, -0.3956F));

		PartDefinition cube_r301 = rightwing1.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(112, 149).addBox(-1.975F, -1.025F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F))
				.texOffs(140, 61).addBox(-1.975F, -1.2F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.0517F, 0.4829F, -0.8462F, -1.0751F, -0.6358F, -0.3107F));

		PartDefinition cube_r302 = rightwing1.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(35, 150).addBox(-1.175F, 0.175F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.6185F, 0.6246F, -1.1884F, -1.1767F, 0.0806F, 0.0335F));

		PartDefinition cube_r303 = rightwing1.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(144, 68).addBox(-1.075F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0042F, 0.4487F, -0.7637F, -1.0751F, 0.6358F, 0.3107F));

		PartDefinition cube_r304 = rightwing1.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(140, 113).addBox(-1.475F, -2.15F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-1.6804F, 0.5861F, -1.0955F, 1.0483F, -0.6968F, -2.7876F));

		PartDefinition cube_r305 = rightwing1.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(51, 144).addBox(-0.5F, -1.3F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-1.756F, 1.0361F, -2.1817F, -1.0121F, -0.7642F, -0.4082F));

		PartDefinition rightwing2 = rightwing1.addOrReplaceChild("rightwing2", CubeListBuilder.create().texOffs(75, 107).addBox(-0.2211F, -0.0386F, -0.7429F, 1.0F, 18.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-11.5804F, 2.3075F, -4.9327F, -2.508F, 0.5903F, 2.2421F));

		PartDefinition cube_r306 = rightwing2.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(65, 107).addBox(-1.4F, -7.5F, -0.5F, 1.0F, 18.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.1789F, 7.4614F, -0.4429F, 0.0F, 0.0F, -0.0218F));

		PartDefinition cube_r307 = rightwing2.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(135, 94).addBox(-0.5F, -4.8F, -0.2F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(-2.1298F, 17.8202F, -0.6215F, 0.0F, 1.5708F, -0.4451F));

		PartDefinition cube_r308 = rightwing2.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(143, 116).addBox(0.5824F, -1.7179F, -0.5068F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(-0.8364F, 18.6119F, 0.461F, 0.0F, 1.5708F, -0.829F));

		PartDefinition rightwing3 = rightwing2.addOrReplaceChild("rightwing3", CubeListBuilder.create().texOffs(108, 121).addBox(0.1096F, 0.6238F, 0.049F, 1.0F, 12.0F, 1.0F, new CubeDeformation(-0.11F))
				.texOffs(98, 121).addBox(-0.3904F, 0.6238F, 0.049F, 1.0F, 12.0F, 1.0F, new CubeDeformation(-0.115F)), PartPose.offsetAndRotation(-0.3609F, 17.8753F, -0.8094F, -0.1696F, -0.1097F, -0.7303F));

		PartDefinition cube_r309 = rightwing3.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(135, 105).addBox(-1.8F, -0.8F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(0.6096F, 0.9238F, 0.549F, 0.0F, 0.0F, 0.48F));

		PartDefinition righthand2 = rightwing3.addOrReplaceChild("righthand2", CubeListBuilder.create().texOffs(80, 113).addBox(-0.9505F, -0.3636F, -0.0678F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7314F, 12.8719F, 0.0948F, 0.0493F, 0.6687F, -0.4698F));

		PartDefinition rightwing4 = rightwing3.addOrReplaceChild("rightwing4", CubeListBuilder.create().texOffs(0, 74).addBox(-0.1951F, -0.5664F, 0.146F, 1.0F, 1.0F, 22.0F, new CubeDeformation(0.0F))
				.texOffs(47, 74).addBox(0.4049F, -0.5664F, 0.146F, 1.0F, 1.0F, 22.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.4486F, 13.2795F, 0.7474F, 1.5921F, 0.6077F, 0.4665F));

		PartDefinition rightwing5 = rightwing4.addOrReplaceChild("rightwing5", CubeListBuilder.create().texOffs(49, 0).addBox(-0.6943F, -0.7945F, -0.1036F, 1.0F, 1.0F, 23.0F, new CubeDeformation(0.0F))
				.texOffs(49, 25).addBox(-0.0943F, -0.7945F, -0.1036F, 1.0F, 1.0F, 23.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.4754F, 0.211F, 22.0701F, 0.4745F, -0.3001F, -0.0183F));

		PartDefinition rightwing6 = rightwing5.addOrReplaceChild("rightwing6", CubeListBuilder.create().texOffs(94, 92).addBox(-0.9009F, -0.8283F, -0.087F, 1.0F, 1.0F, 19.0F, new CubeDeformation(-0.1F))
				.texOffs(0, 98).addBox(-0.4009F, -0.8283F, -0.087F, 1.0F, 1.0F, 19.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.211F, 0.106F, 22.8202F, 0.3378F, -0.3739F, -0.0433F));

		PartDefinition rightwing7 = rightwing6.addOrReplaceChild("rightwing7", CubeListBuilder.create().texOffs(98, 14).addBox(-0.6973F, -0.5905F, -0.0992F, 1.0F, 1.0F, 12.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.2771F, -0.244F, 18.7354F, 0.2185F, -0.157F, 0.0055F));

		PartDefinition body = chest1.addOrReplaceChild("body", CubeListBuilder.create().texOffs(125, 0).addBox(-0.5357F, -0.5081F, -0.0684F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.3212F, 1.9887F, 0.0175F, 0.0873F, 0.0015F));

		PartDefinition cube_r310 = body.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(142, 151).addBox(-0.0357F, -0.8278F, -0.0744F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4157F, 2.8999F, -0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r311 = body.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(0, 152).addBox(-0.0357F, -0.9656F, -0.5744F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4157F, 1.4999F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r312 = body.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(148, 48).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.4002F, 0.0533F, -0.2752F));

		PartDefinition cube_r313 = body.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(51, 142).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.2789F, 0.2468F, -0.791F));

		PartDefinition cube_r314 = body.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(142, 54).mirror().addBox(-4.2026F, -1.8495F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.1164F, 0.3523F, -1.3287F));

		PartDefinition cube_r315 = body.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(138, 24).mirror().addBox(-5.2026F, -1.8495F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.1245F, 0.3772F, -1.3784F));

		PartDefinition cube_r316 = body.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(140, 142).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.2988F, 0.2643F, -0.8385F));

		PartDefinition cube_r317 = body.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(151, 139).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.4257F, 0.0591F, -0.3264F));

		PartDefinition cube_r318 = body.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(151, 139).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.4257F, -0.0591F, 0.3264F));

		PartDefinition cube_r319 = body.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(140, 142).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.2988F, -0.2643F, 0.8385F));

		PartDefinition cube_r320 = body.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(138, 24).addBox(2.2026F, -1.8495F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.1245F, -0.3772F, 1.3784F));

		PartDefinition cube_r321 = body.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(142, 54).addBox(2.2026F, -1.8495F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.1164F, -0.3523F, 1.3287F));

		PartDefinition cube_r322 = body.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(51, 142).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.2789F, -0.2468F, 0.791F));

		PartDefinition cube_r323 = body.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(148, 48).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.4002F, -0.0533F, 0.2752F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.1157F, 3.8999F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r324 = body2.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(137, 151).mirror().addBox(-3.2026F, -1.8495F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.1294F, 0.4209F, -1.3937F));

		PartDefinition cube_r325 = body2.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(151, 137).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.4659F, 0.0768F, -0.3409F));

		PartDefinition cube_r326 = body2.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(10, 143).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.3263F, 0.2994F, -0.8481F));

		PartDefinition cube_r327 = body2.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(10, 143).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.3263F, -0.2994F, 0.8481F));

		PartDefinition cube_r328 = body2.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(151, 137).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.4659F, -0.0768F, 0.3409F));

		PartDefinition cube_r329 = body2.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(137, 151).addBox(2.2026F, -1.8495F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.1294F, -0.4209F, 1.3937F));

		PartDefinition cube_r330 = body2.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(151, 151).addBox(-0.0357F, -0.4924F, -0.7182F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0024F, -0.2539F, 1.7496F, -0.1571F, 0.0012F, -0.0018F));

		PartDefinition cube_r331 = body2.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(132, 36).addBox(-0.5357F, 0.0076F, 0.0318F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.0872F, 0.0012F, -0.0018F));

		PartDefinition body3 = body2.addOrReplaceChild("body3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.2457F, 2.9524F, -0.0068F, 0.044F, 0.0433F));

		PartDefinition cube_r332 = body3.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(145, 151).addBox(-0.0357F, -0.3924F, 0.0318F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.1222F, 0.0012F, -0.0018F));

		PartDefinition cube_r333 = body3.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(80, 107).addBox(-1.5F, -1.6F, 0.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.0352F, 5.3677F, -0.1205F, 0.5236F, 0.0014F, -0.0017F));

		PartDefinition cube_r334 = body3.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(150, 0).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.1076F, 0.4128F, 0.5392F, 0.1027F, -0.4224F));

		PartDefinition cube_r335 = body3.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(143, 0).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.1076F, 0.4128F, 0.3807F, 0.3572F, -0.9187F));

		PartDefinition cube_r336 = body3.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(150, 93).mirror().addBox(-1.8322F, -0.5004F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0326F, 2.4128F, 0.2611F, 0.1727F, -1.1082F));

		PartDefinition cube_r337 = body3.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(151, 43).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0326F, 2.4128F, 0.3485F, -0.0025F, -0.59F));

		PartDefinition cube_r338 = body3.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(151, 43).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0326F, 2.4128F, 0.3485F, 0.0025F, 0.59F));

		PartDefinition cube_r339 = body3.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(150, 93).addBox(0.8322F, -0.5004F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0326F, 2.4128F, 0.2611F, -0.1727F, 1.1082F));

		PartDefinition cube_r340 = body3.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(143, 0).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.1076F, 0.4128F, 0.3807F, -0.3572F, 0.9187F));

		PartDefinition cube_r341 = body3.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(150, 0).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.1076F, 0.4128F, 0.5392F, -0.1027F, 0.4224F));

		PartDefinition cube_r342 = body3.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(136, 0).addBox(-0.5357F, 0.0076F, 0.0318F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.0872F, 0.0012F, -0.0018F));

		PartDefinition body1 = body3.addOrReplaceChild("body1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.0819F, 2.0442F, -0.0407F, 0.0F, 0.0F));

		PartDefinition cube_r343 = body1.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(151, 148).addBox(0.0009F, -0.3773F, 0.0192F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0366F, 0.0548F, 1.9255F, -0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r344 = body1.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(148, 151).addBox(0.0009F, -0.224F, -3.5734F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0366F, 0.0548F, 3.5255F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r345 = body1.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(151, 135).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2996F, 2.3859F, 0.2508F, 0.1423F, -0.5969F));

		PartDefinition cube_r346 = body1.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(151, 135).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2996F, 2.3859F, 0.2508F, -0.1423F, 0.5969F));

		PartDefinition cube_r347 = body1.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(62, 127).addBox(-0.5357F, -0.1F, -3.4F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0723F, 3.3588F, -0.0349F, 0.0F, 0.0F));

		PartDefinition tail1 = body1.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(58, 133).addBox(-0.5357F, -0.5778F, -0.0329F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.5691F, 3.8725F, 0.2505F, 0.0F, 0.0F));

		PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(14, 134).addBox(-0.5357F, -0.9778F, -0.0329F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4F, 3.0F, 0.0873F, 0.0F, 0.0F));

		PartDefinition leftleg1 = body1.addOrReplaceChild("leftleg1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.2341F, 1.3367F, 2.4991F, 0.0328F, 0.0608F, -0.1137F));

		PartDefinition cube_r348 = leftleg1.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(143, 6).addBox(-0.51F, 5.681F, -1.9876F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.2237F, 0.0974F, 0.7408F, 0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r349 = leftleg1.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(143, 2).addBox(-0.51F, 3.896F, -1.2211F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2237F, 0.0974F, 0.7408F, 0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r350 = leftleg1.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(145, 87).addBox(-0.5F, -0.5F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2138F, -0.1909F, 0.2141F, 0.8901F, 0.0F, 0.0F));

		PartDefinition cube_r351 = leftleg1.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(31, 139).addBox(-0.51F, -0.0193F, -0.8062F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.2237F, 0.0974F, 0.7408F, 0.1309F, 0.0F, 0.0F));

		PartDefinition leftleg2 = leftleg1.addOrReplaceChild("leftleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.67F, 7.9425F, 2.6903F, 0.656F, 0.0609F, 0.2316F));

		PartDefinition cube_r352 = leftleg2.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(135, 80).addBox(-0.85F, -2.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(30, 119).addBox(-0.05F, -2.0F, -0.5F, 1.0F, 13.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0191F, 1.5921F, -0.1464F, 3.0543F, 0.0F, 3.1416F));

		PartDefinition leftfoot = leftleg2.addOrReplaceChild("leftfoot", CubeListBuilder.create().texOffs(0, 119).addBox(-1.0F, -0.5F, -4.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9722F, 12.2545F, 1.2569F, -0.1631F, -0.1569F, 0.0072F));

		PartDefinition leftlegwing2 = leftleg2.addOrReplaceChild("leftlegwing2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4691F, 0.0921F, 0.4536F, -0.0141F, 0.0F, 0.0F));

		PartDefinition leftlegwing1 = leftleg1.addOrReplaceChild("leftlegwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5862F, 0.0781F, 1.4346F, 0.1367F, 0.0F, 0.0F));

		PartDefinition rightleg1 = body1.addOrReplaceChild("rightleg1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3055F, 1.3367F, 2.4991F, -0.2726F, -0.0608F, 0.1137F));

		PartDefinition cube_r353 = rightleg1.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(144, 124).addBox(-0.49F, 5.681F, -1.9876F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-0.2237F, 0.0974F, 0.7408F, 0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r354 = rightleg1.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(77, 144).addBox(-0.49F, 3.896F, -1.2211F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2237F, 0.0974F, 0.7408F, 0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r355 = rightleg1.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(145, 91).addBox(-0.5F, -0.5F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2138F, -0.1909F, 0.2141F, 0.8901F, 0.0F, 0.0F));

		PartDefinition cube_r356 = rightleg1.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(36, 139).addBox(-0.49F, -0.0193F, -0.8062F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.2237F, 0.0974F, 0.7408F, 0.1309F, 0.0F, 0.0F));

		PartDefinition rightleg2 = rightleg1.addOrReplaceChild("rightleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.67F, 7.9425F, 2.6903F, 0.6997F, -0.0609F, -0.2316F));

		PartDefinition cube_r357 = rightleg2.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(135, 87).addBox(-0.15F, -2.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(35, 119).addBox(-0.95F, -2.0F, -0.5F, 1.0F, 13.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0191F, 1.5921F, -0.1464F, 3.0543F, 0.0F, -3.1416F));

		PartDefinition rightfoot = rightleg2.addOrReplaceChild("rightfoot", CubeListBuilder.create().texOffs(15, 119).addBox(-2.0F, -0.5F, -4.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9722F, 12.2545F, 1.2569F, 0.0551F, 0.1569F, -0.0072F));

		PartDefinition rightlegwing2 = rightleg2.addOrReplaceChild("rightlegwing2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4691F, 0.0921F, 0.4536F, -0.0141F, 0.0F, 0.0F));

		PartDefinition rightlegwing1 = rightleg1.addOrReplaceChild("rightlegwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5862F, 0.0781F, 1.4346F, 0.1367F, 0.0F, 0.0F));

		PartDefinition bone2 = body1.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.4F, 0.3272F, 2.4845F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r358 = bone2.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(149, 69).addBox(-0.5F, -0.612F, -0.9993F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F))
				.texOffs(69, 149).addBox(-0.5F, -1.112F, -0.9993F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.0F, -0.683F, 1.5186F, 1.8326F, 0.0F, 0.0F));

		PartDefinition cube_r359 = bone2.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(149, 66).addBox(-0.5F, -1.7298F, -0.3249F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.0F, -0.683F, 1.5186F, 2.5307F, 0.0F, 0.0F));

		PartDefinition cube_r360 = bone2.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(64, 149).addBox(-0.9561F, -0.439F, 1.103F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)), PartPose.offsetAndRotation(0.5F, 0.9252F, 0.9661F, -0.6055F, -0.3911F, 0.3742F));

		PartDefinition cube_r361 = bone2.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(59, 149).addBox(-0.9561F, -0.6309F, 1.0394F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.5F, 0.9252F, 0.9661F, -1.0855F, -0.3911F, 0.3742F));

		PartDefinition cube_r362 = bone2.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(54, 149).addBox(-0.9561F, -0.9367F, -1.3974F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.5F, 0.9252F, 0.9661F, 2.8415F, -0.3911F, 0.3742F));

		PartDefinition cube_r363 = bone2.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(149, 53).addBox(-1.0846F, -0.7295F, -0.8546F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.5F, 0.9252F, 0.9661F, 2.69F, -0.2326F, 0.2087F));

		PartDefinition cube_r364 = bone2.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(151, 37).addBox(-0.9886F, -0.4421F, -0.6524F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)), PartPose.offsetAndRotation(0.5F, 0.9252F, 0.4661F, 2.516F, -0.1932F, 0.2455F));

		PartDefinition cube_r365 = bone2.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(150, 132).addBox(-0.9886F, -0.8421F, -0.6524F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F))
				.texOffs(86, 149).addBox(-0.9886F, -0.3421F, -1.2523F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F))
				.texOffs(44, 149).addBox(-0.9886F, -0.8421F, -1.2523F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.5F, 0.9252F, 0.4661F, 2.1233F, -0.1932F, 0.2455F));

		PartDefinition cube_r366 = bone2.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(150, 78).addBox(-0.5F, -0.8173F, 0.045F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.0672F, 3.529F, 0.4647F, -2.141F, 0.3054F, 0.2444F));

		PartDefinition cube_r367 = bone2.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(24, 139).addBox(-0.5F, -0.4202F, -0.7769F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.0672F, 3.529F, 0.4647F, -1.7221F, 0.3054F, 0.2444F));

		PartDefinition cube_r368 = bone2.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(30, 149).addBox(-0.8804F, -0.7235F, 0.0139F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)), PartPose.offsetAndRotation(0.1686F, 1.6632F, 0.6289F, -1.3325F, -0.1932F, 0.5073F));

		PartDefinition cube_r369 = bone2.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(25, 149).addBox(-0.5F, 0.2F, 0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)), PartPose.offsetAndRotation(-1.0615F, 2.6803F, 1.6178F, -2.24F, -0.1932F, 0.5073F));

		PartDefinition cube_r370 = bone2.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(15, 149).addBox(-0.8804F, -0.5452F, 0.8039F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F))
				.texOffs(10, 149).addBox(-0.8804F, -0.5452F, 0.0039F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.1686F, 1.6632F, 0.6289F, -1.507F, -0.1932F, 0.5073F));

		PartDefinition cube_r371 = bone2.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(5, 149).addBox(-0.9F, -0.875F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.4244F, 1.324F, -0.1161F, -0.5614F, -0.0304F, -0.0149F));

		PartDefinition cube_r372 = bone2.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(140, 133).addBox(-0.7601F, -4.3896F, -0.8826F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.329F, -0.7955F, 1.7284F, -0.2605F, -0.0127F));

		PartDefinition cube_r373 = bone2.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(113, 137).addBox(-0.5F, -0.204F, -1.8505F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.329F, -0.7955F, 0.2098F, -0.0869F, -0.0076F));

		PartDefinition cube_r374 = bone2.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(0, 149).addBox(-0.5F, -0.9328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, 0.999F, 0.0044F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r375 = bone2.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(146, 148).addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.0448F, 0.6122F, 0.2182F, 0.0F, 0.0F));

		PartDefinition bone4 = body1.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.4715F, 0.3272F, 2.4845F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r376 = bone4.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(149, 69).mirror().addBox(-0.5F, -0.612F, -0.9993F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)).mirror(false)
				.texOffs(69, 149).mirror().addBox(-0.5F, -1.112F, -0.9993F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.683F, 1.5186F, 1.8326F, 0.0F, 0.0F));

		PartDefinition cube_r377 = bone4.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(149, 66).mirror().addBox(-0.5F, -1.7298F, -0.3249F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.683F, 1.5186F, 2.5307F, 0.0F, 0.0F));

		PartDefinition cube_r378 = bone4.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(64, 149).mirror().addBox(-0.0439F, -0.439F, 1.103F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.9252F, 0.9661F, -0.6055F, 0.3911F, -0.3742F));

		PartDefinition cube_r379 = bone4.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(59, 149).mirror().addBox(-0.0439F, -0.6309F, 1.0394F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.9252F, 0.9661F, -1.0855F, 0.3911F, -0.3742F));

		PartDefinition cube_r380 = bone4.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(54, 149).mirror().addBox(-0.0439F, -0.9367F, -1.3974F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.9252F, 0.9661F, 2.8415F, 0.3911F, -0.3742F));

		PartDefinition cube_r381 = bone4.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(149, 53).mirror().addBox(0.0846F, -0.7295F, -0.8546F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.9252F, 0.9661F, 2.69F, 0.2326F, -0.2087F));

		PartDefinition cube_r382 = bone4.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(151, 37).mirror().addBox(-0.0114F, -0.4421F, -0.6524F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.9252F, 0.4661F, 2.516F, 0.1932F, -0.2455F));

		PartDefinition cube_r383 = bone4.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(150, 132).mirror().addBox(-0.0114F, -0.8421F, -0.6524F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)).mirror(false)
				.texOffs(86, 149).mirror().addBox(-0.0114F, -0.3421F, -1.2523F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false)
				.texOffs(44, 149).mirror().addBox(-0.0114F, -0.8421F, -1.2523F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.9252F, 0.4661F, 2.1233F, 0.1932F, -0.2455F));

		PartDefinition cube_r384 = bone4.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(150, 78).mirror().addBox(-0.5F, -0.8173F, 0.045F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.0672F, 3.529F, 0.4647F, -2.141F, -0.3054F, -0.2444F));

		PartDefinition cube_r385 = bone4.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(24, 139).mirror().addBox(-0.5F, -0.4202F, -0.7769F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.0672F, 3.529F, 0.4647F, -1.7221F, -0.3054F, -0.2444F));

		PartDefinition cube_r386 = bone4.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(30, 149).mirror().addBox(-0.1196F, -0.7235F, 0.0139F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)).mirror(false), PartPose.offsetAndRotation(-0.1686F, 1.6632F, 0.6289F, -1.3325F, 0.1932F, -0.5073F));

		PartDefinition cube_r387 = bone4.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(25, 149).mirror().addBox(-0.5F, 0.2F, 0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)).mirror(false), PartPose.offsetAndRotation(1.0615F, 2.6803F, 1.6178F, -2.24F, 0.1932F, -0.5073F));

		PartDefinition cube_r388 = bone4.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(15, 149).mirror().addBox(-0.1196F, -0.5452F, 0.8039F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)).mirror(false)
				.texOffs(10, 149).mirror().addBox(-0.1196F, -0.5452F, 0.0039F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.1686F, 1.6632F, 0.6289F, -1.507F, 0.1932F, -0.5073F));

		PartDefinition cube_r389 = bone4.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(5, 149).mirror().addBox(-0.1F, -0.875F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.4244F, 1.324F, -0.1161F, -0.5614F, 0.0304F, 0.0149F));

		PartDefinition cube_r390 = bone4.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(140, 133).mirror().addBox(-0.2399F, -4.3896F, -0.8826F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.329F, -0.7955F, 1.7284F, 0.2605F, 0.0127F));

		PartDefinition cube_r391 = bone4.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(113, 137).mirror().addBox(-0.5F, -0.204F, -1.8505F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.329F, -0.7955F, 0.2098F, 0.0869F, 0.0076F));

		PartDefinition cube_r392 = bone4.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(0, 149).mirror().addBox(-0.5F, -0.9328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.999F, 0.0044F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r393 = bone4.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(146, 148).mirror().addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0448F, 0.6122F, 0.2182F, 0.0F, 0.0F));

		PartDefinition bone = chest1.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(1.7781F, 0.5927F, 1.2627F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r394 = bone.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(11, 125).addBox(-0.6F, -0.1F, -1.4F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0987F, 3.7102F, -0.2631F, 2.1747F, -0.1362F, 0.4506F));

		PartDefinition cube_r395 = bone.addOrReplaceChild("cube_r395", CubeListBuilder.create().texOffs(60, 138).addBox(-0.3708F, -0.4412F, 0.7786F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(0.3851F, 1.0797F, -1.4947F, 0.3295F, 0.1134F, -0.4793F));

		PartDefinition cube_r396 = bone.addOrReplaceChild("cube_r396", CubeListBuilder.create().texOffs(125, 6).addBox(-0.3708F, -0.6715F, 2.4951F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.3851F, 1.0797F, -1.4947F, 0.2422F, 0.1134F, -0.4793F));

		PartDefinition cube_r397 = bone.addOrReplaceChild("cube_r397", CubeListBuilder.create().texOffs(148, 2).addBox(-0.5341F, -0.6218F, -0.6486F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.3851F, 1.0797F, -1.4947F, 3.0187F, 0.1963F, -0.4144F));

		PartDefinition cube_r398 = bone.addOrReplaceChild("cube_r398", CubeListBuilder.create().texOffs(149, 129).addBox(-0.5F, -0.55F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(0.2593F, 0.835F, -1.4759F, 3.0623F, 0.1963F, -0.4144F));

		PartDefinition cube_r399 = bone.addOrReplaceChild("cube_r399", CubeListBuilder.create().texOffs(81, 149).addBox(-0.5341F, -0.4168F, -1.1908F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(0.3851F, 1.0797F, -1.4947F, -2.8718F, 0.1963F, -0.4144F));

		PartDefinition cube_r400 = bone.addOrReplaceChild("cube_r400", CubeListBuilder.create().texOffs(24, 143).addBox(-0.5341F, -1.3167F, 0.005F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.3851F, 1.0797F, -1.4947F, -0.9519F, 0.1963F, -0.4144F));

		PartDefinition bone3 = chest1.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.8496F, 0.5927F, 1.2627F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r401 = bone3.addOrReplaceChild("cube_r401", CubeListBuilder.create().texOffs(11, 125).mirror().addBox(-0.4F, -0.1F, -1.4F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0987F, 3.7102F, -0.2631F, 2.1747F, 0.1362F, -0.4506F));

		PartDefinition cube_r402 = bone3.addOrReplaceChild("cube_r402", CubeListBuilder.create().texOffs(60, 138).mirror().addBox(-0.6292F, -0.4412F, 0.7786F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)).mirror(false), PartPose.offsetAndRotation(-0.3851F, 1.0797F, -1.4947F, 0.3295F, -0.1134F, 0.4793F));

		PartDefinition cube_r403 = bone3.addOrReplaceChild("cube_r403", CubeListBuilder.create().texOffs(125, 6).mirror().addBox(-0.6292F, -0.6715F, 2.4951F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.3851F, 1.0797F, -1.4947F, 0.2422F, -0.1134F, 0.4793F));

		PartDefinition cube_r404 = bone3.addOrReplaceChild("cube_r404", CubeListBuilder.create().texOffs(148, 2).mirror().addBox(-0.4659F, -0.6218F, -0.6486F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.3851F, 1.0797F, -1.4947F, 3.0187F, -0.1963F, 0.4144F));

		PartDefinition cube_r405 = bone3.addOrReplaceChild("cube_r405", CubeListBuilder.create().texOffs(149, 129).mirror().addBox(-0.5F, -0.55F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(-0.2593F, 0.835F, -1.4759F, 3.0623F, -0.1963F, 0.4144F));

		PartDefinition cube_r406 = bone3.addOrReplaceChild("cube_r406", CubeListBuilder.create().texOffs(81, 149).mirror().addBox(-0.4659F, -0.4168F, -1.1908F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(-0.3851F, 1.0797F, -1.4947F, -2.8718F, -0.1963F, 0.4144F));

		PartDefinition cube_r407 = bone3.addOrReplaceChild("cube_r407", CubeListBuilder.create().texOffs(24, 143).mirror().addBox(-0.4659F, -1.3167F, 0.005F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.3851F, 1.0797F, -1.4947F, -0.9519F, -0.1963F, 0.4144F));

		return LayerDefinition.create(meshdefinition, 160, 160);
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