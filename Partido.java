import java.time.LocalDate;
import java.util.ArrayList;

public class Partido {

    // Atributos
    private LocalDate fecha;
    private String localidad;
    private String casa;
    private String retadores;
    private String tipoPartido;

    // Métodos
    // Constructor
    public Partido(LocalDate fecha, String localidad, String casa, String retadores, String tipoPartido) {
        this.fecha = fecha;
        this.localidad = localidad;
        this.casa = casa;
        this.retadores = retadores;
        this.tipoPartido = tipoPartido;
    }

    // Método para insertar un partido utilizando los equipos y la clase de partido.
    static public void insertarPartido(ArrayList<Partido> listaPartidos, ArrayList<Equipo> equipos, LocalDate fecha, String localidad, String casa, String retadores, String tipoPartido){
       // Variables temporales para el método y su verificación sobre los equipos.
        boolean equipoCasa = false;
        boolean equipoRetador = false;

    // Bucle for el cuál pasara por el arraylist de equipos los equipos ingresados para comprobar su existencia, si existen, cambiará el booleano a positivo.
        for (Equipo u : equipos){
            if (u.getNombreEquipo() .equalsIgnoreCase(casa)){
                equipoCasa = true;
            }
        if (u.getNombreEquipo() .equalsIgnoreCase(retadores)) {
            equipoRetador = true;

            }
        }

        // Si ambos equipos existen dentro de "equipos", se crea el partido con los parámetros de la clase de forma exitosa.
        if (equipoCasa && equipoRetador){
            listaPartidos.add(new Partido(fecha, localidad, casa, retadores, tipoPartido));
            System.out.println("Su partido se ha agregado exitosamente. ");
        }
        else { // Si algún equipo no existe o no se encuentra, muestra un mensaje que lo índica y no genera el partido.
            System.out.println("No se encuentra uno de los equipos descritos. ");
        }
    }

    // Getters
    public LocalDate getFecha() {
        return fecha;
    }

    public String getLocalidad() {
        return localidad;
    }

    public String getCasa() {
        return casa;
    }

    public String getRetadores() {
        return retadores;
    }

    public String getTipoPartido() {
        return tipoPartido;
    }

    // Setters
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public void setCasa(String casa) {
        this.casa = casa;
    }

    public void setRetadores(String retadores) {
        this.retadores = retadores;
    }

    public void setTipoPartido(String tipoPartido) {
        this.tipoPartido = tipoPartido;
    }

    // To string
    @Override
    public String toString() {
        return " Fecha: " + fecha +
                "\n Localidad: " + localidad +
                "\n Equipo Casa: " + casa +
                "\n Equipo Retadores: " + retadores +
                "\n Tipo de Partido: " + tipoPartido;
    }
}
