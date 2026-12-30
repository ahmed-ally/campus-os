package com.campusos.university.domain;

import com.campusos.common.validation.ValidationUtils;

public class Department {
    // Fields
    private String id;
    private String name;



    // Constructor
    public Department(String id,String name){
        if(!ValidationUtils.isNotNullOrBlank(id)){
            throw new IllegalArgumentException("In Valid ID");
        }
        this.id=id;
        
        
        if(!ValidationUtils.isNotNullOrBlank(name)){
            throw new IllegalArgumentException("In Valid Name");
        }
        this.name=name;
    }

    // Getters
    public String getId(){
        return this.id;
    }
    public String getName(){
        return this.name;
    }


    
}
