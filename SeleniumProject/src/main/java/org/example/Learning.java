package org.example;

import org.bouncycastle.jcajce.provider.symmetric.util.PBESecretKeyFactory;

import javax.xml.namespace.QName;

public class Learning {


    public static void main(String[] args) {

        System.out.println("Hello world");

        String meryem = "name";
        System.out.println("meryem");
        int age = 30;
        System.out.println(age);
        System.out.println("My name is " + meryem + " I am " + age + " years old");

         int yas = 20;
         if (yas<= 19){

             System.out.println("You are adult");

         } else {
             System.out.println(" You are child ");
         }

        for (int i = 0; i <= 5; i++) {
            System.out.println("Login page" + 0 );
            
        }

        for (int i = 0; i < 10; i++) {
            System.out.println(" page is test" + i);

        }
      car mycar= new car();
        mycar.color = "red";
        mycar.brand= "toyoto";
        mycar.speed= 45;

        System.out.println(mycar.color);
        System.out.println(mycar.brand);
        System.out.println(mycar.speed);
    }
  public static void tellHello(){
      System.out.println("Hello");


  }



}





