package lab1;

public class Exam {
    private String examName;
    private int grade;
    private Date dateOfExam;

    public Exam() {
        this.examName = "";
        this.grade = 0;
        this.dateOfExam = new Date();
    }

    public Exam(String examName, int grade, Date dateOfExam) {
        this.examName = examName;
        this.grade = grade;
        this.dateOfExam = dateOfExam;
    }

    @Override
    public String toString() {
        return "Exam: ExamName: %s, Exam Grade: %s".formatted(examName, grade) +
                "\nDate of exam: " + dateOfExam.toString();
    }

    public String getExamName() {
        return examName;
    }

    public void setExamName(String examName) {
        this.examName = examName;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public Date getDateOfExam() {
        return dateOfExam;
    }

    public void setDateOfExam(Date dateOfExam) {
        this.dateOfExam = dateOfExam;
    }
}
