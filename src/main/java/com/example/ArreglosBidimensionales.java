package com.example;

public class ArreglosBidimensionales {
    public static void declararCrearMatrices() {
        char[][] tablero = new char[3][3];
        tablero[1][1] = 'X';
        System.out.println(tablero[1][1]);
    }

    public static void recorrerMatriz() {
        int[][] datos = {{10, 20}, {30, 40}};
        for (int i = 0; i < datos.length; i++) {
            for (int j = 0; j < datos[i].length; j++) {
                System.out.print("[" + datos[i][j] + "]");
            }
            System.out.println();
        }
    }
}