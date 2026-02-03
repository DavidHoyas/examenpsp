package de.etg.psp.examen.Client;

import java.io.IOException;
import java.net.Socket;

import de.etg.psp.examen.Common.Comun;
import de.etg.psp.examen.Conexion;

public class Cliente {

    public static void main(String[] args) {
        if(args.length != 1) {
            System.out.println(Comun.MSG_USO_CORRECTO);
            System.exit(1);
        }

        String operacion = args[Comun.INDEX_OPERACION];

        try(Socket socket = new Socket (Comun.HOST, Comun.PUERTO)) {
            Conexion.enviar(operacion, socket);
            String resultado = Conexion.recibir(socket);
            System.out.println(resultado);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
}
