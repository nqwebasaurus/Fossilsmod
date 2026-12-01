package fossils.fossils.client.blockentity.model.pterodaustro;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class PterodaustroFossilModel extends SkullModelBase {
	private final ModelPart fossil;
	private final ModelPart root;
	private final ModelPart chest1;
	private final ModelPart neck1;
	private final ModelPart neck6;
	private final ModelPart neck5;
	private final ModelPart neck;
	private final ModelPart neck2;
	private final ModelPart neck3;
	private final ModelPart neck4;
	private final ModelPart head;
	private final ModelPart jaw;
	private final ModelPart leftFace;
	private final ModelPart rightFace;
	private final ModelPart leftwing1;
	private final ModelPart leftwing2;
	private final ModelPart leftwing3;
	private final ModelPart lefthand2;
	private final ModelPart leftwing4;
	private final ModelPart leftwing5;
	private final ModelPart leftwing6;
	private final ModelPart leftwing7;
	private final ModelPart rightwing1;
	private final ModelPart rightwing2;
	private final ModelPart rightwing3;
	private final ModelPart righthand2;
	private final ModelPart rightwing4;
	private final ModelPart rightwing5;
	private final ModelPart rightwing6;
	private final ModelPart rightwing7;
	private final ModelPart body;
	private final ModelPart body2;
	private final ModelPart body3;
	private final ModelPart body1;
	private final ModelPart tail1;
	private final ModelPart tail2;
	private final ModelPart leftleg1;
	private final ModelPart leftleg2;
	private final ModelPart leftfoot;
	private final ModelPart leftlegwing2;
	private final ModelPart leftlegwing1;
	private final ModelPart rightleg1;
	private final ModelPart rightleg2;
	private final ModelPart rightfoot;
	private final ModelPart rightlegwing2;
	private final ModelPart rightlegwing1;
	private final ModelPart bone2;
	private final ModelPart bone4;
	private final ModelPart bone;
	private final ModelPart bone3;

	public PterodaustroFossilModel(ModelPart root) {
		this.fossil = root.getChild("fossil");
		this.root = this.fossil.getChild("root");
		this.chest1 = this.root.getChild("chest1");
		this.neck1 = this.chest1.getChild("neck1");
		this.neck6 = this.neck1.getChild("neck6");
		this.neck5 = this.neck6.getChild("neck5");
		this.neck = this.neck5.getChild("neck");
		this.neck2 = this.neck.getChild("neck2");
		this.neck3 = this.neck2.getChild("neck3");
		this.neck4 = this.neck3.getChild("neck4");
		this.head = this.neck4.getChild("head");
		this.jaw = this.head.getChild("jaw");
		this.leftFace = this.head.getChild("leftFace");
		this.rightFace = this.head.getChild("rightFace");
		this.leftwing1 = this.chest1.getChild("leftwing1");
		this.leftwing2 = this.leftwing1.getChild("leftwing2");
		this.leftwing3 = this.leftwing2.getChild("leftwing3");
		this.lefthand2 = this.leftwing3.getChild("lefthand2");
		this.leftwing4 = this.leftwing3.getChild("leftwing4");
		this.leftwing5 = this.leftwing4.getChild("leftwing5");
		this.leftwing6 = this.leftwing5.getChild("leftwing6");
		this.leftwing7 = this.leftwing6.getChild("leftwing7");
		this.rightwing1 = this.chest1.getChild("rightwing1");
		this.rightwing2 = this.rightwing1.getChild("rightwing2");
		this.rightwing3 = this.rightwing2.getChild("rightwing3");
		this.righthand2 = this.rightwing3.getChild("righthand2");
		this.rightwing4 = this.rightwing3.getChild("rightwing4");
		this.rightwing5 = this.rightwing4.getChild("rightwing5");
		this.rightwing6 = this.rightwing5.getChild("rightwing6");
		this.rightwing7 = this.rightwing6.getChild("rightwing7");
		this.body = this.chest1.getChild("body");
		this.body2 = this.body.getChild("body2");
		this.body3 = this.body2.getChild("body3");
		this.body1 = this.body3.getChild("body1");
		this.tail1 = this.body1.getChild("tail1");
		this.tail2 = this.tail1.getChild("tail2");
		this.leftleg1 = this.body1.getChild("leftleg1");
		this.leftleg2 = this.leftleg1.getChild("leftleg2");
		this.leftfoot = this.leftleg2.getChild("leftfoot");
		this.leftlegwing2 = this.leftleg2.getChild("leftlegwing2");
		this.leftlegwing1 = this.leftleg1.getChild("leftlegwing1");
		this.rightleg1 = this.body1.getChild("rightleg1");
		this.rightleg2 = this.rightleg1.getChild("rightleg2");
		this.rightfoot = this.rightleg2.getChild("rightfoot");
		this.rightlegwing2 = this.rightleg2.getChild("rightlegwing2");
		this.rightlegwing1 = this.rightleg1.getChild("rightlegwing1");
		this.bone2 = this.body1.getChild("bone2");
		this.bone4 = this.body1.getChild("bone4");
		this.bone = this.chest1.getChild("bone");
		this.bone3 = this.chest1.getChild("bone3");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition fossil = partdefinition.addOrReplaceChild("fossil", CubeListBuilder.create(), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition root = fossil.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -26.054F, 0.9051F, 0.2618F, 0.0F, 0.0F));

		PartDefinition chest1 = root.addOrReplaceChild("chest1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0357F, 2.9857F, -5.8526F, -0.2775F, 0.0F, 0.0F));

		PartDefinition cube_r1 = chest1.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(105, 105).addBox(-1.0765F, -3.4508F, -0.0576F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.197F)), PartPose.offsetAndRotation(0.5408F, 5.7742F, 1.5625F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r2 = chest1.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(95, 116).addBox(-1.0765F, -2.9446F, -1.9479F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5408F, 5.7742F, 1.5625F, 0.9599F, 0.0F, 0.0F));

		PartDefinition cube_r3 = chest1.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(117, 9).addBox(-1.0765F, 0.3333F, -2.724F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 5.7742F, 1.5625F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r4 = chest1.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(105, 101).addBox(-1.0765F, -2.7885F, -0.1895F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 5.7742F, 1.5625F, -1.5621F, 0.0F, 0.0F));

		PartDefinition cube_r5 = chest1.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(113, 107).addBox(-1.0765F, -3.2866F, 0.1432F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 5.7742F, 1.5625F, -1.4312F, 0.0F, 0.0F));

		PartDefinition cube_r6 = chest1.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(86, 4).addBox(-1.0765F, -1.2142F, -1.2332F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.5408F, 5.7742F, 1.5625F, -1.6057F, 0.0F, 0.0F));

		PartDefinition cube_r7 = chest1.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(84, 107).addBox(-1.0765F, -1.018F, -2.2915F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.5408F, 5.7742F, 1.5625F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r8 = chest1.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(113, 69).mirror().addBox(-3.2026F, -1.8495F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.1137F, 0.37F, -1.5042F));

		PartDefinition cube_r9 = chest1.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(82, 52).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.286F, 0.2633F, -0.9637F));

		PartDefinition cube_r10 = chest1.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(113, 96).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.4588F, 1.4537F, 0.4144F, 0.0642F, -0.4489F));

		PartDefinition cube_r11 = chest1.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(81, 95).mirror().addBox(-0.4709F, -0.9758F, -2.0853F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 5.7742F, 1.5625F, -0.1463F, -0.3024F, 0.0439F));

		PartDefinition cube_r12 = chest1.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(105, 113).mirror().addBox(-0.1268F, -1.3508F, -0.8746F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 5.7742F, 1.5625F, 0.2267F, -0.16F, -1.1649F));

		PartDefinition cube_r13 = chest1.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(0, 113).mirror().addBox(-0.2014F, -0.0214F, -1.6015F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 5.7742F, 1.5625F, -0.7509F, -0.3173F, -1.2639F));

		PartDefinition cube_r14 = chest1.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(67, 92).mirror().addBox(-1.3526F, -0.7652F, -0.2241F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)).mirror(false)
				.texOffs(95, 81).mirror().addBox(-1.3526F, -0.7652F, 1.0759F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)).mirror(false), PartPose.offsetAndRotation(-0.6123F, 5.7742F, 1.5625F, -0.0589F, 0.0375F, 0.5661F));

		PartDefinition cube_r15 = chest1.addOrReplaceChild("cube_r15", CubeListBuilder.create().texOffs(95, 81).addBox(0.3526F, -0.7652F, 1.0759F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F))
				.texOffs(67, 92).addBox(0.3526F, -0.7652F, -0.2241F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 5.7742F, 1.5625F, -0.0589F, -0.0375F, -0.5661F));

		PartDefinition cube_r16 = chest1.addOrReplaceChild("cube_r16", CubeListBuilder.create().texOffs(86, 10).addBox(-1.5765F, -0.9914F, 1.7759F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.006F))
				.texOffs(86, 10).addBox(-1.5765F, -0.9914F, -0.2241F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 5.7742F, 1.5625F, -0.0698F, 0.0F, 0.0F));

		PartDefinition cube_r17 = chest1.addOrReplaceChild("cube_r17", CubeListBuilder.create().texOffs(0, 113).addBox(-0.7986F, -0.0214F, -1.6015F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 5.7742F, 1.5625F, -0.7509F, 0.3173F, 1.2639F));

		PartDefinition cube_r18 = chest1.addOrReplaceChild("cube_r18", CubeListBuilder.create().texOffs(105, 113).addBox(-0.8732F, -1.3508F, -0.8746F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(0.5408F, 5.7742F, 1.5625F, 0.2267F, 0.16F, 1.1649F));

		PartDefinition cube_r19 = chest1.addOrReplaceChild("cube_r19", CubeListBuilder.create().texOffs(81, 95).addBox(-0.5291F, -0.9758F, -2.0853F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(0.5408F, 5.7742F, 1.5625F, -0.1463F, 0.3024F, -0.0439F));

		PartDefinition cube_r20 = chest1.addOrReplaceChild("cube_r20", CubeListBuilder.create().texOffs(54, 76).addBox(-0.0357F, -0.5F, -1.0F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.1684F, 1.8969F, 0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r21 = chest1.addOrReplaceChild("cube_r21", CubeListBuilder.create().texOffs(113, 96).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.4144F, -0.0642F, 0.4489F));

		PartDefinition cube_r22 = chest1.addOrReplaceChild("cube_r22", CubeListBuilder.create().texOffs(82, 52).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.286F, -0.2633F, 0.9637F));

		PartDefinition cube_r23 = chest1.addOrReplaceChild("cube_r23", CubeListBuilder.create().texOffs(113, 69).addBox(2.2026F, -1.8495F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.4588F, 1.4537F, 0.1137F, -0.37F, 1.5042F));

		PartDefinition cube_r24 = chest1.addOrReplaceChild("cube_r24", CubeListBuilder.create().texOffs(74, 95).addBox(-0.5357F, -0.3123F, 0.6852F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.4212F, -0.7096F, 0.1047F, 0.0F, 0.0F));

		PartDefinition neck1 = chest1.addOrReplaceChild("neck1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.4982F, -0.0053F, 0.5411F, 0.0F, 0.0F));

		PartDefinition cube_r25 = neck1.addOrReplaceChild("cube_r25", CubeListBuilder.create().texOffs(44, 72).addBox(-0.0357F, -0.8317F, 0.0483F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4136F, -0.9512F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r26 = neck1.addOrReplaceChild("cube_r26", CubeListBuilder.create().texOffs(110, 116).addBox(-0.5357F, -0.9F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.4445F, -0.5867F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck6 = neck1.addOrReplaceChild("neck6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.321F, -0.68F, 0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r27 = neck6.addOrReplaceChild("cube_r27", CubeListBuilder.create().texOffs(69, 103).addBox(-0.0357F, -0.6317F, -0.9517F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.0136F, -1.0511F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r28 = neck6.addOrReplaceChild("cube_r28", CubeListBuilder.create().texOffs(93, 4).addBox(-0.5357F, -0.9F, -1.3F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, 0.8445F, -0.6867F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck5 = neck6.addOrReplaceChild("neck5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.8867F, -2.0175F, -0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r29 = neck5.addOrReplaceChild("cube_r29", CubeListBuilder.create().texOffs(106, 60).addBox(-0.0357F, -0.8F, -0.1F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.777F, -2.4366F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r30 = neck5.addOrReplaceChild("cube_r30", CubeListBuilder.create().texOffs(75, 18).addBox(-0.5357F, -0.9F, -4.3F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 0.4F, 0.0436F, 0.0F, 0.0F));

		PartDefinition neck = neck5.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.2382F, -3.7391F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r31 = neck.addOrReplaceChild("cube_r31", CubeListBuilder.create().texOffs(62, 7).addBox(-0.5357F, -0.8258F, -5.0016F, 1.0F, 1.0F, 5.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.0F, -0.1044F, -0.0591F, -0.1658F, 0.0F, 0.0F));

		PartDefinition cube_r32 = neck.addOrReplaceChild("cube_r32", CubeListBuilder.create().texOffs(88, 22).addBox(-0.0357F, -0.6F, -2.6F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -1.3475F, -1.2722F, -0.2443F, 0.0F, 0.0F));

		PartDefinition neck2 = neck.addOrReplaceChild("neck2", CubeListBuilder.create().texOffs(50, 54).addBox(-0.5357F, -0.8178F, -5.9187F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.9555F, -4.9356F, -0.3643F, 0.0F, 0.0F));

		PartDefinition cube_r33 = neck2.addOrReplaceChild("cube_r33", CubeListBuilder.create().texOffs(27, 79).addBox(0.0F, 0.1F, -3.1F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -1.3696F, -1.6769F, -0.0087F, 0.0F, 0.0F));

		PartDefinition neck3 = neck2.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.3136F, -5.7028F, -0.1529F, 0.0F, 0.0F));

		PartDefinition cube_r34 = neck3.addOrReplaceChild("cube_r34", CubeListBuilder.create().texOffs(34, 88).addBox(0.0F, -0.5F, -2.3F, 0.0F, 1.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -0.2966F, -1.3168F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r35 = neck3.addOrReplaceChild("cube_r35", CubeListBuilder.create().texOffs(75, 0).addBox(-0.5357F, -0.3F, -3.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.01F)), PartPose.offsetAndRotation(0.0F, -0.198F, -0.4517F, -0.0873F, 0.0F, 0.0F));

		PartDefinition neck4 = neck3.addOrReplaceChild("neck4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.1728F, -3.9859F, -0.4014F, 0.0F, 0.0F));

		PartDefinition cube_r36 = neck4.addOrReplaceChild("cube_r36", CubeListBuilder.create().texOffs(106, 64).addBox(0.0F, -0.4F, -1.0F, 0.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -0.9783F, -2.1334F, -0.0436F, 0.0F, 0.0F));

		PartDefinition cube_r37 = neck4.addOrReplaceChild("cube_r37", CubeListBuilder.create().texOffs(62, 14).addBox(-0.5357F, -0.3F, -10.5F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.013F)), PartPose.offsetAndRotation(0.0F, -0.2033F, 5.5443F, -0.0873F, 0.0F, 0.0F));

		PartDefinition head = neck4.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -1.2345F, -4.4956F, 0.3316F, 0.0F, 0.0F));

		PartDefinition cube_r38 = head.addOrReplaceChild("cube_r38", CubeListBuilder.create().texOffs(100, 72).addBox(-1.0F, -0.575F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.0357F, -0.6065F, -0.678F, -3.0892F, 0.0F, 0.0F));

		PartDefinition cube_r39 = head.addOrReplaceChild("cube_r39", CubeListBuilder.create().texOffs(60, 96).addBox(0.0F, -2.0F, -1.0F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.006F)), PartPose.offsetAndRotation(-1.0357F, -3.1633F, -0.2782F, 2.7663F, 0.0F, 0.0F));

		PartDefinition cube_r40 = head.addOrReplaceChild("cube_r40", CubeListBuilder.create().texOffs(86, 14).addBox(-1.0F, -1.075F, -0.5F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.003F))
				.texOffs(100, 98).addBox(-1.0F, -0.475F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.0357F, -1.0319F, 0.72F, -3.1241F, 0.0F, 0.0F));

		PartDefinition cube_r41 = head.addOrReplaceChild("cube_r41", CubeListBuilder.create().texOffs(88, 100).addBox(-1.0F, -0.475F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -1.1528F, 0.1318F, 2.8972F, 0.0F, 0.0F));

		PartDefinition cube_r42 = head.addOrReplaceChild("cube_r42", CubeListBuilder.create().texOffs(86, 0).addBox(0.0F, 0.0F, -2.0F, 2.0F, 1.0F, 2.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-1.0357F, -3.4889F, -1.2237F, 1.2392F, 0.0F, 0.0F));

		PartDefinition cube_r43 = head.addOrReplaceChild("cube_r43", CubeListBuilder.create().texOffs(85, 114).addBox(1.0F, -0.1F, 0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F))
				.texOffs(112, 71).addBox(1.0F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-1.5357F, -3.515F, -2.2234F, -0.0262F, 0.0F, 0.0F));

		PartDefinition cube_r44 = head.addOrReplaceChild("cube_r44", CubeListBuilder.create().texOffs(86, 18).addBox(-1.0F, -0.7F, -0.05F, 2.0F, 1.0F, 2.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.0357F, -1.9913F, -1.7026F, -0.3142F, 0.0F, 0.0F));

		PartDefinition cube_r45 = head.addOrReplaceChild("cube_r45", CubeListBuilder.create().texOffs(100, 78).addBox(-1.0F, 0.525F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.009F))
				.texOffs(100, 75).addBox(-1.0F, 0.0F, 0.0F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.0357F, -1.4707F, -0.5801F, -2.1468F, 0.0F, 0.0F));

		PartDefinition cube_r46 = head.addOrReplaceChild("cube_r46", CubeListBuilder.create().texOffs(66, 100).addBox(-1.0F, 0.375F, -0.625F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.006F)), PartPose.offsetAndRotation(-0.0357F, -0.3234F, -0.4221F, -2.4347F, 0.0F, 0.0F));

		PartDefinition cube_r47 = head.addOrReplaceChild("cube_r47", CubeListBuilder.create().texOffs(101, 68).addBox(-1.0F, -0.6F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.0357F, -0.1865F, -0.9037F, 2.5831F, 0.0F, 0.0F));

		PartDefinition cube_r48 = head.addOrReplaceChild("cube_r48", CubeListBuilder.create().texOffs(59, 100).addBox(-1.0F, -0.525F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.0357F, -0.3234F, -0.4221F, -2.9147F, 0.0F, 0.0F));

		PartDefinition cube_r49 = head.addOrReplaceChild("cube_r49", CubeListBuilder.create().texOffs(93, 73).addBox(-0.5F, -0.825F, -0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -2.0139F, 1.4473F, -2.4435F, 0.0F, 0.0F));

		PartDefinition cube_r50 = head.addOrReplaceChild("cube_r50", CubeListBuilder.create().texOffs(39, 94).addBox(-0.5F, -1.3F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.14F))
				.texOffs(108, 90).addBox(-0.5F, -1.825F, -0.825F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -2.5116F, 0.9912F, 2.3126F, 0.0F, 0.0F));

		PartDefinition cube_r51 = head.addOrReplaceChild("cube_r51", CubeListBuilder.create().texOffs(55, 117).addBox(-0.5F, -0.15F, -0.85F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -2.9192F, 0.4527F, -0.3491F, 0.0F, 0.0F));

		PartDefinition cube_r52 = head.addOrReplaceChild("cube_r52", CubeListBuilder.create().texOffs(96, 94).addBox(-0.5F, -3.25F, -3.45F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0357F, -2.4518F, 3.9097F, 0.9599F, 0.0F, 0.0F));

		PartDefinition cube_r53 = head.addOrReplaceChild("cube_r53", CubeListBuilder.create().texOffs(55, 114).addBox(-0.5F, 2.1F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(0, 100).addBox(-0.5F, -0.3F, -0.3F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(-0.0357F, -2.4185F, -5.6763F, 1.7715F, 0.0F, 0.0F));

		PartDefinition cube_r54 = head.addOrReplaceChild("cube_r54", CubeListBuilder.create().texOffs(110, 24).addBox(-0.5F, -0.3F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.0357F, -3.4484F, -2.6203F, 1.7279F, 0.0F, 0.0F));

		PartDefinition cube_r55 = head.addOrReplaceChild("cube_r55", CubeListBuilder.create().texOffs(110, 21).addBox(-0.5F, -0.7F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(-0.0357F, -2.9767F, -2.9326F, 0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r56 = head.addOrReplaceChild("cube_r56", CubeListBuilder.create().texOffs(65, 114).addBox(-0.5F, 3.6F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(60, 114).addBox(-0.5F, 3.2F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(88, 74).addBox(-0.5F, -1.2F, -0.3F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(-0.0357F, -1.8833F, -9.7413F, 1.7017F, 0.0F, 0.0F));

		PartDefinition cube_r57 = head.addOrReplaceChild("cube_r57", CubeListBuilder.create().texOffs(22, 64).addBox(-0.5F, -0.3F, -0.3F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.0357F, -1.6914F, -14.1371F, 1.6144F, 0.0F, 0.0F));

		PartDefinition cube_r58 = head.addOrReplaceChild("cube_r58", CubeListBuilder.create().texOffs(34, 99).addBox(-0.5F, -0.3F, -0.3F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(-0.0357F, -1.7089F, -16.137F, 1.5621F, 0.0F, 0.0F));

		PartDefinition cube_r59 = head.addOrReplaceChild("cube_r59", CubeListBuilder.create().texOffs(64, 107).addBox(-0.5F, -0.3F, -0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.0357F, -1.7699F, -17.5357F, 1.5272F, 0.0F, 0.0F));

		PartDefinition cube_r60 = head.addOrReplaceChild("cube_r60", CubeListBuilder.create().texOffs(59, 107).addBox(-0.5F, -0.3F, -0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.0357F, -1.9284F, -18.9267F, 1.4573F, 0.0F, 0.0F));

		PartDefinition cube_r61 = head.addOrReplaceChild("cube_r61", CubeListBuilder.create().texOffs(25, 107).addBox(-0.5F, -0.3F, -0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.0357F, -2.1835F, -20.3032F, 1.3875F, 0.0F, 0.0F));

		PartDefinition cube_r62 = head.addOrReplaceChild("cube_r62", CubeListBuilder.create().texOffs(34, 93).addBox(-0.5F, -0.3F, -0.3F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.0357F, -2.9194F, -23.6226F, 1.3526F, 0.0F, 0.0F));

		PartDefinition cube_r63 = head.addOrReplaceChild("cube_r63", CubeListBuilder.create().texOffs(108, 56).addBox(-0.5F, -0.3F, -0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.0357F, -3.3637F, -24.9503F, 1.2479F, 0.0F, 0.0F));

		PartDefinition cube_r64 = head.addOrReplaceChild("cube_r64", CubeListBuilder.create().texOffs(108, 52).addBox(-0.5F, -0.3F, -0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.296F)), PartPose.offsetAndRotation(-0.0357F, -3.8768F, -26.2529F, 1.1956F, 0.0F, 0.0F));

		PartDefinition cube_r65 = head.addOrReplaceChild("cube_r65", CubeListBuilder.create().texOffs(50, 108).addBox(-0.5F, -0.3F, -0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.0357F, -4.5448F, -27.4832F, 1.0734F, 0.0F, 0.0F));

		PartDefinition cube_r66 = head.addOrReplaceChild("cube_r66", CubeListBuilder.create().texOffs(0, 109).addBox(-0.5F, -0.3F, -0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.296F)), PartPose.offsetAndRotation(-0.0357F, -5.2245F, -28.4722F, 0.9687F, 0.0F, 0.0F));

		PartDefinition cube_r67 = head.addOrReplaceChild("cube_r67", CubeListBuilder.create().texOffs(35, 108).addBox(-0.5F, -0.3F, -0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(-0.0357F, -4.7338F, -27.9729F, 1.021F, 0.0F, 0.0F));

		PartDefinition cube_r68 = head.addOrReplaceChild("cube_r68", CubeListBuilder.create().texOffs(30, 108).addBox(-0.5F, -0.3F, -0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.0357F, -5.7151F, -28.9714F, 0.7941F, 0.0F, 0.0F));

		PartDefinition cube_r69 = head.addOrReplaceChild("cube_r69", CubeListBuilder.create().texOffs(117, 18).addBox(-0.5F, -0.3F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.296F)), PartPose.offsetAndRotation(-0.0357F, -6.0193F, -29.2312F, 2.2777F, 0.0F, 0.0F));

		PartDefinition cube_r70 = head.addOrReplaceChild("cube_r70", CubeListBuilder.create().texOffs(25, 114).addBox(-0.5F, -0.7F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.0357F, -6.3449F, -29.4635F, -2.522F, 0.0F, 0.0F));

		PartDefinition cube_r71 = head.addOrReplaceChild("cube_r71", CubeListBuilder.create().texOffs(114, 6).addBox(-0.5F, -0.7F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.296F)), PartPose.offsetAndRotation(-0.0357F, -6.6823F, -29.6784F, -2.5744F, 0.0F, 0.0F));

		PartDefinition cube_r72 = head.addOrReplaceChild("cube_r72", CubeListBuilder.create().texOffs(94, 64).addBox(-0.5F, -0.95F, -0.35F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F))
				.texOffs(53, 94).addBox(-0.5F, -0.65F, -0.35F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0357F, -1.9185F, -21.2903F, -0.2269F, 0.0F, 0.0F));

		PartDefinition cube_r73 = head.addOrReplaceChild("cube_r73", CubeListBuilder.create().texOffs(94, 86).addBox(-0.5F, -0.95F, -0.35F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F))
				.texOffs(94, 68).addBox(-0.5F, -0.65F, -0.35F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0357F, -1.6261F, -20.0236F, -0.192F, 0.0F, 0.0F));

		PartDefinition cube_r74 = head.addOrReplaceChild("cube_r74", CubeListBuilder.create().texOffs(5, 95).addBox(-0.5F, -0.95F, -0.35F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F))
				.texOffs(95, 0).addBox(-0.5F, -0.65F, -0.35F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0357F, -1.378F, -18.7475F, -0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r75 = head.addOrReplaceChild("cube_r75", CubeListBuilder.create().texOffs(0, 84).addBox(-0.5F, -0.95F, -0.35F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.35F))
				.texOffs(82, 62).addBox(-0.5F, -0.65F, -0.35F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0357F, -1.1747F, -17.4635F, -0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r76 = head.addOrReplaceChild("cube_r76", CubeListBuilder.create().texOffs(18, 85).addBox(-0.5F, -0.95F, -0.35F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.35F))
				.texOffs(9, 84).addBox(-0.5F, -0.65F, -0.35F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0357F, -0.8944F, -15.1806F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r77 = head.addOrReplaceChild("cube_r77", CubeListBuilder.create().texOffs(79, 75).addBox(-0.5F, -0.35F, -0.35F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0357F, -1.8779F, -9.546F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r78 = head.addOrReplaceChild("cube_r78", CubeListBuilder.create().texOffs(95, 16).addBox(-0.5F, -0.75F, -1.0F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.354F)), PartPose.offsetAndRotation(-0.0357F, -0.9428F, -6.6916F, -0.3403F, 0.0F, 0.0F));

		PartDefinition cube_r79 = head.addOrReplaceChild("cube_r79", CubeListBuilder.create().texOffs(88, 81).addBox(-0.5F, -2.25F, -1.05F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.353F))
				.texOffs(95, 12).addBox(-0.5F, -0.95F, -0.35F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.34F))
				.texOffs(95, 8).addBox(-0.5F, -0.65F, -0.35F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0357F, -0.4594F, -7.3172F, 0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r80 = head.addOrReplaceChild("cube_r80", CubeListBuilder.create().texOffs(22, 95).addBox(-0.5F, -0.65F, -1.65F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0357F, -0.7105F, -5.2338F, -0.1222F, 0.0F, 0.0F));

		PartDefinition cube_r81 = head.addOrReplaceChild("cube_r81", CubeListBuilder.create().texOffs(71, 48).addBox(-0.5F, -0.65F, -0.35F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.346F)), PartPose.offsetAndRotation(-0.0357F, -0.7941F, -4.4382F, 0.2007F, 0.0F, 0.0F));

		PartDefinition cube_r82 = head.addOrReplaceChild("cube_r82", CubeListBuilder.create().texOffs(107, 75).addBox(-0.5F, 0.55F, 0.35F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.353F)), PartPose.offsetAndRotation(-0.0357F, -0.7941F, -4.4382F, 1.4573F, 0.0F, 0.0F));

		PartDefinition cube_r83 = head.addOrReplaceChild("cube_r83", CubeListBuilder.create().texOffs(55, 90).addBox(-0.5F, -0.65F, -0.35F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0357F, -0.7941F, -4.4382F, 0.4974F, 0.0F, 0.0F));

		PartDefinition cube_r84 = head.addOrReplaceChild("cube_r84", CubeListBuilder.create().texOffs(95, 20).addBox(-0.5F, -0.75F, 0.15F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.353F))
				.texOffs(62, 0).addBox(-0.5F, -0.65F, -0.35F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.348F)), PartPose.offsetAndRotation(-0.0357F, -0.5274F, -6.019F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r85 = head.addOrReplaceChild("cube_r85", CubeListBuilder.create().texOffs(0, 89).addBox(-0.5F, -1.35F, -0.35F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.354F)), PartPose.offsetAndRotation(-0.0357F, -0.607F, -1.8049F, -0.9861F, 0.0F, 0.0F));

		PartDefinition cube_r86 = head.addOrReplaceChild("cube_r86", CubeListBuilder.create().texOffs(48, 90).addBox(-0.5F, -0.35F, -0.35F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.343F)), PartPose.offsetAndRotation(-0.0357F, -0.9216F, -2.1935F, -0.6807F, 0.0F, 0.0F));

		PartDefinition cube_r87 = head.addOrReplaceChild("cube_r87", CubeListBuilder.create().texOffs(41, 90).addBox(-0.5F, -0.65F, 0.35F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F))
				.texOffs(62, 27).addBox(-0.5F, -0.35F, -0.35F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0357F, -1.1393F, -3.0668F, -0.2443F, 0.0F, 0.0F));

		PartDefinition cube_r88 = head.addOrReplaceChild("cube_r88", CubeListBuilder.create().texOffs(71, 34).addBox(-0.5F, -1.65F, -0.35F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0357F, -0.6939F, -12.8894F, -0.0349F, 0.0F, 0.0F));

		PartDefinition cube_r89 = head.addOrReplaceChild("cube_r89", CubeListBuilder.create().texOffs(82, 57).addBox(-0.5F, -0.65F, -0.35F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0357F, -2.4749F, -23.5219F, -0.2443F, 0.0F, 0.0F));

		PartDefinition cube_r90 = head.addOrReplaceChild("cube_r90", CubeListBuilder.create().texOffs(107, 71).addBox(-0.5F, -0.35F, -0.35F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0357F, -2.9089F, -24.7474F, 1.2305F, 0.0F, 0.0F));

		PartDefinition cube_r91 = head.addOrReplaceChild("cube_r91", CubeListBuilder.create().texOffs(46, 94).addBox(-0.5F, -0.35F, -1.65F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0357F, -3.3959F, -25.9527F, 2.7576F, 0.0F, 0.0F));

		PartDefinition cube_r92 = head.addOrReplaceChild("cube_r92", CubeListBuilder.create().texOffs(108, 40).addBox(-0.5F, -1.65F, -0.65F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0357F, -3.9861F, -27.111F, -2.042F, 0.0F, 0.0F));

		PartDefinition cube_r93 = head.addOrReplaceChild("cube_r93", CubeListBuilder.create().texOffs(98, 32).addBox(-0.5F, -0.65F, -0.35F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0357F, -4.7502F, -28.1627F, -0.6283F, 0.0F, 0.0F));

		PartDefinition cube_r94 = head.addOrReplaceChild("cube_r94", CubeListBuilder.create().texOffs(25, 117).addBox(-0.5F, -0.05F, -0.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F))
				.texOffs(65, 117).addBox(-0.5F, -0.35F, -0.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0357F, -5.167F, -28.5943F, 0.8029F, 0.0F, 0.0F));

		PartDefinition cube_r95 = head.addOrReplaceChild("cube_r95", CubeListBuilder.create().texOffs(60, 117).addBox(-0.5F, -0.35F, -0.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0357F, -5.3754F, -28.8102F, 2.3736F, 0.0F, 0.0F));

		PartDefinition cube_r96 = head.addOrReplaceChild("cube_r96", CubeListBuilder.create().texOffs(117, 15).addBox(-0.5F, -0.65F, -0.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0357F, -5.593F, -29.0166F, -2.3824F, 0.0F, 0.0F));

		PartDefinition cube_r97 = head.addOrReplaceChild("cube_r97", CubeListBuilder.create().texOffs(115, 33).addBox(-0.5F, -0.65F, -0.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0357F, -5.8194F, -29.2135F, -0.8552F, 0.0F, 0.0F));

		PartDefinition cube_r98 = head.addOrReplaceChild("cube_r98", CubeListBuilder.create().texOffs(115, 30).addBox(-0.5F, -0.35F, -0.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0357F, -6.0621F, -29.3898F, 0.6283F, 0.0F, 0.0F));

		PartDefinition cube_r99 = head.addOrReplaceChild("cube_r99", CubeListBuilder.create().texOffs(30, 115).addBox(-0.5F, -0.35F, -0.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0357F, -6.3123F, -29.5554F, 2.1555F, 0.0F, 0.0F));

		PartDefinition cube_r100 = head.addOrReplaceChild("cube_r100", CubeListBuilder.create().texOffs(115, 27).addBox(-0.5F, -0.65F, -0.65F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0357F, -6.5759F, -29.6985F, -2.6442F, 0.0F, 0.0F));

		PartDefinition cube_r101 = head.addOrReplaceChild("cube_r101", CubeListBuilder.create().texOffs(115, 24).addBox(-0.5F, -0.65F, -0.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(-0.0357F, -6.8456F, -29.83F, -1.117F, 0.0F, 0.0F));

		PartDefinition cube_r102 = head.addOrReplaceChild("cube_r102", CubeListBuilder.create().texOffs(114, 0).addBox(-0.5F, -0.7F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.0357F, -7.0448F, -29.8475F, -1.1345F, 0.0F, 0.0F));

		PartDefinition cube_r103 = head.addOrReplaceChild("cube_r103", CubeListBuilder.create().texOffs(91, 35).addBox(-0.5F, 17.4682F, 0.2924F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.296F)), PartPose.offsetAndRotation(-0.0357F, -10.4138F, -11.9046F, -1.4835F, 0.0F, 0.0F));

		PartDefinition jaw = head.addOrReplaceChild("jaw", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0037F, 0.0143F, -1.2303F, -0.0514F, -0.0006F, -0.0013F));

		PartDefinition cube_r104 = jaw.addOrReplaceChild("cube_r104", CubeListBuilder.create().texOffs(107, 98).mirror().addBox(-0.1002F, -0.2115F, -0.8478F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, 1.921F, -0.0246F, -0.0046F));

		PartDefinition cube_r105 = jaw.addOrReplaceChild("cube_r105", CubeListBuilder.create().texOffs(65, 111).mirror().addBox(-0.1002F, 0.4048F, -0.532F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, 1.3974F, -0.0246F, -0.0046F));

		PartDefinition cube_r106 = jaw.addOrReplaceChild("cube_r106", CubeListBuilder.create().texOffs(117, 36).mirror().addBox(-0.1004F, 0.2949F, -1.4387F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, 2.1304F, -0.0247F, -0.0021F));

		PartDefinition cube_r107 = jaw.addOrReplaceChild("cube_r107", CubeListBuilder.create().texOffs(22, 91).mirror().addBox(-0.1004F, -1.2673F, -2.77F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.155F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -3.062F, -0.0247F, -0.0021F));

		PartDefinition cube_r108 = jaw.addOrReplaceChild("cube_r108", CubeListBuilder.create().texOffs(76, 57).mirror().addBox(-0.1004F, -1.3317F, 0.4438F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.273F, -0.0247F, -0.0021F));

		PartDefinition cube_r109 = jaw.addOrReplaceChild("cube_r109", CubeListBuilder.create().texOffs(15, 56).mirror().addBox(-0.6473F, -0.5823F, 3.9283F, 0.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.0003F, 6.0763F, -12.125F, 0.2786F, 0.035F, -0.0065F));

		PartDefinition cube_r110 = jaw.addOrReplaceChild("cube_r110", CubeListBuilder.create().texOffs(0, 78).mirror().addBox(-0.0248F, -1.0007F, 0.003F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.0003F, 6.0763F, -12.125F, 0.1756F, -0.116F, -0.0498F));

		PartDefinition cube_r111 = jaw.addOrReplaceChild("cube_r111", CubeListBuilder.create().texOffs(89, 52).mirror().addBox(-0.1002F, -0.1681F, -1.9088F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, 0.612F, -0.0246F, -0.0046F));

		PartDefinition cube_r112 = jaw.addOrReplaceChild("cube_r112", CubeListBuilder.create().texOffs(12, 89).mirror().addBox(-0.1004F, -0.0408F, 0.4345F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.1203F, -0.0247F, -0.0021F));

		PartDefinition cube_r113 = jaw.addOrReplaceChild("cube_r113", CubeListBuilder.create().texOffs(17, 90).mirror().addBox(-0.1004F, 3.6361F, 0.5008F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.149F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.1377F, -0.0247F, -0.0021F));

		PartDefinition cube_r114 = jaw.addOrReplaceChild("cube_r114", CubeListBuilder.create().texOffs(89, 86).mirror().addBox(-0.1004F, 7.1895F, 1.1478F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.225F, -0.0247F, -0.0021F));

		PartDefinition cube_r115 = jaw.addOrReplaceChild("cube_r115", CubeListBuilder.create().texOffs(103, 94).mirror().addBox(-0.1004F, 10.8528F, 1.3401F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.2425F, -0.0247F, -0.0021F));

		PartDefinition cube_r116 = jaw.addOrReplaceChild("cube_r116", CubeListBuilder.create().texOffs(59, 103).mirror().addBox(-0.1004F, 12.4205F, 2.0017F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.2948F, -0.0247F, -0.0021F));

		PartDefinition cube_r117 = jaw.addOrReplaceChild("cube_r117", CubeListBuilder.create().texOffs(64, 103).mirror().addBox(-0.1004F, 14.0685F, 2.2503F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.3123F, -0.0247F, -0.0021F));

		PartDefinition cube_r118 = jaw.addOrReplaceChild("cube_r118", CubeListBuilder.create().texOffs(88, 103).mirror().addBox(-0.1004F, 15.5842F, 3.079F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.3646F, -0.0247F, -0.0021F));

		PartDefinition cube_r119 = jaw.addOrReplaceChild("cube_r119", CubeListBuilder.create().texOffs(17, 96).mirror().addBox(-0.1004F, 16.9673F, 4.2853F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.4344F, -0.0247F, -0.0021F));

		PartDefinition cube_r120 = jaw.addOrReplaceChild("cube_r120", CubeListBuilder.create().texOffs(39, 98).mirror().addBox(-0.1004F, 19.0215F, 6.3283F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.5392F, -0.0247F, -0.0021F));

		PartDefinition cube_r121 = jaw.addOrReplaceChild("cube_r121", CubeListBuilder.create().texOffs(103, 90).mirror().addBox(-0.2503F, 21.0195F, 7.4963F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.6003F, -0.0247F, -0.0021F));

		PartDefinition cube_r122 = jaw.addOrReplaceChild("cube_r122", CubeListBuilder.create().texOffs(5, 104).mirror().addBox(-0.2503F, 21.678F, 9.2616F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.6788F, -0.0247F, -0.0021F));

		PartDefinition cube_r123 = jaw.addOrReplaceChild("cube_r123", CubeListBuilder.create().texOffs(20, 104).mirror().addBox(-0.2503F, 21.3337F, 10.2964F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.7137F, -0.0247F, -0.0021F));

		PartDefinition cube_r124 = jaw.addOrReplaceChild("cube_r124", CubeListBuilder.create().texOffs(93, 103).mirror().addBox(-0.2503F, 20.9246F, 8.0786F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.6133F, -0.0247F, -0.0021F));

		PartDefinition cube_r125 = jaw.addOrReplaceChild("cube_r125", CubeListBuilder.create().texOffs(32, 104).mirror().addBox(-0.2503F, 21.2213F, 13.0211F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.296F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.8359F, -0.0247F, -0.0021F));

		PartDefinition cube_r126 = jaw.addOrReplaceChild("cube_r126", CubeListBuilder.create().texOffs(105, 22).mirror().addBox(-0.2503F, 21.8795F, 11.6536F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.7835F, -0.0247F, -0.0021F));

		PartDefinition cube_r127 = jaw.addOrReplaceChild("cube_r127", CubeListBuilder.create().texOffs(105, 30).mirror().addBox(-0.2503F, 20.6336F, 15.895F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.9668F, -0.0247F, -0.0021F));

		PartDefinition cube_r128 = jaw.addOrReplaceChild("cube_r128", CubeListBuilder.create().texOffs(105, 26).mirror().addBox(-0.2503F, 22.2046F, 13.4721F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.8621F, -0.0247F, -0.0021F));

		PartDefinition cube_r129 = jaw.addOrReplaceChild("cube_r129", CubeListBuilder.create().texOffs(0, 105).mirror().addBox(-0.2503F, 16.9763F, 21.1089F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -2.2286F, -0.0247F, -0.0021F));

		PartDefinition cube_r130 = jaw.addOrReplaceChild("cube_r130", CubeListBuilder.create().texOffs(108, 68).mirror().addBox(-0.2503F, 13.871F, 24.2711F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false)
				.texOffs(109, 0).mirror().addBox(-0.2503F, 14.271F, 24.2711F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(109, 81).mirror().addBox(-0.2503F, 14.671F, 24.2711F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -2.4206F, -0.0247F, -0.0021F));

		PartDefinition cube_r131 = jaw.addOrReplaceChild("cube_r131", CubeListBuilder.create().texOffs(7, 89).mirror().addBox(-0.1004F, 1.4683F, 0.0783F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.0854F, -0.0247F, -0.0021F));

		PartDefinition cube_r132 = jaw.addOrReplaceChild("cube_r132", CubeListBuilder.create().texOffs(89, 67).mirror().addBox(-0.1004F, 5.0903F, 0.4468F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.1552F, -0.0247F, -0.0021F));

		PartDefinition cube_r133 = jaw.addOrReplaceChild("cube_r133", CubeListBuilder.create().texOffs(29, 97).mirror().addBox(-0.1004F, 8.4282F, 0.7618F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.143F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.1901F, -0.0247F, -0.0021F));

		PartDefinition cube_r134 = jaw.addOrReplaceChild("cube_r134", CubeListBuilder.create().texOffs(65, 54).mirror().addBox(-0.7497F, 12.4205F, -1.7829F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.2998F, 0.0584F, -0.2962F));

		PartDefinition cube_r135 = jaw.addOrReplaceChild("cube_r135", CubeListBuilder.create().texOffs(11, 64).mirror().addBox(-0.3089F, 10.7338F, -1.7829F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.145F)).mirror(false)
				.texOffs(0, 64).mirror().addBox(-0.3089F, 9.0338F, -1.7829F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.145F)).mirror(false)
				.texOffs(58, 68).mirror().addBox(-0.3089F, 7.3338F, -1.7829F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.145F)).mirror(false)
				.texOffs(69, 68).mirror().addBox(-0.3089F, 5.6338F, -1.7829F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.145F)).mirror(false)
				.texOffs(9, 78).mirror().addBox(-0.3089F, 3.9338F, -0.7829F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.2991F, 0.092F, -0.2868F));

		PartDefinition cube_r136 = jaw.addOrReplaceChild("cube_r136", CubeListBuilder.create().texOffs(27, 85).mirror().addBox(-0.095F, 1.2352F, -0.7829F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.2974F, 0.1424F, -0.2726F));

		PartDefinition cube_r137 = jaw.addOrReplaceChild("cube_r137", CubeListBuilder.create().texOffs(0, 71).mirror().addBox(-0.9995F, 14.1079F, -1.7829F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.145F)).mirror(false)
				.texOffs(11, 71).mirror().addBox(-0.9995F, 15.8079F, -1.7829F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.3F, 0.0415F, -0.3008F));

		PartDefinition cube_r138 = jaw.addOrReplaceChild("cube_r138", CubeListBuilder.create().texOffs(71, 27).mirror().addBox(-1.3034F, 17.3033F, -0.5597F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.37F, 0.0244F, -0.3043F));

		PartDefinition cube_r139 = jaw.addOrReplaceChild("cube_r139", CubeListBuilder.create().texOffs(71, 41).mirror().addBox(-1.9633F, 18.6753F, 0.7718F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.4398F, -0.0102F, -0.3089F));

		PartDefinition cube_r140 = jaw.addOrReplaceChild("cube_r140", CubeListBuilder.create().texOffs(71, 61).mirror().addBox(-1.9633F, 20.003F, 2.1638F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.5096F, -0.0102F, -0.3089F));

		PartDefinition cube_r141 = jaw.addOrReplaceChild("cube_r141", CubeListBuilder.create().texOffs(22, 72).mirror().addBox(-2.6949F, 20.9186F, 4.4015F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.145F)).mirror(false)
				.texOffs(33, 72).mirror().addBox(-2.6949F, 22.6186F, 4.4015F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.6144F, -0.045F, -0.3074F));

		PartDefinition cube_r142 = jaw.addOrReplaceChild("cube_r142", CubeListBuilder.create().texOffs(80, 68).mirror().addBox(-4.399F, 24.0814F, 4.4015F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.145F)).mirror(false)
				.texOffs(103, 109).mirror().addBox(-4.399F, 24.0814F, 7.1015F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.6146F, -0.1148F, -0.3043F));

		PartDefinition cube_r143 = jaw.addOrReplaceChild("cube_r143", CubeListBuilder.create().texOffs(54, 81).mirror().addBox(-7.7224F, 24.7651F, 4.852F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.145F)).mirror(false)
				.texOffs(82, 27).mirror().addBox(-7.7224F, 26.4651F, 4.152F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.6336F, -0.2454F, -0.2961F));

		PartDefinition cube_r144 = jaw.addOrReplaceChild("cube_r144", CubeListBuilder.create().texOffs(108, 109).mirror().addBox(-7.7224F, 19.1819F, 17.3226F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.14F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -2.0699F, -0.2454F, -0.2961F));

		PartDefinition cube_r145 = jaw.addOrReplaceChild("cube_r145", CubeListBuilder.create().texOffs(82, 32).mirror().addBox(-6.9226F, 25.879F, -12.339F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.145F)).mirror(false), PartPose.offsetAndRotation(-0.9769F, -0.0491F, -1.4921F, -1.049F, -0.2026F, -0.374F));

		PartDefinition cube_r146 = jaw.addOrReplaceChild("cube_r146", CubeListBuilder.create().texOffs(9, 78).mirror().addBox(-0.5F, -1.9F, -0.2F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.3154F, 0.0931F, -7.5287F, -1.6918F, 0.092F, -0.2868F));

		PartDefinition cube_r147 = jaw.addOrReplaceChild("cube_r147", CubeListBuilder.create().texOffs(9, 78).mirror().addBox(-0.2F, -1.8F, -0.2F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.15F)).mirror(false), PartPose.offsetAndRotation(-1.3831F, 0.3396F, -5.7219F, -1.6925F, 0.144F, -0.2932F));

		PartDefinition cube_r148 = jaw.addOrReplaceChild("cube_r148", CubeListBuilder.create().texOffs(0, 78).addBox(0.0248F, -1.0007F, 0.003F, 0.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0638F, 6.0763F, -12.125F, 0.1756F, 0.116F, 0.0498F));

		PartDefinition cube_r149 = jaw.addOrReplaceChild("cube_r149", CubeListBuilder.create().texOffs(15, 56).addBox(0.6473F, -0.5823F, 3.9283F, 0.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0638F, 6.0763F, -12.125F, 0.2786F, -0.035F, 0.0065F));

		PartDefinition cube_r150 = jaw.addOrReplaceChild("cube_r150", CubeListBuilder.create().texOffs(105, 22).addBox(-0.7497F, 21.8795F, 11.6536F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.7835F, 0.0247F, 0.0021F));

		PartDefinition cube_r151 = jaw.addOrReplaceChild("cube_r151", CubeListBuilder.create().texOffs(105, 26).addBox(-0.7497F, 22.2046F, 13.4721F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.8621F, 0.0247F, 0.0021F));

		PartDefinition cube_r152 = jaw.addOrReplaceChild("cube_r152", CubeListBuilder.create().texOffs(109, 81).addBox(-0.7497F, 14.671F, 24.2711F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(109, 0).addBox(-0.7497F, 14.271F, 24.2711F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(108, 68).addBox(-0.7497F, 13.871F, 24.2711F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -2.4206F, 0.0247F, 0.0021F));

		PartDefinition cube_r153 = jaw.addOrReplaceChild("cube_r153", CubeListBuilder.create().texOffs(0, 105).addBox(-0.7497F, 16.9763F, 21.1089F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -2.2286F, 0.0247F, 0.0021F));

		PartDefinition cube_r154 = jaw.addOrReplaceChild("cube_r154", CubeListBuilder.create().texOffs(105, 30).addBox(-0.7497F, 20.6336F, 15.895F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.9668F, 0.0247F, 0.0021F));

		PartDefinition cube_r155 = jaw.addOrReplaceChild("cube_r155", CubeListBuilder.create().texOffs(32, 104).addBox(-0.7497F, 21.2213F, 13.0211F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.296F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.8359F, 0.0247F, 0.0021F));

		PartDefinition cube_r156 = jaw.addOrReplaceChild("cube_r156", CubeListBuilder.create().texOffs(20, 104).addBox(-0.7497F, 21.3337F, 10.2964F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.7137F, 0.0247F, 0.0021F));

		PartDefinition cube_r157 = jaw.addOrReplaceChild("cube_r157", CubeListBuilder.create().texOffs(5, 104).addBox(-0.7497F, 21.678F, 9.2616F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.6788F, 0.0247F, 0.0021F));

		PartDefinition cube_r158 = jaw.addOrReplaceChild("cube_r158", CubeListBuilder.create().texOffs(93, 103).addBox(-0.7497F, 20.9246F, 8.0786F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.6133F, 0.0247F, 0.0021F));

		PartDefinition cube_r159 = jaw.addOrReplaceChild("cube_r159", CubeListBuilder.create().texOffs(103, 90).addBox(-0.7497F, 21.0195F, 7.4963F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.6003F, 0.0247F, 0.0021F));

		PartDefinition cube_r160 = jaw.addOrReplaceChild("cube_r160", CubeListBuilder.create().texOffs(39, 98).addBox(-0.8996F, 19.0215F, 6.3283F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.5392F, 0.0247F, 0.0021F));

		PartDefinition cube_r161 = jaw.addOrReplaceChild("cube_r161", CubeListBuilder.create().texOffs(17, 96).addBox(-0.8996F, 16.9673F, 4.2853F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.4344F, 0.0247F, 0.0021F));

		PartDefinition cube_r162 = jaw.addOrReplaceChild("cube_r162", CubeListBuilder.create().texOffs(88, 103).addBox(-0.8996F, 15.5842F, 3.079F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.3646F, 0.0247F, 0.0021F));

		PartDefinition cube_r163 = jaw.addOrReplaceChild("cube_r163", CubeListBuilder.create().texOffs(64, 103).addBox(-0.8996F, 14.0685F, 2.2503F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.3123F, 0.0247F, 0.0021F));

		PartDefinition cube_r164 = jaw.addOrReplaceChild("cube_r164", CubeListBuilder.create().texOffs(27, 85).addBox(-0.905F, 1.2352F, -0.7829F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.2974F, -0.1424F, 0.2726F));

		PartDefinition cube_r165 = jaw.addOrReplaceChild("cube_r165", CubeListBuilder.create().texOffs(9, 78).addBox(-0.8F, -1.8F, -0.2F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.319F, 0.3396F, -5.7219F, -1.6925F, -0.144F, 0.2932F));

		PartDefinition cube_r166 = jaw.addOrReplaceChild("cube_r166", CubeListBuilder.create().texOffs(9, 78).addBox(-0.5F, -1.9F, -0.2F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(1.2513F, 0.0931F, -7.5287F, -1.6918F, -0.092F, 0.2868F));

		PartDefinition cube_r167 = jaw.addOrReplaceChild("cube_r167", CubeListBuilder.create().texOffs(9, 78).addBox(-0.6911F, 3.9338F, -0.7829F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.145F))
				.texOffs(69, 68).addBox(-0.6911F, 5.6338F, -1.7829F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.145F))
				.texOffs(58, 68).addBox(-0.6911F, 7.3338F, -1.7829F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.145F))
				.texOffs(0, 64).addBox(-0.6911F, 9.0338F, -1.7829F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.145F))
				.texOffs(11, 64).addBox(-0.6911F, 10.7338F, -1.7829F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.2991F, -0.092F, 0.2868F));

		PartDefinition cube_r168 = jaw.addOrReplaceChild("cube_r168", CubeListBuilder.create().texOffs(108, 109).addBox(6.7224F, 19.1819F, 17.3226F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -2.0699F, 0.2454F, 0.2961F));

		PartDefinition cube_r169 = jaw.addOrReplaceChild("cube_r169", CubeListBuilder.create().texOffs(82, 32).addBox(5.9226F, 25.879F, -12.339F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.049F, 0.2026F, 0.374F));

		PartDefinition cube_r170 = jaw.addOrReplaceChild("cube_r170", CubeListBuilder.create().texOffs(82, 27).addBox(6.7224F, 26.4651F, 4.152F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.145F))
				.texOffs(54, 81).addBox(6.7224F, 24.7651F, 4.852F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.6336F, 0.2454F, 0.2961F));

		PartDefinition cube_r171 = jaw.addOrReplaceChild("cube_r171", CubeListBuilder.create().texOffs(103, 109).addBox(3.399F, 24.0814F, 7.1015F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.145F))
				.texOffs(80, 68).addBox(3.399F, 24.0814F, 4.4015F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.6146F, 0.1148F, 0.3043F));

		PartDefinition cube_r172 = jaw.addOrReplaceChild("cube_r172", CubeListBuilder.create().texOffs(33, 72).addBox(1.6949F, 22.6186F, 4.4015F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.145F))
				.texOffs(22, 72).addBox(1.6949F, 20.9186F, 4.4015F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.6144F, 0.045F, 0.3074F));

		PartDefinition cube_r173 = jaw.addOrReplaceChild("cube_r173", CubeListBuilder.create().texOffs(71, 61).addBox(0.9633F, 20.003F, 2.1638F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.5096F, 0.0102F, 0.3089F));

		PartDefinition cube_r174 = jaw.addOrReplaceChild("cube_r174", CubeListBuilder.create().texOffs(71, 41).addBox(0.9633F, 18.6753F, 0.7718F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.4398F, 0.0102F, 0.3089F));

		PartDefinition cube_r175 = jaw.addOrReplaceChild("cube_r175", CubeListBuilder.create().texOffs(71, 27).addBox(0.3034F, 17.3033F, -0.5597F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.37F, -0.0244F, 0.3043F));

		PartDefinition cube_r176 = jaw.addOrReplaceChild("cube_r176", CubeListBuilder.create().texOffs(11, 71).addBox(-0.0005F, 15.8079F, -1.7829F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.145F))
				.texOffs(0, 71).addBox(-0.0005F, 14.1079F, -1.7829F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.3F, -0.0415F, 0.3008F));

		PartDefinition cube_r177 = jaw.addOrReplaceChild("cube_r177", CubeListBuilder.create().texOffs(65, 54).addBox(-0.2503F, 12.4205F, -1.7829F, 1.0F, 2.0F, 4.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.2998F, -0.0584F, 0.2962F));

		PartDefinition cube_r178 = jaw.addOrReplaceChild("cube_r178", CubeListBuilder.create().texOffs(59, 103).addBox(-0.8996F, 12.4205F, 2.0017F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.2948F, 0.0247F, 0.0021F));

		PartDefinition cube_r179 = jaw.addOrReplaceChild("cube_r179", CubeListBuilder.create().texOffs(103, 94).addBox(-0.8996F, 10.8528F, 1.3401F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.2425F, 0.0247F, 0.0021F));

		PartDefinition cube_r180 = jaw.addOrReplaceChild("cube_r180", CubeListBuilder.create().texOffs(29, 97).addBox(-0.8996F, 8.4282F, 0.7618F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.1901F, 0.0247F, 0.0021F));

		PartDefinition cube_r181 = jaw.addOrReplaceChild("cube_r181", CubeListBuilder.create().texOffs(89, 86).addBox(-0.8996F, 7.1895F, 1.1478F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.225F, 0.0247F, 0.0021F));

		PartDefinition cube_r182 = jaw.addOrReplaceChild("cube_r182", CubeListBuilder.create().texOffs(17, 90).addBox(-0.8996F, 3.6361F, 0.5008F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.149F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.1377F, 0.0247F, 0.0021F));

		PartDefinition cube_r183 = jaw.addOrReplaceChild("cube_r183", CubeListBuilder.create().texOffs(89, 67).addBox(-0.8996F, 5.0903F, 0.4468F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.1552F, 0.0247F, 0.0021F));

		PartDefinition cube_r184 = jaw.addOrReplaceChild("cube_r184", CubeListBuilder.create().texOffs(7, 89).addBox(-0.8996F, 1.4683F, 0.0783F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.0854F, 0.0247F, 0.0021F));

		PartDefinition cube_r185 = jaw.addOrReplaceChild("cube_r185", CubeListBuilder.create().texOffs(12, 89).addBox(-0.8996F, -0.0408F, 0.4345F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.14F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.1203F, 0.0247F, 0.0021F));

		PartDefinition cube_r186 = jaw.addOrReplaceChild("cube_r186", CubeListBuilder.create().texOffs(76, 57).addBox(-0.8996F, -1.3317F, 0.4438F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.145F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -1.273F, 0.0247F, 0.0021F));

		PartDefinition cube_r187 = jaw.addOrReplaceChild("cube_r187", CubeListBuilder.create().texOffs(22, 91).addBox(-0.8996F, -1.2673F, -2.77F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.155F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, -3.062F, 0.0247F, 0.0021F));

		PartDefinition cube_r188 = jaw.addOrReplaceChild("cube_r188", CubeListBuilder.create().texOffs(117, 36).addBox(-0.8996F, 0.2949F, -1.4387F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, 2.1304F, 0.0247F, 0.0021F));

		PartDefinition cube_r189 = jaw.addOrReplaceChild("cube_r189", CubeListBuilder.create().texOffs(65, 111).addBox(-0.8998F, 0.4048F, -0.532F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.148F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, 1.3974F, 0.0246F, 0.0046F));

		PartDefinition cube_r190 = jaw.addOrReplaceChild("cube_r190", CubeListBuilder.create().texOffs(89, 52).addBox(-0.8998F, -0.1681F, -1.9088F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.143F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, 0.612F, 0.0246F, 0.0046F));

		PartDefinition cube_r191 = jaw.addOrReplaceChild("cube_r191", CubeListBuilder.create().texOffs(107, 98).addBox(-0.8998F, -0.2115F, -0.8478F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.146F)), PartPose.offsetAndRotation(0.9128F, -0.0491F, -1.4921F, 1.921F, 0.0246F, 0.0046F));

		PartDefinition leftFace = head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.3693F, -10.315F, -36.4902F, 0.0F, 0.0175F, 0.0F));

		PartDefinition cube_r192 = leftFace.addOrReplaceChild("cube_r192", CubeListBuilder.create().texOffs(93, 77).addBox(-0.4891F, -0.3854F, 1.9988F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.5185F, 8.867F, 34.3822F, 3.1247F, 0.0559F, -0.4382F));

		PartDefinition cube_r193 = leftFace.addOrReplaceChild("cube_r193", CubeListBuilder.create().texOffs(18, 79).addBox(-0.6891F, -0.6965F, -2.6848F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.7574F, 8.5983F, 34.4628F, 2.4227F, -0.1455F, -0.1612F));

		PartDefinition cube_r194 = leftFace.addOrReplaceChild("cube_r194", CubeListBuilder.create().texOffs(82, 47).addBox(-0.4891F, -0.5465F, -2.6848F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.3181F, 8.7411F, 32.0944F, 3.0546F, 0.1081F, -0.4427F));

		PartDefinition cube_r195 = leftFace.addOrReplaceChild("cube_r195", CubeListBuilder.create().texOffs(80, 114).addBox(-0.5F, -0.8F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.2621F, 8.805F, 30.5074F, 1.2834F, 0.0559F, -0.4382F));

		PartDefinition cube_r196 = leftFace.addOrReplaceChild("cube_r196", CubeListBuilder.create().texOffs(40, 108).addBox(-0.4891F, -5.3628F, -0.0962F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.5185F, 8.867F, 34.3822F, 1.6325F, 0.0559F, -0.4382F));

		PartDefinition cube_r197 = leftFace.addOrReplaceChild("cube_r197", CubeListBuilder.create().texOffs(108, 44).addBox(-0.35F, -1.65F, -0.35F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(0.1899F, 5.0071F, 7.5712F, 0.6288F, -0.3018F, -0.2949F));

		PartDefinition cube_r198 = leftFace.addOrReplaceChild("cube_r198", CubeListBuilder.create().texOffs(108, 48).addBox(-0.35F, -1.65F, -0.35F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(0.1905F, 5.8414F, 8.5682F, 0.9205F, -0.2707F, -0.3388F));

		PartDefinition cube_r199 = leftFace.addOrReplaceChild("cube_r199", CubeListBuilder.create().texOffs(5, 108).addBox(-0.35F, -1.65F, -0.35F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(0.1769F, 6.5187F, 9.6777F, 1.0682F, -0.2289F, -0.3714F));

		PartDefinition cube_r200 = leftFace.addOrReplaceChild("cube_r200", CubeListBuilder.create().texOffs(74, 107).addBox(-0.65F, -1.65F, -0.35F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(0.4588F, 6.985F, 10.8955F, 1.1432F, -0.183F, -0.397F));

		PartDefinition cube_r201 = leftFace.addOrReplaceChild("cube_r201", CubeListBuilder.create().texOffs(44, 98).addBox(-0.65F, -2.65F, -0.35F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(0.56F, 7.647F, 13.0959F, 1.2868F, -0.0825F, -0.4268F));

		PartDefinition cube_r202 = leftFace.addOrReplaceChild("cube_r202", CubeListBuilder.create().texOffs(98, 40).addBox(-0.4F, -2.65F, -0.35F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(0.294F, 8.3022F, 15.2987F, 1.3558F, -0.1163F, -0.4181F));

		PartDefinition cube_r203 = leftFace.addOrReplaceChild("cube_r203", CubeListBuilder.create().texOffs(98, 45).addBox(-0.4F, -2.65F, -0.35F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(0.2773F, 8.7168F, 17.561F, 1.4089F, -0.0822F, -0.4256F));

		PartDefinition cube_r204 = leftFace.addOrReplaceChild("cube_r204", CubeListBuilder.create().texOffs(49, 98).addBox(-0.4F, -2.65F, -0.35F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(0.2466F, 9.0068F, 19.8424F, 1.4614F, -0.065F, -0.4284F));

		PartDefinition cube_r205 = leftFace.addOrReplaceChild("cube_r205", CubeListBuilder.create().texOffs(54, 98).addBox(-0.4F, -2.65F, -0.35F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(0.2676F, 9.2181F, 22.1326F, 1.4835F, -0.0304F, -0.4333F));

		PartDefinition cube_r206 = leftFace.addOrReplaceChild("cube_r206", CubeListBuilder.create().texOffs(98, 55).addBox(-0.5F, -2.65F, -0.35F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(0.3843F, 9.208F, 24.4318F, 1.5533F, 0.0044F, -0.4363F));

		PartDefinition cube_r207 = leftFace.addOrReplaceChild("cube_r207", CubeListBuilder.create().texOffs(103, 40).addBox(-0.5F, -2.65F, -0.35F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(0.4103F, 9.2401F, 26.7314F, 1.5533F, 0.0044F, -0.4363F));

		PartDefinition cube_r208 = leftFace.addOrReplaceChild("cube_r208", CubeListBuilder.create().texOffs(68, 86).addBox(-0.5F, -2.65F, -0.35F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(0.4194F, 9.2359F, 29.0314F, 1.5708F, 0.0044F, -0.4363F));

		PartDefinition cube_r209 = leftFace.addOrReplaceChild("cube_r209", CubeListBuilder.create().texOffs(82, 86).addBox(-0.5F, -1.0F, -1.025F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.35F)), PartPose.offsetAndRotation(0.089F, 8.522F, 29.5406F, 1.7628F, 0.0044F, -0.4363F));

		PartDefinition cube_r210 = leftFace.addOrReplaceChild("cube_r210", CubeListBuilder.create().texOffs(75, 86).addBox(-0.7F, 3.9949F, -0.5659F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.296F)), PartPose.offsetAndRotation(0.6118F, 9.2209F, 24.6072F, 1.6755F, 0.0044F, -0.4363F));

		PartDefinition cube_r211 = leftFace.addOrReplaceChild("cube_r211", CubeListBuilder.create().texOffs(102, 17).addBox(-0.7F, 1.6201F, 0.3855F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.303F))
				.texOffs(102, 12).addBox(-0.7F, 1.6201F, 0.0855F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.298F))
				.texOffs(102, 7).addBox(-0.7F, 1.6201F, -0.1145F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.6118F, 9.2209F, 24.6072F, 1.5708F, 0.0044F, -0.4363F));

		PartDefinition cube_r212 = leftFace.addOrReplaceChild("cube_r212", CubeListBuilder.create().texOffs(100, 101).addBox(-0.7F, -0.78F, 0.1191F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.298F))
				.texOffs(101, 85).addBox(-0.7F, -0.78F, -0.0809F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.6118F, 9.2209F, 24.6072F, 1.5533F, 0.0044F, -0.4363F));

		PartDefinition cube_r213 = leftFace.addOrReplaceChild("cube_r213", CubeListBuilder.create().texOffs(62, 90).addBox(-0.7022F, -3.281F, 0.0285F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.296F)), PartPose.offsetAndRotation(0.6118F, 9.2209F, 24.1072F, 1.5063F, -0.0109F, -0.4361F));

		PartDefinition cube_r214 = leftFace.addOrReplaceChild("cube_r214", CubeListBuilder.create().texOffs(103, 50).addBox(-0.7022F, -2.681F, -0.0715F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.6118F, 9.2209F, 24.1072F, 1.5412F, -0.0109F, -0.4361F));

		PartDefinition cube_r215 = leftFace.addOrReplaceChild("cube_r215", CubeListBuilder.create().texOffs(101, 63).addBox(-0.5F, -0.3F, -0.3F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.293F)), PartPose.offsetAndRotation(0.2386F, 8.7759F, 19.3591F, 1.4583F, -0.0109F, -0.4361F));

		PartDefinition cube_r216 = leftFace.addOrReplaceChild("cube_r216", CubeListBuilder.create().texOffs(5, 99).addBox(-0.7F, -0.3F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.4024F, 8.1631F, 17.0631F, 1.4377F, -0.071F, -0.3693F));

		PartDefinition cube_r217 = leftFace.addOrReplaceChild("cube_r217", CubeListBuilder.create().texOffs(95, 98).addBox(-0.6998F, -1.6172F, -0.1512F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.5487F, 8.2828F, 15.9514F, 1.4027F, -0.084F, -0.3676F));

		PartDefinition cube_r218 = leftFace.addOrReplaceChild("cube_r218", CubeListBuilder.create().texOffs(103, 45).addBox(-0.5F, -2.7F, -0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.3673F, 8.0649F, 14.6488F, 1.3067F, -0.084F, -0.3676F));

		PartDefinition cube_r219 = leftFace.addOrReplaceChild("cube_r219", CubeListBuilder.create().texOffs(44, 103).addBox(-0.7F, -2.3716F, -0.151F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.5067F, 7.2971F, 12.085F, 1.2089F, -0.0642F, -0.3495F));

		PartDefinition cube_r220 = leftFace.addOrReplaceChild("cube_r220", CubeListBuilder.create().texOffs(27, 102).addBox(-0.7022F, -2.4265F, 0.3733F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.6118F, 9.2209F, 24.1072F, 1.6023F, -0.0109F, -0.4361F));

		PartDefinition cube_r221 = leftFace.addOrReplaceChild("cube_r221", CubeListBuilder.create().texOffs(15, 101).addBox(-0.7F, -0.5261F, 0.3951F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.6118F, 9.2209F, 24.6072F, 1.6144F, 0.0044F, -0.4363F));

		PartDefinition cube_r222 = leftFace.addOrReplaceChild("cube_r222", CubeListBuilder.create().texOffs(10, 101).addBox(-0.7022F, -4.0594F, 0.282F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.6118F, 9.2209F, 24.1072F, 1.5499F, -0.0109F, -0.4361F));

		PartDefinition cube_r223 = leftFace.addOrReplaceChild("cube_r223", CubeListBuilder.create().texOffs(105, 34).addBox(-0.5F, -1.7F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.1023F, 8.5096F, 20.3699F, 1.515F, -0.0327F, -0.4348F));

		PartDefinition cube_r224 = leftFace.addOrReplaceChild("cube_r224", CubeListBuilder.create().texOffs(69, 107).addBox(-0.6998F, 1.3631F, -0.2149F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.5487F, 8.2828F, 15.9514F, 1.4812F, -0.084F, -0.3676F));

		PartDefinition cube_r225 = leftFace.addOrReplaceChild("cube_r225", CubeListBuilder.create().texOffs(89, 107).addBox(-0.6998F, -0.0469F, -0.0991F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.5487F, 8.2828F, 15.9514F, 1.4114F, -0.084F, -0.3676F));

		PartDefinition cube_r226 = leftFace.addOrReplaceChild("cube_r226", CubeListBuilder.create().texOffs(0, 94).addBox(-0.6998F, -3.4541F, -0.0904F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.296F)), PartPose.offsetAndRotation(0.5487F, 8.2828F, 15.9514F, 1.3765F, -0.084F, -0.3676F));

		PartDefinition cube_r227 = leftFace.addOrReplaceChild("cube_r227", CubeListBuilder.create().texOffs(108, 94).addBox(-0.7F, -0.824F, -0.137F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.5067F, 7.2971F, 12.085F, 1.2612F, -0.0642F, -0.3495F));

		PartDefinition cube_r228 = leftFace.addOrReplaceChild("cube_r228", CubeListBuilder.create().texOffs(115, 101).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(50, 115).addBox(-0.5F, -0.8F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)), PartPose.offsetAndRotation(0.4269F, 8.1596F, 35.6357F, 2.9322F, -0.0262F, 0.0F));

		PartDefinition cube_r229 = leftFace.addOrReplaceChild("cube_r229", CubeListBuilder.create().texOffs(15, 116).addBox(-0.5F, -0.2F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4425F, 8.6648F, 35.0403F, 1.5795F, -0.0262F, 0.0F));

		PartDefinition cube_r230 = leftFace.addOrReplaceChild("cube_r230", CubeListBuilder.create().texOffs(10, 116).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.436F, 7.8534F, 35.2883F, 2.0595F, -0.0262F, 0.0F));

		PartDefinition cube_r231 = leftFace.addOrReplaceChild("cube_r231", CubeListBuilder.create().texOffs(112, 98).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.4577F, 7.6769F, 34.4586F, 0.576F, -0.0262F, 0.0F));

		PartDefinition cube_r232 = leftFace.addOrReplaceChild("cube_r232", CubeListBuilder.create().texOffs(112, 18).addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4494F, 7.1681F, 34.7764F, 1.0123F, -0.0262F, 0.0F));

		PartDefinition cube_r233 = leftFace.addOrReplaceChild("cube_r233", CubeListBuilder.create().texOffs(0, 116).addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.4337F, 7.1367F, 35.3754F, 1.6232F, -0.0262F, 0.0F));

		PartDefinition cube_r234 = leftFace.addOrReplaceChild("cube_r234", CubeListBuilder.create().texOffs(105, 116).addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4197F, 7.4091F, 35.9098F, 2.6704F, -0.0262F, 0.0F));

		PartDefinition cube_r235 = leftFace.addOrReplaceChild("cube_r235", CubeListBuilder.create().texOffs(100, 116).addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(0.4101F, 7.8819F, 36.2791F, -2.4784F, -0.0262F, 0.0F));

		PartDefinition cube_r236 = leftFace.addOrReplaceChild("cube_r236", CubeListBuilder.create().texOffs(90, 116).addBox(-0.5F, -0.2F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.4097F, 8.1815F, 36.2948F, -1.5184F, -0.0262F, 0.0F));

		PartDefinition cube_r237 = leftFace.addOrReplaceChild("cube_r237", CubeListBuilder.create().texOffs(15, 110).addBox(-0.2983F, -0.2106F, -1.1364F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(10, 110).addBox(-0.4233F, -0.2106F, -1.1364F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.2983F, 7.8729F, 34.7532F, 2.6442F, -0.0262F, 0.0F));

		PartDefinition cube_r238 = leftFace.addOrReplaceChild("cube_r238", CubeListBuilder.create().texOffs(5, 115).addBox(-0.4994F, -0.5953F, -0.8025F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(113, 45).addBox(-0.4994F, -0.5953F, -0.4025F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.5498F, 9.3449F, 36.1585F, 2.8842F, 0.0698F, -3.1416F));

		PartDefinition cube_r239 = leftFace.addOrReplaceChild("cube_r239", CubeListBuilder.create().texOffs(45, 112).addBox(-0.4994F, -0.2856F, -0.281F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.5498F, 9.3449F, 36.1585F, -2.5831F, 0.0698F, -3.1416F));

		PartDefinition cube_r240 = leftFace.addOrReplaceChild("cube_r240", CubeListBuilder.create().texOffs(40, 112).addBox(-0.4994F, -0.1233F, -0.6076F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F))
				.texOffs(35, 112).addBox(-0.4994F, -0.9233F, -0.4576F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.294F)), PartPose.offsetAndRotation(0.5498F, 9.3449F, 36.1585F, -1.9286F, 0.0698F, -3.1416F));

		PartDefinition cube_r241 = leftFace.addOrReplaceChild("cube_r241", CubeListBuilder.create().texOffs(112, 36).addBox(-0.4994F, -0.3586F, -0.56F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F))
				.texOffs(30, 112).addBox(-0.4994F, -0.7586F, -0.56F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)), PartPose.offsetAndRotation(0.5498F, 9.3449F, 36.1585F, -2.1555F, 0.0698F, -3.1416F));

		PartDefinition cube_r242 = leftFace.addOrReplaceChild("cube_r242", CubeListBuilder.create().texOffs(83, 102).addBox(-0.7F, -0.5F, -1.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(78, 102).addBox(-0.7F, -0.5F, -1.1F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(73, 102).addBox(-0.7F, -0.5F, -0.7F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(49, 103).addBox(-0.7F, -2.9F, -0.7F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.0451F, 7.8654F, 27.9907F, 1.7007F, 0.0237F, -0.3115F));

		PartDefinition cube_r243 = leftFace.addOrReplaceChild("cube_r243", CubeListBuilder.create().texOffs(55, 111).addBox(-0.6F, -0.2F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F))
				.texOffs(25, 111).addBox(-0.6F, 0.0F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F))
				.texOffs(110, 104).addBox(-0.6F, -0.4F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(0.5691F, 7.9539F, 34.1363F, -0.0501F, 0.0718F, -0.0801F));

		PartDefinition cube_r244 = leftFace.addOrReplaceChild("cube_r244", CubeListBuilder.create().texOffs(75, 111).addBox(-0.5F, -0.6F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F))
				.texOffs(110, 101).addBox(-0.5F, -0.6F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(0.3484F, 7.7F, 33.8251F, -1.246F, 0.0552F, -0.3594F));

		PartDefinition cube_r245 = leftFace.addOrReplaceChild("cube_r245", CubeListBuilder.create().texOffs(94, 110).addBox(-0.4F, -0.4F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.403F)), PartPose.offsetAndRotation(0.176F, 7.5342F, 33.7722F, -0.1988F, 0.0552F, -0.3594F));

		PartDefinition cube_r246 = leftFace.addOrReplaceChild("cube_r246", CubeListBuilder.create().texOffs(111, 63).addBox(-0.5F, -0.675F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.401F))
				.texOffs(111, 60).addBox(-0.5F, -0.475F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.401F))
				.texOffs(5, 112).addBox(-0.5F, -0.875F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F))
				.texOffs(112, 3).addBox(-0.5F, -0.675F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F))
				.texOffs(85, 111).addBox(-0.5F, -0.475F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(0.284F, 7.4733F, 34.228F, -0.5043F, 0.0552F, -0.3594F));

		PartDefinition cube_r247 = leftFace.addOrReplaceChild("cube_r247", CubeListBuilder.create().texOffs(110, 33).addBox(-0.4F, -0.575F, -0.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)), PartPose.offsetAndRotation(0.176F, 7.5342F, 33.8222F, -0.1988F, 0.0552F, -0.3594F));

		PartDefinition cube_r248 = leftFace.addOrReplaceChild("cube_r248", CubeListBuilder.create().texOffs(110, 30).addBox(-0.5F, -0.3F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(0.1043F, 7.3824F, 33.5736F, 0.9793F, 0.0552F, -0.3594F));

		PartDefinition cube_r249 = leftFace.addOrReplaceChild("cube_r249", CubeListBuilder.create().texOffs(60, 111).addBox(-0.3F, -0.7F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(80, 111).addBox(-0.3F, -0.7F, 0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.2521F, 7.3382F, 33.5584F, 0.2007F, -0.0175F, 0.0F));

		PartDefinition cube_r250 = leftFace.addOrReplaceChild("cube_r250", CubeListBuilder.create().texOffs(39, 103).addBox(-0.7F, -0.3F, -0.7F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.0029F, 7.5045F, 30.7388F, 1.7719F, 0.0638F, 0.0165F));

		PartDefinition cube_r251 = leftFace.addOrReplaceChild("cube_r251", CubeListBuilder.create().texOffs(110, 27).addBox(-0.7F, -0.3F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.1424F, 6.8665F, 33.8775F, 1.7238F, 0.0398F, -0.3621F));

		PartDefinition cube_r252 = leftFace.addOrReplaceChild("cube_r252", CubeListBuilder.create().texOffs(20, 112).addBox(-0.7F, -0.3F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F))
				.texOffs(70, 111).addBox(-0.7F, -0.3F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.1458F, 6.9064F, 33.6816F, 0.1939F, 0.0552F, -0.3594F));

		PartDefinition cube_r253 = leftFace.addOrReplaceChild("cube_r253", CubeListBuilder.create().texOffs(112, 12).addBox(-0.8F, -1.3051F, -0.2018F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(112, 9).addBox(-0.8F, -0.8051F, -0.2018F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(0.7402F, 8.0015F, 34.1679F, -0.0903F, -0.0301F, -0.2787F));

		PartDefinition cube_r254 = leftFace.addOrReplaceChild("cube_r254", CubeListBuilder.create().texOffs(112, 15).addBox(-0.8F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.7367F, 7.9792F, 34.1874F, -1.3196F, -0.0501F, -0.0129F));

		PartDefinition cube_r255 = leftFace.addOrReplaceChild("cube_r255", CubeListBuilder.create().texOffs(22, 99).addBox(-0.7F, -0.25F, -0.675F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.0029F, 7.5045F, 30.7388F, 1.723F, 0.1205F, -0.3296F));

		PartDefinition cube_r256 = leftFace.addOrReplaceChild("cube_r256", CubeListBuilder.create().texOffs(114, 80).addBox(-0.3F, 2.1F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)), PartPose.offsetAndRotation(-0.2042F, 7.8965F, 30.815F, 1.7715F, -0.0175F, 0.0F));

		PartDefinition cube_r257 = leftFace.addOrReplaceChild("cube_r257", CubeListBuilder.create().texOffs(75, 114).addBox(-0.7F, -0.5F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(-0.0034F, 7.4999F, 30.7663F, 1.6998F, 0.0282F, -0.3461F));

		PartDefinition cube_r258 = leftFace.addOrReplaceChild("cube_r258", CubeListBuilder.create().texOffs(115, 21).addBox(-0.9F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.7319F, 6.8052F, 34.4848F, 0.0563F, -0.6634F, -0.0686F));

		PartDefinition cube_r259 = leftFace.addOrReplaceChild("cube_r259", CubeListBuilder.create().texOffs(20, 115).addBox(1.6F, -0.1F, 0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(-1.7643F, 6.7999F, 34.2413F, -0.0262F, -0.0175F, 0.0F));

		PartDefinition cube_r260 = leftFace.addOrReplaceChild("cube_r260", CubeListBuilder.create().texOffs(114, 77).addBox(-0.7F, -0.5F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)), PartPose.offsetAndRotation(0.0036F, 7.5521F, 30.3698F, 1.6998F, 0.0282F, -0.3461F));

		PartDefinition cube_r261 = leftFace.addOrReplaceChild("cube_r261", CubeListBuilder.create().texOffs(70, 114).addBox(-0.7F, -0.5F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.306F)), PartPose.offsetAndRotation(0.0036F, 7.5521F, 30.3698F, 1.1326F, 0.0282F, -0.3461F));

		PartDefinition rightFace = head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2979F, -10.315F, -36.4902F, 0.0F, -0.0175F, 0.0F));

		PartDefinition cube_r262 = rightFace.addOrReplaceChild("cube_r262", CubeListBuilder.create().texOffs(93, 77).mirror().addBox(-0.5109F, -0.3854F, 1.9988F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.5185F, 8.867F, 34.3822F, 3.1247F, -0.0559F, 0.4382F));

		PartDefinition cube_r263 = rightFace.addOrReplaceChild("cube_r263", CubeListBuilder.create().texOffs(18, 79).mirror().addBox(-0.3109F, -0.6965F, -2.6848F, 1.0F, 2.0F, 3.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.7574F, 8.5983F, 34.4628F, 2.4227F, 0.1455F, 0.1612F));

		PartDefinition cube_r264 = rightFace.addOrReplaceChild("cube_r264", CubeListBuilder.create().texOffs(82, 47).mirror().addBox(-0.5109F, -0.5465F, -2.6848F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.3181F, 8.7411F, 32.0944F, 3.0546F, -0.1081F, 0.4427F));

		PartDefinition cube_r265 = rightFace.addOrReplaceChild("cube_r265", CubeListBuilder.create().texOffs(80, 114).mirror().addBox(-0.5F, -0.8F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.2621F, 8.805F, 30.5074F, 1.2834F, -0.0559F, 0.4382F));

		PartDefinition cube_r266 = rightFace.addOrReplaceChild("cube_r266", CubeListBuilder.create().texOffs(40, 108).mirror().addBox(-0.5109F, -5.3628F, -0.0962F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.5185F, 8.867F, 34.3822F, 1.6325F, -0.0559F, 0.4382F));

		PartDefinition cube_r267 = rightFace.addOrReplaceChild("cube_r267", CubeListBuilder.create().texOffs(108, 44).mirror().addBox(-0.65F, -1.65F, -0.35F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(-0.1899F, 5.0071F, 7.5712F, 0.6288F, 0.3018F, 0.2949F));

		PartDefinition cube_r268 = rightFace.addOrReplaceChild("cube_r268", CubeListBuilder.create().texOffs(108, 48).mirror().addBox(-0.65F, -1.65F, -0.35F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(-0.1905F, 5.8414F, 8.5682F, 0.9205F, 0.2707F, 0.3388F));

		PartDefinition cube_r269 = rightFace.addOrReplaceChild("cube_r269", CubeListBuilder.create().texOffs(5, 108).mirror().addBox(-0.65F, -1.65F, -0.35F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(-0.1769F, 6.5187F, 9.6777F, 1.0682F, 0.2289F, 0.3714F));

		PartDefinition cube_r270 = rightFace.addOrReplaceChild("cube_r270", CubeListBuilder.create().texOffs(74, 107).mirror().addBox(-0.35F, -1.65F, -0.35F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(-0.4588F, 6.985F, 10.8955F, 1.1432F, 0.183F, 0.397F));

		PartDefinition cube_r271 = rightFace.addOrReplaceChild("cube_r271", CubeListBuilder.create().texOffs(44, 98).mirror().addBox(-0.35F, -2.65F, -0.35F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(-0.56F, 7.647F, 13.0959F, 1.2868F, 0.0825F, 0.4268F));

		PartDefinition cube_r272 = rightFace.addOrReplaceChild("cube_r272", CubeListBuilder.create().texOffs(98, 40).mirror().addBox(-0.6F, -2.65F, -0.35F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(-0.294F, 8.3022F, 15.2987F, 1.3558F, 0.1163F, 0.4181F));

		PartDefinition cube_r273 = rightFace.addOrReplaceChild("cube_r273", CubeListBuilder.create().texOffs(98, 45).mirror().addBox(-0.6F, -2.65F, -0.35F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(-0.2773F, 8.7168F, 17.561F, 1.4089F, 0.0822F, 0.4256F));

		PartDefinition cube_r274 = rightFace.addOrReplaceChild("cube_r274", CubeListBuilder.create().texOffs(49, 98).mirror().addBox(-0.6F, -2.65F, -0.35F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(-0.2466F, 9.0068F, 19.8424F, 1.4614F, 0.065F, 0.4284F));

		PartDefinition cube_r275 = rightFace.addOrReplaceChild("cube_r275", CubeListBuilder.create().texOffs(54, 98).mirror().addBox(-0.6F, -2.65F, -0.35F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(-0.2676F, 9.2181F, 22.1326F, 1.4835F, 0.0304F, 0.4333F));

		PartDefinition cube_r276 = rightFace.addOrReplaceChild("cube_r276", CubeListBuilder.create().texOffs(98, 55).mirror().addBox(-0.5F, -2.65F, -0.35F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(-0.3843F, 9.208F, 24.4318F, 1.5533F, -0.0044F, 0.4363F));

		PartDefinition cube_r277 = rightFace.addOrReplaceChild("cube_r277", CubeListBuilder.create().texOffs(103, 40).mirror().addBox(-0.5F, -2.65F, -0.35F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(-0.4103F, 9.2401F, 26.7314F, 1.5533F, -0.0044F, 0.4363F));

		PartDefinition cube_r278 = rightFace.addOrReplaceChild("cube_r278", CubeListBuilder.create().texOffs(68, 86).mirror().addBox(-0.5F, -2.65F, -0.35F, 1.0F, 3.0F, 2.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(-0.4194F, 9.2359F, 29.0314F, 1.5708F, -0.0044F, 0.4363F));

		PartDefinition cube_r279 = rightFace.addOrReplaceChild("cube_r279", CubeListBuilder.create().texOffs(82, 86).mirror().addBox(-0.5F, -1.0F, -1.025F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.35F)).mirror(false), PartPose.offsetAndRotation(-0.089F, 8.522F, 29.5406F, 1.7628F, -0.0044F, 0.4363F));

		PartDefinition cube_r280 = rightFace.addOrReplaceChild("cube_r280", CubeListBuilder.create().texOffs(75, 86).mirror().addBox(-0.3F, 3.9949F, -0.5659F, 1.0F, 2.0F, 2.0F, new CubeDeformation(-0.296F)).mirror(false), PartPose.offsetAndRotation(-0.6118F, 9.2209F, 24.6072F, 1.6755F, -0.0044F, 0.4363F));

		PartDefinition cube_r281 = rightFace.addOrReplaceChild("cube_r281", CubeListBuilder.create().texOffs(102, 17).mirror().addBox(-0.3F, 1.6201F, 0.3855F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false)
				.texOffs(102, 12).mirror().addBox(-0.3F, 1.6201F, 0.0855F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false)
				.texOffs(102, 7).mirror().addBox(-0.3F, 1.6201F, -0.1145F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.6118F, 9.2209F, 24.6072F, 1.5708F, -0.0044F, 0.4363F));

		PartDefinition cube_r282 = rightFace.addOrReplaceChild("cube_r282", CubeListBuilder.create().texOffs(100, 101).mirror().addBox(-0.3F, -0.78F, 0.1191F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false)
				.texOffs(101, 85).mirror().addBox(-0.3F, -0.78F, -0.0809F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.6118F, 9.2209F, 24.6072F, 1.5533F, -0.0044F, 0.4363F));

		PartDefinition cube_r283 = rightFace.addOrReplaceChild("cube_r283", CubeListBuilder.create().texOffs(62, 90).mirror().addBox(-0.2978F, -3.281F, 0.0285F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.296F)).mirror(false), PartPose.offsetAndRotation(-0.6118F, 9.2209F, 24.1072F, 1.5063F, 0.0109F, 0.4361F));

		PartDefinition cube_r284 = rightFace.addOrReplaceChild("cube_r284", CubeListBuilder.create().texOffs(103, 50).mirror().addBox(-0.2978F, -2.681F, -0.0715F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.6118F, 9.2209F, 24.1072F, 1.5412F, 0.0109F, 0.4361F));

		PartDefinition cube_r285 = rightFace.addOrReplaceChild("cube_r285", CubeListBuilder.create().texOffs(101, 63).mirror().addBox(-0.5F, -0.3F, -0.3F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.293F)).mirror(false), PartPose.offsetAndRotation(-0.2386F, 8.7759F, 19.3591F, 1.4583F, 0.0109F, 0.4361F));

		PartDefinition cube_r286 = rightFace.addOrReplaceChild("cube_r286", CubeListBuilder.create().texOffs(5, 99).mirror().addBox(-0.3F, -0.3F, -0.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.4024F, 8.1631F, 17.0631F, 1.4377F, 0.071F, 0.3693F));

		PartDefinition cube_r287 = rightFace.addOrReplaceChild("cube_r287", CubeListBuilder.create().texOffs(95, 98).mirror().addBox(-0.3001F, -1.6172F, -0.1512F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.5487F, 8.2828F, 15.9514F, 1.4027F, 0.084F, 0.3676F));

		PartDefinition cube_r288 = rightFace.addOrReplaceChild("cube_r288", CubeListBuilder.create().texOffs(103, 45).mirror().addBox(-0.5F, -2.7F, -0.2F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.3673F, 8.0649F, 14.6488F, 1.3067F, 0.084F, 0.3676F));

		PartDefinition cube_r289 = rightFace.addOrReplaceChild("cube_r289", CubeListBuilder.create().texOffs(44, 103).mirror().addBox(-0.3F, -2.3716F, -0.151F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.5067F, 7.2971F, 12.085F, 1.2089F, 0.0642F, 0.3495F));

		PartDefinition cube_r290 = rightFace.addOrReplaceChild("cube_r290", CubeListBuilder.create().texOffs(27, 102).mirror().addBox(-0.2978F, -2.4265F, 0.3733F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.6118F, 9.2209F, 24.1072F, 1.6023F, 0.0109F, 0.4361F));

		PartDefinition cube_r291 = rightFace.addOrReplaceChild("cube_r291", CubeListBuilder.create().texOffs(15, 101).mirror().addBox(-0.3F, -0.5261F, 0.3951F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.6118F, 9.2209F, 24.6072F, 1.6144F, -0.0044F, 0.4363F));

		PartDefinition cube_r292 = rightFace.addOrReplaceChild("cube_r292", CubeListBuilder.create().texOffs(10, 101).mirror().addBox(-0.2978F, -4.0594F, 0.282F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.6118F, 9.2209F, 24.1072F, 1.5499F, 0.0109F, 0.4361F));

		PartDefinition cube_r293 = rightFace.addOrReplaceChild("cube_r293", CubeListBuilder.create().texOffs(105, 34).mirror().addBox(-0.5F, -1.7F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.1023F, 8.5096F, 20.3699F, 1.515F, 0.0327F, 0.4348F));

		PartDefinition cube_r294 = rightFace.addOrReplaceChild("cube_r294", CubeListBuilder.create().texOffs(69, 107).mirror().addBox(-0.3001F, 1.3631F, -0.2149F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.5487F, 8.2828F, 15.9514F, 1.4812F, 0.084F, 0.3676F));

		PartDefinition cube_r295 = rightFace.addOrReplaceChild("cube_r295", CubeListBuilder.create().texOffs(89, 107).mirror().addBox(-0.3001F, -0.0469F, -0.0991F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.5487F, 8.2828F, 15.9514F, 1.4114F, 0.084F, 0.3676F));

		PartDefinition cube_r296 = rightFace.addOrReplaceChild("cube_r296", CubeListBuilder.create().texOffs(0, 94).mirror().addBox(-0.3001F, -3.4541F, -0.0904F, 1.0F, 4.0F, 1.0F, new CubeDeformation(-0.296F)).mirror(false), PartPose.offsetAndRotation(-0.5487F, 8.2828F, 15.9514F, 1.3765F, 0.084F, 0.3676F));

		PartDefinition cube_r297 = rightFace.addOrReplaceChild("cube_r297", CubeListBuilder.create().texOffs(108, 94).mirror().addBox(-0.3F, -0.824F, -0.137F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.5067F, 7.2971F, 12.085F, 1.2612F, 0.0642F, 0.3495F));

		PartDefinition cube_r298 = rightFace.addOrReplaceChild("cube_r298", CubeListBuilder.create().texOffs(115, 101).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(50, 115).mirror().addBox(-0.5F, -0.8F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.196F)).mirror(false), PartPose.offsetAndRotation(-0.4269F, 8.1596F, 35.6357F, 2.9322F, 0.0262F, 0.0F));

		PartDefinition cube_r299 = rightFace.addOrReplaceChild("cube_r299", CubeListBuilder.create().texOffs(15, 116).mirror().addBox(-0.5F, -0.2F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.4425F, 8.6648F, 35.0403F, 1.5795F, 0.0262F, 0.0F));

		PartDefinition cube_r300 = rightFace.addOrReplaceChild("cube_r300", CubeListBuilder.create().texOffs(10, 116).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.436F, 7.8534F, 35.2883F, 2.0595F, 0.0262F, 0.0F));

		PartDefinition cube_r301 = rightFace.addOrReplaceChild("cube_r301", CubeListBuilder.create().texOffs(112, 98).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.4577F, 7.6769F, 34.4586F, 0.576F, 0.0262F, 0.0F));

		PartDefinition cube_r302 = rightFace.addOrReplaceChild("cube_r302", CubeListBuilder.create().texOffs(112, 18).mirror().addBox(-0.5F, -0.2F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4494F, 7.1681F, 34.7764F, 1.0123F, 0.0262F, 0.0F));

		PartDefinition cube_r303 = rightFace.addOrReplaceChild("cube_r303", CubeListBuilder.create().texOffs(0, 116).mirror().addBox(-0.5F, -0.8F, -0.8F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.4337F, 7.1367F, 35.3754F, 1.6232F, 0.0262F, 0.0F));

		PartDefinition cube_r304 = rightFace.addOrReplaceChild("cube_r304", CubeListBuilder.create().texOffs(105, 116).mirror().addBox(-0.5F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4197F, 7.4091F, 35.9098F, 2.6704F, 0.0262F, 0.0F));

		PartDefinition cube_r305 = rightFace.addOrReplaceChild("cube_r305", CubeListBuilder.create().texOffs(100, 116).mirror().addBox(-0.5F, -0.2F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(-0.4101F, 7.8819F, 36.2791F, -2.4784F, 0.0262F, 0.0F));

		PartDefinition cube_r306 = rightFace.addOrReplaceChild("cube_r306", CubeListBuilder.create().texOffs(90, 116).mirror().addBox(-0.5F, -0.2F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.4097F, 8.1815F, 36.2948F, -1.5184F, 0.0262F, 0.0F));

		PartDefinition cube_r307 = rightFace.addOrReplaceChild("cube_r307", CubeListBuilder.create().texOffs(15, 110).mirror().addBox(-0.7017F, -0.2106F, -1.1364F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(10, 110).mirror().addBox(-0.5767F, -0.2106F, -1.1364F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.2983F, 7.8729F, 34.7532F, 2.6442F, 0.0262F, 0.0F));

		PartDefinition cube_r308 = rightFace.addOrReplaceChild("cube_r308", CubeListBuilder.create().texOffs(5, 115).mirror().addBox(-0.5006F, -0.5953F, -0.8025F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(113, 45).mirror().addBox(-0.5006F, -0.5953F, -0.4025F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.5498F, 9.3449F, 36.1585F, 2.8842F, -0.0698F, 3.1416F));

		PartDefinition cube_r309 = rightFace.addOrReplaceChild("cube_r309", CubeListBuilder.create().texOffs(45, 112).mirror().addBox(-0.5006F, -0.2856F, -0.281F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.5498F, 9.3449F, 36.1585F, -2.5831F, -0.0698F, 3.1416F));

		PartDefinition cube_r310 = rightFace.addOrReplaceChild("cube_r310", CubeListBuilder.create().texOffs(40, 112).mirror().addBox(-0.5006F, -0.1233F, -0.6076F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false)
				.texOffs(35, 112).mirror().addBox(-0.5006F, -0.9233F, -0.4576F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.294F)).mirror(false), PartPose.offsetAndRotation(-0.5498F, 9.3449F, 36.1585F, -1.9286F, -0.0698F, 3.1416F));

		PartDefinition cube_r311 = rightFace.addOrReplaceChild("cube_r311", CubeListBuilder.create().texOffs(112, 36).mirror().addBox(-0.5006F, -0.3586F, -0.56F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false)
				.texOffs(30, 112).mirror().addBox(-0.5006F, -0.7586F, -0.56F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.298F)).mirror(false), PartPose.offsetAndRotation(-0.5498F, 9.3449F, 36.1585F, -2.1555F, -0.0698F, 3.1416F));

		PartDefinition cube_r312 = rightFace.addOrReplaceChild("cube_r312", CubeListBuilder.create().texOffs(83, 102).mirror().addBox(-0.3F, -0.5F, -1.5F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(78, 102).mirror().addBox(-0.3F, -0.5F, -1.1F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(73, 102).mirror().addBox(-0.3F, -0.5F, -0.7F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(49, 103).mirror().addBox(-0.3F, -2.9F, -0.7F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.0451F, 7.8654F, 27.9907F, 1.7007F, -0.0237F, 0.3115F));

		PartDefinition cube_r313 = rightFace.addOrReplaceChild("cube_r313", CubeListBuilder.create().texOffs(55, 111).mirror().addBox(-0.4F, -0.2F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)).mirror(false)
				.texOffs(25, 111).mirror().addBox(-0.4F, 0.0F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)).mirror(false)
				.texOffs(110, 104).mirror().addBox(-0.4F, -0.4F, -0.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)).mirror(false), PartPose.offsetAndRotation(-0.5691F, 7.9539F, 34.1363F, -0.0501F, -0.0718F, 0.0801F));

		PartDefinition cube_r314 = rightFace.addOrReplaceChild("cube_r314", CubeListBuilder.create().texOffs(75, 111).mirror().addBox(-0.5F, -0.6F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)).mirror(false)
				.texOffs(110, 101).mirror().addBox(-0.5F, -0.6F, -0.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)).mirror(false), PartPose.offsetAndRotation(-0.3484F, 7.7F, 33.8251F, -1.246F, -0.0552F, 0.3594F));

		PartDefinition cube_r315 = rightFace.addOrReplaceChild("cube_r315", CubeListBuilder.create().texOffs(94, 110).mirror().addBox(-0.6F, -0.4F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.403F)).mirror(false), PartPose.offsetAndRotation(-0.176F, 7.5342F, 33.7722F, -0.1988F, -0.0552F, 0.3594F));

		PartDefinition cube_r316 = rightFace.addOrReplaceChild("cube_r316", CubeListBuilder.create().texOffs(111, 63).mirror().addBox(-0.5F, -0.675F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.401F)).mirror(false)
				.texOffs(111, 60).mirror().addBox(-0.5F, -0.475F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.401F)).mirror(false)
				.texOffs(5, 112).mirror().addBox(-0.5F, -0.875F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)).mirror(false)
				.texOffs(112, 3).mirror().addBox(-0.5F, -0.675F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)).mirror(false)
				.texOffs(85, 111).mirror().addBox(-0.5F, -0.475F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)).mirror(false), PartPose.offsetAndRotation(-0.284F, 7.4733F, 34.228F, -0.5043F, -0.0552F, 0.3594F));

		PartDefinition cube_r317 = rightFace.addOrReplaceChild("cube_r317", CubeListBuilder.create().texOffs(110, 33).mirror().addBox(-0.6F, -0.575F, -0.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.4F)).mirror(false), PartPose.offsetAndRotation(-0.176F, 7.5342F, 33.8222F, -0.1988F, -0.0552F, 0.3594F));

		PartDefinition cube_r318 = rightFace.addOrReplaceChild("cube_r318", CubeListBuilder.create().texOffs(110, 30).mirror().addBox(-0.5F, -0.3F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(-0.1043F, 7.3824F, 33.5736F, 0.9793F, -0.0552F, 0.3594F));

		PartDefinition cube_r319 = rightFace.addOrReplaceChild("cube_r319", CubeListBuilder.create().texOffs(60, 111).mirror().addBox(-0.7F, -0.7F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(80, 111).mirror().addBox(-0.7F, -0.7F, 0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(0.2521F, 7.3382F, 33.5584F, 0.2007F, 0.0175F, 0.0F));

		PartDefinition cube_r320 = rightFace.addOrReplaceChild("cube_r320", CubeListBuilder.create().texOffs(39, 103).mirror().addBox(-0.3F, -0.3F, -0.7F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(0.0029F, 7.5045F, 30.7388F, 1.7719F, -0.0638F, -0.0165F));

		PartDefinition cube_r321 = rightFace.addOrReplaceChild("cube_r321", CubeListBuilder.create().texOffs(110, 27).mirror().addBox(-0.3F, -0.3F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.1424F, 6.8665F, 33.8775F, 1.7238F, -0.0398F, 0.3621F));

		PartDefinition cube_r322 = rightFace.addOrReplaceChild("cube_r322", CubeListBuilder.create().texOffs(20, 112).mirror().addBox(-0.3F, -0.3F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false)
				.texOffs(70, 111).mirror().addBox(-0.3F, -0.3F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.1458F, 6.9064F, 33.6816F, 0.1939F, -0.0552F, 0.3594F));

		PartDefinition cube_r323 = rightFace.addOrReplaceChild("cube_r323", CubeListBuilder.create().texOffs(112, 12).mirror().addBox(-0.2F, -1.3051F, -0.2018F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false)
				.texOffs(112, 9).mirror().addBox(-0.2F, -0.8051F, -0.2018F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(-0.7402F, 8.0015F, 34.1679F, -0.0903F, 0.0301F, 0.2787F));

		PartDefinition cube_r324 = rightFace.addOrReplaceChild("cube_r324", CubeListBuilder.create().texOffs(112, 15).mirror().addBox(-0.2F, -0.8F, -0.2F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(-0.7367F, 7.9792F, 34.1874F, -1.3196F, 0.0501F, 0.0129F));

		PartDefinition cube_r325 = rightFace.addOrReplaceChild("cube_r325", CubeListBuilder.create().texOffs(22, 99).mirror().addBox(-0.3F, -0.25F, -0.675F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(0.0029F, 7.5045F, 30.7388F, 1.723F, -0.1205F, 0.3296F));

		PartDefinition cube_r326 = rightFace.addOrReplaceChild("cube_r326", CubeListBuilder.create().texOffs(114, 80).mirror().addBox(-0.7F, 2.1F, -0.3F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.303F)).mirror(false), PartPose.offsetAndRotation(0.2042F, 7.8965F, 30.815F, 1.7715F, 0.0175F, 0.0F));

		PartDefinition cube_r327 = rightFace.addOrReplaceChild("cube_r327", CubeListBuilder.create().texOffs(75, 114).mirror().addBox(-0.3F, -0.5F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(0.0034F, 7.4999F, 30.7663F, 1.6998F, -0.0282F, 0.3461F));

		PartDefinition cube_r328 = rightFace.addOrReplaceChild("cube_r328", CubeListBuilder.create().texOffs(115, 21).mirror().addBox(-0.1F, -0.1F, -0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.7319F, 6.8052F, 34.4848F, 0.0563F, 0.6634F, 0.0686F));

		PartDefinition cube_r329 = rightFace.addOrReplaceChild("cube_r329", CubeListBuilder.create().texOffs(20, 115).mirror().addBox(-2.6F, -0.1F, 0.1F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(1.7643F, 6.7999F, 34.2413F, -0.0262F, 0.0175F, 0.0F));

		PartDefinition cube_r330 = rightFace.addOrReplaceChild("cube_r330", CubeListBuilder.create().texOffs(114, 77).mirror().addBox(-0.3F, -0.5F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.3F)).mirror(false), PartPose.offsetAndRotation(-0.0036F, 7.5521F, 30.3698F, 1.6998F, -0.0282F, 0.3461F));

		PartDefinition cube_r331 = rightFace.addOrReplaceChild("cube_r331", CubeListBuilder.create().texOffs(70, 114).mirror().addBox(-0.3F, -0.5F, -1.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.306F)).mirror(false), PartPose.offsetAndRotation(-0.0036F, 7.5521F, 30.3698F, 1.1326F, -0.0282F, 0.3461F));

		PartDefinition leftwing1 = chest1.addOrReplaceChild("leftwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(3.1224F, 2.9747F, 0.7651F, 0.7657F, -1.0116F, -0.2773F));

		PartDefinition cube_r332 = leftwing1.addOrReplaceChild("cube_r332", CubeListBuilder.create().texOffs(74, 99).addBox(0.1F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(4.8925F, -0.548F, -0.212F, -1.1373F, 0.4249F, 0.1885F));

		PartDefinition cube_r333 = leftwing1.addOrReplaceChild("cube_r333", CubeListBuilder.create().texOffs(115, 113).addBox(-0.5F, -0.35F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(6.8664F, 0.0559F, -1.6697F, -1.084F, 0.6128F, 0.2955F));

		PartDefinition cube_r334 = leftwing1.addOrReplaceChild("cube_r334", CubeListBuilder.create().texOffs(115, 104).addBox(-2.0F, 0.275F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(8.6858F, -0.0622F, -1.3846F, -1.139F, 0.417F, 0.1845F));

		PartDefinition cube_r335 = leftwing1.addOrReplaceChild("cube_r335", CubeListBuilder.create().texOffs(98, 60).addBox(0.0F, 0.025F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(4.8925F, -0.548F, -0.212F, -1.159F, 0.2975F, 0.1274F));

		PartDefinition cube_r336 = leftwing1.addOrReplaceChild("cube_r336", CubeListBuilder.create().texOffs(75, 24).addBox(-2.5F, -0.7F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(2.3435F, -0.5682F, -0.1631F, -1.1611F, 0.2815F, 0.1201F));

		PartDefinition cube_r337 = leftwing1.addOrReplaceChild("cube_r337", CubeListBuilder.create().texOffs(102, 0).addBox(-0.175F, -0.725F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-0.7468F, -1.0001F, 0.8796F, -1.0751F, 0.6358F, 0.3107F));

		PartDefinition cube_r338 = leftwing1.addOrReplaceChild("cube_r338", CubeListBuilder.create().texOffs(113, 39).addBox(-0.1F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(-0.3159F, -0.6508F, 0.0364F, -1.1767F, -0.0806F, -0.0335F));

		PartDefinition cube_r339 = leftwing1.addOrReplaceChild("cube_r339", CubeListBuilder.create().texOffs(10, 106).addBox(0.1F, -1.1F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0698F, -0.8267F, 0.461F, -0.9733F, -0.8227F, -0.4626F));

		PartDefinition cube_r340 = leftwing1.addOrReplaceChild("cube_r340", CubeListBuilder.create().texOffs(41, 87).addBox(-1.1F, -1.0F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(0.746F, -0.6893F, 0.1293F, 1.1186F, 0.5038F, 2.9112F));

		PartDefinition cube_r341 = leftwing1.addOrReplaceChild("cube_r341", CubeListBuilder.create().texOffs(113, 48).addBox(-1.225F, -2.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(-0.1518F, 0.4374F, -2.5909F, -1.1532F, 0.3375F, 0.1459F));

		PartDefinition leftwing2 = leftwing1.addOrReplaceChild("leftwing2", CubeListBuilder.create().texOffs(38, 56).addBox(-1.3789F, -0.0386F, -0.1429F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(6.444F, 0.5635F, -2.0728F, -2.2783F, -0.5224F, -2.3134F));

		PartDefinition cube_r342 = leftwing2.addOrReplaceChild("cube_r342", CubeListBuilder.create().texOffs(28, 56).addBox(-0.5F, -7.5F, -0.5F, 1.0F, 14.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-0.1789F, 7.4614F, -0.4429F, 0.0F, 0.0F, 0.0175F));

		PartDefinition cube_r343 = leftwing2.addOrReplaceChild("cube_r343", CubeListBuilder.create().texOffs(20, 108).addBox(-0.5F, -1.8F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(1.601F, 11.505F, -0.6215F, 0.0F, -1.5708F, 0.0785F));

		PartDefinition cube_r344 = leftwing2.addOrReplaceChild("cube_r344", CubeListBuilder.create().texOffs(54, 103).addBox(-1.5824F, -3.2336F, -0.5694F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.5364F, 14.2119F, 0.461F, 0.0F, -1.5708F, 0.2531F));

		PartDefinition cube_r345 = leftwing2.addOrReplaceChild("cube_r345", CubeListBuilder.create().texOffs(115, 116).addBox(-1.5824F, -0.7179F, -0.5068F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(0.5364F, 14.2119F, 0.461F, 0.0F, -1.5708F, 0.3927F));

		PartDefinition leftwing3 = leftwing2.addOrReplaceChild("leftwing3", CubeListBuilder.create().texOffs(69, 75).addBox(-1.1096F, 0.6238F, 0.049F, 1.0F, 9.0F, 1.0F, new CubeDeformation(-0.11F))
				.texOffs(74, 75).addBox(-0.6096F, 0.6238F, 0.049F, 1.0F, 9.0F, 1.0F, new CubeDeformation(-0.115F)), PartPose.offsetAndRotation(-0.2167F, 14.3692F, -0.578F, -0.2579F, 0.1345F, 1.0721F));

		PartDefinition cube_r346 = leftwing3.addOrReplaceChild("cube_r346", CubeListBuilder.create().texOffs(67, 96).addBox(-0.2F, -0.8F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(-0.6096F, 0.9238F, 0.549F, 0.0F, 0.0F, -0.48F));

		PartDefinition lefthand2 = leftwing3.addOrReplaceChild("lefthand2", CubeListBuilder.create().texOffs(62, 21).addBox(-1.0495F, -0.3636F, -0.0678F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2375F, 9.2472F, -0.2322F, -0.2307F, -0.4349F, -0.1032F));

		PartDefinition leftwing4 = leftwing3.addOrReplaceChild("leftwing4", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.7705F, 8.5074F, 0.4085F, 1.4671F, 0.0848F, -0.3862F));

		PartDefinition cube_r347 = leftwing4.addOrReplaceChild("cube_r347", CubeListBuilder.create().texOffs(0, 16).addBox(-0.425F, -0.55F, -9.5F, 1.0F, 1.0F, 14.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.3799F, -0.0164F, 8.846F, 0.0F, 0.0F, 0.6981F));

		PartDefinition leftwing5 = leftwing4.addOrReplaceChild("leftwing5", CubeListBuilder.create().texOffs(0, 0).addBox(-0.1F, -0.9F, -0.1F, 1.0F, 1.0F, 14.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.8538F, 0.0428F, 13.246F, 0.2197F, -0.0539F, 0.6866F));

		PartDefinition leftwing6 = leftwing5.addOrReplaceChild("leftwing6", CubeListBuilder.create().texOffs(0, 32).addBox(-0.1991F, -0.8283F, -0.087F, 1.0F, 1.0F, 11.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.1049F, -0.0598F, 13.7454F, 0.2024F, 0.1088F, 0.0103F));

		PartDefinition leftwing7 = leftwing6.addOrReplaceChild("leftwing7", CubeListBuilder.create().texOffs(50, 32).addBox(0.0972F, -1.0773F, -0.2998F, 1.0F, 1.0F, 9.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.2521F, 0.2084F, 11.0185F, 0.1724F, 0.0889F, -0.0152F));

		PartDefinition rightwing1 = chest1.addOrReplaceChild("rightwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.1938F, 2.9747F, 0.7651F, 0.7657F, 1.0116F, 0.2773F));

		PartDefinition cube_r348 = rightwing1.addOrReplaceChild("cube_r348", CubeListBuilder.create().texOffs(100, 4).addBox(-2.1F, 0.0F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-4.8925F, -0.548F, -0.212F, -1.1373F, -0.4249F, -0.1885F));

		PartDefinition cube_r349 = rightwing1.addOrReplaceChild("cube_r349", CubeListBuilder.create().texOffs(116, 63).addBox(-0.5F, -0.35F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.005F)), PartPose.offsetAndRotation(-6.8664F, 0.0559F, -1.6697F, -1.084F, -0.6128F, -0.2955F));

		PartDefinition cube_r350 = rightwing1.addOrReplaceChild("cube_r350", CubeListBuilder.create().texOffs(116, 60).addBox(1.0F, 0.275F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-8.6858F, -0.0622F, -1.3846F, -1.139F, -0.417F, -0.1845F));

		PartDefinition cube_r351 = rightwing1.addOrReplaceChild("cube_r351", CubeListBuilder.create().texOffs(81, 99).addBox(-2.0F, 0.025F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.004F)), PartPose.offsetAndRotation(-4.8925F, -0.548F, -0.212F, -1.159F, -0.2975F, -0.1274F));

		PartDefinition cube_r352 = rightwing1.addOrReplaceChild("cube_r352", CubeListBuilder.create().texOffs(76, 54).addBox(-2.5F, -0.7F, -0.5F, 5.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(-2.3435F, -0.5682F, -0.1631F, -1.1611F, -0.2815F, -0.1201F));

		PartDefinition cube_r353 = rightwing1.addOrReplaceChild("cube_r353", CubeListBuilder.create().texOffs(102, 81).addBox(-1.825F, -0.725F, -0.5F, 2.0F, 1.0F, 1.0F, new CubeDeformation(-0.008F)), PartPose.offsetAndRotation(0.7468F, -1.0001F, 0.8796F, -1.0751F, -0.6358F, -0.3107F));

		PartDefinition cube_r354 = rightwing1.addOrReplaceChild("cube_r354", CubeListBuilder.create().texOffs(113, 42).addBox(-0.9F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.003F)), PartPose.offsetAndRotation(0.3159F, -0.6508F, 0.0364F, -1.1767F, 0.0806F, 0.0335F));

		PartDefinition cube_r355 = rightwing1.addOrReplaceChild("cube_r355", CubeListBuilder.create().texOffs(15, 106).addBox(-1.1F, -1.1F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0698F, -0.8267F, 0.461F, -0.9733F, 0.8227F, 0.4626F));

		PartDefinition cube_r356 = rightwing1.addOrReplaceChild("cube_r356", CubeListBuilder.create().texOffs(50, 87).addBox(-1.9F, -1.0F, -0.5F, 3.0F, 1.0F, 1.0F, new CubeDeformation(-0.009F)), PartPose.offsetAndRotation(-0.746F, -0.6893F, 0.1293F, 1.1186F, -0.5038F, -2.9112F));

		PartDefinition cube_r357 = rightwing1.addOrReplaceChild("cube_r357", CubeListBuilder.create().texOffs(35, 115).addBox(0.225F, -2.5F, -0.5F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.008F)), PartPose.offsetAndRotation(0.1518F, 0.4374F, -2.5909F, -1.1532F, -0.3375F, -0.1459F));

		PartDefinition rightwing2 = rightwing1.addOrReplaceChild("rightwing2", CubeListBuilder.create().texOffs(43, 56).addBox(0.3789F, -0.0386F, -0.1429F, 1.0F, 14.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-6.444F, 0.5635F, -2.0728F, -2.2783F, 0.5224F, 2.3134F));

		PartDefinition cube_r358 = rightwing2.addOrReplaceChild("cube_r358", CubeListBuilder.create().texOffs(33, 56).addBox(-0.5F, -7.5F, -0.5F, 1.0F, 14.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(0.1789F, 7.4614F, -0.4429F, 0.0F, 0.0F, -0.0175F));

		PartDefinition cube_r359 = rightwing2.addOrReplaceChild("cube_r359", CubeListBuilder.create().texOffs(45, 108).addBox(-0.5F, -1.8F, -0.2F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.601F, 11.505F, -0.6215F, 0.0F, 1.5708F, -0.0785F));

		PartDefinition cube_r360 = rightwing2.addOrReplaceChild("cube_r360", CubeListBuilder.create().texOffs(103, 55).addBox(0.5824F, -3.2336F, -0.5694F, 1.0F, 3.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(-0.5364F, 14.2119F, 0.461F, 0.0F, 1.5708F, -0.2531F));

		PartDefinition cube_r361 = rightwing2.addOrReplaceChild("cube_r361", CubeListBuilder.create().texOffs(117, 12).addBox(0.5824F, -0.7179F, -0.5068F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.21F)), PartPose.offsetAndRotation(-0.5364F, 14.2119F, 0.461F, 0.0F, 1.5708F, -0.3927F));

		PartDefinition rightwing3 = rightwing2.addOrReplaceChild("rightwing3", CubeListBuilder.create().texOffs(44, 76).addBox(0.1096F, 0.6238F, 0.049F, 1.0F, 9.0F, 1.0F, new CubeDeformation(-0.11F))
				.texOffs(49, 76).addBox(-0.3904F, 0.6238F, 0.049F, 1.0F, 9.0F, 1.0F, new CubeDeformation(-0.115F)), PartPose.offsetAndRotation(0.2167F, 14.3692F, -0.578F, -0.2371F, -0.1256F, -0.8963F));

		PartDefinition cube_r362 = rightwing3.addOrReplaceChild("cube_r362", CubeListBuilder.create().texOffs(96, 90).addBox(-1.8F, -0.8F, -0.5F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(0.6096F, 0.9238F, 0.549F, 0.0F, 0.0F, 0.48F));

		PartDefinition righthand2 = rightwing3.addOrReplaceChild("righthand2", CubeListBuilder.create().texOffs(58, 62).addBox(-0.9505F, -0.3636F, -0.0678F, 2.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2503F, 8.9526F, -0.1767F, -0.2029F, 0.4086F, -0.038F));

		PartDefinition rightwing4 = rightwing3.addOrReplaceChild("rightwing4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.7705F, 8.5074F, 0.4085F, 1.4166F, -0.0736F, 0.473F));

		PartDefinition cube_r363 = rightwing4.addOrReplaceChild("cube_r363", CubeListBuilder.create().texOffs(31, 16).addBox(-0.575F, -0.55F, -9.5F, 1.0F, 1.0F, 14.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.3799F, -0.0164F, 8.846F, 0.0F, 0.0F, -0.6981F));

		PartDefinition rightwing5 = rightwing4.addOrReplaceChild("rightwing5", CubeListBuilder.create().texOffs(31, 0).addBox(-0.9F, -0.9F, -0.1F, 1.0F, 1.0F, 14.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.8538F, 0.0428F, 13.246F, 0.2197F, 0.0539F, -0.6866F));

		PartDefinition rightwing6 = rightwing5.addOrReplaceChild("rightwing6", CubeListBuilder.create().texOffs(25, 32).addBox(-0.8009F, -0.8283F, -0.087F, 1.0F, 1.0F, 11.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.1049F, -0.0598F, 13.7454F, 0.2024F, -0.1088F, -0.0103F));

		PartDefinition rightwing7 = rightwing6.addOrReplaceChild("rightwing7", CubeListBuilder.create().texOffs(50, 43).addBox(-1.0972F, -1.0773F, -0.2998F, 1.0F, 1.0F, 9.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.2521F, 0.2084F, 11.0185F, 0.1724F, -0.0889F, 0.0152F));

		PartDefinition body = chest1.addOrReplaceChild("body", CubeListBuilder.create().texOffs(75, 6).addBox(-0.5357F, -0.5081F, -0.0684F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.3212F, 1.9887F, -0.0611F, 0.0F, 0.0F));

		PartDefinition cube_r364 = body.addOrReplaceChild("cube_r364", CubeListBuilder.create().texOffs(41, 82).addBox(-0.0357F, -0.5778F, 0.0256F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4157F, 2.8999F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r365 = body.addOrReplaceChild("cube_r365", CubeListBuilder.create().texOffs(41, 79).addBox(-0.0357F, -0.5656F, -0.5744F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, -0.4157F, 1.4999F, 0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r366 = body.addOrReplaceChild("cube_r366", CubeListBuilder.create().texOffs(5, 118).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.4002F, 0.0533F, -0.2752F));

		PartDefinition cube_r367 = body.addOrReplaceChild("cube_r367", CubeListBuilder.create().texOffs(105, 38).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.2789F, 0.2468F, -0.791F));

		PartDefinition cube_r368 = body.addOrReplaceChild("cube_r368", CubeListBuilder.create().texOffs(106, 84).mirror().addBox(-4.2026F, -1.8494F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 3.465F, 0.1164F, 0.3523F, -1.3287F));

		PartDefinition cube_r369 = body.addOrReplaceChild("cube_r369", CubeListBuilder.create().texOffs(107, 79).mirror().addBox(-4.2026F, -1.8494F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.1336F, 0.42F, -1.3748F));

		PartDefinition cube_r370 = body.addOrReplaceChild("cube_r370", CubeListBuilder.create().texOffs(106, 86).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.3293F, 0.2966F, -0.8301F));

		PartDefinition cube_r371 = body.addOrReplaceChild("cube_r371", CubeListBuilder.create().texOffs(70, 117).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0376F, 1.465F, 0.4671F, 0.073F, -0.3236F));

		PartDefinition cube_r372 = body.addOrReplaceChild("cube_r372", CubeListBuilder.create().texOffs(70, 117).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.4671F, -0.073F, 0.3236F));

		PartDefinition cube_r373 = body.addOrReplaceChild("cube_r373", CubeListBuilder.create().texOffs(106, 86).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.3293F, -0.2966F, 0.8301F));

		PartDefinition cube_r374 = body.addOrReplaceChild("cube_r374", CubeListBuilder.create().texOffs(107, 79).addBox(2.2026F, -1.8494F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 1.465F, 0.1336F, -0.42F, 1.3748F));

		PartDefinition cube_r375 = body.addOrReplaceChild("cube_r375", CubeListBuilder.create().texOffs(106, 84).addBox(2.2026F, -1.8494F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.1164F, -0.3523F, 1.3287F));

		PartDefinition cube_r376 = body.addOrReplaceChild("cube_r376", CubeListBuilder.create().texOffs(105, 38).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.2789F, -0.2468F, 0.791F));

		PartDefinition cube_r377 = body.addOrReplaceChild("cube_r377", CubeListBuilder.create().texOffs(5, 118).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0376F, 3.465F, 0.4002F, -0.0533F, 0.2752F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.1157F, 3.8999F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r378 = body2.addOrReplaceChild("cube_r378", CubeListBuilder.create().texOffs(85, 117).mirror().addBox(-3.2026F, -1.8494F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.1294F, 0.4209F, -1.3937F));

		PartDefinition cube_r379 = body2.addOrReplaceChild("cube_r379", CubeListBuilder.create().texOffs(117, 98).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.4659F, 0.0768F, -0.3409F));

		PartDefinition cube_r380 = body2.addOrReplaceChild("cube_r380", CubeListBuilder.create().texOffs(107, 7).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2784F, 1.4151F, 0.3263F, 0.2994F, -0.8481F));

		PartDefinition cube_r381 = body2.addOrReplaceChild("cube_r381", CubeListBuilder.create().texOffs(107, 7).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.3263F, -0.2994F, 0.8481F));

		PartDefinition cube_r382 = body2.addOrReplaceChild("cube_r382", CubeListBuilder.create().texOffs(117, 98).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.4659F, -0.0768F, 0.3409F));

		PartDefinition cube_r383 = body2.addOrReplaceChild("cube_r383", CubeListBuilder.create().texOffs(85, 117).addBox(2.2026F, -1.8494F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2784F, 1.4151F, 0.1294F, -0.4209F, 1.3937F));

		PartDefinition cube_r384 = body2.addOrReplaceChild("cube_r384", CubeListBuilder.create().texOffs(95, 24).addBox(-0.0357F, -0.3924F, -0.7182F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0024F, -0.2539F, 1.7496F, -0.0523F, 0.0012F, -0.0018F));

		PartDefinition cube_r385 = body2.addOrReplaceChild("cube_r385", CubeListBuilder.create().texOffs(79, 81).addBox(-0.5357F, 0.0076F, 0.0318F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.0872F, 0.0012F, -0.0018F));

		PartDefinition body3 = body2.addOrReplaceChild("body3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.2457F, 2.9524F, -0.1571F, 0.0F, 0.0F));

		PartDefinition cube_r386 = body3.addOrReplaceChild("cube_r386", CubeListBuilder.create().texOffs(59, 87).addBox(-0.0357F, -0.2924F, 0.0318F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(91, 39).addBox(-0.5357F, 0.0076F, 0.0318F, 1.0F, 1.0F, 2.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, -0.4F, 0.0F, -0.0872F, 0.0012F, -0.0018F));

		PartDefinition cube_r387 = body3.addOrReplaceChild("cube_r387", CubeListBuilder.create().texOffs(117, 71).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.1076F, 0.4128F, 0.5392F, 0.1027F, -0.4224F));

		PartDefinition cube_r388 = body3.addOrReplaceChild("cube_r388", CubeListBuilder.create().texOffs(106, 88).mirror().addBox(-2.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.1076F, 0.4128F, 0.3807F, 0.3572F, -0.9187F));

		PartDefinition cube_r389 = body3.addOrReplaceChild("cube_r389", CubeListBuilder.create().texOffs(117, 73).mirror().addBox(-1.8322F, -0.5004F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0326F, 2.4128F, 0.2611F, 0.1727F, -1.1082F));

		PartDefinition cube_r390 = body3.addOrReplaceChild("cube_r390", CubeListBuilder.create().texOffs(75, 117).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.0326F, 2.4128F, 0.3485F, -0.0025F, -0.59F));

		PartDefinition cube_r391 = body3.addOrReplaceChild("cube_r391", CubeListBuilder.create().texOffs(75, 117).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0326F, 2.4128F, 0.3485F, 0.0025F, 0.59F));

		PartDefinition cube_r392 = body3.addOrReplaceChild("cube_r392", CubeListBuilder.create().texOffs(117, 73).addBox(0.8322F, -0.5004F, -0.5143F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.0326F, 2.4128F, 0.2611F, -0.1727F, 1.1082F));

		PartDefinition cube_r393 = body3.addOrReplaceChild("cube_r393", CubeListBuilder.create().texOffs(106, 88).addBox(0.8322F, -0.5004F, -0.5143F, 2.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.1076F, 0.4128F, 0.3807F, -0.3572F, 0.9187F));

		PartDefinition cube_r394 = body3.addOrReplaceChild("cube_r394", CubeListBuilder.create().texOffs(117, 71).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.1076F, 0.4128F, 0.5392F, -0.1027F, 0.4224F));

		PartDefinition body1 = body3.addOrReplaceChild("body1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.0819F, 2.0442F, -0.0407F, 0.0F, 0.0F));

		PartDefinition cube_r395 = body1.addOrReplaceChild("cube_r395", CubeListBuilder.create().texOffs(55, 108).addBox(0.0F, -0.5F, 1.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F))
				.texOffs(94, 107).addBox(0.0F, -0.5F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, 0.0529F, 2.4484F, -0.0524F, 0.0F, 0.0F));

		PartDefinition cube_r396 = body1.addOrReplaceChild("cube_r396", CubeListBuilder.create().texOffs(91, 64).addBox(0.0F, -0.5F, -0.5F, 0.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.0357F, -0.0646F, 0.4494F, -0.0087F, 0.0F, 0.0F));

		PartDefinition cube_r397 = body1.addOrReplaceChild("cube_r397", CubeListBuilder.create().texOffs(117, 75).mirror().addBox(-0.9711F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.2996F, 2.3859F, 0.2508F, 0.1423F, -0.5969F));

		PartDefinition cube_r398 = body1.addOrReplaceChild("cube_r398", CubeListBuilder.create().texOffs(80, 117).mirror().addBox(-0.9711F, 0.103F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offsetAndRotation(-0.5357F, 0.3996F, 4.3859F, 0.1885F, 0.0943F, -0.5834F));

		PartDefinition cube_r399 = body1.addOrReplaceChild("cube_r399", CubeListBuilder.create().texOffs(80, 117).addBox(-0.0289F, 0.103F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.3996F, 4.3859F, 0.1885F, -0.0943F, 0.5834F));

		PartDefinition cube_r400 = body1.addOrReplaceChild("cube_r400", CubeListBuilder.create().texOffs(117, 75).addBox(-0.0289F, 0.003F, -0.4962F, 1.0F, 0.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.4643F, 0.2996F, 2.3859F, 0.2508F, -0.1423F, 0.5969F));

		PartDefinition cube_r401 = body1.addOrReplaceChild("cube_r401", CubeListBuilder.create().texOffs(0, 56).addBox(-0.5357F, -0.1F, -3.4F, 1.0F, 1.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0723F, 3.3588F, -0.0349F, 0.0F, 0.0F));

		PartDefinition tail1 = body1.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(82, 37).addBox(-0.5357F, -0.5778F, -0.0329F, 1.0F, 1.0F, 3.0F, new CubeDeformation(0.003F)), PartPose.offsetAndRotation(0.0F, 0.6441F, 5.9475F, 0.1196F, 0.0F, 0.0F));

		PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create().texOffs(58, 75).addBox(-0.5357F, -0.5778F, -0.1329F, 1.0F, 1.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.0F, 0.0F, 3.0F, 0.2618F, 0.0F, 0.0F));

		PartDefinition leftleg1 = body1.addOrReplaceChild("leftleg1", CubeListBuilder.create().texOffs(29, 91).addBox(-0.2279F, -0.2807F, -0.4087F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(2.0403F, 1.1988F, 3.3694F, 0.0067F, 0.0608F, -0.1137F));

		PartDefinition cube_r402 = leftleg1.addOrReplaceChild("cube_r402", CubeListBuilder.create().texOffs(10, 113).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2721F, 6.366F, -0.0853F, 0.32F, 0.0219F, -0.0034F));

		PartDefinition cube_r403 = leftleg1.addOrReplaceChild("cube_r403", CubeListBuilder.create().texOffs(50, 112).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(0.2721F, 5.8239F, -0.1857F, 0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r404 = leftleg1.addOrReplaceChild("cube_r404", CubeListBuilder.create().texOffs(107, 17).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2721F, 3.8403F, -0.3992F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r405 = leftleg1.addOrReplaceChild("cube_r405", CubeListBuilder.create().texOffs(113, 110).addBox(-0.5F, -0.1F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F))
				.texOffs(110, 113).addBox(-0.5F, 0.5F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.2721F, -0.5497F, -0.1292F, 0.8901F, 0.0F, 0.0F));

		PartDefinition leftleg2 = leftleg1.addOrReplaceChild("leftleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.1597F, 6.9584F, 1.0313F, 0.7433F, 0.0609F, 0.2316F));

		PartDefinition cube_r406 = leftleg2.addOrReplaceChild("cube_r406", CubeListBuilder.create().texOffs(36, 79).addBox(-1.15F, -2.0F, -0.9F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(48, 62).addBox(-0.05F, -2.0F, -0.5F, 1.0F, 12.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(-0.0191F, 1.5921F, -0.1464F, 3.0543F, 0.0F, 3.1416F));

		PartDefinition leftfoot = leftleg2.addOrReplaceChild("leftfoot", CubeListBuilder.create().texOffs(0, 45).addBox(-1.0F, -0.5F, -9.0F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.6805F, 11.9149F, 0.7651F, -0.4152F, -0.1629F, -0.0365F));

		PartDefinition leftlegwing2 = leftleg2.addOrReplaceChild("leftlegwing2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4691F, 0.0921F, 0.4536F, -0.0141F, 0.0F, 0.0F));

		PartDefinition leftlegwing1 = leftleg1.addOrReplaceChild("leftlegwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5279F, -0.2807F, 1.0913F, 0.1367F, 0.0F, 0.0F));

		PartDefinition rightleg1 = body1.addOrReplaceChild("rightleg1", CubeListBuilder.create().texOffs(12, 95).addBox(-0.7721F, -0.2807F, -0.4087F, 1.0F, 4.0F, 1.0F, new CubeDeformation(0.004F)), PartPose.offsetAndRotation(-2.1117F, 1.1988F, 3.3694F, -0.4733F, -0.0608F, 0.1137F));

		PartDefinition cube_r407 = rightleg1.addOrReplaceChild("cube_r407", CubeListBuilder.create().texOffs(15, 113).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2721F, 6.366F, -0.0853F, 0.32F, -0.0219F, 0.0034F));

		PartDefinition cube_r408 = rightleg1.addOrReplaceChild("cube_r408", CubeListBuilder.create().texOffs(112, 74).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.007F)), PartPose.offsetAndRotation(-0.2721F, 5.8239F, -0.1857F, 0.2356F, 0.0F, 0.0F));

		PartDefinition cube_r409 = rightleg1.addOrReplaceChild("cube_r409", CubeListBuilder.create().texOffs(79, 107).addBox(-0.5F, -0.1F, 0.0F, 1.0F, 2.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2721F, 3.8403F, -0.3992F, 0.1047F, 0.0F, 0.0F));

		PartDefinition cube_r410 = rightleg1.addOrReplaceChild("cube_r410", CubeListBuilder.create().texOffs(45, 115).addBox(-0.5F, -0.1F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.006F))
				.texOffs(40, 115).addBox(-0.5F, 0.5F, -0.7F, 1.0F, 1.0F, 1.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(-0.2721F, -0.5497F, -0.1292F, 0.8901F, 0.0F, 0.0F));

		PartDefinition rightleg2 = rightleg1.addOrReplaceChild("rightleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.1597F, 6.9584F, 1.0313F, 0.6997F, -0.0609F, -0.2316F));

		PartDefinition cube_r411 = rightleg2.addOrReplaceChild("cube_r411", CubeListBuilder.create().texOffs(63, 81).addBox(0.15F, -2.0F, -0.9F, 1.0F, 7.0F, 1.0F, new CubeDeformation(-0.2F))
				.texOffs(53, 62).addBox(-0.95F, -2.0F, -0.5F, 1.0F, 12.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0191F, 1.5921F, -0.1464F, 3.0543F, 0.0F, -3.1416F));

		PartDefinition rightfoot = rightleg2.addOrReplaceChild("rightfoot", CubeListBuilder.create().texOffs(25, 45).addBox(-2.0F, -0.5F, -9.0F, 3.0F, 1.0F, 9.0F, new CubeDeformation(0.0F)), PartPose.offsetAndRotation(0.7337F, 11.6854F, 1.038F, 0.0997F, 0.1629F, 0.0365F));

		PartDefinition rightlegwing2 = rightleg2.addOrReplaceChild("rightlegwing2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4691F, 0.0921F, 0.4536F, -0.0141F, 0.0F, 0.0F));

		PartDefinition rightlegwing1 = rightleg1.addOrReplaceChild("rightlegwing1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.5279F, -0.2807F, 1.0913F, 0.1367F, 0.0F, 0.0F));

		PartDefinition bone2 = body1.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(1.4F, 0.2518F, 3.2086F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r412 = bone2.addOrReplaceChild("cube_r412", CubeListBuilder.create().texOffs(100, 113).addBox(-0.5F, -0.212F, -0.4243F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, 1.8326F, 0.0F, 0.0F));

		PartDefinition cube_r413 = bone2.addOrReplaceChild("cube_r413", CubeListBuilder.create().texOffs(95, 113).addBox(-0.5F, -0.4214F, -0.1321F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, -3.098F, 0.0F, 0.0F));

		PartDefinition cube_r414 = bone2.addOrReplaceChild("cube_r414", CubeListBuilder.create().texOffs(107, 3).addBox(-0.5F, -2.0298F, -0.3249F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.097F)), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, 2.5307F, 0.0F, 0.0F));

		PartDefinition cube_r415 = bone2.addOrReplaceChild("cube_r415", CubeListBuilder.create().texOffs(113, 93).addBox(-0.5F, -0.175F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-1.0691F, 1.8976F, 2.0865F, -2.4348F, -0.3222F, 0.4341F));

		PartDefinition cube_r416 = bone2.addOrReplaceChild("cube_r416", CubeListBuilder.create().texOffs(82, 91).addBox(-0.8952F, -0.5051F, -0.4296F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.025F, 1.1002F, 1.3661F, -1.2567F, -0.3222F, 0.4341F));

		PartDefinition cube_r417 = bone2.addOrReplaceChild("cube_r417", CubeListBuilder.create().texOffs(113, 90).addBox(-0.8952F, -1.5986F, -0.7405F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F)), PartPose.offsetAndRotation(0.025F, 1.1002F, 1.3661F, -2.7403F, -0.3222F, 0.4341F));

		PartDefinition cube_r418 = bone2.addOrReplaceChild("cube_r418", CubeListBuilder.create().texOffs(75, 91).addBox(-0.8952F, -1.0233F, -1.6233F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.025F, 1.1002F, 1.3661F, -3.002F, -0.3222F, 0.4341F));

		PartDefinition cube_r419 = bone2.addOrReplaceChild("cube_r419", CubeListBuilder.create().texOffs(90, 113).addBox(-0.8952F, -0.4689F, -0.896F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.025F, 1.1002F, 1.3661F, 2.4608F, -0.3222F, 0.4341F));

		PartDefinition cube_r420 = bone2.addOrReplaceChild("cube_r420", CubeListBuilder.create().texOffs(98, 106).addBox(-0.9886F, -0.8921F, -1.2523F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)), PartPose.offsetAndRotation(0.5F, 0.6252F, 0.3661F, 2.1233F, -0.1932F, 0.2455F));

		PartDefinition cube_r421 = bone2.addOrReplaceChild("cube_r421", CubeListBuilder.create().texOffs(113, 87).addBox(-0.5F, -0.0328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r422 = bone2.addOrReplaceChild("cube_r422", CubeListBuilder.create().texOffs(117, 3).addBox(-0.5F, -0.5728F, -0.7496F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)), PartPose.offsetAndRotation(-1.1672F, 4.029F, -2.0353F, 1.7226F, 0.3642F, -0.1392F));

		PartDefinition cube_r423 = bone2.addOrReplaceChild("cube_r423", CubeListBuilder.create().texOffs(113, 84).addBox(-0.5F, -0.8173F, 0.045F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.1672F, 4.029F, -2.0353F, 3.0752F, 0.3642F, -0.1392F));

		PartDefinition cube_r424 = bone2.addOrReplaceChild("cube_r424", CubeListBuilder.create().texOffs(88, 96).addBox(-0.5F, -0.4202F, -0.777F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)), PartPose.offsetAndRotation(-1.1672F, 4.029F, -2.0353F, -2.7891F, 0.3642F, -0.1392F));

		PartDefinition cube_r425 = bone2.addOrReplaceChild("cube_r425", CubeListBuilder.create().texOffs(75, 12).addBox(-0.5F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.194F)), PartPose.offsetAndRotation(-0.8419F, 3.0346F, -0.8282F, -2.5273F, 0.3642F, -0.1392F));

		PartDefinition cube_r426 = bone2.addOrReplaceChild("cube_r426", CubeListBuilder.create().texOffs(98, 24).addBox(-0.5F, -0.7544F, -1.577F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)), PartPose.offsetAndRotation(-1.1672F, 4.029F, -2.0353F, -2.3528F, 0.3642F, -0.1392F));

		PartDefinition cube_r427 = bone2.addOrReplaceChild("cube_r427", CubeListBuilder.create().texOffs(91, 60).addBox(-0.8804F, -0.7235F, -0.3861F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.1686F, 1.3632F, 0.5289F, -1.3325F, -0.1932F, 0.5073F));

		PartDefinition cube_r428 = bone2.addOrReplaceChild("cube_r428", CubeListBuilder.create().texOffs(91, 56).addBox(-0.5F, -0.45F, -1.425F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-0.6463F, 1.9965F, 0.6158F, -1.9346F, -0.1932F, 0.5073F));

		PartDefinition cube_r429 = bone2.addOrReplaceChild("cube_r429", CubeListBuilder.create().texOffs(91, 47).addBox(-0.8804F, -0.3452F, -0.4961F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)), PartPose.offsetAndRotation(0.1686F, 1.3632F, 0.5289F, -1.507F, -0.1932F, 0.5073F));

		PartDefinition cube_r430 = bone2.addOrReplaceChild("cube_r430", CubeListBuilder.create().texOffs(113, 66).addBox(-0.9F, -0.8F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.4244F, 1.024F, -0.2161F, -0.9977F, -0.0304F, -0.0149F));

		PartDefinition cube_r431 = bone2.addOrReplaceChild("cube_r431", CubeListBuilder.create().texOffs(113, 57).addBox(-0.9886F, -0.0976F, -0.0762F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.5F, 0.6252F, 0.3661F, -1.027F, -0.1932F, 0.2455F));

		PartDefinition cube_r432 = bone2.addOrReplaceChild("cube_r432", CubeListBuilder.create().texOffs(91, 43).addBox(-0.7327F, -0.5106F, -3.641F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.1047F, -0.2182F, 0.0F));

		PartDefinition cube_r433 = bone2.addOrReplaceChild("cube_r433", CubeListBuilder.create().texOffs(96, 51).addBox(-0.5F, -0.6003F, -1.8895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.0524F, -0.0873F, 0.0F));

		PartDefinition cube_r434 = bone2.addOrReplaceChild("cube_r434", CubeListBuilder.create().texOffs(113, 54).addBox(-0.5F, -0.9328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)), PartPose.offsetAndRotation(0.0F, 0.799F, -0.0956F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r435 = bone2.addOrReplaceChild("cube_r435", CubeListBuilder.create().texOffs(113, 51).addBox(-0.5F, -0.1328F, -0.7997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.0F, -0.1552F, 0.5122F, 0.2182F, 0.0F, 0.0F));

		PartDefinition bone4 = body1.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.4715F, 0.2518F, 3.2086F, -0.1745F, 0.0F, 0.0F));

		PartDefinition cube_r436 = bone4.addOrReplaceChild("cube_r436", CubeListBuilder.create().texOffs(100, 113).mirror().addBox(-0.5F, -0.212F, -0.4243F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.106F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, 1.8326F, 0.0F, 0.0F));

		PartDefinition cube_r437 = bone4.addOrReplaceChild("cube_r437", CubeListBuilder.create().texOffs(95, 113).mirror().addBox(-0.5F, -0.4214F, -0.1321F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, -3.098F, 0.0F, 0.0F));

		PartDefinition cube_r438 = bone4.addOrReplaceChild("cube_r438", CubeListBuilder.create().texOffs(107, 3).mirror().addBox(-0.5F, -2.0298F, -0.3249F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.097F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.383F, 1.4186F, 2.5307F, 0.0F, 0.0F));

		PartDefinition cube_r439 = bone4.addOrReplaceChild("cube_r439", CubeListBuilder.create().texOffs(113, 93).mirror().addBox(-0.5F, -0.175F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(1.0691F, 1.8976F, 2.0865F, -2.4348F, 0.3222F, -0.4341F));

		PartDefinition cube_r440 = bone4.addOrReplaceChild("cube_r440", CubeListBuilder.create().texOffs(82, 91).mirror().addBox(-0.1048F, -0.5051F, -0.4296F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1002F, 1.3661F, -1.2567F, 0.3222F, -0.4341F));

		PartDefinition cube_r441 = bone4.addOrReplaceChild("cube_r441", CubeListBuilder.create().texOffs(113, 90).mirror().addBox(-0.1048F, -1.5986F, -0.7405F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.105F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1002F, 1.3661F, -2.7403F, 0.3222F, -0.4341F));

		PartDefinition cube_r442 = bone4.addOrReplaceChild("cube_r442", CubeListBuilder.create().texOffs(75, 91).mirror().addBox(-0.1048F, -1.0233F, -1.6233F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1002F, 1.3661F, -3.002F, 0.3222F, -0.4341F));

		PartDefinition cube_r443 = bone4.addOrReplaceChild("cube_r443", CubeListBuilder.create().texOffs(90, 113).mirror().addBox(-0.1048F, -0.4689F, -0.896F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.025F, 1.1002F, 1.3661F, 2.4608F, 0.3222F, -0.4341F));

		PartDefinition cube_r444 = bone4.addOrReplaceChild("cube_r444", CubeListBuilder.create().texOffs(98, 106).mirror().addBox(-0.0114F, -0.8921F, -1.2523F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.104F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6252F, 0.3661F, 2.1233F, 0.1932F, -0.2455F));

		PartDefinition cube_r445 = bone4.addOrReplaceChild("cube_r445", CubeListBuilder.create().texOffs(113, 87).mirror().addBox(-0.5F, -0.0328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.2552F, 0.5122F, 1.5708F, 0.0F, 0.0F));

		PartDefinition cube_r446 = bone4.addOrReplaceChild("cube_r446", CubeListBuilder.create().texOffs(117, 3).mirror().addBox(-0.5F, -0.5728F, -0.7496F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.2F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 4.029F, -2.0353F, 1.7226F, -0.3642F, 0.1392F));

		PartDefinition cube_r447 = bone4.addOrReplaceChild("cube_r447", CubeListBuilder.create().texOffs(113, 84).mirror().addBox(-0.5F, -0.8173F, 0.045F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 4.029F, -2.0353F, 3.0752F, -0.3642F, 0.1392F));

		PartDefinition cube_r448 = bone4.addOrReplaceChild("cube_r448", CubeListBuilder.create().texOffs(88, 96).mirror().addBox(-0.5F, -0.4202F, -0.777F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.203F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 4.029F, -2.0353F, -2.7891F, -0.3642F, 0.1392F));

		PartDefinition cube_r449 = bone4.addOrReplaceChild("cube_r449", CubeListBuilder.create().texOffs(75, 12).mirror().addBox(-0.5F, -0.5F, -2.0F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.194F)).mirror(false), PartPose.offsetAndRotation(0.8419F, 3.0346F, -0.8282F, -2.5273F, -0.3642F, 0.1392F));

		PartDefinition cube_r450 = bone4.addOrReplaceChild("cube_r450", CubeListBuilder.create().texOffs(98, 24).mirror().addBox(-0.5F, -0.7544F, -1.577F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.198F)).mirror(false), PartPose.offsetAndRotation(1.1672F, 4.029F, -2.0353F, -2.3528F, -0.3642F, 0.1392F));

		PartDefinition cube_r451 = bone4.addOrReplaceChild("cube_r451", CubeListBuilder.create().texOffs(91, 60).mirror().addBox(-0.1196F, -0.7235F, -0.3861F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.1686F, 1.3632F, 0.5289F, -1.3325F, 0.1932F, -0.5073F));

		PartDefinition cube_r452 = bone4.addOrReplaceChild("cube_r452", CubeListBuilder.create().texOffs(91, 56).mirror().addBox(-0.5F, -0.45F, -1.425F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(0.6463F, 1.9965F, 0.6158F, -1.9346F, 0.1932F, -0.5073F));

		PartDefinition cube_r453 = bone4.addOrReplaceChild("cube_r453", CubeListBuilder.create().texOffs(91, 47).mirror().addBox(-0.1196F, -0.3452F, -0.4961F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.096F)).mirror(false), PartPose.offsetAndRotation(-0.1686F, 1.3632F, 0.5289F, -1.507F, 0.1932F, -0.5073F));

		PartDefinition cube_r454 = bone4.addOrReplaceChild("cube_r454", CubeListBuilder.create().texOffs(113, 66).mirror().addBox(-0.1F, -0.8F, -0.9F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.4244F, 1.024F, -0.2161F, -0.9977F, 0.0304F, 0.0149F));

		PartDefinition cube_r455 = bone4.addOrReplaceChild("cube_r455", CubeListBuilder.create().texOffs(113, 57).mirror().addBox(-0.0114F, -0.0976F, -0.0762F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.5F, 0.6252F, 0.3661F, -1.027F, 0.1932F, -0.2455F));

		PartDefinition cube_r456 = bone4.addOrReplaceChild("cube_r456", CubeListBuilder.create().texOffs(91, 43).mirror().addBox(-0.2673F, -0.5106F, -3.641F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.1047F, 0.2182F, 0.0F));

		PartDefinition cube_r457 = bone4.addOrReplaceChild("cube_r457", CubeListBuilder.create().texOffs(96, 51).mirror().addBox(-0.5F, -0.6003F, -1.8895F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.529F, -0.8955F, -0.0524F, 0.0873F, 0.0F));

		PartDefinition cube_r458 = bone4.addOrReplaceChild("cube_r458", CubeListBuilder.create().texOffs(113, 54).mirror().addBox(-0.5F, -0.9328F, -0.8997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.103F)).mirror(false), PartPose.offsetAndRotation(0.0F, 0.799F, -0.0956F, 0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r459 = bone4.addOrReplaceChild("cube_r459", CubeListBuilder.create().texOffs(113, 51).mirror().addBox(-0.5F, -0.1328F, -0.7997F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(0.0F, -0.1552F, 0.5122F, 0.2182F, 0.0F, 0.0F));

		PartDefinition bone = chest1.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(1.7781F, 0.879F, 2.2415F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r460 = bone.addOrReplaceChild("cube_r460", CubeListBuilder.create().texOffs(82, 42).addBox(-1.0F, -1.7F, -1.6F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.6631F, 3.2546F, -0.873F, 1.6075F, -0.1362F, 0.4506F));

		PartDefinition cube_r461 = bone.addOrReplaceChild("cube_r461", CubeListBuilder.create().texOffs(89, 92).addBox(-0.5F, -0.5F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(0.361F, -0.7902F, 1.8807F, 0.0133F, 0.0851F, -0.4847F));

		PartDefinition cube_r462 = bone.addOrReplaceChild("cube_r462", CubeListBuilder.create().texOffs(98, 36).addBox(-0.5F, 0.4F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)), PartPose.offsetAndRotation(-0.0406F, -1.2335F, 0.1353F, 0.2751F, 0.0851F, -0.4847F));

		PartDefinition cube_r463 = bone.addOrReplaceChild("cube_r463", CubeListBuilder.create().texOffs(91, 31).addBox(-0.5768F, -0.3534F, 0.5224F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)), PartPose.offsetAndRotation(0.3908F, -0.4928F, -0.3403F, 0.1878F, 0.0851F, -0.4847F));

		PartDefinition cube_r464 = bone.addOrReplaceChild("cube_r464", CubeListBuilder.create().texOffs(98, 28).addBox(-0.5F, -1.7F, 0.6F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(1.3987F, 2.4689F, -1.8713F, 0.8501F, 0.1714F, -0.4248F));

		PartDefinition cube_r465 = bone.addOrReplaceChild("cube_r465", CubeListBuilder.create().texOffs(107, 13).addBox(-0.5F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)), PartPose.offsetAndRotation(0.8546F, 1.4289F, -2.2592F, -3.0158F, 0.1714F, -0.4248F));

		PartDefinition cube_r466 = bone.addOrReplaceChild("cube_r466", CubeListBuilder.create().texOffs(91, 27).addBox(-0.5F, -0.775F, -1.325F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.109F)), PartPose.offsetAndRotation(0.3219F, 0.2775F, -2.3222F, -2.7104F, 0.1714F, -0.4248F));

		PartDefinition cube_r467 = bone.addOrReplaceChild("cube_r467", CubeListBuilder.create().texOffs(107, 9).addBox(-0.5F, -1.05F, -0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.098F)), PartPose.offsetAndRotation(0.3851F, 0.2797F, -1.9947F, -1.0087F, 0.1714F, -0.4248F));

		PartDefinition bone3 = chest1.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-1.8496F, 0.879F, 2.2415F, -0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r468 = bone3.addOrReplaceChild("cube_r468", CubeListBuilder.create().texOffs(82, 42).mirror().addBox(0.0F, -1.7F, -1.6F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.6631F, 3.2546F, -0.873F, 1.6075F, 0.1362F, -0.4506F));

		PartDefinition cube_r469 = bone3.addOrReplaceChild("cube_r469", CubeListBuilder.create().texOffs(89, 92).mirror().addBox(-0.5F, -0.5F, -0.1F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(-0.361F, -0.7902F, 1.8807F, 0.0133F, -0.0851F, 0.4847F));

		PartDefinition cube_r470 = bone3.addOrReplaceChild("cube_r470", CubeListBuilder.create().texOffs(98, 36).mirror().addBox(-0.5F, 0.4F, -1.9F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.09F)).mirror(false), PartPose.offsetAndRotation(0.0406F, -1.2335F, 0.1353F, 0.2751F, -0.0851F, 0.4847F));

		PartDefinition cube_r471 = bone3.addOrReplaceChild("cube_r471", CubeListBuilder.create().texOffs(91, 31).mirror().addBox(-0.4232F, -0.3534F, 0.5224F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.095F)).mirror(false), PartPose.offsetAndRotation(-0.3908F, -0.4928F, -0.3403F, 0.1878F, -0.0851F, 0.4847F));

		PartDefinition cube_r472 = bone3.addOrReplaceChild("cube_r472", CubeListBuilder.create().texOffs(98, 28).mirror().addBox(-0.5F, -1.7F, 0.6F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(-1.3987F, 2.4689F, -1.8713F, 0.8501F, -0.1714F, 0.4248F));

		PartDefinition cube_r473 = bone3.addOrReplaceChild("cube_r473", CubeListBuilder.create().texOffs(107, 13).mirror().addBox(-0.5F, -0.8F, -0.5F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.1F)).mirror(false), PartPose.offsetAndRotation(-0.8546F, 1.4289F, -2.2592F, -3.0158F, -0.1714F, 0.4248F));

		PartDefinition cube_r474 = bone3.addOrReplaceChild("cube_r474", CubeListBuilder.create().texOffs(91, 27).mirror().addBox(-0.5F, -0.775F, -1.325F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.109F)).mirror(false), PartPose.offsetAndRotation(-0.3219F, 0.2775F, -2.3222F, -2.7104F, -0.1714F, 0.4248F));

		PartDefinition cube_r475 = bone3.addOrReplaceChild("cube_r475", CubeListBuilder.create().texOffs(107, 9).mirror().addBox(-0.5F, -1.05F, -0.3F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.098F)).mirror(false), PartPose.offsetAndRotation(-0.3851F, 0.2797F, -1.9947F, -1.0087F, -0.1714F, 0.4248F));

		return LayerDefinition.create(meshdefinition, 123, 123);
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