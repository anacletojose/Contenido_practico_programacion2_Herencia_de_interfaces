package com.mycompany.sistemaexpediciones;

public interface Mantenible {
    
    void realizarMantenimiento();

    default void iniciarMantenimiento() {
        System.out.println(
            "Iniciando procedimiento de mantenimiento..."
        );
    }
}
