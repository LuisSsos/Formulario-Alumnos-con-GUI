/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practicaPractico4;

/**
 *
 * @author Usuario
 */
public class colegio {

    
    public static void main(String[] args) {
       
        Materia web = new Materia (10,"Web 2", 2);
        Materia matematica = new Materia (1, "Matematicas", 1);
        Materia lab = new Materia (5, "Laboratorio 1", 1);
        
        Alumno alumno1 = new Alumno (1001, "Martin", "LOPEZ");
        Alumno alumno2= new Alumno (1002, "Brenda", "MARTINEZ");
        
        System.out.println("==Inscripcion a materias");
        
        
       System.out.println("== Inscripción de Lopez ==");
        alumno1.agregarMateria(web);
        alumno1.agregarMateria(lab);
        alumno1.agregarMateria(matematica);

        System.out.println("== Inscripcion de Martinez ==");
        alumno2.agregarMateria(web);
        alumno2.agregarMateria(lab);
        alumno2.agregarMateria(matematica);
        alumno2.agregarMateria(lab); 

        System.out.println("\nCantidad de materias de Lopez: " + alumno1.cantidadMaterias());
        System.out.println("Cantidad de materias de Martinez: " + alumno2.cantidadMaterias());
        
    }
    
}
