package relaciones.composicion;

import java.util.ArrayList;
import java.util.List;

class Habitacion {

}

class Edificio {
    // Relación de composición: el edificio crea sus habitaciones; comparten ciclo de vida y no existen sin él.
    private final List<Habitacion> habitaciones;

    public Edificio(int numeroHabitaciones) {
        this.habitaciones = new ArrayList<>();
        for (int i = 0; i < numeroHabitaciones; i++) {
            this.habitaciones.add(new Habitacion());
        }
    }
}
