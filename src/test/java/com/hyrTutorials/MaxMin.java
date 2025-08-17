package com.hyrTutorials;

public class MaxMin {
    public static void main(String[] args) {
        int[] a={10,20,3,5,11,4,56,1};
        int max=a[0];
        int min =a[0];
        for(int i=0;i<a.length;i++){
            if(max<a[i]){
                max=a[i];
                //System.out.println(max);
            }
            if(min>a[i]){
                min=a[i];
            }
        }
        System.out.println(max);
        System.out.println(min);
    }
}
