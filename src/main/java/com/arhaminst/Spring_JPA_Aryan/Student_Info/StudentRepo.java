package com.arhaminst.Spring_JPA_Aryan.Student_Info;

import org.springframework.data.repository.CrudRepository;

public interface StudentRepo extends CrudRepository<student,String>
{
    //  save(student)    for new record
    // save(student)   for update record
    // findByAll()    for view all
    // findById(PK)   for search record
    // delete(student)  for delete the record
}
