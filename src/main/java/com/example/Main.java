/*
* File: Main.java
* Author: Lapis Péter
* Copyright: 2026, Lapis Péter
* Group: Szoft II-E
* Date: 2026-03-10
* Github: https://github.com/lapispeter/
* Licenc: MIT
*/

package com.example;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("Dolgozók feldolgozása...");
        System.out.println("");
        List<Employee> empList = Storage.readFile();
        Solution.task01(empList);
        System.out.println("");
        System.out.println("");
        Solution.task02(empList);
       
    }
}