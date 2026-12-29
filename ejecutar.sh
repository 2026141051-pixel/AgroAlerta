#!/bin/sh
# Uso: sh ejecutar.sh          (programa)
#      sh ejecutar.sh pruebas  (pruebas)
cd "$(dirname "$0")" || exit 1
mkdir -p out
javac -encoding UTF-8 -cp "lib/*" -d out src/modelo/*.java src/datos/*.java src/vista/*.java src/pruebas/*.java || exit 1
if [ "$1" = "pruebas" ]; then
    java -cp "out:lib/*" pruebas.PruebasSistema
else
    java -cp "out:lib/*" vista.VentanaPrincipal2
fi
