package com.mapping.mapping1to1.pojo;

import com.mapping.mapping1to1.studententity.Address;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

public class StudentPojo {
    @NotBlank
    private int RollNumber;
    @NotBlank
    private String Name;
    @NotBlank
    private  String dept;
    private String gender;
    private Address address;

    public StudentPojo() {
    }

    public StudentPojo(int rollNumber, String name, String dept, String gender, Address address) {
        RollNumber = rollNumber;
        Name = name;
        this.dept = dept;
        this.gender = gender;
        this.address = address;
    }

    public int getRollNumber() {
        return RollNumber;
    }

    public void setRollNumber(int rollNumber) {
        RollNumber = rollNumber;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }
}
