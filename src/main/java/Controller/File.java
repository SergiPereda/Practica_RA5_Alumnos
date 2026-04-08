/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Alumno;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/**
 *
 * @author Sergi
 */
public class File {
    
    public static void escrituraFichero() { 
        
        String nombreFichero = "registro.txt";
        String fichero = "registro.txt";
        
        try {
            FileWriter fw = new FileWriter(fichero);
            BufferedWriter bw = new BufferedWriter(fw);
            
            for (Alumno alu : Controller.alumnos)
                bw.write(alu.toString());
            
            bw.close();
            System.out.println("Datos esctritos correctamente.");
            
        } catch (IOException ex) {
            System.out.println("Error de escritura: " + ex.getMessage());
        }        
    }
    
    public static void lecturaFichero() {
        String fichero = "registro.txt";
        try {
            FileReader fr = new FileReader(fichero);
            BufferedReader br = new BufferedReader(fr);
            String line;
            
            while ((line = br.readLine()) != null) {
                String [] data = line.split(" : ");
                Controller.alumnos.add(new Alumno(data[0], data[1], Integer.parseInt(data[2]), data[3], data[4]));
            }
            br.close();
            
        } catch (IOException ex) {
            System.out.println("Error de lectura: " + ex.getMessage());           
        }
    }
    
}
