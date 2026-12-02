package com.rentora.ui.components;

import com.rentora.ui.theme.DesignTokens;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagLayout;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Reusable confirmation modal overlay with dark scrim and centered dialog.
 */
public class ConfirmModal extends JPanel {
    private final JLabel titleLabel = new JLabel();
    private final JLabel bodyLabel = new JLabel();
    private final RentoraButton confirmButton = RentoraButton.danger("Confirm");
    private Runnable onConfirm;

    public ConfirmModal() {
        setOpaque(false);
        setVisible(false);
        setLayout(new GridBagLayout());

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                hideModal();
            }
        });

        JPanel dialog = new JPanel(new BorderLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(DesignTokens.WHITE);
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 28, 28));
                g2.dispose();
            }
        };
        dialog.setOpaque(false);
        dialog.setPreferredSize(new Dimension(440, 210));
        dialog.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                e.consume();
            }
        });

        titleLabel.setFont(DesignTokens.fontBold(18f));
        titleLabel.setForeground(DesignTokens.INK);

        JButton closeBtn = new JButton("\u00d7");
        closeBtn.setFont(DesignTokens.fontRegular(22f));
        closeBtn.setForeground(DesignTokens.MUTED);
        closeBtn.setContentAreaFilled(false);
        closeBtn.setBorderPainted(false);
        closeBtn.setFocusPainted(false);
        closeBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hideModal();
            }
        });

        JPanel header = new JPanel(new BorderLayout(12, 0));
        header.setOpaque(false);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, DesignTokens.BORDER),
                BorderFactory.createEmptyBorder(16, 22, 16, 16)));
        header.add(titleLabel, BorderLayout.WEST);
        header.add(closeBtn, BorderLayout.EAST);

        bodyLabel.setFont(DesignTokens.fontRegular(14f));
        bodyLabel.setForeground(DesignTokens.INK);
        JPanel body = new JPanel(new BorderLayout());
        body.setOpaque(false);
        body.setBorder(BorderFactory.createEmptyBorder(20, 22, 20, 22));
        body.add(bodyLabel, BorderLayout.CENTER);

        RentoraButton keepBtn = RentoraButton.secondary("Keep");
        keepBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                hideModal();
            }
        });
        confirmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Runnable action = onConfirm;
                hideModal();
                if (action != null) {
                    action.run();
                }
            }
        });

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        footer.setOpaque(false);
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, DesignTokens.BORDER),
                BorderFactory.createEmptyBorder(14, 22, 14, 22)));
        footer.add(keepBtn);
        footer.add(confirmButton);

        dialog.add(header, BorderLayout.NORTH);
        dialog.add(body, BorderLayout.CENTER);
        dialog.add(footer, BorderLayout.SOUTH);
        add(dialog);
    }

    public void show(String title, String message, String confirmLabel, Runnable action) {
        titleLabel.setText(title == null ? "" : title);
        bodyLabel.setText("<html>" + (message == null ? "" : message.replace("<", "&lt;")) + "</html>");
        confirmButton.setText(confirmLabel == null ? "Confirm" : confirmLabel);
        this.onConfirm = action;
        setVisible(true);
        revalidate();
        repaint();
    }

    public void hideModal() {
        setVisible(false);
        onConfirm = null;
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(new Color(15, 23, 42, 115));
        g2.fillRect(0, 0, getWidth(), getHeight());
        g2.dispose();
        super.paintComponent(g);
    }
}
