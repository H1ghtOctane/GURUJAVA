package org.example;

public class Main {
    public static void main(String[] args) {

        int a = 4;
        int b = 5;
        int c = a * b;
        int g = c + a;
        int k = a - b;
        int m = a / b;

        double d = 5.5;
        double e = d - a;

        System.out.println((a < b));
        System.out.println((c > g));
        if (d != a)
            System.out.println(e);
        if (e >= b && e <= c)
            System.out.println(c);

        float f = Float.MAX_VALUE;
        float f1 = Float.MAX_VALUE;
        float result = f * f1;
        System.out.println(result);
    }
}