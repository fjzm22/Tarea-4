import java.io.*;
import java.util.*;

public class AddressBook {
    private HashMap<String, String> contacts;  // <Número, Nombre>
    private String filePath;

    public AddressBook(String filePath) {
        this.filePath = filePath;
        this.contacts = new HashMap<>();
        load(); // carga los contactos existentes al iniciar
    }

    // Cargar contactos desde archivo CSV
    public void load() {
        contacts.clear();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 2) {
                    String number = data[0].trim();
                    String name = data[1].trim();
                    contacts.put(number, name);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Archivo no encontrado, se creará uno nuevo al guardar.");
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }

    // Guardar contactos en archivo CSV
    public void save() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(filePath))) {
            for (Map.Entry<String, String> entry : contacts.entrySet()) {
                bw.write(entry.getKey() + "," + entry.getValue());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo: " + e.getMessage());
        }
    }

    // Mostrar contactos
    public void list() {
        System.out.println("Contactos:");
        for (Map.Entry<String, String> entry : contacts.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    // Crear nuevo contacto
    public void create(Scanner sc) {
        System.out.print("Ingrese el número telefónico: ");
        String number = sc.nextLine().trim();
        if (contacts.containsKey(number)) {
            System.out.println("Ese número ya existe en la agenda.");
            return;
        }
        System.out.print("Ingrese el nombre del contacto: ");
        String name = sc.nextLine().trim();
        contacts.put(number, name);
        save();
        System.out.println("Contacto agregado correctamente.");
    }

    // Eliminar contacto
    public void delete(Scanner sc) {
        System.out.print("Ingrese el número a eliminar: ");
        String number = sc.nextLine().trim();
        if (contacts.remove(number) != null) {
            save();
            System.out.println("Contacto eliminado.");
        } else {
            System.out.println("Número no encontrado en la agenda.");
        }
    }

    // Menú interactivo
    public void menu() {
        Scanner sc = new Scanner(System.in);
        int option;
        do {
            System.out.println("\n--- Agenda Telefónica ---");
            System.out.println("1. Listar contactos");
            System.out.println("2. Crear contacto");
            System.out.println("3. Eliminar contacto");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            
            try {
                option = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                option = 0;
            }

            switch (option) {
                case 1 -> list();
                case 2 -> create(sc);
                case 3 -> delete(sc);
                case 4 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida.");
            }
        } while (option != 4);
        sc.close();
    }

    // Método main para ejecutar
    public static void main(String[] args) {
        AddressBook ab = new AddressBook("agenda.csv");
        ab.menu();
    }
}