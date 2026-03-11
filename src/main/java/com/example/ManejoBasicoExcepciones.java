package com.example;

public class ManejoBasicoExcepciones {
    public static void ejemploTryCatchDivision() {
        try {
            int calc = 5 / 0;
        } catch (ArithmeticException ex) {
            System.out.println("No se puede dividir por cero");
        }
    }

    public static void ejemploBloqueFinally() {
        try {
            System.out.println("Dentro del bloque");
        } finally {
            System.out.println("Finalizado");
        }
    }

    public static void evitarCierrePrograma() {
        try {
            int[] a = new int[2];
            System.out.println(a[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Indice fuera de rango");
        }
    }
}