
package jugador;

import java.time.LocalDate;
import personas.Persona;

/**
 *
 * @author Cristopher Arias
 */
public class Jugador extends Persona {
    
    protected int numero;
    protected String posision;

    public int getNumero() {
        return numero;
    }

    public String getPosision() {
        return posision;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setPosision(String posision) {
        this.posision = posision;
    }

    public Jugador(int numero, String posision, String nombre, LocalDate fechanacimiento, String nacionalidad) {
        super(nombre, fechanacimiento, nacionalidad);
        this.numero = numero;
        this.posision = posision;
    }
    
    
    
}
