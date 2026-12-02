package com.rentora.ui.components;

import com.rentora.ui.theme.DesignTokens;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JPanel;

/**
 * Bordered white rounded card panel (12px corner radius, 1px #E2E8F0 border).
 */
public class Card extends JPanel {
    private Color borderColor = DesignTokens.BORDER;

    public Card() {
        setOpaque(false);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
    }

    public static Card padded(int padding) {
        Card card = new Card();
        card.setBorder(BorderFactory.createEmptyBorder(padding, padding, padding, padding));
        return card;
    }

    public static Card sidePanel() {
        Card card = padded(DesignTokens.SPACE_20);
        Dimension size = new Dimension(310, Integer.MAX_VALUE);
        card.setPreferredSize(new Dimension(310, 420));
        card.setMinimumSize(new Dimension(280, 100));
        card.setMaximumSize(size);
        return card;
    }

    public void setBorderColor(Color borderColor) {
        this.borderColor = borderColor == null ? DesignTokens.BORDER : borderColor;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int w = getWidth();
        int h = getHeight();
        RoundRectangle2D rect = new RoundRectangle2D.Double(0.5, 0.5, w - 1.0, h - 1.0, 24, 24);
        g2.setColor(DesignTokens.WHITE);
        g2.fill(rect);
        g2.setColor(borderColor);
        g2.draw(rect);
        g2.dispose();
        super.paintComponent(g);
    }
}
