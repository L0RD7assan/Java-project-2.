import java.util.Arrays;

public abstract class Student {
    private String name;
    private String id;
    private String[] subjects;
    private int[] marks;
    private int subjectCount;
    
    public Student(String name, String id, int maxSubjects) {
        this.name = formatName(name);
        this.id = validateID(id);
        this.subjects = new String[maxSubjects];
        this.marks = new int[maxSubjects];
        this.subjectCount = 0;
    }
    
    private String formatName(String name) {
        return String.join(" ", Arrays.stream(name.split("\\s+"))
                .map(w -> w.substring(0,1).toUpperCase() + w.substring(1).toLowerCase())
                .toArray(String[]::new));
    }
    
    private String validateID(String id) {
        if (id.length() != 9 || !id.startsWith("4")) {
            throw new IllegalArgumentException("ID must be 9 digits and start with 4");
        }
        return id;
    }
    
    public String getName() { return name; }
    public String getId() { return id; }
    public String[] getSubjects() { return Arrays.copyOf(subjects, subjectCount); }
    public int[] getMarks() { return Arrays.copyOf(marks, subjectCount); }
    public int getSubjectCount() { return subjectCount; }
    
    public void addSubjectAndMark(String subject, int mark) {
        if (subjectCount >= subjects.length) {
            throw new IllegalStateException("Cannot add more subjects. Maximum reached.");
        }
        if (mark < 0 || mark > 100) {
            throw new IllegalArgumentException("Mark must be between 0 and 100");
        }
        subjects[subjectCount] = subject;
        marks[subjectCount] = mark;
        subjectCount++;
    }
    
    public void updateMark(String subject, int newMark) {
        for (int i = 0; i < subjectCount; i++) {
            if (subjects[i].equalsIgnoreCase(subject)) {
                if (newMark < 0 || newMark > 100) {
                    throw new IllegalArgumentException("Mark must be between 0 and 100");
                }
                marks[i] = newMark;
                return;
            }
        }
        throw new IllegalArgumentException("Subject not found: " + subject);
    }
    
    public abstract boolean hasPassed();
    
    public void displayInfo() {
        System.out.println("Student name: " + name);
        System.out.println("Student ID: " + id);
    }
    
    public void displayMarks() {
        if (subjectCount == 0) {
            System.out.println("No marks entered yet.");
            return;
        }
        
        System.out.println("\nSubjects and marks:");
        for (int i = 0; i < subjectCount; i++) {
            System.out.println(subjects[i] + ": " + marks[i]);
        }
    }
    
    @Override
    public String toString() {
        return getClass().getSimpleName() + "{name='" + name + "', id='" + id + "', subjects=" + subjectCount + "}";
    }
}
