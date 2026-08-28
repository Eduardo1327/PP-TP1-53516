import java.util.ArrayList;
import java.util.List;

public class App {

    public static void main(String[] args) {

        // a. Registramos 3 estudiantes
        List<Estudiante> estudiantes = new ArrayList<>();

        Estudiante estudiante1 = new Estudiante("1001", "Juan Perez");
        Estudiante estudiante2 = new Estudiante("1002", "Maria Gonzalez");
        Estudiante estudiante3 = new Estudiante("1003", "Pedro Rodriguez");

        estudiantes.add(estudiante1);
        estudiantes.add(estudiante2);
        estudiantes.add(estudiante3);

        // b. Construimos 1 evento
        EventoUniversitario evento = new EventoUniversitario(
                "E001",
                "Jornada de Programacion",
                10000,
                false
        );

        // c. Creamos y asignamos una sala
        Sala sala = new Sala(1, "Sala de Informatica");
        evento.asignarSala(sala);

        // d. Creamos una Charla y un Taller
        evento.crearActividad(101, "Introduccion a Java", 30, "Charla");
        evento.crearActividad(102, "Programacion Orientada a Objetos", 25, "Taller");

        // e. Inscribimos 2 estudiantes en la Charla y 2 en el Taller
        Actividad charla = evento.getActividad(0);
        Actividad taller = evento.getActividad(1);

        charla.inscribir(estudiante1);
        charla.inscribir(estudiante2);

        taller.inscribir(estudiante2);
        taller.inscribir(estudiante3);

        // f. Mostramos el resumen del evento y sus actividades
        evento.mostrarDatos();

        // g. Mostramos el total de eventos creados
        System.out.println("\n========================================");
        System.out.println("Total de eventos creados: " + EventoUniversitario.getCantidadEventos());
        System.out.println("========================================");
    }
}
