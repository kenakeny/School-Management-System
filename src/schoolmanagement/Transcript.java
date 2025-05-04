package schoolmanagement;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * A student's results: score and letter grade per module, GPA on a 4.0 scale and the grade
 * distribution. A module counts only once all of its assessments are marked, so work in
 * progress is not reported as a fail.
 */
public final class Transcript {
    /** Scores below this are an F. */
    public static final double PASS_MARK = 60;

    /** One module; percentage is NaN while it is still in progress. */
    public record Line(String moduleCode, String moduleName, int credits, double percentage) {
        public boolean isGraded() {
            return !Double.isNaN(percentage);
        }

        public String letter() {
            return isGraded() ? letterGrade(percentage) : "N/A";
        }
    }

    private final Student student;
    private final List<Line> lines = new ArrayList<>();

    private Transcript(Student student) {
        this.student = student;
        for (Enrollment e : student.getEnrollments()) {
            Module m = e.getModule();
            lines.add(new Line(m.getModuleCode(), m.getModuleName(), m.getModuleCredits(), e.getPercentage()));
        }
        lines.sort(Comparator.comparing(Line::moduleCode, String.CASE_INSENSITIVE_ORDER));
    }

    public static Transcript of(Student student) {
        return new Transcript(student);
    }

    public static String letterGrade(double percentage) {
        if (percentage >= 90) return "A";
        if (percentage >= 80) return "B";
        if (percentage >= 70) return "C";
        if (percentage >= PASS_MARK) return "D";
        return "F";
    }

    private static int gradePoints(String letter) {
        return switch (letter) {
            case "A" -> 4;
            case "B" -> 3;
            case "C" -> 2;
            case "D" -> 1;
            default -> 0;
        };
    }

    public List<Line> lines() {
        return Collections.unmodifiableList(lines);
    }

    /** Credit-weighted GPA, or NaN if no module is graded. */
    public double weightedGpa() {
        double points = 0;
        int credits = 0;
        for (Line line : lines) {
            if (line.isGraded()) {
                points += gradePoints(line.letter()) * line.credits();
                credits += line.credits();
            }
        }
        return credits == 0 ? Double.NaN : points / credits;
    }

    /** Plain mean of grade points, ignoring credits; NaN if no module is graded. */
    public double averageGpa() {
        return lines.stream().filter(Line::isGraded)
                .mapToDouble(line -> gradePoints(line.letter()))
                .average().orElse(Double.NaN);
    }

    public Map<String, Integer> gradeDistribution() {
        Map<String, Integer> counts = new LinkedHashMap<>();
        for (String letter : new String[] {"A", "B", "C", "D", "F"}) {
            counts.put(letter, 0);
        }
        for (Line line : lines) {
            if (line.isGraded()) {
                counts.merge(line.letter(), 1, Integer::sum);
            }
        }
        return counts;
    }

    /** Two decimals with a '.' in every locale; "N/A" for NaN. */
    static String number(double value) {
        return Double.isNaN(value) ? "N/A" : String.format(Locale.ROOT, "%.2f", value);
    }

    public String toText() {
        String row = "%-10s %-30s %7s %7s %5s\n";
        StringBuilder out = new StringBuilder("TRANSCRIPT\n");
        out.append("Student: ").append(student.getName()).append(" <").append(student.getEmail()).append(">\n");
        out.append("Date: ").append(LocalDate.now()).append("\n\n");
        out.append(String.format(Locale.ROOT, row, "Code", "Module", "Credits", "Score", "Grade"));
        for (Line line : lines) {
            out.append(String.format(Locale.ROOT, row, line.moduleCode(), line.moduleName(),
                    line.credits(), number(line.percentage()), line.letter()));
        }
        out.append("\nWeighted GPA: ").append(number(weightedGpa()));
        out.append("\nAverage GPA: ").append(number(averageGpa()));
        out.append("\nGrade distribution: ").append(gradeDistribution());
        out.append('\n');
        return out.toString();
    }

    public String toCsv() {
        StringBuilder out = new StringBuilder(
                DataStore.csvRow("Student", "Email", "Code", "Module", "Credits", "Score", "Grade")).append('\n');
        for (Line line : lines) {
            out.append(DataStore.csvRow(student.getName(), student.getEmail(), line.moduleCode(),
                    line.moduleName(), line.credits(), number(line.percentage()), line.letter())).append('\n');
        }
        return out.toString();
    }

    /** Writes CSV if the file name ends in .csv, otherwise the text report. */
    public void export(Path file) throws IOException {
        boolean csv = file.getFileName().toString().toLowerCase(Locale.ROOT).endsWith(".csv");
        Files.writeString(file, csv ? toCsv() : toText(), StandardCharsets.UTF_8);
    }
}
