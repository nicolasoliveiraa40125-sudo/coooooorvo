package com.cavernas;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class CorvoModel extends HierarchicalModel<Corvo> {
    private final ModelPart root;
    public CorvoModel(ModelPart root) { this.root = root; }
    @Override public ModelPart root() { return root; }

    public static LayerDefinition criar() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition raiz = mesh.getRoot();
        PartDefinition p1 = raiz.addOrReplaceChild("corpo", CubeListBuilder.create().texOffs(0,0).addBox(-3.500F,-3.500F,-5.500F,7.000F,7.000F,11.000F).texOffs(37,0).addBox(-3.000F,-2.000F,-7.500F,6.000F,5.000F,3.000F).texOffs(56,0).addBox(-2.500F,-5.000F,-2.000F,5.000F,2.000F,6.000F), PartPose.offsetAndRotation(0.000F,16.000F,0.000F,0.000F,0.000F,0.000F));
        PartDefinition p2 = p1.addOrReplaceChild("pescoco", CubeListBuilder.create().texOffs(79,0).addBox(-2.000F,-3.000F,-3.000F,4.000F,4.000F,4.000F), PartPose.offsetAndRotation(0.000F,-2.000F,-5.000F,0.000F,0.000F,0.000F));
        PartDefinition p3 = p2.addOrReplaceChild("cabeca", CubeListBuilder.create().texOffs(96,0).addBox(-2.500F,-3.500F,-4.000F,5.000F,5.000F,6.000F).texOffs(119,0).addBox(-1.200F,-1.800F,-8.500F,2.400F,1.600F,5.000F).texOffs(135,0).addBox(-0.600F,-0.800F,-8.700F,1.200F,1.600F,1.000F).texOffs(141,0).addBox(-2.800F,-2.600F,-3.100F,0.400F,1.200F,1.200F).texOffs(146,0).addBox(2.400F,-2.600F,-3.100F,0.400F,1.200F,1.200F).texOffs(151,0).addBox(-0.500F,-6.100F,-0.500F,1.000F,3.000F,1.000F).texOffs(156,0).addBox(-0.400F,-5.400F,1.200F,0.800F,2.400F,0.800F), PartPose.offsetAndRotation(0.000F,-3.000F,-3.000F,0.000F,0.000F,0.000F));
        PartDefinition p4 = p3.addOrReplaceChild("bico", CubeListBuilder.create().texOffs(161,0).addBox(-1.000F,0.200F,-3.600F,2.000F,0.800F,4.000F), PartPose.offsetAndRotation(0.000F,0.000F,-4.000F,0.000F,0.000F,0.000F));
        PartDefinition p5 = p1.addOrReplaceChild("cauda", CubeListBuilder.create().texOffs(174,0).addBox(-1.300F,-0.300F,-0.500F,2.600F,0.600F,10.000F).texOffs(201,0).addBox(-3.300F,-0.050F,-0.500F,2.200F,0.500F,8.000F).texOffs(223,0).addBox(1.100F,-0.050F,-0.500F,2.200F,0.500F,8.000F), PartPose.offsetAndRotation(0.000F,-1.000F,5.500F,-0.150F,0.000F,0.000F));
        PartDefinition p6 = p1.addOrReplaceChild("asaE", CubeListBuilder.create().texOffs(0,19).addBox(-7.000F,-0.700F,-3.000F,7.000F,1.400F,6.000F).texOffs(27,19).addBox(-7.000F,0.000F,2.800F,7.000F,0.600F,3.000F), PartPose.offsetAndRotation(-4.000F,-1.500F,-1.000F,0.000F,0.000F,0.000F));
        PartDefinition p7 = p6.addOrReplaceChild("meioE", CubeListBuilder.create().texOffs(48,19).addBox(-7.000F,-0.500F,-2.500F,7.000F,1.000F,5.000F).texOffs(73,19).addBox(-7.000F,-0.050F,2.300F,7.000F,0.500F,4.000F), PartPose.offsetAndRotation(-7.000F,0.000F,0.000F,0.000F,0.000F,0.000F));
        PartDefinition p8 = p7.addOrReplaceChild("pontaE", CubeListBuilder.create().texOffs(96,19).addBox(-7.000F,-0.200F,-2.600F,7.000F,0.400F,1.600F).texOffs(115,19).addBox(-6.100F,-0.100F,-0.800F,6.000F,0.400F,1.600F).texOffs(132,19).addBox(-5.200F,0.000F,1.000F,5.000F,0.400F,1.600F).texOffs(147,19).addBox(-4.300F,0.100F,2.800F,4.000F,0.400F,1.600F).texOffs(160,19).addBox(-3.400F,0.200F,4.600F,3.000F,0.400F,1.600F), PartPose.offsetAndRotation(-7.000F,0.000F,0.000F,0.000F,0.000F,0.000F));
        PartDefinition p9 = p1.addOrReplaceChild("asaD", CubeListBuilder.create().texOffs(171,19).addBox(0.000F,-0.700F,-3.000F,7.000F,1.400F,6.000F).texOffs(198,19).addBox(0.000F,0.000F,2.800F,7.000F,0.600F,3.000F), PartPose.offsetAndRotation(4.000F,-1.500F,-1.000F,0.000F,0.000F,0.000F));
        PartDefinition p10 = p9.addOrReplaceChild("meioD", CubeListBuilder.create().texOffs(219,19).addBox(0.000F,-0.500F,-2.500F,7.000F,1.000F,5.000F).texOffs(0,28).addBox(0.000F,-0.050F,2.300F,7.000F,0.500F,4.000F), PartPose.offsetAndRotation(7.000F,0.000F,0.000F,0.000F,0.000F,0.000F));
        PartDefinition p11 = p10.addOrReplaceChild("pontaD", CubeListBuilder.create().texOffs(23,28).addBox(0.000F,-0.200F,-2.600F,7.000F,0.400F,1.600F).texOffs(42,28).addBox(0.100F,-0.100F,-0.800F,6.000F,0.400F,1.600F).texOffs(59,28).addBox(0.200F,0.000F,1.000F,5.000F,0.400F,1.600F).texOffs(74,28).addBox(0.300F,0.100F,2.800F,4.000F,0.400F,1.600F).texOffs(87,28).addBox(0.400F,0.200F,4.600F,3.000F,0.400F,1.600F), PartPose.offsetAndRotation(7.000F,0.000F,0.000F,0.000F,0.000F,0.000F));
        PartDefinition p12 = p1.addOrReplaceChild("pernaE", CubeListBuilder.create().texOffs(98,28).addBox(-0.700F,0.000F,-0.700F,1.400F,4.000F,1.400F), PartPose.offsetAndRotation(-2.000F,3.000F,0.000F,0.000F,0.000F,0.000F));
        PartDefinition p13 = p12.addOrReplaceChild("pataE", CubeListBuilder.create().texOffs(105,28).addBox(-1.500F,0.000F,-2.900F,0.800F,0.800F,3.400F).texOffs(115,28).addBox(-0.400F,0.000F,-2.900F,0.800F,0.800F,3.400F).texOffs(125,28).addBox(0.700F,0.000F,-2.900F,0.800F,0.800F,3.400F).texOffs(135,28).addBox(-0.400F,0.000F,0.200F,0.800F,0.800F,2.000F), PartPose.offsetAndRotation(0.000F,4.000F,0.000F,0.000F,0.000F,0.000F));
        PartDefinition p14 = p1.addOrReplaceChild("pernaD", CubeListBuilder.create().texOffs(142,28).addBox(-0.700F,0.000F,-0.700F,1.400F,4.000F,1.400F), PartPose.offsetAndRotation(2.000F,3.000F,0.000F,0.000F,0.000F,0.000F));
        PartDefinition p15 = p14.addOrReplaceChild("pataD", CubeListBuilder.create().texOffs(149,28).addBox(-1.500F,0.000F,-2.900F,0.800F,0.800F,3.400F).texOffs(159,28).addBox(-0.400F,0.000F,-2.900F,0.800F,0.800F,3.400F).texOffs(169,28).addBox(0.700F,0.000F,-2.900F,0.800F,0.800F,3.400F).texOffs(179,28).addBox(-0.400F,0.000F,0.200F,0.800F,0.800F,2.000F), PartPose.offsetAndRotation(0.000F,4.000F,0.000F,0.000F,0.000F,0.000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override
    public void setupAnim(Corvo e, float passoM, float forca, float idade, float yawG, float pitchG) {
        root.getAllParts().forEach(ModelPart::resetPose);
        float parc = idade - e.tickCount, t = idade / 20, w = min(forca * 1.6F, 1), c = passoM * 0.9F;
        float v = e.onGround() ? 0 : 1, a = e.isVehicle() ? 1 : 0;
        float f = e.golpeTick > 0 ? min(1, 1 - (e.golpeTick - parc) / 20) : 0;
        float yaw = -yawG * Mth.DEG_TO_RAD, pitch = pitchG * Mth.DEG_TO_RAD;
        ModelPart corpo = root.getChild("corpo"), pescoco = corpo.getChild("pescoco"), cabeca = pescoco.getChild("cabeca"), bico = cabeca.getChild("bico"), cauda = corpo.getChild("cauda");
        ModelPart[] asa = {corpo.getChild("asaE"), corpo.getChild("asaD")}, meio = {asa[0].getChild("meioE"), asa[1].getChild("meioD")}, ponta = {meio[0].getChild("pontaE"), meio[1].getChild("pontaD")}, perna = {corpo.getChild("pernaE"), corpo.getChild("pernaD")};
float arma = kf(f,0,.42F,.62F), bate = kf(f,.42F,.62F,1), ritmo = t*(7 + a*3), amp = .65F + a*.2F;
sobe(corpo, -sin(ritmo)*.7F*v);
r(corpo, (bate*.5F - arma*.35F)*(1-a) + v*.08F, 0, 0);
r(pescoco, -arma*.4F + bate*.5F + a*.15F, 0, 0);
r(cabeca, pitch + sin(t*2)*.05F + a*.35F, yaw + sin(t*.9F)*.35F*(1-v), 0);
r(bico, max(0, sin(t*1.7F)-.9F)*2 + arma*.5F + bate*.6F + a*.35F, 0, 0);
r(cauda, sin(ritmo)*.15F*v - bate*.4F - a*.2F, sin(t*1.5F)*.15F, 0);
for (int i = 0; i < 2; i++) {
  float s = i == 0 ? -1 : 1;
  r(asa[i], -1.4F*(1-v), s*1.45F*(1-v), s*(sin(ritmo)*amp + arma*.8F)*v);
  r(meio[i], 0, -s*2.8F*(1-v), s*sin(ritmo-.8F)*.45F*v);
  r(ponta[i], 0, s*2.8F*(1-v), s*sin(ritmo-1.6F)*.45F*v);
  r(perna[i], (v*1.1F - bate*2.2F)*(1-a) - a*.15F + sin(c+i*3.14F)*.8F*w*(1-v), 0, 0);
}
    }

    private static float sin(float v) { return Mth.sin(v); }
    private static float max(float a, float b) { return Math.max(a, b); }
    private static float min(float a, float b) { return Math.min(a, b); }
    private static void sobe(ModelPart m, float v) { m.y -= v; }
    private static void r(ModelPart m, float x, float y, float z) { m.xRot += x; m.yRot -= y; m.zRot -= z; }
    private static float kf(float f, float ini, float pico, float fim) {
        if (f <= ini || f >= fim) return 0;
        float k = f < pico ? (f - ini) / (pico - ini) : (fim - f) / (fim - pico);
        return k * k * (3 - 2 * k);
    }
}
