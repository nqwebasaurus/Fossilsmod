package fossils.fossils.client.blockentity.model.jianchangnathus;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class JianchangnathusFossilModel extends SkullModelBase {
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
	private final ModelPart tail4;
	private final ModelPart leftleg1;
	private final ModelPart leftleg2;
	private final ModelPart leftfoot;
	private final ModelPart leftfoot2;
	private final ModelPart leftfoot3;
	private final ModelPart leftfoot4;
	private final ModelPart leftlegwing2;
	private final ModelPart leftlegwing1;
	private final ModelPart rightleg1;
	private final ModelPart rightleg2;
	private final ModelPart rightfoot;
	private final ModelPart rightfoot2;
	private final ModelPart rightfoot3;
	private final ModelPart rightfoot4;
	private final ModelPart rightlegwing2;
	private final ModelPart rightlegwing1;
	private final ModelPart bone2;
	private final ModelPart bone4;
	private final ModelPart bone;
	private final ModelPart bone3;

	public JianchangnathusFossilModel(ModelPart root) {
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
		this.tail4 = this.tail3.getChild("tail4");
		this.leftleg1 = this.body1.getChild("leftleg1");
		this.leftleg2 = this.leftleg1.getChild("leftleg2");
		this.leftfoot = this.leftleg2.getChild("leftfoot");
		this.leftfoot2 = this.leftleg2.getChild("leftfoot2");
		this.leftfoot3 = this.leftfoot2.getChild("leftfoot3");
		this.leftfoot4 = this.leftfoot3.getChild("leftfoot4");
		this.leftlegwing2 = this.leftleg2.getChild("leftlegwing2");
		this.leftlegwing1 = this.leftleg1.getChild("leftlegwing1");
		this.rightleg1 = this.body1.getChild("rightleg1");
		this.rightleg2 = this.rightleg1.getChild("rightleg2");
		this.rightfoot = this.rightleg2.getChild("rightfoot");
		this.rightfoot2 = this.rightleg2.getChild("rightfoot2");
		this.rightfoot3 = this.rightfoot2.getChild("rightfoot3");
		this.rightfoot4 = this.rightfoot3.getChild("rightfoot4");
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

		PartDefinition chest1 = root.addOrReplaceChild("chest1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0357F, 3.2556F, -6.0318F, -0.4171F, 0.0F, 0.0F));

		PartDefinition cube_r1 = chest1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(32, 97).addBox(-0.9653F, -2.9561F, -0.3946F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, 1.309F, 0.0F, 0.0F));

		PartDefinition cube_r2 = chest1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(0, 102).addBox(-0.9653F, -2.346F, -1.9402F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, 0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r3 = chest1.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(104, 68).addBox(-0.9653F, 0.4808F, -2.1438F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, -0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r4 = chest1.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(98, 27).addBox(-0.5F, -1.8F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.0357F, 7.0127F, 3.7666F, -1.8239F, 0.0F, 0.0F));

		PartDefinition cube_r5 = chest1.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(67, 104).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.0357F, 7.4133F, 5.3156F, -1.693F, 0.0F, 0.0F));

		PartDefinition cube_r6 = chest1.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(84, 13).addBox(-0.9653F, -1.7204F, -0.9137F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, -1.8675F, 0.0F, 0.0F));

		PartDefinition cube_r7 = chest1.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(98, 19).addBox(-0.9653F, -0.772F, -1.7458F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r8 = chest1.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(97, 43).mirror().addBox(-4.2026F, -1.8495F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.1137F, 0.37F, -1.5042F));

		PartDefinition cube_r9 = chest1.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(95, 41).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.286F, 0.2633F, -0.9637F));

		PartDefinition cube_r10 = chest1.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(103, 33).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.4144F, 0.0642F, -0.4489F));

		PartDefinition cube_r11 = chest1.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(16, 87).mirror().addBox(-0.4155F, -0.711F, -1.5398F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.501F, 5.7206F, 2.5718F, -0.4188F, -0.2805F, 0.1226F));

		PartDefinition cube_r12 = chest1.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(94, 101).mirror().addBox(-0.397F, -1.1983F, -0.3508F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.501F, 5.7206F, 2.5718F, 0.1155F, -0.3991F, -1.134F));

		PartDefinition cube_r13 = chest1.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(99, 101).mirror().addBox(-0.3842F, -0.4208F, -1.1798F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.501F, 5.7206F, 2.5718F, -0.8437F, -0.5654F, -1.224F));

		PartDefinition cube_r14 = chest1.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(19, 91).mirror().addBox(-1.2843F, -0.4511F, 1.593F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false)
				.texOffs(26, 93).mirror().addBox(-1.2843F, -0.4511F, 0.293F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.501F, 5.7206F, 2.5718F, -0.2826F, 0.1758F, 0.5422F));

		PartDefinition cube_r15 = chest1.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(19, 91).addBox(0.2843F, -0.4511F, 1.593F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F))
				.texOffs(26, 93).addBox(0.2843F, -0.4511F, 0.293F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, -0.2826F, -0.1758F, -0.5422F));

		PartDefinition cube_r16 = chest1.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(0, 84).addBox(-1.4653F, -0.6898F, 0.293F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, -0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r17 = chest1.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(99, 101).addBox(-0.6158F, -0.4208F, -1.1798F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, -0.8437F, 0.5654F, 1.224F));

		PartDefinition cube_r18 = chest1.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(94, 101).addBox(-0.603F, -1.1983F, -0.3508F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, 0.1155F, 0.3991F, 1.134F));

		PartDefinition cube_r19 = chest1.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(16, 87).addBox(-0.5845F, -0.711F, -1.5398F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.4296F, 5.7206F, 2.5718F, -0.4188F, 0.2805F, -0.1226F));

		PartDefinition cube_r20 = chest1.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(15, 106).addBox(-0.0357F, -0.5F, -1.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1684F, 1.8969F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r21 = chest1.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(103, 33).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.4144F, -0.0642F, 0.4489F));

		PartDefinition cube_r22 = chest1.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(95, 41).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.286F, -0.2633F, 0.9637F));

		PartDefinition cube_r23 = chest1.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(97, 43).addBox(2.2026F, -1.8495F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.1137F, -0.37F, 1.5042F));

		PartDefinition cube_r24 = chest1.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(54, 90).addBox(-0.5357F, -0.3123F, 0.6852F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.4212F, -0.7096F, 0.1047F, 0.0F, 0.0F));

		PartDefinition neck1 = chest1.addOrReplaceChild("neck1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.4982F, -0.0053F, -0.07F, 0.0053F, -0.0871F));

		PartDefinition cube_r25 = neck1.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(54, 72).addBox(-0.0357F, -0.8317F, 0.0483F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4136F, -0.9511F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r26 = neck1.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(104, 58).addBox(-0.5357F, -0.9F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4445F, -0.5867F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck5 = neck1.addOrReplaceChild("neck5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.4445F, -0.9867F, -0.3374F, -0.2892F, 0.0997F));

		PartDefinition cube_r27 = neck5.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(43, 83).addBox(-0.0357F, -0.4F, 1.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.777F, -2.4366F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r28 = neck5.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(81, 88).addBox(-0.5357F, -0.9F, -2.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.4F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck = neck5.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1374F, -1.8167F, -0.0826F, -0.1859F, -0.114F));

		PartDefinition cube_r29 = neck.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(88, 88).addBox(-0.5357F, -0.8258F, -2.0016F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1044F, -0.0591F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r30 = neck.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(71, 87).addBox(-0.0357F, -0.4F, 0.1F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.3475F, -1.2722F, -0.1571F, 0.0F, 0.0F));

		PartDefinition neck2 = neck.addOrReplaceChild("neck2", CubeListBuilder.create().texOffs(42, 90).addBox(-0.5357F, -0.8178F, -1.9187F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4631F, -2.0013F, -0.3527F, -0.2267F, -0.124F));

		PartDefinition cube_r31 = neck2.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(64, 95).addBox(0.0F, 0.1F, 0.4F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -1.3696F, -1.6769F, 0.1658F, 0.0F, 0.0F));

		PartDefinition neck3 = neck2.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.3562F, -1.8197F, -0.3449F, 0.0F, 0.0F));

		PartDefinition cube_r32 = neck3.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(5, 88).addBox(0.0F, -0.7F, 0.2F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -0.2966F, -1.3168F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r33 = neck3.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(35, 89).addBox(-0.5357F, -0.3F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -0.198F, -0.4517F, -0.0873F, 0.0F, 0.0F));

		PartDefinition neck4 = neck3.addOrReplaceChild("neck4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.6593F, -1.883F, 0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r34 = neck4.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(54, 76).addBox(0.0F, -0.8848F, -0.4263F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, 0.2529F, -0.5606F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r35 = neck4.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(18, 77).addBox(-0.5357F, -0.3F, -8.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.0F, 0.7982F, 5.6282F, -0.0873F, 0.0F, 0.0F));

		PartDefinition head = neck4.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.192F, -2.2167F, 1.4224F, 0.0F, 0.0F));

		PartDefinition cube_r36 = head.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(82, 29).addBox(-1.0F, -1.0F, -0.1F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.5357F, -0.6281F, -3.3847F, 0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r37 = head.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(73, 15).addBox(-0.5F, -0.75F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-1.0357F, -0.7538F, -2.3102F, -2.7838F, 0.0F, 0.0F));

		PartDefinition cube_r38 = head.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(73, 25).addBox(-0.5F, -1.625F, -0.075F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.5357F, -0.1169F, 0.3583F, 1.1868F, 0.0F, 0.0F));

		PartDefinition cube_r39 = head.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(67, 64).addBox(-1.0F, -0.125F, -1.8F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.5357F, -0.0604F, -2.3762F, -3.0892F, 0.0F, 0.0F));

		PartDefinition cube_r40 = head.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(0, 52).addBox(0.0F, -0.4F, -10.925F, 1.0F, 1.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5357F, -3.096F, -4.3689F, -0.7941F, 0.0F, 0.0F));

		PartDefinition cube_r41 = head.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(58, 46).addBox(-1.0F, -0.3622F, -0.9752F, 3.0F, 2.0F, 3.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.5357F, -2.9353F, -3.0157F, -1.0123F, 0.0F, 0.0F));

		PartDefinition cube_r42 = head.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(65, 83).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.014F)), PartPose.offsetAndRotation(-0.0357F, -1.5356F, 1.6146F, 2.7576F, 0.0F, 0.0F));

		PartDefinition cube_r43 = head.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(95, 38).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.0357F, -2.3236F, 0.9989F, 2.234F, 0.0F, 0.0F));

		PartDefinition cube_r44 = head.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(95, 35).addBox(-1.0F, -0.7F, -0.375F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.0357F, -1.9784F, 0.3977F, 0.9687F, 0.0F, 0.0F));

		PartDefinition cube_r45 = head.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(74, 85).addBox(-1.0F, -3.0F, -1.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.0357F, -2.2309F, 2.4437F, 1.4486F, 0.0F, 0.0F));

		PartDefinition cube_r46 = head.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(82, 46).addBox(-1.0F, 0.0F, -2.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.0357F, -3.182F, 2.1347F, 0.3142F, 0.0F, 0.0F));

		PartDefinition cube_r47 = head.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(91, 27).addBox(-1.0F, -0.0579F, -0.0355F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.0357F, -4.0065F, 1.6308F, -1.0821F, 0.0F, 0.0F));

		PartDefinition cube_r48 = head.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(81, 85).addBox(-1.5F, -0.1F, -0.1F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0357F, -5.2535F, 0.0879F, -2.042F, 0.0F, 0.0F));

		PartDefinition cube_r49 = head.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(76, 59).addBox(-1.0F, -0.0674F, -1.9827F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(85, 56).addBox(-0.5F, -0.0674F, -0.9827F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5357F, -4.0065F, 1.6308F, -0.6458F, 0.0F, 0.0F));

		PartDefinition cube_r50 = head.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(102, 38).addBox(0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(-1.0357F, -11.2915F, -11.9441F, -1.8675F, 0.0F, 0.0F));

		PartDefinition cube_r51 = head.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(20, 71).addBox(0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(-1.0357F, -6.9508F, -2.4092F, -0.6021F, 0.0F, 0.0F));

		PartDefinition cube_r52 = head.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(82, 19).addBox(0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(-1.0357F, -8.2804F, -4.7591F, -0.5149F, 0.0F, 0.0F));

		PartDefinition cube_r53 = head.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(73, 31).addBox(0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(-1.0357F, -9.4428F, -7.1961F, -0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r54 = head.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(79, 36).addBox(0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(-1.0357F, -10.5194F, -9.6722F, -0.4102F, 0.0F, 0.0F));

		PartDefinition cube_r55 = head.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(91, 31).addBox(0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(-1.0357F, -11.0869F, -11.2747F, -0.3403F, 0.0F, 0.0F));

		PartDefinition cube_r56 = head.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(25, 102).addBox(0.5F, 0.25F, 6.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(-1.0357F, -11.6709F, -4.8683F, -2.9322F, 0.0F, 0.0F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0017F, 0.0015F, -3.3773F, -0.7496F, -0.0006F, -0.0013F));

		PartDefinition cube_r57 = jaw.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(99, 59).mirror().addBox(-0.0748F, 0.4419F, -0.1088F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false)
				.texOffs(99, 68).mirror().addBox(-0.0748F, 1.1419F, -0.1088F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.5821F, 0.7918F, -2.1915F, 1.7028F, -0.0289F, -0.0046F));

		PartDefinition cube_r58 = jaw.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(99, 62).mirror().addBox(-0.0748F, -0.1519F, -0.8637F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.6003F, -0.0221F, -1.6918F, 0.4026F, -0.0289F, -0.0046F));

		PartDefinition cube_r59 = jaw.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(99, 71).mirror().addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.2161F, -0.2177F, -0.3011F, 2.6104F, -0.0291F, -0.0021F));

		PartDefinition cube_r60 = jaw.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(30, 87).mirror().addBox(-0.5F, -2.2F, -0.45F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-1.196F, 0.7761F, -0.9179F, -1.3166F, -0.0291F, -0.0021F));

		PartDefinition cube_r61 = jaw.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(92, 97).mirror().addBox(-0.6613F, 0.1791F, 2.7016F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.0308F, 1.6491F, -3.3105F, 0.0607F, -0.0525F, 0.005F));

		PartDefinition cube_r62 = jaw.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(73, 9).mirror().addBox(-0.2306F, -0.1171F, -1.1202F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.0308F, 1.6491F, -3.3105F, -0.0428F, -0.2092F, -0.0047F));

		PartDefinition cube_r63 = jaw.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(95, 88).mirror().addBox(-0.0748F, -0.1519F, -0.1637F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.5804F, 0.252F, -2.3356F, -1.1331F, -0.0813F, -0.0046F));

		PartDefinition cube_r64 = jaw.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(0, 94).mirror().addBox(-0.0756F, 0.3184F, 0.3684F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false)
				.texOffs(0, 88).mirror().addBox(-0.0756F, 3.0184F, 0.3684F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-1.5804F, 0.252F, -2.3356F, -1.2292F, -0.0815F, -0.0021F));

		PartDefinition cube_r65 = jaw.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(54, 94).mirror().addBox(-0.0748F, 1.4981F, -0.0174F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-1.5804F, 0.252F, -2.3356F, -1.2204F, -0.0813F, -0.0046F));

		PartDefinition cube_r66 = jaw.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(94, 60).mirror().addBox(-0.0748F, 4.1424F, 0.2844F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.5804F, 0.252F, -2.3356F, -1.2902F, -0.0813F, -0.0046F));

		PartDefinition cube_r67 = jaw.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(98, 45).mirror().addBox(-0.1505F, 6.814F, -0.1585F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.5054F, 0.252F, -2.3356F, -1.2204F, -0.0813F, -0.0046F));

		PartDefinition cube_r68 = jaw.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(100, 49).mirror().addBox(-0.1505F, 8.4932F, -0.763F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.5054F, 0.252F, -2.3356F, -1.1505F, -0.0813F, -0.0046F));

		PartDefinition cube_r69 = jaw.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(76, 70).mirror().addBox(-0.1505F, 0.1545F, 9.1464F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-1.5054F, 0.252F, -2.3356F, -2.6777F, -0.0813F, -0.0046F));

		PartDefinition cube_r70 = jaw.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(92, 80).mirror().addBox(-0.1505F, -3.9717F, 9.5268F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.5054F, 0.252F, -2.3356F, -3.0268F, -0.0813F, -0.0046F));

		PartDefinition cube_r71 = jaw.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(104, 77).mirror().addBox(-0.1505F, -10.5425F, -0.8927F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.5054F, 0.252F, -2.3356F, 1.9911F, -0.0813F, -0.0046F));

		PartDefinition cube_r72 = jaw.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(87, 64).mirror().addBox(-0.1505F, -0.9702F, -9.881F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.5054F, 0.252F, -2.3356F, 0.5075F, -0.0813F, -0.0046F));

		PartDefinition cube_r73 = jaw.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(76, 75).mirror().addBox(-0.1505F, 0.0739F, -8.7173F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-1.5054F, 0.252F, -2.3356F, 0.3853F, -0.0813F, -0.0046F));

		PartDefinition cube_r74 = jaw.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(88, 36).mirror().addBox(-0.1681F, 5.8595F, -1.5073F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.5804F, 0.252F, -2.3356F, -1.2243F, -0.0119F, -0.214F));

		PartDefinition cube_r75 = jaw.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(88, 40).mirror().addBox(-0.1681F, 4.3387F, -1.4367F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.5804F, 0.252F, -2.3356F, -1.0934F, -0.0119F, -0.214F));

		PartDefinition cube_r76 = jaw.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(87, 92).mirror().addBox(-0.2443F, 7.4643F, -1.6847F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.5054F, 0.252F, -2.3356F, -1.2243F, -0.0119F, -0.214F));

		PartDefinition cube_r77 = jaw.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(9, 77).mirror().addBox(-0.2443F, 8.3231F, -5.4856F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.5054F, 0.252F, -2.3356F, -0.8752F, -0.0119F, -0.214F));

		PartDefinition cube_r78 = jaw.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(18, 82).mirror().addBox(-0.2443F, 9.0727F, -7.035F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.5054F, 0.252F, -2.3356F, -0.7007F, -0.0119F, -0.214F));

		PartDefinition cube_r79 = jaw.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(73, 9).addBox(0.2306F, -0.1171F, -1.1202F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0372F, 1.6491F, -3.3105F, -0.0428F, 0.2092F, 0.0047F));

		PartDefinition cube_r80 = jaw.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(92, 97).addBox(0.6613F, 0.1791F, 2.7016F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0372F, 1.6491F, -3.3105F, 0.0607F, 0.0525F, -0.005F));

		PartDefinition cube_r81 = jaw.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(0, 88).addBox(-0.9244F, 3.0184F, 0.3684F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.145F))
				.texOffs(0, 94).addBox(-0.9244F, 0.3184F, 0.3684F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(1.5124F, 0.252F, -2.3356F, -1.2292F, 0.0815F, 0.0021F));

		PartDefinition cube_r82 = jaw.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(30, 87).addBox(-0.5F, -2.2F, -0.45F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(1.128F, 0.7761F, -0.9179F, -1.3166F, 0.0291F, 0.0021F));

		PartDefinition cube_r83 = jaw.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(99, 71).addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.1481F, -0.2177F, -0.3011F, 2.6104F, 0.0291F, 0.0021F));

		PartDefinition cube_r84 = jaw.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(99, 68).addBox(-0.9252F, 1.1419F, -0.1088F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F))
				.texOffs(99, 59).addBox(-0.9252F, 0.4419F, -0.1088F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.5141F, 0.7918F, -2.1915F, 1.7028F, 0.0289F, 0.0046F));

		PartDefinition cube_r85 = jaw.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(76, 75).addBox(-0.8495F, 0.0739F, -8.7173F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.4374F, 0.252F, -2.3356F, 0.3853F, 0.0813F, 0.0046F));

		PartDefinition cube_r86 = jaw.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(87, 64).addBox(-0.8495F, -0.9702F, -9.881F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.4374F, 0.252F, -2.3356F, 0.5075F, 0.0813F, 0.0046F));

		PartDefinition cube_r87 = jaw.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(104, 77).addBox(-0.8495F, -10.5425F, -0.8927F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.4374F, 0.252F, -2.3356F, 1.9911F, 0.0813F, 0.0046F));

		PartDefinition cube_r88 = jaw.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(92, 80).addBox(-0.8495F, -3.9717F, 9.5268F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.4374F, 0.252F, -2.3356F, -3.0268F, 0.0813F, 0.0046F));

		PartDefinition cube_r89 = jaw.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(76, 70).addBox(-0.8495F, 0.1545F, 9.1464F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(1.4374F, 0.252F, -2.3356F, -2.6777F, 0.0813F, 0.0046F));

		PartDefinition cube_r90 = jaw.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(100, 49).addBox(-0.8495F, 8.4932F, -0.763F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.4374F, 0.252F, -2.3356F, -1.1505F, 0.0813F, 0.0046F));

		PartDefinition cube_r91 = jaw.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(88, 40).addBox(-0.8319F, 4.3387F, -1.4367F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.5124F, 0.252F, -2.3356F, -1.0934F, 0.0119F, 0.214F));

		PartDefinition cube_r92 = jaw.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(18, 82).addBox(-0.7557F, 9.0727F, -7.035F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.4374F, 0.252F, -2.3356F, -0.7007F, 0.0119F, 0.214F));

		PartDefinition cube_r93 = jaw.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(9, 77).addBox(-0.7557F, 8.3231F, -5.4856F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.4374F, 0.252F, -2.3356F, -0.8752F, 0.0119F, 0.214F));

		PartDefinition cube_r94 = jaw.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(87, 92).addBox(-0.7557F, 7.4643F, -1.6847F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.4374F, 0.252F, -2.3356F, -1.2243F, 0.0119F, 0.214F));

		PartDefinition cube_r95 = jaw.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(88, 36).addBox(-0.8319F, 5.8595F, -1.5073F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.5124F, 0.252F, -2.3356F, -1.2243F, 0.0119F, 0.214F));

		PartDefinition cube_r96 = jaw.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(98, 45).addBox(-0.8495F, 6.814F, -0.1585F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.4374F, 0.252F, -2.3356F, -1.2204F, 0.0813F, 0.0046F));

		PartDefinition cube_r97 = jaw.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(94, 60).addBox(-0.9252F, 4.1424F, 0.2844F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.5124F, 0.252F, -2.3356F, -1.2902F, 0.0813F, 0.0046F));

		PartDefinition cube_r98 = jaw.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(54, 94).addBox(-0.9252F, 1.4981F, -0.0174F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(1.5124F, 0.252F, -2.3356F, -1.2204F, 0.0813F, 0.0046F));

		PartDefinition cube_r99 = jaw.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(95, 88).addBox(-0.9252F, -0.1519F, -0.1637F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.5124F, 0.252F, -2.3356F, -1.1331F, 0.0813F, 0.0046F));

		PartDefinition cube_r100 = jaw.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(99, 62).addBox(-0.9252F, -0.1519F, -0.8637F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.5323F, -0.0221F, -1.6918F, 0.4026F, 0.0289F, 0.0046F));

		PartDefinition leftFace = head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3693F, -10.615F, -35.8902F, 0.0F, 0.0175F, 0.0F));

		PartDefinition cube_r101 = leftFace.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(85, 69).addBox(-0.336F, -0.3942F, -1.6818F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.7231F, 6.6791F, 33.341F, 1.3165F, 0.0087F, -0.0349F));

		PartDefinition cube_r102 = leftFace.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(95, 50).addBox(-0.336F, 0.1984F, 0.5053F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.7231F, 6.6791F, 33.341F, 0.2257F, 0.0087F, -0.0349F));

		PartDefinition cube_r103 = leftFace.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(74, 98).addBox(-0.336F, -0.4099F, 1.5774F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(0.7231F, 6.6791F, 33.341F, -0.5597F, 0.0087F, -0.0349F));

		PartDefinition cube_r104 = leftFace.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(104, 71).addBox(-0.336F, -2.4406F, -0.0309F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.7231F, 6.6791F, 33.341F, -1.6506F, 0.0087F, -0.0349F));

		PartDefinition cube_r105 = leftFace.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(62, 102).addBox(-0.336F, -0.1617F, 0.6907F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.7231F, 6.6791F, 33.341F, -1.7553F, 0.0087F, -0.0349F));

		PartDefinition cube_r106 = leftFace.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(57, 102).addBox(-0.3084F, 0.8678F, -0.7269F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.7231F, 6.6791F, 33.341F, -0.7099F, 0.0086F, -0.0872F));

		PartDefinition cube_r107 = leftFace.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(102, 52).addBox(-0.3084F, -0.3996F, -1.9077F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.7231F, 6.6791F, 33.341F, 0.25F, 0.0086F, -0.0872F));

		PartDefinition cube_r108 = leftFace.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(72, 104).addBox(-0.3084F, -1.9236F, -0.2785F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.7231F, 6.6791F, 33.341F, 1.559F, 0.0086F, -0.0872F));

		PartDefinition cube_r109 = leftFace.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(10, 103).addBox(-0.5F, -1.65F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F))
				.texOffs(103, 9).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.52F, 3.406F, 29.3839F, -1.8007F, 0.0086F, -0.0872F));

		PartDefinition cube_r110 = leftFace.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(103, 6).addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.5786F, 4.1582F, 28.5408F, 3.0862F, 0.0086F, -0.0872F));

		PartDefinition cube_r111 = leftFace.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(5, 103).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.6438F, 4.8691F, 28.9018F, 2.039F, 0.0086F, -0.0872F));

		PartDefinition cube_r112 = leftFace.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(103, 12).addBox(-0.5F, -1.3F, 0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F))
				.texOffs(92, 72).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.7037F, 5.5067F, 29.3813F, 0.6427F, 0.0086F, -0.0872F));

		PartDefinition cube_r113 = leftFace.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(40, 105).addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F))
				.texOffs(35, 105).addBox(-0.5F, -1.5F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.3244F, 1.3635F, 27.9155F, 1.21F, 0.0086F, -0.0872F));

		PartDefinition cube_r114 = leftFace.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(25, 105).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.3554F, 1.6443F, 28.6639F, 2.7808F, 0.0086F, -0.0872F));

		PartDefinition cube_r115 = leftFace.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(20, 105).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.4038F, 2.1364F, 29.2928F, -2.2371F, 0.0086F, -0.0872F));

		PartDefinition cube_r116 = leftFace.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(104, 104).addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.4397F, 2.6458F, 28.2832F, -1.888F, 0.0086F, -0.0872F));

		PartDefinition cube_r117 = leftFace.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(0, 105).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.3958F, 2.2102F, 27.6136F, -0.579F, 0.0086F, -0.0872F));

		PartDefinition cube_r118 = leftFace.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(104, 74).addBox(-0.5F, -0.5F, -0.05F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.3786F, 2.0501F, 27.2441F, 1.0354F, 0.0086F, -0.0872F));

		PartDefinition cube_r119 = leftFace.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(92, 68).addBox(-0.5F, -0.9F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.8176F, 6.6744F, 30.7464F, -0.7099F, 0.0086F, -0.0872F));

		PartDefinition cube_r120 = leftFace.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(59, 95).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.711F, 5.3668F, 31.6455F, -2.0625F, 0.0086F, -0.0872F));

		PartDefinition cube_r121 = leftFace.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(92, 56).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.093F)), PartPose.offsetAndRotation(0.643F, 4.5778F, 31.7593F, 2.9989F, 0.0086F, -0.0872F));

		PartDefinition cube_r122 = leftFace.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(79, 98).addBox(-0.5F, -0.9F, -1.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F))
				.texOffs(20, 95).addBox(-0.5F, -1.9F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.564F, 3.7605F, 30.8842F, 2.3881F, 0.0086F, -0.0872F));

		PartDefinition cube_r123 = leftFace.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(52, 102).addBox(-0.3084F, -0.1397F, 1.0262F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.7231F, 6.6791F, 33.341F, 2.7808F, 0.0086F, -0.0872F));

		PartDefinition cube_r124 = leftFace.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(40, 102).addBox(-0.3084F, 1.109F, -1.4023F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.7231F, 6.6791F, 33.341F, -2.0625F, 0.0086F, -0.0872F));

		PartDefinition cube_r125 = leftFace.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(73, 19).addBox(-0.3084F, -0.8293F, -2.0734F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.7231F, 6.6791F, 33.341F, -1.4517F, 0.0086F, -0.0872F));

		PartDefinition cube_r126 = leftFace.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(98, 3).addBox(-0.3084F, -2.1562F, -0.5452F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.7231F, 6.6791F, 33.341F, -0.4481F, 0.0086F, -0.0872F));

		PartDefinition cube_r127 = leftFace.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(61, 91).addBox(-0.3084F, -0.1987F, 0.1842F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.7231F, 6.6791F, 33.341F, 0.9045F, 0.0086F, -0.0872F));

		PartDefinition cube_r128 = leftFace.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(97, 97).addBox(-0.3084F, 0.2939F, -0.7503F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.7231F, 6.6791F, 33.341F, 2.0826F, 0.0086F, -0.0872F));

		PartDefinition cube_r129 = leftFace.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(91, 46).addBox(-0.336F, -0.6343F, -2.3798F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.7231F, 6.6791F, 33.341F, -3.0206F, 0.0087F, -0.0349F));

		PartDefinition cube_r130 = leftFace.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(102, 35).addBox(-0.3584F, -0.0754F, -0.9086F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(35, 102).addBox(-0.7334F, -0.0754F, -0.9086F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.35F)), PartPose.offsetAndRotation(0.7231F, 6.6791F, 33.341F, 2.6411F, 0.0086F, -0.0872F));

		PartDefinition cube_r131 = leftFace.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(104, 101).addBox(-0.5F, -0.3318F, 0.884F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(99, 77).addBox(-0.5F, -0.3318F, 0.684F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(1.075F, 9.6543F, 34.348F, -0.1876F, -0.0087F, 0.0F));

		PartDefinition cube_r132 = leftFace.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(69, 98).addBox(-0.5F, -0.1223F, 0.2708F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.075F, 9.6543F, 34.348F, 0.0305F, -0.0087F, 0.0F));

		PartDefinition cube_r133 = leftFace.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(99, 74).addBox(-0.5F, 1.3094F, -1.0939F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.075F, 9.6543F, 34.348F, 1.645F, -0.0087F, 0.0F));

		PartDefinition cube_r134 = leftFace.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(47, 100).addBox(-0.5F, 0.2378F, -1.4359F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.075F, 9.6543F, 34.348F, -0.4494F, -0.0087F, 0.0F));

		PartDefinition cube_r135 = leftFace.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(15, 100).addBox(-0.5F, -1.5447F, -1.6318F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(1.075F, 9.6543F, 34.348F, 0.7287F, -0.0087F, 0.0F));

		PartDefinition cube_r136 = leftFace.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(10, 100).addBox(-0.5F, -1.8889F, 0.8029F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.075F, 9.6543F, 34.348F, 2.0813F, -0.0087F, 0.0F));

		PartDefinition cube_r137 = leftFace.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(5, 100).addBox(-0.5F, 0.5292F, 0.61F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(1.075F, 9.6543F, 34.348F, -2.8493F, -0.0087F, 0.0F));

		PartDefinition cube_r138 = leftFace.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(99, 92).addBox(-0.5F, 0.4158F, -1.172F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.075F, 9.6543F, 34.348F, -1.6275F, -0.0087F, 0.0F));

		PartDefinition cube_r139 = leftFace.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(99, 80).addBox(-0.5F, -1.0157F, -1.0115F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(1.075F, 9.6543F, 34.348F, -0.2749F, -0.0087F, 0.0F));

		PartDefinition cube_r140 = leftFace.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(15, 95).addBox(-0.5F, -1.7177F, -0.4984F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.075F, 9.6543F, 34.348F, 1.3395F, -0.0087F, 0.0F));

		PartDefinition cube_r141 = leftFace.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(10, 95).addBox(-0.5F, -0.5162F, -0.0189F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(1.075F, 9.6543F, 34.348F, 1.165F, -0.0087F, 0.0F));

		PartDefinition cube_r142 = leftFace.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(47, 96).addBox(-0.5F, -1.2389F, -0.8619F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(1.075F, 9.6543F, 34.348F, 1.5577F, -0.0087F, 0.0F));

		PartDefinition cube_r143 = leftFace.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(67, 70).addBox(-0.8084F, -0.3053F, -0.2434F, 1.0F, 4.0F, 3.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(1.3201F, 7.8082F, 31.138F, 2.4023F, 0.0188F, -0.0863F));

		PartDefinition cube_r144 = leftFace.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(99, 104).addBox(-0.8084F, -6.2479F, 8.7908F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(1.3201F, 7.8082F, 31.138F, 1.7653F, 0.0188F, -0.0863F));

		PartDefinition cube_r145 = leftFace.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(102, 83).addBox(-0.8084F, -10.9749F, 0.9462F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.3201F, 7.8082F, 31.138F, 0.8926F, 0.0188F, -0.0863F));

		PartDefinition cube_r146 = leftFace.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(89, 104).addBox(-0.8084F, -2.1943F, 9.429F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.3201F, 7.8082F, 31.138F, 2.158F, 0.0188F, -0.0863F));

		PartDefinition cube_r147 = leftFace.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(98, 7).addBox(-0.8084F, -9.9662F, -1.3475F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.3201F, 7.8082F, 31.138F, 0.6745F, 0.0188F, -0.0863F));

		PartDefinition cube_r148 = leftFace.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(85, 74).addBox(-0.8084F, -1.0098F, -8.4085F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(1.3201F, 7.8082F, 31.138F, -0.8527F, 0.0188F, -0.0863F));

		PartDefinition cube_r149 = leftFace.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(98, 15).addBox(-0.8F, -0.9F, 0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.206F))
				.texOffs(98, 11).addBox(-0.8F, -0.2F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5113F, -0.1614F, 25.2644F, -1.8824F, 0.0188F, -0.0863F));

		PartDefinition cube_r150 = leftFace.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(83, 50).addBox(-0.5F, 3.3F, -0.2F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.198F))
				.texOffs(0, 71).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 4.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5518F, 2.6011F, 30.7112F, -2.0395F, 0.0188F, -0.0863F));

		PartDefinition cube_r151 = leftFace.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(71, 46).addBox(-0.775F, 0.25F, -2.05F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F))
				.texOffs(31, 71).addBox(-0.825F, -0.15F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(0.0476F, 4.712F, 35.0118F, -0.1274F, -0.5904F, -1.3193F));

		PartDefinition cube_r152 = leftFace.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(27, 82).addBox(-0.825F, -0.85F, -0.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.157F)), PartPose.offsetAndRotation(0.8968F, 2.5099F, 31.1097F, -0.1898F, -0.5057F, -1.3307F));

		PartDefinition cube_r153 = leftFace.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(86, 0).addBox(-2.825F, -0.85F, -0.15F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(0.8976F, 2.4853F, 31.0662F, -2.7394F, -1.2087F, 1.3652F));

		PartDefinition cube_r154 = leftFace.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(82, 24).addBox(-0.825F, -0.15F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(0.0947F, 2.9993F, 32.3126F, -0.1025F, -0.5057F, -1.3307F));

		PartDefinition cube_r155 = leftFace.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(94, 65).addBox(-1.825F, -0.15F, -0.15F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(0.1577F, 1.1722F, 28.7012F, -2.321F, -1.2247F, 1.3839F));

		PartDefinition cube_r156 = leftFace.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(82, 3).addBox(-0.825F, -0.15F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(0.1365F, 1.7534F, 29.9195F, -0.2684F, -0.3598F, -0.8711F));

		PartDefinition cube_r157 = leftFace.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(79, 41).addBox(-0.85F, -0.15F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(0.2043F, 0.6339F, 27.4638F, -0.3518F, -0.2161F, -0.4887F));

		PartDefinition cube_r158 = leftFace.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(85, 79).addBox(-0.5F, -6.2F, -0.2F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F))
				.texOffs(47, 72).addBox(-0.5F, -5.8F, -0.2F, 1.0F, 6.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5518F, 2.6011F, 30.7112F, -2.0546F, 0.0544F, -0.0212F));

		PartDefinition cube_r159 = leftFace.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(15, 103).addBox(-0.4349F, -5.3631F, 0.5025F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.3439F, 2.9548F, 26.1071F, -2.1909F, -0.1522F, -0.222F));

		PartDefinition cube_r160 = leftFace.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(92, 76).addBox(-0.4349F, -4.1523F, -0.8408F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.3439F, 2.9548F, 26.1071F, -2.3218F, -0.1522F, -0.222F));

		PartDefinition cube_r161 = leftFace.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(73, 92).addBox(-0.4349F, -2.9288F, -1.118F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F))
				.texOffs(9, 87).addBox(-0.4349F, -1.2288F, -0.618F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.3439F, 2.9548F, 26.1071F, -2.4527F, -0.1522F, -0.222F));

		PartDefinition cube_r162 = leftFace.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(40, 94).addBox(-0.6349F, 2.7959F, 1.701F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.3439F, 2.9548F, 26.1071F, -3.0635F, -0.1522F, -0.222F));

		PartDefinition cube_r163 = leftFace.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(33, 93).addBox(-0.5099F, 2.7843F, 1.4816F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.3439F, 2.9548F, 26.1071F, -2.889F, -0.1522F, -0.222F));

		PartDefinition cube_r164 = leftFace.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(9, 82).addBox(-0.3848F, 2.4132F, 0.0781F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.3439F, 2.9548F, 26.1071F, -2.7145F, -0.1522F, -0.222F));

		PartDefinition cube_r165 = leftFace.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(82, 8).addBox(-0.4349F, 1.5278F, -0.0302F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.3439F, 2.9548F, 26.1071F, -2.6272F, -0.1522F, -0.222F));

		PartDefinition cube_r166 = leftFace.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(80, 92).addBox(-0.4349F, 0.1744F, 0.0863F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.3439F, 2.9548F, 26.1071F, -2.5399F, -0.1522F, -0.222F));

		PartDefinition cube_r167 = leftFace.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(36, 83).addBox(-0.8084F, 3.8522F, -1.5888F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.3201F, 7.8082F, 31.138F, -2.3362F, 0.0188F, -0.0863F));

		PartDefinition cube_r168 = leftFace.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(5, 95).addBox(-0.8084F, 0.1195F, 3.2451F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(1.3201F, 7.8082F, 31.138F, 2.5071F, 0.0188F, -0.0863F));

		PartDefinition cube_r169 = leftFace.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(76, 52).addBox(-0.8084F, -0.4836F, 2.3483F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.3201F, 7.8082F, 31.138F, 2.3325F, 0.0188F, -0.0863F));

		PartDefinition cube_r170 = leftFace.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(102, 98).addBox(-0.5F, -0.5F, -0.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.7047F, 9.9227F, 36.7764F, -0.9542F, -1.3506F, 2.5796F));

		PartDefinition cube_r171 = leftFace.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(102, 95).addBox(-1.0F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(1.0995F, 9.9542F, 37.3953F, -0.5214F, -1.205F, 2.1293F));

		PartDefinition cube_r172 = leftFace.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(104, 55).addBox(-0.7441F, -0.7703F, -0.3141F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.0475F, 10.1555F, 37.2787F, -0.42F, -0.5513F, 0.2229F));

		PartDefinition cube_r173 = leftFace.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(68, 92).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(1.1915F, 5.9632F, 36.8032F, -0.7514F, -0.4919F, 0.4024F));

		PartDefinition cube_r174 = leftFace.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(104, 41).addBox(-0.7441F, -0.7319F, 0.0207F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(1.0475F, 10.1555F, 37.2787F, 0.1647F, -0.5513F, 0.2229F));

		PartDefinition cube_r175 = leftFace.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(103, 24).addBox(-0.7441F, -0.1784F, -0.77F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(103, 21).addBox(-0.7441F, -0.1784F, -0.97F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F))
				.texOffs(103, 18).addBox(-0.7441F, -0.0784F, -0.97F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(103, 15).addBox(-0.7441F, -0.0784F, -0.57F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F))
				.texOffs(103, 27).addBox(-0.6441F, 0.0216F, 0.33F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(103, 3).addBox(-0.6441F, 0.0216F, -0.07F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(1.0475F, 10.1555F, 37.2787F, 1.1508F, -0.5513F, 0.2229F));

		PartDefinition cube_r176 = leftFace.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(64, 98).addBox(-0.5F, -0.5F, -0.65F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.8012F, 9.9543F, 35.7884F, -1.5359F, 0.0175F, 3.1416F));

		PartDefinition cube_r177 = leftFace.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(42, 98).addBox(0.0F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(1.299F, 7.8435F, 35.9143F, 0.5145F, 0.026F, 3.1264F));

		PartDefinition cube_r178 = leftFace.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(37, 98).addBox(-0.5F, -0.5F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.8131F, 9.0563F, 35.1047F, 0.5149F, 0.0175F, 3.1416F));

		PartDefinition cube_r179 = leftFace.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(94, 104).addBox(-0.5F, -0.1F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.8093F, 9.3918F, 35.3225F, -0.576F, 0.0175F, 3.1416F));

		PartDefinition cube_r180 = leftFace.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(104, 91).addBox(0.0F, 0.0F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(1.2891F, 9.5853F, 36.4854F, -1.0559F, 0.0175F, 3.1416F));

		PartDefinition rightFace = head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2979F, -10.615F, -35.8902F, 0.0F, -0.0175F, 0.0F));

		PartDefinition cube_r181 = rightFace.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(85, 69).mirror().addBox(-0.664F, -0.3942F, -1.6818F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(-0.7231F, 6.6791F, 33.341F, 1.3165F, -0.0087F, 0.0349F));

		PartDefinition cube_r182 = rightFace.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(95, 50).mirror().addBox(-0.664F, 0.1984F, 0.5053F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.7231F, 6.6791F, 33.341F, 0.2257F, -0.0087F, 0.0349F));

		PartDefinition cube_r183 = rightFace.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(74, 98).mirror().addBox(-0.664F, -0.4099F, 1.5774F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(-0.7231F, 6.6791F, 33.341F, -0.5597F, -0.0087F, 0.0349F));

		PartDefinition cube_r184 = rightFace.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(104, 71).mirror().addBox(-0.664F, -2.4406F, -0.0309F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(-0.7231F, 6.6791F, 33.341F, -1.6506F, -0.0087F, 0.0349F));

		PartDefinition cube_r185 = rightFace.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(62, 102).mirror().addBox(-0.664F, -0.1617F, 0.6907F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.7231F, 6.6791F, 33.341F, -1.7553F, -0.0087F, 0.0349F));

		PartDefinition cube_r186 = rightFace.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(57, 102).mirror().addBox(-0.6916F, 0.8678F, -0.7269F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.7231F, 6.6791F, 33.341F, -0.7099F, -0.0086F, 0.0872F));

		PartDefinition cube_r187 = rightFace.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(102, 52).mirror().addBox(-0.6916F, -0.3996F, -1.9077F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(-0.7231F, 6.6791F, 33.341F, 0.25F, -0.0086F, 0.0872F));

		PartDefinition cube_r188 = rightFace.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(72, 104).mirror().addBox(-0.6916F, -1.9236F, -0.2785F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.7231F, 6.6791F, 33.341F, 1.559F, -0.0086F, 0.0872F));

		PartDefinition cube_r189 = rightFace.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(10, 103).mirror().addBox(-0.5F, -1.65F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false)
				.texOffs(103, 9).mirror().addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.52F, 3.406F, 29.3839F, -1.8007F, -0.0086F, 0.0872F));

		PartDefinition cube_r190 = rightFace.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(103, 6).mirror().addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.5786F, 4.1582F, 28.5408F, 3.0862F, -0.0086F, 0.0872F));

		PartDefinition cube_r191 = rightFace.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(5, 103).mirror().addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.6438F, 4.8691F, 28.9018F, 2.039F, -0.0086F, 0.0872F));

		PartDefinition cube_r192 = rightFace.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(103, 12).mirror().addBox(-0.5F, -1.3F, 0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false)
				.texOffs(92, 72).mirror().addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(-0.7037F, 5.5067F, 29.3813F, 0.6427F, -0.0086F, 0.0872F));

		PartDefinition cube_r193 = rightFace.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(40, 105).mirror().addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false)
				.texOffs(35, 105).mirror().addBox(-0.5F, -1.5F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.3244F, 1.3635F, 27.9155F, 1.21F, -0.0086F, 0.0872F));

		PartDefinition cube_r194 = rightFace.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(25, 105).mirror().addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.3554F, 1.6443F, 28.6639F, 2.7808F, -0.0086F, 0.0872F));

		PartDefinition cube_r195 = rightFace.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(20, 105).mirror().addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.4038F, 2.1364F, 29.2928F, -2.2371F, -0.0086F, 0.0872F));

		PartDefinition cube_r196 = rightFace.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(104, 104).mirror().addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.4397F, 2.6458F, 28.2832F, -1.888F, -0.0086F, 0.0872F));

		PartDefinition cube_r197 = rightFace.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(0, 105).mirror().addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.3958F, 2.2102F, 27.6136F, -0.579F, -0.0086F, 0.0872F));

		PartDefinition cube_r198 = rightFace.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(104, 74).mirror().addBox(-0.5F, -0.5F, -0.05F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.3786F, 2.0501F, 27.2441F, 1.0354F, -0.0086F, 0.0872F));

		PartDefinition cube_r199 = rightFace.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(92, 68).mirror().addBox(-0.5F, -0.9F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.8176F, 6.6744F, 30.7464F, -0.7099F, -0.0086F, 0.0872F));

		PartDefinition cube_r200 = rightFace.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(59, 95).mirror().addBox(-0.5F, -0.1F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.711F, 5.3668F, 31.6455F, -2.0625F, -0.0086F, 0.0872F));

		PartDefinition cube_r201 = rightFace.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(92, 56).mirror().addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.093F)).mirror(false), PartPose.offsetAndRotation(-0.643F, 4.5778F, 31.7593F, 2.9989F, -0.0086F, 0.0872F));

		PartDefinition cube_r202 = rightFace.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(79, 98).mirror().addBox(-0.5F, -0.9F, -1.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false)
				.texOffs(20, 95).mirror().addBox(-0.5F, -1.9F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.564F, 3.7605F, 30.8842F, 2.3881F, -0.0086F, 0.0872F));

		PartDefinition cube_r203 = rightFace.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(52, 102).mirror().addBox(-0.6916F, -0.1397F, 1.0262F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(-0.7231F, 6.6791F, 33.341F, 2.7808F, -0.0086F, 0.0872F));

		PartDefinition cube_r204 = rightFace.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(40, 102).mirror().addBox(-0.6916F, 1.109F, -1.4023F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.7231F, 6.6791F, 33.341F, -2.0625F, -0.0086F, 0.0872F));

		PartDefinition cube_r205 = rightFace.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(73, 19).mirror().addBox(-0.6916F, -0.8293F, -2.0734F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.7231F, 6.6791F, 33.341F, -1.4517F, -0.0086F, 0.0872F));

		PartDefinition cube_r206 = rightFace.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(98, 3).mirror().addBox(-0.6916F, -2.1562F, -0.5452F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(-0.7231F, 6.6791F, 33.341F, -0.4481F, -0.0086F, 0.0872F));

		PartDefinition cube_r207 = rightFace.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(61, 91).mirror().addBox(-0.6916F, -0.1987F, 0.1842F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.7231F, 6.6791F, 33.341F, 0.9045F, -0.0086F, 0.0872F));

		PartDefinition cube_r208 = rightFace.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(97, 97).mirror().addBox(-0.6916F, 0.2939F, -0.7503F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(-0.7231F, 6.6791F, 33.341F, 2.0826F, -0.0086F, 0.0872F));

		PartDefinition cube_r209 = rightFace.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(91, 46).mirror().addBox(-0.664F, -0.6343F, -2.3798F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.7231F, 6.6791F, 33.341F, -3.0206F, -0.0087F, 0.0349F));

		PartDefinition cube_r210 = rightFace.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(102, 35).mirror().addBox(-0.6416F, -0.0754F, -0.9086F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(35, 102).mirror().addBox(-0.2666F, -0.0754F, -0.9086F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.35F)).mirror(false), PartPose.offsetAndRotation(-0.7231F, 6.6791F, 33.341F, 2.6411F, -0.0086F, 0.0872F));

		PartDefinition cube_r211 = rightFace.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(104, 101).mirror().addBox(-0.5F, -0.3318F, 0.884F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(99, 77).mirror().addBox(-0.5F, -0.3318F, 0.684F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-1.075F, 9.6543F, 34.348F, -0.1876F, 0.0087F, 0.0F));

		PartDefinition cube_r212 = rightFace.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(69, 98).mirror().addBox(-0.5F, -0.1223F, 0.2708F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.075F, 9.6543F, 34.348F, 0.0305F, 0.0087F, 0.0F));

		PartDefinition cube_r213 = rightFace.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(99, 74).mirror().addBox(-0.5F, 1.3094F, -1.0939F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.075F, 9.6543F, 34.348F, 1.645F, 0.0087F, 0.0F));

		PartDefinition cube_r214 = rightFace.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(47, 100).mirror().addBox(-0.5F, 0.2378F, -1.4359F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.075F, 9.6543F, 34.348F, -0.4494F, 0.0087F, 0.0F));

		PartDefinition cube_r215 = rightFace.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(15, 100).mirror().addBox(-0.5F, -1.5447F, -1.6318F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-1.075F, 9.6543F, 34.348F, 0.7287F, 0.0087F, 0.0F));

		PartDefinition cube_r216 = rightFace.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(10, 100).mirror().addBox(-0.5F, -1.8889F, 0.8029F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.075F, 9.6543F, 34.348F, 2.0813F, 0.0087F, 0.0F));

		PartDefinition cube_r217 = rightFace.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(5, 100).mirror().addBox(-0.5F, 0.5292F, 0.61F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-1.075F, 9.6543F, 34.348F, -2.8493F, 0.0087F, 0.0F));

		PartDefinition cube_r218 = rightFace.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(99, 92).mirror().addBox(-0.5F, 0.4158F, -1.172F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.075F, 9.6543F, 34.348F, -1.6275F, 0.0087F, 0.0F));

		PartDefinition cube_r219 = rightFace.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(99, 80).mirror().addBox(-0.5F, -1.0157F, -1.0115F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-1.075F, 9.6543F, 34.348F, -0.2749F, 0.0087F, 0.0F));

		PartDefinition cube_r220 = rightFace.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(15, 95).mirror().addBox(-0.5F, -1.7177F, -0.4984F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.075F, 9.6543F, 34.348F, 1.3395F, 0.0087F, 0.0F));

		PartDefinition cube_r221 = rightFace.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(10, 95).mirror().addBox(-0.5F, -0.5162F, -0.0189F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-1.075F, 9.6543F, 34.348F, 1.165F, 0.0087F, 0.0F));

		PartDefinition cube_r222 = rightFace.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(47, 96).mirror().addBox(-0.5F, -1.2389F, -0.8619F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-1.075F, 9.6543F, 34.348F, 1.5577F, 0.0087F, 0.0F));

		PartDefinition cube_r223 = rightFace.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(67, 70).mirror().addBox(-0.1916F, -0.3053F, -0.2434F, 1.0F, 4.0F, 3.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-1.3201F, 7.8082F, 31.138F, 2.4023F, -0.0188F, 0.0863F));

		PartDefinition cube_r224 = rightFace.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(99, 104).mirror().addBox(-0.1916F, -6.2479F, 8.7908F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-1.3201F, 7.8082F, 31.138F, 1.7653F, -0.0188F, 0.0863F));

		PartDefinition cube_r225 = rightFace.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(102, 83).mirror().addBox(-0.1916F, -10.9749F, 0.9462F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.3201F, 7.8082F, 31.138F, 0.8926F, -0.0188F, 0.0863F));

		PartDefinition cube_r226 = rightFace.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(89, 104).mirror().addBox(-0.1916F, -2.1943F, 9.429F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.3201F, 7.8082F, 31.138F, 2.158F, -0.0188F, 0.0863F));

		PartDefinition cube_r227 = rightFace.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(98, 7).mirror().addBox(-0.1916F, -9.9662F, -1.3475F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.3201F, 7.8082F, 31.138F, 0.6745F, -0.0188F, 0.0863F));

		PartDefinition cube_r228 = rightFace.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(85, 74).mirror().addBox(-0.1916F, -1.0098F, -8.4085F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-1.3201F, 7.8082F, 31.138F, -0.8527F, -0.0188F, 0.0863F));

		PartDefinition cube_r229 = rightFace.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(98, 15).mirror().addBox(-0.2F, -0.9F, 0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false)
				.texOffs(98, 11).mirror().addBox(-0.2F, -0.2F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.5113F, -0.1614F, 25.2644F, -1.8824F, -0.0188F, 0.0863F));

		PartDefinition cube_r230 = rightFace.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(83, 50).mirror().addBox(-0.5F, 3.3F, -0.2F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(0, 71).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 4.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.5518F, 2.6011F, 30.7112F, -2.0395F, -0.0188F, 0.0863F));

		PartDefinition cube_r231 = rightFace.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(71, 46).mirror().addBox(-0.225F, 0.25F, -2.05F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(31, 71).mirror().addBox(-0.175F, -0.15F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.154F)).mirror(false), PartPose.offsetAndRotation(-0.0476F, 4.712F, 35.0118F, -0.1274F, 0.5904F, 1.3193F));

		PartDefinition cube_r232 = rightFace.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(27, 82).mirror().addBox(-0.175F, -0.85F, -0.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.157F)).mirror(false), PartPose.offsetAndRotation(-0.8968F, 2.5099F, 31.1097F, -0.1898F, 0.5057F, 1.3307F));

		PartDefinition cube_r233 = rightFace.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(86, 0).mirror().addBox(-0.175F, -0.85F, -0.15F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.154F)).mirror(false), PartPose.offsetAndRotation(-0.8976F, 2.4853F, 31.0662F, -2.7394F, 1.2087F, -1.3652F));

		PartDefinition cube_r234 = rightFace.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(82, 24).mirror().addBox(-0.175F, -0.15F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.154F)).mirror(false), PartPose.offsetAndRotation(-0.0947F, 2.9993F, 32.3126F, -0.1025F, 0.5057F, 1.3307F));

		PartDefinition cube_r235 = rightFace.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(94, 65).mirror().addBox(-0.175F, -0.15F, -0.15F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.154F)).mirror(false), PartPose.offsetAndRotation(-0.1577F, 1.1722F, 28.7012F, -2.321F, 1.2247F, -1.3839F));

		PartDefinition cube_r236 = rightFace.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(82, 3).mirror().addBox(-0.175F, -0.15F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.154F)).mirror(false), PartPose.offsetAndRotation(-0.1365F, 1.7534F, 29.9195F, -0.2684F, 0.3598F, 0.8711F));

		PartDefinition cube_r237 = rightFace.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(79, 41).mirror().addBox(-0.15F, -0.15F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.154F)).mirror(false), PartPose.offsetAndRotation(-0.2043F, 0.6339F, 27.4638F, -0.3518F, 0.2161F, 0.4887F));

		PartDefinition cube_r238 = rightFace.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(85, 79).mirror().addBox(-0.5F, -6.2F, -0.2F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(47, 72).mirror().addBox(-0.5F, -5.8F, -0.2F, 1.0F, 6.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.5518F, 2.6011F, 30.7112F, -2.0546F, -0.0544F, 0.0212F));

		PartDefinition cube_r239 = rightFace.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(15, 103).mirror().addBox(-0.5651F, -5.3631F, 0.5025F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.3439F, 2.9548F, 26.1071F, -2.1909F, 0.1522F, 0.222F));

		PartDefinition cube_r240 = rightFace.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(92, 76).mirror().addBox(-0.5651F, -4.1523F, -0.8408F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.3439F, 2.9548F, 26.1071F, -2.3218F, 0.1522F, 0.222F));

		PartDefinition cube_r241 = rightFace.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(73, 92).mirror().addBox(-0.5651F, -2.9288F, -1.118F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(9, 87).mirror().addBox(-0.5651F, -1.2288F, -0.618F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.3439F, 2.9548F, 26.1071F, -2.4527F, 0.1522F, 0.222F));

		PartDefinition cube_r242 = rightFace.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(40, 94).mirror().addBox(-0.3652F, 2.7959F, 1.701F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.3439F, 2.9548F, 26.1071F, -3.0635F, 0.1522F, 0.222F));

		PartDefinition cube_r243 = rightFace.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(33, 93).mirror().addBox(-0.4902F, 2.7843F, 1.4816F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.3439F, 2.9548F, 26.1071F, -2.889F, 0.1522F, 0.222F));

		PartDefinition cube_r244 = rightFace.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(9, 82).mirror().addBox(-0.6151F, 2.4132F, 0.0781F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.3439F, 2.9548F, 26.1071F, -2.7145F, 0.1522F, 0.222F));

		PartDefinition cube_r245 = rightFace.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(82, 8).mirror().addBox(-0.5651F, 1.5278F, -0.0302F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.3439F, 2.9548F, 26.1071F, -2.6272F, 0.1522F, 0.222F));

		PartDefinition cube_r246 = rightFace.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(80, 92).mirror().addBox(-0.5651F, 0.1744F, 0.0863F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.3439F, 2.9548F, 26.1071F, -2.5399F, 0.1522F, 0.222F));

		PartDefinition cube_r247 = rightFace.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(36, 83).mirror().addBox(-0.1916F, 3.8522F, -1.5888F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.3201F, 7.8082F, 31.138F, -2.3362F, -0.0188F, 0.0863F));

		PartDefinition cube_r248 = rightFace.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(5, 95).mirror().addBox(-0.1916F, 0.1195F, 3.2451F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-1.3201F, 7.8082F, 31.138F, 2.5071F, -0.0188F, 0.0863F));

		PartDefinition cube_r249 = rightFace.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(76, 52).mirror().addBox(-0.1916F, -0.4836F, 2.3483F, 1.0F, 4.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.3201F, 7.8082F, 31.138F, 2.3325F, -0.0188F, 0.0863F));

		PartDefinition cube_r250 = rightFace.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(102, 98).mirror().addBox(-0.5F, -0.5F, -0.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.7047F, 9.9227F, 36.7764F, -0.9542F, 1.3506F, -2.5796F));

		PartDefinition cube_r251 = rightFace.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(102, 95).mirror().addBox(0.0F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(-1.0995F, 9.9542F, 37.3953F, -0.5214F, 1.205F, -2.1293F));

		PartDefinition cube_r252 = rightFace.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(104, 55).mirror().addBox(-0.2559F, -0.7703F, -0.3141F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.0475F, 10.1555F, 37.2787F, -0.42F, 0.5513F, -0.2229F));

		PartDefinition cube_r253 = rightFace.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(68, 92).mirror().addBox(0.0F, 0.0F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-1.1915F, 5.9632F, 36.8032F, -0.7514F, 0.4919F, -0.4024F));

		PartDefinition cube_r254 = rightFace.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(104, 41).mirror().addBox(-0.2559F, -0.7319F, 0.0207F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-1.0475F, 10.1555F, 37.2787F, 0.1647F, 0.5513F, -0.2229F));

		PartDefinition cube_r255 = rightFace.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(103, 24).mirror().addBox(-0.2559F, -0.1784F, -0.77F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(103, 21).mirror().addBox(-0.2559F, -0.1784F, -0.97F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false)
				.texOffs(103, 18).mirror().addBox(-0.2559F, -0.0784F, -0.97F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(103, 15).mirror().addBox(-0.2559F, -0.0784F, -0.57F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(103, 27).mirror().addBox(-0.3559F, 0.0216F, 0.33F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(103, 3).mirror().addBox(-0.3559F, 0.0216F, -0.07F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-1.0475F, 10.1555F, 37.2787F, 1.1508F, 0.5513F, -0.2229F));

		PartDefinition cube_r256 = rightFace.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(64, 98).mirror().addBox(-0.5F, -0.5F, -0.65F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.8012F, 9.9543F, 35.7884F, -1.5359F, -0.0175F, -3.1416F));

		PartDefinition cube_r257 = rightFace.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(42, 98).mirror().addBox(-1.0F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-1.299F, 7.8435F, 35.9143F, 0.5145F, -0.026F, -3.1264F));

		PartDefinition cube_r258 = rightFace.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(37, 98).mirror().addBox(-0.5F, -0.5F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.8131F, 9.0563F, 35.1047F, 0.5149F, -0.0175F, -3.1416F));

		PartDefinition cube_r259 = rightFace.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(94, 104).mirror().addBox(-0.5F, -0.1F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(-0.8093F, 9.3918F, 35.3225F, -0.576F, -0.0175F, -3.1416F));

		PartDefinition cube_r260 = rightFace.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(104, 91).mirror().addBox(-1.0F, 0.0F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-1.2891F, 9.5853F, 36.4854F, -1.0559F, -0.0175F, -3.1416F));

		PartDefinition leftwing1 = chest1.addOrReplaceChild("leftwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(3.498F, 4.2547F, 1.1887F, 2.2737F, -1.1215F, -1.4581F));

		PartDefinition cube_r261 = leftwing1.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(30, 104).addBox(-1.0F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.1335F, -0.1529F, -1.1657F, -1.0656F, 0.6588F, 0.3265F));

		PartDefinition cube_r262 = leftwing1.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(103, 45).addBox(-0.5F, -0.1F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.3861F, 0.0166F, -1.5749F, -1.0076F, 0.7716F, 0.4147F));

		PartDefinition cube_r263 = leftwing1.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(95, 0).addBox(-0.55F, 0.475F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(4.8925F, -0.548F, -0.212F, -1.159F, 0.2975F, 0.1274F));

		PartDefinition cube_r264 = leftwing1.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(73, 0).addBox(-2.5F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(2.3435F, -0.5682F, -0.1631F, -1.1421F, 0.4011F, 0.1766F));

		PartDefinition cube_r265 = leftwing1.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(85, 61).addBox(-0.5F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-1.7277F, -1.3357F, 1.6898F, -1.1143F, 0.5194F, 0.2391F));

		PartDefinition cube_r266 = leftwing1.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(45, 103).addBox(-0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.3159F, -0.6508F, 0.0364F, -1.1767F, -0.0806F, -0.0335F));

		PartDefinition cube_r267 = leftwing1.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(90, 50).addBox(-0.1F, -2.7F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0698F, -0.8267F, 0.4611F, -0.879F, -0.9275F, -0.5853F));

		PartDefinition cube_r268 = leftwing1.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(82, 33).addBox(-0.7F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.746F, -0.6893F, 0.1293F, 1.0483F, 0.6968F, 2.7876F));

		PartDefinition cube_r269 = leftwing1.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(103, 30).addBox(-0.6F, -0.625F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.1119F, -0.3765F, -0.6259F, -1.1207F, 0.4959F, 0.226F));

		PartDefinition leftwing2 = leftwing1.addOrReplaceChild("leftwing2", CubeListBuilder.create().texOffs(57, 64).addBox(-1.3789F, -0.0386F, -0.1429F, 1.0F, 15.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.8882F, 0.6394F, -2.0498F, -2.202F, -0.3027F, -2.5022F));

		PartDefinition cube_r270 = leftwing2.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(62, 64).addBox(-0.5F, -7.5F, -0.5F, 1.0F, 15.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.1789F, 7.4614F, -0.4429F, 0.0F, 0.0F, 0.0175F));

		PartDefinition cube_r271 = leftwing2.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(98, 31).addBox(-1.5825F, -2.1368F, -0.5944F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.0364F, 15.4119F, 0.461F, 0.0F, -1.5708F, 0.4712F));

		PartDefinition cube_r272 = leftwing2.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(77, 104).addBox(-1.5825F, -0.6255F, -0.545F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.0364F, 15.4119F, 0.461F, 0.0F, -1.5708F, 0.6109F));

		PartDefinition leftwing3 = leftwing2.addOrReplaceChild("leftwing3", CubeListBuilder.create().texOffs(49, 90).addBox(-0.4096F, 0.6238F, 0.049F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.115F)), PartPose.offsetAndRotation(-0.5518F, 15.0968F, -0.6686F, 0.0864F, 0.4352F, 1.229F));

		PartDefinition cube_r273 = leftwing3.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(104, 80).addBox(0.7F, -0.8F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.095F))
				.texOffs(104, 61).addBox(-0.2F, -0.8F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(-0.6096F, 0.9238F, 0.549F, 0.0F, 0.0F, -0.48F));

		PartDefinition lefthand2 = leftwing3.addOrReplaceChild("lefthand2", CubeListBuilder.create().texOffs(25, 64).addBox(-2.0495F, -0.3636F, -0.0678F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.029F, 3.7482F, 0.5802F, -0.1576F, -0.6581F, -0.3551F));

		PartDefinition leftwing4 = leftwing3.addOrReplaceChild("leftwing4", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5603F, 3.6976F, 0.6313F, 1.7236F, 0.1948F, -1.0974F));

		PartDefinition cube_r274 = leftwing4.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(25, 52).addBox(-0.425F, -0.55F, -9.5F, 1.0F, 1.0F, 10.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.3799F, -0.0164F, 8.846F, 0.0F, 0.0F, 0.6981F));

		PartDefinition leftwing5 = leftwing4.addOrReplaceChild("leftwing5", CubeListBuilder.create().texOffs(29, 37).addBox(-0.1F, -0.9F, -0.1F, 1.0F, 1.0F, 13.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.8538F, 0.0428F, 9.246F, 0.2194F, -0.0198F, 0.6942F));

		PartDefinition leftwing6 = leftwing5.addOrReplaceChild("leftwing6", CubeListBuilder.create().texOffs(0, 37).addBox(-0.1F, -0.9F, -0.1F, 1.0F, 1.0F, 13.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.0F, 12.8F, 0.1928F, 0.0659F, -0.0426F));

		PartDefinition leftwing7 = leftwing6.addOrReplaceChild("leftwing7", CubeListBuilder.create().texOffs(48, 52).addBox(-0.1F, -0.9F, -0.1F, 1.0F, 1.0F, 10.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.0F, 12.8F, 0.0873F, 0.1309F, 0.0F));

		PartDefinition rightwing1 = chest1.addOrReplaceChild("rightwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.5695F, 4.2547F, 1.1887F, 0.1709F, 0.2982F, -0.8174F));

		PartDefinition cube_r275 = rightwing1.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(30, 104).mirror().addBox(0.0F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-5.1335F, -0.1529F, -1.1657F, -1.0656F, -0.6588F, -0.3265F));

		PartDefinition cube_r276 = rightwing1.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(103, 45).mirror().addBox(-0.5F, -0.1F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-5.3861F, 0.0166F, -1.5749F, -1.0076F, -0.7716F, -0.4147F));

		PartDefinition cube_r277 = rightwing1.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(95, 0).mirror().addBox(-1.45F, 0.475F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(-4.8925F, -0.548F, -0.212F, -1.159F, -0.2975F, -0.1274F));

		PartDefinition cube_r278 = rightwing1.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(73, 0).mirror().addBox(-2.5F, -0.5F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)).mirror(false), PartPose.offsetAndRotation(-2.3435F, -0.5682F, -0.1631F, -1.1421F, -0.4011F, -0.1766F));

		PartDefinition cube_r279 = rightwing1.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(85, 61).mirror().addBox(-2.5F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)).mirror(false), PartPose.offsetAndRotation(1.7277F, -1.3357F, 1.6898F, -1.1143F, -0.5194F, -0.2391F));

		PartDefinition cube_r280 = rightwing1.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(45, 103).mirror().addBox(-0.9F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.3159F, -0.6508F, 0.0364F, -1.1767F, 0.0806F, 0.0335F));

		PartDefinition cube_r281 = rightwing1.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(90, 50).mirror().addBox(-0.9F, -2.7F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.0698F, -0.8267F, 0.4611F, -0.879F, 0.9275F, 0.5853F));

		PartDefinition cube_r282 = rightwing1.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(82, 33).mirror().addBox(-2.3F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.746F, -0.6893F, 0.1293F, 1.0483F, -0.6968F, -2.7876F));

		PartDefinition cube_r283 = rightwing1.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(103, 30).mirror().addBox(-0.4F, -0.625F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.008F)).mirror(false), PartPose.offsetAndRotation(0.1119F, -0.3765F, -0.6259F, -1.1207F, -0.4959F, -0.226F));

		PartDefinition rightwing2 = rightwing1.addOrReplaceChild("rightwing2", CubeListBuilder.create().texOffs(57, 64).mirror().addBox(0.3789F, -0.0386F, -0.1429F, 1.0F, 15.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-4.8882F, 0.6394F, -2.0498F, -2.1776F, -0.1563F, 2.8242F));

		PartDefinition cube_r284 = rightwing2.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(62, 64).mirror().addBox(-0.5F, -7.5F, -0.5F, 1.0F, 15.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.1789F, 7.4614F, -0.4429F, 0.0F, 0.0F, -0.0175F));

		PartDefinition cube_r285 = rightwing2.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(98, 31).mirror().addBox(0.5825F, -2.1368F, -0.5944F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.21F)).mirror(false), PartPose.offsetAndRotation(-0.0364F, 15.4119F, 0.461F, 0.0F, 1.5708F, -0.4712F));

		PartDefinition cube_r286 = rightwing2.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(77, 104).mirror().addBox(0.5825F, -0.6255F, -0.545F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)).mirror(false), PartPose.offsetAndRotation(-0.0364F, 15.4119F, 0.461F, 0.0F, 1.5708F, -0.6109F));

		PartDefinition rightwing3 = rightwing2.addOrReplaceChild("rightwing3", CubeListBuilder.create().texOffs(49, 90).mirror().addBox(-0.5904F, 0.6238F, 0.049F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.115F)).mirror(false), PartPose.offsetAndRotation(0.5518F, 15.0968F, -0.6686F, -0.1759F, -0.4089F, -0.6061F));

		PartDefinition cube_r287 = rightwing3.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(104, 80).mirror().addBox(-1.7F, -0.8F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.095F)).mirror(false)
				.texOffs(104, 61).mirror().addBox(-0.8F, -0.8F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.095F)).mirror(false), PartPose.offsetAndRotation(0.6096F, 0.9238F, 0.549F, 0.0F, 0.0F, 0.48F));

		PartDefinition righthand2 = rightwing3.addOrReplaceChild("righthand2", CubeListBuilder.create().texOffs(25, 64).mirror().addBox(-0.9505F, -0.3636F, -0.0678F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4942F, 4.5147F, 0.5027F, -0.1133F, 0.3883F, -0.3397F));

		PartDefinition rightwing4 = rightwing3.addOrReplaceChild("rightwing4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5603F, 3.6976F, 0.6313F, 1.7998F, -0.0931F, 0.578F));

		PartDefinition cube_r288 = rightwing4.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(25, 52).mirror().addBox(-0.575F, -0.55F, -9.5F, 1.0F, 1.0F, 10.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.3799F, -0.0164F, 8.846F, 0.0F, 0.0F, -0.6981F));

		PartDefinition rightwing5 = rightwing4.addOrReplaceChild("rightwing5", CubeListBuilder.create().texOffs(29, 37).mirror().addBox(-0.9F, -0.9F, -0.1F, 1.0F, 1.0F, 13.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.8538F, 0.0428F, 9.246F, 0.2194F, 0.0198F, -0.6942F));

		PartDefinition rightwing6 = rightwing5.addOrReplaceChild("rightwing6", CubeListBuilder.create().texOffs(0, 37).mirror().addBox(-0.9F, -0.9F, -0.1F, 1.0F, 1.0F, 13.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 12.8F, 0.1928F, -0.0659F, 0.0426F));

		PartDefinition rightwing7 = rightwing6.addOrReplaceChild("rightwing7", CubeListBuilder.create().texOffs(48, 52).mirror().addBox(-0.9F, -0.9F, -0.1F, 1.0F, 1.0F, 10.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, 12.8F, 0.0873F, -0.1309F, 0.0F));

		PartDefinition body = chest1.addOrReplaceChild("body", CubeListBuilder.create().texOffs(13, 65).addBox(-0.5357F, -0.5081F, -0.0684F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.3212F, 1.9887F, -0.1048F, 0.0434F, -0.0046F));

		PartDefinition cube_r289 = body.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(106, 64).addBox(-0.0357F, -0.4778F, 0.0256F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4157F, 2.8999F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r290 = body.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(45, 106).addBox(-0.0357F, -0.5656F, -0.5744F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4157F, 1.4999F, 0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r291 = body.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(105, 48).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.4002F, 0.0533F, -0.2752F));

		PartDefinition cube_r292 = body.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(95, 54).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.2789F, 0.2468F, -0.791F));

		PartDefinition cube_r293 = body.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(88, 44).mirror().addBox(-5.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.1164F, 0.3523F, -1.3287F));

		PartDefinition cube_r294 = body.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(71, 90).mirror().addBox(-5.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.1336F, 0.42F, -1.3748F));

		PartDefinition cube_r295 = body.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(73, 96).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.3293F, 0.2966F, -0.8301F));

		PartDefinition cube_r296 = body.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(50, 105).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.4671F, 0.073F, -0.3236F));

		PartDefinition cube_r297 = body.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(50, 105).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.4671F, -0.073F, 0.3236F));

		PartDefinition cube_r298 = body.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(73, 96).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.3293F, -0.2966F, 0.8301F));

		PartDefinition cube_r299 = body.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(71, 90).addBox(2.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.1336F, -0.42F, 1.3748F));

		PartDefinition cube_r300 = body.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(88, 44).addBox(2.2026F, -1.8494F, -0.5143F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.1164F, -0.3523F, 1.3287F));

		PartDefinition cube_r301 = body.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(95, 54).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.2789F, -0.2468F, 0.791F));

		PartDefinition cube_r302 = body.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(105, 48).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.4002F, -0.0533F, 0.2752F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.1157F, 3.8999F, -0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r303 = body2.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(5, 106).mirror().addBox(-3.2026F, -1.8494F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.1294F, 0.4209F, -1.3937F));

		PartDefinition cube_r304 = body2.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(10, 106).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.4659F, 0.0768F, -0.3409F));

		PartDefinition cube_r305 = body2.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(25, 97).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.3263F, 0.2994F, -0.8481F));

		PartDefinition cube_r306 = body2.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(25, 97).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.3263F, -0.2994F, 0.8481F));

		PartDefinition cube_r307 = body2.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(10, 106).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.4659F, -0.0768F, 0.3409F));

		PartDefinition cube_r308 = body2.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(5, 106).addBox(2.2026F, -1.8494F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.1294F, -0.4209F, 1.3937F));

		PartDefinition cube_r309 = body2.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(85, 106).addBox(-0.0357F, -0.2924F, -0.7182F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0024F, -0.2539F, 1.7496F, -0.0523F, 0.0012F, -0.0018F));

		PartDefinition cube_r310 = body2.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(76, 80).addBox(-0.5357F, 0.0076F, 0.0318F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.0872F, 0.0012F, -0.0018F));

		PartDefinition body3 = body2.addOrReplaceChild("body3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.2457F, 2.9524F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r311 = body3.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(82, 106).addBox(-0.0357F, -0.2924F, 0.0318F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(90, 84).addBox(-0.5357F, 0.0076F, 0.0318F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.0872F, 0.0012F, -0.0018F));

		PartDefinition cube_r312 = body3.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(0, 65).addBox(-1.5F, -0.8F, -0.5F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.0352F, 5.3677F, -0.1205F, 0.2618F, 0.0014F, -0.0017F));

		PartDefinition cube_r313 = body3.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(105, 50).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.1076F, 0.4128F, 0.5392F, 0.1027F, -0.4224F));

		PartDefinition cube_r314 = body3.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(80, 96).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.1076F, 0.4128F, 0.3807F, 0.3572F, -0.9187F));

		PartDefinition cube_r315 = body3.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(55, 105).mirror().addBox(-1.8322F, -0.5004F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0326F, 2.4128F, 0.2611F, 0.1727F, -1.1082F));

		PartDefinition cube_r316 = body3.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(60, 105).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0326F, 2.4128F, 0.3485F, -0.0025F, -0.59F));

		PartDefinition cube_r317 = body3.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(60, 105).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0326F, 2.4128F, 0.3485F, 0.0025F, 0.59F));

		PartDefinition cube_r318 = body3.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(55, 105).addBox(0.8322F, -0.5004F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0326F, 2.4128F, 0.2611F, -0.1727F, 1.1082F));

		PartDefinition cube_r319 = body3.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(80, 96).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.1076F, 0.4128F, 0.3807F, -0.3572F, 0.9187F));

		PartDefinition cube_r320 = body3.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(105, 50).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.1076F, 0.4128F, 0.5392F, -0.1027F, 0.4224F));

		PartDefinition body1 = body3.addOrReplaceChild("body1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.0819F, 2.0442F, -0.0807F, 0.0906F, 0.0363F));

		PartDefinition cube_r321 = body1.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(73, 3).addBox(0.0009F, -0.124F, -3.5734F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0366F, 0.0548F, 3.5255F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r322 = body1.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(102, 86).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2996F, 2.3859F, 0.2508F, 0.1423F, -0.5969F));

		PartDefinition cube_r323 = body1.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(105, 88).mirror().addBox(-0.9711F, 0.103F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.3996F, 4.3859F, 0.1885F, 0.0943F, -0.5834F));

		PartDefinition cube_r324 = body1.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(105, 88).addBox(-0.0289F, 0.103F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.3996F, 4.3859F, 0.1885F, -0.0943F, 0.5834F));

		PartDefinition cube_r325 = body1.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(102, 86).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2996F, 2.3859F, 0.2508F, -0.1423F, 0.5969F));

		PartDefinition cube_r326 = body1.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(42, 64).addBox(-0.5357F, -0.1F, -3.4F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0723F, 3.3588F, -0.0349F, 0.0F, 0.0F));

		PartDefinition tail1 = body1.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(27, 77).addBox(-0.5357F, -0.5778F, -0.0329F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.6441F, 5.9475F, 0.1632F, 0.0F, 0.0F));

		PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(67, 78).addBox(-0.5357F, -0.8778F, -0.0329F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.0F, 0.3F, 3.0F, 0.3054F, 0.0F, 0.0F));

		PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(0, 79).addBox(-0.5357F, -0.8778F, -0.0329F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.2182F, 0.0F, 0.0F));

		PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5357F, -0.8778F, -0.0329F, 1.0F, 1.0F, 35.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0873F, 0.0F, 0.0F));

		PartDefinition leftleg1 = body1.addOrReplaceChild("leftleg1", CubeListBuilder.create().texOffs(36, 77).addBox(-0.2279F, -0.2807F, -0.4086F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(1.908F, 1.3318F, 4.2264F, 0.4163F, 0.0816F, -0.2433F));

		PartDefinition cube_r327 = leftleg1.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(98, 23).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2721F, 3.8403F, -0.3992F, 0.1047F, 0.0F, 0.0F));

		PartDefinition leftleg2 = leftleg1.addOrReplaceChild("leftleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.3302F, 6.0599F, 0.4191F, 0.457F, 0.0351F, 0.2668F));

		PartDefinition cube_r328 = leftleg2.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(42, 72).addBox(-1.15F, -2.0F, -0.5F, 1.0F, 9.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(71, 52).addBox(-0.05F, -2.0F, -0.5F, 1.0F, 9.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0191F, 1.592F, -0.1464F, 3.0543F, 0.0F, 3.1416F));

		PartDefinition leftfoot = leftleg2.addOrReplaceChild("leftfoot", CubeListBuilder.create().texOffs(58, 37).addBox(-1.0F, -0.5F, -7.0F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4127F, 8.9576F, 0.8924F, -0.3406F, -0.1379F, 0.048F));

		PartDefinition leftfoot2 = leftleg2.addOrReplaceChild("leftfoot2", CubeListBuilder.create().texOffs(91, 23).addBox(-1.0F, -0.5F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0281F, 8.2095F, 0.6254F, -2.7767F, -0.1903F, -1.557F));

		PartDefinition leftfoot3 = leftfoot2.addOrReplaceChild("leftfoot3", CubeListBuilder.create().texOffs(56, 81).addBox(0.0F, -0.5F, -3.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-1.0F, 0.0F, -1.5F, 0.0F, -0.3054F, 0.0F));

		PartDefinition leftfoot4 = leftfoot3.addOrReplaceChild("leftfoot4", CubeListBuilder.create().texOffs(47, 81).addBox(0.0F, -0.5F, -3.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.0F, -0.3927F, 0.0F));

		PartDefinition leftlegwing2 = leftleg2.addOrReplaceChild("leftlegwing2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4691F, 0.092F, 0.4536F, -0.0141F, 0.0F, 0.0F));

		PartDefinition leftlegwing1 = leftleg1.addOrReplaceChild("leftlegwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5279F, -0.2807F, 1.0914F, 0.1367F, 0.0F, 0.0F));

		PartDefinition rightleg1 = body1.addOrReplaceChild("rightleg1", CubeListBuilder.create().texOffs(36, 77).mirror().addBox(-0.7721F, -0.2807F, -0.4086F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-1.9794F, 1.3318F, 4.2264F, -0.2382F, -0.0816F, 0.2433F));

		PartDefinition cube_r329 = rightleg1.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(98, 23).mirror().addBox(-0.5F, -0.1F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2721F, 3.8403F, -0.3992F, 0.1047F, 0.0F, 0.0F));

		PartDefinition rightleg2 = rightleg1.addOrReplaceChild("rightleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3302F, 6.0599F, 0.4191F, 0.6316F, -0.0351F, -0.2668F));

		PartDefinition cube_r330 = rightleg2.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(42, 72).mirror().addBox(0.15F, -2.0F, -0.5F, 1.0F, 9.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(71, 52).mirror().addBox(-0.95F, -2.0F, -0.5F, 1.0F, 9.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0191F, 1.592F, -0.1464F, 3.0543F, 0.0F, -3.1416F));

		PartDefinition rightfoot = rightleg2.addOrReplaceChild("rightfoot", CubeListBuilder.create().texOffs(58, 37).mirror().addBox(-2.0F, -0.5F, -7.0F, 3.0F, 1.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.4127F, 8.8632F, 0.9255F, 0.183F, 0.1379F, -0.048F));

		PartDefinition rightfoot2 = rightleg2.addOrReplaceChild("rightfoot2", CubeListBuilder.create().texOffs(91, 23).mirror().addBox(0.0F, -0.5F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.0281F, 8.2095F, 0.6254F, -2.7767F, 0.1903F, 1.557F));

		PartDefinition rightfoot3 = rightfoot2.addOrReplaceChild("rightfoot3", CubeListBuilder.create().texOffs(56, 81).mirror().addBox(-1.0F, -0.5F, -3.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(1.0F, 0.0F, -1.5F, 0.0F, 0.3054F, 0.0F));

		PartDefinition rightfoot4 = rightfoot3.addOrReplaceChild("rightfoot4", CubeListBuilder.create().texOffs(47, 81).mirror().addBox(-1.0F, -0.5F, -3.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, -3.0F, 0.0F, 0.3927F, 0.0F));

		PartDefinition rightlegwing2 = rightleg2.addOrReplaceChild("rightlegwing2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4691F, 0.092F, 0.4536F, -0.0141F, 0.0F, 0.0F));

		PartDefinition rightlegwing1 = rightleg1.addOrReplaceChild("rightlegwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5279F, -0.2807F, 1.0914F, 0.1367F, 0.0F, 0.0F));

		PartDefinition bone2 = body1.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.4F, 0.3907F, 3.9964F, -0.1731F, -0.0227F, -0.1289F));

		PartDefinition cube_r331 = bone2.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(94, 92).addBox(-0.5F, -2.0298F, -0.6249F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, 2.0508F, 0.0F, 0.0F));

		PartDefinition cube_r332 = bone2.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(89, 101).addBox(-0.5F, -0.475F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-1.0691F, 1.8976F, 2.0865F, -2.4348F, -0.3222F, 0.4341F));

		PartDefinition cube_r333 = bone2.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(91, 15).addBox(-0.8952F, -0.5051F, -0.0296F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.025F, 1.1002F, 1.3661F, -1.2567F, -0.3222F, 0.4341F));

		PartDefinition cube_r334 = bone2.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(79, 101).addBox(-0.8952F, -1.5986F, -0.7405F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F)), PartPose.offsetAndRotation(0.025F, 1.1002F, 1.3661F, -2.7403F, -0.3222F, 0.4341F));

		PartDefinition cube_r335 = bone2.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(12, 91).addBox(-0.8952F, -0.5233F, -1.9233F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.025F, 1.1002F, 1.3661F, 2.6703F, -0.3222F, 0.4341F));

		PartDefinition cube_r336 = bone2.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(74, 101).addBox(-0.8952F, -0.3689F, -0.896F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.025F, 1.1002F, 1.3661F, 2.4608F, -0.3222F, 0.4341F));

		PartDefinition cube_r337 = bone2.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(87, 96).addBox(-0.9886F, -0.7921F, -1.2523F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.5F, 0.6253F, 0.3661F, 2.1233F, -0.1932F, 0.2455F));

		PartDefinition cube_r338 = bone2.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(69, 101).addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r339 = bone2.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(20, 99).addBox(-0.5F, -0.5728F, -0.7496F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.5672F, 4.429F, -1.1353F, 2.0501F, 0.3884F, -0.0179F));

		PartDefinition cube_r340 = bone2.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(25, 99).addBox(-0.5F, -0.8173F, 0.245F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F))
				.texOffs(0, 99).addBox(-0.5F, -0.8173F, 0.045F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.5672F, 4.429F, -1.1353F, -2.8804F, 0.3884F, -0.0179F));

		PartDefinition cube_r341 = bone2.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(52, 99).addBox(-0.5F, -0.6173F, 0.045F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.5672F, 4.429F, -1.1353F, -2.1823F, 0.3884F, -0.0179F));

		PartDefinition cube_r342 = bone2.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(57, 99).addBox(-0.5F, -0.4F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.8191F, 4.6876F, -1.7621F, 2.7744F, 0.3884F, -0.0179F));

		PartDefinition cube_r343 = bone2.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(78, 64).addBox(-0.5F, -0.2F, -2.8F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.3943F, 4.8331F, -0.7304F, -2.1561F, 0.3884F, -0.0179F));

		PartDefinition cube_r344 = bone2.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(91, 11).addBox(-0.8804F, -0.7235F, 0.0139F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.1686F, 1.3632F, 0.5289F, -1.3325F, -0.1932F, 0.5073F));

		PartDefinition cube_r345 = bone2.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(91, 7).addBox(-0.5F, -0.95F, -0.825F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.093F)), PartPose.offsetAndRotation(-0.6463F, 1.9965F, 0.6158F, -1.9346F, -0.1932F, 0.5073F));

		PartDefinition cube_r346 = bone2.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(5, 91).addBox(-0.8804F, -0.5452F, 0.0039F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.1686F, 1.3632F, 0.5289F, -1.507F, -0.1932F, 0.5073F));

		PartDefinition cube_r347 = bone2.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(101, 65).addBox(-0.9F, -0.825F, -0.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)), PartPose.offsetAndRotation(0.4244F, 1.024F, -0.2161F, -0.6487F, -0.0304F, -0.0149F));

		PartDefinition cube_r348 = bone2.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(30, 101).addBox(-0.7549F, -0.9516F, -0.3532F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.5146F, 0.8899F, -3.0488F, 1.5749F, -0.2577F, -0.0405F));

		PartDefinition cube_r349 = bone2.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(99, 56).addBox(-0.8625F, -0.1218F, -3.1784F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.099F, -0.2957F, 0.0918F, -0.2141F, -0.0423F));

		PartDefinition cube_r350 = bone2.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(50, 86).addBox(-0.5523F, -0.2396F, -2.4637F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.099F, -0.2957F, 0.1403F, -0.0857F, -0.0167F));

		PartDefinition cube_r351 = bone2.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(100, 88).addBox(-0.5F, -0.319F, -0.7474F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, 0.099F, -0.2957F, 0.2705F, 0.0F, 0.0F));

		PartDefinition cube_r352 = bone2.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(84, 100).addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r353 = bone2.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(91, 3).addBox(-0.5F, -0.5F, -0.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(-0.1179F, 0.8257F, 0.6357F, 0.5089F, -0.1932F, 0.2455F));

		PartDefinition bone4 = body1.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.4715F, 0.3907F, 3.9964F, -0.1731F, 0.0227F, 0.1289F));

		PartDefinition cube_r354 = bone4.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(94, 92).mirror().addBox(-0.5F, -2.0298F, -0.6249F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, 2.0508F, 0.0F, 0.0F));

		PartDefinition cube_r355 = bone4.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(89, 101).mirror().addBox(-0.5F, -0.475F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(1.0691F, 1.8976F, 2.0865F, -2.4348F, 0.3222F, -0.4341F));

		PartDefinition cube_r356 = bone4.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(91, 15).mirror().addBox(-0.1048F, -0.5051F, -0.0296F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1002F, 1.3661F, -1.2567F, 0.3222F, -0.4341F));

		PartDefinition cube_r357 = bone4.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(79, 101).mirror().addBox(-0.1048F, -1.5986F, -0.7405F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1002F, 1.3661F, -2.7403F, 0.3222F, -0.4341F));

		PartDefinition cube_r358 = bone4.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(12, 91).mirror().addBox(-0.1048F, -0.5233F, -1.9233F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1002F, 1.3661F, 2.6703F, 0.3222F, -0.4341F));

		PartDefinition cube_r359 = bone4.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(74, 101).mirror().addBox(-0.1048F, -0.3689F, -0.896F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1002F, 1.3661F, 2.4608F, 0.3222F, -0.4341F));

		PartDefinition cube_r360 = bone4.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(87, 96).mirror().addBox(-0.0114F, -0.7921F, -1.2523F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6253F, 0.3661F, 2.1233F, 0.1932F, -0.2455F));

		PartDefinition cube_r361 = bone4.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(69, 101).mirror().addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r362 = bone4.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(20, 99).mirror().addBox(-0.5F, -0.5728F, -0.7496F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.5672F, 4.429F, -1.1353F, 2.0501F, -0.3884F, 0.0179F));

		PartDefinition cube_r363 = bone4.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(25, 99).mirror().addBox(-0.5F, -0.8173F, 0.245F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(0, 99).mirror().addBox(-0.5F, -0.8173F, 0.045F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.5672F, 4.429F, -1.1353F, -2.8804F, -0.3884F, 0.0179F));

		PartDefinition cube_r364 = bone4.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(52, 99).mirror().addBox(-0.5F, -0.6173F, 0.045F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.5672F, 4.429F, -1.1353F, -2.1823F, -0.3884F, 0.0179F));

		PartDefinition cube_r365 = bone4.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(57, 99).mirror().addBox(-0.5F, -0.4F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.8191F, 4.6876F, -1.7621F, 2.7744F, -0.3884F, 0.0179F));

		PartDefinition cube_r366 = bone4.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(78, 64).mirror().addBox(-0.5F, -0.2F, -2.8F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.3943F, 4.8331F, -0.7304F, -2.1561F, -0.3884F, 0.0179F));

		PartDefinition cube_r367 = bone4.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(91, 11).mirror().addBox(-0.1196F, -0.7235F, 0.0139F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.1686F, 1.3632F, 0.5289F, -1.3325F, 0.1932F, -0.5073F));

		PartDefinition cube_r368 = bone4.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(91, 7).mirror().addBox(-0.5F, -0.95F, -0.825F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.093F)).mirror(false), PartPose.offsetAndRotation(0.6463F, 1.9965F, 0.6158F, -1.9346F, 0.1932F, -0.5073F));

		PartDefinition cube_r369 = bone4.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(5, 91).mirror().addBox(-0.1196F, -0.5452F, 0.0039F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.1686F, 1.3632F, 0.5289F, -1.507F, 0.1932F, -0.5073F));

		PartDefinition cube_r370 = bone4.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(101, 65).mirror().addBox(-0.1F, -0.825F, -0.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)).mirror(false), PartPose.offsetAndRotation(-0.4244F, 1.024F, -0.2161F, -0.6487F, 0.0304F, 0.0149F));

		PartDefinition cube_r371 = bone4.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(30, 101).mirror().addBox(-0.2451F, -0.9516F, -0.3532F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.5146F, 0.8899F, -3.0488F, 1.5749F, 0.2577F, 0.0405F));

		PartDefinition cube_r372 = bone4.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(99, 56).mirror().addBox(-0.1375F, -0.1218F, -3.1784F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.099F, -0.2957F, 0.0918F, 0.2141F, 0.0423F));

		PartDefinition cube_r373 = bone4.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(50, 86).mirror().addBox(-0.4477F, -0.2396F, -2.4637F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.099F, -0.2957F, 0.1403F, 0.0857F, 0.0167F));

		PartDefinition cube_r374 = bone4.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(100, 88).mirror().addBox(-0.5F, -0.319F, -0.7474F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.099F, -0.2957F, 0.2705F, 0.0F, 0.0F));

		PartDefinition cube_r375 = bone4.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(84, 100).mirror().addBox(-0.5F, -0.1328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r376 = bone4.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(91, 3).mirror().addBox(-0.5F, -0.5F, -0.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.1179F, 0.8257F, 0.6357F, 0.5089F, 0.1932F, -0.2455F));

		PartDefinition bone = chest1.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(1.7781F, 0.6014F, 1.3623F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r377 = bone.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(9, 71).addBox(-0.1F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0987F, 3.7102F, -0.2631F, 2.3056F, -0.1362F, 0.4506F));

		PartDefinition cube_r378 = bone.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(84, 103).addBox(-0.5F, 0.5F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-0.1101F, -1.0666F, 2.0807F, 0.1005F, 0.0851F, -0.4847F));

		PartDefinition cube_r379 = bone.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(57, 86).addBox(-0.5F, 0.4F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(-0.0406F, -0.6335F, 0.4353F, 0.2751F, 0.0851F, -0.4847F));

		PartDefinition cube_r380 = bone.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(91, 19).addBox(-0.5768F, -0.3534F, 0.5223F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(0.3908F, 0.1073F, -0.0403F, 0.1878F, 0.0851F, -0.4847F));

		PartDefinition cube_r381 = bone.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(20, 102).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(1.3987F, 3.0689F, -1.5713F, 0.8501F, 0.1714F, -0.4248F));

		PartDefinition cube_r382 = bone.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(102, 0).addBox(-0.5F, 0.1F, -0.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(1.258F, 3.0098F, -2.1714F, 2.5692F, 0.1714F, -0.4248F));

		PartDefinition cube_r383 = bone.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(97, 84).addBox(-0.5F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.8546F, 2.0288F, -1.9592F, -3.0158F, 0.1714F, -0.4248F));

		PartDefinition cube_r384 = bone.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(43, 86).addBox(-0.5F, -0.775F, -1.325F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(0.3219F, 0.8775F, -2.0222F, -2.7104F, 0.1714F, -0.4248F));

		PartDefinition cube_r385 = bone.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(64, 87).addBox(-0.5F, -0.05F, -0.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.3851F, 0.8797F, -1.6947F, -1.0087F, 0.1714F, -0.4248F));

		PartDefinition bone3 = chest1.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.8496F, 0.6014F, 1.3623F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r386 = bone3.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(9, 71).mirror().addBox(-0.9F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0987F, 3.7102F, -0.2631F, 2.3056F, 0.1362F, -0.4506F));

		PartDefinition cube_r387 = bone3.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(84, 103).mirror().addBox(-0.5F, 0.5F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(0.1101F, -1.0666F, 2.0807F, 0.1005F, -0.0851F, 0.4847F));

		PartDefinition cube_r388 = bone3.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(57, 86).mirror().addBox(-0.5F, 0.4F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)).mirror(false), PartPose.offsetAndRotation(0.0406F, -0.6335F, 0.4353F, 0.2751F, -0.0851F, 0.4847F));

		PartDefinition cube_r389 = bone3.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(91, 19).mirror().addBox(-0.4232F, -0.3534F, 0.5223F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)).mirror(false), PartPose.offsetAndRotation(-0.3908F, 0.1073F, -0.0403F, 0.1878F, -0.0851F, 0.4847F));

		PartDefinition cube_r390 = bone3.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(20, 102).mirror().addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(-1.3987F, 3.0689F, -1.5713F, 0.8501F, -0.1714F, 0.4248F));

		PartDefinition cube_r391 = bone3.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(102, 0).mirror().addBox(-0.5F, 0.1F, -0.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-1.258F, 3.0098F, -2.1714F, 2.5692F, -0.1714F, 0.4248F));

		PartDefinition cube_r392 = bone3.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(97, 84).mirror().addBox(-0.5F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.8546F, 2.0288F, -1.9592F, -3.0158F, -0.1714F, 0.4248F));

		PartDefinition cube_r393 = bone3.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(43, 86).mirror().addBox(-0.5F, -0.775F, -1.325F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(-0.3219F, 0.8775F, -2.0222F, -2.7104F, -0.1714F, 0.4248F));

		PartDefinition cube_r394 = bone3.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(64, 87).mirror().addBox(-0.5F, -0.05F, -0.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.3851F, 0.8797F, -1.6947F, -1.0087F, -0.1714F, 0.4248F));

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