package relaciones.agregacion;

import java.util.ArrayList;
import java.util.List;

class Rueda {

}

class Coche {
    // Relación de agregación: las ruedas se crean fuera y se pasan al coche; pueden existir sin él.
    private final List<Rueda> ruedas;

    public Coche(List<Rueda> ruedas) {
        this.ruedas = new ArrayList<>(ruedas);
    }
}
