import java.util.*;
import java.io.*;

public class Main {

    static ArrayList<Student> studentList = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {
        loadFromFile();
        int choice;
        do {
            showMenu();
            while (!scanner.hasNextInt()) {
                System.out.println("Please enter a valid number!");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    updateStudent();
                    break;
                case 6:
                    sortByName();
                    break;
                case 7:
                    showTopGraders();
                    break;
                case 8:
                    showTotalStudents();
                    break;
                case 9:
                    saveToFile();
                    System.out.println("Goodbye! See you soon.");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 9);
    }

    static void showMenu() {
        System.out.println("\n===== Student Management System =====");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Update Student");
        System.out.println("6. Sort Students by Name");
        System.out.println("7. Show Top Grade Students");
        System.out.println("8. Show Total Students");
        System.out.println("9. Save and Exit");
        System.out.print("Enter your choice: ");
    }

    static void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        System.out.print("Enter student age: ");
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid age!");
            scanner.next();
        }
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter student grade (A/B/C/D): ");
        String grade = scanner.nextLine().toUpperCase();
        studentList.add(new Student(name, age, grade));
        System.out.println("Student added successfully!");
    }

    static void viewStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No students found!");
        } else {
            System.out.println("\n--- All Students ---");
            for (Student s : studentList) {
                System.out.println(s);
            }
        }
    }

    static void searchStudent() {
        System.out.print("Enter name to search: ");
        String name = scanner.nextLine();
        boolean found = false;
        for (Student s : studentList) {
            if (s.getName().equalsIgnoreCase(name)) {
                System.out.println("Found: " + s);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Student not found!");
        }
    }

    static void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid ID!");
            scanner.next();
        }
        int id = scanner.nextInt();
        scanner.nextLine();
        boolean removed = false;
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getId() == id) {
                studentList.remove(i);
                System.out.println("Student deleted successfully!");
                removed = true;
                break;
            }
        }
        if (!removed) {
            System.out.println("Student ID not found!");
        }
    }

    static void updateStudent() {
        System.out.print("Enter Student ID to update: ");
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid ID!");
            scanner.next();
        }
        int id = scanner.nextInt();
        scanner.nextLine();
        boolean found = false;
        for (Student s : studentList) {
            if (s.getId() == id) {
                System.out.print("Enter new name: ");
                s.setName(scanner.nextLine());
                System.out.print("Enter new age: ");
                while (!scanner.hasNextInt()) {
                    System.out.println("Please enter a valid age!");
                    scanner.next();
                }
                s.setAge(scanner.nextInt());
                scanner.nextLine();
                System.out.print("Enter new grade (A/B/C/D): ");
                s.setGrade(scanner.nextLine().toUpperCase());
                System.out.println("Student updated successfully!");
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Student ID not found!");
        }
    }

    static void sortByName() {
        if (studentList.isEmpty()) {
            System.out.println("No students to sort!");
            return;
        }
        studentList.sort(Comparator.comparing(Student::getName));
        System.out.println("Students sorted by name!");
        viewStudents();
    }

    static void showTopGraders() {
        System.out.println("\n--- Top Grade Students (Grade A) ---");
        boolean found = false;
        for (Student s : studentList) {
            if (s.getGrade().equalsIgnoreCase("A")) {
                System.out.println(s);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No students with Grade A found!");
        }
    }

    static void showTotalStudents() {
        System.out.println("Total number of students: " + studentList.size());
    }

    static void saveToFile() {
        try {
            FileWriter fw = new FileWriter(FILE_NAME);
            for (Student s : studentList) {
                fw.write(s.getName() + "," + s.getAge() + "," + s.getGrade() + "\n");
            }
            fw.close();
            System.out.println("Data saved to file successfully!");
        } catch (IOException e) {
            System.out.println("Error saving file!");
        }
    }

    static void loadFromFile() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) return;
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 3) {
                    String name = parts[0];
                    int age = Integer.parseInt(parts[1]);
                    String grade = parts[2];
                    studentList.add(new Student(name, age, grade));
                }
            }
            br.close();
            System.out.println("Previous data loaded successfully!");
        } catch (IOException e) {
            System.out.println("No previous data found!");
        }
    }
}