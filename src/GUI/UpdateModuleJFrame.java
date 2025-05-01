package GUI;

import Exceptions.ModuleNotFoundException;
import schoolmanagement.*;
import schoolmanagement.Module;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class UpdateModuleJFrame extends javax.swing.JFrame {
    private Admin loggedInAdmin;
    private Module moduleToUpdate;
    
    public UpdateModuleJFrame(Admin admin) {
        this.loggedInAdmin = admin;
        initComponents();
        setLocationRelativeTo(null);
        setupActionListeners();
    }
    
    private void setupActionListeners() {
        findButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String moduleCode = moduleCodeField.getText().trim();
                if (moduleCode.isEmpty()) {
                    JOptionPane.showMessageDialog(UpdateModuleJFrame.this, 
                            "Please enter a module code", 
                            "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                try {
                    
                    moduleToUpdate = findModuleByCode(moduleCode);
                    
                    if (moduleToUpdate == null) {
                        throw new ModuleNotFoundException("Module with code " + moduleCode + " not found");
                    }
                    
                    populateModuleFields();
                    
                    JOptionPane.showMessageDialog(UpdateModuleJFrame.this, "Module found! You can now update the details.");
                } catch (ModuleNotFoundException ex) {
                    JOptionPane.showMessageDialog(UpdateModuleJFrame.this, 
                            "Module not found!", 
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        updateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (moduleToUpdate == null) {
                    JOptionPane.showMessageDialog(UpdateModuleJFrame.this, 
                            "Please find a module first", 
                            "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                if (validateInputs()) {
                    try {
                        updateModule();
                        JOptionPane.showMessageDialog(UpdateModuleJFrame.this, "Module updated successfully!");
                        dispose();
                    } catch (ModuleNotFoundException ex) {
                        JOptionPane.showMessageDialog(UpdateModuleJFrame.this, 
                                "Error updating module: " + ex.getMessage(), 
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
    
    
    private void populateModuleFields() {
        moduleNameField.setText(moduleToUpdate.getModuleName());
        creditsField.setText(String.valueOf(moduleToUpdate.getModuleCredits()));
        teacherEmailField.setText(moduleToUpdate.getModuleTeacher().getEmail());
        maxCapacityField.setText(String.valueOf(moduleToUpdate.getMaxCapacity()));
        
        
        String[] timeSlots = moduleToUpdate.getTimeSlots();
        checkBox9to11.setSelected(false);
        checkBox11to1.setSelected(false);
        checkBox1to3.setSelected(false);
        
        for (String slot : timeSlots) {
            if (slot.equals("9-11")) {
                checkBox9to11.setSelected(true);
            } else if (slot.equals("11-1")) {
                checkBox11to1.setSelected(true);
            } else if (slot.equals("1-3")) {
                checkBox1to3.setSelected(true);
            }
        }
        
        
        moduleNameField.setEnabled(true);
        teacherEmailField.setEnabled(true);
        maxCapacityField.setEnabled(true);
        checkBox9to11.setEnabled(true);
        checkBox11to1.setEnabled(true);
        checkBox1to3.setEnabled(true);
        updateButton.setEnabled(true);
        
        creditsField.setEnabled(false);
    }
    
    public static Module findModuleByCode(String moduleCode) {
        for (Module module : Module.getAllModules()) {
            if (module.getModuleCode().equals(moduleCode)) {
                return module;
            }
        }
        return null;
    }
    
    private void updateModule() throws ModuleNotFoundException {
        String moduleCode = moduleToUpdate.getModuleCode();
        String newModuleName = moduleNameField.getText().trim();
        int moduleCredits = moduleToUpdate.getModuleCredits();
        String newTeacherEmail = teacherEmailField.getText().trim();
        int newMaxCapacity = Integer.parseInt(maxCapacityField.getText().trim());
        
        ArrayList<String> selectedTimeSlots = new ArrayList<>();
        if (checkBox9to11.isSelected()) selectedTimeSlots.add("9-11");
        if (checkBox11to1.isSelected()) selectedTimeSlots.add("11-1");
        if (checkBox1to3.isSelected()) selectedTimeSlots.add("1-3");
        
        String[] newTimeSlots = selectedTimeSlots.toArray(new String[0]);
        
        Teacher newTeacher = null;
        for (Teacher t : Teacher.getAllTeachers()) {
            if (t.getEmail().equals(newTeacherEmail)) {
                newTeacher = t;
                break;
            }
        }
        
        if (newTeacher == null) {
            JOptionPane.showMessageDialog(this, "Teacher not found!", "Error", JOptionPane.ERROR_MESSAGE);
            throw new ModuleNotFoundException("Teacher not found");
        }
        
        Module updatedModule = new Module(moduleCode, newModuleName, newTeacher, 
                moduleCredits, newMaxCapacity, newTimeSlots);
        
        loggedInAdmin.updateModule(updatedModule);
    }

    private boolean validateInputs() {
        if (moduleNameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Module name cannot be empty", "Validation Error", JOptionPane.ERROR_MESSAGE);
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
        findButton = new javax.swing.JButton();
        moduleName = new javax.swing.JLabel();
        moduleNameField = new javax.swing.JTextField();
        credits = new javax.swing.JLabel();
        creditsField = new javax.swing.JTextField();
        teacherEmail = new javax.swing.JLabel();
        teacherEmailField = new javax.swing.JTextField();
        maxCapacity = new javax.swing.JLabel();
        maxCapacityField = new javax.swing.JTextField();
        timeSlot = new javax.swing.JLabel();
        timeSlots = new javax.swing.JPanel();
        checkBox9to11 = new javax.swing.JCheckBox();
        checkBox11to1 = new javax.swing.JCheckBox();
        checkBox1to3 = new javax.swing.JCheckBox();
        cancelButton = new javax.swing.JButton();
        updateButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Update Module");
        setAlwaysOnTop(true);
        setResizable(false);

        mainPanel.setBackground(new java.awt.Color(23, 23, 30));

        Header.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        Header.setForeground(new java.awt.Color(255, 255, 255));
        Header.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Header.setText("Update Module");
        Header.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        Info.setBackground(new java.awt.Color(23, 23, 30));
        Info.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 20, 10, 20));

        moduleCode.setForeground(new java.awt.Color(255, 255, 255));
        moduleCode.setText("Module Code:");

        moduleCodeField.setBackground(new java.awt.Color(40, 40, 40));
        moduleCodeField.setPreferredSize(new java.awt.Dimension(180, 22));

        findButton.setBackground(new java.awt.Color(40, 40, 40));
        findButton.setForeground(new java.awt.Color(255, 255, 255));
        findButton.setText("Find");

        moduleName.setForeground(new java.awt.Color(255, 255, 255));
        moduleName.setText("Module Name:");

        moduleNameField.setBackground(new java.awt.Color(40, 40, 40));
        moduleNameField.setEnabled(false);
        moduleNameField.setPreferredSize(new java.awt.Dimension(250, 22));

        credits.setForeground(new java.awt.Color(255, 255, 255));
        credits.setText("Credits:");

        creditsField.setBackground(new java.awt.Color(40, 40, 40));
        creditsField.setEnabled(false);
        creditsField.setPreferredSize(new java.awt.Dimension(250, 22));

        teacherEmail.setForeground(new java.awt.Color(255, 255, 255));
        teacherEmail.setText("Teacher Email:");

        teacherEmailField.setBackground(new java.awt.Color(40, 40, 40));
        teacherEmailField.setEnabled(false);
        teacherEmailField.setPreferredSize(new java.awt.Dimension(250, 22));

        maxCapacity.setForeground(new java.awt.Color(255, 255, 255));
        maxCapacity.setText("Max Capacity:");

        maxCapacityField.setBackground(new java.awt.Color(40, 40, 40));
        maxCapacityField.setEnabled(false);
        maxCapacityField.setPreferredSize(new java.awt.Dimension(250, 22));

        timeSlot.setForeground(new java.awt.Color(255, 255, 255));
        timeSlot.setText("Time Slots:");

        timeSlots.setBackground(new java.awt.Color(23, 23, 30));

        checkBox9to11.setForeground(new java.awt.Color(255, 255, 255));
        checkBox9to11.setText("9-11");
        checkBox9to11.setEnabled(false);

        checkBox11to1.setForeground(new java.awt.Color(255, 255, 255));
        checkBox11to1.setText("11-1");
        checkBox11to1.setEnabled(false);

        checkBox1to3.setForeground(new java.awt.Color(255, 255, 255));
        checkBox1to3.setText("1-3");
        checkBox1to3.setEnabled(false);

        javax.swing.GroupLayout timeSlotsLayout = new javax.swing.GroupLayout(timeSlots);
        timeSlots.setLayout(timeSlotsLayout);
        timeSlotsLayout.setHorizontalGroup(
            timeSlotsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(timeSlotsLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(checkBox9to11)
                .addGap(5, 5, 5)
                .addComponent(checkBox11to1)
                .addGap(5, 5, 5)
                .addComponent(checkBox1to3))
        );
        timeSlotsLayout.setVerticalGroup(
            timeSlotsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(timeSlotsLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addGroup(timeSlotsLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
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
                        .addComponent(moduleCodeField, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(findButton))
                    .addGroup(InfoLayout.createSequentialGroup()
                        .addComponent(moduleName)
                        .addGap(10, 10, 10)
                        .addComponent(moduleNameField, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(InfoLayout.createSequentialGroup()
                        .addComponent(credits)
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
                        .addComponent(timeSlot)
                        .addGap(31, 31, 31)
                        .addComponent(timeSlots, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );
        InfoLayout.setVerticalGroup(
            InfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(InfoLayout.createSequentialGroup()
                .addGap(55, 55, 55)
                .addGroup(InfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(InfoLayout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(moduleCode))
                    .addComponent(moduleCodeField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(findButton))
                .addGap(20, 20, 20)
                .addGroup(InfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(InfoLayout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(moduleName))
                    .addComponent(moduleNameField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(InfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(InfoLayout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(credits))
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
                        .addComponent(timeSlot))
                    .addComponent(timeSlots, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        cancelButton.setBackground(new java.awt.Color(40, 40, 40));
        cancelButton.setForeground(new java.awt.Color(255, 255, 255));
        cancelButton.setText("Cancel");

        updateButton.setText("Update Module");
        updateButton.setEnabled(false);

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Header, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(Info, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGap(118, 118, 118)
                .addComponent(updateButton)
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
                    .addComponent(updateButton)
                    .addComponent(cancelButton))
                .addContainerGap(31, Short.MAX_VALUE))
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
    private javax.swing.JLabel Header;
    private javax.swing.JPanel Info;
    private javax.swing.JButton cancelButton;
    private javax.swing.JCheckBox checkBox11to1;
    private javax.swing.JCheckBox checkBox1to3;
    private javax.swing.JCheckBox checkBox9to11;
    private javax.swing.JLabel credits;
    private javax.swing.JTextField creditsField;
    private javax.swing.JButton findButton;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JLabel maxCapacity;
    private javax.swing.JTextField maxCapacityField;
    private javax.swing.JLabel moduleCode;
    private javax.swing.JTextField moduleCodeField;
    private javax.swing.JLabel moduleName;
    private javax.swing.JTextField moduleNameField;
    private javax.swing.JLabel teacherEmail;
    private javax.swing.JTextField teacherEmailField;
    private javax.swing.JLabel timeSlot;
    private javax.swing.JPanel timeSlots;
    private javax.swing.JButton updateButton;
    // End of variables declaration//GEN-END:variables
}