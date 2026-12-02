package org.example;

public class Main {
    static void main() {
        Student student = new Student("Mike");

        Course course = new Course("Java");

        student.registerCourse(course);

        System.out.println(student.toString());
    }
}
