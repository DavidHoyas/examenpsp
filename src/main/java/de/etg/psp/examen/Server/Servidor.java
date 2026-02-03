package de.etg.psp.examen.Server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

import de.etg.psp.examen.Common.Comun;

public class Servidor {
    public static void main(String[] args) throws IOException {
        
        try(ServerSocket serverSocket = new ServerSocket(Comun.PUERTO)) {
            System.out.println(Comun.MSG_ESCUCHA);
            ContadorEuros contador = new ContadorEuros();
            Calculadora calculadora = new Calculadora();

            while (true) {
                Socket socket = serverSocket.accept();
                Thread hilo = new Thread(new GestorClientes(socket, calculadora, contador));
                hilo.start(); 
                
            }
        }
    }
    
}
