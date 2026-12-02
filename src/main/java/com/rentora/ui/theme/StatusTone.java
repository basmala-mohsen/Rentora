package com.rentora.ui.theme;

import java.awt.Color;

/**
 * Semantic status tones pairing background and foreground colors for badges and alerts.
 */
public enum StatusTone {
    OK(DesignTokens.OK_BG, DesignTokens.OK_FG),
    RENT(DesignTokens.RENT_BG, DesignTokens.RENT_FG),
    MNT(DesignTokens.MNT_BG, DesignTokens.MNT_FG),
    BAD(DesignTokens.BAD_BG, DesignTokens.BAD_FG),
    MUT(DesignTokens.MUT_BG, DesignTokens.MUT_FG);

    private final Color backgroundColor;
    private final Color foregroundColor;

    StatusTone(Color backgroundColor, Color foregroundColor) {
        this.backgroundColor = backgroundColor;
        this.foregroundColor = foregroundColor;
    }

    public Color getBackgroundColor() {
        return backgroundColor;
    }

    public Color getForegroundColor() {
        return foregroundColor;
    }
}
