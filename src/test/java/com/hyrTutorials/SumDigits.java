package com.hyrTutorials;

import java.util.Scanner;

public class SumDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int sumOfdigits = 0;
        while(num>0){
            int reminder = num%10;
            sumOfdigits=sumOfdigits+reminder;
            num=num/10;
        }
        System.out.println("no of digits"+sumOfdigits);
    }
}
