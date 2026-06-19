/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personas;

import java.time.LocalDate;

/**
 *
 * @author UTN
 */
public class Persona {
    
    protected String nombre;
    protected LocalDate fechanacimiento;
    protected String nacionalidad;

    public String getNombre() {
        return nombre;
    }

    public LocalDate getFechanacimiento() {
        return fechanacimiento;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public Persona(String nombre, LocalDate fechanacimiento, String nacionalidad) {
        this.nombre = nombre;
        this.fechanacimiento = fechanacimiento;
        this.nacionalidad = nacionalidad;
    }
    
    
    
}
