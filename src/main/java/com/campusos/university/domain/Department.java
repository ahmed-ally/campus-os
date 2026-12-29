package com.campusos.university.domain;

import com.campusos.common.validation.ValidationUtils;

public class Department {
    // Fields
    private String id;
    private String name;



    // Constructor
    public Department(String id,String name){
        if(ValidationUtils.isNotNullOrBlank(id)){
            this.id=id;
        }
        else{
            throw new IllegalArgumentException("In Valid ID");
        }
        if(ValidationUtils.isNotNullOrBlank(name)){
            this.name=name;
        }
        else{
            throw new IllegalArgumentException("In Valid Name");
        }

        
    }

    // Getters
    public String getId(){
        return this.id;
    }
    public String getName(){
        return this.name;
    }


    
}
