package com.mapping.mapping1to1.studententity;

import jakarta.persistence.*;

import static jakarta.persistence.CascadeType.*;

@Entity
@Table(name =  "student_table")
public class StudentEntity {

    @Id
    @Column(name = "roll_number")
    private int RollNumber;
    @Column(name = "name")
    private String Name;
    private  String dept;
    private String gender;

    @OneToOne(cascade = ALL)
    @JoinColumn(name = "address_id")
    private Address address;

    public StudentEntity()
    {

    }

    public StudentEntity(int rollNumber, String name, String dept, String gender, Address address) {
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
