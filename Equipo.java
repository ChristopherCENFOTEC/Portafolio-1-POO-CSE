public class Equipo {

    // Atributos
    private String nombreEquipo;
    private String institucion;
    private int ranking;
    private int cantidadMiembros;

    // Métodos
    // Constructor
    public Equipo(String nombreEquipo, String institucion, int ranking, int cantidadMiembros) {
        this.nombreEquipo = nombreEquipo;
        this.institucion = institucion;
        this.ranking = ranking;
        this.cantidadMiembros = cantidadMiembros;
    }

    // Getters
    public String getNombreEquipo() {
        return nombreEquipo;
    }

    public String getInstitucion() {
        return institucion;
    }

    public int getRanking() {
        return ranking;
    }

    public int getCantidadMiembros() {
        return cantidadMiembros;
    }

    // Setters
    public void setNombreEquipo(String nombreEquipo) {
        this.nombreEquipo = nombreEquipo;
    }

    public void setInstitucion(String institucion) {
        this.institucion = institucion;
    }

    public void setRanking(int ranking) {
        this.ranking = ranking;
    }

    public void setCantidadMiembros(int cantidadMiembros) {
        this.cantidadMiembros = cantidadMiembros;
    }

    // To string
    @Override
    public String toString() {
        return " Nombre: " + nombreEquipo +
                "\n Cédula: " + institucion +
                "\n Número Telefónico: " + ranking +
                "\n Dirección: " + cantidadMiembros;
    }
}
