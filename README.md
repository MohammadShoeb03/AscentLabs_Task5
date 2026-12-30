# Student Report Card Generator

A simple Java program I made for Ascent Labs Task 5. It reads student marks from a text file, calculates totals, percentages and grades, and saves the report in `report.txt`.

## Features

- Reads student records from `marks.txt`.
- Uses three subjects: Maths, Science and English.
- Calculates total marks and percentage automatically.
- Assigns grades based on percentage.
- Checks student names and marks.
- Skips invalid records without stopping the program.
- Skips blank lines in the input file.
- Calculates class average.
- Shows passed and failed students.
- Identifies the class topper.
- Saves the final report in `report.txt`.
- Handles file-related errors.

## Grade Criteria

| Percentage | Grade |
|---|---|
| 90% and above | A+ |
| 80% – below 90% | A |
| 70% – below 80% | B |
| 60% – below 70% | C |
| 50% – below 60% | D |
| 35% – below 50% | E |
| Below 35% | F |

## Input Format

Student records are stored in `marks.txt`, with one student per line.

Format:

`Name, Maths, Science, English`

Example:

```text
Shoeb, 85, 90, 78
Asif, 92, 95, 88
Aman, 70, 74, 68
```

The file also contains some invalid records to test the program.

## Output

The program generates `report.txt` containing:

- Student names and subject-wise marks.
- Total marks, percentage and grade.
- Class average.
- Total passed and failed students.
- Topper details.
- Number of invalid records.

## Problems I Faced

- I faced some issues while reading the records from `marks.txt`, especially when a line had missing or extra values.
- I had to make sure that invalid marks and non-numeric values were skipped without stopping the program.
- I spent some time formatting the report so that all student details and the class summary appeared properly in columns.
  
## What I Learned

- Reading and writing files using Java.
- Storing student objects using `ArrayList`.
- Calculating percentages and assigning grades.
- Validating student marks.
- Generating a formatted report using Java.

## How to Run

Make sure Java is installed and keep all three files in the same folder.

Run these commands:

```bash
javac *.java
java ReportCardGenerator
```

Open `report.txt` to view the generated report.

## Technologies Used

- Java
- File Handling (`BufferedReader`, `BufferedWriter`)
- Collections (`ArrayList`)
- Exception Handling (`try-catch`)
- OOP (Classes and Objects)
