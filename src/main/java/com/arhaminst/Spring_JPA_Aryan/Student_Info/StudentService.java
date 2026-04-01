package com.arhaminst.Spring_JPA_Aryan.Student_Info;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class StudentService
{
    @Autowired
    StudentRepo studentRepo;

    public String addStudent(student studentobj)
    {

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

    public String delete(student studentobj){

        studentRepo.delete(studentobj);
        return "Record deleted successfully";

    }

    public Optional<student> search(student studentobj){

       return  studentRepo.findById(studentobj.getRollno());
    }

}
