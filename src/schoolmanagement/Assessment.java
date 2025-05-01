/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package schoolmanagement;
import java.io.*;
import java.util.ArrayList;

public class Assessment implements Serializable {
    private String assessmentName;
    private String assessmentType;
    private int gradeMax;
    private final static String filename = "Assessment.txt"; 
    public static ArrayList<Assessment> assessmentList = new ArrayList<>();

    public Assessment() {
        this.assessmentName = "";
        this.assessmentType = "";
        this.gradeMax = 0;
    }

    public Assessment(String assessmentName, String assessmentType, int maxGrade) {
        try {
            if (maxGrade < 0) {
                throw new Exception("Grade max cannot be negative.");
            }
            this.assessmentName = assessmentName;
            this.assessmentType = assessmentType;
            this.gradeMax = maxGrade;
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void setGradeMax(int max) {
        try {
            if (max < 0) {
                throw new Exception("Grade max cannot be negative.");
            }
            gradeMax = max;
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void setAssessmentName(String name) {
        try {
            if (name == null) {
                throw new Exception("Assessment name cannot be empty.");
            }
            assessmentName = name;
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public void setAssessmentType(String type) {
        try {
            if (type == null) {
                throw new Exception("Assessment type cannot be empty.");
            }
            assessmentType = type;
        } catch (Exception e) {
            System.out.println(e);
        }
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

   
    public static void saveAssessmentsToFile() {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename));
            oos.writeObject(assessmentList);
            oos.close();
            System.out.println("Assessments saved to " + filename);
        } catch (Exception e) {
            System.out.println("Error saving assessments: " + e);
        }
    }

    
    public static void readAssessmentsFromFile() {
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename));
            assessmentList = (ArrayList<Assessment>) ois.readObject();
            ois.close();
            System.out.println("Assessments read from " + filename);
        } catch (Exception e) {
            System.out.println("Error reading assessments: " + e);
        }
    }
}
