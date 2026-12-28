import java.util.HashSet;
import java.util.Set;

public class Main {
    public static final double MINIMUM_PASSING_GRADE = 3.0;

    public static void removeNonPassingStudents(Set<Student> students) {
        students.removeIf(s -> s.getAverageGrade() < MINIMUM_PASSING_GRADE);
    }

    public static void advanceStudentCourse(Student student) {
        if (student.isGraduated()) {
            return;
        }

        if (student.getAverageGrade() >= MINIMUM_PASSING_GRADE) {
            if (student.getCourse() == Student.MAX_COURSE) {
                student.setGraduated(true);
                System.out.println(student.getName() + " has graduated!");
            } else {
                student.setCourse(student.getCourse() + 1);
                System.out.println(student.getName() + " has advanced to the course " + student.getCourse() + "!");
            }
        }
    }

    public static void printStudents(Set<Student> students, int course) {
        if (course < Student.MIN_COURSE || course > Student.MAX_COURSE) {
            throw new IllegalArgumentException("Course value must be between 1 and " + Student.MAX_COURSE + "! Got: " + course);
        }

        students.forEach(s -> {
            if (s.getCourse() == course && !s.isGraduated()) {
                System.out.println(s.getName());
            }
        });
    }

    public static void main(String[] args) {
        Student st1 = new Student("Denis", "3A", 4);
        st1.setGrade(Subject.HISTORY, 4);
        st1.setGrade(Subject.PE, 3);
        st1.setGrade(Subject.REAL_ANALYSIS, 3);

        HashSet<Student> students = new HashSet<>();
        students.add(st1);

        printStudents(students, 4);
        advanceStudentCourse(st1);
        printStudents(students, 5);

    }
}