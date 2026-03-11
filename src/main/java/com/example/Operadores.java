package com.example;

public class Operadores {
    public static void demostrarAritmeticos() {
        System.out.println(20 + 30);
        System.out.println(100 - 45);
        System.out.println(8 * 7);
        System.out.println(50 / 4);
        System.out.println(20 % 6);
    }

    public static void demostrarIncrementoDecremento() {
        int n = 0;
        n++;
        n++;
        System.out.println(n);
        n--;
        System.out.println(n);
    }

    public static void demostrarRelacionales() {
        System.out.println(15 >= 15);
        System.out.println(5 != 5);
        System.out.println(3 < 1);
    }

    public static void demostrarLogicos() {
        System.out.println(false || true);
        System.out.println(true && true);
        System.out.println(!false);
    }

    public static void demostrarAsignacionCompuesta() {
        int a = 5;
        a *= 2;
        System.out.println(a);
    }

    public static void demostrarOperadorTernario() {
        int stock = 0;
        String estado = (stock > 0) ? "Hay" : "Agotado";
        System.out.println(estado);
    }
}