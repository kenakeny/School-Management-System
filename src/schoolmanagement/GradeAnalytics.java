package schoolmanagement;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/** Module-level grade statistics and the CSV grade report. */
public final class GradeAnalytics {
    /**
     * Scores are out of 100 and cover only students with every assessment marked. All of them,
     * and the pass rate (a percentage), are NaN when nobody is graded yet.
     */
    public record ModuleStats(int enrolled, int graded, double mean, double median,
                              double min, double max, double passRate) {
        public String summary() {
            return "Enrolled: " + enrolled + "\nGraded: " + graded
                    + "\nMean: " + Transcript.number(mean)
                    + "\nMedian: " + Transcript.number(median)
                    + "\nMin: " + Transcript.number(min)
                    + "\nMax: " + Transcript.number(max)
                    + "\nPass rate (%): " + Transcript.number(passRate);
        }
    }

    private GradeAnalytics() {}

    public static ModuleStats statsFor(Module module) {
        List<Enrollment> enrollments = enrollmentsIn(module);
        double[] scores = enrollments.stream().mapToDouble(Enrollment::getPercentage)
                .filter(score -> !Double.isNaN(score)).sorted().toArray();
        int n = scores.length;
        if (n == 0) {
            return new ModuleStats(enrollments.size(), 0,
                    Double.NaN, Double.NaN, Double.NaN, Double.NaN, Double.NaN);
        }
        double median = (scores[(n - 1) / 2] + scores[n / 2]) / 2;
        long passed = Arrays.stream(scores).filter(score -> score >= Transcript.PASS_MARK).count();
        return new ModuleStats(enrollments.size(), n, Arrays.stream(scores).average().getAsDouble(),
                median, scores[0], scores[n - 1], 100.0 * passed / n);
    }

    /** One row per enrolled student with a column per assessment; unmarked cells are empty. */
    public static String toCsv(Module module) {
        List<Assessment> assessments = module.getAllAssessments();
        List<Object> header = new ArrayList<>(Arrays.asList("Student", "Email", "Time slot"));
        for (Assessment a : assessments) {
            header.add(a.getAssessmentName() + " (max " + a.getGradeMax() + ")");
        }
        header.add("Score");
        header.add("Grade");

        StringBuilder out = new StringBuilder(DataStore.csvRow(header.toArray())).append('\n');
        for (Enrollment e : enrollmentsIn(module)) {
            Student student = e.getStudent();
            List<Object> row = new ArrayList<>(Arrays.asList(student.getName(), student.getEmail(), e.getTimeSlot()));
            for (Assessment a : assessments) {
                Double mark = e.getMarks().get(a);
                row.add(mark == null ? "" : mark);
            }
            double score = e.getPercentage();
            row.add(Transcript.number(score));
            row.add(Double.isNaN(score) ? "N/A" : Transcript.letterGrade(score));
            out.append(DataStore.csvRow(row.toArray())).append('\n');
        }
        return out.toString();
    }

    public static void exportCsv(Module module, Path file) throws IOException {
        Files.writeString(file, toCsv(module), StandardCharsets.UTF_8);
    }

    /** Sorted by student email so reports are stable. */
    private static List<Enrollment> enrollmentsIn(Module module) {
        return Enrollment.getAllEnrollments().stream()
                .filter(e -> e.getModule().getModuleCode().equals(module.getModuleCode()))
                .sorted(Comparator.comparing(e -> e.getStudent().getEmail()))
                .toList();
    }
}
