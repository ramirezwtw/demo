package com.example;

import java.util.Scanner;

public class EntradaDeDatos {
    public static void leerVariosTipos() {
        Scanner entrada = new Scanner(System.in);
        int codigo = entrada.nextInt();
        double peso = entrada.nextDouble();
        String tag = entrada.next();
        System.out.println(codigo + " - " + peso + " - " + tag);
    }

    public static void manejarSaltoDeLineaPendiente() {
        Scanner input = new Scanner(System.in);
        int id = input.nextInt();
        input.nextLine();
        String descripcion = input.nextLine();
        System.out.println(id + ": " + descripcion);
    }
}