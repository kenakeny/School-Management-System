package GUI;


import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Locale;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import schoolmanagement.Student;
import schoolmanagement.Transcript;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author user
 */
public class ViewGradesJFrame extends javax.swing.JFrame {

  private Student s;
  private JPanel weightedGpaCard;
  private JPanel averageGpaCard;
  private JPanel gradedCountCard;
  private JPanel distributionCard;
  private JButton exportBtn;
  private JButton backBtn;
    /**
     * Creates new form ViewGradesJFrame
     */
    public ViewGradesJFrame() {
        initComponents();
        buildModernLayout();
    }
    public ViewGradesJFrame(Student S) {
        this.s = S;
        initComponents();
        addTranscriptMenu();
        buildModernLayout();
        fillData();
    }

    private void buildModernLayout() {
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        String subtitle = s == null
                ? "Academic results and GPA summary"
                : s.getName() + "  •  " + s.getEmail();

        weightedGpaCard = UITheme.createStatCard("Weighted GPA", "N/A", UITheme.INDIGO);
        averageGpaCard = UITheme.createStatCard("Average GPA", "N/A", UITheme.NAVY);
        gradedCountCard = UITheme.createStatCard("Graded Modules", "0 / 0", UITheme.INDIGO);
        distributionCard = UITheme.createStatCard("Distribution", "—", UITheme.SLATE_MID);
        // Slightly tighter font keeps all five letter counts on one line.
        for (var c : distributionCard.getComponents()) {
            if (c instanceof JLabel lbl && lbl.getFont().getSize() >= 18) {
                lbl.setFont(new Font(UITheme.fontFamily(), Font.BOLD, 14));
            }
        }

        JPanel statsRow = new JPanel(new GridLayout(1, 4, 12, 0));
        statsRow.setOpaque(false);
        statsRow.add(weightedGpaCard);
        statsRow.add(averageGpaCard);
        statsRow.add(gradedCountCard);
        statsRow.add(distributionCard);

        GradesTable.setModel(new DefaultTableModel(
                new Object[0][0],
                new String[] {"Code", "Module Name", "Credits", "Score (%)", "Grade"}) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        GradesTable.setAutoCreateRowSorter(true);
        GradesTable.setFocusable(true);
        GradesTable.setRequestFocusEnabled(true);
        TableColumnModel cols = GradesTable.getColumnModel();
        cols.getColumn(0).setPreferredWidth(95);
        cols.getColumn(1).setPreferredWidth(340);
        cols.getColumn(2).setPreferredWidth(85);
        cols.getColumn(3).setPreferredWidth(105);
        cols.getColumn(4).setPreferredWidth(85);

        JPanel body = new JPanel(new BorderLayout(0, 14));
        body.setBackground(UITheme.BG_CANVAS);
        body.setBorder(BorderFactory.createEmptyBorder(16, 20, 14, 20));
        body.add(statsRow, BorderLayout.NORTH);
        body.add(jScrollPane1, BorderLayout.CENTER);

        backBtn = new JButton("Back to Menu");
        backBtn.addActionListener(e -> {
            if (s != null) {
                new StudentJFrame(s).setVisible(true);
            }
            dispose();
        });
        exportBtn = new JButton("Export Transcript...");
        exportBtn.setEnabled(s != null);
        exportBtn.addActionListener(e -> exportTranscript());

        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        footer.setBackground(UITheme.SURFACE);
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, UITheme.BORDER_LIGHT),
                BorderFactory.createEmptyBorder(2, 12, 2, 12)));
        footer.add(backBtn);
        footer.add(exportBtn);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(UITheme.BG_CANVAS);
        root.add(UITheme.createHeaderPanel("Grades & Transcript", subtitle), BorderLayout.NORTH);
        root.add(body, BorderLayout.CENTER);
        root.add(footer, BorderLayout.SOUTH);

        setContentPane(root);
        setResizable(true);
        setSize(860, 560);
        setMinimumSize(new Dimension(720, 440));
        UITheme.styleFrame(this, "School Management — Grades & Transcript");
        UITheme.styleTable(GradesTable);
        UITheme.styleSecondaryButton(backBtn);
        UITheme.stylePrimaryButton(exportBtn);
    }

    // Added in code so the NetBeans-generated form stays untouched.
    private void addTranscriptMenu() {
        JMenuItem export = new JMenuItem("Export transcript (.txt or .csv)...");
        export.addActionListener(e -> exportTranscript());
        JMenu menu = new JMenu("Transcript");
        menu.add(export);
        MenuBar.add(menu);
    }

    private void exportTranscript() {
        Path file = Exports.chooseFile(this, "transcript.txt");
        if (file == null) {
            return;
        }
        Transcript transcript = Transcript.of(s);
        double gpa = transcript.weightedGpa();
        try {
            transcript.export(file);
            JOptionPane.showMessageDialog(this, "Transcript saved to " + file
                    + "\nWeighted GPA: " + (Double.isNaN(gpa) ? "N/A" : String.format("%.2f", gpa)));
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Could not save the transcript: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        GradesTable = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        MenuBar = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setAlwaysOnTop(true);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(23, 23, 30));

        jScrollPane1.setForeground(new java.awt.Color(40, 40, 40));

        GradesTable.setAutoCreateRowSorter(true);
        GradesTable.setBackground(new java.awt.Color(23, 23, 30));
        GradesTable.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        GradesTable.setForeground(new java.awt.Color(255, 255, 255));
        GradesTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null},
                {null, null}
            },
            new String [] {
                "Module Name", "Mark"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.Float.class
            };
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        GradesTable.setFocusable(false);
        GradesTable.setGridColor(new java.awt.Color(27, 121, 246));
        GradesTable.setRequestFocusEnabled(false);
        GradesTable.setRowHeight(30);
        GradesTable.setRowMargin(10);
        GradesTable.setSelectionBackground(new java.awt.Color(23, 23, 30));
        GradesTable.setSelectionForeground(new java.awt.Color(23, 23, 30));
        GradesTable.setShowGrid(true);
        GradesTable.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(GradesTable);

        jLabel1.setFont(new java.awt.Font("Times New Roman", 0, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(242, 242, 242));
        jLabel1.setText("View Grades");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(130, 130, 130)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 416, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(228, 228, 228)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(254, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addGap(115, 115, 115)
                .addComponent(jLabel1)
                .addGap(57, 57, 57)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(200, Short.MAX_VALUE))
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
            .addGap(0, 800, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 627, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jMenu1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenu1ActionPerformed



        // TODO add your handling code here:
    }//GEN-LAST:event_jMenu1ActionPerformed

    private void jMenu1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jMenu1MouseClicked

        StudentJFrame red = new StudentJFrame(s);
            red.setVisible(true);
            this.dispose();
        // TODO add your handling code here:
    }//GEN-LAST:event_jMenu1MouseClicked

    /**
     * @param args the command line arguments
     */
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
            java.util.logging.Logger.getLogger(ViewGradesJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ViewGradesJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ViewGradesJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ViewGradesJFrame.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ViewGradesJFrame().setVisible(true);
                
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable GradesTable;
    private javax.swing.JMenuBar MenuBar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables

private void fillData() {
    if (s == null) {
        return;
    }
    DefaultTableModel model = (DefaultTableModel) GradesTable.getModel();
    model.setRowCount(0);

    Transcript transcript = Transcript.of(s);
    int graded = 0;
    for (Transcript.Line line : transcript.lines()) {
        if (line.isGraded()) {
            graded++;
        }
        model.addRow(new Object[] {
            line.moduleCode(),
            line.moduleName(),
            line.credits(),
            line.isGraded() ? String.format(Locale.ROOT, "%.2f", line.percentage()) : "N/A",
            line.letter()
        });
    }

    UITheme.setStatValue(weightedGpaCard, formatGpa(transcript.weightedGpa()));
    UITheme.setStatValue(averageGpaCard, formatGpa(transcript.averageGpa()));
    UITheme.setStatValue(gradedCountCard, graded + " / " + transcript.lines().size());
    Map<String, Integer> dist = transcript.gradeDistribution();
    UITheme.setStatValue(distributionCard,
            "A:" + dist.get("A") + "  B:" + dist.get("B") + "  C:" + dist.get("C")
            + "  D:" + dist.get("D") + "  F:" + dist.get("F"));
}

private static String formatGpa(double value) {
    return Double.isNaN(value) ? "N/A" : String.format(Locale.ROOT, "%.2f", value);
}
}
