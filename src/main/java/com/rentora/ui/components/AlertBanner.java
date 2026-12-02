package com.rentora.ui.components;

import com.rentora.ui.theme.DesignTokens;
import com.rentora.ui.theme.Icons;
import com.rentora.ui.theme.StatusTone;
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
 * Semantic feedback banner (success, warning, or error/blocked).
 */
public class AlertBanner extends JPanel {
    private final JLabel iconLabel = new JLabel();
    private final JLabel messageLabel = new JLabel();
    private StatusTone tone = StatusTone.OK;

    public AlertBanner(String message, StatusTone tone) {
        setOpaque(false);
        setLayout(new BorderLayout(10, 0));
        setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));

        messageLabel.setFont(DesignTokens.fontMedium(13f));
        add(iconLabel, BorderLayout.WEST);
        add(messageLabel, BorderLayout.CENTER);

        setMessage(message, tone);
    }

    public final void setMessage(String message, StatusTone tone) {
        this.tone = tone == null ? StatusTone.OK : tone;
        Icons.Icon iconType;
        if (this.tone == StatusTone.MNT) {
            iconType = Icons.Icon.WARN;
        } else if (this.tone == StatusTone.BAD) {
            iconType = Icons.Icon.BLOCKED;
        } else {
            iconType = Icons.Icon.CHECK;
        }
        iconLabel.setIcon(Icons.create(iconType, DesignTokens.ICON_SIZE, this.tone.getForegroundColor(), 1.8f));
        messageLabel.setForeground(this.tone.getForegroundColor());
        String safe = message == null ? "" : message;
        messageLabel.setText("<html>" + escapeHtml(safe) + "</html>");
        repaint();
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
        g2.setColor(tone.getBackgroundColor());
        g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 18, 18));
        g2.dispose();
        super.paintComponent(g);
    }

    private static String escapeHtml(String s) {
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}
