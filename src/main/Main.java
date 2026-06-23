package main;

import java.time.LocalDate;
import jugador.Jugador;
import personas.Persona;

public class Main {

    public static void main(String[] args) {
        
        // 1. Declaramos el arreglo (todo en minúscula)
        Jugador jugadores[] = new Jugador[3];
        
        //orden del constructor: (numero, posicion, nombre, fecha, nacionalidad)
        jugadores[0] = new Jugador(1, "Delantero", "josue", LocalDate.now(), "CR");
         jugadores[1] = new Jugador(2, "Delantero", "josue", LocalDate.now(), "CR");
          jugadores[2] = new Jugador(3, "Delantero", "josue", LocalDate.now(), "CR");
        
    } 
}
