package com.emanoelcarlos.projecte164;

import cpw.mods.fml.common.Mod;
import cpw.mods.fml.common.event.FMLInitializationEvent;
import cpw.mods.fml.common.event.FMLPreInitializationEvent;

/**
 * Ponto de entrada do mod para Minecraft Forge 1.6.4.
 * A implementação de EMC e os conteúdos serão adicionados em etapas posteriores.
 */
@Mod(
    modid = ProjectE164.MOD_ID,
    name = ProjectE164.MOD_NAME,
    version = ProjectE164.VERSION
)
public class ProjectE164 {
    public static final String MOD_ID = "projecte164";
    public static final String MOD_NAME = "ProjectE 1.6.4 Port";
    public static final String VERSION = "0.1.0";

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        // Próxima etapa: configuração e registro dos primeiros conteúdos.
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        // Próxima etapa: receitas e integração dos sistemas do mod.
    }
}
