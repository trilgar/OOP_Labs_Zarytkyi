package lab1;

public class MidtermExam extends Exam {
    private String theme;
    private double gradeWeight;

    public MidtermExam(String examName,
                       int grade,
                       Date dateOfExam,
                       String theme,
                       double gradeWeight) {
        super(examName, grade, dateOfExam);
        this.theme = theme;
        this.gradeWeight = gradeWeight;
    }

    @Override
    public String toString() {
        return "Midterm exam info: theme: %s, grade weight: %s".formatted(theme, gradeWeight)
                + "\nExam info: " + super.toString();
    }

    public void printWarning() {
        System.out.println("Warning, on the next lesson witll be Midterm Exam");
        System.out.println("Theme: " + theme);
        System.out.println("Grade weight: " + gradeWeight);
        System.out.println("Date of exam: " + this.getDateOfExam().toString());
    }

    public String getTheme() {
        return theme;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }

    public double getGradeWeight() {
        return gradeWeight;
    }

    public void setGradeWeight(double gradeWeight) {
        this.gradeWeight = gradeWeight;
    }
}
