package com.hyrTutorials;

public class Compare {
    public static void main(String[] args) {
        boolean comparisionStatus= true;
        int a[] ={10,2,34,5,56,123,89};
        int b[] ={10,2,34,5,56,123,56};

        if(a.length == b.length){
            for(int i=0;i<a.length;i++){
                if(a[i]!=b[i]){
                    comparisionStatus = false;
                    break;
                }
            }
        }else{
            comparisionStatus = false;
        }
        if(comparisionStatus){
            System.out.println("both arrays are equal");
        }

    }
}
