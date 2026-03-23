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

set COMP=bpm
echo ELIMINA ARTEFACTOS DEL REPOSITORIO: %COMP%
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-api
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-api-impl
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-module
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-module-common
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-reports-module
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-db-api-util
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-service

set COMP=bpmprocess
echo ELIMINA ARTEFACTOS DEL REPOSITORIO: %COMP%
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-api
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-api-impl
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-module
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-module-common
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-core-common

set COMP=transaction
echo ELIMINA ARTEFACTOS DEL REPOSITORIO: %COMP%
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-api
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-api-impl
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-module
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-module-common

set COMP=transactioncontrol
echo ELIMINA ARTEFACTOS DEL REPOSITORIO: %COMP%
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-api
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-api-impl
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-module

set COMP=user
echo ELIMINA ARTEFACTOS DEL REPOSITORIO: %COMP%
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-api
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-api-impl
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-module
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-module-common

set COMP=alarm
echo ELIMINA ARTEFACTOS DEL REPOSITORIO: %COMP%
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-api
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-api-impl
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-module
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-module-common

set COMP=parameter
echo ELIMINA ARTEFACTOS DEL REPOSITORIO: %COMP%
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-api
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-api-impl
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-module
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-module-common

set COMP=reporttemplate
echo ELIMINA ARTEFACTOS DEL REPOSITORIO: %COMP%
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-api
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-api-impl
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-module
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-module-common

set COMP=etl
echo ELIMINA ARTEFACTOS DEL REPOSITORIO: %COMP%
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-api
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-api-impl
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-module
RD /S /Q %M2_OSP_DIR%\sm\sm-%COMP%-module-common



