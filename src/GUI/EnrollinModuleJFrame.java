/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI;

import javax.swing.JOptionPane;
import schoolmanagement.*;


public class EnrollinModuleJFrame extends javax.swing.JFrame {
private Student s;

    public EnrollinModuleJFrame() {
        initComponents();
    }
public EnrollinModuleJFrame(Student S) {
        initComponents();
        this.s = S;
        
        
        // Add only modules that the student isn't already enrolled in
        for (schoolmanagement.Module m : schoolmanagement.Module.getAllModules()) {
            boolean isEnrolled = false;
            
            // Check if student is already enrolled in this module
            for (schoolmanagement.Enrollment e : schoolmanagement.Enrollment.getAllEnrollments()) {
                if (e.getStudent().getEmail().equals(s.getEmail()) && 
                    e.getModule().getModuleName().equals(m.getModuleName())) {
                    isEnrolled = true;
                    break;
                }
            }
            
            // Only add modules that the student is not enrolled in
            if (!isEnrolled) {
                moduleCombo.addItem(m.getModuleName());
            }
        }
        
        if (moduleCombo.getItemCount() == 1) {
            moduleCombo.addItem("No available modules");
            jButton1.setEnabled(false);
        }
    }
    
       @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        moduleCombo = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        MenuBar = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setAlwaysOnTop(true);
        setBackground(new java.awt.Color(23, 23, 30));
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(23, 23, 30));

        moduleCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ModuleName" }));
        moduleCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                moduleComboActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Times New Roman", 0, 20)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Select Module To Enroll In");

        jButton1.setFont(new java.awt.Font("Times New Roman", 0, 12)); // NOI18N
        jButton1.setText("Enroll");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(90, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(76, 76, 76))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(128, 128, 128)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(moduleCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(jButton1)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addComponent(jLabel1)
                .addGap(39, 39, 39)
                .addComponent(moduleCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(53, 53, 53)
                .addComponent(jButton1)
                .addContainerGap(57, Short.MAX_VALUE))
        );

        jMenu1.setText("MainMenu");
        jMenu1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jMenu1MouseClicked(evt);
            }
        });
        jMenu1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenu1ActionPerformed(evt);
            }
        });
        MenuBar.add(jMenu1);

        setJMenuBar(MenuBar);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void moduleComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_moduleComboActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_moduleComboActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
  if (moduleCombo.getItemCount() == 0 || moduleCombo.getSelectedItem().equals("No available modules")) {
            JOptionPane.showMessageDialog(null, "No modules available for enrollment.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String moduleName = moduleCombo.getSelectedItem().toString();
        schoolmanagement.Module foundModule = null;

        // Find the selected module
        for (schoolmanagement.Module m : schoolmanagement.Module.getAllModules()) {
            if (m.getModuleName().equals(moduleName)) {
                foundModule = m;
                break;
            }
        }

        //  show an error
        if (foundModule == null) {
            JOptionPane.showMessageDialog(null, "Module not found.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            // Count how many modules this student is enrolled in
            int enrollmentCount = 0;
            for (schoolmanagement.Enrollment e : schoolmanagement.Enrollment.getAllEnrollments()) {
                if (e.getStudent().getEmail().equals(s.getEmail())) {
                    enrollmentCount++;
                }
            }

            // Check if student is already at max enrollment (6 modules)
            if (enrollmentCount >= 6) {
                throw new IllegalArgumentException("Student cannot enroll in more than 6 modules.");
            } else {
                String selectedTimeSlot = foundModule.getTimeSlots()[0]; 
                
                // Check if a time slot is available
                if (selectedTimeSlot == null || selectedTimeSlot.isEmpty()) {
                    throw new IllegalArgumentException("No time slots available for this module.");
                }
                
                // Create a new enrollment
                Enrollment e = new Enrollment(s, foundModule, selectedTimeSlot);
                Enrollment.saveEnrollmentsToFile();
                JOptionPane.showMessageDialog(null, "Enrollment successful in " + moduleName + " at time " + selectedTimeSlot, 
                                           "Success", JOptionPane.INFORMATION_MESSAGE);
                StudentJFrame red = new StudentJFrame(s);
        red.setVisible(true);

                this.dispose();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
// TODO add your handling code here:
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jMenu1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jMenu1MouseClicked

        StudentJFrame red = new StudentJFrame(s);
        red.setVisible(true);
        this.dispose();
        // TODO add your handling code here:
    }//GEN-LAST:event_jMenu1MouseClicked

    private void jMenu1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenu1ActionPerformed

        // TODO add your handling code here:
    }//GEN-LAST:event_jMenu1ActionPerformed

    
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(EnrollinModuleJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(EnrollinModuleJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(EnrollinModuleJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(EnrollinModuleJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new EnrollinModuleJFrame().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuBar MenuBar;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JComboBox<String> moduleCombo;
    // End of variables declaration//GEN-END:variables
}
