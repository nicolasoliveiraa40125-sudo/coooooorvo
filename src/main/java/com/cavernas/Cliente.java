package com.cavernas;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.client.renderer.entity.layers.EyesLayer;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = Cavernas.ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class Cliente {
    static final ModelLayerLocation PAI = new ModelLayerLocation(new ResourceLocation(Cavernas.ID, "espreitador_pai"), "main");
    static final ModelLayerLocation FILHOTE = new ModelLayerLocation(new ResourceLocation(Cavernas.ID, "espreitador_filhote"), "main");

    static final ModelLayerLocation CORVO = new ModelLayerLocation(new ResourceLocation(Cavernas.ID, "corvo"), "main");

    @SubscribeEvent
    public static void camadas(EntityRenderersEvent.RegisterLayerDefinitions e) {
        e.registerLayerDefinition(CORVO, CorvoModel::criar);
        e.registerLayerDefinition(PAI, EspreitadorModel::criarPai);
        e.registerLayerDefinition(FILHOTE, EspreitadorModel::criarFilhote);
    }

    @SubscribeEvent
    public static void renders(EntityRenderersEvent.RegisterRenderers e) {
        e.registerEntityRenderer(Cavernas.CORVO.get(), c -> new MobRenderer<Corvo, CorvoModel>(c, new CorvoModel(c.bakeLayer(CORVO)), 1.0F) {
            {
                RenderType brilho = RenderType.eyes(new ResourceLocation(Cavernas.ID, "textures/entity/corvo_brilho.png"));
                addLayer(new EyesLayer<Corvo, CorvoModel>(this) {
                    @Override public RenderType renderType() { return brilho; }
                });
            }
            @Override public ResourceLocation getTextureLocation(Corvo x) { return new ResourceLocation(Cavernas.ID, "textures/entity/corvo.png"); }
            @Override protected void scale(Corvo x, PoseStack pose, float p) { pose.scale(1.75F, 1.75F, 1.75F); }
        });
        e.registerEntityRenderer(Cavernas.PAI.get(), c -> new Render<EspreitadorPai>(c, PAI, "espreitador_pai", 1.4F, 1F));
        e.registerEntityRenderer(Cavernas.FILHOTE.get(), c -> new Render<Espreitador>(c, FILHOTE, "espreitador_filhote", 1F, 0.4F));
    }

    static class Render<T extends Espreitador> extends MobRenderer<T, EspreitadorModel<T>> {
        private final ResourceLocation textura;
        private final float escala;

        Render(EntityRendererProvider.Context c, ModelLayerLocation camada, String nome, float escala, float sombra) {
            super(c, new EspreitadorModel<>(c.bakeLayer(camada)), sombra);
            this.escala = escala;
            textura = new ResourceLocation(Cavernas.ID, "textures/entity/" + nome + ".png");
            RenderType brilho = RenderType.eyes(new ResourceLocation(Cavernas.ID, "textures/entity/" + nome + "_brilho.png"));
            addLayer(new EyesLayer<T, EspreitadorModel<T>>(this) {
                @Override public RenderType renderType() { return brilho; }
            });
        }

        @Override public ResourceLocation getTextureLocation(T e) { return textura; }

        @Override protected void scale(T e, PoseStack pose, float parcial) { pose.scale(escala, escala, escala); }
    }
}
