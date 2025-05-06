package GUI;

import Exceptions.ModuleNotFoundException;
import schoolmanagement.*;
import schoolmanagement.Module;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RemoveModuleJFrame extends javax.swing.JFrame {
    private Admin loggedInAdmin;
    private Module moduleToRemove;
    
    public RemoveModuleJFrame(Admin admin) {
        this.loggedInAdmin = admin;
        initComponents();
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        UITheme.styleFrame(this, "School Management — Remove Module");
        UITheme.styleDangerButton(removeModuleButton);
        UITheme.styleSecondaryButton(findButton);
        UITheme.styleSecondaryButton(cancelButton);
        setupActionListeners();
    }
    
    private void setupActionListeners() {
        findButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                findModule();
            }
        });
        
        removeModuleButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removeModule();
            }
        });

        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }
    
    private void findModule() {
    String moduleCode = codeField.getText().trim();

    if (moduleCode.isEmpty()) {
        JOptionPane.showMessageDialog(this,
            "Please enter a module code",
            "Error", JOptionPane.ERROR_MESSAGE);
        return;
    }

    Module.loadModulesFromFile();

    moduleToRemove = Module.findByCode(moduleCode);

    if (moduleToRemove == null) {
        moduleDetailsArea.setText("Module not found.");
        removeModuleButton.setEnabled(false);
    } else {
        StringBuilder details = new StringBuilder();
        details.append("Code: ").append(moduleToRemove.getModuleCode()).append("\n");
        details.append("Name: ").append(moduleToRemove.getModuleName()).append("\n");
        details.append("Credits: ").append(moduleToRemove.getModuleCredits()).append("\n");
        details.append("Teacher: ").append(moduleToRemove.getModuleTeacher().getName()).append("\n");
        details.append("Capacity: ").append(moduleToRemove.getMaxCapacity()).append("\n");

        details.append("Time Slots: ");
        String[] timeSlots = moduleToRemove.getTimeSlots();
        if (timeSlots.length > 0) {
            for (int i = 0; i < timeSlots.length; i++) {
                details.append(timeSlots[i]);
                if (i < timeSlots.length - 1) {
                    details.append(", ");
                }
            }
        } else {
            details.append("None");
        }

        moduleDetailsArea.setText(details.toString());
        removeModuleButton.setEnabled(true);
    }
}
    
    private void removeModule() {
    if (moduleToRemove == null) return;

    int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to remove this module?\n"
                    + Enrollment.numberofStudents(moduleToRemove) + " enrollment(s) and their marks will be deleted.\n"
                    + "This action cannot be undone.",
            "Confirm Removal",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE);

    if (confirm == JOptionPane.YES_OPTION) {
        try {
            Admin.removeModule(moduleToRemove);

            JOptionPane.showMessageDialog(this,
                    "Module removed successfully!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);

            codeField.setText("");
            moduleDetailsArea.setText("");
            moduleToRemove = null;
            removeModuleButton.setEnabled(false);
        } catch (ModuleNotFoundException ex) {
            JOptionPane.showMessageDialog(this,
                    "Error removing module: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        headerLabel = new javax.swing.JLabel();
        Info = new javax.swing.JPanel();
        moduleCode = new javax.swing.JLabel();
        codeField = new javax.swing.JTextField();
        findButton = new javax.swing.JButton();
        moduleDetailsLabel = new javax.swing.JLabel();
        moduleDetailsArea = new javax.swing.JTextArea();
        cancelButton = new javax.swing.JButton();
        removeModuleButton = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Remove Module");
        setAlwaysOnTop(true);
        setResizable(false);

        mainPanel.setBackground(new java.awt.Color(23, 23, 30));

        headerLabel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        headerLabel.setForeground(new java.awt.Color(255, 255, 255));
        headerLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        headerLabel.setText("Remove Module");
        headerLabel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        Info.setBackground(new java.awt.Color(23, 23, 30));
        Info.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 20, 10, 20));

        moduleCode.setForeground(new java.awt.Color(255, 255, 255));
        moduleCode.setText("Module Code:");

        codeField.setBackground(new java.awt.Color(40, 40, 40));
        codeField.setPreferredSize(new java.awt.Dimension(250, 22));

        findButton.setBackground(new java.awt.Color(40, 40, 40));
        findButton.setForeground(new java.awt.Color(255, 255, 255));
        findButton.setText("Find Module");

        moduleDetailsLabel.setForeground(new java.awt.Color(255, 255, 255));
        moduleDetailsLabel.setText("Module Details:");

        moduleDetailsArea.setEditable(false);
        moduleDetailsArea.setBackground(new java.awt.Color(40, 40, 40));
        moduleDetailsArea.setColumns(20);
        moduleDetailsArea.setLineWrap(true);
        moduleDetailsArea.setRows(5);
        moduleDetailsArea.setWrapStyleWord(true);
        moduleDetailsArea.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        javax.swing.GroupLayout InfoLayout = new javax.swing.GroupLayout(Info);
        Info.setLayout(InfoLayout);
        InfoLayout.setHorizontalGroup(
            InfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(InfoLayout.createSequentialGroup()
                .addGap(5, 5, 5)
                .addGroup(InfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(InfoLayout.createSequentialGroup()
                        .addComponent(moduleDetailsLabel)
                        .addGap(10, 10, 10)
                        .addComponent(moduleDetailsArea, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(InfoLayout.createSequentialGroup()
                        .addComponent(moduleCode, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addGroup(InfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(findButton)
                            .addComponent(codeField, javax.swing.GroupLayout.PREFERRED_SIZE, 261, javax.swing.GroupLayout.PREFERRED_SIZE)))))
        );
        InfoLayout.setVerticalGroup(
            InfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(InfoLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(InfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(moduleCode)
                    .addComponent(codeField, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addComponent(findButton)
                .addGap(19, 19, 19)
                .addGroup(InfoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(moduleDetailsLabel)
                    .addComponent(moduleDetailsArea, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(30, Short.MAX_VALUE))
        );

        cancelButton.setBackground(new java.awt.Color(40, 40, 40));
        cancelButton.setForeground(new java.awt.Color(255, 255, 255));
        cancelButton.setText("Cancel");

        removeModuleButton.setBackground(new java.awt.Color(40, 40, 40));
        removeModuleButton.setText("Remove Module");
        removeModuleButton.setEnabled(false);

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(headerLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(Info, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGap(118, 118, 118)
                .addComponent(removeModuleButton)
                .addGap(5, 5, 5)
                .addComponent(cancelButton))
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addComponent(headerLabel)
                .addGap(0, 0, 0)
                .addComponent(Info, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(removeModuleButton)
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
    private javax.swing.JPanel Info;
    private javax.swing.JButton cancelButton;
    private javax.swing.JTextField codeField;
    private javax.swing.JButton findButton;
    private javax.swing.JLabel headerLabel;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JLabel moduleCode;
    private javax.swing.JTextArea moduleDetailsArea;
    private javax.swing.JLabel moduleDetailsLabel;
    private javax.swing.JButton removeModuleButton;
    // End of variables declaration//GEN-END:variables
}