package com.mapping.mapping1to1.studententity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "address")
public class Address {

    @Id
    @Column(name = "address_id")
    private int addressId;
    @Column(name = "door_number")
    private int doorNumber;
    @Column(name = "street")
    private String street;
    private String area;
    private  int pinCode;

    public Address()
    {
    }

    public Address(int addressId, int doorNumber, String street, String area, int pinCode) {
        this.addressId = addressId;
        this.doorNumber = doorNumber;
        this.street = street;
        this.area = area;
        this.pinCode = pinCode;
    }

    public int getAddressId() {
        return addressId;
    }

    public void setAddressId(int addressId) {
        this.addressId = addressId;
    }

    public int getDoorNumber() {
        return doorNumber;
    }

    public void setDoorNumber(int doorNumber) {
        this.doorNumber = doorNumber;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public int getPinCode() {
        return pinCode;
    }

    public void setPinCode(int pinCode) {
        this.pinCode = pinCode;
    }

}
