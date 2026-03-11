package com.example;

public class Main {
    public static void main(String[] args) {
        System.out.println(">>> SECCION VARIABLES <<<");
        VariablesYConstantes.demostrarDeclaracionAsignacion();
        VariablesYConstantes.demostrarConstantes();
        
        System.out.println("\n>>> SECCION DATOS <<<");
        TiposDeDatosPrimitivos.demostrarEnteros();
        TiposDeDatosPrimitivos.demostrarFlotantes();
        
        System.out.println("\n>>> SECCION CASTING <<<");
        ConversionDeTipos.demostrarCastingExplicito();
        
        System.out.println("\n>>> SECCION OPERADORES <<<");
        Operadores.demostrarAritmeticos();
        Operadores.demostrarOperadorTernario();
        
        System.out.println("\n>>> SECCION LOGICA <<<");
        EstructurasCondicionales.ejemploIfElse();
        EstructurasDeRepeticion.ejemploForClasico();

        System.out.println("\n>>> SECCION ESTRUCTURAS <<<");
        ArreglosUnidimensionales.recorrerConForEach();
        ArreglosBidimensionales.recorrerMatriz();
        
        System.out.println("\n>>> SECCION TEXTO <<<");
        ManipulacionCadenas.demostrarMetodosUtiles();
        
        System.out.println("\n>>> SECCION ERRORES <<<");
        ManejoBasicoExcepciones.ejemploTryCatchDivision();
    }
}