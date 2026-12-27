package com.campusos.university.domain;

public class Department {
    // Fields
    private String id;
    private String name;



    // Constructor
    public Department(String id,String name){
        if(isNotNullOrBlank(id)){
            this.id=id;
        }
        else{
            throw new IllegalArgumentException("In Valid ID");
        }
        if(isNotNullOrBlank(name)){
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


    // Helper Functions
    private boolean isNotNullOrBlank(String string){
        return string != null && !string.isBlank();
    }
}
