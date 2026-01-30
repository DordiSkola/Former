/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oblik;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author dorla01
 */
public class Main {
public static void main(String[] args) {
    Scanner input = new Scanner (System.in);
    ArrayList<Form> arejlistForm = new ArrayList<>();
    int bas, höjd, radie, xPos, yPos;
    boolean fylld=true;
    int val;
    do{
       System.out.println("Meny");
       System.out.println("1. Skriv ut listan ");
       System.out.println("2. Rektangel");
       System.out.println("3. Triangel");
       System.out.println("4. Cirkel");
       System.out.println("0. Avsluta");
       System.out.println("val: ");
       val = input.nextInt();
       
       switch (val){
           case 0 -> {
               System.out.println("Programmet avslutad");
               break;
           }
               
           case 1->{
               for(int i=0; i < arejlistForm.size(); i++){
                   System.out.println(arejlistForm.get(i).WhatAmI()+"Area: "+arejlistForm.get(i).getArea());
               }
           }
               
           case 2 -> {
               System.out.println("Skriv x värdet: ");
               xPos = input.nextInt();
               System.out.println("Skriv y värdet: ");
               yPos = input.nextInt();
               System.out.println("Skriv basen: ");
               bas = input.nextInt();
               System.out.println("Skriv höjden: ");
               höjd = input.nextInt();
               Rektangel rekt = new Rektangel (xPos, yPos, bas, höjd);
               arejlistForm.add(rekt);
               break;
        }
               
           case 3 -> {
               System.out.println("Skriv x värdet: ");
               xPos = input.nextInt();
               System.out.println("Skriv y värdet: ");
               yPos = input.nextInt();
               System.out.println("Skriv basen: ");
               bas = input.nextInt();
               System.out.println("Skriv höjden: ");
               höjd = input.nextInt();
               Triangel tria = new Triangel (xPos, yPos, bas, höjd);
               arejlistForm.add(tria);
               break;
        }
               
           case 4 -> {
               System.out.println("Skriv x värdet: ");
               xPos = input.nextInt();
               System.out.println("Skriv y värdet: ");
               yPos = input.nextInt();
               System.out.println("Skriv radien: ");
               radie = input.nextInt();
               Cirkel cirk = new Cirkel (xPos, yPos, radie);
               arejlistForm.add(cirk);
               break;
        }
       }
    } 
    while(val!=0);
}
}