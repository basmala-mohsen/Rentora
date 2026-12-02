package com.rentora.ui.theme;

import java.awt.Color;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.io.InputStream;
import javax.swing.UIManager;

/**
 * Shared Swing colors, spacing, typography, and bundled Inter font loader
 * for the Rentora design system.
 */
public final class DesignTokens {

    private DesignTokens() {
    }

    // ---- Colors ----
    public static final Color PRIMARY = new Color(0x1D4ED8);
    public static final Color PRIMARY_HOVER = new Color(0x1A44BC);
    public static final Color PRIMARY_50 = new Color(0xEAF0FF);
    public static final Color INK = new Color(0x0F172A);
    public static final Color SLATE_700 = new Color(0x334155);
    public static final Color SLATE_600 = new Color(0x475569);
    public static final Color MUTED = new Color(0x55657A);
    public static final Color BORDER = new Color(0xE2E8F0);
    public static final Color BORDER_STRONG = new Color(0xCBD5E1);
    public static final Color DIVIDER = new Color(0xEEF2F6);
    public static final Color SURFACE = new Color(0xF4F6F9);
    public static final Color SURFACE_50 = new Color(0xF8FAFC);
    public static final Color SURFACE_HOVER = new Color(0xF1F5F9);
    public static final Color ROW_SELECTED = new Color(0xF3F7FF);
    public static final Color WHITE = new Color(0xFFFFFF);
    public static final Color AVATAR_BG = new Color(0xDBE6FF);

    public static final Color FOCUS_RING = new Color(0xBFD3FF);
    public static final Color INPUT_FOCUS_RING = new Color(0xDBE6FF);
    public static final Color DANGER_TEXT = new Color(0xB91C1C);
    public static final Color DANGER_BORDER = new Color(0xFECACA);
    public static final Color DANGER_RING = new Color(0xFEE2E2);
    public static final Color DISABLED_TEXT = new Color(0x8593A6);

    public static final Color THUMB_BG = new Color(0xEEF3FB);
    public static final Color THUMB_STROKE = new Color(0x7C93BD);
    public static final Color LOGIN_MUTED = new Color(0xE3EAFF);

    public static final Color OK_BG = new Color(0xDCFCE7);
    public static final Color OK_FG = new Color(0x166534);
    public static final Color RENT_BG = new Color(0xDBEAFE);
    public static final Color RENT_FG = new Color(0x1E40AF);
    public static final Color MNT_BG = new Color(0xFEF3C7);
    public static final Color MNT_FG = new Color(0x92400E);
    public static final Color BAD_BG = new Color(0xFEE2E2);
    public static final Color BAD_FG = new Color(0x991B1B);
    public static final Color MUT_BG = new Color(0xF1F5F9);
    public static final Color MUT_FG = new Color(0x475569);

    // ---- Spacing & Icon Scale ----
    public static final int SPACE_4 = 4;
    public static final int SPACE_8 = 8;
    public static final int SPACE_12 = 12;
    public static final int SPACE_16 = 16;
    public static final int SPACE_20 = 20;
    public static final int SPACE_24 = 24;
    public static final int ICON_SIZE = 18;

    private static Font regularBase;
    private static Font mediumBase;
    private static Font semiBoldBase;
    private static Font boldBase;

    /**
     * Loads the bundled Inter fonts from resources and registers them with AWT.
     */
    public static void loadFonts() {
        regularBase = loadFontResource("/com/rentora/fonts/Inter-Regular.ttf");
        mediumBase = loadFontResource("/com/rentora/fonts/Inter-Medium.ttf");
        semiBoldBase = loadFontResource("/com/rentora/fonts/Inter-SemiBold.ttf");
        boldBase = loadFontResource("/com/rentora/fonts/Inter-Bold.ttf");
    }

    private static Font loadFontResource(String path) {
        try {
            InputStream stream = DesignTokens.class.getResourceAsStream(path);
            if (stream == null) {
                return null;
            }
            try (stream) {
                Font font = Font.createFont(Font.TRUETYPE_FONT, stream);
                GraphicsEnvironment.getLocalGraphicsEnvironment().registerFont(font);
                return font;
            }
        } catch (Exception e) {
            return null;
        }
    }

    public static Font fontRegular(float size) {
        return new Font(Font.SANS_SERIF, Font.PLAIN, Math.round(size));
    }

    public static Font fontMedium(float size) {
        return new Font(Font.SANS_SERIF, Font.PLAIN, Math.round(size));
    }

    public static Font fontSemiBold(float size) {
        return new Font(Font.SANS_SERIF, Font.BOLD, Math.round(size));
    }

    public static Font fontBold(float size) {
        return new Font(Font.SANS_SERIF, Font.BOLD, Math.round(size));
    }

    /**
     * Applies clean baseline colors and fonts to Swing UIManager defaults.
     */
    public static void applyGlobalDefaults() {
        Font body = fontRegular(14f);
        UIManager.put("Panel.background", SURFACE);
        UIManager.put("Label.font", body);
        UIManager.put("Label.foreground", INK);
        UIManager.put("TextField.font", body);
        UIManager.put("PasswordField.font", body);
        UIManager.put("TextArea.font", body);
        UIManager.put("ComboBox.font", body);
        UIManager.put("ComboBox.background", WHITE);
        UIManager.put("ComboBox.foreground", INK);
        UIManager.put("ComboBox.selectionBackground", ROW_SELECTED);
        UIManager.put("ComboBox.selectionForeground", INK);
        UIManager.put("OptionPane.messageFont", body);
    }
}
