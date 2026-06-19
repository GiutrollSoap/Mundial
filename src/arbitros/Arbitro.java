/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arbitros;

import java.time.LocalDate;
import personas.Persona;

/**
 *
 * @author UTN
 */
public class Arbitro extends Persona{
    
    protected String categoria;

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Arbitro(String categoria, String nombre, LocalDate fechanacimiento, String nacionalidad) {
        super(nombre, fechanacimiento, nacionalidad);
        this.categoria = categoria;
    }
    
    
}
