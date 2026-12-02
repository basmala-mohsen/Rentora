package com.rentora.ui.components;

import com.rentora.ui.theme.DesignTokens;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;

/**
 * Horizontal tab bar supporting standard tabs (with optional count chips)
 * and bordered pill-container mode.
 */
public class TabBar extends JPanel {

    /**
     * Option entry for {@link TabBar}.
     */
    public static class TabOption {
        private final String key;
        private final String label;
        private final Integer count;

        public TabOption(String key, String label) {
            this(key, label, null);
        }

        public TabOption(String key, String label, Integer count) {
            this.key = key;
            this.label = label;
            this.count = count;
        }

        public String key() {
            return key;
        }

        public String label() {
            return label;
        }

        public Integer count() {
            return count;
        }
    }

    private final Map<String, TabButton> buttonsByKey = new LinkedHashMap<>();
    private String selectedKey;
    private boolean pillContainer;
    private Consumer<String> onSelect;

    public TabBar() {
        setOpaque(false);
        setLayout(new FlowLayout(FlowLayout.LEFT, 4, 0));
    }

    public void setPillContainer(boolean pillContainer) {
        this.pillContainer = pillContainer;
        if (pillContainer) {
            setBorder(BorderFactory.createEmptyBorder(4, 4, 4, 4));
        } else {
            setBorder(BorderFactory.createEmptyBorder());
        }
        revalidate();
        repaint();
    }

    public void setTabs(List<TabOption> options, String activeKey) {
        removeAll();
        buttonsByKey.clear();

        for (final TabOption option : options) {
            TabButton btn = new TabButton(option);
            btn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    select(option.key(), true);
                }
            });
            buttonsByKey.put(option.key(), btn);
            add(btn);
        }

        if (activeKey != null && buttonsByKey.containsKey(activeKey)) {
            select(activeKey, false);
        } else if (!options.isEmpty()) {
            select(options.get(0).key(), false);
        }
        revalidate();
        repaint();
    }

    public void select(String key, boolean fireEvent) {
        if (selectedKey != null && buttonsByKey.containsKey(selectedKey)) {
            buttonsByKey.get(selectedKey).setActive(false);
        }
        this.selectedKey = key;
        if (key != null && buttonsByKey.containsKey(key)) {
            buttonsByKey.get(key).setActive(true);
        }
        if (fireEvent && onSelect != null) {
            onSelect.accept(key);
        }
    }

    public void setOnSelect(Consumer<String> onSelect) {
        this.onSelect = onSelect;
    }

    @Override
    public Dimension getMaximumSize() {
        return getPreferredSize();
    }

    @Override
    protected void paintComponent(Graphics g) {
        if (pillContainer) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            RoundRectangle2D rect = new RoundRectangle2D.Double(0.5, 0.5, getWidth() - 1.0, getHeight() - 1.0, 20, 20);
            g2.setColor(DesignTokens.WHITE);
            g2.fill(rect);
            g2.setColor(DesignTokens.BORDER);
            g2.setStroke(new BasicStroke(1f));
            g2.draw(rect);
            g2.dispose();
        }
        super.paintComponent(g);
    }

    private static class TabButton extends JButton {
        private final TabOption option;
        private boolean active;
        private boolean hovered;

        TabButton(TabOption option) {
            super(option.label());
            this.option = option;
            setOpaque(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setFont(DesignTokens.fontMedium(13f));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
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

        void setActive(boolean active) {
            this.active = active;
            repaint();
        }

        @Override
        public Dimension getPreferredSize() {
            FontMetrics fm = getFontMetrics(getFont());
            int w = 14 + fm.stringWidth(option.label()) + 14;
            if (option.count() != null) {
                FontMetrics cfm = getFontMetrics(DesignTokens.fontSemiBold(11f));
                w += 6 + cfm.stringWidth(String.valueOf(option.count()));
            }
            return new Dimension(w, 34);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();
            if (active || hovered) {
                g2.setColor(active ? DesignTokens.INK : DesignTokens.SURFACE_HOVER);
                g2.fill(new RoundRectangle2D.Double(0, 0, w, h, 14, 14));
            }

            g2.setFont(getFont());
            FontMetrics fm = g2.getFontMetrics();
            g2.setColor(active ? DesignTokens.WHITE : DesignTokens.SLATE_700);
            int ty = (h - fm.getHeight()) / 2 + fm.getAscent();
            g2.drawString(option.label(), 14, ty);

            if (option.count() != null) {
                int cx = 14 + fm.stringWidth(option.label()) + 6;
                g2.setFont(DesignTokens.fontSemiBold(11f));
                g2.setColor(active ? new Color(0xCBD5E1) : DesignTokens.MUTED);
                FontMetrics cfm = g2.getFontMetrics();
                int cy = (h - cfm.getHeight()) / 2 + cfm.getAscent();
                g2.drawString(String.valueOf(option.count()), cx, cy);
            }
            g2.dispose();
        }
    }
}
