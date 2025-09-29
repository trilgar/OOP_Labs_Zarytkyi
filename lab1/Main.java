package lab1;

public class Main {
    public static void main(String[] args) {
        Date d = new Date(26, 9, 2000);
        System.out.println(d);
        System.out.println("________________________");

        HumanInfo oleksiiInfo = new HumanInfo("Oleksii", "Zarytskyi", d);
        System.out.println(oleksiiInfo);
        System.out.println("________________________");


        Date mathExamDate = new Date(15, 9, 2025);
        Exam mathExam = new Exam("Math Exam", 69, mathExamDate);
        System.out.println(mathExam);
        System.out.println("________________________");

        Exam midtermExam = new MidtermExam("Math Exam", 69, mathExamDate, "Math", 0.5);
        System.out.println(midtermExam);
        System.out.println("________________________");

        Exam finalExam = new FinalExam("Math Exam", 69, mathExamDate, 90.0, "Math Teacher");
        System.out.println(finalExam);
        System.out.println("________________________");

        midtermExam.setDateOfExam(new Date(16, 9, 2025));
        System.out.println("Date of exam: " + midtermExam.getDateOfExam());

        System.out.println("________________________");

        Student oleksiiStudent  = new Student(LevelOfDegree.MASTER, oleksiiInfo);
        System.out.println(oleksiiStudent);
        System.out.println("________________________");
    }
}
