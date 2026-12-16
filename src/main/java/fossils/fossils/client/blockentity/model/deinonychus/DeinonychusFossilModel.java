package fossils.fossils.client.blockentity.model.deinonychus;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class DeinonychusFossilModel extends SkullModelBase {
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

	public DeinonychusFossilModel(ModelPart root) {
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

		PartDefinition fossil = partdefinition.addOrReplaceChild("fossil", CubeListBuilder.create(), PartPose.offset(0.0F, 22.9F, 0.0F));

		PartDefinition root = fossil.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, -25.1F, 12.0F));

		PartDefinition Hips = root.addOrReplaceChild("Hips", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -4.9585F, -8.7531F, -0.3081F, 0.0F, 0.0F));

		PartDefinition cube_r1 = Hips.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(0, 0).addBox(-2.0F, -1.3698F, 1.4644F, 4.0F, 3.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 9.5283F, -6.4289F, -0.142F, 0.0F, 0.0F));

		PartDefinition cube_r2 = Hips.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(46, 109).addBox(0.0F, -2.3F, 0.1F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8188F, 0.8556F, -0.3229F, 0.0F, 0.0F));

		PartDefinition cube_r3 = Hips.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(47, 50).addBox(0.0F, -1.5F, -2.5F, 0.0F, 3.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.5642F, -1.5033F, -0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r4 = Hips.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 21).addBox(-0.5F, -2.8F, -4.5F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 1.9702F, 0.4353F, -0.0175F, 0.0F, 0.0F));

		PartDefinition Bodymiddle = Hips.addOrReplaceChild("Bodymiddle", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.01F, -0.3678F, -3.6167F, -0.0288F, -0.1308F, 0.0038F));

		PartDefinition cube_r5 = Bodymiddle.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(17, 28).addBox(-2.0F, -1.4353F, -2.4659F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 9.9724F, -2.5285F, -0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r6 = Bodymiddle.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(114, 98).mirror().addBox(-3.2375F, -1.8712F, -0.5598F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0568F, -2.9079F, 0.0056F, 0.3212F, -1.4982F));

		PartDefinition cube_r7 = Bodymiddle.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(100, 4).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0568F, -2.9079F, 0.1744F, 0.2711F, -0.9342F));

		PartDefinition cube_r8 = Bodymiddle.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(114, 106).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0568F, -2.9079F, 0.271F, 0.1408F, -0.4711F));

		PartDefinition cube_r9 = Bodymiddle.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(113, 46).mirror().addBox(-1.8817F, -0.4515F, -0.5598F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0568F, -0.8079F, 0.012F, 0.1541F, -1.237F));

		PartDefinition cube_r10 = Bodymiddle.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(82, 37).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0568F, -0.8079F, 0.075F, 0.1081F, -0.7638F));

		PartDefinition cube_r11 = Bodymiddle.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(82, 37).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0568F, -0.8079F, 0.075F, -0.1081F, 0.7638F));

		PartDefinition cube_r12 = Bodymiddle.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(113, 46).addBox(0.8817F, -0.4515F, -0.5598F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0568F, -0.8079F, 0.012F, -0.1541F, 1.237F));

		PartDefinition cube_r13 = Bodymiddle.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(114, 106).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0568F, -2.9079F, 0.271F, -0.1408F, 0.4711F));

		PartDefinition cube_r14 = Bodymiddle.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(100, 4).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0568F, -2.9079F, 0.1744F, -0.2711F, 0.9342F));

		PartDefinition cube_r15 = Bodymiddle.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(114, 98).addBox(2.2375F, -1.8712F, -0.5598F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0568F, -2.9079F, 0.0056F, -0.3212F, 1.4982F));

		PartDefinition cube_r16 = Bodymiddle.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(48, 75).addBox(-0.49F, -2.5F, 2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.1892F, -5.8242F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r17 = Bodymiddle.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(15, 107).addBox(0.01F, -2.6092F, -0.1729F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2961F, -1.2479F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r18 = Bodymiddle.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(85, 110).addBox(0.01F, -2.6814F, -0.0939F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3386F, -3.357F, -0.0873F, 0.0F, 0.0F));

		PartDefinition body = Bodymiddle.addOrReplaceChild("body", CubeListBuilder.create().texOffs(54, 112).addBox(0.01F, -3.0793F, -2.0269F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0392F, -3.4242F, -0.0524F, 0.0436F, -0.0023F));

		PartDefinition cube_r19 = body.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(23, 0).addBox(-2.0F, -1.4353F, -6.4659F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 9.8727F, 1.4143F, -0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r20 = body.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(55, 6).mirror().addBox(-6.2375F, -1.8712F, -0.5598F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.3837F, 0.0111F, 0.3908F, -1.4963F));

		PartDefinition cube_r21 = body.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(25, 74).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.3837F, 0.2182F, 0.327F, -0.9213F));

		PartDefinition cube_r22 = body.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(91, 16).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.3837F, 0.3341F, 0.1722F, -0.4612F));

		PartDefinition cube_r23 = body.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(101, 48).mirror().addBox(-4.2375F, -1.8712F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.4838F, 0.0111F, 0.3908F, -1.4963F));

		PartDefinition cube_r24 = body.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(102, 29).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.4838F, 0.2182F, 0.327F, -0.9213F));

		PartDefinition cube_r25 = body.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(115, 12).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.4838F, 0.3341F, 0.1722F, -0.4612F));

		PartDefinition cube_r26 = body.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(115, 12).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.4838F, 0.3341F, -0.1722F, 0.4612F));

		PartDefinition cube_r27 = body.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(102, 29).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.4838F, 0.2182F, -0.327F, 0.9213F));

		PartDefinition cube_r28 = body.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(101, 48).addBox(2.2375F, -1.8712F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.4838F, 0.0111F, -0.3908F, 1.4963F));

		PartDefinition cube_r29 = body.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(91, 16).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.3837F, 0.3341F, -0.1722F, 0.4612F));

		PartDefinition cube_r30 = body.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(25, 74).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.3837F, 0.2182F, -0.327F, 0.9213F));

		PartDefinition cube_r31 = body.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(55, 6).addBox(2.2375F, -1.8712F, -0.5598F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.3837F, 0.0111F, -0.3908F, 1.4963F));

		PartDefinition cube_r32 = body.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(62, 34).addBox(-0.49F, -2.5F, -1.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.15F, -2.4F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r33 = body.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(106, 98).addBox(0.01F, -2.7961F, -0.023F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2F, -4.0F, 0.0175F, 0.0F, 0.0F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1981F, -3.9083F, 0.0526F, 0.0871F, 0.0046F));

		PartDefinition cube_r34 = body2.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(30, 51).mirror().addBox(-9.2375F, -1.8712F, -0.5598F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.3838F, 0.0153F, 0.4781F, -1.4423F));

		PartDefinition cube_r35 = body2.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(78, 70).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.3838F, 0.2731F, 0.3978F, -0.8497F));

		PartDefinition cube_r36 = body2.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(92, 80).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.3838F, 0.4128F, 0.2129F, -0.394F));

		PartDefinition cube_r37 = body2.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(51, 32).mirror().addBox(-8.2375F, -1.8712F, -0.5598F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.3838F, -0.0081F, 0.411F, -1.4353F));

		PartDefinition cube_r38 = body2.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(111, 104).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.3838F, 0.3427F, 0.1977F, -0.3911F));

		PartDefinition cube_r39 = body2.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(97, 88).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.3838F, 0.2142F, 0.3536F, -0.8542F));

		PartDefinition cube_r40 = body2.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(97, 88).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.3838F, 0.2142F, -0.3536F, 0.8542F));

		PartDefinition cube_r41 = body2.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(111, 104).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.3838F, 0.3427F, -0.1977F, 0.3911F));

		PartDefinition cube_r42 = body2.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(51, 32).addBox(2.2375F, -1.8712F, -0.5598F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.3838F, -0.0081F, -0.411F, 1.4353F));

		PartDefinition cube_r43 = body2.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(92, 80).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.3838F, 0.4128F, -0.2129F, 0.394F));

		PartDefinition cube_r44 = body2.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(78, 70).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.3838F, 0.2731F, -0.3978F, 0.8497F));

		PartDefinition cube_r45 = body2.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(30, 51).addBox(2.2375F, -1.8712F, -0.5598F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.3838F, 0.0153F, -0.4781F, 1.4423F));

		PartDefinition cube_r46 = body2.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(55, 0).addBox(-0.49F, -2.5F, -1.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.15F, -2.4F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r47 = body2.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(85, 105).addBox(0.01F, -2.5513F, -0.0922F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.328F, -1.9347F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r48 = body2.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(18, 107).addBox(0.01F, -2.5F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.1535F, -3.5038F, 0.2007F, 0.0F, 0.0F));

		PartDefinition Bodyfront = body2.addOrReplaceChild("Bodyfront", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0679F, -4.0053F, 0.2553F, 0.0422F, 0.011F));

		PartDefinition cube_r49 = Bodyfront.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(63, 115).addBox(0.01F, -1.6818F, -0.0391F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2872F, -1.9452F, 0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r50 = Bodyfront.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(113, 113).addBox(0.01F, -1.5018F, -0.0314F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0872F, -3.9452F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r51 = Bodyfront.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(38, 16).mirror().addBox(-4.437F, 0.2124F, -0.5305F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.2811F, 8.7469F, -2.2945F, 0.1308F, 1.0392F, 0.1378F));

		PartDefinition cube_r52 = Bodyfront.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(62, 40).mirror().addBox(-2.3897F, 0.1894F, -0.5441F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.2811F, 8.7469F, -2.2945F, 0.2908F, 0.6336F, 0.4595F));

		PartDefinition cube_r53 = Bodyfront.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(23, 8).mirror().addBox(-5.8406F, 0.2146F, -0.5206F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.1577F, 8.9316F, -2.6079F, 0.1002F, 1.2257F, 0.0973F));

		PartDefinition cube_r54 = Bodyfront.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(103, 14).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.154F, -1.4838F, 0.1475F, 0.2636F, -0.8553F));

		PartDefinition cube_r55 = Bodyfront.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(51, 30).mirror().addBox(-9.2375F, -1.8712F, -0.5598F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.154F, -1.4838F, -0.0132F, 0.301F, -1.4179F));

		PartDefinition cube_r56 = Bodyfront.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(115, 58).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.154F, -1.4838F, 0.2441F, 0.1457F, -0.3888F));

		PartDefinition cube_r57 = Bodyfront.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(53, 13).mirror().addBox(-8.2375F, -1.8712F, -0.5598F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.329F, -3.5088F, 0.0253F, 0.3795F, -1.4702F));

		PartDefinition cube_r58 = Bodyfront.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(102, 86).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.329F, -3.5088F, 0.2234F, 0.3104F, -0.8989F));

		PartDefinition cube_r59 = Bodyfront.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(115, 52).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.329F, -3.5088F, 0.3312F, 0.1551F, -0.441F));

		PartDefinition cube_r60 = Bodyfront.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(115, 52).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.329F, -3.5088F, 0.3312F, -0.1551F, 0.441F));

		PartDefinition cube_r61 = Bodyfront.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(102, 86).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.329F, -3.5088F, 0.2234F, -0.3104F, 0.8989F));

		PartDefinition cube_r62 = Bodyfront.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(53, 13).addBox(2.2375F, -1.8712F, -0.5598F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.329F, -3.5088F, 0.0253F, -0.3795F, 1.4702F));

		PartDefinition cube_r63 = Bodyfront.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(115, 58).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.154F, -1.4838F, 0.2441F, -0.1457F, 0.3888F));

		PartDefinition cube_r64 = Bodyfront.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(51, 30).addBox(2.2375F, -1.8712F, -0.5598F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.154F, -1.4838F, -0.0132F, -0.301F, 1.4179F));

		PartDefinition cube_r65 = Bodyfront.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(103, 14).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.154F, -1.4838F, 0.1475F, -0.2636F, 0.8553F));

		PartDefinition cube_r66 = Bodyfront.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(23, 8).addBox(-0.1594F, 0.2146F, -0.5206F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1777F, 8.9316F, -2.6079F, 0.1002F, -1.2257F, -0.0973F));

		PartDefinition cube_r67 = Bodyfront.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(62, 40).addBox(-0.6103F, 0.1894F, -0.5441F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3011F, 8.7469F, -2.2945F, 0.2908F, -0.6336F, -0.4595F));

		PartDefinition cube_r68 = Bodyfront.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(38, 16).addBox(-0.563F, 0.2124F, -0.5305F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3011F, 8.7469F, -2.2945F, 0.1308F, -1.0392F, -0.1378F));

		PartDefinition cube_r69 = Bodyfront.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(51, 23).addBox(-0.49F, -0.75F, -4.8F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.4128F, -0.1452F, 0.0524F, 0.0F, 0.0F));

		PartDefinition Neckbase = Bodyfront.addOrReplaceChild("Neckbase", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.3433F, -5.038F, 0.2276F, 0.0F, 0.0F));

		PartDefinition cube_r70 = Neckbase.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(114, 31).addBox(0.01F, -1.45F, -0.8F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4337F, -0.093F, -0.2712F, 0.0F, 0.0F));

		PartDefinition cube_r71 = Neckbase.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(76, 77).mirror().addBox(0.0061F, -0.7776F, -0.1522F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(-0.99F, 9.0652F, -0.2576F, -0.6007F, -0.2175F, 0.1468F));

		PartDefinition cube_r72 = Neckbase.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(60, 48).mirror().addBox(-5.2375F, -1.8712F, -0.5599F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.2017F, -0.4429F, 0.1537F, 0.255F, -1.5251F));

		PartDefinition cube_r73 = Neckbase.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(69, 60).mirror().addBox(-2.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.2017F, -0.4429F, 0.2624F, 0.1404F, -0.9852F));

		PartDefinition cube_r74 = Neckbase.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(57, 78).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.2017F, -0.4429F, 0.2911F, -0.0145F, -0.5388F));

		PartDefinition cube_r75 = Neckbase.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(57, 78).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.2017F, -0.4429F, 0.2911F, 0.0145F, 0.5388F));

		PartDefinition cube_r76 = Neckbase.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(69, 60).addBox(0.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.2017F, -0.4429F, 0.2624F, -0.1404F, 0.9852F));

		PartDefinition cube_r77 = Neckbase.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(60, 48).addBox(2.2375F, -1.8712F, -0.5599F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.2017F, -0.4429F, 0.1537F, -0.255F, 1.5251F));

		PartDefinition cube_r78 = Neckbase.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(76, 77).addBox(-1.0061F, -0.7776F, -0.1522F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(1.01F, 9.0652F, -0.2576F, -0.6007F, 0.2175F, -0.1468F));

		PartDefinition cube_r79 = Neckbase.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(64, 15).addBox(-1.0F, -0.7776F, 0.0236F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 9.0652F, -0.2576F, -0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r80 = Neckbase.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(21, 65).addBox(-1.0F, -0.7851F, 0.0619F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 7.0002F, -2.4337F, -0.7592F, 0.0F, 0.0F));

		PartDefinition cube_r81 = Neckbase.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(64, 25).addBox(-1.0F, -3.9371F, 0.9811F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 4.4622F, -6.6583F, -1.2217F, 0.0F, 0.0F));

		PartDefinition cube_r82 = Neckbase.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(90, 82).addBox(-0.49F, -1.0987F, 3.4368F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2314F, -5.2422F, -0.1745F, 0.0F, 0.0F));

		PartDefinition neck = Neckbase.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1067F, -1.8084F, -0.7418F, 0.0F, 0.0F));

		PartDefinition cube_r83 = neck.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(23, 114).addBox(0.01F, -1.682F, -0.1524F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, -0.8598F, -3.8812F, -0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r84 = neck.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(20, 114).addBox(0.01F, -2.282F, -1.2524F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, -0.2172F, -0.6879F, 0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r85 = neck.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(69, 80).mirror().addBox(-0.0056F, -0.5394F, -0.0594F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.1036F, -3.8816F, -0.3664F, -0.1739F, -0.0076F));

		PartDefinition cube_r86 = neck.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(21, 81).mirror().addBox(-0.0056F, -0.5394F, -0.0594F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0851F, -1.8967F, -0.3221F, -0.1304F, -0.0115F));

		PartDefinition cube_r87 = neck.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(21, 81).addBox(0.0056F, -0.5394F, -0.0594F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0851F, -1.8967F, -0.3221F, 0.1304F, 0.0115F));

		PartDefinition cube_r88 = neck.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(69, 80).addBox(0.0056F, -0.5394F, -0.0594F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.1036F, -3.8816F, -0.3664F, 0.1739F, 0.0076F));

		PartDefinition cube_r89 = neck.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(58, 50).addBox(-0.49F, -0.682F, -3.2524F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, -0.2172F, -0.6879F, -0.0175F, 0.0F, 0.0F));

		PartDefinition Neckmiddle = neck.addOrReplaceChild("Neckmiddle", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.3382F, -3.6729F, -0.7023F, -0.0848F, -0.0998F));

		PartDefinition cube_r90 = Neckmiddle.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(91, 96).addBox(0.01F, -1.3328F, -0.0025F, 0.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 0.0827F, -4.0526F, 0.2443F, 0.0F, 0.0F));

		PartDefinition cube_r91 = Neckmiddle.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(26, 114).addBox(0.01F, -1.4828F, -1.0025F, 0.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, -0.2878F, -1.0739F, 0.2443F, 0.0F, 0.0F));

		PartDefinition cube_r92 = Neckmiddle.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(20, 99).mirror().addBox(0.0152F, -0.4037F, 0.0518F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.6443F, -2.2072F, 0.0007F, -0.1304F, -0.0115F));

		PartDefinition cube_r93 = Neckmiddle.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(98, 21).mirror().addBox(-0.1973F, -0.2718F, -0.0566F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.295F, 0.6432F, -3.6945F, -0.1563F, -0.1304F, -0.0115F));

		PartDefinition cube_r94 = Neckmiddle.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(98, 21).addBox(0.1973F, -0.2718F, -0.0566F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.315F, 0.6432F, -3.6945F, -0.1563F, 0.1304F, 0.0115F));

		PartDefinition cube_r95 = Neckmiddle.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(20, 99).addBox(-0.0152F, -0.4037F, 0.0518F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.6443F, -2.2072F, 0.0007F, 0.1304F, 0.0115F));

		PartDefinition cube_r96 = Neckmiddle.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(7, 58).addBox(-0.49F, -0.6828F, -3.4025F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 0.2422F, -0.5849F, 0.1571F, 0.0F, 0.0F));

		PartDefinition neck2 = Neckmiddle.addOrReplaceChild("neck2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1322F, -3.9733F, -0.0859F, -0.123F, -0.3518F));

		PartDefinition cube_r97 = neck2.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(114, 27).addBox(0.0F, -1.425F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 0.709F, -1.8311F, 0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r98 = neck2.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(73, 34).addBox(-0.49F, -0.6F, -2.9F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, 0.5228F, 0.1852F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r99 = neck2.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(98, 0).mirror().addBox(0.0233F, -0.7767F, 0.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 1.7951F, -1.502F, 0.3149F, -0.1304F, -0.0115F));

		PartDefinition cube_r100 = neck2.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(98, 0).addBox(-0.0233F, -0.7767F, 0.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 1.7951F, -1.502F, 0.3149F, 0.1304F, 0.0115F));

		PartDefinition neck5 = neck2.addOrReplaceChild("neck5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.2207F, -2.7613F, 0.4863F, -0.1546F, -0.0812F));

		PartDefinition cube_r101 = neck5.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(113, 109).addBox(0.0F, -1.225F, -1.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(29, 114).addBox(0.0F, -1.325F, 1.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.014F, 0.7967F, -1.7935F, 0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r102 = neck5.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(16, 74).addBox(-0.49F, -0.6F, -2.9F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.004F, 0.6105F, 0.2228F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r103 = neck5.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(98, 12).mirror().addBox(0.0233F, -0.9767F, 1.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(99, 36).mirror().addBox(-0.1897F, -0.7279F, -0.4706F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.494F, 1.8828F, -1.4644F, 0.3149F, -0.1304F, -0.0115F));

		PartDefinition cube_r104 = neck5.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(99, 36).addBox(0.1897F, -0.7279F, -0.4706F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(98, 12).addBox(-0.0233F, -0.9767F, 1.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.514F, 1.8828F, -1.4644F, 0.3149F, 0.1304F, 0.0115F));

		PartDefinition neck6 = neck5.addOrReplaceChild("neck6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.275F, -2.625F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r105 = neck6.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(60, 115).addBox(0.0F, -1.025F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.014F, 0.7967F, -1.8685F, 0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r106 = neck6.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(83, 91).addBox(-0.49F, -0.6F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.004F, 0.6105F, 0.1478F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r107 = neck6.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(105, 88).mirror().addBox(0.0233F, -0.8767F, 0.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.494F, 1.8828F, -1.5394F, 0.3149F, -0.1304F, -0.0115F));

		PartDefinition cube_r108 = neck6.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(105, 88).addBox(-0.0233F, -0.8767F, 0.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.514F, 1.8828F, -1.5394F, 0.3149F, 0.1304F, 0.0115F));

		PartDefinition Head = neck6.addOrReplaceChild("Head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.01F, 1.7025F, -1.5219F, 0.5305F, 0.1277F, -0.1774F));

		PartDefinition cube_r109 = Head.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(64, 20).addBox(-1.5F, -1.225F, -1.0F, 3.0F, 2.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.004F, -0.49F, -1.3149F, -1.6319F, 0.0F, 0.0F));

		PartDefinition cube_r110 = Head.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(82, 34).addBox(-1.5F, -0.1F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.004F, -1.3425F, -2.3857F, 2.1642F, 0.0F, 0.0F));

		PartDefinition cube_r111 = Head.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(0, 52).addBox(-1.5F, -0.5F, -2.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.014F)), PartPose.offsetAndRotation(0.004F, -0.2181F, -1.744F, 0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r112 = Head.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(0, 82).addBox(-1.5F, -0.4F, -1.6F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, 0.8813F, 0.7064F, 0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r113 = Head.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(78, 66).addBox(-1.5F, -1.2F, -0.5F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.004F, 0.1781F, -0.4405F, -0.3229F, 0.0F, 0.0F));

		PartDefinition cube_r114 = Head.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(37, 81).addBox(-1.5F, -2.0F, -0.3F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.004F, 2.2391F, -0.7857F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r115 = Head.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(68, 62).addBox(-1.5F, -0.375F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.9188F, -1.6205F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r116 = Head.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(78, 55).addBox(-1.5F, 0.8944F, -0.7385F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 1.1918F, -3.148F, 1.6755F, 0.0F, 0.0F));

		PartDefinition cube_r117 = Head.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(28, 81).addBox(-1.5F, -0.6154F, -0.9831F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 1.1918F, -3.148F, 3.1154F, 0.0F, 0.0F));

		PartDefinition cube_r118 = Head.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(68, 30).addBox(-1.5F, 0.0311F, -1.9816F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 1.7918F, -3.148F, -1.6319F, 0.0F, 0.0F));

		PartDefinition cube_r119 = Head.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(75, 15).addBox(-1.5F, -2.9546F, -2.0303F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 1.7918F, -3.148F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r120 = Head.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(0, 89).addBox(-0.5F, -0.6F, -0.95F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.004F, 2.0557F, -12.5359F, 3.0631F, 0.0F, 0.0F));

		PartDefinition cube_r121 = Head.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(31, 108).addBox(-0.5F, -0.95F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.004F, 0.9625F, -13.0009F, -2.0071F, 0.0F, 0.0F));

		PartDefinition cube_r122 = Head.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(109, 49).addBox(-0.5F, 0.4786F, 0.0215F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(26, 108).addBox(-0.5F, -0.0214F, 0.0215F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.004F, 0.2218F, -11.8269F, -1.0385F, 0.0F, 0.0F));

		PartDefinition cube_r123 = Head.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(88, 61).addBox(-1.2F, 0.0117F, 0.0177F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.704F, 0.2238F, -11.8179F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r124 = Head.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(88, 57).addBox(-1.2F, -0.0332F, -0.0012F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.704F, -0.4762F, -10.0179F, 0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r125 = Head.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(79, 95).addBox(-0.5F, -0.025F, 0.45F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(79, 63).addBox(-1.0F, -0.025F, 1.45F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.496F, -1.6035F, -6.8096F, 0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r126 = Head.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(88, 29).addBox(-1.2F, 0.0591F, -0.0014F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.704F, -1.2339F, -8.2755F, 0.288F, 0.0F, 0.0F));

		PartDefinition cube_r127 = Head.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(78, 51).addBox(-1.5F, -0.925F, -0.725F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.004F, -1.3611F, -2.2576F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r128 = Head.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(78, 47).addBox(-1.5F, -0.05F, -0.925F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.004F, -2.3861F, -2.4799F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r129 = Head.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(78, 43).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.004F, -1.9614F, -4.3768F, 0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r130 = Head.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(79, 59).addBox(-1.5F, 0.0F, 0.1F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F))
				.texOffs(78, 39).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.004F, -2.1921F, -4.4318F, 0.1833F, 0.0F, 0.0F));

		PartDefinition cube_r131 = Head.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(84, 5).addBox(-1.5F, -0.5582F, 0.0161F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.004F, -2.4487F, -2.4217F, -1.5882F, 0.0F, 0.0F));

		PartDefinition cube_r132 = Head.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(108, 25).addBox(-0.5F, -0.9582F, -0.0089F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.004F, -2.4487F, -2.4217F, -1.6755F, 0.0F, 0.0F));

		PartDefinition cube_r133 = Head.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(83, 87).addBox(-0.5F, 0.5979F, -0.104F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F))
				.texOffs(101, 98).addBox(-0.5F, 0.1479F, 1.696F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F))
				.texOffs(91, 100).addBox(-0.5F, 0.1479F, 0.896F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.004F, -2.6003F, -2.377F, -0.096F, 0.0F, 0.0F));

		PartDefinition Lowerjawbase = Head.addOrReplaceChild("Lowerjawbase", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.8665F, -0.0063F, 0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r134 = Lowerjawbase.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(85, 78).mirror().addBox(0.3F, -0.4538F, -1.8836F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-2.0294F, 0.4995F, 0.3126F, 0.3622F, -0.0349F, 0.0F));

		PartDefinition cube_r135 = Lowerjawbase.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(84, 25).mirror().addBox(-0.6319F, 0.2218F, 2.2107F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(105, 95).mirror().addBox(-0.6319F, 0.2218F, 3.6107F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.004F, 1.6946F, -3.0149F, 0.2806F, -0.1565F, 0.0384F));

		PartDefinition cube_r136 = Lowerjawbase.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(21, 86).mirror().addBox(-0.6319F, -0.3327F, 0.9481F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.004F, 1.6946F, -3.0149F, 0.0624F, -0.1565F, 0.0384F));

		PartDefinition cube_r137 = Lowerjawbase.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(87, 37).mirror().addBox(-0.3146F, -0.7301F, -0.3529F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.004F, 1.6946F, -3.0149F, -0.2467F, -0.4178F, 0.0208F));

		PartDefinition cube_r138 = Lowerjawbase.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(91, 22).mirror().addBox(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.209F)).mirror(false), PartPose.offsetAndRotation(-1.1481F, 1.4324F, -2.0006F, -1.2086F, -0.0349F, 0.0F));

		PartDefinition cube_r139 = Lowerjawbase.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(87, 41).mirror().addBox(0.3F, 1.6598F, -1.5324F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.202F)).mirror(false)
				.texOffs(90, 86).mirror().addBox(0.3F, 2.2598F, -1.5324F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.202F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, -1.3657F, -0.0349F, 0.0F));

		PartDefinition cube_r140 = Lowerjawbase.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(28, 91).mirror().addBox(0.3F, 3.2326F, -0.2314F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.202F)).mirror(false)
				.texOffs(87, 45).mirror().addBox(0.3F, 2.6576F, -0.2314F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.202F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, -1.7933F, -0.0349F, 0.0F));

		PartDefinition cube_r141 = Lowerjawbase.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(99, 40).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false), PartPose.offsetAndRotation(-1.0948F, 2.0649F, -3.5265F, -2.9889F, -0.0349F, 0.0F));

		PartDefinition cube_r142 = Lowerjawbase.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(80, 105).mirror().addBox(-0.2047F, 3.9023F, -0.2111F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, -1.5882F, -0.1571F, 0.0F));

		PartDefinition cube_r143 = Lowerjawbase.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(98, 25).mirror().addBox(-0.2047F, 5.362F, -0.4898F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.205F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, -1.6057F, -0.1571F, 0.0F));

		PartDefinition cube_r144 = Lowerjawbase.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(15, 98).mirror().addBox(-0.5F, -1.375F, -0.475F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false), PartPose.offsetAndRotation(-0.6532F, 1.5248F, -7.0539F, -1.4224F, -0.1571F, 0.0F));

		PartDefinition cube_r145 = Lowerjawbase.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(94, 104).mirror().addBox(-0.2047F, 3.8802F, -0.1795F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.205F)).mirror(false)
				.texOffs(103, 109).mirror().addBox(-0.2047F, 3.9302F, -0.5795F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.205F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, -1.693F, -0.1571F, 0.0F));

		PartDefinition cube_r146 = Lowerjawbase.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(103, 31).mirror().addBox(0.3F, 2.1054F, -0.2702F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, -1.741F, -0.0349F, 0.0F));

		PartDefinition cube_r147 = Lowerjawbase.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(87, 49).mirror().addBox(-0.5F, -0.5F, -1.475F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-1.1662F, 1.2107F, -1.4834F, -1.2392F, -0.0349F, 0.0F));

		PartDefinition cube_r148 = Lowerjawbase.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(30, 95).mirror().addBox(0.3F, -1.2443F, -1.193F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, -1.4661F, -0.0349F, 0.0F));

		PartDefinition cube_r149 = Lowerjawbase.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(99, 50).mirror().addBox(0.3F, -0.2802F, -0.0826F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, 1.6057F, -0.0349F, 0.0F));

		PartDefinition cube_r150 = Lowerjawbase.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(107, 65).mirror().addBox(0.3F, -0.9793F, -2.1739F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, -0.0175F, -0.0349F, 0.0F));

		PartDefinition cube_r151 = Lowerjawbase.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(87, 53).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-1.1156F, -0.1842F, -2.9322F, 0.0262F, -0.0349F, 0.0F));

		PartDefinition cube_r152 = Lowerjawbase.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(107, 68).mirror().addBox(0.3F, -1.6489F, -3.2666F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, 0.0393F, -0.0349F, 0.0F));

		PartDefinition cube_r153 = Lowerjawbase.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(62, 87).mirror().addBox(0.3F, -0.8284F, -4.3084F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, -0.048F, -0.0349F, 0.0F));

		PartDefinition cube_r154 = Lowerjawbase.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(107, 71).mirror().addBox(-0.5F, -0.5F, -0.525F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-1.0884F, 0.1814F, -3.7103F, -1.4879F, -0.0349F, 0.0F));

		PartDefinition cube_r155 = Lowerjawbase.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(87, 66).mirror().addBox(-0.2047F, -2.1579F, -5.7282F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, 0.1789F, -0.1571F, 0.0F));

		PartDefinition cube_r156 = Lowerjawbase.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(75, 5).mirror().addBox(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.6183F, 0.7465F, -7.2747F, 0.1833F, -0.1571F, 0.0F));

		PartDefinition cube_r157 = Lowerjawbase.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(75, 10).mirror().addBox(-0.2047F, -1.3113F, -8.4212F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, 0.096F, -0.1571F, 0.0F));

		PartDefinition cube_r158 = Lowerjawbase.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(25, 100).mirror().addBox(-0.6722F, -1.0077F, -4.3592F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.204F, 1.1644F, -8.3135F, 0.0175F, -0.0698F, 0.0F));

		PartDefinition cube_r159 = Lowerjawbase.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(30, 100).mirror().addBox(-0.6722F, -0.5989F, -3.6776F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(35, 100).mirror().addBox(-0.6722F, -0.7989F, -2.8776F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(100, 54).mirror().addBox(-0.6722F, -0.9989F, -2.0776F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.204F, 1.1644F, -8.3135F, -0.1134F, -0.0698F, 0.0F));

		PartDefinition cube_r160 = Lowerjawbase.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(100, 58).mirror().addBox(-0.6722F, -1.1644F, -1.2224F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(70, 100).mirror().addBox(-0.6722F, -1.3644F, -0.4224F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.204F, 1.1644F, -8.3135F, -0.0262F, -0.0698F, 0.0F));

		PartDefinition cube_r161 = Lowerjawbase.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(107, 74).mirror().addBox(-0.1302F, -1.1528F, -7.704F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(107, 77).mirror().addBox(-0.1302F, -1.1528F, -6.904F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, -0.0262F, -0.1571F, 0.0F));

		PartDefinition cube_r162 = Lowerjawbase.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(76, 87).mirror().addBox(-0.5F, -0.525F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.3936F, 1.0724F, -9.1382F, 0.096F, -0.0698F, 0.0F));

		PartDefinition cube_r163 = Lowerjawbase.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(58, 56).mirror().addBox(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.2963F, 1.5509F, -10.5298F, 0.0785F, -0.0698F, 0.0F));

		PartDefinition cube_r164 = Lowerjawbase.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(35, 95).mirror().addBox(-0.5F, -2.8F, -0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.195F, 1.0556F, -12.4782F, -1.4748F, -0.0698F, 0.0F));

		PartDefinition cube_r165 = Lowerjawbase.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(107, 80).mirror().addBox(-0.7467F, -1.3094F, -4.3754F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.195F)).mirror(false), PartPose.offsetAndRotation(-0.204F, 1.9644F, -8.8135F, 0.0524F, -0.0698F, 0.0F));

		PartDefinition cube_r166 = Lowerjawbase.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(112, 73).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.1573F, 1.6845F, -13.0178F, -0.6021F, -0.0698F, 0.0F));

		PartDefinition cube_r167 = Lowerjawbase.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(89, 104).mirror().addBox(-0.7467F, 1.7785F, 0.332F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-0.204F, 1.1644F, -8.3135F, -1.6057F, -0.0698F, 0.0F));

		PartDefinition cube_r168 = Lowerjawbase.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(95, 55).mirror().addBox(-0.5F, -2.2F, -0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.194F)).mirror(false), PartPose.offsetAndRotation(-0.4493F, 2.0126F, -8.3412F, 1.6799F, -0.0698F, 0.0F));

		PartDefinition cube_r169 = Lowerjawbase.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(107, 83).mirror().addBox(0.175F, -0.9938F, -3.8345F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)).mirror(false)
				.texOffs(98, 109).mirror().addBox(0.175F, -0.9938F, -4.2095F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.6144F, -0.7135F, 0.0087F, -0.0349F, 0.0F));

		PartDefinition cube_r170 = Lowerjawbase.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(99, 106).mirror().addBox(0.175F, 2.3358F, -1.5421F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.304F)).mirror(false)
				.texOffs(15, 112).mirror().addBox(0.175F, 2.1858F, -1.5421F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.6144F, -0.7135F, -1.3875F, -0.0349F, 0.0F));

		PartDefinition cube_r171 = Lowerjawbase.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(108, 0).mirror().addBox(0.175F, -0.3752F, -3.0778F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.304F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.6144F, -0.7135F, -0.2531F, -0.0349F, 0.0F));

		PartDefinition cube_r172 = Lowerjawbase.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(108, 3).mirror().addBox(0.175F, -2.6163F, -1.2428F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.6144F, -0.7135F, 1.0559F, -0.0349F, 0.0F));

		PartDefinition cube_r173 = Lowerjawbase.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(108, 6).mirror().addBox(0.175F, -2.7498F, 0.2995F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.313F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.6144F, -0.7135F, 1.7977F, -0.0349F, 0.0F));

		PartDefinition cube_r174 = Lowerjawbase.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(108, 9).mirror().addBox(0.175F, -0.0244F, 2.1922F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.6144F, -0.7135F, -3.0456F, -0.0349F, 0.0F));

		PartDefinition cube_r175 = Lowerjawbase.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(36, 112).mirror().addBox(0.175F, 2.5839F, -0.4953F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.6144F, -0.7135F, -1.6406F, -0.0349F, 0.0F));

		PartDefinition cube_r176 = Lowerjawbase.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(108, 19).mirror().addBox(0.175F, -0.6597F, 2.821F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(109, 98).mirror().addBox(0.175F, -0.6597F, 3.221F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.6144F, -0.7135F, 3.0194F, -0.0349F, 0.0F));

		PartDefinition cube_r177 = Lowerjawbase.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(21, 108).mirror().addBox(0.3F, -1.685F, -1.5435F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, 0.1309F, -0.0349F, 0.0F));

		PartDefinition cube_r178 = Lowerjawbase.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(100, 90).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.172F, -0.2108F, -1.316F, 1.5272F, -0.0349F, 0.0F));

		PartDefinition cube_r179 = Lowerjawbase.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(106, 16).mirror().addBox(0.3F, 0.1707F, 1.6353F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, -3.0543F, -0.0349F, 0.0F));

		PartDefinition cube_r180 = Lowerjawbase.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(108, 22).mirror().addBox(0.3F, 0.6254F, -0.9189F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false)
				.texOffs(80, 109).mirror().addBox(0.3F, 0.6254F, -0.6189F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-2.004F, 1.1644F, -0.4135F, 2.5307F, -0.0349F, 0.0F));

		PartDefinition cube_r181 = Lowerjawbase.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(79, 112).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.1918F, 2.0244F, -12.5245F, -1.8239F, -0.0698F, 0.0F));

		PartDefinition cube_r182 = Lowerjawbase.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(64, 109).mirror().addBox(-0.5F, -0.5F, -0.425F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false), PartPose.offsetAndRotation(-1.023F, 1.3765F, -4.7197F, -1.85F, -0.1571F, 0.0F));

		PartDefinition cube_r183 = Lowerjawbase.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(75, 109).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-1.077F, -0.1177F, -4.036F, -3.0151F, -0.0349F, 0.0F));

		PartDefinition cube_r184 = Lowerjawbase.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(80, 109).addBox(-1.3F, 0.6254F, -0.6189F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F))
				.texOffs(108, 22).addBox(-1.3F, 0.6254F, -0.9189F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, 2.5307F, 0.0349F, 0.0F));

		PartDefinition cube_r185 = Lowerjawbase.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(106, 16).addBox(-1.3F, 0.1707F, 1.6353F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, -3.0543F, 0.0349F, 0.0F));

		PartDefinition cube_r186 = Lowerjawbase.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(100, 90).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.172F, -0.2108F, -1.316F, 1.5272F, 0.0349F, 0.0F));

		PartDefinition cube_r187 = Lowerjawbase.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(21, 108).addBox(-1.3F, -1.685F, -1.5435F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, 0.1309F, 0.0349F, 0.0F));

		PartDefinition cube_r188 = Lowerjawbase.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(109, 98).addBox(-1.175F, -0.6597F, 3.221F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(108, 19).addBox(-1.175F, -0.6597F, 2.821F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(2.004F, 1.6144F, -0.7135F, 3.0194F, 0.0349F, 0.0F));

		PartDefinition cube_r189 = Lowerjawbase.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(36, 112).addBox(-1.175F, 2.5839F, -0.4953F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)), PartPose.offsetAndRotation(2.004F, 1.6144F, -0.7135F, -1.6406F, 0.0349F, 0.0F));

		PartDefinition cube_r190 = Lowerjawbase.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(108, 9).addBox(-1.175F, -0.0244F, 2.1922F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)), PartPose.offsetAndRotation(2.004F, 1.6144F, -0.7135F, -3.0456F, 0.0349F, 0.0F));

		PartDefinition cube_r191 = Lowerjawbase.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(108, 6).addBox(-1.175F, -2.7498F, 0.2995F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.313F)), PartPose.offsetAndRotation(2.004F, 1.6144F, -0.7135F, 1.7977F, 0.0349F, 0.0F));

		PartDefinition cube_r192 = Lowerjawbase.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(108, 3).addBox(-1.175F, -2.6163F, -1.2428F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)), PartPose.offsetAndRotation(2.004F, 1.6144F, -0.7135F, 1.0559F, 0.0349F, 0.0F));

		PartDefinition cube_r193 = Lowerjawbase.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(108, 0).addBox(-1.175F, -0.3752F, -3.0778F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.304F)), PartPose.offsetAndRotation(2.004F, 1.6144F, -0.7135F, -0.2531F, 0.0349F, 0.0F));

		PartDefinition cube_r194 = Lowerjawbase.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(15, 112).addBox(-1.175F, 2.1858F, -1.5421F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F))
				.texOffs(99, 106).addBox(-1.175F, 2.3358F, -1.5421F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.304F)), PartPose.offsetAndRotation(2.004F, 1.6144F, -0.7135F, -1.3875F, 0.0349F, 0.0F));

		PartDefinition cube_r195 = Lowerjawbase.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(98, 109).addBox(-1.175F, -0.9938F, -4.2095F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F))
				.texOffs(107, 83).addBox(-1.175F, -0.9938F, -3.8345F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)), PartPose.offsetAndRotation(2.004F, 1.6144F, -0.7135F, 0.0087F, 0.0349F, 0.0F));

		PartDefinition cube_r196 = Lowerjawbase.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(95, 55).addBox(-0.5F, -2.2F, -0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.194F)), PartPose.offsetAndRotation(0.4493F, 2.0126F, -8.3412F, 1.6799F, 0.0698F, 0.0F));

		PartDefinition cube_r197 = Lowerjawbase.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(89, 104).addBox(-0.2533F, 1.7785F, 0.332F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.204F, 1.1644F, -8.3135F, -1.6057F, 0.0698F, 0.0F));

		PartDefinition cube_r198 = Lowerjawbase.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(79, 112).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.1918F, 2.0244F, -12.5245F, -1.8239F, 0.0698F, 0.0F));

		PartDefinition cube_r199 = Lowerjawbase.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(112, 73).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.1573F, 1.6845F, -13.0178F, -0.6021F, 0.0698F, 0.0F));

		PartDefinition cube_r200 = Lowerjawbase.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(107, 80).addBox(-0.2533F, -1.3094F, -4.3754F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.195F)), PartPose.offsetAndRotation(0.204F, 1.9644F, -8.8135F, 0.0524F, 0.0698F, 0.0F));

		PartDefinition cube_r201 = Lowerjawbase.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(35, 95).addBox(-0.5F, -2.8F, -0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.195F, 1.0556F, -12.4782F, -1.4748F, 0.0698F, 0.0F));

		PartDefinition cube_r202 = Lowerjawbase.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(58, 56).addBox(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.2963F, 1.5509F, -10.5298F, 0.0785F, 0.0698F, 0.0F));

		PartDefinition cube_r203 = Lowerjawbase.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(76, 87).addBox(-0.5F, -0.525F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.3936F, 1.0724F, -9.1382F, 0.096F, 0.0698F, 0.0F));

		PartDefinition cube_r204 = Lowerjawbase.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(107, 77).addBox(-0.8698F, -1.1528F, -6.904F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(107, 74).addBox(-0.8698F, -1.1528F, -7.704F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, -0.0262F, 0.1571F, 0.0F));

		PartDefinition cube_r205 = Lowerjawbase.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(70, 100).addBox(-0.3278F, -1.3644F, -0.4224F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(100, 58).addBox(-0.3278F, -1.1644F, -1.2224F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.204F, 1.1644F, -8.3135F, -0.0262F, 0.0698F, 0.0F));

		PartDefinition cube_r206 = Lowerjawbase.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(100, 54).addBox(-0.3278F, -0.9989F, -2.0776F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(35, 100).addBox(-0.3278F, -0.7989F, -2.8776F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(30, 100).addBox(-0.3278F, -0.5989F, -3.6776F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.204F, 1.1644F, -8.3135F, -0.1134F, 0.0698F, 0.0F));

		PartDefinition cube_r207 = Lowerjawbase.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(25, 100).addBox(-0.3278F, -1.0077F, -4.3592F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.204F, 1.1644F, -8.3135F, 0.0175F, 0.0698F, 0.0F));

		PartDefinition cube_r208 = Lowerjawbase.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(75, 10).addBox(-0.7953F, -1.3113F, -8.4212F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, 0.096F, 0.1571F, 0.0F));

		PartDefinition cube_r209 = Lowerjawbase.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(75, 5).addBox(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.6183F, 0.7465F, -7.2747F, 0.1833F, 0.1571F, 0.0F));

		PartDefinition cube_r210 = Lowerjawbase.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(87, 66).addBox(-0.7953F, -2.1579F, -5.7282F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, 0.1789F, 0.1571F, 0.0F));

		PartDefinition cube_r211 = Lowerjawbase.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(75, 109).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(1.077F, -0.1177F, -4.036F, -3.0151F, 0.0349F, 0.0F));

		PartDefinition cube_r212 = Lowerjawbase.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(107, 71).addBox(-0.5F, -0.5F, -0.525F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(1.0884F, 0.1814F, -3.7103F, -1.4879F, 0.0349F, 0.0F));

		PartDefinition cube_r213 = Lowerjawbase.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(62, 87).addBox(-1.3F, -0.8284F, -4.3084F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, -0.048F, 0.0349F, 0.0F));

		PartDefinition cube_r214 = Lowerjawbase.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(107, 68).addBox(-1.3F, -1.6489F, -3.2666F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, 0.0393F, 0.0349F, 0.0F));

		PartDefinition cube_r215 = Lowerjawbase.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(87, 53).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(1.1156F, -0.1842F, -2.9322F, 0.0262F, 0.0349F, 0.0F));

		PartDefinition cube_r216 = Lowerjawbase.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(107, 65).addBox(-1.3F, -0.9793F, -2.1739F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, -0.0175F, 0.0349F, 0.0F));

		PartDefinition cube_r217 = Lowerjawbase.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(99, 50).addBox(-1.3F, -0.2802F, -0.0826F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, 1.6057F, 0.0349F, 0.0F));

		PartDefinition cube_r218 = Lowerjawbase.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(30, 95).addBox(-1.3F, -1.2443F, -1.193F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, -1.4661F, 0.0349F, 0.0F));

		PartDefinition cube_r219 = Lowerjawbase.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(87, 49).addBox(-0.5F, -0.5F, -1.475F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(1.1662F, 1.2107F, -1.4834F, -1.2392F, 0.0349F, 0.0F));

		PartDefinition cube_r220 = Lowerjawbase.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(103, 31).addBox(-1.3F, 2.1054F, -0.2702F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, -1.741F, 0.0349F, 0.0F));

		PartDefinition cube_r221 = Lowerjawbase.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(103, 109).addBox(-0.7953F, 3.9302F, -0.5795F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.205F))
				.texOffs(94, 104).addBox(-0.7953F, 3.8802F, -0.1795F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.205F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, -1.693F, 0.1571F, 0.0F));

		PartDefinition cube_r222 = Lowerjawbase.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(15, 98).addBox(-0.5F, -1.375F, -0.475F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(0.6532F, 1.5248F, -7.0539F, -1.4224F, 0.1571F, 0.0F));

		PartDefinition cube_r223 = Lowerjawbase.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(98, 25).addBox(-0.7953F, 5.362F, -0.4898F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.205F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, -1.6057F, 0.1571F, 0.0F));

		PartDefinition cube_r224 = Lowerjawbase.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(64, 109).addBox(-0.5F, -0.5F, -0.425F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(1.023F, 1.3765F, -4.7197F, -1.85F, 0.1571F, 0.0F));

		PartDefinition cube_r225 = Lowerjawbase.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(80, 105).addBox(-0.7953F, 3.9023F, -0.2111F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, -1.5882F, 0.1571F, 0.0F));

		PartDefinition cube_r226 = Lowerjawbase.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(99, 40).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(1.0948F, 2.0649F, -3.5265F, -2.9889F, 0.0349F, 0.0F));

		PartDefinition cube_r227 = Lowerjawbase.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(87, 45).addBox(-1.3F, 2.6576F, -0.2314F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.202F))
				.texOffs(28, 91).addBox(-1.3F, 3.2326F, -0.2314F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, -1.7933F, 0.0349F, 0.0F));

		PartDefinition cube_r228 = Lowerjawbase.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(90, 86).addBox(-1.3F, 2.2598F, -1.5324F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.202F))
				.texOffs(87, 41).addBox(-1.3F, 1.6598F, -1.5324F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(2.004F, 1.1644F, -0.4135F, -1.3657F, 0.0349F, 0.0F));

		PartDefinition cube_r229 = Lowerjawbase.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(91, 22).addBox(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.209F)), PartPose.offsetAndRotation(1.1481F, 1.4324F, -2.0006F, -1.2086F, 0.0349F, 0.0F));

		PartDefinition cube_r230 = Lowerjawbase.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(87, 37).addBox(-0.6854F, -0.7301F, -0.3529F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.004F, 1.6946F, -3.0149F, -0.2467F, 0.4178F, -0.0208F));

		PartDefinition cube_r231 = Lowerjawbase.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(21, 86).addBox(-0.3681F, -0.3327F, 0.9481F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.004F, 1.6946F, -3.0149F, 0.0624F, 0.1565F, -0.0384F));

		PartDefinition cube_r232 = Lowerjawbase.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(105, 95).addBox(-0.3681F, 0.2218F, 3.6107F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(84, 25).addBox(-0.3681F, 0.2218F, 2.2107F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.004F, 1.6946F, -3.0149F, 0.2806F, 0.1565F, -0.0384F));

		PartDefinition cube_r233 = Lowerjawbase.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(85, 78).addBox(-1.3F, -0.4538F, -1.8836F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(2.0294F, 0.4995F, 0.3126F, 0.3622F, 0.0349F, 0.0F));

		PartDefinition leftFace = Head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offset(-0.3F, -0.4936F, -2.0747F));

		PartDefinition cube_r234 = leftFace.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(75, 20).addBox(-0.1354F, -1.1754F, -4.4724F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.104F, 0.4674F, -4.3932F, 0.3316F, 0.0313F, 0.0191F));

		PartDefinition cube_r235 = leftFace.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(21, 90).addBox(0.0854F, 0.5632F, -5.021F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.079F, 0.4924F, -4.8932F, -0.0087F, 0.0699F, -0.0073F));

		PartDefinition cube_r236 = leftFace.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(101, 44).addBox(0.0854F, 2.6743F, 0.8684F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.104F, 0.4674F, -4.3932F, -1.4486F, 0.0699F, -0.0073F));

		PartDefinition cube_r237 = leftFace.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(41, 109).addBox(0.0854F, 0.7687F, -5.4937F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F))
				.texOffs(69, 89).addBox(0.0854F, 1.2687F, -5.4937F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.079F, 0.4924F, -4.8932F, 0.0349F, 0.0699F, -0.0073F));

		PartDefinition cube_r238 = leftFace.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(76, 82).addBox(0.1154F, -0.1242F, -3.6772F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.104F, 0.4674F, -4.3932F, 0.1224F, 0.0694F, 0.0073F));

		PartDefinition cube_r239 = leftFace.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(55, 89).addBox(-0.5F, -0.5F, -1.05F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.4342F, 1.8222F, -10.016F, 2.0164F, 0.0646F, 0.0296F));

		PartDefinition cube_r240 = leftFace.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(109, 40).addBox(0.2242F, -3.0844F, -5.8065F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.079F, 0.4924F, -4.8932F, 0.6638F, 0.0646F, 0.0296F));

		PartDefinition cube_r241 = leftFace.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(48, 89).addBox(0.2242F, 2.0509F, -6.1367F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.079F, 0.4924F, -4.8932F, -0.1652F, 0.0646F, 0.0296F));

		PartDefinition cube_r242 = leftFace.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(113, 24).addBox(0.1821F, 5.5157F, 1.6645F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(0.079F, 0.4924F, -4.8932F, -1.5709F, 0.0697F, -0.011F));

		PartDefinition cube_r243 = leftFace.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(74, 112).addBox(0.0321F, 5.0877F, 1.0111F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.079F, 0.4924F, -4.8932F, -1.4836F, 0.0697F, -0.011F));

		PartDefinition cube_r244 = leftFace.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(55, 102).addBox(-0.5F, -0.95F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.3799F, 1.6731F, -9.3127F, 0.4104F, 0.0694F, 0.0073F));

		PartDefinition cube_r245 = leftFace.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(69, 66).addBox(-0.5F, -0.925F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.4961F, 0.9434F, -7.5755F, 0.3668F, 0.0694F, 0.0073F));

		PartDefinition cube_r246 = leftFace.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(79, 30).addBox(-1.4701F, -0.5F, -0.9786F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.4527F, -1.1225F, -3.3089F, 0.5598F, 1.0728F, 0.4091F));

		PartDefinition cube_r247 = leftFace.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(91, 0).addBox(-0.1036F, -0.5F, -1.2536F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.4527F, -1.1225F, -3.3089F, 0.3108F, 0.5925F, 0.0833F));

		PartDefinition cube_r248 = leftFace.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(110, 12).addBox(-0.5F, -0.5F, -1.025F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(1.3319F, -1.0806F, -2.7723F, 0.2356F, 0.2094F, 0.0F));

		PartDefinition cube_r249 = leftFace.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(69, 54).addBox(-0.5F, -0.9F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.8864F, -0.0333F, -4.9235F, 0.3252F, 0.2083F, 0.0222F));

		PartDefinition cube_r250 = leftFace.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(10, 107).addBox(-0.5F, -0.45F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(0.7711F, 0.6276F, -7.0723F, -0.8709F, 0.0402F, -0.0917F));

		PartDefinition cube_r251 = leftFace.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(109, 37).addBox(0.4861F, 1.4394F, 3.9038F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.208F)), PartPose.offsetAndRotation(0.104F, 0.4924F, -4.7932F, -2.5396F, 0.1047F, -0.0037F));

		PartDefinition cube_r252 = leftFace.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(41, 112).addBox(0.4861F, 4.717F, -1.5977F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.104F, 0.4924F, -4.7932F, -1.1434F, 0.1047F, -0.0037F));

		PartDefinition cube_r253 = leftFace.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(36, 109).addBox(0.4861F, 4.4472F, -2.6816F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.208F)), PartPose.offsetAndRotation(0.104F, 0.4924F, -4.7932F, -0.9427F, 0.1047F, -0.0037F));

		PartDefinition cube_r254 = leftFace.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(109, 34).addBox(0.4861F, 4.2742F, -1.617F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(0.104F, 0.4924F, -4.7932F, -1.1608F, 0.1047F, -0.0037F));

		PartDefinition cube_r255 = leftFace.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(90, 90).addBox(-0.4938F, -1.8072F, 0.2674F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0018F, 0.2316F, -4.5208F, -1.6314F, 0.2007F, 0.0131F));

		PartDefinition cube_r256 = leftFace.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(105, 92).addBox(-0.4938F, -1.0737F, -1.7091F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(1.0018F, 0.2316F, -4.5208F, -2.7834F, 0.2007F, 0.0131F));

		PartDefinition cube_r257 = leftFace.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(0, 79).addBox(-0.4938F, -2.0158F, -0.1008F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(1.0018F, 0.2316F, -4.5208F, -1.8234F, 0.2007F, 0.0131F));

		PartDefinition cube_r258 = leftFace.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(21, 111).addBox(-0.4938F, -0.7137F, -0.8463F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F))
				.texOffs(111, 15).addBox(-0.4938F, -0.0137F, -1.6963F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(1.0018F, 0.2316F, -4.5208F, -2.9579F, 0.2007F, 0.0131F));

		PartDefinition cube_r259 = leftFace.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(110, 95).addBox(-0.4938F, -1.9822F, -0.2898F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F))
				.texOffs(110, 92).addBox(-0.4938F, -0.086F, -0.1801F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(1.0018F, 0.2316F, -4.5208F, 1.9727F, 0.2007F, 0.0131F));

		PartDefinition cube_r260 = leftFace.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(111, 43).addBox(-0.4938F, -0.8241F, -0.9783F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(1.0018F, 0.2316F, -4.5208F, 0.5328F, 0.2007F, 0.0131F));

		PartDefinition cube_r261 = leftFace.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(103, 0).addBox(0.4658F, 0.3401F, -0.278F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(0, 103).addBox(0.4658F, 0.3401F, -1.078F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(101, 102).addBox(0.4658F, 0.4401F, -1.878F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.1205F, 0.4909F, -4.8793F, 0.291F, 0.1531F, 0.0324F));

		PartDefinition cube_r262 = leftFace.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(102, 82).addBox(0.0408F, 0.5401F, -2.678F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(102, 78).addBox(0.0408F, 0.1401F, -3.478F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(75, 102).addBox(0.0408F, 0.1401F, -4.278F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(102, 74).addBox(0.0408F, -0.0599F, -5.078F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(102, 66).addBox(0.0408F, -0.1599F, -5.878F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(65, 102).addBox(0.0408F, -0.5599F, -6.678F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.079F, 0.4924F, -4.8932F, 0.2882F, 0.0694F, 0.0073F));

		PartDefinition cube_r263 = leftFace.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(14, 79).addBox(-0.5F, -1.325F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1444F, 0.5243F, -3.5568F, 0.009F, 0.1746F, 0.0012F));

		PartDefinition cube_r264 = leftFace.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(62, 82).addBox(0.3641F, -0.2685F, -1.7814F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.104F, 0.4674F, -4.3932F, 0.203F, 0.2083F, 0.0222F));

		PartDefinition cube_r265 = leftFace.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(40, 101).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.484F, 1.4154F, -1.6628F, 3.0631F, 0.0F, 0.0F));

		PartDefinition cube_r266 = leftFace.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(89, 18).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(1.484F, 1.1991F, -0.997F, 1.885F, 0.0F, 0.0F));

		PartDefinition cube_r267 = leftFace.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(109, 28).addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.484F, 0.8491F, -0.3908F, 0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r268 = leftFace.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(93, 108).addBox(-0.5F, -0.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(1.484F, 0.2757F, 0.0107F, -0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r269 = leftFace.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(88, 108).addBox(-0.5F, 0.2F, 0.075F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.484F, -0.6763F, 0.2787F, -1.4835F, 0.0F, 0.0F));

		PartDefinition cube_r270 = leftFace.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(14, 89).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.484F, -1.0828F, -0.3046F, -2.7925F, 0.0F, 0.0F));

		PartDefinition cube_r271 = leftFace.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(70, 108).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.484F, -1.063F, -0.2726F, 2.2253F, 0.0F, 0.0F));

		PartDefinition cube_r272 = leftFace.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(108, 46).addBox(-0.5F, 0.0F, -0.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.484F, -1.4696F, -1.5623F, 1.5272F, 0.0F, 0.0F));

		PartDefinition cube_r273 = leftFace.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(59, 109).addBox(-0.5F, -0.05F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F))
				.texOffs(54, 109).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.484F, -1.4851F, -2.0841F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r274 = leftFace.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(108, 31).addBox(-0.5F, -0.3F, 0.05F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.484F, -1.2885F, -2.2385F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r275 = leftFace.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(7, 89).addBox(-0.5F, -0.575F, -0.625F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.484F, -0.4124F, -2.1058F, -1.3526F, 0.0F, 0.0F));

		PartDefinition cube_r276 = leftFace.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(104, 106).addBox(-0.4875F, -1.35F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(106, 103).addBox(-0.8125F, -1.35F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.3F)), PartPose.offsetAndRotation(1.3615F, -0.1701F, -2.0538F, -1.405F, 0.0F, 0.0F));

		PartDefinition cube_r277 = leftFace.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(50, 102).addBox(-0.5F, -0.2F, -0.55F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(1.524F, -0.1982F, 1.3094F, -0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r278 = leftFace.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(110, 58).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.524F, -0.5551F, 0.8271F, 0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r279 = leftFace.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(10, 110).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.524F, -0.0727F, 0.4702F, -0.637F, 0.0F, 0.0F));

		PartDefinition cube_r280 = leftFace.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(5, 110).addBox(-0.5F, -0.8F, -1.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(0, 110).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.524F, 1.0916F, 0.1799F, -1.8151F, 0.0F, 0.0F));

		PartDefinition cube_r281 = leftFace.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(110, 89).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.524F, 1.8135F, 0.9275F, 2.0682F, 0.0F, 0.0F));

		PartDefinition cube_r282 = leftFace.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(110, 86).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.524F, 1.6684F, 0.3453F, 2.8972F, 0.0F, 0.0F));

		PartDefinition cube_r283 = leftFace.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(108, 109).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.524F, 1.0916F, 0.1799F, -2.8623F, 0.0F, 0.0F));

		PartDefinition cube_r284 = leftFace.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(69, 48).addBox(-0.5F, -1.2791F, -0.7751F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(1.504F, 1.6573F, 1.6955F, 1.5272F, 0.0F, 0.0F));

		PartDefinition cube_r285 = leftFace.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(101, 16).addBox(-0.5F, -1.0598F, -0.2186F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.209F)), PartPose.offsetAndRotation(1.504F, 1.6573F, 1.6955F, 0.2531F, 0.0F, 0.0F));

		PartDefinition cube_r286 = leftFace.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(96, 100).addBox(-0.25F, -0.8F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.254F, -0.4707F, 2.1719F, 0.8988F, 0.0F, 0.0F));

		PartDefinition cube_r287 = leftFace.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(58, 95).addBox(-1.825F, -0.05F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(94, 47).addBox(-1.825F, -0.65F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.1384F, -1.1938F, 2.1575F, -2.6922F, -0.4485F, -1.0953F));

		PartDefinition cube_r288 = leftFace.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(100, 94).addBox(-0.25F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.254F, -0.4707F, 2.1719F, 0.7679F, 0.0F, 0.0F));

		PartDefinition rightFace = Head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offset(0.3F, -0.4936F, -2.0747F));

		PartDefinition cube_r289 = rightFace.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(75, 20).mirror().addBox(-0.8646F, -1.1754F, -4.4724F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-0.104F, 0.4674F, -4.3932F, 0.3316F, -0.0313F, -0.0191F));

		PartDefinition cube_r290 = rightFace.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(21, 90).mirror().addBox(-1.0854F, 0.5632F, -5.021F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.079F, 0.4924F, -4.8932F, -0.0087F, -0.0699F, 0.0073F));

		PartDefinition cube_r291 = rightFace.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(101, 44).mirror().addBox(-1.0854F, 2.6743F, 0.8684F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.104F, 0.4674F, -4.3932F, -1.4486F, -0.0699F, 0.0073F));

		PartDefinition cube_r292 = rightFace.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(41, 109).mirror().addBox(-1.0854F, 0.7687F, -5.4937F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false)
				.texOffs(69, 89).mirror().addBox(-1.0854F, 1.2687F, -5.4937F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.079F, 0.4924F, -4.8932F, 0.0349F, -0.0699F, 0.0073F));

		PartDefinition cube_r293 = rightFace.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(76, 82).mirror().addBox(-1.1154F, -0.1242F, -3.6772F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.104F, 0.4674F, -4.3932F, 0.1224F, -0.0694F, -0.0073F));

		PartDefinition cube_r294 = rightFace.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(55, 89).mirror().addBox(-0.5F, -0.5F, -1.05F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.4342F, 1.8222F, -10.016F, 2.0164F, -0.0646F, -0.0296F));

		PartDefinition cube_r295 = rightFace.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(109, 40).mirror().addBox(-1.2242F, -3.0844F, -5.8065F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.079F, 0.4924F, -4.8932F, 0.6638F, -0.0646F, -0.0296F));

		PartDefinition cube_r296 = rightFace.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(48, 89).mirror().addBox(-1.2242F, 2.0509F, -6.1367F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.079F, 0.4924F, -4.8932F, -0.1652F, -0.0646F, -0.0296F));

		PartDefinition cube_r297 = rightFace.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(113, 24).mirror().addBox(-1.1821F, 5.5157F, 1.6645F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.154F)).mirror(false), PartPose.offsetAndRotation(-0.079F, 0.4924F, -4.8932F, -1.5709F, -0.0697F, 0.011F));

		PartDefinition cube_r298 = rightFace.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(74, 112).mirror().addBox(-1.0321F, 5.0877F, 1.0111F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.079F, 0.4924F, -4.8932F, -1.4836F, -0.0697F, 0.011F));

		PartDefinition cube_r299 = rightFace.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(55, 102).mirror().addBox(-0.5F, -0.95F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.3799F, 1.6731F, -9.3127F, 0.4104F, -0.0694F, -0.0073F));

		PartDefinition cube_r300 = rightFace.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(69, 66).mirror().addBox(-0.5F, -0.925F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.4961F, 0.9434F, -7.5755F, 0.3668F, -0.0694F, -0.0073F));

		PartDefinition cube_r301 = rightFace.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(79, 30).mirror().addBox(-0.5299F, -0.5F, -0.9786F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.4527F, -1.1225F, -3.3089F, 0.5598F, -1.0728F, -0.4091F));

		PartDefinition cube_r302 = rightFace.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(91, 0).mirror().addBox(-0.8964F, -0.5F, -1.2536F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.4527F, -1.1225F, -3.3089F, 0.3108F, -0.5925F, -0.0833F));

		PartDefinition cube_r303 = rightFace.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(110, 12).mirror().addBox(-0.5F, -0.5F, -1.025F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-1.3319F, -1.0806F, -2.7723F, 0.2356F, -0.2094F, 0.0F));

		PartDefinition cube_r304 = rightFace.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(69, 54).mirror().addBox(-0.5F, -0.9F, -1.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.8864F, -0.0333F, -4.9235F, 0.3252F, -0.2083F, -0.0222F));

		PartDefinition cube_r305 = rightFace.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(10, 107).mirror().addBox(-0.5F, -0.45F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F)).mirror(false), PartPose.offsetAndRotation(-0.7711F, 0.6276F, -7.0723F, -0.8709F, -0.0402F, 0.0917F));

		PartDefinition cube_r306 = rightFace.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(109, 37).mirror().addBox(-1.4861F, 1.4394F, 3.9038F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.208F)).mirror(false), PartPose.offsetAndRotation(-0.104F, 0.4924F, -4.7932F, -2.5396F, -0.1047F, 0.0037F));

		PartDefinition cube_r307 = rightFace.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(41, 112).mirror().addBox(-1.4861F, 4.717F, -1.5977F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.104F, 0.4924F, -4.7932F, -1.1434F, -0.1047F, 0.0037F));

		PartDefinition cube_r308 = rightFace.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(36, 109).mirror().addBox(-1.4861F, 4.4472F, -2.6816F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.208F)).mirror(false), PartPose.offsetAndRotation(-0.104F, 0.4924F, -4.7932F, -0.9427F, -0.1047F, 0.0037F));

		PartDefinition cube_r309 = rightFace.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(109, 34).mirror().addBox(-1.4861F, 4.2742F, -1.617F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-0.104F, 0.4924F, -4.7932F, -1.1608F, -0.1047F, 0.0037F));

		PartDefinition cube_r310 = rightFace.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(90, 90).mirror().addBox(-0.5062F, -1.8072F, 0.2674F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0018F, 0.2316F, -4.5208F, -1.6314F, -0.2007F, -0.0131F));

		PartDefinition cube_r311 = rightFace.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(105, 92).mirror().addBox(-0.5062F, -1.0737F, -1.7091F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-1.0018F, 0.2316F, -4.5208F, -2.7834F, -0.2007F, -0.0131F));

		PartDefinition cube_r312 = rightFace.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(0, 79).mirror().addBox(-0.5062F, -2.0158F, -0.1008F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-1.0018F, 0.2316F, -4.5208F, -1.8234F, -0.2007F, -0.0131F));

		PartDefinition cube_r313 = rightFace.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(21, 111).mirror().addBox(-0.5062F, -0.7137F, -0.8463F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false)
				.texOffs(111, 15).mirror().addBox(-0.5062F, -0.0137F, -1.6963F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-1.0018F, 0.2316F, -4.5208F, -2.9579F, -0.2007F, -0.0131F));

		PartDefinition cube_r314 = rightFace.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(110, 95).mirror().addBox(-0.5062F, -1.9822F, -0.2898F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.014F)).mirror(false)
				.texOffs(110, 92).mirror().addBox(-0.5062F, -0.086F, -0.1801F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-1.0018F, 0.2316F, -4.5208F, 1.9727F, -0.2007F, -0.0131F));

		PartDefinition cube_r315 = rightFace.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(111, 43).mirror().addBox(-0.5062F, -0.8241F, -0.9783F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-1.0018F, 0.2316F, -4.5208F, 0.5328F, -0.2007F, -0.0131F));

		PartDefinition cube_r316 = rightFace.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(103, 0).mirror().addBox(-1.4658F, 0.3401F, -0.278F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(0, 103).mirror().addBox(-1.4658F, 0.3401F, -1.078F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(101, 102).mirror().addBox(-1.4658F, 0.4401F, -1.878F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.1205F, 0.4909F, -4.8793F, 0.291F, -0.1531F, -0.0324F));

		PartDefinition cube_r317 = rightFace.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(102, 82).mirror().addBox(-1.0408F, 0.5401F, -2.678F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(102, 78).mirror().addBox(-1.0408F, 0.1401F, -3.478F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(75, 102).mirror().addBox(-1.0408F, 0.1401F, -4.278F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(102, 74).mirror().addBox(-1.0408F, -0.0599F, -5.078F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(102, 66).mirror().addBox(-1.0408F, -0.1599F, -5.878F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(65, 102).mirror().addBox(-1.0408F, -0.5599F, -6.678F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.079F, 0.4924F, -4.8932F, 0.2882F, -0.0694F, -0.0073F));

		PartDefinition cube_r318 = rightFace.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(14, 79).mirror().addBox(-0.5F, -1.325F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.1444F, 0.5243F, -3.5568F, 0.009F, -0.1746F, -0.0012F));

		PartDefinition cube_r319 = rightFace.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(62, 82).mirror().addBox(-1.3641F, -0.2685F, -1.7814F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.104F, 0.4674F, -4.3932F, 0.203F, -0.2083F, -0.0222F));

		PartDefinition cube_r320 = rightFace.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(40, 101).mirror().addBox(-0.5F, -0.15F, -0.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.484F, 1.4154F, -1.6628F, 3.0631F, 0.0F, 0.0F));

		PartDefinition cube_r321 = rightFace.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(89, 18).mirror().addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.153F)).mirror(false), PartPose.offsetAndRotation(-1.484F, 1.1991F, -0.997F, 1.885F, 0.0F, 0.0F));

		PartDefinition cube_r322 = rightFace.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(109, 28).mirror().addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.484F, 0.8491F, -0.3908F, 0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r323 = rightFace.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(93, 108).mirror().addBox(-0.5F, -0.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)).mirror(false), PartPose.offsetAndRotation(-1.484F, 0.2757F, 0.0107F, -0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r324 = rightFace.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(88, 108).mirror().addBox(-0.5F, 0.2F, 0.075F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.484F, -0.6763F, 0.2787F, -1.4835F, 0.0F, 0.0F));

		PartDefinition cube_r325 = rightFace.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(14, 89).mirror().addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-1.484F, -1.0828F, -0.3046F, -2.7925F, 0.0F, 0.0F));

		PartDefinition cube_r326 = rightFace.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(70, 108).mirror().addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.484F, -1.063F, -0.2726F, 2.2253F, 0.0F, 0.0F));

		PartDefinition cube_r327 = rightFace.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(108, 46).mirror().addBox(-0.5F, 0.0F, -0.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-1.484F, -1.4696F, -1.5623F, 1.5272F, 0.0F, 0.0F));

		PartDefinition cube_r328 = rightFace.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(59, 109).mirror().addBox(-0.5F, -0.05F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)).mirror(false)
				.texOffs(54, 109).mirror().addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.484F, -1.4851F, -2.0841F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r329 = rightFace.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(108, 31).mirror().addBox(-0.5F, -0.3F, 0.05F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.484F, -1.2885F, -2.2385F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r330 = rightFace.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(7, 89).mirror().addBox(-0.5F, -0.575F, -0.625F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.484F, -0.4124F, -2.1058F, -1.3526F, 0.0F, 0.0F));

		PartDefinition cube_r331 = rightFace.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(104, 106).mirror().addBox(-0.5125F, -1.35F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(106, 103).mirror().addBox(-0.1875F, -1.35F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.3F)).mirror(false), PartPose.offsetAndRotation(-1.3615F, -0.1701F, -2.0538F, -1.405F, 0.0F, 0.0F));

		PartDefinition cube_r332 = rightFace.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(50, 102).mirror().addBox(-0.5F, -0.2F, -0.55F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-1.524F, -0.1982F, 1.3094F, -0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r333 = rightFace.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(110, 58).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.524F, -0.5551F, 0.8271F, 0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r334 = rightFace.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(10, 110).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.524F, -0.0727F, 0.4702F, -0.637F, 0.0F, 0.0F));

		PartDefinition cube_r335 = rightFace.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(5, 110).mirror().addBox(-0.5F, -0.8F, -1.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(0, 110).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.524F, 1.0916F, 0.1799F, -1.8151F, 0.0F, 0.0F));

		PartDefinition cube_r336 = rightFace.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(110, 89).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.524F, 1.8135F, 0.9275F, 2.0682F, 0.0F, 0.0F));

		PartDefinition cube_r337 = rightFace.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(110, 86).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.524F, 1.6684F, 0.3453F, 2.8972F, 0.0F, 0.0F));

		PartDefinition cube_r338 = rightFace.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(108, 109).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.524F, 1.0916F, 0.1799F, -2.8623F, 0.0F, 0.0F));

		PartDefinition cube_r339 = rightFace.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(69, 48).mirror().addBox(-0.5F, -1.2791F, -0.7751F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-1.504F, 1.6573F, 1.6955F, 1.5272F, 0.0F, 0.0F));

		PartDefinition cube_r340 = rightFace.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(101, 16).mirror().addBox(-0.5F, -1.0598F, -0.2186F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.209F)).mirror(false), PartPose.offsetAndRotation(-1.504F, 1.6573F, 1.6955F, 0.2531F, 0.0F, 0.0F));

		PartDefinition cube_r341 = rightFace.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(96, 100).mirror().addBox(-0.75F, -0.8F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.254F, -0.4707F, 2.1719F, 0.8988F, 0.0F, 0.0F));

		PartDefinition cube_r342 = rightFace.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(58, 95).mirror().addBox(-0.175F, -0.05F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(94, 47).mirror().addBox(-0.175F, -0.65F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.1384F, -1.1938F, 2.1575F, -2.6922F, 0.4485F, 1.0953F));

		PartDefinition cube_r343 = rightFace.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(100, 94).mirror().addBox(-0.75F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.254F, -0.4707F, 2.1719F, 0.7679F, 0.0F, 0.0F));

		PartDefinition Rightupperarm = Bodyfront.addOrReplaceChild("Rightupperarm", CubeListBuilder.create().texOffs(103, 10).addBox(-0.5F, -0.3353F, -0.4912F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(3.6633F, 4.6411F, -4.2824F, 1.0581F, 0.0861F, -0.2025F));

		PartDefinition cube_r344 = Rightupperarm.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(74, 95).addBox(-0.5F, 0.4F, -1.8F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1307F, 3.7654F, 0.4014F, 0.0F, 0.0F));

		PartDefinition cube_r345 = Rightupperarm.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(0, 98).addBox(-0.5F, -1.45F, -1.35F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, 3.3472F, 2.5472F, 0.6283F, 0.0F, 0.0F));

		PartDefinition cube_r346 = Rightupperarm.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(97, 83).addBox(-0.5F, -2.4F, -0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 1.9654F, 0.3741F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r347 = Rightupperarm.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(97, 78).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 1.9654F, 0.3741F, 0.2793F, 0.0F, 0.0F));

		PartDefinition cube_r348 = Rightupperarm.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(108, 112).addBox(-0.5F, 0.0F, 0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, -1.2416F, -0.0686F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r349 = Rightupperarm.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(62, 112).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3353F, -0.4912F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r350 = Rightupperarm.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(103, 112).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, 2.6044F, -0.1492F, -2.0508F, 0.0F, 0.0F));

		PartDefinition cube_r351 = Rightupperarm.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(57, 112).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.6647F, -0.4912F, -1.2217F, 0.0F, 0.0F));

		PartDefinition Rightlowerarm = Rightupperarm.addOrReplaceChild("Rightlowerarm", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4758F, 6.8997F, 3.0632F, -1.7627F, -0.0967F, 0.18F));

		PartDefinition cube_r352 = Rightlowerarm.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(15, 93).addBox(-0.5F, -0.25F, -0.8F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5F, 5.0F, -0.4F, -2.9671F, 0.0F, 3.1416F));

		PartDefinition cube_r353 = Rightlowerarm.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(52, 65).addBox(-0.5F, -1.5F, -0.4F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.5F, 1.3F, 0.0F, 0.0F, 3.1416F, 0.0F));

		PartDefinition cube_r354 = Rightlowerarm.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(95, 60).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 4.3833F, 1.8398F, -2.9234F, 0.0F, 3.1416F));

		PartDefinition cube_r355 = Rightlowerarm.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(97, 68).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.5F, 1.3947F, 1.5783F, 3.0543F, 0.0F, 3.1416F));

		PartDefinition cube_r356 = Rightlowerarm.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(101, 62).addBox(-0.5F, -1.5F, -1.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.3F, 0.0F, 2.8798F, 0.0F, 3.1416F));

		PartDefinition Righthand = Rightlowerarm.addOrReplaceChild("Righthand", CubeListBuilder.create(), PartPose.offsetAndRotation(0.6883F, 7.7602F, 0.1463F, 1.1232F, 0.0393F, 0.2329F));

		PartDefinition cube_r357 = Righthand.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(71, 40).addBox(-1.0F, 0.0F, -0.5F, 2.0F, 6.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.9F, 0.0399F, -0.5221F, -0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r358 = Righthand.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(39, 53).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4F, 0.1F, -0.1F, -0.0436F, 0.0F, 0.0F));

		PartDefinition Leftupperarm = Bodyfront.addOrReplaceChild("Leftupperarm", CubeListBuilder.create().texOffs(103, 24).addBox(-0.5F, -0.3353F, -0.4912F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-3.6433F, 4.6411F, -4.2824F, 0.0109F, -0.0861F, 0.2025F));

		PartDefinition cube_r359 = Leftupperarm.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(95, 95).addBox(-0.5F, 0.4F, -1.8F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.1307F, 3.7654F, 0.4014F, 0.0F, 0.0F));

		PartDefinition cube_r360 = Leftupperarm.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(10, 98).addBox(-0.5F, -1.45F, -1.35F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, 3.3472F, 2.5472F, 0.6283F, 0.0F, 0.0F));

		PartDefinition cube_r361 = Leftupperarm.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(98, 7).addBox(-0.5F, -2.4F, -0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 1.9654F, 0.3741F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r362 = Leftupperarm.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(5, 98).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 1.9654F, 0.3741F, 0.2793F, 0.0F, 0.0F));

		PartDefinition cube_r363 = Leftupperarm.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(113, 0).addBox(-0.5F, 0.0F, 0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, -1.2416F, -0.0686F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r364 = Leftupperarm.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(112, 67).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3353F, -0.4912F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r365 = Leftupperarm.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(0, 113).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, 2.6044F, -0.1492F, -2.0508F, 0.0F, 0.0F));

		PartDefinition cube_r366 = Leftupperarm.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(112, 64).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.6647F, -0.4912F, -1.2217F, 0.0F, 0.0F));

		PartDefinition Leftlowerarm = Leftupperarm.addOrReplaceChild("Leftlowerarm", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4758F, 6.8997F, 3.0632F, -1.6323F, -0.1175F, -0.1384F));

		PartDefinition cube_r367 = Leftlowerarm.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(20, 94).addBox(-0.5F, -0.25F, -0.8F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.5F, 5.0F, -0.4F, -2.9671F, 0.0F, -3.1416F));

		PartDefinition cube_r368 = Leftlowerarm.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(57, 68).addBox(-0.5F, -1.5F, -0.4F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-0.5F, 1.3F, 0.0F, 0.0F, -3.1416F, 0.0F));

		PartDefinition cube_r369 = Leftlowerarm.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(95, 90).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 4.3833F, 1.8398F, -2.9234F, 0.0F, -3.1416F));

		PartDefinition cube_r370 = Leftlowerarm.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(97, 73).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.5F, 1.3947F, 1.5783F, 3.0543F, 0.0F, -3.1416F));

		PartDefinition cube_r371 = Leftlowerarm.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(45, 102).addBox(-0.5F, -1.5F, -1.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.3F, 0.0F, 2.8798F, 0.0F, -3.1416F));

		PartDefinition Lefthand = Leftlowerarm.addOrReplaceChild("Lefthand", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.6883F, 7.7602F, 0.1463F, 1.1232F, -0.0393F, -0.2329F));

		PartDefinition cube_r372 = Lefthand.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(69, 72).addBox(-1.0F, 0.0F, -0.5F, 2.0F, 6.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.9F, 0.0399F, -0.5221F, -0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r373 = Lefthand.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(0, 58).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4F, 0.1F, -0.1F, -0.0436F, 0.0F, 0.0F));

		PartDefinition bone = Bodyfront.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(3.2805F, 4.1918F, -5.8087F, -0.0147F, 0.0183F, -0.0692F));

		PartDefinition cube_r374 = bone.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(75, 106).addBox(-0.9858F, -0.0505F, 0.4753F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F))
				.texOffs(26, 111).addBox(-0.9858F, -0.0505F, 0.0753F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.6681F, -4.1946F, 7.4789F, -0.0789F, 0.0083F, -0.0043F));

		PartDefinition cube_r375 = bone.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(91, 8).addBox(-0.9858F, -0.0505F, 0.0753F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.6528F, -3.9169F, 5.4984F, 0.1393F, 0.0083F, -0.0043F));

		PartDefinition cube_r376 = bone.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(51, 16).addBox(-0.9858F, -0.0505F, 0.3753F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.6385F, -3.4676F, 3.5495F, 0.2702F, 0.0083F, -0.0043F));

		PartDefinition cube_r377 = bone.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(49, 35).addBox(-1.0081F, 0.194F, 0.1895F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.003F))
				.texOffs(75, 25).addBox(-1.0081F, -0.106F, 0.1895F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.6385F, -2.3676F, 0.9495F, 0.3662F, 0.0092F, -0.0016F));

		PartDefinition cube_r378 = bone.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(96, 16).addBox(-0.5F, -0.2F, -0.3F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-1.7881F, 0.2801F, -0.5532F, 0.0358F, 0.4746F, 0.2902F));

		PartDefinition cube_r379 = bone.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(5, 107).addBox(-1.0774F, -0.3578F, -1.9141F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-0.1115F, -0.3676F, 0.9495F, -0.1388F, 0.4746F, 0.2902F));

		PartDefinition cube_r380 = bone.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(0, 107).addBox(-0.5F, -0.5F, -0.45F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-1.5994F, 0.0028F, -0.3557F, -0.4006F, 0.4746F, 0.2902F));

		PartDefinition cube_r381 = bone.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(76, 91).addBox(-1.6476F, -0.1944F, -0.5968F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(0.6385F, -1.8676F, -0.7505F, -0.5059F, 0.3259F, 0.2291F));

		PartDefinition cube_r382 = bone.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(62, 91).addBox(-1.6476F, -0.1944F, -0.0968F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.6385F, -1.8676F, -0.7505F, 0.2359F, 0.3259F, 0.2291F));

		PartDefinition cube_r383 = bone.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(35, 91).addBox(-1.6476F, 1.0522F, -0.7355F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6385F, -1.8676F, -0.7505F, 0.8904F, 0.3259F, 0.2291F));

		PartDefinition bone4 = Bodyfront.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.2605F, 4.1918F, -5.8087F, -0.0147F, -0.0183F, 0.0692F));

		PartDefinition cube_r384 = bone4.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(75, 106).mirror().addBox(-0.0142F, -0.0505F, 0.4753F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false)
				.texOffs(26, 111).mirror().addBox(-0.0142F, -0.0505F, 0.0753F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6681F, -4.1946F, 7.4789F, -0.0789F, -0.0083F, 0.0043F));

		PartDefinition cube_r385 = bone4.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(91, 8).mirror().addBox(-0.0142F, -0.0505F, 0.0753F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.6528F, -3.9169F, 5.4984F, 0.1393F, -0.0083F, 0.0043F));

		PartDefinition cube_r386 = bone4.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(51, 16).mirror().addBox(-0.0142F, -0.0505F, 0.3753F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-0.6385F, -3.4676F, 3.5495F, 0.2702F, -0.0083F, 0.0043F));

		PartDefinition cube_r387 = bone4.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(49, 35).mirror().addBox(0.0081F, 0.194F, 0.1895F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.003F)).mirror(false)
				.texOffs(75, 25).mirror().addBox(0.0081F, -0.106F, 0.1895F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.6385F, -2.3676F, 0.9495F, 0.3662F, -0.0092F, 0.0016F));

		PartDefinition cube_r388 = bone4.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(96, 16).mirror().addBox(-0.5F, -0.2F, -0.3F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(1.7881F, 0.2801F, -0.5532F, 0.0358F, -0.4746F, -0.2902F));

		PartDefinition cube_r389 = bone4.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(5, 107).mirror().addBox(0.0774F, -0.3578F, -1.9141F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(0.1115F, -0.3676F, 0.9495F, -0.1388F, -0.4746F, -0.2902F));

		PartDefinition cube_r390 = bone4.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(0, 107).mirror().addBox(-0.5F, -0.5F, -0.45F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(1.5994F, 0.0028F, -0.3557F, -0.4006F, -0.4746F, -0.2902F));

		PartDefinition cube_r391 = bone4.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(76, 91).mirror().addBox(0.6476F, -0.1944F, -0.5968F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(-0.6385F, -1.8676F, -0.7505F, -0.5059F, -0.3259F, -0.2291F));

		PartDefinition cube_r392 = bone4.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(62, 91).mirror().addBox(0.6476F, -0.1944F, -0.0968F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.6385F, -1.8676F, -0.7505F, 0.2359F, -0.3259F, -0.2291F));

		PartDefinition cube_r393 = bone4.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(35, 91).mirror().addBox(0.6476F, 1.0522F, -0.7355F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6385F, -1.8676F, -0.7505F, 0.8904F, -0.3259F, -0.2291F));

		PartDefinition Tailbase = Hips.addOrReplaceChild("Tailbase", CubeListBuilder.create().texOffs(57, 62).addBox(-0.5F, -0.6302F, -0.0406F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1562F, 2.932F, 0.0592F, -0.0436F, -0.0026F));

		PartDefinition cube_r394 = Tailbase.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(70, 114).addBox(0.0F, -1.5F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.4434F, 1.3587F, 0.5498F, 0.0F, 0.0F));

		PartDefinition cube_r395 = Tailbase.addOrReplaceChild("cube_r395", CubeListBuilder.create().texOffs(67, 114).addBox(0.0F, -0.4082F, -0.5156F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.2698F, 2.7594F, 0.5061F, 0.0F, 0.0F));

		PartDefinition cube_r396 = Tailbase.addOrReplaceChild("cube_r396", CubeListBuilder.create().texOffs(5, 73).mirror().addBox(-2.35F, 0.0F, -6.5F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.1302F, 6.4594F, 0.0F, 0.0436F, 0.0F));

		PartDefinition cube_r397 = Tailbase.addOrReplaceChild("cube_r397", CubeListBuilder.create().texOffs(5, 73).addBox(0.35F, 0.0F, -6.5F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1302F, 6.4594F, 0.0F, -0.0436F, 0.0F));

		PartDefinition cube_r398 = Tailbase.addOrReplaceChild("cube_r398", CubeListBuilder.create().texOffs(57, 115).addBox(0.0F, -1.9235F, 0.0045F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6581F, -0.0435F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r399 = Tailbase.addOrReplaceChild("cube_r399", CubeListBuilder.create().texOffs(115, 54).addBox(0.0F, -1.666F, 0.0045F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6581F, 1.9565F, -0.0611F, 0.0F, 0.0F));

		PartDefinition tail2 = Tailbase.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(18, 58).addBox(-0.5F, -0.9721F, 0.003F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3039F, 3.964F, 0.2096F, -0.0427F, -0.0091F));

		PartDefinition cube_r400 = tail2.addOrReplaceChild("cube_r400", CubeListBuilder.create().texOffs(21, 70).mirror().addBox(-2.35F, 0.0F, -2.5F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.4721F, 2.503F, 0.0F, 0.0436F, 0.0F));

		PartDefinition cube_r401 = tail2.addOrReplaceChild("cube_r401", CubeListBuilder.create().texOffs(21, 70).addBox(0.35F, 0.0F, -2.5F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4721F, 2.503F, 0.0F, -0.0436F, 0.0F));

		PartDefinition cube_r402 = tail2.addOrReplaceChild("cube_r402", CubeListBuilder.create().texOffs(88, 114).addBox(0.0F, 0.4899F, 0.9101F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(114, 39).addBox(0.0F, -0.2101F, -1.0899F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3328F, 1.0043F, 0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r403 = tail2.addOrReplaceChild("cube_r403", CubeListBuilder.create().texOffs(114, 35).addBox(0.0F, -1.6706F, 0.0087F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.7803F, 1.9979F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r404 = tail2.addOrReplaceChild("cube_r404", CubeListBuilder.create().texOffs(32, 114).addBox(0.0F, -1.7334F, 0.0055F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.9F, 0.0F, -0.1658F, 0.0F, 0.0F));

		PartDefinition Tailmiddlebase = tail2.addOrReplaceChild("Tailmiddlebase", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0002F, 3.9854F, 0.1141F, -0.0434F, -0.005F));

		PartDefinition cube_r405 = Tailmiddlebase.addOrReplaceChild("cube_r405", CubeListBuilder.create().texOffs(19, 11).mirror().addBox(-1.75F, 0.0F, 0.0F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.3492F, -0.0062F, 0.0526F, 0.0871F, 0.0046F));

		PartDefinition cube_r406 = Tailmiddlebase.addOrReplaceChild("cube_r406", CubeListBuilder.create().texOffs(19, 11).addBox(-0.25F, 0.0F, 0.0F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.3492F, -0.0062F, 0.0526F, -0.0871F, -0.0046F));

		PartDefinition cube_r407 = Tailmiddlebase.addOrReplaceChild("cube_r407", CubeListBuilder.create().texOffs(15, 115).addBox(0.0F, 1.6899F, 4.9101F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(35, 115).addBox(0.0F, 2.5899F, 8.9101F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(94, 114).addBox(0.0F, 2.1899F, 6.9101F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(91, 114).addBox(0.0F, 1.0899F, 2.9101F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.333F, -2.9811F, 0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r408 = Tailmiddlebase.addOrReplaceChild("cube_r408", CubeListBuilder.create().texOffs(19, 19).addBox(-0.5F, -0.5F, -0.9F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, -0.4962F, 0.8873F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r409 = Tailmiddlebase.addOrReplaceChild("cube_r409", CubeListBuilder.create().texOffs(49, 115).addBox(0.0F, -1.5F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8783F, 3.9666F, -0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r410 = Tailmiddlebase.addOrReplaceChild("cube_r410", CubeListBuilder.create().texOffs(114, 48).addBox(0.0F, -1.6F, -0.55F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0178F, 8.4905F, -0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r411 = Tailmiddlebase.addOrReplaceChild("cube_r411", CubeListBuilder.create().texOffs(46, 114).addBox(0.0F, -1.55F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0004F, 6.4906F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r412 = Tailmiddlebase.addOrReplaceChild("cube_r412", CubeListBuilder.create().texOffs(41, 115).addBox(0.0F, -1.5456F, 0.0043F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.865F, 1.9373F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r413 = Tailmiddlebase.addOrReplaceChild("cube_r413", CubeListBuilder.create().texOffs(48, 71).addBox(0.0F, -1.8206F, 0.0087F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.548F, -0.0144F, -0.0436F, 0.0F, 0.0F));

		PartDefinition tail = Tailmiddlebase.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.6229F, 6.9076F, 0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r414 = tail.addOrReplaceChild("cube_r414", CubeListBuilder.create().texOffs(13, 52).mirror().addBox(-1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.2449F, 1.07F, 0.0526F, 0.1046F, 0.0055F));

		PartDefinition cube_r415 = tail.addOrReplaceChild("cube_r415", CubeListBuilder.create().texOffs(13, 52).addBox(0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.2449F, 1.07F, 0.0526F, -0.1046F, -0.0055F));

		PartDefinition cube_r416 = tail.addOrReplaceChild("cube_r416", CubeListBuilder.create().texOffs(115, 88).addBox(0.0F, 4.7899F, 12.9101F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(38, 115).addBox(0.0F, 3.2899F, 10.9101F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.2899F, -9.8887F, 0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r417 = tail.addOrReplaceChild("cube_r417", CubeListBuilder.create().texOffs(38, 8).addBox(-0.5F, -0.5F, 6.1F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.1267F, -6.0203F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r418 = tail.addOrReplaceChild("cube_r418", CubeListBuilder.create().texOffs(115, 85).addBox(0.0F, -1.075F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.7389F, 5.5694F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r419 = tail.addOrReplaceChild("cube_r419", CubeListBuilder.create().texOffs(85, 115).addBox(0.0F, -0.9923F, -0.0216F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.7949F, 3.0829F, -0.0175F, 0.0F, 0.0F));

		PartDefinition Tailmiddleend = tail.addOrReplaceChild("Tailmiddleend", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.4F, 6.0F, -0.027F, -0.0436F, 0.0012F));

		PartDefinition cube_r420 = Tailmiddleend.addOrReplaceChild("cube_r420", CubeListBuilder.create().texOffs(65, 95).addBox(0.0F, -1.3269F, 3.9745F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(73, 115).addBox(0.0F, -1.1269F, 1.9745F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(80, 102).addBox(0.0F, -0.9269F, -0.0255F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5456F, 0.9856F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r421 = Tailmiddleend.addOrReplaceChild("cube_r421", CubeListBuilder.create().texOffs(97, 115).addBox(0.0F, 6.2899F, 18.9101F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(115, 94).addBox(0.0F, 5.6899F, 16.9101F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(115, 91).addBox(0.0F, 5.2899F, 14.9101F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.6899F, -15.8887F, 0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r422 = Tailmiddleend.addOrReplaceChild("cube_r422", CubeListBuilder.create().texOffs(32, 43).addBox(-0.5F, -0.6F, -0.5F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0456F, 0.4856F, 0.0524F, 0.0F, 0.0F));

		PartDefinition Tailend = Tailmiddleend.addOrReplaceChild("Tailend", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.8877F, 5.908F, -0.0319F, -0.0872F, 0.0028F));

		PartDefinition cube_r423 = Tailend.addOrReplaceChild("cube_r423", CubeListBuilder.create().texOffs(82, 115).addBox(0.0F, -1.5269F, 9.8745F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(79, 115).addBox(0.0F, -1.5269F, 7.8745F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(76, 115).addBox(0.0F, -1.5269F, 5.9745F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3421F, -4.9224F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r424 = Tailend.addOrReplaceChild("cube_r424", CubeListBuilder.create().texOffs(40, 0).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.4474F, 1.027F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Tailend2 = Tailend.addOrReplaceChild("Tailend2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.2144F, 5.9262F, -0.023F, 0.0F, 0.0F));

		PartDefinition cube_r425 = Tailend2.addOrReplaceChild("cube_r425", CubeListBuilder.create().texOffs(17, 36).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.002F)), PartPose.offsetAndRotation(0.0F, 0.5F, 0.0F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Tailend3 = Tailend2.addOrReplaceChild("Tailend3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.3278F, 5.8848F, -0.0582F, -0.0871F, 0.0051F));

		PartDefinition cube_r426 = Tailend3.addOrReplaceChild("cube_r426", CubeListBuilder.create().texOffs(36, 19).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Tailend4 = Tailend3.addOrReplaceChild("Tailend4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.2217F, 5.874F, -0.0231F, -0.0872F, 0.002F));

		PartDefinition cube_r427 = Tailend4.addOrReplaceChild("cube_r427", CubeListBuilder.create().texOffs(0, 37).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Tailend5 = Tailend4.addOrReplaceChild("Tailend5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.1836F, 5.9018F, -0.0582F, -0.0871F, 0.0051F));

		PartDefinition cube_r428 = Tailend5.addOrReplaceChild("cube_r428", CubeListBuilder.create().texOffs(15, 44).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Tailend6 = Tailend5.addOrReplaceChild("Tailend6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.1957F, 5.8092F, -0.0319F, -0.0872F, 0.0028F));

		PartDefinition cube_r429 = Tailend6.addOrReplaceChild("cube_r429", CubeListBuilder.create().texOffs(34, 35).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Tailend7 = Tailend6.addOrReplaceChild("Tailend7", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.2371F, 5.8315F, -0.05F, -0.1743F, 0.0087F));

		PartDefinition cube_r430 = Tailend7.addOrReplaceChild("cube_r430", CubeListBuilder.create().texOffs(0, 11).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Rightthigh = Hips.addOrReplaceChild("Rightthigh", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3F, 0.53F, -1.4203F, -0.2361F, 0.0F, 0.0F));

		PartDefinition cube_r431 = Rightthigh.addOrReplaceChild("cube_r431", CubeListBuilder.create().texOffs(94, 65).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, -0.1148F, -0.6668F, 0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r432 = Rightthigh.addOrReplaceChild("cube_r432", CubeListBuilder.create().texOffs(91, 26).addBox(-1.3F, -1.5F, -0.1F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.5F, 0.6637F, 0.6192F, 0.9599F, 0.0F, 0.0F));

		PartDefinition cube_r433 = Rightthigh.addOrReplaceChild("cube_r433", CubeListBuilder.create().texOffs(53, 93).addBox(-0.5F, 0.9325F, 0.2101F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.5F, 3.4725F, -0.3881F, 0.0218F, 0.0F, 0.0F));

		PartDefinition cube_r434 = Rightthigh.addOrReplaceChild("cube_r434", CubeListBuilder.create().texOffs(40, 96).addBox(-0.5F, -0.0352F, 0.341F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(31, 111).addBox(-0.5F, -0.0352F, -0.0591F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.5F, 3.4725F, -0.3881F, -0.0654F, 0.0F, 0.0F));

		PartDefinition cube_r435 = Rightthigh.addOrReplaceChild("cube_r435", CubeListBuilder.create().texOffs(98, 32).addBox(-0.5F, -6.7134F, 3.542F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F))
				.texOffs(88, 111).addBox(-0.5F, -6.1134F, 4.542F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(69, 111).addBox(-0.5F, -6.7134F, 4.542F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.5F, 3.4725F, -0.3881F, -2.2209F, 0.0F, 0.0F));

		PartDefinition cube_r436 = Rightthigh.addOrReplaceChild("cube_r436", CubeListBuilder.create().texOffs(0, 45).addBox(-0.5F, -0.6697F, 2.3026F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.009F))
				.texOffs(46, 59).addBox(-0.5F, -0.3697F, 3.9026F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(0.5F, 3.4725F, -0.3881F, -1.3919F, 0.0F, 0.0F));

		PartDefinition cube_r437 = Rightthigh.addOrReplaceChild("cube_r437", CubeListBuilder.create().texOffs(49, 109).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.5F, 11.3611F, 0.3979F, -2.7009F, 0.0F, 0.0F));

		PartDefinition cube_r438 = Rightthigh.addOrReplaceChild("cube_r438", CubeListBuilder.create().texOffs(34, 76).addBox(-0.5F, -0.8155F, 0.9489F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.5F, 3.4725F, -0.3881F, -1.5053F, 0.0F, 0.0F));

		PartDefinition cube_r439 = Rightthigh.addOrReplaceChild("cube_r439", CubeListBuilder.create().texOffs(106, 43).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.5F, -0.0273F, 1.498F, 1.2392F, 0.0F, 0.0F));

		PartDefinition cube_r440 = Rightthigh.addOrReplaceChild("cube_r440", CubeListBuilder.create().texOffs(50, 106).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.5F, -0.8612F, 0.9461F, 0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r441 = Rightthigh.addOrReplaceChild("cube_r441", CubeListBuilder.create().texOffs(55, 98).addBox(-0.5F, -5.35F, -0.375F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(0.5F, 4.4322F, -0.0506F, -0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r442 = Rightthigh.addOrReplaceChild("cube_r442", CubeListBuilder.create().texOffs(48, 93).addBox(-0.5F, -1.0F, 0.65F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.5F, 1.4322F, -0.5506F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r443 = Rightthigh.addOrReplaceChild("cube_r443", CubeListBuilder.create().texOffs(94, 50).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.4322F, -0.5506F, 0.0436F, 0.0F, 0.0F));

		PartDefinition Rightshin = Rightthigh.addOrReplaceChild("Rightshin", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, 12.0983F, 2.0304F, 1.819F, 0.0F, 0.0F));

		PartDefinition cube_r444 = Rightshin.addOrReplaceChild("cube_r444", CubeListBuilder.create().texOffs(5, 93).addBox(-0.5F, -5.6969F, -1.3557F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.7F, 5.8818F, -0.3752F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r445 = Rightshin.addOrReplaceChild("cube_r445", CubeListBuilder.create().texOffs(33, 84).addBox(-0.5F, -5.7241F, -0.7955F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.7F, 5.8818F, -0.3752F, -0.192F, 0.0F, 0.0F));

		PartDefinition cube_r446 = Rightshin.addOrReplaceChild("cube_r446", CubeListBuilder.create().texOffs(92, 70).addBox(-0.5F, -5.5434F, -1.7991F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.199F)), PartPose.offsetAndRotation(0.7F, 5.8818F, -0.3752F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r447 = Rightshin.addOrReplaceChild("cube_r447", CubeListBuilder.create().texOffs(38, 64).addBox(-0.5F, -0.1535F, -0.6966F, 1.0F, 9.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.7F, 5.8818F, -0.3752F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r448 = Rightshin.addOrReplaceChild("cube_r448", CubeListBuilder.create().texOffs(50, 98).addBox(-0.5F, -1.6463F, -0.6891F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.7F, 5.8818F, -0.3752F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r449 = Rightshin.addOrReplaceChild("cube_r449", CubeListBuilder.create().texOffs(113, 18).addBox(-0.5F, 0.6F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F))
				.texOffs(112, 79).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.5F, 1.6978F, -1.0655F, 0.4058F, 0.0F, 0.0F));

		PartDefinition cube_r450 = Rightshin.addOrReplaceChild("cube_r450", CubeListBuilder.create().texOffs(5, 103).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.5F, 0.6979F, -1.0786F, 1.5839F, 0.0F, 0.0F));

		PartDefinition cube_r451 = Rightshin.addOrReplaceChild("cube_r451", CubeListBuilder.create().texOffs(106, 62).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.5F, -0.0456F, -0.2436F, 2.762F, 0.0F, 0.0F));

		PartDefinition cube_r452 = Rightshin.addOrReplaceChild("cube_r452", CubeListBuilder.create().texOffs(113, 3).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.5F, 0.1151F, 0.7434F, -1.7322F, 0.0F, 0.0F));

		PartDefinition cube_r453 = Rightshin.addOrReplaceChild("cube_r453", CubeListBuilder.create().texOffs(104, 39).addBox(-0.5F, -2.35F, -0.625F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.5F, 2.4423F, 0.0382F, -0.5541F, 0.0F, 0.0F));

		PartDefinition cube_r454 = Rightshin.addOrReplaceChild("cube_r454", CubeListBuilder.create().texOffs(105, 54).addBox(-0.5F, -1.65F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.5F, 2.4423F, 0.0382F, -0.336F, 0.0F, 0.0F));

		PartDefinition cube_r455 = Rightshin.addOrReplaceChild("cube_r455", CubeListBuilder.create().texOffs(0, 69).addBox(-0.5F, -8.0F, -1.0F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(-0.5F, 9.46F, 0.0793F, -0.0654F, 0.0F, 0.0F));

		PartDefinition cube_r456 = Rightshin.addOrReplaceChild("cube_r456", CubeListBuilder.create().texOffs(84, 18).addBox(-0.5F, 5.0F, -0.2F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.5F, 4.3984F, -0.0612F, -0.1309F, 0.0F, 0.0F));

		PartDefinition Rightankle = Rightshin.addOrReplaceChild("Rightankle", CubeListBuilder.create().texOffs(7, 64).addBox(-1.0F, -0.3F, -0.5F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.01F, 14.4685F, -1.392F, -0.7665F, 0.0F, 0.0F));

		PartDefinition cube_r457 = Rightankle.addOrReplaceChild("cube_r457", CubeListBuilder.create().texOffs(25, 104).addBox(-0.5F, -0.2555F, -0.7527F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.821F, 4.3696F, 0.5964F, 0.829F, 0.0F, 0.1571F));

		PartDefinition cube_r458 = Rightankle.addOrReplaceChild("cube_r458", CubeListBuilder.create().texOffs(35, 104).addBox(-0.5F, -1.7445F, -0.7527F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.821F, 4.3696F, 0.5964F, 0.1745F, 0.0F, 0.1571F));

		PartDefinition Rightfoot = Rightankle.addOrReplaceChild("Rightfoot", CubeListBuilder.create().texOffs(53, 8).addBox(-0.9F, -0.4F, -2.7F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.58F, 0.1203F, 0.9491F, 0.0F, 0.0F));

		PartDefinition Rightfoot2 = Rightfoot.addOrReplaceChild("Rightfoot2", CubeListBuilder.create().texOffs(0, 30).addBox(-0.9F, -0.8F, -5.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3916F, -2.7038F, -0.3686F, 0.0F, 0.0F));

		PartDefinition Rightfoot3 = Rightankle.addOrReplaceChild("Rightfoot3", CubeListBuilder.create().texOffs(0, 85).addBox(-0.9F, -0.1F, -1.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 5.3307F, -0.4623F, 0.0328F, 0.0F, 0.0F));

		PartDefinition Rightfoot4 = Rightfoot3.addOrReplaceChild("Rightfoot4", CubeListBuilder.create().texOffs(85, 70).addBox(-0.9F, -0.8F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 0.6619F, -1.317F, -1.1976F, 0.0F, 0.0F));

		PartDefinition Rightfoot5 = Rightfoot4.addOrReplaceChild("Rightfoot5", CubeListBuilder.create().texOffs(68, 6).addBox(0.1F, -0.2F, -3.0F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -0.3405F, -1.4082F, -0.8727F, 0.0F, 0.0F));

		PartDefinition Leftthigh = Hips.addOrReplaceChild("Leftthigh", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3F, 0.53F, -1.4203F, -0.7597F, 0.0F, 0.0F));

		PartDefinition cube_r459 = Leftthigh.addOrReplaceChild("cube_r459", CubeListBuilder.create().texOffs(95, 29).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, -0.1148F, -0.6668F, 0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r460 = Leftthigh.addOrReplaceChild("cube_r460", CubeListBuilder.create().texOffs(93, 4).addBox(-0.7F, -1.5F, -0.1F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.5F, 0.6637F, 0.6192F, 0.9599F, 0.0F, 0.0F));

		PartDefinition cube_r461 = Leftthigh.addOrReplaceChild("cube_r461", CubeListBuilder.create().texOffs(94, 42).addBox(-0.5F, 0.9325F, 0.2101F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.5F, 3.4725F, -0.3881F, 0.0218F, 0.0F, 0.0F));

		PartDefinition cube_r462 = Leftthigh.addOrReplaceChild("cube_r462", CubeListBuilder.create().texOffs(86, 96).addBox(-0.5F, -0.0352F, 0.341F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(111, 61).addBox(-0.5F, -0.0352F, -0.0591F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.5F, 3.4725F, -0.3881F, -0.0654F, 0.0F, 0.0F));

		PartDefinition cube_r463 = Leftthigh.addOrReplaceChild("cube_r463", CubeListBuilder.create().texOffs(45, 98).addBox(-0.5F, -6.7134F, 3.542F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F))
				.texOffs(111, 101).addBox(-0.5F, -6.1134F, 4.542F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(93, 111).addBox(-0.5F, -6.7134F, 4.542F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-0.5F, 3.4725F, -0.3881F, -2.2209F, 0.0F, 0.0F));

		PartDefinition cube_r464 = Leftthigh.addOrReplaceChild("cube_r464", CubeListBuilder.create().texOffs(47, 43).addBox(-0.5F, -0.6697F, 2.3026F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.009F))
				.texOffs(60, 42).addBox(-0.5F, -0.3697F, 3.9026F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(-0.5F, 3.4725F, -0.3881F, -1.3919F, 0.0F, 0.0F));

		PartDefinition cube_r465 = Leftthigh.addOrReplaceChild("cube_r465", CubeListBuilder.create().texOffs(109, 106).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(-0.5F, 11.3611F, 0.3979F, -2.7009F, 0.0F, 0.0F));

		PartDefinition cube_r466 = Leftthigh.addOrReplaceChild("cube_r466", CubeListBuilder.create().texOffs(5, 77).addBox(-0.5F, -0.8155F, 0.9489F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.5F, 3.4725F, -0.3881F, -1.5053F, 0.0F, 0.0F));

		PartDefinition cube_r467 = Leftthigh.addOrReplaceChild("cube_r467", CubeListBuilder.create().texOffs(45, 106).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.5F, -0.0273F, 1.498F, 1.2392F, 0.0F, 0.0F));

		PartDefinition cube_r468 = Leftthigh.addOrReplaceChild("cube_r468", CubeListBuilder.create().texOffs(60, 106).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.5F, -0.8612F, 0.9461F, 0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r469 = Leftthigh.addOrReplaceChild("cube_r469", CubeListBuilder.create().texOffs(65, 98).addBox(-0.5F, -5.35F, -0.375F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(-0.5F, 4.4322F, -0.0506F, -0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r470 = Leftthigh.addOrReplaceChild("cube_r470", CubeListBuilder.create().texOffs(94, 37).addBox(-0.5F, -1.0F, 0.65F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.5F, 1.4322F, -0.5506F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r471 = Leftthigh.addOrReplaceChild("cube_r471", CubeListBuilder.create().texOffs(25, 95).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.4322F, -0.5506F, 0.0436F, 0.0F, 0.0F));

		PartDefinition Leftshin = Leftthigh.addOrReplaceChild("Leftshin", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, 12.0983F, 2.0304F, 1.0336F, 0.0F, 0.0F));

		PartDefinition cube_r472 = Leftshin.addOrReplaceChild("cube_r472", CubeListBuilder.create().texOffs(10, 93).addBox(-0.5F, -5.6969F, -1.3557F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(-0.7F, 5.8818F, -0.3752F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r473 = Leftshin.addOrReplaceChild("cube_r473", CubeListBuilder.create().texOffs(38, 84).addBox(-0.5F, -5.7241F, -0.7955F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(-0.7F, 5.8818F, -0.3752F, -0.192F, 0.0F, 0.0F));

		PartDefinition cube_r474 = Leftshin.addOrReplaceChild("cube_r474", CubeListBuilder.create().texOffs(92, 75).addBox(-0.5F, -5.5434F, -1.7991F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.199F)), PartPose.offsetAndRotation(-0.7F, 5.8818F, -0.3752F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r475 = Leftshin.addOrReplaceChild("cube_r475", CubeListBuilder.create().texOffs(32, 65).addBox(-0.5F, -0.1535F, -0.6966F, 1.0F, 9.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(-0.7F, 5.8818F, -0.3752F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r476 = Leftshin.addOrReplaceChild("cube_r476", CubeListBuilder.create().texOffs(60, 98).addBox(-0.5F, -1.6463F, -0.6891F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.7F, 5.8818F, -0.3752F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r477 = Leftshin.addOrReplaceChild("cube_r477", CubeListBuilder.create().texOffs(113, 21).addBox(-0.5F, 0.6F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F))
				.texOffs(98, 112).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.5F, 1.6978F, -1.0655F, 0.4058F, 0.0F, 0.0F));

		PartDefinition cube_r478 = Leftshin.addOrReplaceChild("cube_r478", CubeListBuilder.create().texOffs(10, 103).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.5F, 0.6979F, -1.0786F, 1.5839F, 0.0F, 0.0F));

		PartDefinition cube_r479 = Leftshin.addOrReplaceChild("cube_r479", CubeListBuilder.create().texOffs(65, 106).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.5F, -0.0456F, -0.2436F, 2.762F, 0.0F, 0.0F));

		PartDefinition cube_r480 = Leftshin.addOrReplaceChild("cube_r480", CubeListBuilder.create().texOffs(113, 9).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5F, 0.1151F, 0.7434F, -1.7322F, 0.0F, 0.0F));

		PartDefinition cube_r481 = Leftshin.addOrReplaceChild("cube_r481", CubeListBuilder.create().texOffs(104, 50).addBox(-0.5F, -2.35F, -0.625F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.5F, 2.4423F, 0.0382F, -0.5541F, 0.0F, 0.0F));

		PartDefinition cube_r482 = Leftshin.addOrReplaceChild("cube_r482", CubeListBuilder.create().texOffs(105, 58).addBox(-0.5F, -1.65F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.5F, 2.4423F, 0.0382F, -0.336F, 0.0F, 0.0F));

		PartDefinition cube_r483 = Leftshin.addOrReplaceChild("cube_r483", CubeListBuilder.create().texOffs(43, 71).addBox(-0.5F, -8.0F, -1.0F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(0.5F, 9.46F, 0.0793F, -0.0654F, 0.0F, 0.0F));

		PartDefinition cube_r484 = Leftshin.addOrReplaceChild("cube_r484", CubeListBuilder.create().texOffs(28, 84).addBox(-0.5F, 5.0F, -0.2F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.5F, 4.3984F, -0.0612F, -0.1309F, 0.0F, 0.0F));

		PartDefinition Leftankle = Leftshin.addOrReplaceChild("Leftankle", CubeListBuilder.create().texOffs(14, 64).addBox(-1.0F, -0.3F, -0.5F, 2.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 14.4685F, -1.392F, -0.592F, 0.0F, 0.0F));

		PartDefinition cube_r485 = Leftankle.addOrReplaceChild("cube_r485", CubeListBuilder.create().texOffs(30, 104).addBox(-0.5F, -0.2555F, -0.7527F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.821F, 4.3696F, 0.5964F, 0.829F, 0.0F, -0.1571F));

		PartDefinition cube_r486 = Leftankle.addOrReplaceChild("cube_r486", CubeListBuilder.create().texOffs(104, 35).addBox(-0.5F, -1.7445F, -0.7527F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.821F, 4.3696F, 0.5964F, 0.1745F, 0.0F, -0.1571F));

		PartDefinition Leftfoot = Leftankle.addOrReplaceChild("Leftfoot", CubeListBuilder.create().texOffs(26, 53).addBox(-2.1F, -0.4F, -2.7F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 6.58F, 0.1203F, 1.1673F, 0.0F, 0.0F));

		PartDefinition Leftfoot2 = Leftfoot.addOrReplaceChild("Leftfoot2", CubeListBuilder.create().texOffs(34, 28).addBox(-2.1F, -0.8F, -5.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3916F, -2.7038F, -0.2377F, 0.0F, 0.0F));

		PartDefinition Leftfoot3 = Leftankle.addOrReplaceChild("Leftfoot3", CubeListBuilder.create().texOffs(14, 85).addBox(-0.1F, -0.1F, -1.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 5.3307F, -0.4623F, 0.0328F, 0.0F, 0.0F));

		PartDefinition Leftfoot4 = Leftfoot3.addOrReplaceChild("Leftfoot4", CubeListBuilder.create().texOffs(85, 74).addBox(-0.1F, -0.8F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 0.6619F, -1.317F, -1.1976F, 0.0F, 0.0F));

		PartDefinition Leftfoot5 = Leftfoot4.addOrReplaceChild("Leftfoot5", CubeListBuilder.create().texOffs(62, 68).addBox(-0.1F, -0.2F, -3.0F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.3405F, -1.4082F, -0.8727F, 0.0F, 0.0F));

		PartDefinition bone2 = Hips.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.8434F, -0.9741F, -2.8797F, -0.1396F, 0.0F, 0.1745F));

		PartDefinition cube_r487 = bone2.addOrReplaceChild("cube_r487", CubeListBuilder.create().texOffs(102, 70).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0696F, 1.373F, -2.8159F, 2.5744F, -0.0349F, -0.4363F));

		PartDefinition cube_r488 = bone2.addOrReplaceChild("cube_r488", CubeListBuilder.create().texOffs(84, 13).addBox(-0.5F, -1.5F, -1.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.5834F, -0.058F, -3.1845F, -2.5307F, -0.0349F, -0.4363F));

		PartDefinition cube_r489 = bone2.addOrReplaceChild("cube_r489", CubeListBuilder.create().texOffs(112, 70).addBox(-0.5F, -1.0F, -0.525F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.7554F, -0.5075F, -4.1605F, -1.1345F, -0.0349F, -0.4363F));

		PartDefinition cube_r490 = bone2.addOrReplaceChild("cube_r490", CubeListBuilder.create().texOffs(48, 80).addBox(-0.5F, -2.0F, -1.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.4804F, 0.3137F, -1.3603F, 0.0524F, -0.0349F, -0.4363F));

		PartDefinition cube_r491 = bone2.addOrReplaceChild("cube_r491", CubeListBuilder.create().texOffs(110, 52).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-1.2376F, -1.4555F, -3.12F, 0.3927F, -0.0349F, -0.4363F));

		PartDefinition cube_r492 = bone2.addOrReplaceChild("cube_r492", CubeListBuilder.create().texOffs(49, 112).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.5179F, 0.2189F, -1.534F, -0.7505F, -0.0349F, -0.4363F));

		PartDefinition cube_r493 = bone2.addOrReplaceChild("cube_r493", CubeListBuilder.create().texOffs(110, 55).addBox(-0.5F, 0.475F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F))
				.texOffs(91, 33).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.4754F, 4.8385F, 5.5728F, -2.9415F, 0.0237F, -0.0844F));

		PartDefinition cube_r494 = bone2.addOrReplaceChild("cube_r494", CubeListBuilder.create().texOffs(25, 76).addBox(-0.5552F, -1.412F, -4.2095F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.5559F, 3.55F, 4.4461F, 3.0363F, 0.0237F, -0.0844F));

		PartDefinition cube_r495 = bone2.addOrReplaceChild("cube_r495", CubeListBuilder.create().texOffs(55, 106).addBox(-0.6609F, -3.8334F, -0.3311F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.5559F, 2.55F, 3.5461F, -2.1649F, 0.0267F, -0.0836F));

		PartDefinition cube_r496 = bone2.addOrReplaceChild("cube_r496", CubeListBuilder.create().texOffs(75, 0).addBox(-0.6609F, -0.6689F, -2.8584F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.5559F, 2.55F, 3.5461F, 2.5474F, 0.0267F, -0.0836F));

		PartDefinition cube_r497 = bone2.addOrReplaceChild("cube_r497", CubeListBuilder.create().texOffs(69, 85).addBox(-0.6741F, -0.7549F, 1.2277F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.5559F, 3.55F, 4.4461F, 2.2516F, -0.0344F, -0.0061F));

		PartDefinition cube_r498 = bone2.addOrReplaceChild("cube_r498", CubeListBuilder.create().texOffs(79, 98).addBox(-0.5F, -1.0F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.6593F, 0.8616F, 2.0185F, 0.1571F, -0.0349F, 0.0F));

		PartDefinition cube_r499 = bone2.addOrReplaceChild("cube_r499", CubeListBuilder.create().texOffs(29, 58).addBox(-0.5F, -2.1F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.6476F, 2.9468F, 1.6845F, 0.5498F, -0.0349F, 0.0F));

		PartDefinition cube_r500 = bone2.addOrReplaceChild("cube_r500", CubeListBuilder.create().texOffs(66, 0).addBox(-0.5F, -3.1F, -0.325F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.5887F, 3.2056F, -0.0029F, 0.1134F, -0.0349F, 0.0F));

		PartDefinition cube_r501 = bone2.addOrReplaceChild("cube_r501", CubeListBuilder.create().texOffs(84, 101).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.4921F, 3.5728F, 0.2312F, 0.7418F, -0.0024F, -0.0348F));

		PartDefinition cube_r502 = bone2.addOrReplaceChild("cube_r502", CubeListBuilder.create().texOffs(76, 72).addBox(-1.0433F, -0.3326F, -7.9375F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(-0.0949F, 6.1564F, 2.2019F, 2.3752F, 0.0688F, -0.1217F));

		PartDefinition cube_r503 = bone2.addOrReplaceChild("cube_r503", CubeListBuilder.create().texOffs(91, 12).addBox(-1.0433F, 2.6023F, -7.5735F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(-0.0949F, 6.1564F, 2.2019F, 2.0261F, 0.0688F, -0.1217F));

		PartDefinition cube_r504 = bone2.addOrReplaceChild("cube_r504", CubeListBuilder.create().texOffs(112, 82).addBox(-1.0433F, 5.8269F, -4.099F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.094F)), PartPose.offsetAndRotation(-0.0949F, 6.1564F, 2.2019F, 1.7207F, 0.0688F, -0.1217F));

		PartDefinition cube_r505 = bone2.addOrReplaceChild("cube_r505", CubeListBuilder.create().texOffs(55, 80).addBox(-0.5F, -1.9F, -1.9F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.102F)), PartPose.offsetAndRotation(0.3438F, 11.889F, 6.3219F, -1.5518F, 0.0688F, -0.1217F));

		PartDefinition cube_r506 = bone2.addOrReplaceChild("cube_r506", CubeListBuilder.create().texOffs(84, 8).addBox(-1.0433F, -8.6918F, -0.0015F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.094F)), PartPose.offsetAndRotation(-0.0949F, 6.1564F, 2.2019F, -2.2499F, 0.0688F, -0.1217F));

		PartDefinition cube_r507 = bone2.addOrReplaceChild("cube_r507", CubeListBuilder.create().texOffs(10, 113).addBox(-1.0433F, -3.8203F, -7.8452F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F))
				.texOffs(40, 105).addBox(-1.0433F, -3.0203F, -7.8452F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(-0.0949F, 6.1564F, 2.2019F, 2.8988F, 0.0688F, -0.1217F));

		PartDefinition cube_r508 = bone2.addOrReplaceChild("cube_r508", CubeListBuilder.create().texOffs(69, 93).addBox(-1.0433F, -1.9011F, -7.4674F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0949F, 6.1564F, 2.2019F, 2.7155F, 0.0688F, -0.1217F));

		PartDefinition cube_r509 = bone2.addOrReplaceChild("cube_r509", CubeListBuilder.create().texOffs(48, 85).addBox(-0.5F, -0.525F, -0.575F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.1171F, 9.1383F, 7.9018F, 0.7957F, 0.0688F, -0.1217F));

		PartDefinition cube_r510 = bone2.addOrReplaceChild("cube_r510", CubeListBuilder.create().texOffs(112, 76).addBox(-1.0433F, 3.5926F, -5.0752F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)), PartPose.offsetAndRotation(-0.0949F, 6.1564F, 2.2019F, 1.8428F, 0.0688F, -0.1217F));

		PartDefinition cube_r511 = bone2.addOrReplaceChild("cube_r511", CubeListBuilder.create().texOffs(9, 82).addBox(-0.5F, -3.0F, -0.3F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(-0.0032F, 9.0763F, 5.8831F, 0.998F, 0.0702F, -0.0519F));

		PartDefinition cube_r512 = bone2.addOrReplaceChild("cube_r512", CubeListBuilder.create().texOffs(43, 90).addBox(-0.8179F, 1.6365F, -0.419F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.094F)), PartPose.offsetAndRotation(-0.0949F, 6.1564F, 2.2019F, 0.8235F, 0.0702F, -0.0519F));

		PartDefinition cube_r513 = bone2.addOrReplaceChild("cube_r513", CubeListBuilder.create().texOffs(0, 93).addBox(-0.5F, -1.5F, -0.7F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.2825F, 6.3629F, 2.6965F, 0.8933F, 0.0702F, -0.0519F));

		PartDefinition cube_r514 = bone2.addOrReplaceChild("cube_r514", CubeListBuilder.create().texOffs(103, 20).addBox(-0.5F, -0.1F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.4674F, 4.2163F, -0.6982F, -2.8798F, -0.0024F, -0.0348F));

		PartDefinition cube_r515 = bone2.addOrReplaceChild("cube_r515", CubeListBuilder.create().texOffs(20, 103).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.4465F, 4.8506F, -0.2111F, 2.2253F, -0.0024F, -0.0348F));

		PartDefinition cube_r516 = bone2.addOrReplaceChild("cube_r516", CubeListBuilder.create().texOffs(103, 6).addBox(-0.5F, -0.7F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.4611F, 4.5021F, 0.8128F, 0.9163F, -0.0024F, -0.0348F));

		PartDefinition cube_r517 = bone2.addOrReplaceChild("cube_r517", CubeListBuilder.create().texOffs(43, 84).addBox(-0.5107F, -0.1242F, 1.1325F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(-0.4949F, 3.0564F, -1.5981F, 0.48F, -0.0024F, -0.0348F));

		PartDefinition cube_r518 = bone2.addOrReplaceChild("cube_r518", CubeListBuilder.create().texOffs(62, 76).addBox(-0.5F, -1.5F, -1.4F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5854F, 1.53F, -0.0991F, 0.5061F, -0.0349F, 0.0F));

		PartDefinition cube_r519 = bone2.addOrReplaceChild("cube_r519", CubeListBuilder.create().texOffs(84, 0).addBox(-0.9997F, -2.0655F, -1.9211F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1018F, 0.0856F, 0.3707F, 0.0698F, -0.0349F, -0.4363F));

		PartDefinition cube_r520 = bone2.addOrReplaceChild("cube_r520", CubeListBuilder.create().texOffs(113, 6).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-1.3982F, -1.0911F, 5.4585F, 2.1817F, -0.0349F, -0.4363F));

		PartDefinition cube_r521 = bone2.addOrReplaceChild("cube_r521", CubeListBuilder.create().texOffs(5, 113).addBox(-0.5F, -2.325F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-1.0015F, -0.1673F, 6.3445F, 0.8727F, -0.0349F, -0.4363F));

		PartDefinition cube_r522 = bone2.addOrReplaceChild("cube_r522", CubeListBuilder.create().texOffs(15, 103).addBox(-0.5F, -0.525F, -0.425F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.017F)), PartPose.offsetAndRotation(-0.968F, -0.2215F, 4.8161F, 1.3963F, -0.0349F, -0.4363F));

		PartDefinition cube_r523 = bone2.addOrReplaceChild("cube_r523", CubeListBuilder.create().texOffs(60, 102).addBox(-0.5F, -1.4F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-1.1697F, -0.7835F, 3.2516F, 2.1817F, -0.0349F, -0.4363F));

		PartDefinition cube_r524 = bone2.addOrReplaceChild("cube_r524", CubeListBuilder.create().texOffs(70, 104).addBox(-0.5F, -3.375F, -0.375F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0706F, -0.3711F, 5.6706F, 1.6581F, -0.0349F, -0.4363F));

		PartDefinition cube_r525 = bone2.addOrReplaceChild("cube_r525", CubeListBuilder.create().texOffs(55, 85).addBox(-0.9997F, -1.0662F, 0.102F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-0.1018F, 0.0856F, 0.3707F, 0.1309F, -0.0349F, -0.4363F));

		PartDefinition cube_r526 = bone2.addOrReplaceChild("cube_r526", CubeListBuilder.create().texOffs(83, 82).addBox(-0.5F, -0.275F, -0.6F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(-1.5213F, -1.5344F, 3.2873F, -0.0524F, -0.0349F, -0.4363F));

		PartDefinition cube_r527 = bone2.addOrReplaceChild("cube_r527", CubeListBuilder.create().texOffs(43, 65).addBox(-0.9997F, -0.0682F, -0.5642F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.947F, -1.727F, 0.3707F, 0.1309F, -0.0349F, -0.4363F));

		PartDefinition bone3 = Hips.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.8434F, -0.9741F, -2.8797F, -0.1396F, 0.0F, -0.1745F));

		PartDefinition cube_r528 = bone3.addOrReplaceChild("cube_r528", CubeListBuilder.create().texOffs(102, 70).mirror().addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.0696F, 1.373F, -2.8159F, 2.5744F, 0.0349F, 0.4363F));

		PartDefinition cube_r529 = bone3.addOrReplaceChild("cube_r529", CubeListBuilder.create().texOffs(84, 13).mirror().addBox(-0.5F, -1.5F, -1.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(0.5834F, -0.058F, -3.1845F, -2.5307F, 0.0349F, 0.4363F));

		PartDefinition cube_r530 = bone3.addOrReplaceChild("cube_r530", CubeListBuilder.create().texOffs(112, 70).mirror().addBox(-0.5F, -1.0F, -0.525F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.7554F, -0.5075F, -4.1605F, -1.1345F, 0.0349F, 0.4363F));

		PartDefinition cube_r531 = bone3.addOrReplaceChild("cube_r531", CubeListBuilder.create().texOffs(48, 80).mirror().addBox(-0.5F, -2.0F, -1.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(0.4804F, 0.3137F, -1.3603F, 0.0524F, 0.0349F, 0.4363F));

		PartDefinition cube_r532 = bone3.addOrReplaceChild("cube_r532", CubeListBuilder.create().texOffs(110, 52).mirror().addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(1.2376F, -1.4555F, -3.12F, 0.3927F, 0.0349F, 0.4363F));

		PartDefinition cube_r533 = bone3.addOrReplaceChild("cube_r533", CubeListBuilder.create().texOffs(49, 112).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.5179F, 0.2189F, -1.534F, -0.7505F, 0.0349F, 0.4363F));

		PartDefinition cube_r534 = bone3.addOrReplaceChild("cube_r534", CubeListBuilder.create().texOffs(110, 55).mirror().addBox(-0.5F, 0.475F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false)
				.texOffs(91, 33).mirror().addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.4754F, 4.8385F, 5.5728F, -2.9415F, -0.0237F, 0.0844F));

		PartDefinition cube_r535 = bone3.addOrReplaceChild("cube_r535", CubeListBuilder.create().texOffs(25, 76).mirror().addBox(-0.4448F, -1.412F, -4.2095F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.5559F, 3.55F, 4.4461F, 3.0363F, -0.0237F, 0.0844F));

		PartDefinition cube_r536 = bone3.addOrReplaceChild("cube_r536", CubeListBuilder.create().texOffs(55, 106).mirror().addBox(-0.3392F, -3.8334F, -0.3311F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.5559F, 2.55F, 3.5461F, -2.1649F, -0.0267F, 0.0836F));

		PartDefinition cube_r537 = bone3.addOrReplaceChild("cube_r537", CubeListBuilder.create().texOffs(75, 0).mirror().addBox(-0.3392F, -0.6689F, -2.8584F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.5559F, 2.55F, 3.5461F, 2.5474F, -0.0267F, 0.0836F));

		PartDefinition cube_r538 = bone3.addOrReplaceChild("cube_r538", CubeListBuilder.create().texOffs(69, 85).mirror().addBox(-0.3259F, -0.7549F, 1.2277F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.5559F, 3.55F, 4.4461F, 2.2516F, 0.0344F, 0.0061F));

		PartDefinition cube_r539 = bone3.addOrReplaceChild("cube_r539", CubeListBuilder.create().texOffs(79, 98).mirror().addBox(-0.5F, -1.0F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(0.6593F, 0.8616F, 2.0185F, 0.1571F, 0.0349F, 0.0F));

		PartDefinition cube_r540 = bone3.addOrReplaceChild("cube_r540", CubeListBuilder.create().texOffs(29, 58).mirror().addBox(-0.5F, -2.1F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.6476F, 2.9468F, 1.6845F, 0.5498F, 0.0349F, 0.0F));

		PartDefinition cube_r541 = bone3.addOrReplaceChild("cube_r541", CubeListBuilder.create().texOffs(66, 0).mirror().addBox(-0.5F, -3.1F, -0.325F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.008F)).mirror(false), PartPose.offsetAndRotation(0.5887F, 3.2056F, -0.0029F, 0.1134F, 0.0349F, 0.0F));

		PartDefinition cube_r542 = bone3.addOrReplaceChild("cube_r542", CubeListBuilder.create().texOffs(84, 101).mirror().addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.4921F, 3.5728F, 0.2312F, 0.7418F, 0.0024F, 0.0348F));

		PartDefinition cube_r543 = bone3.addOrReplaceChild("cube_r543", CubeListBuilder.create().texOffs(76, 72).mirror().addBox(0.0433F, -0.3326F, -7.9375F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.0949F, 6.1564F, 2.2019F, 2.3752F, -0.0688F, 0.1217F));

		PartDefinition cube_r544 = bone3.addOrReplaceChild("cube_r544", CubeListBuilder.create().texOffs(91, 12).mirror().addBox(0.0433F, 2.6023F, -7.5735F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0949F, 6.1564F, 2.2019F, 2.0261F, -0.0688F, 0.1217F));

		PartDefinition cube_r545 = bone3.addOrReplaceChild("cube_r545", CubeListBuilder.create().texOffs(112, 82).mirror().addBox(0.0433F, 5.8269F, -4.099F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.094F)).mirror(false), PartPose.offsetAndRotation(0.0949F, 6.1564F, 2.2019F, 1.7207F, -0.0688F, 0.1217F));

		PartDefinition cube_r546 = bone3.addOrReplaceChild("cube_r546", CubeListBuilder.create().texOffs(55, 80).mirror().addBox(-0.5F, -1.9F, -1.9F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.102F)).mirror(false), PartPose.offsetAndRotation(-0.3438F, 11.889F, 6.3219F, -1.5518F, -0.0688F, 0.1217F));

		PartDefinition cube_r547 = bone3.addOrReplaceChild("cube_r547", CubeListBuilder.create().texOffs(84, 8).mirror().addBox(0.0433F, -8.6918F, -0.0015F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.094F)).mirror(false), PartPose.offsetAndRotation(0.0949F, 6.1564F, 2.2019F, -2.2499F, -0.0688F, 0.1217F));

		PartDefinition cube_r548 = bone3.addOrReplaceChild("cube_r548", CubeListBuilder.create().texOffs(10, 113).mirror().addBox(0.0433F, -3.8203F, -7.8452F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false)
				.texOffs(40, 105).mirror().addBox(0.0433F, -3.0203F, -7.8452F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.0949F, 6.1564F, 2.2019F, 2.8988F, -0.0688F, 0.1217F));

		PartDefinition cube_r549 = bone3.addOrReplaceChild("cube_r549", CubeListBuilder.create().texOffs(69, 93).mirror().addBox(0.0433F, -1.9011F, -7.4674F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0949F, 6.1564F, 2.2019F, 2.7155F, -0.0688F, 0.1217F));

		PartDefinition cube_r550 = bone3.addOrReplaceChild("cube_r550", CubeListBuilder.create().texOffs(48, 85).mirror().addBox(-0.5F, -0.525F, -0.575F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(-0.1171F, 9.1383F, 7.9018F, 0.7957F, -0.0688F, 0.1217F));

		PartDefinition cube_r551 = bone3.addOrReplaceChild("cube_r551", CubeListBuilder.create().texOffs(112, 76).mirror().addBox(0.0433F, 3.5926F, -5.0752F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)).mirror(false), PartPose.offsetAndRotation(0.0949F, 6.1564F, 2.2019F, 1.8428F, -0.0688F, 0.1217F));

		PartDefinition cube_r552 = bone3.addOrReplaceChild("cube_r552", CubeListBuilder.create().texOffs(9, 82).mirror().addBox(-0.5F, -3.0F, -0.3F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.0032F, 9.0763F, 5.8831F, 0.998F, -0.0702F, 0.0519F));

		PartDefinition cube_r553 = bone3.addOrReplaceChild("cube_r553", CubeListBuilder.create().texOffs(43, 90).mirror().addBox(-0.1821F, 1.6365F, -0.419F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.094F)).mirror(false), PartPose.offsetAndRotation(0.0949F, 6.1564F, 2.2019F, 0.8235F, -0.0702F, 0.0519F));

		PartDefinition cube_r554 = bone3.addOrReplaceChild("cube_r554", CubeListBuilder.create().texOffs(0, 93).mirror().addBox(-0.5F, -1.5F, -0.7F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.2825F, 6.3629F, 2.6965F, 0.8933F, -0.0702F, 0.0519F));

		PartDefinition cube_r555 = bone3.addOrReplaceChild("cube_r555", CubeListBuilder.create().texOffs(103, 20).mirror().addBox(-0.5F, -0.1F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.4674F, 4.2163F, -0.6982F, -2.8798F, 0.0024F, 0.0348F));

		PartDefinition cube_r556 = bone3.addOrReplaceChild("cube_r556", CubeListBuilder.create().texOffs(20, 103).mirror().addBox(-0.5F, -0.1F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.4465F, 4.8506F, -0.2111F, 2.2253F, 0.0024F, 0.0348F));

		PartDefinition cube_r557 = bone3.addOrReplaceChild("cube_r557", CubeListBuilder.create().texOffs(103, 6).mirror().addBox(-0.5F, -0.7F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.4611F, 4.5021F, 0.8128F, 0.9163F, 0.0024F, 0.0348F));

		PartDefinition cube_r558 = bone3.addOrReplaceChild("cube_r558", CubeListBuilder.create().texOffs(43, 84).mirror().addBox(-0.4893F, -0.1242F, 1.1325F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(0.4949F, 3.0564F, -1.5981F, 0.48F, 0.0024F, 0.0348F));

		PartDefinition cube_r559 = bone3.addOrReplaceChild("cube_r559", CubeListBuilder.create().texOffs(62, 76).mirror().addBox(-0.5F, -1.5F, -1.4F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5854F, 1.53F, -0.0991F, 0.5061F, 0.0349F, 0.0F));

		PartDefinition cube_r560 = bone3.addOrReplaceChild("cube_r560", CubeListBuilder.create().texOffs(84, 0).mirror().addBox(-0.0003F, -2.0655F, -1.9211F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1018F, 0.0856F, 0.3707F, 0.0698F, 0.0349F, 0.4363F));

		PartDefinition cube_r561 = bone3.addOrReplaceChild("cube_r561", CubeListBuilder.create().texOffs(113, 6).mirror().addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(1.3982F, -1.0911F, 5.4585F, 2.1817F, 0.0349F, 0.4363F));

		PartDefinition cube_r562 = bone3.addOrReplaceChild("cube_r562", CubeListBuilder.create().texOffs(5, 113).mirror().addBox(-0.5F, -2.325F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(1.0015F, -0.1673F, 6.3445F, 0.8727F, 0.0349F, 0.4363F));

		PartDefinition cube_r563 = bone3.addOrReplaceChild("cube_r563", CubeListBuilder.create().texOffs(15, 103).mirror().addBox(-0.5F, -0.525F, -0.425F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.017F)).mirror(false), PartPose.offsetAndRotation(0.968F, -0.2215F, 4.8161F, 1.3963F, 0.0349F, 0.4363F));

		PartDefinition cube_r564 = bone3.addOrReplaceChild("cube_r564", CubeListBuilder.create().texOffs(60, 102).mirror().addBox(-0.5F, -1.4F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(1.1697F, -0.7835F, 3.2516F, 2.1817F, 0.0349F, 0.4363F));

		PartDefinition cube_r565 = bone3.addOrReplaceChild("cube_r565", CubeListBuilder.create().texOffs(70, 104).mirror().addBox(-0.5F, -3.375F, -0.375F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.0706F, -0.3711F, 5.6706F, 1.6581F, 0.0349F, 0.4363F));

		PartDefinition cube_r566 = bone3.addOrReplaceChild("cube_r566", CubeListBuilder.create().texOffs(55, 85).mirror().addBox(-0.0003F, -1.0662F, 0.102F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(0.1018F, 0.0856F, 0.3707F, 0.1309F, 0.0349F, 0.4363F));

		PartDefinition cube_r567 = bone3.addOrReplaceChild("cube_r567", CubeListBuilder.create().texOffs(83, 82).mirror().addBox(-0.5F, -0.275F, -0.6F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.013F)).mirror(false), PartPose.offsetAndRotation(1.5213F, -1.5344F, 3.2873F, -0.0524F, 0.0349F, 0.4363F));

		PartDefinition cube_r568 = bone3.addOrReplaceChild("cube_r568", CubeListBuilder.create().texOffs(43, 65).mirror().addBox(-0.0003F, -0.0682F, -0.5642F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(0.947F, -1.727F, 0.3707F, 0.1309F, 0.0349F, 0.4363F));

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