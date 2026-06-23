
package selecciones;
import entrenadores.Entrenador;
import java.util.ArrayList;
import jugador.Jugador;


public class Seleccion {
    private String nombre;
    private String grupo;
    private String entrenador;
    private Jugador jugadores[];

    public String getNombre() {
        return nombre;
    }

    public String getGrupo() {
        return grupo;
    }

    public String getEntrenador() {
        return entrenador;
    }

    public Jugador[] getJugadores() {
        return jugadores;
    }
    
    public Seleccion(Entrenador entrenador){
        this.entrenador = entrenador;
    }
    public Seleccion(String nombre, Grupos grupo, Entrenador entrenador,){
        
    }
    public void agregarJugador(Jugador jugador){
        
    }       
    public void eliminarJugador(Jugador jugador){
        
    }
    @Override
    
}
