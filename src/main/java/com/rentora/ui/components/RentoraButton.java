package com.rentora.ui.components;

import com.rentora.ui.theme.DesignTokens;
import com.rentora.ui.theme.Icons;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import javax.swing.Icon;
import javax.swing.JButton;

/**
 * Custom-painted Swing button matching Rentora's primary, secondary, danger,
 * small, icon-only, and link button styles (with matching blue/red focus rings).
 */
public class RentoraButton extends JButton {

    public enum Variant {
        PRIMARY,
        SECONDARY,
        DANGER,
        SMALL,
        SMALL_DANGER,
        ICON_ONLY,
        LINK
    }

    private final Variant variant;
    private final Icons.Icon iconType;
    private boolean hovered;
    private boolean focusDemo;

    private RentoraButton(String text, Icons.Icon iconType, Variant variant) {
        super(text);
        this.variant = variant;
        this.iconType = iconType;

        setOpaque(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setIconTextGap(DesignTokens.SPACE_8);

        if (variant == Variant.LINK) {
            setFont(DesignTokens.fontMedium(13f));
            setForeground(DesignTokens.PRIMARY);
            setMargin(new Insets(2, 0, 2, 0));
        } else if (variant == Variant.SMALL || variant == Variant.SMALL_DANGER || variant == Variant.ICON_ONLY) {
            setFont(DesignTokens.fontMedium(13f));
            setMargin(variant == Variant.ICON_ONLY ? new Insets(0, 0, 0, 0) : new Insets(0, 12, 0, 12));
        } else {
            setFont(DesignTokens.fontSemiBold(14f));
            setMargin(new Insets(0, 16, 0, 16));
        }

        updateForegroundAndIcon();

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                hovered = true;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                hovered = false;
                repaint();
            }
        });
    }

    public static RentoraButton primary(String text) {
        return new RentoraButton(text, null, Variant.PRIMARY);
    }

    public static RentoraButton primary(String text, Icons.Icon icon) {
        return new RentoraButton(text, icon, Variant.PRIMARY);
    }

    public static RentoraButton primaryLarge(String text) {
        RentoraButton btn = new RentoraButton(text, null, Variant.PRIMARY);
        btn.setPreferredSize(new Dimension(btn.getPreferredSize().width, 48));
        btn.setMinimumSize(new Dimension(60, 48));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        return btn;
    }

    public static RentoraButton secondary(String text) {
        return new RentoraButton(text, null, Variant.SECONDARY);
    }

    public static RentoraButton secondary(String text, Icons.Icon icon) {
        return new RentoraButton(text, icon, Variant.SECONDARY);
    }

    public static RentoraButton danger(String text) {
        return new RentoraButton(text, null, Variant.DANGER);
    }

    public static RentoraButton small(String text) {
        return new RentoraButton(text, null, Variant.SMALL);
    }

    public static RentoraButton smallDanger(String text) {
        return new RentoraButton(text, null, Variant.SMALL_DANGER);
    }

    public static RentoraButton iconOnly(Icons.Icon icon, String accessibleName) {
        RentoraButton btn = new RentoraButton("", icon, Variant.ICON_ONLY);
        if (accessibleName != null && !accessibleName.isEmpty()) {
            btn.getAccessibleContext().setAccessibleName(accessibleName);
        }
        return btn;
    }

    public static RentoraButton link(String text) {
        return new RentoraButton(text, null, Variant.LINK);
    }

    public void setFocusDemo(boolean focusDemo) {
        this.focusDemo = focusDemo;
        repaint();
    }

    @Override
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        updateForegroundAndIcon();
        repaint();
    }

    private void updateForegroundAndIcon() {
        Color fg;
        if (!isEnabled()) {
            fg = DesignTokens.DISABLED_TEXT;
        } else if (variant == Variant.PRIMARY) {
            fg = DesignTokens.WHITE;
        } else if (variant == Variant.DANGER || variant == Variant.SMALL_DANGER) {
            fg = DesignTokens.DANGER_TEXT;
        } else if (variant == Variant.LINK) {
            fg = DesignTokens.PRIMARY;
        } else {
            fg = DesignTokens.INK;
        }
        setForeground(fg);
        if (iconType != null) {
            Icon graphic = Icons.create(iconType, DesignTokens.ICON_SIZE, fg, 1.8f);
            setIcon(graphic);
            setDisabledIcon(Icons.create(iconType, DesignTokens.ICON_SIZE, DesignTokens.DISABLED_TEXT, 1.8f));
        }
    }

    @Override
    public Dimension getPreferredSize() {
        Dimension d = super.getPreferredSize();
        if (variant == Variant.LINK) {
            return d;
        }
        if (variant == Variant.ICON_ONLY) {
            return new Dimension(36, 36);
        }
        if (variant == Variant.SMALL || variant == Variant.SMALL_DANGER) {
            return new Dimension(Math.max(d.width, 52), 36);
        }
        return new Dimension(Math.max(d.width, 72), Math.max(d.height, 44));
    }

    @Override
    public Dimension getMaximumSize() {
        if (variant == Variant.LINK) {
            return getPreferredSize();
        }
        Dimension pref = getPreferredSize();
        return new Dimension(pref.width, pref.height);
    }

    @Override
    protected void paintComponent(Graphics g) {
        if (variant == Variant.LINK) {
            super.paintComponent(g);
            return;
        }

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();
        int pad = 3;
        boolean showFocus = isEnabled() && (isFocusOwner() || focusDemo);

        if (showFocus) {
            Color ringColor = (variant == Variant.DANGER || variant == Variant.SMALL_DANGER)
                    ? DesignTokens.DANGER_RING
                    : DesignTokens.FOCUS_RING;
            g2.setColor(ringColor);
            g2.setStroke(new BasicStroke(3f));
            g2.draw(new RoundRectangle2D.Double(1.5, 1.5, w - 3.0, h - 3.0, 20, 20));
        }

        Color bg;
        Color border;
        if (!isEnabled()) {
            bg = DesignTokens.SURFACE_50;
            border = DesignTokens.BORDER;
        } else if (variant == Variant.PRIMARY) {
            bg = (hovered || getModel().isPressed()) ? DesignTokens.PRIMARY_HOVER : DesignTokens.PRIMARY;
            border = bg;
        } else if (variant == Variant.DANGER || variant == Variant.SMALL_DANGER) {
            bg = hovered ? DesignTokens.DANGER_RING : DesignTokens.WHITE;
            border = DesignTokens.DANGER_BORDER;
        } else {
            bg = hovered ? DesignTokens.SURFACE_50 : DesignTokens.WHITE;
            border = DesignTokens.BORDER;
        }

        RoundRectangle2D body = new RoundRectangle2D.Double(pad, pad, w - pad * 2.0, h - pad * 2.0, 16, 16);
        g2.setColor(bg);
        g2.fill(body);
        g2.setStroke(new BasicStroke(1f));
        g2.setColor(border);
        g2.draw(body);
        g2.dispose();

        super.paintComponent(g);
    }
}
