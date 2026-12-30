package com.cavernas;
import java.util.List;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.common.*;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.*;

@Mod(Cavernas.ID)
public class Cavernas {
    public static final String ID = "cavernas";
    static final DeferredRegister<EntityType<?>> ENTIDADES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, ID);
    static final DeferredRegister<Item> ITENS = DeferredRegister.create(ForgeRegistries.ITEMS, ID);

    public static final RegistryObject<EntityType<EspreitadorPai>> PAI = ENTIDADES.register("espreitador_pai",
        () -> EntityType.Builder.<EspreitadorPai>of(EspreitadorPai::new, MobCategory.MONSTER).sized(1.6F, 3.0F).build("espreitador_pai"));
    public static final RegistryObject<EntityType<Espreitador>> FILHOTE = ENTIDADES.register("espreitador_filhote",
        () -> EntityType.Builder.<Espreitador>of(Espreitador::new, MobCategory.MONSTER).sized(0.7F, 1.1F).build("espreitador_filhote"));

    public static final RegistryObject<EntityType<Corvo>> CORVO = ENTIDADES.register("corvo",
        () -> EntityType.Builder.<Corvo>of(Corvo::new, MobCategory.MONSTER).sized(1.75F, 1.75F).build("corvo"));
    static final RegistryObject<Item> OVO_CORVO = ITENS.register("ovo_corvo", () -> new ForgeSpawnEggItem(CORVO, 0x101219, 0xFF3B2F, new Item.Properties()));
    static final TagKey<net.minecraft.world.level.block.Block> PRECISA = BlockTags.create(new ResourceLocation(ID, "needs_cristal_tool"));
    public static final RegistryObject<Item> CRISTAL = ITENS.register("cristal_abissal", () -> new Item(new Item.Properties()));
    // nivel, durabilidade, velocidade, bonus de dano, encantabilidade
    static final Tier TIER = TierSortingRegistry.registerTier(
        new ForgeTier(4, 2200, 10F, 3.8F, 15, PRECISA, () -> Ingredient.of(CRISTAL.get())),
        new ResourceLocation(ID, "cristal"), List.of(Tiers.DIAMOND), List.of(Tiers.NETHERITE));

    // dano final = 1 + numero do item + 3.8
    static final RegistryObject<Item> ESPADA = ITENS.register("espada_abissal", () -> new SwordItem(TIER, 3, -2.4F, new Item.Properties()));
    static final RegistryObject<Item> PICARETA = ITENS.register("picareta_abissal", () -> new PickaxeItem(TIER, 1, -2.8F, new Item.Properties()));
    static final RegistryObject<Item> MACHADO = ITENS.register("machado_abissal", () -> new AxeItem(TIER, 6F, -3.0F, new Item.Properties()));
    static final RegistryObject<Item> OVO_PAI = ITENS.register("ovo_pai", () -> new ForgeSpawnEggItem(PAI, 0x59626A, 0x4FD4C6, new Item.Properties()));
    static final RegistryObject<Item> OVO_FILHOTE = ITENS.register("ovo_filhote", () -> new ForgeSpawnEggItem(FILHOTE, 0x89938B, 0x4FD4C6, new Item.Properties()));

    public Cavernas() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ENTIDADES.register(bus);
        ITENS.register(bus);
        bus.addListener(this::atributos);
        bus.addListener(this::spawn);
        bus.addListener(this::abas);
    }

    private void atributos(EntityAttributeCreationEvent e) {
        e.put(CORVO.get(), Espreitador.atributos(100, 20, 0.3).add(net.minecraft.world.entity.ai.attributes.Attributes.FLYING_SPEED, 0.6).build());
        e.put(PAI.get(), Espreitador.atributos(75, 11, 0.23).build());
        e.put(FILHOTE.get(), Espreitador.atributos(22, 6, 0.3).build());
    }

    private void spawn(SpawnPlacementRegisterEvent e) {
        e.register(CORVO.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
            Corvo::noite, SpawnPlacementRegisterEvent.Operation.REPLACE);
        e.register(PAI.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
            Espreitador::podeNascer, SpawnPlacementRegisterEvent.Operation.REPLACE);
        e.register(FILHOTE.get(), SpawnPlacements.Type.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES,
            Espreitador::podeNascer, SpawnPlacementRegisterEvent.Operation.REPLACE);
    }

    private void abas(BuildCreativeModeTabContentsEvent e) {
        if (e.getTabKey() == CreativeModeTabs.COMBAT) { e.accept(ESPADA); e.accept(MACHADO); }
        if (e.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) { e.accept(PICARETA); e.accept(MACHADO); }
        if (e.getTabKey() == CreativeModeTabs.INGREDIENTS) e.accept(CRISTAL);
        if (e.getTabKey() == CreativeModeTabs.SPAWN_EGGS) { e.accept(OVO_PAI); e.accept(OVO_CORVO); e.accept(OVO_FILHOTE); }
    }
}
