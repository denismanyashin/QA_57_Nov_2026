import java.util.HashMap;

public class Student {
    private final String name;
    private String group;
    private int course;
    private final HashMap<Class, Integer> grades = new HashMap<>();

    public Student(String name, String group, int course) {
        this.name = name;
        this.group = group;
        this.course = course;
    }

    public String getName() {
        return name;
    }

    public void setCourse(int course) {
        if (course < 1 || course > 5) {
            throw new IllegalArgumentException("Course value must be between 1 and 5! Got: " + course);
        }

        this.course = course;
    }

    public int getCourse() {
        return course;
    }

    public void setGrade(Class c, int grade) {
        if (grade < 2 || grade > 5) {
            throw new IllegalArgumentException("Grade value must be between 2 and 5! Got: " + grade);
        }

        grades.put(c, grade);
    }

    public double getAverageGrade() {
        int sum = 0;
        for (int grade : grades.values()) {
            sum += grade;
        }
        return (double) sum / grades.size();
    }
}
