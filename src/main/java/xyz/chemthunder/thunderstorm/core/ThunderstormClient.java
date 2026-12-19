package xyz.chemthunder.thunderstorm.core;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import xyz.chemthunder.thunderstorm.core.client.LodestoneCompass;
import xyz.chemthunder.thunderstorm.core.index.client.TModelLayerLocations;

/**
 * @author Chemthunder
 */
@Environment(EnvType.CLIENT)
public class ThunderstormClient implements ClientModInitializer {
    public void onInitializeClient() {
        TModelLayerLocations.clinit();

        ClientTickEvents.START_CLIENT_TICK.register(LodestoneCompass::tick);
    }
}
