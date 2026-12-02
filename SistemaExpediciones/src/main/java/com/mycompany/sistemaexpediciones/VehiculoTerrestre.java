package com.mycompany.sistemaexpediciones;

public class VehiculoTerrestre extends VehiculoBase {
    
        private double distanciaRecorrida;
    private double consumoCombustible;

    public VehiculoTerrestre(
            String numeroRegistro,
            double distanciaRecorrida,
            double consumoCombustible) {

        super(numeroRegistro);

        this.distanciaRecorrida = distanciaRecorrida;
        this.consumoCombustible = consumoCombustible;
    }

    public void registrarDesplazamiento(
            double distancia,
            double consumo) {

        this.distanciaRecorrida += distancia;
        this.consumoCombustible += consumo;
    }

    @Override
    public double obtenerDistanciaRecorrida() {
        return distanciaRecorrida;
    }

    @Override
    public void enviarInforme() {

        System.out.println(
            "INFORME DEL VEHICULO TERRESTRE"
        );

        System.out.println(
            "Registro: " + getNumeroRegistro()
        );

        System.out.println(
            "Distancia recorrida: "
            + distanciaRecorrida + " km"
        );

        System.out.println(
            "Combustible consumido: "
            + consumoCombustible + " litros"
        );

        System.out.println(
            "Informe enviado al centro de operaciones."
        );
    }
    
}
