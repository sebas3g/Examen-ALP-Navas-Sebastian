import java.io.*;
import java.util.ArrayList;

public class GestorArchivos {

    private static final String RUTA = "datos/estudiantes.txt";

    public void guardarEstudiantes(ArrayList<Estudiante> estudiantes) {

        File carpeta = new File("datos");
        carpeta.mkdirs();

        try (BufferedWriter escritor =
                new BufferedWriter(new FileWriter(RUTA))) {

            for (Estudiante estudiante : estudiantes) {

                int[] notas = estudiante.getCalificaciones();

                String linea = estudiante.getCodigo() + ";"
                        + estudiante.getNombre() + ";"
                        + notas[0] + ";"
                        + notas[1] + ";"
                        + notas[2];

                escritor.write(linea);
                escritor.newLine();
            }

            System.out.println("Datos guardados correctamente.");

        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    public ArrayList<Estudiante> cargarEstudiantes() {

        ArrayList<Estudiante> estudiantes = new ArrayList<>();

        File archivo = new File(RUTA);

        if (!archivo.exists()) {
            return estudiantes;
        }

        try (BufferedReader lector =
                new BufferedReader(new FileReader(RUTA))) {

            String linea;

            while ((linea = lector.readLine()) != null) {

                String[] datos = linea.split(";");

                if (datos.length == 5) {

                    String codigo = datos[0];
                    String nombre = datos[1];

                    int[] notas = {
                        Integer.parseInt(datos[2]),
                        Integer.parseInt(datos[3]),
                        Integer.parseInt(datos[4])
                    };

                    estudiantes.add(
                        new Estudiante(codigo, nombre, notas)
                    );
                }
            }

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error al cargar: " + e.getMessage());
        }

        return estudiantes;
    }
}

