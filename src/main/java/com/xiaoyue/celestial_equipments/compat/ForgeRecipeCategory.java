package com.xiaoyue.celestial_equipments.compat;

import com.xiaoyue.celestial_equipments.CelestialEquipments;
import com.xiaoyue.celestial_equipments.content.container.CEForgeTableScreen;
import com.xiaoyue.celestial_equipments.content.recipes.CEForgeRecipe;
import com.xiaoyue.celestial_equipments.data.CETagGen;
import com.xiaoyue.celestial_equipments.register.CEBlocks;
import com.xiaoyue.celestial_equipments.utils.EquipmentUtils;
import com.xiaoyue.celestial_invoker.invoker.tooltip.SubscribeTooltip;
import com.xiaoyue.celestial_invoker.invoker.tooltip.TooltipEntry;
import dev.xkmc.l2library.serial.recipe.BaseRecipeCategory;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.helpers.IJeiHelpers;
import mezz.jei.api.recipe.IFocus;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import net.minecraft.ChatFormatting;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ForgeRecipeCategory extends BaseRecipeCategory<CEForgeRecipe, ForgeRecipeCategory> {
    public ForgeRecipeCategory() {
        super(CelestialEquipments.loc("forge_recipe"), CEForgeRecipe.class);
    }

    @SubscribeTooltip(key = "jei.forge_recipe.is_upgrade_recipe")
    public static TooltipEntry upgradeRecipeTooltip = TooltipEntry.define("This is an equipment upgrade recipe");

    @SubscribeTooltip(key = "jei.forge_recipe.upgrade_recipe_condition")
    public static TooltipEntry levelConditionTooltip = TooltipEntry.define("Applies to equipment when level is below %s level");

    public ForgeRecipeCategory init(IJeiHelpers jeiHelpers) {
        IGuiHelper guiHelper = jeiHelpers.getGuiHelper();
        icon = guiHelper.createDrawableIngredient(VanillaTypes.ITEM_STACK, CEBlocks.ASSEMBLY_TABLE.asStack());
        background = guiHelper.createDrawable(CEForgeTableScreen.TEXTURE, 5, 15, 166, 56);
        return this;
    }

    @Override
    public Component getTitle() {
        return CEForgeTableScreen.TITLE;
    }

    private static Ingredient resolveInput(CEForgeRecipe recipe) {
        Ingredient input = recipe.input;
        if (input != null && !input.isEmpty()) {
            return input;
        }
        if (recipe.inputTag != null) {
            Optional<HolderSet.Named<Item>> tag = BuiltInRegistries.ITEM.getTag(TagKey.create(Registries.ITEM, recipe.inputTag));
            if (tag.isPresent()) {
                List<ItemStack> stacks = new ArrayList<>();
                for (var holder : tag.get()) {
                    stacks.add(new ItemStack(holder));
                }
                Ingredient fromTag = Ingredient.of(stacks.stream());
                if (!fromTag.isEmpty()) {
                    return fromTag;
                }
            }
        }
        return input == null ? Ingredient.EMPTY : input;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, CEForgeRecipe recipe, IFocusGroup group) {
        Ingredient input = resolveInput(recipe);
        Ingredient output = recipe.isUpgrade ? Ingredient.EMPTY : Ingredient.of(recipe.output);
        if (recipe.isUpgrade) {
            if (group.getItemStackFocuses(RecipeIngredientRole.OUTPUT).findFirst().isPresent()) {
                return;
            }
            Optional<IFocus<ItemStack>> first = group.getItemStackFocuses(RecipeIngredientRole.INPUT).findFirst();
            if (first.isPresent()) {
                if (first.get().getTypedValue().getIngredient().is(CETagGen.NOT_UPGRADEABLE)) {
                    return;
                }
                ItemStack stack = first.get().getTypedValue().getIngredient().copy();
                int level = EquipmentUtils.getLevel(stack);
                CelestialEquipments.LOGGER.debug("JEI upgrade recipe {} with focused {} (level {}, condition {})",
                        recipe.getId(), stack.getDescriptionId(), level, recipe.levelCondition);
                if (input.test(stack) && recipe.canUpgrade(stack)) {
                    input = Ingredient.of(stack);
                    ItemStack copy = stack.copy();
                    EquipmentUtils.upLevel(copy);
                    output = Ingredient.of(copy);
                }
            } else {
                List<ItemStack> stacks = new ArrayList<>();
                for (ItemStack stack : input.getItems()) {
                    ItemStack copy = stack.copy();
                    if (recipe.canUpgrade(copy)) {
                        EquipmentUtils.upLevel(copy);
                        stacks.add(copy);
                    }
                }
                output = Ingredient.of(stacks.stream());
            }
        }
        if (!output.isEmpty()) {
            builder.addSlot(RecipeIngredientRole.OUTPUT, 138, 21)
                    .setSlotName("output")
                    .addIngredients(output);
        }
        if (recipe.isUpgrade) {
            builder.addSlot(RecipeIngredientRole.RENDER_ONLY, 138, 3)
                    .setSlotName("upgradeable").addItemStack(Items.COMPASS.getDefaultInstance())
                    .addTooltipCallback((view, list) -> {
                        list.clear();
                        list.add(upgradeRecipeTooltip.withColor(ChatFormatting.YELLOW));
                        if (recipe.levelCondition > 0) {
                            list.add(levelConditionTooltip.withColor(ChatFormatting.YELLOW, TooltipEntry.num(recipe.levelCondition)));
                        }
                        list.add(Component.empty());
                    });
        }
        builder.addSlot(RecipeIngredientRole.INPUT, 11, 21)
                .setSlotName("input")
                .addIngredients(input);
        int x = 53;
        int y = 2;
        for (int i = 0; i < 9; i++) {
            if (recipe.materials.size() > i) {
                builder.addSlot(RecipeIngredientRole.CATALYST, x + 1, y + 1)
                        .setSlotName("input" + i)
                        .addIngredients(recipe.materials.get(i));
            }
            y += 18;
            if (y >= 56) {
                y -= 54;
                x += 18;
            }
        }
    }
}
