/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI;

import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import schoolmanagement.*;
import schoolmanagement.Module;

/**
 *
 * @author user
 */
public class AdminJFrame extends javax.swing.JFrame {
    private Admin a;
    
    public AdminJFrame() {
        initComponents();
        applyDashboardTheme();
    }
    public AdminJFrame(Admin A) {
        this.a = A;
        initComponents();
        adminName.setText("" + a.getName());
        userType.setText("Admin");
        addToolsMenu();
        applyDashboardTheme();
    }

    private void applyDashboardTheme() {
        UITheme.styleDashboardTile(manageAccount, manageAccountBtn, UITheme.INDIGO, UITheme.INDIGO_HOVER);
        UITheme.styleDashboardTile(addModule, addModuleBtn, UITheme.INDIGO, UITheme.INDIGO_HOVER);
        UITheme.styleDashboardTile(updateModule, updateModuleBtn, UITheme.INDIGO, UITheme.INDIGO_HOVER);
        UITheme.styleDashboardTile(removeModule, removeModuleBtn, UITheme.DANGER, UITheme.DANGER_HOVER);
        UITheme.styleDashboardTile(moduleReport, moduleReportBtn, UITheme.INDIGO, UITheme.INDIGO_HOVER);
        UITheme.styleFrame(this, "School Management — Admin Dashboard");
    }

    // Added in code so the NetBeans-generated form stays untouched.
    private void addToolsMenu() {
        JMenuItem search = new JMenuItem("Search modules and students...");
        search.addActionListener(e -> new SearchDialog(this).setVisible(true));
        JMenuItem department = new JMenuItem("Set module department...");
        department.addActionListener(e -> setModuleDepartment());
        JMenu tools = new JMenu("Tools");
        tools.add(search);
        tools.add(department);
        JMenuBar bar = new JMenuBar();
        bar.add(tools);
        setJMenuBar(bar);
        setFocusableWindowState(true);  // so the menu is reachable from the keyboard
        pack();
    }

    private void setModuleDepartment() {
        String code = JOptionPane.showInputDialog(this, "Module code:");
        if (code == null) {
            return;
        }
        Module module = Module.findByCode(code);
        if (module == null) {
            JOptionPane.showMessageDialog(this, "Module not found.");
            return;
        }
        String department = JOptionPane.showInputDialog(this,
                "Department for " + module.getModuleCode() + ":", module.getDepartment());
        if (department != null) {
            module.setDepartment(department);
            Module.saveModulesToFile();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        welcome = new javax.swing.JLabel();
        adminName = new javax.swing.JTextField();
        adminIcon = new javax.swing.JLabel();
        userType = new javax.swing.JTextField();
        manageAccount = new javax.swing.JPanel();
        settingsIcon = new javax.swing.JLabel();
        manageAccountBtn = new javax.swing.JButton();
        addModule = new javax.swing.JPanel();
        addModuleIcon = new javax.swing.JLabel();
        addModuleBtn = new javax.swing.JButton();
        updateModule = new javax.swing.JPanel();
        updateModuleIcon = new javax.swing.JLabel();
        updateModuleBtn = new javax.swing.JButton();
        removeModule = new javax.swing.JPanel();
        removeModuleIcon = new javax.swing.JLabel();
        removeModuleBtn = new javax.swing.JButton();
        moduleReport = new javax.swing.JPanel();
        moduleReportIcon = new javax.swing.JLabel();
        moduleReportBtn = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setAlwaysOnTop(true);
        setAutoRequestFocus(false);
        setBackground(new java.awt.Color(102, 102, 102));
        setFocusableWindowState(false);
        setForeground(new java.awt.Color(0, 102, 51));
        setResizable(false);

        mainPanel.setBackground(new java.awt.Color(23, 23, 30));
        mainPanel.setMaximumSize(new java.awt.Dimension(1024, 720));
        mainPanel.setPreferredSize(new java.awt.Dimension(1024, 720));

        welcome.setBackground(new java.awt.Color(23, 23, 30));
        welcome.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        welcome.setForeground(new java.awt.Color(255, 255, 255));
        welcome.setText("Welcome");
        welcome.setOpaque(true);

        adminName.setEditable(false);
        adminName.setBackground(new java.awt.Color(23, 23, 30));
        adminName.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        adminName.setForeground(new java.awt.Color(255, 255, 255));
        adminName.setText("Name");
        adminName.setBorder(null);
        adminName.setFocusable(false);
        adminName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                adminNameActionPerformed(evt);
            }
        });

        adminIcon.setBackground(new java.awt.Color(255, 255, 255));
        adminIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/AdminIcon.png"))); // NOI18N
        adminIcon.setOpaque(true);

        userType.setEditable(false);
        userType.setBackground(new java.awt.Color(23, 23, 30));
        userType.setFont(new java.awt.Font("Times New Roman", 0, 24)); // NOI18N
        userType.setForeground(new java.awt.Color(255, 255, 255));
        userType.setText("userType");
        userType.setBorder(null);
        userType.setCaretColor(new java.awt.Color(255, 255, 255));
        userType.setOpaque(true);
        userType.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                userTypeActionPerformed(evt);
            }
        });

        manageAccount.setBackground(new java.awt.Color(27, 121, 246));
        manageAccount.setMinimumSize(new java.awt.Dimension(121, 127));
        manageAccount.setPreferredSize(new java.awt.Dimension(121, 27));

        settingsIcon.setForeground(new java.awt.Color(23, 23, 30));
        settingsIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        settingsIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/SettingsIcon.png"))); // NOI18N
        settingsIcon.setToolTipText("");

        manageAccountBtn.setBackground(new java.awt.Color(27, 121, 246));
        manageAccountBtn.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        manageAccountBtn.setForeground(new java.awt.Color(255, 255, 255));
        manageAccountBtn.setText("Manage Account");
        manageAccountBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                manageAccountBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout manageAccountLayout = new javax.swing.GroupLayout(manageAccount);
        manageAccount.setLayout(manageAccountLayout);
        manageAccountLayout.setHorizontalGroup(
            manageAccountLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(manageAccountLayout.createSequentialGroup()
                .addGap(51, 51, 51)
                .addComponent(settingsIcon)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(manageAccountLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(manageAccountBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 157, Short.MAX_VALUE))
        );
        manageAccountLayout.setVerticalGroup(
            manageAccountLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(manageAccountLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(settingsIcon)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(manageAccountBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 131, Short.MAX_VALUE))
        );

        addModule.setBackground(new java.awt.Color(27, 121, 246));
        addModule.setMinimumSize(new java.awt.Dimension(121, 127));
        addModule.setPreferredSize(new java.awt.Dimension(121, 27));

        addModuleIcon.setForeground(new java.awt.Color(23, 23, 30));
        addModuleIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        addModuleIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/AddModuleIcon.png"))); // NOI18N
        addModuleIcon.setToolTipText("");

        addModuleBtn.setBackground(new java.awt.Color(27, 121, 246));
        addModuleBtn.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        addModuleBtn.setForeground(new java.awt.Color(255, 255, 255));
        addModuleBtn.setText("Add Module");
        addModuleBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addModuleBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout addModuleLayout = new javax.swing.GroupLayout(addModule);
        addModule.setLayout(addModuleLayout);
        addModuleLayout.setHorizontalGroup(
            addModuleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(addModuleLayout.createSequentialGroup()
                .addGap(51, 51, 51)
                .addComponent(addModuleIcon)
                .addGap(24, 52, Short.MAX_VALUE))
            .addGroup(addModuleLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(addModuleBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 157, Short.MAX_VALUE))
        );
        addModuleLayout.setVerticalGroup(
            addModuleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(addModuleLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(addModuleIcon)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(addModuleBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 131, Short.MAX_VALUE))
        );

        updateModule.setBackground(new java.awt.Color(27, 121, 246));
        updateModule.setMinimumSize(new java.awt.Dimension(121, 127));
        updateModule.setPreferredSize(new java.awt.Dimension(121, 27));

        updateModuleIcon.setForeground(new java.awt.Color(23, 23, 30));
        updateModuleIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        updateModuleIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/UpdateModuleIcon.png"))); // NOI18N
        updateModuleIcon.setToolTipText("");

        updateModuleBtn.setBackground(new java.awt.Color(27, 121, 246));
        updateModuleBtn.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        updateModuleBtn.setForeground(new java.awt.Color(255, 255, 255));
        updateModuleBtn.setText("Update Module");
        updateModuleBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                updateModuleBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout updateModuleLayout = new javax.swing.GroupLayout(updateModule);
        updateModule.setLayout(updateModuleLayout);
        updateModuleLayout.setHorizontalGroup(
            updateModuleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(updateModuleLayout.createSequentialGroup()
                .addGap(51, 51, 51)
                .addComponent(updateModuleIcon)
                .addGap(16, 52, Short.MAX_VALUE))
            .addGroup(updateModuleLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(updateModuleBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 151, Short.MAX_VALUE)
                .addContainerGap())
        );
        updateModuleLayout.setVerticalGroup(
            updateModuleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(updateModuleLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(updateModuleIcon)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(updateModuleBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 131, Short.MAX_VALUE))
        );

        removeModule.setBackground(new java.awt.Color(27, 121, 246));
        removeModule.setMinimumSize(new java.awt.Dimension(121, 127));
        removeModule.setPreferredSize(new java.awt.Dimension(121, 27));

        removeModuleIcon.setForeground(new java.awt.Color(23, 23, 30));
        removeModuleIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        removeModuleIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/RemoveModuleIcon.png"))); // NOI18N
        removeModuleIcon.setToolTipText("");

        removeModuleBtn.setBackground(new java.awt.Color(27, 121, 246));
        removeModuleBtn.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        removeModuleBtn.setForeground(new java.awt.Color(255, 255, 255));
        removeModuleBtn.setText("Remove Module");
        removeModuleBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                removeModuleBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout removeModuleLayout = new javax.swing.GroupLayout(removeModule);
        removeModule.setLayout(removeModuleLayout);
        removeModuleLayout.setHorizontalGroup(
            removeModuleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(removeModuleLayout.createSequentialGroup()
                .addGap(51, 51, 51)
                .addComponent(removeModuleIcon)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, removeModuleLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(removeModuleBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        removeModuleLayout.setVerticalGroup(
            removeModuleLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(removeModuleLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(removeModuleIcon)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(removeModuleBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 131, Short.MAX_VALUE))
        );

        moduleReport.setBackground(new java.awt.Color(27, 121, 246));
        moduleReport.setMinimumSize(new java.awt.Dimension(121, 127));
        moduleReport.setPreferredSize(new java.awt.Dimension(121, 27));

        moduleReportIcon.setForeground(new java.awt.Color(23, 23, 30));
        moduleReportIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        moduleReportIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/ReportIcon.png"))); // NOI18N
        moduleReportIcon.setToolTipText("");

        moduleReportBtn.setBackground(new java.awt.Color(27, 121, 246));
        moduleReportBtn.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        moduleReportBtn.setForeground(new java.awt.Color(255, 255, 255));
        moduleReportBtn.setText("Module Report");
        moduleReportBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                moduleReportBtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout moduleReportLayout = new javax.swing.GroupLayout(moduleReport);
        moduleReport.setLayout(moduleReportLayout);
        moduleReportLayout.setHorizontalGroup(
            moduleReportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(moduleReportLayout.createSequentialGroup()
                .addGap(51, 51, 51)
                .addComponent(moduleReportIcon)
                .addGap(13, 52, Short.MAX_VALUE))
            .addGroup(moduleReportLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(moduleReportBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 151, Short.MAX_VALUE)
                .addContainerGap())
        );
        moduleReportLayout.setVerticalGroup(
            moduleReportLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(moduleReportLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(moduleReportIcon)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(moduleReportBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(manageAccount, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35)
                        .addComponent(addModule, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35)
                        .addComponent(updateModule, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addComponent(adminIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 266, Short.MAX_VALUE)
                        .addComponent(welcome)
                        .addGap(18, 18, 18)
                        .addComponent(adminName, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(removeModule, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35)
                        .addComponent(moduleReport, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(21, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(userType, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(93, 93, 93))))
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(mainPanelLayout.createSequentialGroup()
                                .addGap(46, 46, 46)
                                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(adminName, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(welcome, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(adminIcon, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGap(70, 70, 70)
                        .addComponent(userType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(135, 135, 135)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(updateModule, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(addModule, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(manageAccount, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(removeModule, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(moduleReport, javax.swing.GroupLayout.PREFERRED_SIZE, 203, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(222, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 714, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void addModuleBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addModuleBtnActionPerformed
        AddModuleJFrame addModuleFrame = new AddModuleJFrame(a);
        addModuleFrame.setVisible(true);
    }//GEN-LAST:event_addModuleBtnActionPerformed

    private void removeModuleBtnActionPerformed(java.awt.event.ActionEvent evt) {
        RemoveModuleJFrame removeModuleFrame = new RemoveModuleJFrame(a);
        removeModuleFrame.setVisible(true);
    }                                               

    private void manageAccountBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_manageAccountBtnActionPerformed
        Manageacc acc = new Manageacc();
                acc.setSize(980, 820);
                acc.setLocationRelativeTo(null);
                acc.setVisible(true);
    }//GEN-LAST:event_manageAccountBtnActionPerformed

    private void updateModuleBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateModuleBtnActionPerformed
        UpdateModuleJFrame updateModuleFrame = new UpdateModuleJFrame(a);
        updateModuleFrame.setVisible(true);
    }//GEN-LAST:event_updateModuleBtnActionPerformed

    private void userTypeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_userTypeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_userTypeActionPerformed

    private void adminNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_adminNameActionPerformed
        
    }//GEN-LAST:event_adminNameActionPerformed

    private void moduleReportBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_moduleReportBtnActionPerformed
        ModuleReportJFrame moduleReportFrame = new ModuleReportJFrame(a);
        moduleReportFrame.setVisible(true);
    }//GEN-LAST:event_moduleReportBtnActionPerformed

    
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new AdminJFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel addModule;
    private javax.swing.JButton addModuleBtn;
    private javax.swing.JLabel addModuleIcon;
    private javax.swing.JLabel adminIcon;
    private javax.swing.JTextField adminName;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel manageAccount;
    private javax.swing.JButton manageAccountBtn;
    private javax.swing.JPanel moduleReport;
    private javax.swing.JButton moduleReportBtn;
    private javax.swing.JLabel moduleReportIcon;
    private javax.swing.JPanel removeModule;
    private javax.swing.JButton removeModuleBtn;
    private javax.swing.JLabel removeModuleIcon;
    private javax.swing.JLabel settingsIcon;
    private javax.swing.JPanel updateModule;
    private javax.swing.JButton updateModuleBtn;
    private javax.swing.JLabel updateModuleIcon;
    private javax.swing.JTextField userType;
    private javax.swing.JLabel welcome;
    // End of variables declaration//GEN-END:variables
}
