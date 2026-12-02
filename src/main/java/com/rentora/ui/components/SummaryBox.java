package com.rentora.ui.components;

import com.rentora.ui.theme.DesignTokens;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Light #F8FAFC summary row (9px radius, 12px padding, semi-bold values).
 */
public class SummaryBox extends JPanel {
    private final JLabel leftLabel = new JLabel();
    private final JLabel rightLabel = new JLabel();

    public SummaryBox(String leftText, String rightText) {
        setOpaque(false);
        setLayout(new BorderLayout(12, 0));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        leftLabel.setFont(DesignTokens.fontSemiBold(14f));
        leftLabel.setForeground(DesignTokens.INK);
        rightLabel.setFont(DesignTokens.fontSemiBold(14f));
        rightLabel.setForeground(DesignTokens.INK);

        add(leftLabel, BorderLayout.WEST);
        add(rightLabel, BorderLayout.EAST);

        setSummary(leftText, rightText);
    }

    public final void setSummary(String leftText, String rightText) {
        leftLabel.setText(leftText == null ? "" : leftText);
        rightLabel.setText(rightText == null ? "" : rightText);
    }

    @Override
    public Dimension getMaximumSize() {
        Dimension pref = getPreferredSize();
        return new Dimension(Integer.MAX_VALUE, pref.height);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(DesignTokens.SURFACE_50);
        g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 18, 18));
        g2.dispose();
        super.paintComponent(g);
    }
}
