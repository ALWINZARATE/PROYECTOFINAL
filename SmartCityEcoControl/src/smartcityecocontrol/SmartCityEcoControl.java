/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package smartcityecocontrol;
import java.util.*;

//=====================================================
// SmartCity EcoControl - Proyecto basado en el Business Plan
//=====================================================
//Funcionalidades:
// - Registrar hogares
// - Registrar vehículos
// - Registrar sensores de tráfico
// - Mostrar reportes
// - Simular lectura de sensores
//
// Estructura:
//
//   SmartCityEcoControl (Main)
//   ├── Household
//   ├── Vehicle
//   ├── TrafficSensor
//   └── PlatformManager
// =====================================================
public class SmartCityEcoControl {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PlatformManager manager = new PlatformManager();
        int option;
        do {
            System.out.println("\n=========== SMARTCITY ECOCONTROL ===========");
            System.out.println("1. Registrar hogar");
            System.out.println("2. Registrar vehículo");
            System.out.println("3. Registrar sensor de tráfico");
            System.out.println("4. Ver hogares");
            System.out.println("5. Ver vehículos");
            System.out.println("6. Ver sensores");
            System.out.println("7. Simular datos de sensores");
            System.out.println("8. Reporte general del sistema");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");
            option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    System.out.println("\n--- Registro de Hogar ---");
                    System.out.print("ID del hogar: ");
                    String homeId = sc.nextLine();
                    System.out.print("Dirección: ");
                    String address = sc.nextLine();
                    System.out.print("Número de residentes: ");
                    int residents = sc.nextInt();
                    sc.nextLine();
                    manager.addHousehold(new Household(homeId, address, residents));
                    break;
                case 2:
                    System.out.println("\n--- Registro de Vehículo ---");
                    System.out.print("Placa: ");
                    String plate = sc.nextLine();
                    System.out.print("Marca: ");
                    String brand = sc.nextLine();
                    System.out.print("Año: ");
                    int year = sc.nextInt();
                    sc.nextLine();
                    manager.addVehicle(new Vehicle(plate, brand, year));
                    break;
                case 3:
                    System.out.println("\n--- Registro de Sensor ---");
                    System.out.print("ID del sensor: ");
                    String sensorId = sc.nextLine();
                    System.out.print("Zona de ubicación: ");
                    String zone = sc.nextLine();
                    manager.addSensor(new TrafficSensor(sensorId, zone));
                    break;
                case 4:
                    manager.showHouseholds();
                    break;
                case 5:
                    manager.showVehicles();
                    break;
                case 6:
                    manager.showSensors();
                    break;
                case 7:
                    manager.simulateSensorReadings();
                    break;
                case 8:
                    manager.showSystemReport();
                    break;
                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida.");
                    break;
            }
        } while (option != 0);
    }
}
// =====================================================
// CLASE Household – Representa un hogar registrado
// =====================================================
class Household {
    private String id;
    private String address;
    private int residents;
    public Household(String id, String address, int residents) {
        this.id = id;
        this.address = address;
        this.residents = residents;
    }
    public String getId() {
        return id;
    }
    public String toString() {
        return "Hogar ID: " + id +
               " | Dirección: " + address +
               " | Residentes: " + residents;
    }
}
// =====================================================
// CLASE Vehicle – Representa un vehículo registrado
// =====================================================
class Vehicle {
    private String plate;
    private String brand;
    private int year;
    public Vehicle(String plate, String brand, int year) {
        this.plate = plate;
        this.brand = brand;
        this.year = year;
    }
    public String getPlate() {
        return plate;
    }
    public String toString() {
        return "Placa: " + plate +
               " | Marca: " + brand +
               " | Año: " + year;
    }
}
// =====================================================
// CLASE TrafficSensor – Representa un sensor IoT de tráfico
// =====================================================
class TrafficSensor {
    private String id;
    private String zone;
    private Random random = new Random();
    public TrafficSensor(String id, String zone) {
        this.id = id;
        this.zone = zone;
    }
    public String getId() {
        return id;
    }
    // Simula lectura de tráfico: 0 a 100
    public int readTrafficLevel() {
        return random.nextInt(101);
    }
    public String toString() {
        return "Sensor ID: " + id +
               " | Zona: " + zone;
    }
}
// =====================================================
// CLASE PlatformManager – Administra todo el sistema
// =====================================================
class PlatformManager {
    private List<Household> households = new ArrayList<>();
    private List<Vehicle> vehicles = new ArrayList<>();
    private List<TrafficSensor> sensors = new ArrayList<>();
    // Métodos de registro
    public void addHousehold(Household h) {
        households.add(h);
        System.out.println("Hogar registrado correctamente.");
    }
    public void addVehicle(Vehicle v) {
        vehicles.add(v);
        System.out.println("Vehículo registrado correctamente.");
    }
    public void addSensor(TrafficSensor s) {
        sensors.add(s);
        System.out.println("Sensor registrado correctamente.");
    }
    // Métodos de visualización
    public void showHouseholds() {
        System.out.println("\n===== LISTA DE HOGARES =====");
        if (households.isEmpty()) System.out.println("No hay hogares registrados.");
        else households.forEach(h -> System.out.println(h.toString()));
    }
    public void showVehicles() {
        System.out.println("\n===== LISTA DE VEHÍCULOS =====");
        if (vehicles.isEmpty()) System.out.println("No hay vehículos registrados.");
        else vehicles.forEach(v -> System.out.println(v.toString()));
    }
    public void showSensors() {
        System.out.println("\n===== LISTA DE SENSORES =====");
        if (sensors.isEmpty()) System.out.println("No hay sensores registrados.");
        else sensors.forEach(s -> System.out.println(s.toString()));
    }
    // Simulación de lecturas
    public void simulateSensorReadings() {
        System.out.println("\n===== SIMULACIÓN DE TRÁFICO =====");
        if (sensors.isEmpty()) {
            System.out.println("No hay sensores instalados.");
            return;
        }
        for (TrafficSensor s : sensors) {
            int level = s.readTrafficLevel();
            System.out.println("Sensor " + s.getId() + " | Nivel de tráfico: " + level + "%");
            if (level > 70) {
                System.out.println("⚠ ALTO TRÁFICO DETECTADO en la zona.");
            }
        }
    }
    // Reporte general del sistema
    public void showSystemReport() {
        System.out.println("\n=========== REPORTE GENERAL ===========");
        System.out.println("Hogares registrados: " + households.size());
        System.out.println("Vehículos registrados: " + vehicles.size());
        System.out.println("Sensores instalados: " + sensors.size());
        System.out.println("========================================");

        // Relación con objetivos del Business Plan
        if (households.size() >= 10000) {
            System.out.println("✔ Objetivo alcanzado: 10,000 hogares registrados.");
        } else {
            System.out.println("✖ Meta de hogares no alcanzada.");
        }
        if (vehicles.size() >= 5000) {
            System.out.println("✔ Objetivo alcanzado: 5,000 vehículos registrados.");
        } else {
            System.out.println("✖ Meta de vehículos no alcanzada.");
        }
    }
}
