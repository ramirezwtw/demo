package com.example;

public class ManipulacionCadenas {
    public static void demostrarConcatenacion() {
        String p1 = "Codigo";
        String p2 = "Java";
        System.out.println(p1.concat(" ").concat(p2));
    }

    public static void demostrarMetodosUtiles() {
        String txt = "Procesando...";
        System.out.println(txt.length());
        System.out.println(txt.replace(".", "!"));
        System.out.println(txt.substring(0, 4));
    }

    public static void demostrarInmutabilidad() {
        String base = "Texto";
        base.toUpperCase();
        System.out.println(base);
    }

    public static void usarStringBuilder() {
        StringBuilder builder = new StringBuilder("Inicio");
        builder.append(" - Final");
        System.out.println(builder.toString());
    }
}