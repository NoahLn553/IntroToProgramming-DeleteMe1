package org.example;

import lombok.Getter;
import lombok.ToString;

import java.util.ArrayList;

@Getter
public class Student {
    private String id;
    private String name;
    private ArrayList<Course> courses;

    private static int nextId = 1;

    public Student(String name) {
        this.id = String.format("%04d", nextId++);
        this.name = name;
        this.courses = new ArrayList<>();
    }

    /**
     * Adds a course to the student and adds the student to the course list
     * @param course the course given
     */
    public void registerCourse(Course course) {
        courses.add(course);            // add the course to the student class
        course.getStudents().add(this); // add the student to the Course object
    }

    @Override
    public String toString() {

        String message = "Student{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", courses=[";

        for (Course course : courses) {
            message += course.toSimplifiedString() + ", ";

        }

        message += ']';

        return message;
    }
}
