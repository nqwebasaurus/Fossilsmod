package fossils.fossils.client.blockentity.model.teraterpeton;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class TeraterpetonFossilModel extends SkullModelBase {
	private final ModelPart fossil;
	private final ModelPart root;
	private final ModelPart Hips;
	private final ModelPart leftArm5;
	private final ModelPart leftArm6;
	private final ModelPart leftArm7;
	private final ModelPart leftArm8;
	private final ModelPart leftArm9;
	private final ModelPart rightArm5;
	private final ModelPart rightArm6;
	private final ModelPart rightArm7;
	private final ModelPart rightArm8;
	private final ModelPart rightArm9;
	private final ModelPart Belly;
	private final ModelPart body2;
	private final ModelPart Bodyfront;
	private final ModelPart Bodyfront2;
	private final ModelPart Bodyfront3;
	private final ModelPart chest;
	private final ModelPart bone3;
	private final ModelPart bone4;
	private final ModelPart bone5;
	private final ModelPart leftArm2;
	private final ModelPart leftArm;
	private final ModelPart leftArm3;
	private final ModelPart leftArm11;
	private final ModelPart leftArm12;
	private final ModelPart leftArm4;
	private final ModelPart rightArm2;
	private final ModelPart rightArm;
	private final ModelPart rightArm3;
	private final ModelPart rightArm11;
	private final ModelPart rightArm12;
	private final ModelPart rightArm4;
	private final ModelPart Neck2;
	private final ModelPart neck3;
	private final ModelPart neck;
	private final ModelPart neck4;
	private final ModelPart Head;
	private final ModelPart leftFace;
	private final ModelPart rightFace;
	private final ModelPart Lowerjaw;
	private final ModelPart Tail1;
	private final ModelPart Tail4;
	private final ModelPart Tail5;
	private final ModelPart Tail6;
	private final ModelPart Tail7;
	private final ModelPart Tail8;
	private final ModelPart bone2;
	private final ModelPart bone6;

	public TeraterpetonFossilModel(ModelPart root) {
		this.fossil = root.getChild("fossil");
		this.root = this.fossil.getChild("root");
		this.Hips = this.root.getChild("Hips");
		this.leftArm5 = this.Hips.getChild("leftArm5");
		this.leftArm6 = this.leftArm5.getChild("leftArm6");
		this.leftArm7 = this.leftArm6.getChild("leftArm7");
		this.leftArm8 = this.leftArm7.getChild("leftArm8");
		this.leftArm9 = this.leftArm8.getChild("leftArm9");
		this.rightArm5 = this.Hips.getChild("rightArm5");
		this.rightArm6 = this.rightArm5.getChild("rightArm6");
		this.rightArm7 = this.rightArm6.getChild("rightArm7");
		this.rightArm8 = this.rightArm7.getChild("rightArm8");
		this.rightArm9 = this.rightArm8.getChild("rightArm9");
		this.Belly = this.Hips.getChild("Belly");
		this.body2 = this.Belly.getChild("body2");
		this.Bodyfront = this.body2.getChild("Bodyfront");
		this.Bodyfront2 = this.Bodyfront.getChild("Bodyfront2");
		this.Bodyfront3 = this.Bodyfront2.getChild("Bodyfront3");
		this.chest = this.Bodyfront3.getChild("chest");
		this.bone3 = this.chest.getChild("bone3");
		this.bone4 = this.bone3.getChild("bone4");
		this.bone5 = this.bone3.getChild("bone5");
		this.leftArm2 = this.bone3.getChild("leftArm2");
		this.leftArm = this.leftArm2.getChild("leftArm");
		this.leftArm3 = this.leftArm.getChild("leftArm3");
		this.leftArm11 = this.leftArm3.getChild("leftArm11");
		this.leftArm12 = this.leftArm11.getChild("leftArm12");
		this.leftArm4 = this.leftArm3.getChild("leftArm4");
		this.rightArm2 = this.bone3.getChild("rightArm2");
		this.rightArm = this.rightArm2.getChild("rightArm");
		this.rightArm3 = this.rightArm.getChild("rightArm3");
		this.rightArm11 = this.rightArm3.getChild("rightArm11");
		this.rightArm12 = this.rightArm11.getChild("rightArm12");
		this.rightArm4 = this.rightArm3.getChild("rightArm4");
		this.Neck2 = this.chest.getChild("Neck2");
		this.neck3 = this.Neck2.getChild("neck3");
		this.neck = this.neck3.getChild("neck");
		this.neck4 = this.neck.getChild("neck4");
		this.Head = this.neck4.getChild("Head");
		this.leftFace = this.Head.getChild("leftFace");
		this.rightFace = this.Head.getChild("rightFace");
		this.Lowerjaw = this.Head.getChild("Lowerjaw");
		this.Tail1 = this.Hips.getChild("Tail1");
		this.Tail4 = this.Tail1.getChild("Tail4");
		this.Tail5 = this.Tail4.getChild("Tail5");
		this.Tail6 = this.Tail5.getChild("Tail6");
		this.Tail7 = this.Tail6.getChild("Tail7");
		this.Tail8 = this.Tail7.getChild("Tail8");
		this.bone2 = this.Hips.getChild("bone2");
		this.bone6 = this.Hips.getChild("bone6");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition fossil = partdefinition.addOrReplaceChild("fossil", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition root = fossil.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Hips = root.addOrReplaceChild("Hips", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -12.2F, 7.7F, 0.0448F, 0.0F, 0.0F));

		PartDefinition cube_r1 = Hips.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(26, 81).addBox(0.0F, -1.3F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.3331F, 2.0393F, -0.1396F, 0.0F, 0.0F));

		PartDefinition cube_r2 = Hips.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(35, 81).addBox(1.3842F, -2.3F, 2.9F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(0, 43).mirror().addBox(-0.1158F, -0.5F, 2.9F, 1.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false)
				.texOffs(0, 43).addBox(1.8842F, -0.5F, 2.9F, 1.0F, 0.0F, 3.0F, new CubeDeformation(0.0F))
				.texOffs(28, 20).addBox(0.8842F, -1.0F, 2.9F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-1.3842F, 0.4091F, -2.9063F, -0.0524F, 0.0F, 0.0F));

		PartDefinition leftArm5 = Hips.addOrReplaceChild("leftArm5", CubeListBuilder.create(), PartPose.offsetAndRotation(2.5243F, 1.7822F, 1.8391F, -0.6657F, 0.6869F, 0.3967F));

		PartDefinition cube_r3 = leftArm5.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(20, 77).addBox(-0.2F, -1.0F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0219F, 0.6517F, 0.3588F, 0.0F, 2.7053F, 0.0F));

		PartDefinition cube_r4 = leftArm5.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(24, 32).addBox(-0.25F, -1.0F, -3.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(-0.4932F, 0.6517F, -0.6401F, 0.0F, -1.7628F, 0.0F));

		PartDefinition cube_r5 = leftArm5.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(50, 3).addBox(-2.2767F, -0.5F, -0.5203F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(5.4811F, 0.1517F, 0.1256F, -3.1416F, 0.3927F, 3.1416F));

		PartDefinition cube_r6 = leftArm5.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(50, 0).addBox(-2.3521F, -0.5F, -0.4179F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(5.4811F, 0.1517F, 0.1256F, -3.1416F, 0.2182F, 3.1416F));

		PartDefinition cube_r7 = leftArm5.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(32, 52).addBox(-0.4301F, -0.5F, -1.8559F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.106F))
				.texOffs(71, 48).addBox(-0.3301F, -0.5F, -1.3559F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(5.4811F, 0.1517F, 0.1256F, 0.0F, 1.5272F, 0.0F));

		PartDefinition cube_r8 = leftArm5.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(47, 40).addBox(-3.0F, -0.5F, -0.6F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F))
				.texOffs(41, 46).addBox(-3.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(4.4479F, 0.1517F, -0.0041F, 0.0F, 0.0873F, 0.0F));

		PartDefinition cube_r9 = leftArm5.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(45, 59).addBox(0.0F, -0.5F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(-0.1541F, 0.1517F, 0.6884F, 0.0F, -0.0175F, 0.0F));

		PartDefinition leftArm6 = leftArm5.addOrReplaceChild("leftArm6", CubeListBuilder.create(), PartPose.offsetAndRotation(7.4376F, 0.5052F, 0.1082F, -1.7626F, -0.9729F, 1.9679F));

		PartDefinition cube_r10 = leftArm6.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(18, 34).addBox(-0.25F, -0.5F, -0.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(5.6187F, -1.1626F, -2.6806F, 0.0F, 0.6109F, 0.0F));

		PartDefinition cube_r11 = leftArm6.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(50, 46).addBox(-0.25F, -0.5F, -0.25F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.253F)), PartPose.offsetAndRotation(3.1221F, -1.1626F, -2.164F, 0.0F, 0.4014F, 0.0F));

		PartDefinition cube_r12 = leftArm6.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(0, 47).addBox(-0.2728F, -0.5F, -0.224F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F)), PartPose.offsetAndRotation(0.9638F, -1.1626F, -0.9479F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r13 = leftArm6.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(60, 26).addBox(-0.95F, -0.5F, -0.475F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.253F)), PartPose.offsetAndRotation(0.4638F, -1.1626F, -0.2479F, 0.0F, 0.6545F, 0.0F));

		PartDefinition cube_r14 = leftArm6.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(30, 0).addBox(-0.183F, -0.4988F, -0.1637F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.6962F, -0.2638F, -1.6864F, 0.0F, 0.5149F, 0.0F));

		PartDefinition cube_r15 = leftArm6.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(26, 60).addBox(-0.8591F, -0.4988F, -0.5125F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(1.0962F, -0.2638F, -0.7864F, 0.0F, 0.6545F, 0.0F));

		PartDefinition cube_r16 = leftArm6.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(46, 69).addBox(-1.4433F, -0.9988F, -0.3566F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(1.0962F, 0.2362F, -0.7864F, 0.0F, 0.5236F, 0.0F));

		PartDefinition cube_r17 = leftArm6.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(59, 59).addBox(-0.5F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.1938F, -0.2627F, -0.4961F, 0.0F, 0.4363F, 0.0F));

		PartDefinition leftArm7 = leftArm6.addOrReplaceChild("leftArm7", CubeListBuilder.create().texOffs(14, 63).addBox(-0.2706F, -1.5F, -1.0583F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(5.8529F, -0.802F, -3.0034F, 0.0418F, 0.1134F, 0.0001F));

		PartDefinition leftArm8 = leftArm7.addOrReplaceChild("leftArm8", CubeListBuilder.create().texOffs(34, 46).addBox(-0.6347F, -2.5F, -1.724F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.4568F, 1.0F, -1.1652F, 0.0F, 0.4538F, 0.0F));

		PartDefinition leftArm9 = leftArm8.addOrReplaceChild("leftArm9", CubeListBuilder.create().texOffs(9, 44).addBox(-0.6347F, -2.5F, -1.724F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offset(0.0F, 0.0F, -2.0F));

		PartDefinition rightArm5 = Hips.addOrReplaceChild("rightArm5", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.5243F, 1.7822F, 1.8391F, -0.6657F, -0.6869F, -0.3967F));

		PartDefinition cube_r18 = rightArm5.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(20, 77).mirror().addBox(-0.8F, -1.0F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0219F, 0.6517F, 0.3588F, 0.0F, -2.7053F, 0.0F));

		PartDefinition cube_r19 = rightArm5.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(24, 32).mirror().addBox(-0.75F, -1.0F, -3.0F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(0.4932F, 0.6517F, -0.6401F, 0.0F, 1.7628F, 0.0F));

		PartDefinition cube_r20 = rightArm5.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(50, 3).mirror().addBox(-0.7233F, -0.5F, -0.5203F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-5.4811F, 0.1517F, 0.1256F, -3.1416F, -0.3927F, -3.1416F));

		PartDefinition cube_r21 = rightArm5.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(50, 0).mirror().addBox(-0.6479F, -0.5F, -0.4179F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(-5.4811F, 0.1517F, 0.1256F, -3.1416F, -0.2182F, -3.1416F));

		PartDefinition cube_r22 = rightArm5.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(32, 52).mirror().addBox(-0.5699F, -0.5F, -1.8559F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.106F)).mirror(false)
				.texOffs(71, 48).mirror().addBox(-0.67F, -0.5F, -1.3559F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-5.4811F, 0.1517F, 0.1256F, 0.0F, -1.5272F, 0.0F));

		PartDefinition cube_r23 = rightArm5.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(47, 40).mirror().addBox(0.0F, -0.5F, -0.6F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false)
				.texOffs(41, 46).mirror().addBox(0.0F, -0.5F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-4.4479F, 0.1517F, -0.0041F, 0.0F, -0.0873F, 0.0F));

		PartDefinition cube_r24 = rightArm5.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(45, 59).mirror().addBox(-2.0F, -0.5F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.1541F, 0.1517F, 0.6884F, 0.0F, 0.0175F, 0.0F));

		PartDefinition rightArm6 = rightArm5.addOrReplaceChild("rightArm6", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.4376F, 0.5052F, 0.1082F, -2.1775F, 0.833F, -2.4905F));

		PartDefinition cube_r25 = rightArm6.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(18, 34).mirror().addBox(-0.75F, -0.5F, -0.75F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F)).mirror(false), PartPose.offsetAndRotation(-5.6187F, -1.1626F, -2.6806F, 0.0F, -0.6109F, 0.0F));

		PartDefinition cube_r26 = rightArm6.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(50, 46).mirror().addBox(-2.75F, -0.5F, -0.25F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.253F)).mirror(false), PartPose.offsetAndRotation(-3.1221F, -1.1626F, -2.164F, 0.0F, -0.4014F, 0.0F));

		PartDefinition cube_r27 = rightArm6.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(0, 47).mirror().addBox(-2.7272F, -0.5F, -0.224F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.25F)).mirror(false), PartPose.offsetAndRotation(-0.9638F, -1.1626F, -0.9479F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r28 = rightArm6.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(60, 26).mirror().addBox(-1.05F, -0.5F, -0.475F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.253F)).mirror(false), PartPose.offsetAndRotation(-0.4638F, -1.1626F, -0.2479F, 0.0F, -0.6545F, 0.0F));

		PartDefinition cube_r29 = rightArm6.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(30, 0).mirror().addBox(-4.817F, -0.4988F, -0.1637F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.6962F, -0.2638F, -1.6864F, 0.0F, -0.5149F, 0.0F));

		PartDefinition cube_r30 = rightArm6.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(26, 60).mirror().addBox(-1.1409F, -0.4988F, -0.5125F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-1.0962F, -0.2638F, -0.7864F, 0.0F, -0.6545F, 0.0F));

		PartDefinition cube_r31 = rightArm6.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(46, 69).mirror().addBox(0.4433F, -0.9988F, -0.3566F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)).mirror(false), PartPose.offsetAndRotation(-1.0962F, 0.2362F, -0.7864F, 0.0F, -0.5236F, 0.0F));

		PartDefinition cube_r32 = rightArm6.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(59, 59).mirror().addBox(-1.5F, -0.5F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-0.1938F, -0.2627F, -0.4961F, 0.0F, -0.4363F, 0.0F));

		PartDefinition rightArm7 = rightArm6.addOrReplaceChild("rightArm7", CubeListBuilder.create().texOffs(14, 63).mirror().addBox(-0.7294F, -1.5F, -1.0583F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-5.8529F, -0.802F, -3.0034F, 0.0418F, -0.1134F, -0.0001F));

		PartDefinition rightArm8 = rightArm7.addOrReplaceChild("rightArm8", CubeListBuilder.create().texOffs(34, 46).mirror().addBox(-0.3653F, -2.5F, -1.724F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.4568F, 1.0F, -1.1652F, 0.0F, -0.5847F, 0.0F));

		PartDefinition rightArm9 = rightArm8.addOrReplaceChild("rightArm9", CubeListBuilder.create().texOffs(9, 44).mirror().addBox(-0.3653F, -2.5F, -1.724F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.0F, -0.2618F, 0.0F));

		PartDefinition Belly = Hips.addOrReplaceChild("Belly", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.4184F, 0.1166F, -0.1029F, 0.0F, 0.0F));

		PartDefinition cube_r33 = Belly.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(10, 64).addBox(1.3842F, -1.289F, 0.0152F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3842F, -0.8166F, -1.9734F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r34 = Belly.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(81, 14).addBox(1.3842F, -2.2F, 5.8F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(17, 20).addBox(0.8842F, -1.0F, 5.8F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3842F, -0.0166F, -9.7734F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r35 = Belly.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(81, 0).mirror().addBox(-3.2446F, -1.8776F, -0.5238F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.4345F, -3.4703F, -0.0498F, 0.6226F, -1.4351F));

		PartDefinition cube_r36 = Belly.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(66, 63).mirror().addBox(-2.891F, -0.4534F, -0.5238F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.4345F, -3.4703F, 0.3165F, 0.5477F, -0.7884F));

		PartDefinition cube_r37 = Belly.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(81, 12).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.4345F, -3.4703F, 0.5179F, 0.3302F, -0.3243F));

		PartDefinition cube_r38 = Belly.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(64, 16).mirror().addBox(-2.891F, -0.4534F, -0.5238F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.4845F, -1.4703F, 0.3396F, 0.5774F, -0.8281F));

		PartDefinition cube_r39 = Belly.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(55, 53).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5F, -0.4845F, -1.4703F, 0.5505F, 0.348F, -0.3655F));

		PartDefinition cube_r40 = Belly.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(55, 53).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.4845F, -1.4703F, 0.5505F, -0.348F, 0.3655F));

		PartDefinition cube_r41 = Belly.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(64, 16).addBox(0.891F, -0.4534F, -0.5238F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.4845F, -1.4703F, 0.3396F, -0.5774F, 0.8281F));

		PartDefinition cube_r42 = Belly.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(81, 12).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.4345F, -3.4703F, 0.5179F, -0.3302F, 0.3243F));

		PartDefinition cube_r43 = Belly.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(66, 63).addBox(0.891F, -0.4534F, -0.5238F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.4345F, -3.4703F, 0.3165F, -0.5477F, 0.7884F));

		PartDefinition cube_r44 = Belly.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(81, 0).addBox(2.2446F, -1.8776F, -0.5238F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, -0.4345F, -3.4703F, -0.0498F, -0.6226F, 1.4351F));

		PartDefinition cube_r45 = Belly.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(0, 6).addBox(-1.1158F, -0.3F, 0.0F, 5.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.3842F, 4.2945F, -3.4477F, 0.1396F, 0.0F, 0.0F));

		PartDefinition body2 = Belly.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0158F, -0.4916F, -3.9234F, 0.0438F, 0.0872F, 0.0038F));

		PartDefinition cube_r46 = body2.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(23, 81).addBox(1.3842F, -2.15F, 1.8F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(33, 31).addBox(0.8842F, -1.0F, 0.8F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4F, 0.5F, -3.8F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r47 = body2.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(67, 26).mirror().addBox(-4.2446F, -1.8776F, -0.5238F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5158F, 0.0071F, -1.4469F, -0.0526F, 0.4992F, -1.2983F));

		PartDefinition cube_r48 = body2.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(67, 33).mirror().addBox(-2.891F, -0.4534F, -0.5238F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5158F, 0.0071F, -1.4469F, 0.2319F, 0.449F, -0.6907F));

		PartDefinition cube_r49 = body2.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(81, 18).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5158F, 0.0071F, -1.4469F, 0.4018F, 0.2756F, -0.2207F));

		PartDefinition cube_r50 = body2.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(81, 18).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4842F, 0.0071F, -1.4469F, 0.4018F, -0.2756F, 0.2207F));

		PartDefinition cube_r51 = body2.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(67, 33).addBox(0.891F, -0.4534F, -0.5238F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4842F, 0.0071F, -1.4469F, 0.2319F, -0.449F, 0.6907F));

		PartDefinition cube_r52 = body2.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(67, 26).addBox(2.2446F, -1.8776F, -0.5238F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4842F, 0.0071F, -1.4469F, -0.0526F, -0.4992F, 1.2983F));

		PartDefinition cube_r53 = body2.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(17, 6).addBox(-1.1158F, -0.95F, 0.0F, 5.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4F, 5.6246F, -2.6502F, 0.0524F, 0.0F, 0.0F));

		PartDefinition Bodyfront = body2.addOrReplaceChild("Bodyfront", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.2762F, -2.8535F, -0.0589F, 0.0871F, -0.0051F));

		PartDefinition cube_r54 = Bodyfront.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(3, 80).addBox(1.3842F, -1.2065F, -0.0656F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4F, -0.6331F, -0.9572F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r55 = Bodyfront.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(0, 80).addBox(1.3842F, -1.2312F, -0.0523F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4F, -0.4331F, -2.9572F, 0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r56 = Bodyfront.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(42, 38).mirror().addBox(-6.2446F, -1.8776F, -0.5238F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5158F, -0.1191F, -2.4434F, 0.0096F, 0.489F, -1.1911F));

		PartDefinition cube_r57 = Bodyfront.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(78, 63).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5158F, -0.1191F, -2.4434F, 0.4199F, 0.2227F, -0.1386F));

		PartDefinition cube_r58 = Bodyfront.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(64, 18).mirror().addBox(-2.891F, -0.4534F, -0.5238F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5158F, -0.1191F, -2.4434F, 0.2751F, 0.4096F, -0.595F));

		PartDefinition cube_r59 = Bodyfront.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(19, 53).mirror().addBox(-5.2446F, -1.8776F, -0.5238F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5158F, -0.2191F, -0.4434F, 0.0432F, 0.5542F, -1.2113F));

		PartDefinition cube_r60 = Bodyfront.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(79, 31).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5158F, -0.2191F, -0.4434F, 0.4929F, 0.2298F, -0.1591F));

		PartDefinition cube_r61 = Bodyfront.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(19, 64).mirror().addBox(-2.891F, -0.4534F, -0.5238F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5158F, -0.2191F, -0.4434F, 0.3421F, 0.4469F, -0.6041F));

		PartDefinition cube_r62 = Bodyfront.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(19, 64).addBox(0.891F, -0.4534F, -0.5238F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4842F, -0.2191F, -0.4434F, 0.3421F, -0.4469F, 0.6041F));

		PartDefinition cube_r63 = Bodyfront.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(79, 31).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4842F, -0.2191F, -0.4434F, 0.4929F, -0.2298F, 0.1591F));

		PartDefinition cube_r64 = Bodyfront.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(19, 53).addBox(2.2446F, -1.8776F, -0.5238F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4842F, -0.2191F, -0.4434F, 0.0432F, -0.5542F, 1.2113F));

		PartDefinition cube_r65 = Bodyfront.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(64, 18).addBox(0.891F, -0.4534F, -0.5238F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4842F, -0.1191F, -2.4434F, 0.2751F, -0.4096F, 0.595F));

		PartDefinition cube_r66 = Bodyfront.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(78, 63).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4842F, -0.1191F, -2.4434F, 0.4199F, -0.2227F, 0.1386F));

		PartDefinition cube_r67 = Bodyfront.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(42, 38).addBox(2.2446F, -1.8776F, -0.5238F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4842F, -0.1191F, -2.4434F, 0.0096F, -0.489F, 1.1911F));

		PartDefinition cube_r68 = Bodyfront.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(0, 11).addBox(-1.1158F, -0.9987F, 0.0109F, 5.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-1.4F, 5.7646F, -2.2811F, 0.1353F, 0.0F, 0.0F));

		PartDefinition cube_r69 = Bodyfront.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(34, 6).addBox(0.8842F, -1.0237F, 6.9609F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-1.4F, 1.1669F, -9.8572F, 0.0873F, 0.0F, 0.0F));

		PartDefinition Bodyfront2 = Bodyfront.addOrReplaceChild("Bodyfront2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.4446F, -2.9869F, 0.035F, 0.0872F, 0.0031F));

		PartDefinition cube_r70 = Bodyfront2.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(80, 76).addBox(1.3842F, -1.3065F, -0.0656F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4F, 0.1669F, -1.9572F, 0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r71 = Bodyfront2.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(74, 80).addBox(1.3842F, -1.3311F, -0.0523F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4F, 0.3669F, -3.9572F, 0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r72 = Bodyfront2.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(43, 6).mirror().addBox(-6.2446F, -1.8776F, -0.5238F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5158F, 0.6809F, -3.4434F, -0.052F, 0.3423F, -1.2161F));

		PartDefinition cube_r73 = Bodyfront2.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(34, 18).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5158F, 0.6809F, -3.4434F, 0.2612F, 0.1984F, -0.1718F));

		PartDefinition cube_r74 = Bodyfront2.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(64, 44).mirror().addBox(-2.891F, -0.4534F, -0.5238F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5158F, 0.6809F, -3.4434F, 0.1383F, 0.3183F, -0.6438F));

		PartDefinition cube_r75 = Bodyfront2.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(43, 8).mirror().addBox(-6.2446F, -1.8776F, -0.5238F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5158F, 0.5809F, -1.4434F, -0.0168F, 0.4064F, -1.2391F));

		PartDefinition cube_r76 = Bodyfront2.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(80, 7).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5158F, 0.5809F, -1.4434F, 0.3346F, 0.2022F, -0.1931F));

		PartDefinition cube_r77 = Bodyfront2.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(64, 46).mirror().addBox(-2.891F, -0.4534F, -0.5238F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5158F, 0.5809F, -1.4434F, 0.2044F, 0.3541F, -0.6579F));

		PartDefinition cube_r78 = Bodyfront2.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(64, 46).addBox(0.891F, -0.4534F, -0.5238F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4842F, 0.5809F, -1.4434F, 0.2044F, -0.3541F, 0.6579F));

		PartDefinition cube_r79 = Bodyfront2.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(80, 7).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4842F, 0.5809F, -1.4434F, 0.3346F, -0.2022F, 0.1931F));

		PartDefinition cube_r80 = Bodyfront2.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(43, 8).addBox(2.2446F, -1.8776F, -0.5238F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4842F, 0.5809F, -1.4434F, -0.0168F, -0.4064F, 1.2391F));

		PartDefinition cube_r81 = Bodyfront2.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(64, 44).addBox(0.891F, -0.4534F, -0.5238F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4842F, 0.6809F, -3.4434F, 0.1383F, -0.3183F, 0.6438F));

		PartDefinition cube_r82 = Bodyfront2.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(34, 18).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4842F, 0.6809F, -3.4434F, 0.2612F, -0.1984F, 0.1718F));

		PartDefinition cube_r83 = Bodyfront2.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(43, 6).addBox(2.2446F, -1.8776F, -0.5238F, 4.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4842F, 0.6809F, -3.4434F, -0.052F, -0.3423F, 1.2161F));

		PartDefinition cube_r84 = Bodyfront2.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(0, 0).addBox(-1.1158F, -1.0237F, -0.0391F, 5.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-1.4F, 6.537F, -3.4306F, 0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r85 = Bodyfront2.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(22, 26).addBox(0.8842F, -1.0237F, 6.9609F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-1.4F, 1.9669F, -10.8572F, 0.0873F, 0.0F, 0.0F));

		PartDefinition Bodyfront3 = Bodyfront2.addOrReplaceChild("Bodyfront3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.35F, -4.0F, 0.0F, 0.1745F, 0.0F));

		PartDefinition cube_r86 = Bodyfront3.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(80, 80).addBox(1.3842F, -1.4315F, -0.0656F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4F, 0.1669F, -1.9572F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r87 = Bodyfront3.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(77, 80).addBox(1.3842F, -1.4561F, -0.0523F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4F, 0.3669F, -3.9572F, 0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r88 = Bodyfront3.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(46, 53).mirror().addBox(-5.2446F, -1.8776F, -0.5238F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4158F, 0.6809F, -3.4434F, -0.071F, 0.2931F, -1.3093F));

		PartDefinition cube_r89 = Bodyfront3.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(80, 22).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4158F, 0.6809F, -3.4434F, 0.2087F, 0.1892F, -0.2692F));

		PartDefinition cube_r90 = Bodyfront3.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(64, 48).mirror().addBox(-2.891F, -0.4534F, -0.5238F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4158F, 0.6809F, -3.4434F, 0.0946F, 0.2865F, -0.7441F));

		PartDefinition cube_r91 = Bodyfront3.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(54, 6).mirror().addBox(-5.2446F, -1.8776F, -0.5238F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5158F, 0.5809F, -1.4434F, -0.0695F, 0.2574F, -1.2563F));

		PartDefinition cube_r92 = Bodyfront3.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(80, 28).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5158F, 0.5809F, -1.4434F, 0.1782F, 0.1698F, -0.2221F));

		PartDefinition cube_r93 = Bodyfront3.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(64, 50).mirror().addBox(-2.891F, -0.4534F, -0.5238F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5158F, 0.5809F, -1.4434F, 0.0761F, 0.2555F, -0.6965F));

		PartDefinition cube_r94 = Bodyfront3.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(64, 50).addBox(0.891F, -0.4534F, -0.5238F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4842F, 0.5809F, -1.4434F, 0.0761F, -0.2555F, 0.6965F));

		PartDefinition cube_r95 = Bodyfront3.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(80, 28).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4842F, 0.5809F, -1.4434F, 0.1782F, -0.1698F, 0.2221F));

		PartDefinition cube_r96 = Bodyfront3.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(54, 6).addBox(2.2446F, -1.8776F, -0.5238F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4842F, 0.5809F, -1.4434F, -0.0695F, -0.2574F, 1.2563F));

		PartDefinition cube_r97 = Bodyfront3.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(64, 48).addBox(0.891F, -0.4534F, -0.5238F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3842F, 0.6809F, -3.4434F, 0.0946F, -0.2865F, 0.7441F));

		PartDefinition cube_r98 = Bodyfront3.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(80, 22).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3842F, 0.6809F, -3.4434F, 0.2087F, -0.1892F, 0.2692F));

		PartDefinition cube_r99 = Bodyfront3.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(46, 53).addBox(2.2446F, -1.8776F, -0.5238F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3842F, 0.6809F, -3.4434F, -0.071F, -0.2931F, 1.3093F));

		PartDefinition cube_r100 = Bodyfront3.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(0, 16).addBox(-1.1158F, -0.9987F, -0.0141F, 5.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-1.4F, 6.229F, -2.4501F, 0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r101 = Bodyfront3.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(0, 27).addBox(0.8842F, -1.0237F, 6.9609F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-1.4F, 1.9669F, -10.8572F, 0.0873F, 0.0F, 0.0F));

		PartDefinition chest = Bodyfront3.addOrReplaceChild("chest", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.78F, -3.9084F, 0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r102 = chest.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(9, 80).addBox(1.3842F, -1.3814F, -0.0414F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4F, -0.3F, -2.0F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r103 = chest.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(6, 80).addBox(1.3842F, -1.5726F, -0.032F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4F, -0.0869F, -4.0009F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r104 = chest.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(64, 14).mirror().addBox(-4.2446F, -1.8776F, -0.5238F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3158F, 0.2141F, -1.3862F, -0.092F, 0.2809F, -1.4032F));

		PartDefinition cube_r105 = chest.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(64, 20).mirror().addBox(-2.891F, -0.4534F, -0.5238F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3158F, 0.2141F, -1.3862F, 0.07F, 0.2871F, -0.839F));

		PartDefinition cube_r106 = chest.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(79, 74).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3158F, 0.2141F, -1.3862F, 0.1876F, 0.2005F, -0.3612F));

		PartDefinition cube_r107 = chest.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(80, 3).mirror().addBox(-1.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3158F, 0.314F, -3.4862F, 0.2361F, 0.2576F, -0.422F));

		PartDefinition cube_r108 = chest.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(38, 64).mirror().addBox(-2.891F, -0.4534F, -0.5238F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3158F, 0.314F, -3.4862F, 0.0864F, 0.3595F, -0.9056F));

		PartDefinition cube_r109 = chest.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(80, 5).mirror().addBox(-3.2446F, -1.8776F, -0.5238F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.3158F, 0.314F, -3.4862F, -0.1195F, 0.3503F, -1.4836F));

		PartDefinition cube_r110 = chest.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(80, 5).addBox(2.2446F, -1.8776F, -0.5238F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2842F, 0.314F, -3.4862F, -0.1195F, -0.3503F, 1.4836F));

		PartDefinition cube_r111 = chest.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(38, 64).addBox(0.891F, -0.4534F, -0.5238F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2842F, 0.314F, -3.4862F, 0.0864F, -0.3595F, 0.9056F));

		PartDefinition cube_r112 = chest.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(80, 3).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2842F, 0.314F, -3.4862F, 0.2361F, -0.2576F, 0.422F));

		PartDefinition cube_r113 = chest.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(79, 74).addBox(0.0F, 0.0F, -0.5F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2842F, 0.2141F, -1.3862F, 0.1876F, -0.2005F, 0.3612F));

		PartDefinition cube_r114 = chest.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(64, 20).addBox(0.891F, -0.4534F, -0.5238F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2842F, 0.2141F, -1.3862F, 0.07F, -0.2871F, 0.839F));

		PartDefinition cube_r115 = chest.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(64, 14).addBox(2.2446F, -1.8776F, -0.5238F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2842F, 0.2141F, -1.3862F, -0.092F, -0.2809F, 1.4032F));

		PartDefinition cube_r116 = chest.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(70, 28).addBox(-0.5F, -0.1642F, 1.4482F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(0, 38).addBox(-0.5F, -0.1642F, -1.1518F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.0158F, 3.8987F, -3.8826F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r117 = chest.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(0, 21).addBox(0.8842F, -1.442F, -3.8209F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(-1.4F, 1.0F, -0.1F, 0.0873F, 0.0F, 0.0F));

		PartDefinition bone3 = chest.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offset(3.3842F, 4.1381F, -5.9865F));

		PartDefinition bone4 = bone3.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offset(-0.6F, -0.9889F, 2.0948F));

		PartDefinition cube_r118 = bone4.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(70, 22).addBox(-0.5F, -1.2F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F))
				.texOffs(15, 70).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(-0.6821F, -0.7501F, -1.3533F, -0.7752F, 0.0518F, -0.1398F));

		PartDefinition cube_r119 = bone4.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(40, 78).addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.5652F, -0.0711F, -0.9469F, -1.037F, 0.0518F, -0.1398F));

		PartDefinition cube_r120 = bone4.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(78, 37).addBox(-0.5F, -0.35F, -0.45F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(-0.5373F, -0.1359F, -0.2397F, -2.1715F, 0.0518F, -0.1398F));

		PartDefinition cube_r121 = bone4.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(35, 78).addBox(-0.5F, -0.35F, -0.675F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(-0.5373F, -0.1359F, -0.2397F, -2.7387F, 0.0518F, -0.1398F));

		PartDefinition cube_r122 = bone4.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(70, 7).addBox(-0.5F, -0.65F, -0.675F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.6789F, -1.0735F, -0.4241F, -3.1314F, 0.0518F, -0.1398F));

		PartDefinition cube_r123 = bone4.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(60, 29).addBox(-0.5F, -2.9F, -0.9F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(-0.9649F, -3.3772F, 0.3047F, 2.6718F, 0.0518F, -0.1398F));

		PartDefinition cube_r124 = bone4.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(66, 69).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-1.0303F, -4.0181F, 0.779F, -2.2064F, 0.0518F, -0.1398F));

		PartDefinition cube_r125 = bone4.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(17, 18).addBox(-0.1F, 0.0F, -0.5F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2872F, 1.3683F, 1.8528F, -0.4556F, -1.1025F, -0.0847F));

		PartDefinition cube_r126 = bone4.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(11, 32).addBox(-0.1F, 0.0F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2872F, 1.3683F, 1.8528F, -0.5724F, -0.9705F, 0.0209F));

		PartDefinition cube_r127 = bone4.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(54, 8).addBox(-0.1F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.2872F, 1.3683F, 1.8528F, -0.4048F, -0.7385F, -0.1955F));

		PartDefinition cube_r128 = bone4.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(9, 39).addBox(-0.7F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-2.2F, 1.0687F, 0.9027F, -0.3065F, -0.0832F, 0.0263F));

		PartDefinition cube_r129 = bone4.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(43, 10).addBox(-1.0F, -0.5F, -0.7F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.7297F, 0.0553F, -0.8053F, -0.5782F, -0.3385F, -0.3368F));

		PartDefinition cube_r130 = bone4.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(61, 69).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(-1.0677F, -4.5167F, 1.4036F, -0.8974F, 0.0518F, -0.1398F));

		PartDefinition cube_r131 = bone4.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(56, 69).addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-1.0287F, -4.5374F, 2.2023F, 0.0189F, 0.0518F, -0.1398F));

		PartDefinition cube_r132 = bone4.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(70, 4).addBox(-0.5F, -0.35F, -1.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F))
				.texOffs(9, 34).addBox(-0.5F, -0.35F, -0.6F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(-0.8592F, -2.7772F, 0.7106F, 0.7607F, 0.0518F, -0.1398F));

		PartDefinition cube_r133 = bone4.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(33, 26).addBox(-0.3501F, 0.1644F, -0.4419F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(-1.5037F, 0.0327F, -1.5786F, -0.6298F, -0.0899F, 0.9119F));

		PartDefinition cube_r134 = bone4.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(65, 22).addBox(-0.4383F, -0.9841F, -0.9087F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(-1.5037F, 0.0327F, -1.5786F, 0.0567F, -0.0233F, 0.7042F));

		PartDefinition cube_r135 = bone4.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(0, 33).addBox(-0.3144F, -1.1327F, -0.4871F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(-1.5037F, 0.0327F, -1.5786F, 0.8133F, -0.1656F, 0.2975F));

		PartDefinition bone5 = bone3.addOrReplaceChild("bone5", CubeListBuilder.create(), PartPose.offset(-6.2F, -0.9889F, 2.0948F));

		PartDefinition cube_r136 = bone5.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(70, 22).mirror().addBox(-0.5F, -1.2F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false)
				.texOffs(15, 70).mirror().addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(0.6821F, -0.7501F, -1.3533F, -0.7752F, -0.0518F, 0.1398F));

		PartDefinition cube_r137 = bone5.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(40, 78).mirror().addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.5652F, -0.0711F, -0.9469F, -1.037F, -0.0518F, 0.1398F));

		PartDefinition cube_r138 = bone5.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(78, 37).mirror().addBox(-0.5F, -0.35F, -0.45F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.5373F, -0.1359F, -0.2397F, -2.1715F, -0.0518F, 0.1398F));

		PartDefinition cube_r139 = bone5.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(35, 78).mirror().addBox(-0.5F, -0.35F, -0.675F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(0.5373F, -0.1359F, -0.2397F, -2.7387F, -0.0518F, 0.1398F));

		PartDefinition cube_r140 = bone5.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(70, 7).mirror().addBox(-0.5F, -0.65F, -0.675F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.6789F, -1.0735F, -0.4241F, -3.1314F, -0.0518F, 0.1398F));

		PartDefinition cube_r141 = bone5.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(60, 29).mirror().addBox(-0.5F, -2.9F, -0.9F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.9649F, -3.3772F, 0.3047F, 2.6718F, -0.0518F, 0.1398F));

		PartDefinition cube_r142 = bone5.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(66, 69).mirror().addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(1.0303F, -4.0181F, 0.779F, -2.2064F, -0.0518F, 0.1398F));

		PartDefinition cube_r143 = bone5.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(17, 18).mirror().addBox(-6.9F, 0.0F, -0.5F, 7.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(2.2872F, 1.3683F, 1.8528F, -0.4556F, 1.1025F, 0.0847F));

		PartDefinition cube_r144 = bone5.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(11, 32).mirror().addBox(-4.9F, 0.0F, -0.5F, 5.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(2.2872F, 1.3683F, 1.8528F, -0.5724F, 0.9705F, -0.0209F));

		PartDefinition cube_r145 = bone5.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(54, 8).mirror().addBox(-2.9F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(2.2872F, 1.3683F, 1.8528F, -0.4048F, 0.7385F, 0.1955F));

		PartDefinition cube_r146 = bone5.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(9, 39).mirror().addBox(-0.3F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(2.2F, 1.0687F, 0.9027F, -0.3065F, 0.0832F, -0.0263F));

		PartDefinition cube_r147 = bone5.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(43, 10).mirror().addBox(-1.0F, -0.5F, -0.7F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.7297F, 0.0553F, -0.8053F, -0.5782F, 0.3385F, 0.3368F));

		PartDefinition cube_r148 = bone5.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(61, 69).mirror().addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(1.0677F, -4.5167F, 1.4036F, -0.8974F, -0.0518F, 0.1398F));

		PartDefinition cube_r149 = bone5.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(56, 69).mirror().addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(1.0287F, -4.5374F, 2.2023F, 0.0189F, -0.0518F, 0.1398F));

		PartDefinition cube_r150 = bone5.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(70, 4).mirror().addBox(-0.5F, -0.35F, -1.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false)
				.texOffs(9, 34).mirror().addBox(-0.5F, -0.35F, -0.6F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(0.8592F, -2.7772F, 0.7106F, 0.7607F, -0.0518F, 0.1398F));

		PartDefinition cube_r151 = bone5.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(33, 26).mirror().addBox(-0.6499F, 0.1644F, -0.4419F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.4F)).mirror(false), PartPose.offsetAndRotation(1.5037F, 0.0327F, -1.5786F, -0.6298F, 0.0899F, -0.9119F));

		PartDefinition cube_r152 = bone5.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(65, 22).mirror().addBox(-0.5617F, -0.9841F, -0.9087F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.4F)).mirror(false), PartPose.offsetAndRotation(1.5037F, 0.0327F, -1.5786F, 0.0567F, 0.0233F, -0.7042F));

		PartDefinition cube_r153 = bone5.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(0, 33).mirror().addBox(-0.6856F, -1.1327F, -0.4871F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.4F)).mirror(false), PartPose.offsetAndRotation(1.5037F, 0.0327F, -1.5786F, 0.8133F, 0.1656F, -0.2975F));

		PartDefinition leftArm2 = bone3.addOrReplaceChild("leftArm2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.6525F, -1.2127F, 2.1819F, -0.2991F, -0.9634F, 0.95F));

		PartDefinition cube_r154 = leftArm2.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(30, 79).addBox(-1.0F, -0.5F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(5.5924F, 0.3081F, -1.0557F, 0.0F, -0.9076F, 0.0F));

		PartDefinition cube_r155 = leftArm2.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(42, 29).addBox(0.0F, -0.5F, -0.9F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(1.8107F, 0.3081F, 0.2515F, 0.0F, 0.3578F, 0.0F));

		PartDefinition cube_r156 = leftArm2.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(52, 59).addBox(-4.975F, -0.5F, 0.55F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(4.7058F, 0.3081F, -1.3522F, 0.0F, 0.0524F, 0.0F));

		PartDefinition leftArm = leftArm2.addOrReplaceChild("leftArm", CubeListBuilder.create(), PartPose.offsetAndRotation(6.2638F, -0.0443F, -2.2783F, 0.5868F, 0.1076F, 0.7495F));

		PartDefinition cube_r157 = leftArm.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(30, 11).addBox(-1.2612F, -0.1123F, -0.4094F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5844F, 0.5462F, -0.7948F, 0.0F, 0.5672F, 0.0F));

		PartDefinition cube_r158 = leftArm.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(23, 50).addBox(-2.7439F, -0.3673F, -0.9694F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(2.2414F, 0.1462F, -0.6432F, 0.1243F, 0.51F, 0.2506F));

		PartDefinition cube_r159 = leftArm.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(30, 3).addBox(-1.6439F, -0.7673F, -0.9694F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.2887F, 0.5462F, -0.0932F, 0.0F, 0.5236F, 0.0F));

		PartDefinition leftArm3 = leftArm.addOrReplaceChild("leftArm3", CubeListBuilder.create().texOffs(26, 63).addBox(-0.5567F, -1.575F, -0.9681F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(3.9262F, 0.5543F, -2.2713F, 0.0F, 0.2618F, 0.0F));

		PartDefinition leftArm11 = leftArm3.addOrReplaceChild("leftArm11", CubeListBuilder.create().texOffs(27, 44).addBox(-0.7879F, -2.0F, -1.9879F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.2299F, 0.4148F, -0.9324F, -0.0436F, 0.0873F, 0.0F));

		PartDefinition cube_r160 = leftArm11.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(41, 49).addBox(0.0F, 0.0F, -2.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9021F, 0.5F, -1.5641F, 0.0F, 0.48F, 0.0F));

		PartDefinition leftArm12 = leftArm11.addOrReplaceChild("leftArm12", CubeListBuilder.create().texOffs(50, 17).addBox(-0.7879F, -1.5F, -1.9879F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offset(0.0F, -0.5F, -2.0F));

		PartDefinition cube_r161 = leftArm12.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(80, 65).addBox(-1.0F, -0.7F, 0.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.3106F, -0.9F, -2.7087F, -0.1745F, 0.2182F, 0.0F));

		PartDefinition cube_r162 = leftArm12.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(0, 50).addBox(0.0F, 0.0F, -2.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.085F, -0.4309F, -1.5817F, -0.1879F, 0.4328F, -0.0414F));

		PartDefinition cube_r163 = leftArm12.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(47, 43).addBox(0.0F, 0.0F, -2.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.9406F, 0.3F, -0.9302F, 0.0F, 0.48F, 0.0F));

		PartDefinition leftArm4 = leftArm3.addOrReplaceChild("leftArm4", CubeListBuilder.create().texOffs(14, 59).addBox(-0.7879F, 0.0F, -1.9879F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.2625F, -1.5833F, -0.8477F, -0.5672F, 0.0873F, 0.0F));

		PartDefinition rightArm2 = bone3.addOrReplaceChild("rightArm2", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.1475F, -1.2127F, 2.1819F, -0.3581F, 0.6739F, -1.0066F));

		PartDefinition cube_r164 = rightArm2.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(30, 79).mirror().addBox(0.0F, -0.5F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-5.5924F, 0.3081F, -1.0557F, 0.0F, 0.9076F, 0.0F));

		PartDefinition cube_r165 = rightArm2.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(42, 29).mirror().addBox(-4.0F, -0.5F, -0.9F, 4.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-1.8107F, 0.3081F, 0.2515F, 0.0F, -0.3578F, 0.0F));

		PartDefinition cube_r166 = rightArm2.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(52, 59).mirror().addBox(2.975F, -0.5F, 0.55F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-4.7058F, 0.3081F, -1.3522F, 0.0F, -0.0524F, 0.0F));

		PartDefinition rightArm = rightArm2.addOrReplaceChild("rightArm", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.2638F, -0.0443F, -2.2783F, 0.8241F, -0.7226F, -1.2987F));

		PartDefinition cube_r167 = rightArm.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(30, 11).mirror().addBox(-3.7388F, -0.1123F, -0.4094F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.5844F, 0.5462F, -0.7948F, 0.0F, -0.5672F, 0.0F));

		PartDefinition cube_r168 = rightArm.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(23, 50).mirror().addBox(-0.2561F, -0.3673F, -0.9694F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)).mirror(false), PartPose.offsetAndRotation(-2.2414F, 0.1462F, -0.6432F, 0.1243F, -0.51F, -0.2506F));

		PartDefinition cube_r169 = rightArm.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(30, 3).mirror().addBox(-3.3561F, -0.7673F, -0.9694F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.2887F, 0.5462F, -0.0932F, 0.0F, -0.5236F, 0.0F));

		PartDefinition rightArm3 = rightArm.addOrReplaceChild("rightArm3", CubeListBuilder.create().texOffs(26, 63).mirror().addBox(-0.4433F, -1.575F, -0.9681F, 1.0F, 3.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-3.9262F, 0.5543F, -2.2713F, 0.0F, 0.9599F, 0.0F));

		PartDefinition rightArm11 = rightArm3.addOrReplaceChild("rightArm11", CubeListBuilder.create().texOffs(27, 44).mirror().addBox(-0.2121F, -2.0F, -1.9879F, 1.0F, 3.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.2299F, 0.4148F, -0.9324F, -0.0436F, -0.0873F, 0.0F));

		PartDefinition cube_r170 = rightArm11.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(41, 49).mirror().addBox(-2.0F, 0.0F, -2.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.9021F, 0.5F, -1.5641F, 0.0F, -0.48F, 0.0F));

		PartDefinition rightArm12 = rightArm11.addOrReplaceChild("rightArm12", CubeListBuilder.create().texOffs(50, 17).mirror().addBox(-0.2121F, -1.5F, -1.9879F, 1.0F, 2.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offset(0.0F, -0.5F, -2.0F));

		PartDefinition cube_r171 = rightArm12.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(80, 65).mirror().addBox(0.0F, -0.7F, 0.0F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.3106F, -0.9F, -2.7087F, -0.1745F, -0.2182F, 0.0F));

		PartDefinition cube_r172 = rightArm12.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(0, 50).mirror().addBox(-2.0F, 0.0F, -2.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(1.085F, -0.4309F, -1.5817F, -0.1879F, -0.4328F, 0.0414F));

		PartDefinition cube_r173 = rightArm12.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(47, 43).mirror().addBox(-2.0F, 0.0F, -2.0F, 2.0F, 0.0F, 2.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(0.9406F, 0.3F, -0.9302F, 0.0F, -0.48F, 0.0F));

		PartDefinition rightArm4 = rightArm3.addOrReplaceChild("rightArm4", CubeListBuilder.create().texOffs(14, 59).mirror().addBox(-0.2121F, 0.0F, -1.9879F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.2625F, -1.5833F, -0.8477F, -0.5672F, -0.0873F, 0.0F));

		PartDefinition Neck2 = chest.addOrReplaceChild("Neck2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.9288F, -3.9716F, -0.0567F, 0.0871F, -0.0049F));

		PartDefinition cube_r174 = Neck2.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(38, 81).addBox(1.3842F, -1.4041F, -0.0931F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4F, -0.7094F, -2.0119F, 0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r175 = Neck2.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(51, 26).mirror().addBox(-3.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.4174F, -0.3248F, -1.499F, 0.5282F, 0.811F, -0.6766F));

		PartDefinition cube_r176 = Neck2.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(51, 26).addBox(0.0F, 0.0F, -0.5F, 3.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.3857F, -0.3248F, -1.499F, 0.5282F, -0.811F, 0.6766F));

		PartDefinition cube_r177 = Neck2.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(53, 28).addBox(0.8842F, -1.0375F, 2.0526F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4F, 0.4906F, -4.0119F, 0.1222F, 0.0F, 0.0F));

		PartDefinition neck3 = Neck2.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.779F, -2.1063F, 0.1314F, 0.0865F, 0.0114F));

		PartDefinition cube_r178 = neck3.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(20, 80).addBox(1.3842F, -1.4405F, 0.0096F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4F, 0.1142F, -2.0106F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r179 = neck3.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(59, 0).addBox(0.8842F, -1.0572F, 2.3512F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4F, 1.2F, -4.3F, 0.0349F, 0.0F, 0.0F));

		PartDefinition neck = neck3.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4842F, 0.0999F, -2.0021F, 0.1072F, 0.217F, 0.0232F));

		PartDefinition cube_r180 = neck.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(19, 55).addBox(0.8842F, -1.0572F, 0.3512F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8842F, 1.1001F, -2.2979F, 0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r181 = neck.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(12, 80).addBox(1.3842F, -1.5722F, -0.4294F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8842F, 0.2142F, -1.5085F, 0.1309F, 0.0F, 0.0F));

		PartDefinition neck4 = neck.addOrReplaceChild("neck4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.075F, -1.975F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r182 = neck4.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(46, 55).addBox(0.8842F, -1.0572F, 0.3512F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.8842F, 1.1001F, -2.2979F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Head = neck4.addOrReplaceChild("Head", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.565F, -0.2945F, 0.1529F, 0.2779F, 0.0F, 0.0F));

		PartDefinition cube_r183 = Head.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(60, 56).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.065F, 0.2851F, -4.4229F, 2.8798F, 0.0F, 0.0F));

		PartDefinition cube_r184 = Head.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(60, 53).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.065F, 0.4587F, -3.4381F, 1.3963F, 0.0F, 0.0F));

		PartDefinition cube_r185 = Head.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(60, 37).addBox(-1.0F, -1.0F, 0.4F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.065F, 0.9694F, -2.4898F, 1.4573F, 0.0F, 0.0F));

		PartDefinition cube_r186 = Head.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(11, 21).addBox(-0.5F, -2.325F, -0.55F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.065F, -1.2687F, -8.8322F, -1.5446F, 0.0F, 0.0F));

		PartDefinition cube_r187 = Head.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(15, 73).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.065F, -1.0402F, -13.4263F, 0.7112F, 0.0F, 0.0F));

		PartDefinition cube_r188 = Head.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(64, 72).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.065F, -1.277F, -12.875F, 1.9766F, 0.0F, 0.0F));

		PartDefinition cube_r189 = Head.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(59, 72).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.065F, -1.4399F, -12.2976F, -2.8667F, 0.0F, 0.0F));

		PartDefinition cube_r190 = Head.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(72, 54).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.065F, -1.5518F, -11.7081F, -1.3832F, 0.0F, 0.0F));

		PartDefinition cube_r191 = Head.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(9, 50).addBox(-0.5F, -1.6F, -0.275F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.193F))
				.texOffs(55, 65).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.065F, -0.9728F, -10.1004F, -1.5577F, 0.0F, 0.0F));

		PartDefinition cube_r192 = Head.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(50, 65).addBox(-0.5F, -1.8F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.065F, -1.5726F, -10.1161F, -1.5446F, 0.0F, 0.0F));

		PartDefinition cube_r193 = Head.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(63, 7).addBox(-1.0F, -1.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(0.062F, -1.861F, -3.8972F, 3.1372F, 0.0F, 0.0F));

		PartDefinition cube_r194 = Head.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(60, 34).addBox(-1.5F, -0.05F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(0.565F, -1.768F, -5.8703F, 1.6755F, 0.0F, 0.0F));

		PartDefinition cube_r195 = Head.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(71, 59).addBox(-0.5F, 0.0F, -0.025F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(0.065F, -1.6868F, -6.8626F, 0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r196 = Head.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(63, 4).addBox(-1.0F, 0.0F, -0.95F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(0.065F, -1.7052F, -2.9385F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r197 = Head.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(45, 65).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.065F, -1.5748F, -1.9597F, -0.4102F, 0.0F, 0.0F));

		PartDefinition cube_r198 = Head.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(31, 65).addBox(-0.5F, -0.3624F, 0.0069F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.065F, -1.3652F, -3.009F, -0.1484F, 0.0F, 0.0F));

		PartDefinition leftFace = Head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offset(2.229F, -1.5413F, -2.1664F));

		PartDefinition cube_r199 = leftFace.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(14, 52).addBox(-0.8F, -2.5F, -0.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.363F, 0.3613F, -5.8622F, -1.6417F, 0.0231F, -1.6143F));

		PartDefinition cube_r200 = leftFace.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(27, 37).addBox(-1.1F, -1.9F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(5, 68).addBox(-0.7F, -1.9F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(59, 44).addBox(-0.7F, -1.5F, -0.7F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-1.3439F, 0.3453F, -5.864F, -1.6406F, 0.0262F, -1.5708F));

		PartDefinition cube_r201 = leftFace.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(57, 10).addBox(-0.5F, -0.525F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.353F)), PartPose.offsetAndRotation(-1.4316F, 0.3144F, -4.4008F, -0.0248F, 0.0703F, -0.6981F));

		PartDefinition cube_r202 = leftFace.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(10, 68).addBox(-0.65F, -0.35F, -0.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.348F)), PartPose.offsetAndRotation(-1.5167F, 0.0071F, -4.6574F, -0.3303F, 0.0703F, -0.6981F));

		PartDefinition cube_r203 = leftFace.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(0, 64).addBox(-0.7F, -1.0F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-1.3812F, 0.4068F, -7.3241F, -1.5418F, 0.0582F, -1.5255F));

		PartDefinition cube_r204 = leftFace.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(63, 40).addBox(-0.675F, -0.3F, -0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-1.6753F, 0.0754F, -6.6501F, -1.5083F, 0.018F, -0.6968F));

		PartDefinition cube_r205 = leftFace.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(21, 59).addBox(-0.675F, -1.5F, -0.1F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(52, 10).addBox(-0.8F, -2.5F, -0.2F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.7478F, -0.0989F, -5.8473F, -1.5956F, 0.0703F, -0.6981F));

		PartDefinition cube_r206 = leftFace.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(40, 56).addBox(-0.8F, -0.3F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.6641F, 0.1697F, -4.6428F, -1.5446F, 0.0698F, 0.0018F));

		PartDefinition cube_r207 = leftFace.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(30, 73).addBox(-0.8F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.864F, 0.8928F, -11.7144F, 0.7829F, 0.3885F, 0.3604F));

		PartDefinition cube_r208 = leftFace.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(65, 65).addBox(-0.8F, -1.0F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.4217F, 0.3843F, -8.7364F, -1.5768F, 0.0116F, -2.0508F));

		PartDefinition cube_r209 = leftFace.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(66, 0).addBox(-0.8F, -1.8F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.864F, -0.0313F, -7.9497F, -1.5531F, 0.0193F, -0.8289F));

		PartDefinition cube_r210 = leftFace.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(19, 66).addBox(-0.7F, -1.7F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-1.4217F, 0.3739F, -7.9391F, -1.5733F, 0.0261F, -1.6668F));

		PartDefinition cube_r211 = leftFace.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(20, 74).addBox(-0.2F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.864F, 0.2643F, -10.7086F, 1.927F, -0.1987F, 0.4877F));

		PartDefinition cube_r212 = leftFace.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(5, 74).addBox(-0.8F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.864F, 0.1014F, -10.1311F, -2.9533F, 0.2015F, -0.8099F));

		PartDefinition cube_r213 = leftFace.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(0, 74).addBox(-0.8F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.864F, -0.0105F, -9.5417F, -1.4432F, 0.138F, -0.8202F));

		PartDefinition cube_r214 = leftFace.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(60, 65).addBox(-0.8F, -1.0F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.864F, -0.021F, -8.7417F, -1.562F, 0.0097F, -0.829F));

		PartDefinition cube_r215 = leftFace.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(73, 62).addBox(-0.8F, -0.175F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.3811F, 0.9623F, -11.2777F, -1.5504F, 0.8726F, 0.0156F));

		PartDefinition cube_r216 = leftFace.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(41, 14).addBox(-2.0F, -0.2F, -0.2F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.1868F, 0.8501F, -4.2769F, 1.9096F, 1.4197F, -1.9012F));

		PartDefinition cube_r217 = leftFace.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(79, 25).addBox(-1.0F, -0.5F, -0.525F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(55, 78).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-2.0539F, 1.6442F, -3.4723F, 2.4494F, 1.4975F, -2.2797F));

		PartDefinition cube_r218 = leftFace.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(15, 79).addBox(-5.2924F, 0.1674F, -0.5563F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(45, 78).addBox(-4.7924F, 0.1674F, -0.6313F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(55, 75).addBox(-4.2924F, 0.1674F, -0.6813F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-1.645F, 0.9344F, -8.7437F, 2.8259F, 1.4197F, -1.9012F));

		PartDefinition cube_r219 = leftFace.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(79, 9).addBox(-1.5F, -0.5F, -0.525F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(78, 60).addBox(-1.0F, -0.5F, -0.525F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(50, 78).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-1.4539F, 1.6442F, -3.8723F, 2.4494F, 1.4975F, -2.2797F));

		PartDefinition cube_r220 = leftFace.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(50, 75).addBox(-5.2924F, 0.1674F, -0.5562F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(45, 75).addBox(-4.7924F, 0.1674F, -0.6312F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(40, 75).addBox(-4.2924F, 0.1674F, -0.6812F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(35, 75).addBox(-3.7924F, 0.1674F, -0.7312F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(42, 35).addBox(-6.7924F, 0.7674F, -0.9812F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(42, 32).addBox(-6.7924F, 0.1674F, -0.9812F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.045F, 0.9344F, -9.1437F, 2.8259F, 1.4197F, -1.9012F));

		PartDefinition cube_r221 = leftFace.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(39, 21).addBox(-3.8F, -0.2F, -0.2F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.0449F, 0.6344F, -9.1476F, -2.0069F, 1.4955F, 0.1747F));

		PartDefinition cube_r222 = leftFace.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(27, 41).addBox(-3.8F, 0.4F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(39, 18).addBox(-3.8F, -0.2F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.045F, 0.9344F, -9.1437F, -1.396F, 1.4955F, 0.1747F));

		PartDefinition cube_r223 = leftFace.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(38, 61).addBox(-1.8F, -0.8F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.6741F, 0.3106F, -10.703F, -0.2364F, 1.4826F, 2.9931F));

		PartDefinition cube_r224 = leftFace.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(74, 25).addBox(-0.8F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.6566F, 0.2949F, -10.6563F, -2.8233F, 0.3624F, 0.1104F));

		PartDefinition cube_r225 = leftFace.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(74, 10).addBox(-0.8F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.1845F, 0.6552F, -10.7414F, 2.9832F, 0.4526F, -0.9885F));

		PartDefinition cube_r226 = leftFace.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(7, 61).addBox(-1.8F, -0.2F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.1845F, 0.6552F, -10.7414F, 0.8108F, 1.4826F, 2.9931F));

		PartDefinition cube_r227 = leftFace.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(0, 61).addBox(-1.8F, -0.2F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.1845F, 0.9552F, -10.7374F, 1.4217F, 1.4826F, 2.9931F));

		PartDefinition cube_r228 = leftFace.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(10, 74).addBox(-0.8F, -0.5F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.2871F, 0.6589F, -11.0232F, -1.4341F, 0.3224F, 0.3736F));

		PartDefinition cube_r229 = leftFace.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(73, 38).addBox(-0.8F, -0.725F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.364F, 0.9617F, -11.2307F, -1.5569F, 0.349F, 0.0048F));

		PartDefinition cube_r230 = leftFace.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(44, 72).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.0086F, 1.439F, -1.54F, -2.8623F, 0.1789F, 0.0F));

		PartDefinition cube_r231 = leftFace.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(77, 50).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.2336F, 0.9917F, -2.7843F, -0.5323F, 0.1789F, 0.0F));

		PartDefinition cube_r232 = leftFace.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(39, 72).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(-1.2902F, 0.4829F, -3.0972F, 0.5585F, 0.1789F, 0.0F));

		PartDefinition cube_r233 = leftFace.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(5, 64).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-1.2902F, 0.4829F, -3.0972F, 1.3875F, 0.1789F, 0.0F));

		PartDefinition cube_r234 = leftFace.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(75, 6).addBox(-0.5F, -0.8F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(75, 3).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.1286F, -0.2692F, -2.2038F, -3.0631F, 0.1789F, 0.0F));

		PartDefinition cube_r235 = leftFace.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(74, 74).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.022F, -0.2378F, -1.6142F, -1.6232F, 0.1789F, 0.0F));

		PartDefinition cube_r236 = leftFace.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(69, 74).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.9163F, -0.1543F, -1.0295F, -0.1396F, 0.1789F, 0.0F));

		PartDefinition cube_r237 = leftFace.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(74, 31).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.8382F, 0.2549F, -0.5977F, 0.8203F, 0.1789F, 0.0F));

		PartDefinition cube_r238 = leftFace.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(36, 66).addBox(-0.5F, -1.8F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(-0.8298F, 0.8531F, -0.5514F, 1.6493F, 0.1789F, 0.0F));

		PartDefinition cube_r239 = leftFace.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(72, 35).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.906F, 1.2736F, -0.9725F, 2.3475F, 0.1789F, 0.0F));

		PartDefinition cube_r240 = leftFace.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(25, 72).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.1147F, 1.3711F, -2.1267F, -1.6842F, 0.1789F, 0.0F));

		PartDefinition cube_r241 = leftFace.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(77, 34).addBox(0.1523F, -1.3191F, 1.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-2.2137F, 0.5404F, -4.5391F, -0.5061F, 0.1789F, 0.0F));

		PartDefinition cube_r242 = leftFace.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(0, 68).addBox(0.2528F, -3.3471F, -0.8211F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(67, 56).addBox(0.0778F, -3.3471F, -0.8211F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-2.3137F, 0.5404F, -4.5391F, -1.6406F, 0.1789F, 0.0F));

		PartDefinition cube_r243 = leftFace.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(51, 22).addBox(-0.5071F, -0.2927F, -0.5261F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.3201F, 0.0086F, -3.5135F, 2.2477F, -0.0849F, -1.7683F));

		PartDefinition cube_r244 = leftFace.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(57, 14).addBox(-0.8004F, -0.5072F, -0.5261F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.3201F, 0.0086F, -3.5135F, 2.9016F, -0.873F, -2.962F));

		PartDefinition cube_r245 = leftFace.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(33, 56).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.5831F, -0.3025F, -3.5398F, 0.3574F, -1.1774F, -0.3873F));

		PartDefinition cube_r246 = leftFace.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(71, 71).addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(-1.4322F, 1.6387F, -2.6346F, -0.3272F, 0.1789F, 0.0F));

		PartDefinition cube_r247 = leftFace.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(25, 78).addBox(-1.0F, -0.5F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0134F)), PartPose.offsetAndRotation(-1.1176F, 0.7978F, -3.6594F, -2.7059F, -1.2724F, -0.4418F));

		PartDefinition cube_r248 = leftFace.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(75, 77).addBox(-0.5F, -1.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0134F))
				.texOffs(70, 77).addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0136F)), PartPose.offsetAndRotation(-1.4515F, -0.3204F, -2.717F, -3.0151F, 0.1833F, 0.0F));

		PartDefinition cube_r249 = leftFace.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(65, 77).addBox(-0.5F, 0.0F, 0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.016F)), PartPose.offsetAndRotation(-1.2692F, -0.4161F, -1.7333F, -1.5752F, 0.1833F, 0.0F));

		PartDefinition cube_r250 = leftFace.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(77, 53).addBox(-0.5F, -0.875F, -0.45F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0134F)), PartPose.offsetAndRotation(-1.2621F, 0.1466F, -1.6941F, -1.7235F, 0.1789F, 0.0F));

		PartDefinition cube_r251 = leftFace.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(50, 49).addBox(-0.5F, 0.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0134F)), PartPose.offsetAndRotation(-1.2613F, 1.9186F, -1.6898F, -1.8544F, 0.1789F, 0.0F));

		PartDefinition cube_r252 = leftFace.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(55, 83).addBox(-0.5F, -1.0F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(-1.2489F, 0.4712F, 0.0651F, 2.9627F, 0.1789F, 0.0F));

		PartDefinition cube_r253 = leftFace.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(55, 83).addBox(-0.8F, -0.425F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.013F))
				.texOffs(52, 62).addBox(-1.5F, -0.425F, -0.1F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(-1.0316F, 0.857F, -0.4192F, 2.4653F, 0.1789F, 0.0F));

		PartDefinition cube_r254 = leftFace.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(59, 62).addBox(-2.0004F, -0.3685F, -1.0162F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(-0.4799F, 1.1463F, -0.1806F, 3.0325F, 0.0218F, 0.0349F));

		PartDefinition cube_r255 = leftFace.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(45, 62).addBox(-1.5F, 0.8F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.013F))
				.texOffs(75, 22).addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)), PartPose.offsetAndRotation(-1.1902F, 1.9273F, -1.2963F, 2.8143F, 0.1789F, 0.0F));

		PartDefinition cube_r256 = leftFace.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(56, 40).addBox(-0.8004F, -0.6389F, -2.0314F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F))
				.texOffs(60, 75).addBox(-0.8004F, 0.5611F, -0.7314F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(75, 28).addBox(-0.8004F, 0.5611F, -1.1314F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.4799F, 1.1463F, -0.1806F, 1.9853F, 0.0218F, 0.0349F));

		PartDefinition cube_r257 = leftFace.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(0, 57).addBox(-1.8F, -1.5F, -0.8F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.4426F, 0.6571F, 0.7628F, 1.9716F, -0.1107F, 0.3394F));

		PartDefinition cube_r258 = leftFace.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(25, 75).addBox(-1.0004F, -1.1331F, -0.9917F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.013F)), PartPose.offsetAndRotation(-0.4799F, 1.1463F, -0.1806F, 2.8143F, 0.0218F, 0.0349F));

		PartDefinition cube_r259 = leftFace.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(71, 68).addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.016F)), PartPose.offsetAndRotation(-1.0834F, 1.9404F, -0.706F, 3.1198F, 0.1789F, 0.0F));

		PartDefinition rightFace = Head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offset(-2.0991F, -1.5413F, -2.1664F));

		PartDefinition cube_r260 = rightFace.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(14, 52).mirror().addBox(-0.2F, -2.5F, -0.8F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.363F, 0.3613F, -5.8622F, -1.6417F, -0.0231F, 1.6143F));

		PartDefinition cube_r261 = rightFace.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(27, 37).mirror().addBox(0.1F, -1.9F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(5, 68).mirror().addBox(-0.3F, -1.9F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(59, 44).mirror().addBox(-0.3F, -1.5F, -0.7F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(1.3439F, 0.3453F, -5.864F, -1.6406F, -0.0262F, 1.5708F));

		PartDefinition cube_r262 = rightFace.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(57, 10).mirror().addBox(-0.5F, -0.525F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.353F)).mirror(false), PartPose.offsetAndRotation(1.4316F, 0.3144F, -4.4008F, -0.0248F, -0.0703F, 0.6981F));

		PartDefinition cube_r263 = rightFace.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(10, 68).mirror().addBox(-0.35F, -0.35F, -0.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.348F)).mirror(false), PartPose.offsetAndRotation(1.5167F, 0.0071F, -4.6574F, -0.3303F, -0.0703F, 0.6981F));

		PartDefinition cube_r264 = rightFace.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(0, 64).mirror().addBox(-0.3F, -1.0F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(1.3812F, 0.4068F, -7.3241F, -1.5418F, -0.0582F, 1.5255F));

		PartDefinition cube_r265 = rightFace.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(63, 40).mirror().addBox(-0.325F, -0.3F, -0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(1.6753F, 0.0754F, -6.6501F, -1.5083F, -0.018F, 0.6968F));

		PartDefinition cube_r266 = rightFace.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(21, 59).mirror().addBox(-0.325F, -1.5F, -0.1F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(52, 10).mirror().addBox(-0.2F, -2.5F, -0.2F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.7478F, -0.0989F, -5.8473F, -1.5956F, -0.0703F, 0.6981F));

		PartDefinition cube_r267 = rightFace.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(40, 56).mirror().addBox(-0.2F, -0.3F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.6641F, 0.1697F, -4.6428F, -1.5446F, -0.0698F, -0.0018F));

		PartDefinition cube_r268 = rightFace.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(30, 73).mirror().addBox(-0.2F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.864F, 0.8928F, -11.7144F, 0.7829F, -0.3885F, -0.3604F));

		PartDefinition cube_r269 = rightFace.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(65, 65).mirror().addBox(-0.2F, -1.0F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.4217F, 0.3843F, -8.7364F, -1.5768F, -0.0116F, 2.0508F));

		PartDefinition cube_r270 = rightFace.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(66, 0).mirror().addBox(-0.2F, -1.8F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.864F, -0.0313F, -7.9497F, -1.5531F, -0.0193F, 0.8289F));

		PartDefinition cube_r271 = rightFace.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(19, 66).mirror().addBox(-0.3F, -1.7F, -0.7F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(1.4217F, 0.3739F, -7.9391F, -1.5733F, -0.0261F, 1.6668F));

		PartDefinition cube_r272 = rightFace.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(20, 74).mirror().addBox(-0.8F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.864F, 0.2643F, -10.7086F, 1.927F, 0.1987F, -0.4877F));

		PartDefinition cube_r273 = rightFace.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(5, 74).mirror().addBox(-0.2F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.864F, 0.1014F, -10.1311F, -2.9533F, -0.2015F, 0.8099F));

		PartDefinition cube_r274 = rightFace.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(0, 74).mirror().addBox(-0.2F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.864F, -0.0105F, -9.5417F, -1.4432F, -0.138F, 0.8202F));

		PartDefinition cube_r275 = rightFace.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(60, 65).mirror().addBox(-0.2F, -1.0F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.864F, -0.021F, -8.7417F, -1.562F, -0.0097F, 0.829F));

		PartDefinition cube_r276 = rightFace.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(73, 62).mirror().addBox(-0.2F, -0.175F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.3811F, 0.9623F, -11.2777F, -1.5504F, -0.8726F, -0.0156F));

		PartDefinition cube_r277 = rightFace.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(41, 14).mirror().addBox(-2.0F, -0.2F, -0.2F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.1868F, 0.8501F, -4.2769F, 1.9096F, -1.4197F, 1.9012F));

		PartDefinition cube_r278 = rightFace.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(79, 25).mirror().addBox(0.0F, -0.5F, -0.525F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(55, 78).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(2.0539F, 1.6442F, -3.4723F, 2.4494F, -1.4975F, 2.2797F));

		PartDefinition cube_r279 = rightFace.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(15, 79).mirror().addBox(4.2924F, 0.1674F, -0.5563F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(45, 78).mirror().addBox(3.7924F, 0.1674F, -0.6313F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(55, 75).mirror().addBox(3.2924F, 0.1674F, -0.6813F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(1.645F, 0.9344F, -8.7437F, 2.8259F, -1.4197F, 1.9012F));

		PartDefinition cube_r280 = rightFace.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(79, 9).mirror().addBox(0.5F, -0.5F, -0.525F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(78, 60).mirror().addBox(0.0F, -0.5F, -0.525F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(50, 78).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(1.4539F, 1.6442F, -3.8723F, 2.4494F, -1.4975F, 2.2797F));

		PartDefinition cube_r281 = rightFace.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(50, 75).mirror().addBox(4.2924F, 0.1674F, -0.5562F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(45, 75).mirror().addBox(3.7924F, 0.1674F, -0.6312F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(40, 75).mirror().addBox(3.2924F, 0.1674F, -0.6812F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(35, 75).mirror().addBox(2.7924F, 0.1674F, -0.7312F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(42, 35).mirror().addBox(2.7924F, 0.7674F, -0.9812F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(42, 32).mirror().addBox(2.7924F, 0.1674F, -0.9812F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.045F, 0.9344F, -9.1437F, 2.8259F, -1.4197F, 1.9012F));

		PartDefinition cube_r282 = rightFace.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(39, 21).mirror().addBox(-0.2F, -0.2F, -0.2F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.0449F, 0.6344F, -9.1476F, -2.0069F, -1.4955F, -0.1747F));

		PartDefinition cube_r283 = rightFace.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(27, 41).mirror().addBox(-0.2F, 0.4F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(39, 18).mirror().addBox(-0.2F, -0.2F, -0.5F, 4.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.045F, 0.9344F, -9.1437F, -1.396F, -1.4955F, -0.1747F));

		PartDefinition cube_r284 = rightFace.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(38, 61).mirror().addBox(-0.2F, -0.8F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.6741F, 0.3106F, -10.703F, -0.2364F, -1.4826F, -2.9931F));

		PartDefinition cube_r285 = rightFace.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(74, 25).mirror().addBox(-0.2F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.6566F, 0.2949F, -10.6563F, -2.8233F, -0.3624F, -0.1104F));

		PartDefinition cube_r286 = rightFace.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(74, 10).mirror().addBox(-0.2F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.1845F, 0.6552F, -10.7414F, 2.9832F, -0.4526F, 0.9885F));

		PartDefinition cube_r287 = rightFace.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(7, 61).mirror().addBox(-0.2F, -0.2F, -0.2F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.1845F, 0.6552F, -10.7414F, 0.8108F, -1.4826F, -2.9931F));

		PartDefinition cube_r288 = rightFace.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(0, 61).mirror().addBox(-0.2F, -0.2F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.1845F, 0.9552F, -10.7374F, 1.4217F, -1.4826F, -2.9931F));

		PartDefinition cube_r289 = rightFace.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(10, 74).mirror().addBox(-0.2F, -0.5F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.2871F, 0.6589F, -11.0232F, -1.4341F, -0.3224F, -0.3736F));

		PartDefinition cube_r290 = rightFace.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(73, 38).mirror().addBox(-0.2F, -0.725F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.364F, 0.9617F, -11.2307F, -1.5569F, -0.349F, -0.0048F));

		PartDefinition cube_r291 = rightFace.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(44, 72).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.0086F, 1.439F, -1.54F, -2.8623F, -0.1789F, 0.0F));

		PartDefinition cube_r292 = rightFace.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(77, 50).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.2336F, 0.9917F, -2.7843F, -0.5323F, -0.1789F, 0.0F));

		PartDefinition cube_r293 = rightFace.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(39, 72).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(1.2902F, 0.4829F, -3.0972F, 0.5585F, -0.1789F, 0.0F));

		PartDefinition cube_r294 = rightFace.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(5, 64).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(1.2902F, 0.4829F, -3.0972F, 1.3875F, -0.1789F, 0.0F));

		PartDefinition cube_r295 = rightFace.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(75, 6).mirror().addBox(-0.5F, -0.8F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(75, 3).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.1286F, -0.2692F, -2.2038F, -3.0631F, -0.1789F, 0.0F));

		PartDefinition cube_r296 = rightFace.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(74, 74).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.022F, -0.2378F, -1.6142F, -1.6232F, -0.1789F, 0.0F));

		PartDefinition cube_r297 = rightFace.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(69, 74).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.9163F, -0.1543F, -1.0295F, -0.1396F, -0.1789F, 0.0F));

		PartDefinition cube_r298 = rightFace.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(74, 31).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.8382F, 0.2549F, -0.5977F, 0.8203F, -0.1789F, 0.0F));

		PartDefinition cube_r299 = rightFace.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(36, 66).mirror().addBox(-0.5F, -1.8F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(0.8298F, 0.8531F, -0.5514F, 1.6493F, -0.1789F, 0.0F));

		PartDefinition cube_r300 = rightFace.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(72, 35).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.906F, 1.2736F, -0.9725F, 2.3475F, -0.1789F, 0.0F));

		PartDefinition cube_r301 = rightFace.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(25, 72).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.1147F, 1.3711F, -2.1267F, -1.6842F, -0.1789F, 0.0F));

		PartDefinition cube_r302 = rightFace.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(77, 34).mirror().addBox(-1.1523F, -1.3191F, 1.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(2.2137F, 0.5404F, -4.5391F, -0.5061F, -0.1789F, 0.0F));

		PartDefinition cube_r303 = rightFace.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(0, 68).mirror().addBox(-1.2528F, -3.3471F, -0.8211F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)).mirror(false)
				.texOffs(67, 56).mirror().addBox(-1.0778F, -3.3471F, -0.8211F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(2.3137F, 0.5404F, -4.5391F, -1.6406F, -0.1789F, 0.0F));

		PartDefinition cube_r304 = rightFace.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(51, 22).mirror().addBox(-0.4929F, -0.2927F, -0.5261F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.3201F, 0.0086F, -3.5135F, 2.2477F, 0.0849F, 1.7683F));

		PartDefinition cube_r305 = rightFace.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(57, 14).mirror().addBox(-0.1996F, -0.5072F, -0.5261F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.3201F, 0.0086F, -3.5135F, 2.9016F, 0.873F, 2.962F));

		PartDefinition cube_r306 = rightFace.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(33, 56).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.5831F, -0.3025F, -3.5398F, 0.3574F, 1.1774F, 0.3873F));

		PartDefinition cube_r307 = rightFace.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(71, 71).mirror().addBox(-0.5F, -1.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.013F)).mirror(false), PartPose.offsetAndRotation(1.4322F, 1.6387F, -2.6346F, -0.3272F, -0.1789F, 0.0F));

		PartDefinition cube_r308 = rightFace.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(25, 78).mirror().addBox(0.0F, -0.5F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0134F)).mirror(false), PartPose.offsetAndRotation(1.1176F, 0.7978F, -3.6594F, -2.7059F, 1.2724F, 0.4418F));

		PartDefinition cube_r309 = rightFace.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(75, 77).mirror().addBox(-0.5F, -1.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0134F)).mirror(false)
				.texOffs(70, 77).mirror().addBox(-0.5F, -1.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0136F)).mirror(false), PartPose.offsetAndRotation(1.4515F, -0.3204F, -2.717F, -3.0151F, -0.1833F, 0.0F));

		PartDefinition cube_r310 = rightFace.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(65, 77).mirror().addBox(-0.5F, 0.0F, 0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.016F)).mirror(false), PartPose.offsetAndRotation(1.2692F, -0.4161F, -1.7333F, -1.5752F, -0.1833F, 0.0F));

		PartDefinition cube_r311 = rightFace.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(77, 53).mirror().addBox(-0.5F, -0.875F, -0.45F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0134F)).mirror(false), PartPose.offsetAndRotation(1.2621F, 0.1466F, -1.6941F, -1.7235F, -0.1789F, 0.0F));

		PartDefinition cube_r312 = rightFace.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(50, 49).mirror().addBox(-0.5F, 0.0F, -2.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.0134F)).mirror(false), PartPose.offsetAndRotation(1.2613F, 1.9186F, -1.6898F, -1.8544F, -0.1789F, 0.0F));

		PartDefinition cube_r313 = rightFace.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(55, 83).mirror().addBox(-0.5F, -1.0F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.013F)).mirror(false), PartPose.offsetAndRotation(1.2489F, 0.4712F, 0.0651F, 2.9627F, -0.1789F, 0.0F));

		PartDefinition cube_r314 = rightFace.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(55, 83).mirror().addBox(-0.2F, -0.425F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.013F)).mirror(false)
				.texOffs(52, 62).mirror().addBox(-0.5F, -0.425F, -0.1F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).mirror(false), PartPose.offsetAndRotation(1.0316F, 0.857F, -0.4192F, 2.4653F, -0.1789F, 0.0F));

		PartDefinition cube_r315 = rightFace.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(59, 62).mirror().addBox(0.0004F, -0.3685F, -1.0162F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).mirror(false), PartPose.offsetAndRotation(0.4799F, 1.1463F, -0.1806F, 3.0325F, -0.0218F, -0.0349F));

		PartDefinition cube_r316 = rightFace.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(45, 62).mirror().addBox(-0.5F, 0.8F, -1.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.013F)).mirror(false)
				.texOffs(75, 22).mirror().addBox(-0.5F, 0.0F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.01F)).mirror(false), PartPose.offsetAndRotation(1.1902F, 1.9273F, -1.2963F, 2.8143F, -0.1789F, 0.0F));

		PartDefinition cube_r317 = rightFace.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(56, 40).mirror().addBox(-0.1996F, -0.6389F, -2.0314F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(60, 75).mirror().addBox(-0.1996F, 0.5611F, -0.7314F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(75, 28).mirror().addBox(-0.1996F, 0.5611F, -1.1314F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.4799F, 1.1463F, -0.1806F, 1.9853F, -0.0218F, -0.0349F));

		PartDefinition cube_r318 = rightFace.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(0, 57).mirror().addBox(-0.2F, -1.5F, -0.8F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.4426F, 0.6571F, 0.7628F, 1.9716F, 0.1107F, -0.3394F));

		PartDefinition cube_r319 = rightFace.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(25, 75).mirror().addBox(0.0004F, -1.1331F, -0.9917F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.013F)).mirror(false), PartPose.offsetAndRotation(0.4799F, 1.1463F, -0.1806F, 2.8143F, -0.0218F, -0.0349F));

		PartDefinition cube_r320 = rightFace.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(71, 68).mirror().addBox(-0.5F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.016F)).mirror(false), PartPose.offsetAndRotation(1.0834F, 1.9404F, -0.706F, 3.1198F, -0.1789F, 0.0F));

		PartDefinition Lowerjaw = Head.addOrReplaceChild("Lowerjaw", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.2633F, -1.8875F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r321 = Lowerjaw.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(49, 72).mirror().addBox(-0.1017F, -0.5944F, -0.4338F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-1.4201F, 0.3437F, -0.3791F, -0.8111F, -0.1261F, -0.0038F));

		PartDefinition cube_r322 = Lowerjaw.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(72, 51).mirror().addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-1.0433F, -0.2402F, -0.2014F, -1.1427F, -0.1261F, -0.0038F));

		PartDefinition cube_r323 = Lowerjaw.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(54, 72).mirror().addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.094F)).mirror(false), PartPose.offsetAndRotation(-0.924F, -0.1544F, -1.1399F, 3.1333F, -0.1261F, -0.0038F));

		PartDefinition cube_r324 = Lowerjaw.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(66, 59).mirror().addBox(-0.1017F, -1.3944F, -0.3338F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(-1.4201F, 0.3437F, -0.3791F, -1.2038F, -0.1261F, -0.0038F));

		PartDefinition cube_r325 = Lowerjaw.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(75, 65).mirror().addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)).mirror(false), PartPose.offsetAndRotation(-0.9884F, 1.052F, -0.5956F, 0.1488F, -0.1261F, -0.0038F));

		PartDefinition cube_r326 = Lowerjaw.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(76, 0).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.099F)).mirror(false), PartPose.offsetAndRotation(-0.9626F, 0.3118F, -0.8218F, -1.7536F, -0.1261F, -0.0038F));

		PartDefinition cube_r327 = Lowerjaw.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(76, 13).mirror().addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.099F)).mirror(false), PartPose.offsetAndRotation(-0.8234F, -0.1614F, -1.9335F, 1.6498F, -0.1261F, -0.0038F));

		PartDefinition cube_r328 = Lowerjaw.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(38, 41).mirror().addBox(-0.5F, -0.1F, -2.9F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(-0.7228F, -0.0987F, -2.7247F, 0.1488F, -0.1261F, -0.0038F));

		PartDefinition cube_r329 = Lowerjaw.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(15, 76).mirror().addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.094F)).mirror(false), PartPose.offsetAndRotation(-0.373F, 0.3151F, -5.4717F, -1.3784F, -0.1261F, -0.0038F));

		PartDefinition cube_r330 = Lowerjaw.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(76, 16).mirror().addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.094F)).mirror(false), PartPose.offsetAndRotation(-0.2736F, 0.4677F, -6.2507F, -2.9055F, -0.1261F, -0.0038F));

		PartDefinition cube_r331 = Lowerjaw.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(39, 52).mirror().addBox(-0.5F, -0.1F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.088F)).mirror(false), PartPose.offsetAndRotation(-0.1956F, 1.4323F, -6.8367F, -2.9928F, -0.1261F, -0.0038F));

		PartDefinition cube_r332 = Lowerjaw.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(0, 53).mirror().addBox(-0.5F, -0.9F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.094F)).mirror(false), PartPose.offsetAndRotation(-0.4086F, 0.3751F, -5.1884F, -3.0801F, -0.1261F, -0.0038F));

		PartDefinition cube_r333 = Lowerjaw.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(76, 19).mirror().addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.086F)).mirror(false), PartPose.offsetAndRotation(-0.6351F, 0.2653F, -3.4061F, -1.5965F, -0.1261F, -0.0038F));

		PartDefinition cube_r334 = Lowerjaw.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(30, 76).mirror().addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.094F)).mirror(false)
				.texOffs(76, 41).mirror().addBox(-0.5F, -0.1F, -1.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(-0.7299F, 1.086F, -2.6332F, 3.0722F, -0.1261F, -0.0038F));

		PartDefinition cube_r335 = Lowerjaw.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(18, 42).mirror().addBox(-0.5503F, -0.6872F, 0.1805F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.2742F, 0.6548F, -6.6349F, -2.8536F, 0.0658F, -0.0016F));

		PartDefinition cube_r336 = Lowerjaw.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(19, 0).mirror().addBox(-0.5503F, -0.9451F, -0.8734F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.2742F, 0.6548F, -6.6349F, -2.9409F, 0.0658F, -0.0016F));

		PartDefinition cube_r337 = Lowerjaw.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(7, 57).mirror().addBox(-0.2503F, -0.6872F, -0.1196F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(76, 44).mirror().addBox(-0.2503F, -0.6872F, 1.4804F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.7552F, 1.4792F, -9.3898F, -2.8512F, -0.1434F, -0.0637F));

		PartDefinition cube_r338 = Lowerjaw.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(76, 47).mirror().addBox(-0.5F, -0.55F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.312F, 0.4879F, -5.9476F, 0.2797F, -0.1261F, -0.0038F));

		PartDefinition cube_r339 = Lowerjaw.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(76, 57).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(76, 68).mirror().addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(76, 71).mirror().addBox(-0.5F, -0.55F, 0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.3714F, 0.302F, -5.4845F, 0.1924F, -0.1261F, -0.0038F));

		PartDefinition cube_r340 = Lowerjaw.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(0, 77).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(5, 77).mirror().addBox(-0.5F, -0.475F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.5566F, -0.0332F, -4.0334F, 0.1052F, -0.1261F, -0.0038F));

		PartDefinition cube_r341 = Lowerjaw.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(10, 77).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.6829F, -0.0631F, -3.039F, 0.0179F, -0.1261F, -0.0038F));

		PartDefinition cube_r342 = Lowerjaw.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(17, 11).mirror().addBox(-0.2503F, -0.6872F, 0.1805F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.2742F, 0.6548F, -6.6349F, -2.8542F, -0.0179F, -0.0263F));

		PartDefinition cube_r343 = Lowerjaw.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(76, 0).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.099F)), PartPose.offsetAndRotation(1.0925F, 0.3118F, -0.8218F, -1.7536F, 0.1261F, 0.0038F));

		PartDefinition cube_r344 = Lowerjaw.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(76, 41).addBox(-0.5F, -0.1F, -1.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F))
				.texOffs(30, 76).addBox(-0.5F, -0.1F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.094F)), PartPose.offsetAndRotation(0.8599F, 1.086F, -2.6332F, 3.0722F, 0.1261F, 0.0038F));

		PartDefinition cube_r345 = Lowerjaw.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(76, 19).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.086F)), PartPose.offsetAndRotation(0.765F, 0.2653F, -3.4061F, -1.5965F, 0.1261F, 0.0038F));

		PartDefinition cube_r346 = Lowerjaw.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(0, 53).addBox(-0.5F, -0.9F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.094F)), PartPose.offsetAndRotation(0.5386F, 0.3751F, -5.1884F, -3.0801F, 0.1261F, 0.0038F));

		PartDefinition cube_r347 = Lowerjaw.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(39, 52).addBox(-0.5F, -0.1F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.088F)), PartPose.offsetAndRotation(0.3256F, 1.4323F, -6.8367F, -2.9928F, 0.1261F, 0.0038F));

		PartDefinition cube_r348 = Lowerjaw.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(19, 0).addBox(-0.4497F, -0.9451F, -0.8734F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4042F, 0.6548F, -6.6349F, -2.9409F, -0.0658F, 0.0016F));

		PartDefinition cube_r349 = Lowerjaw.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(76, 44).addBox(-0.7497F, -0.6872F, 1.4804F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(7, 57).addBox(-0.7497F, -0.6872F, -0.1196F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.8851F, 1.4792F, -9.3898F, -2.8512F, 0.1434F, 0.0637F));

		PartDefinition cube_r350 = Lowerjaw.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(17, 11).addBox(-0.7497F, -0.6872F, 0.1805F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.4042F, 0.6548F, -6.6349F, -2.8542F, 0.0179F, 0.0263F));

		PartDefinition cube_r351 = Lowerjaw.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(18, 42).addBox(-0.4497F, -0.6872F, 0.1805F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4042F, 0.6548F, -6.6349F, -2.8536F, -0.0658F, 0.0016F));

		PartDefinition cube_r352 = Lowerjaw.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(76, 16).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.094F)), PartPose.offsetAndRotation(0.4035F, 0.4677F, -6.2507F, -2.9055F, 0.1261F, 0.0038F));

		PartDefinition cube_r353 = Lowerjaw.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(15, 76).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.094F)), PartPose.offsetAndRotation(0.5029F, 0.3151F, -5.4717F, -1.3784F, 0.1261F, 0.0038F));

		PartDefinition cube_r354 = Lowerjaw.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(10, 77).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.8128F, -0.0631F, -3.039F, 0.0179F, 0.1261F, 0.0038F));

		PartDefinition cube_r355 = Lowerjaw.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(5, 77).addBox(-0.5F, -0.475F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(0, 77).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.6866F, -0.0332F, -4.0334F, 0.1052F, 0.1261F, 0.0038F));

		PartDefinition cube_r356 = Lowerjaw.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(76, 71).addBox(-0.5F, -0.55F, 0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(76, 68).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(76, 57).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.5013F, 0.302F, -5.4845F, 0.1924F, 0.1261F, 0.0038F));

		PartDefinition cube_r357 = Lowerjaw.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(76, 47).addBox(-0.5F, -0.55F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.4419F, 0.4879F, -5.9476F, 0.2797F, 0.1261F, 0.0038F));

		PartDefinition cube_r358 = Lowerjaw.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(38, 41).addBox(-0.5F, -0.1F, -2.9F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(0.8528F, -0.0987F, -2.7247F, 0.1488F, 0.1261F, 0.0038F));

		PartDefinition cube_r359 = Lowerjaw.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(76, 13).addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.099F)), PartPose.offsetAndRotation(0.9533F, -0.1614F, -1.9335F, 1.6498F, 0.1261F, 0.0038F));

		PartDefinition cube_r360 = Lowerjaw.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(54, 72).addBox(-0.5F, -0.9F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.094F)), PartPose.offsetAndRotation(1.0539F, -0.1544F, -1.1399F, 3.1333F, 0.1261F, 0.0038F));

		PartDefinition cube_r361 = Lowerjaw.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(72, 51).addBox(-0.5F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(1.1733F, -0.2402F, -0.2014F, -1.1427F, 0.1261F, 0.0038F));

		PartDefinition cube_r362 = Lowerjaw.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(75, 65).addBox(-0.5F, -0.9F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.093F)), PartPose.offsetAndRotation(1.1183F, 1.052F, -0.5956F, 0.1488F, 0.1261F, 0.0038F));

		PartDefinition cube_r363 = Lowerjaw.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(66, 59).addBox(-0.8983F, -1.3944F, -0.3338F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(1.55F, 0.3437F, -0.3791F, -1.2038F, 0.1261F, 0.0038F));

		PartDefinition cube_r364 = Lowerjaw.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(49, 72).addBox(-0.8983F, -0.5944F, -0.4338F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(1.55F, 0.3437F, -0.3791F, -0.8111F, 0.1261F, 0.0038F));

		PartDefinition Tail1 = Hips.addOrReplaceChild("Tail1", CubeListBuilder.create().texOffs(11, 26).addBox(-0.5158F, -0.6976F, -0.1156F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0158F, 0.4841F, 4.0187F, -0.2143F, -0.129F, 0.0222F));

		PartDefinition cube_r365 = Tail1.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(41, 81).addBox(1.3842F, -0.8901F, -0.0256F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4F, -0.7136F, 1.9178F, -0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r366 = Tail1.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(71, 80).addBox(1.3842F, -1.075F, 0.0F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4F, -0.6976F, -0.1156F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r367 = Tail1.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(30, 14).mirror().addBox(-1.6842F, -0.5F, -1.1F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5316F, 0.3024F, 0.9844F, 0.0F, 0.0873F, 0.0F));

		PartDefinition cube_r368 = Tail1.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(30, 14).addBox(-0.3158F, -0.5F, -1.1F, 2.0F, 0.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.5F, 0.3024F, 0.9844F, 0.0F, -0.0873F, 0.0F));

		PartDefinition cube_r369 = Tail1.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(68, 80).addBox(1.3842F, -0.0859F, 0.0772F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4F, 0.3743F, 1.9009F, 1.1345F, 0.0F, 0.0F));

		PartDefinition cube_r370 = Tail1.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(65, 80).addBox(1.3842F, -0.0295F, -0.033F, 0.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4F, 0.3743F, 0.0009F, 0.9599F, 0.0F, 0.0F));

		PartDefinition Tail4 = Tail1.addOrReplaceChild("Tail4", CubeListBuilder.create().texOffs(42, 24).addBox(-0.5158F, -0.3711F, -0.0246F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.0F, -0.3226F, 3.8847F, -0.2053F, -0.2167F, 0.0255F));

		PartDefinition cube_r371 = Tail4.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(23, 47).addBox(1.3842F, 3.5141F, 1.6773F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(81, 40).addBox(1.3842F, 1.9141F, 0.9772F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.4F, 0.6969F, -1.9838F, 1.1345F, 0.0F, 0.0F));

		PartDefinition cube_r372 = Tail4.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(41, 66).addBox(0.0F, -0.5F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.0158F, -0.3211F, 2.4754F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r373 = Tail4.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(81, 43).addBox(0.0F, -0.6F, 0.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.0158F, -0.3711F, -0.0246F, -0.0436F, 0.0F, 0.0F));

		PartDefinition Tail5 = Tail4.addOrReplaceChild("Tail5", CubeListBuilder.create().texOffs(18, 37).addBox(-0.5158F, -0.4453F, -0.057F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.1039F, 2.9754F, -0.0262F, -0.1745F, 0.0046F));

		PartDefinition cube_r374 = Tail5.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(28, 53).addBox(0.0F, -0.45F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0158F, -0.3453F, 1.443F, -0.0873F, 0.0F, 0.0F));

		PartDefinition Tail6 = Tail5.addOrReplaceChild("Tail6", CubeListBuilder.create().texOffs(53, 32).addBox(-0.5158F, -0.0219F, -0.0498F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, -0.4453F, 2.943F, -0.1119F, -0.2168F, 0.0242F));

		PartDefinition Tail7 = Tail6.addOrReplaceChild("Tail7", CubeListBuilder.create().texOffs(53, 36).addBox(-0.5158F, -0.0259F, -0.0932F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, -0.0006F, 2.0011F, -0.04F, -0.1744F, 0.0069F));

		PartDefinition Tail8 = Tail7.addOrReplaceChild("Tail8", CubeListBuilder.create().texOffs(33, 36).addBox(-0.5158F, -0.0213F, -0.0258F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(0.0F, -0.0058F, 1.9053F, -0.1278F, -0.1298F, 0.0166F));

		PartDefinition bone2 = Hips.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offset(1.5F, 5.1529F, 2.7181F));

		PartDefinition cube_r375 = bone2.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(29, 69).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.0F, -5.7612F, -2.2406F, 2.0857F, 0.0F, 0.0F));

		PartDefinition cube_r376 = bone2.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(67, 35).addBox(-0.5F, -1.8F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.206F)), PartPose.offsetAndRotation(0.0F, -5.0878F, -2.2318F, -2.0159F, 0.0F, 0.0F));

		PartDefinition cube_r377 = bone2.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(34, 70).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.0F, -5.9114F, -1.6597F, -2.8885F, 0.0F, 0.0F));

		PartDefinition cube_r378 = bone2.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(5, 71).addBox(-0.5F, -0.5F, -0.475F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.0F, -4.9784F, -0.1436F, 0.9512F, 0.0F, 0.0F));

		PartDefinition cube_r379 = bone2.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(70, 65).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.0F, -5.8436F, 0.1318F, 2.6529F, 0.0F, 0.0F));

		PartDefinition cube_r380 = bone2.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(53, 55).addBox(-0.5F, -0.2F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.0F, -5.9271F, -0.4624F, 1.4312F, 0.0F, 0.0F));

		PartDefinition cube_r381 = bone2.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(20, 71).addBox(-0.7F, -1.8156F, -1.421F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2F, -4.224F, -1.1468F, -3.0631F, 0.0F, 0.2618F));

		PartDefinition cube_r382 = bone2.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(71, 19).addBox(-0.7F, 0.2779F, -1.3663F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F))
				.texOffs(10, 71).addBox(-0.7F, 0.2779F, -0.7663F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2F, -4.224F, -1.1468F, 1.7802F, 0.0F, 0.2618F));

		PartDefinition cube_r383 = bone2.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(57, 49).addBox(-0.7F, 0.2471F, -1.5688F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F))
				.texOffs(57, 18).addBox(-0.7F, -0.3279F, -1.5688F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.2F, -4.224F, -1.1468F, 1.5184F, 0.0F, 0.2618F));

		PartDefinition cube_r384 = bone2.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(43, 0).addBox(-0.7467F, -1.4469F, -1.8197F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.193F)), PartPose.offsetAndRotation(-0.1F, -2.924F, -1.1468F, 1.6144F, 0.0F, 0.4712F));

		PartDefinition cube_r385 = bone2.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(69, 10).addBox(-0.7467F, -1.5351F, -1.1162F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.1F, -2.924F, -1.1468F, 1.3963F, 0.0F, 0.4712F));

		PartDefinition cube_r386 = bone2.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(64, 10).addBox(-0.7467F, 1.3283F, -0.2322F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.195F)), PartPose.offsetAndRotation(-0.1F, -2.924F, -1.1468F, 0.6807F, 0.0F, 0.4712F));

		PartDefinition cube_r387 = bone2.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(33, 60).addBox(-0.7467F, 0.0488F, 0.4929F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.1F, -2.924F, -1.1468F, 0.2443F, 0.0F, 0.4712F));

		PartDefinition cube_r388 = bone2.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(58, 22).addBox(-0.7467F, 0.0655F, -3.0012F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.1F, -2.924F, -1.1468F, 1.7541F, 0.0F, 0.4712F));

		PartDefinition cube_r389 = bone2.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(67, 52).addBox(-0.7467F, -2.9674F, -0.7087F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.1F, -2.924F, -1.1468F, -3.0456F, 0.0F, 0.4712F));

		PartDefinition cube_r390 = bone2.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(16, 47).addBox(-0.7467F, -0.5427F, 0.9476F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-0.1F, -2.924F, -1.1468F, -1.6319F, 0.0F, 0.4712F));

		PartDefinition cube_r391 = bone2.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(60, 78).addBox(-0.7467F, 1.5677F, 1.0773F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.1F, -2.924F, -1.1468F, -1.1606F, 0.0F, 0.4712F));

		PartDefinition cube_r392 = bone2.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(24, 68).addBox(-0.7467F, 1.5494F, -1.5105F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F))
				.texOffs(68, 39).addBox(-0.7467F, 1.2494F, -1.5105F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.1F, -2.924F, -1.1468F, -0.1571F, 0.0F, 0.4712F));

		PartDefinition cube_r393 = bone2.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(41, 69).addBox(-0.7467F, 0.5964F, -1.6099F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-0.1F, -2.924F, -1.1468F, -0.0873F, 0.0F, 0.4712F));

		PartDefinition cube_r394 = bone2.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(71, 42).addBox(-0.7F, -2.1671F, -0.7447F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(71, 45).addBox(-0.7F, -1.7671F, -0.7447F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F))
				.texOffs(71, 16).addBox(-0.7F, -1.7671F, -1.0447F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2F, -4.224F, -1.1468F, 2.3998F, 0.0F, 0.2618F));

		PartDefinition cube_r395 = bone2.addOrReplaceChild("cube_r395", CubeListBuilder.create().texOffs(71, 13).addBox(-0.7F, -0.4276F, -1.2267F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.2F, -4.224F, -1.1468F, 1.0036F, 0.0F, 0.2618F));

		PartDefinition cube_r396 = bone2.addOrReplaceChild("cube_r396", CubeListBuilder.create().texOffs(26, 56).addBox(-0.7F, -0.525F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.2F, -4.224F, -1.1468F, 1.213F, 0.0F, 0.2618F));

		PartDefinition cube_r397 = bone2.addOrReplaceChild("cube_r397", CubeListBuilder.create().texOffs(71, 0).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.0F, -4.6602F, -1.1296F, 0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r398 = bone2.addOrReplaceChild("cube_r398", CubeListBuilder.create().texOffs(0, 71).addBox(-0.5F, 0.3F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(65, 29).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.0F, -5.9585F, -1.0615F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r399 = bone2.addOrReplaceChild("cube_r399", CubeListBuilder.create().texOffs(51, 69).addBox(-0.5F, -1.0012F, -0.226F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.0F, -5.8697F, -1.8582F, -1.4923F, 0.0F, 0.0F));

		PartDefinition bone6 = Hips.addOrReplaceChild("bone6", CubeListBuilder.create(), PartPose.offset(-1.5F, 5.1529F, 2.7181F));

		PartDefinition cube_r400 = bone6.addOrReplaceChild("cube_r400", CubeListBuilder.create().texOffs(29, 69).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.0F, -5.7612F, -2.2406F, 2.0857F, 0.0F, 0.0F));

		PartDefinition cube_r401 = bone6.addOrReplaceChild("cube_r401", CubeListBuilder.create().texOffs(67, 35).mirror().addBox(-0.5F, -1.8F, -0.8F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.206F)).mirror(false), PartPose.offsetAndRotation(0.0F, -5.0878F, -2.2318F, -2.0159F, 0.0F, 0.0F));

		PartDefinition cube_r402 = bone6.addOrReplaceChild("cube_r402", CubeListBuilder.create().texOffs(34, 70).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(0.0F, -5.9114F, -1.6597F, -2.8885F, 0.0F, 0.0F));

		PartDefinition cube_r403 = bone6.addOrReplaceChild("cube_r403", CubeListBuilder.create().texOffs(5, 71).mirror().addBox(-0.5F, -0.5F, -0.475F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.0F, -4.9784F, -0.1436F, 0.9512F, 0.0F, 0.0F));

		PartDefinition cube_r404 = bone6.addOrReplaceChild("cube_r404", CubeListBuilder.create().texOffs(70, 65).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(0.0F, -5.8436F, 0.1318F, 2.6529F, 0.0F, 0.0F));

		PartDefinition cube_r405 = bone6.addOrReplaceChild("cube_r405", CubeListBuilder.create().texOffs(53, 55).mirror().addBox(-0.5F, -0.2F, -1.8F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.0F, -5.9271F, -0.4624F, 1.4312F, 0.0F, 0.0F));

		PartDefinition cube_r406 = bone6.addOrReplaceChild("cube_r406", CubeListBuilder.create().texOffs(20, 71).mirror().addBox(-0.3F, -1.8156F, -1.421F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.2F, -4.224F, -1.1468F, -3.0631F, 0.0F, -0.2618F));

		PartDefinition cube_r407 = bone6.addOrReplaceChild("cube_r407", CubeListBuilder.create().texOffs(71, 19).mirror().addBox(-0.3F, 0.2779F, -1.3663F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false)
				.texOffs(10, 71).mirror().addBox(-0.3F, 0.2779F, -0.7663F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.2F, -4.224F, -1.1468F, 1.7802F, 0.0F, -0.2618F));

		PartDefinition cube_r408 = bone6.addOrReplaceChild("cube_r408", CubeListBuilder.create().texOffs(57, 49).mirror().addBox(-0.3F, 0.2471F, -1.5688F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(57, 18).mirror().addBox(-0.3F, -0.3279F, -1.5688F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.2F, -4.224F, -1.1468F, 1.5184F, 0.0F, -0.2618F));

		PartDefinition cube_r409 = bone6.addOrReplaceChild("cube_r409", CubeListBuilder.create().texOffs(43, 0).mirror().addBox(-0.2533F, -1.4469F, -1.8197F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.193F)).mirror(false), PartPose.offsetAndRotation(0.1F, -2.924F, -1.1468F, 1.6144F, 0.0F, -0.4712F));

		PartDefinition cube_r410 = bone6.addOrReplaceChild("cube_r410", CubeListBuilder.create().texOffs(69, 10).mirror().addBox(-0.2533F, -1.5351F, -1.1162F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.1F, -2.924F, -1.1468F, 1.3963F, 0.0F, -0.4712F));

		PartDefinition cube_r411 = bone6.addOrReplaceChild("cube_r411", CubeListBuilder.create().texOffs(64, 10).mirror().addBox(-0.2533F, 1.3283F, -0.2322F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.195F)).mirror(false), PartPose.offsetAndRotation(0.1F, -2.924F, -1.1468F, 0.6807F, 0.0F, -0.4712F));

		PartDefinition cube_r412 = bone6.addOrReplaceChild("cube_r412", CubeListBuilder.create().texOffs(33, 60).mirror().addBox(-0.2533F, 0.0488F, 0.4929F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.1F, -2.924F, -1.1468F, 0.2443F, 0.0F, -0.4712F));

		PartDefinition cube_r413 = bone6.addOrReplaceChild("cube_r413", CubeListBuilder.create().texOffs(58, 22).mirror().addBox(-0.2533F, 0.0655F, -3.0012F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(0.1F, -2.924F, -1.1468F, 1.7541F, 0.0F, -0.4712F));

		PartDefinition cube_r414 = bone6.addOrReplaceChild("cube_r414", CubeListBuilder.create().texOffs(67, 52).mirror().addBox(-0.2533F, -2.9674F, -0.7087F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.1F, -2.924F, -1.1468F, -3.0456F, 0.0F, -0.4712F));

		PartDefinition cube_r415 = bone6.addOrReplaceChild("cube_r415", CubeListBuilder.create().texOffs(16, 47).mirror().addBox(-0.2533F, -0.5427F, 0.9476F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(0.1F, -2.924F, -1.1468F, -1.6319F, 0.0F, -0.4712F));

		PartDefinition cube_r416 = bone6.addOrReplaceChild("cube_r416", CubeListBuilder.create().texOffs(60, 78).mirror().addBox(-0.2533F, 1.5677F, 1.0773F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.1F, -2.924F, -1.1468F, -1.1606F, 0.0F, -0.4712F));

		PartDefinition cube_r417 = bone6.addOrReplaceChild("cube_r417", CubeListBuilder.create().texOffs(24, 68).mirror().addBox(-0.2533F, 1.5494F, -1.5105F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false)
				.texOffs(68, 39).mirror().addBox(-0.2533F, 1.2494F, -1.5105F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(0.1F, -2.924F, -1.1468F, -0.1571F, 0.0F, -0.4712F));

		PartDefinition cube_r418 = bone6.addOrReplaceChild("cube_r418", CubeListBuilder.create().texOffs(41, 69).mirror().addBox(-0.2533F, 0.5964F, -1.6099F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.1F, -2.924F, -1.1468F, -0.0873F, 0.0F, -0.4712F));

		PartDefinition cube_r419 = bone6.addOrReplaceChild("cube_r419", CubeListBuilder.create().texOffs(71, 42).mirror().addBox(-0.3F, -2.1671F, -0.7447F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(71, 45).mirror().addBox(-0.3F, -1.7671F, -0.7447F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false)
				.texOffs(71, 16).mirror().addBox(-0.3F, -1.7671F, -1.0447F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.2F, -4.224F, -1.1468F, 2.3998F, 0.0F, -0.2618F));

		PartDefinition cube_r420 = bone6.addOrReplaceChild("cube_r420", CubeListBuilder.create().texOffs(71, 13).mirror().addBox(-0.3F, -0.4276F, -1.2267F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.2F, -4.224F, -1.1468F, 1.0036F, 0.0F, -0.2618F));

		PartDefinition cube_r421 = bone6.addOrReplaceChild("cube_r421", CubeListBuilder.create().texOffs(26, 56).mirror().addBox(-0.3F, -0.525F, -1.5F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.2F, -4.224F, -1.1468F, 1.213F, 0.0F, -0.2618F));

		PartDefinition cube_r422 = bone6.addOrReplaceChild("cube_r422", CubeListBuilder.create().texOffs(71, 0).mirror().addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.0F, -4.6602F, -1.1296F, 0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r423 = bone6.addOrReplaceChild("cube_r423", CubeListBuilder.create().texOffs(0, 71).mirror().addBox(-0.5F, 0.3F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(65, 29).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(0.0F, -5.9585F, -1.0615F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r424 = bone6.addOrReplaceChild("cube_r424", CubeListBuilder.create().texOffs(51, 69).mirror().addBox(-0.5F, -1.0012F, -0.226F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(0.0F, -5.8697F, -1.8582F, -1.4923F, 0.0F, 0.0F));

		return LayerDefinition.create(meshdefinition, 85, 85);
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