/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ui;

import data.GestorDatos;
import model.Tour;
import java.util.ArrayList;

/**
 * Clase principal del sistema LlanquihueTourApp.
 * Carga los tours desde archivo, los muestra y aplica filtros.
 *
 * @author betin
 */
public class Main {

    public static void main(String[] args) {
        
        // Paso 1: Cargar tours desde el archivo
        GestorDatos gestor = new GestorDatos("tours.txt");
        ArrayList<Tour> tours = gestor.cargarTours();
 
        //Paso 2: Mostrar todos los tours (recorrido)
        System.out.println("===== CATALOGO COMPLETO DE TOURS =====");
        for (Tour t : tours) {
            System.out.println(t);
        }
 
        // Paso 3: Filtrar tours gastronomicos
        System.out.println("\n===== TOURS GASTRONOMICOS =====");
        for (Tour t : tours) {
            if (t.getTipo().equalsIgnoreCase("gastronomico")) {
                System.out.println(t);
            }
        }
 
        // Paso 4: Filtrar tours con precio mayor a 10000
        System.out.println("\n===== TOURS CON PRECIO MAYOR A $10000 =====");
        for (Tour t : tours) {
            if (t.getPrecio() > 10000) {
                System.out.println(t);
            }
        }
    }
}
