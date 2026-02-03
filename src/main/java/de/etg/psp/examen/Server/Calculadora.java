package de.etg.psp.examen.Server;

import de.etg.psp.examen.Common.Comun;

public class Calculadora {

    public String calculoSimple(String num1, String operador, String num2) {

        try {
            double n1 = Double.parseDouble(num1);
            double n2 = Double.parseDouble(num2);
            return switch (operador) {
                case Comun.SUMA -> String.valueOf(n1 + n2);
                case Comun.RESTA -> String.valueOf(n1 - n2);
                case Comun.MULTIPLICACION -> String.valueOf(n1 * n2);
                case Comun.DIVISION -> n2 != 0 ? String.valueOf(n1 / n2) : Comun.MSG_ERROR_OPERACION;
                default -> Comun.MSG_ERROR_OPERACION;

            };

        } catch (NumberFormatException e) {
            return Comun.MSG_ERROR_OPERACION;
        }

    }

}
