package com.mycompany.sistemaexpediciones;

public interface Identificable {
        
    String getNumeroRegistro();

    static boolean validarRegistro(String registro) {
        return comprobarFormato(registro);
    }

    private static boolean comprobarFormato(String registro) {
        return registro != null
                && registro.matches("VEH-[0-9]{4}");
    }
    
}
