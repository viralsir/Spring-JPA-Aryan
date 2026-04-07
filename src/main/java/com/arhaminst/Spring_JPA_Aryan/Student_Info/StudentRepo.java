package com.arhaminst.Spring_JPA_Aryan.Student_Info;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;

@Repository
public interface StudentRepo extends JpaRepository<student,String>
{
    //  save(student)    for new record
    //  save(student)   for update record
    //  findByAll()    for view all
    //  findById(PK)   for search record
    //  delete(student)  for delete the record
    ArrayList<student> findByName(String name);
    ArrayList<student> findByOrderByName();
    ArrayList<student> findByNameContaining(String criteria);
    ArrayList<student> findByMathsGreaterThan(int criteria);
    ArrayList<student> findByMathsGreaterThanAndScienceGreaterThan(int maths_passing_marks,int science_passing_marks);
    ArrayList<student> findByMathsLessThanOrScienceLessThan(int maths_passing_marks,int science_passing_marks);
    ArrayList<student> findTop3ByOrderByMathsDesc();
    ArrayList<student> findByStandardStd(int std);

}
