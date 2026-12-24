# Student Report Card Generator

A simple Java program I built for Ascent Labs Task 5. It reads student marks from a text file, calculates totals, percentages, and grades, skips invalid records without crashing, and writes the final report to `report.txt`.

## Features

- Reads multiple student records from `marks.txt` using `BufferedReader` and skips blank lines.
- Separates data and logic across 2 files: `Student.java` and `ReportCardGenerator.java`.
- Stores valid records in an `ArrayList<Student>`.
- Validates empty names, non-numeric marks, wrong column counts, extra trailing commas, and out-of-range marks (`0–100`, plus `NaN` and `Infinity`).
- Logs each skipped line number and reason on the console while processing the rest of the file.
- Calculates total marks (out of 300), percentage, and grade (`A+` to `F`), using `50%` as the passing mark.
- Generates `report.txt` with student results, class summary, and skipped line count.
- Handles missing files and read/write errors using `IOException`.

## Grade Criteria

| Percentage | Grade |
| :--- | :--- |
| 90% and above | A+ |
| 80% – below 90% | A |
| 70% – below 80% | B |
| 60% – below 70% | C |
| 50% – below 60% | D |
| Below 50% | F |

## Input Format

Store student records in `marks.txt`, one student per line, in this format:

`Name, Maths, Science, English`

Example:

```text
Shoeb, 85, 90, 78
Asif, 92, 95, 88
Aman, 70, 74, 68
```

*(The included `marks.txt` also contains a few invalid test lines—such as `abc`, marks above `100`, missing values, and an extra trailing comma—to verify error handling.)*

## Output

The program creates `report.txt` with:

- Each student's subject marks, total (out of 300), percentage, and grade.
- Class summary: total students, class average, passed count, failed count, and topper.
- Total number of skipped lines (if any).

## Problems I Faced

- Normal `line.split(",")` drops empty values at the end of a line, so rows like `Deepak, 80, 90, 70,` passed through without an error. Changing it to `line.split(",", -1)` fixed this.
- Checking only `marks < 0 || marks > 100` still allowed `NaN` and `Infinity`, so I added `Double.isFinite()` checks inside the `Student` constructor.
- Using an inner `try-catch` per line and an outer `try-catch` for file I/O kept one bad row from stopping the whole file.

## What I Learned

- Reading and writing text files line by line using `BufferedReader` and `BufferedWriter` instead of `Scanner`.
- Closing files automatically using `try-with-resources`.
- How `split(",", -1)` behaves differently from `split(",")` on trailing commas.
- Handling `NumberFormatException`, `IllegalArgumentException`, and `IOException` separately.

## How to Run

Make sure Java (JDK) is installed and keep `marks.txt` in the same folder as the Java files. Open CMD or a terminal in that folder and run:
```bash
javac *.java
java ReportCardGenerator
```

Open the generated `report.txt` file to view the report.

## Technologies Used

- Java (JDK)
- File I/O (`BufferedReader`, `BufferedWriter`, `FileReader`, `FileWriter`)
- Collections (`ArrayList`)
- Exception Handling (`try-with-resources`, `try-catch`)
- OOP (Encapsulation)
