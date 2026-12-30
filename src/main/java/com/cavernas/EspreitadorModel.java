package com.cavernas;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class EspreitadorModel<T extends Espreitador> extends HierarchicalModel<T> {
    private final ModelPart root, quadril, barriga, peito, pescoco, cabeca, queixo;
    private final ModelPart[] ombro = new ModelPart[2], cotovelo = new ModelPart[2], perna = new ModelPart[2], joelho = new ModelPart[2], pe = new ModelPart[2];

    public EspreitadorModel(ModelPart root) {
        this.root = root;
        quadril = root.getChild("quadril"); barriga = quadril.getChild("barriga"); peito = barriga.getChild("peito");
        pescoco = peito.getChild("pescoco"); cabeca = pescoco.getChild("cabeca"); queixo = cabeca.getChild("queixo");
        String[] l = {"E", "D"};
        for (int i = 0; i < 2; i++) {
            ombro[i] = peito.getChild("ombro" + l[i]); cotovelo[i] = ombro[i].getChild("cotovelo" + l[i]);
            perna[i] = quadril.getChild("perna" + l[i]); joelho[i] = perna[i].getChild("joelho" + l[i]); pe[i] = joelho[i].getChild("pe" + l[i]);
        }
    }

    public static LayerDefinition criarPai() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition raiz = mesh.getRoot();
        PartDefinition p1 = raiz.addOrReplaceChild("quadril", CubeListBuilder.create().texOffs(0,0).addBox(-4.000F,-1.500F,-2.500F,8.000F,3.000F,5.000F), PartPose.offsetAndRotation(0.000F,12.200F,0.000F,0.000F,0.000F,0.000F));
        PartDefinition p2 = p1.addOrReplaceChild("barriga", CubeListBuilder.create().texOffs(27,0).addBox(-3.500F,-4.500F,-2.250F,7.000F,5.000F,4.500F).texOffs(51,0).addBox(-2.700F,-1.600F,-2.800F,5.400F,1.200F,0.600F).texOffs(64,0).addBox(-2.700F,-3.400F,-2.800F,5.400F,1.200F,0.600F), PartPose.offsetAndRotation(0.000F,-1.000F,0.000F,0.250F,0.000F,0.000F));
        PartDefinition p3 = p2.addOrReplaceChild("peito", CubeListBuilder.create().texOffs(77,0).addBox(-6.000F,-8.000F,-3.500F,12.000F,8.000F,7.000F).texOffs(116,0).addBox(-6.300F,-9.000F,-3.700F,5.000F,4.000F,8.000F).texOffs(143,0).addBox(1.300F,-9.000F,-3.700F,5.000F,4.000F,8.000F).texOffs(170,0).addBox(-1.200F,-5.200F,-4.100F,2.400F,2.400F,0.800F).texOffs(178,0).addBox(-0.350F,-3.000F,-3.850F,0.700F,3.000F,0.400F).texOffs(182,0).addBox(-0.350F,-7.600F,-3.850F,0.700F,2.400F,0.400F).texOffs(186,0).addBox(-3.700F,-4.800F,-3.850F,2.600F,0.600F,0.400F).texOffs(193,0).addBox(1.100F,-4.800F,-3.850F,2.600F,0.600F,0.400F).texOffs(200,0).addBox(-4.100F,-4.600F,-3.850F,0.600F,2.000F,0.400F).texOffs(203,0).addBox(3.500F,-4.600F,-3.850F,0.600F,2.000F,0.400F), PartPose.offsetAndRotation(0.000F,-4.000F,0.000F,0.200F,0.000F,0.000F));
        PartDefinition p4 = p3.addOrReplaceChild("cristal0", CubeListBuilder.create().texOffs(206,0).addBox(-1.000F,-6.000F,-1.000F,2.000F,6.000F,2.000F).texOffs(215,0).addBox(-0.500F,-8.000F,-0.500F,1.000F,2.000F,1.000F), PartPose.offsetAndRotation(-3.000F,-8.000F,4.000F,-0.500F,0.000F,0.300F));
        PartDefinition p5 = p3.addOrReplaceChild("cristal1", CubeListBuilder.create().texOffs(220,0).addBox(-1.250F,-8.000F,-1.250F,2.500F,8.000F,2.500F).texOffs(231,0).addBox(-0.625F,-10.500F,-0.625F,1.250F,2.500F,1.250F), PartPose.offsetAndRotation(1.000F,-7.000F,5.000F,-0.800F,0.000F,-0.150F));
        PartDefinition p6 = p3.addOrReplaceChild("cristal2", CubeListBuilder.create().texOffs(237,0).addBox(-1.000F,-5.000F,-1.000F,2.000F,5.000F,2.000F).texOffs(246,0).addBox(-0.500F,-7.000F,-0.500F,1.000F,2.000F,1.000F), PartPose.offsetAndRotation(4.000F,-6.000F,4.000F,-0.600F,0.000F,-0.400F));
        PartDefinition p7 = p3.addOrReplaceChild("cristal3", CubeListBuilder.create().texOffs(0,16).addBox(-0.800F,-4.000F,-0.800F,1.600F,4.000F,1.600F).texOffs(8,16).addBox(-0.400F,-5.600F,-0.400F,0.800F,1.600F,0.800F), PartPose.offsetAndRotation(-2.000F,-3.000F,4.000F,-1.000F,0.000F,0.200F));
        PartDefinition p8 = p3.addOrReplaceChild("cristal4", CubeListBuilder.create().texOffs(13,16).addBox(-0.700F,-3.000F,-0.700F,1.400F,3.000F,1.400F).texOffs(20,16).addBox(-0.350F,-4.400F,-0.350F,0.700F,1.400F,0.700F), PartPose.offsetAndRotation(3.000F,-2.000F,4.000F,-1.100F,0.000F,-0.300F));
        PartDefinition p9 = p3.addOrReplaceChild("pescoco", CubeListBuilder.create().texOffs(24,16).addBox(-2.000F,-3.000F,-3.000F,4.000F,4.000F,4.000F), PartPose.offsetAndRotation(0.000F,-7.000F,-3.000F,-0.150F,0.000F,0.000F));
        PartDefinition p10 = p9.addOrReplaceChild("cabeca", CubeListBuilder.create().texOffs(41,16).addBox(-4.000F,-5.000F,-5.500F,8.000F,6.000F,7.000F).texOffs(72,16).addBox(-4.500F,-5.600F,-6.250F,9.000F,2.000F,2.500F).texOffs(96,16).addBox(-3.200F,-3.600F,-5.700F,2.400F,1.600F,0.300F).texOffs(103,16).addBox(-2.750F,-3.100F,-5.900F,1.500F,0.800F,0.300F).texOffs(108,16).addBox(0.800F,-3.600F,-5.700F,2.400F,1.600F,0.300F).texOffs(115,16).addBox(1.250F,-3.100F,-5.900F,1.500F,0.800F,0.300F).texOffs(120,16).addBox(-2.900F,0.700F,-5.400F,0.800F,1.600F,0.800F).texOffs(125,16).addBox(-1.200F,0.700F,-5.400F,0.800F,1.600F,0.800F).texOffs(130,16).addBox(0.400F,0.700F,-5.400F,0.800F,1.600F,0.800F).texOffs(135,16).addBox(2.100F,0.700F,-5.400F,0.800F,1.600F,0.800F).texOffs(140,16).addBox(-0.600F,-8.200F,-2.100F,1.200F,3.400F,1.200F).texOffs(146,16).addBox(-2.000F,-7.000F,-1.600F,0.800F,2.200F,0.800F).texOffs(151,16).addBox(1.200F,-7.000F,-1.600F,0.800F,2.200F,0.800F).texOffs(156,16).addBox(-3.600F,-1.700F,-5.850F,1.000F,0.600F,0.300F).texOffs(160,16).addBox(2.600F,-1.700F,-5.850F,1.000F,0.600F,0.300F), PartPose.offsetAndRotation(0.000F,-2.000F,-2.000F,-0.200F,0.000F,0.000F));
        PartDefinition p11 = p10.addOrReplaceChild("queixo", CubeListBuilder.create().texOffs(164,16).addBox(-3.000F,0.700F,-5.000F,6.000F,0.400F,5.000F).texOffs(187,16).addBox(-3.500F,1.000F,-5.500F,7.000F,2.000F,6.000F).texOffs(214,16).addBox(-3.200F,-0.500F,-5.400F,0.800F,1.800F,0.800F).texOffs(219,16).addBox(-2.000F,-0.500F,-5.400F,0.800F,1.800F,0.800F).texOffs(224,16).addBox(1.200F,-0.500F,-5.400F,0.800F,1.800F,0.800F).texOffs(229,16).addBox(2.400F,-0.500F,-5.400F,0.800F,1.800F,0.800F).texOffs(234,16).addBox(-3.800F,-1.800F,-5.800F,1.000F,3.200F,1.000F).texOffs(239,16).addBox(2.800F,-1.800F,-5.800F,1.000F,3.200F,1.000F), PartPose.offsetAndRotation(0.000F,1.000F,0.000F,0.080F,0.000F,0.000F));
        PartDefinition p12 = p10.addOrReplaceChild("chifreE", CubeListBuilder.create().texOffs(244,16).addBox(-0.750F,-2.500F,-0.750F,1.500F,5.000F,1.500F), PartPose.offsetAndRotation(-3.500F,-6.000F,0.000F,-0.600F,0.000F,-0.400F));
        PartDefinition p13 = p12.addOrReplaceChild("curvaE", CubeListBuilder.create().texOffs(0,30).addBox(-0.550F,-2.800F,-0.550F,1.100F,3.000F,1.100F).texOffs(6,30).addBox(-0.350F,-4.500F,-0.350F,0.700F,2.000F,0.700F), PartPose.offsetAndRotation(0.000F,-2.500F,0.000F,0.900F,0.000F,0.000F));
        PartDefinition p14 = p10.addOrReplaceChild("chifreD", CubeListBuilder.create().texOffs(10,30).addBox(-0.750F,-2.500F,-0.750F,1.500F,5.000F,1.500F), PartPose.offsetAndRotation(3.500F,-6.000F,0.000F,-0.600F,0.000F,0.400F));
        PartDefinition p15 = p14.addOrReplaceChild("curvaD", CubeListBuilder.create().texOffs(17,30).addBox(-0.550F,-2.800F,-0.550F,1.100F,3.000F,1.100F).texOffs(23,30).addBox(-0.350F,-4.500F,-0.350F,0.700F,2.000F,0.700F), PartPose.offsetAndRotation(0.000F,-2.500F,0.000F,0.900F,0.000F,0.000F));
        PartDefinition p16 = p3.addOrReplaceChild("ombroE", CubeListBuilder.create().texOffs(27,30).addBox(-2.200F,-1.750F,-2.400F,4.400F,3.500F,4.800F).texOffs(47,30).addBox(-1.500F,0.000F,-1.600F,3.000F,8.000F,3.200F).texOffs(61,30).addBox(-3.000F,-3.100F,-2.900F,5.200F,1.600F,5.800F).texOffs(84,30).addBox(-1.100F,-7.100F,-0.700F,1.400F,4.200F,1.400F).texOffs(91,30).addBox(-2.500F,-5.500F,0.500F,1.000F,2.600F,1.000F), PartPose.offsetAndRotation(-7.800F,-6.500F,0.000F,-0.450F,0.000F,0.100F));
        PartDefinition p17 = p16.addOrReplaceChild("cotoveloE", CubeListBuilder.create().texOffs(96,30).addBox(-1.300F,-1.300F,-1.400F,2.600F,2.600F,3.600F).texOffs(110,30).addBox(-2.000F,0.250F,-2.100F,4.000F,7.500F,4.200F).texOffs(128,30).addBox(-2.300F,5.300F,-2.400F,4.600F,1.400F,4.800F).texOffs(148,30).addBox(-0.500F,-0.500F,1.500F,1.000F,1.000F,3.000F).texOffs(157,30).addBox(-2.750F,1.800F,-0.450F,0.900F,2.400F,0.900F), PartPose.offsetAndRotation(0.000F,8.000F,0.000F,-0.350F,0.000F,0.000F));
        PartDefinition p18 = p17.addOrReplaceChild("maoE", CubeListBuilder.create().texOffs(162,30).addBox(-1.800F,-0.400F,-1.500F,3.600F,2.400F,3.000F), PartPose.offsetAndRotation(0.000F,8.000F,0.000F,0.150F,0.000F,0.000F));
        PartDefinition p19 = p18.addOrReplaceChild("dedoE0", CubeListBuilder.create().texOffs(177,30).addBox(-0.450F,0.000F,-0.450F,0.900F,2.000F,0.900F), PartPose.offsetAndRotation(-1.200F,2.000F,-0.500F,-0.150F,0.000F,0.150F));
        PartDefinition p20 = p19.addOrReplaceChild("pontaE0", CubeListBuilder.create().texOffs(182,30).addBox(-0.300F,-0.100F,-0.300F,0.600F,2.000F,0.600F), PartPose.offsetAndRotation(0.000F,2.000F,0.000F,-0.500F,0.000F,0.000F));
        PartDefinition p21 = p18.addOrReplaceChild("dedoE1", CubeListBuilder.create().texOffs(186,30).addBox(-0.450F,0.000F,-0.450F,0.900F,2.000F,0.900F), PartPose.offsetAndRotation(0.000F,2.000F,-0.500F,-0.150F,0.000F,-0.000F));
        PartDefinition p22 = p21.addOrReplaceChild("pontaE1", CubeListBuilder.create().texOffs(191,30).addBox(-0.300F,-0.100F,-0.300F,0.600F,2.000F,0.600F), PartPose.offsetAndRotation(0.000F,2.000F,0.000F,-0.500F,0.000F,0.000F));
        PartDefinition p23 = p18.addOrReplaceChild("dedoE2", CubeListBuilder.create().texOffs(195,30).addBox(-0.450F,0.000F,-0.450F,0.900F,2.000F,0.900F), PartPose.offsetAndRotation(1.200F,2.000F,-0.500F,-0.150F,0.000F,-0.150F));
        PartDefinition p24 = p23.addOrReplaceChild("pontaE2", CubeListBuilder.create().texOffs(200,30).addBox(-0.300F,-0.100F,-0.300F,0.600F,2.000F,0.600F), PartPose.offsetAndRotation(0.000F,2.000F,0.000F,-0.500F,0.000F,0.000F));
        PartDefinition p25 = p3.addOrReplaceChild("ombroD", CubeListBuilder.create().texOffs(204,30).addBox(-2.200F,-1.750F,-2.400F,4.400F,3.500F,4.800F).texOffs(224,30).addBox(-1.500F,0.000F,-1.600F,3.000F,8.000F,3.200F).texOffs(0,43).addBox(-2.200F,-3.100F,-2.900F,5.200F,1.600F,5.800F).texOffs(23,43).addBox(-0.300F,-7.100F,-0.700F,1.400F,4.200F,1.400F).texOffs(30,43).addBox(1.500F,-5.500F,0.500F,1.000F,2.600F,1.000F), PartPose.offsetAndRotation(7.800F,-6.500F,0.000F,-0.450F,0.000F,-0.100F));
        PartDefinition p26 = p25.addOrReplaceChild("cotoveloD", CubeListBuilder.create().texOffs(35,43).addBox(-1.300F,-1.300F,-1.400F,2.600F,2.600F,3.600F).texOffs(49,43).addBox(-2.000F,0.250F,-2.100F,4.000F,7.500F,4.200F).texOffs(67,43).addBox(-2.300F,5.300F,-2.400F,4.600F,1.400F,4.800F).texOffs(87,43).addBox(-0.500F,-0.500F,1.500F,1.000F,1.000F,3.000F).texOffs(96,43).addBox(1.850F,1.800F,-0.450F,0.900F,2.400F,0.900F), PartPose.offsetAndRotation(0.000F,8.000F,0.000F,-0.350F,0.000F,0.000F));
        PartDefinition p27 = p26.addOrReplaceChild("maoD", CubeListBuilder.create().texOffs(101,43).addBox(-1.800F,-0.400F,-1.500F,3.600F,2.400F,3.000F), PartPose.offsetAndRotation(0.000F,8.000F,0.000F,0.150F,0.000F,0.000F));
        PartDefinition p28 = p27.addOrReplaceChild("dedoD0", CubeListBuilder.create().texOffs(116,43).addBox(-0.450F,0.000F,-0.450F,0.900F,2.000F,0.900F), PartPose.offsetAndRotation(-1.200F,2.000F,-0.500F,-0.150F,0.000F,0.150F));
        PartDefinition p29 = p28.addOrReplaceChild("pontaD0", CubeListBuilder.create().texOffs(121,43).addBox(-0.300F,-0.100F,-0.300F,0.600F,2.000F,0.600F), PartPose.offsetAndRotation(0.000F,2.000F,0.000F,-0.500F,0.000F,0.000F));
        PartDefinition p30 = p27.addOrReplaceChild("dedoD1", CubeListBuilder.create().texOffs(125,43).addBox(-0.450F,0.000F,-0.450F,0.900F,2.000F,0.900F), PartPose.offsetAndRotation(0.000F,2.000F,-0.500F,-0.150F,0.000F,-0.000F));
        PartDefinition p31 = p30.addOrReplaceChild("pontaD1", CubeListBuilder.create().texOffs(130,43).addBox(-0.300F,-0.100F,-0.300F,0.600F,2.000F,0.600F), PartPose.offsetAndRotation(0.000F,2.000F,0.000F,-0.500F,0.000F,0.000F));
        PartDefinition p32 = p27.addOrReplaceChild("dedoD2", CubeListBuilder.create().texOffs(134,43).addBox(-0.450F,0.000F,-0.450F,0.900F,2.000F,0.900F), PartPose.offsetAndRotation(1.200F,2.000F,-0.500F,-0.150F,0.000F,-0.150F));
        PartDefinition p33 = p32.addOrReplaceChild("pontaD2", CubeListBuilder.create().texOffs(139,43).addBox(-0.300F,-0.100F,-0.300F,0.600F,2.000F,0.600F), PartPose.offsetAndRotation(0.000F,2.000F,0.000F,-0.500F,0.000F,0.000F));
        PartDefinition p34 = p1.addOrReplaceChild("pernaE", CubeListBuilder.create().texOffs(143,43).addBox(-1.900F,-0.250F,-2.000F,3.800F,6.500F,4.000F), PartPose.offsetAndRotation(-3.000F,0.000F,0.000F,-0.350F,0.000F,0.000F));
        PartDefinition p35 = p34.addOrReplaceChild("joelhoE", CubeListBuilder.create().texOffs(160,43).addBox(-1.500F,-1.200F,-2.800F,3.000F,2.400F,2.000F).texOffs(171,43).addBox(-1.600F,-0.250F,-1.600F,3.200F,5.500F,3.200F).texOffs(185,43).addBox(-0.500F,-0.700F,-4.400F,1.000F,1.000F,1.800F), PartPose.offsetAndRotation(0.000F,6.000F,0.000F,0.700F,0.000F,0.000F));
        PartDefinition p36 = p35.addOrReplaceChild("peE", CubeListBuilder.create().texOffs(192,43).addBox(-2.200F,-0.500F,-4.000F,4.400F,2.000F,6.000F).texOffs(214,43).addBox(-1.800F,0.600F,-5.400F,0.800F,0.800F,1.600F).texOffs(220,43).addBox(-0.400F,0.600F,-5.400F,0.800F,0.800F,1.600F).texOffs(226,43).addBox(1.000F,0.600F,-5.400F,0.800F,0.800F,1.600F), PartPose.offsetAndRotation(0.000F,5.000F,0.000F,-0.350F,0.000F,0.000F));
        PartDefinition p37 = p1.addOrReplaceChild("pernaD", CubeListBuilder.create().texOffs(232,43).addBox(-1.900F,-0.250F,-2.000F,3.800F,6.500F,4.000F), PartPose.offsetAndRotation(3.000F,0.000F,0.000F,-0.350F,0.000F,0.000F));
        PartDefinition p38 = p37.addOrReplaceChild("joelhoD", CubeListBuilder.create().texOffs(0,56).addBox(-1.500F,-1.200F,-2.800F,3.000F,2.400F,2.000F).texOffs(11,56).addBox(-1.600F,-0.250F,-1.600F,3.200F,5.500F,3.200F).texOffs(25,56).addBox(-0.500F,-0.700F,-4.400F,1.000F,1.000F,1.800F), PartPose.offsetAndRotation(0.000F,6.000F,0.000F,0.700F,0.000F,0.000F));
        PartDefinition p39 = p38.addOrReplaceChild("peD", CubeListBuilder.create().texOffs(32,56).addBox(-2.200F,-0.500F,-4.000F,4.400F,2.000F,6.000F).texOffs(54,56).addBox(-1.800F,0.600F,-5.400F,0.800F,0.800F,1.600F).texOffs(60,56).addBox(-0.400F,0.600F,-5.400F,0.800F,0.800F,1.600F).texOffs(66,56).addBox(1.000F,0.600F,-5.400F,0.800F,0.800F,1.600F), PartPose.offsetAndRotation(0.000F,5.000F,0.000F,-0.350F,0.000F,0.000F));
        PartDefinition p40 = p1.addOrReplaceChild("rabo1", CubeListBuilder.create().texOffs(72,56).addBox(-1.500F,-1.500F,0.000F,3.000F,3.000F,5.000F), PartPose.offsetAndRotation(0.000F,0.000F,2.000F,-0.350F,0.000F,0.000F));
        PartDefinition p41 = p40.addOrReplaceChild("rabo2", CubeListBuilder.create().texOffs(89,56).addBox(-1.100F,-1.100F,-0.100F,2.200F,2.200F,5.000F).texOffs(105,56).addBox(-0.450F,-3.200F,1.550F,0.900F,2.400F,0.900F), PartPose.offsetAndRotation(0.000F,0.000F,4.600F,0.200F,0.000F,0.000F));
        PartDefinition p42 = p41.addOrReplaceChild("rabo3", CubeListBuilder.create().texOffs(110,56).addBox(-1.500F,-1.500F,-0.300F,3.000F,3.000F,3.000F).texOffs(123,56).addBox(-0.600F,-4.200F,0.600F,1.200F,3.200F,1.200F), PartPose.offsetAndRotation(0.000F,0.000F,4.600F,0.300F,0.000F,0.000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    public static LayerDefinition criarFilhote() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition raiz = mesh.getRoot();
        PartDefinition p1 = raiz.addOrReplaceChild("quadril", CubeListBuilder.create().texOffs(0,0).addBox(-2.500F,-1.000F,-1.500F,5.000F,2.000F,3.000F), PartPose.offsetAndRotation(0.000F,19.000F,0.000F,0.000F,0.000F,0.000F));
        PartDefinition p2 = p1.addOrReplaceChild("barriga", CubeListBuilder.create().texOffs(17,0).addBox(-2.200F,-2.500F,-1.600F,4.400F,3.000F,3.200F).texOffs(34,0).addBox(-1.600F,-1.500F,-1.950F,3.200F,1.000F,0.400F), PartPose.offsetAndRotation(0.000F,-1.000F,0.000F,0.250F,0.000F,0.000F));
        PartDefinition p3 = p2.addOrReplaceChild("peito", CubeListBuilder.create().texOffs(43,0).addBox(-3.200F,-4.200F,-2.200F,6.400F,4.400F,4.400F).texOffs(66,0).addBox(-2.000F,-5.400F,1.600F,2.000F,3.200F,2.000F).texOffs(75,0).addBox(0.600F,-4.000F,2.000F,1.600F,2.400F,1.600F).texOffs(83,0).addBox(-0.400F,-1.900F,2.000F,1.200F,1.800F,1.200F).texOffs(89,0).addBox(-1.300F,-3.200F,-2.550F,2.600F,2.000F,0.400F), PartPose.offsetAndRotation(0.000F,-2.000F,0.000F,0.200F,0.000F,0.000F));
        PartDefinition p4 = p3.addOrReplaceChild("pescoco", CubeListBuilder.create().texOffs(96,0).addBox(-1.200F,-2.000F,-1.700F,2.400F,2.000F,2.400F), PartPose.offsetAndRotation(0.000F,-3.500F,-1.000F,-0.150F,0.000F,0.000F));
        PartDefinition p5 = p4.addOrReplaceChild("cabeca", CubeListBuilder.create().texOffs(107,0).addBox(-4.000F,-6.000F,-4.500F,8.000F,7.000F,7.000F).texOffs(138,0).addBox(-4.300F,-6.100F,-4.800F,8.600F,1.400F,2.000F).texOffs(161,0).addBox(-2.500F,-6.900F,-3.000F,5.000F,1.000F,5.000F).texOffs(182,0).addBox(-3.500F,-4.500F,-4.800F,3.000F,3.000F,0.400F).texOffs(190,0).addBox(-3.100F,-4.000F,-5.050F,2.200F,2.200F,0.400F).texOffs(197,0).addBox(-2.900F,-4.000F,-5.250F,0.800F,0.800F,0.300F).texOffs(201,0).addBox(0.500F,-4.500F,-4.800F,3.000F,3.000F,0.400F).texOffs(209,0).addBox(0.900F,-4.000F,-5.050F,2.200F,2.200F,0.400F).texOffs(216,0).addBox(1.100F,-4.000F,-5.250F,0.800F,0.800F,0.300F).texOffs(220,0).addBox(-0.600F,-1.400F,-5.100F,1.200F,0.800F,0.800F).texOffs(225,0).addBox(-1.350F,0.300F,-4.350F,0.700F,1.000F,0.700F).texOffs(229,0).addBox(0.650F,0.300F,-4.350F,0.700F,1.000F,0.700F).texOffs(233,0).addBox(-0.800F,-10.000F,-0.800F,1.600F,4.000F,1.600F).texOffs(241,0).addBox(-0.400F,-11.600F,-0.400F,0.800F,1.600F,0.800F).texOffs(246,0).addBox(-2.600F,-8.500F,0.400F,1.200F,2.600F,1.200F).texOffs(0,15).addBox(1.500F,-8.000F,0.500F,1.000F,2.000F,1.000F).texOffs(5,15).addBox(-0.800F,-6.200F,-5.100F,1.600F,1.600F,0.400F).texOffs(10,15).addBox(-4.900F,-2.000F,-3.000F,1.000F,2.000F,2.000F).texOffs(17,15).addBox(-3.600F,-7.800F,-3.100F,1.200F,2.000F,1.200F).texOffs(23,15).addBox(3.900F,-2.000F,-3.000F,1.000F,2.000F,2.000F).texOffs(30,15).addBox(2.400F,-7.800F,-3.100F,1.200F,2.000F,1.200F), PartPose.offsetAndRotation(0.000F,-1.500F,-1.000F,-0.200F,0.000F,0.000F));
        PartDefinition p6 = p5.addOrReplaceChild("queixo", CubeListBuilder.create().texOffs(36,15).addBox(-2.500F,0.400F,-3.800F,5.000F,0.400F,4.000F).texOffs(55,15).addBox(-3.000F,0.700F,-4.000F,6.000F,1.600F,5.000F).texOffs(78,15).addBox(-2.400F,-0.300F,-4.000F,0.800F,1.200F,0.800F).texOffs(83,15).addBox(1.600F,-0.300F,-4.000F,0.800F,1.200F,0.800F), PartPose.offsetAndRotation(0.000F,1.000F,0.000F,0.080F,0.000F,0.000F));
        PartDefinition p7 = p5.addOrReplaceChild("orelhaE", CubeListBuilder.create().texOffs(88,15).addBox(-3.000F,-0.800F,-0.500F,3.000F,1.600F,1.000F).texOffs(97,15).addBox(-4.400F,-1.100F,-0.500F,1.600F,1.000F,1.000F).texOffs(104,15).addBox(-2.800F,-0.300F,-0.750F,2.000F,0.600F,0.300F), PartPose.offsetAndRotation(-4.000F,-4.500F,-1.000F,0.000F,0.000F,0.350F));
        PartDefinition p8 = p5.addOrReplaceChild("orelhaD", CubeListBuilder.create().texOffs(110,15).addBox(0.000F,-0.800F,-0.500F,3.000F,1.600F,1.000F).texOffs(119,15).addBox(2.800F,-1.100F,-0.500F,1.600F,1.000F,1.000F).texOffs(126,15).addBox(0.800F,-0.300F,-0.750F,2.000F,0.600F,0.300F), PartPose.offsetAndRotation(4.000F,-4.500F,-1.000F,0.000F,0.000F,-0.350F));
        PartDefinition p9 = p3.addOrReplaceChild("ombroE", CubeListBuilder.create().texOffs(132,15).addBox(-1.500F,-1.200F,-1.600F,3.000F,2.400F,3.200F).texOffs(146,15).addBox(-1.000F,0.000F,-1.000F,2.000F,4.000F,2.000F).texOffs(155,15).addBox(-1.100F,-2.500F,-0.500F,1.000F,1.800F,1.000F).texOffs(160,15).addBox(-1.700F,-2.000F,0.600F,0.800F,1.200F,0.800F), PartPose.offsetAndRotation(-4.200F,-3.000F,0.000F,-0.450F,0.000F,0.100F));
        PartDefinition p10 = p9.addOrReplaceChild("cotoveloE", CubeListBuilder.create().texOffs(165,15).addBox(-1.000F,-1.000F,-0.800F,2.000F,2.000F,2.200F).texOffs(175,15).addBox(-1.300F,0.000F,-1.400F,2.600F,4.000F,2.800F), PartPose.offsetAndRotation(0.000F,4.000F,0.000F,-0.350F,0.000F,0.000F));
        PartDefinition p11 = p10.addOrReplaceChild("maoE", CubeListBuilder.create().texOffs(187,15).addBox(-1.500F,-0.500F,-1.300F,3.000F,2.000F,2.600F).texOffs(200,15).addBox(-1.250F,1.000F,-1.050F,0.700F,1.800F,0.700F).texOffs(204,15).addBox(-0.350F,1.000F,-1.050F,0.700F,1.800F,0.700F).texOffs(208,15).addBox(0.550F,1.000F,-1.050F,0.700F,1.800F,0.700F), PartPose.offsetAndRotation(0.000F,4.000F,0.000F,0.150F,0.000F,0.000F));
        PartDefinition p12 = p3.addOrReplaceChild("ombroD", CubeListBuilder.create().texOffs(212,15).addBox(-1.500F,-1.200F,-1.600F,3.000F,2.400F,3.200F).texOffs(226,15).addBox(-1.000F,0.000F,-1.000F,2.000F,4.000F,2.000F).texOffs(235,15).addBox(0.100F,-2.500F,-0.500F,1.000F,1.800F,1.000F).texOffs(240,15).addBox(0.900F,-2.000F,0.600F,0.800F,1.200F,0.800F), PartPose.offsetAndRotation(4.200F,-3.000F,0.000F,-0.450F,0.000F,-0.100F));
        PartDefinition p13 = p12.addOrReplaceChild("cotoveloD", CubeListBuilder.create().texOffs(245,15).addBox(-1.000F,-1.000F,-0.800F,2.000F,2.000F,2.200F).texOffs(0,23).addBox(-1.300F,0.000F,-1.400F,2.600F,4.000F,2.800F), PartPose.offsetAndRotation(0.000F,4.000F,0.000F,-0.350F,0.000F,0.000F));
        PartDefinition p14 = p13.addOrReplaceChild("maoD", CubeListBuilder.create().texOffs(12,23).addBox(-1.500F,-0.500F,-1.300F,3.000F,2.000F,2.600F).texOffs(25,23).addBox(-1.250F,1.000F,-1.050F,0.700F,1.800F,0.700F).texOffs(29,23).addBox(-0.350F,1.000F,-1.050F,0.700F,1.800F,0.700F).texOffs(33,23).addBox(0.550F,1.000F,-1.050F,0.700F,1.800F,0.700F), PartPose.offsetAndRotation(0.000F,4.000F,0.000F,0.150F,0.000F,0.000F));
        PartDefinition p15 = p1.addOrReplaceChild("rabo1", CubeListBuilder.create().texOffs(37,23).addBox(-0.900F,-0.900F,-0.100F,1.800F,1.800F,3.200F), PartPose.offsetAndRotation(0.000F,0.000F,1.500F,-0.300F,0.000F,0.000F));
        PartDefinition p16 = p15.addOrReplaceChild("rabo2", CubeListBuilder.create().texOffs(48,23).addBox(-0.600F,-0.600F,0.000F,1.200F,1.200F,3.000F).texOffs(58,23).addBox(-0.700F,-0.700F,2.700F,1.400F,1.400F,1.400F).texOffs(65,23).addBox(-0.400F,-2.400F,3.000F,0.800F,2.400F,0.800F), PartPose.offsetAndRotation(0.000F,0.000F,3.000F,0.350F,0.000F,0.000F));
        PartDefinition p17 = p1.addOrReplaceChild("pernaE", CubeListBuilder.create().texOffs(70,23).addBox(-1.300F,-0.250F,-1.400F,2.600F,3.500F,2.800F), PartPose.offsetAndRotation(-2.000F,0.000F,0.000F,-0.350F,0.000F,0.000F));
        PartDefinition p18 = p17.addOrReplaceChild("joelhoE", CubeListBuilder.create().texOffs(82,23).addBox(-1.000F,-0.800F,-1.700F,2.000F,1.600F,1.400F).texOffs(90,23).addBox(-1.100F,-0.250F,-1.100F,2.200F,2.500F,2.200F), PartPose.offsetAndRotation(0.000F,3.000F,0.000F,0.700F,0.000F,0.000F));
        PartDefinition p19 = p18.addOrReplaceChild("peE", CubeListBuilder.create().texOffs(100,23).addBox(-1.500F,-0.200F,-2.800F,3.000F,1.200F,4.000F).texOffs(115,23).addBox(-1.250F,0.250F,-3.800F,0.700F,0.700F,1.200F).texOffs(120,23).addBox(0.550F,0.250F,-3.800F,0.700F,0.700F,1.200F), PartPose.offsetAndRotation(0.000F,2.000F,0.000F,-0.350F,0.000F,0.000F));
        PartDefinition p20 = p1.addOrReplaceChild("pernaD", CubeListBuilder.create().texOffs(125,23).addBox(-1.300F,-0.250F,-1.400F,2.600F,3.500F,2.800F), PartPose.offsetAndRotation(2.000F,0.000F,0.000F,-0.350F,0.000F,0.000F));
        PartDefinition p21 = p20.addOrReplaceChild("joelhoD", CubeListBuilder.create().texOffs(137,23).addBox(-1.000F,-0.800F,-1.700F,2.000F,1.600F,1.400F).texOffs(145,23).addBox(-1.100F,-0.250F,-1.100F,2.200F,2.500F,2.200F), PartPose.offsetAndRotation(0.000F,3.000F,0.000F,0.700F,0.000F,0.000F));
        PartDefinition p22 = p21.addOrReplaceChild("peD", CubeListBuilder.create().texOffs(155,23).addBox(-1.500F,-0.200F,-2.800F,3.000F,1.200F,4.000F).texOffs(170,23).addBox(-1.250F,0.250F,-3.800F,0.700F,0.700F,1.200F).texOffs(175,23).addBox(0.550F,0.250F,-3.800F,0.700F,0.700F,1.200F), PartPose.offsetAndRotation(0.000F,2.000F,0.000F,-0.350F,0.000F,0.000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override public ModelPart root() { return root; }

    @Override
    public void setupAnim(T e, float passoM, float forca, float idade, float yawG, float pitchG) {
        root.getAllParts().forEach(ModelPart::resetPose);
        float parc = idade - e.tickCount, p = e instanceof EspreitadorPai ? 1 : 0;
        float w = min(forca * 1.6F, 1), c = passoM * (p > 0 ? 0.55F : 0.9F), t = idade / 20;
        float f = e.golpeTick > 0 ? min(1, 1 - (e.golpeTick - parc) / e.duracaoGolpe()) : 0;
        float g = Mth.lerp(parc, e.furiaAnt, e.furia), u = 0, h = e.hurtTime / 10F;
        if (e instanceof EspreitadorPai pai && pai.rugidoTick > 0) {
            float k = 1 - (pai.rugidoTick - parc) / 40;
            u = max(0, min(1, min(k * 4, (1 - k) * 3)));
        }
        float yaw = -yawG * Mth.DEG_TO_RAD, pitch = pitchG * Mth.DEG_TO_RAD;
        ModelPart[] mao = {cotovelo[0].getChild("maoE"), cotovelo[1].getChild("maoD")};
        ModelPart rabo1 = quadril.getChild("rabo1"), rabo2 = rabo1.getChild("rabo2");
float arma = kf(f,0,.42F,.62F), bate = kf(f,.42F,.62F,1), resp = sin(t*2.2F), quieto = 1 - w, passo = sin(c), bob = abs(cos(c));
float olha = (sin(t*.7F) + sin(t*1.9F)*.3F)*.35F*quieto*(1-g);
sobe(quadril, (bob-.5F)*w*1.4F + resp*.15F*quieto - g*p*.8F - u + (1-p)*(bob*g*w*1.2F + bate*2));
r(quadril, 0, passo*.14F*w, cos(c)*.06F*w);
r(barriga, g*.18F + w*.05F - arma*.3F + bate*.35F - u*.25F, 0, 0);
r(peito, resp*.035F + g*.2F - arma*.35F + bate*.35F - u*.35F - h*.3F, -passo*.24F*w + arma*.35F - bate*.45F, -cos(c)*.05F*w);
r(pescoco, -g*.25F - bate*.3F - u*.2F + sin(c*2)*.05F*w, 0, 0);
r(cabeca, pitch - g*.1F + arma*.2F - bate*.15F - u*.5F + sin(t*24)*u*.04F, yaw + olha + sin(t*31)*u*.12F + passo*.08F*w, h*.15F);
r(queixo, resp*.04F + g*.12F + arma*.25F + bate*.5F + u*.9F, 0, 0);
for (int i = 0; i < 2; i++) {
  float s = i == 0 ? -1 : 1, fase = c + i*PI, giro = -sin(fase)*(.55F + g*.2F)*w, dob = max(0, cos(fase))*(1 + g*.3F)*w;
  r(perna[i], giro - g*p*.2F - u*.25F, 0, s*u*.15F);
  r(joelho[i], dob + g*p*.35F + u*.4F, 0, 0);
  r(pe[i], -giro - dob*.8F - g*p*.15F - u*.15F, 0, 0);
  r(ombro[i], (sin(fase-.25F)*.6F*w*(1-g*.6F) - g*.7F - arma*2.1F - bate*.7F + resp*.03F)*(1-u) + u*.7F, s*arma*(1-arma)*1.4F, s*((resp*.03F + g*.15F - arma*arma*.7F - bate*.1F)*(1-u) + u*1.05F));
  r(cotovelo[i], (-max(0, -sin(fase-.7F))*.6F*w - g*.5F - arma*.6F + bate*.25F)*(1-u) - u*.35F, 0, 0);
  r(mao[i], sin(fase-1.1F)*.25F*w + arma*.5F - bate*.6F + sin(t*1.7F+i*2)*.08F*quieto, 0, 0);
}
r(rabo1, sin(c*2)*.1F*w + g*.25F + u*.4F, sin(c-.8F)*.35F*w + sin(t*1.6F)*.25F, 0);
r(rabo2, 0, sin(c-1.6F)*.45F*w + sin(t*1.6F-.9F)*.35F, 0);
if (p > 0) {
  r(ch(rabo2, "rabo3"), 0, sin(c-2.4F)*.5F*w + sin(t*1.6F-1.8F)*.45F, 0);
  for (int i = 0; i < 2; i++) for (int d = 0; d < 3; d++)
    r(ch(mao[i], "dedo" + (i == 0 ? "E" : "D") + d), -arma*.6F + bate*.7F - g*.2F + max(0, sin(t*2.3F+d+i*3))*.25F*quieto, 0, (d-1)*(arma*.35F + u*.4F + g*.15F));
} else {
  for (int i = 0; i < 2; i++)
    r(ch(cabeca, i == 0 ? "orelhaE" : "orelhaD"), 0, 0, (i == 0 ? -1 : 1)*(sin(t*3+i)*.1F + max(0, sin(t*1.1F+i*2)-.8F)*2 + sin(c*2)*.25F*w - g*.5F - h*.5F));
}
    }

    private static final float PI = Mth.PI;
    private static float sin(float v) { return Mth.sin(v); }
    private static float cos(float v) { return Mth.cos(v); }
    private static float abs(float v) { return Math.abs(v); }
    private static float max(float a, float b) { return Math.max(a, b); }
    private static float min(float a, float b) { return Math.min(a, b); }
    private static ModelPart ch(ModelPart m, String n) { return m.getChild(n); }
    private static void sobe(ModelPart m, float v) { m.y -= v; }
    private static void r(ModelPart m, float x, float y, float z) { m.xRot += x; m.yRot -= y; m.zRot -= z; }
    private static float kf(float f, float ini, float pico, float fim) {
        if (f <= ini || f >= fim) return 0;
        float k = f < pico ? (f - ini) / (pico - ini) : (fim - f) / (fim - pico);
        return k * k * (3 - 2 * k);
    }
}
