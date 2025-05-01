package GUI;

import Exceptions.ModuleAlreadyExistsException;
import schoolmanagement.*;
import schoolmanagement.Module;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class AddModuleJFrame extends javax.swing.JFrame {
    private Admin loggedInAdmin;
    
    public AddModuleJFrame(Admin admin) {
        this.loggedInAdmin = admin;
        initComponents();
        setLocationRelativeTo(null);
        setupActionListeners();
    }
    
    private void setupActionListeners() {
        saveModuleButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (validateInputs()) {
                    try {
                        saveModule();
                        JOptionPane.showMessageDialog(AddModuleJFrame.this, "Module saved successfully!");
                        dispose();
                    } catch (ModuleAlreadyExistsException ex) {
                        JOptionPane.showMessageDialog(AddModuleJFrame.this, 
                                "Module with this code already exists!", 
                                "Error", JOptionPane.ERROR_MESSAGE);
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(AddModuleJFrame.this, 
                                "Error saving module: " + ex.getMessage(), 
                                "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }
    
   private void saveModule() throws ModuleAlreadyExistsException {
        String moduleCode = moduleCodeField.getText().trim();
        String moduleName = moduleNameField.getText().trim();
        int moduleCredits = Integer.parseInt(creditsField.getText().trim());
        String teacherEmail = teacherEmailField.getText().trim();
        int maxCapacity = Integer.parseInt(maxCapacityField.getText().trim());

        ArrayList<String> selectedTimeSlots = new ArrayList<>();
        if (checkBox9to11.isSelected()) selectedTimeSlots.add("9-11");
        if (checkBox11to1.isSelected()) selectedTimeSlots.add("11-1");
        if (checkBox1to3.isSelected()) selectedTimeSlots.add("1-3");

        String[] timeSlots = selectedTimeSlots.toArray(new String[0]);

        
        Teacher moduleTeacher = null;
        for (Teacher t : Teacher.getAllTeachers()) {
            if (t.getEmail().equals(teacherEmail)) {
                moduleTeacher = t;
                break;
            }
        }

        if (moduleTeacher == null) {
            JOptionPane.showMessageDialog(this, "Teacher not found!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            
            Module.loadModulesFromFile();

            
            for (Module m : Module.getAllModules()) {
                if (m.getModuleCode().equalsIgnoreCase(moduleCode)) {
                    throw new ModuleAlreadyExistsException();
                }
            }

            
            new Module(moduleCode, moduleName, moduleTeacher, moduleCredits, maxCapacity, timeSlots);

            
            Module.saveModulesToFile();
            
        } catch (ModuleAlreadyExistsException e) {
            throw e; 
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, 
                "Error during file operations: " + e.getMessage(), 
                "File Error", JOptionPane.ERROR_MESSAGE);
            throw e; 
        }
    }

   private boolean validateInputs() {
        
        if (moduleCodeField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Module code cannot be empty", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (moduleNameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Module name cannot be empty", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        try {
            int credits = Integer.parseInt(creditsField.getText().trim());
            if (credits <= 0) {
                JOptionPane.showMessageDialog(this, "Credits must be a positive number", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Credits must be a valid number", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        try {
            int capacity = Integer.parseInt(maxCapacityField.getText().trim());
            if (capacity <= 0) {
                JOptionPane.showMessageDialog(this, "Maximum capacity must be a positive number", "Validation Error", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Maximum capacity must be a valid number", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (teacherEmailField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Teacher email cannot be empty", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (!checkBox9to11.isSelected() && !checkBox11to1.isSelected() && !checkBox1to3.isSelected()) {
            JOptionPane.showMessageDialog(this, "Please select at least one time slot", "Validation Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        return true;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        Header = new javax.swing.JLabel();
        Info = new javax.swing.JPanel();
        moduleCode = new javax.swing.JLabel();
        moduleCodeField = new javax.swing.JTextField();
        moduleName = new javax.swing.JLabel();
        moduleNameField = new javax.swing.JTextField();
        Credits = new javax.swing.JLabel();
        creditsField = new javax.swing.JTextField();
        teacherEmail = new javax.swing.JLabel();
        teacherEmailField = new javax.swing.JTextField();
        maxCapacity = new javax.swing.JLabel();
        maxCapacityField = new javax.swing.JTextField();
        timeSlots = new javax.swing.JLabel();
        timeSlotPanel = new javax.swing.JPanel();
        checkBox9to11 = new javax.swing.JCheckBox();
        checkBox11to1 = new javax.swing.JCheckBox();
        checkBox1to3 = new javax.swing.JCheckBox();
        cancelButton = new javax.swing.JButton();
        saveModuleButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Add New Module");
        setAlwaysOnTop(true);
        setResizable(false);

        mainPanel.setBackground(new java.awt.Color(23, 23, 30));

        Header.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Header.setForeground(new java.awt.Color(255, 255, 255));
        Header.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Header.setText("Add New Module");
        Header.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        Info.setBackground(new java.awt.Color(23, 23, 23));
        Info.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 20, 10, 20));

        moduleCode.setForeground(new java.awt.Color(255, 255, 255));
        moduleCode.setText("Module Code:");

        moduleCodeField.setBackground(new java.awt.Color(40, 40, 40));
        moduleCodeField.setPreferredSize(new java.awt.Dimension(250, 22));

        moduleName.setForeground(new java.awt.Color(255, 255, 255));
        moduleName.setText("Module Name:");

        moduleNameField.setBackground(new java.awt.Color(40, 40, 40));
        moduleNameField.setPreferredSize(new java.awt.Dimension(250, 22));

        Credits.setForeground(new java.awt.Color(255, 255, 255));
        Credits.setText("Credits:");

        creditsField.setBackground(new java.awt.Color(40, 40, 40));
        creditsField.setPreferredSize(new java.awt.Dimension(250, 22));

        teacherEmail.setForeground(new java.awt.Color(255, 255, 255));
        teacherEmail.setText("Teacher Email:");

        teacherEmailField.setBackground(new java.awt.Color(40, 40, 40));
        teacherEmailField.setPreferredSize(new java.awt.Dimension(250, 22));

        maxCapacity.setForeground(new java.awt.Color(255, 255, 255));
        maxCapacity.setText("Max Capacity:");

        maxCapacityField.setBackground(new java.awt.Color(40, 40, 40));
        maxCapacityField.setPreferredSize(new java.awt.Dimension(250, 22));

        timeSlots.setForeground(new java.awt.Color(255, 255, 255));
        timeSlots.setText("Time Slots:");

        timeSlotPanel.setBackground(new java.awt.Color(23, 23, 30));

        checkBox9to11.setForeground(new java.awt.Color(255, 255, 255));
        checkBox9to11.setText("9-11");

        checkBox11to1.setForeground(new java.awt.Color(255, 255, 255));
        checkBox11to1.setText("11-1");

        checkBox1to3.setForeground(new java.awt.Color(255, 255, 255));
        checkBox1to3.setText("1-3");

        javax.swing.GroupLayout timeSlotPanelLayout = new javax.swing.GroupLayout(timeSlotPanel);
        timeSlotPanel.setLayout(timeSlotPanelLayout);
        timeSlotPanelLayout.setHorizontalGroup(
            timeSlotPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(timeSlotPanelLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(checkBox9to11)
                .addGap(5, 5, 5)
                .addComponent(checkBox11to1)
                .addGap(5, 5, 5)
                .addComponent(checkBox1to3))
        );
        timeSlotPanelLayout.setVerticalGroup(
            timeSlotPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(timeSlotPanelLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addGroup(timeSlotPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(checkBox9to11)
                    .addComponent(checkBox11to1)
                    .addComponent(checkBox1to3)))
        );

        javax.swing.GroupLayout InfoLayout = new javax.swing.GroupLayout(Info);
        Info.setLayout(InfoLayout);
        InfoLayout.setHorizontalGroup(
            InfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(InfoLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addGroup(InfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(InfoLayout.createSequentialGroup()
                        .addComponent(moduleCode)
                        .addGap(14, 14, 14)
                        .addComponent(moduleCodeField, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(InfoLayout.createSequentialGroup()
                        .addComponent(moduleName)
                        .addGap(10, 10, 10)
                        .addComponent(moduleNameField, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(InfoLayout.createSequentialGroup()
                        .addComponent(Credits)
                        .addGap(49, 49, 49)
                        .addComponent(creditsField, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(InfoLayout.createSequentialGroup()
                        .addComponent(teacherEmail)
                        .addGap(12, 12, 12)
                        .addComponent(teacherEmailField, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(InfoLayout.createSequentialGroup()
                        .addComponent(maxCapacity)
                        .addGap(15, 15, 15)
                        .addComponent(maxCapacityField, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(InfoLayout.createSequentialGroup()
                        .addComponent(timeSlots)
                        .addGap(31, 31, 31)
                        .addComponent(timeSlotPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );
        InfoLayout.setVerticalGroup(
            InfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(InfoLayout.createSequentialGroup()
                .addGap(55, 55, 55)
                .addGroup(InfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(InfoLayout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(moduleCode))
                    .addComponent(moduleCodeField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(InfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(InfoLayout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(moduleName))
                    .addComponent(moduleNameField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(InfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(InfoLayout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(Credits))
                    .addComponent(creditsField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(InfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(InfoLayout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(teacherEmail))
                    .addComponent(teacherEmailField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(InfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(InfoLayout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(maxCapacity))
                    .addComponent(maxCapacityField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(InfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(InfoLayout.createSequentialGroup()
                        .addGap(4, 4, 4)
                        .addComponent(timeSlots))
                    .addComponent(timeSlotPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        cancelButton.setBackground(new java.awt.Color(86, 86, 86));
        cancelButton.setText("Cancel");

        saveModuleButton.setBackground(new java.awt.Color(86, 86, 86));
        saveModuleButton.setText("Save Module");

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Header, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(Info, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGap(118, 118, 118)
                .addComponent(saveModuleButton)
                .addGap(5, 5, 5)
                .addComponent(cancelButton))
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addComponent(Header)
                .addGap(0, 0, 0)
                .addComponent(Info, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(53, 53, 53)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(saveModuleButton)
                    .addComponent(cancelButton))
                .addContainerGap(46, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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
    private javax.swing.JPanel Info;
    private javax.swing.JButton cancelButton;
    private javax.swing.JCheckBox checkBox11to1;
    private javax.swing.JCheckBox checkBox1to3;
    private javax.swing.JCheckBox checkBox9to11;
    private javax.swing.JTextField creditsField;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JLabel maxCapacity;
    private javax.swing.JTextField maxCapacityField;
    private javax.swing.JLabel moduleCode;
    private javax.swing.JTextField moduleCodeField;
    private javax.swing.JLabel moduleName;
    private javax.swing.JTextField moduleNameField;
    private javax.swing.JButton saveModuleButton;
    private javax.swing.JLabel teacherEmail;
    private javax.swing.JTextField teacherEmailField;
    private javax.swing.JPanel timeSlotPanel;
    private javax.swing.JLabel timeSlots;
    // End of variables declaration//GEN-END:variables
}