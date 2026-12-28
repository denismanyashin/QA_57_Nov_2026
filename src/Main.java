import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void removeStudentsWithAverageGradeBelow3(Set<Student> students) {
        students.removeIf(s -> s.getAverageGrade() < 3);
    }

    public static void advanceStudentIfAverageGradeAbove3(Student student) {
        if (student.getAverageGrade() >= 3) {
            student.setCourse(student.getCourse() + 1);
        }
    }

    public static void printStudents(Set<Student> students, int course) {
        students.forEach(s -> {
            if (s.getCourse() == course) {
                System.out.println(s.getName());
            }
        });
    }

    public static void main(String[] args) {
        Student st1 = new Student("Denis", "3A", 4);
        st1.setGrade(Class.HISTORY, 2);
        st1.setGrade(Class.PE, 3);
        st1.setGrade(Class.REAL_ANALYSIS, 3);

        HashSet<Student> students = new HashSet<>();
        students.add(st1);

        printStudents(students, 3);
        printStudents(students, 4);
    }
}