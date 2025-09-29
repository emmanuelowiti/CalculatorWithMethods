package com.pluralsight;

public class Hello {
    public static void main(String[] args) {
        sayHello();
        sayHello();
        sayGoodmorning("Emmanuel");
    }
    public static void sayHello(){
        System.out.println("Hello World!");
    }
    public static void sayGoodbye(){
        System.out.println("Goodbye!");
    }
    public static void sayGoodmorning(String name){
        System.out.printf("Goodmorning %s ", name);
    }

}
