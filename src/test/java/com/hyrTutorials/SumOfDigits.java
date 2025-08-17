package com.hyrTutorials;

import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();//1432
        int sum =0;
        String rev = "";
        while(num!=0){
            int reminder = num%10;//reminder
            sum = sum+reminder;
            rev = rev+reminder;
            num = num/10;//Coefficient
        }
        System.out.println(sum);
        System.out.println(rev);
    }
}
