# Arquitectura de AgroAlerta

## Objetivo
Aplicación de consola en Java para registrar zonas agrícolas, almacenar mediciones de temperatura y humedad, y generar alertas de riesgo.

## Organización por paquetes
- `Modelo`: clases de datos `ZonaAgricola`, `Medicion` y `Alerta`.
- `Estructuras`: implementación genérica de lista enlazada (`ListaEnlazada`) y nodo (`Nodo`).
- `Dao`: operaciones de persistencia y consulta con NeoDatis (`ZonaDAO`, `MedicionDAO`, `AlertaDAO`) y apertura/cierre (`ConexionBD`).
- `Servicios`: reglas de evaluación de mediciones y creación de alertas (`AlertaServicio`).
- `Principal`: menú de interacción por consola (`AgroAlerta`).
- `Pruebas`: verificaciones manuales originales y pruebas automatizadas JUnit 5.

## Flujo principal
1. Registrar una zona agrícola.
2. Registrar una medición asociada a una zona existente.
3. Evaluar temperatura y humedad en `AlertaServicio`.
4. Guardar la alerta mediante `AlertaDAO`.
5. Consultar zonas, mediciones y alertas almacenadas.

## Reglas demostrativas
- Temperatura >= 35 °C: riesgo Alto.
- Temperatura <= 5 °C: riesgo Alto.
- Humedad < 30 %: riesgo Medio.
- Humedad > 85 %: riesgo Medio.
- En otros casos: riesgo Normal.
Si se cumplen varias condiciones, la primera condición evaluada en el código tiene prioridad.
Los umbrales son demostrativos y deben validarse con criterios agronómicos para uso real.
