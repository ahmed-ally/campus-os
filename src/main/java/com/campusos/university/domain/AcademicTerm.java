package com.campusos.university.domain;
import java.time.LocalDate;

import com.campusos.common.validation.ValidationUtils;


public class AcademicTerm {
    // Fields
    private final String id;
    private final String name;
    private final LocalDate startDate;
    private final LocalDate endDate;



    // Constructor
    public AcademicTerm(String id, String name, LocalDate startDate, LocalDate endDate){
        if(!ValidationUtils.isNotNullOrBlank(id)){
            throw new IllegalArgumentException("In Valid ID");
        }
        this.id=id;
            
            if(!ValidationUtils.isNotNullOrBlank(name)){
                throw new IllegalArgumentException("In Valid Name");
            }
            this.name=name;

            if(startDate==null){
                throw new IllegalArgumentException("Invalid Date");
            }
            this.startDate=startDate;
        
            if(endDate==null || endDate.isBefore(startDate)){
                throw new IllegalArgumentException("Invalid Date");
            }
            this.endDate=endDate;
            
    }

    // Getters
    public String getId(){
        return this.id;
    }
    public String getName(){
        return this.name;
    }
    public LocalDate getStartDate(){
        return this.startDate;
    }
    public LocalDate getEndDate(){
        return this.endDate;
    }
}
