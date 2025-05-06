package GUI;

import Exceptions.*;
import schoolmanagement.*;
import schoolmanagement.Module;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

public class ModuleReportJFrame extends javax.swing.JFrame {
    private Admin loggedInAdmin;
    private Module selectedModule;
    private JLabel departmentValueLabel = new JLabel("N/A");
    private JLabel statusLabel = new JLabel("Enter a module code to load analytics.");
    private JPanel enrolledCard;
    private JPanel gradedCard;
    private JPanel meanCard;
    private JPanel medianCard;
    private JPanel rangeCard;
    private JPanel passRateCard;
    private JButton exportCsvButton;
    private DefaultTableModel studentsModel;
    private JTable studentsTable;

    public ModuleReportJFrame(Admin admin) {
        this.loggedInAdmin = admin;
        initComponents();
        buildModernLayout();
        setupActionListeners();
    }

    private void buildModernLayout() {
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel searchCard = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        searchCard.setBackground(UITheme.SURFACE);
        searchCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.BORDER_LIGHT, 1),
                BorderFactory.createEmptyBorder(2, 10, 2, 10)));
        moduleCode.setFont(UITheme.FONT_BODY_BOLD);
        moduleCode.setForeground(UITheme.TEXT_PRIMARY);
        moduleCodeField.setPreferredSize(new Dimension(220, 32));
        searchCard.add(moduleCode);
        searchCard.add(moduleCodeField);
        searchCard.add(searchButton);

        JPanel infoCard = new JPanel(new GridLayout(2, 3, 18, 10));
        infoCard.setBackground(UITheme.SURFACE);
        infoCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(UITheme.BORDER_LIGHT, 1),
                BorderFactory.createEmptyBorder(12, 16, 12, 16)));
        infoCard.add(makeInfoCell("Module Name", moduleNameValueLabel));
        infoCard.add(makeInfoCell("Credits", creditsValueLabel));
        infoCard.add(makeInfoCell("Department", departmentValueLabel));
        infoCard.add(makeInfoCell("Teacher", teacherValueLabel));
        infoCard.add(makeInfoCell("Max Capacity", capacityValueLabel));
        infoCard.add(makeInfoCell("Time Slots", timeSlotsValueLabel));

        enrolledCard = UITheme.createStatCard("Enrolled", "—", UITheme.NAVY);
        gradedCard = UITheme.createStatCard("Graded", "—", UITheme.INDIGO);
        meanCard = UITheme.createStatCard("Mean", "—", UITheme.INDIGO);
        medianCard = UITheme.createStatCard("Median", "—", UITheme.NAVY);
        rangeCard = UITheme.createStatCard("Min / Max", "—", UITheme.SLATE_MID);
        passRateCard = UITheme.createStatCard("Pass Rate", "—", UITheme.INDIGO);
        for (var c : rangeCard.getComponents()) {
            if (c instanceof JLabel lbl && lbl.getFont().getSize() >= 18) {
                lbl.setFont(new Font(UITheme.fontFamily(), Font.BOLD, 16));
            }
        }

        JPanel statsRow = new JPanel(new GridLayout(1, 6, 10, 0));
        statsRow.setOpaque(false);
        statsRow.add(enrolledCard);
        statsRow.add(gradedCard);
        statsRow.add(meanCard);
        statsRow.add(medianCard);
        statsRow.add(rangeCard);
        statsRow.add(passRateCard);

        JPanel topStack = new JPanel();
        topStack.setOpaque(false);
        topStack.setLayout(new BoxLayout(topStack, BoxLayout.Y_AXIS));
        topStack.add(searchCard);
        topStack.add(Box.createVerticalStrut(10));
        topStack.add(infoCard);
        topStack.add(Box.createVerticalStrut(12));
        topStack.add(statsRow);

        studentsModel = new DefaultTableModel(
                new Object[0][0],
                new String[] {"Student", "Email", "Time Slot", "Score (%)", "Grade"}) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        studentsTable = new JTable(studentsModel);
        studentsTable.setAutoCreateRowSorter(true);
        TableColumnModel cols = studentsTable.getColumnModel();
        cols.getColumn(0).setPreferredWidth(180);
        cols.getColumn(1).setPreferredWidth(250);
        cols.getColumn(2).setPreferredWidth(100);
        cols.getColumn(3).setPreferredWidth(100);
        cols.getColumn(4).setPreferredWidth(80);
        JScrollPane tableScroll = new JScrollPane(studentsTable);

        JPanel body = new JPanel(new BorderLayout(0, 12));
        body.setBackground(UITheme.BG_CANVAS);
        body.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));
        body.add(topStack, BorderLayout.NORTH);
        body.add(tableScroll, BorderLayout.CENTER);

        exportCsvButton = new JButton("Export CSV...");
        exportCsvButton.setEnabled(false);
        exportCsvButton.addActionListener(e -> exportCsv(selectedModule));

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        actions.setOpaque(false);
        actions.add(closeButton);
        actions.add(generateReportButton);
        actions.add(exportCsvButton);

        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(UITheme.SURFACE);
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, UITheme.BORDER_LIGHT),
                BorderFactory.createEmptyBorder(10, 20, 10, 20)));
        statusLabel.setFont(UITheme.FONT_SMALL);
        statusLabel.setForeground(UITheme.TEXT_SECONDARY);
        UITheme.markSkipped(statusLabel);
        footer.add(statusLabel, BorderLayout.WEST);
        footer.add(actions, BorderLayout.EAST);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.BG_CANVAS);
        root.add(UITheme.createHeaderPanel(
                "Module Report & Grade Analytics",
                "Inspect module metadata, grade statistics, student scores, and export CSV reports."),
                BorderLayout.NORTH);
        root.add(body, BorderLayout.CENTER);
        root.add(footer, BorderLayout.SOUTH);

        setContentPane(root);
        setResizable(true);
        setSize(940, 650);
        setMinimumSize(new Dimension(780, 520));
        UITheme.styleFrame(this, "School Management — Module Report & Analytics");
        UITheme.styleTable(studentsTable);
        UITheme.stylePrimaryButton(searchButton);
        UITheme.stylePrimaryButton(exportCsvButton);
        UITheme.styleSecondaryButton(generateReportButton);
        UITheme.styleSecondaryButton(closeButton);
    }

    private JPanel makeInfoCell(String captionText, JLabel valueLabel) {
        JPanel cell = new JPanel(new BorderLayout(0, 2));
        cell.setOpaque(false);
        JLabel caption = new JLabel(captionText.toUpperCase(Locale.ROOT));
        caption.setFont(UITheme.FONT_KPI_LABEL);
        caption.setForeground(UITheme.SLATE_LIGHT);
        UITheme.markSkipped(caption);
        valueLabel.setFont(UITheme.FONT_BODY_BOLD);
        valueLabel.setForeground(UITheme.TEXT_PRIMARY);
        UITheme.markSkipped(valueLabel);
        cell.add(caption, BorderLayout.NORTH);
        cell.add(valueLabel, BorderLayout.CENTER);
        return cell;
    }
    
    private void setupActionListeners() {
        moduleCodeField.addActionListener(e -> searchModule());
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchModule();
            }
        });

        generateReportButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                generateReport();
            }
        });
        
        closeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }
    
    private void searchModule() {
        String moduleCode = moduleCodeField.getText().trim();
        if (moduleCode.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter a module code", 
                "Validation Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            selectedModule = Module.findByCode(moduleCode);
            if (selectedModule == null) {
                JOptionPane.showMessageDialog(this,
                    "Module not found.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
                clearModuleInfo();
                generateReportButton.setEnabled(false);
                exportCsvButton.setEnabled(false);
                statusLabel.setText("Module not found: " + moduleCode);
            } else {
                displayModuleInfo(selectedModule);
                generateReportButton.setEnabled(true);
                exportCsvButton.setEnabled(true);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, 
                "Error searching for module: " + ex.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void displayModuleInfo(Module module) {
        moduleNameValueLabel.setText(module.getModuleName());
        creditsValueLabel.setText(String.valueOf(module.getModuleCredits()));
        String dept = module.getDepartment();
        departmentValueLabel.setText(dept == null || dept.isBlank() ? "Unassigned" : dept);
        teacherValueLabel.setText(module.getModuleTeacher().getName() + " (" + module.getModuleTeacher().getEmail() + ")");
        capacityValueLabel.setText(String.valueOf(module.getMaxCapacity()));

        StringBuilder timeSlotsText = new StringBuilder();
        String[] timeSlots = module.getTimeSlots();
        for (int i = 0; i < timeSlots.length; i++) {
            timeSlotsText.append(timeSlots[i]);
            if (i < timeSlots.length - 1) {
                timeSlotsText.append(", ");
            }
        }
        timeSlotsValueLabel.setText(timeSlotsText.toString());

        GradeAnalytics.ModuleStats stats = GradeAnalytics.statsFor(module);
        UITheme.setStatValue(enrolledCard, String.valueOf(stats.enrolled()));
        UITheme.setStatValue(gradedCard, String.valueOf(stats.graded()));
        UITheme.setStatValue(meanCard, formatStat(stats.mean()));
        UITheme.setStatValue(medianCard, formatStat(stats.median()));
        UITheme.setStatValue(rangeCard,
                Double.isNaN(stats.min()) ? "N/A" : formatStat(stats.min()) + " / " + formatStat(stats.max()));
        UITheme.setStatValue(passRateCard,
                Double.isNaN(stats.passRate()) ? "N/A" : formatStat(stats.passRate()) + "%");

        studentsModel.setRowCount(0);
        List<Enrollment> enrollments = Enrollment.getAllEnrollments().stream()
                .filter(e -> e.getModule().getModuleCode().equals(module.getModuleCode()))
                .sorted(Comparator.comparing(e -> e.getStudent().getEmail()))
                .toList();
        for (Enrollment e : enrollments) {
            double score = e.getPercentage();
            studentsModel.addRow(new Object[] {
                e.getStudent().getName(),
                e.getStudent().getEmail(),
                e.getTimeSlot(),
                Double.isNaN(score) ? "N/A" : formatStat(score),
                Double.isNaN(score) ? "N/A" : Transcript.letterGrade(score)
            });
        }
        statusLabel.setText(module.getModuleCode() + " — " + enrollments.size()
                + (enrollments.size() == 1 ? " enrolled student" : " enrolled students"));
    }

    private void clearModuleInfo() {
        moduleNameValueLabel.setText("N/A");
        creditsValueLabel.setText("N/A");
        departmentValueLabel.setText("N/A");
        teacherValueLabel.setText("N/A");
        capacityValueLabel.setText("N/A");
        timeSlotsValueLabel.setText("N/A");
        UITheme.setStatValue(enrolledCard, "—");
        UITheme.setStatValue(gradedCard, "—");
        UITheme.setStatValue(meanCard, "—");
        UITheme.setStatValue(medianCard, "—");
        UITheme.setStatValue(rangeCard, "—");
        UITheme.setStatValue(passRateCard, "—");
        studentsModel.setRowCount(0);
    }

    private static String formatStat(double value) {
        return Double.isNaN(value) ? "N/A" : String.format(Locale.ROOT, "%.2f", value);
    }
    
    private void generateReport() {
        if (selectedModule == null) {
            JOptionPane.showMessageDialog(this, 
                "No module selected.", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            loggedInAdmin.generateModuleReport(selectedModule);
            showStatistics(selectedModule);
        } catch (ModuleNotFoundException ex) {
            JOptionPane.showMessageDialog(this,
                "Error generating report: " + ex.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showStatistics(Module module) {
        Object[] options = {"Export CSV...", "Close"};
        int choice = JOptionPane.showOptionDialog(this, GradeAnalytics.statsFor(module).summary(),
                "Grade statistics for " + module.getModuleCode(), JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE, null, options, options[1]);
        if (choice == 0) {
            exportCsv(module);
        }
    }

    private void exportCsv(Module module) {
        if (module == null) {
            return;
        }
        Path file = Exports.chooseFile(this, module.getModuleCode() + "-grades.csv");
        if (file == null) {
            return;
        }
        try {
            GradeAnalytics.exportCsv(module, file);
            JOptionPane.showMessageDialog(this, "Grade report saved to " + file);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Could not save the report: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        Header = new javax.swing.JLabel();
        searchModulePanel = new javax.swing.JPanel();
        moduleCode = new javax.swing.JLabel();
        moduleCodeField = new javax.swing.JTextField();
        searchButton = new javax.swing.JButton();
        infoPanel = new javax.swing.JPanel();
        moduleName = new javax.swing.JLabel();
        moduleNameValueLabel = new javax.swing.JLabel();
        Credits = new javax.swing.JLabel();
        creditsValueLabel = new javax.swing.JLabel();
        Teacher = new javax.swing.JLabel();
        teacherValueLabel = new javax.swing.JLabel();
        maxCapacity = new javax.swing.JLabel();
        capacityValueLabel = new javax.swing.JLabel();
        timeSlots = new javax.swing.JLabel();
        timeSlotsValueLabel = new javax.swing.JLabel();
        buttonPanel = new javax.swing.JPanel();
        generateReportButton = new javax.swing.JButton();
        closeButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Module Report");
        setAlwaysOnTop(true);
        setResizable(false);

        mainPanel.setBackground(new java.awt.Color(23, 23, 30));
        mainPanel.setForeground(new java.awt.Color(255, 255, 255));

        Header.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Header.setForeground(new java.awt.Color(255, 255, 255));
        Header.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Header.setText("Module Report");
        Header.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        searchModulePanel.setBackground(new java.awt.Color(23, 23, 30));
        searchModulePanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 20, 10, 20));

        moduleCode.setForeground(new java.awt.Color(255, 255, 255));
        moduleCode.setText("Module Code:");

        moduleCodeField.setBackground(new java.awt.Color(40, 40, 40));
        moduleCodeField.setPreferredSize(new java.awt.Dimension(200, 22));

        searchButton.setBackground(new java.awt.Color(40, 40, 40));
        searchButton.setForeground(new java.awt.Color(255, 255, 255));
        searchButton.setText("Search");

        javax.swing.GroupLayout searchModulePanelLayout = new javax.swing.GroupLayout(searchModulePanel);
        searchModulePanel.setLayout(searchModulePanelLayout);
        searchModulePanelLayout.setHorizontalGroup(
            searchModulePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(searchModulePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(moduleCode)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(moduleCodeField, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(searchButton)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        searchModulePanelLayout.setVerticalGroup(
            searchModulePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(searchModulePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(searchModulePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(moduleCode)
                    .addComponent(moduleCodeField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(searchButton))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        infoPanel.setBackground(new java.awt.Color(23, 23, 30));
        infoPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Module Information", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 12), new java.awt.Color(255, 255, 255))); // NOI18N
        infoPanel.setForeground(new java.awt.Color(255, 255, 255));

        moduleName.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        moduleName.setForeground(new java.awt.Color(255, 255, 255));
        moduleName.setText("Module Name:");

        moduleNameValueLabel.setForeground(new java.awt.Color(255, 255, 255));
        moduleNameValueLabel.setText("N/A");

        Credits.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Credits.setForeground(new java.awt.Color(255, 255, 255));
        Credits.setText("Credits:");

        creditsValueLabel.setForeground(new java.awt.Color(255, 255, 255));
        creditsValueLabel.setText("N/A");

        Teacher.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Teacher.setForeground(new java.awt.Color(255, 255, 255));
        Teacher.setText("Teacher:");

        teacherValueLabel.setForeground(new java.awt.Color(255, 255, 255));
        teacherValueLabel.setText("N/A");

        maxCapacity.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        maxCapacity.setForeground(new java.awt.Color(255, 255, 255));
        maxCapacity.setText("Max Capacity:");

        capacityValueLabel.setForeground(new java.awt.Color(255, 255, 255));
        capacityValueLabel.setText("N/A");

        timeSlots.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        timeSlots.setForeground(new java.awt.Color(255, 255, 255));
        timeSlots.setText("Time Slots:");

        timeSlotsValueLabel.setForeground(new java.awt.Color(255, 255, 255));
        timeSlotsValueLabel.setText("N/A");

        javax.swing.GroupLayout infoPanelLayout = new javax.swing.GroupLayout(infoPanel);
        infoPanel.setLayout(infoPanelLayout);
        infoPanelLayout.setHorizontalGroup(
            infoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(infoPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(infoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(infoPanelLayout.createSequentialGroup()
                        .addComponent(moduleName)
                        .addGap(18, 18, 18)
                        .addComponent(moduleNameValueLabel))
                    .addGroup(infoPanelLayout.createSequentialGroup()
                        .addComponent(Credits)
                        .addGap(18, 18, 18)
                        .addComponent(creditsValueLabel))
                    .addGroup(infoPanelLayout.createSequentialGroup()
                        .addComponent(Teacher)
                        .addGap(18, 18, 18)
                        .addComponent(teacherValueLabel))
                    .addGroup(infoPanelLayout.createSequentialGroup()
                        .addComponent(maxCapacity)
                        .addGap(18, 18, 18)
                        .addComponent(capacityValueLabel))
                    .addGroup(infoPanelLayout.createSequentialGroup()
                        .addComponent(timeSlots)
                        .addGap(18, 18, 18)
                        .addComponent(timeSlotsValueLabel)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        infoPanelLayout.setVerticalGroup(
            infoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(infoPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(infoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(moduleName)
                    .addComponent(moduleNameValueLabel))
                .addGap(18, 18, 18)
                .addGroup(infoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Credits)
                    .addComponent(creditsValueLabel))
                .addGap(18, 18, 18)
                .addGroup(infoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Teacher)
                    .addComponent(teacherValueLabel))
                .addGap(18, 18, 18)
                .addGroup(infoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(maxCapacity)
                    .addComponent(capacityValueLabel))
                .addGap(18, 18, 18)
                .addGroup(infoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(timeSlots)
                    .addComponent(timeSlotsValueLabel))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        buttonPanel.setBackground(new java.awt.Color(23, 23, 30));

        generateReportButton.setBackground(new java.awt.Color(40, 40, 40));
        generateReportButton.setText("Generate Report");
        generateReportButton.setEnabled(false);
        generateReportButton.setOpaque(true);

        closeButton.setBackground(new java.awt.Color(40, 40, 40));
        closeButton.setForeground(new java.awt.Color(255, 255, 255));
        closeButton.setText("Close");

        javax.swing.GroupLayout buttonPanelLayout = new javax.swing.GroupLayout(buttonPanel);
        buttonPanel.setLayout(buttonPanelLayout);
        buttonPanelLayout.setHorizontalGroup(
            buttonPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(buttonPanelLayout.createSequentialGroup()
                .addGap(94, 94, 94)
                .addComponent(generateReportButton)
                .addGap(18, 18, 18)
                .addComponent(closeButton)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        buttonPanelLayout.setVerticalGroup(
            buttonPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(buttonPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(buttonPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(generateReportButton)
                    .addComponent(closeButton))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Header, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(searchModulePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(infoPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(buttonPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addComponent(Header)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(searchModulePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(infoPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(buttonPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Credits;
    private javax.swing.JLabel Header;
    private javax.swing.JLabel Teacher;
    private javax.swing.JPanel buttonPanel;
    private javax.swing.JLabel capacityValueLabel;
    private javax.swing.JButton closeButton;
    private javax.swing.JLabel creditsValueLabel;
    private javax.swing.JButton generateReportButton;
    private javax.swing.JPanel infoPanel;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JLabel maxCapacity;
    private javax.swing.JLabel moduleCode;
    private javax.swing.JTextField moduleCodeField;
    private javax.swing.JLabel moduleName;
    private javax.swing.JLabel moduleNameValueLabel;
    private javax.swing.JButton searchButton;
    private javax.swing.JPanel searchModulePanel;
    private javax.swing.JLabel teacherValueLabel;
    private javax.swing.JLabel timeSlots;
    private javax.swing.JLabel timeSlotsValueLabel;
    // End of variables declaration//GEN-END:variables
}