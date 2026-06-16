/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package data;

import model.Tour;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Clase encargada de leer el archivo tours.txt y construir
 * una coleccion de objetos Tour almacenados en un ArrayList.
 * @author betin
 */
public class GestorDatos {
     // Ruta al archivo de datos
    private String rutaArchivo;
 
    // Constructor
 
    /**
     * Constructor que recibe la ruta del archivo a leer.
     *
     * @param rutaArchivo Ruta relativa o absoluta del archivo .txt.
     */
    public GestorDatos(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }
 
    // Metodo principal
 
    /**
     * Lee el archivo linea por linea, separa los datos con split(";"),
     * crea objetos Tour y los almacena en un ArrayList.
     *
     * @return ArrayList con todos los tours leidos del archivo.
     */
    public ArrayList<Tour> cargarTours() {
 
        // Lista donde se almacenaran los objetos Tour
        ArrayList<Tour> lista = new ArrayList<>();
 
        try {
            // Abre el archivo para leerlo linea por linea
            BufferedReader lector = new BufferedReader(new FileReader(rutaArchivo));
            String linea;
 
            // Recorre cada linea del archivo
            while ((linea = lector.readLine()) != null) {
 
                // Ignora lineas vacias
                if (linea.trim().isEmpty()) continue;
 
                // Separa los campos usando ";" como delimitador
                String[] campos = linea.split(";");
 
                // Verifica que la linea tenga exactamente 3 campos
                if (campos.length == 3) {
                    String nombre = campos[0].trim();
                    String tipo   = campos[1].trim();
                    int precio    = Integer.parseInt(campos[2].trim());
 
                    // Crea el objeto Tour y lo agrega a la lista
                    lista.add(new Tour(nombre, tipo, precio));
                }
            }
 
            lector.close();
 
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
 
        return lista;
    }
}
