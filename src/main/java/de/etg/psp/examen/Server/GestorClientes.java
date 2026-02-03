package de.etg.psp.examen.Server;

import java.io.IOException;
import java.net.Socket;

import de.etg.psp.examen.Common.Comun;
import de.etg.psp.examen.Conexion;

public class GestorClientes implements Runnable {

    private Socket socket;
    private Calculadora calculadora;
    private ContadorEuros contador;

    public GestorClientes(Socket socket, Calculadora calculadora, ContadorEuros contador) {
        this.socket = socket;
        this.calculadora = calculadora;
        this.contador = contador;
    }

    @Override
    public void run() {

        try {
            String operacion = Conexion.recibir(socket);
            String[] partes = operacion.trim().split(Comun.SPLITTER);

            String num1 = partes[Comun.INDEX_NUM1];
            String operador = partes[Comun.INDEX_OPERADOR];
            String num2 = partes[Comun.INDEX_NUM2];

            String resultado = calculadora.calculoSimple(num1, operador, num2);
            int costeTotal = contador.sumarOperacion();
            String mensajeFinal = String.format(Comun.MSG_FINAL, resultado, costeTotal);

            Conexion.enviar(mensajeFinal, socket);
            
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
    
}
