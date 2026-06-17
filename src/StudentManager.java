import java.util.ArrayList;

public class StudentManager {

    ArrayList<student> students = new ArrayList<>();

    public void add(student s) {
        students.add(s);
        fileManagerr.save(s);
    }

    public void display() {
        for (student s : students) {
            System.out.println(s);
        }
    }

    public void report() {

        if (students.isEmpty()) return;

        double highest = students.get(0).gpa;
        double lowest = students.get(0).gpa;
        double total = 0;

        for (student s : students) {

            if (s.gpa > highest)
                highest = s.gpa;

            if (s.gpa < lowest)
                lowest = s.gpa;

            total += s.gpa;
        }

        System.out.println("Total Students: " + students.size());
        System.out.println("Highest GPA: " + highest);
        System.out.println("Lowest GPA: " + lowest);
        System.out.println("Average GPA: " + total / students.size());
    }
}