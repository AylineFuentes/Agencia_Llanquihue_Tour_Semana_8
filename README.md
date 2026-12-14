# Agencia_Llanquihue_Tour_Semana_8

## Descripción
Proyecto en Java enfocado en el desarrollo orientado a objetos mediante la integración de interfaces, herencia, polimorfismo con validación de tipos (`instanceof`), colecciones genéricas e interfaz gráfica (GUI). En esta versión se amplía el sistema de la agencia Llanquihue Tour incorporando la interfaz `Registrable` como contrato común para gestionar de forma unificada tanto los servicios turísticos como los recursos operativos de la empresa (guías turísticos, vehículos y colaboradores externos) dentro de una misma colección dinámica `List<Registrable>`, permitiendo además su ingreso, filtrado y visualización mediante una ventana Swing.

## Estructura
# `cl.duoc.llanquihuetour.model`
- `Registrable`: Interfaz que define el contrato de comportamiento común mediante el método `mostrarResumen()`.
- `RecursoAgencia`: Superclase abstracta que implementa `Registrable` y agrupa los atributos base (`id`, `nombre`) de los recursos internos y externos de la agencia.
- `GuiaTuristico`: Subclase que hereda de `RecursoAgencia`, incorpora idioma principal y años de experiencia, e implementa `mostrarResumen()`.
- `Vehiculo`: Subclase que hereda de `RecursoAgencia`, incorpora patente y capacidad de pasajeros, e implementa `mostrarResumen()`.
- `ColaboradorExterno`: Subclase que hereda de `RecursoAgencia`, incorpora empresa asociada y rubro de servicio, e implementa `mostrarResumen()`.
- `ServicioTuristico`: Superclase base de los tours que implementa `Registrable` para integrarse al catálogo general, además de conservar su método `mostrarInformacion()`.
- `RutaGastronomica`: Subclase que hereda de `ServicioTuristico`, incorpora sus atributos específicos y sobrescribe `mostrarInformacion()`.
- `PaseoLacustre`: Subclase que hereda de `ServicioTuristico`, incorpora sus atributos específicos y sobrescribe `mostrarInformacion()`.
- `ExcursionCultural`: Subclase que hereda de `ServicioTuristico`, incorpora sus atributos específicos y sobrescribe `mostrarInformacion()`.

### `cl.duoc.llanquihuetour.data`
- `GestorEntidades`: Clase encargada de almacenar instancias de todas las entidades en una colección genérica `ArrayList<Registrable>` y recorrerlas mediante `for-each`, utilizando el operador `instanceof` para identificar el tipo específico de cada objeto en tiempo de ejecución y aplicar lógica diferenciada.
- `GestorServicios`: Clase encargada de inicializar el catálogo base de servicios turísticos de la agencia.

### `cl.duoc.llanquihuetour.ui`
- `Main`: Punto de entrada del programa que ejecuta la demostración polimórfica por consola e inicia la interfaz gráfica de usuario.
- `VentanaPrincipal`: Interfaz gráfica desarrollada en Java Swing (`JFrame`) que permite visualizar los registros en una tabla, filtrar por tipo o texto, registrar nuevos guías, vehículos y colaboradores con ID correlativo automático, eliminar registros y visualizar el reporte polimórfico generado con `instanceof`.

## Instrucciones de uso 
- Abre el proyecto en IntelliJ IDEA y ejecuta la clase `Main`.

## Autor
Ayline Fuentes.
