package com.example;

public class EstructurasDeRepeticion {
    public static void ejemploWhile() {
        int x = 5;
        while (x > 0) {
            System.out.println("Cuenta: " + x);
            x--;
        }
    }

    public static void ejemploDoWhile() {
        int k = 10;
        do {
            System.out.println(k);
            k += 10;
        } while (k <= 30);
    }

    public static void ejemploForClasico() {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Iteracion " + i);
        }
    }

    public static void ejemploForAnidado() {
        for (int x = 1; x < 3; x++) {
            for (int y = 1; y < 3; y++) {
                System.out.println(x + "x" + y);
            }
        }
    }
}