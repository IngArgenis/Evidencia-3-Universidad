import java.util.ArrayList;

// Clase Estudiante que hereda de Persona (Herencia)
public class Estudiante extends Persona {
    private ArrayList<Materia> calificaciones;

    public Estudiante(String nombre, int edad) {
        super(nombre, edad);
        this.calificaciones = new ArrayList<>();
    }

    public ArrayList<Materia> getCalificaciones() {
        return calificaciones;
    }

    // 4 y 7. Método para agregar calificaciones validando que estén entre 0 y 100
    public void agregarCalificacion(Materia materia) throws CalificacionInvalidaException {
        if (materia.getCalificacion() < 0 || materia.getCalificacion() > 100) {
            throw new CalificacionInvalidaException(
                "La calificación " + materia.getCalificacion() + " en " + materia.getNombreMateria() + " no es válida (debe ser de 0 a 100)."
            );
        }
        calificaciones.add(materia);
    }

    // 4. Método para calcular el promedio del estudiante
    public double calcularPromedio() {
        if (calificaciones.isEmpty()) {
            return 0.0;
        }
        double suma = 0;
        for (Materia m : calificaciones) {
            suma += m.getCalificacion();
        }
        return suma / calificaciones.size();
    }

    // 4 y 5. Polimorfismo al implementar el método abstracto de Persona
    @Override
    public void mostrarInformacion() {
        System.out.println("Estudiante: " + getNombre() + " | Edad: " + getEdad() + " años");
        System.out.println("Materias cursadas:");
        for (Materia m : calificaciones) {
            System.out.println("  - " + m.getNombreMateria() + ": " + m.getCalificacion());
        }
        System.out.printf("Promedio general: %.2f\n", calcularPromedio());
        System.out.println("----------------------------------------");
    }

    @Override
    public String toString() {
        return getNombre() + " (Edad: " + getEdad() + ", Promedio: " + String.format("%.2f", calcularPromedio()) + ")";
    }
}