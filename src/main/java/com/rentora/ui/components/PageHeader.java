package com.rentora.ui.components;

import com.rentora.ui.theme.DesignTokens;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Standard screen header with title, subtitle, and right-aligned action buttons.
 */
public class PageHeader extends JPanel {
    private final JLabel titleLabel = new JLabel();
    private final JLabel subtitleLabel = new JLabel();
    private final JPanel actionRow = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));

    public PageHeader(String title, String subtitle, JComponent... actions) {
        setOpaque(false);
        setLayout(new BorderLayout(16, 0));

        titleLabel.setFont(DesignTokens.fontBold(26f));
        titleLabel.setForeground(DesignTokens.INK);
        subtitleLabel.setFont(DesignTokens.fontRegular(14f));
        subtitleLabel.setForeground(DesignTokens.MUTED);

        JPanel textCol = new JPanel();
        textCol.setOpaque(false);
        textCol.setLayout(new BoxLayout(textCol, BoxLayout.Y_AXIS));
        textCol.add(titleLabel);
        textCol.add(Box.createVerticalStrut(4));
        textCol.add(subtitleLabel);

        actionRow.setOpaque(false);

        add(textCol, BorderLayout.WEST);
        add(actionRow, BorderLayout.EAST);

        setHeader(title, subtitle);
        setActions(actions);
    }

    public final void setHeader(String title, String subtitle) {
        titleLabel.setText(title == null ? "" : title);
        subtitleLabel.setText(subtitle == null ? "" : subtitle);
    }

    public final void setActions(JComponent... actions) {
        actionRow.removeAll();
        if (actions != null && actions.length > 0) {
            for (JComponent action : actions) {
                actionRow.add(action);
            }
            actionRow.setVisible(true);
        } else {
            actionRow.setVisible(false);
        }
        actionRow.revalidate();
        actionRow.repaint();
    }

    @Override
    public Dimension getMaximumSize() {
        Dimension pref = getPreferredSize();
        return new Dimension(Integer.MAX_VALUE, pref.height);
    }
}
