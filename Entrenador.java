import java.util.ArrayList;

public class Entrenador extends Integrante{

    // Atributos
    private double salario;
    private String titulacion;
    private String experiencia;
    private int idEntrenador;

    // Métodos
    // Constructor
    public Entrenador(String nombre, int cedula, int numeroTelefonico, String direccion, String puesto, String contrasenia, double salario, String titulacion, String experiencia, int idEntrenador) {
        super(nombre, cedula, numeroTelefonico, direccion, puesto, contrasenia);
        this.salario = salario;
        this.titulacion = titulacion;
        this.experiencia = experiencia;
        this.idEntrenador = idEntrenador;
    }

    // Getter
    public double getSalario() {
        return salario;
    }

    public String getTitulacion() {
        return titulacion;
    }

    public String getExperiencia() {
        return experiencia;
    }

    public int getIdEntrenador() {
        return idEntrenador;
    }

    // Setter
    public void setSalario(double salario) {
        this.salario = salario;
    }

    public void setTitulacion(String titulacion) {
        this.titulacion = titulacion;
    }

    public void setExperiencia(String experiencia) {
        this.experiencia = experiencia;
    }

    public void setIdEntrenador(int idEntrenador) {
        this.idEntrenador = idEntrenador;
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
                "\n Salario: " + salario +
                "\n Experiencia: " + experiencia +
                "\n ID Entrenador: " + idEntrenador;
    }
}
