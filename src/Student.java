import java.util.HashMap;
import java.util.Map;

public class Student {
    public static final int MIN_COURSE = 1;
    public static final int MAX_COURSE = 5;
    public static final int MIN_GRADE = 2;
    public static final int MAX_GRADE = 5;

    private final String name;
    private final Map<Subject, Integer> grades = new HashMap<>();

    private boolean isGraduated = false;
    private String group;
    private int course;

    public Student(String name, String group, int course) {
        this.name = name;
        setGroup(group);
        setCourse(course);
    }

    public String getName() {
        return name;
    }

    public void setGraduated(boolean isGraduated) {
        this.isGraduated = isGraduated;
    }

    public boolean isGraduated() {
        return isGraduated;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    public String getGroup() {
        return group;
    }

    public void setCourse(int course) {
        if (course < MIN_COURSE || course > MAX_COURSE) {
            throw new IllegalArgumentException("Course value must be between " + MIN_COURSE + " and " + MAX_COURSE + "! Got: " + course);
        }

        this.course = course;
    }

    public int getCourse() {
        return course;
    }

    public void setGrade(Subject subject, int grade) {
        if (grade < MIN_GRADE || grade > MAX_GRADE) {
            throw new IllegalArgumentException("Grade value must be between " + MIN_GRADE + " and " + MAX_GRADE + "! Got: " + grade);
        }

        grades.put(subject, grade);
    }

    public int getGrade(Subject subject) {
        return grades.getOrDefault(subject, 0);
    }

    public Map<Subject, Integer> getGrades() {
        return Map.copyOf(grades);
    }

    public double getAverageGrade() {
        if (grades.isEmpty()) {
            return 0.0;
        }

        int sum = 0;
        for (int grade : grades.values()) {
            sum += grade;
        }
        return (double) sum / grades.size();
    }
}
