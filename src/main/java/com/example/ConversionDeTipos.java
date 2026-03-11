package com.example;

public class ConversionDeTipos {
    public static void demostrarCastingImplicito() {
        long largo = 2000;
        double real = largo;
        System.out.println(real);
    }

    public static void demostrarCastingExplicito() {
        double estatura = 1.85;
        int redondeo = (int) estatura;
        System.out.println(redondeo);
    }

    public static void demostrarProblemasDePrecision() {
        double piExacto = 3.1415926535;
        float piFlotante = (float) piExacto;
        System.out.println(piExacto);
        System.out.println(piFlotante);
    }
}