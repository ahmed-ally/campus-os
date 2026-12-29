    package com.campusos.university.domain;

import com.campusos.common.validation.ValidationUtils;

public class Professor {
        // Fields
        private String id;
        private String name;
        private String email;
        private String departmentId;


        

        // Constructors
        public Professor(String id,String name, String email , String departmentId){
            if(!ValidationUtils.isNotNullOrBlank(id)){
                throw new IllegalArgumentException("In Valid ID");
            }
            this.id=id;

            if(!ValidationUtils.isNotNullOrBlank(name)){
                throw new IllegalArgumentException("In Valid Name");
            }
            this.name=name;


            if(!ValidationUtils.isNotNullOrBlank(departmentId)){
                throw new IllegalArgumentException("In Valid departmentId");
            }
            this.departmentId=departmentId;

            if(!ValidationUtils.isValidEmail(email)){
                throw new IllegalArgumentException("InValid Email"); 
            }
            this.email = email;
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
            if(!ValidationUtils.isValidEmail(email)){
                throw new IllegalArgumentException("Invalid Email");
            }
            this.email = email;
        }

        


    }
