package src.main;

import src.dao.AreaDAO;
import src.dao.RegistroAccesoDAO;
import src.modelo.Area;
import src.modelo.RegistroAcceso;
import src.service.AccesoService;
import src.conexion.ConexionArduino;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        AccesoService accesoService = new AccesoService();
        RegistroAccesoDAO accesoDAO = new RegistroAccesoDAO();
        AreaDAO areaDAO = new AreaDAO();

        // Conexión al Arduino en el puerto COM7 que vimos en tu IDE de Arduino
       ConexionArduino arduino = new ConexionArduino();
       boolean puertoConectado = arduino.conectar("COM7"); // Única llamada

        boolean salir = false;

        // ... (el resto de tu código sigue igual hacia abajo)
        while (!salir) {
            System.out.println("\n==================================================");
            System.out.println("          K.O.R.Y. ACCESS - SISTEMA PRINCIPAL     ");
            System.out.println("==================================================");
            System.out.println("1. Simular checada de acceso (Torniquete)");
            System.out.println("2. Consultar Bitácora Completa");
            System.out.println("3. Filtrar Bitácora por ID de Usuario");
            System.out.println("4. Listar Áreas del sistema");
            System.out.println("5. Salir");
            System.out.print("Selecciona una opción: ");

            String opcionStr = scanner.nextLine();

            switch (opcionStr) {
                case "1":
                    System.out.println("\n--- SIMULADOR DE CHECADA BIOMÉTRICA ---");
                    System.out.print("Ingresa ID de Usuario: ");
                    int idUser = Integer.parseInt(scanner.nextLine());

                    System.out.print("Ingresa ID de Área: ");
                    int idArea = Integer.parseInt(scanner.nextLine());

                    System.out.print("Selecciona Método (1: Huella / 2: Rostro / 3: Tarjeta): ");
                    String metOpt = scanner.nextLine();
                    String metodo = "Huella";
                    if ("2".equals(metOpt)) metodo = "Rostro";
                    else if ("3".equals(metOpt)) metodo = "Tarjeta";

                    boolean autorizado = accesoService.procesarChecada(idUser, idArea, metodo);

                    if (autorizado) {
                        System.out.println("[ACCESO CONCEDIDO] Puerta desbloqueada.");
                        arduino.enviarDato("A");
                    } else {
                        System.out.println("[ACCESO DENEGADO] Puerta bloqueada.");
                        arduino.enviarDato("D");
                    }
                    break;
                case "2":
                    System.out.println("\n--- BITÁCORA DE ACCESOS RECIENTES ---");
                    List<RegistroAcceso> historial = accesoDAO.obtenerHistorial();
                    for (RegistroAcceso r : historial) {
                        System.out.println(r);
                    }
                    break;

                case "3":
                    System.out.print("\nIngresa el ID del usuario a consultar: ");
                    int busquedaId = Integer.parseInt(scanner.nextLine());
                    List<RegistroAcceso> accesosUsuario = accesoDAO.obtenerPorUsuario(busquedaId);
                    if (accesosUsuario.isEmpty()) {
                        System.out.println("No hay accesos registrados para el Usuario ID " + busquedaId);
                    } else {
                        System.out.println("\n--- Historial para Usuario ID " + busquedaId + " ---");
                        for (RegistroAcceso r : accesosUsuario) {
                            System.out.println(r);
                        }
                    }
                    break;

                case "4":
                    System.out.println("\n--- LISTADO DE ÁREAS REGISTRADAS ---");
                    List<Area> areas = areaDAO.obtenerTodas();
                    for (Area a : areas) {
                        System.out.println(a);
                    }
                    break;

                case "5":
                    System.out.println("\nSaliendo de K.O.R.Y. Access... ¡Hasta pronto!");
                    
                    // --- CIERRE SEGURO DEL PUERTO ARDUINO ---
                    if (puertoConectado) {
                        arduino.desconectar();
                    }
                    // ----------------------------------------
                    
                    salir = true;
                    break;

                default:
                    System.out.println("\n[!] Opción no válida. Intenta de nuevo.");
            }
        }

        scanner.close();
    }
}