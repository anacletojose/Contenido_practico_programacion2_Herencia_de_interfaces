package com.mycompany.sistemaexpediciones;

public interface AlertaAdministrativa {
    
    default void emitirAlerta(String mensaje) {

        System.out.println(
            "ALERTA ADMINISTRATIVA: " + mensaje
        );
    }
    
}
