package com.mycompany.sistemaexpediciones;

public class CentroOperaciones {

    public static void main(String[] args) {

        VehiculoTerrestre terrestre =
            new VehiculoTerrestre(
                "VEH-0001",
                350.5,
                42.0
            );

        VehiculoAcuatico acuatico =
            new VehiculoAcuatico(
                "VEH-0002",
                180.0,
                15.5
            );

        System.out.println("\n=== VEHICULO TERRESTRE ===");

        VehiculoComunicado dispositivoTerrestre = terrestre;

        System.out.println(
            "Registro: " + dispositivoTerrestre.getNumeroRegistro()
        );

        dispositivoTerrestre.realizarMantenimiento();

        System.out.println(
            "Distancia recorrida: "
            + dispositivoTerrestre.obtenerDistanciaRecorrida()
            + " km"
        );

        dispositivoTerrestre.enviarInforme();


        System.out.println("\n=== VEHICULO ACUATICO ===");

        VehiculoComunicado dispositivoAcuatico = acuatico;

        System.out.println(
            "Registro: " + dispositivoAcuatico.getNumeroRegistro()
        );

        dispositivoAcuatico.realizarMantenimiento();

        System.out.println(
            "Distancia recorrida: "
            + dispositivoAcuatico.obtenerDistanciaRecorrida()
            + " km"
        );

        dispositivoAcuatico.enviarInforme();


        System.out.println("\n=== VALIDACION ===");

        System.out.println(
            "Registro valido: "
            + Identificable.validarRegistro("VEH-0003")
        );


        System.out.println("\n=== GESTION DE ALERTAS ===");

        GestorAlertas gestor = new GestorAlertas();

        gestor.emitirAlerta(
            "Se requiere revisar las condiciones de la expedicion."
        );
    }
}
