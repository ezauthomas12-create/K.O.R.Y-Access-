package src.modelo;

import java.sql.Timestamp;

public class RegistroAcceso {
    private int idRegistro;
    private int idUsuario;
    private int idArea;
    private String metodo;
    private Timestamp fechaHora;

    public RegistroAcceso() {}

    public RegistroAcceso(int idRegistro, int idUsuario, int idArea, String metodo, Timestamp fechaHora) {
        this.idRegistro = idRegistro;
        this.idUsuario = idUsuario;
        this.idArea = idArea;
        this.metodo = metodo;
        this.fechaHora = fechaHora;
    }

    public RegistroAcceso(int idUsuario, int idArea, String metodo) {
        this.idUsuario = idUsuario;
        this.idArea = idArea;
        this.metodo = metodo;
    }

    public int getIdRegistro() { return idRegistro; }
    public void setIdRegistro(int idRegistro) { this.idRegistro = idRegistro; }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public int getIdArea() { return idArea; }
    public void setIdArea(int idArea) { this.idArea = idArea; }

    public String getMetodo() { return metodo; }
    public void setMetodo(String metodo) { this.metodo = metodo; }

    public Timestamp getFechaHora() { return fechaHora; }
    public void setFechaHora(Timestamp fechaHora) { this.fechaHora = fechaHora; }

    @Override
    public String toString() {
        return "Registro #" + idRegistro + " | Usuario ID: " + idUsuario + " | Area ID: " + idArea + " | Método: " + metodo + " | Fecha: " + fechaHora;
    }
}