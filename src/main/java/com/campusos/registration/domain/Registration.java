package com.campusos.registration.domain;

import java.time.LocalDate;

import com.campusos.common.validation.ValidationUtils;

public class Registration {
    private final String id;
    private final String studentId;
    private final String courseId;
    private final String academicTermId;
    private RegistrationStatus status;
    private final LocalDate registrationDate;



    // Constructor
    public Registration(String id, String studentId, String courseId, String academicTermId, LocalDate registrationDate){
        
        if(!ValidationUtils.isNotNullOrBlank(id)){
            throw new IllegalArgumentException("In Valid ID");
        }
        this.id=id;
        
        if(!ValidationUtils.isNotNullOrBlank(studentId)){
            throw new IllegalArgumentException("In Valid studentId");
        }
        this.studentId=studentId;

    
        if(!ValidationUtils.isNotNullOrBlank(courseId)){
            throw new IllegalArgumentException("In Valid courseId");
        }
        this.courseId=courseId;

    
        if(!ValidationUtils.isNotNullOrBlank(academicTermId)){
            throw new IllegalArgumentException("In Valid academicTermId");
        }
        this.academicTermId=academicTermId;
        
        if(registrationDate==null){
            throw new IllegalArgumentException("Invalid Date");
        }
        this.registrationDate=registrationDate;
        this.status=RegistrationStatus.REGISTERED;
    }


    // Getters
    public String getId(){
        return this.id;
    }
    public String getStudentId(){
        return this.studentId;
    }
    public String getCourseId(){
        return this.courseId;
    }
    public String getAcademicTermId(){
        return this.academicTermId;
    }
    public RegistrationStatus getStatus(){
        return this.status;
    }
    public LocalDate getRegistrationDate() {
        return this.registrationDate;
    }



    // Methods
    public void drop(){
        if(this.status==RegistrationStatus.DROPPED){
            throw new IllegalStateException("Registration is already dropped");
        }
        this.status=RegistrationStatus.DROPPED;
    }
    
}
