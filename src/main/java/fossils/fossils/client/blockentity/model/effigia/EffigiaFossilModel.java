package fossils.fossils.client.blockentity.model.effigia;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class EffigiaFossilModel extends SkullModelBase {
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

	public EffigiaFossilModel(ModelPart root) {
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

		PartDefinition root = fossil.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, -21.4F, 0.0F));

		PartDefinition basin = root.addOrReplaceChild("basin", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.2F, -11.5011F, -0.5262F, 0.0218F, 0.0F, 0.0F));

		PartDefinition cube_r1 = basin.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(121, 26).addBox(0.0F, -2.1973F, -0.961F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, -0.4017F, -1.9474F, 0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r2 = basin.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(17, 66).addBox(0.7F, -1.7627F, -5.9729F, 0.0F, 3.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -0.3107F, 4.0795F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r3 = basin.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(27, 0).mirror().addBox(-3.2F, 0.9256F, 1.0452F, 2.0F, 0.0F, 9.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(27, 0).addBox(-0.2F, 0.9256F, 1.0452F, 2.0F, 0.0F, 9.0F, new CubeDeformation(0.0F))
				.texOffs(25, 12).addBox(-1.2F, -0.0744F, 0.0452F, 1.0F, 2.0F, 10.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.9F, -0.6107F, -3.9205F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r4 = basin.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(49, 125).addBox(0.6F, -2.0161F, -0.1173F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4F, 0.1061F, 5.1852F, -0.1745F, 0.0F, 0.0F));

		PartDefinition body = basin.addOrReplaceChild("body", CubeListBuilder.create().texOffs(59, 48).addBox(-0.3F, -0.5688F, -7.1294F, 1.0F, 2.0F, 7.0F, new CubeDeformation(0.0F))
				.texOffs(129, 108).addBox(0.2F, -2.2199F, -2.125F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1728F, -3.7062F, -0.11F, 0.0916F, 0.0336F));

		PartDefinition cube_r5 = body.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(25, 124).addBox(0.6F, -1.5F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4F, -0.4269F, -3.6243F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r6 = body.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(54, 112).addBox(0.6F, -1.2F, -1.5F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4F, -0.5339F, -5.6239F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r7 = body.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(129, 38).mirror().addBox(-1.7934F, -0.6088F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3F, 0.2749F, -3.6449F, 0.1152F, 0.1752F, -1.1154F));

		PartDefinition cube_r8 = body.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(129, 93).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3F, 0.2749F, -3.6449F, 0.1977F, 0.0694F, -0.4642F));

		PartDefinition cube_r9 = body.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(102, 26).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3F, 0.2749F, -1.6449F, 0.0722F, 0.0316F, -0.5054F));

		PartDefinition cube_r10 = body.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(118, 14).mirror().addBox(-1.2972F, -0.038F, -0.5144F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2F, 0.2749F, -6.2449F, 0.171F, 0.0694F, -0.117F));

		PartDefinition cube_r11 = body.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(94, 118).mirror().addBox(-3.006F, -0.8199F, -0.5144F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2F, 0.2749F, -6.2449F, 0.0938F, 0.159F, -0.77F));

		PartDefinition cube_r12 = body.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(105, 59).mirror().addBox(-4.9921F, -2.3958F, -0.5144F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2F, 0.2749F, -6.2449F, -0.0153F, 0.1838F, -1.3898F));

		PartDefinition cube_r13 = body.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(118, 14).addBox(-0.7028F, -0.038F, -0.5144F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 0.2749F, -6.2449F, 0.171F, -0.0694F, 0.117F));

		PartDefinition cube_r14 = body.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(94, 118).addBox(1.006F, -0.8199F, -0.5144F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 0.2749F, -6.2449F, 0.0938F, -0.159F, 0.77F));

		PartDefinition cube_r15 = body.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(105, 59).addBox(1.9921F, -2.3958F, -0.5144F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 0.2749F, -6.2449F, -0.0153F, -0.1838F, 1.3898F));

		PartDefinition cube_r16 = body.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(102, 26).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.2749F, -1.6449F, 0.0722F, -0.0316F, 0.5054F));

		PartDefinition cube_r17 = body.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(129, 93).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.2749F, -3.6449F, 0.1977F, -0.0694F, 0.4642F));

		PartDefinition cube_r18 = body.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(129, 38).addBox(0.7933F, -0.6088F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.2749F, -3.6449F, 0.1152F, -0.1752F, 1.1154F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create().texOffs(116, 102).addBox(-0.4F, -1.3555F, -5.8864F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(55, 58).addBox(-0.9F, -0.5374F, -6.8909F, 1.0F, 2.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, -0.0314F, -7.2386F, 0.0263F, 0.0872F, 0.0023F));

		PartDefinition cube_r19 = body2.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(85, 62).mirror().addBox(-8.0016F, -2.3937F, -0.5188F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.3062F, -4.9064F, 0.03F, 0.4148F, -1.3409F));

		PartDefinition cube_r20 = body2.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(72, 119).mirror().addBox(-3.0126F, -0.8127F, -0.5188F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.3062F, -4.9064F, 0.2704F, 0.3198F, -0.6924F));

		PartDefinition cube_r21 = body2.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(119, 76).mirror().addBox(-1.2981F, -0.0284F, -0.5188F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.3062F, -4.9064F, 0.4054F, 0.0952F, -0.0622F));

		PartDefinition cube_r22 = body2.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(89, 35).mirror().addBox(-6.9921F, -2.3958F, -0.5144F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.8F, 0.3062F, -2.0064F, 0.0094F, 0.3125F, -1.3837F));

		PartDefinition cube_r23 = body2.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(115, 92).mirror().addBox(-3.006F, -0.8199F, -0.5144F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.8F, 0.3062F, -2.0064F, 0.1907F, 0.2493F, -0.7503F));

		PartDefinition cube_r24 = body2.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(114, 116).mirror().addBox(-1.2972F, -0.038F, -0.5144F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.8F, 0.3062F, -2.0064F, 0.3015F, 0.084F, -0.107F));

		PartDefinition cube_r25 = body2.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(114, 116).addBox(-0.7028F, -0.038F, -0.5144F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3062F, -2.0064F, 0.3015F, -0.084F, 0.107F));

		PartDefinition cube_r26 = body2.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(115, 92).addBox(1.006F, -0.8199F, -0.5144F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3062F, -2.0064F, 0.1907F, -0.2493F, 0.7503F));

		PartDefinition cube_r27 = body2.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(89, 35).addBox(1.9921F, -2.3958F, -0.5144F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3062F, -2.0064F, 0.0094F, -0.3125F, 1.3837F));

		PartDefinition cube_r28 = body2.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(119, 76).addBox(-0.7019F, -0.0284F, -0.5188F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.3062F, -4.9064F, 0.4054F, -0.0952F, 0.0622F));

		PartDefinition cube_r29 = body2.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(72, 119).addBox(1.0126F, -0.8127F, -0.5188F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.3062F, -4.9064F, 0.2704F, -0.3198F, 0.6924F));

		PartDefinition cube_r30 = body2.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(85, 62).addBox(2.0016F, -2.3937F, -0.5188F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.3062F, -4.9064F, 0.03F, -0.4148F, 1.3409F));

		PartDefinition cube_r31 = body2.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(0, 0).addBox(-2.5F, -2.2005F, -0.0695F, 5.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4F, 14.3122F, -7.3276F, 0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r32 = body2.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(116, 106).addBox(0.6F, -0.9F, -0.1F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -0.5165F, -2.785F, 0.0436F, 0.0F, 0.0F));

		PartDefinition body3 = body2.addOrReplaceChild("body3", CubeListBuilder.create().texOffs(10, 117).addBox(-0.4F, -1.3055F, -7.8863F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(0, 36).addBox(-0.9F, -0.5374F, -8.8909F, 1.0F, 2.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0084F, -6.945F, 0.2102F, 0.0854F, 0.0182F));

		PartDefinition cube_r33 = body3.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(49, 117).mirror().addBox(-3.1574F, -0.9495F, -0.5365F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.4062F, -4.0064F, 0.1519F, 0.2364F, -0.7243F));

		PartDefinition cube_r34 = body3.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(61, 44).mirror().addBox(-10.0418F, -2.5888F, -0.5365F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.4062F, -4.0064F, -0.0144F, 0.2799F, -1.3553F));

		PartDefinition cube_r35 = body3.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(117, 49).mirror().addBox(-1.4963F, -0.0487F, -0.5365F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.4062F, -4.0064F, 0.2636F, 0.0964F, -0.0751F));

		PartDefinition cube_r36 = body3.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(117, 51).mirror().addBox(-1.4963F, -0.0487F, -0.5365F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.3062F, -6.9064F, 0.2723F, 0.097F, -0.0743F));

		PartDefinition cube_r37 = body3.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(117, 53).mirror().addBox(-3.1574F, -0.9495F, -0.5365F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.3062F, -6.9064F, 0.1587F, 0.2422F, -0.7228F));

		PartDefinition cube_r38 = body3.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(27, 10).mirror().addBox(-11.0418F, -2.5888F, -0.5365F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.3062F, -6.9064F, -0.0124F, 0.2884F, -1.3548F));

		PartDefinition cube_r39 = body3.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(48, 22).mirror().addBox(-8.9921F, -2.3958F, -0.5144F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.3062F, -1.0064F, -0.0007F, 0.261F, -1.3865F));

		PartDefinition cube_r40 = body3.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(56, 117).mirror().addBox(-3.006F, -0.8199F, -0.5144F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.3062F, -1.0064F, 0.1515F, 0.2134F, -0.7593F));

		PartDefinition cube_r41 = body3.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(117, 64).mirror().addBox(-1.2972F, -0.038F, -0.5144F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.3062F, -1.0064F, 0.2493F, 0.0783F, -0.1113F));

		PartDefinition cube_r42 = body3.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(117, 64).addBox(-0.7028F, -0.038F, -0.5144F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.3062F, -1.0064F, 0.2493F, -0.0783F, 0.1113F));

		PartDefinition cube_r43 = body3.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(56, 117).addBox(1.006F, -0.8199F, -0.5144F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.3062F, -1.0064F, 0.1515F, -0.2134F, 0.7593F));

		PartDefinition cube_r44 = body3.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(48, 22).addBox(1.9921F, -2.3958F, -0.5144F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.3062F, -1.0064F, -0.0007F, -0.261F, 1.3865F));

		PartDefinition cube_r45 = body3.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(27, 10).addBox(2.0418F, -2.5888F, -0.5365F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.3062F, -6.9064F, -0.0124F, -0.2884F, 1.3548F));

		PartDefinition cube_r46 = body3.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(117, 53).addBox(1.1574F, -0.9495F, -0.5365F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.3062F, -6.9064F, 0.1587F, -0.2422F, 0.7228F));

		PartDefinition cube_r47 = body3.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(117, 51).addBox(-0.5037F, -0.0487F, -0.5365F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.3062F, -6.9064F, 0.2723F, -0.097F, 0.0743F));

		PartDefinition cube_r48 = body3.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(117, 49).addBox(-0.5037F, -0.0487F, -0.5365F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.4062F, -4.0064F, 0.2636F, -0.0964F, 0.0751F));

		PartDefinition cube_r49 = body3.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(61, 44).addBox(2.0418F, -2.5888F, -0.5365F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.4062F, -4.0064F, -0.0144F, -0.2799F, 1.3553F));

		PartDefinition cube_r50 = body3.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(49, 117).addBox(1.1574F, -0.9495F, -0.5365F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.4062F, -4.0064F, 0.1519F, -0.2364F, 0.7243F));

		PartDefinition cube_r51 = body3.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(0, 12).addBox(-2.0F, -1.0824F, -9.6621F, 4.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4F, 13.4053F, -1.3079F, -0.288F, 0.0F, 0.0F));

		PartDefinition cube_r52 = body3.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(117, 45).addBox(0.6F, -0.825F, -0.1F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -0.5165F, -1.785F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r53 = body3.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(44, 117).addBox(0.6F, -0.775F, -1.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -0.5235F, -3.8857F, -0.0436F, 0.0F, 0.0F));

		PartDefinition chest = body3.addOrReplaceChild("chest", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, 0.6411F, -9.0857F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r54 = chest.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(114, 19).addBox(0.6F, -2.425F, -1.0F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.639F, -6.7057F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r55 = chest.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(0, 114).addBox(0.6F, -1.2F, -0.6F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -0.5712F, -4.2348F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r56 = chest.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(106, 117).addBox(0.6F, -1.0112F, 0.0157F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -0.8804F, -1.86F, 0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r57 = chest.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(117, 66).mirror().addBox(-1.4958F, -0.0364F, -0.5536F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, -0.1896F, -0.7827F, 0.2945F, 0.1241F, -0.0386F));

		PartDefinition cube_r58 = chest.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(117, 68).mirror().addBox(-3.1645F, -0.9395F, -0.5536F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, -0.1896F, -0.7827F, 0.1599F, 0.2771F, -0.6892F));

		PartDefinition cube_r59 = chest.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(48, 18).mirror().addBox(-12.0534F, -2.5847F, -0.5536F, 10.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, -0.1896F, -0.7827F, -0.0331F, 0.3172F, -1.3277F));

		PartDefinition cube_r60 = chest.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(117, 70).mirror().addBox(-1.4935F, -0.0571F, -0.5564F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 0.1104F, -3.7827F, 0.3083F, 0.143F, -0.0747F));

		PartDefinition cube_r61 = chest.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(48, 20).mirror().addBox(-11.0329F, -2.5887F, -0.5564F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 0.1104F, -3.7827F, -0.0483F, 0.3356F, -1.3705F));

		PartDefinition cube_r62 = chest.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(117, 72).mirror().addBox(-3.1501F, -0.9545F, -0.5564F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 0.1104F, -3.7827F, 0.1593F, 0.3004F, -0.7273F));

		PartDefinition cube_r63 = chest.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(61, 46).mirror().addBox(-7.939F, -2.1009F, -0.5F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.7F, 0.4104F, -6.7827F, -0.0359F, 0.412F, -1.4374F));

		PartDefinition cube_r64 = chest.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(117, 74).mirror().addBox(-2.7934F, -0.6088F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.7F, 0.4104F, -6.7827F, 0.2178F, 0.3542F, -0.7799F));

		PartDefinition cube_r65 = chest.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(87, 117).mirror().addBox(-1.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.7F, 0.4104F, -6.7827F, 0.3858F, 0.1524F, -0.1347F));

		PartDefinition cube_r66 = chest.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(76, 50).mirror().addBox(-0.0785F, -0.1334F, -3.2134F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-1.2271F, 9.9603F, -3.6881F, -0.3329F, 0.3313F, -0.112F));

		PartDefinition cube_r67 = chest.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(61, 36).mirror().addBox(-0.5204F, 0.2765F, -1.6964F, 1.0F, 0.0F, 7.0F, new CubeDeformation(0.001F)).mirror(false), PartPose.offsetAndRotation(-1.2271F, 9.9603F, -3.6881F, -0.4243F, -0.6238F, 0.7022F));

		PartDefinition cube_r68 = chest.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(21, 37).mirror().addBox(-0.5F, 0.0F, -0.8F, 1.0F, 0.0F, 9.0F, new CubeDeformation(0.001F)).mirror(false), PartPose.offsetAndRotation(-0.6421F, 10.3902F, -3.1001F, -0.1617F, -0.6034F, 0.3236F));

		PartDefinition cube_r69 = chest.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(0, 24).mirror().addBox(-0.5F, 0.0F, -1.4F, 1.0F, 0.0F, 11.0F, new CubeDeformation(0.001F)).mirror(false), PartPose.offsetAndRotation(-0.6407F, 10.4043F, -2.8474F, -0.0366F, -0.4632F, 0.3131F));

		PartDefinition cube_r70 = chest.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(0, 24).addBox(-0.5F, 0.0F, -1.4F, 1.0F, 0.0F, 11.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.8407F, 10.4043F, -2.8474F, -0.0366F, 0.4632F, -0.3131F));

		PartDefinition cube_r71 = chest.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(21, 37).addBox(-0.5F, 0.0F, -0.8F, 1.0F, 0.0F, 9.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.8421F, 10.3902F, -3.1001F, -0.1617F, 0.6034F, -0.3236F));

		PartDefinition cube_r72 = chest.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(61, 36).addBox(-0.4796F, 0.2765F, -1.6964F, 1.0F, 0.0F, 7.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(1.4271F, 9.9603F, -3.6881F, -0.4243F, 0.6238F, -0.7022F));

		PartDefinition cube_r73 = chest.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(76, 50).addBox(-1.9215F, -0.1334F, -3.2134F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(1.4271F, 9.9603F, -3.6881F, -0.3329F, -0.3313F, 0.112F));

		PartDefinition cube_r74 = chest.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(76, 46).addBox(-3.8271F, -0.1834F, -4.9928F, 5.0F, 1.0F, 2.0F, new CubeDeformation(0.001F))
				.texOffs(65, 30).addBox(-2.3271F, -0.1172F, -3.1033F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(1.4271F, 9.9603F, -3.6881F, -0.3142F, 0.0F, 0.0F));

		PartDefinition cube_r75 = chest.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(42, 37).addBox(0.1F, -1.0F, -1.0F, 1.0F, 2.0F, 8.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(-0.5F, 0.639F, -6.7057F, 0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r76 = chest.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(87, 117).addBox(-1.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9F, 0.4104F, -6.7827F, 0.3858F, -0.1524F, 0.1347F));

		PartDefinition cube_r77 = chest.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(117, 74).addBox(0.7933F, -0.6088F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9F, 0.4104F, -6.7827F, 0.2178F, -0.3542F, 0.7799F));

		PartDefinition cube_r78 = chest.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(61, 46).addBox(1.939F, -2.1009F, -0.5F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9F, 0.4104F, -6.7827F, -0.0359F, -0.412F, 1.4374F));

		PartDefinition cube_r79 = chest.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(117, 72).addBox(1.1501F, -0.9545F, -0.5564F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 0.1104F, -3.7827F, 0.1593F, -0.3004F, 0.7273F));

		PartDefinition cube_r80 = chest.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(48, 20).addBox(2.0329F, -2.5887F, -0.5564F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 0.1104F, -3.7827F, -0.0483F, -0.3356F, 1.3705F));

		PartDefinition cube_r81 = chest.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(117, 70).addBox(-0.5065F, -0.0571F, -0.5564F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 0.1104F, -3.7827F, 0.3083F, -0.143F, 0.0747F));

		PartDefinition cube_r82 = chest.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(48, 18).addBox(2.0534F, -2.5847F, -0.5536F, 10.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, -0.1896F, -0.7827F, -0.0331F, -0.3172F, 1.3277F));

		PartDefinition cube_r83 = chest.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(117, 68).addBox(1.1645F, -0.9395F, -0.5536F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, -0.1896F, -0.7827F, 0.1599F, -0.2771F, 0.6892F));

		PartDefinition cube_r84 = chest.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(117, 66).addBox(-0.5042F, -0.0364F, -0.5536F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, -0.1896F, -0.7827F, 0.2945F, -0.1241F, 0.0386F));

		PartDefinition neck1 = chest.addOrReplaceChild("neck1", CubeListBuilder.create().texOffs(95, 11).addBox(-0.4F, -0.6821F, -2.8658F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.002F)), PartPose.offsetAndRotation(0.0F, 0.3694F, -7.7967F, -0.2329F, 0.2586F, 0.0412F));

		PartDefinition cube_r85 = neck1.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(96, 113).addBox(0.6F, -1.0F, -0.5F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -1.1821F, -2.3658F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r86 = neck1.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(38, 129).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.1F, -0.1354F, -1.9864F, 0.4121F, 0.1558F, -0.1307F));

		PartDefinition cube_r87 = neck1.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(95, 16).mirror().addBox(-5.939F, -2.1009F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.1F, -0.1354F, -1.9864F, -0.0321F, 0.4379F, -1.4358F));

		PartDefinition cube_r88 = neck1.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(117, 94).mirror().addBox(-2.7933F, -0.6088F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.1F, -0.1354F, -1.9864F, 0.2378F, 0.3726F, -0.7728F));

		PartDefinition cube_r89 = neck1.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(117, 94).addBox(0.7933F, -0.6088F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3F, -0.1354F, -1.9864F, 0.2378F, -0.3726F, 0.7728F));

		PartDefinition cube_r90 = neck1.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(95, 16).addBox(1.939F, -2.1009F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3F, -0.1354F, -1.9864F, -0.0321F, -0.4379F, 1.4358F));

		PartDefinition cube_r91 = neck1.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(38, 129).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3F, -0.1354F, -1.9864F, 0.4121F, -0.1558F, 0.1307F));

		PartDefinition neck2 = neck1.addOrReplaceChild("neck2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0838F, -2.858F, -0.5229F, 0.0378F, -0.0218F));

		PartDefinition cube_r92 = neck2.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(115, 82).addBox(0.6F, -1.4F, 4.0F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(85, 56).addBox(0.1F, -0.1F, 3.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.7561F, -6.8926F, 0.2094F, 0.0F, 0.0F));

		PartDefinition cube_r93 = neck2.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(43, 66).mirror().addBox(-4.0F, 0.0F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 0.1807F, -1.6284F, 0.6776F, 0.7785F, -0.8373F));

		PartDefinition cube_r94 = neck2.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(43, 66).addBox(0.0F, 0.0F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 0.1807F, -1.6284F, 0.6776F, -0.7785F, 0.8373F));

		PartDefinition neck3 = neck2.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, 0.6107F, -3.9056F, -0.4038F, 0.0803F, -0.0343F));

		PartDefinition cube_r95 = neck3.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(130, 12).addBox(0.0F, -1.1979F, -0.5292F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 0.1745F, -3.3839F, 0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r96 = neck3.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(5, 115).addBox(0.6F, -0.9F, -0.4F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4229F, -1.5806F, 0.2967F, 0.0F, 0.0F));

		PartDefinition cube_r97 = neck3.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(91, 26).mirror().addBox(-3.9F, 0.0F, -0.6F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1F, 0.2217F, -0.7814F, 1.2128F, 1.1743F, -0.2861F));

		PartDefinition cube_r98 = neck3.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(98, 43).mirror().addBox(-4.0F, 0.0F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1325F, 0.5444F, -3.623F, 1.0542F, 1.2933F, -0.4538F));

		PartDefinition cube_r99 = neck3.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(98, 43).addBox(0.0F, 0.0F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0675F, 0.5444F, -3.623F, 1.0542F, -1.2933F, 0.4538F));

		PartDefinition cube_r100 = neck3.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(91, 26).addBox(-0.1F, 0.0F, -0.6F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1F, 0.2217F, -0.7814F, 1.2128F, -1.1743F, 0.2861F));

		PartDefinition cube_r101 = neck3.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(11, 83).addBox(0.1F, -1.0F, -0.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, 0.8012F, -3.3445F, 0.1222F, 0.0F, 0.0F));

		PartDefinition neck4 = neck3.addOrReplaceChild("neck4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.7619F, -3.816F, -0.0618F, 0.0952F, 0.1253F));

		PartDefinition cube_r102 = neck4.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(129, 126).addBox(0.6F, -1.8F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(10, 130).addBox(0.6F, -1.9F, 1.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(0, 67).addBox(0.1F, -1.0F, -1.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, 0.5233F, -3.4954F, 0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r103 = neck4.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(93, 83).mirror().addBox(-4.1377F, 0.0292F, -0.3955F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1F, -0.0163F, -1.9268F, 1.0467F, 1.3248F, -0.4896F));

		PartDefinition cube_r104 = neck4.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(95, 18).mirror().addBox(-2.2121F, -0.3867F, -1.1757F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1F, -0.0163F, -1.9268F, 0.9095F, 1.3003F, -0.6314F));

		PartDefinition cube_r105 = neck4.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(95, 18).addBox(-1.7879F, -0.3867F, -1.1757F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1F, -0.0163F, -1.9268F, 0.9095F, -1.3003F, 0.6314F));

		PartDefinition cube_r106 = neck4.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(93, 83).addBox(0.1378F, 0.0292F, -0.3955F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1F, -0.0163F, -1.9268F, 1.0467F, -1.3248F, 0.4896F));

		PartDefinition neck5 = neck4.addOrReplaceChild("neck5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.3388F, -4.9987F, 0.2172F, 0.0F, 0.0F));

		PartDefinition cube_r107 = neck5.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(129, 61).addBox(0.6F, 0.2906F, -4.993F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(58, 129).addBox(0.6F, 0.2906F, -2.993F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(74, 102).addBox(0.6F, 0.3906F, -0.993F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.7988F, -0.1445F, 0.096F, 0.0F, 0.0F));

		PartDefinition cube_r108 = neck5.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(67, 0).addBox(0.1F, -1.0F, -1.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, 0.8012F, -3.3445F, 0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r109 = neck5.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(72, 65).mirror().addBox(-2.9301F, 0.1249F, -0.0766F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(108, 95).mirror().addBox(-0.8068F, -0.1415F, -0.7249F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.03F, 0.5079F, -0.8155F, 1.0285F, 1.4212F, -0.5216F));

		PartDefinition cube_r110 = neck5.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(76, 56).mirror().addBox(-2.3671F, -0.0839F, -0.6799F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1F, 0.5616F, -4.076F, 0.6172F, 1.3484F, -0.9397F));

		PartDefinition cube_r111 = neck5.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(76, 56).addBox(-0.6329F, -0.0839F, -0.6799F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1F, 0.5616F, -4.076F, 0.6172F, -1.3484F, 0.9397F));

		PartDefinition cube_r112 = neck5.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(108, 95).addBox(-2.1932F, -0.1415F, -0.7249F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(72, 65).addBox(-0.0699F, 0.1249F, -0.0766F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.23F, 0.5079F, -0.8155F, 1.0285F, -1.4212F, 0.5216F));

		PartDefinition neck6 = neck5.addOrReplaceChild("neck6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.5955F, -4.8449F, 0.479F, 0.0F, 0.0F));

		PartDefinition cube_r113 = neck6.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(98, 37).addBox(0.6F, -1.0F, 0.0F, 0.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2523F, -2.9701F, 0.2094F, 0.0F, 0.0F));

		PartDefinition cube_r114 = neck6.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(84, 14).addBox(0.1F, -1.0F, -0.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, 0.8012F, -3.3445F, 0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r115 = neck6.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(103, 97).mirror().addBox(-1.8852F, -0.1989F, -0.7454F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1F, 0.2616F, -1.776F, 0.8036F, 1.3332F, -0.7448F));

		PartDefinition cube_r116 = neck6.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(103, 97).addBox(-1.1148F, -0.1989F, -0.7454F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1F, 0.2616F, -1.776F, 0.8036F, -1.3332F, 0.7448F));

		PartDefinition head1 = neck6.addOrReplaceChild("head1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.52F, 0.0964F, -3.5777F, 0.6221F, 0.0918F, 0.0935F));

		PartDefinition cube_r117 = head1.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(126, 105).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.08F, 0.3724F, -9.3564F, -2.0595F, 0.0F, 0.0F));

		PartDefinition cube_r118 = head1.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(120, 81).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.08F, -0.1004F, -8.987F, -0.6632F, 0.0F, 0.0F));

		PartDefinition cube_r119 = head1.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(120, 84).addBox(-0.5F, -0.9013F, -0.496F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.08F, 0.2815F, -8.3286F, 0.6458F, 0.0F, 0.0F));

		PartDefinition cube_r120 = head1.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(107, 0).addBox(-0.5F, -0.8776F, -0.0579F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.08F, 0.2815F, -8.3286F, 0.2967F, 0.0F, 0.0F));

		PartDefinition cube_r121 = head1.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(23, 121).addBox(-0.92F, -0.2965F, -2.8434F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.5F, -1.5224F, -5.3345F, 0.3971F, 0.0F, 0.0F));

		PartDefinition cube_r122 = head1.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(100, 45).addBox(-0.5F, -1.0F, -2.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.42F, -1.9216F, -4.3984F, 3.0412F, 0.0F, 0.0F));

		PartDefinition cube_r123 = head1.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(114, 122).addBox(0.0F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.42F, -1.7609F, -5.3853F, 1.7322F, 0.0F, 0.0F));

		PartDefinition cube_r124 = head1.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(108, 83).addBox(-0.42F, 0.0285F, -0.0434F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.9832F, -7.181F, 0.4232F, 0.0F, 0.0F));

		PartDefinition cube_r125 = head1.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(28, 123).addBox(-0.5F, 0.0F, 0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.01F))
				.texOffs(5, 123).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(0.08F, -1.6825F, -0.2359F, -0.6458F, 0.0F, 0.0F));

		PartDefinition cube_r126 = head1.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(0, 123).addBox(0.0F, -0.3F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.016F))
				.texOffs(103, 67).addBox(-0.5F, 0.0F, 0.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(-0.42F, -1.693F, -0.5357F, -1.6057F, 0.0F, 0.0F));

		PartDefinition jaw1 = head1.addOrReplaceChild("jaw1", CubeListBuilder.create(), PartPose.offset(0.0F, 1.5114F, -1.331F));

		PartDefinition cube_r127 = jaw1.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(58, 108).mirror().addBox(-0.4875F, -0.7867F, -1.1239F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-1.1525F, 0.4816F, 0.2081F, 0.0F, -0.0698F, 0.0F));

		PartDefinition cube_r128 = jaw1.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(124, 55).mirror().addBox(-0.4875F, -0.8826F, -1.0085F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.1525F, 0.4816F, 0.2081F, 0.4363F, -0.0698F, 0.0F));

		PartDefinition cube_r129 = jaw1.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(124, 62).mirror().addBox(-0.4875F, -1.6114F, -0.1528F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.1525F, 0.4816F, 0.2081F, 1.9635F, -0.0698F, 0.0F));

		PartDefinition cube_r130 = jaw1.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(124, 65).mirror().addBox(-0.4875F, -0.276F, 1.2101F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.1525F, 0.4816F, 0.2081F, -2.8362F, -0.0698F, 0.0F));

		PartDefinition cube_r131 = jaw1.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(124, 68).mirror().addBox(-0.4875F, -0.384F, -3.3779F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.1525F, 0.4816F, 0.2081F, 0.1745F, -0.0698F, 0.0F));

		PartDefinition cube_r132 = jaw1.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(71, 124).mirror().addBox(-0.4875F, 1.8101F, -0.724F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.1525F, 0.4816F, 0.2081F, -1.2654F, -0.0698F, 0.0F));

		PartDefinition cube_r133 = jaw1.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(126, 29).mirror().addBox(-0.4875F, -3.9779F, -0.616F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.1525F, 0.4816F, 0.2081F, 1.7453F, -0.0698F, 0.0F));

		PartDefinition cube_r134 = jaw1.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(124, 71).mirror().addBox(-0.4875F, -0.9437F, 3.4273F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.1525F, 0.4816F, 0.2081F, -3.0543F, -0.0698F, 0.0F));

		PartDefinition cube_r135 = jaw1.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(76, 124).mirror().addBox(-0.1017F, -0.1371F, 0.318F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(125, 81).mirror().addBox(-0.1267F, 0.3436F, 0.029F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.205F)).mirror(false), PartPose.offsetAndRotation(-1.2525F, 0.4816F, -3.8919F, -1.5708F, -0.2094F, 0.0F));

		PartDefinition cube_r136 = jaw1.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(109, 28).mirror().addBox(-0.1017F, 0.3802F, -2.3626F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.2525F, 0.4816F, -3.8919F, -0.0873F, -0.2094F, 0.0F));

		PartDefinition cube_r137 = jaw1.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(124, 78).mirror().addBox(-0.1017F, 1.1275F, 0.2105F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.2525F, 0.4816F, -3.8919F, -1.5272F, -0.2094F, 0.0F));

		PartDefinition cube_r138 = jaw1.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(81, 124).mirror().addBox(-0.1017F, -1.126F, 1.7436F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(125, 84).mirror().addBox(-0.1267F, -0.9784F, -0.1862F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.2525F, 0.4816F, -3.8919F, -3.0543F, -0.2094F, 0.0F));

		PartDefinition cube_r139 = jaw1.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(124, 93).mirror().addBox(-0.1017F, -3.2436F, -1.126F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(116, 27).mirror().addBox(-0.1017F, -3.2436F, -0.626F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(119, 124).mirror().addBox(-0.1017F, -0.9436F, -0.626F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(124, 123).mirror().addBox(-0.1267F, -0.9436F, -0.476F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.2525F, 0.4816F, -3.8919F, 1.6581F, -0.2094F, 0.0F));

		PartDefinition cube_r140 = jaw1.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(101, 119).mirror().addBox(-0.1017F, -2.4268F, 2.0721F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(119, 110).mirror().addBox(-0.1017F, -2.4268F, 2.3721F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.2525F, 0.4816F, -3.8919F, 2.7489F, -0.2094F, 0.0F));

		PartDefinition cube_r141 = jaw1.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(109, 32).mirror().addBox(-0.4875F, -0.5816F, -2.5881F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.1525F, 0.4816F, 0.2081F, -0.2531F, -0.0698F, 0.0F));

		PartDefinition cube_r142 = jaw1.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(105, 124).mirror().addBox(-0.4875F, 2.0079F, -1.1867F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.1525F, 0.4816F, 0.2081F, -1.5621F, -0.0698F, 0.0F));

		PartDefinition cube_r143 = jaw1.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(109, 42).mirror().addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.9007F, -0.0308F, -3.2137F, -2.9496F, -0.0698F, 0.0F));

		PartDefinition cube_r144 = jaw1.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(124, 108).mirror().addBox(-0.1017F, -0.1019F, 0.3084F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(96, 128).mirror().addBox(-0.1017F, -0.1019F, -0.2916F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.2525F, 0.4816F, -3.8919F, -3.002F, -0.2094F, 0.0F));

		PartDefinition cube_r145 = jaw1.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(124, 111).mirror().addBox(-0.1017F, 0.9127F, -0.8011F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.2525F, 0.4816F, -3.8919F, -1.5184F, -0.2094F, 0.0F));

		PartDefinition cube_r146 = jaw1.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(124, 114).mirror().addBox(-0.1017F, 0.0195F, 1.4196F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.2525F, 0.4816F, -3.8919F, -2.9583F, -0.2094F, 0.0F));

		PartDefinition cube_r147 = jaw1.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(124, 117).mirror().addBox(-0.1017F, -2.6705F, 0.649F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.2525F, 0.4816F, -3.8919F, 2.0595F, -0.2094F, 0.0F));

		PartDefinition cube_r148 = jaw1.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(119, 118).mirror().addBox(-0.1017F, -1.8588F, -3.1348F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(5, 120).mirror().addBox(-0.1017F, -1.8588F, -3.4348F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-1.2525F, 0.4816F, -3.8919F, 0.576F, -0.2094F, 0.0F));

		PartDefinition cube_r149 = jaw1.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(14, 111).mirror().addBox(-0.4875F, -4.4111F, -0.2702F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(5, 126).mirror().addBox(-0.5125F, -4.4111F, -0.1201F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(126, 6).mirror().addBox(-0.5125F, -4.4111F, -0.6201F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.1525F, 0.4816F, 0.2081F, 1.6581F, -0.0698F, 0.0F));

		PartDefinition cube_r150 = jaw1.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(38, 126).mirror().addBox(-0.5125F, -3.8566F, -0.4375F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(124, 120).mirror().addBox(-0.5125F, -3.2566F, -0.4375F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(127, 46).mirror().addBox(-0.5125F, -2.6566F, -0.4375F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.1525F, 0.4816F, 0.2081F, 1.5708F, -0.0698F, 0.0F));

		PartDefinition cube_r151 = jaw1.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(124, 126).mirror().addBox(-0.5125F, -3.7124F, 0.7276F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-1.1525F, 0.4816F, 0.2081F, 2.0333F, -0.0698F, 0.0F));

		PartDefinition cube_r152 = jaw1.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(10, 127).mirror().addBox(-0.5125F, -3.2139F, -1.4467F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.1525F, 0.4816F, 0.2081F, 1.309F, -0.0698F, 0.0F));

		PartDefinition cube_r153 = jaw1.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(15, 127).mirror().addBox(-0.5125F, -1.5116F, -2.822F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(20, 127).mirror().addBox(-0.5125F, -1.5116F, -2.622F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.1525F, 0.4816F, 0.2081F, 0.48F, -0.0698F, 0.0F));

		PartDefinition cube_r154 = jaw1.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(125, 12).mirror().addBox(-0.1267F, -0.5876F, -1.5125F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(125, 15).mirror().addBox(-0.1267F, -0.5876F, -1.9125F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.2525F, 0.4816F, -3.8919F, 0.1745F, -0.2094F, 0.0F));

		PartDefinition cube_r155 = jaw1.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(62, 125).mirror().addBox(-0.1267F, 0.5136F, -1.3191F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.2525F, 0.4816F, -3.8919F, -0.5672F, -0.2094F, 0.0F));

		PartDefinition cube_r156 = jaw1.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(71, 124).addBox(-0.5125F, 1.8101F, -0.724F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.3125F, 0.4816F, 0.2081F, -1.2654F, 0.0698F, 0.0F));

		PartDefinition cube_r157 = jaw1.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(119, 110).addBox(-0.8983F, -2.4268F, 2.3721F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(101, 119).addBox(-0.8983F, -2.4268F, 2.0721F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.4125F, 0.4816F, -3.8919F, 2.7489F, 0.2094F, 0.0F));

		PartDefinition cube_r158 = jaw1.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(119, 124).addBox(-0.8983F, -0.9436F, -0.626F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(124, 123).addBox(-0.8733F, -0.9436F, -0.476F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(116, 27).addBox(-0.8983F, -3.2436F, -0.626F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.198F))
				.texOffs(124, 93).addBox(-0.8983F, -3.2436F, -1.126F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.4125F, 0.4816F, -3.8919F, 1.6581F, 0.2094F, 0.0F));

		PartDefinition cube_r159 = jaw1.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(126, 6).addBox(-0.4875F, -4.4111F, -0.6201F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(5, 126).addBox(-0.4875F, -4.4111F, -0.1201F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(14, 111).addBox(-0.5125F, -4.4111F, -0.2702F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(1.3125F, 0.4816F, 0.2081F, 1.6581F, 0.0698F, 0.0F));

		PartDefinition cube_r160 = jaw1.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(127, 46).addBox(-0.4875F, -2.6566F, -0.4375F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(124, 120).addBox(-0.4875F, -3.2566F, -0.4375F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F))
				.texOffs(38, 126).addBox(-0.4875F, -3.8566F, -0.4375F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.3125F, 0.4816F, 0.2081F, 1.5708F, 0.0698F, 0.0F));

		PartDefinition cube_r161 = jaw1.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(20, 127).addBox(-0.4875F, -1.5116F, -2.622F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(15, 127).addBox(-0.4875F, -1.5116F, -2.822F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.3125F, 0.4816F, 0.2081F, 0.48F, 0.0698F, 0.0F));

		PartDefinition cube_r162 = jaw1.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(10, 127).addBox(-0.4875F, -3.2139F, -1.4467F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.3125F, 0.4816F, 0.2081F, 1.309F, 0.0698F, 0.0F));

		PartDefinition cube_r163 = jaw1.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(124, 126).addBox(-0.4875F, -3.7124F, 0.7276F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(1.3125F, 0.4816F, 0.2081F, 2.0333F, 0.0698F, 0.0F));

		PartDefinition cube_r164 = jaw1.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(125, 84).addBox(-0.8733F, -0.9784F, -0.1862F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(81, 124).addBox(-0.8983F, -1.126F, 1.7436F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.4125F, 0.4816F, -3.8919F, -3.0543F, 0.2094F, 0.0F));

		PartDefinition cube_r165 = jaw1.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(125, 81).addBox(-0.8733F, 0.3436F, 0.029F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.205F))
				.texOffs(76, 124).addBox(-0.8983F, -0.1371F, 0.318F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.4125F, 0.4816F, -3.8919F, -1.5708F, 0.2094F, 0.0F));

		PartDefinition cube_r166 = jaw1.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(62, 125).addBox(-0.8733F, 0.5136F, -1.3191F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.4125F, 0.4816F, -3.8919F, -0.5672F, 0.2094F, 0.0F));

		PartDefinition cube_r167 = jaw1.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(125, 15).addBox(-0.8733F, -0.5876F, -1.9125F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(125, 12).addBox(-0.8733F, -0.5876F, -1.5125F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(1.4125F, 0.4816F, -3.8919F, 0.1745F, 0.2094F, 0.0F));

		PartDefinition cube_r168 = jaw1.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(124, 78).addBox(-0.8983F, 1.1275F, 0.2105F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.4125F, 0.4816F, -3.8919F, -1.5272F, 0.2094F, 0.0F));

		PartDefinition cube_r169 = jaw1.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(109, 28).addBox(-0.8983F, 0.3802F, -2.3626F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.4125F, 0.4816F, -3.8919F, -0.0873F, 0.2094F, 0.0F));

		PartDefinition cube_r170 = jaw1.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(124, 71).addBox(-0.5125F, -0.9437F, 3.4273F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.3125F, 0.4816F, 0.2081F, -3.0543F, 0.0698F, 0.0F));

		PartDefinition cube_r171 = jaw1.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(126, 29).addBox(-0.5125F, -3.9779F, -0.616F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.3125F, 0.4816F, 0.2081F, 1.7453F, 0.0698F, 0.0F));

		PartDefinition cube_r172 = jaw1.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(124, 68).addBox(-0.5125F, -0.384F, -3.3779F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.3125F, 0.4816F, 0.2081F, 0.1745F, 0.0698F, 0.0F));

		PartDefinition cube_r173 = jaw1.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(124, 65).addBox(-0.5125F, -0.276F, 1.2101F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.3125F, 0.4816F, 0.2081F, -2.8362F, 0.0698F, 0.0F));

		PartDefinition cube_r174 = jaw1.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(124, 62).addBox(-0.5125F, -1.6114F, -0.1528F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.3125F, 0.4816F, 0.2081F, 1.9635F, 0.0698F, 0.0F));

		PartDefinition cube_r175 = jaw1.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(124, 55).addBox(-0.5125F, -0.8826F, -1.0085F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.3125F, 0.4816F, 0.2081F, 0.4363F, 0.0698F, 0.0F));

		PartDefinition cube_r176 = jaw1.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(5, 120).addBox(-0.8983F, -1.8588F, -3.4348F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F))
				.texOffs(119, 118).addBox(-0.8983F, -1.8588F, -3.1348F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.4125F, 0.4816F, -3.8919F, 0.576F, 0.2094F, 0.0F));

		PartDefinition cube_r177 = jaw1.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(124, 117).addBox(-0.8983F, -2.6705F, 0.649F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.4125F, 0.4816F, -3.8919F, 2.0595F, 0.2094F, 0.0F));

		PartDefinition cube_r178 = jaw1.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(124, 114).addBox(-0.8983F, 0.0195F, 1.4196F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.4125F, 0.4816F, -3.8919F, -2.9583F, 0.2094F, 0.0F));

		PartDefinition cube_r179 = jaw1.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(124, 111).addBox(-0.8983F, 0.9127F, -0.8011F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.4125F, 0.4816F, -3.8919F, -1.5184F, 0.2094F, 0.0F));

		PartDefinition cube_r180 = jaw1.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(96, 128).addBox(-0.8983F, -0.1019F, -0.2916F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(124, 108).addBox(-0.8983F, -0.1019F, 0.3084F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.4125F, 0.4816F, -3.8919F, -3.002F, 0.2094F, 0.0F));

		PartDefinition cube_r181 = jaw1.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(109, 42).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.0607F, -0.0308F, -3.2137F, -2.9496F, 0.0698F, 0.0F));

		PartDefinition cube_r182 = jaw1.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(105, 124).addBox(-0.5125F, 2.0079F, -1.1867F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.3125F, 0.4816F, 0.2081F, -1.5621F, 0.0698F, 0.0F));

		PartDefinition cube_r183 = jaw1.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(109, 32).addBox(-0.5125F, -0.5816F, -2.5881F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.3125F, 0.4816F, 0.2081F, -0.2531F, 0.0698F, 0.0F));

		PartDefinition cube_r184 = jaw1.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(58, 108).addBox(-0.5125F, -0.7867F, -1.1239F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(1.3125F, 0.4816F, 0.2081F, 0.0F, 0.0698F, 0.0F));

		PartDefinition leftFace = head1.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offsetAndRotation(0.441F, -0.2862F, 0.0088F, 0.0F, -0.0742F, 0.0F));

		PartDefinition cube_r185 = leftFace.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(18, 121).addBox(-0.2F, -0.5F, -1.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(10, 121).addBox(-0.2F, -0.5F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.704F, -0.0134F, 0.6152F, -1.4026F, 0.7101F, -0.9796F));

		PartDefinition cube_r186 = leftFace.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(121, 3).addBox(-0.425F, -0.55F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(121, 0).addBox(-0.425F, -0.25F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.929F, -0.1164F, 0.4366F, -0.7679F, 0.0F, 0.0F));

		PartDefinition cube_r187 = leftFace.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(120, 99).addBox(-0.7954F, -1.8522F, -2.7669F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.7346F, 0.7048F, -4.8251F, -2.4696F, 0.1309F, 0.0F));

		PartDefinition cube_r188 = leftFace.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(126, 0).addBox(-0.7954F, -1.3399F, 0.2435F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.7346F, 0.7048F, -4.8251F, -0.1833F, 0.1309F, 0.0F));

		PartDefinition cube_r189 = leftFace.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(119, 55).addBox(-0.7954F, -2.6928F, -1.4201F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.7346F, 0.7048F, -4.8251F, -1.8413F, 0.1309F, 0.0F));

		PartDefinition cube_r190 = leftFace.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(44, 108).addBox(-0.7954F, 1.9927F, -1.9496F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.208F)), PartPose.offsetAndRotation(0.7346F, 0.7048F, -4.8251F, 2.2864F, 0.1309F, 0.0F));

		PartDefinition cube_r191 = leftFace.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(121, 9).addBox(-0.7438F, -3.2981F, 2.7454F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(121, 6).addBox(-0.7438F, -3.0981F, 2.7454F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.7346F, 0.7048F, -4.8251F, -0.5486F, 0.1135F, -0.0217F));

		PartDefinition cube_r192 = leftFace.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(91, 126).addBox(-0.7438F, -3.9395F, -2.9585F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F))
				.texOffs(126, 74).addBox(-0.7438F, -3.9395F, -2.7585F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.7346F, 0.7048F, -4.8251F, -1.9885F, 0.1135F, -0.0217F));

		PartDefinition cube_r193 = leftFace.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(126, 58).addBox(-0.7438F, 2.4755F, -2.6342F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.7346F, 0.7048F, -4.8251F, 2.2439F, 0.1135F, -0.0217F));

		PartDefinition cube_r194 = leftFace.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(5, 129).addBox(-0.7438F, 3.0393F, -0.6264F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.7346F, 0.7048F, -4.8251F, 1.5894F, 0.1135F, -0.0217F));

		PartDefinition cube_r195 = leftFace.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(86, 125).addBox(-0.7438F, 2.4151F, 1.9412F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.7346F, 0.7048F, -4.8251F, 0.8913F, 0.1135F, -0.0217F));

		PartDefinition cube_r196 = leftFace.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(119, 36).addBox(-0.7954F, 0.4079F, 2.2464F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.7346F, 0.7048F, -4.8251F, 0.8901F, 0.1309F, 0.0F));

		PartDefinition cube_r197 = leftFace.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(120, 96).addBox(-0.7954F, -1.5544F, 2.886F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.7346F, 0.7048F, -4.8251F, 0.0611F, 0.1309F, 0.0F));

		PartDefinition cube_r198 = leftFace.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(126, 9).addBox(-0.7954F, -3.1034F, 1.8441F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.7346F, 0.7048F, -4.8251F, -0.4189F, 0.1309F, 0.0F));

		PartDefinition cube_r199 = leftFace.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(107, 20).addBox(-0.7954F, -2.7172F, -2.7043F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.7346F, 0.7048F, -4.8251F, -1.8151F, 0.1309F, 0.0F));

		PartDefinition cube_r200 = leftFace.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(0, 126).addBox(-0.7954F, 1.1228F, -2.7001F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.7346F, 0.7048F, -4.8251F, -3.1241F, 0.1309F, 0.0F));

		PartDefinition cube_r201 = leftFace.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(92, 120).addBox(-0.7954F, 1.533F, 0.5655F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.7346F, 0.7048F, -4.8251F, 1.85F, 0.1309F, 0.0F));

		PartDefinition cube_r202 = leftFace.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(57, 126).addBox(-0.7954F, -0.7052F, 1.3477F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(52, 126).addBox(-0.7954F, -0.7052F, 0.7727F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.7346F, 0.7048F, -4.8251F, 0.7156F, 0.1309F, 0.0F));

		PartDefinition cube_r203 = leftFace.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(129, 25).addBox(-0.6915F, 0.1617F, 0.1978F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.6346F, 0.7048F, -4.8251F, -3.0384F, 0.2356F, -0.0221F));

		PartDefinition cube_r204 = leftFace.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(129, 35).addBox(-0.6915F, 0.5816F, -0.082F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.6346F, 0.7048F, -4.8251F, -2.5585F, 0.2356F, -0.0221F));

		PartDefinition cube_r205 = leftFace.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(110, 125).addBox(-0.5927F, -2.4881F, -2.5872F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(125, 99).addBox(-0.5927F, -2.4881F, -2.1872F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.296F))
				.texOffs(112, 36).addBox(-0.5927F, -2.4881F, -1.7872F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.6346F, 0.7048F, -4.8251F, 0.4959F, 0.2356F, -0.0221F));

		PartDefinition cube_r206 = leftFace.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(125, 87).addBox(-0.5927F, -0.0094F, -2.6432F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.6346F, 0.7048F, -4.8251F, -0.8131F, 0.2356F, -0.0221F));

		PartDefinition cube_r207 = leftFace.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(97, 125).addBox(-0.5927F, 1.8276F, -1.8485F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.6346F, 0.7048F, -4.8251F, -1.3455F, 0.2356F, -0.0221F));

		PartDefinition cube_r208 = leftFace.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(125, 96).addBox(-0.5927F, 1.6005F, -1.5777F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.6346F, 0.7048F, -4.8251F, -1.4676F, 0.2356F, -0.0221F));

		PartDefinition cube_r209 = leftFace.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(127, 43).addBox(-0.5927F, 1.7421F, -0.2394F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F))
				.texOffs(129, 32).addBox(-0.6915F, 0.7556F, -0.7331F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.6346F, 0.7048F, -4.8251F, -2.1221F, 0.2356F, -0.0221F));

		PartDefinition cube_r210 = leftFace.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(25, 129).addBox(-0.6915F, -0.8407F, -1.8439F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F))
				.texOffs(107, 128).addBox(-0.6915F, -0.8407F, -1.5189F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.6346F, 0.7048F, -4.8251F, -0.8568F, 0.2356F, -0.0221F));

		PartDefinition cube_r211 = leftFace.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(129, 18).addBox(-0.6915F, -1.1564F, -0.6875F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.6346F, 0.7048F, -4.8251F, 0.1032F, 0.2356F, -0.0221F));

		PartDefinition cube_r212 = leftFace.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(106, 16).addBox(-0.7954F, -0.9988F, 0.5178F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.7346F, 0.7048F, -4.8251F, 0.3665F, 0.1309F, 0.0F));

		PartDefinition cube_r213 = leftFace.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(87, 119).addBox(-1.1339F, 0.3797F, -2.6126F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.15F))
				.texOffs(119, 78).addBox(-0.9089F, 0.3797F, -2.6126F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F)), PartPose.offsetAndRotation(0.7346F, 0.7048F, -4.8251F, -3.0281F, 0.1396F, 0.0F));

		PartDefinition cube_r214 = leftFace.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(0, 129).addBox(-0.9938F, -3.4108F, -0.0732F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7346F, 0.7048F, -4.8251F, -1.4932F, 0.1206F, -0.0219F));

		PartDefinition cube_r215 = leftFace.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(109, 4).addBox(-0.9938F, -1.7323F, 0.4769F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(0.7346F, 0.7048F, -4.8251F, -0.5769F, 0.1206F, -0.0219F));

		PartDefinition cube_r216 = leftFace.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(111, 12).addBox(-0.525F, -0.6016F, -0.8329F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.6147F, 0.7834F, -8.5996F, 0.679F, 0.3747F, 0.0293F));

		PartDefinition cube_r217 = leftFace.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(102, 106).addBox(-0.5F, -0.3442F, -1.1182F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.6147F, 0.7834F, -8.5996F, 0.3152F, 0.4085F, 0.0592F));

		PartDefinition cube_r218 = leftFace.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(31, 108).addBox(-0.8951F, -0.8531F, -1.8568F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.6346F, 0.7048F, -4.8251F, -1.208F, 0.2428F, -0.0268F));

		PartDefinition cube_r219 = leftFace.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(39, 120).addBox(-1.8951F, 1.6525F, -1.0106F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F))
				.texOffs(39, 120).addBox(-0.8951F, 1.6525F, -1.0106F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(0.6346F, 0.7048F, -4.8251F, -1.557F, 0.2428F, -0.0268F));

		PartDefinition cube_r220 = leftFace.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(119, 113).addBox(-1.8951F, -1.1546F, -1.6453F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(119, 113).addBox(-0.8951F, -1.1546F, -1.6453F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6346F, 0.7048F, -4.8251F, 0.101F, 0.2428F, -0.0268F));

		PartDefinition cube_r221 = leftFace.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(62, 128).addBox(-1.8951F, -0.8625F, 0.0027F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F))
				.texOffs(62, 128).addBox(-0.8951F, -0.8625F, 0.0027F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(0.6346F, 0.7048F, -4.8251F, 1.4711F, 0.2428F, -0.0268F));

		PartDefinition cube_r222 = leftFace.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(77, 114).addBox(-0.9313F, -0.1071F, -2.1817F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6346F, 0.7048F, -4.8251F, -1.1466F, 0.2442F, 0.0013F));

		PartDefinition cube_r223 = leftFace.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(82, 128).addBox(-0.9313F, -2.1313F, -0.5068F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(0.6346F, 0.7048F, -4.8251F, 0.1362F, 0.2442F, 0.0013F));

		PartDefinition cube_r224 = leftFace.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(114, 24).addBox(-1.5F, -0.5F, -0.4F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(0.7396F, -0.0538F, -0.466F, 0.9514F, 0.1221F, 0.0055F));

		PartDefinition cube_r225 = leftFace.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(114, 0).addBox(-1.5F, -0.75F, -0.275F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(0.6869F, -0.4419F, -0.9129F, 0.4715F, 0.1221F, 0.0055F));

		PartDefinition cube_r226 = leftFace.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(37, 82).addBox(-1.03F, -2.1793F, 0.1667F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.7346F, 0.7048F, -4.8251F, -0.0085F, 0.1221F, 0.0055F));

		PartDefinition cube_r227 = leftFace.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(124, 52).addBox(-0.5F, -0.9F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7208F, 0.3951F, -0.7793F, -1.1441F, 0.1206F, -0.0219F));

		PartDefinition cube_r228 = leftFace.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(57, 119).addBox(-1.0F, -2.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0097F, -1.4934F, -5.2964F, 1.9857F, 0.2501F, -0.0217F));

		PartDefinition cube_r229 = leftFace.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(33, 127).addBox(-1.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2075F, -1.6354F, -4.4346F, 1.7239F, 0.2501F, -0.0217F));

		PartDefinition cube_r230 = leftFace.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(119, 19).addBox(-0.3F, -1.0F, -0.6F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.7069F, 1.1605F, -1.0323F, -0.3587F, 0.1206F, -0.0219F));

		PartDefinition cube_r231 = leftFace.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(116, 32).addBox(-0.9938F, -3.0117F, 2.9891F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(0.7346F, 0.7048F, -4.8251F, -0.446F, 0.1206F, -0.0219F));

		PartDefinition cube_r232 = leftFace.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(82, 72).addBox(-1.9938F, -1.9966F, -0.0781F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.005F))
				.texOffs(82, 72).addBox(-0.9938F, -1.9966F, -0.0781F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.7346F, 0.7048F, -4.8251F, -0.1842F, 0.1206F, -0.0219F));

		PartDefinition rightFace = head1.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.281F, -0.2862F, 0.0088F, 0.0F, 0.0742F, 0.0F));

		PartDefinition cube_r233 = rightFace.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(18, 121).mirror().addBox(-0.8F, -0.5F, -1.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(10, 121).mirror().addBox(-0.8F, -0.5F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.704F, -0.0134F, 0.6152F, -1.4026F, -0.7101F, 0.9796F));

		PartDefinition cube_r234 = rightFace.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(121, 3).mirror().addBox(-0.575F, -0.55F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(121, 0).mirror().addBox(-0.575F, -0.25F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.929F, -0.1164F, 0.4366F, -0.7679F, 0.0F, 0.0F));

		PartDefinition cube_r235 = rightFace.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(120, 99).mirror().addBox(-0.2046F, -1.8522F, -2.7669F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.7346F, 0.7048F, -4.8251F, -2.4696F, -0.1309F, 0.0F));

		PartDefinition cube_r236 = rightFace.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(126, 0).mirror().addBox(-0.2046F, -1.3399F, 0.2435F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.7346F, 0.7048F, -4.8251F, -0.1833F, -0.1309F, 0.0F));

		PartDefinition cube_r237 = rightFace.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(119, 55).mirror().addBox(-0.2046F, -2.6928F, -1.4201F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.7346F, 0.7048F, -4.8251F, -1.8413F, -0.1309F, 0.0F));

		PartDefinition cube_r238 = rightFace.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(44, 108).mirror().addBox(-0.2046F, 1.9927F, -1.9496F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.208F)).mirror(false), PartPose.offsetAndRotation(-0.7346F, 0.7048F, -4.8251F, 2.2864F, -0.1309F, 0.0F));

		PartDefinition cube_r239 = rightFace.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(121, 9).mirror().addBox(-0.2562F, -3.2981F, 2.7454F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(121, 6).mirror().addBox(-0.2562F, -3.0981F, 2.7454F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.7346F, 0.7048F, -4.8251F, -0.5486F, -0.1135F, 0.0217F));

		PartDefinition cube_r240 = rightFace.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(91, 126).mirror().addBox(-0.2562F, -3.9395F, -2.9585F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false)
				.texOffs(126, 74).mirror().addBox(-0.2562F, -3.9395F, -2.7585F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.7346F, 0.7048F, -4.8251F, -1.9885F, -0.1135F, 0.0217F));

		PartDefinition cube_r241 = rightFace.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(126, 58).mirror().addBox(-0.2562F, 2.4755F, -2.6342F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.7346F, 0.7048F, -4.8251F, 2.2439F, -0.1135F, 0.0217F));

		PartDefinition cube_r242 = rightFace.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(5, 129).mirror().addBox(-0.2562F, 3.0393F, -0.6264F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.7346F, 0.7048F, -4.8251F, 1.5894F, -0.1135F, 0.0217F));

		PartDefinition cube_r243 = rightFace.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(86, 125).mirror().addBox(-0.2562F, 2.4151F, 1.9412F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.7346F, 0.7048F, -4.8251F, 0.8913F, -0.1135F, 0.0217F));

		PartDefinition cube_r244 = rightFace.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(119, 36).mirror().addBox(-0.2046F, 0.4079F, 2.2464F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.7346F, 0.7048F, -4.8251F, 0.8901F, -0.1309F, 0.0F));

		PartDefinition cube_r245 = rightFace.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(120, 96).mirror().addBox(-0.2046F, -1.5544F, 2.886F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.7346F, 0.7048F, -4.8251F, 0.0611F, -0.1309F, 0.0F));

		PartDefinition cube_r246 = rightFace.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(126, 9).mirror().addBox(-0.2046F, -3.1034F, 1.8441F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.7346F, 0.7048F, -4.8251F, -0.4189F, -0.1309F, 0.0F));

		PartDefinition cube_r247 = rightFace.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(107, 20).mirror().addBox(-0.2046F, -2.7172F, -2.7043F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.7346F, 0.7048F, -4.8251F, -1.8151F, -0.1309F, 0.0F));

		PartDefinition cube_r248 = rightFace.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(0, 126).mirror().addBox(-0.2046F, 1.1228F, -2.7001F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.7346F, 0.7048F, -4.8251F, -3.1241F, -0.1309F, 0.0F));

		PartDefinition cube_r249 = rightFace.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(92, 120).mirror().addBox(-0.2046F, 1.533F, 0.5655F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.7346F, 0.7048F, -4.8251F, 1.85F, -0.1309F, 0.0F));

		PartDefinition cube_r250 = rightFace.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(57, 126).mirror().addBox(-0.2046F, -0.7052F, 1.3477F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(52, 126).mirror().addBox(-0.2046F, -0.7052F, 0.7727F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.7346F, 0.7048F, -4.8251F, 0.7156F, -0.1309F, 0.0F));

		PartDefinition cube_r251 = rightFace.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(129, 25).mirror().addBox(-0.3085F, 0.1617F, 0.1978F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.6346F, 0.7048F, -4.8251F, -3.0384F, -0.2356F, 0.0221F));

		PartDefinition cube_r252 = rightFace.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(129, 35).mirror().addBox(-0.3085F, 0.5816F, -0.082F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.6346F, 0.7048F, -4.8251F, -2.5585F, -0.2356F, 0.0221F));

		PartDefinition cube_r253 = rightFace.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(110, 125).mirror().addBox(-0.4073F, -2.4881F, -2.5872F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(125, 99).mirror().addBox(-0.4073F, -2.4881F, -2.1872F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.296F)).mirror(false)
				.texOffs(112, 36).mirror().addBox(-0.4073F, -2.4881F, -1.7872F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.6346F, 0.7048F, -4.8251F, 0.4959F, -0.2356F, 0.0221F));

		PartDefinition cube_r254 = rightFace.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(125, 87).mirror().addBox(-0.4073F, -0.0094F, -2.6432F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.6346F, 0.7048F, -4.8251F, -0.8131F, -0.2356F, 0.0221F));

		PartDefinition cube_r255 = rightFace.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(97, 125).mirror().addBox(-0.4073F, 1.8276F, -1.8485F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.6346F, 0.7048F, -4.8251F, -1.3455F, -0.2356F, 0.0221F));

		PartDefinition cube_r256 = rightFace.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(125, 96).mirror().addBox(-0.4073F, 1.6005F, -1.5777F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.6346F, 0.7048F, -4.8251F, -1.4676F, -0.2356F, 0.0221F));

		PartDefinition cube_r257 = rightFace.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(127, 43).mirror().addBox(-0.4073F, 1.7421F, -0.2394F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false)
				.texOffs(129, 32).mirror().addBox(-0.3085F, 0.7556F, -0.7331F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.6346F, 0.7048F, -4.8251F, -2.1221F, -0.2356F, 0.0221F));

		PartDefinition cube_r258 = rightFace.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(25, 129).mirror().addBox(-0.3085F, -0.8407F, -1.8439F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false)
				.texOffs(107, 128).mirror().addBox(-0.3085F, -0.8407F, -1.5189F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.6346F, 0.7048F, -4.8251F, -0.8568F, -0.2356F, 0.0221F));

		PartDefinition cube_r259 = rightFace.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(129, 18).mirror().addBox(-0.3085F, -1.1564F, -0.6875F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.6346F, 0.7048F, -4.8251F, 0.1032F, -0.2356F, 0.0221F));

		PartDefinition cube_r260 = rightFace.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(106, 16).mirror().addBox(-0.2046F, -0.9988F, 0.5178F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.7346F, 0.7048F, -4.8251F, 0.3665F, -0.1309F, 0.0F));

		PartDefinition cube_r261 = rightFace.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(87, 119).mirror().addBox(0.1339F, 0.3797F, -2.6126F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.15F)).mirror(false)
				.texOffs(119, 78).mirror().addBox(-0.0911F, 0.3797F, -2.6126F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F)).mirror(false), PartPose.offsetAndRotation(-0.7346F, 0.7048F, -4.8251F, -3.0281F, -0.1396F, 0.0F));

		PartDefinition cube_r262 = rightFace.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(0, 129).mirror().addBox(-0.0062F, -3.4108F, -0.0732F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.7346F, 0.7048F, -4.8251F, -1.4932F, -0.1206F, 0.0219F));

		PartDefinition cube_r263 = rightFace.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(109, 4).mirror().addBox(-0.0062F, -1.7323F, 0.4769F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(-0.7346F, 0.7048F, -4.8251F, -0.5769F, -0.1206F, 0.0219F));

		PartDefinition cube_r264 = rightFace.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(111, 12).mirror().addBox(-0.475F, -0.6016F, -0.8329F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.6147F, 0.7834F, -8.5996F, 0.679F, -0.3747F, -0.0293F));

		PartDefinition cube_r265 = rightFace.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(102, 106).mirror().addBox(-0.5F, -0.3442F, -1.1182F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.6147F, 0.7834F, -8.5996F, 0.3152F, -0.4085F, -0.0592F));

		PartDefinition cube_r266 = rightFace.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(31, 108).mirror().addBox(-0.1049F, -0.8531F, -1.8568F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.6346F, 0.7048F, -4.8251F, -1.208F, -0.2428F, 0.0268F));

		PartDefinition cube_r267 = rightFace.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(39, 120).mirror().addBox(0.8951F, 1.6525F, -1.0106F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)).mirror(false)
				.texOffs(39, 120).mirror().addBox(-0.1049F, 1.6525F, -1.0106F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(-0.6346F, 0.7048F, -4.8251F, -1.557F, -0.2428F, 0.0268F));

		PartDefinition cube_r268 = rightFace.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(119, 113).mirror().addBox(0.8951F, -1.1546F, -1.6453F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(119, 113).mirror().addBox(-0.1049F, -1.1546F, -1.6453F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6346F, 0.7048F, -4.8251F, 0.101F, -0.2428F, 0.0268F));

		PartDefinition cube_r269 = rightFace.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(62, 128).mirror().addBox(0.8951F, -0.8625F, 0.0027F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)).mirror(false)
				.texOffs(62, 128).mirror().addBox(-0.1049F, -0.8625F, 0.0027F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(-0.6346F, 0.7048F, -4.8251F, 1.4711F, -0.2428F, 0.0268F));

		PartDefinition cube_r270 = rightFace.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(77, 114).mirror().addBox(-0.0687F, -0.1071F, -2.1817F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6346F, 0.7048F, -4.8251F, -1.1466F, -0.2442F, -0.0013F));

		PartDefinition cube_r271 = rightFace.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(82, 128).mirror().addBox(-0.0687F, -2.1313F, -0.5068F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(-0.6346F, 0.7048F, -4.8251F, 0.1362F, -0.2442F, -0.0013F));

		PartDefinition cube_r272 = rightFace.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(114, 24).mirror().addBox(-0.5F, -0.5F, -0.4F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(-0.7396F, -0.0538F, -0.466F, 0.9514F, -0.1221F, -0.0055F));

		PartDefinition cube_r273 = rightFace.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(114, 0).mirror().addBox(-0.5F, -0.75F, -0.275F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(-0.6869F, -0.4419F, -0.9129F, 0.4715F, -0.1221F, -0.0055F));

		PartDefinition cube_r274 = rightFace.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(37, 82).mirror().addBox(0.03F, -2.1793F, 0.1667F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-0.7346F, 0.7048F, -4.8251F, -0.0085F, -0.1221F, -0.0055F));

		PartDefinition cube_r275 = rightFace.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(124, 52).mirror().addBox(-0.5F, -0.9F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.7208F, 0.3951F, -0.7793F, -1.1441F, -0.1206F, 0.0219F));

		PartDefinition cube_r276 = rightFace.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(57, 119).mirror().addBox(0.0F, -2.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0097F, -1.4934F, -5.2964F, 1.9857F, -0.2501F, 0.0217F));

		PartDefinition cube_r277 = rightFace.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(33, 127).mirror().addBox(0.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2075F, -1.6354F, -4.4346F, 1.7239F, -0.2501F, 0.0217F));

		PartDefinition cube_r278 = rightFace.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(119, 19).mirror().addBox(-0.7F, -1.0F, -0.6F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.7069F, 1.1605F, -1.0323F, -0.3587F, -0.1206F, 0.0219F));

		PartDefinition cube_r279 = rightFace.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(116, 32).mirror().addBox(-0.0062F, -3.0117F, 2.9891F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(-0.7346F, 0.7048F, -4.8251F, -0.446F, -0.1206F, 0.0219F));

		PartDefinition cube_r280 = rightFace.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(82, 72).mirror().addBox(0.9938F, -1.9966F, -0.0781F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.005F)).mirror(false)
				.texOffs(82, 72).mirror().addBox(-0.0062F, -1.9966F, -0.0781F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.7346F, 0.7048F, -4.8251F, -0.1842F, -0.1206F, 0.0219F));

		PartDefinition upperarm2 = chest.addOrReplaceChild("upperarm2", CubeListBuilder.create(), PartPose.offsetAndRotation(4.8767F, 7.3591F, -5.2808F, 0.7438F, 0.243F, -0.0479F));

		PartDefinition cube_r281 = upperarm2.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(72, 127).addBox(-0.5F, -0.4F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F))
				.texOffs(67, 127).addBox(-0.5F, -0.6F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.2493F, 6.0826F, 4.5202F, -0.0947F, -0.0014F, -0.0106F));

		PartDefinition cube_r282 = upperarm2.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(77, 127).addBox(-0.5F, 1.95F, -1.025F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(116, 59).addBox(-0.5F, -0.4F, -1.025F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.2252F, 3.7422F, 4.0342F, 0.5598F, -0.0014F, -0.0106F));

		PartDefinition cube_r283 = upperarm2.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(86, 110).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2F, 0.9778F, 1.1004F, 0.6907F, -0.0014F, -0.0106F));

		PartDefinition cube_r284 = upperarm2.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(49, 112).addBox(-0.5F, -2.7F, -0.3F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.2F, 1.2837F, 1.061F, 0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r285 = upperarm2.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(44, 112).addBox(-0.5F, -2.2F, -0.1F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2F, 0.9149F, 0.6686F, 0.5672F, 0.0F, 0.0F));

		PartDefinition lowerarm2 = upperarm2.addOrReplaceChild("lowerarm2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2532F, 6.7135F, 5.3803F, -0.6603F, 0.3709F, 0.2895F));

		PartDefinition cube_r286 = lowerarm2.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(62, 122).addBox(-0.5F, -1.1F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.296F))
				.texOffs(122, 46).addBox(-0.5F, -1.1F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F))
				.texOffs(122, 43).addBox(-0.5F, -0.7F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.0116F, 0.4441F, -0.3594F, -2.0092F, -0.003F, -0.0332F));

		PartDefinition cube_r287 = lowerarm2.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(100, 122).addBox(-0.5F, -0.9F, -0.475F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(122, 90).addBox(-0.5F, -0.5F, -0.475F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.296F)), PartPose.offsetAndRotation(0.0022F, 0.9397F, 0.5365F, -3.0302F, -0.003F, -0.0332F));

		PartDefinition cube_r288 = lowerarm2.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(87, 122).addBox(-0.5F, -0.7F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(-0.011F, 0.5177F, 0.2688F, -2.5764F, -0.003F, -0.0332F));

		PartDefinition cube_r289 = lowerarm2.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(119, 121).addBox(-0.5F, -0.7F, 0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F))
				.texOffs(106, 121).addBox(-0.5F, -0.7F, 0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F))
				.texOffs(121, 105).addBox(-0.5F, -0.7F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(-0.0366F, -0.236F, 0.4754F, -2.8382F, -0.003F, -0.0332F));

		PartDefinition cube_r290 = lowerarm2.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(121, 102).addBox(-0.5F, -0.3F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.0281F, 0.0473F, 0.7577F, -2.3583F, -0.003F, -0.0332F));

		PartDefinition cube_r291 = lowerarm2.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(82, 121).addBox(-0.5F, -0.3F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(-0.0153F, 0.4378F, 0.8435F, -1.3547F, -0.003F, -0.0332F));

		PartDefinition cube_r292 = lowerarm2.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(71, 121).addBox(-0.5F, -0.7F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.0021F, 0.8376F, 0.8426F, -0.0021F, -0.003F, -0.0332F));

		PartDefinition cube_r293 = lowerarm2.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(121, 59).addBox(-0.5F, -0.7F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.0113F, 1.2358F, 0.8069F, -0.0893F, -0.003F, -0.0332F));

		PartDefinition cube_r294 = lowerarm2.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(36, 113).addBox(-0.5F, -2.7F, -0.7F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.0912F, 3.6249F, 0.5928F, -0.0893F, -0.003F, -0.0332F));

		PartDefinition cube_r295 = lowerarm2.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(39, 106).addBox(-0.5F, -4.6F, -0.3F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.2332F, 7.8047F, -0.4836F, -0.1591F, -0.003F, -0.0332F));

		PartDefinition cube_r296 = lowerarm2.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(44, 121).addBox(-0.5F, -2.1F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(114, 118).addBox(-0.5F, -1.7F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.1F, 1.6787F, -1.295F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r297 = lowerarm2.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(93, 69).addBox(-0.5F, -0.4F, -0.7F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.1F, 1.8005F, -0.7998F, -0.0436F, 0.0F, 0.0F));

		PartDefinition hand4 = lowerarm2.addOrReplaceChild("hand4", CubeListBuilder.create().texOffs(100, 0).addBox(-0.8736F, -0.2769F, -1.1549F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.012F)), PartPose.offsetAndRotation(0.2009F, 8.4518F, -0.6785F, 0.1582F, -0.0699F, 0.2937F));

		PartDefinition upperarm3 = chest.addOrReplaceChild("upperarm3", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.6767F, 7.3591F, -5.2808F, 0.6363F, -0.3492F, -0.0321F));

		PartDefinition cube_r298 = upperarm3.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(115, 127).addBox(-0.5F, -0.4F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F))
				.texOffs(102, 127).addBox(-0.5F, -0.6F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(-0.2493F, 6.0826F, 4.5202F, -0.0947F, 0.0014F, 0.0106F));

		PartDefinition cube_r299 = upperarm3.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(127, 90).addBox(-0.5F, 1.95F, -1.025F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(82, 116).addBox(-0.5F, -0.4F, -1.025F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.2252F, 3.7422F, 4.0342F, 0.5598F, 0.0014F, 0.0106F));

		PartDefinition cube_r300 = upperarm3.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(91, 111).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.2F, 0.9778F, 1.1004F, 0.6907F, 0.0014F, 0.0106F));

		PartDefinition cube_r301 = upperarm3.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(112, 51).addBox(-0.5F, -2.7F, -0.3F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.2F, 1.2837F, 1.061F, 0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r302 = upperarm3.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(112, 46).addBox(-0.5F, -2.2F, -0.1F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.2F, 0.9149F, 0.6686F, 0.5672F, 0.0F, 0.0F));

		PartDefinition lowerarm3 = upperarm3.addOrReplaceChild("lowerarm3", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.2532F, 6.7135F, 5.3803F, -0.9063F, -0.1456F, -0.013F));

		PartDefinition cube_r303 = lowerarm3.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(124, 49).addBox(-0.5F, -1.1F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.296F))
				.texOffs(33, 124).addBox(-0.5F, -1.1F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F))
				.texOffs(124, 26).addBox(-0.5F, -0.7F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.0116F, 0.4441F, -0.3594F, -2.0092F, 0.003F, 0.0332F));

		PartDefinition cube_r304 = lowerarm3.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(44, 124).addBox(-0.5F, -0.9F, -0.475F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(124, 37).addBox(-0.5F, -0.5F, -0.475F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.296F)), PartPose.offsetAndRotation(-0.0022F, 0.9397F, 0.5365F, -3.0302F, 0.003F, 0.0332F));

		PartDefinition cube_r305 = lowerarm3.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(124, 34).addBox(-0.5F, -0.7F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.011F, 0.5177F, 0.2688F, -2.5764F, 0.003F, 0.0332F));

		PartDefinition cube_r306 = lowerarm3.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(20, 124).addBox(-0.5F, -0.7F, 0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F))
				.texOffs(124, 19).addBox(-0.5F, -0.7F, 0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F))
				.texOffs(15, 124).addBox(-0.5F, -0.7F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.0366F, -0.236F, 0.4754F, -2.8382F, 0.003F, 0.0332F));

		PartDefinition cube_r307 = lowerarm3.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(10, 124).addBox(-0.5F, -0.3F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.0281F, 0.0473F, 0.7577F, -2.3583F, 0.003F, 0.0332F));

		PartDefinition cube_r308 = lowerarm3.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(92, 123).addBox(-0.5F, -0.3F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.0153F, 0.4378F, 0.8435F, -1.3547F, 0.003F, 0.0332F));

		PartDefinition cube_r309 = lowerarm3.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(57, 123).addBox(-0.5F, -0.7F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.0021F, 0.8376F, 0.8426F, -0.0021F, 0.003F, 0.0332F));

		PartDefinition cube_r310 = lowerarm3.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(52, 123).addBox(-0.5F, -0.7F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(-0.0113F, 1.2358F, 0.8069F, -0.0893F, 0.003F, 0.0332F));

		PartDefinition cube_r311 = lowerarm3.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(64, 113).addBox(-0.5F, -2.7F, -0.7F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(-0.0912F, 3.6249F, 0.5928F, -0.0893F, 0.003F, 0.0332F));

		PartDefinition cube_r312 = lowerarm3.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(97, 106).addBox(-0.5F, -4.6F, -0.3F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(-0.2332F, 7.8047F, -0.4836F, -0.1591F, 0.003F, 0.0332F));

		PartDefinition cube_r313 = lowerarm3.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(39, 123).addBox(-0.5F, -2.1F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(0, 119).addBox(-0.5F, -1.7F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.1F, 1.6787F, -1.295F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r314 = lowerarm3.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(22, 94).addBox(-0.5F, -0.4F, -0.7F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(-0.1F, 1.8005F, -0.7998F, -0.0436F, 0.0F, 0.0F));

		PartDefinition hand2 = lowerarm3.addOrReplaceChild("hand2", CubeListBuilder.create().texOffs(14, 100).addBox(-0.1264F, -0.2769F, -1.1549F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.012F)), PartPose.offsetAndRotation(-0.2009F, 8.4518F, -0.6785F, 0.1582F, 0.0699F, -0.2937F));

		PartDefinition bone = chest.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(4.5947F, 4.7758F, -4.5737F, 0.0F, -0.1309F, 0.0F));

		PartDefinition cube_r315 = bone.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(9, 95).addBox(-0.9279F, -3.8641F, -4.6778F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(-0.3894F, -2.2886F, 0.596F, -1.9999F, 0.2318F, -0.0933F));

		PartDefinition cube_r316 = bone.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(93, 78).addBox(-0.9279F, -4.477F, 0.6025F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.403F)), PartPose.offsetAndRotation(-0.3894F, -2.2886F, 0.596F, -0.7781F, 0.2318F, -0.0933F));

		PartDefinition cube_r317 = bone.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(94, 90).addBox(-0.9279F, -0.784F, -5.8911F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.403F)), PartPose.offsetAndRotation(-0.3894F, -2.2886F, 0.596F, -2.6107F, 0.2318F, -0.0933F));

		PartDefinition cube_r318 = bone.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(82, 65).addBox(-0.9279F, 0.8523F, -4.7475F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.406F)), PartPose.offsetAndRotation(-0.3894F, -2.2886F, 0.596F, -3.1343F, 0.2318F, -0.0933F));

		PartDefinition cube_r319 = bone.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(50, 0).addBox(-0.9279F, -5.3938F, -0.7994F, 2.0F, 3.0F, 6.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(-0.3894F, -2.2886F, 0.596F, 2.7562F, 0.2318F, -0.0933F));

		PartDefinition cube_r320 = bone.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(82, 7).addBox(-0.9279F, 0.3681F, 2.0948F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.406F)), PartPose.offsetAndRotation(-0.3894F, -2.2886F, 0.596F, -2.4362F, 0.2318F, -0.0933F));

		PartDefinition cube_r321 = bone.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(0, 81).addBox(-0.9279F, 0.3723F, -2.8898F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(-0.3894F, -2.2886F, 0.596F, -1.0399F, 0.2318F, -0.0933F));

		PartDefinition cube_r322 = bone.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(80, 0).addBox(-0.9279F, -2.813F, -1.3864F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.406F)), PartPose.offsetAndRotation(-0.3894F, -2.2886F, 0.596F, 0.4436F, 0.2318F, -0.0933F));

		PartDefinition cube_r323 = bone.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(48, 82).addBox(-0.9279F, 0.5987F, -0.0904F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.403F)), PartPose.offsetAndRotation(-0.3894F, -2.2886F, 0.596F, 1.9271F, 0.2318F, -0.0933F));

		PartDefinition cube_r324 = bone.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(25, 25).addBox(-0.9279F, -1.0787F, -4.244F, 2.0F, 3.0F, 8.0F, new CubeDeformation(-0.398F)), PartPose.offsetAndRotation(-0.3894F, -2.2886F, 0.596F, 0.5745F, 0.2318F, -0.0933F));

		PartDefinition cube_r325 = bone.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(91, 20).addBox(-0.9997F, -0.0984F, -0.8375F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.404F)), PartPose.offsetAndRotation(-0.9979F, 3.1291F, -2.3277F, 1.2942F, 0.4965F, 0.4167F));

		PartDefinition cube_r326 = bone.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(93, 6).addBox(-0.9997F, 1.7171F, -0.1276F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.408F)), PartPose.offsetAndRotation(-0.9979F, 3.1291F, -2.3277F, 0.9887F, 0.4965F, 0.4167F));

		PartDefinition cube_r327 = bone.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(92, 85).addBox(-0.9997F, 2.1215F, -1.5475F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.404F))
				.texOffs(82, 79).addBox(-0.9997F, -0.8704F, -2.1476F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.404F)), PartPose.offsetAndRotation(-0.9979F, 3.1291F, -2.3277F, 1.3814F, 0.4965F, 0.4167F));

		PartDefinition cube_r328 = bone.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(55, 89).addBox(-0.9997F, -0.1612F, -2.2208F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(-0.9979F, 3.1291F, -2.3277F, 1.5996F, 0.4965F, 0.4167F));

		PartDefinition cube_r329 = bone.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(89, 50).addBox(-0.9997F, -2.6295F, -2.2274F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.406F)), PartPose.offsetAndRotation(-0.9979F, 3.1291F, -2.3277F, 1.1284F, 0.4965F, 0.4167F));

		PartDefinition cube_r330 = bone.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(91, 0).addBox(-0.9997F, -3.6208F, -3.0752F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.404F)), PartPose.offsetAndRotation(-0.9979F, 3.1291F, -2.3277F, 0.6048F, 0.4965F, 0.4167F));

		PartDefinition cube_r331 = bone.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(26, 81).addBox(-0.9997F, -0.6625F, -4.1192F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(-0.9979F, 3.1291F, -2.3277F, -0.7479F, 0.4965F, 0.4167F));

		PartDefinition cube_r332 = bone.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(30, 66).addBox(-0.9997F, -1.9539F, -2.5609F, 2.0F, 3.0F, 4.0F, new CubeDeformation(-0.403F)), PartPose.offsetAndRotation(-0.9979F, 3.1291F, -2.3277F, -0.2155F, 0.4965F, 0.4167F));

		PartDefinition cube_r333 = bone.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(59, 82).addBox(-0.9997F, -1.2539F, -2.2609F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.397F)), PartPose.offsetAndRotation(-0.9979F, 3.1291F, -2.3277F, -0.3901F, 0.4965F, 0.4167F));

		PartDefinition cube_r334 = bone.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(0, 56).addBox(-0.9279F, -2.447F, -5.0948F, 2.0F, 4.0F, 6.0F, new CubeDeformation(-0.403F)), PartPose.offsetAndRotation(-0.3894F, -2.2886F, 0.596F, 0.9148F, 0.2318F, -0.0933F));

		PartDefinition bone3 = chest.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.3947F, 4.7758F, -4.5737F, 0.0F, 0.1309F, 0.0F));

		PartDefinition cube_r335 = bone3.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(9, 95).mirror().addBox(-1.0721F, -3.8641F, -4.6778F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.4F)).mirror(false), PartPose.offsetAndRotation(0.3894F, -2.2886F, 0.596F, -1.9999F, -0.2318F, 0.0933F));

		PartDefinition cube_r336 = bone3.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(93, 78).mirror().addBox(-1.0721F, -4.477F, 0.6025F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.403F)).mirror(false), PartPose.offsetAndRotation(0.3894F, -2.2886F, 0.596F, -0.7781F, -0.2318F, 0.0933F));

		PartDefinition cube_r337 = bone3.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(94, 90).mirror().addBox(-1.0721F, -0.784F, -5.8911F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.403F)).mirror(false), PartPose.offsetAndRotation(0.3894F, -2.2886F, 0.596F, -2.6107F, -0.2318F, 0.0933F));

		PartDefinition cube_r338 = bone3.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(82, 65).mirror().addBox(-1.0721F, 0.8523F, -4.7475F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.406F)).mirror(false), PartPose.offsetAndRotation(0.3894F, -2.2886F, 0.596F, -3.1343F, -0.2318F, 0.0933F));

		PartDefinition cube_r339 = bone3.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(50, 0).mirror().addBox(-1.0721F, -5.3938F, -0.7994F, 2.0F, 3.0F, 6.0F, new CubeDeformation(-0.4F)).mirror(false), PartPose.offsetAndRotation(0.3894F, -2.2886F, 0.596F, 2.7562F, -0.2318F, 0.0933F));

		PartDefinition cube_r340 = bone3.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(82, 7).mirror().addBox(-1.0721F, 0.3681F, 2.0948F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.406F)).mirror(false), PartPose.offsetAndRotation(0.3894F, -2.2886F, 0.596F, -2.4362F, -0.2318F, 0.0933F));

		PartDefinition cube_r341 = bone3.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(0, 81).mirror().addBox(-1.0721F, 0.3723F, -2.8898F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.4F)).mirror(false), PartPose.offsetAndRotation(0.3894F, -2.2886F, 0.596F, -1.0399F, -0.2318F, 0.0933F));

		PartDefinition cube_r342 = bone3.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(80, 0).mirror().addBox(-1.0721F, -2.813F, -1.3864F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.406F)).mirror(false), PartPose.offsetAndRotation(0.3894F, -2.2886F, 0.596F, 0.4436F, -0.2318F, 0.0933F));

		PartDefinition cube_r343 = bone3.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(48, 82).mirror().addBox(-1.0721F, 0.5987F, -0.0904F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.403F)).mirror(false), PartPose.offsetAndRotation(0.3894F, -2.2886F, 0.596F, 1.9271F, -0.2318F, 0.0933F));

		PartDefinition cube_r344 = bone3.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(25, 25).mirror().addBox(-1.0721F, -1.0787F, -4.244F, 2.0F, 3.0F, 8.0F, new CubeDeformation(-0.398F)).mirror(false), PartPose.offsetAndRotation(0.3894F, -2.2886F, 0.596F, 0.5745F, -0.2318F, 0.0933F));

		PartDefinition cube_r345 = bone3.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(91, 20).mirror().addBox(-1.0003F, -0.0984F, -0.8375F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.404F)).mirror(false), PartPose.offsetAndRotation(0.9979F, 3.1291F, -2.3277F, 1.2942F, -0.4965F, -0.4167F));

		PartDefinition cube_r346 = bone3.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(93, 6).mirror().addBox(-1.0003F, 1.7171F, -0.1276F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.408F)).mirror(false), PartPose.offsetAndRotation(0.9979F, 3.1291F, -2.3277F, 0.9887F, -0.4965F, -0.4167F));

		PartDefinition cube_r347 = bone3.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(92, 85).mirror().addBox(-1.0003F, 2.1215F, -1.5475F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.404F)).mirror(false)
				.texOffs(82, 79).mirror().addBox(-1.0003F, -0.8704F, -2.1476F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.404F)).mirror(false), PartPose.offsetAndRotation(0.9979F, 3.1291F, -2.3277F, 1.3814F, -0.4965F, -0.4167F));

		PartDefinition cube_r348 = bone3.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(55, 89).mirror().addBox(-1.0003F, -0.1612F, -2.2208F, 2.0F, 4.0F, 2.0F, new CubeDeformation(-0.4F)).mirror(false), PartPose.offsetAndRotation(0.9979F, 3.1291F, -2.3277F, 1.5996F, -0.4965F, -0.4167F));

		PartDefinition cube_r349 = bone3.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(89, 50).mirror().addBox(-1.0003F, -2.6295F, -2.2274F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.406F)).mirror(false), PartPose.offsetAndRotation(0.9979F, 3.1291F, -2.3277F, 1.1284F, -0.4965F, -0.4167F));

		PartDefinition cube_r350 = bone3.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(91, 0).mirror().addBox(-1.0003F, -3.6208F, -3.0752F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.404F)).mirror(false), PartPose.offsetAndRotation(0.9979F, 3.1291F, -2.3277F, 0.6048F, -0.4965F, -0.4167F));

		PartDefinition cube_r351 = bone3.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(26, 81).mirror().addBox(-1.0003F, -0.6625F, -4.1192F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.4F)).mirror(false), PartPose.offsetAndRotation(0.9979F, 3.1291F, -2.3277F, -0.7479F, -0.4965F, -0.4167F));

		PartDefinition cube_r352 = bone3.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(30, 66).mirror().addBox(-1.0003F, -1.9539F, -2.5609F, 2.0F, 3.0F, 4.0F, new CubeDeformation(-0.403F)).mirror(false), PartPose.offsetAndRotation(0.9979F, 3.1291F, -2.3277F, -0.2155F, -0.4965F, -0.4167F));

		PartDefinition cube_r353 = bone3.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(59, 82).mirror().addBox(-1.0003F, -1.2539F, -2.2609F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.397F)).mirror(false), PartPose.offsetAndRotation(0.9979F, 3.1291F, -2.3277F, -0.3901F, -0.4965F, -0.4167F));

		PartDefinition cube_r354 = bone3.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(0, 56).mirror().addBox(-1.0721F, -2.447F, -5.0948F, 2.0F, 4.0F, 6.0F, new CubeDeformation(-0.403F)).mirror(false), PartPose.offsetAndRotation(0.3894F, -2.2886F, 0.596F, 0.9148F, -0.2318F, 0.0933F));

		PartDefinition tail1 = basin.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(46, 25).addBox(0.2F, -0.9522F, -0.0584F, 1.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.1873F, 6.0008F, -0.0681F, -0.0871F, 0.0059F));

		PartDefinition cube_r355 = tail1.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(36, 58).mirror().addBox(-1.8F, 0.0F, 0.1F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.2F, 0.0478F, 0.8416F, 0.0F, 0.0349F, 0.0F));

		PartDefinition cube_r356 = tail1.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(36, 58).addBox(-0.2F, 0.0F, 0.1F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2F, 0.0478F, 0.8416F, 0.0F, -0.0349F, 0.0F));

		PartDefinition cube_r357 = tail1.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(36, 108).addBox(0.6F, -2.1802F, 11.1124F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(88, 105).addBox(0.6F, -2.026F, 9.1084F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(18, 95).addBox(0.6F, -1.9718F, 7.1043F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(22, 83).addBox(0.6F, -1.7161F, 5.0827F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -1.8669F, -4.0595F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r358 = tail1.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(69, 113).addBox(0.6F, -0.5264F, -0.7126F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.7516F, 7.6426F, 0.6545F, 0.0F, 0.0F));

		PartDefinition cube_r359 = tail1.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(13, 67).addBox(0.6F, -0.9264F, -0.7126F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 1.2685F, 2.286F, 0.9163F, 0.0F, 0.0F));

		PartDefinition cube_r360 = tail1.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(41, 113).addBox(0.6F, 0.1736F, -0.7126F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.7398F, 4.6694F, 0.7418F, 0.0F, 0.0F));

		PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(21, 47).addBox(0.2F, -0.9101F, -0.116F, 1.0F, 2.0F, 8.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, -0.0351F, 7.8889F, -0.0745F, -0.1305F, 0.0097F));

		PartDefinition cube_r361 = tail2.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(17, 58).mirror().addBox(-1.4F, 0.0F, 0.0F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.2F, 0.0899F, 0.884F, 0.0F, 0.0698F, 0.0F));

		PartDefinition cube_r362 = tail2.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(17, 58).addBox(-0.6F, 0.0F, 0.0F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2F, 0.0899F, 0.884F, 0.0F, -0.0698F, 0.0F));

		PartDefinition cube_r363 = tail2.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(30, 129).addBox(0.6F, -1.9473F, -0.6802F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -0.7248F, 7.5822F, -0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r364 = tail2.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(112, 128).addBox(0.6F, -1.8623F, -0.9033F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -0.9248F, 5.8822F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r365 = tail2.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(68, 120).addBox(0.6F, -3.1479F, 23.0671F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(79, 119).addBox(0.6F, -3.0648F, 21.0708F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -1.8248F, -20.1178F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r366 = tail2.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(111, 117).addBox(0.0F, -0.6F, -0.6F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.7064F, 5.1981F, 0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r367 = tail2.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(15, 117).addBox(0.0F, -0.2222F, -0.105F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 1.1427F, 2.1061F, 0.6807F, 0.0F, 0.0F));

		PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(40, 48).addBox(0.2F, -0.5203F, -0.2717F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2772F, 8.004F, -0.0381F, -0.1744F, 0.0066F));

		PartDefinition cube_r368 = tail3.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(55, 129).addBox(0.6F, -1.025F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -1.0203F, 7.2283F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r369 = tail3.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(129, 53).addBox(0.6F, -1.075F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -1.0203F, 5.2283F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r370 = tail3.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(52, 129).addBox(0.6F, -1.1F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -1.0203F, 3.2283F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r371 = tail3.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(129, 49).addBox(0.6F, -2.0F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -0.3203F, 0.7283F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r372 = tail3.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(97, 120).addBox(0.0F, -0.2F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.2931F, 7.7628F, 0.8727F, 0.0F, 0.0F));

		PartDefinition cube_r373 = tail3.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(36, 118).addBox(0.0F, -0.1F, -0.5F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.1274F, 4.5584F, 0.8727F, 0.0F, 0.0F));

		PartDefinition cube_r374 = tail3.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(49, 119).addBox(0.0F, -2.0F, -0.5F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 1.62F, 3.346F, 0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r375 = tail3.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(118, 8).addBox(0.0F, 2.2F, 3.4F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 1.62F, -4.9979F, 0.7854F, 0.0F, 0.0F));

		PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create().texOffs(65, 22).addBox(0.2F, -0.4331F, 0.0393F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0F, -0.067F, 7.6106F, -0.0139F, -0.1309F, 0.0018F));

		PartDefinition cube_r376 = tail4.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(109, 46).addBox(0.6F, -1.1F, 4.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(129, 116).addBox(0.6F, -1.3F, 2.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -0.3331F, 1.0393F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r377 = tail4.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(129, 112).addBox(0.6F, -1.5F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -0.3331F, 1.0393F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r378 = tail4.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(26, 76).addBox(0.0F, 1.9F, 1.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.36F, 0.1522F, 0.8727F, 0.0F, 0.0F));

		PartDefinition tail = tail4.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(69, 7).addBox(-0.5F, -0.9008F, 0.0049F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.7F, 0.4676F, 6.0345F, 0.0177F, -0.1745F, -0.0031F));

		PartDefinition cube_r379 = tail.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(129, 69).addBox(0.0F, 6.8F, 5.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(129, 65).addBox(0.0F, 4.8F, 3.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1076F, -5.8822F, 0.8727F, 0.0F, 0.0F));

		PartDefinition cube_r380 = tail.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(76, 121).addBox(0.6F, -1.1F, 8.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(106, 114).addBox(0.6F, -1.1F, 6.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6F, -0.8008F, -4.9951F, -0.0436F, 0.0F, 0.0F));

		PartDefinition tail5 = tail.addOrReplaceChild("tail5", CubeListBuilder.create().texOffs(43, 68).addBox(0.2F, -0.4331F, 0.0393F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(-0.7F, -0.5046F, 4.8615F, 0.0785F, 0.1305F, 0.0102F));

		PartDefinition cube_r381 = tail5.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(129, 123).addBox(0.6F, -0.825F, 3.9F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(123, 129).addBox(0.6F, -0.825F, 1.9F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(129, 120).addBox(0.6F, -0.725F, -0.1F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -0.2332F, 0.1393F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r382 = tail5.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(90, 129).addBox(0.0F, 11.3F, 9.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(129, 77).addBox(0.0F, 9.1F, 7.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.397F, -10.7437F, 0.8727F, 0.0F, 0.0F));

		PartDefinition tail10 = tail5.addOrReplaceChild("tail10", CubeListBuilder.create().texOffs(69, 68).addBox(0.1F, -1.0F, 0.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.1F, 0.5668F, 5.0393F, 0.0975F, 0.1737F, 0.0169F));

		PartDefinition cube_r383 = tail10.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(120, 127).addBox(0.0F, 13.9F, 11.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, -0.1699F, -15.783F, 0.8727F, 0.0F, 0.0F));

		PartDefinition cube_r384 = tail10.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(129, 129).addBox(0.6F, -0.825F, 7.9F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(126, 129).addBox(0.6F, -0.825F, 5.9F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8F, -4.9F, -0.0349F, 0.0F, 0.0F));

		PartDefinition tail6 = tail10.addOrReplaceChild("tail6", CubeListBuilder.create().texOffs(56, 68).addBox(0.2F, -0.4332F, 0.0393F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(-0.1F, -0.5538F, 4.9316F, 0.0525F, 0.1743F, 0.0091F));

		PartDefinition cube_r385 = tail6.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(87, 128).addBox(0.0F, 18.4F, 15.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(93, 129).addBox(0.0F, 16.1F, 13.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.384F, -20.7146F, 0.8727F, 0.0F, 0.0F));

		PartDefinition tail7 = tail6.addOrReplaceChild("tail7", CubeListBuilder.create().texOffs(71, 14).addBox(0.2F, -1.0332F, 0.0393F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0F, 0.6F, 5.0F, 0.0532F, 0.1743F, 0.0092F));

		PartDefinition tail8 = tail7.addOrReplaceChild("tail8", CubeListBuilder.create().texOffs(72, 58).addBox(0.2F, -0.0332F, 0.0393F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0F, -1.0F, 5.0F, -0.0528F, 0.1307F, -0.0069F));

		PartDefinition tail9 = tail8.addOrReplaceChild("tail9", CubeListBuilder.create().texOffs(0, 74).addBox(0.2F, -0.0332F, 0.0393F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, -0.0358F, 0.218F, -0.0077F));

		PartDefinition tail11 = tail9.addOrReplaceChild("tail11", CubeListBuilder.create().texOffs(30, 74).addBox(0.2F, -0.0332F, 0.0393F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, -0.0886F, 0.1739F, -0.0154F));

		PartDefinition tail12 = tail11.addOrReplaceChild("tail12", CubeListBuilder.create().texOffs(43, 75).addBox(0.2F, -0.0332F, 0.0393F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, -0.0886F, 0.1739F, -0.0154F));

		PartDefinition tail13 = tail12.addOrReplaceChild("tail13", CubeListBuilder.create().texOffs(56, 75).addBox(0.2F, -0.0332F, 0.0393F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, -0.1355F, 0.2595F, -0.035F));

		PartDefinition tail14 = tail13.addOrReplaceChild("tail14", CubeListBuilder.create().texOffs(69, 75).addBox(0.2F, -0.0332F, 0.0393F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, -0.1535F, 0.2589F, -0.0396F));

		PartDefinition tail15 = tail14.addOrReplaceChild("tail15", CubeListBuilder.create().texOffs(13, 76).addBox(0.2F, -0.0332F, 0.0393F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0F, 0.0F, 5.0F, -0.1084F, 0.2603F, -0.028F));

		PartDefinition upperleg1 = basin.addOrReplaceChild("upperleg1", CubeListBuilder.create(), PartPose.offsetAndRotation(3.4F, 3.8308F, 0.5107F, 0.1833F, 0.0F, 0.0F));

		PartDefinition cube_r386 = upperleg1.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(81, 85).addBox(-1.0F, -2.6F, -2.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.2391F, 0.1485F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r387 = upperleg1.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(108, 87).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.0F, 2.0253F, 1.0413F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r388 = upperleg1.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(109, 107).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 3.8731F, 0.2759F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r389 = upperleg1.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(105, 54).addBox(-1.0F, -0.1654F, -0.9439F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 3.9776F, 0.1361F, -0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r390 = upperleg1.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(53, 103).addBox(-1.0F, -0.317F, -1.4396F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 3.9776F, 0.1361F, -0.2269F, 0.0F, 0.0F));

		PartDefinition cube_r391 = upperleg1.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(109, 103).addBox(-1.0F, -1.0F, -0.675F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.0F, 7.368F, -1.2549F, -0.2269F, 0.0F, 0.0F));

		PartDefinition cube_r392 = upperleg1.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(98, 50).addBox(-1.0F, -2.5F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.0F, 12.6231F, -1.4531F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r393 = upperleg1.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(39, 100).addBox(-1.0F, 0.1808F, 0.5028F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, 7.0776F, -2.4639F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r394 = upperleg1.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(11, 89).addBox(-1.0F, 3.8042F, -0.6824F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, 9.9776F, -2.9639F, 0.1396F, 0.0F, 0.0F));

		PartDefinition cube_r395 = upperleg1.addOrReplaceChild("cube_r395", CubeListBuilder.create().texOffs(78, 99).addBox(-1.0F, 0.0152F, 0.5649F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(112, 56).addBox(-1.0F, 3.0152F, -0.1351F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.0F, 9.9776F, -2.9639F, 0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r396 = upperleg1.addOrReplaceChild("cube_r396", CubeListBuilder.create().texOffs(101, 85).addBox(-1.0F, 0.0186F, -0.0024F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 9.9776F, -2.9639F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r397 = upperleg1.addOrReplaceChild("cube_r397", CubeListBuilder.create().texOffs(102, 78).addBox(-1.0F, -0.0368F, -0.0074F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.0776F, -2.4639F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r398 = upperleg1.addOrReplaceChild("cube_r398", CubeListBuilder.create().texOffs(107, 24).addBox(-1.0F, -0.2884F, -0.0308F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.0F, 5.3776F, -2.0639F, -0.2269F, 0.0F, 0.0F));

		PartDefinition cube_r399 = upperleg1.addOrReplaceChild("cube_r399", CubeListBuilder.create().texOffs(7, 100).addBox(-1.0F, -2.017F, -1.6896F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.9776F, 0.1361F, -0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r400 = upperleg1.addOrReplaceChild("cube_r400", CubeListBuilder.create().texOffs(102, 32).addBox(-1.0F, 0.0305F, -1.7914F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.0F, 0.7434F, 1.2137F, -0.2531F, 0.0F, 0.0F));

		PartDefinition lowerleg1 = upperleg1.addOrReplaceChild("lowerleg1", CubeListBuilder.create().texOffs(105, 37).addBox(-1.5F, 2.8328F, -0.031F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.1F))
				.texOffs(55, 96).addBox(-1.5F, 0.8328F, -0.331F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.105F))
				.texOffs(100, 28).addBox(-1.5F, -0.1672F, -0.331F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.087F))
				.texOffs(32, 102).addBox(0.9F, -0.1672F, -0.356F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.1F, 16.2639F, -1.8414F, 0.6196F, 0.0F, 0.0F));

		PartDefinition cube_r401 = lowerleg1.addOrReplaceChild("cube_r401", CubeListBuilder.create().texOffs(31, 114).addBox(-0.5F, -1.4F, -0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(101, 114).addBox(-0.5F, -1.4F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(1.4F, 3.759F, 0.2529F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r402 = lowerleg1.addOrReplaceChild("cube_r402", CubeListBuilder.create().texOffs(21, 103).addBox(-0.5F, -0.2F, -0.95F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.4F, 7.5594F, 1.2434F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r403 = lowerleg1.addOrReplaceChild("cube_r403", CubeListBuilder.create().texOffs(69, 102).addBox(-0.5F, -0.2F, -0.775F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.4F, 7.5594F, 1.2434F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r404 = lowerleg1.addOrReplaceChild("cube_r404", CubeListBuilder.create().texOffs(115, 97).addBox(-0.5F, -0.2F, -0.775F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(1.4F, 4.9714F, 0.9942F, 0.096F, 0.0F, 0.0F));

		PartDefinition cube_r405 = lowerleg1.addOrReplaceChild("cube_r405", CubeListBuilder.create().texOffs(115, 87).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(1.4F, 5.1708F, 0.0142F, 0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r406 = lowerleg1.addOrReplaceChild("cube_r406", CubeListBuilder.create().texOffs(109, 77).addBox(-0.5F, -5.5F, -0.9F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.4F, 7.3328F, 0.944F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r407 = lowerleg1.addOrReplaceChild("cube_r407", CubeListBuilder.create().texOffs(105, 49).addBox(-1.0F, -1.5F, -0.325F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.109F)), PartPose.offsetAndRotation(-0.5F, 2.0199F, 0.651F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r408 = lowerleg1.addOrReplaceChild("cube_r408", CubeListBuilder.create().texOffs(73, 89).addBox(1.9F, 0.0F, 0.4F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.096F))
				.texOffs(80, 91).addBox(1.9F, 0.0F, 0.1F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-3.4F, 6.0328F, -0.431F, 0.0524F, 0.0F, 0.0F));

		PartDefinition feet1 = lowerleg1.addOrReplaceChild("feet1", CubeListBuilder.create().texOffs(78, 30).addBox(-2.0F, -0.9979F, 0.3761F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1F, 12.2904F, 1.2264F, -1.3181F, 0.0F, 0.0F));

		PartDefinition cube_r409 = feet1.addOrReplaceChild("cube_r409", CubeListBuilder.create().texOffs(65, 109).addBox(-1.0F, -1.0F, -1.3F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0979F, 0.8761F, 1.0472F, 0.0F, 0.0F));

		PartDefinition cube_r410 = feet1.addOrReplaceChild("cube_r410", CubeListBuilder.create().texOffs(32, 95).addBox(-1.0F, -2.5F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5021F, 0.4761F, 0.1309F, 0.0F, 0.0F));

		PartDefinition toes1 = feet1.addOrReplaceChild("toes1", CubeListBuilder.create().texOffs(0, 48).addBox(-2.0F, -1.0F, -6.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.9685F, 1.3281F, 0.5692F, 0.0F, 0.0F));

		PartDefinition upperleg2 = basin.addOrReplaceChild("upperleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.0F, 3.8308F, 0.5107F, -0.2531F, 0.0F, 0.0F));

		PartDefinition cube_r411 = upperleg2.addOrReplaceChild("cube_r411", CubeListBuilder.create().texOffs(0, 88).addBox(-1.0F, -2.6F, -2.0F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.2391F, 0.1485F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r412 = upperleg2.addOrReplaceChild("cube_r412", CubeListBuilder.create().texOffs(109, 61).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.0F, 2.0253F, 1.0413F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r413 = upperleg2.addOrReplaceChild("cube_r413", CubeListBuilder.create().texOffs(110, 69).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 3.8731F, 0.2759F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r414 = upperleg2.addOrReplaceChild("cube_r414", CubeListBuilder.create().texOffs(7, 106).addBox(-1.0F, -0.1654F, -0.9439F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 3.9776F, 0.1361F, -0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r415 = upperleg2.addOrReplaceChild("cube_r415", CubeListBuilder.create().texOffs(0, 105).addBox(-1.0F, -0.317F, -1.4396F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 3.9776F, 0.1361F, -0.2269F, 0.0F, 0.0F));

		PartDefinition cube_r416 = upperleg2.addOrReplaceChild("cube_r416", CubeListBuilder.create().texOffs(110, 65).addBox(-1.0F, -1.0F, -0.675F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.0F, 7.368F, -1.2549F, -0.2269F, 0.0F, 0.0F));

		PartDefinition cube_r417 = upperleg2.addOrReplaceChild("cube_r417", CubeListBuilder.create().texOffs(0, 99).addBox(-1.0F, -2.5F, -0.5F, 2.0F, 4.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.0F, 12.6231F, -1.4531F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r418 = upperleg2.addOrReplaceChild("cube_r418", CubeListBuilder.create().texOffs(101, 100).addBox(-1.0F, 0.1808F, 0.5028F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, 7.0776F, -2.4639F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r419 = upperleg2.addOrReplaceChild("cube_r419", CubeListBuilder.create().texOffs(89, 29).addBox(-1.0F, 3.8042F, -0.6824F, 2.0F, 2.0F, 3.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, 9.9776F, -2.9639F, 0.1396F, 0.0F, 0.0F));

		PartDefinition cube_r420 = upperleg2.addOrReplaceChild("cube_r420", CubeListBuilder.create().texOffs(85, 99).addBox(-1.0F, 0.0152F, 0.5649F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(113, 16).addBox(-1.0F, 3.0152F, -0.1351F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.0F, 9.9776F, -2.9639F, 0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r421 = upperleg2.addOrReplaceChild("cube_r421", CubeListBuilder.create().texOffs(102, 6).addBox(-1.0F, 0.0186F, -0.0024F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 9.9776F, -2.9639F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r422 = upperleg2.addOrReplaceChild("cube_r422", CubeListBuilder.create().texOffs(104, 11).addBox(-1.0F, -0.0368F, -0.0074F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.0776F, -2.4639F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r423 = upperleg2.addOrReplaceChild("cube_r423", CubeListBuilder.create().texOffs(51, 108).addBox(-1.0F, -0.2884F, -0.0308F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.0F, 5.3776F, -2.0639F, -0.2269F, 0.0F, 0.0F));

		PartDefinition cube_r424 = upperleg2.addOrReplaceChild("cube_r424", CubeListBuilder.create().texOffs(100, 20).addBox(-1.0F, -2.017F, -1.6896F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.9776F, 0.1361F, -0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r425 = upperleg2.addOrReplaceChild("cube_r425", CubeListBuilder.create().texOffs(103, 72).addBox(-1.0F, 0.0305F, -1.7914F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.0F, 0.7434F, 1.2137F, -0.2531F, 0.0F, 0.0F));

		PartDefinition lowerleg2 = upperleg2.addOrReplaceChild("lowerleg2", CubeListBuilder.create().texOffs(74, 105).addBox(-0.5F, 2.8328F, -0.031F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.1F))
				.texOffs(62, 96).addBox(-0.5F, 0.8328F, -0.331F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.105F))
				.texOffs(92, 100).addBox(-0.5F, -0.1672F, -0.331F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.087F))
				.texOffs(46, 102).addBox(-1.9F, -0.1672F, -0.356F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-0.1F, 16.2639F, -1.8414F, 0.6196F, 0.0F, 0.0F));

		PartDefinition cube_r426 = lowerleg2.addOrReplaceChild("cube_r426", CubeListBuilder.create().texOffs(114, 77).addBox(-0.5F, -1.4F, -0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(114, 111).addBox(-0.5F, -1.4F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(-1.4F, 3.759F, 0.2529F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r427 = lowerleg2.addOrReplaceChild("cube_r427", CubeListBuilder.create().texOffs(92, 104).addBox(-0.5F, -0.2F, -0.95F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.4F, 7.5594F, 1.2434F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r428 = lowerleg2.addOrReplaceChild("cube_r428", CubeListBuilder.create().texOffs(103, 90).addBox(-0.5F, -0.2F, -0.775F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.4F, 7.5594F, 1.2434F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r429 = lowerleg2.addOrReplaceChild("cube_r429", CubeListBuilder.create().texOffs(24, 116).addBox(-0.5F, -0.2F, -0.775F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-1.4F, 4.9714F, 0.9942F, 0.096F, 0.0F, 0.0F));

		PartDefinition cube_r430 = lowerleg2.addOrReplaceChild("cube_r430", CubeListBuilder.create().texOffs(19, 116).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(-1.4F, 5.1708F, 0.0142F, 0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r431 = lowerleg2.addOrReplaceChild("cube_r431", CubeListBuilder.create().texOffs(21, 110).addBox(-0.5F, -5.5F, -0.9F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.4F, 7.3328F, 0.944F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r432 = lowerleg2.addOrReplaceChild("cube_r432", CubeListBuilder.create().texOffs(81, 105).addBox(-1.0F, -1.5F, -0.325F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.109F)), PartPose.offsetAndRotation(0.5F, 2.0199F, 0.651F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r433 = lowerleg2.addOrReplaceChild("cube_r433", CubeListBuilder.create().texOffs(91, 37).addBox(-3.9F, 0.0F, 0.4F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.096F))
				.texOffs(87, 91).addBox(-3.9F, 0.0F, 0.1F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(3.4F, 6.0328F, -0.431F, 0.0524F, 0.0F, 0.0F));

		PartDefinition feet2 = lowerleg2.addOrReplaceChild("feet2", CubeListBuilder.create().texOffs(80, 21).addBox(-2.0F, -0.9979F, 0.3761F, 4.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 12.2904F, 1.2264F, -1.6235F, 0.0F, 0.0F));

		PartDefinition cube_r434 = feet2.addOrReplaceChild("cube_r434", CubeListBuilder.create().texOffs(0, 110).addBox(-1.0F, -1.0F, -1.3F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.0979F, 0.8761F, 1.0472F, 0.0F, 0.0F));

		PartDefinition cube_r435 = feet2.addOrReplaceChild("cube_r435", CubeListBuilder.create().texOffs(48, 95).addBox(-1.0F, -2.5F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5021F, 0.4761F, 0.1309F, 0.0F, 0.0F));

		PartDefinition toes2 = feet2.addOrReplaceChild("toes2", CubeListBuilder.create().texOffs(48, 10).addBox(-2.0F, -1.0F, -6.0F, 4.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.9685F, 1.3281F, 1.2673F, 0.0F, 0.0F));

		PartDefinition bone2 = basin.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(2.4052F, 3.3695F, 0.0452F, 0.0F, -0.0087F, 0.0524F));

		PartDefinition cube_r436 = bone2.addOrReplaceChild("cube_r436", CubeListBuilder.create().texOffs(116, 40).addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.2F, -1.703F, 3.884F, -1.5359F, 0.0F, 0.0F));

		PartDefinition cube_r437 = bone2.addOrReplaceChild("cube_r437", CubeListBuilder.create().texOffs(126, 102).addBox(-0.5F, -2.8629F, 2.5732F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(-0.2F, -4.9019F, 2.1969F, -1.6406F, 0.0F, 0.0F));

		PartDefinition cube_r438 = bone2.addOrReplaceChild("cube_r438", CubeListBuilder.create().texOffs(120, 87).addBox(-0.5F, -2.8412F, 3.1973F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F))
				.texOffs(126, 22).addBox(-0.5F, -2.8412F, 2.4973F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.2F, -4.9019F, 2.1969F, -1.3788F, 0.0F, 0.0F));

		PartDefinition cube_r439 = bone2.addOrReplaceChild("cube_r439", CubeListBuilder.create().texOffs(14, 106).addBox(-0.5F, -0.8302F, 1.7022F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(-0.2F, -4.9019F, 2.1969F, -0.7505F, 0.0F, 0.0F));

		PartDefinition cube_r440 = bone2.addOrReplaceChild("cube_r440", CubeListBuilder.create().texOffs(102, 61).addBox(-0.5F, -0.0004F, -0.0976F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.2F, -4.9019F, 2.1969F, -0.2967F, 0.0F, 0.0F));

		PartDefinition cube_r441 = bone2.addOrReplaceChild("cube_r441", CubeListBuilder.create().texOffs(116, 3).addBox(-0.5F, 0.1587F, 0.8492F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.2F, -4.9508F, -0.7393F, -1.4137F, 0.0F, 0.0F));

		PartDefinition cube_r442 = bone2.addOrReplaceChild("cube_r442", CubeListBuilder.create().texOffs(60, 103).addBox(-0.5F, -0.7649F, 1.2719F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(52, 119).addBox(-0.5F, 1.2351F, 2.2719F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, -4.9508F, -0.7393F, -1.7628F, 0.0F, 0.0F));

		PartDefinition cube_r443 = bone2.addOrReplaceChild("cube_r443", CubeListBuilder.create().texOffs(121, 40).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(-0.2F, -4.4511F, -2.7177F, -1.1083F, 0.0F, 0.0F));

		PartDefinition cube_r444 = bone2.addOrReplaceChild("cube_r444", CubeListBuilder.create().texOffs(121, 31).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(-0.2F, -4.7766F, -1.7722F, 0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r445 = bone2.addOrReplaceChild("cube_r445", CubeListBuilder.create().texOffs(121, 23).addBox(-0.5F, -0.0352F, -1.0469F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(-0.2F, -4.9508F, -0.7393F, 0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r446 = bone2.addOrReplaceChild("cube_r446", CubeListBuilder.create().texOffs(108, 91).addBox(-0.5F, -0.5535F, -4.8913F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-0.2F, -4.9508F, -0.7393F, 0.5061F, 0.0F, 0.0F));

		PartDefinition cube_r447 = bone2.addOrReplaceChild("cube_r447", CubeListBuilder.create().texOffs(64, 89).addBox(-0.5F, -2.175F, -2.35F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.2F, -2.7758F, 1.4607F, -0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r448 = bone2.addOrReplaceChild("cube_r448", CubeListBuilder.create().texOffs(70, 82).addBox(-0.5F, -1.1F, -1.2F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.6954F, 1.0656F, -0.6917F, -0.2356F, 0.0F, 0.1745F));

		PartDefinition cube_r449 = bone2.addOrReplaceChild("cube_r449", CubeListBuilder.create().texOffs(79, 110).addBox(-0.5F, -0.2403F, -1.637F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.5591F, 1.26F, -3.144F, 0.4582F, 0.1719F, 0.1597F));

		PartDefinition cube_r450 = bone2.addOrReplaceChild("cube_r450", CubeListBuilder.create().texOffs(28, 126).addBox(-0.1745F, 1.724F, -4.0776F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-2.1591F, 5.26F, -8.044F, 0.6827F, 0.0071F, -0.0603F));

		PartDefinition cube_r451 = bone2.addOrReplaceChild("cube_r451", CubeListBuilder.create().texOffs(33, 89).addBox(-0.1745F, 2.9456F, -3.6115F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-2.1591F, 5.26F, -8.044F, 0.4646F, 0.0071F, -0.0603F));

		PartDefinition cube_r452 = bone2.addOrReplaceChild("cube_r452", CubeListBuilder.create().texOffs(69, 97).addBox(-0.1745F, 2.8567F, -3.5661F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F))
				.texOffs(126, 40).addBox(-0.1745F, 2.8567F, -0.9661F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-2.1591F, 5.26F, -8.044F, 0.77F, 0.0071F, -0.0603F));

		PartDefinition cube_r453 = bone2.addOrReplaceChild("cube_r453", CubeListBuilder.create().texOffs(43, 127).addBox(-0.1745F, -3.48F, -4.3856F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-2.1591F, 5.26F, -8.044F, 2.1663F, 0.0071F, -0.0603F));

		PartDefinition cube_r454 = bone2.addOrReplaceChild("cube_r454", CubeListBuilder.create().texOffs(108, 99).addBox(-0.1745F, -4.4919F, 0.8849F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F))
				.texOffs(120, 16).addBox(-0.1745F, -5.0919F, 1.8849F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-2.1591F, 5.26F, -8.044F, -2.8079F, 0.0071F, -0.0603F));

		PartDefinition cube_r455 = bone2.addOrReplaceChild("cube_r455", CubeListBuilder.create().texOffs(7, 111).addBox(-0.1745F, 2.0483F, 3.3073F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-2.1591F, 5.26F, -8.044F, -1.3244F, 0.0071F, -0.0603F));

		PartDefinition cube_r456 = bone2.addOrReplaceChild("cube_r456", CubeListBuilder.create().texOffs(29, 119).addBox(-0.1745F, 3.6354F, -2.9573F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-2.1591F, 5.26F, -8.044F, 0.1155F, 0.0071F, -0.0603F));

		PartDefinition cube_r457 = bone2.addOrReplaceChild("cube_r457", CubeListBuilder.create().texOffs(22, 88).addBox(-0.1745F, -0.736F, -6.2945F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-2.1591F, 5.26F, -8.044F, 1.2063F, 0.0071F, -0.0603F));

		PartDefinition cube_r458 = bone2.addOrReplaceChild("cube_r458", CubeListBuilder.create().texOffs(0, 94).addBox(-0.1745F, -1.0098F, -6.3243F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.196F))
				.texOffs(126, 3).addBox(-0.1745F, -1.1098F, -6.3243F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(-2.1591F, 5.26F, -8.044F, 1.154F, 0.0071F, -0.0603F));

		PartDefinition cube_r459 = bone2.addOrReplaceChild("cube_r459", CubeListBuilder.create().texOffs(44, 89).addBox(-0.1745F, -0.4166F, -6.3796F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-2.1591F, 5.26F, -8.044F, 0.9445F, 0.0071F, -0.0603F));

		PartDefinition cube_r460 = bone2.addOrReplaceChild("cube_r460", CubeListBuilder.create().texOffs(111, 8).addBox(-0.1745F, -0.1379F, -2.7997F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-2.1591F, 5.26F, -8.044F, 0.9794F, 0.0071F, -0.0603F));

		PartDefinition cube_r461 = bone2.addOrReplaceChild("cube_r461", CubeListBuilder.create().texOffs(91, 45).addBox(-0.1745F, -0.2813F, -2.7874F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-2.1591F, 5.26F, -8.044F, 0.8922F, 0.0071F, -0.0603F));

		PartDefinition cube_r462 = bone2.addOrReplaceChild("cube_r462", CubeListBuilder.create().texOffs(96, 56).addBox(-0.2233F, -0.247F, -2.6892F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.7591F, 3.56F, -6.244F, 0.8806F, 0.0857F, 0.1143F));

		PartDefinition cube_r463 = bone2.addOrReplaceChild("cube_r463", CubeListBuilder.create().texOffs(102, 110).addBox(-0.1745F, 0.0451F, -1.7987F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-2.1591F, 5.26F, -8.044F, 0.8747F, 0.0071F, -0.0603F));

		PartDefinition cube_r464 = bone2.addOrReplaceChild("cube_r464", CubeListBuilder.create().texOffs(93, 64).addBox(-0.2233F, -0.3561F, -2.7024F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.7591F, 3.56F, -6.244F, 0.7934F, 0.0857F, 0.1143F));

		PartDefinition cube_r465 = bone2.addOrReplaceChild("cube_r465", CubeListBuilder.create().texOffs(94, 95).addBox(-0.5F, -0.5885F, -4.1331F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F))
				.texOffs(39, 95).addBox(-0.5F, -0.6885F, -4.1331F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.5591F, 1.26F, -3.144F, 0.7375F, 0.1719F, 0.1597F));

		PartDefinition cube_r466 = bone2.addOrReplaceChild("cube_r466", CubeListBuilder.create().texOffs(110, 73).addBox(-0.5F, -0.5465F, -1.5769F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.5591F, 1.26F, -3.144F, 0.6327F, 0.1719F, 0.1597F));

		PartDefinition cube_r467 = bone2.addOrReplaceChild("cube_r467", CubeListBuilder.create().texOffs(72, 110).addBox(-0.5F, -0.6F, -0.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(-0.7945F, 1.4605F, -2.1533F, -0.0611F, 0.0F, 0.1745F));

		PartDefinition cube_r468 = bone2.addOrReplaceChild("cube_r468", CubeListBuilder.create().texOffs(63, 118).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.6165F, 6.6402F, 10.8846F, 1.0187F, -0.0244F, 0.1726F));

		PartDefinition cube_r469 = bone2.addOrReplaceChild("cube_r469", CubeListBuilder.create().texOffs(27, 94).addBox(-0.5F, -5.0F, -0.375F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.3065F, 5.2488F, 8.1669F, 1.0623F, -0.0244F, 0.1726F));

		PartDefinition cube_r470 = bone2.addOrReplaceChild("cube_r470", CubeListBuilder.create().texOffs(26, 103).addBox(-0.6289F, -0.3361F, -0.1683F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(-1.1312F, 5.1706F, 6.9246F, 0.9925F, -0.0244F, 0.1726F));

		PartDefinition cube_r471 = bone2.addOrReplaceChild("cube_r471", CubeListBuilder.create().texOffs(26, 110).addBox(-0.5021F, -6.2629F, -0.0168F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(-1.1312F, 4.4706F, 6.3246F, 1.212F, -0.0094F, 0.174F));

		PartDefinition cube_r472 = bone2.addOrReplaceChild("cube_r472", CubeListBuilder.create().texOffs(109, 111).addBox(-0.5021F, -5.9598F, -0.4467F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.1312F, 4.4706F, 6.3246F, 0.9502F, -0.0094F, 0.174F));

		PartDefinition cube_r473 = bone2.addOrReplaceChild("cube_r473", CubeListBuilder.create().texOffs(98, 69).addBox(-0.5021F, -5.964F, -0.4751F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.1312F, 4.4706F, 6.3246F, 1.0374F, -0.0094F, 0.174F));

		PartDefinition cube_r474 = bone2.addOrReplaceChild("cube_r474", CubeListBuilder.create().texOffs(72, 114).addBox(-1.0F, 1.7223F, 1.0862F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.3F, -1.7F, 0.0F, 0.2531F, 0.0F, 0.1745F));

		PartDefinition cube_r475 = bone2.addOrReplaceChild("cube_r475", CubeListBuilder.create().texOffs(80, 38).addBox(-1.0F, -0.4522F, -1.3452F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3F, -1.7F, 0.0F, -0.0524F, 0.0F, 0.1745F));

		PartDefinition cube_r476 = bone2.addOrReplaceChild("cube_r476", CubeListBuilder.create().texOffs(59, 112).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(-0.778F, 1.3674F, -2.9544F, -0.8116F, 0.0F, 0.1745F));

		PartDefinition bone4 = basin.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.0052F, 3.3695F, 0.0452F, 0.0F, 0.0087F, -0.0524F));

		PartDefinition cube_r477 = bone4.addOrReplaceChild("cube_r477", CubeListBuilder.create().texOffs(116, 40).mirror().addBox(-0.5F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(0.2F, -1.703F, 3.884F, -1.5359F, 0.0F, 0.0F));

		PartDefinition cube_r478 = bone4.addOrReplaceChild("cube_r478", CubeListBuilder.create().texOffs(126, 102).mirror().addBox(-0.5F, -2.8629F, 2.5732F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.013F)).mirror(false), PartPose.offsetAndRotation(0.2F, -4.9019F, 2.1969F, -1.6406F, 0.0F, 0.0F));

		PartDefinition cube_r479 = bone4.addOrReplaceChild("cube_r479", CubeListBuilder.create().texOffs(120, 87).mirror().addBox(-0.5F, -2.8412F, 3.1973F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false)
				.texOffs(126, 22).mirror().addBox(-0.5F, -2.8412F, 2.4973F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.2F, -4.9019F, 2.1969F, -1.3788F, 0.0F, 0.0F));

		PartDefinition cube_r480 = bone4.addOrReplaceChild("cube_r480", CubeListBuilder.create().texOffs(14, 106).mirror().addBox(-0.5F, -0.8302F, 1.7022F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.001F)).mirror(false), PartPose.offsetAndRotation(0.2F, -4.9019F, 2.1969F, -0.7505F, 0.0F, 0.0F));

		PartDefinition cube_r481 = bone4.addOrReplaceChild("cube_r481", CubeListBuilder.create().texOffs(102, 61).mirror().addBox(-0.5F, -0.0004F, -0.0976F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.008F)).mirror(false), PartPose.offsetAndRotation(0.2F, -4.9019F, 2.1969F, -0.2967F, 0.0F, 0.0F));

		PartDefinition cube_r482 = bone4.addOrReplaceChild("cube_r482", CubeListBuilder.create().texOffs(116, 3).mirror().addBox(-0.5F, 0.1587F, 0.8492F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.2F, -4.9508F, -0.7393F, -1.4137F, 0.0F, 0.0F));

		PartDefinition cube_r483 = bone4.addOrReplaceChild("cube_r483", CubeListBuilder.create().texOffs(60, 103).mirror().addBox(-0.5F, -0.7649F, 1.2719F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(52, 119).mirror().addBox(-0.5F, 1.2351F, 2.2719F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.2F, -4.9508F, -0.7393F, -1.7628F, 0.0F, 0.0F));

		PartDefinition cube_r484 = bone4.addOrReplaceChild("cube_r484", CubeListBuilder.create().texOffs(121, 40).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(0.2F, -4.4511F, -2.7177F, -1.1083F, 0.0F, 0.0F));

		PartDefinition cube_r485 = bone4.addOrReplaceChild("cube_r485", CubeListBuilder.create().texOffs(121, 31).mirror().addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(0.2F, -4.7766F, -1.7722F, 0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r486 = bone4.addOrReplaceChild("cube_r486", CubeListBuilder.create().texOffs(121, 23).mirror().addBox(-0.5F, -0.0352F, -1.0469F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(0.2F, -4.9508F, -0.7393F, 0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r487 = bone4.addOrReplaceChild("cube_r487", CubeListBuilder.create().texOffs(108, 91).mirror().addBox(-0.5F, -0.5535F, -4.8913F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(0.2F, -4.9508F, -0.7393F, 0.5061F, 0.0F, 0.0F));

		PartDefinition cube_r488 = bone4.addOrReplaceChild("cube_r488", CubeListBuilder.create().texOffs(64, 89).mirror().addBox(-0.5F, -2.175F, -2.35F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.2F, -2.7758F, 1.4607F, -0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r489 = bone4.addOrReplaceChild("cube_r489", CubeListBuilder.create().texOffs(70, 82).mirror().addBox(-0.5F, -1.1F, -1.2F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.6954F, 1.0656F, -0.6917F, -0.2356F, 0.0F, -0.1745F));

		PartDefinition cube_r490 = bone4.addOrReplaceChild("cube_r490", CubeListBuilder.create().texOffs(79, 110).mirror().addBox(-0.5F, -0.2403F, -1.637F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.5591F, 1.26F, -3.144F, 0.4582F, -0.1719F, -0.1597F));

		PartDefinition cube_r491 = bone4.addOrReplaceChild("cube_r491", CubeListBuilder.create().texOffs(28, 126).mirror().addBox(-0.8255F, 1.724F, -4.0776F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(2.1591F, 5.26F, -8.044F, 0.6827F, -0.0071F, 0.0603F));

		PartDefinition cube_r492 = bone4.addOrReplaceChild("cube_r492", CubeListBuilder.create().texOffs(33, 89).mirror().addBox(-0.8255F, 2.9456F, -3.6115F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(2.1591F, 5.26F, -8.044F, 0.4646F, -0.0071F, 0.0603F));

		PartDefinition cube_r493 = bone4.addOrReplaceChild("cube_r493", CubeListBuilder.create().texOffs(69, 97).mirror().addBox(-0.8255F, 2.8567F, -3.5661F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(126, 40).mirror().addBox(-0.8255F, 2.8567F, -0.9661F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(2.1591F, 5.26F, -8.044F, 0.77F, -0.0071F, 0.0603F));

		PartDefinition cube_r494 = bone4.addOrReplaceChild("cube_r494", CubeListBuilder.create().texOffs(43, 127).mirror().addBox(-0.8255F, -3.48F, -4.3856F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(2.1591F, 5.26F, -8.044F, 2.1663F, -0.0071F, 0.0603F));

		PartDefinition cube_r495 = bone4.addOrReplaceChild("cube_r495", CubeListBuilder.create().texOffs(108, 99).mirror().addBox(-0.8255F, -4.4919F, 0.8849F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F)).mirror(false)
				.texOffs(120, 16).mirror().addBox(-0.8255F, -5.0919F, 1.8849F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(2.1591F, 5.26F, -8.044F, -2.8079F, -0.0071F, 0.0603F));

		PartDefinition cube_r496 = bone4.addOrReplaceChild("cube_r496", CubeListBuilder.create().texOffs(7, 111).mirror().addBox(-0.8255F, 2.0483F, 3.3073F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(2.1591F, 5.26F, -8.044F, -1.3244F, -0.0071F, 0.0603F));

		PartDefinition cube_r497 = bone4.addOrReplaceChild("cube_r497", CubeListBuilder.create().texOffs(29, 119).mirror().addBox(-0.8255F, 3.6354F, -2.9573F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(2.1591F, 5.26F, -8.044F, 0.1155F, -0.0071F, 0.0603F));

		PartDefinition cube_r498 = bone4.addOrReplaceChild("cube_r498", CubeListBuilder.create().texOffs(22, 88).mirror().addBox(-0.8255F, -0.736F, -6.2945F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(2.1591F, 5.26F, -8.044F, 1.2063F, -0.0071F, 0.0603F));

		PartDefinition cube_r499 = bone4.addOrReplaceChild("cube_r499", CubeListBuilder.create().texOffs(0, 94).mirror().addBox(-0.8255F, -1.0098F, -6.3243F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.196F)).mirror(false)
				.texOffs(126, 3).mirror().addBox(-0.8255F, -1.1098F, -6.3243F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(2.1591F, 5.26F, -8.044F, 1.154F, -0.0071F, 0.0603F));

		PartDefinition cube_r500 = bone4.addOrReplaceChild("cube_r500", CubeListBuilder.create().texOffs(44, 89).mirror().addBox(-0.8255F, -0.4166F, -6.3796F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(2.1591F, 5.26F, -8.044F, 0.9445F, -0.0071F, 0.0603F));

		PartDefinition cube_r501 = bone4.addOrReplaceChild("cube_r501", CubeListBuilder.create().texOffs(111, 8).mirror().addBox(-0.8255F, -0.1379F, -2.7997F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(2.1591F, 5.26F, -8.044F, 0.9794F, -0.0071F, 0.0603F));

		PartDefinition cube_r502 = bone4.addOrReplaceChild("cube_r502", CubeListBuilder.create().texOffs(91, 45).mirror().addBox(-0.8255F, -0.2813F, -2.7874F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(2.1591F, 5.26F, -8.044F, 0.8922F, -0.0071F, 0.0603F));

		PartDefinition cube_r503 = bone4.addOrReplaceChild("cube_r503", CubeListBuilder.create().texOffs(96, 56).mirror().addBox(-0.7767F, -0.247F, -2.6892F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.7591F, 3.56F, -6.244F, 0.8806F, -0.0857F, -0.1143F));

		PartDefinition cube_r504 = bone4.addOrReplaceChild("cube_r504", CubeListBuilder.create().texOffs(102, 110).mirror().addBox(-0.8255F, 0.0451F, -1.7987F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(2.1591F, 5.26F, -8.044F, 0.8747F, -0.0071F, 0.0603F));

		PartDefinition cube_r505 = bone4.addOrReplaceChild("cube_r505", CubeListBuilder.create().texOffs(93, 64).mirror().addBox(-0.7767F, -0.3561F, -2.7024F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.7591F, 3.56F, -6.244F, 0.7934F, -0.0857F, -0.1143F));

		PartDefinition cube_r506 = bone4.addOrReplaceChild("cube_r506", CubeListBuilder.create().texOffs(94, 95).mirror().addBox(-0.5F, -0.5885F, -4.1331F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(39, 95).mirror().addBox(-0.5F, -0.6885F, -4.1331F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.5591F, 1.26F, -3.144F, 0.7375F, -0.1719F, -0.1597F));

		PartDefinition cube_r507 = bone4.addOrReplaceChild("cube_r507", CubeListBuilder.create().texOffs(110, 73).mirror().addBox(-0.5F, -0.5465F, -1.5769F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.5591F, 1.26F, -3.144F, 0.6327F, -0.1719F, -0.1597F));

		PartDefinition cube_r508 = bone4.addOrReplaceChild("cube_r508", CubeListBuilder.create().texOffs(72, 110).mirror().addBox(-0.5F, -0.6F, -0.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.001F)).mirror(false), PartPose.offsetAndRotation(0.7945F, 1.4605F, -2.1533F, -0.0611F, 0.0F, -0.1745F));

		PartDefinition cube_r509 = bone4.addOrReplaceChild("cube_r509", CubeListBuilder.create().texOffs(63, 118).mirror().addBox(-0.5F, -1.5F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.6165F, 6.6402F, 10.8846F, 1.0187F, 0.0244F, -0.1726F));

		PartDefinition cube_r510 = bone4.addOrReplaceChild("cube_r510", CubeListBuilder.create().texOffs(27, 94).mirror().addBox(-0.5F, -5.0F, -0.375F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.3065F, 5.2488F, 8.1669F, 1.0623F, 0.0244F, -0.1726F));

		PartDefinition cube_r511 = bone4.addOrReplaceChild("cube_r511", CubeListBuilder.create().texOffs(26, 103).mirror().addBox(-0.3711F, -0.3361F, -0.1683F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(1.1312F, 5.1706F, 6.9246F, 0.9925F, 0.0244F, -0.1726F));

		PartDefinition cube_r512 = bone4.addOrReplaceChild("cube_r512", CubeListBuilder.create().texOffs(26, 110).mirror().addBox(-0.4979F, -6.2629F, -0.0168F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(1.1312F, 4.4706F, 6.3246F, 1.212F, 0.0094F, -0.174F));

		PartDefinition cube_r513 = bone4.addOrReplaceChild("cube_r513", CubeListBuilder.create().texOffs(109, 111).mirror().addBox(-0.4979F, -5.9598F, -0.4467F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.1312F, 4.4706F, 6.3246F, 0.9502F, 0.0094F, -0.174F));

		PartDefinition cube_r514 = bone4.addOrReplaceChild("cube_r514", CubeListBuilder.create().texOffs(98, 69).mirror().addBox(-0.4979F, -5.964F, -0.4751F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.1312F, 4.4706F, 6.3246F, 1.0374F, 0.0094F, -0.174F));

		PartDefinition cube_r515 = bone4.addOrReplaceChild("cube_r515", CubeListBuilder.create().texOffs(72, 114).mirror().addBox(0.0F, 1.7223F, 1.0862F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.3F, -1.7F, 0.0F, 0.2531F, 0.0F, -0.1745F));

		PartDefinition cube_r516 = bone4.addOrReplaceChild("cube_r516", CubeListBuilder.create().texOffs(80, 38).mirror().addBox(0.0F, -0.4522F, -1.3452F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3F, -1.7F, 0.0F, -0.0524F, 0.0F, -0.1745F));

		PartDefinition cube_r517 = bone4.addOrReplaceChild("cube_r517", CubeListBuilder.create().texOffs(59, 112).mirror().addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.001F)).mirror(false), PartPose.offsetAndRotation(0.778F, 1.3674F, -2.9544F, -0.8116F, 0.0F, -0.1745F));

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