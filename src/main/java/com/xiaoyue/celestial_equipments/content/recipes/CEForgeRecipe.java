package com.xiaoyue.celestial_equipments.content.recipes;

import com.xiaoyue.celestial_equipments.register.CERecipes;
import com.xiaoyue.celestial_equipments.utils.EquipmentUtils;
import dev.xkmc.l2library.serial.recipe.BaseRecipe;
import dev.xkmc.l2serial.serialization.SerialClass;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.util.RecipeMatcher;

import java.util.ArrayList;
import java.util.List;

@SerialClass
public class CEForgeRecipe extends BaseRecipe<CEForgeRecipe, CEForgeRecipe, CEForgeRecipe.Inv> {

    @SerialClass.SerialField
    public Ingredient input;

    @SerialClass.SerialField
    public List<Ingredient> materials = new ArrayList<>();

    @SerialClass.SerialField
    public ItemStack output;

    @SerialClass.SerialField
    public boolean isUpgrade;

    @SerialClass.SerialField
    public int levelCondition;

    @SerialClass.SerialField
    public ResourceLocation inputTag;

    public CEForgeRecipe(ResourceLocation id) {
        super(id, CERecipes.RS_FORGE.get());
    }

    @Override
    public boolean matches(Inv inv, Level world) {
        if (!matchesInput(inv.getItem(0))) return false;
        List<ItemStack> stacks = new ArrayList<>();
        for (int i = 1; i < Inv.OUTPUT; i++) {
            ItemStack stack = inv.getItem(i);
            if (!stack.isEmpty()) stacks.add(stack);
        }
        return stacks.size() == materials.size() && RecipeMatcher.findMatches(stacks, materials) != null;
    }

    public boolean matchesInput(ItemStack stack) {
        return input.test(stack) && (!isUpgrade || canUpgrade(stack) && EquipmentUtils.isFullExp(stack));
    }

    public boolean canUpgrade(ItemStack stack) {
        int lv = EquipmentUtils.getLevel(stack);
        return EquipmentUtils.isUpgradable(stack.getItem()) && lv < EquipmentUtils.getMaxLevel()
                && (levelCondition == -1 || lv < levelCondition);
    }

    @Override
    public ItemStack assemble(Inv inv, RegistryAccess registryAccess) {
        return assemble(inv.getItem(0));
    }

    public ItemStack assemble(ItemStack input) {
        if (!matchesInput(input)) return ItemStack.EMPTY;
        if (!isUpgrade) return output.copy();
        ItemStack result = input.copyWithCount(1);
        EquipmentUtils.upLevel(result);
        return result;
    }

    @Override
    public boolean canCraftInDimensions(int i, int i1) {
        return true;
    }

    @Override
    public ItemStack getResultItem(RegistryAccess registryAccess) {
        return output.copy();
    }

    public boolean isUpgrade() {
        return isUpgrade;
    }

    public boolean noUpgrade() {
        return !isUpgrade;
    }

    public static class Inv extends SimpleContainer implements RecInv<CEForgeRecipe> {
        public static final int OUTPUT = 10;

        public Inv() {
            super(OUTPUT + 1);
        }
    }
}
