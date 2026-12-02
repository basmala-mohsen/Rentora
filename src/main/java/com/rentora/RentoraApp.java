package com.rentora;

import com.rentora.data.DataStore;
import com.rentora.model.NavRoute;
import com.rentora.model.User;
import com.rentora.service.AuthService;
import com.rentora.ui.theme.DesignTokens;
import com.rentora.ui.views.AppShellView;
import com.rentora.ui.views.ComponentGalleryView;
import com.rentora.ui.views.LoginView;
import com.rentora.ui.views.PlaceholderView;
import java.awt.Dimension;
import java.util.function.Consumer;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

/**
 * Main Swing Application window for Rentora Car Rental Management System.
 */
public class RentoraApp {

    private final DataStore dataStore = new DataStore();
    private final AuthService authService = new AuthService(dataStore);

    private JFrame frame;
    private AppShellView appShell;

    public void start() {
        DesignTokens.loadFonts();
        DesignTokens.applyGlobalDefaults();

        frame = new JFrame("Rentora \u00b7 Car Rental Management");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setMinimumSize(new Dimension(960, 640));
        frame.setSize(1280, 820);
        frame.setLocationRelativeTo(null);

        showLoginView();
        frame.setVisible(true);
    }

    private void showLoginView() {
        LoginView loginView = new LoginView(
                authService,
                new Consumer<User>() {
                    @Override
                    public void accept(User user) {
                        onLoginSuccess(user);
                    }
                },
                new Runnable() {
                    @Override
                    public void run() {
                        showComponentGallery();
                    }
                });
        setRoot(loginView);
    }

    private void showComponentGallery() {
        ComponentGalleryView gallery = new ComponentGalleryView(dataStore, new Runnable() {
            @Override
            public void run() {
                showLoginView();
            }
        });
        setRoot(gallery);
    }

    private void onLoginSuccess(User user) {
        if (appShell == null) {
            appShell = new AppShellView();
            appShell.getSidebar().setOnNavigate(new Consumer<NavRoute>() {
                @Override
                public void accept(NavRoute route) {
                    navigateTo(route);
                }
            });
            appShell.getSidebar().setOnLogout(new Runnable() {
                @Override
                public void run() {
                    handleLogout();
                }
            });
        }
        appShell.getSidebar().setUser(user);
        setRoot(appShell);

        NavRoute startRoute = authService.defaultRouteFor(user);
        navigateTo(startRoute);
        appShell.getToasts().show("Welcome back, " + user.getName() + ".");
    }

    private void navigateTo(NavRoute route) {
        User currentUser = authService.getCurrentUser();
        if (currentUser == null) {
            showLoginView();
            return;
        }
        if (!route.canAccess(currentUser.getRole())) {
            appShell.getToasts().showError("You do not have access to " + route.getLabel() + ".");
            return;
        }
        appShell.getSidebar().setActiveRoute(route);
        appShell.setContent(new PlaceholderView(route, currentUser.getRole()));
    }

    private void handleLogout() {
        authService.logout();
        showLoginView();
    }

    private void setRoot(JPanel panel) {
        frame.setContentPane(panel);
        frame.revalidate();
        frame.repaint();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new RentoraApp().start();
            }
        });
    }
}
