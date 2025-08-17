/**
 * This class is used for performing operations on vehicle
 * @author :Divya R
 * @version:1.2.89
 */
package com.hyrTutorials.Constructor;

public class DefaultConstructor {
   public String color;
    public int wheels;

    public DefaultConstructor(){
    }
    public DefaultConstructor(String color,int wheels){
        this.color = color;
        this.wheels = wheels;
    }
    public void run(){
        System.out.println(color+" "+wheels);
    }
    public void yield(){
        System.out.println("Stopped");
    }
    public static void main(String[] args){
        System.out.println("Below is parameterless(Default) constructor:");
        DefaultConstructor df1 = new DefaultConstructor();
        df1.color = "White";
        df1.wheels = 5;
        System.out.println("Color : "+df1.color +" "+"and wheels : "+ df1.wheels);
        df1.yield();
        System.out.println("Below is parameterized constructor:");
        DefaultConstructor df = new DefaultConstructor("red",4);
        DefaultConstructor df2 = new DefaultConstructor("yellow",6);
        df.run();
        df2.run();
    }
}
