package lab1;

public class FinalExam extends Exam {
    private Double subjectGrade;
    private String examiningTeacher;

    public FinalExam(String examName,
                     int grade,
                     Date dateOfExam,
                     double subjectGrade,
                     String examiningTeacher) {
        super(examName, grade, dateOfExam);
        this.subjectGrade = subjectGrade;
        this.examiningTeacher = examiningTeacher;
    }

    @Override
    public String toString() {
        return "Final exam: subjectGrade: %s, ExaminingTeacher: %s".formatted(subjectGrade, examiningTeacher)
                + "\n" + super.toString();
    }

    public Double getSubjectGrade() {
        return subjectGrade;
    }

    public void setSubjectGrade(Double subjectGrade) {
        this.subjectGrade = subjectGrade;
    }

    public String getExaminingTeacher() {
        return examiningTeacher;
    }

    public void setExaminingTeacher(String examiningTeacher) {
        this.examiningTeacher = examiningTeacher;
    }
}
