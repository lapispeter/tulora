/*
* File: Solution.java
* Author: Lapis Péter
* Copyright: 2026, Lapis Péter
* Group: Szoft II-E
* Date: 2026-03-10
* Github: https://github.com/lapispeter/
* Licenc: MIT
*/

package com.example;

import java.util.ArrayList;
import java.util.List;

public class Solution {
    public static void task01( List<Employee> empList) {
        List<String> varosList = new ArrayList<>();

        for(Employee emp : empList) {

            if(!varosList.contains(emp.getCity())) {
                varosList.add(emp.getCity());

            }
    
        }
        System.err.println("Első feladat ");
        System.out.println("");
        System.out.println("Ezekben a városokban találhatók dolgozók:");
        System.err.println("");

        for(String varos : varosList) {
        System.out.println(varos);
        }
       
     }

     public static void task02( List<Employee> empList) {

        
        System.err.println("Második feladat ");
        System.out.println("");
        List<String> varosList = new ArrayList<>();

        for(Employee emp : empList) {

            if(!varosList.contains(emp.getCity())) {
                varosList.add(emp.getCity());

            }
    
        }

        for(String varos : varosList) {

            int osszeg = 0;
             int db = 0;

            for(Employee emp : empList) {

                if(emp.getCity().equals(varos)) {
                     osszeg += emp.getSalary1();
                     db++;
                }

            }

        double atlag = (double) osszeg / db;

        System.out.printf("Város: %s, Átlag bér: %.2f Ft%n", varos, atlag);

        }

     }


}
    

