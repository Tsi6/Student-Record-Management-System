import java.io.Serializable;

public class student implements Serializable {
    int id;
    String name;
    String department;
    double gpa;

    public student(int id, String name, String department, double gpa) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + department + " | GPA: " + gpa;
    }
}

