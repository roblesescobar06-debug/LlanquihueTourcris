# LlanquihueTourApp

Sistema para digitalizar la operación de la agencia de turismo Llanquihue Tour.

## Objetivo de la Semana 7

Aplicar polimorfismo y colecciones genéricas sobre la jerarquía de servicios
turísticos. Los objetos de distintas subclases se almacenan en una colección
List<ServicioTuristico> y se recorren de forma polimórfica, invocando el método
sobrescrito mostrarInformacion() desde referencias del tipo de la superclase.

## Estructura de paquetes

- model/: jerarquía de clases del dominio (superclase y subclases).
- data/: clase GestorServicios que arma la colección polimórfica.
- ui/: clase Main que recorre y muestra los servicios.

## Novedades de esta semana

- Se agregó el método mostrarInformacion() en la superclase ServicioTuristico.
- Cada subclase sobrescribe mostrarInformacion() con su información específica.
- GestorServicios ahora usa List<ServicioTuristico> (ArrayList) con cinco objetos.
- Main recorre la colección con un bucle for-each aplicando polimorfismo.

## Clases del proyecto

- ServicioTuristico (superclase): atributos nombre y duracionHoras, método base mostrarInformacion().
- RutaGastronomica (subclase): agrega numeroDeParadas.
- PaseoLacustre (subclase): agrega tipoEmbarcacion.
- ExcursionCultural (subclase): agrega lugarHistorico.
- GestorServicios (data): arma y retorna la List<ServicioTuristico>.
- Main (ui): recorre la colección y muestra cada servicio.

## Cómo compilar y ejecutar

1. Abrir el proyecto en IntelliJ IDEA.
2. Navegar a src/ui/Main.java.
3. Hacer clic derecho sobre el archivo y seleccionar Run 'Main.main()'.
4. La salida aparece en la consola integrada del IDE.

## Autor

Cris — Desarrollo de Aplicaciones, Duoc UC.