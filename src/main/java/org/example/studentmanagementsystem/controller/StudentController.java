package org.example.studentmanagementsystem.controller;

import org.example.studentmanagementsystem.entities.Student;
import org.example.studentmanagementsystem.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/{studentId}")
    public ResponseEntity<Student> getStudentByIdAPI(@PathVariable Integer studentId){
        Student student = studentService.getStudentById(studentId);
        if(student!=null){
            return new ResponseEntity(student, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAllStudentByIdAPI(){
        List<Student> studentList= studentService.getAllStudents();
        return ResponseEntity.ok(studentList);
    }

    @PostMapping
    public ResponseEntity<Student> createStudentAPI(@RequestBody Student student){
           studentService.createStudent(student);
           return new ResponseEntity<>(student,HttpStatus.CREATED);
    }
    @PutMapping("/{studentId}")
    public ResponseEntity<Student> updateStudentAPI(@PathVariable Integer studentId,
                                                    @RequestBody Student student){
        Student student1=studentService.updateStudentDetails(studentId,student);
        if(student1==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(student1,HttpStatus.OK);
    }
    @PatchMapping("/{studentId}")
    public ResponseEntity<Student> updateStudentNameAPI(@PathVariable Integer studentId,
                                                     @RequestParam String studentName){
        Student student=studentService.updateStudentName(studentId,studentName);
        if(student!=null){
            student.setName(studentName);
            return new ResponseEntity(student, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }

    @DeleteMapping("/{studentId}")
    public ResponseEntity<Student> deleteStudentByIdAPI(@PathVariable Integer studentId){
        Student student=studentService.getStudentById(studentId);
        if(student!=null){
            studentService.deleteStudentById(studentId);
            return new ResponseEntity(HttpStatus.NO_CONTENT);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @DeleteMapping
    public ResponseEntity<Student> deleteAllStudentAPI(){
        studentService.deleteStudentALL();
        return new ResponseEntity(HttpStatus.NO_CONTENT);
    }

}
