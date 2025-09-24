package Practice2.PartB;

import java.util.*;
import java.util.stream.*;



public class StudentStreamDemo {
    public static void main(String[] args) {
        List<Student> students = Arrays.asList(
                new Student("Ummed Singh", 80),
                new Student("Nikhil", 72),
                new Student("Bharat", 90),
                new Student("Yashpal", 65)
        );

        System.out.println("Students with marks > 75, sorted by marks:");
        students.stream()
                .filter(s -> s.marks > 75)
                .sorted((s1, s2) -> Double.compare(s1.marks, s2.marks))
                .map(s -> s.name) // Extract names
                .forEach(System.out::println);
    }
}

class Student {
    String name;
    double marks;

    public Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }
}