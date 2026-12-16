package fossils.fossils.client.blockentity.model.caupedactylus;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class CaupedactylusFossilModel extends SkullModelBase {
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
	private final ModelPart bone3;
	private final ModelPart bone;
	private final ModelPart bone4;

	public CaupedactylusFossilModel(ModelPart root) {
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
		this.bone3 = this.body1.getChild("bone3");
		this.bone = this.chest1.getChild("bone");
		this.bone4 = this.chest1.getChild("bone4");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition fossil = partdefinition.addOrReplaceChild("fossil", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition root = fossil.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -26.054F, 0.9051F, 0.2618F, 0.0F, 0.0F));

		PartDefinition chest1 = root.addOrReplaceChild("chest1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0357F, -2.1945F, -3.893F, -0.8971F, 0.0F, 0.0F));

		PartDefinition cube_r1 = chest1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(94, 106).addBox(-0.9653F, -2.9561F, -0.3946F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, 1.309F, 0.0F, 0.0F));

		PartDefinition cube_r2 = chest1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(112, 102).addBox(-0.9653F, -2.346F, -1.9402F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, 0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r3 = chest1.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(112, 99).addBox(-0.9653F, 0.4808F, -2.1438F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, -0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r4 = chest1.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(89, 106).addBox(-0.5F, -1.8F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.0357F, 7.0127F, 3.7666F, -1.8239F, 0.0F, 0.0F));

		PartDefinition cube_r5 = chest1.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(112, 96).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.0357F, 7.4133F, 5.3156F, -1.693F, 0.0F, 0.0F));

		PartDefinition cube_r6 = chest1.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(18, 92).addBox(-0.9653F, -1.7204F, -0.9137F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, -1.8675F, 0.0F, 0.0F));

		PartDefinition cube_r7 = chest1.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(84, 106).addBox(-0.9653F, -0.772F, -1.7458F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r8 = chest1.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(106, 10).mirror().addBox(-4.2026F, -1.8495F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.1137F, 0.37F, -1.5042F));

		PartDefinition cube_r9 = chest1.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(38, 86).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.286F, 0.2633F, -0.9637F));

		PartDefinition cube_r10 = chest1.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(99, 12).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.4144F, 0.0642F, -0.4489F));

		PartDefinition cube_r11 = chest1.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(48, 99).mirror().addBox(-0.4155F, -0.711F, -1.5398F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.501F, 5.7206F, 2.5718F, -0.4188F, -0.2805F, 0.1226F));

		PartDefinition cube_r12 = chest1.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(68, 112).mirror().addBox(-0.397F, -1.1983F, -0.3508F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.501F, 5.7206F, 2.5718F, 0.1155F, -0.3991F, -1.134F));

		PartDefinition cube_r13 = chest1.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(73, 112).mirror().addBox(-0.3842F, -0.4208F, -1.1798F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.501F, 5.7206F, 2.5718F, -0.8437F, -0.5654F, -1.224F));

		PartDefinition cube_r14 = chest1.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(55, 99).mirror().addBox(-1.2843F, -0.4511F, 0.293F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false)
				.texOffs(99, 55).mirror().addBox(-1.2843F, -0.4511F, 1.593F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.501F, 5.7206F, 2.5718F, -0.2826F, 0.1758F, 0.5422F));

		PartDefinition cube_r15 = chest1.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(99, 55).addBox(0.2843F, -0.4511F, 1.593F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F))
				.texOffs(55, 99).addBox(0.2843F, -0.4511F, 0.293F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, -0.2826F, -0.1758F, -0.5422F));

		PartDefinition cube_r16 = chest1.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(79, 9).addBox(-1.4653F, -0.6898F, 0.293F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, -0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r17 = chest1.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(73, 112).addBox(-0.6158F, -0.4208F, -1.1798F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, -0.8437F, 0.5654F, 1.224F));

		PartDefinition cube_r18 = chest1.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(68, 112).addBox(-0.603F, -1.1983F, -0.3508F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, 0.1155F, 0.3991F, 1.134F));

		PartDefinition cube_r19 = chest1.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(48, 99).addBox(-0.5845F, -0.711F, -1.5398F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, -0.4188F, 0.2805F, -0.1226F));

		PartDefinition cube_r20 = chest1.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(14, 95).addBox(-0.0357F, -0.9F, -1.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1684F, 1.8969F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r21 = chest1.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(99, 12).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.4144F, -0.0642F, 0.4489F));

		PartDefinition cube_r22 = chest1.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(38, 86).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.286F, -0.2633F, 0.9637F));

		PartDefinition cube_r23 = chest1.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(106, 10).addBox(2.2026F, -1.8495F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.1137F, -0.37F, 1.5042F));

		PartDefinition cube_r24 = chest1.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(97, 51).addBox(-0.5357F, -0.3123F, 0.6852F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.4212F, -0.7096F, 0.1047F, 0.0F, 0.0F));

		PartDefinition neck1 = chest1.addOrReplaceChild("neck1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.4982F, -0.0053F, 0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r25 = neck1.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(47, 57).addBox(-0.0357F, -1.1317F, 0.0483F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4136F, -0.9511F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r26 = neck1.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(114, 93).addBox(-0.5357F, -0.9F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4445F, -0.5867F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck5 = neck1.addOrReplaceChild("neck5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.4445F, -0.9867F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r27 = neck5.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(104, 90).addBox(-0.0357F, -0.7F, 0.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.777F, -2.4366F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r28 = neck5.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(18, 87).addBox(-0.5357F, -0.9F, -3.3F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.4F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck = neck5.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1858F, -2.7405F, 0.3142F, 0.0F, 0.0F));

		PartDefinition cube_r29 = neck.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(87, 68).addBox(-0.5357F, -0.8259F, -3.0016F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1044F, -0.0591F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r30 = neck.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(46, 103).addBox(-0.0357F, -0.9F, -0.9F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.3475F, -1.2722F, -0.1571F, 0.0F, 0.0F));

		PartDefinition neck2 = neck.addOrReplaceChild("neck2", CubeListBuilder.create().texOffs(88, 50).addBox(-0.5357F, -0.8178F, -2.9187F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.6562F, -3.0807F, -0.0763F, 0.0F, 0.0F));

		PartDefinition cube_r31 = neck2.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(103, 71).addBox(0.0F, -0.3F, -0.6F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -1.3696F, -1.6769F, 0.1658F, 0.0F, 0.0F));

		PartDefinition neck3 = neck2.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.3553F, -2.8395F, 0.4143F, 0.0F, 0.0F));

		PartDefinition cube_r32 = neck3.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(105, 24).addBox(0.0F, -1.1F, -0.8F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -0.2966F, -1.3168F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r33 = neck3.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(72, 87).addBox(-0.5357F, -0.3F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -0.198F, -0.4517F, -0.0873F, 0.0F, 0.0F));

		PartDefinition neck4 = neck3.addOrReplaceChild("neck4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.2568F, -2.9845F, -0.1833F, 0.0F, 0.0F));

		PartDefinition cube_r34 = neck4.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(56, 103).addBox(0.0F, -0.5F, -1.6F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -1.7486F, -0.6445F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r35 = neck4.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(96, 74).addBox(-0.5357F, -0.3F, -7.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.0F, -0.2033F, 5.5443F, -0.0873F, 0.0F, 0.0F));

		PartDefinition head = neck4.addOrReplaceChild("head", CubeListBuilder.create().texOffs(11, 77).addBox(-0.5357F, -3.9384F, 1.4196F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.159F)), PartPose.offsetAndRotation(0.0F, -0.9501F, -1.7083F, 1.0734F, 0.0F, 0.0F));

		PartDefinition cube_r36 = head.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(97, 47).addBox(-1.0F, -0.8763F, -0.6276F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.0357F, -0.0832F, -1.682F, -1.1519F, 0.0F, 0.0F));

		PartDefinition cube_r37 = head.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(97, 43).addBox(-1.0F, -1.6772F, -0.5127F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.0357F, -0.0832F, -1.682F, -1.4137F, 0.0F, 0.0F));

		PartDefinition cube_r38 = head.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(104, 0).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.0357F, 0.6015F, 0.4144F, 2.234F, 0.0F, 0.0F));

		PartDefinition cube_r39 = head.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(103, 68).addBox(-1.0F, -0.5F, -0.6F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, 0.1335F, -0.2109F, -3.0892F, 0.0F, 0.0F));

		PartDefinition cube_r40 = head.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(88, 40).addBox(-1.0F, 1.375F, -2.1F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.0357F, 1.7395F, -0.5762F, -2.9583F, 0.0F, 0.0F));

		PartDefinition cube_r41 = head.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(85, 86).addBox(-1.0F, -0.825F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.0357F, -1.5482F, -0.5614F, 0.6894F, 0.0F, 0.0F));

		PartDefinition cube_r42 = head.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(88, 91).addBox(-1.0F, -1.575F, 0.1F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.0357F, -0.0056F, -1.8364F, 0.3403F, 0.0F, 0.0F));

		PartDefinition cube_r43 = head.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(38, 88).addBox(-1.0F, 0.3F, -0.3F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.0357F, -2.8282F, 2.78F, -1.3614F, 0.0F, 0.0F));

		PartDefinition cube_r44 = head.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(29, 86).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.0357F, -4.003F, 2.5701F, 0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r45 = head.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(85, 81).addBox(-1.0F, -1.9522F, -2.46F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.006F))
				.texOffs(76, 81).addBox(-1.0F, -1.2272F, -2.16F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -2.1815F, 1.7308F, -0.6632F, 0.0F, 0.0F));

		PartDefinition cube_r46 = head.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(15, 40).addBox(-0.5F, -0.2F, -7.8F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(-0.0357F, -5.1125F, -9.6085F, -0.528F, 0.0F, 0.0F));

		PartDefinition cube_r47 = head.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(47, 76).addBox(-0.5F, 0.0929F, -9.239F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(-0.0357F, -0.063F, -2.2264F, -0.6327F, 0.0F, 0.0F));

		PartDefinition cube_r48 = head.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(39, 102).addBox(-0.5F, -0.5F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(-0.0357F, -0.4534F, -2.9245F, 0.0829F, 0.0F, 0.0F));

		PartDefinition cube_r49 = head.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(51, 55).addBox(-0.5F, -0.4856F, -5.7997F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.253F)), PartPose.offsetAndRotation(-0.0357F, -0.063F, -2.2264F, -0.528F, 0.0F, 0.0F));

		PartDefinition cube_r50 = head.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(43, 94).addBox(-0.5F, -3.0F, -1.1F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.256F)), PartPose.offsetAndRotation(-0.0357F, -1.3098F, -4.393F, -1.8806F, 0.0F, 0.0F));

		PartDefinition cube_r51 = head.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(114, 108).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(-0.0357F, -1.3098F, -4.393F, -1.4443F, 0.0F, 0.0F));

		PartDefinition cube_r52 = head.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(79, 105).addBox(-0.5F, -6.1339F, -0.488F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(-0.0357F, -12.6138F, -17.5046F, 1.9111F, 0.0F, 0.0F));

		PartDefinition cube_r53 = head.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(103, 63).addBox(-0.5F, -1.5F, 0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -10.9408F, -20.7672F, 2.0857F, 0.0F, 0.0F));

		PartDefinition cube_r54 = head.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(68, 42).addBox(-0.5F, -5.825F, -2.85F, 1.0F, 6.0F, 3.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(-0.0357F, -0.3675F, 4.7247F, -0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r55 = head.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(88, 19).addBox(-0.5F, -0.425F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, -0.3261F, 5.1499F, -1.309F, 0.0F, 0.0F));

		PartDefinition cube_r56 = head.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(87, 78).addBox(-1.952F, 0.1508F, 1.3116F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.9163F, -5.54F, 0.4276F, -1.3963F, 0.0F, 0.0F));

		PartDefinition cube_r57 = head.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(88, 95).addBox(-1.952F, -0.0787F, -0.1314F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.9163F, -5.54F, 0.4276F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r58 = head.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(0, 113).addBox(-0.852F, -0.852F, -0.152F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.3163F, -5.54F, 0.4276F, -2.7751F, 0.0F, 0.0F));

		PartDefinition cube_r59 = head.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(0, 84).addBox(-0.852F, -0.852F, -0.852F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.3163F, -6.1819F, 0.1484F, 1.9809F, 0.0F, 0.0F));

		PartDefinition cube_r60 = head.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(111, 112).addBox(-0.5F, -0.175F, -0.825F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.0357F, -6.764F, -0.1983F, 0.4974F, 0.0F, 0.0F));

		PartDefinition cube_r61 = head.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(110, 24).addBox(-0.5F, -0.175F, -0.125F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.0357F, -7.2718F, -0.6802F, -0.8116F, 0.0F, 0.0F));

		PartDefinition cube_r62 = head.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(48, 94).addBox(-0.5F, -2.2961F, -1.7171F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, -8.1838F, -2.6696F, -2.2515F, 0.0F, 0.0F));

		PartDefinition cube_r63 = head.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(10, 110).addBox(-0.5F, -0.3465F, -1.6195F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.0357F, -8.1838F, -2.6696F, 2.5045F, 0.0F, 0.0F));

		PartDefinition cube_r64 = head.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(66, 107).addBox(-0.85F, -1.85F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.3143F, -10.1163F, -6.4363F, 1.3177F, 0.0F, 0.0F));

		PartDefinition cube_r65 = head.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(107, 58).addBox(-0.85F, -1.85F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.3143F, -9.5768F, -4.8241F, 1.2479F, 0.0F, 0.0F));

		PartDefinition cube_r66 = head.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(104, 106).addBox(-0.5F, -1.8714F, -0.8263F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -8.9239F, -3.2313F, 1.1956F, 0.0F, 0.0F));

		PartDefinition cube_r67 = head.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(105, 32).addBox(-0.5F, -1.0214F, -0.4513F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -8.1838F, -2.6696F, 1.0647F, 0.0F, 0.0F));

		PartDefinition cube_r68 = head.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(0, 95).addBox(-0.5F, -0.175F, -1.85F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.144F)), PartPose.offsetAndRotation(-0.0357F, -12.0575F, -13.4632F, 0.2094F, 0.0F, 0.0F));

		PartDefinition cube_r69 = head.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(34, 46).addBox(-0.5F, -3.05F, 2.05F, 1.0F, 3.0F, 7.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.0357F, -12.1626F, -4.7772F, 2.9583F, 0.0F, 0.0F));

		PartDefinition cube_r70 = head.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(15, 109).addBox(-0.85F, -0.15F, -0.05F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.143F))
				.texOffs(109, 12).addBox(-0.85F, -0.15F, -0.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(0.3143F, -0.4547F, 6.1488F, -2.5831F, 0.0F, 0.0F));

		PartDefinition cube_r71 = head.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(84, 62).addBox(-0.85F, -1.85F, -0.15F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.3143F, -1.7279F, 7.2753F, 2.4173F, 0.0F, 0.0F));

		PartDefinition cube_r72 = head.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(93, 60).addBox(-0.85F, -2.85F, -1.85F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(0.3143F, -3.2219F, 8.0865F, 1.0734F, 0.0F, 0.0F));

		PartDefinition cube_r73 = head.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(63, 83).addBox(-0.85F, -0.15F, -2.85F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.3143F, -4.8907F, 8.4108F, -0.192F, 0.0F, 0.0F));

		PartDefinition cube_r74 = head.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(36, 93).addBox(-0.85F, -0.15F, -0.15F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(0.3143F, -6.5797F, 8.2184F, -1.4573F, 0.0F, 0.0F));

		PartDefinition cube_r75 = head.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(47, 89).addBox(-0.85F, -0.85F, -0.15F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.3143F, -7.2657F, 8.0788F, -2.9409F, 0.0F, 0.0F));

		PartDefinition cube_r76 = head.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(19, 104).addBox(-0.85F, -2.85F, -0.85F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(0.3143F, -7.9275F, 7.8509F, 1.9024F, 0.0F, 0.0F));

		PartDefinition cube_r77 = head.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(89, 34).addBox(-0.85F, -0.15F, -2.85F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.3143F, -8.5244F, 7.4852F, 0.5498F, 0.0F, 0.0F));

		PartDefinition cube_r78 = head.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(104, 17).addBox(-0.85F, -0.15F, -0.15F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(0.3143F, -8.9836F, 6.9569F, -0.7156F, 0.0F, 0.0F));

		PartDefinition cube_r79 = head.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(21, 100).addBox(-0.85F, -0.85F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.3143F, -9.3176F, 6.3417F, -2.0682F, 0.0F, 0.0F));

		PartDefinition cube_r80 = head.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(0, 40).addBox(-0.85F, -4.15F, -2.85F, 1.0F, 7.0F, 6.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.3143F, -6.7875F, 3.4819F, 3.0805F, 0.0F, 0.0F));

		PartDefinition cube_r81 = head.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(104, 12).addBox(-0.85F, -2.85F, -2.85F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.3143F, -7.2795F, 0.8271F, -1.7541F, 0.0F, 0.0F));

		PartDefinition cube_r82 = head.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(20, 80).addBox(-0.85F, -2.85F, -0.15F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(0.3143F, -8.0238F, -1.7683F, -0.2793F, 0.0F, 0.0F));

		PartDefinition cube_r83 = head.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(36, 79).addBox(-0.85F, -0.15F, -0.15F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(0.3143F, -8.9914F, -4.2889F, 1.2043F, 0.0F, 0.0F));

		PartDefinition cube_r84 = head.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(79, 20).addBox(-0.85F, -0.15F, -2.85F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(0.3143F, -12.5795F, -5.5949F, 1.1345F, 0.0F, 0.0F));

		PartDefinition cube_r85 = head.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(72, 92).addBox(-0.85F, -0.15F, -0.15F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.3143F, -13.1609F, -7.1924F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r86 = head.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(0, 54).addBox(-0.85F, -0.15F, -0.15F, 1.0F, 3.0F, 6.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(0.3143F, -14.9583F, -11.4267F, -0.4014F, 0.0F, 0.0F));

		PartDefinition cube_r87 = head.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(20, 73).addBox(-0.85F, -1.85F, -0.15F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.3143F, -15.3407F, -13.0831F, -1.7977F, 0.0F, 0.0F));

		PartDefinition cube_r88 = head.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(7, 100).addBox(-0.85F, -3.85F, -0.85F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(0.3143F, -15.3162F, -13.7827F, -3.1067F, 0.0F, 0.0F));

		PartDefinition cube_r89 = head.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(77, 14).addBox(-0.85F, -0.15F, -3.85F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.3143F, -15.2309F, -14.4775F, 1.693F, 0.0F, 0.0F));

		PartDefinition cube_r90 = head.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(74, 98).addBox(-0.85F, -0.15F, -0.15F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(0.3143F, -15.0498F, -15.1536F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r91 = head.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(77, 0).addBox(-0.85F, -0.85F, -0.15F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.3143F, -14.8103F, -15.8114F, -1.2217F, 0.0F, 0.0F));

		PartDefinition cube_r92 = head.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(34, 40).addBox(-0.85F, -3.85F, -0.85F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(0.3143F, -14.5425F, -16.4581F, -2.7489F, 0.0F, 0.0F));

		PartDefinition cube_r93 = head.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(65, 70).addBox(-0.85F, -0.15F, -3.85F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.3143F, -13.7575F, -17.966F, 2.0508F, 0.0F, 0.0F));

		PartDefinition cube_r94 = head.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(66, 14).addBox(-0.5F, -1.7F, -2.125F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, -11.6886F, -18.0995F, 2.0944F, 0.0F, 0.0F));

		PartDefinition cube_r95 = head.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(33, 103).addBox(-0.5F, 5.1682F, 0.9924F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(-0.0357F, -12.6138F, -17.5046F, -1.4835F, 0.0F, 0.0F));

		PartDefinition cube_r96 = head.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(81, 91).addBox(-0.5F, 0.3488F, -1.3915F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(-0.0357F, -11.0138F, -13.1796F, -1.2217F, 0.0F, 0.0F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0016F, 0.3727F, -2.7577F, -0.1387F, -0.0006F, -0.0013F));

		PartDefinition cube_r97 = jaw.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(109, 93).mirror().addBox(-0.0748F, 0.4419F, -0.1088F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(109, 109).mirror().addBox(-0.0748F, 1.1419F, -0.1088F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.9823F, 0.7918F, -2.1915F, 1.7028F, -0.0289F, -0.0046F));

		PartDefinition cube_r98 = jaw.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(109, 106).mirror().addBox(-0.0748F, -0.8019F, -0.1637F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.9823F, 0.7918F, -2.1915F, 0.2717F, -0.0289F, -0.0046F));

		PartDefinition cube_r99 = jaw.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(96, 70).mirror().addBox(-0.5F, -0.15F, -1.65F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.5489F, 0.1655F, -2.3522F, 0.2151F, -0.0638F, -0.0046F));

		PartDefinition cube_r100 = jaw.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(97, 0).mirror().addBox(-0.5F, -0.15F, -1.85F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.4539F, 0.4852F, -3.8147F, 0.1627F, -0.0638F, -0.0046F));

		PartDefinition cube_r101 = jaw.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(97, 14).mirror().addBox(-0.8988F, -0.1981F, -0.5982F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(0.1223F, 1.0523F, -6.536F, 0.2151F, -0.0638F, -0.0046F));

		PartDefinition cube_r102 = jaw.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(20, 115).mirror().addBox(-0.8988F, -1.1732F, -0.8982F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(0.1177F, 2.0418F, -6.3915F, 0.1452F, -0.0464F, -0.0046F));

		PartDefinition cube_r103 = jaw.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(60, 42).mirror().addBox(-0.8699F, -1.4329F, -6.6516F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(0.2676F, 3.5668F, -13.3915F, 0.4461F, -0.003F, -0.001F));

		PartDefinition cube_r104 = jaw.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(74, 104).mirror().addBox(-0.8699F, -1.2593F, -5.0934F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.156F)).mirror(false), PartPose.offsetAndRotation(0.2676F, 3.5668F, -13.3915F, 0.4112F, -0.003F, -0.001F));

		PartDefinition cube_r105 = jaw.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(97, 18).mirror().addBox(-0.8768F, -1.9882F, -8.1587F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(0.2676F, 3.5668F, -13.3915F, 0.5333F, -0.002F, -0.0092F));

		PartDefinition cube_r106 = jaw.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(87, 73).mirror().addBox(-0.8768F, -2.4035F, -10.5528F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.156F)).mirror(false), PartPose.offsetAndRotation(0.2676F, 3.5668F, -13.3915F, 0.5856F, -0.002F, -0.0092F));

		PartDefinition cube_r107 = jaw.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(88, 0).mirror().addBox(-0.8768F, 0.5456F, -9.5385F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(0.2676F, 3.5668F, -13.3915F, 0.2715F, -0.002F, -0.0092F));

		PartDefinition cube_r108 = jaw.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(88, 14).mirror().addBox(-0.8698F, 1.0565F, -7.1277F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.144F)).mirror(false), PartPose.offsetAndRotation(0.2676F, 3.5668F, -13.3915F, 0.193F, -0.0028F, -0.0043F));

		PartDefinition cube_r109 = jaw.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(5, 110).mirror().addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.6163F, -0.2177F, -0.3011F, 3.0903F, -0.0291F, -0.0021F));

		PartDefinition cube_r110 = jaw.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(51, 103).mirror().addBox(-0.077F, -2.7467F, -0.705F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9823F, 0.7918F, -2.1915F, -1.4039F, -0.0291F, -0.0021F));

		PartDefinition cube_r111 = jaw.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(60, 28).mirror().addBox(-0.5F, -0.475F, -3.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.4937F, 0.8976F, -3.1978F, 0.263F, -0.064F, -0.0021F));

		PartDefinition cube_r112 = jaw.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(105, 28).mirror().addBox(-0.6613F, 0.1791F, 2.7016F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.031F, 2.2491F, -5.3105F, 0.0607F, -0.0525F, 0.005F));

		PartDefinition cube_r113 = jaw.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(54, 83).mirror().addBox(-0.2306F, -0.1171F, -1.1202F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.031F, 2.2491F, -5.3105F, -0.0428F, -0.2092F, -0.0047F));

		PartDefinition cube_r114 = jaw.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(0, 90).mirror().addBox(-0.8768F, -0.3008F, -7.5245F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(0.2676F, 3.5668F, -13.3915F, 0.3587F, -0.002F, -0.0092F));

		PartDefinition cube_r115 = jaw.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(113, 87).mirror().addBox(-0.8698F, 3.7389F, 0.0854F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.149F)).mirror(false), PartPose.offsetAndRotation(0.2676F, 3.5668F, -13.3915F, -1.1596F, -0.0028F, -0.0043F));

		PartDefinition cube_r116 = jaw.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(88, 113).mirror().addBox(-0.8698F, -0.9149F, 3.076F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.144F)).mirror(false), PartPose.offsetAndRotation(0.2676F, 3.5668F, -13.3915F, -2.6868F, -0.0028F, -0.0043F));

		PartDefinition cube_r117 = jaw.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(93, 113).mirror().addBox(-0.8698F, -3.4304F, -0.6308F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.144F)).mirror(false), PartPose.offsetAndRotation(0.2676F, 3.5668F, -13.3915F, 2.1129F, -0.0028F, -0.0043F));

		PartDefinition cube_r118 = jaw.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(9, 90).mirror().addBox(-0.8698F, -0.4822F, -2.749F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.144F)).mirror(false), PartPose.offsetAndRotation(0.2676F, 3.5668F, -13.3915F, 0.5857F, -0.0028F, -0.0043F));

		PartDefinition cube_r119 = jaw.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(9, 84).mirror().addBox(-0.8699F, -1.1105F, -4.4295F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.15F)).mirror(false)
				.texOffs(100, 99).mirror().addBox(-0.8699F, -1.1105F, -1.7795F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.156F)).mirror(false)
				.texOffs(101, 4).mirror().addBox(-0.8699F, -0.4355F, -1.7795F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.156F)).mirror(false), PartPose.offsetAndRotation(0.2676F, 3.5668F, -13.3915F, 0.3763F, -0.003F, -0.001F));

		PartDefinition cube_r120 = jaw.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(77, 47).mirror().addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.153F)).mirror(false)
				.texOffs(77, 53).mirror().addBox(-0.5F, 0.3F, -0.15F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.156F)).mirror(false), PartPose.offsetAndRotation(-0.0972F, 2.6479F, -13.6864F, 0.1843F, -0.0205F, -0.001F));

		PartDefinition cube_r121 = jaw.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(90, 9).mirror().addBox(-0.5F, -0.35F, -2.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.149F)).mirror(false), PartPose.offsetAndRotation(-0.1167F, 3.2786F, -12.7044F, 0.4112F, -0.0205F, -0.001F));

		PartDefinition cube_r122 = jaw.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(65, 77).mirror().addBox(-0.5F, -0.85F, -0.9F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.156F)).mirror(false)
				.texOffs(0, 78).mirror().addBox(-0.5F, -0.4F, -0.2F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.149F)).mirror(false), PartPose.offsetAndRotation(-0.1743F, 2.6579F, -9.9216F, 0.2891F, -0.0205F, -0.001F));

		PartDefinition cube_r123 = jaw.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(79, 101).mirror().addBox(-0.5F, -0.6F, -1.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-0.2851F, 1.8576F, -6.3344F, 0.2325F, -0.0464F, -0.0046F));

		PartDefinition cube_r124 = jaw.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(54, 83).addBox(0.2306F, -0.1171F, -1.1202F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0372F, 2.2491F, -5.3105F, -0.0428F, 0.2092F, 0.0047F));

		PartDefinition cube_r125 = jaw.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(105, 28).addBox(0.6613F, 0.1791F, 2.7016F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0372F, 2.2491F, -5.3105F, 0.0607F, 0.0525F, -0.005F));

		PartDefinition cube_r126 = jaw.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(60, 28).addBox(-0.5F, -0.475F, -3.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.4255F, 0.8976F, -3.1978F, 0.263F, 0.064F, 0.0021F));

		PartDefinition cube_r127 = jaw.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(51, 103).addBox(-0.923F, -2.7467F, -0.705F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -2.1915F, -1.4039F, 0.0291F, 0.0021F));

		PartDefinition cube_r128 = jaw.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(5, 110).addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.5481F, -0.2177F, -0.3011F, 3.0903F, 0.0291F, 0.0021F));

		PartDefinition cube_r129 = jaw.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(9, 90).addBox(-0.1302F, -0.4822F, -2.749F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.144F)), PartPose.offsetAndRotation(-0.3359F, 3.5668F, -13.3915F, 0.5857F, 0.0028F, 0.0043F));

		PartDefinition cube_r130 = jaw.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(93, 113).addBox(-0.1302F, -3.4304F, -0.6308F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.144F)), PartPose.offsetAndRotation(-0.3359F, 3.5668F, -13.3915F, 2.1129F, 0.0028F, 0.0043F));

		PartDefinition cube_r131 = jaw.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(88, 113).addBox(-0.1302F, -0.9149F, 3.076F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.144F)), PartPose.offsetAndRotation(-0.3359F, 3.5668F, -13.3915F, -2.6868F, 0.0028F, 0.0043F));

		PartDefinition cube_r132 = jaw.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(113, 87).addBox(-0.1302F, 3.7389F, 0.0854F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.149F)), PartPose.offsetAndRotation(-0.3359F, 3.5668F, -13.3915F, -1.1596F, 0.0028F, 0.0043F));

		PartDefinition cube_r133 = jaw.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(88, 14).addBox(-0.1302F, 1.0565F, -7.1277F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.144F)), PartPose.offsetAndRotation(-0.3359F, 3.5668F, -13.3915F, 0.193F, 0.0028F, 0.0043F));

		PartDefinition cube_r134 = jaw.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(0, 90).addBox(-0.1232F, -0.3008F, -7.5245F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(-0.3359F, 3.5668F, -13.3915F, 0.3587F, 0.002F, 0.0092F));

		PartDefinition cube_r135 = jaw.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(88, 0).addBox(-0.1232F, 0.5456F, -9.5385F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(-0.3359F, 3.5668F, -13.3915F, 0.2715F, 0.002F, 0.0092F));

		PartDefinition cube_r136 = jaw.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(87, 73).addBox(-0.1232F, -2.4035F, -10.5528F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(-0.3359F, 3.5668F, -13.3915F, 0.5856F, 0.002F, 0.0092F));

		PartDefinition cube_r137 = jaw.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(97, 18).addBox(-0.1232F, -1.9882F, -8.1587F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.3359F, 3.5668F, -13.3915F, 0.5333F, 0.002F, 0.0092F));

		PartDefinition cube_r138 = jaw.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(101, 4).addBox(-0.1301F, -0.4355F, -1.7795F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.156F))
				.texOffs(100, 99).addBox(-0.1301F, -1.1105F, -1.7795F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.156F))
				.texOffs(9, 84).addBox(-0.1301F, -1.1105F, -4.4295F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.3359F, 3.5668F, -13.3915F, 0.3763F, 0.003F, 0.001F));

		PartDefinition cube_r139 = jaw.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(90, 9).addBox(-0.5F, -0.35F, -2.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.149F)), PartPose.offsetAndRotation(0.0484F, 3.2786F, -12.7044F, 0.4112F, 0.0205F, 0.001F));

		PartDefinition cube_r140 = jaw.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(77, 53).addBox(-0.5F, 0.3F, -0.15F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.156F))
				.texOffs(77, 47).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(0.0289F, 2.6479F, -13.6864F, 0.1843F, 0.0205F, 0.001F));

		PartDefinition cube_r141 = jaw.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(0, 78).addBox(-0.5F, -0.4F, -0.2F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.149F))
				.texOffs(65, 77).addBox(-0.5F, -0.85F, -0.9F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(0.106F, 2.6579F, -9.9216F, 0.2891F, 0.0205F, 0.001F));

		PartDefinition cube_r142 = jaw.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(74, 104).addBox(-0.1301F, -1.2593F, -5.0934F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(-0.3359F, 3.5668F, -13.3915F, 0.4112F, 0.003F, 0.001F));

		PartDefinition cube_r143 = jaw.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(60, 42).addBox(-0.1301F, -1.4329F, -6.6516F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.3359F, 3.5668F, -13.3915F, 0.4461F, 0.003F, 0.001F));

		PartDefinition cube_r144 = jaw.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(109, 109).addBox(-0.9252F, 1.1419F, -0.1088F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F))
				.texOffs(109, 93).addBox(-0.9252F, 0.4419F, -0.1088F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -2.1915F, 1.7028F, 0.0289F, 0.0046F));

		PartDefinition cube_r145 = jaw.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(79, 101).addBox(-0.5F, -0.6F, -1.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.2169F, 1.8576F, -6.3344F, 0.2325F, 0.0464F, 0.0046F));

		PartDefinition cube_r146 = jaw.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(20, 115).addBox(-0.1012F, -1.1732F, -0.8982F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.1859F, 2.0418F, -6.3915F, 0.1452F, 0.0464F, 0.0046F));

		PartDefinition cube_r147 = jaw.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(97, 14).addBox(-0.1012F, -0.1981F, -0.5982F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.1906F, 1.0523F, -6.536F, 0.2151F, 0.0638F, 0.0046F));

		PartDefinition cube_r148 = jaw.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(97, 0).addBox(-0.5F, -0.15F, -1.85F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.3857F, 0.4852F, -3.8147F, 0.1627F, 0.0638F, 0.0046F));

		PartDefinition cube_r149 = jaw.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(96, 70).addBox(-0.5F, -0.15F, -1.65F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.4806F, 0.1655F, -2.3522F, 0.2151F, 0.0638F, 0.0046F));

		PartDefinition cube_r150 = jaw.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(109, 106).addBox(-0.9252F, -0.8019F, -0.1637F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -2.1915F, 0.2717F, 0.0289F, 0.0046F));

		PartDefinition leftFace = head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3693F, -10.615F, -35.8902F, 0.0F, 0.0175F, 0.0F));

		PartDefinition cube_r151 = leftFace.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(76, 109).addBox(-0.1733F, -0.3856F, -1.5364F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.32F))
				.texOffs(109, 47).addBox(-0.2983F, -0.3856F, -1.5364F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2983F, 7.9479F, 35.2782F, 2.6442F, -0.0262F, 0.0F));

		PartDefinition cube_r152 = leftFace.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(15, 113).addBox(-0.4999F, -0.4099F, -0.5428F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F))
				.texOffs(30, 113).addBox(-0.4999F, -1.4099F, -0.5428F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.293F))
				.texOffs(113, 20).addBox(-0.4999F, -1.2099F, -0.5428F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F))
				.texOffs(10, 113).addBox(-0.4999F, -0.8099F, -0.5428F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F))
				.texOffs(113, 9).addBox(-0.4999F, -0.0099F, -0.5428F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F))
				.texOffs(113, 6).addBox(-0.4999F, 0.2901F, -0.5428F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.5498F, 8.892F, 35.6923F, 1.693F, 0.0F, 0.0F));

		PartDefinition cube_r153 = leftFace.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(25, 96).addBox(-0.5F, -0.675F, -0.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.306F)), PartPose.offsetAndRotation(0.55F, 8.6456F, 36.9369F, 2.522F, 0.0F, 0.0F));

		PartDefinition cube_r154 = leftFace.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(113, 62).addBox(-0.5F, -0.7F, -1.075F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F))
				.texOffs(54, 113).addBox(-0.5F, -0.7F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.306F)), PartPose.offsetAndRotation(0.55F, 7.8516F, 36.8394F, 1.693F, 0.0F, 0.0F));

		PartDefinition cube_r155 = leftFace.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(5, 113).addBox(-0.4999F, 0.0029F, 0.022F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.5498F, 8.117F, 35.8673F, 1.0385F, 0.0F, 0.0F));

		PartDefinition cube_r156 = leftFace.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(113, 72).addBox(-0.5F, 0.2F, -1.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(113, 69).addBox(-0.5F, -0.2F, -1.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(107, 102).addBox(-0.5F, -0.7F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.296F)), PartPose.offsetAndRotation(0.55F, 8.1196F, 35.4071F, 2.0028F, 0.0F, 0.0F));

		PartDefinition cube_r157 = leftFace.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(107, 98).addBox(-0.5F, -1.7F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.55F, 8.1196F, 35.4071F, 2.3082F, 0.0F, 0.0F));

		PartDefinition cube_r158 = leftFace.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(109, 90).addBox(-0.5F, -0.7F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.55F, 7.8916F, 35.7357F, -2.5351F, 0.0F, 0.0F));

		PartDefinition cube_r159 = leftFace.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(67, 95).addBox(-0.5F, -0.3F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.55F, 7.7369F, 36.1046F, -1.1737F, 0.0F, 0.0F));

		PartDefinition cube_r160 = leftFace.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(113, 3).addBox(-0.4999F, -0.6184F, 0.0153F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.306F)), PartPose.offsetAndRotation(0.5498F, 8.117F, 35.8673F, 0.2225F, 0.0F, 0.0F));

		PartDefinition cube_r161 = leftFace.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(100, 59).addBox(-0.4999F, -0.6184F, -1.7847F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.303F))
				.texOffs(97, 39).addBox(-0.4999F, -0.6184F, -0.9847F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.5498F, 9.967F, 35.6923F, 0.1789F, 0.0F, 0.0F));

		PartDefinition cube_r162 = leftFace.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(34, 110).addBox(-0.4999F, 0.0029F, 0.022F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.5498F, 9.967F, 35.6923F, 0.9948F, 0.0F, 0.0F));

		PartDefinition cube_r163 = leftFace.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(110, 33).addBox(-0.4999F, 0.2901F, -0.5428F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F))
				.texOffs(110, 30).addBox(-0.4999F, -0.0099F, -0.5428F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F))
				.texOffs(0, 109).addBox(-0.4999F, -1.8099F, -0.5428F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.298F))
				.texOffs(110, 27).addBox(-0.4999F, -0.4099F, -0.5428F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.5498F, 9.967F, 35.6923F, 1.6493F, 0.0F, 0.0F));

		PartDefinition cube_r164 = leftFace.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(60, 63).addBox(-0.8F, -0.5F, -4.8F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.7243F, 8.1036F, 30.4128F, 2.7822F, -0.0359F, -0.0598F));

		PartDefinition cube_r165 = leftFace.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(88, 45).addBox(-0.7762F, 0.5287F, -19.8236F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5346F, 0.2497F, 12.4353F, 2.6776F, -0.0196F, -0.0659F));

		PartDefinition cube_r166 = leftFace.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(7, 95).addBox(-0.5F, -1.65F, -0.825F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.1234F, 1.4092F, 19.9258F, 0.8808F, -0.0229F, -0.0815F));

		PartDefinition cube_r167 = leftFace.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(12, 102).addBox(-0.5F, -0.025F, -0.45F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.1835F, 2.049F, 19.5864F, 1.7971F, -0.0229F, -0.0815F));

		PartDefinition cube_r168 = leftFace.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(101, 86).addBox(-0.5F, -0.025F, -1.25F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.209F)), PartPose.offsetAndRotation(0.1835F, 2.049F, 19.5864F, 2.2334F, -0.0229F, -0.0815F));

		PartDefinition cube_r169 = leftFace.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(78, 28).addBox(-0.8324F, 1.1827F, -10.1803F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.5346F, 0.2497F, 12.4353F, 2.6698F, -0.0229F, -0.0815F));

		PartDefinition cube_r170 = leftFace.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(78, 34).addBox(-0.8075F, -0.2746F, -3.7326F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.5096F, 0.2497F, 12.4353F, 2.9756F, -0.0185F, -0.0422F));

		PartDefinition cube_r171 = leftFace.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(66, 55).addBox(-0.8075F, 0.182F, -7.2338F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5096F, 0.2497F, 12.4353F, 2.8447F, -0.0185F, -0.0422F));

		PartDefinition cube_r172 = leftFace.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(108, 71).addBox(-0.8075F, 0.7852F, -0.4441F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(71, 108).addBox(-0.8075F, 0.7852F, -0.0441F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.209F))
				.texOffs(65, 89).addBox(-0.8075F, 2.1852F, -0.6441F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.5096F, 0.2497F, 12.4353F, 1.6666F, -0.0185F, -0.0422F));

		PartDefinition cube_r173 = leftFace.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(77, 41).addBox(-0.852F, 2.5132F, 9.1245F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.5516F, 5.075F, 36.3329F, 2.9597F, -0.0174F, -0.0786F));

		PartDefinition cube_r174 = leftFace.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(48, 108).addBox(-0.852F, -13.7903F, 5.2254F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.5516F, 5.075F, 36.3329F, 1.6071F, -0.0174F, -0.0786F));

		PartDefinition cube_r175 = leftFace.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(56, 89).addBox(-0.85F, -0.5F, -2.85F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.3771F, -0.1607F, 22.6032F, 0.2807F, 0.0329F, -0.064F));

		PartDefinition cube_r176 = leftFace.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(108, 3).addBox(-0.852F, -5.012F, 0.3595F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.5516F, 5.075F, 36.3329F, 1.066F, -0.0174F, -0.0786F));

		PartDefinition cube_r177 = leftFace.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(24, 108).addBox(-0.852F, -6.5158F, 0.9812F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.5516F, 5.075F, 36.3329F, 1.1969F, -0.0174F, -0.0786F));

		PartDefinition cube_r178 = leftFace.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(29, 108).addBox(-0.852F, -8.1112F, 1.3119F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.5516F, 5.075F, 36.3329F, 1.2493F, -0.0174F, -0.0786F));

		PartDefinition cube_r179 = leftFace.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(43, 108).addBox(-0.852F, -9.641F, 1.8619F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.5516F, 5.075F, 36.3329F, 1.3191F, -0.0174F, -0.0786F));

		PartDefinition cube_r180 = leftFace.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(109, 16).addBox(-0.852F, 1.7509F, -0.8894F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.5516F, 5.075F, 36.3329F, -2.2152F, -0.0174F, -0.0786F));

		PartDefinition cube_r181 = leftFace.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(83, 113).addBox(-0.852F, -0.5636F, -2.1437F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.5516F, 5.075F, 36.3329F, -0.8102F, -0.0174F, -0.0786F));

		PartDefinition cube_r182 = leftFace.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(78, 113).addBox(-0.852F, -0.852F, -0.152F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.5516F, 5.075F, 36.3329F, 1.9823F, -0.0174F, -0.0786F));

		PartDefinition cube_r183 = leftFace.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(113, 84).addBox(-0.852F, -1.5493F, -0.791F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.5516F, 5.075F, 36.3329F, 0.4988F, -0.0174F, -0.0786F));

		PartDefinition cube_r184 = leftFace.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(113, 81).addBox(-0.952F, -0.852F, -0.152F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(0.6516F, 5.075F, 36.3347F, -2.7751F, -0.0175F, 0.0F));

		PartDefinition cube_r185 = leftFace.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(66, 0).addBox(-0.8075F, 0.617F, -6.7291F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5096F, 0.2497F, 12.4353F, 2.7574F, -0.0185F, -0.0422F));

		PartDefinition cube_r186 = leftFace.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(47, 63).addBox(-0.8324F, 1.7023F, -14.6628F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5346F, 0.2497F, 12.4353F, 2.6174F, -0.0229F, -0.0815F));

		PartDefinition cube_r187 = leftFace.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(90, 55).addBox(-0.8324F, 2.4558F, -17.1121F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5346F, 0.2497F, 12.4353F, 2.565F, -0.0229F, -0.0815F));

		PartDefinition rightFace = head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2979F, -10.615F, -35.8902F, 0.0F, -0.0175F, 0.0F));

		PartDefinition cube_r188 = rightFace.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(76, 109).mirror().addBox(-0.8267F, -0.3856F, -1.5364F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.32F)).mirror(false)
				.texOffs(109, 47).mirror().addBox(-0.7017F, -0.3856F, -1.5364F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.2983F, 7.9479F, 35.2782F, 2.6442F, 0.0262F, 0.0F));

		PartDefinition cube_r189 = rightFace.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(15, 113).mirror().addBox(-0.5002F, -0.4099F, -0.5428F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false)
				.texOffs(30, 113).mirror().addBox(-0.5002F, -1.4099F, -0.5428F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.293F)).mirror(false)
				.texOffs(113, 20).mirror().addBox(-0.5002F, -1.2099F, -0.5428F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false)
				.texOffs(10, 113).mirror().addBox(-0.5002F, -0.8099F, -0.5428F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false)
				.texOffs(113, 9).mirror().addBox(-0.5002F, -0.0099F, -0.5428F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false)
				.texOffs(113, 6).mirror().addBox(-0.5002F, 0.2901F, -0.5428F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.5498F, 8.892F, 35.6923F, 1.693F, 0.0F, 0.0F));

		PartDefinition cube_r190 = rightFace.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(25, 96).mirror().addBox(-0.5F, -0.675F, -0.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.306F)).mirror(false), PartPose.offsetAndRotation(-0.55F, 8.6456F, 36.9369F, 2.522F, 0.0F, 0.0F));

		PartDefinition cube_r191 = rightFace.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(113, 62).mirror().addBox(-0.5F, -0.7F, -1.075F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false)
				.texOffs(54, 113).mirror().addBox(-0.5F, -0.7F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.306F)).mirror(false), PartPose.offsetAndRotation(-0.55F, 7.8516F, 36.8394F, 1.693F, 0.0F, 0.0F));

		PartDefinition cube_r192 = rightFace.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(5, 113).mirror().addBox(-0.5002F, 0.0029F, 0.022F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.5498F, 8.117F, 35.8673F, 1.0385F, 0.0F, 0.0F));

		PartDefinition cube_r193 = rightFace.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(113, 72).mirror().addBox(-0.5F, 0.2F, -1.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(113, 69).mirror().addBox(-0.5F, -0.2F, -1.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(107, 102).mirror().addBox(-0.5F, -0.7F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.296F)).mirror(false), PartPose.offsetAndRotation(-0.55F, 8.1196F, 35.4071F, 2.0028F, 0.0F, 0.0F));

		PartDefinition cube_r194 = rightFace.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(107, 98).mirror().addBox(-0.5F, -1.7F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.55F, 8.1196F, 35.4071F, 2.3082F, 0.0F, 0.0F));

		PartDefinition cube_r195 = rightFace.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(109, 90).mirror().addBox(-0.5F, -0.7F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.55F, 7.8916F, 35.7357F, -2.5351F, 0.0F, 0.0F));

		PartDefinition cube_r196 = rightFace.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(67, 95).mirror().addBox(-0.5F, -0.3F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.55F, 7.7369F, 36.1046F, -1.1737F, 0.0F, 0.0F));

		PartDefinition cube_r197 = rightFace.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(113, 3).mirror().addBox(-0.5002F, -0.6184F, 0.0153F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.306F)).mirror(false), PartPose.offsetAndRotation(-0.5498F, 8.117F, 35.8673F, 0.2225F, 0.0F, 0.0F));

		PartDefinition cube_r198 = rightFace.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(100, 59).mirror().addBox(-0.5002F, -0.6184F, -1.7847F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.303F)).mirror(false)
				.texOffs(97, 39).mirror().addBox(-0.5002F, -0.6184F, -0.9847F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.5498F, 9.967F, 35.6923F, 0.1789F, 0.0F, 0.0F));

		PartDefinition cube_r199 = rightFace.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(34, 110).mirror().addBox(-0.5002F, 0.0029F, 0.022F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.5498F, 9.967F, 35.6923F, 0.9948F, 0.0F, 0.0F));

		PartDefinition cube_r200 = rightFace.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(110, 33).mirror().addBox(-0.5002F, 0.2901F, -0.5428F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false)
				.texOffs(110, 30).mirror().addBox(-0.5002F, -0.0099F, -0.5428F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false)
				.texOffs(0, 109).mirror().addBox(-0.5002F, -1.8099F, -0.5428F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false)
				.texOffs(110, 27).mirror().addBox(-0.5002F, -0.4099F, -0.5428F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.5498F, 9.967F, 35.6923F, 1.6493F, 0.0F, 0.0F));

		PartDefinition cube_r201 = rightFace.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(60, 63).mirror().addBox(-0.2F, -0.5F, -4.8F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.7243F, 8.1036F, 30.4128F, 2.7822F, 0.0359F, 0.0598F));

		PartDefinition cube_r202 = rightFace.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(88, 45).mirror().addBox(-0.2238F, 0.5287F, -19.8236F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.5346F, 0.2497F, 12.4353F, 2.6776F, 0.0196F, 0.0659F));

		PartDefinition cube_r203 = rightFace.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(7, 95).mirror().addBox(-0.5F, -1.65F, -0.825F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.1234F, 1.4092F, 19.9258F, 0.8808F, 0.0229F, 0.0815F));

		PartDefinition cube_r204 = rightFace.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(12, 102).mirror().addBox(-0.5F, -0.025F, -0.45F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.1835F, 2.049F, 19.5864F, 1.7971F, 0.0229F, 0.0815F));

		PartDefinition cube_r205 = rightFace.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(101, 86).mirror().addBox(-0.5F, -0.025F, -1.25F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.209F)).mirror(false), PartPose.offsetAndRotation(-0.1835F, 2.049F, 19.5864F, 2.2334F, 0.0229F, 0.0815F));

		PartDefinition cube_r206 = rightFace.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(78, 28).mirror().addBox(-0.1676F, 1.1827F, -10.1803F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.5346F, 0.2497F, 12.4353F, 2.6698F, 0.0229F, 0.0815F));

		PartDefinition cube_r207 = rightFace.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(78, 34).mirror().addBox(-0.1925F, -0.2746F, -3.7326F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.5096F, 0.2497F, 12.4353F, 2.9756F, 0.0185F, 0.0422F));

		PartDefinition cube_r208 = rightFace.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(66, 55).mirror().addBox(-0.1925F, 0.182F, -7.2338F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.5096F, 0.2497F, 12.4353F, 2.8447F, 0.0185F, 0.0422F));

		PartDefinition cube_r209 = rightFace.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(108, 71).mirror().addBox(-0.1925F, 0.7852F, -0.4441F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(71, 108).mirror().addBox(-0.1925F, 0.7852F, -0.0441F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.209F)).mirror(false)
				.texOffs(65, 89).mirror().addBox(-0.1925F, 2.1852F, -0.6441F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.5096F, 0.2497F, 12.4353F, 1.6666F, 0.0185F, 0.0422F));

		PartDefinition cube_r210 = rightFace.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(77, 41).mirror().addBox(-0.148F, 2.5132F, 9.1245F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.5516F, 5.075F, 36.3329F, 2.9597F, 0.0174F, 0.0786F));

		PartDefinition cube_r211 = rightFace.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(48, 108).mirror().addBox(-0.148F, -13.7903F, 5.2254F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.5516F, 5.075F, 36.3329F, 1.6071F, 0.0174F, 0.0786F));

		PartDefinition cube_r212 = rightFace.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(56, 89).mirror().addBox(-0.15F, -0.5F, -2.85F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.3771F, -0.1607F, 22.6032F, 0.2807F, -0.0329F, 0.064F));

		PartDefinition cube_r213 = rightFace.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(108, 3).mirror().addBox(-0.148F, -5.012F, 0.3595F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-0.5516F, 5.075F, 36.3329F, 1.066F, 0.0174F, 0.0786F));

		PartDefinition cube_r214 = rightFace.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(24, 108).mirror().addBox(-0.148F, -6.5158F, 0.9812F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-0.5516F, 5.075F, 36.3329F, 1.1969F, 0.0174F, 0.0786F));

		PartDefinition cube_r215 = rightFace.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(29, 108).mirror().addBox(-0.148F, -8.1112F, 1.3119F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-0.5516F, 5.075F, 36.3329F, 1.2493F, 0.0174F, 0.0786F));

		PartDefinition cube_r216 = rightFace.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(43, 108).mirror().addBox(-0.148F, -9.641F, 1.8619F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-0.5516F, 5.075F, 36.3329F, 1.3191F, 0.0174F, 0.0786F));

		PartDefinition cube_r217 = rightFace.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(109, 16).mirror().addBox(-0.148F, 1.7509F, -0.8894F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-0.5516F, 5.075F, 36.3329F, -2.2152F, 0.0174F, 0.0786F));

		PartDefinition cube_r218 = rightFace.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(83, 113).mirror().addBox(-0.148F, -0.5636F, -2.1437F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.5516F, 5.075F, 36.3329F, -0.8102F, 0.0174F, 0.0786F));

		PartDefinition cube_r219 = rightFace.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(78, 113).mirror().addBox(-0.148F, -0.852F, -0.152F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.5516F, 5.075F, 36.3329F, 1.9823F, 0.0174F, 0.0786F));

		PartDefinition cube_r220 = rightFace.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(113, 84).mirror().addBox(-0.148F, -1.5493F, -0.791F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.5516F, 5.075F, 36.3329F, 0.4988F, 0.0174F, 0.0786F));

		PartDefinition cube_r221 = rightFace.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(113, 81).mirror().addBox(-0.048F, -0.852F, -0.152F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-0.6516F, 5.075F, 36.3347F, -2.7751F, 0.0175F, 0.0F));

		PartDefinition cube_r222 = rightFace.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(66, 0).mirror().addBox(-0.1925F, 0.617F, -6.7291F, 1.0F, 3.0F, 4.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.5096F, 0.2497F, 12.4353F, 2.7574F, 0.0185F, 0.0422F));

		PartDefinition cube_r223 = rightFace.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(47, 63).mirror().addBox(-0.1676F, 1.7023F, -14.6628F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.5346F, 0.2497F, 12.4353F, 2.6174F, 0.0229F, 0.0815F));

		PartDefinition cube_r224 = rightFace.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(90, 55).mirror().addBox(-0.1676F, 2.4558F, -17.1121F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.5346F, 0.2497F, 12.4353F, 2.565F, 0.0229F, 0.0815F));

		PartDefinition leftwing1 = chest1.addOrReplaceChild("leftwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(3.2854F, 2.964F, 1.8541F, -0.7342F, -0.6269F, -0.2774F));

		PartDefinition cube_r225 = leftwing1.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(100, 103).addBox(0.1F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.8925F, -0.548F, -0.212F, -1.1373F, 0.4249F, 0.1885F));

		PartDefinition cube_r226 = leftwing1.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(110, 66).addBox(-2.8F, 0.3F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(8.6858F, -0.0623F, -1.3846F, -1.139F, 0.417F, 0.1845F));

		PartDefinition cube_r227 = leftwing1.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(93, 103).addBox(0.0F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(4.8925F, -0.548F, -0.212F, -1.159F, 0.2975F, 0.1274F));

		PartDefinition cube_r228 = leftwing1.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(77, 59).addBox(-2.5F, -0.7F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(2.3435F, -0.5682F, -0.163F, -1.1611F, 0.2815F, 0.1201F));

		PartDefinition cube_r229 = leftwing1.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(86, 103).addBox(-0.625F, -0.55F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.0038F, -1.0339F, 0.9612F, -0.6279F, 1.0782F, 0.8816F));

		PartDefinition cube_r230 = leftwing1.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(108, 82).addBox(0.3F, -1.1F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0698F, -0.8267F, 0.461F, -1.0751F, -0.6358F, -0.3107F));

		PartDefinition cube_r231 = leftwing1.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(68, 52).addBox(-0.925F, -0.55F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.746F, -0.6893F, 0.1293F, 0.8559F, 0.9474F, 2.5276F));

		PartDefinition cube_r232 = leftwing1.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(5, 106).addBox(-1.125F, -3.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.1518F, 0.4374F, -2.5909F, -1.1532F, 0.3375F, 0.1459F));

		PartDefinition leftwing2 = leftwing1.addOrReplaceChild("leftwing2", CubeListBuilder.create().texOffs(10, 64).addBox(-1.3789F, -0.0386F, -0.1429F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.421F, -0.2784F, -1.5662F, -1.9769F, 0.2703F, -2.9067F));

		PartDefinition cube_r233 = leftwing2.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(60, 70).addBox(-0.5F, -7.5F, -0.5F, 1.0F, 11.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.1789F, 7.4614F, -0.4429F, 0.0F, 0.0F, 0.0175F));

		PartDefinition cube_r234 = leftwing2.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(69, 102).addBox(-1.5824F, -3.2336F, -0.5694F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.0364F, 10.9119F, 0.461F, 0.0F, -1.5708F, 0.3752F));

		PartDefinition cube_r235 = leftwing2.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(58, 110).addBox(-1.5824F, -0.7179F, -0.5068F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.0364F, 10.9119F, 0.461F, 0.0F, -1.5708F, 0.5149F));

		PartDefinition leftwing3 = leftwing2.addOrReplaceChild("leftwing3", CubeListBuilder.create().texOffs(32, 57).addBox(-1.1096F, 0.6238F, 0.049F, 1.0F, 14.0F, 1.0F, new CubeDeformation(-0.11F))
				.texOffs(42, 57).addBox(-0.6096F, 0.6238F, 0.049F, 1.0F, 14.0F, 1.0F, new CubeDeformation(-0.115F)), PartPose.offsetAndRotation(-0.8398F, 10.8468F, -0.0734F, -0.0883F, 0.109F, 0.6773F));

		PartDefinition cube_r236 = leftwing3.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(62, 102).addBox(-0.2F, -0.8F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(-0.6096F, 0.9238F, 0.549F, 0.0F, 0.0F, -0.48F));

		PartDefinition lefthand2 = leftwing3.addOrReplaceChild("lefthand2", CubeListBuilder.create().texOffs(66, 22).addBox(-1.0495F, -0.3636F, -0.0678F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3901F, 14.6496F, 0.0992F, 1.301F, 0.1132F, 2.9344F));

		PartDefinition leftwing4 = leftwing3.addOrReplaceChild("leftwing4", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.933F, 14.0695F, 0.9438F, 1.6321F, -0.9328F, -2.9863F));

		PartDefinition cube_r237 = leftwing4.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(0, 0).addBox(-0.425F, -0.55F, -9.5F, 1.0F, 1.0F, 18.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.3799F, -0.0164F, 8.846F, 0.0F, 0.0F, 0.6981F));

		PartDefinition leftwing5 = leftwing4.addOrReplaceChild("leftwing5", CubeListBuilder.create().texOffs(39, 0).addBox(-0.3057F, -0.7945F, -0.1036F, 1.0F, 1.0F, 12.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.6304F, 0.1112F, 17.265F, 0.3523F, -0.1519F, 0.6182F));

		PartDefinition leftwing6 = leftwing5.addOrReplaceChild("leftwing6", CubeListBuilder.create().texOffs(15, 50).addBox(-0.1991F, -0.8283F, -0.087F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.1438F, 0.0503F, 11.7254F, 0.4141F, -0.1283F, -0.1193F));

		PartDefinition leftwing7 = leftwing6.addOrReplaceChild("leftwing7", CubeListBuilder.create().texOffs(36, 73).addBox(-0.1008F, -0.4909F, -0.1655F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0771F, -0.3215F, 6.8469F, 0.0873F, -0.1299F, -0.0228F));

		PartDefinition rightwing1 = chest1.addOrReplaceChild("rightwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.3569F, 2.964F, 1.8541F, -0.194F, 0.3621F, 0.6977F));

		PartDefinition cube_r238 = rightwing1.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(104, 44).addBox(-2.1F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8925F, -0.548F, -0.212F, -1.1373F, -0.4249F, -0.1885F));

		PartDefinition cube_r239 = rightwing1.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(114, 12).addBox(1.8F, 0.3F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-8.6858F, -0.0623F, -1.3846F, -1.139F, -0.417F, -0.1845F));

		PartDefinition cube_r240 = rightwing1.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(104, 41).addBox(-2.0F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-4.8925F, -0.548F, -0.212F, -1.159F, -0.2975F, -0.1274F));

		PartDefinition cube_r241 = rightwing1.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(79, 6).addBox(-2.5F, -0.7F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-2.3435F, -0.5682F, -0.163F, -1.1611F, -0.2815F, -0.1201F));

		PartDefinition cube_r242 = rightwing1.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(104, 38).addBox(-1.375F, -0.55F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.0038F, -1.0339F, 0.9612F, -0.6279F, -1.0782F, -0.8816F));

		PartDefinition cube_r243 = rightwing1.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(108, 86).addBox(-1.3F, -1.1F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0698F, -0.8267F, 0.461F, -1.0751F, 0.6358F, 0.3107F));

		PartDefinition cube_r244 = rightwing1.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(92, 5).addBox(-2.075F, -0.55F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.746F, -0.6893F, 0.1293F, 0.8559F, -0.9474F, -2.5276F));

		PartDefinition cube_r245 = rightwing1.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(53, 108).addBox(0.125F, -3.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.1518F, 0.4374F, -2.5909F, -1.1532F, -0.3375F, -0.1459F));

		PartDefinition rightwing2 = rightwing1.addOrReplaceChild("rightwing2", CubeListBuilder.create().texOffs(73, 28).addBox(0.3789F, -0.0386F, -0.1429F, 1.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-5.421F, -0.2784F, -1.5662F, -1.4291F, -0.4784F, 3.0779F));

		PartDefinition cube_r246 = rightwing2.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(31, 73).addBox(-0.5F, -7.5F, -0.5F, 1.0F, 11.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.1789F, 7.4614F, -0.4429F, 0.0F, 0.0F, -0.0175F));

		PartDefinition cube_r247 = rightwing2.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(28, 103).addBox(0.5824F, -3.2336F, -0.5694F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(-0.0364F, 10.9119F, 0.461F, 0.0F, 1.5708F, -0.3752F));

		PartDefinition cube_r248 = rightwing2.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(98, 113).addBox(0.5824F, -0.7179F, -0.5068F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(-0.0364F, 10.9119F, 0.461F, 0.0F, 1.5708F, -0.5149F));

		PartDefinition rightwing3 = rightwing2.addOrReplaceChild("rightwing3", CubeListBuilder.create().texOffs(37, 57).addBox(0.1096F, 0.6238F, 0.049F, 1.0F, 14.0F, 1.0F, new CubeDeformation(-0.11F))
				.texOffs(15, 59).addBox(-0.3904F, 0.6238F, 0.049F, 1.0F, 14.0F, 1.0F, new CubeDeformation(-0.115F)), PartPose.offsetAndRotation(0.8398F, 10.8468F, -0.0734F, -0.0883F, -0.109F, -0.6773F));

		PartDefinition cube_r249 = rightwing3.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(102, 94).addBox(-1.8F, -0.8F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(0.6096F, 0.9238F, 0.549F, 0.0F, 0.0F, 0.48F));

		PartDefinition righthand2 = rightwing3.addOrReplaceChild("righthand2", CubeListBuilder.create().texOffs(47, 70).addBox(-0.9505F, -0.3636F, -0.0678F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3901F, 14.6496F, 0.0992F, 1.4829F, -0.1296F, -2.7806F));

		PartDefinition rightwing4 = rightwing3.addOrReplaceChild("rightwing4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.933F, 14.0695F, 0.9438F, 1.8009F, 0.9415F, 2.9468F));

		PartDefinition cube_r250 = rightwing4.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(0, 20).addBox(-0.575F, -0.55F, -9.5F, 1.0F, 1.0F, 18.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.3799F, -0.0164F, 8.846F, 0.0F, 0.0F, -0.6981F));

		PartDefinition rightwing5 = rightwing4.addOrReplaceChild("rightwing5", CubeListBuilder.create().texOffs(39, 14).addBox(-0.6943F, -0.7945F, -0.1036F, 1.0F, 1.0F, 12.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.6304F, 0.1112F, 17.265F, 0.2243F, 0.2071F, -0.6518F));

		PartDefinition rightwing6 = rightwing5.addOrReplaceChild("rightwing6", CubeListBuilder.create().texOffs(51, 46).addBox(-0.8009F, -0.8283F, -0.087F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.1438F, 0.0503F, 11.7254F, 0.1927F, 0.054F, 0.066F));

		PartDefinition rightwing7 = rightwing6.addOrReplaceChild("rightwing7", CubeListBuilder.create().texOffs(73, 63).addBox(-0.8992F, -0.4909F, -0.1655F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0771F, -0.3215F, 6.8469F, 0.0895F, 0.2603F, 0.0345F));

		PartDefinition body = chest1.addOrReplaceChild("body", CubeListBuilder.create().texOffs(76, 69).addBox(-0.5357F, -0.5081F, -0.0684F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.3212F, 1.9887F, -0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r251 = body.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(32, 96).addBox(-0.0357F, -1.0778F, 0.0256F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4157F, 2.8999F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r252 = body.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(55, 94).addBox(-0.0357F, -1.0656F, -1.5744F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4157F, 1.4999F, 0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r253 = body.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(114, 18).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.4002F, 0.0533F, -0.2752F));

		PartDefinition cube_r254 = body.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(103, 76).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.2789F, 0.2468F, -0.791F));

		PartDefinition cube_r255 = body.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(97, 22).mirror().addBox(-5.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.1164F, 0.3523F, -1.3287F));

		PartDefinition cube_r256 = body.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(98, 36).mirror().addBox(-5.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.1336F, 0.42F, -1.3748F));

		PartDefinition cube_r257 = body.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(104, 52).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.3293F, 0.2966F, -0.8301F));

		PartDefinition cube_r258 = body.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(114, 48).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.4671F, 0.073F, -0.3236F));

		PartDefinition cube_r259 = body.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(114, 48).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.4671F, -0.073F, 0.3236F));

		PartDefinition cube_r260 = body.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(104, 52).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.3293F, -0.2966F, 0.8301F));

		PartDefinition cube_r261 = body.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(98, 36).addBox(2.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.1336F, -0.42F, 1.3748F));

		PartDefinition cube_r262 = body.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(97, 22).addBox(2.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.1164F, -0.3523F, 1.3287F));

		PartDefinition cube_r263 = body.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(103, 76).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.2789F, -0.2468F, 0.791F));

		PartDefinition cube_r264 = body.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(114, 18).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.4002F, -0.0533F, 0.2752F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.1157F, 3.8999F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r265 = body2.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(115, 27).mirror().addBox(-3.2026F, -1.8494F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.1294F, 0.4209F, -1.3937F));

		PartDefinition cube_r266 = body2.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(15, 75).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.4659F, 0.0768F, -0.3409F));

		PartDefinition cube_r267 = body2.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(106, 22).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.3263F, 0.2994F, -0.8481F));

		PartDefinition cube_r268 = body2.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(106, 22).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.3263F, -0.2994F, 0.8481F));

		PartDefinition cube_r269 = body2.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(15, 75).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.4659F, -0.0768F, 0.3409F));

		PartDefinition cube_r270 = body2.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(115, 27).addBox(2.2026F, -1.8494F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.1294F, -0.4209F, 1.3937F));

		PartDefinition cube_r271 = body2.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(81, 87).addBox(-0.0357F, -1.0924F, -0.7182F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0024F, -0.2539F, 1.7496F, -0.0523F, 0.0012F, -0.0018F));

		PartDefinition cube_r272 = body2.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(27, 91).addBox(-0.5357F, 0.0076F, 0.0318F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.0872F, 0.0012F, -0.0018F));

		PartDefinition body3 = body2.addOrReplaceChild("body3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.2457F, 2.9524F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r273 = body3.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(72, 83).addBox(-0.0357F, -1.1924F, 0.0318F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(79, 97).addBox(-0.5357F, 0.0076F, 0.0318F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.0872F, 0.0012F, -0.0018F));

		PartDefinition cube_r274 = body3.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(66, 8).addBox(-1.5F, -1.4F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.0352F, 5.3677F, -0.1205F, 0.3927F, 0.0014F, -0.0017F));

		PartDefinition cube_r275 = body3.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(115, 23).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.1076F, 0.4127F, 0.5392F, 0.1027F, -0.4224F));

		PartDefinition cube_r276 = body3.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(106, 8).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.1076F, 0.4127F, 0.3807F, 0.3572F, -0.9187F));

		PartDefinition cube_r277 = body3.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(115, 29).mirror().addBox(-1.8322F, -0.5004F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0326F, 2.4127F, 0.2611F, 0.1727F, -1.1082F));

		PartDefinition cube_r278 = body3.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(25, 115).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0326F, 2.4127F, 0.3485F, -0.0025F, -0.59F));

		PartDefinition cube_r279 = body3.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(25, 115).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0326F, 2.4127F, 0.3485F, 0.0025F, 0.59F));

		PartDefinition cube_r280 = body3.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(115, 29).addBox(0.8322F, -0.5004F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0326F, 2.4127F, 0.2611F, -0.1727F, 1.1082F));

		PartDefinition cube_r281 = body3.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(106, 8).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.1076F, 0.4127F, 0.3807F, -0.3572F, 0.9187F));

		PartDefinition cube_r282 = body3.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(115, 23).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.1076F, 0.4127F, 0.5392F, -0.1027F, 0.4224F));

		PartDefinition body1 = body3.addOrReplaceChild("body1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.0819F, 2.0442F, -0.1279F, 0.0F, 0.0F));

		PartDefinition cube_r283 = body1.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(39, 99).addBox(0.0F, 0.6F, 0.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0387F, -1.0231F, 4.0579F, -0.3142F, 0.0F, 0.0F));

		PartDefinition cube_r284 = body1.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(45, 82).addBox(0.0009F, -0.524F, -3.5734F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0366F, 0.0548F, 3.5255F, -0.1396F, 0.0F, 0.0F));

		PartDefinition cube_r285 = body1.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(115, 25).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2996F, 2.3859F, 0.2508F, 0.1423F, -0.5969F));

		PartDefinition cube_r286 = body1.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(115, 25).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2996F, 2.3859F, 0.2508F, -0.1423F, 0.5969F));

		PartDefinition cube_r287 = body1.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(60, 35).addBox(-0.5357F, -0.1F, -3.4F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0723F, 3.3588F, -0.0349F, 0.0F, 0.0F));

		PartDefinition tail1 = body1.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(97, 90).addBox(-0.5357F, -0.5778F, -0.0329F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.6203F, 4.9449F, -0.0986F, 0.0F, 0.0F));

		PartDefinition leftleg1 = body1.addOrReplaceChild("leftleg1", CubeListBuilder.create().texOffs(0, 104).addBox(-0.2279F, 0.7193F, -0.4086F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(2.185F, 0.9767F, 2.882F, 0.2759F, -0.3935F, -1.3167F));

		PartDefinition cube_r288 = leftleg1.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(91, 110).addBox(-0.5F, -0.5F, -0.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.2721F, 9.694F, 1.3019F, -0.7418F, 0.0F, 0.0F));

		PartDefinition cube_r289 = leftleg1.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(86, 110).addBox(-0.5F, 0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F))
				.texOffs(81, 110).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2721F, 8.866F, 0.1647F, 0.32F, 0.0219F, -0.0034F));

		PartDefinition cube_r290 = leftleg1.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(110, 75).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.2721F, 8.3239F, 0.0643F, 0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r291 = leftleg1.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(94, 78).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2721F, 3.8403F, -0.3992F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r292 = leftleg1.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(10, 106).addBox(-0.5F, -0.1F, -1.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2721F, -0.5497F, -0.1292F, 0.8901F, 0.0F, 0.0F));

		PartDefinition leftleg2 = leftleg1.addOrReplaceChild("leftleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.3614F, 10.0957F, 1.3188F, 1.4676F, 0.0609F, 0.2316F));

		PartDefinition cube_r293 = leftleg2.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(25, 59).addBox(-1.15F, -2.6F, -0.5F, 1.0F, 12.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(20, 59).addBox(-0.05F, -2.6F, -0.5F, 1.0F, 12.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0696F, 2.5279F, 0.1945F, 3.0543F, 0.0F, 3.1416F));

		PartDefinition leftfoot = leftleg2.addOrReplaceChild("leftfoot", CubeListBuilder.create().texOffs(39, 28).addBox(-1.0F, -0.5F, -7.0F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7149F, 12.2663F, 1.725F, 0.632F, -0.1629F, -0.0365F));

		PartDefinition leftlegwing2 = leftleg2.addOrReplaceChild("leftlegwing2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3804F, 1.0279F, 0.7945F, -0.0141F, 0.0F, 0.0F));

		PartDefinition leftlegwing1 = leftleg1.addOrReplaceChild("leftlegwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5279F, -0.2807F, 1.0914F, 0.1367F, 0.0F, 0.0F));

		PartDefinition rightleg1 = body1.addOrReplaceChild("rightleg1", CubeListBuilder.create().texOffs(104, 47).addBox(-0.7721F, 0.7193F, -0.4086F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-2.2565F, 0.9767F, 2.882F, 0.0365F, 0.2143F, 0.649F));

		PartDefinition cube_r294 = rightleg1.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(114, 90).addBox(-0.5F, -0.5F, -0.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.2721F, 9.694F, 1.3019F, -0.7418F, 0.0F, 0.0F));

		PartDefinition cube_r295 = rightleg1.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(59, 114).addBox(-0.5F, 0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F))
				.texOffs(114, 45).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2721F, 8.866F, 0.1647F, 0.32F, -0.0219F, 0.0034F));

		PartDefinition cube_r296 = rightleg1.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(114, 15).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-0.2721F, 8.3239F, 0.0643F, 0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r297 = rightleg1.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(62, 95).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2721F, 3.8403F, -0.3992F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r298 = rightleg1.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(108, 62).addBox(-0.5F, -0.1F, -1.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2721F, -0.5497F, -0.1292F, 0.8901F, 0.0F, 0.0F));

		PartDefinition rightleg2 = rightleg1.addOrReplaceChild("rightleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3614F, 10.0957F, 1.3188F, 1.2058F, -0.0609F, -0.2316F));

		PartDefinition cube_r299 = rightleg2.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(5, 64).addBox(0.15F, -2.6F, -0.5F, 1.0F, 12.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(0, 64).addBox(-0.95F, -2.6F, -0.5F, 1.0F, 12.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0696F, 2.5279F, 0.1945F, 3.0543F, 0.0F, -3.1416F));

		PartDefinition rightfoot = rightleg2.addOrReplaceChild("rightfoot", CubeListBuilder.create().texOffs(39, 37).addBox(-2.0F, -0.5F, -7.0F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7149F, 12.2663F, 1.725F, 0.5884F, 0.1629F, 0.0365F));

		PartDefinition rightlegwing2 = rightleg2.addOrReplaceChild("rightlegwing2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.3804F, 1.0279F, 0.7945F, -0.0141F, 0.0F, 0.0F));

		PartDefinition rightlegwing1 = rightleg1.addOrReplaceChild("rightlegwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5279F, -0.2807F, 1.0914F, 0.1367F, 0.0F, 0.0F));

		PartDefinition bone2 = body1.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.4F, 0.165F, 2.7162F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r300 = bone2.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(106, 78).addBox(-0.5F, -0.8194F, -1.0406F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, -1.9199F, 0.0F, 0.0F));

		PartDefinition cube_r301 = bone2.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(112, 59).addBox(-0.5F, 0.4929F, -0.4354F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, -2.3998F, 0.0F, 0.0F));

		PartDefinition cube_r302 = bone2.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(112, 56).addBox(-0.5F, -0.9962F, 0.8545F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F))
				.texOffs(49, 112).addBox(-0.5F, -0.9962F, 0.5545F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, -0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r303 = bone2.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(44, 112).addBox(-0.5F, -0.212F, -0.4243F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, 1.8326F, 0.0F, 0.0F));

		PartDefinition cube_r304 = bone2.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(39, 112).addBox(-0.5F, -0.3714F, -0.1321F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, -3.098F, 0.0F, 0.0F));

		PartDefinition cube_r305 = bone2.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(61, 106).addBox(-0.5F, -2.0298F, -0.3249F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, 2.5307F, 0.0F, 0.0F));

		PartDefinition cube_r306 = bone2.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(25, 112).addBox(-0.5F, -0.475F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-1.0691F, 1.8976F, 2.0865F, -2.4348F, -0.3222F, 0.4341F));

		PartDefinition cube_r307 = bone2.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(32, 99).addBox(-0.8952F, -0.5051F, -0.0296F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.025F, 1.1002F, 1.3661F, -1.2567F, -0.3222F, 0.4341F));

		PartDefinition cube_r308 = bone2.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(20, 112).addBox(-0.8952F, -1.5986F, -0.7405F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F)), PartPose.offsetAndRotation(0.025F, 1.1002F, 1.3661F, -2.7403F, -0.3222F, 0.4341F));

		PartDefinition cube_r309 = bone2.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(99, 8).addBox(-0.8952F, -0.5233F, -1.9233F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.025F, 1.1002F, 1.3661F, 2.6703F, -0.3222F, 0.4341F));

		PartDefinition cube_r310 = bone2.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(111, 78).addBox(-0.8952F, -0.3689F, -0.896F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.025F, 1.1002F, 1.3661F, 2.4608F, -0.3222F, 0.4341F));

		PartDefinition cube_r311 = bone2.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(106, 54).addBox(-0.9886F, -0.7921F, -1.2523F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.5F, 0.6252F, 0.3661F, 2.1233F, -0.1932F, 0.2455F));

		PartDefinition cube_r312 = bone2.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(63, 111).addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r313 = bone2.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(111, 53).addBox(-0.5F, -0.5728F, -0.7496F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.1672F, 4.429F, -1.1353F, 2.0501F, 0.3884F, -0.0179F));

		PartDefinition cube_r314 = bone2.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(111, 50).addBox(-0.5F, -0.8173F, 0.045F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.1672F, 4.429F, -1.1353F, -2.8804F, 0.3884F, -0.0179F));

		PartDefinition cube_r315 = bone2.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(67, 98).addBox(-0.5F, -0.4202F, -0.7769F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.1672F, 4.429F, -1.1353F, -2.4615F, 0.3884F, -0.0179F));

		PartDefinition cube_r316 = bone2.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(96, 66).addBox(-0.5F, -0.7544F, -1.577F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.1672F, 4.429F, -1.1353F, -1.9379F, 0.3884F, -0.0179F));

		PartDefinition cube_r317 = bone2.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(98, 32).addBox(-0.8804F, -0.7235F, 0.0139F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.1686F, 1.3632F, 0.5289F, -1.3325F, -0.1932F, 0.5073F));

		PartDefinition cube_r318 = bone2.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(98, 28).addBox(-0.5F, -0.95F, -0.825F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.093F))
				.texOffs(98, 24).addBox(-0.5F, -0.45F, -0.825F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-0.6463F, 1.9965F, 0.6158F, -1.9346F, -0.1932F, 0.5073F));

		PartDefinition cube_r319 = bone2.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(14, 98).addBox(-0.8804F, 0.0548F, 0.0039F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.1686F, 1.3632F, 0.5289F, -1.507F, -0.1932F, 0.5073F));

		PartDefinition cube_r320 = bone2.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(111, 42).addBox(-0.9F, -0.325F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)), PartPose.offsetAndRotation(0.4244F, 1.024F, -0.2161F, -0.6487F, -0.0304F, -0.0149F));

		PartDefinition cube_r321 = bone2.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(111, 39).addBox(-0.9F, -0.5F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.4244F, 1.024F, -0.2161F, -0.9977F, -0.0304F, -0.0149F));

		PartDefinition cube_r322 = bone2.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(111, 36).addBox(-0.9886F, 0.2024F, -0.0762F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.5F, 0.6252F, 0.3661F, -1.027F, -0.1932F, 0.2455F));

		PartDefinition cube_r323 = bone2.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(38, 106).addBox(-0.5F, -1.9F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.2847F, -0.2251F, -3.2536F, 1.5508F, -0.2606F, 0.0105F));

		PartDefinition cube_r324 = bone2.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(114, 105).addBox(-0.7327F, -0.6106F, -2.641F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.1047F, -0.2182F, 0.0F));

		PartDefinition cube_r325 = bone2.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(95, 95).addBox(-0.5F, -0.3003F, -1.2895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.4014F, -0.0873F, 0.0F));

		PartDefinition cube_r326 = bone2.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(101, 82).addBox(-0.5F, -0.7003F, -1.8895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.0524F, -0.0873F, 0.0F));

		PartDefinition cube_r327 = bone2.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(111, 0).addBox(-0.5F, -0.9328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, 0.699F, -0.0956F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r328 = bone2.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(101, 110).addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r329 = bone2.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(96, 110).addBox(-0.9886F, -0.1148F, -0.5722F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.5F, 0.6252F, 0.3661F, 0.1162F, -0.1932F, 0.2455F));

		PartDefinition bone3 = body1.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.4715F, 0.165F, 2.7162F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r330 = bone3.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(106, 78).mirror().addBox(-0.5F, -0.8194F, -1.0406F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, -1.9199F, 0.0F, 0.0F));

		PartDefinition cube_r331 = bone3.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(112, 59).mirror().addBox(-0.5F, 0.4929F, -0.4354F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, -2.3998F, 0.0F, 0.0F));

		PartDefinition cube_r332 = bone3.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(112, 56).mirror().addBox(-0.5F, -0.9962F, 0.8545F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false)
				.texOffs(49, 112).mirror().addBox(-0.5F, -0.9962F, 0.5545F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, -0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r333 = bone3.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(44, 112).mirror().addBox(-0.5F, -0.212F, -0.4243F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, 1.8326F, 0.0F, 0.0F));

		PartDefinition cube_r334 = bone3.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(39, 112).mirror().addBox(-0.5F, -0.3714F, -0.1321F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, -3.098F, 0.0F, 0.0F));

		PartDefinition cube_r335 = bone3.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(61, 106).mirror().addBox(-0.5F, -2.0298F, -0.3249F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, 2.5307F, 0.0F, 0.0F));

		PartDefinition cube_r336 = bone3.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(25, 112).mirror().addBox(-0.5F, -0.475F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(1.0691F, 1.8976F, 2.0865F, -2.4348F, 0.3222F, -0.4341F));

		PartDefinition cube_r337 = bone3.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(32, 99).mirror().addBox(-0.1048F, -0.5051F, -0.0296F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1002F, 1.3661F, -1.2567F, 0.3222F, -0.4341F));

		PartDefinition cube_r338 = bone3.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(20, 112).mirror().addBox(-0.1048F, -1.5986F, -0.7405F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1002F, 1.3661F, -2.7403F, 0.3222F, -0.4341F));

		PartDefinition cube_r339 = bone3.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(99, 8).mirror().addBox(-0.1048F, -0.5233F, -1.9233F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1002F, 1.3661F, 2.6703F, 0.3222F, -0.4341F));

		PartDefinition cube_r340 = bone3.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(111, 78).mirror().addBox(-0.1048F, -0.3689F, -0.896F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1002F, 1.3661F, 2.4608F, 0.3222F, -0.4341F));

		PartDefinition cube_r341 = bone3.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(106, 54).mirror().addBox(-0.0114F, -0.7921F, -1.2523F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6252F, 0.3661F, 2.1233F, 0.1932F, -0.2455F));

		PartDefinition cube_r342 = bone3.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(63, 111).mirror().addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r343 = bone3.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(111, 53).mirror().addBox(-0.5F, -0.5728F, -0.7496F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 4.429F, -1.1353F, 2.0501F, -0.3884F, 0.0179F));

		PartDefinition cube_r344 = bone3.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(111, 50).mirror().addBox(-0.5F, -0.8173F, 0.045F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 4.429F, -1.1353F, -2.8804F, -0.3884F, 0.0179F));

		PartDefinition cube_r345 = bone3.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(67, 98).mirror().addBox(-0.5F, -0.4202F, -0.7769F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 4.429F, -1.1353F, -2.4615F, -0.3884F, 0.0179F));

		PartDefinition cube_r346 = bone3.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(96, 66).mirror().addBox(-0.5F, -0.7544F, -1.577F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 4.429F, -1.1353F, -1.9379F, -0.3884F, 0.0179F));

		PartDefinition cube_r347 = bone3.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(98, 32).mirror().addBox(-0.1196F, -0.7235F, 0.0139F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.1686F, 1.3632F, 0.5289F, -1.3325F, 0.1932F, -0.5073F));

		PartDefinition cube_r348 = bone3.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(98, 28).mirror().addBox(-0.5F, -0.95F, -0.825F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.093F)).mirror(false)
				.texOffs(98, 24).mirror().addBox(-0.5F, -0.45F, -0.825F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(0.6463F, 1.9965F, 0.6158F, -1.9346F, 0.1932F, -0.5073F));

		PartDefinition cube_r349 = bone3.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(14, 98).mirror().addBox(-0.1196F, 0.0548F, 0.0039F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.1686F, 1.3632F, 0.5289F, -1.507F, 0.1932F, -0.5073F));

		PartDefinition cube_r350 = bone3.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(111, 42).mirror().addBox(-0.1F, -0.325F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)).mirror(false), PartPose.offsetAndRotation(-0.4244F, 1.024F, -0.2161F, -0.6487F, 0.0304F, 0.0149F));

		PartDefinition cube_r351 = bone3.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(111, 39).mirror().addBox(-0.1F, -0.5F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.4244F, 1.024F, -0.2161F, -0.9977F, 0.0304F, 0.0149F));

		PartDefinition cube_r352 = bone3.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(111, 36).mirror().addBox(-0.0114F, 0.2024F, -0.0762F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6252F, 0.3661F, -1.027F, 0.1932F, -0.2455F));

		PartDefinition cube_r353 = bone3.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(38, 106).mirror().addBox(-0.5F, -1.9F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.2847F, -0.2251F, -3.2536F, 1.5508F, 0.2606F, -0.0105F));

		PartDefinition cube_r354 = bone3.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(114, 105).mirror().addBox(-0.2673F, -0.6106F, -2.641F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.1047F, 0.2182F, 0.0F));

		PartDefinition cube_r355 = bone3.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(95, 95).mirror().addBox(-0.5F, -0.3003F, -1.2895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.4014F, 0.0873F, 0.0F));

		PartDefinition cube_r356 = bone3.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(101, 82).mirror().addBox(-0.5F, -0.7003F, -1.8895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.0524F, 0.0873F, 0.0F));

		PartDefinition cube_r357 = bone3.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(111, 0).mirror().addBox(-0.5F, -0.9328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.699F, -0.0956F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r358 = bone3.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(101, 110).mirror().addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r359 = bone3.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(96, 110).mirror().addBox(-0.0114F, -0.1148F, -0.5722F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6252F, 0.3661F, 0.1162F, 0.1932F, -0.2455F));

		PartDefinition bone = chest1.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(1.7781F, 0.4275F, 2.6612F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r360 = bone.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(76, 75).addBox(-0.1F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0987F, 3.7103F, -0.2631F, 2.3056F, -0.1362F, 0.4506F));

		PartDefinition cube_r361 = bone.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(89, 29).addBox(-0.5898F, -0.0749F, -0.9806F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.3908F, -0.4928F, -0.3403F, 0.3259F, 0.0876F, -0.4404F));

		PartDefinition cube_r362 = bone.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(89, 24).addBox(-0.5F, 0.5F, -0.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-0.1101F, -1.6666F, 1.7807F, 0.0133F, 0.0851F, -0.4847F));

		PartDefinition cube_r363 = bone.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(0, 100).addBox(-0.5F, 0.4F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(-0.0406F, -1.2335F, 0.1353F, 0.2751F, 0.0851F, -0.4847F));

		PartDefinition cube_r364 = bone.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(93, 99).addBox(-0.5768F, -0.3534F, 0.5223F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(0.3908F, -0.4928F, -0.3403F, 0.1878F, 0.0851F, -0.4847F));

		PartDefinition cube_r365 = bone.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(86, 99).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(1.3987F, 2.4689F, -1.8713F, 0.8501F, 0.1714F, -0.4248F));

		PartDefinition cube_r366 = bone.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(106, 112).addBox(-0.5F, 0.1F, -0.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(1.258F, 2.4098F, -2.4714F, 2.5692F, 0.1714F, -0.4248F));

		PartDefinition cube_r367 = bone.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(99, 106).addBox(-0.5F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.8546F, 1.4289F, -2.2592F, -3.0158F, 0.1714F, -0.4248F));

		PartDefinition cube_r368 = bone.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(99, 78).addBox(-0.5F, -0.775F, -1.325F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(0.3219F, 0.2776F, -2.3222F, -2.7104F, 0.1714F, -0.4248F));

		PartDefinition cube_r369 = bone.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(94, 85).addBox(-0.5F, -1.05F, -0.3F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.3851F, 0.2797F, -1.9947F, -1.0087F, 0.1714F, -0.4248F));

		PartDefinition bone4 = chest1.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.8496F, 0.4275F, 2.6612F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r370 = bone4.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(76, 75).mirror().addBox(-0.9F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0987F, 3.7103F, -0.2631F, 2.3056F, 0.1362F, -0.4506F));

		PartDefinition cube_r371 = bone4.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(89, 29).mirror().addBox(-0.4102F, -0.0749F, -0.9806F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.3908F, -0.4928F, -0.3403F, 0.3259F, -0.0876F, 0.4404F));

		PartDefinition cube_r372 = bone4.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(89, 24).mirror().addBox(-0.5F, 0.5F, -0.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(0.1101F, -1.6666F, 1.7807F, 0.0133F, -0.0851F, 0.4847F));

		PartDefinition cube_r373 = bone4.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(0, 100).mirror().addBox(-0.5F, 0.4F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)).mirror(false), PartPose.offsetAndRotation(0.0406F, -1.2335F, 0.1353F, 0.2751F, -0.0851F, 0.4847F));

		PartDefinition cube_r374 = bone4.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(93, 99).mirror().addBox(-0.4232F, -0.3534F, 0.5223F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)).mirror(false), PartPose.offsetAndRotation(-0.3908F, -0.4928F, -0.3403F, 0.1878F, -0.0851F, 0.4847F));

		PartDefinition cube_r375 = bone4.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(86, 99).mirror().addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(-1.3987F, 2.4689F, -1.8713F, 0.8501F, -0.1714F, 0.4248F));

		PartDefinition cube_r376 = bone4.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(106, 112).mirror().addBox(-0.5F, 0.1F, -0.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-1.258F, 2.4098F, -2.4714F, 2.5692F, -0.1714F, 0.4248F));

		PartDefinition cube_r377 = bone4.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(99, 106).mirror().addBox(-0.5F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.8546F, 1.4289F, -2.2592F, -3.0158F, -0.1714F, 0.4248F));

		PartDefinition cube_r378 = bone4.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(99, 78).mirror().addBox(-0.5F, -0.775F, -1.325F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(-0.3219F, 0.2776F, -2.3222F, -2.7104F, -0.1714F, 0.4248F));

		PartDefinition cube_r379 = bone4.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(94, 85).mirror().addBox(-0.5F, -1.05F, -0.3F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.3851F, 0.2797F, -1.9947F, -1.0087F, -0.1714F, 0.4248F));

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