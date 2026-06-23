
package selecciones;

/**
 *
 * @author jos Arias
 */
public enum Grupos{
       A("Excelente"),B("Bueno"),C("Regular");
       private String tipo;

    public String getTipo() {
        return tipo;
    }
    Grupos(String tipo){
        this.tipo=tipo;
    }
    }

