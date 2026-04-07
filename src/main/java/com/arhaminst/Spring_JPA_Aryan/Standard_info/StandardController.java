package com.arhaminst.Spring_JPA_Aryan.Standard_info;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/standard")
public class StandardController
{
    @Autowired
    StandardService standardService;

    @PostMapping
    public String addStandard(@RequestBody Standard standard){
        return standardService.addStandard(standard);
    }

    @GetMapping
    public ArrayList viewAllStandard(){
        return standardService.viewAllStandard();
    }
}
