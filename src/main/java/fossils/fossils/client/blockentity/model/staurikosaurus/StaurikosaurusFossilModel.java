package fossils.fossils.client.blockentity.model.staurikosaurus;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class StaurikosaurusFossilModel extends SkullModelBase {
	private final ModelPart fossil;
	private final ModelPart root;
	private final ModelPart basin;
	private final ModelPart body;
	private final ModelPart body2;
	private final ModelPart chest;
	private final ModelPart neck1;
	private final ModelPart neck2;
	private final ModelPart neck3;
	private final ModelPart neck4;
	private final ModelPart head1;
	private final ModelPart jaw1;
	private final ModelPart leftFace;
	private final ModelPart rightFace;
	private final ModelPart upperarm2;
	private final ModelPart lowerarm2;
	private final ModelPart hand2;
	private final ModelPart hand3;
	private final ModelPart hand4;
	private final ModelPart upperarm3;
	private final ModelPart lowerarm3;
	private final ModelPart hand5;
	private final ModelPart hand6;
	private final ModelPart hand7;
	private final ModelPart bone;
	private final ModelPart bone3;
	private final ModelPart tail1;
	private final ModelPart tail2;
	private final ModelPart tail3;
	private final ModelPart tail4;
	private final ModelPart tail5;
	private final ModelPart tail6;
	private final ModelPart tail7;
	private final ModelPart tail8;
	private final ModelPart upperleg1;
	private final ModelPart lowerleg1;
	private final ModelPart feet1;
	private final ModelPart toes1;
	private final ModelPart toes2;
	private final ModelPart upperleg2;
	private final ModelPart lowerleg2;
	private final ModelPart feet2;
	private final ModelPart toes3;
	private final ModelPart toes4;
	private final ModelPart bone2;
	private final ModelPart bone4;

	public StaurikosaurusFossilModel(ModelPart root) {
		this.fossil = root.getChild("fossil");
		this.root = this.fossil.getChild("root");
		this.basin = this.root.getChild("basin");
		this.body = this.basin.getChild("body");
		this.body2 = this.body.getChild("body2");
		this.chest = this.body2.getChild("chest");
		this.neck1 = this.chest.getChild("neck1");
		this.neck2 = this.neck1.getChild("neck2");
		this.neck3 = this.neck2.getChild("neck3");
		this.neck4 = this.neck3.getChild("neck4");
		this.head1 = this.neck4.getChild("head1");
		this.jaw1 = this.head1.getChild("jaw1");
		this.leftFace = this.head1.getChild("leftFace");
		this.rightFace = this.head1.getChild("rightFace");
		this.upperarm2 = this.chest.getChild("upperarm2");
		this.lowerarm2 = this.upperarm2.getChild("lowerarm2");
		this.hand2 = this.lowerarm2.getChild("hand2");
		this.hand3 = this.lowerarm2.getChild("hand3");
		this.hand4 = this.lowerarm2.getChild("hand4");
		this.upperarm3 = this.chest.getChild("upperarm3");
		this.lowerarm3 = this.upperarm3.getChild("lowerarm3");
		this.hand5 = this.lowerarm3.getChild("hand5");
		this.hand6 = this.lowerarm3.getChild("hand6");
		this.hand7 = this.lowerarm3.getChild("hand7");
		this.bone = this.chest.getChild("bone");
		this.bone3 = this.chest.getChild("bone3");
		this.tail1 = this.basin.getChild("tail1");
		this.tail2 = this.tail1.getChild("tail2");
		this.tail3 = this.tail2.getChild("tail3");
		this.tail4 = this.tail3.getChild("tail4");
		this.tail5 = this.tail4.getChild("tail5");
		this.tail6 = this.tail5.getChild("tail6");
		this.tail7 = this.tail6.getChild("tail7");
		this.tail8 = this.tail7.getChild("tail8");
		this.upperleg1 = this.basin.getChild("upperleg1");
		this.lowerleg1 = this.upperleg1.getChild("lowerleg1");
		this.feet1 = this.lowerleg1.getChild("feet1");
		this.toes1 = this.feet1.getChild("toes1");
		this.toes2 = this.toes1.getChild("toes2");
		this.upperleg2 = this.basin.getChild("upperleg2");
		this.lowerleg2 = this.upperleg2.getChild("lowerleg2");
		this.feet2 = this.lowerleg2.getChild("feet2");
		this.toes3 = this.feet2.getChild("toes3");
		this.toes4 = this.toes3.getChild("toes4");
		this.bone2 = this.basin.getChild("bone2");
		this.bone4 = this.basin.getChild("bone4");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition fossil = partdefinition.addOrReplaceChild("fossil", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition root = fossil.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, -19.0F, 0.0F));

		PartDefinition basin = root.addOrReplaceChild("basin", CubeListBuilder.create().texOffs(67, 108).addBox(0.2F, -2.0021F, -2.8674F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offset(-0.2F, -8.8015F, -0.4651F));

		PartDefinition cube_r1 = basin.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(96, 108).addBox(0.7F, -1.3744F, 5.0452F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(29, 0).mirror().addBox(-1.8F, 0.9256F, 1.0452F, 2.0F, 0.0F, 9.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(29, 0).addBox(1.2F, 0.9256F, 1.0452F, 2.0F, 0.0F, 9.0F, new CubeDeformation(0.0F))
				.texOffs(25, 26).addBox(0.2F, -0.0744F, 0.0452F, 1.0F, 2.0F, 10.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(-0.5F, -0.6107F, -3.9205F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r2 = basin.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(93, 108).addBox(0.7F, -0.8881F, 0.0446F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -0.0107F, 5.0795F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r3 = basin.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(108, 71).addBox(0.7F, -1.0544F, -0.0452F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -0.2107F, 3.1795F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r4 = basin.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(70, 108).addBox(0.7F, -1.4246F, -0.9658F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -0.3107F, 0.0795F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r5 = basin.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(33, 85).addBox(0.0F, -1.5F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 2.8533F, 5.4454F, 0.6981F, 0.0F, 0.0F));

		PartDefinition body = basin.addOrReplaceChild("body", CubeListBuilder.create().texOffs(50, 10).addBox(-0.3F, -0.0688F, -7.0294F, 1.0F, 2.0F, 7.0F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-2.3F, 7.9358F, -7.2814F, 5.0F, 3.0F, 9.0F, new CubeDeformation(0.0F))
				.texOffs(107, 98).addBox(0.2F, -1.2409F, -7.0235F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(5, 108).addBox(0.2F, -1.4199F, -1.025F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6791F, -3.7667F, 0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r6 = body.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(108, 4).addBox(0.6F, -1.3F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4F, -0.0269F, -2.5243F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r7 = body.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(108, 0).addBox(0.6F, -1.2F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4F, -0.0339F, -4.5239F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r8 = body.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(69, 6).mirror().addBox(-6.939F, -2.1009F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3F, 0.7749F, -6.5449F, -0.0068F, 0.2791F, -1.4229F));

		PartDefinition cube_r9 = body.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(92, 39).mirror().addBox(-2.7934F, -0.6088F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3F, 0.7749F, -6.5449F, 0.1575F, 0.2315F, -0.7928F));

		PartDefinition cube_r10 = body.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(80, 75).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3F, 0.7749F, -6.5449F, 0.2649F, 0.0892F, -0.1447F));

		PartDefinition cube_r11 = body.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(7, 58).mirror().addBox(-5.939F, -2.1009F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3F, 0.7749F, -4.5449F, -0.0068F, 0.2791F, -1.4927F));

		PartDefinition cube_r12 = body.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(92, 79).mirror().addBox(-2.7934F, -0.6088F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3F, 0.7749F, -4.5449F, 0.1575F, 0.2315F, -0.8626F));

		PartDefinition cube_r13 = body.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(99, 79).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3F, 0.7749F, -4.5449F, 0.2649F, 0.0892F, -0.2145F));

		PartDefinition cube_r14 = body.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(48, 36).mirror().addBox(-4.939F, -2.1009F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3F, 0.7749F, -2.5449F, -0.0074F, 0.2093F, -1.5627F));

		PartDefinition cube_r15 = body.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(96, 73).mirror().addBox(-2.7934F, -0.6088F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3F, 0.7749F, -2.5449F, 0.1152F, 0.1752F, -0.9409F));

		PartDefinition cube_r16 = body.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(104, 81).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3F, 0.7749F, -2.5449F, 0.1977F, 0.0694F, -0.2897F));

		PartDefinition cube_r17 = body.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(97, 87).mirror().addBox(-3.939F, -2.1009F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3F, 0.7749F, -0.5449F, -0.0085F, 0.0784F, -1.6152F));

		PartDefinition cube_r18 = body.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(97, 41).mirror().addBox(-2.7934F, -0.6088F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3F, 0.7749F, -0.5449F, 0.0381F, 0.069F, -1.0027F));

		PartDefinition cube_r19 = body.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(40, 107).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3F, 0.7749F, -0.5449F, 0.0722F, 0.0316F, -0.3484F));

		PartDefinition cube_r20 = body.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(40, 107).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.7749F, -0.5449F, 0.0722F, -0.0316F, 0.3484F));

		PartDefinition cube_r21 = body.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(97, 41).addBox(0.7933F, -0.6088F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.7749F, -0.5449F, 0.0381F, -0.069F, 1.0027F));

		PartDefinition cube_r22 = body.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(97, 87).addBox(1.939F, -2.1009F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.7749F, -0.5449F, -0.0085F, -0.0784F, 1.6152F));

		PartDefinition cube_r23 = body.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(104, 81).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.7749F, -2.5449F, 0.1977F, -0.0694F, 0.2897F));

		PartDefinition cube_r24 = body.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(96, 73).addBox(0.7933F, -0.6088F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.7749F, -2.5449F, 0.1152F, -0.1752F, 0.9409F));

		PartDefinition cube_r25 = body.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(48, 36).addBox(1.939F, -2.1009F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.7749F, -2.5449F, -0.0074F, -0.2093F, 1.5627F));

		PartDefinition cube_r26 = body.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(99, 79).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.7749F, -4.5449F, 0.2649F, -0.0892F, 0.2145F));

		PartDefinition cube_r27 = body.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(92, 79).addBox(0.7933F, -0.6088F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.7749F, -4.5449F, 0.1575F, -0.2315F, 0.8626F));

		PartDefinition cube_r28 = body.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(7, 58).addBox(1.939F, -2.1009F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.7749F, -4.5449F, -0.0068F, -0.2791F, 1.4927F));

		PartDefinition cube_r29 = body.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(80, 75).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.7749F, -6.5449F, 0.2649F, -0.0892F, 0.1447F));

		PartDefinition cube_r30 = body.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(92, 39).addBox(0.7933F, -0.6088F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.7749F, -6.5449F, 0.1575F, -0.2315F, 0.7928F));

		PartDefinition cube_r31 = body.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(69, 6).addBox(1.939F, -2.1009F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.7749F, -6.5449F, -0.0068F, -0.2791F, 1.4229F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create().texOffs(7, 60).addBox(-0.9F, -0.5374F, -4.8909F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 0.4686F, -7.1385F, 0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r32 = body2.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(29, 10).mirror().addBox(-8.939F, -2.1009F, -0.5F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.3062F, -3.4064F, -0.007F, 0.2616F, -1.3531F));

		PartDefinition cube_r33 = body2.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(97, 43).mirror().addBox(-2.7934F, -0.6088F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.3062F, -3.4064F, 0.1468F, 0.2174F, -0.7253F));

		PartDefinition cube_r34 = body2.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(48, 107).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.3062F, -3.4064F, 0.2481F, 0.0843F, -0.0763F));

		PartDefinition cube_r35 = body2.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(52, 8).mirror().addBox(-7.939F, -2.1009F, -0.5F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.3062F, -1.4064F, -0.0073F, 0.2267F, -1.3881F));

		PartDefinition cube_r36 = body2.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(97, 45).mirror().addBox(-2.7934F, -0.6088F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.3062F, -1.4064F, 0.1257F, 0.1893F, -0.7645F));

		PartDefinition cube_r37 = body2.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(59, 107).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, 0.3062F, -1.4064F, 0.2145F, 0.0744F, -0.1139F));

		PartDefinition cube_r38 = body2.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(59, 107).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.3062F, -1.4064F, 0.2145F, -0.0744F, 0.1139F));

		PartDefinition cube_r39 = body2.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(97, 45).addBox(0.7933F, -0.6088F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.3062F, -1.4064F, 0.1257F, -0.1893F, 0.7645F));

		PartDefinition cube_r40 = body2.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(52, 8).addBox(1.939F, -2.1009F, -0.5F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.3062F, -1.4064F, -0.0073F, -0.2267F, 1.3881F));

		PartDefinition cube_r41 = body2.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(48, 107).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.3062F, -3.4064F, 0.2481F, -0.0843F, 0.0763F));

		PartDefinition cube_r42 = body2.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(97, 43).addBox(0.7933F, -0.6088F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.3062F, -3.4064F, 0.1468F, -0.2174F, 0.7253F));

		PartDefinition cube_r43 = body2.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(29, 10).addBox(1.939F, -2.1009F, -0.5F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 0.3062F, -3.4064F, -0.007F, -0.2616F, 1.3531F));

		PartDefinition cube_r44 = body2.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(52, 0).addBox(-2.5F, -2.6209F, -1.0684F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 9.4219F, -3.5678F, -0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r45 = body2.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(45, 107).addBox(0.6F, -1.3F, -0.1F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -0.5165F, -1.785F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r46 = body2.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(82, 85).addBox(0.6F, -1.3F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, -0.5235F, -3.8857F, -0.0436F, 0.0F, 0.0F));

		PartDefinition chest = body2.addOrReplaceChild("chest", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, -0.5376F, -4.9586F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r47 = chest.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(109, 31).addBox(0.6F, -2.1F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.839F, -6.7057F, 0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r48 = chest.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(11, 109).addBox(0.6F, -2.1F, 2.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(8, 109).addBox(0.6F, -2.1F, 4.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(102, 108).addBox(0.6F, -2.325F, 6.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(19, 50).addBox(0.1F, -1.0F, 0.0F, 1.0F, 2.0F, 7.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(-0.5F, 1.839F, -6.7057F, 0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r49 = chest.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(75, 107).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 0.8104F, -0.2827F, 0.4F, 0.1274F, -0.0254F));

		PartDefinition cube_r50 = chest.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(97, 47).mirror().addBox(-2.7934F, -0.6088F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 0.8104F, -0.2827F, 0.2456F, 0.3426F, -0.663F));

		PartDefinition cube_r51 = chest.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(67, 21).mirror().addBox(-8.939F, -2.1009F, -0.5F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 0.8104F, -0.2827F, -0.0056F, 0.4187F, -1.3178F));

		PartDefinition cube_r52 = chest.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(107, 83).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 1.2104F, -2.2827F, 0.5021F, 0.1546F, -0.0459F));

		PartDefinition cube_r53 = chest.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(67, 75).mirror().addBox(-6.939F, -2.1009F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 1.2104F, -2.2827F, -0.0045F, 0.5234F, -1.3522F));

		PartDefinition cube_r54 = chest.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(97, 49).mirror().addBox(-2.7934F, -0.6088F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 1.2104F, -2.2827F, 0.3163F, 0.4243F, -0.6714F));

		PartDefinition cube_r55 = chest.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(87, 33).mirror().addBox(-4.939F, -2.1009F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 1.5104F, -4.2827F, -0.0035F, 0.6107F, -1.4215F));

		PartDefinition cube_r56 = chest.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(97, 51).mirror().addBox(-2.7934F, -0.6088F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 1.5104F, -4.2827F, 0.3793F, 0.4909F, -0.7134F));

		PartDefinition cube_r57 = chest.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(107, 92).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 1.5104F, -4.2827F, 0.5879F, 0.1761F, -0.1016F));

		PartDefinition cube_r58 = chest.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(20, 67).mirror().addBox(-0.4651F, 0.4F, -0.2985F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.001F)).mirror(false), PartPose.offsetAndRotation(-0.3F, 8.0347F, -1.3252F, -0.1458F, -0.9502F, 0.7849F));

		PartDefinition cube_r59 = chest.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(57, 50).mirror().addBox(-0.5091F, -0.0047F, -0.3248F, 1.0F, 0.0F, 6.0F, new CubeDeformation(0.001F)).mirror(false), PartPose.offsetAndRotation(-0.3F, 8.5347F, -0.4252F, -0.1244F, -0.7782F, 0.2525F));

		PartDefinition cube_r60 = chest.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(36, 57).mirror().addBox(-0.5091F, -0.0047F, -0.7248F, 1.0F, 0.0F, 7.0F, new CubeDeformation(0.001F)).mirror(false), PartPose.offsetAndRotation(-0.3F, 8.5347F, -0.4252F, -0.1238F, -0.5863F, 0.2513F));

		PartDefinition cube_r61 = chest.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(67, 15).mirror().addBox(-1.4651F, 0.3F, -0.9985F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.001F)).mirror(false), PartPose.offsetAndRotation(-0.3F, 8.0347F, -1.3252F, -0.6358F, -1.3239F, 1.5301F));

		PartDefinition cube_r62 = chest.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(108, 12).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 1.5104F, -6.2827F, 0.6011F, 0.4037F, -0.4786F));

		PartDefinition cube_r63 = chest.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(91, 57).mirror().addBox(-3.7934F, -0.6088F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 1.5104F, -6.2827F, 0.2248F, 0.6793F, -1.1801F));

		PartDefinition cube_r64 = chest.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(67, 15).addBox(0.4651F, 0.3F, -0.9985F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.5F, 8.0347F, -1.3252F, -0.6358F, 1.3239F, -1.5301F));

		PartDefinition cube_r65 = chest.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(36, 57).addBox(-0.4909F, -0.0047F, -0.7248F, 1.0F, 0.0F, 7.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.5F, 8.5347F, -0.4252F, -0.1238F, 0.5863F, -0.2513F));

		PartDefinition cube_r66 = chest.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(57, 50).addBox(-0.4909F, -0.0047F, -0.3248F, 1.0F, 0.0F, 6.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.5F, 8.5347F, -0.4252F, -0.1244F, 0.7782F, -0.2525F));

		PartDefinition cube_r67 = chest.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(20, 67).addBox(-0.5349F, 0.4F, -0.2985F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.5F, 8.0347F, -1.3252F, -0.1458F, 0.9502F, -0.7849F));

		PartDefinition cube_r68 = chest.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(69, 0).addBox(-0.5F, -0.1F, -2.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.1F, 8.0347F, -1.3252F, -0.1833F, 0.0F, 0.0F));

		PartDefinition cube_r69 = chest.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(108, 12).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 1.5104F, -6.2827F, 0.6011F, -0.4037F, 0.4786F));

		PartDefinition cube_r70 = chest.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(91, 57).addBox(0.7933F, -0.6088F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 1.5104F, -6.2827F, 0.2248F, -0.6793F, 1.1801F));

		PartDefinition cube_r71 = chest.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(107, 92).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 1.5104F, -4.2827F, 0.5879F, -0.1761F, 0.1016F));

		PartDefinition cube_r72 = chest.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(97, 51).addBox(0.7933F, -0.6088F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 1.5104F, -4.2827F, 0.3793F, -0.4909F, 0.7134F));

		PartDefinition cube_r73 = chest.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(87, 33).addBox(1.939F, -2.1009F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 1.5104F, -4.2827F, -0.0035F, -0.6107F, 1.4215F));

		PartDefinition cube_r74 = chest.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(97, 49).addBox(0.7933F, -0.6088F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 1.2104F, -2.2827F, 0.3163F, -0.4243F, 0.6714F));

		PartDefinition cube_r75 = chest.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(67, 75).addBox(1.939F, -2.1009F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 1.2104F, -2.2827F, -0.0045F, -0.5234F, 1.3522F));

		PartDefinition cube_r76 = chest.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(107, 83).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 1.2104F, -2.2827F, 0.5021F, -0.1546F, 0.0459F));

		PartDefinition cube_r77 = chest.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(67, 21).addBox(1.939F, -2.1009F, -0.5F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 0.8104F, -0.2827F, -0.0056F, -0.4187F, 1.3178F));

		PartDefinition cube_r78 = chest.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(97, 47).addBox(0.7933F, -0.6088F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 0.8104F, -0.2827F, 0.2456F, -0.3426F, 0.663F));

		PartDefinition cube_r79 = chest.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(75, 107).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 0.8104F, -0.2827F, 0.4F, -0.1274F, 0.0254F));

		PartDefinition neck1 = chest.addOrReplaceChild("neck1", CubeListBuilder.create().texOffs(72, 48).addBox(-0.4F, -0.7056F, -3.8655F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.002F))
				.texOffs(80, 18).addBox(0.1F, -1.7056F, -1.8655F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5694F, -6.7967F, 0.0505F, 0.1743F, 0.0088F));

		PartDefinition cube_r80 = neck1.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(108, 108).addBox(0.6F, -0.6F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -1.2056F, -3.3655F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r81 = neck1.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(87, 73).mirror().addBox(-3.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, -0.159F, -1.4861F, 0.4559F, 0.9431F, -1.0344F));

		PartDefinition cube_r82 = neck1.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(89, 15).mirror().addBox(-3.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, -0.159F, -3.6861F, 0.4038F, 1.098F, -1.0819F));

		PartDefinition cube_r83 = neck1.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(89, 15).addBox(0.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, -0.159F, -3.6861F, 0.4038F, -1.098F, 1.0819F));

		PartDefinition cube_r84 = neck1.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(87, 73).addBox(0.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, -0.159F, -1.4861F, 0.4559F, -0.9431F, 1.0344F));

		PartDefinition neck2 = neck1.addOrReplaceChild("neck2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0603F, -3.8577F, -0.5111F, 0.1737F, -0.0469F));

		PartDefinition cube_r85 = neck2.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(109, 105).addBox(0.6F, -1.1F, 5.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(80, 23).addBox(0.1F, -0.1F, 4.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.7561F, -6.8926F, 0.2094F, 0.0F, 0.0F));

		PartDefinition cube_r86 = neck2.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(97, 81).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 0.1807F, -1.6284F, 1.4051F, 1.3515F, -0.1426F));

		PartDefinition cube_r87 = neck2.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(97, 81).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 0.1807F, -1.6284F, 1.4051F, -1.3515F, 0.1426F));

		PartDefinition neck3 = neck2.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, 0.431F, -2.8729F, 0.0994F, 0.1902F, 0.1273F));

		PartDefinition cube_r88 = neck3.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(110, 14).addBox(0.6F, -2.0F, 0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(0, 110).addBox(0.6F, -2.0F, 2.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(68, 81).addBox(0.1F, -1.0F, 0.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, 0.8012F, -3.3445F, 0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r89 = neck3.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(41, 76).mirror().addBox(-2.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1F, 0.2217F, -0.7814F, 0.7327F, 1.24F, -0.8579F));

		PartDefinition cube_r90 = neck3.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(107, 94).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1F, 0.4217F, -2.7814F, 1.138F, 1.2835F, -0.4242F));

		PartDefinition cube_r91 = neck3.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(107, 94).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1F, 0.4217F, -2.7814F, 1.138F, -1.2835F, 0.4242F));

		PartDefinition cube_r92 = neck3.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(41, 76).addBox(0.0F, 0.0F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1F, 0.2217F, -0.7814F, 0.7327F, -1.24F, 0.8579F));

		PartDefinition neck4 = neck3.addOrReplaceChild("neck4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.36F, -2.8054F, 0.0875F, 0.082F, 0.0298F));

		PartDefinition cube_r93 = neck4.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(105, 108).addBox(0.6F, -2.2F, 1.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(80, 8).addBox(0.1F, -1.0F, 0.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, 0.8012F, -3.3445F, 0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r94 = neck4.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(107, 96).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1F, 0.2616F, -1.776F, 0.7057F, 1.2397F, -0.8446F));

		PartDefinition cube_r95 = neck4.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(107, 96).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1F, 0.2616F, -1.776F, 0.7057F, -1.2397F, 0.8446F));

		PartDefinition head1 = neck4.addOrReplaceChild("head1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.52F, 0.5047F, -2.8429F, 0.1219F, 0.0885F, -0.2505F));

		PartDefinition cube_r96 = head1.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(104, 86).addBox(-0.5F, -0.45F, -0.325F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F))
				.texOffs(39, 104).addBox(-0.5F, -0.45F, -0.725F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.08F, 0.8426F, -10.9018F, 1.582F, 0.0F, 0.0F));

		PartDefinition cube_r97 = head1.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(97, 98).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.08F, -0.6834F, -10.8433F, 1.7478F, 0.0F, 0.0F));

		PartDefinition cube_r98 = head1.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(104, 37).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.08F, 0.1705F, -11.3637F, 1.0235F, 0.0F, 0.0F));

		PartDefinition cube_r99 = head1.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(89, 0).addBox(-0.42F, 0.1596F, -0.0605F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.4966F, -6.6417F, 0.2555F, 0.0F, 0.0F));

		PartDefinition cube_r100 = head1.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(87, 68).addBox(-0.42F, 0.0723F, 0.9898F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -0.8754F, -10.5462F, 0.1377F, 0.0F, 0.0F));

		PartDefinition cube_r101 = head1.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(89, 22).addBox(-0.42F, 0.1107F, -1.9804F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.4966F, -6.6417F, 0.1857F, 0.0F, 0.0F));

		PartDefinition cube_r102 = head1.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(67, 77).addBox(-1.92F, 1.0038F, -1.7639F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5F, -1.3858F, 0.3395F, 0.096F, 0.0F, 0.0F));

		PartDefinition cube_r103 = head1.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(30, 76).addBox(-1.92F, -0.65F, -1.075F, 3.0F, 1.0F, 2.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.5F, 0.7705F, -0.4554F, -0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r104 = head1.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(67, 23).addBox(-1.92F, -2.3273F, -0.0323F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.5F, 1.1642F, -4.3355F, -0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r105 = head1.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(74, 36).addBox(-1.5F, -0.925F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(0.08F, -0.1637F, -3.6693F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r106 = head1.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(75, 64).addBox(-1.92F, 0.1285F, -2.0434F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(0.5F, -2.3358F, -3.1355F, 0.2443F, 0.0F, 0.0F));

		PartDefinition cube_r107 = head1.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(84, 59).addBox(-1.5F, -1.1F, -0.825F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(0.08F, -0.3773F, -2.1052F, -0.5934F, 0.0F, 0.0F));

		PartDefinition cube_r108 = head1.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(73, 59).addBox(-1.5F, 0.0F, -0.5F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(0.08F, -1.2575F, -1.4159F, 0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r109 = head1.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(79, 101).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.014F)), PartPose.offsetAndRotation(0.08F, -0.6036F, -1.2645F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r110 = head1.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(88, 106).addBox(-0.5F, 0.55F, 0.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F))
				.texOffs(87, 89).addBox(-0.5F, 0.025F, -0.65F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.08F, -2.1595F, -1.5874F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r111 = head1.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(36, 100).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.08F, -2.2222F, -2.1841F, -0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r112 = head1.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(59, 81).addBox(-1.92F, 0.2319F, 0.0475F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -2.4358F, -3.2355F, 0.0175F, 0.0F, 0.0F));

		PartDefinition jaw1 = head1.addOrReplaceChild("jaw1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.4728F, 0.8854F, 0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r113 = jaw1.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(101, 102).mirror().addBox(-0.025F, -1.125F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)).mirror(false)
				.texOffs(101, 102).addBox(1.865F, -1.125F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(-1.34F, 0.3664F, 1.082F, 1.2217F, 0.0F, 0.0F));

		PartDefinition cube_r114 = jaw1.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(103, 0).mirror().addBox(-0.025F, -0.0065F, -0.0454F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false)
				.texOffs(5, 105).mirror().addBox(-0.025F, -0.0065F, 0.3546F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false)
				.texOffs(5, 105).addBox(1.865F, -0.0065F, 0.3546F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F))
				.texOffs(103, 0).addBox(1.865F, -0.0065F, -0.0454F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-1.34F, -0.3809F, -1.1215F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r115 = jaw1.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(103, 3).mirror().addBox(-0.025F, 0.0123F, -1.0157F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.002F)).mirror(false)
				.texOffs(103, 3).addBox(1.865F, 0.0123F, -1.0157F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.002F)), PartPose.offsetAndRotation(-1.34F, -0.4086F, -1.1395F, -0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r116 = jaw1.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(80, 13).mirror().addBox(-0.025F, -0.6462F, -2.5874F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.005F)).mirror(false)
				.texOffs(80, 13).addBox(1.865F, -0.6462F, -2.5874F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-1.34F, 0.3867F, 0.5872F, 0.2269F, 0.0F, 0.0F));

		PartDefinition cube_r117 = jaw1.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(103, 6).mirror().addBox(-0.025F, -1.49F, -1.7125F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false)
				.texOffs(15, 105).mirror().addBox(-0.025F, -1.49F, -1.4125F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false)
				.texOffs(15, 105).addBox(1.865F, -1.49F, -1.4125F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F))
				.texOffs(103, 6).addBox(1.865F, -1.49F, -1.7125F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-1.34F, 1.7664F, -1.218F, 0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r118 = jaw1.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(48, 92).mirror().addBox(-1.046F, -0.5396F, -0.7096F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.4439F, 0.6064F, -3.024F, 0.2007F, -0.096F, 0.0F));

		PartDefinition cube_r119 = jaw1.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(103, 9).mirror().addBox(-1.093F, -0.4386F, -1.3205F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F)).mirror(false), PartPose.offsetAndRotation(-0.4439F, 0.6064F, -3.024F, 0.0264F, -0.1832F, -0.0015F));

		PartDefinition cube_r120 = jaw1.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(10, 103).mirror().addBox(-1.1345F, -0.4386F, -1.7733F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(-0.4439F, 0.6064F, -3.024F, 0.0269F, -0.2705F, -0.0039F));

		PartDefinition cube_r121 = jaw1.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(33, 70).mirror().addBox(-0.8808F, -0.8328F, -5.6919F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4439F, 0.6064F, -3.024F, 0.1812F, -0.1221F, 0.0038F));

		PartDefinition cube_r122 = jaw1.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(12, 92).mirror().addBox(-0.3893F, 0.1628F, -7.6455F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(103, 72).mirror().addBox(-0.3893F, -0.4372F, -7.3455F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false)
				.texOffs(84, 103).mirror().addBox(-0.3893F, -0.5372F, -6.3455F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-0.4439F, 0.6064F, -3.024F, 0.0066F, -0.0349F, 0.0044F));

		PartDefinition cube_r123 = jaw1.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(89, 103).mirror().addBox(-0.8808F, -0.6372F, -5.298F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false)
				.texOffs(105, 15).mirror().addBox(-0.8808F, -0.8372F, -4.298F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false)
				.texOffs(20, 105).mirror().addBox(-0.8808F, -0.9372F, -3.298F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-0.4439F, 0.6064F, -3.024F, 0.0067F, -0.1221F, 0.0038F));

		PartDefinition cube_r124 = jaw1.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(102, 99).mirror().addBox(-0.9212F, 0.8632F, -0.6858F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4439F, 0.6064F, -3.024F, -1.2064F, -0.1396F, 0.0038F));

		PartDefinition cube_r125 = jaw1.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(0, 104).mirror().addBox(-0.4F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-0.1201F, 0.7229F, -10.8572F, 0.0061F, -0.0786F, -0.0058F));

		PartDefinition cube_r126 = jaw1.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(0, 81).mirror().addBox(-0.9097F, -0.895F, -2.6802F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.01F)).mirror(false), PartPose.offsetAndRotation(-0.4439F, 0.6064F, -3.024F, 0.2172F, -0.1386F, 0.0191F));

		PartDefinition cube_r127 = jaw1.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(34, 104).mirror().addBox(-0.9097F, -0.0258F, -1.3803F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F)).mirror(false), PartPose.offsetAndRotation(-0.4439F, 0.6064F, -3.024F, -0.1755F, -0.1386F, 0.0191F));

		PartDefinition cube_r128 = jaw1.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(104, 34).mirror().addBox(-0.9097F, -0.1813F, -0.7787F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.01F)).mirror(false), PartPose.offsetAndRotation(-0.4439F, 0.6064F, -3.024F, 0.0863F, -0.1386F, 0.0191F));

		PartDefinition cube_r129 = jaw1.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(61, 104).mirror().addBox(0.0F, -0.5F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.5736F, 1.3211F, -10.5288F, 0.0062F, -0.0524F, -0.0007F));

		PartDefinition cube_r130 = jaw1.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(104, 89).mirror().addBox(-0.025F, 0.0123F, 0.0093F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.002F)).mirror(false)
				.texOffs(104, 89).addBox(1.865F, 0.0123F, 0.0093F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.002F)), PartPose.offsetAndRotation(-1.34F, -0.5131F, -2.134F, -1.4137F, 0.0F, 0.0F));

		PartDefinition cube_r131 = jaw1.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(72, 42).mirror().addBox(-0.8808F, -0.14F, -5.6794F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4439F, 0.6064F, -3.024F, 0.059F, -0.1221F, 0.0038F));

		PartDefinition cube_r132 = jaw1.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(25, 105).mirror().addBox(-0.9212F, -1.0371F, -2.3011F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-0.4439F, 0.6064F, -3.024F, 0.0066F, -0.1396F, 0.0038F));

		PartDefinition cube_r133 = jaw1.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(48, 92).mirror().addBox(-0.1F, -0.5F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-1.4051F, 0.5296F, -2.9703F, 0.199F, 0.006F, 0.0278F));

		PartDefinition cube_r134 = jaw1.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(104, 34).addBox(-0.0903F, -0.1813F, -0.7787F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.6039F, 0.6064F, -3.024F, 0.0863F, 0.1386F, -0.0191F));

		PartDefinition cube_r135 = jaw1.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(34, 104).addBox(-0.0903F, -0.0258F, -1.3803F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F)), PartPose.offsetAndRotation(0.6039F, 0.6064F, -3.024F, -0.1755F, 0.1386F, -0.0191F));

		PartDefinition cube_r136 = jaw1.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(0, 81).addBox(-0.0903F, -0.895F, -2.6802F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(0.6039F, 0.6064F, -3.024F, 0.2172F, 0.1386F, -0.0191F));

		PartDefinition cube_r137 = jaw1.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(0, 104).addBox(-0.6F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.2801F, 0.7229F, -10.8572F, 0.0061F, 0.0786F, 0.0058F));

		PartDefinition cube_r138 = jaw1.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(72, 42).addBox(-0.1192F, -0.14F, -5.6794F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6039F, 0.6064F, -3.024F, 0.059F, 0.1221F, -0.0038F));

		PartDefinition cube_r139 = jaw1.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(102, 99).addBox(-0.0788F, 0.8632F, -0.6858F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6039F, 0.6064F, -3.024F, -1.2064F, 0.1396F, -0.0038F));

		PartDefinition cube_r140 = jaw1.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(25, 105).addBox(-0.0788F, -1.0371F, -2.3011F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.6039F, 0.6064F, -3.024F, 0.0066F, 0.1396F, -0.0038F));

		PartDefinition cube_r141 = jaw1.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(20, 105).addBox(-0.1192F, -0.9372F, -3.298F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(105, 15).addBox(-0.1192F, -0.8372F, -4.298F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(89, 103).addBox(-0.1192F, -0.6372F, -5.298F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.6039F, 0.6064F, -3.024F, 0.0067F, 0.1221F, -0.0038F));

		PartDefinition cube_r142 = jaw1.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(84, 103).addBox(-0.6107F, -0.5372F, -6.3455F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(103, 72).addBox(-0.6107F, -0.4372F, -7.3455F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(12, 92).addBox(-0.6107F, 0.1628F, -7.6455F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6039F, 0.6064F, -3.024F, 0.0066F, 0.0349F, -0.0044F));

		PartDefinition cube_r143 = jaw1.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(61, 104).addBox(-1.0F, -0.5F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.7336F, 1.3211F, -10.5288F, 0.0062F, 0.0524F, 0.0007F));

		PartDefinition cube_r144 = jaw1.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(33, 70).addBox(-0.1192F, -0.8328F, -5.6919F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.6039F, 0.6064F, -3.024F, 0.1812F, 0.1221F, -0.0038F));

		PartDefinition cube_r145 = jaw1.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(10, 103).addBox(0.1345F, -0.4386F, -1.7733F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.6039F, 0.6064F, -3.024F, 0.0269F, 0.2705F, 0.0039F));

		PartDefinition cube_r146 = jaw1.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(103, 9).addBox(0.093F, -0.4386F, -1.3205F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F)), PartPose.offsetAndRotation(0.6039F, 0.6064F, -3.024F, 0.0264F, 0.1832F, 0.0015F));

		PartDefinition cube_r147 = jaw1.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(48, 92).addBox(-0.9F, -0.5F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(1.5651F, 0.5296F, -2.9703F, 0.199F, -0.006F, -0.0278F));

		PartDefinition cube_r148 = jaw1.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(48, 92).addBox(0.046F, -0.5396F, -0.7096F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.6039F, 0.6064F, -3.024F, 0.2007F, 0.096F, 0.0F));

		PartDefinition leftFace = head1.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offset(-1.4F, 0.9642F, -1.2355F));

		PartDefinition cube_r149 = leftFace.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(54, 105).addBox(-0.9545F, 0.6584F, 0.1061F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(2.921F, -1.2504F, -3.445F, 0.1824F, 0.0457F, -0.0292F));

		PartDefinition cube_r150 = leftFace.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(104, 49).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(2.3702F, -0.0293F, -3.7181F, 0.185F, 0.1744F, -0.0052F));

		PartDefinition cube_r151 = leftFace.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(91, 53).addBox(-0.5F, -0.3F, -1.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F))
				.texOffs(31, 94).addBox(-0.5F, -0.8F, -1.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(2.675F, -1.7783F, 1.6579F, 0.9774F, 0.0F, 0.0F));

		PartDefinition cube_r152 = leftFace.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(53, 97).addBox(0.775F, -0.875F, 0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.4F, -0.0643F, 1.1972F, 0.6283F, 0.0F, 0.0F));

		PartDefinition cube_r153 = leftFace.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(84, 18).addBox(-1.725F, -0.15F, -1.8F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(2.975F, -2.4454F, 1.3841F, 0.774F, -0.5033F, 0.5692F));

		PartDefinition cube_r154 = leftFace.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(104, 46).addBox(-0.5F, -0.4F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(2.0186F, 0.2974F, -5.723F, 0.2723F, 0.1744F, -0.0052F));

		PartDefinition cube_r155 = leftFace.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(98, 53).addBox(-0.9898F, 0.1778F, -1.5072F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(2.421F, -1.2504F, -6.445F, 0.4034F, 0.1309F, -0.0029F));

		PartDefinition cube_r156 = leftFace.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(31, 98).addBox(-0.9898F, 0.0279F, -2.3312F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(2.421F, -1.2504F, -6.445F, 0.3162F, 0.1309F, -0.0029F));

		PartDefinition cube_r157 = leftFace.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(19, 98).addBox(-0.9898F, -0.1487F, -3.0769F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(44, 104).addBox(-0.9898F, 0.8513F, -4.0769F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(2.421F, -1.2504F, -6.445F, 0.1853F, 0.1309F, -0.0029F));

		PartDefinition cube_r158 = leftFace.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(5, 93).addBox(-1.2984F, 0.2597F, -3.6391F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(2.421F, -1.2504F, -6.445F, 0.1855F, 0.0436F, 0.0F));

		PartDefinition cube_r159 = leftFace.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(104, 43).addBox(-1.0892F, -2.213F, -2.9401F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.002F))
				.texOffs(104, 40).addBox(-1.0892F, -2.213F, -2.8151F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(2.421F, -1.2504F, -6.445F, 0.8934F, 0.1115F, 0.0182F));

		PartDefinition cube_r160 = leftFace.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(92, 75).addBox(-1.0813F, 0.0537F, -2.8469F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.002F))
				.texOffs(97, 94).addBox(-1.0813F, -0.3463F, -0.8469F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.002F)), PartPose.offsetAndRotation(2.421F, -1.2504F, -6.445F, 0.0021F, 0.1138F, 0.003F));

		PartDefinition cube_r161 = leftFace.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(92, 35).addBox(-1.0813F, 0.6388F, -2.849F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(2.421F, -1.2504F, -6.445F, 0.0196F, 0.1138F, 0.003F));

		PartDefinition cube_r162 = leftFace.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(60, 57).addBox(-1.0813F, -0.8833F, -2.796F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(2.421F, -1.2504F, -6.445F, 0.1592F, 0.1138F, 0.003F));

		PartDefinition cube_r163 = leftFace.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(80, 0).addBox(-1.0813F, -0.5583F, -2.796F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(2.421F, -1.2504F, -6.445F, 0.2116F, 0.1138F, 0.003F));

		PartDefinition cube_r164 = leftFace.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(97, 83).addBox(-0.9704F, -0.8035F, -2.2184F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.921F, -1.2504F, -3.445F, 0.1805F, 0.1966F, 0.0331F));

		PartDefinition cube_r165 = leftFace.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(87, 28).addBox(-0.9704F, -0.7216F, -1.7845F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(2.921F, -1.2504F, -3.445F, 0.1456F, 0.1966F, 0.0331F));

		PartDefinition cube_r166 = leftFace.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(49, 104).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(2.198F, 0.18F, -4.7012F, 0.1414F, 0.1744F, -0.0052F));

		PartDefinition cube_r167 = leftFace.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(12, 99).addBox(-0.9417F, -0.5999F, -3.0538F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.002F)), PartPose.offsetAndRotation(2.921F, -1.2504F, -3.445F, 0.0894F, 0.1966F, 0.0331F));

		PartDefinition cube_r168 = leftFace.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(89, 5).addBox(-0.5F, 0.0614F, 1.8063F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.525F, -1.8939F, -7.1862F, 0.2385F, 0.2007F, 0.0033F));

		PartDefinition cube_r169 = leftFace.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(78, 69).addBox(-0.9704F, -1.4799F, -2.9223F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(2.921F, -1.2504F, -3.445F, 0.3114F, 0.1966F, 0.0331F));

		PartDefinition cube_r170 = leftFace.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(41, 78).addBox(-0.5F, -0.1675F, -0.1249F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(1.525F, -1.8939F, -7.1862F, 0.1469F, 0.2007F, 0.0033F));

		PartDefinition cube_r171 = leftFace.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(103, 31).addBox(-0.5F, -0.5375F, -0.7438F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.75F, -1.0336F, -9.3447F, 0.8203F, 0.0524F, 0.0F));

		PartDefinition cube_r172 = leftFace.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(103, 53).addBox(-0.5F, -0.5481F, -0.2581F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.75F, -1.0336F, -9.3447F, 0.4712F, 0.0524F, 0.0F));

		PartDefinition cube_r173 = leftFace.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(102, 93).addBox(-0.9297F, -0.9458F, 0.037F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.002F))
				.texOffs(102, 83).addBox(-0.9297F, -0.9458F, 0.737F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(2.921F, -1.3504F, -3.42F, 2.6964F, 0.1966F, 0.0331F));

		PartDefinition cube_r174 = leftFace.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(106, 65).addBox(-0.9297F, -1.0897F, -2.3649F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.002F)), PartPose.offsetAndRotation(2.921F, -1.3504F, -3.42F, 0.2093F, 0.1966F, 0.0331F));

		PartDefinition cube_r175 = leftFace.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(101, 27).addBox(-0.9297F, -2.3753F, -1.0889F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(2.921F, -1.3504F, -3.42F, 1.4747F, 0.1966F, 0.0331F));

		PartDefinition cube_r176 = leftFace.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(103, 22).addBox(-0.9297F, -2.237F, -2.3105F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(2.921F, -1.3504F, -3.42F, 0.8202F, 0.1966F, 0.0331F));

		PartDefinition cube_r177 = leftFace.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(35, 107).addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(2.6F, -2.7587F, -1.2087F, -0.2793F, 0.0F, 0.0F));

		PartDefinition cube_r178 = leftFace.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(106, 56).addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(2.6F, -2.059F, -0.8208F, 0.5061F, 0.0F, 0.0F));

		PartDefinition cube_r179 = leftFace.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(101, 66).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(2.6F, -1.2678F, -0.9391F, 1.4224F, 0.0F, 0.0F));

		PartDefinition cube_r180 = leftFace.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(101, 63).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(2.6F, -0.6875F, -1.4898F, 2.3824F, 0.0F, 0.0F));

		PartDefinition cube_r181 = leftFace.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(51, 101).addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(2.6F, -0.8058F, -2.281F, 2.9932F, 0.0F, 0.0F));

		PartDefinition cube_r182 = leftFace.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(99, 38).addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(2.6F, -1.276F, -2.9282F, -2.1991F, 0.0F, 0.0F));

		PartDefinition cube_r183 = leftFace.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(17, 102).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(2.6F, -2.0599F, -3.0877F, -1.3701F, 0.0F, 0.0F));

		PartDefinition cube_r184 = leftFace.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(5, 102).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(2.6F, -2.6637F, -2.5628F, -0.7156F, 0.0F, 0.0F));

		PartDefinition cube_r185 = leftFace.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(0, 107).addBox(2.0F, -0.109F, 0.051F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.1F, -2.6F, -2.7F, 0.3752F, 0.0F, 0.0F));

		PartDefinition cube_r186 = leftFace.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(103, 12).addBox(0.375F, -0.35F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.15F))
				.texOffs(103, 19).addBox(0.6F, -0.35F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F)), PartPose.offsetAndRotation(1.5F, -1.6943F, -1.8996F, -3.1154F, 0.0F, 0.0F));

		PartDefinition cube_r187 = leftFace.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(69, 99).addBox(-0.5F, -1.4F, -0.75F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(2.7F, -0.6525F, 1.2902F, 0.7418F, 0.0F, 0.0F));

		PartDefinition cube_r188 = leftFace.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(99, 34).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(2.7F, -0.2665F, -0.3744F, 1.4399F, 0.0F, 0.0F));

		PartDefinition cube_r189 = leftFace.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(30, 107).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(2.7F, -1.8894F, 0.4754F, -1.2305F, 0.0F, 0.0F));

		PartDefinition cube_r190 = leftFace.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(94, 69).addBox(-0.5F, -1.3F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F))
				.texOffs(94, 65).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(2.7F, -1.9181F, 0.1768F, -1.6668F, 0.0F, 0.0F));

		PartDefinition cube_r191 = leftFace.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(106, 102).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(2.7F, -1.7679F, -0.4041F, -2.8885F, 0.0F, 0.0F));

		PartDefinition cube_r192 = leftFace.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(41, 100).addBox(-0.2F, 0.0F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.455F, -3.1614F, -0.9486F, -0.071F, -0.7405F, 0.0479F));

		PartDefinition cube_r193 = leftFace.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(46, 100).addBox(-0.425F, 0.0F, -1.35F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.455F, -3.1614F, -0.9486F, -0.1361F, -1.1748F, 0.1257F));

		PartDefinition cube_r194 = leftFace.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(29, 102).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.014F)), PartPose.offsetAndRotation(1.6142F, -2.2026F, -0.7498F, -0.2123F, -0.6892F, 0.1226F));

		PartDefinition cube_r195 = leftFace.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(99, 105).addBox(-0.5F, -0.5F, -0.425F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(2.7F, -1.3786F, -0.1229F, 2.8711F, 0.0F, 0.0F));

		PartDefinition cube_r196 = leftFace.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(93, 17).addBox(-0.5F, 0.025F, -1.475F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F))
				.texOffs(94, 105).addBox(-0.5F, -0.575F, -0.475F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(2.7F, -0.7267F, -0.4412F, 2.6529F, 0.0F, 0.0F));

		PartDefinition rightFace = head1.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offset(1.56F, 0.9642F, -1.2355F));

		PartDefinition cube_r197 = rightFace.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(54, 105).mirror().addBox(-0.0455F, 0.6584F, 0.1061F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-2.921F, -1.2504F, -3.445F, 0.1824F, -0.0457F, 0.0292F));

		PartDefinition cube_r198 = rightFace.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(104, 49).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-2.3702F, -0.0293F, -3.7181F, 0.185F, -0.1744F, 0.0052F));

		PartDefinition cube_r199 = rightFace.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(91, 53).mirror().addBox(-0.5F, -0.3F, -1.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(31, 94).mirror().addBox(-0.5F, -0.8F, -1.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-2.675F, -1.7783F, 1.6579F, 0.9774F, 0.0F, 0.0F));

		PartDefinition cube_r200 = rightFace.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(53, 97).mirror().addBox(-1.775F, -0.875F, 0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.4F, -0.0643F, 1.1972F, 0.6283F, 0.0F, 0.0F));

		PartDefinition cube_r201 = rightFace.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(84, 18).mirror().addBox(-0.275F, -0.15F, -1.8F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-2.975F, -2.4454F, 1.3841F, 0.774F, 0.5033F, -0.5692F));

		PartDefinition cube_r202 = rightFace.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(104, 46).mirror().addBox(-0.5F, -0.4F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-2.0186F, 0.2974F, -5.723F, 0.2723F, -0.1744F, 0.0052F));

		PartDefinition cube_r203 = rightFace.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(98, 53).mirror().addBox(-0.0102F, 0.1778F, -1.5072F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-2.421F, -1.2504F, -6.445F, 0.4034F, -0.1309F, 0.0029F));

		PartDefinition cube_r204 = rightFace.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(31, 98).mirror().addBox(-0.0102F, 0.0279F, -2.3312F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-2.421F, -1.2504F, -6.445F, 0.3162F, -0.1309F, 0.0029F));

		PartDefinition cube_r205 = rightFace.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(19, 98).mirror().addBox(-0.0102F, -0.1487F, -3.0769F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false)
				.texOffs(44, 104).mirror().addBox(-0.0102F, 0.8513F, -4.0769F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-2.421F, -1.2504F, -6.445F, 0.1853F, -0.1309F, 0.0029F));

		PartDefinition cube_r206 = rightFace.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(5, 93).mirror().addBox(0.2984F, 0.2597F, -3.6391F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-2.421F, -1.2504F, -6.445F, 0.1855F, -0.0436F, 0.0F));

		PartDefinition cube_r207 = rightFace.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(104, 43).mirror().addBox(0.0892F, -2.213F, -2.9401F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.002F)).mirror(false)
				.texOffs(104, 40).mirror().addBox(0.0892F, -2.213F, -2.8151F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(-2.421F, -1.2504F, -6.445F, 0.8934F, -0.1115F, -0.0182F));

		PartDefinition cube_r208 = rightFace.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(92, 75).mirror().addBox(0.0813F, 0.0537F, -2.8469F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.002F)).mirror(false)
				.texOffs(97, 94).mirror().addBox(0.0813F, -0.3463F, -0.8469F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.002F)).mirror(false), PartPose.offsetAndRotation(-2.421F, -1.2504F, -6.445F, 0.0021F, -0.1138F, -0.003F));

		PartDefinition cube_r209 = rightFace.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(92, 35).mirror().addBox(0.0813F, 0.6388F, -2.849F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(-2.421F, -1.2504F, -6.445F, 0.0196F, -0.1138F, -0.003F));

		PartDefinition cube_r210 = rightFace.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(60, 57).mirror().addBox(0.0813F, -0.8833F, -2.796F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-2.421F, -1.2504F, -6.445F, 0.1592F, -0.1138F, -0.003F));

		PartDefinition cube_r211 = rightFace.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(80, 0).mirror().addBox(0.0813F, -0.5583F, -2.796F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-2.421F, -1.2504F, -6.445F, 0.2116F, -0.1138F, -0.003F));

		PartDefinition cube_r212 = rightFace.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(97, 83).mirror().addBox(-0.0296F, -0.8035F, -2.2184F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.921F, -1.2504F, -3.445F, 0.1805F, -0.1966F, -0.0331F));

		PartDefinition cube_r213 = rightFace.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(87, 28).mirror().addBox(-0.0296F, -0.7216F, -1.7845F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-2.921F, -1.2504F, -3.445F, 0.1456F, -0.1966F, -0.0331F));

		PartDefinition cube_r214 = rightFace.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(49, 104).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-2.198F, 0.18F, -4.7012F, 0.1414F, -0.1744F, 0.0052F));

		PartDefinition cube_r215 = rightFace.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(12, 99).mirror().addBox(-0.0583F, -0.5999F, -3.0538F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.002F)).mirror(false), PartPose.offsetAndRotation(-2.921F, -1.2504F, -3.445F, 0.0894F, -0.1966F, -0.0331F));

		PartDefinition cube_r216 = rightFace.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(89, 5).mirror().addBox(-0.5F, 0.0614F, 1.8063F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.525F, -1.8939F, -7.1862F, 0.2385F, -0.2007F, -0.0033F));

		PartDefinition cube_r217 = rightFace.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(78, 69).mirror().addBox(-0.0296F, -1.4799F, -2.9223F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-2.921F, -1.2504F, -3.445F, 0.3114F, -0.1966F, -0.0331F));

		PartDefinition cube_r218 = rightFace.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(41, 78).mirror().addBox(-0.5F, -0.1675F, -0.1249F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-1.525F, -1.8939F, -7.1862F, 0.1469F, -0.2007F, -0.0033F));

		PartDefinition cube_r219 = rightFace.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(103, 31).mirror().addBox(-0.5F, -0.5375F, -0.7438F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.75F, -1.0336F, -9.3447F, 0.8203F, -0.0524F, 0.0F));

		PartDefinition cube_r220 = rightFace.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(103, 53).mirror().addBox(-0.5F, -0.5481F, -0.2581F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.75F, -1.0336F, -9.3447F, 0.4712F, -0.0524F, 0.0F));

		PartDefinition cube_r221 = rightFace.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(102, 93).mirror().addBox(-0.0703F, -0.9458F, 0.037F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.002F)).mirror(false)
				.texOffs(102, 83).mirror().addBox(-0.0703F, -0.9458F, 0.737F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(-2.921F, -1.3504F, -3.42F, 2.6964F, -0.1966F, -0.0331F));

		PartDefinition cube_r222 = rightFace.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(106, 65).mirror().addBox(-0.0703F, -1.0897F, -2.3649F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.002F)).mirror(false), PartPose.offsetAndRotation(-2.921F, -1.3504F, -3.42F, 0.2093F, -0.1966F, -0.0331F));

		PartDefinition cube_r223 = rightFace.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(101, 27).mirror().addBox(-0.0703F, -2.3753F, -1.0889F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-2.921F, -1.3504F, -3.42F, 1.4747F, -0.1966F, -0.0331F));

		PartDefinition cube_r224 = rightFace.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(103, 22).mirror().addBox(-0.0703F, -2.237F, -2.3105F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(-2.921F, -1.3504F, -3.42F, 0.8202F, -0.1966F, -0.0331F));

		PartDefinition cube_r225 = rightFace.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(35, 107).mirror().addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-2.6F, -2.7587F, -1.2087F, -0.2793F, 0.0F, 0.0F));

		PartDefinition cube_r226 = rightFace.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(106, 56).mirror().addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-2.6F, -2.059F, -0.8208F, 0.5061F, 0.0F, 0.0F));

		PartDefinition cube_r227 = rightFace.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(101, 66).mirror().addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-2.6F, -1.2678F, -0.9391F, 1.4224F, 0.0F, 0.0F));

		PartDefinition cube_r228 = rightFace.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(101, 63).mirror().addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-2.6F, -0.6875F, -1.4898F, 2.3824F, 0.0F, 0.0F));

		PartDefinition cube_r229 = rightFace.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(51, 101).mirror().addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-2.6F, -0.8058F, -2.281F, 2.9932F, 0.0F, 0.0F));

		PartDefinition cube_r230 = rightFace.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(99, 38).mirror().addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-2.6F, -1.276F, -2.9282F, -2.1991F, 0.0F, 0.0F));

		PartDefinition cube_r231 = rightFace.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(17, 102).mirror().addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-2.6F, -2.0599F, -3.0877F, -1.3701F, 0.0F, 0.0F));

		PartDefinition cube_r232 = rightFace.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(5, 102).mirror().addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-2.6F, -2.6637F, -2.5628F, -0.7156F, 0.0F, 0.0F));

		PartDefinition cube_r233 = rightFace.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(0, 107).mirror().addBox(-3.0F, -0.109F, 0.051F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.1F, -2.6F, -2.7F, 0.3752F, 0.0F, 0.0F));

		PartDefinition cube_r234 = rightFace.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(103, 12).mirror().addBox(-1.375F, -0.35F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.15F)).mirror(false)
				.texOffs(103, 19).mirror().addBox(-1.6F, -0.35F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F)).mirror(false), PartPose.offsetAndRotation(-1.5F, -1.6943F, -1.8996F, -3.1154F, 0.0F, 0.0F));

		PartDefinition cube_r235 = rightFace.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(69, 99).mirror().addBox(-0.5F, -1.4F, -0.75F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-2.7F, -0.6525F, 1.2902F, 0.7418F, 0.0F, 0.0F));

		PartDefinition cube_r236 = rightFace.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(99, 34).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-2.7F, -0.2665F, -0.3744F, 1.4399F, 0.0F, 0.0F));

		PartDefinition cube_r237 = rightFace.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(30, 107).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-2.7F, -1.8894F, 0.4754F, -1.2305F, 0.0F, 0.0F));

		PartDefinition cube_r238 = rightFace.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(94, 69).mirror().addBox(-0.5F, -1.3F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(94, 65).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-2.7F, -1.9181F, 0.1768F, -1.6668F, 0.0F, 0.0F));

		PartDefinition cube_r239 = rightFace.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(106, 102).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-2.7F, -1.7679F, -0.4041F, -2.8885F, 0.0F, 0.0F));

		PartDefinition cube_r240 = rightFace.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(41, 100).mirror().addBox(-0.8F, 0.0F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.455F, -3.1614F, -0.9486F, -0.071F, 0.7405F, -0.0479F));

		PartDefinition cube_r241 = rightFace.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(46, 100).mirror().addBox(-0.575F, 0.0F, -1.35F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.455F, -3.1614F, -0.9486F, -0.1361F, 1.1748F, -0.1257F));

		PartDefinition cube_r242 = rightFace.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(29, 102).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.014F)).mirror(false), PartPose.offsetAndRotation(-1.6142F, -2.2026F, -0.7498F, -0.2123F, 0.6892F, -0.1226F));

		PartDefinition cube_r243 = rightFace.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(99, 105).mirror().addBox(-0.5F, -0.5F, -0.425F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-2.7F, -1.3786F, -0.1229F, 2.8711F, 0.0F, 0.0F));

		PartDefinition cube_r244 = rightFace.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(93, 17).mirror().addBox(-0.5F, 0.025F, -1.475F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(94, 105).mirror().addBox(-0.5F, -0.575F, -0.475F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-2.7F, -0.7267F, -0.4412F, 2.6529F, 0.0F, 0.0F));

		PartDefinition upperarm2 = chest.addOrReplaceChild("upperarm2", CubeListBuilder.create().texOffs(74, 99).addBox(-0.3F, -0.0851F, 0.1687F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.0537F, 6.9238F, -4.0932F, 0.4132F, 0.2534F, -0.1391F));

		PartDefinition cube_r245 = upperarm2.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(86, 99).addBox(-0.5F, 2.8514F, 0.1274F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, 1.8885F, 0.4283F, 0.4014F, 0.0F, 0.0F));

		PartDefinition cube_r246 = upperarm2.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(81, 96).addBox(-0.5F, 0.0214F, -0.2607F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.2F, 1.8885F, 0.4283F, 0.5323F, 0.0F, 0.0F));

		PartDefinition cube_r247 = upperarm2.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(10, 106).addBox(-0.5F, -0.3F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(104, 105).addBox(-0.5F, -1.0F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.2F, 2.8497F, 0.1244F, 0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r248 = upperarm2.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(99, 75).addBox(-0.5F, -0.9F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.2F, 0.9149F, 0.6687F, -0.1745F, 0.0F, 0.0F));

		PartDefinition lowerarm2 = upperarm2.addOrReplaceChild("lowerarm2", CubeListBuilder.create().texOffs(93, 59).addBox(-0.4F, -0.1995F, -1.2998F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.0028F, 6.5535F, 3.6204F, -0.6009F, 0.1456F, 0.013F));

		PartDefinition cube_r249 = lowerarm2.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(87, 94).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.1F, 3.6005F, -1.0998F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r250 = lowerarm2.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(92, 94).addBox(-0.5296F, -0.2435F, -0.0719F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.1F, 3.4005F, -0.4998F, 0.1334F, 0.0181F, 0.0093F));

		PartDefinition cube_r251 = lowerarm2.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(0, 91).addBox(-0.5F, -2.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.1F, 1.4005F, 0.1002F, -0.0848F, 0.0181F, 0.0093F));

		PartDefinition hand2 = lowerarm2.addOrReplaceChild("hand2", CubeListBuilder.create().texOffs(54, 91).addBox(-0.9313F, -0.069F, -0.8151F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3409F, 6.0536F, -0.4402F, 0.0709F, -0.0699F, 0.2937F));

		PartDefinition hand3 = lowerarm2.addOrReplaceChild("hand3", CubeListBuilder.create().texOffs(72, 86).addBox(-0.6448F, -0.1571F, -0.8289F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0086F, 5.992F, 0.2563F, 0.0794F, -0.06F, 0.1629F));

		PartDefinition hand4 = lowerarm2.addOrReplaceChild("hand4", CubeListBuilder.create().texOffs(77, 85).addBox(-0.8736F, -0.2769F, -0.1549F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.012F)), PartPose.offsetAndRotation(0.2005F, 6.2237F, -0.0496F, 0.1582F, -0.0699F, 0.2937F));

		PartDefinition upperarm3 = chest.addOrReplaceChild("upperarm3", CubeListBuilder.create().texOffs(91, 99).addBox(-0.7F, -0.0851F, 0.1687F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.8537F, 6.9238F, -4.0932F, 0.5004F, -0.2534F, 0.1391F));

		PartDefinition cube_r252 = upperarm3.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(100, 15).addBox(-0.5F, 2.8514F, 0.1274F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, 1.8885F, 0.4283F, 0.4014F, 0.0F, 0.0F));

		PartDefinition cube_r253 = upperarm3.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(7, 97).addBox(-0.5F, 0.0214F, -0.2607F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.2F, 1.8885F, 0.4283F, 0.5323F, 0.0F, 0.0F));

		PartDefinition cube_r254 = upperarm3.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(106, 28).addBox(-0.5F, -0.3F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(106, 25).addBox(-0.5F, -1.0F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.2F, 2.8497F, 0.1244F, 0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r255 = upperarm3.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(0, 100).addBox(-0.5F, -0.9F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.2F, 0.9149F, 0.6687F, -0.1745F, 0.0F, 0.0F));

		PartDefinition lowerarm3 = upperarm3.addOrReplaceChild("lowerarm3", CubeListBuilder.create().texOffs(76, 93).addBox(-0.6F, -0.1995F, -1.2998F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0028F, 6.5535F, 3.6204F, -0.9499F, -0.1456F, -0.013F));

		PartDefinition cube_r256 = lowerarm3.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(94, 89).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.1F, 3.6005F, -1.0998F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r257 = lowerarm3.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(38, 95).addBox(-0.4704F, -0.2435F, -0.0719F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.1F, 3.4005F, -0.4998F, 0.1334F, -0.0181F, -0.0093F));

		PartDefinition cube_r258 = lowerarm3.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(26, 91).addBox(-0.5F, -2.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.1F, 1.4005F, 0.1002F, -0.0848F, -0.0181F, -0.0093F));

		PartDefinition hand5 = lowerarm3.addOrReplaceChild("hand5", CubeListBuilder.create().texOffs(66, 91).addBox(-0.0687F, -0.069F, -0.8151F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3409F, 6.0536F, -0.4402F, 0.0709F, 0.0699F, -0.2937F));

		PartDefinition hand6 = lowerarm3.addOrReplaceChild("hand6", CubeListBuilder.create().texOffs(82, 89).addBox(-0.3552F, -0.1571F, -0.8289F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.0086F, 5.992F, 0.2563F, 0.082F, 0.0565F, -0.1194F));

		PartDefinition hand7 = lowerarm3.addOrReplaceChild("hand7", CubeListBuilder.create().texOffs(85, 81).addBox(-0.1264F, -0.2769F, -0.1549F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.012F)), PartPose.offsetAndRotation(-0.2005F, 6.2237F, -0.0496F, 0.1582F, 0.0699F, -0.2937F));

		PartDefinition bone = chest.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(-0.5F, 9.4838F, 1.3422F));

		PartDefinition cube_r259 = bone.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(78, 29).addBox(-0.9637F, -1.4956F, -0.0686F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(3.0007F, -2.8163F, -5.1971F, 0.3796F, 0.5967F, 0.0908F));

		PartDefinition cube_r260 = bone.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(67, 69).addBox(-0.9637F, -0.4296F, -1.9644F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.404F)), PartPose.offsetAndRotation(3.0007F, -2.8163F, -5.1971F, 1.4268F, 0.5967F, 0.0908F));

		PartDefinition cube_r261 = bone.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(19, 78).addBox(-0.9637F, -1.6032F, -1.6262F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(3.0007F, -2.8163F, -5.1971F, 0.6938F, 0.5967F, 0.0908F));

		PartDefinition cube_r262 = bone.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(50, 80).addBox(-1.0F, -0.7F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.404F)), PartPose.offsetAndRotation(2.5997F, -3.6624F, -5.9625F, -0.2661F, 0.5967F, 0.0908F));

		PartDefinition cube_r263 = bone.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(28, 80).addBox(-0.9637F, -1.8712F, -2.2511F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(3.0007F, -2.8163F, -5.1971F, -0.5716F, 0.5967F, 0.0908F));

		PartDefinition cube_r264 = bone.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(67, 29).addBox(-0.9637F, -2.1891F, -1.6918F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.397F)), PartPose.offsetAndRotation(3.0007F, -2.8163F, -5.1971F, -0.3447F, 0.5967F, 0.0908F));

		PartDefinition cube_r265 = bone.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(20, 60).addBox(-1.0F, -0.4F, -0.5F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.503F)), PartPose.offsetAndRotation(3.6877F, -6.7005F, -3.0942F, 0.4281F, 0.3013F, -0.1823F));

		PartDefinition cube_r266 = bone.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(67, 8).addBox(-1.0003F, -1.0356F, -1.8899F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.5F)), PartPose.offsetAndRotation(3.7956F, -5.0819F, -3.6982F, 0.8208F, 0.3013F, -0.1823F));

		PartDefinition bone3 = chest.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offset(0.7F, 9.4838F, 1.3422F));

		PartDefinition cube_r267 = bone3.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(78, 29).mirror().addBox(-1.0363F, -1.4956F, -0.0686F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.4F)).mirror(false), PartPose.offsetAndRotation(-3.0007F, -2.8163F, -5.1971F, 0.3796F, -0.5967F, -0.0908F));

		PartDefinition cube_r268 = bone3.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(67, 69).mirror().addBox(-1.0363F, -0.4296F, -1.9644F, 2.0F, 2.0F, 3.0F, new CubeDeformation(-0.404F)).mirror(false), PartPose.offsetAndRotation(-3.0007F, -2.8163F, -5.1971F, 1.4268F, -0.5967F, -0.0908F));

		PartDefinition cube_r269 = bone3.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(19, 78).mirror().addBox(-1.0363F, -1.6032F, -1.6262F, 2.0F, 3.0F, 2.0F, new CubeDeformation(-0.4F)).mirror(false), PartPose.offsetAndRotation(-3.0007F, -2.8163F, -5.1971F, 0.6938F, -0.5967F, -0.0908F));

		PartDefinition cube_r270 = bone3.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(50, 80).mirror().addBox(-1.0F, -0.7F, -1.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.404F)).mirror(false), PartPose.offsetAndRotation(-2.5997F, -3.6624F, -5.9625F, -0.2661F, -0.5967F, -0.0908F));

		PartDefinition cube_r271 = bone3.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(28, 80).mirror().addBox(-1.0363F, -1.8712F, -2.2511F, 2.0F, 2.0F, 2.0F, new CubeDeformation(-0.4F)).mirror(false), PartPose.offsetAndRotation(-3.0007F, -2.8163F, -5.1971F, -0.5716F, -0.5967F, -0.0908F));

		PartDefinition cube_r272 = bone3.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(67, 29).mirror().addBox(-1.0363F, -2.1891F, -1.6918F, 2.0F, 3.0F, 3.0F, new CubeDeformation(-0.397F)).mirror(false), PartPose.offsetAndRotation(-3.0007F, -2.8163F, -5.1971F, -0.3447F, -0.5967F, -0.0908F));

		PartDefinition cube_r273 = bone3.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(20, 60).mirror().addBox(-1.0F, -0.4F, -0.5F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.503F)).mirror(false), PartPose.offsetAndRotation(-3.6877F, -6.7005F, -3.0942F, 0.4281F, -0.3013F, 0.1823F));

		PartDefinition cube_r274 = bone3.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(67, 8).mirror().addBox(-0.9997F, -1.0356F, -1.8899F, 2.0F, 2.0F, 4.0F, new CubeDeformation(-0.5F)).mirror(false), PartPose.offsetAndRotation(-3.7956F, -5.0819F, -3.6982F, 0.8208F, -0.3013F, 0.1823F));

		PartDefinition tail1 = basin.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(19, 39).addBox(0.2F, -0.9521F, -0.0584F, 1.0F, 2.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.1873F, 6.0008F, -0.1206F, -0.0866F, 0.0105F));

		PartDefinition cube_r275 = tail1.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(0, 50).mirror().addBox(-1.8F, 0.0F, 0.1F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.2F, 0.0479F, 0.8415F, 0.0F, 0.0349F, 0.0F));

		PartDefinition cube_r276 = tail1.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(0, 50).addBox(-0.2F, 0.0F, 0.1F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2F, 0.0479F, 0.8415F, 0.0F, -0.0349F, 0.0F));

		PartDefinition cube_r277 = tail1.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(18, 108).addBox(0.6F, -0.9802F, 11.1124F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(15, 108).addBox(0.6F, -0.826F, 9.1084F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(108, 8).addBox(0.6F, -0.5718F, 7.1043F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(37, 80).addBox(0.6F, -0.5163F, 5.0959F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -1.8669F, -4.0595F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r278 = tail1.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(66, 97).addBox(0.6F, 3.0736F, 3.2874F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(44, 70).addBox(0.6F, 1.0736F, 1.2874F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(63, 98).addBox(0.6F, -1.3264F, -0.7126F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 1.2686F, 2.286F, 0.829F, 0.0F, 0.0F));

		PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(0, 39).addBox(0.2F, -0.9101F, -0.116F, 1.0F, 2.0F, 8.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, -0.0351F, 7.8889F, 0.2236F, -0.0851F, -0.0193F));

		PartDefinition cube_r279 = tail2.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(38, 49).mirror().addBox(-1.4F, 0.0F, 0.0F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.2F, 0.0899F, 0.884F, 0.0F, 0.0698F, 0.0F));

		PartDefinition cube_r280 = tail2.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(38, 49).addBox(-0.6F, 0.0F, 0.0F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2F, 0.0899F, 0.884F, 0.0F, -0.0698F, 0.0F));

		PartDefinition cube_r281 = tail2.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(99, 108).addBox(0.6F, -1.0473F, -0.6802F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -0.7248F, 7.5822F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r282 = tail2.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(46, 10).addBox(0.6F, -0.8123F, -0.9033F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -0.9248F, 5.8822F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r283 = tail2.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(108, 22).addBox(0.6F, -2.0229F, 23.0671F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(108, 18).addBox(0.6F, -1.8648F, 21.0708F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -1.8248F, -20.1178F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r284 = tail2.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(66, 103).addBox(0.0F, 0.9F, 1.4F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(103, 56).addBox(0.0F, -1.0F, -0.6F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 1.3427F, 3.0061F, 0.7854F, 0.0F, 0.0F));

		PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(48, 26).addBox(0.2F, -0.5203F, -0.2717F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2772F, 8.004F, 0.1677F, -0.043F, -0.0073F));

		PartDefinition cube_r285 = tail3.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(79, 109).addBox(0.6F, -0.425F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -1.0203F, 7.2283F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r286 = tail3.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(109, 78).addBox(0.6F, -0.375F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -1.0203F, 5.2283F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r287 = tail3.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(30, 73).addBox(0.6F, -0.3F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -1.0203F, 3.2283F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r288 = tail3.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(76, 109).addBox(0.6F, -1.1F, 0.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -0.3203F, 0.7283F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r289 = tail3.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(80, 104).addBox(0.0F, -1.6F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 1.1122F, 8.3364F, 0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r290 = tail3.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(72, 103).addBox(0.0F, -1.5F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 1.4785F, 6.033F, 0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r291 = tail3.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(9, 81).addBox(0.0F, -1.5F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 1.62F, 3.346F, 0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r292 = tail3.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(69, 103).addBox(0.0F, 2.7F, 3.4F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 1.62F, -4.9979F, 0.7854F, 0.0F, 0.0F));

		PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create().texOffs(0, 13).addBox(0.2F, -0.4331F, 0.0393F, 1.0F, 1.0F, 11.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0F, -0.067F, 7.6106F, 0.0369F, -0.1782F, 0.0794F));

		PartDefinition cube_r293 = tail4.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(109, 44).addBox(0.6F, -1.0F, 8.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(109, 41).addBox(0.6F, -1.0F, 6.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(40, 109).addBox(0.6F, -1.0F, 4.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(109, 38).addBox(0.6F, -1.0F, 2.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(109, 35).addBox(0.6F, -1.0F, 0.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -0.3331F, 1.0393F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r294 = tail4.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(27, 108).addBox(0.0F, 0.8F, 3.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(24, 108).addBox(0.0F, 0.2F, 1.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(21, 108).addBox(0.0F, -0.5F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.9676F, 5.3345F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r295 = tail4.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(33, 60).addBox(0.0F, -1.4F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 1.015F, 3.0524F, 0.5236F, 0.0F, 0.0F));

		PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create().texOffs(25, 13).addBox(0.2F, -0.4331F, 0.0393F, 1.0F, 1.0F, 11.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0F, -0.037F, 10.8959F, -0.2298F, 0.2374F, -0.1414F));

		PartDefinition cube_r296 = tail5.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(109, 88).addBox(0.6F, -0.725F, 7.9F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(88, 109).addBox(0.6F, -0.725F, 5.9F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(109, 85).addBox(0.6F, -0.725F, 3.9F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(85, 109).addBox(0.6F, -0.725F, 1.9F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(82, 109).addBox(0.6F, -0.725F, -0.1F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, -0.2331F, 0.1393F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r297 = tail5.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(109, 47).addBox(0.0F, 0.0F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.4952F, 9.7099F, 0.7418F, 0.0F, 0.0F));

		PartDefinition cube_r298 = tail5.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(64, 108).addBox(0.0F, 0.1F, 1.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(56, 108).addBox(0.0F, -1.0F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.8733F, 5.2081F, 0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r299 = tail5.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(53, 108).addBox(0.0F, 2.2F, 7.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(108, 52).addBox(0.0F, 1.5F, 5.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 1.0046F, -5.5615F, 0.3927F, 0.0F, 0.0F));

		PartDefinition tail6 = tail5.addOrReplaceChild("tail6", CubeListBuilder.create().texOffs(0, 26).addBox(0.2F, -0.4331F, 0.0393F, 1.0F, 1.0F, 11.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0F, -0.037F, 10.8959F, -0.1437F, 0.216F, -0.031F));

		PartDefinition cube_r300 = tail6.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(109, 75).addBox(0.0F, 6.8F, 7.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(73, 109).addBox(0.0F, 4.9F, 5.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(59, 109).addBox(0.0F, 3.3F, 3.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(48, 109).addBox(0.0F, 1.7F, 1.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.5322F, -1.186F, 0.7418F, 0.0F, 0.0F));

		PartDefinition tail7 = tail6.addOrReplaceChild("tail7", CubeListBuilder.create().texOffs(57, 42).addBox(0.2F, -0.4332F, 0.0393F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0F, -0.0373F, 10.9716F, -0.1813F, 0.2577F, -0.0467F));

		PartDefinition tail8 = tail7.addOrReplaceChild("tail8", CubeListBuilder.create().texOffs(38, 39).addBox(0.2F, -0.4332F, 0.0393F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.001F)), PartPose.offsetAndRotation(0.0F, 0.001F, 5.9263F, -0.1562F, 0.3019F, -0.0468F));

		PartDefinition upperleg1 = basin.addOrReplaceChild("upperleg1", CubeListBuilder.create(), PartPose.offsetAndRotation(3.4F, 1.9811F, 0.8218F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r301 = upperleg1.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(96, 31).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.7267F, -0.1198F, 2.1991F, 0.0F, 0.0F));

		PartDefinition cube_r302 = upperleg1.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(12, 96).addBox(-1.0F, -1.0F, -1.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(96, 9).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.6102F, 0.32F, 1.1956F, 0.0F, 0.0F));

		PartDefinition cube_r303 = upperleg1.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(96, 6).addBox(-1.0F, -0.3F, -0.1F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.2792F, -0.7711F, 0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r304 = upperleg1.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(78, 77).addBox(-1.0F, 0.0F, -0.9F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.0F, -0.4271F, 0.5838F, -0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r305 = upperleg1.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(19, 94).addBox(-1.0F, -2.2F, 0.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.4391F, -0.9515F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r306 = upperleg1.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(90, 85).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.5801F, -1.1162F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r307 = upperleg1.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(19, 84).addBox(-1.0F, -0.0545F, 0.0573F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(84, 53).addBox(-1.0F, -0.0545F, -0.0427F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.014F)), PartPose.offsetAndRotation(0.0F, 4.7391F, -2.3515F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r308 = upperleg1.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(59, 95).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.1759F, -1.2269F, 0.4102F, 0.0F, 0.0F));

		PartDefinition cube_r309 = upperleg1.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(90, 45).addBox(-1.0F, -1.0F, -0.4F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 10.4341F, -0.679F, 0.4625F, 0.0F, 0.0F));

		PartDefinition cube_r310 = upperleg1.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(19, 90).addBox(-1.0F, 0.9346F, 0.0071F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.006F))
				.texOffs(82, 5).addBox(-1.0F, -0.0654F, 0.0071F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 8.7391F, -2.0515F, 0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r311 = upperleg1.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(90, 41).addBox(-1.0F, -2.0F, 0.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.0F, 1.8183F, -1.4847F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r312 = upperleg1.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(86, 63).addBox(-1.0F, -3.0F, 0.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.6795F, -2.3868F, -0.3054F, 0.0F, 0.0F));

		PartDefinition lowerleg1 = upperleg1.addOrReplaceChild("lowerleg1", CubeListBuilder.create().texOffs(53, 57).addBox(-1.5F, -0.0672F, -0.031F, 2.0F, 13.0F, 1.0F, new CubeDeformation(0.093F))
				.texOffs(12, 68).addBox(-1.5F, 3.9328F, -0.331F, 2.0F, 9.0F, 1.0F, new CubeDeformation(0.1F))
				.texOffs(19, 73).addBox(-1.5F, -0.0672F, -1.331F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.098F))
				.texOffs(48, 65).addBox(0.9F, 1.9328F, -0.156F, 1.0F, 11.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(44, 85).addBox(0.9F, -0.0672F, -0.656F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.1F, 11.4417F, -0.4438F, 1.0036F, 0.0F, 0.0F));

		PartDefinition cube_r313 = lowerleg1.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(83, 41).addBox(1.9F, -4.2127F, 0.0221F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.104F)), PartPose.offsetAndRotation(-3.4F, 4.4328F, -0.331F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r314 = lowerleg1.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(0, 86).addBox(-1.0F, -1.5F, -0.325F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(-0.5F, 2.1199F, 0.651F, -0.2182F, 0.0F, 0.0F));

		PartDefinition feet1 = lowerleg1.addOrReplaceChild("feet1", CubeListBuilder.create().texOffs(53, 72).addBox(-1.0F, -0.5979F, -0.7239F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1F, 13.631F, 0.4592F, -0.9559F, 0.0F, 0.0F));

		PartDefinition toes1 = feet1.addOrReplaceChild("toes1", CubeListBuilder.create().texOffs(60, 64).addBox(-2.0F, -0.3F, -3.0F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.1583F, 0.0265F, 0.3074F, 0.0F, 0.0F));

		PartDefinition toes2 = toes1.addOrReplaceChild("toes2", CubeListBuilder.create().texOffs(50, 20).addBox(-2.0F, -0.3F, -4.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0141F, -2.64F, -0.2599F, 0.0F, 0.0F));

		PartDefinition upperleg2 = basin.addOrReplaceChild("upperleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.0F, 1.9811F, 0.8218F, -0.9076F, 0.0F, 0.0F));

		PartDefinition cube_r315 = upperleg2.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(0, 97).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.7267F, -0.1198F, 2.1991F, 0.0F, 0.0F));

		PartDefinition cube_r316 = upperleg2.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(96, 24).addBox(-1.0F, -1.0F, -1.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(96, 21).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.6102F, 0.32F, 1.1956F, 0.0F, 0.0F));

		PartDefinition cube_r317 = upperleg2.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(96, 12).addBox(-1.0F, -0.3F, -0.1F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.2792F, -0.7711F, 0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r318 = upperleg2.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(12, 79).addBox(-1.0F, 0.0F, -0.9F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.0F, -0.4271F, 0.5838F, -0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r319 = upperleg2.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(94, 27).addBox(-1.0F, -2.2F, 0.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.4391F, -0.9515F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r320 = upperleg2.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(40, 91).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.5801F, -1.1162F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r321 = upperleg2.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(37, 84).addBox(-1.0F, -0.0545F, 0.0573F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(85, 35).addBox(-1.0F, -0.0545F, -0.0427F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.014F)), PartPose.offsetAndRotation(0.0F, 4.7391F, -2.3515F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r322 = upperleg2.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(96, 3).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.1759F, -1.2269F, 0.4102F, 0.0F, 0.0F));

		PartDefinition cube_r323 = upperleg2.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(90, 81).addBox(-1.0F, -1.0F, -0.4F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 10.4341F, -0.679F, 0.4625F, 0.0F, 0.0F));

		PartDefinition cube_r324 = upperleg2.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(33, 90).addBox(-1.0F, 0.9346F, 0.0071F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.006F))
				.texOffs(96, 0).addBox(-1.0F, -0.0654F, 0.0071F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 8.7391F, -2.0515F, 0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r325 = upperleg2.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(90, 49).addBox(-1.0F, -2.0F, 0.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.0F, 1.8183F, -1.4847F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r326 = upperleg2.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(65, 86).addBox(-1.0F, -3.0F, 0.0F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.6795F, -2.3868F, -0.3054F, 0.0F, 0.0F));

		PartDefinition lowerleg2 = upperleg2.addOrReplaceChild("lowerleg2", CubeListBuilder.create().texOffs(0, 58).addBox(-0.5F, -0.0672F, -0.031F, 2.0F, 13.0F, 1.0F, new CubeDeformation(0.093F))
				.texOffs(60, 69).addBox(-0.5F, 3.9328F, -0.331F, 2.0F, 9.0F, 1.0F, new CubeDeformation(0.1F))
				.texOffs(73, 54).addBox(-0.5F, -0.0672F, -1.331F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.098F))
				.texOffs(7, 68).addBox(-1.9F, 1.9328F, -0.156F, 1.0F, 11.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(85, 75).addBox(-1.9F, -0.0672F, -0.656F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.1F, 11.4417F, -0.4438F, 1.4835F, 0.0F, 0.0F));

		PartDefinition cube_r327 = lowerleg2.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(83, 47).addBox(-3.9F, -4.2127F, 0.0221F, 2.0F, 4.0F, 1.0F, new CubeDeformation(0.104F)), PartPose.offsetAndRotation(3.4F, 4.4328F, -0.331F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r328 = lowerleg2.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(58, 86).addBox(-1.0F, -1.5F, -0.325F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.1F)), PartPose.offsetAndRotation(0.5F, 2.1199F, 0.651F, -0.2182F, 0.0F, 0.0F));

		PartDefinition feet2 = lowerleg2.addOrReplaceChild("feet2", CubeListBuilder.create().texOffs(0, 73).addBox(-1.0F, -0.5979F, -0.7239F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 13.631F, 0.4592F, -1.3355F, 0.0F, 0.0F));

		PartDefinition toes3 = feet2.addOrReplaceChild("toes3", CubeListBuilder.create().texOffs(33, 65).addBox(-2.0F, -0.3F, -3.0F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.1583F, 0.0265F, 1.6163F, 0.0F, 0.0F));

		PartDefinition toes4 = toes3.addOrReplaceChild("toes4", CubeListBuilder.create().texOffs(57, 36).addBox(-2.0F, -0.3F, -4.0F, 4.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0141F, -2.64F, -0.5217F, 0.0F, 0.0F));

		PartDefinition bone2 = basin.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offset(2.1F, 2.8694F, 0.0452F));

		PartDefinition cube_r329 = bone2.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(99, 89).addBox(-0.6F, -1.3F, -0.125F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(-0.2F, -2.2976F, 2.3982F, -0.8942F, -0.0136F, 0.1566F));

		PartDefinition cube_r330 = bone2.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(58, 98).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.2F, -4.2818F, -0.583F, -2.0159F, 0.0F, 0.0F));

		PartDefinition cube_r331 = bone2.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(104, 75).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, -4.3603F, 0.414F, -1.4923F, 0.0F, 0.0F));

		PartDefinition cube_r332 = bone2.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(75, 104).addBox(-0.5F, -0.525F, -1.825F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.2F, -2.7758F, 1.4607F, -0.7069F, 0.0F, 0.0F));

		PartDefinition cube_r333 = bone2.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(106, 62).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.2F, -3.6594F, 4.0142F, 2.1729F, 0.0F, 0.0F));

		PartDefinition cube_r334 = bone2.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(83, 106).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(106, 68).addBox(-0.5F, -0.1F, -1.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.2F, -3.9684F, 3.0632F, 1.2566F, 0.0F, 0.0F));

		PartDefinition cube_r335 = bone2.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(104, 78).addBox(-0.5F, -0.75F, -0.775F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.2F, -3.186F, 3.0331F, 0.2531F, 0.0F, 0.0F));

		PartDefinition cube_r336 = bone2.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(59, 91).addBox(-0.5F, -1.125F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, -2.7758F, 1.4607F, -0.1396F, 0.0F, 0.0F));

		PartDefinition cube_r337 = bone2.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(101, 69).addBox(-0.0103F, 0.517F, -4.9707F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(-1.8F, 2.7F, -1.9F, 1.3632F, -0.0695F, 0.0963F));

		PartDefinition cube_r338 = bone2.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(102, 96).addBox(-0.0103F, 2.9502F, -3.3772F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F))
				.texOffs(96, 102).addBox(-0.0103F, 2.3502F, -3.3772F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8F, 2.7F, -1.9F, 0.796F, -0.0695F, 0.0963F));

		PartDefinition cube_r339 = bone2.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(56, 102).addBox(-0.0103F, 3.1023F, -1.333F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(-1.8F, 2.7F, -1.9F, 0.1851F, -0.0695F, 0.0963F));

		PartDefinition cube_r340 = bone2.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(7, 86).addBox(-0.0103F, -0.0064F, -0.1205F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(-1.8F, 2.7F, -1.9F, -0.2076F, -0.0695F, 0.0963F));

		PartDefinition cube_r341 = bone2.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(43, 95).addBox(-0.9869F, 3.1557F, -0.0217F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.4F, -2.7F, 0.0F, -0.3275F, -0.0522F, 0.2357F));

		PartDefinition cube_r342 = bone2.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(26, 97).addBox(-1.3701F, 1.0545F, -2.8807F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.4F, -2.7F, 0.0F, 0.4143F, -0.0522F, 0.131F));

		PartDefinition cube_r343 = bone2.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(89, 10).addBox(-1.0985F, 0.1012F, -3.5667F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.4F, -2.7F, 0.0F, 1.3875F, 0.0F, 0.2182F));

		PartDefinition cube_r344 = bone2.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(106, 59).addBox(-1.0985F, -1.3347F, 2.5136F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.4F, -2.7F, 0.0F, -1.0996F, 0.0F, 0.2182F));

		PartDefinition cube_r345 = bone2.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(24, 101).addBox(-1.0985F, 6.2813F, -4.6863F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.4F, -2.7F, 0.0F, 1.1257F, 0.0F, 0.2182F));

		PartDefinition cube_r346 = bone2.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(71, 93).addBox(-1.0985F, 3.2801F, -2.9009F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4F, -2.7F, 0.0F, 0.8639F, 0.0F, 0.2182F));

		PartDefinition cube_r347 = bone2.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(98, 59).addBox(-1.0985F, 4.0009F, -0.9029F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.4F, -2.7F, 0.0F, 0.5149F, 0.0F, 0.2182F));

		PartDefinition cube_r348 = bone2.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(12, 87).addBox(-1.0985F, 2.2462F, 1.0136F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.4F, -2.7F, 0.0F, -0.096F, 0.0F, 0.2182F));

		PartDefinition cube_r349 = bone2.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(48, 95).addBox(-1.0985F, -0.4348F, -0.0443F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.006F))
				.texOffs(26, 85).addBox(-1.0985F, -0.4348F, 0.6557F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4F, -2.7F, 0.0F, -0.0524F, 0.0F, 0.2182F));

		PartDefinition cube_r350 = bone2.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(51, 85).addBox(-1.0985F, -0.2871F, 0.1939F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.4F, -2.7F, 0.0F, -0.8378F, 0.0F, 0.2182F));

		PartDefinition bone4 = basin.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offset(-1.7F, 2.8694F, 0.0452F));

		PartDefinition cube_r351 = bone4.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(99, 89).mirror().addBox(-0.4F, -1.3F, -0.125F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.001F)).mirror(false), PartPose.offsetAndRotation(0.2F, -2.2976F, 2.3982F, -0.8942F, 0.0136F, -0.1566F));

		PartDefinition cube_r352 = bone4.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(58, 98).mirror().addBox(-0.5F, -2.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.2F, -4.2818F, -0.583F, -2.0159F, 0.0F, 0.0F));

		PartDefinition cube_r353 = bone4.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(104, 75).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.2F, -4.3603F, 0.414F, -1.4923F, 0.0F, 0.0F));

		PartDefinition cube_r354 = bone4.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(75, 104).mirror().addBox(-0.5F, -0.525F, -1.825F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.2F, -2.7758F, 1.4607F, -0.7069F, 0.0F, 0.0F));

		PartDefinition cube_r355 = bone4.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(106, 62).mirror().addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.2F, -3.6594F, 4.0142F, 2.1729F, 0.0F, 0.0F));

		PartDefinition cube_r356 = bone4.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(83, 106).mirror().addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(106, 68).mirror().addBox(-0.5F, -0.1F, -1.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.2F, -3.9684F, 3.0632F, 1.2566F, 0.0F, 0.0F));

		PartDefinition cube_r357 = bone4.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(104, 78).mirror().addBox(-0.5F, -0.75F, -0.775F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.2F, -3.186F, 3.0331F, 0.2531F, 0.0F, 0.0F));

		PartDefinition cube_r358 = bone4.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(59, 91).mirror().addBox(-0.5F, -1.125F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.2F, -2.7758F, 1.4607F, -0.1396F, 0.0F, 0.0F));

		PartDefinition cube_r359 = bone4.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(101, 69).mirror().addBox(-0.9897F, 0.517F, -4.9707F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.013F)).mirror(false), PartPose.offsetAndRotation(1.8F, 2.7F, -1.9F, 1.3632F, 0.0695F, -0.0963F));

		PartDefinition cube_r360 = bone4.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(102, 96).mirror().addBox(-0.9897F, 2.9502F, -3.3772F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false)
				.texOffs(96, 102).mirror().addBox(-0.9897F, 2.3502F, -3.3772F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.8F, 2.7F, -1.9F, 0.796F, 0.0695F, -0.0963F));

		PartDefinition cube_r361 = bone4.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(56, 102).mirror().addBox(-0.9897F, 3.1023F, -1.333F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.013F)).mirror(false), PartPose.offsetAndRotation(1.8F, 2.7F, -1.9F, 0.1851F, 0.0695F, -0.0963F));

		PartDefinition cube_r362 = bone4.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(7, 86).mirror().addBox(-0.9897F, -0.0064F, -0.1205F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.01F)).mirror(false), PartPose.offsetAndRotation(1.8F, 2.7F, -1.9F, -0.2076F, 0.0695F, -0.0963F));

		PartDefinition cube_r363 = bone4.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(43, 95).mirror().addBox(-0.0131F, 3.1557F, -0.0217F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.013F)).mirror(false), PartPose.offsetAndRotation(-0.4F, -2.7F, 0.0F, -0.3275F, 0.0522F, -0.2357F));

		PartDefinition cube_r364 = bone4.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(26, 97).mirror().addBox(0.3701F, 1.0545F, -2.8807F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.4F, -2.7F, 0.0F, 0.4143F, 0.0522F, -0.131F));

		PartDefinition cube_r365 = bone4.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(89, 10).mirror().addBox(0.0985F, 0.1012F, -3.5667F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.4F, -2.7F, 0.0F, 1.3875F, 0.0F, -0.2182F));

		PartDefinition cube_r366 = bone4.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(106, 59).mirror().addBox(0.0985F, -1.3347F, 2.5136F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.4F, -2.7F, 0.0F, -1.0996F, 0.0F, -0.2182F));

		PartDefinition cube_r367 = bone4.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(24, 101).mirror().addBox(0.0985F, 6.2813F, -4.6863F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.4F, -2.7F, 0.0F, 1.1257F, 0.0F, -0.2182F));

		PartDefinition cube_r368 = bone4.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(71, 93).mirror().addBox(0.0985F, 3.2801F, -2.9009F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, -2.7F, 0.0F, 0.8639F, 0.0F, -0.2182F));

		PartDefinition cube_r369 = bone4.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(98, 59).mirror().addBox(0.0985F, 4.0009F, -0.9029F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.4F, -2.7F, 0.0F, 0.5149F, 0.0F, -0.2182F));

		PartDefinition cube_r370 = bone4.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(12, 87).mirror().addBox(0.0985F, 2.2462F, 1.0136F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.4F, -2.7F, 0.0F, -0.096F, 0.0F, -0.2182F));

		PartDefinition cube_r371 = bone4.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(48, 95).mirror().addBox(0.0985F, -0.4348F, -0.0443F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false)
				.texOffs(26, 85).mirror().addBox(0.0985F, -0.4348F, 0.6557F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, -2.7F, 0.0F, -0.0524F, 0.0F, -0.2182F));

		PartDefinition cube_r372 = bone4.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(51, 85).mirror().addBox(0.0985F, -0.2871F, 0.1939F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.001F)).mirror(false), PartPose.offsetAndRotation(-0.4F, -2.7F, 0.0F, -0.8378F, 0.0F, -0.2182F));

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