    package com.campusos.university.domain;

    public class Professor {
        // Fields
        private String id;
        private String name;
        private String email;
        private String departmentId;


        private static final String EMAIL_REGEX =
            "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

        // Constructors
        public Professor(String id,String name, String email , String departmentId){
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


            if(isNotNullOrBlank(departmentId)){
                this.departmentId=departmentId;
            }
            else{
                throw new IllegalArgumentException("In Valid departmentId");
            }

            if(isValidEmail(email)){
            this.email = email;
            }
            else{
                    throw new IllegalArgumentException("InValid Email"); 
            }
        }





        // Getters
        public String getId(){
            return this.id;
        }
        public String getName(){
            return this.name;
        }
        public String getEmail(){
            return this.email;
        }
        public String getDepartmentId(){
            return this.departmentId;
        }

        // Setters
        public void updateEmail(String email){
            if(isValidEmail(email)){
                this.email = email;
            }
            else throw new IllegalArgumentException("Invalid Email");
        }

        // Helper Functions
        private boolean isNotNullOrBlank(String string){
            return string != null && !string.isBlank();
        }
        private boolean isValidEmail(String email) {
            return email != null && email.matches(EMAIL_REGEX);
        }


    }
