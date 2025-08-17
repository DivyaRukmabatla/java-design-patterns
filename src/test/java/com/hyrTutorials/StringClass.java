package com.hyrTutorials;
import  java.lang.*;
public class StringClass {

    public static void main(String[] args) {
//        String s1 = "Divya";
//        String emailID = "testautomation0206@gmail.com";
//        System.out.println(s1  + emailID);
//        //Below String which is created through object is stored is heap memory
//        String s2 = new String("Divya");
//        String s4 = new String("Divya");
//        //Below String is stored in string pool
//        String s3 = "Divya";
//        System.out.println(s1==s2);
//        System.out.println(s1==s3);
//        System.out.println(s2==s4);
//        //When we compare Strings with == it will compare addresses in heap memory for each object memory will be created seperatly so s2 is not equals s4
//        System.out.println(s1.equals(s2));
//        String a1 = "DIVYA";
//        String a2 = "divya";
//        System.out.println("*********"+a1.equals(a2));

        //0,1,1,2,3,5,8,13,21,34
        int f1=0,f2=1;
        int sum;
        for(int i=1;i<=10;i++){
            System.out.println(f1);
            sum = f1+f2;
            f1=f2;
            f2= sum;

        }




    }
}
