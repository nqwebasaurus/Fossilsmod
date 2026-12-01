package fossils.fossils.client.blockentity.model.dsungaripterus;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class DsungaripterusFossilModel extends SkullModelBase {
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

	public DsungaripterusFossilModel(ModelPart root) {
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

		PartDefinition chest1 = root.addOrReplaceChild("chest1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0357F, -11.0135F, -2.0798F, -0.4607F, 0.0F, 0.0F));

		PartDefinition cube_r1 = chest1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(99, 114).addBox(-1.0765F, -3.2192F, -0.1801F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.5408F, 6.9959F, 0.3704F, 1.309F, 0.0F, 0.0F));

		PartDefinition cube_r2 = chest1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 122).addBox(-1.0765F, -2.6846F, -1.9154F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5408F, 6.9959F, 0.3704F, 0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r3 = chest1.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(60, 116).addBox(-1.0765F, 0.3692F, -2.4644F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 6.9959F, 0.3704F, -0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r4 = chest1.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(110, 5).addBox(-1.0765F, -4.019F, -0.0649F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 6.9959F, 0.3704F, -1.8239F, 0.0F, 0.0F));

		PartDefinition cube_r5 = chest1.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(98, 21).addBox(-1.0765F, -1.4499F, -1.1188F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 6.9959F, 0.3704F, -1.8675F, 0.0F, 0.0F));

		PartDefinition cube_r6 = chest1.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(59, 112).addBox(-1.0765F, -0.9375F, -2.0421F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5408F, 6.9959F, 0.3704F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r7 = chest1.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(115, 0).mirror().addBox(-4.2026F, -1.8494F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.1137F, 0.37F, -1.5042F));

		PartDefinition cube_r8 = chest1.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(112, 38).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.286F, 0.2633F, -0.9637F));

		PartDefinition cube_r9 = chest1.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(122, 31).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.4144F, 0.0642F, -0.4489F));

		PartDefinition cube_r10 = chest1.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(103, 6).mirror().addBox(-0.3968F, -0.8867F, -1.8503F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 6.9959F, 0.3704F, -0.4188F, -0.2805F, 0.1226F));

		PartDefinition cube_r11 = chest1.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(119, 80).mirror().addBox(-0.201F, -1.2483F, -0.6452F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 6.9959F, 0.3704F, 0.1155F, -0.3991F, -1.134F));

		PartDefinition cube_r12 = chest1.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(119, 83).mirror().addBox(-0.2401F, -0.1694F, -1.3887F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 6.9959F, 0.3704F, -0.8437F, -0.5654F, -1.224F));

		PartDefinition cube_r13 = chest1.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(56, 107).mirror().addBox(-1.2956F, -0.6758F, 0.0155F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false)
				.texOffs(0, 95).mirror().addBox(-1.2956F, -0.6758F, 1.0155F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 6.9959F, 0.3704F, -0.2826F, 0.1758F, 0.5422F));

		PartDefinition cube_r14 = chest1.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(0, 95).addBox(0.2956F, -0.6758F, 1.0155F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.006F))
				.texOffs(56, 107).addBox(0.2956F, -0.6758F, 0.0155F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 6.9959F, 0.3704F, -0.2826F, -0.1758F, -0.5422F));

		PartDefinition cube_r15 = chest1.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(81, 13).addBox(-1.5765F, -0.8854F, 0.0155F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 6.9959F, 0.3704F, -0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r16 = chest1.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(119, 83).addBox(-0.7599F, -0.1694F, -1.3887F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 6.9959F, 0.3704F, -0.8437F, 0.5654F, 1.224F));

		PartDefinition cube_r17 = chest1.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(119, 80).addBox(-0.799F, -1.2483F, -0.6452F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 6.9959F, 0.3704F, 0.1155F, 0.3991F, 1.134F));

		PartDefinition cube_r18 = chest1.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(103, 6).addBox(-0.6032F, -0.8867F, -1.8503F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.5408F, 6.9959F, 0.3704F, -0.4188F, 0.2805F, -0.1226F));

		PartDefinition cube_r19 = chest1.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(110, 0).addBox(-0.0357F, -1.0F, -1.7F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1684F, 1.8969F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r20 = chest1.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(122, 31).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.4144F, -0.0642F, 0.4489F));

		PartDefinition cube_r21 = chest1.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(112, 38).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.286F, -0.2633F, 0.9637F));

		PartDefinition cube_r22 = chest1.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(115, 0).addBox(2.2026F, -1.8494F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.1137F, -0.37F, 1.5042F));

		PartDefinition cube_r23 = chest1.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(49, 107).addBox(-0.5357F, -0.3123F, 0.6852F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.4212F, -0.7096F, 0.1047F, 0.0F, 0.0F));

		PartDefinition neck1 = chest1.addOrReplaceChild("neck1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.4982F, -0.0053F, -0.3821F, -0.2564F, 0.0534F));

		PartDefinition cube_r24 = neck1.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(86, 94).addBox(-0.0357F, -0.8317F, -0.9517F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4136F, -0.9511F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r25 = neck1.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(77, 94).addBox(-0.5357F, -0.9F, -2.3F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4445F, -0.5867F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck5 = neck1.addOrReplaceChild("neck5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.5049F, -2.9703F, -0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r26 = neck5.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(14, 97).addBox(0.0F, -0.5F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -0.9507F, -1.4518F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r27 = neck5.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(89, 39).addBox(-0.5357F, -0.9F, -3.3F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.4F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck = neck5.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1858F, -2.7405F, -0.2094F, 0.0F, 0.0F));

		PartDefinition cube_r28 = neck.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(76, 0).addBox(-0.5357F, -0.8259F, -5.0016F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1044F, -0.0591F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r29 = neck.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(113, 69).addBox(-0.0357F, -0.7F, -2.6F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.3475F, -1.2722F, -0.1571F, 0.0F, 0.0F));

		PartDefinition neck2 = neck.addOrReplaceChild("neck2", CubeListBuilder.create().texOffs(59, 87).addBox(-0.5357F, -0.8178F, -3.9187F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.9555F, -4.9356F, -0.818F, 0.0F, 0.0F));

		PartDefinition cube_r30 = neck2.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(100, 109).addBox(0.0F, -0.3F, -0.6F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -1.3696F, -1.6769F, 0.1658F, 0.0F, 0.0F));

		PartDefinition neck3 = neck2.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.3349F, -3.7613F, -0.022F, 0.0F, 0.0F));

		PartDefinition cube_r31 = neck3.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(109, 82).addBox(0.0F, -1.2F, -1.2F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -0.2966F, -1.3168F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r32 = neck3.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(83, 47).addBox(-0.5357F, -0.3F, -3.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -0.198F, -0.4517F, -0.0873F, 0.0F, 0.0F));

		PartDefinition neck4 = neck3.addOrReplaceChild("neck4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.7121F, -3.8219F, 0.2531F, 0.0F, 0.0F));

		PartDefinition cube_r33 = neck4.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(36, 95).addBox(0.0F, -1.5F, -3.9F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -0.8486F, -0.6445F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r34 = neck4.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(16, 86).addBox(0.0F, -1.0F, -1.1F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -0.3447F, -1.7742F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r35 = neck4.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(76, 22).addBox(-0.5357F, -0.3F, -10.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.0F, 0.6967F, 5.5443F, -0.0873F, 0.0F, 0.0F));

		PartDefinition head = neck4.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0449F, -3.9424F, 1.3352F, 0.0F, 0.0F));

		PartDefinition cube_r36 = head.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(103, 42).addBox(-0.5F, -2.4F, -0.1F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.5357F, -2.1647F, 0.4321F, -2.4347F, 0.0F, 0.0F));

		PartDefinition cube_r37 = head.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(59, 93).addBox(-0.5F, -0.825F, 0.625F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.5357F, 0.3831F, 0.0583F, 1.3177F, 0.0F, 0.0F));

		PartDefinition cube_r38 = head.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(90, 92).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.0357F, -0.4683F, -2.0309F, 3.0631F, 0.0F, 0.0F));

		PartDefinition cube_r39 = head.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(50, 61).addBox(-0.5F, -0.3856F, -13.4996F, 1.0F, 1.0F, 9.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(-0.0357F, -2.763F, -4.6264F, -0.7199F, 0.0F, 0.0F));

		PartDefinition cube_r40 = head.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(11, 82).addBox(-0.5F, -0.15F, -0.2F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, -10.7297F, -13.3719F, 1.1519F, 0.0F, 0.0F));

		PartDefinition cube_r41 = head.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(45, 114).addBox(-0.5F, -0.15F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -11.6555F, -14.7976F, 0.9948F, 0.0F, 0.0F));

		PartDefinition cube_r42 = head.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(74, 113).addBox(-0.5F, -0.15F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -13.175F, -15.7678F, 0.9076F, 0.0F, 0.0F));

		PartDefinition cube_r43 = head.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(86, 97).addBox(-1.0F, -1.0F, -2.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -0.4559F, 2.0085F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r44 = head.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(99, 69).addBox(-0.5F, -1.85F, -0.175F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, -1.5615F, 3.2884F, 2.0944F, 0.0F, 0.0F));

		PartDefinition cube_r45 = head.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(99, 64).addBox(-0.5F, -1.5F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -2.4565F, 3.2417F, 1.2217F, 0.0F, 0.0F));

		PartDefinition cube_r46 = head.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(7, 105).addBox(-0.5F, -3.0F, -0.65F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.0357F, -3.1931F, 5.2114F, 1.6144F, 0.0F, 0.0F));

		PartDefinition cube_r47 = head.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(105, 0).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(-0.0357F, -3.1931F, 5.2114F, 1.5272F, 0.0F, 0.0F));

		PartDefinition cube_r48 = head.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(114, 82).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -3.2821F, 3.527F, 1.309F, 0.0F, 0.0F));

		PartDefinition cube_r49 = head.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(99, 59).addBox(-0.5F, -0.15F, -1.15F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(-0.0357F, -4.0005F, 1.9863F, 1.1345F, 0.0F, 0.0F));

		PartDefinition cube_r50 = head.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(59, 80).addBox(-0.5F, -0.15F, -0.85F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -6.5252F, -0.6738F, 1.0036F, 0.0F, 0.0F));

		PartDefinition cube_r51 = head.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(94, 6).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(-0.0357F, -7.1558F, -2.8683F, -0.5934F, 0.0F, 0.0F));

		PartDefinition cube_r52 = head.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(94, 11).addBox(-0.5F, -1.05F, -0.15F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(-0.0357F, -7.6876F, -4.9023F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r53 = head.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(93, 79).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(-0.0357F, -8.9133F, -3.8739F, -0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r54 = head.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(119, 98).addBox(-0.5F, -1.55F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(85, 119).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -9.737F, -10.7398F, 0.8116F, 0.0F, 0.0F));

		PartDefinition cube_r55 = head.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(89, 22).addBox(-0.5F, -1.85F, -2.85F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(-0.0357F, -8.5534F, -8.3131F, -0.4538F, 0.0F, 0.0F));

		PartDefinition cube_r56 = head.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(0, 82).addBox(-0.5F, -1.85F, -3.85F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.0357F, -7.4716F, -4.7747F, -0.2967F, 0.0F, 0.0F));

		PartDefinition cube_r57 = head.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(99, 92).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -9.8141F, -5.3155F, -0.5585F, 0.0F, 0.0F));

		PartDefinition cube_r58 = head.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(99, 87).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(-0.0357F, -10.6123F, -6.8166F, -0.4887F, 0.0F, 0.0F));

		PartDefinition cube_r59 = head.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(78, 99).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -11.2491F, -8.3928F, -0.384F, 0.0F, 0.0F));

		PartDefinition cube_r60 = head.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(36, 99).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(-0.0357F, -11.5443F, -10.0669F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r61 = head.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(74, 104).addBox(-0.5F, -0.825F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.0357F, -11.6031F, -10.7394F, -1.6581F, 0.0F, 0.0F));

		PartDefinition cube_r62 = head.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(50, 114).addBox(-0.5F, -1.825F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(-0.0357F, -11.227F, -11.3297F, -2.5744F, 0.0F, 0.0F));

		PartDefinition cube_r63 = head.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(109, 78).addBox(-0.5F, 0.4107F, -3.243F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(-0.0357F, -11.0138F, -13.1796F, 2.5307F, 0.0F, 0.0F));

		PartDefinition cube_r64 = head.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(9, 97).addBox(-0.5F, -5.8594F, -0.3733F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(-0.0357F, -14.6502F, -17.3495F, -2.3998F, 0.0F, 0.0F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0026F, -0.6121F, -3.2309F, -0.7059F, -0.0006F, -0.0013F));

		PartDefinition cube_r65 = jaw.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(25, 116).mirror().addBox(-0.1413F, -1.8372F, 0.1939F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)).mirror(false)
				.texOffs(30, 116).mirror().addBox(-0.1413F, -1.1372F, 0.1939F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false)
				.texOffs(32, 112).mirror().addBox(-0.1413F, -1.8372F, -0.4061F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-1.8803F, 0.7918F, 0.1085F, 1.7026F, 0.0234F, -0.0046F));

		PartDefinition cube_r66 = jaw.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(27, 112).mirror().addBox(-0.1413F, -1.4188F, -2.3784F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.8803F, 0.7918F, 0.1085F, 0.2714F, 0.0234F, -0.0046F));

		PartDefinition cube_r67 = jaw.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(57, 98).mirror().addBox(-0.2215F, -1.29F, -3.9431F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.8803F, 0.7918F, 0.1085F, 0.2149F, -0.0115F, -0.0046F));

		PartDefinition cube_r68 = jaw.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(98, 37).mirror().addBox(-0.2215F, -1.356F, -5.6226F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-1.8803F, 0.7918F, 0.1085F, 0.2323F, -0.0115F, -0.0046F));

		PartDefinition cube_r69 = jaw.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(98, 32).mirror().addBox(-0.2215F, -1.4559F, -7.1607F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false)
				.texOffs(45, 118).mirror().addBox(-0.2215F, -1.7559F, -7.1607F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.8803F, 0.7918F, 0.1085F, 0.2498F, -0.0115F, -0.0046F));

		PartDefinition cube_r70 = jaw.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(55, 116).mirror().addBox(-0.1439F, -0.3977F, 0.1447F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.8803F, 0.7918F, 0.1085F, 2.3921F, 0.0233F, -0.0021F));

		PartDefinition cube_r71 = jaw.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(20, 122).mirror().addBox(-0.1439F, -0.5261F, -0.6311F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-1.8803F, 0.7918F, 0.1085F, -2.1894F, 0.0233F, -0.0021F));

		PartDefinition cube_r72 = jaw.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(95, 109).mirror().addBox(-0.1431F, -0.9489F, -0.4797F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-1.8803F, 0.7918F, 0.1085F, -1.2732F, 0.0236F, -0.0059F));

		PartDefinition cube_r73 = jaw.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(90, 64).mirror().addBox(-0.2241F, -0.4902F, -4.325F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-1.8803F, 0.7918F, 0.1085F, 0.3152F, -0.0117F, -0.0021F));

		PartDefinition cube_r74 = jaw.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(113, 73).mirror().addBox(-0.6613F, 0.1791F, 2.7016F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.029F, 2.2491F, -3.3105F, 0.0607F, -0.0525F, 0.005F));

		PartDefinition cube_r75 = jaw.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(0, 89).mirror().addBox(-0.2306F, -0.1171F, -1.1202F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.029F, 2.2491F, -3.3105F, -0.0428F, -0.2092F, -0.0047F));

		PartDefinition cube_r76 = jaw.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(89, 34).mirror().addBox(-0.2241F, -0.1258F, -6.9825F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-1.8803F, 0.7918F, 0.1085F, 0.228F, -0.0117F, -0.0021F));

		PartDefinition cube_r77 = jaw.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(98, 27).mirror().addBox(-0.1411F, 0.297F, -1.9894F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(-1.8803F, 0.7918F, -6.9915F, 0.2681F, -0.1509F, -0.0069F));

		PartDefinition cube_r78 = jaw.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(64, 98).mirror().addBox(-0.1411F, 0.3618F, -3.6227F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-1.8803F, 0.7918F, -6.9915F, 0.2332F, -0.1509F, -0.0069F));

		PartDefinition cube_r79 = jaw.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(0, 100).mirror().addBox(-0.1411F, 1.6578F, -3.4455F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.8803F, 0.7918F, -6.9915F, 0.1634F, -0.1509F, -0.0069F));

		PartDefinition cube_r80 = jaw.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(106, 87).mirror().addBox(-0.1411F, 1.507F, -1.9579F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false)
				.texOffs(14, 100).mirror().addBox(-0.1411F, 1.3615F, -5.2904F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.8803F, 0.7918F, -6.9915F, 0.2507F, -0.1509F, -0.0069F));

		PartDefinition cube_r81 = jaw.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(121, 75).mirror().addBox(-0.1411F, 2.1423F, -5.5808F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(90, 87).mirror().addBox(-0.1411F, 1.2411F, -7.8301F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.144F)).mirror(false), PartPose.offsetAndRotation(-1.8803F, 0.7918F, -6.9915F, 0.0936F, -0.1509F, -0.0069F));

		PartDefinition cube_r82 = jaw.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(122, 0).mirror().addBox(-0.1411F, -6.1451F, -3.3764F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.8803F, 0.7918F, -6.9915F, 1.6208F, -0.1509F, -0.0069F));

		PartDefinition cube_r83 = jaw.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(90, 121).mirror().addBox(-0.1411F, -3.8866F, 5.5411F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(122, 13).mirror().addBox(-0.1411F, -3.3427F, 7.9027F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.8803F, 0.7918F, -6.9915F, 3.1043F, -0.1509F, -0.0069F));

		PartDefinition cube_r84 = jaw.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(95, 121).mirror().addBox(-0.1411F, 6.0721F, 3.1618F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.8803F, 0.7918F, -6.9915F, -1.6517F, -0.1509F, -0.0069F));

		PartDefinition cube_r85 = jaw.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(21, 100).mirror().addBox(-0.1411F, 0.515F, -5.3675F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.144F)).mirror(false)
				.texOffs(94, 54).mirror().addBox(-0.1411F, 0.065F, -6.3675F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.8803F, 0.7918F, -6.9915F, 0.3205F, -0.1509F, -0.0069F));

		PartDefinition cube_r86 = jaw.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(9, 92).mirror().addBox(-0.1411F, 1.3976F, -7.687F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.8803F, 0.7918F, -6.9915F, 0.1285F, -0.1509F, -0.0069F));

		PartDefinition cube_r87 = jaw.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(121, 95).mirror().addBox(-0.1411F, 3.6349F, -7.4753F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-1.8803F, 0.7918F, -6.9915F, -0.1507F, -0.1509F, -0.0069F));

		PartDefinition cube_r88 = jaw.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(5, 122).mirror().addBox(-0.1411F, -7.6664F, -5.376F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.8803F, 0.7918F, -6.9915F, 1.3153F, -0.1509F, -0.0069F));

		PartDefinition cube_r89 = jaw.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(106, 91).mirror().addBox(-0.7412F, -3.126F, -1.1681F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(0.0197F, 0.7918F, -15.4915F, 2.8418F, -0.0462F, -0.0069F));

		PartDefinition cube_r90 = jaw.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(110, 52).mirror().addBox(-0.7412F, 0.2963F, 2.1704F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(0.0197F, 0.7918F, -15.4915F, -1.9492F, -0.0462F, -0.0069F));

		PartDefinition cube_r91 = jaw.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(10, 122).mirror().addBox(-0.7412F, -3.0055F, -0.0798F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(0.0197F, 0.7918F, -15.4915F, 3.1036F, -0.0462F, -0.0069F));

		PartDefinition cube_r92 = jaw.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(15, 122).mirror().addBox(-0.1411F, -2.2629F, 7.5078F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.8803F, 0.7918F, -6.9915F, -3.048F, -0.1509F, -0.0069F));

		PartDefinition cube_r93 = jaw.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(50, 118).mirror().addBox(-0.14F, -0.101F, -1.2815F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(118, 57).mirror().addBox(-0.14F, -0.201F, -2.0815F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(118, 60).mirror().addBox(-0.14F, -0.101F, -2.9815F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(118, 63).mirror().addBox(-0.14F, -0.001F, -3.7815F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(118, 66).mirror().addBox(-0.14F, -0.101F, -4.5815F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(118, 69).mirror().addBox(-0.14F, -0.201F, -5.3815F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(113, 61).mirror().addBox(-0.14F, -0.301F, -6.1815F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.8803F, 0.7918F, -6.9915F, 0.2504F, -0.1511F, -0.0047F));

		PartDefinition cube_r94 = jaw.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(113, 65).mirror().addBox(-0.14F, 0.1862F, -6.8959F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(118, 72).mirror().addBox(-0.14F, 0.2862F, -7.6959F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.8803F, 0.7918F, -6.9915F, 0.1631F, -0.1511F, -0.0047F));

		PartDefinition cube_r95 = jaw.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(118, 86).mirror().addBox(-0.15F, -0.5F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.917F, 2.7631F, -6.6013F, 0.2482F, 0.0605F, 0.0469F));

		PartDefinition cube_r96 = jaw.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(0, 89).addBox(0.2306F, -0.1171F, -1.1202F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0372F, 2.2491F, -3.3105F, -0.0428F, 0.2092F, 0.0047F));

		PartDefinition cube_r97 = jaw.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(113, 73).addBox(0.6613F, 0.1791F, 2.7016F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0372F, 2.2491F, -3.3105F, 0.0607F, 0.0525F, -0.005F));

		PartDefinition cube_r98 = jaw.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(89, 34).addBox(-0.7759F, -0.1258F, -6.9825F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(1.8141F, 0.7918F, 0.1085F, 0.228F, 0.0117F, 0.0021F));

		PartDefinition cube_r99 = jaw.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(90, 64).addBox(-0.7759F, -0.4902F, -4.325F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.8141F, 0.7918F, 0.1085F, 0.3152F, 0.0117F, 0.0021F));

		PartDefinition cube_r100 = jaw.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(95, 109).addBox(-0.8569F, -0.9489F, -0.4797F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(1.8141F, 0.7918F, 0.1085F, -1.2732F, -0.0236F, 0.0059F));

		PartDefinition cube_r101 = jaw.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(20, 122).addBox(-0.8561F, -0.5261F, -0.6311F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.8141F, 0.7918F, 0.1085F, -2.1894F, -0.0233F, 0.0021F));

		PartDefinition cube_r102 = jaw.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(55, 116).addBox(-0.8561F, -0.3977F, 0.1447F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.8141F, 0.7918F, 0.1085F, 2.3921F, -0.0233F, 0.0021F));

		PartDefinition cube_r103 = jaw.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(30, 116).addBox(-0.8587F, -1.1372F, 0.1939F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F))
				.texOffs(32, 112).addBox(-0.8587F, -1.8372F, -0.4061F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.143F))
				.texOffs(25, 116).addBox(-0.8587F, -1.8372F, 0.1939F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(1.8141F, 0.7918F, 0.1085F, 1.7026F, -0.0234F, 0.0046F));

		PartDefinition cube_r104 = jaw.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(118, 86).addBox(-0.85F, -0.5F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.8508F, 2.7631F, -6.6013F, 0.2482F, -0.0605F, -0.0469F));

		PartDefinition cube_r105 = jaw.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(106, 87).addBox(-0.8589F, 1.507F, -1.9579F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F))
				.texOffs(14, 100).addBox(-0.8589F, 1.3615F, -5.2904F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.8141F, 0.7918F, -6.9915F, 0.2507F, 0.1509F, 0.0069F));

		PartDefinition cube_r106 = jaw.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(110, 52).addBox(-0.2588F, 0.2963F, 2.1704F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.0859F, 0.7918F, -15.4915F, -1.9492F, 0.0462F, 0.0069F));

		PartDefinition cube_r107 = jaw.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(15, 122).addBox(-0.8589F, -2.2629F, 7.5078F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.8141F, 0.7918F, -6.9915F, -3.048F, 0.1509F, 0.0069F));

		PartDefinition cube_r108 = jaw.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(122, 13).addBox(-0.8589F, -3.3427F, 7.9027F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(90, 121).addBox(-0.8589F, -3.8866F, 5.5411F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.8141F, 0.7918F, -6.9915F, 3.1043F, 0.1509F, 0.0069F));

		PartDefinition cube_r109 = jaw.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(10, 122).addBox(-0.2588F, -3.0055F, -0.0798F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.0859F, 0.7918F, -15.4915F, 3.1036F, 0.0462F, 0.0069F));

		PartDefinition cube_r110 = jaw.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(106, 91).addBox(-0.2588F, -3.126F, -1.1681F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.0859F, 0.7918F, -15.4915F, 2.8418F, 0.0462F, 0.0069F));

		PartDefinition cube_r111 = jaw.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(5, 122).addBox(-0.8589F, -7.6664F, -5.376F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.8141F, 0.7918F, -6.9915F, 1.3153F, 0.1509F, 0.0069F));

		PartDefinition cube_r112 = jaw.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(121, 95).addBox(-0.8589F, 3.6349F, -7.4753F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.8141F, 0.7918F, -6.9915F, -0.1507F, 0.1509F, 0.0069F));

		PartDefinition cube_r113 = jaw.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(95, 121).addBox(-0.8589F, 6.0721F, 3.1618F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.8141F, 0.7918F, -6.9915F, -1.6517F, 0.1509F, 0.0069F));

		PartDefinition cube_r114 = jaw.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(122, 0).addBox(-0.8589F, -6.1451F, -3.3764F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.8141F, 0.7918F, -6.9915F, 1.6208F, 0.1509F, 0.0069F));

		PartDefinition cube_r115 = jaw.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(121, 75).addBox(-0.8589F, 2.1423F, -5.5808F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F))
				.texOffs(90, 87).addBox(-0.8589F, 1.2411F, -7.8301F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.144F)), PartPose.offsetAndRotation(1.8141F, 0.7918F, -6.9915F, 0.0936F, 0.1509F, 0.0069F));

		PartDefinition cube_r116 = jaw.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(9, 92).addBox(-0.8589F, 1.3976F, -7.687F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.8141F, 0.7918F, -6.9915F, 0.1285F, 0.1509F, 0.0069F));

		PartDefinition cube_r117 = jaw.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(94, 54).addBox(-0.8589F, 0.065F, -6.3675F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.148F))
				.texOffs(21, 100).addBox(-0.8589F, 0.515F, -5.3675F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.144F)), PartPose.offsetAndRotation(1.8141F, 0.7918F, -6.9915F, 0.3205F, 0.1509F, 0.0069F));

		PartDefinition cube_r118 = jaw.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(0, 100).addBox(-0.8589F, 1.6578F, -3.4455F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.8141F, 0.7918F, -6.9915F, 0.1634F, 0.1509F, 0.0069F));

		PartDefinition cube_r119 = jaw.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(64, 98).addBox(-0.8589F, 0.3618F, -3.6227F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.8141F, 0.7918F, -6.9915F, 0.2332F, 0.1509F, 0.0069F));

		PartDefinition cube_r120 = jaw.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(98, 27).addBox(-0.8589F, 0.297F, -1.9894F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(1.8141F, 0.7918F, -6.9915F, 0.2681F, 0.1509F, 0.0069F));

		PartDefinition cube_r121 = jaw.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(118, 72).addBox(-0.86F, 0.2862F, -7.6959F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(113, 65).addBox(-0.86F, 0.1862F, -6.8959F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.8141F, 0.7918F, -6.9915F, 0.1631F, 0.1511F, 0.0047F));

		PartDefinition cube_r122 = jaw.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(113, 61).addBox(-0.86F, -0.301F, -6.1815F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(118, 69).addBox(-0.86F, -0.201F, -5.3815F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(118, 66).addBox(-0.86F, -0.101F, -4.5815F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(118, 63).addBox(-0.86F, -0.001F, -3.7815F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(118, 60).addBox(-0.86F, -0.101F, -2.9815F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(118, 57).addBox(-0.86F, -0.201F, -2.0815F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(50, 118).addBox(-0.86F, -0.101F, -1.2815F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.8141F, 0.7918F, -6.9915F, 0.2504F, 0.1511F, 0.0047F));

		PartDefinition cube_r123 = jaw.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(45, 118).addBox(-0.7785F, -1.7559F, -7.1607F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(98, 32).addBox(-0.7785F, -1.4559F, -7.1607F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.8141F, 0.7918F, 0.1085F, 0.2498F, 0.0115F, 0.0046F));

		PartDefinition cube_r124 = jaw.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(98, 37).addBox(-0.7785F, -1.356F, -5.6226F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.8141F, 0.7918F, 0.1085F, 0.2323F, 0.0115F, 0.0046F));

		PartDefinition cube_r125 = jaw.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(57, 98).addBox(-0.7785F, -1.29F, -3.9431F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.8141F, 0.7918F, 0.1085F, 0.2149F, 0.0115F, 0.0046F));

		PartDefinition cube_r126 = jaw.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(27, 112).addBox(-0.8587F, -1.4188F, -2.3784F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.8141F, 0.7918F, 0.1085F, 0.2714F, -0.0234F, 0.0046F));

		PartDefinition leftFace = head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3693F, -10.615F, -35.8902F, 0.0F, 0.0175F, 0.0F));

		PartDefinition cube_r127 = leftFace.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(116, 95).addBox(-0.5199F, -1.0729F, -0.5801F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F))
				.texOffs(89, 116).addBox(-0.5199F, -1.0729F, -0.7801F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.4071F, 6.6484F, 36.4719F, 0.8931F, 0.0425F, -0.1402F));

		PartDefinition cube_r128 = leftFace.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(117, 21).addBox(-0.5199F, -0.7385F, -1.1007F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.4071F, 6.6484F, 36.4719F, 0.5004F, 0.0425F, -0.1402F));

		PartDefinition cube_r129 = leftFace.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(120, 48).addBox(-0.5199F, -0.0297F, -0.6195F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(0.4071F, 6.6484F, 36.4719F, -0.3723F, 0.0425F, -0.1402F));

		PartDefinition cube_r130 = leftFace.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(117, 18).addBox(-0.5199F, -0.6305F, -0.0262F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.4071F, 6.6484F, 36.4719F, -1.3322F, 0.0425F, -0.1402F));

		PartDefinition cube_r131 = leftFace.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(120, 45).addBox(-0.5199F, -1.1162F, -0.789F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.4071F, 6.6484F, 36.4719F, -2.2485F, 0.0425F, -0.1402F));

		PartDefinition cube_r132 = leftFace.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(15, 119).addBox(-0.5199F, -0.8193F, -1.095F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.4071F, 6.6484F, 36.4719F, -2.5976F, 0.0425F, -0.1402F));

		PartDefinition cube_r133 = leftFace.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(121, 101).addBox(-0.3699F, -0.4282F, -0.4709F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(10, 119).addBox(-0.5949F, -0.4282F, -0.4709F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4071F, 6.6484F, 36.4719F, 2.6297F, 0.0425F, -0.1402F));

		PartDefinition cube_r134 = leftFace.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(5, 119).addBox(-0.5199F, 0.0501F, -0.4062F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.4071F, 6.6484F, 36.4719F, 2.5075F, 0.0425F, -0.1402F));

		PartDefinition cube_r135 = leftFace.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(121, 39).addBox(-0.448F, -0.7686F, -0.3615F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(1.048F, 9.073F, 35.8283F, 0.419F, -0.0567F, -0.3863F));

		PartDefinition cube_r136 = leftFace.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(106, 62).addBox(-0.4877F, -0.8092F, -1.7523F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(1.048F, 9.073F, 35.9283F, 0.4638F, -0.03F, -0.3136F));

		PartDefinition cube_r137 = leftFace.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(70, 120).addBox(-0.498F, -1.6563F, 0.0244F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(1.048F, 9.073F, 35.8283F, -0.4084F, 0.1028F, -0.3152F));

		PartDefinition cube_r138 = leftFace.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(120, 54).addBox(-0.498F, -1.5475F, -0.9233F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(1.048F, 9.073F, 35.8283F, -1.1065F, 0.1028F, -0.3152F));

		PartDefinition cube_r139 = leftFace.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(120, 115).addBox(-0.498F, -1.0441F, -0.1296F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(1.048F, 9.073F, 35.8283F, -1.3247F, 0.1028F, -0.3152F));

		PartDefinition cube_r140 = leftFace.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(120, 112).addBox(-0.498F, -1.1117F, -1.1692F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.306F)), PartPose.offsetAndRotation(1.048F, 9.073F, 35.8283F, -2.5028F, 0.1028F, -0.3152F));

		PartDefinition cube_r141 = leftFace.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(109, 120).addBox(-0.498F, 0.1447F, -1.403F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(1.048F, 9.073F, 35.8283F, 2.6459F, 0.1028F, -0.3152F));

		PartDefinition cube_r142 = leftFace.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(75, 120).addBox(-0.498F, 0.6422F, 0.0583F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(1.048F, 9.073F, 35.8283F, 1.4678F, 0.1028F, -0.3152F));

		PartDefinition cube_r143 = leftFace.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(120, 51).addBox(-0.498F, -0.4845F, 0.8265F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(1.048F, 9.073F, 35.8283F, 0.5515F, 0.1028F, -0.3152F));

		PartDefinition cube_r144 = leftFace.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(35, 121).addBox(-0.498F, -0.1544F, 0.1536F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(106, 66).addBox(-0.498F, -0.2544F, -0.3964F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.296F))
				.texOffs(40, 121).addBox(-0.498F, -0.6544F, 0.0036F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(0, 119).addBox(-0.498F, -0.6544F, 0.4036F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(1.048F, 9.073F, 35.8283F, 0.7261F, 0.1028F, -0.3152F));

		PartDefinition cube_r145 = leftFace.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(50, 121).addBox(-0.4877F, -0.7204F, -0.8707F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(45, 121).addBox(-0.4877F, -0.7204F, -0.4707F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(1.048F, 9.073F, 35.9283F, 0.7693F, -0.03F, -0.3136F));

		PartDefinition cube_r146 = leftFace.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(118, 105).addBox(-0.4877F, -2.0281F, -0.7702F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F))
				.texOffs(79, 113).addBox(-0.4877F, -1.6281F, -0.7702F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.295F)), PartPose.offsetAndRotation(1.048F, 9.073F, 35.9283F, 1.6288F, -0.03F, -0.3136F));

		PartDefinition cube_r147 = leftFace.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(99, 118).addBox(-0.498F, -0.1287F, -0.7717F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(1.048F, 9.073F, 35.8283F, 1.5857F, 0.1028F, -0.3152F));

		PartDefinition cube_r148 = leftFace.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(39, 94).addBox(-0.777F, -3.9279F, 4.3951F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F))
				.texOffs(105, 32).addBox(-0.777F, -4.5279F, 4.3951F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F))
				.texOffs(120, 4).addBox(-0.777F, -4.5845F, 1.9054F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(104, 119).addBox(-0.777F, -4.5845F, 2.5054F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(105, 20).addBox(-0.777F, -4.1345F, 2.2054F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.4725F, 3.2391F, 32.0713F, 2.4644F, -0.1314F, -0.3297F));

		PartDefinition cube_r149 = leftFace.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(109, 98).addBox(-0.4415F, -11.7508F, -6.1494F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4725F, 3.2391F, 32.0713F, 0.723F, -0.0849F, -0.3F));

		PartDefinition cube_r150 = leftFace.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(69, 112).addBox(-0.4415F, -9.4499F, -5.6728F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4725F, 3.2391F, 32.0713F, 0.7753F, -0.0849F, -0.3F));

		PartDefinition cube_r151 = leftFace.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(105, 36).addBox(-0.4415F, 2.5831F, -8.9765F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.4725F, 3.2391F, 32.0713F, -0.5424F, -0.0849F, -0.3F));

		PartDefinition cube_r152 = leftFace.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(114, 119).addBox(-0.4415F, 6.995F, 0.6785F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4725F, 3.2391F, 32.0713F, -1.8601F, -0.0849F, -0.3F));

		PartDefinition cube_r153 = leftFace.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(5, 116).addBox(-0.4415F, 1.7497F, 6.5063F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4725F, 3.2391F, 32.0713F, -2.9509F, -0.0849F, -0.3F));

		PartDefinition cube_r154 = leftFace.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(105, 28).addBox(-0.777F, -5.0953F, 2.6627F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F))
				.texOffs(105, 24).addBox(-0.777F, -4.5453F, 2.6627F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4725F, 3.2391F, 32.0713F, 2.3335F, -0.1314F, -0.3297F));

		PartDefinition cube_r155 = leftFace.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(42, 106).addBox(-0.831F, -0.0526F, -1.7714F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.7978F, 5.1433F, 27.6586F, 2.4828F, -0.2167F, -0.2805F));

		PartDefinition cube_r156 = leftFace.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(40, 110).addBox(-0.831F, -0.1257F, -0.4252F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(1.7978F, 5.1433F, 27.6586F, 1.104F, -0.2167F, -0.2805F));

		PartDefinition cube_r157 = leftFace.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(40, 118).addBox(-0.5F, -0.0361F, 1.7229F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(35, 118).addBox(-0.5F, -0.1361F, 2.5229F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(117, 109).addBox(-0.5F, 0.0639F, 0.9229F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(109, 117).addBox(-0.5F, -0.2361F, 0.1229F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.1198F, 3.6849F, 25.4704F, 2.5222F, -0.0038F, -0.1967F));

		PartDefinition cube_r158 = leftFace.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(75, 117).addBox(-0.5F, -0.2671F, -0.7249F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(70, 117).addBox(-0.5F, -0.2671F, -1.5249F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(117, 33).addBox(-0.5F, -0.4671F, -2.2249F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(117, 30).addBox(-0.5F, -0.3671F, -2.9249F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.1198F, 3.6849F, 25.4704F, 2.3477F, -0.0038F, -0.1967F));

		PartDefinition cube_r159 = leftFace.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(117, 27).addBox(-0.5F, -1.126F, -3.4797F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.1198F, 3.6849F, 25.4704F, 2.6095F, -0.0038F, -0.1967F));

		PartDefinition cube_r160 = leftFace.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(28, 100).addBox(-0.777F, -5.2161F, 0.8704F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.4725F, 3.2391F, 32.0713F, 2.2899F, -0.1314F, -0.3297F));

		PartDefinition cube_r161 = leftFace.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(117, 15).addBox(-0.5F, -0.4816F, -0.4538F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2335F, 5.7102F, 35.2505F, -1.6657F, 0.1799F, -0.2012F));

		PartDefinition cube_r162 = leftFace.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(117, 24).addBox(-0.5F, -0.5346F, -0.5356F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(115, 116).addBox(-0.5F, -0.5346F, -1.1356F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2335F, 5.7102F, 35.2505F, -1.273F, 0.1799F, -0.2012F));

		PartDefinition cube_r163 = leftFace.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(103, 10).addBox(-0.777F, -0.5821F, 2.4166F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4725F, 3.2391F, 32.0713F, -0.4474F, -0.234F, -0.2843F));

		PartDefinition cube_r164 = leftFace.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(90, 74).addBox(-0.8F, -0.2F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.3107F, 3.6741F, 33.3339F, -0.3871F, 0.0958F, 0.5485F));

		PartDefinition cube_r165 = leftFace.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(90, 69).addBox(-0.777F, -0.2603F, -0.1563F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4725F, 3.2391F, 32.0713F, -0.3252F, -0.234F, -0.2843F));

		PartDefinition cube_r166 = leftFace.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(63, 108).addBox(-0.8F, -0.2F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F))
				.texOffs(33, 108).addBox(-0.8F, -0.2F, -1.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.498F, 2.9569F, 31.3729F, -0.2795F, 0.1229F, 0.5074F));

		PartDefinition cube_r167 = leftFace.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(19, 108).addBox(-0.777F, -0.2563F, -1.7513F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4725F, 3.2391F, 32.0713F, -0.2757F, -0.1314F, -0.3297F));

		PartDefinition cube_r168 = leftFace.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(26, 108).addBox(-0.8F, -0.2F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5669F, 2.5302F, 29.8334F, -0.2333F, 0.0712F, 0.5211F));

		PartDefinition cube_r169 = leftFace.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(12, 108).addBox(-0.777F, -0.3644F, -3.3435F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4725F, 3.2391F, 32.0713F, -0.2059F, -0.1314F, -0.3297F));

		PartDefinition cube_r170 = leftFace.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(77, 109).addBox(-0.8F, -0.2F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.6445F, 2.134F, 28.3071F, -0.2563F, 0.0971F, 0.5145F));

		PartDefinition cube_r171 = leftFace.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(70, 108).addBox(-0.777F, -0.2549F, -4.9264F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4725F, 3.2391F, 32.0713F, -0.2408F, -0.1314F, -0.3297F));

		PartDefinition cube_r172 = leftFace.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(112, 26).addBox(-0.777F, 8.3296F, 0.4256F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(112, 22).addBox(-0.777F, 8.3296F, -0.1744F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4725F, 3.2391F, 32.0713F, -1.9338F, -0.1314F, -0.3297F));

		PartDefinition cube_r173 = leftFace.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(115, 8).addBox(-0.777F, 9.5241F, 1.9469F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F))
				.texOffs(115, 4).addBox(-0.777F, 9.6241F, 1.7469F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4725F, 3.2391F, 32.0713F, -2.1258F, -0.1314F, -0.3297F));

		PartDefinition cube_r174 = leftFace.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(0, 112).addBox(-0.777F, 10.8953F, 2.9271F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4725F, 3.2391F, 32.0713F, -2.2305F, -0.1314F, -0.3297F));

		PartDefinition cube_r175 = leftFace.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(71, 99).addBox(-0.777F, 2.7414F, -8.2064F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4725F, 3.2391F, 32.0713F, -0.7121F, -0.1314F, -0.3297F));

		PartDefinition cube_r176 = leftFace.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(94, 49).addBox(-0.8F, -0.2F, -2.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.6755F, 1.0537F, 25.4382F, -0.4003F, 0.2489F, 0.4621F));

		PartDefinition cube_r177 = leftFace.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(99, 105).addBox(-0.777F, 0.9108F, -7.8979F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.4725F, 3.2391F, 32.0713F, -0.4503F, -0.1314F, -0.3297F));

		PartDefinition cube_r178 = leftFace.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(106, 74).addBox(-0.8F, -0.2F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.6879F, 1.6605F, 26.8359F, -0.3149F, 0.1612F, 0.4956F));

		PartDefinition cube_r179 = leftFace.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(81, 105).addBox(-0.777F, 0.1549F, -6.4609F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4725F, 3.2391F, 32.0713F, -0.3281F, -0.1314F, -0.3297F));

		PartDefinition cube_r180 = leftFace.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(94, 114).addBox(-0.777F, -6.1645F, -3.8888F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.4725F, 3.2391F, 32.0713F, 0.8064F, -0.1314F, -0.3297F));

		PartDefinition cube_r181 = leftFace.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(119, 119).addBox(-0.777F, -6.2496F, 0.3885F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.4725F, 3.2391F, 32.0713F, 1.6354F, -0.1314F, -0.3297F));

		PartDefinition cube_r182 = leftFace.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(94, 16).addBox(-0.831F, 0.3786F, -2.4092F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.7978F, 5.1433F, 27.6586F, 2.4304F, -0.2167F, -0.2805F));

		PartDefinition cube_r183 = leftFace.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(68, 93).addBox(-1.0608F, -0.4046F, -2.7626F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.7978F, 6.0433F, 29.8586F, 2.3611F, -0.2263F, -0.2729F));

		PartDefinition cube_r184 = leftFace.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(53, 103).addBox(-1.0289F, -0.6692F, -3.5877F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.7978F, 6.0433F, 29.8586F, 2.4866F, -0.237F, -0.2658F));

		PartDefinition cube_r185 = leftFace.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(103, 50).addBox(-1.0289F, -1.2481F, -5.092F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.7978F, 6.0433F, 29.8586F, 2.6612F, -0.237F, -0.2658F));

		PartDefinition cube_r186 = leftFace.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(103, 46).addBox(-1.0608F, -0.364F, -3.9831F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.195F))
				.texOffs(83, 53).addBox(-1.0608F, -0.539F, -4.0581F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(1.7978F, 6.0433F, 29.8586F, 2.3568F, -0.2263F, -0.2729F));

		PartDefinition cube_r187 = leftFace.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(110, 42).addBox(-0.5112F, -0.4804F, -0.6542F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(1.3002F, 9.358F, 33.3717F, 2.2935F, -0.0898F, -0.3584F));

		PartDefinition cube_r188 = leftFace.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(120, 42).addBox(-0.5112F, -0.6331F, -0.5865F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(1.3002F, 9.358F, 33.3717F, 2.5749F, -0.2263F, -0.4824F));

		PartDefinition cube_r189 = leftFace.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(120, 10).addBox(-0.5112F, -0.7513F, -0.0182F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(106, 58).addBox(-0.5112F, -0.3513F, -1.0182F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(1.3002F, 9.358F, 33.3717F, -2.6611F, -0.2263F, -0.4824F));

		PartDefinition cube_r190 = leftFace.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(120, 7).addBox(-0.5F, -0.1F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(1.5676F, 9.2616F, 32.0905F, 2.6186F, -0.2263F, -0.2729F));

		PartDefinition cube_r191 = leftFace.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(103, 14).addBox(-1.0F, -0.7277F, -4.7043F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.1726F, 5.6903F, 36.4422F, 0.8466F, -0.1548F, -0.2465F));

		PartDefinition cube_r192 = leftFace.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(118, 92).addBox(-1.0F, 1.3411F, -5.031F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1726F, 5.6903F, 36.4422F, 0.3666F, -0.1548F, -0.2465F));

		PartDefinition cube_r193 = leftFace.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(110, 15).addBox(-1.8F, -0.2F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4791F, 4.864F, 35.7318F, -1.2646F, -0.9026F, 1.1443F));

		PartDefinition cube_r194 = leftFace.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(94, 44).addBox(-1.0F, -0.06F, -2.8803F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(0.8499F, 6.5904F, 38.0081F, -0.6345F, 0.0828F, -0.1044F));

		PartDefinition cube_r195 = leftFace.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(112, 109).addBox(-0.5F, -1.6F, -0.25F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F))
				.texOffs(105, 112).addBox(-0.5F, -1.6F, -0.75F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(1.2598F, 10.1194F, 37.2224F, -0.0948F, 0.1345F, -1.5145F));

		PartDefinition cube_r196 = leftFace.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(113, 57).addBox(-0.7056F, -1.9589F, -0.8261F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.007F))
				.texOffs(110, 47).addBox(-0.7056F, -2.9589F, -1.8261F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(0.7762F, 8.5677F, 36.2773F, 1.396F, -0.0311F, -0.3197F));

		PartDefinition cube_r197 = leftFace.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(118, 89).addBox(-0.7056F, -0.9589F, -1.2261F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.9661F, 8.6852F, 37.2521F, 1.9616F, 0.1407F, -0.3502F));

		PartDefinition cube_r198 = leftFace.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(98, 0).addBox(-0.7056F, -2.9589F, -1.8261F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(0.9661F, 8.6852F, 37.2521F, 1.3943F, 0.1407F, -0.3502F));

		PartDefinition cube_r199 = leftFace.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(0, 108).addBox(-0.5F, -0.5F, -0.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(0.8412F, 4.7801F, 27.6063F, -0.7399F, 0.211F, -0.2042F));

		PartDefinition cube_r200 = leftFace.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(88, 107).addBox(-1.4F, -0.5F, -0.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.254F)), PartPose.offsetAndRotation(0.8148F, 4.2657F, 27.0192F, -0.8613F, 0.5178F, -0.5383F));

		PartDefinition cube_r201 = leftFace.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(0, 72).addBox(0.15F, -0.5F, -3.5F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.254F))
				.texOffs(71, 71).addBox(-0.35F, -0.5F, -3.5F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.248F)), PartPose.offsetAndRotation(-0.0927F, 2.0041F, 24.4241F, -0.7208F, 0.0481F, -0.0576F));

		PartDefinition cube_r202 = leftFace.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(71, 61).addBox(-0.5F, -0.5F, -0.975F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(0.1496F, 4.9053F, 27.737F, -0.7222F, 0.0744F, -0.0807F));

		PartDefinition cube_r203 = leftFace.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(106, 70).addBox(-1.7114F, -0.6911F, -0.2731F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(0.9661F, 8.6852F, 37.2521F, 0.6177F, 0.1358F, -0.3526F));

		PartDefinition cube_r204 = leftFace.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(89, 28).addBox(-0.9329F, -0.2034F, -3.0777F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(0.7869F, 6.6635F, 37.846F, 0.0807F, 0.0539F, -0.1403F));

		PartDefinition cube_r205 = leftFace.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(89, 0).addBox(-0.9329F, -0.2034F, -2.8777F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.7869F, 6.6635F, 37.846F, -0.5302F, 0.0539F, -0.1403F));

		PartDefinition cube_r206 = leftFace.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(95, 97).addBox(-1.0F, 0.3569F, -1.1304F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1726F, 5.6903F, 36.4422F, -0.5933F, -0.1548F, -0.2465F));

		PartDefinition cube_r207 = leftFace.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(94, 118).addBox(-0.5199F, 0.0538F, -0.5281F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.4071F, 6.6484F, 36.4719F, -2.8855F, 0.0425F, -0.1402F));

		PartDefinition rightFace = head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2979F, -10.615F, -35.8902F, 0.0F, -0.0175F, 0.0F));

		PartDefinition cube_r208 = rightFace.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(116, 95).mirror().addBox(-0.4801F, -1.0729F, -0.5801F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false)
				.texOffs(89, 116).mirror().addBox(-0.4801F, -1.0729F, -0.7801F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.4071F, 6.6484F, 36.4719F, 0.8931F, -0.0425F, 0.1402F));

		PartDefinition cube_r209 = rightFace.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(117, 21).mirror().addBox(-0.4801F, -0.7385F, -1.1007F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(-0.4071F, 6.6484F, 36.4719F, 0.5004F, -0.0425F, 0.1402F));

		PartDefinition cube_r210 = rightFace.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(120, 48).mirror().addBox(-0.4801F, -0.0297F, -0.6195F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(-0.4071F, 6.6484F, 36.4719F, -0.3723F, -0.0425F, 0.1402F));

		PartDefinition cube_r211 = rightFace.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(117, 18).mirror().addBox(-0.4801F, -0.6305F, -0.0262F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(-0.4071F, 6.6484F, 36.4719F, -1.3322F, -0.0425F, 0.1402F));

		PartDefinition cube_r212 = rightFace.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(120, 45).mirror().addBox(-0.4801F, -1.1162F, -0.789F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.4071F, 6.6484F, 36.4719F, -2.2485F, -0.0425F, 0.1402F));

		PartDefinition cube_r213 = rightFace.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(15, 119).mirror().addBox(-0.4801F, -0.8193F, -1.095F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(-0.4071F, 6.6484F, 36.4719F, -2.5976F, -0.0425F, 0.1402F));

		PartDefinition cube_r214 = rightFace.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(121, 101).mirror().addBox(-0.6301F, -0.4282F, -0.4709F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(10, 119).mirror().addBox(-0.4051F, -0.4282F, -0.4709F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4071F, 6.6484F, 36.4719F, 2.6297F, -0.0425F, 0.1402F));

		PartDefinition cube_r215 = rightFace.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(5, 119).mirror().addBox(-0.4801F, 0.0501F, -0.4062F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.4071F, 6.6484F, 36.4719F, 2.5075F, -0.0425F, 0.1402F));

		PartDefinition cube_r216 = rightFace.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(121, 39).mirror().addBox(-0.552F, -0.7686F, -0.3615F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-1.048F, 9.073F, 35.8283F, 0.419F, 0.0567F, 0.3863F));

		PartDefinition cube_r217 = rightFace.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(106, 62).mirror().addBox(-0.5123F, -0.8092F, -1.7523F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-1.048F, 9.073F, 35.9283F, 0.4638F, 0.03F, 0.3136F));

		PartDefinition cube_r218 = rightFace.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(70, 120).mirror().addBox(-0.502F, -1.6563F, 0.0244F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-1.048F, 9.073F, 35.8283F, -0.4084F, -0.1028F, 0.3152F));

		PartDefinition cube_r219 = rightFace.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(120, 54).mirror().addBox(-0.502F, -1.5475F, -0.9233F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-1.048F, 9.073F, 35.8283F, -1.1065F, -0.1028F, 0.3152F));

		PartDefinition cube_r220 = rightFace.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(120, 115).mirror().addBox(-0.502F, -1.0441F, -0.1296F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-1.048F, 9.073F, 35.8283F, -1.3247F, -0.1028F, 0.3152F));

		PartDefinition cube_r221 = rightFace.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(120, 112).mirror().addBox(-0.502F, -1.1117F, -1.1692F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.306F)).mirror(false), PartPose.offsetAndRotation(-1.048F, 9.073F, 35.8283F, -2.5028F, -0.1028F, 0.3152F));

		PartDefinition cube_r222 = rightFace.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(109, 120).mirror().addBox(-0.502F, 0.1447F, -1.403F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-1.048F, 9.073F, 35.8283F, 2.6459F, -0.1028F, 0.3152F));

		PartDefinition cube_r223 = rightFace.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(75, 120).mirror().addBox(-0.502F, 0.6422F, 0.0583F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-1.048F, 9.073F, 35.8283F, 1.4678F, -0.1028F, 0.3152F));

		PartDefinition cube_r224 = rightFace.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(120, 51).mirror().addBox(-0.502F, -0.4845F, 0.8265F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-1.048F, 9.073F, 35.8283F, 0.5515F, -0.1028F, 0.3152F));

		PartDefinition cube_r225 = rightFace.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(35, 121).mirror().addBox(-0.502F, -0.1544F, 0.1536F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(106, 66).mirror().addBox(-0.502F, -0.2544F, -0.3964F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.296F)).mirror(false)
				.texOffs(40, 121).mirror().addBox(-0.502F, -0.6544F, 0.0036F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(0, 119).mirror().addBox(-0.502F, -0.6544F, 0.4036F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-1.048F, 9.073F, 35.8283F, 0.7261F, -0.1028F, 0.3152F));

		PartDefinition cube_r226 = rightFace.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(50, 121).mirror().addBox(-0.5123F, -0.7204F, -0.8707F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(45, 121).mirror().addBox(-0.5123F, -0.7204F, -0.4707F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-1.048F, 9.073F, 35.9283F, 0.7693F, 0.03F, 0.3136F));

		PartDefinition cube_r227 = rightFace.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(118, 105).mirror().addBox(-0.5123F, -2.0281F, -0.7702F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false)
				.texOffs(79, 113).mirror().addBox(-0.5123F, -1.6281F, -0.7702F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.295F)).mirror(false), PartPose.offsetAndRotation(-1.048F, 9.073F, 35.9283F, 1.6288F, 0.03F, 0.3136F));

		PartDefinition cube_r228 = rightFace.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(99, 118).mirror().addBox(-0.502F, -0.1287F, -0.7717F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-1.048F, 9.073F, 35.8283F, 1.5857F, -0.1028F, 0.3152F));

		PartDefinition cube_r229 = rightFace.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(39, 94).mirror().addBox(-0.223F, -3.9279F, 4.3951F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(105, 32).mirror().addBox(-0.223F, -4.5279F, 4.3951F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(120, 4).mirror().addBox(-0.223F, -4.5845F, 1.9054F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(104, 119).mirror().addBox(-0.223F, -4.5845F, 2.5054F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(105, 20).mirror().addBox(-0.223F, -4.1345F, 2.2054F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.4725F, 3.2391F, 32.0713F, 2.4644F, 0.1314F, 0.3297F));

		PartDefinition cube_r230 = rightFace.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(109, 98).mirror().addBox(-0.5585F, -11.7508F, -6.1494F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4725F, 3.2391F, 32.0713F, 0.723F, 0.0849F, 0.3F));

		PartDefinition cube_r231 = rightFace.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(69, 112).mirror().addBox(-0.5585F, -9.4499F, -5.6728F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4725F, 3.2391F, 32.0713F, 0.7753F, 0.0849F, 0.3F));

		PartDefinition cube_r232 = rightFace.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(105, 36).mirror().addBox(-0.5585F, 2.5831F, -8.9765F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.4725F, 3.2391F, 32.0713F, -0.5424F, 0.0849F, 0.3F));

		PartDefinition cube_r233 = rightFace.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(114, 119).mirror().addBox(-0.5585F, 6.995F, 0.6785F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4725F, 3.2391F, 32.0713F, -1.8601F, 0.0849F, 0.3F));

		PartDefinition cube_r234 = rightFace.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(5, 116).mirror().addBox(-0.5585F, 1.7497F, 6.5063F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.4725F, 3.2391F, 32.0713F, -2.9509F, 0.0849F, 0.3F));

		PartDefinition cube_r235 = rightFace.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(105, 28).mirror().addBox(-0.223F, -5.0953F, 2.6627F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(105, 24).mirror().addBox(-0.223F, -4.5453F, 2.6627F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.4725F, 3.2391F, 32.0713F, 2.3335F, 0.1314F, 0.3297F));

		PartDefinition cube_r236 = rightFace.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(42, 106).mirror().addBox(-0.169F, -0.0526F, -1.7714F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.7978F, 5.1433F, 27.6586F, 2.4828F, 0.2167F, 0.2805F));

		PartDefinition cube_r237 = rightFace.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(40, 110).mirror().addBox(-0.169F, -0.1257F, -0.4252F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-1.7978F, 5.1433F, 27.6586F, 1.104F, 0.2167F, 0.2805F));

		PartDefinition cube_r238 = rightFace.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(40, 118).mirror().addBox(-0.5F, -0.0361F, 1.7229F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(35, 118).mirror().addBox(-0.5F, -0.1361F, 2.5229F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(117, 109).mirror().addBox(-0.5F, 0.0639F, 0.9229F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(109, 117).mirror().addBox(-0.5F, -0.2361F, 0.1229F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.1198F, 3.6849F, 25.4704F, 2.5222F, 0.0038F, 0.1967F));

		PartDefinition cube_r239 = rightFace.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(75, 117).mirror().addBox(-0.5F, -0.2671F, -0.7249F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(70, 117).mirror().addBox(-0.5F, -0.2671F, -1.5249F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(117, 33).mirror().addBox(-0.5F, -0.4671F, -2.2249F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(117, 30).mirror().addBox(-0.5F, -0.3671F, -2.9249F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.1198F, 3.6849F, 25.4704F, 2.3477F, 0.0038F, 0.1967F));

		PartDefinition cube_r240 = rightFace.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(117, 27).mirror().addBox(-0.5F, -1.126F, -3.4797F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.1198F, 3.6849F, 25.4704F, 2.6095F, 0.0038F, 0.1967F));

		PartDefinition cube_r241 = rightFace.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(28, 100).mirror().addBox(-0.223F, -5.2161F, 0.8704F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.4725F, 3.2391F, 32.0713F, 2.2899F, 0.1314F, 0.3297F));

		PartDefinition cube_r242 = rightFace.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(117, 15).mirror().addBox(-0.5F, -0.4816F, -0.4538F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.2335F, 5.7102F, 35.2505F, -1.6657F, -0.1799F, 0.2012F));

		PartDefinition cube_r243 = rightFace.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(117, 24).mirror().addBox(-0.5F, -0.5346F, -0.5356F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(115, 116).mirror().addBox(-0.5F, -0.5346F, -1.1356F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.2335F, 5.7102F, 35.2505F, -1.273F, -0.1799F, 0.2012F));

		PartDefinition cube_r244 = rightFace.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(103, 10).mirror().addBox(-0.223F, -0.5821F, 2.4166F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4725F, 3.2391F, 32.0713F, -0.4474F, 0.234F, 0.2843F));

		PartDefinition cube_r245 = rightFace.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(90, 74).mirror().addBox(-0.2F, -0.2F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.3107F, 3.6741F, 33.3339F, -0.3871F, -0.0958F, -0.5485F));

		PartDefinition cube_r246 = rightFace.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(90, 69).mirror().addBox(-0.223F, -0.2603F, -0.1563F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.4725F, 3.2391F, 32.0713F, -0.3252F, 0.234F, 0.2843F));

		PartDefinition cube_r247 = rightFace.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(63, 108).mirror().addBox(-0.2F, -0.2F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(33, 108).mirror().addBox(-0.2F, -0.2F, -1.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.498F, 2.9569F, 31.3729F, -0.2795F, -0.1229F, -0.5074F));

		PartDefinition cube_r248 = rightFace.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(19, 108).mirror().addBox(-0.223F, -0.2563F, -1.7513F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4725F, 3.2391F, 32.0713F, -0.2757F, 0.1314F, 0.3297F));

		PartDefinition cube_r249 = rightFace.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(26, 108).mirror().addBox(-0.2F, -0.2F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.5669F, 2.5302F, 29.8334F, -0.2333F, -0.0712F, -0.5211F));

		PartDefinition cube_r250 = rightFace.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(12, 108).mirror().addBox(-0.223F, -0.3644F, -3.3435F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.4725F, 3.2391F, 32.0713F, -0.2059F, 0.1314F, 0.3297F));

		PartDefinition cube_r251 = rightFace.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(77, 109).mirror().addBox(-0.2F, -0.2F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.6445F, 2.134F, 28.3071F, -0.2563F, -0.0971F, -0.5145F));

		PartDefinition cube_r252 = rightFace.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(70, 108).mirror().addBox(-0.223F, -0.2549F, -4.9264F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4725F, 3.2391F, 32.0713F, -0.2408F, 0.1314F, 0.3297F));

		PartDefinition cube_r253 = rightFace.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(112, 26).mirror().addBox(-0.223F, 8.3296F, 0.4256F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(112, 22).mirror().addBox(-0.223F, 8.3296F, -0.1744F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4725F, 3.2391F, 32.0713F, -1.9338F, 0.1314F, 0.3297F));

		PartDefinition cube_r254 = rightFace.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(115, 8).mirror().addBox(-0.223F, 9.5241F, 1.9469F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(115, 4).mirror().addBox(-0.223F, 9.6241F, 1.7469F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.4725F, 3.2391F, 32.0713F, -2.1258F, 0.1314F, 0.3297F));

		PartDefinition cube_r255 = rightFace.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(0, 112).mirror().addBox(-0.223F, 10.8953F, 2.9271F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4725F, 3.2391F, 32.0713F, -2.2305F, 0.1314F, 0.3297F));

		PartDefinition cube_r256 = rightFace.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(71, 99).mirror().addBox(-0.223F, 2.7414F, -8.2064F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.4725F, 3.2391F, 32.0713F, -0.7121F, 0.1314F, 0.3297F));

		PartDefinition cube_r257 = rightFace.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(94, 49).mirror().addBox(-0.2F, -0.2F, -2.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.6755F, 1.0537F, 25.4382F, -0.4003F, -0.2489F, -0.4621F));

		PartDefinition cube_r258 = rightFace.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(99, 105).mirror().addBox(-0.223F, 0.9108F, -7.8979F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.4725F, 3.2391F, 32.0713F, -0.4503F, 0.1314F, 0.3297F));

		PartDefinition cube_r259 = rightFace.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(106, 74).mirror().addBox(-0.2F, -0.2F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.6879F, 1.6605F, 26.8359F, -0.3149F, -0.1612F, -0.4956F));

		PartDefinition cube_r260 = rightFace.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(81, 105).mirror().addBox(-0.223F, 0.1549F, -6.4609F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.4725F, 3.2391F, 32.0713F, -0.3281F, 0.1314F, 0.3297F));

		PartDefinition cube_r261 = rightFace.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(94, 114).mirror().addBox(-0.223F, -6.1645F, -3.8888F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.4725F, 3.2391F, 32.0713F, 0.8064F, 0.1314F, 0.3297F));

		PartDefinition cube_r262 = rightFace.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(119, 119).mirror().addBox(-0.223F, -6.2496F, 0.3885F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.4725F, 3.2391F, 32.0713F, 1.6354F, 0.1314F, 0.3297F));

		PartDefinition cube_r263 = rightFace.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(94, 16).mirror().addBox(-0.169F, 0.3786F, -2.4092F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.7978F, 5.1433F, 27.6586F, 2.4304F, 0.2167F, 0.2805F));

		PartDefinition cube_r264 = rightFace.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(68, 93).mirror().addBox(0.0608F, -0.4046F, -2.7626F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.7978F, 6.0433F, 29.8586F, 2.3611F, 0.2263F, 0.2729F));

		PartDefinition cube_r265 = rightFace.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(53, 103).mirror().addBox(0.0289F, -0.6692F, -3.5877F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.7978F, 6.0433F, 29.8586F, 2.4866F, 0.237F, 0.2658F));

		PartDefinition cube_r266 = rightFace.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(103, 50).mirror().addBox(0.0289F, -1.2481F, -5.092F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.7978F, 6.0433F, 29.8586F, 2.6612F, 0.237F, 0.2658F));

		PartDefinition cube_r267 = rightFace.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(103, 46).mirror().addBox(0.0608F, -0.364F, -3.9831F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.195F)).mirror(false)
				.texOffs(83, 53).mirror().addBox(0.0608F, -0.539F, -4.0581F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-1.7978F, 6.0433F, 29.8586F, 2.3568F, 0.2263F, 0.2729F));

		PartDefinition cube_r268 = rightFace.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(110, 42).mirror().addBox(-0.4888F, -0.4804F, -0.6542F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-1.3002F, 9.358F, 33.3717F, 2.2935F, 0.0898F, 0.3584F));

		PartDefinition cube_r269 = rightFace.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(120, 42).mirror().addBox(-0.4888F, -0.6331F, -0.5865F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-1.3002F, 9.358F, 33.3717F, 2.5749F, 0.2263F, 0.4824F));

		PartDefinition cube_r270 = rightFace.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(120, 10).mirror().addBox(-0.4888F, -0.7513F, -0.0182F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(106, 58).mirror().addBox(-0.4888F, -0.3513F, -1.0182F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-1.3002F, 9.358F, 33.3717F, -2.6611F, 0.2263F, 0.4824F));

		PartDefinition cube_r271 = rightFace.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(120, 7).mirror().addBox(-0.5F, -0.1F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-1.5676F, 9.2616F, 32.0905F, 2.6186F, 0.2263F, 0.2729F));

		PartDefinition cube_r272 = rightFace.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(103, 14).mirror().addBox(0.0F, -0.7277F, -4.7043F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.1726F, 5.6903F, 36.4422F, 0.8466F, 0.1548F, 0.2465F));

		PartDefinition cube_r273 = rightFace.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(118, 92).mirror().addBox(0.0F, 1.3411F, -5.031F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.1726F, 5.6903F, 36.4422F, 0.3666F, 0.1548F, 0.2465F));

		PartDefinition cube_r274 = rightFace.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(110, 15).mirror().addBox(-0.2F, -0.2F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4791F, 4.864F, 35.7318F, -1.2646F, 0.9026F, -1.1443F));

		PartDefinition cube_r275 = rightFace.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(94, 44).mirror().addBox(0.0F, -0.06F, -2.8803F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(-0.8499F, 6.5904F, 38.0081F, -0.6345F, -0.0828F, 0.1044F));

		PartDefinition cube_r276 = rightFace.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(112, 109).mirror().addBox(-0.5F, -1.6F, -0.25F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false)
				.texOffs(105, 112).mirror().addBox(-0.5F, -1.6F, -0.75F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(-1.2598F, 10.1194F, 37.2224F, -0.0948F, -0.1345F, 1.5145F));

		PartDefinition cube_r277 = rightFace.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(113, 57).mirror().addBox(-0.2944F, -1.9589F, -0.8261F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.007F)).mirror(false)
				.texOffs(110, 47).mirror().addBox(-0.2944F, -2.9589F, -1.8261F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(-0.7762F, 8.5677F, 36.2773F, 1.396F, 0.0311F, 0.3197F));

		PartDefinition cube_r278 = rightFace.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(118, 89).mirror().addBox(-0.2944F, -0.9589F, -1.2261F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.9661F, 8.6852F, 37.2521F, 1.9616F, -0.1407F, 0.3502F));

		PartDefinition cube_r279 = rightFace.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(98, 0).mirror().addBox(-0.2944F, -2.9589F, -1.8261F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(-0.9661F, 8.6852F, 37.2521F, 1.3943F, -0.1407F, 0.3502F));

		PartDefinition cube_r280 = rightFace.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(0, 108).mirror().addBox(-0.5F, -0.5F, -0.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F)).mirror(false), PartPose.offsetAndRotation(-0.8412F, 4.7801F, 27.6063F, -0.7399F, -0.211F, 0.2042F));

		PartDefinition cube_r281 = rightFace.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(88, 107).mirror().addBox(0.4F, -0.5F, -0.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.254F)).mirror(false), PartPose.offsetAndRotation(-0.8148F, 4.2657F, 27.0192F, -0.8613F, -0.5178F, 0.5383F));

		PartDefinition cube_r282 = rightFace.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(0, 72).mirror().addBox(-1.15F, -0.5F, -3.5F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.254F)).mirror(false)
				.texOffs(71, 71).mirror().addBox(-0.65F, -0.5F, -3.5F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.248F)).mirror(false), PartPose.offsetAndRotation(0.0927F, 2.0041F, 24.4241F, -0.7208F, -0.0481F, 0.0576F));

		PartDefinition cube_r283 = rightFace.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(71, 61).mirror().addBox(-0.5F, -0.5F, -0.975F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.25F)).mirror(false), PartPose.offsetAndRotation(-0.1496F, 4.9053F, 27.737F, -0.7222F, -0.0744F, 0.0807F));

		PartDefinition cube_r284 = rightFace.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(106, 70).mirror().addBox(-0.2886F, -0.6911F, -0.2731F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(-0.9661F, 8.6852F, 37.2521F, 0.6177F, -0.1358F, 0.3526F));

		PartDefinition cube_r285 = rightFace.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(89, 28).mirror().addBox(-0.0671F, -0.2034F, -3.0777F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(-0.7869F, 6.6635F, 37.846F, 0.0807F, -0.0539F, 0.1403F));

		PartDefinition cube_r286 = rightFace.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(89, 0).mirror().addBox(-0.0671F, -0.2034F, -2.8777F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.7869F, 6.6635F, 37.846F, -0.5302F, -0.0539F, 0.1403F));

		PartDefinition cube_r287 = rightFace.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(95, 97).mirror().addBox(0.0F, 0.3569F, -1.1304F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.1726F, 5.6903F, 36.4422F, -0.5933F, 0.1548F, 0.2465F));

		PartDefinition cube_r288 = rightFace.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(94, 118).mirror().addBox(-0.4801F, 0.0538F, -0.5281F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.4071F, 6.6484F, 36.4719F, -2.8855F, -0.0425F, 0.1402F));

		PartDefinition leftwing1 = chest1.addOrReplaceChild("leftwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(3.2293F, 3.434F, -0.5417F, 0.2563F, -1.171F, 0.6905F));

		PartDefinition cube_r289 = leftwing1.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(80, 88).mirror().addBox(0.1F, 0.0F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(4.8925F, -0.548F, -0.212F, -1.1373F, 0.4249F, 0.1885F));

		PartDefinition cube_r290 = leftwing1.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(103, 126).mirror().addBox(-2.2F, 0.25F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(8.6858F, -0.0622F, -1.3846F, -1.139F, 0.417F, 0.1845F));

		PartDefinition cube_r291 = leftwing1.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(82, 123).mirror().addBox(0.0F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(4.8925F, -0.548F, -0.212F, -1.159F, 0.2975F, 0.1274F));

		PartDefinition cube_r292 = leftwing1.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(76, 29).addBox(-2.5F, -0.7F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(2.3435F, -0.5682F, -0.1631F, -1.1611F, 0.2815F, 0.1201F));

		PartDefinition cube_r293 = leftwing1.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(84, 116).addBox(0.125F, -0.525F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.7468F, -1.0001F, 0.8796F, -1.1339F, 0.4407F, 0.1966F));

		PartDefinition cube_r294 = leftwing1.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(116, 77).addBox(-0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.3159F, -0.6508F, 0.0364F, -1.1767F, -0.0806F, -0.0335F));

		PartDefinition cube_r295 = leftwing1.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(112, 34).addBox(-0.1F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0698F, -0.8267F, 0.461F, -0.879F, -0.9275F, -0.5853F));

		PartDefinition cube_r296 = leftwing1.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(105, 109).addBox(-0.7F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.746F, -0.6893F, 0.1293F, 1.0483F, 0.6968F, 2.7876F));

		PartDefinition cube_r297 = leftwing1.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(15, 116).addBox(-1.225F, -2.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.1518F, 0.4374F, -2.5909F, -1.1532F, 0.3375F, 0.1459F));

		PartDefinition leftwing2 = leftwing1.addOrReplaceChild("leftwing2", CubeListBuilder.create().texOffs(49, 80).addBox(-1.3789F, -0.0386F, -0.1429F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(7.5985F, -0.0653F, -2.0951F, -2.1332F, -0.2457F, -2.6605F));

		PartDefinition cube_r298 = leftwing2.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(64, 72).addBox(-0.5F, -7.5F, -0.5F, 1.0F, 13.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.1789F, 7.4614F, -0.4429F, 0.0F, 0.0F, 0.0175F));

		PartDefinition cube_r299 = leftwing2.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(115, 45).addBox(-0.5F, -1.4F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F))
				.texOffs(12, 112).addBox(-0.5F, -1.0F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.6153F, 9.7884F, -0.4215F, 0.0F, -1.5708F, 0.384F));

		PartDefinition cube_r300 = leftwing2.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(84, 111).addBox(-1.5824F, -3.2336F, -0.5694F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.4364F, 13.3119F, 0.661F, 0.0F, -1.5708F, 0.2531F));

		PartDefinition cube_r301 = leftwing2.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(122, 16).addBox(-1.5824F, -0.7179F, -0.5068F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.4364F, 13.3119F, 0.661F, 0.0F, -1.5708F, 0.3927F));

		PartDefinition leftwing3 = leftwing2.addOrReplaceChild("leftwing3", CubeListBuilder.create().texOffs(39, 72).addBox(-0.6096F, 0.6238F, 0.049F, 1.0F, 20.0F, 1.0F, new CubeDeformation(-0.115F)), PartPose.offsetAndRotation(-0.2143F, 12.8571F, -0.3694F, -0.023F, 0.1383F, 1.1954F));

		PartDefinition cube_r302 = leftwing3.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(103, 54).addBox(-0.2F, -0.8F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(-0.6096F, 0.9238F, 0.549F, 0.0F, 0.0F, -0.48F));

		PartDefinition lefthand2 = leftwing3.addOrReplaceChild("lefthand2", CubeListBuilder.create().texOffs(81, 7).addBox(-1.0495F, -0.3636F, -0.0678F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.415F, 20.6646F, 0.523F, 0.0573F, -0.3184F, -0.2367F));

		PartDefinition leftwing4 = leftwing3.addOrReplaceChild("leftwing4", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.0042F, 19.8892F, 0.7083F, 1.4561F, 0.0447F, -0.5857F));

		PartDefinition cube_r303 = leftwing4.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(0, 0).addBox(-0.425F, -0.55F, -9.5F, 1.0F, 1.0F, 21.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.3799F, -0.0164F, 8.846F, 0.0F, 0.0F, 0.6981F));

		PartDefinition leftwing5 = leftwing4.addOrReplaceChild("leftwing5", CubeListBuilder.create().texOffs(45, 0).addBox(-0.3057F, -0.7945F, -0.1036F, 1.0F, 1.0F, 14.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.6406F, 0.104F, 20.2113F, 0.2195F, -0.0369F, 0.6904F));

		PartDefinition leftwing6 = leftwing5.addOrReplaceChild("leftwing6", CubeListBuilder.create().texOffs(29, 47).addBox(-0.1991F, -0.8283F, -0.087F, 1.0F, 1.0F, 12.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.1433F, 0.0549F, 13.7899F, 0.1937F, 0.1173F, -0.0325F));

		PartDefinition leftwing7 = leftwing6.addOrReplaceChild("leftwing7", CubeListBuilder.create().texOffs(45, 32).addBox(-0.5F, -0.5F, -0.2F, 1.0F, 1.0F, 13.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.3185F, -0.2966F, 11.7459F, 0.1809F, 0.3916F, 0.0244F));

		PartDefinition rightwing1 = chest1.addOrReplaceChild("rightwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.3007F, 3.434F, -0.5417F, 0.1465F, 0.8283F, -0.8192F));

		PartDefinition cube_r304 = rightwing1.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(93, 84).addBox(-3.1F, 0.0F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8925F, -0.548F, -0.212F, -1.1373F, -0.4249F, -0.1885F));

		PartDefinition cube_r305 = rightwing1.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(109, 95).addBox(0.2F, 0.25F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-8.6858F, -0.0622F, -1.3846F, -1.139F, -0.417F, -0.1845F));

		PartDefinition cube_r306 = rightwing1.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(52, 111).addBox(-2.0F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-4.8925F, -0.548F, -0.212F, -1.159F, -0.2975F, -0.1274F));

		PartDefinition cube_r307 = rightwing1.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(81, 19).addBox(-2.5F, -0.7F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-2.3435F, -0.5682F, -0.1631F, -1.1611F, -0.2815F, -0.1201F));

		PartDefinition cube_r308 = rightwing1.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(104, 116).addBox(-1.125F, -0.525F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.7468F, -1.0001F, 0.8796F, -1.1339F, -0.4407F, -0.1966F));

		PartDefinition cube_r309 = rightwing1.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(116, 102).addBox(-0.9F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.3159F, -0.6508F, 0.0364F, -1.1767F, 0.0806F, 0.0335F));

		PartDefinition cube_r310 = rightwing1.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(64, 112).addBox(-0.9F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0698F, -0.8267F, 0.461F, -0.879F, 0.9275F, 0.5853F));

		PartDefinition cube_r311 = rightwing1.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(45, 111).addBox(-1.3F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.746F, -0.6893F, 0.1293F, 1.0483F, -0.6968F, -2.7876F));

		PartDefinition cube_r312 = rightwing1.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(20, 116).addBox(0.225F, -2.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.1518F, 0.4374F, -2.5909F, -1.1532F, -0.3375F, -0.1459F));

		PartDefinition rightwing2 = rightwing1.addOrReplaceChild("rightwing2", CubeListBuilder.create().texOffs(54, 80).addBox(0.3789F, -0.0386F, -0.1429F, 1.0F, 13.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-7.5985F, -0.0653F, -2.0951F, -2.1187F, 0.1195F, 2.74F));

		PartDefinition cube_r313 = rightwing2.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(76, 7).addBox(-0.5F, -7.5F, -0.5F, 1.0F, 13.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.1789F, 7.4614F, -0.4429F, 0.0F, 0.0F, -0.0175F));

		PartDefinition cube_r314 = rightwing2.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(0, 116).addBox(-0.5F, -1.4F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F))
				.texOffs(17, 112).addBox(-0.5F, -1.0F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.6153F, 9.7884F, -0.4215F, 0.0F, 1.5708F, -0.384F));

		PartDefinition cube_r315 = rightwing2.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(89, 111).addBox(0.5824F, -3.2336F, -0.5694F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(-0.4364F, 13.3119F, 0.661F, 0.0F, 1.5708F, -0.2531F));

		PartDefinition cube_r316 = rightwing2.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(122, 19).addBox(0.5824F, -0.7179F, -0.5068F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(-0.4364F, 13.3119F, 0.661F, 0.0F, 1.5708F, -0.3927F));

		PartDefinition rightwing3 = rightwing2.addOrReplaceChild("rightwing3", CubeListBuilder.create().texOffs(44, 72).addBox(-0.3904F, 0.6238F, 0.049F, 1.0F, 20.0F, 1.0F, new CubeDeformation(-0.115F)), PartPose.offsetAndRotation(0.2143F, 12.8571F, -0.3694F, -0.0744F, -0.119F, -0.7998F));

		PartDefinition cube_r317 = rightwing3.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(106, 105).addBox(-1.8F, -0.8F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(0.6096F, 0.9238F, 0.549F, 0.0F, 0.0F, 0.48F));

		PartDefinition righthand2 = rightwing3.addOrReplaceChild("righthand2", CubeListBuilder.create().texOffs(69, 81).addBox(-0.9505F, -0.3636F, -0.0678F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.415F, 20.6646F, 0.523F, 0.0307F, 0.367F, -0.2243F));

		PartDefinition rightwing4 = rightwing3.addOrReplaceChild("rightwing4", CubeListBuilder.create(), PartPose.offsetAndRotation(1.0042F, 19.8892F, 0.7083F, 1.4715F, -0.0728F, 0.325F));

		PartDefinition cube_r318 = rightwing4.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(0, 23).addBox(-0.575F, -0.55F, -9.5F, 1.0F, 1.0F, 21.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.3799F, -0.0164F, 8.846F, 0.0F, 0.0F, -0.6981F));

		PartDefinition rightwing5 = rightwing4.addOrReplaceChild("rightwing5", CubeListBuilder.create().texOffs(45, 16).addBox(-0.6943F, -0.7945F, -0.1036F, 1.0F, 1.0F, 14.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.6406F, 0.104F, 20.2113F, 0.2195F, 0.0369F, -0.6904F));

		PartDefinition rightwing6 = rightwing5.addOrReplaceChild("rightwing6", CubeListBuilder.create().texOffs(56, 47).addBox(-0.8009F, -0.8283F, -0.087F, 1.0F, 1.0F, 12.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.1433F, 0.0549F, 13.7899F, 0.1937F, -0.1173F, 0.0325F));

		PartDefinition rightwing7 = rightwing6.addOrReplaceChild("rightwing7", CubeListBuilder.create().texOffs(0, 46).addBox(-0.5F, -0.5F, -0.2F, 1.0F, 1.0F, 13.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.3185F, -0.2966F, 11.7459F, 0.1809F, -0.3916F, -0.0244F));

		PartDefinition body = chest1.addOrReplaceChild("body", CubeListBuilder.create().texOffs(70, 87).addBox(-0.5357F, -0.5081F, -0.0684F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.3212F, 1.9887F, -0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r319 = body.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(65, 122).addBox(-0.0357F, -1.2778F, 0.0256F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4157F, 2.8999F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r320 = body.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(113, 87).addBox(-0.0357F, -1.0656F, -1.5744F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4157F, 1.4999F, 0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r321 = body.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(60, 122).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.4002F, 0.0533F, -0.2752F));

		PartDefinition cube_r322 = body.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(115, 2).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.2789F, 0.2468F, -0.791F));

		PartDefinition cube_r323 = body.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(105, 40).mirror().addBox(-5.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.1164F, 0.3523F, -1.3287F));

		PartDefinition cube_r324 = body.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(103, 18).mirror().addBox(-5.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.1336F, 0.42F, -1.3748F));

		PartDefinition cube_r325 = body.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(109, 103).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.3293F, 0.2966F, -0.8301F));

		PartDefinition cube_r326 = body.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(122, 33).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.4671F, 0.073F, -0.3236F));

		PartDefinition cube_r327 = body.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(122, 33).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.4671F, -0.073F, 0.3236F));

		PartDefinition cube_r328 = body.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(109, 103).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.3293F, -0.2966F, 0.8301F));

		PartDefinition cube_r329 = body.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(103, 18).addBox(2.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.1336F, -0.42F, 1.3748F));

		PartDefinition cube_r330 = body.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(105, 40).addBox(2.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.1164F, -0.3523F, 1.3287F));

		PartDefinition cube_r331 = body.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(115, 2).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.2789F, -0.2468F, 0.791F));

		PartDefinition cube_r332 = body.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(60, 122).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.4002F, -0.0533F, 0.2752F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.1157F, 3.8999F, -0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r333 = body2.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(30, 122).mirror().addBox(-3.2026F, -1.8494F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.1294F, 0.4209F, -1.3937F));

		PartDefinition cube_r334 = body2.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(55, 122).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.4659F, 0.0768F, -0.3409F));

		PartDefinition cube_r335 = body2.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(114, 40).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.3263F, 0.2994F, -0.8481F));

		PartDefinition cube_r336 = body2.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(114, 40).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.3263F, -0.2994F, 0.8481F));

		PartDefinition cube_r337 = body2.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(55, 122).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.4659F, -0.0768F, 0.3409F));

		PartDefinition cube_r338 = body2.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(30, 122).addBox(2.2026F, -1.8494F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.1294F, -0.4209F, 1.3937F));

		PartDefinition cube_r339 = body2.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(100, 121).addBox(-0.0357F, -1.0924F, -0.7182F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0024F, -0.2539F, 1.7496F, -0.0523F, 0.0012F, -0.0018F));

		PartDefinition cube_r340 = body2.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(27, 95).addBox(-0.5357F, 0.0076F, 0.0318F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.0872F, 0.0012F, -0.0018F));

		PartDefinition body3 = body2.addOrReplaceChild("body3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.2457F, 2.9524F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r341 = body3.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(16, 82).addBox(-0.0357F, -1.0924F, 0.0318F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(85, 101).addBox(-0.5357F, 0.0076F, 0.0318F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.0872F, 0.0012F, -0.0018F));

		PartDefinition cube_r342 = body3.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(74, 40).addBox(-1.5F, -1.5F, -1.7F, 3.0F, 2.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.0332F, 6.3336F, 0.1383F, 0.4364F, 0.0014F, -0.0017F));

		PartDefinition cube_r343 = body3.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(98, 42).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.1076F, 0.4128F, 0.5392F, 0.1027F, -0.4224F));

		PartDefinition cube_r344 = body3.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(83, 59).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.1076F, 0.4128F, 0.3807F, 0.3572F, -0.9187F));

		PartDefinition cube_r345 = body3.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(121, 78).mirror().addBox(-1.8322F, -0.5004F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0326F, 2.4128F, 0.2611F, 0.1727F, -1.1082F));

		PartDefinition cube_r346 = body3.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(122, 25).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0326F, 2.4128F, 0.3485F, -0.0025F, -0.59F));

		PartDefinition cube_r347 = body3.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(122, 25).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0326F, 2.4128F, 0.3485F, 0.0025F, 0.59F));

		PartDefinition cube_r348 = body3.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(121, 78).addBox(0.8322F, -0.5004F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0326F, 2.4128F, 0.2611F, -0.1727F, 1.1082F));

		PartDefinition cube_r349 = body3.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(83, 59).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.1076F, 0.4128F, 0.3807F, -0.3572F, 0.9187F));

		PartDefinition cube_r350 = body3.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(98, 42).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.1076F, 0.4128F, 0.5392F, -0.1027F, 0.4224F));

		PartDefinition body1 = body3.addOrReplaceChild("body1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.0819F, 2.0442F, -0.0407F, 0.0F, 0.0F));

		PartDefinition cube_r351 = body1.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(42, 115).addBox(0.0F, 0.5F, -1.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(37, 112).addBox(0.003F, 0.0F, -1.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0387F, -0.7141F, 5.0089F, 0.9512F, 0.0F, 0.0F));

		PartDefinition cube_r352 = body1.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(53, 100).addBox(0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0387F, -1.0231F, 4.0579F, -0.3142F, 0.0F, 0.0F));

		PartDefinition cube_r353 = body1.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(81, 87).addBox(0.0009F, -1.124F, -3.5734F, 0.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0366F, 0.0548F, 3.5255F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r354 = body1.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(122, 27).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2996F, 2.3858F, 0.2508F, 0.1423F, -0.5969F));

		PartDefinition cube_r355 = body1.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(122, 29).mirror().addBox(-0.9711F, 0.103F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.3996F, 4.3858F, 0.1885F, 0.0943F, -0.5834F));

		PartDefinition cube_r356 = body1.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(122, 29).addBox(-0.0289F, 0.103F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.3996F, 4.3858F, 0.1885F, -0.0943F, 0.5834F));

		PartDefinition cube_r357 = body1.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(122, 27).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2996F, 2.3858F, 0.2508F, -0.1423F, 0.5969F));

		PartDefinition cube_r358 = body1.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(74, 32).addBox(-0.5357F, -0.1F, -3.4F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0723F, 3.3588F, -0.0349F, 0.0F, 0.0F));

		PartDefinition tail1 = body1.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(49, 72).addBox(-0.5357F, -0.5778F, -0.0329F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.6441F, 5.9475F, 0.1196F, 0.0F, 0.0F));

		PartDefinition leftleg1 = body1.addOrReplaceChild("leftleg1", CubeListBuilder.create().texOffs(43, 99).addBox(-0.2279F, -0.2807F, -0.4086F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(2.2295F, 0.8254F, 3.8895F, -0.1853F, 0.0608F, -0.1137F));

		PartDefinition cube_r359 = leftleg1.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(89, 44).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2721F, 9.7892F, 2.4038F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r360 = leftleg1.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(37, 115).addBox(-0.5F, 0.8F, 2.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.2721F, 7.194F, 1.0519F, -0.7418F, 0.0F, 0.0F));

		PartDefinition cube_r361 = leftleg1.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(110, 10).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.014F)), PartPose.offsetAndRotation(0.2721F, 7.6714F, 0.2579F, 0.4974F, 0.0F, 0.0F));

		PartDefinition cube_r362 = leftleg1.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(113, 91).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.2721F, 5.8239F, -0.1857F, 0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r363 = leftleg1.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(112, 18).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2721F, 3.8403F, -0.3992F, 0.1047F, 0.0F, 0.0F));

		PartDefinition leftleg2 = leftleg1.addOrReplaceChild("leftleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4583F, 10.6072F, 3.3324F, 1.0924F, 0.0609F, 0.2316F));

		PartDefinition cube_r364 = leftleg2.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(24, 72).addBox(-1.15F, -2.0F, -0.5F, 1.0F, 21.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(19, 72).addBox(-0.05F, -2.0F, -0.5F, 1.0F, 21.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0191F, 1.5921F, -0.1464F, 3.0543F, 0.0F, 3.1416F));

		PartDefinition leftfoot = leftleg2.addOrReplaceChild("leftfoot", CubeListBuilder.create().texOffs(0, 61).addBox(-1.0F, -0.5F, -9.0F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5027F, 20.9746F, 1.6976F, -0.3835F, -0.1307F, 0.0455F));

		PartDefinition leftlegwing2 = leftleg2.addOrReplaceChild("leftlegwing2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4691F, 0.0921F, 0.4536F, -0.0141F, 0.0F, 0.0F));

		PartDefinition leftlegwing1 = leftleg1.addOrReplaceChild("leftlegwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5279F, -0.2807F, 1.0914F, 0.1367F, 0.0F, 0.0F));

		PartDefinition rightleg1 = body1.addOrReplaceChild("rightleg1", CubeListBuilder.create().texOffs(48, 100).addBox(-0.7721F, -0.2807F, -0.4086F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-2.301F, 0.8254F, 3.8895F, -0.578F, -0.0608F, 0.1137F));

		PartDefinition cube_r365 = rightleg1.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(115, 12).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2721F, 9.7892F, 2.4038F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r366 = rightleg1.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(115, 42).addBox(-0.5F, 0.8F, 2.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.2721F, 7.194F, 1.0519F, -0.7418F, 0.0F, 0.0F));

		PartDefinition cube_r367 = rightleg1.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(7, 111).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.014F)), PartPose.offsetAndRotation(-0.2721F, 7.6714F, 0.2579F, 0.4974F, 0.0F, 0.0F));

		PartDefinition cube_r368 = rightleg1.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(114, 98).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-0.2721F, 5.8239F, -0.1857F, 0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r369 = rightleg1.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(22, 112).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2721F, 3.8403F, -0.3992F, 0.1047F, 0.0F, 0.0F));

		PartDefinition rightleg2 = rightleg1.addOrReplaceChild("rightleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4583F, 10.6072F, 3.3324F, 1.0924F, -0.0609F, -0.2316F));

		PartDefinition cube_r370 = rightleg2.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(34, 72).addBox(0.15F, -2.0F, -0.5F, 1.0F, 21.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(29, 72).addBox(-0.95F, -2.0F, -0.5F, 1.0F, 21.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0191F, 1.5921F, -0.1464F, 3.0543F, 0.0F, -3.1416F));

		PartDefinition rightfoot = rightleg2.addOrReplaceChild("rightfoot", CubeListBuilder.create().texOffs(25, 61).addBox(-2.0F, -0.5F, -9.0F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5027F, 20.9746F, 1.6976F, 0.0092F, 0.1307F, -0.0455F));

		PartDefinition rightlegwing2 = rightleg2.addOrReplaceChild("rightlegwing2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4691F, 0.0921F, 0.4536F, -0.0141F, 0.0F, 0.0F));

		PartDefinition rightlegwing1 = rightleg1.addOrReplaceChild("rightlegwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5279F, -0.2807F, 1.0914F, 0.1367F, 0.0F, 0.0F));

		PartDefinition bone2 = body1.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.4F, -0.0436F, 3.2607F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r371 = bone2.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(25, 122).addBox(-0.5F, -0.1071F, -0.4354F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, 0.217F, 2.1186F, -2.9234F, 0.0F, 0.0F));

		PartDefinition cube_r372 = bone2.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(122, 22).addBox(-0.5F, -0.6714F, -0.132F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.217F, 2.1186F, 2.6616F, 0.0F, 0.0F));

		PartDefinition cube_r373 = bone2.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(80, 119).addBox(-0.5F, -1.0298F, -0.8249F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, 2.5307F, 0.0F, 0.0F));

		PartDefinition cube_r374 = bone2.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(65, 119).addBox(-0.5F, -0.475F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-1.0691F, 1.8976F, 2.0865F, -2.4348F, -0.3222F, 0.4341F));

		PartDefinition cube_r375 = bone2.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(28, 104).addBox(-0.8952F, -0.5051F, -0.0296F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.025F, 1.1003F, 1.3661F, -1.2567F, -0.3222F, 0.4341F));

		PartDefinition cube_r376 = bone2.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(115, 113).addBox(-0.8952F, -1.5986F, -0.7405F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F)), PartPose.offsetAndRotation(0.025F, 1.1003F, 1.3661F, -2.7403F, -0.3222F, 0.4341F));

		PartDefinition cube_r377 = bone2.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(21, 104).addBox(-0.8952F, -0.5233F, -1.9233F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.025F, 1.1003F, 1.3661F, 2.6703F, -0.3222F, 0.4341F));

		PartDefinition cube_r378 = bone2.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(115, 54).addBox(-0.8952F, -0.3689F, -0.896F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.025F, 1.1003F, 1.3661F, 2.4608F, -0.3222F, 0.4341F));

		PartDefinition cube_r379 = bone2.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(110, 113).addBox(-0.9886F, -0.7921F, -1.2523F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.5F, 0.6253F, 0.3661F, 2.1233F, -0.1932F, 0.2455F));

		PartDefinition cube_r380 = bone2.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(60, 119).addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r381 = bone2.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(115, 51).addBox(-0.5F, -0.5728F, -0.7496F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.1672F, 4.429F, -1.1353F, 2.0501F, 0.3884F, -0.0179F));

		PartDefinition cube_r382 = bone2.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(10, 116).addBox(-0.5F, -0.8173F, 0.045F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.1672F, 4.429F, -1.1353F, -2.8804F, 0.3884F, -0.0179F));

		PartDefinition cube_r383 = bone2.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(102, 97).addBox(-0.5F, -0.4202F, -0.7769F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.1672F, 4.429F, -1.1353F, -2.4615F, 0.3884F, -0.0179F));

		PartDefinition cube_r384 = bone2.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(90, 59).addBox(-0.5F, -0.7544F, -2.577F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.1672F, 4.429F, -1.1353F, -1.9379F, 0.3884F, -0.0179F));

		PartDefinition cube_r385 = bone2.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(14, 104).addBox(-0.8804F, -0.7235F, 0.0139F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.1686F, 1.3632F, 0.5289F, -1.3325F, -0.1932F, 0.5073F));

		PartDefinition cube_r386 = bone2.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(102, 79).addBox(-0.8804F, -0.2452F, 0.0039F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.1686F, 1.3632F, 0.5289F, -1.507F, -0.1932F, 0.5073F));

		PartDefinition cube_r387 = bone2.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(55, 119).addBox(-0.9F, -0.425F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)), PartPose.offsetAndRotation(0.4244F, 1.024F, -0.2161F, -0.4741F, -0.0304F, -0.0149F));

		PartDefinition cube_r388 = bone2.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(119, 36).addBox(-0.9F, -0.5F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.4244F, 1.024F, -0.2161F, -0.9977F, -0.0304F, -0.0149F));

		PartDefinition cube_r389 = bone2.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(115, 48).addBox(-0.9886F, 0.3024F, -0.1762F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.5F, 0.6253F, 0.3661F, -0.8525F, -0.1932F, 0.2455F));

		PartDefinition cube_r390 = bone2.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(113, 105).addBox(-0.5F, -2.0F, -0.175F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.2804F, 1.0541F, -3.083F, 1.1566F, -0.2569F, -0.0451F));

		PartDefinition cube_r391 = bone2.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(30, 119).addBox(-0.7327F, -0.0139F, -2.5783F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -0.071F, -0.8955F, 0.1097F, -0.2133F, -0.0461F));

		PartDefinition cube_r392 = bone2.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(0, 104).addBox(-0.5F, -0.3003F, -1.2895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.1833F, -0.0873F, 0.0F));

		PartDefinition cube_r393 = bone2.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(92, 103).addBox(-0.5F, -0.1011F, -1.8581F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -0.071F, -0.8955F, 0.1579F, -0.0854F, -0.0182F));

		PartDefinition cube_r394 = bone2.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(25, 119).addBox(-0.5F, -0.9328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, 0.699F, -0.0956F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r395 = bone2.addOrReplaceChild("cube_r395", CubeListBuilder.create().texOffs(20, 119).addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r396 = bone2.addOrReplaceChild("cube_r396", CubeListBuilder.create().texOffs(60, 103).addBox(-0.9886F, -0.1148F, -0.4722F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.5F, 0.6253F, 0.3661F, 0.1162F, -0.1932F, 0.2455F));

		PartDefinition bone4 = body1.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.4715F, -0.0436F, 3.2607F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r397 = bone4.addOrReplaceChild("cube_r397", CubeListBuilder.create().texOffs(25, 122).mirror().addBox(-0.5F, -0.1071F, -0.4354F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.217F, 2.1186F, -2.9234F, 0.0F, 0.0F));

		PartDefinition cube_r398 = bone4.addOrReplaceChild("cube_r398", CubeListBuilder.create().texOffs(122, 22).mirror().addBox(-0.5F, -0.6714F, -0.132F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.217F, 2.1186F, 2.6616F, 0.0F, 0.0F));

		PartDefinition cube_r399 = bone4.addOrReplaceChild("cube_r399", CubeListBuilder.create().texOffs(80, 119).mirror().addBox(-0.5F, -1.0298F, -0.8249F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, 2.5307F, 0.0F, 0.0F));

		PartDefinition cube_r400 = bone4.addOrReplaceChild("cube_r400", CubeListBuilder.create().texOffs(65, 119).mirror().addBox(-0.5F, -0.475F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(1.0691F, 1.8976F, 2.0865F, -2.4348F, 0.3222F, -0.4341F));

		PartDefinition cube_r401 = bone4.addOrReplaceChild("cube_r401", CubeListBuilder.create().texOffs(28, 104).mirror().addBox(-0.1048F, -0.5051F, -0.0296F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1003F, 1.3661F, -1.2567F, 0.3222F, -0.4341F));

		PartDefinition cube_r402 = bone4.addOrReplaceChild("cube_r402", CubeListBuilder.create().texOffs(115, 113).mirror().addBox(-0.1048F, -1.5986F, -0.7405F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1003F, 1.3661F, -2.7403F, 0.3222F, -0.4341F));

		PartDefinition cube_r403 = bone4.addOrReplaceChild("cube_r403", CubeListBuilder.create().texOffs(21, 104).mirror().addBox(-0.1048F, -0.5233F, -1.9233F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1003F, 1.3661F, 2.6703F, 0.3222F, -0.4341F));

		PartDefinition cube_r404 = bone4.addOrReplaceChild("cube_r404", CubeListBuilder.create().texOffs(115, 54).mirror().addBox(-0.1048F, -0.3689F, -0.896F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1003F, 1.3661F, 2.4608F, 0.3222F, -0.4341F));

		PartDefinition cube_r405 = bone4.addOrReplaceChild("cube_r405", CubeListBuilder.create().texOffs(110, 113).mirror().addBox(-0.0114F, -0.7921F, -1.2523F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6253F, 0.3661F, 2.1233F, 0.1932F, -0.2455F));

		PartDefinition cube_r406 = bone4.addOrReplaceChild("cube_r406", CubeListBuilder.create().texOffs(60, 119).mirror().addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r407 = bone4.addOrReplaceChild("cube_r407", CubeListBuilder.create().texOffs(115, 51).mirror().addBox(-0.5F, -0.5728F, -0.7496F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 4.429F, -1.1353F, 2.0501F, -0.3884F, 0.0179F));

		PartDefinition cube_r408 = bone4.addOrReplaceChild("cube_r408", CubeListBuilder.create().texOffs(10, 116).mirror().addBox(-0.5F, -0.8173F, 0.045F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 4.429F, -1.1353F, -2.8804F, -0.3884F, 0.0179F));

		PartDefinition cube_r409 = bone4.addOrReplaceChild("cube_r409", CubeListBuilder.create().texOffs(102, 97).mirror().addBox(-0.5F, -0.4202F, -0.7769F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 4.429F, -1.1353F, -2.4615F, -0.3884F, 0.0179F));

		PartDefinition cube_r410 = bone4.addOrReplaceChild("cube_r410", CubeListBuilder.create().texOffs(90, 59).mirror().addBox(-0.5F, -0.7544F, -2.577F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 4.429F, -1.1353F, -1.9379F, -0.3884F, 0.0179F));

		PartDefinition cube_r411 = bone4.addOrReplaceChild("cube_r411", CubeListBuilder.create().texOffs(14, 104).mirror().addBox(-0.1196F, -0.7235F, 0.0139F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.1686F, 1.3632F, 0.5289F, -1.3325F, 0.1932F, -0.5073F));

		PartDefinition cube_r412 = bone4.addOrReplaceChild("cube_r412", CubeListBuilder.create().texOffs(102, 79).mirror().addBox(-0.1196F, -0.2452F, 0.0039F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.1686F, 1.3632F, 0.5289F, -1.507F, 0.1932F, -0.5073F));

		PartDefinition cube_r413 = bone4.addOrReplaceChild("cube_r413", CubeListBuilder.create().texOffs(55, 119).mirror().addBox(-0.1F, -0.425F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)).mirror(false), PartPose.offsetAndRotation(-0.4244F, 1.024F, -0.2161F, -0.4741F, 0.0304F, 0.0149F));

		PartDefinition cube_r414 = bone4.addOrReplaceChild("cube_r414", CubeListBuilder.create().texOffs(119, 36).mirror().addBox(-0.1F, -0.5F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.4244F, 1.024F, -0.2161F, -0.9977F, 0.0304F, 0.0149F));

		PartDefinition cube_r415 = bone4.addOrReplaceChild("cube_r415", CubeListBuilder.create().texOffs(115, 48).mirror().addBox(-0.0114F, 0.3024F, -0.1762F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6253F, 0.3661F, -0.8525F, 0.1932F, -0.2455F));

		PartDefinition cube_r416 = bone4.addOrReplaceChild("cube_r416", CubeListBuilder.create().texOffs(113, 105).mirror().addBox(-0.5F, -2.0F, -0.175F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.2804F, 1.0541F, -3.083F, 1.1566F, 0.2569F, 0.0451F));

		PartDefinition cube_r417 = bone4.addOrReplaceChild("cube_r417", CubeListBuilder.create().texOffs(30, 119).mirror().addBox(-0.2673F, -0.0139F, -2.5783F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.071F, -0.8955F, 0.1097F, 0.2133F, 0.0461F));

		PartDefinition cube_r418 = bone4.addOrReplaceChild("cube_r418", CubeListBuilder.create().texOffs(0, 104).mirror().addBox(-0.5F, -0.3003F, -1.2895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.1833F, 0.0873F, 0.0F));

		PartDefinition cube_r419 = bone4.addOrReplaceChild("cube_r419", CubeListBuilder.create().texOffs(92, 103).mirror().addBox(-0.5F, -0.1011F, -1.8581F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.071F, -0.8955F, 0.1579F, 0.0854F, 0.0182F));

		PartDefinition cube_r420 = bone4.addOrReplaceChild("cube_r420", CubeListBuilder.create().texOffs(25, 119).mirror().addBox(-0.5F, -0.9328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.699F, -0.0956F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r421 = bone4.addOrReplaceChild("cube_r421", CubeListBuilder.create().texOffs(20, 119).mirror().addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r422 = bone4.addOrReplaceChild("cube_r422", CubeListBuilder.create().texOffs(60, 103).mirror().addBox(-0.0114F, -0.1148F, -0.4722F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6253F, 0.3661F, 0.1162F, 0.1932F, -0.2455F));

		PartDefinition bone = chest1.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(1.7781F, 1.1854F, 0.0062F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r423 = bone.addOrReplaceChild("cube_r423", CubeListBuilder.create().texOffs(82, 81).addBox(-0.1F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0987F, 3.7103F, -0.2631F, 2.3056F, -0.1362F, 0.4506F));

		PartDefinition cube_r424 = bone.addOrReplaceChild("cube_r424", CubeListBuilder.create().texOffs(18, 95).addBox(-0.5898F, -0.0749F, -0.9806F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.3908F, -0.4928F, -0.3403F, 0.3259F, 0.0876F, -0.4404F));

		PartDefinition cube_r425 = bone.addOrReplaceChild("cube_r425", CubeListBuilder.create().texOffs(48, 95).addBox(-0.5F, 0.5F, -0.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-0.1101F, -1.6666F, 1.7807F, 0.1005F, 0.0851F, -0.4847F));

		PartDefinition cube_r426 = bone.addOrReplaceChild("cube_r426", CubeListBuilder.create().texOffs(67, 104).addBox(-0.5F, 0.4F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(-0.0406F, -1.2335F, 0.1353F, 0.2751F, 0.0851F, -0.4847F));

		PartDefinition cube_r427 = bone.addOrReplaceChild("cube_r427", CubeListBuilder.create().texOffs(102, 101).addBox(-0.5768F, -0.3534F, 0.5223F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(0.3908F, -0.4928F, -0.3403F, 0.1878F, 0.0851F, -0.4847F));

		PartDefinition cube_r428 = bone.addOrReplaceChild("cube_r428", CubeListBuilder.create().texOffs(35, 104).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(1.3987F, 2.4689F, -1.8713F, 0.8501F, 0.1714F, -0.4248F));

		PartDefinition cube_r429 = bone.addOrReplaceChild("cube_r429", CubeListBuilder.create().texOffs(65, 116).addBox(-0.5F, 0.1F, -0.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(1.258F, 2.4098F, -2.4714F, 2.5692F, 0.1714F, -0.4248F));

		PartDefinition cube_r430 = bone.addOrReplaceChild("cube_r430", CubeListBuilder.create().texOffs(112, 30).addBox(-0.5F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.8546F, 1.4288F, -2.2592F, -3.0158F, 0.1714F, -0.4248F));

		PartDefinition cube_r431 = bone.addOrReplaceChild("cube_r431", CubeListBuilder.create().texOffs(102, 83).addBox(-0.5F, -0.775F, -1.325F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(0.3219F, 0.2775F, -2.3222F, -2.7104F, 0.1714F, -0.4248F));

		PartDefinition cube_r432 = bone.addOrReplaceChild("cube_r432", CubeListBuilder.create().texOffs(99, 74).addBox(-0.5F, -1.05F, -0.3F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.3851F, 0.2797F, -1.9947F, -1.0087F, 0.1714F, -0.4248F));

		PartDefinition bone3 = chest1.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.8496F, 1.1854F, 0.0062F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r433 = bone3.addOrReplaceChild("cube_r433", CubeListBuilder.create().texOffs(82, 81).mirror().addBox(-0.9F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0987F, 3.7103F, -0.2631F, 2.3056F, 0.1362F, -0.4506F));

		PartDefinition cube_r434 = bone3.addOrReplaceChild("cube_r434", CubeListBuilder.create().texOffs(18, 95).mirror().addBox(-0.4102F, -0.0749F, -0.9806F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.3908F, -0.4928F, -0.3403F, 0.3259F, -0.0876F, 0.4404F));

		PartDefinition cube_r435 = bone3.addOrReplaceChild("cube_r435", CubeListBuilder.create().texOffs(48, 95).mirror().addBox(-0.5F, 0.5F, -0.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(0.1101F, -1.6666F, 1.7807F, 0.1005F, -0.0851F, 0.4847F));

		PartDefinition cube_r436 = bone3.addOrReplaceChild("cube_r436", CubeListBuilder.create().texOffs(67, 104).mirror().addBox(-0.5F, 0.4F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)).mirror(false), PartPose.offsetAndRotation(0.0406F, -1.2335F, 0.1353F, 0.2751F, -0.0851F, 0.4847F));

		PartDefinition cube_r437 = bone3.addOrReplaceChild("cube_r437", CubeListBuilder.create().texOffs(102, 101).mirror().addBox(-0.4232F, -0.3534F, 0.5223F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)).mirror(false), PartPose.offsetAndRotation(-0.3908F, -0.4928F, -0.3403F, 0.1878F, -0.0851F, 0.4847F));

		PartDefinition cube_r438 = bone3.addOrReplaceChild("cube_r438", CubeListBuilder.create().texOffs(35, 104).mirror().addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(-1.3987F, 2.4689F, -1.8713F, 0.8501F, -0.1714F, 0.4248F));

		PartDefinition cube_r439 = bone3.addOrReplaceChild("cube_r439", CubeListBuilder.create().texOffs(65, 116).mirror().addBox(-0.5F, 0.1F, -0.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-1.258F, 2.4098F, -2.4714F, 2.5692F, -0.1714F, 0.4248F));

		PartDefinition cube_r440 = bone3.addOrReplaceChild("cube_r440", CubeListBuilder.create().texOffs(112, 30).mirror().addBox(-0.5F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.8546F, 1.4288F, -2.2592F, -3.0158F, -0.1714F, 0.4248F));

		PartDefinition cube_r441 = bone3.addOrReplaceChild("cube_r441", CubeListBuilder.create().texOffs(102, 83).mirror().addBox(-0.5F, -0.775F, -1.325F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(-0.3219F, 0.2775F, -2.3222F, -2.7104F, -0.1714F, 0.4248F));

		PartDefinition cube_r442 = bone3.addOrReplaceChild("cube_r442", CubeListBuilder.create().texOffs(99, 74).mirror().addBox(-0.5F, -1.05F, -0.3F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.3851F, 0.2797F, -1.9947F, -1.0087F, -0.1714F, 0.4248F));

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