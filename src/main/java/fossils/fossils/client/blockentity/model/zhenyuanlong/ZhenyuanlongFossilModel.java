package fossils.fossils.client.blockentity.model.zhenyuanlong;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class ZhenyuanlongFossilModel extends SkullModelBase {
	private final ModelPart fossil;
	private final ModelPart root;
	private final ModelPart Hips;
	private final ModelPart Bodymiddle;
	private final ModelPart body;
	private final ModelPart body2;
	private final ModelPart Bodyfront;
	private final ModelPart Neckbase;
	private final ModelPart neck;
	private final ModelPart Neckmiddle;
	private final ModelPart neck2;
	private final ModelPart neck5;
	private final ModelPart neck6;
	private final ModelPart Head;
	private final ModelPart Lowerjawbase;
	private final ModelPart leftFace;
	private final ModelPart rightFace;
	private final ModelPart Rightupperarm;
	private final ModelPart Rightlowerarm;
	private final ModelPart Righthand;
	private final ModelPart Leftupperarm;
	private final ModelPart Leftlowerarm;
	private final ModelPart Lefthand;
	private final ModelPart bone;
	private final ModelPart bone4;
	private final ModelPart Tailbase;
	private final ModelPart tail2;
	private final ModelPart Tailmiddlebase;
	private final ModelPart tail;
	private final ModelPart Tailmiddleend;
	private final ModelPart Tailend;
	private final ModelPart Tailend2;
	private final ModelPart Tailend3;
	private final ModelPart Tailend4;
	private final ModelPart Tailend5;
	private final ModelPart Tailend6;
	private final ModelPart Tailend7;
	private final ModelPart Rightthigh;
	private final ModelPart Rightshin;
	private final ModelPart Rightankle;
	private final ModelPart Rightfoot;
	private final ModelPart Rightfoot2;
	private final ModelPart Rightfoot3;
	private final ModelPart Rightfoot4;
	private final ModelPart Rightfoot5;
	private final ModelPart Leftthigh;
	private final ModelPart Leftshin;
	private final ModelPart Leftankle;
	private final ModelPart Leftfoot;
	private final ModelPart Leftfoot2;
	private final ModelPart Leftfoot3;
	private final ModelPart Leftfoot4;
	private final ModelPart Leftfoot5;
	private final ModelPart bone2;
	private final ModelPart bone3;

	public ZhenyuanlongFossilModel(ModelPart root) {
		this.fossil = root.getChild("fossil");
		this.root = this.fossil.getChild("root");
		this.Hips = this.root.getChild("Hips");
		this.Bodymiddle = this.Hips.getChild("Bodymiddle");
		this.body = this.Bodymiddle.getChild("body");
		this.body2 = this.body.getChild("body2");
		this.Bodyfront = this.body2.getChild("Bodyfront");
		this.Neckbase = this.Bodyfront.getChild("Neckbase");
		this.neck = this.Neckbase.getChild("neck");
		this.Neckmiddle = this.neck.getChild("Neckmiddle");
		this.neck2 = this.Neckmiddle.getChild("neck2");
		this.neck5 = this.neck2.getChild("neck5");
		this.neck6 = this.neck5.getChild("neck6");
		this.Head = this.neck6.getChild("Head");
		this.Lowerjawbase = this.Head.getChild("Lowerjawbase");
		this.leftFace = this.Head.getChild("leftFace");
		this.rightFace = this.Head.getChild("rightFace");
		this.Rightupperarm = this.Bodyfront.getChild("Rightupperarm");
		this.Rightlowerarm = this.Rightupperarm.getChild("Rightlowerarm");
		this.Righthand = this.Rightlowerarm.getChild("Righthand");
		this.Leftupperarm = this.Bodyfront.getChild("Leftupperarm");
		this.Leftlowerarm = this.Leftupperarm.getChild("Leftlowerarm");
		this.Lefthand = this.Leftlowerarm.getChild("Lefthand");
		this.bone = this.Bodyfront.getChild("bone");
		this.bone4 = this.Bodyfront.getChild("bone4");
		this.Tailbase = this.Hips.getChild("Tailbase");
		this.tail2 = this.Tailbase.getChild("tail2");
		this.Tailmiddlebase = this.tail2.getChild("Tailmiddlebase");
		this.tail = this.Tailmiddlebase.getChild("tail");
		this.Tailmiddleend = this.tail.getChild("Tailmiddleend");
		this.Tailend = this.Tailmiddleend.getChild("Tailend");
		this.Tailend2 = this.Tailend.getChild("Tailend2");
		this.Tailend3 = this.Tailend2.getChild("Tailend3");
		this.Tailend4 = this.Tailend3.getChild("Tailend4");
		this.Tailend5 = this.Tailend4.getChild("Tailend5");
		this.Tailend6 = this.Tailend5.getChild("Tailend6");
		this.Tailend7 = this.Tailend6.getChild("Tailend7");
		this.Rightthigh = this.Hips.getChild("Rightthigh");
		this.Rightshin = this.Rightthigh.getChild("Rightshin");
		this.Rightankle = this.Rightshin.getChild("Rightankle");
		this.Rightfoot = this.Rightankle.getChild("Rightfoot");
		this.Rightfoot2 = this.Rightfoot.getChild("Rightfoot2");
		this.Rightfoot3 = this.Rightankle.getChild("Rightfoot3");
		this.Rightfoot4 = this.Rightfoot3.getChild("Rightfoot4");
		this.Rightfoot5 = this.Rightfoot4.getChild("Rightfoot5");
		this.Leftthigh = this.Hips.getChild("Leftthigh");
		this.Leftshin = this.Leftthigh.getChild("Leftshin");
		this.Leftankle = this.Leftshin.getChild("Leftankle");
		this.Leftfoot = this.Leftankle.getChild("Leftfoot");
		this.Leftfoot2 = this.Leftfoot.getChild("Leftfoot2");
		this.Leftfoot3 = this.Leftankle.getChild("Leftfoot3");
		this.Leftfoot4 = this.Leftfoot3.getChild("Leftfoot4");
		this.Leftfoot5 = this.Leftfoot4.getChild("Leftfoot5");
		this.bone2 = this.Hips.getChild("bone2");
		this.bone3 = this.Hips.getChild("bone3");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition fossil = partdefinition.addOrReplaceChild("fossil", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition root = fossil.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, -32.0F, 12.0F));

		PartDefinition Hips = root.addOrReplaceChild("Hips", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -8.6962F, -6.984F, -0.1422F, 0.0F, 0.0F));

		PartDefinition cube_r1 = Hips.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 28).addBox(-2.0F, -3.7F, 0.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 11.1633F, -4.13F, -0.1595F, 0.0F, 0.0F));

		PartDefinition cube_r2 = Hips.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(112, 32).addBox(0.0F, -1.315F, -0.051F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8298F, 1.0353F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r3 = Hips.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(112, 28).addBox(0.0F, -1.3F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8556F, -1.0156F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r4 = Hips.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(26, 112).addBox(0.0F, -4.1F, -3.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(0, 19).addBox(-0.5F, -2.8F, -4.5F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 1.9702F, 0.4353F, -0.0175F, 0.0F, 0.0F));

		PartDefinition Bodymiddle = Hips.addOrReplaceChild("Bodymiddle", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.01F, -0.3678F, -3.6167F, -0.1158F, 0.0F, 0.0F));

		PartDefinition cube_r5 = Bodymiddle.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(21, 0).addBox(-2.0F, -4.0302F, 4.8151F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 10.637F, -8.0482F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r6 = Bodymiddle.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(100, 79).mirror().addBox(-4.2375F, -1.8712F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0568F, -2.9079F, 0.0056F, 0.3212F, -1.4982F));

		PartDefinition cube_r7 = Bodymiddle.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(101, 2).mirror().addBox(-2.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0568F, -2.9079F, 0.1744F, 0.2711F, -0.9342F));

		PartDefinition cube_r8 = Bodymiddle.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(107, 111).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0568F, -2.9079F, 0.271F, 0.1408F, -0.4711F));

		PartDefinition cube_r9 = Bodymiddle.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(112, 26).mirror().addBox(-1.8817F, -0.4515F, -0.5598F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0568F, -0.8079F, 0.012F, 0.1541F, -1.237F));

		PartDefinition cube_r10 = Bodymiddle.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(10, 112).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0568F, -0.8079F, 0.075F, 0.1081F, -0.7638F));

		PartDefinition cube_r11 = Bodymiddle.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(10, 112).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0568F, -0.8079F, 0.075F, -0.1081F, 0.7638F));

		PartDefinition cube_r12 = Bodymiddle.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(112, 26).addBox(0.8817F, -0.4515F, -0.5598F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0568F, -0.8079F, 0.012F, -0.1541F, 1.237F));

		PartDefinition cube_r13 = Bodymiddle.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(107, 111).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0568F, -2.9079F, 0.271F, -0.1408F, 0.4711F));

		PartDefinition cube_r14 = Bodymiddle.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(101, 2).addBox(0.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0568F, -2.9079F, 0.1744F, -0.2711F, 0.9342F));

		PartDefinition cube_r15 = Bodymiddle.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(100, 79).addBox(2.2375F, -1.8712F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0568F, -2.9079F, 0.0056F, -0.3212F, 1.4982F));

		PartDefinition cube_r16 = Bodymiddle.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(72, 59).addBox(-0.49F, -2.5F, 2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.1892F, -5.8242F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r17 = Bodymiddle.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(88, 94).addBox(0.01F, -1.2092F, -0.1729F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4961F, -1.2479F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r18 = Bodymiddle.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(40, 92).addBox(0.01F, -1.0814F, -0.0939F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5386F, -3.357F, 0.0436F, 0.0F, 0.0F));

		PartDefinition body = Bodymiddle.addOrReplaceChild("body", CubeListBuilder.create().texOffs(32, 58).addBox(0.01F, -1.4793F, -2.0269F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0392F, -3.4242F, 0.0352F, 0.1308F, 0.0046F));

		PartDefinition cube_r19 = body.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(17, 20).addBox(-2.0F, -3.9302F, -0.0849F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 10.8253F, -4.063F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r20 = body.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(53, 6).mirror().addBox(-6.2375F, -1.8712F, -0.5598F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.3838F, 0.014F, 0.4256F, -1.4952F));

		PartDefinition cube_r21 = body.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(67, 37).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.3838F, 0.2407F, 0.3547F, -0.9138F));

		PartDefinition cube_r22 = body.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(78, 47).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.3838F, 0.3659F, 0.1876F, -0.4555F));

		PartDefinition cube_r23 = body.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(85, 34).mirror().addBox(-5.2375F, -1.8712F, -0.5598F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.4838F, 0.0111F, 0.3908F, -1.4963F));

		PartDefinition cube_r24 = body.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(101, 12).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.4838F, 0.2182F, 0.327F, -0.9213F));

		PartDefinition cube_r25 = body.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(110, 44).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.4838F, 0.3341F, 0.1722F, -0.4612F));

		PartDefinition cube_r26 = body.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(110, 44).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.4838F, 0.3341F, -0.1722F, 0.4612F));

		PartDefinition cube_r27 = body.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(101, 12).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.4838F, 0.2182F, -0.327F, 0.9213F));

		PartDefinition cube_r28 = body.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(85, 34).addBox(2.2375F, -1.8712F, -0.5598F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.4838F, 0.0111F, -0.3908F, 1.4963F));

		PartDefinition cube_r29 = body.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(78, 47).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.3838F, 0.3659F, -0.1876F, 0.4555F));

		PartDefinition cube_r30 = body.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(67, 37).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.3838F, 0.2407F, -0.3547F, 0.9138F));

		PartDefinition cube_r31 = body.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(53, 6).addBox(2.2375F, -1.8712F, -0.5598F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.3838F, 0.014F, -0.4256F, 1.4952F));

		PartDefinition cube_r32 = body.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(10, 58).addBox(-0.49F, -2.5F, -1.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.15F, -2.4F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r33 = body.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(58, 83).addBox(0.01F, -0.9961F, -0.023F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2F, -4.0F, 0.0175F, 0.0F, 0.0F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1981F, -3.9083F, 0.0526F, 0.0871F, 0.0046F));

		PartDefinition cube_r34 = body2.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(36, 16).mirror().addBox(-8.2375F, -1.8712F, -0.5599F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.3838F, 0.0104F, 0.4435F, -1.4446F));

		PartDefinition cube_r35 = body2.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(78, 30).mirror().addBox(-2.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.3838F, 0.2483F, 0.3714F, -0.859F));

		PartDefinition cube_r36 = body2.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(110, 58).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.3838F, 0.38F, 0.1994F, -0.4007F));

		PartDefinition cube_r37 = body2.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(65, 47).mirror().addBox(-7.2375F, -1.8712F, -0.5598F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.3838F, -0.0081F, 0.411F, -1.4353F));

		PartDefinition cube_r38 = body2.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(111, 88).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.3838F, 0.3427F, 0.1977F, -0.3911F));

		PartDefinition cube_r39 = body2.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(97, 41).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.3838F, 0.2142F, 0.3536F, -0.8542F));

		PartDefinition cube_r40 = body2.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(97, 41).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.3838F, 0.2142F, -0.3536F, 0.8542F));

		PartDefinition cube_r41 = body2.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(111, 88).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.3838F, 0.3427F, -0.1977F, 0.3911F));

		PartDefinition cube_r42 = body2.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(65, 47).addBox(2.2375F, -1.8712F, -0.5598F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.3838F, -0.0081F, -0.411F, 1.4353F));

		PartDefinition cube_r43 = body2.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(110, 58).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.3838F, 0.38F, -0.1994F, 0.4007F));

		PartDefinition cube_r44 = body2.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(78, 30).addBox(0.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.3838F, 0.2483F, -0.3714F, 0.859F));

		PartDefinition cube_r45 = body2.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(36, 16).addBox(2.2375F, -1.8712F, -0.5599F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.3838F, 0.0104F, -0.4435F, 1.4446F));

		PartDefinition cube_r46 = body2.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(32, 62).addBox(-0.49F, -2.5F, -1.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.15F, -2.4F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r47 = body2.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(112, 46).addBox(0.01F, -0.9513F, -0.0922F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.328F, -1.9347F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r48 = body2.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(52, 53).addBox(-2.0F, -2.9387F, -1.9544F, 4.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 9.6045F, -0.7107F, -0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r49 = body2.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(84, 99).addBox(0.01F, -1.3F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.1535F, -3.5038F, 0.0698F, 0.0F, 0.0F));

		PartDefinition Bodyfront = body2.addOrReplaceChild("Bodyfront", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0679F, -4.0053F, 0.256F, 0.0844F, 0.0221F));

		PartDefinition cube_r50 = Bodyfront.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(84, 112).addBox(0.01F, -0.9818F, -0.0391F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2872F, -1.9452F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r51 = Bodyfront.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(54, 91).addBox(0.01F, -1.2018F, -0.0314F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0872F, -3.9452F, -0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r52 = Bodyfront.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(65, 45).mirror().addBox(-4.3304F, -1.3828F, -0.6382F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.2811F, 8.7469F, -2.2945F, 0.1308F, 1.0392F, 0.1378F));

		PartDefinition cube_r53 = Bodyfront.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(83, 66).mirror().addBox(-2.8063F, -1.3466F, -0.7296F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.2811F, 8.7469F, -2.2945F, 0.2908F, 0.6336F, 0.4595F));

		PartDefinition cube_r54 = Bodyfront.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(21, 8).mirror().addBox(-5.6559F, -1.3755F, -0.5917F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.1577F, 8.9316F, -2.6079F, 0.1002F, 1.2257F, 0.0973F));

		PartDefinition cube_r55 = Bodyfront.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(99, 77).mirror().addBox(-2.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.154F, -1.4838F, 0.1007F, 0.2107F, -0.8663F));

		PartDefinition cube_r56 = Bodyfront.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(36, 18).mirror().addBox(-8.2375F, -1.8712F, -0.5599F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.154F, -1.4838F, -0.0241F, 0.2319F, -1.4208F));

		PartDefinition cube_r57 = Bodyfront.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(111, 92).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.154F, -1.4838F, 0.1791F, 0.1189F, -0.3974F));

		PartDefinition cube_r58 = Bodyfront.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(50, 65).mirror().addBox(-7.2375F, -1.8712F, -0.5598F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.329F, -3.5088F, 0.0162F, 0.2927F, -1.4732F));

		PartDefinition cube_r59 = Bodyfront.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(100, 47).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.329F, -3.5088F, 0.1675F, 0.2417F, -0.9142F));

		PartDefinition cube_r60 = Bodyfront.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(111, 94).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.329F, -3.5088F, 0.2517F, 0.1174F, -0.4518F));

		PartDefinition cube_r61 = Bodyfront.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(111, 94).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.329F, -3.5088F, 0.2517F, -0.1174F, 0.4518F));

		PartDefinition cube_r62 = Bodyfront.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(100, 47).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.329F, -3.5088F, 0.1675F, -0.2417F, 0.9142F));

		PartDefinition cube_r63 = Bodyfront.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(50, 65).addBox(2.2375F, -1.8712F, -0.5598F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.329F, -3.5088F, 0.0162F, -0.2927F, 1.4732F));

		PartDefinition cube_r64 = Bodyfront.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(111, 92).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.154F, -1.4838F, 0.1791F, -0.1189F, 0.3974F));

		PartDefinition cube_r65 = Bodyfront.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(36, 18).addBox(2.2375F, -1.8712F, -0.5599F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.154F, -1.4838F, -0.0241F, -0.2319F, 1.4208F));

		PartDefinition cube_r66 = Bodyfront.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(99, 77).addBox(0.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.154F, -1.4838F, 0.1007F, -0.2107F, 0.8663F));

		PartDefinition cube_r67 = Bodyfront.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(21, 8).addBox(-0.3441F, -1.3755F, -0.5917F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1777F, 8.9316F, -2.6079F, 0.1002F, -1.2257F, -0.0973F));

		PartDefinition cube_r68 = Bodyfront.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(83, 66).addBox(-0.1937F, -1.3466F, -0.7296F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3011F, 8.7469F, -2.2945F, 0.2908F, -0.6336F, -0.4595F));

		PartDefinition cube_r69 = Bodyfront.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(65, 45).addBox(-0.6696F, -1.3828F, -0.6382F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3011F, 8.7469F, -2.2945F, 0.1308F, -1.0392F, -0.1378F));

		PartDefinition cube_r70 = Bodyfront.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(51, 8).addBox(-0.49F, -0.75F, -4.8F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.4128F, -0.1452F, 0.0524F, 0.0F, 0.0F));

		PartDefinition Neckbase = Bodyfront.addOrReplaceChild("Neckbase", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.3433F, -5.038F, 0.2276F, 0.0F, 0.0F));

		PartDefinition cube_r71 = Neckbase.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(23, 80).addBox(0.01F, -1.05F, -0.8F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4338F, -0.093F, -0.2712F, 0.0F, 0.0F));

		PartDefinition cube_r72 = Neckbase.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(44, 87).mirror().addBox(-0.198F, -2.1724F, -0.9141F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(-0.99F, 9.0652F, -0.2576F, -0.6007F, -0.2175F, 0.1468F));

		PartDefinition cube_r73 = Neckbase.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(74, 42).mirror().addBox(-6.2375F, -1.8712F, -0.5598F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.2017F, -0.4429F, 0.1537F, 0.255F, -1.5251F));

		PartDefinition cube_r74 = Neckbase.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(98, 0).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.2017F, -0.4429F, 0.2624F, 0.1404F, -0.9852F));

		PartDefinition cube_r75 = Neckbase.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(111, 90).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.2017F, -0.4429F, 0.2911F, -0.0145F, -0.5388F));

		PartDefinition cube_r76 = Neckbase.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(111, 90).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.2017F, -0.4429F, 0.2911F, 0.0145F, 0.5388F));

		PartDefinition cube_r77 = Neckbase.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(98, 0).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.2017F, -0.4429F, 0.2624F, -0.1404F, 0.9852F));

		PartDefinition cube_r78 = Neckbase.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(74, 42).addBox(2.2375F, -1.8712F, -0.5598F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.2017F, -0.4429F, 0.1537F, -0.255F, 1.5251F));

		PartDefinition cube_r79 = Neckbase.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(40, 68).addBox(0.01F, -1.3F, -0.2F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.7866F, -2.5173F, -0.4276F, 0.0F, 0.0F));

		PartDefinition cube_r80 = Neckbase.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(44, 87).addBox(-0.802F, -2.1724F, -0.9141F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(1.01F, 9.0652F, -0.2576F, -0.6007F, 0.2175F, -0.1468F));

		PartDefinition cube_r81 = Neckbase.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(0, 77).addBox(-1.0F, -2.1724F, -0.7652F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 9.0652F, -0.2576F, -0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r82 = Neckbase.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(64, 16).addBox(-1.0F, -2.0217F, -0.9571F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 7.0002F, -2.4337F, -0.7592F, 0.0F, 0.0F));

		PartDefinition cube_r83 = Neckbase.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(64, 11).addBox(-1.0F, -4.5891F, -0.4826F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 4.4622F, -6.6583F, -1.2217F, 0.0F, 0.0F));

		PartDefinition cube_r84 = Neckbase.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(67, 32).addBox(-0.49F, -1.0987F, 2.4368F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2314F, -5.2422F, -0.1745F, 0.0F, 0.0F));

		PartDefinition neck = Neckbase.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.0606F, -2.8419F, -0.5387F, 0.2261F, -0.1332F));

		PartDefinition cube_r85 = neck.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(112, 52).addBox(0.01F, -0.782F, -0.1524F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, -0.8598F, -3.8812F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r86 = neck.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(112, 49).addBox(0.01F, -1.582F, -1.2524F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, -0.2172F, -0.6879F, 0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r87 = neck.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(9, 79).mirror().addBox(-0.0056F, -0.5394F, -0.0594F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.1036F, -3.8816F, -0.3664F, -0.1739F, -0.0076F));

		PartDefinition cube_r88 = neck.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(37, 79).mirror().addBox(-0.0056F, -0.5394F, -0.0594F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0851F, -1.8967F, -0.3221F, -0.1304F, -0.0115F));

		PartDefinition cube_r89 = neck.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(37, 79).addBox(0.0056F, -0.5394F, -0.0594F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0851F, -1.8967F, -0.3221F, 0.1304F, 0.0115F));

		PartDefinition cube_r90 = neck.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(9, 79).addBox(0.0056F, -0.5394F, -0.0594F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.1036F, -3.8816F, -0.3664F, 0.1739F, 0.0076F));

		PartDefinition cube_r91 = neck.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(21, 58).addBox(-0.49F, -0.682F, -3.2524F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, -0.2172F, -0.6879F, -0.0175F, 0.0F, 0.0F));

		PartDefinition Neckmiddle = neck.addOrReplaceChild("Neckmiddle", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.3382F, -3.6729F, -0.2637F, 0.3122F, 0.1348F));

		PartDefinition cube_r92 = Neckmiddle.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(55, 112).addBox(0.01F, -1.3829F, -1.4025F, 0.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F))
				.texOffs(10, 69).addBox(-0.49F, -0.6829F, -2.4025F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 0.2422F, -0.5849F, 0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r93 = Neckmiddle.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(99, 24).mirror().addBox(0.0152F, -0.4037F, 0.0518F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.6443F, -2.2072F, 0.0007F, -0.1304F, -0.0115F));

		PartDefinition cube_r94 = Neckmiddle.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(99, 24).addBox(-0.0152F, -0.4037F, 0.0518F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.6443F, -2.2072F, 0.0007F, 0.1304F, 0.0115F));

		PartDefinition neck2 = Neckmiddle.addOrReplaceChild("neck2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0111F, -3.0023F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r95 = neck2.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(75, 112).addBox(0.0F, -0.425F, 0.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 0.3037F, -0.9934F, 0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r96 = neck2.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(84, 12).addBox(-0.49F, -0.6F, -2.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, 0.1175F, 1.0228F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r97 = neck2.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(59, 99).mirror().addBox(0.0233F, -0.7767F, 0.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 1.3898F, -0.6644F, 0.3149F, -0.1304F, -0.0115F));

		PartDefinition cube_r98 = neck2.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(59, 99).addBox(-0.0233F, -0.7767F, 0.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 1.3898F, -0.6644F, 0.3149F, 0.1304F, 0.0115F));

		PartDefinition neck5 = neck2.addOrReplaceChild("neck5", CubeListBuilder.create(), PartPose.offset(0.0F, 0.8154F, -1.9236F));

		PartDefinition cube_r99 = neck5.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(78, 112).addBox(0.0F, -0.425F, 1.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.014F, 0.7967F, -1.7935F, 0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r100 = neck5.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(84, 16).addBox(-0.49F, -0.6F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.004F, 0.6105F, 0.2228F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r101 = neck5.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(99, 61).mirror().addBox(0.0233F, -0.9767F, 1.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.494F, 1.8828F, -1.4644F, 0.3149F, -0.1304F, -0.0115F));

		PartDefinition cube_r102 = neck5.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(99, 61).addBox(-0.0233F, -0.9767F, 1.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.514F, 1.8828F, -1.4644F, 0.3149F, 0.1304F, 0.0115F));

		PartDefinition neck6 = neck5.addOrReplaceChild("neck6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.925F, -1.675F, 0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r103 = neck6.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(81, 112).addBox(0.0F, -0.325F, 0.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.014F, 0.2872F, -1.008F, 0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r104 = neck6.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(23, 84).addBox(-0.49F, -0.6F, -2.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.004F, 0.101F, 1.0082F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r105 = neck6.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(96, 95).mirror().addBox(0.0233F, -0.8767F, 0.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.494F, 1.3733F, -0.679F, 0.3149F, -0.1304F, -0.0115F));

		PartDefinition cube_r106 = neck6.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(96, 95).addBox(-0.0233F, -0.8767F, 0.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.514F, 1.3733F, -0.679F, 0.3149F, 0.1304F, 0.0115F));

		PartDefinition Head = neck6.addOrReplaceChild("Head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.01F, 1.2791F, -1.3807F, 0.3586F, 0.0F, 0.0F));

		PartDefinition cube_r107 = Head.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(10, 64).addBox(-1.5F, -0.925F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.004F, -0.1052F, -1.6384F, -1.6319F, 0.0F, 0.0F));

		PartDefinition cube_r108 = Head.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(64, 6).addBox(-1.5F, -1.9023F, -0.3908F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.004F, -1.0013F, -1.7034F, 2.426F, 0.0F, 0.0F));

		PartDefinition cube_r109 = Head.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(52, 47).addBox(-1.5F, -0.5F, -2.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(0.004F, 0.4666F, -1.9676F, 0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r110 = Head.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(0, 81).addBox(-1.5F, -0.4F, -1.6F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, 1.566F, 0.1829F, 0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r111 = Head.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(78, 26).addBox(-1.5F, -1.2F, -0.6F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.004F, 0.8628F, -0.664F, -0.3229F, 0.0F, 0.0F));

		PartDefinition cube_r112 = Head.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(78, 44).addBox(-1.5F, -2.0F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.004F, 2.9238F, -1.0092F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r113 = Head.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(21, 64).addBox(-1.5F, -0.375F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.6035F, -2.144F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r114 = Head.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(75, 18).addBox(-1.5F, 0.897F, -0.7279F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 2.0374F, -2.8711F, 1.8937F, 0.0F, 0.0F));

		PartDefinition cube_r115 = Head.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(70, 79).addBox(-1.5F, -0.6046F, -0.9843F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 2.0374F, -2.8711F, -2.9496F, 0.0F, 0.0F));

		PartDefinition cube_r116 = Head.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(61, 79).addBox(-1.5F, -0.0371F, -0.3963F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 2.0374F, -2.8711F, -1.4661F, 0.0F, 0.0F));

		PartDefinition cube_r117 = Head.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(76, 32).addBox(-1.5F, -1.3068F, -1.9006F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 2.0374F, -2.8711F, 0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r118 = Head.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(85, 53).addBox(-1.025F, -0.1101F, -1.8464F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.704F, 3.3585F, -12.6914F, -2.7402F, 0.0F, 0.0F));

		PartDefinition cube_r119 = Head.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(107, 52).addBox(-1.175F, -0.7845F, -1.567F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.704F, 3.3585F, -12.6914F, -1.5272F, 0.0F, 0.0F));

		PartDefinition cube_r120 = Head.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(50, 107).addBox(-1.175F, -2.0721F, -1.163F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.704F, 3.3585F, -12.6914F, -0.6458F, 0.0F, 0.0F));

		PartDefinition cube_r121 = Head.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(85, 40).addBox(-1.175F, -0.0319F, 0.0481F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.704F, 1.0585F, -12.3914F, 0.4014F, 0.0F, 0.0F));

		PartDefinition cube_r122 = Head.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(85, 30).addBox(-1.2F, 0.0001F, -0.0048F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.704F, 0.2335F, -10.5164F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r123 = Head.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(18, 76).addBox(-1.0F, 0.0252F, -2.4128F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.004F, -1.5766F, -4.6003F, 0.288F, 0.0F, 0.0F));

		PartDefinition cube_r124 = Head.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(30, 85).addBox(-1.2F, 0.1166F, 1.8923F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.704F, 0.2335F, -10.5164F, 0.3229F, 0.0F, 0.0F));

		PartDefinition cube_r125 = Head.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(75, 4).addBox(-1.5F, -1.5287F, -1.4947F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.004F, -1.0013F, -1.7034F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r126 = Head.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(75, 0).addBox(-1.5F, -0.05F, -0.95F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.004F, -2.0013F, -2.7034F, 0.1833F, 0.0F, 0.0F));

		PartDefinition cube_r127 = Head.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(40, 75).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.004F, -1.5766F, -4.6003F, 0.3403F, 0.0F, 0.0F));

		PartDefinition cube_r128 = Head.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(75, 14).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.004F, -1.8773F, -3.6466F, 0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r129 = Head.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(104, 67).addBox(-0.5F, 0.4037F, -0.965F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.004F, -1.456F, -1.9258F, -1.2305F, 0.0F, 0.0F));

		PartDefinition cube_r130 = Head.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(103, 98).addBox(-0.5F, -0.5594F, -0.9253F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.004F, -1.606F, -1.152F, 2.8711F, 0.0F, 0.0F));

		PartDefinition cube_r131 = Head.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(94, 103).addBox(-0.5F, -0.9235F, -0.5713F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.004F, -1.606F, -1.152F, 0.9948F, 0.0F, 0.0F));

		PartDefinition cube_r132 = Head.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(82, 8).addBox(-0.5F, -0.375F, -0.75F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.004F, -1.2563F, -2.0357F, -0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r133 = Head.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(44, 79).addBox(-0.5F, -0.9275F, -0.5491F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.004F, -1.456F, -1.9258F, 0.2094F, 0.0F, 0.0F));

		PartDefinition Lowerjawbase = Head.addOrReplaceChild("Lowerjawbase", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 2.4669F, -0.2835F, 0.6545F, 0.0F, 0.0F));

		PartDefinition cube_r134 = Lowerjawbase.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(61, 82).mirror().addBox(0.3F, -1.0538F, -0.9587F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, 0.3229F, -0.0349F, 0.0F));

		PartDefinition cube_r135 = Lowerjawbase.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(37, 84).mirror().addBox(-0.6319F, 0.2218F, 2.2107F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(0, 105).mirror().addBox(-0.6319F, 0.2218F, 3.6107F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.004F, 1.6946F, -3.0149F, 0.2806F, -0.1565F, 0.0384F));

		PartDefinition cube_r136 = Lowerjawbase.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(68, 82).mirror().addBox(-0.6319F, -0.3327F, 0.948F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.004F, 1.6946F, -3.0149F, 0.0624F, -0.1565F, 0.0384F));

		PartDefinition cube_r137 = Lowerjawbase.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(83, 36).mirror().addBox(-0.3146F, -0.7301F, -0.3529F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.004F, 1.6946F, -3.0149F, -0.2467F, -0.4178F, 0.0208F));

		PartDefinition cube_r138 = Lowerjawbase.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(42, 104).mirror().addBox(0.3F, 1.1378F, -0.8667F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.209F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, -1.4268F, -0.0349F, 0.0F));

		PartDefinition cube_r139 = Lowerjawbase.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(47, 104).mirror().addBox(0.3F, 1.6598F, -0.9824F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, -1.3657F, -0.0349F, 0.0F));

		PartDefinition cube_r140 = Lowerjawbase.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(94, 106).mirror().addBox(0.3F, 0.3826F, -0.7814F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false)
				.texOffs(99, 106).mirror().addBox(0.3F, -0.1924F, -0.7814F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false), PartPose.offsetAndRotation(-1.8993F, 1.5108F, -3.4121F, -1.741F, -0.0349F, 0.0F));

		PartDefinition cube_r141 = Lowerjawbase.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(5, 107).mirror().addBox(0.3F, -0.3121F, 2.2316F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, -3.0587F, -0.0349F, 0.0F));

		PartDefinition cube_r142 = Lowerjawbase.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(96, 11).mirror().addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false), PartPose.offsetAndRotation(-0.9573F, 1.0691F, -5.1342F, -1.5446F, -0.1571F, 0.0F));

		PartDefinition cube_r143 = Lowerjawbase.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(5, 103).mirror().addBox(0.6714F, -0.1902F, 0.0167F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.205F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 0.4394F, -5.5385F, -1.5527F, -0.1569F, -0.0083F));

		PartDefinition cube_r144 = Lowerjawbase.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(89, 83).mirror().addBox(1.371F, -4.6563F, -0.5381F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.7894F, -9.9635F, -1.4214F, -0.1565F, -0.0138F));

		PartDefinition cube_r145 = Lowerjawbase.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(102, 49).mirror().addBox(-0.2047F, 3.9302F, -0.3794F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.205F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, -1.693F, -0.1571F, 0.0F));

		PartDefinition cube_r146 = Lowerjawbase.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(101, 94).mirror().addBox(0.3F, 2.1054F, -0.2702F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, -1.741F, -0.0349F, 0.0F));

		PartDefinition cube_r147 = Lowerjawbase.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(99, 103).mirror().addBox(0.3F, 0.5857F, -0.9486F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, -1.3701F, -0.0349F, 0.0F));

		PartDefinition cube_r148 = Lowerjawbase.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(95, 57).mirror().addBox(0.3F, -0.2443F, -1.193F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, -1.4661F, -0.0349F, 0.0F));

		PartDefinition cube_r149 = Lowerjawbase.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(99, 65).mirror().addBox(0.3F, -0.1802F, 0.1174F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, 1.6057F, -0.0349F, 0.0F));

		PartDefinition cube_r150 = Lowerjawbase.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(52, 104).mirror().addBox(0.3F, -0.9793F, -2.1739F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, -0.0175F, -0.0349F, 0.0F));

		PartDefinition cube_r151 = Lowerjawbase.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(44, 83).mirror().addBox(0.3F, -1.6085F, -2.6869F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, 0.0436F, -0.0349F, 0.0F));

		PartDefinition cube_r152 = Lowerjawbase.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(104, 61).mirror().addBox(0.3F, -1.5989F, -3.2666F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, 0.0393F, -0.0349F, 0.0F));

		PartDefinition cube_r153 = Lowerjawbase.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(75, 84).mirror().addBox(0.3F, -0.8284F, -4.3083F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, -0.048F, -0.0349F, 0.0F));

		PartDefinition cube_r154 = Lowerjawbase.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(96, 20).mirror().addBox(0.3F, 2.6122F, -1.9822F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, -1.4006F, -0.0349F, 0.0F));

		PartDefinition cube_r155 = Lowerjawbase.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(82, 84).mirror().addBox(-0.2047F, -2.0329F, -5.7282F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, 0.1789F, -0.1571F, 0.0F));

		PartDefinition cube_r156 = Lowerjawbase.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(69, 27).mirror().addBox(0.6714F, -0.3594F, -2.9827F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(62, 69).mirror().addBox(0.6714F, -0.1844F, -2.9827F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 0.4394F, -5.5385F, 0.149F, -0.1569F, -0.0083F));

		PartDefinition cube_r157 = Lowerjawbase.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(99, 69).mirror().addBox(0.9629F, -1.15F, -6.791F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 0.4394F, -5.5385F, 0.0699F, -0.0697F, -0.0037F));

		PartDefinition cube_r158 = Lowerjawbase.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(99, 73).mirror().addBox(0.9629F, -0.4294F, -6.0027F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(79, 99).mirror().addBox(0.9629F, -0.4294F, -5.2027F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(99, 82).mirror().addBox(0.9629F, -0.3294F, -4.4027F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 0.4394F, -5.5385F, -0.061F, -0.0697F, -0.0037F));

		PartDefinition cube_r159 = Lowerjawbase.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(93, 99).mirror().addBox(0.9629F, -0.7013F, -3.6232F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(98, 99).mirror().addBox(0.9629F, -0.7013F, -2.8232F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 0.4394F, -5.5385F, 0.0263F, -0.0697F, -0.0037F));

		PartDefinition cube_r160 = Lowerjawbase.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(107, 26).mirror().addBox(0.7458F, -0.4978F, -2.1565F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(107, 29).mirror().addBox(0.7458F, -0.5978F, -1.3565F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 0.4394F, -5.5385F, 0.0268F, -0.1569F, -0.0083F));

		PartDefinition cube_r161 = Lowerjawbase.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(14, 85).mirror().addBox(0.8885F, -0.2334F, -4.1029F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 0.4394F, -5.5385F, 0.0961F, -0.0697F, -0.0037F));

		PartDefinition cube_r162 = Lowerjawbase.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(71, 69).mirror().addBox(0.8885F, 0.2247F, -5.999F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 0.4394F, -5.5385F, -0.0435F, -0.0697F, -0.0037F));

		PartDefinition cube_r163 = Lowerjawbase.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(111, 19).mirror().addBox(0.8885F, 5.2275F, 0.5969F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 0.4394F, -5.5385F, -1.6841F, -0.0697F, -0.0037F));

		PartDefinition cube_r164 = Lowerjawbase.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(107, 32).mirror().addBox(0.8885F, -0.737F, -6.8287F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.195F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 0.4394F, -5.5385F, 0.1048F, -0.0697F, -0.0037F));

		PartDefinition cube_r165 = Lowerjawbase.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(35, 107).mirror().addBox(0.8885F, 3.7333F, -5.0388F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 0.4394F, -5.5385F, -0.6369F, -0.0697F, -0.0037F));

		PartDefinition cube_r166 = Lowerjawbase.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(39, 100).mirror().addBox(-0.5F, -1.8F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-0.1897F, 1.5063F, -11.5316F, -1.7714F, -0.0697F, -0.0037F));

		PartDefinition cube_r167 = Lowerjawbase.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(107, 35).mirror().addBox(1.2005F, -0.2326F, -0.6826F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.7894F, -9.9635F, 3.1069F, -0.0695F, -0.0061F));

		PartDefinition cube_r168 = Lowerjawbase.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(84, 102).mirror().addBox(1.2005F, 0.2651F, -0.2579F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.194F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.7894F, -9.9635F, 1.6103F, -0.0695F, -0.0061F));

		PartDefinition cube_r169 = Lowerjawbase.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(40, 107).mirror().addBox(0.175F, -0.9938F, -3.8345F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)).mirror(false)
				.texOffs(97, 109).mirror().addBox(0.175F, -0.9938F, -4.2095F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 0.9144F, -0.4135F, 0.0087F, -0.0349F, 0.0F));

		PartDefinition cube_r170 = Lowerjawbase.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(59, 103).mirror().addBox(0.175F, 2.3358F, -1.5421F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.304F)).mirror(false)
				.texOffs(104, 40).mirror().addBox(0.175F, 2.1858F, -1.5421F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 0.9144F, -0.4135F, -1.3875F, -0.0349F, 0.0F));

		PartDefinition cube_r171 = Lowerjawbase.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(104, 64).mirror().addBox(0.175F, -0.3752F, -3.0778F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.304F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 0.9144F, -0.4135F, -0.2531F, -0.0349F, 0.0F));

		PartDefinition cube_r172 = Lowerjawbase.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(104, 23).mirror().addBox(0.175F, -2.6163F, -1.2428F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 0.9144F, -0.4135F, 1.0559F, -0.0349F, 0.0F));

		PartDefinition cube_r173 = Lowerjawbase.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(70, 111).mirror().addBox(0.175F, -2.7498F, 0.2995F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 0.9144F, -0.4135F, 1.7977F, -0.0349F, 0.0F));

		PartDefinition cube_r174 = Lowerjawbase.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(45, 107).mirror().addBox(0.175F, -0.0244F, 2.1922F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 0.9144F, -0.4135F, -3.0456F, -0.0349F, 0.0F));

		PartDefinition cube_r175 = Lowerjawbase.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(111, 75).mirror().addBox(0.175F, 2.5839F, -0.4953F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 0.9144F, -0.4135F, -1.6406F, -0.0349F, 0.0F));

		PartDefinition cube_r176 = Lowerjawbase.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(107, 46).mirror().addBox(0.175F, -0.6598F, 3.221F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(92, 109).mirror().addBox(0.175F, -0.6598F, 2.821F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 0.9144F, -0.4135F, 3.0194F, -0.0349F, 0.0F));

		PartDefinition cube_r177 = Lowerjawbase.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(79, 103).mirror().addBox(0.3F, -1.685F, -1.5435F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, 0.1309F, -0.0349F, 0.0F));

		PartDefinition cube_r178 = Lowerjawbase.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(111, 82).mirror().addBox(0.3F, -1.4065F, 0.3411F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, 1.3526F, -0.0349F, 0.0F));

		PartDefinition cube_r179 = Lowerjawbase.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(107, 49).mirror().addBox(0.3F, 0.1707F, 1.6353F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, -3.0543F, -0.0349F, 0.0F));

		PartDefinition cube_r180 = Lowerjawbase.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(89, 103).mirror().addBox(0.3F, 0.8004F, -0.7939F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, 2.5307F, -0.0349F, 0.0F));

		PartDefinition cube_r181 = Lowerjawbase.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(40, 96).mirror().addBox(0.3F, -0.8306F, 0.4733F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, 1.6144F, -0.0349F, 0.0F));

		PartDefinition cube_r182 = Lowerjawbase.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(40, 96).addBox(-1.3F, -0.8306F, 0.4733F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, 1.6144F, 0.0349F, 0.0F));

		PartDefinition cube_r183 = Lowerjawbase.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(89, 103).addBox(-1.3F, 0.8004F, -0.7939F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, 2.5307F, 0.0349F, 0.0F));

		PartDefinition cube_r184 = Lowerjawbase.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(107, 49).addBox(-1.3F, 0.1707F, 1.6353F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, -3.0543F, 0.0349F, 0.0F));

		PartDefinition cube_r185 = Lowerjawbase.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(111, 82).addBox(-1.3F, -1.4065F, 0.3411F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, 1.3526F, 0.0349F, 0.0F));

		PartDefinition cube_r186 = Lowerjawbase.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(79, 103).addBox(-1.3F, -1.685F, -1.5435F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, 0.1309F, 0.0349F, 0.0F));

		PartDefinition cube_r187 = Lowerjawbase.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(92, 109).addBox(-1.175F, -0.6598F, 2.821F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(107, 46).addBox(-1.175F, -0.6598F, 3.221F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(2.004F, 0.9144F, -0.4135F, 3.0194F, 0.0349F, 0.0F));

		PartDefinition cube_r188 = Lowerjawbase.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(111, 75).addBox(-1.175F, 2.5839F, -0.4953F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)), PartPose.offsetAndRotation(2.004F, 0.9144F, -0.4135F, -1.6406F, 0.0349F, 0.0F));

		PartDefinition cube_r189 = Lowerjawbase.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(45, 107).addBox(-1.175F, -0.0244F, 2.1922F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)), PartPose.offsetAndRotation(2.004F, 0.9144F, -0.4135F, -3.0456F, 0.0349F, 0.0F));

		PartDefinition cube_r190 = Lowerjawbase.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(70, 111).addBox(-1.175F, -2.7498F, 0.2995F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)), PartPose.offsetAndRotation(2.004F, 0.9144F, -0.4135F, 1.7977F, 0.0349F, 0.0F));

		PartDefinition cube_r191 = Lowerjawbase.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(104, 23).addBox(-1.175F, -2.6163F, -1.2428F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)), PartPose.offsetAndRotation(2.004F, 0.9144F, -0.4135F, 1.0559F, 0.0349F, 0.0F));

		PartDefinition cube_r192 = Lowerjawbase.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(104, 64).addBox(-1.175F, -0.3752F, -3.0778F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.304F)), PartPose.offsetAndRotation(2.004F, 0.9144F, -0.4135F, -0.2531F, 0.0349F, 0.0F));

		PartDefinition cube_r193 = Lowerjawbase.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(104, 40).addBox(-1.175F, 2.1858F, -1.5421F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F))
				.texOffs(59, 103).addBox(-1.175F, 2.3358F, -1.5421F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.304F)), PartPose.offsetAndRotation(2.004F, 0.9144F, -0.4135F, -1.3875F, 0.0349F, 0.0F));

		PartDefinition cube_r194 = Lowerjawbase.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(97, 109).addBox(-1.175F, -0.9938F, -4.2095F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F))
				.texOffs(40, 107).addBox(-1.175F, -0.9938F, -3.8345F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)), PartPose.offsetAndRotation(2.004F, 0.9144F, -0.4135F, 0.0087F, 0.0349F, 0.0F));

		PartDefinition cube_r195 = Lowerjawbase.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(84, 102).addBox(-2.2005F, 0.2651F, -0.2579F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.194F)), PartPose.offsetAndRotation(2.004F, 1.7894F, -9.9635F, 1.6103F, 0.0695F, 0.0061F));

		PartDefinition cube_r196 = Lowerjawbase.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(107, 35).addBox(-2.2005F, -0.2326F, -0.6826F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(2.004F, 1.7894F, -9.9635F, 3.1069F, 0.0695F, 0.0061F));

		PartDefinition cube_r197 = Lowerjawbase.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(39, 100).addBox(-0.5F, -1.8F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.1897F, 1.5063F, -11.5316F, -1.7714F, 0.0697F, 0.0037F));

		PartDefinition cube_r198 = Lowerjawbase.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(35, 107).addBox(-1.8885F, 3.7333F, -5.0388F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(2.004F, 0.4394F, -5.5385F, -0.6369F, 0.0697F, 0.0037F));

		PartDefinition cube_r199 = Lowerjawbase.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(107, 32).addBox(-1.8885F, -0.737F, -6.8287F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.195F)), PartPose.offsetAndRotation(2.004F, 0.4394F, -5.5385F, 0.1048F, 0.0697F, 0.0037F));

		PartDefinition cube_r200 = Lowerjawbase.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(111, 19).addBox(-1.8885F, 5.2275F, 0.5969F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(2.004F, 0.4394F, -5.5385F, -1.6841F, 0.0697F, 0.0037F));

		PartDefinition cube_r201 = Lowerjawbase.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(71, 69).addBox(-1.8885F, 0.2247F, -5.999F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(2.004F, 0.4394F, -5.5385F, -0.0435F, 0.0697F, 0.0037F));

		PartDefinition cube_r202 = Lowerjawbase.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(14, 85).addBox(-1.8885F, -0.2334F, -4.1029F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(2.004F, 0.4394F, -5.5385F, 0.0961F, 0.0697F, 0.0037F));

		PartDefinition cube_r203 = Lowerjawbase.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(107, 29).addBox(-1.7458F, -0.5978F, -1.3565F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(107, 26).addBox(-1.7458F, -0.4978F, -2.1565F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(2.004F, 0.4394F, -5.5385F, 0.0268F, 0.1569F, 0.0083F));

		PartDefinition cube_r204 = Lowerjawbase.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(98, 99).addBox(-1.9629F, -0.7013F, -2.8232F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(93, 99).addBox(-1.9629F, -0.7013F, -3.6232F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(2.004F, 0.4394F, -5.5385F, 0.0263F, 0.0697F, 0.0037F));

		PartDefinition cube_r205 = Lowerjawbase.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(99, 82).addBox(-1.9629F, -0.3294F, -4.4027F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(79, 99).addBox(-1.9629F, -0.4294F, -5.2027F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(99, 73).addBox(-1.9629F, -0.4294F, -6.0027F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(2.004F, 0.4394F, -5.5385F, -0.061F, 0.0697F, 0.0037F));

		PartDefinition cube_r206 = Lowerjawbase.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(99, 69).addBox(-1.9629F, -1.15F, -6.791F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(2.004F, 0.4394F, -5.5385F, 0.0699F, 0.0697F, 0.0037F));

		PartDefinition cube_r207 = Lowerjawbase.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(62, 69).addBox(-1.6714F, -0.1844F, -2.9827F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.197F))
				.texOffs(69, 27).addBox(-1.6714F, -0.3594F, -2.9827F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(2.004F, 0.4394F, -5.5385F, 0.149F, 0.1569F, 0.0083F));

		PartDefinition cube_r208 = Lowerjawbase.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(82, 84).addBox(-0.7953F, -2.0329F, -5.7282F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, 0.1789F, 0.1571F, 0.0F));

		PartDefinition cube_r209 = Lowerjawbase.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(96, 20).addBox(-1.3F, 2.6122F, -1.9822F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, -1.4006F, 0.0349F, 0.0F));

		PartDefinition cube_r210 = Lowerjawbase.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(75, 84).addBox(-1.3F, -0.8284F, -4.3083F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, -0.048F, 0.0349F, 0.0F));

		PartDefinition cube_r211 = Lowerjawbase.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(104, 61).addBox(-1.3F, -1.5989F, -3.2666F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, 0.0393F, 0.0349F, 0.0F));

		PartDefinition cube_r212 = Lowerjawbase.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(44, 83).addBox(-1.3F, -1.6085F, -2.6869F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, 0.0436F, 0.0349F, 0.0F));

		PartDefinition cube_r213 = Lowerjawbase.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(52, 104).addBox(-1.3F, -0.9793F, -2.1739F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, -0.0175F, 0.0349F, 0.0F));

		PartDefinition cube_r214 = Lowerjawbase.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(99, 65).addBox(-1.3F, -0.1802F, 0.1174F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, 1.6057F, 0.0349F, 0.0F));

		PartDefinition cube_r215 = Lowerjawbase.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(95, 57).addBox(-1.3F, -0.2443F, -1.193F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, -1.4661F, 0.0349F, 0.0F));

		PartDefinition cube_r216 = Lowerjawbase.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(99, 103).addBox(-1.3F, 0.5857F, -0.9486F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, -1.3701F, 0.0349F, 0.0F));

		PartDefinition cube_r217 = Lowerjawbase.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(101, 94).addBox(-1.3F, 2.1054F, -0.2702F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, -1.741F, 0.0349F, 0.0F));

		PartDefinition cube_r218 = Lowerjawbase.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(102, 49).addBox(-0.7953F, 3.9302F, -0.3794F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.205F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, -1.693F, 0.1571F, 0.0F));

		PartDefinition cube_r219 = Lowerjawbase.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(89, 83).addBox(-2.371F, -4.6563F, -0.5381F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(2.004F, 1.7894F, -9.9635F, -1.4214F, 0.1565F, 0.0138F));

		PartDefinition cube_r220 = Lowerjawbase.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(5, 103).addBox(-1.6714F, -0.1902F, 0.0167F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.205F)), PartPose.offsetAndRotation(2.004F, 0.4394F, -5.5385F, -1.5527F, 0.1569F, 0.0083F));

		PartDefinition cube_r221 = Lowerjawbase.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(96, 11).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(0.9573F, 1.0691F, -5.1342F, -1.5446F, 0.1571F, 0.0F));

		PartDefinition cube_r222 = Lowerjawbase.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(5, 107).addBox(-1.3F, -0.3121F, 2.2316F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, -3.0587F, 0.0349F, 0.0F));

		PartDefinition cube_r223 = Lowerjawbase.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(99, 106).addBox(-1.3F, -0.1924F, -0.7814F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F))
				.texOffs(94, 106).addBox(-1.3F, 0.3826F, -0.7814F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(1.8993F, 1.5108F, -3.4121F, -1.741F, 0.0349F, 0.0F));

		PartDefinition cube_r224 = Lowerjawbase.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(47, 104).addBox(-1.3F, 1.6598F, -0.9824F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, -1.3657F, 0.0349F, 0.0F));

		PartDefinition cube_r225 = Lowerjawbase.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(42, 104).addBox(-1.3F, 1.1378F, -0.8667F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.209F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, -1.4268F, 0.0349F, 0.0F));

		PartDefinition cube_r226 = Lowerjawbase.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(83, 36).addBox(-0.6854F, -0.7301F, -0.3529F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.004F, 1.6946F, -3.0149F, -0.2467F, 0.4178F, -0.0208F));

		PartDefinition cube_r227 = Lowerjawbase.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(68, 82).addBox(-0.3681F, -0.3327F, 0.948F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.004F, 1.6946F, -3.0149F, 0.0624F, 0.1565F, -0.0384F));

		PartDefinition cube_r228 = Lowerjawbase.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(0, 105).addBox(-0.3681F, 0.2218F, 3.6107F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(37, 84).addBox(-0.3681F, 0.2218F, 2.2107F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.004F, 1.6946F, -3.0149F, 0.2806F, 0.1565F, -0.0384F));

		PartDefinition cube_r229 = Lowerjawbase.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(61, 82).addBox(-1.3F, -1.0538F, -0.9587F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, 0.3229F, 0.0349F, 0.0F));

		PartDefinition leftFace = Head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offset(-0.3F, 0.1911F, -2.2983F));

		PartDefinition cube_r230 = leftFace.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(0, 72).addBox(-1.1222F, -1.6957F, 1.6194F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, 0.3231F, 0.0402F, 0.0188F));

		PartDefinition cube_r231 = leftFace.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(54, 100).addBox(-1.0926F, -3.8736F, -0.5089F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, -1.5193F, 0.0998F, -0.0253F));

		PartDefinition cube_r232 = leftFace.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(67, 108).addBox(-1.0926F, -0.674F, 0.9092F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, -0.0357F, 0.0998F, -0.0253F));

		PartDefinition cube_r233 = leftFace.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(16, 80).addBox(-1.0909F, -1.4891F, 2.8681F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, 0.0522F, 0.1003F, -0.0107F));

		PartDefinition cube_r234 = leftFace.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(62, 108).addBox(-0.9847F, -0.917F, 0.4378F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, 1.0398F, 0.058F, 0.0512F));

		PartDefinition cube_r235 = leftFace.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(87, 25).addBox(-0.9764F, -1.0604F, -0.4417F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, 0.0798F, 0.0642F, 0.0444F));

		PartDefinition cube_r236 = leftFace.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(21, 88).addBox(-0.8884F, -0.7084F, -1.4499F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, -1.5877F, 0.0791F, 0.0063F));

		PartDefinition cube_r237 = leftFace.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(30, 108).addBox(-0.8884F, -0.6183F, -0.498F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, -1.3259F, 0.0791F, 0.0063F));

		PartDefinition cube_r238 = leftFace.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(86, 79).addBox(-1.0538F, -1.4306F, -1.5855F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, -1.5537F, 0.0775F, -0.0158F));

		PartDefinition cube_r239 = leftFace.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(49, 100).addBox(-1.0597F, -1.6726F, 1.0758F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, 0.3495F, 0.0779F, 0.0091F));

		PartDefinition cube_r240 = leftFace.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(65, 49).addBox(-1.0547F, -1.7443F, 1.418F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, 0.3145F, 0.0782F, 0.0067F));

		PartDefinition cube_r241 = leftFace.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(76, 54).addBox(-8.2519F, -1.7133F, 3.1301F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, 0.6733F, 1.0361F, 0.4879F));

		PartDefinition cube_r242 = leftFace.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(65, 86).addBox(-3.9225F, -1.7133F, 5.6956F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, 0.389F, 0.5776F, 0.1066F));

		PartDefinition cube_r243 = leftFace.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(58, 86).addBox(-1.3015F, -1.5735F, 5.8553F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, 0.3313F, 0.1482F, -0.0073F));

		PartDefinition cube_r244 = leftFace.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(56, 32).addBox(-1.3015F, -1.9341F, 4.1321F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, 0.2702F, 0.1482F, -0.0073F));

		PartDefinition cube_r245 = leftFace.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(0, 111).addBox(-0.8157F, -2.7953F, 0.7465F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.253F))
				.texOffs(102, 110).addBox(-0.8157F, -3.1953F, 0.7465F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, -0.7207F, 0.0914F, 0.0036F));

		PartDefinition cube_r246 = leftFace.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(15, 111).addBox(-0.5F, -0.25F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F))
				.texOffs(111, 6).addBox(-0.5F, -0.75F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(0.8884F, 0.8602F, -6.5326F, -0.3339F, 0.1321F, -0.0459F));

		PartDefinition cube_r247 = leftFace.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(15, 108).addBox(-0.8235F, -0.2137F, -2.3315F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.208F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, -2.2948F, 0.0763F, -0.0044F));

		PartDefinition cube_r248 = leftFace.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(108, 13).addBox(-0.8235F, -1.7106F, -1.0525F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, -0.8985F, 0.0763F, -0.0044F));

		PartDefinition cube_r249 = leftFace.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(108, 10).addBox(-0.8235F, -1.7426F, -0.8658F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.208F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, -0.6978F, 0.0763F, -0.0044F));

		PartDefinition cube_r250 = leftFace.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(108, 0).addBox(-0.8235F, -2.162F, -1.184F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, -0.916F, 0.0763F, -0.0044F));

		PartDefinition cube_r251 = leftFace.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(106, 20).addBox(-1.4966F, 0.3194F, -6.5912F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, -2.9934F, 0.1917F, -0.012F));

		PartDefinition cube_r252 = leftFace.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(89, 106).addBox(-1.3152F, 4.9725F, 0.9435F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, 1.5012F, 0.1612F, -0.0119F));

		PartDefinition cube_r253 = leftFace.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(106, 17).addBox(-1.3152F, 4.7007F, -1.876F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, 2.0684F, 0.1612F, -0.0119F));

		PartDefinition cube_r254 = leftFace.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(87, 109).addBox(-1.4966F, 1.4827F, -6.1415F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, 2.9669F, 0.1917F, -0.012F));

		PartDefinition cube_r255 = leftFace.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(106, 93).addBox(-1.4966F, 6.0893F, -1.6236F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, 1.8935F, 0.1917F, -0.012F));

		PartDefinition cube_r256 = leftFace.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(82, 109).addBox(-1.4966F, 6.2141F, 0.8936F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, 1.5445F, 0.1917F, -0.012F));

		PartDefinition cube_r257 = leftFace.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(106, 90).addBox(-1.4966F, -1.9097F, 6.3979F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, 0.1046F, 0.1917F, -0.012F));

		PartDefinition cube_r258 = leftFace.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(104, 101).addBox(-1.4966F, -7.026F, 2.0051F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, -0.8117F, 0.1917F, -0.012F));

		PartDefinition cube_r259 = leftFace.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(105, 57).addBox(-1.4966F, -7.2649F, -0.832F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, -1.2044F, 0.1917F, -0.012F));

		PartDefinition cube_r260 = leftFace.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(57, 106).addBox(-1.3152F, -1.8393F, -6.3122F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, -2.5131F, 0.1612F, -0.0119F));

		PartDefinition cube_r261 = leftFace.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(111, 3).addBox(-1.3152F, 2.5299F, -5.0576F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, 2.8975F, 0.1612F, -0.0119F));

		PartDefinition cube_r262 = leftFace.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(45, 110).addBox(-0.9975F, 0.4879F, 5.2454F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(110, 41).addBox(-0.9975F, 0.6879F, 4.4454F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.379F, 2.9674F, -10.2682F, 0.2189F, 0.2093F, 0.0074F));

		PartDefinition cube_r263 = leftFace.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(74, 97).addBox(-0.391F, -0.1966F, 3.7293F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(69, 97).addBox(-0.391F, -0.5966F, 2.9293F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(64, 97).addBox(-0.391F, -0.4966F, 2.1292F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(97, 53).addBox(-0.391F, -0.5966F, 1.3293F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(97, 49).addBox(-0.391F, -1.2466F, 0.5293F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(97, 37).addBox(-0.391F, -1.2466F, -0.2707F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.379F, 2.9674F, -10.2682F, 0.2183F, 0.0698F, 0.0024F));

		PartDefinition cube_r264 = leftFace.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(110, 55).addBox(-0.675F, -1.4F, 0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F))
				.texOffs(54, 77).addBox(-0.675F, -0.6F, -0.05F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0838F, 0.2514F, -4.366F, 0.0448F, 0.218F, 0.009F));

		PartDefinition cube_r265 = leftFace.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(79, 79).addBox(-1.4083F, -1.1265F, 4.6621F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.868F, 2.608F, -10.2954F, 0.1304F, 0.1661F, 0.0005F));

		PartDefinition cube_r266 = leftFace.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(64, 101).addBox(-0.5F, -1.85F, -0.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(1.484F, -1.37F, 0.0445F, -3.0456F, 0.0F, 0.0F));

		PartDefinition cube_r267 = leftFace.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(32, 101).addBox(-0.5F, -1.85F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.484F, -1.7147F, -0.5647F, 2.6267F, 0.0F, 0.0F));

		PartDefinition cube_r268 = leftFace.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(79, 88).addBox(-0.5F, 0.15F, -1.85F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F))
				.texOffs(72, 88).addBox(-0.5F, -0.15F, -1.85F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.484F, -1.6624F, -1.5634F, 1.6232F, 0.0F, 0.0F));

		PartDefinition cube_r269 = leftFace.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(101, 19).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(1.484F, -1.361F, -2.1952F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r270 = leftFace.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(88, 57).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.484F, -0.9545F, -2.765F, -0.9512F, 0.0F, 0.0F));

		PartDefinition cube_r271 = leftFace.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(88, 48).addBox(-0.5F, -0.85F, -1.85F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(1.484F, 0.7376F, -2.6021F, -1.4748F, 0.0F, 0.0F));

		PartDefinition cube_r272 = leftFace.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(88, 44).addBox(-0.5F, -0.15F, -1.85F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.484F, 1.2699F, -2.1475F, -2.4347F, 0.0F, 0.0F));

		PartDefinition cube_r273 = leftFace.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(45, 96).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.484F, 1.4154F, -1.4628F, 2.9322F, 0.0F, 0.0F));

		PartDefinition cube_r274 = leftFace.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(82, 21).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(1.484F, 1.1991F, -0.7971F, 1.885F, 0.0F, 0.0F));

		PartDefinition cube_r275 = leftFace.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(104, 81).addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.484F, 0.8491F, -0.1908F, 0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r276 = leftFace.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(104, 73).addBox(-0.5F, -0.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(1.484F, 0.2757F, 0.2107F, -0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r277 = leftFace.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(0, 108).addBox(-0.4875F, -1.1F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(104, 107).addBox(-0.8125F, -1.1F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.3F)), PartPose.offsetAndRotation(1.3615F, -0.1701F, -1.8538F, -1.405F, 0.0F, 0.0F));

		PartDefinition cube_r278 = leftFace.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(96, 3).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(1.524F, -0.2482F, 1.3594F, -0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r279 = leftFace.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(37, 104).addBox(-0.5F, -0.775F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(1.524F, -0.1227F, 0.5202F, -0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r280 = leftFace.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(15, 105).addBox(-0.5F, -0.8F, -1.375F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(104, 70).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.524F, 1.0416F, 0.2299F, -1.8151F, 0.0F, 0.0F));

		PartDefinition cube_r281 = leftFace.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(109, 79).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.524F, -0.7412F, 1.3535F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r282 = leftFace.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(77, 109).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(1.524F, -0.2408F, 1.6847F, 0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r283 = leftFace.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(37, 88).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.524F, 1.3117F, 1.2976F, 1.3265F, 0.0F, 0.0F));

		PartDefinition cube_r284 = leftFace.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(103, 14).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(1.524F, 1.5809F, 0.493F, 2.6791F, 0.0F, 0.0F));

		PartDefinition cube_r285 = leftFace.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(47, 40).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.524F, 1.0416F, 0.2299F, -2.6878F, 0.0F, 0.0F));

		PartDefinition cube_r286 = leftFace.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(59, 95).addBox(-0.5F, -1.2791F, -0.7251F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(1.504F, 1.6823F, 1.3205F, 1.5272F, 0.0F, 0.0F));

		PartDefinition cube_r287 = leftFace.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(102, 53).addBox(-0.5F, -1.0598F, -0.2187F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.209F)), PartPose.offsetAndRotation(1.504F, 1.6823F, 1.3205F, 0.2531F, 0.0F, 0.0F));

		PartDefinition cube_r288 = leftFace.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(44, 100).addBox(-0.25F, -0.8F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.254F, -0.7206F, 2.0969F, 0.8552F, 0.0F, 0.0F));

		PartDefinition cube_r289 = leftFace.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(93, 79).addBox(-1.6F, -0.05F, -0.1F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(91, 17).addBox(-1.6F, -0.65F, -0.1F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.1384F, -1.1938F, 2.1575F, -2.9748F, -0.5329F, -0.867F));

		PartDefinition cube_r290 = leftFace.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(100, 43).addBox(-0.25F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.254F, -0.7206F, 2.0969F, 0.7243F, 0.0F, 0.0F));

		PartDefinition rightFace = Head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offset(0.3F, 0.1911F, -2.2983F));

		PartDefinition cube_r291 = rightFace.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(0, 72).mirror().addBox(0.1222F, -1.6957F, 1.6194F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, 0.3231F, -0.0402F, -0.0188F));

		PartDefinition cube_r292 = rightFace.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(54, 100).mirror().addBox(0.0926F, -3.8736F, -0.5089F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, -1.5193F, -0.0998F, 0.0253F));

		PartDefinition cube_r293 = rightFace.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(67, 108).mirror().addBox(0.0926F, -0.674F, 0.9092F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, -0.0357F, -0.0998F, 0.0253F));

		PartDefinition cube_r294 = rightFace.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(16, 80).mirror().addBox(0.0909F, -1.4891F, 2.8681F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, 0.0522F, -0.1003F, 0.0107F));

		PartDefinition cube_r295 = rightFace.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(62, 108).mirror().addBox(-0.0154F, -0.917F, 0.4378F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, 1.0398F, -0.058F, -0.0512F));

		PartDefinition cube_r296 = rightFace.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(87, 25).mirror().addBox(-0.0236F, -1.0604F, -0.4417F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, 0.0798F, -0.0642F, -0.0444F));

		PartDefinition cube_r297 = rightFace.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(21, 88).mirror().addBox(-0.1116F, -0.7084F, -1.4499F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.154F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, -1.5877F, -0.0791F, -0.0063F));

		PartDefinition cube_r298 = rightFace.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(30, 108).mirror().addBox(-0.1116F, -0.6183F, -0.498F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.154F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, -1.3259F, -0.0791F, -0.0063F));

		PartDefinition cube_r299 = rightFace.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(86, 79).mirror().addBox(0.0538F, -1.4306F, -1.5855F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, -1.5537F, -0.0775F, 0.0158F));

		PartDefinition cube_r300 = rightFace.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(49, 100).mirror().addBox(0.0597F, -1.6726F, 1.0758F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, 0.3495F, -0.0779F, -0.0091F));

		PartDefinition cube_r301 = rightFace.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(65, 49).mirror().addBox(0.0547F, -1.7443F, 1.418F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, 0.3145F, -0.0782F, -0.0067F));

		PartDefinition cube_r302 = rightFace.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(76, 54).mirror().addBox(6.2519F, -1.7133F, 3.1301F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, 0.6733F, -1.0361F, -0.4879F));

		PartDefinition cube_r303 = rightFace.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(65, 86).mirror().addBox(2.9225F, -1.7133F, 5.6956F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, 0.389F, -0.5776F, -0.1066F));

		PartDefinition cube_r304 = rightFace.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(58, 86).mirror().addBox(0.3015F, -1.5735F, 5.8553F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, 0.3313F, -0.1482F, 0.0073F));

		PartDefinition cube_r305 = rightFace.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(56, 32).mirror().addBox(0.3015F, -1.9341F, 4.1321F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, 0.2702F, -0.1482F, 0.0073F));

		PartDefinition cube_r306 = rightFace.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(0, 111).mirror().addBox(-0.1843F, -2.7953F, 0.7465F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.253F)).mirror(false)
				.texOffs(102, 110).mirror().addBox(-0.1843F, -3.1953F, 0.7465F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, -0.7207F, -0.0914F, -0.0036F));

		PartDefinition cube_r307 = rightFace.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(15, 111).mirror().addBox(-0.5F, -0.25F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F)).mirror(false)
				.texOffs(111, 6).mirror().addBox(-0.5F, -0.75F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F)).mirror(false), PartPose.offsetAndRotation(-0.8884F, 0.8602F, -6.5326F, -0.3339F, -0.1321F, 0.0459F));

		PartDefinition cube_r308 = rightFace.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(15, 108).mirror().addBox(-0.1765F, -0.2137F, -2.3315F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.208F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, -2.2948F, -0.0763F, 0.0044F));

		PartDefinition cube_r309 = rightFace.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(108, 13).mirror().addBox(-0.1765F, -1.7106F, -1.0525F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, -0.8985F, -0.0763F, 0.0044F));

		PartDefinition cube_r310 = rightFace.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(108, 10).mirror().addBox(-0.1765F, -1.7426F, -0.8658F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.208F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, -0.6978F, -0.0763F, 0.0044F));

		PartDefinition cube_r311 = rightFace.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(108, 0).mirror().addBox(-0.1765F, -2.162F, -1.184F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, -0.916F, -0.0763F, 0.0044F));

		PartDefinition cube_r312 = rightFace.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(106, 20).mirror().addBox(0.4965F, 0.3194F, -6.5912F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, -2.9934F, -0.1917F, 0.012F));

		PartDefinition cube_r313 = rightFace.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(89, 106).mirror().addBox(0.3152F, 4.9725F, 0.9435F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, 1.5012F, -0.1612F, 0.0119F));

		PartDefinition cube_r314 = rightFace.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(106, 17).mirror().addBox(0.3152F, 4.7007F, -1.876F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.01F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, 2.0684F, -0.1612F, 0.0119F));

		PartDefinition cube_r315 = rightFace.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(87, 109).mirror().addBox(0.4965F, 1.4827F, -6.1415F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, 2.9669F, -0.1917F, 0.012F));

		PartDefinition cube_r316 = rightFace.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(106, 93).mirror().addBox(0.4965F, 6.0893F, -1.6236F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, 1.8935F, -0.1917F, 0.012F));

		PartDefinition cube_r317 = rightFace.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(82, 109).mirror().addBox(0.4965F, 6.2141F, 0.8936F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.01F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, 1.5445F, -0.1917F, 0.012F));

		PartDefinition cube_r318 = rightFace.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(106, 90).mirror().addBox(0.4965F, -1.9097F, 6.3979F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, 0.1046F, -0.1917F, 0.012F));

		PartDefinition cube_r319 = rightFace.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(104, 101).mirror().addBox(0.4965F, -7.026F, 2.0051F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.01F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, -0.8117F, -0.1917F, 0.012F));

		PartDefinition cube_r320 = rightFace.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(105, 57).mirror().addBox(0.4965F, -7.2649F, -0.832F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, -1.2044F, -0.1917F, 0.012F));

		PartDefinition cube_r321 = rightFace.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(57, 106).mirror().addBox(0.3152F, -1.8393F, -6.3122F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, -2.5131F, -0.1612F, 0.0119F));

		PartDefinition cube_r322 = rightFace.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(111, 3).mirror().addBox(0.3152F, 2.5299F, -5.0576F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, 2.8975F, -0.1612F, 0.0119F));

		PartDefinition cube_r323 = rightFace.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(45, 110).mirror().addBox(-0.0025F, 0.4879F, 5.2454F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(110, 41).mirror().addBox(-0.0025F, 0.6879F, 4.4454F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.379F, 2.9674F, -10.2682F, 0.2189F, -0.2093F, -0.0074F));

		PartDefinition cube_r324 = rightFace.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(74, 97).mirror().addBox(-0.609F, -0.1966F, 3.7293F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(69, 97).mirror().addBox(-0.609F, -0.5966F, 2.9293F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(64, 97).mirror().addBox(-0.609F, -0.4966F, 2.1292F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(97, 53).mirror().addBox(-0.609F, -0.5966F, 1.3293F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(97, 49).mirror().addBox(-0.609F, -1.2466F, 0.5293F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(97, 37).mirror().addBox(-0.609F, -1.2466F, -0.2707F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.379F, 2.9674F, -10.2682F, 0.2183F, -0.0698F, -0.0024F));

		PartDefinition cube_r325 = rightFace.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(110, 55).mirror().addBox(-0.325F, -1.4F, 0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false)
				.texOffs(54, 77).mirror().addBox(-0.325F, -0.6F, -0.05F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0838F, 0.2514F, -4.366F, 0.0448F, -0.218F, -0.009F));

		PartDefinition cube_r326 = rightFace.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(79, 79).mirror().addBox(0.4083F, -1.1265F, 4.6621F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.868F, 2.608F, -10.2954F, 0.1304F, -0.1661F, -0.0005F));

		PartDefinition cube_r327 = rightFace.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(64, 101).mirror().addBox(-0.5F, -1.85F, -0.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-1.484F, -1.37F, 0.0445F, -3.0456F, 0.0F, 0.0F));

		PartDefinition cube_r328 = rightFace.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(32, 101).mirror().addBox(-0.5F, -1.85F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.484F, -1.7147F, -0.5647F, 2.6267F, 0.0F, 0.0F));

		PartDefinition cube_r329 = rightFace.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(79, 88).mirror().addBox(-0.5F, 0.15F, -1.85F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false)
				.texOffs(72, 88).mirror().addBox(-0.5F, -0.15F, -1.85F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.484F, -1.6624F, -1.5634F, 1.6232F, 0.0F, 0.0F));

		PartDefinition cube_r330 = rightFace.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(101, 19).mirror().addBox(-0.5F, -0.15F, -0.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-1.484F, -1.361F, -2.1952F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r331 = rightFace.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(88, 57).mirror().addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.484F, -0.9545F, -2.765F, -0.9512F, 0.0F, 0.0F));

		PartDefinition cube_r332 = rightFace.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(88, 48).mirror().addBox(-0.5F, -0.85F, -1.85F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-1.484F, 0.7376F, -2.6021F, -1.4748F, 0.0F, 0.0F));

		PartDefinition cube_r333 = rightFace.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(88, 44).mirror().addBox(-0.5F, -0.15F, -1.85F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.484F, 1.2699F, -2.1475F, -2.4347F, 0.0F, 0.0F));

		PartDefinition cube_r334 = rightFace.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(45, 96).mirror().addBox(-0.5F, -0.15F, -0.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.484F, 1.4154F, -1.4628F, 2.9322F, 0.0F, 0.0F));

		PartDefinition cube_r335 = rightFace.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(82, 21).mirror().addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.153F)).mirror(false), PartPose.offsetAndRotation(-1.484F, 1.1991F, -0.7971F, 1.885F, 0.0F, 0.0F));

		PartDefinition cube_r336 = rightFace.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(104, 81).mirror().addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.484F, 0.8491F, -0.1908F, 0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r337 = rightFace.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(104, 73).mirror().addBox(-0.5F, -0.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)).mirror(false), PartPose.offsetAndRotation(-1.484F, 0.2757F, 0.2107F, -0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r338 = rightFace.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(0, 108).mirror().addBox(-0.5125F, -1.1F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(104, 107).mirror().addBox(-0.1875F, -1.1F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.3F)).mirror(false), PartPose.offsetAndRotation(-1.3615F, -0.1701F, -1.8538F, -1.405F, 0.0F, 0.0F));

		PartDefinition cube_r339 = rightFace.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(96, 3).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-1.524F, -0.2482F, 1.3594F, -0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r340 = rightFace.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(37, 104).mirror().addBox(-0.5F, -0.775F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-1.524F, -0.1227F, 0.5202F, -0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r341 = rightFace.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(15, 105).mirror().addBox(-0.5F, -0.8F, -1.375F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(104, 70).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.524F, 1.0416F, 0.2299F, -1.8151F, 0.0F, 0.0F));

		PartDefinition cube_r342 = rightFace.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(109, 79).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.524F, -0.7412F, 1.3535F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r343 = rightFace.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(77, 109).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-1.524F, -0.2408F, 1.6847F, 0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r344 = rightFace.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(37, 88).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.524F, 1.3117F, 1.2976F, 1.3265F, 0.0F, 0.0F));

		PartDefinition cube_r345 = rightFace.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(103, 14).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-1.524F, 1.5809F, 0.493F, 2.6791F, 0.0F, 0.0F));

		PartDefinition cube_r346 = rightFace.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(47, 40).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.524F, 1.0416F, 0.2299F, -2.6878F, 0.0F, 0.0F));

		PartDefinition cube_r347 = rightFace.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(59, 95).mirror().addBox(-0.5F, -1.2791F, -0.7251F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-1.504F, 1.6823F, 1.3205F, 1.5272F, 0.0F, 0.0F));

		PartDefinition cube_r348 = rightFace.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(102, 53).mirror().addBox(-0.5F, -1.0598F, -0.2187F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.209F)).mirror(false), PartPose.offsetAndRotation(-1.504F, 1.6823F, 1.3205F, 0.2531F, 0.0F, 0.0F));

		PartDefinition cube_r349 = rightFace.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(44, 100).mirror().addBox(-0.75F, -0.8F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.254F, -0.7206F, 2.0969F, 0.8552F, 0.0F, 0.0F));

		PartDefinition cube_r350 = rightFace.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(93, 79).mirror().addBox(-0.4F, -0.05F, -0.1F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(91, 17).mirror().addBox(-0.4F, -0.65F, -0.1F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.1384F, -1.1938F, 2.1575F, -2.9748F, 0.5329F, 0.867F));

		PartDefinition cube_r351 = rightFace.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(100, 43).mirror().addBox(-0.75F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.254F, -0.7206F, 2.0969F, 0.7243F, 0.0F, 0.0F));

		PartDefinition Rightupperarm = Bodyfront.addOrReplaceChild("Rightupperarm", CubeListBuilder.create().texOffs(100, 57).addBox(-0.5F, -0.3353F, -0.4912F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(3.3229F, 3.4517F, -5.373F, -0.0503F, 0.0708F, -0.9465F));

		PartDefinition cube_r352 = Rightupperarm.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(94, 82).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.2552F, 2.3959F, 0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r353 = Rightupperarm.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(49, 91).addBox(-0.5F, -1.45F, -1.35F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, 3.3472F, 2.5472F, 0.6283F, 0.0F, 0.0F));

		PartDefinition cube_r354 = Rightupperarm.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(44, 91).addBox(-0.5F, -2.4F, -0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 1.9654F, 0.3741F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r355 = Rightupperarm.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(91, 12).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 1.9654F, 0.3741F, 0.2793F, 0.0F, 0.0F));

		PartDefinition cube_r356 = Rightupperarm.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(20, 109).addBox(-0.5F, 0.0F, 0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, -1.2416F, -0.0686F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r357 = Rightupperarm.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(10, 109).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3353F, -0.4912F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r358 = Rightupperarm.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(108, 96).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, 2.6044F, -0.1492F, -2.0508F, 0.0F, 0.0F));

		PartDefinition cube_r359 = Rightupperarm.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(72, 108).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.6647F, -0.4912F, -1.2217F, 0.0F, 0.0F));

		PartDefinition Rightlowerarm = Rightupperarm.addOrReplaceChild("Rightlowerarm", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4604F, 7.2923F, 3.6511F, -1.4839F, 0.1175F, 0.1384F));

		PartDefinition cube_r360 = Rightlowerarm.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(98, 15).addBox(-0.5F, -0.575F, -0.525F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5F, 5.9079F, 0.4299F, 3.1416F, 0.0F, 3.1416F));

		PartDefinition cube_r361 = Rightlowerarm.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(49, 75).addBox(-0.5F, -1.5F, -0.6F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.5F, 1.3F, 0.0F, 3.0543F, 0.0F, 3.1416F));

		PartDefinition cube_r362 = Rightlowerarm.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(91, 3).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 4.3833F, 1.8398F, -3.098F, 0.0F, 3.1416F));

		PartDefinition cube_r363 = Rightlowerarm.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(94, 24).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.5F, 1.3947F, 1.5783F, 3.0543F, 0.0F, 3.1416F));

		PartDefinition cube_r364 = Rightlowerarm.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(10, 98).addBox(-0.5F, -1.5F, -1.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.3F, 0.0F, 2.8798F, 0.0F, 3.1416F));

		PartDefinition Righthand = Rightlowerarm.addOrReplaceChild("Righthand", CubeListBuilder.create(), PartPose.offsetAndRotation(0.6338F, 7.304F, 1.2088F, 1.2977F, 0.0393F, 0.2329F));

		PartDefinition cube_r365 = Righthand.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(43, 67).addBox(-1.0F, 0.0F, -0.5F, 2.0F, 6.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.9F, 0.0399F, -0.5221F, -0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r366 = Righthand.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(36, 51).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4F, 0.1F, -0.1F, -0.0436F, 0.0F, 0.0F));

		PartDefinition Leftupperarm = Bodyfront.addOrReplaceChild("Leftupperarm", CubeListBuilder.create().texOffs(69, 101).addBox(-0.5F, -0.3353F, -0.4912F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-3.3029F, 3.4517F, -5.373F, 0.0903F, 0.0691F, 1.0622F));

		PartDefinition cube_r367 = Leftupperarm.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(95, 44).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.2552F, 2.3959F, 0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r368 = Leftupperarm.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(78, 92).addBox(-0.5F, -1.45F, -1.35F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, 3.3472F, 2.5472F, 0.6283F, 0.0F, 0.0F));

		PartDefinition cube_r369 = Leftupperarm.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(73, 92).addBox(-0.5F, -2.4F, -0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 1.9654F, 0.3741F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r370 = Leftupperarm.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(68, 92).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 1.9654F, 0.3741F, 0.2793F, 0.0F, 0.0F));

		PartDefinition cube_r371 = Leftupperarm.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(109, 108).addBox(-0.5F, 0.0F, 0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, -1.2416F, -0.0686F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r372 = Leftupperarm.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(109, 105).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3353F, -0.4912F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r373 = Leftupperarm.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(109, 102).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, 2.6044F, -0.1492F, -2.0508F, 0.0F, 0.0F));

		PartDefinition cube_r374 = Leftupperarm.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(109, 99).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.6647F, -0.4912F, -1.2217F, 0.0F, 0.0F));

		PartDefinition Leftlowerarm = Leftupperarm.addOrReplaceChild("Leftlowerarm", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4604F, 7.2923F, 3.6511F, -1.3966F, -0.1175F, -0.1384F));

		PartDefinition cube_r375 = Leftlowerarm.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(88, 98).addBox(-0.5F, -0.575F, -0.525F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.5F, 5.9079F, 0.4299F, 3.1416F, 0.0F, -3.1416F));

		PartDefinition cube_r376 = Leftlowerarm.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(27, 76).addBox(-0.5F, -1.5F, -0.6F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-0.5F, 1.3F, 0.0F, 3.0543F, 0.0F, -3.1416F));

		PartDefinition cube_r377 = Leftlowerarm.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(92, 52).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 4.3833F, 1.8398F, -3.098F, 0.0F, -3.1416F));

		PartDefinition cube_r378 = Leftlowerarm.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(94, 64).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.5F, 1.3947F, 1.5783F, 3.0543F, 0.0F, -3.1416F));

		PartDefinition cube_r379 = Leftlowerarm.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(27, 98).addBox(-0.5F, -1.5F, -1.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.3F, 0.0F, 2.8798F, 0.0F, -3.1416F));

		PartDefinition Lefthand = Leftlowerarm.addOrReplaceChild("Lefthand", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.6338F, 7.304F, 1.2088F, 1.2977F, -0.0393F, -0.2329F));

		PartDefinition cube_r380 = Lefthand.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(21, 68).addBox(-1.0F, 0.0F, -0.5F, 2.0F, 6.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.9F, 0.0399F, -0.5221F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r381 = Lefthand.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(43, 56).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4F, 0.1F, -0.1F, -0.0436F, 0.0F, 0.0F));

		PartDefinition bone = Bodyfront.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(3.272F, 4.2809F, -6.6099F, -0.0147F, 0.0183F, -0.0692F));

		PartDefinition cube_r382 = bone.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(111, 85).addBox(-0.9858F, -0.0505F, 2.0753F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F))
				.texOffs(89, 20).addBox(-0.9858F, -0.0505F, 0.0753F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.6528F, -3.9169F, 5.4983F, 0.244F, 0.0087F, -0.0034F));

		PartDefinition cube_r383 = bone.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(89, 8).addBox(-0.9858F, -0.0505F, 0.0753F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.6385F, -3.4676F, 3.5495F, 0.2265F, 0.0083F, -0.0043F));

		PartDefinition cube_r384 = bone.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(74, 64).addBox(-0.9813F, -1.1943F, -2.8182F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.6385F, -2.3676F, 3.8495F, 0.1916F, 0.0088F, -0.0031F));

		PartDefinition cube_r385 = bone.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(97, 29).addBox(-0.5F, -0.3004F, -0.7599F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-1.1281F, -0.6731F, -0.0698F, 0.3786F, 0.4643F, 0.5253F));

		PartDefinition cube_r386 = bone.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(50, 110).addBox(-0.5F, -1.2406F, -0.5925F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-1.1281F, -0.6731F, -0.0698F, -0.1013F, 0.4643F, 0.5253F));

		PartDefinition cube_r387 = bone.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(64, 105).addBox(-0.5F, -0.688F, -0.7219F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-1.1281F, -0.6731F, -0.0698F, -0.3631F, 0.4643F, 0.5253F));

		PartDefinition cube_r388 = bone.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(81, 58).addBox(-0.0672F, -1.3524F, -4.494F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.6385F, -2.3676F, 3.8495F, 0.2724F, 0.3604F, 0.1678F));

		PartDefinition cube_r389 = bone.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(109, 72).addBox(-1.5837F, 0.3181F, -0.3777F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(109, 23).addBox(-1.5837F, 0.3181F, -1.1777F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6385F, -2.3676F, -0.4505F, 0.9262F, 0.3178F, 0.2404F));

		PartDefinition bone4 = Bodyfront.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.252F, 4.2809F, -6.6099F, -0.0147F, -0.0183F, 0.0692F));

		PartDefinition cube_r390 = bone4.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(111, 85).mirror().addBox(-0.0142F, -0.0505F, 2.0753F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false)
				.texOffs(89, 20).mirror().addBox(-0.0142F, -0.0505F, 0.0753F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-0.6528F, -3.9169F, 5.4983F, 0.244F, -0.0087F, 0.0034F));

		PartDefinition cube_r391 = bone4.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(89, 8).mirror().addBox(-0.0142F, -0.0505F, 0.0753F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-0.6385F, -3.4676F, 3.5495F, 0.2265F, -0.0083F, 0.0043F));

		PartDefinition cube_r392 = bone4.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(74, 64).mirror().addBox(-0.0187F, -1.1943F, -2.8182F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.6385F, -2.3676F, 3.8495F, 0.1916F, -0.0088F, 0.0031F));

		PartDefinition cube_r393 = bone4.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(97, 29).mirror().addBox(-0.5F, -0.3004F, -0.7599F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(1.1281F, -0.6731F, -0.0698F, 0.3786F, -0.4643F, -0.5253F));

		PartDefinition cube_r394 = bone4.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(50, 110).mirror().addBox(-0.5F, -1.2406F, -0.5925F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(1.1281F, -0.6731F, -0.0698F, -0.1013F, -0.4643F, -0.5253F));

		PartDefinition cube_r395 = bone4.addOrReplaceChild("cube_r395", CubeListBuilder.create().texOffs(64, 105).mirror().addBox(-0.5F, -0.688F, -0.7219F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(1.1281F, -0.6731F, -0.0698F, -0.3631F, -0.4643F, -0.5253F));

		PartDefinition cube_r396 = bone4.addOrReplaceChild("cube_r396", CubeListBuilder.create().texOffs(81, 58).mirror().addBox(-0.9328F, -1.3524F, -4.494F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.6385F, -2.3676F, 3.8495F, 0.2724F, -0.3604F, -0.1678F));

		PartDefinition cube_r397 = bone4.addOrReplaceChild("cube_r397", CubeListBuilder.create().texOffs(109, 72).mirror().addBox(0.5837F, 0.3181F, -0.3777F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(109, 23).mirror().addBox(0.5837F, 0.3181F, -1.1777F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6385F, -2.3676F, -0.4505F, 0.9262F, -0.3178F, -0.2404F));

		PartDefinition Tailbase = Hips.addOrReplaceChild("Tailbase", CubeListBuilder.create().texOffs(61, 59).addBox(-0.5F, -0.6302F, -0.0406F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1562F, 2.932F, 0.1032F, -0.0868F, -0.009F));

		PartDefinition cube_r398 = Tailbase.addOrReplaceChild("cube_r398", CubeListBuilder.create().texOffs(23, 112).addBox(0.0F, 0.2918F, -0.5156F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.2698F, 2.7594F, 0.8116F, 0.0F, 0.0F));

		PartDefinition cube_r399 = Tailbase.addOrReplaceChild("cube_r399", CubeListBuilder.create().texOffs(63, 65).mirror().addBox(-2.35F, 0.0F, -6.5F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.1302F, 6.4594F, 0.0F, 0.0436F, 0.0F));

		PartDefinition cube_r400 = Tailbase.addOrReplaceChild("cube_r400", CubeListBuilder.create().texOffs(63, 65).addBox(0.35F, 0.0F, -6.5F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1302F, 6.4594F, 0.0F, -0.0436F, 0.0F));

		PartDefinition cube_r401 = Tailbase.addOrReplaceChild("cube_r401", CubeListBuilder.create().texOffs(50, 96).addBox(0.0F, -1.1235F, 0.0045F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6581F, -0.0435F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r402 = Tailbase.addOrReplaceChild("cube_r402", CubeListBuilder.create().texOffs(87, 112).addBox(0.0F, -0.766F, 0.0045F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6581F, 1.9565F, -0.0611F, 0.0F, 0.0F));

		PartDefinition tail2 = Tailbase.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(50, 59).addBox(-0.5F, -0.9721F, 0.003F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3039F, 3.964F, 0.2452F, -0.0847F, -0.0212F));

		PartDefinition cube_r403 = tail2.addOrReplaceChild("cube_r403", CubeListBuilder.create().texOffs(65, 55).mirror().addBox(-2.35F, 0.0F, -2.5F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.4721F, 2.503F, 0.0F, 0.0436F, 0.0F));

		PartDefinition cube_r404 = tail2.addOrReplaceChild("cube_r404", CubeListBuilder.create().texOffs(65, 55).addBox(0.35F, 0.0F, -2.5F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4721F, 2.503F, 0.0F, -0.0436F, 0.0F));

		PartDefinition cube_r405 = tail2.addOrReplaceChild("cube_r405", CubeListBuilder.create().texOffs(35, 113).addBox(0.0F, 0.1303F, -0.3796F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0279F, 3.6029F, 0.7069F, 0.0F, 0.0F));

		PartDefinition cube_r406 = tail2.addOrReplaceChild("cube_r406", CubeListBuilder.create().texOffs(20, 112).addBox(0.0F, -0.0101F, -0.3899F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3328F, 1.0043F, 0.6545F, 0.0F, 0.0F));

		PartDefinition cube_r407 = tail2.addOrReplaceChild("cube_r407", CubeListBuilder.create().texOffs(93, 112).addBox(0.0F, -0.5706F, 0.0087F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.7803F, 1.9979F, -0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r408 = tail2.addOrReplaceChild("cube_r408", CubeListBuilder.create().texOffs(90, 112).addBox(0.0F, -0.7334F, 0.0055F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.9F, 0.0F, -0.1658F, 0.0F, 0.0F));

		PartDefinition Tailmiddlebase = tail2.addOrReplaceChild("Tailmiddlebase", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0002F, 3.9854F, -0.0259F, -0.1309F, 0.0034F));

		PartDefinition cube_r409 = Tailmiddlebase.addOrReplaceChild("cube_r409", CubeListBuilder.create().texOffs(0, 11).mirror().addBox(-1.75F, 0.0F, 0.0F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.3492F, -0.0062F, 0.0526F, 0.0871F, 0.0046F));

		PartDefinition cube_r410 = Tailmiddlebase.addOrReplaceChild("cube_r410", CubeListBuilder.create().texOffs(0, 11).addBox(-0.25F, 0.0F, 0.0F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.3492F, -0.0062F, 0.0526F, -0.0871F, -0.0046F));

		PartDefinition cube_r411 = Tailmiddlebase.addOrReplaceChild("cube_r411", CubeListBuilder.create().texOffs(19, 11).addBox(-0.5F, -0.5F, -0.9F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, -0.4962F, 0.8873F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r412 = Tailmiddlebase.addOrReplaceChild("cube_r412", CubeListBuilder.create().texOffs(113, 12).addBox(0.0F, -0.6F, 0.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8783F, 3.9666F, 0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r413 = Tailmiddlebase.addOrReplaceChild("cube_r413", CubeListBuilder.create().texOffs(113, 9).addBox(0.0F, -0.5456F, 0.0043F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.865F, 1.9373F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r414 = Tailmiddlebase.addOrReplaceChild("cube_r414", CubeListBuilder.create().texOffs(112, 111).addBox(0.0F, -0.2F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5497F, 6.3943F, 0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r415 = Tailmiddlebase.addOrReplaceChild("cube_r415", CubeListBuilder.create().texOffs(99, 112).addBox(0.0F, -0.4F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1724F, 4.5464F, 0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r416 = Tailmiddlebase.addOrReplaceChild("cube_r416", CubeListBuilder.create().texOffs(96, 112).addBox(0.0F, -0.4F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0698F, 2.5511F, 0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r417 = Tailmiddlebase.addOrReplaceChild("cube_r417", CubeListBuilder.create().texOffs(40, 72).addBox(0.0F, -0.8206F, 0.0087F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.548F, -0.0144F, 0.0436F, 0.0F, 0.0F));

		PartDefinition tail = Tailmiddlebase.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.6229F, 6.9076F, 0.0F, -0.1745F, 0.0F));

		PartDefinition cube_r418 = tail.addOrReplaceChild("cube_r418", CubeListBuilder.create().texOffs(53, 0).mirror().addBox(-1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.2449F, 1.07F, 0.0526F, 0.1046F, 0.0055F));

		PartDefinition cube_r419 = tail.addOrReplaceChild("cube_r419", CubeListBuilder.create().texOffs(53, 0).addBox(0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.2449F, 1.07F, 0.0526F, -0.1046F, -0.0055F));

		PartDefinition cube_r420 = tail.addOrReplaceChild("cube_r420", CubeListBuilder.create().texOffs(17, 35).addBox(-0.5F, -0.5F, 6.1F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.1267F, -6.0203F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r421 = tail.addOrReplaceChild("cube_r421", CubeListBuilder.create().texOffs(5, 113).addBox(0.0F, -0.6F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0058F, 3.9197F, 0.6545F, 0.0F, 0.0F));

		PartDefinition cube_r422 = tail.addOrReplaceChild("cube_r422", CubeListBuilder.create().texOffs(113, 0).addBox(0.0F, -0.4F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0337F, 1.7032F, 0.6109F, 0.0F, 0.0F));

		PartDefinition Tailmiddleend = tail.addOrReplaceChild("Tailmiddleend", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.4F, 6.0F, -0.0096F, -0.1309F, 0.0013F));

		PartDefinition cube_r423 = Tailmiddleend.addOrReplaceChild("cube_r423", CubeListBuilder.create().texOffs(34, 27).addBox(-0.5F, -0.6F, -0.5F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0456F, 0.4856F, 0.0524F, 0.0F, 0.0F));

		PartDefinition Tailend = Tailmiddleend.addOrReplaceChild("Tailend", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.8877F, 5.908F, -0.0319F, -0.0872F, 0.0028F));

		PartDefinition cube_r424 = Tailend.addOrReplaceChild("cube_r424", CubeListBuilder.create().texOffs(32, 35).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.4474F, 1.027F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Tailend2 = Tailend.addOrReplaceChild("Tailend2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.2144F, 5.9261F, -0.0232F, -0.1309F, 0.003F));

		PartDefinition cube_r425 = Tailend2.addOrReplaceChild("cube_r425", CubeListBuilder.create().texOffs(0, 36).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.002F)), PartPose.offsetAndRotation(0.0F, 0.5F, 0.0F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Tailend3 = Tailend2.addOrReplaceChild("Tailend3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.3278F, 5.8848F, -0.0765F, -0.174F, 0.0133F));

		PartDefinition cube_r426 = Tailend3.addOrReplaceChild("cube_r426", CubeListBuilder.create().texOffs(36, 8).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Tailend4 = Tailend3.addOrReplaceChild("Tailend4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.2217F, 5.874F, -0.0236F, -0.2181F, 0.0051F));

		PartDefinition cube_r427 = Tailend4.addOrReplaceChild("cube_r427", CubeListBuilder.create().texOffs(38, 0).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Tailend5 = Tailend4.addOrReplaceChild("Tailend5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.1836F, 5.9018F, -0.0147F, -0.2181F, 0.0032F));

		PartDefinition cube_r428 = Tailend5.addOrReplaceChild("cube_r428", CubeListBuilder.create().texOffs(30, 43).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Tailend6 = Tailend5.addOrReplaceChild("Tailend6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.1957F, 5.8092F, 0.0033F, -0.2618F, -0.0008F));

		PartDefinition cube_r429 = Tailend6.addOrReplaceChild("cube_r429", CubeListBuilder.create().texOffs(15, 43).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Tailend7 = Tailend6.addOrReplaceChild("Tailend7", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.2371F, 5.8315F, 0.0032F, -0.2182F, -0.0007F));

		PartDefinition cube_r430 = Tailend7.addOrReplaceChild("cube_r430", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 9.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Rightthigh = Hips.addOrReplaceChild("Rightthigh", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3F, 0.3269F, -1.6627F, -0.943F, 0.0F, 0.0F));

		PartDefinition cube_r431 = Rightthigh.addOrReplaceChild("cube_r431", CubeListBuilder.create().texOffs(90, 61).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, -0.1148F, -0.6669F, 0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r432 = Rightthigh.addOrReplaceChild("cube_r432", CubeListBuilder.create().texOffs(87, 76).addBox(-1.3F, -1.5F, -0.1F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.5F, 0.6637F, 0.6192F, 0.9599F, 0.0F, 0.0F));

		PartDefinition cube_r433 = Rightthigh.addOrReplaceChild("cube_r433", CubeListBuilder.create().texOffs(35, 92).addBox(-0.5F, -0.6F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.5F, 4.8873F, 0.5346F, 0.144F, 0.0F, 0.0F));

		PartDefinition cube_r434 = Rightthigh.addOrReplaceChild("cube_r434", CubeListBuilder.create().texOffs(92, 29).addBox(-0.5F, -3.036F, 0.4112F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(55, 109).addBox(-0.5F, -3.036F, 0.0112F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.5F, 6.4725F, -0.2881F, 0.0567F, 0.0F, 0.0F));

		PartDefinition cube_r435 = Rightthigh.addOrReplaceChild("cube_r435", CubeListBuilder.create().texOffs(7, 88).addBox(-0.5F, -0.075F, -0.175F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.5F, 12.792F, 3.6033F, -2.6136F, 0.0F, 0.0F));

		PartDefinition cube_r436 = Rightthigh.addOrReplaceChild("cube_r436", CubeListBuilder.create().texOffs(102, 28).addBox(-0.5F, 0.0F, -1.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F))
				.texOffs(30, 111).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 14.265F, 3.705F, -2.0988F, 0.0F, 0.0F));

		PartDefinition cube_r437 = Rightthigh.addOrReplaceChild("cube_r437", CubeListBuilder.create().texOffs(10, 51).addBox(-0.5F, -1.25F, -1.6F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.5F, 7.3865F, 0.1672F, -1.3134F, 0.0F, 0.0F));

		PartDefinition cube_r438 = Rightthigh.addOrReplaceChild("cube_r438", CubeListBuilder.create().texOffs(23, 51).addBox(-0.5F, 0.0F, -5.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(0.5F, 14.265F, 3.705F, -1.1999F, 0.0F, 0.0F));

		PartDefinition cube_r439 = Rightthigh.addOrReplaceChild("cube_r439", CubeListBuilder.create().texOffs(74, 49).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.5F, 7.3865F, 0.1672F, -1.2697F, 0.0F, 0.0F));

		PartDefinition cube_r440 = Rightthigh.addOrReplaceChild("cube_r440", CubeListBuilder.create().texOffs(73, 21).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.5F, 4.4391F, -0.3923F, -1.3832F, 0.0F, 0.0F));

		PartDefinition cube_r441 = Rightthigh.addOrReplaceChild("cube_r441", CubeListBuilder.create().texOffs(109, 38).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.5F, -0.0273F, 1.498F, 1.2392F, 0.0F, 0.0F));

		PartDefinition cube_r442 = Rightthigh.addOrReplaceChild("cube_r442", CubeListBuilder.create().texOffs(25, 109).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.5F, -0.8612F, 0.946F, 0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r443 = Rightthigh.addOrReplaceChild("cube_r443", CubeListBuilder.create().texOffs(101, 4).addBox(-0.5F, -5.35F, -0.375F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(0.5F, 4.4322F, -0.0506F, -0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r444 = Rightthigh.addOrReplaceChild("cube_r444", CubeListBuilder.create().texOffs(19, 92).addBox(-0.5F, -1.0F, 0.65F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.5F, 1.4322F, -0.5506F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r445 = Rightthigh.addOrReplaceChild("cube_r445", CubeListBuilder.create().texOffs(0, 92).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.4322F, -0.5506F, 0.0436F, 0.0F, 0.0F));

		PartDefinition Rightshin = Rightthigh.addOrReplaceChild("Rightshin", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, 14.0677F, 4.606F, 1.6008F, 0.0F, 0.0F));

		PartDefinition cube_r446 = Rightshin.addOrReplaceChild("cube_r446", CubeListBuilder.create().texOffs(58, 90).addBox(-0.5F, -5.6969F, -1.3557F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.7F, 5.3818F, -0.3752F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r447 = Rightshin.addOrReplaceChild("cube_r447", CubeListBuilder.create().texOffs(10, 44).addBox(-0.5F, -5.7241F, -0.7955F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.7F, 5.3818F, -0.3752F, -0.192F, 0.0F, 0.0F));

		PartDefinition cube_r448 = Rightshin.addOrReplaceChild("cube_r448", CubeListBuilder.create().texOffs(91, 88).addBox(-0.5F, -5.5434F, -1.7991F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.199F)), PartPose.offsetAndRotation(0.7F, 5.3818F, -0.3752F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r449 = Rightshin.addOrReplaceChild("cube_r449", CubeListBuilder.create().texOffs(0, 44).addBox(-0.5F, -0.1535F, -0.6966F, 1.0F, 14.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.7F, 5.3818F, -0.3752F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r450 = Rightshin.addOrReplaceChild("cube_r450", CubeListBuilder.create().texOffs(0, 97).addBox(-0.5F, -1.6463F, -0.6891F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.7F, 5.3818F, -0.3752F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r451 = Rightshin.addOrReplaceChild("cube_r451", CubeListBuilder.create().texOffs(84, 106).addBox(-0.5F, 0.6F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F))
				.texOffs(79, 106).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.5F, 1.1978F, -1.0655F, 0.4058F, 0.0F, 0.0F));

		PartDefinition cube_r452 = Rightshin.addOrReplaceChild("cube_r452", CubeListBuilder.create().texOffs(10, 102).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.5F, 0.1979F, -1.0786F, 1.5839F, 0.0F, 0.0F));

		PartDefinition cube_r453 = Rightshin.addOrReplaceChild("cube_r453", CubeListBuilder.create().texOffs(25, 106).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.5F, -0.5456F, -0.2436F, 2.762F, 0.0F, 0.0F));

		PartDefinition cube_r454 = Rightshin.addOrReplaceChild("cube_r454", CubeListBuilder.create().texOffs(10, 106).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.5F, -0.3849F, 0.7434F, -1.7322F, 0.0F, 0.0F));

		PartDefinition cube_r455 = Rightshin.addOrReplaceChild("cube_r455", CubeListBuilder.create().texOffs(96, 87).addBox(-0.5F, -2.35F, -0.625F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.5F, 1.9423F, 0.0382F, -0.5541F, 0.0F, 0.0F));

		PartDefinition cube_r456 = Rightshin.addOrReplaceChild("cube_r456", CubeListBuilder.create().texOffs(97, 33).addBox(-0.5F, -1.65F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.5F, 1.9423F, 0.0382F, -0.336F, 0.0F, 0.0F));

		PartDefinition cube_r457 = Rightshin.addOrReplaceChild("cube_r457", CubeListBuilder.create().texOffs(57, 67).addBox(-0.5F, -8.0F, -1.0F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(-0.5F, 8.96F, 0.0793F, -0.0654F, 0.0F, 0.0F));

		PartDefinition cube_r458 = Rightshin.addOrReplaceChild("cube_r458", CubeListBuilder.create().texOffs(0, 60).addBox(-0.5F, 5.0F, -0.2F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.5F, 3.8984F, -0.0612F, -0.1309F, 0.0F, 0.0F));

		PartDefinition Rightankle = Rightshin.addOrReplaceChild("Rightankle", CubeListBuilder.create().texOffs(45, 43).addBox(-1.0F, -0.3F, -0.5F, 2.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.01F, 19.274F, -2.011F, -1.9499F, 0.1624F, -0.0643F));

		PartDefinition cube_r459 = Rightankle.addOrReplaceChild("cube_r459", CubeListBuilder.create().texOffs(22, 98).addBox(-0.5F, -0.2555F, -0.7527F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.821F, 9.1696F, 0.6964F, 0.9152F, -0.0136F, 0.1565F));

		PartDefinition cube_r460 = Rightankle.addOrReplaceChild("cube_r460", CubeListBuilder.create().texOffs(0, 101).addBox(-0.5F, -1.7445F, -0.7527F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.821F, 9.1696F, 0.6964F, 0.2607F, -0.0136F, 0.1565F));

		PartDefinition Rightfoot = Rightankle.addOrReplaceChild("Rightfoot", CubeListBuilder.create().texOffs(51, 22).addBox(-0.9F, -0.4F, -2.7F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 10.6231F, 0.0038F, 1.8218F, 0.0F, 0.0F));

		PartDefinition Rightfoot2 = Rightfoot.addOrReplaceChild("Rightfoot2", CubeListBuilder.create().texOffs(17, 28).addBox(-0.9F, -0.8F, -5.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3916F, -2.7038F, -0.3686F, 0.0F, 0.0F));

		PartDefinition Rightfoot3 = Rightankle.addOrReplaceChild("Rightfoot3", CubeListBuilder.create().texOffs(51, 83).addBox(-0.9F, -0.1F, -1.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 9.5063F, -0.5834F, 0.8182F, 0.0F, 0.0F));

		PartDefinition Rightfoot4 = Rightfoot3.addOrReplaceChild("Rightfoot4", CubeListBuilder.create().texOffs(0, 84).addBox(-0.9F, -0.8F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 0.6619F, -1.317F, -1.0231F, 0.0F, 0.0F));

		PartDefinition Rightfoot5 = Rightfoot4.addOrReplaceChild("Rightfoot5", CubeListBuilder.create().texOffs(50, 67).addBox(0.1F, -0.2F, -3.0F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -0.506F, -1.6776F, -0.6109F, 0.0F, 0.0F));

		PartDefinition Leftthigh = Hips.addOrReplaceChild("Leftthigh", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3F, 0.3269F, -1.6627F, -0.4194F, 0.0F, 0.0F));

		PartDefinition cube_r461 = Leftthigh.addOrReplaceChild("cube_r461", CubeListBuilder.create().texOffs(91, 0).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, -0.1148F, -0.6669F, 0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r462 = Leftthigh.addOrReplaceChild("cube_r462", CubeListBuilder.create().texOffs(90, 36).addBox(-0.7F, -1.5F, -0.1F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.5F, 0.6637F, 0.6192F, 0.9599F, 0.0F, 0.0F));

		PartDefinition cube_r463 = Leftthigh.addOrReplaceChild("cube_r463", CubeListBuilder.create().texOffs(5, 94).addBox(-0.5F, -0.6F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.5F, 4.8873F, 0.5346F, 0.144F, 0.0F, 0.0F));

		PartDefinition cube_r464 = Leftthigh.addOrReplaceChild("cube_r464", CubeListBuilder.create().texOffs(91, 93).addBox(-0.5F, -3.036F, 0.4112F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(40, 110).addBox(-0.5F, -3.036F, 0.0112F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.5F, 6.4725F, -0.2881F, 0.0567F, 0.0F, 0.0F));

		PartDefinition cube_r465 = Leftthigh.addOrReplaceChild("cube_r465", CubeListBuilder.create().texOffs(86, 88).addBox(-0.5F, -0.075F, -0.175F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.5F, 12.792F, 3.6033F, -2.6136F, 0.0F, 0.0F));

		PartDefinition cube_r466 = Leftthigh.addOrReplaceChild("cube_r466", CubeListBuilder.create().texOffs(102, 36).addBox(-0.5F, 0.0F, -1.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F))
				.texOffs(60, 111).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 14.265F, 3.705F, -2.0988F, 0.0F, 0.0F));

		PartDefinition cube_r467 = Leftthigh.addOrReplaceChild("cube_r467", CubeListBuilder.create().texOffs(51, 15).addBox(-0.5F, -1.25F, -1.6F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.5F, 7.3865F, 0.1672F, -1.3134F, 0.0F, 0.0F));

		PartDefinition cube_r468 = Leftthigh.addOrReplaceChild("cube_r468", CubeListBuilder.create().texOffs(52, 40).addBox(-0.5F, 0.0F, -5.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(-0.5F, 14.265F, 3.705F, -1.1999F, 0.0F, 0.0F));

		PartDefinition cube_r469 = Leftthigh.addOrReplaceChild("cube_r469", CubeListBuilder.create().texOffs(62, 74).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.5F, 7.3865F, 0.1672F, -1.2697F, 0.0F, 0.0F));

		PartDefinition cube_r470 = Leftthigh.addOrReplaceChild("cube_r470", CubeListBuilder.create().texOffs(74, 37).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.5F, 4.4391F, -0.3923F, -1.3832F, 0.0F, 0.0F));

		PartDefinition cube_r471 = Leftthigh.addOrReplaceChild("cube_r471", CubeListBuilder.create().texOffs(35, 110).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.5F, -0.0273F, 1.498F, 1.2392F, 0.0F, 0.0F));

		PartDefinition cube_r472 = Leftthigh.addOrReplaceChild("cube_r472", CubeListBuilder.create().texOffs(5, 110).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.5F, -0.8612F, 0.946F, 0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r473 = Leftthigh.addOrReplaceChild("cube_r473", CubeListBuilder.create().texOffs(101, 86).addBox(-0.5F, -5.35F, -0.375F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(-0.5F, 4.4322F, -0.0506F, -0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r474 = Leftthigh.addOrReplaceChild("cube_r474", CubeListBuilder.create().texOffs(29, 93).addBox(-0.5F, -1.0F, 0.65F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.5F, 1.4322F, -0.5506F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r475 = Leftthigh.addOrReplaceChild("cube_r475", CubeListBuilder.create().texOffs(24, 93).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.4322F, -0.5506F, 0.0436F, 0.0F, 0.0F));

		PartDefinition Leftshin = Leftthigh.addOrReplaceChild("Leftshin", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, 14.0677F, 4.606F, 1.5135F, 0.0F, 0.0F));

		PartDefinition cube_r476 = Leftshin.addOrReplaceChild("cube_r476", CubeListBuilder.create().texOffs(63, 90).addBox(-0.5F, -5.6969F, -1.3557F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(-0.7F, 5.3818F, -0.3752F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r477 = Leftshin.addOrReplaceChild("cube_r477", CubeListBuilder.create().texOffs(32, 78).addBox(-0.5F, -5.7241F, -0.7955F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(-0.7F, 5.3818F, -0.3752F, -0.192F, 0.0F, 0.0F));

		PartDefinition cube_r478 = Leftshin.addOrReplaceChild("cube_r478", CubeListBuilder.create().texOffs(12, 93).addBox(-0.5F, -5.5434F, -1.7991F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.199F)), PartPose.offsetAndRotation(-0.7F, 5.3818F, -0.3752F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r479 = Leftshin.addOrReplaceChild("cube_r479", CubeListBuilder.create().texOffs(5, 44).addBox(-0.5F, -0.1535F, -0.6966F, 1.0F, 14.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(-0.7F, 5.3818F, -0.3752F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r480 = Leftshin.addOrReplaceChild("cube_r480", CubeListBuilder.create().texOffs(17, 97).addBox(-0.5F, -1.6463F, -0.6891F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.7F, 5.3818F, -0.3752F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r481 = Leftshin.addOrReplaceChild("cube_r481", CubeListBuilder.create().texOffs(106, 87).addBox(-0.5F, 0.6F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F))
				.texOffs(106, 84).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.5F, 1.1978F, -1.0655F, 0.4058F, 0.0F, 0.0F));

		PartDefinition cube_r482 = Leftshin.addOrReplaceChild("cube_r482", CubeListBuilder.create().texOffs(25, 102).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.5F, 0.1979F, -1.0786F, 1.5839F, 0.0F, 0.0F));

		PartDefinition cube_r483 = Leftshin.addOrReplaceChild("cube_r483", CubeListBuilder.create().texOffs(106, 76).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.5F, -0.5456F, -0.2436F, 2.762F, 0.0F, 0.0F));

		PartDefinition cube_r484 = Leftshin.addOrReplaceChild("cube_r484", CubeListBuilder.create().texOffs(20, 106).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5F, -0.3849F, 0.7434F, -1.7322F, 0.0F, 0.0F));

		PartDefinition cube_r485 = Leftshin.addOrReplaceChild("cube_r485", CubeListBuilder.create().texOffs(96, 91).addBox(-0.5F, -2.35F, -0.625F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.5F, 1.9423F, 0.0382F, -0.5541F, 0.0F, 0.0F));

		PartDefinition cube_r486 = Leftshin.addOrReplaceChild("cube_r486", CubeListBuilder.create().texOffs(34, 97).addBox(-0.5F, -1.65F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.5F, 1.9423F, 0.0382F, -0.336F, 0.0F, 0.0F));

		PartDefinition cube_r487 = Leftshin.addOrReplaceChild("cube_r487", CubeListBuilder.create().texOffs(35, 68).addBox(-0.5F, -8.0F, -1.0F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(0.5F, 8.96F, 0.0793F, -0.0654F, 0.0F, 0.0F));

		PartDefinition cube_r488 = Leftshin.addOrReplaceChild("cube_r488", CubeListBuilder.create().texOffs(5, 60).addBox(-0.5F, 5.0F, -0.2F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.5F, 3.8984F, -0.0612F, -0.1309F, 0.0F, 0.0F));

		PartDefinition Leftankle = Leftshin.addOrReplaceChild("Leftankle", CubeListBuilder.create().texOffs(49, 27).addBox(-1.0F, -0.3F, -0.5F, 2.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 19.274F, -2.011F, -1.072F, 0.0F, 0.0F));

		PartDefinition cube_r489 = Leftankle.addOrReplaceChild("cube_r489", CubeListBuilder.create().texOffs(5, 99).addBox(-0.5F, -0.2555F, -0.7527F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.821F, 9.1696F, 0.6964F, 0.9152F, 0.0136F, -0.1565F));

		PartDefinition cube_r490 = Leftankle.addOrReplaceChild("cube_r490", CubeListBuilder.create().texOffs(74, 101).addBox(-0.5F, -1.7445F, -0.7527F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.821F, 9.1696F, 0.6964F, 0.2607F, 0.0136F, -0.1565F));

		PartDefinition Leftfoot = Leftankle.addOrReplaceChild("Leftfoot", CubeListBuilder.create().texOffs(56, 27).addBox(-2.1F, -0.4F, -2.7F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 10.6231F, 0.0038F, 1.08F, 0.0F, 0.0F));

		PartDefinition Leftfoot2 = Leftfoot.addOrReplaceChild("Leftfoot2", CubeListBuilder.create().texOffs(34, 20).addBox(-2.1F, -0.8F, -5.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3916F, -2.7038F, -0.9795F, 0.0F, 0.0F));

		PartDefinition Leftfoot3 = Leftankle.addOrReplaceChild("Leftfoot3", CubeListBuilder.create().texOffs(83, 62).addBox(-0.1F, -0.1F, -1.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 9.5063F, -0.5834F, 0.1637F, 0.0F, 0.0F));

		PartDefinition Leftfoot4 = Leftfoot3.addOrReplaceChild("Leftfoot4", CubeListBuilder.create().texOffs(84, 4).addBox(-0.1F, -0.8F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 0.6619F, -1.317F, -1.0231F, 0.0F, 0.0F));

		PartDefinition Leftfoot5 = Leftfoot4.addOrReplaceChild("Leftfoot5", CubeListBuilder.create().texOffs(28, 68).addBox(-0.1F, -0.2F, -3.0F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.506F, -1.6776F, -0.6109F, 0.0F, 0.0F));

		PartDefinition bone2 = Hips.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.6944F, -0.1286F, -1.0817F, -0.1394F, -0.037F, 0.1621F));

		PartDefinition cube_r491 = bone2.addOrReplaceChild("cube_r491", CubeListBuilder.create().texOffs(84, 0).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.5834F, -0.058F, -3.1845F, -2.5307F, -0.0349F, -0.4363F));

		PartDefinition cube_r492 = bone2.addOrReplaceChild("cube_r492", CubeListBuilder.create().texOffs(109, 69).addBox(-0.5F, -0.5F, -0.475F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7554F, -0.5075F, -4.1605F, -0.9599F, -0.0349F, -0.4363F));

		PartDefinition cube_r493 = bone2.addOrReplaceChild("cube_r493", CubeListBuilder.create().texOffs(80, 74).addBox(-0.5F, -2.0F, -1.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.4804F, 0.3137F, -1.3603F, 0.0524F, -0.0349F, -0.4363F));

		PartDefinition cube_r494 = bone2.addOrReplaceChild("cube_r494", CubeListBuilder.create().texOffs(65, 111).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-1.2376F, -1.4555F, -3.12F, 0.3927F, -0.0349F, -0.4363F));

		PartDefinition cube_r495 = bone2.addOrReplaceChild("cube_r495", CubeListBuilder.create().texOffs(106, 7).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.5179F, 0.2189F, -1.534F, -0.7505F, -0.0349F, -0.4363F));

		PartDefinition cube_r496 = bone2.addOrReplaceChild("cube_r496", CubeListBuilder.create().texOffs(12, 89).addBox(-0.6999F, -2.5686F, -4.4487F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.6684F, 0.7797F, 1.279F, 2.9919F, 0.0448F, -0.0754F));

		PartDefinition cube_r497 = bone2.addOrReplaceChild("cube_r497", CubeListBuilder.create().texOffs(28, 89).addBox(-0.6999F, -3.7875F, -5.4704F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.6684F, 0.7797F, 1.279F, -2.9858F, 0.0448F, -0.0754F));

		PartDefinition cube_r498 = bone2.addOrReplaceChild("cube_r498", CubeListBuilder.create().texOffs(106, 4).addBox(-0.6999F, -5.7402F, 0.0449F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.6684F, 0.7797F, 1.279F, -1.9386F, 0.0448F, -0.0754F));

		PartDefinition cube_r499 = bone2.addOrReplaceChild("cube_r499", CubeListBuilder.create().texOffs(66, 0).addBox(-0.6999F, -1.0449F, -4.7652F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.6684F, 0.7797F, 1.279F, 2.7738F, 0.0448F, -0.0754F));

		PartDefinition cube_r500 = bone2.addOrReplaceChild("cube_r500", CubeListBuilder.create().texOffs(7, 84).addBox(-0.5F, -0.5568F, -2.0495F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.6684F, 0.7797F, 1.279F, 2.5135F, -0.0316F, -0.0148F));

		PartDefinition cube_r501 = bone2.addOrReplaceChild("cube_r501", CubeListBuilder.create().texOffs(102, 32).addBox(-0.5F, -1.0F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.6593F, 0.8616F, 2.0185F, 0.1571F, -0.0349F, 0.0F));

		PartDefinition cube_r502 = bone2.addOrReplaceChild("cube_r502", CubeListBuilder.create().texOffs(65, 39).addBox(-0.5F, -0.2F, -2.4F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.6212F, 0.9861F, 0.9263F, 0.8116F, -0.0349F, 0.0F));

		PartDefinition cube_r503 = bone2.addOrReplaceChild("cube_r503", CubeListBuilder.create().texOffs(64, 21).addBox(-0.5F, -3.1F, -0.325F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.5887F, 3.2056F, -0.0029F, 0.1134F, -0.0349F, 0.0F));

		PartDefinition cube_r504 = bone2.addOrReplaceChild("cube_r504", CubeListBuilder.create().texOffs(15, 101).addBox(-0.5107F, -0.1798F, 0.0475F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.4949F, 3.0564F, -1.5981F, 0.742F, -0.0114F, -0.033F));

		PartDefinition cube_r505 = bone2.addOrReplaceChild("cube_r505", CubeListBuilder.create().texOffs(9, 74).addBox(-1.0389F, -1.179F, -10.6494F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(-0.7199F, 1.7564F, -2.1731F, 2.2191F, 0.049F, -0.1309F));

		PartDefinition cube_r506 = bone2.addOrReplaceChild("cube_r506", CubeListBuilder.create().texOffs(0, 88).addBox(-1.0389F, 2.7345F, -10.6114F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(-0.7199F, 1.7564F, -2.1731F, 1.87F, 0.049F, -0.1309F));

		PartDefinition cube_r507 = bone2.addOrReplaceChild("cube_r507", CubeListBuilder.create().texOffs(111, 16).addBox(-1.0389F, 6.8064F, -6.7658F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.086F)), PartPose.offsetAndRotation(-0.6199F, 2.3564F, -1.5731F, 1.5646F, 0.049F, -0.1309F));

		PartDefinition cube_r508 = bone2.addOrReplaceChild("cube_r508", CubeListBuilder.create().texOffs(104, 104).addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(0.1983F, 9.9012F, 5.7091F, -0.4426F, 0.049F, -0.1309F));

		PartDefinition cube_r509 = bone2.addOrReplaceChild("cube_r509", CubeListBuilder.create().texOffs(105, 43).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.2649F, 10.5702F, 5.2756F, 0.9973F, 0.049F, -0.1309F));

		PartDefinition cube_r510 = bone2.addOrReplaceChild("cube_r510", CubeListBuilder.create().texOffs(30, 105).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(0.3016F, 11.0802F, 4.6603F, 2.2627F, 0.049F, -0.1309F));

		PartDefinition cube_r511 = bone2.addOrReplaceChild("cube_r511", CubeListBuilder.create().texOffs(74, 105).addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.3001F, 11.3517F, 3.9078F, -2.7987F, 0.049F, -0.1309F));

		PartDefinition cube_r512 = bone2.addOrReplaceChild("cube_r512", CubeListBuilder.create().texOffs(69, 105).addBox(-1.0389F, -11.3197F, 1.0781F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.086F)), PartPose.offsetAndRotation(-0.7199F, 1.7564F, -2.1731F, -2.406F, 0.049F, -0.1309F));

		PartDefinition cube_r513 = bone2.addOrReplaceChild("cube_r513", CubeListBuilder.create().texOffs(109, 66).addBox(-1.0389F, -4.1093F, -9.7706F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(-0.6199F, 2.3564F, -1.5731F, 2.7427F, 0.049F, -0.1309F));

		PartDefinition cube_r514 = bone2.addOrReplaceChild("cube_r514", CubeListBuilder.create().texOffs(83, 94).addBox(-1.0389F, -3.6542F, -9.7413F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.6199F, 2.3564F, -1.5731F, 2.5594F, 0.049F, -0.1309F));

		PartDefinition cube_r515 = bone2.addOrReplaceChild("cube_r515", CubeListBuilder.create().texOffs(87, 72).addBox(-1.0389F, 8.2768F, 1.6654F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-0.6199F, 2.3564F, -1.5731F, 0.465F, 0.049F, -0.1309F));

		PartDefinition cube_r516 = bone2.addOrReplaceChild("cube_r516", CubeListBuilder.create().texOffs(109, 63).addBox(-1.0389F, 4.2398F, -8.1415F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(-0.6199F, 2.3564F, -1.5731F, 1.6868F, 0.049F, -0.1309F));

		PartDefinition cube_r517 = bone2.addOrReplaceChild("cube_r517", CubeListBuilder.create().texOffs(54, 95).addBox(-0.5F, -1.5F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(-0.0467F, 9.4822F, 3.1172F, 1.0154F, 0.0612F, -0.0622F));

		PartDefinition cube_r518 = bone2.addOrReplaceChild("cube_r518", CubeListBuilder.create().texOffs(20, 102).addBox(-0.6423F, 5.332F, -1.2993F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.094F)), PartPose.offsetAndRotation(-0.4949F, 3.7564F, -0.6981F, 0.6663F, 0.0612F, -0.0622F));

		PartDefinition cube_r519 = bone2.addOrReplaceChild("cube_r519", CubeListBuilder.create().texOffs(94, 74).addBox(-0.6423F, 2.6178F, -0.5096F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.103F))
				.texOffs(94, 69).addBox(-0.6423F, 2.6178F, -0.7096F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.4949F, 3.7564F, -0.6981F, 0.5616F, 0.0612F, -0.0622F));

		PartDefinition cube_r520 = bone2.addOrReplaceChild("cube_r520", CubeListBuilder.create().texOffs(92, 39).addBox(-0.5024F, -0.0434F, -0.2732F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.4949F, 3.7564F, -0.6981F, 0.4103F, -0.0079F, -0.034F));

		PartDefinition cube_r521 = bone2.addOrReplaceChild("cube_r521", CubeListBuilder.create().texOffs(83, 47).addBox(-0.5024F, -1.0889F, 0.1147F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(-0.4949F, 3.7564F, -0.6981F, 0.323F, -0.0079F, -0.034F));

		PartDefinition cube_r522 = bone2.addOrReplaceChild("cube_r522", CubeListBuilder.create().texOffs(75, 8).addBox(-0.5F, -2.85F, -0.85F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5639F, 2.8966F, -0.7132F, 0.0262F, -0.0349F, 0.0F));

		PartDefinition cube_r523 = bone2.addOrReplaceChild("cube_r523", CubeListBuilder.create().texOffs(80, 69).addBox(-0.9997F, -2.0655F, -1.9211F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1018F, 0.0856F, 0.3707F, 0.0698F, -0.0349F, -0.4363F));

		PartDefinition cube_r524 = bone2.addOrReplaceChild("cube_r524", CubeListBuilder.create().texOffs(109, 60).addBox(-0.0939F, 3.4085F, 1.6441F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-1.947F, -1.727F, 0.3707F, 0.8265F, 0.064F, -0.437F));

		PartDefinition cube_r525 = bone2.addOrReplaceChild("cube_r525", CubeListBuilder.create().texOffs(101, 90).addBox(-0.094F, 3.4503F, -0.9062F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.017F)), PartPose.offsetAndRotation(-1.947F, -1.727F, 0.3707F, 1.3501F, 0.064F, -0.437F));

		PartDefinition cube_r526 = bone2.addOrReplaceChild("cube_r526", CubeListBuilder.create().texOffs(96, 7).addBox(-0.094F, 0.2709F, -3.1148F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-1.947F, -1.727F, 0.3707F, 2.1355F, 0.064F, -0.437F));

		PartDefinition cube_r527 = bone2.addOrReplaceChild("cube_r527", CubeListBuilder.create().texOffs(101, 8).addBox(-0.094F, 1.7544F, -1.9291F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.947F, -1.727F, 0.3707F, 1.6119F, 0.064F, -0.437F));

		PartDefinition cube_r528 = bone2.addOrReplaceChild("cube_r528", CubeListBuilder.create().texOffs(87, 68).addBox(-0.094F, 1.3316F, -0.2456F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F))
				.texOffs(71, 74).addBox(-0.0939F, 0.3467F, -0.6507F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-1.947F, -1.727F, 0.3707F, 0.0848F, 0.064F, -0.437F));

		PartDefinition cube_r529 = bone2.addOrReplaceChild("cube_r529", CubeListBuilder.create().texOffs(51, 87).addBox(-0.094F, -0.073F, 2.3188F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(-1.947F, -1.727F, 0.3707F, -0.0985F, 0.064F, -0.437F));

		PartDefinition bone3 = Hips.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.6944F, -0.1286F, -1.0817F, -0.1394F, 0.037F, -0.1621F));

		PartDefinition cube_r530 = bone3.addOrReplaceChild("cube_r530", CubeListBuilder.create().texOffs(84, 0).mirror().addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(0.5834F, -0.058F, -3.1845F, -2.5307F, 0.0349F, 0.4363F));

		PartDefinition cube_r531 = bone3.addOrReplaceChild("cube_r531", CubeListBuilder.create().texOffs(109, 69).mirror().addBox(-0.5F, -0.5F, -0.475F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.7554F, -0.5075F, -4.1605F, -0.9599F, 0.0349F, 0.4363F));

		PartDefinition cube_r532 = bone3.addOrReplaceChild("cube_r532", CubeListBuilder.create().texOffs(80, 74).mirror().addBox(-0.5F, -2.0F, -1.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(0.4804F, 0.3137F, -1.3603F, 0.0524F, 0.0349F, 0.4363F));

		PartDefinition cube_r533 = bone3.addOrReplaceChild("cube_r533", CubeListBuilder.create().texOffs(65, 111).mirror().addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(1.2376F, -1.4555F, -3.12F, 0.3927F, 0.0349F, 0.4363F));

		PartDefinition cube_r534 = bone3.addOrReplaceChild("cube_r534", CubeListBuilder.create().texOffs(106, 7).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.5179F, 0.2189F, -1.534F, -0.7505F, 0.0349F, 0.4363F));

		PartDefinition cube_r535 = bone3.addOrReplaceChild("cube_r535", CubeListBuilder.create().texOffs(12, 89).mirror().addBox(-0.3001F, -2.5686F, -4.4487F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.6684F, 0.7797F, 1.279F, 2.9919F, -0.0448F, 0.0754F));

		PartDefinition cube_r536 = bone3.addOrReplaceChild("cube_r536", CubeListBuilder.create().texOffs(28, 89).mirror().addBox(-0.3001F, -3.7875F, -5.4704F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.6684F, 0.7797F, 1.279F, -2.9858F, -0.0448F, 0.0754F));

		PartDefinition cube_r537 = bone3.addOrReplaceChild("cube_r537", CubeListBuilder.create().texOffs(106, 4).mirror().addBox(-0.3001F, -5.7402F, 0.0449F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.6684F, 0.7797F, 1.279F, -1.9386F, -0.0448F, 0.0754F));

		PartDefinition cube_r538 = bone3.addOrReplaceChild("cube_r538", CubeListBuilder.create().texOffs(66, 0).mirror().addBox(-0.3001F, -1.0449F, -4.7652F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.6684F, 0.7797F, 1.279F, 2.7738F, -0.0448F, 0.0754F));

		PartDefinition cube_r539 = bone3.addOrReplaceChild("cube_r539", CubeListBuilder.create().texOffs(7, 84).mirror().addBox(-0.5F, -0.5568F, -2.0495F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.6684F, 0.7797F, 1.279F, 2.5135F, 0.0316F, 0.0148F));

		PartDefinition cube_r540 = bone3.addOrReplaceChild("cube_r540", CubeListBuilder.create().texOffs(102, 32).mirror().addBox(-0.5F, -1.0F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(0.6593F, 0.8616F, 2.0185F, 0.1571F, 0.0349F, 0.0F));

		PartDefinition cube_r541 = bone3.addOrReplaceChild("cube_r541", CubeListBuilder.create().texOffs(65, 39).mirror().addBox(-0.5F, -0.2F, -2.4F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.6212F, 0.9861F, 0.9263F, 0.8116F, 0.0349F, 0.0F));

		PartDefinition cube_r542 = bone3.addOrReplaceChild("cube_r542", CubeListBuilder.create().texOffs(64, 21).mirror().addBox(-0.5F, -3.1F, -0.325F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.008F)).mirror(false), PartPose.offsetAndRotation(0.5887F, 3.2056F, -0.0029F, 0.1134F, 0.0349F, 0.0F));

		PartDefinition cube_r543 = bone3.addOrReplaceChild("cube_r543", CubeListBuilder.create().texOffs(15, 101).mirror().addBox(-0.4893F, -0.1798F, 0.0475F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.4949F, 3.0564F, -1.5981F, 0.742F, 0.0114F, 0.033F));

		PartDefinition cube_r544 = bone3.addOrReplaceChild("cube_r544", CubeListBuilder.create().texOffs(9, 74).mirror().addBox(0.0389F, -1.179F, -10.6494F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.7199F, 1.7564F, -2.1731F, 2.2191F, -0.049F, 0.1309F));

		PartDefinition cube_r545 = bone3.addOrReplaceChild("cube_r545", CubeListBuilder.create().texOffs(0, 88).mirror().addBox(0.0389F, 2.7345F, -10.6114F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.7199F, 1.7564F, -2.1731F, 1.87F, -0.049F, 0.1309F));

		PartDefinition cube_r546 = bone3.addOrReplaceChild("cube_r546", CubeListBuilder.create().texOffs(111, 16).mirror().addBox(0.0389F, 6.8064F, -6.7658F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.086F)).mirror(false), PartPose.offsetAndRotation(0.6199F, 2.3564F, -1.5731F, 1.5646F, -0.049F, 0.1309F));

		PartDefinition cube_r547 = bone3.addOrReplaceChild("cube_r547", CubeListBuilder.create().texOffs(104, 104).mirror().addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(-0.1983F, 9.9012F, 5.7091F, -0.4426F, -0.049F, 0.1309F));

		PartDefinition cube_r548 = bone3.addOrReplaceChild("cube_r548", CubeListBuilder.create().texOffs(105, 43).mirror().addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(-0.2649F, 10.5702F, 5.2756F, 0.9973F, -0.049F, 0.1309F));

		PartDefinition cube_r549 = bone3.addOrReplaceChild("cube_r549", CubeListBuilder.create().texOffs(30, 105).mirror().addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(-0.3016F, 11.0802F, 4.6603F, 2.2627F, -0.049F, 0.1309F));

		PartDefinition cube_r550 = bone3.addOrReplaceChild("cube_r550", CubeListBuilder.create().texOffs(74, 105).mirror().addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(-0.3001F, 11.3517F, 3.9078F, -2.7987F, -0.049F, 0.1309F));

		PartDefinition cube_r551 = bone3.addOrReplaceChild("cube_r551", CubeListBuilder.create().texOffs(69, 105).mirror().addBox(0.0389F, -11.3197F, 1.0781F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.086F)).mirror(false), PartPose.offsetAndRotation(0.7199F, 1.7564F, -2.1731F, -2.406F, -0.049F, 0.1309F));

		PartDefinition cube_r552 = bone3.addOrReplaceChild("cube_r552", CubeListBuilder.create().texOffs(109, 66).mirror().addBox(0.0389F, -4.1093F, -9.7706F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.6199F, 2.3564F, -1.5731F, 2.7427F, -0.049F, 0.1309F));

		PartDefinition cube_r553 = bone3.addOrReplaceChild("cube_r553", CubeListBuilder.create().texOffs(83, 94).mirror().addBox(0.0389F, -3.6542F, -9.7413F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.6199F, 2.3564F, -1.5731F, 2.5594F, -0.049F, 0.1309F));

		PartDefinition cube_r554 = bone3.addOrReplaceChild("cube_r554", CubeListBuilder.create().texOffs(87, 72).mirror().addBox(0.0389F, 8.2768F, 1.6654F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(0.6199F, 2.3564F, -1.5731F, 0.465F, -0.049F, 0.1309F));

		PartDefinition cube_r555 = bone3.addOrReplaceChild("cube_r555", CubeListBuilder.create().texOffs(109, 63).mirror().addBox(0.0389F, 4.2398F, -8.1415F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.6199F, 2.3564F, -1.5731F, 1.6868F, -0.049F, 0.1309F));

		PartDefinition cube_r556 = bone3.addOrReplaceChild("cube_r556", CubeListBuilder.create().texOffs(54, 95).mirror().addBox(-0.5F, -1.5F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.0467F, 9.4822F, 3.1172F, 1.0154F, -0.0612F, 0.0622F));

		PartDefinition cube_r557 = bone3.addOrReplaceChild("cube_r557", CubeListBuilder.create().texOffs(20, 102).mirror().addBox(-0.3577F, 5.332F, -1.2993F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.094F)).mirror(false), PartPose.offsetAndRotation(0.4949F, 3.7564F, -0.6981F, 0.6663F, -0.0612F, 0.0622F));

		PartDefinition cube_r558 = bone3.addOrReplaceChild("cube_r558", CubeListBuilder.create().texOffs(94, 74).mirror().addBox(-0.3577F, 2.6178F, -0.5096F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false)
				.texOffs(94, 69).mirror().addBox(-0.3577F, 2.6178F, -0.7096F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.4949F, 3.7564F, -0.6981F, 0.5616F, -0.0612F, 0.0622F));

		PartDefinition cube_r559 = bone3.addOrReplaceChild("cube_r559", CubeListBuilder.create().texOffs(92, 39).mirror().addBox(-0.4976F, -0.0434F, -0.2732F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.4949F, 3.7564F, -0.6981F, 0.4103F, 0.0079F, 0.034F));

		PartDefinition cube_r560 = bone3.addOrReplaceChild("cube_r560", CubeListBuilder.create().texOffs(83, 47).mirror().addBox(-0.4976F, -1.0889F, 0.1147F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(0.4949F, 3.7564F, -0.6981F, 0.323F, 0.0079F, 0.034F));

		PartDefinition cube_r561 = bone3.addOrReplaceChild("cube_r561", CubeListBuilder.create().texOffs(75, 8).mirror().addBox(-0.5F, -2.85F, -0.85F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5639F, 2.8966F, -0.7132F, 0.0262F, 0.0349F, 0.0F));

		PartDefinition cube_r562 = bone3.addOrReplaceChild("cube_r562", CubeListBuilder.create().texOffs(80, 69).mirror().addBox(-0.0003F, -2.0655F, -1.9211F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1018F, 0.0856F, 0.3707F, 0.0698F, 0.0349F, 0.4363F));

		PartDefinition cube_r563 = bone3.addOrReplaceChild("cube_r563", CubeListBuilder.create().texOffs(109, 60).mirror().addBox(-0.9061F, 3.4085F, 1.6441F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(1.947F, -1.727F, 0.3707F, 0.8265F, -0.064F, 0.437F));

		PartDefinition cube_r564 = bone3.addOrReplaceChild("cube_r564", CubeListBuilder.create().texOffs(101, 90).mirror().addBox(-0.9061F, 3.4503F, -0.9062F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.017F)).mirror(false), PartPose.offsetAndRotation(1.947F, -1.727F, 0.3707F, 1.3501F, -0.064F, 0.437F));

		PartDefinition cube_r565 = bone3.addOrReplaceChild("cube_r565", CubeListBuilder.create().texOffs(96, 7).mirror().addBox(-0.906F, 0.2709F, -3.1148F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(1.947F, -1.727F, 0.3707F, 2.1355F, -0.064F, 0.437F));

		PartDefinition cube_r566 = bone3.addOrReplaceChild("cube_r566", CubeListBuilder.create().texOffs(101, 8).mirror().addBox(-0.9061F, 1.7544F, -1.9291F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.947F, -1.727F, 0.3707F, 1.6119F, -0.064F, 0.437F));

		PartDefinition cube_r567 = bone3.addOrReplaceChild("cube_r567", CubeListBuilder.create().texOffs(87, 68).mirror().addBox(-0.9061F, 1.3316F, -0.2456F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false)
				.texOffs(71, 74).mirror().addBox(-0.9061F, 0.3467F, -0.6507F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(1.947F, -1.727F, 0.3707F, 0.0848F, -0.064F, 0.437F));

		PartDefinition cube_r568 = bone3.addOrReplaceChild("cube_r568", CubeListBuilder.create().texOffs(51, 87).mirror().addBox(-0.9061F, -0.073F, 2.3188F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.013F)).mirror(false), PartPose.offsetAndRotation(1.947F, -1.727F, 0.3707F, -0.0985F, -0.064F, 0.437F));

		return LayerDefinition.create(meshdefinition, 116, 116);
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