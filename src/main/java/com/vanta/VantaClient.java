package com.vanta;

import com.vanta.module.ModuleManager;
import com.vanta.module.other.ConfigManager;
import com.vanta.module.other.LanguageManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class VantaClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        LanguageManager.init();
        ModuleManager.init();
        ConfigManager.load();
        ClientTickEvents.END_CLIENT_TICK.register(client -> ModuleManager.tick());
        Runtime.getRuntime().addShutdownHook(new Thread(ConfigManager::save));
    }
}
