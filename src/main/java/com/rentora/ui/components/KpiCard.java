package com.rentora.ui.components;

import com.rentora.ui.theme.DesignTokens;
import java.awt.Dimension;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.JLabel;

/**
 * Metric KPI card (20px padding, 32px bold value).
 */
public class KpiCard extends Card {
    private final JLabel titleLabel = new JLabel();
    private final JLabel valueLabel = new JLabel();
    private final JLabel noteLabel = new JLabel();

    public KpiCard(String title, String value, String note) {
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        titleLabel.setFont(DesignTokens.fontMedium(13f));
        titleLabel.setForeground(DesignTokens.MUTED);
        valueLabel.setFont(DesignTokens.fontBold(32f));
        valueLabel.setForeground(DesignTokens.INK);
        noteLabel.setFont(DesignTokens.fontRegular(12f));
        noteLabel.setForeground(DesignTokens.MUTED);

        add(titleLabel);
        add(Box.createVerticalStrut(6));
        add(valueLabel);
        add(Box.createVerticalStrut(6));
        add(noteLabel);

        setData(title, value, note);
    }

    public final void setData(String title, String value, String note) {
        titleLabel.setText(title == null ? "" : title);
        valueLabel.setText(value == null ? "" : value);
        noteLabel.setText(note == null ? "" : note);
    }

    @Override
    public Dimension getMaximumSize() {
        Dimension pref = getPreferredSize();
        return new Dimension(Integer.MAX_VALUE, pref.height);
    }
}
