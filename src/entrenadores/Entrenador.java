/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entrenadores;

import java.time.LocalDate;
import personas.Persona;

/**
 *
 * @author UTN
 */
public class Entrenador extends Persona {
    
    protected LocalDate añosexperiencia;

    public LocalDate getAñosexperiencia() {
        return añosexperiencia;
    }

    public void setAñosexperiencia(LocalDate añosexperiencia) {
        this.añosexperiencia = añosexperiencia;
    }

    public Entrenador(LocalDate añosexperiencia, String nombre, LocalDate fechanacimiento, String nacionalidad) {
        super(nombre, fechanacimiento, nacionalidad);
        this.añosexperiencia = añosexperiencia;
    }
    
    
}
