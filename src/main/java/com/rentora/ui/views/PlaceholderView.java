package com.rentora.ui.views;

import com.rentora.model.NavRoute;
import com.rentora.model.Role;
import com.rentora.ui.components.AlertBanner;
import com.rentora.ui.components.Card;
import com.rentora.ui.components.PageHeader;
import com.rentora.ui.theme.DesignTokens;
import com.rentora.ui.theme.StatusTone;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Clean placeholder screen rendered inside {@link AppShellView} for each {@link NavRoute}.
 */
public class PlaceholderView extends JPanel {

    public PlaceholderView(NavRoute route, Role role) {
        setOpaque(false);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        String label = route.labelFor(role);
        PageHeader header = new PageHeader(label, route.getSubtitle());
        header.setAlignmentX(LEFT_ALIGNMENT);

        Card card = Card.padded(DesignTokens.SPACE_24);
        card.setAlignmentX(LEFT_ALIGNMENT);

        JLabel cardTitle = new JLabel(label);
        cardTitle.setFont(DesignTokens.fontSemiBold(16f));
        cardTitle.setForeground(DesignTokens.INK);
        cardTitle.setAlignmentX(LEFT_ALIGNMENT);

        JLabel caption = new JLabel("This screen is ready to be built using the Rentora design system components.");
        caption.setFont(DesignTokens.fontRegular(13f));
        caption.setForeground(DesignTokens.MUTED);
        caption.setAlignmentX(LEFT_ALIGNMENT);

        AlertBanner info = new AlertBanner(
                "Route: " + route.name() + " \u00b7 Section: " + route.getSection().getTitle(),
                StatusTone.OK);
        info.setAlignmentX(LEFT_ALIGNMENT);

        card.add(cardTitle);
        card.add(Box.createVerticalStrut(8));
        card.add(caption);
        card.add(Box.createVerticalStrut(14));
        card.add(info);

        add(header);
        add(Box.createVerticalStrut(20));
        add(card);
    }
}
