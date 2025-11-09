package com.connect;

import com.connect.cli.ConsoleIO;
import com.connect.cli.MenuController;
import com.connect.repository.ContactRepository;
import com.connect.repository.FileContactRepository;
import com.connect.serialization.ContactSerializer;
import com.connect.serialization.JsonContactSerializer;
import com.connect.usecase.ContactManager;
import com.connect.validation.CompositeValidator;
import com.connect.validation.DataValidator;
import com.connect.validation.EmailValidator;
import com.connect.validation.PhoneValidator;
import com.connect.validation.RequiredFieldsValidator;

import java.time.Clock;
import java.util.List;

/**
 * Punto de entrada principal de la aplicación Connect.
 * Configura las dependencias y arranca el sistema.
 */
public class App {
    public static void main(String[] args) {
        // Configuración de dependencias (Dependency Injection manual)
        Clock clock = Clock.systemDefaultZone();
        
        // Validadores compuestos
        List<DataValidator> validators = List.of(
            new RequiredFieldsValidator(),
            new EmailValidator(),
            new PhoneValidator()
        );
        CompositeValidator validator = new CompositeValidator(validators);
        
        // Repositorio con persistencia en archivo JSON
        ContactSerializer serializer = new JsonContactSerializer();
        ContactRepository repository = new FileContactRepository("data/contacts.json", serializer);
        
        // Caso de uso
        ContactManager contactManager = new ContactManager(repository, validator, clock);
        
        // Interfaz de usuario
        ConsoleIO consoleIO = new ConsoleIO();
        MenuController menuController = new MenuController(contactManager, consoleIO);
        
        // Ejecutar aplicación
        try {
            menuController.run();
        } finally {
            consoleIO.close();
        }
    }
}
