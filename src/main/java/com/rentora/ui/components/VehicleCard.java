package com.rentora.ui.components;

import com.rentora.ui.theme.DesignTokens;
import com.rentora.ui.theme.Icons;
import com.rentora.ui.theme.StatusTone;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Reusable vehicle card matching the Rentora Components & Fleet design.
 */
public class VehicleCard extends Card {

    public VehicleCard(
            String vehicleId,
            String name,
            int year,
            String typeName,
            double dailyPrice,
            String statusLabel,
            StatusTone statusTone,
            JComponent footerControl) {
        this(vehicleId, name, year, typeName, dailyPrice, statusLabel, statusTone, footerControl, false);
    }

    public static VehicleCard compact(
            String vehicleId,
            String name,
            int year,
            String typeName,
            double dailyPrice,
            String statusLabel,
            StatusTone statusTone) {
        return new VehicleCard(vehicleId, name, year, typeName, dailyPrice, statusLabel, statusTone, null, true);
    }

    private VehicleCard(
            String vehicleId,
            String name,
            int year,
            String typeName,
            double dailyPrice,
            String statusLabel,
            StatusTone statusTone,
            JComponent footerControl,
            boolean compact) {
        final int thumbHeight = compact ? 92 : 120;
        final int iconSize = compact ? 56 : 72;
        final int badgeInset = compact ? 10 : DesignTokens.SPACE_12;

        JPanel thumb = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(DesignTokens.THUMB_BG);
                g2.fill(new RoundRectangle2D.Double(1, 1, getWidth() - 2.0, getHeight() + 12, 22, 22));
                g2.dispose();
            }
        };
        thumb.setOpaque(false);
        thumb.setPreferredSize(new Dimension(290, thumbHeight));
        thumb.setMaximumSize(new Dimension(Integer.MAX_VALUE, thumbHeight));

        JPanel badgeRow = new JPanel(new FlowLayout(FlowLayout.LEFT, badgeInset, badgeInset));
        badgeRow.setOpaque(false);
        badgeRow.add(new StatusBadge(statusLabel, statusTone));
        thumb.add(badgeRow, BorderLayout.NORTH);

        JLabel carIcon = new JLabel(Icons.create(Icons.Icon.CAR, iconSize, DesignTokens.THUMB_STROKE, 1.2f));
        carIcon.setHorizontalAlignment(JLabel.CENTER);
        thumb.add(carIcon, BorderLayout.CENTER);

        int pad = compact ? 14 : DesignTokens.SPACE_16;
        JPanel body = new JPanel();
        body.setOpaque(false);
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBorder(BorderFactory.createEmptyBorder(pad, pad, pad, pad));

        JLabel titleLabel = new JLabel(name);
        titleLabel.setFont(DesignTokens.fontBold(15f));
        titleLabel.setForeground(DesignTokens.INK);
        JLabel metaLabel = new JLabel(vehicleId + " \u00b7 " + year + " \u00b7 " + typeName);
        metaLabel.setFont(DesignTokens.fontRegular(12f));
        metaLabel.setForeground(DesignTokens.MUTED);

        JPanel leftCol = new JPanel();
        leftCol.setOpaque(false);
        leftCol.setLayout(new BoxLayout(leftCol, BoxLayout.Y_AXIS));
        leftCol.add(titleLabel);
        leftCol.add(Box.createVerticalStrut(2));
        leftCol.add(metaLabel);

        String priceStr = (compact && dailyPrice == Math.rint(dailyPrice))
                ? String.format("$%.0f", dailyPrice)
                : String.format("$%.2f", dailyPrice);
        JLabel priceLabel = new JLabel(priceStr);
        priceLabel.setFont(DesignTokens.fontBold(16f));
        priceLabel.setForeground(DesignTokens.INK);
        priceLabel.setAlignmentX(RIGHT_ALIGNMENT);

        JPanel rightCol = new JPanel();
        rightCol.setOpaque(false);
        rightCol.setLayout(new BoxLayout(rightCol, BoxLayout.Y_AXIS));
        rightCol.add(priceLabel);
        if (!compact) {
            JLabel perDay = new JLabel("per day");
            perDay.setFont(DesignTokens.fontRegular(12f));
            perDay.setForeground(DesignTokens.MUTED);
            perDay.setAlignmentX(RIGHT_ALIGNMENT);
            rightCol.add(Box.createVerticalStrut(2));
            rightCol.add(perDay);
        }

        JPanel infoRow = new JPanel(new BorderLayout(8, 0));
        infoRow.setOpaque(false);
        infoRow.add(leftCol, BorderLayout.WEST);
        infoRow.add(rightCol, BorderLayout.EAST);
        infoRow.setAlignmentX(LEFT_ALIGNMENT);

        body.add(infoRow);
        if (footerControl != null) {
            footerControl.setAlignmentX(LEFT_ALIGNMENT);
            body.add(Box.createVerticalStrut(12));
            body.add(footerControl);
        }

        thumb.setAlignmentX(LEFT_ALIGNMENT);
        body.setAlignmentX(LEFT_ALIGNMENT);
        add(thumb);
        add(body);

        setPreferredSize(new Dimension(290, compact ? 175 : 270));
        setMaximumSize(new Dimension(290, 320));
    }
}
