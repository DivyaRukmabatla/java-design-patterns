package com.hyrTutorials;

public class ForEach {
    public static void main(String[] args) {
        int[] arr = {1,6,7,8,19,30};
        int sum = 0;
        for(int value:arr){
            System.out.println(value);
            sum+=value;

        }
        System.out.println("sum "+sum);
        System.out.println("average "+sum/arr.length);
        int[][] arr1 ={{1,2,3},
                {4,5,6},
                {7,8,9}};
        int sum1 =0;
        int noOfElements = 0;
        for(int[] singledimensionalarray:arr1){
            for (int value : singledimensionalarray){
                System.out.println(value);
                sum+=value;
                noOfElements++;
            }

        }
        System.out.println("sum1"+sum1);
        System.out.println("noOfElements"+noOfElements);
        System.out.println("Avg"+sum1/noOfElements);
    }
}
