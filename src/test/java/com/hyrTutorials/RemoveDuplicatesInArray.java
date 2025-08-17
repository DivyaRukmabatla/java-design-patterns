package com.hyrTutorials;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicatesInArray {
    public static void main(String[] args) {
        int a[] = {1,23,1,2,4,5,7,2};
        Set<Integer> s = new HashSet<Integer>();
        for(int i=0;i<a.length;i++){
            s.add(a[i]);
        }
        System.out.println(s);

    }
}
