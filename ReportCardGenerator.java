import java.io.*;
import java.util.ArrayList;

public class ReportCardGenerator {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();
        int skipped = 0;

        try {
            BufferedReader br = new BufferedReader(new FileReader("marks.txt"));

            String line;

            while ((line = br.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                try {
                    String[] data = line.split(",", -1);

                    if (data.length != 4) {
                        skipped++;
                        continue;
                    }

                    String name = data[0].trim();
                    double maths = Double.parseDouble(data[1].trim());
                    double science = Double.parseDouble(data[2].trim());
                    double english = Double.parseDouble(data[3].trim());

                    Student student = new Student(name, maths, science, english);
                    students.add(student);

                } catch (RuntimeException e) {
                    skipped++;
                }
            }

            br.close();

            BufferedWriter bw = new BufferedWriter(new FileWriter("report.txt"));

            bw.write("             STUDENT REPORT CARD\n");
            bw.write("============================================================\n");

            bw.write("Name       Maths  Science  English  Total  Percentage  Grade\n");
            bw.write("------------------------------------------------------------\n");

            double totalPercentage = 0;
            int passed = 0;
            int failed = 0;
            Student topper = null;

            for (Student s : students) {

                bw.write(String.format("%-10s %5.0f %8.0f %8.0f %6.0f %10.2f%% %6s%n",
                        s.name, s.maths, s.science, s.english,
                        s.getTotal(), s.getPercentage(), s.getGrade()));

                totalPercentage += s.getPercentage();

                if (s.getPercentage() >= 35) {
                    passed++;
                } else {
                    failed++;
                }

                if (topper == null || s.getPercentage() > topper.getPercentage()) {
                    topper = s;
                }
            }

            bw.write("\n------------------------------------------------------------\n");

            bw.write("Total Students : " + students.size() + "\n");

            if (students.size() > 0) {
                bw.write(String.format("Class Average  : %.2f%%%n",
                        totalPercentage / students.size()));
                bw.write("Passed         : " + passed + "\n");
                bw.write("Failed         : " + failed + "\n");
                bw.write(String.format("Topper         : %s (%.2f%%)%n",
                        topper.name, topper.getPercentage()));
            }

            bw.write("Invalid Records: " + skipped + "\n");
            bw.write("------------------------------------------------------------\n");

            bw.close();

            System.out.println("Report generated successfully!");

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
