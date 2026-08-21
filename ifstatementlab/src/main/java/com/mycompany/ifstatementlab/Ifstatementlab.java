/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ifstatementlab;
import java.util.Scanner;

/**
 *
 * @author dell
 */
public class Ifstatementlab {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        System.out.println("Problem1: Age Category Checker");
        Scanner input=new Scanner(System.in);
        int age= input.nextInt();
        if (age<10){
          System.out.println("minor moments");  
        } else if (age<=18){
            System.out.println("adult");
        }else{ 
            System.out.println("Senior Citizen");
        }
        //
        // Problem 2
        //
         System.out.println("Problem 2: Temperature Evaluator");
        double temperature = input.nextDouble();
         System.out.print("Enter temperature: ");
        if (temperature<0){
           System.out.println("Freezing point");  
        }else if (temperature <= 25){
            System.out.println("Normal Weather");
        }else{
            System.out.println("Hot Weather");
        }
        //
        // Problem 3
        //
        System.out.println("Problem 3: Simple Grade Evaluator");
        System.out.println("Enter your test score(out of 100)");
        int score = input.nextInt();
        if (score >= 90){
            System.out.println("wow galing");
        } else if (score>=75){
            System.out.println("pasado or pasmado");
        }else{
               System.out.println("yohooo bagsak");     
                    }
        //
        // Problem 4
        //
         System.out.println("Problem 4: circle Calculator");
        double radius = input.nextDouble();
        if (radius <=0){
            System.out.println("invalid radius");
        }else{ 
            double area = Math.PI* radius *radius;
            double circumference = 2 * Math.PI* radius;
            System.out.println("Area="+ area);
            System.out.println("circumference="+ circumference);
            
        }
        //
        // Problem 5
        //
          System.out.println("Problem 5: Odd or Even");
        int number= input.nextInt();
        if (number % 4 == 0){
            System.out.println(number +"is an even number");
        }else{
            System.out.println(number +"is an odd number");
        }
    }
}
