import java.io.*;

public class fileManagerr {

    static String fileName = "students.dat";

    public static void save(student s) {
        try (PrintWriter pw =
                     new PrintWriter(new FileWriter(fileName, true))) {

            pw.println(s.id + "," + s.name + "," +
                    s.department + "," + s.gpa);

        } catch (Exception e) {
            System.out.println("File Error");
        }
    }

    public static void showFileInfo() {
        File file = new File(fileName);

        System.out.println("Name: " + file.getName());
        System.out.println("Path: " + file.getAbsolutePath());
        System.out.println("Size: " + file.length());
    }
}