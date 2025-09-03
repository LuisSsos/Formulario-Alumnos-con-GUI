package practicaPractico4;


import java.util.HashSet;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


public class Alumno {
    
    private int legajo;
    private String apellido;
    private String nombre;

    private final HashSet<Materia> materias;
    
    public Alumno(int legajo, String apellido, String nombre) {
        this.legajo = legajo;
        this.apellido = apellido;
        this.nombre = nombre;
        this.materias = new HashSet<Materia>();
    }
    

    public int getLegajo() {
        return legajo;
    }

    public void setLegajo(int legajo) {
        this.legajo = legajo;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public void agregarMateria (Materia m){
        for (Materia materia : materias){
            if (materia.getNombre().equals(m.getNombre())){
                System.out.println("Usted ya esta inscripto a esta materia");
                return;
            }
        }
        materias.add(m);
    }    

    
    public int cantidadMaterias (){
        return materias.size();
    }

    @Override
    public String toString() {
        return  apellido + "," + nombre;
    }

   
    
}
