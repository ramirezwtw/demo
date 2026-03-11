package com.example;

public class VariablesYConstantes {
    public static void demostrarDeclaracionAsignacion() {
        int cantidad = 20;
        String saludo = "Bienvenidos";
        System.out.println(cantidad);
        System.out.println(saludo);
    }

    public static void demostrarConvencionesNombres() {
        int contadorDeVueltas = 5;
        String idDeSesion = "USER_01";
        System.out.println(contadorDeVueltas);
        System.out.println(idDeSesion);
    }

    public static void demostrarConstantes() {
        final double TASA_INTERES = 0.05;
        final int LIMITE_MAX = 999;
        System.out.println(TASA_INTERES);
        System.out.println(LIMITE_MAX);
    }
}