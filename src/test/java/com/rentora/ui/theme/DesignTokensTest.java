package com.rentora.ui.theme;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DesignTokensTest {

    @Test
    void retainedTokensAndColorsAreValid() {
        assertNotNull(DesignTokens.PRIMARY);
        assertNotNull(DesignTokens.INK);
        assertNotNull(DesignTokens.WHITE);
        assertNotNull(DesignTokens.BORDER);
        assertNotNull(DesignTokens.SURFACE);
        assertTrue(DesignTokens.SPACE_4 > 0);
        assertTrue(DesignTokens.SPACE_8 > 0);
        assertTrue(DesignTokens.SPACE_12 > 0);
        assertTrue(DesignTokens.SPACE_16 > 0);
        assertTrue(DesignTokens.SPACE_20 > 0);
        assertTrue(DesignTokens.ICON_SIZE > 0);
    }

    @Test
    void allStatusTonesAndIconsArePopulated() {
        assertEquals(5, StatusTone.values().length);
        for (StatusTone tone : StatusTone.values()) {
            assertNotNull(tone.getBackgroundColor());
            assertNotNull(tone.getForegroundColor());
        }
        assertEquals(16, Icons.Icon.values().length);
    }

    @Test
    void bundledInterFontsAndSwingViewsExist() throws ClassNotFoundException {
        String[] resources = {
                "/com/rentora/fonts/Inter-Regular.ttf",
                "/com/rentora/fonts/Inter-Medium.ttf",
                "/com/rentora/fonts/Inter-SemiBold.ttf",
                "/com/rentora/fonts/Inter-Bold.ttf"
        };
        for (String path : resources) {
            assertNotNull(DesignTokens.class.getResource(path), "Missing resource: " + path);
        }

        String[] viewClasses = {
                "com.rentora.ui.views.AppShellView",
                "com.rentora.ui.views.LoginView",
                "com.rentora.ui.views.ComponentGalleryView",
                "com.rentora.ui.views.PlaceholderView"
        };
        for (String cls : viewClasses) {
            assertNotNull(Class.forName(cls, false, DesignTokensTest.class.getClassLoader()), "Missing view class: " + cls);
        }
    }
}
