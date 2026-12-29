@echo off
chcp 65001 >nul
cd /d "%~dp0"
if not exist out mkdir out
javac -encoding UTF-8 -cp "lib/*" -d out src/modelo/*.java src/datos/*.java src/vista/*.java src/pruebas/*.java || goto :fin
if "%1"=="pruebas" (
    java -cp "out;lib/*" pruebas.PruebasSistema
) else (
    java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -Dstdin.encoding=UTF-8 -cp "out;lib/*" vista.VentanaPrincipal2
)
:fin
pause
