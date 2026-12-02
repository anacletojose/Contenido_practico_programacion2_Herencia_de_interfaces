package com.mycompany.sistemaexpediciones;

public class VehiculoAcuatico extends VehiculoBase {
    
        private double distanciaRecorrida;
    private double velocidadNavegacion;

    public VehiculoAcuatico(
            String numeroRegistro,
            double distanciaRecorrida,
            double velocidadNavegacion) {

        super(numeroRegistro);

        this.distanciaRecorrida = distanciaRecorrida;
        this.velocidadNavegacion = velocidadNavegacion;
    }

    public void registrarNavegacion(
            double distancia,
            double velocidad) {

        this.distanciaRecorrida += distancia;
        this.velocidadNavegacion = velocidad;
    }

    @Override
    public double obtenerDistanciaRecorrida() {
        return distanciaRecorrida;
    }

    @Override
    public void enviarInforme() {

        System.out.println(
            "INFORME DEL VEHICULO ACUATICO"
        );

        System.out.println(
            "Registro: " + getNumeroRegistro()
        );

        System.out.println(
            "Distancia recorrida: "
            + distanciaRecorrida + " km"
        );

        System.out.println(
            "Velocidad de navegacion: "
            + velocidadNavegacion + " nudos"
        );

        System.out.println(
            "Informe enviado al centro de operaciones."
        );
    }
    
}
