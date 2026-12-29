# AgroAlerta: sistema de alerta de heladas

Aplicación de consola en Java que registra mediciones de temperatura y humedad por zona,
clasifica el riesgo de helada y guarda los datos en una base de datos orientada a objetos
(Neodatis ODB). Proyecto final del curso de Estructura de Datos y Base de Datos.

## Funciones

- Registrar, listar, buscar, actualizar y eliminar mediciones.
- Alertas según la temperatura: riesgo alto (<= 0 °C), moderado (<= 3 °C) o sin alerta.
- Estadísticas y configuración de límites.



## Estructura de carpetas

```
AgroAlerta/
├── lib/                       
├── src/
│   ├── modelo/
│   │   ├── Medicion.java
│   │   └── Clasificador.java
│   ├── datos/
│   │   ├── MedicionDAO.java
│   │   └── GestorMediciones.java
│   ├── vista/
│   │   └── AgroAlerta.java
│   └── pruebas/
│       └── PruebasSistema.java
├── .gitignore
├── ejecutar.bat
├── ejecutar.sh
└── README.md
```


## Estructura de datos

Se usa `ArrayList<Medicion>` porque el programa sobre todo agrega al final y recorre la lista
(alertas, estadísticas, historial), y permite ordenar con `sort`. Una `Queue` o un `Stack`
no convienen porque se necesita buscar y eliminar cualquier registro, no solo el primero o el último.

## Limitaciones

- La configuración (nombre, responsable, límites) no se guarda al cerrar el programa.
- El riesgo se calcula al mostrar: si cambias los límites, cambia también en registros antiguos.

