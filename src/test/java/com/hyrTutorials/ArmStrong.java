package com.hyrTutorials;

import java.util.Scanner;

public class ArmStrong {
    public static void main(String[] args) {
        //153---1*1*1+5*5*5+3*3*3
        Scanner sc = new Scanner(System.in);
        int originialInt = sc.nextInt();
        int num = originialInt;
        int cubeNumber =0;
        while(num!=0){
            int reminder=num%10;
            cubeNumber = cubeNumber+reminder*reminder*reminder;
            num=num/10;
        }
        System.out.println(cubeNumber);
        if(originialInt==cubeNumber){
            System.out.println(originialInt+"is armstrong number");
        }else{
            System.out.println(originialInt+"is not arm strong");
        }
    }



}
