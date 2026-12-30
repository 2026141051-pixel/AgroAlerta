# Guía breve para la exposición del proyecto final

## 1. Presentación
“AgroAlerta es un sistema de demostración desarrollado en Java que registra zonas agrícolas y mediciones de temperatura y humedad, y genera alertas según reglas configuradas.”

## 2. Estructura de datos
“Implementamos una lista enlazada genérica mediante las clases `Nodo` y `ListaEnlazada`. Cada nodo almacena un dato y una referencia al siguiente nodo. La lista permite agregar elementos, consultar si está vacía, obtener su tamaño y mostrar su contenido.”

## 3. Pruebas
“Se incorporó JUnit 5. Las pruebas verifican la lista enlazada, los nodos, las clases del modelo y las reglas de evaluación del servicio de alertas. Las pruebas se ejecutan desde Eclipse con Run As > JUnit Test.”

Mostrar los resultados reales de ejecución en el panel JUnit.

## 4. Git
“Git permite llevar el control de versiones del código. El proyecto contiene `.gitignore` y una guía con los comandos para inicializar el repositorio, registrar cambios y conectarlo con un repositorio remoto.”

Mostrar `git log` y el repositorio remoto si ya se configuró.

## 5. Documentación
“Se documentaron la arquitectura, los paquetes, el flujo del sistema, las reglas de alerta, el plan de pruebas y los pasos de ejecución.”

## 6. NeoDatis
“NeoDatis ODB es la base de datos orientada a objetos usada para persistir zonas, mediciones y alertas. Los DAO realizan el registro, listado y búsqueda de objetos.”

Demostrar registro y consulta, cerrar y volver a abrir el sistema para comprobar persistencia.

## 7. Cierre
“El proyecto integra programación orientada a objetos, estructura de datos propia, pruebas automatizadas, control de versiones, documentación y persistencia con NeoDatis.”
