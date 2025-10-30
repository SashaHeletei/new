package org.example;

public class Main {
    public static void main(String[] args){
        System.out.println("Hello");
        Calculator calculator = new Calculator(3, 2);
        System.out.println(calculator.getSum());
    }
}