package dev.nametagdistance;

import net.fabricmc.api.ClientModInitializer;

public class NametagDistanceClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // No runtime setup required. The nametag suffix is applied by NameTagDistanceMixin.
    }
}
