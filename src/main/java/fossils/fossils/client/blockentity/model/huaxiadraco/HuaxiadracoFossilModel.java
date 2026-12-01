package fossils.fossils.client.blockentity.model.huaxiadraco;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class HuaxiadracoFossilModel extends SkullModelBase {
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

	public HuaxiadracoFossilModel(ModelPart root) {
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

		PartDefinition chest1 = root.addOrReplaceChild("chest1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0357F, -0.9945F, -4.893F, -0.4171F, 0.0F, 0.0F));

		PartDefinition cube_r1 = chest1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(79, 83).addBox(-0.9653F, -2.9561F, -0.3946F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, 1.309F, 0.0F, 0.0F));

		PartDefinition cube_r2 = chest1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(90, 37).addBox(-0.9653F, -2.3461F, -1.9402F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, 0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r3 = chest1.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(90, 34).addBox(-0.9653F, 0.4808F, -2.1438F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, -0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r4 = chest1.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(74, 83).addBox(-0.5F, -1.8F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.0357F, 7.0127F, 3.7666F, -1.8239F, 0.0F, 0.0F));

		PartDefinition cube_r5 = chest1.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(90, 31).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.0357F, 7.4133F, 5.3156F, -1.693F, 0.0F, 0.0F));

		PartDefinition cube_r6 = chest1.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(64, 58).addBox(-0.9653F, -1.7204F, -0.9137F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, -1.8675F, 0.0F, 0.0F));

		PartDefinition cube_r7 = chest1.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(69, 83).addBox(-0.9653F, -0.772F, -1.7458F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r8 = chest1.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(83, 58).mirror().addBox(-4.2026F, -1.8495F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.1137F, 0.37F, -1.5042F));

		PartDefinition cube_r9 = chest1.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(82, 9).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.286F, 0.2633F, -0.9637F));

		PartDefinition cube_r10 = chest1.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(59, 52).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.4144F, 0.0642F, -0.4489F));

		PartDefinition cube_r11 = chest1.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(75, 24).mirror().addBox(-0.4155F, -0.711F, -1.5398F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.501F, 5.7206F, 2.5718F, -0.4188F, -0.2805F, 0.1226F));

		PartDefinition cube_r12 = chest1.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(90, 16).mirror().addBox(-0.397F, -1.1983F, -0.3508F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.501F, 5.7206F, 2.5718F, 0.1155F, -0.3991F, -1.134F));

		PartDefinition cube_r13 = chest1.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(90, 19).mirror().addBox(-0.3842F, -0.4208F, -1.1798F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.501F, 5.7206F, 2.5718F, -0.8437F, -0.5654F, -1.224F));

		PartDefinition cube_r14 = chest1.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(75, 28).mirror().addBox(-1.2843F, -0.4511F, 0.293F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false)
				.texOffs(35, 75).mirror().addBox(-1.2843F, -0.4511F, 1.593F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.501F, 5.7206F, 2.5718F, -0.2826F, 0.1758F, 0.5422F));

		PartDefinition cube_r15 = chest1.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(35, 75).addBox(0.2843F, -0.4511F, 1.593F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F))
				.texOffs(75, 28).addBox(0.2843F, -0.4511F, 0.293F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, -0.2826F, -0.1758F, -0.5422F));

		PartDefinition cube_r16 = chest1.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(53, 42).addBox(-1.4653F, -0.6898F, 0.293F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, -0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r17 = chest1.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(90, 19).addBox(-0.6158F, -0.4208F, -1.1798F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, -0.8437F, 0.5654F, 1.224F));

		PartDefinition cube_r18 = chest1.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(90, 16).addBox(-0.603F, -1.1983F, -0.3508F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, 0.1155F, 0.3991F, 1.134F));

		PartDefinition cube_r19 = chest1.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(75, 24).addBox(-0.5845F, -0.711F, -1.5398F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, -0.4188F, 0.2805F, -0.1226F));

		PartDefinition cube_r20 = chest1.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(19, 73).addBox(-0.0357F, -0.9F, -1.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1684F, 1.8969F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r21 = chest1.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(59, 52).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.4144F, -0.0642F, 0.4489F));

		PartDefinition cube_r22 = chest1.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(82, 9).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.286F, -0.2633F, 0.9637F));

		PartDefinition cube_r23 = chest1.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(83, 58).addBox(2.2026F, -1.8495F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.1137F, -0.37F, 1.5042F));

		PartDefinition cube_r24 = chest1.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(72, 71).addBox(-0.5357F, -0.3123F, 0.6852F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.4212F, -0.7096F, 0.1047F, 0.0F, 0.0F));

		PartDefinition neck1 = chest1.addOrReplaceChild("neck1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.4982F, -0.0053F, 0.6283F, 0.0F, 0.0F));

		PartDefinition cube_r25 = neck1.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(9, 56).addBox(-0.0357F, -1.1317F, 0.0483F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4136F, -0.9511F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r26 = neck1.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(5, 91).addBox(-0.5357F, -0.9F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4445F, -0.5867F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck5 = neck1.addOrReplaceChild("neck5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.4445F, -0.9867F, 0.0876F, -0.0869F, -0.0076F));

		PartDefinition cube_r27 = neck5.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(80, 12).addBox(-0.0357F, -0.7F, 0.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.777F, -2.4366F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r28 = neck5.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(18, 58).addBox(-0.5357F, -0.9F, -3.3F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.4F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck = neck5.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1858F, -2.7405F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r29 = neck.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(59, 29).addBox(-0.5357F, -0.8258F, -3.0016F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1044F, -0.0591F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r30 = neck.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(36, 60).addBox(-0.0357F, -0.9F, -0.9F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.3475F, -1.2722F, -0.1571F, 0.0F, 0.0F));

		PartDefinition neck2 = neck.addOrReplaceChild("neck2", CubeListBuilder.create().texOffs(63, 5).addBox(-0.5357F, -0.8178F, -2.9187F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.6562F, -3.0807F, -0.6016F, -0.072F, 0.0494F));

		PartDefinition cube_r31 = neck2.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(7, 79).addBox(0.0F, -0.3F, -0.6F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -1.3696F, -1.6769F, 0.1658F, 0.0F, 0.0F));

		PartDefinition neck3 = neck2.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0359F, -0.2899F, -2.5644F, -0.5056F, -0.1147F, 0.0633F));

		PartDefinition cube_r32 = neck3.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(80, 16).addBox(0.0F, -1.1F, -0.8F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -0.2966F, -1.3168F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r33 = neck3.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(59, 47).addBox(-0.5357F, -0.3F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -0.198F, -0.4517F, -0.0873F, 0.0F, 0.0F));

		PartDefinition neck4 = neck3.addOrReplaceChild("neck4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.2256F, -2.8377F, 0.2094F, 0.0F, 0.0F));

		PartDefinition cube_r34 = neck4.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(13, 43).addBox(0.0F, -0.7F, -3.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(54, 78).addBox(0.0F, -0.5F, -1.6F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -1.7486F, -0.6445F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r35 = neck4.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(17, 39).addBox(-0.5357F, -0.3F, -10.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.0F, -0.2033F, 5.5443F, -0.0873F, 0.0F, 0.0F));

		PartDefinition head = neck4.addOrReplaceChild("head", CubeListBuilder.create().texOffs(78, 55).addBox(-0.5357F, -3.0634F, 0.5196F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.159F)), PartPose.offsetAndRotation(0.0F, -0.8551F, -3.9424F, 2.5093F, -0.4057F, -0.1917F));

		PartDefinition cube_r36 = head.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(39, 16).addBox(-0.5F, -0.3F, -2.6F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.5357F, 0.7989F, -3.2843F, -1.7191F, 0.0F, 0.0F));

		PartDefinition cube_r37 = head.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(53, 70).addBox(-0.5F, -2.5F, 0.1F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.5357F, -2.1647F, 0.4321F, -2.4347F, 0.0F, 0.0F));

		PartDefinition cube_r38 = head.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(72, 6).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.0357F, -0.9434F, 0.2218F, 1.405F, 0.0F, 0.0F));

		PartDefinition cube_r39 = head.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(0, 50).addBox(-1.0F, -0.1F, 0.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.0357F, -0.0066F, 0.1042F, 3.0543F, 0.0F, 0.0F));

		PartDefinition cube_r40 = head.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(0, 62).addBox(-1.0F, 0.5F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.0357F, -2.8482F, -2.6614F, 0.6021F, 0.0F, 0.0F));

		PartDefinition cube_r41 = head.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(78, 60).addBox(-1.0F, -1.125F, -0.55F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.0357F, -1.3056F, -3.9364F, -1.4923F, 0.0F, 0.0F));

		PartDefinition cube_r42 = head.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(46, 61).addBox(-1.0F, -0.7F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.0357F, -1.964F, 0.1177F, -1.9722F, 0.0F, 0.0F));

		PartDefinition cube_r43 = head.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(9, 61).addBox(-1.0F, -1.0F, -1.075F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -2.5053F, -0.6013F, -0.7069F, 0.0F, 0.0F));

		PartDefinition cube_r44 = head.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(0, 34).addBox(-0.5F, -0.7071F, -6.739F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(-0.0357F, -5.195F, -8.3135F, -0.9207F, 0.0F, 0.0F));

		PartDefinition cube_r45 = head.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(55, 60).addBox(-0.5F, -0.7071F, -2.739F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(-0.0357F, -3.4196F, -6.5535F, -0.7898F, 0.0F, 0.0F));

		PartDefinition cube_r46 = head.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(48, 48).addBox(-0.5F, -0.4856F, -3.7996F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(-0.0357F, -1.563F, -3.5264F, -0.6152F, 0.0F, 0.0F));

		PartDefinition cube_r47 = head.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(34, 65).addBox(-0.5F, -0.35F, -2.75F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.158F)), PartPose.offsetAndRotation(-0.0357F, -1.1134F, 3.3696F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r48 = head.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(47, 84).addBox(-0.5F, -0.175F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, -0.9116F, 4.8526F, -1.9024F, 0.0F, 0.0F));

		PartDefinition cube_r49 = head.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(79, 66).addBox(-0.5F, -0.175F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, -0.5727F, 6.5185F, -1.7715F, 0.0F, 0.0F));

		PartDefinition cube_r50 = head.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(62, 69).addBox(-0.5F, -0.775F, -1.45F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(23, 70).addBox(-0.5F, -0.175F, -0.85F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, 0.0128F, 4.8752F, -1.6057F, 0.0F, 0.0F));

		PartDefinition cube_r51 = head.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(79, 79).addBox(-0.5F, -1.1F, -0.475F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, -0.2255F, 1.6375F, -0.9948F, 0.0F, 0.0F));

		PartDefinition cube_r52 = head.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(74, 79).addBox(-0.5F, -0.175F, -0.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.158F)), PartPose.offsetAndRotation(-0.0357F, -0.7565F, 2.9009F, -1.4312F, 0.0F, 0.0F));

		PartDefinition cube_r53 = head.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(79, 70).addBox(-0.5F, -0.175F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.158F)), PartPose.offsetAndRotation(-0.0357F, -0.1353F, 6.5688F, -1.4835F, 0.0F, 0.0F));

		PartDefinition cube_r54 = head.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(67, 69).addBox(-0.5F, -2.175F, -0.75F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(-0.0357F, -0.5579F, 8.2184F, -1.3788F, 0.0F, 0.0F));

		PartDefinition cube_r55 = head.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(64, 79).addBox(-0.5F, -0.175F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(-0.0357F, -0.5579F, 8.2184F, -1.5795F, 0.0F, 0.0F));

		PartDefinition cube_r56 = head.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(59, 79).addBox(-0.5F, -0.175F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, -0.7648F, 9.6031F, -1.4224F, 0.0F, 0.0F));

		PartDefinition cube_r57 = head.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(69, 79).addBox(-0.5F, -0.1009F, -0.5816F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(-0.0357F, -2.0518F, 12.1097F, -1.0996F, 0.0F, 0.0F));

		PartDefinition cube_r58 = head.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(78, 50).addBox(-0.5F, -0.1259F, -0.1816F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.0357F, -2.0518F, 12.1097F, -1.3177F, 0.0F, 0.0F));

		PartDefinition cube_r59 = head.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(64, 52).addBox(-0.5F, -0.15F, -1.825F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.0357F, -3.2586F, 1.5109F, 1.0297F, 0.0F, 0.0F));

		PartDefinition cube_r60 = head.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(42, 77).addBox(-0.5F, -1.4F, -1.3F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(72, 0).addBox(-0.5F, -2.0F, -0.6F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -3.6591F, 0.6417F, 0.9163F, 0.0F, 0.0F));

		PartDefinition cube_r61 = head.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(48, 66).addBox(-0.5F, -0.15F, -0.825F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.0357F, -7.8656F, -3.5793F, 0.7941F, 0.0F, 0.0F));

		PartDefinition cube_r62 = head.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(10, 84).addBox(-0.5F, -0.15F, -0.825F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -8.8768F, -4.9458F, 0.9338F, 0.0F, 0.0F));

		PartDefinition cube_r63 = head.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(15, 84).addBox(-0.5F, -0.35F, -0.425F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -9.7902F, -6.3796F, 0.7418F, 0.0F, 0.0F));

		PartDefinition cube_r64 = head.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(5, 84).addBox(-0.5F, -0.15F, -0.825F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -9.7902F, -6.3796F, 1.0036F, 0.0F, 0.0F));

		PartDefinition cube_r65 = head.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(82, 24).addBox(-0.5F, -3.85F, -0.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -8.3332F, -4.8523F, 1.1345F, 0.0F, 0.0F));

		PartDefinition cube_r66 = head.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(39, 8).addBox(-0.5F, -1.0F, -3.4F, 1.0F, 2.0F, 5.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.0357F, -10.8379F, -11.0741F, 3.0892F, 0.0F, 0.0F));

		PartDefinition cube_r67 = head.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(50, 90).addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.0357F, -14.0099F, -8.9758F, 1.9373F, 0.0F, 0.0F));

		PartDefinition cube_r68 = head.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(90, 40).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(-0.0357F, -13.9916F, -8.276F, 3.1154F, 0.0F, 0.0F));

		PartDefinition cube_r69 = head.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(68, 75).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.0357F, -13.1674F, -6.7892F, 2.6354F, 0.0F, 0.0F));

		PartDefinition cube_r70 = head.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(84, 0).addBox(-0.5F, -1.8F, 0.425F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(-0.0357F, -12.1287F, -8.4547F, 2.5918F, 0.0F, 0.0F));

		PartDefinition cube_r71 = head.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(46, 54).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.0357F, -12.6812F, -6.2856F, -1.6406F, 0.0F, 0.0F));

		PartDefinition cube_r72 = head.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(75, 75).addBox(-0.5F, -0.05F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(-0.0357F, -11.3843F, -6.3763F, -1.2915F, 0.0F, 0.0F));

		PartDefinition cube_r73 = head.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(55, 90).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(-0.0357F, -13.1674F, -6.7892F, -2.3387F, 0.0F, 0.0F));

		PartDefinition cube_r74 = head.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(54, 0).addBox(-0.5F, -1.525F, -1.575F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(-0.0357F, -12.1287F, -8.4547F, 2.9409F, 0.0F, 0.0F));

		PartDefinition cube_r75 = head.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(42, 71).addBox(-0.5F, -5.7446F, -0.2077F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(-0.0357F, -12.3287F, -17.5577F, -1.693F, 0.0F, 0.0F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0014F, 0.0589F, -3.8427F, -0.6187F, -0.0006F, -0.0013F));

		PartDefinition cube_r76 = jaw.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(85, 41).mirror().addBox(-0.0748F, 0.4419F, -0.1088F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(85, 63).mirror().addBox(-0.0748F, 1.1419F, -0.1088F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.9828F, 0.7918F, -2.5915F, 1.7028F, -0.0289F, -0.0046F));

		PartDefinition cube_r77 = jaw.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(85, 60).mirror().addBox(-0.093F, -0.1653F, -0.8597F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.9828F, -0.0082F, -2.0915F, 0.1189F, -0.0293F, -0.0002F));

		PartDefinition cube_r78 = jaw.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(71, 55).mirror().addBox(-0.1104F, -0.1249F, -2.3586F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.9828F, -0.0082F, -2.0915F, 0.0621F, -0.0638F, 0.0051F));

		PartDefinition cube_r79 = jaw.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(71, 59).mirror().addBox(-0.1104F, -0.1635F, -4.0587F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9828F, -0.0082F, -2.0915F, 0.0795F, -0.0638F, 0.0051F));

		PartDefinition cube_r80 = jaw.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(71, 63).mirror().addBox(-0.9746F, -0.1447F, -1.8578F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(0.1172F, 0.2918F, -5.6915F, 0.0054F, -0.0639F, 0.0043F));

		PartDefinition cube_r81 = jaw.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(85, 35).mirror().addBox(-0.9554F, -0.1447F, -2.1589F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(0.1172F, 0.2918F, -5.6915F, 0.0054F, -0.0466F, 0.0019F));

		PartDefinition cube_r82 = jaw.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(17, 80).mirror().addBox(-0.5F, -0.15F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.1517F, 0.1695F, -12.3725F, 0.3501F, -0.0198F, 0.0054F));

		PartDefinition cube_r83 = jaw.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(80, 20).mirror().addBox(-0.6665F, -0.8746F, 5.3706F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.156F)).mirror(false), PartPose.offsetAndRotation(0.1172F, 1.4418F, -17.8915F, 0.097F, -0.0198F, 0.0054F));

		PartDefinition cube_r84 = jaw.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(80, 36).mirror().addBox(-0.159F, -0.159F, -0.159F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.159F)).mirror(false), PartPose.offsetAndRotation(-0.5034F, 0.1289F, -11.8228F, 0.0621F, -0.0198F, 0.0054F));

		PartDefinition cube_r85 = jaw.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(64, 64).mirror().addBox(-0.143F, -0.143F, -1.857F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.5166F, 0.0865F, -11.1422F, 1.5195F, -0.0198F, 0.0054F));

		PartDefinition cube_r86 = jaw.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(80, 40).mirror().addBox(-0.8928F, -3.852F, -0.8521F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false)
				.texOffs(85, 11).mirror().addBox(-0.8928F, -3.852F, -1.5521F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.156F)).mirror(false), PartPose.offsetAndRotation(0.1172F, 0.2918F, -5.6915F, 1.5719F, -0.0204F, 0.0015F));

		PartDefinition cube_r87 = jaw.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(0, 72).mirror().addBox(-0.6522F, -0.3311F, -0.1201F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(0.068F, 1.7418F, -15.647F, 0.3501F, -0.0213F, -0.0027F));

		PartDefinition cube_r88 = jaw.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(27, 60).mirror().addBox(-0.6523F, -0.2076F, -0.3151F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.156F)).mirror(false), PartPose.offsetAndRotation(0.1172F, 2.2418F, -17.8915F, 0.2716F, -0.0213F, -0.0027F));

		PartDefinition cube_r89 = jaw.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(27, 65).mirror().addBox(-0.5F, -1.275F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.149F)).mirror(false), PartPose.offsetAndRotation(-0.1508F, 2.2054F, -12.4437F, -0.3044F, -0.0206F, 0.0022F));

		PartDefinition cube_r90 = jaw.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(85, 38).mirror().addBox(-0.077F, 1.1684F, -1.5384F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.9828F, 0.7918F, -2.5915F, 2.3922F, -0.0291F, -0.0021F));

		PartDefinition cube_r91 = jaw.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(41, 54).mirror().addBox(-0.077F, -3.4467F, -0.605F, 1.0F, 9.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9828F, 0.7918F, -2.5915F, -1.4475F, -0.0291F, -0.0021F));

		PartDefinition cube_r92 = jaw.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(85, 32).mirror().addBox(-0.9571F, 0.1216F, -2.3305F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false)
				.texOffs(85, 19).mirror().addBox(-0.9571F, 0.1216F, -3.0305F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(0.1172F, 0.2918F, -5.6915F, 0.2104F, -0.0464F, 0.0044F));

		PartDefinition cube_r93 = jaw.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(22, 82).mirror().addBox(-0.9571F, -1.4737F, -3.6904F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(0.1172F, 0.2918F, -5.6915F, 0.4286F, -0.0464F, 0.0044F));

		PartDefinition cube_r94 = jaw.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(27, 7).mirror().addBox(-0.6613F, 0.1791F, 2.7016F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.0314F, 1.2491F, -3.7105F, 0.0607F, -0.0525F, 0.005F));

		PartDefinition cube_r95 = jaw.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(24, 12).mirror().addBox(-0.2306F, -0.1171F, -1.1202F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.0314F, 1.2491F, -3.7105F, -0.0428F, -0.2092F, -0.0047F));

		PartDefinition cube_r96 = jaw.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(90, 62).mirror().addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-0.1399F, 0.4096F, -13.0299F, -1.0462F, -0.0198F, 0.0054F));

		PartDefinition cube_r97 = jaw.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(65, 90).mirror().addBox(-0.5F, -0.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(84, 82).mirror().addBox(-0.5F, -0.95F, -0.25F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.147F)).mirror(false), PartPose.offsetAndRotation(-0.1401F, 1.3661F, -13.2851F, -1.1334F, -0.0198F, 0.0054F));

		PartDefinition cube_r98 = jaw.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(70, 90).mirror().addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-0.134F, 1.8315F, -13.217F, -1.7443F, -0.0206F, 0.0022F));

		PartDefinition cube_r99 = jaw.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(75, 90).mirror().addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.144F)).mirror(false), PartPose.offsetAndRotation(-0.1195F, 1.7106F, -13.9064F, 3.0117F, -0.0206F, 0.0022F));

		PartDefinition cube_r100 = jaw.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(0, 91).mirror().addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.147F)).mirror(false)
				.texOffs(91, 3).mirror().addBox(-0.5F, -1.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.144F)).mirror(false), PartPose.offsetAndRotation(-0.105F, 1.62F, -14.6003F, 1.5282F, -0.0206F, 0.0022F));

		PartDefinition cube_r101 = jaw.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(26, 78).mirror().addBox(-0.144F, -0.856F, -1.856F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.144F)).mirror(false), PartPose.offsetAndRotation(-0.5217F, 3.0155F, -11.8087F, -1.657F, -0.0206F, 0.0022F));

		PartDefinition cube_r102 = jaw.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(0, 56).mirror().addBox(-0.144F, -0.156F, -2.856F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.149F)).mirror(false), PartPose.offsetAndRotation(-0.5362F, 3.0757F, -11.1115F, -2.7479F, -0.0206F, 0.0022F));

		PartDefinition cube_r103 = jaw.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(84, 78).mirror().addBox(-0.8928F, -1.952F, -0.8521F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.156F)).mirror(false), PartPose.offsetAndRotation(0.1581F, 0.2939F, -7.6911F, 1.502F, -0.0204F, 0.0015F));

		PartDefinition cube_r104 = jaw.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(24, 12).addBox(0.2306F, -0.1171F, -1.1202F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0372F, 1.2491F, -3.7105F, -0.0428F, 0.2092F, 0.0047F));

		PartDefinition cube_r105 = jaw.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(27, 7).addBox(0.6613F, 0.1791F, 2.7016F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0372F, 1.2491F, -3.7105F, 0.0607F, 0.0525F, -0.005F));

		PartDefinition cube_r106 = jaw.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(22, 82).addBox(-0.0429F, -1.4737F, -3.6904F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(-0.1859F, 0.2918F, -5.6915F, 0.4286F, 0.0464F, -0.0044F));

		PartDefinition cube_r107 = jaw.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(85, 19).addBox(-0.0429F, 0.1216F, -3.0305F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F))
				.texOffs(85, 32).addBox(-0.0429F, 0.1216F, -2.3305F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(-0.1859F, 0.2918F, -5.6915F, 0.2104F, 0.0464F, -0.0044F));

		PartDefinition cube_r108 = jaw.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(41, 54).addBox(-0.923F, -3.4467F, -0.605F, 1.0F, 9.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -2.5915F, -1.4475F, 0.0291F, 0.0021F));

		PartDefinition cube_r109 = jaw.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(85, 38).addBox(-0.923F, 1.1684F, -1.5384F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -2.5915F, 2.3922F, 0.0291F, 0.0021F));

		PartDefinition cube_r110 = jaw.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(91, 3).addBox(-0.5F, -1.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.144F))
				.texOffs(0, 91).addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.147F)), PartPose.offsetAndRotation(0.0363F, 1.62F, -14.6003F, 1.5282F, 0.0206F, -0.0022F));

		PartDefinition cube_r111 = jaw.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(75, 90).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.144F)), PartPose.offsetAndRotation(0.0508F, 1.7106F, -13.9064F, 3.0117F, 0.0206F, -0.0022F));

		PartDefinition cube_r112 = jaw.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(70, 90).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(0.0653F, 1.8315F, -13.217F, -1.7443F, 0.0206F, -0.0022F));

		PartDefinition cube_r113 = jaw.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(0, 56).addBox(-0.856F, -0.156F, -2.856F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.149F)), PartPose.offsetAndRotation(0.4675F, 3.0757F, -11.1115F, -2.7479F, 0.0206F, -0.0022F));

		PartDefinition cube_r114 = jaw.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(26, 78).addBox(-0.856F, -0.856F, -1.856F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.144F)), PartPose.offsetAndRotation(0.453F, 3.0155F, -11.8087F, -1.657F, 0.0206F, -0.0022F));

		PartDefinition cube_r115 = jaw.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(27, 65).addBox(-0.5F, -1.275F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.149F)), PartPose.offsetAndRotation(0.0821F, 2.2054F, -12.4437F, -0.3044F, 0.0206F, -0.0022F));

		PartDefinition cube_r116 = jaw.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(27, 60).addBox(-0.3477F, -0.2076F, -0.3151F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(-0.1859F, 2.2418F, -17.8915F, 0.2716F, 0.0213F, 0.0027F));

		PartDefinition cube_r117 = jaw.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(0, 72).addBox(-0.3478F, -0.3311F, -0.1201F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.1367F, 1.7418F, -15.647F, 0.3501F, 0.0213F, 0.0027F));

		PartDefinition cube_r118 = jaw.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(84, 78).addBox(-0.1072F, -1.952F, -0.8521F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(-0.2268F, 0.2939F, -7.6911F, 1.502F, 0.0204F, -0.0015F));

		PartDefinition cube_r119 = jaw.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(85, 11).addBox(-0.1072F, -3.852F, -1.5521F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.156F))
				.texOffs(80, 40).addBox(-0.1072F, -3.852F, -0.8521F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.1859F, 0.2918F, -5.6915F, 1.5719F, 0.0204F, -0.0015F));

		PartDefinition cube_r120 = jaw.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(64, 64).addBox(-0.857F, -0.143F, -1.857F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.4479F, 0.0865F, -11.1422F, 1.5195F, 0.0198F, -0.0054F));

		PartDefinition cube_r121 = jaw.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(80, 36).addBox(-0.841F, -0.159F, -0.159F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.159F)), PartPose.offsetAndRotation(0.4347F, 0.1289F, -11.8228F, 0.0621F, 0.0198F, -0.0054F));

		PartDefinition cube_r122 = jaw.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(80, 20).addBox(-0.3335F, -0.8746F, 5.3706F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.156F)), PartPose.offsetAndRotation(-0.1859F, 1.4418F, -17.8915F, 0.097F, 0.0198F, -0.0054F));

		PartDefinition cube_r123 = jaw.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(84, 82).addBox(-0.5F, -0.95F, -0.25F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.147F))
				.texOffs(65, 90).addBox(-0.5F, -0.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.0714F, 1.3661F, -13.2851F, -1.1334F, 0.0198F, -0.0054F));

		PartDefinition cube_r124 = jaw.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(90, 62).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(0.0712F, 0.4096F, -13.0299F, -1.0462F, 0.0198F, -0.0054F));

		PartDefinition cube_r125 = jaw.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(17, 80).addBox(-0.5F, -0.15F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.083F, 0.1695F, -12.3725F, 0.3501F, 0.0198F, -0.0054F));

		PartDefinition cube_r126 = jaw.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(85, 63).addBox(-0.9252F, 1.1419F, -0.1088F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F))
				.texOffs(85, 41).addBox(-0.9252F, 0.4419F, -0.1088F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, 0.7918F, -2.5915F, 1.7028F, 0.0289F, 0.0046F));

		PartDefinition cube_r127 = jaw.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(85, 35).addBox(-0.0446F, -0.1447F, -2.1589F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.1859F, 0.2918F, -5.6915F, 0.0054F, 0.0466F, -0.0019F));

		PartDefinition cube_r128 = jaw.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(71, 63).addBox(-0.0255F, -0.1447F, -1.8578F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.1859F, 0.2918F, -5.6915F, 0.0054F, 0.0639F, -0.0043F));

		PartDefinition cube_r129 = jaw.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(71, 59).addBox(-0.8896F, -0.1635F, -4.0587F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9141F, -0.0082F, -2.0915F, 0.0795F, 0.0638F, -0.0051F));

		PartDefinition cube_r130 = jaw.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(71, 55).addBox(-0.8896F, -0.1249F, -2.3586F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.9141F, -0.0082F, -2.0915F, 0.0621F, 0.0638F, -0.0051F));

		PartDefinition cube_r131 = jaw.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(85, 60).addBox(-0.907F, -0.1653F, -0.8597F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.9141F, -0.0082F, -2.0915F, 0.1189F, 0.0293F, 0.0002F));

		PartDefinition leftFace = head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3693F, -10.615F, -35.8902F, 0.0F, 0.0175F, 0.0F));

		PartDefinition cube_r132 = leftFace.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(60, 90).addBox(-0.5F, -0.9F, 0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F))
				.texOffs(37, 82).addBox(-0.5F, -1.9F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.3522F, 9.6513F, 35.0515F, 1.6232F, -0.0262F, 0.0F));

		PartDefinition cube_r133 = leftFace.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(32, 82).addBox(-0.4483F, -0.581F, 0.2137F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.093F)), PartPose.offsetAndRotation(0.3083F, 8.4276F, 34.4441F, 0.2269F, -0.0262F, 0.0F));

		PartDefinition cube_r134 = leftFace.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(62, 87).addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.3165F, 8.9267F, 36.4139F, -0.8203F, -0.0262F, 0.0F));

		PartDefinition cube_r135 = leftFace.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(10, 91).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.3011F, 8.1816F, 36.6975F, -1.946F, -0.0262F, 0.0F));

		PartDefinition cube_r136 = leftFace.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(57, 87).addBox(-0.4483F, -0.716F, -1.9184F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.2983F, 8.6229F, 34.8282F, -2.5831F, -0.0262F, 0.0F));

		PartDefinition cube_r137 = leftFace.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(52, 87).addBox(-0.3983F, -0.0106F, -0.9364F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F))
				.texOffs(87, 44).addBox(-0.6733F, -0.0106F, -0.9364F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.15F)), PartPose.offsetAndRotation(0.2983F, 8.6229F, 34.8282F, 2.6442F, -0.0262F, 0.0F));

		PartDefinition cube_r138 = leftFace.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(40, 87).addBox(-0.4483F, 0.8504F, -0.6258F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.2983F, 8.6229F, 34.8282F, 2.522F, -0.0262F, 0.0F));

		PartDefinition cube_r139 = leftFace.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(90, 59).addBox(-0.5F, -0.3F, -3.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(63, 0).addBox(-0.5F, -0.3F, -2.7F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.55F, 9.7801F, 36.4832F, 0.048F, 0.0F, 0.0F));

		PartDefinition cube_r140 = leftFace.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(87, 28).addBox(-0.5F, -0.356F, -0.2669F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.55F, 10.1652F, 36.2773F, 0.8639F, 0.0F, 0.0F));

		PartDefinition cube_r141 = leftFace.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(87, 25).addBox(-0.5F, -0.1705F, -0.5535F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F))
				.texOffs(87, 22).addBox(-0.5F, -0.4705F, -0.5535F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F))
				.texOffs(82, 28).addBox(-0.5F, -2.2705F, -0.5535F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.298F))
				.texOffs(84, 86).addBox(-0.5F, -0.8705F, -0.5535F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.55F, 10.1652F, 36.2773F, 1.5184F, 0.0F, 0.0F));

		PartDefinition cube_r142 = leftFace.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(62, 34).addBox(-0.4902F, -0.3092F, -0.1678F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.194F)), PartPose.offsetAndRotation(0.0272F, -1.8627F, 18.3867F, -0.3515F, -0.0113F, -0.0661F));

		PartDefinition cube_r143 = leftFace.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(52, 8).addBox(-0.5F, -0.6F, -3.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.0712F, -0.8394F, 21.3444F, -0.238F, -0.0113F, -0.0661F));

		PartDefinition cube_r144 = leftFace.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(19, 76).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.199F))
				.texOffs(55, 54).addBox(-0.5F, -0.2F, 0.8F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.194F)), PartPose.offsetAndRotation(0.0478F, -1.039F, 22.2414F, -0.0809F, -0.0113F, -0.0661F));

		PartDefinition cube_r145 = leftFace.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(64, 20).addBox(-0.4901F, -1.1838F, 1.2063F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F))
				.texOffs(30, 39).addBox(-0.4901F, -0.5838F, -0.3937F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.0726F, -0.8061F, 20.5412F, -0.4736F, -0.0113F, -0.0661F));

		PartDefinition cube_r146 = leftFace.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(64, 15).addBox(-0.7036F, -2.823F, -10.526F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.3842F, 1.8121F, 25.118F, 2.5822F, -0.0318F, -0.0687F));

		PartDefinition cube_r147 = leftFace.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(47, 78).addBox(-0.7036F, -1.8619F, -8.1881F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.3842F, 1.8121F, 25.118F, 2.4601F, -0.0318F, -0.0687F));

		PartDefinition cube_r148 = leftFace.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(0, 76).addBox(-0.7036F, -1.0202F, -6.7541F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.3842F, 1.8121F, 25.118F, 2.3292F, -0.0318F, -0.0687F));

		PartDefinition cube_r149 = leftFace.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(17, 34).addBox(-0.698F, -0.676F, -5.203F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.3842F, 1.8121F, 25.118F, 2.2594F, -0.0342F, -0.0689F));

		PartDefinition cube_r150 = leftFace.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(28, 70).addBox(-0.5F, -0.5F, -0.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.1654F, 1.4595F, 24.7945F, 2.4586F, -0.0125F, -0.0689F));

		PartDefinition cube_r151 = leftFace.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(68, 30).addBox(-0.698F, -0.5241F, -1.0131F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.3842F, 1.8121F, 25.118F, 2.242F, -0.0342F, -0.0689F));

		PartDefinition cube_r152 = leftFace.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(68, 47).addBox(-0.698F, -0.2322F, -1.0811F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.3842F, 1.8121F, 25.118F, 1.9104F, -0.0342F, -0.0689F));

		PartDefinition cube_r153 = leftFace.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(72, 67).addBox(-0.698F, -0.4648F, -2.6354F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.3842F, 1.8121F, 25.118F, 2.1722F, -0.0342F, -0.0689F));

		PartDefinition cube_r154 = leftFace.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(35, 86).addBox(-0.4483F, 0.2654F, 0.8548F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.2983F, 8.6229F, 34.8282F, -2.1991F, -0.0262F, 0.0F));

		PartDefinition cube_r155 = leftFace.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(30, 86).addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.363F, 8.9653F, 34.3798F, -0.9338F, -0.0262F, 0.0F));

		PartDefinition cube_r156 = leftFace.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(25, 86).addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.3635F, 7.9147F, 34.2861F, 0.8116F, -0.0262F, 0.0F));

		PartDefinition cube_r157 = leftFace.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(20, 86).addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.3479F, 7.4098F, 34.9087F, 2.2515F, -0.0255F, -0.0033F));

		PartDefinition cube_r158 = leftFace.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(86, 4).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.329F, 7.0654F, 35.6305F, -2.6965F, -0.0262F, 0.0F));

		PartDefinition cube_r159 = leftFace.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(27, 82).addBox(-0.6934F, 5.0989F, 3.5683F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.0272F, -1.8627F, 18.3867F, 0.7042F, 0.0085F, -0.1268F));

		PartDefinition cube_r160 = leftFace.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(55, 65).addBox(-0.6934F, 6.0983F, -1.0636F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.29F)), PartPose.offsetAndRotation(0.0272F, -1.8627F, 18.3867F, 1.2278F, 0.0085F, -0.1268F));

		PartDefinition cube_r161 = leftFace.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(16, 68).addBox(-0.7694F, -0.307F, -0.4283F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.302F)), PartPose.offsetAndRotation(0.4601F, 0.3982F, 26.3062F, 1.5029F, -0.0953F, -0.1273F));

		PartDefinition cube_r162 = leftFace.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(90, 56).addBox(-1.0F, 0.0F, 0.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F))
				.texOffs(77, 0).addBox(-1.0F, 0.0F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.7072F, 7.3006F, 35.8991F, -0.5197F, 0.5034F, 0.721F));

		PartDefinition cube_r163 = leftFace.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(84, 70).addBox(-0.7694F, 4.6104F, 1.0508F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.302F)), PartPose.offsetAndRotation(0.4601F, 0.3982F, 26.3062F, 0.892F, -0.0953F, -0.1273F));

		PartDefinition cube_r164 = leftFace.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(85, 15).addBox(-0.7694F, 3.3443F, 0.6162F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.302F)), PartPose.offsetAndRotation(0.4601F, 0.3982F, 26.3062F, 0.9793F, -0.0953F, -0.1273F));

		PartDefinition cube_r165 = leftFace.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(84, 66).addBox(-0.7694F, 2.0452F, 0.2935F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.302F)), PartPose.offsetAndRotation(0.4601F, 0.3982F, 26.3062F, 1.0665F, -0.0953F, -0.1273F));

		PartDefinition cube_r166 = leftFace.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(0, 67).addBox(-0.7694F, 0.782F, -0.1288F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.302F)), PartPose.offsetAndRotation(0.4601F, 0.3982F, 26.3062F, 1.2411F, -0.0953F, -0.1273F));

		PartDefinition cube_r167 = leftFace.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(64, 44).addBox(-3.0F, -1.1F, -0.35F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.496F, 9.6962F, 37.1825F, -2.3596F, 1.2178F, 0.6109F));

		PartDefinition cube_r168 = leftFace.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(68, 25).addBox(-0.5F, -1.0F, -0.975F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.302F)), PartPose.offsetAndRotation(0.1284F, -0.0515F, 25.9791F, 1.7514F, 0.0085F, -0.1268F));

		PartDefinition rightFace = head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2979F, -10.615F, -35.8902F, 0.0F, -0.0175F, 0.0F));

		PartDefinition cube_r169 = rightFace.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(60, 90).mirror().addBox(-0.5F, -0.9F, 0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)).mirror(false)
				.texOffs(37, 82).mirror().addBox(-0.5F, -1.9F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(-0.3522F, 9.6513F, 35.0515F, 1.6232F, 0.0262F, 0.0F));

		PartDefinition cube_r170 = rightFace.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(32, 82).mirror().addBox(-0.5517F, -0.581F, 0.2137F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.093F)).mirror(false), PartPose.offsetAndRotation(-0.3083F, 8.4276F, 34.4441F, 0.2269F, 0.0262F, 0.0F));

		PartDefinition cube_r171 = rightFace.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(62, 87).mirror().addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(-0.3165F, 8.9267F, 36.4139F, -0.8203F, 0.0262F, 0.0F));

		PartDefinition cube_r172 = rightFace.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(10, 91).mirror().addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.3011F, 8.1816F, 36.6975F, -1.946F, 0.0262F, 0.0F));

		PartDefinition cube_r173 = rightFace.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(57, 87).mirror().addBox(-0.5517F, -0.716F, -1.9184F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.2983F, 8.6229F, 34.8282F, -2.5831F, 0.0262F, 0.0F));

		PartDefinition cube_r174 = rightFace.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(52, 87).mirror().addBox(-0.6017F, -0.0106F, -0.9364F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false)
				.texOffs(87, 44).mirror().addBox(-0.3267F, -0.0106F, -0.9364F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.15F)).mirror(false), PartPose.offsetAndRotation(-0.2983F, 8.6229F, 34.8282F, 2.6442F, 0.0262F, 0.0F));

		PartDefinition cube_r175 = rightFace.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(40, 87).mirror().addBox(-0.5517F, 0.8504F, -0.6258F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.2983F, 8.6229F, 34.8282F, 2.522F, 0.0262F, 0.0F));

		PartDefinition cube_r176 = rightFace.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(90, 59).mirror().addBox(-0.5F, -0.3F, -3.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(63, 0).mirror().addBox(-0.5F, -0.3F, -2.7F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.55F, 9.7801F, 36.4832F, 0.048F, 0.0F, 0.0F));

		PartDefinition cube_r177 = rightFace.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(87, 28).mirror().addBox(-0.5F, -0.356F, -0.2669F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.55F, 10.1652F, 36.2773F, 0.8639F, 0.0F, 0.0F));

		PartDefinition cube_r178 = rightFace.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(87, 25).mirror().addBox(-0.5F, -0.1705F, -0.5535F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false)
				.texOffs(87, 22).mirror().addBox(-0.5F, -0.4705F, -0.5535F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false)
				.texOffs(82, 28).mirror().addBox(-0.5F, -2.2705F, -0.5535F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false)
				.texOffs(84, 86).mirror().addBox(-0.5F, -0.8705F, -0.5535F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.55F, 10.1652F, 36.2773F, 1.5184F, 0.0F, 0.0F));

		PartDefinition cube_r179 = rightFace.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(62, 34).mirror().addBox(-0.5099F, -0.3092F, -0.1678F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.194F)).mirror(false), PartPose.offsetAndRotation(-0.0272F, -1.8627F, 18.3867F, -0.3515F, 0.0113F, 0.0661F));

		PartDefinition cube_r180 = rightFace.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(52, 8).mirror().addBox(-0.5F, -0.6F, -3.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.0712F, -0.8394F, 21.3444F, -0.238F, 0.0113F, 0.0661F));

		PartDefinition cube_r181 = rightFace.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(19, 76).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.199F)).mirror(false)
				.texOffs(55, 54).mirror().addBox(-0.5F, -0.2F, 0.8F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.194F)).mirror(false), PartPose.offsetAndRotation(-0.0478F, -1.039F, 22.2414F, -0.0809F, 0.0113F, 0.0661F));

		PartDefinition cube_r182 = rightFace.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(64, 20).mirror().addBox(-0.5099F, -1.1838F, 1.2063F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(30, 39).mirror().addBox(-0.5099F, -0.5838F, -0.3937F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.0726F, -0.8061F, 20.5412F, -0.4736F, 0.0113F, 0.0661F));

		PartDefinition cube_r183 = rightFace.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(64, 15).mirror().addBox(-0.2964F, -2.823F, -10.526F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.3842F, 1.8121F, 25.118F, 2.5822F, 0.0318F, 0.0687F));

		PartDefinition cube_r184 = rightFace.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(47, 78).mirror().addBox(-0.2964F, -1.8619F, -8.1881F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.3842F, 1.8121F, 25.118F, 2.4601F, 0.0318F, 0.0687F));

		PartDefinition cube_r185 = rightFace.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(0, 76).mirror().addBox(-0.2964F, -1.0202F, -6.7541F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.3842F, 1.8121F, 25.118F, 2.3292F, 0.0318F, 0.0687F));

		PartDefinition cube_r186 = rightFace.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(17, 34).mirror().addBox(-0.302F, -0.676F, -5.203F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.3842F, 1.8121F, 25.118F, 2.2594F, 0.0342F, 0.0689F));

		PartDefinition cube_r187 = rightFace.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(28, 70).mirror().addBox(-0.5F, -0.5F, -0.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.1654F, 1.4595F, 24.7945F, 2.4586F, 0.0125F, 0.0689F));

		PartDefinition cube_r188 = rightFace.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(68, 30).mirror().addBox(-0.302F, -0.5241F, -1.0131F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.3842F, 1.8121F, 25.118F, 2.242F, 0.0342F, 0.0689F));

		PartDefinition cube_r189 = rightFace.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(68, 47).mirror().addBox(-0.302F, -0.2322F, -1.0811F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.3842F, 1.8121F, 25.118F, 1.9104F, 0.0342F, 0.0689F));

		PartDefinition cube_r190 = rightFace.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(72, 67).mirror().addBox(-0.302F, -0.4648F, -2.6354F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.3842F, 1.8121F, 25.118F, 2.1722F, 0.0342F, 0.0689F));

		PartDefinition cube_r191 = rightFace.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(35, 86).mirror().addBox(-0.5517F, 0.2654F, 0.8548F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.2983F, 8.6229F, 34.8282F, -2.1991F, 0.0262F, 0.0F));

		PartDefinition cube_r192 = rightFace.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(30, 86).mirror().addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.363F, 8.9653F, 34.3798F, -0.9338F, 0.0262F, 0.0F));

		PartDefinition cube_r193 = rightFace.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(25, 86).mirror().addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.3635F, 7.9147F, 34.2861F, 0.8116F, 0.0262F, 0.0F));

		PartDefinition cube_r194 = rightFace.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(20, 86).mirror().addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.3479F, 7.4098F, 34.9087F, 2.2515F, 0.0255F, 0.0033F));

		PartDefinition cube_r195 = rightFace.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(86, 4).mirror().addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.329F, 7.0654F, 35.6305F, -2.6965F, 0.0262F, 0.0F));

		PartDefinition cube_r196 = rightFace.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(27, 82).mirror().addBox(-0.3066F, 5.0989F, 3.5683F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.0272F, -1.8627F, 18.3867F, 0.7042F, -0.0085F, 0.1268F));

		PartDefinition cube_r197 = rightFace.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(55, 65).mirror().addBox(-0.3066F, 6.0983F, -1.0636F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.29F)).mirror(false), PartPose.offsetAndRotation(-0.0272F, -1.8627F, 18.3867F, 1.2278F, -0.0085F, 0.1268F));

		PartDefinition cube_r198 = rightFace.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(16, 68).mirror().addBox(-0.2306F, -0.307F, -0.4283F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.302F)).mirror(false), PartPose.offsetAndRotation(-0.4601F, 0.3982F, 26.3062F, 1.5029F, 0.0953F, 0.1273F));

		PartDefinition cube_r199 = rightFace.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(90, 56).mirror().addBox(0.0F, 0.0F, 0.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false)
				.texOffs(77, 0).mirror().addBox(0.0F, 0.0F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.7072F, 7.3006F, 35.8991F, -0.5197F, -0.5034F, -0.721F));

		PartDefinition cube_r200 = rightFace.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(84, 70).mirror().addBox(-0.2306F, 4.6104F, 1.0508F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.302F)).mirror(false), PartPose.offsetAndRotation(-0.4601F, 0.3982F, 26.3062F, 0.892F, 0.0953F, 0.1273F));

		PartDefinition cube_r201 = rightFace.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(85, 15).mirror().addBox(-0.2306F, 3.3443F, 0.6162F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.302F)).mirror(false), PartPose.offsetAndRotation(-0.4601F, 0.3982F, 26.3062F, 0.9793F, 0.0953F, 0.1273F));

		PartDefinition cube_r202 = rightFace.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(84, 66).mirror().addBox(-0.2306F, 2.0452F, 0.2935F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.302F)).mirror(false), PartPose.offsetAndRotation(-0.4601F, 0.3982F, 26.3062F, 1.0665F, 0.0953F, 0.1273F));

		PartDefinition cube_r203 = rightFace.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(0, 67).mirror().addBox(-0.2306F, 0.782F, -0.1288F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.302F)).mirror(false), PartPose.offsetAndRotation(-0.4601F, 0.3982F, 26.3062F, 1.2411F, 0.0953F, 0.1273F));

		PartDefinition cube_r204 = rightFace.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(64, 44).mirror().addBox(0.0F, -1.1F, -0.35F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.496F, 9.6962F, 37.1825F, -2.3596F, -1.2178F, -0.6109F));

		PartDefinition cube_r205 = rightFace.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(68, 25).mirror().addBox(-0.5F, -1.0F, -0.975F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.302F)).mirror(false), PartPose.offsetAndRotation(-0.1284F, -0.0515F, 25.9791F, 1.7514F, -0.0085F, 0.1268F));

		PartDefinition leftwing1 = chest1.addOrReplaceChild("leftwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(3.2854F, 1.964F, 0.8541F, 1.5518F, -1.4075F, -0.6836F));

		PartDefinition cube_r206 = leftwing1.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(33, 79).addBox(0.1F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.8925F, -0.548F, -0.212F, -1.1373F, 0.4249F, 0.1885F));

		PartDefinition cube_r207 = leftwing1.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(10, 88).addBox(-2.8F, 0.3F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(8.6858F, -0.0623F, -1.3846F, -1.139F, 0.417F, 0.1845F));

		PartDefinition cube_r208 = leftwing1.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(79, 6).addBox(0.0F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(4.8925F, -0.548F, -0.212F, -1.159F, 0.2975F, 0.1274F));

		PartDefinition cube_r209 = leftwing1.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(53, 26).addBox(-2.5F, -0.7F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(2.3435F, -0.5682F, -0.1631F, -1.1611F, 0.2815F, 0.1201F));

		PartDefinition cube_r210 = leftwing1.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(5, 88).addBox(0.125F, -0.525F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.7468F, -1.0001F, 0.8796F, -1.1339F, 0.4407F, 0.1966F));

		PartDefinition cube_r211 = leftwing1.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(0, 88).addBox(-0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.3159F, -0.6509F, 0.0364F, -1.1767F, -0.0806F, -0.0335F));

		PartDefinition cube_r212 = leftwing1.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(0, 80).addBox(-0.1F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0698F, -0.8267F, 0.461F, -0.879F, -0.9275F, -0.5853F));

		PartDefinition cube_r213 = leftwing1.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(78, 63).addBox(-0.7F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.746F, -0.6893F, 0.1293F, 1.0483F, 0.6968F, 2.7876F));

		PartDefinition cube_r214 = leftwing1.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(77, 87).addBox(-1.225F, -2.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.1518F, 0.4374F, -2.5909F, -1.1532F, 0.3375F, 0.1459F));

		PartDefinition leftwing2 = leftwing1.addOrReplaceChild("leftwing2", CubeListBuilder.create().texOffs(31, 46).addBox(-1.3789F, -0.0386F, -0.1429F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.421F, -0.2784F, -1.5663F, -2.1825F, -0.1962F, -2.5808F));

		PartDefinition cube_r215 = leftwing2.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(36, 46).addBox(-0.5F, -7.5F, -0.5F, 1.0F, 12.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.1789F, 7.4614F, -0.4429F, 0.0F, 0.0F, 0.0175F));

		PartDefinition cube_r216 = leftwing2.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(72, 87).addBox(-0.5F, -1.4F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F))
				.texOffs(82, 44).addBox(-0.5F, -1.0F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.0153F, 7.9884F, -0.6215F, 0.0F, -1.5708F, 0.384F));

		PartDefinition cube_r217 = leftwing2.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(12, 79).addBox(-1.5824F, -3.2336F, -0.5694F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(-0.1636F, 11.5119F, 0.461F, 0.0F, -1.5708F, 0.2531F));

		PartDefinition cube_r218 = leftwing2.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(67, 87).addBox(-1.5824F, -0.7179F, -0.5068F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(-0.1636F, 11.5119F, 0.461F, 0.0F, -1.5708F, 0.3927F));

		PartDefinition leftwing3 = leftwing2.addOrReplaceChild("leftwing3", CubeListBuilder.create().texOffs(48, 16).addBox(-1.1096F, 0.6238F, 0.049F, 1.0F, 11.0F, 1.0F, new CubeDeformation(-0.11F))
				.texOffs(48, 35).addBox(-0.6096F, 0.6238F, 0.049F, 1.0F, 11.0F, 1.0F, new CubeDeformation(-0.115F)), PartPose.offsetAndRotation(-0.2319F, 11.5657F, -0.1906F, -0.1018F, 0.0966F, 0.5463F));

		PartDefinition cube_r219 = leftwing3.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(78, 32).addBox(-0.2F, -0.8F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(-0.6096F, 0.9238F, 0.549F, 0.0F, 0.0F, -0.48F));

		PartDefinition lefthand2 = leftwing3.addOrReplaceChild("lefthand2", CubeListBuilder.create().texOffs(18, 46).addBox(-1.0495F, -0.3636F, -0.0678F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0596F, 11.2678F, -0.0195F, -0.1808F, -0.3654F, 0.0841F));

		PartDefinition leftwing4 = leftwing3.addOrReplaceChild("leftwing4", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.8355F, 10.7323F, 0.6226F, 1.627F, 0.0883F, -0.5608F));

		PartDefinition cube_r220 = leftwing4.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(0, 0).addBox(-0.425F, -0.55F, -9.5F, 1.0F, 1.0F, 18.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.3799F, -0.0164F, 8.846F, 0.0F, 0.0F, 0.6981F));

		PartDefinition leftwing5 = leftwing4.addOrReplaceChild("leftwing5", CubeListBuilder.create().texOffs(0, 20).addBox(-0.3057F, -0.7945F, -0.1036F, 1.0F, 1.0F, 12.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.6304F, 0.1112F, 17.265F, 0.2229F, 0.176F, 0.7383F));

		PartDefinition leftwing6 = leftwing5.addOrReplaceChild("leftwing6", CubeListBuilder.create().texOffs(27, 29).addBox(-0.1991F, -0.8283F, -0.087F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.1438F, 0.0503F, 11.7254F, 0.1965F, 0.2029F, -0.0154F));

		PartDefinition leftwing7 = leftwing6.addOrReplaceChild("leftwing7", CubeListBuilder.create().texOffs(18, 52).addBox(0.0972F, -0.5773F, -0.9998F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.082F, -0.3354F, 8.8757F, 0.0886F, 0.2178F, 0.0078F));

		PartDefinition rightwing1 = chest1.addOrReplaceChild("rightwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.3569F, 1.964F, 0.8541F, 0.3694F, 1.1039F, -0.5352F));

		PartDefinition cube_r221 = rightwing1.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(33, 79).mirror().addBox(-2.1F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-4.8925F, -0.548F, -0.212F, -1.1373F, -0.4249F, -0.1885F));

		PartDefinition cube_r222 = rightwing1.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(10, 88).mirror().addBox(1.8F, 0.3F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-8.6858F, -0.0623F, -1.3846F, -1.139F, -0.417F, -0.1845F));

		PartDefinition cube_r223 = rightwing1.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(79, 6).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(-4.8925F, -0.548F, -0.212F, -1.159F, -0.2975F, -0.1274F));

		PartDefinition cube_r224 = rightwing1.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(53, 26).mirror().addBox(-2.5F, -0.7F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)).mirror(false), PartPose.offsetAndRotation(-2.3435F, -0.5682F, -0.1631F, -1.1611F, -0.2815F, -0.1201F));

		PartDefinition cube_r225 = rightwing1.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(5, 88).mirror().addBox(-1.125F, -0.525F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)).mirror(false), PartPose.offsetAndRotation(0.7468F, -1.0001F, 0.8796F, -1.1339F, -0.4407F, -0.1966F));

		PartDefinition cube_r226 = rightwing1.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(0, 88).mirror().addBox(-0.9F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.3159F, -0.6509F, 0.0364F, -1.1767F, 0.0806F, 0.0335F));

		PartDefinition cube_r227 = rightwing1.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(0, 80).mirror().addBox(-0.9F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.0698F, -0.8267F, 0.461F, -0.879F, 0.9275F, 0.5853F));

		PartDefinition cube_r228 = rightwing1.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(78, 63).mirror().addBox(-1.3F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.746F, -0.6893F, 0.1293F, 1.0483F, -0.6968F, -2.7876F));

		PartDefinition cube_r229 = rightwing1.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(77, 87).mirror().addBox(0.225F, -2.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.008F)).mirror(false), PartPose.offsetAndRotation(0.1518F, 0.4374F, -2.5909F, -1.1532F, -0.3375F, -0.1459F));

		PartDefinition rightwing2 = rightwing1.addOrReplaceChild("rightwing2", CubeListBuilder.create().texOffs(31, 46).mirror().addBox(0.3789F, -0.0386F, -0.1429F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-5.421F, -0.2784F, -1.5663F, -2.1701F, 0.0525F, 2.6808F));

		PartDefinition cube_r230 = rightwing2.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(36, 46).mirror().addBox(-0.5F, -7.5F, -0.5F, 1.0F, 12.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.1789F, 7.4614F, -0.4429F, 0.0F, 0.0F, -0.0175F));

		PartDefinition cube_r231 = rightwing2.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(72, 87).mirror().addBox(-0.5F, -1.4F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)).mirror(false)
				.texOffs(82, 44).mirror().addBox(-0.5F, -1.0F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.0153F, 7.9884F, -0.6215F, 0.0F, 1.5708F, -0.384F));

		PartDefinition cube_r232 = rightwing2.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(12, 79).mirror().addBox(0.5824F, -3.2336F, -0.5694F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.21F)).mirror(false), PartPose.offsetAndRotation(0.1636F, 11.5119F, 0.461F, 0.0F, 1.5708F, -0.2531F));

		PartDefinition cube_r233 = rightwing2.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(67, 87).mirror().addBox(0.5824F, -0.7179F, -0.5068F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)).mirror(false), PartPose.offsetAndRotation(0.1636F, 11.5119F, 0.461F, 0.0F, 1.5708F, -0.3927F));

		PartDefinition rightwing3 = rightwing2.addOrReplaceChild("rightwing3", CubeListBuilder.create().texOffs(48, 16).mirror().addBox(0.1096F, 0.6238F, 0.049F, 1.0F, 11.0F, 1.0F, new CubeDeformation(-0.11F)).mirror(false)
				.texOffs(48, 35).mirror().addBox(-0.3904F, 0.6238F, 0.049F, 1.0F, 11.0F, 1.0F, new CubeDeformation(-0.115F)).mirror(false), PartPose.offsetAndRotation(0.2319F, 11.5657F, -0.1906F, -0.1018F, -0.0966F, -0.5463F));

		PartDefinition cube_r234 = rightwing3.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(78, 32).mirror().addBox(-1.8F, -0.8F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.095F)).mirror(false), PartPose.offsetAndRotation(0.6096F, 0.9238F, 0.549F, 0.0F, 0.0F, 0.48F));

		PartDefinition righthand2 = rightwing3.addOrReplaceChild("righthand2", CubeListBuilder.create().texOffs(18, 46).mirror().addBox(-0.9505F, -0.3636F, -0.0678F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0596F, 11.2678F, -0.0195F, 0.081F, 0.3654F, -0.0841F));

		PartDefinition rightwing4 = rightwing3.addOrReplaceChild("rightwing4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.8355F, 10.7323F, 0.6226F, 1.638F, -0.0802F, 0.4297F));

		PartDefinition cube_r235 = rightwing4.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-0.575F, -0.55F, -9.5F, 1.0F, 1.0F, 18.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.3799F, -0.0164F, 8.846F, 0.0F, 0.0F, -0.6981F));

		PartDefinition rightwing5 = rightwing4.addOrReplaceChild("rightwing5", CubeListBuilder.create().texOffs(0, 20).mirror().addBox(-0.6943F, -0.7945F, -0.1036F, 1.0F, 1.0F, 12.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.6304F, 0.1112F, 17.265F, 0.2229F, -0.176F, -0.7383F));

		PartDefinition rightwing6 = rightwing5.addOrReplaceChild("rightwing6", CubeListBuilder.create().texOffs(27, 29).mirror().addBox(-0.8009F, -0.8283F, -0.087F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.1438F, 0.0503F, 11.7254F, 0.1965F, -0.2029F, 0.0154F));

		PartDefinition rightwing7 = rightwing6.addOrReplaceChild("rightwing7", CubeListBuilder.create().texOffs(18, 52).mirror().addBox(-1.0972F, -0.5773F, -0.9998F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.082F, -0.3354F, 8.8757F, 0.0886F, -0.2178F, -0.0078F));

		PartDefinition body = chest1.addOrReplaceChild("body", CubeListBuilder.create().texOffs(53, 14).addBox(-0.5357F, -0.5081F, -0.0684F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.3212F, 1.9887F, -0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r236 = body.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(80, 92).addBox(-0.0357F, -1.0778F, 0.0256F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4157F, 2.8999F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r237 = body.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(9, 66).addBox(-0.0357F, -1.0656F, -1.5744F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4157F, 1.4999F, 0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r238 = body.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(89, 87).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0377F, 3.465F, 0.4002F, 0.0533F, -0.2752F));

		PartDefinition cube_r239 = body.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(47, 82).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0377F, 3.465F, 0.2789F, 0.2468F, -0.791F));

		PartDefinition cube_r240 = body.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(73, 10).mirror().addBox(-5.2026F, -1.8495F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0377F, 3.465F, 0.1164F, 0.3523F, -1.3287F));

		PartDefinition cube_r241 = body.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(77, 4).mirror().addBox(-5.2026F, -1.8495F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0377F, 1.465F, 0.1336F, 0.42F, -1.3748F));

		PartDefinition cube_r242 = body.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(82, 48).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0377F, 1.465F, 0.3293F, 0.2966F, -0.8301F));

		PartDefinition cube_r243 = body.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(15, 91).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0377F, 1.465F, 0.4671F, 0.073F, -0.3236F));

		PartDefinition cube_r244 = body.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(15, 91).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0377F, 1.465F, 0.4671F, -0.073F, 0.3236F));

		PartDefinition cube_r245 = body.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(82, 48).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0377F, 1.465F, 0.3293F, -0.2966F, 0.8301F));

		PartDefinition cube_r246 = body.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(77, 4).addBox(2.2026F, -1.8495F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0377F, 1.465F, 0.1336F, -0.42F, 1.3748F));

		PartDefinition cube_r247 = body.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(73, 10).addBox(2.2026F, -1.8495F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0377F, 3.465F, 0.1164F, -0.3523F, 1.3287F));

		PartDefinition cube_r248 = body.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(47, 82).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0377F, 3.465F, 0.2789F, -0.2468F, 0.791F));

		PartDefinition cube_r249 = body.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(89, 87).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0377F, 3.465F, 0.4002F, -0.0533F, 0.2752F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.1157F, 3.8999F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r250 = body2.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(33, 92).mirror().addBox(-3.2026F, -1.8495F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.1294F, 0.4209F, -1.3937F));

		PartDefinition cube_r251 = body2.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(92, 43).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.4659F, 0.0768F, -0.3409F));

		PartDefinition cube_r252 = body2.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(82, 76).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.3263F, 0.2994F, -0.8481F));

		PartDefinition cube_r253 = body2.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(82, 76).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.3263F, -0.2994F, 0.8481F));

		PartDefinition cube_r254 = body2.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(92, 43).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.4659F, -0.0768F, 0.3409F));

		PartDefinition cube_r255 = body2.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(33, 92).addBox(2.2026F, -1.8495F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.1294F, -0.4209F, 1.3937F));

		PartDefinition cube_r256 = body2.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(30, 92).addBox(-0.0357F, -1.0924F, -0.7182F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0024F, -0.2539F, 1.7496F, -0.0523F, 0.0012F, -0.0018F));

		PartDefinition cube_r257 = body2.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(64, 39).addBox(-0.5357F, 0.0076F, 0.0318F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.0872F, 0.0012F, -0.0018F));

		PartDefinition body3 = body2.addOrReplaceChild("body3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.2457F, 2.9524F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r258 = body3.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(92, 24).addBox(-0.0357F, -1.1924F, 0.0318F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(73, 12).addBox(-0.5357F, 0.0076F, 0.0318F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.0872F, 0.0012F, -0.0018F));

		PartDefinition cube_r259 = body3.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(46, 29).addBox(-1.5F, -1.0F, -1.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.0352F, 5.3677F, -0.1205F, 0.2618F, 0.0014F, -0.0017F));

		PartDefinition cube_r260 = body3.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(45, 91).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.1076F, 0.4127F, 0.5392F, 0.1027F, -0.4224F));

		PartDefinition cube_r261 = body3.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(82, 74).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.1076F, 0.4127F, 0.3807F, 0.3572F, -0.9187F));

		PartDefinition cube_r262 = body3.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(20, 92).mirror().addBox(-1.8322F, -0.5004F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0326F, 2.4127F, 0.2611F, 0.1727F, -1.1082F));

		PartDefinition cube_r263 = body3.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(92, 22).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0326F, 2.4127F, 0.3485F, -0.0025F, -0.59F));

		PartDefinition cube_r264 = body3.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(92, 22).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0326F, 2.4127F, 0.3485F, 0.0025F, 0.59F));

		PartDefinition cube_r265 = body3.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(20, 92).addBox(0.8322F, -0.5004F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0326F, 2.4127F, 0.2611F, -0.1727F, 1.1082F));

		PartDefinition cube_r266 = body3.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(82, 74).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.1076F, 0.4127F, 0.3807F, -0.3572F, 0.9187F));

		PartDefinition cube_r267 = body3.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(45, 91).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.1076F, 0.4127F, 0.5392F, -0.1027F, 0.4224F));

		PartDefinition body1 = body3.addOrReplaceChild("body1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.0819F, 2.0442F, -0.1279F, 0.0F, 0.0F));

		PartDefinition cube_r268 = body1.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(89, 92).addBox(0.0F, 0.5F, -1.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(86, 92).addBox(0.003F, 0.0F, -1.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0387F, -0.7141F, 5.0089F, 0.9512F, 0.0F, 0.0F));

		PartDefinition cube_r269 = body1.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(83, 92).addBox(0.0F, 0.0F, 0.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0387F, -1.0231F, 4.0579F, -0.3142F, 0.0F, 0.0F));

		PartDefinition cube_r270 = body1.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(53, 35).addBox(0.0009F, -1.124F, -3.5734F, 0.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0366F, 0.0548F, 3.5255F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r271 = body1.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(25, 92).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2996F, 2.3859F, 0.2508F, 0.1423F, -0.5969F));

		PartDefinition cube_r272 = body1.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(92, 28).mirror().addBox(-0.9711F, 0.103F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.3996F, 4.3859F, 0.1885F, 0.0943F, -0.5834F));

		PartDefinition cube_r273 = body1.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(92, 28).addBox(-0.0289F, 0.103F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.3996F, 4.3859F, 0.1885F, -0.0943F, 0.5834F));

		PartDefinition cube_r274 = body1.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(25, 92).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2996F, 2.3859F, 0.2508F, -0.1423F, 0.5969F));

		PartDefinition cube_r275 = body1.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(39, 0).addBox(-0.5357F, -0.1F, -3.4F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0723F, 3.3588F, -0.0349F, 0.0F, 0.0F));

		PartDefinition tail1 = body1.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(0, 43).addBox(-0.5357F, -0.5778F, -0.0329F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.6441F, 5.9475F, -0.0986F, 0.0F, 0.0F));

		PartDefinition leftleg1 = body1.addOrReplaceChild("leftleg1", CubeListBuilder.create().texOffs(14, 73).addBox(-0.2279F, -0.2807F, -0.4086F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(2.2515F, 1.0239F, 3.8786F, -0.0544F, 0.0608F, -0.1137F));

		PartDefinition cube_r276 = leftleg1.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(88, 53).addBox(-0.5F, -0.5F, -0.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.2721F, 7.194F, 1.0519F, -0.7418F, 0.0F, 0.0F));

		PartDefinition cube_r277 = leftleg1.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(88, 50).addBox(-0.5F, 0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F))
				.texOffs(45, 88).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2721F, 6.366F, -0.0853F, 0.32F, 0.0219F, -0.0034F));

		PartDefinition cube_r278 = leftleg1.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(15, 88).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.2721F, 5.8239F, -0.1857F, 0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r279 = leftleg1.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(83, 50).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2721F, 3.8403F, -0.3992F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r280 = leftleg1.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(42, 83).addBox(-0.5F, -0.5F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2721F, -0.5497F, -0.1292F, 0.8901F, 0.0F, 0.0F));

		PartDefinition leftleg2 = leftleg1.addOrReplaceChild("leftleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.9668F, 7.8188F, 0.9541F, 0.6997F, 0.0609F, 0.2316F));

		PartDefinition cube_r281 = leftleg2.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(13, 46).addBox(-1.15F, -2.0F, -0.5F, 1.0F, 13.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(43, 39).addBox(-0.05F, -2.0F, -0.5F, 1.0F, 13.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0191F, 1.5921F, -0.1464F, 3.0543F, 0.0F, 3.1416F));

		PartDefinition leftfoot = leftleg2.addOrReplaceChild("leftfoot", CubeListBuilder.create().texOffs(27, 20).addBox(-1.0F, -0.5F, -7.0F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6888F, 12.9944F, 1.0558F, -0.197F, -0.1629F, -0.0365F));

		PartDefinition leftlegwing2 = leftleg2.addOrReplaceChild("leftlegwing2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4691F, 0.0921F, 0.4536F, -0.0141F, 0.0F, 0.0F));

		PartDefinition leftlegwing1 = leftleg1.addOrReplaceChild("leftlegwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5279F, -0.2807F, 1.0914F, 0.1367F, 0.0F, 0.0F));

		PartDefinition rightleg1 = body1.addOrReplaceChild("rightleg1", CubeListBuilder.create().texOffs(14, 73).mirror().addBox(-0.7721F, -0.2807F, -0.4086F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-2.323F, 1.0239F, 3.8786F, 0.1201F, -0.0608F, 0.1137F));

		PartDefinition cube_r282 = rightleg1.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(88, 53).mirror().addBox(-0.5F, -0.5F, -0.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.2721F, 7.194F, 1.0519F, -0.7418F, 0.0F, 0.0F));

		PartDefinition cube_r283 = rightleg1.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(88, 50).mirror().addBox(-0.5F, 0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false)
				.texOffs(45, 88).mirror().addBox(-0.5F, -0.1F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2721F, 6.366F, -0.0853F, 0.32F, -0.0219F, 0.0034F));

		PartDefinition cube_r284 = rightleg1.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(15, 88).mirror().addBox(-0.5F, -0.1F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.2721F, 5.8239F, -0.1857F, 0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r285 = rightleg1.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(83, 50).mirror().addBox(-0.5F, -0.1F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2721F, 3.8403F, -0.3992F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r286 = rightleg1.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(42, 83).mirror().addBox(-0.5F, -0.5F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2721F, -0.5497F, -0.1292F, 0.8901F, 0.0F, 0.0F));

		PartDefinition rightleg2 = rightleg1.addOrReplaceChild("rightleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.9668F, 7.8188F, 0.9541F, 0.6997F, -0.0609F, -0.2316F));

		PartDefinition cube_r287 = rightleg2.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(13, 46).mirror().addBox(0.15F, -2.0F, -0.5F, 1.0F, 13.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(43, 39).mirror().addBox(-0.95F, -2.0F, -0.5F, 1.0F, 13.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0191F, 1.5921F, -0.1464F, 3.0543F, 0.0F, -3.1416F));

		PartDefinition rightfoot = rightleg2.addOrReplaceChild("rightfoot", CubeListBuilder.create().texOffs(27, 20).mirror().addBox(-2.0F, -0.5F, -7.0F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.6888F, 12.9944F, 1.0558F, -0.2843F, 0.1629F, 0.0365F));

		PartDefinition rightlegwing2 = rightleg2.addOrReplaceChild("rightlegwing2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4691F, 0.0921F, 0.4536F, -0.0141F, 0.0F, 0.0F));

		PartDefinition rightlegwing1 = rightleg1.addOrReplaceChild("rightlegwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5279F, -0.2807F, 1.0914F, 0.1367F, 0.0F, 0.0F));

		PartDefinition bone2 = body1.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.4F, 0.2518F, 3.2086F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r288 = bone2.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(64, 83).addBox(-0.5F, -0.8194F, -1.0406F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, -1.9199F, 0.0F, 0.0F));

		PartDefinition cube_r289 = bone2.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(90, 13).addBox(-0.5F, 0.4929F, -0.4354F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, -2.3998F, 0.0F, 0.0F));

		PartDefinition cube_r290 = bone2.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(90, 10).addBox(-0.5F, -0.9962F, 0.8545F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F))
				.texOffs(87, 89).addBox(-0.5F, -0.9962F, 0.5545F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, -0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r291 = bone2.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(89, 84).addBox(-0.5F, -0.212F, -0.4243F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, 1.8326F, 0.0F, 0.0F));

		PartDefinition cube_r292 = bone2.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(82, 89).addBox(-0.5F, -0.3714F, -0.1321F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, -3.098F, 0.0F, 0.0F));

		PartDefinition cube_r293 = bone2.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(59, 83).addBox(-0.5F, -2.0298F, -0.3249F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, 2.5307F, 0.0F, 0.0F));

		PartDefinition cube_r294 = bone2.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(89, 81).addBox(-0.5F, -0.475F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-1.0691F, 1.8976F, 2.0865F, -2.4348F, -0.3222F, 0.4341F));

		PartDefinition cube_r295 = bone2.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(7, 75).addBox(-0.8952F, -0.5051F, -0.0296F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.025F, 1.1002F, 1.3661F, -1.2567F, -0.3222F, 0.4341F));

		PartDefinition cube_r296 = bone2.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(89, 78).addBox(-0.8952F, -1.5986F, -0.7405F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F)), PartPose.offsetAndRotation(0.025F, 1.1002F, 1.3661F, -2.7403F, -0.3222F, 0.4341F));

		PartDefinition cube_r297 = bone2.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(54, 74).addBox(-0.8952F, -0.5233F, -1.9233F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.025F, 1.1002F, 1.3661F, 2.6703F, -0.3222F, 0.4341F));

		PartDefinition cube_r298 = bone2.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(89, 75).addBox(-0.8952F, -0.3689F, -0.896F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.025F, 1.1002F, 1.3661F, 2.4608F, -0.3222F, 0.4341F));

		PartDefinition cube_r299 = bone2.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(83, 54).addBox(-0.9886F, -0.7922F, -1.2523F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.5F, 0.6253F, 0.3661F, 2.1233F, -0.1932F, 0.2455F));

		PartDefinition cube_r300 = bone2.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(89, 72).addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r301 = bone2.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(89, 69).addBox(-0.5F, -0.5728F, -0.7496F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.1672F, 4.429F, -1.1353F, 2.0501F, 0.3884F, -0.0179F));

		PartDefinition cube_r302 = bone2.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(89, 66).addBox(-0.5F, -0.8173F, 0.045F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.1672F, 4.429F, -1.1353F, -2.8804F, 0.3884F, -0.0179F));

		PartDefinition cube_r303 = bone2.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(47, 74).addBox(-0.5F, -0.4202F, -0.7769F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.1672F, 4.429F, -1.1353F, -2.4615F, 0.3884F, -0.0179F));

		PartDefinition cube_r304 = bone2.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(28, 74).addBox(-0.5F, -0.7544F, -1.577F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.1672F, 4.429F, -1.1353F, -1.9379F, 0.3884F, -0.0179F));

		PartDefinition cube_r305 = bone2.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(73, 42).addBox(-0.8804F, -0.7235F, 0.0139F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.1686F, 1.3632F, 0.5289F, -1.3325F, -0.1932F, 0.5073F));

		PartDefinition cube_r306 = bone2.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(73, 38).addBox(-0.5F, -0.95F, -0.825F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.093F))
				.texOffs(73, 20).addBox(-0.5F, -0.45F, -0.825F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-0.6463F, 1.9965F, 0.6158F, -1.9346F, -0.1932F, 0.5073F));

		PartDefinition cube_r307 = bone2.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(73, 16).addBox(-0.8804F, 0.0548F, 0.0039F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.1686F, 1.3632F, 0.5289F, -1.507F, -0.1932F, 0.5073F));

		PartDefinition cube_r308 = bone2.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(89, 47).addBox(-0.9F, -0.325F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)), PartPose.offsetAndRotation(0.4244F, 1.024F, -0.2161F, -0.6487F, -0.0304F, -0.0149F));

		PartDefinition cube_r309 = bone2.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(35, 89).addBox(-0.9F, -0.5F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.4244F, 1.024F, -0.2161F, -0.9977F, -0.0304F, -0.0149F));

		PartDefinition cube_r310 = bone2.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(30, 89).addBox(-0.9886F, 0.2024F, -0.0762F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.5F, 0.6253F, 0.3661F, -1.027F, -0.1932F, 0.2455F));

		PartDefinition cube_r311 = bone2.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(54, 83).addBox(-0.5F, -1.9F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.2847F, -0.2251F, -3.2536F, 1.5508F, -0.2606F, 0.0105F));

		PartDefinition cube_r312 = bone2.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(25, 89).addBox(-0.7327F, -0.6106F, -2.641F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.1047F, -0.2182F, 0.0F));

		PartDefinition cube_r313 = bone2.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(71, 34).addBox(-0.5F, -0.3003F, -1.2895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.4014F, -0.0873F, 0.0F));

		PartDefinition cube_r314 = bone2.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(7, 71).addBox(-0.5F, -0.7003F, -1.8895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.0524F, -0.0873F, 0.0F));

		PartDefinition cube_r315 = bone2.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(20, 89).addBox(-0.5F, -0.9329F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, 0.699F, -0.0956F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r316 = bone2.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(89, 7).addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r317 = bone2.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(89, 0).addBox(-0.9886F, -0.1148F, -0.5722F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.5F, 0.6253F, 0.3661F, 0.1162F, -0.1932F, 0.2455F));

		PartDefinition bone3 = body1.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.4715F, 0.2518F, 3.2086F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r318 = bone3.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(64, 83).mirror().addBox(-0.5F, -0.8194F, -1.0406F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, -1.9199F, 0.0F, 0.0F));

		PartDefinition cube_r319 = bone3.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(90, 13).mirror().addBox(-0.5F, 0.4929F, -0.4354F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, -2.3998F, 0.0F, 0.0F));

		PartDefinition cube_r320 = bone3.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(90, 10).mirror().addBox(-0.5F, -0.9962F, 0.8545F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false)
				.texOffs(87, 89).mirror().addBox(-0.5F, -0.9962F, 0.5545F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, -0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r321 = bone3.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(89, 84).mirror().addBox(-0.5F, -0.212F, -0.4243F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, 1.8326F, 0.0F, 0.0F));

		PartDefinition cube_r322 = bone3.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(82, 89).mirror().addBox(-0.5F, -0.3714F, -0.1321F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, -3.098F, 0.0F, 0.0F));

		PartDefinition cube_r323 = bone3.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(59, 83).mirror().addBox(-0.5F, -2.0298F, -0.3249F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, 2.5307F, 0.0F, 0.0F));

		PartDefinition cube_r324 = bone3.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(89, 81).mirror().addBox(-0.5F, -0.475F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(1.0691F, 1.8976F, 2.0865F, -2.4348F, 0.3222F, -0.4341F));

		PartDefinition cube_r325 = bone3.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(7, 75).mirror().addBox(-0.1048F, -0.5051F, -0.0296F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1002F, 1.3661F, -1.2567F, 0.3222F, -0.4341F));

		PartDefinition cube_r326 = bone3.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(89, 78).mirror().addBox(-0.1048F, -1.5986F, -0.7405F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1002F, 1.3661F, -2.7403F, 0.3222F, -0.4341F));

		PartDefinition cube_r327 = bone3.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(54, 74).mirror().addBox(-0.1048F, -0.5233F, -1.9233F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1002F, 1.3661F, 2.6703F, 0.3222F, -0.4341F));

		PartDefinition cube_r328 = bone3.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(89, 75).mirror().addBox(-0.1048F, -0.3689F, -0.896F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1002F, 1.3661F, 2.4608F, 0.3222F, -0.4341F));

		PartDefinition cube_r329 = bone3.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(83, 54).mirror().addBox(-0.0114F, -0.7922F, -1.2523F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6253F, 0.3661F, 2.1233F, 0.1932F, -0.2455F));

		PartDefinition cube_r330 = bone3.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(89, 72).mirror().addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r331 = bone3.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(89, 69).mirror().addBox(-0.5F, -0.5728F, -0.7496F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 4.429F, -1.1353F, 2.0501F, -0.3884F, 0.0179F));

		PartDefinition cube_r332 = bone3.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(89, 66).mirror().addBox(-0.5F, -0.8173F, 0.045F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 4.429F, -1.1353F, -2.8804F, -0.3884F, 0.0179F));

		PartDefinition cube_r333 = bone3.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(47, 74).mirror().addBox(-0.5F, -0.4202F, -0.7769F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 4.429F, -1.1353F, -2.4615F, -0.3884F, 0.0179F));

		PartDefinition cube_r334 = bone3.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(28, 74).mirror().addBox(-0.5F, -0.7544F, -1.577F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 4.429F, -1.1353F, -1.9379F, -0.3884F, 0.0179F));

		PartDefinition cube_r335 = bone3.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(73, 42).mirror().addBox(-0.1196F, -0.7235F, 0.0139F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.1686F, 1.3632F, 0.5289F, -1.3325F, 0.1932F, -0.5073F));

		PartDefinition cube_r336 = bone3.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(73, 38).mirror().addBox(-0.5F, -0.95F, -0.825F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.093F)).mirror(false)
				.texOffs(73, 20).mirror().addBox(-0.5F, -0.45F, -0.825F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(0.6463F, 1.9965F, 0.6158F, -1.9346F, 0.1932F, -0.5073F));

		PartDefinition cube_r337 = bone3.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(73, 16).mirror().addBox(-0.1196F, 0.0548F, 0.0039F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.1686F, 1.3632F, 0.5289F, -1.507F, 0.1932F, -0.5073F));

		PartDefinition cube_r338 = bone3.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(89, 47).mirror().addBox(-0.1F, -0.325F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)).mirror(false), PartPose.offsetAndRotation(-0.4244F, 1.024F, -0.2161F, -0.6487F, 0.0304F, 0.0149F));

		PartDefinition cube_r339 = bone3.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(35, 89).mirror().addBox(-0.1F, -0.5F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.4244F, 1.024F, -0.2161F, -0.9977F, 0.0304F, 0.0149F));

		PartDefinition cube_r340 = bone3.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(30, 89).mirror().addBox(-0.0114F, 0.2024F, -0.0762F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6253F, 0.3661F, -1.027F, 0.1932F, -0.2455F));

		PartDefinition cube_r341 = bone3.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(54, 83).mirror().addBox(-0.5F, -1.9F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.2847F, -0.2251F, -3.2536F, 1.5508F, 0.2606F, -0.0105F));

		PartDefinition cube_r342 = bone3.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(25, 89).mirror().addBox(-0.2673F, -0.6106F, -2.641F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.1047F, 0.2182F, 0.0F));

		PartDefinition cube_r343 = bone3.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(71, 34).mirror().addBox(-0.5F, -0.3003F, -1.2895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.4014F, 0.0873F, 0.0F));

		PartDefinition cube_r344 = bone3.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(7, 71).mirror().addBox(-0.5F, -0.7003F, -1.8895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.0524F, 0.0873F, 0.0F));

		PartDefinition cube_r345 = bone3.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(20, 89).mirror().addBox(-0.5F, -0.9329F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.699F, -0.0956F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r346 = bone3.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(89, 7).mirror().addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r347 = bone3.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(89, 0).mirror().addBox(-0.0114F, -0.1148F, -0.5722F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6253F, 0.3661F, 0.1162F, 0.1932F, -0.2455F));

		PartDefinition bone = chest1.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(1.7781F, 0.6275F, 1.6612F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r348 = bone.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(53, 20).addBox(-0.1F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0987F, 3.7102F, -0.2631F, 2.3056F, -0.1362F, 0.4506F));

		PartDefinition cube_r349 = bone.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(64, 10).addBox(-0.5898F, -0.0749F, -0.9806F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.3908F, -0.4928F, -0.3403F, 0.3259F, 0.0876F, -0.4404F));

		PartDefinition cube_r350 = bone.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(18, 63).addBox(-0.5F, 0.5F, -0.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-0.1101F, -1.6666F, 1.7807F, 0.1005F, 0.0851F, -0.4847F));

		PartDefinition cube_r351 = bone.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(61, 75).addBox(-0.5F, 0.4F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(-0.0406F, -1.2335F, 0.1353F, 0.2751F, 0.0851F, -0.4847F));

		PartDefinition cube_r352 = bone.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(75, 46).addBox(-0.5768F, -0.3534F, 0.5223F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(0.3908F, -0.4928F, -0.3403F, 0.1878F, 0.0851F, -0.4847F));

		PartDefinition cube_r353 = bone.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(71, 51).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(1.3987F, 2.4689F, -1.8713F, 0.8501F, 0.1714F, -0.4248F));

		PartDefinition cube_r354 = bone.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(40, 90).addBox(-0.5F, 0.1F, -0.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(1.258F, 2.4098F, -2.4714F, 2.5692F, 0.1714F, -0.4248F));

		PartDefinition cube_r355 = bone.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(0, 84).addBox(-0.5F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.8546F, 1.4288F, -2.2592F, -3.0158F, 0.1714F, -0.4248F));

		PartDefinition cube_r356 = bone.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(35, 71).addBox(-0.5F, -0.775F, -1.325F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(0.3219F, 0.2775F, -2.3222F, -2.7104F, 0.1714F, -0.4248F));

		PartDefinition cube_r357 = bone.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(41, 66).addBox(-0.5F, -1.05F, -0.3F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.3851F, 0.2797F, -1.9947F, -1.0087F, 0.1714F, -0.4248F));

		PartDefinition bone4 = chest1.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.8496F, 0.6275F, 1.6612F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r358 = bone4.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(53, 20).mirror().addBox(-0.9F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0987F, 3.7102F, -0.2631F, 2.3056F, 0.1362F, -0.4506F));

		PartDefinition cube_r359 = bone4.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(64, 10).mirror().addBox(-0.4102F, -0.0749F, -0.9806F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.3908F, -0.4928F, -0.3403F, 0.3259F, -0.0876F, 0.4404F));

		PartDefinition cube_r360 = bone4.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(18, 63).mirror().addBox(-0.5F, 0.5F, -0.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(0.1101F, -1.6666F, 1.7807F, 0.1005F, -0.0851F, 0.4847F));

		PartDefinition cube_r361 = bone4.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(61, 75).mirror().addBox(-0.5F, 0.4F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)).mirror(false), PartPose.offsetAndRotation(0.0406F, -1.2335F, 0.1353F, 0.2751F, -0.0851F, 0.4847F));

		PartDefinition cube_r362 = bone4.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(75, 46).mirror().addBox(-0.4232F, -0.3534F, 0.5223F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)).mirror(false), PartPose.offsetAndRotation(-0.3908F, -0.4928F, -0.3403F, 0.1878F, -0.0851F, 0.4847F));

		PartDefinition cube_r363 = bone4.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(71, 51).mirror().addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(-1.3987F, 2.4689F, -1.8713F, 0.8501F, -0.1714F, 0.4248F));

		PartDefinition cube_r364 = bone4.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(40, 90).mirror().addBox(-0.5F, 0.1F, -0.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-1.258F, 2.4098F, -2.4714F, 2.5692F, -0.1714F, 0.4248F));

		PartDefinition cube_r365 = bone4.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(0, 84).mirror().addBox(-0.5F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.8546F, 1.4288F, -2.2592F, -3.0158F, -0.1714F, 0.4248F));

		PartDefinition cube_r366 = bone4.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(35, 71).mirror().addBox(-0.5F, -0.775F, -1.325F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(-0.3219F, 0.2775F, -2.3222F, -2.7104F, -0.1714F, 0.4248F));

		PartDefinition cube_r367 = bone4.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(41, 66).mirror().addBox(-0.5F, -1.05F, -0.3F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.3851F, 0.2797F, -1.9947F, -1.0087F, -0.1714F, 0.4248F));

		return LayerDefinition.create(meshdefinition, 96, 96);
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