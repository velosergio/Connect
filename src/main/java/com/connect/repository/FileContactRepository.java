package com.connect.repository;

import com.connect.common.Result;
import com.connect.domain.Contact;
import com.connect.serialization.ContactSerializer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio que persiste contactos en archivos usando un serializador.
 * Aplica DIP: depende de ContactSerializer (abstracción), no de implementaciones concretas.
 * Aplica SRP: única responsabilidad de persistencia en archivos.
 */
public class FileContactRepository implements ContactRepository {
    private final Path filePath;
    private final ContactSerializer serializer;
    private final InMemoryContactRepository memoryRepo;

    public FileContactRepository(String filePath, ContactSerializer serializer) {
        this.filePath = Paths.get(filePath);
        this.serializer = serializer;
        this.memoryRepo = new InMemoryContactRepository();
        loadFromFile();
    }

    private void loadFromFile() {
        if (!Files.exists(filePath)) {
            ensureDirectoryExists();
            return;
        }

        try {
            String content = Files.readString(filePath);
            Result<List<Contact>> result = serializer.deserialize(content);
            
            if (result.isSuccess()) {
                long maxId = 0;
                for (Contact contact : result.getValue()) {
                    memoryRepo.save(contact);
                    if (contact.getId() != null && contact.getId() > maxId) {
                        maxId = contact.getId();
                    }
                }
                // Inicializar el contador de ID al máximo encontrado + 1
                if (maxId > 0) {
                    ((InMemoryContactRepository) memoryRepo).setNextId(maxId + 1);
                }
            }
        } catch (IOException e) {
            System.err.println("Error al cargar contactos desde archivo: " + e.getMessage());
        }
    }

    private void saveToFile() {
        try {
            ensureDirectoryExists();
            
            List<Contact> contacts = memoryRepo.findAll();
            Result<String> result = serializer.serialize(contacts);
            
            if (result.isFailure()) {
                throw new IOException("Error al serializar: " + result.getErrors().format());
            }

            // Escritura atómica: escribir a archivo temporal y luego renombrar
            Path tempFile = filePath.resolveSibling(filePath.getFileName() + ".tmp");
            Files.writeString(tempFile, result.getValue(), java.nio.charset.StandardCharsets.UTF_8);
            Files.move(tempFile, filePath, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        } catch (IOException e) {
            throw new RuntimeException("Error al guardar contactos en archivo: " + e.getMessage(), e);
        }
    }

    private void ensureDirectoryExists() {
        try {
            if (filePath.getParent() != null) {
                Files.createDirectories(filePath.getParent());
            }
        } catch (IOException e) {
            throw new RuntimeException("Error al crear directorio: " + e.getMessage(), e);
        }
    }

    @Override
    public Long save(Contact contact) {
        Long id = memoryRepo.save(contact);
        saveToFile();
        return id;
    }

    @Override
    public Long generateNextId() {
        return memoryRepo.generateNextId();
    }

    @Override
    public Optional<Contact> findById(Long id) {
        return memoryRepo.findById(id);
    }

    @Override
    public List<Contact> findByNombre(String nombre) {
        return memoryRepo.findByNombre(nombre);
    }

    @Override
    public Optional<Contact> findByEmail(String email) {
        return memoryRepo.findByEmail(email);
    }

    @Override
    public Optional<Contact> findByTelefono(String telefono) {
        return memoryRepo.findByTelefono(telefono);
    }

    @Override
    public List<Contact> findAll() {
        return memoryRepo.findAll();
    }

    @Override
    public boolean delete(Long id) {
        boolean deleted = memoryRepo.delete(id);
        if (deleted) {
            saveToFile();
        }
        return deleted;
    }

    @Override
    public int count() {
        return memoryRepo.count();
    }
}

