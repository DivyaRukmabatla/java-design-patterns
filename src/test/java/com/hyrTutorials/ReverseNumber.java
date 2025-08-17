package com.hyrTutorials;

public class ReverseNumber {
    public static void main(String[] args) {
        int num=1234,revnumber=0;
        while(num>0){
            int reminder = num%10;//1234%10==4
            revnumber=revnumber*10+reminder;//0+4
            num=num/10;
        }
    }

}
