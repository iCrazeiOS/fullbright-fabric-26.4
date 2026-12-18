package com.icraze.fullbright;

import com.mojang.blaze3d.platform.InputConstants;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;

public class Fullbright implements ClientModInitializer {
    public static final String MODID = "fullbright";

    public static final double FULLBRIGHT_GAMMA = 9999.0;
    public static final double DEFAULT_GAMMA = 1.0;

    public static final KeyMapping FULLBRIGHT_KEY = new KeyMapping(
        "key.fullbright.toggle",
        InputConstants.KEY_H,
        KeyMapping.Category.MOVEMENT
    );

    public static boolean fullbright = true;

    @Override
    public void onInitializeClient() {
        KeyMappingHelper.registerKeyMapping(FULLBRIGHT_KEY);
    }

    public static boolean fullbright() {
        if (FULLBRIGHT_KEY.consumeClick()) fullbright = !fullbright;
        return fullbright;
    }
}
