package com.rentora.ui.views;

import com.rentora.ui.components.ConfirmModal;
import com.rentora.ui.components.Sidebar;
import com.rentora.ui.components.ToastManager;
import com.rentora.ui.theme.DesignTokens;
import java.awt.BorderLayout;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.OverlayLayout;

/**
 * Main Swing application shell with collapsible sidebar, scrollable content host,
 * confirmation modal overlay, and toast notification overlay.
 */
public class AppShellView extends JPanel {
    private final Sidebar sidebar = new Sidebar();
    private final JPanel contentHost = new JPanel(new BorderLayout());
    private final ConfirmModal confirmModal = new ConfirmModal();
    private final ToastManager toastManager = new ToastManager();

    public AppShellView() {
        setLayout(new OverlayLayout(this));

        contentHost.setBackground(DesignTokens.SURFACE);
        contentHost.setBorder(BorderFactory.createEmptyBorder(28, 36, 28, 36));

        JScrollPane scroll = new JScrollPane(contentHost);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(DesignTokens.SURFACE);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        JPanel shellLayout = new JPanel(new BorderLayout());
        shellLayout.setBackground(DesignTokens.SURFACE);
        shellLayout.add(sidebar, BorderLayout.WEST);
        shellLayout.add(scroll, BorderLayout.CENTER);

        toastManager.setAlignmentX(0.5f);
        toastManager.setAlignmentY(0.5f);
        confirmModal.setAlignmentX(0.5f);
        confirmModal.setAlignmentY(0.5f);
        shellLayout.setAlignmentX(0.5f);
        shellLayout.setAlignmentY(0.5f);

        // OverlayLayout paints the first child on top.
        add(toastManager);
        add(confirmModal);
        add(shellLayout);
    }

    public void setContent(JComponent view) {
        contentHost.removeAll();
        if (view != null) {
            contentHost.add(view, BorderLayout.NORTH);
        }
        contentHost.revalidate();
        contentHost.repaint();
    }

    public Sidebar getSidebar() {
        return sidebar;
    }

    public ToastManager getToasts() {
        return toastManager;
    }

    public void showConfirm(String title, String message, String confirmLabel, Runnable onConfirm) {
        confirmModal.show(title, message, confirmLabel, onConfirm);
    }
}
