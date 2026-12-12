package fossils.fossils.client.blockentity.model.enhydra;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class EnhydraFossilModel extends SkullModelBase {
	private final ModelPart fossil;
	private final ModelPart chest;
	private final ModelPart body6;
	private final ModelPart body;
	private final ModelPart body2;
	private final ModelPart body3;
	private final ModelPart body4;
	private final ModelPart body5;
	private final ModelPart body7;
	private final ModelPart hips;
	private final ModelPart bone4;
	private final ModelPart bone2;
	private final ModelPart leftarm4;
	private final ModelPart leftarm5;
	private final ModelPart leftArm6;
	private final ModelPart rightarm4;
	private final ModelPart rightarm5;
	private final ModelPart rightArm6;
	private final ModelPart tail;
	private final ModelPart tail2;
	private final ModelPart tail3;
	private final ModelPart tail4;
	private final ModelPart tail5;
	private final ModelPart tail6;
	private final ModelPart tail7;
	private final ModelPart leftarm;
	private final ModelPart leftarm2;
	private final ModelPart leftArm3;
	private final ModelPart rightarm;
	private final ModelPart rightarm2;
	private final ModelPart rightArm3;
	private final ModelPart bone3;
	private final ModelPart bone5;
	private final ModelPart neck2;
	private final ModelPart neck;
	private final ModelPart neck3;
	private final ModelPart neck4;
	private final ModelPart head;
	private final ModelPart leftFace;
	private final ModelPart rightFace;
	private final ModelPart jaw;
	private final ModelPart bone;

	public EnhydraFossilModel(ModelPart root) {
		this.fossil = root.getChild("fossil");
		this.chest = this.fossil.getChild("chest");
		this.body6 = this.chest.getChild("body6");
		this.body = this.body6.getChild("body");
		this.body2 = this.body.getChild("body2");
		this.body3 = this.body2.getChild("body3");
		this.body4 = this.body3.getChild("body4");
		this.body5 = this.body4.getChild("body5");
		this.body7 = this.body5.getChild("body7");
		this.hips = this.body7.getChild("hips");
		this.bone4 = this.hips.getChild("bone4");
		this.bone2 = this.hips.getChild("bone2");
		this.leftarm4 = this.hips.getChild("leftarm4");
		this.leftarm5 = this.leftarm4.getChild("leftarm5");
		this.leftArm6 = this.leftarm5.getChild("leftArm6");
		this.rightarm4 = this.hips.getChild("rightarm4");
		this.rightarm5 = this.rightarm4.getChild("rightarm5");
		this.rightArm6 = this.rightarm5.getChild("rightArm6");
		this.tail = this.hips.getChild("tail");
		this.tail2 = this.tail.getChild("tail2");
		this.tail3 = this.tail2.getChild("tail3");
		this.tail4 = this.tail3.getChild("tail4");
		this.tail5 = this.tail4.getChild("tail5");
		this.tail6 = this.tail5.getChild("tail6");
		this.tail7 = this.tail6.getChild("tail7");
		this.leftarm = this.chest.getChild("leftarm");
		this.leftarm2 = this.leftarm.getChild("leftarm2");
		this.leftArm3 = this.leftarm2.getChild("leftArm3");
		this.rightarm = this.chest.getChild("rightarm");
		this.rightarm2 = this.rightarm.getChild("rightarm2");
		this.rightArm3 = this.rightarm2.getChild("rightArm3");
		this.bone3 = this.chest.getChild("bone3");
		this.bone5 = this.chest.getChild("bone5");
		this.neck2 = this.chest.getChild("neck2");
		this.neck = this.neck2.getChild("neck");
		this.neck3 = this.neck.getChild("neck3");
		this.neck4 = this.neck3.getChild("neck4");
		this.head = this.neck4.getChild("head");
		this.leftFace = this.head.getChild("leftFace");
		this.rightFace = this.head.getChild("rightFace");
		this.jaw = this.head.getChild("jaw");
		this.bone = this.neck2.getChild("bone");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition fossil = partdefinition.addOrReplaceChild("fossil", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition chest = fossil.addOrReplaceChild("chest", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -10.2563F, 15.0422F, -2.8973F, -0.0018F, 0.0009F));

		PartDefinition cube_r1 = chest.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(22, 65).addBox(0.0F, -2.8912F, 0.0459F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2146F, -2.0706F, 0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r2 = chest.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(19, 65).addBox(0.0F, -2.9274F, -1.0655F, 0.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.2847F, -2.8863F, 0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r3 = chest.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(55, 24).mirror().addBox(-2.2F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5332F, 3.8577F, -0.4811F, 0.0872F, 0.1056F, 0.0863F));

		PartDefinition cube_r4 = chest.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(49, 48).mirror().addBox(-5.6883F, -3.103F, -0.5891F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5F, 0.199F, -1.4728F, -0.0074F, 0.7639F, -1.3947F));

		PartDefinition cube_r5 = chest.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(5, 68).mirror().addBox(-3.8796F, -1.3432F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5F, 0.199F, -1.4728F, 0.4414F, 0.6457F, -0.7183F));

		PartDefinition cube_r6 = chest.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(18, 90).mirror().addBox(-2.3166F, -0.496F, -0.5891F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5F, 0.199F, -1.4728F, 0.6502F, 0.4341F, -0.3183F));

		PartDefinition cube_r7 = chest.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(90, 27).mirror().addBox(-1.4001F, -0.1383F, -0.5891F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.5F, 0.199F, -1.4728F, 0.7247F, 0.2673F, -0.1031F));

		PartDefinition cube_r8 = chest.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(90, 29).mirror().addBox(-2.3166F, -0.496F, -0.5891F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.0F, 0.8991F, -3.5728F, 0.724F, 0.4549F, -0.2866F));

		PartDefinition cube_r9 = chest.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(32, 66).mirror().addBox(-3.8796F, -1.3432F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.0F, 0.8991F, -3.5728F, 0.5096F, 0.6905F, -0.676F));

		PartDefinition cube_r10 = chest.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(39, 66).mirror().addBox(-4.6883F, -3.103F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.0F, 0.8991F, -3.5728F, 0.0107F, 0.8325F, -1.3817F));

		PartDefinition cube_r11 = chest.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(55, 24).addBox(-0.8F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5332F, 3.8577F, -0.4811F, 0.0872F, -0.1056F, -0.0863F));

		PartDefinition cube_r12 = chest.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(22, 21).addBox(-0.5F, -0.2558F, -3.3333F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 3.83F, 1.3607F, -0.1396F, 0.0F, 0.0F));

		PartDefinition cube_r13 = chest.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(49, 32).addBox(-0.5F, -0.475F, -0.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 3.6353F, -3.4669F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r14 = chest.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(39, 66).addBox(2.6883F, -3.103F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.8991F, -3.5728F, 0.0107F, -0.8325F, 1.3817F));

		PartDefinition cube_r15 = chest.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(32, 66).addBox(1.8797F, -1.3432F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.8991F, -3.5728F, 0.5096F, -0.6905F, 0.676F));

		PartDefinition cube_r16 = chest.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(90, 29).addBox(1.3166F, -0.496F, -0.5891F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0F, 0.8991F, -3.5728F, 0.724F, -0.4549F, 0.2866F));

		PartDefinition cube_r17 = chest.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(49, 48).addBox(2.6883F, -3.103F, -0.5891F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.199F, -1.4728F, -0.0074F, -0.7639F, 1.3947F));

		PartDefinition cube_r18 = chest.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(5, 68).addBox(1.8797F, -1.3432F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.199F, -1.4728F, 0.4414F, -0.6457F, 0.7183F));

		PartDefinition cube_r19 = chest.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(18, 90).addBox(1.3166F, -0.496F, -0.5891F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.199F, -1.4728F, 0.6502F, -0.4341F, 0.3183F));

		PartDefinition cube_r20 = chest.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(90, 27).addBox(0.4001F, -0.1383F, -0.5891F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 0.199F, -1.4728F, 0.7247F, -0.2673F, 0.1031F));

		PartDefinition cube_r21 = chest.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(26, 0).addBox(-0.5F, -0.2553F, -0.0229F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.8854F, -3.7706F, 0.3578F, 0.0F, 0.0F));

		PartDefinition body6 = chest.addOrReplaceChild("body6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.5925F, -0.156F, 0.2531F, 0.0F, 0.0F));

		PartDefinition cube_r22 = body6.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(41, 5).mirror().addBox(-2.8F, 0.0F, -0.6F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5787F, 4.9605F, 0.3019F, -0.5402F, 0.3044F, -0.0435F));

		PartDefinition cube_r23 = body6.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(33, 28).mirror().addBox(-7.6883F, -3.103F, -0.5891F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 0.1915F, 2.3832F, -0.073F, 0.419F, -1.4319F));

		PartDefinition cube_r24 = body6.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(68, 5).mirror().addBox(-3.8797F, -1.3432F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 0.1915F, 2.3832F, 0.1586F, 0.3959F, -0.8609F));

		PartDefinition cube_r25 = body6.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(88, 77).mirror().addBox(-2.3166F, -0.496F, -0.5891F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 0.1915F, 2.3832F, 0.303F, 0.3027F, -0.4447F));

		PartDefinition cube_r26 = body6.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(5, 66).mirror().addBox(-1.4001F, -0.1383F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4F, 0.1915F, 2.3832F, 0.3689F, 0.2159F, -0.1891F));

		PartDefinition cube_r27 = body6.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(89, 59).mirror().addBox(-1.4001F, -0.1383F, -0.5891F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.3F, 0.2915F, 0.3832F, 0.4129F, 0.2239F, -0.1795F));

		PartDefinition cube_r28 = body6.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(90, 0).mirror().addBox(-2.3166F, -0.496F, -0.5891F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.3F, 0.2915F, 0.3832F, 0.3445F, 0.3212F, -0.432F));

		PartDefinition cube_r29 = body6.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(68, 3).mirror().addBox(-3.8796F, -1.3432F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.3F, 0.2915F, 0.3832F, 0.1898F, 0.4288F, -0.8483F));

		PartDefinition cube_r30 = body6.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(39, 18).mirror().addBox(-6.6883F, -3.103F, -0.5891F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.3F, 0.2915F, 0.3832F, -0.0663F, 0.4622F, -1.429F));

		PartDefinition cube_r31 = body6.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(44, 9).mirror().addBox(-3.6F, 0.0F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.362F, 5.8777F, 1.8645F, -0.492F, 0.4211F, 0.1004F));

		PartDefinition cube_r32 = body6.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(22, 33).mirror().addBox(-4.2F, 0.0F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5882F, 6.757F, 3.7607F, -0.5039F, 0.4671F, 0.0727F));

		PartDefinition cube_r33 = body6.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(39, 18).addBox(2.6883F, -3.103F, -0.5891F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3F, 0.2915F, 0.3832F, -0.0663F, -0.4622F, 1.429F));

		PartDefinition cube_r34 = body6.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(68, 3).addBox(1.8797F, -1.3432F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3F, 0.2915F, 0.3832F, 0.1898F, -0.4288F, 0.8483F));

		PartDefinition cube_r35 = body6.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(90, 0).addBox(1.3166F, -0.496F, -0.5891F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3F, 0.2915F, 0.3832F, 0.3445F, -0.3212F, 0.432F));

		PartDefinition cube_r36 = body6.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(89, 59).addBox(0.4001F, -0.1383F, -0.5891F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3F, 0.2915F, 0.3832F, 0.4129F, -0.2239F, 0.1795F));

		PartDefinition cube_r37 = body6.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(33, 28).addBox(2.6883F, -3.103F, -0.5891F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4F, 0.1915F, 2.3832F, -0.073F, -0.419F, 1.4319F));

		PartDefinition cube_r38 = body6.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(68, 5).addBox(1.8797F, -1.3432F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4F, 0.1915F, 2.3832F, 0.1586F, -0.3959F, 0.8609F));

		PartDefinition cube_r39 = body6.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(88, 77).addBox(1.3166F, -0.496F, -0.5891F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4F, 0.1915F, 2.3832F, 0.303F, -0.3027F, 0.4447F));

		PartDefinition cube_r40 = body6.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(5, 66).addBox(-0.5999F, -0.1383F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4F, 0.1915F, 2.3832F, 0.3689F, -0.2159F, 0.1891F));

		PartDefinition cube_r41 = body6.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(11, 33).addBox(-0.5F, -0.4F, -1.1F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.218F, 1.0353F, 0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r42 = body6.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(20, 77).addBox(0.0F, -2.8128F, -0.0015F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1309F, -0.0602F, -0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r43 = body6.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(78, 86).addBox(0.0F, -2.386F, -0.1002F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1309F, 2.0398F, -0.2531F, 0.0F, 0.0F));

		PartDefinition cube_r44 = body6.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(22, 33).addBox(-0.8F, 0.0F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5882F, 6.757F, 3.7607F, -0.5039F, -0.4671F, -0.0727F));

		PartDefinition cube_r45 = body6.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(44, 9).addBox(-0.4F, 0.0F, -0.5F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.362F, 5.8777F, 1.8645F, -0.492F, -0.4211F, -0.1004F));

		PartDefinition cube_r46 = body6.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(0, 29).addBox(-1.0F, -0.9285F, 0.0306F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.5F, 5.5091F, 0.407F, -0.4625F, 0.0F, 0.0F));

		PartDefinition cube_r47 = body6.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(41, 5).addBox(-1.2F, 0.0F, -0.6F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5787F, 4.9605F, 0.3019F, -0.5402F, -0.3044F, 0.0435F));

		PartDefinition body = body6.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.2241F, 3.9347F, -0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r48 = body.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(50, 85).addBox(0.0F, -2.7614F, 0.0209F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5176F, 1.7437F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r49 = body.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(77, 45).addBox(0.0F, -2.2519F, -0.1409F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4326F, -0.0516F, -0.096F, 0.0F, 0.0F));

		PartDefinition cube_r50 = body.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(64, 60).mirror().addBox(-1.4001F, -0.1383F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, -0.3326F, 2.4484F, 0.5101F, 0.24F, -0.1571F));

		PartDefinition cube_r51 = body.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(88, 73).mirror().addBox(-2.3166F, -0.496F, -0.5891F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, -0.3326F, 2.4484F, 0.4376F, 0.3601F, -0.4009F));

		PartDefinition cube_r52 = body.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(69, 0).mirror().addBox(-3.8797F, -1.3432F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, -0.3326F, 2.4484F, 0.2621F, 0.4998F, -0.8159F));

		PartDefinition cube_r53 = body.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(24, 18).mirror().addBox(-8.6883F, -3.1031F, -0.5891F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.9F, -0.3326F, 2.4484F, -0.0503F, 0.5572F, -1.4212F));

		PartDefinition cube_r54 = body.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(65, 49).mirror().addBox(-1.4001F, -0.1383F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6F, -0.1326F, 0.3484F, 0.5635F, 0.2478F, -0.1442F));

		PartDefinition cube_r55 = body.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(89, 41).mirror().addBox(-2.3166F, -0.496F, -0.5891F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6F, -0.1326F, 0.3484F, 0.4895F, 0.38F, -0.3821F));

		PartDefinition cube_r56 = body.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(35, 68).mirror().addBox(-3.8797F, -1.3432F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6F, -0.1326F, 0.3484F, 0.3039F, 0.5376F, -0.7952F));

		PartDefinition cube_r57 = body.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(33, 30).mirror().addBox(-7.6883F, -3.103F, -0.5891F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6F, -0.1326F, 0.3484F, -0.0408F, 0.6089F, -1.4159F));

		PartDefinition cube_r58 = body.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(33, 26).mirror().addBox(-4.6F, 0.0F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5236F, 6.9274F, 3.12F, -0.4432F, 0.3512F, 0.2438F));

		PartDefinition cube_r59 = body.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(51, 36).mirror().addBox(2.8191F, 1.0261F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-4.7577F, 6.3171F, 7.1094F, -0.3632F, 0.6689F, -0.0859F));

		PartDefinition cube_r60 = body.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(46, 3).mirror().addBox(0.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-4.7577F, 6.3171F, 7.1094F, -0.0678F, 0.7452F, 0.3641F));

		PartDefinition cube_r61 = body.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(46, 3).addBox(-3.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.7577F, 6.3171F, 7.1094F, -0.0678F, -0.7452F, -0.3641F));

		PartDefinition cube_r62 = body.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(51, 36).addBox(-5.8191F, 1.0261F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.7577F, 6.3171F, 7.1094F, -0.3632F, -0.6689F, 0.0859F));

		PartDefinition cube_r63 = body.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(33, 26).addBox(-0.4F, 0.0F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5236F, 6.9274F, 3.12F, -0.4432F, -0.3512F, -0.2438F));

		PartDefinition cube_r64 = body.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(42, 48).addBox(-1.4311F, -0.189F, 0.3269F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.9311F, 6.0439F, 1.522F, -0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r65 = body.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(33, 30).addBox(2.6883F, -3.103F, -0.5891F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, -0.1326F, 0.3484F, -0.0408F, -0.6089F, 1.4159F));

		PartDefinition cube_r66 = body.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(35, 68).addBox(1.8796F, -1.3432F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, -0.1326F, 0.3484F, 0.3039F, -0.5376F, 0.7952F));

		PartDefinition cube_r67 = body.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(89, 41).addBox(1.3166F, -0.496F, -0.5891F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, -0.1326F, 0.3484F, 0.4895F, -0.38F, 0.3821F));

		PartDefinition cube_r68 = body.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(65, 49).addBox(-0.5999F, -0.1383F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, -0.1326F, 0.3484F, 0.5635F, -0.2478F, 0.1442F));

		PartDefinition cube_r69 = body.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(64, 60).addBox(-0.5999F, -0.1383F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9F, -0.3326F, 2.4484F, 0.5101F, -0.24F, 0.1571F));

		PartDefinition cube_r70 = body.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(88, 73).addBox(1.3166F, -0.496F, -0.5891F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9F, -0.3326F, 2.4484F, 0.4376F, -0.3601F, 0.4009F));

		PartDefinition cube_r71 = body.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(69, 0).addBox(1.8797F, -1.3432F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9F, -0.3326F, 2.4484F, 0.2621F, -0.4998F, 0.8159F));

		PartDefinition cube_r72 = body.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(24, 18).addBox(2.6883F, -3.1031F, -0.5891F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.9F, -0.3326F, 2.4484F, -0.0503F, -0.5572F, 1.4212F));

		PartDefinition cube_r73 = body.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(11, 21).addBox(-0.5F, -1.0F, -9.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, -0.4433F, 8.9202F, 0.1047F, 0.0F, 0.0F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.9333F, 3.6148F, 0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r74 = body2.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(89, 87).addBox(0.0F, -1.9804F, -0.0509F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4296F, 2.1044F, -0.3142F, 0.0F, 0.0F));

		PartDefinition cube_r75 = body2.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(55, 76).addBox(0.0F, -2.2F, -0.5F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0296F, 0.6044F, -0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r76 = body2.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(26, 6).mirror().addBox(-8.6883F, -3.103F, -0.5891F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.2F, 0.7008F, 0.6336F, -0.0808F, 0.3671F, -1.4348F));

		PartDefinition cube_r77 = body2.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(69, 7).mirror().addBox(-3.8796F, -1.3432F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.2F, 0.7008F, 0.6336F, 0.1222F, 0.356F, -0.8742F));

		PartDefinition cube_r78 = body2.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(71, 88).mirror().addBox(-2.3166F, -0.496F, -0.5891F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.2F, 0.7008F, 0.6336F, 0.2538F, 0.2798F, -0.4589F));

		PartDefinition cube_r79 = body2.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(52, 5).mirror().addBox(-1.4001F, -0.1383F, -0.5891F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.2F, 0.7008F, 0.6336F, 0.3164F, 0.2058F, -0.2001F));

		PartDefinition cube_r80 = body2.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(24, 14).mirror().addBox(-8.6883F, -3.1031F, -0.5891F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 1.1008F, 2.5336F, -0.0783F, 0.3844F, -1.4339F));

		PartDefinition cube_r81 = body2.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(25, 65).mirror().addBox(-3.8796F, -1.3432F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 1.1008F, 2.5336F, 0.1342F, 0.3693F, -0.87F));

		PartDefinition cube_r82 = body2.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(88, 75).mirror().addBox(-2.3166F, -0.496F, -0.5891F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 1.1008F, 2.5336F, 0.2701F, 0.2875F, -0.4543F));

		PartDefinition cube_r83 = body2.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(65, 47).mirror().addBox(-1.4001F, -0.1383F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.0F, 1.1008F, 2.5336F, 0.3339F, 0.2092F, -0.1965F));

		PartDefinition cube_r84 = body2.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(48, 42).mirror().addBox(0.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-5.1577F, 8.2505F, 4.0946F, -0.2259F, 1.0127F, 0.2212F));

		PartDefinition cube_r85 = body2.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(51, 38).mirror().addBox(2.8191F, 1.0261F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-5.1577F, 8.2505F, 4.0946F, -0.6613F, 0.858F, -0.3136F));

		PartDefinition cube_r86 = body2.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(60, 22).mirror().addBox(2.8191F, 1.0261F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-4.7577F, 8.5505F, 6.0946F, -0.8564F, 1.1168F, -0.478F));

		PartDefinition cube_r87 = body2.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(48, 40).mirror().addBox(0.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-4.7577F, 8.5505F, 6.0946F, -0.0139F, 1.2793F, 0.4163F));

		PartDefinition cube_r88 = body2.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(65, 47).addBox(-0.5999F, -0.1383F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 1.1008F, 2.5336F, 0.3339F, -0.2092F, 0.1965F));

		PartDefinition cube_r89 = body2.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(88, 75).addBox(1.3166F, -0.496F, -0.5891F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 1.1008F, 2.5336F, 0.2701F, -0.2875F, 0.4543F));

		PartDefinition cube_r90 = body2.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(25, 65).addBox(1.8796F, -1.3432F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 1.1008F, 2.5336F, 0.1342F, -0.3693F, 0.87F));

		PartDefinition cube_r91 = body2.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(24, 14).addBox(2.6883F, -3.1031F, -0.5891F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.0F, 1.1008F, 2.5336F, -0.0783F, -0.3844F, 1.4339F));

		PartDefinition cube_r92 = body2.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(52, 5).addBox(-1.5999F, -0.1383F, -0.5891F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2F, 0.7008F, 0.6336F, 0.3164F, -0.2058F, 0.2001F));

		PartDefinition cube_r93 = body2.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(71, 88).addBox(1.3166F, -0.496F, -0.5891F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2F, 0.7008F, 0.6336F, 0.2538F, -0.2798F, 0.4589F));

		PartDefinition cube_r94 = body2.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(69, 7).addBox(1.8797F, -1.3432F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2F, 0.7008F, 0.6336F, 0.1222F, -0.356F, 0.8742F));

		PartDefinition cube_r95 = body2.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(48, 40).addBox(-3.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.7577F, 8.5505F, 6.0946F, -0.0139F, -1.2793F, -0.4163F));

		PartDefinition cube_r96 = body2.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(60, 22).addBox(-4.8191F, 1.0261F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.7577F, 8.5505F, 6.0946F, -0.8564F, -1.1168F, 0.478F));

		PartDefinition cube_r97 = body2.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(48, 42).addBox(-3.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.1577F, 8.2505F, 4.0946F, -0.2259F, -1.0127F, -0.2212F));

		PartDefinition cube_r98 = body2.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(51, 38).addBox(-5.8191F, 1.0261F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.1577F, 8.2505F, 4.0946F, -0.6613F, -0.858F, 0.3136F));

		PartDefinition cube_r99 = body2.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(26, 6).addBox(2.6883F, -3.103F, -0.5891F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2F, 0.7008F, 0.6336F, -0.0808F, -0.3671F, 1.4348F));

		PartDefinition cube_r100 = body2.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(9, 39).addBox(-0.5F, -0.1512F, 7.7474F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.4624F, -7.5423F, -0.2094F, 0.0F, 0.0F));

		PartDefinition body3 = body2.addOrReplaceChild("body3", CubeListBuilder.create().texOffs(0, 23).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.0993F, 2.7653F, -0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r101 = body3.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(68, 88).addBox(0.0F, -2.3F, -0.1F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 3.1F, -0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r102 = body3.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(90, 43).addBox(0.0F, -1.7F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 1.0F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r103 = body3.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(87, 71).mirror().addBox(-2.3166F, -0.496F, -0.5891F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.7F, 0.0764F, 1.6933F, 0.4175F, 0.5111F, -0.1953F));

		PartDefinition cube_r104 = body3.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(64, 24).mirror().addBox(-1.4001F, -0.1383F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.7F, 0.0764F, 1.6933F, 0.531F, 0.3908F, 0.0635F));

		PartDefinition cube_r105 = body3.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(67, 21).mirror().addBox(-3.8796F, -1.3432F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.7F, 0.0764F, 1.6933F, 0.167F, 0.6291F, -0.6528F));

		PartDefinition cube_r106 = body3.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(24, 16).mirror().addBox(-8.6883F, -3.103F, -0.5891F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.7F, 0.0764F, 1.6933F, -0.2195F, 0.6148F, -1.3008F));

		PartDefinition cube_r107 = body3.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(64, 41).mirror().addBox(-0.9204F, -0.0127F, -0.5249F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.0764F, 3.3933F, 0.3085F, 0.6178F, 0.0271F));

		PartDefinition cube_r108 = body3.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(63, 88).mirror().addBox(-1.8857F, -0.2505F, -0.5249F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.0764F, 3.3933F, 0.1143F, 0.6733F, -0.2938F));

		PartDefinition cube_r109 = body3.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(49, 50).mirror().addBox(-4.579F, -0.9489F, -0.5249F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.0764F, 3.3933F, -0.2051F, 0.6546F, -0.8052F));

		PartDefinition cube_r110 = body3.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(44, 7).mirror().addBox(-8.2651F, -1.9175F, -0.5249F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.0764F, 3.3933F, -0.3569F, 0.5937F, -1.0637F));

		PartDefinition cube_r111 = body3.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(63, 58).mirror().addBox(2.8191F, 1.0261F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-5.0577F, 5.9511F, 7.3293F, -0.1345F, 1.1749F, 0.1318F));

		PartDefinition cube_r112 = body3.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(48, 44).mirror().addBox(0.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-5.0577F, 5.9511F, 7.3293F, 0.6098F, 1.0859F, 0.9459F));

		PartDefinition cube_r113 = body3.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(48, 46).mirror().addBox(0.0F, 0.0F, -0.1F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-5.0577F, 4.9511F, 8.7293F, 1.0989F, 1.1025F, 1.4644F));

		PartDefinition cube_r114 = body3.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(87, 71).addBox(1.3166F, -0.496F, -0.5891F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.0764F, 1.6933F, 0.4175F, -0.5111F, 0.1953F));

		PartDefinition cube_r115 = body3.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(64, 24).addBox(-0.5999F, -0.1383F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.0764F, 1.6933F, 0.531F, -0.3908F, -0.0635F));

		PartDefinition cube_r116 = body3.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(67, 21).addBox(1.8797F, -1.3432F, -0.5891F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.0764F, 1.6933F, 0.167F, -0.6291F, 0.6528F));

		PartDefinition cube_r117 = body3.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(48, 46).addBox(-3.0F, 0.0F, -0.1F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0577F, 4.9511F, 8.7293F, 1.0989F, -1.1025F, -1.4644F));

		PartDefinition cube_r118 = body3.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(63, 58).addBox(-4.8191F, 1.0261F, -0.5F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0577F, 5.9511F, 7.3293F, -0.1345F, -1.1749F, -0.1318F));

		PartDefinition cube_r119 = body3.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(48, 44).addBox(-3.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.0577F, 5.9511F, 7.3293F, 0.6098F, -1.0859F, -0.9459F));

		PartDefinition cube_r120 = body3.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(24, 16).addBox(2.6883F, -3.103F, -0.5891F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7F, 0.0764F, 1.6933F, -0.2195F, -0.6148F, 1.3008F));

		PartDefinition cube_r121 = body3.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(64, 41).addBox(-1.0796F, -0.0127F, -0.5249F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0764F, 3.3933F, 0.3085F, -0.6178F, -0.0271F));

		PartDefinition cube_r122 = body3.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(63, 88).addBox(0.8858F, -0.2505F, -0.5249F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0764F, 3.3933F, 0.1143F, -0.6733F, 0.2938F));

		PartDefinition cube_r123 = body3.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(49, 50).addBox(1.579F, -0.9489F, -0.5249F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0764F, 3.3933F, -0.2051F, -0.6546F, 0.8052F));

		PartDefinition cube_r124 = body3.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(44, 7).addBox(4.265F, -1.9175F, -0.5249F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0764F, 3.3933F, -0.3569F, -0.5937F, 1.0637F));

		PartDefinition body4 = body3.addOrReplaceChild("body4", CubeListBuilder.create().texOffs(11, 27).addBox(-0.5F, -0.0879F, 0.0003F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(88, 79).addBox(0.0F, -1.8879F, 1.0003F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4008F, 3.9719F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r125 = body4.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(88, 83).addBox(0.0F, -2.1F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.2121F, 3.0003F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r126 = body4.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(53, 27).mirror().addBox(-3.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-3.1432F, 1.8772F, 4.9316F, -0.6147F, 0.6741F, -1.0814F));

		PartDefinition cube_r127 = body4.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(58, 88).mirror().addBox(-1.8857F, -0.2505F, -0.5249F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.2773F, 1.4214F, -0.0068F, 0.8785F, -0.2435F));

		PartDefinition cube_r128 = body4.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(64, 39).mirror().addBox(-0.9204F, -0.0127F, -0.5249F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.2773F, 1.4214F, 0.2965F, 0.8401F, 0.1548F));

		PartDefinition cube_r129 = body4.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(50, 18).mirror().addBox(-4.579F, -0.9489F, -0.5249F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.2773F, 1.4214F, -0.4455F, 0.7851F, -0.8287F));

		PartDefinition cube_r130 = body4.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(90, 31).mirror().addBox(0.2F, -0.1F, -2.4F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.2789F, 0.6643F, 5.3827F, 0.1283F, -0.0884F, -0.4192F));

		PartDefinition cube_r131 = body4.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(50, 18).addBox(1.579F, -0.9489F, -0.5249F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.2773F, 1.4214F, -0.4455F, -0.7851F, 0.8287F));

		PartDefinition cube_r132 = body4.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(53, 27).addBox(0.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.1432F, 1.8772F, 4.9316F, -0.6147F, -0.6741F, 1.0814F));

		PartDefinition cube_r133 = body4.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(58, 88).addBox(0.8858F, -0.2505F, -0.5249F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.2773F, 1.4214F, -0.0068F, -0.8785F, 0.2435F));

		PartDefinition cube_r134 = body4.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(64, 39).addBox(-1.0796F, -0.0127F, -0.5249F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.2773F, 1.4214F, 0.2965F, -0.8401F, -0.1548F));

		PartDefinition cube_r135 = body4.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(90, 31).addBox(-1.2F, -0.1F, -2.4F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2789F, 0.6643F, 5.3827F, 0.1283F, 0.0884F, 0.4192F));

		PartDefinition body5 = body4.addOrReplaceChild("body5", CubeListBuilder.create().texOffs(0, 17).addBox(-0.5F, -0.0007F, 0.0262F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F))
				.texOffs(15, 89).addBox(0.0F, -1.9257F, 3.0262F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0879F, 4.0003F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r136 = body5.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(89, 8).addBox(0.0F, -1.9F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0007F, 1.0262F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r137 = body5.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(84, 88).mirror().addBox(0.2F, 0.1F, -0.4F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.2789F, 0.7522F, 1.3824F, 0.1283F, -0.0884F, -0.4192F));

		PartDefinition cube_r138 = body5.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(89, 6).mirror().addBox(-0.3F, 0.2F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.854F, 0.3754F, 3.5475F, 0.1255F, -0.0239F, -0.2349F));

		PartDefinition cube_r139 = body5.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(89, 6).addBox(-0.7F, 0.2F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.854F, 0.3754F, 3.5475F, 0.1255F, 0.0239F, 0.2349F));

		PartDefinition cube_r140 = body5.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(84, 88).addBox(-1.2F, 0.1F, -0.4F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2789F, 0.7522F, 1.3824F, 0.1283F, 0.0884F, 0.4192F));

		PartDefinition body7 = body5.addOrReplaceChild("body7", CubeListBuilder.create().texOffs(39, 13).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
				.texOffs(89, 23).addBox(0.0F, -2.4F, 1.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4949F, 3.9763F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r141 = body7.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(87, 36).mirror().addBox(0.1F, 0.1F, -0.4F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.2789F, 0.2529F, 1.3562F, 0.1283F, -0.0884F, -0.4192F));

		PartDefinition cube_r142 = body7.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(87, 36).addBox(-1.1F, 0.1F, -0.4F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.2789F, 0.2529F, 1.3562F, 0.1283F, 0.0884F, 0.4192F));

		PartDefinition hips = body7.addOrReplaceChild("hips", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0426F, 2.8408F, 0.3752F, 0.0F, 0.0F));

		PartDefinition cube_r143 = hips.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(81, 88).addBox(0.0F, -1.4986F, 0.0389F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4137F, 1.9331F, -0.5323F, 0.0F, 0.0F));

		PartDefinition cube_r144 = hips.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(53, 90).addBox(0.0F, -1.7986F, 0.0389F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4473F, 0.1279F, -0.5149F, 0.0F, 0.0F));

		PartDefinition cube_r145 = hips.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(90, 47).mirror().addBox(-1.5F, 0.4014F, 0.0389F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(48, 90).mirror().addBox(-1.5F, 0.4014F, 2.0389F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(48, 90).addBox(0.5F, 0.4014F, 2.0389F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(90, 47).addBox(0.5F, 0.4014F, 0.0389F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(33, 20).addBox(-0.5F, -0.0986F, 0.0389F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, -0.4473F, 0.1279F, -0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r146 = hips.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(11, 0).addBox(-0.5F, -1.2F, -2.5F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 6.1667F, 1.448F, -0.0087F, 0.0F, 0.0F));

		PartDefinition bone4 = hips.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(1.3821F, 3.0876F, 4.6934F, 0.081F, -0.1884F, 0.413F));

		PartDefinition cube_r147 = bone4.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(55, 0).addBox(-0.5052F, -0.5647F, -1.4472F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.767F, -0.3697F, -0.5104F, -0.7399F, 0.0961F, -0.0764F));

		PartDefinition cube_r148 = bone4.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(60, 18).addBox(-0.4109F, -0.354F, -1.029F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F))
				.texOffs(87, 68).addBox(-0.4109F, -0.954F, -0.029F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.6507F, -2.5925F, -2.5918F, 2.0474F, -0.2953F, 0.3257F));

		PartDefinition cube_r149 = bone4.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(7, 59).addBox(-0.4109F, -0.4313F, -0.2079F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.6507F, -2.5925F, -2.5918F, -0.9197F, -0.2953F, 0.3257F));

		PartDefinition cube_r150 = bone4.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(87, 12).addBox(-0.4109F, -0.8541F, -0.6122F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.205F)), PartPose.offsetAndRotation(-0.6507F, -2.5925F, -2.5918F, 1.262F, -0.2953F, 0.3257F));

		PartDefinition cube_r151 = bone4.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(20, 87).addBox(-0.4109F, -0.0154F, -0.8508F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.205F)), PartPose.offsetAndRotation(-0.6507F, -2.5925F, -2.5918F, -2.4032F, -0.2953F, 0.3257F));

		PartDefinition cube_r152 = bone4.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(72, 17).addBox(-0.4109F, -0.3241F, -1.1015F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.6507F, -2.5925F, -2.5918F, -2.0105F, -0.2953F, 0.3257F));

		PartDefinition cube_r153 = bone4.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(58, 48).addBox(-0.4109F, -0.9704F, -0.6844F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.205F)), PartPose.offsetAndRotation(-0.6507F, -2.5925F, -2.5918F, -1.1379F, -0.2953F, 0.3257F));

		PartDefinition cube_r154 = bone4.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(22, 35).addBox(-0.5052F, -0.036F, -2.5144F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.767F, -0.3697F, -0.5104F, -0.9581F, 0.0961F, -0.0764F));

		PartDefinition cube_r155 = bone4.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(57, 40).addBox(-0.5052F, -0.2272F, -0.9924F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.767F, -0.3697F, -0.5104F, -1.3944F, 0.0961F, -0.0764F));

		PartDefinition cube_r156 = bone4.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(49, 56).addBox(-0.208F, 0.4624F, 0.7318F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.0243F, -0.6195F, 0.1395F, -1.3538F, 0.2825F, -0.2205F));

		PartDefinition cube_r157 = bone4.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(0, 64).addBox(-0.2149F, -3.5721F, 1.8931F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.0243F, -0.6195F, 0.1395F, -2.0955F, 0.2825F, -0.2205F));

		PartDefinition cube_r158 = bone4.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(53, 87).addBox(-0.2149F, -4.193F, -1.2851F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(-1.0243F, -0.6195F, 0.1395F, -2.9246F, 0.2825F, -0.2205F));

		PartDefinition cube_r159 = bone4.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(74, 61).addBox(-0.2149F, -2.5082F, -3.8999F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.0243F, -0.6195F, 0.1395F, 2.486F, 0.2825F, -0.2205F));

		PartDefinition cube_r160 = bone4.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(17, 71).addBox(-0.2149F, -0.0827F, -4.5593F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.208F)), PartPose.offsetAndRotation(-1.0243F, -0.6195F, 0.1395F, 1.9013F, 0.2825F, -0.2205F));

		PartDefinition cube_r161 = bone4.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(35, 32).addBox(-0.2149F, 2.288F, -3.3595F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.0243F, -0.6195F, 0.1395F, 1.2904F, 0.2825F, -0.2205F));

		PartDefinition cube_r162 = bone4.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(32, 52).addBox(-0.2123F, 2.8509F, -2.1279F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.0243F, -0.6195F, 0.1395F, 1.0286F, 0.2825F, -0.2205F));

		PartDefinition cube_r163 = bone4.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(15, 86).addBox(-0.208F, 1.8633F, 1.1471F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.0243F, -0.6195F, 0.1395F, 0.1996F, 0.2825F, -0.2205F));

		PartDefinition cube_r164 = bone4.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(18, 45).addBox(-0.208F, 0.9806F, 1.4279F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.0243F, -0.6195F, 0.1395F, -0.3677F, 0.2825F, -0.2205F));

		PartDefinition cube_r165 = bone4.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(0, 76).addBox(-0.208F, 1.5538F, -1.967F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(74, 42).addBox(-0.208F, 1.0538F, -1.967F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.0243F, -0.6195F, 0.1395F, 1.4649F, 0.2825F, -0.2205F));

		PartDefinition cube_r166 = bone4.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(7, 51).addBox(-0.208F, 2.5145F, -0.0864F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.0243F, -0.6195F, 0.1395F, 0.4614F, 0.2825F, -0.2205F));

		PartDefinition cube_r167 = bone4.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(77, 35).addBox(-0.208F, 1.0337F, 2.2691F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.0243F, -0.6195F, 0.1395F, -0.1495F, 0.2825F, -0.2205F));

		PartDefinition cube_r168 = bone4.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(35, 8).addBox(-0.5052F, -0.9884F, -2.3818F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.767F, -0.3697F, -0.5104F, -0.6701F, 0.0961F, -0.0764F));

		PartDefinition cube_r169 = bone4.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(37, 0).addBox(-0.208F, -0.3271F, -0.1291F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.0243F, -0.6195F, 0.1395F, -0.7167F, 0.2825F, -0.2205F));

		PartDefinition cube_r170 = bone4.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(24, 8).addBox(-0.208F, -0.3897F, -0.2458F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(-1.0243F, -0.6195F, 0.1395F, -0.6295F, 0.2825F, -0.2205F));

		PartDefinition bone2 = hips.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.3821F, 3.0876F, 4.6934F, 0.081F, 0.1884F, -0.413F));

		PartDefinition cube_r171 = bone2.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(55, 0).mirror().addBox(-0.4948F, -0.5647F, -1.4472F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.767F, -0.3697F, -0.5104F, -0.7399F, -0.0961F, 0.0764F));

		PartDefinition cube_r172 = bone2.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(60, 18).mirror().addBox(-0.5891F, -0.354F, -1.029F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false)
				.texOffs(87, 68).mirror().addBox(-0.5891F, -0.954F, -0.029F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.6507F, -2.5925F, -2.5918F, 2.0474F, 0.2953F, -0.3257F));

		PartDefinition cube_r173 = bone2.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(7, 59).mirror().addBox(-0.5891F, -0.4313F, -0.2079F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.6507F, -2.5925F, -2.5918F, -0.9197F, 0.2953F, -0.3257F));

		PartDefinition cube_r174 = bone2.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(87, 12).mirror().addBox(-0.5891F, -0.8541F, -0.6122F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.205F)).mirror(false), PartPose.offsetAndRotation(0.6507F, -2.5925F, -2.5918F, 1.262F, 0.2953F, -0.3257F));

		PartDefinition cube_r175 = bone2.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(20, 87).mirror().addBox(-0.5891F, -0.0154F, -0.8508F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.205F)).mirror(false), PartPose.offsetAndRotation(0.6507F, -2.5925F, -2.5918F, -2.4032F, 0.2953F, -0.3257F));

		PartDefinition cube_r176 = bone2.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(72, 17).mirror().addBox(-0.5891F, -0.3241F, -1.1015F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.6507F, -2.5925F, -2.5918F, -2.0105F, 0.2953F, -0.3257F));

		PartDefinition cube_r177 = bone2.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(58, 48).mirror().addBox(-0.5891F, -0.9704F, -0.6844F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.205F)).mirror(false), PartPose.offsetAndRotation(0.6507F, -2.5925F, -2.5918F, -1.1379F, 0.2953F, -0.3257F));

		PartDefinition cube_r178 = bone2.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(22, 35).mirror().addBox(-0.4948F, -0.036F, -2.5144F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(0.767F, -0.3697F, -0.5104F, -0.9581F, -0.0961F, 0.0764F));

		PartDefinition cube_r179 = bone2.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(57, 40).mirror().addBox(-0.4948F, -0.2272F, -0.9924F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.767F, -0.3697F, -0.5104F, -1.3944F, -0.0961F, 0.0764F));

		PartDefinition cube_r180 = bone2.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(49, 56).mirror().addBox(-0.792F, 0.4624F, 0.7318F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.0243F, -0.6195F, 0.1395F, -1.3538F, -0.2825F, 0.2205F));

		PartDefinition cube_r181 = bone2.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(0, 64).mirror().addBox(-0.7851F, -3.5721F, 1.8931F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.0243F, -0.6195F, 0.1395F, -2.0955F, -0.2825F, 0.2205F));

		PartDefinition cube_r182 = bone2.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(53, 87).mirror().addBox(-0.7851F, -4.193F, -1.2851F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(1.0243F, -0.6195F, 0.1395F, -2.9246F, -0.2825F, 0.2205F));

		PartDefinition cube_r183 = bone2.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(74, 61).mirror().addBox(-0.7851F, -2.5082F, -3.8999F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.0243F, -0.6195F, 0.1395F, 2.486F, -0.2825F, 0.2205F));

		PartDefinition cube_r184 = bone2.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(17, 71).mirror().addBox(-0.7851F, -0.0827F, -4.5593F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.208F)).mirror(false), PartPose.offsetAndRotation(1.0243F, -0.6195F, 0.1395F, 1.9013F, -0.2825F, 0.2205F));

		PartDefinition cube_r185 = bone2.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(35, 32).mirror().addBox(-0.7851F, 2.288F, -3.3595F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.0243F, -0.6195F, 0.1395F, 1.2904F, -0.2825F, 0.2205F));

		PartDefinition cube_r186 = bone2.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(32, 52).mirror().addBox(-0.7877F, 2.8509F, -2.1279F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.0243F, -0.6195F, 0.1395F, 1.0286F, -0.2825F, 0.2205F));

		PartDefinition cube_r187 = bone2.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(15, 86).mirror().addBox(-0.792F, 1.8633F, 1.1471F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.0243F, -0.6195F, 0.1395F, 0.1996F, -0.2825F, 0.2205F));

		PartDefinition cube_r188 = bone2.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(18, 45).mirror().addBox(-0.792F, 0.9806F, 1.4279F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.0243F, -0.6195F, 0.1395F, -0.3677F, -0.2825F, 0.2205F));

		PartDefinition cube_r189 = bone2.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(0, 76).mirror().addBox(-0.792F, 1.5538F, -1.967F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(74, 42).mirror().addBox(-0.792F, 1.0538F, -1.967F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.0243F, -0.6195F, 0.1395F, 1.4649F, -0.2825F, 0.2205F));

		PartDefinition cube_r190 = bone2.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(7, 51).mirror().addBox(-0.792F, 2.5145F, -0.0864F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.0243F, -0.6195F, 0.1395F, 0.4614F, -0.2825F, 0.2205F));

		PartDefinition cube_r191 = bone2.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(77, 35).mirror().addBox(-0.792F, 1.0337F, 2.2691F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.0243F, -0.6195F, 0.1395F, -0.1495F, -0.2825F, 0.2205F));

		PartDefinition cube_r192 = bone2.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(35, 8).mirror().addBox(-0.4948F, -0.9884F, -2.3818F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.767F, -0.3697F, -0.5104F, -0.6701F, -0.0961F, 0.0764F));

		PartDefinition cube_r193 = bone2.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(37, 0).mirror().addBox(-0.792F, -0.3271F, -0.1291F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.0243F, -0.6195F, 0.1395F, -0.7167F, -0.2825F, 0.2205F));

		PartDefinition cube_r194 = bone2.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(24, 8).mirror().addBox(-0.792F, -0.3897F, -0.2458F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(1.0243F, -0.6195F, 0.1395F, -0.6295F, -0.2825F, 0.2205F));

		PartDefinition leftarm4 = hips.addOrReplaceChild("leftarm4", CubeListBuilder.create(), PartPose.offsetAndRotation(1.5909F, 1.8238F, 3.9846F, -0.3662F, 0.1602F, -0.3105F));

		PartDefinition cube_r195 = leftarm4.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(0, 88).addBox(-0.1F, -0.0626F, -0.8451F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F)), PartPose.offsetAndRotation(-0.8767F, 0.4727F, 0.6684F, 0.2499F, 0.2065F, -0.6733F));

		PartDefinition cube_r196 = leftarm4.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(87, 33).addBox(-0.5F, -0.2F, -1.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F))
				.texOffs(87, 50).addBox(0.0F, -0.2F, -1.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.4767F, -0.4273F, 1.2684F, 0.3228F, 0.0014F, -0.001F));

		PartDefinition cube_r197 = leftarm4.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(86, 62).addBox(-0.5F, -0.8F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)), PartPose.offsetAndRotation(0.023F, 0.92F, 0.0928F, 0.7155F, 0.0014F, -0.001F));

		PartDefinition cube_r198 = leftarm4.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(69, 43).addBox(-0.5F, -1.9F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0308F, 4.2085F, 3.4138F, 0.8202F, 0.0014F, -0.001F));

		PartDefinition cube_r199 = leftarm4.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(40, 88).addBox(-0.5F, -0.875F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(0.0321F, 4.385F, 4.1619F, 1.274F, 0.0014F, -0.001F));

		PartDefinition cube_r200 = leftarm4.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(10, 88).addBox(-0.896F, 0.396F, -0.704F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.107F))
				.texOffs(5, 88).addBox(-0.896F, 0.396F, -0.104F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F))
				.texOffs(30, 88).addBox(-0.896F, -0.104F, -0.104F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.4268F, 3.9101F, 3.5894F, 1.7103F, 0.0014F, -0.001F));

		PartDefinition cube_r201 = leftarm4.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(35, 88).addBox(-0.896F, -0.104F, -0.104F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.107F)), PartPose.offsetAndRotation(0.4255F, 3.6103F, 2.8477F, 1.1867F, 0.0014F, -0.001F));

		PartDefinition cube_r202 = leftarm4.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(25, 88).addBox(-0.896F, -0.104F, -0.104F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.4241F, 3.1014F, 2.2304F, 0.8813F, 0.0014F, -0.001F));

		PartDefinition cube_r203 = leftarm4.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(69, 13).addBox(-0.896F, -0.104F, -0.896F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.4214F, 1.2448F, 1.5822F, 0.7504F, 0.0014F, -0.001F));

		PartDefinition cube_r204 = leftarm4.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(12, 69).addBox(-0.011F, -0.5746F, -0.0311F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(-0.4662F, 0.9306F, 0.0291F, 0.794F, 0.0014F, -0.001F));

		PartDefinition leftarm5 = leftarm4.addOrReplaceChild("leftarm5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4444F, 3.8211F, 4.9632F, 1.7505F, 0.0282F, 0.1829F));

		PartDefinition cube_r205 = leftarm5.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(27, 72).addBox(-0.3F, -0.7F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.2005F, 0.8326F, 0.6841F, 1.5708F, 0.3142F, -1.5708F));

		PartDefinition cube_r206 = leftarm5.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(48, 11).addBox(-0.3F, -0.7F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(-0.2005F, 3.2293F, 0.8097F, 1.5708F, 0.0524F, -1.5708F));

		PartDefinition cube_r207 = leftarm5.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(9, 48).addBox(-2.7F, -0.1F, -0.6F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.3005F, 3.1979F, 0.2105F, 1.5708F, -0.0524F, -1.5708F));

		PartDefinition cube_r208 = leftarm5.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(86, 3).addBox(0.1F, -0.3F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.145F))
				.texOffs(75, 2).addBox(0.1F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(-0.3005F, 1.1764F, 0.0618F, 1.5708F, -0.288F, -1.5708F));

		PartDefinition cube_r209 = leftarm5.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(57, 73).addBox(-0.825F, 0.15F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.14F))
				.texOffs(77, 50).addBox(-0.825F, -0.15F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.138F)), PartPose.offsetAndRotation(-0.3005F, 1.6655F, -0.6389F, 1.5708F, 1.5184F, -1.5708F));

		PartDefinition cube_r210 = leftarm5.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(57, 63).addBox(-0.125F, -0.15F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(-0.3005F, 2.3651F, -0.6144F, 1.5708F, -0.1833F, -1.5708F));

		PartDefinition cube_r211 = leftarm5.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(83, 85).addBox(-0.125F, -0.125F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(-0.3005F, 2.3651F, -0.6144F, 1.5708F, 0.0873F, -1.5708F));

		PartDefinition cube_r212 = leftarm5.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(73, 85).addBox(-0.125F, -0.85F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.138F)), PartPose.offsetAndRotation(-0.3005F, 3.0534F, -0.4869F, 1.5708F, -1.3875F, -1.5708F));

		PartDefinition cube_r213 = leftarm5.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(25, 45).addBox(-0.1476F, -1.667F, -0.501F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(-0.3014F, 4.5408F, -0.1882F, 1.5708F, -1.3875F, -1.5708F));

		PartDefinition leftArm6 = leftarm5.addOrReplaceChild("leftArm6", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.177F, 7.3078F, 0.7453F, 2.6716F, 1.3037F, 2.8005F));

		PartDefinition cube_r214 = leftArm6.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, -2.0F, -2.0F, 0.0F, 11.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, 0.4F, 0.0F, 3.1416F, 0.0F));

		PartDefinition rightarm4 = hips.addOrReplaceChild("rightarm4", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.5909F, 1.8238F, 3.9846F, -0.537F, -0.3545F, 0.3258F));

		PartDefinition cube_r215 = rightarm4.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(0, 88).mirror().addBox(-0.9F, -0.0626F, -0.8451F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F)).mirror(false), PartPose.offsetAndRotation(0.8767F, 0.4727F, 0.6684F, 0.2499F, -0.2065F, 0.6733F));

		PartDefinition cube_r216 = rightarm4.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(87, 33).mirror().addBox(-0.5F, -0.2F, -1.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false)
				.texOffs(87, 50).mirror().addBox(-1.0F, -0.2F, -1.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.4767F, -0.4273F, 1.2684F, 0.3228F, -0.0014F, 0.001F));

		PartDefinition cube_r217 = rightarm4.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(86, 62).mirror().addBox(-0.5F, -0.8F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)).mirror(false), PartPose.offsetAndRotation(-0.023F, 0.92F, 0.0928F, 0.7155F, -0.0014F, 0.001F));

		PartDefinition cube_r218 = rightarm4.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(69, 43).mirror().addBox(-0.5F, -1.9F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.0308F, 4.2085F, 3.4138F, 0.8202F, -0.0014F, 0.001F));

		PartDefinition cube_r219 = rightarm4.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(40, 88).mirror().addBox(-0.5F, -0.875F, -0.15F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(-0.0321F, 4.385F, 4.1619F, 1.274F, -0.0014F, 0.001F));

		PartDefinition cube_r220 = rightarm4.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(10, 88).mirror().addBox(-0.104F, 0.396F, -0.704F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.107F)).mirror(false)
				.texOffs(5, 88).mirror().addBox(-0.104F, 0.396F, -0.104F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false)
				.texOffs(30, 88).mirror().addBox(-0.104F, -0.104F, -0.104F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.4268F, 3.9101F, 3.5894F, 1.7103F, -0.0014F, 0.001F));

		PartDefinition cube_r221 = rightarm4.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(35, 88).mirror().addBox(-0.104F, -0.104F, -0.104F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.107F)).mirror(false), PartPose.offsetAndRotation(-0.4255F, 3.6103F, 2.8477F, 1.1867F, -0.0014F, 0.001F));

		PartDefinition cube_r222 = rightarm4.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(25, 88).mirror().addBox(-0.104F, -0.104F, -0.104F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.4241F, 3.1014F, 2.2304F, 0.8813F, -0.0014F, 0.001F));

		PartDefinition cube_r223 = rightarm4.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(69, 13).mirror().addBox(-0.104F, -0.104F, -0.896F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.4214F, 1.2448F, 1.5822F, 0.7504F, -0.0014F, 0.001F));

		PartDefinition cube_r224 = rightarm4.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(12, 69).mirror().addBox(-0.989F, -0.5746F, -0.0311F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(0.4662F, 0.9306F, 0.0291F, 0.794F, -0.0014F, 0.001F));

		PartDefinition rightarm5 = rightarm4.addOrReplaceChild("rightarm5", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4444F, 3.8211F, 4.9632F, 1.9606F, 0.2076F, -0.1934F));

		PartDefinition cube_r225 = rightarm5.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(27, 72).mirror().addBox(-0.7F, -0.7F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(0.2005F, 0.8326F, 0.6841F, 1.5708F, -0.3142F, 1.5708F));

		PartDefinition cube_r226 = rightarm5.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(48, 11).mirror().addBox(-2.7F, -0.7F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(0.2005F, 3.2293F, 0.8097F, 1.5708F, -0.0524F, 1.5708F));

		PartDefinition cube_r227 = rightarm5.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(9, 48).mirror().addBox(-0.3F, -0.1F, -0.6F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(0.3005F, 3.1979F, 0.2105F, 1.5708F, 0.0524F, 1.5708F));

		PartDefinition cube_r228 = rightarm5.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(86, 3).mirror().addBox(-1.1F, -0.3F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false)
				.texOffs(75, 2).mirror().addBox(-1.1F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(0.3005F, 1.1764F, 0.0618F, 1.5708F, 0.288F, 1.5708F));

		PartDefinition cube_r229 = rightarm5.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(57, 73).mirror().addBox(-0.175F, 0.15F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.14F)).mirror(false)
				.texOffs(77, 50).mirror().addBox(-0.175F, -0.15F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.138F)).mirror(false), PartPose.offsetAndRotation(0.3005F, 1.6655F, -0.6389F, 1.5708F, -1.5184F, 1.5708F));

		PartDefinition cube_r230 = rightarm5.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(57, 63).mirror().addBox(-1.875F, -0.15F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(0.3005F, 2.3651F, -0.6144F, 1.5708F, 0.1833F, 1.5708F));

		PartDefinition cube_r231 = rightarm5.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(83, 85).mirror().addBox(-0.875F, -0.125F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(0.3005F, 2.3651F, -0.6144F, 1.5708F, -0.0873F, 1.5708F));

		PartDefinition cube_r232 = rightarm5.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(73, 85).mirror().addBox(-0.875F, -0.85F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.138F)).mirror(false), PartPose.offsetAndRotation(0.3005F, 3.0534F, -0.4869F, 1.5708F, 1.3875F, 1.5708F));

		PartDefinition cube_r233 = rightarm5.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(25, 45).mirror().addBox(-0.8524F, -1.667F, -0.501F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(0.3014F, 4.5408F, -0.1882F, 1.5708F, 1.3875F, 1.5708F));

		PartDefinition rightArm6 = rightarm5.addOrReplaceChild("rightArm6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.177F, 7.3078F, 0.7453F, -2.1954F, -1.3925F, 1.8881F));

		PartDefinition cube_r234 = rightArm6.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(0, 0).mirror().addBox(0.0F, -2.0F, -2.0F, 0.0F, 11.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 2.0F, 0.4F, 0.0F, -3.1416F, 0.0F));

		PartDefinition tail = hips.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(40, 32).addBox(-0.5F, -0.3902F, -0.0618F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F))
				.texOffs(14, 51).addBox(0.0F, -1.1902F, -0.0618F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(53, 29).addBox(0.0F, -1.1902F, 1.9382F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.5572F, 3.6447F, -0.5323F, 0.0F, 0.0F));

		PartDefinition tail2 = tail.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(39, 52).addBox(-0.5F, -0.3994F, -0.0157F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.008F))
				.texOffs(90, 53).addBox(0.0F, -0.8845F, 0.9397F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0057F, 2.7985F, 0.2094F, 0.0F, 0.0F));

		PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(56, 56).addBox(-0.5F, -0.4244F, -0.0278F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F))
				.texOffs(56, 90).addBox(0.0F, -0.7165F, 1.0098F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0321F, 1.9299F, 0.1222F, 0.0F, 0.0F));

		PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create().texOffs(0, 57).addBox(-0.5F, -1.0244F, -0.0278F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.6F, 2.0F, 0.0873F, 0.0F, 0.0F));

		PartDefinition tail5 = tail4.addOrReplaceChild("tail5", CubeListBuilder.create().texOffs(18, 40).addBox(-0.5F, -1.0244F, -0.0278F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 2.0F, 0.0436F, 0.0F, 0.0F));

		PartDefinition tail6 = tail5.addOrReplaceChild("tail6", CubeListBuilder.create().texOffs(0, 35).addBox(-0.5F, -1.0244F, -0.0278F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.0436F, 0.0F, 0.0F));

		PartDefinition tail7 = tail6.addOrReplaceChild("tail7", CubeListBuilder.create().texOffs(27, 40).addBox(-0.5F, -1.0244F, -0.0278F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.1309F, 0.0F, 0.0F));

		PartDefinition leftarm = chest.addOrReplaceChild("leftarm", CubeListBuilder.create(), PartPose.offsetAndRotation(2.5395F, 2.2866F, -3.5963F, 0.2676F, 0.5969F, -0.0353F));

		PartDefinition cube_r235 = leftarm.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(25, 75).addBox(-0.1F, -0.0626F, -0.8451F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F)), PartPose.offsetAndRotation(-0.8767F, 0.1727F, 0.6684F, 0.2499F, 0.2065F, -0.6733F));

		PartDefinition cube_r236 = leftarm.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(70, 29).addBox(-0.5F, -0.2F, -1.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F))
				.texOffs(69, 62).addBox(0.0F, -0.2F, -1.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.4767F, -0.7273F, 1.2684F, 0.3228F, 0.0014F, -0.001F));

		PartDefinition cube_r237 = leftarm.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(69, 26).addBox(-0.5F, 0.6F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F))
				.texOffs(5, 70).addBox(-0.5F, -0.2F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)), PartPose.offsetAndRotation(0.0214F, -0.2634F, -0.3863F, 0.0086F, 0.0014F, -0.001F));

		PartDefinition cube_r238 = leftarm.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(84, 59).addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.107F)), PartPose.offsetAndRotation(0.022F, 1.9913F, 3.5941F, 0.3577F, 0.0014F, -0.001F));

		PartDefinition cube_r239 = leftarm.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(86, 38).addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0233F, 2.2252F, 4.3591F, 1.274F, 0.0014F, -0.001F));

		PartDefinition cube_r240 = leftarm.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(86, 56).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.107F))
				.texOffs(86, 20).addBox(-0.5F, -1.0F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.107F)), PartPose.offsetAndRotation(0.0248F, 2.9018F, 4.961F, 0.8377F, 0.0014F, -0.001F));

		PartDefinition cube_r241 = leftarm.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(14, 65).addBox(-0.5F, -1.575F, -0.25F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.099F)), PartPose.offsetAndRotation(0.0241F, 3.0564F, 2.6053F, 0.9249F, 0.0014F, -0.001F));

		PartDefinition cube_r242 = leftarm.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(0, 69).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.107F)), PartPose.offsetAndRotation(0.0246F, 3.3876F, 2.7472F, 1.5358F, 0.0014F, -0.001F));

		PartDefinition cube_r243 = leftarm.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(64, 43).addBox(-0.325F, -1.3F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.1317F, 3.4067F, 4.56F, 1.059F, 0.0093F, 0.0308F));

		PartDefinition cube_r244 = leftarm.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(69, 9).addBox(-0.0082F, 0.4424F, -0.2505F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.4662F, 2.6306F, 1.7291F, 1.2653F, 0.0014F, -0.001F));

		PartDefinition cube_r245 = leftarm.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(30, 68).addBox(-0.5F, -1.9F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.0238F, 1.971F, 0.9004F, 0.7068F, 0.0014F, -0.001F));

		PartDefinition cube_r246 = leftarm.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(64, 62).addBox(-0.011F, 0.4254F, -0.0311F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(-0.4662F, 1.7306F, 0.4291F, 0.9686F, 0.0014F, -0.001F));

		PartDefinition leftarm2 = leftarm.addOrReplaceChild("leftarm2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5251F, 3.7342F, 5.705F, -0.7856F, 0.3627F, 0.3934F));

		PartDefinition cube_r247 = leftarm2.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(63, 32).addBox(-0.15F, -0.85F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.5764F, 0.8678F, 0.9661F, 1.5708F, 0.6021F, -1.5708F));

		PartDefinition cube_r248 = leftarm2.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(40, 85).addBox(-4.55F, -0.85F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(40, 37).addBox(-3.85F, -0.85F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.5764F, 2.4703F, 1.5336F, 1.5708F, 0.2618F, -1.5708F));

		PartDefinition cube_r249 = leftarm2.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(63, 29).addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.5764F, 1.7859F, 0.9199F, 1.5708F, 0.3403F, -1.5708F));

		PartDefinition cube_r250 = leftarm2.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(26, 60).addBox(-0.15F, -0.15F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.1764F, 4.2464F, 0.4001F, 1.5708F, -1.1868F, -1.5708F));

		PartDefinition cube_r251 = leftarm2.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(64, 10).addBox(-0.85F, -0.15F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(-0.1764F, 2.4738F, 0.8877F, 1.5708F, -1.4486F, -1.5708F));

		PartDefinition cube_r252 = leftarm2.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(21, 60).addBox(-0.1335F, -0.5622F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.3236F, 0.4954F, -0.4664F, 1.5708F, -1.2741F, -1.5708F));

		PartDefinition leftArm3 = leftarm2.addOrReplaceChild("leftArm3", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.503F, 6.8621F, 1.8387F, 0.1727F, -0.3174F, 1.065F));

		PartDefinition cube_r253 = leftArm3.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(36, 40).addBox(0.0F, -2.0F, -1.5F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.0F, 0.4F, 0.0F, 3.1416F, 0.0F));

		PartDefinition rightarm = chest.addOrReplaceChild("rightarm", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.5395F, 2.2866F, -3.5963F, 0.5135F, -0.8219F, -0.1543F));

		PartDefinition cube_r254 = rightarm.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(25, 75).mirror().addBox(-0.9F, -0.0626F, -0.8451F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F)).mirror(false), PartPose.offsetAndRotation(0.8767F, 0.1727F, 0.6684F, 0.2499F, -0.2065F, 0.6733F));

		PartDefinition cube_r255 = rightarm.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(70, 29).mirror().addBox(-0.5F, -0.2F, -1.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false)
				.texOffs(69, 62).mirror().addBox(-1.0F, -0.2F, -1.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.4767F, -0.7273F, 1.2684F, 0.3228F, -0.0014F, 0.001F));

		PartDefinition cube_r256 = rightarm.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(69, 26).mirror().addBox(-0.5F, 0.6F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)).mirror(false)
				.texOffs(5, 70).mirror().addBox(-0.5F, -0.2F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.108F)).mirror(false), PartPose.offsetAndRotation(-0.0214F, -0.2634F, -0.3863F, 0.0086F, -0.0014F, 0.001F));

		PartDefinition cube_r257 = rightarm.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(84, 59).mirror().addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.107F)).mirror(false), PartPose.offsetAndRotation(-0.022F, 1.9913F, 3.5941F, 0.3577F, -0.0014F, 0.001F));

		PartDefinition cube_r258 = rightarm.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(86, 38).mirror().addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.0233F, 2.2252F, 4.3591F, 1.274F, -0.0014F, 0.001F));

		PartDefinition cube_r259 = rightarm.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(86, 56).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.107F)).mirror(false)
				.texOffs(86, 20).mirror().addBox(-0.5F, -1.0F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.107F)).mirror(false), PartPose.offsetAndRotation(-0.0248F, 2.9018F, 4.961F, 0.8377F, -0.0014F, 0.001F));

		PartDefinition cube_r260 = rightarm.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(14, 65).mirror().addBox(-0.5F, -1.575F, -0.25F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.099F)).mirror(false), PartPose.offsetAndRotation(-0.0241F, 3.0564F, 2.6053F, 0.9249F, -0.0014F, 0.001F));

		PartDefinition cube_r261 = rightarm.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(0, 69).mirror().addBox(-0.5F, -0.1F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.107F)).mirror(false), PartPose.offsetAndRotation(-0.0246F, 3.3876F, 2.7472F, 1.5358F, -0.0014F, 0.001F));

		PartDefinition cube_r262 = rightarm.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(64, 43).mirror().addBox(-0.675F, -1.3F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.1317F, 3.4067F, 4.56F, 1.059F, -0.0093F, -0.0308F));

		PartDefinition cube_r263 = rightarm.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(69, 9).mirror().addBox(-0.9918F, 0.4424F, -0.2505F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.4662F, 2.6306F, 1.7291F, 1.2653F, -0.0014F, 0.001F));

		PartDefinition cube_r264 = rightarm.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(30, 68).mirror().addBox(-0.5F, -1.9F, -0.1F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.0238F, 1.971F, 0.9004F, 0.7068F, -0.0014F, 0.001F));

		PartDefinition cube_r265 = rightarm.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(64, 62).mirror().addBox(-0.989F, 0.4254F, -0.0311F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(0.4662F, 1.7306F, 0.4291F, 0.9686F, -0.0014F, 0.001F));

		PartDefinition rightarm2 = rightarm.addOrReplaceChild("rightarm2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5251F, 3.7342F, 5.705F, -0.8538F, -0.2798F, -0.4267F));

		PartDefinition cube_r266 = rightarm2.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(63, 32).mirror().addBox(-1.85F, -0.85F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(0.5764F, 0.8678F, 0.9661F, 1.5708F, -0.6021F, 1.5708F));

		PartDefinition cube_r267 = rightarm2.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(40, 85).mirror().addBox(3.55F, -0.85F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false)
				.texOffs(40, 37).mirror().addBox(-0.15F, -0.85F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(0.5764F, 2.4703F, 1.5336F, 1.5708F, -0.2618F, 1.5708F));

		PartDefinition cube_r268 = rightarm2.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(63, 29).mirror().addBox(-1.0F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)).mirror(false), PartPose.offsetAndRotation(0.5764F, 1.7859F, 0.9199F, 1.5708F, -0.3403F, 1.5708F));

		PartDefinition cube_r269 = rightarm2.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(26, 60).mirror().addBox(-0.85F, -0.15F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(0.1764F, 4.2464F, 0.4001F, 1.5708F, 1.1868F, 1.5708F));

		PartDefinition cube_r270 = rightarm2.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(64, 10).mirror().addBox(-0.15F, -0.15F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.153F)).mirror(false), PartPose.offsetAndRotation(0.1764F, 2.4738F, 0.8877F, 1.5708F, 1.4486F, 1.5708F));

		PartDefinition cube_r271 = rightarm2.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(21, 60).mirror().addBox(-0.8665F, -0.5622F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-0.3236F, 0.4954F, -0.4664F, 1.5708F, 1.2741F, 1.5708F));

		PartDefinition rightArm3 = rightarm2.addOrReplaceChild("rightArm3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.503F, 6.8621F, 1.8387F, 0.0818F, 0.1299F, -0.3611F));

		PartDefinition cube_r272 = rightArm3.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(36, 40).mirror().addBox(0.0F, -2.0F, -1.5F, 0.0F, 3.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 2.0F, 0.4F, 0.0F, -3.1416F, 0.0F));

		PartDefinition bone3 = chest.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(2.1234F, 0.5925F, -2.9163F, -0.4232F, 0.1096F, 0.2382F));

		PartDefinition cube_r273 = bone3.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(53, 84).addBox(-0.5F, 0.0F, 2.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(84, 41).addBox(-0.5F, 0.0F, 2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-1.4672F, -4.1905F, 0.7933F, -0.0627F, 0.2143F, -0.3683F));

		PartDefinition cube_r274 = bone3.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(22, 27).addBox(-0.5F, -2.3F, -0.9F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-1.4672F, -4.1905F, 0.7933F, -2.3316F, 0.2143F, -0.3683F));

		PartDefinition cube_r275 = bone3.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(0, 40).addBox(-0.5F, 0.0F, -3.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-1.026F, -4.2264F, 2.7437F, 0.2427F, 0.2143F, -0.3683F));

		PartDefinition cube_r276 = bone3.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(51, 66).addBox(-0.5F, 0.0F, 0.775F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(46, 66).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.9526F, -1.8246F, -0.9137F, 1.0892F, 0.2143F, -0.3683F));

		PartDefinition cube_r277 = bone3.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(14, 54).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.6128F, -0.8838F, -1.0136F, 1.4645F, 0.2143F, -0.3683F));

		PartDefinition cube_r278 = bone3.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(53, 52).addBox(-0.3939F, -1.1628F, -1.5409F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-0.1539F, -0.0832F, 0.128F, 2.0317F, 0.2143F, -0.3683F));

		PartDefinition cube_r279 = bone3.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(11, 8).addBox(-0.3939F, -0.4878F, -2.266F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.1539F, -0.0832F, 0.128F, 1.4645F, 0.2143F, -0.3683F));

		PartDefinition cube_r280 = bone3.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(30, 45).addBox(-0.3939F, -1.9608F, -1.201F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(-0.6142F, -1.8141F, 1.0181F, 2.3633F, 0.2143F, -0.3683F));

		PartDefinition cube_r281 = bone3.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(43, 40).addBox(-0.3939F, -1.1608F, -1.201F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.1539F, -0.0832F, 0.128F, 2.4942F, 0.2143F, -0.3683F));

		PartDefinition cube_r282 = bone3.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(11, 15).addBox(-0.1F, 0.0F, -0.8F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.428F, 0.5184F, -0.0948F, 1.1101F, -0.1285F, -0.2438F));

		PartDefinition cube_r283 = bone3.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(67, 51).addBox(-0.5F, -1.0F, -0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.4734F, 1.027F, 0.4818F, 0.1555F, 0.2143F, -0.3683F));

		PartDefinition bone5 = chest.addOrReplaceChild("bone5", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.1234F, 0.5925F, -2.9163F, -0.4232F, -0.1096F, -0.2382F));

		PartDefinition cube_r284 = bone5.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(53, 84).mirror().addBox(-0.5F, 0.0F, 2.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(84, 41).mirror().addBox(-0.5F, 0.0F, 2.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(1.4672F, -4.1905F, 0.7933F, -0.0627F, -0.2143F, 0.3683F));

		PartDefinition cube_r285 = bone5.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(22, 27).mirror().addBox(-0.5F, -2.3F, -0.9F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(1.4672F, -4.1905F, 0.7933F, -2.3316F, -0.2143F, 0.3683F));

		PartDefinition cube_r286 = bone5.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(0, 40).mirror().addBox(-0.5F, 0.0F, -3.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(1.026F, -4.2264F, 2.7437F, 0.2427F, -0.2143F, 0.3683F));

		PartDefinition cube_r287 = bone5.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(51, 66).mirror().addBox(-0.5F, 0.0F, 0.775F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(46, 66).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(0.9526F, -1.8246F, -0.9137F, 1.0892F, -0.2143F, 0.3683F));

		PartDefinition cube_r288 = bone5.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(14, 54).mirror().addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(0.6128F, -0.8838F, -1.0136F, 1.4645F, -0.2143F, 0.3683F));

		PartDefinition cube_r289 = bone5.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(53, 52).mirror().addBox(-0.6061F, -1.1628F, -1.5409F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(0.1539F, -0.0832F, 0.128F, 2.0317F, -0.2143F, 0.3683F));

		PartDefinition cube_r290 = bone5.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(11, 8).mirror().addBox(-0.6061F, -0.4878F, -2.266F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.1539F, -0.0832F, 0.128F, 1.4645F, -0.2143F, 0.3683F));

		PartDefinition cube_r291 = bone5.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(30, 45).mirror().addBox(-0.6061F, -1.9608F, -1.201F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.01F)).mirror(false), PartPose.offsetAndRotation(0.6142F, -1.8141F, 1.0181F, 2.3633F, -0.2143F, 0.3683F));

		PartDefinition cube_r292 = bone5.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(43, 40).mirror().addBox(-0.6061F, -1.1608F, -1.201F, 1.0F, 6.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(0.1539F, -0.0832F, 0.128F, 2.4942F, -0.2143F, 0.3683F));

		PartDefinition cube_r293 = bone5.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(11, 15).mirror().addBox(-0.9F, 0.0F, -0.8F, 1.0F, 0.0F, 5.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.428F, 0.5184F, -0.0948F, 1.1101F, 0.1285F, 0.2438F));

		PartDefinition cube_r294 = bone5.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(67, 51).mirror().addBox(-0.5F, -1.0F, -0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(-0.4734F, 1.027F, 0.4818F, 0.1555F, -0.2143F, 0.3683F));

		PartDefinition neck2 = chest.addOrReplaceChild("neck2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.2539F, -3.7545F, 0.2443F, 0.0F, 0.0F));

		PartDefinition cube_r295 = neck2.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(45, 88).addBox(0.0F, -1.7314F, -0.261F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2707F, -1.5781F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r296 = neck2.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(87, 15).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.0323F, -1.3406F, 0.0633F, 0.0295F, -0.4354F));

		PartDefinition cube_r297 = neck2.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(87, 15).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0323F, -1.3406F, 0.0633F, -0.0295F, 0.4354F));

		PartDefinition cube_r298 = neck2.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(48, 14).addBox(-0.5F, -0.4315F, -1.8645F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, -0.1313F, 0.0158F, 0.0698F, 0.0F, 0.0F));

		PartDefinition neck = neck2.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0299F, -1.7964F, 0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r299 = neck.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(89, 17).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.113F, -1.4187F, 0.0454F, 0.0262F, -0.523F));

		PartDefinition cube_r300 = neck.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(89, 17).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.113F, -1.4187F, 0.0454F, -0.0262F, 0.523F));

		PartDefinition cube_r301 = neck.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(46, 52).addBox(-0.5F, -0.466F, -1.916F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.0049F, -0.0064F, 0.0524F, 0.0F, 0.0F));

		PartDefinition neck3 = neck.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0049F, -1.9064F, 0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r302 = neck3.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(31, 60).addBox(0.0F, -1.8F, -0.9F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r303 = neck3.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(0, 53).addBox(-0.5F, -0.4F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, -0.2182F, 0.0F, 0.0F));

		PartDefinition neck4 = neck3.addOrReplaceChild("neck4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.4F, -1.8F, 0.3054F, 0.0F, 0.0F));

		PartDefinition cube_r304 = neck4.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(54, 21).addBox(-0.5F, -0.4F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0873F, 0.0F, 0.0F));

		PartDefinition head = neck4.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.0168F, -0.9038F, 0.2182F, 0.0F, 0.0F));

		PartDefinition cube_r305 = head.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(5, 79).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.7506F, -4.8196F, -2.2951F, 0.0F, 0.0F));

		PartDefinition cube_r306 = head.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(35, 47).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.0F, 1.7506F, -4.8196F, 2.2864F, 0.0F, 0.0F));

		PartDefinition cube_r307 = head.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(0, 45).addBox(-1.0F, -0.6F, -1.1F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.0F, 4.24F, -5.0023F, 2.5569F, 0.0F, 0.0F));

		PartDefinition cube_r308 = head.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(63, 55).addBox(-1.0F, -1.1F, -0.8F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(50, 63).addBox(-1.0F, -0.8F, -0.8F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.0F, 3.4345F, -5.8515F, 2.7314F, 0.0F, 0.0F));

		PartDefinition cube_r309 = head.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(21, 56).addBox(-1.0F, -2.2F, -0.8F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(0, 79).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.7506F, -4.8196F, 2.5918F, 0.0F, 0.0F));

		PartDefinition cube_r310 = head.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(78, 77).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.8506F, -4.7196F, 2.5569F, 0.0F, 0.0F));

		PartDefinition cube_r311 = head.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(78, 74).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.2233F, -3.5589F, 2.4871F, 0.0F, 0.0F));

		PartDefinition cube_r312 = head.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(0, 85).addBox(0.0F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.5F, 1.5044F, -4.6504F, 2.6005F, 0.0F, 0.0F));

		PartDefinition cube_r313 = head.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(56, 66).addBox(0.0F, -1.8F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.5F, 0.1779F, -3.7557F, 2.5482F, 0.0F, 0.0F));

		PartDefinition cube_r314 = head.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(10, 79).addBox(0.0F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.5F, -0.2196F, -3.3064F, -2.4173F, 0.0F, 0.0F));

		PartDefinition cube_r315 = head.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(33, 79).addBox(0.0F, -0.55F, -0.375F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.5F, -1.3987F, -0.9537F, 0.5934F, 0.0F, 0.0F));

		PartDefinition cube_r316 = head.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(28, 79).addBox(0.0F, -0.2F, 0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(79, 26).addBox(0.0F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.5F, -1.374F, -2.0936F, 0.288F, 0.0F, 0.0F));

		PartDefinition cube_r317 = head.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(79, 18).addBox(0.0F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.5F, -1.0385F, -2.591F, -0.9774F, 0.0F, 0.0F));

		PartDefinition cube_r318 = head.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(79, 11).addBox(0.0F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.5F, -0.6217F, -3.0226F, -2.3736F, 0.0F, 0.0F));

		PartDefinition cube_r319 = head.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(79, 8).addBox(0.0F, -0.65F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.5F, -0.5314F, -2.9029F, -2.2166F, 0.0F, 0.0F));

		PartDefinition cube_r320 = head.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(60, 36).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -0.5314F, -2.9029F, -2.2864F, 0.0F, 0.0F));

		PartDefinition cube_r321 = head.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(9, 44).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.1742F, -2.1368F, -0.8727F, 0.0F, 0.0F));

		PartDefinition cube_r322 = head.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(7, 55).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, -0.5765F, -0.8551F, 0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r323 = head.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(36, 60).addBox(-1.0F, -0.3F, -0.4F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.0662F, -0.9973F, 0.48F, 0.0F, 0.0F));

		PartDefinition cube_r324 = head.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(57, 44).addBox(-0.5F, -0.5F, -0.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.1F, 4.8509F, -4.457F, 1.1606F, 0.0F, 0.0F));

		PartDefinition cube_r325 = head.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(44, 20).addBox(-1.6F, -0.2F, -0.2F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5F, 5.6224F, -4.9206F, 1.0297F, 0.0F, 0.0F));

		PartDefinition cube_r326 = head.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(43, 63).addBox(-1.0F, -0.3F, -1.05F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(36, 63).addBox(-1.0F, -0.7F, -1.05F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -1.5744F, -0.1671F, 1.0036F, 0.0F, 0.0F));

		PartDefinition cube_r327 = head.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(46, 24).addBox(-1.5F, -1.0F, -0.2F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.2588F, 0.3117F, 1.6232F, 0.0F, 0.0F));

		PartDefinition cube_r328 = head.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(46, 0).addBox(-1.0F, -0.8F, -0.4F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, -0.0416F, -0.0792F, -3.098F, 0.0F, 0.0F));

		PartDefinition leftFace = head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offset(1.3F, 5.0495F, -4.4505F));

		PartDefinition cube_r329 = leftFace.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(66, 66).addBox(-1.5447F, -0.8018F, 0.0967F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0935F, -0.9114F, 1.3692F, 2.3885F, -0.0863F, -0.1417F));

		PartDefinition cube_r330 = leftFace.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(46, 27).addBox(-0.8F, -1.9F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.8F, -2.5207F, 0.3267F, 2.6503F, -0.0863F, -0.1417F));

		PartDefinition cube_r331 = leftFace.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(38, 79).addBox(-0.3565F, -0.3813F, -0.7864F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.1551F, -2.432F, 1.1903F, 1.4178F, -0.0275F, 0.22F));

		PartDefinition cube_r332 = leftFace.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(38, 82).addBox(-0.5F, -0.7679F, -0.4384F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(-0.625F, 0.0811F, -0.0682F, 2.0333F, -0.1745F, 0.1745F));

		PartDefinition cube_r333 = leftFace.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(56, 29).addBox(-0.5F, -0.3041F, -0.8071F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.625F, 0.0811F, -0.0682F, 1.0297F, -0.1745F, 0.1745F));

		PartDefinition cube_r334 = leftFace.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(43, 82).addBox(-0.5F, -0.5F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(82, 35).addBox(-0.5F, -0.5F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.6422F, -0.4918F, -0.7925F, 2.2779F, 0.1724F, -0.1981F));

		PartDefinition cube_r335 = leftFace.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(28, 56).addBox(-0.45F, -0.6F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-1.1522F, -3.2834F, 0.2809F, 2.4227F, -0.03F, -0.0205F));

		PartDefinition cube_r336 = leftFace.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(76, 56).addBox(-1.0F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.5588F, -4.0599F, 0.3035F, 1.9387F, 0.0972F, -0.9252F));

		PartDefinition cube_r337 = leftFace.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(73, 79).addBox(-1.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.3F, -4.8262F, 0.8915F, 2.5038F, 0.1582F, 0.2095F));

		PartDefinition cube_r338 = leftFace.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(35, 76).addBox(-0.8F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.0F, -3.5451F, -0.2F, 2.6726F, -0.2804F, -0.4998F));

		PartDefinition cube_r339 = leftFace.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(80, 0).addBox(-1.0F, -0.775F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.5588F, -4.0599F, 0.3035F, 2.4264F, 0.0848F, 0.111F));

		PartDefinition cube_r340 = leftFace.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(33, 82).addBox(-1.0F, 0.0F, -1.05F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3F, -7.0F, 3.693F, 1.6774F, -0.4968F, -1.0178F));

		PartDefinition cube_r341 = leftFace.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(28, 82).addBox(-1.0F, -0.3F, -1.05F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3F, -6.6239F, 4.2833F, 1.2847F, -0.4968F, -1.0178F));

		PartDefinition cube_r342 = leftFace.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(62, 0).addBox(-1.8F, -0.8F, -0.8F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.8985F, -5.4245F, 4.1797F, -0.1378F, 0.0608F, -1.4899F));

		PartDefinition cube_r343 = leftFace.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(5, 85).addBox(-0.8F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.8118F, -6.0147F, 4.1145F, -0.137F, 0.1088F, -1.7167F));

		PartDefinition cube_r344 = leftFace.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(5, 82).addBox(-1.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.3F, -4.8262F, 0.8915F, 2.1176F, 0.8115F, -0.5468F));

		PartDefinition cube_r345 = leftFace.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(76, 64).addBox(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.3913F, -2.7314F, 0.7586F, -3.072F, -1.2038F, -2.608F));

		PartDefinition cube_r346 = leftFace.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(58, 76).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.2075F, -3.5264F, 0.6615F, 1.3715F, 0.0972F, -0.9252F));

		PartDefinition cube_r347 = leftFace.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(63, 76).addBox(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.3913F, -2.7314F, 0.7586F, 1.3857F, -0.1224F, -1.9513F));

		PartDefinition cube_r348 = leftFace.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(10, 82).addBox(-1.0F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.4663F, -4.2927F, 1.2495F, 1.4226F, 0.9341F, -1.4287F));

		PartDefinition cube_r349 = leftFace.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(10, 85).addBox(-0.975F, -0.8F, -0.175F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.6216F, -6.3659F, 3.3659F, 0.8509F, 0.3122F, -1.8366F));

		PartDefinition cube_r350 = leftFace.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(53, 81).addBox(-0.8F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.6618F, -6.5656F, 3.9302F, -0.1527F, 0.3122F, -1.8366F));

		PartDefinition cube_r351 = leftFace.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(81, 56).addBox(-0.8F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.1858F, -6.5329F, 3.2285F, 0.3937F, -0.4789F, -1.1933F));

		PartDefinition cube_r352 = leftFace.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(61, 4).addBox(-1.8F, -0.2F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.1858F, -6.7007F, 3.4773F, 0.3896F, 0.4597F, -0.824F));

		PartDefinition cube_r353 = leftFace.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(81, 62).addBox(-0.2F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.4F, -6.6406F, 3.1559F, -0.4212F, -0.1213F, 0.1818F));

		PartDefinition cube_r354 = leftFace.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(61, 66).addBox(-0.2F, -0.2F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.4F, -6.8083F, 3.4046F, 0.5823F, -0.1213F, 0.1818F));

		PartDefinition cube_r355 = leftFace.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(0, 82).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.7F, -6.6406F, 3.1559F, -0.4102F, 0.0F, 0.0F));

		PartDefinition cube_r356 = leftFace.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(78, 80).addBox(0.6F, -0.55F, -0.375F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.8F, -6.4483F, 3.4967F, 0.5934F, 0.0F, 0.0F));

		PartDefinition cube_r357 = leftFace.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(80, 32).addBox(-1.0F, 0.125F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6742F, -4.2471F, 2.3199F, -3.0417F, 0.8508F, -1.4382F));

		PartDefinition cube_r358 = leftFace.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(80, 29).addBox(-1.0F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.587F, -4.9006F, 1.568F, -2.2869F, -0.0329F, 0.0286F));

		PartDefinition cube_r359 = leftFace.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(20, 84).addBox(-1.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.587F, -4.5233F, 1.24F, -3.1321F, 0.0804F, 0.3334F));

		PartDefinition cube_r360 = leftFace.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(82, 14).addBox(0.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3F, -4.8262F, 0.8915F, -3.1315F, -0.356F, 0.3291F));

		PartDefinition cube_r361 = leftFace.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(15, 80).addBox(0.0F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3F, -5.2035F, 1.2196F, -2.3461F, -0.356F, 0.3291F));

		PartDefinition cube_r362 = leftFace.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(84, 17).addBox(-1.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6742F, -4.4641F, 2.4847F, -0.2761F, 0.6949F, -1.4571F));

		PartDefinition cube_r363 = leftFace.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(80, 53).addBox(-1.0F, -0.5F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6742F, -4.7854F, 2.8678F, -1.4978F, 0.6949F, -1.4571F));

		PartDefinition cube_r364 = leftFace.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(84, 9).addBox(-1.0F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.587F, -5.2272F, 1.8444F, -0.4172F, -0.7948F, -1.1289F));

		PartDefinition cube_r365 = leftFace.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(80, 47).addBox(-1.0F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.587F, -5.5486F, 2.2274F, -0.8745F, 0.0561F, -0.0669F));

		PartDefinition cube_r366 = leftFace.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(81, 3).addBox(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3F, -6.2237F, 2.3136F, -0.1456F, -0.3013F, 0.3795F));

		PartDefinition cube_r367 = leftFace.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(80, 44).addBox(0.0F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3F, -5.9023F, 1.9306F, -0.931F, -0.3013F, 0.3795F));

		PartDefinition cube_r368 = leftFace.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(23, 81).addBox(-0.85F, -1.0F, -0.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.466F, -5.7907F, 3.0033F, 0.3522F, 0.314F, -1.7273F));

		PartDefinition cube_r369 = leftFace.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(81, 38).addBox(0.0F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6483F, -4.8667F, 3.3396F, -0.3481F, 0.0268F, -3.0678F));

		PartDefinition cube_r370 = leftFace.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(81, 21).addBox(-1.0F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.466F, -5.7907F, 3.0033F, -0.0662F, 0.343F, -1.7655F));

		PartDefinition cube_r371 = leftFace.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(80, 67).addBox(-1.0F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3F, -6.3947F, 2.7835F, 0.2298F, 0.2651F, -0.8419F));

		PartDefinition cube_r372 = leftFace.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(23, 78).addBox(-0.3565F, -0.3551F, -0.4093F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.1551F, -2.432F, 1.1903F, 1.2433F, -0.0275F, 0.22F));

		PartDefinition cube_r373 = leftFace.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(0, 73).addBox(-0.1274F, 1.0105F, 0.5173F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.1551F, -2.432F, 1.1903F, -2.1607F, 0.331F, 0.1167F));

		PartDefinition cube_r374 = leftFace.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(72, 50).addBox(-0.1274F, 0.2782F, 1.1252F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.1551F, -2.432F, 1.1903F, -2.6406F, 0.331F, 0.1167F));

		PartDefinition cube_r375 = leftFace.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(62, 26).addBox(-1.7F, 0.1F, -0.7F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(62, 14).addBox(-1.7F, -0.3F, -0.7F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.0014F, -1.939F, -0.8571F, -0.936F, 1.0231F, -0.5212F));

		PartDefinition cube_r376 = leftFace.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(7, 63).addBox(-1.7F, -0.3F, -0.7F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.0014F, -1.939F, -0.8571F, -2.1402F, 1.0231F, -0.5212F));

		PartDefinition cube_r377 = leftFace.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(14, 62).addBox(-1.7F, -0.3F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.0587F, -2.0832F, -0.7323F, -2.5442F, 0.7153F, -0.3723F));

		PartDefinition cube_r378 = leftFace.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(62, 7).addBox(-1.7F, -0.3F, -0.3F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.1188F, -2.2275F, -0.6075F, 2.9536F, 0.7153F, -0.3723F));

		PartDefinition cube_r379 = leftFace.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(0, 61).addBox(-1.1274F, 0.8435F, 0.9805F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.1551F, -2.432F, 1.1903F, -2.2916F, 0.331F, 0.1167F));

		PartDefinition cube_r380 = leftFace.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(42, 56).addBox(-1.8F, -1.0F, -0.2F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.6468F, -2.8758F, 0.0752F, 2.7317F, 0.5684F, -1.1795F));

		PartDefinition cube_r381 = leftFace.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(55, 14).addBox(-1.8F, -1.2F, -0.8F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.8F, -3.299F, -0.3692F, 2.7664F, -0.4118F, -0.7934F));

		PartDefinition cube_r382 = leftFace.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(57, 11).addBox(-1.1274F, 1.1707F, 1.0066F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F))
				.texOffs(72, 47).addBox(-0.1274F, 1.1707F, 1.4066F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.1551F, -2.432F, 1.1903F, -2.0734F, 0.331F, 0.1167F));

		PartDefinition cube_r383 = leftFace.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(55, 70).addBox(-0.7F, -0.3F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.3254F, -1.1366F, -1.5497F, 1.5522F, 0.2227F, 0.554F));

		PartDefinition cube_r384 = leftFace.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(50, 70).addBox(-0.7F, -0.7F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.2736F, -1.5308F, -1.5058F, 3.0295F, 0.1937F, 0.1088F));

		PartDefinition cube_r385 = leftFace.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(45, 70).addBox(-0.1274F, -0.9894F, 2.1024F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.1551F, -2.432F, 1.1903F, -2.9024F, 0.331F, 0.1167F));

		PartDefinition cube_r386 = leftFace.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(70, 70).addBox(-0.7F, -0.3F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(-0.2904F, -0.992F, -1.2655F, 2.5472F, -0.6431F, -0.7236F));

		PartDefinition cube_r387 = leftFace.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(60, 70).addBox(-0.4402F, -3.1167F, 0.0496F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.1551F, -2.432F, 1.1903F, 2.3112F, 0.1856F, 0.1691F));

		PartDefinition cube_r388 = leftFace.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(74, 9).addBox(-0.7F, -0.5F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.2761F, -0.7849F, -1.0243F, 1.1476F, -0.4316F, -0.8605F));

		PartDefinition cube_r389 = leftFace.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(62, 73).addBox(-0.4366F, -1.4439F, -2.916F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.1551F, -2.432F, 1.1903F, 1.0022F, 0.1856F, 0.1691F));

		PartDefinition cube_r390 = leftFace.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(10, 76).addBox(-0.4182F, -1.9399F, -2.4579F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F))
				.texOffs(76, 5).addBox(-0.4182F, -1.7399F, -2.4579F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.1551F, -2.432F, 1.1903F, 1.3513F, 0.1856F, 0.1691F));

		PartDefinition cube_r391 = leftFace.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(5, 76).addBox(-0.4182F, 1.2446F, -1.6988F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.1551F, -2.432F, 1.1903F, -0.045F, 0.1856F, 0.1691F));

		PartDefinition cube_r392 = leftFace.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(75, 68).addBox(-0.4182F, 0.9198F, -1.7681F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.1551F, -2.432F, 1.1903F, 0.2168F, 0.1856F, 0.1691F));

		PartDefinition cube_r393 = leftFace.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(75, 53).addBox(-0.3818F, 0.7907F, 0.5313F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.1551F, -2.432F, 1.1903F, -1.0651F, 0.1172F, 0.2184F));

		PartDefinition cube_r394 = leftFace.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(75, 32).addBox(-0.2764F, 0.8101F, -0.0583F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.1551F, -2.432F, 1.1903F, -0.5983F, 0.1716F, 0.2703F));

		PartDefinition cube_r395 = leftFace.addOrReplaceChild("cube_r395", CubeListBuilder.create().texOffs(43, 79).addBox(-0.4323F, 0.0862F, -0.0615F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(77, 71).addBox(-0.4323F, 0.4862F, -0.0615F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.1551F, -2.432F, 1.1903F, -0.6102F, 0.0966F, 0.1596F));

		PartDefinition cube_r396 = leftFace.addOrReplaceChild("cube_r396", CubeListBuilder.create().texOffs(72, 35).addBox(-0.389F, 0.4576F, -0.7351F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.1551F, -2.432F, 1.1903F, 0.0175F, 0.0878F, 0.1808F));

		PartDefinition cube_r397 = leftFace.addOrReplaceChild("cube_r397", CubeListBuilder.create().texOffs(75, 29).addBox(-0.389F, 0.0477F, -0.8272F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.1551F, -2.432F, 1.1903F, 0.1397F, 0.0878F, 0.1808F));

		PartDefinition cube_r398 = leftFace.addOrReplaceChild("cube_r398", CubeListBuilder.create().texOffs(79, 41).addBox(-0.389F, 0.1077F, -0.5734F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.1551F, -2.432F, 1.1903F, 0.2967F, 0.0878F, 0.1808F));

		PartDefinition cube_r399 = leftFace.addOrReplaceChild("cube_r399", CubeListBuilder.create().texOffs(25, 85).addBox(-0.8F, -0.2F, 0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(85, 0).addBox(-0.8F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.1314F, -0.2767F, -0.8537F, 2.3547F, 0.2492F, -0.3362F));

		PartDefinition cube_r400 = leftFace.addOrReplaceChild("cube_r400", CubeListBuilder.create().texOffs(68, 79).addBox(-0.5F, -0.5F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(63, 79).addBox(-0.5F, -0.5F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(-0.4514F, -0.6012F, -0.3607F, 2.818F, 0.0865F, -0.1756F));

		PartDefinition cube_r401 = leftFace.addOrReplaceChild("cube_r401", CubeListBuilder.create().texOffs(79, 59).addBox(-0.8F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.054F, 0.0561F, -0.6457F, 2.1199F, 0.0865F, -0.1756F));

		PartDefinition cube_r402 = leftFace.addOrReplaceChild("cube_r402", CubeListBuilder.create().texOffs(45, 85).addBox(-0.375F, -0.95F, -0.725F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(58, 79).addBox(-0.375F, -0.65F, -0.725F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.5048F, -0.1383F, 0.2362F, 1.1652F, -0.0328F, 0.0176F));

		PartDefinition cube_r403 = leftFace.addOrReplaceChild("cube_r403", CubeListBuilder.create().texOffs(48, 79).addBox(-0.4F, -0.55F, -0.425F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.5048F, -0.1383F, 0.2362F, 0.532F, -0.1805F, -0.1105F));

		PartDefinition cube_r404 = leftFace.addOrReplaceChild("cube_r404", CubeListBuilder.create().texOffs(57, 60).addBox(-1.5061F, -0.2593F, -2.003F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.0935F, -1.5114F, 1.5692F, 0.7627F, 0.2718F, 0.1559F));

		PartDefinition cube_r405 = leftFace.addOrReplaceChild("cube_r405", CubeListBuilder.create().texOffs(55, 7).addBox(-0.5061F, -0.8928F, -2.6652F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.303F))
				.texOffs(60, 52).addBox(-1.5061F, -0.4928F, -1.6652F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F))
				.texOffs(68, 82).addBox(-0.5311F, -0.1928F, -1.4712F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(48, 82).addBox(-0.5311F, -0.1928F, -1.2712F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F))
				.texOffs(50, 60).addBox(-1.5061F, -0.4928F, -1.2712F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.0935F, -1.5114F, 1.5692F, 0.9372F, 0.2718F, 0.1559F));

		PartDefinition cube_r406 = leftFace.addOrReplaceChild("cube_r406", CubeListBuilder.create().texOffs(63, 82).addBox(-0.6745F, -0.3989F, 0.1956F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F))
				.texOffs(82, 50).addBox(-0.6745F, -0.3989F, -0.2044F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.0935F, -0.9114F, 1.3692F, 1.1574F, 0.1671F, -0.0531F));

		PartDefinition cube_r407 = leftFace.addOrReplaceChild("cube_r407", CubeListBuilder.create().texOffs(45, 76).addBox(-0.3732F, -0.3626F, -0.4607F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-1.2072F, 0.5596F, 0.1559F, -0.2864F, -0.0022F, 0.045F));

		PartDefinition cube_r408 = leftFace.addOrReplaceChild("cube_r408", CubeListBuilder.create().texOffs(74, 12).addBox(-0.65F, -0.6F, -0.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.5616F, 0.6676F, 0.2366F, 0.3244F, -0.0022F, 0.045F));

		PartDefinition cube_r409 = leftFace.addOrReplaceChild("cube_r409", CubeListBuilder.create().texOffs(40, 76).addBox(-0.506F, -0.719F, -0.6489F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(76, 38).addBox(-0.506F, -0.719F, -0.2489F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(-0.3322F, 0.239F, 0.2699F, -1.0181F, 0.0237F, -0.1433F));

		PartDefinition cube_r410 = leftFace.addOrReplaceChild("cube_r410", CubeListBuilder.create().texOffs(63, 85).addBox(-0.5558F, -0.4597F, 0.2358F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F))
				.texOffs(58, 85).addBox(-0.5558F, -0.4597F, -0.0642F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F))
				.texOffs(85, 53).addBox(-0.456F, -0.4566F, 0.241F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F))
				.texOffs(85, 47).addBox(-0.456F, -0.4566F, -0.059F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F))
				.texOffs(73, 82).addBox(-0.506F, -0.5066F, -0.409F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.296F)), PartPose.offsetAndRotation(-0.3322F, 0.239F, 0.2699F, -0.6254F, 0.0237F, -0.1433F));

		PartDefinition cube_r411 = leftFace.addOrReplaceChild("cube_r411", CubeListBuilder.create().texOffs(85, 27).addBox(-0.5558F, -0.3457F, 0.5033F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.353F))
				.texOffs(15, 83).addBox(-0.456F, -0.3419F, 0.5081F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.353F)), PartPose.offsetAndRotation(-0.3322F, 0.239F, 0.2699F, -0.4945F, 0.0237F, -0.1433F));

		PartDefinition cube_r412 = leftFace.addOrReplaceChild("cube_r412", CubeListBuilder.create().texOffs(14, 58).addBox(-0.5493F, -0.7015F, -0.7805F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F))
				.texOffs(35, 56).addBox(-0.4495F, -0.6986F, -0.7752F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.3322F, 0.239F, 0.2699F, -0.8912F, 0.0111F, -0.1471F));

		PartDefinition cube_r413 = leftFace.addOrReplaceChild("cube_r413", CubeListBuilder.create().texOffs(82, 70).addBox(-0.5F, -0.6F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.3138F, -0.1911F, 0.9771F, 0.1518F, 0.2718F, 0.1559F));

		PartDefinition cube_r414 = leftFace.addOrReplaceChild("cube_r414", CubeListBuilder.create().texOffs(43, 60).addBox(-1.6495F, -0.708F, -0.2985F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F))
				.texOffs(56, 33).addBox(-1.6495F, -0.708F, 0.0955F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.0935F, -0.9114F, 1.3692F, 1.0963F, 0.1671F, -0.0531F));

		PartDefinition cube_r415 = leftFace.addOrReplaceChild("cube_r415", CubeListBuilder.create().texOffs(58, 82).addBox(-0.6495F, -0.1948F, 0.3145F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.0935F, -0.9114F, 1.3692F, 1.7944F, 0.1671F, -0.0531F));

		PartDefinition cube_r416 = leftFace.addOrReplaceChild("cube_r416", CubeListBuilder.create().texOffs(85, 44).addBox(0.5832F, -2.546F, -1.7955F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F))
				.texOffs(72, 73).addBox(0.5832F, -2.146F, -1.7955F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.1551F, -2.432F, 1.1903F, -1.3741F, -0.4742F, 0.0948F));

		PartDefinition cube_r417 = leftFace.addOrReplaceChild("cube_r417", CubeListBuilder.create().texOffs(67, 73).addBox(0.0935F, 0.6356F, -2.1923F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.294F)), PartPose.offsetAndRotation(0.1551F, -2.432F, 1.1903F, -2.8768F, -0.174F, 0.1545F));

		PartDefinition cube_r418 = leftFace.addOrReplaceChild("cube_r418", CubeListBuilder.create().texOffs(67, 17).addBox(-0.501F, -1.435F, -0.5269F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.6029F, -2.8079F, 2.1106F, 2.2715F, 0.1873F, 0.1918F));

		PartDefinition cube_r419 = leftFace.addOrReplaceChild("cube_r419", CubeListBuilder.create().texOffs(25, 67).addBox(-0.501F, -0.5277F, -0.6651F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.6029F, -2.8079F, 2.1106F, 1.9225F, 0.1873F, 0.1918F));

		PartDefinition cube_r420 = leftFace.addOrReplaceChild("cube_r420", CubeListBuilder.create().texOffs(67, 35).addBox(-0.501F, -0.7439F, -0.2056F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.6029F, -2.8079F, 2.1106F, 2.0097F, 0.1873F, 0.1918F));

		PartDefinition cube_r421 = leftFace.addOrReplaceChild("cube_r421", CubeListBuilder.create().texOffs(70, 32).addBox(0.0935F, 0.0882F, 1.3168F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.293F)), PartPose.offsetAndRotation(0.1551F, -2.432F, 1.1903F, 1.0938F, -0.174F, 0.1545F));

		PartDefinition cube_r422 = leftFace.addOrReplaceChild("cube_r422", CubeListBuilder.create().texOffs(71, 58).addBox(-0.3341F, -0.4895F, -1.2454F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.1551F, -2.432F, 1.1903F, -2.3038F, 0.0878F, 0.2855F));

		PartDefinition cube_r423 = leftFace.addOrReplaceChild("cube_r423", CubeListBuilder.create().texOffs(71, 39).addBox(-0.3341F, -0.36F, -1.6069F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.1551F, -2.432F, 1.1903F, -2.4434F, 0.0878F, 0.2855F));

		PartDefinition cube_r424 = leftFace.addOrReplaceChild("cube_r424", CubeListBuilder.create().texOffs(65, 70).addBox(-0.3341F, -0.2474F, -1.9723F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.1551F, -2.432F, 1.1903F, -2.5307F, 0.0878F, 0.2855F));

		PartDefinition cube_r425 = leftFace.addOrReplaceChild("cube_r425", CubeListBuilder.create().texOffs(30, 76).addBox(0.0935F, 1.0871F, -0.0961F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F))
				.texOffs(76, 23).addBox(0.0935F, 1.0871F, 0.2039F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.1551F, -2.432F, 1.1903F, 2.0974F, -0.174F, 0.1545F));

		PartDefinition cube_r426 = leftFace.addOrReplaceChild("cube_r426", CubeListBuilder.create().texOffs(31, 35).addBox(-0.3341F, -0.4461F, -0.9087F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.295F)), PartPose.offsetAndRotation(0.1551F, -2.432F, 1.1903F, 0.96F, 0.0878F, 0.2855F));

		PartDefinition rightFace = head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offset(-1.3F, 5.0495F, -4.4505F));

		PartDefinition cube_r427 = rightFace.addOrReplaceChild("cube_r427", CubeListBuilder.create().texOffs(66, 66).mirror().addBox(0.5447F, -0.8018F, 0.0967F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.0935F, -0.9114F, 1.3692F, 2.3885F, 0.0863F, 0.1417F));

		PartDefinition cube_r428 = rightFace.addOrReplaceChild("cube_r428", CubeListBuilder.create().texOffs(46, 27).mirror().addBox(-0.2F, -1.9F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.8F, -2.5207F, 0.3267F, 2.6503F, 0.0863F, 0.1417F));

		PartDefinition cube_r429 = rightFace.addOrReplaceChild("cube_r429", CubeListBuilder.create().texOffs(38, 79).mirror().addBox(-0.6435F, -0.3813F, -0.7864F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.1551F, -2.432F, 1.1903F, 1.4178F, 0.0275F, -0.22F));

		PartDefinition cube_r430 = rightFace.addOrReplaceChild("cube_r430", CubeListBuilder.create().texOffs(38, 82).mirror().addBox(-0.5F, -0.7679F, -0.4384F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(0.625F, 0.0811F, -0.0682F, 2.0333F, 0.1745F, -0.1745F));

		PartDefinition cube_r431 = rightFace.addOrReplaceChild("cube_r431", CubeListBuilder.create().texOffs(56, 29).mirror().addBox(-0.5F, -0.3041F, -0.8071F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.625F, 0.0811F, -0.0682F, 1.0297F, 0.1745F, -0.1745F));

		PartDefinition cube_r432 = rightFace.addOrReplaceChild("cube_r432", CubeListBuilder.create().texOffs(43, 82).mirror().addBox(-0.5F, -0.5F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(82, 35).mirror().addBox(-0.5F, -0.5F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.6422F, -0.4918F, -0.7925F, 2.2779F, -0.1724F, 0.1981F));

		PartDefinition cube_r433 = rightFace.addOrReplaceChild("cube_r433", CubeListBuilder.create().texOffs(28, 56).mirror().addBox(-0.55F, -0.6F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(1.1522F, -3.2834F, 0.2809F, 2.4227F, 0.03F, 0.0205F));

		PartDefinition cube_r434 = rightFace.addOrReplaceChild("cube_r434", CubeListBuilder.create().texOffs(76, 56).mirror().addBox(0.0F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.5588F, -4.0599F, 0.3035F, 1.9387F, -0.0972F, 0.9252F));

		PartDefinition cube_r435 = rightFace.addOrReplaceChild("cube_r435", CubeListBuilder.create().texOffs(73, 79).mirror().addBox(0.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.3F, -4.8262F, 0.8915F, 2.5038F, -0.1582F, -0.2095F));

		PartDefinition cube_r436 = rightFace.addOrReplaceChild("cube_r436", CubeListBuilder.create().texOffs(35, 76).mirror().addBox(-0.2F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.0F, -3.5451F, -0.2F, 2.6726F, 0.2804F, 0.4998F));

		PartDefinition cube_r437 = rightFace.addOrReplaceChild("cube_r437", CubeListBuilder.create().texOffs(80, 0).mirror().addBox(0.0F, -0.775F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.5588F, -4.0599F, 0.3035F, 2.4264F, -0.0848F, -0.111F));

		PartDefinition cube_r438 = rightFace.addOrReplaceChild("cube_r438", CubeListBuilder.create().texOffs(33, 82).mirror().addBox(0.0F, 0.0F, -1.05F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.3F, -7.0F, 3.693F, 1.6774F, 0.4968F, 1.0178F));

		PartDefinition cube_r439 = rightFace.addOrReplaceChild("cube_r439", CubeListBuilder.create().texOffs(28, 82).mirror().addBox(0.0F, -0.3F, -1.05F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.3F, -6.6239F, 4.2833F, 1.2847F, 0.4968F, 1.0178F));

		PartDefinition cube_r440 = rightFace.addOrReplaceChild("cube_r440", CubeListBuilder.create().texOffs(62, 0).mirror().addBox(-0.2F, -0.8F, -0.8F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.8985F, -5.4245F, 4.1797F, -0.1378F, -0.0608F, 1.4899F));

		PartDefinition cube_r441 = rightFace.addOrReplaceChild("cube_r441", CubeListBuilder.create().texOffs(5, 85).mirror().addBox(-0.2F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.8118F, -6.0147F, 4.1145F, -0.137F, -0.1088F, 1.7167F));

		PartDefinition cube_r442 = rightFace.addOrReplaceChild("cube_r442", CubeListBuilder.create().texOffs(5, 82).mirror().addBox(0.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.3F, -4.8262F, 0.8915F, 2.1176F, -0.8115F, 0.5468F));

		PartDefinition cube_r443 = rightFace.addOrReplaceChild("cube_r443", CubeListBuilder.create().texOffs(76, 64).mirror().addBox(-1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.3913F, -2.7314F, 0.7586F, -3.072F, 1.2038F, 2.608F));

		PartDefinition cube_r444 = rightFace.addOrReplaceChild("cube_r444", CubeListBuilder.create().texOffs(58, 76).mirror().addBox(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.2075F, -3.5264F, 0.6615F, 1.3715F, -0.0972F, 0.9252F));

		PartDefinition cube_r445 = rightFace.addOrReplaceChild("cube_r445", CubeListBuilder.create().texOffs(63, 76).mirror().addBox(-1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.3913F, -2.7314F, 0.7586F, 1.3857F, 0.1224F, 1.9513F));

		PartDefinition cube_r446 = rightFace.addOrReplaceChild("cube_r446", CubeListBuilder.create().texOffs(10, 82).mirror().addBox(0.0F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.4663F, -4.2927F, 1.2495F, 1.4226F, -0.9341F, 1.4287F));

		PartDefinition cube_r447 = rightFace.addOrReplaceChild("cube_r447", CubeListBuilder.create().texOffs(10, 85).mirror().addBox(-0.025F, -0.8F, -0.175F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.6216F, -6.3659F, 3.3659F, 0.8509F, -0.3122F, 1.8366F));

		PartDefinition cube_r448 = rightFace.addOrReplaceChild("cube_r448", CubeListBuilder.create().texOffs(53, 81).mirror().addBox(-0.2F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.6618F, -6.5656F, 3.9302F, -0.1527F, -0.3122F, 1.8366F));

		PartDefinition cube_r449 = rightFace.addOrReplaceChild("cube_r449", CubeListBuilder.create().texOffs(81, 56).mirror().addBox(-0.2F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.1858F, -6.5329F, 3.2285F, 0.3937F, 0.4789F, 1.1933F));

		PartDefinition cube_r450 = rightFace.addOrReplaceChild("cube_r450", CubeListBuilder.create().texOffs(61, 4).mirror().addBox(-0.2F, -0.2F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.1858F, -6.7007F, 3.4773F, 0.3896F, -0.4597F, 0.824F));

		PartDefinition cube_r451 = rightFace.addOrReplaceChild("cube_r451", CubeListBuilder.create().texOffs(81, 62).mirror().addBox(-0.8F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.4F, -6.6406F, 3.1559F, -0.4212F, 0.1213F, -0.1818F));

		PartDefinition cube_r452 = rightFace.addOrReplaceChild("cube_r452", CubeListBuilder.create().texOffs(61, 66).mirror().addBox(-0.8F, -0.2F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.4F, -6.8083F, 3.4046F, 0.5823F, 0.1213F, -0.1818F));

		PartDefinition cube_r453 = rightFace.addOrReplaceChild("cube_r453", CubeListBuilder.create().texOffs(0, 82).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.7F, -6.6406F, 3.1559F, -0.4102F, 0.0F, 0.0F));

		PartDefinition cube_r454 = rightFace.addOrReplaceChild("cube_r454", CubeListBuilder.create().texOffs(78, 80).mirror().addBox(-1.6F, -0.55F, -0.375F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.8F, -6.4483F, 3.4967F, 0.5934F, 0.0F, 0.0F));

		PartDefinition cube_r455 = rightFace.addOrReplaceChild("cube_r455", CubeListBuilder.create().texOffs(80, 32).mirror().addBox(0.0F, 0.125F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6742F, -4.2471F, 2.3199F, -3.0417F, -0.8508F, 1.4382F));

		PartDefinition cube_r456 = rightFace.addOrReplaceChild("cube_r456", CubeListBuilder.create().texOffs(80, 29).mirror().addBox(0.0F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.587F, -4.9006F, 1.568F, -2.2869F, 0.0329F, -0.0286F));

		PartDefinition cube_r457 = rightFace.addOrReplaceChild("cube_r457", CubeListBuilder.create().texOffs(20, 84).mirror().addBox(0.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.587F, -4.5233F, 1.24F, -3.1321F, -0.0804F, -0.3334F));

		PartDefinition cube_r458 = rightFace.addOrReplaceChild("cube_r458", CubeListBuilder.create().texOffs(82, 14).mirror().addBox(-1.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.3F, -4.8262F, 0.8915F, -3.1315F, 0.356F, -0.3291F));

		PartDefinition cube_r459 = rightFace.addOrReplaceChild("cube_r459", CubeListBuilder.create().texOffs(15, 80).mirror().addBox(-1.0F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.3F, -5.2035F, 1.2196F, -2.3461F, 0.356F, -0.3291F));

		PartDefinition cube_r460 = rightFace.addOrReplaceChild("cube_r460", CubeListBuilder.create().texOffs(84, 17).mirror().addBox(0.0F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6742F, -4.4641F, 2.4847F, -0.2761F, -0.6949F, 1.4571F));

		PartDefinition cube_r461 = rightFace.addOrReplaceChild("cube_r461", CubeListBuilder.create().texOffs(80, 53).mirror().addBox(0.0F, -0.5F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6742F, -4.7854F, 2.8678F, -1.4978F, -0.6949F, 1.4571F));

		PartDefinition cube_r462 = rightFace.addOrReplaceChild("cube_r462", CubeListBuilder.create().texOffs(84, 9).mirror().addBox(0.0F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.587F, -5.2272F, 1.8444F, -0.4172F, 0.7948F, 1.1289F));

		PartDefinition cube_r463 = rightFace.addOrReplaceChild("cube_r463", CubeListBuilder.create().texOffs(80, 47).mirror().addBox(0.0F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.587F, -5.5486F, 2.2274F, -0.8745F, -0.0561F, 0.0669F));

		PartDefinition cube_r464 = rightFace.addOrReplaceChild("cube_r464", CubeListBuilder.create().texOffs(81, 3).mirror().addBox(-1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.3F, -6.2237F, 2.3136F, -0.1456F, 0.3013F, -0.3795F));

		PartDefinition cube_r465 = rightFace.addOrReplaceChild("cube_r465", CubeListBuilder.create().texOffs(80, 44).mirror().addBox(-1.0F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.3F, -5.9023F, 1.9306F, -0.931F, 0.3013F, -0.3795F));

		PartDefinition cube_r466 = rightFace.addOrReplaceChild("cube_r466", CubeListBuilder.create().texOffs(23, 81).mirror().addBox(-0.15F, -1.0F, -0.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.466F, -5.7907F, 3.0033F, 0.3522F, -0.314F, 1.7273F));

		PartDefinition cube_r467 = rightFace.addOrReplaceChild("cube_r467", CubeListBuilder.create().texOffs(81, 38).mirror().addBox(-1.0F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6483F, -4.8667F, 3.3396F, -0.3481F, -0.0268F, 3.0678F));

		PartDefinition cube_r468 = rightFace.addOrReplaceChild("cube_r468", CubeListBuilder.create().texOffs(81, 21).mirror().addBox(0.0F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.466F, -5.7907F, 3.0033F, -0.0662F, -0.343F, 1.7655F));

		PartDefinition cube_r469 = rightFace.addOrReplaceChild("cube_r469", CubeListBuilder.create().texOffs(80, 67).mirror().addBox(0.0F, 0.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.3F, -6.3947F, 2.7835F, 0.2298F, -0.2651F, 0.8419F));

		PartDefinition cube_r470 = rightFace.addOrReplaceChild("cube_r470", CubeListBuilder.create().texOffs(23, 78).mirror().addBox(-0.6435F, -0.3551F, -0.4093F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.1551F, -2.432F, 1.1903F, 1.2433F, 0.0275F, -0.22F));

		PartDefinition cube_r471 = rightFace.addOrReplaceChild("cube_r471", CubeListBuilder.create().texOffs(0, 73).mirror().addBox(-0.8726F, 1.0105F, 0.5173F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.1551F, -2.432F, 1.1903F, -2.1607F, -0.331F, -0.1167F));

		PartDefinition cube_r472 = rightFace.addOrReplaceChild("cube_r472", CubeListBuilder.create().texOffs(72, 50).mirror().addBox(-0.8726F, 0.2782F, 1.1252F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.1551F, -2.432F, 1.1903F, -2.6406F, -0.331F, -0.1167F));

		PartDefinition cube_r473 = rightFace.addOrReplaceChild("cube_r473", CubeListBuilder.create().texOffs(62, 26).mirror().addBox(-0.3F, 0.1F, -0.7F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(62, 14).mirror().addBox(-0.3F, -0.3F, -0.7F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(0.0014F, -1.939F, -0.8571F, -0.936F, -1.0231F, 0.5212F));

		PartDefinition cube_r474 = rightFace.addOrReplaceChild("cube_r474", CubeListBuilder.create().texOffs(7, 63).mirror().addBox(-0.3F, -0.3F, -0.7F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(0.0014F, -1.939F, -0.8571F, -2.1402F, -1.0231F, 0.5212F));

		PartDefinition cube_r475 = rightFace.addOrReplaceChild("cube_r475", CubeListBuilder.create().texOffs(14, 62).mirror().addBox(-0.3F, -0.3F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.0587F, -2.0832F, -0.7323F, -2.5442F, -0.7153F, 0.3723F));

		PartDefinition cube_r476 = rightFace.addOrReplaceChild("cube_r476", CubeListBuilder.create().texOffs(62, 7).mirror().addBox(-0.3F, -0.3F, -0.3F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.1188F, -2.2275F, -0.6075F, 2.9536F, -0.7153F, 0.3723F));

		PartDefinition cube_r477 = rightFace.addOrReplaceChild("cube_r477", CubeListBuilder.create().texOffs(0, 61).mirror().addBox(-0.8726F, 0.8435F, 0.9805F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.1551F, -2.432F, 1.1903F, -2.2916F, -0.331F, -0.1167F));

		PartDefinition cube_r478 = rightFace.addOrReplaceChild("cube_r478", CubeListBuilder.create().texOffs(42, 56).mirror().addBox(-0.2F, -1.0F, -0.2F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.6468F, -2.8758F, 0.0752F, 2.7317F, -0.5684F, 1.1795F));

		PartDefinition cube_r479 = rightFace.addOrReplaceChild("cube_r479", CubeListBuilder.create().texOffs(55, 14).mirror().addBox(-0.2F, -1.2F, -0.8F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(0.8F, -3.299F, -0.3692F, 2.7664F, 0.4118F, 0.7934F));

		PartDefinition cube_r480 = rightFace.addOrReplaceChild("cube_r480", CubeListBuilder.create().texOffs(57, 11).mirror().addBox(-0.8726F, 1.1707F, 1.0066F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false)
				.texOffs(72, 47).mirror().addBox(-0.8726F, 1.1707F, 1.4066F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.1551F, -2.432F, 1.1903F, -2.0734F, -0.331F, -0.1167F));

		PartDefinition cube_r481 = rightFace.addOrReplaceChild("cube_r481", CubeListBuilder.create().texOffs(55, 70).mirror().addBox(-0.3F, -0.3F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(0.3254F, -1.1366F, -1.5497F, 1.5522F, -0.2227F, -0.554F));

		PartDefinition cube_r482 = rightFace.addOrReplaceChild("cube_r482", CubeListBuilder.create().texOffs(50, 70).mirror().addBox(-0.3F, -0.7F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(0.2736F, -1.5308F, -1.5058F, 3.0295F, -0.1937F, -0.1088F));

		PartDefinition cube_r483 = rightFace.addOrReplaceChild("cube_r483", CubeListBuilder.create().texOffs(45, 70).mirror().addBox(-0.8726F, -0.9894F, 2.1024F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.1551F, -2.432F, 1.1903F, -2.9024F, -0.331F, -0.1167F));

		PartDefinition cube_r484 = rightFace.addOrReplaceChild("cube_r484", CubeListBuilder.create().texOffs(70, 70).mirror().addBox(-0.3F, -0.3F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(0.2904F, -0.992F, -1.2655F, 2.5472F, 0.6431F, 0.7236F));

		PartDefinition cube_r485 = rightFace.addOrReplaceChild("cube_r485", CubeListBuilder.create().texOffs(60, 70).mirror().addBox(-0.5598F, -3.1167F, 0.0496F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.1551F, -2.432F, 1.1903F, 2.3112F, -0.1856F, -0.1691F));

		PartDefinition cube_r486 = rightFace.addOrReplaceChild("cube_r486", CubeListBuilder.create().texOffs(74, 9).mirror().addBox(-0.3F, -0.5F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(0.2761F, -0.7849F, -1.0243F, 1.1476F, 0.4316F, 0.8605F));

		PartDefinition cube_r487 = rightFace.addOrReplaceChild("cube_r487", CubeListBuilder.create().texOffs(62, 73).mirror().addBox(-0.5634F, -1.4439F, -2.916F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.1551F, -2.432F, 1.1903F, 1.0022F, -0.1856F, -0.1691F));

		PartDefinition cube_r488 = rightFace.addOrReplaceChild("cube_r488", CubeListBuilder.create().texOffs(10, 76).mirror().addBox(-0.5818F, -1.9399F, -2.4579F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false)
				.texOffs(76, 5).mirror().addBox(-0.5818F, -1.7399F, -2.4579F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.1551F, -2.432F, 1.1903F, 1.3513F, -0.1856F, -0.1691F));

		PartDefinition cube_r489 = rightFace.addOrReplaceChild("cube_r489", CubeListBuilder.create().texOffs(5, 76).mirror().addBox(-0.5818F, 1.2446F, -1.6988F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.1551F, -2.432F, 1.1903F, -0.045F, -0.1856F, -0.1691F));

		PartDefinition cube_r490 = rightFace.addOrReplaceChild("cube_r490", CubeListBuilder.create().texOffs(75, 68).mirror().addBox(-0.5818F, 0.9198F, -1.7681F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.1551F, -2.432F, 1.1903F, 0.2168F, -0.1856F, -0.1691F));

		PartDefinition cube_r491 = rightFace.addOrReplaceChild("cube_r491", CubeListBuilder.create().texOffs(75, 53).mirror().addBox(-0.6182F, 0.7907F, 0.5313F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.1551F, -2.432F, 1.1903F, -1.0651F, -0.1172F, -0.2184F));

		PartDefinition cube_r492 = rightFace.addOrReplaceChild("cube_r492", CubeListBuilder.create().texOffs(75, 32).mirror().addBox(-0.7236F, 0.8101F, -0.0583F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.1551F, -2.432F, 1.1903F, -0.5983F, -0.1716F, -0.2703F));

		PartDefinition cube_r493 = rightFace.addOrReplaceChild("cube_r493", CubeListBuilder.create().texOffs(43, 79).mirror().addBox(-0.5677F, 0.0862F, -0.0615F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(77, 71).mirror().addBox(-0.5677F, 0.4862F, -0.0615F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.1551F, -2.432F, 1.1903F, -0.6102F, -0.0966F, -0.1596F));

		PartDefinition cube_r494 = rightFace.addOrReplaceChild("cube_r494", CubeListBuilder.create().texOffs(72, 35).mirror().addBox(-0.611F, 0.4576F, -0.7351F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.1551F, -2.432F, 1.1903F, 0.0175F, -0.0878F, -0.1808F));

		PartDefinition cube_r495 = rightFace.addOrReplaceChild("cube_r495", CubeListBuilder.create().texOffs(75, 29).mirror().addBox(-0.611F, 0.0477F, -0.8272F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.1551F, -2.432F, 1.1903F, 0.1397F, -0.0878F, -0.1808F));

		PartDefinition cube_r496 = rightFace.addOrReplaceChild("cube_r496", CubeListBuilder.create().texOffs(79, 41).mirror().addBox(-0.611F, 0.1077F, -0.5734F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.1551F, -2.432F, 1.1903F, 0.2967F, -0.0878F, -0.1808F));

		PartDefinition cube_r497 = rightFace.addOrReplaceChild("cube_r497", CubeListBuilder.create().texOffs(25, 85).mirror().addBox(-0.2F, -0.2F, 0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(85, 0).mirror().addBox(-0.2F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.1314F, -0.2767F, -0.8537F, 2.3547F, -0.2492F, 0.3362F));

		PartDefinition cube_r498 = rightFace.addOrReplaceChild("cube_r498", CubeListBuilder.create().texOffs(68, 79).mirror().addBox(-0.5F, -0.5F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(63, 79).mirror().addBox(-0.5F, -0.5F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(0.4514F, -0.6012F, -0.3607F, 2.818F, -0.0865F, 0.1756F));

		PartDefinition cube_r499 = rightFace.addOrReplaceChild("cube_r499", CubeListBuilder.create().texOffs(79, 59).mirror().addBox(-0.2F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.054F, 0.0561F, -0.6457F, 2.1199F, -0.0865F, 0.1756F));

		PartDefinition cube_r500 = rightFace.addOrReplaceChild("cube_r500", CubeListBuilder.create().texOffs(45, 85).mirror().addBox(-0.625F, -0.95F, -0.725F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(58, 79).mirror().addBox(-0.625F, -0.65F, -0.725F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(0.5048F, -0.1383F, 0.2362F, 1.1652F, 0.0328F, -0.0176F));

		PartDefinition cube_r501 = rightFace.addOrReplaceChild("cube_r501", CubeListBuilder.create().texOffs(48, 79).mirror().addBox(-0.6F, -0.55F, -0.425F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.5048F, -0.1383F, 0.2362F, 0.532F, 0.1805F, 0.1105F));

		PartDefinition cube_r502 = rightFace.addOrReplaceChild("cube_r502", CubeListBuilder.create().texOffs(57, 60).mirror().addBox(-0.4939F, -0.2593F, -2.003F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.0935F, -1.5114F, 1.5692F, 0.7627F, -0.2718F, -0.1559F));

		PartDefinition cube_r503 = rightFace.addOrReplaceChild("cube_r503", CubeListBuilder.create().texOffs(55, 7).mirror().addBox(-0.4939F, -0.8928F, -2.6652F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.303F)).mirror(false)
				.texOffs(60, 52).mirror().addBox(-0.4939F, -0.4928F, -1.6652F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false)
				.texOffs(68, 82).mirror().addBox(-0.4689F, -0.1928F, -1.4712F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(48, 82).mirror().addBox(-0.4689F, -0.1928F, -1.2712F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false)
				.texOffs(50, 60).mirror().addBox(-0.4939F, -0.4928F, -1.2712F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.0935F, -1.5114F, 1.5692F, 0.9372F, -0.2718F, -0.1559F));

		PartDefinition cube_r504 = rightFace.addOrReplaceChild("cube_r504", CubeListBuilder.create().texOffs(63, 82).mirror().addBox(-0.3255F, -0.3989F, 0.1956F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false)
				.texOffs(82, 50).mirror().addBox(-0.3255F, -0.3989F, -0.2044F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.0935F, -0.9114F, 1.3692F, 1.1574F, -0.1671F, 0.0531F));

		PartDefinition cube_r505 = rightFace.addOrReplaceChild("cube_r505", CubeListBuilder.create().texOffs(45, 76).mirror().addBox(-0.6268F, -0.3626F, -0.4607F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(1.2072F, 0.5596F, 0.1559F, -0.2864F, 0.0022F, -0.045F));

		PartDefinition cube_r506 = rightFace.addOrReplaceChild("cube_r506", CubeListBuilder.create().texOffs(74, 12).mirror().addBox(-0.35F, -0.6F, -0.55F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(0.5616F, 0.6676F, 0.2366F, 0.3244F, 0.0022F, -0.045F));

		PartDefinition cube_r507 = rightFace.addOrReplaceChild("cube_r507", CubeListBuilder.create().texOffs(40, 76).mirror().addBox(-0.494F, -0.719F, -0.6489F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(76, 38).mirror().addBox(-0.494F, -0.719F, -0.2489F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(0.3322F, 0.239F, 0.2699F, -1.0181F, -0.0237F, 0.1433F));

		PartDefinition cube_r508 = rightFace.addOrReplaceChild("cube_r508", CubeListBuilder.create().texOffs(63, 85).mirror().addBox(-0.4442F, -0.4597F, 0.2358F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false)
				.texOffs(58, 85).mirror().addBox(-0.4442F, -0.4597F, -0.0642F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false)
				.texOffs(85, 53).mirror().addBox(-0.544F, -0.4566F, 0.241F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false)
				.texOffs(85, 47).mirror().addBox(-0.544F, -0.4566F, -0.059F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false)
				.texOffs(73, 82).mirror().addBox(-0.494F, -0.5066F, -0.409F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.296F)).mirror(false), PartPose.offsetAndRotation(0.3322F, 0.239F, 0.2699F, -0.6254F, -0.0237F, 0.1433F));

		PartDefinition cube_r509 = rightFace.addOrReplaceChild("cube_r509", CubeListBuilder.create().texOffs(85, 27).mirror().addBox(-0.4442F, -0.3457F, 0.5033F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.353F)).mirror(false)
				.texOffs(15, 83).mirror().addBox(-0.544F, -0.3419F, 0.5081F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.353F)).mirror(false), PartPose.offsetAndRotation(0.3322F, 0.239F, 0.2699F, -0.4945F, -0.0237F, 0.1433F));

		PartDefinition cube_r510 = rightFace.addOrReplaceChild("cube_r510", CubeListBuilder.create().texOffs(14, 58).mirror().addBox(-0.4507F, -0.7015F, -0.7805F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F)).mirror(false)
				.texOffs(35, 56).mirror().addBox(-0.5505F, -0.6986F, -0.7752F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(0.3322F, 0.239F, 0.2699F, -0.8912F, -0.0111F, 0.1471F));

		PartDefinition cube_r511 = rightFace.addOrReplaceChild("cube_r511", CubeListBuilder.create().texOffs(82, 70).mirror().addBox(-0.5F, -0.6F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(0.3138F, -0.1911F, 0.9771F, 0.1518F, -0.2718F, -0.1559F));

		PartDefinition cube_r512 = rightFace.addOrReplaceChild("cube_r512", CubeListBuilder.create().texOffs(43, 60).mirror().addBox(-0.3505F, -0.708F, -0.2985F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false)
				.texOffs(56, 33).mirror().addBox(-0.3505F, -0.708F, 0.0955F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.0935F, -0.9114F, 1.3692F, 1.0963F, -0.1671F, 0.0531F));

		PartDefinition cube_r513 = rightFace.addOrReplaceChild("cube_r513", CubeListBuilder.create().texOffs(58, 82).mirror().addBox(-0.3505F, -0.1948F, 0.3145F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.0935F, -0.9114F, 1.3692F, 1.7944F, -0.1671F, 0.0531F));

		PartDefinition cube_r514 = rightFace.addOrReplaceChild("cube_r514", CubeListBuilder.create().texOffs(85, 44).mirror().addBox(-1.5832F, -2.546F, -1.7955F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false)
				.texOffs(72, 73).mirror().addBox(-1.5832F, -2.146F, -1.7955F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.1551F, -2.432F, 1.1903F, -1.3741F, 0.4742F, -0.0948F));

		PartDefinition cube_r515 = rightFace.addOrReplaceChild("cube_r515", CubeListBuilder.create().texOffs(67, 73).mirror().addBox(-1.0935F, 0.6356F, -2.1923F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.294F)).mirror(false), PartPose.offsetAndRotation(-0.1551F, -2.432F, 1.1903F, -2.8768F, 0.174F, -0.1545F));

		PartDefinition cube_r516 = rightFace.addOrReplaceChild("cube_r516", CubeListBuilder.create().texOffs(67, 17).mirror().addBox(-0.499F, -1.435F, -0.5269F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(0.6029F, -2.8079F, 2.1106F, 2.2715F, -0.1873F, -0.1918F));

		PartDefinition cube_r517 = rightFace.addOrReplaceChild("cube_r517", CubeListBuilder.create().texOffs(25, 67).mirror().addBox(-0.499F, -0.5277F, -0.6651F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.6029F, -2.8079F, 2.1106F, 1.9225F, -0.1873F, -0.1918F));

		PartDefinition cube_r518 = rightFace.addOrReplaceChild("cube_r518", CubeListBuilder.create().texOffs(67, 35).mirror().addBox(-0.499F, -0.7439F, -0.2056F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.6029F, -2.8079F, 2.1106F, 2.0097F, -0.1873F, -0.1918F));

		PartDefinition cube_r519 = rightFace.addOrReplaceChild("cube_r519", CubeListBuilder.create().texOffs(70, 32).mirror().addBox(-1.0935F, 0.0882F, 1.3168F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.293F)).mirror(false), PartPose.offsetAndRotation(-0.1551F, -2.432F, 1.1903F, 1.0938F, 0.174F, -0.1545F));

		PartDefinition cube_r520 = rightFace.addOrReplaceChild("cube_r520", CubeListBuilder.create().texOffs(71, 58).mirror().addBox(-0.6659F, -0.4895F, -1.2454F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.1551F, -2.432F, 1.1903F, -2.3038F, -0.0878F, -0.2855F));

		PartDefinition cube_r521 = rightFace.addOrReplaceChild("cube_r521", CubeListBuilder.create().texOffs(71, 39).mirror().addBox(-0.6659F, -0.36F, -1.6069F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.1551F, -2.432F, 1.1903F, -2.4434F, -0.0878F, -0.2855F));

		PartDefinition cube_r522 = rightFace.addOrReplaceChild("cube_r522", CubeListBuilder.create().texOffs(65, 70).mirror().addBox(-0.6659F, -0.2474F, -1.9723F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.1551F, -2.432F, 1.1903F, -2.5307F, -0.0878F, -0.2855F));

		PartDefinition cube_r523 = rightFace.addOrReplaceChild("cube_r523", CubeListBuilder.create().texOffs(30, 76).mirror().addBox(-1.0935F, 1.0871F, -0.0961F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false)
				.texOffs(76, 23).mirror().addBox(-1.0935F, 1.0871F, 0.2039F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.1551F, -2.432F, 1.1903F, 2.0974F, 0.174F, -0.1545F));

		PartDefinition cube_r524 = rightFace.addOrReplaceChild("cube_r524", CubeListBuilder.create().texOffs(31, 35).mirror().addBox(-0.6659F, -0.4461F, -0.9087F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.295F)).mirror(false), PartPose.offsetAndRotation(-0.1551F, -2.432F, 1.1903F, 0.96F, -0.0878F, -0.2855F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create(), PartPose.offsetAndRotation(0.6F, 1.255F, -0.974F, 1.3614F, 0.0F, 0.0F));

		PartDefinition cube_r525 = jaw.addOrReplaceChild("cube_r525", CubeListBuilder.create().texOffs(84, 24).mirror().addBox(-0.3588F, 0.1499F, 0.8046F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.0421F, -1.4353F, -0.5909F, -1.2741F, -0.192F, 0.0524F));

		PartDefinition cube_r526 = jaw.addOrReplaceChild("cube_r526", CubeListBuilder.create().texOffs(83, 73).mirror().addBox(-0.3573F, -0.6201F, 0.4707F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)).mirror(false), PartPose.offsetAndRotation(-2.0421F, -1.4353F, -0.5909F, -1.885F, -0.192F, 0.0524F));

		PartDefinition cube_r527 = jaw.addOrReplaceChild("cube_r527", CubeListBuilder.create().texOffs(5, 73).mirror().addBox(-0.3573F, -0.8291F, -0.4198F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.0421F, -1.4353F, -0.5909F, -2.2777F, -0.192F, 0.0524F));

		PartDefinition cube_r528 = jaw.addOrReplaceChild("cube_r528", CubeListBuilder.create().texOffs(83, 76).mirror().addBox(-0.3573F, 0.1909F, -0.9095F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-2.0421F, -1.4353F, -0.5909F, 2.6965F, -0.192F, 0.0524F));

		PartDefinition cube_r529 = jaw.addOrReplaceChild("cube_r529", CubeListBuilder.create().texOffs(85, 65).mirror().addBox(-0.3573F, -0.0764F, -0.2428F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-2.0421F, -1.4353F, -0.5909F, 2.0857F, -0.192F, 0.0524F));

		PartDefinition cube_r530 = jaw.addOrReplaceChild("cube_r530", CubeListBuilder.create().texOffs(78, 83).mirror().addBox(-0.3573F, -0.7377F, -0.8128F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-2.0421F, -1.4353F, -0.5909F, 0.8639F, -0.192F, 0.0524F));

		PartDefinition cube_r531 = jaw.addOrReplaceChild("cube_r531", CubeListBuilder.create().texOffs(70, 55).mirror().addBox(-0.3573F, 0.7454F, -0.8057F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-2.0421F, -1.4353F, -0.5909F, -0.6196F, -0.192F, 0.0524F));

		PartDefinition cube_r532 = jaw.addOrReplaceChild("cube_r532", CubeListBuilder.create().texOffs(68, 85).mirror().addBox(-0.3573F, 0.0266F, 1.6254F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.0421F, -1.4353F, -0.5909F, -2.0595F, -0.192F, 0.0524F));

		PartDefinition cube_r533 = jaw.addOrReplaceChild("cube_r533", CubeListBuilder.create().texOffs(30, 85).mirror().addBox(-0.3573F, -2.8702F, 0.6711F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-2.0421F, -1.4353F, -0.5909F, 2.9147F, -0.192F, 0.0524F));

		PartDefinition cube_r534 = jaw.addOrReplaceChild("cube_r534", CubeListBuilder.create().texOffs(85, 30).mirror().addBox(-0.3573F, -2.1082F, -2.0601F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.0421F, -1.4353F, -0.5909F, 1.9111F, -0.192F, 0.0524F));

		PartDefinition cube_r535 = jaw.addOrReplaceChild("cube_r535", CubeListBuilder.create().texOffs(22, 71).mirror().addBox(-0.3573F, 0.5293F, -1.7279F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.0421F, -1.4353F, -0.5909F, 0.6458F, -0.192F, 0.0524F));

		PartDefinition cube_r536 = jaw.addOrReplaceChild("cube_r536", CubeListBuilder.create().texOffs(10, 73).mirror().addBox(-0.3573F, -0.5012F, -2.5667F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-2.0421F, -1.4353F, -0.5909F, 1.2566F, -0.192F, 0.0524F));

		PartDefinition cube_r537 = jaw.addOrReplaceChild("cube_r537", CubeListBuilder.create().texOffs(0, 49).mirror().addBox(-0.6573F, 1.1267F, -1.0925F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-2.0421F, -1.4353F, -0.5909F, 0.1222F, -0.192F, 0.0524F));

		PartDefinition cube_r538 = jaw.addOrReplaceChild("cube_r538", CubeListBuilder.create().texOffs(32, 73).mirror().addBox(-0.3573F, -3.1168F, 1.1474F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.0421F, -1.4353F, -0.5909F, 2.7402F, -0.192F, 0.0524F));

		PartDefinition cube_r539 = jaw.addOrReplaceChild("cube_r539", CubeListBuilder.create().texOffs(71, 23).mirror().addBox(-0.3573F, 2.0094F, 2.2075F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-2.0421F, -1.4353F, -0.5909F, -2.0159F, -0.192F, 0.0524F));

		PartDefinition cube_r540 = jaw.addOrReplaceChild("cube_r540", CubeListBuilder.create().texOffs(35, 70).mirror().addBox(-0.3573F, 2.877F, -3.0767F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false)
				.texOffs(40, 70).mirror().addBox(-0.3573F, 2.7771F, -3.0767F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-2.0421F, -1.4353F, -0.5909F, -0.7069F, -0.192F, 0.0524F));

		PartDefinition cube_r541 = jaw.addOrReplaceChild("cube_r541", CubeListBuilder.create().texOffs(15, 74).mirror().addBox(-0.3573F, -2.1681F, 1.5008F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false)
				.texOffs(20, 74).mirror().addBox(-0.3573F, -2.1681F, 2.5008F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-2.0421F, -1.4353F, -0.5909F, 3.002F, -0.192F, 0.0524F));

		PartDefinition cube_r542 = jaw.addOrReplaceChild("cube_r542", CubeListBuilder.create().texOffs(83, 79).mirror().addBox(-0.3573F, -0.8648F, -4.9476F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-2.0421F, -1.4353F, -0.5909F, 0.1658F, -0.192F, 0.0524F));

		PartDefinition cube_r543 = jaw.addOrReplaceChild("cube_r543", CubeListBuilder.create().texOffs(74, 20).mirror().addBox(-0.3573F, -1.6681F, 1.3008F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-2.0421F, -1.2353F, -0.5909F, 3.002F, -0.192F, 0.0524F));

		PartDefinition cube_r544 = jaw.addOrReplaceChild("cube_r544", CubeListBuilder.create().texOffs(37, 73).mirror().addBox(-0.3573F, -1.8403F, 1.9891F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-2.0421F, -1.2353F, -0.5909F, 2.9147F, -0.192F, 0.0524F));

		PartDefinition cube_r545 = jaw.addOrReplaceChild("cube_r545", CubeListBuilder.create().texOffs(42, 73).mirror().addBox(-0.3573F, -2.3461F, 2.4292F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-2.0421F, -1.2353F, -0.5909F, 2.6965F, -0.192F, 0.0524F));

		PartDefinition cube_r546 = jaw.addOrReplaceChild("cube_r546", CubeListBuilder.create().texOffs(47, 73).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-1.1248F, -1.0397F, -4.6622F, 1.6493F, -0.192F, 0.0524F));

		PartDefinition cube_r547 = jaw.addOrReplaceChild("cube_r547", CubeListBuilder.create().texOffs(68, 76).mirror().addBox(-0.4329F, -0.3064F, -0.3762F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(77, 15).mirror().addBox(-0.4329F, -0.3064F, -0.6762F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-1.1786F, -1.1809F, -5.0312F, -1.7588F, 0.1554F, 2.961F));

		PartDefinition cube_r548 = jaw.addOrReplaceChild("cube_r548", CubeListBuilder.create().texOffs(73, 76).mirror().addBox(-0.4829F, -0.2565F, -0.0262F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false)
				.texOffs(83, 82).mirror().addBox(-0.3831F, -0.2596F, -0.0314F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(-1.1536F, -1.1809F, -5.0312F, -1.7347F, 0.0534F, 2.9112F));

		PartDefinition cube_r549 = jaw.addOrReplaceChild("cube_r549", CubeListBuilder.create().texOffs(52, 73).mirror().addBox(-0.4329F, -0.5466F, -0.142F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-1.1536F, -1.1809F, -5.0312F, -2.1274F, 0.0534F, 2.9112F));

		PartDefinition cube_r550 = jaw.addOrReplaceChild("cube_r550", CubeListBuilder.create().texOffs(74, 26).mirror().addBox(-0.4836F, -0.174F, 0.2109F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false)
				.texOffs(50, 76).mirror().addBox(-0.3838F, -0.1772F, 0.2057F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(-1.1536F, -1.1809F, -5.0312F, -1.595F, 0.0466F, 2.9162F));

		PartDefinition cube_r551 = jaw.addOrReplaceChild("cube_r551", CubeListBuilder.create().texOffs(15, 77).mirror().addBox(-0.4836F, -0.0657F, 0.4414F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false)
				.texOffs(84, 6).mirror().addBox(-0.3838F, -0.0695F, 0.4366F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(-1.1536F, -1.1809F, -5.0312F, -1.4641F, 0.0466F, 2.9162F));

		PartDefinition cube_r552 = jaw.addOrReplaceChild("cube_r552", CubeListBuilder.create().texOffs(18, 50).mirror().addBox(-0.4876F, -0.5899F, -0.6906F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F)).mirror(false)
				.texOffs(25, 52).mirror().addBox(-0.3878F, -0.5928F, -0.6959F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(-1.1536F, -1.1809F, -5.0312F, -2.001F, 0.0625F, 2.9015F));

		PartDefinition cube_r553 = jaw.addOrReplaceChild("cube_r553", CubeListBuilder.create().texOffs(71, 65).mirror().addBox(-0.4329F, -0.5466F, -0.542F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-1.1786F, -1.1809F, -5.0312F, -2.1515F, 0.1554F, 2.961F));

		PartDefinition cube_r554 = jaw.addOrReplaceChild("cube_r554", CubeListBuilder.create().texOffs(35, 85).mirror().addBox(-0.35F, -0.6F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.9682F, -1.4398F, -5.2592F, 0.1561F, 0.069F, 0.0476F));

		PartDefinition cube_r555 = jaw.addOrReplaceChild("cube_r555", CubeListBuilder.create().texOffs(83, 79).mirror().addBox(0.0F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-1.475F, -0.9481F, -5.5083F, 0.1631F, 0.0663F, 0.0952F));

		PartDefinition cube_r556 = jaw.addOrReplaceChild("cube_r556", CubeListBuilder.create().texOffs(10, 73).addBox(-0.6427F, -0.5012F, -2.5667F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.8421F, -1.4353F, -0.5909F, 1.2566F, 0.192F, -0.0524F));

		PartDefinition cube_r557 = jaw.addOrReplaceChild("cube_r557", CubeListBuilder.create().texOffs(0, 49).addBox(-0.3427F, 1.1267F, -1.0925F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.8421F, -1.4353F, -0.5909F, 0.1222F, 0.192F, -0.0524F));

		PartDefinition cube_r558 = jaw.addOrReplaceChild("cube_r558", CubeListBuilder.create().texOffs(22, 71).addBox(-0.6427F, 0.5293F, -1.7279F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8421F, -1.4353F, -0.5909F, 0.6458F, 0.192F, -0.0524F));

		PartDefinition cube_r559 = jaw.addOrReplaceChild("cube_r559", CubeListBuilder.create().texOffs(85, 30).addBox(-0.6427F, -2.1082F, -2.0601F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8421F, -1.4353F, -0.5909F, 1.9111F, 0.192F, -0.0524F));

		PartDefinition cube_r560 = jaw.addOrReplaceChild("cube_r560", CubeListBuilder.create().texOffs(40, 70).addBox(-0.6427F, 2.7771F, -3.0767F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(35, 70).addBox(-0.6427F, 2.877F, -3.0767F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.8421F, -1.4353F, -0.5909F, -0.7069F, 0.192F, -0.0524F));

		PartDefinition cube_r561 = jaw.addOrReplaceChild("cube_r561", CubeListBuilder.create().texOffs(77, 15).addBox(-0.5671F, -0.3064F, -0.6762F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(68, 76).addBox(-0.5671F, -0.3064F, -0.3762F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.0213F, -1.1809F, -5.0312F, -1.7588F, -0.1554F, -2.961F));

		PartDefinition cube_r562 = jaw.addOrReplaceChild("cube_r562", CubeListBuilder.create().texOffs(73, 76).addBox(-0.5171F, -0.2565F, -0.0262F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F))
				.texOffs(83, 82).addBox(-0.6169F, -0.2596F, -0.0314F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0464F, -1.1809F, -5.0312F, -1.7347F, -0.0534F, -2.9112F));

		PartDefinition cube_r563 = jaw.addOrReplaceChild("cube_r563", CubeListBuilder.create().texOffs(52, 73).addBox(-0.5671F, -0.5466F, -0.142F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.0464F, -1.1809F, -5.0312F, -2.1274F, -0.0534F, -2.9112F));

		PartDefinition cube_r564 = jaw.addOrReplaceChild("cube_r564", CubeListBuilder.create().texOffs(74, 26).addBox(-0.5164F, -0.174F, 0.2109F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F))
				.texOffs(50, 76).addBox(-0.6162F, -0.1772F, 0.2057F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0464F, -1.1809F, -5.0312F, -1.595F, -0.0466F, -2.9162F));

		PartDefinition cube_r565 = jaw.addOrReplaceChild("cube_r565", CubeListBuilder.create().texOffs(15, 77).addBox(-0.5164F, -0.0657F, 0.4414F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F))
				.texOffs(84, 6).addBox(-0.6162F, -0.0695F, 0.4366F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0464F, -1.1809F, -5.0312F, -1.4641F, -0.0466F, -2.9162F));

		PartDefinition cube_r566 = jaw.addOrReplaceChild("cube_r566", CubeListBuilder.create().texOffs(18, 50).addBox(-0.5124F, -0.5899F, -0.6906F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F))
				.texOffs(25, 52).addBox(-0.6122F, -0.5928F, -0.6959F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0464F, -1.1809F, -5.0312F, -2.001F, -0.0625F, -2.9015F));

		PartDefinition cube_r567 = jaw.addOrReplaceChild("cube_r567", CubeListBuilder.create().texOffs(71, 65).addBox(-0.5671F, -0.5466F, -0.542F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.0213F, -1.1809F, -5.0312F, -2.1515F, -0.1554F, -2.961F));

		PartDefinition cube_r568 = jaw.addOrReplaceChild("cube_r568", CubeListBuilder.create().texOffs(35, 85).addBox(-0.65F, -0.6F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.2318F, -1.4398F, -5.2592F, 0.1561F, -0.069F, -0.0476F));

		PartDefinition cube_r569 = jaw.addOrReplaceChild("cube_r569", CubeListBuilder.create().texOffs(83, 79).addBox(-1.0F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.275F, -0.9481F, -5.5083F, 0.1631F, -0.0663F, -0.0952F));

		PartDefinition cube_r570 = jaw.addOrReplaceChild("cube_r570", CubeListBuilder.create().texOffs(83, 79).addBox(-0.6427F, -0.8648F, -4.9476F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.8421F, -1.4353F, -0.5909F, 0.1658F, 0.192F, -0.0524F));

		PartDefinition cube_r571 = jaw.addOrReplaceChild("cube_r571", CubeListBuilder.create().texOffs(71, 23).addBox(-0.6427F, 2.0094F, 2.2075F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.8421F, -1.4353F, -0.5909F, -2.0159F, 0.192F, -0.0524F));

		PartDefinition cube_r572 = jaw.addOrReplaceChild("cube_r572", CubeListBuilder.create().texOffs(20, 74).addBox(-0.6427F, -2.1681F, 2.5008F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F))
				.texOffs(15, 74).addBox(-0.6427F, -2.1681F, 1.5008F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.8421F, -1.4353F, -0.5909F, 3.002F, 0.192F, -0.0524F));

		PartDefinition cube_r573 = jaw.addOrReplaceChild("cube_r573", CubeListBuilder.create().texOffs(47, 73).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0752F, -1.0397F, -4.6622F, 1.6493F, 0.192F, -0.0524F));

		PartDefinition cube_r574 = jaw.addOrReplaceChild("cube_r574", CubeListBuilder.create().texOffs(42, 73).addBox(-0.6427F, -2.3461F, 2.4292F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.8421F, -1.2353F, -0.5909F, 2.6965F, 0.192F, -0.0524F));

		PartDefinition cube_r575 = jaw.addOrReplaceChild("cube_r575", CubeListBuilder.create().texOffs(37, 73).addBox(-0.6427F, -1.8403F, 1.9891F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.8421F, -1.2353F, -0.5909F, 2.9147F, 0.192F, -0.0524F));

		PartDefinition cube_r576 = jaw.addOrReplaceChild("cube_r576", CubeListBuilder.create().texOffs(74, 20).addBox(-0.6427F, -1.6681F, 1.3008F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.8421F, -1.2353F, -0.5909F, 3.002F, 0.192F, -0.0524F));

		PartDefinition cube_r577 = jaw.addOrReplaceChild("cube_r577", CubeListBuilder.create().texOffs(32, 73).addBox(-0.6427F, -3.1168F, 1.1474F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8421F, -1.4353F, -0.5909F, 2.7402F, 0.192F, -0.0524F));

		PartDefinition cube_r578 = jaw.addOrReplaceChild("cube_r578", CubeListBuilder.create().texOffs(30, 85).addBox(-0.6427F, -2.8702F, 0.6711F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.8421F, -1.4353F, -0.5909F, 2.9147F, 0.192F, -0.0524F));

		PartDefinition cube_r579 = jaw.addOrReplaceChild("cube_r579", CubeListBuilder.create().texOffs(68, 85).addBox(-0.6427F, 0.0266F, 1.6254F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8421F, -1.4353F, -0.5909F, -2.0595F, 0.192F, -0.0524F));

		PartDefinition cube_r580 = jaw.addOrReplaceChild("cube_r580", CubeListBuilder.create().texOffs(70, 55).addBox(-0.6427F, 0.7454F, -0.8057F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.8421F, -1.4353F, -0.5909F, -0.6196F, 0.192F, -0.0524F));

		PartDefinition cube_r581 = jaw.addOrReplaceChild("cube_r581", CubeListBuilder.create().texOffs(78, 83).addBox(-0.6427F, -0.7377F, -0.8128F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.8421F, -1.4353F, -0.5909F, 0.8639F, 0.192F, -0.0524F));

		PartDefinition cube_r582 = jaw.addOrReplaceChild("cube_r582", CubeListBuilder.create().texOffs(85, 65).addBox(-0.6427F, -0.0764F, -0.2428F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.8421F, -1.4353F, -0.5909F, 2.0857F, 0.192F, -0.0524F));

		PartDefinition cube_r583 = jaw.addOrReplaceChild("cube_r583", CubeListBuilder.create().texOffs(83, 76).addBox(-0.6427F, 0.1909F, -0.9095F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.8421F, -1.4353F, -0.5909F, 2.6965F, 0.192F, -0.0524F));

		PartDefinition cube_r584 = jaw.addOrReplaceChild("cube_r584", CubeListBuilder.create().texOffs(5, 73).addBox(-0.6427F, -0.8291F, -0.4198F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8421F, -1.4353F, -0.5909F, -2.2777F, 0.192F, -0.0524F));

		PartDefinition cube_r585 = jaw.addOrReplaceChild("cube_r585", CubeListBuilder.create().texOffs(83, 73).addBox(-0.6427F, -0.6201F, 0.4707F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.8421F, -1.4353F, -0.5909F, -1.885F, 0.192F, -0.0524F));

		PartDefinition cube_r586 = jaw.addOrReplaceChild("cube_r586", CubeListBuilder.create().texOffs(84, 24).addBox(-0.6412F, 0.1499F, 0.8046F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8421F, -1.4353F, -0.5909F, -1.2741F, 0.192F, -0.0524F));

		PartDefinition bone = neck2.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 96, 96);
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