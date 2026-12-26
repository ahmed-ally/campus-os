package com.campusos.university.domain;

public class Course {
    // Fields
    private String id;
    private String name;
    private int creditHours;
    private int capacity;
    private String departmentId;

    // Constructor
    public Course(String id,String name,int creditHours,int capacity,String departmentId){
        if(isNotNullOrBlank(id)){
            this.id=id;
        }
        else throw new IllegalArgumentException("InValid ID");

        if(isNotNullOrBlank(name)){
            this.name=name;
        }
        else throw new IllegalArgumentException("InValid name");

        if(isNotNullOrBlank(departmentId)){
            this.departmentId=departmentId;
        }
        else throw new IllegalArgumentException("InValid departmentId");
        if(isPositive(creditHours)) this.creditHours=creditHours;
        else throw new IllegalArgumentException("Credit Hours Must be greater than Zero");
        if(isPositive(capacity)) this.capacity=capacity;
        else throw new IllegalArgumentException("Capacity Must be greater than Zero");
    }

    // Getters
    public String getId(){
        return this.id;
    }
    public String getName(){
        return this.name;
    }
    public int getCreditHours(){
        return this.creditHours;
    }
    public int getCapacity(){
        return this.capacity;
    }
    public String getDepartmentId(){
        return this.departmentId;
    }
    


    // Helper Functions 
    private boolean isNotNullOrBlank(String string){
        return string != null && !string.isBlank();
    }
    private boolean isPositive(int number){
        return number>0;
    }

}
