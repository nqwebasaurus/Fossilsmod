package fossils.fossils.client.blockentity.model.incisivosaurus;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class IncisivosaurusFossilModel extends SkullModelBase {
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
	private final ModelPart neck7;
	private final ModelPart neck4;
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

	public IncisivosaurusFossilModel(ModelPart root) {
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
		this.neck7 = this.neck3.getChild("neck7");
		this.neck4 = this.neck7.getChild("neck4");
		this.Head = this.neck4.getChild("Head");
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

		PartDefinition root = fossil.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, -32.0F, 12.0F));

		PartDefinition Hips = root.addOrReplaceChild("Hips", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -6.4755F, -7.579F, -0.1859F, 0.0F, 0.0F));

		PartDefinition cube_r1 = Hips.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(35, 93).addBox(0.0F, -1.915F, 1.949F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(32, 93).addBox(0.0F, -2.015F, -0.051F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8298F, 1.0353F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r2 = Hips.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(70, 87).addBox(0.0F, -2.1F, 0.0F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8556F, -1.0156F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r3 = Hips.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(79, 86).addBox(0.0F, -5.1F, -3.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(0, 0).addBox(-0.5F, -2.8F, -4.5F, 1.0F, 1.0F, 9.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 1.9702F, 0.4353F, -0.0175F, 0.0F, 0.0F));

		PartDefinition Bodymiddle = Hips.addOrReplaceChild("Bodymiddle", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.01F, -0.3678F, -3.6167F, -0.0728F, -0.1306F, 0.0095F));

		PartDefinition cube_r4 = Bodymiddle.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(75, 74).mirror().addBox(-4.2375F, -1.8712F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0568F, -2.9079F, -0.0021F, 0.2167F, -1.5003F));

		PartDefinition cube_r5 = Bodymiddle.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(76, 8).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0568F, -2.9079F, 0.1111F, 0.1865F, -0.9486F));

		PartDefinition cube_r6 = Bodymiddle.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(93, 10).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0568F, -2.9079F, 0.1773F, 0.0927F, -0.482F));

		PartDefinition cube_r7 = Bodymiddle.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(93, 12).mirror().addBox(-1.8817F, -0.4515F, -0.5598F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0568F, -0.8079F, 0.012F, 0.1541F, -1.237F));

		PartDefinition cube_r8 = Bodymiddle.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(93, 14).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0568F, -0.8079F, 0.075F, 0.1081F, -0.7638F));

		PartDefinition cube_r9 = Bodymiddle.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(93, 14).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0568F, -0.8079F, 0.075F, -0.1081F, 0.7638F));

		PartDefinition cube_r10 = Bodymiddle.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(93, 12).addBox(0.8817F, -0.4515F, -0.5598F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0568F, -0.8079F, 0.012F, -0.1541F, 1.237F));

		PartDefinition cube_r11 = Bodymiddle.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(93, 10).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0568F, -2.9079F, 0.1773F, -0.0927F, 0.482F));

		PartDefinition cube_r12 = Bodymiddle.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(76, 8).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0568F, -2.9079F, 0.1111F, -0.1865F, 0.9486F));

		PartDefinition cube_r13 = Bodymiddle.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(75, 74).addBox(2.2375F, -1.8712F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0568F, -2.9079F, -0.0021F, -0.2167F, 1.5003F));

		PartDefinition cube_r14 = Bodymiddle.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(30, 50).addBox(-0.49F, -2.5F, 2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.1892F, -5.8242F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r15 = Bodymiddle.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(10, 86).addBox(0.01F, -2.4092F, -0.1729F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4961F, -1.2479F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r16 = Bodymiddle.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(83, 85).addBox(0.01F, -2.1814F, -0.0939F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5386F, -3.357F, 0.0436F, 0.0F, 0.0F));

		PartDefinition body = Bodymiddle.addOrReplaceChild("body", CubeListBuilder.create().texOffs(83, 41).addBox(0.01F, -2.5793F, -2.0269F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0392F, -3.4242F, 0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r17 = body.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(0, 18).addBox(-2.0F, -3.0F, 7.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.002F))
				.texOffs(0, 18).addBox(-2.0F, -3.0F, 5.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(0, 18).addBox(-2.0F, -3.0F, 0.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 11.3632F, -4.4915F, -0.2531F, 0.0F, 0.0F));

		PartDefinition cube_r18 = body.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(44, 30).mirror().addBox(-6.2375F, -1.8712F, -0.5598F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.3837F, 0.0097F, 0.3734F, -1.4968F));

		PartDefinition cube_r19 = body.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(73, 35).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.3837F, 0.2071F, 0.3131F, -0.9248F));

		PartDefinition cube_r20 = body.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(88, 91).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.3837F, 0.3183F, 0.1644F, -0.4639F));

		PartDefinition cube_r21 = body.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(62, 28).mirror().addBox(-5.2375F, -1.8712F, -0.5598F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.4838F, 0.0056F, 0.3212F, -1.4982F));

		PartDefinition cube_r22 = body.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(76, 10).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.4838F, 0.1744F, 0.2711F, -0.9342F));

		PartDefinition cube_r23 = body.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(90, 77).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.4838F, 0.271F, 0.1408F, -0.4711F));

		PartDefinition cube_r24 = body.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(90, 77).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.4838F, 0.271F, -0.1408F, 0.4711F));

		PartDefinition cube_r25 = body.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(76, 10).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.4838F, 0.1744F, -0.2711F, 0.9342F));

		PartDefinition cube_r26 = body.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(62, 28).addBox(2.2375F, -1.8712F, -0.5598F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.4838F, 0.0056F, -0.3212F, 1.4982F));

		PartDefinition cube_r27 = body.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(88, 91).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.3837F, 0.3183F, -0.1644F, 0.4639F));

		PartDefinition cube_r28 = body.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(73, 35).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.3837F, 0.2071F, -0.3131F, 0.9248F));

		PartDefinition cube_r29 = body.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(44, 30).addBox(2.2375F, -1.8712F, -0.5598F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.3837F, 0.0097F, -0.3734F, 1.4968F));

		PartDefinition cube_r30 = body.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(31, 33).addBox(-0.49F, -2.5F, -1.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.15F, -2.4F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r31 = body.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(65, 82).addBox(0.01F, -2.1461F, -0.023F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2F, -4.0F, 0.0175F, 0.0F, 0.0F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1981F, -3.9083F, 0.0561F, 0.0851F, 0.0193F));

		PartDefinition cube_r32 = body2.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(19, 16).mirror().addBox(-10.2375F, -1.8712F, -0.5598F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.3838F, -0.0058F, 0.3222F, -1.4506F));

		PartDefinition cube_r33 = body2.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(73, 37).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.3838F, 0.1655F, 0.2778F, -0.8854F));

		PartDefinition cube_r34 = body2.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(91, 88).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.104F, -3.3838F, 0.2662F, 0.1506F, -0.4205F));

		PartDefinition cube_r35 = body2.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(26, 12).mirror().addBox(-9.2375F, -1.8712F, -0.5598F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.3838F, -0.0229F, 0.3072F, -1.4405F));

		PartDefinition cube_r36 = body2.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(55, 30).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.3838F, 0.2447F, 0.1569F, -0.4084F));

		PartDefinition cube_r37 = body2.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(71, 28).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.004F, -1.3838F, 0.1428F, 0.2739F, -0.8762F));

		PartDefinition cube_r38 = body2.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(71, 28).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.3838F, 0.1428F, -0.2739F, 0.8762F));

		PartDefinition cube_r39 = body2.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(55, 30).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.3838F, 0.2447F, -0.1569F, 0.4084F));

		PartDefinition cube_r40 = body2.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(26, 12).addBox(2.2375F, -1.8712F, -0.5598F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.004F, -1.3838F, -0.0229F, -0.3072F, 1.4405F));

		PartDefinition cube_r41 = body2.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(91, 88).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.3838F, 0.2662F, -0.1506F, 0.4205F));

		PartDefinition cube_r42 = body2.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(73, 37).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.3838F, 0.1655F, -0.2778F, 0.8854F));

		PartDefinition cube_r43 = body2.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(19, 16).addBox(2.2375F, -1.8712F, -0.5598F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.104F, -3.3838F, -0.0058F, -0.3222F, 1.4506F));

		PartDefinition cube_r44 = body2.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(33, 26).addBox(-0.49F, -2.5F, -1.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.15F, -2.4F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r45 = body2.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(20, 91).addBox(0.01F, -2.0513F, -0.0922F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.328F, -1.9347F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r46 = body2.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(17, 18).addBox(-2.0F, -2.9387F, 0.0456F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 9.5352F, -4.8333F, -0.3927F, 0.0F, 0.0F));

		PartDefinition cube_r47 = body2.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(92, 49).addBox(0.01F, -2.4F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.1535F, -3.5038F, 0.0698F, 0.0F, 0.0F));

		PartDefinition Bodyfront = body2.addOrReplaceChild("Bodyfront", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0679F, -4.0053F, 0.002F, 0.0872F, 0.0438F));

		PartDefinition cube_r48 = Bodyfront.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(93, 6).addBox(0.01F, -1.7818F, -0.0391F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2872F, -1.9452F, 0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r49 = Bodyfront.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(70, 92).addBox(0.01F, -1.7018F, -0.0314F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0872F, -3.9452F, 0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r50 = Bodyfront.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(43, 13).mirror().addBox(-4.3304F, -1.3828F, -0.6382F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.2811F, 8.747F, -2.2945F, 0.1308F, 1.0392F, 0.1378F));

		PartDefinition cube_r51 = Bodyfront.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(60, 34).mirror().addBox(-2.8063F, -1.3466F, -0.7296F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.2811F, 8.747F, -2.2945F, 0.2908F, 0.6336F, 0.4595F));

		PartDefinition cube_r52 = Bodyfront.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(34, 24).mirror().addBox(-5.6559F, -1.3755F, -0.5917F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.1577F, 8.9316F, -2.6079F, 0.1002F, 1.2257F, 0.0973F));

		PartDefinition cube_r53 = Bodyfront.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(75, 70).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.154F, -1.4838F, 0.1895F, 0.3095F, -0.8434F));

		PartDefinition cube_r54 = Bodyfront.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(26, 14).mirror().addBox(-9.2375F, -1.8712F, -0.5598F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.154F, -1.4838F, -0.0033F, 0.3613F, -1.4147F));

		PartDefinition cube_r55 = Bodyfront.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(92, 71).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.154F, -1.4838F, 0.3015F, 0.1686F, -0.3799F));

		PartDefinition cube_r56 = Bodyfront.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(38, 16).mirror().addBox(-8.2375F, -1.8712F, -0.5598F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.329F, -3.5088F, 0.0272F, 0.3969F, -1.4695F));

		PartDefinition cube_r57 = Bodyfront.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(75, 72).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.329F, -3.5088F, 0.2349F, 0.324F, -0.8954F));

		PartDefinition cube_r58 = Bodyfront.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(93, 0).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.329F, -3.5088F, 0.3472F, 0.1625F, -0.4384F));

		PartDefinition cube_r59 = Bodyfront.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(93, 0).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.329F, -3.5088F, 0.3472F, -0.1625F, 0.4384F));

		PartDefinition cube_r60 = Bodyfront.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(75, 72).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.329F, -3.5088F, 0.2349F, -0.324F, 0.8954F));

		PartDefinition cube_r61 = Bodyfront.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(38, 16).addBox(2.2375F, -1.8712F, -0.5598F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.329F, -3.5088F, 0.0272F, -0.3969F, 1.4695F));

		PartDefinition cube_r62 = Bodyfront.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(92, 71).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.154F, -1.4838F, 0.3015F, -0.1686F, 0.3799F));

		PartDefinition cube_r63 = Bodyfront.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(26, 14).addBox(2.2375F, -1.8712F, -0.5598F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.154F, -1.4838F, -0.0033F, -0.3613F, 1.4147F));

		PartDefinition cube_r64 = Bodyfront.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(75, 70).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.154F, -1.4838F, 0.1895F, -0.3095F, 0.8434F));

		PartDefinition cube_r65 = Bodyfront.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(34, 24).addBox(-0.3441F, -1.3755F, -0.5917F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1777F, 8.9316F, -2.6079F, 0.1002F, -1.2257F, -0.0973F));

		PartDefinition cube_r66 = Bodyfront.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(60, 34).addBox(-0.1937F, -1.3466F, -0.7296F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3011F, 8.747F, -2.2945F, 0.2908F, -0.6336F, -0.4595F));

		PartDefinition cube_r67 = Bodyfront.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(43, 13).addBox(-0.6696F, -1.3828F, -0.6382F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.3011F, 8.747F, -2.2945F, 0.1308F, -1.0392F, -0.1378F));

		PartDefinition cube_r68 = Bodyfront.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(0, 26).addBox(-0.49F, -0.75F, -4.8F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.4128F, -0.1452F, 0.0524F, 0.0F, 0.0F));

		PartDefinition Neckbase = Bodyfront.addOrReplaceChild("Neckbase", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.3433F, -5.038F, 0.2276F, 0.0F, 0.0F));

		PartDefinition cube_r69 = Neckbase.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(92, 67).addBox(0.01F, -1.45F, -0.8F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4338F, -0.093F, -0.2712F, 0.0F, 0.0F));

		PartDefinition cube_r70 = Neckbase.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(65, 56).mirror().addBox(-0.198F, -2.1724F, -0.9141F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(-0.99F, 9.0652F, -0.2576F, -0.6007F, -0.2175F, 0.1468F));

		PartDefinition cube_r71 = Neckbase.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(49, 23).mirror().addBox(-6.2375F, -1.8712F, -0.5599F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.2017F, -0.4429F, 0.1562F, 0.3073F, -1.5244F));

		PartDefinition cube_r72 = Neckbase.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(73, 68).mirror().addBox(-2.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.2017F, -0.4429F, 0.2919F, 0.184F, -0.9805F));

		PartDefinition cube_r73 = Neckbase.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(93, 16).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.2017F, -0.4429F, 0.336F, 0.0124F, -0.5389F));

		PartDefinition cube_r74 = Neckbase.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(93, 16).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.2017F, -0.4429F, 0.336F, -0.0124F, 0.5389F));

		PartDefinition cube_r75 = Neckbase.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(73, 68).addBox(0.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.2017F, -0.4429F, 0.2919F, -0.184F, 0.9805F));

		PartDefinition cube_r76 = Neckbase.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(49, 23).addBox(2.2375F, -1.8712F, -0.5599F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.2017F, -0.4429F, 0.1562F, -0.3073F, 1.5244F));

		PartDefinition cube_r77 = Neckbase.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(65, 56).addBox(-0.802F, -2.1724F, -0.9141F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(1.01F, 9.0652F, -0.2576F, -0.6007F, 0.2175F, -0.1468F));

		PartDefinition cube_r78 = Neckbase.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(51, 32).addBox(-1.0F, -2.1724F, -0.7652F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 9.0652F, -0.2576F, -0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r79 = Neckbase.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(23, 39).addBox(-1.0F, -2.0217F, -0.9571F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 7.0002F, -2.4337F, -0.7592F, 0.0F, 0.0F));

		PartDefinition cube_r80 = Neckbase.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(34, 39).addBox(-1.0F, -4.5891F, -0.4826F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 4.4622F, -6.6583F, -1.2217F, 0.0F, 0.0F));

		PartDefinition cube_r81 = Neckbase.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(65, 52).addBox(-0.49F, -1.0987F, 3.4368F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2314F, -5.2422F, -0.1745F, 0.0F, 0.0F));

		PartDefinition neck = Neckbase.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1239F, -1.8591F, -0.4447F, 0.3035F, 0.0797F));

		PartDefinition cube_r82 = neck.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(56, 12).addBox(0.01F, -1.082F, -0.1524F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, -0.8598F, -3.8812F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r83 = neck.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(92, 53).addBox(0.01F, -1.782F, -1.2524F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, -0.2172F, -0.6879F, 0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r84 = neck.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(30, 55).mirror().addBox(-0.0056F, -0.5394F, -0.0594F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.1036F, -3.8816F, -0.3664F, -0.1739F, -0.0076F));

		PartDefinition cube_r85 = neck.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(37, 55).mirror().addBox(-0.0056F, -0.5394F, -0.0594F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.0851F, -1.8967F, -0.3221F, -0.1304F, -0.0115F));

		PartDefinition cube_r86 = neck.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(37, 55).addBox(0.0056F, -0.5394F, -0.0594F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.0851F, -1.8967F, -0.3221F, 0.1304F, 0.0115F));

		PartDefinition cube_r87 = neck.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(30, 55).addBox(0.0056F, -0.5394F, -0.0594F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.1036F, -3.8816F, -0.3664F, 0.1739F, 0.0076F));

		PartDefinition cube_r88 = neck.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(34, 18).addBox(-0.49F, -0.682F, -3.2524F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, -0.2172F, -0.6879F, -0.0175F, 0.0F, 0.0F));

		PartDefinition Neckmiddle = neck.addOrReplaceChild("Neckmiddle", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.3382F, -3.6728F, -0.3786F, 0.1822F, 0.12F));

		PartDefinition cube_r89 = Neckmiddle.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(15, 72).addBox(0.01F, -1.3828F, -1.4025F, 0.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F))
				.texOffs(50, 0).addBox(-0.49F, -0.6829F, -2.4025F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 0.2422F, -0.585F, 0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r90 = Neckmiddle.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(73, 39).mirror().addBox(0.0152F, -0.4037F, 0.0518F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.6443F, -2.2072F, 0.0007F, -0.1304F, -0.0115F));

		PartDefinition cube_r91 = Neckmiddle.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(73, 39).addBox(-0.0152F, -0.4037F, 0.0518F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.6443F, -2.2072F, 0.0007F, 0.1304F, 0.0115F));

		PartDefinition neck2 = Neckmiddle.addOrReplaceChild("neck2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.0199F, -2.8452F, -0.5271F, 0.116F, -0.0607F));

		PartDefinition cube_r92 = neck2.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(54, 79).addBox(0.0F, -0.425F, 0.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 0.3037F, -0.9934F, 0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r93 = neck2.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(60, 20).addBox(-0.49F, -0.6F, -2.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, 0.1175F, 1.0228F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r94 = neck2.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(43, 73).mirror().addBox(0.0233F, -0.7767F, 0.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 1.3898F, -0.6644F, 0.3149F, -0.1304F, -0.0115F));

		PartDefinition cube_r95 = neck2.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(43, 73).addBox(-0.0233F, -0.7767F, 0.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 1.3898F, -0.6644F, 0.3149F, 0.1304F, 0.0115F));

		PartDefinition neck5 = neck2.addOrReplaceChild("neck5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.7037F, -1.3751F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r96 = neck5.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(93, 57).addBox(0.0F, -0.425F, 1.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.014F, -0.2033F, -2.0935F, 0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r97 = neck5.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(60, 30).addBox(-0.49F, -0.6F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.004F, -0.3895F, -0.0772F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r98 = neck5.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(73, 43).mirror().addBox(0.0233F, -0.9767F, 1.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.494F, 0.8828F, -1.7644F, 0.3149F, -0.1304F, -0.0115F));

		PartDefinition cube_r99 = neck5.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(73, 43).addBox(-0.0233F, -0.9767F, 1.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.514F, 0.8828F, -1.7644F, 0.3149F, 0.1304F, 0.0115F));

		PartDefinition neck6 = neck5.addOrReplaceChild("neck6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.725F, -1.575F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r100 = neck6.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(93, 60).addBox(0.0F, -0.525F, 0.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.014F, -0.5128F, -1.408F, 0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r101 = neck6.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(62, 24).addBox(-0.49F, -0.6F, -2.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.004F, -0.699F, 0.6082F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r102 = neck6.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(34, 75).mirror().addBox(0.0233F, -0.8767F, 0.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.494F, 0.5733F, -1.079F, 0.3149F, -0.1304F, -0.0115F));

		PartDefinition cube_r103 = neck6.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(34, 75).addBox(-0.0233F, -0.8767F, 0.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.514F, 0.5733F, -1.079F, 0.3149F, 0.1304F, 0.0115F));

		PartDefinition neck3 = neck6.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, -2.3F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r104 = neck3.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(63, 93).addBox(0.0F, -0.525F, 0.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.014F, 0.3372F, -0.908F, 0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r105 = neck3.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(54, 62).addBox(-0.49F, -0.6F, -2.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.004F, 0.151F, 1.1082F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r106 = neck3.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(48, 75).mirror().addBox(0.0233F, -0.8767F, 0.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.494F, 1.4233F, -0.579F, 0.3149F, -0.1304F, -0.0115F));

		PartDefinition cube_r107 = neck3.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(48, 75).addBox(-0.0233F, -0.8767F, 0.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.514F, 1.4233F, -0.579F, 0.3149F, 0.1304F, 0.0115F));

		PartDefinition neck7 = neck3.addOrReplaceChild("neck7", CubeListBuilder.create(), PartPose.offset(0.0F, 0.875F, -1.8F));

		PartDefinition cube_r108 = neck7.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(66, 93).addBox(0.0F, -0.525F, 0.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.014F, 0.3372F, -0.908F, 0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r109 = neck7.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(61, 62).addBox(-0.49F, -0.6F, -2.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.004F, 0.151F, 1.1082F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r110 = neck7.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(53, 75).mirror().addBox(0.0233F, -0.8767F, 0.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.494F, 1.4233F, -0.579F, 0.3149F, -0.1304F, -0.0115F));

		PartDefinition cube_r111 = neck7.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(53, 75).addBox(-0.0233F, -0.8767F, 0.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.514F, 1.4233F, -0.579F, 0.3149F, 0.1304F, 0.0115F));

		PartDefinition neck4 = neck7.addOrReplaceChild("neck4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.875F, -1.8F, 0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r112 = neck4.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(94, 2).addBox(0.0F, -0.425F, 0.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.014F, 0.3372F, -0.908F, 0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r113 = neck4.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(66, 66).addBox(-0.49F, -0.6F, -2.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.004F, 0.151F, 1.1082F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r114 = neck4.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(58, 78).mirror().addBox(0.0233F, -0.8767F, 0.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.494F, 1.4233F, -0.579F, 0.3149F, -0.1304F, -0.0115F));

		PartDefinition cube_r115 = neck4.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(58, 78).addBox(-0.0233F, -0.8767F, 0.2477F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.514F, 1.4233F, -0.579F, 0.3149F, 0.1304F, 0.0115F));

		PartDefinition Head = neck4.addOrReplaceChild("Head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.01F, 0.8387F, -1.1472F, 0.6204F, 0.0F, 0.0F));

		PartDefinition cube_r116 = Head.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(70, 74).addBox(-0.5F, -1.8F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.196F))
				.texOffs(73, 64).addBox(-0.1F, -1.8F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.221F, -0.9891F, -4.6647F, -1.2828F, 0.0F, 0.0F));

		PartDefinition cube_r117 = Head.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(20, 85).addBox(-0.5F, -0.6F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(35, 84).addBox(-0.1F, -0.6F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.221F, -1.33F, -3.5141F, -0.8465F, 0.0F, 0.0F));

		PartDefinition cube_r118 = Head.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(15, 85).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(0, 85).addBox(-0.1F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.221F, -1.595F, -3.2145F, 0.4189F, 0.0F, 0.0F));

		PartDefinition cube_r119 = Head.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(5, 85).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(68, 84).addBox(-0.1F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.221F, -1.8391F, -2.6664F, 1.7279F, 0.0F, 0.0F));

		PartDefinition cube_r120 = Head.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(65, 74).addBox(-0.5F, -1.8F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(74, 4).addBox(-0.1F, -1.8F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.221F, -1.9329F, -2.0738F, 3.1241F, 0.0F, 0.0F));

		PartDefinition cube_r121 = Head.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(60, 74).addBox(-0.5F, -1.8F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(74, 30).addBox(-0.5F, -1.8F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(74, 24).addBox(-0.1F, -1.8F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(74, 20).addBox(-0.1F, -1.8F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.221F, -1.9224F, -1.4738F, 3.0761F, 0.0F, 0.0F));

		PartDefinition cube_r122 = Head.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(48, 91).addBox(-0.5F, -0.8F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F))
				.texOffs(91, 46).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, -0.4388F, -6.3699F, -2.7227F, 0.0F, 0.0F));

		PartDefinition cube_r123 = Head.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(43, 91).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, -0.1571F, -6.8996F, 2.0595F, 0.0F, 0.0F));

		PartDefinition cube_r124 = Head.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(38, 91).addBox(-0.7F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2F, 0.1245F, -7.4294F, 0.4887F, 0.0F, 0.0F));

		PartDefinition cube_r125 = Head.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(89, 27).addBox(-0.7F, -1.25F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(89, 18).addBox(-0.7F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2F, 1.0384F, -7.9464F, -0.5149F, 0.0F, 0.0F));

		PartDefinition cube_r126 = Head.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(88, 61).addBox(-0.7F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.2F, 1.573F, -8.2189F, -2.042F, 0.0F, 0.0F));

		PartDefinition cube_r127 = Head.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(60, 88).addBox(-0.7F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2F, 2.1577F, -8.0839F, -2.9147F, 0.0F, 0.0F));

		PartDefinition Lowerjawbase = Head.addOrReplaceChild("Lowerjawbase", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 2.3824F, -0.1023F, 0.6064F, 0.0189F, -0.0033F));

		PartDefinition cube_r128 = Lowerjawbase.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(28, 66).mirror().addBox(-0.2486F, -2.3855F, -0.3339F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false), PartPose.offsetAndRotation(-1.404F, 0.2644F, -0.0135F, 1.6057F, -0.0785F, 0.0F));

		PartDefinition cube_r129 = Lowerjawbase.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(49, 79).mirror().addBox(-0.2486F, -2.9248F, -0.108F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false)
				.texOffs(79, 4).mirror().addBox(-0.3736F, -3.4498F, 0.0419F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(5, 79).mirror().addBox(-0.3736F, -3.6498F, 0.0419F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-1.404F, 0.2644F, -0.0135F, 1.7104F, -0.0785F, 0.0F));

		PartDefinition cube_r130 = Lowerjawbase.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(20, 79).mirror().addBox(-0.3736F, -1.5435F, 2.8292F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.296F)).mirror(false)
				.texOffs(79, 29).mirror().addBox(-0.3736F, -1.3955F, 2.6612F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-1.404F, 0.2644F, -0.0135F, 2.8013F, -0.0785F, 0.0F));

		PartDefinition cube_r131 = Lowerjawbase.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(0, 79).mirror().addBox(-0.3736F, -4.3195F, -0.4432F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-1.404F, 0.2644F, -0.0135F, 1.5359F, -0.0785F, 0.0F));

		PartDefinition cube_r132 = Lowerjawbase.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(79, 20).mirror().addBox(-0.3736F, -1.7536F, -4.4562F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-1.404F, 0.2644F, -0.0135F, 0.2705F, -0.0785F, 0.0F));

		PartDefinition cube_r133 = Lowerjawbase.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(30, 79).mirror().addBox(-0.3431F, -0.7922F, -0.3799F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-1.104F, 0.2644F, -4.2135F, 1.7541F, -0.2094F, 0.0F));

		PartDefinition cube_r134 = Lowerjawbase.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(79, 32).mirror().addBox(-0.3431F, -0.7112F, -0.281F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-1.104F, 0.2644F, -4.2135F, 1.9722F, -0.2094F, 0.0F));

		PartDefinition cube_r135 = Lowerjawbase.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(44, 79).mirror().addBox(-0.3736F, -4.3871F, 1.3642F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-1.404F, 0.2644F, -0.0135F, 1.9722F, -0.0785F, 0.0F));

		PartDefinition cube_r136 = Lowerjawbase.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(79, 23).mirror().addBox(-0.3736F, -0.2039F, 3.4964F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false)
				.texOffs(79, 26).mirror().addBox(-0.3736F, -0.2039F, 3.0964F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-1.404F, 0.2644F, -0.0135F, -3.1329F, -0.0785F, 0.0F));

		PartDefinition cube_r137 = Lowerjawbase.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(15, 79).mirror().addBox(-0.2486F, -3.5259F, -0.2508F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.404F, 0.2644F, -0.0135F, 1.6581F, -0.0785F, 0.0F));

		PartDefinition cube_r138 = Lowerjawbase.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(33, 60).mirror().addBox(-0.2486F, -0.1845F, 2.7408F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.202F)).mirror(false)
				.texOffs(84, 28).mirror().addBox(-0.2486F, -0.6845F, 3.0908F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false)
				.texOffs(84, 31).mirror().addBox(-0.2486F, -0.6845F, 3.3908F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.404F, 0.2644F, -0.0135F, 3.098F, -0.0785F, 0.0F));

		PartDefinition cube_r139 = Lowerjawbase.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(83, 59).mirror().addBox(-0.2181F, -0.9534F, -1.5545F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false), PartPose.offsetAndRotation(-1.104F, 0.2644F, -4.2135F, 0.1047F, -0.2094F, 0.0F));

		PartDefinition cube_r140 = Lowerjawbase.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(83, 62).mirror().addBox(-0.2181F, 1.0031F, -1.1771F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(73, 83).mirror().addBox(-0.2181F, 1.0031F, -1.4771F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false)
				.texOffs(83, 82).mirror().addBox(-0.2181F, 1.4031F, -1.4771F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false)
				.texOffs(84, 3).mirror().addBox(-0.2181F, 1.8031F, -1.4771F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(-1.104F, 0.2644F, -4.2135F, -1.2915F, -0.2094F, 0.0F));

		PartDefinition cube_r141 = Lowerjawbase.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(78, 83).mirror().addBox(-0.2181F, 0.7861F, -1.1936F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false)
				.texOffs(83, 79).mirror().addBox(-0.2181F, 0.3861F, -1.1936F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(-1.104F, 0.2644F, -4.2135F, -1.5097F, -0.2094F, 0.0F));

		PartDefinition cube_r142 = Lowerjawbase.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(84, 19).mirror().addBox(-0.2181F, 2.0524F, -1.8216F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false)
				.texOffs(84, 22).mirror().addBox(-0.2181F, 2.4524F, -1.8216F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(-1.104F, 0.2644F, -4.2135F, -1.1606F, -0.2094F, 0.0F));

		PartDefinition cube_r143 = Lowerjawbase.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(25, 84).mirror().addBox(-0.2181F, 0.2548F, 1.5588F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false), PartPose.offsetAndRotation(-1.104F, 0.2644F, -4.2135F, -2.8187F, -0.2094F, 0.0F));

		PartDefinition cube_r144 = Lowerjawbase.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(55, 82).mirror().addBox(-0.2181F, -3.0009F, 0.5537F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.104F, 0.2644F, -4.2135F, 2.0246F, -0.2094F, 0.0F));

		PartDefinition cube_r145 = Lowerjawbase.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(5, 88).mirror().addBox(-0.2181F, -3.0025F, -0.9477F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(88, 6).mirror().addBox(-0.2181F, -3.6025F, -0.9477F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false)
				.texOffs(88, 37).mirror().addBox(-0.2181F, -2.4025F, -0.9477F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-1.104F, 0.2644F, -4.2135F, 1.501F, -0.2094F, 0.0F));

		PartDefinition cube_r146 = Lowerjawbase.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(84, 25).mirror().addBox(-0.2181F, -0.5688F, -1.9532F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.104F, 0.2644F, -4.2135F, 0.2356F, -0.2094F, 0.0F));

		PartDefinition cube_r147 = Lowerjawbase.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(73, 60).mirror().addBox(-0.2181F, -1.8761F, 0.0527F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-1.104F, 0.2644F, -4.2135F, 1.8326F, -0.2094F, 0.0F));

		PartDefinition cube_r148 = Lowerjawbase.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(40, 60).mirror().addBox(-0.2181F, -0.5187F, -0.2479F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-1.104F, 0.2644F, -4.2135F, -2.9671F, -0.2094F, 0.0F));

		PartDefinition cube_r149 = Lowerjawbase.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(25, 81).mirror().addBox(-0.2486F, -2.304F, -0.5413F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(68, 81).mirror().addBox(-0.2486F, -2.604F, -0.5413F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.404F, 0.2644F, -0.0135F, 1.3526F, -0.0785F, 0.0F));

		PartDefinition cube_r150 = Lowerjawbase.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(10, 80).mirror().addBox(-0.2486F, -0.8722F, -3.1225F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.404F, 0.2644F, -0.0135F, -0.0436F, -0.0785F, 0.0F));

		PartDefinition cube_r151 = Lowerjawbase.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(80, 35).mirror().addBox(-0.2486F, -0.0261F, -3.2242F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.404F, 0.2644F, -0.0135F, -0.3491F, -0.0785F, 0.0F));

		PartDefinition cube_r152 = Lowerjawbase.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(80, 67).mirror().addBox(-0.2486F, 2.7365F, -0.9436F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.404F, 0.2644F, -0.0135F, -1.6144F, -0.0785F, 0.0F));

		PartDefinition cube_r153 = Lowerjawbase.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(73, 80).mirror().addBox(-0.2486F, 0.9726F, 2.9492F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.404F, 0.2644F, -0.0135F, -2.8798F, -0.0785F, 0.0F));

		PartDefinition cube_r154 = Lowerjawbase.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(78, 80).mirror().addBox(-0.2486F, -0.355F, -0.1682F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.404F, 0.2644F, -0.0135F, 2.8362F, -0.0785F, 0.0F));

		PartDefinition cube_r155 = Lowerjawbase.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(73, 0).mirror().addBox(-0.2486F, -2.2415F, -0.1657F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-1.404F, 0.2644F, -0.0135F, 1.6144F, -0.0785F, 0.0F));

		PartDefinition cube_r156 = Lowerjawbase.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(73, 0).addBox(-0.7514F, -2.2415F, -0.1657F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(1.404F, 0.2644F, -0.0135F, 1.6144F, 0.0785F, 0.0F));

		PartDefinition cube_r157 = Lowerjawbase.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(78, 80).addBox(-0.7514F, -0.355F, -0.1682F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.404F, 0.2644F, -0.0135F, 2.8362F, 0.0785F, 0.0F));

		PartDefinition cube_r158 = Lowerjawbase.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(73, 80).addBox(-0.7514F, 0.9726F, 2.9492F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.404F, 0.2644F, -0.0135F, -2.8798F, 0.0785F, 0.0F));

		PartDefinition cube_r159 = Lowerjawbase.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(80, 67).addBox(-0.7514F, 2.7365F, -0.9436F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.404F, 0.2644F, -0.0135F, -1.6144F, 0.0785F, 0.0F));

		PartDefinition cube_r160 = Lowerjawbase.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(80, 35).addBox(-0.7514F, -0.0261F, -3.2242F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.404F, 0.2644F, -0.0135F, -0.3491F, 0.0785F, 0.0F));

		PartDefinition cube_r161 = Lowerjawbase.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(10, 80).addBox(-0.7514F, -0.8722F, -3.1225F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.404F, 0.2644F, -0.0135F, -0.0436F, 0.0785F, 0.0F));

		PartDefinition cube_r162 = Lowerjawbase.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(68, 81).addBox(-0.7514F, -2.604F, -0.5413F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(25, 81).addBox(-0.7514F, -2.304F, -0.5413F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.404F, 0.2644F, -0.0135F, 1.3526F, 0.0785F, 0.0F));

		PartDefinition cube_r163 = Lowerjawbase.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(40, 60).addBox(-0.7819F, -0.5187F, -0.2479F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(1.104F, 0.2644F, -4.2135F, -2.9671F, 0.2094F, 0.0F));

		PartDefinition cube_r164 = Lowerjawbase.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(84, 31).addBox(-0.7514F, -0.6845F, 3.3908F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(84, 28).addBox(-0.7514F, -0.6845F, 3.0908F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F))
				.texOffs(33, 60).addBox(-0.7514F, -0.1845F, 2.7408F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(1.404F, 0.2644F, -0.0135F, 3.098F, 0.0785F, 0.0F));

		PartDefinition cube_r165 = Lowerjawbase.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(73, 60).addBox(-0.7819F, -1.8761F, 0.0527F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(1.104F, 0.2644F, -4.2135F, 1.8326F, 0.2094F, 0.0F));

		PartDefinition cube_r166 = Lowerjawbase.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(84, 25).addBox(-0.7819F, -0.5688F, -1.9532F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.104F, 0.2644F, -4.2135F, 0.2356F, 0.2094F, 0.0F));

		PartDefinition cube_r167 = Lowerjawbase.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(88, 37).addBox(-0.7819F, -2.4025F, -0.9477F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F))
				.texOffs(88, 6).addBox(-0.7819F, -3.6025F, -0.9477F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F))
				.texOffs(5, 88).addBox(-0.7819F, -3.0025F, -0.9477F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.104F, 0.2644F, -4.2135F, 1.501F, 0.2094F, 0.0F));

		PartDefinition cube_r168 = Lowerjawbase.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(55, 82).addBox(-0.7819F, -3.0009F, 0.5537F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.104F, 0.2644F, -4.2135F, 2.0246F, 0.2094F, 0.0F));

		PartDefinition cube_r169 = Lowerjawbase.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(25, 84).addBox(-0.7819F, 0.2548F, 1.5588F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(1.104F, 0.2644F, -4.2135F, -2.8187F, 0.2094F, 0.0F));

		PartDefinition cube_r170 = Lowerjawbase.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(84, 22).addBox(-0.7819F, 2.4524F, -1.8216F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F))
				.texOffs(84, 19).addBox(-0.7819F, 2.0524F, -1.8216F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(1.104F, 0.2644F, -4.2135F, -1.1606F, 0.2094F, 0.0F));

		PartDefinition cube_r171 = Lowerjawbase.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(84, 3).addBox(-0.7819F, 1.8031F, -1.4771F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F))
				.texOffs(83, 82).addBox(-0.7819F, 1.4031F, -1.4771F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F))
				.texOffs(73, 83).addBox(-0.7819F, 1.0031F, -1.4771F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F))
				.texOffs(83, 62).addBox(-0.7819F, 1.0031F, -1.1771F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.104F, 0.2644F, -4.2135F, -1.2915F, 0.2094F, 0.0F));

		PartDefinition cube_r172 = Lowerjawbase.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(83, 79).addBox(-0.7819F, 0.3861F, -1.1936F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F))
				.texOffs(78, 83).addBox(-0.7819F, 0.7861F, -1.1936F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(1.104F, 0.2644F, -4.2135F, -1.5097F, 0.2094F, 0.0F));

		PartDefinition cube_r173 = Lowerjawbase.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(83, 59).addBox(-0.7819F, -0.9534F, -1.5545F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(1.104F, 0.2644F, -4.2135F, 0.1047F, 0.2094F, 0.0F));

		PartDefinition cube_r174 = Lowerjawbase.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(15, 79).addBox(-0.7514F, -3.5259F, -0.2508F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.404F, 0.2644F, -0.0135F, 1.6581F, 0.0785F, 0.0F));

		PartDefinition cube_r175 = Lowerjawbase.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(79, 29).addBox(-0.6264F, -1.3955F, 2.6612F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F))
				.texOffs(20, 79).addBox(-0.6264F, -1.5435F, 2.8292F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.296F)), PartPose.offsetAndRotation(1.404F, 0.2644F, -0.0135F, 2.8013F, 0.0785F, 0.0F));

		PartDefinition cube_r176 = Lowerjawbase.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(79, 26).addBox(-0.6264F, -0.2039F, 3.0964F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(79, 23).addBox(-0.6264F, -0.2039F, 3.4964F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(1.404F, 0.2644F, -0.0135F, -3.1329F, 0.0785F, 0.0F));

		PartDefinition cube_r177 = Lowerjawbase.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(44, 79).addBox(-0.6264F, -4.3871F, 1.3642F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(1.404F, 0.2644F, -0.0135F, 1.9722F, 0.0785F, 0.0F));

		PartDefinition cube_r178 = Lowerjawbase.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(79, 32).addBox(-0.6569F, -0.7112F, -0.281F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(1.104F, 0.2644F, -4.2135F, 1.9722F, 0.2094F, 0.0F));

		PartDefinition cube_r179 = Lowerjawbase.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(30, 79).addBox(-0.6569F, -0.7922F, -0.3799F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(1.104F, 0.2644F, -4.2135F, 1.7541F, 0.2094F, 0.0F));

		PartDefinition cube_r180 = Lowerjawbase.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(79, 20).addBox(-0.6264F, -1.7536F, -4.4562F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(1.404F, 0.2644F, -0.0135F, 0.2705F, 0.0785F, 0.0F));

		PartDefinition cube_r181 = Lowerjawbase.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(0, 79).addBox(-0.6264F, -4.3195F, -0.4432F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(1.404F, 0.2644F, -0.0135F, 1.5359F, 0.0785F, 0.0F));

		PartDefinition cube_r182 = Lowerjawbase.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(5, 79).addBox(-0.6264F, -3.6498F, 0.0419F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F))
				.texOffs(79, 4).addBox(-0.6264F, -3.4498F, 0.0419F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(49, 79).addBox(-0.7514F, -2.9248F, -0.108F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(1.404F, 0.2644F, -0.0135F, 1.7104F, 0.0785F, 0.0F));

		PartDefinition cube_r183 = Lowerjawbase.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(28, 66).addBox(-0.7514F, -2.3855F, -0.3339F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(1.404F, 0.2644F, -0.0135F, 1.6057F, 0.0785F, 0.0F));

		PartDefinition leftFace = Head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offset(-0.3F, 0.1911F, -2.2983F));

		PartDefinition cube_r184 = leftFace.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(24, 71).addBox(-0.73F, 0.0141F, -1.5063F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F))
				.texOffs(35, 81).addBox(-0.73F, -0.1691F, -1.6589F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, -0.3316F, 0.0698F, 0.0F));

		PartDefinition cube_r185 = leftFace.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(68, 78).addBox(-0.73F, 0.6589F, 0.4309F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(89, 30).addBox(-0.73F, 0.6589F, 1.0059F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, -1.9024F, 0.0698F, 0.0F));

		PartDefinition cube_r186 = leftFace.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(78, 63).addBox(-0.73F, -4.3525F, -1.4013F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, 1.5882F, 0.0698F, 0.0F));

		PartDefinition cube_r187 = leftFace.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(90, 64).addBox(-0.73F, -4.5129F, 0.0913F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(23, 90).addBox(-0.73F, -4.5129F, 0.1913F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, 1.9373F, 0.0698F, 0.0F));

		PartDefinition cube_r188 = leftFace.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(89, 24).addBox(-0.4993F, -0.4412F, -0.9142F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(89, 21).addBox(-0.4993F, -0.4412F, -0.5142F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F))
				.texOffs(88, 58).addBox(-0.4993F, -0.5616F, -0.1559F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F))
				.texOffs(55, 88).addBox(-0.4993F, -0.5616F, -0.4559F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.0798F, 0.1636F, -2.8059F, 1.4137F, 0.2094F, 0.0F));

		PartDefinition cube_r189 = leftFace.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(88, 82).addBox(-0.4993F, -0.3718F, -0.0353F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.0798F, 0.1636F, -2.8059F, 1.7191F, 0.2094F, 0.0F));

		PartDefinition cube_r190 = leftFace.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(88, 79).addBox(-0.5F, -0.7F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.293F)), PartPose.offsetAndRotation(0.8282F, 0.6391F, -4.4743F, 1.3701F, 0.2094F, 0.0F));

		PartDefinition cube_r191 = leftFace.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(45, 88).addBox(-0.5F, -0.7F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.8735F, 0.4326F, -4.2614F, 0.7592F, 0.2094F, 0.0F));

		PartDefinition cube_r192 = leftFace.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(40, 88).addBox(-0.5F, -0.3F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.29F)), PartPose.offsetAndRotation(0.9338F, 0.1573F, -3.9776F, -0.8116F, 0.2094F, 0.0F));

		PartDefinition cube_r193 = leftFace.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(89, 3).addBox(-0.5F, -0.7F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.8566F, -0.2696F, -4.3406F, -1.6406F, 0.2094F, 0.0F));

		PartDefinition cube_r194 = leftFace.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(86, 88).addBox(-0.5F, -0.7F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.7835F, -0.0788F, -4.6845F, -2.6442F, 0.2094F, 0.0F));

		PartDefinition cube_r195 = leftFace.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(89, 40).addBox(-0.5F, -0.3F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.7185F, 0.1702F, -4.9907F, 2.2427F, 0.2094F, 0.0F));

		PartDefinition cube_r196 = leftFace.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(90, 33).addBox(-0.3993F, -2.5084F, -0.5715F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(33, 90).addBox(-0.3993F, -1.5834F, -1.0715F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(89, 43).addBox(-0.4993F, -0.6084F, -0.9715F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(1.0798F, 0.1636F, -2.8059F, 1.6319F, 0.2094F, 0.0F));

		PartDefinition cube_r197 = leftFace.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(66, 16).addBox(-0.73F, -1.4979F, 2.4308F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, 2.9845F, 0.0698F, 0.0F));

		PartDefinition cube_r198 = leftFace.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(10, 91).addBox(-0.73F, 3.0251F, 1.1379F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, -2.0333F, 0.0698F, 0.0F));

		PartDefinition cube_r199 = leftFace.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(66, 12).addBox(-0.73F, 2.59F, -2.4202F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F))
				.texOffs(88, 9).addBox(-0.755F, 2.29F, -1.7202F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F))
				.texOffs(88, 0).addBox(-0.98F, 2.29F, -1.7202F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F))
				.texOffs(66, 0).addBox(-0.73F, 2.19F, -2.4202F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, -1.117F, 0.0698F, 0.0F));

		PartDefinition cube_r200 = leftFace.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(63, 78).addBox(-0.73F, -1.5988F, -3.147F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, 0.1484F, 0.0698F, 0.0F));

		PartDefinition cube_r201 = leftFace.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(5, 91).addBox(-0.73F, -2.931F, -0.8813F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, 1.1519F, 0.0698F, 0.0F));

		PartDefinition cube_r202 = leftFace.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(0, 91).addBox(-0.73F, -2.4261F, 0.5797F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, 1.8937F, 0.0698F, 0.0F));

		PartDefinition cube_r203 = leftFace.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(90, 74).addBox(-0.73F, -0.7805F, 1.6033F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, 3.0281F, 0.0698F, 0.0F));

		PartDefinition cube_r204 = leftFace.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(15, 91).addBox(-0.73F, -3.5042F, -2.3469F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(16, 45).addBox(-0.73F, -1.2049F, -2.1802F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, 1.3265F, 0.0698F, 0.0F));

		PartDefinition cube_r205 = leftFace.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(91, 85).addBox(-0.73F, 0.0029F, -3.5581F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, 0.192F, 0.0698F, 0.0F));

		PartDefinition cube_r206 = leftFace.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(59, 66).addBox(-0.73F, 1.9901F, -2.4837F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, -0.8552F, 0.0698F, 0.0F));

		PartDefinition cube_r207 = leftFace.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(65, 90).addBox(-0.73F, 1.3452F, 0.8959F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, -1.9897F, 0.0698F, 0.0F));

		PartDefinition cube_r208 = leftFace.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(0, 82).addBox(-0.73F, -0.4618F, -1.6822F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, -0.2007F, 0.0698F, 0.0F));

		PartDefinition cube_r209 = leftFace.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(59, 16).addBox(-0.73F, -1.3163F, -1.7494F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, 1.7628F, 0.0698F, 0.0F));

		PartDefinition cube_r210 = leftFace.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(80, 76).addBox(-0.73F, -1.0444F, -1.2576F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, 0.5847F, 0.0698F, 0.0F));

		PartDefinition cube_r211 = leftFace.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(82, 73).addBox(-0.73F, -1.382F, -2.1818F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, 1.8064F, 0.0698F, 0.0F));

		PartDefinition cube_r212 = leftFace.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(14, 59).addBox(-0.73F, -2.478F, -0.5684F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.209F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, 2.6791F, 0.0698F, 0.0F));

		PartDefinition cube_r213 = leftFace.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(20, 75).addBox(-0.2F, -1.0F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(1.1023F, -1.5701F, 0.662F, 1.5485F, 0.355F, 1.3173F));

		PartDefinition cube_r214 = leftFace.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(15, 75).addBox(-0.75F, -2.6784F, -0.5069F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.204F))
				.texOffs(14, 67).addBox(-0.75F, -2.1075F, -2.5642F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, 1.2217F, 0.0698F, 0.0F));

		PartDefinition cube_r215 = leftFace.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(21, 62).addBox(-0.2F, -0.8F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(0.9186F, -1.2939F, -1.9652F, -2.9338F, -0.441F, 1.2452F));

		PartDefinition cube_r216 = leftFace.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(14, 54).addBox(-0.75F, 0.6065F, 2.3814F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, -2.6616F, 0.0698F, 0.0F));

		PartDefinition cube_r217 = leftFace.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(85, 76).addBox(-0.2F, -0.5F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(0.9881F, -1.7535F, -0.9719F, -1.4195F, -0.2752F, 1.2773F));

		PartDefinition cube_r218 = leftFace.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(85, 65).addBox(-0.75F, 2.16F, -2.1217F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, -1.2654F, 0.0698F, 0.0F));

		PartDefinition cube_r219 = leftFace.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(60, 85).addBox(-0.2F, -0.2F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(1.029F, -1.8437F, -0.3872F, 0.0674F, 0.0181F, 1.3096F));

		PartDefinition cube_r220 = leftFace.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(55, 85).addBox(-0.75F, -1.3231F, -3.0287F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, 0.0F, 0.0698F, 0.0F));

		PartDefinition cube_r221 = leftFace.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(51, 55).addBox(-1.75F, -3.0166F, -0.0921F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.208F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, 1.5272F, 0.0698F, 0.0F));

		PartDefinition cube_r222 = leftFace.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(0, 59).addBox(-0.5F, -0.95F, -1.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(0.5812F, 1.7023F, -5.1765F, 1.876F, 0.2006F, -0.0012F));

		PartDefinition cube_r223 = leftFace.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(82, 50).addBox(-0.5F, 0.3F, -0.475F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F))
				.texOffs(50, 82).addBox(-0.5F, -0.1F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F))
				.texOffs(45, 82).addBox(-0.5F, -0.5F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(0.9464F, 1.3914F, -3.5707F, 1.7888F, 0.2006F, -0.0012F));

		PartDefinition cube_r224 = leftFace.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(40, 82).addBox(-0.5F, -0.9F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F))
				.texOffs(30, 82).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(0.7896F, 1.5608F, -4.3431F, 1.876F, 0.2006F, -0.0012F));

		PartDefinition cube_r225 = leftFace.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(20, 82).addBox(-0.5F, -0.55F, -0.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(0.877F, 1.422F, -3.9124F, 1.7888F, 0.2006F, -0.0012F));

		PartDefinition cube_r226 = leftFace.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(58, 58).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(0.6812F, 1.7023F, -5.1765F, 1.876F, 0.2006F, -0.0012F));

		PartDefinition cube_r227 = leftFace.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(15, 82).addBox(-0.5F, -0.575F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(0.529F, 1.5941F, -5.4325F, 1.7888F, 0.2006F, -0.0012F));

		PartDefinition cube_r228 = leftFace.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(5, 82).addBox(-0.8991F, -3.8476F, -0.0236F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.6084F, 0.676F, -2.1213F, 1.9633F, 0.2006F, -0.0012F));

		PartDefinition cube_r229 = leftFace.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(62, 8).addBox(-0.8991F, 2.2409F, 0.7028F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.208F)), PartPose.offsetAndRotation(1.6084F, 0.676F, -2.1213F, -2.0946F, 0.2006F, -0.0012F));

		PartDefinition cube_r230 = leftFace.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(50, 85).addBox(-0.8991F, 0.2578F, 2.1037F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F))
				.texOffs(45, 85).addBox(-0.8991F, 0.3078F, 2.3037F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F))
				.texOffs(40, 85).addBox(-0.8991F, -0.2922F, 2.3037F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(1.6084F, 0.676F, -2.1213F, -2.8364F, 0.2006F, -0.0012F));

		PartDefinition cube_r231 = leftFace.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(59, 44).addBox(-0.8991F, 1.7538F, -1.2654F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.6084F, 0.676F, -2.1213F, -1.4401F, 0.2006F, -0.0012F));

		PartDefinition cube_r232 = leftFace.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(72, 52).addBox(-0.8991F, -0.475F, 1.2069F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(1.6084F, 0.676F, -2.1213F, -2.88F, 0.2006F, -0.0012F));

		PartDefinition cube_r233 = leftFace.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(5, 75).addBox(-0.5F, -1.7F, -3.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.208F))
				.texOffs(41, 44).addBox(-0.5F, -1.7F, -2.8F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(0.6003F, 0.0218F, -5.0371F, -2.7848F, 0.189F, 0.0909F));

		PartDefinition cube_r234 = leftFace.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(44, 55).addBox(-0.8991F, -0.5F, -0.3731F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(1.6084F, 0.676F, -2.1213F, -2.8974F, 0.2006F, -0.0012F));

		PartDefinition cube_r235 = leftFace.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(62, 4).addBox(-0.75F, -2.2972F, 2.2926F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, 3.0456F, 0.0698F, 0.0F));

		PartDefinition cube_r236 = leftFace.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(85, 34).addBox(-0.75F, -3.3854F, -0.8815F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.208F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, 1.9635F, 0.0698F, 0.0F));

		PartDefinition cube_r237 = leftFace.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(32, 44).addBox(-0.75F, -2.3675F, -2.4269F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, 1.3526F, 0.0698F, 0.0F));

		PartDefinition cube_r238 = leftFace.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(71, 48).addBox(-0.75F, -0.4769F, -2.3835F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, 0.9163F, 0.0698F, 0.0F));

		PartDefinition cube_r239 = leftFace.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(7, 54).addBox(-0.75F, -0.1587F, -1.9532F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, 0.096F, 0.0698F, 0.0F));

		PartDefinition cube_r240 = leftFace.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(70, 70).addBox(-0.75F, 0.857F, -1.2064F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.209F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, 0.2531F, 0.0698F, 0.0F));

		PartDefinition cube_r241 = leftFace.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(65, 70).addBox(-0.75F, -0.8F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, 0.8552F, 0.0698F, 0.0F));

		PartDefinition cube_r242 = leftFace.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(47, 60).addBox(-0.9F, -1.8F, -0.2F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.479F, -0.9553F, -3.3408F, -1.3439F, 0.0F, 0.0F));

		PartDefinition cube_r243 = leftFace.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(83, 91).addBox(-0.8F, -0.8F, 0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F))
				.texOffs(78, 91).addBox(-0.8F, -0.8F, 0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(73, 91).addBox(-0.8F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.1986F, -0.7226F, -3.8635F, -2.6525F, 0.2783F, 0.1275F));

		PartDefinition cube_r244 = leftFace.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(58, 91).addBox(-1.0F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.379F, -0.9553F, -3.3408F, -2.7224F, 0.0399F, 0.0178F));

		PartDefinition cube_r245 = leftFace.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(53, 91).addBox(-0.8F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.379F, -0.9553F, -3.3408F, -2.7048F, 0.2783F, 0.1275F));

		PartDefinition cube_r246 = leftFace.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(7, 67).addBox(-1.4767F, 0.9529F, -0.299F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(0, 67).addBox(-1.4767F, 0.3529F, -0.299F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, -2.6636F, -0.4517F, -1.0791F));

		PartDefinition cube_r247 = leftFace.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(0, 75).addBox(-0.5F, 0.0294F, -0.6058F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(30, 85).addBox(-0.5F, -0.5706F, -0.6058F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.779F, 1.0183F, -1.4338F, 1.7279F, 0.0873F, 0.0F));

		PartDefinition cube_r248 = leftFace.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(45, 18).addBox(-0.5F, -0.608F, -0.1906F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.6507F, 0.7321F, -2.9006F, -2.906F, 0.0873F, 0.0F));

		PartDefinition cube_r249 = leftFace.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(59, 40).addBox(-0.5F, -0.708F, 0.0095F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.779F, 1.0183F, -1.4338F, 2.9496F, 0.0873F, 0.0F));

		PartDefinition cube_r250 = leftFace.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(60, 70).addBox(-0.75F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(1.754F, -0.7206F, 2.0969F, 0.7243F, 0.0698F, 0.0F));

		PartDefinition rightFace = Head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offset(0.3F, 0.1911F, -2.2983F));

		PartDefinition cube_r251 = rightFace.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(24, 71).mirror().addBox(-0.27F, 0.0141F, -1.5063F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(35, 81).mirror().addBox(-0.27F, -0.1691F, -1.6589F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, -0.3316F, -0.0698F, 0.0F));

		PartDefinition cube_r252 = rightFace.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(68, 78).mirror().addBox(-0.27F, 0.6589F, 0.4309F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(89, 30).mirror().addBox(-0.27F, 0.6589F, 1.0059F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, -1.9024F, -0.0698F, 0.0F));

		PartDefinition cube_r253 = rightFace.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(78, 63).mirror().addBox(-0.27F, -4.3525F, -1.4013F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, 1.5882F, -0.0698F, 0.0F));

		PartDefinition cube_r254 = rightFace.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(90, 64).mirror().addBox(-0.27F, -4.5129F, 0.0913F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(23, 90).mirror().addBox(-0.27F, -4.5129F, 0.1913F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, 1.9373F, -0.0698F, 0.0F));

		PartDefinition cube_r255 = rightFace.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(89, 24).mirror().addBox(-0.5007F, -0.4412F, -0.9142F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(89, 21).mirror().addBox(-0.5007F, -0.4412F, -0.5142F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false)
				.texOffs(88, 58).mirror().addBox(-0.5007F, -0.5616F, -0.1559F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(55, 88).mirror().addBox(-0.5007F, -0.5616F, -0.4559F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.0798F, 0.1636F, -2.8059F, 1.4137F, -0.2094F, 0.0F));

		PartDefinition cube_r256 = rightFace.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(88, 82).mirror().addBox(-0.5007F, -0.3718F, -0.0353F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.0798F, 0.1636F, -2.8059F, 1.7191F, -0.2094F, 0.0F));

		PartDefinition cube_r257 = rightFace.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(88, 79).mirror().addBox(-0.5F, -0.7F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.293F)).mirror(false), PartPose.offsetAndRotation(-0.8282F, 0.6391F, -4.4743F, 1.3701F, -0.2094F, 0.0F));

		PartDefinition cube_r258 = rightFace.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(45, 88).mirror().addBox(-0.5F, -0.7F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.8735F, 0.4326F, -4.2614F, 0.7592F, -0.2094F, 0.0F));

		PartDefinition cube_r259 = rightFace.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(40, 88).mirror().addBox(-0.5F, -0.3F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.29F)).mirror(false), PartPose.offsetAndRotation(-0.9338F, 0.1573F, -3.9776F, -0.8116F, -0.2094F, 0.0F));

		PartDefinition cube_r260 = rightFace.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(89, 3).mirror().addBox(-0.5F, -0.7F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.8566F, -0.2696F, -4.3406F, -1.6406F, -0.2094F, 0.0F));

		PartDefinition cube_r261 = rightFace.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(86, 88).mirror().addBox(-0.5F, -0.7F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.7835F, -0.0788F, -4.6845F, -2.6442F, -0.2094F, 0.0F));

		PartDefinition cube_r262 = rightFace.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(89, 40).mirror().addBox(-0.5F, -0.3F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.7185F, 0.1702F, -4.9907F, 2.2427F, -0.2094F, 0.0F));

		PartDefinition cube_r263 = rightFace.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(90, 33).mirror().addBox(-0.6008F, -2.5084F, -0.5715F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(33, 90).mirror().addBox(-0.6008F, -1.5834F, -1.0715F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(89, 43).mirror().addBox(-0.5007F, -0.6084F, -0.9715F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-1.0798F, 0.1636F, -2.8059F, 1.6319F, -0.2094F, 0.0F));

		PartDefinition cube_r264 = rightFace.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(66, 16).mirror().addBox(-0.27F, -1.4979F, 2.4308F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, 2.9845F, -0.0698F, 0.0F));

		PartDefinition cube_r265 = rightFace.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(10, 91).mirror().addBox(-0.27F, 3.0251F, 1.1379F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, -2.0333F, -0.0698F, 0.0F));

		PartDefinition cube_r266 = rightFace.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(66, 12).mirror().addBox(-0.27F, 2.59F, -2.4202F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(88, 9).mirror().addBox(-0.245F, 2.29F, -1.7202F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false)
				.texOffs(88, 0).mirror().addBox(-0.02F, 2.29F, -1.7202F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.1F)).mirror(false)
				.texOffs(66, 0).mirror().addBox(-0.27F, 2.19F, -2.4202F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, -1.117F, -0.0698F, 0.0F));

		PartDefinition cube_r267 = rightFace.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(63, 78).mirror().addBox(-0.27F, -1.5988F, -3.147F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, 0.1484F, -0.0698F, 0.0F));

		PartDefinition cube_r268 = rightFace.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(5, 91).mirror().addBox(-0.27F, -2.931F, -0.8813F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, 1.1519F, -0.0698F, 0.0F));

		PartDefinition cube_r269 = rightFace.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(0, 91).mirror().addBox(-0.27F, -2.4261F, 0.5797F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, 1.8937F, -0.0698F, 0.0F));

		PartDefinition cube_r270 = rightFace.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(90, 74).mirror().addBox(-0.27F, -0.7805F, 1.6033F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, 3.0281F, -0.0698F, 0.0F));

		PartDefinition cube_r271 = rightFace.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(15, 91).mirror().addBox(-0.27F, -3.5042F, -2.3469F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(16, 45).mirror().addBox(-0.27F, -1.2049F, -2.1802F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, 1.3265F, -0.0698F, 0.0F));

		PartDefinition cube_r272 = rightFace.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(91, 85).mirror().addBox(-0.27F, 0.0029F, -3.5581F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, 0.192F, -0.0698F, 0.0F));

		PartDefinition cube_r273 = rightFace.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(59, 66).mirror().addBox(-0.27F, 1.9901F, -2.4837F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, -0.8552F, -0.0698F, 0.0F));

		PartDefinition cube_r274 = rightFace.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(65, 90).mirror().addBox(-0.27F, 1.3452F, 0.8959F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, -1.9897F, -0.0698F, 0.0F));

		PartDefinition cube_r275 = rightFace.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(0, 82).mirror().addBox(-0.27F, -0.4618F, -1.6822F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, -0.2007F, -0.0698F, 0.0F));

		PartDefinition cube_r276 = rightFace.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(59, 16).mirror().addBox(-0.27F, -1.3163F, -1.7494F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, 1.7628F, -0.0698F, 0.0F));

		PartDefinition cube_r277 = rightFace.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(80, 76).mirror().addBox(-0.27F, -1.0444F, -1.2576F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, 0.5847F, -0.0698F, 0.0F));

		PartDefinition cube_r278 = rightFace.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(82, 73).mirror().addBox(-0.27F, -1.382F, -2.1818F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, 1.8064F, -0.0698F, 0.0F));

		PartDefinition cube_r279 = rightFace.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(14, 59).mirror().addBox(-0.27F, -2.478F, -0.5684F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.209F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, 2.6791F, -0.0698F, 0.0F));

		PartDefinition cube_r280 = rightFace.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(20, 75).mirror().addBox(-0.8F, -1.0F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-1.1023F, -1.5701F, 0.662F, 1.5485F, -0.355F, -1.3173F));

		PartDefinition cube_r281 = rightFace.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(15, 75).mirror().addBox(-0.25F, -2.6784F, -0.5069F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.204F)).mirror(false)
				.texOffs(14, 67).mirror().addBox(-0.25F, -2.1075F, -2.5642F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, 1.2217F, -0.0698F, 0.0F));

		PartDefinition cube_r282 = rightFace.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(21, 62).mirror().addBox(-0.8F, -0.8F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-0.9186F, -1.2939F, -1.9652F, -2.9338F, 0.441F, -1.2452F));

		PartDefinition cube_r283 = rightFace.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(14, 54).mirror().addBox(-0.25F, 0.6065F, 2.3814F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, -2.6616F, -0.0698F, 0.0F));

		PartDefinition cube_r284 = rightFace.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(85, 76).mirror().addBox(-0.8F, -0.5F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-0.9881F, -1.7535F, -0.9719F, -1.4195F, 0.2752F, -1.2773F));

		PartDefinition cube_r285 = rightFace.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(85, 65).mirror().addBox(-0.25F, 2.16F, -2.1217F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, -1.2654F, -0.0698F, 0.0F));

		PartDefinition cube_r286 = rightFace.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(60, 85).mirror().addBox(-0.8F, -0.2F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-1.029F, -1.8437F, -0.3872F, 0.0674F, -0.0181F, -1.3096F));

		PartDefinition cube_r287 = rightFace.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(55, 85).mirror().addBox(-0.25F, -1.3231F, -3.0287F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, 0.0F, -0.0698F, 0.0F));

		PartDefinition cube_r288 = rightFace.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(51, 55).mirror().addBox(-0.25F, -3.0166F, -0.0921F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.208F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, 1.5272F, -0.0698F, 0.0F));

		PartDefinition cube_r289 = rightFace.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(0, 59).mirror().addBox(-0.5F, -0.95F, -1.4F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(-0.5812F, 1.7023F, -5.1765F, 1.876F, -0.2006F, 0.0012F));

		PartDefinition cube_r290 = rightFace.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(82, 50).mirror().addBox(-0.5F, 0.3F, -0.475F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false)
				.texOffs(50, 82).mirror().addBox(-0.5F, -0.1F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false)
				.texOffs(45, 82).mirror().addBox(-0.5F, -0.5F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(-0.9464F, 1.3914F, -3.5707F, 1.7888F, -0.2006F, 0.0012F));

		PartDefinition cube_r291 = rightFace.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(40, 82).mirror().addBox(-0.5F, -0.9F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false)
				.texOffs(30, 82).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(-0.7896F, 1.5608F, -4.3431F, 1.876F, -0.2006F, 0.0012F));

		PartDefinition cube_r292 = rightFace.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(20, 82).mirror().addBox(-0.5F, -0.55F, -0.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(-0.877F, 1.422F, -3.9124F, 1.7888F, -0.2006F, 0.0012F));

		PartDefinition cube_r293 = rightFace.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(58, 58).mirror().addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(-0.6812F, 1.7023F, -5.1765F, 1.876F, -0.2006F, 0.0012F));

		PartDefinition cube_r294 = rightFace.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(15, 82).mirror().addBox(-0.5F, -0.575F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-0.529F, 1.5941F, -5.4325F, 1.7888F, -0.2006F, 0.0012F));

		PartDefinition cube_r295 = rightFace.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(5, 82).mirror().addBox(-0.1009F, -3.8476F, -0.0236F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.6084F, 0.676F, -2.1213F, 1.9633F, -0.2006F, 0.0012F));

		PartDefinition cube_r296 = rightFace.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(62, 8).mirror().addBox(-0.1009F, 2.2409F, 0.7028F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.208F)).mirror(false), PartPose.offsetAndRotation(-1.6084F, 0.676F, -2.1213F, -2.0946F, -0.2006F, 0.0012F));

		PartDefinition cube_r297 = rightFace.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(50, 85).mirror().addBox(-0.1009F, 0.2578F, 2.1037F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false)
				.texOffs(45, 85).mirror().addBox(-0.1009F, 0.3078F, 2.3037F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false)
				.texOffs(40, 85).mirror().addBox(-0.1009F, -0.2922F, 2.3037F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-1.6084F, 0.676F, -2.1213F, -2.8364F, -0.2006F, 0.0012F));

		PartDefinition cube_r298 = rightFace.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(59, 44).mirror().addBox(-0.1009F, 1.7538F, -1.2654F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.6084F, 0.676F, -2.1213F, -1.4401F, -0.2006F, 0.0012F));

		PartDefinition cube_r299 = rightFace.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(72, 52).mirror().addBox(-0.1009F, -0.475F, 1.2069F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-1.6084F, 0.676F, -2.1213F, -2.88F, -0.2006F, 0.0012F));

		PartDefinition cube_r300 = rightFace.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(5, 75).mirror().addBox(-0.5F, -1.7F, -3.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.208F)).mirror(false)
				.texOffs(41, 44).mirror().addBox(-0.5F, -1.7F, -2.8F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-0.6003F, 0.0218F, -5.0371F, -2.7848F, -0.189F, -0.0909F));

		PartDefinition cube_r301 = rightFace.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(44, 55).mirror().addBox(-0.1009F, -0.5F, -0.3731F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-1.6084F, 0.676F, -2.1213F, -2.8974F, -0.2006F, 0.0012F));

		PartDefinition cube_r302 = rightFace.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(62, 4).mirror().addBox(-0.25F, -2.2972F, 2.2926F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, 3.0456F, -0.0698F, 0.0F));

		PartDefinition cube_r303 = rightFace.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(85, 34).mirror().addBox(-0.25F, -3.3854F, -0.8815F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.208F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, 1.9635F, -0.0698F, 0.0F));

		PartDefinition cube_r304 = rightFace.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(32, 44).mirror().addBox(-0.25F, -2.3675F, -2.4269F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, 1.3526F, -0.0698F, 0.0F));

		PartDefinition cube_r305 = rightFace.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(71, 48).mirror().addBox(-0.25F, -0.4769F, -2.3835F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, 0.9163F, -0.0698F, 0.0F));

		PartDefinition cube_r306 = rightFace.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(7, 54).mirror().addBox(-0.25F, -0.1587F, -1.9532F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, 0.096F, -0.0698F, 0.0F));

		PartDefinition cube_r307 = rightFace.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(70, 70).mirror().addBox(-0.25F, 0.857F, -1.2064F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.209F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, 0.2531F, -0.0698F, 0.0F));

		PartDefinition cube_r308 = rightFace.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(65, 70).mirror().addBox(-0.25F, -0.8F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, 0.8552F, -0.0698F, 0.0F));

		PartDefinition cube_r309 = rightFace.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(47, 60).mirror().addBox(-1.1F, -1.8F, -0.2F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.479F, -0.9553F, -3.3408F, -1.3439F, 0.0F, 0.0F));

		PartDefinition cube_r310 = rightFace.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(83, 91).mirror().addBox(-0.2F, -0.8F, 0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false)
				.texOffs(78, 91).mirror().addBox(-0.2F, -0.8F, 0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(73, 91).mirror().addBox(-0.2F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.1986F, -0.7226F, -3.8635F, -2.6525F, -0.2783F, -0.1275F));

		PartDefinition cube_r311 = rightFace.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(58, 91).mirror().addBox(0.0F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.379F, -0.9553F, -3.3408F, -2.7224F, -0.0399F, -0.0178F));

		PartDefinition cube_r312 = rightFace.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(53, 91).mirror().addBox(-0.2F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.379F, -0.9553F, -3.3408F, -2.7048F, -0.2783F, -0.1275F));

		PartDefinition cube_r313 = rightFace.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(7, 67).mirror().addBox(-0.5233F, 0.9529F, -0.299F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(0, 67).mirror().addBox(-0.5233F, 0.3529F, -0.299F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, -2.6636F, 0.4517F, 1.0791F));

		PartDefinition cube_r314 = rightFace.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(0, 75).mirror().addBox(-0.5F, 0.0294F, -0.6058F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(30, 85).mirror().addBox(-0.5F, -0.5706F, -0.6058F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.779F, 1.0183F, -1.4338F, 1.7279F, -0.0873F, 0.0F));

		PartDefinition cube_r315 = rightFace.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(45, 18).mirror().addBox(-0.5F, -0.608F, -0.1906F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.6507F, 0.7321F, -2.9006F, -2.906F, -0.0873F, 0.0F));

		PartDefinition cube_r316 = rightFace.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(59, 40).mirror().addBox(-0.5F, -0.708F, 0.0095F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.779F, 1.0183F, -1.4338F, 2.9496F, -0.0873F, 0.0F));

		PartDefinition cube_r317 = rightFace.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(60, 70).mirror().addBox(-0.25F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-1.754F, -0.7206F, 2.0969F, 0.7243F, -0.0698F, 0.0F));

		PartDefinition Rightupperarm = Bodyfront.addOrReplaceChild("Rightupperarm", CubeListBuilder.create().texOffs(10, 72).addBox(-0.5F, -0.3353F, -0.4912F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(3.3637F, 3.7589F, -5.6258F, 0.7454F, 0.2769F, -0.5755F));

		PartDefinition cube_r318 = Rightupperarm.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(78, 43).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 5.2553F, 2.3959F, 0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r319 = Rightupperarm.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(38, 70).addBox(-0.5F, -1.45F, -1.35F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, 3.3472F, 2.5472F, 0.6283F, 0.0F, 0.0F));

		PartDefinition cube_r320 = Rightupperarm.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(33, 68).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 1.9654F, 0.3741F, 0.2793F, 0.0F, 0.0F));

		PartDefinition cube_r321 = Rightupperarm.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(87, 52).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, 2.6044F, -0.1492F, -2.0508F, 0.0F, 0.0F));

		PartDefinition cube_r322 = Rightupperarm.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(82, 53).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.6647F, -0.4912F, -1.2217F, 0.0F, 0.0F));

		PartDefinition Rightlowerarm = Rightupperarm.addOrReplaceChild("Rightlowerarm", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.2198F, 6.0201F, 4.1836F, -1.5712F, 0.1175F, 0.1384F));

		PartDefinition cube_r323 = Rightlowerarm.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(39, 77).addBox(-0.5F, -0.575F, -0.525F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5F, 5.9079F, 0.4299F, 3.1416F, 0.0F, 3.1416F));

		PartDefinition cube_r324 = Rightlowerarm.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(57, 5).addBox(-0.5F, -0.5F, -0.6F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.5F, 1.3F, 0.0F, 3.0543F, 0.0F, 3.1416F));

		PartDefinition cube_r325 = Rightlowerarm.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(25, 77).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 4.3833F, 1.8398F, -3.098F, 0.0F, 3.1416F));

		PartDefinition cube_r326 = Rightlowerarm.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(69, 30).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.5F, 1.3947F, 1.5783F, 3.0543F, 0.0F, 3.1416F));

		PartDefinition cube_r327 = Rightlowerarm.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(87, 49).addBox(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.3F, 0.0F, 2.8798F, 0.0F, 3.1416F));

		PartDefinition Righthand = Rightlowerarm.addOrReplaceChild("Righthand", CubeListBuilder.create(), PartPose.offsetAndRotation(0.7628F, 6.7011F, 0.8624F, 1.2977F, 0.0393F, 0.2329F));

		PartDefinition cube_r328 = Righthand.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(23, 50).addBox(-1.0F, 0.0F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.9F, 0.0399F, -0.5221F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r329 = Righthand.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(0, 33).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4F, 0.1F, -0.1F, -0.0436F, 0.0F, 0.0F));

		PartDefinition Leftupperarm = Bodyfront.addOrReplaceChild("Leftupperarm", CubeListBuilder.create().texOffs(10, 72).mirror().addBox(-0.5F, -0.3353F, -0.4912F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-3.3437F, 3.7589F, -5.6258F, 0.9568F, -0.3344F, 0.6755F));

		PartDefinition cube_r330 = Leftupperarm.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(78, 43).mirror().addBox(-0.5F, -0.1F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 5.2553F, 2.3959F, 0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r331 = Leftupperarm.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(38, 70).mirror().addBox(-0.5F, -1.45F, -1.35F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.008F)).mirror(false), PartPose.offsetAndRotation(0.0F, 3.3472F, 2.5472F, 0.6283F, 0.0F, 0.0F));

		PartDefinition cube_r332 = Leftupperarm.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(33, 68).mirror().addBox(-0.5F, -2.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.9654F, 0.3741F, 0.2793F, 0.0F, 0.0F));

		PartDefinition cube_r333 = Leftupperarm.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(87, 52).mirror().addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(0.0F, 2.6044F, -0.1492F, -2.0508F, 0.0F, 0.0F));

		PartDefinition cube_r334 = Leftupperarm.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(82, 53).mirror().addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.6647F, -0.4912F, -1.2217F, 0.0F, 0.0F));

		PartDefinition Leftlowerarm = Leftupperarm.addOrReplaceChild("Leftlowerarm", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2198F, 6.0201F, 4.1836F, -1.6584F, -0.1175F, -0.1384F));

		PartDefinition cube_r335 = Leftlowerarm.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(39, 77).mirror().addBox(-0.5F, -0.575F, -0.525F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 5.9079F, 0.4299F, 3.1416F, 0.0F, -3.1416F));

		PartDefinition cube_r336 = Leftlowerarm.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(57, 5).mirror().addBox(-0.5F, -0.5F, -0.6F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 1.3F, 0.0F, 3.0543F, 0.0F, -3.1416F));

		PartDefinition cube_r337 = Leftlowerarm.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(25, 77).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 4.3833F, 1.8398F, -3.098F, 0.0F, -3.1416F));

		PartDefinition cube_r338 = Leftlowerarm.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(69, 30).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 1.3947F, 1.5783F, 3.0543F, 0.0F, -3.1416F));

		PartDefinition cube_r339 = Leftlowerarm.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(87, 49).mirror().addBox(-0.5F, -0.5F, -1.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 1.3F, 0.0F, 2.8798F, 0.0F, -3.1416F));

		PartDefinition Lefthand = Leftlowerarm.addOrReplaceChild("Lefthand", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.7628F, 6.7011F, 0.8624F, 1.2977F, -0.0393F, -0.2329F));

		PartDefinition cube_r340 = Lefthand.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(23, 50).mirror().addBox(-1.0F, 0.0F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(-0.008F)).mirror(false), PartPose.offsetAndRotation(0.9F, 0.0399F, -0.5221F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r341 = Lefthand.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(0, 33).mirror().addBox(-0.5F, 0.0F, -1.0F, 1.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.4F, 0.1F, -0.1F, -0.0436F, 0.0F, 0.0F));

		PartDefinition bone = Bodyfront.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(3.3514F, 5.1907F, -5.7233F, -0.0147F, 0.0183F, -0.0692F));

		PartDefinition cube_r342 = bone.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(52, 66).addBox(-1.0199F, -1.0684F, 0.2162F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.689F, -4.5473F, 4.9223F, 0.9334F, 0.0093F, -0.0007F));

		PartDefinition cube_r343 = bone.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(66, 44).addBox(-1.0199F, -1.0684F, -0.2338F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.689F, -4.5473F, 4.9223F, 0.148F, 0.0093F, -0.0007F));

		PartDefinition cube_r344 = bone.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(66, 40).addBox(-1.0199F, -0.0684F, 5.9162F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.6385F, -2.3676F, -0.6505F, 0.5407F, 0.0093F, -0.0007F));

		PartDefinition cube_r345 = bone.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(21, 66).addBox(-1.0161F, -0.179F, 4.4149F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.6385F, -2.3676F, -0.6505F, 0.5233F, 0.0092F, -0.0016F));

		PartDefinition cube_r346 = bone.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(50, 44).addBox(-1.021F, -0.3372F, 1.5993F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.6385F, -2.3676F, -0.6505F, 0.4884F, 0.0093F, -0.0004F));

		PartDefinition cube_r347 = bone.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(78, 59).addBox(-0.5F, -0.3004F, -0.7599F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-1.1281F, -0.6731F, -0.0698F, 0.3786F, 0.4643F, 0.5253F));

		PartDefinition cube_r348 = bone.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(81, 47).addBox(-0.5F, -1.2406F, -0.5925F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-1.1281F, -0.6731F, -0.0698F, -0.1013F, 0.4643F, 0.5253F));

		PartDefinition cube_r349 = bone.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(88, 15).addBox(-0.5F, -0.688F, -0.7219F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-1.1281F, -0.6731F, -0.0698F, -0.3631F, 0.4643F, 0.5253F));

		PartDefinition cube_r350 = bone.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(58, 54).addBox(-1.6543F, -0.2196F, -0.4384F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.6385F, -2.3676F, -0.6505F, 0.5785F, 0.2959F, 0.2672F));

		PartDefinition cube_r351 = bone.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(18, 88).addBox(-1.6462F, 0.4699F, -0.2636F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(82, 56).addBox(-1.6462F, 0.4699F, -1.0636F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6385F, -2.3676F, -0.6505F, 1.2225F, 0.2348F, 0.3219F));

		PartDefinition bone4 = Bodyfront.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.3314F, 5.1907F, -5.7233F, -0.0147F, -0.0183F, 0.0692F));

		PartDefinition cube_r352 = bone4.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(52, 66).mirror().addBox(0.0199F, -1.0684F, 0.2162F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-0.689F, -4.5473F, 4.9223F, 0.9334F, -0.0093F, 0.0007F));

		PartDefinition cube_r353 = bone4.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(66, 44).mirror().addBox(0.0199F, -1.0684F, -0.2338F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.689F, -4.5473F, 4.9223F, 0.148F, -0.0093F, 0.0007F));

		PartDefinition cube_r354 = bone4.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(66, 40).mirror().addBox(0.0199F, -0.0684F, 5.9162F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.6385F, -2.3676F, -0.6505F, 0.5407F, -0.0093F, 0.0007F));

		PartDefinition cube_r355 = bone4.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(21, 66).mirror().addBox(0.0161F, -0.179F, 4.4149F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-0.6385F, -2.3676F, -0.6505F, 0.5233F, -0.0092F, 0.0016F));

		PartDefinition cube_r356 = bone4.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(50, 44).mirror().addBox(0.021F, -0.3372F, 1.5993F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.6385F, -2.3676F, -0.6505F, 0.4884F, -0.0093F, 0.0004F));

		PartDefinition cube_r357 = bone4.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(78, 59).mirror().addBox(-0.5F, -0.3004F, -0.7599F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(1.1281F, -0.6731F, -0.0698F, 0.3786F, -0.4643F, -0.5253F));

		PartDefinition cube_r358 = bone4.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(81, 47).mirror().addBox(-0.5F, -1.2406F, -0.5925F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(1.1281F, -0.6731F, -0.0698F, -0.1013F, -0.4643F, -0.5253F));

		PartDefinition cube_r359 = bone4.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(88, 15).mirror().addBox(-0.5F, -0.688F, -0.7219F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(1.1281F, -0.6731F, -0.0698F, -0.3631F, -0.4643F, -0.5253F));

		PartDefinition cube_r360 = bone4.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(58, 54).mirror().addBox(0.6543F, -0.2196F, -0.4384F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.6385F, -2.3676F, -0.6505F, 0.5785F, -0.2959F, -0.2672F));

		PartDefinition cube_r361 = bone4.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(18, 88).mirror().addBox(0.6462F, 0.4699F, -0.2636F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(82, 56).mirror().addBox(0.6462F, 0.4699F, -1.0636F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6385F, -2.3676F, -0.6505F, 1.2225F, -0.2348F, -0.3219F));

		PartDefinition Tailbase = Hips.addOrReplaceChild("Tailbase", CubeListBuilder.create().texOffs(12, 39).addBox(-0.5F, -0.6302F, -0.0406F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1625F, 4.942F, -0.1171F, 0.1734F, -0.0203F));

		PartDefinition cube_r362 = Tailbase.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(76, 86).addBox(0.0F, -1.5082F, -2.5156F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(73, 86).addBox(0.0F, 0.2918F, -0.5156F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.2698F, 2.7594F, 0.8116F, 0.0F, 0.0F));

		PartDefinition cube_r363 = Tailbase.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(5, 45).mirror().addBox(-2.05F, 0.0F, -6.5F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.1302F, 6.4594F, 0.0F, 0.0436F, 0.0F));

		PartDefinition cube_r364 = Tailbase.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(5, 45).addBox(0.05F, 0.0F, -6.5F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1302F, 6.4594F, 0.0F, -0.0436F, 0.0F));

		PartDefinition cube_r365 = Tailbase.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(93, 36).addBox(0.0F, -1.6235F, 0.0045F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6581F, -0.0435F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r366 = Tailbase.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(23, 93).addBox(0.0F, -1.366F, 0.0045F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6581F, 1.9565F, -0.0611F, 0.0F, 0.0F));

		PartDefinition tail2 = Tailbase.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(20, 33).addBox(-0.5F, -0.9721F, 0.003F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3039F, 3.964F, 0.1418F, 0.1728F, 0.0245F));

		PartDefinition cube_r367 = tail2.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(44, 26).mirror().addBox(-1.95F, 0.0F, -2.5F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.4721F, 2.503F, 0.0F, 0.0436F, 0.0F));

		PartDefinition cube_r368 = tail2.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(44, 26).addBox(-0.05F, 0.0F, -2.5F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4721F, 2.503F, 0.0F, -0.0436F, 0.0F));

		PartDefinition cube_r369 = tail2.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(30, 88).addBox(0.0F, 0.0303F, -0.3796F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0279F, 3.603F, 0.7069F, 0.0F, 0.0F));

		PartDefinition cube_r370 = tail2.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(86, 41).addBox(0.0F, 0.2899F, -0.3899F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3328F, 1.0043F, 0.6545F, 0.0F, 0.0F));

		PartDefinition cube_r371 = tail2.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(51, 36).addBox(0.0F, -1.1706F, 0.0087F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.7803F, 1.9979F, -0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r372 = tail2.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(26, 93).addBox(0.0F, -1.3334F, 0.0055F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.9F, 0.0F, -0.1658F, 0.0F, 0.0F));

		PartDefinition Tailmiddlebase = tail2.addOrReplaceChild("Tailmiddlebase", CubeListBuilder.create().texOffs(91, 93).addBox(0.0F, -1.8106F, 1.9416F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0002F, 3.9854F, 0.0093F, 0.0873F, 0.0008F));

		PartDefinition cube_r373 = Tailmiddlebase.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(26, 0).addBox(-0.5F, -0.5F, -0.9F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, -0.4962F, 0.8873F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r374 = Tailmiddlebase.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(0, 94).addBox(0.0F, -0.9F, 0.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8783F, 3.9666F, -0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r375 = Tailmiddlebase.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(93, 82).addBox(0.0F, 0.3F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1724F, 4.5464F, 0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r376 = Tailmiddlebase.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(29, 93).addBox(0.0F, 0.0F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0698F, 2.5511F, 0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r377 = Tailmiddlebase.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(93, 79).addBox(0.0F, -1.3206F, 0.0087F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.548F, -0.0144F, 0.0436F, 0.0F, 0.0F));

		PartDefinition tail = Tailmiddlebase.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.5229F, 4.9076F, -0.134F, 0.2163F, -0.0289F));

		PartDefinition cube_r378 = tail.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(93, 90).addBox(0.0F, -0.9F, 2.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3554F, -0.941F, -0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r379 = tail.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(39, 0).addBox(-0.5F, -0.5F, 6.1F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.1267F, -6.0203F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r380 = tail.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(88, 93).addBox(0.0F, 0.2F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0337F, 1.7032F, 0.3054F, 0.0F, 0.0F));

		PartDefinition Rightthigh = Hips.addOrReplaceChild("Rightthigh", CubeListBuilder.create(), PartPose.offsetAndRotation(2.3F, 1.2425F, -0.1001F, -0.6812F, 0.0F, 0.0F));

		PartDefinition cube_r381 = Rightthigh.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(69, 9).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, -0.1148F, -1.1669F, 0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r382 = Rightthigh.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(67, 20).addBox(-1.3F, -1.5F, -0.1F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.5F, 0.6637F, 0.1192F, 0.9599F, 0.0F, 0.0F));

		PartDefinition cube_r383 = Rightthigh.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(50, 70).addBox(-0.5F, 0.9662F, 0.2095F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.5F, 3.4391F, -0.8923F, 0.1614F, 0.0F, 0.0F));

		PartDefinition cube_r384 = Rightthigh.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(55, 70).addBox(-0.5F, -0.0016F, 0.4433F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(50, 88).addBox(-0.5F, -0.0016F, -0.0567F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.5F, 3.4391F, -0.8923F, 0.0742F, 0.0F, 0.0F));

		PartDefinition cube_r385 = Rightthigh.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(68, 60).addBox(-0.5F, -0.4F, -0.7F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.5F, 11.4119F, 2.6762F, -2.378F, 0.0F, 0.0F));

		PartDefinition cube_r386 = Rightthigh.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(0, 54).addBox(-0.5F, -0.6F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.5F, 12.0629F, 2.8663F, -1.9068F, 0.0F, 0.0F));

		PartDefinition cube_r387 = Rightthigh.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(20, 26).addBox(-0.5F, -0.9861F, 2.3597F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.5F, 3.4391F, -0.8923F, -1.2959F, 0.0F, 0.0F));

		PartDefinition cube_r388 = Rightthigh.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(45, 39).addBox(-0.5F, 0.105F, 0.0748F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(0.5F, 9.4551F, 1.5689F, -1.2697F, 0.0F, 0.0F));

		PartDefinition cube_r389 = Rightthigh.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(48, 50).addBox(-0.5F, -0.3638F, 3.9357F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.5F, 3.4391F, -0.8923F, -1.2523F, 0.0F, 0.0F));

		PartDefinition cube_r390 = Rightthigh.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(39, 50).addBox(-0.5F, -0.8135F, 0.9824F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.5F, 3.4391F, -0.8923F, -1.3657F, 0.0F, 0.0F));

		PartDefinition cube_r391 = Rightthigh.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(25, 87).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.5F, -0.0273F, 0.998F, 1.2392F, 0.0F, 0.0F));

		PartDefinition cube_r392 = Rightthigh.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(88, 12).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.5F, -0.8612F, 0.446F, 0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r393 = Rightthigh.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(78, 39).addBox(-0.5F, -5.35F, -0.375F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(0.5F, 4.4322F, -0.5506F, -0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r394 = Rightthigh.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(5, 70).addBox(-0.5F, -1.0F, 0.75F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.5F, 1.4322F, -1.0506F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r395 = Rightthigh.addOrReplaceChild("cube_r395", CubeListBuilder.create().texOffs(19, 70).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.4322F, -1.0506F, 0.0436F, 0.0F, 0.0F));

		PartDefinition Rightshin = Rightthigh.addOrReplaceChild("Rightshin", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, 12.6823F, 4.3077F, 1.6881F, 0.0F, 0.0F));

		PartDefinition cube_r396 = Rightshin.addOrReplaceChild("cube_r396", CubeListBuilder.create().texOffs(45, 68).addBox(-0.5F, -5.6969F, -1.3557F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(0.7F, 5.3818F, -0.3752F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r397 = Rightshin.addOrReplaceChild("cube_r397", CubeListBuilder.create().texOffs(52, 5).addBox(-0.5F, -5.7241F, -0.7955F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.7F, 5.3818F, -0.3752F, -0.192F, 0.0F, 0.0F));

		PartDefinition cube_r398 = Rightshin.addOrReplaceChild("cube_r398", CubeListBuilder.create().texOffs(69, 23).addBox(-0.5F, -5.5434F, -1.7991F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.199F)), PartPose.offsetAndRotation(0.7F, 5.3818F, -0.3752F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r399 = Rightshin.addOrReplaceChild("cube_r399", CubeListBuilder.create().texOffs(21, 0).addBox(-0.5F, -0.1535F, -0.6966F, 1.0F, 14.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.7F, 5.3818F, -0.3752F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r400 = Rightshin.addOrReplaceChild("cube_r400", CubeListBuilder.create().texOffs(29, 73).addBox(-0.5F, -1.6463F, -0.6891F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.7F, 5.3818F, -0.3752F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r401 = Rightshin.addOrReplaceChild("cube_r401", CubeListBuilder.create().texOffs(82, 70).addBox(-0.5F, 0.6F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F))
				.texOffs(60, 82).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.5F, 1.1978F, -1.0655F, 0.4058F, 0.0F, 0.0F));

		PartDefinition cube_r402 = Rightshin.addOrReplaceChild("cube_r402", CubeListBuilder.create().texOffs(75, 76).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.5F, 0.1979F, -1.0786F, 1.5839F, 0.0F, 0.0F));

		PartDefinition cube_r403 = Rightshin.addOrReplaceChild("cube_r403", CubeListBuilder.create().texOffs(86, 85).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.5F, -0.5456F, -0.2436F, 2.762F, 0.0F, 0.0F));

		PartDefinition cube_r404 = Rightshin.addOrReplaceChild("cube_r404", CubeListBuilder.create().texOffs(86, 46).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.5F, -0.3849F, 0.7434F, -1.7322F, 0.0F, 0.0F));

		PartDefinition cube_r405 = Rightshin.addOrReplaceChild("cube_r405", CubeListBuilder.create().texOffs(73, 16).addBox(-0.5F, -2.35F, -0.625F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.5F, 1.9423F, 0.0382F, -0.5541F, 0.0F, 0.0F));

		PartDefinition cube_r406 = Rightshin.addOrReplaceChild("cube_r406", CubeListBuilder.create().texOffs(76, 47).addBox(-0.5F, -1.65F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.5F, 1.9423F, 0.0382F, -0.336F, 0.0F, 0.0F));

		PartDefinition cube_r407 = Rightshin.addOrReplaceChild("cube_r407", CubeListBuilder.create().texOffs(0, 44).addBox(-0.5F, -8.0F, -1.0F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(-0.5F, 8.96F, 0.0793F, -0.0654F, 0.0F, 0.0F));

		PartDefinition cube_r408 = Rightshin.addOrReplaceChild("cube_r408", CubeListBuilder.create().texOffs(7, 33).addBox(-0.5F, 5.0F, -0.2F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.5F, 3.8984F, -0.0612F, -0.1309F, 0.0F, 0.0F));

		PartDefinition Rightankle = Rightshin.addOrReplaceChild("Rightankle", CubeListBuilder.create().texOffs(13, 26).addBox(-1.0F, -0.3F, -0.5F, 2.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.01F, 19.274F, -2.011F, -0.6356F, 0.0F, 0.0F));

		PartDefinition cube_r409 = Rightankle.addOrReplaceChild("cube_r409", CubeListBuilder.create().texOffs(77, 51).addBox(-0.5F, -0.2555F, -0.7527F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.821F, 9.1696F, 0.6964F, 0.9152F, -0.0136F, 0.1565F));

		PartDefinition cube_r410 = Rightankle.addOrReplaceChild("cube_r410", CubeListBuilder.create().texOffs(10, 76).addBox(-0.5F, -1.7445F, -0.7527F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.821F, 9.1696F, 0.6964F, 0.2607F, -0.0136F, 0.1565F));

		PartDefinition Rightfoot = Rightankle.addOrReplaceChild("Rightfoot", CubeListBuilder.create().texOffs(26, 7).addBox(-1.9F, -0.4F, -2.7F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 10.623F, 0.0038F, -0.1417F, 0.0F, 0.0F));

		PartDefinition Rightfoot2 = Rightfoot.addOrReplaceChild("Rightfoot2", CubeListBuilder.create().texOffs(0, 11).addBox(-1.9F, -0.8F, -5.0F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3916F, -2.7038F, -0.0195F, 0.0F, 0.0F));

		PartDefinition Leftthigh = Hips.addOrReplaceChild("Leftthigh", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.3F, 1.2425F, -0.1001F, -1.423F, 0.0F, 0.0F));

		PartDefinition cube_r411 = Leftthigh.addOrReplaceChild("cube_r411", CubeListBuilder.create().texOffs(69, 9).mirror().addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.2F, -0.1148F, -1.1669F, 0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r412 = Leftthigh.addOrReplaceChild("cube_r412", CubeListBuilder.create().texOffs(67, 20).mirror().addBox(-0.7F, -1.5F, -0.1F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6637F, 0.1192F, 0.9599F, 0.0F, 0.0F));

		PartDefinition cube_r413 = Leftthigh.addOrReplaceChild("cube_r413", CubeListBuilder.create().texOffs(50, 70).mirror().addBox(-0.5F, 0.9662F, 0.2095F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 3.4391F, -0.8923F, 0.1614F, 0.0F, 0.0F));

		PartDefinition cube_r414 = Leftthigh.addOrReplaceChild("cube_r414", CubeListBuilder.create().texOffs(55, 70).mirror().addBox(-0.5F, -0.0016F, 0.4433F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(50, 88).mirror().addBox(-0.5F, -0.0016F, -0.0567F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 3.4391F, -0.8923F, 0.0742F, 0.0F, 0.0F));

		PartDefinition cube_r415 = Leftthigh.addOrReplaceChild("cube_r415", CubeListBuilder.create().texOffs(68, 60).mirror().addBox(-0.5F, -0.4F, -0.7F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 11.4119F, 2.6762F, -2.378F, 0.0F, 0.0F));

		PartDefinition cube_r416 = Leftthigh.addOrReplaceChild("cube_r416", CubeListBuilder.create().texOffs(0, 54).mirror().addBox(-0.5F, -0.6F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 12.0629F, 2.8663F, -1.9068F, 0.0F, 0.0F));

		PartDefinition cube_r417 = Leftthigh.addOrReplaceChild("cube_r417", CubeListBuilder.create().texOffs(20, 26).mirror().addBox(-0.5F, -0.9861F, 2.3597F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 3.4391F, -0.8923F, -1.2959F, 0.0F, 0.0F));

		PartDefinition cube_r418 = Leftthigh.addOrReplaceChild("cube_r418", CubeListBuilder.create().texOffs(45, 39).mirror().addBox(-0.5F, 0.105F, 0.0748F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.013F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 9.4551F, 1.5689F, -1.2697F, 0.0F, 0.0F));

		PartDefinition cube_r419 = Leftthigh.addOrReplaceChild("cube_r419", CubeListBuilder.create().texOffs(48, 50).mirror().addBox(-0.5F, -0.3638F, 3.9357F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 3.4391F, -0.8923F, -1.2523F, 0.0F, 0.0F));

		PartDefinition cube_r420 = Leftthigh.addOrReplaceChild("cube_r420", CubeListBuilder.create().texOffs(39, 50).mirror().addBox(-0.5F, -0.8135F, 0.9824F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 3.4391F, -0.8923F, -1.3657F, 0.0F, 0.0F));

		PartDefinition cube_r421 = Leftthigh.addOrReplaceChild("cube_r421", CubeListBuilder.create().texOffs(25, 87).mirror().addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.0273F, 0.998F, 1.2392F, 0.0F, 0.0F));

		PartDefinition cube_r422 = Leftthigh.addOrReplaceChild("cube_r422", CubeListBuilder.create().texOffs(88, 12).mirror().addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.8612F, 0.446F, 0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r423 = Leftthigh.addOrReplaceChild("cube_r423", CubeListBuilder.create().texOffs(78, 39).mirror().addBox(-0.5F, -5.35F, -0.375F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.013F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 4.4322F, -0.5506F, -0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r424 = Leftthigh.addOrReplaceChild("cube_r424", CubeListBuilder.create().texOffs(5, 70).mirror().addBox(-0.5F, -1.0F, 0.75F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.008F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 1.4322F, -1.0506F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r425 = Leftthigh.addOrReplaceChild("cube_r425", CubeListBuilder.create().texOffs(19, 70).mirror().addBox(-0.5F, -1.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 1.4322F, -1.0506F, 0.0436F, 0.0F, 0.0F));

		PartDefinition Leftshin = Leftthigh.addOrReplaceChild("Leftshin", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, 12.6823F, 4.3077F, 2.4735F, 0.0F, 0.0F));

		PartDefinition cube_r426 = Leftshin.addOrReplaceChild("cube_r426", CubeListBuilder.create().texOffs(45, 68).mirror().addBox(-0.5F, -5.6969F, -1.3557F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-0.7F, 5.3818F, -0.3752F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r427 = Leftshin.addOrReplaceChild("cube_r427", CubeListBuilder.create().texOffs(52, 5).mirror().addBox(-0.5F, -5.7241F, -0.7955F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-0.7F, 5.3818F, -0.3752F, -0.192F, 0.0F, 0.0F));

		PartDefinition cube_r428 = Leftshin.addOrReplaceChild("cube_r428", CubeListBuilder.create().texOffs(69, 23).mirror().addBox(-0.5F, -5.5434F, -1.7991F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.199F)).mirror(false), PartPose.offsetAndRotation(-0.7F, 5.3818F, -0.3752F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r429 = Leftshin.addOrReplaceChild("cube_r429", CubeListBuilder.create().texOffs(21, 0).mirror().addBox(-0.5F, -0.1535F, -0.6966F, 1.0F, 14.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-0.7F, 5.3818F, -0.3752F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r430 = Leftshin.addOrReplaceChild("cube_r430", CubeListBuilder.create().texOffs(29, 73).mirror().addBox(-0.5F, -1.6463F, -0.6891F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.7F, 5.3818F, -0.3752F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r431 = Leftshin.addOrReplaceChild("cube_r431", CubeListBuilder.create().texOffs(82, 70).mirror().addBox(-0.5F, 0.6F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false)
				.texOffs(60, 82).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.5F, 1.1978F, -1.0655F, 0.4058F, 0.0F, 0.0F));

		PartDefinition cube_r432 = Leftshin.addOrReplaceChild("cube_r432", CubeListBuilder.create().texOffs(75, 76).mirror().addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(0.5F, 0.1979F, -1.0786F, 1.5839F, 0.0F, 0.0F));

		PartDefinition cube_r433 = Leftshin.addOrReplaceChild("cube_r433", CubeListBuilder.create().texOffs(86, 85).mirror().addBox(-0.5F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.5F, -0.5456F, -0.2436F, 2.762F, 0.0F, 0.0F));

		PartDefinition cube_r434 = Leftshin.addOrReplaceChild("cube_r434", CubeListBuilder.create().texOffs(86, 46).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.5F, -0.3849F, 0.7434F, -1.7322F, 0.0F, 0.0F));

		PartDefinition cube_r435 = Leftshin.addOrReplaceChild("cube_r435", CubeListBuilder.create().texOffs(73, 16).mirror().addBox(-0.5F, -2.35F, -0.625F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.5F, 1.9423F, 0.0382F, -0.5541F, 0.0F, 0.0F));

		PartDefinition cube_r436 = Leftshin.addOrReplaceChild("cube_r436", CubeListBuilder.create().texOffs(76, 47).mirror().addBox(-0.5F, -1.65F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(0.5F, 1.9423F, 0.0382F, -0.336F, 0.0F, 0.0F));

		PartDefinition cube_r437 = Leftshin.addOrReplaceChild("cube_r437", CubeListBuilder.create().texOffs(0, 44).mirror().addBox(-0.5F, -8.0F, -1.0F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.013F)).mirror(false), PartPose.offsetAndRotation(0.5F, 8.96F, 0.0793F, -0.0654F, 0.0F, 0.0F));

		PartDefinition cube_r438 = Leftshin.addOrReplaceChild("cube_r438", CubeListBuilder.create().texOffs(7, 33).mirror().addBox(-0.5F, 5.0F, -0.2F, 1.0F, 10.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(0.5F, 3.8984F, -0.0612F, -0.1309F, 0.0F, 0.0F));

		PartDefinition Leftankle = Leftshin.addOrReplaceChild("Leftankle", CubeListBuilder.create().texOffs(13, 26).mirror().addBox(-1.0F, -0.3F, -0.5F, 2.0F, 11.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.01F, 19.274F, -2.011F, -1.421F, 0.0F, 0.0F));

		PartDefinition cube_r439 = Leftankle.addOrReplaceChild("cube_r439", CubeListBuilder.create().texOffs(77, 51).mirror().addBox(-0.5F, -0.2555F, -0.7527F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(0.821F, 9.1696F, 0.6964F, 0.9152F, 0.0136F, -0.1565F));

		PartDefinition cube_r440 = Leftankle.addOrReplaceChild("cube_r440", CubeListBuilder.create().texOffs(10, 76).mirror().addBox(-0.5F, -1.7445F, -0.7527F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.821F, 9.1696F, 0.6964F, 0.2607F, 0.0136F, -0.1565F));

		PartDefinition Leftfoot = Leftankle.addOrReplaceChild("Leftfoot", CubeListBuilder.create().texOffs(26, 7).mirror().addBox(-2.1F, -0.4F, -2.7F, 4.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 10.623F, 0.0038F, 1.7345F, 0.0F, 0.0F));

		PartDefinition Leftfoot2 = Leftfoot.addOrReplaceChild("Leftfoot2", CubeListBuilder.create().texOffs(0, 11).mirror().addBox(-2.1F, -0.8F, -5.0F, 4.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.3916F, -2.7038F, -0.2377F, 0.0F, 0.0F));

		PartDefinition bone2 = Hips.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.8119F, -1.0864F, -0.0383F, -0.1394F, -0.037F, 0.1621F));

		PartDefinition cube_r441 = bone2.addOrReplaceChild("cube_r441", CubeListBuilder.create().texOffs(57, 49).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0785F, 1.3508F, -3.3153F, 3.1416F, -0.0349F, -0.4363F));

		PartDefinition cube_r442 = bone2.addOrReplaceChild("cube_r442", CubeListBuilder.create().texOffs(21, 57).addBox(-0.5F, -1.2F, 0.3F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.5834F, -0.058F, -3.1845F, -2.5307F, -0.0349F, -0.4363F));

		PartDefinition cube_r443 = bone2.addOrReplaceChild("cube_r443", CubeListBuilder.create().texOffs(87, 71).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.4932F, 2.0476F, -5.6445F, -2.2166F, -0.0349F, -0.4363F));

		PartDefinition cube_r444 = bone2.addOrReplaceChild("cube_r444", CubeListBuilder.create().texOffs(77, 55).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(0.1254F, 1.2233F, -6.0747F, -1.1257F, -0.0349F, -0.4363F));

		PartDefinition cube_r445 = bone2.addOrReplaceChild("cube_r445", CubeListBuilder.create().texOffs(87, 68).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.2734F, 0.346F, -6.3418F, 0.2705F, -0.0349F, -0.4363F));

		PartDefinition cube_r446 = bone2.addOrReplaceChild("cube_r446", CubeListBuilder.create().texOffs(65, 87).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.6938F, -0.5599F, -6.3941F, 1.6232F, -0.0349F, -0.4363F));

		PartDefinition cube_r447 = bone2.addOrReplaceChild("cube_r447", CubeListBuilder.create().texOffs(33, 64).addBox(-0.5F, -1.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.9789F, -1.1062F, -5.6066F, 2.234F, -0.0349F, -0.4363F));

		PartDefinition cube_r448 = bone2.addOrReplaceChild("cube_r448", CubeListBuilder.create().texOffs(0, 70).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-1.2207F, -1.5535F, -4.7455F, -2.6093F, -0.0349F, -0.4363F));

		PartDefinition cube_r449 = bone2.addOrReplaceChild("cube_r449", CubeListBuilder.create().texOffs(14, 63).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-1.3814F, -1.8195F, -3.795F, -1.2566F, -0.0349F, -0.4363F));

		PartDefinition cube_r450 = bone2.addOrReplaceChild("cube_r450", CubeListBuilder.create().texOffs(43, 6).addBox(-0.5F, -2.0F, -2.7F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.4804F, 0.3137F, -1.3603F, -0.1222F, -0.0349F, -0.4363F));

		PartDefinition cube_r451 = bone2.addOrReplaceChild("cube_r451", CubeListBuilder.create().texOffs(83, 13).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.5179F, 0.2189F, -1.534F, -0.7505F, -0.0349F, -0.4363F));

		PartDefinition cube_r452 = bone2.addOrReplaceChild("cube_r452", CubeListBuilder.create().texOffs(83, 0).addBox(-0.5F, 0.7F, -0.45F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.4925F, 5.7706F, 3.4992F, -2.8893F, 0.0281F, -0.0831F));

		PartDefinition cube_r453 = bone2.addOrReplaceChild("cube_r453", CubeListBuilder.create().texOffs(35, 87).addBox(-0.5F, -0.15F, 1.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.5041F, 5.0631F, 5.1759F, -2.7148F, 0.0281F, -0.0831F));

		PartDefinition cube_r454 = bone2.addOrReplaceChild("cube_r454", CubeListBuilder.create().texOffs(66, 36).addBox(-0.5F, -0.5F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.5041F, 5.0631F, 5.1759F, -2.9766F, 0.0281F, -0.0831F));

		PartDefinition cube_r455 = bone2.addOrReplaceChild("cube_r455", CubeListBuilder.create().texOffs(28, 60).addBox(-0.5F, -3.3F, -0.65F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5466F, 4.9139F, 4.1123F, -1.7985F, 0.0281F, -0.0831F));

		PartDefinition cube_r456 = bone2.addOrReplaceChild("cube_r456", CubeListBuilder.create().texOffs(0, 63).addBox(-0.5936F, -0.8238F, -2.3978F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.6684F, 3.0797F, 1.879F, 2.5648F, 0.0281F, -0.0831F));

		PartDefinition cube_r457 = bone2.addOrReplaceChild("cube_r457", CubeListBuilder.create().texOffs(59, 12).addBox(-0.5276F, -0.6954F, -0.6675F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.6684F, 3.0797F, 1.879F, 2.304F, -0.034F, -0.0079F));

		PartDefinition cube_r458 = bone2.addOrReplaceChild("cube_r458", CubeListBuilder.create().texOffs(78, 16).addBox(-0.5F, -1.5F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.6593F, 2.4615F, 1.4185F, 0.1571F, -0.0349F, 0.0F));

		PartDefinition cube_r459 = bone2.addOrReplaceChild("cube_r459", CubeListBuilder.create().texOffs(55, 25).addBox(-0.5F, -0.2F, -1.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.6212F, 2.5861F, 0.3263F, 0.8116F, -0.0349F, 0.0F));

		PartDefinition cube_r460 = bone2.addOrReplaceChild("cube_r460", CubeListBuilder.create().texOffs(23, 44).addBox(-0.5F, -3.6F, -0.325F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.5887F, 4.8056F, -0.6029F, 0.1134F, -0.0349F, 0.0F));

		PartDefinition cube_r461 = bone2.addOrReplaceChild("cube_r461", CubeListBuilder.create().texOffs(7, 63).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.5102F, 4.31F, -1.5024F, 1.6583F, -0.0114F, -0.033F));

		PartDefinition cube_r462 = bone2.addOrReplaceChild("cube_r462", CubeListBuilder.create().texOffs(72, 56).addBox(-0.5107F, -0.6798F, -0.1525F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.4949F, 4.6564F, -0.8981F, 0.8292F, -0.0114F, -0.033F));

		PartDefinition cube_r463 = bone2.addOrReplaceChild("cube_r463", CubeListBuilder.create().texOffs(64, 48).addBox(-0.2002F, -4.316F, -3.8026F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(-0.7237F, 7.8653F, 1.503F, 2.6879F, -0.0079F, -0.1649F));

		PartDefinition cube_r464 = bone2.addOrReplaceChild("cube_r464", CubeListBuilder.create().texOffs(45, 64).addBox(-0.2002F, -4.7677F, 3.014F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(-0.7237F, 7.8653F, 1.503F, -2.2862F, -0.0079F, -0.1649F));

		PartDefinition cube_r465 = bone2.addOrReplaceChild("cube_r465", CubeListBuilder.create().texOffs(13, 88).addBox(-0.2002F, -0.517F, 5.8647F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.7237F, 7.8653F, 1.503F, -1.5881F, -0.0079F, -0.1649F));

		PartDefinition cube_r466 = bone2.addOrReplaceChild("cube_r466", CubeListBuilder.create().texOffs(83, 10).addBox(-0.2002F, -5.9605F, -2.0738F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(-0.7237F, 7.8653F, 1.503F, 2.8625F, -0.0079F, -0.1649F));

		PartDefinition cube_r467 = bone2.addOrReplaceChild("cube_r467", CubeListBuilder.create().texOffs(10, 83).addBox(-0.2002F, 1.3512F, -5.2418F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F))
				.texOffs(83, 7).addBox(-0.2002F, 0.8512F, -5.2418F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(-0.7237F, 7.8653F, 1.503F, 1.3353F, -0.0079F, -0.1649F));

		PartDefinition cube_r468 = bone2.addOrReplaceChild("cube_r468", CubeListBuilder.create().texOffs(54, 36).addBox(-0.2002F, -0.2325F, -0.5355F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.7237F, 7.8653F, 1.503F, 0.0699F, -0.0079F, -0.1649F));

		PartDefinition cube_r469 = bone2.addOrReplaceChild("cube_r469", CubeListBuilder.create().texOffs(54, 15).addBox(-0.2002F, -0.0904F, -0.9042F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(-0.7237F, 7.8653F, 1.503F, 0.1834F, -0.0079F, -0.1649F));

		PartDefinition cube_r470 = bone2.addOrReplaceChild("cube_r470", CubeListBuilder.create().texOffs(69, 4).addBox(-0.5024F, -0.0434F, -0.2732F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F))
				.texOffs(78, 0).addBox(-0.5024F, 0.9111F, 0.1147F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(-0.4949F, 5.3564F, 0.0019F, 0.323F, -0.0079F, -0.034F));

		PartDefinition cube_r471 = bone2.addOrReplaceChild("cube_r471", CubeListBuilder.create().texOffs(78, 12).addBox(-0.5F, -1.9F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(-0.4857F, 5.9932F, 1.2851F, 0.5412F, -0.0079F, -0.034F));

		PartDefinition cube_r472 = bone2.addOrReplaceChild("cube_r472", CubeListBuilder.create().texOffs(59, 0).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5326F, 2.3851F, -2.2094F, -0.8901F, -0.0349F, 0.0F));

		PartDefinition cube_r473 = bone2.addOrReplaceChild("cube_r473", CubeListBuilder.create().texOffs(7, 59).addBox(-0.5F, -1.7F, -0.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5675F, 2.7432F, -1.2091F, 0.3752F, -0.0349F, 0.0F));

		PartDefinition cube_r474 = bone2.addOrReplaceChild("cube_r474", CubeListBuilder.create().texOffs(42, 32).addBox(-0.9997F, -2.0655F, -1.9211F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1018F, 0.0856F, 0.3707F, 0.0698F, -0.0349F, -0.4363F));

		PartDefinition cube_r475 = bone2.addOrReplaceChild("cube_r475", CubeListBuilder.create().texOffs(0, 88).addBox(-0.5F, -0.5F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5726F, 0.1148F, 1.2898F, 2.2664F, 0.064F, -0.437F));

		PartDefinition cube_r476 = bone2.addOrReplaceChild("cube_r476", CubeListBuilder.create().texOffs(40, 64).addBox(-0.5F, -3.0F, -0.4F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.581F, -0.1277F, 2.7734F, 1.7865F, 0.064F, -0.437F));

		PartDefinition cube_r477 = bone2.addOrReplaceChild("cube_r477", CubeListBuilder.create().texOffs(73, 12).addBox(-0.094F, 1.7544F, -1.9291F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.947F, -1.727F, 0.3707F, 1.6119F, 0.064F, -0.437F));

		PartDefinition cube_r478 = bone2.addOrReplaceChild("cube_r478", CubeListBuilder.create().texOffs(59, 36).addBox(-0.094F, 1.3316F, -0.2456F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F))
				.texOffs(5, 49).addBox(-0.0939F, 0.3467F, -0.6507F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-1.947F, -1.727F, 0.3707F, 0.0848F, 0.064F, -0.437F));

		PartDefinition cube_r479 = bone2.addOrReplaceChild("cube_r479", CubeListBuilder.create().texOffs(14, 49).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(-0.7579F, -0.8946F, 5.339F, -3.1092F, 0.064F, -0.437F));

		PartDefinition cube_r480 = bone2.addOrReplaceChild("cube_r480", CubeListBuilder.create().texOffs(83, 38).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(-1.0775F, -1.4642F, 4.5818F, 2.4322F, 0.064F, -0.437F));

		PartDefinition cube_r481 = bone2.addOrReplaceChild("cube_r481", CubeListBuilder.create().texOffs(87, 55).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(-1.2809F, -1.7583F, 3.6479F, 1.2105F, 0.064F, -0.437F));

		PartDefinition cube_r482 = bone2.addOrReplaceChild("cube_r482", CubeListBuilder.create().texOffs(83, 16).addBox(-0.094F, -0.0731F, 2.3188F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(-1.947F, -1.727F, 0.3707F, -0.0985F, 0.064F, -0.437F));

		PartDefinition bone3 = Hips.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.8119F, -1.0864F, -0.0383F, -0.1394F, 0.037F, -0.1621F));

		PartDefinition cube_r483 = bone3.addOrReplaceChild("cube_r483", CubeListBuilder.create().texOffs(57, 49).mirror().addBox(-0.5F, 0.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.0785F, 1.3508F, -3.3153F, 3.1416F, 0.0349F, 0.4363F));

		PartDefinition cube_r484 = bone3.addOrReplaceChild("cube_r484", CubeListBuilder.create().texOffs(21, 57).mirror().addBox(-0.5F, -1.2F, 0.3F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(0.5834F, -0.058F, -3.1845F, -2.5307F, 0.0349F, 0.4363F));

		PartDefinition cube_r485 = bone3.addOrReplaceChild("cube_r485", CubeListBuilder.create().texOffs(87, 71).mirror().addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.4932F, 2.0476F, -5.6445F, -2.2166F, 0.0349F, 0.4363F));

		PartDefinition cube_r486 = bone3.addOrReplaceChild("cube_r486", CubeListBuilder.create().texOffs(77, 55).mirror().addBox(-0.5F, -2.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(-0.1254F, 1.2233F, -6.0747F, -1.1257F, 0.0349F, 0.4363F));

		PartDefinition cube_r487 = bone3.addOrReplaceChild("cube_r487", CubeListBuilder.create().texOffs(87, 68).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.2734F, 0.346F, -6.3418F, 0.2705F, 0.0349F, 0.4363F));

		PartDefinition cube_r488 = bone3.addOrReplaceChild("cube_r488", CubeListBuilder.create().texOffs(65, 87).mirror().addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(0.6938F, -0.5599F, -6.3941F, 1.6232F, 0.0349F, 0.4363F));

		PartDefinition cube_r489 = bone3.addOrReplaceChild("cube_r489", CubeListBuilder.create().texOffs(33, 64).mirror().addBox(-0.5F, -1.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.9789F, -1.1062F, -5.6066F, 2.234F, 0.0349F, 0.4363F));

		PartDefinition cube_r490 = bone3.addOrReplaceChild("cube_r490", CubeListBuilder.create().texOffs(0, 70).mirror().addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(1.2207F, -1.5535F, -4.7455F, -2.6093F, 0.0349F, 0.4363F));

		PartDefinition cube_r491 = bone3.addOrReplaceChild("cube_r491", CubeListBuilder.create().texOffs(14, 63).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(1.3814F, -1.8195F, -3.795F, -1.2566F, 0.0349F, 0.4363F));

		PartDefinition cube_r492 = bone3.addOrReplaceChild("cube_r492", CubeListBuilder.create().texOffs(43, 6).mirror().addBox(-0.5F, -2.0F, -2.7F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(0.4804F, 0.3137F, -1.3603F, -0.1222F, 0.0349F, 0.4363F));

		PartDefinition cube_r493 = bone3.addOrReplaceChild("cube_r493", CubeListBuilder.create().texOffs(83, 13).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.5179F, 0.2189F, -1.534F, -0.7505F, 0.0349F, 0.4363F));

		PartDefinition cube_r494 = bone3.addOrReplaceChild("cube_r494", CubeListBuilder.create().texOffs(83, 0).mirror().addBox(-0.5F, 0.7F, -0.45F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.4925F, 5.7706F, 3.4992F, -2.8893F, -0.0281F, 0.0831F));

		PartDefinition cube_r495 = bone3.addOrReplaceChild("cube_r495", CubeListBuilder.create().texOffs(35, 87).mirror().addBox(-0.5F, -0.15F, 1.25F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.5041F, 5.0631F, 5.1759F, -2.7148F, -0.0281F, 0.0831F));

		PartDefinition cube_r496 = bone3.addOrReplaceChild("cube_r496", CubeListBuilder.create().texOffs(66, 36).mirror().addBox(-0.5F, -0.5F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.5041F, 5.0631F, 5.1759F, -2.9766F, -0.0281F, 0.0831F));

		PartDefinition cube_r497 = bone3.addOrReplaceChild("cube_r497", CubeListBuilder.create().texOffs(28, 60).mirror().addBox(-0.5F, -3.3F, -0.65F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5466F, 4.9139F, 4.1123F, -1.7985F, -0.0281F, 0.0831F));

		PartDefinition cube_r498 = bone3.addOrReplaceChild("cube_r498", CubeListBuilder.create().texOffs(0, 63).mirror().addBox(-0.4064F, -0.8238F, -2.3978F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.6684F, 3.0797F, 1.879F, 2.5648F, -0.0281F, 0.0831F));

		PartDefinition cube_r499 = bone3.addOrReplaceChild("cube_r499", CubeListBuilder.create().texOffs(59, 12).mirror().addBox(-0.4724F, -0.6954F, -0.6675F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.6684F, 3.0797F, 1.879F, 2.304F, 0.034F, 0.0079F));

		PartDefinition cube_r500 = bone3.addOrReplaceChild("cube_r500", CubeListBuilder.create().texOffs(78, 16).mirror().addBox(-0.5F, -1.5F, -0.4F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(0.6593F, 2.4615F, 1.4185F, 0.1571F, 0.0349F, 0.0F));

		PartDefinition cube_r501 = bone3.addOrReplaceChild("cube_r501", CubeListBuilder.create().texOffs(55, 25).mirror().addBox(-0.5F, -0.2F, -1.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.6212F, 2.5861F, 0.3263F, 0.8116F, 0.0349F, 0.0F));

		PartDefinition cube_r502 = bone3.addOrReplaceChild("cube_r502", CubeListBuilder.create().texOffs(23, 44).mirror().addBox(-0.5F, -3.6F, -0.325F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.008F)).mirror(false), PartPose.offsetAndRotation(0.5887F, 4.8056F, -0.6029F, 0.1134F, 0.0349F, 0.0F));

		PartDefinition cube_r503 = bone3.addOrReplaceChild("cube_r503", CubeListBuilder.create().texOffs(7, 63).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.5102F, 4.31F, -1.5024F, 1.6583F, 0.0114F, 0.033F));

		PartDefinition cube_r504 = bone3.addOrReplaceChild("cube_r504", CubeListBuilder.create().texOffs(72, 56).mirror().addBox(-0.4893F, -0.6798F, -0.1525F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.4949F, 4.6564F, -0.8981F, 0.8292F, 0.0114F, 0.033F));

		PartDefinition cube_r505 = bone3.addOrReplaceChild("cube_r505", CubeListBuilder.create().texOffs(64, 48).mirror().addBox(-0.7998F, -4.316F, -3.8026F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(0.7237F, 7.8653F, 1.503F, 2.6879F, 0.0079F, 0.1649F));

		PartDefinition cube_r506 = bone3.addOrReplaceChild("cube_r506", CubeListBuilder.create().texOffs(45, 64).mirror().addBox(-0.7998F, -4.7677F, 3.014F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.7237F, 7.8653F, 1.503F, -2.2862F, 0.0079F, 0.1649F));

		PartDefinition cube_r507 = bone3.addOrReplaceChild("cube_r507", CubeListBuilder.create().texOffs(13, 88).mirror().addBox(-0.7998F, -0.517F, 5.8647F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.7237F, 7.8653F, 1.503F, -1.5881F, 0.0079F, 0.1649F));

		PartDefinition cube_r508 = bone3.addOrReplaceChild("cube_r508", CubeListBuilder.create().texOffs(83, 10).mirror().addBox(-0.7998F, -5.9605F, -2.0738F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(0.7237F, 7.8653F, 1.503F, 2.8625F, 0.0079F, 0.1649F));

		PartDefinition cube_r509 = bone3.addOrReplaceChild("cube_r509", CubeListBuilder.create().texOffs(10, 83).mirror().addBox(-0.7998F, 1.3512F, -5.2418F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false)
				.texOffs(83, 7).mirror().addBox(-0.7998F, 0.8512F, -5.2418F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.7237F, 7.8653F, 1.503F, 1.3353F, 0.0079F, 0.1649F));

		PartDefinition cube_r510 = bone3.addOrReplaceChild("cube_r510", CubeListBuilder.create().texOffs(54, 36).mirror().addBox(-0.7998F, -0.2325F, -0.5355F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.7237F, 7.8653F, 1.503F, 0.0699F, 0.0079F, 0.1649F));

		PartDefinition cube_r511 = bone3.addOrReplaceChild("cube_r511", CubeListBuilder.create().texOffs(54, 15).mirror().addBox(-0.7998F, -0.0904F, -0.9042F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(0.7237F, 7.8653F, 1.503F, 0.1834F, 0.0079F, 0.1649F));

		PartDefinition cube_r512 = bone3.addOrReplaceChild("cube_r512", CubeListBuilder.create().texOffs(69, 4).mirror().addBox(-0.4976F, -0.0434F, -0.2732F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false)
				.texOffs(78, 0).mirror().addBox(-0.4976F, 0.9111F, 0.1147F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.4949F, 5.3564F, 0.0019F, 0.323F, 0.0079F, 0.034F));

		PartDefinition cube_r513 = bone3.addOrReplaceChild("cube_r513", CubeListBuilder.create().texOffs(78, 12).mirror().addBox(-0.5F, -1.9F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(0.4857F, 5.9932F, 1.2851F, 0.5412F, 0.0079F, 0.034F));

		PartDefinition cube_r514 = bone3.addOrReplaceChild("cube_r514", CubeListBuilder.create().texOffs(59, 0).mirror().addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5326F, 2.3851F, -2.2094F, -0.8901F, 0.0349F, 0.0F));

		PartDefinition cube_r515 = bone3.addOrReplaceChild("cube_r515", CubeListBuilder.create().texOffs(7, 59).mirror().addBox(-0.5F, -1.7F, -0.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5675F, 2.7432F, -1.2091F, 0.3752F, 0.0349F, 0.0F));

		PartDefinition cube_r516 = bone3.addOrReplaceChild("cube_r516", CubeListBuilder.create().texOffs(42, 32).mirror().addBox(-0.0003F, -2.0655F, -1.9211F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1018F, 0.0856F, 0.3707F, 0.0698F, 0.0349F, 0.4363F));

		PartDefinition cube_r517 = bone3.addOrReplaceChild("cube_r517", CubeListBuilder.create().texOffs(0, 88).mirror().addBox(-0.5F, -0.5F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5726F, 0.1148F, 1.2898F, 2.2664F, -0.064F, 0.437F));

		PartDefinition cube_r518 = bone3.addOrReplaceChild("cube_r518", CubeListBuilder.create().texOffs(40, 64).mirror().addBox(-0.5F, -3.0F, -0.4F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.581F, -0.1277F, 2.7734F, 1.7865F, -0.064F, 0.437F));

		PartDefinition cube_r519 = bone3.addOrReplaceChild("cube_r519", CubeListBuilder.create().texOffs(73, 12).mirror().addBox(-0.9061F, 1.7544F, -1.9291F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.947F, -1.727F, 0.3707F, 1.6119F, -0.064F, 0.437F));

		PartDefinition cube_r520 = bone3.addOrReplaceChild("cube_r520", CubeListBuilder.create().texOffs(59, 36).mirror().addBox(-0.9061F, 1.3316F, -0.2456F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false)
				.texOffs(5, 49).mirror().addBox(-0.9061F, 0.3467F, -0.6507F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(1.947F, -1.727F, 0.3707F, 0.0848F, -0.064F, 0.437F));

		PartDefinition cube_r521 = bone3.addOrReplaceChild("cube_r521", CubeListBuilder.create().texOffs(14, 49).mirror().addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.013F)).mirror(false), PartPose.offsetAndRotation(0.7579F, -0.8946F, 5.339F, -3.1092F, -0.064F, 0.437F));

		PartDefinition cube_r522 = bone3.addOrReplaceChild("cube_r522", CubeListBuilder.create().texOffs(83, 38).mirror().addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.01F)).mirror(false), PartPose.offsetAndRotation(1.0775F, -1.4642F, 4.5818F, 2.4322F, -0.064F, 0.437F));

		PartDefinition cube_r523 = bone3.addOrReplaceChild("cube_r523", CubeListBuilder.create().texOffs(87, 55).mirror().addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.013F)).mirror(false), PartPose.offsetAndRotation(1.2809F, -1.7583F, 3.6479F, 1.2105F, -0.064F, 0.437F));

		PartDefinition cube_r524 = bone3.addOrReplaceChild("cube_r524", CubeListBuilder.create().texOffs(83, 16).mirror().addBox(-0.9061F, -0.0731F, 2.3188F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.013F)).mirror(false), PartPose.offsetAndRotation(1.947F, -1.727F, 0.3707F, -0.0985F, -0.064F, 0.437F));

		return LayerDefinition.create(meshdefinition, 99, 99);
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