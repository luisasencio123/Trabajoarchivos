/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.trabajoarchivos;

/**
 *
 * @author USUARIO
 */
// Importamos las clases necesarias para manejo de archivos
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Trabajoarchivos {

    public static void main(String[] args) {
        // Nombre del archivo de texto que vamos a crear
        String nombreArchivo = "mis_notas.txt";

        // ======== ESCRITURA DE ARCHIVO ========
        try {
            // FileWriter permite escribir texto en el archivo
            FileWriter archivo = new FileWriter(nombreArchivo);
            // PrintWriter facilita la escritura línea por línea
            PrintWriter escritor = new PrintWriter(archivo);

            // Escribimos tres líneas de notas personales
            escritor.println("Hoy aprendí cómo manejar archivos en Java.");
            escritor.println("Me siento más cómodo usando try-catch para manejar errores.");
            escritor.println("Practicar con un código real me ayuda a entender mejor los conceptos.");

            // Cerramos el archivo después de escribir
            escritor.close();
            System.out.println("Archivo creado y notas escritas correctamente.\n");

        } catch (IOException e) {
            // Si ocurre un error, lo mostramos
            System.out.println("Ocurrió un error al escribir el archivo: " + e.getMessage());
        }

        // ======== LECTURA DE ARCHIVO ========
        try {
            // BufferedReader permite leer texto línea por línea
            BufferedReader lector = new BufferedReader(new FileReader(nombreArchivo));

            String linea;
            // Leemos cada línea hasta que no haya más
            while ((linea = lector.readLine()) != null) {
                System.out.println("Nota: " + linea);
            }

            // Cerramos el archivo después de leer
            lector.close();

        } catch (IOException e) {
            System.out.println("Ocurrió un error al leer el archivo: " + e.getMessage());
        }
    }
}
