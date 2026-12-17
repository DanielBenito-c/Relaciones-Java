package relaciones.asociacion;

import java.util.ArrayList;
import java.util.List;

class Estudiante {
    // Relación de asociación: el estudiante se vincula con cursos creados fuera; ninguno es parte del otro.
    private final List<Curso> cursos = new ArrayList<>();

    public void inscribir(Curso curso) {
        cursos.add(curso);
    }
}

class Curso {

}
