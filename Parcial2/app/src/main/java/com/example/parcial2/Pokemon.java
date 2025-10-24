package com.example.parcial2;

public class Pokemon {
    private String nombre;
    private String tipo;
    private String descripcion;
    private int imagen;

    public Pokemon(String nombre, String tipo, String descripcion, int imagen) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.imagen = imagen;
    }

    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public String getDescripcion() { return descripcion; }
    public int getImagen() { return imagen; }
}
