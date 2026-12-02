package com.rentora.ui.components;

import com.rentora.ui.theme.DesignTokens;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D;
import javax.swing.JToggleButton;

/**
 * Rounded bordered radio card with centered custom radio circle indicator.
 */
public class RadioCard extends JToggleButton {

    public RadioCard(String text, boolean selected) {
        super(text, selected);
        setOpaque(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setFont(DesignTokens.fontMedium(14f));
        setForeground(DesignTokens.INK);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    @Override
    public Dimension getPreferredSize() {
        FontMetrics fm = getFontMetrics(getFont());
        int textW = fm.stringWidth(getText());
        return new Dimension(14 + 16 + 10 + textW + 16, 44);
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

        int w = getWidth();
        int h = getHeight();
        boolean sel = isSelected();

        RoundRectangle2D card = new RoundRectangle2D.Double(0.5, 0.5, w - 1.0, h - 1.0, 18, 18);
        g2.setColor(sel ? DesignTokens.PRIMARY_50 : DesignTokens.WHITE);
        g2.fill(card);
        g2.setColor(sel ? DesignTokens.PRIMARY : DesignTokens.BORDER);
        g2.setStroke(new BasicStroke(1f));
        g2.draw(card);

        int circleSize = 16;
        int cx = 14;
        int cy = (h - circleSize) / 2;
        Ellipse2D outer = new Ellipse2D.Double(cx + 0.5, cy + 0.5, circleSize - 1.0, circleSize - 1.0);
        g2.setColor(DesignTokens.WHITE);
        g2.fill(outer);
        g2.setColor(sel ? DesignTokens.PRIMARY : DesignTokens.BORDER_STRONG);
        g2.setStroke(new BasicStroke(1.5f));
        g2.draw(outer);

        if (sel) {
            g2.setColor(DesignTokens.PRIMARY);
            g2.fill(new Ellipse2D.Double(cx + 5, cy + 5, 6, 6));
        }

        g2.setColor(DesignTokens.INK);
        g2.setFont(getFont());
        FontMetrics fm = g2.getFontMetrics();
        int tx = cx + circleSize + 10;
        int ty = (h - fm.getHeight()) / 2 + fm.getAscent();
        g2.drawString(getText(), tx, ty);
        g2.dispose();
    }
}
