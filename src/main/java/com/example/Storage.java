/*
* File: Storage.java
* Author: Lapis Péter
* Copyright: 2026, Lapis Péter
* Group: Szoft II-E
* Date: 2026-03-10
* Github: https://github.com/lapispeter/
* Licenc: MIT
*/

package com.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Storage {
    public static List<Employee> readFile(){
            try {
                return tryReadFile();
                
            } catch (FileNotFoundException e) {
                System.err.println("Hiba! a File nem található");
                System.err.println(e.getMessage());
                return null;
            }
        }
    public static List<Employee> tryReadFile() throws FileNotFoundException {
        List<Employee> empList = new ArrayList<>();

        File file = new File("tulorabt.txt");
        Scanner sc = new Scanner(file);

        while(sc.hasNextLine()) {
            String line = sc.nextLine();
            String[] lineArray = line.split(":");
            
            Employee emp = new Employee();
            emp.setName1(lineArray[0]);
            emp.setName2(lineArray[1]);
            emp.setCity(lineArray[2]);
            emp.setAddress(lineArray[3]);

            String[] birthArray = lineArray[4].split("-"); //itt a dátumot daraboljuk fel külön, mert néhány helyen nemm jó a dátum
            Integer year=Integer.parseInt(birthArray[0]);
            Integer month=Integer.parseInt(birthArray[1]);
            Integer day=Integer.parseInt(birthArray[2]);
            
            emp.setBirth(LocalDate.of(year, month, day));

            emp.setSalary1(Integer.parseInt(lineArray[5]));
            emp.setSalary2(Integer.parseInt(lineArray[6]));
            empList.add(emp);
        }

        sc.close();
        return empList;
    }
}
