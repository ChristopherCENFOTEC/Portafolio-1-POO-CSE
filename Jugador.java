public class Jugador extends Integrante{

    // Atributos
    private String posicion;
    private int numeroJug;
    private String titularidad;

    // Métodos
    // Constructor
    public Jugador(String nombre, int cedula, int numeroTelefonico, String direccion, String puesto, String contrasenia, String posicion, int numeroJug, String titularidad) {
        super(nombre, cedula, numeroTelefonico, direccion, puesto, contrasenia);
        this.posicion = posicion;
        this.numeroJug = numeroJug;
        this.titularidad = titularidad;
    }

    // Getters
    public String getPosicion() {
        return posicion;
    }

    public int getNumeroJug() {
        return numeroJug;
    }

    public String getTitularidad() {
        return titularidad;
    }

    // Setters
    public void setPosicion(String posicion) {
        this.posicion = posicion;
    }

    public void setNumeroJug(int numeroJug) {
        this.numeroJug = numeroJug;
    }

    public void setTitularidad(String titularidad) {
        this.titularidad = titularidad;
    }

    // To string
    @Override
    public String toString() {
        return " Nombre: " + nombre +
                "\n Cédula: " + cedula +
                "\n Número Telefónico: " + numeroTelefonico +
                "\n Dirección: " + direccion +
                "\n Puesto: " + puesto +
                "\n Contraseña: " + contrasenia +
                "\n Posición: " + posicion +
                "\n Número del Jugador: " + numeroJug +
                "\n Titularidad: " + titularidad;
    }
}
