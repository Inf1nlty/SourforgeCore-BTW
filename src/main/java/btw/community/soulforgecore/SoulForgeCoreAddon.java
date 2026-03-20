package btw.community.soulforgecore;

import api.AddonHandler;
import api.BTWAddon;

public class SoulForgeCoreAddon extends BTWAddon {

    @Override
    public void initialize() {
        AddonHandler.logMessage(getName() + " v" + getVersionString() + " Initializing...");
    }
}