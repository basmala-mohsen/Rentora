package com.rentora.ui.views;

import com.rentora.data.DataStore;
import com.rentora.model.NavRoute;
import com.rentora.model.Role;
import com.rentora.model.User;
import com.rentora.ui.components.AlertBanner;
import com.rentora.ui.components.Avatar;
import com.rentora.ui.components.Card;
import com.rentora.ui.components.ConfirmModal;
import com.rentora.ui.components.DataTable;
import com.rentora.ui.components.FormField;
import com.rentora.ui.components.KpiCard;
import com.rentora.ui.components.PageHeader;
import com.rentora.ui.components.PaginationBar;
import com.rentora.ui.components.RadioCard;
import com.rentora.ui.components.RentoraButton;
import com.rentora.ui.components.SearchInput;
import com.rentora.ui.components.Sidebar;
import com.rentora.ui.components.StatusBadge;
import com.rentora.ui.components.SummaryBox;
import com.rentora.ui.components.TabBar;
import com.rentora.ui.components.ToastManager;
import com.rentora.ui.components.VehicleCard;
import com.rentora.ui.theme.DesignTokens;
import com.rentora.ui.theme.Icons;
import com.rentora.ui.theme.StatusTone;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.OverlayLayout;
import javax.swing.table.DefaultTableModel;

/**
 * Temporary interactive component gallery built in pure Java Swing.
 */
public class ComponentGalleryView extends JPanel {

    private static class SampleVehicle {
        final String id;
        final String name;
        final String type;
        final String price;
        final String status;
        final StatusTone tone;

        SampleVehicle(String id, String name, String type, String price, String status, StatusTone tone) {
            this.id = id;
            this.name = name;
            this.type = type;
            this.price = price;
            this.status = status;
            this.tone = tone;
        }
    }

    private static final List<SampleVehicle> SAMPLE_VEHICLES = Arrays.asList(
            new SampleVehicle("V-0001", "Toyota Corolla", "Sedan", "$48.00", "Available", StatusTone.OK),
            new SampleVehicle("V-0002", "Hyundai Elantra", "Sedan", "$45.00", "Available", StatusTone.OK),
            new SampleVehicle("V-0003", "Kia Sportage", "SUV", "$72.00", "Rented", StatusTone.RENT),
            new SampleVehicle("V-0004", "Nissan Sunny", "Economy", "$32.00", "Under maintenance", StatusTone.MNT),
            new SampleVehicle("V-0005", "Toyota RAV4", "SUV", "$85.00", "Rented", StatusTone.RENT),
            new SampleVehicle("V-0006", "Chevrolet Aveo", "Economy", "$30.00", "Available", StatusTone.OK)
    );

    private final ConfirmModal confirmModal = new ConfirmModal();
    private final ToastManager toastManager = new ToastManager();
    private final JScrollPane mainScroll;

    public ComponentGalleryView(DataStore dataStore, final Runnable onBackToLogin) {
        setLayout(new OverlayLayout(this));

        RentoraButton backBtn = RentoraButton.secondary("Back to login");
        backBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (onBackToLogin != null) {
                    onBackToLogin.run();
                }
            }
        });
        PageHeader pageHeader = new PageHeader(
                "Component gallery (temporary)",
                "Interactive preview of all Rentora design tokens and shared components.",
                backBtn);
        pageHeader.setAlignmentX(LEFT_ALIGNMENT);

        JPanel content = new JPanel();
        content.setBackground(DesignTokens.SURFACE);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(BorderFactory.createEmptyBorder(28, 36, 28, 36));

        content.add(pageHeader);
        content.add(Box.createVerticalStrut(20));
        content.add(buildButtonsSection());
        content.add(Box.createVerticalStrut(20));
        content.add(buildBadgesAndTabsSection());
        content.add(Box.createVerticalStrut(20));
        content.add(buildFormControlsSection());
        content.add(Box.createVerticalStrut(20));
        content.add(buildAlertsAndAvatarsSection());
        content.add(Box.createVerticalStrut(20));
        content.add(buildSidebarSection(dataStore));
        content.add(Box.createVerticalStrut(20));
        content.add(buildCardsSection());
        content.add(Box.createVerticalStrut(20));
        content.add(buildTablesSection());

        mainScroll = new JScrollPane(content);
        mainScroll.setBorder(BorderFactory.createEmptyBorder());
        mainScroll.getViewport().setBackground(DesignTokens.SURFACE);
        mainScroll.getVerticalScrollBar().setUnitIncrement(16);

        toastManager.setAlignmentX(0.5f);
        toastManager.setAlignmentY(0.5f);
        confirmModal.setAlignmentX(0.5f);
        confirmModal.setAlignmentY(0.5f);
        mainScroll.setAlignmentX(0.5f);
        mainScroll.setAlignmentY(0.5f);

        add(toastManager);
        add(confirmModal);
        add(mainScroll);
    }

    public JScrollPane getMainScroll() {
        return mainScroll;
    }

    private Card buildButtonsSection() {
        Card card = Card.padded(DesignTokens.SPACE_20);
        card.setAlignmentX(LEFT_ALIGNMENT);
        card.add(sectionTitle("Buttons, Modal & Toasts"));
        card.add(Box.createVerticalStrut(12));

        RentoraButton disabledBtn = RentoraButton.secondary("Disabled");
        disabledBtn.setEnabled(false);
        RentoraButton focusBtn = RentoraButton.primary("Focus");
        focusBtn.setFocusDemo(true);

        JPanel row1 = flowRow(12,
                RentoraButton.primary("Primary"),
                RentoraButton.primary("Add user", Icons.Icon.PLUS),
                RentoraButton.secondary("Secondary"),
                RentoraButton.secondary("Export CSV", Icons.Icon.DOWNLOAD),
                RentoraButton.danger("Destructive"),
                disabledBtn,
                focusBtn);

        RentoraButton lockedBtn = RentoraButton.small("Edit (locked)");
        lockedBtn.setEnabled(false);
        RentoraButton iconOnly = RentoraButton.iconOnly(Icons.Icon.LOGOUT, "Icon-only action");
        iconOnly.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                toastManager.show("Icon-only button clicked.");
            }
        });
        JPanel row2 = flowRow(12,
                RentoraButton.small("Edit"),
                RentoraButton.smallDanger("Delete"),
                lockedBtn,
                iconOnly);

        RentoraButton okToast = RentoraButton.secondary("Trigger success toast");
        okToast.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                toastManager.show("Changes saved.");
            }
        });
        RentoraButton errToast = RentoraButton.secondary("Trigger error toast");
        errToast.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                toastManager.showError("Vehicle has active or upcoming rentals.");
            }
        });
        RentoraButton modalBtn = RentoraButton.danger("Open confirm modal");
        modalBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                confirmModal.show(
                        "Delete vehicle",
                        "Delete Toyota Corolla (V-0001)? This cannot be undone.",
                        "Delete vehicle",
                        new Runnable() {
                            @Override
                            public void run() {
                                toastManager.show("Confirmed modal action.");
                            }
                        });
            }
        });
        JPanel row3 = flowRow(12, okToast, errToast, modalBtn);

        card.add(row1);
        card.add(Box.createVerticalStrut(10));
        card.add(row2);
        card.add(Box.createVerticalStrut(10));
        card.add(row3);
        return card;
    }

    private Card buildBadgesAndTabsSection() {
        Card card = Card.padded(DesignTokens.SPACE_20);
        card.setAlignmentX(LEFT_ALIGNMENT);
        card.add(sectionTitle("Status Badges & Tab Bars"));
        card.add(Box.createVerticalStrut(14));

        JPanel badges = flowRow(10,
                new StatusBadge("Available", StatusTone.OK),
                new StatusBadge("Rented", StatusTone.RENT),
                new StatusBadge("Under maintenance", StatusTone.MNT),
                new StatusBadge("Blocked", StatusTone.BAD),
                new StatusBadge("Cancelled", StatusTone.MUT));

        final JLabel caption = new JLabel("Selected tab: all");
        caption.setFont(DesignTokens.fontRegular(12f));
        caption.setForeground(DesignTokens.MUTED);
        caption.setAlignmentX(LEFT_ALIGNMENT);

        TabBar countTabs = new TabBar();
        countTabs.setAlignmentX(LEFT_ALIGNMENT);
        countTabs.setTabs(Arrays.asList(
                new TabBar.TabOption("all", "All", 10),
                new TabBar.TabOption("avail", "Available", 7),
                new TabBar.TabOption("rent", "Rented", 2),
                new TabBar.TabOption("mnt", "Under maintenance", 1)), "all");
        countTabs.setOnSelect(new Consumer<String>() {
            @Override
            public void accept(String key) {
                caption.setText("Selected standard tab: " + key);
            }
        });

        TabBar pillTabs = new TabBar();
        pillTabs.setPillContainer(true);
        pillTabs.setAlignmentX(LEFT_ALIGNMENT);
        pillTabs.setTabs(Arrays.asList(
                new TabBar.TabOption("month", "This month"),
                new TabBar.TabOption("last", "Last month"),
                new TabBar.TabOption("custom", "Custom")), "month");
        pillTabs.setOnSelect(new Consumer<String>() {
            @Override
            public void accept(String key) {
                caption.setText("Selected pill tab: " + key);
            }
        });

        card.add(badges);
        card.add(Box.createVerticalStrut(14));
        card.add(countTabs);
        card.add(Box.createVerticalStrut(14));
        card.add(pillTabs);
        card.add(Box.createVerticalStrut(10));
        card.add(caption);
        return card;
    }

    private Card buildFormControlsSection() {
        Card card = Card.padded(DesignTokens.SPACE_20);
        card.setAlignmentX(LEFT_ALIGNMENT);
        card.add(sectionTitle("Form Fields, Search & Selection Controls"));
        card.add(Box.createVerticalStrut(14));

        JTextField defTf = FormField.createTextField("");
        defTf.setText("Toyota");
        FormField defaultField = new FormField("Default", defTf);

        JTextField focusTf = FormField.createTextField("");
        focusTf.setText("Corolla");
        FormField.setFocusDemo(focusTf, true);
        FormField focusField = new FormField("Focus", focusTf);

        JTextField errTf = FormField.createTextField("");
        errTf.setText("2026-11-23");
        FormField errField = new FormField("Error", errTf);
        errField.setError("Vehicle is already booked on these dates.");

        JTextField roTf = FormField.createTextField("");
        roTf.setText("U-1001");
        roTf.setEditable(false);
        FormField roField = new FormField("Read-only (user ID)", null, roTf, "Assigned by system");

        JPanel row1 = new JPanel(new GridLayout(1, 4, 16, 0));
        row1.setOpaque(false);
        row1.setAlignmentX(LEFT_ALIGNMENT);
        row1.add(defaultField);
        row1.add(focusField);
        row1.add(errField);
        row1.add(roField);

        JComboBox<String> combo = FormField.createComboBox(new String[]{"Sedan", "SUV", "Economy"});
        FormField comboField = new FormField("Vehicle type", combo);

        JTextField dateTf = FormField.createTextField("YYYY-MM-DD");
        dateTf.setText("2026-12-06");
        FormField dateField = new FormField("Expected return", dateTf);

        JPanel row2 = new JPanel(new GridLayout(1, 2, 16, 0));
        row2.setOpaque(false);
        row2.setAlignmentX(LEFT_ALIGNMENT);
        row2.add(comboField);
        row2.add(dateField);

        FormField notesField = new FormField("Notes (optional)", FormField.createTextArea(3));
        notesField.setAlignmentX(LEFT_ALIGNMENT);

        SearchInput search = new SearchInput("Search by name, email or ID");
        JCheckBox check = new JCheckBox("Keep me signed in on this device", true);
        check.setOpaque(false);
        check.setFont(DesignTokens.fontRegular(14f));
        check.setForeground(DesignTokens.SLATE_700);
        check.setFocusPainted(false);

        ButtonGroup group = new ButtonGroup();
        RadioCard availRadio = new RadioCard("Available", true);
        RadioCard mntRadio = new RadioCard("Under maintenance", false);
        group.add(availRadio);
        group.add(mntRadio);

        JPanel controls = flowRow(12, search, check, availRadio, mntRadio);

        card.add(row1);
        card.add(Box.createVerticalStrut(14));
        card.add(row2);
        card.add(Box.createVerticalStrut(14));
        card.add(notesField);
        card.add(Box.createVerticalStrut(14));
        card.add(controls);
        return card;
    }

    private Card buildAlertsAndAvatarsSection() {
        Card card = Card.padded(DesignTokens.SPACE_20);
        card.setAlignmentX(LEFT_ALIGNMENT);
        card.add(sectionTitle("Alerts & Avatars"));
        card.add(Box.createVerticalStrut(14));

        AlertBanner ok = new AlertBanner("Toyota Corolla is free for the selected dates.", StatusTone.OK);
        ok.setAlignmentX(LEFT_ALIGNMENT);
        AlertBanner mnt = new AlertBanner("This rental is 1 day late.", StatusTone.MNT);
        mnt.setAlignmentX(LEFT_ALIGNMENT);
        AlertBanner bad = new AlertBanner("Overlaps R-1049 (Nov 22 to Nov 25).", StatusTone.BAD);
        bad.setAlignmentX(LEFT_ALIGNMENT);

        JPanel avatars = flowRow(16, new Avatar("LH"), new Avatar("OF"), new Avatar("SI", true));

        card.add(ok);
        card.add(Box.createVerticalStrut(10));
        card.add(mnt);
        card.add(Box.createVerticalStrut(10));
        card.add(bad);
        card.add(Box.createVerticalStrut(14));
        card.add(avatars);
        return card;
    }

    private Card buildSidebarSection(DataStore dataStore) {
        Card card = Card.padded(DesignTokens.SPACE_20);
        card.setAlignmentX(LEFT_ALIGNMENT);
        card.add(sectionTitle("Sidebar (RBAC Navigation)"));
        card.add(Box.createVerticalStrut(14));

        final User admin = dataStore.findUserByEmail("layla@rentora.com").orElseThrow();
        final User employee = dataStore.findUserByEmail("omar@rentora.com").orElseThrow();
        final User customer = dataStore.findUserByEmail("karim@mail.com").orElseThrow();

        final Sidebar previewSidebar = new Sidebar();
        previewSidebar.setUser(admin);
        previewSidebar.setActiveRoute(NavRoute.USERS);
        previewSidebar.setOnNavigate(new Consumer<NavRoute>() {
            @Override
            public void accept(NavRoute route) {
                previewSidebar.setActiveRoute(route);
                toastManager.show("Sidebar navigated to: " + route.labelFor(previewSidebar.getCurrentUser().getRole()));
            }
        });
        previewSidebar.setOnLogout(new Runnable() {
            @Override
            public void run() {
                toastManager.show("Sidebar logout clicked.");
            }
        });

        JPanel sidebarWrap = new JPanel(new BorderLayout());
        sidebarWrap.setBorder(BorderFactory.createLineBorder(DesignTokens.BORDER, 1));
        sidebarWrap.setPreferredSize(new Dimension(254, 700));
        sidebarWrap.setMaximumSize(new Dimension(254, 700));
        sidebarWrap.add(previewSidebar, BorderLayout.CENTER);

        TabBar roleSwitch = new TabBar();
        roleSwitch.setAlignmentX(LEFT_ALIGNMENT);
        roleSwitch.setTabs(Arrays.asList(
                new TabBar.TabOption("admin", "Admin"),
                new TabBar.TabOption("employee", "Employee"),
                new TabBar.TabOption("customer", "Customer")), "admin");
        roleSwitch.setOnSelect(new Consumer<String>() {
            @Override
            public void accept(String key) {
                User target;
                if ("employee".equals(key)) {
                    target = employee;
                } else if ("customer".equals(key)) {
                    target = customer;
                } else {
                    target = admin;
                }
                previewSidebar.setUser(target);
                previewSidebar.setActiveRoute(target.getRole() == Role.ADMIN ? NavRoute.USERS : NavRoute.FLEET);
            }
        });

        JLabel switchHint = new JLabel("Switch role to preview RBAC sidebar sections:");
        switchHint.setAlignmentX(LEFT_ALIGNMENT);
        AlertBanner rbacInfo = new AlertBanner("Customers see 'My rentals' instead of 'Rentals' and only 3 routes.", StatusTone.OK);
        rbacInfo.setAlignmentX(LEFT_ALIGNMENT);

        JPanel rightCol = new JPanel();
        rightCol.setOpaque(false);
        rightCol.setLayout(new BoxLayout(rightCol, BoxLayout.Y_AXIS));
        rightCol.add(switchHint);
        rightCol.add(Box.createVerticalStrut(12));
        rightCol.add(roleSwitch);
        rightCol.add(Box.createVerticalStrut(12));
        rightCol.add(rbacInfo);

        JPanel row = new JPanel(new BorderLayout(20, 0));
        row.setOpaque(false);
        row.setAlignmentX(LEFT_ALIGNMENT);
        row.add(sidebarWrap, BorderLayout.WEST);
        row.add(rightCol, BorderLayout.CENTER);

        card.add(row);
        return card;
    }

    private Card buildCardsSection() {
        Card card = Card.padded(DesignTokens.SPACE_20);
        card.setAlignmentX(LEFT_ALIGNMENT);
        card.add(sectionTitle("VehicleCard, KpiCard, SummaryBox & Side Panel"));
        card.add(Box.createVerticalStrut(14));

        JComboBox<String> statusPicker = FormField.createComboBox(new String[]{"Available", "Rented", "Under maintenance"});
        FormField statusField = new FormField("Update status", statusPicker);
        VehicleCard fleetCard = new VehicleCard("V-0001", "Toyota Corolla", 2024, "Sedan", 48.0, "Available", StatusTone.OK, statusField);
        VehicleCard compactCard = VehicleCard.compact("V-0003", "Kia Sportage", 2024, "SUV", 72.0, "Rented", StatusTone.RENT);

        KpiCard kpiCard = new KpiCard("Total revenue", "$1,248.00", "Nov 1 to Nov 30, 2026");
        kpiCard.setAlignmentX(LEFT_ALIGNMENT);

        Card sidePanel = Card.sidePanel();
        sidePanel.setAlignmentX(LEFT_ALIGNMENT);
        JLabel sideTitle = sectionTitle("Side panel");
        SummaryBox sumBox = new SummaryBox("New total \u00b7 5 days", "$360.00");
        sumBox.setAlignmentX(LEFT_ALIGNMENT);
        AlertBanner banner = new AlertBanner("Vehicle is free for the new dates.", StatusTone.OK);
        banner.setAlignmentX(LEFT_ALIGNMENT);
        sidePanel.add(sideTitle);
        sidePanel.add(Box.createVerticalStrut(14));
        sidePanel.add(sumBox);
        sidePanel.add(Box.createVerticalStrut(14));
        sidePanel.add(banner);
        sidePanel.setPreferredSize(new Dimension(340, 175));
        sidePanel.setMaximumSize(new Dimension(340, 200));

        JPanel rightCol = new JPanel();
        rightCol.setOpaque(false);
        rightCol.setLayout(new BoxLayout(rightCol, BoxLayout.Y_AXIS));
        rightCol.setPreferredSize(new Dimension(340, 310));
        rightCol.add(kpiCard);
        rightCol.add(Box.createVerticalStrut(16));
        rightCol.add(sidePanel);

        JPanel row = flowRow(20, fleetCard, compactCard, rightCol);
        card.add(row);
        return card;
    }

    private Card buildTablesSection() {
        Card card = Card.padded(DesignTokens.SPACE_20);
        card.setAlignmentX(LEFT_ALIGNMENT);
        card.add(sectionTitle("DataTable & PaginationBar"));
        card.add(Box.createVerticalStrut(14));

        DefaultTableModel compactModel = new DefaultTableModel(new Object[]{"Vehicle", "Daily price", "Status"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        compactModel.addRow(new Object[]{"Toyota Corolla", "$48.00", new DataTable.StatusValue("Available", StatusTone.OK)});
        compactModel.addRow(new Object[]{"Kia Sportage (selected)", "$72.00", new DataTable.StatusValue("Rented", StatusTone.RENT)});
        JTable compactTable = new JTable(compactModel);
        DataTable.style(compactTable, 52);
        compactTable.getColumnModel().getColumn(0).setCellRenderer(DataTable.strongTextRenderer());
        compactTable.getColumnModel().getColumn(0).setPreferredWidth(240);
        compactTable.getColumnModel().getColumn(1).setPreferredWidth(140);
        compactTable.getColumnModel().getColumn(2).setCellRenderer(new DataTable.StatusCellRenderer());
        compactTable.getColumnModel().getColumn(2).setPreferredWidth(160);
        compactTable.setRowSelectionInterval(1, 1);

        Card compactCard = new Card();
        compactCard.setAlignmentX(LEFT_ALIGNMENT);
        compactCard.setMaximumSize(new Dimension(640, 300));
        compactCard.add(DataTable.wrapInScrollPane(compactTable));

        final DefaultTableModel fullModel = new DefaultTableModel(
                new Object[]{"Vehicle ID", "Brand & model", "Type", "Daily price", "Status", "Actions"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 5;
            }
        };
        final JTable fullTable = new JTable(fullModel);
        DataTable.style(fullTable, 56);
        fullTable.getColumnModel().getColumn(0).setCellRenderer(DataTable.mutedTextRenderer());
        fullTable.getColumnModel().getColumn(1).setCellRenderer(DataTable.strongTextRenderer());
        fullTable.getColumnModel().getColumn(4).setCellRenderer(new DataTable.StatusCellRenderer());
        fullTable.getColumnModel().getColumn(4).setPreferredWidth(160);
        DataTable.ActionCell actionCell = new DataTable.ActionCell(
                new IntConsumer() {
                    @Override
                    public void accept(int row) {
                        toastManager.show("Edit " + fullModel.getValueAt(row, 0));
                    }
                },
                new IntConsumer() {
                    @Override
                    public void accept(final int row) {
                        final Object id = fullModel.getValueAt(row, 0);
                        confirmModal.show(
                                "Delete vehicle",
                                "Delete " + fullModel.getValueAt(row, 1) + " (" + id + ")?",
                                "Delete vehicle",
                                new Runnable() {
                                    @Override
                                    public void run() {
                                        toastManager.show("Deleted " + id);
                                    }
                                });
                    }
                });
        fullTable.getColumnModel().getColumn(5).setCellRenderer(actionCell);
        fullTable.getColumnModel().getColumn(5).setCellEditor(actionCell);
        fullTable.getColumnModel().getColumn(5).setPreferredWidth(155);

        final JScrollPane fullScroll = DataTable.wrapInScrollPane(fullTable);
        final PaginationBar pager = new PaginationBar();
        final int pageSize = 3;
        loadVehiclePage(fullModel, fullTable, fullScroll, pager, 0, pageSize);
        fullTable.setRowSelectionInterval(1, 1);

        pager.setOnPageChange(new IntConsumer() {
            @Override
            public void accept(int page) {
                loadVehiclePage(fullModel, fullTable, fullScroll, pager, page, pageSize);
            }
        });

        Card fullCard = new Card();
        fullCard.setAlignmentX(LEFT_ALIGNMENT);
        pager.setAlignmentX(LEFT_ALIGNMENT);
        fullCard.add(fullScroll);
        fullCard.add(pager);

        card.add(compactCard);
        card.add(Box.createVerticalStrut(16));
        card.add(fullCard);
        return card;
    }

    private static void loadVehiclePage(
            DefaultTableModel model,
            JTable table,
            JScrollPane scroll,
            PaginationBar pager,
            int page,
            int pageSize) {
        model.setRowCount(0);
        int from = page * pageSize;
        int to = Math.min(SAMPLE_VEHICLES.size(), from + pageSize);
        for (int i = from; i < to; i++) {
            SampleVehicle v = SAMPLE_VEHICLES.get(i);
            model.addRow(new Object[]{
                    v.id,
                    v.name,
                    v.type,
                    v.price + " / day",
                    new DataTable.StatusValue(v.status, v.tone),
                    ""
            });
        }
        DataTable.updateTableHeight(table, scroll);
        pager.update(page, pageSize, SAMPLE_VEHICLES.size(), "vehicles");
    }

    private static JLabel sectionTitle(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(DesignTokens.fontSemiBold(16f));
        lbl.setForeground(DesignTokens.INK);
        lbl.setAlignmentX(LEFT_ALIGNMENT);
        return lbl;
    }

    private static JPanel flowRow(int gap, java.awt.Component... items) {
        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, gap, 8));
        row.setOpaque(false);
        row.setAlignmentX(LEFT_ALIGNMENT);
        for (java.awt.Component item : items) {
            row.add(item);
        }
        return row;
    }
}
