package com.rentora.ui.components;

import com.rentora.ui.theme.DesignTokens;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import javax.swing.JPanel;

/**
 * Circular user initials avatar (36px default, 64px large).
 */
public class Avatar extends JPanel {
    private String initials = "?";
    private boolean large;

    public Avatar(String initials) {
        this(initials, false);
    }

    public Avatar(String initials, boolean large) {
        this.large = large;
        setOpaque(false);
        setInitials(initials);
    }

    public final void setInitials(String initials) {
        this.initials = (initials == null || initials.trim().isEmpty()) ? "?" : initials.trim();
        repaint();
    }

    @Override
    public Dimension getPreferredSize() {
        int size = large ? 64 : 36;
        return new Dimension(size, size);
    }

    @Override
    public Dimension getMinimumSize() {
        return getPreferredSize();
    }

    @Override
    public Dimension getMaximumSize() {
        return getPreferredSize();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int size = Math.min(getWidth(), getHeight());
        g2.setColor(DesignTokens.AVATAR_BG);
        g2.fill(new Ellipse2D.Double(0, 0, size, size));

        g2.setColor(DesignTokens.PRIMARY);
        g2.setFont(DesignTokens.fontBold(large ? 20f : 13f));
        FontMetrics fm = g2.getFontMetrics();
        int textX = (size - fm.stringWidth(initials)) / 2;
        int textY = (size - fm.getHeight()) / 2 + fm.getAscent();
        g2.drawString(initials, textX, textY);
        g2.dispose();
    }
}
