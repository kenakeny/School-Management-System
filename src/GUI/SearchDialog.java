package GUI;

import java.awt.BorderLayout;
import java.awt.Frame;
import java.util.stream.Collectors;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import schoolmanagement.*;
import schoolmanagement.Module;

/** Front end for SearchService, opened from the admin dashboard. */
class SearchDialog extends JDialog {
    private final JComboBox<String> kind = new JComboBox<>(new String[] {"Modules", "Students"});
    private final JTextField query = new JTextField(18);
    private final JComboBox<String> filter = new JComboBox<>();
    private final DefaultTableModel results = new DefaultTableModel() {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };

    SearchDialog(Frame owner) {
        super(owner, "Search modules and students", false);
        JButton search = new JButton("Search");
        JPanel controls = new JPanel();
        controls.add(kind);
        controls.add(query);
        controls.add(filter);
        controls.add(search);
        add(controls, BorderLayout.NORTH);
        add(new JScrollPane(new JTable(results)), BorderLayout.CENTER);

        kind.addActionListener(e -> showFilters());
        filter.addActionListener(e -> runSearch());
        query.addActionListener(e -> runSearch());
        search.addActionListener(e -> runSearch());

        showFilters();
        setSize(700, 400);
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
            for (Module m : SearchService.searchModules(query.getText(), SearchService.Availability.values()[choice])) {
                results.addRow(new Object[] {m.getModuleCode(), m.getModuleName(), m.getModuleTeacher().getName(),
                    m.getDepartment(), Enrollment.numberofStudents(m) + " / " + m.getMaxCapacity()});
            }
        } else {
            results.setColumnIdentifiers(new String[] {"Name", "Email", "Modules"});
            for (Student s : SearchService.searchStudents(query.getText(), SearchService.EnrollmentStatus.values()[choice])) {
                results.addRow(new Object[] {s.getName(), s.getEmail(), s.getEnrollments().stream()
                    .map(e -> e.getModule().getModuleCode()).collect(Collectors.joining(", "))});
            }
        }
    }
}
