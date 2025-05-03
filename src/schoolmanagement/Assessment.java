/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package schoolmanagement;
import java.io.*;
import java.util.ArrayList;
import java.util.Locale;

public class Assessment implements Serializable {
    private static final long serialVersionUID = 1L;

    private String assessmentName;
    private String assessmentType;
    private int gradeMax;
    private final static String filename = "assessment.txt";
    public static ArrayList<Assessment> assessmentList = new ArrayList<>();

    public Assessment() {
        this.assessmentName = "";
        this.assessmentType = "";
        this.gradeMax = 0;
    }

    public Assessment(String assessmentName, String assessmentType, int maxGrade) {
        if (assessmentName == null || assessmentName.isBlank()) {
            throw new IllegalArgumentException("Assessment name cannot be empty.");
        }
        this.assessmentName = assessmentName.trim();
        setAssessmentType(assessmentType);
        setGradeMax(maxGrade);
    }

    public void setGradeMax(int max) {
        if (max < 0 || max > 100) {
            throw new IllegalArgumentException("Grade max must be between 0 and 100.");
        }
        gradeMax = max;
    }

    public void setAssessmentType(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Assessment type cannot be empty.");
        }
        assessmentType = type;
    }

    public int getGradeMax() {
        return gradeMax;
    }

    public String getAssessmentName() {
        return this.assessmentName;
    }

    public String getAssessmentType() {
        return assessmentType;
    }

    // Names are unique within a module, ignoring case. Marks are keyed by assessment, and the
    // copies loaded from different files must still match, so the name is the identity.
    // There is deliberately no name setter.
    private String key() {
        return assessmentName.toLowerCase(Locale.ROOT);
    }

    @Override
    public boolean equals(Object obj) {
        return this == obj || obj instanceof Assessment && key().equals(((Assessment) obj).key());
    }

    @Override
    public int hashCode() {
        return key().hashCode();
    }

    public static void saveAssessmentsToFile() {
        DataStore.save(filename, assessmentList);
    }


    public static void readAssessmentsFromFile() {
        assessmentList = DataStore.loadList(filename);
    }
}
