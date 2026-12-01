package src.modelo;

public class Usuario {
    private int idUsuario;
    private String matricula;
    private String nombre;
    private String apellido;
    private String tipoUsuario;
    private int semestre;

    public Usuario() {}

    // Constructor completo (con ID y matrícula)
    public Usuario(int idUsuario, String matricula, String nombre, String apellido, String tipoUsuario, int semestre) {
        this.idUsuario = idUsuario;
        this.matricula = matricula;
        this.nombre = nombre;
        this.apellido = apellido;
        this.tipoUsuario = tipoUsuario;
        this.semestre = semestre;
    }

    // Constructor para nuevos registros (sin ID)
    public Usuario(String matricula, String nombre, String apellido, String tipoUsuario, int semestre) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.apellido = apellido;
        this.tipoUsuario = tipoUsuario;
        this.semestre = semestre;
    }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public String getMatricula() { return matricula; }
    public void setMatricula(String matricula) { this.matricula = matricula; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getTipoUsuario() { return tipoUsuario; }
    public void setTipoUsuario(String tipoUsuario) { this.tipoUsuario = tipoUsuario; }

    public int getSemestre() { return semestre; }
    public void setSemestre(int semestre) { this.semestre = semestre; }

    @Override
    public String toString() {
        return "ID: " + idUsuario + " | Matrícula: " + matricula + " | Nombre: " + nombre + " " + apellido + " | Tipo: " + tipoUsuario + " | Semestre: " + semestre;
    }
}