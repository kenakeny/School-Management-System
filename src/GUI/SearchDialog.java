package GUI;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.util.stream.Collectors;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import schoolmanagement.*;
import schoolmanagement.Module;

/** Front end for SearchService, opened from the admin dashboard. */
class SearchDialog extends JDialog {
    private final JComboBox<String> kind = new JComboBox<>(new String[] {"Modules", "Students"});
    private final JTextField query = new JTextField(18);
    private final JComboBox<String> filter = new JComboBox<>();
    private final JLabel statusLabel = new JLabel(" ");
    private final DefaultTableModel results = new DefaultTableModel() {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable table = new JTable(results);

    SearchDialog(Frame owner) {
        super(owner, "School Management — Search Modules & Students", false);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JButton search = new JButton("Search");
        JButton clear = new JButton("Clear");
        JButton close = new JButton("Close");

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        controls.setBackground(UITheme.SURFACE);
        controls.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 1, 0, UITheme.BORDER_LIGHT),
                BorderFactory.createEmptyBorder(2, 12, 2, 12)));
        JLabel typeLabel = new JLabel("Type:");
        typeLabel.setFont(UITheme.FONT_BODY_BOLD);
        JLabel queryLabel = new JLabel("Query:");
        queryLabel.setFont(UITheme.FONT_BODY_BOLD);
        JLabel filterLabel = new JLabel("Filter:");
        filterLabel.setFont(UITheme.FONT_BODY_BOLD);
        query.setPreferredSize(new Dimension(200, 32));
        kind.setPreferredSize(new Dimension(110, 32));
        filter.setPreferredSize(new Dimension(135, 32));
        controls.add(typeLabel);
        controls.add(kind);
        controls.add(queryLabel);
        controls.add(query);
        controls.add(filterLabel);
        controls.add(filter);
        controls.add(search);
        controls.add(clear);

        JPanel top = new JPanel(new BorderLayout());
        top.add(UITheme.createHeaderPanel(
                "Search Directory",
                "Find modules by code, name, department or teacher, or filter students by enrollment."),
                BorderLayout.NORTH);
        top.add(controls, BorderLayout.CENTER);

        table.setAutoCreateRowSorter(true);
        JScrollPane scrollPane = new JScrollPane(table);
        JPanel tableWrapper = new JPanel(new BorderLayout());
        tableWrapper.setBackground(UITheme.BG_CANVAS);
        tableWrapper.setBorder(BorderFactory.createEmptyBorder(14, 18, 12, 18));
        tableWrapper.add(scrollPane, BorderLayout.CENTER);

        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(UITheme.SURFACE);
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, UITheme.BORDER_LIGHT),
                BorderFactory.createEmptyBorder(8, 18, 8, 18)));
        statusLabel.setFont(UITheme.FONT_SMALL);
        statusLabel.setForeground(UITheme.TEXT_SECONDARY);
        UITheme.markSkipped(statusLabel);
        footer.add(statusLabel, BorderLayout.WEST);
        footer.add(close, BorderLayout.EAST);

        setLayout(new BorderLayout());
        add(top, BorderLayout.NORTH);
        add(tableWrapper, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);

        UITheme.styleDialog(this, "School Management — Search Modules & Students");
        UITheme.styleTable(table);
        UITheme.stylePrimaryButton(search);
        UITheme.styleSecondaryButton(clear);
        UITheme.styleSecondaryButton(close);

        kind.addActionListener(e -> showFilters());
        filter.addActionListener(e -> runSearch());
        query.addActionListener(e -> runSearch());
        search.addActionListener(e -> runSearch());
        clear.addActionListener(e -> {
            query.setText("");
            filter.setSelectedIndex(0);
            runSearch();
        });
        close.addActionListener(e -> dispose());

        showFilters();
        setSize(840, 500);
        setMinimumSize(new Dimension(700, 380));
        setLocationRelativeTo(owner);
    }

    private void showFilters() {
        // Item order matches the enum constants in SearchService.
        filter.setModel(new DefaultComboBoxModel<>(kind.getSelectedIndex() == 0
                ? new String[] {"Any capacity", "Open seats", "Full"}
                : new String[] {"Any status", "Enrolled", "Not enrolled"}));
        runSearch();
    }

    private void runSearch() {
        int choice = filter.getSelectedIndex();
        results.setRowCount(0);
        if (kind.getSelectedIndex() == 0) {
            results.setColumnIdentifiers(new String[] {"Code", "Name", "Teacher", "Department", "Enrolled"});
            var matches = SearchService.searchModules(query.getText(), SearchService.Availability.values()[choice]);
            for (Module m : matches) {
                results.addRow(new Object[] {m.getModuleCode(), m.getModuleName(), m.getModuleTeacher().getName(),
                    m.getDepartment(), Enrollment.numberofStudents(m) + " / " + m.getMaxCapacity()});
            }
            setColumnWidths(90, 220, 170, 150, 90);
            statusLabel.setText("Showing " + matches.size() + (matches.size() == 1 ? " module" : " modules"));
        } else {
            results.setColumnIdentifiers(new String[] {"Name", "Email", "Modules"});
            var matches = SearchService.searchStudents(query.getText(), SearchService.EnrollmentStatus.values()[choice]);
            for (Student s : matches) {
                results.addRow(new Object[] {s.getName(), s.getEmail(), s.getEnrollments().stream()
                    .map(e -> e.getModule().getModuleCode()).collect(Collectors.joining(", "))});
            }
            setColumnWidths(200, 260, 280);
            statusLabel.setText("Showing " + matches.size() + (matches.size() == 1 ? " student" : " students"));
        }
    }

    private void setColumnWidths(int... widths) {
        TableColumnModel cols = table.getColumnModel();
        for (int i = 0; i < widths.length && i < cols.getColumnCount(); i++) {
            cols.getColumn(i).setPreferredWidth(widths[i]);
        }
    }
}
