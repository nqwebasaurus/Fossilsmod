package fossils.fossils.client.blockentity.model.poposaurus;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

@SuppressWarnings("unused")
public class PoposaurusFossilFrameModel extends SkullModelBase {
	private final ModelPart fossil;
	private final ModelPart root;
	private final ModelPart basin;
	private final ModelPart body;
	private final ModelPart body2;
	private final ModelPart body3;
	private final ModelPart chest;
	private final ModelPart neck1;
	private final ModelPart neck2;
	private final ModelPart neck3;
	private final ModelPart neck4;
	private final ModelPart neck5;
	private final ModelPart neck6;
	private final ModelPart head1;
	private final ModelPart jaw1;
	private final ModelPart leftFace;
	private final ModelPart rightFace;
	private final ModelPart upperarm2;
	private final ModelPart lowerarm2;
	private final ModelPart hand4;
	private final ModelPart upperarm3;
	private final ModelPart lowerarm3;
	private final ModelPart hand2;
	private final ModelPart bone;
	private final ModelPart bone3;
	private final ModelPart tail1;
	private final ModelPart tail2;
	private final ModelPart tail3;
	private final ModelPart tail4;
	private final ModelPart tail;
	private final ModelPart tail5;
	private final ModelPart tail10;
	private final ModelPart tail6;
	private final ModelPart tail7;
	private final ModelPart tail8;
	private final ModelPart tail9;
	private final ModelPart tail11;
	private final ModelPart tail12;
	private final ModelPart tail13;
	private final ModelPart tail14;
	private final ModelPart tail15;
	private final ModelPart tail16;
	private final ModelPart upperleg1;
	private final ModelPart lowerleg1;
	private final ModelPart feet1;
	private final ModelPart toes1;
	private final ModelPart upperleg2;
	private final ModelPart lowerleg2;
	private final ModelPart feet2;
	private final ModelPart toes2;
	private final ModelPart bone2;
	private final ModelPart bone4;

	public PoposaurusFossilFrameModel(ModelPart root) {
		this.fossil = root.getChild("fossil");
		this.root = this.fossil.getChild("root");
		this.basin = this.root.getChild("basin");
		this.body = this.basin.getChild("body");
		this.body2 = this.body.getChild("body2");
		this.body3 = this.body2.getChild("body3");
		this.chest = this.body3.getChild("chest");
		this.neck1 = this.chest.getChild("neck1");
		this.neck2 = this.neck1.getChild("neck2");
		this.neck3 = this.neck2.getChild("neck3");
		this.neck4 = this.neck3.getChild("neck4");
		this.neck5 = this.neck4.getChild("neck5");
		this.neck6 = this.neck5.getChild("neck6");
		this.head1 = this.neck6.getChild("head1");
		this.jaw1 = this.head1.getChild("jaw1");
		this.leftFace = this.head1.getChild("leftFace");
		this.rightFace = this.head1.getChild("rightFace");
		this.upperarm2 = this.chest.getChild("upperarm2");
		this.lowerarm2 = this.upperarm2.getChild("lowerarm2");
		this.hand4 = this.lowerarm2.getChild("hand4");
		this.upperarm3 = this.chest.getChild("upperarm3");
		this.lowerarm3 = this.upperarm3.getChild("lowerarm3");
		this.hand2 = this.lowerarm3.getChild("hand2");
		this.bone = this.chest.getChild("bone");
		this.bone3 = this.chest.getChild("bone3");
		this.tail1 = this.basin.getChild("tail1");
		this.tail2 = this.tail1.getChild("tail2");
		this.tail3 = this.tail2.getChild("tail3");
		this.tail4 = this.tail3.getChild("tail4");
		this.tail = this.tail4.getChild("tail");
		this.tail5 = this.tail.getChild("tail5");
		this.tail10 = this.tail5.getChild("tail10");
		this.tail6 = this.tail10.getChild("tail6");
		this.tail7 = this.tail6.getChild("tail7");
		this.tail8 = this.tail7.getChild("tail8");
		this.tail9 = this.tail8.getChild("tail9");
		this.tail11 = this.tail9.getChild("tail11");
		this.tail12 = this.tail11.getChild("tail12");
		this.tail13 = this.tail12.getChild("tail13");
		this.tail14 = this.tail13.getChild("tail14");
		this.tail15 = this.tail14.getChild("tail15");
		this.tail16 = this.tail15.getChild("tail16");
		this.upperleg1 = this.basin.getChild("upperleg1");
		this.lowerleg1 = this.upperleg1.getChild("lowerleg1");
		this.feet1 = this.lowerleg1.getChild("feet1");
		this.toes1 = this.feet1.getChild("toes1");
		this.upperleg2 = this.basin.getChild("upperleg2");
		this.lowerleg2 = this.upperleg2.getChild("lowerleg2");
		this.feet2 = this.lowerleg2.getChild("feet2");
		this.toes2 = this.feet2.getChild("toes2");
		this.bone2 = this.basin.getChild("bone2");
		this.bone4 = this.basin.getChild("bone4");
	}

	public static LayerDefinition createBodyLayer() {
		MeshDefinition meshdefinition = new MeshDefinition();
		PartDefinition partdefinition = meshdefinition.getRoot();

		PartDefinition fossil = partdefinition.addOrReplaceChild("fossil", CubeListBuilder.create().texOffs(1, 1).addBox(-0.3F, -28.0F, 4.0F, 1.0F, 28.0F, 1.0F, new CubeDeformation(-0.16F)), PartPose.offset(0.0F, 24.0F, 0.0F));

		PartDefinition cube_r1 = fossil.addOrReplaceChild("cube_r1", CubeListBuilder.create().texOffs(1, 1).addBox(-2.25F, -4.7F, -0.5F, 1.0F, 9.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-2.7F, -21.25F, -23.0F, -0.1745F, 0.0F, -1.5708F));

		PartDefinition cube_r2 = fossil.addOrReplaceChild("cube_r2", CubeListBuilder.create().texOffs(1, 1).addBox(-0.5F, -3.75F, -0.5F, 1.0F, 25.0F, 1.0F, new CubeDeformation(-0.16F)), PartPose.offsetAndRotation(-2.7F, -21.25F, -23.0F, 0.0F, 0.1745F, 0.0F));

		PartDefinition cube_r3 = fossil.addOrReplaceChild("cube_r3", CubeListBuilder.create().texOffs(1, 1).addBox(-0.5F, -4.0F, -0.5F, 1.0F, 8.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.5F, -27.0F, 4.5F, 0.0F, 0.0F, -1.7017F));

		PartDefinition root = fossil.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, -17.4F, 9.0F));

		PartDefinition basin = root.addOrReplaceChild("basin", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.2F, -12.2671F, -5.5549F, 0.0649F, 0.0085F, -0.1306F));

		PartDefinition cube_r4 = basin.addOrReplaceChild("cube_r4", CubeListBuilder.create().texOffs(0, 13).addBox(0.125F, 0.9256F, 0.7952F, 1.0F, 2.0F, 9.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.5F, -0.6107F, -3.9205F, -0.0873F, 0.0F, 0.0F));

		PartDefinition body = basin.addOrReplaceChild("body", CubeListBuilder.create().texOffs(27, 0).addBox(-0.3F, 0.7312F, -8.0794F, 1.0F, 2.0F, 8.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -0.313F, -2.7736F, -0.0088F, 0.1313F, 0.0425F));

		PartDefinition body2 = body.addOrReplaceChild("body2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.6F, -0.2338F, -8.0517F, 0.0824F, -0.047F, 0.0397F));

		PartDefinition cube_r5 = body2.addOrReplaceChild("cube_r5", CubeListBuilder.create().texOffs(50, 17).addBox(-0.5F, -1.0F, 6.55F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(44, 11).addBox(-0.5F, -1.0F, -0.15F, 1.0F, 2.0F, 7.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.45F, 1.9625F, -7.3409F, 0.0F, 0.0131F, 0.0F));

		PartDefinition body3 = body2.addOrReplaceChild("body3", CubeListBuilder.create().texOffs(55, 57).addBox(-0.9F, 0.4626F, -5.1909F, 1.0F, 2.0F, 5.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, 0.4916F, -7.045F, 0.0804F, 0.04F, 0.047F));

		PartDefinition chest = body3.addOrReplaceChild("chest", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.5F, -0.4151F, -4.9463F, -0.0785F, 0.0F, 0.0F));

		PartDefinition cube_r6 = chest.addOrReplaceChild("cube_r6", CubeListBuilder.create().texOffs(59, 53).addBox(-0.5F, -1.0F, -5.35F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.153F))
				.texOffs(55, 49).addBox(-0.5F, -1.0F, -4.75F, 1.0F, 2.0F, 5.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.1F, 1.887F, 0.0084F, 0.0524F, 0.0F, 0.0F));

		PartDefinition neck1 = chest.addOrReplaceChild("neck1", CubeListBuilder.create().texOffs(85, 24).addBox(-0.4F, 0.0179F, -2.8908F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, 1.1516F, -4.9135F, -0.0201F, 0.0872F, -0.0018F));

		PartDefinition neck2 = neck1.addOrReplaceChild("neck2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.0838F, -2.858F, -0.4368F, 0.0774F, -0.0403F));

		PartDefinition cube_r7 = neck2.addOrReplaceChild("cube_r7", CubeListBuilder.create().texOffs(14, 77).addBox(0.1F, 0.55F, 6.375F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(11, 74).addBox(0.1F, 0.55F, 2.675F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.5F, 0.7561F, -6.8926F, 0.2094F, 0.0F, 0.0F));

		PartDefinition neck3 = neck2.addOrReplaceChild("neck3", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.519F, 0.613F, -3.7246F, -0.0112F, 0.1737F, -0.0171F));

		PartDefinition cube_r8 = neck3.addOrReplaceChild("cube_r8", CubeListBuilder.create().texOffs(74, 9).addBox(0.1F, -0.3F, -0.5F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, 0.8012F, -3.3445F, 0.1222F, 0.0F, 0.0F));

		PartDefinition neck4 = neck3.addOrReplaceChild("neck4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0445F, 0.8025F, -3.5178F, -0.1335F, 0.3169F, 0.0153F));

		PartDefinition cube_r9 = neck4.addOrReplaceChild("cube_r9", CubeListBuilder.create().texOffs(87, 39).addBox(-0.5F, -0.8F, 2.6F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(85, 37).addBox(-0.5F, -0.8F, -0.1F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.4535F, 0.9856F, -3.1577F, 0.144F, 0.0304F, 0.0033F));

		PartDefinition neck5 = neck4.addOrReplaceChild("neck5", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0487F, -0.6549F, -2.8931F, -0.0215F, 0.1366F, 0.1701F));

		PartDefinition cube_r10 = neck5.addOrReplaceChild("cube_r10", CubeListBuilder.create().texOffs(12, 104).addBox(0.1F, -0.275F, 1.425F, 1.0F, 1.0F, 2.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, 1.4012F, -3.3445F, 0.1222F, 0.0F, 0.0F));

		PartDefinition neck6 = neck5.addOrReplaceChild("neck6", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 0.3574F, -1.9461F, 0.2608F, 0.0F, 0.0F));

		PartDefinition cube_r11 = neck6.addOrReplaceChild("cube_r11", CubeListBuilder.create().texOffs(71, 86).addBox(0.1F, -0.3F, 0.5F, 1.0F, 1.0F, 3.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, 1.3012F, -3.3445F, 0.1222F, 0.0F, 0.0F));

		PartDefinition head1 = neck6.addOrReplaceChild("head1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.52F, 0.6697F, -3.5096F, 0.3483F, 0.1185F, -0.1285F));

		PartDefinition jaw1 = head1.addOrReplaceChild("jaw1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 2.7634F, 2.1103F, 0.7418F, 0.0F, 0.0F));

		PartDefinition leftFace = head1.addOrReplaceChild("leftFace", CubeListBuilder.create(), PartPose.offsetAndRotation(0.441F, 1.1138F, 0.0088F, 0.0F, -0.0742F, 0.0F));

		PartDefinition rightFace = head1.addOrReplaceChild("rightFace", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.281F, 1.1138F, 0.0088F, 0.0F, 0.0742F, 0.0F));

		PartDefinition upperarm2 = chest.addOrReplaceChild("upperarm2", CubeListBuilder.create(), PartPose.offsetAndRotation(4.0638F, 7.2697F, -5.2509F, 0.1504F, 0.243F, -0.0479F));

		PartDefinition lowerarm2 = upperarm2.addOrReplaceChild("lowerarm2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0585F, 4.7259F, 3.8764F, -1.1681F, 0.1456F, 0.013F));

		PartDefinition hand4 = lowerarm2.addOrReplaceChild("hand4", CubeListBuilder.create(), PartPose.offsetAndRotation(0.4932F, 7.4756F, -0.6387F, -0.1909F, -0.0699F, 0.2937F));

		PartDefinition upperarm3 = chest.addOrReplaceChild("upperarm3", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.8638F, 7.2697F, -5.2509F, 0.7613F, -0.243F, 0.0479F));

		PartDefinition lowerarm3 = upperarm3.addOrReplaceChild("lowerarm3", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.0585F, 4.7259F, 3.8764F, -0.5093F, -0.238F, -0.2626F));

		PartDefinition hand2 = lowerarm3.addOrReplaceChild("hand2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.4932F, 7.4756F, -0.6387F, -0.2781F, 0.0699F, -0.2937F));

		PartDefinition bone = chest.addOrReplaceChild("bone", CubeListBuilder.create(), PartPose.offsetAndRotation(3.7073F, 3.9758F, -2.7646F, 0.0F, -0.1309F, 0.0F));

		PartDefinition bone3 = chest.addOrReplaceChild("bone3", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.5073F, 3.9758F, -2.7646F, 0.0F, 0.1309F, 0.0F));

		PartDefinition tail1 = basin.addOrReplaceChild("tail1", CubeListBuilder.create().texOffs(0, 25).addBox(0.15F, 0.0479F, -0.5335F, 1.0F, 2.0F, 8.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.5F, 1.1873F, 6.0008F, -0.1155F, 0.0818F, -0.0532F));

		PartDefinition tail2 = tail1.addOrReplaceChild("tail2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, -0.0351F, 7.8889F, -0.0304F, 0.0872F, -0.0026F));

		PartDefinition cube_r12 = tail2.addOrReplaceChild("cube_r12", CubeListBuilder.create().texOffs(7, 43).addBox(-0.5F, -1.9F, 8.15F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(7, 43).addBox(-0.5F, -1.9F, 7.45F, 1.0F, 2.0F, 1.0F, new CubeDeformation(-0.15F))
				.texOffs(0, 36).addBox(-0.5F, -1.9F, -0.25F, 1.0F, 2.0F, 8.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.7F, 1.9899F, -0.441F, 0.0218F, 0.0F, 0.0F));

		PartDefinition tail3 = tail2.addOrReplaceChild("tail3", CubeListBuilder.create().texOffs(19, 42).addBox(0.2F, 0.1797F, 0.0283F, 1.0F, 1.0F, 8.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -0.2772F, 8.004F, -0.0379F, 0.1308F, -0.0049F));

		PartDefinition tail4 = tail3.addOrReplaceChild("tail4", CubeListBuilder.create().texOffs(0, 55).addBox(0.175F, 0.2668F, 0.1143F, 1.0F, 1.0F, 6.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0F, -0.067F, 7.6106F, 0.0562F, 0.0871F, 0.0049F));

		PartDefinition tail = tail4.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(68, 44).addBox(-0.5F, -0.2008F, -0.2951F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.15F))
				.texOffs(72, 48).addBox(-0.5F, -0.2008F, 4.4049F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.7F, 0.4676F, 6.0344F, 0.0704F, 0.1306F, 0.0092F));

		PartDefinition tail5 = tail.addOrReplaceChild("tail5", CubeListBuilder.create().texOffs(28, 60).addBox(0.25F, 0.3168F, 0.1143F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.6881F, -0.508F, 4.7875F, -0.0433F, -0.1597F, -0.0106F));

		PartDefinition tail10 = tail5.addOrReplaceChild("tail10", CubeListBuilder.create().texOffs(41, 60).addBox(0.125F, -0.275F, -0.3F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.15F))
				.texOffs(45, 64).addBox(0.125F, -0.275F, 4.4F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.1163F, 0.5744F, 4.9156F, 0.0616F, -0.1307F, -0.008F));

		PartDefinition tail6 = tail10.addOrReplaceChild("tail6", CubeListBuilder.create().texOffs(61, 10).addBox(0.225F, 0.2918F, 0.0643F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(-0.0869F, -0.5331F, 4.7836F, 0.1395F, -0.0864F, -0.0121F));

		PartDefinition tail7 = tail6.addOrReplaceChild("tail7", CubeListBuilder.create().texOffs(61, 23).addBox(0.2F, -0.3332F, -0.3607F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.15F))
				.texOffs(65, 27).addBox(0.2F, -0.3332F, 4.3393F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0131F, 0.6069F, 4.9011F, 0.0704F, -0.1306F, -0.0092F));

		PartDefinition tail8 = tail7.addOrReplaceChild("tail8", CubeListBuilder.create().texOffs(61, 30).addBox(0.225F, 0.6668F, 0.0643F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0541F, -1.0043F, 4.756F, -0.0179F, -0.2181F, 0.0039F));

		PartDefinition tail9 = tail8.addOrReplaceChild("tail9", CubeListBuilder.create().texOffs(15, 60).addBox(0.2F, 0.6668F, -0.1607F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0391F, -0.0155F, 4.779F, -0.0709F, -0.1741F, 0.0123F));

		PartDefinition tail11 = tail9.addOrReplaceChild("tail11", CubeListBuilder.create().texOffs(61, 37).addBox(0.175F, 0.6668F, -0.3607F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.15F))
				.texOffs(65, 41).addBox(0.175F, 0.6668F, 4.3393F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0228F, -0.0121F, 4.8269F, -0.0704F, -0.1306F, 0.0092F));

		PartDefinition tail12 = tail11.addOrReplaceChild("tail12", CubeListBuilder.create().texOffs(0, 63).addBox(0.2F, 0.6668F, 0.0393F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0196F, -0.0104F, 4.8516F, -0.0704F, -0.1306F, 0.0092F));

		PartDefinition tail13 = tail12.addOrReplaceChild("tail13", CubeListBuilder.create().texOffs(65, 0).addBox(0.2F, 0.6668F, -0.0857F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0228F, -0.0226F, 4.828F, -0.132F, -0.1298F, 0.0172F));

		PartDefinition tail14 = tail13.addOrReplaceChild("tail14", CubeListBuilder.create().texOffs(54, 65).addBox(0.175F, 0.6668F, -0.2107F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.15F))
				.texOffs(58, 69).addBox(0.175F, 0.6668F, 4.2893F, 1.0F, 1.0F, 1.0F, new CubeDeformation(-0.153F)), PartPose.offsetAndRotation(0.0487F, -0.0325F, 4.7827F, -0.1519F, -0.2157F, 0.0328F));

		PartDefinition tail15 = tail14.addOrReplaceChild("tail15", CubeListBuilder.create().texOffs(13, 67).addBox(0.2F, 0.6668F, 0.0393F, 1.0F, 1.0F, 5.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0541F, -0.0255F, 4.7573F, -0.1072F, -0.217F, 0.0232F));

		PartDefinition tail16 = tail15.addOrReplaceChild("tail16", CubeListBuilder.create().texOffs(74, 23).addBox(0.2F, 0.6668F, -0.1107F, 1.0F, 1.0F, 4.0F, new CubeDeformation(-0.15F)), PartPose.offsetAndRotation(0.0541F, -0.0319F, 4.758F, -0.134F, -0.2163F, 0.0289F));

		PartDefinition upperleg1 = basin.addOrReplaceChild("upperleg1", CubeListBuilder.create(), PartPose.offsetAndRotation(3.4F, 2.7538F, 0.5144F, -1.0943F, -0.0603F, 0.1163F));

		PartDefinition lowerleg1 = upperleg1.addOrReplaceChild("lowerleg1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.1F, 13.23F, -1.5488F, 1.1868F, 0.0F, 0.0F));

		PartDefinition feet1 = lowerleg1.addOrReplaceChild("feet1", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.1F, 12.2904F, 1.2265F, -1.1435F, 0.0F, 0.0F));

		PartDefinition toes1 = feet1.addOrReplaceChild("toes1", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 6.0348F, 1.387F, 1.3546F, 0.0F, 0.0F));

		PartDefinition upperleg2 = basin.addOrReplaceChild("upperleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(-3.0F, 2.7538F, 0.5144F, 0.0001F, 0.0038F, 0.0435F));

		PartDefinition lowerleg2 = upperleg2.addOrReplaceChild("lowerleg2", CubeListBuilder.create(), PartPose.offsetAndRotation(-0.1F, 13.23F, -1.5488F, 0.7906F, -0.0753F, 0.106F));

		PartDefinition feet2 = lowerleg2.addOrReplaceChild("feet2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.1F, 12.2904F, 1.2265F, -1.0564F, 0.005F, 0.0012F));

		PartDefinition toes2 = feet2.addOrReplaceChild("toes2", CubeListBuilder.create(), PartPose.offsetAndRotation(0.0F, 6.0348F, 1.387F, 0.2201F, 0.0F, 0.0F));

		PartDefinition bone2 = basin.addOrReplaceChild("bone2", CubeListBuilder.create(), PartPose.offsetAndRotation(2.4628F, 2.271F, 0.0452F, 0.0F, -0.0087F, 0.0524F));

		PartDefinition bone4 = basin.addOrReplaceChild("bone4", CubeListBuilder.create(), PartPose.offsetAndRotation(-2.0628F, 2.271F, 0.0452F, 0.0F, 0.0087F, -0.0524F));

		return LayerDefinition.create(meshdefinition, 135, 135);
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