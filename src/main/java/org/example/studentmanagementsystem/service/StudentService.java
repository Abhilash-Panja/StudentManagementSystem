package org.example.studentmanagementsystem.service;

import org.example.studentmanagementsystem.entities.Student;
import org.example.studentmanagementsystem.repository.studentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    @Autowired
    private studentRepo studentRepo;

    public Student getStudentById(Integer studentId){
         Optional<Student> optionalStudentRepo = studentRepo.findById(studentId);
         if(!optionalStudentRepo.isEmpty()){
             return optionalStudentRepo.get();
         }else {
             System.out.println("Sorry No Record Found....");
             return null;
         }
    }

    public Student createStudent(Student student){
        return studentRepo.save(student);
    }

    public List<Student> getAllStudents(){
        Optional<List<Student>> optionalStudentList= Optional.of(studentRepo.findAll());
        return optionalStudentList.get();
    }

    public Student updateStudentDetails(Integer studentId,Student student){
        Optional<Student> optionalStudentRepo = studentRepo.findById(studentId);
        if(!optionalStudentRepo.isEmpty()){
            Student prevStudent=optionalStudentRepo.get();
            prevStudent.setCollegeName(student.getName());
            prevStudent.setEmail(student.getEmail());
            prevStudent.setName(student.getName());
            return  prevStudent;
        }else{
            return null;
        }
    }

    public Student updateStudentName(Integer studentId,String updatedName) {
        Optional<Student> optionalStudentRepo = studentRepo.findById(studentId);
        if(!optionalStudentRepo.isEmpty()){
            Student student=optionalStudentRepo.get();
            student.setName(updatedName);
            studentRepo.save(student);
            return student;
        }else{
            return null;
        }
    }

    public void deleteStudentById(Integer studentId){
        Optional<Student> optionalStudentRepo = studentRepo.findById(studentId);
        if(!optionalStudentRepo.isEmpty()){
            studentRepo.deleteById(studentId);
        }
    }

    public void deleteStudentALL(){
        studentRepo.deleteAll();
    }


}
