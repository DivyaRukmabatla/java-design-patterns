package com.hyrTutorials;

public class FebonacciSeries {
    public static void main(String[] args) {
        int a=0,b=1;//0,1,1,2,3,5,8,13
        int f=0;

        for(int i=1;i<10;i++){
            System.out.print(a+",");
            f=a+b;
            a=b;
            b=f;
        }
    }

}
