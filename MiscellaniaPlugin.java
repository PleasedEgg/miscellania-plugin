package com.miscellaniaplugin;

import com.google.inject.Provides;
import javax.inject.Inject;
import lombok.extern.slf4j.Slf4j;
import net.runelite.api.Client;
import net.runelite.api.GameState;
import net.runelite.api.Varbits;
import net.runelite.api.events.GameStateChanged;
import net.runelite.api.events.GameTick;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;

@Slf4j
@PluginDescriptor(
    name = "Miscellania Tracker",
    description = "Shows your current Miscellania approval rating",
    tags = {"miscellania", "kingdom", "approval", "favour"}
)
public class MiscellaniaPlugin extends Plugin
{
    // Varbit ID for Miscellania approval rating (0-100)
    static final int MISCELLANIA_APPROVAL_VARBIT = 72;

    @Inject
    private Client client;

    @Inject
    private MiscellaniaOverlay overlay;

    @Inject
    private OverlayManager overlayManager;

    @Override
    protected void startUp() throws Exception
    {
        overlayManager.add(overlay);
        log.info("Miscellania Tracker started");
    }

    @Override
    protected void shutDown() throws Exception
    {
        overlayManager.remove(overlay);
        log.info("Miscellania Tracker stopped");
    }

    /**
     * Returns the current approval rating as a percentage (0-100).
     * The game stores it as a value from 0-1000, so we divide by 10.
     */
    public int getApprovalRating()
    {
        if (client.getGameState() != GameState.LOGGED_IN)
        {
            return -1;
        }
        return client.getVarbitValue(MISCELLANIA_APPROVAL_VARBIT) / 10;
    }
}
