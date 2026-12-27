package com.xiaoyue.celestial_equipments.data;

import com.tterrag.registrate.providers.RegistrateRecipeProvider;
import com.tterrag.registrate.util.entry.ItemEntry;
import com.xiaoyue.celestial_core.register.CCItems;
import com.xiaoyue.celestial_equipments.CelestialEquipments;
import com.xiaoyue.celestial_equipments.content.recipes.CEForgeRecipeBuilder;
import com.xiaoyue.celestial_equipments.register.CEBlocks;
import com.xiaoyue.celestial_equipments.register.CEItems;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

import static com.xiaoyue.celestial_invoker.content.common.Bindings.unlock;

public class CERecipeGen {

    public static void onRecipeGen(RegistrateRecipeProvider pvd) {
        // based
        unlock(pvd, ShapedRecipeBuilder.shaped(RecipeCategory.MISC, CEItems.REPAIR_KIT)::unlockedBy, CCItems.TREASURE_FRAGMENT.get())
                .pattern("CX").pattern("XB")
                .define('X', Items.LAPIS_LAZULI)
                .define('B', Items.QUARTZ)
                .define('C', CCItems.TREASURE_FRAGMENT)
                .save(pvd);
        unlock(pvd, ShapedRecipeBuilder.shaped(RecipeCategory.MISC, CEItems.EXP_BOTTLE_SMALL)::unlockedBy, Items.GLASS_BOTTLE)
                .pattern(" X ").pattern("BCB").pattern(" X ")
                .define('X', Items.LAPIS_LAZULI)
                .define('B', Items.DIAMOND)
                .define('C', Items.GLASS_BOTTLE)
                .save(pvd);
        unlock(pvd, ShapedRecipeBuilder.shaped(RecipeCategory.MISC, CEItems.EXP_BOTTLE_BASE)::unlockedBy, Items.GLASS_BOTTLE)
                .pattern(" X ").pattern("BCB").pattern(" X ")
                .define('X', Items.EXPERIENCE_BOTTLE)
                .define('B', CCItems.TREASURE_FRAGMENT)
                .define('C', Items.GLASS_BOTTLE)
                .save(pvd);
        unlock(pvd, ShapedRecipeBuilder.shaped(RecipeCategory.MISC, CEItems.EXP_BOTTLE_BIG)::unlockedBy, Items.GLASS_BOTTLE)
                .pattern(" X ").pattern("BCB").pattern(" X ")
                .define('X', CCItems.VIRTUAL_GOLD_NUGGET)
                .define('B', Items.DIAMOND)
                .define('C', Items.GLASS_BOTTLE)
                .save(pvd);
        unlock(pvd, ShapedRecipeBuilder.shaped(RecipeCategory.MISC, CEBlocks.ASSEMBLY_TABLE)::unlockedBy, Items.SMITHING_TABLE)
                .pattern(" X ").pattern("BCB").pattern(" X ")
                .define('X', Items.GOLD_INGOT)
                .define('B', Items.IRON_NUGGET)
                .define('C', Items.SMITHING_TABLE)
                .save(pvd);
        //mate
        unlock(pvd, ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, CEItems.GLINTSTONE_DIAMOND)::unlockedBy, Items.DIAMOND)
                .requires(Items.DIAMOND).requires(Items.AMETHYST_SHARD).requires(CCItems.TREASURE_FRAGMENT)
                .save(pvd);
        unlock(pvd, ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, CEItems.REINFORCED_GRIP)::unlockedBy, Items.STICK)
                .requires(Items.STICK).requires(Items.COPPER_INGOT).requires(Items.COPPER_INGOT).requires(Items.NETHER_BRICK)
                .requires(Items.QUARTZ).save(pvd);
        unlock(pvd, ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, CEItems.GEAR_ESSENCE_PLATE)::unlockedBy, Items.IRON_INGOT)
                .requires(Items.IRON_INGOT).requires(Items.COPPER_INGOT).requires(Items.COPPER_INGOT).requires(Items.QUARTZ)
                .save(pvd);
        // arrow
        unlock(pvd, ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, CEItems.TRAINING_ARROW, 2)::unlockedBy, Items.STICK)
                .requires(Items.STICK).requires(Items.PAPER).requires(Items.PAPER).requires(Items.IRON_NUGGET).requires(Items.IRON_NUGGET)
                        .save(pvd, getID(CEItems.TRAINING_ARROW));
        unlock(pvd, ShapedRecipeBuilder.shaped(RecipeCategory.MISC, CEItems.OCEAN_ARROW, 4)::unlockedBy, Items.ARROW)
                .pattern(" X ").pattern("XAX").pattern(" X ")
                .define('X', CCItems.OCEAN_INGOT)
                .define('A', ItemTags.ARROWS)
                .save(pvd);
        unlock(pvd, ShapedRecipeBuilder.shaped(RecipeCategory.MISC, CEItems.FRAGMENT_ARROW, 4)::unlockedBy, Items.ARROW)
                .pattern(" X ").pattern("XAX").pattern(" X ")
                .define('X', CCItems.WARDEN_SCLERITE)
                .define('A', ItemTags.ARROWS)
                .save(pvd);
        unlock(pvd, ShapedRecipeBuilder.shaped(RecipeCategory.MISC, CEItems.ABYSS_ARROW, 4)::unlockedBy, Items.ARROW)
                .pattern(" X ").pattern("XAX").pattern(" X ")
                .define('X', CCItems.VOID_ESSENCE)
                .define('A', ItemTags.ARROWS)
                .save(pvd);
        unlock(pvd, ShapedRecipeBuilder.shaped(RecipeCategory.MISC, CEItems.GUARDIAN_ARROW, 4)::unlockedBy, Items.ARROW)
                .pattern(" X ").pattern("XAX").pattern(" X ")
                .define('X', CCItems.REINFORCED_OCEAN_INGOT)
                .define('A', ItemTags.ARROWS)
                .save(pvd);
        unlock(pvd, ShapedRecipeBuilder.shaped(RecipeCategory.MISC, CEItems.VIRTUAL_GOLD_ARROW)::unlockedBy, Items.ARROW)
                .pattern(" X ").pattern("XAX").pattern(" X ")
                .define('X', CCItems.VIRTUAL_GOLD_NUGGET)
                .define('A', ItemTags.ARROWS)
                .save(pvd);
        unlock(pvd, ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, CEItems.BLACK_FLAME_ARROW, 2)::unlockedBy, Items.ARROW)
                .requires(ItemTags.ARROWS).requires(Items.TORCH).requires(Items.SOUL_SAND).requires(CCItems.DEATH_ESSENCE)
                .save(pvd);
        unlock(pvd, ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, CEItems.ENDER_ARROW)::unlockedBy, Items.ARROW)
                .requires(ItemTags.ARROWS).requires(Items.ENDER_PEARL)
                .save(pvd);
        unlock(pvd, ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, CEItems.CUPID_ARROW)::unlockedBy, Items.ARROW)
                .requires(ItemTags.ARROWS).requires(Items.GOLD_INGOT).requires(ItemTags.FLOWERS)
                .save(pvd);
        // misc
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.RESONANT_RUIN_DAGGER.asStack())
                .material(CCItems.MIDNIGHT_FRAGMENT).material(Items.COAL).material(Items.IRON_INGOT)
                .material(Items.ECHO_SHARD)::unlockedBy, CCItems.MIDNIGHT_FRAGMENT.get())
                .save(pvd, getID(CEItems.RESONANT_RUIN_DAGGER));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.ABYSS_SACRIFICE_DAGGER.asStack())
                .material(CCItems.DEATH_ESSENCE).material(Items.LAPIS_LAZULI).material(Items.ENDER_PEARL)
                .material(Items.NETHERITE_SCRAP)::unlockedBy, CCItems.DEATH_ESSENCE.get())
                .save(pvd, getID(CEItems.ABYSS_SACRIFICE_DAGGER));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.SENBONZAKURA.asStack())
                .material(CCItems.SAKURA_STEEL).material(CCItems.SAKURA_FRAGMENT).material(Items.EMERALD)
                .material(Items.CHERRY_LEAVES)::unlockedBy, CCItems.SAKURA_STEEL.get())
                .save(pvd, getID(CEItems.SENBONZAKURA));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.BUBBLING_SCEPTER.asStack())
                .material(CCItems.OCEAN_INGOT).material(CCItems.OCEAN_ESSENCE).material(Items.HEART_OF_THE_SEA)
                .material(Items.PRISMARINE_CRYSTALS)::unlockedBy, CCItems.OCEAN_INGOT.get())
                .save(pvd, getID(CEItems.BUBBLING_SCEPTER));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.GEAR_ESSENCE_PLATE.get(), CEItems.QINGMING_SWORD_CASE.asStack())
                .material(CEItems.GLINTSTONE_DIAMOND).material(Items.ENDER_PEARL).material(Items.IRON_SWORD)
                .material(Items.WARPED_PLANKS)::unlockedBy, CEItems.GLINTSTONE_DIAMOND.get())
                .save(pvd, getID(CEItems.QINGMING_SWORD_CASE));
        // melee
        unlock(pvd, new CEForgeRecipeBuilder(Items.STICK, CEItems.SAKURA_BLADE.asStack())
                .material(CCItems.SAKURA_STEEL).material(Items.EMERALD).material(Items.FLINT)::unlockedBy, CCItems.SAKURA_STEEL.get())
                .save(pvd, getID(CEItems.SAKURA_BLADE));
        unlock(pvd, new CEForgeRecipeBuilder(Items.STICK, CEItems.CHERRY_THORN.asStack())
                .material(CCItems.SAKURA_FRAGMENT).material(Items.PINK_PETALS).material(Items.FLINT)::unlockedBy, CCItems.SAKURA_FRAGMENT.get())
                .save(pvd, getID(CEItems.CHERRY_THORN));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.SAKURA_EDGE.asStack())
                .material(CCItems.SAKURA_STEEL).material(Items.EMERALD).material(Items.CHERRY_LEAVES)::unlockedBy, CCItems.SAKURA_STEEL.get())
                .save(pvd, getID(CEItems.SAKURA_EDGE));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.FALLEN_SAKURA.asStack())
                .material(CCItems.SAKURA_STEEL).material(CCItems.SAKURA_FRAGMENT).material(Items.CHERRY_LEAVES)
                .material(Items.PHANTOM_MEMBRANE)::unlockedBy, CCItems.SAKURA_STEEL.get())
                .save(pvd, getID(CEItems.FALLEN_SAKURA));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.PETAL_REAPER.asStack())
                .material(CCItems.SAKURA_STEEL).material(Items.WITHER_ROSE).material(Items.CHERRY_LEAVES)
                .material(Items.IRON_INGOT)::unlockedBy, CCItems.SAKURA_STEEL.get())
                .save(pvd, getID(CEItems.PETAL_REAPER));
        unlock(pvd, new CEForgeRecipeBuilder(Items.STICK, CEItems.TIDE_FANG.asStack())
                .material(CCItems.OCEAN_INGOT).material(Items.PRISMARINE_SHARD).material(Items.KELP)::unlockedBy, CCItems.OCEAN_INGOT.get())
                .save(pvd, getID(CEItems.TIDE_FANG));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.CORAL_EDGE.asStack())
                .material(CCItems.OCEAN_ESSENCE).material(Items.PRISMARINE_CRYSTALS).material(Items.BRAIN_CORAL)::unlockedBy, CCItems.OCEAN_ESSENCE.get())
                .save(pvd, getID(CEItems.CORAL_EDGE));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.RIPTIDE_BLADE.asStack())
                .material(CCItems.OCEAN_INGOT).material(Items.NAUTILUS_SHELL).material(Items.PRISMARINE_CRYSTALS)::unlockedBy, CCItems.OCEAN_INGOT.get())
                .save(pvd, getID(CEItems.RIPTIDE_BLADE));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.PRISMARINE_EDGE.asStack())
                .material(CCItems.OCEAN_INGOT).material(Items.PRISMARINE_SHARD).material(Items.INK_SAC)::unlockedBy, CCItems.OCEAN_INGOT.get())
                .save(pvd, getID(CEItems.PRISMARINE_EDGE));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.TSUNAMI_GREATSWORD.asStack())
                .material(Items.HEART_OF_THE_SEA).material(CCItems.OCEAN_ESSENCE).material(Items.PRISMARINE_CRYSTALS)
                .material(Items.SPONGE)::unlockedBy, Items.HEART_OF_THE_SEA)
                .save(pvd, getID(CEItems.TSUNAMI_GREATSWORD));
        unlock(pvd, new CEForgeRecipeBuilder(Items.STICK, CEItems.VIRTUAL_GOLD_DAGGER.asStack())
                .material(CCItems.VIRTUAL_GOLD_INGOT).material(Items.GOLD_NUGGET).material(Items.FLINT)::unlockedBy, CCItems.VIRTUAL_GOLD_INGOT.get())
                .save(pvd, getID(CEItems.VIRTUAL_GOLD_DAGGER));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.VIRTUAL_GOLD_SABER.asStack())
                .material(CCItems.VIRTUAL_GOLD_INGOT).material(Items.AMETHYST_SHARD).material(Items.GLOWSTONE_DUST)::unlockedBy, CCItems.VIRTUAL_GOLD_INGOT.get())
                .save(pvd, getID(CEItems.VIRTUAL_GOLD_SABER));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.VIRTUAL_GOLD_LONGSWORD.asStack())
                .material(CCItems.VIRTUAL_GOLD_INGOT).material(Items.GOLD_INGOT).material(Items.QUARTZ)::unlockedBy, CCItems.VIRTUAL_GOLD_INGOT.get())
                .save(pvd, getID(CEItems.VIRTUAL_GOLD_LONGSWORD));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.VIRTUAL_GOLD_GREATSWORD.asStack())
                .material(CCItems.VIRTUAL_GOLD_INGOT).material(CEItems.GLINTSTONE_DIAMOND).material(Items.GOLD_BLOCK)
                .material(Items.QUARTZ)::unlockedBy, CCItems.VIRTUAL_GOLD_INGOT.get())
                .save(pvd, getID(CEItems.VIRTUAL_GOLD_GREATSWORD));
        unlock(pvd, new CEForgeRecipeBuilder(Items.STICK, CEItems.DECEITFUL_BLADE.asStack())
                .material(CCItems.VIRTUAL_GOLD_INGOT).material(Items.REDSTONE).material(Items.FLINT)::unlockedBy, CCItems.SAKURA_STEEL.get())
                .save(pvd, getID(CEItems.DECEITFUL_BLADE));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.UNDEAD_SWORD.asStack())
                .material(Items.EMERALD).material(Items.GLOWSTONE_DUST).material(Items.NETHERITE_SCRAP)
                .material(Items.BONE)::unlockedBy, CEItems.REINFORCED_GRIP.get())
                .save(pvd, getID(CEItems.UNDEAD_SWORD));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.BLANKING_DAGGER.asStack())
                .material(Items.CHARCOAL).material(Items.LAPIS_LAZULI).material(Items.ENDER_PEARL)
                .material(Items.OBSIDIAN).material(Items.IRON_INGOT)::unlockedBy, CEItems.REINFORCED_GRIP.get())
                .save(pvd, getID(CEItems.BLANKING_DAGGER));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.ABYSS_WHISPER.asStack())
                .material(Items.NETHERITE_SCRAP).material(CCItems.TREASURE_FRAGMENT).material(CCItems.VIRTUAL_GOLD_NUGGET)
                .material(ItemTags.COALS)::unlockedBy, CEItems.REINFORCED_GRIP.get())
                .save(pvd, getID(CEItems.ABYSS_WHISPER));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.ARTIFACT_DESIGN.get(), CEItems.TERRA_BROADSWORD.asStack())
                .material(Items.NETHERITE_SCRAP).material(CCItems.EARTH_CORE).material(Items.BOOK).material(Items.POLISHED_DEEPSLATE)
                .material(Items.OBSIDIAN)::unlockedBy, CEItems.ARTIFACT_DESIGN.get())
                .save(pvd, getID(CEItems.TERRA_BROADSWORD));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.BRIGHT_PROPHECY.asStack())
                .material(Items.GLOWSTONE).material(CCItems.FIRE_ESSENCE).material(Items.GOLD_INGOT)::unlockedBy, CEItems.REINFORCED_GRIP.get())
                .save(pvd, getID(CEItems.BRIGHT_PROPHECY));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.SHADY_DEAP.asStack())
                .material(Items.WITHER_SKELETON_SKULL).material(CCItems.TREASURE_FRAGMENT)
                .material(Items.COAL_BLOCK).material(CCItems.MIDNIGHT_FRAGMENT)::unlockedBy, CEItems.REINFORCED_GRIP.get())
                .save(pvd, getID(CEItems.SHADY_DEAP));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.ARTIFACT_DESIGN.get(), CEItems.GIANT_SKELETON.asStack())
                .material(Items.BONE_BLOCK).material(Items.BONE_BLOCK).material(Items.BONE)
                .material(CCItems.DEATH_ESSENCE)::unlockedBy, CEItems.ARTIFACT_DESIGN.get())
                .save(pvd, getID(CEItems.GIANT_SKELETON));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.BLOOD_BINDING.asStack())
                .material(Items.EXPERIENCE_BOTTLE).material(Items.ROTTEN_FLESH).material(CCItems.HEART_FRAGMENT)
                .material(Items.BLAZE_POWDER)::unlockedBy, CEItems.REINFORCED_GRIP.get())
                .save(pvd, getID(CEItems.BLOOD_BINDING));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.CRYSTAL_SWORD.asStack())
                .material(Items.AMETHYST_SHARD).material(Items.AMETHYST_BLOCK).material(CCItems.TREASURE_FRAGMENT)
                .material(Items.IRON_INGOT)::unlockedBy, CEItems.REINFORCED_GRIP.get())
                .save(pvd, getID(CEItems.CRYSTAL_SWORD));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.ARTIFACT_DESIGN.get(), CEItems.HEAVEN_GIFT.asStack())
                .material(Items.GOLDEN_APPLE).material(Items.GLOWSTONE_DUST).material(CCItems.PURE_NETHER_STAR)
                .material(Items.GOLD_INGOT)::unlockedBy, CEItems.ARTIFACT_DESIGN.get())
                .save(pvd, getID(CEItems.HEAVEN_GIFT));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.AVARICE_BLADE.asStack())
                .material(Items.GOLDEN_APPLE).material(Items.GOLD_BLOCK).material(CCItems.TREASURE_FRAGMENT)
                .material(Items.EMERALD)::unlockedBy, CEItems.REINFORCED_GRIP.get())
                .save(pvd, getID(CEItems.AVARICE_BLADE));
        unlock(pvd, new CEForgeRecipeBuilder(Items.DIAMOND_SWORD, CEItems.JAZZ_DAGGER.asStack())
                .material(Items.AMETHYST_SHARD).material(Items.BOOK).material(Items.GLOW_INK_SAC)
                .material(CCItems.TREASURE_FRAGMENT)::unlockedBy, Items.DIAMOND_SWORD)
                .save(pvd, getID(CEItems.JAZZ_DAGGER));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.BLOODCLOT_SWORD.asStack())
                .material(CCItems.HEART_FRAGMENT).material(Items.ROTTEN_FLESH).material(Items.REDSTONE)
                .material(Items.BLAZE_POWDER)::unlockedBy, CCItems.HEART_FRAGMENT.get())
                .save(pvd, getID(CEItems.BLOODCLOT_SWORD));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.ARTIFACT_DESIGN.get(), CEItems.BRILLIANT_GLORY.asStack())
                .material(Items.GOLD_BLOCK).material(Items.GLOWSTONE).material(CCItems.LIGHT_FRAGMENT)
                .material(CCItems.PURE_NETHER_STAR)::unlockedBy, CEItems.ARTIFACT_DESIGN.get())
                .save(pvd, getID(CEItems.BRILLIANT_GLORY));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.ARTIFACT_DESIGN.get(), CEItems.GLINTSTONE_SCYTHE.asStack())
                .material(CEItems.GLINTSTONE_DIAMOND).material(Items.GLOWSTONE).material(Items.AMETHYST_SHARD)
                .material(Items.GOLD_INGOT)::unlockedBy, CEItems.GLINTSTONE_DIAMOND.get())
                .save(pvd, getID(CEItems.GLINTSTONE_SCYTHE));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.PAST_PHANTOM.asStack())
                .material(Items.PHANTOM_MEMBRANE).material(Items.ENDER_PEARL).material(Items.AMETHYST_SHARD)
                .material(Items.GOLD_INGOT)::unlockedBy, Items.PHANTOM_MEMBRANE)
                .save(pvd, getID(CEItems.PAST_PHANTOM));
        // upgrade
        unlock(pvd, new CEForgeRecipeBuilder(CETagGen.UPGRADEABLE_MELEE, ItemStack.EMPTY)
                .material(Items.IRON_INGOT).material(Items.COPPER_INGOT).material(Items.COPPER_INGOT)
                .material(Items.FLINT).material(Items.GUNPOWDER).material(Items.GUNPOWDER)
                ::unlockedBy, Items.IRON_INGOT).isUpgrade(5)
                .save(pvd, CelestialEquipments.loc("upgrade/melee_upgrade_5"));
        unlock(pvd, new CEForgeRecipeBuilder(CETagGen.UPGRADEABLE_MELEE, ItemStack.EMPTY)
                .material(Items.GOLD_NUGGET).material(Items.LAPIS_LAZULI).material(Items.REDSTONE)
                .material(Items.BONE).material(Items.BLAZE_POWDER)::unlockedBy,
                Items.IRON_INGOT).isUpgrade(10)
                .save(pvd, CelestialEquipments.loc("upgrade/melee_upgrade_10"));
        unlock(pvd, new CEForgeRecipeBuilder(CETagGen.UPGRADEABLE_MELEE, ItemStack.EMPTY)
                .material(Items.GOLD_INGOT).material(Items.AMETHYST_SHARD).material(Items.BONE_BLOCK)
                .material(Items.NETHERITE_SCRAP)::unlockedBy, Items.IRON_INGOT).isUpgrade(20)
                .save(pvd, CelestialEquipments.loc("upgrade/melee_upgrade_20"));
        // bow
        unlock(pvd, new CEForgeRecipeBuilder(Items.BOW, CEItems.ELVEN_BOW.asStack())
                .material(Items.EMERALD).material(CCItems.TREASURE_FRAGMENT).material(Items.LEATHER)
                .material(Items.VINE).material(ItemTags.LEAVES)::unlockedBy, Items.BOW)
                .save(pvd, getID(CEItems.ELVEN_BOW));
        unlock(pvd, new CEForgeRecipeBuilder(Items.BOW, CEItems.SUN_FLAME.asStack())
                .material(Items.BLAZE_POWDER).material(CCItems.FIRE_ESSENCE).material(Items.OBSIDIAN)
                .material(Items.GOLD_INGOT).material(Items.LAVA_BUCKET)::unlockedBy, Items.BOW)
                .save(pvd, getID(CEItems.SUN_FLAME));
        unlock(pvd, new CEForgeRecipeBuilder(Items.BOW, CEItems.DARK_CROW.asStack())
                .material(Items.ENDER_PEARL).material(CCItems.MIDNIGHT_FRAGMENT).material(Items.LAPIS_LAZULI)
                .material(Items.QUARTZ)::unlockedBy, Items.BOW)
                .save(pvd, getID(CEItems.DARK_CROW));
        unlock(pvd, new CEForgeRecipeBuilder(Items.BOW, CEItems.EMERALD_WIND.asStack())
                .material(Items.ENDER_PEARL).material(Items.EMERALD).material(Items.GOLD_INGOT)
                .material(CCItems.TREASURE_FRAGMENT)::unlockedBy, Items.BOW)
                .save(pvd, getID(CEItems.EMERALD_WIND));
        unlock(pvd, new CEForgeRecipeBuilder(Items.BOW, CEItems.POLAR_SHADOW.asStack())
                .material(Items.FEATHER).material(Items.NETHERITE_SCRAP).material(Items.COPPER_INGOT)
                .material(CCItems.MIDNIGHT_FRAGMENT).material(CEItems.ARTIFACT_DESIGN)::unlockedBy, Items.BOW)
                .save(pvd, getID(CEItems.POLAR_SHADOW));
        unlock(pvd, new CEForgeRecipeBuilder(Items.BOW, CEItems.HEAVEN_BOW.asStack())
                .material(Items.IRON_INGOT).material(Items.QUARTZ).material(Items.GOLD_INGOT)
                .material(CCItems.PURE_NETHER_STAR)::unlockedBy, Items.BOW).material(CEItems.ARTIFACT_DESIGN)
                .save(pvd, getID(CEItems.HEAVEN_BOW));
        unlock(pvd, new CEForgeRecipeBuilder(Items.BOW, CEItems.FROZEN_INVASION.asStack())
                .material(Items.ICE).material(Items.QUARTZ).material(Items.DIAMOND)
                .material(CCItems.OCEAN_ESSENCE).material(Items.STRING)::unlockedBy, Items.BOW)
                .save(pvd, getID(CEItems.FROZEN_INVASION));
        // crossbow
        unlock(pvd, new CEForgeRecipeBuilder(Items.CROSSBOW, CEItems.SAKURA_BLOOM.asStack())
                .material(Items.CHERRY_LEAVES).material(CCItems.SAKURA_STEEL).material(Items.VINE)
                .material(Items.EXPERIENCE_BOTTLE).material(Items.GOLD_NUGGET)::unlockedBy, Items.CROSSBOW)
                .save(pvd, getID(CEItems.SAKURA_BLOOM));
        unlock(pvd, new CEForgeRecipeBuilder(Items.CROSSBOW, CEItems.VIRTUAL_GOLD_CROSSBOW.asStack())
                .material(Items.OBSIDIAN).material(CCItems.VIRTUAL_GOLD_INGOT).material(Items.NETHERITE_SCRAP)
                .material(Items.EXPERIENCE_BOTTLE)::unlockedBy, Items.CROSSBOW)
                .save(pvd, getID(CEItems.VIRTUAL_GOLD_CROSSBOW));
        unlock(pvd, new CEForgeRecipeBuilder(Items.CROSSBOW, CEItems.SONIC_CROSSBOW.asStack())
                .material(Items.OBSIDIAN).material(Items.ECHO_SHARD).material(CCItems.MIDNIGHT_FRAGMENT)
                .material(Items.EXPERIENCE_BOTTLE).material(CEItems.ARTIFACT_DESIGN)::unlockedBy, Items.CROSSBOW)
                .save(pvd, getID(CEItems.SONIC_CROSSBOW));
        unlock(pvd, new CEForgeRecipeBuilder(Items.CROSSBOW, CEItems.GLINTSTONE_RESONANCE.asStack())
                .material(Items.COPPER_INGOT).material(Items.ECHO_SHARD).material(CCItems.LIGHT_FRAGMENT)
                .material(Items.EXPERIENCE_BOTTLE).material(CEItems.GLINTSTONE_DIAMOND)::unlockedBy, Items.CROSSBOW)
                .save(pvd, getID(CEItems.GLINTSTONE_RESONANCE));
        unlock(pvd, new CEForgeRecipeBuilder(Items.CROSSBOW, CEItems.FUTURE_VOICE.asStack())
                .material(Items.NOTE_BLOCK).material(Items.ECHO_SHARD).material(Items.DIAMOND)
                .material(Items.CYAN_DYE).material(Items.PINK_DYE)::unlockedBy, Items.CROSSBOW)
                .save(pvd, getID(CEItems.FUTURE_VOICE));
        // upgrade
        unlock(pvd, new CEForgeRecipeBuilder(CETagGen.UPGRADEABLE_RANGED)
                .material(Items.BOOK).material(Items.GOLD_INGOT).material(Items.QUARTZ)
                .material(Items.FLINT).material(Items.GUNPOWDER)::unlockedBy, Items.GOLD_INGOT).isUpgrade(5)
                .save(pvd, CelestialEquipments.loc("upgrade/ranged_upgrade_5"));
        unlock(pvd, new CEForgeRecipeBuilder(CETagGen.UPGRADEABLE_RANGED)
                .material(Items.DIAMOND).material(Items.REDSTONE_BLOCK).material(Items.EXPERIENCE_BOTTLE)
                .material(Items.BOOK).material(Items.BLAZE_POWDER)::unlockedBy, Items.IRON_INGOT).isUpgrade(10)
                .save(pvd, CelestialEquipments.loc("upgrade/ranged_upgrade_10"));
        unlock(pvd, new CEForgeRecipeBuilder(CETagGen.UPGRADEABLE_RANGED)
                .material(Items.ENDER_PEARL).material(Items.AMETHYST_SHARD).material(CCItems.HEART_FRAGMENT)
                .material(Items.NETHERITE_SCRAP)::unlockedBy, Items.GOLD_INGOT).isUpgrade(20)
                .save(pvd, CelestialEquipments.loc("upgrade/ranged_upgrade_20"));
        // digger
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.GRAVEDIGGERS_HELPER.asStack())
                .material(Items.ENDER_PEARL).material(Items.IRON_INGOT).material(Items.REDSTONE)
                .material(Items.INK_SAC)::unlockedBy, CEItems.REINFORCED_GRIP.get())
                .save(pvd, getID(CEItems.GRAVEDIGGERS_HELPER));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.ARTIFACT_DESIGN.get(), CEItems.RADIANT_TREASURE.asStack())
                .material(Items.GOLD_BLOCK).material(Items.DIAMOND).material(Items.EXPERIENCE_BOTTLE)
                .material(CCItems.VIRTUAL_GOLD_INGOT).material(CCItems.LIGHT_FRAGMENT)::unlockedBy, CEItems.ARTIFACT_DESIGN.get())
                .save(pvd, getID(CEItems.RADIANT_TREASURE));
        unlock(pvd, new CEForgeRecipeBuilder(Items.NETHERITE_AXE, CEItems.ENDER_THROWING_AXE.asStack())
                .material(Items.ENDER_PEARL).material(Items.CHORUS_FRUIT).material(Items.EXPERIENCE_BOTTLE)
                .material(CCItems.MIDNIGHT_FRAGMENT).material(CEItems.REINFORCED_GRIP)::unlockedBy, Items.NETHERITE_AXE)
                .save(pvd, getID(CEItems.ENDER_THROWING_AXE));
        unlock(pvd, new CEForgeRecipeBuilder(Items.DIAMOND_PICKAXE, CEItems.GLINTSTONE_PICKAXE.asStack())
                .material(CEItems.GLINTSTONE_DIAMOND).material(Items.GLOWSTONE)::unlockedBy, Items.DIAMOND_PICKAXE)
                .save(pvd, getID(CEItems.GLINTSTONE_PICKAXE));
        unlock(pvd, new CEForgeRecipeBuilder(Items.DIAMOND_AXE, CEItems.GLINTSTONE_AXE.asStack())
                .material(CEItems.GLINTSTONE_DIAMOND).material(Items.GLOWSTONE)::unlockedBy, Items.DIAMOND_AXE)
                .save(pvd, getID(CEItems.GLINTSTONE_AXE));
        unlock(pvd, new CEForgeRecipeBuilder(Items.DIAMOND_HOE, CEItems.GLINTSTONE_HOE.asStack())
                .material(CEItems.GLINTSTONE_DIAMOND).material(Items.GLOWSTONE)::unlockedBy, Items.DIAMOND_HOE)
                .save(pvd, getID(CEItems.GLINTSTONE_HOE));
        unlock(pvd, new CEForgeRecipeBuilder(Items.DIAMOND_SHOVEL, CEItems.GLINTSTONE_SHOVEL.asStack())
                .material(CEItems.GLINTSTONE_DIAMOND).material(Items.GLOWSTONE)::unlockedBy, Items.DIAMOND_SHOVEL)
                .save(pvd, getID(CEItems.GLINTSTONE_SHOVEL));
        unlock(pvd, new CEForgeRecipeBuilder(Items.GOLDEN_HOE, CEItems.LIFE_HOE.asStack())
                .material(CCItems.HEART_FRAGMENT).material(Items.REDSTONE)::unlockedBy, Items.GOLDEN_HOE)
                .save(pvd, getID(CEItems.LIFE_HOE));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.FINAL_SHOVEL.asStack())
                .material(CCItems.SHULKER_SCRAP).material(Items.IRON_INGOT)::unlockedBy, CEItems.REINFORCED_GRIP.get())
                .save(pvd, getID(CEItems.FINAL_SHOVEL));
        unlock(pvd, new CEForgeRecipeBuilder(Items.SHEARS, CEItems.FASHION_SCISSORS.asStack())
                .material(CCItems.LIGHT_FRAGMENT).material(Items.REDSTONE).material(Items.GLOWSTONE_DUST)::unlockedBy, Items.SHEARS)
                .save(pvd, getID(CEItems.FASHION_SCISSORS));
        // upgrade
        unlock(pvd, new CEForgeRecipeBuilder(CETagGen.UPGRADEABLE_DIGGER)
                .material(Items.STONE_BRICKS).material(Items.COAL).material(Items.COPPER_INGOT)
                .material(Items.FLINT).material(Items.GUNPOWDER)::unlockedBy, Items.COPPER_INGOT).isUpgrade(5)
                .save(pvd, CelestialEquipments.loc("upgrade/digger_upgrade_5"));
        unlock(pvd, new CEForgeRecipeBuilder(CETagGen.UPGRADEABLE_DIGGER)
                .material(Items.REDSTONE_BLOCK).material(Items.BRICK).material(Items.BLACKSTONE)
                .material(Items.BLAZE_POWDER)::unlockedBy, Items.REDSTONE_BLOCK).isUpgrade(10)
                .save(pvd, CelestialEquipments.loc("upgrade/digger_upgrade_10"));
        unlock(pvd, new CEForgeRecipeBuilder(CETagGen.UPGRADEABLE_DIGGER)
                .material(Items.DIAMOND).material(Items.REDSTONE_BLOCK).material(CCItems.LIGHT_FRAGMENT)
                .material(Items.EXPERIENCE_BOTTLE)::unlockedBy, Items.DIAMOND).isUpgrade(20)
                .save(pvd, CelestialEquipments.loc("upgrade/digger_upgrade_20"));
        // trident
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.OCEAN_TIDE.asStack())
                .material(Items.DIAMOND).material(Items.HEART_OF_THE_SEA).material(Items.LAPIS_LAZULI)
                .material(Items.ENCHANTED_BOOK)::unlockedBy, CEItems.REINFORCED_GRIP.get())
                .save(pvd, getID(CEItems.OCEAN_TIDE));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.POSEIDON_WRATH.asStack())
                .material(Items.LIGHTNING_ROD).material(Items.EXPERIENCE_BOTTLE).material(Items.GOLD_INGOT)
                .material(Items.DIAMOND)::unlockedBy, CEItems.REINFORCED_GRIP.get())
                .save(pvd, getID(CEItems.POSEIDON_WRATH));
        unlock(pvd, new CEForgeRecipeBuilder(CEItems.REINFORCED_GRIP.get(), CEItems.ABYSSAL_DISASTER.asStack())
                .material(CCItems.DEATH_ESSENCE).material(Items.AMETHYST_BLOCK).material(Items.LAPIS_LAZULI)
                .material(Items.ECHO_SHARD)::unlockedBy, CEItems.REINFORCED_GRIP.get())
                .save(pvd, getID(CEItems.ABYSSAL_DISASTER));
        // upgrade
        unlock(pvd, new CEForgeRecipeBuilder(CETagGen.UPGRADEABLE_TRIDENTS)
                .material(Items.PUFFERFISH).material(Items.IRON_INGOT).material(Items.SUGAR)
                .material(Items.FLINT)::unlockedBy, Items.PUFFERFISH).isUpgrade(5)
                .save(pvd, CelestialEquipments.loc("upgrade/trident_upgrade_5"));
        unlock(pvd, new CEForgeRecipeBuilder(CETagGen.UPGRADEABLE_TRIDENTS)
                .material(Items.TROPICAL_FISH).material(Items.IRON_BLOCK).material(Items.GOLD_INGOT)
                .material(Items.GLASS)::unlockedBy, Items.TROPICAL_FISH).isUpgrade(10)
                .save(pvd, CelestialEquipments.loc("upgrade/trident_upgrade_10"));
        unlock(pvd, new CEForgeRecipeBuilder(CETagGen.UPGRADEABLE_TRIDENTS)
                .material(Items.DIAMOND).material(Items.BOOK).material(Items.SANDSTONE)
                .material(Items.NAUTILUS_SHELL)::unlockedBy, Items.DIAMOND).isUpgrade(20)
                .save(pvd, CelestialEquipments.loc("upgrade/trident_upgrade_20"));
        // armor
        forgeArmor(pvd, Items.LEATHER_HELMET, CEItems.CELESTIAL_WITCH.getHelmet(),
                CCItems.LIGHT_FRAGMENT, Items.AMETHYST_SHARD);
        forgeArmor(pvd, Items.LEATHER_CHESTPLATE, CEItems.CELESTIAL_WITCH.getChestplate(),
                CCItems.LIGHT_FRAGMENT, Items.AMETHYST_SHARD, Items.GLOWSTONE_DUST);
        forgeArmor(pvd, Items.LEATHER_LEGGINGS, CEItems.CELESTIAL_WITCH.getLeggings(),
                CCItems.LIGHT_FRAGMENT, Items.AMETHYST_SHARD, Items.GLOWSTONE_DUST);
        forgeArmor(pvd, Items.LEATHER_BOOTS, CEItems.CELESTIAL_WITCH.getBoots(),
                CCItems.LIGHT_FRAGMENT, Items.GLOWSTONE_DUST);

        forgeArmor(pvd, Items.IRON_HELMET, CEItems.EARTH_KNIGHT.getHelmet(),
                CCItems.EARTH_CORE, Items.OBSIDIAN);
        forgeArmor(pvd, Items.IRON_CHESTPLATE, CEItems.EARTH_KNIGHT.getChestplate(),
                CCItems.EARTH_CORE, Items.OBSIDIAN, Items.IRON_BLOCK);
        forgeArmor(pvd, Items.IRON_LEGGINGS, CEItems.EARTH_KNIGHT.getLeggings(),
                CCItems.EARTH_CORE, Items.OBSIDIAN, Items.IRON_BLOCK);
        forgeArmor(pvd, Items.IRON_BOOTS, CEItems.EARTH_KNIGHT.getBoots(),
                CCItems.EARTH_CORE, Items.IRON_BLOCK);

        forgeArmor(pvd, Items.LEATHER_HELMET, CEItems.CHASING_SUMMER.getHelmet(),
                CCItems.SAKURA_FRAGMENT, Items.PINK_PETALS);
        forgeArmor(pvd, Items.LEATHER_CHESTPLATE, CEItems.CHASING_SUMMER.getChestplate(),
                CCItems.SAKURA_FRAGMENT, Items.PINK_PETALS, Items.PHANTOM_MEMBRANE);
        forgeArmor(pvd, Items.LEATHER_LEGGINGS, CEItems.CHASING_SUMMER.getLeggings(),
                CCItems.SAKURA_FRAGMENT, Items.PINK_PETALS, Items.PHANTOM_MEMBRANE);
        forgeArmor(pvd, Items.LEATHER_BOOTS, CEItems.CHASING_SUMMER.getBoots(),
                CCItems.SAKURA_FRAGMENT, Items.PHANTOM_MEMBRANE);

        forgeArmor(pvd, Items.DIAMOND_HELMET, CEItems.MORTAL_SHADOW.getHelmet(),
                CCItems.MIDNIGHT_FRAGMENT, Items.ECHO_SHARD);
        forgeArmor(pvd, Items.DIAMOND_CHESTPLATE, CEItems.MORTAL_SHADOW.getChestplate(),
                CCItems.MIDNIGHT_FRAGMENT, Items.OBSIDIAN, Items.ECHO_SHARD);
        forgeArmor(pvd, Items.DIAMOND_LEGGINGS, CEItems.MORTAL_SHADOW.getLeggings(),
                CCItems.MIDNIGHT_FRAGMENT, Items.OBSIDIAN, Items.ECHO_SHARD);
        forgeArmor(pvd, Items.DIAMOND_BOOTS, CEItems.MORTAL_SHADOW.getBoots(),
                CCItems.MIDNIGHT_FRAGMENT, Items.ECHO_SHARD);

        forgeArmor(pvd, Items.IRON_HELMET, CEItems.DEEP_GUARDIAN.getHelmet(),
                CCItems.OCEAN_INGOT, Items.PRISMARINE_CRYSTALS);
        forgeArmor(pvd, Items.IRON_CHESTPLATE, CEItems.DEEP_GUARDIAN.getChestplate(),
                CCItems.OCEAN_INGOT, CCItems.REINFORCED_OCEAN_INGOT, Items.PRISMARINE_CRYSTALS);
        forgeArmor(pvd, Items.IRON_LEGGINGS, CEItems.DEEP_GUARDIAN.getLeggings(),
                CCItems.OCEAN_INGOT, CCItems.REINFORCED_OCEAN_INGOT, Items.PRISMARINE_CRYSTALS);
        forgeArmor(pvd, Items.IRON_BOOTS, CEItems.DEEP_GUARDIAN.getBoots(),
                CCItems.OCEAN_INGOT, Items.PRISMARINE_CRYSTALS);
    }

    private static void forgeArmor(RegistrateRecipeProvider pvd, Item base, ItemEntry<? extends Item> output,
                                   ItemLike... materials) {
        CEForgeRecipeBuilder builder = new CEForgeRecipeBuilder(base, output.asStack());
        for (ItemLike material : materials) {
            builder.material(material);
        }
        unlock(pvd, builder::unlockedBy, base).save(pvd, getID(output));
    }

    public static ResourceLocation getID(ItemLike item, String path) {
        ResourceLocation id = RecipeBuilder.getDefaultRecipeId(item);
        return id.withPath(id.getPath() + path);
    }

    public static ResourceLocation getID(ItemLike item) {
        return getID(item, "");
    }
}
