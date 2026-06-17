import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager sm = new StudentManager();

        int choice;

        do {
            System.out.println("\n1.Add Student");
            System.out.println("2.Display Students");
            System.out.println("3.Report");
            System.out.println("4.File Info");
            System.out.println("5.Exit");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Department: ");
                    String dep = sc.nextLine();

                    System.out.print("GPA: ");
                    double gpa = sc.nextDouble();

                    sm.add(new student(id, name, dep, gpa));
                    break;

                case 2:
                    sm.display();
                    break;

                case 3:
                    sm.report();
                    break;

                case 4:
                    fileManagerr.showFileInfo();
                    break;
            }

        } while (choice != 5);

        System.out.println("Goodbye");
    }
}