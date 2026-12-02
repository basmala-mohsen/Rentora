package com.rentora.ui.components;

import com.rentora.ui.theme.DesignTokens;
import com.rentora.ui.theme.StatusTone;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.function.IntConsumer;
import javax.swing.AbstractCellEditor;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.ScrollPaneConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import javax.swing.table.TableCellEditor;
import javax.swing.table.TableCellRenderer;

/**
 * Swing JTable styling helpers matching Rentora table specifications.
 */
public final class DataTable {

    private DataTable() {
    }

    public static void style(JTable table, int rowHeight) {
        table.setRowHeight(rowHeight);
        table.setShowVerticalLines(false);
        table.setShowHorizontalLines(true);
        table.setGridColor(DesignTokens.DIVIDER);
        table.setIntercellSpacing(new Dimension(0, 1));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setBackground(DesignTokens.WHITE);
        table.setForeground(DesignTokens.INK);
        table.setSelectionBackground(DesignTokens.ROW_SELECTED);
        table.setSelectionForeground(DesignTokens.INK);
        table.setFont(DesignTokens.fontRegular(14f));
        table.setFillsViewportHeight(false);
        table.getTableHeader().setReorderingAllowed(false);
        table.getTableHeader().setResizingAllowed(true);

        JTableHeader header = table.getTableHeader();
        header.setPreferredSize(new Dimension(header.getPreferredSize().width, 42));
        header.setDefaultRenderer(new HeaderRenderer());

        table.setDefaultRenderer(Object.class, new TextCellRenderer(DesignTokens.fontRegular(14f), DesignTokens.INK));
    }

    public static JScrollPane wrapInScrollPane(JTable table) {
        JScrollPane scroll = new JScrollPane(table);
        scroll.setAlignmentX(Component.LEFT_ALIGNMENT);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(DesignTokens.WHITE);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.setVerticalScrollBarPolicy(ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        updateTableHeight(table, scroll);
        return scroll;
    }

    public static void updateTableHeight(JTable table, JScrollPane scroll) {
        int rows = table.getRowCount();
        int height = 42 + rows * table.getRowHeight();
        Dimension d = new Dimension(table.getPreferredSize().width, height);
        table.setPreferredScrollableViewportSize(d);
        scroll.setPreferredSize(new Dimension(Math.max(960, table.getPreferredSize().width), height));
        scroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, height));
        scroll.revalidate();
    }

    public static TableCellRenderer strongTextRenderer() {
        return new TextCellRenderer(DesignTokens.fontSemiBold(14f), DesignTokens.INK);
    }

    public static TableCellRenderer mutedTextRenderer() {
        return new TextCellRenderer(DesignTokens.fontRegular(14f), DesignTokens.MUTED);
    }

    /**
     * Cell renderer displaying a {@link StatusBadge} inside a JTable cell.
     */
    public static class StatusCellRenderer implements TableCellRenderer {
        private final JPanel container = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 12));
        private final StatusBadge badge = new StatusBadge("", StatusTone.MUT);

        public StatusCellRenderer() {
            container.setOpaque(true);
            container.add(badge);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            if (value instanceof StatusValue) {
                StatusValue sv = (StatusValue) value;
                badge.setStatus(sv.label, sv.tone);
            }
            container.setBackground(isSelected ? DesignTokens.ROW_SELECTED : DesignTokens.WHITE);
            return container;
        }
    }

    /**
     * Value wrapper for status cells.
     */
    public static class StatusValue {
        private final String label;
        private final StatusTone tone;

        public StatusValue(String label, StatusTone tone) {
            this.label = label;
            this.tone = tone;
        }
    }

    /**
     * Renderer and editor for inline Edit / Delete buttons inside a JTable row.
     */
    public static class ActionCell extends AbstractCellEditor implements TableCellRenderer, TableCellEditor {
        private final JPanel renderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 10));
        private final JPanel editPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 10));
        private int activeRow = -1;

        public ActionCell(final IntConsumer onEdit, final IntConsumer onDelete) {
            renderPanel.setOpaque(true);
            renderPanel.add(RentoraButton.small("Edit"));
            renderPanel.add(RentoraButton.smallDanger("Delete"));

            editPanel.setOpaque(true);
            RentoraButton editBtn = RentoraButton.small("Edit");
            RentoraButton delBtn = RentoraButton.smallDanger("Delete");
            editBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    int row = activeRow;
                    fireEditingStopped();
                    if (onEdit != null && row >= 0) {
                        onEdit.accept(row);
                    }
                }
            });
            delBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    int row = activeRow;
                    fireEditingStopped();
                    if (onDelete != null && row >= 0) {
                        onDelete.accept(row);
                    }
                }
            });
            editPanel.add(editBtn);
            editPanel.add(delBtn);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            renderPanel.setBackground(isSelected ? DesignTokens.ROW_SELECTED : DesignTokens.WHITE);
            return renderPanel;
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            this.activeRow = row;
            editPanel.setBackground(DesignTokens.ROW_SELECTED);
            return editPanel;
        }

        @Override
        public Object getCellEditorValue() {
            return "";
        }
    }

    private static class HeaderRenderer extends DefaultTableCellRenderer {
        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            JLabel lbl = (JLabel) super.getTableCellRendererComponent(table, value, false, false, row, column);
            lbl.setBackground(DesignTokens.SURFACE_50);
            lbl.setForeground(DesignTokens.MUTED);
            lbl.setFont(DesignTokens.fontSemiBold(12f));
            lbl.setOpaque(true);
            lbl.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 1, 0, DesignTokens.BORDER),
                    BorderFactory.createEmptyBorder(0, 16, 0, 16)));
            return lbl;
        }
    }

    private static class TextCellRenderer extends DefaultTableCellRenderer {
        private final Font font;
        private final Color color;

        TextCellRenderer(Font font, Color color) {
            this.font = font;
            this.color = color;
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
            JLabel lbl = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, false, row, column);
            lbl.setFont(font);
            lbl.setForeground(color);
            lbl.setBackground(isSelected ? DesignTokens.ROW_SELECTED : DesignTokens.WHITE);
            lbl.setOpaque(true);
            lbl.setBorder(BorderFactory.createEmptyBorder(0, 16, 0, 16));
            return lbl;
        }
    }
}
