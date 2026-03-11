package com.miscellaniaplugin;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics2D;
import javax.inject.Inject;
import net.runelite.client.ui.overlay.OverlayPanel;
import net.runelite.client.ui.overlay.OverlayPosition;
import net.runelite.client.ui.overlay.components.LineComponent;
import net.runelite.client.ui.overlay.components.TitleComponent;

public class MiscellaniaOverlay extends OverlayPanel
{
    private final MiscellaniaPlugin plugin;

    @Inject
    private MiscellaniaOverlay(MiscellaniaPlugin plugin)
    {
        super(plugin);
        this.plugin = plugin;
        setPosition(OverlayPosition.TOP_LEFT);
    }

    @Override
    public Dimension render(Graphics2D graphics)
    {
        int approval = plugin.getApprovalRating();

        // Only show the overlay if we have a valid value
        if (approval < 0)
        {
            return null;
        }

        // Title
        panelComponent.getChildren().add(TitleComponent.builder()
            .text("Miscellania")
            .color(Color.YELLOW)
            .build());

        // Pick a colour based on how high the approval is
        Color approvalColor;
        if (approval >= 100)
        {
            approvalColor = Color.GREEN;
        }
        else if (approval >= 75)
        {
            approvalColor = Color.ORANGE;
        }
        else
        {
            approvalColor = Color.RED;
        }

        // The approval rating line
        panelComponent.getChildren().add(LineComponent.builder()
            .left("Approval:")
            .leftColor(Color.WHITE)
            .right(approval + "%")
            .rightColor(approvalColor)
            .build());

        // A helpful status message
        String statusMessage;
        if (approval >= 100)
        {
            statusMessage = "Max! Well done.";
        }
        else
        {
            statusMessage = "Visit & work!";
        }

        panelComponent.getChildren().add(LineComponent.builder()
            .left(statusMessage)
            .leftColor(Color.LIGHT_GRAY)
            .build());

        return super.render(graphics);
    }
}
