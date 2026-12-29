# AgroAlerta: sistema de alerta de heladas

Aplicación de consola en Java que registra mediciones de temperatura y humedad por zona,
clasifica el riesgo de helada y guarda los datos en una base de datos orientada a objetos
(Neodatis ODB). Proyecto final del curso de Estructura de Datos y Base de Datos.

## Funciones

- Registrar, listar, buscar, actualizar y eliminar mediciones.
- Alertas según la temperatura: riesgo alto (<= 0 °C), moderado (<= 3 °C) o sin alerta.
- Estadísticas y configuración de límites.

## Requisitos

- JDK 8 o superior.
- `neodatis-odb-1.9.30.689.jar`
- Git (solo para el control de versiones).

## Estructura de carpetas

```
AgroAlerta/
├── lib/                        (aquí va el .jar de Neodatis)
├── src/
│   ├── modelo/
│   │   ├── Medicion.java
│   │   └── Clasificador.java
│   ├── datos/
│   │   ├── MedicionDAO.java
│   │   └── GestorMediciones.java
│   ├── vista/
│   │   └── VentanaPrincipal2.java
│   └── pruebas/
│       └── PruebasSistema.java
├── .gitignore
├── ejecutar.bat
├── ejecutar.sh
└── README.md
```

## Instalar Neodatis

1. Descarga el jar desde Maven Central:
   https://repo1.maven.org/maven2/org/neodatis/odb/neodatis-odb/1.9.30.689/neodatis-odb-1.9.30.689.jar
2. Cópialo en la carpeta `lib/`.
3. Agrégalo al IDE:
   - **NetBeans:** clic derecho en *Libraries* > *Add JAR/Folder*.
   - **IntelliJ:** *File* > *Project Structure* > *Modules* > *Dependencies* > *+* > *JARs or Directories*.
   - **Eclipse:** clic derecho en el proyecto > *Build Path* > *Add External Archives*.

Marca `src` como carpeta de código fuente en el IDE.

### Si usas Maven o Gradle

Maven (`pom.xml`):

```xml
<dependency>
    <groupId>org.neodatis.odb</groupId>
    <artifactId>neodatis-odb</artifactId>
    <version>1.9.30.689</version>
</dependency>
```

Gradle: `implementation 'org.neodatis.odb:neodatis-odb:1.9.30.689'`

Estas herramientas esperan el código en `src/main/java`, así que mueve ahí las carpetas de `src`.

## Cómo ejecutar

| Sistema | Programa | Pruebas |
|---|---|---|
| Windows | `ejecutar.bat` | `ejecutar.bat pruebas` |
| Linux / macOS | `sh ejecutar.sh` | `sh ejecutar.sh pruebas` |

Desde un IDE, ejecuta `vista.VentanaPrincipal2` o `pruebas.PruebasSistema`.

Los datos se guardan en `agroalerta.odb`.

## Estructura de datos

Se usa `ArrayList<Medicion>` porque el programa sobre todo agrega al final y recorre la lista
(alertas, estadísticas, historial), y permite ordenar con `sort`. Una `Queue` o un `Stack`
no convienen porque se necesita buscar y eliminar cualquier registro, no solo el primero o el último.

## Limitaciones

- La configuración (nombre, responsable, límites) no se guarda al cerrar el programa.
- El riesgo se calcula al mostrar: si cambias los límites, cambia también en registros antiguos.

## Posible error con Java reciente

Neodatis es de 2010. Si aparece `InaccessibleObjectException`, usa JDK 8 u 11.
