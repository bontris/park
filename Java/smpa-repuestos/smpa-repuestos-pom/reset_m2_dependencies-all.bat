REM ---------------------------------------------------------------------------
REM *** SMICETEX ***
REM Copia archivos binarios para crear instalador SM en carpeta output
REM abaena@ospinternational.com
REM Revision: 24/02/2018
REM ---------------------------------------------------------------------------

REM @ECHO OFF
REM ATENCION: SE ESTAN COPIANDO ARCHIVOS PARA EJECUCION

echo %USERPROFILE%/.m2

set M2_OSP_DIR=%USERPROFILE%\.m2\repository\com\ospinternational\

echo GUARDA BACKUP ARTEFACTO
c:\windows\system32\XCOPY /S /I %M2_OSP_DIR%\sm\sm-base-archetype %M2_OSP_DIR%\sm-base-archetype

echo ELIMINA ARTEFACTOS DEL REPOSITORIO:
RD /S /Q %M2_OSP_DIR%\sm

echo RESTAURA ARTEFACTO
c:\windows\system32\XCOPY /S /I %M2_OSP_DIR%\sm-base-archetype %M2_OSP_DIR%\sm\sm-base-archetype

echo ELIMINA BACKUP ARTEFACTO
RD /S /Q %M2_OSP_DIR%\sm-base-archetype






