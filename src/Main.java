import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        GestionAcademica gestion = new GestionAcademica();
        GestorArchivos archivos = new GestorArchivos();

        ArrayList<Estudiante> cargados = archivos.cargarEstudiantes();

        for (Estudiante estudiante : cargados) {
            gestion.registrarEstudiante(estudiante);
        }

        int opcion;

        // Cambiar segun la variante del examen
        double notaMinima = 11;

        do {
            System.out.println("\n===== AULALOGIC =====");
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Listar estudiantes");
            System.out.println("3. Buscar estudiante");
            System.out.println("4. Generar reporte");
            System.out.println("5. Guardar datos");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = entrada.nextInt();
            entrada.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Codigo: ");
                    String codigo = entrada.nextLine();

                    System.out.print("Nombre completo: ");
                    String nombre = entrada.nextLine();

                    int[] notas = new int[3];

                    for (int i = 0; i < 3; i++) {

                    do {
                        System.out.print("Ingrese la nota " + (i + 1) + " (0-20): ");
                        notas[i] = entrada.nextInt();

                        if (notas[i] < 0 || notas[i] > 20) {
                            System.out.println("Nota incorrecta. Ingrese una nota valida.");
                        }

                    } while (notas[i] < 0 || notas[i] > 20);
                }

                    entrada.nextLine();

                    if (codigo.trim().isEmpty() ||
                        nombre.trim().isEmpty() ||
                        codigo.contains(";") ||
                        nombre.contains(";")) {

                        System.out.println("Datos incorrectos.");
                    } else {

                        Estudiante nuevo =
                                new Estudiante(codigo, nombre, notas);

                        if (gestion.registrarEstudiante(nuevo)) {
                            System.out.println("Estudiante registrado.");
                        } else {
                            System.out.println("El codigo ya existe.");
                        }
                    }
                    break;

                case 2:
                    ArrayList<Estudiante> lista =
                            gestion.listarEstudiantes();

                    if (lista.isEmpty()) {
                        System.out.println("No hay estudiantes registrados.");
                    } else {
                        for (Estudiante estudiante : lista) {
                            System.out.println(
                                estudiante.getCodigo() + " - " +
                                estudiante.getNombre() + " - Promedio: " +
                                estudiante.calcularPromedio()
                            );
                        }
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el codigo: ");
                    String buscar = entrada.nextLine();

                    Estudiante encontrado =
                            gestion.buscarEstudiante(buscar);

                    if (encontrado != null) {
                        System.out.println("Nombre: " +
                                encontrado.getNombre());
                        System.out.println("Promedio: " +
                                encontrado.calcularPromedio());
                        System.out.println("Estado: " +
                                encontrado.obtenerEstado(notaMinima));
                    } else {
                        System.out.println("Estudiante no encontrado.");
                    }
                    break;

                case 4:
                    int total = gestion.listarEstudiantes().size();

                    if (total == 0) {
                        System.out.println("No hay datos para el reporte.");
                    } else {
                        int aprobados = gestion.contarAprobados(notaMinima);
                        int reprobados = gestion.contarReprobados(notaMinima);

                        System.out.println("\n===== REPORTE =====");
                        System.out.println("Total: " + total);
                        System.out.println("Aprobados: " + aprobados);
                        System.out.println("Reprobados: " + reprobados);
                        System.out.println("Promedio general: " +
                                gestion.calcularPromedioGeneral());

                        double porcentaje =
                                (double) aprobados / total * 100;

                        System.out.println("Porcentaje de aprobados: " +
                                porcentaje + "%");

                        gestion.ordenarPorPromedio();

                        System.out.println("\nEstudiantes ordenados:");
                        for (Estudiante estudiante :
                                gestion.listarEstudiantes()) {
                            System.out.println(
                                estudiante.getNombre() + " - " +
                                estudiante.calcularPromedio()
                            );
                        }
                    }
                    break;

                case 5:
                    archivos.guardarEstudiantes(
                            gestion.listarEstudiantes());
                    break;

                case 6:
                    archivos.guardarEstudiantes(
                            gestion.listarEstudiantes());
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 6);

    }
}
