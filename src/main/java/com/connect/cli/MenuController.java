package com.connect.cli;

import com.connect.common.Result;
import com.connect.domain.Contact;
import com.connect.serialization.ContactSerializer;
import com.connect.serialization.CsvContactSerializer;
import com.connect.serialization.JsonContactSerializer;
import com.connect.usecase.ContactManager;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

/**
 * Controlador del menú CLI.
 * Aplica SRP: única responsabilidad de manejar la interfaz de usuario.
 */
public class MenuController {
    private final ContactManager contactManager;
    private final ConsoleIO consoleIO;

    public MenuController(ContactManager contactManager, ConsoleIO consoleIO) {
        this.contactManager = contactManager;
        this.consoleIO = consoleIO;
    }

    public void run() {
        boolean running = true;
        while (running) {
            showMainMenu();
            int option = consoleIO.readInt("Seleccione una opción: ");
            consoleIO.println();

            switch (option) {
                case 1 -> createContact();
                case 2 -> listContacts();
                case 3 -> searchContacts();
                case 4 -> updateContact();
                case 5 -> deleteContact();
                case 6 -> exportContacts();
                case 7 -> importContacts();
                case 0 -> {
                    running = false;
                    consoleIO.println("¡Hasta luego!");
                }
                default -> consoleIO.printError("Opción inválida. Por favor seleccione una opción válida.");
            }

            if (running) {
                consoleIO.println();
                consoleIO.readLine("Presione Enter para continuar...");
                consoleIO.println();
            }
        }
    }

    private void showMainMenu() {
        consoleIO.println("=== CONNECT - Sistema de Gestión de Contactos ===");
        consoleIO.println("1. Crear contacto");
        consoleIO.println("2. Listar contactos");
        consoleIO.println("3. Buscar contacto");
        consoleIO.println("4. Actualizar contacto");
        consoleIO.println("5. Eliminar contacto");
        consoleIO.println("6. Exportar contactos");
        consoleIO.println("7. Importar contactos");
        consoleIO.println("0. Salir");
        consoleIO.println();
    }

    private void createContact() {
        consoleIO.println("--- Crear Nuevo Contacto ---");
        String nombre = consoleIO.readLine("Nombre: ");
        String telefono = consoleIO.readLine("Teléfono: ");
        String email = consoleIO.readLine("Email: ");
        String direccion = consoleIO.readLine("Dirección: ");
        String notas = consoleIO.readLine("Notas: ");

        Result<Contact> result = contactManager.createContact(
                nombre, telefono, email, direccion, notas);

        if (result.isSuccess()) {
            Contact contact = result.getValue();
            consoleIO.println("✓ Contacto creado exitosamente!");
            consoleIO.println("ID: " + contact.getId());
        } else {
            consoleIO.printError(result.getErrors().format());
        }
    }

    private void listContacts() {
        consoleIO.println("--- Lista de Contactos ---");
        List<Contact> contacts = contactManager.listAllContacts();

        if (contacts.isEmpty()) {
            consoleIO.println("No hay contactos registrados.");
        } else {
            consoleIO.println("Total de contactos: " + contacts.size());
            consoleIO.println();
            for (int i = 0; i < contacts.size(); i++) {
                printContact(i + 1, contacts.get(i));
            }
        }
    }

    private void searchContacts() {
        consoleIO.println("--- Buscar Contactos ---");
        String query = consoleIO.readLine("Ingrese nombre, email o teléfono a buscar: ");
        List<Contact> results = contactManager.searchContacts(query);

        if (results.isEmpty()) {
            consoleIO.println("No se encontraron contactos.");
        } else {
            consoleIO.println("Resultados encontrados: " + results.size());
            consoleIO.println();
            for (int i = 0; i < results.size(); i++) {
                printContact(i + 1, results.get(i));
            }
        }
    }

    private void updateContact() {
        consoleIO.println("--- Actualizar Contacto ---");
        String idStr = consoleIO.readLine("Ingrese el ID del contacto a actualizar: ");

        try {
            Long id = Long.parseLong(idStr.trim());
            var contactOpt = contactManager.findContactById(id);

            if (contactOpt.isEmpty()) {
                consoleIO.printError("Contacto no encontrado.");
                return;
            }

            Contact existing = contactOpt.get();
            consoleIO.println("Contacto actual:");
            printContactDetails(existing);
            consoleIO.println();
            consoleIO.println("Ingrese los nuevos valores (deje en blanco para mantener el valor actual):");

            String nombre = consoleIO.readLine("Nombre [" + existing.getNombre() + "]: ");
            String telefono = consoleIO.readLine("Teléfono [" + existing.getTelefono() + "]: ");
            String email = consoleIO.readLine("Email [" + existing.getEmail() + "]: ");
            String direccion = consoleIO.readLine("Dirección [" + existing.getDireccion() + "]: ");
            String notas = consoleIO.readLine("Notas [" + existing.getNotas() + "]: ");

            // Usar valores existentes si están en blanco
            nombre = nombre.trim().isEmpty() ? existing.getNombre() : nombre;
            telefono = telefono.trim().isEmpty() ? existing.getTelefono() : telefono;
            email = email.trim().isEmpty() ? existing.getEmail() : email;
            direccion = direccion.trim().isEmpty() ? existing.getDireccion() : direccion;
            notas = notas.trim().isEmpty() ? existing.getNotas() : notas;

            Result<Contact> result = contactManager.updateContact(id, nombre, telefono, email, direccion, notas);

            if (result.isSuccess()) {
                consoleIO.println("✓ Contacto actualizado exitosamente!");
            } else {
                consoleIO.printError(result.getErrors().format());
            }
        } catch (IllegalArgumentException e) {
            consoleIO.printError("ID inválido: " + idStr);
        }
    }

    private void deleteContact() {
        consoleIO.println("--- Eliminar Contacto ---");
        String idStr = consoleIO.readLine("Ingrese el ID del contacto a eliminar: ");

        try {
            Long id = Long.parseLong(idStr.trim());
            var contactOpt = contactManager.findContactById(id);

            if (contactOpt.isEmpty()) {
                consoleIO.printError("Contacto no encontrado.");
                return;
            }

            Contact contact = contactOpt.get();
            consoleIO.println("Contacto a eliminar:");
            printContactDetails(contact);
            consoleIO.println();

            if (consoleIO.confirm("¿Está seguro de eliminar este contacto?")) {
                Result<Contact> result = contactManager.deleteContact(id);
                if (result.isSuccess()) {
                    consoleIO.println("✓ Contacto eliminado exitosamente!");
                } else {
                    consoleIO.printError(result.getErrors().format());
                }
            } else {
                consoleIO.println("Operación cancelada.");
            }
        } catch (IllegalArgumentException e) {
            consoleIO.printError("ID inválido: " + idStr);
        }
    }

    private void exportContacts() {
        consoleIO.println("--- Exportar Contactos ---");
        consoleIO.println("1. JSON");
        consoleIO.println("2. CSV");
        int format = consoleIO.readInt("Seleccione formato: ");

        ContactSerializer serializer;
        switch (format) {
            case 1 -> serializer = new JsonContactSerializer();
            case 2 -> serializer = new CsvContactSerializer();
            default -> {
                consoleIO.printError("Formato inválido.");
                return;
            }
        }

        String filePath = consoleIO.readLine("Ruta del archivo (ej: export.json): ");
        if (filePath.trim().isEmpty()) {
            filePath = format == 1 ? "export.json" : "export.csv";
        }

        List<Contact> contacts = contactManager.listAllContacts();
        Result<String> result = serializer.serialize(contacts);

        if (result.isSuccess()) {
            try {
                Path path = Paths.get(filePath);
                Files.createDirectories(path.getParent() != null ? path.getParent() : Paths.get("."));
                Files.writeString(path, result.getValue(), java.nio.charset.StandardCharsets.UTF_8);
                consoleIO.println("✓ " + contacts.size() + " contactos exportados a: " + filePath);
            } catch (IOException e) {
                consoleIO.printError("Error al escribir archivo: " + e.getMessage());
            }
        } else {
            consoleIO.printError(result.getErrors().format());
        }
    }

    private void importContacts() {
        consoleIO.println("--- Importar Contactos ---");
        consoleIO.println("1. JSON");
        consoleIO.println("2. CSV");
        int format = consoleIO.readInt("Seleccione formato: ");

        ContactSerializer serializer;
        switch (format) {
            case 1 -> serializer = new JsonContactSerializer();
            case 2 -> serializer = new CsvContactSerializer();
            default -> {
                consoleIO.printError("Formato inválido.");
                return;
            }
        }

        String filePath = consoleIO.readLine("Ruta del archivo a importar: ");
        Path path = Paths.get(filePath);

        if (!Files.exists(path)) {
            consoleIO.printError("El archivo no existe: " + filePath);
            return;
        }

        try {
            String content = Files.readString(path, java.nio.charset.StandardCharsets.UTF_8);
            Result<List<Contact>> result = serializer.deserialize(content);

            if (result.isSuccess()) {
                List<Contact> contacts = result.getValue();
                consoleIO.println("Se encontraron " + contacts.size() + " contactos en el archivo.");

                if (contacts.isEmpty()) {
                    consoleIO.println("No hay contactos para importar.");
                    return;
                }

                if (consoleIO.confirm("¿Desea importar estos contactos?")) {
                    int imported = 0;
                    int errors = 0;

                    for (Contact contact : contacts) {
                        var createResult = contactManager.createContact(
                                contact.getNombre(),
                                contact.getTelefono(),
                                contact.getEmail(),
                                contact.getDireccion(),
                                contact.getNotas()
                        );

                        if (createResult.isSuccess()) {
                            imported++;
                        } else {
                            errors++;
                            consoleIO.println("Error al importar contacto " + contact.getNombre() + 
                                           ": " + createResult.getErrors().format());
                        }
                    }

                    consoleIO.println("✓ Importación completada: " + imported + " importados, " + errors + " errores.");
                } else {
                    consoleIO.println("Importación cancelada.");
                }
            } else {
                consoleIO.printError("Error al leer archivo: " + result.getErrors().format());
            }
        } catch (IOException e) {
            consoleIO.printError("Error al leer archivo: " + e.getMessage());
        }
    }

    private void printContact(int index, Contact contact) {
        consoleIO.println(index + ". " + contact.getNombre() + 
                         (contact.getEmail() != null ? " (" + contact.getEmail() + ")" : "") +
                         " - ID: " + contact.getId());
    }

    private void printContactDetails(Contact contact) {
        consoleIO.println("ID: " + contact.getId());
        consoleIO.println("Nombre: " + contact.getNombre());
        consoleIO.println("Teléfono: " + (contact.getTelefono() != null ? contact.getTelefono() : "N/A"));
        consoleIO.println("Email: " + (contact.getEmail() != null ? contact.getEmail() : "N/A"));
        consoleIO.println("Dirección: " + (contact.getDireccion() != null ? contact.getDireccion() : "N/A"));
        consoleIO.println("Notas: " + (contact.getNotas() != null ? contact.getNotas() : "N/A"));
        consoleIO.println("Creado: " + contact.getCreatedAt());
        consoleIO.println("Actualizado: " + contact.getUpdatedAt());
    }
}

