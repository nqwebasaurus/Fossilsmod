package fossils.fossils.client.blockentity.model.falcarius;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class FalcariusFossilModel extends SkullModelBase {
	private final ModelPart fossil;
	private final ModelPart root;
	private final ModelPart Hips;
	private final ModelPart Bodymiddle;
	private final ModelPart body;
	private final ModelPart body2;
	private final ModelPart body3;
	private final ModelPart Bodyfront;
	private final ModelPart Neckbase;
	private final ModelPart neck;
	private final ModelPart Neckmiddle;
	private final ModelPart neck2;
	private final ModelPart neck3;
	private final ModelPart neck5;
	private final ModelPart neck6;
	private final ModelPart neck4;
	private final ModelPart Neckend;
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
	private final ModelPart Tailmiddlebase;
	private final ModelPart tail;
	private final ModelPart Tailmiddleend;
	private final ModelPart Tailend;
	private final ModelPart Tailend2;
	private final ModelPart Tailend3;
	private final ModelPart Tailend4;
	private final ModelPart Tailend5;
	private final ModelPart Tailend6;
	private final ModelPart Rightthigh;
	private final ModelPart Rightshin;
	private final ModelPart Rightankle;
	private final ModelPart Rightfoot;
	private final ModelPart Rightfoot2;
	private final ModelPart Leftthigh;
	private final ModelPart Leftshin;
	private final ModelPart Leftankle;
	private final ModelPart Leftfoot;
	private final ModelPart Leftfoot2;
	private final ModelPart bone2;
	private final ModelPart bone3;

	public FalcariusFossilModel(ModelPart root) {
		this.fossil = root.getChild("fossil");
		this.root = this.fossil.getChild("root");
		this.Hips = this.root.getChild("Hips");
		this.Bodymiddle = this.Hips.getChild("Bodymiddle");
		this.body = this.Bodymiddle.getChild("body");
		this.body2 = this.body.getChild("body2");
		this.body3 = this.body2.getChild("body3");
		this.Bodyfront = this.body3.getChild("Bodyfront");
		this.Neckbase = this.Bodyfront.getChild("Neckbase");
		this.neck = this.Neckbase.getChild("neck");
		this.Neckmiddle = this.neck.getChild("Neckmiddle");
		this.neck2 = this.Neckmiddle.getChild("neck2");
		this.neck3 = this.neck2.getChild("neck3");
		this.neck5 = this.neck3.getChild("neck5");
		this.neck6 = this.neck5.getChild("neck6");
		this.neck4 = this.neck6.getChild("neck4");
		this.Neckend = this.neck4.getChild("Neckend");
		this.Head = this.Neckend.getChild("Head");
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
		this.Tailmiddlebase = this.Tailbase.getChild("Tailmiddlebase");
		this.tail = this.Tailmiddlebase.getChild("tail");
		this.Tailmiddleend = this.tail.getChild("Tailmiddleend");
		this.Tailend = this.Tailmiddleend.getChild("Tailend");
		this.Tailend2 = this.Tailend.getChild("Tailend2");
		this.Tailend3 = this.Tailend2.getChild("Tailend3");
		this.Tailend4 = this.Tailend3.getChild("Tailend4");
		this.Tailend5 = this.Tailend4.getChild("Tailend5");
		this.Tailend6 = this.Tailend5.getChild("Tailend6");
		this.Rightthigh = this.Hips.getChild("Rightthigh");
		this.Rightshin = this.Rightthigh.getChild("Rightshin");
		this.Rightankle = this.Rightshin.getChild("Rightankle");
		this.Rightfoot = this.Rightankle.getChild("Rightfoot");
		this.Rightfoot2 = this.Rightfoot.getChild("Rightfoot2");
		this.Leftthigh = this.Hips.getChild("Leftthigh");
		this.Leftshin = this.Leftthigh.getChild("Leftshin");
		this.Leftankle = this.Leftshin.getChild("Leftankle");
		this.Leftfoot = this.Leftankle.getChild("Leftfoot");
		this.Leftfoot2 = this.Leftfoot.getChild("Leftfoot2");
		this.bone2 = this.Hips.getChild("bone2");
		this.bone3 = this.Hips.getChild("bone3");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition fossil = partdefinition.addOrReplaceChild("fossil", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition root = fossil.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, -21.1F, 12.0F));

		PartDefinition Hips = root.addOrReplaceChild("Hips", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -9.2359F, -1.066F, -0.3168F, 0.0F, 0.0F));

		PartDefinition cube_r1 = Hips.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(65, 115).addBox(0.0F, -2.215F, -0.051F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8298F, 1.0353F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r2 = Hips.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(62, 115).addBox(0.0F, -2.3F, 0.0F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8555F, -1.0156F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r3 = Hips.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(48, 114).addBox(0.0F, -5.1F, -3.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(61, 28).mirror().addBox(-1.5F, -2.6F, -3.5F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(61, 28).addBox(0.5F, -2.6F, -3.5F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.0F))
				.texOffs(46, 0).addBox(-0.5F, -2.8F, -4.5F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 1.9702F, 0.4353F, -0.0175F, 0.0F, 0.0F));

		PartDefinition Bodymiddle = Hips.addOrReplaceChild("Bodymiddle", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.01F, -0.3678F, -3.6167F, -0.0547F, 0.0F, 0.0F));

		PartDefinition cube_r4 = Bodymiddle.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(99, 38).mirror().addBox(-3.8817F, -0.4515F, -0.5598F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0568F, -1.3079F, -0.147F, -0.2994F, -1.2251F));

		PartDefinition cube_r5 = Bodymiddle.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(97, 121).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0568F, -1.3079F, -0.274F, -0.2237F, -0.7432F));

		PartDefinition cube_r6 = Bodymiddle.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(97, 121).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0568F, -1.3079F, -0.274F, 0.2237F, 0.7432F));

		PartDefinition cube_r7 = Bodymiddle.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(99, 38).addBox(0.8817F, -0.4515F, -0.5598F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0568F, -1.3079F, -0.147F, 0.2994F, 1.2251F));

		PartDefinition cube_r8 = Bodymiddle.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(87, 9).addBox(-0.49F, -2.5F, 2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.1892F, -5.8242F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r9 = Bodymiddle.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(45, 99).addBox(0.01F, -2.5092F, -1.1729F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2961F, -1.2479F, 0.0436F, 0.0F, 0.0F));

		PartDefinition body = Bodymiddle.addOrReplaceChild("body", CubeListBuilder.create().texOffs(60, 98).addBox(0.01F, -2.6793F, -2.0269F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0392F, -3.4242F, -0.0998F, 0.1347F, 0.03F));

		PartDefinition cube_r10 = body.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(76, 5).mirror().addBox(-7.2375F, -1.8712F, -0.5598F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.9837F, -0.0108F, 0.0948F, -1.5016F));

		PartDefinition cube_r11 = body.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(108, 28).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.9837F, 0.0397F, 0.0868F, -0.9583F));

		PartDefinition cube_r12 = body.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(87, 121).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.9837F, 0.069F, 0.0356F, -0.4889F));

		PartDefinition cube_r13 = body.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(97, 58).mirror().addBox(-5.2375F, -1.8712F, -0.5598F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.3838F, -0.0199F, 0.0185F, -1.5426F));

		PartDefinition cube_r14 = body.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(76, 121).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.3838F, -0.0006F, 0.0029F, -0.5307F));

		PartDefinition cube_r15 = body.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(62, 109).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.3838F, -0.0075F, 0.0261F, -1.0015F));

		PartDefinition cube_r16 = body.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(62, 109).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.3838F, -0.0075F, -0.0261F, 1.0015F));

		PartDefinition cube_r17 = body.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(76, 121).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.3838F, -0.0006F, -0.0029F, 0.5307F));

		PartDefinition cube_r18 = body.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(97, 58).addBox(2.2375F, -1.8712F, -0.5598F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.3838F, -0.0199F, -0.0185F, 1.5426F));

		PartDefinition cube_r19 = body.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(0, 0).addBox(-2.49F, -4.552F, 3.5185F, 5.0F, 4.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 14.5724F, -5.7564F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r20 = body.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(42, 19).addBox(-2.49F, -3.0244F, -0.0078F, 5.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 14.5724F, -5.7564F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r21 = body.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(87, 121).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.9837F, 0.069F, -0.0356F, 0.4889F));

		PartDefinition cube_r22 = body.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(108, 28).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.9837F, 0.0397F, -0.0868F, 0.9583F));

		PartDefinition cube_r23 = body.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(76, 5).addBox(2.2375F, -1.8712F, -0.5598F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.9837F, -0.0108F, -0.0948F, 1.5016F));

		PartDefinition cube_r24 = body.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(59, 34).addBox(-0.49F, -2.5F, -3.5F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.15F, -2.4F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r25 = body.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(55, 98).addBox(0.01F, -2.1961F, -1.023F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2F, -4.0F, 0.0175F, 0.0F, 0.0F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.2641F, -5.9944F, 0.1123F, 0.0773F, 0.0962F));

		PartDefinition cube_r26 = body2.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(63, 7).mirror().addBox(-9.2375F, -1.8712F, -0.5598F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.9838F, -0.0186F, 0.2182F, -1.454F));

		PartDefinition cube_r27 = body2.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(109, 62).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.9838F, 0.0979F, 0.1962F, -0.9013F));

		PartDefinition cube_r28 = body2.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(121, 87).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.9838F, 0.1701F, 0.1072F, -0.4329F));

		PartDefinition cube_r29 = body2.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(74, 33).mirror().addBox(-8.2375F, -1.8712F, -0.5598F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.3837F, -0.0457F, 0.1341F, -1.4455F));

		PartDefinition cube_r30 = body2.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(121, 89).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.3837F, 0.0841F, 0.0858F, -0.4279F));

		PartDefinition cube_r31 = body2.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(109, 72).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.3837F, 0.0304F, 0.1384F, -0.8993F));

		PartDefinition cube_r32 = body2.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(109, 72).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.3837F, 0.0304F, -0.1384F, 0.8993F));

		PartDefinition cube_r33 = body2.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(121, 89).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.3837F, 0.0841F, -0.0858F, 0.4279F));

		PartDefinition cube_r34 = body2.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(74, 33).addBox(2.2375F, -1.8712F, -0.5598F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.3837F, -0.0457F, -0.1341F, 1.4455F));

		PartDefinition cube_r35 = body2.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(121, 87).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.9838F, 0.1701F, -0.1072F, 0.4329F));

		PartDefinition cube_r36 = body2.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(109, 62).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.9838F, 0.0979F, -0.1962F, 0.9013F));

		PartDefinition cube_r37 = body2.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(63, 7).addBox(2.2375F, -1.8712F, -0.5598F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.9838F, -0.0186F, -0.2182F, 1.454F));

		PartDefinition cube_r38 = body2.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(21, 44).addBox(-2.5F, -3.0F, 0.0F, 5.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 14.1903F, -5.2421F, -0.0131F, 0.0F, 0.0F));

		PartDefinition cube_r39 = body2.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(51, 59).addBox(-0.49F, -2.5F, -3.5F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.15F, -2.4F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r40 = body2.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(86, 98).addBox(0.01F, -2.2513F, -0.0922F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.328F, -1.9347F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r41 = body2.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(65, 98).addBox(0.01F, -2.7F, -1.5F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.1535F, -3.5038F, 0.0698F, 0.0F, 0.0F));

		PartDefinition body3 = body2.addOrReplaceChild("body3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.175F, -6.0F, 0.1136F, 0.0434F, 0.0049F));

		PartDefinition cube_r42 = body3.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(62, 120).addBox(0.01F, -2.55F, -0.7F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.1483F, -5.3275F, 0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r43 = body3.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(46, 9).mirror().addBox(-11.2375F, -1.8712F, -0.5599F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.504F, -3.3837F, -0.008F, 0.3049F, -1.4513F));

		PartDefinition cube_r44 = body3.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(110, 83).mirror().addBox(-2.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.504F, -3.3837F, 0.154F, 0.2643F, -0.8885F));

		PartDefinition cube_r45 = body3.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(15, 122).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.504F, -3.3837F, 0.2501F, 0.1434F, -0.4229F));

		PartDefinition cube_r46 = body3.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(55, 122).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.604F, -5.3837F, 0.2363F, 0.1527F, -0.3925F));

		PartDefinition cube_r47 = body3.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(59, 50).mirror().addBox(-11.2375F, -1.8712F, -0.5599F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.604F, -5.3837F, -0.0236F, 0.2979F, -1.4235F));

		PartDefinition cube_r48 = body3.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(111, 51).mirror().addBox(-2.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.604F, -5.3837F, 0.1371F, 0.2664F, -0.8606F));

		PartDefinition cube_r49 = body3.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(61, 19).mirror().addBox(-10.2375F, -1.8712F, -0.5599F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.404F, -0.9837F, -0.0345F, 0.2207F, -1.4436F));

		PartDefinition cube_r50 = body3.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(70, 122).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.404F, -0.9837F, 0.1641F, 0.1217F, -0.4196F));

		PartDefinition cube_r51 = body3.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(110, 64).mirror().addBox(-2.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.404F, -0.9837F, 0.0858F, 0.2064F, -0.8898F));

		PartDefinition cube_r52 = body3.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(110, 64).addBox(0.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.404F, -0.9837F, 0.0858F, -0.2064F, 0.8898F));

		PartDefinition cube_r53 = body3.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(70, 122).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.404F, -0.9837F, 0.1641F, -0.1217F, 0.4196F));

		PartDefinition cube_r54 = body3.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(61, 19).addBox(2.2375F, -1.8712F, -0.5599F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.404F, -0.9837F, -0.0345F, -0.2207F, 1.4436F));

		PartDefinition cube_r55 = body3.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(111, 51).addBox(0.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.604F, -5.3837F, 0.1371F, -0.2664F, 0.8606F));

		PartDefinition cube_r56 = body3.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(59, 50).addBox(2.2375F, -1.8712F, -0.5599F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.604F, -5.3837F, -0.0236F, -0.2979F, 1.4235F));

		PartDefinition cube_r57 = body3.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(55, 122).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.604F, -5.3837F, 0.2363F, -0.1527F, 0.3925F));

		PartDefinition cube_r58 = body3.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(15, 122).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.504F, -3.3837F, 0.2501F, -0.1434F, 0.4229F));

		PartDefinition cube_r59 = body3.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(110, 83).addBox(0.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.504F, -3.3837F, 0.154F, -0.2643F, 0.8885F));

		PartDefinition cube_r60 = body3.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(46, 9).addBox(2.2375F, -1.8712F, -0.5599F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.504F, -3.3837F, -0.008F, -0.3049F, 1.4513F));

		PartDefinition cube_r61 = body3.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(40, 44).addBox(-2.5F, -3.0F, 0.0F, 5.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 13.4272F, -4.7305F, -0.2313F, 0.0F, 0.0F));

		PartDefinition cube_r62 = body3.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(61, 11).addBox(-0.49F, -2.5F, -3.5F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.55F, -2.4F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r63 = body3.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(0, 102).addBox(0.01F, -2.2513F, -0.0921F, 0.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.072F, -1.9347F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r64 = body3.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(47, 119).addBox(0.01F, -2.8F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.5535F, -3.5038F, 0.0698F, 0.0F, 0.0F));

		PartDefinition Bodyfront = body3.addOrReplaceChild("Bodyfront", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.5484F, -5.9981F, 0.1329F, 0.0F, 0.0F));

		PartDefinition cube_r65 = Bodyfront.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(30, 80).addBox(0.01F, -2.2818F, -0.0391F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2872F, -1.9452F, 0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r66 = Bodyfront.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(72, 111).addBox(0.01F, -2.2018F, -0.0314F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0872F, -3.9452F, 0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r67 = Bodyfront.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(38, 116).addBox(0.01F, -2.35F, -0.8F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0753F, -5.1698F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r68 = Bodyfront.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(105, 70).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.154F, -1.4838F, 0.0949F, 0.204F, -0.8675F));

		PartDefinition cube_r69 = Bodyfront.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(17, 61).mirror().addBox(-10.2375F, -1.8712F, -0.5598F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.154F, -1.4838F, -0.0254F, 0.2233F, -1.4211F));

		PartDefinition cube_r70 = Bodyfront.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(121, 62).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.154F, -1.4838F, 0.171F, 0.1156F, -0.3984F));

		PartDefinition cube_r71 = Bodyfront.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(67, 9).mirror().addBox(-9.2375F, -1.8712F, -0.5599F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.329F, -3.5088F, 0.0136F, 0.2666F, -1.474F));

		PartDefinition cube_r72 = Bodyfront.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(87, 109).mirror().addBox(-2.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.329F, -3.5088F, 0.1511F, 0.2209F, -0.9179F));

		PartDefinition cube_r73 = Bodyfront.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(121, 93).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.329F, -3.5088F, 0.228F, 0.1059F, -0.4544F));

		PartDefinition cube_r74 = Bodyfront.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(34, 74).mirror().addBox(-8.2375F, -1.8712F, -0.5599F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.354F, -5.4837F, 0.157F, 0.3255F, -1.5241F));

		PartDefinition cube_r75 = Bodyfront.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(40, 110).mirror().addBox(-2.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.354F, -5.4837F, 0.3022F, 0.1991F, -0.9785F));

		PartDefinition cube_r76 = Bodyfront.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(121, 95).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.354F, -5.4837F, 0.3516F, 0.0217F, -0.5386F));

		PartDefinition cube_r77 = Bodyfront.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(95, 72).mirror().addBox(-0.198F, -2.1724F, -0.9141F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.004F)).mirror(false)
				.texOffs(96, 0).addBox(-0.198F, -2.1724F, -0.9141F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.99F, 10.5767F, -8.2347F, -0.6007F, -0.2175F, 0.1468F));

		PartDefinition cube_r78 = Bodyfront.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(74, 31).mirror().addBox(-6.0F, 0.0F, -0.5F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.03F, 9.3841F, -6.9717F, 0.2141F, 1.2544F, 0.2286F));

		PartDefinition cube_r79 = Bodyfront.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(83, 55).mirror().addBox(-3.8F, 0.0F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0644F, 9.4565F, -6.7183F, 0.5199F, 1.087F, 0.753F));

		PartDefinition cube_r80 = Bodyfront.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(97, 60).mirror().addBox(-2.8F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.2821F, 8.8994F, -7.3202F, 0.6075F, 0.8442F, 0.9713F));

		PartDefinition cube_r81 = Bodyfront.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(121, 95).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.354F, -5.4837F, 0.3516F, -0.0217F, 0.5386F));

		PartDefinition cube_r82 = Bodyfront.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(40, 110).addBox(0.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.354F, -5.4837F, 0.3022F, -0.1991F, 0.9785F));

		PartDefinition cube_r83 = Bodyfront.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(34, 74).addBox(2.2375F, -1.8712F, -0.5599F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.354F, -5.4837F, 0.157F, -0.3255F, 1.5241F));

		PartDefinition cube_r84 = Bodyfront.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(121, 93).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.329F, -3.5088F, 0.228F, -0.1059F, 0.4544F));

		PartDefinition cube_r85 = Bodyfront.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(87, 109).addBox(0.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.329F, -3.5088F, 0.1511F, -0.2209F, 0.9179F));

		PartDefinition cube_r86 = Bodyfront.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(67, 9).addBox(2.2375F, -1.8712F, -0.5599F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.329F, -3.5088F, 0.0136F, -0.2666F, 1.474F));

		PartDefinition cube_r87 = Bodyfront.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(121, 62).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.154F, -1.4838F, 0.171F, -0.1156F, 0.3984F));

		PartDefinition cube_r88 = Bodyfront.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(17, 61).addBox(2.2375F, -1.8712F, -0.5598F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.154F, -1.4838F, -0.0254F, -0.2233F, 1.4211F));

		PartDefinition cube_r89 = Bodyfront.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(105, 70).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.154F, -1.4838F, 0.0949F, -0.204F, 0.8675F));

		PartDefinition cube_r90 = Bodyfront.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(55, 52).addBox(-1.99F, -0.2692F, -3.0782F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, 11.0112F, -0.6877F, -0.384F, 0.0F, 0.0F));

		PartDefinition cube_r91 = Bodyfront.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(76, 11).addBox(-1.0F, -2.0217F, -0.9571F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 8.5117F, -10.4108F, -0.7592F, 0.0F, 0.0F));

		PartDefinition cube_r92 = Bodyfront.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(26, 63).addBox(-1.0F, -2.1724F, -0.7652F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 10.5767F, -8.2347F, -0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r93 = Bodyfront.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(95, 72).addBox(-0.802F, -2.1724F, -0.9141F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(1.01F, 10.5767F, -8.2347F, -0.6007F, 0.2175F, -0.1468F));

		PartDefinition cube_r94 = Bodyfront.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(74, 31).addBox(0.0F, 0.0F, -0.5F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.05F, 9.3841F, -6.9717F, 0.2141F, -1.2544F, -0.2286F));

		PartDefinition cube_r95 = Bodyfront.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(97, 60).addBox(-0.2F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3021F, 8.8994F, -7.3202F, 0.6075F, -0.8442F, -0.9713F));

		PartDefinition cube_r96 = Bodyfront.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(83, 55).addBox(-0.2F, 0.0F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0844F, 9.4565F, -6.7183F, 0.5199F, -1.087F, -0.753F));

		PartDefinition cube_r97 = Bodyfront.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(0, 53).addBox(-0.49F, -0.75F, -6.8F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.4128F, -0.1452F, 0.0524F, 0.0F, 0.0F));

		PartDefinition Neckbase = Bodyfront.addOrReplaceChild("Neckbase", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.4918F, -6.917F, 0.1403F, 0.0F, 0.0F));

		PartDefinition cube_r98 = Neckbase.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(35, 116).addBox(0.01F, -2.2F, -0.2F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5209F, -0.636F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r99 = Neckbase.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(84, 118).addBox(0.01F, -3.0987F, 0.4368F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(74, 25).addBox(-0.49F, -1.0987F, -0.5632F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0343F, -3.3609F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r100 = Neckbase.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(80, 109).mirror().addBox(-2.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.1378F, -0.4667F, 0.2482F, 0.1192F, -0.987F));

		PartDefinition cube_r101 = Neckbase.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(79, 70).mirror().addBox(-7.2375F, -1.8712F, -0.5599F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.1378F, -0.4667F, 0.1525F, 0.2296F, -1.5254F));

		PartDefinition cube_r102 = Neckbase.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(121, 91).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.1378F, -0.4667F, 0.2692F, -0.0275F, -0.5383F));

		PartDefinition cube_r103 = Neckbase.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(92, 121).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.4378F, -2.3667F, 0.2251F, 0.1825F, -0.859F));

		PartDefinition cube_r104 = Neckbase.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(80, 7).mirror().addBox(-5.8817F, -0.4515F, -0.5599F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.4378F, -2.3667F, 0.1128F, 0.288F, -1.3318F));

		PartDefinition cube_r105 = Neckbase.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(80, 7).addBox(0.8817F, -0.4515F, -0.5599F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.4378F, -2.3667F, 0.1128F, -0.288F, 1.3318F));

		PartDefinition cube_r106 = Neckbase.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(92, 121).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.4378F, -2.3667F, 0.2251F, -0.1825F, 0.859F));

		PartDefinition cube_r107 = Neckbase.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(121, 91).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.1378F, -0.4667F, 0.2692F, 0.0275F, 0.5383F));

		PartDefinition cube_r108 = Neckbase.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(79, 70).addBox(2.2375F, -1.8712F, -0.5599F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.1378F, -0.4667F, 0.1525F, -0.2296F, 1.5254F));

		PartDefinition cube_r109 = Neckbase.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(80, 109).addBox(0.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.1378F, -0.4667F, 0.2482F, -0.1192F, 0.987F));

		PartDefinition neck = Neckbase.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.6206F, -3.709F, -0.576F, 0.0F, 0.0F));

		PartDefinition cube_r110 = neck.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(76, 116).addBox(0.01F, -2.182F, -1.5524F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, -0.4598F, -2.8812F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r111 = neck.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(115, 115).addBox(0.01F, -2.882F, -1.5524F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, 0.1828F, 0.3121F, 0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r112 = neck.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(21, 80).mirror().addBox(-0.0056F, -0.5394F, -0.0594F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.315F, -0.8967F, -0.2785F, -0.1304F, -0.0115F));

		PartDefinition cube_r113 = neck.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(92, 91).mirror().addBox(0.0068F, -0.2475F, -1.8098F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6789F, 0.4652F, -3.5331F, -0.1075F, -0.0727F, 0.2657F));

		PartDefinition cube_r114 = neck.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(21, 80).addBox(0.0056F, -0.5394F, -0.0594F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.315F, -0.8967F, -0.2785F, 0.1304F, 0.0115F));

		PartDefinition cube_r115 = neck.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(92, 91).addBox(-0.0068F, -0.2475F, -1.8098F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6989F, 0.4652F, -3.5331F, -0.1075F, 0.0727F, -0.2657F));

		PartDefinition cube_r116 = neck.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(36, 59).addBox(-0.49F, -0.682F, -6.2524F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.1828F, 0.3121F, -0.0175F, 0.0F, 0.0F));

		PartDefinition Neckmiddle = neck.addOrReplaceChild("Neckmiddle", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.0049F, -5.6954F, -0.785F, 0.0F, 0.0F));

		PartDefinition cube_r117 = Neckmiddle.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(39, 84).addBox(0.01F, -3.1828F, -3.7025F, 0.0F, 3.0F, 3.0F, new CubeDeformation(-0.003F))
				.texOffs(66, 59).addBox(-0.49F, -0.6828F, -4.4025F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 0.2422F, -0.585F, 0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r118 = Neckmiddle.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(83, 35).mirror().addBox(0.0986F, -0.1788F, -2.0853F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6873F, 0.5575F, -2.2738F, 0.1502F, -0.1166F, 0.2933F));

		PartDefinition cube_r119 = Neckmiddle.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(83, 35).addBox(-0.0986F, -0.1788F, -2.0853F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7073F, 0.5575F, -2.2738F, 0.1502F, 0.1166F, -0.2933F));

		PartDefinition neck2 = Neckmiddle.addOrReplaceChild("neck2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.8498F, -5.0442F, -0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r120 = neck2.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(55, 86).addBox(0.0F, -1.925F, -2.8F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 0.1862F, -2.0163F, 0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r121 = neck2.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(0, 83).mirror().addBox(0.0F, -0.5F, -2.0F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6873F, 1.4374F, -1.9209F, 0.4577F, -0.2029F, 0.28F));

		PartDefinition cube_r122 = neck2.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(0, 83).addBox(0.0F, -0.5F, -2.0F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7073F, 1.4374F, -1.9209F, 0.4577F, 0.2029F, -0.28F));

		PartDefinition cube_r123 = neck2.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(61, 21).addBox(-0.49F, -0.6F, -4.9F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.4451F, 0.0F, 0.0F));

		PartDefinition neck3 = neck2.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 2.0435F, -4.4353F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r124 = neck3.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(82, 81).mirror().addBox(0.6858F, -0.882F, 8.207F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4902F, 5.502F, -11.2509F, 0.3268F, -0.2029F, 0.28F));

		PartDefinition cube_r125 = neck3.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(82, 81).addBox(-0.6858F, -0.882F, 8.207F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5102F, 5.502F, -11.2509F, 0.3268F, 0.2029F, -0.28F));

		PartDefinition cube_r126 = neck3.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(0, 62).addBox(-0.49F, -0.6F, -3.9F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.5193F, -0.9489F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r127 = neck3.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(60, 104).addBox(0.0F, -1.7F, -3.8F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, -0.3122F, -0.3304F, 0.4102F, 0.0F, 0.0F));

		PartDefinition neck5 = neck3.addOrReplaceChild("neck5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 2.2F, -4.5F, 0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r128 = neck5.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(46, 82).mirror().addBox(0.3875F, -0.3F, 3.25F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4902F, 3.302F, -6.7509F, 0.3268F, -0.2029F, 0.28F));

		PartDefinition cube_r129 = neck5.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(46, 82).addBox(-0.3875F, -0.3F, 3.25F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5102F, 3.302F, -6.7509F, 0.3268F, 0.2029F, -0.28F));

		PartDefinition cube_r130 = neck5.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(63, 0).addBox(-0.49F, -0.6F, -3.9F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.5193F, -0.9489F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r131 = neck5.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(23, 70).addBox(0.0F, -1.6F, -2.8F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, -0.3122F, -0.3304F, 0.4102F, 0.0F, 0.0F));

		PartDefinition neck6 = neck5.addOrReplaceChild("neck6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 2.1492F, -4.4776F, 0.2967F, 0.0F, 0.0F));

		PartDefinition cube_r132 = neck6.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(73, 81).mirror().addBox(-0.1125F, -0.3F, -1.15F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4902F, 1.1528F, -2.2733F, 0.3268F, -0.2029F, 0.28F));

		PartDefinition cube_r133 = neck6.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(73, 81).addBox(0.1125F, -0.3F, -1.15F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5102F, 1.1528F, -2.2733F, 0.3268F, 0.2029F, -0.28F));

		PartDefinition cube_r134 = neck6.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(13, 63).addBox(-0.49F, -0.6F, -3.9F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.5193F, -0.9489F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r135 = neck6.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(80, 104).addBox(0.0F, -1.5F, -2.8F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, -0.3122F, -0.3304F, 0.4974F, 0.0F, 0.0F));

		PartDefinition neck4 = neck6.addOrReplaceChild("neck4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.7139F, -4.7744F, 0.5585F, 0.0F, 0.0F));

		PartDefinition cube_r136 = neck4.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(52, 105).addBox(0.0F, -1.2F, -1.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 0.1487F, -0.2678F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r137 = neck4.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(86, 62).addBox(-0.49F, -0.6F, -2.9F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.5193F, 0.2511F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r138 = neck4.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(10, 81).mirror().addBox(-0.1F, -0.4F, -1.0F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(123, 34).mirror().addBox(-0.075F, -0.8F, 0.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6195F, 1.7379F, -1.5236F, 0.2176F, -0.1202F, 0.3082F));

		PartDefinition cube_r139 = neck4.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(123, 34).addBox(0.075F, -0.8F, 0.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(10, 81).addBox(0.1F, -0.4F, -1.0F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6395F, 1.7379F, -1.5236F, 0.2176F, 0.1202F, -0.3082F));

		PartDefinition Neckend = neck4.addOrReplaceChild("Neckend", CubeListBuilder.create(), PartPose.offsetAndRotation(0.01F, 1.5476F, -2.4039F, 0.181F, 0.0F, 0.0F));

		PartDefinition cube_r140 = Neckend.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(75, 109).addBox(0.0F, -0.4F, -1.2F, 0.0F, 1.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, 0.1457F, -3.0165F, 0.8378F, 0.0F, 0.0F));

		PartDefinition cube_r141 = Neckend.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(92, 49).mirror().addBox(-0.199F, -0.1093F, -1.7921F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.8724F, -1.6839F, 0.3934F, -0.1304F, -0.0115F));

		PartDefinition cube_r142 = Neckend.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(92, 49).addBox(0.199F, -0.1093F, -1.7921F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.8724F, -1.6839F, 0.3934F, 0.1304F, 0.0115F));

		PartDefinition cube_r143 = Neckend.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(99, 98).addBox(-0.5F, 0.0013F, -2.0082F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, 0.5025F, -2.8463F, 0.7941F, 0.0F, 0.0F));

		PartDefinition cube_r144 = Neckend.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(86, 72).addBox(-0.5F, -0.5987F, -0.1332F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, 1.0345F, -2.542F, 0.3142F, 0.0F, 0.0F));

		PartDefinition Head = Neckend.addOrReplaceChild("Head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 2.782F, -3.4363F, 1.1202F, 0.0F, 0.0F));

		PartDefinition cube_r145 = Head.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(23, 74).addBox(-1.5F, 0.0039F, -0.4246F, 3.0F, 3.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, -2.1379F, -2.3F, -0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r146 = Head.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(80, 16).addBox(-1.5F, -0.1291F, -0.8322F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -0.9697F, -0.889F, -1.6755F, 0.0F, 0.0F));

		PartDefinition cube_r147 = Head.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(0, 89).addBox(-1.5F, -0.8088F, -0.2347F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, -0.9697F, -0.889F, -0.5411F, 0.0F, 0.0F));

		PartDefinition cube_r148 = Head.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(39, 67).addBox(-1.5F, -1.3877F, -2.7182F, 3.0F, 3.0F, 3.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.0F, -0.2755F, -1.3137F, 0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r149 = Head.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(0, 93).addBox(-1.5F, -1.1377F, -0.4932F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F))
				.texOffs(46, 88).addBox(-1.5F, -0.6377F, -0.4932F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, -0.5936F, -0.2747F, -0.3229F, 0.0F, 0.0F));

		PartDefinition cube_r150 = Head.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(79, 58).addBox(-1.5F, -1.3F, 0.25F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.6377F, -2.6735F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r151 = Head.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(86, 67).addBox(-1.5F, -1.0F, -1.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5753F, -2.8994F, -1.4224F, 0.0F, 0.0F));

		PartDefinition cube_r152 = Head.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(85, 46).addBox(-1.5F, -1.1F, 0.375F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.9421F, -4.124F, -0.5498F, 0.0F, 0.0F));

		PartDefinition cube_r153 = Head.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(73, 77).addBox(-1.5F, -0.5F, -0.725F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.9421F, -4.124F, 0.2793F, 0.0F, 0.0F));

		PartDefinition cube_r154 = Head.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(117, 4).addBox(-0.5F, -0.5F, -0.575F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.6795F, -9.9141F, -1.789F, 0.0F, 0.0F));

		PartDefinition cube_r155 = Head.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(87, 118).addBox(-0.5F, 0.0067F, 0.0354F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.368F, -9.4449F, -0.925F, 0.0F, 0.0F));

		PartDefinition cube_r156 = Head.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(120, 109).addBox(-0.5F, -0.0236F, 0.011F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.425F, -9.4342F, 0.5323F, 0.0F, 0.0F));

		PartDefinition cube_r157 = Head.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(101, 27).addBox(-1.0F, 0.0F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.8007F, -5.3932F, 1.7104F, 0.0F, 0.0F));

		PartDefinition cube_r158 = Head.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(113, 103).addBox(-0.5F, -0.0118F, 2.6094F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F))
				.texOffs(85, 41).addBox(-0.5F, -0.0118F, 0.0094F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0957F, -8.5746F, 0.4887F, 0.0F, 0.0F));

		PartDefinition cube_r159 = Head.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(74, 43).addBox(-1.5F, 0.0F, -0.5F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.003F))
				.texOffs(72, 52).addBox(-1.5F, 0.0F, 0.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.8523F, -4.8778F, 0.1833F, 0.0F, 0.0F));

		PartDefinition cube_r160 = Head.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(89, 31).addBox(-1.5F, 0.2F, -1.0F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -2.4636F, -2.6817F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r161 = Head.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(47, 105).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -2.5931F, -1.8319F, -1.3265F, 0.0F, 0.0F));

		PartDefinition cube_r162 = Head.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(100, 4).addBox(-0.5F, -0.0412F, -0.9673F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F))
				.texOffs(110, 66).addBox(-0.5F, -0.6412F, 0.0327F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F))
				.texOffs(0, 116).addBox(-0.5F, -0.6412F, -0.4673F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.0F, -2.0627F, -1.2708F, 0.2094F, 0.0F, 0.0F));

		PartDefinition Lowerjawbase = Head.addOrReplaceChild("Lowerjawbase", CubeListBuilder.create().texOffs(71, 119).addBox(0.6F, -0.2525F, -3.7832F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(71, 119).mirror().addBox(-1.6F, -0.2525F, -3.7832F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.7051F, -0.0247F, 0.637F, 0.0F, 0.0F));

		PartDefinition cube_r163 = Lowerjawbase.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(100, 76).mirror().addBox(-0.5F, -0.8263F, -1.7463F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.199F)).mirror(false)
				.texOffs(100, 76).addBox(1.7F, -0.8263F, -1.7463F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.199F)), PartPose.offsetAndRotation(-1.1F, 0.8546F, -0.2829F, 0.3229F, 0.0F, 0.0F));

		PartDefinition cube_r164 = Lowerjawbase.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(96, 9).mirror().addBox(-0.6319F, 0.2218F, 2.2107F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.7789F, -2.6478F, 0.4219F, -0.1604F, 0.0161F));

		PartDefinition cube_r165 = Lowerjawbase.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(101, 23).mirror().addBox(-0.6319F, -0.3327F, 0.9481F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.7789F, -2.6478F, 0.2037F, -0.1604F, 0.0161F));

		PartDefinition cube_r166 = Lowerjawbase.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(91, 100).mirror().addBox(-0.3146F, -0.7301F, -0.3529F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.7789F, -2.6478F, -0.094F, -0.4164F, -0.0412F));

		PartDefinition cube_r167 = Lowerjawbase.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(119, 50).mirror().addBox(-0.5F, -0.8309F, -0.7344F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.209F)).mirror(false)
				.texOffs(119, 50).addBox(1.7F, -0.8309F, -0.7344F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.209F)), PartPose.offsetAndRotation(-1.1F, 1.2157F, -2.932F, -1.7322F, 0.0F, 0.0F));

		PartDefinition cube_r168 = Lowerjawbase.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(118, 19).mirror().addBox(-0.5F, -0.575F, -0.525F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false)
				.texOffs(118, 19).addBox(1.7F, -0.575F, -0.525F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(-1.1F, 0.9407F, -3.2188F, -1.7235F, 0.0F, 0.0F));

		PartDefinition cube_r169 = Lowerjawbase.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(20, 112).mirror().addBox(-0.5F, -1.0F, -0.425F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false)
				.texOffs(20, 112).addBox(1.7F, -1.0F, -0.425F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(-1.1F, 0.8203F, -4.1924F, -1.5664F, 0.0F, 0.0F));

		PartDefinition cube_r170 = Lowerjawbase.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(107, 4).mirror().addBox(-0.2005F, -0.1827F, -0.5206F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false)
				.texOffs(106, 95).mirror().addBox(-0.2005F, 1.4131F, -0.5142F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.205F)).mirror(false), PartPose.offsetAndRotation(-1.4225F, 0.8851F, -4.97F, -1.6057F, -0.1745F, 0.0F));

		PartDefinition cube_r171 = Lowerjawbase.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(113, 8).mirror().addBox(-0.2005F, 2.5235F, -0.916F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false), PartPose.offsetAndRotation(-1.4225F, 0.8851F, -4.97F, -1.4835F, -0.1745F, 0.0F));

		PartDefinition cube_r172 = Lowerjawbase.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(106, 58).mirror().addBox(-0.2005F, -0.3171F, -0.9446F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.205F)).mirror(false), PartPose.offsetAndRotation(-1.4225F, 0.8851F, -4.97F, -1.3875F, -0.1745F, 0.0F));

		PartDefinition cube_r173 = Lowerjawbase.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(103, 0).mirror().addBox(-0.5F, -0.2F, -1.375F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(103, 0).addBox(1.7F, -0.2F, -1.375F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.1F, 1.5471F, -3.5056F, -1.741F, 0.0F, 0.0F));

		PartDefinition cube_r174 = Lowerjawbase.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(80, 115).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false)
				.texOffs(80, 115).addBox(1.7F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(-1.1F, 1.3251F, -1.7513F, -1.4923F, 0.0F, 0.0F));

		PartDefinition cube_r175 = Lowerjawbase.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(108, 12).mirror().addBox(-0.5F, 1.0446F, -0.2244F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(108, 12).addBox(1.7F, 1.0446F, -0.2244F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.1F, 0.049F, 0.1655F, -1.4661F, 0.0F, 0.0F));

		PartDefinition cube_r176 = Lowerjawbase.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(35, 108).mirror().addBox(-0.5F, -1.6447F, -0.7567F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false)
				.texOffs(35, 108).addBox(1.7F, -1.6447F, -0.7567F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(-1.1F, 0.049F, 0.1655F, 1.5621F, 0.0F, 0.0F));

		PartDefinition cube_r177 = Lowerjawbase.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(85, 115).mirror().addBox(-0.5F, -0.2246F, -0.8546F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false)
				.texOffs(85, 115).addBox(1.7F, -0.2246F, -0.8546F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(-1.1F, 0.049F, 0.1655F, 0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r178 = Lowerjawbase.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(90, 115).mirror().addBox(-0.5F, -0.2402F, -0.3439F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false)
				.texOffs(90, 115).addBox(1.7F, -0.2402F, -0.3439F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(-1.1F, 0.049F, 0.1655F, 0.5149F, 0.0F, 0.0F));

		PartDefinition cube_r179 = Lowerjawbase.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(65, 120).mirror().addBox(-0.5F, -0.525F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false)
				.texOffs(65, 120).addBox(1.7F, -0.525F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(-1.1F, 0.2403F, -2.7099F, 0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r180 = Lowerjawbase.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(93, 5).mirror().addBox(-0.5F, 0.0F, -1.825F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.197F)).mirror(false)
				.texOffs(93, 5).addBox(1.7F, 0.0F, -1.825F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(-1.1F, -0.2525F, -3.5582F, 0.0393F, 0.0F, 0.0F));

		PartDefinition cube_r181 = Lowerjawbase.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(26, 95).mirror().addBox(-0.2005F, -1.2333F, -2.1494F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-1.4225F, 0.8851F, -4.97F, 0.1658F, -0.1745F, 0.0F));

		PartDefinition cube_r182 = Lowerjawbase.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(96, 86).mirror().addBox(-0.2005F, -1.0687F, -3.5084F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-1.4225F, 0.8851F, -4.97F, 0.096F, -0.1745F, 0.0F));

		PartDefinition cube_r183 = Lowerjawbase.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(118, 22).mirror().addBox(-0.1187F, -0.5809F, -5.3767F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.4225F, 0.8851F, -4.97F, -0.1134F, -0.1745F, 0.0F));

		PartDefinition cube_r184 = Lowerjawbase.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(95, 115).mirror().addBox(-0.1931F, -0.8927F, -3.8124F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.4225F, 0.8851F, -4.97F, 0.0436F, -0.1745F, 0.0F));

		PartDefinition cube_r185 = Lowerjawbase.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(118, 67).mirror().addBox(-0.1931F, -0.6795F, -4.4241F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.194F)).mirror(false), PartPose.offsetAndRotation(-1.4225F, 0.8851F, -4.97F, -0.0087F, -0.1745F, 0.0F));

		PartDefinition cube_r186 = Lowerjawbase.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(113, 14).mirror().addBox(-0.1931F, 3.4913F, -3.5994F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.4225F, 0.8851F, -4.97F, -0.9948F, -0.1745F, 0.0F));

		PartDefinition cube_r187 = Lowerjawbase.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(113, 11).mirror().addBox(-0.1931F, 0.6879F, -5.1028F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-1.4225F, 0.8851F, -4.97F, -0.2967F, -0.1745F, 0.0F));

		PartDefinition cube_r188 = Lowerjawbase.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(119, 47).mirror().addBox(-0.1931F, 3.6602F, 0.1135F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.4225F, 0.8851F, -4.97F, -1.7366F, -0.1745F, 0.0F));

		PartDefinition cube_r189 = Lowerjawbase.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(79, 118).mirror().addBox(-0.1931F, -0.2945F, 3.1658F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false)
				.texOffs(79, 118).mirror().addBox(-0.1931F, -0.2945F, 2.5658F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-1.4225F, 0.8851F, -4.97F, -3.098F, -0.1745F, 0.0F));

		PartDefinition cube_r190 = Lowerjawbase.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(113, 0).mirror().addBox(-0.1952F, -3.6014F, -0.2066F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.194F)).mirror(false), PartPose.offsetAndRotation(-1.4225F, 0.8851F, -4.97F, 1.645F, -0.1745F, 0.0F));

		PartDefinition cube_r191 = Lowerjawbase.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(119, 53).mirror().addBox(-0.5F, -0.425F, -0.575F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.304F)).mirror(false)
				.texOffs(119, 53).addBox(1.95F, -0.425F, -0.575F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.304F)), PartPose.offsetAndRotation(-1.225F, 0.7741F, -2.5559F, -2.9496F, 0.0F, 0.0F));

		PartDefinition cube_r192 = Lowerjawbase.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(120, 77).mirror().addBox(-0.5F, -0.55F, -0.425F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.297F)).mirror(false)
				.texOffs(120, 77).addBox(1.95F, -0.55F, -0.425F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.297F)), PartPose.offsetAndRotation(-1.225F, 0.6916F, -2.7401F, -2.8187F, 0.0F, 0.0F));

		PartDefinition cube_r193 = Lowerjawbase.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(119, 56).mirror().addBox(-0.5F, -0.45F, -0.525F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.306F)).mirror(false)
				.texOffs(119, 56).addBox(1.95F, -0.45F, -0.525F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.306F)), PartPose.offsetAndRotation(-1.225F, 0.6076F, -2.8612F, 1.3177F, 0.0F, 0.0F));

		PartDefinition cube_r194 = Lowerjawbase.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(120, 25).mirror().addBox(-0.5F, -0.3F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.304F)).mirror(false)
				.texOffs(120, 25).addBox(1.95F, -0.3F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.304F)), PartPose.offsetAndRotation(-1.225F, 0.4006F, -2.9626F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r195 = Lowerjawbase.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(23, 120).mirror().addBox(-0.5F, -0.3F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(23, 120).addBox(1.95F, -0.3F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-1.225F, 0.3866F, -3.3623F, -1.2915F, 0.0F, 0.0F));

		PartDefinition cube_r196 = Lowerjawbase.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(113, 37).mirror().addBox(-0.5F, -0.7F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false)
				.texOffs(113, 37).addBox(1.95F, -0.7F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(-1.225F, 0.8814F, -3.6366F, -1.9548F, 0.0F, 0.0F));

		PartDefinition cube_r197 = Lowerjawbase.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(57, 119).mirror().addBox(-0.5F, -0.3F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.306F)).mirror(false)
				.texOffs(57, 119).addBox(1.95F, -0.3F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.306F)), PartPose.offsetAndRotation(-1.225F, 1.0312F, -3.2657F, -3.0892F, 0.0F, 0.0F));

		PartDefinition cube_r198 = Lowerjawbase.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(102, 118).mirror().addBox(-0.5F, -0.475F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false)
				.texOffs(118, 118).mirror().addBox(-0.5F, -0.475F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(118, 118).addBox(1.7F, -0.475F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(102, 118).addBox(1.7F, -0.475F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(-1.1F, 0.0928F, -2.1734F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r199 = Lowerjawbase.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(100, 115).mirror().addBox(-0.5F, -0.3393F, -0.6773F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false)
				.texOffs(100, 115).addBox(1.7F, -0.3393F, -0.6773F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(-1.1F, 0.087F, -0.8186F, -0.3971F, 0.0F, 0.0F));

		PartDefinition cube_r200 = Lowerjawbase.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(118, 97).mirror().addBox(-0.1931F, 0.9655F, -4.7485F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false)
				.texOffs(118, 100).mirror().addBox(-0.1931F, 0.9655F, -5.3484F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.194F)).mirror(false), PartPose.offsetAndRotation(-1.4225F, 0.8851F, -4.97F, -0.4014F, -0.1745F, 0.0F));

		PartDefinition cube_r201 = Lowerjawbase.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(115, 109).mirror().addBox(-0.2005F, -0.8049F, 0.1076F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-1.4225F, 0.8851F, -4.97F, 1.4748F, -0.1745F, 0.0F));

		PartDefinition cube_r202 = Lowerjawbase.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(110, 115).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false)
				.texOffs(110, 115).addBox(1.7F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(-1.1F, -0.226F, -1.2049F, -1.6624F, 0.0F, 0.0F));

		PartDefinition cube_r203 = Lowerjawbase.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(118, 41).mirror().addBox(-0.1187F, 0.2993F, -4.7653F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-1.4225F, 0.8851F, -4.97F, -0.3054F, -0.1745F, 0.0F));

		PartDefinition cube_r204 = Lowerjawbase.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(55, 104).mirror().addBox(-0.1187F, 1.2796F, -1.3374F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(117, 81).mirror().addBox(-0.1187F, 0.6796F, -1.3374F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.4225F, 0.8851F, -4.97F, -1.4748F, -0.1745F, 0.0F));

		PartDefinition cube_r205 = Lowerjawbase.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(113, 0).addBox(-0.8048F, -3.6014F, -0.2066F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.194F)), PartPose.offsetAndRotation(1.4225F, 0.8851F, -4.97F, 1.645F, 0.1745F, 0.0F));

		PartDefinition cube_r206 = Lowerjawbase.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(79, 118).addBox(-0.8069F, -0.2945F, 2.5658F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.197F))
				.texOffs(79, 118).addBox(-0.8069F, -0.2945F, 3.1658F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(1.4225F, 0.8851F, -4.97F, -3.098F, 0.1745F, 0.0F));

		PartDefinition cube_r207 = Lowerjawbase.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(119, 47).addBox(-0.8069F, 3.6602F, 0.1135F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.4225F, 0.8851F, -4.97F, -1.7366F, 0.1745F, 0.0F));

		PartDefinition cube_r208 = Lowerjawbase.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(113, 11).addBox(-0.8069F, 0.6879F, -5.1028F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(1.4225F, 0.8851F, -4.97F, -0.2967F, 0.1745F, 0.0F));

		PartDefinition cube_r209 = Lowerjawbase.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(113, 14).addBox(-0.8069F, 3.4913F, -3.5994F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.4225F, 0.8851F, -4.97F, -0.9948F, 0.1745F, 0.0F));

		PartDefinition cube_r210 = Lowerjawbase.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(118, 100).addBox(-0.8069F, 0.9655F, -5.3484F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.194F))
				.texOffs(118, 97).addBox(-0.8069F, 0.9655F, -4.7485F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(1.4225F, 0.8851F, -4.97F, -0.4014F, 0.1745F, 0.0F));

		PartDefinition cube_r211 = Lowerjawbase.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(118, 67).addBox(-0.8069F, -0.6795F, -4.4241F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.194F)), PartPose.offsetAndRotation(1.4225F, 0.8851F, -4.97F, -0.0087F, 0.1745F, 0.0F));

		PartDefinition cube_r212 = Lowerjawbase.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(95, 115).addBox(-0.8069F, -0.8927F, -3.8124F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.4225F, 0.8851F, -4.97F, 0.0436F, 0.1745F, 0.0F));

		PartDefinition cube_r213 = Lowerjawbase.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(117, 81).addBox(-0.8813F, 0.6796F, -1.3374F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(55, 104).addBox(-0.8813F, 1.2796F, -1.3374F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.4225F, 0.8851F, -4.97F, -1.4748F, 0.1745F, 0.0F));

		PartDefinition cube_r214 = Lowerjawbase.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(118, 41).addBox(-0.8813F, 0.2993F, -4.7653F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(1.4225F, 0.8851F, -4.97F, -0.3054F, 0.1745F, 0.0F));

		PartDefinition cube_r215 = Lowerjawbase.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(118, 22).addBox(-0.8813F, -0.5809F, -5.3767F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.4225F, 0.8851F, -4.97F, -0.1134F, 0.1745F, 0.0F));

		PartDefinition cube_r216 = Lowerjawbase.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(96, 86).addBox(-0.7995F, -1.0687F, -3.5084F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(1.4225F, 0.8851F, -4.97F, 0.096F, 0.1745F, 0.0F));

		PartDefinition cube_r217 = Lowerjawbase.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(115, 109).addBox(-0.7995F, -0.8049F, 0.1076F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(1.4225F, 0.8851F, -4.97F, 1.4748F, 0.1745F, 0.0F));

		PartDefinition cube_r218 = Lowerjawbase.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(26, 95).addBox(-0.7995F, -1.2333F, -2.1494F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(1.4225F, 0.8851F, -4.97F, 0.1658F, 0.1745F, 0.0F));

		PartDefinition cube_r219 = Lowerjawbase.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(106, 58).addBox(-0.7995F, -0.3171F, -0.9446F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.205F)), PartPose.offsetAndRotation(1.4225F, 0.8851F, -4.97F, -1.3875F, 0.1745F, 0.0F));

		PartDefinition cube_r220 = Lowerjawbase.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(113, 8).addBox(-0.7995F, 2.5235F, -0.916F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(1.4225F, 0.8851F, -4.97F, -1.4835F, 0.1745F, 0.0F));

		PartDefinition cube_r221 = Lowerjawbase.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(106, 95).addBox(-0.7995F, 1.4131F, -0.5142F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.205F))
				.texOffs(107, 4).addBox(-0.7995F, -0.1827F, -0.5206F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(1.4225F, 0.8851F, -4.97F, -1.6057F, 0.1745F, 0.0F));

		PartDefinition cube_r222 = Lowerjawbase.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(91, 100).addBox(-0.6854F, -0.7301F, -0.3529F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.0F, 1.7789F, -2.6478F, -0.094F, 0.4164F, 0.0412F));

		PartDefinition cube_r223 = Lowerjawbase.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(101, 23).addBox(-0.3681F, -0.3327F, 0.9481F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.0F, 1.7789F, -2.6478F, 0.2037F, 0.1604F, -0.0161F));

		PartDefinition cube_r224 = Lowerjawbase.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(96, 9).addBox(-0.3681F, 0.2218F, 2.2107F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.0F, 1.7789F, -2.6478F, 0.4219F, 0.1604F, -0.0161F));

		PartDefinition leftFace = Head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offset(-0.3F, -0.4936F, -2.4747F));

		PartDefinition cube_r225 = leftFace.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(10, 112).addBox(-0.9003F, -4.9285F, 1.4531F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(1.8F, 1.0358F, -2.1113F, 2.0508F, 0.1833F, 0.0F));

		PartDefinition cube_r226 = leftFace.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(30, 113).addBox(-0.9003F, -4.2148F, -4.5415F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(1.8F, 1.0358F, -2.1113F, 0.8901F, 0.1833F, 0.0F));

		PartDefinition cube_r227 = leftFace.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(57, 113).addBox(-0.9003F, -1.3794F, -6.0405F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(1.8F, 1.0358F, -2.1113F, 0.3665F, 0.1833F, 0.0F));

		PartDefinition cube_r228 = leftFace.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(113, 85).addBox(-0.9003F, -5.3223F, -0.9981F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(1.8F, 1.0358F, -2.1113F, 1.6755F, 0.1833F, 0.0F));

		PartDefinition cube_r229 = leftFace.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(114, 53).addBox(-0.9003F, -0.3825F, -4.3929F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(1.8F, 1.0358F, -2.1113F, 0.192F, 0.1833F, 0.0F));

		PartDefinition cube_r230 = leftFace.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(112, 74).addBox(-0.9003F, -0.9278F, -3.5443F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(1.8F, 1.0358F, -2.1113F, 0.0611F, 0.1833F, 0.0F));

		PartDefinition cube_r231 = leftFace.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(105, 115).addBox(-0.9003F, -2.4989F, -3.7207F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(1.8F, 1.0358F, -2.1113F, 0.5061F, 0.1833F, 0.0F));

		PartDefinition cube_r232 = leftFace.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(55, 93).addBox(-0.2F, -1.8F, -0.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(1.2536F, -1.6036F, 0.5173F, 2.9496F, 0.2724F, 1.0146F));

		PartDefinition cube_r233 = leftFace.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(91, 81).addBox(-0.5F, -1.8F, -0.2F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.5445F, -1.4697F, 0.7955F, -2.4694F, 0.018F, 0.1217F));

		PartDefinition cube_r234 = leftFace.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(38, 91).addBox(-0.5F, -0.6891F, -1.586F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(1.4419F, -0.8783F, -0.8762F, 2.8102F, 0.018F, 0.1217F));

		PartDefinition cube_r235 = leftFace.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(94, 45).addBox(-0.2F, -0.5F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(1.2708F, -1.9699F, -1.0062F, 1.6968F, -0.1467F, 1.0707F));

		PartDefinition cube_r236 = leftFace.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(93, 77).addBox(-0.5F, -0.4299F, -0.731F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(1.4419F, -0.8783F, -0.8762F, 1.763F, 0.018F, 0.1217F));

		PartDefinition cube_r237 = leftFace.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(91, 14).addBox(-0.2F, -0.2F, -1.6F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(1.2422F, -1.8044F, -1.4674F, 0.3783F, -0.4577F, 0.9871F));

		PartDefinition cube_r238 = leftFace.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(90, 57).addBox(-0.5F, -1.2756F, -1.6033F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(1.4419F, -0.8783F, -0.8762F, 0.5849F, 0.018F, 0.1217F));

		PartDefinition cube_r239 = leftFace.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(30, 100).addBox(-1.8003F, -0.4983F, -2.5633F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.103F))
				.texOffs(85, 104).addBox(-0.9003F, 0.7017F, -2.4633F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(1.8F, 1.0358F, -2.1113F, -1.0908F, 0.1833F, 0.0F));

		PartDefinition cube_r240 = leftFace.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(120, 112).addBox(-0.6805F, 2.0528F, 0.3892F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.8F, 1.0358F, -2.1113F, -1.8675F, 0.1833F, 0.0F));

		PartDefinition cube_r241 = leftFace.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(121, 28).addBox(-0.6805F, 2.2556F, -1.2071F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(1.8F, 1.0358F, -2.1113F, -1.1257F, 0.1833F, 0.0F));

		PartDefinition cube_r242 = leftFace.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(121, 59).addBox(-0.6805F, 0.7371F, -3.472F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.8F, 1.0358F, -2.1113F, -0.2094F, 0.1833F, 0.0F));

		PartDefinition cube_r243 = leftFace.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(33, 121).addBox(-0.6805F, -2.8651F, -3.1672F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.8F, 1.0358F, -2.1113F, 0.8378F, 0.1833F, 0.0F));

		PartDefinition cube_r244 = leftFace.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(50, 121).addBox(-0.6805F, -3.5303F, 0.4709F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F))
				.texOffs(38, 121).addBox(-0.6805F, -3.2303F, 0.4709F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.8F, 1.0358F, -2.1113F, 1.9286F, 0.1833F, 0.0F));

		PartDefinition cube_r245 = leftFace.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(113, 20).addBox(-0.6802F, 0.1713F, 0.4787F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(119, 44).addBox(-0.6802F, 0.1713F, 0.2787F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.8F, 1.0358F, -2.1113F, -2.9583F, 0.1833F, 0.0F));

		PartDefinition cube_r246 = leftFace.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(115, 78).addBox(-0.6802F, 0.2944F, -0.575F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(1.8F, 1.0358F, -2.1113F, -1.4312F, 0.1833F, 0.0F));

		PartDefinition cube_r247 = leftFace.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(118, 16).addBox(-0.6802F, -0.1503F, -1.7154F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(1.8F, 1.0358F, -2.1113F, -0.2531F, 0.1833F, 0.0F));

		PartDefinition cube_r248 = leftFace.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(5, 119).addBox(-0.6802F, -1.9515F, -1.3802F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(0, 119).addBox(-0.6802F, -1.9515F, -0.7802F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.8F, 1.0358F, -2.1113F, 0.925F, 0.1833F, 0.0F));

		PartDefinition cube_r249 = leftFace.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(118, 115).addBox(-0.6802F, -0.9912F, 0.7627F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(1.8F, 1.0358F, -2.1113F, 2.0159F, 0.1833F, 0.0F));

		PartDefinition cube_r250 = leftFace.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(107, 118).addBox(-0.6822F, -3.8956F, 2.1029F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(118, 103).addBox(-0.6822F, -4.2957F, 2.1029F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(1.8F, 1.0358F, -2.1113F, 2.2427F, 0.1833F, 0.0F));

		PartDefinition cube_r251 = leftFace.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(113, 40).addBox(-0.6822F, -0.1715F, 4.4986F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(1.8F, 1.0358F, -2.1113F, -2.9758F, 0.1833F, 0.0F));

		PartDefinition cube_r252 = leftFace.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(30, 116).addBox(-0.6822F, 2.4677F, 3.4181F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.8F, 1.0358F, -2.1113F, -2.4347F, 0.1833F, 0.0F));

		PartDefinition cube_r253 = leftFace.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(118, 38).addBox(-0.6822F, 3.3175F, -2.0332F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F))
				.texOffs(15, 119).addBox(-0.6822F, 3.7175F, -2.0332F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(1.8F, 1.0358F, -2.1113F, -1.213F, 0.1833F, 0.0F));

		PartDefinition cube_r254 = leftFace.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(66, 66).addBox(-0.8347F, 0.1737F, -6.0595F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.8F, 1.0358F, -2.1113F, 0.1575F, 0.1743F, 0.0028F));

		PartDefinition cube_r255 = leftFace.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(25, 114).addBox(-0.9003F, -2.1434F, -1.244F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(85, 25).addBox(-0.9003F, -1.1434F, -3.244F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8F, 1.0358F, -2.1113F, 0.1396F, 0.1833F, 0.0F));

		PartDefinition cube_r256 = leftFace.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(75, 100).addBox(-0.5F, -0.85F, -1.85F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.48F, -1.8469F, -1.1896F, 2.1555F, 0.0F, 0.0F));

		PartDefinition cube_r257 = leftFace.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(97, 118).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(1.48F, -1.7676F, -0.4941F, 3.0281F, 0.0F, 0.0F));

		PartDefinition cube_r258 = leftFace.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(87, 20).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.48F, -1.5688F, 0.177F, -1.8588F, 0.0F, 0.0F));

		PartDefinition cube_r259 = leftFace.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(110, 107).addBox(-0.5F, -0.15F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(1.48F, -1.0025F, 0.5885F, -0.9425F, 0.0F, 0.0F));

		PartDefinition cube_r260 = leftFace.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(92, 118).addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.48F, -0.3154F, 0.7221F, 0.192F, 0.0F, 0.0F));

		PartDefinition cube_r261 = leftFace.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(110, 79).addBox(-0.5F, -1.85F, -0.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(1.48F, 0.3558F, 0.5233F, 1.2828F, 0.0F, 0.0F));

		PartDefinition cube_r262 = leftFace.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(101, 40).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.48F, 0.9823F, 0.2109F, 2.6791F, 0.0F, 0.0F));

		PartDefinition cube_r263 = leftFace.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(10, 119).addBox(-0.5F, -0.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(1.48F, 1.3686F, -0.3728F, -2.5569F, 0.0F, 0.0F));

		PartDefinition cube_r264 = leftFace.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(75, 113).addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(1.48F, 1.5907F, -1.0366F, -1.2479F, 0.0F, 0.0F));

		PartDefinition cube_r265 = leftFace.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(113, 17).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.147F)), PartPose.offsetAndRotation(1.48F, 1.5115F, -1.7321F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r266 = leftFace.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(95, 62).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.48F, 0.9278F, -2.1185F, 0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r267 = leftFace.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(15, 112).addBox(-0.5F, -0.15F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(1.48F, 0.2986F, -2.4253F, 2.0246F, 0.0F, 0.0F));

		PartDefinition cube_r268 = leftFace.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(98, 81).addBox(-0.5F, -0.85F, -1.85F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.48F, -0.3885F, -2.5589F, -2.9496F, 0.0F, 0.0F));

		PartDefinition cube_r269 = leftFace.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(107, 75).addBox(-0.5F, -1.85F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(1.48F, -0.3885F, -2.5589F, -1.5533F, 0.0F, 0.0F));

		PartDefinition cube_r270 = leftFace.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(113, 23).addBox(-0.5F, 0.25F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(113, 34).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.48F, -1.5533F, -1.5742F, -1.1345F, 0.0F, 0.0F));

		PartDefinition cube_r271 = leftFace.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(94, 25).addBox(-0.1875F, -1.4F, -0.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.3F))
				.texOffs(92, 35).addBox(-0.5125F, -1.4F, -0.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3575F, -0.4349F, -1.3895F, -1.405F, 0.0F, 0.0F));

		PartDefinition cube_r272 = leftFace.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(116, 29).addBox(-0.5F, -1.3904F, -0.8558F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(1.47F, 0.3112F, 1.5662F, -0.3403F, 0.0F, 0.0F));

		PartDefinition cube_r273 = leftFace.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(117, 74).addBox(-0.5F, -0.15F, 0.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.145F))
				.texOffs(25, 117).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(1.47F, 0.589F, 2.0607F, -1.946F, 0.0F, 0.0F));

		PartDefinition cube_r274 = leftFace.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(98, 30).addBox(-0.5F, -0.6396F, -1.5636F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(1.47F, 0.3112F, 1.5662F, -1.5533F, 0.0F, 0.0F));

		PartDefinition cube_r275 = leftFace.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(20, 116).addBox(-0.5F, -0.7266F, -0.8271F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.47F, 0.3112F, 1.5662F, -0.288F, 0.0F, 0.0F));

		PartDefinition cube_r276 = leftFace.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(15, 116).addBox(-0.5F, -0.0742F, -0.834F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(1.47F, 0.3112F, 1.5662F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r277 = leftFace.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(10, 116).addBox(-0.5F, 0.0752F, 0.313F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(1.47F, 0.3112F, 1.5662F, -1.405F, 0.0F, 0.0F));

		PartDefinition cube_r278 = leftFace.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(105, 111).addBox(-0.5F, -1.8F, -0.225F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(1.5F, 2.3901F, 2.4827F, 1.3526F, 0.0F, 0.0F));

		PartDefinition cube_r279 = leftFace.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(100, 111).addBox(-0.5F, -1.0F, -0.475F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.209F)), PartPose.offsetAndRotation(1.5F, 1.5979F, 2.1861F, 0.4712F, 0.0F, 0.0F));

		PartDefinition cube_r280 = leftFace.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(97, 54).addBox(-0.775F, -0.5F, -1.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.5F, -1.8543F, 2.0548F, -1.2137F, 0.4274F, -0.838F));

		PartDefinition cube_r281 = leftFace.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(116, 94).addBox(-0.8F, -1.0181F, -1.1279F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.8F, -0.7771F, 2.6696F, -0.5411F, 0.0F, 0.0F));

		PartDefinition cube_r282 = leftFace.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(116, 91).addBox(-0.8F, -1.08F, -0.7515F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.8F, -0.7771F, 2.6696F, -0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r283 = leftFace.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(116, 88).addBox(-0.8F, -0.8078F, -0.1921F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F))
				.texOffs(103, 72).addBox(-0.8F, -1.2078F, -0.1921F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(1.8F, -0.7771F, 2.6696F, 1.0734F, 0.0F, 0.0F));

		PartDefinition cube_r284 = leftFace.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(121, 70).addBox(-0.575F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(1.3827F, 1.4745F, -2.2741F, -0.6456F, -0.0156F, 0.0315F));

		PartDefinition cube_r285 = leftFace.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(102, 62).addBox(-1.5F, -0.575F, 0.05F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(5, 116).addBox(-0.5F, -0.175F, 0.05F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.5F, -0.42F, 2.7195F, 0.8988F, 0.0F, 0.0F));

		PartDefinition rightFace = Head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offset(0.3F, -0.4936F, -2.4747F));

		PartDefinition cube_r286 = rightFace.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(10, 112).mirror().addBox(-0.0997F, -4.9285F, 1.4531F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-1.8F, 1.0358F, -2.1113F, 2.0508F, -0.1833F, 0.0F));

		PartDefinition cube_r287 = rightFace.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(30, 113).mirror().addBox(-0.0997F, -4.2148F, -4.5415F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-1.8F, 1.0358F, -2.1113F, 0.8901F, -0.1833F, 0.0F));

		PartDefinition cube_r288 = rightFace.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(57, 113).mirror().addBox(-0.0997F, -1.3794F, -6.0405F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-1.8F, 1.0358F, -2.1113F, 0.3665F, -0.1833F, 0.0F));

		PartDefinition cube_r289 = rightFace.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(113, 85).mirror().addBox(-0.0997F, -5.3223F, -0.9981F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-1.8F, 1.0358F, -2.1113F, 1.6755F, -0.1833F, 0.0F));

		PartDefinition cube_r290 = rightFace.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(114, 53).mirror().addBox(-0.0997F, -0.3825F, -4.3929F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-1.8F, 1.0358F, -2.1113F, 0.192F, -0.1833F, 0.0F));

		PartDefinition cube_r291 = rightFace.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(112, 74).mirror().addBox(-0.0997F, -0.9278F, -3.5443F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-1.8F, 1.0358F, -2.1113F, 0.0611F, -0.1833F, 0.0F));

		PartDefinition cube_r292 = rightFace.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(105, 115).mirror().addBox(-0.0997F, -2.4989F, -3.7207F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-1.8F, 1.0358F, -2.1113F, 0.5061F, -0.1833F, 0.0F));

		PartDefinition cube_r293 = rightFace.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(55, 93).mirror().addBox(-0.8F, -1.8F, -0.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-1.2536F, -1.6036F, 0.5173F, 2.9496F, -0.2724F, -1.0146F));

		PartDefinition cube_r294 = rightFace.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(91, 81).mirror().addBox(-0.5F, -1.8F, -0.2F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.5445F, -1.4697F, 0.7955F, -2.4694F, -0.018F, -0.1217F));

		PartDefinition cube_r295 = rightFace.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(38, 91).mirror().addBox(-0.5F, -0.6891F, -1.586F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-1.4419F, -0.8783F, -0.8762F, 2.8102F, -0.018F, -0.1217F));

		PartDefinition cube_r296 = rightFace.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(94, 45).mirror().addBox(-0.8F, -0.5F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-1.2708F, -1.9699F, -1.0062F, 1.6968F, 0.1467F, -1.0707F));

		PartDefinition cube_r297 = rightFace.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(93, 77).mirror().addBox(-0.5F, -0.4299F, -0.731F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-1.4419F, -0.8783F, -0.8762F, 1.763F, -0.018F, -0.1217F));

		PartDefinition cube_r298 = rightFace.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(91, 14).mirror().addBox(-0.8F, -0.2F, -1.6F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-1.2422F, -1.8044F, -1.4674F, 0.3783F, 0.4577F, -0.9871F));

		PartDefinition cube_r299 = rightFace.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(90, 57).mirror().addBox(-0.5F, -1.2756F, -1.6033F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-1.4419F, -0.8783F, -0.8762F, 0.5849F, -0.018F, -0.1217F));

		PartDefinition cube_r300 = rightFace.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(30, 100).mirror().addBox(-0.1997F, -0.4983F, -2.5633F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false)
				.texOffs(85, 104).mirror().addBox(-0.0997F, 0.7017F, -2.4633F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-1.8F, 1.0358F, -2.1113F, -1.0908F, -0.1833F, 0.0F));

		PartDefinition cube_r301 = rightFace.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(120, 112).mirror().addBox(-0.3195F, 2.0528F, 0.3892F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.8F, 1.0358F, -2.1113F, -1.8675F, -0.1833F, 0.0F));

		PartDefinition cube_r302 = rightFace.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(121, 28).mirror().addBox(-0.3195F, 2.2556F, -1.2071F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-1.8F, 1.0358F, -2.1113F, -1.1257F, -0.1833F, 0.0F));

		PartDefinition cube_r303 = rightFace.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(121, 59).mirror().addBox(-0.3195F, 0.7371F, -3.472F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.8F, 1.0358F, -2.1113F, -0.2094F, -0.1833F, 0.0F));

		PartDefinition cube_r304 = rightFace.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(33, 121).mirror().addBox(-0.3195F, -2.8651F, -3.1672F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.8F, 1.0358F, -2.1113F, 0.8378F, -0.1833F, 0.0F));

		PartDefinition cube_r305 = rightFace.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(50, 121).mirror().addBox(-0.3195F, -3.5303F, 0.4709F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(38, 121).mirror().addBox(-0.3195F, -3.2303F, 0.4709F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.8F, 1.0358F, -2.1113F, 1.9286F, -0.1833F, 0.0F));

		PartDefinition cube_r306 = rightFace.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(113, 20).mirror().addBox(-0.3198F, 0.1713F, 0.4787F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(119, 44).mirror().addBox(-0.3198F, 0.1713F, 0.2787F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.8F, 1.0358F, -2.1113F, -2.9583F, -0.1833F, 0.0F));

		PartDefinition cube_r307 = rightFace.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(115, 78).mirror().addBox(-0.3198F, 0.2944F, -0.575F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-1.8F, 1.0358F, -2.1113F, -1.4312F, -0.1833F, 0.0F));

		PartDefinition cube_r308 = rightFace.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(118, 16).mirror().addBox(-0.3198F, -0.1503F, -1.7154F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-1.8F, 1.0358F, -2.1113F, -0.2531F, -0.1833F, 0.0F));

		PartDefinition cube_r309 = rightFace.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(5, 119).mirror().addBox(-0.3198F, -1.9515F, -1.3802F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(0, 119).mirror().addBox(-0.3198F, -1.9515F, -0.7802F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.8F, 1.0358F, -2.1113F, 0.925F, -0.1833F, 0.0F));

		PartDefinition cube_r310 = rightFace.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(118, 115).mirror().addBox(-0.3198F, -0.9912F, 0.7627F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-1.8F, 1.0358F, -2.1113F, 2.0159F, -0.1833F, 0.0F));

		PartDefinition cube_r311 = rightFace.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(107, 118).mirror().addBox(-0.3178F, -3.8956F, 2.1029F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(118, 103).mirror().addBox(-0.3178F, -4.2957F, 2.1029F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-1.8F, 1.0358F, -2.1113F, 2.2427F, -0.1833F, 0.0F));

		PartDefinition cube_r312 = rightFace.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(113, 40).mirror().addBox(-0.3178F, -0.1715F, 4.4986F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-1.8F, 1.0358F, -2.1113F, -2.9758F, -0.1833F, 0.0F));

		PartDefinition cube_r313 = rightFace.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(30, 116).mirror().addBox(-0.3178F, 2.4677F, 3.4181F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.8F, 1.0358F, -2.1113F, -2.4347F, -0.1833F, 0.0F));

		PartDefinition cube_r314 = rightFace.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(118, 38).mirror().addBox(-0.3178F, 3.3175F, -2.0332F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false)
				.texOffs(15, 119).mirror().addBox(-0.3178F, 3.7175F, -2.0332F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-1.8F, 1.0358F, -2.1113F, -1.213F, -0.1833F, 0.0F));

		PartDefinition cube_r315 = rightFace.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(66, 66).mirror().addBox(-0.1654F, 0.1737F, -6.0595F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.8F, 1.0358F, -2.1113F, 0.1575F, -0.1743F, -0.0028F));

		PartDefinition cube_r316 = rightFace.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(25, 114).mirror().addBox(-0.0997F, -2.1434F, -1.244F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(85, 25).mirror().addBox(-0.0997F, -1.1434F, -3.244F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.8F, 1.0358F, -2.1113F, 0.1396F, -0.1833F, 0.0F));

		PartDefinition cube_r317 = rightFace.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(75, 100).mirror().addBox(-0.5F, -0.85F, -1.85F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.48F, -1.8469F, -1.1896F, 2.1555F, 0.0F, 0.0F));

		PartDefinition cube_r318 = rightFace.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(97, 118).mirror().addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)).mirror(false), PartPose.offsetAndRotation(-1.48F, -1.7676F, -0.4941F, 3.0281F, 0.0F, 0.0F));

		PartDefinition cube_r319 = rightFace.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(87, 20).mirror().addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.48F, -1.5688F, 0.177F, -1.8588F, 0.0F, 0.0F));

		PartDefinition cube_r320 = rightFace.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(110, 107).mirror().addBox(-0.5F, -0.15F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.153F)).mirror(false), PartPose.offsetAndRotation(-1.48F, -1.0025F, 0.5885F, -0.9425F, 0.0F, 0.0F));

		PartDefinition cube_r321 = rightFace.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(92, 118).mirror().addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.48F, -0.3154F, 0.7221F, 0.192F, 0.0F, 0.0F));

		PartDefinition cube_r322 = rightFace.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(110, 79).mirror().addBox(-0.5F, -1.85F, -0.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.153F)).mirror(false), PartPose.offsetAndRotation(-1.48F, 0.3558F, 0.5233F, 1.2828F, 0.0F, 0.0F));

		PartDefinition cube_r323 = rightFace.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(101, 40).mirror().addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.48F, 0.9823F, 0.2109F, 2.6791F, 0.0F, 0.0F));

		PartDefinition cube_r324 = rightFace.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(10, 119).mirror().addBox(-0.5F, -0.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)).mirror(false), PartPose.offsetAndRotation(-1.48F, 1.3686F, -0.3728F, -2.5569F, 0.0F, 0.0F));

		PartDefinition cube_r325 = rightFace.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(75, 113).mirror().addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.154F)).mirror(false), PartPose.offsetAndRotation(-1.48F, 1.5907F, -1.0366F, -1.2479F, 0.0F, 0.0F));

		PartDefinition cube_r326 = rightFace.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(113, 17).mirror().addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.147F)).mirror(false), PartPose.offsetAndRotation(-1.48F, 1.5115F, -1.7321F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r327 = rightFace.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(95, 62).mirror().addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.48F, 0.9278F, -2.1185F, 0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r328 = rightFace.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(15, 112).mirror().addBox(-0.5F, -0.15F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.154F)).mirror(false), PartPose.offsetAndRotation(-1.48F, 0.2986F, -2.4253F, 2.0246F, 0.0F, 0.0F));

		PartDefinition cube_r329 = rightFace.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(98, 81).mirror().addBox(-0.5F, -0.85F, -1.85F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.48F, -0.3885F, -2.5589F, -2.9496F, 0.0F, 0.0F));

		PartDefinition cube_r330 = rightFace.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(107, 75).mirror().addBox(-0.5F, -1.85F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.154F)).mirror(false), PartPose.offsetAndRotation(-1.48F, -0.3885F, -2.5589F, -1.5533F, 0.0F, 0.0F));

		PartDefinition cube_r331 = rightFace.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(113, 23).mirror().addBox(-0.5F, 0.25F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false)
				.texOffs(113, 34).mirror().addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.48F, -1.5533F, -1.5742F, -1.1345F, 0.0F, 0.0F));

		PartDefinition cube_r332 = rightFace.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(94, 25).mirror().addBox(-0.8125F, -1.4F, -0.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(92, 35).mirror().addBox(-0.4875F, -1.4F, -0.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.3575F, -0.4349F, -1.3895F, -1.405F, 0.0F, 0.0F));

		PartDefinition cube_r333 = rightFace.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(116, 29).mirror().addBox(-0.5F, -1.3904F, -0.8558F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)).mirror(false), PartPose.offsetAndRotation(-1.47F, 0.3112F, 1.5662F, -0.3403F, 0.0F, 0.0F));

		PartDefinition cube_r334 = rightFace.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(117, 74).mirror().addBox(-0.5F, -0.15F, 0.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false)
				.texOffs(25, 117).mirror().addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(-1.47F, 0.589F, 2.0607F, -1.946F, 0.0F, 0.0F));

		PartDefinition cube_r335 = rightFace.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(98, 30).mirror().addBox(-0.5F, -0.6396F, -1.5636F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-1.47F, 0.3112F, 1.5662F, -1.5533F, 0.0F, 0.0F));

		PartDefinition cube_r336 = rightFace.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(20, 116).mirror().addBox(-0.5F, -0.7266F, -0.8271F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.47F, 0.3112F, 1.5662F, -0.288F, 0.0F, 0.0F));

		PartDefinition cube_r337 = rightFace.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(15, 116).mirror().addBox(-0.5F, -0.0742F, -0.834F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)).mirror(false), PartPose.offsetAndRotation(-1.47F, 0.3112F, 1.5662F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r338 = rightFace.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(10, 116).mirror().addBox(-0.5F, 0.0752F, 0.313F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-1.47F, 0.3112F, 1.5662F, -1.405F, 0.0F, 0.0F));

		PartDefinition cube_r339 = rightFace.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(105, 111).mirror().addBox(-0.5F, -1.8F, -0.225F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-1.5F, 2.3901F, 2.4827F, 1.3526F, 0.0F, 0.0F));

		PartDefinition cube_r340 = rightFace.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(100, 111).mirror().addBox(-0.5F, -1.0F, -0.475F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.209F)).mirror(false), PartPose.offsetAndRotation(-1.5F, 1.5979F, 2.1861F, 0.4712F, 0.0F, 0.0F));

		PartDefinition cube_r341 = rightFace.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(97, 54).mirror().addBox(-0.225F, -0.5F, -1.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.5F, -1.8543F, 2.0548F, -1.2137F, -0.4274F, 0.838F));

		PartDefinition cube_r342 = rightFace.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(116, 94).mirror().addBox(-0.2F, -1.0181F, -1.1279F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.8F, -0.7771F, 2.6696F, -0.5411F, 0.0F, 0.0F));

		PartDefinition cube_r343 = rightFace.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(116, 91).mirror().addBox(-0.2F, -1.08F, -0.7515F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.8F, -0.7771F, 2.6696F, -0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r344 = rightFace.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(116, 88).mirror().addBox(-0.2F, -0.8078F, -0.1921F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false)
				.texOffs(103, 72).mirror().addBox(-0.2F, -1.2078F, -0.1921F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-1.8F, -0.7771F, 2.6696F, 1.0734F, 0.0F, 0.0F));

		PartDefinition cube_r345 = rightFace.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(121, 70).mirror().addBox(-0.425F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-1.3827F, 1.4745F, -2.2741F, -0.6456F, 0.0156F, -0.0315F));

		PartDefinition cube_r346 = rightFace.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(102, 62).mirror().addBox(-0.5F, -0.575F, 0.05F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(5, 116).mirror().addBox(-0.5F, -0.175F, 0.05F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.5F, -0.42F, 2.7195F, 0.8988F, 0.0F, 0.0F));

		PartDefinition Rightupperarm = Bodyfront.addOrReplaceChild("Rightupperarm", CubeListBuilder.create().texOffs(111, 57).addBox(-0.5F, 0.8647F, -0.3912F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(3.3939F, 5.2534F, -7.6033F, 0.1342F, 0.3738F, -0.714F));

		PartDefinition cube_r347 = Rightupperarm.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(100, 66).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.3308F, 3.2654F, 0.576F, 0.0F, 0.0F));

		PartDefinition cube_r348 = Rightupperarm.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(25, 105).addBox(-0.5F, -1.65F, -0.475F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, 3.5472F, 2.0472F, 0.6283F, 0.0F, 0.0F));

		PartDefinition cube_r349 = Rightupperarm.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(118, 32).addBox(-0.5F, -1.5776F, -0.19F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 2.8769F, 1.4178F, 0.8465F, 0.0F, 0.0F));

		PartDefinition cube_r350 = Rightupperarm.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(67, 111).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, -1.0416F, -0.5686F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r351 = Rightupperarm.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(62, 111).addBox(-0.5F, -0.6F, 0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.0F, 0.8647F, -0.4912F, 0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r352 = Rightupperarm.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(80, 111).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.0F, 1.8647F, 0.6088F, 0.9599F, 0.0F, 0.0F));

		PartDefinition Rightlowerarm = Rightupperarm.addOrReplaceChild("Rightlowerarm", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.7927F, 8.2381F, 4.6473F, -1.1946F, -0.6439F, 0.2621F));

		PartDefinition cube_r353 = Rightlowerarm.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(72, 87).addBox(-0.5F, -1.5F, 0.1F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(28, 86).addBox(-0.5F, -1.5F, -0.8F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.3F, 0.0F, 0.0F, 3.1416F, 0.0F));

		PartDefinition Righthand = Rightlowerarm.addOrReplaceChild("Righthand", CubeListBuilder.create(), PartPose.offsetAndRotation(0.6289F, 7.0824F, -0.212F, 0.2505F, 0.0393F, 0.2329F));

		PartDefinition cube_r354 = Righthand.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(116, 71).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.8F, 7.9435F, 0.162F, -0.0435F, -0.0038F, -0.0872F));

		PartDefinition cube_r355 = Righthand.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(109, 53).addBox(-0.95F, -1.5F, 0.2F, 2.0F, 3.0F, 0.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.8F, 10.0803F, -1.2288F, -0.1304F, -0.0114F, -0.0865F));

		PartDefinition cube_r356 = Righthand.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(47, 110).addBox(-1.8218F, 3.59F, -0.3392F, 2.0F, 3.0F, 0.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.4F, 0.9F, -0.6F, -0.5219F, -0.0436F, -0.2502F));

		PartDefinition cube_r357 = Righthand.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(25, 99).addBox(-0.5F, -0.2555F, -0.8392F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.4F, 0.9F, -0.6F, -0.5236F, 0.0F, -0.1745F));

		PartDefinition cube_r358 = Righthand.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(9, 87).addBox(-0.5F, -4.5F, 0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(58, 75).addBox(-0.5F, -4.5F, -0.5F, 1.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4F, 4.6F, -0.6F, -0.0436F, 0.0F, 0.0F));

		PartDefinition Leftupperarm = Bodyfront.addOrReplaceChild("Leftupperarm", CubeListBuilder.create().texOffs(85, 111).addBox(-0.5F, 0.8647F, -0.3912F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-3.3739F, 5.2534F, -7.6033F, -0.196F, 0.0327F, 0.9161F));

		PartDefinition cube_r359 = Leftupperarm.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(70, 100).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.3308F, 3.2654F, 0.576F, 0.0F, 0.0F));

		PartDefinition cube_r360 = Leftupperarm.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(42, 105).addBox(-0.5F, -1.65F, -0.475F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, 3.5472F, 2.0472F, 0.6283F, 0.0F, 0.0F));

		PartDefinition cube_r361 = Leftupperarm.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(118, 64).addBox(-0.5F, -1.5776F, -0.19F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 2.8769F, 1.4178F, 0.8465F, 0.0F, 0.0F));

		PartDefinition cube_r362 = Leftupperarm.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(111, 93).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, -1.0416F, -0.5686F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r363 = Leftupperarm.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(90, 111).addBox(-0.5F, -0.6F, 0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.0F, 0.8647F, -0.4912F, 0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r364 = Leftupperarm.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(111, 89).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.0F, 1.8647F, 0.6088F, 0.9599F, 0.0F, 0.0F));

		PartDefinition Leftlowerarm = Leftupperarm.addOrReplaceChild("Leftlowerarm", CubeListBuilder.create(), PartPose.offsetAndRotation(0.7927F, 8.2381F, 4.6473F, -0.4911F, 0.4317F, -0.0236F));

		PartDefinition cube_r365 = Leftlowerarm.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(77, 87).addBox(-0.5F, -1.5F, 0.1F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(33, 87).addBox(-0.5F, -1.5F, -0.8F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.3F, 0.0F, 0.0F, -3.1416F, 0.0F));

		PartDefinition Lefthand = Leftlowerarm.addOrReplaceChild("Lefthand", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.6289F, 7.0824F, -0.212F, 0.1196F, -0.0393F, -0.2329F));

		PartDefinition cube_r366 = Lefthand.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(118, 0).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 2.0F, 0.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.8F, 7.9435F, 0.162F, -0.0435F, 0.0038F, 0.0872F));

		PartDefinition cube_r367 = Lefthand.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(57, 109).addBox(-1.05F, -1.5F, 0.2F, 2.0F, 3.0F, 0.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.8F, 10.0803F, -1.2288F, -0.1304F, 0.0114F, 0.0865F));

		PartDefinition cube_r368 = Lefthand.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(111, 30).addBox(-0.1449F, 3.97F, -0.2189F, 2.0F, 3.0F, 0.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.4F, 0.5F, -0.6F, -0.5655F, 0.0468F, 0.0737F));

		PartDefinition cube_r369 = Lefthand.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(50, 99).addBox(-0.5F, 0.1259F, -0.7189F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.4F, 0.5F, -0.6F, -0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r370 = Lefthand.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(14, 87).addBox(-0.5F, -4.5F, 0.5F, 1.0F, 7.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(34, 76).addBox(-0.5F, -4.5F, -0.5F, 1.0F, 9.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4F, 4.6F, -0.6F, -0.0436F, 0.0F, 0.0F));

		PartDefinition bone = Bodyfront.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(3.1247F, 4.6347F, -10.5129F, -0.0147F, 0.0183F, -0.0692F));

		PartDefinition cube_r371 = bone.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(19, 86).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0669F, -5.5746F, 7.5998F, 0.0963F, -0.0092F, -0.0019F));

		PartDefinition cube_r372 = bone.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(79, 96).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0855F, -4.956F, 5.6979F, 0.3145F, -0.0092F, -0.0019F));

		PartDefinition cube_r373 = bone.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(33, 96).addBox(-0.5F, -0.1047F, 2.9982F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.1288F, -2.1446F, 1.5643F, 0.5763F, -0.0092F, -0.0019F));

		PartDefinition cube_r374 = bone.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(99, 94).addBox(-0.5F, -1.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.1079F, -2.4733F, 3.776F, 1.0475F, -0.0092F, -0.0019F));

		PartDefinition cube_r375 = bone.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(87, 0).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.1288F, -2.1446F, 1.5643F, 0.6112F, -0.0092F, -0.0019F));

		PartDefinition cube_r376 = bone.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(40, 112).addBox(-0.5F, -0.0287F, -0.856F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-1.6229F, 1.57F, 1.2195F, 0.3409F, 0.1805F, 0.5235F));

		PartDefinition cube_r377 = bone.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(106, 48).addBox(-0.5F, -2.5105F, -0.7217F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-1.6229F, 1.57F, 1.2195F, -0.2263F, 0.1805F, 0.5235F));

		PartDefinition cube_r378 = bone.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(99, 90).addBox(-1.0097F, 0.3652F, -2.0244F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F))
				.texOffs(99, 34).addBox(-1.0097F, -0.3348F, -2.0244F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.6385F, -1.9676F, 1.8495F, 1.0499F, 0.2865F, 0.2773F));

		PartDefinition bone4 = Bodyfront.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.1047F, 4.6347F, -10.5129F, -0.0147F, -0.0183F, 0.0692F));

		PartDefinition cube_r379 = bone4.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(19, 86).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.0669F, -5.5746F, 7.5998F, 0.0963F, 0.0092F, 0.0019F));

		PartDefinition cube_r380 = bone4.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(79, 96).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.0855F, -4.956F, 5.6979F, 0.3145F, 0.0092F, 0.0019F));

		PartDefinition cube_r381 = bone4.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(33, 96).mirror().addBox(-0.5F, -0.1047F, 2.9982F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.1288F, -2.1446F, 1.5643F, 0.5763F, 0.0092F, 0.0019F));

		PartDefinition cube_r382 = bone4.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(99, 94).mirror().addBox(-0.5F, -1.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.1079F, -2.4733F, 3.776F, 1.0475F, 0.0092F, 0.0019F));

		PartDefinition cube_r383 = bone4.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(87, 0).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.1288F, -2.1446F, 1.5643F, 0.6112F, 0.0092F, 0.0019F));

		PartDefinition cube_r384 = bone4.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(40, 112).mirror().addBox(-0.5F, -0.0287F, -0.856F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(1.6229F, 1.57F, 1.2195F, 0.3409F, -0.1805F, -0.5235F));

		PartDefinition cube_r385 = bone4.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(106, 48).mirror().addBox(-0.5F, -2.5105F, -0.7217F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(1.6229F, 1.57F, 1.2195F, -0.2263F, -0.1805F, -0.5235F));

		PartDefinition cube_r386 = bone4.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(99, 90).mirror().addBox(0.0097F, 0.3652F, -2.0244F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false)
				.texOffs(99, 34).mirror().addBox(0.0097F, -0.3348F, -2.0244F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.6385F, -1.9676F, 1.8495F, 1.0499F, -0.2865F, -0.2773F));

		PartDefinition Tailbase = Hips.addOrReplaceChild("Tailbase", CubeListBuilder.create().texOffs(40, 34).addBox(-0.5F, -0.6302F, -0.0406F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1562F, 2.932F, 0.1213F, -0.1299F, -0.0158F));

		PartDefinition cube_r387 = Tailbase.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(63, 67).addBox(0.0F, -0.3697F, -0.3796F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3698F, 7.5594F, 0.6196F, 0.0F, 0.0F));

		PartDefinition cube_r388 = Tailbase.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(46, 76).addBox(0.0F, 0.2899F, -0.3899F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0091F, 4.9607F, 0.7418F, 0.0F, 0.0F));

		PartDefinition cube_r389 = Tailbase.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(112, 118).addBox(0.0F, 0.2918F, -0.5156F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.2698F, 2.7594F, 0.9861F, 0.0F, 0.0F));

		PartDefinition cube_r390 = Tailbase.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(0, 45).mirror().addBox(-2.35F, 0.0F, -6.5F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.1302F, 6.4594F, 0.0F, 0.0436F, 0.0F));

		PartDefinition cube_r391 = Tailbase.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(0, 45).addBox(0.35F, 0.0F, -6.5F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1302F, 6.4594F, 0.0F, -0.0436F, 0.0F));

		PartDefinition cube_r392 = Tailbase.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(30, 119).addBox(0.0F, -2.5706F, 0.0087F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4384F, 5.9544F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r393 = Tailbase.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(20, 119).addBox(0.0F, -2.5334F, 0.0055F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5581F, 3.9565F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r394 = Tailbase.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(45, 114).addBox(0.0F, -2.3235F, 0.0045F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6581F, -0.0435F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r395 = Tailbase.addOrReplaceChild("cube_r395", CubeListBuilder.create().texOffs(41, 116).addBox(0.0F, -2.366F, 0.0045F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6581F, 1.9565F, -0.0611F, 0.0F, 0.0F));

		PartDefinition Tailmiddlebase = Tailbase.addOrReplaceChild("Tailmiddlebase", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.2569F, 7.8363F, 0.0793F, -0.087F, -0.0069F));

		PartDefinition cube_r396 = Tailmiddlebase.addOrReplaceChild("cube_r396", CubeListBuilder.create().texOffs(42, 11).mirror().addBox(-1.75F, 0.0F, 0.0F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.2508F, 0.0938F, 0.0526F, 0.0871F, 0.0046F));

		PartDefinition cube_r397 = Tailmiddlebase.addOrReplaceChild("cube_r397", CubeListBuilder.create().texOffs(42, 11).addBox(-0.25F, 0.0F, 0.0F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.2508F, 0.0938F, 0.0526F, -0.0871F, -0.0046F));

		PartDefinition cube_r398 = Tailmiddlebase.addOrReplaceChild("cube_r398", CubeListBuilder.create().texOffs(19, 52).addBox(-0.5F, -0.5F, -0.9F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.1038F, 0.9873F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r399 = Tailmiddlebase.addOrReplaceChild("cube_r399", CubeListBuilder.create().texOffs(116, 56).addBox(0.0F, -2.4F, 0.0F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2783F, 4.0666F, -0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r400 = Tailmiddlebase.addOrReplaceChild("cube_r400", CubeListBuilder.create().texOffs(9, 122).addBox(0.0F, -2.1F, -0.55F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4178F, 8.5905F, -0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r401 = Tailmiddlebase.addOrReplaceChild("cube_r401", CubeListBuilder.create().texOffs(6, 122).addBox(0.0F, -2.15F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4004F, 6.5906F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r402 = Tailmiddlebase.addOrReplaceChild("cube_r402", CubeListBuilder.create().texOffs(54, 116).addBox(0.0F, -2.4456F, 0.0043F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.265F, 2.0373F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r403 = Tailmiddlebase.addOrReplaceChild("cube_r403", CubeListBuilder.create().texOffs(68, 115).addBox(0.0F, 0.0F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0503F, 6.4943F, 0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r404 = Tailmiddlebase.addOrReplaceChild("cube_r404", CubeListBuilder.create().texOffs(115, 66).addBox(0.0F, -0.1F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4276F, 4.6464F, 0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r405 = Tailmiddlebase.addOrReplaceChild("cube_r405", CubeListBuilder.create().texOffs(116, 46).addBox(0.0F, -0.2F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.6698F, 2.6511F, 0.48F, 0.0F, 0.0F));

		PartDefinition cube_r406 = Tailmiddlebase.addOrReplaceChild("cube_r406", CubeListBuilder.create().texOffs(44, 119).addBox(0.0F, -2.8206F, 0.0087F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.052F, 0.0856F, -0.0436F, 0.0F, 0.0F));

		PartDefinition tail = Tailmiddlebase.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.0229F, 7.0076F, 0.1063F, -0.1736F, -0.0184F));

		PartDefinition cube_r407 = tail.addOrReplaceChild("cube_r407", CubeListBuilder.create().texOffs(10, 70).mirror().addBox(-1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.2449F, 1.07F, 0.0526F, 0.1046F, 0.0055F));

		PartDefinition cube_r408 = tail.addOrReplaceChild("cube_r408", CubeListBuilder.create().texOffs(10, 70).addBox(0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.2449F, 1.07F, 0.0526F, -0.1046F, -0.0055F));

		PartDefinition cube_r409 = tail.addOrReplaceChild("cube_r409", CubeListBuilder.create().texOffs(59, 42).addBox(-0.5F, -0.5F, 6.1F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.1267F, -6.0203F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r410 = tail.addOrReplaceChild("cube_r410", CubeListBuilder.create().texOffs(81, 121).addBox(0.0F, -1.675F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.7389F, 5.5694F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r411 = tail.addOrReplaceChild("cube_r411", CubeListBuilder.create().texOffs(115, 120).addBox(0.0F, -1.5923F, -0.0216F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.7949F, 3.0829F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r412 = tail.addOrReplaceChild("cube_r412", CubeListBuilder.create().texOffs(55, 82).addBox(0.0F, 0.4F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0058F, 3.9197F, 0.6545F, 0.0F, 0.0F));

		PartDefinition cube_r413 = tail.addOrReplaceChild("cube_r413", CubeListBuilder.create().texOffs(51, 116).addBox(0.0F, -0.2F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0337F, 1.7032F, 0.6109F, 0.0F, 0.0F));

		PartDefinition Tailmiddleend = tail.addOrReplaceChild("Tailmiddleend", CubeListBuilder.create().texOffs(26, 123).addBox(0.0F, -1.8805F, 4.9585F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(123, 31).addBox(0.0F, -1.8101F, 6.9505F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4F, 6.0F, 0.1306F, -0.0865F, -0.0113F));

		PartDefinition cube_r414 = Tailmiddleend.addOrReplaceChild("cube_r414", CubeListBuilder.create().texOffs(122, 3).addBox(0.0F, -1.2369F, -0.1278F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6456F, 3.0856F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r415 = Tailmiddleend.addOrReplaceChild("cube_r415", CubeListBuilder.create().texOffs(3, 122).addBox(0.0F, -1.4268F, -0.0255F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5456F, 0.9856F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r416 = Tailmiddleend.addOrReplaceChild("cube_r416", CubeListBuilder.create().texOffs(0, 34).addBox(-0.5F, -0.6F, -0.5F, 1.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0456F, 0.4856F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r417 = Tailmiddleend.addOrReplaceChild("cube_r417", CubeListBuilder.create().texOffs(105, 121).addBox(0.0F, -0.1F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0743F, 7.1457F, 0.7418F, 0.0F, 0.0F));

		PartDefinition cube_r418 = Tailmiddleend.addOrReplaceChild("cube_r418", CubeListBuilder.create().texOffs(82, 100).addBox(0.0F, -0.2F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.1463F, 4.9636F, 0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r419 = Tailmiddleend.addOrReplaceChild("cube_r419", CubeListBuilder.create().texOffs(12, 122).addBox(0.0F, 0.3F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.1605F, 0.4067F, 0.576F, 0.0F, 0.0F));

		PartDefinition cube_r420 = Tailmiddleend.addOrReplaceChild("cube_r420", CubeListBuilder.create().texOffs(102, 121).addBox(0.0F, -0.1F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.2448F, 2.8299F, 0.5411F, 0.0F, 0.0F));

		PartDefinition Tailend = Tailmiddleend.addOrReplaceChild("Tailend", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.5519F, 8.8376F, 0.2351F, -0.1375F, 0.0117F));

		PartDefinition cube_r421 = Tailend.addOrReplaceChild("cube_r421", CubeListBuilder.create().texOffs(122, 73).addBox(0.0F, -0.925F, 8.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(95, 104).addBox(0.0F, -0.975F, 6.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(42, 102).addBox(0.0F, -1.0F, 4.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(0, 12).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 9.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r422 = Tailend.addOrReplaceChild("cube_r422", CubeListBuilder.create().texOffs(0, 122).addBox(0.0F, 0.0F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4047F, 7.0363F, 0.7418F, 0.0F, 0.0F));

		PartDefinition cube_r423 = Tailend.addOrReplaceChild("cube_r423", CubeListBuilder.create().texOffs(121, 121).addBox(0.0F, 0.0F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1841F, 4.8542F, 0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r424 = Tailend.addOrReplaceChild("cube_r424", CubeListBuilder.create().texOffs(118, 121).addBox(0.0F, 0.0F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0501F, 2.6222F, 0.6545F, 0.0F, 0.0F));

		PartDefinition cube_r425 = Tailend.addOrReplaceChild("cube_r425", CubeListBuilder.create().texOffs(108, 121).addBox(0.0F, 0.0F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0838F, 0.3901F, 0.6545F, 0.0F, 0.0F));

		PartDefinition cube_r426 = Tailend.addOrReplaceChild("cube_r426", CubeListBuilder.create().texOffs(94, 54).addBox(0.0F, -0.675F, 0.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4696F, 1.9848F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r427 = Tailend.addOrReplaceChild("cube_r427", CubeListBuilder.create().texOffs(80, 49).addBox(0.0F, -0.8F, 0.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3998F, -0.014F, -0.0175F, 0.0F, 0.0F));

		PartDefinition Tailend2 = Tailend.addOrReplaceChild("Tailend2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.3392F, 8.921F, 0.2158F, 0.1706F, 0.0372F));

		PartDefinition cube_r428 = Tailend2.addOrReplaceChild("cube_r428", CubeListBuilder.create().texOffs(123, 19).addBox(0.0F, -0.7F, 5.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(123, 16).addBox(0.0F, -0.8F, 3.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(123, 13).addBox(0.0F, -0.9F, 1.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(21, 12).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 9.0F, new CubeDeformation(-0.002F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r429 = Tailend2.addOrReplaceChild("cube_r429", CubeListBuilder.create().texOffs(123, 10).addBox(0.0F, 7.2F, 13.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(123, 7).addBox(0.0F, 9.1F, 17.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(123, 0).addBox(0.0F, 8.1F, 15.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0374F, -12.795F, 0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r430 = Tailend2.addOrReplaceChild("cube_r430", CubeListBuilder.create().texOffs(122, 80).addBox(0.0F, 1.0F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.286F, 0.2973F, 0.6545F, 0.0F, 0.0F));

		PartDefinition Tailend3 = Tailend2.addOrReplaceChild("Tailend3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.2923F, 8.909F, 0.1015F, 0.2171F, 0.0219F));

		PartDefinition cube_r431 = Tailend3.addOrReplaceChild("cube_r431", CubeListBuilder.create().texOffs(0, 23).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 9.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r432 = Tailend3.addOrReplaceChild("cube_r432", CubeListBuilder.create().texOffs(76, 16).addBox(0.0F, 12.0F, 23.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(23, 123).addBox(0.0F, 11.0F, 21.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(123, 22).addBox(0.0F, 10.1F, 19.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.3049F, -21.7017F, 0.5236F, 0.0F, 0.0F));

		PartDefinition Tailend4 = Tailend3.addOrReplaceChild("Tailend4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.3279F, 8.9316F, -0.2404F, 0.2546F, -0.0617F));

		PartDefinition cube_r433 = Tailend4.addOrReplaceChild("cube_r433", CubeListBuilder.create().texOffs(21, 23).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 9.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Tailend5 = Tailend4.addOrReplaceChild("Tailend5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.2973F, 8.9411F, -0.3432F, 0.2886F, -0.1014F));

		PartDefinition cube_r434 = Tailend5.addOrReplaceChild("cube_r434", CubeListBuilder.create().texOffs(25, 0).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 9.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Tailend6 = Tailend5.addOrReplaceChild("Tailend6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.3094F, 8.8484F, -0.3627F, 0.3695F, -0.1362F));

		PartDefinition cube_r435 = Tailend6.addOrReplaceChild("cube_r435", CubeListBuilder.create().texOffs(21, 34).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Rightthigh = Hips.addOrReplaceChild("Rightthigh", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3F, 1.5239F, -0.4512F, -0.5503F, 0.0F, 0.0F));

		PartDefinition cube_r436 = Rightthigh.addOrReplaceChild("cube_r436", CubeListBuilder.create().texOffs(76, 0).addBox(-1.3F, -1.3F, -1.5F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.6637F, 0.6192F, 0.9599F, 0.0F, 0.0F));

		PartDefinition cube_r437 = Rightthigh.addOrReplaceChild("cube_r437", CubeListBuilder.create().texOffs(65, 104).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.5F, 5.8392F, 0.3663F, 0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r438 = Rightthigh.addOrReplaceChild("cube_r438", CubeListBuilder.create().texOffs(108, 35).addBox(-0.5F, -2.061F, -0.3888F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.5F, 6.4725F, -0.2881F, 0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r439 = Rightthigh.addOrReplaceChild("cube_r439", CubeListBuilder.create().texOffs(25, 110).addBox(-0.5F, -0.086F, -0.3888F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.5F, 6.3947F, -0.2738F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r440 = Rightthigh.addOrReplaceChild("cube_r440", CubeListBuilder.create().texOffs(116, 61).addBox(-0.5F, -5.05F, 0.125F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 4.4322F, -0.0506F, -0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r441 = Rightthigh.addOrReplaceChild("cube_r441", CubeListBuilder.create().texOffs(62, 90).addBox(-0.5F, -0.05F, -0.675F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.4977F, 1.0265F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r442 = Rightthigh.addOrReplaceChild("cube_r442", CubeListBuilder.create().texOffs(40, 96).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.5F, 1.4322F, -0.5506F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r443 = Rightthigh.addOrReplaceChild("cube_r443", CubeListBuilder.create().texOffs(84, 77).addBox(-1.0F, -0.6F, -2.2F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5F, 10.5191F, 2.5548F, 1.117F, 0.0F, 0.0F));

		PartDefinition cube_r444 = Rightthigh.addOrReplaceChild("cube_r444", CubeListBuilder.create().texOffs(15, 96).addBox(-0.5F, -1.6F, -0.75F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.5F, 9.6488F, 1.0102F, 0.2793F, 0.0F, 0.0F));

		PartDefinition cube_r445 = Rightthigh.addOrReplaceChild("cube_r445", CubeListBuilder.create().texOffs(10, 96).addBox(-0.5F, -1.5F, -0.525F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 8.6493F, 0.9528F, 0.2793F, 0.0F, 0.0F));

		PartDefinition Rightshin = Rightthigh.addOrReplaceChild("Rightshin", CubeListBuilder.create().texOffs(98, 102).addBox(-1.0F, 0.3288F, -0.817F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5F, 12.3884F, 2.7251F, 1.1907F, 0.0F, 0.0F));

		PartDefinition cube_r446 = Rightshin.addOrReplaceChild("cube_r446", CubeListBuilder.create().texOffs(103, 8).addBox(-0.5F, -1.5F, -0.225F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.199F)), PartPose.offsetAndRotation(0.7F, 1.2632F, -0.4096F, 0.2443F, 0.0F, 0.0F));

		PartDefinition cube_r447 = Rightshin.addOrReplaceChild("cube_r447", CubeListBuilder.create().texOffs(113, 43).addBox(-0.5F, -1.2F, -1.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.7F, 0.7422F, 0.6761F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r448 = Rightshin.addOrReplaceChild("cube_r448", CubeListBuilder.create().texOffs(100, 107).addBox(-0.5F, -1.0F, -1.125F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F))
				.texOffs(5, 108).addBox(-0.5F, -1.0F, -0.525F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.199F)), PartPose.offsetAndRotation(0.7F, 0.7422F, 0.6761F, -0.2793F, 0.0F, 0.0F));

		PartDefinition cube_r449 = Rightshin.addOrReplaceChild("cube_r449", CubeListBuilder.create().texOffs(15, 108).addBox(-0.5F, -0.3F, -0.125F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.7F, 1.4971F, 0.0435F, -0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r450 = Rightshin.addOrReplaceChild("cube_r450", CubeListBuilder.create().texOffs(57, 116).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.7F, 13.6689F, -0.6482F, -0.384F, 0.0F, 0.0F));

		PartDefinition cube_r451 = Rightshin.addOrReplaceChild("cube_r451", CubeListBuilder.create().texOffs(63, 73).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.7F, 4.1405F, 0.5218F, -0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r452 = Rightshin.addOrReplaceChild("cube_r452", CubeListBuilder.create().texOffs(95, 66).addBox(3.2F, -0.3F, -0.1F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-3.0F, 0.6288F, -0.117F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r453 = Rightshin.addOrReplaceChild("cube_r453", CubeListBuilder.create().texOffs(108, 0).addBox(-0.5F, -0.6F, -0.475F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.5F, 0.2951F, -0.0933F, 1.3526F, 0.0F, 0.0F));

		PartDefinition cube_r454 = Rightshin.addOrReplaceChild("cube_r454", CubeListBuilder.create().texOffs(95, 107).addBox(-0.5F, -0.6F, -1.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.5F, 0.2951F, -0.0933F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r455 = Rightshin.addOrReplaceChild("cube_r455", CubeListBuilder.create().texOffs(0, 69).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 3.8984F, -0.0612F, -0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r456 = Rightshin.addOrReplaceChild("cube_r456", CubeListBuilder.create().texOffs(103, 102).addBox(-0.5F, -1.05F, -0.75F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.5F, 1.8288F, 0.583F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r457 = Rightshin.addOrReplaceChild("cube_r457", CubeListBuilder.create().texOffs(87, 91).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.5F, 3.3288F, 0.183F, -0.0524F, 0.0F, 0.0F));

		PartDefinition Rightankle = Rightshin.addOrReplaceChild("Rightankle", CubeListBuilder.create().texOffs(39, 76).addBox(-1.0F, -0.3F, -0.5F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.01F, 14.7987F, -1.5566F, -1.1592F, 0.0F, 0.0F));

		PartDefinition cube_r458 = Rightankle.addOrReplaceChild("cube_r458", CubeListBuilder.create().texOffs(71, 116).addBox(-0.2818F, 0.5851F, -1.8508F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.821F, 3.4138F, 0.7217F, 0.9152F, -0.0136F, 0.1565F));

		PartDefinition cube_r459 = Rightankle.addOrReplaceChild("cube_r459", CubeListBuilder.create().texOffs(108, 85).addBox(-0.2818F, -0.4091F, -1.1121F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.821F, 3.4138F, 0.7217F, 0.2607F, -0.0136F, 0.1565F));

		PartDefinition Rightfoot = Rightankle.addOrReplaceChild("Rightfoot", CubeListBuilder.create().texOffs(73, 73).addBox(-1.9F, -0.4F, -1.7F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.7519F, -0.0098F, 0.8618F, 0.0F, 0.0F));

		PartDefinition Rightfoot2 = Rightfoot.addOrReplaceChild("Rightfoot2", CubeListBuilder.create().texOffs(42, 27).addBox(-1.9F, -0.8F, -5.0F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4112F, -1.704F, -0.0195F, 0.0F, 0.0F));

		PartDefinition Leftthigh = Hips.addOrReplaceChild("Leftthigh", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3F, 1.5239F, -0.4512F, -0.114F, 0.0F, 0.0F));

		PartDefinition cube_r460 = Leftthigh.addOrReplaceChild("cube_r460", CubeListBuilder.create().texOffs(10, 76).addBox(-0.7F, -1.3F, -1.5F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.6637F, 0.6192F, 0.9599F, 0.0F, 0.0F));

		PartDefinition cube_r461 = Leftthigh.addOrReplaceChild("cube_r461", CubeListBuilder.create().texOffs(90, 104).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.5F, 5.8392F, 0.3663F, 0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r462 = Leftthigh.addOrReplaceChild("cube_r462", CubeListBuilder.create().texOffs(108, 39).addBox(-0.5F, -2.061F, -0.3888F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.5F, 6.4725F, -0.2881F, 0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r463 = Leftthigh.addOrReplaceChild("cube_r463", CubeListBuilder.create().texOffs(111, 47).addBox(-0.5F, -0.086F, -0.3888F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.5F, 6.3947F, -0.2738F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r464 = Leftthigh.addOrReplaceChild("cube_r464", CubeListBuilder.create().texOffs(118, 13).addBox(-0.5F, -5.05F, 0.125F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 4.4322F, -0.0506F, -0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r465 = Leftthigh.addOrReplaceChild("cube_r465", CubeListBuilder.create().texOffs(67, 90).addBox(-0.5F, -0.05F, -0.675F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.4977F, 1.0265F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r466 = Leftthigh.addOrReplaceChild("cube_r466", CubeListBuilder.create().texOffs(98, 13).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.5F, 1.4322F, -0.5506F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r467 = Leftthigh.addOrReplaceChild("cube_r467", CubeListBuilder.create().texOffs(87, 87).addBox(-1.0F, -0.6F, -2.2F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.5F, 10.5191F, 2.5548F, 1.117F, 0.0F, 0.0F));

		PartDefinition cube_r468 = Leftthigh.addOrReplaceChild("cube_r468", CubeListBuilder.create().texOffs(20, 96).addBox(-0.5F, -1.6F, -0.75F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.5F, 9.6488F, 1.0102F, 0.2793F, 0.0F, 0.0F));

		PartDefinition cube_r469 = Leftthigh.addOrReplaceChild("cube_r469", CubeListBuilder.create().texOffs(96, 19).addBox(-0.5F, -1.5F, -0.525F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 8.6493F, 0.9528F, 0.2793F, 0.0F, 0.0F));

		PartDefinition Leftshin = Leftthigh.addOrReplaceChild("Leftshin", CubeListBuilder.create().texOffs(103, 13).addBox(0.0F, 0.3288F, -0.817F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.5F, 12.3884F, 2.7251F, 1.4088F, 0.0F, 0.0F));

		PartDefinition cube_r470 = Leftshin.addOrReplaceChild("cube_r470", CubeListBuilder.create().texOffs(103, 85).addBox(-0.5F, -1.5F, -0.225F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.199F)), PartPose.offsetAndRotation(-0.7F, 1.2632F, -0.4096F, 0.2443F, 0.0F, 0.0F));

		PartDefinition cube_r471 = Leftshin.addOrReplaceChild("cube_r471", CubeListBuilder.create().texOffs(52, 113).addBox(-0.5F, -1.2F, -1.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.7F, 0.7422F, 0.6761F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r472 = Leftshin.addOrReplaceChild("cube_r472", CubeListBuilder.create().texOffs(0, 108).addBox(-0.5F, -1.0F, -1.125F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F))
				.texOffs(10, 108).addBox(-0.5F, -1.0F, -0.525F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.199F)), PartPose.offsetAndRotation(-0.7F, 0.7422F, 0.6761F, -0.2793F, 0.0F, 0.0F));

		PartDefinition cube_r473 = Leftshin.addOrReplaceChild("cube_r473", CubeListBuilder.create().texOffs(108, 24).addBox(-0.5F, -0.3F, -0.125F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(-0.7F, 1.4971F, 0.0435F, -0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r474 = Leftshin.addOrReplaceChild("cube_r474", CubeListBuilder.create().texOffs(118, 10).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.7F, 13.6689F, -0.6482F, -0.384F, 0.0F, 0.0F));

		PartDefinition cube_r475 = Leftshin.addOrReplaceChild("cube_r475", CubeListBuilder.create().texOffs(68, 73).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 10.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(-0.7F, 4.1405F, 0.5218F, -0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r476 = Leftshin.addOrReplaceChild("cube_r476", CubeListBuilder.create().texOffs(0, 96).addBox(-4.2F, -0.3F, -0.1F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(3.0F, 0.6288F, -0.117F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r477 = Leftshin.addOrReplaceChild("cube_r477", CubeListBuilder.create().texOffs(108, 8).addBox(-0.5F, -0.6F, -0.475F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.5F, 0.2951F, -0.0933F, 1.3526F, 0.0F, 0.0F));

		PartDefinition cube_r478 = Leftshin.addOrReplaceChild("cube_r478", CubeListBuilder.create().texOffs(105, 107).addBox(-0.5F, -0.6F, -1.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.5F, 0.2951F, -0.0933F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r479 = Leftshin.addOrReplaceChild("cube_r479", CubeListBuilder.create().texOffs(5, 69).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 12.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 3.8984F, -0.0612F, -0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r480 = Leftshin.addOrReplaceChild("cube_r480", CubeListBuilder.create().texOffs(30, 104).addBox(-0.5F, -1.05F, -0.75F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.5F, 1.8288F, 0.583F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r481 = Leftshin.addOrReplaceChild("cube_r481", CubeListBuilder.create().texOffs(45, 92).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5F, 3.3288F, 0.183F, -0.0524F, 0.0F, 0.0F));

		PartDefinition Leftankle = Leftshin.addOrReplaceChild("Leftankle", CubeListBuilder.create().texOffs(79, 62).addBox(-1.0F, -0.3F, -0.5F, 2.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 14.7987F, -1.5566F, -0.8974F, 0.0F, 0.0F));

		PartDefinition cube_r482 = Leftankle.addOrReplaceChild("cube_r482", CubeListBuilder.create().texOffs(118, 7).addBox(-0.7182F, 0.5851F, -1.8508F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.821F, 3.4138F, 0.7217F, 0.9152F, 0.0136F, -0.1565F));

		PartDefinition cube_r483 = Leftankle.addOrReplaceChild("cube_r483", CubeListBuilder.create().texOffs(108, 99).addBox(-0.7182F, -0.4091F, -1.1121F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.821F, 3.4138F, 0.7217F, 0.2607F, 0.0136F, -0.1565F));

		PartDefinition Leftfoot = Leftankle.addOrReplaceChild("Leftfoot", CubeListBuilder.create().texOffs(74, 21).addBox(-2.1F, -0.4F, -1.7F, 4.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.7519F, -0.0098F, 0.3382F, 0.0F, 0.0F));

		PartDefinition Leftfoot2 = Leftfoot.addOrReplaceChild("Leftfoot2", CubeListBuilder.create().texOffs(36, 52).addBox(-2.1F, -0.8F, -5.0F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4112F, -1.704F, -0.4122F, 0.0F, 0.0F));

		PartDefinition bone2 = Hips.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.8673F, -1.1095F, -2.2992F, -0.0524F, 0.0F, 0.1745F));

		PartDefinition cube_r484 = bone2.addOrReplaceChild("cube_r484", CubeListBuilder.create().texOffs(75, 104).addBox(-0.5F, -1.3F, 0.225F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-0.4334F, -0.1583F, -3.2993F, -0.5038F, -0.0862F, -0.4296F));

		PartDefinition cube_r485 = bone2.addOrReplaceChild("cube_r485", CubeListBuilder.create().texOffs(72, 96).addBox(-0.5F, -0.4F, -1.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1404F, 0.4121F, -3.6331F, -1.2456F, -0.0862F, -0.4296F));

		PartDefinition cube_r486 = bone2.addOrReplaceChild("cube_r486", CubeListBuilder.create().texOffs(115, 112).addBox(-0.5F, -1.975F, 1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F))
				.texOffs(92, 96).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.6623F, -1.0161F, -5.0253F, -1.071F, -0.0862F, -0.4296F));

		PartDefinition cube_r487 = bone2.addOrReplaceChild("cube_r487", CubeListBuilder.create().texOffs(120, 106).addBox(-1.8867F, 3.145F, -3.3704F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.1018F, -2.0144F, 0.3707F, -0.7656F, -0.0862F, -0.4296F));

		PartDefinition cube_r488 = bone2.addOrReplaceChild("cube_r488", CubeListBuilder.create().texOffs(19, 91).addBox(-1.8867F, -0.372F, -3.9967F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.007F))
				.texOffs(5, 112).addBox(-1.8867F, -0.372F, -4.5967F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.1018F, -2.0144F, 0.3707F, 0.0634F, -0.0862F, -0.4296F));

		PartDefinition cube_r489 = bone2.addOrReplaceChild("cube_r489", CubeListBuilder.create().texOffs(101, 19).addBox(-0.5F, -0.9F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.4176F, 0.406F, -1.873F, -0.2269F, -0.0349F, -0.4363F));

		PartDefinition cube_r490 = bone2.addOrReplaceChild("cube_r490", CubeListBuilder.create().texOffs(94, 40).addBox(0.0521F, -1.727F, 0.7966F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-1.7963F, -0.8345F, 2.3873F, -0.882F, 0.06F, -0.3845F));

		PartDefinition cube_r491 = bone2.addOrReplaceChild("cube_r491", CubeListBuilder.create().texOffs(74, 35).addBox(-0.5F, -3.1F, 1.275F, 1.0F, 4.0F, 3.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.5887F, 3.2056F, -0.0029F, 0.1134F, -0.0349F, 0.0F));

		PartDefinition cube_r492 = bone2.addOrReplaceChild("cube_r492", CubeListBuilder.create().texOffs(5, 96).addBox(-0.5F, -0.9692F, -0.6022F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.5235F, 3.7737F, -0.1364F, 0.4192F, -0.0212F, -0.0277F));

		PartDefinition cube_r493 = bone2.addOrReplaceChild("cube_r493", CubeListBuilder.create().texOffs(113, 100).addBox(-0.4999F, -1.938F, -1.0528F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F))
				.texOffs(113, 97).addBox(-0.4999F, -1.738F, -1.0528F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(1.0132F, 15.852F, 0.4092F, 1.7124F, -0.0059F, -0.1843F));

		PartDefinition cube_r494 = bone2.addOrReplaceChild("cube_r494", CubeListBuilder.create().texOffs(108, 20).addBox(-0.4999F, -1.2134F, -0.3087F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F))
				.texOffs(20, 108).addBox(-0.4999F, -1.2134F, -0.7087F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(1.0132F, 15.852F, 0.4092F, 2.0615F, -0.0059F, -0.1843F));

		PartDefinition cube_r495 = bone2.addOrReplaceChild("cube_r495", CubeListBuilder.create().texOffs(52, 109).addBox(-0.4999F, 0.4705F, -0.8187F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(1.0132F, 15.852F, 0.4092F, 2.236F, -0.0059F, -0.1843F));

		PartDefinition cube_r496 = bone2.addOrReplaceChild("cube_r496", CubeListBuilder.create().texOffs(0, 112).addBox(-0.4999F, 0.5474F, -0.4818F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(1.0132F, 15.852F, 0.4092F, 2.0964F, -0.0059F, -0.1843F));

		PartDefinition cube_r497 = bone2.addOrReplaceChild("cube_r497", CubeListBuilder.create().texOffs(106, 30).addBox(-0.376F, -1.9411F, -0.007F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.8832F, 15.8112F, 0.1551F, 2.3146F, -0.0059F, -0.1843F));

		PartDefinition cube_r498 = bone2.addOrReplaceChild("cube_r498", CubeListBuilder.create().texOffs(118, 35).addBox(-0.3227F, 2.269F, -6.5253F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(-0.4635F, 8.6875F, 0.1771F, 1.2273F, -0.0454F, -0.1788F));

		PartDefinition cube_r499 = bone2.addOrReplaceChild("cube_r499", CubeListBuilder.create().texOffs(108, 16).addBox(-0.3227F, 4.347F, -3.4469F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(-0.4635F, 8.6875F, 0.1771F, 0.4855F, -0.0454F, -0.1788F));

		PartDefinition cube_r500 = bone2.addOrReplaceChild("cube_r500", CubeListBuilder.create().texOffs(35, 112).addBox(-0.5F, -1.9F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.7276F, 14.0562F, -0.6989F, -0.1203F, 0.0172F, -0.1483F));

		PartDefinition cube_r501 = bone2.addOrReplaceChild("cube_r501", CubeListBuilder.create().texOffs(15, 102).addBox(-0.5F, -3.9F, -0.9F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(-0.0312F, 8.7697F, 1.0827F, -0.2512F, 0.0172F, -0.1483F));

		PartDefinition cube_r502 = bone2.addOrReplaceChild("cube_r502", CubeListBuilder.create().texOffs(10, 102).addBox(-0.5F, -3.9F, -0.9F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(-0.0312F, 8.7697F, 1.0827F, -0.0766F, 0.0172F, -0.1483F));

		PartDefinition cube_r503 = bone2.addOrReplaceChild("cube_r503", CubeListBuilder.create().texOffs(5, 102).addBox(-0.5F, -3.9F, -0.1F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.4672F, 12.2883F, -0.4829F, -0.2075F, 0.0172F, -0.1483F));

		PartDefinition cube_r504 = bone2.addOrReplaceChild("cube_r504", CubeListBuilder.create().texOffs(112, 4).addBox(-0.1003F, 5.3305F, -1.2655F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.4635F, 8.6875F, 0.1771F, 0.0543F, 0.0172F, -0.1483F));

		PartDefinition cube_r505 = bone2.addOrReplaceChild("cube_r505", CubeListBuilder.create().texOffs(110, 111).addBox(-0.6075F, -2.3466F, -2.6444F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.5601F, 5.6687F, 5.2694F, -0.0173F, -0.0328F, -0.0119F));

		PartDefinition cube_r506 = bone2.addOrReplaceChild("cube_r506", CubeListBuilder.create().texOffs(30, 109).addBox(-0.6075F, -2.1094F, -0.4956F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.5601F, 5.6687F, 5.2694F, 1.1172F, -0.0328F, -0.0119F));

		PartDefinition cube_r507 = bone2.addOrReplaceChild("cube_r507", CubeListBuilder.create().texOffs(118, 84).addBox(-0.6075F, -1.3899F, -0.2127F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.5601F, 5.6687F, 5.2694F, 0.9165F, -0.0328F, -0.0119F));

		PartDefinition cube_r508 = bone2.addOrReplaceChild("cube_r508", CubeListBuilder.create().texOffs(106, 90).addBox(-0.4844F, -2.0843F, -0.5809F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.4885F, 6.9816F, 6.9194F, -2.1739F, 0.0294F, -0.108F));

		PartDefinition cube_r509 = bone2.addOrReplaceChild("cube_r509", CubeListBuilder.create().texOffs(70, 106).addBox(-0.4844F, -2.6248F, -0.2464F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(-0.4885F, 6.9816F, 6.9194F, -1.7375F, 0.0294F, -0.108F));

		PartDefinition cube_r510 = bone2.addOrReplaceChild("cube_r510", CubeListBuilder.create().texOffs(20, 102).addBox(-0.4844F, -3.4526F, 0.9548F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(-0.4885F, 6.9816F, 6.9194F, -1.2139F, 0.0294F, -0.108F));

		PartDefinition cube_r511 = bone2.addOrReplaceChild("cube_r511", CubeListBuilder.create().texOffs(105, 80).addBox(-0.3336F, -0.4882F, 0.0361F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.4885F, 8.3816F, 6.9194F, -0.6538F, 0.0106F, -0.2124F));

		PartDefinition cube_r512 = bone2.addOrReplaceChild("cube_r512", CubeListBuilder.create().texOffs(105, 65).addBox(-0.3336F, -0.3333F, -0.7301F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(-0.4885F, 8.3816F, 6.9194F, -0.3484F, 0.0106F, -0.2124F));

		PartDefinition cube_r513 = bone2.addOrReplaceChild("cube_r513", CubeListBuilder.create().texOffs(108, 43).addBox(-0.4844F, -0.56F, -0.8097F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(-0.4885F, 6.9816F, 6.9194F, 0.0951F, 0.0294F, -0.108F));

		PartDefinition cube_r514 = bone2.addOrReplaceChild("cube_r514", CubeListBuilder.create().texOffs(115, 26).addBox(-0.4844F, 0.2386F, -1.0766F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(-0.4885F, 6.9816F, 6.9194F, 0.8805F, 0.0294F, -0.108F));

		PartDefinition cube_r515 = bone2.addOrReplaceChild("cube_r515", CubeListBuilder.create().texOffs(50, 92).addBox(-0.4844F, -3.7614F, -0.6766F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(-0.4885F, 6.9816F, 6.9194F, 0.8817F, 0.0295F, -0.0731F));

		PartDefinition cube_r516 = bone2.addOrReplaceChild("cube_r516", CubeListBuilder.create().texOffs(104, 53).addBox(-0.4844F, -1.745F, -0.4987F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.4885F, 6.9816F, 6.9194F, 0.7944F, 0.0295F, -0.0731F));

		PartDefinition cube_r517 = bone2.addOrReplaceChild("cube_r517", CubeListBuilder.create().texOffs(95, 111).addBox(-0.6176F, -3.5094F, -0.4933F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(-0.4885F, 6.9816F, 6.9194F, 0.7943F, -0.0328F, -0.0119F));

		PartDefinition cube_r518 = bone2.addOrReplaceChild("cube_r518", CubeListBuilder.create().texOffs(115, 106).addBox(-0.5F, -0.1488F, -0.5467F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.648F, 3.9866F, 4.2574F, 0.5063F, -0.0341F, -0.0076F));

		PartDefinition cube_r519 = bone2.addOrReplaceChild("cube_r519", CubeListBuilder.create().texOffs(108, 103).addBox(-0.5F, -1.854F, -0.515F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.648F, 3.9866F, 4.2574F, 0.3317F, -0.0341F, -0.0076F));

		PartDefinition cube_r520 = bone2.addOrReplaceChild("cube_r520", CubeListBuilder.create().texOffs(52, 67).addBox(-0.5F, -0.6F, 2.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.514F, 3.365F, -2.1428F, 0.1137F, -0.0302F, -0.0175F));

		PartDefinition cube_r521 = bone2.addOrReplaceChild("cube_r521", CubeListBuilder.create().texOffs(49, 75).addBox(-0.5F, -2.85F, -0.25F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5639F, 2.8966F, -0.7132F, 0.0262F, -0.0349F, 0.0F));

		PartDefinition cube_r522 = bone2.addOrReplaceChild("cube_r522", CubeListBuilder.create().texOffs(83, 49).addBox(-1.8867F, -0.1647F, -2.023F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1018F, -2.0144F, 0.3707F, -0.0413F, -0.0862F, -0.4296F));

		PartDefinition cube_r523 = bone2.addOrReplaceChild("cube_r523", CubeListBuilder.create().texOffs(82, 87).addBox(0.0731F, -2.1994F, -1.4234F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-1.7963F, -0.8345F, 2.3873F, 1.7011F, 0.06F, -0.3845F));

		PartDefinition cube_r524 = bone2.addOrReplaceChild("cube_r524", CubeListBuilder.create().texOffs(37, 102).addBox(0.0731F, 0.8609F, -0.8034F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.7963F, -0.8345F, 2.3873F, 1.6138F, 0.06F, -0.3845F));

		PartDefinition cube_r525 = bone2.addOrReplaceChild("cube_r525", CubeListBuilder.create().texOffs(101, 44).addBox(-0.9997F, -1.1162F, 0.002F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-0.1018F, 0.0856F, 0.3707F, 0.1309F, -0.0349F, -0.4363F));

		PartDefinition cube_r526 = bone2.addOrReplaceChild("cube_r526", CubeListBuilder.create().texOffs(26, 67).addBox(0.0731F, -0.4622F, -1.9652F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-1.7963F, -0.8345F, 2.3873F, 0.1215F, 0.06F, -0.3845F));

		PartDefinition cube_r527 = bone2.addOrReplaceChild("cube_r527", CubeListBuilder.create().texOffs(99, 49).addBox(0.0731F, -1.3388F, 2.7115F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-1.7963F, -0.8345F, 2.3873F, -0.1839F, 0.06F, -0.3845F));

		PartDefinition cube_r528 = bone2.addOrReplaceChild("cube_r528", CubeListBuilder.create().texOffs(63, 85).addBox(-0.9997F, -2.0682F, -0.0642F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.1018F, 0.0856F, 0.3707F, 0.0F, -0.0349F, -0.4363F));

		PartDefinition bone3 = Hips.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.8673F, -1.1095F, -2.2992F, -0.0524F, 0.0F, -0.1745F));

		PartDefinition cube_r529 = bone3.addOrReplaceChild("cube_r529", CubeListBuilder.create().texOffs(75, 104).mirror().addBox(-0.5F, -1.3F, 0.225F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(0.4334F, -0.1583F, -3.2993F, -0.5038F, 0.0862F, 0.4296F));

		PartDefinition cube_r530 = bone3.addOrReplaceChild("cube_r530", CubeListBuilder.create().texOffs(72, 96).mirror().addBox(-0.5F, -0.4F, -1.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1404F, 0.4121F, -3.6331F, -1.2456F, 0.0862F, 0.4296F));

		PartDefinition cube_r531 = bone3.addOrReplaceChild("cube_r531", CubeListBuilder.create().texOffs(115, 112).mirror().addBox(-0.5F, -1.975F, 1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false)
				.texOffs(92, 96).mirror().addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(0.6623F, -1.0161F, -5.0253F, -1.071F, 0.0862F, 0.4296F));

		PartDefinition cube_r532 = bone3.addOrReplaceChild("cube_r532", CubeListBuilder.create().texOffs(120, 106).mirror().addBox(0.8867F, 3.145F, -3.3704F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.1018F, -2.0144F, 0.3707F, -0.7656F, 0.0862F, 0.4296F));

		PartDefinition cube_r533 = bone3.addOrReplaceChild("cube_r533", CubeListBuilder.create().texOffs(19, 91).mirror().addBox(0.8867F, -0.372F, -3.9967F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.007F)).mirror(false)
				.texOffs(5, 112).mirror().addBox(0.8867F, -0.372F, -4.5967F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(0.1018F, -2.0144F, 0.3707F, 0.0634F, 0.0862F, 0.4296F));

		PartDefinition cube_r534 = bone3.addOrReplaceChild("cube_r534", CubeListBuilder.create().texOffs(101, 19).mirror().addBox(-0.5F, -0.9F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.4176F, 0.406F, -1.873F, -0.2269F, 0.0349F, 0.4363F));

		PartDefinition cube_r535 = bone3.addOrReplaceChild("cube_r535", CubeListBuilder.create().texOffs(94, 40).mirror().addBox(-1.0521F, -1.727F, 0.7966F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(1.7963F, -0.8345F, 2.3873F, -0.882F, -0.06F, 0.3845F));

		PartDefinition cube_r536 = bone3.addOrReplaceChild("cube_r536", CubeListBuilder.create().texOffs(74, 35).mirror().addBox(-0.5F, -3.1F, 1.275F, 1.0F, 4.0F, 3.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.5887F, 3.2056F, -0.0029F, 0.1134F, 0.0349F, 0.0F));

		PartDefinition cube_r537 = bone3.addOrReplaceChild("cube_r537", CubeListBuilder.create().texOffs(5, 96).mirror().addBox(-0.5F, -0.9692F, -0.6022F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.5235F, 3.7737F, -0.1364F, 0.4192F, 0.0212F, 0.0277F));

		PartDefinition cube_r538 = bone3.addOrReplaceChild("cube_r538", CubeListBuilder.create().texOffs(113, 100).mirror().addBox(-0.5001F, -1.938F, -1.0528F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false)
				.texOffs(113, 97).mirror().addBox(-0.5001F, -1.738F, -1.0528F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-1.0132F, 15.852F, 0.4092F, 1.7124F, 0.0059F, 0.1843F));

		PartDefinition cube_r539 = bone3.addOrReplaceChild("cube_r539", CubeListBuilder.create().texOffs(108, 20).mirror().addBox(-0.5001F, -1.2134F, -0.3087F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false)
				.texOffs(20, 108).mirror().addBox(-0.5001F, -1.2134F, -0.7087F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-1.0132F, 15.852F, 0.4092F, 2.0615F, 0.0059F, 0.1843F));

		PartDefinition cube_r540 = bone3.addOrReplaceChild("cube_r540", CubeListBuilder.create().texOffs(52, 109).mirror().addBox(-0.5001F, 0.4705F, -0.8187F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(-1.0132F, 15.852F, 0.4092F, 2.236F, 0.0059F, 0.1843F));

		PartDefinition cube_r541 = bone3.addOrReplaceChild("cube_r541", CubeListBuilder.create().texOffs(0, 112).mirror().addBox(-0.5001F, 0.5474F, -0.4818F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-1.0132F, 15.852F, 0.4092F, 2.0964F, 0.0059F, 0.1843F));

		PartDefinition cube_r542 = bone3.addOrReplaceChild("cube_r542", CubeListBuilder.create().texOffs(106, 30).mirror().addBox(-0.624F, -1.9411F, -0.007F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.8832F, 15.8112F, 0.1551F, 2.3146F, 0.0059F, 0.1843F));

		PartDefinition cube_r543 = bone3.addOrReplaceChild("cube_r543", CubeListBuilder.create().texOffs(118, 35).mirror().addBox(-0.6773F, 2.269F, -6.5253F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.4635F, 8.6875F, 0.1771F, 1.2273F, 0.0454F, 0.1788F));

		PartDefinition cube_r544 = bone3.addOrReplaceChild("cube_r544", CubeListBuilder.create().texOffs(108, 16).mirror().addBox(-0.6773F, 4.347F, -3.4469F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(0.4635F, 8.6875F, 0.1771F, 0.4855F, 0.0454F, 0.1788F));

		PartDefinition cube_r545 = bone3.addOrReplaceChild("cube_r545", CubeListBuilder.create().texOffs(35, 112).mirror().addBox(-0.5F, -1.9F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.7276F, 14.0562F, -0.6989F, -0.1203F, -0.0172F, 0.1483F));

		PartDefinition cube_r546 = bone3.addOrReplaceChild("cube_r546", CubeListBuilder.create().texOffs(15, 102).mirror().addBox(-0.5F, -3.9F, -0.9F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0312F, 8.7697F, 1.0827F, -0.2512F, -0.0172F, 0.1483F));

		PartDefinition cube_r547 = bone3.addOrReplaceChild("cube_r547", CubeListBuilder.create().texOffs(10, 102).mirror().addBox(-0.5F, -3.9F, -0.9F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(0.0312F, 8.7697F, 1.0827F, -0.0766F, -0.0172F, 0.1483F));

		PartDefinition cube_r548 = bone3.addOrReplaceChild("cube_r548", CubeListBuilder.create().texOffs(5, 102).mirror().addBox(-0.5F, -3.9F, -0.1F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.4672F, 12.2883F, -0.4829F, -0.2075F, -0.0172F, 0.1483F));

		PartDefinition cube_r549 = bone3.addOrReplaceChild("cube_r549", CubeListBuilder.create().texOffs(112, 4).mirror().addBox(-0.8997F, 5.3305F, -1.2655F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.4635F, 8.6875F, 0.1771F, 0.0543F, -0.0172F, 0.1483F));

		PartDefinition cube_r550 = bone3.addOrReplaceChild("cube_r550", CubeListBuilder.create().texOffs(110, 111).mirror().addBox(-0.3925F, -2.3466F, -2.6444F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(0.5601F, 5.6687F, 5.2694F, -0.0173F, 0.0328F, 0.0119F));

		PartDefinition cube_r551 = bone3.addOrReplaceChild("cube_r551", CubeListBuilder.create().texOffs(30, 109).mirror().addBox(-0.3925F, -2.1094F, -0.4956F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.5601F, 5.6687F, 5.2694F, 1.1172F, 0.0328F, 0.0119F));

		PartDefinition cube_r552 = bone3.addOrReplaceChild("cube_r552", CubeListBuilder.create().texOffs(118, 84).mirror().addBox(-0.3925F, -1.3899F, -0.2127F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.5601F, 5.6687F, 5.2694F, 0.9165F, 0.0328F, 0.0119F));

		PartDefinition cube_r553 = bone3.addOrReplaceChild("cube_r553", CubeListBuilder.create().texOffs(106, 90).mirror().addBox(-0.5156F, -2.0843F, -0.5809F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.4885F, 6.9816F, 6.9194F, -2.1739F, -0.0294F, 0.108F));

		PartDefinition cube_r554 = bone3.addOrReplaceChild("cube_r554", CubeListBuilder.create().texOffs(70, 106).mirror().addBox(-0.5156F, -2.6248F, -0.2464F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.4885F, 6.9816F, 6.9194F, -1.7375F, -0.0294F, 0.108F));

		PartDefinition cube_r555 = bone3.addOrReplaceChild("cube_r555", CubeListBuilder.create().texOffs(20, 102).mirror().addBox(-0.5156F, -3.4526F, 0.9548F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(0.4885F, 6.9816F, 6.9194F, -1.2139F, -0.0294F, 0.108F));

		PartDefinition cube_r556 = bone3.addOrReplaceChild("cube_r556", CubeListBuilder.create().texOffs(105, 80).mirror().addBox(-0.6664F, -0.4882F, 0.0361F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.4885F, 8.3816F, 6.9194F, -0.6538F, -0.0106F, 0.2124F));

		PartDefinition cube_r557 = bone3.addOrReplaceChild("cube_r557", CubeListBuilder.create().texOffs(105, 65).mirror().addBox(-0.6664F, -0.3333F, -0.7301F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.4885F, 8.3816F, 6.9194F, -0.3484F, -0.0106F, 0.2124F));

		PartDefinition cube_r558 = bone3.addOrReplaceChild("cube_r558", CubeListBuilder.create().texOffs(108, 43).mirror().addBox(-0.5156F, -0.56F, -0.8097F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(0.4885F, 6.9816F, 6.9194F, 0.0951F, -0.0294F, 0.108F));

		PartDefinition cube_r559 = bone3.addOrReplaceChild("cube_r559", CubeListBuilder.create().texOffs(115, 26).mirror().addBox(-0.5156F, 0.2386F, -1.0766F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(0.4885F, 6.9816F, 6.9194F, 0.8805F, -0.0294F, 0.108F));

		PartDefinition cube_r560 = bone3.addOrReplaceChild("cube_r560", CubeListBuilder.create().texOffs(50, 92).mirror().addBox(-0.5156F, -3.7614F, -0.6766F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(0.4885F, 6.9816F, 6.9194F, 0.8817F, -0.0295F, 0.0731F));

		PartDefinition cube_r561 = bone3.addOrReplaceChild("cube_r561", CubeListBuilder.create().texOffs(104, 53).mirror().addBox(-0.5156F, -1.745F, -0.4987F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.4885F, 6.9816F, 6.9194F, 0.7944F, -0.0295F, 0.0731F));

		PartDefinition cube_r562 = bone3.addOrReplaceChild("cube_r562", CubeListBuilder.create().texOffs(95, 111).mirror().addBox(-0.3824F, -3.5094F, -0.4933F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.4885F, 6.9816F, 6.9194F, 0.7943F, 0.0328F, 0.0119F));

		PartDefinition cube_r563 = bone3.addOrReplaceChild("cube_r563", CubeListBuilder.create().texOffs(115, 106).mirror().addBox(-0.5F, -0.1488F, -0.5467F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(0.648F, 3.9866F, 4.2574F, 0.5063F, 0.0341F, 0.0076F));

		PartDefinition cube_r564 = bone3.addOrReplaceChild("cube_r564", CubeListBuilder.create().texOffs(108, 103).mirror().addBox(-0.5F, -1.854F, -0.515F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.648F, 3.9866F, 4.2574F, 0.3317F, 0.0341F, 0.0076F));

		PartDefinition cube_r565 = bone3.addOrReplaceChild("cube_r565", CubeListBuilder.create().texOffs(52, 67).mirror().addBox(-0.5F, -0.6F, 2.0F, 1.0F, 3.0F, 4.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(0.514F, 3.365F, -2.1428F, 0.1137F, 0.0302F, 0.0175F));

		PartDefinition cube_r566 = bone3.addOrReplaceChild("cube_r566", CubeListBuilder.create().texOffs(49, 75).mirror().addBox(-0.5F, -2.85F, -0.25F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5639F, 2.8966F, -0.7132F, 0.0262F, 0.0349F, 0.0F));

		PartDefinition cube_r567 = bone3.addOrReplaceChild("cube_r567", CubeListBuilder.create().texOffs(83, 49).mirror().addBox(0.8867F, -0.1647F, -2.023F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1018F, -2.0144F, 0.3707F, -0.0413F, 0.0862F, 0.4296F));

		PartDefinition cube_r568 = bone3.addOrReplaceChild("cube_r568", CubeListBuilder.create().texOffs(82, 87).mirror().addBox(-1.0731F, -2.1994F, -1.4234F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(1.7963F, -0.8345F, 2.3873F, 1.7011F, -0.06F, 0.3845F));

		PartDefinition cube_r569 = bone3.addOrReplaceChild("cube_r569", CubeListBuilder.create().texOffs(37, 102).mirror().addBox(-1.0731F, 0.8609F, -0.8034F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.7963F, -0.8345F, 2.3873F, 1.6138F, -0.06F, 0.3845F));

		PartDefinition cube_r570 = bone3.addOrReplaceChild("cube_r570", CubeListBuilder.create().texOffs(101, 44).mirror().addBox(-0.0003F, -1.1162F, 0.002F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(0.1018F, 0.0856F, 0.3707F, 0.1309F, 0.0349F, 0.4363F));

		PartDefinition cube_r571 = bone3.addOrReplaceChild("cube_r571", CubeListBuilder.create().texOffs(26, 67).mirror().addBox(-1.0731F, -0.4622F, -1.9652F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(1.7963F, -0.8345F, 2.3873F, 0.1215F, -0.06F, 0.3845F));

		PartDefinition cube_r572 = bone3.addOrReplaceChild("cube_r572", CubeListBuilder.create().texOffs(99, 49).mirror().addBox(-1.0731F, -1.3388F, 2.7115F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(1.7963F, -0.8345F, 2.3873F, -0.1839F, -0.06F, 0.3845F));

		PartDefinition cube_r573 = bone3.addOrReplaceChild("cube_r573", CubeListBuilder.create().texOffs(63, 85).mirror().addBox(-0.0003F, -2.0682F, -0.0642F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(0.1018F, 0.0856F, 0.3707F, 0.0F, 0.0349F, 0.4363F));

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