package com.rentora.ui.components;

import com.rentora.ui.theme.DesignTokens;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.geom.RoundRectangle2D;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.text.JTextComponent;

/**
 * Labeled form field container supporting trailing actions, helper text,
 * validation error state, and Rentora-styled Swing inputs.
 */
public class FormField extends JPanel {
    private static final String ERROR_KEY = "rentora.error";
    private static final String FOCUS_DEMO_KEY = "rentora.focusDemo";

    private final JLabel titleLabel = new JLabel();
    private final JPanel labelRow = new JPanel(new BorderLayout(8, 0));
    private final JPanel controlSlot = new JPanel(new BorderLayout());
    private final JLabel hintLabel = new JLabel();
    private final JLabel errorLabel = new JLabel();

    private JComponent control;

    public FormField(String labelText, JComponent control) {
        this(labelText, null, control, null);
    }

    public FormField(String labelText, JComponent trailingAction, JComponent control, String helperText) {
        setOpaque(false);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        titleLabel.setFont(DesignTokens.fontMedium(13f));
        titleLabel.setForeground(DesignTokens.INK);

        labelRow.setOpaque(false);
        labelRow.add(titleLabel, BorderLayout.WEST);
        if (trailingAction != null) {
            labelRow.add(trailingAction, BorderLayout.EAST);
        }
        labelRow.setAlignmentX(LEFT_ALIGNMENT);

        controlSlot.setOpaque(false);
        controlSlot.setAlignmentX(LEFT_ALIGNMENT);

        hintLabel.setFont(DesignTokens.fontRegular(12f));
        hintLabel.setForeground(DesignTokens.MUTED);
        hintLabel.setAlignmentX(LEFT_ALIGNMENT);

        errorLabel.setFont(DesignTokens.fontRegular(12f));
        errorLabel.setForeground(DesignTokens.DANGER_TEXT);
        errorLabel.setAlignmentX(LEFT_ALIGNMENT);
        errorLabel.setVisible(false);

        add(labelRow);
        add(Box.createVerticalStrut(6));
        add(controlSlot);
        add(Box.createVerticalStrut(4));
        add(hintLabel);
        add(errorLabel);

        setLabel(labelText);
        setControl(control);
        setHelperText(helperText);
    }

    public final void setLabel(String labelText) {
        titleLabel.setText(labelText == null ? "" : labelText);
    }

    public final void setControl(JComponent control) {
        this.control = control;
        controlSlot.removeAll();
        if (control != null) {
            controlSlot.add(control, BorderLayout.CENTER);
        }
        revalidate();
        repaint();
    }

    public final void setHelperText(String helperText) {
        if (helperText == null || helperText.isEmpty()) {
            hintLabel.setText("");
            hintLabel.setVisible(false);
        } else {
            hintLabel.setText(helperText);
            hintLabel.setVisible(true);
        }
    }

    public void setError(String message) {
        if (message == null || message.trim().isEmpty()) {
            clearError();
            return;
        }
        errorLabel.setText("<html>" + message.replace("<", "&lt;") + "</html>");
        errorLabel.setVisible(true);
        if (control != null) {
            control.putClientProperty(ERROR_KEY, Boolean.TRUE);
            control.repaint();
        }
    }

    public void clearError() {
        errorLabel.setText("");
        errorLabel.setVisible(false);
        if (control != null) {
            control.putClientProperty(ERROR_KEY, Boolean.FALSE);
            control.repaint();
        }
    }

    @Override
    public Dimension getMaximumSize() {
        Dimension pref = getPreferredSize();
        return new Dimension(Integer.MAX_VALUE, pref.height);
    }

    // ---- Styled Swing Input Factories ----

    public static JTextField createTextField(final String placeholder) {
        JTextField tf = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                paintInputBackground(this, g, isEditable());
                super.paintComponent(g);
                if (getText().isEmpty() && placeholder != null && !placeholder.isEmpty()) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                    g2.setColor(DesignTokens.MUTED);
                    g2.setFont(getFont());
                    FontMetrics fm = g2.getFontMetrics();
                    int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
                    g2.drawString(placeholder, 14, y);
                    g2.dispose();
                }
            }
        };
        configureTextInput(tf);
        return tf;
    }

    public static JPasswordField createPasswordField() {
        JPasswordField pf = new JPasswordField() {
            @Override
            protected void paintComponent(Graphics g) {
                paintInputBackground(this, g, isEditable());
                super.paintComponent(g);
            }
        };
        configureTextInput(pf);
        return pf;
    }

    public static JComponent createTextArea(int rows) {
        JTextArea area = new JTextArea(rows, 20);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);
        area.setFont(DesignTokens.fontRegular(14f));
        area.setForeground(DesignTokens.INK);
        area.setOpaque(false);
        area.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        JScrollPane scroll = new JScrollPane(area) {
            @Override
            protected void paintComponent(Graphics g) {
                paintRoundedShell(g, getWidth(), getHeight(), area.isFocusOwner(), false, true);
                super.paintComponent(g);
            }
        };
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(BorderFactory.createEmptyBorder(3, 3, 3, 3));
        area.addFocusListener(new RepaintFocusListener(scroll));
        return scroll;
    }

    public static <E> JComboBox<E> createComboBox(E[] items) {
        JComboBox<E> combo = new JComboBox<>(items);
        combo.setFont(DesignTokens.fontRegular(14f));
        combo.setForeground(DesignTokens.INK);
        combo.setBackground(DesignTokens.WHITE);
        combo.setPreferredSize(new Dimension(160, 44));
        combo.setMinimumSize(new Dimension(100, 44));
        combo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(DesignTokens.BORDER, 1, true),
                BorderFactory.createEmptyBorder(2, 6, 2, 6)));
        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {
                JLabel lbl = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                lbl.setFont(DesignTokens.fontRegular(14f));
                lbl.setBorder(BorderFactory.createEmptyBorder(6, 10, 6, 10));
                if (isSelected) {
                    lbl.setBackground(DesignTokens.ROW_SELECTED);
                    lbl.setForeground(DesignTokens.INK);
                } else {
                    lbl.setBackground(DesignTokens.WHITE);
                    lbl.setForeground(DesignTokens.INK);
                }
                return lbl;
            }
        });
        return combo;
    }

    public static void setFocusDemo(JComponent input, boolean focusDemo) {
        input.putClientProperty(FOCUS_DEMO_KEY, Boolean.valueOf(focusDemo));
        input.repaint();
    }

    private static void configureTextInput(final JTextComponent tc) {
        tc.setOpaque(false);
        tc.setFont(DesignTokens.fontRegular(14f));
        tc.setForeground(DesignTokens.INK);
        tc.setCaretColor(DesignTokens.INK);
        tc.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
        tc.setPreferredSize(new Dimension(180, 44));
        tc.setMinimumSize(new Dimension(80, 44));
        tc.addFocusListener(new RepaintFocusListener(tc));
    }

    private static void paintInputBackground(JComponent c, Graphics g, boolean editable) {
        boolean focused = c.isFocusOwner() || Boolean.TRUE.equals(c.getClientProperty(FOCUS_DEMO_KEY));
        boolean error = Boolean.TRUE.equals(c.getClientProperty(ERROR_KEY));
        paintRoundedShell(g, c.getWidth(), c.getHeight(), focused, error, editable);
    }

    private static void paintRoundedShell(Graphics g, int w, int h, boolean focused, boolean error, boolean editable) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int pad = 3;

        if (focused && !error) {
            g2.setColor(DesignTokens.INPUT_FOCUS_RING);
            g2.setStroke(new BasicStroke(3f));
            g2.draw(new RoundRectangle2D.Double(1.5, 1.5, w - 3.0, h - 3.0, 20, 20));
        }

        Color fill = editable ? DesignTokens.WHITE : DesignTokens.SURFACE_50;
        Color border = error ? DesignTokens.DANGER_TEXT : (focused ? DesignTokens.PRIMARY : DesignTokens.BORDER);

        RoundRectangle2D rect = new RoundRectangle2D.Double(pad, pad, w - pad * 2.0, h - pad * 2.0, 16, 16);
        g2.setColor(fill);
        g2.fill(rect);
        g2.setStroke(new BasicStroke(1f));
        g2.setColor(border);
        g2.draw(rect);
        g2.dispose();
    }

    private static class RepaintFocusListener extends FocusAdapter {
        private final Component target;

        RepaintFocusListener(Component target) {
            this.target = target;
        }

        @Override
        public void focusGained(FocusEvent e) {
            target.repaint();
        }

        @Override
        public void focusLost(FocusEvent e) {
            target.repaint();
        }
    }
}
