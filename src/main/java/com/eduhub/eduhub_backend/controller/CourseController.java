package com.eduhub.eduhub_backend.controller;

import com.eduhub.eduhub_backend.component.Course;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    List<Course> courseList = new ArrayList<>();

    public CourseController() {

        courseList.add(new Course(101, "Java", 4));
        courseList.add(new Course(102, "Python", 3));
        courseList.add(new Course(103, "DBMS", 4));
        courseList.add(new Course(104, "AI", 5));
        courseList.add(new Course(105, "Networks", 3));
    }

    @GetMapping
    public ResponseEntity<List<Course>> getAllCourses() {

        return new ResponseEntity<>(courseList, HttpStatus.OK);
    }

    @GetMapping("/{courseCode}")
    public Course getCourseByCode(@PathVariable int courseCode) {

        for (Course course : courseList) {

            if (course.getCourseCode() == courseCode) {
                return course;
            }
        }

        return null;
    }

    @GetMapping("/search")
    public Course getCourseUsingRequestParam(@RequestParam int code) {

        for (Course course : courseList) {

            if (course.getCourseCode() == code) {
                return course;
            }
        }

        return null;
    }
    @PostMapping
    public ResponseEntity<String> addCourse(@RequestBody Course course) {

        courseList.add(course);

        return new ResponseEntity<>("Course Added Successfully", HttpStatus.CREATED);
    }
    @PutMapping("/{courseCode}")
    public ResponseEntity<String> updateCourse(
            @PathVariable int courseCode,
            @RequestBody Course updatedCourse) {

        for (Course course : courseList) {

            if (course.getCourseCode() == courseCode) {

                course.setSubjectName(updatedCourse.getSubjectName());
                course.setCredits(updatedCourse.getCredits());

                return new ResponseEntity<>(
                        "Course Updated Successfully",
                        HttpStatus.OK);
            }
        }

        return new ResponseEntity<>(
                "Course Not Found",
                HttpStatus.NOT_FOUND);
    }
    @DeleteMapping("/{courseCode}")
    public ResponseEntity<String> deleteCourse(
            @PathVariable int courseCode) {

        for (Course course : courseList) {

            if (course.getCourseCode() == courseCode) {

                courseList.remove(course);

                return new ResponseEntity<>(
                        "Course Deleted Successfully",
                        HttpStatus.OK);
            }
        }

        return new ResponseEntity<>(
                "Course Not Found",
                HttpStatus.NOT_FOUND);
    }
}