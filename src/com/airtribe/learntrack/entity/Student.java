package com.airtribe.learntrack.entity;

public class Student extends Person{
    private int batch;
    private boolean active;

    public Student(int id, String firstName, String lastName, String email, int batch){
        super(id, firstName, lastName, email);
        this.batch = batch;
        this.active = true; //true by default
    }

    public Student(int id, String firstName, String lastName, int batch){
        this(id,firstName,lastName,null,batch );
    }

    public int getBatch(){
        return batch;
    }
    public boolean isActive(){
        return active;
    }
//id need not or should not be changed elsewhere so no setId
//    public void setId(int id) {
//        this.id = id;
//    }

    public void setBatch(int batch){
        this.batch = batch;
    }
    public void setActive(boolean active){
        this.active = active;
    }
   // public void setEmail(String email){ this.email = email;}

    @Override
    public String getDisplayName() {
        return "Student name: " + super.getDisplayName();
    }
}
