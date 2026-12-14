import java.io.*;
import java.util.*;

class Student {
    private int id;
    private String name;
    private String course;
    private String email;

    public Student(int id, String name, String course, String email) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.email = email;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public String getEmail() { return email; }

    public void setName(String name) { this.name = name; }
    public void setCourse(String course) { this.course = course; }
    public void setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return id + "," + name.replace(",", " ") + "," +
               course.replace(",", " ") + "," + email.replace(",", " ");
    }

    public void display() {
        System.out.printf("%-8d %-22s %-18s %-28s%n", id, name, course, email);
    }
}

public class StudentManagementSystem {
    private static final String FILE_NAME = "students.txt";
    private static final Map<Integer, Student> students = new LinkedHashMap<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        loadStudents();
        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            int choice = readInt("Enter choice: ");

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> {
                    saveStudents();
                    System.out.println("Data saved. Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void addStudent() {
        int id = readInt("Enter student ID: ");
        if (students.containsKey(id)) {
            System.out.println("A student with this ID already exists.");
            return;
        }
        String name = readText("Enter name: ");
        String course = readText("Enter course: ");
        String email = readText("Enter email: ");
        students.put(id, new Student(id, name, course, email));
        saveStudents();
        System.out.println("Student added successfully.");
    }

    private static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        printHeader();
        for (Student student : students.values()) student.display();
    }

    private static void searchStudent() {
        int id = readInt("Enter student ID to search: ");
        Student student = students.get(id);
        if (student == null) {
            System.out.println("Student not found.");
        } else {
            printHeader();
            student.display();
        }
    }

    private static void updateStudent() {
        int id = readInt("Enter student ID to update: ");
        Student student = students.get(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        String name = readText("Enter new name: ");
        String course = readText("Enter new course: ");
        String email = readText("Enter new email: ");
        student.setName(name);
        student.setCourse(course);
        student.setEmail(email);
        saveStudents();
        System.out.println("Student updated successfully.");
    }

    private static void deleteStudent() {
        int id = readInt("Enter student ID to delete: ");
        if (students.remove(id) == null) {
            System.out.println("Student not found.");
        } else {
            saveStudents();
            System.out.println("Student deleted successfully.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static void printHeader() {
        System.out.printf("%-8s %-22s %-18s %-28s%n",
                "ID", "NAME", "COURSE", "EMAIL");
        System.out.println("----------------------------------------------------------------------------");
    }

    private static void saveStudents() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Student student : students.values()) writer.println(student);
        } catch (IOException e) {
            System.out.println("Error saving records: " + e.getMessage());
        }
    }

    private static void loadStudents() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", -1);
                if (parts.length == 4) {
                    int id = Integer.parseInt(parts[0]);
                    students.put(id, new Student(id, parts[1], parts[2], parts[3]));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Could not load saved records: " + e.getMessage());
        }
    }
}

