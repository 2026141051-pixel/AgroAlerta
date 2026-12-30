# Persistencia con NeoDatis ODB

## Librería
El proyecto incluye `Lib/neodatis-odb-1.9.30.689.jar` y lo referencia desde `.classpath`.

## Archivo de base de datos
`ConexionBD` abre el archivo `agroalerta.db` mediante `ODBFactory.open(ARCHIVO)`. NeoDatis crea el archivo cuando corresponde en el directorio de trabajo de la aplicación.

## Operaciones implementadas
Cada DAO implementa:
- `registrar`: consulta los objetos existentes, evita códigos repetidos y guarda con `odb.store(...)`.
- `listar`: recupera objetos con `odb.getObjects(...)` y los muestra.
- `buscar`: recorre los objetos y devuelve el que coincide con el código, o `null`.

Clases:
- `ZonaDAO` persiste `ZonaAgricola`.
- `MedicionDAO` persiste `Medicion`.
- `AlertaDAO` persiste `Alerta`.

## Ciclo de conexión
Los DAO abren la base al iniciar cada operación y la cierran en un bloque `finally`, para intentar cerrar incluso si ocurre una excepción.

## Demostración recomendada
1. Ejecutar `Principal.AgroAlerta`.
2. Registrar una zona con código único.
3. Listar zonas y comprobar que aparece.
4. Registrar una medición para esa zona.
5. Generar una alerta desde el código de medición.
6. Listar alertas.
7. Cerrar y volver a ejecutar el programa; consultar nuevamente para demostrar persistencia.

No borrar `agroalerta.db` antes de la demostración si se necesita conservar los registros. Los datos de prueba pueden duplicarse si se reutilizan códigos ya registrados.
