package com.rentora.ui.components;

import com.rentora.model.NavRoute;
import com.rentora.model.NavSection;
import com.rentora.model.Role;
import com.rentora.model.User;
import com.rentora.ui.theme.DesignTokens;
import com.rentora.ui.theme.Icons;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Collapsible left navigation sidebar (252px expanded / 72px collapsed) with RBAC filtering.
 */
public class Sidebar extends JPanel {
    private final JPanel brandRow = new JPanel(new BorderLayout(10, 0));
    private final JPanel logoMark;
    private final JLabel brandTitle = new JLabel("Rentora");
    private final RentoraButton toggleButton = RentoraButton.iconOnly(Icons.Icon.PANEL_LEFT, "Toggle sidebar");

    private final JPanel navContainer = new JPanel();
    private final List<JLabel> sectionHeaders = new ArrayList<>();
    private final Map<NavRoute, NavButton> routeButtons = new EnumMap<>(NavRoute.class);

    private final JPanel footerBox = new JPanel(new BorderLayout(10, 0));
    private final Avatar userAvatar = new Avatar("?");
    private final JPanel userInfo = new JPanel();
    private final JLabel userNameLabel = new JLabel();
    private final JLabel userRoleLabel = new JLabel();
    private final RentoraButton logoutButton = RentoraButton.iconOnly(Icons.Icon.LOGOUT, "Log out");

    private User currentUser;
    private NavRoute activeRoute;
    private boolean collapsed;
    private Consumer<NavRoute> onNavigate;
    private Runnable onLogout;

    public Sidebar() {
        setBackground(DesignTokens.WHITE);
        setLayout(new BorderLayout());
        updateContainerInsets();

        logoMark = new JPanel(new BorderLayout()) {
            @Override
            public Dimension getPreferredSize() {
                return new Dimension(32, 32);
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(DesignTokens.PRIMARY);
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 18, 18));
                g2.dispose();
            }
        };
        logoMark.setOpaque(false);
        JLabel logoIcon = new JLabel(Icons.create(Icons.Icon.CAR, 18, DesignTokens.WHITE, 1.8f));
        logoIcon.setHorizontalAlignment(SwingConstants.CENTER);
        logoMark.add(logoIcon, BorderLayout.CENTER);

        brandTitle.setFont(DesignTokens.fontBold(18f));
        brandTitle.setForeground(DesignTokens.INK);

        JPanel brandLeft = new JPanel();
        brandLeft.setOpaque(false);
        brandLeft.setLayout(new BoxLayout(brandLeft, BoxLayout.X_AXIS));
        brandLeft.add(logoMark);
        brandLeft.add(Box.createHorizontalStrut(10));
        brandLeft.add(brandTitle);

        toggleButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setCollapsed(!collapsed);
            }
        });

        brandRow.setOpaque(false);
        brandRow.setBorder(BorderFactory.createEmptyBorder(4, 10, 14, 6));
        brandRow.add(brandLeft, BorderLayout.WEST);
        brandRow.add(toggleButton, BorderLayout.EAST);

        navContainer.setOpaque(false);
        navContainer.setLayout(new BoxLayout(navContainer, BoxLayout.Y_AXIS));

        JPanel topSection = new JPanel(new BorderLayout());
        topSection.setOpaque(false);
        topSection.add(brandRow, BorderLayout.NORTH);
        topSection.add(navContainer, BorderLayout.CENTER);

        userNameLabel.setFont(DesignTokens.fontSemiBold(14f));
        userNameLabel.setForeground(DesignTokens.INK);
        userRoleLabel.setFont(DesignTokens.fontRegular(12f));
        userRoleLabel.setForeground(DesignTokens.MUTED);

        userInfo.setOpaque(false);
        userInfo.setLayout(new BoxLayout(userInfo, BoxLayout.Y_AXIS));
        userInfo.add(userNameLabel);
        userInfo.add(Box.createVerticalStrut(1));
        userInfo.add(userRoleLabel);

        logoutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (onLogout != null) {
                    onLogout.run();
                }
            }
        });

        footerBox.setOpaque(false);
        footerBox.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, DesignTokens.BORDER),
                BorderFactory.createEmptyBorder(12, 6, 0, 6)));
        footerBox.add(userAvatar, BorderLayout.WEST);
        footerBox.add(userInfo, BorderLayout.CENTER);
        footerBox.add(logoutButton, BorderLayout.EAST);

        add(topSection, BorderLayout.NORTH);
        add(footerBox, BorderLayout.SOUTH);
    }

    public boolean isCollapsed() {
        return collapsed;
    }

    public void setCollapsed(boolean collapsed) {
        this.collapsed = collapsed;
        updateContainerInsets();
        applyCollapsedState();
        revalidate();
        repaint();
    }

    private void updateContainerInsets() {
        int hPad = collapsed ? 10 : 14;
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 0, 1, DesignTokens.BORDER),
                BorderFactory.createEmptyBorder(20, hPad, 20, hPad)));
    }

    private void applyCollapsedState() {
        boolean expanded = !collapsed;
        logoMark.setVisible(expanded);
        brandTitle.setVisible(expanded);
        brandRow.removeAll();
        if (expanded) {
            JPanel brandLeft = new JPanel();
            brandLeft.setOpaque(false);
            brandLeft.setLayout(new BoxLayout(brandLeft, BoxLayout.X_AXIS));
            brandLeft.add(logoMark);
            brandLeft.add(Box.createHorizontalStrut(10));
            brandLeft.add(brandTitle);
            brandRow.setBorder(BorderFactory.createEmptyBorder(4, 10, 14, 6));
            brandRow.add(brandLeft, BorderLayout.WEST);
            brandRow.add(toggleButton, BorderLayout.EAST);
        } else {
            brandRow.setBorder(BorderFactory.createEmptyBorder(4, 0, 14, 0));
            JPanel centeredToggle = new JPanel();
            centeredToggle.setOpaque(false);
            centeredToggle.add(toggleButton);
            brandRow.add(centeredToggle, BorderLayout.CENTER);
        }

        userAvatar.setVisible(expanded);
        userInfo.setVisible(expanded);
        footerBox.removeAll();
        if (expanded) {
            footerBox.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(1, 0, 0, 0, DesignTokens.BORDER),
                    BorderFactory.createEmptyBorder(12, 6, 0, 6)));
            footerBox.add(userAvatar, BorderLayout.WEST);
            footerBox.add(userInfo, BorderLayout.CENTER);
            footerBox.add(logoutButton, BorderLayout.EAST);
        } else {
            footerBox.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(1, 0, 0, 0, DesignTokens.BORDER),
                    BorderFactory.createEmptyBorder(12, 0, 0, 0)));
            JPanel centeredLogout = new JPanel();
            centeredLogout.setOpaque(false);
            centeredLogout.add(logoutButton);
            footerBox.add(centeredLogout, BorderLayout.CENTER);
        }

        for (JLabel header : sectionHeaders) {
            header.setVisible(expanded);
        }
        for (NavButton btn : routeButtons.values()) {
            btn.setCollapsed(collapsed);
        }
    }

    public void setUser(User user) {
        this.currentUser = user;
        navContainer.removeAll();
        sectionHeaders.clear();
        routeButtons.clear();

        if (user == null) {
            userAvatar.setInitials("?");
            userNameLabel.setText("");
            userRoleLabel.setText("");
            revalidate();
            repaint();
            return;
        }

        userAvatar.setInitials(user.getInitials());
        userNameLabel.setText(user.getName());
        userRoleLabel.setText(user.getRole().getDisplayName());

        Role role = user.getRole();
        List<NavRoute> allowed = NavRoute.routesFor(role);
        NavSection lastSection = null;
        for (final NavRoute route : allowed) {
            if (route.getSection() != lastSection) {
                lastSection = route.getSection();
                JLabel sectionHeader = new JLabel(lastSection.getTitle().toUpperCase(Locale.ROOT));
                sectionHeader.setFont(DesignTokens.fontSemiBold(11f));
                sectionHeader.setForeground(DesignTokens.MUTED);
                sectionHeader.setBorder(BorderFactory.createEmptyBorder(16, 12, 6, 12));
                sectionHeader.setAlignmentX(LEFT_ALIGNMENT);
                sectionHeaders.add(sectionHeader);
                navContainer.add(sectionHeader);
            }

            NavButton item = new NavButton(route.labelFor(role), route.getIcon());
            item.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    if (onNavigate != null) {
                        onNavigate.accept(route);
                    }
                }
            });
            routeButtons.put(route, item);
            navContainer.add(item);
            navContainer.add(Box.createVerticalStrut(2));
        }

        if (activeRoute != null && routeButtons.containsKey(activeRoute)) {
            setActiveRoute(activeRoute);
        }
        applyCollapsedState();
        revalidate();
        repaint();
    }

    public void setActiveRoute(NavRoute route) {
        if (activeRoute != null && routeButtons.containsKey(activeRoute)) {
            routeButtons.get(activeRoute).setActive(false);
        }
        this.activeRoute = route;
        if (route != null && routeButtons.containsKey(route)) {
            routeButtons.get(route).setActive(true);
        }
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public void setOnNavigate(Consumer<NavRoute> onNavigate) {
        this.onNavigate = onNavigate;
    }

    public void setOnLogout(Runnable onLogout) {
        this.onLogout = onLogout;
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(collapsed ? 72 : 252, super.getPreferredSize().height);
    }

    @Override
    public Dimension getMinimumSize() {
        return new Dimension(collapsed ? 72 : 252, 200);
    }

    private static class NavButton extends JButton {
        private final String fullLabel;
        private final Icons.Icon iconType;
        private boolean active;
        private boolean hovered;
        private boolean collapsed;

        NavButton(String label, Icons.Icon iconType) {
            super(label);
            this.fullLabel = label;
            this.iconType = iconType;
            setOpaque(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setFont(DesignTokens.fontMedium(14f));
            setIconTextGap(10);
            setHorizontalAlignment(SwingConstants.LEFT);
            setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
            setAlignmentX(LEFT_ALIGNMENT);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            updateAppearance();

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
            updateAppearance();
            repaint();
        }

        void setCollapsed(boolean collapsed) {
            this.collapsed = collapsed;
            if (collapsed) {
                setText("");
                setHorizontalAlignment(SwingConstants.CENTER);
                setBorder(BorderFactory.createEmptyBorder());
            } else {
                setText(fullLabel);
                setHorizontalAlignment(SwingConstants.LEFT);
                setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
            }
            revalidate();
            repaint();
        }

        private void updateAppearance() {
            Color fg = active ? DesignTokens.PRIMARY : DesignTokens.SLATE_700;
            setForeground(fg);
            setIcon(Icons.create(iconType, DesignTokens.ICON_SIZE, fg, 1.8f));
        }

        @Override
        public Dimension getPreferredSize() {
            return new Dimension(collapsed ? 52 : 224, 40);
        }

        @Override
        public Dimension getMaximumSize() {
            return new Dimension(Integer.MAX_VALUE, 40);
        }

        @Override
        protected void paintComponent(Graphics g) {
            if (active || hovered) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(active ? DesignTokens.PRIMARY_50 : DesignTokens.SURFACE_HOVER);
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 16, 16));
                g2.dispose();
            }
            super.paintComponent(g);
        }
    }
}
