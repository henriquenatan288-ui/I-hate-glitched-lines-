package dev.nox.ihgl;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class IHGLClient implements ClientModInitializer {
    public static final String MOD_ID = "ihgl";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        IHGLConfig.load();
        LOGGER.info("I Hate Glitched Lines loaded. Vertex-format alignment patch is enabled.");
    }
}
