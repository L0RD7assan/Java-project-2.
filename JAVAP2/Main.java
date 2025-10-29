
import java.util.Scanner;

public class Main {
    private static RegistrationSystem system = new RegistrationSystem();
    private static Scanner input = new Scanner(System.in);
    
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Student Registration System ===");
            System.out.println("1. Add Student");
            System.out.println("2. Enter Marks for Student");
            System.out.println("3. Display Student Details");
            System.out.println("4. Display Marks Info");
            System.out.println("5. Update Marks");
            System.out.println("6. Display All Students");
            System.out.println("7. Exit");
            
            System.out.print("Enter your choice: ");
            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> enterMarks();
                case 3 -> displayStudentDetails();
                case 4 -> displayMarksInfo();
                case 5 -> updateMarks();
                case 6 -> system.displayAllStudents();
                case 7 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> System.out.println("Invalid option, please try again.");
            }
        }
    }
    
    private static void addStudent() {
        System.out.print("Enter student type (1 for Undergraduate, 2 for Graduate): ");
        int type = input.nextInt();
        input.nextLine();
        
        System.out.print("Enter student name: ");
        String name = input.nextLine();
        
        System.out.print("Enter student ID: ");
        String id = input.nextLine();
        
        try {
            Student student;
            if (type == 1) {
                student = new UndergradStudent(name, id);
            } else if (type == 2) {
                student = new GradStudent(name, id);
            } else {
                System.out.println("Invalid student type.");
                return;
            }
            
            system.addStudent(student);
            System.out.println("Student added successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private static void enterMarks() {
        System.out.print("Enter student ID: ");
        String id = input.nextLine();
        
        Student student = system.findStudent(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        
        System.out.print("Enter number of subjects: ");
        int subNum = input.nextInt();
        input.nextLine();
        
        if (subNum > 5) {
            System.out.println("Cannot have more than 5 subjects.");
            return;
        }
        
        try {
            for (int i = 0; i < subNum; i++) {
                System.out.print("Enter subject " + (i + 1) + ": ");
                String subject = input.nextLine();
                
                int mark;
                do {
                    System.out.print("Enter mark for " + subject + " (0-100): ");
                    mark = Integer.parseInt(input.nextLine());
                    if (mark < 0 || mark > 100) {
                        System.out.println("Invalid mark. Must be 0-100.");
                    }
                } while (mark < 0 || mark > 100);
                
                student.addSubjectAndMark(subject, mark);
            }
            System.out.println("Marks entered successfully!");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private static void displayStudentDetails() {
        System.out.print("Enter student ID: ");
        String id = input.nextLine();
        
        Student student = system.findStudent(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        
        student.displayInfo();
        System.out.println("Student type: " + student.getClass().getSimpleName());
        System.out.println("Passed: " + student.hasPassed());
    }
    
    private static void displayMarksInfo() {
        System.out.print("Enter student ID: ");
        String id = input.nextLine();
        
        Student student = system.findStudent(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        
        student.displayMarks();
    }
    
    private static void updateMarks() {
        System.out.print("Enter student ID: ");
        String id = input.nextLine();
        
        Student student = system.findStudent(id);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        
        System.out.print("Enter subject name: ");
        String subject = input.nextLine();
        
        System.out.print("Enter new mark (0-100): ");
        int newMark = Integer.parseInt(input.nextLine());
        
        if (system.updateStudentMarks(id, subject, newMark)) {
            System.out.println("Mark updated successfully!");
        } else {
            System.out.println("Failed to update mark.");
        }
    }
}