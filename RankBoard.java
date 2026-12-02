import java.util.*;

public class RankBoard {
    static class Student {
        String name;
        int marks;

        Student(String name, int marks) {
            this.name = name;
            this.marks = marks;
        }
    }

    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student("Aarav", 88));
        students.add(new Student("Diya", 95));
        students.add(new Student("Rohan", 88));
        students.add(new Student("Meera", 79));

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Student | 2. Leaderboard | 3. Search | 4. Exit");
            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Name: ");
                String name = sc.nextLine().trim();
                System.out.print("Marks: ");
                int marks = sc.nextInt();
                sc.nextLine();
                students.add(new Student(name, marks));
                System.out.println("Added!");
            } else if (choice == 2) {
                students.sort((a, b) -> {
                    if (b.marks != a.marks) return Integer.compare(b.marks, a.marks);
                    return a.name.compareToIgnoreCase(b.name);
                });
                for (int i = 0; i < students.size(); i++) {
                    Student s = students.get(i);
                    System.out.println("Rank " + (i + 1) + ": " + s.name + " (" + s.marks + ")");
                }
            } else if (choice == 3) {
                System.out.print("Search Name: ");
                String name = sc.nextLine().trim();
                boolean found = false;
                for (Student s : students) {
                    if (s.name.equalsIgnoreCase(name)) {
                        System.out.println(s.name + " -> " + s.marks + " marks");
                        found = true;
                    }
                }
                if (!found) System.out.println("Not found");
            } else if (choice == 4) {
                break;
            }
        }
        sc.close();
    }
}
