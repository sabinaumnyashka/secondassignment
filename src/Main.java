import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Human officeEmployee = new Employee(30, "babygul", true, "Manager", 5.0f);

        interfaces.IStudyable uniStudent = new Student(20, "cutie patootie", true, "MT", 0, "random35467");

        Student collegeStudent = new Student(0, "", false, "", 0.0f, "random3765");

        System.out.print("Enter students name: ");
        collegeStudent.setName(scanner.nextLine());

        System.out.println("Results:");

        officeEmployee.introduce();
        officeEmployee.dailyRoutine();

        uniStudent.takeExam();

        collegeStudent.printID();
        System.out.println("Uni: " + Student.universityName);

        scanner.close();
    }
}