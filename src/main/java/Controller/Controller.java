/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Alumno;
import Model.AlumnoException;
import java.util.ArrayList;

/**
 *
 * @author Sergi
 */
public class Controller {
    
    public static final ArrayList<Alumno> alumnos = new ArrayList<>();
    
    public static void agregarAlumno(Alumno alu) throws AlumnoException {
        if (!alumnos.contains(alu)) {
            alumnos.add(alu);          
        } else {
            throw new AlumnoException (alu.getNombre() + " ya existe en el programa, prueba con otro nombre.");
        }
    }
    
    public static void mostrarAlumno() throws AlumnoException {
        if (alumnos != null){
            System.out.println(alumnos);
        } else {
            throw new AlumnoException ("La lista está vacia.");
        }     
    }
    
    public static void eliminarAlumno(String dni) throws AlumnoException {
        if (alumnos.contains(dni)) {
            alumnos.remove(dni);
        } else {
            throw new AlumnoException(dni + " No existe o se ha eliminado. Pruebe con otros digitos.");
        }
    }
    
    public static void buscarAlumno(String dni) throws AlumnoException {
        if (alumnos.contains(dni)){
            System.out.println(alumnos.indexOf(dni));
        } else {
            throw new AlumnoException ("Alumno no encontrado. Verifique los digitos e intentelo de nuevo.");
        }
    }
    
}

