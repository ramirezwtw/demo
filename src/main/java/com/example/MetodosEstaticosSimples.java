package com.example;

public class MetodosEstaticosSimples {
    public static void ejemploDeclaracionLlamada() {
        System.out.println("Metodo ejecutado");
    }

    public static void ejemploPasoParametros(String str, int num) {
        System.out.println("Data: " + str + num);
    }

    public static int ejemploRetornoValores() {
        return 999;
    }

    public static void ejemploSobrecarga() {
        System.out.println("Sin args");
    }

    public static void ejemploSobrecarga(int v) {
        System.out.println("Arg int: " + v);
    }
}