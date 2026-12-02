package com.rentora.ui.components;

import com.rentora.ui.theme.DesignTokens;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.function.IntConsumer;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

/**
 * Table pagination footer ("Showing X-Y of Z items" + Previous/Next).
 */
public class PaginationBar extends JPanel {
    private final JLabel summaryLabel = new JLabel();
    private final RentoraButton prevButton = RentoraButton.small("Previous");
    private final RentoraButton nextButton = RentoraButton.small("Next");

    private int currentPage;
    private int totalPages = 1;
    private IntConsumer onPageChange;

    public PaginationBar() {
        setOpaque(false);
        setLayout(new BorderLayout(12, 0));
        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, DesignTokens.BORDER),
                BorderFactory.createEmptyBorder(14, 16, 14, 16)));

        summaryLabel.setFont(DesignTokens.fontRegular(13f));
        summaryLabel.setForeground(DesignTokens.MUTED);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        buttons.setOpaque(false);
        buttons.add(prevButton);
        buttons.add(nextButton);

        prevButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (currentPage > 0 && onPageChange != null) {
                    onPageChange.accept(currentPage - 1);
                }
            }
        });
        nextButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (currentPage < totalPages - 1 && onPageChange != null) {
                    onPageChange.accept(currentPage + 1);
                }
            }
        });

        add(summaryLabel, BorderLayout.WEST);
        add(buttons, BorderLayout.EAST);
    }

    public void update(int page, int pageSize, int totalItems, String itemLabel) {
        this.totalPages = Math.max(1, (int) Math.ceil((double) totalItems / pageSize));
        this.currentPage = Math.max(0, Math.min(page, totalPages - 1));
        int from = totalItems == 0 ? 0 : currentPage * pageSize + 1;
        int to = Math.min(totalItems, (currentPage + 1) * pageSize);

        summaryLabel.setText(String.format("Showing %d\u2013%d of %d %s", from, to, totalItems, itemLabel));
        prevButton.setEnabled(currentPage > 0);
        nextButton.setEnabled(currentPage < totalPages - 1);
    }

    public void setOnPageChange(IntConsumer onPageChange) {
        this.onPageChange = onPageChange;
    }

    @Override
    public Dimension getMaximumSize() {
        Dimension pref = getPreferredSize();
        return new Dimension(Integer.MAX_VALUE, pref.height);
    }
}
