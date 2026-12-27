package com.campusos.university.domain;
public class Student {
    // Fields
private String id;
private String fullName;
private String email;
private double gpa;

private static final String EMAIL_REGEX =
        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";


// Constructor
public Student(String id , String fullName , String email , double gpa){
    if(isNotNullOrBlank(id)){
        this.id = id;
    }
    else throw new IllegalArgumentException("InValid ID");

    if(isNotNullOrBlank(fullName)){
        this.fullName = fullName;
    }
    else throw new IllegalArgumentException("InValid Name");

    
        if(isValidEmail(email)){
            this.email = email;
    }
    else{
            throw new IllegalArgumentException("InValid Email"); 
    }
    if (isValidGpa(gpa)) this.gpa = gpa;
    else throw new IllegalArgumentException("GPA Should Be between 0 and 4.0"); 
}





// Getters
public String getId(){
    return this.id;
}
public String getFullName(){
    return this.fullName;
}
public String getEmail(){
    return this.email;
}
public double getGpa(){
    return this.gpa;
}




// Setters
public void updateEmail(String email){
   if(isValidEmail(email)){
    this.email = email;
   }
   else throw new IllegalArgumentException("Invalid Email");
}


protected void updateGpa(double gpa){
    if (isValidGpa(gpa)) this.gpa = gpa;
    else throw new IllegalArgumentException("GPA Should Be between 0 and 4.0"); 
}

// Helper Functions 
private boolean isValidEmail(String email) {
    return email != null && email.matches(EMAIL_REGEX);
}

private boolean isValidGpa(double gpa){
    return (gpa<=4.0 && gpa>=0.0);
}

private boolean isNotNullOrBlank(String string){
  return string != null && !string.isBlank();
}


// @Override
//  public String toString() {
//     // return "The Student Name is ";
// }
}