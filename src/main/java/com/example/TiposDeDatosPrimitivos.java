package com.example;

public class TiposDeDatosPrimitivos {
    public static void demostrarEnteros() {
        byte temp = -10;
        short distancia = 1500;
        int poblacion = 500000;
        long atomos = 1234567890123L;
        System.out.println(temp);
        System.out.println(distancia);
        System.out.println(poblacion);
        System.out.println(atomos);
    }

    public static void demostrarFlotantes() {
        float precioUnitario = 12.75f;
        double coordenadaY = -74.123456;
        System.out.println(precioUnitario);
        System.out.println(coordenadaY);
    }

    public static void demostrarCaracteres() {
        char simbolo = '$';
        System.out.println(simbolo);
    }

    public static void demostrarBooleanos() {
        boolean activo = false;
        boolean disponible = true;
        System.out.println(activo);
        System.out.println(disponible);
    }
}