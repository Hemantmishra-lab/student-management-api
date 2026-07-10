package org.hemantmishra.jpacrudproject.controller;

import org.hemantmishra.jpacrudproject.model.Student;
import org.hemantmishra.jpacrudproject.service.StudentService;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    private final StudentService studentService;
    StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        Student createdStudent = studentService.createStudent(student);
        return ResponseEntity.status(HttpStatusCode.valueOf(201)).body(createdStudent);
    }

   @GetMapping("/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id){
        Student student = studentService.getStudent(id);
        if(student == null){
            return ResponseEntity.status(404).build();
        }
        return ResponseEntity.ok(student);
   }

   @PutMapping("/{id}")
    public ResponseEntity<Student> updatedStudent(@PathVariable Long id,@RequestBody Student updateDetails){
        Student updatedStudent = studentService.updateStudent(id,updateDetails);
        return ResponseEntity.status(200).body(updatedStudent);
   }

   @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id){
        boolean isDelted = studentService.deleteStudent(id);
        if(!isDelted){
            return ResponseEntity.status(404).build();
        }
        return ResponseEntity.status(204).build();
   }
}