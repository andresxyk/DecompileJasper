@echo off
setlocal enabledelayedexpansion

:: Ruta de JDK 1.4 CORRECTA
set JAVA_HOME=C:\Users\soporte\Documents\GDA\j2sdk1.4.2_19
set JAVAC=%JAVA_HOME%\bin\javac
set JAVA=%JAVA_HOME%\bin\java

:: Ruta donde están los jars de JasperReports y dependencias
set LIB_DIR=C:\GDA COMMONS

:: Construir el classpath con todos los .jar
set CLASSPATH=
for %%f in ("%LIB_DIR%\*.jar") do (
    if defined CLASSPATH (
        set CLASSPATH=!CLASSPATH!;%%f
    ) else (
        set CLASSPATH=%%f
    )
)

:: Agregar directorio de clases compiladas
set CLASSPATH=%CLASSPATH%;build\classes;.

echo ==================================================
echo Usando javac: %JAVAC%
echo CLASSPATH: %CLASSPATH%
echo ==================================================

:: Crear carpeta de salida si no existe
if not exist build\classes (
    mkdir build\classes
)

:: Compilar todos los .java dentro de src
%JAVAC% -d build\classes -classpath "%CLASSPATH%" -sourcepath src src\mx\com\gda\*.java

if errorlevel 1 (
    echo ==================================================
    echo ❌ Error en la compilacion
    echo ==================================================
    pause
    exit /b 1
)

echo ==================================================
echo ✅ Compilacion exitosa, ejecutando clase principal...
echo ==================================================

:: Ejecutar clase con main
%JAVA% -classpath "%CLASSPATH%" mx.com.gda.compilarJRXMLtoJasper %1 %2

pause
