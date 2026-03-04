package org.example;

public class CalcPlus {
    public int summa(int a, int b){
        int result1;
        result1 = a + b;
        System.out.println("Сумма " + a + " и " + b + " равна " + result1);
        return result1;
    }

    public int minus(int a, int b){
        int result2;
        result2 = a - b;
        System.out.println("Вычитание " + a + " и " + b + " равно " + result2);
        return result2;
    }
}
