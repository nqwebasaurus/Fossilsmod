package fossils.fossils.client.blockentity.model.daurlong;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class DaurlongFossilModel extends SkullModelBase {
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
	private final ModelPart neck3;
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

	public DaurlongFossilModel(ModelPart root) {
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
		this.neck3 = this.neck6.getChild("neck3");
		this.Head = this.neck3.getChild("Head");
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

		PartDefinition root = fossil.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, -23.875F, 12.0F));

		PartDefinition Hips = root.addOrReplaceChild("Hips", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -9.0167F, -6.3566F, 0.2941F, 0.0F, 0.0F));

		PartDefinition cube_r1 = Hips.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -2.9971F, 0.0F, 4.0F, 3.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 11.1525F, -6.7898F, -0.0635F, 0.0F, 0.0F));

		PartDefinition cube_r2 = Hips.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(16, 111).addBox(0.0F, -0.915F, -0.051F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8298F, 1.0353F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r3 = Hips.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(86, 110).addBox(0.0F, -1.3F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8556F, -1.0156F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r4 = Hips.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(83, 110).addBox(0.0F, -4.3F, -3.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(0, 22).addBox(-0.5F, -2.8F, -4.5F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 1.9702F, 0.4353F, -0.0175F, 0.0F, 0.0F));

		PartDefinition Bodymiddle = Hips.addOrReplaceChild("Bodymiddle", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.01F, -0.3678F, -3.6167F, -0.0987F, -0.0868F, 0.0086F));

		PartDefinition cube_r5 = Bodymiddle.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(25, 0).addBox(-4.0F, -3.0F, 0.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.01F, 11.8558F, -6.0205F, 0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r6 = Bodymiddle.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(109, 105).mirror().addBox(-3.2375F, -1.8712F, -0.5599F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0568F, -2.9079F, 0.0056F, 0.3212F, -1.4982F));

		PartDefinition cube_r7 = Bodymiddle.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(97, 94).mirror().addBox(-2.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0568F, -2.9079F, 0.1744F, 0.2711F, -0.9342F));

		PartDefinition cube_r8 = Bodymiddle.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(35, 110).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0568F, -2.9079F, 0.271F, 0.1408F, -0.4711F));

		PartDefinition cube_r9 = Bodymiddle.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(40, 110).mirror().addBox(-1.8817F, -0.4515F, -0.5598F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0568F, -0.8079F, 0.012F, 0.1541F, -1.237F));

		PartDefinition cube_r10 = Bodymiddle.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(110, 54).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0568F, -0.8079F, 0.075F, 0.1081F, -0.7638F));

		PartDefinition cube_r11 = Bodymiddle.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(110, 54).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0568F, -0.8079F, 0.075F, -0.1081F, 0.7638F));

		PartDefinition cube_r12 = Bodymiddle.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(40, 110).addBox(0.8817F, -0.4515F, -0.5598F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0568F, -0.8079F, 0.012F, -0.1541F, 1.237F));

		PartDefinition cube_r13 = Bodymiddle.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(35, 110).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0568F, -2.9079F, 0.271F, -0.1408F, 0.4711F));

		PartDefinition cube_r14 = Bodymiddle.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(97, 94).addBox(0.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0568F, -2.9079F, 0.1744F, -0.2711F, 0.9342F));

		PartDefinition cube_r15 = Bodymiddle.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(109, 105).addBox(2.2375F, -1.8712F, -0.5599F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0568F, -2.9079F, 0.0056F, -0.3212F, 1.4982F));

		PartDefinition cube_r16 = Bodymiddle.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(30, 71).addBox(-0.49F, -2.5F, 2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.1892F, -5.8242F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r17 = Bodymiddle.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(26, 110).addBox(0.01F, -1.6592F, -0.1729F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2961F, -1.2479F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r18 = Bodymiddle.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(23, 110).addBox(0.01F, -1.4814F, -0.0939F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3386F, -3.357F, 0.0436F, 0.0F, 0.0F));

		PartDefinition body = Bodymiddle.addOrReplaceChild("body", CubeListBuilder.create().texOffs(23, 57).addBox(0.01F, -1.7793F, -2.0269F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0392F, -3.4242F, 0.0526F, -0.0871F, -0.0046F));

		PartDefinition cube_r19 = body.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(17, 29).addBox(-2.0F, -2.2301F, -3.0849F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 10.8253F, -4.063F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r20 = body.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(79, 59).mirror().addBox(-5.2375F, -1.8712F, -0.5598F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.3837F, 0.003F, 0.2863F, -1.499F));

		PartDefinition cube_r21 = body.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(57, 6).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.3837F, 0.153F, 0.243F, -0.9397F));

		PartDefinition cube_r22 = body.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(66, 14).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.3837F, 0.2396F, 0.1249F, -0.4752F));

		PartDefinition cube_r23 = body.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(91, 83).mirror().addBox(-4.2375F, -1.8712F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.4838F, 0.0004F, 0.2515F, -1.4997F));

		PartDefinition cube_r24 = body.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(94, 21).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.4838F, 0.1319F, 0.2148F, -0.9444F));

		PartDefinition cube_r25 = body.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(39, 85).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.4838F, 0.2084F, 0.1088F, -0.4788F));

		PartDefinition cube_r26 = body.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(39, 85).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.4838F, 0.2084F, -0.1088F, 0.4788F));

		PartDefinition cube_r27 = body.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(94, 21).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.4838F, 0.1319F, -0.2148F, 0.9444F));

		PartDefinition cube_r28 = body.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(91, 83).addBox(2.2375F, -1.8712F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.4838F, 0.0004F, -0.2515F, 1.4997F));

		PartDefinition cube_r29 = body.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(66, 14).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.3837F, 0.2396F, -0.1249F, 0.4752F));

		PartDefinition cube_r30 = body.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(57, 6).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.3837F, 0.153F, -0.243F, 0.9397F));

		PartDefinition cube_r31 = body.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(79, 59).addBox(2.2375F, -1.8712F, -0.5598F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.3837F, 0.003F, -0.2863F, 1.499F));

		PartDefinition cube_r32 = body.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(0, 53).addBox(-0.49F, -2.5F, -1.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.15F, -2.4F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r33 = body.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(28, 45).addBox(0.01F, -1.3961F, -0.023F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2F, -4.0F, 0.0175F, 0.0F, 0.0F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1981F, -3.9083F, 0.1048F, 0.0434F, 0.0046F));

		PartDefinition cube_r34 = body2.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(25, 8).mirror().addBox(-7.2375F, -1.8712F, -0.5598F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.3838F, -0.0036F, 0.3395F, -1.4499F));

		PartDefinition cube_r35 = body2.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(94, 23).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.3838F, 0.177F, 0.2913F, -0.8822F));

		PartDefinition cube_r36 = body2.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(105, 91).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.3838F, 0.2824F, 0.1577F, -0.418F));

		PartDefinition cube_r37 = body2.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(49, 42).mirror().addBox(-6.2375F, -1.8712F, -0.5598F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.3838F, -0.0299F, 0.2553F, -1.4425F));

		PartDefinition cube_r38 = body2.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(108, 86).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.3838F, 0.1963F, 0.1359F, -0.4155F));

		PartDefinition cube_r39 = body2.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(94, 25).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.3838F, 0.1084F, 0.2335F, -0.8849F));

		PartDefinition cube_r40 = body2.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(94, 25).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.3838F, 0.1084F, -0.2335F, 0.8849F));

		PartDefinition cube_r41 = body2.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(108, 86).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.3838F, 0.1963F, -0.1359F, 0.4155F));

		PartDefinition cube_r42 = body2.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(49, 42).addBox(2.2375F, -1.8712F, -0.5598F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.3838F, -0.0299F, -0.2553F, 1.4425F));

		PartDefinition cube_r43 = body2.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(105, 91).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.3838F, 0.2824F, -0.1577F, 0.418F));

		PartDefinition cube_r44 = body2.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(94, 23).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.3838F, 0.177F, -0.2913F, 0.8822F));

		PartDefinition cube_r45 = body2.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(25, 8).addBox(2.2375F, -1.8712F, -0.5598F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.3838F, -0.0036F, -0.3395F, 1.4499F));

		PartDefinition cube_r46 = body2.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(15, 45).addBox(-0.49F, -2.5F, -2.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.15F, -2.4F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r47 = body2.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(43, 92).addBox(0.01F, -1.2513F, -0.0921F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.328F, -1.9347F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r48 = body2.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(75, 82).addBox(0.01F, -1.6F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.1535F, -3.5038F, 0.0698F, 0.0F, 0.0F));

		PartDefinition Bodyfront = body2.addOrReplaceChild("Bodyfront", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.3689F, -4.884F, 0.2298F, 0.085F, 0.0199F));

		PartDefinition cube_r49 = Bodyfront.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(110, 88).addBox(0.01F, -1.2039F, -0.0354F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4971F, -0.9229F, -0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r50 = Bodyfront.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(20, 110).addBox(0.01F, -1.0818F, -0.0391F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4971F, -2.9229F, 0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r51 = Bodyfront.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(10, 110).addBox(0.01F, -1.1018F, -0.0314F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2971F, -4.9229F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r52 = Bodyfront.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(25, 10).mirror().addBox(-4.0F, 0.0F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.2811F, 8.5371F, -3.2722F, 0.6554F, 0.7238F, 0.7602F));

		PartDefinition cube_r53 = Bodyfront.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(70, 61).mirror().addBox(-3.5F, 0.0F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.2811F, 8.5371F, -3.2722F, 0.6006F, 0.3602F, 1.087F));

		PartDefinition cube_r54 = Bodyfront.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(38, 16).mirror().addBox(-5.2F, 0.0F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.1577F, 8.7217F, -3.5856F, 0.6768F, 0.9859F, 0.8274F));

		PartDefinition cube_r55 = Bodyfront.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(96, 87).mirror().addBox(-2.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0559F, -2.4615F, 0.1007F, 0.2107F, -0.8663F));

		PartDefinition cube_r56 = Bodyfront.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(38, 18).mirror().addBox(-7.2375F, -1.8712F, -0.5599F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0559F, -2.4615F, -0.0241F, 0.2319F, -1.4208F));

		PartDefinition cube_r57 = Bodyfront.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(78, 109).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0559F, -2.4615F, 0.1791F, 0.1189F, -0.3974F));

		PartDefinition cube_r58 = Bodyfront.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(71, 54).mirror().addBox(-6.2375F, -1.8712F, -0.5599F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.1191F, -4.4865F, 0.0253F, 0.3795F, -1.4702F));

		PartDefinition cube_r59 = Bodyfront.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(97, 59).mirror().addBox(-2.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.1191F, -4.4865F, 0.2234F, 0.3104F, -0.8989F));

		PartDefinition cube_r60 = Bodyfront.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(109, 93).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.1191F, -4.4865F, 0.3312F, 0.1551F, -0.441F));

		PartDefinition cube_r61 = Bodyfront.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(53, 14).mirror().addBox(-7.2375F, -1.8712F, -0.5599F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0559F, -0.4615F, -0.0321F, 0.1802F, -1.4224F));

		PartDefinition cube_r62 = Bodyfront.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(98, 83).mirror().addBox(-2.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0559F, -0.4615F, 0.0663F, 0.1707F, -0.8728F));

		PartDefinition cube_r63 = Bodyfront.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(110, 71).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0559F, -0.4615F, 0.1306F, 0.0985F, -0.4027F));

		PartDefinition cube_r64 = Bodyfront.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(109, 93).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.1191F, -4.4865F, 0.3312F, -0.1551F, 0.441F));

		PartDefinition cube_r65 = Bodyfront.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(97, 59).addBox(0.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.1191F, -4.4865F, 0.2234F, -0.3104F, 0.8989F));

		PartDefinition cube_r66 = Bodyfront.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(71, 54).addBox(2.2375F, -1.8712F, -0.5599F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.1191F, -4.4865F, 0.0253F, -0.3795F, 1.4702F));

		PartDefinition cube_r67 = Bodyfront.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(110, 71).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0559F, -0.4615F, 0.1306F, -0.0985F, 0.4027F));

		PartDefinition cube_r68 = Bodyfront.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(98, 83).addBox(0.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0559F, -0.4615F, 0.0663F, -0.1707F, 0.8728F));

		PartDefinition cube_r69 = Bodyfront.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(53, 14).addBox(2.2375F, -1.8712F, -0.5599F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0559F, -0.4615F, -0.0321F, -0.1802F, 1.4224F));

		PartDefinition cube_r70 = Bodyfront.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(78, 109).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0559F, -2.4615F, 0.1791F, -0.1189F, 0.3974F));

		PartDefinition cube_r71 = Bodyfront.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(38, 18).addBox(2.2375F, -1.8712F, -0.5599F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0559F, -2.4615F, -0.0241F, -0.2319F, 1.4208F));

		PartDefinition cube_r72 = Bodyfront.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(96, 87).addBox(0.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0559F, -2.4615F, 0.1007F, -0.2107F, 0.8663F));

		PartDefinition cube_r73 = Bodyfront.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(38, 16).addBox(0.2F, 0.0F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1777F, 8.7217F, -3.5856F, 0.6768F, -0.9859F, -0.8274F));

		PartDefinition cube_r74 = Bodyfront.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(70, 61).addBox(-0.5F, 0.0F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3011F, 8.5371F, -3.2722F, 0.6006F, -0.3602F, -1.087F));

		PartDefinition cube_r75 = Bodyfront.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(25, 10).addBox(-1.0F, 0.0F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3011F, 8.5371F, -3.2722F, 0.6554F, -0.7238F, -0.7602F));

		PartDefinition cube_r76 = Bodyfront.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(36, 20).addBox(-0.49F, -0.75F, -4.8F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.2029F, -1.1229F, 0.0524F, 0.0F, 0.0F));

		PartDefinition Neckbase = Bodyfront.addOrReplaceChild("Neckbase", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1334F, -6.0157F, 0.245F, 0.0F, 0.0F));

		PartDefinition cube_r77 = Neckbase.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(75, 109).addBox(0.01F, -1.025F, -0.8F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4338F, -0.093F, -0.1403F, 0.0F, 0.0F));

		PartDefinition cube_r78 = Neckbase.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(14, 86).mirror().addBox(0.0F, -1.0F, -0.175F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(-0.99F, 9.0652F, -0.2576F, -0.6007F, -0.2175F, 0.1468F));

		PartDefinition cube_r79 = Neckbase.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(81, 61).mirror().addBox(-5.2375F, -1.8712F, -0.5599F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.2017F, -0.4429F, 0.1537F, 0.255F, -1.5251F));

		PartDefinition cube_r80 = Neckbase.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(96, 85).mirror().addBox(-2.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.2017F, -0.4429F, 0.2624F, 0.1404F, -0.9852F));

		PartDefinition cube_r81 = Neckbase.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(109, 12).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.2017F, -0.4429F, 0.2911F, -0.0145F, -0.5388F));

		PartDefinition cube_r82 = Neckbase.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(109, 12).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.2017F, -0.4429F, 0.2911F, 0.0145F, 0.5388F));

		PartDefinition cube_r83 = Neckbase.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(96, 85).addBox(0.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.2017F, -0.4429F, 0.2624F, -0.1404F, 0.9852F));

		PartDefinition cube_r84 = Neckbase.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(81, 61).addBox(2.2375F, -1.8712F, -0.5599F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.2017F, -0.4429F, 0.1537F, -0.255F, 1.5251F));

		PartDefinition cube_r85 = Neckbase.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(10, 93).addBox(0.01F, -1.0F, -0.2F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.7866F, -2.5173F, -0.2967F, 0.0F, 0.0F));

		PartDefinition cube_r86 = Neckbase.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(14, 86).addBox(-1.0F, -1.0F, -0.175F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(1.01F, 9.0652F, -0.2576F, -0.6007F, 0.2175F, -0.1468F));

		PartDefinition cube_r87 = Neckbase.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(77, 63).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 9.0652F, -0.2576F, -0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r88 = Neckbase.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(60, 42).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 7.0002F, -2.4337F, -0.7592F, 0.0F, 0.0F));

		PartDefinition cube_r89 = Neckbase.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(9, 76).addBox(-1.0F, -4.1018F, 1.8298F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 4.4622F, -6.6583F, -1.2217F, 0.0F, 0.0F));

		PartDefinition cube_r90 = Neckbase.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(71, 29).addBox(-0.49F, -1.0987F, 2.4368F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2314F, -5.2422F, -0.1745F, 0.0F, 0.0F));

		PartDefinition neck = Neckbase.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.0606F, -2.8419F, -0.4815F, 0.0774F, -0.0404F));

		PartDefinition cube_r91 = neck.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(28, 49).addBox(0.01F, -1.182F, -1.2524F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, -0.2172F, -0.6879F, 0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r92 = neck.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(54, 78).mirror().addBox(-0.0056F, -0.5394F, -0.0594F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0851F, -1.8967F, -0.3221F, -0.1304F, -0.0115F));

		PartDefinition cube_r93 = neck.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(54, 78).addBox(0.0056F, -0.5394F, -0.0594F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0851F, -1.8967F, -0.3221F, 0.1304F, 0.0115F));

		PartDefinition cube_r94 = neck.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(54, 68).addBox(-0.49F, -0.682F, -2.2524F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, -0.2172F, -0.6879F, -0.0175F, 0.0F, 0.0F));

		PartDefinition Neckmiddle = neck.addOrReplaceChild("Neckmiddle", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0367F, -2.9298F, -0.4947F, 0.154F, -0.0825F));

		PartDefinition cube_r95 = Neckmiddle.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(18, 76).addBox(0.01F, -1.0829F, -1.4025F, 0.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F))
				.texOffs(68, 64).addBox(-0.49F, -0.6828F, -2.4025F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, -0.204F, -0.6155F, 0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r96 = Neckmiddle.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(94, 27).mirror().addBox(0.0152F, -0.4037F, 0.0518F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.1981F, -2.2378F, 0.0007F, -0.1304F, -0.0115F));

		PartDefinition cube_r97 = Neckmiddle.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(94, 27).addBox(-0.0152F, -0.4037F, 0.0518F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.1981F, -2.2378F, 0.0007F, 0.1304F, 0.0115F));

		PartDefinition neck2 = Neckmiddle.addOrReplaceChild("neck2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.4072F, -3.1119F, -0.6222F, 0.1782F, -0.1265F));

		PartDefinition cube_r98 = neck2.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(51, 84).addBox(0.0F, -0.525F, 0.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, -0.091F, -2.1311F, 0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r99 = neck2.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(21, 69).addBox(-0.49F, -0.6F, -2.9F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, -0.2772F, -0.1148F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r100 = neck2.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(94, 31).mirror().addBox(0.0233F, -0.7767F, 0.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.9951F, -1.802F, 0.3149F, -0.1304F, -0.0115F));

		PartDefinition cube_r101 = neck2.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(94, 31).addBox(-0.0233F, -0.7767F, 0.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.9951F, -1.802F, 0.3149F, 0.1304F, 0.0115F));

		PartDefinition neck5 = neck2.addOrReplaceChild("neck5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.4207F, -3.0613F, 0.264F, 0.1264F, 0.0341F));

		PartDefinition cube_r102 = neck5.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(47, 88).addBox(0.0F, -0.625F, -1.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(58, 87).addBox(0.0F, -0.725F, 1.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.014F, 0.7967F, -1.7935F, 0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r103 = neck5.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(68, 69).addBox(-0.49F, -0.6F, -2.9F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.004F, 0.6105F, 0.2228F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r104 = neck5.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(94, 35).mirror().addBox(0.0233F, -0.9767F, 1.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(94, 39).mirror().addBox(-0.1897F, -0.7279F, -0.4706F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.494F, 1.8828F, -1.4644F, 0.3149F, -0.1304F, -0.0115F));

		PartDefinition cube_r105 = neck5.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(94, 39).addBox(0.1897F, -0.7279F, -0.4706F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(94, 35).addBox(-0.0233F, -0.9767F, 1.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.514F, 1.8828F, -1.4644F, 0.3149F, 0.1304F, 0.0115F));

		PartDefinition neck6 = neck5.addOrReplaceChild("neck6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.275F, -2.625F, 0.4013F, 0.2013F, 0.0846F));

		PartDefinition cube_r106 = neck6.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(111, 20).addBox(0.0F, -0.625F, 0.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.014F, 0.7967F, -1.8685F, 0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r107 = neck6.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(58, 90).addBox(-0.49F, -0.6F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.004F, 0.6105F, 0.1478F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r108 = neck6.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(94, 43).mirror().addBox(0.0233F, -0.8767F, 0.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.494F, 1.8828F, -1.5394F, 0.3149F, -0.1304F, -0.0115F));

		PartDefinition cube_r109 = neck6.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(94, 43).addBox(-0.0233F, -0.8767F, 0.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.514F, 1.8828F, -1.5394F, 0.3149F, 0.1304F, 0.0115F));

		PartDefinition neck3 = neck6.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.8417F, -1.8281F, 0.5323F, 0.0F, 0.0F));

		PartDefinition cube_r110 = neck3.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(106, 23).addBox(-0.49F, -0.6F, 0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.004F, 1.0731F, -0.7103F, 0.4451F, 0.0F, 0.0F));

		PartDefinition Head = neck3.addOrReplaceChild("Head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.01F, 0.7389F, -0.3024F, -0.7995F, 0.2163F, -0.2173F));

		PartDefinition cube_r111 = Head.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(60, 47).addBox(-1.5F, -0.475F, -1.075F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.004F, -0.19F, -1.4149F, -2.5918F, 0.0F, 0.0F));

		PartDefinition cube_r112 = Head.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(0, 59).addBox(-1.5F, 0.075F, -1.075F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.004F, -0.19F, -1.4149F, -1.6319F, 0.0F, 0.0F));

		PartDefinition cube_r113 = Head.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(49, 36).addBox(-1.5F, -0.5F, -2.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.014F)), PartPose.offsetAndRotation(0.004F, -0.2181F, -1.844F, 0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r114 = Head.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(73, 25).addBox(-1.5F, -1.2F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.004F, 0.1781F, -0.5405F, -0.3229F, 0.0F, 0.0F));

		PartDefinition cube_r115 = Head.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(70, 79).addBox(-1.5F, -2.0F, -0.3F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.004F, 2.2391F, -0.8857F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r116 = Head.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(61, 79).addBox(-1.5F, -0.7966F, 0.1244F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 1.5552F, -0.8847F, 2.2864F, 0.0F, 0.0F));

		PartDefinition cube_r117 = Head.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(64, 24).addBox(-1.5F, 0.0193F, 0.806F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5552F, -0.8847F, -2.5569F, 0.0F, 0.0F));

		PartDefinition cube_r118 = Head.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(51, 22).addBox(-1.5F, -0.0045F, -1.9954F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 1.6552F, -2.8847F, -0.8988F, 0.0F, 0.0F));

		PartDefinition cube_r119 = Head.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(71, 10).addBox(-1.5F, -2.0046F, -0.9946F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.2292F, -3.585F, 0.8814F, 0.0F, 0.0F));

		PartDefinition cube_r120 = Head.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(63, 99).addBox(-0.5F, -1.85F, -0.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.004F, 6.341F, -10.5294F, -0.733F, 0.0F, 0.0F));

		PartDefinition cube_r121 = Head.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(40, 107).addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.004F, 7.0187F, -10.7047F, -1.8239F, 0.0F, 0.0F));

		PartDefinition cube_r122 = Head.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(88, 71).addBox(-0.5F, 0.4102F, -1.8486F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F))
				.texOffs(82, 67).addBox(-0.5F, -0.1898F, -1.8486F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.004F, 8.0439F, -9.9717F, -2.522F, 0.0F, 0.0F));

		PartDefinition cube_r123 = Head.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(71, 5).addBox(-0.5F, -0.0405F, 1.4534F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.004F, 6.5439F, -10.5717F, 0.8901F, 0.0F, 0.0F));

		PartDefinition cube_r124 = Head.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(94, 13).addBox(-0.5F, -0.05F, -1.35F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F))
				.texOffs(93, 0).addBox(-0.5F, -0.05F, -0.95F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.004F, -2.386F, -2.5799F, 0.2705F, 0.0F, 0.0F));

		PartDefinition cube_r125 = Head.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(52, 91).addBox(-0.5F, 0.0128F, -0.9962F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.004F, 1.6715F, -5.8046F, -0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r126 = Head.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(54, 73).addBox(-1.5F, -2.9872F, 0.0038F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.004F, 0.3054F, -6.1707F, -2.0944F, 0.0F, 0.0F));

		PartDefinition cube_r127 = Head.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(47, 51).addBox(-1.5F, 0.0128F, 0.0038F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.004F, -0.4879F, -5.5619F, -0.6545F, 0.0F, 0.0F));

		PartDefinition cube_r128 = Head.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(30, 76).addBox(-1.5F, 0.0128F, -0.9962F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.004F, -1.1307F, -4.7959F, 0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r129 = Head.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(62, 38).addBox(-1.5F, -0.0872F, -1.9962F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.004F, -2.2621F, -3.5231F, 0.7854F, 0.0F, 0.0F));

		PartDefinition cube_r130 = Head.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(77, 0).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.004F, -2.0816F, -3.8938F, 0.8727F, 0.0F, 0.0F));

		PartDefinition cube_r131 = Head.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(25, 104).addBox(-0.5F, -0.9082F, 0.1661F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.004F, -2.6003F, -2.477F, -1.5359F, 0.0F, 0.0F));

		PartDefinition cube_r132 = Head.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(79, 56).addBox(-1.5F, -0.5F, -0.8F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.004F, -1.3121F, -0.4273F, 2.3911F, 0.0F, 0.0F));

		PartDefinition cube_r133 = Head.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(18, 79).addBox(-1.5F, -0.8F, -0.875F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.004F, -1.767F, -0.4575F, 1.1257F, 0.0F, 0.0F));

		PartDefinition cube_r134 = Head.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(61, 82).addBox(-0.5F, -0.4F, -0.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.004F, -1.5175F, -2.6857F, 0.2531F, 0.0F, 0.0F));

		PartDefinition Lowerjawbase = Head.addOrReplaceChild("Lowerjawbase", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.2939F, -0.4507F, 1.1781F, 0.0F, 0.0F));

		PartDefinition cube_r135 = Lowerjawbase.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(80, 43).mirror().addBox(0.1478F, -1.3424F, -1.5222F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)).mirror(false)
				.texOffs(80, 43).addBox(2.3602F, -1.3424F, -1.5222F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(-1.754F, 1.1644F, -0.2135F, 0.3229F, 0.0F, 0.0F));

		PartDefinition cube_r136 = Lowerjawbase.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(80, 47).mirror().addBox(-0.6319F, 0.2218F, 2.2107F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.004F, 1.6946F, -3.4149F, 0.2806F, -0.1565F, 0.0384F));

		PartDefinition cube_r137 = Lowerjawbase.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(81, 74).mirror().addBox(-0.6319F, -0.3327F, 0.9481F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.004F, 1.6946F, -3.4149F, 0.0624F, -0.1565F, 0.0384F));

		PartDefinition cube_r138 = Lowerjawbase.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(14, 82).mirror().addBox(-0.3146F, -0.7301F, -0.3529F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.004F, 1.6946F, -3.4149F, -0.2467F, -0.4178F, 0.0208F));

		PartDefinition cube_r139 = Lowerjawbase.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(101, 77).mirror().addBox(0.1478F, 1.7258F, -0.9519F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.209F)).mirror(false)
				.texOffs(101, 77).addBox(2.3602F, 1.7258F, -0.9519F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.209F)), PartPose.offsetAndRotation(-1.754F, 1.1644F, -0.2135F, -1.4268F, 0.0F, 0.0F));

		PartDefinition cube_r140 = Lowerjawbase.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(101, 80).mirror().addBox(0.1478F, 2.2416F, -1.1034F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false)
				.texOffs(101, 80).addBox(2.3602F, 2.2416F, -1.1034F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(-1.754F, 1.1644F, -0.2135F, -1.3657F, 0.0F, 0.0F));

		PartDefinition cube_r141 = Lowerjawbase.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(5, 102).mirror().addBox(-0.2522F, 0.9488F, -0.3656F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false), PartPose.offsetAndRotation(-1.354F, 1.1644F, -3.2135F, -1.6537F, -0.1222F, 0.0F));

		PartDefinition cube_r142 = Lowerjawbase.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(102, 8).mirror().addBox(-0.2522F, 0.3883F, -0.4064F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false), PartPose.offsetAndRotation(-1.354F, 1.1644F, -3.2135F, -1.6188F, -0.1222F, 0.0F));

		PartDefinition cube_r143 = Lowerjawbase.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(15, 102).mirror().addBox(-0.2522F, -0.5113F, -0.1659F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false), PartPose.offsetAndRotation(-1.354F, 1.1644F, -3.2135F, -3.0587F, -0.1222F, 0.0F));

		PartDefinition cube_r144 = Lowerjawbase.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(57, 94).mirror().addBox(-0.8247F, -0.454F, -0.5442F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false), PartPose.offsetAndRotation(-0.554F, 1.1644F, -4.9135F, -1.7628F, -0.2182F, 0.0F));

		PartDefinition cube_r145 = Lowerjawbase.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(65, 90).mirror().addBox(-0.8247F, -0.3938F, -1.0384F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.205F)).mirror(false), PartPose.offsetAndRotation(-0.554F, 1.1644F, -4.9135F, -1.693F, -0.2182F, 0.0F));

		PartDefinition cube_r146 = Lowerjawbase.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(95, 55).mirror().addBox(-0.2522F, 0.0343F, -0.6776F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.354F, 1.1644F, -3.2135F, -1.741F, -0.1222F, 0.0F));

		PartDefinition cube_r147 = Lowerjawbase.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(49, 102).mirror().addBox(0.1478F, 1.1851F, -0.8599F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false)
				.texOffs(49, 102).addBox(2.3602F, 1.1851F, -0.8599F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(-1.754F, 1.1644F, -0.2135F, -1.4748F, 0.0F, 0.0F));

		PartDefinition cube_r148 = Lowerjawbase.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(62, 95).mirror().addBox(0.1478F, -0.7741F, 0.1382F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false)
				.texOffs(62, 95).addBox(2.3602F, -0.7741F, 0.1382F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(-1.754F, 1.1644F, -0.2135F, 1.6057F, 0.0F, 0.0F));

		PartDefinition cube_r149 = Lowerjawbase.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(82, 20).mirror().addBox(0.1478F, -1.9344F, -3.2805F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)).mirror(false)
				.texOffs(82, 20).addBox(2.3602F, -1.9344F, -3.2805F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(-1.754F, 1.1644F, -0.2135F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r150 = Lowerjawbase.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(102, 96).mirror().addBox(-0.2522F, -1.8045F, -0.8626F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.199F)).mirror(false), PartPose.offsetAndRotation(-1.354F, 1.1644F, -3.2135F, 0.0393F, -0.1222F, 0.0F));

		PartDefinition cube_r151 = Lowerjawbase.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(82, 24).mirror().addBox(-0.2522F, -1.3438F, -1.9053F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-1.354F, 1.1644F, -3.2135F, -0.048F, -0.1222F, 0.0F));

		PartDefinition cube_r152 = Lowerjawbase.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(103, 0).mirror().addBox(-0.2522F, 0.2412F, -1.8748F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false)
				.texOffs(108, 83).mirror().addBox(-0.2522F, 0.8412F, -1.8748F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-1.354F, 1.1644F, -3.2135F, -1.4006F, -0.1222F, 0.0F));

		PartDefinition cube_r153 = Lowerjawbase.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(0, 70).mirror().addBox(-0.8247F, -1.5702F, -2.5697F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-0.554F, 1.1644F, -4.9135F, -0.0393F, -0.2182F, 0.0F));

		PartDefinition cube_r154 = Lowerjawbase.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(67, 95).mirror().addBox(-0.3567F, -3.2452F, -6.5002F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.554F, 1.1644F, -4.9135F, 0.0175F, -0.0611F, 0.0F));

		PartDefinition cube_r155 = Lowerjawbase.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(95, 71).mirror().addBox(-0.3788F, -1.4186F, -6.1789F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(72, 95).mirror().addBox(-0.3788F, -1.4186F, -5.3789F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(77, 95).mirror().addBox(-0.3788F, -1.3186F, -4.5789F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.554F, 1.1644F, -4.9135F, -0.3058F, -0.0598F, 0.0133F));

		PartDefinition cube_r156 = Lowerjawbase.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(82, 95).mirror().addBox(-0.3788F, -1.7021F, -3.7126F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.554F, 1.1644F, -4.9135F, -0.2185F, -0.0598F, 0.0133F));

		PartDefinition cube_r157 = Lowerjawbase.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(82, 51).mirror().addBox(-0.4533F, -1.288F, -4.1222F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.554F, 1.1644F, -4.9135F, -0.1487F, -0.0598F, 0.0133F));

		PartDefinition cube_r158 = Lowerjawbase.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(70, 56).mirror().addBox(-0.4533F, -0.7674F, -6.1579F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.554F, 1.1644F, -4.9135F, -0.2883F, -0.0598F, 0.0133F));

		PartDefinition cube_r159 = Lowerjawbase.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(54, 103).mirror().addBox(-0.4311F, 5.3235F, -1.5162F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.554F, 1.1644F, -4.9135F, -1.7366F, -0.0611F, 0.0F));

		PartDefinition cube_r160 = Lowerjawbase.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(59, 103).mirror().addBox(-0.4061F, -2.8208F, -6.465F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.195F)).mirror(false), PartPose.offsetAndRotation(-0.554F, 1.1644F, -4.9135F, 0.0524F, -0.0611F, 0.0F));

		PartDefinition cube_r161 = Lowerjawbase.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(103, 61).mirror().addBox(-0.4311F, 1.9512F, -6.1785F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.554F, 1.1644F, -4.9135F, -0.6894F, -0.0611F, 0.0F));

		PartDefinition cube_r162 = Lowerjawbase.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(87, 95).mirror().addBox(-0.4311F, 4.2101F, -0.102F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-0.554F, 1.1644F, -4.9135F, -1.9111F, -0.0611F, 0.0F));

		PartDefinition cube_r163 = Lowerjawbase.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(64, 103).mirror().addBox(-0.45F, -0.8126F, 3.757F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.554F, 1.1644F, -4.9135F, 2.8271F, -0.0598F, 0.0133F));

		PartDefinition cube_r164 = Lowerjawbase.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(95, 90).mirror().addBox(-0.45F, -4.2053F, -0.5073F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.194F)).mirror(false), PartPose.offsetAndRotation(-0.554F, 1.1644F, -4.9135F, 1.3305F, -0.0598F, 0.0133F));

		PartDefinition cube_r165 = Lowerjawbase.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(69, 103).mirror().addBox(-0.3842F, -0.9746F, -1.6287F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)).mirror(false), PartPose.offsetAndRotation(-1.354F, 1.1644F, -3.2135F, 0.0087F, -0.1222F, 0.0F));

		PartDefinition cube_r166 = Lowerjawbase.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(74, 103).mirror().addBox(-0.3842F, 0.1668F, -1.1401F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.304F)).mirror(false)
				.texOffs(79, 103).mirror().addBox(-0.3842F, 0.0168F, -1.1401F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)).mirror(false), PartPose.offsetAndRotation(-1.354F, 1.1644F, -3.2135F, -1.3875F, -0.1222F, 0.0F));

		PartDefinition cube_r167 = Lowerjawbase.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(84, 103).mirror().addBox(-0.3842F, -0.9275F, -0.9422F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.304F)).mirror(false), PartPose.offsetAndRotation(-1.354F, 1.1644F, -3.2135F, -0.2531F, -0.1222F, 0.0F));

		PartDefinition cube_r168 = Lowerjawbase.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(103, 85).mirror().addBox(0.0158F, -3.3074F, -1.6338F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)).mirror(false)
				.texOffs(103, 85).addBox(2.4922F, -3.3074F, -1.6338F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)), PartPose.offsetAndRotation(-1.754F, 1.1644F, -0.2135F, 1.0559F, 0.0F, 0.0F));

		PartDefinition cube_r169 = Lowerjawbase.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(103, 99).mirror().addBox(-0.3842F, -0.6004F, -0.1967F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)).mirror(false), PartPose.offsetAndRotation(-1.354F, 1.1644F, -3.2135F, 1.7977F, -0.1222F, 0.0F));

		PartDefinition cube_r170 = Lowerjawbase.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(103, 102).mirror().addBox(-0.3842F, -0.2358F, -0.0036F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)).mirror(false), PartPose.offsetAndRotation(-1.354F, 1.1644F, -3.2135F, -3.0456F, -0.1222F, 0.0F));

		PartDefinition cube_r171 = Lowerjawbase.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(104, 3).mirror().addBox(-0.3842F, 0.3834F, -0.6492F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)).mirror(false), PartPose.offsetAndRotation(-1.354F, 1.1644F, -3.2135F, -1.6406F, -0.1222F, 0.0F));

		PartDefinition cube_r172 = Lowerjawbase.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(10, 104).mirror().addBox(-0.3842F, -0.3909F, 0.6316F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-1.354F, 1.1644F, -3.2135F, 3.0194F, -0.1222F, 0.0F));

		PartDefinition cube_r173 = Lowerjawbase.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(104, 11).mirror().addBox(0.1478F, -1.7625F, -2.1326F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false)
				.texOffs(104, 11).addBox(2.3602F, -1.7625F, -2.1326F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(-1.754F, 1.1644F, -0.2135F, 0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r174 = Lowerjawbase.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(101, 51).mirror().addBox(0.1478F, -2.041F, 0.5808F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(70, 109).mirror().addBox(0.1478F, -0.641F, 0.5808F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(70, 109).addBox(2.3602F, -0.641F, 0.5808F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(101, 51).addBox(2.3602F, -2.041F, 0.5808F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.754F, 1.1644F, -0.2135F, 1.3963F, 0.0F, 0.0F));

		PartDefinition cube_r175 = Lowerjawbase.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(0, 79).mirror().addBox(0.1478F, -0.0775F, 1.2273F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.19F)).mirror(false)
				.texOffs(0, 79).addBox(2.3602F, -0.0775F, 1.2273F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.19F)), PartPose.offsetAndRotation(-1.754F, 1.1644F, -0.2135F, -3.0543F, 0.0F, 0.0F));

		PartDefinition cube_r176 = Lowerjawbase.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(20, 104).mirror().addBox(0.1478F, 0.4595F, -0.3072F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false)
				.texOffs(20, 104).addBox(2.3602F, 0.4595F, -0.3072F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(-1.754F, 1.1644F, -0.2135F, 2.5307F, 0.0F, 0.0F));

		PartDefinition cube_r177 = Lowerjawbase.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(70, 90).mirror().addBox(0.1478F, -2.4243F, 0.4993F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false)
				.texOffs(70, 90).addBox(2.3602F, -2.4243F, 0.4993F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(-1.754F, 1.1644F, -0.2135F, 1.6144F, 0.0F, 0.0F));

		PartDefinition cube_r178 = Lowerjawbase.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(68, 99).mirror().addBox(-0.8247F, 1.1307F, -0.4741F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false), PartPose.offsetAndRotation(-0.554F, 1.1644F, -4.9135F, -1.8151F, -0.2182F, 0.0F));

		PartDefinition cube_r179 = Lowerjawbase.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(30, 108).mirror().addBox(0.1478F, 0.0402F, 0.5655F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false)
				.texOffs(30, 108).addBox(2.3602F, 0.0402F, 0.5655F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(-1.754F, 1.1644F, -0.2135F, -2.9147F, 0.0F, 0.0F));

		PartDefinition cube_r180 = Lowerjawbase.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(45, 108).mirror().addBox(0.1478F, -0.9416F, 0.106F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false)
				.texOffs(45, 108).addBox(2.3602F, -0.9416F, 0.106F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(-1.754F, 1.1644F, -0.2135F, 1.885F, 0.0F, 0.0F));

		PartDefinition cube_r181 = Lowerjawbase.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(108, 61).mirror().addBox(0.1478F, -1.0925F, -0.3677F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false)
				.texOffs(108, 61).addBox(2.3602F, -1.0925F, -0.3677F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(-1.754F, 1.1644F, -0.2135F, 0.2269F, 0.0F, 0.0F));

		PartDefinition cube_r182 = Lowerjawbase.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(73, 99).mirror().addBox(-0.5443F, -1.5957F, -2.9311F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.554F, 1.1644F, -4.9135F, -0.2194F, -0.1296F, 0.0134F));

		PartDefinition cube_r183 = Lowerjawbase.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(10, 104).addBox(-0.6158F, -0.3909F, 0.6316F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(1.354F, 1.1644F, -3.2135F, 3.0194F, 0.1222F, 0.0F));

		PartDefinition cube_r184 = Lowerjawbase.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(104, 3).addBox(-0.6158F, 0.3834F, -0.6492F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)), PartPose.offsetAndRotation(1.354F, 1.1644F, -3.2135F, -1.6406F, 0.1222F, 0.0F));

		PartDefinition cube_r185 = Lowerjawbase.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(103, 102).addBox(-0.6158F, -0.2358F, -0.0036F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)), PartPose.offsetAndRotation(1.354F, 1.1644F, -3.2135F, -3.0456F, 0.1222F, 0.0F));

		PartDefinition cube_r186 = Lowerjawbase.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(103, 99).addBox(-0.6158F, -0.6004F, -0.1967F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)), PartPose.offsetAndRotation(1.354F, 1.1644F, -3.2135F, 1.7977F, 0.1222F, 0.0F));

		PartDefinition cube_r187 = Lowerjawbase.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(84, 103).addBox(-0.6158F, -0.9275F, -0.9422F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.304F)), PartPose.offsetAndRotation(1.354F, 1.1644F, -3.2135F, -0.2531F, 0.1222F, 0.0F));

		PartDefinition cube_r188 = Lowerjawbase.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(79, 103).addBox(-0.6158F, 0.0168F, -1.1401F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F))
				.texOffs(74, 103).addBox(-0.6158F, 0.1668F, -1.1401F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.304F)), PartPose.offsetAndRotation(1.354F, 1.1644F, -3.2135F, -1.3875F, 0.1222F, 0.0F));

		PartDefinition cube_r189 = Lowerjawbase.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(69, 103).addBox(-0.6158F, -0.9746F, -1.6287F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)), PartPose.offsetAndRotation(1.354F, 1.1644F, -3.2135F, 0.0087F, 0.1222F, 0.0F));

		PartDefinition cube_r190 = Lowerjawbase.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(95, 90).addBox(-0.55F, -4.2053F, -0.5073F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.194F)), PartPose.offsetAndRotation(0.554F, 1.1644F, -4.9135F, 1.3305F, 0.0598F, -0.0133F));

		PartDefinition cube_r191 = Lowerjawbase.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(64, 103).addBox(-0.55F, -0.8126F, 3.757F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.554F, 1.1644F, -4.9135F, 2.8271F, 0.0598F, -0.0133F));

		PartDefinition cube_r192 = Lowerjawbase.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(87, 95).addBox(-0.5689F, 4.2101F, -0.102F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.554F, 1.1644F, -4.9135F, -1.9111F, 0.0611F, 0.0F));

		PartDefinition cube_r193 = Lowerjawbase.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(103, 61).addBox(-0.5689F, 1.9512F, -6.1785F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.554F, 1.1644F, -4.9135F, -0.6894F, 0.0611F, 0.0F));

		PartDefinition cube_r194 = Lowerjawbase.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(59, 103).addBox(-0.5939F, -2.8208F, -6.465F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.195F)), PartPose.offsetAndRotation(0.554F, 1.1644F, -4.9135F, 0.0524F, 0.0611F, 0.0F));

		PartDefinition cube_r195 = Lowerjawbase.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(54, 103).addBox(-0.5689F, 5.3235F, -1.5162F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.554F, 1.1644F, -4.9135F, -1.7366F, 0.0611F, 0.0F));

		PartDefinition cube_r196 = Lowerjawbase.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(70, 56).addBox(-0.5467F, -0.7674F, -6.1579F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.554F, 1.1644F, -4.9135F, -0.2883F, 0.0598F, -0.0133F));

		PartDefinition cube_r197 = Lowerjawbase.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(82, 51).addBox(-0.5467F, -1.288F, -4.1222F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.554F, 1.1644F, -4.9135F, -0.1487F, 0.0598F, -0.0133F));

		PartDefinition cube_r198 = Lowerjawbase.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(73, 99).addBox(-0.4557F, -1.5957F, -2.9311F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.554F, 1.1644F, -4.9135F, -0.2194F, 0.1296F, -0.0134F));

		PartDefinition cube_r199 = Lowerjawbase.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(82, 95).addBox(-0.6212F, -1.7021F, -3.7126F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.554F, 1.1644F, -4.9135F, -0.2185F, 0.0598F, -0.0133F));

		PartDefinition cube_r200 = Lowerjawbase.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(77, 95).addBox(-0.6212F, -1.3186F, -4.5789F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(72, 95).addBox(-0.6212F, -1.4186F, -5.3789F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(95, 71).addBox(-0.6212F, -1.4186F, -6.1789F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.554F, 1.1644F, -4.9135F, -0.3058F, 0.0598F, -0.0133F));

		PartDefinition cube_r201 = Lowerjawbase.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(67, 95).addBox(-0.6433F, -3.2452F, -6.5002F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.554F, 1.1644F, -4.9135F, 0.0175F, 0.0611F, 0.0F));

		PartDefinition cube_r202 = Lowerjawbase.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(0, 70).addBox(-0.1753F, -1.5702F, -2.5697F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.554F, 1.1644F, -4.9135F, -0.0393F, 0.2182F, 0.0F));

		PartDefinition cube_r203 = Lowerjawbase.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(108, 83).addBox(-0.7478F, 0.8412F, -1.8748F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F))
				.texOffs(103, 0).addBox(-0.7478F, 0.2412F, -1.8748F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(1.354F, 1.1644F, -3.2135F, -1.4006F, 0.1222F, 0.0F));

		PartDefinition cube_r204 = Lowerjawbase.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(82, 24).addBox(-0.7478F, -1.3438F, -1.9053F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(1.354F, 1.1644F, -3.2135F, -0.048F, 0.1222F, 0.0F));

		PartDefinition cube_r205 = Lowerjawbase.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(102, 96).addBox(-0.7478F, -1.8045F, -0.8626F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.199F)), PartPose.offsetAndRotation(1.354F, 1.1644F, -3.2135F, 0.0393F, 0.1222F, 0.0F));

		PartDefinition cube_r206 = Lowerjawbase.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(95, 55).addBox(-0.7478F, 0.0343F, -0.6776F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.354F, 1.1644F, -3.2135F, -1.741F, 0.1222F, 0.0F));

		PartDefinition cube_r207 = Lowerjawbase.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(65, 90).addBox(-0.1753F, -0.3938F, -1.0384F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.205F)), PartPose.offsetAndRotation(0.554F, 1.1644F, -4.9135F, -1.693F, 0.2182F, 0.0F));

		PartDefinition cube_r208 = Lowerjawbase.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(68, 99).addBox(-0.1753F, 1.1307F, -0.4741F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(0.554F, 1.1644F, -4.9135F, -1.8151F, 0.2182F, 0.0F));

		PartDefinition cube_r209 = Lowerjawbase.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(57, 94).addBox(-0.1753F, -0.454F, -0.5442F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(0.554F, 1.1644F, -4.9135F, -1.7628F, 0.2182F, 0.0F));

		PartDefinition cube_r210 = Lowerjawbase.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(15, 102).addBox(-0.7478F, -0.5113F, -0.1659F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(1.354F, 1.1644F, -3.2135F, -3.0587F, 0.1222F, 0.0F));

		PartDefinition cube_r211 = Lowerjawbase.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(102, 8).addBox(-0.7478F, 0.3883F, -0.4064F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(1.354F, 1.1644F, -3.2135F, -1.6188F, 0.1222F, 0.0F));

		PartDefinition cube_r212 = Lowerjawbase.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(5, 102).addBox(-0.7478F, 0.9488F, -0.3656F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(1.354F, 1.1644F, -3.2135F, -1.6537F, 0.1222F, 0.0F));

		PartDefinition cube_r213 = Lowerjawbase.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(14, 82).addBox(-0.6854F, -0.7301F, -0.3529F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.004F, 1.6946F, -3.4149F, -0.2467F, 0.4178F, -0.0208F));

		PartDefinition cube_r214 = Lowerjawbase.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(81, 74).addBox(-0.3681F, -0.3327F, 0.9481F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.004F, 1.6946F, -3.4149F, 0.0624F, 0.1565F, -0.0384F));

		PartDefinition cube_r215 = Lowerjawbase.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(80, 47).addBox(-0.3681F, 0.2218F, 2.2107F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.004F, 1.6946F, -3.4149F, 0.2806F, 0.1565F, -0.0384F));

		PartDefinition leftFace = Head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3F, 0.0967F, -1.7986F, 0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r216 = leftFace.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(71, 15).addBox(-0.1132F, -1.6108F, -2.3942F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.004F, 1.7674F, -6.1932F, 0.0965F, 0.0872F, 0.0549F));

		PartDefinition cube_r217 = leftFace.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(86, 0).addBox(-0.7708F, -1.6348F, -2.6074F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.804F, 2.6674F, -7.0932F, -0.2449F, 0.0663F, -0.0234F));

		PartDefinition cube_r218 = leftFace.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(96, 79).addBox(-0.7708F, -0.0055F, -0.9958F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.804F, 2.6674F, -7.0932F, -1.6848F, 0.0663F, -0.0234F));

		PartDefinition cube_r219 = leftFace.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(106, 20).addBox(-0.0383F, -0.9904F, -0.8335F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F))
				.texOffs(21, 85).addBox(-0.0632F, -0.4906F, -1.8353F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0797F, 1.9327F, -9.0834F, -0.1996F, -0.0035F, -0.0583F));

		PartDefinition cube_r220 = leftFace.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(96, 75).addBox(0.1396F, -1.0926F, -0.8574F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.004F, 1.7674F, -6.1932F, 0.0175F, 0.1745F, 0.0F));

		PartDefinition cube_r221 = leftFace.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(85, 9).addBox(0.0543F, -0.6075F, -0.1007F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.0797F, 1.9327F, -9.0834F, 1.8666F, -0.0001F, -0.0213F));

		PartDefinition cube_r222 = leftFace.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(85, 107).addBox(0.0358F, -1.3792F, 0.8406F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.0797F, 1.9327F, -9.0834F, 1.7349F, -0.0074F, -0.0009F));

		PartDefinition cube_r223 = leftFace.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(106, 17).addBox(0.0358F, -2.239F, -0.9875F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.0797F, 1.9327F, -9.0834F, 0.7313F, -0.0074F, -0.0009F));

		PartDefinition cube_r224 = leftFace.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(7, 85).addBox(0.0358F, -0.9309F, -2.2577F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(-0.0797F, 1.9327F, -9.0834F, -0.0977F, -0.0074F, -0.0009F));

		PartDefinition cube_r225 = leftFace.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(96, 66).addBox(0.0645F, 0.1937F, -0.6333F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(-0.0797F, 1.9327F, -9.0834F, -1.5005F, 0.0005F, -0.0409F));

		PartDefinition cube_r226 = leftFace.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(106, 14).addBox(-0.0855F, 0.5819F, -0.9013F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.0797F, 1.9327F, -9.0834F, -1.4132F, 0.0005F, -0.0409F));

		PartDefinition cube_r227 = leftFace.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(23, 63).addBox(-0.5F, -1.05F, -0.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.4023F, 1.0781F, -8.7565F, 0.3487F, 0.0692F, -0.0091F));

		PartDefinition cube_r228 = leftFace.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(40, 62).addBox(-0.7712F, -2.4333F, -1.6414F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.804F, 2.6674F, -7.0932F, 0.087F, 0.0692F, -0.0091F));

		PartDefinition cube_r229 = leftFace.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(0, 75).addBox(-1.4701F, -0.5F, -0.9786F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.5027F, -1.5725F, -4.2089F, 0.8142F, 0.9906F, 0.6076F));

		PartDefinition cube_r230 = leftFace.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(84, 82).addBox(-0.1036F, -0.5F, -1.2536F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.5027F, -1.5725F, -4.2089F, 0.4918F, 0.5659F, 0.1623F));

		PartDefinition cube_r231 = leftFace.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(62, 32).addBox(0.0522F, -2.4921F, 0.4609F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.004F, 1.7674F, -6.1932F, 0.4393F, 0.261F, 0.0624F));

		PartDefinition cube_r232 = leftFace.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(104, 105).addBox(0.2417F, 0.6753F, -0.3132F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.208F)), PartPose.offsetAndRotation(-0.0797F, 1.9327F, -9.0834F, -2.7745F, 0.0311F, -0.0629F));

		PartDefinition cube_r233 = leftFace.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(99, 105).addBox(0.2417F, 0.4314F, -1.5774F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.0797F, 1.9327F, -9.0834F, -1.3783F, 0.0311F, -0.0629F));

		PartDefinition cube_r234 = leftFace.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(105, 88).addBox(0.2417F, 0.2517F, -1.8073F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.208F)), PartPose.offsetAndRotation(-0.0797F, 1.9327F, -9.0834F, -1.1776F, 0.0311F, -0.0629F));

		PartDefinition cube_r235 = leftFace.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(105, 71).addBox(0.2417F, -0.0111F, -1.6715F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(-0.0797F, 1.9327F, -9.0834F, -1.3957F, 0.0311F, -0.0629F));

		PartDefinition cube_r236 = leftFace.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(105, 68).addBox(0.1103F, -3.0571F, -1.1681F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.221F, 1.4674F, -7.0932F, -1.6317F, 0.2705F, 0.0436F));

		PartDefinition cube_r237 = leftFace.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(105, 58).addBox(0.1103F, -0.2707F, -3.4348F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.221F, 1.4674F, -7.0932F, -2.7837F, 0.2705F, 0.0436F));

		PartDefinition cube_r238 = leftFace.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(60, 109).addBox(0.1103F, -2.9689F, -1.7484F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.221F, 1.4674F, -7.0932F, -1.8237F, 0.2705F, 0.0436F));

		PartDefinition cube_r239 = leftFace.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(105, 55).addBox(0.1103F, 0.9017F, -3.2564F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.221F, 1.4674F, -7.0932F, -2.9582F, 0.2705F, 0.0436F));

		PartDefinition cube_r240 = leftFace.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(15, 108).addBox(0.1103F, -0.2799F, 0.1291F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F))
				.texOffs(45, 105).addBox(0.1103F, 1.1201F, 0.1291F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.221F, 1.4674F, -7.0932F, 1.536F, 0.2705F, 0.0436F));

		PartDefinition cube_r241 = leftFace.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(30, 105).addBox(-0.5F, -0.6F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F))
				.texOffs(15, 105).addBox(-0.5F, 0.2F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.8147F, 0.4691F, -5.7865F, 2.4523F, 0.2705F, 0.0436F));

		PartDefinition cube_r242 = leftFace.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(5, 108).addBox(-0.5F, -0.5447F, 0.3062F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.1049F, 2.5853F, -4.7751F, 0.3142F, 0.2967F, 0.0F));

		PartDefinition cube_r243 = leftFace.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(5, 105).addBox(-0.5F, -0.3504F, -0.4935F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.1299F, 2.5853F, -4.7751F, 0.1833F, 0.2967F, 0.0F));

		PartDefinition cube_r244 = leftFace.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(0, 105).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.9337F, 2.877F, -5.5024F, 0.181F, 0.2538F, -0.0082F));

		PartDefinition cube_r245 = leftFace.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(96, 51).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.763F, 2.6295F, -6.2981F, 0.1865F, 0.1985F, 0.0243F));

		PartDefinition cube_r246 = leftFace.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(48, 96).addBox(-1.1179F, 0.6978F, 3.1299F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(96, 47).addBox(-1.1179F, 0.6978F, 2.3299F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(43, 96).addBox(-1.1179F, 0.3978F, 1.5299F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.004F, 1.7674F, -10.9932F, 0.1833F, 0.0698F, 0.0F));

		PartDefinition cube_r247 = leftFace.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(29, 96).addBox(0.0964F, -0.6482F, -1.0389F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.0797F, 1.9327F, -9.0834F, 0.1833F, 0.0F, -0.0349F));

		PartDefinition cube_r248 = leftFace.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(24, 96).addBox(0.073F, -1.2482F, -1.8491F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.0797F, 1.9327F, -9.0834F, 0.1833F, -0.0172F, -0.0381F));

		PartDefinition cube_r249 = leftFace.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(75, 90).addBox(0.1641F, -1.9184F, 2.1606F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.004F, 1.7674F, -6.1932F, 0.2708F, 0.2269F, 0.0449F));

		PartDefinition cube_r250 = leftFace.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(90, 107).addBox(0.0876F, -1.3311F, -2.8007F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.004F, 1.7674F, -6.1932F, -2.7838F, 0.2618F, 0.0436F));

		PartDefinition cube_r251 = leftFace.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(7, 89).addBox(0.0876F, -2.0045F, -1.0018F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.004F, 1.7674F, -6.1932F, -1.3875F, 0.2618F, 0.0436F));

		PartDefinition cube_r252 = leftFace.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(96, 17).addBox(0.0876F, -1.0931F, 0.0877F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.004F, 1.7674F, -6.1932F, 0.096F, 0.2618F, 0.0436F));

		PartDefinition cube_r253 = leftFace.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(84, 78).addBox(-0.2825F, -1.8415F, -1.6485F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(1.2665F, -0.9052F, -2.062F, 1.9286F, 0.0F, 0.0F));

		PartDefinition cube_r254 = leftFace.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(44, 84).addBox(-0.2825F, -0.3932F, -0.164F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(1.2665F, -0.9052F, -2.062F, -3.0456F, 0.0F, 0.0F));

		PartDefinition cube_r255 = leftFace.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(94, 104).addBox(-0.2825F, 0.6259F, 0.0844F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.2665F, -0.9052F, -2.062F, -2.3038F, 0.0F, 0.0F));

		PartDefinition cube_r256 = leftFace.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(94, 4).addBox(-0.2825F, -1.6314F, 0.2017F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.2665F, -0.9052F, -2.062F, -2.7838F, 0.0F, 0.0F));

		PartDefinition cube_r257 = leftFace.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(0, 84).addBox(-0.2825F, -0.692F, -1.5728F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(1.2665F, -0.9052F, -2.062F, 2.0595F, 0.0F, 0.0F));

		PartDefinition cube_r258 = leftFace.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(104, 93).addBox(-0.2825F, 0.5746F, -0.2913F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.2665F, -0.9052F, -2.062F, 0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r259 = leftFace.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(89, 104).addBox(-0.2825F, -0.7543F, 0.6772F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(1.2665F, -0.9052F, -2.062F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r260 = leftFace.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(104, 42).addBox(-0.2825F, -1.7084F, -0.3313F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.2665F, -0.9052F, -2.062F, -1.309F, 0.0F, 0.0F));

		PartDefinition cube_r261 = leftFace.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(54, 83).addBox(-0.2825F, -0.3699F, -1.6894F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.2665F, -0.9052F, -2.062F, -2.618F, 0.0F, 0.0F));

		PartDefinition cube_r262 = leftFace.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(40, 104).addBox(-0.2825F, 0.664F, -0.7439F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.2665F, -0.9052F, -2.062F, 2.7489F, 0.0F, 0.0F));

		PartDefinition cube_r263 = leftFace.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(104, 39).addBox(-0.2825F, -0.1849F, 0.5142F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.2665F, -0.9052F, -2.062F, 1.7017F, 0.0F, 0.0F));

		PartDefinition cube_r264 = leftFace.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(104, 36).addBox(-0.2825F, -1.4616F, -0.473F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.2665F, -0.9052F, -2.062F, 0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r265 = leftFace.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(68, 82).addBox(-0.2825F, -0.0596F, -1.4977F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.2665F, -0.9052F, -2.062F, -0.9599F, 0.0F, 0.0F));

		PartDefinition cube_r266 = leftFace.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(82, 71).addBox(-0.3925F, -0.6503F, -0.5411F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(21, 82).addBox(-0.7175F, -0.6503F, -0.5411F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.3F)), PartPose.offsetAndRotation(1.2665F, -0.9052F, -2.062F, -1.2305F, 0.0F, 0.0F));

		PartDefinition cube_r267 = leftFace.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(93, 62).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(1.524F, -0.7982F, 0.8594F, -0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r268 = leftFace.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(65, 109).addBox(-0.5F, 0.2F, 0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(101, 74).addBox(-0.5F, -0.2F, 0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F))
				.texOffs(101, 65).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.524F, -1.155F, 0.3771F, -0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r269 = leftFace.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(35, 104).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.524F, -0.6727F, 0.0202F, -0.637F, 0.0F, 0.0F));

		PartDefinition cube_r270 = leftFace.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(104, 33).addBox(-0.5F, -0.8F, -1.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(104, 30).addBox(-0.5F, -0.8F, -0.825F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.524F, 0.4916F, -0.2701F, -1.8151F, 0.0F, 0.0F));

		PartDefinition cube_r271 = leftFace.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(108, 0).addBox(-0.5F, -0.2F, 0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.524F, 0.2717F, 1.0534F, 2.4609F, 0.0F, 0.0F));

		PartDefinition cube_r272 = leftFace.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(0, 108).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.524F, 0.2717F, 1.0284F, 2.4609F, 0.0F, 0.0F));

		PartDefinition cube_r273 = leftFace.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(107, 96).addBox(-0.5F, -0.575F, -1.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(104, 27).addBox(-0.5F, -0.575F, -0.575F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.524F, 0.5267F, 0.0394F, -2.5133F, 0.0F, 0.0F));

		PartDefinition cube_r274 = leftFace.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(80, 16).addBox(-0.5F, -1.075F, -0.325F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.304F, -1.1165F, 1.2051F, 0.009F, -0.3634F, 0.28F));

		PartDefinition cube_r275 = leftFace.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(10, 96).addBox(-0.5F, -1.1791F, -0.6501F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(1.504F, 1.3573F, 0.1955F, 0.829F, 0.0F, 0.0F));

		PartDefinition cube_r276 = leftFace.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(92, 95).addBox(-0.5F, -1.0598F, -0.2186F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.209F)), PartPose.offsetAndRotation(1.504F, 1.3573F, 0.1955F, 0.2531F, 0.0F, 0.0F));

		PartDefinition rightFace = Head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offsetAndRotation(0.3F, 0.0967F, -1.7986F, 0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r277 = rightFace.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(71, 15).mirror().addBox(-0.8868F, -1.6108F, -2.3942F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-0.004F, 1.7674F, -6.1932F, 0.0965F, -0.0872F, -0.0549F));

		PartDefinition cube_r278 = rightFace.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(86, 0).mirror().addBox(-0.2292F, -1.6348F, -2.6074F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.804F, 2.6674F, -7.0932F, -0.2449F, -0.0663F, 0.0234F));

		PartDefinition cube_r279 = rightFace.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(96, 79).mirror().addBox(-0.2292F, -0.0055F, -0.9958F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.804F, 2.6674F, -7.0932F, -1.6848F, -0.0663F, 0.0234F));

		PartDefinition cube_r280 = rightFace.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(106, 20).mirror().addBox(-0.9617F, -0.9904F, -0.8335F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false)
				.texOffs(21, 85).mirror().addBox(-0.9368F, -0.4906F, -1.8353F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0797F, 1.9327F, -9.0834F, -0.1996F, 0.0035F, 0.0583F));

		PartDefinition cube_r281 = rightFace.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(96, 75).mirror().addBox(-1.1396F, -1.0926F, -0.8574F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.004F, 1.7674F, -6.1932F, 0.0175F, -0.1745F, 0.0F));

		PartDefinition cube_r282 = rightFace.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(85, 9).mirror().addBox(-1.0543F, -0.6075F, -0.1007F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(0.0797F, 1.9327F, -9.0834F, 1.8666F, 0.0001F, 0.0213F));

		PartDefinition cube_r283 = rightFace.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(85, 107).mirror().addBox(-1.0358F, -1.3792F, 0.8406F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(0.0797F, 1.9327F, -9.0834F, 1.7349F, 0.0074F, 0.0009F));

		PartDefinition cube_r284 = rightFace.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(106, 17).mirror().addBox(-1.0358F, -2.239F, -0.9875F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(0.0797F, 1.9327F, -9.0834F, 0.7313F, 0.0074F, 0.0009F));

		PartDefinition cube_r285 = rightFace.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(7, 85).mirror().addBox(-1.0358F, -0.9309F, -2.2577F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(0.0797F, 1.9327F, -9.0834F, -0.0977F, 0.0074F, 0.0009F));

		PartDefinition cube_r286 = rightFace.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(96, 66).mirror().addBox(-1.0645F, 0.1937F, -0.6333F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.154F)).mirror(false), PartPose.offsetAndRotation(0.0797F, 1.9327F, -9.0834F, -1.5005F, -0.0005F, 0.0409F));

		PartDefinition cube_r287 = rightFace.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(106, 14).mirror().addBox(-0.9145F, 0.5819F, -0.9013F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.0797F, 1.9327F, -9.0834F, -1.4132F, -0.0005F, 0.0409F));

		PartDefinition cube_r288 = rightFace.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(23, 63).mirror().addBox(-0.5F, -1.05F, -0.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.4023F, 1.0781F, -8.7565F, 0.3487F, -0.0692F, 0.0091F));

		PartDefinition cube_r289 = rightFace.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(40, 62).mirror().addBox(-0.2288F, -2.4333F, -1.6414F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.804F, 2.6674F, -7.0932F, 0.087F, -0.0692F, 0.0091F));

		PartDefinition cube_r290 = rightFace.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(0, 75).mirror().addBox(-0.5299F, -0.5F, -0.9786F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.5027F, -1.5725F, -4.2089F, 0.8142F, -0.9906F, -0.6076F));

		PartDefinition cube_r291 = rightFace.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(84, 82).mirror().addBox(-0.8964F, -0.5F, -1.2536F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.5027F, -1.5725F, -4.2089F, 0.4918F, -0.5659F, -0.1623F));

		PartDefinition cube_r292 = rightFace.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(62, 32).mirror().addBox(-1.0522F, -2.4921F, 0.4609F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.004F, 1.7674F, -6.1932F, 0.4393F, -0.261F, -0.0624F));

		PartDefinition cube_r293 = rightFace.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(104, 105).mirror().addBox(-1.2417F, 0.6753F, -0.3132F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.208F)).mirror(false), PartPose.offsetAndRotation(0.0797F, 1.9327F, -9.0834F, -2.7745F, -0.0311F, 0.0629F));

		PartDefinition cube_r294 = rightFace.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(99, 105).mirror().addBox(-1.2417F, 0.4314F, -1.5774F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.0797F, 1.9327F, -9.0834F, -1.3783F, -0.0311F, 0.0629F));

		PartDefinition cube_r295 = rightFace.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(105, 88).mirror().addBox(-1.2417F, 0.2517F, -1.8073F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.208F)).mirror(false), PartPose.offsetAndRotation(0.0797F, 1.9327F, -9.0834F, -1.1776F, -0.0311F, 0.0629F));

		PartDefinition cube_r296 = rightFace.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(105, 71).mirror().addBox(-1.2417F, -0.0111F, -1.6715F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(0.0797F, 1.9327F, -9.0834F, -1.3957F, -0.0311F, 0.0629F));

		PartDefinition cube_r297 = rightFace.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(105, 68).mirror().addBox(-1.1103F, -3.0571F, -1.1681F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.221F, 1.4674F, -7.0932F, -1.6317F, -0.2705F, -0.0436F));

		PartDefinition cube_r298 = rightFace.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(105, 58).mirror().addBox(-1.1103F, -0.2707F, -3.4348F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(0.221F, 1.4674F, -7.0932F, -2.7837F, -0.2705F, -0.0436F));

		PartDefinition cube_r299 = rightFace.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(60, 109).mirror().addBox(-1.1103F, -2.9689F, -1.7484F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.221F, 1.4674F, -7.0932F, -1.8237F, -0.2705F, -0.0436F));

		PartDefinition cube_r300 = rightFace.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(105, 55).mirror().addBox(-1.1103F, 0.9017F, -3.2564F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.221F, 1.4674F, -7.0932F, -2.9582F, -0.2705F, -0.0436F));

		PartDefinition cube_r301 = rightFace.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(15, 108).mirror().addBox(-1.1103F, -0.2799F, 0.1291F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false)
				.texOffs(45, 105).mirror().addBox(-1.1103F, 1.1201F, 0.1291F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.221F, 1.4674F, -7.0932F, 1.536F, -0.2705F, -0.0436F));

		PartDefinition cube_r302 = rightFace.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(30, 105).mirror().addBox(-0.5F, -0.6F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F)).mirror(false)
				.texOffs(15, 105).mirror().addBox(-0.5F, 0.2F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.8147F, 0.4691F, -5.7865F, 2.4523F, -0.2705F, -0.0436F));

		PartDefinition cube_r303 = rightFace.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(5, 108).mirror().addBox(-0.5F, -0.5447F, 0.3062F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.1049F, 2.5853F, -4.7751F, 0.3142F, -0.2967F, 0.0F));

		PartDefinition cube_r304 = rightFace.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(5, 105).mirror().addBox(-0.5F, -0.3504F, -0.4935F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.1299F, 2.5853F, -4.7751F, 0.1833F, -0.2967F, 0.0F));

		PartDefinition cube_r305 = rightFace.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(0, 105).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.9337F, 2.877F, -5.5024F, 0.181F, -0.2538F, 0.0082F));

		PartDefinition cube_r306 = rightFace.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(96, 51).mirror().addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.763F, 2.6295F, -6.2981F, 0.1865F, -0.1985F, -0.0243F));

		PartDefinition cube_r307 = rightFace.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(48, 96).mirror().addBox(0.1179F, 0.6978F, 3.1299F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(96, 47).mirror().addBox(0.1179F, 0.6978F, 2.3299F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(43, 96).mirror().addBox(0.1179F, 0.3978F, 1.5299F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.004F, 1.7674F, -10.9932F, 0.1833F, -0.0698F, 0.0F));

		PartDefinition cube_r308 = rightFace.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(29, 96).mirror().addBox(-1.0964F, -0.6482F, -1.0389F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.0797F, 1.9327F, -9.0834F, 0.1833F, 0.0F, 0.0349F));

		PartDefinition cube_r309 = rightFace.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(24, 96).mirror().addBox(-1.073F, -1.2482F, -1.8491F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.0797F, 1.9327F, -9.0834F, 0.1833F, 0.0172F, 0.0381F));

		PartDefinition cube_r310 = rightFace.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(75, 90).mirror().addBox(-1.1641F, -1.9184F, 2.1606F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.004F, 1.7674F, -6.1932F, 0.2708F, -0.2269F, -0.0449F));

		PartDefinition cube_r311 = rightFace.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(90, 107).mirror().addBox(-1.0876F, -1.3311F, -2.8007F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.004F, 1.7674F, -6.1932F, -2.7838F, -0.2618F, -0.0436F));

		PartDefinition cube_r312 = rightFace.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(7, 89).mirror().addBox(-1.0876F, -2.0045F, -1.0018F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.004F, 1.7674F, -6.1932F, -1.3875F, -0.2618F, -0.0436F));

		PartDefinition cube_r313 = rightFace.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(96, 17).mirror().addBox(-1.0876F, -1.0931F, 0.0877F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.004F, 1.7674F, -6.1932F, 0.096F, -0.2618F, -0.0436F));

		PartDefinition cube_r314 = rightFace.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(84, 78).mirror().addBox(-0.7175F, -1.8415F, -1.6485F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.153F)).mirror(false), PartPose.offsetAndRotation(-1.2665F, -0.9052F, -2.062F, 1.9286F, 0.0F, 0.0F));

		PartDefinition cube_r315 = rightFace.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(44, 84).mirror().addBox(-0.7175F, -0.3932F, -0.164F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-1.2665F, -0.9052F, -2.062F, -3.0456F, 0.0F, 0.0F));

		PartDefinition cube_r316 = rightFace.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(94, 104).mirror().addBox(-0.7175F, 0.6259F, 0.0844F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.2665F, -0.9052F, -2.062F, -2.3038F, 0.0F, 0.0F));

		PartDefinition cube_r317 = rightFace.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(94, 4).mirror().addBox(-0.7175F, -1.6314F, 0.2017F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.2665F, -0.9052F, -2.062F, -2.7838F, 0.0F, 0.0F));

		PartDefinition cube_r318 = rightFace.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(0, 84).mirror().addBox(-0.7175F, -0.692F, -1.5728F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.153F)).mirror(false), PartPose.offsetAndRotation(-1.2665F, -0.9052F, -2.062F, 2.0595F, 0.0F, 0.0F));

		PartDefinition cube_r319 = rightFace.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(104, 93).mirror().addBox(-0.7175F, 0.5746F, -0.2913F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.2665F, -0.9052F, -2.062F, 0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r320 = rightFace.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(89, 104).mirror().addBox(-0.7175F, -0.7543F, 0.6772F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)).mirror(false), PartPose.offsetAndRotation(-1.2665F, -0.9052F, -2.062F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r321 = rightFace.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(104, 42).mirror().addBox(-0.7175F, -1.7084F, -0.3313F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.2665F, -0.9052F, -2.062F, -1.309F, 0.0F, 0.0F));

		PartDefinition cube_r322 = rightFace.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(54, 83).mirror().addBox(-0.7175F, -0.3699F, -1.6894F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-1.2665F, -0.9052F, -2.062F, -2.618F, 0.0F, 0.0F));

		PartDefinition cube_r323 = rightFace.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(40, 104).mirror().addBox(-0.7175F, 0.664F, -0.7439F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.2665F, -0.9052F, -2.062F, 2.7489F, 0.0F, 0.0F));

		PartDefinition cube_r324 = rightFace.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(104, 39).mirror().addBox(-0.7175F, -0.1849F, 0.5142F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-1.2665F, -0.9052F, -2.062F, 1.7017F, 0.0F, 0.0F));

		PartDefinition cube_r325 = rightFace.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(104, 36).mirror().addBox(-0.7175F, -1.4616F, -0.473F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.2665F, -0.9052F, -2.062F, 0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r326 = rightFace.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(68, 82).mirror().addBox(-0.7175F, -0.0596F, -1.4977F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.2665F, -0.9052F, -2.062F, -0.9599F, 0.0F, 0.0F));

		PartDefinition cube_r327 = rightFace.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(82, 71).mirror().addBox(-0.6075F, -0.6503F, -0.5411F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(21, 82).mirror().addBox(-0.2825F, -0.6503F, -0.5411F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.3F)).mirror(false), PartPose.offsetAndRotation(-1.2665F, -0.9052F, -2.062F, -1.2305F, 0.0F, 0.0F));

		PartDefinition cube_r328 = rightFace.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(93, 62).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-1.524F, -0.7982F, 0.8594F, -0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r329 = rightFace.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(65, 109).mirror().addBox(-0.5F, 0.2F, 0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(101, 74).mirror().addBox(-0.5F, -0.2F, 0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false)
				.texOffs(101, 65).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.524F, -1.155F, 0.3771F, -0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r330 = rightFace.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(35, 104).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.524F, -0.6727F, 0.0202F, -0.637F, 0.0F, 0.0F));

		PartDefinition cube_r331 = rightFace.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(104, 33).mirror().addBox(-0.5F, -0.8F, -1.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(104, 30).mirror().addBox(-0.5F, -0.8F, -0.825F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.524F, 0.4916F, -0.2701F, -1.8151F, 0.0F, 0.0F));

		PartDefinition cube_r332 = rightFace.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(108, 0).mirror().addBox(-0.5F, -0.2F, 0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.524F, 0.2717F, 1.0534F, 2.4609F, 0.0F, 0.0F));

		PartDefinition cube_r333 = rightFace.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(0, 108).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.524F, 0.2717F, 1.0284F, 2.4609F, 0.0F, 0.0F));

		PartDefinition cube_r334 = rightFace.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(107, 96).mirror().addBox(-0.5F, -0.575F, -1.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(104, 27).mirror().addBox(-0.5F, -0.575F, -0.575F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.524F, 0.5267F, 0.0394F, -2.5133F, 0.0F, 0.0F));

		PartDefinition cube_r335 = rightFace.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(80, 16).mirror().addBox(-1.5F, -1.075F, -0.325F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.304F, -1.1165F, 1.2051F, 0.009F, 0.3634F, -0.28F));

		PartDefinition cube_r336 = rightFace.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(10, 96).mirror().addBox(-0.5F, -1.1791F, -0.6501F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-1.504F, 1.3573F, 0.1955F, 0.829F, 0.0F, 0.0F));

		PartDefinition cube_r337 = rightFace.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(92, 95).mirror().addBox(-0.5F, -1.0598F, -0.2186F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.209F)).mirror(false), PartPose.offsetAndRotation(-1.504F, 1.3573F, 0.1955F, 0.2531F, 0.0F, 0.0F));

		PartDefinition Rightupperarm = Bodyfront.addOrReplaceChild("Rightupperarm", CubeListBuilder.create(), PartPose.offsetAndRotation(3.2354F, 2.8583F, -6.4504F, 1.0759F, 0.2543F, -0.4851F));

		PartDefinition cube_r338 = Rightupperarm.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(44, 68).addBox(-0.5F, -5.8559F, -0.7566F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, 8.736F, 1.5161F, 0.2094F, 0.0F, 0.0F));

		PartDefinition cube_r339 = Rightupperarm.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(101, 20).addBox(-0.5F, -2.4F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 2.4654F, -0.6259F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r340 = Rightupperarm.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(34, 97).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 2.4654F, -0.6259F, 0.2793F, 0.0F, 0.0F));

		PartDefinition cube_r341 = Rightupperarm.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(50, 106).addBox(-0.5F, 0.0F, 0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, -0.7416F, -1.0686F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r342 = Rightupperarm.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(106, 48).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5324F, -0.9233F, -1.6581F, 0.0F, 0.0F));

		PartDefinition cube_r343 = Rightupperarm.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(106, 45).addBox(-0.5F, -1.5F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.0F, 1.1647F, -0.6912F, -0.2182F, 0.0F, 0.0F));

		PartDefinition Rightlowerarm = Rightupperarm.addOrReplaceChild("Rightlowerarm", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.2069F, 8.4069F, 1.2305F, -2.4916F, -0.0562F, 0.0061F));

		PartDefinition cube_r344 = Rightlowerarm.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(97, 8).addBox(-0.5F, -0.25F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5F, 5.6F, -0.4F, -2.9671F, 0.0F, 3.1416F));

		PartDefinition cube_r345 = Rightlowerarm.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(0, 97).addBox(-0.5F, -0.15F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5F, 5.6F, -0.4F, 2.9671F, 0.0F, 3.1416F));

		PartDefinition cube_r346 = Rightlowerarm.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(33, 91).addBox(-0.5F, -2.8F, -0.8F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.5F, 2.6F, -0.4F, -3.002F, 0.0F, 3.1416F));

		PartDefinition cube_r347 = Rightlowerarm.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(79, 79).addBox(-0.5F, 0.5F, -0.4F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.5F, 1.9F, 0.0F, 0.0F, 3.1416F, 0.0F));

		PartDefinition cube_r348 = Rightlowerarm.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(0, 46).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.5F, 2.2695F, 1.5267F, 1.6581F, 0.0F, 3.1416F));

		PartDefinition cube_r349 = Rightlowerarm.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(109, 38).addBox(-0.5046F, -1.4553F, -0.6107F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.4954F, 2.6978F, 0.8968F, -3.098F, 0.0F, 3.1416F));

		PartDefinition cube_r350 = Rightlowerarm.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(0, 101).addBox(-0.5046F, -3.3272F, -0.8541F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4954F, 2.6978F, 0.8968F, 3.0107F, 0.0F, 3.1416F));

		PartDefinition Righthand = Rightlowerarm.addOrReplaceChild("Righthand", CubeListBuilder.create(), PartPose.offsetAndRotation(0.6567F, 7.0599F, 0.3428F, 1.6032F, 0.0393F, 0.2329F));

		PartDefinition cube_r351 = Righthand.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(32, 63).addBox(-1.0F, 0.0F, -0.5F, 2.0F, 6.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.9F, 0.0399F, -0.5221F, -0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r352 = Righthand.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(26, 52).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4F, 0.1F, -0.1F, -0.0436F, 0.0F, 0.0F));

		PartDefinition Leftupperarm = Bodyfront.addOrReplaceChild("Leftupperarm", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.2154F, 2.8583F, -6.4504F, 0.819F, 0.0639F, 0.8007F));

		PartDefinition cube_r353 = Leftupperarm.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(44, 76).addBox(-0.5F, -5.8559F, -0.7566F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, 8.736F, 1.5161F, 0.2094F, 0.0F, 0.0F));

		PartDefinition cube_r354 = Leftupperarm.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(101, 47).addBox(-0.5F, -2.4F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 2.4654F, -0.6259F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r355 = Leftupperarm.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(98, 100).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 2.4654F, -0.6259F, 0.2793F, 0.0F, 0.0F));

		PartDefinition cube_r356 = Leftupperarm.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(109, 35).addBox(-0.5F, 0.0F, 0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, -0.7416F, -1.0686F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r357 = Leftupperarm.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(109, 32).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5324F, -0.9233F, -1.6581F, 0.0F, 0.0F));

		PartDefinition cube_r358 = Leftupperarm.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(109, 29).addBox(-0.5F, -1.5F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.0F, 1.1647F, -0.6912F, -0.2182F, 0.0F, 0.0F));

		PartDefinition Leftlowerarm = Leftupperarm.addOrReplaceChild("Leftlowerarm", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2069F, 8.4069F, 1.2305F, -2.4438F, -0.1175F, -0.1384F));

		PartDefinition cube_r359 = Leftlowerarm.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(93, 100).addBox(-0.5F, -0.25F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.5F, 5.6F, -0.4F, -2.9671F, 0.0F, -3.1416F));

		PartDefinition cube_r360 = Leftlowerarm.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(100, 89).addBox(-0.5F, -0.15F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.5F, 5.6F, -0.4F, 2.9671F, 0.0F, -3.1416F));

		PartDefinition cube_r361 = Leftlowerarm.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(5, 93).addBox(-0.5F, -2.8F, -0.8F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-0.5F, 2.6F, -0.4F, -3.002F, 0.0F, -3.1416F));

		PartDefinition cube_r362 = Leftlowerarm.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(34, 80).addBox(-0.5F, 0.5F, -0.4F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-0.5F, 1.9F, 0.0F, 0.0F, -3.1416F, 0.0F));

		PartDefinition cube_r363 = Leftlowerarm.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(47, 44).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.5F, 2.2695F, 1.5267F, 1.6581F, 0.0F, -3.1416F));

		PartDefinition cube_r364 = Leftlowerarm.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(109, 41).addBox(-0.4954F, -1.4553F, -0.6107F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.4954F, 2.6978F, 0.8968F, -3.098F, 0.0F, -3.1416F));

		PartDefinition cube_r365 = Leftlowerarm.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(101, 16).addBox(-0.4954F, -3.3272F, -0.8541F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4954F, 2.6978F, 0.8968F, 3.0107F, 0.0F, -3.1416F));

		PartDefinition Lefthand = Leftlowerarm.addOrReplaceChild("Lefthand", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.6567F, 7.0599F, 0.3428F, 1.6032F, -0.0393F, -0.2329F));

		PartDefinition cube_r366 = Lefthand.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(64, 16).addBox(-1.0F, 0.0F, -0.5F, 2.0F, 6.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.9F, 0.0399F, -0.5221F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r367 = Lefthand.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(33, 52).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4F, 0.1F, -0.1F, -0.0436F, 0.0F, 0.0F));

		PartDefinition bone = Bodyfront.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(3.259F, 3.7771F, -7.1833F, -0.0147F, 0.0183F, -0.0692F));

		PartDefinition cube_r368 = bone.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(55, 106).addBox(-0.9858F, -0.4834F, 2.0279F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.6528F, -3.9169F, 5.4984F, -0.236F, 0.0076F, -0.0055F));

		PartDefinition cube_r369 = bone.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(75, 86).addBox(-0.9858F, -0.0505F, 0.0753F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.6528F, -3.9169F, 5.4984F, -0.0178F, 0.0076F, -0.0055F));

		PartDefinition cube_r370 = bone.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(68, 86).addBox(-0.9858F, -0.0505F, 0.0753F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.6385F, -3.4676F, 3.5495F, 0.2265F, 0.0083F, -0.0043F));

		PartDefinition cube_r371 = bone.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(68, 0).addBox(-1.0081F, -0.156F, -0.1106F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.6385F, -2.3676F, 0.9495F, 0.3662F, 0.0092F, -0.0016F));

		PartDefinition cube_r372 = bone.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(80, 90).addBox(-0.5F, -0.2F, -0.3F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-1.7881F, 0.2801F, -0.5532F, 0.3412F, 0.4746F, 0.2902F));

		PartDefinition cube_r373 = bone.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(101, 24).addBox(-1.0774F, -0.3578F, -1.9141F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-0.1115F, -0.3676F, 0.9495F, -0.1388F, 0.4746F, 0.2902F));

		PartDefinition cube_r374 = bone.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(106, 51).addBox(-0.5F, -0.5F, -0.45F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-1.5994F, 0.0028F, -0.3557F, -0.4006F, 0.4746F, 0.2902F));

		PartDefinition cube_r375 = bone.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(86, 63).addBox(-1.6476F, 0.1056F, -0.3969F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.6385F, -1.8676F, -0.7505F, 0.4541F, 0.3259F, 0.2291F));

		PartDefinition cube_r376 = bone.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(61, 86).addBox(-1.6476F, 0.7522F, -0.7355F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6385F, -1.8676F, -0.7505F, 0.8904F, 0.3259F, 0.2291F));

		PartDefinition bone4 = Bodyfront.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.2391F, 3.7771F, -7.1833F, -0.0147F, -0.0183F, 0.0692F));

		PartDefinition cube_r377 = bone4.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(55, 106).mirror().addBox(-0.0142F, -0.4834F, 2.0279F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.6528F, -3.9169F, 5.4984F, -0.236F, -0.0076F, 0.0055F));

		PartDefinition cube_r378 = bone4.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(75, 86).mirror().addBox(-0.0142F, -0.0505F, 0.0753F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-0.6528F, -3.9169F, 5.4984F, -0.0178F, -0.0076F, 0.0055F));

		PartDefinition cube_r379 = bone4.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(68, 86).mirror().addBox(-0.0142F, -0.0505F, 0.0753F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-0.6385F, -3.4676F, 3.5495F, 0.2265F, -0.0083F, 0.0043F));

		PartDefinition cube_r380 = bone4.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(68, 0).mirror().addBox(0.0081F, -0.156F, -0.1106F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.6385F, -2.3676F, 0.9495F, 0.3662F, -0.0092F, 0.0016F));

		PartDefinition cube_r381 = bone4.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(80, 90).mirror().addBox(-0.5F, -0.2F, -0.3F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(1.7881F, 0.2801F, -0.5532F, 0.3412F, -0.4746F, -0.2902F));

		PartDefinition cube_r382 = bone4.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(101, 24).mirror().addBox(0.0774F, -0.3578F, -1.9141F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(0.1115F, -0.3676F, 0.9495F, -0.1388F, -0.4746F, -0.2902F));

		PartDefinition cube_r383 = bone4.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(106, 51).mirror().addBox(-0.5F, -0.5F, -0.45F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(1.5994F, 0.0028F, -0.3557F, -0.4006F, -0.4746F, -0.2902F));

		PartDefinition cube_r384 = bone4.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(86, 63).mirror().addBox(0.6476F, 0.1056F, -0.3969F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.6385F, -1.8676F, -0.7505F, 0.4541F, -0.3259F, -0.2291F));

		PartDefinition cube_r385 = bone4.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(61, 86).mirror().addBox(0.6476F, 0.7522F, -0.7355F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6385F, -1.8676F, -0.7505F, 0.8904F, -0.3259F, -0.2291F));

		PartDefinition Tailbase = Hips.addOrReplaceChild("Tailbase", CubeListBuilder.create().texOffs(40, 56).addBox(-0.5F, -0.6302F, -0.0406F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1562F, 2.932F, -0.0282F, -0.0872F, 0.0025F));

		PartDefinition cube_r386 = Tailbase.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(110, 67).addBox(0.0F, -0.0082F, -0.5156F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.2698F, 2.7594F, 0.8116F, 0.0F, 0.0F));

		PartDefinition cube_r387 = Tailbase.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(60, 52).mirror().addBox(-2.35F, 0.0F, -6.5F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.1302F, 6.4594F, 0.0F, 0.0436F, 0.0F));

		PartDefinition cube_r388 = Tailbase.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(60, 52).addBox(0.35F, 0.0F, -6.5F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1302F, 6.4594F, 0.0F, -0.0436F, 0.0F));

		PartDefinition cube_r389 = Tailbase.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(39, 97).addBox(0.0F, -0.7235F, 0.0045F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6581F, -0.0435F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r390 = Tailbase.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(24, 93).addBox(0.0F, -0.866F, 0.0045F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6581F, 1.9565F, -0.0611F, 0.0F, 0.0F));

		PartDefinition tail2 = Tailbase.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(53, 8).addBox(-0.5F, -0.9721F, 0.003F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3039F, 3.964F, 0.0438F, -0.0872F, -0.0038F));

		PartDefinition cube_r391 = tail2.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(51, 32).mirror().addBox(-2.35F, 0.0F, -2.5F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.4721F, 2.503F, 0.0F, 0.0436F, 0.0F));

		PartDefinition cube_r392 = tail2.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(51, 32).addBox(0.35F, 0.0F, -2.5F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4721F, 2.503F, 0.0F, -0.0436F, 0.0F));

		PartDefinition cube_r393 = tail2.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(111, 17).addBox(0.0F, 0.1303F, -0.3796F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0279F, 3.603F, 0.7069F, 0.0F, 0.0F));

		PartDefinition cube_r394 = tail2.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(110, 56).addBox(0.0F, -0.2101F, -0.3899F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3328F, 1.0043F, 0.6545F, 0.0F, 0.0F));

		PartDefinition cube_r395 = tail2.addOrReplaceChild("cube_r395", CubeListBuilder.create().texOffs(89, 110).addBox(0.0F, -0.7706F, 0.0087F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.7803F, 1.9979F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r396 = tail2.addOrReplaceChild("cube_r396", CubeListBuilder.create().texOffs(35, 101).addBox(0.0F, -0.8334F, 0.0055F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.9F, 0.0F, -0.1658F, 0.0F, 0.0F));

		PartDefinition Tailmiddlebase = tail2.addOrReplaceChild("Tailmiddlebase", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0002F, 3.9854F, -0.1139F, -0.1301F, 0.0148F));

		PartDefinition cube_r397 = Tailmiddlebase.addOrReplaceChild("cube_r397", CubeListBuilder.create().texOffs(19, 12).mirror().addBox(-1.75F, 0.0F, 0.0F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.3492F, -0.0062F, 0.0526F, 0.0871F, 0.0046F));

		PartDefinition cube_r398 = Tailmiddlebase.addOrReplaceChild("cube_r398", CubeListBuilder.create().texOffs(19, 12).addBox(-0.25F, 0.0F, 0.0F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.3492F, -0.0062F, 0.0526F, -0.0871F, -0.0046F));

		PartDefinition cube_r399 = Tailmiddlebase.addOrReplaceChild("cube_r399", CubeListBuilder.create().texOffs(19, 20).addBox(-0.5F, -0.5F, -0.9F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, -0.4962F, 0.8873F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r400 = Tailmiddlebase.addOrReplaceChild("cube_r400", CubeListBuilder.create().texOffs(111, 14).addBox(0.0F, -0.5F, 0.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8783F, 3.9666F, -0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r401 = Tailmiddlebase.addOrReplaceChild("cube_r401", CubeListBuilder.create().texOffs(13, 111).addBox(0.0F, -0.5456F, 0.0043F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.865F, 1.9373F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r402 = Tailmiddlebase.addOrReplaceChild("cube_r402", CubeListBuilder.create().texOffs(0, 111).addBox(0.0F, -0.3F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5497F, 6.3943F, 0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r403 = Tailmiddlebase.addOrReplaceChild("cube_r403", CubeListBuilder.create().texOffs(110, 110).addBox(0.0F, -0.4F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1724F, 4.5464F, 0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r404 = Tailmiddlebase.addOrReplaceChild("cube_r404", CubeListBuilder.create().texOffs(110, 107).addBox(0.0F, -0.4F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0698F, 2.5511F, 0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r405 = Tailmiddlebase.addOrReplaceChild("cube_r405", CubeListBuilder.create().texOffs(92, 110).addBox(0.0F, -0.9206F, 0.0087F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.548F, -0.0144F, -0.0436F, 0.0F, 0.0F));

		PartDefinition tail = Tailmiddlebase.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.6229F, 6.9076F, -0.0177F, -0.1745F, 0.0031F));

		PartDefinition cube_r406 = tail.addOrReplaceChild("cube_r406", CubeListBuilder.create().texOffs(51, 16).mirror().addBox(-1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.2449F, 1.07F, 0.0526F, 0.1046F, 0.0055F));

		PartDefinition cube_r407 = tail.addOrReplaceChild("cube_r407", CubeListBuilder.create().texOffs(51, 16).addBox(0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.2449F, 1.07F, 0.0526F, -0.1046F, -0.0055F));

		PartDefinition cube_r408 = tail.addOrReplaceChild("cube_r408", CubeListBuilder.create().texOffs(34, 36).addBox(-0.5F, -0.5F, 6.1F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.1267F, -6.0203F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r409 = tail.addOrReplaceChild("cube_r409", CubeListBuilder.create().texOffs(6, 111).addBox(0.0F, -0.7F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0058F, 3.9197F, 0.6545F, 0.0F, 0.0F));

		PartDefinition cube_r410 = tail.addOrReplaceChild("cube_r410", CubeListBuilder.create().texOffs(3, 111).addBox(0.0F, -0.5F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0337F, 1.7032F, 0.6109F, 0.0F, 0.0F));

		PartDefinition Tailmiddleend = tail.addOrReplaceChild("Tailmiddleend", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.4F, 6.0F, -0.0521F, -0.083F, 0.0914F));

		PartDefinition cube_r411 = Tailmiddleend.addOrReplaceChild("cube_r411", CubeListBuilder.create().texOffs(32, 44).addBox(-0.5F, -0.6F, -0.5F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0456F, 0.4856F, 0.0524F, 0.0F, 0.0F));

		PartDefinition Tailend = Tailmiddleend.addOrReplaceChild("Tailend", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.8877F, 5.908F, -0.1229F, -0.0857F, 0.0465F));

		PartDefinition cube_r412 = Tailend.addOrReplaceChild("cube_r412", CubeListBuilder.create().texOffs(17, 37).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.4474F, 1.027F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Tailend2 = Tailend.addOrReplaceChild("Tailend2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.2144F, 5.9261F, -0.088F, -0.0853F, 0.0473F));

		PartDefinition cube_r413 = Tailend2.addOrReplaceChild("cube_r413", CubeListBuilder.create().texOffs(0, 38).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.002F)), PartPose.offsetAndRotation(0.0F, 0.5F, 0.0F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Tailend3 = Tailend2.addOrReplaceChild("Tailend3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.2222F, 5.886F, -0.1193F, -0.087F, 0.0066F));

		PartDefinition cube_r414 = Tailend3.addOrReplaceChild("cube_r414", CubeListBuilder.create().texOffs(38, 8).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.4999F, 0.0115F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Tailend4 = Tailend3.addOrReplaceChild("Tailend4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.2782F, 5.8855F, -0.1452F, 0.0F, 0.0F));

		PartDefinition cube_r415 = Tailend4.addOrReplaceChild("cube_r415", CubeListBuilder.create().texOffs(42, 0).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Tailend5 = Tailend4.addOrReplaceChild("Tailend5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.1836F, 5.9018F, -0.0143F, 0.0F, 0.0F));

		PartDefinition cube_r416 = Tailend5.addOrReplaceChild("cube_r416", CubeListBuilder.create().texOffs(0, 12).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Rightthigh = Hips.addOrReplaceChild("Rightthigh", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3F, 1.1197F, -0.4705F, -0.2449F, 0.0F, 0.0F));

		PartDefinition cube_r417 = Rightthigh.addOrReplaceChild("cube_r417", CubeListBuilder.create().texOffs(88, 75).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, -0.1148F, -0.6669F, 0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r418 = Rightthigh.addOrReplaceChild("cube_r418", CubeListBuilder.create().texOffs(64, 29).addBox(-1.3F, -1.5F, -0.1F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.5F, 0.6637F, 0.6192F, 0.9599F, 0.0F, 0.0F));

		PartDefinition cube_r419 = Rightthigh.addOrReplaceChild("cube_r419", CubeListBuilder.create().texOffs(28, 91).addBox(-0.5F, -3.01F, 0.2112F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.5F, 8.9485F, -2.5606F, -0.3011F, 0.0F, 0.0F));

		PartDefinition cube_r420 = Rightthigh.addOrReplaceChild("cube_r420", CubeListBuilder.create().texOffs(16, 67).addBox(-0.5F, -2.8F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 5.0067F, -0.4094F, -0.3447F, 0.0F, 0.0F));

		PartDefinition cube_r421 = Rightthigh.addOrReplaceChild("cube_r421", CubeListBuilder.create().texOffs(99, 31).addBox(-0.5F, -3.3542F, 1.6409F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F))
				.texOffs(75, 106).addBox(-0.5F, -3.3542F, 2.0409F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 9.3485F, -1.7606F, -2.3169F, 0.0F, 0.0F));

		PartDefinition cube_r422 = Rightthigh.addOrReplaceChild("cube_r422", CubeListBuilder.create().texOffs(87, 13).addBox(-0.5F, -0.4241F, 0.9273F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F))
				.texOffs(71, 39).addBox(-0.5F, -0.0241F, 1.5273F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(0.5F, 9.3485F, -1.7606F, -1.4879F, 0.0F, 0.0F));

		PartDefinition cube_r423 = Rightthigh.addOrReplaceChild("cube_r423", CubeListBuilder.create().texOffs(88, 55).addBox(-0.5F, -1.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.01F))
				.texOffs(40, 88).addBox(-0.5F, -1.4F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(0.5F, 10.9514F, -2.6067F, -1.5752F, 0.0F, 0.0F));

		PartDefinition cube_r424 = Rightthigh.addOrReplaceChild("cube_r424", CubeListBuilder.create().texOffs(73, 20).addBox(-0.5F, -0.7F, -2.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(0.5F, 8.6553F, -1.6966F, -1.7497F, 0.0F, 0.0F));

		PartDefinition cube_r425 = Rightthigh.addOrReplaceChild("cube_r425", CubeListBuilder.create().texOffs(71, 34).addBox(-0.5F, -0.9886F, -2.9899F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.5F, 8.9485F, -2.5606F, -1.8282F, 0.0F, 0.0F));

		PartDefinition cube_r426 = Rightthigh.addOrReplaceChild("cube_r426", CubeListBuilder.create().texOffs(47, 91).addBox(-0.5F, -1.7F, -0.7F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.5F, 3.4669F, -0.2117F, -0.2138F, 0.0F, 0.0F));

		PartDefinition cube_r427 = Rightthigh.addOrReplaceChild("cube_r427", CubeListBuilder.create().texOffs(28, 85).addBox(-0.5F, -6.9628F, -0.4016F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.5F, 8.9485F, -2.5606F, -0.3883F, 0.0F, 0.0F));

		PartDefinition cube_r428 = Rightthigh.addOrReplaceChild("cube_r428", CubeListBuilder.create().texOffs(106, 74).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.5F, -0.0273F, 1.498F, 1.2392F, 0.0F, 0.0F));

		PartDefinition cube_r429 = Rightthigh.addOrReplaceChild("cube_r429", CubeListBuilder.create().texOffs(70, 106).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.5F, -0.8612F, 0.9461F, 0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r430 = Rightthigh.addOrReplaceChild("cube_r430", CubeListBuilder.create().texOffs(99, 27).addBox(-0.5F, -5.35F, -0.375F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(0.5F, 4.4322F, -0.0506F, -0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r431 = Rightthigh.addOrReplaceChild("cube_r431", CubeListBuilder.create().texOffs(99, 12).addBox(-0.5F, -1.0F, 0.65F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.5F, 1.4322F, -0.5506F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r432 = Rightthigh.addOrReplaceChild("cube_r432", CubeListBuilder.create().texOffs(99, 4).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.4322F, -0.5506F, 0.0436F, 0.0F, 0.0F));

		PartDefinition Rightshin = Rightthigh.addOrReplaceChild("Rightshin", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, 14.9028F, -1.1864F, 1.2605F, 0.0F, 0.0F));

		PartDefinition cube_r433 = Rightshin.addOrReplaceChild("cube_r433", CubeListBuilder.create().texOffs(90, 90).addBox(-0.5F, -5.6969F, -1.3557F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.7F, 5.3818F, -0.3752F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r434 = Rightshin.addOrReplaceChild("cube_r434", CubeListBuilder.create().texOffs(9, 69).addBox(-0.5F, -5.7241F, -0.7955F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.7F, 5.3818F, -0.3752F, -0.192F, 0.0F, 0.0F));

		PartDefinition cube_r435 = Rightshin.addOrReplaceChild("cube_r435", CubeListBuilder.create().texOffs(85, 90).addBox(-0.5F, -5.5434F, -1.7991F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.199F)), PartPose.offsetAndRotation(0.7F, 5.3818F, -0.3752F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r436 = Rightshin.addOrReplaceChild("cube_r436", CubeListBuilder.create().texOffs(11, 57).addBox(-0.5F, -0.1535F, -0.6966F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.7F, 5.3818F, -0.3752F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r437 = Rightshin.addOrReplaceChild("cube_r437", CubeListBuilder.create().texOffs(98, 61).addBox(-0.5F, -1.6463F, -0.6892F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.7F, 5.3818F, -0.3752F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r438 = Rightshin.addOrReplaceChild("cube_r438", CubeListBuilder.create().texOffs(65, 106).addBox(-0.5F, 0.6F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F))
				.texOffs(106, 64).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.5F, 1.1978F, -1.0655F, 0.4058F, 0.0F, 0.0F));

		PartDefinition cube_r439 = Rightshin.addOrReplaceChild("cube_r439", CubeListBuilder.create().texOffs(53, 98).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.5F, 0.1979F, -1.0786F, 1.5839F, 0.0F, 0.0F));

		PartDefinition cube_r440 = Rightshin.addOrReplaceChild("cube_r440", CubeListBuilder.create().texOffs(50, 109).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.5F, -0.5456F, -0.2436F, 2.762F, 0.0F, 0.0F));

		PartDefinition cube_r441 = Rightshin.addOrReplaceChild("cube_r441", CubeListBuilder.create().texOffs(60, 106).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.5F, -0.3849F, 0.7434F, -1.7322F, 0.0F, 0.0F));

		PartDefinition cube_r442 = Rightshin.addOrReplaceChild("cube_r442", CubeListBuilder.create().texOffs(15, 98).addBox(-0.5F, -2.35F, -0.625F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.5F, 1.9423F, 0.0382F, -0.5541F, 0.0F, 0.0F));

		PartDefinition cube_r443 = Rightshin.addOrReplaceChild("cube_r443", CubeListBuilder.create().texOffs(5, 98).addBox(-0.5F, -1.65F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.5F, 1.9423F, 0.0382F, -0.336F, 0.0F, 0.0F));

		PartDefinition cube_r444 = Rightshin.addOrReplaceChild("cube_r444", CubeListBuilder.create().texOffs(63, 64).addBox(-0.5F, -8.0F, -1.0F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(-0.5F, 8.96F, 0.0793F, -0.0654F, 0.0F, 0.0F));

		PartDefinition cube_r445 = Rightshin.addOrReplaceChild("cube_r445", CubeListBuilder.create().texOffs(35, 107).addBox(-0.5F, 0.6F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F))
				.texOffs(25, 107).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.014F)), PartPose.offsetAndRotation(-0.5F, 14.9087F, -0.7038F, -0.48F, 0.0F, 0.0F));

		PartDefinition cube_r446 = Rightshin.addOrReplaceChild("cube_r446", CubeListBuilder.create().texOffs(49, 76).addBox(-0.5F, 5.0F, -0.2F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.5F, 3.8984F, -0.0612F, -0.1309F, 0.0F, 0.0F));

		PartDefinition Rightankle = Rightshin.addOrReplaceChild("Rightankle", CubeListBuilder.create().texOffs(51, 56).addBox(-1.0F, -0.3F, -0.5F, 2.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.01F, 15.8836F, -2.6814F, -1.421F, 0.0F, 0.0F));

		PartDefinition cube_r447 = Rightankle.addOrReplaceChild("cube_r447", CubeListBuilder.create().texOffs(98, 0).addBox(-0.5F, -0.2555F, -0.7527F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.821F, 4.3696F, 0.5964F, 0.829F, 0.0F, 0.1571F));

		PartDefinition cube_r448 = Rightankle.addOrReplaceChild("cube_r448", CubeListBuilder.create().texOffs(97, 96).addBox(-0.5F, -1.7445F, -0.7527F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.821F, 4.3696F, 0.5964F, 0.1745F, 0.0F, 0.1571F));

		PartDefinition Rightfoot = Rightankle.addOrReplaceChild("Rightfoot", CubeListBuilder.create().texOffs(51, 27).addBox(-0.9F, -0.4F, -2.7F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.5728F, 0.2401F, 0.6873F, 0.0F, 0.0F));

		PartDefinition Rightfoot2 = Rightfoot.addOrReplaceChild("Rightfoot2", CubeListBuilder.create().texOffs(0, 31).addBox(-0.9F, -0.8F, -5.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3916F, -2.7038F, -0.3686F, 0.0F, 0.0F));

		PartDefinition Rightfoot3 = Rightankle.addOrReplaceChild("Rightfoot3", CubeListBuilder.create().texOffs(82, 86).addBox(-0.9F, -0.1F, -1.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 7.008F, -0.1852F, 0.8182F, 0.0F, 0.0F));

		PartDefinition Rightfoot4 = Rightfoot3.addOrReplaceChild("Rightfoot4", CubeListBuilder.create().texOffs(87, 4).addBox(-0.9F, -0.8F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 0.6619F, -1.317F, -1.5903F, 0.0F, 0.0F));

		PartDefinition Rightfoot5 = Rightfoot4.addOrReplaceChild("Rightfoot5", CubeListBuilder.create().texOffs(63, 56).addBox(0.1F, -0.2F, -3.0F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -0.506F, -1.6776F, -0.6109F, 0.0F, 0.0F));

		PartDefinition Leftthigh = Hips.addOrReplaceChild("Leftthigh", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3F, 1.1197F, -0.4705F, -0.943F, 0.0F, 0.0F));

		PartDefinition cube_r449 = Leftthigh.addOrReplaceChild("cube_r449", CubeListBuilder.create().texOffs(90, 59).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, -0.1148F, -0.6669F, 0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r450 = Leftthigh.addOrReplaceChild("cube_r450", CubeListBuilder.create().texOffs(89, 52).addBox(-0.7F, -1.5F, -0.1F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.5F, 0.6637F, 0.6192F, 0.9599F, 0.0F, 0.0F));

		PartDefinition cube_r451 = Leftthigh.addOrReplaceChild("cube_r451", CubeListBuilder.create().texOffs(38, 92).addBox(-0.5F, -3.01F, 0.2112F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.5F, 8.9485F, -2.5606F, -0.3011F, 0.0F, 0.0F));

		PartDefinition cube_r452 = Leftthigh.addOrReplaceChild("cube_r452", CubeListBuilder.create().texOffs(39, 68).addBox(-0.5F, -2.8F, -0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 5.0067F, -0.4094F, -0.3447F, 0.0F, 0.0F));

		PartDefinition cube_r453 = Leftthigh.addOrReplaceChild("cube_r453", CubeListBuilder.create().texOffs(100, 70).addBox(-0.5F, -3.3542F, 1.6409F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F))
				.texOffs(109, 26).addBox(-0.5F, -3.3542F, 2.0409F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 9.3485F, -1.7606F, -2.3169F, 0.0F, 0.0F));

		PartDefinition cube_r454 = Leftthigh.addOrReplaceChild("cube_r454", CubeListBuilder.create().texOffs(89, 86).addBox(-0.5F, -0.4241F, 0.9273F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F))
				.texOffs(63, 74).addBox(-0.5F, -0.0241F, 1.5273F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(-0.5F, 9.3485F, -1.7606F, -1.4879F, 0.0F, 0.0F));

		PartDefinition cube_r455 = Leftthigh.addOrReplaceChild("cube_r455", CubeListBuilder.create().texOffs(89, 67).addBox(-0.5F, -1.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.01F))
				.texOffs(89, 48).addBox(-0.5F, -1.4F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(-0.5F, 10.9514F, -2.6067F, -1.5752F, 0.0F, 0.0F));

		PartDefinition cube_r456 = Leftthigh.addOrReplaceChild("cube_r456", CubeListBuilder.create().texOffs(72, 74).addBox(-0.5F, -0.7F, -2.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(-0.5F, 8.6553F, -1.6966F, -1.7497F, 0.0F, 0.0F));

		PartDefinition cube_r457 = Leftthigh.addOrReplaceChild("cube_r457", CubeListBuilder.create().texOffs(21, 74).addBox(-0.5F, -0.9886F, -2.9899F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.5F, 8.9485F, -2.5606F, -1.8282F, 0.0F, 0.0F));

		PartDefinition cube_r458 = Leftthigh.addOrReplaceChild("cube_r458", CubeListBuilder.create().texOffs(92, 8).addBox(-0.5F, -1.7F, -0.7F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.5F, 3.4669F, -0.2117F, -0.2138F, 0.0F, 0.0F));

		PartDefinition cube_r459 = Leftthigh.addOrReplaceChild("cube_r459", CubeListBuilder.create().texOffs(89, 21).addBox(-0.5F, -6.9628F, -0.4016F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.5F, 8.9485F, -2.5606F, -0.3883F, 0.0F, 0.0F));

		PartDefinition cube_r460 = Leftthigh.addOrReplaceChild("cube_r460", CubeListBuilder.create().texOffs(109, 9).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.5F, -0.0273F, 1.498F, 1.2392F, 0.0F, 0.0F));

		PartDefinition cube_r461 = Leftthigh.addOrReplaceChild("cube_r461", CubeListBuilder.create().texOffs(109, 3).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.5F, -0.8612F, 0.9461F, 0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r462 = Leftthigh.addOrReplaceChild("cube_r462", CubeListBuilder.create().texOffs(100, 55).addBox(-0.5F, -5.35F, -0.375F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(-0.5F, 4.4322F, -0.0506F, -0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r463 = Leftthigh.addOrReplaceChild("cube_r463", CubeListBuilder.create().texOffs(44, 100).addBox(-0.5F, -1.0F, 0.65F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.5F, 1.4322F, -0.5506F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r464 = Leftthigh.addOrReplaceChild("cube_r464", CubeListBuilder.create().texOffs(39, 100).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.4322F, -0.5506F, 0.0436F, 0.0F, 0.0F));

		PartDefinition Leftshin = Leftthigh.addOrReplaceChild("Leftshin", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, 14.9028F, -1.1864F, 1.3477F, 0.0F, 0.0F));

		PartDefinition cube_r465 = Leftshin.addOrReplaceChild("cube_r465", CubeListBuilder.create().texOffs(0, 92).addBox(-0.5F, -5.6969F, -1.3557F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(-0.7F, 5.3818F, -0.3752F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r466 = Leftshin.addOrReplaceChild("cube_r466", CubeListBuilder.create().texOffs(77, 67).addBox(-0.5F, -5.7241F, -0.7955F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(-0.7F, 5.3818F, -0.3752F, -0.192F, 0.0F, 0.0F));

		PartDefinition cube_r467 = Leftshin.addOrReplaceChild("cube_r467", CubeListBuilder.create().texOffs(91, 78).addBox(-0.5F, -5.5434F, -1.7991F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.199F)), PartPose.offsetAndRotation(-0.7F, 5.3818F, -0.3752F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r468 = Leftshin.addOrReplaceChild("cube_r468", CubeListBuilder.create().texOffs(58, 56).addBox(-0.5F, -0.1535F, -0.6966F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(-0.7F, 5.3818F, -0.3752F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r469 = Leftshin.addOrReplaceChild("cube_r469", CubeListBuilder.create().texOffs(25, 100).addBox(-0.5F, -1.6463F, -0.6892F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.7F, 5.3818F, -0.3752F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r470 = Leftshin.addOrReplaceChild("cube_r470", CubeListBuilder.create().texOffs(105, 108).addBox(-0.5F, 0.6F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F))
				.texOffs(108, 102).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.5F, 1.1978F, -1.0655F, 0.4058F, 0.0F, 0.0F));

		PartDefinition cube_r471 = Leftshin.addOrReplaceChild("cube_r471", CubeListBuilder.create().texOffs(20, 100).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.5F, 0.1979F, -1.0786F, 1.5839F, 0.0F, 0.0F));

		PartDefinition cube_r472 = Leftshin.addOrReplaceChild("cube_r472", CubeListBuilder.create().texOffs(55, 109).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.5F, -0.5456F, -0.2436F, 2.762F, 0.0F, 0.0F));

		PartDefinition cube_r473 = Leftshin.addOrReplaceChild("cube_r473", CubeListBuilder.create().texOffs(100, 108).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5F, -0.3849F, 0.7434F, -1.7322F, 0.0F, 0.0F));

		PartDefinition cube_r474 = Leftshin.addOrReplaceChild("cube_r474", CubeListBuilder.create().texOffs(10, 100).addBox(-0.5F, -2.35F, -0.625F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.5F, 1.9423F, 0.0382F, -0.5541F, 0.0F, 0.0F));

		PartDefinition cube_r475 = Leftshin.addOrReplaceChild("cube_r475", CubeListBuilder.create().texOffs(88, 99).addBox(-0.5F, -1.65F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.5F, 1.9423F, 0.0382F, -0.336F, 0.0F, 0.0F));

		PartDefinition cube_r476 = Leftshin.addOrReplaceChild("cube_r476", CubeListBuilder.create().texOffs(49, 66).addBox(-0.5F, -8.0F, -1.0F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(0.5F, 8.96F, 0.0793F, -0.0654F, 0.0F, 0.0F));

		PartDefinition cube_r477 = Leftshin.addOrReplaceChild("cube_r477", CubeListBuilder.create().texOffs(108, 99).addBox(-0.5F, 0.6F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F))
				.texOffs(95, 108).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.014F)), PartPose.offsetAndRotation(0.5F, 14.9087F, -0.7038F, -0.48F, 0.0F, 0.0F));

		PartDefinition cube_r478 = Leftshin.addOrReplaceChild("cube_r478", CubeListBuilder.create().texOffs(39, 77).addBox(-0.5F, 5.0F, -0.2F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.5F, 3.8984F, -0.0612F, -0.1309F, 0.0F, 0.0F));

		PartDefinition Leftankle = Leftshin.addOrReplaceChild("Leftankle", CubeListBuilder.create().texOffs(16, 57).addBox(-1.0F, -0.3F, -0.5F, 2.0F, 8.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 15.8836F, -2.6814F, -1.421F, 0.0F, 0.0F));

		PartDefinition cube_r479 = Leftankle.addOrReplaceChild("cube_r479", CubeListBuilder.create().texOffs(83, 99).addBox(-0.5F, -0.2555F, -0.7527F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.821F, 4.3696F, 0.5964F, 0.829F, 0.0F, -0.1571F));

		PartDefinition cube_r480 = Leftankle.addOrReplaceChild("cube_r480", CubeListBuilder.create().texOffs(78, 99).addBox(-0.5F, -1.7445F, -0.7527F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.821F, 4.3696F, 0.5964F, 0.1745F, 0.0F, -0.1571F));

		PartDefinition Leftfoot = Leftankle.addOrReplaceChild("Leftfoot", CubeListBuilder.create().texOffs(13, 52).addBox(-2.1F, -0.4F, -2.7F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.5728F, 0.2401F, 0.7309F, 0.0F, 0.0F));

		PartDefinition Leftfoot2 = Leftfoot.addOrReplaceChild("Leftfoot2", CubeListBuilder.create().texOffs(34, 29).addBox(-2.1F, -0.8F, -5.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3916F, -2.7038F, -0.0195F, 0.0F, 0.0F));

		PartDefinition Leftfoot3 = Leftankle.addOrReplaceChild("Leftfoot3", CubeListBuilder.create().texOffs(89, 17).addBox(-0.1F, -0.1F, -1.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 7.008F, -0.1852F, 0.8182F, 0.0F, 0.0F));

		PartDefinition Leftfoot4 = Leftfoot3.addOrReplaceChild("Leftfoot4", CubeListBuilder.create().texOffs(21, 89).addBox(-0.1F, -0.8F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 0.6619F, -1.317F, -1.0231F, 0.0F, 0.0F));

		PartDefinition Leftfoot5 = Leftfoot4.addOrReplaceChild("Leftfoot5", CubeListBuilder.create().texOffs(64, 6).addBox(-0.1F, -0.2F, -3.0F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.506F, -1.6776F, -0.6109F, 0.0F, 0.0F));

		PartDefinition bone2 = Hips.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.7115F, -0.2261F, -1.0678F, -0.1396F, 0.0F, 0.1745F));

		PartDefinition cube_r481 = bone2.addOrReplaceChild("cube_r481", CubeListBuilder.create().texOffs(87, 36).addBox(-0.5F, -0.9F, -1.6F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.5834F, -0.058F, -3.1845F, -2.5307F, -0.0349F, -0.4363F));

		PartDefinition cube_r482 = bone2.addOrReplaceChild("cube_r482", CubeListBuilder.create().texOffs(10, 107).addBox(-0.5F, -0.675F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7904F, -0.5184F, -3.3848F, -1.3526F, -0.0349F, -0.4363F));

		PartDefinition cube_r483 = bone2.addOrReplaceChild("cube_r483", CubeListBuilder.create().texOffs(80, 29).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-1.3373F, -1.5078F, -1.1656F, 0.0524F, -0.0349F, -0.4363F));

		PartDefinition cube_r484 = bone2.addOrReplaceChild("cube_r484", CubeListBuilder.create().texOffs(107, 6).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-1.2376F, -1.4555F, -3.12F, 0.3927F, -0.0349F, -0.4363F));

		PartDefinition cube_r485 = bone2.addOrReplaceChild("cube_r485", CubeListBuilder.create().texOffs(106, 80).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.5179F, 0.2189F, -1.534F, -0.7505F, -0.0349F, -0.4363F));

		PartDefinition cube_r486 = bone2.addOrReplaceChild("cube_r486", CubeListBuilder.create().texOffs(80, 39).addBox(-0.5F, -0.6F, -0.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.002F)), PartPose.offsetAndRotation(-0.5363F, 3.6341F, 3.9211F, 2.0761F, 0.031F, -0.0821F));

		PartDefinition cube_r487 = bone2.addOrReplaceChild("cube_r487", CubeListBuilder.create().texOffs(40, 52).addBox(-0.5F, -0.5F, -0.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.5363F, 3.6341F, 3.9211F, -2.7236F, 0.031F, -0.0821F));

		PartDefinition cube_r488 = bone2.addOrReplaceChild("cube_r488", CubeListBuilder.create().texOffs(71, 49).addBox(-0.7087F, -3.3833F, -5.4978F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.6684F, 0.4797F, 1.279F, 3.1232F, 0.031F, -0.0821F));

		PartDefinition cube_r489 = bone2.addOrReplaceChild("cube_r489", CubeListBuilder.create().texOffs(57, 0).addBox(-0.7087F, -1.1141F, -4.8368F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.6684F, 0.4797F, 1.279F, 2.5996F, 0.031F, -0.0821F));

		PartDefinition cube_r490 = bone2.addOrReplaceChild("cube_r490", CubeListBuilder.create().texOffs(80, 106).addBox(-0.5F, -0.6052F, -1.137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.6684F, 1.3797F, 2.279F, 2.3389F, -0.0337F, -0.009F));

		PartDefinition cube_r491 = bone2.addOrReplaceChild("cube_r491", CubeListBuilder.create().texOffs(58, 99).addBox(-0.5F, -1.0F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.6593F, 0.8616F, 2.0185F, 0.1571F, -0.0349F, 0.0F));

		PartDefinition cube_r492 = bone2.addOrReplaceChild("cube_r492", CubeListBuilder.create().texOffs(27, 80).addBox(-0.5F, -0.2F, -1.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.6212F, 0.9861F, 0.9263F, 0.8116F, -0.0349F, 0.0F));

		PartDefinition cube_r493 = bone2.addOrReplaceChild("cube_r493", CubeListBuilder.create().texOffs(0, 64).addBox(-0.5F, -3.1F, -0.325F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.5887F, 3.2056F, -0.0029F, 0.1134F, -0.0349F, 0.0F));

		PartDefinition cube_r494 = bone2.addOrReplaceChild("cube_r494", CubeListBuilder.create().texOffs(30, 101).addBox(-0.5107F, -0.5798F, 1.0475F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.4949F, 3.0564F, -1.5981F, 1.0036F, -0.0024F, -0.0348F));

		PartDefinition cube_r495 = bone2.addOrReplaceChild("cube_r495", CubeListBuilder.create().texOffs(71, 44).addBox(-1.0433F, -0.3326F, -7.9375F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(-0.2699F, 4.6064F, -0.0981F, 2.3752F, 0.0688F, -0.1217F));

		PartDefinition cube_r496 = bone2.addOrReplaceChild("cube_r496", CubeListBuilder.create().texOffs(106, 77).addBox(-1.0433F, -8.6918F, -0.0015F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(-0.2699F, 4.6064F, -0.0981F, -2.2499F, 0.0688F, -0.1217F));

		PartDefinition cube_r497 = bone2.addOrReplaceChild("cube_r497", CubeListBuilder.create().texOffs(0, 88).addBox(-0.5F, -0.6F, -1.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.099F)), PartPose.offsetAndRotation(0.1229F, 8.8559F, 5.9729F, -0.0683F, 0.0688F, -0.1217F));

		PartDefinition cube_r498 = bone2.addOrReplaceChild("cube_r498", CubeListBuilder.create().texOffs(80, 34).addBox(-0.5F, -0.8F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(0.1229F, 8.8559F, 5.9729F, 0.4117F, 0.0688F, -0.1217F));

		PartDefinition cube_r499 = bone2.addOrReplaceChild("cube_r499", CubeListBuilder.create().texOffs(51, 87).addBox(-0.5F, -2.1F, -0.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.3163F, 9.5873F, 7.4687F, 0.8044F, 0.0688F, -0.1217F));

		PartDefinition cube_r500 = bone2.addOrReplaceChild("cube_r500", CubeListBuilder.create().texOffs(87, 44).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.099F)), PartPose.offsetAndRotation(0.3163F, 9.5873F, 7.4687F, 1.7643F, 0.0688F, -0.1217F));

		PartDefinition cube_r501 = bone2.addOrReplaceChild("cube_r501", CubeListBuilder.create().texOffs(87, 40).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.3484F, 10.164F, 6.9152F, 2.3752F, 0.0688F, -0.1217F));

		PartDefinition cube_r502 = bone2.addOrReplaceChild("cube_r502", CubeListBuilder.create().texOffs(33, 87).addBox(-0.5F, -0.5F, -0.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.099F)), PartPose.offsetAndRotation(0.2301F, 9.5715F, 6.2557F, 1.9388F, 0.0688F, -0.1217F));

		PartDefinition cube_r503 = bone2.addOrReplaceChild("cube_r503", CubeListBuilder.create().texOffs(99, 43).addBox(-0.818F, 2.6365F, -0.419F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.094F)), PartPose.offsetAndRotation(-0.0949F, 5.8564F, 1.2019F, 0.8235F, 0.0702F, -0.0519F));

		PartDefinition cube_r504 = bone2.addOrReplaceChild("cube_r504", CubeListBuilder.create().texOffs(19, 93).addBox(-0.818F, -2.9549F, -0.1159F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.1435F, 7.9542F, 3.041F, 0.6489F, 0.0702F, -0.0519F));

		PartDefinition cube_r505 = bone2.addOrReplaceChild("cube_r505", CubeListBuilder.create().texOffs(80, 9).addBox(-0.5107F, -0.985F, 0.9313F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.4949F, 3.0564F, -1.5981F, 0.5673F, -0.0024F, -0.0348F));

		PartDefinition cube_r506 = bone2.addOrReplaceChild("cube_r506", CubeListBuilder.create().texOffs(14, 90).addBox(-0.5F, -2.0F, -0.6F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(-0.4887F, 3.7356F, 1.1596F, 0.3927F, -0.0024F, -0.0348F));

		PartDefinition cube_r507 = bone2.addOrReplaceChild("cube_r507", CubeListBuilder.create().texOffs(7, 80).addBox(-0.5F, -2.85F, -0.45F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5639F, 2.8966F, -0.7132F, 0.0262F, -0.0349F, 0.0F));

		PartDefinition cube_r508 = bone2.addOrReplaceChild("cube_r508", CubeListBuilder.create().texOffs(80, 4).addBox(-0.9997F, -2.0655F, -1.9211F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1018F, 0.0856F, 0.3707F, 0.0698F, -0.0349F, -0.4363F));

		PartDefinition cube_r509 = bone2.addOrReplaceChild("cube_r509", CubeListBuilder.create().texOffs(99, 39).addBox(-0.5F, -1.6F, -1.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-1.1697F, -0.7835F, 3.2516F, 1.789F, -0.0349F, -0.4363F));

		PartDefinition cube_r510 = bone2.addOrReplaceChild("cube_r510", CubeListBuilder.create().texOffs(20, 107).addBox(-0.5F, 0.875F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(99, 35).addBox(-0.5F, -1.125F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.1697F, -0.7835F, 3.2516F, 1.1345F, -0.0349F, -0.4363F));

		PartDefinition cube_r511 = bone2.addOrReplaceChild("cube_r511", CubeListBuilder.create().texOffs(87, 32).addBox(-0.9997F, -1.0662F, 0.102F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-0.1018F, 0.0856F, 0.3707F, 0.1309F, -0.0349F, -0.4363F));

		PartDefinition cube_r512 = bone2.addOrReplaceChild("cube_r512", CubeListBuilder.create().texOffs(87, 28).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-1.4223F, -1.5707F, 0.2808F, -0.1745F, -0.0349F, -0.4363F));

		PartDefinition bone3 = Hips.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.7115F, -0.2261F, -1.0678F, -0.1396F, 0.0F, -0.1745F));

		PartDefinition cube_r513 = bone3.addOrReplaceChild("cube_r513", CubeListBuilder.create().texOffs(87, 36).mirror().addBox(-0.5F, -0.9F, -1.6F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(0.5834F, -0.058F, -3.1845F, -2.5307F, 0.0349F, 0.4363F));

		PartDefinition cube_r514 = bone3.addOrReplaceChild("cube_r514", CubeListBuilder.create().texOffs(10, 107).mirror().addBox(-0.5F, -0.675F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.7904F, -0.5184F, -3.3848F, -1.3526F, 0.0349F, 0.4363F));

		PartDefinition cube_r515 = bone3.addOrReplaceChild("cube_r515", CubeListBuilder.create().texOffs(80, 29).mirror().addBox(-0.5F, 0.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(1.3373F, -1.5078F, -1.1656F, 0.0524F, 0.0349F, 0.4363F));

		PartDefinition cube_r516 = bone3.addOrReplaceChild("cube_r516", CubeListBuilder.create().texOffs(107, 6).mirror().addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(1.2376F, -1.4555F, -3.12F, 0.3927F, 0.0349F, 0.4363F));

		PartDefinition cube_r517 = bone3.addOrReplaceChild("cube_r517", CubeListBuilder.create().texOffs(106, 80).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.5179F, 0.2189F, -1.534F, -0.7505F, 0.0349F, 0.4363F));

		PartDefinition cube_r518 = bone3.addOrReplaceChild("cube_r518", CubeListBuilder.create().texOffs(80, 39).mirror().addBox(-0.5F, -0.6F, -0.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.002F)).mirror(false), PartPose.offsetAndRotation(0.5363F, 3.6341F, 3.9211F, 2.0761F, -0.031F, 0.0821F));

		PartDefinition cube_r519 = bone3.addOrReplaceChild("cube_r519", CubeListBuilder.create().texOffs(40, 52).mirror().addBox(-0.5F, -0.5F, -0.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.5363F, 3.6341F, 3.9211F, -2.7236F, -0.031F, 0.0821F));

		PartDefinition cube_r520 = bone3.addOrReplaceChild("cube_r520", CubeListBuilder.create().texOffs(71, 49).mirror().addBox(-0.2913F, -3.3833F, -5.4978F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.6684F, 0.4797F, 1.279F, 3.1232F, -0.031F, 0.0821F));

		PartDefinition cube_r521 = bone3.addOrReplaceChild("cube_r521", CubeListBuilder.create().texOffs(57, 0).mirror().addBox(-0.2913F, -1.1141F, -4.8368F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.6684F, 0.4797F, 1.279F, 2.5996F, -0.031F, 0.0821F));

		PartDefinition cube_r522 = bone3.addOrReplaceChild("cube_r522", CubeListBuilder.create().texOffs(80, 106).mirror().addBox(-0.5F, -0.6052F, -1.137F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.6684F, 1.3797F, 2.279F, 2.3389F, 0.0337F, 0.009F));

		PartDefinition cube_r523 = bone3.addOrReplaceChild("cube_r523", CubeListBuilder.create().texOffs(58, 99).mirror().addBox(-0.5F, -1.0F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(0.6593F, 0.8616F, 2.0185F, 0.1571F, 0.0349F, 0.0F));

		PartDefinition cube_r524 = bone3.addOrReplaceChild("cube_r524", CubeListBuilder.create().texOffs(27, 80).mirror().addBox(-0.5F, -0.2F, -1.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.6212F, 0.9861F, 0.9263F, 0.8116F, 0.0349F, 0.0F));

		PartDefinition cube_r525 = bone3.addOrReplaceChild("cube_r525", CubeListBuilder.create().texOffs(0, 64).mirror().addBox(-0.5F, -3.1F, -0.325F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.008F)).mirror(false), PartPose.offsetAndRotation(0.5887F, 3.2056F, -0.0029F, 0.1134F, 0.0349F, 0.0F));

		PartDefinition cube_r526 = bone3.addOrReplaceChild("cube_r526", CubeListBuilder.create().texOffs(30, 101).mirror().addBox(-0.4893F, -0.5798F, 1.0475F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.4949F, 3.0564F, -1.5981F, 1.0036F, 0.0024F, 0.0348F));

		PartDefinition cube_r527 = bone3.addOrReplaceChild("cube_r527", CubeListBuilder.create().texOffs(71, 44).mirror().addBox(0.0433F, -0.3326F, -7.9375F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.2699F, 4.6064F, -0.0981F, 2.3752F, -0.0688F, 0.1217F));

		PartDefinition cube_r528 = bone3.addOrReplaceChild("cube_r528", CubeListBuilder.create().texOffs(106, 77).mirror().addBox(0.0433F, -8.6918F, -0.0015F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.2699F, 4.6064F, -0.0981F, -2.2499F, -0.0688F, 0.1217F));

		PartDefinition cube_r529 = bone3.addOrReplaceChild("cube_r529", CubeListBuilder.create().texOffs(0, 88).mirror().addBox(-0.5F, -0.6F, -1.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.099F)).mirror(false), PartPose.offsetAndRotation(-0.1229F, 8.8559F, 5.9729F, -0.0683F, -0.0688F, 0.1217F));

		PartDefinition cube_r530 = bone3.addOrReplaceChild("cube_r530", CubeListBuilder.create().texOffs(80, 34).mirror().addBox(-0.5F, -0.8F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(-0.1229F, 8.8559F, 5.9729F, 0.4117F, -0.0688F, 0.1217F));

		PartDefinition cube_r531 = bone3.addOrReplaceChild("cube_r531", CubeListBuilder.create().texOffs(51, 87).mirror().addBox(-0.5F, -2.1F, -0.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(-0.3163F, 9.5873F, 7.4687F, 0.8044F, -0.0688F, 0.1217F));

		PartDefinition cube_r532 = bone3.addOrReplaceChild("cube_r532", CubeListBuilder.create().texOffs(87, 44).mirror().addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.099F)).mirror(false), PartPose.offsetAndRotation(-0.3163F, 9.5873F, 7.4687F, 1.7643F, -0.0688F, 0.1217F));

		PartDefinition cube_r533 = bone3.addOrReplaceChild("cube_r533", CubeListBuilder.create().texOffs(87, 40).mirror().addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(-0.3484F, 10.164F, 6.9152F, 2.3752F, -0.0688F, 0.1217F));

		PartDefinition cube_r534 = bone3.addOrReplaceChild("cube_r534", CubeListBuilder.create().texOffs(33, 87).mirror().addBox(-0.5F, -0.5F, -0.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.099F)).mirror(false), PartPose.offsetAndRotation(-0.2301F, 9.5715F, 6.2557F, 1.9388F, -0.0688F, 0.1217F));

		PartDefinition cube_r535 = bone3.addOrReplaceChild("cube_r535", CubeListBuilder.create().texOffs(99, 43).mirror().addBox(-0.1821F, 2.6365F, -0.419F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.094F)).mirror(false), PartPose.offsetAndRotation(0.0949F, 5.8564F, 1.2019F, 0.8235F, -0.0702F, 0.0519F));

		PartDefinition cube_r536 = bone3.addOrReplaceChild("cube_r536", CubeListBuilder.create().texOffs(19, 93).mirror().addBox(-0.182F, -2.9549F, -0.1159F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.1435F, 7.9542F, 3.041F, 0.6489F, -0.0702F, 0.0519F));

		PartDefinition cube_r537 = bone3.addOrReplaceChild("cube_r537", CubeListBuilder.create().texOffs(80, 9).mirror().addBox(-0.4893F, -0.985F, 0.9313F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.4949F, 3.0564F, -1.5981F, 0.5673F, 0.0024F, 0.0348F));

		PartDefinition cube_r538 = bone3.addOrReplaceChild("cube_r538", CubeListBuilder.create().texOffs(14, 90).mirror().addBox(-0.5F, -2.0F, -0.6F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(0.4887F, 3.7356F, 1.1596F, 0.3927F, 0.0024F, 0.0348F));

		PartDefinition cube_r539 = bone3.addOrReplaceChild("cube_r539", CubeListBuilder.create().texOffs(7, 80).mirror().addBox(-0.5F, -2.85F, -0.45F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5639F, 2.8966F, -0.7132F, 0.0262F, 0.0349F, 0.0F));

		PartDefinition cube_r540 = bone3.addOrReplaceChild("cube_r540", CubeListBuilder.create().texOffs(80, 4).mirror().addBox(-0.0003F, -2.0655F, -1.9211F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1018F, 0.0856F, 0.3707F, 0.0698F, 0.0349F, 0.4363F));

		PartDefinition cube_r541 = bone3.addOrReplaceChild("cube_r541", CubeListBuilder.create().texOffs(99, 39).mirror().addBox(-0.5F, -1.6F, -1.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(1.1697F, -0.7835F, 3.2516F, 1.789F, 0.0349F, 0.4363F));

		PartDefinition cube_r542 = bone3.addOrReplaceChild("cube_r542", CubeListBuilder.create().texOffs(20, 107).mirror().addBox(-0.5F, 0.875F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(99, 35).mirror().addBox(-0.5F, -1.125F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.1697F, -0.7835F, 3.2516F, 1.1345F, 0.0349F, 0.4363F));

		PartDefinition cube_r543 = bone3.addOrReplaceChild("cube_r543", CubeListBuilder.create().texOffs(87, 32).mirror().addBox(-0.0003F, -1.0662F, 0.102F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(0.1018F, 0.0856F, 0.3707F, 0.1309F, 0.0349F, 0.4363F));

		PartDefinition cube_r544 = bone3.addOrReplaceChild("cube_r544", CubeListBuilder.create().texOffs(87, 28).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(1.4223F, -1.5707F, 0.2808F, -0.1745F, 0.0349F, 0.4363F));

		return LayerDefinition.create(meshdefinition, 115, 115);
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