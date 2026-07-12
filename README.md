# LlanquihueTourApp

Sistema de gestión de entidades para la agencia de turismo Llanquihue Tour.

## Descripción del sistema

Esta versión amplía el sistema para gestionar distintas entidades de la agencia
(guías turísticos, vehículos y colaboradores externos) bajo un contrato común
definido por una interfaz. Las entidades se almacenan en una colección genérica,
se recorren de forma polimórfica y se diferencian en tiempo de ejecución mediante
instanceof. Incluye una interfaz gráfica simple con JOptionPane para ingresar y
visualizar registros.

## Clases e interfaces

### Interfaz (model)
- Registrable: contrato común. Declara el método mostrarResumen().

### Jerarquía de clases (model)
- PersonaAgencia: superclase con atributos comunes (nombre, rut).
- GuiaTuristico: subclase de PersonaAgencia, implementa Registrable. Agrega idioma.
- ColaboradorExterno: subclase de PersonaAgencia, implementa Registrable. Agrega empresa.
- Vehiculo: implementa Registrable (no hereda de PersonaAgencia). Atributos: patente, tipo, capacidad.

### Gestión (data)
- GestorEntidades: mantiene una colección ArrayList<Registrable>, la recorre y usa instanceof para diferenciar tipos.

### Interfaz gráfica (ui)
- MenuPrincipal: GUI basada en JOptionPane para ingresar guías y vehículos, y mostrar todas las entidades.
- Main: punto de entrada que arranca el menú.

## Conceptos aplicados

- Interfaz como contrato de comportamiento común (Registrable).
- Herencia entre clases (PersonaAgencia y sus subclases).
- Polimorfismo mediante el método mostrarResumen().
- Diferenciación de tipos en ejecución con instanceof.
- Interfaz gráfica de usuario con JOptionPane.

## Cómo ejecutar el programa

1. Abrir el proyecto en IntelliJ IDEA.
2. Navegar a src/ui/Main.java.
3. Hacer clic derecho sobre el archivo y seleccionar Run 'Main.main()'.
4. Se abre una ventana con el menú principal. Usar las opciones para:
    - Opción 1: agregar un guía turístico.
    - Opción 2: agregar un vehículo.
    - Opción 3: mostrar todas las entidades registradas.
    - Opción 4: salir del sistema.

## Autor

Cris — Desarrollo de Aplicaciones, Duoc UC.