import dao.StudentDAO;
import model.Student;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final StudentDAO studentDAO = new StudentDAO();

    public static void main(String[] args) {
        System.out.println("====================================");
        System.out.println("      STUDENT MANAGEMENT SYSTEM");
        System.out.println("====================================");

        if (!studentDAO.testConnection()) {
            System.out.println("Database connection failed. Check util/DBConnection.java and MySQL.");
            return;
        }

        while (true) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> {
                    System.out.println("Thank you for using Student Management System!");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice. Please enter 1 to 6.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n------------- MAIN MENU -------------");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.println("-------------------------------------");
    }

    private static void addStudent() {
        System.out.println("\n--- Add Student ---");
        String name = readText("Name: ");
        int age = readInt("Age: ");
        String gender = readText("Gender: ");
        String email = readText("Email: ");
        String phone = readText("Phone: ");
        String department = readText("Department: ");
        String course = readText("Course: ");

        Student student = new Student(0, name, age, gender, email, phone, department, course);
        if (studentDAO.addStudent(student)) {
            System.out.println("Student added successfully.");
        } else {
            System.out.println("Unable to add student. Check the email (it must be unique) and database.");
        }
    }

    private static void viewAllStudents() {
        System.out.println("\n--- All Students ---");
        List<Student> students = studentDAO.getAllStudents();
        printStudents(students);
    }

    private static void searchStudent() {
        System.out.println("\n--- Search Student ---");
        int id = readInt("Enter Student ID: ");
        Student student = studentDAO.getStudentById(id);
        if (student == null) {
            System.out.println("No student found with ID " + id + ".");
        } else {
            printStudents(List.of(student));
        }
    }

    private static void updateStudent() {
        System.out.println("\n--- Update Student ---");
        int id = readInt("Enter Student ID to update: ");
        Student existing = studentDAO.getStudentById(id);

        if (existing == null) {
            System.out.println("No student found with ID " + id + ".");
            return;
        }

        System.out.println("Enter the new details:");
        String name = readText("Name: ");
        int age = readInt("Age: ");
        String gender = readText("Gender: ");
        String email = readText("Email: ");
        String phone = readText("Phone: ");
        String department = readText("Department: ");
        String course = readText("Course: ");

        Student updated = new Student(id, name, age, gender, email, phone, department, course);
        if (studentDAO.updateStudent(updated)) {
            System.out.println("Student updated successfully.");
        } else {
            System.out.println("Unable to update student. Check the email (it must be unique) and database.");
        }
    }

    private static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        int id = readInt("Enter Student ID to delete: ");
        Student existing = studentDAO.getStudentById(id);

        if (existing == null) {
            System.out.println("No student found with ID " + id + ".");
            return;
        }

        String confirm = readText("Delete " + existing.getName() + "? (yes/no): ");
        if (confirm.equalsIgnoreCase("yes")) {
            System.out.println(studentDAO.deleteStudent(id)
                    ? "Student deleted successfully."
                    : "Unable to delete student.");
        } else {
            System.out.println("Delete cancelled.");
        }
    }

    private static void printStudents(List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.printf("%-5s %-20s %-5s %-10s %-28s %-15s %-18s %-18s%n",
                "ID", "NAME", "AGE", "GENDER", "EMAIL", "PHONE", "DEPARTMENT", "COURSE");
        System.out.println("-".repeat(125));

        for (Student s : students) {
            System.out.printf("%-5d %-20s %-5d %-10s %-28s %-15s %-18s %-18s%n",
                    s.getStudentId(), s.getName(), s.getAge(), s.getGender(),
                    s.getEmail(), s.getPhone(), s.getDepartment(), s.getCourse());
        }
    }

    private static String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = sc.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty. Try again.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = sc.nextLine().trim();
            try {
                int number = Integer.parseInt(value);
                if (number > 0) return number;
                System.out.println("Please enter a number greater than zero.");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }
}
