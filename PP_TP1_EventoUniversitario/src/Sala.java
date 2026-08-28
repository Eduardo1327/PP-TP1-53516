public class Sala {

    private int id;
    private String nombre;

    public Sala(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public void mostrarDatos() {
        System.out.println("ID Sala: " + id);
        System.out.println("Nombre: " + nombre);
    }
}
