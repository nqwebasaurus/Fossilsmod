package fossils.fossils.client.blockentity.model.ikrandraco;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class IkrandracoFossilModel extends SkullModelBase {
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
	private final ModelPart bone3;
	private final ModelPart bone;
	private final ModelPart bone4;

	public IkrandracoFossilModel(ModelPart root) {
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
		this.bone3 = this.body1.getChild("bone3");
		this.bone = this.chest1.getChild("bone");
		this.bone4 = this.chest1.getChild("bone4");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition fossil = partdefinition.addOrReplaceChild("fossil", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition root = fossil.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -29.054F, 0.9051F, 0.2618F, 0.0F, 0.0F));

		PartDefinition chest1 = root.addOrReplaceChild("chest1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0357F, 0.2803F, -2.6104F, -0.1113F, 0.0097F, 0.0867F));

		PartDefinition cube_r1 = chest1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(94, 4).addBox(-1.0765F, -3.4588F, -0.0411F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.5408F, 5.8922F, 4.3659F, 1.4835F, 0.0F, 0.0F));

		PartDefinition cube_r2 = chest1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(99, 29).addBox(-1.0765F, -2.9606F, -1.939F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5408F, 5.8922F, 4.3659F, 0.8727F, 0.0F, 0.0F));

		PartDefinition cube_r3 = chest1.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(25, 99).addBox(-1.0765F, 0.3205F, -2.7371F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 5.8922F, 4.3659F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r4 = chest1.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(101, 74).addBox(-1.0765F, -1.7806F, -0.206F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 5.8922F, 4.3659F, -1.6493F, 0.0F, 0.0F));

		PartDefinition cube_r5 = chest1.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(50, 101).addBox(-1.0765F, -3.281F, 0.1257F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 5.8922F, 4.3659F, -1.5184F, 0.0F, 0.0F));

		PartDefinition cube_r6 = chest1.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(30, 78).addBox(-1.0765F, -1.2056F, -1.2494F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 5.8922F, 4.3659F, -1.693F, 0.0F, 0.0F));

		PartDefinition cube_r7 = chest1.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(50, 93).addBox(-1.0765F, -1.0328F, -2.3023F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5408F, 5.8922F, 4.3659F, -0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r8 = chest1.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(30, 84).mirror().addBox(-0.474F, -0.991F, -2.095F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 5.8922F, 4.3659F, -0.2375F, -0.2974F, 0.0708F));

		PartDefinition cube_r9 = chest1.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(0, 101).mirror().addBox(-0.1131F, -1.3595F, -0.8832F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 5.8922F, 4.3659F, 0.1912F, -0.24F, -1.1579F));

		PartDefinition cube_r10 = chest1.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(80, 51).mirror().addBox(-1.3611F, -0.7786F, -0.2332F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 5.8922F, 4.3659F, -0.1328F, 0.0842F, 0.5616F));

		PartDefinition cube_r11 = chest1.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(59, 99).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-1.4228F, 4.8346F, 3.3647F, -0.6186F, -0.2914F, -1.231F));

		PartDefinition cube_r12 = chest1.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(80, 51).addBox(0.3611F, -0.7786F, -0.2332F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 5.8922F, 4.3659F, -0.1328F, -0.0842F, -0.5616F));

		PartDefinition cube_r13 = chest1.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(77, 22).addBox(-1.5765F, -1.0073F, -0.2332F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 5.8922F, 4.3659F, -0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r14 = chest1.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(59, 99).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(1.3514F, 4.8346F, 3.3647F, -0.6186F, 0.2914F, 1.231F));

		PartDefinition cube_r15 = chest1.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(0, 101).addBox(-0.8869F, -1.3595F, -0.8832F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 5.8922F, 4.3659F, 0.1912F, 0.24F, 1.1579F));

		PartDefinition cube_r16 = chest1.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(30, 84).addBox(-0.526F, -0.991F, -2.095F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.5408F, 5.8922F, 4.3659F, -0.2375F, 0.2974F, -0.0708F));

		PartDefinition cube_r17 = chest1.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(27, 72).addBox(-0.0357F, -1.2F, -0.9F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1684F, 1.8969F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r18 = chest1.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(63, 80).addBox(-0.5357F, -0.3123F, 0.6852F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.4212F, -0.7096F, 0.1047F, 0.0F, 0.0F));

		PartDefinition neck1 = chest1.addOrReplaceChild("neck1", CubeListBuilder.create().texOffs(68, 53).addBox(-0.0357F, -1.0877F, -1.1802F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0991F, 0.0226F, 0.3646F, 0.0975F, -0.001F));

		PartDefinition cube_r19 = neck1.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(51, 80).addBox(-0.5357F, -0.9F, -1.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.8445F, -0.5867F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck5 = neck1.addOrReplaceChild("neck5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.8445F, -1.9867F, -0.044F, 0.1308F, -0.0057F));

		PartDefinition cube_r20 = neck5.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(60, 102).addBox(-0.0357F, -1.1F, 0.3F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.719F, -1.614F, 0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r21 = neck5.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(21, 85).addBox(-0.5357F, -0.9F, -2.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.4F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck = neck5.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1358F, -1.6905F, -0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r22 = neck.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(70, 80).addBox(-0.5357F, -0.8258F, -2.0016F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1044F, -0.0591F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r23 = neck.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(27, 68).addBox(-0.0357F, -1.0F, -0.2F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.3475F, -1.2722F, -0.1571F, 0.0F, 0.0F));

		PartDefinition neck2 = neck.addOrReplaceChild("neck2", CubeListBuilder.create().texOffs(85, 63).addBox(-0.5357F, -0.8178F, -1.9187F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4693F, -2.0782F, -0.4277F, 0.1252F, -0.0382F));

		PartDefinition cube_r24 = neck2.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(102, 99).addBox(0.0F, -0.8F, -1.3F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -0.9759F, -0.3944F, 0.0349F, 0.0F, 0.0F));

		PartDefinition neck3 = neck2.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.7492F, -1.8865F, 0.1091F, 0.1309F, 0.0028F));

		PartDefinition cube_r25 = neck3.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(80, 12).addBox(0.0F, -0.825F, -0.4F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, 0.1034F, -1.3168F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r26 = neck3.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(77, 80).addBox(-0.5357F, -0.3F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 0.202F, -0.4517F, -0.0873F, 0.0F, 0.0F));

		PartDefinition neck4 = neck3.addOrReplaceChild("neck4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.1662F, -1.9629F, 0.1747F, 0.043F, 0.0076F));

		PartDefinition cube_r27 = neck4.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(82, 95).addBox(0.0F, -0.7F, -1.1F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, 0.1034F, -0.3168F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r28 = neck4.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(0, 81).addBox(-0.5357F, -0.3F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, 0.202F, -0.4517F, -0.0873F, 0.0F, 0.0F));

		PartDefinition head = neck4.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.4263F, -1.7178F, 1.2828F, 0.0F, 0.0F));

		PartDefinition cube_r29 = head.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(85, 39).addBox(-1.0F, -0.6F, 0.175F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.0357F, -1.5264F, -2.7139F, -0.9338F, 0.0F, 0.0F));

		PartDefinition cube_r30 = head.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(40, 76).addBox(-1.0F, -1.1F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.0357F, -1.8718F, -1.4009F, -1.5621F, 0.0F, 0.0F));

		PartDefinition cube_r31 = head.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(49, 76).addBox(-1.0F, -1.25F, -1.85F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.0357F, -0.0034F, -0.6839F, -0.8639F, 0.0F, 0.0F));

		PartDefinition cube_r32 = head.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(45, 88).addBox(-1.0F, -0.2F, 0.1F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.0357F, 0.4518F, 0.4124F, 2.7053F, 0.0F, 0.0F));

		PartDefinition cube_r33 = head.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(77, 18).addBox(-1.0F, -1.2F, 0.2F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.0357F, -0.2266F, 1.162F, 2.4696F, 0.0F, 0.0F));

		PartDefinition cube_r34 = head.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(54, 70).addBox(-1.0F, -2.075F, -0.075F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.0357F, -1.8646F, -1.1138F, -3.1241F, 0.0F, 0.0F));

		PartDefinition cube_r35 = head.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(79, 46).addBox(-1.0F, -1.025F, -0.55F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, 0.1265F, -2.0233F, 1.8064F, 0.0F, 0.0F));

		PartDefinition cube_r36 = head.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(35, 35).addBox(-0.5F, -0.7F, -10.6F, 1.0F, 1.0F, 11.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(-0.0357F, -0.4046F, -3.7761F, -0.3272F, 0.0F, 0.0F));

		PartDefinition cube_r37 = head.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(30, 100).addBox(-0.5F, 0.525F, -0.825F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F))
				.texOffs(75, 99).addBox(-0.5F, -0.15F, -0.825F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, -0.8845F, 1.3786F, -0.6632F, 0.0F, 0.0F));

		PartDefinition cube_r38 = head.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(85, 101).addBox(-0.5F, -2.0714F, 0.5337F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, -2.7827F, -0.0124F, -1.8937F, 0.0F, 0.0F));

		PartDefinition cube_r39 = head.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(89, 30).addBox(-0.5F, -2.7641F, -1.4975F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(-0.0357F, -2.7827F, -0.0124F, 2.4522F, 0.0F, 0.0F));

		PartDefinition cube_r40 = head.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(19, 89).addBox(-0.5F, -2.8333F, -0.8023F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(-0.0357F, -2.7827F, -0.0124F, 2.5569F, 0.0F, 0.0F));

		PartDefinition cube_r41 = head.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(80, 7).addBox(-0.5F, -2.3006F, -1.8738F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.159F)), PartPose.offsetAndRotation(-0.0357F, -2.7827F, -0.0124F, 2.4696F, 0.0F, 0.0F));

		PartDefinition cube_r42 = head.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(97, 62).addBox(-0.5F, -2.1621F, -0.3438F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(-0.0357F, -2.7827F, -0.0124F, -2.33F, 0.0F, 0.0F));

		PartDefinition cube_r43 = head.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(86, 16).addBox(-0.5F, -0.5F, -1.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(-0.0357F, -1.4428F, -0.1846F, 2.1642F, 0.0F, 0.0F));

		PartDefinition cube_r44 = head.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(63, 88).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -3.2535F, -0.8094F, 1.0472F, 0.0F, 0.0F));

		PartDefinition cube_r45 = head.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(86, 72).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.0357F, -3.7712F, -2.7413F, 1.309F, 0.0F, 0.0F));

		PartDefinition cube_r46 = head.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(25, 76).addBox(-0.6916F, -3.6745F, -0.4561F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.1558F, -5.1032F, -9.9289F, -1.7759F, 0.0F, 0.0F));

		PartDefinition cube_r47 = head.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(80, 0).addBox(-0.5F, -0.0328F, -0.2899F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.0357F, -3.6112F, -2.558F, -1.8064F, 0.0F, 0.0F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0003F, 1.3097F, -2.3323F, -0.1954F, -0.0007F, -0.0012F));

		PartDefinition cube_r48 = jaw.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(49, 97).mirror().addBox(-0.1133F, -0.8537F, -0.7683F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -0.1582F, -2.0915F, 1.8251F, -0.0282F, -0.0081F));

		PartDefinition cube_r49 = jaw.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(97, 50).mirror().addBox(-0.1133F, -0.2684F, -1.5492F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -0.1582F, -2.0915F, 0.3066F, -0.0282F, -0.0081F));

		PartDefinition cube_r50 = jaw.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(16, 81).mirror().addBox(-0.1548F, -0.372F, -3.2022F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(71, 10).mirror().addBox(-0.1548F, 0.028F, -3.2022F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -0.1582F, -2.0915F, 0.3725F, -0.0626F, -0.0135F));

		PartDefinition cube_r51 = jaw.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(66, 25).mirror().addBox(-0.1548F, -0.5049F, -6.8907F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -0.1582F, -2.0915F, 0.4161F, -0.0626F, -0.0135F));

		PartDefinition cube_r52 = jaw.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(15, 56).mirror().addBox(-0.0552F, -0.4494F, -8.6569F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -0.1582F, -2.0915F, 0.407F, -0.0282F, -0.0081F));

		PartDefinition cube_r53 = jaw.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(0, 47).mirror().addBox(-0.0556F, -0.3679F, -15.3339F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -0.1582F, -2.0915F, 0.3983F, -0.0281F, -0.0086F));

		PartDefinition cube_r54 = jaw.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(100, 90).mirror().addBox(-0.0556F, -0.6431F, -7.3095F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(92, 100).mirror().addBox(-0.0556F, -0.6681F, -9.8095F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(100, 93).mirror().addBox(-0.0556F, -0.6181F, -10.9095F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(93, 67).mirror().addBox(-0.0556F, -0.8931F, -11.9095F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -0.1582F, -2.0915F, 0.3808F, -0.0281F, -0.0086F));

		PartDefinition cube_r55 = jaw.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(91, 76).mirror().addBox(-0.0556F, -2.1143F, -12.7122F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(60, 95).mirror().addBox(-0.0556F, -2.3143F, -13.4622F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -0.1582F, -2.0915F, 0.4681F, -0.0281F, -0.0086F));

		PartDefinition cube_r56 = jaw.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(93, 71).mirror().addBox(0.0248F, -1.1134F, -19.7483F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -1.8582F, 1.7085F, 0.3786F, 0.1424F, -0.3868F));

		PartDefinition cube_r57 = jaw.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(91, 11).mirror().addBox(0.1248F, -0.2888F, -18.5838F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -1.8582F, 1.7085F, 0.335F, 0.1424F, -0.3868F));

		PartDefinition cube_r58 = jaw.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(92, 0).mirror().addBox(3.1348F, -2.1122F, -20.9192F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(5, 92).mirror().addBox(3.1348F, -2.3122F, -21.6192F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -1.8582F, 1.7085F, 0.4272F, 0.299F, -0.3327F));

		PartDefinition cube_r59 = jaw.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(92, 51).mirror().addBox(3.1348F, -0.0434F, -20.2218F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -1.8582F, 1.7085F, 0.3224F, 0.299F, -0.3327F));

		PartDefinition cube_r60 = jaw.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(90, 94).mirror().addBox(-7.0865F, -4.0719F, -21.851F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -1.8582F, 1.7085F, 0.5042F, -0.199F, -0.3519F));

		PartDefinition cube_r61 = jaw.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(92, 55).mirror().addBox(-4.2606F, -2.1141F, -22.1861F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -1.8582F, 1.7085F, 0.4127F, -0.0718F, -0.3204F));

		PartDefinition cube_r62 = jaw.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(92, 59).mirror().addBox(-10.8486F, -7.5877F, -20.0463F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -1.8582F, 1.7085F, 0.7013F, -0.3545F, -0.4342F));

		PartDefinition cube_r63 = jaw.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(10, 92).mirror().addBox(-6.026F, -13.1362F, -20.1547F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -1.8582F, 1.7085F, 0.8935F, -0.1442F, -0.3758F));

		PartDefinition cube_r64 = jaw.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(85, 0).mirror().addBox(-5.3417F, 5.1048F, -22.6356F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -1.8582F, 1.7085F, 0.137F, -0.2563F, 0.0052F));

		PartDefinition cube_r65 = jaw.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(97, 56).mirror().addBox(2.5537F, 5.0758F, -21.4116F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -1.8582F, 1.7085F, 0.1356F, 0.1364F, -0.0016F));

		PartDefinition cube_r66 = jaw.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(11, 64).mirror().addBox(3.677F, 1.4058F, -21.2839F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -1.8582F, 1.7085F, 0.312F, 0.184F, 0.018F));

		PartDefinition cube_r67 = jaw.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(14, 85).mirror().addBox(-5.3417F, 8.5569F, -21.4266F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -1.8582F, 1.7085F, -0.0201F, -0.2563F, 0.0052F));

		PartDefinition cube_r68 = jaw.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(80, 59).mirror().addBox(-2.7302F, 9.5801F, -21.4266F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -1.8582F, 1.7085F, -0.087F, -0.2422F, 0.275F));

		PartDefinition cube_r69 = jaw.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(0, 64).mirror().addBox(3.677F, 3.3625F, -21.1403F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -1.8582F, 1.7085F, 0.2335F, 0.184F, 0.018F));

		PartDefinition cube_r70 = jaw.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(81, 68).mirror().addBox(6.0267F, 0.235F, -20.9804F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -1.8582F, 1.7085F, 0.3156F, 0.0648F, 0.5749F));

		PartDefinition cube_r71 = jaw.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(15, 101).mirror().addBox(5.1006F, -18.8534F, -11.0005F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -1.8582F, 1.7085F, 1.3927F, 0.0177F, 0.5749F));

		PartDefinition cube_r72 = jaw.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(101, 22).mirror().addBox(2.5537F, 6.2642F, -21.1422F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -1.8582F, 1.7085F, 0.0919F, 0.1364F, -0.0016F));

		PartDefinition cube_r73 = jaw.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(30, 97).mirror().addBox(4.3028F, 5.322F, -21.1422F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -1.8582F, 1.7085F, 0.1241F, 0.108F, 0.2606F));

		PartDefinition cube_r74 = jaw.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(81, 72).mirror().addBox(-0.5F, -2.0F, -0.6F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(-0.1777F, 5.5152F, -13.3037F, -1.1682F, -0.0281F, -0.0086F));

		PartDefinition cube_r75 = jaw.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(97, 53).mirror().addBox(-0.0723F, 1.248F, -0.829F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -0.0582F, -3.4915F, 1.6854F, -0.029F, -0.0041F));

		PartDefinition cube_r76 = jaw.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(7, 82).mirror().addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.155F)).mirror(false), PartPose.offsetAndRotation(-0.6284F, 0.241F, -1.0795F, 2.942F, -0.0291F, -0.0016F));

		PartDefinition cube_r77 = jaw.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(40, 88).mirror().addBox(-0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.6118F, 0.6664F, -1.6236F, -1.3515F, -0.0291F, -0.0016F));

		PartDefinition cube_r78 = jaw.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(71, 41).mirror().addBox(-0.1553F, 0.3525F, -3.3995F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -0.1582F, -2.0915F, 0.3985F, -0.0631F, -0.011F));

		PartDefinition cube_r79 = jaw.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(71, 53).mirror().addBox(-0.0568F, 0.0355F, -10.9024F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -0.1582F, -2.0915F, 0.42F, -0.0286F, -0.0062F));

		PartDefinition cube_r80 = jaw.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(34, 48).mirror().addBox(-0.056F, 0.1818F, -8.2037F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -0.1582F, -2.0915F, 0.4026F, -0.0287F, -0.0057F));

		PartDefinition cube_r81 = jaw.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(20, 95).mirror().addBox(-0.6613F, 0.1791F, 2.7016F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.0348F, 1.5491F, -4.4105F, 0.0607F, -0.0525F, 0.005F));

		PartDefinition cube_r82 = jaw.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(45, 70).mirror().addBox(-0.2306F, -0.1171F, -1.1202F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.0348F, 1.5491F, -4.4105F, -0.0428F, -0.2092F, -0.0047F));

		PartDefinition cube_r83 = jaw.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(97, 59).mirror().addBox(1.6459F, -19.5896F, -13.28F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -1.8582F, 1.7085F, 1.3673F, 0.0628F, 0.013F));

		PartDefinition cube_r84 = jaw.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(80, 101).mirror().addBox(0.9535F, 20.2102F, 10.7339F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(92, 63).mirror().addBox(0.9535F, 18.5102F, 10.7339F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -1.8582F, 1.7085F, -1.6874F, 0.0279F, 0.0091F));

		PartDefinition cube_r85 = jaw.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(15, 94).mirror().addBox(0.9535F, 19.6639F, 3.6501F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -1.8582F, 1.7085F, -1.3383F, 0.0279F, 0.0091F));

		PartDefinition cube_r86 = jaw.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(75, 88).mirror().addBox(0.9535F, 17.4043F, 0.8483F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9861F, -1.8582F, 1.7085F, -1.1987F, 0.0279F, 0.0091F));

		PartDefinition cube_r87 = jaw.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(45, 57).mirror().addBox(-0.5F, -0.525F, -2.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.0437F, 6.3917F, -18.2223F, 0.2323F, -0.0052F, -0.0018F));

		PartDefinition cube_r88 = jaw.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(71, 5).mirror().addBox(-0.5F, -0.5F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.147F)).mirror(false), PartPose.offsetAndRotation(-0.1409F, 8.2188F, -13.7823F, -1.4736F, -0.0281F, -0.0086F));

		PartDefinition cube_r89 = jaw.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(35, 88).mirror().addBox(-0.5F, -0.175F, -0.85F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.1482F, 8.5357F, -13.4251F, -2.739F, -0.0281F, -0.0086F));

		PartDefinition cube_r90 = jaw.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(63, 75).mirror().addBox(-0.5F, -0.175F, -0.15F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.149F)).mirror(false), PartPose.offsetAndRotation(-0.1698F, 8.265F, -12.7393F, 2.1479F, -0.0281F, -0.0086F));

		PartDefinition cube_r91 = jaw.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(52, 88).mirror().addBox(-0.5F, -2.875F, -0.15F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.1895F, 7.9087F, -12.1476F, 0.6644F, -0.0281F, -0.0086F));

		PartDefinition cube_r92 = jaw.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(72, 75).mirror().addBox(-0.143F, -0.857F, -2.857F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.147F)).mirror(false), PartPose.offsetAndRotation(-0.5655F, 7.4619F, -11.6123F, -0.7318F, -0.0281F, -0.0086F));

		PartDefinition cube_r93 = jaw.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(88, 67).mirror().addBox(-0.143F, -0.157F, -0.857F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(70, 88).mirror().addBox(-0.143F, -0.157F, -1.557F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.147F)).mirror(false), PartPose.offsetAndRotation(-0.5833F, 6.9219F, -11.1462F, -2.259F, -0.0281F, -0.0086F));

		PartDefinition cube_r94 = jaw.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(44, 84).mirror().addBox(-0.143F, -0.307F, -2.857F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.7333F, 6.9219F, -11.1462F, -2.259F, -0.0281F, -0.0086F));

		PartDefinition cube_r95 = jaw.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(51, 84).mirror().addBox(-0.5F, -0.55F, -0.225F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.4188F, 5.3622F, -10.1062F, -3.0008F, -0.0281F, -0.0086F));

		PartDefinition cube_r96 = jaw.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(63, 84).mirror().addBox(-0.5F, -0.4F, -0.75F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.3961F, 5.5203F, -10.8662F, 2.5843F, -0.0281F, -0.0086F));

		PartDefinition cube_r97 = jaw.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(101, 6).mirror().addBox(-0.5F, -0.675F, 0.05F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.3961F, 5.5203F, -10.8662F, 1.7116F, -0.0281F, -0.0086F));

		PartDefinition cube_r98 = jaw.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(70, 84).mirror().addBox(-0.5F, -0.525F, -0.325F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.3936F, 5.0003F, -11.1165F, 0.9F, -0.0281F, -0.0086F));

		PartDefinition cube_r99 = jaw.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(77, 84).mirror().addBox(-0.5F, -0.525F, -0.325F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.0935F, 5.0003F, -11.1165F, 0.9F, -0.0281F, -0.0086F));

		PartDefinition cube_r100 = jaw.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(101, 9).mirror().addBox(-0.5F, -0.675F, 0.05F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.0961F, 5.5203F, -10.8662F, 1.7116F, -0.0281F, -0.0086F));

		PartDefinition cube_r101 = jaw.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(84, 78).mirror().addBox(-0.5F, -0.4F, -0.75F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.0961F, 5.5203F, -10.8662F, 2.5843F, -0.0281F, -0.0086F));

		PartDefinition cube_r102 = jaw.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(84, 82).mirror().addBox(-0.5F, -0.55F, -0.225F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.1188F, 5.3622F, -10.1062F, -3.0008F, -0.0281F, -0.0086F));

		PartDefinition cube_r103 = jaw.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(0, 85).mirror().addBox(-0.143F, -0.307F, -2.857F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.4333F, 6.9219F, -11.1462F, -2.259F, -0.0281F, -0.0086F));

		PartDefinition cube_r104 = jaw.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(63, 70).mirror().addBox(-0.143F, -0.143F, -2.857F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.149F)).mirror(false), PartPose.offsetAndRotation(-0.4854F, 8.6118F, -14.1129F, -1.6481F, -0.0281F, -0.0086F));

		PartDefinition cube_r105 = jaw.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(71, 0).mirror().addBox(-0.143F, -0.143F, -2.857F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.147F)).mirror(false), PartPose.offsetAndRotation(-0.4662F, 8.5575F, -14.8105F, -1.8227F, -0.0281F, -0.0086F));

		PartDefinition cube_r106 = jaw.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(77, 26).mirror().addBox(-0.143F, -0.143F, -1.857F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.14F)).mirror(false)
				.texOffs(90, 90).mirror().addBox(-0.143F, 1.557F, -0.857F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.147F)).mirror(false), PartPose.offsetAndRotation(-0.4487F, 8.3829F, -15.4882F, -1.9099F, -0.0281F, -0.0086F));

		PartDefinition cube_r107 = jaw.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(78, 63).mirror().addBox(-0.5F, -1.5F, -1.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.147F)).mirror(false), PartPose.offsetAndRotation(-0.0866F, 7.2864F, -16.001F, -1.1245F, -0.0281F, -0.0086F));

		PartDefinition cube_r108 = jaw.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(45, 57).addBox(-0.5F, -0.525F, -2.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.0284F, 6.3917F, -18.2223F, 0.2323F, 0.0052F, 0.0018F));

		PartDefinition cube_r109 = jaw.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(75, 88).addBox(-1.9535F, 17.4043F, 0.8483F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, -1.8582F, 1.7085F, -1.1987F, -0.0279F, -0.0091F));

		PartDefinition cube_r110 = jaw.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(15, 94).addBox(-1.9535F, 19.6639F, 3.6501F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, -1.8582F, 1.7085F, -1.3383F, -0.0279F, -0.0091F));

		PartDefinition cube_r111 = jaw.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(92, 63).addBox(-1.9535F, 18.5102F, 10.7339F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.143F))
				.texOffs(80, 101).addBox(-1.9535F, 20.2102F, 10.7339F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, -1.8582F, 1.7085F, -1.6874F, -0.0279F, -0.0091F));

		PartDefinition cube_r112 = jaw.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(97, 59).addBox(-2.6459F, -19.5896F, -13.28F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, -1.8582F, 1.7085F, 1.3673F, -0.0628F, -0.013F));

		PartDefinition cube_r113 = jaw.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(45, 70).addBox(0.2306F, -0.1171F, -1.1202F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0372F, 1.5491F, -4.4105F, -0.0428F, 0.2092F, 0.0047F));

		PartDefinition cube_r114 = jaw.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(20, 95).addBox(0.6613F, 0.1791F, 2.7016F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0372F, 1.5491F, -4.4105F, 0.0607F, 0.0525F, -0.005F));

		PartDefinition cube_r115 = jaw.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(34, 48).addBox(-0.944F, 0.1818F, -8.2037F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9141F, -0.1582F, -2.0915F, 0.4026F, 0.0287F, 0.0057F));

		PartDefinition cube_r116 = jaw.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(71, 53).addBox(-0.9432F, 0.0355F, -10.9024F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9141F, -0.1582F, -2.0915F, 0.42F, 0.0286F, 0.0062F));

		PartDefinition cube_r117 = jaw.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(71, 41).addBox(-0.8447F, 0.3525F, -3.3995F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, -0.1582F, -2.0915F, 0.3985F, 0.0631F, 0.011F));

		PartDefinition cube_r118 = jaw.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(40, 88).addBox(-0.5F, -2.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.5398F, 0.6664F, -1.6236F, -1.3515F, 0.0291F, 0.0016F));

		PartDefinition cube_r119 = jaw.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(7, 82).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(0.5564F, 0.241F, -1.0795F, 2.942F, 0.0291F, 0.0016F));

		PartDefinition cube_r120 = jaw.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(97, 53).addBox(-0.9277F, 1.248F, -0.829F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.9141F, -0.0582F, -3.4915F, 1.6854F, 0.029F, 0.0041F));

		PartDefinition cube_r121 = jaw.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(0, 85).addBox(-0.857F, -0.307F, -2.857F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.3613F, 6.9219F, -11.1462F, -2.259F, 0.0281F, 0.0086F));

		PartDefinition cube_r122 = jaw.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(84, 82).addBox(-0.5F, -0.55F, -0.225F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.0468F, 5.3622F, -10.1062F, -3.0008F, 0.0281F, 0.0086F));

		PartDefinition cube_r123 = jaw.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(84, 78).addBox(-0.5F, -0.4F, -0.75F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.0241F, 5.5203F, -10.8662F, 2.5843F, 0.0281F, 0.0086F));

		PartDefinition cube_r124 = jaw.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(101, 9).addBox(-0.5F, -0.675F, 0.05F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.0241F, 5.5203F, -10.8662F, 1.7116F, 0.0281F, 0.0086F));

		PartDefinition cube_r125 = jaw.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(77, 84).addBox(-0.5F, -0.525F, -0.325F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.0215F, 5.0003F, -11.1165F, 0.9F, 0.0281F, 0.0086F));

		PartDefinition cube_r126 = jaw.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(70, 84).addBox(-0.5F, -0.525F, -0.325F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.3215F, 5.0003F, -11.1165F, 0.9F, 0.0281F, 0.0086F));

		PartDefinition cube_r127 = jaw.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(101, 6).addBox(-0.5F, -0.675F, 0.05F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.3241F, 5.5203F, -10.8662F, 1.7116F, 0.0281F, 0.0086F));

		PartDefinition cube_r128 = jaw.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(63, 84).addBox(-0.5F, -0.4F, -0.75F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.3241F, 5.5203F, -10.8662F, 2.5843F, 0.0281F, 0.0086F));

		PartDefinition cube_r129 = jaw.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(51, 84).addBox(-0.5F, -0.55F, -0.225F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.3468F, 5.3622F, -10.1062F, -3.0008F, 0.0281F, 0.0086F));

		PartDefinition cube_r130 = jaw.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(44, 84).addBox(-0.857F, -0.307F, -2.857F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.6613F, 6.9219F, -11.1462F, -2.259F, 0.0281F, 0.0086F));

		PartDefinition cube_r131 = jaw.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(70, 88).addBox(-0.857F, -0.157F, -1.557F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.147F))
				.texOffs(88, 67).addBox(-0.857F, -0.157F, -0.857F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.5112F, 6.9219F, -11.1462F, -2.259F, 0.0281F, 0.0086F));

		PartDefinition cube_r132 = jaw.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(72, 75).addBox(-0.857F, -0.857F, -2.857F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.147F)), PartPose.offsetAndRotation(0.4935F, 7.4619F, -11.6123F, -0.7318F, 0.0281F, 0.0086F));

		PartDefinition cube_r133 = jaw.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(52, 88).addBox(-0.5F, -2.875F, -0.15F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.1175F, 7.9087F, -12.1476F, 0.6644F, 0.0281F, 0.0086F));

		PartDefinition cube_r134 = jaw.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(63, 75).addBox(-0.5F, -0.175F, -0.15F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.149F)), PartPose.offsetAndRotation(0.0978F, 8.265F, -12.7393F, 2.1479F, 0.0281F, 0.0086F));

		PartDefinition cube_r135 = jaw.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(35, 88).addBox(-0.5F, -0.175F, -0.85F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.0762F, 8.5357F, -13.4251F, -2.739F, 0.0281F, 0.0086F));

		PartDefinition cube_r136 = jaw.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(90, 90).addBox(-0.857F, 1.557F, -0.857F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.147F))
				.texOffs(77, 26).addBox(-0.857F, -0.143F, -1.857F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(0.3767F, 8.3829F, -15.4882F, -1.9099F, 0.0281F, 0.0086F));

		PartDefinition cube_r137 = jaw.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(78, 63).addBox(-0.5F, -1.5F, -1.1F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.147F)), PartPose.offsetAndRotation(0.0146F, 7.2864F, -16.001F, -1.1245F, 0.0281F, 0.0086F));

		PartDefinition cube_r138 = jaw.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(71, 0).addBox(-0.857F, -0.143F, -2.857F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.147F)), PartPose.offsetAndRotation(0.3942F, 8.5575F, -14.8105F, -1.8227F, 0.0281F, 0.0086F));

		PartDefinition cube_r139 = jaw.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(63, 70).addBox(-0.857F, -0.143F, -2.857F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.149F)), PartPose.offsetAndRotation(0.4133F, 8.6118F, -14.1129F, -1.6481F, 0.0281F, 0.0086F));

		PartDefinition cube_r140 = jaw.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(71, 5).addBox(-0.5F, -0.5F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.147F)), PartPose.offsetAndRotation(0.0689F, 8.2188F, -13.7823F, -1.4736F, 0.0281F, 0.0086F));

		PartDefinition cube_r141 = jaw.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(81, 72).addBox(-0.5F, -2.0F, -0.6F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(0.1057F, 5.5152F, -13.3037F, -1.1682F, 0.0281F, 0.0086F));

		PartDefinition cube_r142 = jaw.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(30, 97).addBox(-5.3028F, 5.322F, -21.1422F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, -1.8582F, 1.7085F, 0.1241F, -0.108F, -0.2606F));

		PartDefinition cube_r143 = jaw.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(101, 22).addBox(-3.5536F, 6.2642F, -21.1422F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(0.9141F, -1.8582F, 1.7085F, 0.0919F, -0.1364F, 0.0016F));

		PartDefinition cube_r144 = jaw.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(15, 101).addBox(-6.1006F, -18.8534F, -11.0005F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, -1.8582F, 1.7085F, 1.3927F, -0.0177F, -0.5749F));

		PartDefinition cube_r145 = jaw.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(81, 68).addBox(-7.0267F, 0.235F, -20.9804F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, -1.8582F, 1.7085F, 0.3156F, -0.0648F, -0.5749F));

		PartDefinition cube_r146 = jaw.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(0, 64).addBox(-4.677F, 3.3625F, -21.1403F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, -1.8582F, 1.7085F, 0.2335F, -0.184F, -0.018F));

		PartDefinition cube_r147 = jaw.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(80, 59).addBox(1.7302F, 9.5801F, -21.4266F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, -1.8582F, 1.7085F, -0.087F, 0.2422F, -0.275F));

		PartDefinition cube_r148 = jaw.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(14, 85).addBox(4.3417F, 8.5569F, -21.4266F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, -1.8582F, 1.7085F, -0.0201F, 0.2563F, -0.0052F));

		PartDefinition cube_r149 = jaw.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(11, 64).addBox(-4.677F, 1.4058F, -21.2839F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(0.9141F, -1.8582F, 1.7085F, 0.312F, -0.184F, -0.018F));

		PartDefinition cube_r150 = jaw.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(97, 56).addBox(-3.5536F, 5.0758F, -21.4116F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, -1.8582F, 1.7085F, 0.1356F, -0.1364F, 0.0016F));

		PartDefinition cube_r151 = jaw.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(85, 0).addBox(4.3417F, 5.1048F, -22.6356F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(0.9141F, -1.8582F, 1.7085F, 0.137F, 0.2563F, -0.0052F));

		PartDefinition cube_r152 = jaw.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(10, 92).addBox(5.026F, -13.1362F, -20.1547F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, -1.8582F, 1.7085F, 0.8935F, 0.1442F, 0.3758F));

		PartDefinition cube_r153 = jaw.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(92, 59).addBox(9.8486F, -7.5877F, -20.0463F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, -1.8582F, 1.7085F, 0.7013F, 0.3545F, 0.4342F));

		PartDefinition cube_r154 = jaw.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(92, 55).addBox(3.2606F, -2.1141F, -22.1861F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, -1.8582F, 1.7085F, 0.4127F, 0.0718F, 0.3204F));

		PartDefinition cube_r155 = jaw.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(90, 94).addBox(6.0865F, -4.0719F, -21.851F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, -1.8582F, 1.7085F, 0.5042F, 0.199F, 0.3519F));

		PartDefinition cube_r156 = jaw.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(92, 51).addBox(-4.1348F, -0.0434F, -20.2218F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, -1.8582F, 1.7085F, 0.3224F, -0.299F, 0.3327F));

		PartDefinition cube_r157 = jaw.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(5, 92).addBox(-4.1348F, -2.3122F, -21.6192F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(92, 0).addBox(-4.1348F, -2.1122F, -20.9192F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, -1.8582F, 1.7085F, 0.4272F, -0.299F, 0.3327F));

		PartDefinition cube_r158 = jaw.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(91, 11).addBox(-1.1248F, -0.2888F, -18.5838F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, -1.8582F, 1.7085F, 0.335F, -0.1424F, 0.3868F));

		PartDefinition cube_r159 = jaw.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(93, 71).addBox(-1.0248F, -1.1134F, -19.7483F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, -1.8582F, 1.7085F, 0.3786F, -0.1424F, 0.3868F));

		PartDefinition cube_r160 = jaw.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(60, 95).addBox(-0.9444F, -2.3143F, -13.4622F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(91, 76).addBox(-0.9444F, -2.1143F, -12.7122F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, -0.1582F, -2.0915F, 0.4681F, 0.0281F, 0.0086F));

		PartDefinition cube_r161 = jaw.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(93, 67).addBox(-0.9444F, -0.8931F, -11.9095F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(100, 93).addBox(-0.9444F, -0.6181F, -10.9095F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(92, 100).addBox(-0.9444F, -0.6681F, -9.8095F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(100, 90).addBox(-0.9444F, -0.6431F, -7.3095F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9141F, -0.1582F, -2.0915F, 0.3808F, 0.0281F, 0.0086F));

		PartDefinition cube_r162 = jaw.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(0, 47).addBox(-0.9444F, -0.3679F, -15.3339F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(0.9141F, -0.1582F, -2.0915F, 0.3983F, 0.0281F, 0.0086F));

		PartDefinition cube_r163 = jaw.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(15, 56).addBox(-0.9448F, -0.4494F, -8.6569F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, -0.1582F, -2.0915F, 0.407F, 0.0282F, 0.0081F));

		PartDefinition cube_r164 = jaw.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(66, 25).addBox(-0.8452F, -0.5049F, -6.8907F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.9141F, -0.1582F, -2.0915F, 0.4161F, 0.0626F, 0.0135F));

		PartDefinition cube_r165 = jaw.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(71, 10).addBox(-0.8452F, 0.028F, -3.2022F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.148F))
				.texOffs(16, 81).addBox(-0.8452F, -0.372F, -3.2022F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, -0.1582F, -2.0915F, 0.3725F, 0.0626F, 0.0135F));

		PartDefinition cube_r166 = jaw.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(97, 50).addBox(-0.8867F, -0.2684F, -1.5492F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.9141F, -0.1582F, -2.0915F, 0.3066F, 0.0282F, 0.0081F));

		PartDefinition cube_r167 = jaw.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(49, 97).addBox(-0.8867F, -0.8537F, -0.7683F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, -0.1582F, -2.0915F, 1.8251F, 0.0282F, 0.0081F));

		PartDefinition leftFace = head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3693F, -10.815F, -34.3902F, 0.0F, 0.0175F, 0.0F));

		PartDefinition cube_r168 = leftFace.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(5, 96).addBox(-0.4175F, -0.5802F, -0.8689F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(95, 94).addBox(-0.2425F, -0.5802F, -0.8689F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.2432F, 8.8078F, 32.2255F, 2.7751F, -0.026F, -0.0034F));

		PartDefinition cube_r169 = leftFace.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(72, 70).addBox(-0.4914F, -0.4313F, -1.5119F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.5664F, 10.4739F, 33.1955F, 0.1527F, -0.0131F, 0.0F));

		PartDefinition cube_r170 = leftFace.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(102, 55).addBox(-0.4914F, -0.0591F, -0.072F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.5664F, 10.4739F, 33.1955F, 1.3701F, -0.0131F, 0.0F));

		PartDefinition cube_r171 = leftFace.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(96, 10).addBox(-0.4914F, -0.0185F, -1.2837F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F))
				.texOffs(96, 23).addBox(-0.5164F, -0.0185F, -1.4836F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.306F)), PartPose.offsetAndRotation(0.5664F, 10.4739F, 33.1955F, 2.8536F, -0.0131F, 0.0F));

		PartDefinition cube_r172 = leftFace.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(82, 31).addBox(-0.4914F, -0.7028F, -1.1762F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F))
				.texOffs(10, 96).addBox(-0.4914F, -0.7028F, -1.5762F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.5664F, 10.4739F, 33.1955F, 0.3534F, -0.0131F, 0.0F));

		PartDefinition cube_r173 = leftFace.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(37, 84).addBox(-0.5F, -0.8F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5257F, 9.1859F, 31.6989F, -3.0019F, -0.026F, -0.0034F));

		PartDefinition cube_r174 = leftFace.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(25, 102).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5224F, 8.5877F, 31.746F, -1.6493F, -0.026F, -0.0034F));

		PartDefinition cube_r175 = leftFace.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(20, 102).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.5119F, 8.0933F, 32.0857F, -0.6021F, -0.026F, -0.0034F));

		PartDefinition cube_r176 = leftFace.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(97, 0).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.4962F, 8.0098F, 32.6796F, 0.1397F, -0.026F, -0.0034F));

		PartDefinition cube_r177 = leftFace.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(96, 84).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.4855F, 8.3915F, 33.1425F, 0.8814F, -0.026F, -0.0034F));

		PartDefinition cube_r178 = leftFace.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(69, 100).addBox(-0.5F, -0.8F, 0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(64, 100).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.4798F, 9.5328F, 33.5132F, 1.885F, -0.026F, -0.0034F));

		PartDefinition cube_r179 = leftFace.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(0, 98).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4798F, 9.5328F, 33.5132F, 2.2341F, -0.026F, -0.0034F));

		PartDefinition cube_r180 = leftFace.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(40, 102).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4903F, 9.8979F, 33.041F, -2.7576F, -0.026F, -0.0034F));

		PartDefinition cube_r181 = leftFace.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(96, 75).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5114F, 10.1283F, 32.4914F, -1.4311F, -0.026F, -0.0034F));

		PartDefinition cube_r182 = leftFace.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(96, 81).addBox(-0.3223F, -1.1458F, -0.0898F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.3336F, 7.2038F, 31.8322F, -2.9086F, 0.0489F, 0.011F));

		PartDefinition cube_r183 = leftFace.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(85, 94).addBox(-0.5F, -1.4098F, -0.5282F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.5347F, 8.1691F, 30.3576F, 2.4063F, 0.1092F, -0.1348F));

		PartDefinition cube_r184 = leftFace.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(101, 77).addBox(-0.5F, -0.3863F, -0.1053F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.5347F, 8.1691F, 30.3576F, 1.1845F, 0.1092F, -0.1348F));

		PartDefinition cube_r185 = leftFace.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(57, 89).addBox(-0.5F, -1.675F, -0.425F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.366F, 7.3687F, 30.5621F, 1.1845F, 0.1092F, -0.0825F));

		PartDefinition cube_r186 = leftFace.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(29, 91).addBox(-0.3369F, -2.2055F, -0.8457F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.3336F, 7.2038F, 31.8322F, 1.2717F, 0.1016F, -0.0932F));

		PartDefinition cube_r187 = leftFace.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(7, 86).addBox(-0.3204F, -1.0394F, -0.524F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.0982F, 5.7118F, 24.4668F, 1.3772F, -0.0178F, -0.0607F));

		PartDefinition cube_r188 = leftFace.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(80, 39).addBox(-0.5792F, -5.778F, -0.7201F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.3336F, 7.2038F, 31.8322F, 1.3292F, -0.0165F, -0.0606F));

		PartDefinition cube_r189 = leftFace.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(19, 37).addBox(-0.7639F, -0.6538F, -5.6054F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.5887F, 7.7291F, 23.6233F, 2.821F, -0.0007F, -0.0694F));

		PartDefinition cube_r190 = leftFace.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(55, 102).addBox(-0.5F, 0.1F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F))
				.texOffs(102, 52).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.19F)), PartPose.offsetAndRotation(0.5249F, 11.1813F, 30.8984F, 0.9278F, -0.0152F, -0.0695F));

		PartDefinition cube_r191 = leftFace.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(102, 49).addBox(-0.5F, -0.8F, -0.675F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.4726F, 10.5106F, 31.2632F, 1.975F, -0.0152F, -0.0695F));

		PartDefinition cube_r192 = leftFace.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(45, 64).addBox(-0.6928F, -0.5789F, -9.1286F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.5887F, 7.7291F, 23.6233F, 2.804F, -0.0152F, -0.0695F));

		PartDefinition cube_r193 = leftFace.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(97, 100).addBox(-0.3809F, -0.4432F, -4.1063F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.209F))
				.texOffs(95, 97).addBox(-0.2809F, -0.4432F, -4.1063F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.5299F, 4.8641F, 16.7536F, -0.3602F, 0.1996F, 0.293F));

		PartDefinition cube_r194 = leftFace.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(70, 97).addBox(-0.2354F, -0.1014F, -4.1063F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.5299F, 4.8641F, 16.7536F, -0.4082F, -0.0358F, -0.274F));

		PartDefinition cube_r195 = leftFace.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(100, 96).addBox(-1.0F, -0.6446F, -0.8178F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.8378F, 3.737F, 13.0039F, -0.2364F, 0.3969F, 0.1864F));

		PartDefinition cube_r196 = leftFace.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(35, 100).addBox(-0.7088F, -0.6789F, -1.4178F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F))
				.texOffs(65, 97).addBox(-0.7088F, -0.6789F, -0.8178F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.8378F, 3.737F, 13.0039F, -0.4184F, 0.194F, -0.418F));

		PartDefinition cube_r197 = leftFace.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(101, 32).addBox(-0.7939F, -0.0668F, -3.6917F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.5299F, 4.8641F, 16.7536F, -0.4373F, -0.1371F, -0.0537F));

		PartDefinition cube_r198 = leftFace.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(87, 56).addBox(-0.7998F, 0.1021F, -0.1562F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.5299F, 4.8641F, 16.7536F, -1.973F, -0.1397F, -0.0585F));

		PartDefinition cube_r199 = leftFace.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(71, 58).addBox(-0.778F, -0.6126F, 0.5493F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.209F)), PartPose.offsetAndRotation(0.5299F, 4.8641F, 16.7536F, 2.7652F, 0.1009F, 0.3226F));

		PartDefinition cube_r200 = leftFace.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(45, 100).addBox(-0.8F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.8838F, 3.503F, 13.7071F, 1.5183F, 0.1139F, 0.5996F));

		PartDefinition cube_r201 = leftFace.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(60, 41).addBox(-0.8F, -0.8F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.6862F, 4.1318F, 15.3821F, 2.7836F, 0.1139F, 0.5996F));

		PartDefinition cube_r202 = leftFace.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(56, 64).addBox(-0.7939F, -0.5961F, -0.4508F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.5299F, 4.8641F, 16.7536F, 2.7915F, -0.1371F, -0.0537F));

		PartDefinition cube_r203 = leftFace.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(77, 95).addBox(-0.4745F, -0.9479F, -0.7716F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.8514F, 4.3304F, 12.5192F, 2.6524F, -0.013F, -0.3206F));

		PartDefinition cube_r204 = leftFace.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(44, 95).addBox(-0.725F, -1.0F, -0.075F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.7237F, 3.9994F, 11.8011F, 2.1962F, 0.1868F, -0.4329F));

		PartDefinition cube_r205 = leftFace.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(25, 95).addBox(-0.7F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.7237F, 3.9994F, 11.8011F, 2.5889F, 0.1868F, -0.4329F));

		PartDefinition cube_r206 = leftFace.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(95, 90).addBox(-0.4855F, -1.0462F, -0.2265F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.8514F, 4.3304F, 12.5192F, 2.6679F, 0.1012F, -0.439F));

		PartDefinition cube_r207 = leftFace.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(62, 91).addBox(-0.975F, -2.2429F, 2.6662F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(45, 91).addBox(-0.975F, -2.1429F, 2.0662F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.5299F, 4.8641F, 16.7536F, 2.7355F, -0.2367F, -0.318F));

		PartDefinition cube_r208 = leftFace.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(92, 38).addBox(-0.5F, -1.3F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.5122F, 4.8467F, 14.7752F, 2.6918F, -0.2367F, -0.318F));

		PartDefinition cube_r209 = leftFace.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(91, 84).addBox(-0.5F, -1.1F, 0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(24, 91).addBox(-0.5F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.4033F, 5.4857F, 16.0321F, 2.6046F, -0.2367F, -0.318F));

		PartDefinition cube_r210 = leftFace.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(93, 19).addBox(-0.5F, -1.075F, -0.575F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.3011F, 6.0742F, 18.3968F, 2.686F, -0.0039F, -0.07F));

		PartDefinition cube_r211 = leftFace.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(91, 24).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.2686F, 5.5084F, 16.5565F, 2.5551F, -0.0039F, -0.07F));

		PartDefinition cube_r212 = leftFace.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(93, 15).addBox(-0.5F, -1.0F, -0.55F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.2857F, 5.8115F, 17.6149F, 2.6423F, -0.0039F, -0.07F));

		PartDefinition cube_r213 = leftFace.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(94, 30).addBox(-0.5F, -1.0F, -0.6F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.3174F, 6.3529F, 19.2261F, 2.7296F, -0.0039F, -0.07F));

		PartDefinition cube_r214 = leftFace.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(91, 80).addBox(-0.5464F, -0.6663F, -0.9023F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.2887F, 6.7291F, 19.6233F, 2.7472F, -0.0088F, -0.0696F));

		PartDefinition cube_r215 = leftFace.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(85, 90).addBox(-0.4812F, -0.5795F, -4.173F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.2887F, 6.7291F, 19.6233F, 2.7432F, -0.0181F, -0.0678F));

		PartDefinition cube_r216 = leftFace.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(0, 76).addBox(-0.3348F, -0.4883F, -0.5466F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.0982F, 5.7118F, 24.4668F, 2.9554F, 0.004F, -0.0649F));

		PartDefinition cube_r217 = leftFace.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(58, 57).addBox(0.2637F, 1.2195F, -4.7015F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.199F)), PartPose.offsetAndRotation(-0.3889F, 6.3223F, 14.8686F, 2.7428F, -0.0309F, -0.0626F));

		PartDefinition cube_r218 = leftFace.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(86, 20).addBox(-0.5312F, -0.2014F, -1.7856F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.2887F, 6.7291F, 19.6233F, 2.7387F, -0.0157F, -0.0701F));

		PartDefinition cube_r219 = leftFace.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(5, 102).addBox(-0.8F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(102, 0).addBox(-1.4F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.7322F, 8.0614F, 34.4648F, 0.7186F, 0.6675F, -0.6347F));

		PartDefinition cube_r220 = leftFace.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(0, 37).addBox(-0.5312F, 0.1494F, -4.0469F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.193F))
				.texOffs(17, 47).addBox(-0.5312F, 0.7744F, -3.6469F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.2887F, 6.7291F, 19.6233F, 2.7562F, -0.0157F, -0.0701F));

		PartDefinition cube_r221 = leftFace.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(51, 48).addBox(-0.5F, -0.45F, -1.0F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.1798F, 5.5738F, 19.2097F, 2.7995F, -0.0312F, -0.0634F));

		PartDefinition cube_r222 = leftFace.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(0, 56).addBox(-0.8F, -0.8F, -0.2F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.394F, 3.8851F, 17.3731F, 2.9482F, -0.0157F, -0.0701F));

		PartDefinition cube_r223 = leftFace.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(37, 9).addBox(-0.5F, -0.8F, -6.8F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.0948F, 3.9062F, 17.3683F, 2.9307F, -0.0157F, -0.0701F));

		PartDefinition cube_r224 = leftFace.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(37, 0).addBox(-0.5F, -0.8F, -6.8F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.0948F, 3.9062F, 17.3683F, 2.826F, -0.0157F, -0.0701F));

		PartDefinition cube_r225 = leftFace.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(86, 47).addBox(-0.5F, -0.425F, -0.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.225F, 5.9891F, 23.6033F, 0.1955F, -0.0324F, -0.0683F));

		PartDefinition cube_r226 = leftFace.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(10, 102).addBox(-0.5F, -1.1F, 0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.321F, 7.3098F, 23.3873F, 0.9454F, -0.0166F, -0.0699F));

		PartDefinition cube_r227 = leftFace.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(102, 35).addBox(-0.5F, -0.55F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.321F, 7.3098F, 23.3873F, 2.2981F, -0.0166F, -0.0699F));

		PartDefinition cube_r228 = leftFace.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(87, 4).addBox(-0.5F, 0.1F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.3067F, 6.9416F, 22.6987F, 1.7745F, -0.0166F, -0.0699F));

		PartDefinition cube_r229 = leftFace.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(37, 80).addBox(-0.5F, -0.2F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.322F, 7.9299F, 22.5307F, 2.8656F, -0.025F, -0.0674F));

		PartDefinition cube_r230 = leftFace.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(44, 80).addBox(-0.4748F, -0.1789F, -3.3456F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.2887F, 6.7291F, 19.6233F, 2.7434F, -0.025F, -0.0674F));

		PartDefinition cube_r231 = leftFace.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(96, 78).addBox(-1.4F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(96, 34).addBox(-0.8F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.7237F, 10.6194F, 35.2976F, -0.4784F, 0.4608F, 0.7867F));

		PartDefinition cube_r232 = leftFace.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(16, 70).addBox(-0.5132F, 1.8176F, -0.2896F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.3336F, 7.2038F, 31.8322F, -1.8078F, 0.0643F, -0.0331F));

		PartDefinition cube_r233 = leftFace.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(80, 90).addBox(-0.3828F, -0.1106F, -0.2899F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.3336F, 7.2038F, 31.8322F, -1.8097F, 0.1332F, -0.0454F));

		PartDefinition rightFace = head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2979F, -10.815F, -34.3902F, 0.0F, -0.0175F, 0.0F));

		PartDefinition cube_r234 = rightFace.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(5, 96).mirror().addBox(-0.5825F, -0.5802F, -0.8689F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(95, 94).mirror().addBox(-0.7575F, -0.5802F, -0.8689F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-0.2432F, 8.8078F, 32.2255F, 2.7751F, 0.026F, 0.0034F));

		PartDefinition cube_r235 = rightFace.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(72, 70).mirror().addBox(-0.5086F, -0.4313F, -1.5119F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.5664F, 10.4739F, 33.1955F, 0.1527F, 0.0131F, 0.0F));

		PartDefinition cube_r236 = rightFace.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(102, 55).mirror().addBox(-0.5086F, -0.0591F, -0.072F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.5664F, 10.4739F, 33.1955F, 1.3701F, 0.0131F, 0.0F));

		PartDefinition cube_r237 = rightFace.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(96, 10).mirror().addBox(-0.5086F, -0.0185F, -1.2837F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false)
				.texOffs(96, 23).mirror().addBox(-0.4836F, -0.0185F, -1.4836F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.306F)).mirror(false), PartPose.offsetAndRotation(-0.5664F, 10.4739F, 33.1955F, 2.8536F, 0.0131F, 0.0F));

		PartDefinition cube_r238 = rightFace.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(82, 31).mirror().addBox(-0.5086F, -0.7028F, -1.1762F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(10, 96).mirror().addBox(-0.5086F, -0.7028F, -1.5762F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.5664F, 10.4739F, 33.1955F, 0.3534F, 0.0131F, 0.0F));

		PartDefinition cube_r239 = rightFace.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(37, 84).mirror().addBox(-0.5F, -0.8F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.5257F, 9.1859F, 31.6989F, -3.0019F, 0.026F, 0.0034F));

		PartDefinition cube_r240 = rightFace.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(25, 102).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.5224F, 8.5877F, 31.746F, -1.6493F, 0.026F, 0.0034F));

		PartDefinition cube_r241 = rightFace.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(20, 102).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.5119F, 8.0933F, 32.0857F, -0.6021F, 0.026F, 0.0034F));

		PartDefinition cube_r242 = rightFace.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(97, 0).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.4962F, 8.0098F, 32.6796F, 0.1397F, 0.026F, 0.0034F));

		PartDefinition cube_r243 = rightFace.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(96, 84).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.4855F, 8.3915F, 33.1425F, 0.8814F, 0.026F, 0.0034F));

		PartDefinition cube_r244 = rightFace.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(69, 100).mirror().addBox(-0.5F, -0.8F, 0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(64, 100).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.4798F, 9.5328F, 33.5132F, 1.885F, 0.026F, 0.0034F));

		PartDefinition cube_r245 = rightFace.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(0, 98).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4798F, 9.5328F, 33.5132F, 2.2341F, 0.026F, 0.0034F));

		PartDefinition cube_r246 = rightFace.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(40, 102).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4903F, 9.8979F, 33.041F, -2.7576F, 0.026F, 0.0034F));

		PartDefinition cube_r247 = rightFace.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(96, 75).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.5114F, 10.1283F, 32.4914F, -1.4311F, 0.026F, 0.0034F));

		PartDefinition cube_r248 = rightFace.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(96, 81).mirror().addBox(-0.6777F, -1.1458F, -0.0898F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.3336F, 7.2038F, 31.8322F, -2.9086F, -0.0489F, -0.011F));

		PartDefinition cube_r249 = rightFace.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(85, 94).mirror().addBox(-0.5F, -1.4098F, -0.5282F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.5347F, 8.1691F, 30.3576F, 2.4063F, -0.1092F, 0.1348F));

		PartDefinition cube_r250 = rightFace.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(101, 77).mirror().addBox(-0.5F, -0.3863F, -0.1053F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.5347F, 8.1691F, 30.3576F, 1.1845F, -0.1092F, 0.1348F));

		PartDefinition cube_r251 = rightFace.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(57, 89).mirror().addBox(-0.5F, -1.675F, -0.425F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.366F, 7.3687F, 30.5621F, 1.1845F, -0.1092F, 0.0825F));

		PartDefinition cube_r252 = rightFace.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(29, 91).mirror().addBox(-0.6631F, -2.2055F, -0.8457F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.3336F, 7.2038F, 31.8322F, 1.2717F, -0.1016F, 0.0932F));

		PartDefinition cube_r253 = rightFace.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(7, 86).mirror().addBox(-0.6796F, -1.0394F, -0.524F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.0982F, 5.7118F, 24.4668F, 1.3772F, 0.0178F, 0.0607F));

		PartDefinition cube_r254 = rightFace.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(80, 39).mirror().addBox(-0.4208F, -5.778F, -0.7201F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.3336F, 7.2038F, 31.8322F, 1.3292F, 0.0165F, 0.0606F));

		PartDefinition cube_r255 = rightFace.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(19, 37).mirror().addBox(-0.2361F, -0.6538F, -5.6054F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.5887F, 7.7291F, 23.6233F, 2.821F, 0.0007F, 0.0694F));

		PartDefinition cube_r256 = rightFace.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(55, 102).mirror().addBox(-0.5F, 0.1F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false)
				.texOffs(102, 52).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.19F)).mirror(false), PartPose.offsetAndRotation(-0.5249F, 11.1813F, 30.8984F, 0.9278F, 0.0152F, 0.0695F));

		PartDefinition cube_r257 = rightFace.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(102, 49).mirror().addBox(-0.5F, -0.8F, -0.675F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.4726F, 10.5106F, 31.2632F, 1.975F, 0.0152F, 0.0695F));

		PartDefinition cube_r258 = rightFace.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(45, 64).mirror().addBox(-0.3072F, -0.5789F, -9.1286F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.5887F, 7.7291F, 23.6233F, 2.804F, 0.0152F, 0.0695F));

		PartDefinition cube_r259 = rightFace.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(97, 100).mirror().addBox(-0.6191F, -0.4432F, -4.1063F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.209F)).mirror(false)
				.texOffs(95, 97).mirror().addBox(-0.7191F, -0.4432F, -4.1063F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.5299F, 4.8641F, 16.7536F, -0.3602F, -0.1996F, -0.293F));

		PartDefinition cube_r260 = rightFace.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(70, 97).mirror().addBox(-0.7647F, -0.1014F, -4.1063F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.5299F, 4.8641F, 16.7536F, -0.4082F, 0.0358F, 0.274F));

		PartDefinition cube_r261 = rightFace.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(100, 96).mirror().addBox(0.0F, -0.6446F, -0.8178F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.8378F, 3.737F, 13.0039F, -0.2364F, -0.3969F, -0.1864F));

		PartDefinition cube_r262 = rightFace.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(35, 100).mirror().addBox(-0.2912F, -0.6789F, -1.4178F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(65, 97).mirror().addBox(-0.2912F, -0.6789F, -0.8178F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.8378F, 3.737F, 13.0039F, -0.4184F, -0.194F, 0.418F));

		PartDefinition cube_r263 = rightFace.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(101, 32).mirror().addBox(-0.2061F, -0.0668F, -3.6917F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.5299F, 4.8641F, 16.7536F, -0.4373F, 0.1371F, 0.0537F));

		PartDefinition cube_r264 = rightFace.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(87, 56).mirror().addBox(-0.2002F, 0.1021F, -0.1562F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.5299F, 4.8641F, 16.7536F, -1.973F, 0.1397F, 0.0585F));

		PartDefinition cube_r265 = rightFace.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(71, 58).mirror().addBox(-0.222F, -0.6126F, 0.5493F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.209F)).mirror(false), PartPose.offsetAndRotation(-0.5299F, 4.8641F, 16.7536F, 2.7652F, -0.1009F, -0.3226F));

		PartDefinition cube_r266 = rightFace.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(45, 100).mirror().addBox(-0.2F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.8838F, 3.503F, 13.7071F, 1.5183F, -0.1139F, -0.5996F));

		PartDefinition cube_r267 = rightFace.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(60, 41).mirror().addBox(-0.2F, -0.8F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.6862F, 4.1318F, 15.3821F, 2.7836F, -0.1139F, -0.5996F));

		PartDefinition cube_r268 = rightFace.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(56, 64).mirror().addBox(-0.2061F, -0.5961F, -0.4508F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.5299F, 4.8641F, 16.7536F, 2.7915F, 0.1371F, 0.0537F));

		PartDefinition cube_r269 = rightFace.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(77, 95).mirror().addBox(-0.5255F, -0.9479F, -0.7716F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.8514F, 4.3304F, 12.5192F, 2.6524F, 0.013F, 0.3206F));

		PartDefinition cube_r270 = rightFace.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(44, 95).mirror().addBox(-0.275F, -1.0F, -0.075F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.7237F, 3.9994F, 11.8011F, 2.1962F, -0.1868F, 0.4329F));

		PartDefinition cube_r271 = rightFace.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(25, 95).mirror().addBox(-0.3F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.7237F, 3.9994F, 11.8011F, 2.5889F, -0.1868F, 0.4329F));

		PartDefinition cube_r272 = rightFace.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(95, 90).mirror().addBox(-0.5145F, -1.0462F, -0.2265F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.8514F, 4.3304F, 12.5192F, 2.6679F, -0.1012F, 0.439F));

		PartDefinition cube_r273 = rightFace.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(62, 91).mirror().addBox(-0.025F, -2.2429F, 2.6662F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(45, 91).mirror().addBox(-0.025F, -2.1429F, 2.0662F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.5299F, 4.8641F, 16.7536F, 2.7355F, 0.2367F, 0.318F));

		PartDefinition cube_r274 = rightFace.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(92, 38).mirror().addBox(-0.5F, -1.3F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.5122F, 4.8467F, 14.7752F, 2.6918F, 0.2367F, 0.318F));

		PartDefinition cube_r275 = rightFace.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(91, 84).mirror().addBox(-0.5F, -1.1F, 0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(24, 91).mirror().addBox(-0.5F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.4033F, 5.4857F, 16.0321F, 2.6046F, 0.2367F, 0.318F));

		PartDefinition cube_r276 = rightFace.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(93, 19).mirror().addBox(-0.5F, -1.075F, -0.575F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.3011F, 6.0742F, 18.3968F, 2.686F, 0.0039F, 0.07F));

		PartDefinition cube_r277 = rightFace.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(91, 24).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.2686F, 5.5084F, 16.5565F, 2.5551F, 0.0039F, 0.07F));

		PartDefinition cube_r278 = rightFace.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(93, 15).mirror().addBox(-0.5F, -1.0F, -0.55F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.2857F, 5.8115F, 17.6149F, 2.6423F, 0.0039F, 0.07F));

		PartDefinition cube_r279 = rightFace.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(94, 30).mirror().addBox(-0.5F, -1.0F, -0.6F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.3174F, 6.3529F, 19.2261F, 2.7296F, 0.0039F, 0.07F));

		PartDefinition cube_r280 = rightFace.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(91, 80).mirror().addBox(-0.4536F, -0.6663F, -0.9023F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.2887F, 6.7291F, 19.6233F, 2.7472F, 0.0088F, 0.0696F));

		PartDefinition cube_r281 = rightFace.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(85, 90).mirror().addBox(-0.5188F, -0.5795F, -4.173F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.2887F, 6.7291F, 19.6233F, 2.7432F, 0.0181F, 0.0678F));

		PartDefinition cube_r282 = rightFace.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(0, 76).mirror().addBox(-0.6652F, -0.4883F, -0.5466F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.0982F, 5.7118F, 24.4668F, 2.9554F, -0.004F, 0.0649F));

		PartDefinition cube_r283 = rightFace.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(58, 57).mirror().addBox(-1.2637F, 1.2195F, -4.7015F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.199F)).mirror(false), PartPose.offsetAndRotation(0.3889F, 6.3223F, 14.8686F, 2.7428F, 0.0309F, 0.0626F));

		PartDefinition cube_r284 = rightFace.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(86, 20).mirror().addBox(-0.4688F, -0.2014F, -1.7856F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.2887F, 6.7291F, 19.6233F, 2.7387F, 0.0157F, 0.0701F));

		PartDefinition cube_r285 = rightFace.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(5, 102).mirror().addBox(-0.2F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(102, 0).mirror().addBox(0.4F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.7322F, 8.0614F, 34.4648F, 0.7186F, -0.6675F, 0.6347F));

		PartDefinition cube_r286 = rightFace.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(0, 37).mirror().addBox(-0.4688F, 0.1494F, -4.0469F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.193F)).mirror(false)
				.texOffs(17, 47).mirror().addBox(-0.4688F, 0.7744F, -3.6469F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.2887F, 6.7291F, 19.6233F, 2.7562F, 0.0157F, 0.0701F));

		PartDefinition cube_r287 = rightFace.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(51, 48).mirror().addBox(-0.5F, -0.45F, -1.0F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.1798F, 5.5738F, 19.2097F, 2.7995F, 0.0312F, 0.0634F));

		PartDefinition cube_r288 = rightFace.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(0, 56).mirror().addBox(-0.2F, -0.8F, -0.2F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.394F, 3.8851F, 17.3731F, 2.9482F, 0.0157F, 0.0701F));

		PartDefinition cube_r289 = rightFace.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(37, 9).mirror().addBox(-0.5F, -0.8F, -6.8F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.0948F, 3.9062F, 17.3683F, 2.9307F, 0.0157F, 0.0701F));

		PartDefinition cube_r290 = rightFace.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(37, 0).mirror().addBox(-0.5F, -0.8F, -6.8F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.0948F, 3.9062F, 17.3683F, 2.826F, 0.0157F, 0.0701F));

		PartDefinition cube_r291 = rightFace.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(86, 47).mirror().addBox(-0.5F, -0.425F, -0.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.225F, 5.9891F, 23.6033F, 0.1955F, 0.0324F, 0.0683F));

		PartDefinition cube_r292 = rightFace.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(10, 102).mirror().addBox(-0.5F, -1.1F, 0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.321F, 7.3098F, 23.3873F, 0.9454F, 0.0166F, 0.0699F));

		PartDefinition cube_r293 = rightFace.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(102, 35).mirror().addBox(-0.5F, -0.55F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.321F, 7.3098F, 23.3873F, 2.2981F, 0.0166F, 0.0699F));

		PartDefinition cube_r294 = rightFace.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(87, 4).mirror().addBox(-0.5F, 0.1F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.3067F, 6.9416F, 22.6987F, 1.7745F, 0.0166F, 0.0699F));

		PartDefinition cube_r295 = rightFace.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(37, 80).mirror().addBox(-0.5F, -0.2F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.322F, 7.9299F, 22.5307F, 2.8656F, 0.025F, 0.0674F));

		PartDefinition cube_r296 = rightFace.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(44, 80).mirror().addBox(-0.5252F, -0.1789F, -3.3456F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.2887F, 6.7291F, 19.6233F, 2.7434F, 0.025F, 0.0674F));

		PartDefinition cube_r297 = rightFace.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(96, 78).mirror().addBox(0.4F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(96, 34).mirror().addBox(-0.2F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.7237F, 10.6194F, 35.2976F, -0.4784F, -0.4608F, -0.7867F));

		PartDefinition cube_r298 = rightFace.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(16, 70).mirror().addBox(-0.4868F, 1.8176F, -0.2896F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.3336F, 7.2038F, 31.8322F, -1.8078F, -0.0643F, 0.0331F));

		PartDefinition cube_r299 = rightFace.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(80, 90).mirror().addBox(-0.6172F, -0.1106F, -0.2899F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.3336F, 7.2038F, 31.8322F, -1.8097F, -0.1332F, 0.0454F));

		PartDefinition leftwing1 = chest1.addOrReplaceChild("leftwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(3.2058F, 1.2479F, 3.5194F, -0.5292F, -0.5233F, -0.5756F));

		PartDefinition cube_r300 = leftwing1.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(12, 89).addBox(0.1F, 0.8F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8269F, 0.7275F, -1.4367F, -1.1373F, 0.4249F, 0.1885F));

		PartDefinition cube_r301 = leftwing1.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(66, 31).addBox(-4.925F, -0.425F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(8.2594F, 1.5636F, -3.4552F, -1.1532F, 0.3375F, 0.1459F));

		PartDefinition cube_r302 = leftwing1.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(73, 15).addBox(-2.5F, 0.1F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.2779F, 0.7072F, -1.3878F, -1.1695F, 0.2013F, 0.0846F));

		PartDefinition cube_r303 = leftwing1.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(54, 16).addBox(-2.5F, -0.2F, -0.5F, 8.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(3.2779F, 0.7072F, -1.3878F, -1.1339F, 0.4407F, 0.1966F));

		PartDefinition cube_r304 = leftwing1.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(101, 83).addBox(-0.575F, -1.425F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F))
				.texOffs(101, 80).addBox(-0.575F, -0.725F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.1876F, 0.2754F, -0.3452F, -1.0208F, 0.7493F, 0.3956F));

		PartDefinition cube_r305 = leftwing1.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(89, 35).addBox(-0.025F, -1.2F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0517F, 0.4829F, -0.8462F, -1.0751F, 0.6358F, 0.3107F));

		PartDefinition cube_r306 = leftwing1.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(72, 93).addBox(0.025F, -0.825F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.6185F, 0.6246F, -1.1884F, -1.1556F, 0.3215F, 0.1384F));

		PartDefinition cube_r307 = leftwing1.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(34, 93).addBox(0.075F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0042F, 0.4487F, -0.7637F, -1.0751F, -0.6358F, -0.3107F));

		PartDefinition cube_r308 = leftwing1.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(28, 88).addBox(-0.7F, -0.2F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(1.7903F, 0.8913F, -1.8323F, 0.1463F, 1.1736F, 1.7293F));

		PartDefinition cube_r309 = leftwing1.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(87, 8).addBox(-0.525F, -1.15F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(1.6804F, 0.5861F, -1.0955F, 1.0483F, 0.6968F, 2.7876F));

		PartDefinition cube_r310 = leftwing1.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(55, 94).addBox(-0.975F, -0.85F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(1.756F, 1.0361F, -2.1817F, -1.0121F, 0.7642F, 0.4082F));

		PartDefinition leftwing2 = leftwing1.addOrReplaceChild("leftwing2", CubeListBuilder.create().texOffs(30, 63).addBox(-0.7789F, -0.0386F, -0.7429F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(8.185F, 1.253F, -3.9038F, -2.1836F, 0.5686F, 2.7788F));

		PartDefinition cube_r311 = leftwing2.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(35, 63).addBox(0.4F, -7.5F, -0.5F, 1.0F, 13.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.1789F, 7.4614F, -0.4429F, 0.0F, 0.0F, 0.0218F));

		PartDefinition cube_r312 = leftwing2.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(0, 89).addBox(-0.5F, -2.8F, -0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(1.5298F, 13.0201F, -0.6215F, 0.0F, -1.5708F, 0.4451F));

		PartDefinition cube_r313 = leftwing2.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(0, 94).addBox(-1.5824F, -1.7179F, -0.5068F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.2364F, 13.8119F, 0.461F, 0.0F, -1.5708F, 0.829F));

		PartDefinition leftwing3 = leftwing2.addOrReplaceChild("leftwing3", CubeListBuilder.create().texOffs(22, 64).addBox(-1.1096F, 0.6238F, 0.049F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.11F))
				.texOffs(11, 70).addBox(-0.6096F, 0.6238F, 0.049F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.115F)), PartPose.offsetAndRotation(-0.552F, 12.8396F, -0.9456F, 0.0049F, 0.1097F, 0.7303F));

		PartDefinition cube_r314 = leftwing3.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(84, 86).addBox(-0.2F, -0.8F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(-0.6096F, 0.9238F, 0.549F, 0.0F, 0.0F, -0.48F));

		PartDefinition lefthand2 = leftwing3.addOrReplaceChild("lefthand2", CubeListBuilder.create().texOffs(54, 9).addBox(-2.0495F, -0.3636F, -0.0678F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0692F, 9.5924F, 0.1547F, -1.5616F, -0.1525F, -0.7835F));

		PartDefinition leftwing4 = leftwing3.addOrReplaceChild("leftwing4", CubeListBuilder.create().texOffs(0, 0).addBox(-0.8049F, -0.5664F, 0.146F, 1.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3452F, 10.1452F, 0.5887F, 1.3812F, -1.2605F, -2.9812F));

		PartDefinition leftwing5 = leftwing4.addOrReplaceChild("leftwing5", CubeListBuilder.create().texOffs(0, 19).addBox(-0.3057F, -0.7945F, -0.1036F, 1.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4702F, 0.2189F, 17.0124F, 0.3655F, 0.0656F, -0.1005F));

		PartDefinition leftwing6 = leftwing5.addOrReplaceChild("leftwing6", CubeListBuilder.create().texOffs(35, 19).addBox(-0.0991F, -0.8283F, -0.087F, 1.0F, 1.0F, 14.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.3483F, 0.1652F, 15.867F, 0.2272F, 0.0585F, -0.0613F));

		PartDefinition leftwing7 = leftwing6.addOrReplaceChild("leftwing7", CubeListBuilder.create().texOffs(54, 0).addBox(-0.3027F, -0.5905F, -0.0992F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.2065F, -0.2041F, 13.794F, 0.2158F, -0.0135F, -0.0431F));

		PartDefinition rightwing1 = chest1.addOrReplaceChild("rightwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.2773F, 1.2479F, 3.5194F, -0.588F, 0.694F, 0.3237F));

		PartDefinition cube_r315 = rightwing1.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(12, 89).mirror().addBox(-2.1F, 0.8F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-5.8269F, 0.7275F, -1.4367F, -1.1373F, -0.4249F, -0.1885F));

		PartDefinition cube_r316 = rightwing1.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(66, 31).mirror().addBox(-0.075F, -0.425F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(-8.2594F, 1.5636F, -3.4552F, -1.1532F, -0.3375F, -0.1459F));

		PartDefinition cube_r317 = rightwing1.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(73, 15).mirror().addBox(-1.5F, 0.1F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-3.2779F, 0.7072F, -1.3878F, -1.1695F, -0.2013F, -0.0846F));

		PartDefinition cube_r318 = rightwing1.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(54, 16).mirror().addBox(-5.5F, -0.2F, -0.5F, 8.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)).mirror(false), PartPose.offsetAndRotation(-3.2779F, 0.7072F, -1.3878F, -1.1339F, -0.4407F, -0.1966F));

		PartDefinition cube_r319 = rightwing1.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(101, 83).mirror().addBox(-0.425F, -1.425F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F)).mirror(false)
				.texOffs(101, 80).mirror().addBox(-0.425F, -0.725F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)).mirror(false), PartPose.offsetAndRotation(-0.1876F, 0.2754F, -0.3452F, -1.0208F, -0.7493F, -0.3956F));

		PartDefinition cube_r320 = rightwing1.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(89, 35).mirror().addBox(-1.975F, -1.2F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.0517F, 0.4829F, -0.8462F, -1.0751F, -0.6358F, -0.3107F));

		PartDefinition cube_r321 = rightwing1.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(72, 93).mirror().addBox(-1.025F, -0.825F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.6185F, 0.6246F, -1.1884F, -1.1556F, -0.3215F, -0.1384F));

		PartDefinition cube_r322 = rightwing1.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(34, 93).mirror().addBox(-1.075F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0042F, 0.4487F, -0.7637F, -1.0751F, 0.6358F, 0.3107F));

		PartDefinition cube_r323 = rightwing1.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(28, 88).mirror().addBox(-1.3F, -0.2F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-1.7903F, 0.8913F, -1.8323F, 0.1463F, -1.1736F, -1.7293F));

		PartDefinition cube_r324 = rightwing1.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(87, 8).mirror().addBox(-1.475F, -1.15F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-1.6804F, 0.5861F, -1.0955F, 1.0483F, -0.6968F, -2.7876F));

		PartDefinition cube_r325 = rightwing1.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(55, 94).mirror().addBox(-0.025F, -0.85F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.008F)).mirror(false), PartPose.offsetAndRotation(-1.756F, 1.0361F, -2.1817F, -1.0121F, -0.7642F, -0.4082F));

		PartDefinition rightwing2 = rightwing1.addOrReplaceChild("rightwing2", CubeListBuilder.create().texOffs(30, 63).mirror().addBox(-0.2211F, -0.0386F, -0.7429F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-8.2679F, 1.2271F, -3.8532F, -2.1244F, -0.486F, -2.8964F));

		PartDefinition cube_r326 = rightwing2.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(35, 63).mirror().addBox(-1.4F, -7.5F, -0.5F, 1.0F, 13.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.1789F, 7.4614F, -0.4429F, 0.0F, 0.0F, -0.0218F));

		PartDefinition cube_r327 = rightwing2.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(0, 89).mirror().addBox(-0.5F, -2.8F, -0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.21F)).mirror(false), PartPose.offsetAndRotation(-1.5298F, 13.0202F, -0.6215F, 0.0F, 1.5708F, -0.4451F));

		PartDefinition cube_r328 = rightwing2.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(0, 94).mirror().addBox(0.5824F, -1.7179F, -0.5068F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.21F)).mirror(false), PartPose.offsetAndRotation(-0.2364F, 13.8119F, 0.461F, 0.0F, 1.5708F, -0.829F));

		PartDefinition rightwing3 = rightwing2.addOrReplaceChild("rightwing3", CubeListBuilder.create().texOffs(22, 64).mirror().addBox(0.1096F, 0.6238F, 0.049F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.11F)).mirror(false)
				.texOffs(11, 70).mirror().addBox(-0.3904F, 0.6238F, 0.049F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.115F)).mirror(false), PartPose.offsetAndRotation(0.552F, 12.8396F, -0.9456F, 0.029F, -0.0707F, -0.5147F));

		PartDefinition cube_r329 = rightwing3.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(84, 86).mirror().addBox(-1.8F, -0.8F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.095F)).mirror(false), PartPose.offsetAndRotation(0.6096F, 0.9238F, 0.549F, 0.0F, 0.0F, 0.48F));

		PartDefinition righthand2 = rightwing3.addOrReplaceChild("righthand2", CubeListBuilder.create().texOffs(54, 9).mirror().addBox(-0.9505F, -0.3636F, -0.0678F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9272F, 11.1336F, 0.0284F, -1.4291F, 0.0156F, -0.0218F));

		PartDefinition rightwing4 = rightwing3.addOrReplaceChild("rightwing4", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-0.1951F, -0.5664F, 0.146F, 1.0F, 1.0F, 17.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.4381F, 10.2484F, 0.8457F, 2.257F, 1.5461F, -2.6124F));

		PartDefinition rightwing5 = rightwing4.addOrReplaceChild("rightwing5", CubeListBuilder.create().texOffs(0, 19).mirror().addBox(-0.6943F, -0.7945F, -0.1036F, 1.0F, 1.0F, 16.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.4702F, 0.2189F, 17.0124F, 0.323F, -0.107F, 0.0866F));

		PartDefinition rightwing6 = rightwing5.addOrReplaceChild("rightwing6", CubeListBuilder.create().texOffs(35, 19).mirror().addBox(-0.9009F, -0.8283F, -0.087F, 1.0F, 1.0F, 14.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.3483F, 0.1651F, 15.867F, 0.228F, -0.101F, 0.0514F));

		PartDefinition rightwing7 = rightwing6.addOrReplaceChild("rightwing7", CubeListBuilder.create().texOffs(54, 0).mirror().addBox(-0.6973F, -0.5905F, -0.0992F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.2065F, -0.2041F, 13.794F, 0.2159F, -0.0291F, 0.0338F));

		PartDefinition body = chest1.addOrReplaceChild("body", CubeListBuilder.create().texOffs(66, 19).addBox(-0.5357F, -0.5081F, -0.0684F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.3212F, 1.9887F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r330 = body.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(79, 31).addBox(-0.0357F, -0.9278F, -0.0744F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4157F, 2.8999F, -0.2094F, 0.0F, 0.0F));

		PartDefinition cube_r331 = body.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(27, 64).addBox(-0.0357F, -1.1656F, -0.5744F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4157F, 1.4999F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r332 = body.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(86, 24).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0377F, 3.465F, 0.4002F, 0.0533F, -0.2752F));

		PartDefinition cube_r333 = body.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(19, 45).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0377F, 3.465F, 0.2789F, 0.2468F, -0.791F));

		PartDefinition cube_r334 = body.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(26, 45).mirror().addBox(-4.2026F, -1.8495F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0377F, 3.465F, 0.1164F, 0.3523F, -1.3287F));

		PartDefinition cube_r335 = body.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(91, 88).mirror().addBox(-4.2026F, -1.8495F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0377F, 1.465F, 0.1245F, 0.3772F, -1.3784F));

		PartDefinition cube_r336 = body.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(73, 39).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0377F, 1.465F, 0.2988F, 0.2643F, -0.8385F));

		PartDefinition cube_r337 = body.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(86, 76).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0377F, 1.465F, 0.4257F, 0.0591F, -0.3264F));

		PartDefinition cube_r338 = body.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(86, 76).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0377F, 1.465F, 0.4257F, -0.0591F, 0.3264F));

		PartDefinition cube_r339 = body.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(73, 39).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0377F, 1.465F, 0.2988F, -0.2643F, 0.8385F));

		PartDefinition cube_r340 = body.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(91, 88).addBox(2.2026F, -1.8495F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0377F, 1.465F, 0.1245F, -0.3772F, 1.3784F));

		PartDefinition cube_r341 = body.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(26, 45).addBox(2.2026F, -1.8495F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0377F, 3.465F, 0.1164F, -0.3523F, 1.3287F));

		PartDefinition cube_r342 = body.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(19, 45).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0377F, 3.465F, 0.2789F, -0.2468F, 0.791F));

		PartDefinition cube_r343 = body.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(86, 24).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0377F, 3.465F, 0.4002F, -0.0533F, 0.2752F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.5142F, 3.9347F, -0.1396F, 0.0F, 0.0F));

		PartDefinition cube_r344 = body2.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(102, 60).mirror().addBox(-3.2026F, -1.8495F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.6784F, 1.4151F, 0.1294F, 0.4209F, -1.3937F));

		PartDefinition cube_r345 = body2.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(102, 62).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.6784F, 1.4151F, 0.4659F, 0.0768F, -0.3409F));

		PartDefinition cube_r346 = body2.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(91, 28).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.6784F, 1.4151F, 0.3263F, 0.2994F, -0.8481F));

		PartDefinition cube_r347 = body2.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(91, 28).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.6784F, 1.4151F, 0.3263F, -0.2994F, 0.8481F));

		PartDefinition cube_r348 = body2.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(102, 62).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.6784F, 1.4151F, 0.4659F, -0.0768F, 0.3409F));

		PartDefinition cube_r349 = body2.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(102, 60).addBox(2.2026F, -1.8495F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.6784F, 1.4151F, 0.1294F, -0.4209F, 1.3937F));

		PartDefinition cube_r350 = body2.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(103, 15).addBox(-0.0357F, -0.4924F, -0.7182F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0024F, 0.1461F, 1.7496F, -0.1571F, 0.0012F, -0.0018F));

		PartDefinition cube_r351 = body2.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(73, 34).addBox(-0.5357F, 0.0076F, 0.0318F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.0872F, 0.0012F, -0.0018F));

		PartDefinition body3 = body2.addOrReplaceChild("body3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.6457F, 2.9524F, -0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r352 = body3.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(103, 18).addBox(-0.0357F, -0.3924F, 0.0318F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.1222F, 0.0012F, -0.0018F));

		PartDefinition cube_r353 = body3.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(60, 35).addBox(-1.5F, -1.6F, 0.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.0352F, 5.3677F, -0.1205F, 0.5236F, 0.0014F, -0.0017F));

		PartDefinition cube_r354 = body3.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(74, 102).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.1076F, 0.4127F, 0.5392F, 0.1027F, -0.4224F));

		PartDefinition cube_r355 = body3.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(94, 8).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.1076F, 0.4127F, 0.3807F, 0.3572F, -0.9187F));

		PartDefinition cube_r356 = body3.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(87, 61).mirror().addBox(-1.8322F, -0.5004F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0326F, 2.4127F, 0.2611F, 0.1727F, -1.1082F));

		PartDefinition cube_r357 = body3.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(102, 38).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0326F, 2.4127F, 0.3485F, -0.0025F, -0.59F));

		PartDefinition cube_r358 = body3.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(102, 38).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0326F, 2.4127F, 0.3485F, 0.0025F, 0.59F));

		PartDefinition cube_r359 = body3.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(87, 61).addBox(0.8322F, -0.5004F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0326F, 2.4127F, 0.2611F, -0.1727F, 1.1082F));

		PartDefinition cube_r360 = body3.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(94, 8).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.1076F, 0.4127F, 0.3807F, -0.3572F, 0.9187F));

		PartDefinition cube_r361 = body3.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(74, 102).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.1076F, 0.4127F, 0.5392F, -0.1027F, 0.4224F));

		PartDefinition cube_r362 = body3.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(86, 43).addBox(-0.5357F, 0.0076F, 0.0318F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.0872F, 0.0012F, -0.0018F));

		PartDefinition body1 = body3.addOrReplaceChild("body1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.0819F, 2.0442F, 0.003F, 0.0F, 0.0F));

		PartDefinition cube_r363 = body1.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(103, 12).addBox(0.0009F, -0.3773F, 0.0192F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0366F, 0.0548F, 1.9255F, -0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r364 = body1.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(102, 102).addBox(0.0009F, -0.224F, -3.5734F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0366F, 0.0548F, 3.5255F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r365 = body1.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(102, 58).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2996F, 2.3858F, 0.2508F, 0.1423F, -0.5969F));

		PartDefinition cube_r366 = body1.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(102, 58).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2996F, 2.3858F, 0.2508F, -0.1423F, 0.5969F));

		PartDefinition cube_r367 = body1.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(67, 64).addBox(-0.5357F, -0.1F, -3.4F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0723F, 3.3588F, -0.0349F, 0.0F, 0.0F));

		PartDefinition tail1 = body1.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(82, 35).addBox(-0.5357F, -0.5778F, -0.0329F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.5691F, 3.8725F, 0.0759F, 0.0F, 0.0F));

		PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(16, 76).addBox(-0.5357F, -0.9778F, -0.0329F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3875F, 1.9951F, 0.0873F, 0.0F, 0.0F));

		PartDefinition leftleg1 = body1.addOrReplaceChild("leftleg1", CubeListBuilder.create(), PartPose.offsetAndRotation(2.2341F, 1.3367F, 2.4991F, 1.1037F, 0.2956F, -0.18F));

		PartDefinition cube_r368 = leftleg1.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(93, 46).addBox(-0.51F, 5.681F, -1.9876F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.2237F, 0.0974F, 0.7408F, 0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r369 = leftleg1.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(93, 42).addBox(-0.51F, 3.896F, -1.2211F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2237F, 0.0974F, 0.7408F, 0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r370 = leftleg1.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(39, 93).addBox(-0.5F, -0.5F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2138F, -0.1909F, 0.2141F, 0.8901F, 0.0F, 0.0F));

		PartDefinition cube_r371 = leftleg1.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(58, 83).addBox(-0.51F, -0.0193F, -0.8062F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.2237F, 0.0974F, 0.7408F, 0.1309F, 0.0F, 0.0F));

		PartDefinition leftleg2 = leftleg1.addOrReplaceChild("leftleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.67F, 7.9425F, 2.6903F, 0.5251F, 0.0609F, 0.2316F));

		PartDefinition cube_r372 = leftleg2.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(58, 76).addBox(-0.85F, -2.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(40, 63).addBox(-0.05F, -2.0F, -0.5F, 1.0F, 11.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0191F, 1.5921F, -0.1464F, 3.0543F, 0.0F, 3.1416F));

		PartDefinition leftfoot = leftleg2.addOrReplaceChild("leftfoot", CubeListBuilder.create().texOffs(30, 57).addBox(-1.0F, -0.5F, -4.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8722F, 10.2079F, 0.7171F, 1.1895F, -0.1569F, 0.0072F));

		PartDefinition leftlegwing2 = leftleg2.addOrReplaceChild("leftlegwing2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4691F, 0.0921F, 0.4536F, -0.0141F, 0.0F, 0.0F));

		PartDefinition leftlegwing1 = leftleg1.addOrReplaceChild("leftlegwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5862F, 0.0781F, 1.4346F, 0.1367F, 0.0F, 0.0F));

		PartDefinition rightleg1 = body1.addOrReplaceChild("rightleg1", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3055F, 1.3367F, 2.4991F, 1.1037F, -0.2956F, 0.18F));

		PartDefinition cube_r373 = rightleg1.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(93, 46).mirror().addBox(-0.49F, 5.681F, -1.9876F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.2237F, 0.0974F, 0.7408F, 0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r374 = rightleg1.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(93, 42).mirror().addBox(-0.49F, 3.896F, -1.2211F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2237F, 0.0974F, 0.7408F, 0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r375 = rightleg1.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(39, 93).mirror().addBox(-0.5F, -0.5F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2138F, -0.1909F, 0.2141F, 0.8901F, 0.0F, 0.0F));

		PartDefinition cube_r376 = rightleg1.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(58, 83).mirror().addBox(-0.49F, -0.0193F, -0.8062F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-0.2237F, 0.0974F, 0.7408F, 0.1309F, 0.0F, 0.0F));

		PartDefinition rightleg2 = rightleg1.addOrReplaceChild("rightleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.67F, 7.9425F, 2.6903F, 0.5251F, -0.0609F, -0.2316F));

		PartDefinition cube_r377 = rightleg2.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(58, 76).mirror().addBox(-0.15F, -2.0F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(40, 63).mirror().addBox(-0.95F, -2.0F, -0.5F, 1.0F, 11.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0191F, 1.5921F, -0.1464F, 3.0543F, 0.0F, -3.1416F));

		PartDefinition rightfoot = rightleg2.addOrReplaceChild("rightfoot", CubeListBuilder.create().texOffs(30, 57).mirror().addBox(-2.0F, -0.5F, -4.0F, 3.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.8722F, 10.2079F, 0.7171F, 1.2332F, 0.1569F, -0.0072F));

		PartDefinition rightlegwing2 = rightleg2.addOrReplaceChild("rightlegwing2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4691F, 0.0921F, 0.4536F, -0.0141F, 0.0F, 0.0F));

		PartDefinition rightlegwing1 = rightleg1.addOrReplaceChild("rightlegwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5862F, 0.0781F, 1.4346F, 0.1367F, 0.0F, 0.0F));

		PartDefinition bone2 = body1.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.4F, 0.3272F, 2.4845F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r378 = bone2.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(20, 99).addBox(-0.5F, -0.612F, -0.9993F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F))
				.texOffs(10, 99).addBox(-0.5F, -1.112F, -0.9993F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.0F, -0.683F, 1.5186F, 1.8326F, 0.0F, 0.0F));

		PartDefinition cube_r379 = bone2.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(5, 99).addBox(-0.5F, -1.7298F, -0.3249F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.0F, -0.683F, 1.5186F, 2.5307F, 0.0F, 0.0F));

		PartDefinition cube_r380 = bone2.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(99, 3).addBox(-0.9561F, -0.439F, 1.103F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)), PartPose.offsetAndRotation(0.5F, 0.9252F, 0.9661F, -0.6055F, -0.3911F, 0.3742F));

		PartDefinition cube_r381 = bone2.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(98, 87).addBox(-0.9561F, -0.6309F, 1.0394F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.5F, 0.9252F, 0.9661F, -1.0855F, -0.3911F, 0.3742F));

		PartDefinition cube_r382 = bone2.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(87, 98).addBox(-0.9561F, -0.9367F, -1.3974F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.5F, 0.9252F, 0.9661F, 2.8415F, -0.3911F, 0.3742F));

		PartDefinition cube_r383 = bone2.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(82, 98).addBox(-1.0846F, -0.7295F, -0.8546F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.5F, 0.9252F, 0.9661F, 2.69F, -0.2326F, 0.2087F));

		PartDefinition cube_r384 = bone2.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(98, 71).addBox(-0.9886F, -0.4421F, -0.6523F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)), PartPose.offsetAndRotation(0.5F, 0.9252F, 0.4661F, 2.516F, -0.1932F, 0.2455F));

		PartDefinition cube_r385 = bone2.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(98, 68).addBox(-0.9886F, -0.8422F, -0.6523F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F))
				.texOffs(98, 65).addBox(-0.9886F, -0.3422F, -1.2523F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F))
				.texOffs(54, 98).addBox(-0.9886F, -0.8422F, -1.2523F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.5F, 0.9252F, 0.4661F, 2.1233F, -0.1932F, 0.2455F));

		PartDefinition cube_r386 = bone2.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(98, 46).addBox(-0.5F, -0.8173F, 0.045F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.0672F, 3.529F, 0.4647F, -2.141F, 0.3054F, 0.2444F));

		PartDefinition cube_r387 = bone2.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(84, 26).addBox(-0.5F, -0.4202F, -0.777F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.0672F, 3.529F, 0.4647F, -1.7221F, 0.3054F, 0.2444F));

		PartDefinition cube_r388 = bone2.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(98, 43).addBox(-0.8804F, -0.7235F, 0.0139F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)), PartPose.offsetAndRotation(0.1686F, 1.6632F, 0.6289F, -1.3325F, -0.1932F, 0.5073F));

		PartDefinition cube_r389 = bone2.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(98, 40).addBox(-0.5F, 0.2F, 0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)), PartPose.offsetAndRotation(-1.0615F, 2.6803F, 1.6178F, -2.24F, -0.1932F, 0.5073F));

		PartDefinition cube_r390 = bone2.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(98, 26).addBox(-0.8804F, -0.5452F, 0.8039F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F))
				.texOffs(98, 19).addBox(-0.8804F, -0.5452F, 0.0039F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.1686F, 1.6632F, 0.6289F, -1.507F, -0.1932F, 0.5073F));

		PartDefinition cube_r391 = bone2.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(98, 16).addBox(-0.9F, -0.875F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.4244F, 1.324F, -0.1161F, -0.5614F, -0.0304F, -0.0149F));

		PartDefinition cube_r392 = bone2.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(87, 51).addBox(-0.7601F, -4.3896F, -0.8826F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.329F, -0.7954F, 1.7284F, -0.2605F, -0.0127F));

		PartDefinition cube_r393 = bone2.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(84, 12).addBox(-0.5F, -0.204F, -1.8505F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.329F, -0.7954F, 0.2098F, -0.0869F, -0.0076F));

		PartDefinition cube_r394 = bone2.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(15, 98).addBox(-0.5F, -0.9328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, 0.999F, 0.0044F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r395 = bone2.addOrReplaceChild("cube_r395", CubeListBuilder.create().texOffs(98, 13).addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.0448F, 0.6122F, 0.2182F, 0.0F, 0.0F));

		PartDefinition bone3 = body1.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.4715F, 0.3272F, 2.4845F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r396 = bone3.addOrReplaceChild("cube_r396", CubeListBuilder.create().texOffs(20, 99).mirror().addBox(-0.5F, -0.612F, -0.9993F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)).mirror(false)
				.texOffs(10, 99).mirror().addBox(-0.5F, -1.112F, -0.9993F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.683F, 1.5186F, 1.8326F, 0.0F, 0.0F));

		PartDefinition cube_r397 = bone3.addOrReplaceChild("cube_r397", CubeListBuilder.create().texOffs(5, 99).mirror().addBox(-0.5F, -1.7298F, -0.3249F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.683F, 1.5186F, 2.5307F, 0.0F, 0.0F));

		PartDefinition cube_r398 = bone3.addOrReplaceChild("cube_r398", CubeListBuilder.create().texOffs(99, 3).mirror().addBox(-0.0439F, -0.439F, 1.103F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.9252F, 0.9661F, -0.6055F, 0.3911F, -0.3742F));

		PartDefinition cube_r399 = bone3.addOrReplaceChild("cube_r399", CubeListBuilder.create().texOffs(98, 87).mirror().addBox(-0.0439F, -0.6309F, 1.0394F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.9252F, 0.9661F, -1.0855F, 0.3911F, -0.3742F));

		PartDefinition cube_r400 = bone3.addOrReplaceChild("cube_r400", CubeListBuilder.create().texOffs(87, 98).mirror().addBox(-0.0439F, -0.9367F, -1.3974F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.9252F, 0.9661F, 2.8415F, 0.3911F, -0.3742F));

		PartDefinition cube_r401 = bone3.addOrReplaceChild("cube_r401", CubeListBuilder.create().texOffs(82, 98).mirror().addBox(0.0846F, -0.7295F, -0.8546F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.9252F, 0.9661F, 2.69F, 0.2326F, -0.2087F));

		PartDefinition cube_r402 = bone3.addOrReplaceChild("cube_r402", CubeListBuilder.create().texOffs(98, 71).mirror().addBox(-0.0114F, -0.4421F, -0.6523F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.9252F, 0.4661F, 2.516F, 0.1932F, -0.2455F));

		PartDefinition cube_r403 = bone3.addOrReplaceChild("cube_r403", CubeListBuilder.create().texOffs(98, 68).mirror().addBox(-0.0114F, -0.8422F, -0.6523F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)).mirror(false)
				.texOffs(98, 65).mirror().addBox(-0.0114F, -0.3422F, -1.2523F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false)
				.texOffs(54, 98).mirror().addBox(-0.0114F, -0.8422F, -1.2523F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.9252F, 0.4661F, 2.1233F, 0.1932F, -0.2455F));

		PartDefinition cube_r404 = bone3.addOrReplaceChild("cube_r404", CubeListBuilder.create().texOffs(98, 46).mirror().addBox(-0.5F, -0.8173F, 0.045F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.0672F, 3.529F, 0.4647F, -2.141F, -0.3054F, -0.2444F));

		PartDefinition cube_r405 = bone3.addOrReplaceChild("cube_r405", CubeListBuilder.create().texOffs(84, 26).mirror().addBox(-0.5F, -0.4202F, -0.777F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.0672F, 3.529F, 0.4647F, -1.7221F, -0.3054F, -0.2444F));

		PartDefinition cube_r406 = bone3.addOrReplaceChild("cube_r406", CubeListBuilder.create().texOffs(98, 43).mirror().addBox(-0.1196F, -0.7235F, 0.0139F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)).mirror(false), PartPose.offsetAndRotation(-0.1686F, 1.6632F, 0.6289F, -1.3325F, 0.1932F, -0.5073F));

		PartDefinition cube_r407 = bone3.addOrReplaceChild("cube_r407", CubeListBuilder.create().texOffs(98, 40).mirror().addBox(-0.5F, 0.2F, 0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)).mirror(false), PartPose.offsetAndRotation(1.0615F, 2.6803F, 1.6178F, -2.24F, 0.1932F, -0.5073F));

		PartDefinition cube_r408 = bone3.addOrReplaceChild("cube_r408", CubeListBuilder.create().texOffs(98, 26).mirror().addBox(-0.1196F, -0.5452F, 0.8039F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)).mirror(false)
				.texOffs(98, 19).mirror().addBox(-0.1196F, -0.5452F, 0.0039F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.1686F, 1.6632F, 0.6289F, -1.507F, 0.1932F, -0.5073F));

		PartDefinition cube_r409 = bone3.addOrReplaceChild("cube_r409", CubeListBuilder.create().texOffs(98, 16).mirror().addBox(-0.1F, -0.875F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.4244F, 1.324F, -0.1161F, -0.5614F, 0.0304F, 0.0149F));

		PartDefinition cube_r410 = bone3.addOrReplaceChild("cube_r410", CubeListBuilder.create().texOffs(87, 51).mirror().addBox(-0.2399F, -4.3896F, -0.8826F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.329F, -0.7954F, 1.7284F, 0.2605F, 0.0127F));

		PartDefinition cube_r411 = bone3.addOrReplaceChild("cube_r411", CubeListBuilder.create().texOffs(84, 12).mirror().addBox(-0.5F, -0.204F, -1.8505F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.329F, -0.7954F, 0.2098F, 0.0869F, 0.0076F));

		PartDefinition cube_r412 = bone3.addOrReplaceChild("cube_r412", CubeListBuilder.create().texOffs(15, 98).mirror().addBox(-0.5F, -0.9328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.999F, 0.0044F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r413 = bone3.addOrReplaceChild("cube_r413", CubeListBuilder.create().texOffs(98, 13).mirror().addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0448F, 0.6122F, 0.2182F, 0.0F, 0.0F));

		PartDefinition bone = chest1.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(1.7781F, 0.3685F, 3.29F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r414 = bone.addOrReplaceChild("cube_r414", CubeListBuilder.create().texOffs(0, 70).addBox(-0.6F, -0.1F, -1.4F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0987F, 3.7103F, -0.2631F, 2.1747F, -0.1362F, 0.4506F));

		PartDefinition cube_r415 = bone.addOrReplaceChild("cube_r415", CubeListBuilder.create().texOffs(80, 55).addBox(-0.3708F, -0.4412F, 0.7786F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(0.3851F, 1.0797F, -1.4947F, 0.3295F, 0.1134F, -0.4793F));

		PartDefinition cube_r416 = bone.addOrReplaceChild("cube_r416", CubeListBuilder.create().texOffs(68, 47).addBox(-0.3708F, -0.6715F, 2.4951F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.3851F, 1.0797F, -1.4947F, 0.2422F, 0.1134F, -0.4793F));

		PartDefinition cube_r417 = bone.addOrReplaceChild("cube_r417", CubeListBuilder.create().texOffs(97, 37).addBox(-0.5341F, -0.6218F, -0.6486F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.3851F, 1.0797F, -1.4947F, 3.0187F, 0.1963F, -0.4144F));

		PartDefinition cube_r418 = bone.addOrReplaceChild("cube_r418", CubeListBuilder.create().texOffs(40, 99).addBox(-0.5F, -0.55F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(0.2593F, 0.835F, -1.4759F, 3.0623F, 0.1963F, -0.4144F));

		PartDefinition cube_r419 = bone.addOrReplaceChild("cube_r419", CubeListBuilder.create().texOffs(35, 97).addBox(-0.5341F, -0.4169F, -1.1909F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(0.3851F, 1.0797F, -1.4947F, -2.8718F, 0.1963F, -0.4144F));

		PartDefinition cube_r420 = bone.addOrReplaceChild("cube_r420", CubeListBuilder.create().texOffs(67, 93).addBox(-0.5341F, -1.3167F, 0.005F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.3851F, 1.0797F, -1.4947F, -0.9519F, 0.1963F, -0.4144F));

		PartDefinition bone4 = chest1.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.8496F, 0.3685F, 3.29F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r421 = bone4.addOrReplaceChild("cube_r421", CubeListBuilder.create().texOffs(0, 70).mirror().addBox(-0.4F, -0.1F, -1.4F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0987F, 3.7103F, -0.2631F, 2.1747F, 0.1362F, -0.4506F));

		PartDefinition cube_r422 = bone4.addOrReplaceChild("cube_r422", CubeListBuilder.create().texOffs(80, 55).mirror().addBox(-0.6292F, -0.4412F, 0.7786F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)).mirror(false), PartPose.offsetAndRotation(-0.3851F, 1.0797F, -1.4947F, 0.3295F, -0.1134F, 0.4793F));

		PartDefinition cube_r423 = bone4.addOrReplaceChild("cube_r423", CubeListBuilder.create().texOffs(68, 47).mirror().addBox(-0.6292F, -0.6715F, 2.4951F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.3851F, 1.0797F, -1.4947F, 0.2422F, -0.1134F, 0.4793F));

		PartDefinition cube_r424 = bone4.addOrReplaceChild("cube_r424", CubeListBuilder.create().texOffs(97, 37).mirror().addBox(-0.4659F, -0.6218F, -0.6486F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.3851F, 1.0797F, -1.4947F, 3.0187F, -0.1963F, 0.4144F));

		PartDefinition cube_r425 = bone4.addOrReplaceChild("cube_r425", CubeListBuilder.create().texOffs(40, 99).mirror().addBox(-0.5F, -0.55F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(-0.2593F, 0.835F, -1.4759F, 3.0623F, -0.1963F, 0.4144F));

		PartDefinition cube_r426 = bone4.addOrReplaceChild("cube_r426", CubeListBuilder.create().texOffs(35, 97).mirror().addBox(-0.4659F, -0.4169F, -1.1909F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(-0.3851F, 1.0797F, -1.4947F, -2.8718F, -0.1963F, 0.4144F));

		PartDefinition cube_r427 = bone4.addOrReplaceChild("cube_r427", CubeListBuilder.create().texOffs(67, 93).mirror().addBox(-0.4659F, -1.3167F, 0.005F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.3851F, 1.0797F, -1.4947F, -0.9519F, -0.1963F, 0.4144F));

		return LayerDefinition.create(meshdefinition, 108, 108);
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