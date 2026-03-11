package com.example;

public class EstructurasCondicionales {
    public static void ejemploIf() {
        if (50 == 50) {
            System.out.println("Iguales");
        }
    }

    public static void ejemploIfElse() {
        int h = 12;
        if (h < 12) {
            System.out.println("Mañana");
        } else {
            System.out.println("Tarde");
        }
    }

    public static void ejemploIfElseIfElse() {
        int pts = 50;
        if (pts >= 90) {
            System.out.println("Oro");
        } else if (pts >= 50) {
            System.out.println("Plata");
        } else {
            System.out.println("Bronce");
        }
    }

    public static void ejemploSwitch() {
        char grado = 'B';
        switch (grado) {
            case 'A': System.out.println("Top"); break;
            case 'B': System.out.println("Med"); break;
            default: System.out.println("Low");
        }
    }
}