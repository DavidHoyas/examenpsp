package de.etg.psp.examen.Common;

public class Comun {

    public static final int PUERTO = 8080;
    public static final String HOST = "localhost";

    //Calculadora
    public static final String SUMA = "+";
    public static final String RESTA = "-";
    public static final String MULTIPLICACION = "*";
    public static final String DIVISION = "/";
    public static final String MSG_ERROR_OPERACION= "Error al realizar la operacion";

    //Cliente
    public static final String MSG_USO_CORRECTO = "Uso: java Cliente <ip_servidor>";
    public static final int INDEX_OPERACION = 0;

    //GestorClientes
    public static final String SPLITTER = " ";
    public static final int INDEX_NUM1 = 0;
    public static final int INDEX_OPERADOR = 1;
    public static final int INDEX_NUM2 = 2;
    public static final String MSG_FINAL = "%s (Coste total: %d euros)";

    //Servidor
    public static final String MSG_ESCUCHA = "Servidor escuchando en ...";
    
}
