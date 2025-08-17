package com.hyrTutorials;

public class ReverseString {
    public static void main(String[] args) {
        String str = "Madam";
        String rev ="";
        System.out.println(str.length());
        for(int i=str.length()-1;i>=0;i--){//4>=0
            rev= rev + str.charAt(i);

        }
        System.out.println(rev);
        if(str.equalsIgnoreCase(rev)){
            System.out.println("is palindrome");
        }else{
            System.out.println("not palindrome");
        }

    }
}
