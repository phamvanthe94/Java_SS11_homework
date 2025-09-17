package SS11_ex02;

import java.util.*;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Arrays;

public class StudentStreamExample {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("An", 20, 8),
                new Student("Bình", 22, 7),
                new Student("Cường", 23, 8),
                new Student("Dũng", 24, 8),
                new Student("Hải", 25, 4),
                new Student("Thế", 30, 10),
                new Student("Mai", 23, 6),
                new Student("Lan", 21, 1),
                new Student("Phương", 27, 2),
                new Student("Phúc", 29, 3)
        );
        System.out.println("Danh sách ban đầu :");
        students.forEach(System.out::println);
        System.out.println("=================================");

        List<Student> filteredStudents = students.stream()
                .filter(student -> student.getGrade() > 7)
                .collect(Collectors.toList());
        System.out.println("Danh sách sinh viên có điểm > 7.0 là :");
        filteredStudents.forEach(System.out::println);
        System.out.println("=================================");

        List<Student> sortedStudents = filteredStudents.stream()
                .sorted(Comparator.comparing(Student::getName))
                .collect(Collectors.toList());

        System.out.println("Danh sách sinh viên sau khi sắp xếp theo tên:");
        sortedStudents.forEach(System.out::println);
        System.out.println("=================================");
    }
}
