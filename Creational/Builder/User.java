package Creational.Builder;

import java.security.InvalidParameterException;

public class User{
    private final String name;
    private final int id;
    private final int age;
    private final String phone;
    private final String country;
    private final String gender;
    private final boolean isAdmin; 
    private User(Builder builder){
        this.age = builder.age;
        this.name = builder.name;
        this.id = builder.id;
        this.phone = builder.phone;
        this.country = builder.country;
        this.gender = builder.gender;
        this.isAdmin = builder.isAdmin;
    }

    public static class Builder{
        private final String name;
        private final int id;
        private int age;
        private String phone;
        private String country;
        private String gender;
        private boolean isAdmin = false; 

        public Builder(int id, String name){
            this.name = name;
            this.id = id;
        }
        public Builder age(int age){
            this.age = age;
            return this;
        }
        public Builder phone(String phone){
            this.phone = phone;
            return this;
        }
        public Builder country(String country){
            this.country = country;
            return this;
        }
        public Builder gender(String gender){
            this.gender = gender;
            return this;
        }
        public Builder isAdmin(boolean isAdmin){
            this.isAdmin = isAdmin;
            return this;
        }

        public User build(){
            if(age<0||age>150){
                throw new InvalidParameterException();
            }
            if(phone!=null && phone.length()>10){
                throw new InvalidParameterException();
            }
            return new User(this);
        }
    }
    public int getAge(){
        return this.age;
    }
    public String getCountry(){
        return this.country;
    }
    public boolean isAdmin(){
        return this.isAdmin;
    }
    public String getPhone(){
        return this.phone;
    }
    public String getName(){
        return this.name;
    }
    public int getId(){
        return this.id;
    }
    public String getGender(){
        return this.gender;
    }
}