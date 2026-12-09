package com.example.dupecommand;

import net.fabricmc.api.ModInitializer;

public class DupeCommandMod implements ModInitializer {
    public static final String MOD_ID = "dupecommand";

    @Override
    public void onInitialize() {
        ModCommands.init();
    }
}
