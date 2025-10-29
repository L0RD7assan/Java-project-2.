import java.util.Arrays;

public class GradStudent extends Student {
    private static final int PASSING_PERCENTAGE = 80;
    private static final int MAX_SUBJECTS = 5;
    
    public GradStudent(String name, String id) {
        super(name, id, MAX_SUBJECTS);
    }
    
    @Override
    public boolean hasPassed() {
        int[] marks = getMarks();
        if (marks.length == 0) return false;
        
        double average = Arrays.stream(marks).average().orElse(0);
        return average >= PASSING_PERCENTAGE;
    }
}