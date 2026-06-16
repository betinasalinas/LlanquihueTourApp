/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 * Representa un tour ofrecido por la agencia Llanquihue Tour.
 * Contiene los datos basicos leidos desde el archivo tours.txt.
 *
 * @author betin
 */
public class Tour {
    // Nombre del tour
    private String nombre;
 
    // Tipo de tour (lacustre, gastronomico, cultural, aventura)
    private String tipo;
 
    // Precio del tour en pesos chilenos
    private int precio;
 
    // Constructor
 
    /**
     * Constructor con todos los atributos.
     *
     * @param nombre Nombre del tour.
     * @param tipo   Tipo de tour.
     * @param precio Precio en pesos.
     */
    public Tour(String nombre, String tipo, int precio) {
        this.nombre = nombre;
        this.tipo   = tipo;
        this.precio = precio;
    }
 
    // Getters
 
    // @return Nombre del tour
    public String getNombre() { return nombre; }
 
    // @return Tipo del tour
    public String getTipo()   { return tipo; }
 
    // @return Precio del tour
    public int    getPrecio() { return precio; }
 
    // Setters
 
    // @param nombre Nuevo nombre
    public void setNombre(String nombre) { this.nombre = nombre; }
 
    // @param tipo Nuevo tipo
    public void setTipo(String tipo)     { this.tipo   = tipo; }
 
    // @param precio Nuevo precio
    public void setPrecio(int precio)    { this.precio = precio; }
 
    // toString
 
    /**
     * Retorna una descripcion legible del tour.
     * @return String con los datos del tour.
     */
    @Override
    public String toString() {
        return "Tour: " + nombre + " | Tipo: " + tipo + " | Precio: $" + precio;
    }
}
