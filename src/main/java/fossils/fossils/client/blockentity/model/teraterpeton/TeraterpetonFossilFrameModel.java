package fossils.fossils.client.blockentity.model.teraterpeton;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class TeraterpetonFossilFrameModel extends SkullModelBase {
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

	public TeraterpetonFossilFrameModel(ModelPart root) {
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

		PartDefinition fossil = partdefinition.addOrReplaceChild("fossil", CubeListBuilder.create().texOffs(1, 1).addBox(-0.5F, -11.9F, 9.0F, 1.0F, 12.0F, 1.0F, new CubeDeformation(-0.16F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cube_r1 = fossil.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(1, 1).addBox(-1.6F, -3.0F, -0.5F, 1.0F, 6.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-4.9F, -9.9F, -12.6F, -0.3491F, 0.0F, -1.5708F));

		PartDefinition cube_r2 = fossil.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(1, 1).addBox(-0.6F, -1.1F, -0.5F, 1.0F, 11.0F, 1.0F, new CubeDeformation(-0.16F)), PartPose.offsetAndRotation(-4.9F, -9.9F, -12.6F, 0.0F, 0.3491F, 0.0F));

		PartDefinition cube_r3 = fossil.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(1, 1).addBox(-1.0F, -2.5F, -0.5F, 1.0F, 5.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -11.0F, 9.5F, 0.0F, 0.0F, -1.5708F));

		PartDefinition root = fossil.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

		PartDefinition Hips = root.addOrReplaceChild("Hips", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -12.2F, 7.7F, 0.0448F, 0.0F, 0.0F));

		PartDefinition cube_r4 = Hips.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(28, 20).addBox(0.8842F, -0.275F, 2.975F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-1.3842F, 0.4091F, -2.9063F, -0.0524F, 0.0F, 0.0F));

		PartDefinition leftArm5 = Hips.addOrReplaceChild("leftArm5", CubeListBuilder.create(), PartPose.offsetAndRotation(2.5243F, 1.7822F, 1.8391F, -0.6657F, 0.6869F, 0.3967F));

		PartDefinition leftArm6 = leftArm5.addOrReplaceChild("leftArm6", CubeListBuilder.create(), PartPose.offsetAndRotation(7.4376F, 0.5052F, 0.1082F, -1.7626F, -0.9729F, 1.9679F));

		PartDefinition leftArm7 = leftArm6.addOrReplaceChild("leftArm7", CubeListBuilder.create(), PartPose.offsetAndRotation(5.8529F, -0.802F, -3.0034F, 0.0418F, 0.1134F, 0.0001F));

		PartDefinition leftArm8 = leftArm7.addOrReplaceChild("leftArm8", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4568F, 1.0F, -1.1652F, 0.0F, 0.4538F, 0.0F));

		PartDefinition leftArm9 = leftArm8.addOrReplaceChild("leftArm9", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, -2.0F));

		PartDefinition rightArm5 = Hips.addOrReplaceChild("rightArm5", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.5243F, 1.7822F, 1.8391F, -0.6657F, -0.6869F, -0.3967F));

		PartDefinition rightArm6 = rightArm5.addOrReplaceChild("rightArm6", CubeListBuilder.create(), PartPose.offsetAndRotation(-7.4376F, 0.5052F, 0.1082F, -2.1775F, 0.833F, -2.4905F));

		PartDefinition rightArm7 = rightArm6.addOrReplaceChild("rightArm7", CubeListBuilder.create(), PartPose.offsetAndRotation(-5.8529F, -0.802F, -3.0034F, 0.0418F, -0.1134F, -0.0001F));

		PartDefinition rightArm8 = rightArm7.addOrReplaceChild("rightArm8", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4568F, 1.0F, -1.1652F, 0.0F, -0.5847F, 0.0F));

		PartDefinition rightArm9 = rightArm8.addOrReplaceChild("rightArm9", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0F, -2.0F, 0.0F, -0.2618F, 0.0F));

		PartDefinition Belly = Hips.addOrReplaceChild("Belly", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.4184F, 0.1166F, -0.1029F, 0.0F, 0.0F));

		PartDefinition cube_r5 = Belly.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(17, 20).addBox(0.8842F, -0.275F, 6.075F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-1.3842F, -0.0166F, -9.7734F, -0.0175F, 0.0F, 0.0F));

		PartDefinition body2 = Belly.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0158F, -0.4916F, -3.9234F, 0.0438F, 0.0872F, 0.0038F));

		PartDefinition cube_r6 = body2.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(35, 33).addBox(0.8842F, -0.25F, 3.35F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(33, 31).addBox(0.8842F, -0.25F, 0.65F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-1.4F, 0.5F, -3.8F, -0.0175F, 0.0F, 0.0F));

		PartDefinition Bodyfront = body2.addOrReplaceChild("Bodyfront", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.2762F, -2.8535F, -0.0589F, 0.0871F, -0.0051F));

		PartDefinition cube_r7 = Bodyfront.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(34, 6).addBox(0.8842F, -0.3237F, 6.9609F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-1.4F, 1.1669F, -9.8572F, 0.0873F, 0.0F, 0.0F));

		PartDefinition Bodyfront2 = Bodyfront.addOrReplaceChild("Bodyfront2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.4446F, -2.9869F, 0.035F, 0.0872F, 0.0031F));

		PartDefinition cube_r8 = Bodyfront2.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(25, 29).addBox(0.8592F, -0.3237F, 10.2859F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(22, 26).addBox(0.8592F, -0.3237F, 6.5859F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-1.4F, 1.9669F, -10.8572F, 0.0873F, 0.0F, 0.0F));

		PartDefinition Bodyfront3 = Bodyfront2.addOrReplaceChild("Bodyfront3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.35F, -4.0F, 0.0F, 0.1745F, 0.0F));

		PartDefinition cube_r9 = Bodyfront3.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(0, 27).addBox(0.8842F, -0.3237F, 6.9609F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-1.4F, 1.9669F, -10.8572F, 0.0873F, 0.0F, 0.0F));

		PartDefinition chest = Bodyfront3.addOrReplaceChild("chest", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.78F, -3.9084F, 0.0175F, 0.0F, 0.0F));

		PartDefinition cube_r10 = chest.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(3, 24).addBox(0.8842F, -0.742F, -0.5709F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F))
				.texOffs(0, 21).addBox(0.8842F, -0.742F, -4.0209F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-1.4F, 1.0F, -0.1F, 0.0873F, 0.0F, 0.0F));

		PartDefinition bone3 = chest.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offset(3.3842F, 4.1381F, -5.9865F));

		PartDefinition bone4 = bone3.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offset(-0.6F, -0.9889F, 2.0948F));

		PartDefinition bone5 = bone3.addOrReplaceChild("bone5", CubeListBuilder.create(), PartPose.offset(-6.2F, -0.9889F, 2.0948F));

		PartDefinition leftArm2 = bone3.addOrReplaceChild("leftArm2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.6525F, -1.2127F, 2.1819F, -0.2991F, -0.9634F, 0.95F));

		PartDefinition leftArm = leftArm2.addOrReplaceChild("leftArm", CubeListBuilder.create(), PartPose.offsetAndRotation(6.2638F, -0.0443F, -2.2783F, 0.5868F, 0.1076F, 0.7495F));

		PartDefinition leftArm3 = leftArm.addOrReplaceChild("leftArm3", CubeListBuilder.create(), PartPose.offsetAndRotation(3.9262F, 0.5543F, -2.2713F, 0.0F, 0.2618F, 0.0F));

		PartDefinition leftArm11 = leftArm3.addOrReplaceChild("leftArm11", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2299F, 0.4148F, -0.9324F, -0.0436F, 0.0873F, 0.0F));

		PartDefinition leftArm12 = leftArm11.addOrReplaceChild("leftArm12", CubeListBuilder.create(), PartPose.offset(0.0F, -0.5F, -2.0F));

		PartDefinition leftArm4 = leftArm3.addOrReplaceChild("leftArm4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.2625F, -1.5833F, -0.8477F, -0.5672F, 0.0873F, 0.0F));

		PartDefinition rightArm2 = bone3.addOrReplaceChild("rightArm2", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.1475F, -1.2127F, 2.1819F, -0.3581F, 0.6739F, -1.0066F));

		PartDefinition rightArm = rightArm2.addOrReplaceChild("rightArm", CubeListBuilder.create(), PartPose.offsetAndRotation(-6.2638F, -0.0443F, -2.2783F, 0.8241F, -0.7226F, -1.2987F));

		PartDefinition rightArm3 = rightArm.addOrReplaceChild("rightArm3", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.9262F, 0.5543F, -2.2713F, 0.0F, 0.9599F, 0.0F));

		PartDefinition rightArm11 = rightArm3.addOrReplaceChild("rightArm11", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.2299F, 0.4148F, -0.9324F, -0.0436F, -0.0873F, 0.0F));

		PartDefinition rightArm12 = rightArm11.addOrReplaceChild("rightArm12", CubeListBuilder.create(), PartPose.offset(0.0F, -0.5F, -2.0F));

		PartDefinition rightArm4 = rightArm3.addOrReplaceChild("rightArm4", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.2625F, -1.5833F, -0.8477F, -0.5672F, -0.0873F, 0.0F));

		PartDefinition Neck2 = chest.addOrReplaceChild("Neck2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.9288F, -3.9716F, -0.0567F, 0.0871F, -0.0049F));

		PartDefinition cube_r11 = Neck2.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(53, 28).addBox(0.8842F, -0.3375F, 2.2526F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-1.4F, 0.4906F, -4.0119F, 0.1222F, 0.0F, 0.0F));

		PartDefinition neck3 = Neck2.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.779F, -2.1063F, 0.1314F, 0.0865F, 0.0114F));

		PartDefinition cube_r12 = neck3.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(60, 0).addBox(0.8592F, -0.3572F, 3.8512F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F))
				.texOffs(59, 0).addBox(0.8592F, -0.3572F, 2.1512F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-1.4F, 1.2F, -4.3F, 0.0349F, 0.0F, 0.0F));

		PartDefinition neck = neck3.addOrReplaceChild("neck", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4842F, 0.0999F, -2.0021F, 0.1072F, 0.217F, 0.0232F));

		PartDefinition cube_r13 = neck.addOrReplaceChild("cube_r13", CubeListBuilder.create().texOffs(19, 55).addBox(0.8842F, -0.3572F, 0.3512F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-1.8842F, 1.1001F, -2.2979F, 0.0349F, 0.0F, 0.0F));

		PartDefinition neck4 = neck.addOrReplaceChild("neck4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.075F, -1.975F, 0.0873F, 0.0F, 0.0F));

		PartDefinition cube_r14 = neck4.addOrReplaceChild("cube_r14", CubeListBuilder.create().texOffs(46, 55).addBox(0.8842F, -0.3572F, 0.5512F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-1.8842F, 1.1001F, -2.2979F, 0.0349F, 0.0F, 0.0F));

		PartDefinition Head = neck4.addOrReplaceChild("Head", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.565F, -0.2945F, 0.1529F, 0.2779F, 0.0F, 0.0F));

		PartDefinition leftFace = Head.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offset(2.229F, -1.5413F, -2.1664F));

		PartDefinition rightFace = Head.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offset(-2.0991F, -1.5413F, -2.1664F));

		PartDefinition Lowerjaw = Head.addOrReplaceChild("Lowerjaw", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 1.2633F, -1.8875F, 0.1047F, 0.0F, 0.0F));

		PartDefinition Tail1 = Hips.addOrReplaceChild("Tail1", CubeListBuilder.create().texOffs(11, 26).addBox(-0.5158F, 0.0274F, -0.2656F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F))
				.texOffs(14, 29).addBox(-0.5158F, 0.0274F, 3.1344F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(0.0158F, 0.4841F, 4.0187F, -0.2143F, -0.129F, 0.0222F));

		PartDefinition Tail4 = Tail1.addOrReplaceChild("Tail4", CubeListBuilder.create().texOffs(42, 24).addBox(-0.5158F, 0.3289F, -0.0246F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -0.3226F, 3.8847F, -0.2053F, -0.2167F, 0.0255F));

		PartDefinition Tail5 = Tail4.addOrReplaceChild("Tail5", CubeListBuilder.create().texOffs(18, 37).addBox(-0.5408F, 0.2297F, -0.357F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F))
				.texOffs(20, 39).addBox(-0.5408F, 0.2297F, 2.343F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, 0.1039F, 2.9754F, -0.0262F, -0.1745F, 0.0046F));

		PartDefinition Tail6 = Tail5.addOrReplaceChild("Tail6", CubeListBuilder.create().texOffs(53, 32).addBox(-0.4658F, 0.6531F, 0.1253F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -0.4453F, 2.943F, -0.1119F, -0.2168F, 0.0242F));

		PartDefinition Tail7 = Tail6.addOrReplaceChild("Tail7", CubeListBuilder.create().texOffs(53, 36).addBox(-0.5158F, 0.6491F, -0.1932F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -0.0006F, 2.0011F, -0.04F, -0.1744F, 0.0069F));

		PartDefinition Tail8 = Tail7.addOrReplaceChild("Tail8", CubeListBuilder.create().texOffs(33, 36).addBox(-0.5158F, 0.6787F, -0.3258F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -0.0058F, 1.9053F, -0.1278F, -0.1298F, 0.0166F));

		PartDefinition bone2 = Hips.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offset(1.5F, 5.1529F, 2.7181F));

		PartDefinition bone6 = Hips.addOrReplaceChild("bone6", CubeListBuilder.create(), PartPose.offset(-1.5F, 5.1529F, 2.7181F));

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