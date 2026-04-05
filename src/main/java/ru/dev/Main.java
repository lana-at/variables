package ru.dev;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int a = 10;
        int b = 2;

        System.out.println("Арифметические операции над примитивами");
        System.out.println("a + b =" + (a+b));
        System.out.println("a - b =" + (a-b));
        System.out.println("a * b =" + (a*b));
        System.out.println("a / b =" + (a/b));
        System.out.println();

        int c = 20;
        double d = 2.5;

        double result1 = c - d / 2 + c * d;
        System.out.println("Арифметические операции над int  и double");
        System.out.println("c - d / 2 + c * d = " + result1);

        double result2 = (c + d) * 2 / (c - d);
        System.out.println("(c + d) * 2 / (c - d) = " + result2);
        System.out.println();

        int e = 100;
        int f = 10;

        System.out.println("Логические операции");
        System.out.println(e + " < " + f + " - " + (e < f));
        System.out.println(e + " > " + f + " - " + (e > f));
        System.out.println(e + " >= " + f + " - " + (e >= f));
        System.out.println(e + " <= " + f + " - " + (e <= f));
        System.out.println(e + " <> " + f + " - " + (e != f));
        System.out.println(e + " = " + f + " - " + (e == f));
        System.out.println();

        double max = Double.MAX_VALUE;
        double min = Double.MIN_VALUE;
        double g = 0;
        System.out.println("Переполнение");
        System.out.println(max * 2);
        System.out.println(min / 2);
        System.out.println(g / g);


    }
}