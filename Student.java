public class Student {

    String name;
    double maths, science, english;

    public Student(String name, double maths, double science, double english) {

        if (name.isEmpty()) {
            throw new IllegalArgumentException();
        }

        if (!Double.isFinite(maths) || !Double.isFinite(science)
                || !Double.isFinite(english)
                || maths < 0 || maths > 100
                || science < 0 || science > 100
                || english < 0 || english > 100) {
            throw new IllegalArgumentException();
        }

        this.name = name;
        this.maths = maths;
        this.science = science;
        this.english = english;
    }

    double getTotal() {
        return maths + science + english;
    }

    double getPercentage() {
        return getTotal() / 3;
    }

    String getGrade() {

        double p = getPercentage();

        if (p >= 90) return "A+";
else if (p >= 80) return "A";
else if (p >= 70) return "B";
else if (p >= 60) return "C";
else if (p >= 50) return "D";
else if (p >= 35) return "E";
else return "F";
    }
}
