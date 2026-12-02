package com.rentora.ui.views;

import com.rentora.model.User;
import com.rentora.service.AuthService;
import com.rentora.ui.components.FormField;
import com.rentora.ui.components.RentoraButton;
import com.rentora.ui.components.ToastManager;
import com.rentora.ui.theme.DesignTokens;
import com.rentora.ui.theme.Icons;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import java.util.function.Consumer;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.OverlayLayout;
import javax.swing.SwingConstants;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

/**
 * Split-screen Swing login view with validation and one-click demo accounts.
 */
public class LoginView extends JPanel {
    private final AuthService authService;
    private final Consumer<User> onLoginSuccess;
    private final Runnable onOpenGallery;

    private final JTextField emailField = FormField.createTextField("you@rentora.com");
    private final JPasswordField passwordField = FormField.createPasswordField();
    private final JCheckBox keepSignedInCheck = new JCheckBox("Keep me signed in on this device", true);
    private final JLabel errorLabel = new JLabel();
    private final ToastManager toastManager = new ToastManager();

    public LoginView(AuthService authService, Consumer<User> onLoginSuccess, Runnable onOpenGallery) {
        this.authService = authService;
        this.onLoginSuccess = onLoginSuccess;
        this.onOpenGallery = onOpenGallery;

        setLayout(new OverlayLayout(this));

        JPanel split = new JPanel(new GridLayout(1, 2));
        split.add(buildLeftColumn());
        split.add(buildRightColumn());

        toastManager.setAlignmentX(0.5f);
        toastManager.setAlignmentY(0.5f);
        split.setAlignmentX(0.5f);
        split.setAlignmentY(0.5f);

        add(toastManager);
        add(split);
    }

    private JPanel buildLeftColumn() {
        JPanel logoMark = new JPanel(new BorderLayout()) {
            @Override
            public Dimension getPreferredSize() {
                return new Dimension(36, 36);
            }

            @Override
            public Dimension getMaximumSize() {
                return new Dimension(36, 36);
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(DesignTokens.PRIMARY);
                g2.fill(new RoundRectangle2D.Double(0, 0, getWidth(), getHeight(), 20, 20));
                g2.dispose();
            }
        };
        logoMark.setOpaque(false);
        JLabel logoIcon = new JLabel(Icons.create(Icons.Icon.CAR, 18, DesignTokens.WHITE, 1.8f));
        logoIcon.setHorizontalAlignment(SwingConstants.CENTER);
        logoMark.add(logoIcon, BorderLayout.CENTER);

        JLabel brandName = new JLabel("Rentora");
        brandName.setFont(DesignTokens.fontBold(20f));
        brandName.setForeground(DesignTokens.INK);

        JPanel brandRow = new JPanel();
        brandRow.setOpaque(false);
        brandRow.setLayout(new BoxLayout(brandRow, BoxLayout.X_AXIS));
        brandRow.setAlignmentX(LEFT_ALIGNMENT);
        brandRow.add(logoMark);
        brandRow.add(Box.createHorizontalStrut(10));
        brandRow.add(brandName);

        JLabel title = new JLabel("Welcome back");
        title.setFont(DesignTokens.fontBold(30f));
        title.setForeground(DesignTokens.INK);
        title.setAlignmentX(LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("<html>Log in to manage vehicles, rentals and reports. Your role decides which screens you see.</html>");
        subtitle.setFont(DesignTokens.fontRegular(14f));
        subtitle.setForeground(DesignTokens.MUTED);
        subtitle.setAlignmentX(LEFT_ALIGNMENT);

        emailField.setText("layla@rentora.com");
        FormField emailBox = new FormField("Email", emailField);
        emailBox.setAlignmentX(LEFT_ALIGNMENT);

        RentoraButton forgotBtn = RentoraButton.link("Forgot password?");
        forgotBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                toastManager.show("Demo only: use one of the accounts on the right.");
            }
        });

        passwordField.setText("admin123");
        FormField passwordBox = new FormField("Password", forgotBtn, passwordField, null);
        passwordBox.setAlignmentX(LEFT_ALIGNMENT);

        DocumentListener clearOnEdit = new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                clearError();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                clearError();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                clearError();
            }
        };
        emailField.getDocument().addDocumentListener(clearOnEdit);
        passwordField.getDocument().addDocumentListener(clearOnEdit);

        keepSignedInCheck.setOpaque(false);
        keepSignedInCheck.setFont(DesignTokens.fontRegular(14f));
        keepSignedInCheck.setForeground(DesignTokens.SLATE_700);
        keepSignedInCheck.setFocusPainted(false);
        keepSignedInCheck.setAlignmentX(LEFT_ALIGNMENT);

        errorLabel.setFont(DesignTokens.fontRegular(13f));
        errorLabel.setForeground(DesignTokens.DANGER_TEXT);
        errorLabel.setVisible(false);
        errorLabel.setAlignmentX(LEFT_ALIGNMENT);

        RentoraButton loginBtn = RentoraButton.primaryLarge("Log in");
        loginBtn.setAlignmentX(LEFT_ALIGNMENT);
        loginBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                attemptLogin(emailField.getText(), new String(passwordField.getPassword()));
            }
        });
        passwordField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                attemptLogin(emailField.getText(), new String(passwordField.getPassword()));
            }
        });

        JLabel note = new JLabel("<html>Accounts are created by an administrator. Need access? Contact your branch admin.</html>");
        note.setFont(DesignTokens.fontRegular(13f));
        note.setForeground(DesignTokens.MUTED);
        note.setAlignmentX(LEFT_ALIGNMENT);

        JPanel formWrap = new JPanel();
        formWrap.setOpaque(false);
        formWrap.setLayout(new BoxLayout(formWrap, BoxLayout.Y_AXIS));
        formWrap.setPreferredSize(new Dimension(400, 520));
        formWrap.setMaximumSize(new Dimension(400, 620));

        formWrap.add(brandRow);
        formWrap.add(Box.createVerticalStrut(28));
        formWrap.add(title);
        formWrap.add(Box.createVerticalStrut(8));
        formWrap.add(subtitle);
        formWrap.add(Box.createVerticalStrut(28));
        formWrap.add(emailBox);
        formWrap.add(Box.createVerticalStrut(16));
        formWrap.add(passwordBox);
        formWrap.add(Box.createVerticalStrut(14));
        formWrap.add(keepSignedInCheck);
        formWrap.add(Box.createVerticalStrut(10));
        formWrap.add(errorLabel);
        formWrap.add(Box.createVerticalStrut(14));
        formWrap.add(loginBtn);
        formWrap.add(Box.createVerticalStrut(24));
        formWrap.add(note);

        if (onOpenGallery != null) {
            RentoraButton galleryBtn = RentoraButton.link("Preview shared components");
            galleryBtn.setAlignmentX(LEFT_ALIGNMENT);
            galleryBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    onOpenGallery.run();
                }
            });
            formWrap.add(Box.createVerticalStrut(16));
            formWrap.add(galleryBtn);
        }

        JPanel leftColumn = new JPanel(new GridBagLayout());
        leftColumn.setBackground(DesignTokens.WHITE);
        leftColumn.setBorder(BorderFactory.createEmptyBorder(48, 32, 48, 32));
        leftColumn.add(formWrap);
        return leftColumn;
    }

    private JPanel buildRightColumn() {
        JLabel heroTitle = new JLabel("<html>One place for every<br/>vehicle, rental and return.</html>");
        heroTitle.setFont(DesignTokens.fontBold(38f));
        heroTitle.setForeground(DesignTokens.WHITE);
        heroTitle.setAlignmentX(LEFT_ALIGNMENT);

        JLabel demoCaption = new JLabel("<html>Demo accounts: click one to log in. Data is stored in memory for this session.</html>");
        demoCaption.setFont(DesignTokens.fontRegular(13f));
        demoCaption.setForeground(DesignTokens.LOGIN_MUTED);
        demoCaption.setAlignmentX(LEFT_ALIGNMENT);

        JPanel rightWrap = new JPanel();
        rightWrap.setOpaque(false);
        rightWrap.setLayout(new BoxLayout(rightWrap, BoxLayout.Y_AXIS));
        rightWrap.setPreferredSize(new Dimension(480, 480));
        rightWrap.setMaximumSize(new Dimension(500, 560));

        rightWrap.add(heroTitle);
        rightWrap.add(Box.createVerticalStrut(32));
        rightWrap.add(demoCaption);
        rightWrap.add(Box.createVerticalStrut(12));
        rightWrap.add(demoCard("Administrator", "Users, vehicles, vehicle types and all reports.", "layla@rentora.com", "admin123"));
        rightWrap.add(Box.createVerticalStrut(12));
        rightWrap.add(demoCard("Employee", "Vehicle status, rentals, returns and availability checks.", "omar@rentora.com", "emp123"));
        rightWrap.add(Box.createVerticalStrut(12));
        rightWrap.add(demoCard("Customer", "Search the fleet and keep your personal details up to date.", "karim@mail.com", "cust123"));

        JPanel rightColumn = new JPanel(new GridBagLayout());
        rightColumn.setBackground(DesignTokens.PRIMARY);
        rightColumn.setBorder(BorderFactory.createEmptyBorder(64, 56, 64, 56));
        rightColumn.add(rightWrap);
        return rightColumn;
    }

    private JPanel demoCard(String titleText, String descText, final String email, final String password) {
        final boolean[] hovered = {false};
        JPanel card = new JPanel() {
            @Override
            public Dimension getMaximumSize() {
                Dimension pref = getPreferredSize();
                return new Dimension(460, pref.height);
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                RoundRectangle2D rect = new RoundRectangle2D.Double(0.5, 0.5, getWidth() - 1.0, getHeight() - 1.0, 24, 24);
                g2.setColor(hovered[0] ? new Color(255, 255, 255, 52) : new Color(255, 255, 255, 31));
                g2.fill(rect);
                g2.setColor(new Color(255, 255, 255, 72));
                g2.setStroke(new BasicStroke(1f));
                g2.draw(rect);
                g2.dispose();
            }
        };
        card.setOpaque(false);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        card.setAlignmentX(LEFT_ALIGNMENT);
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JLabel title = new JLabel(titleText);
        title.setFont(DesignTokens.fontSemiBold(15f));
        title.setForeground(DesignTokens.WHITE);
        title.setAlignmentX(LEFT_ALIGNMENT);

        JLabel desc = new JLabel("<html>" + descText + "</html>");
        desc.setFont(DesignTokens.fontRegular(13f));
        desc.setForeground(DesignTokens.LOGIN_MUTED);
        desc.setAlignmentX(LEFT_ALIGNMENT);

        card.add(title);
        card.add(Box.createVerticalStrut(4));
        card.add(desc);

        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                hovered[0] = true;
                card.repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                hovered[0] = false;
                card.repaint();
            }

            @Override
            public void mouseClicked(MouseEvent e) {
                emailField.setText(email);
                passwordField.setText(password);
                attemptLogin(email, password);
            }
        });
        return card;
    }

    private void attemptLogin(String email, String password) {
        if (authService == null) {
            return;
        }
        AuthService.AuthResult result = authService.login(email, password, keepSignedInCheck.isSelected());
        if (!result.ok()) {
            errorLabel.setText("<html>" + result.errorMessage() + "</html>");
            errorLabel.setVisible(true);
            return;
        }
        clearError();
        if (onLoginSuccess != null) {
            onLoginSuccess.accept(result.user());
        }
    }

    private void clearError() {
        if (errorLabel.isVisible()) {
            errorLabel.setText("");
            errorLabel.setVisible(false);
        }
    }
}
