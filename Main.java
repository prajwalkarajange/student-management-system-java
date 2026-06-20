import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManagementService s = new StudentManagementService(sc);

        int choise;
        do {

            s.showMenu();
            System.out.print("Enter your choice: ");
            choise = sc.nextInt();
            sc.nextLine();

            switch (choise) {
                case 1:
                    s.addStudent();
                    break;

                case 2:
                    s.viewStudents();
                    break;

                case 3:
                    s.searchStudent();
                    break;

                case 4:
                    s.deleteStudent();
                    break;

                case 5:
                    System.out.println();
                    System.out.println("Thank you for using Student Management System..!");
                    System.out.println();
                    return;

                default:
                    System.out.println("Enter valid choise from 1 to 5");

            }

        } while (choise != 5);
    }
}
