package com.co.choucair.models;

import java.util.Map;

public class SauceData {
    private final String usuario;
    private final String clave;
    private final String nombre;
    private final String apellido;
    private final String codigoPostal;

    public SauceData(Map<String, String> datos) {
        this.usuario = datos.get("usuario");
        this.clave = datos.get("clave");
        this.nombre = datos.get("nombre");
        this.apellido = datos.get("apellido");
        this.codigoPostal = datos.get("codigoPostal");
    }

    public String getUsuario() { return usuario; }
    public String getClave() { return clave; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getCodigoPostal() { return codigoPostal; }
}
