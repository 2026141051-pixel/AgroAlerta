# Plan y guía de pruebas

## JUnit 5
Las clases terminadas en `Test` se ejecutan desde Eclipse con clic derecho > Run As > JUnit Test.

| Clase | Alcance |
|---|---|
| `ListaEnlazadaTest` | Estado vacío, inserción, tamaño y salida ordenada |
| `NodoTest` | Dato del nodo y enlace al siguiente |
| `ModeloTest` | Constructores, getters y representación textual de las entidades |
| `AlertaServicioTest` | Umbrales de temperatura y humedad, caso normal y prioridad de reglas |

Total: 14 casos de prueba automatizados.

## Pruebas manuales existentes
- `PruebaEstructura`: comprobación sencilla de la lista enlazada.
- `PruebaReglasAlerta`: comprobación sencilla de la regla de temperatura alta.

## Alcance y limitaciones
Las pruebas JUnit verifican la lista, los nodos, las entidades y el método `AlertaServicio.evaluar`. No ejecutan operaciones DAO contra NeoDatis ni prueban el menú interactivo. Los DAO abren directamente la base `agroalerta.db`; para probarlos de forma aislada conviene introducir inyección de dependencias o configurar una base temporal de integración.

## Evidencia para la exposición
Ejecutar las cuatro clases `*Test.java` y tomar una captura del panel JUnit donde aparezca la barra verde y el número real de pruebas ejecutadas. No afirmar que pasaron hasta haberlas ejecutado en el equipo.
