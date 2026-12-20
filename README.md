# LlanquihueTourApp - Evaluación Final Transversal (Semana 9)

## Descripción General del Sistema
Sistema modular orientado a objetos desarrollado en Java para la gestión integral de la agencia de turismo **Llanquihue Tour**. La solución digitaliza y automatiza el registro, categorización y consulta de clientes, empleados, proveedores y paquetes turísticos, resolviendo las problemáticas de duplicación y pérdida de información.

## Estructura de Paquetes y Clases
- `model`:
  - `Registrable`: Interfaz funcional con los métodos `registrar()` y `mostrarDatos()`.
  - `Direccion`: Clase componente usada para la relación de **composición**.
  - `Persona`: Superclase abstracta base con encapsulamiento, getters/setters y validación de RUT.
  - `Cliente`, `Empleado`, `Proveedor`: Subclases que aplican **herencia** reutilizando `Persona`.
  - `PaqueteTuristico`: Entidad independiente que implementa `Registrable`.
  - `RutInvalidoException`: Excepción personalizada para validación con `try-catch`.
- `utils`:
  - `LectorArchivoTxt`: Lectura automatizada de archivos `.txt` delimitados por punto y coma `;` utilizando `BufferedReader`.
- `data`:
  - `GestorAgencia`: Administra colecciones dinámicas (`List<Registrable>` con `ArrayList` y `Map<String, Persona>` con `HashMap`), utilizando polimorfismo y la instrucción `instanceof` para clasificación de tipos.
- `app`:
  - `Main`: Ejecutable principal que coordina la carga, validaciones y reportes del prototipo.

## Instrucciones de Compilación y Ejecución
1. Abrir el proyecto en **IntelliJ IDEA**.
2. Verificar que `datos_agencia.txt` esté ubicado en la raíz del proyecto.
3. Navegar a `src/app/Main.java`.
4. Ejecutar `Main` presionando **Run** (o `Shift + F10`).
