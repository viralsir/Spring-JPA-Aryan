package com.arhaminst.Spring_JPA_Aryan.Student_Info;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Optional;

@RestController
@RequestMapping("/student")
public class StudentController
{
    @Autowired
    StudentService studentService;

     @PostMapping
     public String newStudent(@RequestBody student studentobj)
     {
          return studentService.addStudent(studentobj);
     }

     @GetMapping
     public ArrayList<student> viewall()
     {
         return studentService.viewall();
     }

     @PutMapping
     public String updateStudent(@RequestBody student studentobj)
     {
         return studentService.updateStudent(studentobj);
     }


     @DeleteMapping
     public String deleteStudent(@RequestBody student studentobj){

         return studentService.delete(studentobj);
     }

      @GetMapping("/search")
     public Optional<student> searchStudent(@RequestBody student studentobj){

         return  studentService.search(studentobj);
      }

}
