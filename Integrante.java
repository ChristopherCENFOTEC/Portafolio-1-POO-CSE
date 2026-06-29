import java.util.ArrayList;
import java.util.Scanner;

abstract class Integrante {

        Scanner scan = new Scanner(System.in);

        // Atributos
        protected String nombre;
        protected int cedula;
        protected int numeroTelefonico;
        protected String direccion;
        protected String puesto;
        protected String contrasenia;

        // Métodos
        // Constructor
    public Integrante(String nombre, int cedula, int numeroTelefonico, String direccion, String puesto, String contrasenia) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.numeroTelefonico = numeroTelefonico;
        this.direccion = direccion;
        this.puesto = puesto;
        this.contrasenia = contrasenia;
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public int getCedula() {
        return cedula;
    }

    public int getNumeroTelefonico() {
        return numeroTelefonico;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getPuesto() {
        return puesto;
    }

    public String getContrasenia() {
        return contrasenia;
    }

    // Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCedula(int cedula) {
        this.cedula = cedula;
    }

    public void setNumeroTelefonico(int numeroTelefonico) {
        this.numeroTelefonico = numeroTelefonico;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }

    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    // Método de login, el cuál distingue a los entrenadores de los jugadores.
    public Integrante login(ArrayList<Integrante> Usuarios) {
            System.out.println("Ingrese su cedula por favor: ");
            int id = scan.nextInt();
            System.out.println("Ingrese su contraseña: ");
            String contra = scan.next();

            for (Integrante u : Usuarios) {
                if (u.getCedula() == id && u.getContrasenia().equals(contra)) {
                    System.out.println("Inicio de sesión exitoso. Bienvenido " + u.getNombre());
                    return u;
                }
            }
            System.out.println("Acceso denegado. ");
            return null;
        }
}
