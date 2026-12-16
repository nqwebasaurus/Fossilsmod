package fossils.fossils.client.blockentity.model.utahraptor;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;

import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

@SuppressWarnings("unused")
public class UtahraptorFossilModel extends SkullModelBase {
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

	public UtahraptorFossilModel(ModelPart root) {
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

		PartDefinition root = fossil.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, -27.9F, 12.0F));

		PartDefinition Hips = root.addOrReplaceChild("Hips", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.7185F, -3.8833F, -0.2208F, 0.0F, 0.0F));

		PartDefinition cube_r1 = Hips.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(87, 111).addBox(0.0F, -2.4477F, 0.0169F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.7642F, 0.9967F, -0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r2 = Hips.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(68, 110).addBox(0.0F, -2.77F, 0.0193F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.8642F, -1.0033F, -0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r3 = Hips.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(79, 100).addBox(0.0F, -3.3916F, -0.0028F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.5642F, -3.0033F, -0.1484F, 0.0F, 0.0F));

		PartDefinition cube_r4 = Hips.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 24).addBox(-0.5F, -3.8F, -4.5F, 1.0F, 2.0F, 7.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 1.9702F, 0.4353F, -0.0175F, 0.0F, 0.0F));

		PartDefinition Bodymiddle = Hips.addOrReplaceChild("Bodymiddle", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.01F, -0.3657F, -3.5417F, -0.0286F, 0.0F, 0.0F));

		PartDefinition cube_r5 = Bodymiddle.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(76, 94).mirror().addBox(-3.2375F, -1.8712F, -0.5598F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.5568F, -2.9079F, -0.0132F, 0.06F, -1.5018F));

		PartDefinition cube_r6 = Bodymiddle.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(24, 106).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.5568F, -2.9079F, 0.0197F, 0.0582F, -0.9598F));

		PartDefinition cube_r7 = Bodymiddle.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(95, 7).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.5568F, -2.9079F, 0.0382F, 0.0192F, -0.4898F));

		PartDefinition cube_r8 = Bodymiddle.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(119, 21).mirror().addBox(-1.8817F, -0.4515F, -0.5598F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.5568F, -0.8079F, -0.0591F, -0.0523F, -1.2406F));

		PartDefinition cube_r9 = Bodymiddle.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(119, 48).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.5568F, -0.8079F, -0.0821F, -0.0435F, -0.7689F));

		PartDefinition cube_r10 = Bodymiddle.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(17, 28).mirror().addBox(-2.0F, -2.9699F, -0.0356F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(17, 28).addBox(-2.0F, -2.9699F, -0.0356F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 12.4424F, -3.8914F, -0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r11 = Bodymiddle.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(119, 48).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.5568F, -0.8079F, -0.0821F, 0.0435F, 0.7689F));

		PartDefinition cube_r12 = Bodymiddle.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(119, 21).addBox(0.8817F, -0.4515F, -0.5598F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.5568F, -0.8079F, -0.0591F, 0.0523F, 1.2406F));

		PartDefinition cube_r13 = Bodymiddle.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(95, 7).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.5568F, -2.9079F, 0.0382F, -0.0192F, 0.4898F));

		PartDefinition cube_r14 = Bodymiddle.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(24, 106).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.5568F, -2.9079F, 0.0197F, -0.0582F, 0.9598F));

		PartDefinition cube_r15 = Bodymiddle.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(76, 94).addBox(2.2375F, -1.8712F, -0.5598F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.5568F, -2.9079F, -0.0132F, -0.06F, 1.5018F));

		PartDefinition cube_r16 = Bodymiddle.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(35, 68).addBox(-0.49F, -3.5F, 2.5F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.1892F, -5.8242F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r17 = Bodymiddle.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(56, 98).addBox(0.01F, -4.5092F, -0.1729F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2961F, -1.2479F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r18 = Bodymiddle.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(59, 99).addBox(0.01F, -4.6814F, -0.0939F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3386F, -3.357F, -0.0873F, 0.0F, 0.0F));

		PartDefinition body = Bodymiddle.addOrReplaceChild("body", CubeListBuilder.create().texOffs(52, 102).addBox(0.01F, -5.0793F, -2.0269F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0392F, -3.4242F, -0.0526F, 0.0871F, -0.0046F));

		PartDefinition cube_r19 = body.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(80, 76).mirror().addBox(-6.2375F, -1.8712F, -0.5598F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.296F, -3.5838F, 0.0083F, 0.356F, -1.4973F));

		PartDefinition cube_r20 = body.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(106, 93).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.296F, -3.5838F, 0.1961F, 0.2991F, -0.9281F));

		PartDefinition cube_r21 = body.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(120, 3).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.296F, -3.5838F, 0.3025F, 0.1565F, -0.4664F));

		PartDefinition cube_r22 = body.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(101, 95).mirror().addBox(-4.2375F, -1.8712F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.496F, -1.4838F, 0.0017F, 0.2689F, -1.4994F));

		PartDefinition cube_r23 = body.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(106, 67).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.496F, -1.4838F, 0.1424F, 0.2289F, -0.9421F));

		PartDefinition cube_r24 = body.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(75, 66).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.496F, -1.4838F, 0.224F, 0.1169F, -0.4771F));

		PartDefinition cube_r25 = body.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(0, 34).mirror().addBox(-2.0F, -3.0F, 0.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(0, 34).addBox(-2.0F, -3.0F, 0.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 11.7054F, -3.7715F, -0.192F, 0.0F, 0.0F));

		PartDefinition cube_r26 = body.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(75, 66).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.496F, -1.4838F, 0.224F, -0.1169F, 0.4771F));

		PartDefinition cube_r27 = body.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(106, 67).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.496F, -1.4838F, 0.1424F, -0.2289F, 0.9421F));

		PartDefinition cube_r28 = body.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(101, 95).addBox(2.2375F, -1.8712F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.496F, -1.4838F, 0.0017F, -0.2689F, 1.4994F));

		PartDefinition cube_r29 = body.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(120, 3).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.296F, -3.5838F, 0.3025F, -0.1565F, 0.4664F));

		PartDefinition cube_r30 = body.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(106, 93).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.296F, -3.5838F, 0.1961F, -0.2991F, 0.9281F));

		PartDefinition cube_r31 = body.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(80, 76).addBox(2.2375F, -1.8712F, -0.5598F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.296F, -3.5838F, 0.0083F, -0.356F, 1.4973F));

		PartDefinition cube_r32 = body.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(57, 15).addBox(-0.49F, -3.5F, -1.5F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.15F, -2.4F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r33 = body.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(55, 105).addBox(0.01F, -4.8961F, -0.023F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2F, -4.0F, 0.0175F, 0.0F, 0.0F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1981F, -3.9083F, 0.1223F, 0.0433F, 0.0053F));

		PartDefinition cube_r34 = body2.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(34, 28).mirror().addBox(-2.0F, -1.425F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(34, 28).addBox(-2.0F, -1.425F, -2.0F, 4.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 9.2794F, -2.6156F, -0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r35 = body2.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(42, 26).mirror().addBox(-9.2375F, -1.8712F, -0.5598F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.396F, -3.3838F, -0.0024F, 0.3482F, -1.4495F));

		PartDefinition cube_r36 = body2.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(91, 85).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.396F, -3.3838F, 0.1828F, 0.298F, -0.8805F));

		PartDefinition cube_r37 = body2.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(73, 38).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.396F, -3.3838F, 0.2904F, 0.1612F, -0.4168F));

		PartDefinition cube_r38 = body2.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(59, 54).mirror().addBox(-8.2375F, -1.8712F, -0.5598F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.596F, -1.3838F, -0.0299F, 0.2553F, -1.4425F));

		PartDefinition cube_r39 = body2.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(118, 119).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.596F, -1.3838F, 0.1963F, 0.1359F, -0.4155F));

		PartDefinition cube_r40 = body2.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(107, 45).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.596F, -1.3838F, 0.1084F, 0.2335F, -0.8849F));

		PartDefinition cube_r41 = body2.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(107, 45).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.596F, -1.3838F, 0.1084F, -0.2335F, 0.8849F));

		PartDefinition cube_r42 = body2.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(118, 119).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.596F, -1.3838F, 0.1963F, -0.1359F, 0.4155F));

		PartDefinition cube_r43 = body2.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(59, 54).addBox(2.2375F, -1.8712F, -0.5598F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.596F, -1.3838F, -0.0299F, -0.2553F, 1.4425F));

		PartDefinition cube_r44 = body2.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(73, 38).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.396F, -3.3838F, 0.2904F, -0.1612F, 0.4168F));

		PartDefinition cube_r45 = body2.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(91, 85).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.396F, -3.3838F, 0.1828F, -0.298F, 0.8805F));

		PartDefinition cube_r46 = body2.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(42, 26).addBox(2.2375F, -1.8712F, -0.5598F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.396F, -3.3838F, -0.0024F, -0.3482F, 1.4495F));

		PartDefinition cube_r47 = body2.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(13, 58).addBox(-0.49F, -3.5F, -1.35F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.15F, -2.4F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r48 = body2.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(39, 102).addBox(0.01F, -3.7527F, 0.0555F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.328F, -1.9347F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r49 = body2.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(87, 100).addBox(0.01F, -3.2703F, -0.1051F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.3465F, -3.8038F, 0.0262F, 0.0F, 0.0F));

		PartDefinition Bodyfront = body2.addOrReplaceChild("Bodyfront", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0679F, -4.0053F, 0.1693F, 0.129F, 0.022F));

		PartDefinition cube_r50 = Bodyfront.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(79, 115).addBox(0.01F, -2.7019F, 0.0004F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.2872F, -1.6452F, -0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r51 = Bodyfront.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(76, 115).addBox(0.01F, -2.3366F, -0.1164F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.1872F, -3.5452F, -0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r52 = Bodyfront.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(68, 17).mirror().addBox(-7.13F, 0.5522F, -0.4501F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.01F, 7.1781F, -7.3955F, -0.1114F, 1.0433F, -0.0715F));

		PartDefinition cube_r53 = Bodyfront.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(90, 21).mirror().addBox(-4.6801F, 1.233F, 0.4753F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.01F, 7.1781F, -7.3955F, 0.1495F, 0.6831F, 0.3729F));

		PartDefinition cube_r54 = Bodyfront.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(59, 52).mirror().addBox(-8.1715F, 0.6231F, -0.9259F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.01F, 7.1781F, -7.3955F, -0.2574F, 1.2169F, -0.239F));

		PartDefinition cube_r55 = Bodyfront.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(105, 9).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.346F, -1.0838F, 0.0606F, 0.164F, -0.8738F));

		PartDefinition cube_r56 = Bodyfront.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(42, 8).mirror().addBox(-10.2375F, -1.8712F, -0.5598F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.346F, -1.0838F, -0.0334F, 0.1715F, -1.4227F));

		PartDefinition cube_r57 = Bodyfront.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(69, 92).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.346F, -1.0838F, 0.1225F, 0.0951F, -0.4035F));

		PartDefinition cube_r58 = Bodyfront.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(57, 5).mirror().addBox(-8.2375F, -1.8712F, -0.5599F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.271F, -3.1087F, 0.0092F, 0.2232F, -1.475F));

		PartDefinition cube_r59 = Bodyfront.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(17, 106).mirror().addBox(-2.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.271F, -3.1087F, 0.1242F, 0.1862F, -0.9234F));

		PartDefinition cube_r60 = Bodyfront.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(93, 30).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.271F, -3.1087F, 0.1887F, 0.0867F, -0.4582F));

		PartDefinition cube_r61 = Bodyfront.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(93, 30).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.271F, -3.1087F, 0.1887F, -0.0867F, 0.4582F));

		PartDefinition cube_r62 = Bodyfront.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(17, 106).addBox(0.8817F, -0.4515F, -0.5599F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.271F, -3.1087F, 0.1242F, -0.1862F, 0.9234F));

		PartDefinition cube_r63 = Bodyfront.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(57, 5).addBox(2.2375F, -1.8712F, -0.5599F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.271F, -3.1087F, 0.0092F, -0.2232F, 1.475F));

		PartDefinition cube_r64 = Bodyfront.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(69, 92).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.346F, -1.0838F, 0.1225F, -0.0951F, 0.4035F));

		PartDefinition cube_r65 = Bodyfront.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(42, 8).addBox(2.2375F, -1.8712F, -0.5598F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.346F, -1.0838F, -0.0334F, -0.1715F, 1.4227F));

		PartDefinition cube_r66 = Bodyfront.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(105, 9).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.346F, -1.0838F, 0.0606F, -0.164F, 0.8738F));

		PartDefinition cube_r67 = Bodyfront.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(59, 52).addBox(2.1715F, 0.6231F, -0.9259F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 7.1781F, -7.3955F, -0.2574F, -1.2169F, 0.239F));

		PartDefinition cube_r68 = Bodyfront.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(90, 21).addBox(1.6801F, 1.233F, 0.4753F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 7.1781F, -7.3955F, 0.1495F, -0.6831F, -0.3729F));

		PartDefinition cube_r69 = Bodyfront.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(68, 17).addBox(2.13F, 0.5522F, -0.4501F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 7.1781F, -7.3955F, -0.1114F, -1.0433F, 0.0715F));

		PartDefinition cube_r70 = Bodyfront.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(45, 43).addBox(-0.49F, -1.75F, -4.4F, 1.0F, 2.0F, 5.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.4128F, -0.1452F, 0.0524F, 0.0F, 0.0F));

		PartDefinition Neckbase = Bodyfront.addOrReplaceChild("Neckbase", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.2756F, -4.7457F, 0.231F, 0.17F, 0.0398F));

		PartDefinition cube_r71 = Neckbase.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(115, 57).addBox(0.01F, -2.75F, -0.7F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4337F, -0.093F, -0.2712F, 0.0F, 0.0F));

		PartDefinition cube_r72 = Neckbase.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(81, 16).mirror().addBox(-1.0F, -2.7832F, 0.0657F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(81, 16).addBox(-1.0F, -2.7832F, 0.0657F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 4.4622F, -6.6583F, -1.2217F, 0.0F, 0.0F));

		PartDefinition cube_r73 = Neckbase.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(82, 33).mirror().addBox(-1.0F, -0.6072F, -2.1671F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(82, 33).addBox(-1.0F, -0.6072F, -2.1671F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 7.0002F, -2.4337F, -0.7592F, 0.0F, 0.0F));

		PartDefinition cube_r74 = Neckbase.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(64, 28).mirror().addBox(-1.0F, -0.6738F, 0.171F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(64, 28).addBox(-1.0F, -0.6738F, 0.171F, 2.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 6.9025F, -2.6498F, -0.7069F, 0.0F, 0.0F));

		PartDefinition cube_r75 = Neckbase.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(71, 68).mirror().addBox(-0.9217F, -0.6738F, 0.249F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(0.01F, 6.9025F, -2.6498F, -0.724F, -0.1981F, 0.1723F));

		PartDefinition cube_r76 = Neckbase.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(79, 9).mirror().addBox(-6.2375F, -1.8712F, -0.5598F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.6017F, -0.2429F, 0.1438F, 0.0371F, -1.5265F));

		PartDefinition cube_r77 = Neckbase.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(104, 24).mirror().addBox(-2.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.6017F, -0.2429F, 0.1424F, -0.042F, -0.9911F));

		PartDefinition cube_r78 = Neckbase.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(88, 26).mirror().addBox(-0.9917F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.6017F, -0.2429F, 0.1027F, -0.1255F, -0.5256F));

		PartDefinition cube_r79 = Neckbase.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(88, 26).addBox(-0.0083F, -0.0024F, -0.5363F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.6017F, -0.2429F, 0.1027F, 0.1255F, 0.5256F));

		PartDefinition cube_r80 = Neckbase.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(104, 24).addBox(0.8817F, -0.4515F, -0.5598F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.6017F, -0.2429F, 0.1424F, 0.042F, 0.9911F));

		PartDefinition cube_r81 = Neckbase.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(79, 9).addBox(2.2375F, -1.8712F, -0.5598F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.6017F, -0.2429F, 0.1438F, -0.0371F, 1.5265F));

		PartDefinition cube_r82 = Neckbase.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(71, 68).addBox(-0.0783F, -0.6738F, 0.249F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.01F, 6.9025F, -2.6498F, -0.724F, 0.1981F, -0.1723F));

		PartDefinition cube_r83 = Neckbase.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(0, 88).addBox(-0.49F, -2.0987F, 3.4368F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2314F, -5.2422F, -0.1745F, 0.0F, 0.0F));

		PartDefinition neck = Neckbase.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.6797F, -1.6303F, -0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r84 = neck.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(97, 117).addBox(0.01F, -2.282F, 0.8476F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, -0.8598F, -3.8812F, -0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r85 = neck.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(35, 58).addBox(0.01F, -2.482F, -0.2524F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.001F)), PartPose.offsetAndRotation(0.0F, -0.2172F, -0.6879F, 0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r86 = neck.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(105, 57).mirror().addBox(0.1752F, -0.9654F, 0.8765F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.1036F, -3.8816F, -0.3664F, -0.1739F, -0.0076F));

		PartDefinition cube_r87 = neck.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(105, 61).mirror().addBox(-0.0056F, -0.7394F, 0.9406F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, -0.085F, -1.8967F, -0.3221F, -0.1304F, -0.0115F));

		PartDefinition cube_r88 = neck.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(105, 61).addBox(0.0056F, -0.7394F, 0.9406F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.085F, -1.8967F, -0.3221F, 0.1304F, 0.0115F));

		PartDefinition cube_r89 = neck.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(105, 57).addBox(-0.1752F, -0.9654F, 0.8765F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, -0.1036F, -3.8816F, -0.3664F, 0.1739F, 0.0076F));

		PartDefinition cube_r90 = neck.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(58, 40).addBox(-0.49F, -0.682F, -3.2524F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, -0.2172F, -0.6879F, -0.0175F, 0.0F, 0.0F));

		PartDefinition Neckmiddle = neck.addOrReplaceChild("Neckmiddle", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.3382F, -3.6728F, -0.8815F, 0.204F, -0.0369F));

		PartDefinition cube_r91 = Neckmiddle.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(0, 120).addBox(0.01F, -1.3329F, -0.0025F, 0.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 0.0827F, -4.0526F, 0.2443F, 0.0F, 0.0F));

		PartDefinition cube_r92 = Neckmiddle.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(119, 9).addBox(0.01F, -1.8828F, -1.0025F, 0.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, -0.2879F, -1.0739F, 0.2443F, 0.0F, 0.0F));

		PartDefinition cube_r93 = Neckmiddle.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(60, 120).mirror().addBox(0.0616F, -0.4925F, 0.3982F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 0.6443F, -2.2072F, 0.0007F, -0.1304F, -0.0115F));

		PartDefinition cube_r94 = Neckmiddle.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(76, 120).mirror().addBox(-0.1973F, -0.2718F, -0.0566F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.295F, 0.6432F, -3.6945F, -0.1563F, -0.1304F, -0.0115F));

		PartDefinition cube_r95 = Neckmiddle.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(76, 120).addBox(0.1973F, -0.2718F, -0.0566F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.315F, 0.6432F, -3.6945F, -0.1563F, 0.1304F, 0.0115F));

		PartDefinition cube_r96 = Neckmiddle.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(60, 120).addBox(-0.0616F, -0.4925F, 0.3982F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 0.6443F, -2.2072F, 0.0007F, 0.1304F, 0.0115F));

		PartDefinition cube_r97 = Neckmiddle.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(0, 62).addBox(-0.49F, -0.6828F, -3.4025F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 0.2422F, -0.5849F, 0.1571F, 0.0F, 0.0F));

		PartDefinition neck2 = Neckmiddle.addOrReplaceChild("neck2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1322F, -3.9733F, -0.0621F, 0.1066F, 0.2547F));

		PartDefinition cube_r98 = neck2.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(119, 17).addBox(0.0F, -1.725F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 0.709F, -1.8311F, 0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r99 = neck2.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(30, 74).addBox(-0.49F, -0.6F, -2.9F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, 0.5228F, 0.1852F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r100 = neck2.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(120, 78).mirror().addBox(0.0233F, -0.7767F, 0.2477F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.49F, 1.7951F, -1.502F, 0.3149F, -0.1304F, -0.0115F));

		PartDefinition cube_r101 = neck2.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(120, 78).addBox(-0.0233F, -0.7767F, 0.2477F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.51F, 1.7951F, -1.502F, 0.3149F, 0.1304F, 0.0115F));

		PartDefinition neck5 = neck2.addOrReplaceChild("neck5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.2207F, -2.7613F, 0.1308F, -0.0057F, 0.0433F));

		PartDefinition cube_r102 = neck5.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(70, 119).addBox(0.0F, -1.525F, -1.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(119, 44).addBox(0.0F, -1.625F, 1.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.014F, 0.7967F, -1.7935F, 0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r103 = neck5.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(74, 51).addBox(-0.49F, -0.6F, -2.9F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.004F, 0.6105F, 0.2228F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r104 = neck5.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(79, 120).mirror().addBox(0.0233F, -0.9767F, 1.2477F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(120, 81).mirror().addBox(-0.1897F, -0.7279F, -0.4706F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.494F, 1.8828F, -1.4644F, 0.3149F, -0.1304F, -0.0115F));

		PartDefinition cube_r105 = neck5.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(120, 81).addBox(0.1897F, -0.7279F, -0.4706F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(79, 120).addBox(-0.0233F, -0.9767F, 1.2477F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.514F, 1.8828F, -1.4644F, 0.3149F, 0.1304F, 0.0115F));

		PartDefinition neck6 = neck5.addOrReplaceChild("neck6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.275F, -2.625F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r106 = neck6.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(120, 29).addBox(0.0F, -1.425F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.014F, 0.7967F, -1.8685F, 0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r107 = neck6.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(92, 50).addBox(-0.49F, -0.6F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.004F, 0.6105F, 0.1478F, 0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r108 = neck6.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(85, 120).mirror().addBox(0.0233F, -0.8767F, 0.2477F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.494F, 1.8828F, -1.5394F, 0.3149F, -0.1304F, -0.0115F));

		PartDefinition cube_r109 = neck6.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(85, 120).addBox(-0.0233F, -0.8767F, 0.2477F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.514F, 1.8828F, -1.5394F, 0.3149F, 0.1304F, 0.0115F));

		PartDefinition Head = neck6.addOrReplaceChild("Head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.01F, 1.7025F, -1.5219F, 0.5419F, 0.0F, 0.0F));

		PartDefinition cube_r110 = Head.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(53, 63).addBox(-1.5F, -1.625F, -1.0F, 3.0F, 3.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.004F, -1.215F, -2.3149F, -1.6319F, 0.0F, 0.0F));

		PartDefinition cube_r111 = Head.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(90, 0).addBox(-1.5F, -0.1F, -0.625F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.004F, -2.0675F, -3.3857F, 2.1642F, 0.0F, 0.0F));

		PartDefinition cube_r112 = Head.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(51, 34).addBox(-1.5F, -0.5F, -2.0F, 3.0F, 2.0F, 3.0F, new CubeDeformation(0.014F)), PartPose.offsetAndRotation(0.004F, -0.2181F, -1.744F, 0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r113 = Head.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(64, 63).addBox(-1.5F, -1.1F, -2.25F, 3.0F, 2.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, 0.8813F, 0.7064F, 0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r114 = Head.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(0, 79).addBox(-1.5F, -1.05F, -0.05F, 3.0F, 3.0F, 1.0F, new CubeDeformation(-0.009F))
				.texOffs(83, 51).addBox(-1.5F, -1.05F, -0.65F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.004F, -1.0555F, -0.6605F, -0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r115 = Head.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(82, 56).addBox(-1.5F, -3.675F, 0.075F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.004F, 2.2391F, -0.7857F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r116 = Head.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(70, 19).addBox(-1.5F, -0.375F, -1.0F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.9188F, -1.6205F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r117 = Head.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(88, 23).addBox(-1.5F, -1.0F, 0.8F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.009F))
				.texOffs(23, 88).addBox(-1.5F, -1.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 2.5839F, -1.2756F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r118 = Head.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(89, 87).addBox(-1.5F, -0.65F, -0.65F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 1.8482F, -1.2151F, 0.9948F, 0.0F, 0.0F));

		PartDefinition cube_r119 = Head.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(82, 83).addBox(-1.5F, 2.9357F, -0.4503F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 1.6918F, -5.148F, 1.5184F, 0.0F, 0.0F));

		PartDefinition cube_r120 = Head.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(48, 87).addBox(-1.5F, -0.0633F, -2.9693F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 1.6918F, -5.148F, 2.9583F, 0.0F, 0.0F));

		PartDefinition cube_r121 = Head.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(68, 7).addBox(-1.5F, -1.9713F, -2.0039F, 3.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.0F, 1.6918F, -5.148F, -1.789F, 0.0F, 0.0F));

		PartDefinition cube_r122 = Head.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(57, 0).addBox(-1.5F, -0.2F, 0.1F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.3308F, -6.1147F, 1.5446F, 0.0F, 0.0F));

		PartDefinition cube_r123 = Head.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(0, 57).addBox(-1.5F, -1.0F, 0.0F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 1.6563F, -5.1692F, 1.2392F, 0.0F, 0.0F));

		PartDefinition cube_r124 = Head.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(27, 79).addBox(-1.5F, -3.0293F, -0.0292F, 3.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.6918F, -5.148F, -0.2443F, 0.0F, 0.0F));

		PartDefinition cube_r125 = Head.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(94, 94).addBox(-0.425F, 0.0F, -1.025F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F))
				.texOffs(28, 93).addBox(-0.425F, -0.6F, -1.025F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.004F, 1.2557F, -13.6359F, 3.0194F, 0.0F, 0.0F));

		PartDefinition cube_r126 = Head.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(115, 98).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.004F, -0.4866F, -13.897F, -2.0595F, 0.0F, 0.0F));

		PartDefinition cube_r127 = Head.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(40, 115).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.004F, -1.053F, -13.0729F, -0.9687F, 0.0F, 0.0F));

		PartDefinition cube_r128 = Head.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(93, 26).addBox(-1.2F, -0.0365F, -3.9229F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.704F, -2.1339F, -9.3005F, 0.288F, 0.0F, 0.0F));

		PartDefinition cube_r129 = Head.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(93, 9).addBox(-1.2F, 0.0484F, -2.0094F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.704F, -2.1339F, -9.3005F, 0.2443F, 0.0F, 0.0F));

		PartDefinition cube_r130 = Head.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(81, 0).addBox(-1.7F, -0.0328F, -0.9973F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.704F, -2.6339F, -6.5005F, 0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r131 = Head.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(86, 47).addBox(-1.5F, 0.0F, -1.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.004F, -2.8913F, -5.4621F, 0.2094F, 0.0F, 0.0F));

		PartDefinition cube_r132 = Head.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(0, 93).addBox(-1.2F, -0.0862F, -2.9568F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.704F, -2.6339F, -6.5005F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r133 = Head.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(32, 84).addBox(-1.5F, -0.9746F, 0.6534F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.004F, -2.0448F, -4.7356F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r134 = Head.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(84, 28).addBox(-1.5F, -0.9545F, 0.2797F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.004F, -2.0448F, -4.7356F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r135 = Head.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(80, 72).addBox(-1.5F, -0.784F, -1.4775F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.004F, -2.0448F, -4.7356F, 0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r136 = Head.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(23, 84).addBox(-1.5F, -0.9045F, -0.5421F, 3.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F))
				.texOffs(0, 84).addBox(-1.5F, -0.9045F, -0.6421F, 3.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.004F, -2.0448F, -4.7356F, 0.096F, 0.0F, 0.0F));

		PartDefinition cube_r137 = Head.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(81, 20).addBox(-1.5F, -1.754F, -1.0338F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.004F, -2.0448F, -4.7356F, -1.6755F, 0.0F, 0.0F));

		PartDefinition cube_r138 = Head.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(0, 117).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.004F, -2.9055F, -2.5573F, 3.1241F, 0.0F, 0.0F));

		PartDefinition cube_r139 = Head.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(110, 116).addBox(-0.5F, -0.3F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.004F, -1.6878F, -2.4723F, -2.1118F, 0.0F, 0.0F));

		PartDefinition cube_r140 = Head.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(49, 98).addBox(-0.5F, 0.3979F, -0.404F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F))
				.texOffs(109, 19).addBox(-0.5F, 0.1479F, 0.896F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.004F, -2.9253F, -3.277F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r141 = Head.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(109, 47).addBox(-0.5F, 0.1479F, 0.796F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.004F, -2.6003F, -2.377F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r142 = Head.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(117, 41).addBox(-0.5F, -0.6F, -1.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F))
				.texOffs(117, 6).addBox(-0.5F, -0.6F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.004F, -3.11F, -0.4484F, 2.2602F, 0.0F, 0.0F));

		PartDefinition cube_r143 = Head.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(117, 0).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.004F, -3.0369F, -1.0439F, 1.693F, 0.0F, 0.0F));

		PartDefinition cube_r144 = Head.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(107, 109).addBox(-0.5F, 0.0F, -0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.004F, -2.6156F, -1.6029F, 0.6458F, 0.0F, 0.0F));

		PartDefinition Lowerjawbase = Head.addOrReplaceChild("Lowerjawbase", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 3.0064F, 0.1216F, 0.5672F, 0.0F, 0.0F));

		PartDefinition cube_r145 = Lowerjawbase.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(21, 97).mirror().addBox(-0.6319F, 0.2218F, 2.2107F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(105, 116).mirror().addBox(-0.6319F, 0.2218F, 3.6107F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.004F, 1.6946F, -3.0149F, 0.2806F, -0.1565F, 0.0384F));

		PartDefinition cube_r146 = Lowerjawbase.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(35, 98).mirror().addBox(-0.6319F, -0.3327F, 0.948F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.004F, 1.6946F, -3.0149F, 0.0624F, -0.1565F, 0.0384F));

		PartDefinition cube_r147 = Lowerjawbase.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(67, 98).mirror().addBox(-0.3146F, -0.7301F, -0.3529F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.004F, 1.6946F, -3.0149F, -0.2467F, -0.4178F, 0.0208F));

		PartDefinition cube_r148 = Lowerjawbase.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(90, 16).mirror().addBox(-0.091F, 0.6296F, -2.7693F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.202F)).mirror(false)
				.texOffs(108, 26).mirror().addBox(-0.091F, -0.9704F, -1.7693F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false)
				.texOffs(108, 26).addBox(2.1343F, -0.9704F, -1.7693F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.206F))
				.texOffs(90, 16).addBox(2.1343F, 0.6296F, -2.7693F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, -1.1912F, 0.0F, 0.0F));

		PartDefinition cube_r149 = Lowerjawbase.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(98, 58).mirror().addBox(-0.091F, 2.361F, -2.3327F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(98, 58).addBox(2.1343F, 2.361F, -2.3327F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, -1.3657F, 0.0F, 0.0F));

		PartDefinition cube_r150 = Lowerjawbase.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(51, 111).mirror().addBox(-0.091F, 0.1822F, 2.9811F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false)
				.texOffs(77, 111).mirror().addBox(-0.091F, 0.1822F, 3.4811F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(77, 111).addBox(2.1343F, 0.1822F, 3.4811F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(51, 111).addBox(2.1343F, 0.1822F, 2.9811F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, -2.9889F, 0.0F, 0.0F));

		PartDefinition cube_r151 = Lowerjawbase.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(9, 87).mirror().addBox(-0.6223F, 4.6061F, -1.3727F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, -1.5882F, -0.1222F, 0.0F));

		PartDefinition cube_r152 = Lowerjawbase.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(32, 88).mirror().addBox(-0.6179F, 4.8767F, -2.662F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.205F)).mirror(false), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, -1.5091F, -0.1214F, -0.0151F));

		PartDefinition cube_r153 = Lowerjawbase.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(75, 83).mirror().addBox(-0.6179F, 6.0604F, -2.7915F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.202F)).mirror(false), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, -1.4131F, -0.1214F, -0.0151F));

		PartDefinition cube_r154 = Lowerjawbase.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(47, 102).mirror().addBox(-0.091F, -1.7391F, 0.4273F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false)
				.texOffs(47, 102).addBox(2.1343F, -1.7391F, 0.4273F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, 1.3875F, 0.0F, 0.0F));

		PartDefinition cube_r155 = Lowerjawbase.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(62, 90).mirror().addBox(-0.091F, -2.4068F, -3.2504F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.19F)).mirror(false)
				.texOffs(62, 90).addBox(2.1343F, -2.4068F, -3.2504F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.19F)), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, -0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r156 = Lowerjawbase.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(46, 111).mirror().addBox(-0.0878F, -2.95F, -3.3799F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, 0.0916F, 0.0F, -0.0018F));

		PartDefinition cube_r157 = Lowerjawbase.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(60, 95).mirror().addBox(-0.0878F, 2.8078F, -3.0853F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, -1.4356F, 0.0F, -0.0018F));

		PartDefinition cube_r158 = Lowerjawbase.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(5, 105).mirror().addBox(-0.0878F, 1.2403F, 3.2959F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, -2.9627F, 0.0F, -0.0018F));

		PartDefinition cube_r159 = Lowerjawbase.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(46, 90).mirror().addBox(-0.6223F, -3.2466F, -5.7991F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, 0.1789F, -0.1222F, 0.0F));

		PartDefinition cube_r160 = Lowerjawbase.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(75, 28).mirror().addBox(-0.6179F, -4.0539F, -8.7717F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, 0.2799F, -0.1214F, -0.0151F));

		PartDefinition cube_r161 = Lowerjawbase.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(36, 108).mirror().addBox(-0.0602F, -4.6513F, -3.4179F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.9216F, 1.8295F, -8.7582F, 0.9345F, -0.0856F, -0.0152F));

		PartDefinition cube_r162 = Lowerjawbase.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(82, 92).mirror().addBox(-0.1346F, -1.6883F, -1.8064F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.9216F, 1.8295F, -8.7582F, 0.3149F, -0.0856F, -0.0152F));

		PartDefinition cube_r163 = Lowerjawbase.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(24, 101).mirror().addBox(-0.1695F, 1.3351F, -1.7008F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(29, 101).mirror().addBox(-0.1695F, 1.3351F, -1.2008F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.9216F, 1.8295F, -8.7582F, -1.2559F, -0.0856F, -0.0152F));

		PartDefinition cube_r164 = Lowerjawbase.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(115, 32).mirror().addBox(-0.1695F, -1.5295F, -4.9682F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.195F)).mirror(false), PartPose.offsetAndRotation(-0.9216F, 1.8295F, -8.7582F, 0.2713F, -0.0856F, -0.0152F));

		PartDefinition cube_r165 = Lowerjawbase.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(25, 112).mirror().addBox(-0.1704F, 2.2323F, -3.9562F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.9216F, 1.8295F, -8.7582F, -0.5583F, -0.0872F, -0.0031F));

		PartDefinition cube_r166 = Lowerjawbase.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(35, 115).mirror().addBox(-0.1704F, 3.0335F, 1.3121F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(-0.9216F, 1.8295F, -8.7582F, -1.8673F, -0.0872F, -0.0031F));

		PartDefinition cube_r167 = Lowerjawbase.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(72, 105).mirror().addBox(-0.1346F, 1.8176F, -0.3524F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)).mirror(false), PartPose.offsetAndRotation(-0.9216F, 1.8295F, -8.7582F, -1.3868F, -0.0856F, -0.0152F));

		PartDefinition cube_r168 = Lowerjawbase.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(80, 66).mirror().addBox(-0.1346F, -2.3008F, -0.5176F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.194F)).mirror(false), PartPose.offsetAndRotation(-0.9216F, 1.8295F, -8.7582F, 1.8116F, -0.0856F, -0.0152F));

		PartDefinition cube_r169 = Lowerjawbase.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(118, 85).mirror().addBox(-0.7656F, -1.1347F, -6.7927F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)).mirror(false), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, 0.0087F, -0.1222F, 0.0F));

		PartDefinition cube_r170 = Lowerjawbase.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(25, 118).mirror().addBox(-0.7656F, 5.2246F, -2.1945F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.304F)).mirror(false)
				.texOffs(30, 118).mirror().addBox(-0.7656F, 5.0746F, -2.1945F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)).mirror(false), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, -1.3875F, -0.1222F, 0.0F));

		PartDefinition cube_r171 = Lowerjawbase.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(118, 75).mirror().addBox(-0.7656F, 0.2544F, -5.9717F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.304F)).mirror(false), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, -0.2531F, -0.1222F, 0.0F));

		PartDefinition cube_r172 = Lowerjawbase.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(35, 118).mirror().addBox(-0.7656F, -5.2486F, -2.5999F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)).mirror(false), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, 1.0559F, -0.1222F, 0.0F));

		PartDefinition cube_r173 = Lowerjawbase.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(115, 35).mirror().addBox(-0.7656F, -5.6074F, 1.0773F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.313F)).mirror(false), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, 1.7977F, -0.1222F, 0.0F));

		PartDefinition cube_r174 = Lowerjawbase.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(90, 111).mirror().addBox(-0.7656F, 0.3738F, 5.1269F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)).mirror(false), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, -3.0456F, -0.1222F, 0.0F));

		PartDefinition cube_r175 = Lowerjawbase.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(40, 118).mirror().addBox(-0.7656F, 5.544F, -0.4036F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, -1.6406F, -0.1222F, 0.0F));

		PartDefinition cube_r176 = Lowerjawbase.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(115, 38).mirror().addBox(-0.7656F, -0.9062F, 5.7723F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, 3.0194F, -0.1222F, 0.0F));

		PartDefinition cube_r177 = Lowerjawbase.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(63, 110).mirror().addBox(-0.091F, -1.8376F, 0.7839F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(63, 110).addBox(2.1343F, -1.8376F, 0.7839F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, 1.0472F, 0.0F, 0.0F));

		PartDefinition cube_r178 = Lowerjawbase.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(7, 96).mirror().addBox(-0.091F, 1.0816F, -1.3468F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.197F)).mirror(false)
				.texOffs(96, 69).mirror().addBox(-0.091F, 0.7816F, -1.3468F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)).mirror(false)
				.texOffs(96, 69).addBox(2.1343F, 0.7816F, -1.3468F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F))
				.texOffs(7, 96).addBox(2.1343F, 1.0816F, -1.3468F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, 3.0543F, 0.0F, 0.0F));

		PartDefinition cube_r179 = Lowerjawbase.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(82, 116).mirror().addBox(-0.1704F, -1.4033F, 2.87F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.9216F, 1.8295F, -8.7582F, 3.1068F, -0.0872F, -0.0031F));

		PartDefinition cube_r180 = Lowerjawbase.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(75, 89).mirror().addBox(-0.6223F, -0.2667F, -8.0346F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.202F)).mirror(false), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, -0.192F, -0.1222F, 0.0F));

		PartDefinition cube_r181 = Lowerjawbase.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(67, 102).mirror().addBox(-0.6223F, 0.2137F, 4.0073F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.202F)).mirror(false), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, -2.9845F, -0.1222F, 0.0F));

		PartDefinition cube_r182 = Lowerjawbase.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(98, 81).mirror().addBox(-0.091F, -2.0115F, 0.1214F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)).mirror(false)
				.texOffs(98, 81).addBox(2.1343F, -2.0115F, 0.1214F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, 1.2915F, 0.0F, 0.0F));

		PartDefinition cube_r183 = Lowerjawbase.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(110, 34).mirror().addBox(-0.091F, -1.3348F, 0.8708F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false)
				.texOffs(110, 34).addBox(2.1343F, -1.3348F, 0.8708F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, 1.5272F, 0.0F, 0.0F));

		PartDefinition cube_r184 = Lowerjawbase.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(41, 108).mirror().addBox(-0.0602F, -4.2168F, -3.1488F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.9216F, 1.8295F, -8.7582F, 0.76F, -0.0856F, -0.0152F));

		PartDefinition cube_r185 = Lowerjawbase.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(108, 52).mirror().addBox(-0.0602F, -3.3559F, -2.9113F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.9216F, 1.8295F, -8.7582F, 0.4982F, -0.0856F, -0.0152F));

		PartDefinition cube_r186 = Lowerjawbase.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(58, 108).mirror().addBox(-0.0602F, -2.4953F, -2.581F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(108, 69).mirror().addBox(-0.0602F, -2.3953F, -1.781F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(108, 73).mirror().addBox(-0.0602F, -2.2953F, -0.981F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.9216F, 1.8295F, -8.7582F, 0.1928F, -0.0856F, -0.0152F));

		PartDefinition cube_r187 = Lowerjawbase.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(108, 77).mirror().addBox(0.2535F, -3.9301F, -8.6396F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.5216F, 1.8295F, -0.1582F, 0.192F, -0.0333F, -0.0151F));

		PartDefinition cube_r188 = Lowerjawbase.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(115, 38).addBox(-0.2344F, -0.9062F, 5.7723F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(1.5216F, 1.8295F, -0.1582F, 3.0194F, 0.1222F, 0.0F));

		PartDefinition cube_r189 = Lowerjawbase.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(40, 118).addBox(-0.2344F, 5.544F, -0.4036F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(1.5216F, 1.8295F, -0.1582F, -1.6406F, 0.1222F, 0.0F));

		PartDefinition cube_r190 = Lowerjawbase.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(90, 111).addBox(-0.2344F, 0.3738F, 5.1269F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)), PartPose.offsetAndRotation(1.5216F, 1.8295F, -0.1582F, -3.0456F, 0.1222F, 0.0F));

		PartDefinition cube_r191 = Lowerjawbase.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(115, 35).addBox(-0.2344F, -5.6074F, 1.0773F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.313F)), PartPose.offsetAndRotation(1.5216F, 1.8295F, -0.1582F, 1.7977F, 0.1222F, 0.0F));

		PartDefinition cube_r192 = Lowerjawbase.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(35, 118).addBox(-0.2344F, -5.2486F, -2.5999F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)), PartPose.offsetAndRotation(1.5216F, 1.8295F, -0.1582F, 1.0559F, 0.1222F, 0.0F));

		PartDefinition cube_r193 = Lowerjawbase.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(118, 75).addBox(-0.2344F, 0.2544F, -5.9717F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.304F)), PartPose.offsetAndRotation(1.5216F, 1.8295F, -0.1582F, -0.2531F, 0.1222F, 0.0F));

		PartDefinition cube_r194 = Lowerjawbase.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(30, 118).addBox(-0.2344F, 5.0746F, -2.1945F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F))
				.texOffs(25, 118).addBox(-0.2344F, 5.2246F, -2.1945F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.304F)), PartPose.offsetAndRotation(1.5216F, 1.8295F, -0.1582F, -1.3875F, 0.1222F, 0.0F));

		PartDefinition cube_r195 = Lowerjawbase.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(118, 85).addBox(-0.2344F, -1.1347F, -6.7927F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.308F)), PartPose.offsetAndRotation(1.5216F, 1.8295F, -0.1582F, 0.0087F, 0.1222F, 0.0F));

		PartDefinition cube_r196 = Lowerjawbase.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(80, 66).addBox(-0.8654F, -2.3008F, -0.5176F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.194F)), PartPose.offsetAndRotation(0.9216F, 1.8295F, -8.7582F, 1.8116F, 0.0856F, 0.0152F));

		PartDefinition cube_r197 = Lowerjawbase.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(72, 105).addBox(-0.8654F, 1.8176F, -0.3524F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.9216F, 1.8295F, -8.7582F, -1.3868F, 0.0856F, 0.0152F));

		PartDefinition cube_r198 = Lowerjawbase.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(82, 116).addBox(-0.8296F, -1.4033F, 2.87F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.9216F, 1.8295F, -8.7582F, 3.1068F, 0.0872F, 0.0031F));

		PartDefinition cube_r199 = Lowerjawbase.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(35, 115).addBox(-0.8296F, 3.0335F, 1.3121F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.9216F, 1.8295F, -8.7582F, -1.8673F, 0.0872F, 0.0031F));

		PartDefinition cube_r200 = Lowerjawbase.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(25, 112).addBox(-0.8296F, 2.2323F, -3.9562F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.9216F, 1.8295F, -8.7582F, -0.5583F, 0.0872F, 0.0031F));

		PartDefinition cube_r201 = Lowerjawbase.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(115, 32).addBox(-0.8305F, -1.5295F, -4.9682F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.195F)), PartPose.offsetAndRotation(0.9216F, 1.8295F, -8.7582F, 0.2713F, 0.0856F, 0.0152F));

		PartDefinition cube_r202 = Lowerjawbase.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(29, 101).addBox(-0.8305F, 1.3351F, -1.2008F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.206F))
				.texOffs(24, 101).addBox(-0.8305F, 1.3351F, -1.7008F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.9216F, 1.8295F, -8.7582F, -1.2559F, 0.0856F, 0.0152F));

		PartDefinition cube_r203 = Lowerjawbase.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(82, 92).addBox(-0.8654F, -1.6883F, -1.8064F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.9216F, 1.8295F, -8.7582F, 0.3149F, 0.0856F, 0.0152F));

		PartDefinition cube_r204 = Lowerjawbase.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(108, 77).addBox(-1.2535F, -3.9301F, -8.6396F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.5216F, 1.8295F, -0.1582F, 0.192F, 0.0333F, 0.0151F));

		PartDefinition cube_r205 = Lowerjawbase.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(108, 73).addBox(-0.9398F, -2.2953F, -0.981F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(108, 69).addBox(-0.9398F, -2.3953F, -1.781F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(58, 108).addBox(-0.9398F, -2.4953F, -2.581F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.9216F, 1.8295F, -8.7582F, 0.1928F, 0.0856F, 0.0152F));

		PartDefinition cube_r206 = Lowerjawbase.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(108, 52).addBox(-0.9398F, -3.3559F, -2.9113F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.9216F, 1.8295F, -8.7582F, 0.4982F, 0.0856F, 0.0152F));

		PartDefinition cube_r207 = Lowerjawbase.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(41, 108).addBox(-0.9398F, -4.2168F, -3.1488F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.9216F, 1.8295F, -8.7582F, 0.76F, 0.0856F, 0.0152F));

		PartDefinition cube_r208 = Lowerjawbase.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(36, 108).addBox(-0.9398F, -4.6513F, -3.4179F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.9216F, 1.8295F, -8.7582F, 0.9345F, 0.0856F, 0.0152F));

		PartDefinition cube_r209 = Lowerjawbase.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(75, 28).addBox(-0.3821F, -4.0539F, -8.7717F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.5216F, 1.8295F, -0.1582F, 0.2799F, 0.1214F, 0.0151F));

		PartDefinition cube_r210 = Lowerjawbase.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(46, 90).addBox(-0.3777F, -3.2466F, -5.7991F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(1.5216F, 1.8295F, -0.1582F, 0.1789F, 0.1222F, 0.0F));

		PartDefinition cube_r211 = Lowerjawbase.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(5, 105).addBox(-0.9122F, 1.2403F, 3.2959F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(1.5216F, 1.8295F, -0.1582F, -2.9627F, 0.0F, 0.0018F));

		PartDefinition cube_r212 = Lowerjawbase.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(60, 95).addBox(-0.9122F, 2.8078F, -3.0853F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(1.5216F, 1.8295F, -0.1582F, -1.4356F, 0.0F, 0.0018F));

		PartDefinition cube_r213 = Lowerjawbase.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(46, 111).addBox(-0.9122F, -2.95F, -3.3799F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(1.5216F, 1.8295F, -0.1582F, 0.0916F, 0.0F, 0.0018F));

		PartDefinition cube_r214 = Lowerjawbase.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(75, 83).addBox(-0.3821F, 6.0604F, -2.7915F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(1.5216F, 1.8295F, -0.1582F, -1.4131F, 0.1214F, 0.0151F));

		PartDefinition cube_r215 = Lowerjawbase.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(32, 88).addBox(-0.3821F, 4.8767F, -2.662F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.205F)), PartPose.offsetAndRotation(1.5216F, 1.8295F, -0.1582F, -1.5091F, 0.1214F, 0.0151F));

		PartDefinition cube_r216 = Lowerjawbase.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(75, 89).addBox(-0.3777F, -0.2667F, -8.0346F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(1.5216F, 1.8295F, -0.1582F, -0.192F, 0.1222F, 0.0F));

		PartDefinition cube_r217 = Lowerjawbase.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(67, 102).addBox(-0.3777F, 0.2137F, 4.0073F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.202F)), PartPose.offsetAndRotation(1.5216F, 1.8295F, -0.1582F, -2.9845F, 0.1222F, 0.0F));

		PartDefinition cube_r218 = Lowerjawbase.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(9, 87).addBox(-0.3777F, 4.6061F, -1.3727F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.5216F, 1.8295F, -0.1582F, -1.5882F, 0.1222F, 0.0F));

		PartDefinition cube_r219 = Lowerjawbase.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(67, 98).addBox(-0.6854F, -0.7301F, -0.3529F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.004F, 1.6946F, -3.0149F, -0.2467F, 0.4178F, -0.0208F));

		PartDefinition cube_r220 = Lowerjawbase.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(35, 98).addBox(-0.3681F, -0.3327F, 0.948F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.004F, 1.6946F, -3.0149F, 0.0624F, 0.1565F, -0.0384F));

		PartDefinition cube_r221 = Lowerjawbase.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(105, 116).addBox(-0.3681F, 0.2218F, 3.6107F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(21, 97).addBox(-0.3681F, 0.2218F, 2.2107F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.004F, 1.6946F, -3.0149F, 0.2806F, 0.1565F, -0.0384F));

		PartDefinition leftFace = Head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offset(-0.3F, -0.4936F, -2.0747F));

		PartDefinition cube_r222 = leftFace.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(71, 73).addBox(-0.4021F, -1.2612F, 2.9554F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.104F, 2.0674F, -12.4932F, 0.1701F, 0.034F, 0.0138F));

		PartDefinition cube_r223 = leftFace.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(35, 94).addBox(-0.5829F, -0.5805F, -0.8413F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.461F, 0.0051F, -9.7285F, -0.0481F, 0.0696F, -0.01F));

		PartDefinition cube_r224 = leftFace.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(82, 87).addBox(-0.5F, -1.0F, -1.05F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4501F, 1.4409F, -8.9194F, -1.5232F, 0.0679F, -0.0185F));

		PartDefinition cube_r225 = leftFace.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(55, 115).addBox(-0.5829F, -0.1916F, -1.268F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.461F, 0.0051F, -9.7285F, -0.0045F, 0.0696F, -0.01F));

		PartDefinition cube_r226 = leftFace.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(87, 65).addBox(-0.3757F, -1.9787F, 1.0724F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.104F, 2.0674F, -12.4932F, -0.1269F, 0.0679F, -0.0185F));

		PartDefinition cube_r227 = leftFace.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(77, 107).addBox(-0.5F, -2.15F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.5334F, 2.4923F, -7.9675F, 0.0042F, 0.0697F, -0.004F));

		PartDefinition cube_r228 = leftFace.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(14, 94).addBox(-0.4622F, -1.4062F, -0.8677F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.461F, 0.0051F, -9.7285F, 1.9771F, 0.0657F, 0.027F));

		PartDefinition cube_r229 = leftFace.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(115, 54).addBox(-0.4622F, -1.3633F, -1.8327F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.461F, 0.0051F, -9.7285F, 0.6244F, 0.0657F, 0.027F));

		PartDefinition cube_r230 = leftFace.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(93, 40).addBox(-0.4622F, 0.2839F, -2.183F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.461F, 0.0051F, -9.7285F, -0.2046F, 0.0657F, 0.027F));

		PartDefinition cube_r231 = leftFace.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(107, 0).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(0.3349F, 0.8987F, -12.1224F, 1.1035F, 0.0671F, -0.022F));

		PartDefinition cube_r232 = leftFace.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(112, 41).addBox(-0.4252F, -0.7994F, -0.1947F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.3396F, 1.4862F, -12.2445F, -0.2055F, 0.0671F, -0.022F));

		PartDefinition cube_r233 = leftFace.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(35, 112).addBox(-0.194F, -0.9737F, -0.8102F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.154F)), PartPose.offsetAndRotation(0.104F, 2.0674F, -12.4932F, -1.7327F, 0.0671F, -0.022F));

		PartDefinition cube_r234 = leftFace.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(95, 111).addBox(-0.344F, -1.5927F, -0.8886F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.104F, 2.0674F, -12.4932F, -1.6454F, 0.0671F, -0.022F));

		PartDefinition cube_r235 = leftFace.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(105, 105).addBox(-0.6338F, -0.0377F, -0.0005F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.461F, -0.5949F, -10.7285F, 0.2836F, 0.0698F, -0.0015F));

		PartDefinition cube_r236 = leftFace.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(68, 11).addBox(-0.6437F, -0.0931F, 0.9257F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.461F, -0.5949F, -10.7285F, 0.2399F, 0.0698F, -0.0015F));

		PartDefinition cube_r237 = leftFace.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(36, 80).addBox(-1.4701F, -0.5F, -0.9786F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.4527F, -1.9198F, -4.2566F, 0.41F, 1.0978F, 0.2765F));

		PartDefinition cube_r238 = leftFace.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(73, 56).addBox(-0.1036F, -0.5F, -2.2536F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.4527F, -1.9198F, -4.2566F, 0.2213F, 0.5968F, 0.0332F));

		PartDefinition cube_r239 = leftFace.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(71, 116).addBox(-0.3628F, -3.7779F, 2.6879F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.5115F, 2.3422F, -7.0452F, 0.0694F, 0.2416F, -0.0344F));

		PartDefinition cube_r240 = leftFace.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(0, 68).addBox(-0.4022F, -3.854F, 0.303F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.5115F, 2.3422F, -7.0452F, 0.1597F, 0.244F, -0.0121F));

		PartDefinition cube_r241 = leftFace.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(5, 119).addBox(-0.4997F, -0.7045F, -1.224F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F))
				.texOffs(118, 91).addBox(-0.4997F, -0.7045F, -0.824F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.208F)), PartPose.offsetAndRotation(0.5694F, -0.0131F, -10.6473F, -2.5787F, 0.0521F, -0.0078F));

		PartDefinition cube_r242 = leftFace.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(113, 85).addBox(-0.4997F, -0.3678F, -0.3536F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(82, 113).addBox(-0.4997F, 0.2322F, -0.3536F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5694F, -0.0131F, -10.6473F, -1.1825F, 0.0521F, -0.0078F));

		PartDefinition cube_r243 = leftFace.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(15, 112).addBox(-0.4997F, 0.2706F, -0.6646F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(112, 8).addBox(-0.4997F, -0.2294F, -0.6646F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.208F)), PartPose.offsetAndRotation(0.5694F, -0.0131F, -10.6473F, -0.9817F, 0.0521F, -0.0078F));

		PartDefinition cube_r244 = leftFace.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(20, 112).addBox(-0.4997F, -1.2281F, -0.66F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F))
				.texOffs(112, 0).addBox(-0.4997F, -0.7281F, -0.66F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.5694F, -0.0131F, -10.6473F, -1.1999F, 0.0521F, -0.0078F));

		PartDefinition cube_r245 = leftFace.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(105, 101).addBox(-0.3385F, -2.1541F, -2.9646F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5115F, 2.3422F, -7.0452F, -1.8842F, 0.2351F, -0.0199F));

		PartDefinition cube_r246 = leftFace.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(114, 17).addBox(-0.3385F, 1.4994F, -3.4668F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.5115F, 2.3422F, -7.0452F, -2.9488F, 0.2351F, -0.0199F));

		PartDefinition cube_r247 = leftFace.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(114, 14).addBox(-0.3385F, -1.9798F, -3.2167F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5115F, 2.3422F, -7.0452F, -1.9889F, 0.2351F, -0.0199F));

		PartDefinition cube_r248 = leftFace.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(30, 115).addBox(-0.3385F, 2.1255F, -2.1306F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F))
				.texOffs(115, 29).addBox(-0.3385F, 2.8255F, -2.9806F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.5115F, 2.3422F, -7.0452F, -3.1233F, 0.2351F, -0.0199F));

		PartDefinition cube_r249 = leftFace.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(20, 115).addBox(-0.55F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.7779F, 0.2106F, -7.7376F, -0.2379F, 0.0995F, 0.0139F));

		PartDefinition cube_r250 = leftFace.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(15, 115).addBox(-0.3385F, -2.9431F, -0.5713F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.5115F, 2.3422F, -7.0452F, -0.2436F, 0.2351F, -0.0199F));

		PartDefinition cube_r251 = leftFace.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(114, 11).addBox(-0.3385F, -2.4279F, 1.792F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.5115F, 2.3422F, -7.0452F, 0.5855F, 0.2351F, -0.0199F));

		PartDefinition cube_r252 = leftFace.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(0, 114).addBox(-0.3385F, 2.0606F, 2.0587F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.5115F, 2.3422F, -7.0452F, 1.8945F, 0.2351F, -0.0199F));

		PartDefinition cube_r253 = leftFace.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(105, 97).addBox(-0.5F, -0.925F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.0017F, 1.6808F, -5.4626F, 0.2148F, 0.1388F, 0.0071F));

		PartDefinition cube_r254 = leftFace.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(82, 105).addBox(-0.6553F, -0.8F, 1.856F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(105, 81).addBox(-0.6553F, -0.8F, 1.056F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.7196F, 2.0801F, -8.5843F, 0.1275F, 0.1388F, 0.0071F));

		PartDefinition cube_r255 = leftFace.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(20, 108).addBox(-0.6203F, -0.8F, 0.3425F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(15, 108).addBox(-0.6203F, -0.5F, -0.4575F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(10, 108).addBox(-0.6203F, -0.8F, -1.2575F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(97, 107).addBox(-0.6203F, -0.8F, -2.0575F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(92, 107).addBox(-0.6203F, -1.0F, -2.8575F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(87, 107).addBox(-0.6203F, -1.1F, -3.6575F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.7196F, 2.0801F, -8.5843F, 0.1265F, 0.0522F, -0.004F));

		PartDefinition cube_r256 = leftFace.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(9, 81).addBox(-0.5F, -1.4F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1563F, 0.3537F, -4.7031F, 0.0186F, 0.2074F, -0.0273F));

		PartDefinition cube_r257 = leftFace.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(84, 78).addBox(-0.4022F, -1.9944F, 0.02F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5115F, 2.3422F, -7.0452F, 0.2121F, 0.244F, -0.0121F));

		PartDefinition cube_r258 = leftFace.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(42, 95).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(1.484F, 1.1861F, -1.9369F, 1.789F, 0.0F, 0.0F));

		PartDefinition cube_r259 = leftFace.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(65, 118).addBox(-0.5F, 0.05F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F))
				.texOffs(118, 63).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(1.484F, -1.1994F, -0.6414F, -2.618F, 0.0F, 0.0F));

		PartDefinition cube_r260 = leftFace.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(110, 99).addBox(-0.5F, -0.15F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.484F, -0.5001F, -0.6719F, -1.6144F, 0.0F, 0.0F));

		PartDefinition cube_r261 = leftFace.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(118, 60).addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(1.484F, 0.1208F, -0.9952F, -0.48F, 0.0F, 0.0F));

		PartDefinition cube_r262 = leftFace.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(118, 57).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.484F, 0.7417F, -1.3184F, 1.0908F, 0.0F, 0.0F));

		PartDefinition cube_r263 = leftFace.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(110, 95).addBox(-0.5F, -0.15F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(1.484F, 1.1556F, -2.6362F, 3.098F, 0.0F, 0.0F));

		PartDefinition cube_r264 = leftFace.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(55, 118).addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.484F, 1.0946F, -3.3335F, -1.6581F, 0.0F, 0.0F));

		PartDefinition cube_r265 = leftFace.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(110, 81).addBox(-0.5F, -1.85F, -0.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(1.484F, 0.4737F, -3.6568F, -1.0908F, 0.0F, 0.0F));

		PartDefinition cube_r266 = leftFace.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(95, 3).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.484F, -0.2237F, -3.7178F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r267 = leftFace.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(118, 50).addBox(-0.5F, -0.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(1.484F, -0.9237F, -3.7178F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r268 = leftFace.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(50, 118).addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.484F, -1.623F, -3.6872F, 3.098F, 0.0F, 0.0F));

		PartDefinition cube_r269 = leftFace.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(45, 118).addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(1.484F, -2.118F, -3.1923F, -2.3562F, 0.0F, 0.0F));

		PartDefinition cube_r270 = leftFace.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(118, 72).addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.484F, -2.2395F, -2.5029F, -1.3963F, 0.0F, 0.0F));

		PartDefinition cube_r271 = leftFace.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(118, 69).addBox(-0.5F, -0.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(1.484F, -2.1482F, -1.8089F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r272 = leftFace.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(118, 66).addBox(-0.2825F, -0.4025F, 0.4812F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(1.2665F, -0.797F, -1.9095F, 1.309F, 0.0F, 0.0F));

		PartDefinition cube_r273 = leftFace.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(50, 115).addBox(-0.3925F, -0.1922F, -0.3896F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(45, 115).addBox(-0.7175F, -0.1922F, -0.3896F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.3F)), PartPose.offsetAndRotation(1.2665F, -0.797F, -1.9095F, -1.6232F, 0.0F, 0.0F));

		PartDefinition cube_r274 = leftFace.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(70, 46).addBox(-0.5F, -0.9F, -2.9F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(1.449F, 1.6895F, 0.6398F, -1.6406F, 0.0F, 0.0F));

		PartDefinition cube_r275 = leftFace.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(117, 110).addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(1.449F, 2.4585F, 0.8603F, -2.8623F, 0.0F, 0.0F));

		PartDefinition cube_r276 = leftFace.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(95, 44).addBox(-0.5F, -0.9F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(1.449F, 2.265F, 0.0841F, -1.8151F, 0.0F, 0.0F));

		PartDefinition cube_r277 = leftFace.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(110, 4).addBox(-0.5F, -1.9F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(1.449F, 1.847F, -0.5981F, -0.5498F, 0.0F, 0.0F));

		PartDefinition cube_r278 = leftFace.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(117, 107).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(1.449F, 1.0691F, -0.7848F, 0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r279 = leftFace.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(92, 117).addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(1.449F, 0.3127F, -0.5244F, 1.2392F, 0.0F, 0.0F));

		PartDefinition cube_r280 = leftFace.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(10, 118).addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F))
				.texOffs(0, 110).addBox(-0.5F, -1.4F, -1.6F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.093F)), PartPose.offsetAndRotation(1.449F, -0.4033F, -0.1674F, 2.6791F, 0.0F, 0.0F));

		PartDefinition cube_r281 = leftFace.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(87, 117).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(1.449F, -1.0665F, 0.28F, -2.1642F, 0.0F, 0.0F));

		PartDefinition cube_r282 = leftFace.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(60, 117).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(1.449F, -1.4785F, 0.9657F, -1.0297F, 0.0F, 0.0F));

		PartDefinition cube_r283 = leftFace.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(115, 116).addBox(-0.5F, -1.2F, 0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(1.449F, -0.7727F, 0.0702F, -0.637F, 0.0F, 0.0F));

		PartDefinition cube_r284 = leftFace.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(69, 40).addBox(-0.5F, -1.2791F, -0.7751F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(1.504F, 2.4573F, 1.7955F, 1.5272F, 0.0F, 0.0F));

		PartDefinition cube_r285 = leftFace.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(110, 30).addBox(-0.5F, -0.5598F, -0.3186F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.209F)), PartPose.offsetAndRotation(1.504F, 2.4573F, 1.7955F, 0.2531F, 0.0F, 0.0F));

		PartDefinition cube_r286 = leftFace.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(102, 109).addBox(-0.5F, -0.5598F, 0.0814F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.209F)), PartPose.offsetAndRotation(1.504F, 2.4573F, 1.7955F, 0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r287 = leftFace.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(20, 118).addBox(-1.0F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.804F, -2.5432F, 1.0308F, 1.6646F, 0.0784F, -0.6945F));

		PartDefinition cube_r288 = leftFace.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(15, 118).addBox(-1.0F, 0.0F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.804F, -2.122F, 0.4718F, 0.4896F, 0.4396F, -0.6739F));

		PartDefinition cube_r289 = leftFace.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(82, 109).addBox(-0.25F, -0.8F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(1.254F, -0.5707F, 2.3719F, 0.8988F, 0.0F, 0.0F));

		PartDefinition cube_r290 = leftFace.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(100, 41).addBox(-1.825F, -0.05F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(100, 26).addBox(-1.825F, -0.65F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.1384F, -1.1938F, 2.1575F, -2.6922F, -0.4485F, -1.0953F));

		PartDefinition cube_r291 = leftFace.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(72, 109).addBox(-0.25F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.254F, -0.5707F, 2.3719F, 0.7679F, 0.0F, 0.0F));

		PartDefinition rightFace = Head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offset(0.3F, -0.4936F, -2.0747F));

		PartDefinition cube_r292 = rightFace.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(71, 73).mirror().addBox(-0.5979F, -1.2612F, 2.9554F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-0.104F, 2.0674F, -12.4932F, 0.1701F, -0.034F, -0.0138F));

		PartDefinition cube_r293 = rightFace.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(35, 94).mirror().addBox(-0.4171F, -0.5805F, -0.8413F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.461F, 0.0051F, -9.7285F, -0.0481F, -0.0696F, 0.01F));

		PartDefinition cube_r294 = rightFace.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(82, 87).mirror().addBox(-0.5F, -1.0F, -1.05F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4501F, 1.4409F, -8.9194F, -1.5232F, -0.0679F, 0.0185F));

		PartDefinition cube_r295 = rightFace.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(55, 115).mirror().addBox(-0.4171F, -0.1916F, -1.268F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(-0.461F, 0.0051F, -9.7285F, -0.0045F, -0.0696F, 0.01F));

		PartDefinition cube_r296 = rightFace.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(87, 65).mirror().addBox(-0.6243F, -1.9787F, 1.0724F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.104F, 2.0674F, -12.4932F, -0.1269F, -0.0679F, 0.0185F));

		PartDefinition cube_r297 = rightFace.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(77, 107).mirror().addBox(-0.5F, -2.15F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.5334F, 2.4923F, -7.9675F, 0.0042F, -0.0697F, 0.004F));

		PartDefinition cube_r298 = rightFace.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(14, 94).mirror().addBox(-0.5378F, -1.4062F, -0.8677F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.461F, 0.0051F, -9.7285F, 1.9771F, -0.0657F, -0.027F));

		PartDefinition cube_r299 = rightFace.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(115, 54).mirror().addBox(-0.5378F, -1.3633F, -1.8327F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.461F, 0.0051F, -9.7285F, 0.6244F, -0.0657F, -0.027F));

		PartDefinition cube_r300 = rightFace.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(93, 40).mirror().addBox(-0.5378F, 0.2839F, -2.183F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.461F, 0.0051F, -9.7285F, -0.2046F, -0.0657F, -0.027F));

		PartDefinition cube_r301 = rightFace.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(107, 0).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.154F)).mirror(false), PartPose.offsetAndRotation(-0.3349F, 0.8987F, -12.1224F, 1.1035F, -0.0671F, 0.022F));

		PartDefinition cube_r302 = rightFace.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(112, 41).mirror().addBox(-0.5748F, -0.7994F, -0.1947F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-0.3396F, 1.4862F, -12.2445F, -0.2055F, -0.0671F, 0.022F));

		PartDefinition cube_r303 = rightFace.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(35, 112).mirror().addBox(-0.806F, -0.9737F, -0.8102F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.154F)).mirror(false), PartPose.offsetAndRotation(-0.104F, 2.0674F, -12.4932F, -1.7327F, -0.0671F, 0.022F));

		PartDefinition cube_r304 = rightFace.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(95, 111).mirror().addBox(-0.656F, -1.5927F, -0.8886F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.104F, 2.0674F, -12.4932F, -1.6454F, -0.0671F, 0.022F));

		PartDefinition cube_r305 = rightFace.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(105, 105).mirror().addBox(-0.3663F, -0.0377F, -0.0005F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.461F, -0.5949F, -10.7285F, 0.2836F, -0.0698F, 0.0015F));

		PartDefinition cube_r306 = rightFace.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(68, 11).mirror().addBox(-0.3563F, -0.0931F, 0.9257F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.461F, -0.5949F, -10.7285F, 0.2399F, -0.0698F, 0.0015F));

		PartDefinition cube_r307 = rightFace.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(36, 80).mirror().addBox(-0.5299F, -0.5F, -0.9786F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.4527F, -1.9198F, -4.2566F, 0.41F, -1.0978F, -0.2765F));

		PartDefinition cube_r308 = rightFace.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(73, 56).mirror().addBox(-0.8964F, -0.5F, -2.2536F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.4527F, -1.9198F, -4.2566F, 0.2213F, -0.5968F, -0.0332F));

		PartDefinition cube_r309 = rightFace.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(71, 116).mirror().addBox(-0.6372F, -3.7779F, 2.6879F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.5115F, 2.3422F, -7.0452F, 0.0694F, -0.2416F, 0.0344F));

		PartDefinition cube_r310 = rightFace.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(0, 68).mirror().addBox(-0.5978F, -3.854F, 0.303F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.5115F, 2.3422F, -7.0452F, 0.1597F, -0.244F, 0.0121F));

		PartDefinition cube_r311 = rightFace.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(5, 119).mirror().addBox(-0.5003F, -0.7045F, -1.224F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)).mirror(false)
				.texOffs(118, 91).mirror().addBox(-0.5003F, -0.7045F, -0.824F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.208F)).mirror(false), PartPose.offsetAndRotation(-0.5694F, -0.0131F, -10.6473F, -2.5787F, -0.0521F, 0.0078F));

		PartDefinition cube_r312 = rightFace.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(113, 85).mirror().addBox(-0.5003F, -0.3678F, -0.3536F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(82, 113).mirror().addBox(-0.5003F, 0.2322F, -0.3536F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.5694F, -0.0131F, -10.6473F, -1.1825F, -0.0521F, 0.0078F));

		PartDefinition cube_r313 = rightFace.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(15, 112).mirror().addBox(-0.5003F, 0.2706F, -0.6646F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(112, 8).mirror().addBox(-0.5003F, -0.2294F, -0.6646F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.208F)).mirror(false), PartPose.offsetAndRotation(-0.5694F, -0.0131F, -10.6473F, -0.9817F, -0.0521F, 0.0078F));

		PartDefinition cube_r314 = rightFace.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(20, 112).mirror().addBox(-0.5003F, -1.2281F, -0.66F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.204F)).mirror(false)
				.texOffs(112, 0).mirror().addBox(-0.5003F, -0.7281F, -0.66F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.5694F, -0.0131F, -10.6473F, -1.1999F, -0.0521F, 0.0078F));

		PartDefinition cube_r315 = rightFace.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(105, 101).mirror().addBox(-0.6615F, -2.1541F, -2.9646F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5115F, 2.3422F, -7.0452F, -1.8842F, -0.2351F, 0.0199F));

		PartDefinition cube_r316 = rightFace.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(114, 17).mirror().addBox(-0.6615F, 1.4994F, -3.4668F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-0.5115F, 2.3422F, -7.0452F, -2.9488F, -0.2351F, 0.0199F));

		PartDefinition cube_r317 = rightFace.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(114, 14).mirror().addBox(-0.6615F, -1.9798F, -3.2167F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.5115F, 2.3422F, -7.0452F, -1.9889F, -0.2351F, 0.0199F));

		PartDefinition cube_r318 = rightFace.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(30, 115).mirror().addBox(-0.6615F, 2.1255F, -2.1306F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false)
				.texOffs(115, 29).mirror().addBox(-0.6615F, 2.8255F, -2.9806F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.5115F, 2.3422F, -7.0452F, -3.1233F, -0.2351F, 0.0199F));

		PartDefinition cube_r319 = rightFace.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(20, 115).mirror().addBox(-0.45F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.7779F, 0.2106F, -7.7376F, -0.2379F, -0.0995F, -0.0139F));

		PartDefinition cube_r320 = rightFace.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(15, 115).mirror().addBox(-0.6615F, -2.9431F, -0.5713F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(-0.5115F, 2.3422F, -7.0452F, -0.2436F, -0.2351F, 0.0199F));

		PartDefinition cube_r321 = rightFace.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(114, 11).mirror().addBox(-0.6615F, -2.4279F, 1.792F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.5115F, 2.3422F, -7.0452F, 0.5855F, -0.2351F, 0.0199F));

		PartDefinition cube_r322 = rightFace.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(0, 114).mirror().addBox(-0.6615F, 2.0606F, 2.0587F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.5115F, 2.3422F, -7.0452F, 1.8945F, -0.2351F, 0.0199F));

		PartDefinition cube_r323 = rightFace.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(105, 97).mirror().addBox(-0.5F, -0.925F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.0017F, 1.6808F, -5.4626F, 0.2148F, -0.1388F, -0.0071F));

		PartDefinition cube_r324 = rightFace.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(82, 105).mirror().addBox(-0.3447F, -0.8F, 1.856F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(105, 81).mirror().addBox(-0.3447F, -0.8F, 1.056F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.7196F, 2.0801F, -8.5843F, 0.1275F, -0.1388F, -0.0071F));

		PartDefinition cube_r325 = rightFace.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(20, 108).mirror().addBox(-0.3797F, -0.8F, 0.3425F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(15, 108).mirror().addBox(-0.3797F, -0.5F, -0.4575F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(10, 108).mirror().addBox(-0.3797F, -0.8F, -1.2575F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(97, 107).mirror().addBox(-0.3797F, -0.8F, -2.0575F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(92, 107).mirror().addBox(-0.3797F, -1.0F, -2.8575F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(87, 107).mirror().addBox(-0.3797F, -1.1F, -3.6575F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.7196F, 2.0801F, -8.5843F, 0.1265F, -0.0522F, 0.004F));

		PartDefinition cube_r326 = rightFace.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(9, 81).mirror().addBox(-0.5F, -1.4F, -1.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.1563F, 0.3537F, -4.7031F, 0.0186F, -0.2074F, 0.0273F));

		PartDefinition cube_r327 = rightFace.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(84, 78).mirror().addBox(-0.5978F, -1.9944F, 0.02F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5115F, 2.3422F, -7.0452F, 0.2121F, -0.244F, 0.0121F));

		PartDefinition cube_r328 = rightFace.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(42, 95).mirror().addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(-1.484F, 1.1861F, -1.9369F, 1.789F, 0.0F, 0.0F));

		PartDefinition cube_r329 = rightFace.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(65, 118).mirror().addBox(-0.5F, 0.05F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)).mirror(false)
				.texOffs(118, 63).mirror().addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(-1.484F, -1.1994F, -0.6414F, -2.618F, 0.0F, 0.0F));

		PartDefinition cube_r330 = rightFace.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(110, 99).mirror().addBox(-0.5F, -0.15F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-1.484F, -0.5001F, -0.6719F, -1.6144F, 0.0F, 0.0F));

		PartDefinition cube_r331 = rightFace.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(118, 60).mirror().addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(-1.484F, 0.1208F, -0.9952F, -0.48F, 0.0F, 0.0F));

		PartDefinition cube_r332 = rightFace.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(118, 57).mirror().addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-1.484F, 0.7417F, -1.3184F, 1.0908F, 0.0F, 0.0F));

		PartDefinition cube_r333 = rightFace.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(110, 95).mirror().addBox(-0.5F, -0.15F, -0.85F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-1.484F, 1.1556F, -2.6362F, 3.098F, 0.0F, 0.0F));

		PartDefinition cube_r334 = rightFace.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(55, 118).mirror().addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-1.484F, 1.0946F, -3.3335F, -1.6581F, 0.0F, 0.0F));

		PartDefinition cube_r335 = rightFace.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(110, 81).mirror().addBox(-0.5F, -1.85F, -0.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-1.484F, 0.4737F, -3.6568F, -1.0908F, 0.0F, 0.0F));

		PartDefinition cube_r336 = rightFace.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(95, 3).mirror().addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-1.484F, -0.2237F, -3.7178F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r337 = rightFace.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(118, 50).mirror().addBox(-0.5F, -0.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(-1.484F, -0.9237F, -3.7178F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r338 = rightFace.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(50, 118).mirror().addBox(-0.5F, -0.85F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-1.484F, -1.623F, -3.6872F, 3.098F, 0.0F, 0.0F));

		PartDefinition cube_r339 = rightFace.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(45, 118).mirror().addBox(-0.5F, -0.85F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(-1.484F, -2.118F, -3.1923F, -2.3562F, 0.0F, 0.0F));

		PartDefinition cube_r340 = rightFace.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(118, 72).mirror().addBox(-0.5F, -0.15F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-1.484F, -2.2395F, -2.5029F, -1.3963F, 0.0F, 0.0F));

		PartDefinition cube_r341 = rightFace.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(118, 69).mirror().addBox(-0.5F, -0.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(-1.484F, -2.1482F, -1.8089F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r342 = rightFace.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(118, 66).mirror().addBox(-0.7175F, -0.4025F, 0.4812F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-1.2665F, -0.797F, -1.9095F, 1.309F, 0.0F, 0.0F));

		PartDefinition cube_r343 = rightFace.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(50, 115).mirror().addBox(-0.6075F, -0.1922F, -0.3896F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(45, 115).mirror().addBox(-0.2825F, -0.1922F, -0.3896F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.3F)).mirror(false), PartPose.offsetAndRotation(-1.2665F, -0.797F, -1.9095F, -1.6232F, 0.0F, 0.0F));

		PartDefinition cube_r344 = rightFace.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(70, 46).mirror().addBox(-0.5F, -0.9F, -2.9F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-1.449F, 1.6895F, 0.6398F, -1.6406F, 0.0F, 0.0F));

		PartDefinition cube_r345 = rightFace.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(117, 110).mirror().addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-1.449F, 2.4585F, 0.8603F, -2.8623F, 0.0F, 0.0F));

		PartDefinition cube_r346 = rightFace.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(95, 44).mirror().addBox(-0.5F, -0.9F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-1.449F, 2.265F, 0.0841F, -1.8151F, 0.0F, 0.0F));

		PartDefinition cube_r347 = rightFace.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(110, 4).mirror().addBox(-0.5F, -1.9F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-1.449F, 1.847F, -0.5981F, -0.5498F, 0.0F, 0.0F));

		PartDefinition cube_r348 = rightFace.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(117, 107).mirror().addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-1.449F, 1.0691F, -0.7848F, 0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r349 = rightFace.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(92, 117).mirror().addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(-1.449F, 0.3127F, -0.5244F, 1.2392F, 0.0F, 0.0F));

		PartDefinition cube_r350 = rightFace.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(10, 118).mirror().addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false)
				.texOffs(0, 110).mirror().addBox(-0.5F, -1.4F, -1.6F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.093F)).mirror(false), PartPose.offsetAndRotation(-1.449F, -0.4033F, -0.1674F, 2.6791F, 0.0F, 0.0F));

		PartDefinition cube_r351 = rightFace.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(87, 117).mirror().addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(-1.449F, -1.0665F, 0.28F, -2.1642F, 0.0F, 0.0F));

		PartDefinition cube_r352 = rightFace.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(60, 117).mirror().addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-1.449F, -1.4785F, 0.9657F, -1.0297F, 0.0F, 0.0F));

		PartDefinition cube_r353 = rightFace.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(115, 116).mirror().addBox(-0.5F, -1.2F, 0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-1.449F, -0.7727F, 0.0702F, -0.637F, 0.0F, 0.0F));

		PartDefinition cube_r354 = rightFace.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(69, 40).mirror().addBox(-0.5F, -1.2791F, -0.7751F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.204F)).mirror(false), PartPose.offsetAndRotation(-1.504F, 2.4573F, 1.7955F, 1.5272F, 0.0F, 0.0F));

		PartDefinition cube_r355 = rightFace.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(110, 30).mirror().addBox(-0.5F, -0.5598F, -0.3186F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.209F)).mirror(false), PartPose.offsetAndRotation(-1.504F, 2.4573F, 1.7955F, 0.2531F, 0.0F, 0.0F));

		PartDefinition cube_r356 = rightFace.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(102, 109).mirror().addBox(-0.5F, -0.5598F, 0.0814F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.209F)).mirror(false), PartPose.offsetAndRotation(-1.504F, 2.4573F, 1.7955F, 0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r357 = rightFace.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(20, 118).mirror().addBox(0.0F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.804F, -2.5432F, 1.0308F, 1.6646F, -0.0784F, 0.6945F));

		PartDefinition cube_r358 = rightFace.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(15, 118).mirror().addBox(0.0F, 0.0F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.804F, -2.122F, 0.4718F, 0.4896F, -0.4396F, 0.6739F));

		PartDefinition cube_r359 = rightFace.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(82, 109).mirror().addBox(-0.75F, -0.8F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-1.254F, -0.5707F, 2.3719F, 0.8988F, 0.0F, 0.0F));

		PartDefinition cube_r360 = rightFace.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(100, 41).mirror().addBox(-0.175F, -0.05F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(100, 26).mirror().addBox(-0.175F, -0.65F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.1384F, -1.1938F, 2.1575F, -2.6922F, 0.4485F, 1.0953F));

		PartDefinition cube_r361 = rightFace.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(72, 109).mirror().addBox(-0.75F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.254F, -0.5707F, 2.3719F, 0.7679F, 0.0F, 0.0F));

		PartDefinition Rightupperarm = Bodyfront.addOrReplaceChild("Rightupperarm", CubeListBuilder.create().texOffs(112, 107).addBox(-0.5F, -0.3353F, -0.1912F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(3.4852F, 3.8329F, -6.7449F, 0.2728F, -0.342F, -1.2032F));

		PartDefinition cube_r362 = Rightupperarm.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(110, 103).addBox(-0.5F, 0.1173F, -0.2502F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.8928F, 2.405F, 0.2269F, 0.0F, 0.0F));

		PartDefinition cube_r363 = Rightupperarm.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(100, 7).addBox(-0.5F, -2.634F, -0.3427F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, 3.8928F, 2.405F, 0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r364 = Rightupperarm.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(113, 26).addBox(-0.5F, -2.4F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 1.9654F, 0.3741F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r365 = Rightupperarm.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(90, 103).addBox(-0.5F, -2.0F, 0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 1.9654F, 0.3741F, 0.2793F, 0.0F, 0.0F));

		PartDefinition cube_r366 = Rightupperarm.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(5, 113).addBox(-0.5F, 0.0F, 0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, -1.2416F, -0.0686F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r367 = Rightupperarm.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(112, 110).addBox(-0.5F, -1.0F, 0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3353F, -0.4912F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r368 = Rightupperarm.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(113, 64).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.0F, 0.6647F, -0.1912F, -0.7854F, 0.0F, 0.0F));

		PartDefinition Rightlowerarm = Rightupperarm.addOrReplaceChild("Rightlowerarm", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4002F, 5.8188F, 2.4341F, -0.9778F, 0.1175F, 0.1384F));

		PartDefinition cube_r369 = Rightlowerarm.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(103, 85).addBox(-0.5F, -1.85F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5F, 6.2339F, -0.3129F, -3.0543F, 0.0F, 3.1416F));

		PartDefinition cube_r370 = Rightlowerarm.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(48, 84).addBox(-0.5F, 4.1F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F))
				.texOffs(53, 79).addBox(-0.5F, -1.5F, -0.4F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.5F, 1.3F, 0.0F, 3.098F, 0.0F, 3.1416F));

		PartDefinition cube_r371 = Rightlowerarm.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(103, 29).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 4.3833F, 1.8398F, -2.9234F, 0.0F, 3.1416F));

		PartDefinition cube_r372 = Rightlowerarm.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(95, 98).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.5F, 1.3947F, 1.5783F, 3.0543F, 0.0F, 3.1416F));

		PartDefinition cube_r373 = Rightlowerarm.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(103, 77).addBox(-0.5F, -1.5F, -1.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 1.3F, 0.0F, 2.8798F, 0.0F, 3.1416F));

		PartDefinition Righthand = Rightlowerarm.addOrReplaceChild("Righthand", CubeListBuilder.create(), PartPose.offsetAndRotation(0.9636F, 6.2541F, 0.662F, 1.0359F, 0.0393F, 0.2329F));

		PartDefinition cube_r374 = Righthand.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(21, 65).addBox(-1.0F, 0.0F, -0.5F, 2.0F, 6.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-1.0944F, -0.0062F, -0.5142F, -0.6545F, 0.0F, 0.0F));

		PartDefinition cube_r375 = Righthand.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(39, 51).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5944F, 0.0539F, -0.0922F, -0.0436F, 0.0F, 0.0F));

		PartDefinition Leftupperarm = Bodyfront.addOrReplaceChild("Leftupperarm", CubeListBuilder.create().texOffs(113, 67).addBox(-0.5F, -0.3353F, -0.1912F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-3.4652F, 3.8329F, -6.7449F, 0.0153F, 0.7747F, 1.3906F));

		PartDefinition cube_r376 = Leftupperarm.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(30, 111).addBox(-0.5F, 0.1173F, -0.2502F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.8928F, 2.405F, 0.2269F, 0.0F, 0.0F));

		PartDefinition cube_r377 = Leftupperarm.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(74, 100).addBox(-0.5F, -2.634F, -0.3427F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, 3.8928F, 2.405F, 0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r378 = Leftupperarm.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(113, 76).addBox(-0.5F, -2.4F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 1.9654F, 0.3741F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r379 = Leftupperarm.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(104, 12).addBox(-0.5F, -2.0F, 0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 1.9654F, 0.3741F, 0.2793F, 0.0F, 0.0F));

		PartDefinition cube_r380 = Leftupperarm.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(113, 73).addBox(-0.5F, 0.0F, 0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, -1.2416F, -0.0686F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r381 = Leftupperarm.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(71, 113).addBox(-0.5F, -1.0F, 0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3353F, -0.4912F, -0.4363F, 0.0F, 0.0F));

		PartDefinition cube_r382 = Leftupperarm.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(113, 70).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.0F, 0.6647F, -0.1912F, -0.7854F, 0.0F, 0.0F));

		PartDefinition Leftlowerarm = Leftupperarm.addOrReplaceChild("Leftlowerarm", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4002F, 5.8188F, 2.4341F, -0.9341F, -0.1175F, -0.1384F));

		PartDefinition cube_r383 = Leftlowerarm.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(12, 104).addBox(-0.5F, -1.85F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.5F, 6.2339F, -0.3129F, -3.0543F, 0.0F, -3.1416F));

		PartDefinition cube_r384 = Leftlowerarm.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(110, 38).addBox(-0.5F, 4.1F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F))
				.texOffs(58, 79).addBox(-0.5F, -1.5F, -0.4F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-0.5F, 1.3F, 0.0F, 3.098F, 0.0F, -3.1416F));

		PartDefinition cube_r385 = Leftlowerarm.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(103, 53).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 4.3833F, 1.8398F, -2.9234F, 0.0F, -3.1416F));

		PartDefinition cube_r386 = Leftlowerarm.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(99, 21).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.5F, 1.3947F, 1.5783F, 3.0543F, 0.0F, -3.1416F));

		PartDefinition cube_r387 = Leftlowerarm.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(100, 103).addBox(-0.5F, -1.5F, -1.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 1.3F, 0.0F, 2.8798F, 0.0F, -3.1416F));

		PartDefinition Lefthand = Leftlowerarm.addOrReplaceChild("Lefthand", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.9636F, 6.2541F, 0.662F, 1.0359F, -0.0393F, -0.2329F));

		PartDefinition cube_r388 = Lefthand.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(28, 65).addBox(-1.0F, 0.0F, -0.5F, 2.0F, 6.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(1.0944F, -0.0062F, -0.5142F, -0.6545F, 0.0F, 0.0F));

		PartDefinition cube_r389 = Lefthand.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(46, 56).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 8.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5944F, 0.0539F, -0.0922F, -0.0436F, 0.0F, 0.0F));

		PartDefinition bone = Bodyfront.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(3.18F, 3.2673F, -7.7949F, -0.0147F, 0.0183F, -0.0692F));

		PartDefinition cube_r390 = bone.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(69, 94).addBox(-0.5F, -0.45F, -1.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.182F, -3.3624F, 7.2106F, 0.0171F, 0.0077F, -0.0053F));

		PartDefinition cube_r391 = bone.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(9, 76).addBox(-0.5F, -0.5F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.1777F, -3.2927F, 6.6037F, 0.1916F, 0.0077F, -0.0053F));

		PartDefinition cube_r392 = bone.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(35, 62).addBox(-0.9833F, 0.0355F, -0.0636F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.6385F, -3.6676F, 3.9495F, 0.148F, 0.0077F, -0.0053F));

		PartDefinition cube_r393 = bone.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(75, 61).addBox(-1.0081F, 0.194F, 0.1894F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F))
				.texOffs(39, 75).addBox(-1.0081F, -0.106F, 0.1894F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.6385F, -2.3676F, 0.9495F, 0.3662F, 0.0092F, -0.0016F));

		PartDefinition cube_r394 = bone.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(19, 101).addBox(-0.22F, 1.17F, -0.4273F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-1.5994F, -1.0972F, -0.3557F, 0.201F, 0.4241F, 0.3622F));

		PartDefinition cube_r395 = bone.addOrReplaceChild("cube_r395", CubeListBuilder.create().texOffs(66, 115).addBox(-0.22F, -0.351F, 0.0132F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-1.5994F, -1.0972F, -0.3557F, 0.0265F, 0.4241F, 0.3622F));

		PartDefinition cube_r396 = bone.addOrReplaceChild("cube_r396", CubeListBuilder.create().texOffs(114, 20).addBox(-0.22F, 0.4145F, 0.0935F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-1.5994F, -1.0972F, -0.3557F, -0.2353F, 0.4241F, 0.3622F));

		PartDefinition cube_r397 = bone.addOrReplaceChild("cube_r397", CubeListBuilder.create().texOffs(94, 65).addBox(-1.6476F, -0.1944F, 0.0032F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(0.6385F, -1.8676F, -0.7505F, -0.5059F, 0.3259F, 0.2291F));

		PartDefinition cube_r398 = bone.addOrReplaceChild("cube_r398", CubeListBuilder.create().texOffs(53, 94).addBox(-1.6476F, -0.1944F, 0.1032F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.6385F, -1.8676F, -0.7505F, 0.2359F, 0.3259F, 0.2291F));

		PartDefinition cube_r399 = bone.addOrReplaceChild("cube_r399", CubeListBuilder.create().texOffs(28, 97).addBox(-1.6476F, 1.0522F, -0.7354F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6385F, -1.8676F, -0.7505F, 0.8904F, 0.3259F, 0.2291F));

		PartDefinition bone4 = Bodyfront.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.16F, 3.2673F, -7.7949F, -0.0147F, -0.0183F, 0.0692F));

		PartDefinition cube_r400 = bone4.addOrReplaceChild("cube_r400", CubeListBuilder.create().texOffs(69, 94).mirror().addBox(-0.5F, -0.45F, -1.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.182F, -3.3624F, 7.2106F, 0.0171F, -0.0077F, 0.0053F));

		PartDefinition cube_r401 = bone4.addOrReplaceChild("cube_r401", CubeListBuilder.create().texOffs(9, 76).mirror().addBox(-0.5F, -0.5F, -2.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.1777F, -3.2927F, 6.6037F, 0.1916F, -0.0077F, 0.0053F));

		PartDefinition cube_r402 = bone4.addOrReplaceChild("cube_r402", CubeListBuilder.create().texOffs(35, 62).mirror().addBox(-0.0167F, 0.0355F, -0.0636F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-0.6385F, -3.6676F, 3.9495F, 0.148F, -0.0077F, 0.0053F));

		PartDefinition cube_r403 = bone4.addOrReplaceChild("cube_r403", CubeListBuilder.create().texOffs(75, 61).mirror().addBox(0.0081F, 0.194F, 0.1894F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)).mirror(false)
				.texOffs(39, 75).mirror().addBox(0.0081F, -0.106F, 0.1894F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.6385F, -2.3676F, 0.9495F, 0.3662F, -0.0092F, 0.0016F));

		PartDefinition cube_r404 = bone4.addOrReplaceChild("cube_r404", CubeListBuilder.create().texOffs(19, 101).mirror().addBox(-0.78F, 1.17F, -0.4273F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(1.5994F, -1.0972F, -0.3557F, 0.201F, -0.4241F, -0.3622F));

		PartDefinition cube_r405 = bone4.addOrReplaceChild("cube_r405", CubeListBuilder.create().texOffs(66, 115).mirror().addBox(-0.78F, -0.351F, 0.0132F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(1.5994F, -1.0972F, -0.3557F, 0.0265F, -0.4241F, -0.3622F));

		PartDefinition cube_r406 = bone4.addOrReplaceChild("cube_r406", CubeListBuilder.create().texOffs(114, 20).mirror().addBox(-0.78F, 0.4145F, 0.0935F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(1.5994F, -1.0972F, -0.3557F, -0.2353F, -0.4241F, -0.3622F));

		PartDefinition cube_r407 = bone4.addOrReplaceChild("cube_r407", CubeListBuilder.create().texOffs(94, 65).mirror().addBox(0.6476F, -0.1944F, 0.0032F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(-0.6385F, -1.8676F, -0.7505F, -0.5059F, -0.3259F, -0.2291F));

		PartDefinition cube_r408 = bone4.addOrReplaceChild("cube_r408", CubeListBuilder.create().texOffs(53, 94).mirror().addBox(0.6476F, -0.1944F, 0.1032F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.6385F, -1.8676F, -0.7505F, 0.2359F, -0.3259F, -0.2291F));

		PartDefinition cube_r409 = bone4.addOrReplaceChild("cube_r409", CubeListBuilder.create().texOffs(28, 97).mirror().addBox(0.6476F, 1.0522F, -0.7354F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6385F, -1.8676F, -0.7505F, 0.8904F, -0.3259F, -0.2291F));

		PartDefinition Tailbase = Hips.addOrReplaceChild("Tailbase", CubeListBuilder.create().texOffs(53, 56).addBox(-0.5F, -1.6302F, -0.0406F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1562F, 2.932F, -0.0282F, -0.0872F, 0.0025F));

		PartDefinition cube_r410 = Tailbase.addOrReplaceChild("cube_r410", CubeListBuilder.create().texOffs(115, 119).addBox(0.0F, -0.4082F, -0.5156F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.2698F, 2.7594F, 0.6807F, 0.0F, 0.0F));

		PartDefinition cube_r411 = Tailbase.addOrReplaceChild("cube_r411", CubeListBuilder.create().texOffs(106, 65).mirror().addBox(-2.15F, -1.0F, -4.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.1302F, 6.4594F, 0.0F, 0.0436F, 0.0F));

		PartDefinition cube_r412 = Tailbase.addOrReplaceChild("cube_r412", CubeListBuilder.create().texOffs(106, 65).addBox(0.15F, -1.0F, -4.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1302F, 6.4594F, 0.0F, -0.0436F, 0.0F));

		PartDefinition cube_r413 = Tailbase.addOrReplaceChild("cube_r413", CubeListBuilder.create().texOffs(73, 119).addBox(0.0F, -2.8235F, 0.0045F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6581F, -0.0435F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r414 = Tailbase.addOrReplaceChild("cube_r414", CubeListBuilder.create().texOffs(45, 80).addBox(0.0F, -1.7427F, 0.0595F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.5581F, 1.9565F, -0.1484F, 0.0F, 0.0F));

		PartDefinition tail2 = Tailbase.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(24, 58).addBox(-0.5F, -1.9721F, 0.003F, 1.0F, 2.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3039F, 3.964F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r415 = tail2.addOrReplaceChild("cube_r415", CubeListBuilder.create().texOffs(70, 0).mirror().addBox(-2.25F, -1.0F, -2.5F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.4721F, 2.5029F, 0.0F, 0.0436F, 0.0F));

		PartDefinition cube_r416 = tail2.addOrReplaceChild("cube_r416", CubeListBuilder.create().texOffs(70, 0).addBox(0.25F, -1.0F, -2.5F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4721F, 2.5029F, 0.0F, -0.0436F, 0.0F));

		PartDefinition cube_r417 = tail2.addOrReplaceChild("cube_r417", CubeListBuilder.create().texOffs(120, 37).addBox(0.0F, 0.3768F, -0.4994F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3328F, 2.5043F, 0.48F, 0.0F, 0.0F));

		PartDefinition cube_r418 = tail2.addOrReplaceChild("cube_r418", CubeListBuilder.create().texOffs(82, 119).addBox(0.0F, 0.0899F, -1.0899F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3328F, 1.0043F, 0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r419 = tail2.addOrReplaceChild("cube_r419", CubeListBuilder.create().texOffs(120, 33).addBox(0.0F, -2.3706F, 0.0087F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.7803F, 1.9979F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r420 = tail2.addOrReplaceChild("cube_r420", CubeListBuilder.create().texOffs(119, 13).addBox(0.0F, -2.4334F, 0.0055F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.9F, 0.0F, -0.1658F, 0.0F, 0.0F));

		PartDefinition Tailmiddlebase = tail2.addOrReplaceChild("Tailmiddlebase", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.9951F, 3.889F, 0.0966F, -0.1309F, -0.0012F));

		PartDefinition cube_r421 = Tailmiddlebase.addOrReplaceChild("cube_r421", CubeListBuilder.create().texOffs(23, 20).mirror().addBox(-1.75F, -0.1F, 0.0F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.3492F, -0.0062F, 0.0526F, 0.0871F, 0.0046F));

		PartDefinition cube_r422 = Tailmiddlebase.addOrReplaceChild("cube_r422", CubeListBuilder.create().texOffs(23, 20).addBox(-0.25F, -0.1F, 0.0F, 2.0F, 0.0F, 7.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.3492F, -0.0062F, 0.0526F, -0.0871F, -0.0046F));

		PartDefinition cube_r423 = Tailmiddlebase.addOrReplaceChild("cube_r423", CubeListBuilder.create().texOffs(112, 119).addBox(0.0F, 2.6899F, 4.9101F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(109, 119).addBox(0.0F, 2.9899F, 8.9101F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(106, 119).addBox(0.0F, 2.9899F, 6.9101F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(103, 119).addBox(0.0F, 2.3899F, 2.9101F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.333F, -2.9811F, 0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r424 = Tailmiddlebase.addOrReplaceChild("cube_r424", CubeListBuilder.create().texOffs(23, 10).addBox(-0.5F, -0.5F, -0.9F, 1.0F, 2.0F, 7.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, -0.4962F, 0.8873F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r425 = Tailmiddlebase.addOrReplaceChild("cube_r425", CubeListBuilder.create().texOffs(120, 100).addBox(0.0F, -1.3F, 0.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.8783F, 3.9666F, -0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r426 = Tailmiddlebase.addOrReplaceChild("cube_r426", CubeListBuilder.create().texOffs(120, 97).addBox(0.0F, -1.5F, -0.55F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0178F, 8.4905F, -0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r427 = Tailmiddlebase.addOrReplaceChild("cube_r427", CubeListBuilder.create().texOffs(120, 94).addBox(0.0F, -1.25F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0004F, 6.4906F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r428 = Tailmiddlebase.addOrReplaceChild("cube_r428", CubeListBuilder.create().texOffs(94, 120).addBox(0.0F, -1.2456F, 0.0043F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.865F, 1.9373F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r429 = Tailmiddlebase.addOrReplaceChild("cube_r429", CubeListBuilder.create().texOffs(53, 90).addBox(0.0F, -1.5206F, 0.0087F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.548F, -0.0144F, -0.0436F, 0.0F, 0.0F));

		PartDefinition tail = Tailmiddlebase.addOrReplaceChild("tail", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.6229F, 6.9076F, 0.1148F, -0.1293F, -0.0206F));

		PartDefinition cube_r430 = tail.addOrReplaceChild("cube_r430", CubeListBuilder.create().texOffs(51, 28).mirror().addBox(-1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.2449F, 1.07F, 0.0526F, 0.1046F, 0.0055F));

		PartDefinition cube_r431 = tail.addOrReplaceChild("cube_r431", CubeListBuilder.create().texOffs(51, 28).addBox(0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.2449F, 1.07F, 0.0526F, -0.1046F, -0.0055F));

		PartDefinition cube_r432 = tail.addOrReplaceChild("cube_r432", CubeListBuilder.create().texOffs(88, 120).addBox(0.0F, 4.7899F, 12.9101F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(100, 119).addBox(0.0F, 3.2899F, 10.9101F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.2899F, -9.8887F, 0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r433 = tail.addOrReplaceChild("cube_r433", CubeListBuilder.create().texOffs(0, 42).addBox(-0.5F, -0.5F, 6.1F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.1267F, -6.0203F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r434 = tail.addOrReplaceChild("cube_r434", CubeListBuilder.create().texOffs(16, 121).addBox(0.0F, -0.875F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.7389F, 5.5694F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r435 = tail.addOrReplaceChild("cube_r435", CubeListBuilder.create().texOffs(52, 108).addBox(0.0F, -0.7923F, -0.0216F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.7949F, 3.0829F, -0.0175F, 0.0F, 0.0F));

		PartDefinition Tailmiddleend = tail.addOrReplaceChild("Tailmiddleend", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.4F, 6.0F, 0.2439F, -0.1785F, 0.0361F));

		PartDefinition cube_r436 = Tailmiddleend.addOrReplaceChild("cube_r436", CubeListBuilder.create().texOffs(120, 53).addBox(0.0F, -0.9269F, 3.9745F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(99, 0).addBox(0.0F, -0.9269F, 1.9745F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(93, 13).addBox(0.0F, -0.8269F, -0.0255F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5456F, 0.9856F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r437 = Tailmiddleend.addOrReplaceChild("cube_r437", CubeListBuilder.create().texOffs(91, 120).addBox(0.0F, 6.2899F, 18.9101F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(49, 95).addBox(0.0F, 5.6899F, 16.9101F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(22, 121).addBox(0.0F, 5.2899F, 14.9101F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.6899F, -15.8887F, 0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r438 = Tailmiddleend.addOrReplaceChild("cube_r438", CubeListBuilder.create().texOffs(40, 10).addBox(-0.5F, -0.6F, -0.5F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0456F, 0.4856F, 0.0524F, 0.0F, 0.0F));

		PartDefinition Tailend = Tailmiddleend.addOrReplaceChild("Tailend", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.8877F, 5.908F, 0.1472F, -0.3483F, 0.0242F));

		PartDefinition cube_r439 = Tailend.addOrReplaceChild("cube_r439", CubeListBuilder.create().texOffs(120, 116).addBox(0.0F, 8.0899F, 24.9101F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(120, 113).addBox(0.0F, 7.3899F, 22.9101F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(120, 103).addBox(0.0F, 6.8899F, 20.9101F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5776F, -21.7967F, 0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r440 = Tailend.addOrReplaceChild("cube_r440", CubeListBuilder.create().texOffs(30, 43).addBox(-0.5F, -0.5F, -1.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.4474F, 1.027F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Tailend2 = Tailend.addOrReplaceChild("Tailend2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.2144F, 5.9262F, 0.2386F, -0.1309F, 0.003F));

		PartDefinition cube_r441 = Tailend2.addOrReplaceChild("cube_r441", CubeListBuilder.create().texOffs(19, 121).addBox(0.0F, 9.9899F, 30.9101F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(13, 121).addBox(0.0F, 9.2899F, 28.9101F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(10, 121).addBox(0.0F, 8.6899F, 26.9101F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.792F, -27.7229F, 0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r442 = Tailend2.addOrReplaceChild("cube_r442", CubeListBuilder.create().texOffs(42, 18).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.002F)), PartPose.offsetAndRotation(0.0F, 0.5F, 0.0F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Tailend3 = Tailend2.addOrReplaceChild("Tailend3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.3278F, 5.8848F, 0.1157F, -0.1742F, 0.0102F));

		PartDefinition cube_r443 = Tailend3.addOrReplaceChild("cube_r443", CubeListBuilder.create().texOffs(28, 121).addBox(0.0F, 11.7899F, 36.9101F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(25, 121).addBox(0.0F, 11.1899F, 34.9101F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(121, 23).addBox(0.0F, 10.5899F, 32.9101F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.4642F, -33.6077F, 0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r444 = Tailend3.addOrReplaceChild("cube_r444", CubeListBuilder.create().texOffs(42, 0).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Tailend4 = Tailend3.addOrReplaceChild("Tailend4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.2217F, 5.874F, 0.1245F, -0.1303F, 0.0122F));

		PartDefinition cube_r445 = Tailend4.addOrReplaceChild("cube_r445", CubeListBuilder.create().texOffs(15, 43).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Tailend5 = Tailend4.addOrReplaceChild("Tailend5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.1836F, 5.9018F, 0.2719F, -0.2175F, 0.0167F));

		PartDefinition cube_r446 = Tailend5.addOrReplaceChild("cube_r446", CubeListBuilder.create().texOffs(23, 0).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Rightthigh = Hips.addOrReplaceChild("Rightthigh", CubeListBuilder.create().texOffs(23, 91).addBox(0.0F, 0.4322F, -0.9506F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(2.3F, 0.0148F, -2.1133F, -0.4718F, 0.0F, 0.0F));

		PartDefinition cube_r447 = Rightthigh.addOrReplaceChild("cube_r447", CubeListBuilder.create().texOffs(72, 4).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2F, -0.1148F, -1.0668F, 0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r448 = Rightthigh.addOrReplaceChild("cube_r448", CubeListBuilder.create().texOffs(51, 40).addBox(-1.3F, -1.5F, -0.1F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.5F, 0.6637F, 0.2192F, 0.9599F, 0.0F, 0.0F));

		PartDefinition cube_r449 = Rightthigh.addOrReplaceChild("cube_r449", CubeListBuilder.create().texOffs(101, 90).addBox(-0.5F, 0.9325F, 0.2101F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.5F, 3.4725F, -0.7881F, 0.0218F, 0.0F, 0.0F));

		PartDefinition cube_r450 = Rightthigh.addOrReplaceChild("cube_r450", CubeListBuilder.create().texOffs(17, 24).addBox(-0.5F, -6.8134F, 3.442F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F))
				.texOffs(40, 112).addBox(-0.5F, -6.8134F, 4.342F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.5F, 3.4725F, -0.7881F, -2.2209F, 0.0F, 0.0F));

		PartDefinition cube_r451 = Rightthigh.addOrReplaceChild("cube_r451", CubeListBuilder.create().texOffs(13, 51).addBox(-0.5F, -0.8697F, 2.3026F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.009F))
				.texOffs(115, 79).addBox(-0.5F, -0.3697F, 3.9026F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(0.5F, 3.4725F, -0.7881F, -1.3919F, 0.0F, 0.0F));

		PartDefinition cube_r452 = Rightthigh.addOrReplaceChild("cube_r452", CubeListBuilder.create().texOffs(115, 82).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(0.5F, 11.2662F, 0.3786F, 2.4478F, 0.0F, 0.0F));

		PartDefinition cube_r453 = Rightthigh.addOrReplaceChild("cube_r453", CubeListBuilder.create().texOffs(82, 100).addBox(-0.5F, -3.0F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5F, 8.409F, -0.536F, -2.8318F, 0.0F, 0.0F));

		PartDefinition cube_r454 = Rightthigh.addOrReplaceChild("cube_r454", CubeListBuilder.create().texOffs(79, 4).addBox(-0.5F, -0.8155F, 0.9489F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.5F, 3.4725F, -0.7881F, -1.5053F, 0.0F, 0.0F));

		PartDefinition cube_r455 = Rightthigh.addOrReplaceChild("cube_r455", CubeListBuilder.create().texOffs(113, 92).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.5F, -0.0273F, 1.098F, 1.2392F, 0.0F, 0.0F));

		PartDefinition cube_r456 = Rightthigh.addOrReplaceChild("cube_r456", CubeListBuilder.create().texOffs(116, 88).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.5F, -0.8612F, 0.5461F, 0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r457 = Rightthigh.addOrReplaceChild("cube_r457", CubeListBuilder.create().texOffs(67, 106).addBox(-0.5F, -5.35F, -0.375F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(0.5F, 4.4322F, -0.4506F, -0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r458 = Rightthigh.addOrReplaceChild("cube_r458", CubeListBuilder.create().texOffs(11, 65).addBox(-0.5F, -2.5F, -0.5F, 1.0F, 9.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.5F, 2.9322F, 0.3244F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Rightshin = Rightthigh.addOrReplaceChild("Rightshin", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5F, 11.6309F, 1.8078F, 1.2081F, 0.0F, 0.0F));

		PartDefinition cube_r459 = Rightshin.addOrReplaceChild("cube_r459", CubeListBuilder.create().texOffs(100, 113).addBox(-0.5F, -0.9535F, -0.0966F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F))
				.texOffs(5, 116).addBox(-0.5F, -1.4535F, -0.0966F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.053F)), PartPose.offsetAndRotation(0.7F, 1.2317F, -0.1318F, -0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r460 = Rightshin.addOrReplaceChild("cube_r460", CubeListBuilder.create().texOffs(59, 22).addBox(-0.5F, -0.1F, -3.9F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.05F)), PartPose.offsetAndRotation(0.7F, 3.7872F, -1.0551F, 1.5184F, 0.0F, 0.0F));

		PartDefinition cube_r461 = Rightshin.addOrReplaceChild("cube_r461", CubeListBuilder.create().texOffs(42, 99).addBox(-0.5F, -3.0F, -0.1F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.048F)), PartPose.offsetAndRotation(0.7F, 1.0267F, 0.1407F, 3.002F, 0.0F, 0.0F));

		PartDefinition cube_r462 = Rightshin.addOrReplaceChild("cube_r462", CubeListBuilder.create().texOffs(106, 89).addBox(-0.5F, -1.9F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.053F)), PartPose.offsetAndRotation(0.7F, -0.0565F, -0.0503F, -2.9671F, 0.0F, 0.0F));

		PartDefinition cube_r463 = Rightshin.addOrReplaceChild("cube_r463", CubeListBuilder.create().texOffs(115, 95).addBox(-0.5F, -0.0535F, -0.0966F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F)), PartPose.offsetAndRotation(0.7F, 0.1593F, 0.7681F, -1.8326F, 0.0F, 0.0F));

		PartDefinition cube_r464 = Rightshin.addOrReplaceChild("cube_r464", CubeListBuilder.create().texOffs(70, 85).addBox(-0.5F, -4.9535F, -0.0966F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.043F)), PartPose.offsetAndRotation(0.7F, 5.1369F, -0.9975F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r465 = Rightshin.addOrReplaceChild("cube_r465", CubeListBuilder.create().texOffs(48, 75).addBox(-0.5F, -7.0535F, -0.6966F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.048F)), PartPose.offsetAndRotation(0.7F, 12.0627F, -1.0616F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r466 = Rightshin.addOrReplaceChild("cube_r466", CubeListBuilder.create().texOffs(104, 48).addBox(-0.5F, -2.2F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.5F, 2.7479F, -0.7232F, 0.8421F, 0.0F, 0.0F));

		PartDefinition cube_r467 = Rightshin.addOrReplaceChild("cube_r467", CubeListBuilder.create().texOffs(39, 89).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.015F)), PartPose.offsetAndRotation(-0.5F, 2.7479F, -0.7232F, 0.2749F, 0.0F, 0.0F));

		PartDefinition cube_r468 = Rightshin.addOrReplaceChild("cube_r468", CubeListBuilder.create().texOffs(10, 115).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.5F, 12.1113F, -1.9951F, 3.05F, 0.0F, 0.0F));

		PartDefinition cube_r469 = Rightshin.addOrReplaceChild("cube_r469", CubeListBuilder.create().texOffs(21, 73).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.5F, 9.406F, -0.3577F, -1.7933F, 0.0F, 0.0F));

		PartDefinition cube_r470 = Rightshin.addOrReplaceChild("cube_r470", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.5F, 3.3649F, -1.0687F, -1.6188F, 0.0F, 0.0F));

		PartDefinition cube_r471 = Rightshin.addOrReplaceChild("cube_r471", CubeListBuilder.create().texOffs(85, 37).addBox(-0.5F, -2.0F, -0.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.5F, -0.0456F, -0.2436F, 2.762F, 0.0F, 0.0F));

		PartDefinition cube_r472 = Rightshin.addOrReplaceChild("cube_r472", CubeListBuilder.create().texOffs(76, 96).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.5F, 0.1151F, 0.7434F, -1.7322F, 0.0F, 0.0F));

		PartDefinition cube_r473 = Rightshin.addOrReplaceChild("cube_r473", CubeListBuilder.create().texOffs(108, 85).addBox(-0.5F, -2.35F, -0.625F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.5F, 2.4423F, 0.0382F, -0.5541F, 0.0F, 0.0F));

		PartDefinition cube_r474 = Rightshin.addOrReplaceChild("cube_r474", CubeListBuilder.create().texOffs(110, 56).addBox(-0.5F, -1.95F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.5F, 2.4423F, 0.0382F, -0.336F, 0.0F, 0.0F));

		PartDefinition cube_r475 = Rightshin.addOrReplaceChild("cube_r475", CubeListBuilder.create().texOffs(53, 69).addBox(-0.5F, -8.0F, -1.0F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(-0.5F, 9.46F, 0.0793F, -0.1353F, 0.0F, 0.0F));

		PartDefinition cube_r476 = Rightshin.addOrReplaceChild("cube_r476", CubeListBuilder.create().texOffs(14, 98).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.5F, 9.3295F, -0.9121F, -0.0611F, 0.0F, 0.0F));

		PartDefinition Rightankle = Rightshin.addOrReplaceChild("Rightankle", CubeListBuilder.create().texOffs(78, 38).addBox(-1.0F, -0.3F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.01F, 13.6228F, -1.5494F, -0.8451F, 0.0F, 0.0F));

		PartDefinition cube_r477 = Rightankle.addOrReplaceChild("cube_r477", CubeListBuilder.create().texOffs(0, 106).addBox(-0.5F, -0.2555F, -0.7527F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.821F, 2.9696F, 0.9964F, 1.0878F, -0.0405F, 0.1518F));

		PartDefinition cube_r478 = Rightankle.addOrReplaceChild("cube_r478", CubeListBuilder.create().texOffs(109, 11).addBox(-0.5F, -1.7445F, -0.7527F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.821F, 2.9696F, 0.9964F, 0.4333F, -0.0405F, 0.1518F));

		PartDefinition Rightfoot = Rightankle.addOrReplaceChild("Rightfoot", CubeListBuilder.create().texOffs(46, 51).addBox(-0.9F, -0.4F, -2.7F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.5578F, 0.0903F, 0.3382F, 0.0F, 0.0F));

		PartDefinition Rightfoot2 = Rightfoot.addOrReplaceChild("Rightfoot2", CubeListBuilder.create().texOffs(17, 36).addBox(-0.9F, -0.8F, -5.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3916F, -2.7038F, -0.0195F, 0.0F, 0.0F));

		PartDefinition Rightfoot3 = Rightankle.addOrReplaceChild("Rightfoot3", CubeListBuilder.create().texOffs(96, 54).addBox(-0.9F, -0.1F, -1.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 4.1498F, -0.1472F, -0.3599F, 0.0F, 0.0F));

		PartDefinition Rightfoot4 = Rightfoot3.addOrReplaceChild("Rightfoot4", CubeListBuilder.create().texOffs(91, 32).addBox(-0.9F, -0.8F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 0.6619F, -1.317F, -0.8486F, 0.0F, 0.0F));

		PartDefinition Rightfoot5 = Rightfoot4.addOrReplaceChild("Rightfoot5", CubeListBuilder.create().texOffs(46, 67).addBox(0.1F, -0.2F, -3.0F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -0.3405F, -1.4082F, -0.6545F, 0.0F, 0.0F));

		PartDefinition Leftthigh = Hips.addOrReplaceChild("Leftthigh", CubeListBuilder.create().texOffs(91, 75).addBox(-1.0F, 0.4322F, -0.9506F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3F, 0.0148F, -2.1133F, 0.1391F, 0.0F, 0.0F));

		PartDefinition cube_r479 = Leftthigh.addOrReplaceChild("cube_r479", CubeListBuilder.create().texOffs(98, 62).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2F, -0.1148F, -1.0668F, 0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r480 = Leftthigh.addOrReplaceChild("cube_r480", CubeListBuilder.create().texOffs(61, 7).addBox(-0.7F, -1.5F, -0.1F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.5F, 0.6637F, 0.2192F, 0.9599F, 0.0F, 0.0F));

		PartDefinition cube_r481 = Leftthigh.addOrReplaceChild("cube_r481", CubeListBuilder.create().texOffs(34, 102).addBox(-0.5F, 0.9325F, 0.2101F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.5F, 3.4725F, -0.7881F, 0.0218F, 0.0F, 0.0F));

		PartDefinition cube_r482 = Leftthigh.addOrReplaceChild("cube_r482", CubeListBuilder.create().texOffs(102, 44).addBox(-0.5F, -6.8134F, 3.442F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F))
				.texOffs(56, 112).addBox(-0.5F, -6.8134F, 4.342F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-0.5F, 3.4725F, -0.7881F, -2.2209F, 0.0F, 0.0F));

		PartDefinition cube_r483 = Leftthigh.addOrReplaceChild("cube_r483", CubeListBuilder.create().texOffs(26, 51).addBox(-0.5F, -0.8697F, 2.3026F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.009F))
				.texOffs(115, 104).addBox(-0.5F, -0.3697F, 3.9026F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(-0.5F, 3.4725F, -0.7881F, -1.3919F, 0.0F, 0.0F));

		PartDefinition cube_r484 = Leftthigh.addOrReplaceChild("cube_r484", CubeListBuilder.create().texOffs(115, 113).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(-0.5F, 11.2662F, 0.3786F, 2.4478F, 0.0F, 0.0F));

		PartDefinition cube_r485 = Leftthigh.addOrReplaceChild("cube_r485", CubeListBuilder.create().texOffs(100, 98).addBox(-0.5F, -3.0F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.5F, 8.409F, -0.536F, -2.8318F, 0.0F, 0.0F));

		PartDefinition cube_r486 = Leftthigh.addOrReplaceChild("cube_r486", CubeListBuilder.create().texOffs(79, 23).addBox(-0.5F, -0.8155F, 0.9489F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.5F, 3.4725F, -0.7881F, -1.5053F, 0.0F, 0.0F));

		PartDefinition cube_r487 = Leftthigh.addOrReplaceChild("cube_r487", CubeListBuilder.create().texOffs(110, 113).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.5F, -0.0273F, 1.098F, 1.2392F, 0.0F, 0.0F));

		PartDefinition cube_r488 = Leftthigh.addOrReplaceChild("cube_r488", CubeListBuilder.create().texOffs(100, 116).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.5F, -0.8612F, 0.5461F, 0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r489 = Leftthigh.addOrReplaceChild("cube_r489", CubeListBuilder.create().texOffs(47, 107).addBox(-0.5F, -5.35F, -0.375F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(-0.5F, 4.4322F, -0.4506F, -0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r490 = Leftthigh.addOrReplaceChild("cube_r490", CubeListBuilder.create().texOffs(16, 65).addBox(-0.5F, -2.5F, -0.5F, 1.0F, 9.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.5F, 2.9322F, 0.3244F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Leftshin = Leftthigh.addOrReplaceChild("Leftshin", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, 11.6309F, 1.8078F, 1.339F, 0.0F, 0.0F));

		PartDefinition cube_r491 = Leftshin.addOrReplaceChild("cube_r491", CubeListBuilder.create().texOffs(105, 113).addBox(-0.5F, -0.9535F, -0.0966F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F))
				.texOffs(116, 23).addBox(-0.5F, -1.4535F, -0.0966F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.053F)), PartPose.offsetAndRotation(-0.7F, 1.2317F, -0.1318F, -0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r492 = Leftshin.addOrReplaceChild("cube_r492", CubeListBuilder.create().texOffs(59, 46).addBox(-0.5F, -0.1F, -3.9F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.05F)), PartPose.offsetAndRotation(-0.7F, 3.7872F, -1.0551F, 1.5184F, 0.0F, 0.0F));

		PartDefinition cube_r493 = Leftshin.addOrReplaceChild("cube_r493", CubeListBuilder.create().texOffs(99, 48).addBox(-0.5F, -3.0F, -0.1F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.048F)), PartPose.offsetAndRotation(-0.7F, 1.0267F, 0.1407F, 3.002F, 0.0F, 0.0F));

		PartDefinition cube_r494 = Leftshin.addOrReplaceChild("cube_r494", CubeListBuilder.create().texOffs(107, 41).addBox(-0.5F, -1.9F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.053F)), PartPose.offsetAndRotation(-0.7F, -0.0565F, -0.0503F, -2.9671F, 0.0F, 0.0F));

		PartDefinition cube_r495 = Leftshin.addOrReplaceChild("cube_r495", CubeListBuilder.create().texOffs(115, 101).addBox(-0.5F, -0.0535F, -0.0966F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.05F)), PartPose.offsetAndRotation(-0.7F, 0.1593F, 0.7681F, -1.8326F, 0.0F, 0.0F));

		PartDefinition cube_r496 = Leftshin.addOrReplaceChild("cube_r496", CubeListBuilder.create().texOffs(57, 87).addBox(-0.5F, -4.9535F, -0.0966F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.043F)), PartPose.offsetAndRotation(-0.7F, 5.1369F, -0.9975F, -0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r497 = Leftshin.addOrReplaceChild("cube_r497", CubeListBuilder.create().texOffs(63, 76).addBox(-0.5F, -7.0535F, -0.6966F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.048F)), PartPose.offsetAndRotation(-0.7F, 12.0627F, -1.0616F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r498 = Leftshin.addOrReplaceChild("cube_r498", CubeListBuilder.create().texOffs(62, 104).addBox(-0.5F, -2.2F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.5F, 2.7479F, -0.7232F, 0.8421F, 0.0F, 0.0F));

		PartDefinition cube_r499 = Leftshin.addOrReplaceChild("cube_r499", CubeListBuilder.create().texOffs(89, 70).addBox(-0.5F, -1.5F, -0.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.015F)), PartPose.offsetAndRotation(0.5F, 2.7479F, -0.7232F, 0.2749F, 0.0F, 0.0F));

		PartDefinition cube_r500 = Leftshin.addOrReplaceChild("cube_r500", CubeListBuilder.create().texOffs(25, 115).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.5F, 12.1113F, -1.9951F, 3.05F, 0.0F, 0.0F));

		PartDefinition cube_r501 = Leftshin.addOrReplaceChild("cube_r501", CubeListBuilder.create().texOffs(73, 33).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5F, 9.406F, -0.3577F, -1.7933F, 0.0F, 0.0F));

		PartDefinition cube_r502 = Leftshin.addOrReplaceChild("cube_r502", CubeListBuilder.create().texOffs(0, 12).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 10.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.5F, 3.3649F, -1.0687F, -1.6188F, 0.0F, 0.0F));

		PartDefinition cube_r503 = Leftshin.addOrReplaceChild("cube_r503", CubeListBuilder.create().texOffs(63, 85).addBox(-0.5F, -2.0F, -0.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.5F, -0.0456F, -0.2436F, 2.762F, 0.0F, 0.0F));

		PartDefinition cube_r504 = Leftshin.addOrReplaceChild("cube_r504", CubeListBuilder.create().texOffs(97, 17).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5F, 0.1151F, 0.7434F, -1.7322F, 0.0F, 0.0F));

		PartDefinition cube_r505 = Leftshin.addOrReplaceChild("cube_r505", CubeListBuilder.create().texOffs(5, 109).addBox(-0.5F, -2.35F, -0.625F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.5F, 2.4423F, 0.0382F, -0.5541F, 0.0F, 0.0F));

		PartDefinition cube_r506 = Leftshin.addOrReplaceChild("cube_r506", CubeListBuilder.create().texOffs(110, 60).addBox(-0.5F, -1.95F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.5F, 2.4423F, 0.0382F, -0.336F, 0.0F, 0.0F));

		PartDefinition cube_r507 = Leftshin.addOrReplaceChild("cube_r507", CubeListBuilder.create().texOffs(58, 69).addBox(-0.5F, -8.0F, -1.0F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(0.5F, 9.46F, 0.0793F, -0.1353F, 0.0F, 0.0F));

		PartDefinition cube_r508 = Leftshin.addOrReplaceChild("cube_r508", CubeListBuilder.create().texOffs(98, 30).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5F, 9.3295F, -0.9121F, -0.0611F, 0.0F, 0.0F));

		PartDefinition Leftankle = Leftshin.addOrReplaceChild("Leftankle", CubeListBuilder.create().texOffs(68, 78).addBox(-1.0F, -0.3F, -0.5F, 2.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.01F, 13.6228F, -1.5494F, -0.8451F, 0.0F, 0.0F));

		PartDefinition cube_r509 = Leftankle.addOrReplaceChild("cube_r509", CubeListBuilder.create().texOffs(31, 107).addBox(-0.5F, -0.2555F, -0.7527F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.821F, 2.9696F, 0.9964F, 1.0878F, 0.0405F, -0.1518F));

		PartDefinition cube_r510 = Leftankle.addOrReplaceChild("cube_r510", CubeListBuilder.create().texOffs(109, 15).addBox(-0.5F, -1.7445F, -0.7527F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.821F, 2.9696F, 0.9964F, 0.4333F, 0.0405F, -0.1518F));

		PartDefinition Leftfoot = Leftankle.addOrReplaceChild("Leftfoot", CubeListBuilder.create().texOffs(55, 10).addBox(-2.1F, -0.4F, -2.7F, 3.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.5578F, 0.0903F, 0.6873F, 0.0F, 0.0F));

		PartDefinition Leftfoot2 = Leftfoot.addOrReplaceChild("Leftfoot2", CubeListBuilder.create().texOffs(34, 36).addBox(-2.1F, -0.8F, -5.0F, 3.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.3916F, -2.7038F, -0.4559F, 0.0F, 0.0F));

		PartDefinition Leftfoot3 = Leftankle.addOrReplaceChild("Leftfoot3", CubeListBuilder.create().texOffs(96, 73).addBox(-0.1F, -0.1F, -1.7F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 4.1498F, -0.1472F, -0.3599F, 0.0F, 0.0F));

		PartDefinition Leftfoot4 = Leftfoot3.addOrReplaceChild("Leftfoot4", CubeListBuilder.create().texOffs(91, 81).addBox(-0.1F, -0.8F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 0.6619F, -1.317F, -0.8486F, 0.0F, 0.0F));

		PartDefinition Leftfoot5 = Leftfoot4.addOrReplaceChild("Leftfoot5", CubeListBuilder.create().texOffs(64, 68).addBox(-0.1F, -0.2F, -3.0F, 0.0F, 4.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.3405F, -1.4082F, -0.6545F, 0.0F, 0.0F));

		PartDefinition bone2 = Hips.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(2.198F, -2.9849F, -3.1935F, -0.2705F, 0.0F, 0.1745F));

		PartDefinition cube_r511 = bone2.addOrReplaceChild("cube_r511", CubeListBuilder.create().texOffs(64, 56).addBox(-0.5F, 0.5F, -1.4F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.014F)), PartPose.offsetAndRotation(-0.2304F, 1.373F, -2.8158F, 2.138F, -0.0349F, -0.4363F));

		PartDefinition cube_r512 = bone2.addOrReplaceChild("cube_r512", CubeListBuilder.create().texOffs(25, 108).addBox(-0.5F, -0.9F, -1.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.2304F, 1.373F, -2.8158F, 2.5744F, -0.0349F, -0.4363F));

		PartDefinition cube_r513 = bone2.addOrReplaceChild("cube_r513", CubeListBuilder.create().texOffs(100, 36).addBox(-0.5F, -1.2F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.8834F, -0.058F, -3.1845F, -2.2253F, -0.0349F, -0.4363F));

		PartDefinition cube_r514 = bone2.addOrReplaceChild("cube_r514", CubeListBuilder.create().texOffs(102, 0).addBox(-0.5F, -0.1F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.1696F, 2.2241F, -2.8954F, -2.7227F, -0.0349F, -0.4363F));

		PartDefinition cube_r515 = bone2.addOrReplaceChild("cube_r515", CubeListBuilder.create().texOffs(41, 84).addBox(-0.5F, -2.0F, -1.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-0.7804F, 0.3137F, -1.3603F, 0.0524F, -0.0349F, -0.4363F));

		PartDefinition cube_r516 = bone2.addOrReplaceChild("cube_r516", CubeListBuilder.create().texOffs(83, 96).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-1.5376F, -1.4555F, -3.12F, 0.3927F, -0.0349F, -0.4363F));

		PartDefinition cube_r517 = bone2.addOrReplaceChild("cube_r517", CubeListBuilder.create().texOffs(111, 23).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.8179F, 0.2189F, -1.534F, -0.7505F, -0.0349F, -0.4363F));

		PartDefinition cube_r518 = bone2.addOrReplaceChild("cube_r518", CubeListBuilder.create().texOffs(42, 104).addBox(-0.5F, -1.3F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.5478F, 4.5996F, 3.8812F, 2.7745F, 0.0237F, -0.0844F));

		PartDefinition cube_r519 = bone2.addOrReplaceChild("cube_r519", CubeListBuilder.create().texOffs(7, 100).addBox(-0.5F, -1.4F, -0.7F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.5478F, 4.5996F, 3.8812F, -2.8106F, 0.0237F, -0.0844F));

		PartDefinition cube_r520 = bone2.addOrReplaceChild("cube_r520", CubeListBuilder.create().texOffs(91, 61).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.4754F, 4.8385F, 6.0728F, -2.8542F, 0.0237F, -0.0844F));

		PartDefinition cube_r521 = bone2.addOrReplaceChild("cube_r521", CubeListBuilder.create().texOffs(0, 50).addBox(-0.5F, -0.5F, -3.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.4424F, 4.7576F, 7.7441F, 3.1235F, 0.0237F, -0.0844F));

		PartDefinition cube_r522 = bone2.addOrReplaceChild("cube_r522", CubeListBuilder.create().texOffs(118, 26).addBox(-0.5F, -0.5F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.4988F, 4.5808F, 5.8574F, -1.5977F, 0.0267F, -0.0836F));

		PartDefinition cube_r523 = bone2.addOrReplaceChild("cube_r523", CubeListBuilder.create().texOffs(75, 78).addBox(-0.5F, -0.7F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.5864F, 3.8719F, 4.8013F, 2.242F, 0.0267F, -0.0836F));

		PartDefinition cube_r524 = bone2.addOrReplaceChild("cube_r524", CubeListBuilder.create().texOffs(96, 77).addBox(-0.6741F, -0.9549F, 1.2277F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.5559F, 3.55F, 4.9461F, 2.2516F, -0.0344F, -0.0061F));

		PartDefinition cube_r525 = bone2.addOrReplaceChild("cube_r525", CubeListBuilder.create().texOffs(77, 11).addBox(-0.5F, 0.0F, -2.4F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.6593F, 0.8616F, 2.5185F, 0.0262F, -0.0349F, 0.0F));

		PartDefinition cube_r526 = bone2.addOrReplaceChild("cube_r526", CubeListBuilder.create().texOffs(64, 33).addBox(-0.5F, -2.1F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.6476F, 2.9468F, 2.1845F, 0.5498F, -0.0349F, 0.0F));

		PartDefinition cube_r527 = bone2.addOrReplaceChild("cube_r527", CubeListBuilder.create().texOffs(70, 23).addBox(-0.5F, -2.1F, -0.325F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.8887F, 3.2056F, 0.4971F, 0.1134F, -0.0349F, 0.0F));

		PartDefinition cube_r528 = bone2.addOrReplaceChild("cube_r528", CubeListBuilder.create().texOffs(103, 73).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.4921F, 3.5728F, 0.7312F, 0.7418F, -0.0024F, -0.0348F));

		PartDefinition cube_r529 = bone2.addOrReplaceChild("cube_r529", CubeListBuilder.create().texOffs(18, 78).addBox(-1.371F, 0.2496F, -10.5458F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(-0.0949F, 4.7564F, 0.4019F, 2.0114F, 0.0208F, -0.1382F));

		PartDefinition cube_r530 = bone2.addOrReplaceChild("cube_r530", CubeListBuilder.create().texOffs(0, 74).addBox(-1.371F, 3.8415F, -10.8255F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(-0.0949F, 4.7564F, 0.4019F, 1.6623F, 0.0208F, -0.1382F));

		PartDefinition cube_r531 = bone2.addOrReplaceChild("cube_r531", CubeListBuilder.create().texOffs(97, 13).addBox(-0.5F, -0.675F, -0.575F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.4402F, 14.2326F, 5.0053F, -2.3083F, 0.0208F, -0.1382F));

		PartDefinition cube_r532 = bone2.addOrReplaceChild("cube_r532", CubeListBuilder.create().texOffs(0, 97).addBox(-0.5F, -0.6F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.102F)), PartPose.offsetAndRotation(0.4402F, 14.2326F, 5.0053F, -1.5665F, 0.0208F, -0.1382F));

		PartDefinition cube_r533 = bone2.addOrReplaceChild("cube_r533", CubeListBuilder.create().texOffs(94, 90).addBox(-1.371F, -8.0136F, 6.3528F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.102F)), PartPose.offsetAndRotation(-0.0949F, 4.7564F, 0.4019F, -1.9156F, 0.0208F, -0.1382F));

		PartDefinition cube_r534 = bone2.addOrReplaceChild("cube_r534", CubeListBuilder.create().texOffs(61, 114).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(0.6452F, 15.73F, 4.8491F, 1.8805F, 0.0208F, -0.1382F));

		PartDefinition cube_r535 = bone2.addOrReplaceChild("cube_r535", CubeListBuilder.create().texOffs(114, 47).addBox(-0.5F, -0.1F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.094F)), PartPose.offsetAndRotation(0.6439F, 15.8254F, 4.1556F, -3.0064F, 0.0208F, -0.1382F));

		PartDefinition cube_r536 = bone2.addOrReplaceChild("cube_r536", CubeListBuilder.create().texOffs(95, 114).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F))
				.texOffs(90, 114).addBox(-0.5F, -0.9F, 0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.2408F, 12.3582F, 7.9223F, 1.3133F, 0.0208F, -0.1382F));

		PartDefinition cube_r537 = bone2.addOrReplaceChild("cube_r537", CubeListBuilder.create().texOffs(105, 37).addBox(-0.5F, -1.9F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.1801F, 12.0175F, 7.2882F, 2.055F, 0.0208F, -0.1382F));

		PartDefinition cube_r538 = bone2.addOrReplaceChild("cube_r538", CubeListBuilder.create().texOffs(115, 3).addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.0304F, 10.9125F, 7.4798F, 0.6151F, 0.0208F, -0.1382F));

		PartDefinition cube_r539 = bone2.addOrReplaceChild("cube_r539", CubeListBuilder.create().texOffs(92, 36).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.3389F, 13.1047F, 7.6519F, 2.7968F, 0.0208F, -0.1382F));

		PartDefinition cube_r540 = bone2.addOrReplaceChild("cube_r540", CubeListBuilder.create().texOffs(105, 33).addBox(-0.5F, -0.1F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(0.4264F, 13.7938F, 7.255F, -2.0901F, 0.0208F, -0.1382F));

		PartDefinition cube_r541 = bone2.addOrReplaceChild("cube_r541", CubeListBuilder.create().texOffs(7, 92).addBox(-0.5F, -0.9F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.086F)), PartPose.offsetAndRotation(0.5076F, 14.4461F, 6.799F, -0.6066F, 0.0208F, -0.1382F));

		PartDefinition cube_r542 = bone2.addOrReplaceChild("cube_r542", CubeListBuilder.create().texOffs(105, 5).addBox(-0.5F, -1.9F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(0.5818F, 15.0567F, 6.2875F, 0.8769F, 0.0208F, -0.1382F));

		PartDefinition cube_r543 = bone2.addOrReplaceChild("cube_r543", CubeListBuilder.create().texOffs(114, 44).addBox(-0.5F, -0.35F, -0.625F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.5465F, 14.9162F, 5.5411F, 2.1423F, 0.0208F, -0.1382F));

		PartDefinition cube_r544 = bone2.addOrReplaceChild("cube_r544", CubeListBuilder.create().texOffs(113, 51).addBox(-1.371F, 5.4181F, -7.3272F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)), PartPose.offsetAndRotation(-0.0949F, 4.7564F, 0.4019F, 1.4791F, 0.0208F, -0.1382F));

		PartDefinition cube_r545 = bone2.addOrReplaceChild("cube_r545", CubeListBuilder.create().texOffs(62, 99).addBox(-1.0517F, 6.347F, -1.0008F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(-0.0949F, 4.7564F, 0.4019F, 0.6316F, 0.047F, -0.0736F));

		PartDefinition cube_r546 = bone2.addOrReplaceChild("cube_r546", CubeListBuilder.create().texOffs(89, 90).addBox(-1.0517F, 4.266F, 0.1114F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.094F)), PartPose.offsetAndRotation(-0.0949F, 4.7564F, 0.4019F, 0.457F, 0.047F, -0.0736F));

		PartDefinition cube_r547 = bone2.addOrReplaceChild("cube_r547", CubeListBuilder.create().texOffs(90, 98).addBox(-0.966F, 1.6567F, -0.2069F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0949F, 4.7564F, 0.4019F, 0.5269F, 0.047F, -0.0736F));

		PartDefinition cube_r548 = bone2.addOrReplaceChild("cube_r548", CubeListBuilder.create().texOffs(101, 65).addBox(-0.5F, -0.1F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.4674F, 4.2163F, -0.1982F, -2.8798F, -0.0024F, -0.0348F));

		PartDefinition cube_r549 = bone2.addOrReplaceChild("cube_r549", CubeListBuilder.create().texOffs(103, 69).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.4465F, 4.8506F, 0.2889F, 2.2253F, -0.0024F, -0.0348F));

		PartDefinition cube_r550 = bone2.addOrReplaceChild("cube_r550", CubeListBuilder.create().texOffs(91, 55).addBox(-0.5F, -1.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(-0.4553F, 5.1011F, 1.5002F, 0.4191F, -0.0147F, -0.0316F));

		PartDefinition cube_r551 = bone2.addOrReplaceChild("cube_r551", CubeListBuilder.create().texOffs(95, 103).addBox(-0.8549F, -0.1391F, -0.2333F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0949F, 4.7564F, 0.4019F, 0.55F, -0.0147F, -0.0316F));

		PartDefinition cube_r552 = bone2.addOrReplaceChild("cube_r552", CubeListBuilder.create().texOffs(98, 85).addBox(-0.8549F, 1.4641F, 1.6937F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(-0.0949F, 4.7564F, 0.4019F, 0.1137F, -0.0147F, -0.0316F));

		PartDefinition cube_r553 = bone2.addOrReplaceChild("cube_r553", CubeListBuilder.create().texOffs(84, 60).addBox(-0.5F, -0.5F, -1.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5854F, 1.53F, 0.4009F, 0.5061F, -0.0349F, 0.0F));

		PartDefinition cube_r554 = bone2.addOrReplaceChild("cube_r554", CubeListBuilder.create().texOffs(79, 45).addBox(-0.9997F, -2.0655F, -1.9211F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.4018F, 0.0856F, 0.3707F, 0.0698F, -0.0349F, -0.4363F));

		PartDefinition cube_r555 = bone2.addOrReplaceChild("cube_r555", CubeListBuilder.create().texOffs(10, 112).addBox(-0.5F, -0.525F, -0.525F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-1.3805F, 0.5745F, 7.0229F, 2.2409F, -0.1079F, -0.425F));

		PartDefinition cube_r556 = bone2.addOrReplaceChild("cube_r556", CubeListBuilder.create().texOffs(111, 89).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-1.8456F, -0.6344F, 6.3339F, 0.8882F, -0.1079F, -0.425F));

		PartDefinition cube_r557 = bone2.addOrReplaceChild("cube_r557", CubeListBuilder.create().texOffs(104, 20).addBox(-0.4506F, 0.0913F, -0.5304F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.017F)), PartPose.offsetAndRotation(-1.2831F, 0.5496F, 5.6511F, 1.2373F, -0.1079F, -0.425F));

		PartDefinition cube_r558 = bone2.addOrReplaceChild("cube_r558", CubeListBuilder.create().texOffs(88, 4).addBox(-0.5F, -2.0F, -0.6F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2475F, 0.0858F, 4.0451F, 2.5899F, -0.1079F, -0.425F));

		PartDefinition cube_r559 = bone2.addOrReplaceChild("cube_r559", CubeListBuilder.create().texOffs(16, 89).addBox(-0.4507F, -2.28F, 0.0746F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-1.2831F, 0.5496F, 5.6511F, 2.0227F, -0.1079F, -0.425F));

		PartDefinition cube_r560 = bone2.addOrReplaceChild("cube_r560", CubeListBuilder.create().texOffs(104, 16).addBox(-0.4507F, -1.9396F, -0.5325F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.2831F, 0.5496F, 5.6511F, 1.4991F, -0.1079F, -0.425F));

		PartDefinition cube_r561 = bone2.addOrReplaceChild("cube_r561", CubeListBuilder.create().texOffs(0, 101).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(-1.887F, -1.7311F, 2.5082F, -3.1086F, -0.1079F, -0.425F));

		PartDefinition cube_r562 = bone2.addOrReplaceChild("cube_r562", CubeListBuilder.create().texOffs(86, 42).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(-1.9429F, -1.3395F, 4.4687F, -1.7385F, -0.1079F, -0.425F));

		PartDefinition cube_r563 = bone2.addOrReplaceChild("cube_r563", CubeListBuilder.create().texOffs(86, 11).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(-1.851F, -0.6443F, 6.3418F, -0.3422F, -0.1079F, -0.425F));

		PartDefinition cube_r564 = bone2.addOrReplaceChild("cube_r564", CubeListBuilder.create().texOffs(16, 83).addBox(-0.9997F, -0.0682F, -0.5642F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(-1.247F, -1.727F, 0.3707F, 0.1309F, -0.0349F, -0.4363F));

		PartDefinition bone3 = Hips.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.198F, -2.9849F, -3.1935F, -0.2705F, 0.0F, -0.1745F));

		PartDefinition cube_r565 = bone3.addOrReplaceChild("cube_r565", CubeListBuilder.create().texOffs(64, 56).mirror().addBox(-0.5F, 0.5F, -1.4F, 1.0F, 3.0F, 3.0F, new CubeDeformation(0.014F)).mirror(false), PartPose.offsetAndRotation(0.2304F, 1.373F, -2.8158F, 2.138F, 0.0349F, 0.4363F));

		PartDefinition cube_r566 = bone3.addOrReplaceChild("cube_r566", CubeListBuilder.create().texOffs(25, 108).mirror().addBox(-0.5F, -0.9F, -1.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(0.2304F, 1.373F, -2.8158F, 2.5744F, 0.0349F, 0.4363F));

		PartDefinition cube_r567 = bone3.addOrReplaceChild("cube_r567", CubeListBuilder.create().texOffs(100, 36).mirror().addBox(-0.5F, -1.2F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(0.8834F, -0.058F, -3.1845F, -2.2253F, 0.0349F, 0.4363F));

		PartDefinition cube_r568 = bone3.addOrReplaceChild("cube_r568", CubeListBuilder.create().texOffs(102, 0).mirror().addBox(-0.5F, -0.1F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-0.1696F, 2.2241F, -2.8954F, -2.7227F, 0.0349F, 0.4363F));

		PartDefinition cube_r569 = bone3.addOrReplaceChild("cube_r569", CubeListBuilder.create().texOffs(41, 84).mirror().addBox(-0.5F, -2.0F, -1.7F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(0.7804F, 0.3137F, -1.3603F, 0.0524F, 0.0349F, 0.4363F));

		PartDefinition cube_r570 = bone3.addOrReplaceChild("cube_r570", CubeListBuilder.create().texOffs(83, 96).mirror().addBox(-0.5F, 0.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(1.5376F, -1.4555F, -3.12F, 0.3927F, 0.0349F, 0.4363F));

		PartDefinition cube_r571 = bone3.addOrReplaceChild("cube_r571", CubeListBuilder.create().texOffs(111, 23).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.8179F, 0.2189F, -1.534F, -0.7505F, 0.0349F, 0.4363F));

		PartDefinition cube_r572 = bone3.addOrReplaceChild("cube_r572", CubeListBuilder.create().texOffs(42, 104).mirror().addBox(-0.5F, -1.3F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.5478F, 4.5996F, 3.8812F, 2.7745F, -0.0237F, 0.0844F));

		PartDefinition cube_r573 = bone3.addOrReplaceChild("cube_r573", CubeListBuilder.create().texOffs(7, 100).mirror().addBox(-0.5F, -1.4F, -0.7F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.5478F, 4.5996F, 3.8812F, -2.8106F, -0.0237F, 0.0844F));

		PartDefinition cube_r574 = bone3.addOrReplaceChild("cube_r574", CubeListBuilder.create().texOffs(91, 61).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.4754F, 4.8385F, 6.0728F, -2.8542F, -0.0237F, 0.0844F));

		PartDefinition cube_r575 = bone3.addOrReplaceChild("cube_r575", CubeListBuilder.create().texOffs(0, 50).mirror().addBox(-0.5F, -0.5F, -3.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.4424F, 4.7576F, 7.7441F, 3.1235F, -0.0237F, 0.0844F));

		PartDefinition cube_r576 = bone3.addOrReplaceChild("cube_r576", CubeListBuilder.create().texOffs(118, 26).mirror().addBox(-0.5F, -0.5F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.4988F, 4.5808F, 5.8574F, -1.5977F, -0.0267F, 0.0836F));

		PartDefinition cube_r577 = bone3.addOrReplaceChild("cube_r577", CubeListBuilder.create().texOffs(75, 78).mirror().addBox(-0.5F, -0.7F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.5864F, 3.8719F, 4.8013F, 2.242F, -0.0267F, 0.0836F));

		PartDefinition cube_r578 = bone3.addOrReplaceChild("cube_r578", CubeListBuilder.create().texOffs(96, 77).mirror().addBox(-0.3259F, -0.9549F, 1.2277F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.5559F, 3.55F, 4.9461F, 2.2516F, 0.0344F, 0.0061F));

		PartDefinition cube_r579 = bone3.addOrReplaceChild("cube_r579", CubeListBuilder.create().texOffs(77, 11).mirror().addBox(-0.5F, 0.0F, -2.4F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(0.6593F, 0.8616F, 2.5185F, 0.0262F, 0.0349F, 0.0F));

		PartDefinition cube_r580 = bone3.addOrReplaceChild("cube_r580", CubeListBuilder.create().texOffs(64, 33).mirror().addBox(-0.5F, -2.1F, -1.5F, 1.0F, 3.0F, 3.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.6476F, 2.9468F, 2.1845F, 0.5498F, 0.0349F, 0.0F));

		PartDefinition cube_r581 = bone3.addOrReplaceChild("cube_r581", CubeListBuilder.create().texOffs(70, 23).mirror().addBox(-0.5F, -2.1F, -0.325F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.008F)).mirror(false), PartPose.offsetAndRotation(0.8887F, 3.2056F, 0.4971F, 0.1134F, 0.0349F, 0.0F));

		PartDefinition cube_r582 = bone3.addOrReplaceChild("cube_r582", CubeListBuilder.create().texOffs(103, 73).mirror().addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.4921F, 3.5728F, 0.7312F, 0.7418F, 0.0024F, 0.0348F));

		PartDefinition cube_r583 = bone3.addOrReplaceChild("cube_r583", CubeListBuilder.create().texOffs(18, 78).mirror().addBox(0.371F, 0.2496F, -10.5458F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.0949F, 4.7564F, 0.4019F, 2.0114F, -0.0208F, 0.1382F));

		PartDefinition cube_r584 = bone3.addOrReplaceChild("cube_r584", CubeListBuilder.create().texOffs(0, 74).mirror().addBox(0.371F, 3.8415F, -10.8255F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0949F, 4.7564F, 0.4019F, 1.6623F, -0.0208F, 0.1382F));

		PartDefinition cube_r585 = bone3.addOrReplaceChild("cube_r585", CubeListBuilder.create().texOffs(97, 13).mirror().addBox(-0.5F, -0.675F, -0.575F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(-0.4402F, 14.2326F, 5.0053F, -2.3083F, -0.0208F, 0.1382F));

		PartDefinition cube_r586 = bone3.addOrReplaceChild("cube_r586", CubeListBuilder.create().texOffs(0, 97).mirror().addBox(-0.5F, -0.6F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.102F)).mirror(false), PartPose.offsetAndRotation(-0.4402F, 14.2326F, 5.0053F, -1.5665F, -0.0208F, 0.1382F));

		PartDefinition cube_r587 = bone3.addOrReplaceChild("cube_r587", CubeListBuilder.create().texOffs(94, 90).mirror().addBox(0.371F, -8.0136F, 6.3528F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.102F)).mirror(false), PartPose.offsetAndRotation(0.0949F, 4.7564F, 0.4019F, -1.9156F, -0.0208F, 0.1382F));

		PartDefinition cube_r588 = bone3.addOrReplaceChild("cube_r588", CubeListBuilder.create().texOffs(61, 114).mirror().addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(-0.6452F, 15.73F, 4.8491F, 1.8805F, -0.0208F, 0.1382F));

		PartDefinition cube_r589 = bone3.addOrReplaceChild("cube_r589", CubeListBuilder.create().texOffs(114, 47).mirror().addBox(-0.5F, -0.1F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.094F)).mirror(false), PartPose.offsetAndRotation(-0.6439F, 15.8254F, 4.1556F, -3.0064F, -0.0208F, 0.1382F));

		PartDefinition cube_r590 = bone3.addOrReplaceChild("cube_r590", CubeListBuilder.create().texOffs(95, 114).mirror().addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)).mirror(false)
				.texOffs(90, 114).mirror().addBox(-0.5F, -0.9F, 0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(-0.2408F, 12.3582F, 7.9223F, 1.3133F, -0.0208F, 0.1382F));

		PartDefinition cube_r591 = bone3.addOrReplaceChild("cube_r591", CubeListBuilder.create().texOffs(105, 37).mirror().addBox(-0.5F, -1.9F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(-0.1801F, 12.0175F, 7.2882F, 2.055F, -0.0208F, 0.1382F));

		PartDefinition cube_r592 = bone3.addOrReplaceChild("cube_r592", CubeListBuilder.create().texOffs(115, 3).mirror().addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(-0.0304F, 10.9125F, 7.4798F, 0.6151F, -0.0208F, 0.1382F));

		PartDefinition cube_r593 = bone3.addOrReplaceChild("cube_r593", CubeListBuilder.create().texOffs(92, 36).mirror().addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(-0.3389F, 13.1047F, 7.6519F, 2.7968F, -0.0208F, 0.1382F));

		PartDefinition cube_r594 = bone3.addOrReplaceChild("cube_r594", CubeListBuilder.create().texOffs(105, 33).mirror().addBox(-0.5F, -0.1F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(-0.4264F, 13.7938F, 7.255F, -2.0901F, -0.0208F, 0.1382F));

		PartDefinition cube_r595 = bone3.addOrReplaceChild("cube_r595", CubeListBuilder.create().texOffs(7, 92).mirror().addBox(-0.5F, -0.9F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.086F)).mirror(false), PartPose.offsetAndRotation(-0.5076F, 14.4461F, 6.799F, -0.6066F, -0.0208F, 0.1382F));

		PartDefinition cube_r596 = bone3.addOrReplaceChild("cube_r596", CubeListBuilder.create().texOffs(105, 5).mirror().addBox(-0.5F, -1.9F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(-0.5818F, 15.0567F, 6.2875F, 0.8769F, -0.0208F, 0.1382F));

		PartDefinition cube_r597 = bone3.addOrReplaceChild("cube_r597", CubeListBuilder.create().texOffs(114, 44).mirror().addBox(-0.5F, -0.35F, -0.625F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(-0.5465F, 14.9162F, 5.5411F, 2.1423F, -0.0208F, 0.1382F));

		PartDefinition cube_r598 = bone3.addOrReplaceChild("cube_r598", CubeListBuilder.create().texOffs(113, 51).mirror().addBox(0.371F, 5.4181F, -7.3272F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)).mirror(false), PartPose.offsetAndRotation(0.0949F, 4.7564F, 0.4019F, 1.4791F, -0.0208F, 0.1382F));

		PartDefinition cube_r599 = bone3.addOrReplaceChild("cube_r599", CubeListBuilder.create().texOffs(62, 99).mirror().addBox(0.0517F, 6.347F, -1.0008F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.0949F, 4.7564F, 0.4019F, 0.6316F, -0.047F, 0.0736F));

		PartDefinition cube_r600 = bone3.addOrReplaceChild("cube_r600", CubeListBuilder.create().texOffs(89, 90).mirror().addBox(0.0517F, 4.266F, 0.1114F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.094F)).mirror(false), PartPose.offsetAndRotation(0.0949F, 4.7564F, 0.4019F, 0.457F, -0.047F, 0.0736F));

		PartDefinition cube_r601 = bone3.addOrReplaceChild("cube_r601", CubeListBuilder.create().texOffs(90, 98).mirror().addBox(-0.034F, 1.6567F, -0.2069F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0949F, 4.7564F, 0.4019F, 0.5269F, -0.047F, 0.0736F));

		PartDefinition cube_r602 = bone3.addOrReplaceChild("cube_r602", CubeListBuilder.create().texOffs(101, 65).mirror().addBox(-0.5F, -0.1F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.4674F, 4.2163F, -0.1982F, -2.8798F, 0.0024F, 0.0348F));

		PartDefinition cube_r603 = bone3.addOrReplaceChild("cube_r603", CubeListBuilder.create().texOffs(103, 69).mirror().addBox(-0.5F, -0.1F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.4465F, 4.8506F, 0.2889F, 2.2253F, 0.0024F, 0.0348F));

		PartDefinition cube_r604 = bone3.addOrReplaceChild("cube_r604", CubeListBuilder.create().texOffs(91, 55).mirror().addBox(-0.5F, -1.0F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(0.4553F, 5.1011F, 1.5002F, 0.4191F, 0.0147F, 0.0316F));

		PartDefinition cube_r605 = bone3.addOrReplaceChild("cube_r605", CubeListBuilder.create().texOffs(95, 103).mirror().addBox(-0.1451F, -0.1391F, -0.2333F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0949F, 4.7564F, 0.4019F, 0.55F, 0.0147F, 0.0316F));

		PartDefinition cube_r606 = bone3.addOrReplaceChild("cube_r606", CubeListBuilder.create().texOffs(98, 85).mirror().addBox(-0.1451F, 1.4641F, 1.6937F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(0.0949F, 4.7564F, 0.4019F, 0.1137F, 0.0147F, 0.0316F));

		PartDefinition cube_r607 = bone3.addOrReplaceChild("cube_r607", CubeListBuilder.create().texOffs(84, 60).mirror().addBox(-0.5F, -0.5F, -1.4F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5854F, 1.53F, 0.4009F, 0.5061F, 0.0349F, 0.0F));

		PartDefinition cube_r608 = bone3.addOrReplaceChild("cube_r608", CubeListBuilder.create().texOffs(79, 45).mirror().addBox(-0.0003F, -2.0655F, -1.9211F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.4018F, 0.0856F, 0.3707F, 0.0698F, 0.0349F, 0.4363F));

		PartDefinition cube_r609 = bone3.addOrReplaceChild("cube_r609", CubeListBuilder.create().texOffs(10, 112).mirror().addBox(-0.5F, -0.525F, -0.525F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(1.3805F, 0.5745F, 7.0229F, 2.2409F, 0.1079F, 0.425F));

		PartDefinition cube_r610 = bone3.addOrReplaceChild("cube_r610", CubeListBuilder.create().texOffs(111, 89).mirror().addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(1.8456F, -0.6344F, 6.3339F, 0.8882F, 0.1079F, 0.425F));

		PartDefinition cube_r611 = bone3.addOrReplaceChild("cube_r611", CubeListBuilder.create().texOffs(104, 20).mirror().addBox(-0.5494F, 0.0913F, -0.5304F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.017F)).mirror(false), PartPose.offsetAndRotation(1.2831F, 0.5496F, 5.6511F, 1.2373F, 0.1079F, 0.425F));

		PartDefinition cube_r612 = bone3.addOrReplaceChild("cube_r612", CubeListBuilder.create().texOffs(88, 4).mirror().addBox(-0.5F, -2.0F, -0.6F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.2475F, 0.0858F, 4.0451F, 2.5899F, 0.1079F, 0.425F));

		PartDefinition cube_r613 = bone3.addOrReplaceChild("cube_r613", CubeListBuilder.create().texOffs(16, 89).mirror().addBox(-0.5493F, -2.28F, 0.0746F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(1.2831F, 0.5496F, 5.6511F, 2.0227F, 0.1079F, 0.425F));

		PartDefinition cube_r614 = bone3.addOrReplaceChild("cube_r614", CubeListBuilder.create().texOffs(104, 16).mirror().addBox(-0.5493F, -1.9396F, -0.5325F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.2831F, 0.5496F, 5.6511F, 1.4991F, 0.1079F, 0.425F));

		PartDefinition cube_r615 = bone3.addOrReplaceChild("cube_r615", CubeListBuilder.create().texOffs(0, 101).mirror().addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.013F)).mirror(false), PartPose.offsetAndRotation(1.887F, -1.7311F, 2.5082F, -3.1086F, 0.1079F, 0.425F));

		PartDefinition cube_r616 = bone3.addOrReplaceChild("cube_r616", CubeListBuilder.create().texOffs(86, 42).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.01F)).mirror(false), PartPose.offsetAndRotation(1.9429F, -1.3395F, 4.4687F, -1.7385F, 0.1079F, 0.425F));

		PartDefinition cube_r617 = bone3.addOrReplaceChild("cube_r617", CubeListBuilder.create().texOffs(86, 11).mirror().addBox(-0.5F, 0.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.013F)).mirror(false), PartPose.offsetAndRotation(1.851F, -0.6443F, 6.3418F, -0.3422F, 0.1079F, 0.425F));

		PartDefinition cube_r618 = bone3.addOrReplaceChild("cube_r618", CubeListBuilder.create().texOffs(16, 83).mirror().addBox(-0.0003F, -0.0682F, -0.5642F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(1.247F, -1.727F, 0.3707F, 0.1309F, 0.0349F, 0.4363F));

		return LayerDefinition.create(meshdefinition, 128, 128);
	}

	@Override
	public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer, int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
		fossil.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
	}

	@Override
	public void setupAnim(float p_170950_, float p_170951_, float p_170952_) {		
		this.fossil.yRot = p_170951_ * ((float)Math.PI / 180F);
	}

}
