package fossils.fossils.client.blockentity.model.poposaurus;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class PoposaurusFossilModel extends SkullModelBase {
	private final ModelPart fossil;
	private final ModelPart root;
	private final ModelPart basin;
	private final ModelPart body;
	private final ModelPart body2;
	private final ModelPart body3;
	private final ModelPart chest;
	private final ModelPart neck1;
	private final ModelPart neck2;
	private final ModelPart neck3;
	private final ModelPart neck4;
	private final ModelPart neck5;
	private final ModelPart neck6;
	private final ModelPart head1;
	private final ModelPart jaw1;
	private final ModelPart leftFace;
	private final ModelPart rightFace;
	private final ModelPart upperarm2;
	private final ModelPart lowerarm2;
	private final ModelPart hand4;
	private final ModelPart upperarm3;
	private final ModelPart lowerarm3;
	private final ModelPart hand2;
	private final ModelPart bone;
	private final ModelPart bone3;
	private final ModelPart tail1;
	private final ModelPart tail2;
	private final ModelPart tail3;
	private final ModelPart tail4;
	private final ModelPart tail;
	private final ModelPart tail5;
	private final ModelPart tail10;
	private final ModelPart tail6;
	private final ModelPart tail7;
	private final ModelPart tail8;
	private final ModelPart tail9;
	private final ModelPart tail11;
	private final ModelPart tail12;
	private final ModelPart tail13;
	private final ModelPart tail14;
	private final ModelPart tail15;
	private final ModelPart tail16;
	private final ModelPart upperleg1;
	private final ModelPart lowerleg1;
	private final ModelPart feet1;
	private final ModelPart toes1;
	private final ModelPart upperleg2;
	private final ModelPart lowerleg2;
	private final ModelPart feet2;
	private final ModelPart toes2;
	private final ModelPart bone2;
	private final ModelPart bone4;

	public PoposaurusFossilModel(ModelPart root) {
		this.fossil = root.getChild("fossil");
		this.root = this.fossil.getChild("root");
		this.basin = this.root.getChild("basin");
		this.body = this.basin.getChild("body");
		this.body2 = this.body.getChild("body2");
		this.body3 = this.body2.getChild("body3");
		this.chest = this.body3.getChild("chest");
		this.neck1 = this.chest.getChild("neck1");
		this.neck2 = this.neck1.getChild("neck2");
		this.neck3 = this.neck2.getChild("neck3");
		this.neck4 = this.neck3.getChild("neck4");
		this.neck5 = this.neck4.getChild("neck5");
		this.neck6 = this.neck5.getChild("neck6");
		this.head1 = this.neck6.getChild("head1");
		this.jaw1 = this.head1.getChild("jaw1");
		this.leftFace = this.head1.getChild("leftFace");
		this.rightFace = this.head1.getChild("rightFace");
		this.upperarm2 = this.chest.getChild("upperarm2");
		this.lowerarm2 = this.upperarm2.getChild("lowerarm2");
		this.hand4 = this.lowerarm2.getChild("hand4");
		this.upperarm3 = this.chest.getChild("upperarm3");
		this.lowerarm3 = this.upperarm3.getChild("lowerarm3");
		this.hand2 = this.lowerarm3.getChild("hand2");
		this.bone = this.chest.getChild("bone");
		this.bone3 = this.chest.getChild("bone3");
		this.tail1 = this.basin.getChild("tail1");
		this.tail2 = this.tail1.getChild("tail2");
		this.tail3 = this.tail2.getChild("tail3");
		this.tail4 = this.tail3.getChild("tail4");
		this.tail = this.tail4.getChild("tail");
		this.tail5 = this.tail.getChild("tail5");
		this.tail10 = this.tail5.getChild("tail10");
		this.tail6 = this.tail10.getChild("tail6");
		this.tail7 = this.tail6.getChild("tail7");
		this.tail8 = this.tail7.getChild("tail8");
		this.tail9 = this.tail8.getChild("tail9");
		this.tail11 = this.tail9.getChild("tail11");
		this.tail12 = this.tail11.getChild("tail12");
		this.tail13 = this.tail12.getChild("tail13");
		this.tail14 = this.tail13.getChild("tail14");
		this.tail15 = this.tail14.getChild("tail15");
		this.tail16 = this.tail15.getChild("tail16");
		this.upperleg1 = this.basin.getChild("upperleg1");
		this.lowerleg1 = this.upperleg1.getChild("lowerleg1");
		this.feet1 = this.lowerleg1.getChild("feet1");
		this.toes1 = this.feet1.getChild("toes1");
		this.upperleg2 = this.basin.getChild("upperleg2");
		this.lowerleg2 = this.upperleg2.getChild("lowerleg2");
		this.feet2 = this.lowerleg2.getChild("feet2");
		this.toes2 = this.feet2.getChild("toes2");
		this.bone2 = this.basin.getChild("bone2");
		this.bone4 = this.basin.getChild("bone4");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition fossil = partdefinition.addOrReplaceChild("fossil", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition root = fossil.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, -17.4F, 9.0F));

		PartDefinition basin = root.addOrReplaceChild("basin", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.2F, -12.2671F, -5.5549F, 0.0649F, 0.0085F, -0.1306F));

		PartDefinition cube_r1 = basin.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(101, 95).addBox(0.0F, -2.6F, 0.4F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, -0.1756F, 2.115F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r2 = basin.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(101, 89).addBox(0.0F, -1.9F, 1.1F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, -1.0058F, -0.8516F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r3 = basin.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(79, 101).addBox(0.0F, -1.7F, -1.0F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, -1.0058F, -0.8516F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r4 = basin.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(21, 13).mirror().addBox(-3.2F, 0.9256F, 1.0452F, 2.0F, 0.0F, 9.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(21, 13).addBox(-0.2F, 0.9256F, 1.0452F, 2.0F, 0.0F, 9.0F, new CubeDeformation(0.0F))
				.texOffs(0, 13).addBox(-1.2F, -0.0744F, 1.0452F, 1.0F, 2.0F, 9.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.9F, -0.6107F, -3.9205F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r5 = basin.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(96, 120).addBox(0.6F, -2.5161F, -0.1173F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4F, 0.1061F, 5.1852F, -0.2618F, 0.0F, 0.0F));

		PartDefinition body = basin.addOrReplaceChild("body", CubeListBuilder.create().texOffs(27, 0).addBox(-0.3F, -0.2688F, -8.0294F, 1.0F, 2.0F, 8.0F, new CubeDeformation(0.0F))
				.texOffs(89, 100).addBox(0.2F, -2.4839F, -8.0239F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(74, 101).addBox(0.2F, -2.4833F, -5.0474F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(45, 104).addBox(0.2F, -2.4199F, -2.025F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.313F, -2.7736F, -0.0088F, 0.1313F, 0.0425F));

		PartDefinition cube_r6 = body.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(125, 6).mirror().addBox(-1.7934F, -0.6088F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3F, 0.5749F, -4.5449F, 0.1152F, 0.1752F, -1.1154F));

		PartDefinition cube_r7 = body.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(128, 93).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3F, 0.5749F, -4.5449F, 0.1977F, 0.0694F, -0.4642F));

		PartDefinition cube_r8 = body.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(33, 74).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3F, 0.5749F, -2.5449F, 0.0722F, 0.0316F, -0.5054F));

		PartDefinition cube_r9 = body.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(85, 76).mirror().addBox(-5.9921F, -2.3958F, -0.5144F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2F, 0.5749F, -7.1449F, -0.0023F, 0.2525F, -1.387F));

		PartDefinition cube_r10 = body.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(25, 80).mirror().addBox(-3.006F, -0.8199F, -0.5144F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2F, 0.5749F, -7.1449F, 0.145F, 0.2074F, -0.7607F));

		PartDefinition cube_r11 = body.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(115, 35).mirror().addBox(-1.2972F, -0.038F, -0.5144F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2F, 0.5749F, -7.1449F, 0.2406F, 0.0774F, -0.1119F));

		PartDefinition cube_r12 = body.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(115, 35).addBox(-0.7028F, -0.038F, -0.5144F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 0.5749F, -7.1449F, 0.2406F, -0.0774F, 0.1119F));

		PartDefinition cube_r13 = body.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(25, 80).addBox(1.006F, -0.8199F, -0.5144F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 0.5749F, -7.1449F, 0.145F, -0.2074F, 0.7607F));

		PartDefinition cube_r14 = body.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(85, 76).addBox(1.9921F, -2.3958F, -0.5144F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 0.5749F, -7.1449F, -0.0023F, -0.2525F, 1.387F));

		PartDefinition cube_r15 = body.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(33, 74).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.5749F, -2.5449F, 0.0722F, -0.0316F, 0.5054F));

		PartDefinition cube_r16 = body.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(128, 93).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.5749F, -4.5449F, 0.1977F, -0.0694F, 0.4642F));

		PartDefinition cube_r17 = body.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(125, 6).addBox(0.7933F, -0.6088F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.5749F, -4.5449F, 0.1152F, -0.1752F, 1.1154F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create().texOffs(84, 102).addBox(-0.4F, -2.2555F, -5.9863F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(44, 11).addBox(-0.9F, -0.0374F, -6.9909F, 1.0F, 2.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, -0.2338F, -8.0517F, 0.0824F, -0.047F, 0.0397F));

		PartDefinition cube_r18 = body2.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(27, 11).mirror().addBox(-9.0016F, -2.3937F, -0.5188F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.8062F, -5.0064F, 0.03F, 0.4148F, -1.3409F));

		PartDefinition cube_r19 = body2.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(117, 14).mirror().addBox(-3.0126F, -0.8127F, -0.5188F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.8062F, -5.0064F, 0.2704F, 0.3198F, -0.6924F));

		PartDefinition cube_r20 = body2.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(117, 26).mirror().addBox(-1.2981F, -0.0284F, -0.5188F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.8062F, -5.0064F, 0.4054F, 0.0952F, -0.0622F));

		PartDefinition cube_r21 = body2.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(74, 15).mirror().addBox(-7.9921F, -2.3958F, -0.5144F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.8F, 0.8062F, -2.1064F, 0.0094F, 0.3125F, -1.3837F));

		PartDefinition cube_r22 = body2.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(10, 117).mirror().addBox(-3.006F, -0.8199F, -0.5144F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.8F, 0.8062F, -2.1064F, 0.1907F, 0.2493F, -0.7503F));

		PartDefinition cube_r23 = body2.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(117, 12).mirror().addBox(-1.2972F, -0.038F, -0.5144F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.8F, 0.8062F, -2.1064F, 0.3015F, 0.084F, -0.107F));

		PartDefinition cube_r24 = body2.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(117, 12).addBox(-0.7028F, -0.038F, -0.5144F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.8062F, -2.1064F, 0.3015F, -0.084F, 0.107F));

		PartDefinition cube_r25 = body2.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(10, 117).addBox(1.006F, -0.8199F, -0.5144F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.8062F, -2.1064F, 0.1907F, -0.2493F, 0.7503F));

		PartDefinition cube_r26 = body2.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(74, 15).addBox(1.9921F, -2.3958F, -0.5144F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.8062F, -2.1064F, 0.0094F, -0.3125F, 1.3837F));

		PartDefinition cube_r27 = body2.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(117, 26).addBox(-0.7019F, -0.0284F, -0.5188F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.8062F, -5.0064F, 0.4054F, -0.0952F, 0.0622F));

		PartDefinition cube_r28 = body2.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(117, 14).addBox(1.0126F, -0.8127F, -0.5188F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.8062F, -5.0064F, 0.2704F, -0.3198F, 0.6924F));

		PartDefinition cube_r29 = body2.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(27, 11).addBox(2.0016F, -2.3937F, -0.5188F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.8062F, -5.0064F, 0.03F, -0.4148F, 1.3409F));

		PartDefinition cube_r30 = body2.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(19, 33).addBox(-2.5F, -3.0F, 0.0F, 5.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4F, 11.9137F, -7.453F, -0.1833F, 0.0F, 0.0F));

		PartDefinition cube_r31 = body2.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(101, 101).addBox(0.6F, -2.4F, -0.1F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -0.0165F, -2.885F, -0.0436F, 0.0F, 0.0F));

		PartDefinition body3 = body2.addOrReplaceChild("body3", CubeListBuilder.create().texOffs(55, 57).addBox(-0.9F, -0.5374F, -4.8909F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4916F, -7.045F, 0.0804F, 0.04F, 0.047F));

		PartDefinition cube_r32 = body3.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(117, 28).mirror().addBox(-3.1574F, -0.9495F, -0.5365F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.4062F, -4.0064F, 0.2908F, 0.3496F, -0.6841F));

		PartDefinition cube_r33 = body3.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(44, 21).mirror().addBox(-11.0418F, -2.5888F, -0.5365F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.4062F, -4.0064F, 0.0269F, 0.4501F, -1.3405F));

		PartDefinition cube_r34 = body3.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(117, 37).mirror().addBox(-1.4963F, -0.0487F, -0.5365F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.4062F, -4.0064F, 0.4386F, 0.108F, -0.0572F));

		PartDefinition cube_r35 = body3.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(46, 8).mirror().addBox(-9.9921F, -2.3958F, -0.5144F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.3062F, -1.0064F, 0.0344F, 0.4324F, -1.3746F));

		PartDefinition cube_r36 = body3.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(117, 39).mirror().addBox(-3.006F, -0.8199F, -0.5144F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.3062F, -1.0064F, 0.2851F, 0.3315F, -0.7233F));

		PartDefinition cube_r37 = body3.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(46, 117).mirror().addBox(-1.2972F, -0.038F, -0.5144F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.3062F, -1.0064F, 0.4235F, 0.0964F, -0.096F));

		PartDefinition cube_r38 = body3.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(46, 117).addBox(-0.7028F, -0.038F, -0.5144F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.3062F, -1.0064F, 0.4235F, -0.0964F, 0.096F));

		PartDefinition cube_r39 = body3.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(117, 39).addBox(1.006F, -0.8199F, -0.5144F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.3062F, -1.0064F, 0.2851F, -0.3315F, 0.7233F));

		PartDefinition cube_r40 = body3.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(46, 8).addBox(1.9921F, -2.3958F, -0.5144F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.3062F, -1.0064F, 0.0344F, -0.4324F, 1.3746F));

		PartDefinition cube_r41 = body3.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(117, 37).addBox(-0.5037F, -0.0487F, -0.5365F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.4062F, -4.0064F, 0.4386F, -0.108F, 0.0572F));

		PartDefinition cube_r42 = body3.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(44, 21).addBox(2.0418F, -2.5888F, -0.5365F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.4062F, -4.0064F, 0.0269F, -0.4501F, 1.3405F));

		PartDefinition cube_r43 = body3.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(117, 28).addBox(1.1574F, -0.9495F, -0.5365F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.4062F, -4.0064F, 0.2908F, -0.3496F, 0.6841F));

		PartDefinition cube_r44 = body3.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(42, 23).addBox(-2.0F, -4.9824F, -5.5621F, 4.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4F, 13.4053F, -1.3079F, -0.288F, 0.0F, 0.0F));

		PartDefinition cube_r45 = body3.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(7, 104).addBox(0.6F, -2.225F, -0.1F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -0.5165F, -1.785F, -0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r46 = body3.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(94, 103).addBox(0.6F, -2.225F, -1.0F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -0.5235F, -3.8857F, 0.0436F, 0.0F, 0.0F));

		PartDefinition chest = body3.addOrReplaceChild("chest", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, -0.4151F, -4.9463F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r47 = chest.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(18, 124).addBox(0.6F, -2.2112F, 1.0157F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(68, 120).addBox(0.6F, -2.2112F, -0.9843F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.3196F, -2.96F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r48 = chest.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(118, 106).mirror().addBox(-1.4958F, -0.0364F, -0.5536F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 0.8104F, -1.3827F, 0.5143F, 0.1295F, -0.0107F));

		PartDefinition cube_r49 = chest.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(118, 108).mirror().addBox(-3.1645F, -0.9395F, -0.5536F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 0.8104F, -1.3827F, 0.3431F, 0.4109F, -0.6271F));

		PartDefinition cube_r50 = chest.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(36, 58).mirror().addBox(-10.0534F, -2.5847F, -0.5536F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 0.8104F, -1.3827F, 0.0273F, 0.5283F, -1.3028F));

		PartDefinition cube_r51 = chest.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(65, 17).mirror().addBox(0.103F, 0.2427F, -3.3584F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-1.3481F, 8.1639F, -3.4833F, -0.5149F, 0.3068F, -0.1692F));

		PartDefinition cube_r52 = chest.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(19, 52).mirror().addBox(-0.5F, 0.0F, -1.2F, 1.0F, 0.0F, 7.0F, new CubeDeformation(0.001F)).mirror(false), PartPose.offsetAndRotation(-1.5559F, 8.6361F, -3.7539F, -0.3768F, -0.3762F, 0.7253F));

		PartDefinition cube_r53 = chest.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(21, 23).mirror().addBox(-0.5F, 0.0F, -1.1F, 1.0F, 0.0F, 9.0F, new CubeDeformation(0.001F)).mirror(false), PartPose.offsetAndRotation(-0.8168F, 8.9632F, -3.0891F, -0.1977F, -0.5391F, 0.4282F));

		PartDefinition cube_r54 = chest.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(-0.5F, 0.0F, -1.2F, 1.0F, 0.0F, 12.0F, new CubeDeformation(0.001F)).mirror(false), PartPose.offsetAndRotation(-0.5535F, 8.9753F, -3.2638F, -0.2138F, -0.3691F, 0.3801F));

		PartDefinition cube_r55 = chest.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(118, 110).mirror().addBox(-3.1645F, -0.9395F, -0.5536F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 1.2104F, -3.3827F, 0.3126F, 0.3902F, -0.7088F));

		PartDefinition cube_r56 = chest.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(118, 112).mirror().addBox(-1.4958F, -0.0364F, -0.5536F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 1.2104F, -3.3827F, 0.4791F, 0.129F, -0.085F));

		PartDefinition cube_r57 = chest.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(65, 7).mirror().addBox(-9.0534F, -2.5847F, -0.5536F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 1.2104F, -3.3827F, 0.0168F, 0.4946F, -1.3777F));

		PartDefinition cube_r58 = chest.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, 0.0F, -1.2F, 1.0F, 0.0F, 12.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.7535F, 8.9753F, -3.2638F, -0.2138F, 0.3691F, -0.3801F));

		PartDefinition cube_r59 = chest.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(21, 23).addBox(-0.5F, 0.0F, -1.1F, 1.0F, 0.0F, 9.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(1.0168F, 8.9632F, -3.0891F, -0.1977F, 0.5391F, -0.4282F));

		PartDefinition cube_r60 = chest.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(19, 52).addBox(-0.5F, 0.0F, -1.2F, 1.0F, 0.0F, 7.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(1.7559F, 8.6361F, -3.7539F, -0.3768F, 0.3762F, -0.7253F));

		PartDefinition cube_r61 = chest.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(65, 17).addBox(-2.103F, 0.2427F, -3.3584F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(1.5481F, 8.1639F, -3.4833F, -0.5149F, -0.3068F, 0.1692F));

		PartDefinition cube_r62 = chest.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(50, 72).addBox(-3.9481F, 0.1927F, -5.1911F, 5.0F, 1.0F, 2.0F, new CubeDeformation(0.001F))
				.texOffs(68, 59).addBox(-2.4481F, 0.2589F, -3.3016F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(1.5481F, 8.1639F, -3.4833F, -0.4887F, 0.0F, 0.0F));

		PartDefinition cube_r63 = chest.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(55, 49).addBox(0.1F, -1.0F, 3.0F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(-0.5F, 1.839F, -7.8057F, 0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r64 = chest.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(65, 7).addBox(2.0534F, -2.5847F, -0.5536F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 1.2104F, -3.3827F, 0.0168F, -0.4946F, 1.3777F));

		PartDefinition cube_r65 = chest.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(118, 112).addBox(-0.5042F, -0.0364F, -0.5536F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 1.2104F, -3.3827F, 0.4791F, -0.129F, 0.085F));

		PartDefinition cube_r66 = chest.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(118, 110).addBox(1.1645F, -0.9395F, -0.5536F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 1.2104F, -3.3827F, 0.3126F, -0.3902F, 0.7088F));

		PartDefinition cube_r67 = chest.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(36, 58).addBox(2.0534F, -2.5847F, -0.5536F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 0.8104F, -1.3827F, 0.0273F, -0.5283F, 1.3028F));

		PartDefinition cube_r68 = chest.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(118, 108).addBox(1.1645F, -0.9395F, -0.5536F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 0.8104F, -1.3827F, 0.3431F, -0.4109F, 0.6271F));

		PartDefinition cube_r69 = chest.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(118, 106).addBox(-0.5042F, -0.0364F, -0.5536F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 0.8104F, -1.3827F, 0.5143F, -0.1295F, 0.0107F));

		PartDefinition neck1 = chest.addOrReplaceChild("neck1", CubeListBuilder.create().texOffs(85, 24).addBox(-0.4F, -0.6821F, -2.8658F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.002F)), PartPose.offsetAndRotation(0.0F, 1.1516F, -4.9135F, -0.0201F, 0.0872F, -0.0018F));

		PartDefinition cube_r70 = neck1.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(15, 124).addBox(0.6F, -2.5F, 0.0F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -0.3571F, -0.9175F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r71 = neck1.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(123, 95).addBox(0.6F, -2.4F, 0.0F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -0.7044F, -2.8871F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r72 = neck1.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(31, 98).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.1F, -0.1354F, -0.4863F, 0.5526F, 0.1725F, -0.0204F));

		PartDefinition cube_r73 = neck1.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(78, 17).mirror().addBox(-6.939F, -2.1009F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.1F, -0.1354F, -0.4863F, -0.0097F, 0.5762F, -1.3377F));

		PartDefinition cube_r74 = neck1.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(58, 117).mirror().addBox(-2.7933F, -0.6088F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.1F, -0.1354F, -0.4863F, 0.3497F, 0.4678F, -0.6398F));

		PartDefinition cube_r75 = neck1.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(74, 35).mirror().addBox(-6.0F, 0.0F, -0.5F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, -0.0621F, -2.7913F, 0.6079F, 0.6736F, -0.9422F));

		PartDefinition cube_r76 = neck1.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(58, 117).addBox(0.7933F, -0.6088F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3F, -0.1354F, -0.4863F, 0.3497F, -0.4678F, 0.6398F));

		PartDefinition cube_r77 = neck1.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(78, 17).addBox(1.939F, -2.1009F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3F, -0.1354F, -0.4863F, -0.0097F, -0.5762F, 1.3377F));

		PartDefinition cube_r78 = neck1.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(31, 98).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3F, -0.1354F, -0.4863F, 0.5526F, -0.1725F, 0.0204F));

		PartDefinition cube_r79 = neck1.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(74, 35).addBox(0.0F, 0.0F, -0.5F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, -0.0621F, -2.7913F, 0.6079F, -0.6736F, 0.9422F));

		PartDefinition neck2 = neck1.addOrReplaceChild("neck2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0838F, -2.858F, -0.4368F, 0.0774F, -0.0403F));

		PartDefinition cube_r80 = neck2.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(6, 124).addBox(0.6F, -2.4F, 0.0F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -0.3098F, -1.9975F, 0.2094F, 0.0F, 0.0F));

		PartDefinition cube_r81 = neck2.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(71, 120).addBox(0.6F, -2.5F, 0.0F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.1324F, -3.9582F, 0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r82 = neck2.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(11, 74).addBox(0.1F, -0.1F, 3.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.7561F, -6.8926F, 0.2094F, 0.0F, 0.0F));

		PartDefinition cube_r83 = neck2.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(89, 34).mirror().addBox(-4.0F, 0.0F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(85, 78).mirror().addBox(-2.4121F, -0.7927F, -1.549F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 0.1807F, -1.6284F, 1.0088F, 1.0151F, -0.4187F));

		PartDefinition cube_r84 = neck2.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(85, 78).addBox(-1.5879F, -0.7927F, -1.549F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(89, 34).addBox(0.0F, 0.0F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 0.1807F, -1.6284F, 1.0088F, -1.0151F, 0.4187F));

		PartDefinition neck3 = neck2.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.519F, 0.613F, -3.7246F, -0.0112F, 0.1737F, -0.0171F));

		PartDefinition cube_r85 = neck3.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(15, 55).addBox(0.0F, -2.1979F, -0.5292F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, -0.2253F, -3.3979F, 0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r86 = neck3.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(50, 67).addBox(0.6F, -2.3F, -0.4F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4229F, -1.5806F, 0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r87 = neck3.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(90, 62).mirror().addBox(-3.1041F, -0.3133F, -0.6919F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1F, 0.2217F, -0.7814F, 1.2128F, 1.1743F, -0.2861F));

		PartDefinition cube_r88 = neck3.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(89, 90).mirror().addBox(-4.0F, 0.0F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1325F, 0.5445F, -3.623F, 1.0542F, 1.2933F, -0.4538F));

		PartDefinition cube_r89 = neck3.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(89, 90).addBox(0.0F, 0.0F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0675F, 0.5445F, -3.623F, 1.0542F, -1.2933F, 0.4538F));

		PartDefinition cube_r90 = neck3.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(90, 62).addBox(-0.8959F, -0.3133F, -0.6919F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1F, 0.2217F, -0.7814F, 1.2128F, -1.1743F, 0.2861F));

		PartDefinition cube_r91 = neck3.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(74, 9).addBox(0.1F, -1.0F, -0.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, 0.8012F, -3.3445F, 0.1222F, 0.0F, 0.0F));

		PartDefinition neck4 = neck3.addOrReplaceChild("neck4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0445F, 0.8025F, -3.5179F, -0.1335F, 0.3169F, 0.0153F));

		PartDefinition cube_r92 = neck4.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(71, 82).addBox(0.6F, -1.8F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6521F, -2.1285F, 0.2531F, 0.0F, 0.0F));

		PartDefinition cube_r93 = neck4.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(85, 37).addBox(0.1F, -1.0F, 0.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, 0.5233F, -3.4954F, 0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r94 = neck4.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(91, 16).mirror().addBox(-4.1378F, 0.0292F, -0.3955F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1F, -0.0163F, -1.9268F, 1.0467F, 1.3248F, -0.4896F));

		PartDefinition cube_r95 = neck4.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(91, 16).addBox(0.1378F, 0.0292F, -0.3955F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1F, -0.0163F, -1.9268F, 1.0467F, -1.3248F, 0.4896F));

		PartDefinition neck5 = neck4.addOrReplaceChild("neck5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0487F, -0.6549F, -2.8931F, -0.0215F, 0.1366F, 0.1701F));

		PartDefinition cube_r96 = neck5.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(61, 17).addBox(0.6F, -1.5594F, -0.993F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0043F, -0.0295F, 0.1396F, 0.0F, 0.0F));

		PartDefinition cube_r97 = neck5.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(12, 104).addBox(0.1F, -1.0F, 1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, 1.4012F, -3.3445F, 0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r98 = neck5.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(101, 28).mirror().addBox(-2.9301F, 0.1249F, -0.0766F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.03F, 1.1079F, -0.8155F, 1.0285F, 1.4212F, -0.5216F));

		PartDefinition cube_r99 = neck5.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(101, 28).addBox(-0.0699F, 0.1249F, -0.0766F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.23F, 1.1079F, -0.8155F, 1.0285F, -1.4212F, 0.5216F));

		PartDefinition neck6 = neck5.addOrReplaceChild("neck6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.3574F, -1.9461F, 0.2608F, 0.0F, 0.0F));

		PartDefinition cube_r100 = neck6.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(12, 112).addBox(0.0F, -1.5F, -1.0F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, -0.1681F, -1.0138F, 0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r101 = neck6.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(71, 86).addBox(0.1F, -1.0F, 0.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, 1.3012F, -3.3445F, 0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r102 = neck6.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(101, 40).mirror().addBox(-3.0713F, 0.0079F, -0.5444F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1F, 0.7616F, -1.776F, 0.8036F, 1.3332F, -0.7448F));

		PartDefinition cube_r103 = neck6.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(101, 40).addBox(0.0713F, 0.0079F, -0.5444F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1F, 0.7616F, -1.776F, 0.8036F, -1.3332F, 0.7448F));

		PartDefinition head1 = neck6.addOrReplaceChild("head1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.52F, 0.6697F, -3.5096F, 0.3483F, 0.1185F, -0.1285F));

		PartDefinition cube_r104 = head1.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(128, 73).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.08F, -0.1004F, -13.987F, -0.6632F, 0.0F, 0.0F));

		PartDefinition cube_r105 = head1.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(128, 76).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.08F, -0.4094F, -13.4727F, 2.042F, 0.0F, 0.0F));

		PartDefinition cube_r106 = head1.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(128, 66).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.08F, -0.1004F, -13.987F, 0.5411F, 0.0F, 0.0F));

		PartDefinition cube_r107 = head1.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(115, 17).addBox(-0.5F, -2.0F, -0.9F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.08F, -1.0031F, -5.8661F, -3.0107F, 0.0F, 0.0F));

		PartDefinition cube_r108 = head1.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(117, 120).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.08F, -2.112F, -5.1044F, -1.789F, 0.0F, 0.0F));

		PartDefinition cube_r109 = head1.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(92, 69).addBox(-0.5F, -3.0F, -2.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.08F, -1.9585F, -6.9088F, -3.098F, 0.0F, 0.0F));

		PartDefinition cube_r110 = head1.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(85, 19).addBox(-0.5F, 0.0F, -3.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.08F, -1.8801F, -7.9057F, 1.6493F, 0.0F, 0.0F));

		PartDefinition cube_r111 = head1.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(17, 115).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.08F, -1.715F, -8.892F, 0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r112 = head1.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(34, 82).addBox(-0.5F, -1.8F, 0.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
				.texOffs(25, 82).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.08F, -1.4179F, -10.6673F, -1.405F, 0.0F, 0.0F));

		PartDefinition cube_r113 = head1.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(30, 118).addBox(-0.5F, -1.9F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.08F, -1.2516F, -11.4498F, -2.9322F, 0.0F, 0.0F));

		PartDefinition cube_r114 = head1.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(101, 85).addBox(-0.5F, -0.1F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.08F, -0.9846F, -12.204F, 1.9111F, 0.0F, 0.0F));

		PartDefinition cube_r115 = head1.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(122, 71).addBox(-0.5F, -0.8526F, 0.617F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.08F, 0.2815F, -13.3286F, 0.384F, 0.0F, 0.0F));

		PartDefinition cube_r116 = head1.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(60, 126).addBox(0.0F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(-0.42F, -1.8121F, -0.4367F, 1.405F, 0.0F, 0.0F));

		PartDefinition cube_r117 = head1.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(92, 80).addBox(0.0F, 0.0F, 0.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(-0.42F, -1.8819F, -2.4355F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r118 = head1.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(0, 77).addBox(-0.5F, 0.4F, 0.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.01F))
				.texOffs(74, 29).addBox(-0.5F, 1.1F, 0.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(-0.42F, -1.868F, -2.0357F, -1.6057F, 0.0F, 0.0F));

		PartDefinition jaw1 = head1.addOrReplaceChild("jaw1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 2.7634F, 2.1103F, 0.7418F, 0.0F, 0.0F));

		PartDefinition cube_r119 = jaw1.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(26, 67).mirror().addBox(-0.4875F, -0.7867F, -4.4989F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.206F)).mirror(false)
				.texOffs(34, 87).mirror().addBox(-0.4875F, -0.2617F, -4.4989F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-1.4525F, 0.4816F, 0.2081F, -0.07F, -0.0696F, 0.0049F));

		PartDefinition cube_r120 = jaw1.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(96, 0).mirror().addBox(-0.7703F, -0.2323F, -0.4502F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.862F, -0.1446F, -3.925F, -1.6493F, -0.0873F, 0.0F));

		PartDefinition cube_r121 = jaw1.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(0, 87).mirror().addBox(-0.4875F, -0.5576F, -1.9085F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.4525F, 0.4816F, 0.2081F, 0.4363F, -0.0698F, 0.0F));

		PartDefinition cube_r122 = jaw1.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(25, 117).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.3478F, 1.8281F, -1.1098F, 2.0944F, -0.0698F, 0.0F));

		PartDefinition cube_r123 = jaw1.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(61, 123).mirror().addBox(-0.4875F, -0.276F, 1.2101F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.4525F, 1.3316F, 0.2081F, -2.8362F, -0.0698F, 0.0F));

		PartDefinition cube_r124 = jaw1.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(53, 117).mirror().addBox(-0.4875F, -1.384F, -3.3779F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.4525F, 1.3316F, 0.2081F, 0.1745F, -0.0698F, 0.0F));

		PartDefinition cube_r125 = jaw1.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(83, 80).mirror().addBox(-0.5F, -1.4F, -0.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(85, 6).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.2268F, 2.2931F, -2.841F, 1.5708F, -0.0698F, 0.0F));

		PartDefinition cube_r126 = jaw1.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(70, 91).mirror().addBox(-0.4875F, -4.2111F, -1.3701F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-1.4525F, 0.4816F, 0.2081F, 1.6581F, -0.0698F, 0.0F));

		PartDefinition cube_r127 = jaw1.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(123, 67).mirror().addBox(-0.833F, -1.0031F, -1.1377F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.812F, -0.1446F, -3.925F, 1.4755F, -0.0838F, 0.038F));

		PartDefinition cube_r128 = jaw1.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(123, 74).mirror().addBox(-0.833F, 0.0664F, -1.6294F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(123, 77).mirror().addBox(-0.833F, 0.0664F, -2.0294F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.812F, -0.1446F, -3.925F, -0.008F, -0.0838F, 0.038F));

		PartDefinition cube_r129 = jaw1.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(123, 86).mirror().addBox(-0.833F, 1.0748F, -0.9634F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.812F, -0.1446F, -3.925F, -0.7498F, -0.0838F, 0.038F));

		PartDefinition cube_r130 = jaw1.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(89, 123).mirror().addBox(-0.833F, 0.4934F, 0.5756F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.205F)).mirror(false), PartPose.offsetAndRotation(-0.812F, -0.1446F, -3.925F, -1.6486F, -0.0838F, 0.038F));

		PartDefinition cube_r131 = jaw1.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(123, 89).mirror().addBox(-0.833F, -1.4825F, 0.1308F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.812F, -0.1446F, -3.925F, -3.106F, -0.0838F, 0.038F));

		PartDefinition cube_r132 = jaw1.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(66, 125).mirror().addBox(-0.7703F, -0.823F, -1.2652F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.862F, -0.1446F, -3.925F, 1.6581F, -0.0873F, 0.0F));

		PartDefinition cube_r133 = jaw1.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(123, 92).mirror().addBox(-0.4875F, 1.8101F, -0.724F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.4525F, 1.3316F, 0.2081F, -1.2654F, -0.0698F, 0.0F));

		PartDefinition cube_r134 = jaw1.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(0, 107).mirror().addBox(-0.4875F, -0.3076F, -0.9085F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.4525F, 0.4816F, 0.2081F, 0.5238F, -0.0695F, -0.0061F));

		PartDefinition cube_r135 = jaw1.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(24, 107).mirror().addBox(-0.5F, -0.9F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.3809F, 0.8134F, -0.6367F, 0.1745F, -0.0698F, 0.0F));

		PartDefinition cube_r136 = jaw1.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(107, 30).mirror().addBox(-0.7703F, 0.5532F, 0.6878F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.862F, -0.1446F, -3.925F, -1.8239F, -0.0873F, 0.0F));

		PartDefinition cube_r137 = jaw1.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(38, 107).mirror().addBox(-0.7703F, -2.6127F, -0.6329F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(74, 107).mirror().addBox(-0.7703F, -2.0127F, -0.6329F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.862F, -0.1446F, -3.925F, 2.9758F, -0.0873F, 0.0F));

		PartDefinition cube_r138 = jaw1.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(99, 42).mirror().addBox(-0.7703F, 1.3464F, -0.559F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.862F, -0.1446F, -3.925F, -1.5795F, -0.0873F, 0.0F));

		PartDefinition cube_r139 = jaw1.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(52, 99).mirror().addBox(-0.7703F, 0.7445F, -3.0434F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.862F, -0.1446F, -3.925F, -0.2967F, -0.0873F, 0.0F));

		PartDefinition cube_r140 = jaw1.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(99, 69).mirror().addBox(-0.7703F, 2.9047F, -0.4499F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.862F, -0.1446F, -3.925F, -1.6144F, -0.0873F, 0.0F));

		PartDefinition cube_r141 = jaw1.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(55, 76).mirror().addBox(-0.7703F, 4.3921F, -0.0846F, 1.0F, 6.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(89, 92).mirror().addBox(-0.7703F, 4.3921F, 1.0404F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(99, 107).mirror().addBox(-0.7703F, 9.3921F, -0.8846F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F)).mirror(false)
				.texOffs(108, 4).mirror().addBox(-0.7703F, 8.5921F, -0.7846F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F)).mirror(false)
				.texOffs(12, 108).mirror().addBox(-0.7703F, 7.7921F, -0.7346F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F)).mirror(false)
				.texOffs(108, 18).mirror().addBox(-0.7703F, 6.9921F, -0.6846F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F)).mirror(false)
				.texOffs(108, 22).mirror().addBox(-0.7703F, 6.1921F, -0.6846F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F)).mirror(false)
				.texOffs(108, 34).mirror().addBox(-0.7703F, 5.3921F, -0.6846F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F)).mirror(false)
				.texOffs(50, 108).mirror().addBox(-0.7703F, 4.5921F, -0.6346F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F)).mirror(false)
				.texOffs(57, 108).mirror().addBox(-0.7703F, 3.7921F, -0.5846F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F)).mirror(false)
				.texOffs(108, 59).mirror().addBox(-0.7703F, 2.9921F, -0.5096F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F)).mirror(false)
				.texOffs(108, 63).mirror().addBox(-0.7703F, 10.1921F, -0.9846F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F)).mirror(false), PartPose.offsetAndRotation(-0.862F, -0.1446F, -3.925F, -1.693F, -0.0873F, 0.0F));

		PartDefinition cube_r142 = jaw1.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(118, 94).mirror().addBox(-0.7703F, 2.561F, 1.588F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.862F, -0.1446F, -3.925F, -1.8151F, -0.0873F, 0.0F));

		PartDefinition cube_r143 = jaw1.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(45, 126).mirror().addBox(-0.7703F, 1.9217F, -10.7929F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false)
				.texOffs(126, 47).mirror().addBox(-0.7703F, 1.8967F, -11.3929F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.862F, -0.1446F, -3.925F, -0.2094F, -0.0873F, 0.0F));

		PartDefinition cube_r144 = jaw1.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(126, 50).mirror().addBox(-0.7703F, -9.794F, -7.372F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.862F, -0.1446F, -3.925F, 0.925F, -0.0873F, 0.0F));

		PartDefinition cube_r145 = jaw1.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(55, 126).mirror().addBox(-0.7703F, -9.5849F, 7.2043F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.862F, -0.1446F, -3.925F, 2.234F, -0.0873F, 0.0F));

		PartDefinition cube_r146 = jaw1.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(126, 98).mirror().addBox(-0.7703F, 4.645F, 9.7555F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.862F, -0.1446F, -3.925F, -2.7402F, -0.0873F, 0.0F));

		PartDefinition cube_r147 = jaw1.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(76, 126).mirror().addBox(-0.7703F, 10.4917F, -1.5003F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(111, 54).mirror().addBox(-0.7703F, 9.9167F, -1.5003F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.205F)).mirror(false)
				.texOffs(89, 126).mirror().addBox(-0.7703F, 10.4917F, -1.0003F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(126, 95).mirror().addBox(-0.7703F, 11.0667F, -1.0003F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.862F, -0.1446F, -3.925F, -1.5533F, -0.0873F, 0.0F));

		PartDefinition cube_r148 = jaw1.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(110, 38).mirror().addBox(-0.7703F, 10.8202F, -2.4804F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F)).mirror(false), PartPose.offsetAndRotation(-0.862F, -0.1446F, -3.925F, -1.5184F, -0.0873F, 0.0F));

		PartDefinition cube_r149 = jaw1.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(64, 108).mirror().addBox(-0.7703F, 10.031F, -6.7059F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F)).mirror(false), PartPose.offsetAndRotation(-0.862F, -0.1446F, -3.925F, -1.1257F, -0.0873F, 0.0F));

		PartDefinition cube_r150 = jaw1.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(125, 30).mirror().addBox(-0.833F, -1.184F, -0.6584F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(125, 57).mirror().addBox(-0.833F, -1.184F, -0.9584F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.812F, -0.1446F, -3.925F, 2.8718F, -0.0838F, 0.038F));

		PartDefinition cube_r151 = jaw1.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(125, 60).mirror().addBox(-0.833F, -1.3543F, -0.2791F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.812F, -0.1446F, -3.925F, -2.7569F, -0.0838F, 0.038F));

		PartDefinition cube_r152 = jaw1.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(125, 63).mirror().addBox(-0.833F, -0.0503F, 0.4575F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.812F, -0.1446F, -3.925F, -1.4915F, -0.0838F, 0.038F));

		PartDefinition cube_r153 = jaw1.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(123, 92).addBox(-0.5125F, 1.8101F, -0.724F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.6125F, 1.3316F, 0.2081F, -1.2654F, 0.0698F, 0.0F));

		PartDefinition cube_r154 = jaw1.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(66, 125).addBox(-0.2297F, -0.823F, -1.2652F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.022F, -0.1446F, -3.925F, 1.6581F, 0.0873F, 0.0F));

		PartDefinition cube_r155 = jaw1.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(125, 63).addBox(-0.167F, -0.0503F, 0.4575F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.972F, -0.1446F, -3.925F, -1.4915F, 0.0838F, -0.038F));

		PartDefinition cube_r156 = jaw1.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(125, 60).addBox(-0.167F, -1.3543F, -0.2791F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.972F, -0.1446F, -3.925F, -2.7569F, 0.0838F, -0.038F));

		PartDefinition cube_r157 = jaw1.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(125, 57).addBox(-0.167F, -1.184F, -0.9584F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(125, 30).addBox(-0.167F, -1.184F, -0.6584F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.972F, -0.1446F, -3.925F, 2.8718F, 0.0838F, -0.038F));

		PartDefinition cube_r158 = jaw1.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(123, 89).addBox(-0.167F, -1.4825F, 0.1308F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.972F, -0.1446F, -3.925F, -3.106F, 0.0838F, -0.038F));

		PartDefinition cube_r159 = jaw1.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(89, 123).addBox(-0.167F, 0.4934F, 0.5756F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.205F)), PartPose.offsetAndRotation(0.972F, -0.1446F, -3.925F, -1.6486F, 0.0838F, -0.038F));

		PartDefinition cube_r160 = jaw1.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(123, 86).addBox(-0.167F, 1.0748F, -0.9634F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.972F, -0.1446F, -3.925F, -0.7498F, 0.0838F, -0.038F));

		PartDefinition cube_r161 = jaw1.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(123, 77).addBox(-0.167F, 0.0664F, -2.0294F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(123, 74).addBox(-0.167F, 0.0664F, -1.6294F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.972F, -0.1446F, -3.925F, -0.008F, 0.0838F, -0.038F));

		PartDefinition cube_r162 = jaw1.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(123, 67).addBox(-0.167F, -1.0031F, -1.1377F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.972F, -0.1446F, -3.925F, 1.4755F, 0.0838F, -0.038F));

		PartDefinition cube_r163 = jaw1.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(70, 91).addBox(-0.5125F, -4.2111F, -1.3701F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(1.6125F, 0.4816F, 0.2081F, 1.6581F, 0.0698F, 0.0F));

		PartDefinition cube_r164 = jaw1.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(85, 6).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F))
				.texOffs(83, 80).addBox(-0.5F, -1.4F, -0.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.3868F, 2.2931F, -2.841F, 1.5708F, 0.0698F, 0.0F));

		PartDefinition cube_r165 = jaw1.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(53, 117).addBox(-0.5125F, -1.384F, -3.3779F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.6125F, 1.3316F, 0.2081F, 0.1745F, 0.0698F, 0.0F));

		PartDefinition cube_r166 = jaw1.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(61, 123).addBox(-0.5125F, -0.276F, 1.2101F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.6125F, 1.3316F, 0.2081F, -2.8362F, 0.0698F, 0.0F));

		PartDefinition cube_r167 = jaw1.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(25, 117).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.5078F, 1.8281F, -1.1098F, 2.0944F, 0.0698F, 0.0F));

		PartDefinition cube_r168 = jaw1.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(0, 107).addBox(-0.5125F, -0.3076F, -0.9085F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.6125F, 0.4816F, 0.2081F, 0.5238F, 0.0695F, 0.0061F));

		PartDefinition cube_r169 = jaw1.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(24, 107).addBox(-0.5F, -0.9F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.5409F, 0.8134F, -0.6367F, 0.1745F, 0.0698F, 0.0F));

		PartDefinition cube_r170 = jaw1.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(0, 87).addBox(-0.5125F, -0.5576F, -1.9085F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.6125F, 0.4816F, 0.2081F, 0.4363F, 0.0698F, 0.0F));

		PartDefinition cube_r171 = jaw1.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(74, 107).addBox(-0.2297F, -2.0127F, -0.6329F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F))
				.texOffs(38, 107).addBox(-0.2297F, -2.6127F, -0.6329F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.022F, -0.1446F, -3.925F, 2.9758F, 0.0873F, 0.0F));

		PartDefinition cube_r172 = jaw1.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(52, 99).addBox(-0.2297F, 0.7445F, -3.0434F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.022F, -0.1446F, -3.925F, -0.2967F, 0.0873F, 0.0F));

		PartDefinition cube_r173 = jaw1.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(107, 30).addBox(-0.2297F, 0.5532F, 0.6878F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.022F, -0.1446F, -3.925F, -1.8239F, 0.0873F, 0.0F));

		PartDefinition cube_r174 = jaw1.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(118, 94).addBox(-0.2297F, 2.561F, 1.588F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(1.022F, -0.1446F, -3.925F, -1.8151F, 0.0873F, 0.0F));

		PartDefinition cube_r175 = jaw1.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(126, 95).addBox(-0.2297F, 11.0667F, -1.0003F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(89, 126).addBox(-0.2297F, 10.4917F, -1.0003F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(111, 54).addBox(-0.2297F, 9.9167F, -1.5003F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.205F))
				.texOffs(76, 126).addBox(-0.2297F, 10.4917F, -1.5003F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.022F, -0.1446F, -3.925F, -1.5533F, 0.0873F, 0.0F));

		PartDefinition cube_r176 = jaw1.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(126, 98).addBox(-0.2297F, 4.645F, 9.7555F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(1.022F, -0.1446F, -3.925F, -2.7402F, 0.0873F, 0.0F));

		PartDefinition cube_r177 = jaw1.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(55, 126).addBox(-0.2297F, -9.5849F, 7.2043F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.022F, -0.1446F, -3.925F, 2.234F, 0.0873F, 0.0F));

		PartDefinition cube_r178 = jaw1.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(126, 50).addBox(-0.2297F, -9.794F, -7.372F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(1.022F, -0.1446F, -3.925F, 0.925F, 0.0873F, 0.0F));

		PartDefinition cube_r179 = jaw1.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(126, 47).addBox(-0.2297F, 1.8967F, -11.3929F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(45, 126).addBox(-0.2297F, 1.9217F, -10.7929F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(1.022F, -0.1446F, -3.925F, -0.2094F, 0.0873F, 0.0F));

		PartDefinition cube_r180 = jaw1.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(89, 92).addBox(-0.2297F, 4.3921F, 1.0404F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(108, 59).addBox(-0.2297F, 2.9921F, -0.5096F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F))
				.texOffs(57, 108).addBox(-0.2297F, 3.7921F, -0.5846F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F))
				.texOffs(50, 108).addBox(-0.2297F, 4.5921F, -0.6346F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F))
				.texOffs(108, 34).addBox(-0.2297F, 5.3921F, -0.6846F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F))
				.texOffs(108, 22).addBox(-0.2297F, 6.1921F, -0.6846F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F))
				.texOffs(108, 18).addBox(-0.2297F, 6.9921F, -0.6846F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F))
				.texOffs(12, 108).addBox(-0.2297F, 7.7921F, -0.7346F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F))
				.texOffs(108, 4).addBox(-0.2297F, 8.5921F, -0.7846F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F))
				.texOffs(108, 63).addBox(-0.2297F, 10.1921F, -0.9846F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F))
				.texOffs(99, 107).addBox(-0.2297F, 9.3921F, -0.8846F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F))
				.texOffs(55, 76).addBox(-0.2297F, 4.3921F, -0.0846F, 1.0F, 6.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.022F, -0.1446F, -3.925F, -1.693F, 0.0873F, 0.0F));

		PartDefinition cube_r181 = jaw1.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(64, 108).addBox(-0.2297F, 10.031F, -6.7059F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(1.022F, -0.1446F, -3.925F, -1.1257F, 0.0873F, 0.0F));

		PartDefinition cube_r182 = jaw1.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(110, 38).addBox(-0.2297F, 10.8202F, -2.4804F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(1.022F, -0.1446F, -3.925F, -1.5184F, 0.0873F, 0.0F));

		PartDefinition cube_r183 = jaw1.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(99, 69).addBox(-0.2297F, 2.9047F, -0.4499F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.022F, -0.1446F, -3.925F, -1.6144F, 0.0873F, 0.0F));

		PartDefinition cube_r184 = jaw1.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(99, 42).addBox(-0.2297F, 1.3464F, -0.559F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.022F, -0.1446F, -3.925F, -1.5795F, 0.0873F, 0.0F));

		PartDefinition cube_r185 = jaw1.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(96, 0).addBox(-0.2297F, -0.2323F, -0.4502F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.022F, -0.1446F, -3.925F, -1.6493F, 0.0873F, 0.0F));

		PartDefinition cube_r186 = jaw1.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(34, 87).addBox(-0.5125F, -0.2617F, -4.4989F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.206F))
				.texOffs(26, 67).addBox(-0.5125F, -0.7867F, -4.4989F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(1.6125F, 0.4816F, 0.2081F, -0.07F, 0.0696F, -0.0049F));

		PartDefinition leftFace = head1.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offsetAndRotation(0.441F, 1.1138F, 0.0088F, 0.0F, -0.0742F, 0.0F));

		PartDefinition cube_r187 = leftFace.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(0, 82).addBox(-0.5097F, 0.155F, -1.0845F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.925F, -0.8298F, -1.132F, -1.9009F, 0.096F, -0.0129F));

		PartDefinition cube_r188 = leftFace.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(102, 118).addBox(-0.5097F, -1.8545F, -0.2242F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.925F, -0.8298F, -1.132F, 2.9424F, 0.096F, -0.0129F));

		PartDefinition cube_r189 = leftFace.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(81, 59).addBox(-0.5097F, -0.3201F, -1.8503F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.925F, -0.8298F, -1.132F, 1.4589F, 0.096F, -0.0129F));

		PartDefinition cube_r190 = leftFace.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(118, 98).addBox(-0.5097F, -0.1303F, 0.2074F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.925F, -0.8298F, -1.132F, -0.0683F, 0.096F, -0.0129F));

		PartDefinition cube_r191 = leftFace.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(101, 60).addBox(-0.5097F, -1.2587F, 0.0953F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.925F, -0.8298F, -1.132F, -1.3336F, 0.096F, -0.0129F));

		PartDefinition cube_r192 = leftFace.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(78, 19).addBox(-0.5097F, -0.5412F, -1.2448F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.925F, -0.8298F, -1.132F, -2.8608F, 0.096F, -0.0129F));

		PartDefinition cube_r193 = leftFace.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(89, 106).addBox(-0.5097F, 0.2697F, -0.0798F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.925F, -0.8298F, -1.132F, 1.9825F, 0.096F, -0.0129F));

		PartDefinition cube_r194 = leftFace.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(81, 48).addBox(-0.5097F, -1.1652F, 0.4367F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.925F, -0.8298F, -1.132F, 0.7171F, 0.096F, -0.0129F));

		PartDefinition cube_r195 = leftFace.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(36, 115).addBox(-0.5097F, -1.7678F, -0.7444F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.925F, -0.8298F, -1.132F, -0.1556F, 0.096F, -0.0129F));

		PartDefinition cube_r196 = leftFace.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(121, 51).addBox(-0.5097F, -1.0511F, -1.6248F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.925F, -0.8298F, -1.132F, -0.8537F, 0.096F, -0.0129F));

		PartDefinition cube_r197 = leftFace.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(95, 111).addBox(-0.5097F, 0.3479F, -1.0806F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.925F, -0.8298F, -1.132F, -1.9445F, 0.096F, -0.0129F));

		PartDefinition cube_r198 = leftFace.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(31, 127).addBox(-0.5097F, -1.5171F, 0.2896F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.925F, -0.8298F, -1.132F, 2.6806F, 0.096F, -0.0129F));

		PartDefinition cube_r199 = leftFace.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(126, 101).addBox(-0.5097F, -1.7746F, -1.4652F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.925F, -0.8298F, -1.132F, 1.5898F, 0.096F, -0.0129F));

		PartDefinition cube_r200 = leftFace.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(117, 0).addBox(-0.3756F, -0.6811F, 0.2834F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F))
				.texOffs(121, 45).addBox(-0.3756F, -1.5525F, 0.0721F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4517F, -1.2761F, -3.6668F, 1.2399F, 0.1304F, -0.0234F));

		PartDefinition cube_r201 = leftFace.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(108, 86).addBox(-0.3756F, -1.2443F, 0.6927F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.4517F, -1.2761F, -3.6668F, 0.1491F, 0.1304F, -0.0234F));

		PartDefinition cube_r202 = leftFace.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(10, 123).addBox(-0.3756F, -1.8156F, 0.0418F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4517F, -1.2761F, -3.6668F, -0.3309F, 0.1304F, -0.0234F));

		PartDefinition cube_r203 = leftFace.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(110, 72).addBox(-0.3756F, -0.7187F, -1.749F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.4517F, -1.2761F, -3.6668F, -1.7271F, 0.1304F, -0.0234F));

		PartDefinition cube_r204 = leftFace.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(125, 80).addBox(-0.3756F, 0.7173F, -0.5224F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4517F, -1.2761F, -3.6668F, -3.0361F, 0.1304F, -0.0234F));

		PartDefinition cube_r205 = leftFace.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(106, 109).addBox(-0.3756F, -0.0679F, -1.1954F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.209F))
				.texOffs(125, 111).addBox(-0.3756F, -0.4679F, -1.1954F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.4517F, -1.2761F, -3.6668F, 2.5969F, 0.1304F, -0.0234F));

		PartDefinition cube_r206 = leftFace.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(125, 108).addBox(-0.3756F, -1.2227F, -0.329F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.209F))
				.texOffs(125, 105).addBox(-0.3756F, -1.2227F, 0.246F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.4517F, -1.2761F, -3.6668F, -2.5038F, 0.1304F, -0.0234F));

		PartDefinition cube_r207 = leftFace.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(104, 125).addBox(-0.3756F, -0.0688F, 0.657F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.209F)), PartPose.offsetAndRotation(0.4517F, -1.2761F, -3.6668F, -1.6399F, 0.1304F, -0.0234F));

		PartDefinition cube_r208 = leftFace.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(99, 125).addBox(-0.3756F, 0.6671F, -0.0892F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.4517F, -1.2761F, -3.6668F, -0.9854F, 0.1304F, -0.0234F));

		PartDefinition cube_r209 = leftFace.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(101, 64).addBox(-0.1882F, 3.5197F, 6.4527F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.3964F, 0.6731F, -4.3294F, -2.8977F, 0.1827F, -0.0236F));

		PartDefinition cube_r210 = leftFace.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(51, 121).addBox(-0.1882F, -6.6941F, 4.0936F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.306F)), PartPose.offsetAndRotation(0.3964F, 0.6731F, -4.3294F, 1.9019F, 0.1827F, -0.0236F));

		PartDefinition cube_r211 = leftFace.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(110, 26).addBox(-0.1882F, -5.0936F, -6.3191F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.3964F, 0.6731F, -4.3294F, 0.3311F, 0.1827F, -0.0236F));

		PartDefinition cube_r212 = leftFace.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(120, 61).addBox(-0.1882F, -6.4869F, -7.1304F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(120, 58).addBox(-0.1882F, -6.4869F, -6.8304F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.3964F, 0.6731F, -4.3294F, 0.5056F, 0.1827F, -0.0236F));

		PartDefinition cube_r213 = leftFace.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(121, 48).addBox(-0.1882F, -6.6945F, 5.2137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.3964F, 0.6731F, -4.3294F, 2.0328F, 0.1827F, -0.0236F));

		PartDefinition cube_r214 = leftFace.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(120, 64).addBox(-0.1882F, 4.9466F, 5.5467F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.3964F, 0.6731F, -4.3294F, -2.7232F, 0.1827F, -0.0236F));

		PartDefinition cube_r215 = leftFace.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(122, 0).addBox(-0.1882F, 5.8337F, -5.1351F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.3964F, 0.6731F, -4.3294F, -1.2833F, 0.1827F, -0.0236F));

		PartDefinition cube_r216 = leftFace.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(103, 0).addBox(-0.1882F, -3.9965F, -7.1801F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.3964F, 0.6731F, -4.3294F, 0.1129F, 0.1827F, -0.0236F));

		PartDefinition cube_r217 = leftFace.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(123, 54).addBox(-0.3369F, -2.8978F, -4.5508F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F))
				.texOffs(83, 85).addBox(-0.3369F, -2.8978F, -4.0508F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.3964F, 0.6731F, -4.3294F, 0.0519F, 0.1827F, -0.0236F));

		PartDefinition cube_r218 = leftFace.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(85, 64).addBox(-0.3369F, -1.6052F, -4.4106F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.3964F, 0.6731F, -4.3294F, -0.2623F, 0.1827F, -0.0236F));

		PartDefinition cube_r219 = leftFace.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(9, 126).addBox(-0.3369F, -1.9525F, -1.5692F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(110, 0).addBox(-0.3369F, -2.3525F, -2.5692F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F))
				.texOffs(45, 123).addBox(-0.3369F, -2.8525F, -1.5692F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.209F)), PartPose.offsetAndRotation(0.3964F, 0.6731F, -4.3294F, 0.017F, 0.1827F, -0.0236F));

		PartDefinition cube_r220 = leftFace.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(101, 23).addBox(-0.3756F, -0.9183F, -1.3778F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4517F, -1.2761F, -3.6668F, 0.0182F, 0.1304F, -0.0234F));

		PartDefinition cube_r221 = leftFace.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(122, 120).addBox(-0.3756F, -0.6754F, 0.7374F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.4517F, -1.2761F, -3.6668F, 1.9381F, 0.1304F, -0.0234F));

		PartDefinition cube_r222 = leftFace.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(122, 34).addBox(-0.6953F, -0.0656F, -0.5098F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.15F))
				.texOffs(30, 122).addBox(-0.4703F, -0.0656F, -0.5098F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F)), PartPose.offsetAndRotation(0.4517F, -1.2761F, -3.6668F, -2.94F, 0.1391F, -0.0227F));

		PartDefinition cube_r223 = leftFace.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(125, 3).addBox(-0.5993F, 8.573F, 0.0032F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.002F)), PartPose.offsetAndRotation(0.3964F, 0.6731F, -4.3294F, -1.7911F, 0.173F, -0.0221F));

		PartDefinition cube_r224 = leftFace.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(124, 123).addBox(-0.5993F, 7.7274F, -0.7566F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.3964F, 0.6731F, -4.3294F, -1.7038F, 0.173F, -0.0221F));

		PartDefinition cube_r225 = leftFace.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(106, 105).addBox(-0.5993F, 6.8906F, -0.7329F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(0.3964F, 0.6731F, -4.3294F, -1.8347F, 0.173F, -0.0221F));

		PartDefinition cube_r226 = leftFace.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(35, 120).addBox(-0.5993F, -0.5577F, -0.4139F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(120, 30).addBox(-0.5993F, -0.5577F, 0.3862F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(120, 20).addBox(-0.5993F, -0.5577F, 1.1861F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(120, 16).addBox(-0.5993F, -0.6578F, 1.9862F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(15, 120).addBox(-0.5993F, -0.7078F, 2.7861F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.3964F, 0.6731F, -4.3294F, 3.1395F, 0.173F, -0.0221F));

		PartDefinition cube_r227 = leftFace.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(120, 4).addBox(-0.5993F, -0.9953F, 3.5991F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(0, 120).addBox(-0.5993F, -1.0953F, 4.3991F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(10, 119).addBox(-0.5993F, -1.1953F, 5.1991F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(26, 125).addBox(-0.5993F, -0.3953F, 9.1991F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(86, 118).addBox(-0.5993F, -0.6953F, 8.3991F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(118, 76).addBox(-0.5993F, -0.6953F, 6.7991F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(118, 67).addBox(-0.5993F, -0.9953F, 5.9991F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.3964F, 0.6731F, -4.3294F, 3.0522F, 0.173F, -0.0221F));

		PartDefinition cube_r228 = leftFace.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(118, 54).addBox(-0.5993F, -0.6617F, 5.9748F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.3964F, 0.6731F, -4.3294F, 2.965F, 0.173F, -0.0221F));

		PartDefinition cube_r229 = leftFace.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(7, 99).addBox(-0.5993F, -6.0097F, -0.1385F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(0.3964F, 0.6731F, -4.3294F, 1.4814F, 0.173F, -0.0221F));

		PartDefinition cube_r230 = leftFace.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(125, 17).addBox(-0.5993F, -6.1712F, 3.5554F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(0.3964F, 0.6731F, -4.3294F, 1.8043F, 0.173F, -0.0221F));

		PartDefinition cube_r231 = leftFace.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(125, 20).addBox(-0.5993F, 6.2779F, -5.6883F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(0.3964F, 0.6731F, -4.3294F, -1.1628F, 0.173F, -0.0221F));

		PartDefinition cube_r232 = leftFace.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(125, 14).addBox(-0.5993F, -4.8202F, -6.9666F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(0.3964F, 0.6731F, -4.3294F, 0.2771F, 0.173F, -0.0221F));

		PartDefinition cube_r233 = leftFace.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(31, 113).addBox(-0.5993F, -5.619F, 1.9899F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.009F))
				.texOffs(81, 112).addBox(-0.5993F, -5.619F, 2.9899F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(0.3964F, 0.6731F, -4.3294F, 1.6996F, 0.173F, -0.0221F));

		PartDefinition cube_r234 = leftFace.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(115, 30).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(-0.0457F, -2.4878F, -5.8828F, 1.6036F, 0.173F, -0.0221F));

		PartDefinition cube_r235 = leftFace.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(65, 74).addBox(-0.5993F, -4.0121F, 0.0016F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.3964F, 0.6731F, -4.3294F, 1.5163F, 0.173F, -0.0221F));

		PartDefinition cube_r236 = leftFace.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(25, 87).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(0.3436F, 0.8447F, -3.9712F, 1.1248F, 0.1206F, -0.0219F));

		PartDefinition cube_r237 = leftFace.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(94, 98).addBox(-0.5F, 0.3F, -0.85F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.002F)), PartPose.offsetAndRotation(0.8405F, 0.0268F, 0.2743F, -3.0204F, 0.1206F, -0.0219F));

		PartDefinition cube_r238 = leftFace.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(24, 98).addBox(-0.5F, -1.0F, -0.575F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(0.8832F, -0.15F, 0.6583F, -2.7149F, 0.1206F, -0.0219F));

		PartDefinition cube_r239 = leftFace.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(118, 41).addBox(-0.5F, -1.5F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.8306F, 1.3924F, -0.0544F, -1.5805F, 0.1206F, -0.0219F));

		PartDefinition cube_r240 = leftFace.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(74, 80).addBox(-0.5F, -2.0F, -3.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(0.588F, 1.2912F, -2.037F, -1.6241F, 0.1206F, -0.0219F));

		PartDefinition cube_r241 = leftFace.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(23, 92).addBox(-0.5F, -2.4F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.4693F, 0.4832F, -2.8696F, -0.2278F, 0.1206F, -0.0219F));

		PartDefinition cube_r242 = leftFace.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(43, 82).addBox(-1.5F, -1.0F, -0.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.6989F, -1.6153F, -0.8678F, -0.0958F, 0.1221F, 0.0055F));

		PartDefinition cube_r243 = leftFace.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(62, 82).addBox(-1.525F, -1.35F, -0.3F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.4878F, -1.6574F, -2.5901F, -0.2267F, 0.1221F, 0.0055F));

		PartDefinition cube_r244 = leftFace.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(65, 128).addBox(-0.8772F, -6.8176F, -7.5491F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.3964F, 0.6731F, -4.3294F, 0.5411F, 0.1265F, 0.0F));

		PartDefinition cube_r245 = leftFace.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(128, 86).addBox(-0.8772F, -7.3943F, 5.3307F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.3964F, 0.6731F, -4.3294F, 2.042F, 0.1265F, 0.0F));

		PartDefinition cube_r246 = leftFace.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(84, 128).addBox(-0.8772F, 4.2894F, -9.0117F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.3964F, 0.6731F, -4.3294F, -0.6632F, 0.1265F, 0.0F));

		PartDefinition cube_r247 = leftFace.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(118, 90).addBox(-0.5F, -1.8F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.251F, 1.7611F, 1.6838F, 1.1248F, 0.1206F, -0.0219F));

		PartDefinition cube_r248 = leftFace.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(71, 126).addBox(-0.5F, -0.75F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.0796F, -1.6926F, 0.8951F, 1.0812F, 0.1206F, -0.0219F));

		PartDefinition cube_r249 = leftFace.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(118, 86).addBox(-0.5F, -0.7F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.217F, 0.4585F, 1.6392F, 0.6012F, 0.1206F, -0.0219F));

		PartDefinition cube_r250 = leftFace.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(0, 92).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.4295F, -3.0179F, -2.5645F, -0.0097F, 0.1206F, -0.0219F));

		PartDefinition rightFace = head1.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.281F, 1.1138F, 0.0088F, 0.0F, 0.0742F, 0.0F));

		PartDefinition cube_r251 = rightFace.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(0, 82).mirror().addBox(-0.4903F, 0.155F, -1.0845F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.925F, -0.8298F, -1.132F, -1.9009F, -0.096F, 0.0129F));

		PartDefinition cube_r252 = rightFace.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(102, 118).mirror().addBox(-0.4903F, -1.8545F, -0.2242F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.925F, -0.8298F, -1.132F, 2.9424F, -0.096F, 0.0129F));

		PartDefinition cube_r253 = rightFace.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(81, 59).mirror().addBox(-0.4903F, -0.3201F, -1.8503F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.925F, -0.8298F, -1.132F, 1.4589F, -0.096F, 0.0129F));

		PartDefinition cube_r254 = rightFace.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(118, 98).mirror().addBox(-0.4903F, -0.1303F, 0.2074F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.925F, -0.8298F, -1.132F, -0.0683F, -0.096F, 0.0129F));

		PartDefinition cube_r255 = rightFace.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(101, 60).mirror().addBox(-0.4903F, -1.2587F, 0.0953F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.925F, -0.8298F, -1.132F, -1.3336F, -0.096F, 0.0129F));

		PartDefinition cube_r256 = rightFace.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(78, 19).mirror().addBox(-0.4903F, -0.5412F, -1.2448F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.925F, -0.8298F, -1.132F, -2.8608F, -0.096F, 0.0129F));

		PartDefinition cube_r257 = rightFace.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(89, 106).mirror().addBox(-0.4903F, 0.2697F, -0.0798F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.925F, -0.8298F, -1.132F, 1.9825F, -0.096F, 0.0129F));

		PartDefinition cube_r258 = rightFace.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(81, 48).mirror().addBox(-0.4903F, -1.1652F, 0.4367F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.925F, -0.8298F, -1.132F, 0.7171F, -0.096F, 0.0129F));

		PartDefinition cube_r259 = rightFace.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(36, 115).mirror().addBox(-0.4903F, -1.7678F, -0.7444F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.925F, -0.8298F, -1.132F, -0.1556F, -0.096F, 0.0129F));

		PartDefinition cube_r260 = rightFace.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(121, 51).mirror().addBox(-0.4903F, -1.0511F, -1.6248F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.925F, -0.8298F, -1.132F, -0.8537F, -0.096F, 0.0129F));

		PartDefinition cube_r261 = rightFace.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(95, 111).mirror().addBox(-0.4903F, 0.3479F, -1.0806F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.925F, -0.8298F, -1.132F, -1.9445F, -0.096F, 0.0129F));

		PartDefinition cube_r262 = rightFace.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(31, 127).mirror().addBox(-0.4903F, -1.5171F, 0.2896F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.925F, -0.8298F, -1.132F, 2.6806F, -0.096F, 0.0129F));

		PartDefinition cube_r263 = rightFace.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(126, 101).mirror().addBox(-0.4903F, -1.7746F, -1.4652F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.925F, -0.8298F, -1.132F, 1.5898F, -0.096F, 0.0129F));

		PartDefinition cube_r264 = rightFace.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(117, 0).mirror().addBox(-0.6244F, -0.6811F, 0.2834F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(121, 45).mirror().addBox(-0.6244F, -1.5525F, 0.0721F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4517F, -1.2761F, -3.6668F, 1.2399F, -0.1304F, 0.0234F));

		PartDefinition cube_r265 = rightFace.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(108, 86).mirror().addBox(-0.6244F, -1.2443F, 0.6927F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.4517F, -1.2761F, -3.6668F, 0.1491F, -0.1304F, 0.0234F));

		PartDefinition cube_r266 = rightFace.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(10, 123).mirror().addBox(-0.6244F, -1.8156F, 0.0418F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4517F, -1.2761F, -3.6668F, -0.3309F, -0.1304F, 0.0234F));

		PartDefinition cube_r267 = rightFace.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(110, 72).mirror().addBox(-0.6244F, -0.7187F, -1.749F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.4517F, -1.2761F, -3.6668F, -1.7271F, -0.1304F, 0.0234F));

		PartDefinition cube_r268 = rightFace.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(125, 80).mirror().addBox(-0.6244F, 0.7173F, -0.5224F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4517F, -1.2761F, -3.6668F, -3.0361F, -0.1304F, 0.0234F));

		PartDefinition cube_r269 = rightFace.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(106, 109).mirror().addBox(-0.6244F, -0.0679F, -1.1954F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.209F)).mirror(false)
				.texOffs(125, 111).mirror().addBox(-0.6244F, -0.4679F, -1.1954F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.4517F, -1.2761F, -3.6668F, 2.5969F, -0.1304F, 0.0234F));

		PartDefinition cube_r270 = rightFace.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(125, 108).mirror().addBox(-0.6244F, -1.2227F, -0.329F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.209F)).mirror(false)
				.texOffs(125, 105).mirror().addBox(-0.6244F, -1.2227F, 0.246F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.4517F, -1.2761F, -3.6668F, -2.5038F, -0.1304F, 0.0234F));

		PartDefinition cube_r271 = rightFace.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(104, 125).mirror().addBox(-0.6244F, -0.0688F, 0.657F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.209F)).mirror(false), PartPose.offsetAndRotation(-0.4517F, -1.2761F, -3.6668F, -1.6399F, -0.1304F, 0.0234F));

		PartDefinition cube_r272 = rightFace.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(99, 125).mirror().addBox(-0.6244F, 0.6671F, -0.0892F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.4517F, -1.2761F, -3.6668F, -0.9854F, -0.1304F, 0.0234F));

		PartDefinition cube_r273 = rightFace.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(101, 64).mirror().addBox(-0.8118F, 3.5197F, 6.4527F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.3964F, 0.6731F, -4.3294F, -2.8977F, -0.1827F, 0.0236F));

		PartDefinition cube_r274 = rightFace.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(51, 121).mirror().addBox(-0.8118F, -6.6941F, 4.0936F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.306F)).mirror(false), PartPose.offsetAndRotation(-0.3964F, 0.6731F, -4.3294F, 1.9019F, -0.1827F, 0.0236F));

		PartDefinition cube_r275 = rightFace.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(110, 26).mirror().addBox(-0.8118F, -5.0936F, -6.3191F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.3964F, 0.6731F, -4.3294F, 0.3311F, -0.1827F, 0.0236F));

		PartDefinition cube_r276 = rightFace.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(120, 61).mirror().addBox(-0.8118F, -6.4869F, -7.1304F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(120, 58).mirror().addBox(-0.8118F, -6.4869F, -6.8304F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.3964F, 0.6731F, -4.3294F, 0.5056F, -0.1827F, 0.0236F));

		PartDefinition cube_r277 = rightFace.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(121, 48).mirror().addBox(-0.8118F, -6.6945F, 5.2137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.3964F, 0.6731F, -4.3294F, 2.0328F, -0.1827F, 0.0236F));

		PartDefinition cube_r278 = rightFace.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(120, 64).mirror().addBox(-0.8118F, 4.9466F, 5.5467F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.3964F, 0.6731F, -4.3294F, -2.7232F, -0.1827F, 0.0236F));

		PartDefinition cube_r279 = rightFace.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(122, 0).mirror().addBox(-0.8118F, 5.8337F, -5.1351F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.3964F, 0.6731F, -4.3294F, -1.2833F, -0.1827F, 0.0236F));

		PartDefinition cube_r280 = rightFace.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(103, 0).mirror().addBox(-0.8118F, -3.9965F, -7.1801F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.3964F, 0.6731F, -4.3294F, 0.1129F, -0.1827F, 0.0236F));

		PartDefinition cube_r281 = rightFace.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(123, 54).mirror().addBox(-0.6631F, -2.8978F, -4.5508F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false)
				.texOffs(83, 85).mirror().addBox(-0.6631F, -2.8978F, -4.0508F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.3964F, 0.6731F, -4.3294F, 0.0519F, -0.1827F, 0.0236F));

		PartDefinition cube_r282 = rightFace.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(85, 64).mirror().addBox(-0.6631F, -1.6052F, -4.4106F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.3964F, 0.6731F, -4.3294F, -0.2623F, -0.1827F, 0.0236F));

		PartDefinition cube_r283 = rightFace.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(9, 126).mirror().addBox(-0.6631F, -1.9525F, -1.5692F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(110, 0).mirror().addBox(-0.6631F, -2.3525F, -2.5692F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F)).mirror(false)
				.texOffs(45, 123).mirror().addBox(-0.6631F, -2.8525F, -1.5692F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.209F)).mirror(false), PartPose.offsetAndRotation(-0.3964F, 0.6731F, -4.3294F, 0.017F, -0.1827F, 0.0236F));

		PartDefinition cube_r284 = rightFace.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(101, 23).mirror().addBox(-0.6244F, -0.9183F, -1.3778F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.4517F, -1.2761F, -3.6668F, 0.0182F, -0.1304F, 0.0234F));

		PartDefinition cube_r285 = rightFace.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(122, 120).mirror().addBox(-0.6244F, -0.6754F, 0.7374F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.4517F, -1.2761F, -3.6668F, 1.9381F, -0.1304F, 0.0234F));

		PartDefinition cube_r286 = rightFace.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(122, 34).mirror().addBox(-0.3047F, -0.0656F, -0.5098F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.15F)).mirror(false)
				.texOffs(30, 122).mirror().addBox(-0.5297F, -0.0656F, -0.5098F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F)).mirror(false), PartPose.offsetAndRotation(-0.4517F, -1.2761F, -3.6668F, -2.94F, -0.1391F, 0.0227F));

		PartDefinition cube_r287 = rightFace.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(125, 3).mirror().addBox(-0.4007F, 8.573F, 0.0032F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.002F)).mirror(false), PartPose.offsetAndRotation(-0.3964F, 0.6731F, -4.3294F, -1.7911F, -0.173F, 0.0221F));

		PartDefinition cube_r288 = rightFace.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(124, 123).mirror().addBox(-0.4007F, 7.7274F, -0.7566F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.3964F, 0.6731F, -4.3294F, -1.7038F, -0.173F, 0.0221F));

		PartDefinition cube_r289 = rightFace.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(106, 105).mirror().addBox(-0.4007F, 6.8906F, -0.7329F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(-0.3964F, 0.6731F, -4.3294F, -1.8347F, -0.173F, 0.0221F));

		PartDefinition cube_r290 = rightFace.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(35, 120).mirror().addBox(-0.4007F, -0.5577F, -0.4139F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(120, 30).mirror().addBox(-0.4007F, -0.5577F, 0.3862F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(120, 20).mirror().addBox(-0.4007F, -0.5577F, 1.1861F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(120, 16).mirror().addBox(-0.4007F, -0.6578F, 1.9862F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(15, 120).mirror().addBox(-0.4007F, -0.7078F, 2.7861F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.3964F, 0.6731F, -4.3294F, 3.1395F, -0.173F, 0.0221F));

		PartDefinition cube_r291 = rightFace.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(120, 4).mirror().addBox(-0.4007F, -0.9953F, 3.5991F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(0, 120).mirror().addBox(-0.4007F, -1.0953F, 4.3991F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(10, 119).mirror().addBox(-0.4007F, -1.1953F, 5.1991F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(26, 125).mirror().addBox(-0.4007F, -0.3953F, 9.1991F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(86, 118).mirror().addBox(-0.4007F, -0.6953F, 8.3991F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(118, 76).mirror().addBox(-0.4007F, -0.6953F, 6.7991F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(118, 67).mirror().addBox(-0.4007F, -0.9953F, 5.9991F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.3964F, 0.6731F, -4.3294F, 3.0522F, -0.173F, 0.0221F));

		PartDefinition cube_r292 = rightFace.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(118, 54).mirror().addBox(-0.4007F, -0.6617F, 5.9748F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.3964F, 0.6731F, -4.3294F, 2.965F, -0.173F, 0.0221F));

		PartDefinition cube_r293 = rightFace.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(7, 99).mirror().addBox(-0.4007F, -6.0097F, -0.1385F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(-0.3964F, 0.6731F, -4.3294F, 1.4814F, -0.173F, 0.0221F));

		PartDefinition cube_r294 = rightFace.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(125, 17).mirror().addBox(-0.4007F, -6.1712F, 3.5554F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(-0.3964F, 0.6731F, -4.3294F, 1.8043F, -0.173F, 0.0221F));

		PartDefinition cube_r295 = rightFace.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(125, 20).mirror().addBox(-0.4007F, 6.2779F, -5.6883F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(-0.3964F, 0.6731F, -4.3294F, -1.1628F, -0.173F, 0.0221F));

		PartDefinition cube_r296 = rightFace.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(125, 14).mirror().addBox(-0.4007F, -4.8202F, -6.9666F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(-0.3964F, 0.6731F, -4.3294F, 0.2771F, -0.173F, 0.0221F));

		PartDefinition cube_r297 = rightFace.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(31, 113).mirror().addBox(-0.4007F, -5.619F, 1.9899F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false)
				.texOffs(81, 112).mirror().addBox(-0.4007F, -5.619F, 2.9899F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(-0.3964F, 0.6731F, -4.3294F, 1.6996F, -0.173F, 0.0221F));

		PartDefinition cube_r298 = rightFace.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(115, 30).mirror().addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(0.0457F, -2.4878F, -5.8828F, 1.6036F, -0.173F, 0.0221F));

		PartDefinition cube_r299 = rightFace.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(65, 74).mirror().addBox(-0.4007F, -4.0121F, 0.0016F, 1.0F, 4.0F, 3.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.3964F, 0.6731F, -4.3294F, 1.5163F, -0.173F, 0.0221F));

		PartDefinition cube_r300 = rightFace.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(25, 87).mirror().addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(-0.3436F, 0.8447F, -3.9712F, 1.1248F, -0.1206F, 0.0219F));

		PartDefinition cube_r301 = rightFace.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(94, 98).mirror().addBox(-0.5F, 0.3F, -0.85F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.002F)).mirror(false), PartPose.offsetAndRotation(-0.8405F, 0.0268F, 0.2743F, -3.0204F, -0.1206F, 0.0219F));

		PartDefinition cube_r302 = rightFace.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(24, 98).mirror().addBox(-0.5F, -1.0F, -0.575F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(-0.8832F, -0.15F, 0.6583F, -2.7149F, -0.1206F, 0.0219F));

		PartDefinition cube_r303 = rightFace.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(118, 41).mirror().addBox(-0.5F, -1.5F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.8306F, 1.3924F, -0.0544F, -1.5805F, -0.1206F, 0.0219F));

		PartDefinition cube_r304 = rightFace.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(74, 80).mirror().addBox(-0.5F, -2.0F, -3.0F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(-0.5879F, 1.2912F, -2.037F, -1.6241F, -0.1206F, 0.0219F));

		PartDefinition cube_r305 = rightFace.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(23, 92).mirror().addBox(-0.5F, -2.4F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.4693F, 0.4832F, -2.8696F, -0.2278F, -0.1206F, 0.0219F));

		PartDefinition cube_r306 = rightFace.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(43, 82).mirror().addBox(-0.5F, -1.0F, -0.5F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-0.6988F, -1.6153F, -0.8678F, -0.0958F, -0.1221F, -0.0055F));

		PartDefinition cube_r307 = rightFace.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(62, 82).mirror().addBox(-0.475F, -1.35F, -0.3F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-0.4878F, -1.6574F, -2.5901F, -0.2267F, -0.1221F, -0.0055F));

		PartDefinition cube_r308 = rightFace.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(65, 128).mirror().addBox(-0.1228F, -6.8176F, -7.5491F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.3964F, 0.6731F, -4.3294F, 0.5411F, -0.1265F, 0.0F));

		PartDefinition cube_r309 = rightFace.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(128, 86).mirror().addBox(-0.1228F, -7.3943F, 5.3307F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.3964F, 0.6731F, -4.3294F, 2.042F, -0.1265F, 0.0F));

		PartDefinition cube_r310 = rightFace.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(84, 128).mirror().addBox(-0.1228F, 4.2894F, -9.0117F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.3964F, 0.6731F, -4.3294F, -0.6632F, -0.1265F, 0.0F));

		PartDefinition cube_r311 = rightFace.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(118, 90).mirror().addBox(-0.5F, -1.8F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.251F, 1.7611F, 1.6838F, 1.1248F, -0.1206F, 0.0219F));

		PartDefinition cube_r312 = rightFace.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(71, 126).mirror().addBox(-0.5F, -0.75F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.0796F, -1.6926F, 0.8951F, 1.0812F, -0.1206F, 0.0219F));

		PartDefinition cube_r313 = rightFace.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(118, 86).mirror().addBox(-0.5F, -0.7F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.217F, 0.4585F, 1.6392F, 0.6012F, -0.1206F, 0.0219F));

		PartDefinition cube_r314 = rightFace.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(0, 92).mirror().addBox(-0.5F, 0.0F, -2.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4295F, -3.0179F, -2.5645F, -0.0097F, -0.1206F, 0.0219F));

		PartDefinition upperarm2 = chest.addOrReplaceChild("upperarm2", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0638F, 7.2697F, -5.2509F, 0.1504F, 0.243F, -0.0479F));

		PartDefinition cube_r315 = upperarm2.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(46, 119).addBox(-0.5F, -1.4F, -1.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.2251F, 3.7422F, 4.0342F, 0.5598F, -0.0014F, -0.0106F));

		PartDefinition cube_r316 = upperarm2.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(94, 115).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2F, 0.9778F, 1.1004F, 0.6907F, -0.0014F, -0.0106F));

		PartDefinition cube_r317 = upperarm2.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(112, 120).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.2F, -0.5388F, -0.37F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r318 = upperarm2.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(91, 120).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.2F, 0.0408F, -0.5253F, -1.8326F, 0.0F, 0.0F));

		PartDefinition cube_r319 = upperarm2.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(120, 83).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.2F, 0.6203F, -0.37F, -2.8798F, 0.0F, 0.0F));

		PartDefinition cube_r320 = upperarm2.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(120, 80).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.2F, 1.1399F, -0.07F, 2.0944F, 0.0F, 0.0F));

		PartDefinition cube_r321 = upperarm2.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(116, 50).addBox(-0.5F, -1.3F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.2F, 1.2837F, 1.061F, 1.1781F, 0.0F, 0.0F));

		PartDefinition cube_r322 = upperarm2.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(115, 4).addBox(-0.5F, -1.7F, -0.6F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.193F))
				.texOffs(113, 42).addBox(-0.5F, -2.0F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2F, 0.9149F, 0.6686F, 0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r323 = upperarm2.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(94, 30).addBox(-0.5F, -1.2F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.2F, 0.9149F, 0.6686F, 0.5672F, 0.0F, 0.0F));

		PartDefinition lowerarm2 = upperarm2.addOrReplaceChild("lowerarm2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0585F, 4.7259F, 3.8764F, -1.1681F, 0.1456F, 0.013F));

		PartDefinition cube_r324 = lowerarm2.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(39, 127).addBox(-0.5F, -1.4F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(127, 33).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.1F, 0.902F, 0.9F, -0.192F, 0.0F, 0.0F));

		PartDefinition cube_r325 = lowerarm2.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(127, 114).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F))
				.texOffs(127, 70).addBox(-0.5F, -0.8F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(50, 127).addBox(-0.5F, -0.6F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.1F, 0.5017F, 0.2771F, 0.3752F, 0.0F, 0.0F));

		PartDefinition cube_r326 = lowerarm2.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(107, 118).addBox(-0.5F, -1.9F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.1F, 2.2944F, -0.1542F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r327 = lowerarm2.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(70, 115).addBox(-0.5F, -2.8F, -0.1F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.1F, 3.2668F, -0.3877F, -0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r328 = lowerarm2.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(45, 110).addBox(-0.5F, 1.2F, 0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(43, 87).addBox(-0.5F, -1.9F, -0.4F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.1F, 1.8005F, -0.7998F, -0.1309F, 0.0F, 0.0F));

		PartDefinition hand4 = lowerarm2.addOrReplaceChild("hand4", CubeListBuilder.create().texOffs(94, 92).addBox(-0.8736F, -0.2769F, -1.1549F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.012F)), PartPose.offsetAndRotation(0.4932F, 7.4756F, -0.6387F, -0.1909F, -0.0699F, 0.2937F));

		PartDefinition upperarm3 = chest.addOrReplaceChild("upperarm3", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.8638F, 7.2697F, -5.2509F, 0.7613F, -0.243F, 0.0479F));

		PartDefinition cube_r329 = upperarm3.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(58, 119).addBox(-0.5F, -1.4F, -1.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.2251F, 3.7422F, 4.0342F, 0.5598F, 0.0014F, 0.0106F));

		PartDefinition cube_r330 = upperarm3.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(5, 116).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.2F, 0.9778F, 1.1004F, 0.6907F, 0.0014F, 0.0106F));

		PartDefinition cube_r331 = upperarm3.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(40, 121).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.2F, -0.5388F, -0.37F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r332 = upperarm3.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(25, 121).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.2F, 0.0408F, -0.5253F, -1.8326F, 0.0F, 0.0F));

		PartDefinition cube_r333 = upperarm3.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(20, 121).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.2F, 0.6203F, -0.37F, -2.8798F, 0.0F, 0.0F));

		PartDefinition cube_r334 = upperarm3.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(5, 121).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.2F, 1.1399F, -0.07F, 2.0944F, 0.0F, 0.0F));

		PartDefinition cube_r335 = upperarm3.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(112, 116).addBox(-0.5F, -1.3F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.2F, 1.2837F, 1.061F, 1.1781F, 0.0F, 0.0F));

		PartDefinition cube_r336 = upperarm3.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(116, 46).addBox(-0.5F, -1.7F, -0.6F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.193F))
				.texOffs(115, 63).addBox(-0.5F, -2.0F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.2F, 0.9149F, 0.6686F, 0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r337 = upperarm3.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(115, 22).addBox(-0.5F, -1.2F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.2F, 0.9149F, 0.6686F, 0.5672F, 0.0F, 0.0F));

		PartDefinition lowerarm3 = upperarm3.addOrReplaceChild("lowerarm3", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0585F, 4.7259F, 3.8764F, -0.5093F, -0.238F, -0.2626F));

		PartDefinition cube_r338 = lowerarm3.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(128, 53).addBox(-0.5F, -1.4F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(128, 40).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.1F, 0.902F, 0.9F, -0.192F, 0.0F, 0.0F));

		PartDefinition cube_r339 = lowerarm3.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(26, 128).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F))
				.texOffs(127, 120).addBox(-0.5F, -0.8F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(127, 117).addBox(-0.5F, -0.6F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-0.1F, 0.5017F, 0.2771F, 0.3752F, 0.0F, 0.0F));

		PartDefinition cube_r340 = lowerarm3.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(119, 8).addBox(-0.5F, -1.9F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.1F, 2.2944F, -0.1542F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r341 = lowerarm3.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(115, 81).addBox(-0.5F, -2.8F, -0.1F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(-0.1F, 3.2668F, -0.3877F, -0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r342 = lowerarm3.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(26, 111).addBox(-0.5F, 1.2F, 0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(18, 88).addBox(-0.5F, -1.9F, -0.4F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.1F, 1.8005F, -0.7998F, -0.1309F, 0.0F, 0.0F));

		PartDefinition hand2 = lowerarm3.addOrReplaceChild("hand2", CubeListBuilder.create().texOffs(77, 95).addBox(-0.1264F, -0.2769F, -1.1549F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.012F)), PartPose.offsetAndRotation(-0.4932F, 7.4756F, -0.6387F, -0.2781F, 0.0699F, -0.2937F));

		PartDefinition bone = chest.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(3.7073F, 3.9758F, -2.7646F, 0.0F, -0.1309F, 0.0F));

		PartDefinition cube_r343 = bone.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(65, 112).addBox(0.0F, -1.7F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.8618F, 0.5486F, -2.8299F, 2.8434F, 0.2318F, -0.0933F));

		PartDefinition cube_r344 = bone.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(60, 112).addBox(0.0F, -1.5F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.206F))
				.texOffs(50, 112).addBox(0.0F, -1.5F, -0.6F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.8618F, 0.5486F, -2.8299F, 2.538F, 0.2318F, -0.0933F));

		PartDefinition cube_r345 = bone.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(60, 96).addBox(-0.5F, 0.0F, -0.8F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.0629F, -0.9959F, -1.0271F, 2.0319F, 0.2318F, -0.0933F));

		PartDefinition cube_r346 = bone.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(41, 116).addBox(-0.5F, -1.6F, -0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.0753F, 0.0701F, -1.4999F, 2.1715F, 0.2318F, -0.0933F));

		PartDefinition cube_r347 = bone.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(113, 111).addBox(-0.5F, -0.2F, -1.35F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(19, 105).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.3564F, -0.6877F, -2.3869F, 2.4333F, 0.2318F, -0.0933F));

		PartDefinition cube_r348 = bone.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(0, 115).addBox(-0.5F, -0.2F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(122, 114).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.7579F, -2.3085F, 2.9529F, -1.6682F, 0.2318F, -0.0933F));

		PartDefinition cube_r349 = bone.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(106, 101).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.6548F, -2.8579F, 2.7349F, -2.7591F, 0.2318F, -0.0933F));

		PartDefinition cube_r350 = bone.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(117, 116).addBox(-0.5F, -1.8F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.5188F, -3.2756F, 2.3262F, 2.346F, 0.2318F, -0.0933F));

		PartDefinition cube_r351 = bone.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(106, 97).addBox(-0.5F, -0.2F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.3747F, -3.6128F, 1.8513F, 0.9497F, 0.2318F, -0.0933F));

		PartDefinition cube_r352 = bone.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(81, 117).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.2273F, -3.8827F, 1.3361F, -0.4901F, 0.2318F, -0.0933F));

		PartDefinition cube_r353 = bone.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(106, 93).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0801F, -4.0308F, 0.7736F, -1.8428F, 0.2318F, -0.0933F));

		PartDefinition cube_r354 = bone.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(50, 124).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(-0.0599F, -4.0501F, 0.1905F, 3.0878F, 0.2318F, -0.0933F));

		PartDefinition cube_r355 = bone.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(101, 35).addBox(-0.5F, -1.4F, -1.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.0183F, -3.5015F, 0.3042F, 2.5642F, 0.2318F, -0.0933F));

		PartDefinition cube_r356 = bone.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(44, 76).addBox(-0.9335F, -0.3084F, -0.3303F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.404F)), PartPose.offsetAndRotation(-1.0795F, 2.9208F, -2.3318F, 0.1948F, 0.4195F, 0.4942F));

		PartDefinition cube_r357 = bone.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(85, 29).addBox(-0.9335F, -0.9613F, -1.5248F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.398F)), PartPose.offsetAndRotation(-1.0795F, 2.9208F, -2.3318F, 1.3031F, 0.4195F, 0.4942F));

		PartDefinition cube_r358 = bone.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(78, 0).addBox(-0.9335F, -2.5237F, -1.6547F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.404F)), PartPose.offsetAndRotation(-1.0795F, 2.9208F, -2.3318F, 0.7795F, 0.4195F, 0.4942F));

		PartDefinition cube_r359 = bone.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(22, 74).addBox(-0.9335F, -1.0726F, -2.6079F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(-1.0795F, 2.9208F, -2.3318F, -0.5731F, 0.4195F, 0.4942F));

		PartDefinition cube_r360 = bone.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(33, 76).addBox(-0.9335F, -1.0843F, -0.7784F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.397F)), PartPose.offsetAndRotation(-1.0795F, 2.9208F, -2.3318F, -0.2153F, 0.4195F, 0.4942F));

		PartDefinition bone3 = chest.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.5073F, 3.9758F, -2.7646F, 0.0F, 0.1309F, 0.0F));

		PartDefinition cube_r361 = bone3.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(65, 112).mirror().addBox(-1.0F, -1.7F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.8618F, 0.5486F, -2.8299F, 2.8434F, -0.2318F, 0.0933F));

		PartDefinition cube_r362 = bone3.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(60, 112).mirror().addBox(-1.0F, -1.5F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false)
				.texOffs(50, 112).mirror().addBox(-1.0F, -1.5F, -0.6F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(0.8618F, 0.5486F, -2.8299F, 2.538F, -0.2318F, 0.0933F));

		PartDefinition cube_r363 = bone3.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(60, 96).mirror().addBox(-0.5F, 0.0F, -0.8F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(0.0629F, -0.9959F, -1.0271F, 2.0319F, -0.2318F, 0.0933F));

		PartDefinition cube_r364 = bone3.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(41, 116).mirror().addBox(-0.5F, -1.6F, -0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.0753F, 0.0701F, -1.4999F, 2.1715F, -0.2318F, 0.0933F));

		PartDefinition cube_r365 = bone3.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(113, 111).mirror().addBox(-0.5F, -0.2F, -1.35F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(19, 105).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.3564F, -0.6877F, -2.3869F, 2.4333F, -0.2318F, 0.0933F));

		PartDefinition cube_r366 = bone3.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(0, 115).mirror().addBox(-0.5F, -0.2F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(122, 114).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.7579F, -2.3085F, 2.9529F, -1.6682F, -0.2318F, 0.0933F));

		PartDefinition cube_r367 = bone3.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(106, 101).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.6548F, -2.8579F, 2.7349F, -2.7591F, -0.2318F, 0.0933F));

		PartDefinition cube_r368 = bone3.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(117, 116).mirror().addBox(-0.5F, -1.8F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.5188F, -3.2756F, 2.3262F, 2.346F, -0.2318F, 0.0933F));

		PartDefinition cube_r369 = bone3.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(106, 97).mirror().addBox(-0.5F, -0.2F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.3747F, -3.6128F, 1.8513F, 0.9497F, -0.2318F, 0.0933F));

		PartDefinition cube_r370 = bone3.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(81, 117).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.2273F, -3.8827F, 1.3361F, -0.4901F, -0.2318F, 0.0933F));

		PartDefinition cube_r371 = bone3.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(106, 93).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.0801F, -4.0308F, 0.7736F, -1.8428F, -0.2318F, 0.0933F));

		PartDefinition cube_r372 = bone3.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(50, 124).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(0.0599F, -4.0501F, 0.1905F, 3.0878F, -0.2318F, 0.0933F));

		PartDefinition cube_r373 = bone3.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(101, 35).mirror().addBox(-0.5F, -1.4F, -1.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.0183F, -3.5015F, 0.3042F, 2.5642F, -0.2318F, 0.0933F));

		PartDefinition cube_r374 = bone3.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(44, 76).mirror().addBox(-1.0665F, -0.3084F, -0.3303F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.404F)).mirror(false), PartPose.offsetAndRotation(1.0795F, 2.9208F, -2.3318F, 0.1948F, -0.4195F, -0.4942F));

		PartDefinition cube_r375 = bone3.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(85, 29).mirror().addBox(-1.0665F, -0.9613F, -1.5248F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.398F)).mirror(false), PartPose.offsetAndRotation(1.0795F, 2.9208F, -2.3318F, 1.3031F, -0.4195F, -0.4942F));

		PartDefinition cube_r376 = bone3.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(78, 0).mirror().addBox(-1.0665F, -2.5237F, -1.6547F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.404F)).mirror(false), PartPose.offsetAndRotation(1.0795F, 2.9208F, -2.3318F, 0.7795F, -0.4195F, -0.4942F));

		PartDefinition cube_r377 = bone3.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(22, 74).mirror().addBox(-1.0665F, -1.0726F, -2.6079F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.4F)).mirror(false), PartPose.offsetAndRotation(1.0795F, 2.9208F, -2.3318F, -0.5731F, -0.4195F, -0.4942F));

		PartDefinition cube_r378 = bone3.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(33, 76).mirror().addBox(-1.0665F, -1.0843F, -0.7784F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.397F)).mirror(false), PartPose.offsetAndRotation(1.0795F, 2.9208F, -2.3318F, -0.2153F, -0.4195F, -0.4942F));

		PartDefinition tail1 = basin.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(0, 25).addBox(0.2F, -0.9521F, -0.0585F, 1.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.1873F, 6.0008F, -0.1155F, 0.0818F, -0.0532F));

		PartDefinition cube_r379 = tail1.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(46, 0).mirror().addBox(-1.8F, 0.0F, 0.1F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.2F, 0.0479F, 0.8415F, 0.0F, 0.0349F, 0.0F));

		PartDefinition cube_r380 = tail1.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(46, 0).addBox(-0.2F, 0.0F, 0.1F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2F, 0.0479F, 0.8415F, 0.0F, -0.0349F, 0.0F));

		PartDefinition cube_r381 = tail1.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(115, 123).addBox(0.6F, -2.5802F, 11.1124F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(112, 123).addBox(0.6F, -2.426F, 9.1084F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(74, 121).addBox(0.6F, -2.1718F, 7.1043F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(123, 100).addBox(0.6F, -2.0161F, 5.0827F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -1.8669F, -4.0595F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r382 = tail1.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(78, 111).addBox(0.6F, 0.2736F, -0.7126F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.7516F, 7.6426F, 0.6545F, 0.0F, 0.0F));

		PartDefinition cube_r383 = tail1.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(99, 115).addBox(0.6F, 1.0736F, -0.7126F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 1.2686F, 2.286F, 0.9163F, 0.0F, 0.0F));

		PartDefinition cube_r384 = tail1.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(91, 113).addBox(0.6F, 0.7736F, -0.7126F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.7398F, 4.6694F, 0.829F, 0.0F, 0.0F));

		PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(0, 36).addBox(0.2F, -0.9101F, -0.116F, 1.0F, 2.0F, 8.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, -0.0351F, 7.8889F, -0.0304F, 0.0872F, -0.0026F));

		PartDefinition cube_r385 = tail2.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(0, 47).mirror().addBox(-1.4F, 0.0F, 0.0F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.2F, 0.0899F, 0.884F, 0.0F, 0.0698F, 0.0F));

		PartDefinition cube_r386 = tail2.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(0, 47).addBox(-0.6F, 0.0F, 0.0F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2F, 0.0899F, 0.884F, 0.0F, -0.0698F, 0.0F));

		PartDefinition cube_r387 = tail2.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(36, 127).addBox(0.6F, -2.4473F, -0.6802F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -0.7248F, 7.5822F, -0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r388 = tail2.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(121, 123).addBox(0.6F, -2.2623F, -0.9033F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -0.9248F, 5.8822F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r389 = tail2.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(81, 126).addBox(0.6F, -3.3479F, 23.0671F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(118, 123).addBox(0.6F, -3.2648F, 21.0708F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -1.8248F, -20.1178F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r390 = tail2.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(22, 115).addBox(0.0F, 0.4F, -0.6F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.7064F, 5.1981F, 0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r391 = tail2.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(65, 117).addBox(0.0F, 0.6778F, -0.105F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 1.1427F, 2.1061F, 0.6807F, 0.0F, 0.0F));

		PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(19, 42).addBox(0.2F, -0.5203F, -0.2717F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2772F, 8.004F, -0.0379F, 0.1308F, -0.0049F));

		PartDefinition cube_r392 = tail3.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(80, 86).addBox(0.6F, -1.325F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -1.0203F, 7.2283F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r393 = tail3.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(100, 128).addBox(0.6F, -1.375F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -1.0203F, 5.2283F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r394 = tail3.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(3, 124).addBox(0.6F, -1.5F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -1.0203F, 3.2283F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r395 = tail3.addOrReplaceChild("cube_r395", CubeListBuilder.create().texOffs(0, 124).addBox(0.6F, -2.5F, 0.0F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -0.3203F, 0.7283F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r396 = tail3.addOrReplaceChild("cube_r396", CubeListBuilder.create().texOffs(81, 121).addBox(0.0F, 0.6F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.2931F, 7.7628F, 0.8727F, 0.0F, 0.0F));

		PartDefinition cube_r397 = tail3.addOrReplaceChild("cube_r397", CubeListBuilder.create().texOffs(75, 115).addBox(0.0F, 0.7F, -0.5F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.1274F, 4.5584F, 0.8727F, 0.0F, 0.0F));

		PartDefinition cube_r398 = tail3.addOrReplaceChild("cube_r398", CubeListBuilder.create().texOffs(62, 76).addBox(0.0F, -1.5F, -0.5F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 1.62F, 3.346F, 0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r399 = tail3.addOrReplaceChild("cube_r399", CubeListBuilder.create().texOffs(78, 118).addBox(0.0F, 3.0F, 3.4F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 1.62F, -4.9979F, 0.7854F, 0.0F, 0.0F));

		PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create().texOffs(0, 55).addBox(0.2F, -0.4332F, 0.0393F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0F, -0.067F, 7.6106F, 0.0562F, 0.0871F, 0.0049F));

		PartDefinition cube_r400 = tail4.addOrReplaceChild("cube_r400", CubeListBuilder.create().texOffs(128, 89).addBox(0.6F, -1.6F, 4.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(86, 55).addBox(0.6F, -1.7F, 2.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -0.3332F, 1.0393F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r401 = tail4.addOrReplaceChild("cube_r401", CubeListBuilder.create().texOffs(85, 11).addBox(0.6F, -1.9F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -0.3332F, 1.0393F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r402 = tail4.addOrReplaceChild("cube_r402", CubeListBuilder.create().texOffs(109, 122).addBox(0.0F, 2.4F, 1.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.36F, 0.1522F, 0.8727F, 0.0F, 0.0F));

		PartDefinition tail = tail4.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(68, 44).addBox(-0.5F, -0.9008F, 0.0049F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.7F, 0.4676F, 6.0344F, 0.0704F, 0.1306F, 0.0092F));

		PartDefinition cube_r403 = tail.addOrReplaceChild("cube_r403", CubeListBuilder.create().texOffs(74, 97).addBox(0.0F, 7.5F, 5.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(14, 93).addBox(0.0F, 5.6F, 3.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1076F, -5.8822F, 0.8727F, 0.0F, 0.0F));

		PartDefinition cube_r404 = tail.addOrReplaceChild("cube_r404", CubeListBuilder.create().texOffs(52, 82).addBox(0.6F, -1.1F, 8.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(48, 87).addBox(0.6F, -1.3F, 6.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6F, -0.8008F, -4.9951F, -0.0436F, 0.0F, 0.0F));

		PartDefinition tail5 = tail.addOrReplaceChild("tail5", CubeListBuilder.create().texOffs(28, 60).addBox(0.2F, -0.4332F, 0.0393F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(-0.6881F, -0.508F, 4.7875F, -0.0433F, -0.1597F, -0.0106F));

		PartDefinition cube_r405 = tail5.addOrReplaceChild("cube_r405", CubeListBuilder.create().texOffs(82, 6).addBox(0.6F, -0.525F, -0.1F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -0.2332F, 0.1393F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r406 = tail5.addOrReplaceChild("cube_r406", CubeListBuilder.create().texOffs(109, 127).addBox(0.0F, 11.7F, 9.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(103, 128).addBox(0.0F, 9.6F, 7.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.397F, -10.7437F, 0.8727F, 0.0F, 0.0F));

		PartDefinition tail10 = tail5.addOrReplaceChild("tail10", CubeListBuilder.create().texOffs(41, 60).addBox(0.1F, -1.0F, 0.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.1163F, 0.5744F, 4.9156F, 0.0616F, -0.1307F, -0.008F));

		PartDefinition cube_r407 = tail10.addOrReplaceChild("cube_r407", CubeListBuilder.create().texOffs(94, 128).addBox(0.0F, 13.9F, 11.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, -0.1699F, -15.783F, 0.8727F, 0.0F, 0.0F));

		PartDefinition tail6 = tail10.addOrReplaceChild("tail6", CubeListBuilder.create().texOffs(61, 10).addBox(0.2F, -0.4332F, 0.0393F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(-0.0869F, -0.5331F, 4.7836F, 0.1395F, -0.0864F, -0.0121F));

		PartDefinition cube_r408 = tail6.addOrReplaceChild("cube_r408", CubeListBuilder.create().texOffs(77, 91).addBox(0.0F, 18.4F, 15.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(97, 128).addBox(0.0F, 16.1F, 13.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.384F, -20.7146F, 0.8727F, 0.0F, 0.0F));

		PartDefinition tail7 = tail6.addOrReplaceChild("tail7", CubeListBuilder.create().texOffs(61, 23).addBox(0.2F, -1.0331F, 0.0393F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0131F, 0.6069F, 4.9011F, 0.0704F, -0.1306F, -0.0092F));

		PartDefinition tail8 = tail7.addOrReplaceChild("tail8", CubeListBuilder.create().texOffs(61, 30).addBox(0.2F, -0.0331F, 0.0393F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0541F, -1.0043F, 4.756F, -0.0179F, -0.2181F, 0.0039F));

		PartDefinition tail9 = tail8.addOrReplaceChild("tail9", CubeListBuilder.create().texOffs(15, 60).addBox(0.2F, -0.0331F, 0.0393F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0391F, -0.0155F, 4.779F, -0.0709F, -0.1741F, 0.0123F));

		PartDefinition tail11 = tail9.addOrReplaceChild("tail11", CubeListBuilder.create().texOffs(61, 37).addBox(0.2F, -0.0331F, 0.0393F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0229F, -0.0121F, 4.8269F, -0.0704F, -0.1306F, 0.0092F));

		PartDefinition tail12 = tail11.addOrReplaceChild("tail12", CubeListBuilder.create().texOffs(0, 63).addBox(0.2F, -0.0331F, 0.0393F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0196F, -0.0104F, 4.8516F, -0.0704F, -0.1306F, 0.0092F));

		PartDefinition tail13 = tail12.addOrReplaceChild("tail13", CubeListBuilder.create().texOffs(65, 0).addBox(0.2F, -0.0331F, 0.0393F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0228F, -0.0226F, 4.828F, -0.132F, -0.1298F, 0.0172F));

		PartDefinition tail14 = tail13.addOrReplaceChild("tail14", CubeListBuilder.create().texOffs(54, 65).addBox(0.2F, -0.0331F, 0.0393F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0487F, -0.0325F, 4.7828F, -0.1519F, -0.2157F, 0.0328F));

		PartDefinition tail15 = tail14.addOrReplaceChild("tail15", CubeListBuilder.create().texOffs(13, 67).addBox(0.2F, -0.0331F, 0.0393F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0541F, -0.0255F, 4.7573F, -0.1072F, -0.217F, 0.0232F));

		PartDefinition tail16 = tail15.addOrReplaceChild("tail16", CubeListBuilder.create().texOffs(74, 23).addBox(0.2F, -0.0332F, 0.0393F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0541F, -0.0319F, 4.758F, -0.134F, -0.2163F, 0.0289F));

		PartDefinition upperleg1 = basin.addOrReplaceChild("upperleg1", CubeListBuilder.create().texOffs(94, 5).addBox(-1.0F, 7.2584F, -1.9612F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(3.4F, 2.7538F, 0.5144F, -1.0943F, -0.0603F, 0.1163F));

		PartDefinition cube_r409 = upperleg1.addOrReplaceChild("cube_r409", CubeListBuilder.create().texOffs(74, 37).addBox(-1.0F, -2.6F, -2.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.2391F, 0.1485F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r410 = upperleg1.addOrReplaceChild("cube_r410", CubeListBuilder.create().texOffs(38, 103).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.0F, 2.0253F, 1.0413F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r411 = upperleg1.addOrReplaceChild("cube_r411", CubeListBuilder.create().texOffs(105, 14).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 3.8731F, 0.2759F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r412 = upperleg1.addOrReplaceChild("cube_r412", CubeListBuilder.create().texOffs(98, 11).addBox(-1.0F, -0.1654F, -0.9439F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 3.9776F, 0.1361F, -0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r413 = upperleg1.addOrReplaceChild("cube_r413", CubeListBuilder.create().texOffs(0, 98).addBox(-1.0F, -0.317F, -1.4396F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 3.9776F, 0.1361F, -0.2269F, 0.0F, 0.0F));

		PartDefinition cube_r414 = upperleg1.addOrReplaceChild("cube_r414", CubeListBuilder.create().texOffs(0, 111).addBox(-1.0F, -0.989F, 0.5684F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.0F, 7.0776F, -2.4639F, -0.1396F, 0.0F, 0.0F));

		PartDefinition cube_r415 = upperleg1.addOrReplaceChild("cube_r415", CubeListBuilder.create().texOffs(0, 103).addBox(-1.0F, 3.1208F, -0.0743F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.0F, 7.0776F, -2.4639F, 0.192F, 0.0F, 0.0F));

		PartDefinition cube_r416 = upperleg1.addOrReplaceChild("cube_r416", CubeListBuilder.create().texOffs(60, 92).addBox(-1.0F, 4.3107F, -0.6604F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.005F))
				.texOffs(105, 10).addBox(-1.0F, 2.9107F, 0.0396F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.0776F, -2.4639F, 0.096F, 0.0F, 0.0F));

		PartDefinition cube_r417 = upperleg1.addOrReplaceChild("cube_r417", CubeListBuilder.create().texOffs(102, 47).addBox(-1.0F, 2.9343F, -0.4009F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 7.0776F, -2.4639F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r418 = upperleg1.addOrReplaceChild("cube_r418", CubeListBuilder.create().texOffs(67, 97).addBox(-1.0F, -0.0368F, -0.0074F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.0776F, -2.4639F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r419 = upperleg1.addOrReplaceChild("cube_r419", CubeListBuilder.create().texOffs(104, 55).addBox(-1.0F, -0.2884F, -0.0308F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.0F, 5.3776F, -2.0639F, -0.2269F, 0.0F, 0.0F));

		PartDefinition cube_r420 = upperleg1.addOrReplaceChild("cube_r420", CubeListBuilder.create().texOffs(30, 92).addBox(-1.0F, -2.017F, -1.6896F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.9776F, 0.1361F, -0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r421 = upperleg1.addOrReplaceChild("cube_r421", CubeListBuilder.create().texOffs(97, 55).addBox(-1.0F, 0.0305F, -1.7914F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.0F, 0.7434F, 1.2137F, -0.2531F, 0.0F, 0.0F));

		PartDefinition lowerleg1 = upperleg1.addOrReplaceChild("lowerleg1", CubeListBuilder.create().texOffs(61, 44).addBox(-1.5F, 2.8328F, -0.031F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.1F))
				.texOffs(85, 69).addBox(-1.5F, 0.8328F, -0.331F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.105F))
				.texOffs(93, 47).addBox(-1.5F, -0.1672F, -0.331F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.087F))
				.texOffs(94, 24).addBox(0.9F, -0.1672F, -0.356F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.1F, 13.23F, -1.5488F, 1.1868F, 0.0F, 0.0F));

		PartDefinition cube_r422 = lowerleg1.addOrReplaceChild("cube_r422", CubeListBuilder.create().texOffs(113, 96).addBox(-0.5F, -1.4F, -0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(113, 86).addBox(-0.5F, -1.4F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(1.4F, 3.759F, 0.2529F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r423 = lowerleg1.addOrReplaceChild("cube_r423", CubeListBuilder.create().texOffs(42, 96).addBox(-0.5F, -0.2F, -0.95F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.4F, 7.5594F, 1.2434F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r424 = lowerleg1.addOrReplaceChild("cube_r424", CubeListBuilder.create().texOffs(84, 95).addBox(-0.5F, -0.2F, -0.775F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.4F, 7.5594F, 1.2434F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r425 = lowerleg1.addOrReplaceChild("cube_r425", CubeListBuilder.create().texOffs(113, 91).addBox(-0.5F, -0.2F, -0.775F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(1.4F, 4.9714F, 0.9942F, 0.096F, 0.0F, 0.0F));

		PartDefinition cube_r426 = lowerleg1.addOrReplaceChild("cube_r426", CubeListBuilder.create().texOffs(113, 67).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(1.4F, 5.1708F, 0.0142F, 0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r427 = lowerleg1.addOrReplaceChild("cube_r427", CubeListBuilder.create().texOffs(59, 102).addBox(-0.5F, -5.5F, -0.9F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.4F, 7.3328F, 0.944F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r428 = lowerleg1.addOrReplaceChild("cube_r428", CubeListBuilder.create().texOffs(96, 75).addBox(-1.0F, -1.5F, -0.325F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.109F)), PartPose.offsetAndRotation(-0.5F, 2.0199F, 0.651F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r429 = lowerleg1.addOrReplaceChild("cube_r429", CubeListBuilder.create().texOffs(78, 65).addBox(1.9F, 0.0F, 0.4F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.096F))
				.texOffs(11, 80).addBox(1.9F, 0.0F, 0.1F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-3.4F, 6.0328F, -0.431F, 0.0524F, 0.0F, 0.0F));

		PartDefinition feet1 = lowerleg1.addOrReplaceChild("feet1", CubeListBuilder.create().texOffs(39, 67).addBox(-2.0F, -0.9979F, 0.3761F, 4.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1F, 12.2904F, 1.2265F, -1.1435F, 0.0F, 0.0F));

		PartDefinition cube_r430 = feet1.addOrReplaceChild("cube_r430", CubeListBuilder.create().texOffs(50, 104).addBox(-1.0F, -1.0F, -1.3F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0979F, 0.8761F, 1.0472F, 0.0F, 0.0F));

		PartDefinition cube_r431 = feet1.addOrReplaceChild("cube_r431", CubeListBuilder.create().texOffs(48, 90).addBox(-1.0F, -2.5F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5021F, 0.4761F, 0.1309F, 0.0F, 0.0F));

		PartDefinition toes1 = feet1.addOrReplaceChild("toes1", CubeListBuilder.create().texOffs(40, 33).addBox(-2.0F, -1.0F, -6.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.0348F, 1.387F, 1.3546F, 0.0F, 0.0F));

		PartDefinition upperleg2 = basin.addOrReplaceChild("upperleg2", CubeListBuilder.create().texOffs(94, 18).addBox(-1.0F, 7.2584F, -1.9612F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-3.0F, 2.7538F, 0.5144F, 0.0001F, 0.0038F, 0.0435F));

		PartDefinition cube_r432 = upperleg2.addOrReplaceChild("cube_r432", CubeListBuilder.create().texOffs(74, 74).addBox(-1.0F, -2.6F, -2.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.2391F, 0.1485F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r433 = upperleg2.addOrReplaceChild("cube_r433", CubeListBuilder.create().texOffs(103, 74).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.0F, 2.0253F, 1.0413F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r434 = upperleg2.addOrReplaceChild("cube_r434", CubeListBuilder.create().texOffs(109, 46).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 3.8731F, 0.2759F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r435 = upperleg2.addOrReplaceChild("cube_r435", CubeListBuilder.create().texOffs(101, 18).addBox(-1.0F, -0.1654F, -0.9439F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 3.9776F, 0.1361F, -0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r436 = upperleg2.addOrReplaceChild("cube_r436", CubeListBuilder.create().texOffs(101, 5).addBox(-1.0F, -0.317F, -1.4396F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 3.9776F, 0.1361F, -0.2269F, 0.0F, 0.0F));

		PartDefinition cube_r437 = upperleg2.addOrReplaceChild("cube_r437", CubeListBuilder.create().texOffs(38, 111).addBox(-1.0F, -0.989F, 0.5684F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.0F, 7.0776F, -2.4639F, -0.1396F, 0.0F, 0.0F));

		PartDefinition cube_r438 = upperleg2.addOrReplaceChild("cube_r438", CubeListBuilder.create().texOffs(24, 103).addBox(-1.0F, 3.1208F, -0.0743F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.0F, 7.0776F, -2.4639F, 0.192F, 0.0F, 0.0F));

		PartDefinition cube_r439 = upperleg2.addOrReplaceChild("cube_r439", CubeListBuilder.create().texOffs(92, 86).addBox(-1.0F, 4.3107F, -0.6604F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.005F))
				.texOffs(31, 109).addBox(-1.0F, 2.9107F, 0.0396F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.0776F, -2.4639F, 0.096F, 0.0F, 0.0F));

		PartDefinition cube_r440 = upperleg2.addOrReplaceChild("cube_r440", CubeListBuilder.create().texOffs(102, 51).addBox(-1.0F, 2.9343F, -0.4009F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 7.0776F, -2.4639F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r441 = upperleg2.addOrReplaceChild("cube_r441", CubeListBuilder.create().texOffs(31, 100).addBox(-1.0F, -0.0368F, -0.0074F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.0776F, -2.4639F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r442 = upperleg2.addOrReplaceChild("cube_r442", CubeListBuilder.create().texOffs(108, 82).addBox(-1.0F, -0.2884F, -0.0308F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.0F, 5.3776F, -2.0639F, -0.2269F, 0.0F, 0.0F));

		PartDefinition cube_r443 = upperleg2.addOrReplaceChild("cube_r443", CubeListBuilder.create().texOffs(7, 93).addBox(-1.0F, -2.017F, -1.6896F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.9776F, 0.1361F, -0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r444 = upperleg2.addOrReplaceChild("cube_r444", CubeListBuilder.create().texOffs(100, 30).addBox(-1.0F, 0.0305F, -1.7914F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.0F, 0.7434F, 1.2137F, -0.2531F, 0.0F, 0.0F));

		PartDefinition lowerleg2 = upperleg2.addOrReplaceChild("lowerleg2", CubeListBuilder.create().texOffs(94, 64).addBox(-0.5F, 2.8328F, -0.031F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.1F))
				.texOffs(86, 48).addBox(-0.5F, 0.8328F, -0.331F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.105F))
				.texOffs(93, 51).addBox(-0.5F, -0.1672F, -0.331F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.087F))
				.texOffs(94, 36).addBox(-1.9F, -0.1672F, -0.356F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-0.1F, 13.23F, -1.5488F, 0.7906F, -0.0753F, 0.106F));

		PartDefinition cube_r445 = lowerleg2.addOrReplaceChild("cube_r445", CubeListBuilder.create().texOffs(113, 106).addBox(-0.5F, -1.4F, -0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(113, 101).addBox(-0.5F, -1.4F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(-1.4F, 3.759F, 0.2529F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r446 = lowerleg2.addOrReplaceChild("cube_r446", CubeListBuilder.create().texOffs(47, 97).addBox(-0.5F, -0.2F, -0.95F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.4F, 7.5594F, 1.2434F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r447 = lowerleg2.addOrReplaceChild("cube_r447", CubeListBuilder.create().texOffs(14, 97).addBox(-0.5F, -0.2F, -0.775F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.4F, 7.5594F, 1.2434F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r448 = lowerleg2.addOrReplaceChild("cube_r448", CubeListBuilder.create().texOffs(102, 113).addBox(-0.5F, -0.2F, -0.775F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-1.4F, 4.9714F, 0.9942F, 0.096F, 0.0F, 0.0F));

		PartDefinition cube_r449 = lowerleg2.addOrReplaceChild("cube_r449", CubeListBuilder.create().texOffs(113, 76).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(-1.4F, 5.1708F, 0.0142F, 0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r450 = lowerleg2.addOrReplaceChild("cube_r450", CubeListBuilder.create().texOffs(64, 102).addBox(-0.5F, -5.5F, -0.9F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.4F, 7.3328F, 0.944F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r451 = lowerleg2.addOrReplaceChild("cube_r451", CubeListBuilder.create().texOffs(99, 80).addBox(-1.0F, -1.5F, -0.325F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.109F)), PartPose.offsetAndRotation(0.5F, 2.0199F, 0.651F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r452 = lowerleg2.addOrReplaceChild("cube_r452", CubeListBuilder.create().texOffs(79, 51).addBox(-3.9F, 0.0F, 0.4F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.096F))
				.texOffs(18, 80).addBox(-3.9F, 0.0F, 0.1F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(3.4F, 6.0328F, -0.431F, 0.0524F, 0.0F, 0.0F));

		PartDefinition feet2 = lowerleg2.addOrReplaceChild("feet2", CubeListBuilder.create().texOffs(67, 65).addBox(-2.0F, -0.9979F, 0.3761F, 4.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 12.2904F, 1.2265F, -1.0564F, 0.005F, 0.0012F));

		PartDefinition cube_r453 = feet2.addOrReplaceChild("cube_r453", CubeListBuilder.create().texOffs(81, 108).addBox(-1.0F, -1.0F, -1.3F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0979F, 0.8761F, 1.0472F, 0.0F, 0.0F));

		PartDefinition cube_r454 = feet2.addOrReplaceChild("cube_r454", CubeListBuilder.create().texOffs(90, 55).addBox(-1.0F, -2.5F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5021F, 0.4761F, 0.1309F, 0.0F, 0.0F));

		PartDefinition toes2 = feet2.addOrReplaceChild("toes2", CubeListBuilder.create().texOffs(40, 41).addBox(-2.0F, -1.0F, -6.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.0348F, 1.387F, 0.2201F, 0.0F, 0.0F));

		PartDefinition bone2 = basin.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(2.4628F, 2.271F, 0.0452F, 0.0F, -0.0087F, 0.0524F));

		PartDefinition cube_r455 = bone2.addOrReplaceChild("cube_r455", CubeListBuilder.create().texOffs(19, 98).addBox(-0.5F, 0.0F, -0.9F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.2F, -1.703F, 3.884F, -1.5882F, 0.0F, 0.0F));

		PartDefinition cube_r456 = bone2.addOrReplaceChild("cube_r456", CubeListBuilder.create().texOffs(40, 124).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.1758F, -1.3691F, 4.2927F, 1.2737F, -0.0174F, -0.0061F));

		PartDefinition cube_r457 = bone2.addOrReplaceChild("cube_r457", CubeListBuilder.create().texOffs(87, 0).addBox(-0.5F, -0.3F, -1.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.2F, -2.2287F, 5.3838F, 0.1392F, -0.0174F, -0.0061F));

		PartDefinition cube_r458 = bone2.addOrReplaceChild("cube_r458", CubeListBuilder.create().texOffs(124, 37).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.2F, -2.8531F, 5.0518F, -0.2967F, 0.0F, 0.0F));

		PartDefinition cube_r459 = bone2.addOrReplaceChild("cube_r459", CubeListBuilder.create().texOffs(89, 11).addBox(-0.5F, -0.7F, -0.3F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.2F, -2.2477F, 2.329F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r460 = bone2.addOrReplaceChild("cube_r460", CubeListBuilder.create().texOffs(55, 112).addBox(-0.5F, 0.8587F, 1.7492F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.2F, -4.9508F, -0.7393F, -1.4137F, 0.0F, 0.0F));

		PartDefinition cube_r461 = bone2.addOrReplaceChild("cube_r461", CubeListBuilder.create().texOffs(118, 102).addBox(-0.5F, -1.7649F, 1.9719F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, -4.9508F, -0.7393F, -1.7628F, 0.0F, 0.0F));

		PartDefinition cube_r462 = bone2.addOrReplaceChild("cube_r462", CubeListBuilder.create().texOffs(35, 124).addBox(-0.5F, 0.0F, -1.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F))
				.texOffs(124, 11).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(-0.2F, -3.4936F, -1.1982F, 0.4538F, 0.0F, 0.0F));

		PartDefinition cube_r463 = bone2.addOrReplaceChild("cube_r463", CubeListBuilder.create().texOffs(106, 89).addBox(-0.5F, 0.025F, -2.75F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.2F, -2.7758F, 1.4607F, -0.2705F, 0.0F, 0.0F));

		PartDefinition cube_r464 = bone2.addOrReplaceChild("cube_r464", CubeListBuilder.create().texOffs(31, 105).addBox(-0.5F, -0.225F, -1.35F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.2F, -2.7758F, 1.4607F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r465 = bone2.addOrReplaceChild("cube_r465", CubeListBuilder.create().texOffs(0, 70).addBox(-0.5F, -1.7F, -1.4F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.6954F, 1.0656F, -0.6917F, -0.2356F, 0.0F, 0.1745F));

		PartDefinition cube_r466 = bone2.addOrReplaceChild("cube_r466", CubeListBuilder.create().texOffs(21, 127).addBox(-0.5F, -1.1F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(127, 0).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-1.5251F, 10.3714F, -10.0999F, -1.2711F, -0.0253F, -0.056F));

		PartDefinition cube_r467 = bone2.addOrReplaceChild("cube_r467", CubeListBuilder.create().texOffs(124, 126).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(-1.5072F, 10.4194F, -10.6977F, -1.4893F, -0.0253F, -0.056F));

		PartDefinition cube_r468 = bone2.addOrReplaceChild("cube_r468", CubeListBuilder.create().texOffs(88, 109).addBox(-0.5F, -0.8F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.5967F, 8.6115F, -11.1673F, -2.0914F, -0.0253F, -0.056F));

		PartDefinition cube_r469 = bone2.addOrReplaceChild("cube_r469", CubeListBuilder.create().texOffs(94, 125).addBox(-0.5F, -0.5F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.5783F, 9.0482F, -10.9247F, -1.7075F, -0.0253F, -0.056F));

		PartDefinition cube_r470 = bone2.addOrReplaceChild("cube_r470", CubeListBuilder.create().texOffs(84, 125).addBox(-0.5F, -0.525F, -1.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.5497F, 9.659F, -10.7026F, -1.1839F, -0.0253F, -0.056F));

		PartDefinition cube_r471 = bone2.addOrReplaceChild("cube_r471", CubeListBuilder.create().texOffs(109, 50).addBox(-0.5F, -0.625F, -1.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.207F)), PartPose.offsetAndRotation(-1.5497F, 9.659F, -10.7026F, -0.7475F, -0.0253F, -0.056F));

		PartDefinition cube_r472 = bone2.addOrReplaceChild("cube_r472", CubeListBuilder.create().texOffs(125, 83).addBox(-1.4827F, -0.2222F, 0.9314F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.5591F, 9.16F, -12.044F, -0.3985F, -0.0253F, -0.056F));

		PartDefinition cube_r473 = bone2.addOrReplaceChild("cube_r473", CubeListBuilder.create().texOffs(123, 41).addBox(-1.4827F, 0.4704F, -0.1901F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.5591F, 9.16F, -12.044F, 0.6924F, -0.0253F, -0.056F));

		PartDefinition cube_r474 = bone2.addOrReplaceChild("cube_r474", CubeListBuilder.create().texOffs(104, 122).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F))
				.texOffs(99, 122).addBox(-0.5F, -0.2F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-1.5396F, 9.2547F, -11.9959F, 1.5999F, -0.0253F, -0.056F));

		PartDefinition cube_r475 = bone2.addOrReplaceChild("cube_r475", CubeListBuilder.create().texOffs(84, 122).addBox(-1.4827F, -0.1246F, -0.1651F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-0.5591F, 9.16F, -12.044F, 0.64F, -0.0253F, -0.056F));

		PartDefinition cube_r476 = bone2.addOrReplaceChild("cube_r476", CubeListBuilder.create().texOffs(80, 90).addBox(-1.7541F, -0.6174F, -5.3872F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.206F))
				.texOffs(90, 42).addBox(-1.7541F, -0.9924F, -5.3872F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.5591F, 5.26F, -7.844F, 0.7877F, -0.0024F, -0.0607F));

		PartDefinition cube_r477 = bone2.addOrReplaceChild("cube_r477", CubeListBuilder.create().texOffs(112, 8).addBox(-1.7541F, -0.7136F, -2.7871F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-0.5591F, 5.26F, -7.844F, 0.8226F, -0.0024F, -0.0607F));

		PartDefinition cube_r478 = bone2.addOrReplaceChild("cube_r478", CubeListBuilder.create().texOffs(81, 43).addBox(-1.7541F, -0.8559F, -2.8251F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.5591F, 5.26F, -7.844F, 0.7354F, -0.0024F, -0.0607F));

		PartDefinition cube_r479 = bone2.addOrReplaceChild("cube_r479", CubeListBuilder.create().texOffs(106, 78).addBox(-0.5F, -0.725F, -0.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F))
				.texOffs(106, 68).addBox(-0.5F, -0.125F, -0.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.0235F, 1.7886F, -3.4148F, 0.1128F, 0.0934F, 0.1081F));

		PartDefinition cube_r480 = bone2.addOrReplaceChild("cube_r480", CubeListBuilder.create().texOffs(38, 49).addBox(-1.0326F, -0.7823F, -0.3087F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(-1.3F, 5.5794F, -7.6936F, 0.6801F, 0.0934F, 0.1081F));

		PartDefinition cube_r481 = bone2.addOrReplaceChild("cube_r481", CubeListBuilder.create().texOffs(71, 111).addBox(-1.7541F, -0.5287F, -1.8464F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.5591F, 5.26F, -7.844F, 0.7179F, -0.0024F, -0.0607F));

		PartDefinition cube_r482 = bone2.addOrReplaceChild("cube_r482", CubeListBuilder.create().texOffs(52, 85).addBox(-1.0326F, -0.3448F, -5.5317F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.5591F, 1.66F, -4.344F, 0.7237F, 0.0934F, 0.1081F));

		PartDefinition cube_r483 = bone2.addOrReplaceChild("cube_r483", CubeListBuilder.create().texOffs(9, 88).addBox(-0.7679F, -0.1931F, -3.0005F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.5591F, 1.66F, -4.344F, 0.6674F, 0.1825F, 0.1474F));

		PartDefinition cube_r484 = bone2.addOrReplaceChild("cube_r484", CubeListBuilder.create().texOffs(19, 111).addBox(-0.5F, -0.5465F, -1.5769F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.5591F, 1.26F, -3.144F, 0.6327F, 0.1719F, 0.1597F));

		PartDefinition cube_r485 = bone2.addOrReplaceChild("cube_r485", CubeListBuilder.create().texOffs(61, 87).addBox(-0.5F, -0.3F, -0.525F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(-0.7945F, 1.4605F, -2.1533F, 0.3752F, 0.0F, 0.1745F));

		PartDefinition cube_r486 = bone2.addOrReplaceChild("cube_r486", CubeListBuilder.create().texOffs(106, 42).addBox(-0.5F, -0.8F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.4106F, 6.7704F, 9.4854F, -0.2877F, 0.0058F, 0.1742F));

		PartDefinition cube_r487 = bone2.addOrReplaceChild("cube_r487", CubeListBuilder.create().texOffs(117, 72).addBox(-0.5F, -0.2F, 0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(122, 117).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.5546F, 7.5597F, 8.6027F, -3.0366F, 0.0058F, 0.1742F));

		PartDefinition cube_r488 = bone2.addOrReplaceChild("cube_r488", CubeListBuilder.create().texOffs(21, 124).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.4907F, 7.2127F, 9.088F, 2.1994F, 0.0058F, 0.1742F));

		PartDefinition cube_r489 = bone2.addOrReplaceChild("cube_r489", CubeListBuilder.create().texOffs(124, 8).addBox(-0.4677F, 2.7148F, -0.2216F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.1311F, 4.8956F, 6.4695F, 0.8468F, 0.0058F, 0.1742F));

		PartDefinition cube_r490 = bone2.addOrReplaceChild("cube_r490", CubeListBuilder.create().texOffs(37, 92).addBox(-0.4677F, -2.8458F, -0.3953F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.1311F, 4.8956F, 6.4695F, 0.8904F, 0.0058F, 0.1742F));

		PartDefinition cube_r491 = bone2.addOrReplaceChild("cube_r491", CubeListBuilder.create().texOffs(107, 113).addBox(-0.4677F, 0.513F, -0.6434F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(-1.1311F, 4.8956F, 6.4695F, 0.8206F, 0.0058F, 0.1742F));

		PartDefinition cube_r492 = bone2.addOrReplaceChild("cube_r492", CubeListBuilder.create().texOffs(69, 102).addBox(-0.5F, -2.0F, -0.4F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(-0.7009F, 2.1763F, 3.0551F, 0.9092F, 0.0209F, 0.173F));

		PartDefinition cube_r493 = bone2.addOrReplaceChild("cube_r493", CubeListBuilder.create().texOffs(86, 113).addBox(-0.5F, -2.6F, -0.45F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.6705F, 2.0801F, 3.6974F, 0.4816F, 0.0209F, 0.173F));

		PartDefinition cube_r494 = bone2.addOrReplaceChild("cube_r494", CubeListBuilder.create().texOffs(7, 110).addBox(-0.5F, -1.5F, -0.45F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.6705F, 2.0801F, 3.6974F, 0.7085F, 0.0209F, 0.173F));

		PartDefinition cube_r495 = bone2.addOrReplaceChild("cube_r495", CubeListBuilder.create().texOffs(55, 90).addBox(-0.4732F, -6.0014F, -0.6973F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.1311F, 4.8956F, 6.4695F, 0.9441F, 0.0209F, 0.173F));

		PartDefinition cube_r496 = bone2.addOrReplaceChild("cube_r496", CubeListBuilder.create().texOffs(115, 58).addBox(-1.0F, 1.7223F, 1.0862F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.3F, -1.7F, 0.0F, 0.2531F, 0.0F, 0.1745F));

		PartDefinition cube_r497 = bone2.addOrReplaceChild("cube_r497", CubeListBuilder.create().texOffs(124, 27).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.3777F, -0.7359F, 2.9465F, 1.693F, 0.0F, 0.1745F));

		PartDefinition cube_r498 = bone2.addOrReplaceChild("cube_r498", CubeListBuilder.create().texOffs(124, 24).addBox(-0.5F, -0.5F, 0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.4758F, -0.1793F, 1.5715F, 0.733F, 0.0F, 0.1745F));

		PartDefinition cube_r499 = bone2.addOrReplaceChild("cube_r499", CubeListBuilder.create().texOffs(68, 51).addBox(-1.0F, -0.0522F, -1.1452F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3F, -1.7F, 0.0F, -0.0524F, 0.0F, 0.1745F));

		PartDefinition cube_r500 = bone2.addOrReplaceChild("cube_r500", CubeListBuilder.create().texOffs(56, 123).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(-0.2832F, -1.4393F, -1.4738F, 0.9338F, 0.0F, 0.1745F));

		PartDefinition cube_r501 = bone2.addOrReplaceChild("cube_r501", CubeListBuilder.create().texOffs(126, 44).addBox(-0.5F, -0.9F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(-0.4516F, -0.484F, -1.3034F, -0.2443F, 0.0F, 0.1745F));

		PartDefinition cube_r502 = bone2.addOrReplaceChild("cube_r502", CubeListBuilder.create().texOffs(112, 12).addBox(-0.5F, -3.0F, -0.4F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(-0.778F, 1.3674F, -2.9544F, -0.6807F, 0.0F, 0.1745F));

		PartDefinition bone4 = basin.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.0628F, 2.271F, 0.0452F, 0.0F, 0.0087F, -0.0524F));

		PartDefinition cube_r503 = bone4.addOrReplaceChild("cube_r503", CubeListBuilder.create().texOffs(19, 98).mirror().addBox(-0.5F, 0.0F, -0.9F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(0.2F, -1.703F, 3.884F, -1.5882F, 0.0F, 0.0F));

		PartDefinition cube_r504 = bone4.addOrReplaceChild("cube_r504", CubeListBuilder.create().texOffs(40, 124).mirror().addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.1758F, -1.3691F, 4.2927F, 1.2737F, 0.0174F, 0.0061F));

		PartDefinition cube_r505 = bone4.addOrReplaceChild("cube_r505", CubeListBuilder.create().texOffs(87, 0).mirror().addBox(-0.5F, -0.3F, -1.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.008F)).mirror(false), PartPose.offsetAndRotation(0.2F, -2.2287F, 5.3838F, 0.1392F, 0.0174F, 0.0061F));

		PartDefinition cube_r506 = bone4.addOrReplaceChild("cube_r506", CubeListBuilder.create().texOffs(124, 37).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.2F, -2.8531F, 5.0518F, -0.2967F, 0.0F, 0.0F));

		PartDefinition cube_r507 = bone4.addOrReplaceChild("cube_r507", CubeListBuilder.create().texOffs(89, 11).mirror().addBox(-0.5F, -0.7F, -0.3F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.008F)).mirror(false), PartPose.offsetAndRotation(0.2F, -2.2477F, 2.329F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r508 = bone4.addOrReplaceChild("cube_r508", CubeListBuilder.create().texOffs(55, 112).mirror().addBox(-0.5F, 0.8587F, 1.7492F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.2F, -4.9508F, -0.7393F, -1.4137F, 0.0F, 0.0F));

		PartDefinition cube_r509 = bone4.addOrReplaceChild("cube_r509", CubeListBuilder.create().texOffs(118, 102).mirror().addBox(-0.5F, -1.7649F, 1.9719F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.2F, -4.9508F, -0.7393F, -1.7628F, 0.0F, 0.0F));

		PartDefinition cube_r510 = bone4.addOrReplaceChild("cube_r510", CubeListBuilder.create().texOffs(35, 124).mirror().addBox(-0.5F, 0.0F, -1.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false)
				.texOffs(124, 11).mirror().addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(0.2F, -3.4936F, -1.1982F, 0.4538F, 0.0F, 0.0F));

		PartDefinition cube_r511 = bone4.addOrReplaceChild("cube_r511", CubeListBuilder.create().texOffs(106, 89).mirror().addBox(-0.5F, 0.025F, -2.75F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.2F, -2.7758F, 1.4607F, -0.2705F, 0.0F, 0.0F));

		PartDefinition cube_r512 = bone4.addOrReplaceChild("cube_r512", CubeListBuilder.create().texOffs(31, 105).mirror().addBox(-0.5F, -0.225F, -1.35F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(0.2F, -2.7758F, 1.4607F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r513 = bone4.addOrReplaceChild("cube_r513", CubeListBuilder.create().texOffs(0, 70).mirror().addBox(-0.5F, -1.7F, -1.4F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.6954F, 1.0656F, -0.6917F, -0.2356F, 0.0F, -0.1745F));

		PartDefinition cube_r514 = bone4.addOrReplaceChild("cube_r514", CubeListBuilder.create().texOffs(21, 127).mirror().addBox(-0.5F, -1.1F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(127, 0).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(1.5251F, 10.3714F, -10.0999F, -1.2711F, 0.0253F, 0.056F));

		PartDefinition cube_r515 = bone4.addOrReplaceChild("cube_r515", CubeListBuilder.create().texOffs(124, 126).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(1.5072F, 10.4194F, -10.6977F, -1.4893F, 0.0253F, 0.056F));

		PartDefinition cube_r516 = bone4.addOrReplaceChild("cube_r516", CubeListBuilder.create().texOffs(88, 109).mirror().addBox(-0.5F, -0.8F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.5967F, 8.6115F, -11.1673F, -2.0914F, 0.0253F, 0.056F));

		PartDefinition cube_r517 = bone4.addOrReplaceChild("cube_r517", CubeListBuilder.create().texOffs(94, 125).mirror().addBox(-0.5F, -0.5F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.5783F, 9.0482F, -10.9247F, -1.7075F, 0.0253F, 0.056F));

		PartDefinition cube_r518 = bone4.addOrReplaceChild("cube_r518", CubeListBuilder.create().texOffs(84, 125).mirror().addBox(-0.5F, -0.525F, -1.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.5497F, 9.659F, -10.7026F, -1.1839F, 0.0253F, 0.056F));

		PartDefinition cube_r519 = bone4.addOrReplaceChild("cube_r519", CubeListBuilder.create().texOffs(109, 50).mirror().addBox(-0.5F, -0.625F, -1.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.207F)).mirror(false), PartPose.offsetAndRotation(1.5497F, 9.659F, -10.7026F, -0.7475F, 0.0253F, 0.056F));

		PartDefinition cube_r520 = bone4.addOrReplaceChild("cube_r520", CubeListBuilder.create().texOffs(125, 83).mirror().addBox(0.4827F, -0.2222F, 0.9314F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.5591F, 9.16F, -12.044F, -0.3985F, 0.0253F, 0.056F));

		PartDefinition cube_r521 = bone4.addOrReplaceChild("cube_r521", CubeListBuilder.create().texOffs(123, 41).mirror().addBox(0.4827F, 0.4704F, -0.1901F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.5591F, 9.16F, -12.044F, 0.6924F, 0.0253F, 0.056F));

		PartDefinition cube_r522 = bone4.addOrReplaceChild("cube_r522", CubeListBuilder.create().texOffs(104, 122).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false)
				.texOffs(99, 122).mirror().addBox(-0.5F, -0.2F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(1.5396F, 9.2547F, -11.9959F, 1.5999F, 0.0253F, 0.056F));

		PartDefinition cube_r523 = bone4.addOrReplaceChild("cube_r523", CubeListBuilder.create().texOffs(84, 122).mirror().addBox(0.4827F, -0.1246F, -0.1651F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(0.5591F, 9.16F, -12.044F, 0.64F, 0.0253F, 0.056F));

		PartDefinition cube_r524 = bone4.addOrReplaceChild("cube_r524", CubeListBuilder.create().texOffs(80, 90).mirror().addBox(0.7541F, -0.6174F, -5.3872F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.206F)).mirror(false)
				.texOffs(90, 42).mirror().addBox(0.7541F, -0.9924F, -5.3872F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.5591F, 5.26F, -7.844F, 0.7877F, 0.0024F, 0.0607F));

		PartDefinition cube_r525 = bone4.addOrReplaceChild("cube_r525", CubeListBuilder.create().texOffs(112, 8).mirror().addBox(0.7541F, -0.7136F, -2.7871F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(0.5591F, 5.26F, -7.844F, 0.8226F, 0.0024F, 0.0607F));

		PartDefinition cube_r526 = bone4.addOrReplaceChild("cube_r526", CubeListBuilder.create().texOffs(81, 43).mirror().addBox(0.7541F, -0.8559F, -2.8251F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.5591F, 5.26F, -7.844F, 0.7354F, 0.0024F, 0.0607F));

		PartDefinition cube_r527 = bone4.addOrReplaceChild("cube_r527", CubeListBuilder.create().texOffs(106, 78).mirror().addBox(-0.5F, -0.725F, -0.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(106, 68).mirror().addBox(-0.5F, -0.125F, -0.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.0235F, 1.7886F, -3.4148F, 0.1128F, -0.0934F, -0.1081F));

		PartDefinition cube_r528 = bone4.addOrReplaceChild("cube_r528", CubeListBuilder.create().texOffs(38, 49).mirror().addBox(0.0326F, -0.7823F, -0.3087F, 1.0F, 1.0F, 7.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(1.3F, 5.5794F, -7.6936F, 0.6801F, -0.0934F, -0.1081F));

		PartDefinition cube_r529 = bone4.addOrReplaceChild("cube_r529", CubeListBuilder.create().texOffs(71, 111).mirror().addBox(0.7541F, -0.5287F, -1.8464F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.5591F, 5.26F, -7.844F, 0.7179F, 0.0024F, 0.0607F));

		PartDefinition cube_r530 = bone4.addOrReplaceChild("cube_r530", CubeListBuilder.create().texOffs(52, 85).mirror().addBox(0.0326F, -0.3448F, -5.5317F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.5591F, 1.66F, -4.344F, 0.7237F, -0.0934F, -0.1081F));

		PartDefinition cube_r531 = bone4.addOrReplaceChild("cube_r531", CubeListBuilder.create().texOffs(9, 88).mirror().addBox(-0.2321F, -0.1931F, -3.0005F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.5591F, 1.66F, -4.344F, 0.6674F, -0.1825F, -0.1474F));

		PartDefinition cube_r532 = bone4.addOrReplaceChild("cube_r532", CubeListBuilder.create().texOffs(19, 111).mirror().addBox(-0.5F, -0.5465F, -1.5769F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.5591F, 1.26F, -3.144F, 0.6327F, -0.1719F, -0.1597F));

		PartDefinition cube_r533 = bone4.addOrReplaceChild("cube_r533", CubeListBuilder.create().texOffs(61, 87).mirror().addBox(-0.5F, -0.3F, -0.525F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.001F)).mirror(false), PartPose.offsetAndRotation(0.7945F, 1.4605F, -2.1533F, 0.3752F, 0.0F, -0.1745F));

		PartDefinition cube_r534 = bone4.addOrReplaceChild("cube_r534", CubeListBuilder.create().texOffs(106, 42).mirror().addBox(-0.5F, -0.8F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.4106F, 6.7704F, 9.4854F, -0.2877F, -0.0058F, -0.1742F));

		PartDefinition cube_r535 = bone4.addOrReplaceChild("cube_r535", CubeListBuilder.create().texOffs(117, 72).mirror().addBox(-0.5F, -0.2F, 0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(122, 117).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.5546F, 7.5597F, 8.6027F, -3.0366F, -0.0058F, -0.1742F));

		PartDefinition cube_r536 = bone4.addOrReplaceChild("cube_r536", CubeListBuilder.create().texOffs(21, 124).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.4907F, 7.2127F, 9.088F, 2.1994F, -0.0058F, -0.1742F));

		PartDefinition cube_r537 = bone4.addOrReplaceChild("cube_r537", CubeListBuilder.create().texOffs(124, 8).mirror().addBox(-0.5323F, 2.7148F, -0.2216F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.1311F, 4.8956F, 6.4695F, 0.8468F, -0.0058F, -0.1742F));

		PartDefinition cube_r538 = bone4.addOrReplaceChild("cube_r538", CubeListBuilder.create().texOffs(37, 92).mirror().addBox(-0.5323F, -2.8458F, -0.3953F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.1311F, 4.8956F, 6.4695F, 0.8904F, -0.0058F, -0.1742F));

		PartDefinition cube_r539 = bone4.addOrReplaceChild("cube_r539", CubeListBuilder.create().texOffs(107, 113).mirror().addBox(-0.5323F, 0.513F, -0.6434F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(1.1311F, 4.8956F, 6.4695F, 0.8206F, -0.0058F, -0.1742F));

		PartDefinition cube_r540 = bone4.addOrReplaceChild("cube_r540", CubeListBuilder.create().texOffs(69, 102).mirror().addBox(-0.5F, -2.0F, -0.4F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(0.7009F, 2.1763F, 3.0551F, 0.9092F, -0.0209F, -0.173F));

		PartDefinition cube_r541 = bone4.addOrReplaceChild("cube_r541", CubeListBuilder.create().texOffs(86, 113).mirror().addBox(-0.5F, -2.6F, -0.45F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.6705F, 2.0801F, 3.6974F, 0.4816F, -0.0209F, -0.173F));

		PartDefinition cube_r542 = bone4.addOrReplaceChild("cube_r542", CubeListBuilder.create().texOffs(7, 110).mirror().addBox(-0.5F, -1.5F, -0.45F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.6705F, 2.0801F, 3.6974F, 0.7085F, -0.0209F, -0.173F));

		PartDefinition cube_r543 = bone4.addOrReplaceChild("cube_r543", CubeListBuilder.create().texOffs(55, 90).mirror().addBox(-0.5268F, -6.0014F, -0.6973F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.1311F, 4.8956F, 6.4695F, 0.9441F, -0.0209F, -0.173F));

		PartDefinition cube_r544 = bone4.addOrReplaceChild("cube_r544", CubeListBuilder.create().texOffs(115, 58).mirror().addBox(0.0F, 1.7223F, 1.0862F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.3F, -1.7F, 0.0F, 0.2531F, 0.0F, -0.1745F));

		PartDefinition cube_r545 = bone4.addOrReplaceChild("cube_r545", CubeListBuilder.create().texOffs(124, 27).mirror().addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(0.3777F, -0.7359F, 2.9465F, 1.693F, 0.0F, -0.1745F));

		PartDefinition cube_r546 = bone4.addOrReplaceChild("cube_r546", CubeListBuilder.create().texOffs(124, 24).mirror().addBox(-0.5F, -0.5F, 0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(0.4758F, -0.1793F, 1.5715F, 0.733F, 0.0F, -0.1745F));

		PartDefinition cube_r547 = bone4.addOrReplaceChild("cube_r547", CubeListBuilder.create().texOffs(68, 51).mirror().addBox(0.0F, -0.0522F, -1.1452F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3F, -1.7F, 0.0F, -0.0524F, 0.0F, -0.1745F));

		PartDefinition cube_r548 = bone4.addOrReplaceChild("cube_r548", CubeListBuilder.create().texOffs(56, 123).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.001F)).mirror(false), PartPose.offsetAndRotation(0.2832F, -1.4393F, -1.4738F, 0.9338F, 0.0F, -0.1745F));

		PartDefinition cube_r549 = bone4.addOrReplaceChild("cube_r549", CubeListBuilder.create().texOffs(126, 44).mirror().addBox(-0.5F, -0.9F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.001F)).mirror(false), PartPose.offsetAndRotation(0.4516F, -0.484F, -1.3034F, -0.2443F, 0.0F, -0.1745F));

		PartDefinition cube_r550 = bone4.addOrReplaceChild("cube_r550", CubeListBuilder.create().texOffs(112, 12).mirror().addBox(-0.5F, -3.0F, -0.4F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.001F)).mirror(false), PartPose.offsetAndRotation(0.778F, 1.3674F, -2.9544F, -0.6807F, 0.0F, -0.1745F));

		return LayerDefinition.create(meshdefinition, 135, 135);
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