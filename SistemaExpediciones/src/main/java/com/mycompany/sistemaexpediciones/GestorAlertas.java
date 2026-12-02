package com.mycompany.sistemaexpediciones;

public class GestorAlertas implements AlertaOperativa, AlertaAdministrativa {
     
    @Override
    public void emitirAlerta(String mensaje) {

        System.out.println(
            "ALERTA DEL CENTRO DE OPERACIONES: "
            + mensaje
        );
    }
    
}
