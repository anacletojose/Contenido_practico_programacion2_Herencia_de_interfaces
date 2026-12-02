package com.mycompany.sistemaexpediciones;

public interface AlertaOperativa {
    
    default void emitirAlerta(String mensaje) {

        System.out.println(
            "ALERTA OPERATIVA: " + mensaje
        );
    }
    
}
