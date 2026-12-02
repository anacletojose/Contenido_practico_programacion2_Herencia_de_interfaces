package com.mycompany.sistemaexpediciones;

public abstract class VehiculoBase implements VehiculoComunicado {
    
    private final String numeroRegistro;

    public VehiculoBase(String numeroRegistro) {

        if (Identificable.validarRegistro(numeroRegistro)) {
            this.numeroRegistro = numeroRegistro;
        } else {
            this.numeroRegistro = "REGISTRO INVALIDO";

            System.out.println(
                "El numero de registro no es valido."
            );
        }
    }

    @Override
    public String getNumeroRegistro() {
        return numeroRegistro;
    }

    @Override
    public void realizarMantenimiento() {

        iniciarMantenimiento();

        System.out.println(
            "Realizando mantenimiento del vehiculo "
            + numeroRegistro
        );
    }

    @Override
    public abstract double obtenerDistanciaRecorrida();

    @Override
    public abstract void enviarInforme();
    
}
