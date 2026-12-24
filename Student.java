public class Student {

    private final String name;
    private final double maths;
    private final double science;
    private final double english;

    public Student(String name, double maths, double science, double english) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name is empty.");
        }
        if (!Double.isFinite(maths) || maths < 0 || maths > 100
                || !Double.isFinite(science) || science < 0 || science > 100
                || !Double.isFinite(english) || english < 0 || english > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100.");
        }

        this.name = name.trim();
        this.maths = maths;
        this.science = science;
        this.english = english;
    }

    public String getName() {
        return name;
    }

    public double getTotal() {
        return maths + science + english;
    }

    public double getPercentage() {
        return (getTotal() / 300.0) * 100;
    }

    public String getGrade() {
        double p = getPercentage();
        if (p >= 90) {
            return "A+";
        } else if (p >= 80) {
            return "A";
        } else if (p >= 70) {
            return "B";
        } else if (p >= 60) {
            return "C";
        } else if (p >= 50) {
            return "D";
        } else {
            return "F";
        }
    }

    public String getReport() {
        return name
                + " | Maths: " + maths
                + ", Science: " + science
                + ", English: " + english
                + " | Total: " + String.format("%.1f", getTotal()) + "/300"
                + " | " + String.format("%.2f", getPercentage()) + "%"
                + " | Grade: " + getGrade();
    }
}
