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

     @PostMapping("/std/{std}")
     public String newStudent(@RequestBody student studentobj,@PathVariable("std") int std)
     {

          return studentService.addStudent(studentobj,std);
     }

     @GetMapping("/std/{std}")
     public ArrayList<student> viewStudentsByStd(@PathVariable("std")int std){
         return studentService.getStudentsByStd(std);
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

      @GetMapping("/search/name")
      public ArrayList<student> searchByName(@RequestParam("name") String name)
      {
          return studentService.FindbyName(name);
      }

      @GetMapping("/search/name/contains")
     public ArrayList<student> searchByNameContaining(@RequestParam("criteria") String criteria)
      {
          return studentService.findByNameContaing(criteria);
      }

       @GetMapping("/search/maths")
      public ArrayList<student> searchByMathsGreaterThan(@RequestParam("criteria")int criteria){
         return studentService.findByMathsGreaterThan(criteria);
       }

       @GetMapping("/pass")
       public ArrayList<student> viewPassStudents()
       {
           return studentService.FindPassStudents();
       }

       @GetMapping("/fail")
       public ArrayList<student> viewFailStudents(){
         return studentService.FindFailStudents();
       }

       @GetMapping("/maths/top3")
       public ArrayList<student> top3MathsStudents(){
         return studentService.Top3MathsStudent();
       }

       @GetMapping("/sort/name")
       public ArrayList<student> sortByName(){
         return studentService.sortName();
       }

}
