package com.arhaminst.Spring_JPA_Aryan.Standard_info;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class StandardService
{
    @Autowired
    StandardRepo standardRepo;

    public String addStandard(Standard standard){

        standardRepo.save(standard);
        return "Standard inserted Successfully";

    }
    public String updateStandard(Standard standard){

        standardRepo.save(standard);
        return "Standard updated Successfully";

    }

    public ArrayList<Standard> viewAllStandard(){

        ArrayList<Standard> standardslist=new ArrayList<>();
        for(Standard standard:standardRepo.findAll()){
            standardslist.add(standard);
        }
        return standardslist;
    }

     public Standard getStdByID(int std){


        return standardRepo.findByStd(std);
     }

}
