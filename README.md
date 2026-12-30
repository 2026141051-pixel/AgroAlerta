# AgroAlerta - Proyecto final

Sistema Java de consola para registrar zonas agrícolas, almacenar mediciones de temperatura y humedad, y generar alertas demostrativas mediante reglas configuradas.

## Componentes solicitados para la exposición

1. **Estructura de datos:** implementación propia de lista enlazada genérica con `ListaEnlazada<T>` y `Nodo<T>`.
2. **Pruebas:** pruebas automatizadas JUnit 5 para lista, nodo, modelos y reglas de alertas; se conservan también las dos pruebas manuales originales.
3. **Git:** archivo `.gitignore` y guía de inicialización, commits y conexión remota en `docs/GIT.md`. El ZIP no incluye un repositorio `.git` ni historial de commits.
4. **Documentación:** arquitectura, flujo, plan de pruebas, guía NeoDatis y guion de exposición en `docs/`.
5. **NeoDatis:** persistencia de `ZonaAgricola`, `Medicion` y `Alerta` mediante los DAO y `ConexionBD`.

## Requisitos
- Java JDK compatible con la versión configurada en Eclipse.
- Eclipse IDE con soporte JUnit 5.
- JAR incluidos en `Lib/`: NeoDatis ODB y Looks.

## Importar y ejecutar
1. Descomprimir el ZIP.
2. En Eclipse: `File > Import > Existing Projects into Workspace`.
3. Seleccionar la carpeta `AgroAlertaProyectoFinal`.
4. Verificar `Project > Properties > Java Build Path`: deben aparecer los JAR de `Lib` y el contenedor JUnit 5.
5. Ejecutar `Principal.AgroAlerta` como `Java Application`.

## Flujo de demostración
1. Registrar una zona agrícola con un código que no exista.
2. Listar zonas.
3. Registrar una medición vinculada a esa zona.
4. Generar una alerta usando el código de medición.
5. Listar alertas.
6. Reiniciar el programa y volver a consultar para demostrar persistencia.

## Ejecutar las pruebas
En `src/Pruebas`, ejecutar individualmente con `Run As > JUnit Test`:
- `ListaEnlazadaTest`
- `NodoTest`
- `ModeloTest`
- `AlertaServicioTest`

Hay 14 casos de prueba escritos. El resultado debe confirmarse ejecutándolos en Eclipse. Si Eclipse no resuelve JUnit, usar `Build Path > Add Libraries > JUnit > JUnit 5`.

## Git
Consultar `docs/GIT.md`. Para iniciar el repositorio:
```bash
git init
git add .
git commit -m "Version inicial de AgroAlerta"
```
El repositorio remoto debe configurarse con la URL propia del usuario.

## Documentación adicional
- `docs/ARQUITECTURA.md`
- `docs/PRUEBAS.md`
- `docs/NEODATIS.md`
- `docs/GIT.md`
- `docs/GUIA_EXPOSICION.md`

## Nota sobre las reglas
Los umbrales de temperatura y humedad son valores demostrativos; deben validarse para cada cultivo, etapa y zona antes de cualquier uso real.
