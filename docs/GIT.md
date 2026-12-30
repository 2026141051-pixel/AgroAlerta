# Control de versiones con Git

## Archivos preparados
El proyecto incluye `.gitignore` para excluir archivos temporales de Eclipse y compilación. El directorio `.git` no se distribuye en el ZIP: cada integrante debe inicializar o clonar su propio repositorio.

## Inicializar el repositorio
Abrir la terminal en la carpeta `AgroAlertaProyectoFinal` y ejecutar:

```bash
git init
git status
git add .
git commit -m "Estructura inicial de AgroAlerta"
```

## Guardar cambios
```bash
git status
git add src README.md docs .classpath .project .gitignore
git commit -m "Agregar pruebas JUnit y documentacion"
```

## Conectar con un repositorio remoto
Crear primero un repositorio vacío en el servicio Git elegido y luego ejecutar, reemplazando la URL:

```bash
git branch -M main
git remote add origin URL_DEL_REPOSITORIO
git push -u origin main
```

## Evidencias para la exposición
Mostrar el historial con `git log --oneline`, el estado con `git status` y el repositorio remoto configurado con `git remote -v`. No indicar que se subió a remoto si no se ejecutó `git push` correctamente.
