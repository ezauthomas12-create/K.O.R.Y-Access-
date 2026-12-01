package src.service;

import src.dao.RegistroAccesoDAO;
import src.modelo.RegistroAcceso;
import src.conexion.ConexionArduino; // Si manejas la conexión aquí o la recibes por parámetro

public class AccesoService {

    private RegistroAccesoDAO accesoDAO;
    private ConexionArduino arduino; // Objeto para el puerto serie

    public AccesoService() {
        this.accesoDAO = new RegistroAccesoDAO();
        // Nota: Si prefieres manejar la conexión centralizada en el Main, 
        // puedes quitar las líneas de arduino de aquí para evitar abrir el puerto dos veces.
    }

    // Constructor opcional si quieres pasarle la conexión ya creada desde el Main
    public AccesoService(ConexionArduino arduino) {
        this.accesoDAO = new RegistroAccesoDAO();
        this.arduino = arduino;
    }

    /**
     * Procesa una checada simulada en el torniquete/lector biométrico.
     */
    public boolean procesarChecada(int idUsuario, int idArea, String metodo) {
        System.out.println("\n[SISTEMA] Leyendo credencial / biometría...");
        System.out.println("-> Usuario ID: " + idUsuario + " | Área ID: " + idArea + " | Método: " + metodo);

        RegistroAcceso evento = new RegistroAcceso(idUsuario, idArea, metodo);
        boolean registrado = accesoDAO.registrar(evento);

        if (registrado) {
            System.out.println("[ACCESO CONCEDIDO] Puerta desbloqueada.");
            if (arduino != null) {
                arduino.enviarDato("A"); // 🟢 Envía la letra 'A' para el LED verde
            }
        } else {
            System.out.println("[ACCESO DENEGADO] Puerta bloqueada.");
            if (arduino != null) {
                arduino.enviarDato("D"); // 🔴 Envía la letra 'D' para el LED rojo
            }
        }

        return registrado;
    }

    // Método para asociar la conexión de Arduino si la creas en el Main
    public void setArduino(ConexionArduino arduino) {
        this.arduino = arduino;
    }

    public void cerrarConexionArduino() {
        if (arduino != null) {
            arduino.desconectar();
        }
    }
}