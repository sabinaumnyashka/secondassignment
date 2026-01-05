public class Employee extends Human implements interfaces.IWorkable, interfaces.IStudyable {
    private String jobTitle;
    private float salary;

    public Employee(int age, String name, boolean isAlive, String jobTitle, float salary) {
        super(age, name, isAlive);
        this.jobTitle = jobTitle;
        this.salary = salary;
    }

    @Override
    public void dailyRoutine() {
        System.out.println(name + " wakes up at 7 AM to go to the office.");
    }

    public void performJob() {
        System.out.println(name + " is working as " + jobTitle);
    }
    public void attendMeeting() {
        System.out.println(name + " is in a meeting.");
    }
    public void takeExam() {
        System.out.println(name + " is taking a corporate training test.");
    }
    public void submitAssignment() {
        System.out.println(name + " submitted the monthly report.");
    }
}
