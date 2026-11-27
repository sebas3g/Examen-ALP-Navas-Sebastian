public class Estudiante {

    private String codigo;
    private String nombre;
    private int[] calificaciones;

    public Estudiante(String codigo, String nombre, int[] calificaciones) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.calificaciones = calificaciones;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int[] getCalificaciones() {
        return calificaciones;
    }

    public double calcularPromedio() {
        int suma = 0;

        for (int nota : calificaciones) {
            suma += nota;
        }

        return (double) suma / calificaciones.length;
    }
    public String obtenerEstado(double notaMinima) {

    if (calcularPromedio() >= notaMinima) {
        return "APROBADO";
    } else {
        return "REPROBADO";
    }
}

    public int obtenerMayorNota() {
        int mayor = calificaciones[0];

        for (int nota : calificaciones) {
            if (nota > mayor) {
                mayor = nota;
            }
        }

        return mayor;
    }

    public int obtenerMenorNota() {
        int menor = calificaciones[0];

        for (int nota : calificaciones) {
            if (nota < menor) {
                menor = nota;
            }
        }

        return menor;
    }
}
