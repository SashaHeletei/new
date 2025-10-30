package org.example;

public class Main {
    public static void main(String[] args){
        IsAdult bob = new IsAdult();
        bob.setName("Bob");
        System.out.println(bob.getName());
        bob.setAge(25);
        System.out.println(bob.getAge());
    }
}