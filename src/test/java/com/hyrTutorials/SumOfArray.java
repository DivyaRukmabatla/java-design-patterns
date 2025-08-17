package com.hyrTutorials;

public class SumOfArray {
    public static void main(String[] args) {
        int[]a = {3,5,2,4};
        int sum=0;
        for(int aa:a){
            //sum= sum+aa;
            if(aa%2==0){
                System.out.println("Enter Even numbers:");
                System.out.println(aa);

            }
            //System.out.println();
            else{
                System.out.println("Enter Odd numbers:");
                System.out.println(aa);
            }
        }
        //System.out.println(sum);
    }

}
