package fossils.fossils.client.blockentity.model.rusingoryx;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class RusingoryxFossilModel extends SkullModelBase {
	private final ModelPart fossil;
	private final ModelPart hips;
	private final ModelPart bone2;
	private final ModelPart bone4;
	private final ModelPart leftLeg6;
	private final ModelPart leftLeg7;
	private final ModelPart leftLeg8;
	private final ModelPart leftLeg9;
	private final ModelPart leftLeg10;
	private final ModelPart rightLeg6;
	private final ModelPart rightLeg7;
	private final ModelPart rightLeg8;
	private final ModelPart rightLeg9;
	private final ModelPart rightLeg10;
	private final ModelPart body2;
	private final ModelPart body;
	private final ModelPart chest;
	private final ModelPart bone;
	private final ModelPart bone3;
	private final ModelPart leftarm;
	private final ModelPart leftarm2;
	private final ModelPart leftArm3;
	private final ModelPart leftArm4;
	private final ModelPart rightarm;
	private final ModelPart rightarm2;
	private final ModelPart rightArm3;
	private final ModelPart rightArm4;
	private final ModelPart neck3;
	private final ModelPart neck2;
	private final ModelPart neck;
	private final ModelPart neck4;
	private final ModelPart head;
	private final ModelPart leftFace;
	private final ModelPart rightFace;
	private final ModelPart leftHorn;
	private final ModelPart rightHorn;
	private final ModelPart jaw;
	private final ModelPart tail;
	private final ModelPart tail2;
	private final ModelPart tail3;
	private final ModelPart tail4;

	public RusingoryxFossilModel(ModelPart root) {
		this.fossil = root.getChild("fossil");
		this.hips = this.fossil.getChild("hips");
		this.bone2 = this.hips.getChild("bone2");
		this.bone4 = this.hips.getChild("bone4");
		this.leftLeg6 = this.hips.getChild("leftLeg6");
		this.leftLeg7 = this.leftLeg6.getChild("leftLeg7");
		this.leftLeg8 = this.leftLeg7.getChild("leftLeg8");
		this.leftLeg9 = this.leftLeg8.getChild("leftLeg9");
		this.leftLeg10 = this.leftLeg9.getChild("leftLeg10");
		this.rightLeg6 = this.hips.getChild("rightLeg6");
		this.rightLeg7 = this.rightLeg6.getChild("rightLeg7");
		this.rightLeg8 = this.rightLeg7.getChild("rightLeg8");
		this.rightLeg9 = this.rightLeg8.getChild("rightLeg9");
		this.rightLeg10 = this.rightLeg9.getChild("rightLeg10");
		this.body2 = this.hips.getChild("body2");
		this.body = this.body2.getChild("body");
		this.chest = this.body.getChild("chest");
		this.bone = this.chest.getChild("bone");
		this.bone3 = this.chest.getChild("bone3");
		this.leftarm = this.chest.getChild("leftarm");
		this.leftarm2 = this.leftarm.getChild("leftarm2");
		this.leftArm3 = this.leftarm2.getChild("leftArm3");
		this.leftArm4 = this.leftArm3.getChild("leftArm4");
		this.rightarm = this.chest.getChild("rightarm");
		this.rightarm2 = this.rightarm.getChild("rightarm2");
		this.rightArm3 = this.rightarm2.getChild("rightArm3");
		this.rightArm4 = this.rightArm3.getChild("rightArm4");
		this.neck3 = this.chest.getChild("neck3");
		this.neck2 = this.neck3.getChild("neck2");
		this.neck = this.neck2.getChild("neck");
		this.neck4 = this.neck.getChild("neck4");
		this.head = this.neck4.getChild("head");
		this.leftFace = this.head.getChild("leftFace");
		this.rightFace = this.head.getChild("rightFace");
		this.leftHorn = this.head.getChild("leftHorn");
		this.rightHorn = this.head.getChild("rightHorn");
		this.jaw = this.head.getChild("jaw");
		this.tail = this.hips.getChild("tail");
		this.tail2 = this.tail.getChild("tail2");
		this.tail3 = this.tail2.getChild("tail3");
		this.tail4 = this.tail3.getChild("tail4");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition fossil = partdefinition.addOrReplaceChild("fossil", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition hips = fossil.addOrReplaceChild("hips", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -31.7925F, 11.909F, -0.4451F, 0.0F, 0.0F));

		PartDefinition cube_r1 = hips.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(61, 24).addBox(0.0F, -1.1F, -2.5F, 0.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.52F, 0.2575F, -0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r2 = hips.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(30, 70).addBox(0.0F, -1.7201F, -1.0189F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.7434F, -2.3032F, 0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r3 = hips.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(52, 38).mirror().addBox(-0.8F, 0.3F, -0.1F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.6233F, -3.2027F, -0.0749F, -0.2093F, -0.0028F));

		PartDefinition cube_r4 = hips.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(52, 38).addBox(-0.2F, 0.3F, -0.1F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.6233F, -3.2027F, -0.0749F, 0.2093F, 0.0028F));

		PartDefinition cube_r5 = hips.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(11, 37).addBox(-0.5F, -0.6F, -1.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, 3.9732F, 0.8867F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r6 = hips.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(34, 6).addBox(-0.5F, -0.2F, 1.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, -0.7F, -4.3F, -0.0698F, 0.0F, 0.0F));

		PartDefinition bone2 = hips.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.676F, 1.4575F, -0.9705F, 0.0F, 0.1745F, 0.0F));

		PartDefinition cube_r7 = bone2.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(101, 67).addBox(-0.6163F, -0.3979F, -0.6639F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.1317F, -0.6369F, -0.5667F, -0.0966F, -0.0684F, 0.5622F));

		PartDefinition cube_r8 = bone2.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(106, 95).addBox(-0.5046F, 0.8868F, -0.7915F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.7987F, -1.1474F, -2.3439F, -1.3947F, -0.785F, 0.0156F));

		PartDefinition cube_r9 = bone2.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(7, 86).addBox(-0.5046F, 0.2307F, -2.0676F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.012F))
				.texOffs(94, 3).addBox(-0.5046F, -0.7693F, -0.0676F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.002F)), PartPose.offsetAndRotation(0.7987F, -1.1474F, -2.3439F, -0.3039F, -0.785F, 0.0156F));

		PartDefinition cube_r10 = bone2.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(12, 78).addBox(-0.5046F, 0.5184F, -0.2332F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.7987F, -1.1474F, -2.3439F, 0.5251F, -0.785F, 0.0156F));

		PartDefinition cube_r11 = bone2.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(75, 85).addBox(-0.5046F, -1.2696F, -1.7014F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7987F, -1.1474F, -2.3439F, -1.3075F, -0.785F, 0.0156F));

		PartDefinition cube_r12 = bone2.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(97, 106).addBox(-0.5046F, -1.3108F, -1.1459F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F))
				.texOffs(68, 85).addBox(-0.5046F, -0.3108F, -1.1459F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.7987F, -1.1474F, -2.3439F, -0.8711F, -0.785F, 0.0156F));

		PartDefinition cube_r13 = bone2.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(61, 82).addBox(-0.9362F, -1.6379F, -0.6746F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.7987F, -1.1474F, -2.3439F, -0.9746F, -0.3927F, 0.0859F));

		PartDefinition cube_r14 = bone2.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(77, 104).addBox(-1.0003F, -1.209F, 0.8542F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.7987F, -1.1474F, -2.3439F, -0.7942F, -0.3468F, 0.0909F));

		PartDefinition cube_r15 = bone2.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(78, 40).addBox(-1.2634F, -2.2921F, -0.5584F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1317F, 2.3631F, 0.4333F, -1.3985F, -0.1475F, 0.8456F));

		PartDefinition cube_r16 = bone2.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(33, 52).addBox(-0.7742F, -0.4881F, -0.0125F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.1317F, -0.4369F, -1.0667F, -0.2038F, 0.5593F, 1.3117F));

		PartDefinition cube_r17 = bone2.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(58, 11).addBox(-0.5F, -0.3F, -2.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.0653F, 0.9273F, 0.1453F, -0.3149F, 0.5021F, 1.2825F));

		PartDefinition cube_r18 = bone2.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(78, 13).addBox(-0.7309F, -0.6865F, 0.0549F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.1317F, 2.3631F, 0.4333F, -0.1292F, -0.4304F, 0.5539F));

		PartDefinition cube_r19 = bone2.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(24, 84).addBox(-0.5F, -0.5F, -1.6F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.333F, 1.8708F, 3.8951F, -2.2504F, -0.3819F, 1.3843F));

		PartDefinition cube_r20 = bone2.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(41, 34).addBox(-0.7623F, 0.0586F, 0.1043F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.1317F, 2.3631F, 0.4333F, -0.3034F, -0.2263F, 1.1755F));

		PartDefinition cube_r21 = bone2.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(82, 104).addBox(-0.476F, -3.1169F, 3.1456F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1317F, 2.3631F, 0.4333F, -0.3935F, -0.2038F, 0.7854F));

		PartDefinition cube_r22 = bone2.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(52, 33).addBox(-0.5F, -0.7F, -1.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.222F, 1.4295F, 1.531F, 0.1927F, -0.0448F, 0.3433F));

		PartDefinition cube_r23 = bone2.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(40, 78).addBox(-1.9841F, -1.5411F, 2.0623F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1317F, 2.3631F, 0.4333F, 0.0811F, 0.2426F, 0.5794F));

		PartDefinition bone4 = hips.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.676F, 1.4575F, -0.9705F, 0.0F, -0.1745F, 0.0F));

		PartDefinition cube_r24 = bone4.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(101, 67).mirror().addBox(-0.3837F, -0.3979F, -0.6639F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(0.1317F, -0.6369F, -0.5667F, -0.0966F, 0.0684F, -0.5622F));

		PartDefinition cube_r25 = bone4.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(106, 95).mirror().addBox(-0.4954F, 0.8868F, -0.7915F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.7987F, -1.1474F, -2.3439F, -1.3947F, 0.785F, -0.0156F));

		PartDefinition cube_r26 = bone4.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(7, 86).mirror().addBox(-0.4954F, 0.2307F, -2.0676F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.012F)).mirror(false)
				.texOffs(94, 3).mirror().addBox(-0.4954F, -0.7693F, -0.0676F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.002F)).mirror(false), PartPose.offsetAndRotation(-0.7987F, -1.1474F, -2.3439F, -0.3039F, 0.785F, -0.0156F));

		PartDefinition cube_r27 = bone4.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(12, 78).mirror().addBox(-0.4954F, 0.5184F, -0.2332F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.7987F, -1.1474F, -2.3439F, 0.5251F, 0.785F, -0.0156F));

		PartDefinition cube_r28 = bone4.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(75, 85).mirror().addBox(-0.4954F, -1.2696F, -1.7014F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.7987F, -1.1474F, -2.3439F, -1.3075F, 0.785F, -0.0156F));

		PartDefinition cube_r29 = bone4.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(97, 106).mirror().addBox(-0.4954F, -1.3108F, -1.1459F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false)
				.texOffs(68, 85).mirror().addBox(-0.4954F, -0.3108F, -1.1459F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-0.7987F, -1.1474F, -2.3439F, -0.8711F, 0.785F, -0.0156F));

		PartDefinition cube_r30 = bone4.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(61, 82).mirror().addBox(-0.0638F, -1.6379F, -0.6746F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.7987F, -1.1474F, -2.3439F, -0.9746F, 0.3927F, -0.0859F));

		PartDefinition cube_r31 = bone4.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(77, 104).mirror().addBox(0.0003F, -1.209F, 0.8542F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(-0.7987F, -1.1474F, -2.3439F, -0.7942F, 0.3468F, -0.0909F));

		PartDefinition cube_r32 = bone4.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(78, 40).mirror().addBox(0.2634F, -2.2921F, -0.5584F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1317F, 2.3631F, 0.4333F, -1.3985F, 0.1475F, -0.8456F));

		PartDefinition cube_r33 = bone4.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(33, 52).mirror().addBox(-0.2258F, -0.4881F, -0.0125F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(0.1317F, -0.4369F, -1.0667F, -0.2038F, -0.5593F, -1.3117F));

		PartDefinition cube_r34 = bone4.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(58, 11).mirror().addBox(-0.5F, -0.3F, -2.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(0.0653F, 0.9273F, 0.1453F, -0.3149F, -0.5021F, -1.2825F));

		PartDefinition cube_r35 = bone4.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(78, 13).mirror().addBox(-0.2691F, -0.6865F, 0.0549F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(0.1317F, 2.3631F, 0.4333F, -0.1292F, 0.4304F, -0.5539F));

		PartDefinition cube_r36 = bone4.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(24, 84).mirror().addBox(-0.5F, -0.5F, -1.6F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.333F, 1.8708F, 3.8951F, -2.2504F, 0.3819F, -1.3843F));

		PartDefinition cube_r37 = bone4.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(41, 34).mirror().addBox(-0.2377F, 0.0586F, 0.1043F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(0.1317F, 2.3631F, 0.4333F, -0.3034F, 0.2263F, -1.1755F));

		PartDefinition cube_r38 = bone4.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(82, 104).mirror().addBox(-0.524F, -3.1169F, 3.1456F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1317F, 2.3631F, 0.4333F, -0.3935F, 0.2038F, -0.7854F));

		PartDefinition cube_r39 = bone4.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(52, 33).mirror().addBox(-0.5F, -0.7F, -1.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(0.222F, 1.4295F, 1.531F, 0.1927F, 0.0448F, -0.3433F));

		PartDefinition cube_r40 = bone4.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(40, 78).mirror().addBox(0.9841F, -1.5411F, 2.0623F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.1317F, 2.3631F, 0.4333F, 0.0811F, -0.2426F, -0.5794F));

		PartDefinition leftLeg6 = hips.addOrReplaceChild("leftLeg6", CubeListBuilder.create(), PartPose.offsetAndRotation(3.3F, 2.6622F, 0.1844F, -0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r41 = leftLeg6.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(68, 24).addBox(-1.0F, -2.8884F, -0.784F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.2272F, -0.1974F, -0.2793F, 0.0F, 0.0F));

		PartDefinition cube_r42 = leftLeg6.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(77, 20).addBox(-1.0F, -0.6047F, -0.4174F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 0.4255F, -0.7647F, 0.384F, 0.0F, 0.0F));

		PartDefinition cube_r43 = leftLeg6.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(81, 92).addBox(-1.0F, -0.0025F, -0.0278F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.5F, 5.132F, -1.2719F, 0.2705F, 0.0F, 0.0F));

		PartDefinition cube_r44 = leftLeg6.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(69, 97).addBox(-1.0F, -0.0025F, -0.0278F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.5F, 5.132F, -1.2719F, -0.1396F, 0.0F, 0.0F));

		PartDefinition cube_r45 = leftLeg6.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(97, 54).addBox(-1.0F, -0.0026F, -0.0104F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.5F, 3.132F, -1.1969F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r46 = leftLeg6.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(54, 86).addBox(-1.0F, -0.6026F, -1.4104F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.5F, 0.9959F, 0.58F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r47 = leftLeg6.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(40, 82).addBox(-0.5F, -0.5F, -1.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 8.3397F, -1.8032F, -0.9425F, 0.0F, 0.0F));

		PartDefinition cube_r48 = leftLeg6.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(87, 4).addBox(-1.0F, -1.2F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.005F))
				.texOffs(86, 52).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.0F, 8.2266F, -1.1535F, 0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r49 = leftLeg6.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(5, 77).addBox(-1.5F, -2.0731F, -0.2303F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.5F, 8.3963F, -0.9815F, -0.4712F, 0.0F, 0.0F));

		PartDefinition cube_r50 = leftLeg6.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(60, 16).addBox(-1.5F, -0.8994F, -1.3845F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.5F, 7.5963F, 0.9185F, 1.2741F, 0.0F, 0.0F));

		PartDefinition cube_r51 = leftLeg6.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(43, 30).addBox(-1.5F, -0.3815F, -1.7559F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 7.1785F, 0.9484F, -0.5411F, 0.0F, 0.0F));

		PartDefinition leftLeg7 = leftLeg6.addOrReplaceChild("leftLeg7", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 8.7956F, 0.9958F, 1.6144F, 0.0F, 0.0F));

		PartDefinition cube_r52 = leftLeg7.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(77, 32).addBox(-1.0F, -0.1F, -0.3F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 0.204F, -0.4567F, 1.021F, 0.0F, 0.0F));

		PartDefinition cube_r53 = leftLeg7.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(60, 56).addBox(-1.0F, 0.0266F, -0.0417F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, 0.2226F, -0.5904F, -0.2443F, 0.0F, 0.0F));

		PartDefinition cube_r54 = leftLeg7.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(44, 40).addBox(-0.5F, -0.0023F, 0.8395F, 1.0F, 9.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, 0.2226F, -0.5904F, -0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r55 = leftLeg7.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(81, 97).addBox(-0.5F, 0.9297F, -0.0545F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 0.2226F, -0.5904F, -0.2705F, 0.0F, 0.0F));

		PartDefinition leftLeg8 = leftLeg7.addOrReplaceChild("leftLeg8", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 9.1972F, -4.8144F, -1.4486F, 0.0F, 0.0F));

		PartDefinition cube_r56 = leftLeg8.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(0, 74).addBox(-0.5F, -1.9F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.023F)), PartPose.offsetAndRotation(0.0F, -0.6035F, 0.6098F, -0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r57 = leftLeg8.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(72, 49).addBox(-1.0F, -4.0136F, -1.1894F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.02F)), PartPose.offsetAndRotation(0.5F, 1.4236F, 0.4388F, -0.2269F, 0.0F, 0.0F));

		PartDefinition cube_r58 = leftLeg8.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(9, 43).addBox(-1.0F, -0.1857F, -1.0115F, 1.0F, 9.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.5F, -0.1764F, 0.3388F, -0.0349F, 0.0F, 0.0F));

		PartDefinition leftLeg9 = leftLeg8.addOrReplaceChild("leftLeg9", CubeListBuilder.create().texOffs(22, 40).addBox(-0.6F, -0.1858F, -3.7932F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1F, 8.4558F, -0.696F, 1.3788F, 0.0F, 0.0F));

		PartDefinition cube_r59 = leftLeg9.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(34, 100).addBox(6.6299F, -0.5F, 1.002F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-7.6F, 1.318F, -0.2551F, 0.703F, 0.1068F, 0.0901F));

		PartDefinition cube_r60 = leftLeg9.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(50, 106).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2F, 1.318F, -0.2551F, 0.703F, -0.1068F, -0.0901F));

		PartDefinition leftLeg10 = leftLeg9.addOrReplaceChild("leftLeg10", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4F, 1.2739F, -5.4395F, 0.7418F, 0.0F, 0.0F));

		PartDefinition cube_r61 = leftLeg10.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(70, 32).addBox(8.0002F, 0.2042F, 1.1492F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.152F)), PartPose.offsetAndRotation(-9.7F, -0.2104F, 1.5647F, -0.8405F, 0.0929F, -0.2451F));

		PartDefinition cube_r62 = leftLeg10.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(70, 20).addBox(8.0002F, -0.2275F, 1.2852F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-9.7F, -0.2104F, 1.5647F, -1.1546F, 0.0929F, -0.2451F));

		PartDefinition cube_r63 = leftLeg10.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(12, 74).addBox(-0.5F, -0.6306F, -0.97F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.152F)), PartPose.offsetAndRotation(-0.1F, -0.2104F, 1.5647F, -0.8405F, -0.0929F, 0.2451F));

		PartDefinition cube_r64 = leftLeg10.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(75, 0).addBox(-0.5F, -0.3665F, -0.9882F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.1F, -0.2104F, 1.5647F, -1.1546F, -0.0929F, 0.2451F));

		PartDefinition rightLeg6 = hips.addOrReplaceChild("rightLeg6", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.3F, 2.6622F, 0.1844F, -0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r65 = rightLeg6.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(68, 64).addBox(-1.0F, -2.8884F, -0.784F, 2.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.2272F, -0.1974F, -0.2793F, 0.0F, 0.0F));

		PartDefinition cube_r66 = rightLeg6.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(77, 49).addBox(-1.0F, -0.6047F, -0.4174F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 0.4255F, -0.7647F, 0.384F, 0.0F, 0.0F));

		PartDefinition cube_r67 = rightLeg6.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(86, 92).addBox(0.0F, -0.0025F, -0.0278F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.5F, 5.132F, -1.2719F, 0.2705F, 0.0F, 0.0F));

		PartDefinition cube_r68 = rightLeg6.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(97, 87).addBox(0.0F, -0.0025F, -0.0278F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.5F, 5.132F, -1.2719F, -0.1396F, 0.0F, 0.0F));

		PartDefinition cube_r69 = rightLeg6.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(86, 97).addBox(0.0F, -0.0026F, -0.0104F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.5F, 3.132F, -1.1969F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r70 = rightLeg6.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(59, 86).addBox(0.0F, -0.6026F, -1.4104F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.5F, 0.9959F, 0.58F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r71 = rightLeg6.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(54, 82).addBox(-0.5F, -0.5F, -1.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.0F, 8.3397F, -1.8032F, -0.9425F, 0.0F, 0.0F));

		PartDefinition cube_r72 = rightLeg6.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(87, 16).addBox(-1.0F, -1.2F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.005F))
				.texOffs(87, 7).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.0F, 8.2266F, -1.1535F, 0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r73 = rightLeg6.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(77, 45).addBox(-0.5F, -2.0731F, -0.2303F, 2.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.5F, 8.3963F, -0.9815F, -0.4712F, 0.0F, 0.0F));

		PartDefinition cube_r74 = rightLeg6.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(0, 61).addBox(-0.5F, -0.8994F, -1.3845F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.5F, 7.5963F, 0.9185F, 1.2741F, 0.0F, 0.0F));

		PartDefinition cube_r75 = rightLeg6.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(60, 60).addBox(-0.5F, -0.3815F, -1.7559F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.5F, 7.1785F, 0.9484F, -0.5411F, 0.0F, 0.0F));

		PartDefinition rightLeg7 = rightLeg6.addOrReplaceChild("rightLeg7", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 8.7956F, 0.9958F, 1.4399F, 0.0F, 0.0F));

		PartDefinition cube_r76 = rightLeg7.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(75, 77).addBox(-1.0F, -0.1F, -0.3F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 0.204F, -0.4567F, 1.021F, 0.0F, 0.0F));

		PartDefinition cube_r77 = rightLeg7.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(61, 20).addBox(-1.0F, 0.0266F, -0.0417F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, 0.2226F, -0.5904F, -0.2443F, 0.0F, 0.0F));

		PartDefinition cube_r78 = rightLeg7.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(45, 0).addBox(-0.5F, -0.0023F, 0.8395F, 1.0F, 9.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, 0.2226F, -0.5904F, -0.5847F, 0.0F, 0.0F));

		PartDefinition cube_r79 = rightLeg7.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(91, 97).addBox(-0.5F, 0.9297F, -0.0545F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 0.2226F, -0.5904F, -0.2705F, 0.0F, 0.0F));

		PartDefinition rightLeg8 = rightLeg7.addOrReplaceChild("rightLeg8", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 9.1972F, -4.8144F, -1.0996F, 0.0F, 0.0F));

		PartDefinition cube_r80 = rightLeg8.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(24, 74).addBox(-0.5F, -1.9F, -0.5F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.023F)), PartPose.offsetAndRotation(0.0F, -0.6035F, 0.6098F, -0.3578F, 0.0F, 0.0F));

		PartDefinition cube_r81 = rightLeg8.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(19, 74).addBox(0.0F, -4.0136F, -1.1894F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.02F)), PartPose.offsetAndRotation(-0.5F, 1.4236F, 0.4388F, -0.2269F, 0.0F, 0.0F));

		PartDefinition cube_r82 = rightLeg8.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(14, 43).addBox(0.0F, -0.1857F, -1.0115F, 1.0F, 9.0F, 1.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(-0.5F, -0.1764F, 0.3388F, -0.0349F, 0.0F, 0.0F));

		PartDefinition rightLeg9 = rightLeg8.addOrReplaceChild("rightLeg9", CubeListBuilder.create().texOffs(33, 40).addBox(-0.4F, -0.1858F, -3.7932F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1F, 8.4558F, -0.696F, 1.3788F, 0.0F, 0.0F));

		PartDefinition cube_r83 = rightLeg9.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(39, 100).addBox(-7.6299F, -0.5F, 1.002F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(7.6F, 1.318F, -0.2551F, 0.703F, -0.1068F, -0.0901F));

		PartDefinition cube_r84 = rightLeg9.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(55, 106).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.2F, 1.318F, -0.2551F, 0.703F, 0.1068F, 0.0901F));

		PartDefinition rightLeg10 = rightLeg9.addOrReplaceChild("rightLeg10", CubeListBuilder.create(), PartPose.offset(-0.4F, 0.2142F, -5.3932F));

		PartDefinition cube_r85 = rightLeg10.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(70, 45).addBox(-9.0002F, 0.2042F, 1.1492F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.152F)), PartPose.offsetAndRotation(9.7F, -0.2103F, 1.5647F, -0.8405F, -0.0929F, 0.2451F));

		PartDefinition cube_r86 = rightLeg10.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(23, 70).addBox(-9.0002F, -0.2275F, 1.2852F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(9.7F, -0.2103F, 1.5647F, -1.1546F, -0.0929F, 0.2451F));

		PartDefinition cube_r87 = rightLeg10.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(74, 36).addBox(-0.5F, -0.6306F, -0.97F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.152F)), PartPose.offsetAndRotation(0.1F, -0.2103F, 1.5647F, -0.8405F, 0.0929F, -0.2451F));

		PartDefinition cube_r88 = rightLeg10.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(75, 24).addBox(-0.5F, -0.3665F, -0.9882F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.1F, -0.2103F, 1.5647F, -1.1546F, 0.0929F, -0.2451F));

		PartDefinition body2 = hips.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.3528F, -3.2386F, 0.192F, 0.0F, 0.0F));

		PartDefinition cube_r89 = body2.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(107, 84).addBox(0.0F, -1.1751F, -1.017F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4817F, -0.9002F, 0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r90 = body2.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(82, 107).addBox(0.0F, -1.4577F, -1.018F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6061F, -2.9F, 0.096F, 0.0F, 0.0F));

		PartDefinition cube_r91 = body2.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(76, 107).mirror().addBox(-0.3078F, -0.3036F, -0.6209F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5753F, -0.6021F, -5.4552F, -2.8972F, 0.0F, -1.885F));

		PartDefinition cube_r92 = body2.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(79, 107).mirror().addBox(0.0F, -0.2F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4675F, 0.0074F, -3.308F, -2.8807F, 0.0491F, -1.8803F));

		PartDefinition cube_r93 = body2.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(107, 101).mirror().addBox(0.0F, -0.1F, -0.3F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.0026F, -1.2198F, -2.9452F, 0.0829F, -1.8741F));

		PartDefinition cube_r94 = body2.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(107, 101).addBox(0.0F, -0.1F, -0.3F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.0026F, -1.2198F, -2.9452F, -0.0829F, 1.8741F));

		PartDefinition cube_r95 = body2.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(79, 107).addBox(0.0F, -0.2F, -0.5F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4675F, 0.0074F, -3.308F, -2.8807F, -0.0491F, 1.8803F));

		PartDefinition cube_r96 = body2.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(76, 107).addBox(0.3078F, -0.3036F, -0.6209F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5753F, -0.6021F, -5.4552F, -2.8972F, 0.0F, 1.885F));

		PartDefinition cube_r97 = body2.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(73, 107).addBox(-0.5753F, -1.3995F, -0.4826F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5753F, -0.6021F, -5.4552F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r98 = body2.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(70, 107).addBox(-0.4485F, -1.5943F, -0.4457F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4485F, -0.4807F, -7.4242F, 0.1484F, 0.0F, 0.0F));

		PartDefinition cube_r99 = body2.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(0, 0).addBox(-0.5F, 0.1F, -1.0F, 1.0F, 1.0F, 8.0F, new CubeDeformation(0.012F)), PartPose.offsetAndRotation(0.0F, -0.8F, -6.9F, -0.0349F, 0.0F, 0.0F));

		PartDefinition body = body2.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.2814F, -7.8925F, -0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r100 = body.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(53, 16).mirror().addBox(-3.7461F, -0.5225F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4586F, 0.9707F, -5.4048F, 0.2489F, 0.4294F, -0.9233F));

		PartDefinition cube_r101 = body.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(17, 21).mirror().addBox(-11.0551F, -2.1982F, -0.4625F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4586F, 0.9707F, -5.4048F, 0.0073F, 0.4923F, -1.456F));

		PartDefinition cube_r102 = body.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(94, 26).mirror().addBox(-1.8218F, -0.0528F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4586F, 0.9707F, -5.4048F, 0.3524F, 0.3514F, -0.6529F));

		PartDefinition cube_r103 = body.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(34, 12).mirror().addBox(-9.0551F, -2.1982F, -0.4625F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4586F, 0.6707F, -3.4048F, 0.0422F, 0.6108F, -1.5249F));

		PartDefinition cube_r104 = body.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(91, 34).mirror().addBox(-3.7461F, -0.5225F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4586F, 0.6707F, -3.4048F, 0.3465F, 0.5153F, -0.9661F));

		PartDefinition cube_r105 = body.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(34, 94).mirror().addBox(-1.8218F, -0.0528F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4586F, 0.6707F, -3.4048F, 0.4673F, 0.411F, -0.6973F));

		PartDefinition cube_r106 = body.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(58, 43).mirror().addBox(-7.0551F, -2.1982F, -0.4625F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4586F, 0.3707F, -1.4048F, 0.0229F, 0.6234F, -1.6725F));

		PartDefinition cube_r107 = body.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(92, 61).mirror().addBox(-3.7461F, -0.5225F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4586F, 0.3707F, -1.4048F, 0.3389F, 0.5343F, -1.1063F));

		PartDefinition cube_r108 = body.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(41, 94).mirror().addBox(-1.8218F, -0.0528F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4586F, 0.3707F, -1.4048F, 0.4659F, 0.4311F, -0.8343F));

		PartDefinition cube_r109 = body.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(41, 94).addBox(-0.1782F, -0.0528F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4586F, 0.3707F, -1.4048F, 0.4659F, -0.4311F, 0.8343F));

		PartDefinition cube_r110 = body.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(92, 61).addBox(1.7461F, -0.5225F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4586F, 0.3707F, -1.4048F, 0.3389F, -0.5343F, 1.1063F));

		PartDefinition cube_r111 = body.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(58, 43).addBox(3.0551F, -2.1982F, -0.4625F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4586F, 0.3707F, -1.4048F, 0.0229F, -0.6234F, 1.6725F));

		PartDefinition cube_r112 = body.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(34, 94).addBox(-0.1782F, -0.0528F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4586F, 0.6707F, -3.4048F, 0.4673F, -0.411F, 0.6973F));

		PartDefinition cube_r113 = body.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(91, 34).addBox(1.7461F, -0.5225F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4586F, 0.6707F, -3.4048F, 0.3465F, -0.5153F, 0.9661F));

		PartDefinition cube_r114 = body.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(34, 12).addBox(3.0551F, -2.1982F, -0.4625F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4586F, 0.6707F, -3.4048F, 0.0422F, -0.6108F, 1.5249F));

		PartDefinition cube_r115 = body.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(94, 26).addBox(-0.1782F, -0.0528F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4586F, 0.9707F, -5.4048F, 0.3524F, -0.3514F, 0.6529F));

		PartDefinition cube_r116 = body.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(17, 21).addBox(3.0551F, -2.1982F, -0.4625F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4586F, 0.9707F, -5.4048F, 0.0073F, -0.4923F, 1.456F));

		PartDefinition cube_r117 = body.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(53, 16).addBox(1.7461F, -0.5225F, -0.4625F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4586F, 0.9707F, -5.4048F, 0.2489F, -0.4294F, 0.9233F));

		PartDefinition cube_r118 = body.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(19, 9).addBox(-0.5F, -0.3F, -6.1F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, -0.2135F, 0.1404F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r119 = body.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(85, 107).addBox(0.0F, -1.4939F, -0.146F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1832F, -1.8045F, 0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r120 = body.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(101, 70).addBox(0.0F, -2.1938F, -0.046F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.1865F, -3.8596F, -0.1484F, 0.0F, 0.0F));

		PartDefinition cube_r121 = body.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(69, 101).addBox(0.0F, -3.0698F, 0.0459F, 0.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.5865F, -5.9596F, -0.1833F, 0.0F, 0.0F));

		PartDefinition chest = body.addOrReplaceChild("chest", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.9529F, -5.7577F, -0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r122 = chest.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(13, 28).addBox(0.0F, -4.3966F, -0.0068F, 0.0F, 5.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4078F, -2.0187F, -0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r123 = chest.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(37, 76).addBox(0.0F, -4.6862F, -1.0F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.8F, -2.9F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r124 = chest.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(34, 78).addBox(0.0F, -6.0094F, -0.1732F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.4F, -5.2F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r125 = chest.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(84, 4).addBox(0.0F, -5.2509F, -0.4133F, 0.0F, 6.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 4.4F, -8.3F, 0.096F, 0.0F, 0.0F));

		PartDefinition cube_r126 = chest.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(34, 69).addBox(0.0F, -6.2381F, -0.1656F, 0.0F, 7.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.5F, -6.9F, 0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r127 = chest.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(34, 14).mirror().addBox(-9.1795F, -2.6157F, -0.785F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 2.4F, -4.5F, -0.0229F, 0.4621F, -1.4145F));

		PartDefinition cube_r128 = chest.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(77, 53).mirror().addBox(-0.2F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.7195F, 11.6989F, -2.6667F, -0.2454F, -0.0977F, -2.6776F));

		PartDefinition cube_r129 = chest.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(61, 30).mirror().addBox(-0.5335F, -0.1304F, -0.1213F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6328F, 11.3332F, -1.237F, -0.0722F, -0.1085F, -2.7728F));

		PartDefinition cube_r130 = chest.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(38, 19).mirror().addBox(-0.6F, 0.0F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5081F, 11.5035F, 0.1095F, -0.4124F, -0.4369F, -2.8518F));

		PartDefinition cube_r131 = chest.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(13, 35).mirror().addBox(-0.7F, 0.0F, -0.5F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5163F, 11.5127F, 1.1849F, -0.4161F, -0.7107F, -2.8036F));

		PartDefinition cube_r132 = chest.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(36, 21).mirror().addBox(-0.5F, 0.0F, -0.5F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4362F, 11.5619F, 2.119F, -0.8164F, -0.767F, -2.4555F));

		PartDefinition cube_r133 = chest.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(48, 94).mirror().addBox(-4.0492F, -0.8354F, -0.785F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 2.4F, -4.5F, 0.2067F, 0.4169F, -0.8852F));

		PartDefinition cube_r134 = chest.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(55, 94).mirror().addBox(-2.1956F, -0.2765F, -0.785F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 2.4F, -4.5F, 0.3094F, 0.3497F, -0.6122F));

		PartDefinition cube_r135 = chest.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(62, 94).mirror().addBox(-2.1956F, -0.2765F, -0.785F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 3.4F, -6.2F, 0.3323F, 0.3793F, -0.673F));

		PartDefinition cube_r136 = chest.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(94, 63).mirror().addBox(-4.0492F, -0.8354F, -0.785F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 3.4F, -6.2F, 0.2206F, 0.4512F, -0.9484F));

		PartDefinition cube_r137 = chest.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(40, 16).mirror().addBox(-8.1795F, -2.6157F, -0.785F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 3.4F, -6.2F, -0.0304F, 0.4981F, -1.4869F));

		PartDefinition cube_r138 = chest.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(95, 36).mirror().addBox(-1.8334F, 0.2017F, -0.7727F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6F, 4.4F, -7.9F, 0.3114F, 0.4121F, -0.7469F));

		PartDefinition cube_r139 = chest.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(78, 17).mirror().addBox(-6.2355F, -2.0184F, -0.7727F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6F, 4.4F, -7.9F, -0.0727F, 0.5063F, -1.5731F));

		PartDefinition cube_r140 = chest.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(69, 95).mirror().addBox(-3.8231F, -0.2797F, -0.7727F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6F, 4.4F, -7.9F, 0.1898F, 0.4775F, -1.028F));

		PartDefinition cube_r141 = chest.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(96, 0).mirror().addBox(-2.2094F, -0.3511F, -0.1571F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.7F, -3.5F, 0.3699F, 0.3577F, -0.577F));

		PartDefinition cube_r142 = chest.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(96, 28).mirror().addBox(-4.0432F, -0.9109F, -0.1571F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.7F, -3.5F, 0.2644F, 0.4398F, -0.8469F));

		PartDefinition cube_r143 = chest.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(17, 23).mirror().addBox(-11.1393F, -2.68F, -0.1571F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0F, 1.7F, -3.5F, 0.015F, 0.5085F, -1.3824F));

		PartDefinition cube_r144 = chest.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(5, 96).mirror().addBox(-1.7069F, -0.0305F, -0.0884F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6F, 0.8F, -1.8F, 0.401F, 0.3587F, -0.5858F));

		PartDefinition cube_r145 = chest.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(97, 13).mirror().addBox(-3.6409F, -0.4712F, -0.0884F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6F, 0.8F, -1.8F, 0.2952F, 0.4486F, -0.8535F));

		PartDefinition cube_r146 = chest.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(17, 19).mirror().addBox(-11.9854F, -2.1041F, -0.0884F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6F, 0.8F, -1.8F, 0.0374F, 0.5303F, -1.3911F));

		PartDefinition cube_r147 = chest.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(47, 78).mirror().addBox(0.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5372F, 12.0669F, -4.6811F, -0.2136F, 0.1229F, -2.3417F));

		PartDefinition cube_r148 = chest.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(19, 17).mirror().addBox(0.3F, 0.0F, -0.5F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4362F, 11.5619F, 2.119F, -1.2879F, -0.7559F, -1.7915F));

		PartDefinition cube_r149 = chest.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(17, 25).mirror().addBox(0.3F, 0.0F, -0.5F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4362F, 11.5619F, 2.119F, -1.1629F, -0.8197F, -1.9808F));

		PartDefinition cube_r150 = chest.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(47, 78).addBox(-3.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5372F, 12.0669F, -4.6811F, -0.2136F, -0.1229F, 2.3417F));

		PartDefinition cube_r151 = chest.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(17, 19).addBox(2.9854F, -2.1041F, -0.0884F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 0.8F, -1.8F, 0.0374F, -0.5303F, 1.3911F));

		PartDefinition cube_r152 = chest.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(97, 13).addBox(1.6409F, -0.4712F, -0.0884F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 0.8F, -1.8F, 0.2952F, -0.4486F, 0.8535F));

		PartDefinition cube_r153 = chest.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(5, 96).addBox(-0.2931F, -0.0305F, -0.0884F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 0.8F, -1.8F, 0.401F, -0.3587F, 0.5858F));

		PartDefinition cube_r154 = chest.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(17, 23).addBox(3.1393F, -2.68F, -0.1571F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.7F, -3.5F, 0.015F, -0.5085F, 1.3824F));

		PartDefinition cube_r155 = chest.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(96, 28).addBox(2.0433F, -0.9109F, -0.1571F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.7F, -3.5F, 0.2644F, -0.4398F, 0.8469F));

		PartDefinition cube_r156 = chest.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(96, 0).addBox(0.2094F, -0.3511F, -0.1571F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 1.7F, -3.5F, 0.3699F, -0.3577F, 0.577F));

		PartDefinition cube_r157 = chest.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(69, 95).addBox(1.8231F, -0.2797F, -0.7727F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 4.4F, -7.9F, 0.1898F, -0.4775F, 1.028F));

		PartDefinition cube_r158 = chest.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(78, 17).addBox(3.2355F, -2.0184F, -0.7727F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 4.4F, -7.9F, -0.0727F, -0.5063F, 1.5731F));

		PartDefinition cube_r159 = chest.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(95, 36).addBox(-0.1666F, 0.2017F, -0.7727F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6F, 4.4F, -7.9F, 0.3114F, -0.4121F, 0.7469F));

		PartDefinition cube_r160 = chest.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(40, 16).addBox(3.1795F, -2.6157F, -0.785F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.4F, -6.2F, -0.0304F, -0.4981F, 1.4869F));

		PartDefinition cube_r161 = chest.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(94, 63).addBox(2.0492F, -0.8354F, -0.785F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.4F, -6.2F, 0.2206F, -0.4512F, 0.9484F));

		PartDefinition cube_r162 = chest.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(62, 94).addBox(0.1956F, -0.2765F, -0.785F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.4F, -6.2F, 0.3323F, -0.3793F, 0.673F));

		PartDefinition cube_r163 = chest.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(55, 94).addBox(0.1956F, -0.2765F, -0.785F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.4F, -4.5F, 0.3094F, -0.3497F, 0.6122F));

		PartDefinition cube_r164 = chest.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(48, 94).addBox(2.0492F, -0.8354F, -0.785F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.4F, -4.5F, 0.2067F, -0.4169F, 0.8852F));

		PartDefinition cube_r165 = chest.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(17, 25).addBox(-8.3F, 0.0F, -0.5F, 8.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4362F, 11.5619F, 2.119F, -1.1629F, 0.8197F, 1.9808F));

		PartDefinition cube_r166 = chest.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(19, 17).addBox(-9.3F, 0.0F, -0.5F, 9.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4362F, 11.5619F, 2.119F, -1.2879F, 0.7559F, 1.7915F));

		PartDefinition cube_r167 = chest.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(36, 21).addBox(-5.5F, 0.0F, -0.5F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4362F, 11.5619F, 2.119F, -0.8164F, 0.767F, 2.4555F));

		PartDefinition cube_r168 = chest.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(13, 35).addBox(-5.3F, 0.0F, -0.5F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5163F, 11.5127F, 1.1849F, -0.4161F, 0.7107F, 2.8036F));

		PartDefinition cube_r169 = chest.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(38, 19).addBox(-4.4F, 0.0F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5081F, 11.5035F, 0.1095F, -0.4124F, 0.4369F, 2.8518F));

		PartDefinition cube_r170 = chest.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(61, 30).addBox(-3.4665F, -0.1304F, -0.1213F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6328F, 11.3332F, -1.237F, -0.0722F, 0.1085F, 2.7728F));

		PartDefinition cube_r171 = chest.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(77, 53).addBox(-2.8F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7195F, 11.6989F, -2.6667F, -0.2454F, 0.0977F, 2.6776F));

		PartDefinition cube_r172 = chest.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(34, 14).addBox(3.1795F, -2.6157F, -0.785F, 6.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 2.4F, -4.5F, -0.0229F, -0.4621F, 1.4145F));

		PartDefinition cube_r173 = chest.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(58, 38).addBox(-0.5F, -0.4F, -3.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.012F)), PartPose.offsetAndRotation(0.0F, -0.0551F, 0.0564F, 0.3665F, 0.0F, 0.0F));

		PartDefinition cube_r174 = chest.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(30, 34).addBox(-1.1328F, -0.9549F, 0.0405F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.6328F, 12.1219F, -1.3363F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r175 = chest.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(25, 62).addBox(-1.0F, -0.5F, -1.5F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 11.9453F, -5.6768F, -0.7679F, 0.0F, 0.0F));

		PartDefinition cube_r176 = chest.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(30, 27).addBox(-1.1328F, -0.1601F, -4.5689F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6328F, 11.3332F, -1.237F, 0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r177 = chest.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(0, 19).addBox(-0.5F, -0.0938F, -6.9914F, 1.0F, 1.0F, 7.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, 0.8F, -2.9F, 0.5847F, 0.0F, 0.0F));

		PartDefinition bone = chest.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(3.4274F, 5.5398F, -5.01F, 0.6533F, 0.0284F, -0.0825F));

		PartDefinition cube_r178 = bone.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(50, 6).addBox(2.4F, -2.7597F, -6.7005F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9266F, 0.6729F, 2.6328F, 1.0559F, 0.0F, 0.0F));

		PartDefinition cube_r179 = bone.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(69, 55).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.0266F, -2.1459F, -1.198F, 2.714F, 0.0F, 0.0F));

		PartDefinition cube_r180 = bone.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(42, 69).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.0266F, -0.2096F, -1.6988F, 1.3177F, 0.0F, 0.0F));

		PartDefinition cube_r181 = bone.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(0, 69).addBox(-0.5F, -1.3F, -1.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.0266F, 0.3909F, -0.442F, 1.4923F, 0.0F, 0.0F));

		PartDefinition cube_r182 = bone.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(61, 70).addBox(-0.5F, -1.125F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.0266F, 1.7001F, -0.6883F, 1.3439F, 0.0F, 0.0F));

		PartDefinition cube_r183 = bone.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(0, 10).addBox(-0.1F, 0.0F, -2.5F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.339F, 2.1891F, -1.0522F, 1.0622F, -0.4278F, 0.0741F));

		PartDefinition cube_r184 = bone.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(24, 97).addBox(-0.5F, -2.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.0266F, 5.7309F, -3.1176F, -0.3403F, 0.0F, 0.0F));

		PartDefinition cube_r185 = bone.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(20, 104).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0266F, 4.3361F, -2.8842F, 0.6196F, 0.0F, 0.0F));

		PartDefinition cube_r186 = bone.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(51, 18).addBox(-0.5F, -0.6F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.0266F, 4.163F, -2.1226F, 1.0996F, 0.0F, 0.0F));

		PartDefinition cube_r187 = bone.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(54, 70).addBox(2.4F, -1.1961F, -5.1833F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-2.9266F, 0.6729F, 2.6328F, 0.733F, 0.0F, 0.0F));

		PartDefinition cube_r188 = bone.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(50, 0).addBox(2.4F, -2.5794F, -3.1325F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.9266F, 0.6729F, 2.6328F, 0.8552F, 0.0F, 0.0F));

		PartDefinition cube_r189 = bone.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(16, 68).addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.0176F, 0.3979F, 2.1164F, 0.9599F, 0.0F, 0.0F));

		PartDefinition cube_r190 = bone.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(34, 0).addBox(2.4F, -2.3812F, -4.3077F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(-2.9266F, 0.6729F, 2.6328F, 0.9687F, 0.0F, 0.0F));

		PartDefinition cube_r191 = bone.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(41, 86).addBox(-0.5F, -3.0F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0266F, -1.8913F, 3.5058F, 1.1956F, 0.0F, 0.0F));

		PartDefinition cube_r192 = bone.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(101, 5).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.0266F, -2.8397F, 3.1885F, 0.3229F, 0.0F, 0.0F));

		PartDefinition cube_r193 = bone.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(94, 15).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.0266F, -3.6736F, 2.6365F, -0.9861F, 0.0F, 0.0F));

		PartDefinition cube_r194 = bone.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(76, 55).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.0266F, -4.3682F, 1.9172F, -2.3387F, 0.0F, 0.0F));

		PartDefinition cube_r195 = bone.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(77, 101).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.0266F, -4.9274F, 1.0882F, 2.5482F, 0.0F, 0.0F));

		PartDefinition cube_r196 = bone.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(64, 100).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.0266F, -4.8229F, 0.0937F, 1.6755F, 0.0F, 0.0F));

		PartDefinition cube_r197 = bone.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(82, 87).addBox(-0.5F, -0.5735F, -0.8804F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.0266F, -4.4458F, 0.5541F, 1.0821F, 0.0F, 0.0F));

		PartDefinition bone3 = chest.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.4274F, 5.5398F, -5.01F, 0.6533F, -0.0284F, 0.0825F));

		PartDefinition cube_r198 = bone3.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(50, 6).mirror().addBox(-3.4F, -2.7597F, -6.7005F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(2.9266F, 0.6729F, 2.6328F, 1.0559F, 0.0F, 0.0F));

		PartDefinition cube_r199 = bone3.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(69, 55).mirror().addBox(-0.5F, 0.0F, -2.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.0266F, -2.1459F, -1.198F, 2.714F, 0.0F, 0.0F));

		PartDefinition cube_r200 = bone3.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(42, 69).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(0.0266F, -0.2096F, -1.6988F, 1.3177F, 0.0F, 0.0F));

		PartDefinition cube_r201 = bone3.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(0, 69).mirror().addBox(-0.5F, -1.3F, -1.5F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.0266F, 0.3909F, -0.442F, 1.4923F, 0.0F, 0.0F));

		PartDefinition cube_r202 = bone3.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(61, 70).mirror().addBox(-0.5F, -1.125F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.0266F, 1.7001F, -0.6883F, 1.3439F, 0.0F, 0.0F));

		PartDefinition cube_r203 = bone3.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(0, 10).mirror().addBox(-0.9F, 0.0F, -2.5F, 1.0F, 0.0F, 8.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.339F, 2.1891F, -1.0522F, 1.0622F, 0.4278F, -0.0741F));

		PartDefinition cube_r204 = bone3.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(24, 97).mirror().addBox(-0.5F, -2.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(0.0266F, 5.7309F, -3.1176F, -0.3403F, 0.0F, 0.0F));

		PartDefinition cube_r205 = bone3.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(20, 104).mirror().addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0266F, 4.3361F, -2.8842F, 0.6196F, 0.0F, 0.0F));

		PartDefinition cube_r206 = bone3.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(51, 18).mirror().addBox(-0.5F, -0.6F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(0.0266F, 4.163F, -2.1226F, 1.0996F, 0.0F, 0.0F));

		PartDefinition cube_r207 = bone3.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(54, 70).mirror().addBox(-3.4F, -1.1961F, -5.1833F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.005F)).mirror(false), PartPose.offsetAndRotation(2.9266F, 0.6729F, 2.6328F, 0.733F, 0.0F, 0.0F));

		PartDefinition cube_r208 = bone3.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(50, 0).mirror().addBox(-3.4F, -2.5794F, -3.1325F, 1.0F, 2.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(2.9266F, 0.6729F, 2.6328F, 0.8552F, 0.0F, 0.0F));

		PartDefinition cube_r209 = bone3.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(16, 68).mirror().addBox(-0.5F, -3.0F, 0.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(0.0176F, 0.3979F, 2.1164F, 0.9599F, 0.0F, 0.0F));

		PartDefinition cube_r210 = bone3.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(34, 0).mirror().addBox(-3.4F, -2.3812F, -4.3077F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(2.9266F, 0.6729F, 2.6328F, 0.9687F, 0.0F, 0.0F));

		PartDefinition cube_r211 = bone3.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(41, 86).mirror().addBox(-0.5F, -3.0F, -1.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.0266F, -1.8913F, 3.5058F, 1.1956F, 0.0F, 0.0F));

		PartDefinition cube_r212 = bone3.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(101, 5).mirror().addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.0266F, -2.8397F, 3.1885F, 0.3229F, 0.0F, 0.0F));

		PartDefinition cube_r213 = bone3.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(94, 15).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(0.0266F, -3.6736F, 2.6365F, -0.9861F, 0.0F, 0.0F));

		PartDefinition cube_r214 = bone3.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(76, 55).mirror().addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.0266F, -4.3682F, 1.9172F, -2.3387F, 0.0F, 0.0F));

		PartDefinition cube_r215 = bone3.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(77, 101).mirror().addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)).mirror(false), PartPose.offsetAndRotation(0.0266F, -4.9274F, 1.0882F, 2.5482F, 0.0F, 0.0F));

		PartDefinition cube_r216 = bone3.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(64, 100).mirror().addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.0266F, -4.8229F, 0.0937F, 1.6755F, 0.0F, 0.0F));

		PartDefinition cube_r217 = bone3.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(82, 87).mirror().addBox(-0.5F, -0.5735F, -0.8804F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(0.0266F, -4.4458F, 0.5541F, 1.0821F, 0.0F, 0.0F));

		PartDefinition leftarm = chest.addOrReplaceChild("leftarm", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0F, 13.1149F, -3.8073F, 0.5061F, 0.0F, 0.0F));

		PartDefinition cube_r218 = leftarm.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(0, 105).addBox(-0.0018F, -0.0429F, -0.9104F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.5117F, -1.1761F, 0.052F, 1.4398F, 0.0014F, -0.001F));

		PartDefinition cube_r219 = leftarm.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(29, 98).addBox(-0.5F, -2.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.0122F, 0.4428F, -1.2128F, -1.6843F, -0.0015F, -0.0009F));

		PartDefinition cube_r220 = leftarm.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(5, 105).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.0146F, -0.943F, -0.9308F, -0.9862F, -0.0006F, -0.0016F));

		PartDefinition cube_r221 = leftarm.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(87, 104).addBox(0.0F, -1.2F, -1.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-0.5118F, -0.1535F, 0.4938F, 0.3228F, 0.0014F, -0.001F));

		PartDefinition cube_r222 = leftarm.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(102, 106).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 1.7158F, 1.1776F, 2.1642F, 0.0F, 0.0F));

		PartDefinition cube_r223 = leftarm.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(92, 87).addBox(-0.5F, -2.389F, -0.5469F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 2.3751F, 3.538F, 1.0734F, 0.0F, 0.0F));

		PartDefinition cube_r224 = leftarm.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(49, 69).addBox(-0.5F, -4.389F, -0.2469F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.0F, 2.3751F, 3.538F, 1.021F, 0.0F, 0.0F));

		PartDefinition cube_r225 = leftarm.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(92, 106).addBox(-0.5F, -0.8361F, 0.4893F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.0F, 2.3751F, 3.538F, -0.7156F, 0.0F, 0.0F));

		PartDefinition cube_r226 = leftarm.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(17, 99).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.7709F, 5.1981F, -1.5621F, 0.0F, 0.0F));

		PartDefinition cube_r227 = leftarm.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(99, 15).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.0F, 3.9065F, 3.7904F, -0.6894F, 0.0F, 0.0F));

		PartDefinition cube_r228 = leftarm.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(99, 2).addBox(-0.5F, 0.5425F, 0.1718F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 2.3751F, 3.538F, 0.0524F, 0.0F, 0.0F));

		PartDefinition leftarm2 = leftarm.addOrReplaceChild("leftarm2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.1384F, 3.7853F, 5.0424F, -1.0908F, 0.0F, 0.0F));

		PartDefinition cube_r229 = leftarm2.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(98, 80).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1064F, 0.8729F, -0.2661F, 1.5708F, -1.2566F, -1.5708F));

		PartDefinition cube_r230 = leftarm2.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(31, 86).addBox(-0.1F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.1064F, 6.9021F, -0.1703F, 1.5708F, -1.2217F, -1.5708F));

		PartDefinition cube_r231 = leftarm2.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(36, 57).addBox(-0.1697F, 0.9637F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(0.6064F, 3.9713F, -0.6163F, 1.5708F, -1.3963F, -1.5708F));

		PartDefinition cube_r232 = leftarm2.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(29, 74).addBox(-0.2F, -2.9F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6064F, 3.8804F, -0.3964F, -1.5708F, -1.5533F, 1.5708F));

		PartDefinition cube_r233 = leftarm2.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(93, 50).addBox(-0.018F, -1.9885F, -0.4596F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.164F, 0.9563F, 0.696F, 1.5708F, 1.4661F, -1.5708F));

		PartDefinition cube_r234 = leftarm2.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(98, 42).addBox(0.257F, -2.9067F, -0.4596F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.164F, -1.0702F, 1.8549F, 1.5708F, 1.1694F, -1.5708F));

		PartDefinition cube_r235 = leftarm2.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(76, 94).addBox(-1.0F, -2.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.1236F, -2.1854F, 0.9401F, 1.5708F, 0.829F, -1.5708F));

		PartDefinition cube_r236 = leftarm2.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(5, 93).addBox(-1.9973F, 0.0387F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.1236F, -2.1856F, 0.9517F, 1.5708F, -0.4363F, -1.5708F));

		PartDefinition leftArm3 = leftarm2.addOrReplaceChild("leftArm3", CubeListBuilder.create().texOffs(19, 46).addBox(-0.5F, -0.2F, -0.5017F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.1F, 9.7412F, 1.1769F, 2.0682F, 0.0F, 0.0F));

		PartDefinition leftArm4 = leftArm3.addOrReplaceChild("leftArm4", CubeListBuilder.create().texOffs(14, 82).addBox(-0.5F, 0.3545F, -0.6306F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.3935F, 0.1597F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r237 = leftArm4.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(82, 71).addBox(-0.5F, -0.6107F, -0.9276F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.3233F, 4.4573F, -0.4036F, 1.0547F, 0.1344F, 0.1117F));

		PartDefinition cube_r238 = leftArm4.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(82, 67).addBox(-0.5F, -0.3712F, -1.0302F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(-0.3233F, 4.4573F, -0.4036F, 0.7057F, 0.1344F, 0.1117F));

		PartDefinition cube_r239 = leftArm4.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(84, 44).addBox(-0.5F, -0.6107F, -0.9276F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.3F, 4.4573F, -0.4036F, 1.0547F, -0.1344F, -0.1117F));

		PartDefinition cube_r240 = leftArm4.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(84, 32).addBox(-0.5F, -0.3712F, -1.0302F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(0.3F, 4.4573F, -0.4036F, 0.7057F, -0.1344F, -0.1117F));

		PartDefinition cube_r241 = leftArm4.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(107, 37).addBox(-0.4F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.3F, 0.895F, 0.6472F, 0.6343F, 0.1306F, -0.1752F));

		PartDefinition cube_r242 = leftArm4.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(20, 107).addBox(5.7459F, -2.4069F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-6.8233F, 0.895F, 0.6472F, 0.6343F, -0.1306F, 0.1752F));

		PartDefinition rightarm = chest.addOrReplaceChild("rightarm", CubeListBuilder.create(), PartPose.offsetAndRotation(-4.0F, 13.1149F, -3.8073F, -0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r243 = rightarm.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(30, 106).addBox(-0.9982F, -0.0429F, -0.9104F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5117F, -1.1761F, 0.052F, 1.4398F, -0.0014F, 0.001F));

		PartDefinition cube_r244 = rightarm.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(98, 30).addBox(-0.5F, -2.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0122F, 0.4428F, -1.2128F, -1.6843F, 0.0015F, 0.0009F));

		PartDefinition cube_r245 = rightarm.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(106, 24).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0146F, -0.943F, -0.9308F, -0.9862F, 0.0006F, 0.0016F));

		PartDefinition cube_r246 = rightarm.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(10, 106).addBox(-1.0F, -1.2F, -1.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.5118F, -0.1535F, 0.4938F, 0.3228F, -0.0014F, 0.001F));

		PartDefinition cube_r247 = rightarm.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(107, 6).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 1.7158F, 1.1776F, 2.1642F, 0.0F, 0.0F));

		PartDefinition cube_r248 = rightarm.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(91, 92).addBox(-0.5F, -2.389F, -0.5469F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 2.3751F, 3.538F, 1.0734F, 0.0F, 0.0F));

		PartDefinition cube_r249 = rightarm.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(7, 70).addBox(-0.5F, -4.389F, -0.2469F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.0F, 2.3751F, 3.538F, 1.021F, 0.0F, 0.0F));

		PartDefinition cube_r250 = rightarm.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(106, 92).addBox(-0.5F, -0.8361F, 0.4893F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.0F, 2.3751F, 3.538F, -0.7156F, 0.0F, 0.0F));

		PartDefinition cube_r251 = rightarm.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(10, 100).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 3.7709F, 5.1981F, -1.5621F, 0.0F, 0.0F));

		PartDefinition cube_r252 = rightarm.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(99, 58).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.0F, 3.9065F, 3.7904F, -0.6894F, 0.0F, 0.0F));

		PartDefinition cube_r253 = rightarm.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(99, 22).addBox(-0.5F, 0.5425F, 0.1718F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 2.3751F, 3.538F, 0.0524F, 0.0F, 0.0F));

		PartDefinition rightarm2 = rightarm.addOrReplaceChild("rightarm2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.1384F, 3.7853F, 5.0424F, -0.6109F, 0.0F, 0.0F));

		PartDefinition cube_r254 = rightarm2.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(98, 83).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1064F, 0.8729F, -0.2661F, 1.5708F, 1.2566F, 1.5708F));

		PartDefinition cube_r255 = rightarm2.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(36, 86).addBox(-0.9F, 0.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.1064F, 6.9021F, -0.1703F, 1.5708F, 1.2217F, 1.5708F));

		PartDefinition cube_r256 = rightarm2.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(24, 93).addBox(-0.8303F, 0.9637F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(-0.6064F, 3.9713F, -0.6163F, 1.5708F, 1.3963F, 1.5708F));

		PartDefinition cube_r257 = rightarm2.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(75, 63).addBox(-0.8F, -2.9F, 0.0F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6064F, 3.8804F, -0.3964F, -1.5708F, 1.5533F, -1.5708F));

		PartDefinition cube_r258 = rightarm2.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(0, 94).addBox(-0.982F, -1.9885F, -0.4596F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-0.164F, 0.9563F, 0.696F, 1.5708F, -1.4661F, 1.5708F));

		PartDefinition cube_r259 = rightarm2.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(98, 46).addBox(-1.257F, -2.9067F, -0.4596F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.164F, -1.0702F, 1.8549F, 1.5708F, -1.1694F, 1.5708F));

		PartDefinition cube_r260 = rightarm2.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(96, 73).addBox(0.0F, -2.0F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.1236F, -2.1854F, 0.9401F, 1.5708F, -0.829F, 1.5708F));

		PartDefinition cube_r261 = rightarm2.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(12, 93).addBox(-0.0027F, 0.0387F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-0.1236F, -2.1856F, 0.9517F, 1.5708F, 0.4363F, 1.5708F));

		PartDefinition rightArm3 = rightarm2.addOrReplaceChild("rightArm3", CubeListBuilder.create().texOffs(49, 46).addBox(-0.5F, -0.2F, -0.5017F, 1.0F, 8.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-0.1F, 9.4163F, 1.2672F, 1.1083F, 0.0F, 0.0F));

		PartDefinition rightArm4 = rightArm3.addOrReplaceChild("rightArm4", CubeListBuilder.create().texOffs(19, 84).addBox(-0.5F, 0.3545F, -0.6306F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 7.4902F, 0.4612F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r262 = rightArm4.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(84, 19).addBox(-0.5F, -0.6107F, -0.9276F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.3233F, 4.4573F, -0.4036F, 1.0547F, -0.1344F, -0.1117F));

		PartDefinition cube_r263 = rightArm4.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(83, 55).addBox(-0.5F, -0.3712F, -1.0302F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(0.3233F, 4.4573F, -0.4036F, 0.7057F, -0.1344F, -0.1117F));

		PartDefinition cube_r264 = rightArm4.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(85, 12).addBox(-0.5F, -0.6107F, -0.9276F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.3F, 4.4573F, -0.4036F, 1.0547F, 0.1344F, 0.1117F));

		PartDefinition cube_r265 = rightArm4.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(0, 85).addBox(-0.5F, -0.3712F, -1.0302F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(-0.3F, 4.4573F, -0.4036F, 0.7057F, 0.1344F, 0.1117F));

		PartDefinition cube_r266 = rightArm4.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(107, 52).addBox(-0.6F, -1.0F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.3F, 0.895F, 0.6472F, 0.6343F, -0.1306F, 0.1752F));

		PartDefinition cube_r267 = rightArm4.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(107, 34).addBox(-6.7459F, -2.4069F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(6.8233F, 0.895F, 0.6472F, 0.6343F, 0.1306F, -0.1752F));

		PartDefinition neck3 = chest.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 4.9705F, -8.433F, 0.7243F, 0.0F, 0.0F));

		PartDefinition cube_r268 = neck3.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(88, 107).addBox(0.0F, -1.6F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.2935F, -1.5153F, -0.4014F, 0.0F, 0.0F));

		PartDefinition cube_r269 = neck3.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(46, 88).mirror().addBox(-1.9013F, -0.1751F, -0.5051F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-0.4738F, -0.1959F, -0.2473F, -0.1991F, -0.3617F, -0.8382F));

		PartDefinition cube_r270 = neck3.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(68, 6).mirror().addBox(-4.3135F, -1.1121F, -0.5051F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)).mirror(false), PartPose.offsetAndRotation(-0.4738F, -0.1959F, -0.2473F, 0.0372F, -0.4092F, -1.4497F));

		PartDefinition cube_r271 = neck3.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(69, 14).mirror().addBox(-6.2168F, -2.7815F, -0.5051F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-0.4738F, -0.1959F, -0.2473F, 0.2138F, -0.3535F, -1.9166F));

		PartDefinition cube_r272 = neck3.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(69, 14).addBox(3.2168F, -2.7815F, -0.5051F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.4738F, -0.1959F, -0.2473F, 0.2138F, 0.3535F, 1.9166F));

		PartDefinition cube_r273 = neck3.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(68, 6).addBox(1.3135F, -1.1121F, -0.5051F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(0.4738F, -0.1959F, -0.2473F, 0.0372F, 0.4092F, 1.4497F));

		PartDefinition cube_r274 = neck3.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(46, 88).addBox(-0.0987F, -0.1751F, -0.5051F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.4738F, -0.1959F, -0.2473F, -0.1991F, 0.3617F, 0.8382F));

		PartDefinition cube_r275 = neck3.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(82, 75).addBox(-0.5F, -0.9F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.012F)), PartPose.offsetAndRotation(0.0F, -0.6F, -1.9F, -0.5061F, 0.0F, 0.0F));

		PartDefinition neck2 = neck3.addOrReplaceChild("neck2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.9F, -1.5F, 0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r276 = neck2.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(12, 70).addBox(0.0F, -1.2874F, -0.9871F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.9F, -0.1F, -0.6283F, 0.0F, 0.0F));

		PartDefinition cube_r277 = neck2.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(9, 54).addBox(-0.5F, -0.1681F, 0.9279F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.2F, -1.9F, -0.9687F, 0.0F, 0.0F));

		PartDefinition neck = neck2.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -2.0807F, -1.6276F, -0.5061F, 0.0F, 0.0F));

		PartDefinition cube_r278 = neck.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(14, 88).addBox(0.0F, -1.0659F, -1.9411F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.8496F, -2.333F, 1.1393F, 0.2369F, 0.4714F));

		PartDefinition cube_r279 = neck.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(87, 87).addBox(0.0F, -1.0659F, -1.9411F, 0.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.8496F, -2.333F, 1.1393F, -0.2369F, -0.4714F));

		PartDefinition cube_r280 = neck.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(19, 43).addBox(0.0F, -0.9881F, 0.0149F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.7F, -1.2F, 0.9425F, 0.0F, 0.0F));

		PartDefinition cube_r281 = neck.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(72, 29).addBox(0.0F, -0.9851F, -0.0943F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.5F, 0.4F, 1.0123F, 0.0F, 0.0F));

		PartDefinition cube_r282 = neck.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(37, 69).addBox(-0.5F, -2.3753F, -0.4709F, 1.0F, 5.0F, 1.0F, new CubeDeformation(0.012F)), PartPose.offsetAndRotation(0.0F, -1.7F, -2.0F, 0.8727F, 0.0F, 0.0F));

		PartDefinition neck4 = neck.addOrReplaceChild("neck4", CubeListBuilder.create().texOffs(24, 88).addBox(-0.5F, -3.0F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -3.1671F, -3.6119F, 1.0559F, 0.0F, 0.0F));

		PartDefinition head = neck4.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -2.9621F, -0.8633F, -0.9163F, 0.0F, 0.0F));

		PartDefinition cube_r283 = head.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(63, 45).addBox(-0.5F, -0.2F, -1.8F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.0F, -4.3473F, -4.4099F, 1.309F, 0.0F, 0.0F));

		PartDefinition cube_r284 = head.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(44, 96).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, -4.3211F, -5.0093F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r285 = head.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(68, 74).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.0F, -4.0915F, -5.5636F, -1.1781F, 0.0F, 0.0F));

		PartDefinition cube_r286 = head.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(39, 96).addBox(-0.5F, -1.8F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, -3.7059F, -6.0233F, -2.4435F, 0.0F, 0.0F));

		PartDefinition cube_r287 = head.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(61, 74).addBox(-0.5F, -0.2F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.0F, -3.2462F, -6.4089F, 2.4435F, 0.0F, 0.0F));

		PartDefinition cube_r288 = head.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(34, 96).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, -2.7547F, -6.7531F, 0.9599F, 0.0F, 0.0F));

		PartDefinition cube_r289 = head.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(49, 100).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.0F, -2.2351F, -7.0531F, -0.5236F, 0.0F, 0.0F));

		PartDefinition cube_r290 = head.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(44, 100).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, -1.7029F, -7.3301F, -2.0508F, 0.0F, 0.0F));

		PartDefinition cube_r291 = head.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(54, 74).addBox(-0.5F, -0.8F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.0F, -0.2588F, -8.019F, -2.0159F, 0.0F, 0.0F));

		PartDefinition cube_r292 = head.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(42, 74).addBox(-0.5F, -0.8F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 1.283F, -8.4465F, -1.8413F, 0.0F, 0.0F));

		PartDefinition cube_r293 = head.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(49, 11).addBox(-0.5F, -0.8F, -2.8F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.0F, 3.8112F, -9.0535F, -1.8064F, 0.0F, 0.0F));

		PartDefinition cube_r294 = head.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(106, 3).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 4.4021F, -9.1577F, 2.9671F, 0.0F, 0.0F));

		PartDefinition cube_r295 = head.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(25, 105).addBox(-0.5F, -0.2F, 0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F))
				.texOffs(15, 105).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 5.5975F, -9.2623F, 1.4835F, 0.0F, 0.0F));

		PartDefinition cube_r296 = head.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(85, 59).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.204F)), PartPose.offsetAndRotation(0.0F, 5.96F, -9.4313F, 1.1345F, 0.0F, 0.0F));

		PartDefinition cube_r297 = head.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(85, 40).addBox(-0.5F, 1.7F, -4.05F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 2.0941F, -7.78F, 0.6981F, 0.0F, 0.0F));

		PartDefinition cube_r298 = head.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(0, 28).addBox(-0.5F, -1.2F, -0.2F, 1.0F, 2.0F, 5.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 5.742F, -7.4633F, 0.7243F, 0.0F, 0.0F));

		PartDefinition cube_r299 = head.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(52, 28).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 7.3568F, -7.5112F, 1.1606F, 0.0F, 0.0F));

		PartDefinition cube_r300 = head.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(24, 52).addBox(-0.5F, -0.6F, -4.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, 6.2458F, -7.0156F, 0.9861F, 0.0F, 0.0F));

		PartDefinition cube_r301 = head.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(49, 96).addBox(-0.5F, -0.0187F, 0.4093F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F))
				.texOffs(0, 89).addBox(-0.5F, -0.0187F, -0.0907F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, 0.085F, -7.5096F, 1.309F, 0.0F, 0.0F));

		PartDefinition cube_r302 = head.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(0, 42).addBox(-0.5F, -4.0186F, -0.0157F, 1.0F, 4.0F, 3.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 3.9487F, -8.5449F, -0.2618F, 0.0F, 0.0F));

		PartDefinition cube_r303 = head.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(19, 95).addBox(-0.5F, -1.8686F, -0.6157F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.0F, 5.8502F, -8.2709F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r304 = head.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(106, 98).addBox(-0.5F, -1.2437F, 0.5093F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.0F, 5.8918F, -8.4665F, 0.2094F, 0.0F, 0.0F));

		PartDefinition cube_r305 = head.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(45, 61).addBox(-1.5F, -0.9712F, -1.9745F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(0.5F, 1.2721F, -1.1778F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r306 = head.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(36, 61).addBox(-2.5F, 0.0322F, 0.0332F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(1.5F, 0.0509F, -2.0688F, 0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r307 = head.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(33, 46).addBox(-2.5F, 0.0546F, -1.9657F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(1.5F, -1.9491F, -2.3688F, 0.1484F, 0.0F, 0.0F));

		PartDefinition cube_r308 = head.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(63, 51).addBox(-1.5F, 0.0F, -2.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -2.857F, -5.9948F, 2.0769F, 0.0F, 0.0F));

		PartDefinition cube_r309 = head.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(69, 60).addBox(-2.0F, 0.0F, -1.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(69, 42).addBox(-2.0F, 0.7F, -1.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.5F, -3.6623F, -1.4983F, 0.9687F, 0.0F, 0.0F));

		PartDefinition cube_r310 = head.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(69, 17).addBox(-2.0F, 0.0F, 0.0F, 3.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -3.7928F, -2.4897F, -0.1309F, 0.0F, 0.0F));

		PartDefinition cube_r311 = head.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(69, 92).addBox(-1.5F, 0.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F))
				.texOffs(92, 58).addBox(-1.5F, 0.3F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.5F, -3.7928F, -2.4897F, -1.5272F, 0.0F, 0.0F));

		PartDefinition cube_r312 = head.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(17, 27).addBox(-1.5F, -3.0F, -0.2F, 2.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -3.4116F, -4.1226F, -1.7191F, 0.0F, 0.0F));

		PartDefinition cube_r313 = head.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(81, 36).addBox(-1.5F, -2.0F, -1.4F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.009F))
				.texOffs(26, 80).addBox(-1.5F, -2.0F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.5F, -3.3418F, -5.1202F, -2.8536F, 0.0F, 0.0F));

		PartDefinition cube_r314 = head.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(43, 23).addBox(-1.0F, -2.11F, -1.9792F, 2.0F, 4.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.0F, -1.6F, -4.3F, 0.9425F, 0.0F, 0.0F));

		PartDefinition cube_r315 = head.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(56, 78).addBox(-1.5F, 0.9395F, 0.5905F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.5F, -2.0279F, -1.0778F, -0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r316 = head.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(87, 63).addBox(-1.0F, -0.475F, -0.425F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.6416F, 0.2908F, -0.1134F, 0.0F, 0.0F));

		PartDefinition cube_r317 = head.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(51, 56).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 2.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.5584F, 1.0496F, -2.1293F, 0.0F, 0.0F));

		PartDefinition cube_r318 = head.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(61, 32).addBox(-1.0F, -0.65F, -1.05F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(0.0F, -0.2572F, 0.2373F, -1.3875F, 0.0F, 0.0F));

		PartDefinition cube_r319 = head.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(24, 46).addBox(-2.0F, -1.5754F, -0.193F, 2.0F, 3.0F, 2.0F, new CubeDeformation(0.005F)), PartPose.offsetAndRotation(1.0F, -1.7279F, -1.3778F, -1.0123F, 0.0F, 0.0F));

		PartDefinition leftFace = head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offset(0.6359F, 3.8361F, -8.5986F));

		PartDefinition cube_r320 = leftFace.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(22, 101).addBox(-0.625F, -0.475F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6391F, -7.0679F, 6.5394F, -0.1392F, 0.346F, -0.0475F));

		PartDefinition cube_r321 = leftFace.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(82, 101).addBox(0.1F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(-0.6359F, -3.0233F, 9.4893F, -1.3439F, 0.0F, 0.0F));

		PartDefinition cube_r322 = leftFace.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(9, 64).addBox(-0.5F, -2.0762F, -0.8392F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-0.5359F, -1.6796F, 5.3001F, -0.4974F, 0.2618F, 0.0F));

		PartDefinition cube_r323 = leftFace.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(68, 69).addBox(-0.5F, -0.6408F, -1.4783F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.5359F, -1.6796F, 5.3001F, 0.1571F, 0.2618F, 0.0F));

		PartDefinition cube_r324 = leftFace.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(96, 96).addBox(-0.8F, -1.8F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.3359F, -7.542F, 2.5754F, -2.4667F, 0.1945F, -0.237F));

		PartDefinition cube_r325 = leftFace.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(75, 28).addBox(-0.8F, -0.8F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-0.3359F, -7.9276F, 3.035F, -1.1946F, 0.1153F, -0.2835F));

		PartDefinition cube_r326 = leftFace.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(96, 92).addBox(-0.8F, -0.2F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.3359F, -8.1572F, 3.5893F, 0.0416F, 0.0131F, -0.3052F));

		PartDefinition cube_r327 = leftFace.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(45, 106).addBox(-0.8F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.3359F, 1.7614F, -0.6636F, 1.478F, 0.3477F, -0.0317F));

		PartDefinition cube_r328 = leftFace.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(40, 106).addBox(-0.8F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-0.3359F, 1.1637F, -0.6113F, 1.4793F, 0.3042F, -0.0275F));

		PartDefinition cube_r329 = leftFace.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(35, 106).addBox(-0.8F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.3359F, 0.566F, -0.559F, 2.9588F, 0.3006F, -0.0547F));

		PartDefinition cube_r330 = leftFace.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(52, 23).addBox(-0.8F, -0.8F, -2.8F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-0.3359F, -0.0249F, -0.4549F, -1.8174F, 0.2967F, -0.0735F));

		PartDefinition cube_r331 = leftFace.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(76, 9).addBox(-0.8F, -0.8F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.3359F, -2.5531F, 0.1521F, -1.8538F, 0.294F, -0.0841F));

		PartDefinition cube_r332 = leftFace.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(75, 73).addBox(-0.8F, -0.8F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-0.3359F, -4.0949F, 0.5797F, -2.0345F, 0.2749F, -0.1349F));

		PartDefinition cube_r333 = leftFace.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(59, 100).addBox(-0.8F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.3359F, -5.539F, 1.2685F, -2.0704F, 0.27F, -0.1446F));

		PartDefinition cube_r334 = leftFace.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(54, 100).addBox(-0.8F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-0.3359F, -6.0712F, 1.5456F, -0.5444F, 0.2635F, -0.1564F));

		PartDefinition cube_r335 = leftFace.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(97, 9).addBox(-0.8F, -0.2F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.3359F, -6.5908F, 1.8455F, 0.9375F, 0.2489F, -0.1789F));

		PartDefinition cube_r336 = leftFace.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(75, 69).addBox(-0.8F, -0.2F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-0.3359F, -7.0823F, 2.1897F, 2.42F, 0.2324F, -0.2F));

		PartDefinition cube_r337 = leftFace.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(0, 50).addBox(-0.5F, -0.657F, -1.0385F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0859F, 0.5666F, 2.3807F, 0.7351F, 0.1383F, 0.0712F));

		PartDefinition cube_r338 = leftFace.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(36, 23).addBox(-1.0F, 0.0F, -0.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.007F)), PartPose.offsetAndRotation(0.4564F, -0.7671F, 1.9587F, 1.0057F, -0.7246F, 0.53F));

		PartDefinition cube_r339 = leftFace.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(103, 31).addBox(-1.0F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(103, 28).addBox(-0.8F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.1262F, -5.2126F, 9.5942F, 2.3952F, -0.0132F, 0.0886F));

		PartDefinition cube_r340 = leftFace.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(103, 18).addBox(-0.8F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5965F, -4.9172F, 9.367F, 2.6654F, -0.5989F, -0.727F));

		PartDefinition cube_r341 = leftFace.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(10, 103).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4239F, -4.4646F, 8.903F, -2.36F, -0.1421F, -0.1461F));

		PartDefinition cube_r342 = leftFace.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(68, 0).addBox(-0.8F, -1.5F, -1.8F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-0.3359F, -7.8469F, 5.4445F, 1.3206F, -0.0779F, -0.2956F));

		PartDefinition cube_r343 = leftFace.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(102, 86).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.4928F, -4.7711F, 8.1147F, -1.1382F, -0.1421F, -0.1461F));

		PartDefinition cube_r344 = leftFace.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(54, 96).addBox(-0.5F, -0.5F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5442F, -4.0903F, 8.4521F, -0.7019F, -0.1421F, -0.1461F));

		PartDefinition cube_r345 = leftFace.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(82, 0).addBox(-1.25F, -1.3F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5384F, -3.2093F, 8.2426F, 0.6232F, 0.1741F, 0.03F));

		PartDefinition cube_r346 = leftFace.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(76, 89).addBox(-0.25F, -0.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5384F, -3.2093F, 8.2426F, 0.4051F, 0.1741F, 0.03F));

		PartDefinition cube_r347 = leftFace.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(101, 94).addBox(-0.6701F, -0.5F, 0.3858F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.3972F, -3.7722F, 6.7183F, -0.1415F, -0.3825F, 0.1024F));

		PartDefinition cube_r348 = leftFace.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(104, 56).addBox(-0.8F, -0.5F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(1.3972F, -3.7722F, 6.7183F, -0.133F, -0.1664F, 0.0715F));

		PartDefinition cube_r349 = leftFace.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(104, 21).addBox(-0.4711F, -0.484F, -0.6651F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.0552F, -3.6258F, 6.4777F, -1.5605F, 0.0077F, 0.0705F));

		PartDefinition cube_r350 = leftFace.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(101, 91).addBox(-0.8F, -0.5F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.394F, -3.779F, 6.2475F, -2.8134F, 0.1818F, 0.1153F));

		PartDefinition cube_r351 = leftFace.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(25, 66).addBox(-1.0F, -0.45F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.3877F, -6.4357F, 7.7311F, -0.3435F, -0.0549F, -0.0993F));

		PartDefinition cube_r352 = leftFace.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(43, 65).addBox(-1.0F, -0.675F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.3877F, -6.4357F, 7.7311F, -0.6053F, -0.0549F, -0.0993F));

		PartDefinition cube_r353 = leftFace.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(34, 65).addBox(-1.7957F, 0.0495F, 1.4107F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.252F, -7.0773F, 5.4271F, -0.169F, -0.0549F, -0.0993F));

		PartDefinition cube_r354 = leftFace.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(5, 90).addBox(-1.0F, -0.475F, -0.425F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.3613F, -7.1053F, 7.0011F, 0.9655F, -0.0549F, -0.0993F));

		PartDefinition cube_r355 = leftFace.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(91, 31).addBox(-1.8F, -0.2F, -0.8F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.1415F, -7.3081F, 6.7317F, 1.0773F, -1.166F, 0.4889F));

		PartDefinition cube_r356 = leftFace.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(43, 91).addBox(-1.8F, -0.2F, -1.4F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(36, 91).addBox(-1.8F, -0.2F, -0.8F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5852F, -7.604F, 5.2611F, 2.1528F, -1.2057F, -0.8784F));

		PartDefinition cube_r357 = leftFace.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(29, 91).addBox(-1.8F, -0.2F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.1938F, -7.0229F, 6.6546F, 0.8592F, -1.166F, 0.4889F));

		PartDefinition cube_r358 = leftFace.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(89, 75).addBox(-1.7957F, 0.9564F, -0.0807F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(89, 72).addBox(-1.7957F, 0.9564F, -0.6807F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.252F, -7.0773F, 5.4271F, 1.1836F, -0.0549F, -0.0993F));

		PartDefinition cube_r359 = leftFace.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(91, 19).addBox(-1.8F, -0.2F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.2269F, -6.9994F, 6.0215F, -0.3991F, 0.017F, 0.4407F));

		PartDefinition cube_r360 = leftFace.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(90, 55).addBox(-1.8F, -0.2F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.2244F, -6.8733F, 6.2936F, -0.4046F, 0.1616F, 0.3791F));

		PartDefinition cube_r361 = leftFace.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(89, 69).addBox(-1.8F, -0.3804F, 0.3722F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.252F, -7.0773F, 5.4271F, -0.4308F, -0.0549F, -0.0993F));

		PartDefinition cube_r362 = leftFace.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(27, 102).addBox(-1.4F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(15, 102).addBox(-0.8F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.252F, -7.0773F, 5.4271F, -1.7068F, 0.0149F, 0.4199F));

		PartDefinition cube_r363 = leftFace.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(69, 89).addBox(-1.8F, -0.8F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.252F, -7.0773F, 5.4271F, -1.6962F, -0.0549F, -0.0993F));

		PartDefinition cube_r364 = leftFace.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(102, 37).addBox(-0.8F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.1612F, -6.9736F, 4.8431F, -2.9205F, 0.07F, 0.4173F));

		PartDefinition cube_r365 = leftFace.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(89, 66).addBox(-1.8F, -0.8F, -0.8F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.1612F, -6.9736F, 4.8431F, -2.9842F, 0.1708F, -0.1006F));

		PartDefinition cube_r366 = leftFace.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(102, 53).addBox(-0.8F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.1612F, -6.9736F, 4.8431F, 2.1198F, 0.0973F, 0.4206F));

		PartDefinition cube_r367 = leftFace.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(91, 47).addBox(-1.8F, -0.2F, -0.8F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.1062F, -6.6528F, 4.3391F, 1.1347F, -0.0872F, 0.3056F));

		PartDefinition cube_r368 = leftFace.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(91, 44).addBox(-1.8F, -0.2F, -0.8F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.1062F, -6.6528F, 4.3391F, 2.1383F, -0.0872F, 0.3056F));

		PartDefinition cube_r369 = leftFace.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(89, 28).addBox(-1.8F, -0.2F, -0.8F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(1.1062F, -6.6528F, 4.3391F, 2.1209F, 0.1708F, -0.1006F));

		PartDefinition cube_r370 = leftFace.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(89, 0).addBox(-0.975F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.3262F, -6.2801F, 4.6097F, 1.0178F, 0.2398F, 0.0411F));

		PartDefinition cube_r371 = leftFace.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(0, 65).addBox(-1.5F, -0.546F, -1.6562F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.7796F, -5.9932F, 4.413F, 1.4331F, 0.2399F, 0.1459F));

		PartDefinition cube_r372 = leftFace.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(57, 91).addBox(-1.8F, 0.4F, -0.8F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(50, 91).addBox(-1.8F, -0.2F, -0.8F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.8909F, -5.5519F, 3.9476F, 2.3804F, -1.1826F, 0.2712F));

		PartDefinition cube_r373 = leftFace.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(67, 10).addBox(-1.8F, -0.2F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.883F, -4.7563F, 3.8635F, 1.2895F, -1.1826F, 0.2712F));

		PartDefinition cube_r374 = leftFace.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(0, 81).addBox(-0.6141F, -1.2677F, -0.6882F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.9085F, -4.3322F, 4.9081F, 1.4634F, 0.1987F, -0.0113F));

		PartDefinition cube_r375 = leftFace.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(102, 8).addBox(-0.6141F, -1.1549F, -0.0423F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.9085F, -4.3322F, 4.9081F, 1.7688F, 0.1987F, -0.0113F));

		PartDefinition cube_r376 = leftFace.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(5, 102).addBox(-0.6141F, -0.9697F, -0.2509F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.9085F, -4.3322F, 4.9081F, 2.3361F, 0.1987F, -0.0113F));

		PartDefinition cube_r377 = leftFace.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(0, 102).addBox(-0.6141F, -0.8083F, -0.421F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.9085F, -4.3322F, 4.9081F, 2.9033F, 0.1987F, -0.0113F));

		PartDefinition cube_r378 = leftFace.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(18, 57).addBox(-0.6141F, -0.7598F, -0.5408F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.9085F, -4.3322F, 4.9081F, -2.8126F, 0.1987F, -0.0113F));

		PartDefinition cube_r379 = leftFace.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(80, 63).addBox(-0.4815F, -0.7119F, 0.1816F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.353F)), PartPose.offsetAndRotation(1.1008F, -5.1494F, 5.8407F, -2.289F, 0.1987F, -0.0113F));

		PartDefinition cube_r380 = leftFace.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(47, 80).addBox(-0.4815F, -0.7908F, 0.1486F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(1.1008F, -5.1494F, 5.8407F, -2.4636F, 0.1987F, -0.0113F));

		PartDefinition cube_r381 = leftFace.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(92, 103).addBox(-0.3062F, -0.8439F, -1.6531F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.345F))
				.texOffs(103, 81).addBox(-0.3062F, -0.8439F, -1.3531F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.345F)), PartPose.offsetAndRotation(1.1008F, -5.1494F, 5.8407F, -2.0517F, 0.0187F, -0.2369F));

		PartDefinition cube_r382 = leftFace.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(103, 78).addBox(-0.4815F, -0.6691F, -1.1923F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.345F))
				.texOffs(103, 75).addBox(-0.4815F, -0.6691F, -0.8923F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.345F))
				.texOffs(62, 103).addBox(-0.4815F, -0.6691F, -0.5923F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.345F)), PartPose.offsetAndRotation(1.1008F, -5.1494F, 5.8407F, -2.2546F, 0.1265F, -0.0268F));

		PartDefinition cube_r383 = leftFace.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(57, 103).addBox(-0.4815F, -0.6739F, -0.3345F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.345F))
				.texOffs(101, 100).addBox(-0.4815F, -0.6739F, -0.0344F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.345F)), PartPose.offsetAndRotation(1.1008F, -5.1494F, 5.8407F, -2.2454F, 0.1987F, -0.0113F));

		PartDefinition cube_r384 = leftFace.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(101, 97).addBox(-0.6141F, -0.946F, -0.3811F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.9085F, -4.3322F, 4.9081F, -2.4636F, 0.1987F, -0.0113F));

		PartDefinition cube_r385 = leftFace.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(89, 23).addBox(-0.8F, -0.2284F, -0.4489F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.2729F, -3.6489F, 5.6745F, -1.3291F, 0.1987F, 0.1196F));

		PartDefinition cube_r386 = leftFace.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(77, 81).addBox(-0.8F, -0.2F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.8819F, -3.528F, 3.5806F, 1.3811F, 0.0992F, -0.0294F));

		PartDefinition cube_r387 = leftFace.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(27, 57).addBox(-0.8F, -0.2F, -0.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.8205F, -3.7691F, 3.0346F, 1.1542F, 0.0992F, -0.0294F));

		PartDefinition cube_r388 = leftFace.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(70, 81).addBox(-1.0F, 0.0F, -0.025F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.8205F, -3.7691F, 3.0346F, 0.9821F, -0.7596F, 0.4454F));

		PartDefinition cube_r389 = leftFace.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(64, 89).addBox(-1.0F, -1.5F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.6529F, -2.3582F, 2.5539F, -0.4578F, -0.7596F, 0.4454F));

		PartDefinition cube_r390 = leftFace.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(61, 64).addBox(-0.5F, -1.5F, -0.8F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.2445F, -2.1278F, 3.3726F, -0.3295F, 0.1383F, 0.0712F));

		PartDefinition cube_r391 = leftFace.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(54, 64).addBox(-0.5F, -3.0F, -2.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.2683F, -0.3749F, 4.4388F, -0.1986F, 0.1383F, 0.0712F));

		PartDefinition cube_r392 = leftFace.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(77, 4).addBox(-0.5F, 0.075F, -1.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.1559F, -1.1161F, 3.2541F, 0.325F, 0.1383F, 0.0712F));

		PartDefinition cube_r393 = leftFace.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(12, 96).addBox(-0.5F, -0.8801F, 0.6075F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.0859F, 0.5666F, 2.3807F, 1.154F, 0.1383F, 0.0712F));

		PartDefinition cube_r394 = leftFace.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(96, 100).addBox(-0.5F, -1.3074F, -1.3316F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.0859F, 0.5666F, 2.3807F, 1.7387F, 0.1383F, 0.0712F));

		PartDefinition cube_r395 = leftFace.addOrReplaceChild("cube_r395", CubeListBuilder.create().texOffs(87, 101).addBox(-1.0F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.2215F, 0.9329F, 1.1433F, 1.2021F, -0.6792F, -1.0955F));

		PartDefinition cube_r396 = leftFace.addOrReplaceChild("cube_r396", CubeListBuilder.create().texOffs(42, 51).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.1007F, 0.5163F, 2.2491F, 0.8224F, 0.1383F, 0.0712F));

		PartDefinition cube_r397 = leftFace.addOrReplaceChild("cube_r397", CubeListBuilder.create().texOffs(61, 36).addBox(-0.997F, -0.003F, -0.003F, 1.0F, 1.0F, 0.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.1929F, 0.5896F, 0.785F, -0.7474F, -0.5101F, 0.896F));

		PartDefinition cube_r398 = leftFace.addOrReplaceChild("cube_r398", CubeListBuilder.create().texOffs(63, 78).addBox(-0.997F, -0.003F, -0.003F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.1929F, 0.5896F, 0.785F, 0.6442F, -0.5682F, 0.8201F));

		PartDefinition cube_r399 = leftFace.addOrReplaceChild("cube_r399", CubeListBuilder.create().texOffs(98, 77).addBox(-0.9189F, -0.321F, -1.1712F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.199F)), PartPose.offsetAndRotation(0.1241F, 4.7638F, -0.3949F, 0.9943F, -0.2133F, 0.521F));

		PartDefinition cube_r400 = leftFace.addOrReplaceChild("cube_r400", CubeListBuilder.create().texOffs(98, 50).addBox(-0.8566F, -0.3599F, -1.1712F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(70, 78).addBox(-0.8566F, -0.2599F, -1.1712F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.199F))
				.texOffs(54, 61).addBox(-0.8566F, -0.2599F, -0.7712F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.1241F, 4.7638F, -0.3949F, 1.0013F, 0.1551F, 0.2857F));

		PartDefinition cube_r401 = leftFace.addOrReplaceChild("cube_r401", CubeListBuilder.create().texOffs(74, 98).addBox(-0.8F, -0.2F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.0331F, 4.9179F, -0.7156F, 1.2615F, -0.2194F, 0.4379F));

		PartDefinition cube_r402 = leftFace.addOrReplaceChild("cube_r402", CubeListBuilder.create().texOffs(98, 19).addBox(-0.8566F, -0.4469F, -0.7951F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.1241F, 4.7638F, -0.3949F, 1.2194F, 0.1551F, 0.2857F));

		PartDefinition cube_r403 = leftFace.addOrReplaceChild("cube_r403", CubeListBuilder.create().texOffs(78, 59).addBox(-0.2445F, 0.5957F, -0.1917F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.3164F, 3.1751F, -0.6005F, 1.2305F, 0.0F, 0.0F));

		PartDefinition cube_r404 = leftFace.addOrReplaceChild("cube_r404", CubeListBuilder.create().texOffs(84, 48).addBox(-0.3F, -0.55F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(-0.4359F, 2.7359F, -0.2351F, 1.6581F, 0.0F, 0.0F));

		PartDefinition cube_r405 = leftFace.addOrReplaceChild("cube_r405", CubeListBuilder.create().texOffs(106, 59).addBox(-0.8196F, -0.3063F, -0.2213F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.214F)), PartPose.offsetAndRotation(0.0836F, 2.5831F, -0.4864F, 1.8762F, 0.0F, -0.0698F));

		PartDefinition cube_r406 = leftFace.addOrReplaceChild("cube_r406", CubeListBuilder.create().texOffs(49, 40).addBox(-0.8196F, -0.6764F, 0.1134F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.0836F, 2.5831F, -0.4864F, 1.0908F, 0.0F, -0.0698F));

		PartDefinition cube_r407 = leftFace.addOrReplaceChild("cube_r407", CubeListBuilder.create().texOffs(65, 106).addBox(-0.8F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.2641F, 3.0226F, -0.2171F, -0.0086F, -0.653F, 0.5536F));

		PartDefinition cube_r408 = leftFace.addOrReplaceChild("cube_r408", CubeListBuilder.create().texOffs(9, 59).addBox(-0.8F, -0.2F, -1.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.2641F, 2.3633F, 0.236F, 0.7768F, -0.653F, 0.5536F));

		PartDefinition cube_r409 = leftFace.addOrReplaceChild("cube_r409", CubeListBuilder.create().texOffs(59, 5).addBox(-0.5F, -1.55F, -0.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.21F))
				.texOffs(59, 0).addBox(-0.5F, -1.2F, -0.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.213F)), PartPose.offsetAndRotation(-0.0359F, 3.7872F, 0.8955F, 0.9687F, 0.0F, 0.0F));

		PartDefinition cube_r410 = leftFace.addOrReplaceChild("cube_r410", CubeListBuilder.create().texOffs(106, 62).addBox(-0.8F, -0.2F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.219F, 3.2768F, -0.2675F, 1.2943F, -0.2674F, 0.1946F));

		PartDefinition cube_r411 = leftFace.addOrReplaceChild("cube_r411", CubeListBuilder.create().texOffs(102, 34).addBox(-1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.8641F, -7.6289F, 6.1089F, -1.535F, 0.263F, -0.0244F));

		PartDefinition cube_r412 = leftFace.addOrReplaceChild("cube_r412", CubeListBuilder.create().texOffs(60, 106).addBox(-0.5F, -1.0F, 1.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F))
				.texOffs(84, 79).addBox(-0.5F, -1.0F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.213F)), PartPose.offsetAndRotation(-0.2314F, 4.9946F, 0.1019F, 1.3038F, 0.0691F, 0.1008F));

		PartDefinition cube_r413 = leftFace.addOrReplaceChild("cube_r413", CubeListBuilder.create().texOffs(84, 83).addBox(-0.8F, -0.2F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.1384F, 3.9473F, -0.4517F, 1.2943F, -0.2674F, 0.1946F));

		PartDefinition cube_r414 = leftFace.addOrReplaceChild("cube_r414", CubeListBuilder.create().texOffs(47, 84).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(-0.2314F, 4.9946F, 0.1019F, 1.1292F, 0.0691F, 0.1008F));

		PartDefinition cube_r415 = leftFace.addOrReplaceChild("cube_r415", CubeListBuilder.create().texOffs(19, 0).addBox(-1.0F, -1.0F, -5.8F, 1.0F, 2.0F, 6.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.3641F, -4.6652F, 2.3499F, 1.325F, 0.0399F, 0.0797F));

		PartDefinition rightFace = head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offset(-0.6359F, 3.8361F, -8.5986F));

		PartDefinition cube_r416 = rightFace.addOrReplaceChild("cube_r416", CubeListBuilder.create().texOffs(22, 101).mirror().addBox(-0.375F, -0.475F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.6391F, -7.0679F, 6.5394F, -0.1392F, -0.346F, 0.0475F));

		PartDefinition cube_r417 = rightFace.addOrReplaceChild("cube_r417", CubeListBuilder.create().texOffs(82, 101).mirror().addBox(-1.1F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.6359F, -3.0233F, 9.4893F, -1.3439F, 0.0F, 0.0F));

		PartDefinition cube_r418 = rightFace.addOrReplaceChild("cube_r418", CubeListBuilder.create().texOffs(9, 64).mirror().addBox(-0.5F, -2.0762F, -0.8392F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(0.5359F, -1.6796F, 5.3001F, -0.4974F, -0.2618F, 0.0F));

		PartDefinition cube_r419 = rightFace.addOrReplaceChild("cube_r419", CubeListBuilder.create().texOffs(68, 69).mirror().addBox(-0.5F, -0.6408F, -1.4783F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.5359F, -1.6796F, 5.3001F, 0.1571F, -0.2618F, 0.0F));

		PartDefinition cube_r420 = rightFace.addOrReplaceChild("cube_r420", CubeListBuilder.create().texOffs(96, 96).mirror().addBox(-0.2F, -1.8F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.3359F, -7.542F, 2.5754F, -2.4667F, -0.1945F, 0.237F));

		PartDefinition cube_r421 = rightFace.addOrReplaceChild("cube_r421", CubeListBuilder.create().texOffs(75, 28).mirror().addBox(-0.2F, -0.8F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(0.3359F, -7.9276F, 3.035F, -1.1946F, -0.1153F, 0.2835F));

		PartDefinition cube_r422 = rightFace.addOrReplaceChild("cube_r422", CubeListBuilder.create().texOffs(96, 92).mirror().addBox(-0.2F, -0.2F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.3359F, -8.1572F, 3.5893F, 0.0416F, -0.0131F, 0.3052F));

		PartDefinition cube_r423 = rightFace.addOrReplaceChild("cube_r423", CubeListBuilder.create().texOffs(45, 106).mirror().addBox(-0.2F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.3359F, 1.7614F, -0.6636F, 1.478F, -0.3477F, 0.0317F));

		PartDefinition cube_r424 = rightFace.addOrReplaceChild("cube_r424", CubeListBuilder.create().texOffs(40, 106).mirror().addBox(-0.2F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(0.3359F, 1.1637F, -0.6113F, 1.4793F, -0.3042F, 0.0275F));

		PartDefinition cube_r425 = rightFace.addOrReplaceChild("cube_r425", CubeListBuilder.create().texOffs(35, 106).mirror().addBox(-0.2F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.3359F, 0.566F, -0.559F, 2.9588F, -0.3006F, 0.0547F));

		PartDefinition cube_r426 = rightFace.addOrReplaceChild("cube_r426", CubeListBuilder.create().texOffs(52, 23).mirror().addBox(-0.2F, -0.8F, -2.8F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(0.3359F, -0.0249F, -0.4549F, -1.8174F, -0.2967F, 0.0735F));

		PartDefinition cube_r427 = rightFace.addOrReplaceChild("cube_r427", CubeListBuilder.create().texOffs(76, 9).mirror().addBox(-0.2F, -0.8F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.3359F, -2.5531F, 0.1521F, -1.8538F, -0.294F, 0.0841F));

		PartDefinition cube_r428 = rightFace.addOrReplaceChild("cube_r428", CubeListBuilder.create().texOffs(75, 73).mirror().addBox(-0.2F, -0.8F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(0.3359F, -4.0949F, 0.5797F, -2.0345F, -0.2749F, 0.1349F));

		PartDefinition cube_r429 = rightFace.addOrReplaceChild("cube_r429", CubeListBuilder.create().texOffs(59, 100).mirror().addBox(-0.2F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.3359F, -5.539F, 1.2685F, -2.0704F, -0.27F, 0.1446F));

		PartDefinition cube_r430 = rightFace.addOrReplaceChild("cube_r430", CubeListBuilder.create().texOffs(54, 100).mirror().addBox(-0.2F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(0.3359F, -6.0712F, 1.5456F, -0.5444F, -0.2635F, 0.1564F));

		PartDefinition cube_r431 = rightFace.addOrReplaceChild("cube_r431", CubeListBuilder.create().texOffs(97, 9).mirror().addBox(-0.2F, -0.2F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.3359F, -6.5908F, 1.8455F, 0.9375F, -0.2489F, 0.1789F));

		PartDefinition cube_r432 = rightFace.addOrReplaceChild("cube_r432", CubeListBuilder.create().texOffs(75, 69).mirror().addBox(-0.2F, -0.2F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(0.3359F, -7.0823F, 2.1897F, 2.42F, -0.2324F, 0.2F));

		PartDefinition cube_r433 = rightFace.addOrReplaceChild("cube_r433", CubeListBuilder.create().texOffs(0, 50).mirror().addBox(-0.5F, -0.657F, -1.0385F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0859F, 0.5666F, 2.3807F, 0.7351F, -0.1383F, -0.0712F));

		PartDefinition cube_r434 = rightFace.addOrReplaceChild("cube_r434", CubeListBuilder.create().texOffs(36, 23).mirror().addBox(0.0F, 0.0F, -0.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.007F)).mirror(false), PartPose.offsetAndRotation(-0.4564F, -0.7671F, 1.9587F, 1.0057F, 0.7246F, -0.53F));

		PartDefinition cube_r435 = rightFace.addOrReplaceChild("cube_r435", CubeListBuilder.create().texOffs(103, 31).mirror().addBox(0.0F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(103, 28).mirror().addBox(-0.2F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.1262F, -5.2126F, 9.5942F, 2.3952F, 0.0132F, -0.0886F));

		PartDefinition cube_r436 = rightFace.addOrReplaceChild("cube_r436", CubeListBuilder.create().texOffs(103, 18).mirror().addBox(-0.2F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.5965F, -4.9172F, 9.367F, 2.6654F, 0.5989F, 0.727F));

		PartDefinition cube_r437 = rightFace.addOrReplaceChild("cube_r437", CubeListBuilder.create().texOffs(10, 103).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4239F, -4.4646F, 8.903F, -2.36F, 0.1421F, 0.1461F));

		PartDefinition cube_r438 = rightFace.addOrReplaceChild("cube_r438", CubeListBuilder.create().texOffs(68, 0).mirror().addBox(-0.2F, -1.5F, -1.8F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(0.3359F, -7.8469F, 5.4445F, 1.3206F, 0.0779F, 0.2956F));

		PartDefinition cube_r439 = rightFace.addOrReplaceChild("cube_r439", CubeListBuilder.create().texOffs(102, 86).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.4928F, -4.7711F, 8.1147F, -1.1382F, 0.1421F, 0.1461F));

		PartDefinition cube_r440 = rightFace.addOrReplaceChild("cube_r440", CubeListBuilder.create().texOffs(54, 96).mirror().addBox(-0.5F, -0.5F, -0.9F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.5442F, -4.0903F, 8.4521F, -0.7019F, 0.1421F, 0.1461F));

		PartDefinition cube_r441 = rightFace.addOrReplaceChild("cube_r441", CubeListBuilder.create().texOffs(82, 0).mirror().addBox(-0.75F, -1.3F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.5384F, -3.2093F, 8.2426F, 0.6232F, -0.1741F, -0.03F));

		PartDefinition cube_r442 = rightFace.addOrReplaceChild("cube_r442", CubeListBuilder.create().texOffs(76, 89).mirror().addBox(-0.75F, -0.5F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.5384F, -3.2093F, 8.2426F, 0.4051F, -0.1741F, -0.03F));

		PartDefinition cube_r443 = rightFace.addOrReplaceChild("cube_r443", CubeListBuilder.create().texOffs(101, 94).mirror().addBox(-0.3299F, -0.5F, 0.3858F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.3972F, -3.7722F, 6.7183F, -0.1415F, 0.3825F, -0.1024F));

		PartDefinition cube_r444 = rightFace.addOrReplaceChild("cube_r444", CubeListBuilder.create().texOffs(104, 56).mirror().addBox(-0.2F, -0.5F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-1.3972F, -3.7722F, 6.7183F, -0.133F, 0.1664F, -0.0715F));

		PartDefinition cube_r445 = rightFace.addOrReplaceChild("cube_r445", CubeListBuilder.create().texOffs(104, 21).mirror().addBox(-0.5289F, -0.484F, -0.6651F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.0552F, -3.6258F, 6.4777F, -1.5605F, -0.0077F, -0.0705F));

		PartDefinition cube_r446 = rightFace.addOrReplaceChild("cube_r446", CubeListBuilder.create().texOffs(101, 91).mirror().addBox(-0.2F, -0.5F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.394F, -3.779F, 6.2475F, -2.8134F, -0.1818F, -0.1153F));

		PartDefinition cube_r447 = rightFace.addOrReplaceChild("cube_r447", CubeListBuilder.create().texOffs(25, 66).mirror().addBox(-1.0F, -0.45F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.3877F, -6.4357F, 7.7311F, -0.3435F, 0.0549F, 0.0993F));

		PartDefinition cube_r448 = rightFace.addOrReplaceChild("cube_r448", CubeListBuilder.create().texOffs(43, 65).mirror().addBox(-1.0F, -0.675F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.3877F, -6.4357F, 7.7311F, -0.6053F, 0.0549F, 0.0993F));

		PartDefinition cube_r449 = rightFace.addOrReplaceChild("cube_r449", CubeListBuilder.create().texOffs(34, 65).mirror().addBox(-0.2043F, 0.0495F, 1.4107F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.252F, -7.0773F, 5.4271F, -0.169F, 0.0549F, 0.0993F));

		PartDefinition cube_r450 = rightFace.addOrReplaceChild("cube_r450", CubeListBuilder.create().texOffs(5, 90).mirror().addBox(-1.0F, -0.475F, -0.425F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.3613F, -7.1053F, 7.0011F, 0.9655F, 0.0549F, 0.0993F));

		PartDefinition cube_r451 = rightFace.addOrReplaceChild("cube_r451", CubeListBuilder.create().texOffs(91, 31).mirror().addBox(-0.2F, -0.2F, -0.8F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.1415F, -7.3081F, 6.7317F, 1.0773F, 1.166F, -0.4889F));

		PartDefinition cube_r452 = rightFace.addOrReplaceChild("cube_r452", CubeListBuilder.create().texOffs(43, 91).mirror().addBox(-0.2F, -0.2F, -1.4F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(36, 91).mirror().addBox(-0.2F, -0.2F, -0.8F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.5852F, -7.604F, 5.2611F, 2.1528F, 1.2057F, 0.8784F));

		PartDefinition cube_r453 = rightFace.addOrReplaceChild("cube_r453", CubeListBuilder.create().texOffs(29, 91).mirror().addBox(-0.2F, -0.2F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.1938F, -7.0229F, 6.6546F, 0.8592F, 1.166F, -0.4889F));

		PartDefinition cube_r454 = rightFace.addOrReplaceChild("cube_r454", CubeListBuilder.create().texOffs(89, 75).mirror().addBox(-0.2043F, 0.9564F, -0.0807F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(89, 72).mirror().addBox(-0.2043F, 0.9564F, -0.6807F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.252F, -7.0773F, 5.4271F, 1.1836F, 0.0549F, 0.0993F));

		PartDefinition cube_r455 = rightFace.addOrReplaceChild("cube_r455", CubeListBuilder.create().texOffs(91, 19).mirror().addBox(-0.2F, -0.2F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.2269F, -6.9994F, 6.0215F, -0.3991F, -0.017F, -0.4407F));

		PartDefinition cube_r456 = rightFace.addOrReplaceChild("cube_r456", CubeListBuilder.create().texOffs(90, 55).mirror().addBox(-0.2F, -0.2F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.2244F, -6.8733F, 6.2936F, -0.4046F, -0.1616F, -0.3791F));

		PartDefinition cube_r457 = rightFace.addOrReplaceChild("cube_r457", CubeListBuilder.create().texOffs(89, 69).mirror().addBox(-0.2F, -0.3804F, 0.3722F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.252F, -7.0773F, 5.4271F, -0.4308F, 0.0549F, 0.0993F));

		PartDefinition cube_r458 = rightFace.addOrReplaceChild("cube_r458", CubeListBuilder.create().texOffs(27, 102).mirror().addBox(0.4F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(15, 102).mirror().addBox(-0.2F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.252F, -7.0773F, 5.4271F, -1.7068F, -0.0149F, -0.4199F));

		PartDefinition cube_r459 = rightFace.addOrReplaceChild("cube_r459", CubeListBuilder.create().texOffs(69, 89).mirror().addBox(-0.2F, -0.8F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.252F, -7.0773F, 5.4271F, -1.6962F, 0.0549F, 0.0993F));

		PartDefinition cube_r460 = rightFace.addOrReplaceChild("cube_r460", CubeListBuilder.create().texOffs(102, 37).mirror().addBox(-0.2F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.1612F, -6.9736F, 4.8431F, -2.9205F, -0.07F, -0.4173F));

		PartDefinition cube_r461 = rightFace.addOrReplaceChild("cube_r461", CubeListBuilder.create().texOffs(89, 66).mirror().addBox(-0.2F, -0.8F, -0.8F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.1612F, -6.9736F, 4.8431F, -2.9842F, -0.1708F, 0.1006F));

		PartDefinition cube_r462 = rightFace.addOrReplaceChild("cube_r462", CubeListBuilder.create().texOffs(102, 53).mirror().addBox(-0.2F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.1612F, -6.9736F, 4.8431F, 2.1198F, -0.0973F, -0.4206F));

		PartDefinition cube_r463 = rightFace.addOrReplaceChild("cube_r463", CubeListBuilder.create().texOffs(91, 47).mirror().addBox(-0.2F, -0.2F, -0.8F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.1062F, -6.6528F, 4.3391F, 1.1347F, 0.0872F, -0.3056F));

		PartDefinition cube_r464 = rightFace.addOrReplaceChild("cube_r464", CubeListBuilder.create().texOffs(91, 44).mirror().addBox(-0.2F, -0.2F, -0.8F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.1062F, -6.6528F, 4.3391F, 2.1383F, 0.0872F, -0.3056F));

		PartDefinition cube_r465 = rightFace.addOrReplaceChild("cube_r465", CubeListBuilder.create().texOffs(89, 28).mirror().addBox(-0.2F, -0.2F, -0.8F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-1.1062F, -6.6528F, 4.3391F, 2.1209F, -0.1708F, 0.1006F));

		PartDefinition cube_r466 = rightFace.addOrReplaceChild("cube_r466", CubeListBuilder.create().texOffs(89, 0).mirror().addBox(-1.025F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.3262F, -6.2801F, 4.6097F, 1.0178F, -0.2398F, -0.0411F));

		PartDefinition cube_r467 = rightFace.addOrReplaceChild("cube_r467", CubeListBuilder.create().texOffs(0, 65).mirror().addBox(-0.5F, -0.546F, -1.6562F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.7796F, -5.9932F, 4.413F, 1.4331F, -0.2399F, -0.1459F));

		PartDefinition cube_r468 = rightFace.addOrReplaceChild("cube_r468", CubeListBuilder.create().texOffs(57, 91).mirror().addBox(-0.2F, 0.4F, -0.8F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(50, 91).mirror().addBox(-0.2F, -0.2F, -0.8F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.8909F, -5.5519F, 3.9476F, 2.3804F, 1.1826F, -0.2712F));

		PartDefinition cube_r469 = rightFace.addOrReplaceChild("cube_r469", CubeListBuilder.create().texOffs(67, 10).mirror().addBox(-0.2F, -0.2F, -1.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.883F, -4.7563F, 3.8635F, 1.2895F, 1.1826F, -0.2712F));

		PartDefinition cube_r470 = rightFace.addOrReplaceChild("cube_r470", CubeListBuilder.create().texOffs(0, 81).mirror().addBox(-0.3859F, -1.2677F, -0.6882F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.9085F, -4.3322F, 4.9081F, 1.4634F, -0.1987F, 0.0113F));

		PartDefinition cube_r471 = rightFace.addOrReplaceChild("cube_r471", CubeListBuilder.create().texOffs(102, 8).mirror().addBox(-0.3859F, -1.1549F, -0.0423F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.9085F, -4.3322F, 4.9081F, 1.7688F, -0.1987F, 0.0113F));

		PartDefinition cube_r472 = rightFace.addOrReplaceChild("cube_r472", CubeListBuilder.create().texOffs(5, 102).mirror().addBox(-0.3859F, -0.9697F, -0.2509F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.9085F, -4.3322F, 4.9081F, 2.3361F, -0.1987F, 0.0113F));

		PartDefinition cube_r473 = rightFace.addOrReplaceChild("cube_r473", CubeListBuilder.create().texOffs(0, 102).mirror().addBox(-0.3859F, -0.8083F, -0.421F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.9085F, -4.3322F, 4.9081F, 2.9033F, -0.1987F, 0.0113F));

		PartDefinition cube_r474 = rightFace.addOrReplaceChild("cube_r474", CubeListBuilder.create().texOffs(18, 57).mirror().addBox(-0.3859F, -0.7598F, -0.5408F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.9085F, -4.3322F, 4.9081F, -2.8126F, -0.1987F, 0.0113F));

		PartDefinition cube_r475 = rightFace.addOrReplaceChild("cube_r475", CubeListBuilder.create().texOffs(80, 63).mirror().addBox(-0.5185F, -0.7119F, 0.1816F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.353F)).mirror(false), PartPose.offsetAndRotation(-1.1008F, -5.1494F, 5.8407F, -2.289F, -0.1987F, 0.0113F));

		PartDefinition cube_r476 = rightFace.addOrReplaceChild("cube_r476", CubeListBuilder.create().texOffs(47, 80).mirror().addBox(-0.5185F, -0.7908F, 0.1486F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(-1.1008F, -5.1494F, 5.8407F, -2.4636F, -0.1987F, 0.0113F));

		PartDefinition cube_r477 = rightFace.addOrReplaceChild("cube_r477", CubeListBuilder.create().texOffs(92, 103).mirror().addBox(-0.6938F, -0.8439F, -1.6531F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.345F)).mirror(false)
				.texOffs(103, 81).mirror().addBox(-0.6938F, -0.8439F, -1.3531F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.345F)).mirror(false), PartPose.offsetAndRotation(-1.1008F, -5.1494F, 5.8407F, -2.0517F, -0.0187F, 0.2369F));

		PartDefinition cube_r478 = rightFace.addOrReplaceChild("cube_r478", CubeListBuilder.create().texOffs(103, 78).mirror().addBox(-0.5185F, -0.6691F, -1.1923F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.345F)).mirror(false)
				.texOffs(103, 75).mirror().addBox(-0.5185F, -0.6691F, -0.8923F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.345F)).mirror(false)
				.texOffs(62, 103).mirror().addBox(-0.5185F, -0.6691F, -0.5923F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.345F)).mirror(false), PartPose.offsetAndRotation(-1.1008F, -5.1494F, 5.8407F, -2.2546F, -0.1265F, 0.0268F));

		PartDefinition cube_r479 = rightFace.addOrReplaceChild("cube_r479", CubeListBuilder.create().texOffs(57, 103).mirror().addBox(-0.5185F, -0.6739F, -0.3345F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.345F)).mirror(false)
				.texOffs(101, 100).mirror().addBox(-0.5185F, -0.6739F, -0.0344F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.345F)).mirror(false), PartPose.offsetAndRotation(-1.1008F, -5.1494F, 5.8407F, -2.2454F, -0.1987F, 0.0113F));

		PartDefinition cube_r480 = rightFace.addOrReplaceChild("cube_r480", CubeListBuilder.create().texOffs(101, 97).mirror().addBox(-0.3859F, -0.946F, -0.3811F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.9085F, -4.3322F, 4.9081F, -2.4636F, -0.1987F, 0.0113F));

		PartDefinition cube_r481 = rightFace.addOrReplaceChild("cube_r481", CubeListBuilder.create().texOffs(89, 23).mirror().addBox(-0.2F, -0.2284F, -0.4489F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-1.2729F, -3.6489F, 5.6745F, -1.3291F, -0.1987F, -0.1196F));

		PartDefinition cube_r482 = rightFace.addOrReplaceChild("cube_r482", CubeListBuilder.create().texOffs(77, 81).mirror().addBox(-0.2F, -0.2F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.8819F, -3.528F, 3.5806F, 1.3811F, -0.0992F, 0.0294F));

		PartDefinition cube_r483 = rightFace.addOrReplaceChild("cube_r483", CubeListBuilder.create().texOffs(27, 57).mirror().addBox(-0.2F, -0.2F, -0.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.8205F, -3.7691F, 3.0346F, 1.1542F, -0.0992F, 0.0294F));

		PartDefinition cube_r484 = rightFace.addOrReplaceChild("cube_r484", CubeListBuilder.create().texOffs(70, 81).mirror().addBox(0.0F, 0.0F, -0.025F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.8205F, -3.7691F, 3.0346F, 0.9821F, 0.7596F, -0.4454F));

		PartDefinition cube_r485 = rightFace.addOrReplaceChild("cube_r485", CubeListBuilder.create().texOffs(64, 89).mirror().addBox(0.0F, -1.5F, 0.0F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.6529F, -2.3582F, 2.5539F, -0.4578F, 0.7596F, -0.4454F));

		PartDefinition cube_r486 = rightFace.addOrReplaceChild("cube_r486", CubeListBuilder.create().texOffs(61, 64).mirror().addBox(-0.5F, -1.5F, -0.8F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.2445F, -2.1278F, 3.3726F, -0.3295F, -0.1383F, -0.0712F));

		PartDefinition cube_r487 = rightFace.addOrReplaceChild("cube_r487", CubeListBuilder.create().texOffs(54, 64).mirror().addBox(-0.5F, -3.0F, -2.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.2683F, -0.3749F, 4.4388F, -0.1986F, -0.1383F, -0.0712F));

		PartDefinition cube_r488 = rightFace.addOrReplaceChild("cube_r488", CubeListBuilder.create().texOffs(77, 4).mirror().addBox(-0.5F, 0.075F, -1.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(-0.1559F, -1.1161F, 3.2541F, 0.325F, -0.1383F, -0.0712F));

		PartDefinition cube_r489 = rightFace.addOrReplaceChild("cube_r489", CubeListBuilder.create().texOffs(12, 96).mirror().addBox(-0.5F, -0.8801F, 0.6075F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.0859F, 0.5666F, 2.3807F, 1.154F, -0.1383F, -0.0712F));

		PartDefinition cube_r490 = rightFace.addOrReplaceChild("cube_r490", CubeListBuilder.create().texOffs(96, 100).mirror().addBox(-0.5F, -1.3074F, -1.3316F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)).mirror(false), PartPose.offsetAndRotation(0.0859F, 0.5666F, 2.3807F, 1.7387F, -0.1383F, -0.0712F));

		PartDefinition cube_r491 = rightFace.addOrReplaceChild("cube_r491", CubeListBuilder.create().texOffs(87, 101).mirror().addBox(0.0F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.2215F, 0.9329F, 1.1433F, 1.2021F, 0.6792F, 1.0955F));

		PartDefinition cube_r492 = rightFace.addOrReplaceChild("cube_r492", CubeListBuilder.create().texOffs(42, 51).mirror().addBox(-0.5F, -1.0F, -1.0F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(0.1007F, 0.5163F, 2.2491F, 0.8224F, -0.1383F, -0.0712F));

		PartDefinition cube_r493 = rightFace.addOrReplaceChild("cube_r493", CubeListBuilder.create().texOffs(61, 36).mirror().addBox(-0.003F, -0.003F, -0.003F, 1.0F, 1.0F, 0.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.1929F, 0.5896F, 0.785F, -0.7474F, 0.5101F, -0.896F));

		PartDefinition cube_r494 = rightFace.addOrReplaceChild("cube_r494", CubeListBuilder.create().texOffs(63, 78).mirror().addBox(-0.003F, -0.003F, -0.003F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.003F)).mirror(false), PartPose.offsetAndRotation(-0.1929F, 0.5896F, 0.785F, 0.6442F, 0.5682F, -0.8201F));

		PartDefinition cube_r495 = rightFace.addOrReplaceChild("cube_r495", CubeListBuilder.create().texOffs(98, 77).mirror().addBox(-0.0811F, -0.321F, -1.1712F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.199F)).mirror(false), PartPose.offsetAndRotation(-0.1241F, 4.7638F, -0.3949F, 0.9943F, 0.2133F, -0.521F));

		PartDefinition cube_r496 = rightFace.addOrReplaceChild("cube_r496", CubeListBuilder.create().texOffs(98, 50).mirror().addBox(-0.1434F, -0.3599F, -1.1712F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(70, 78).mirror().addBox(-0.1434F, -0.2599F, -1.1712F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.199F)).mirror(false)
				.texOffs(54, 61).mirror().addBox(-0.1434F, -0.2599F, -0.7712F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.1241F, 4.7638F, -0.3949F, 1.0013F, -0.1551F, -0.2857F));

		PartDefinition cube_r497 = rightFace.addOrReplaceChild("cube_r497", CubeListBuilder.create().texOffs(74, 98).mirror().addBox(-0.2F, -0.2F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.0331F, 4.9179F, -0.7156F, 1.2615F, 0.2194F, -0.4379F));

		PartDefinition cube_r498 = rightFace.addOrReplaceChild("cube_r498", CubeListBuilder.create().texOffs(98, 19).mirror().addBox(-0.1434F, -0.4469F, -0.7951F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.1241F, 4.7638F, -0.3949F, 1.2194F, -0.1551F, -0.2857F));

		PartDefinition cube_r499 = rightFace.addOrReplaceChild("cube_r499", CubeListBuilder.create().texOffs(78, 59).mirror().addBox(-0.7554F, 0.5957F, -0.1917F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.3164F, 3.1751F, -0.6005F, 1.2305F, 0.0F, 0.0F));

		PartDefinition cube_r500 = rightFace.addOrReplaceChild("cube_r500", CubeListBuilder.create().texOffs(84, 48).mirror().addBox(-0.7F, -0.55F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.21F)).mirror(false), PartPose.offsetAndRotation(0.4359F, 2.7359F, -0.2351F, 1.6581F, 0.0F, 0.0F));

		PartDefinition cube_r501 = rightFace.addOrReplaceChild("cube_r501", CubeListBuilder.create().texOffs(106, 59).mirror().addBox(-0.1804F, -0.3063F, -0.2213F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.214F)).mirror(false), PartPose.offsetAndRotation(-0.0836F, 2.5831F, -0.4864F, 1.8762F, 0.0F, 0.0698F));

		PartDefinition cube_r502 = rightFace.addOrReplaceChild("cube_r502", CubeListBuilder.create().texOffs(49, 40).mirror().addBox(-0.1804F, -0.6764F, 0.1134F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.21F)).mirror(false), PartPose.offsetAndRotation(-0.0836F, 2.5831F, -0.4864F, 1.0908F, 0.0F, 0.0698F));

		PartDefinition cube_r503 = rightFace.addOrReplaceChild("cube_r503", CubeListBuilder.create().texOffs(65, 106).mirror().addBox(-0.2F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)).mirror(false), PartPose.offsetAndRotation(-0.2641F, 3.0226F, -0.2171F, -0.0086F, 0.653F, -0.5536F));

		PartDefinition cube_r504 = rightFace.addOrReplaceChild("cube_r504", CubeListBuilder.create().texOffs(9, 59).mirror().addBox(-0.2F, -0.2F, -1.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.21F)).mirror(false), PartPose.offsetAndRotation(-0.2641F, 2.3633F, 0.236F, 0.7768F, 0.653F, -0.5536F));

		PartDefinition cube_r505 = rightFace.addOrReplaceChild("cube_r505", CubeListBuilder.create().texOffs(59, 5).mirror().addBox(-0.5F, -1.55F, -0.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.21F)).mirror(false)
				.texOffs(59, 0).mirror().addBox(-0.5F, -1.2F, -0.2F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.213F)).mirror(false), PartPose.offsetAndRotation(0.0359F, 3.7872F, 0.8955F, 0.9687F, 0.0F, 0.0F));

		PartDefinition cube_r506 = rightFace.addOrReplaceChild("cube_r506", CubeListBuilder.create().texOffs(106, 62).mirror().addBox(-0.2F, -0.2F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)).mirror(false), PartPose.offsetAndRotation(-0.219F, 3.2768F, -0.2675F, 1.2943F, 0.2674F, -0.1946F));

		PartDefinition cube_r507 = rightFace.addOrReplaceChild("cube_r507", CubeListBuilder.create().texOffs(102, 34).mirror().addBox(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.8641F, -7.6289F, 6.1089F, -1.535F, -0.263F, 0.0244F));

		PartDefinition cube_r508 = rightFace.addOrReplaceChild("cube_r508", CubeListBuilder.create().texOffs(60, 106).mirror().addBox(-0.5F, -1.0F, 1.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)).mirror(false)
				.texOffs(84, 79).mirror().addBox(-0.5F, -1.0F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.213F)).mirror(false), PartPose.offsetAndRotation(0.2314F, 4.9946F, 0.1019F, 1.3038F, -0.0691F, -0.1008F));

		PartDefinition cube_r509 = rightFace.addOrReplaceChild("cube_r509", CubeListBuilder.create().texOffs(84, 83).mirror().addBox(-0.2F, -0.2F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.21F)).mirror(false), PartPose.offsetAndRotation(-0.1384F, 3.9473F, -0.4517F, 1.2943F, 0.2674F, -0.1946F));

		PartDefinition cube_r510 = rightFace.addOrReplaceChild("cube_r510", CubeListBuilder.create().texOffs(47, 84).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(0.2314F, 4.9946F, 0.1019F, 1.1292F, -0.0691F, -0.1008F));

		PartDefinition cube_r511 = rightFace.addOrReplaceChild("cube_r511", CubeListBuilder.create().texOffs(19, 0).mirror().addBox(0.0F, -1.0F, -5.8F, 1.0F, 2.0F, 6.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.3641F, -4.6652F, 2.3499F, 1.325F, -0.0399F, -0.0797F));

		PartDefinition leftHorn = head.addOrReplaceChild("leftHorn", CubeListBuilder.create(), PartPose.offsetAndRotation(0.858F, -1.9388F, 0.0882F, -1.9005F, -0.9852F, 0.4985F));

		PartDefinition cube_r512 = leftHorn.addOrReplaceChild("cube_r512", CubeListBuilder.create().texOffs(88, 36).addBox(-3.6654F, -0.4325F, -0.6702F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(1.375F, 0.3067F, -1.0394F, -0.1931F, 0.2221F, -0.1002F));

		PartDefinition cube_r513 = leftHorn.addOrReplaceChild("cube_r513", CubeListBuilder.create().texOffs(37, 103).addBox(0.0F, -0.5F, 0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(32, 103).addBox(0.0F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-0.415F, 0.4664F, -1.3297F, -0.2278F, -0.031F, -0.2421F));

		PartDefinition cube_r514 = leftHorn.addOrReplaceChild("cube_r514", CubeListBuilder.create().texOffs(42, 103).addBox(0.0F, -0.5F, -1.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.3538F, 0.5973F, 0.0362F, -0.2284F, -0.0735F, -0.2322F));

		PartDefinition cube_r515 = leftHorn.addOrReplaceChild("cube_r515", CubeListBuilder.create().texOffs(103, 46).addBox(-0.5F, -0.5F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.7596F, 0.1627F, -0.285F, -0.2348F, -0.2434F, -0.1917F));

		PartDefinition cube_r516 = leftHorn.addOrReplaceChild("cube_r516", CubeListBuilder.create().texOffs(103, 49).addBox(-0.7487F, -0.9468F, -0.8908F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(2.2272F, 0.6773F, -0.0327F, -1.0236F, -1.3417F, 0.643F));

		PartDefinition cube_r517 = leftHorn.addOrReplaceChild("cube_r517", CubeListBuilder.create().texOffs(91, 81).addBox(-2.685F, -0.9468F, -0.366F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(2.2272F, 0.6773F, -0.0327F, -2.9407F, -0.2382F, 2.7249F));

		PartDefinition cube_r518 = leftHorn.addOrReplaceChild("cube_r518", CubeListBuilder.create().texOffs(52, 103).addBox(-0.9F, -0.5F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(4.5328F, -0.7641F, -0.3263F, -2.9139F, -0.5368F, 2.655F));

		PartDefinition cube_r519 = leftHorn.addOrReplaceChild("cube_r519", CubeListBuilder.create().texOffs(91, 78).addBox(-2.794F, -0.9468F, -0.2487F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(2.2272F, 0.6773F, -0.0327F, -2.9426F, -0.1955F, 2.7337F));

		PartDefinition cube_r520 = leftHorn.addOrReplaceChild("cube_r520", CubeListBuilder.create().texOffs(47, 103).addBox(-0.9484F, -0.9468F, -1.005F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(2.2272F, 0.6773F, -0.0327F, -1.666F, -1.3747F, 1.2991F));

		PartDefinition cube_r521 = leftHorn.addOrReplaceChild("cube_r521", CubeListBuilder.create().texOffs(103, 43).addBox(0.0F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(1.5153F, 0.0302F, -1.0992F, -0.2446F, -0.3705F, -0.1591F));

		PartDefinition cube_r522 = leftHorn.addOrReplaceChild("cube_r522", CubeListBuilder.create().texOffs(103, 40).addBox(0.0F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.5554F, 0.2268F, -1.2987F, -0.2325F, -0.2009F, -0.202F));

		PartDefinition cube_r523 = leftHorn.addOrReplaceChild("cube_r523", CubeListBuilder.create().texOffs(22, 37).addBox(-3.4983F, -1.0081F, -0.6702F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.375F, 0.3067F, -1.0394F, -0.259F, 0.139F, -0.4633F));

		PartDefinition rightHorn = head.addOrReplaceChild("rightHorn", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.858F, -1.9388F, 0.0882F, -1.9005F, 0.9852F, -0.4985F));

		PartDefinition cube_r524 = rightHorn.addOrReplaceChild("cube_r524", CubeListBuilder.create().texOffs(88, 36).mirror().addBox(1.6654F, -0.4325F, -0.6702F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-1.375F, 0.3067F, -1.0394F, -0.1931F, -0.2221F, 0.1002F));

		PartDefinition cube_r525 = rightHorn.addOrReplaceChild("cube_r525", CubeListBuilder.create().texOffs(37, 103).mirror().addBox(-1.0F, -0.5F, 0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(32, 103).mirror().addBox(-1.0F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(0.415F, 0.4664F, -1.3297F, -0.2278F, 0.031F, 0.2421F));

		PartDefinition cube_r526 = rightHorn.addOrReplaceChild("cube_r526", CubeListBuilder.create().texOffs(42, 103).mirror().addBox(-1.0F, -0.5F, -1.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.3538F, 0.5973F, 0.0362F, -0.2284F, 0.0735F, 0.2322F));

		PartDefinition cube_r527 = rightHorn.addOrReplaceChild("cube_r527", CubeListBuilder.create().texOffs(103, 46).mirror().addBox(-0.5F, -0.5F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.7596F, 0.1627F, -0.285F, -0.2348F, 0.2434F, 0.1917F));

		PartDefinition cube_r528 = rightHorn.addOrReplaceChild("cube_r528", CubeListBuilder.create().texOffs(103, 49).mirror().addBox(-0.2513F, -0.9468F, -0.8908F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-2.2272F, 0.6773F, -0.0327F, -1.0236F, 1.3417F, -0.643F));

		PartDefinition cube_r529 = rightHorn.addOrReplaceChild("cube_r529", CubeListBuilder.create().texOffs(91, 81).mirror().addBox(0.685F, -0.9468F, -0.366F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-2.2272F, 0.6773F, -0.0327F, -2.9407F, 0.2382F, -2.7249F));

		PartDefinition cube_r530 = rightHorn.addOrReplaceChild("cube_r530", CubeListBuilder.create().texOffs(52, 103).mirror().addBox(-0.1F, -0.5F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-4.5328F, -0.7641F, -0.3263F, -2.9139F, 0.5368F, -2.655F));

		PartDefinition cube_r531 = rightHorn.addOrReplaceChild("cube_r531", CubeListBuilder.create().texOffs(91, 78).mirror().addBox(0.794F, -0.9468F, -0.2487F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-2.2272F, 0.6773F, -0.0327F, -2.9426F, 0.1955F, -2.7337F));

		PartDefinition cube_r532 = rightHorn.addOrReplaceChild("cube_r532", CubeListBuilder.create().texOffs(47, 103).mirror().addBox(-0.0516F, -0.9468F, -1.005F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-2.2272F, 0.6773F, -0.0327F, -1.666F, 1.3747F, -1.2991F));

		PartDefinition cube_r533 = rightHorn.addOrReplaceChild("cube_r533", CubeListBuilder.create().texOffs(103, 43).mirror().addBox(-1.0F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-1.5153F, 0.0302F, -1.0992F, -0.2446F, 0.3705F, 0.1591F));

		PartDefinition cube_r534 = rightHorn.addOrReplaceChild("cube_r534", CubeListBuilder.create().texOffs(103, 40).mirror().addBox(-1.0F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.5554F, 0.2268F, -1.2987F, -0.2325F, 0.2009F, 0.202F));

		PartDefinition cube_r535 = rightHorn.addOrReplaceChild("cube_r535", CubeListBuilder.create().texOffs(22, 37).mirror().addBox(1.4983F, -1.0081F, -0.6702F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.375F, 0.3067F, -1.0394F, -0.259F, -0.139F, 0.4633F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, 0.2983F, -1.3255F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r536 = jaw.addOrReplaceChild("cube_r536", CubeListBuilder.create().texOffs(19, 80).mirror().addBox(-0.5F, -0.6F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.7666F, 0.9305F, 0.2893F, -1.2432F, -0.0706F, -0.1206F));

		PartDefinition cube_r537 = jaw.addOrReplaceChild("cube_r537", CubeListBuilder.create().texOffs(18, 62).mirror().addBox(-0.15F, 0.0263F, -0.5401F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.825F, 1.8901F, 0.4121F, -0.9378F, -0.0706F, -0.1206F));

		PartDefinition cube_r538 = jaw.addOrReplaceChild("cube_r538", CubeListBuilder.create().texOffs(92, 39).mirror().addBox(-0.25F, -0.2324F, 0.6766F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-0.725F, 1.8901F, 0.4121F, -1.1821F, -0.0706F, -0.1206F));

		PartDefinition cube_r539 = jaw.addOrReplaceChild("cube_r539", CubeListBuilder.create().texOffs(106, 65).mirror().addBox(-0.25F, 0.3142F, 0.0718F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.725F, 1.8901F, 0.4121F, -0.1873F, -0.0706F, -0.1206F));

		PartDefinition cube_r540 = jaw.addOrReplaceChild("cube_r540", CubeListBuilder.create().texOffs(72, 101).mirror().addBox(-0.25F, 0.4118F, -0.7861F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false)
				.texOffs(97, 103).mirror().addBox(-0.25F, 0.4118F, -0.0861F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)).mirror(false), PartPose.offsetAndRotation(-0.45F, 2.9901F, -1.388F, -0.3967F, -0.0706F, -0.1206F));

		PartDefinition cube_r541 = jaw.addOrReplaceChild("cube_r541", CubeListBuilder.create().texOffs(0, 98).mirror().addBox(-0.25F, -3.9109F, -0.7276F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.65F, 2.9901F, -1.388F, -0.039F, -0.0706F, -0.1206F));

		PartDefinition cube_r542 = jaw.addOrReplaceChild("cube_r542", CubeListBuilder.create().texOffs(7, 82).mirror().addBox(-0.5F, -0.3F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.7666F, 0.9305F, 0.2893F, -1.4178F, -0.0706F, -0.1206F));

		PartDefinition cube_r543 = jaw.addOrReplaceChild("cube_r543", CubeListBuilder.create().texOffs(5, 98).mirror().addBox(-0.25F, -3.8609F, -1.2276F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.65F, 2.9901F, -1.388F, -0.1262F, -0.0706F, -0.1206F));

		PartDefinition cube_r544 = jaw.addOrReplaceChild("cube_r544", CubeListBuilder.create().texOffs(67, 36).mirror().addBox(-0.5F, -2.0F, -2.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.1495F, 3.4195F, -1.3322F, -1.5748F, -0.0706F, -0.1206F));

		PartDefinition cube_r545 = jaw.addOrReplaceChild("cube_r545", CubeListBuilder.create().texOffs(104, 70).mirror().addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-0.3211F, 1.4216F, -2.3217F, -0.2222F, -0.0706F, -0.1206F));

		PartDefinition cube_r546 = jaw.addOrReplaceChild("cube_r546", CubeListBuilder.create().texOffs(72, 104).mirror().addBox(-0.5F, 0.0F, 0.425F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(-0.3211F, 1.4216F, -2.3217F, 0.6505F, -0.0706F, -0.1206F));

		PartDefinition cube_r547 = jaw.addOrReplaceChild("cube_r547", CubeListBuilder.create().texOffs(106, 89).mirror().addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)).mirror(false), PartPose.offsetAndRotation(-0.4859F, 2.3731F, 1.4217F, -0.7109F, -0.0706F, -0.1206F));

		PartDefinition cube_r548 = jaw.addOrReplaceChild("cube_r548", CubeListBuilder.create().texOffs(97, 38).mirror().addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5012F, 1.9805F, 0.9682F, -1.4527F, -0.0706F, -0.1206F));

		PartDefinition cube_r549 = jaw.addOrReplaceChild("cube_r549", CubeListBuilder.create().texOffs(82, 24).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)).mirror(false), PartPose.offsetAndRotation(-0.6124F, 0.9937F, 0.8506F, -2.4999F, -0.0706F, -0.1206F));

		PartDefinition cube_r550 = jaw.addOrReplaceChild("cube_r550", CubeListBuilder.create().texOffs(19, 90).mirror().addBox(-0.8961F, -0.0544F, -1.0121F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.3886F, 4.3318F, -1.7177F, -0.7542F, -0.0013F, -0.1203F));

		PartDefinition cube_r551 = jaw.addOrReplaceChild("cube_r551", CubeListBuilder.create().texOffs(59, 96).mirror().addBox(-0.8961F, 2.9212F, -0.6145F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false)
				.texOffs(92, 10).mirror().addBox(-0.8961F, 0.2212F, -1.2145F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.3886F, 4.3318F, -1.7177F, -0.8851F, -0.0013F, -0.1203F));

		PartDefinition cube_r552 = jaw.addOrReplaceChild("cube_r552", CubeListBuilder.create().texOffs(64, 96).mirror().addBox(-0.8961F, 4.5701F, -1.0282F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.3886F, 4.3318F, -1.7177F, -0.7978F, -0.0013F, -0.1203F));

		PartDefinition cube_r553 = jaw.addOrReplaceChild("cube_r553", CubeListBuilder.create().texOffs(101, 25).mirror().addBox(-0.9085F, -0.1439F, -0.2641F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(0.3886F, 4.3318F, -1.7177F, -0.5971F, -0.0013F, -0.1203F));

		PartDefinition cube_r554 = jaw.addOrReplaceChild("cube_r554", CubeListBuilder.create().texOffs(82, 28).mirror().addBox(-0.9085F, -0.0157F, -2.5528F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)).mirror(false), PartPose.offsetAndRotation(0.3886F, 4.3318F, -1.7177F, 0.6246F, -0.0013F, -0.1203F));

		PartDefinition cube_r555 = jaw.addOrReplaceChild("cube_r555", CubeListBuilder.create().texOffs(94, 22).mirror().addBox(-0.9085F, -4.2924F, -1.3878F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F)).mirror(false), PartPose.offsetAndRotation(0.3886F, 4.3318F, -1.7177F, 2.0121F, -0.0013F, -0.1203F));

		PartDefinition cube_r556 = jaw.addOrReplaceChild("cube_r556", CubeListBuilder.create().texOffs(91, 84).mirror().addBox(-0.699F, -0.9231F, -0.341F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.0485F, 8.4998F, -7.394F, -0.4657F, -0.871F, -0.3467F));

		PartDefinition cube_r557 = jaw.addOrReplaceChild("cube_r557", CubeListBuilder.create().texOffs(102, 103).mirror().addBox(-0.726F, -0.4292F, -0.341F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false)
				.texOffs(104, 0).mirror().addBox(-0.726F, -0.0292F, -0.341F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.0485F, 8.4998F, -7.394F, -0.9396F, 0.2233F, 0.8033F));

		PartDefinition cube_r558 = jaw.addOrReplaceChild("cube_r558", CubeListBuilder.create().texOffs(101, 61).mirror().addBox(-1.0338F, -0.3949F, -0.341F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.0485F, 8.4998F, -7.394F, -0.9302F, -0.2735F, 0.444F));

		PartDefinition cube_r559 = jaw.addOrReplaceChild("cube_r559", CubeListBuilder.create().texOffs(104, 11).mirror().addBox(-0.6246F, -0.0732F, -0.4198F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(96, 65).mirror().addBox(-0.6246F, -1.4732F, -0.4198F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.0485F, 8.4998F, -7.394F, -1.1436F, 0.2446F, 0.1795F));

		PartDefinition cube_r560 = jaw.addOrReplaceChild("cube_r560", CubeListBuilder.create().texOffs(104, 14).mirror().addBox(-0.3977F, -0.0742F, -0.4198F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false)
				.texOffs(29, 94).mirror().addBox(0.0023F, -1.4742F, -0.4198F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(101, 64).mirror().addBox(0.0023F, -0.0742F, -0.4198F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.0485F, 8.4998F, -7.394F, -1.1568F, -0.0346F, 0.0545F));

		PartDefinition cube_r561 = jaw.addOrReplaceChild("cube_r561", CubeListBuilder.create().texOffs(96, 69).mirror().addBox(-0.3477F, -1.4742F, -0.4198F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.296F)).mirror(false), PartPose.offsetAndRotation(-0.0485F, 8.4998F, -7.394F, -1.1555F, 0.0852F, 0.1072F));

		PartDefinition cube_r562 = jaw.addOrReplaceChild("cube_r562", CubeListBuilder.create().texOffs(5, 98).addBox(-0.75F, -3.8609F, -1.2276F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.65F, 2.9901F, -1.388F, -0.1262F, 0.0706F, 0.1206F));

		PartDefinition cube_r563 = jaw.addOrReplaceChild("cube_r563", CubeListBuilder.create().texOffs(0, 98).addBox(-0.75F, -3.9109F, -0.7276F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.65F, 2.9901F, -1.388F, -0.039F, 0.0706F, 0.1206F));

		PartDefinition cube_r564 = jaw.addOrReplaceChild("cube_r564", CubeListBuilder.create().texOffs(72, 104).addBox(-0.5F, 0.0F, 0.425F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(1.3211F, 1.4216F, -2.3217F, 0.6505F, 0.0706F, 0.1206F));

		PartDefinition cube_r565 = jaw.addOrReplaceChild("cube_r565", CubeListBuilder.create().texOffs(104, 70).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(1.3211F, 1.4216F, -2.3217F, -0.2222F, 0.0706F, 0.1206F));

		PartDefinition cube_r566 = jaw.addOrReplaceChild("cube_r566", CubeListBuilder.create().texOffs(67, 36).addBox(-0.5F, -2.0F, -2.0F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.1495F, 3.4195F, -1.3322F, -1.5748F, 0.0706F, 0.1206F));

		PartDefinition cube_r567 = jaw.addOrReplaceChild("cube_r567", CubeListBuilder.create().texOffs(97, 103).addBox(-0.75F, 0.4118F, -0.0861F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F))
				.texOffs(72, 101).addBox(-0.75F, 0.4118F, -0.7861F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(1.45F, 2.9901F, -1.388F, -0.3967F, 0.0706F, 0.1206F));

		PartDefinition cube_r568 = jaw.addOrReplaceChild("cube_r568", CubeListBuilder.create().texOffs(91, 84).addBox(-1.301F, -0.9231F, -0.341F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(1.0485F, 8.4998F, -7.394F, -0.4657F, 0.871F, 0.3467F));

		PartDefinition cube_r569 = jaw.addOrReplaceChild("cube_r569", CubeListBuilder.create().texOffs(102, 103).addBox(-0.274F, -0.4292F, -0.341F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F))
				.texOffs(104, 0).addBox(-0.274F, -0.0292F, -0.341F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(1.0485F, 8.4998F, -7.394F, -0.9396F, -0.2233F, -0.8033F));

		PartDefinition cube_r570 = jaw.addOrReplaceChild("cube_r570", CubeListBuilder.create().texOffs(101, 61).addBox(0.0338F, -0.3949F, -0.341F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(1.0485F, 8.4998F, -7.394F, -0.9302F, 0.2735F, -0.444F));

		PartDefinition cube_r571 = jaw.addOrReplaceChild("cube_r571", CubeListBuilder.create().texOffs(101, 64).addBox(-1.0023F, -0.0742F, -0.4198F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(29, 94).addBox(-1.0023F, -1.4742F, -0.4198F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(104, 14).addBox(-0.6023F, -0.0742F, -0.4198F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(1.0485F, 8.4998F, -7.394F, -1.1568F, 0.0346F, -0.0545F));

		PartDefinition cube_r572 = jaw.addOrReplaceChild("cube_r572", CubeListBuilder.create().texOffs(96, 69).addBox(-0.6523F, -1.4742F, -0.4198F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.296F)), PartPose.offsetAndRotation(1.0485F, 8.4998F, -7.394F, -1.1555F, -0.0852F, -0.1072F));

		PartDefinition cube_r573 = jaw.addOrReplaceChild("cube_r573", CubeListBuilder.create().texOffs(104, 11).addBox(-0.3754F, -0.0732F, -0.4198F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(96, 65).addBox(-0.3754F, -1.4732F, -0.4198F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(1.0485F, 8.4998F, -7.394F, -1.1436F, -0.2446F, -0.1795F));

		PartDefinition cube_r574 = jaw.addOrReplaceChild("cube_r574", CubeListBuilder.create().texOffs(64, 96).addBox(-0.1039F, 4.5701F, -1.0282F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6114F, 4.3318F, -1.7177F, -0.7978F, 0.0013F, 0.1203F));

		PartDefinition cube_r575 = jaw.addOrReplaceChild("cube_r575", CubeListBuilder.create().texOffs(92, 10).addBox(-0.1039F, 0.2212F, -1.2145F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F))
				.texOffs(59, 96).addBox(-0.1039F, 2.9212F, -0.6145F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.6114F, 4.3318F, -1.7177F, -0.8851F, 0.0013F, 0.1203F));

		PartDefinition cube_r576 = jaw.addOrReplaceChild("cube_r576", CubeListBuilder.create().texOffs(19, 90).addBox(-0.1039F, -0.0544F, -1.0121F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.6114F, 4.3318F, -1.7177F, -0.7542F, 0.0013F, 0.1203F));

		PartDefinition cube_r577 = jaw.addOrReplaceChild("cube_r577", CubeListBuilder.create().texOffs(82, 24).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(1.6124F, 0.9937F, 0.8506F, -2.4999F, 0.0706F, 0.1206F));

		PartDefinition cube_r578 = jaw.addOrReplaceChild("cube_r578", CubeListBuilder.create().texOffs(97, 38).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.5012F, 1.9805F, 0.9682F, -1.4527F, 0.0706F, 0.1206F));

		PartDefinition cube_r579 = jaw.addOrReplaceChild("cube_r579", CubeListBuilder.create().texOffs(106, 89).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(1.4859F, 2.3731F, 1.4217F, -0.7109F, 0.0706F, 0.1206F));

		PartDefinition cube_r580 = jaw.addOrReplaceChild("cube_r580", CubeListBuilder.create().texOffs(106, 65).addBox(-0.75F, 0.3142F, 0.0718F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.725F, 1.8901F, 0.4121F, -0.1873F, 0.0706F, 0.1206F));

		PartDefinition cube_r581 = jaw.addOrReplaceChild("cube_r581", CubeListBuilder.create().texOffs(92, 39).addBox(-0.75F, -0.2324F, 0.6766F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(1.725F, 1.8901F, 0.4121F, -1.1821F, 0.0706F, 0.1206F));

		PartDefinition cube_r582 = jaw.addOrReplaceChild("cube_r582", CubeListBuilder.create().texOffs(94, 22).addBox(-0.0915F, -4.2924F, -1.3878F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.6114F, 4.3318F, -1.7177F, 2.0121F, 0.0013F, 0.1203F));

		PartDefinition cube_r583 = jaw.addOrReplaceChild("cube_r583", CubeListBuilder.create().texOffs(82, 28).addBox(-0.0915F, -0.0157F, -2.5528F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.6114F, 4.3318F, -1.7177F, 0.6246F, 0.0013F, 0.1203F));

		PartDefinition cube_r584 = jaw.addOrReplaceChild("cube_r584", CubeListBuilder.create().texOffs(101, 25).addBox(-0.0915F, -0.1439F, -0.2641F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(0.6114F, 4.3318F, -1.7177F, -0.5971F, 0.0013F, 0.1203F));

		PartDefinition cube_r585 = jaw.addOrReplaceChild("cube_r585", CubeListBuilder.create().texOffs(18, 62).addBox(-0.85F, 0.0263F, -0.5401F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(1.825F, 1.8901F, 0.4121F, -0.9378F, 0.0706F, 0.1206F));

		PartDefinition cube_r586 = jaw.addOrReplaceChild("cube_r586", CubeListBuilder.create().texOffs(7, 82).addBox(-0.5F, -0.3F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.7666F, 0.9305F, 0.2893F, -1.4178F, 0.0706F, 0.1206F));

		PartDefinition cube_r587 = jaw.addOrReplaceChild("cube_r587", CubeListBuilder.create().texOffs(19, 80).addBox(-0.5F, -0.6F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.7666F, 0.9305F, 0.2893F, -1.2432F, 0.0706F, 0.1206F));

		PartDefinition tail = hips.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(54, 51).addBox(-0.5F, -0.1497F, -0.0853F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.012F)), PartPose.offsetAndRotation(0.0F, -0.4622F, 0.7082F, 0.0873F, 0.0F, 0.0F));

		PartDefinition tail2 = tail.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(0, 56).addBox(-0.5F, -0.1402F, -0.0232F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, -0.0497F, 2.8147F, 0.4189F, 0.0F, 0.0F));

		PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(42, 56).addBox(-0.5F, -0.1402F, -0.0232F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.009F)), PartPose.offsetAndRotation(0.0F, 0.0347F, 2.803F, 0.1745F, 0.0F, 0.0F));

		PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create().texOffs(0, 36).addBox(-0.5F, -0.1402F, -0.0232F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.0F, 0.0684F, 2.8121F, 0.3491F, 0.0F, 0.0F));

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