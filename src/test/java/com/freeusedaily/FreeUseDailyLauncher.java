package com.freeusedaily;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public final class FreeUseDailyLauncher
{
    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws Exception
    {
        ExternalPluginManager.loadBuiltin(FreeUseDailyPlugin.class);
        RuneLite.main(args);
    }
}
