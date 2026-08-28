import java.time.LocalDate;

public class Inscripcion {

    private Estudiante estudiante;
    private LocalDate fecha;
    private String estado;

    public Inscripcion(Estudiante estudiante, LocalDate fecha, String estado) {
        this.estudiante = estudiante;
        this.fecha = fecha;
        this.estado = estado;
    }

    public void mostrarDatos() {
        System.out.println(
                "Legajo: " + estudiante.getLegajo()
                + " - Nombre: " + estudiante.getNombre()
                + " - Fecha: " + fecha
                + " - Estado: " + estado
        );
    }
}
