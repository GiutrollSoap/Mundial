package selecciones;

import entrenadores.Entrenador;
import entrenadores.Entrenador;
import jugador.Jugador;

public class Seleccion {
    
   
    private String nombre;
    private String grupo;
    private Entrenador entrenador; 
    private Jugador[] jugadores;   
    
  
    public Seleccion(String nombre, String grupo, Entrenador entrenador, Jugador[] jugadores) {
        this.nombre = nombre;
        this.grupo = grupo;
        this.entrenador = entrenador; 
        this.jugadores = jugadores;
    }
    
    public void agregarJugador(Jugador jugador){

    }
    
    public void eliminarJugador(Jugador jugador){
   
    }
    
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getGrupo() {
        return grupo;
    }

    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }

    public Entrenador getEntrenador() {
        return entrenador; 
    }

    public void setEntrenador(Entrenador entrenador) {
        this.entrenador = entrenador; 
    }

    public Jugador[] getJugadores() {
        return jugadores;
    }

    public void setJugadores(Jugador[] jugadores) {
        this.jugadores = jugadores;
    }

    @Override
    public String toString() {
        return "Seleccion{" + "nombre=" + nombre + ", grupo=" + grupo + ", entrenador=" + entrenador + ", jugadores=" + jugadores + '}';
    }
    

    }
