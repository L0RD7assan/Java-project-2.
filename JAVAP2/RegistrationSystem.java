import java.util.*;

public class RegistrationSystem {
    private Map<String, Student> students;
    
    public RegistrationSystem() {
        this.students = new HashMap<>();
    }
    
    public void addStudent(Student student) {
        students.put(student.getId(), student);
    }
    
    public boolean removeStudent(String id) {
        return students.remove(id) != null;
    }
    
    public Student findStudent(String id) {
        return students.get(id);
    }
    
    public boolean updateStudentMarks(String id, String subject, int newMark) {
        Student student = findStudent(id);
        if (student != null) {
            try {
                student.updateMark(subject, newMark);
                return true;
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        return false;
    }
    
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students in the system.");
            return;
        }
        
        System.out.println("\n=== All Students ===");
        for (Student student : students.values()) {
            System.out.println(student);
            student.displayMarks();
            System.out.println("Passed: " + student.hasPassed());
            System.out.println("---");
        }
    }
    
    public Collection<Student> getAllStudents() {
        return students.values();
    }
    
    public int getStudentCount() {
        return students.size();
    }
}