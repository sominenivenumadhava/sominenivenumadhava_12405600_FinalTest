package FinNovaBank.com;
import java.util.*;
abstract class Person {
    private int personid;
    private String name;
    private String phoneNumber;

    public Person(int personid, String name, String phoneNumber){
        this.personid=personid;
        this.name=name;
        this.phoneNumber=phoneNumber;


    }

    public int getPersonid() {
        return personid;
    }

    public void setPersonid(int personid) {
        this.personid = personid;
    }

    public String getName(){
        return name;
    }

    public void setName(){
        this.name=name;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }

    public void setPhoneNumber(){
        this.phoneNumber=phoneNumber;
    }

    abstract void displayDetails();
}




