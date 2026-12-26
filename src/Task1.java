import java.util.Scanner;
import java.util.ArrayList;
class Student {
    String name;
    String surname;
    int grade;

    public Student(String name, String surname, int grade) {
        this.name = name;
        this.surname = surname;
        this.grade = grade;
    }
}
public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        ArrayList<Student> students = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            String name = scanner.next();
            String surname = scanner.next();
            int grade = scanner.nextInt();

            Student student = new Student(name, surname, grade);
            students.add(student);
        }
        for (Student student : students) {
            if (student.grade > 75) {
                System.out.println(student.name + " " + student.surname + " " + student.grade);
            }
        }
    }
}