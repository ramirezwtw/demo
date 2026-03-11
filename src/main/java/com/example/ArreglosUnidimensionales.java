package com.example;

public class ArreglosUnidimensionales {
    public static void declararCrearInicializar() {
        String[] dias = {"Lun", "Mar", "Mie"};
        System.out.println(dias[2]);
    }

    public static void mostrarLongitud() {
        double[] notas = new double[10];
        System.out.println(notas.length);
    }

    public static void recorrerConForClasico() {
        int[] v = {5, 10, 15};
        for (int i = 0; i < v.length; i++) {
            System.out.println("Pos " + i + ": " + v[i]);
        }
    }

    public static void recorrerConForEach() {
        int[] v = {100, 200};
        for (int val : v) {
            System.out.println("Valor: " + val);
        }
    }
}