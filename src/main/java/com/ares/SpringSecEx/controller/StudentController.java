package com.ares.SpringSecEx.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ares.SpringSecEx.model.Student;

/**
 * StudentController
 */
@RestController
public class StudentController {

  private List<Student> students = new ArrayList<>(List.of(
      new Student("Juan", 20, "M"),
      new Student("Maria", 22, "F"),
      new Student("Pedro", 21, "M")));

  @GetMapping("/students")
  public List<Student> getStudents() {
    return students;
  }
}
