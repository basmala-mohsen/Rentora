package com.rentora.ui.components;

import com.rentora.ui.theme.DesignTokens;
import com.rentora.ui.theme.StatusTone;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Pill status badge pairing a 6px dot with a semantic text label.
 */
public class StatusBadge extends JPanel {
    private final JPanel dotPanel;
    private final JLabel textLabel = new JLabel();
    private StatusTone tone = StatusTone.MUT;

    public StatusBadge(String text, StatusTone tone) {
        setOpaque(false);
        setLayout(new FlowLayout(FlowLayout.LEFT, 6, 0));
        setBorder(BorderFactory.createEmptyBorder(4, 10, 4, 10));

        dotPanel = new JPanel() {
            @Override
            public Dimension getPreferredSize() {
                return new Dimension(6, 6);
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(StatusBadge.this.tone.getForegroundColor());
                g2.fill(new Ellipse2D.Double(0, 0, 6, 6));
                g2.dispose();
            }
        };
        dotPanel.setOpaque(false);

        textLabel.setFont(DesignTokens.fontMedium(12f));
        add(dotPanel);
        add(textLabel);
        setStatus(text, tone);
    }

    public final void setStatus(String text, StatusTone tone) {
        this.tone = tone == null ? StatusTone.MUT : tone;
        textLabel.setText(text == null ? "" : text);
        textLabel.setForeground(this.tone.getForegroundColor());
        dotPanel.repaint();
        repaint();
    }

    @Override
    public Dimension getMaximumSize() {
        return getPreferredSize();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int w = getWidth();
        int h = getHeight();
        g2.setColor(tone.getBackgroundColor());
        g2.fill(new RoundRectangle2D.Double(0, 0, w, h, h, h));
        g2.dispose();
        super.paintComponent(g);
    }
}
