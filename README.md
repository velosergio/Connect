# Connect - Sistema de Gestión de Contactos

## Autores:

Estudiantes de 2do Semestre Ingenieria de Sistemas | CUN
- Oscar Gil
- Adrian Ortiz
- Sergio Veloza

Sistema de gestión integral de contactos personales y profesionales desarrollado en Java con principios SOLID.

## Características

- ✅ Operaciones CRUD completas (Crear, Leer, Actualizar, Eliminar)
- ✅ Validación robusta de datos (email, teléfono, campos obligatorios)
- ✅ Persistencia local en archivos JSON
- ✅ Exportación/Importación en formatos CSV y JSON
- ✅ Auditoría temporal (fechas de creación y actualización)
- ✅ Interfaz de línea de comandos (CLI) intuitiva
- ✅ Arquitectura modular basada en principios SOLID

## Requisitos

- Java 17 o superior
- Maven 3.6 o superior

## Compilación

```bash
mvn clean package
```

Esto generará un archivo JAR ejecutable en `target/connect-cli-1.0.0.jar`

## Ejecución

```bash
java -jar target/connect-cli-1.0.0.jar
```

O directamente con Maven:

```bash
mvn exec:java -Dexec.mainClass="com.connect.App"
```

## Estructura del Proyecto

```
connect/
├── src/
│   ├── main/java/com/connect/
│   │   ├── domain/          # Entidades del dominio
│   │   ├── repository/      # Repositorios (persistencia)
│   │   ├── validation/       # Validadores de datos
│   │   ├── serialization/   # Serializadores (JSON, CSV)
│   │   ├── usecase/         # Casos de uso (lógica de negocio)
│   │   ├── cli/             # Interfaz de línea de comandos
│   │   └── common/          # Utilidades comunes
│   └── test/java/           # Pruebas unitarias
├── data/                    # Archivos de persistencia (se crea automáticamente)
└── pom.xml                  # Configuración Maven
```

## Arquitectura SOLID

El proyecto aplica los principios SOLID:

- **SRP (Single Responsibility Principle)**: Cada clase tiene una única responsabilidad
- **OCP (Open/Closed Principle)**: Extensible sin modificar código existente
- **LSP (Liskov Substitution Principle)**: Implementaciones intercambiables
- **ISP (Interface Segregation Principle)**: Interfaces pequeñas y específicas
- **DIP (Dependency Inversion Principle)**: Dependencias de abstracciones, no implementaciones

## Uso

Al ejecutar la aplicación, se mostrará un menú interactivo:

1. **Crear contacto**: Permite agregar un nuevo contacto con validación
2. **Listar contactos**: Muestra todos los contactos almacenados
3. **Buscar contacto**: Busca por nombre, email o teléfono
4. **Actualizar contacto**: Modifica un contacto existente por ID
5. **Eliminar contacto**: Elimina un contacto con confirmación
6. **Exportar contactos**: Exporta a CSV o JSON
7. **Importar contactos**: Importa desde archivos CSV o JSON
0. **Salir**: Cierra la aplicación

## Persistencia

Los contactos se guardan automáticamente en `data/contacts.json` en formato JSON.

## Ejemplos de Uso

### Crear un contacto
```
Nombre: Juan Pérez
Teléfono: +57 300 123 4567
Email: juan@example.com
Dirección: Calle 123, Sincelejo
Notas: Cliente importante
```

### Exportar contactos
Seleccione la opción 6, elija formato (JSON o CSV) y especifique la ruta del archivo.

### Importar contactos
Seleccione la opción 7, elija formato y especifique la ruta del archivo a importar.

## Validaciones

- **Nombre**: Campo obligatorio
- **Email o Teléfono**: Al menos uno debe estar presente
- **Email**: Formato válido según RFC 5322 simplificado
- **Teléfono**: Entre 7 y 15 dígitos, permite +, espacios y guiones

## Desarrollo

### Ejecutar pruebas
```bash
mvn test
```

### Compilar sin ejecutar pruebas
```bash
mvn package -DskipTests
```

## Licencia

Proyecto académico - Uso educativo

