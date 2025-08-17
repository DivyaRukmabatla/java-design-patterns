package com.hyrTutorials;

public class Sum {
    public static void main(String[] args) {
        int sum =0;
        for(int i=0;i<=4;i++){
            sum = sum+i;

        }
        System.out.println(sum);
        //Covert integer to STring
        String s = "9";
        System.out.println(s+1);
        int a = Integer.valueOf(s);
        System.out.println(a+1);

    }
}
