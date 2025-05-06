package schoolmanagement;
import GUI.*;
/**
 *
 * @author night raider
 */
public class Main {
    public static void main(String[] args) {
        try {
            Admin.loadAdminsFromFile();
            Teacher.loadTeachersFromFile();
            Student.loadStudentsFromFile();
            Module.loadModulesFromFile();
            Assessment.readAssessmentsFromFile();
            Enrollment.loadEnrollmentsFromFile();

            System.out.println("All data successfully loaded.");

        } catch (Exception e) {
            System.out.println("Error loading data: " + e.getMessage());
            e.printStackTrace();
        }

        // Start the login/signing frame
        javax.swing.SwingUtilities.invokeLater(() -> {
            UITheme.install();
            SigninGui form = new SigninGui();
            form.setSize(1000, 600);
            form.setLocationRelativeTo(null);
            form.setVisible(true);
        });
    }
}
