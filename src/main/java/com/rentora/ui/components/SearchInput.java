package com.rentora.ui.components;

import com.rentora.ui.theme.DesignTokens;
import com.rentora.ui.theme.Icons;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.geom.RoundRectangle2D;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 * 44px rounded search input with leading search icon, placeholder, and focus ring.
 */
public class SearchInput extends JPanel {
    private final JTextField field;
    private String promptText = "";
    private boolean fieldFocused;

    public SearchInput(String promptText) {
        this.promptText = promptText == null ? "" : promptText;
        setOpaque(false);
        setLayout(new BorderLayout(8, 0));
        setBorder(BorderFactory.createEmptyBorder(3, 14, 3, 14));

        JLabel iconLabel = new JLabel(Icons.create(Icons.Icon.SEARCH, DesignTokens.MUTED));
        add(iconLabel, BorderLayout.WEST);

        field = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (getText().isEmpty() && !SearchInput.this.promptText.isEmpty()) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                    g2.setColor(DesignTokens.MUTED);
                    g2.setFont(getFont());
                    FontMetrics fm = g2.getFontMetrics();
                    int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
                    g2.drawString(SearchInput.this.promptText, 0, y);
                    g2.dispose();
                }
            }
        };
        field.setOpaque(false);
        field.setBorder(BorderFactory.createEmptyBorder());
        field.setFont(DesignTokens.fontRegular(14f));
        field.setForeground(DesignTokens.INK);
        field.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                fieldFocused = true;
                repaint();
            }

            @Override
            public void focusLost(FocusEvent e) {
                fieldFocused = false;
                repaint();
            }
        });
        add(field, BorderLayout.CENTER);
    }

    public String getText() {
        return field.getText();
    }

    public void setText(String text) {
        field.setText(text);
    }

    public void clear() {
        field.setText("");
    }

    public void addTextChangeListener(final Runnable listener) {
        field.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                listener.run();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                listener.run();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                listener.run();
            }
        });
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(280, 44);
    }

    @Override
    public Dimension getMinimumSize() {
        return new Dimension(220, 44);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int w = getWidth();
        int h = getHeight();
        int pad = 3;

        if (fieldFocused) {
            g2.setColor(DesignTokens.INPUT_FOCUS_RING);
            g2.setStroke(new BasicStroke(3f));
            g2.draw(new RoundRectangle2D.Double(1.5, 1.5, w - 3.0, h - 3.0, 20, 20));
        }

        RoundRectangle2D rect = new RoundRectangle2D.Double(pad, pad, w - pad * 2.0, h - pad * 2.0, 16, 16);
        g2.setColor(DesignTokens.WHITE);
        g2.fill(rect);
        g2.setStroke(new BasicStroke(1f));
        g2.setColor(fieldFocused ? DesignTokens.PRIMARY : DesignTokens.BORDER);
        g2.draw(rect);
        g2.dispose();
        super.paintComponent(g);
    }
}
