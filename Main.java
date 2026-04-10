package s30projpac;

import java.util.*;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static FileHandler fh = new FileHandler();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n--- Student Menu ---");
            System.out.println("1. Add Multiple");
            System.out.println("2. View All");
            System.out.println("3. Search");
            System.out.println("4. Update");
            System.out.println("5. Delete");
            System.out.println("6. Advanced");
            System.out.println("7. Exit");
            System.out.print("Enter Choice: ");
            
            int c = sc.nextInt();

            if (c == 1) addData();
            else if (c == 2) viewData();
            else if (c == 3) searchData();
            else if (c == 4) updateData();
            else if (c == 5) deleteData();
            else if (c == 6) advancedMenu();
            else if (c == 7) {
                System.out.println("Exiting...");
                running = false;
            }
            else {
                System.out.println("Invalid choice!");
            }
        }
    }

    static void addData() {
        List<Student> list = fh.readAll();
        while (true) {
            System.out.print("ID: ");
            int id = sc.nextInt();
            boolean exists = false;
            for (Student s : list) {
                if (s.getId() == id) {
                    exists = true;
                    break;
                }
            }
            if (exists) {
                System.out.println("ID exists!");
            } else {
                System.out.print("Name: ");
                String n = sc.next();
                System.out.print("Marks: ");
                double m = sc.nextDouble();
                if (m >= 0 && m <= 100) {
                    list.add(new Student(id, n, m));
                } else {
                    System.out.println("Wrong marks.");
                }
            }
            System.out.print("More? (y/n): ");
            if (sc.next().equalsIgnoreCase("n")) break;
        }
        fh.saveAll(list);
    }

    static void viewData() {
        List<Student> list = fh.readAll();
        if (list.isEmpty()) System.out.println("Empty file.");
        for (Student s : list) System.out.println(s);
    }

    static void searchData() {
        System.out.print("ID: ");
        int id = sc.nextInt();
        List<Student> list = fh.readAll();
        for (Student s : list) {
            if (s.getId() == id) {
                System.out.println(s);
                return;
            }
        }
        System.out.println("Not found");
    }

    static void updateData() {
        System.out.print("ID: ");
        int id = sc.nextInt();
        List<Student> list = fh.readAll();
        for (Student s : list) {
            if (s.getId() == id) {
                System.out.print("New Name: ");
                s.setName(sc.next());
                System.out.print("New Marks: ");
                s.setMarks(sc.nextDouble());
                fh.saveAll(list);
                System.out.println("Updated");
                return;
            }
        }
        System.out.println("ID not found");
    }

    static void deleteData() {
        System.out.print("ID: ");
        int id = sc.nextInt();
        List<Student> list = fh.readAll();
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == id) {
                list.remove(i);
                fh.saveAll(list);
                System.out.println("Deleted");
                return;
            }
        }
        System.out.println("ID not found");
    }

    static void advancedMenu() {
        List<Student> list = fh.readAll();
        if (list.isEmpty()) {
            System.out.println("No data");
            return;
        }
        System.out.println("1. Sort Marks\n2. Topper\n3. Export");
        int sub = sc.nextInt();
        if (sub == 1) {
            list.sort((s1, s2) -> Double.compare(s2.getMarks(), s1.getMarks()));
            for (Student s : list) System.out.println(s);
        } else if (sub == 2) {
            Student top = list.get(0);
            for (Student s : list) {
                if (s.getMarks() > top.getMarks()) top = s;
            }
            System.out.println("Topper: " + top);
        } else if (sub == 3) {
            fh.exportToText(list);
        }
    }
}