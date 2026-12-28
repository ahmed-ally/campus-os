package com.campusos.university.domain;
import java.time.LocalDate;


public class AcademicTerm {
    // Fields
    private final String id;
    private final String name;
    private final LocalDate startDate;
    private final LocalDate endDate;



    // Constructor
    public AcademicTerm(String id, String name, LocalDate startDate, LocalDate endDate){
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
            if(startDate!=null){
                this.startDate=startDate;
            }
            else{
                throw new IllegalArgumentException("Invalid Date");
            }
            if(endDate!=null&&!endDate.isBefore(startDate)){
                this.endDate=endDate;
            }
            else{
                throw new IllegalArgumentException("Invalid Date");
            }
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


    //Helper Functions
    private boolean isNotNullOrBlank(String string){
        return string != null && !string.isBlank();
}




}
