package net.sas.avelwinter.world.biome;


import net.minecraft.util.Identifier;
import net.sas.avelwinter.AvelWinter;
import net.sas.avelwinter.world.biome.sureface.ModMaterialRules;
import terrablender.api.Regions;
import terrablender.api.SurfaceRuleManager;
import terrablender.api.TerraBlenderApi;

public class ModTerrablenderAPI implements TerraBlenderApi {
    @Override
    public void onTerraBlenderInitialized() {
        Regions.register(new MapleForestRegion(new Identifier(AvelWinter.MOD_ID, "overworld"),20));
        Regions.register(new GinkgoForestRegion(new Identifier(AvelWinter.MOD_ID, "overworld_2"),10));


        SurfaceRuleManager.addSurfaceRules(SurfaceRuleManager.RuleCategory.OVERWORLD,AvelWinter.MOD_ID, ModMaterialRules.makeRules());
    }
}
