# LlanquihueTourApp

Sistema para digitalizar la operación de la agencia de turismo Llanquihue Tour.

## Objetivo de la Semana 6

Aplicar herencia simple en Java para modelar los distintos tipos de servicios
turísticos que ofrece la agencia. Se diseña una clase base con atributos comunes
y subclases que la extienden, usando atributos heredados, el constructor super(...)
y la sobrescritura del método toString().

## Estructura de paquetes

- model/: jerarquía de clases del dominio.
- data/: clase que crea las instancias de prueba.
- ui/: clase principal que ejecuta el programa.

## Clases creadas

- ServicioTuristico (superclase): atributos comunes nombre y duracionHoras.
- RutaGastronomica (subclase): agrega numeroDeParadas.
- PaseoLacustre (subclase): agrega tipoEmbarcacion.
- ExcursionCultural (subclase): agrega lugarHistorico.
- GestorServicios (data): crea dos objetos de cada subclase.
- Main (ui): muestra los servicios por consola usando toString().

## Cómo ejecutar Main

1. Abrir el proyecto en IntelliJ IDEA.
2. Navegar a src/ui/Main.java.
3. Hacer clic derecho sobre el archivo y seleccionar Run 'Main.main()'.
4. La salida aparece en la consola integrada del IDE.

## Autor

Cris — Desarrollo de Aplicaciones, Duoc UC. paquetes y clases