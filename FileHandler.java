package s30projpac;

import java.io.*;
import java.util.*;

public class FileHandler {
    private String path = "students.dat";

    public List<Student> readAll() {
        List<Student> list = new ArrayList<>();
        File f = new File(path);
        if (!f.exists()) return list;

        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f));
            list = (List<Student>) ois.readObject();
            ois.close();
        } catch (Exception e) {
            // file might be empty
        }
        return list;
    }

    public void saveAll(List<Student> list) {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path));
            oos.writeObject(list);
            oos.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public void exportToText(List<Student> list) {
        try {
            PrintWriter pw = new PrintWriter(new FileWriter("report.txt"));
            pw.println("Student Records");
            pw.println("===============");
            for (Student s : list) {
                pw.println(s.toString());
            }
            pw.close();
            System.out.println("Exported to report.txt");
        } catch (Exception e) {
            System.out.println("Export failed");
        }
    }
}