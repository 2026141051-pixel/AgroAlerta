# Subir el proyecto con Git

Ejecuta los comandos dentro de la carpeta `AgroAlerta`.

```bash
# Solo la primera vez en tu computadora
git config --global user.name "Tu Nombre"
git config --global user.email "tu@correo.com"

git init
git branch -M main

git add .gitignore README.md GUIA_GIT.md lib/.gitkeep
git commit -m "chore: configuración inicial y documentación del proyecto"

git add src/modelo
git commit -m "feat: agregar modelo Medicion y clasificación de riesgo"

git add src/datos
git commit -m "feat: implementar ArrayList y CRUD con Neodatis ODB"

git add src/vista ejecutar.bat ejecutar.sh
git commit -m "feat: agregar menú de consola AgroAlerta"

git add src/pruebas
git commit -m "test: agregar pruebas de clasificación y CRUD"
```

Crea en GitHub o GitLab un repositorio **vacío** (sin README) y luego:

```bash
git remote add origin https://github.com/TU_USUARIO/AgroAlerta.git
git push -u origin main
```

Para GitLab la dirección es `https://gitlab.com/TU_USUARIO/AgroAlerta.git`.

Para cambios posteriores:

```bash
git status
git add .
git commit -m "fix: describir aquí el cambio"
git push
```
