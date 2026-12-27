package com.xiaoyue.celestial_equipments.compat;

import com.xiaoyue.celestial_equipments.CelestialEquipments;
import com.xiaoyue.celestial_equipments.content.container.CEForgeTableScreen;
import com.xiaoyue.celestial_equipments.content.recipes.CEForgeRecipe;
import com.xiaoyue.celestial_equipments.data.CEGMLProvider;
import com.xiaoyue.celestial_equipments.register.CEBlocks;
import com.xiaoyue.celestial_equipments.register.CERecipes;
import dev.xkmc.l2library.util.Proxy;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;

import java.util.List;

@JeiPlugin
public class CEJeiPlugin implements IModPlugin {

    public static final ResourceLocation ID = CelestialEquipments.loc("main");
    public final ForgeRecipeCategory CE_FORGE = new ForgeRecipeCategory();

    @Override
    public ResourceLocation getPluginUid() {
        return ID;
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(CE_FORGE.init(registration.getJeiHelpers()));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        Level level = Proxy.getClientWorld();
        if (level == null) {
            CelestialEquipments.LOGGER.error("JEI forge recipes: client world is not available");
            return;
        }
        List<CEForgeRecipe> recipes = level.getRecipeManager().getAllRecipesFor(CERecipes.RT_FORGE.get());
        registration.addRecipes(CE_FORGE.getRecipeType(), recipes);
        long upgrade = recipes.stream().filter(CEForgeRecipe::isUpgrade).count();
        CelestialEquipments.LOGGER.info("JEI forge recipes: {} total, {} upgrade", recipes.size(), upgrade);
        for (CEForgeRecipe recipe : recipes) {
            if (recipe.isUpgrade) {
                CelestialEquipments.LOGGER.info("JEI upgrade recipe {}: input {}, tag {}, materials {}, condition {}, output {}",
                        recipe.getId(), recipe.input == null ? "null" : recipe.input.getItems().length + " items",
                        recipe.inputTag, recipe.materials == null ? 0 : recipe.materials.size(),
                        recipe.levelCondition, recipe.output);
            }
        }
        CEGMLProvider.addInfo(registration::addItemStackInfo);
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(CEBlocks.ASSEMBLY_TABLE.asStack(), CE_FORGE.getRecipeType());
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        registration.addRecipeClickArea(CEForgeTableScreen.class, 110, 32, 24, 17, CE_FORGE.getRecipeType());
    }
}
