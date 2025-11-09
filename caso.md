# Connect - Sistema de Gestión de Contactos

## ¿Qué es Connect?

Connect es una **agenda digital** que te permite guardar, organizar y gestionar todos tus contactos personales y profesionales de manera sencilla y segura. Imagina que es como una libreta de direcciones moderna, pero guardada en tu computadora.

A diferencia de las agendas físicas, Connect te permite:
- Buscar contactos instantáneamente
- Actualizar información fácilmente
- Guardar múltiples datos de cada persona
- Exportar tus contactos para respaldarlos
- Importar contactos desde otros sistemas

---

## ¿Para qué sirve?

### Casos de uso cotidianos:

1. **Gestión personal**: Guarda los datos de tus amigos, familiares, colegas y conocidos en un solo lugar.

2. **Negocios pequeños**: Mantén organizados los contactos de clientes, proveedores y socios comerciales.

3. **Respaldo de información**: Exporta tus contactos para tener una copia de seguridad en caso de problemas con tu computadora.

4. **Organización profesional**: Lleva un registro detallado de personas con las que trabajas, incluyendo notas importantes sobre cada contacto.

5. **Migración de datos**: Importa contactos desde otros sistemas o archivos para centralizar toda tu información.

---

## Características principales

### 1. Guardar Contactos (Crear)

Cuando creas un contacto en Connect, puedes guardar:
- **Nombre**: El nombre completo de la persona (obligatorio)
- **Teléfono**: Número de contacto (móvil, fijo, etc.)
- **Email**: Dirección de correo electrónico
- **Dirección**: Dirección física o postal
- **Notas**: Información adicional que quieras recordar (ej: "Es alérgico a los frutos secos", "Cliente preferencial", etc.)

**Requisitos importantes**:
- Debes ingresar al menos un nombre
- Debes proporcionar al menos un teléfono O un email (no necesitas ambos, pero al menos uno)

### 2. Ver Contactos (Listar)

Puedes ver todos tus contactos guardados en una lista organizada. Cada contacto muestra:
- Su número de identificación (ID) único
- Nombre
- Email (si está disponible)
- Información básica para identificarlo rápidamente

### 3. Buscar Contactos

Connect te permite buscar contactos de tres maneras:
- **Por nombre**: Busca cualquier parte del nombre (por ejemplo, si buscas "Juan", encontrará "Juan Pérez", "Juan Carlos", etc.)
- **Por email**: Busca el email exacto
- **Por teléfono**: Busca el número de teléfono

La búsqueda es inteligente: no importa si escribes en mayúsculas o minúsculas, el sistema encontrará lo que buscas.

### 4. Actualizar Contactos

Si cambia la información de un contacto (por ejemplo, se mudó o cambió de teléfono), puedes actualizarlo fácilmente:
1. Buscas el contacto por su ID
2. Ves la información actual
3. Ingresas solo los datos que quieres cambiar (los demás se mantienen igual)
4. El sistema actualiza automáticamente la fecha de modificación

### 5. Eliminar Contactos

Puedes eliminar contactos que ya no necesitas. Por seguridad, el sistema te pide confirmación antes de eliminar, para evitar borrados accidentales.

### 6. Exportar Contactos

La exportación te permite crear una copia de todos tus contactos en un archivo. Esto es útil para:
- **Hacer respaldos**: Guardar una copia de seguridad
- **Compartir datos**: Enviar tus contactos a otra persona
- **Usar en otros sistemas**: Importar tus contactos en otras aplicaciones

Puedes exportar en dos formatos:
- **JSON**: Formato moderno que conserva toda la información detallada
- **CSV**: Formato de tabla que se puede abrir en Excel o Google Sheets

### 7. Importar Contactos

La importación te permite cargar contactos desde un archivo. Esto es útil cuando:
- Recuperas un respaldo anterior
- Migras contactos desde otro sistema
- Recibes una lista de contactos de otra persona

El sistema valida cada contacto durante la importación y te informa cuántos se importaron correctamente y cuántos tuvieron errores.

---

## ¿Cómo funciona internamente?

### Organización del sistema

Connect está organizado como una empresa bien estructurada, donde cada "departamento" tiene una función específica:

#### 1. **Departamento de Almacenamiento** (Repository)
- Se encarga de guardar y recuperar los contactos
- Mantiene los datos organizados y accesibles
- Puede trabajar con archivos en disco o en memoria (para pruebas)

#### 2. **Departamento de Validación** (Validation)
- Verifica que los datos ingresados sean correctos
- Comprueba que los emails tengan formato válido
- Verifica que los teléfonos tengan el formato correcto
- Asegura que se cumplan los requisitos mínimos (nombre, email o teléfono)

#### 3. **Departamento de Negocios** (Use Case)
- Coordina todas las operaciones
- Aplica las reglas de negocio (por ejemplo, no permitir emails duplicados)
- Orquesta la validación y el almacenamiento
- Maneja la lógica de búsqueda y actualización

#### 4. **Departamento de Formatos** (Serialization)
- Convierte los contactos a diferentes formatos (JSON, CSV)
- Permite exportar e importar datos
- Se encarga de que los datos se guarden correctamente en archivos

#### 5. **Departamento de Interfaz** (CLI)
- Es la "cara" del sistema que ve el usuario
- Muestra los menús y opciones
- Captura la información que ingresa el usuario
- Presenta los resultados de manera clara

### Flujo de una operación típica

Cuando creas un contacto, esto es lo que sucede "detrás de escena":

1. **Entrada**: El usuario ingresa los datos del contacto (nombre, teléfono, email, etc.)

2. **Validación**: El sistema verifica que:
   - El nombre no esté vacío
   - El email tenga formato correcto (si se proporciona)
   - El teléfono tenga el formato correcto (si se proporciona)
   - Haya al menos un email o un teléfono

3. **Verificación de duplicados**: El sistema comprueba que no exista otro contacto con el mismo email o teléfono

4. **Asignación de ID**: Se le asigna un número único de identificación al contacto

5. **Registro de fecha**: Se guarda la fecha y hora de creación

6. **Almacenamiento**: El contacto se guarda en el archivo de datos

7. **Confirmación**: Se le informa al usuario que el contacto se creó exitosamente

### Persistencia de datos

Los contactos se guardan en un archivo llamado `contacts.json` ubicado en la carpeta `data/`. Este archivo:
- Se crea automáticamente la primera vez que guardas un contacto
- Se actualiza cada vez que agregas, modificas o eliminas un contacto
- Conserva toda la información, incluyendo fechas de creación y actualización
- Está en formato JSON, que es un formato estándar y legible

**Seguridad de datos**: El sistema utiliza una técnica llamada "escritura atómica" para evitar la pérdida de datos. Esto significa que:
- Primero escribe los datos en un archivo temporal
- Solo cuando la escritura es exitosa, reemplaza el archivo original
- Si algo falla, el archivo original permanece intacto

---

## Validaciones y reglas

### Validaciones de datos

Connect valida automáticamente los datos que ingresas para asegurar que sean correctos:

#### Validación de nombre
- **Requisito**: El nombre es obligatorio
- **Qué verifica**: Que no esté vacío

#### Validación de email
- **Requisito**: El email es opcional, pero si se proporciona, debe ser válido
- **Qué verifica**: 
  - Que tenga el formato correcto (ejemplo: `usuario@dominio.com`)
  - Que contenga el símbolo @
  - Que tenga un dominio válido (con punto y extensión)

#### Validación de teléfono
- **Requisito**: El teléfono es opcional, pero si se proporciona, debe ser válido
- **Qué verifica**:
  - Que tenga entre 7 y 15 dígitos (estándar internacional)
  - Que pueda incluir símbolos como +, espacios, guiones y paréntesis
  - Ejemplos válidos: `+57 300 123 4567`, `(57) 300-123-4567`, `3001234567`

#### Regla de email o teléfono
- **Requisito**: Debes proporcionar al menos un email O un teléfono
- **Razón**: Necesitas al menos una forma de contactar a la persona

### Prevención de duplicados

Connect no permite tener contactos duplicados:
- **Email único**: No puedes tener dos contactos con el mismo email
- **Teléfono único**: No puedes tener dos contactos con el mismo teléfono
- **Razón**: Evita confusiones y mantiene la información organizada

Si intentas crear un contacto con un email o teléfono que ya existe, el sistema te informará del error y te pedirá que uses datos diferentes.

---

## Manejo de errores

Connect está diseñado para manejar errores de manera amigable:

### Errores de validación
Cuando ingresas datos incorrectos, el sistema:
- Te muestra exactamente qué está mal
- Te indica cómo corregirlo
- No pierde la información que ya ingresaste (solo los datos incorrectos)

### Errores de archivo
Si hay problemas al guardar o cargar archivos:
- El sistema te informa del problema
- Intenta recuperarse automáticamente
- No pierde datos si es posible evitarlo

### Mensajes claros
Todos los mensajes de error están escritos en lenguaje claro, no en código técnico, para que puedas entender qué pasó y cómo solucionarlo.

---

## Ventajas de Connect

### 1. Organización
- Todos tus contactos en un solo lugar
- Búsqueda rápida y eficiente
- Información estructurada y consistente

### 2. Seguridad
- Respaldos automáticos mediante exportación
- Validación de datos para evitar errores
- Escritura segura de archivos

### 3. Flexibilidad
- Puedes exportar e importar datos
- Múltiples formatos de archivo (JSON, CSV)
- Fácil migración a otros sistemas

### 4. Auditoría
- Registro de cuándo se creó cada contacto
- Registro de cuándo se actualizó cada contacto
- Historial completo de cambios

### 5. Escalabilidad
- Puede manejar desde unos pocos contactos hasta miles
- Búsqueda eficiente incluso con muchos contactos
- Organización automática de datos

### 6. Portabilidad
- Los datos se guardan en archivos estándar
- Puedes mover los archivos entre computadoras
- Compatible con otros sistemas que usen JSON o CSV

---

## Limitaciones actuales

### Lo que Connect NO hace (por ahora):

1. **No es una aplicación web**: Solo funciona desde la línea de comandos (terminal)
2. **No tiene interfaz gráfica**: No tiene botones ni ventanas, solo texto
3. **No sincroniza en la nube**: Los datos solo se guardan localmente en tu computadora
4. **No tiene categorías o etiquetas**: No puedes organizar contactos en grupos
5. **No tiene fotos**: No puedes guardar imágenes de los contactos
6. **No envía emails o mensajes**: Solo almacena información, no se comunica

### Lo que podría agregarse en el futuro:

- Interfaz gráfica con ventanas y botones
- Sincronización en la nube
- Categorías y etiquetas para organizar contactos
- Búsqueda avanzada con múltiples criterios
- Integración con sistemas de email
- Aplicación móvil

---

## Casos de uso detallados

### Caso 1: Usuario personal

**María** quiere organizar los contactos de su familia y amigos. Usa Connect para:
- Guardar los números de teléfono de sus familiares
- Registrar las direcciones de sus amigos para enviar invitaciones
- Mantener notas sobre preferencias (ej: "A Juan no le gusta el chocolate")
- Exportar sus contactos cada mes como respaldo

**Beneficio**: Tiene toda su información de contactos organizada y respaldada.

### Caso 2: Pequeño negocio

**Carlos** tiene una tienda pequeña y necesita gestionar contactos de clientes y proveedores. Usa Connect para:
- Guardar información de clientes frecuentes
- Registrar datos de proveedores
- Mantener notas sobre pedidos o preferencias de clientes
- Importar una lista de clientes desde un archivo Excel (CSV)

**Beneficio**: Organiza su negocio y mantiene buenas relaciones con clientes y proveedores.

### Caso 3: Profesional independiente

**Ana** es consultora y trabaja con muchos clientes. Usa Connect para:
- Mantener un registro de todos sus clientes
- Guardar información de contacto y notas sobre proyectos
- Buscar rápidamente información de clientes
- Exportar contactos para compartirlos con su asistente

**Beneficio**: Mantiene organizada su red profesional y accede rápidamente a información importante.

### Caso 4: Migración de datos

**Roberto** quiere migrar sus contactos desde su teléfono antiguo a un nuevo sistema. Usa Connect para:
- Exportar sus contactos desde el teléfono en formato CSV
- Importarlos en Connect
- Validar que todos los contactos se importaron correctamente
- Exportarlos en formato JSON para usar en otro sistema

**Beneficio**: Migra sus datos sin perder información y mantiene todo organizado.

---

## Conceptos importantes explicados de manera simple

### ¿Qué es un ID?

Un **ID** (Identificador) es como el número de documento de un contacto. Es único para cada contacto y nunca cambia, incluso si actualizas otros datos. Es como el DNI de una persona: aunque cambie de nombre o dirección, su número de documento sigue siendo el mismo.

### ¿Qué es la persistencia?

**Persistencia** significa que los datos se guardan permanentemente. Cuando cierras Connect y lo vuelves a abrir, todos tus contactos siguen ahí. Es como escribir en un cuaderno: aunque cierres el cuaderno, lo que escribiste sigue ahí cuando lo vuelves a abrir.

### ¿Qué es la validación?

**Validación** es como un inspector que revisa que todo esté correcto antes de guardar. Por ejemplo, si intentas guardar un email sin el símbolo @, el validador te dice "esto no es un email válido" antes de guardarlo.

### ¿Qué es la exportación/importación?

- **Exportar**: Es como hacer una fotocopia de tus contactos y guardarla en otro lugar. Creas un archivo con todos tus contactos que puedes guardar, compartir o usar en otro sistema.

- **Importar**: Es como traer contactos desde otro lugar. Tomas un archivo con contactos y los cargas en Connect, como si estuvieras copiando información de un cuaderno a otro.

### ¿Qué es JSON?

**JSON** es un formato de texto que se usa para guardar información de manera organizada. Es como escribir una lista muy estructurada que las computadoras pueden leer fácilmente. Es un formato estándar que muchos sistemas pueden entender.

### ¿Qué es CSV?

**CSV** es un formato de tabla, como una hoja de cálculo. Cada línea es un contacto y cada columna es un dato (nombre, teléfono, email, etc.). Se puede abrir en Excel o Google Sheets fácilmente.

---

## Arquitectura del sistema (explicación simple)

### Diseño modular

Connect está diseñado como un edificio con diferentes pisos, donde cada piso tiene una función específica:

#### Piso 1: Presentación (CLI)
- Es lo que ves cuando usas el programa
- Muestra los menús y recibe tus comandos
- Es como la recepción de un edificio

#### Piso 2: Lógica de negocio (Use Case)
- Contiene las reglas del sistema
- Decide qué hacer con tus solicitudes
- Es como el gerente que coordina todo

#### Piso 3: Validación
- Verifica que los datos sean correctos
- Aplica las reglas de validación
- Es como el departamento de control de calidad

#### Piso 4: Almacenamiento (Repository)
- Guarda y recupera los datos
- Se encarga de la persistencia
- Es como el archivo donde se guardan los documentos

#### Piso 5: Formatos (Serialization)
- Convierte los datos a diferentes formatos
- Maneja la exportación e importación
- Es como el departamento de traducción

### Ventajas de este diseño

1. **Separación de responsabilidades**: Cada parte hace solo lo que le corresponde
2. **Facilidad de mantenimiento**: Si hay un problema, sabes exactamente dónde está
3. **Extensibilidad**: Es fácil agregar nuevas funcionalidades sin romper lo que ya existe
4. **Pruebas**: Cada parte se puede probar independientemente

### Principios de diseño aplicados

Connect sigue principios de diseño de software que lo hacen robusto y mantenible:

#### 1. Principio de Responsabilidad Única
Cada componente tiene una sola responsabilidad. Es como tener empleados especializados: uno solo hace contabilidad, otro solo hace ventas, etc. Esto hace que el sistema sea más claro y fácil de mantener.

#### 2. Principio Abierto/Cerrado
El sistema está abierto para extensiones pero cerrado para modificaciones. Es como un edificio: puedes agregar nuevos pisos sin tener que modificar los pisos existentes.

#### 3. Principio de Sustitución de Liskov
Las diferentes implementaciones pueden intercambiarse sin problemas. Es como tener diferentes modelos de automóvil: todos cumplen la función de transporte, pero puedes cambiar de uno a otro sin problemas.

#### 4. Principio de Segregación de Interfaces
Las interfaces son pequeñas y específicas. Es como tener contratos muy claros: cada contrato tiene solo lo necesario, sin cosas extras.

#### 5. Principio de Inversión de Dependencias
El sistema depende de abstracciones, no de implementaciones concretas. Es como depender de un contrato, no de una persona específica. Si la persona cambia, el contrato sigue siendo válido.

---

## Flujo completo de uso

### Primera vez usando Connect

1. **Instalación**: Descargas y compilas el programa (esto lo hace un técnico)
2. **Primera ejecución**: Abres Connect y ves el menú principal
3. **Crear primer contacto**: Seleccionas la opción "Crear contacto" y ingresas los datos
4. **Validación**: El sistema verifica que los datos sean correctos
5. **Guardado**: El contacto se guarda automáticamente
6. **Confirmación**: El sistema te confirma que el contacto se creó

### Uso diario

1. **Abrir Connect**: Ejecutas el programa
2. **Ver menú**: El sistema muestra las opciones disponibles
3. **Seleccionar acción**: Eliges qué quieres hacer (crear, buscar, actualizar, etc.)
4. **Ingresar datos**: Proporcionas la información necesaria
5. **Ver resultados**: El sistema te muestra el resultado de tu acción
6. **Continuar o salir**: Decides si quieres hacer otra acción o cerrar el programa

### Exportación de respaldo

1. **Seleccionar exportar**: Eliges la opción de exportar contactos
2. **Elegir formato**: Decides si quieres JSON o CSV
3. **Especificar ubicación**: Indicas dónde quieres guardar el archivo
4. **Confirmar**: El sistema crea el archivo con todos tus contactos
5. **Verificar**: Puedes abrir el archivo para verificar que contiene tus contactos

### Importación de contactos

1. **Preparar archivo**: Tienes un archivo con contactos (JSON o CSV)
2. **Seleccionar importar**: Eliges la opción de importar contactos
3. **Elegir formato**: Indicas el formato del archivo
4. **Especificar archivo**: Indicas la ubicación del archivo a importar
5. **Validar**: El sistema lee y valida los contactos
6. **Confirmar**: Decides si quieres importar los contactos
7. **Importar**: El sistema agrega los contactos (validando cada uno)
8. **Ver resultados**: El sistema te muestra cuántos contactos se importaron y cuántos tuvieron errores

---

## Seguridad y privacidad

### Protección de datos

Connect está diseñado para proteger tus datos:

1. **Validación estricta**: Los datos se validan antes de guardarse para evitar errores
2. **Escritura segura**: Los archivos se escriben de manera segura para evitar pérdida de datos
3. **Prevención de duplicados**: Evita que se guarden contactos duplicados que puedan causar confusión
4. **Manejo de errores**: Los errores se manejan de manera que no se pierdan datos

### Privacidad

- Los datos se guardan localmente en tu computadora
- No se envían a servidores externos
- No hay tracking ni recopilación de datos
- Tú tienes control completo sobre tus datos

### Respaldo

- Puedes exportar tus contactos en cualquier momento
- Los archivos de respaldo están en formato estándar (JSON, CSV)
- Puedes guardar múltiples respaldos en diferentes ubicaciones
- Los respaldos se pueden usar para recuperar datos si es necesario

---

## Comparación con otros sistemas

### Connect vs. Agenda física

| Característica | Agenda física | Connect |
|----------------|---------------|---------|
| Búsqueda | Manual, lenta | Automática, instantánea |
| Actualización | Tachado y reescrito | Actualización limpia |
| Respaldos | Fotocopias manuales | Exportación automática |
| Espacio | Limitado | Ilimitado |
| Organización | Manual | Automática |
| Duplicados | Fáciles de crear | Previene duplicados |

### Connect vs. Aplicaciones de contactos del teléfono

| Característica | App del teléfono | Connect |
|----------------|------------------|---------|
| Interfaz | Gráfica, táctil | Texto, línea de comandos |
| Sincronización | Automática en la nube | Local, manual |
| Exportación | Limitada | Múltiples formatos |
| Validación | Básica | Avanzada |
| Notas | Limitadas | Extensas |
| Personalización | Limitada | Alta |

### Connect vs. Excel/Google Sheets

| Característica | Excel/Sheets | Connect |
|----------------|--------------|---------|
| Validación | Manual | Automática |
| Búsqueda | Básica | Avanzada |
| Duplicados | Fáciles de crear | Previene duplicados |
| Estructura | Flexible | Estructurada |
| Interfaz | Gráfica | Texto |
| Auditoría | Manual | Automática |

---

## Conclusión

Connect es un sistema de gestión de contactos diseñado para ser:
- **Sencillo**: Fácil de usar y entender
- **Confiable**: Validación y manejo de errores robusto
- **Organizado**: Estructura clara y lógica
- **Seguro**: Protección de datos y respaldos
- **Flexible**: Exportación e importación de datos
- **Extensible**: Fácil de mejorar y agregar funcionalidades

Es ideal para personas y pequeñas empresas que necesitan organizar sus contactos de manera eficiente, sin depender de servicios en la nube o aplicaciones complejas.

Connect te da control completo sobre tus datos, te permite organizarlos como necesites, y te proporciona las herramientas para respaldarlos y migrarlos cuando sea necesario.

---

## Glosario de términos

- **CLI**: Interfaz de línea de comandos. Es la forma de interactuar con el programa escribiendo comandos en texto.
- **Contacto**: Una entrada en la agenda que contiene información de una persona (nombre, teléfono, email, etc.).
- **CSV**: Formato de archivo de tabla que se puede abrir en Excel o Google Sheets.
- **Exportar**: Crear un archivo con tus contactos para respaldarlos o compartirlos.
- **ID**: Identificador único de un contacto, como un número de documento.
- **Importar**: Cargar contactos desde un archivo al sistema.
- **JSON**: Formato de archivo estándar para guardar datos de manera organizada.
- **Persistencia**: Guardar datos permanentemente para que estén disponibles después de cerrar el programa.
- **Validación**: Verificar que los datos sean correctos antes de guardarlos.
- **Repositorio**: Lugar donde se guardan y recuperan los contactos.
- **Serialización**: Convertir datos a un formato que se puede guardar en un archivo.
- **Use Case**: Caso de uso, una operación específica que el usuario puede realizar.
- **Auditoría**: Registro de cuándo se crearon y modificaron los contactos.

---

## Preguntas frecuentes

### ¿Puedo usar Connect en mi teléfono?
No, Connect es una aplicación de escritorio que funciona en computadoras. Se ejecuta desde la línea de comandos (terminal).

### ¿Mis datos están seguros?
Sí, tus datos se guardan localmente en tu computadora. No se envían a servidores externos ni se comparten con terceros.

### ¿Puedo tener el mismo email en dos contactos?
No, Connect no permite duplicados. Cada email y teléfono debe ser único.

### ¿Qué pasa si pierdo el archivo de contactos?
Si tienes un respaldo (exportación), puedes importarlo para recuperar tus contactos. Es recomendable hacer respaldos regularmente.

### ¿Puedo usar Connect sin conexión a internet?
Sí, Connect funciona completamente sin conexión a internet. Todos los datos se guardan localmente.

### ¿Puedo personalizar los campos de los contactos?
Por ahora, los campos son fijos (nombre, teléfono, email, dirección, notas). En el futuro se podrían agregar campos personalizados.

### ¿Connect es gratuito?
Sí, Connect es un proyecto de código abierto y es gratuito para usar.

### ¿Puedo modificar Connect?
Sí, si tienes conocimientos técnicos, puedes modificar el código fuente para adaptarlo a tus necesidades.

---

**Documento creado para explicar el proyecto Connect de manera clara y accesible.**

**Versión**: 1.0  
**Fecha**: 2024  
**Propósito**: Documentación no técnica del sistema Connect

