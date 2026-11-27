import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class GestionAcademica {

    private ArrayList<Estudiante> estudiantes;

    public GestionAcademica() {
        estudiantes = new ArrayList<>();
    }

    public boolean registrarEstudiante(Estudiante estudiante) {

        if (buscarEstudiante(estudiante.getCodigo()) != null) {
            return false;
        }

        estudiantes.add(estudiante);
        return true;
    }

    public Estudiante buscarEstudiante(String codigo) {

        for (Estudiante estudiante : estudiantes) {
            if (estudiante.getCodigo().equals(codigo)) {
                return estudiante;
            }
        }

        return null;
    }

    public ArrayList<Estudiante> listarEstudiantes() {
        return estudiantes;
    }

    public void ordenarPorPromedio() {

        Collections.sort(estudiantes,
            Comparator.comparingDouble(Estudiante::calcularPromedio).reversed());
    }

    public int contarAprobados(double notaMinima) {

        int aprobados = 0;

        for (Estudiante estudiante : estudiantes) {
            if (estudiante.calcularPromedio() >= notaMinima) {
                aprobados++;
            }
        }

        return aprobados;
    }

    public int contarReprobados(double notaMinima) {

        return estudiantes.size() - contarAprobados(notaMinima);
    }

    public double calcularPromedioGeneral() {

        if (estudiantes.isEmpty()) {
            return 0;
        }

        double suma = 0;

        for (Estudiante estudiante : estudiantes) {
            suma += estudiante.calcularPromedio();
        }

        return suma / estudiantes.size();
    }
}
