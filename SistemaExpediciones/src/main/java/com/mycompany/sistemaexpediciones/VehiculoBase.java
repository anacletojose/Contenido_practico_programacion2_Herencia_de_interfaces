package com.mycompany.sistemaexpediciones;

public abstract class VehiculoBase implements VehiculoComunicado {
    
    
    private final String numeroRegistro;

    public VehiculoBase(String numeroRegistro) {

        if (!Identificable.validarRegistro(numeroRegistro)) {
            throw new IllegalArgumentException(
                "El numero de registro no es valido."
            );
        }

        this.numeroRegistro = numeroRegistro;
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
