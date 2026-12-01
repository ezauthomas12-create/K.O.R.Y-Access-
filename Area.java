package src.modelo;

public class Area {
    private int idArea;
    private String nombreArea;
    private String ubicacion;

    public Area() {}

    public Area(int idArea, String nombreArea, String ubicacion) {
        this.idArea = idArea;
        this.nombreArea = nombreArea;
        this.ubicacion = ubicacion;
    }

    public Area(String nombreArea, String ubicacion) {
        this.nombreArea = nombreArea;
        this.ubicacion = ubicacion;
    }

    public int getIdArea() { return idArea; }
    public void setIdArea(int idArea) { this.idArea = idArea; }

    public String getNombreArea() { return nombreArea; }
    public void setNombreArea(String nombreArea) { this.nombreArea = nombreArea; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    @Override
    public String toString() {
        return "ID Area: " + idArea + " | Nombre: " + nombreArea + " | Ubicación: " + ubicacion;
    }
}