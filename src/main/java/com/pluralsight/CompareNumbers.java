package com.pluralsight;

public class CompareNumbers {
    public static void main(String[] args) {
        isEven(8);
        isPositive(23.3);
        System.out.println(isEven(99));
        System.out.println(isPositive(23.3));
    }
    public static boolean isEven(int number){
        if (number % 2 == 0){
            System.out.println("Even");
            return true;
        }else{
            System.out.println("odd");
            return false;
        }
    }
    public static boolean isPositive(double nr){
        if (nr > 0){
            return true;
        }else{
            return false;
        }

    }
}
