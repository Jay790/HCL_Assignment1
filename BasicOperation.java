package Hcl_Assignment1;

import java.util.*;

public class BasicOperation {
    static int add(int a, int b){
        return (a + b);
    }
    static int subtract(int a,int b){
        return(a-b);
    }
    static int multiplication(int a,int b){
        return (a*b);
    }
    static double divide(int a, int b) {
        return (double) a/b;
    }
    static int remainder(int a, int b) {
        return a%b;
    }
    static int square(int a) {
        return a*a;
    }
    static int cube(int a) {
        return a*a*a;
    }
    static int absolute(int a) {
        return Math.abs(a);
    }
    public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
System.out.print("Enter value of a: ");
 int a= sc.nextInt();
 System.out.print("Enter value of b: ");
 int b= sc.nextInt();


        System.out.println("Addition= " + add(a, b));
        System.out.println("Subtraction= " + subtract(a, b));
        System.out.println("Multiplication= " + multiplication(a, b));
        System.out.println("Division= " + divide(a, b));
        System.out.println("Remainder= " + remainder(a, b));
        System.out.println("Square of a= " + square(a));
        System.out.println("Cube of a= " + cube(a));
        System.out.println("Absolute value of a= " + absolute(a));
    }
}












