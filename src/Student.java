public final class Student extends Human implements interfaces.IStudyable {
    private String major;
    private float gpa;

    private final String universityID;
    public static String universityName = "AITU";

    public Student(int age, String name, boolean isAlive, String major, float gpa, String id) {
        super(age, name, isAlive);
        this.major = major;
        this.gpa = gpa;
        this.universityID = id;
    }

    public final void printID() {
        System.out.println("Student University ID: " + universityID);
    }

    @Override
    public void dailyRoutine() {
        System.out.println(name + " stays up late studying " + major);
    }

    public void takeExam() {
        System.out.println(name + " is taking a " + major + " exam");
    }
    public void submitAssignment() {
        System.out.println(name + " uploaded homework to Moodle.");
    }
}