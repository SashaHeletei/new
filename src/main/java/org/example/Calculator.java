package org.example;

public class Calculator {
    public int a;
    public int b;

    public Calculator(int a, int b){
        this.a = a;
        this.b = b;
    }

    public int getSum(){
        return a + b;
    }
}
