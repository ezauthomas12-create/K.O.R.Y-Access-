package src.conexion;

import com.fazecast.jSerialComm.SerialPort;
import java.io.PrintWriter;
import java.util.Scanner;

public class ConexionArduino {
    private SerialPort puerto;
    private PrintWriter salida;
    private Scanner entrada;

    // El parámetro recibe el nombre del puerto COM ("COM7", "COM3", etc.)
  public boolean conectar(String puertoNombre) {
    // ... código donde abres el puerto (por ejemplo, puerto.openPort()) ...
    
    // AGREGA ESTO para esperar a que el Arduino termine de reiniciarse:
    try {
        Thread.sleep(2000); // Espera 2 segundos a que el Arduino esté listo
        System.out.println("? Conectado con éxito al Arduino en " + puertoNombre);
        return true;
    } catch (InterruptedException e) {
        e.printStackTrace();
        return false;
    }
}

    // Método para enviar una señal al Arduino ('A' para autorizado, 'D' para denegado)
    public void enviarDato(String dato) {
        if (salida != null) {
            salida.print(dato);
            salida.flush();
            System.out.println("📤 Dato enviado al Arduino: " + dato);
        }
    }

    // Método para cerrar el puerto
    public void desconectar() {
        if (puerto != null && puerto.isOpen()) {
            puerto.closePort();
            System.out.println("🔌 Puerto desconectado.");
        }
    }
}