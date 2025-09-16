package lab1;

public class Main {
    public static void main(String[] args) {
        Date d = new Date(26, 9, 2000);
        d.printInfo();
        System.out.println("________________________");

        HumanInfo oleksiiInfo = new HumanInfo("Oleksii", "Zarytskyi", d);
        oleksiiInfo.printInfo();
        System.out.println("________________________");


        Date mathExamDate = new Date(15, 9, 2025);
        Exam mathExam = new Exam("Math Exam", 69, mathExamDate);
        mathExam.printInfo();
        System.out.println("________________________");

        Student oleksiiStudent  = new Student(LevelOfDegree.MASTER, oleksiiInfo);
        oleksiiStudent.printInfo();
        System.out.println("________________________");
    }
}
