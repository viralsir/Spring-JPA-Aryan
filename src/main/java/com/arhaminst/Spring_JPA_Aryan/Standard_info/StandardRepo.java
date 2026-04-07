package com.arhaminst.Spring_JPA_Aryan.Standard_info;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StandardRepo extends JpaRepository<Standard,Integer>
{
     public Standard findByStd(int std);
}
