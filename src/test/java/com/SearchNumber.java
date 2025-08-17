package com;

import java.util.Scanner;

public class SearchNumber {
    public static void main(String[] args) {
        int a[]  ={10,5,12,34,56};
        Scanner sc = new Scanner(System.in);
        int SearchNumber = sc.nextInt();
        boolean isfound = false;
        for(int i=0;i<a.length;i++){
            if(SearchNumber==a[i]){
                isfound = true;
                System.out.println(SearchNumber+"is found in the index"+i);
                break;
            }

            }
        if(!isfound){
            System.out.println(SearchNumber+"not found");
        }
        }
    }

