package com.arhaminst.Spring_JPA_Aryan.Standard_info;

import com.arhaminst.Spring_JPA_Aryan.Student_Info.student;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;

@Entity
public class Standard
{

     @Id
     int  std;
     String remarks;

//     @OneToMany
//     ArrayList<student> students;

    public Standard() {
    }

    public int getStd() {
        return std;
    }

    public void setStd(int std) {
        this.std = std;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public Standard(int std, String remarks) {
        this.std = std;
        this.remarks = remarks;
    }
}
