package dev.rollczi.litecommands.sponge;

import dev.rollczi.litecommands.platform.PlatformSettings;

public class LiteSpongeSettings implements PlatformSettings {

    private boolean nativePermissions = true;

    public LiteSpongeSettings nativePermissions(boolean nativePermissions) {
        this.nativePermissions = nativePermissions;
        return this;
    }

    boolean isNativePermissions() {
        return nativePermissions;
    }
}
