package com.hyrTutorials;

import java.util.Scanner;

public class EvenOddCount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num =  sc.nextInt();
        int evenDigit =0;
        int oddDigit = 0;
        while(num>0){
            int reminder= num%10;
            if(reminder%2==0){
               evenDigit++;
            }else{
                oddDigit++;
            }
            num=num/10;
        }
        System.out.println("Evendigit"+evenDigit);
        System.out.println("Odddigit"+oddDigit);
    }
}
