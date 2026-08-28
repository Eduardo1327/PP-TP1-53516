import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Actividad {

    private int id;
    private String titulo;
    private int cupoMaximo;
    private static final int CUPO_MINIMO = 1;
    private List<Inscripcion> inscripciones;

    public Actividad(int id, String titulo, int cupoMaximo) {
        this.id = id;
        this.titulo = titulo;

        if (cupoMaximo < CUPO_MINIMO) {
            this.cupoMaximo = CUPO_MINIMO;
        } else {
            this.cupoMaximo = cupoMaximo;
        }

        inscripciones = new ArrayList<>();
    }

    public Inscripcion inscribir(Estudiante estudiante) {
        if (inscripciones.size() >= cupoMaximo) {
            System.out.println("No hay cupo disponible para " + titulo);
            return null;
        }

        Inscripcion inscripcion = new Inscripcion(
                estudiante,
                LocalDate.now(),
                "ACTIVA"
        );

        inscripciones.add(inscripcion);
        return inscripcion;
    }

    public final void mostrarIdentificacion() {
        System.out.println("Actividad " + id + " - " + titulo + " - Tipo: " + getTipo());
    }

    public abstract double calcularCostoMateriales();

    public abstract String getTipo();

    public void mostrarInscripciones() {
        System.out.println("  Cupo maximo: " + cupoMaximo);
        System.out.println("  Inscriptos: " + inscripciones.size());

        for (Inscripcion inscripcion : inscripciones) {
            System.out.print("  ");
            inscripcion.mostrarDatos();
        }
    }
}
