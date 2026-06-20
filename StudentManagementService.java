import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementService {
    private Scanner sc;
    ArrayList<Students> student = new ArrayList<>();

    public StudentManagementService(Scanner sc) {
        this.sc = sc;

    }

    public void showMenu() {
        System.out.println("===================================");
        System.out.println("     STUDENT MANAGEMENT SYSTEM");
        System.out.println("===================================");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Search Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Exit");
        System.out.println("===================================");
    }

    public void addStudent() {
        Students s = new Students();
        System.out.print("Enter student id: ");
        int id = sc.nextInt();
        s.setId(id);
        sc.nextLine();
        System.out.print("Enter student name: ");
        String name = sc.nextLine();
        s.setName(name);
        student.add(s);

    }

    public void viewStudents() {
        if (student.isEmpty()) {
            System.out.println();

            System.out.println("No student added yet, List is Empty..!");
            return;
        }
        System.out.println("\n========== STUDENT LIST ==========");

        for (Students s : student) {

            System.out.println(s.getId() + "." + s.getName());
        }
        System.out.println("----------------------------------");
        System.out.println("Total Students: " + student.size());

    }

    public void searchStudent() {

        if (student.isEmpty()) {

            System.out.println();
            System.out.println("No student added yet, List is Empty..!");
            return;
        }
        System.out.print("Enter student name to search: ");
        String name = sc.nextLine();

        for (Students s : student) {
            if ((s.getName()).equals(name)) {
                System.out.println("'" + name + "'" + " found");
                System.out.println();
                return;
            }

        }
        System.out.println(name + " Not Found..!");
        System.out.println();

    }

    public void deleteStudent() {
        if (student.isEmpty()) {
            System.out.println();
            System.out.println("No student Found, List is Empty..!");
            return;
        }
        System.out.println("Enter student name to delete: ");
        String name = sc.nextLine();

        for (Students s : student) {
            if (s.getName().equals(name)) {
                student.remove(s);
                System.out.println("Student Removed Successfully..!");
                System.out.println();
                return;
            }
        }
        System.out.println("Student Not Found..!");
        System.out.println();
    }

}
