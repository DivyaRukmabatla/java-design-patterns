package com.hyrTutorials;

import java.util.Scanner;

public class FirstOccurance {
    public static void main(String[] args) {
        int[] a = {1,2,3,5,4,5,5,7};
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter any number:");
        int num = sc.nextInt();
        sc.close();
        boolean isFound = false;
        for(int i=0;i<a.length;i++){
            if(num==a[i]){
                System.out.println("Thegiven numner is"+num+"is available in "+i);
                isFound = true;
                break;
            }
        }
        if(!isFound){
            System.out.println("The given numner is "+num+"is not available");
        }

    }


}
