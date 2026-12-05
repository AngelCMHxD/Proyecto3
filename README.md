En `docs/` está el PDF con toda la información (`Documento de Diseño Entrega 3.pdf`) y en `docs/imagenes` están las imágenes de los diagramas y los bocetos de las ventanas.

Usa Java 17 y Maven, con JFreeChart para las gráficas y JUnit 5 para las pruebas.

Proyecto 1: https://github.com/AngelCMHxD/Proyecto1_Entrega2_DPOO

## Ejecutar

La interfaz gráfica se abre con `edu.seneca.Main` (desde el IDE o con `mvn compile` y `mvn exec:java -Dexec.mainClass=edu.seneca.Main`). Primero aparece el inicio de sesión y después la ventana según el rol del usuario.

Las gráficas se ven desde la ventana del administrador, en el botón "Ver graficas y estadisticas".

Las consolas del Proyecto 2 se pueden seguir usando:

| Clase | Acceso |
|---|---|
| `edu.seneca.consola.ConsolaAdministrador` | administrador |
| `edu.seneca.consola.ConsolaSocio` | socios, estudiantes y participantes externos |
| `edu.seneca.consola.ConsolaEmpleado` | entrenadores y fisioterapeutas |

## Datos de prueba

Los datos están en `datos/club.dat`. La interfaz y las consolas los cargan al iniciar y los actualizan al guardar o salir.

Si el archivo no existe, el programa lo crea con `GeneradorDatosPrueba`.

## Acceso

### Administrador

| Login | Password | Usuario |
|---|---|---|
| admin | admin123 | Marta León |

### Socio

| Login | Password | Usuario |
|---|---|---|
| laura | laura123 | Laura Gómez, nivel intermedio |
| mateo | mateo123 | Mateo Rojas, nivel avanzado, tiene un bono ganado en un torneo |
| sofia | sofia123 | Sofía Herrera, nivel principiante |
| daniel | daniel123 | Daniel Castro, nivel intermedio |
| valentina | valentina123 | Valentina Ruiz, nivel avanzado |
| felipe | felipe123 | Felipe Mora, nivel intermedio, del equipo FUT-MAY |

### Empleado

| Login | Password | Usuario |
|---|---|---|
| carlos | carlos123 | Carlos Mejía, entrenador |
| paula | paula123 | Paula Torres, entrenadora |
| andres | andres123 | Andrés Pardo, fisioterapeuta |

# Declaración de IA

Se utilizó para la generación de datos de prueba en `GeneradorDatosPrueba.java`, lo cual está permitido bajo la guía de la actividad (datos mock-up). La lógica sí fue creada a mano.

En la entrega 3 se usó como apoyo para generar los diagramas de clases y de secuencia del documento de diseño a partir del código; estos diagramas los revisamos y ajustamos nosotros. La interfaz, las gráficas y los bocetos de las ventanas sí fueron hechos a mano.
