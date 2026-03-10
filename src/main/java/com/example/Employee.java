/*
* File: Employee.java
* Author: Lapis Péter
* Copyright: 2026, Lapis Péter
* Group: Szoft II-E
* Date: 2026-03-10
* Github: https://github.com/lapispeter/
* Licenc: MIT
*/

package com.example;

import java.time.LocalDate;

public class Employee {
    private String name1;
    private String name2;
    private String city;
    private String address;
    private LocalDate birth;
    private Integer salary1;
    private Integer salary2;
    
    public Employee() {
    }

    public Employee(String name1, String name2, String city, String address, LocalDate birth, Integer salary1,
            Integer salary2) {
        this.name1 = name1;
        this.name2 = name2;
        this.city = city;
        this.address = address;
        this.birth = birth;
        this.salary1 = salary1;
        this.salary2 = salary2;
    }

    public String getName1() {
        return name1;
    }

    public void setName1(String name1) {
        this.name1 = name1;
    }

    public String getName2() {
        return name2;
    }

    public void setName2(String name2) {
        this.name2 = name2;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public LocalDate getBirth() {
        return birth;
    }

    public void setBirth(LocalDate birth) {
        this.birth = birth;
    }

    public Integer getSalary1() {
        return salary1;
    }

    public void setSalary1(Integer salary1) {
        this.salary1 = salary1;
    }

    public Integer getSalary2() {
        return salary2;
    }

    public void setSalary2(Integer salary2) {
        this.salary2 = salary2;
    }

    
}
