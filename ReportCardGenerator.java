import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ReportCardGenerator {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();
        int lineNo = 0;
        int skipped = 0;

        try (BufferedReader br = new BufferedReader(new FileReader("marks.txt"))) {
            String line;

            while ((line = br.readLine()) != null) {
                lineNo++;
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",", -1);
                if (parts.length != 4) {
                    System.out.println("Skipped line " + lineNo + ": wrong format.");
                    skipped++;
                    continue;
                }

                try {
                    String name = parts[0].trim();
                    double maths = Double.parseDouble(parts[1].trim());
                    double science = Double.parseDouble(parts[2].trim());
                    double english = Double.parseDouble(parts[3].trim());

                    students.add(new Student(name, maths, science, english));
                } catch (NumberFormatException e) {
                    System.out.println("Skipped line " + lineNo + ": marks must be numbers.");
                    skipped++;
                } catch (IllegalArgumentException e) {
                    System.out.println("Skipped line " + lineNo + ": " + e.getMessage());
                    skipped++;
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read marks.txt (" + e.getMessage() + ").");
            return;
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter("report.txt"))) {
            bw.write("STUDENT REPORT CARD");
            bw.newLine();
            bw.write("-------------------");
            bw.newLine();

            if (students.isEmpty()) {
                bw.write("No valid student records found.");
                bw.newLine();
            } else {
                int passed = 0;
                int failed = 0;
                double totalPercent = 0;
                Student topper = students.get(0);

                for (Student s : students) {
                    bw.write(s.getReport());
                    bw.newLine();

                    double p = s.getPercentage();
                    totalPercent += p;

                    if (p >= 50) {
                        passed++;
                    } else {
                        failed++;
                    }

                    if (p > topper.getPercentage()) {
                        topper = s;
                    }
                }

                bw.newLine();
                bw.write("SUMMARY");
                bw.newLine();
                bw.write("-------");
                bw.newLine();
                bw.write("Total students : " + students.size());
                bw.newLine();
                bw.write("Class average  : " + String.format("%.2f", totalPercent / students.size()) + "%");
                bw.newLine();
                bw.write("Passed         : " + passed);
                bw.newLine();
                bw.write("Failed         : " + failed);
                bw.newLine();
                bw.write("Topper         : " + topper.getName() + " (" + String.format("%.2f", topper.getPercentage()) + "%)");
                bw.newLine();
            }

            if (skipped > 0) {
                bw.newLine();
                bw.write("Skipped lines  : " + skipped);
                bw.newLine();
            }

            System.out.println("Done! report.txt created.");
            System.out.println("Valid: " + students.size() + ", Skipped: " + skipped);
        } catch (IOException e) {
            System.out.println("Could not write report.txt: " + e.getMessage());
        }
    }
}
