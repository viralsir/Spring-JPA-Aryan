package com.arhaminst.Spring_JPA_Aryan.Student_Info;

import com.arhaminst.Spring_JPA_Aryan.Standard_info.StandardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class StudentService
{
    @Autowired
    StudentRepo studentRepo;

    @Autowired
    StandardService standardService;

    final  private int PASSING_MARKS=35;

    public String addStudent(student studentobj,int std)
    {

        studentobj.setTotal(studentobj.getMaths()+studentobj.getScience());
        studentobj.setStandard(standardService.getStdByID(std));
        studentRepo.save(studentobj);
        return "Record inserted successfully";
    }

    public String updateStudent(student studentobj)
    {
        studentRepo.save(studentobj);
        return "Record updated Successfully";
    }

    public ArrayList<student> viewall()
    {
         ArrayList<student> studentlist=new ArrayList<>();
         for(student studentobj:studentRepo.findAll())
         {
              studentlist.add(studentobj);
         }

         return studentlist;
    }

    public ArrayList<student> getStudentsByStd(int std){
        return studentRepo.findByStandardStd(std);
    }


    public String delete(student studentobj){

        studentRepo.delete(studentobj);
        return "Record deleted successfully";

    }

    public Optional<student> search(student studentobj){

       return  studentRepo.findById(studentobj.getRollno());
    }

    public ArrayList<student> FindbyName(String name){

         return studentRepo.findByName(name);
    }

    public ArrayList<student> findByNameContaing(String criteria){
        return studentRepo.findByNameContaining(criteria);
    }

    public ArrayList<student> findByMathsGreaterThan(int criteria){

        return studentRepo.findByMathsGreaterThan(criteria);
    }

    public ArrayList<student> FindPassStudents(){

        return studentRepo.findByMathsGreaterThanAndScienceGreaterThan(PASSING_MARKS,PASSING_MARKS);
    }
    public ArrayList<student> FindFailStudents(){
        return studentRepo.findByMathsLessThanOrScienceLessThan(PASSING_MARKS,PASSING_MARKS);
    }
    public ArrayList<student> Top3MathsStudent(){
        return studentRepo.findTop3ByOrderByMathsDesc();
    }

    public ArrayList<student> sortName()
    {
        return studentRepo.findByOrderByName();
    }

}
