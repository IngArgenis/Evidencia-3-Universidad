import java.util.Scanner;
import java.util.InputMismatchException;

// 10. Clase Main con argumentos de línea de comandos, entrada estándar y manejo de excepciones
public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Universidad tecmi = new Universidad("Universidad Tecmilenio");

        System.out.println("=== SISTEMA DE GESTIÓN UNIVERSITARIA ===");

        // 10. Lectura desde argumentos de línea de comandos (args)
        if (args.length > 0) {
            System.out.println("Materias recibidas desde argumentos de consola:");
            for (String nombreMat : args) {
                tecmi.agregarMateria(new Materia(nombreMat, 100));
                System.out.println(" * " + nombreMat);
            }
        } else {
            System.out.println("No se recibieron argumentos en consola. Se registrarán materias manualmente.");
        }

        try {
            // Entrada estándar con Scanner
            System.out.print("\n¿Cuántos estudiantes deseas registrar?: ");
            int totalEstudiantes = teclado.nextInt();
            teclado.nextLine(); // Limpiar buffer

            for (int i = 0; i < totalEstudiantes; i++) {
                System.out.println("\n--- Registro del Estudiante #" + (i + 1) + " ---");
                System.out.print("Nombre del estudiante: ");
                String nombre = teclado.nextLine();

                System.out.print("Edad: ");
                int edad = teclado.nextInt();
                teclado.nextLine();

                Estudiante est = new Estudiante(nombre, edad);

                System.out.print("¿Cuántas materias cursó " + nombre + "?: ");
                int numMaterias = teclado.nextInt();
                teclado.nextLine();

                for (int j = 0; j < numMaterias; j++) {
                    System.out.print("  Nombre de la materia #" + (j + 1) + ": ");
                    String nomMat = teclado.nextLine();

                    boolean calificacionValida = false;
                    while (!calificacionValida) {
                        try {
                            System.out.print("  Calificación obtenida (0 - 100): ");
                            double cal = teclado.nextDouble();
                            teclado.nextLine();

                            Materia mat = new Materia(nomMat, cal);
                            est.agregarCalificacion(mat); // Puede lanzar CalificacionInvalidaException
                            tecmi.agregarMateria(mat);
                            calificacionValida = true;
                        } catch (CalificacionInvalidaException e) {
                            // 7. Captura de nuestra excepción personalizada
                            System.out.println("  [Error]: " + e.getMessage() + " Intenta de nuevo.");
                        } catch (InputMismatchException e) {
                            System.out.println("  [Error]: Debes ingresar un número válido.");
                            teclado.nextLine(); // Limpiar entrada incorrecta
                        }
                    }
                }

                tecmi.agregarEstudiante(est);
            }

            // 6. Mostrar reporte completo mediante la interfaz Imprimible
            tecmi.imprimir();

            // 9. Ejecutar análisis con Lambdas y Métodos de Referencia
            tecmi.analizarEstudiantes();

            // 8. Guardar y leer archivos con Byte Streams y Character Streams
            tecmi.guardarMateriasByteStream("materias_bytes.dat");
            tecmi.leerMateriasByteStream("materias_bytes.dat");

            tecmi.guardarEstudiantesCharStream("estudiantes_texto.txt");
            tecmi.leerEstudiantesCharStream("estudiantes_texto.txt");

        } catch (InputMismatchException e) {
            System.out.println("Error crítico de entrada: Se esperaba un valor numérico.");
        } catch (Exception e) {
            System.out.println("Ocurrió un error inesperado: " + e.getMessage());
        } finally {
            teclado.close();
        }
    }
}