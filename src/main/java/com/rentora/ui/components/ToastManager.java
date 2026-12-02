package com.rentora.ui.components;

import com.rentora.ui.theme.DesignTokens;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.geom.RoundRectangle2D;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;

/**
 * Bottom-right toast notification stack that automatically dismisses messages.
 */
public class ToastManager extends JPanel {
    private final JPanel stack = new JPanel();

    public ToastManager() {
        setOpaque(false);
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        stack.setOpaque(false);
        stack.setLayout(new BoxLayout(stack, BoxLayout.Y_AXIS));

        JPanel bottomRight = new JPanel(new BorderLayout());
        bottomRight.setOpaque(false);
        bottomRight.add(stack, BorderLayout.SOUTH);

        add(bottomRight, BorderLayout.EAST);
    }

    /**
     * Pass mouse events through to the underlying views.
     */
    @Override
    public boolean contains(int x, int y) {
        return false;
    }

    public void show(String message) {
        enqueue(message, false);
    }

    public void showError(String message) {
        enqueue(message, true);
    }

    private void enqueue(String message, boolean error) {
        final JPanel toast = createToast(message, error);
        toast.setAlignmentX(RIGHT_ALIGNMENT);
        stack.add(Box.createVerticalStrut(8));
        stack.add(toast);
        revalidate();
        repaint();

        Timer timer = new Timer(3200, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int idx = -1;
                for (int i = 0; i < stack.getComponentCount(); i++) {
                    if (stack.getComponent(i) == toast) {
                        idx = i;
                        break;
                    }
                }
                if (idx >= 0) {
                    stack.remove(idx);
                    if (idx - 1 >= 0) {
                        stack.remove(idx - 1);
                    }
                    revalidate();
                    repaint();
                }
            }
        });
        timer.setRepeats(false);
        timer.start();
    }

    private JPanel createToast(String message, final boolean error) {
        JPanel panel = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color bg = error ? DesignTokens.BAD_FG : DesignTokens.INK;
                g2.setColor(bg);
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 20, 20));
                g2.dispose();
            }

            @Override
            public Dimension getMaximumSize() {
                return getPreferredSize();
            }
        };
        panel.setOpaque(false);
        panel.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));

        JLabel label = new JLabel(message == null ? "" : message);
        label.setFont(DesignTokens.fontMedium(14f));
        label.setForeground(DesignTokens.WHITE);
        panel.add(label, BorderLayout.CENTER);
        return panel;
    }
}
