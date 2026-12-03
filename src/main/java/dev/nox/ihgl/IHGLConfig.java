package dev.nox.ihgl;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.entity.EntityType;

public final class IHGLConfig {
    private static final double DEFAULT_SHADOW_DISTANCE = 32.0;
    private static volatile boolean reduceDistantLivingEntityShadows = true;
    private static volatile double maxShadowDistanceSquared =
            DEFAULT_SHADOW_DISTANCE * DEFAULT_SHADOW_DISTANCE;

    private IHGLConfig() {
    }

    public static void load() {
        Path configPath = FabricLoader.getInstance()
                .getConfigDir()
                .resolve("ihgl.properties");

        Properties properties = new Properties();
        properties.setProperty("reduce_distant_living_entity_shadows", "true");
        properties.setProperty("max_entity_shadow_distance", "32");

        try {
            if (Files.notExists(configPath)) {
                Files.createDirectories(configPath.getParent());
                try (Writer writer = Files.newBufferedWriter(configPath, StandardCharsets.UTF_8)) {
                    properties.store(writer, "I Hate Glitched Lines performance settings");
                }
            } else {
                try (Reader reader = Files.newBufferedReader(configPath, StandardCharsets.UTF_8)) {
                    properties.load(reader);
                }
            }
        } catch (IOException exception) {
            IHGLClient.LOGGER.warn("Could not read or create ihgl.properties; using safe defaults.", exception);
        }

        reduceDistantLivingEntityShadows = Boolean.parseBoolean(
                properties.getProperty("reduce_distant_living_entity_shadows", "true")
        );

        double distance = DEFAULT_SHADOW_DISTANCE;
        try {
            double configuredDistance = Double.parseDouble(
                    properties.getProperty("max_entity_shadow_distance", "32")
            );
            if (Double.isFinite(configuredDistance) && configuredDistance >= 1.0
                    && configuredDistance <= 256.0) {
                distance = configuredDistance;
            } else {
                IHGLClient.LOGGER.warn(
                        "Invalid max_entity_shadow_distance. Expected a value from 1 to 256; using {}.",
                        DEFAULT_SHADOW_DISTANCE
                );
            }
        } catch (NumberFormatException exception) {
            IHGLClient.LOGGER.warn(
                    "Invalid max_entity_shadow_distance. Using {}.",
                    DEFAULT_SHADOW_DISTANCE
            );
        }

        maxShadowDistanceSquared = distance * distance;

        IHGLClient.LOGGER.info(
                "Performance settings loaded: distant living-entity shadows {} ({} blocks).",
                reduceDistantLivingEntityShadows ? "limited beyond" : "unlimited",
                distance
        );
    }

    public static boolean shouldSkipDistantLivingEntityShadow(EntityRenderState state) {
        return reduceDistantLivingEntityShadows
                && state instanceof LivingEntityRenderState
                && state.entityType != EntityType.PLAYER
                && state.squaredDistanceToCamera > maxShadowDistanceSquared;
    }
}
