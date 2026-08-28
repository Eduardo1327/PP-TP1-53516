import java.util.ArrayList;
import java.util.List;

public class EventoUniversitario {

    private final String id;
    private String titulo;
    private double costoBase;
    private boolean gratuito;
    private static int cantidadEventos = 0;

    private Sala sala;
    private List<Actividad> actividades;

    public EventoUniversitario(String id, String titulo, double costoBase, boolean gratuito) {
        this.id = id;
        this.titulo = titulo;
        this.costoBase = costoBase;
        this.gratuito = gratuito;
        this.actividades = new ArrayList<>();
        cantidadEventos++;
    }

    public EventoUniversitario(EventoUniversitario otro) {
        this.id = otro.id;
        this.titulo = otro.titulo;
        this.costoBase = otro.costoBase;
        this.gratuito = otro.gratuito;
        this.sala = otro.sala;
        this.actividades = new ArrayList<>(otro.actividades);
        cantidadEventos++;
    }

    public double calcularCostoEstimado() {
        if (gratuito) {
            return 0;
        }

        double costoTotal = costoBase;

        for (Actividad actividad : actividades) {
            costoTotal += actividad.calcularCostoMateriales();
        }

        return costoTotal * 1.21;
    }

    public void asignarSala(Sala sala) {
        this.sala = sala;
    }

    public void crearActividad(int id, String titulo, int cupo, String tipo) {
        if (tipo.equalsIgnoreCase("Charla")) {
            Charla charla = new Charla(id, titulo, cupo, "Ing. Ana Gomez");
            actividades.add(charla);
        } else if (tipo.equalsIgnoreCase("Taller")) {
            Taller taller = new Taller(id, titulo, cupo, true);
            actividades.add(taller);
        } else {
            System.out.println("Tipo de actividad incorrecto: " + tipo);
        }
    }

    public void mostrarDatos() {
        System.out.println("========================================");
        System.out.println("EVENTO UNIVERSITARIO");
        System.out.println("========================================");
        System.out.println("ID: " + id);
        System.out.println("Titulo: " + titulo);
        System.out.println("Costo base: $" + costoBase);
        System.out.println("Gratuito: " + gratuito);

        System.out.println("\nSala:");
        if (sala != null) {
            sala.mostrarDatos();
        } else {
            System.out.println("No tiene sala asignada.");
        }

        System.out.println("\nCosto estimado: $" + calcularCostoEstimado());

        System.out.println("\nACTIVIDADES:");
        for (Actividad actividad : actividades) {
            actividad.mostrarIdentificacion();
            actividad.mostrarInscripciones();
        }
    }

    public Actividad getActividad(int posicion) {
        return actividades.get(posicion);
    }

    public static int getCantidadEventos() {
        return cantidadEventos;
    }
}
