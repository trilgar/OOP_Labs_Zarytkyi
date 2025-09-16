package lab1;

public class Student {
    private LevelOfDegree levelOfDegree;
    private HumanInfo info;

    public Student() {
        this.levelOfDegree = LevelOfDegree.BACHELOR;
        this.info = new HumanInfo();
    }

    public Student(LevelOfDegree levelOfDegree,
                   HumanInfo info) {
        this.levelOfDegree = levelOfDegree;
        this.info = info;
    }

    public void printInfo() {
        System.out.println("Student info: Level of degree: %s".formatted(levelOfDegree));
        System.out.println("Human Info: ");
        info.printInfo();
    }

    public LevelOfDegree getLevelOfDegree() {
        return levelOfDegree;
    }

    public void setLevelOfDegree(LevelOfDegree levelOfDegree) {
        this.levelOfDegree = levelOfDegree;
    }

    public HumanInfo getInfo() {
        return info;
    }

    public void setInfo(HumanInfo info) {
        this.info = info;
    }
}
