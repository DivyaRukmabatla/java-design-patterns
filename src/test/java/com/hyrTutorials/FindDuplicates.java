package com.hyrTutorials;

import java.util.HashSet;

public class FindDuplicates {
    public static void main(String[] args) {
        int[] a = {3,4,5,3,6,7,8,8};
//        for(int i=0;i<a.length;i++){
//            for(int j=i+1;j<a.length;j++){
//                if(a[i]==a[j]){
//                    System.out.println(a[i]+"is duplicate");
//                }
//            }
//        }
        HashSet<Integer> hs = new HashSet<>();
        for(int i=0;i<a.length;i++){
            if(hs.add(a[i])==false){
                System.out.println(a[i]+"is duplicated");
            }
        }
    }
}
