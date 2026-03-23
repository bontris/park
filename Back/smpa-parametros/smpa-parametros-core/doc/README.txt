###############################################################################
LEEME
###############################################################################
MICROSERVICIO: smpa-parametros-core

###############################################################################
CONFIGURACION UTILIZANDO PROFILES
###############################################################################
Para utilizar profiles de ejecucion se utilizan parametro de la JVM
-Dspring.profiles.active=local,nossl
-Dspring.profiles.active=test,nossl
-Dspring.profiles.active=development,nossl
-Dspring.profiles.active=production,ssl -Dlog4j.configurationFile=log4j2-production.xml

Cada uno de estos perfiles tiene un archivo properties especifico.

Ejemplo:
java -jar -Dspring.profiles.active=local,ssl smpa-parametros-core-0.0.1-SNAPSHOT.jar

Se puede cambiar propiedades puntuales de la configuracion utilizando Argumentos del programa: 
java -jar -Dspring.profiles.active=local,ssl smpa-parametros-core-0.0.1-SNAPSHOT.jar --db.url=jdbc:postgresql://192.168.10.70:5432/test

###############################################################################
CONFIGURACION CON PROPERTIES EXTERNOS
###############################################################################

Para las aplicaciones tipo core (microservicio) que usen spring boot se van a manejar dos archivos de propiedades, el primero donde se definen
valores comunes a todos los core (sm.properties) y el segundo donde se ingresan los valores propios de la aplicacion (parametros.properties).
Los archivos basicos se copian en la carpeta doc/config del proyecto

Para ejecutar la aplicacion en sts se debe agregar la siguiente linea en run configuration -> arguments (SE DEBE AJUSTAR LA RUTA)

--spring.config.location=/workspaces/sm-templates/trunk/smpa-parametros-core/config/smpa.properties,/workspaces/sm-templates/trunk/smpa-parametros-core/config/parametros.properties

En caso de que se repitan propiedades el parametros.properties sobreescribe al sm.properties.

Para ejecutar el jar en el servidor, se usa el mismo comando. 
java -jar parametros-core-0.0.1-SNAPSHOT.jar --spring.config.location=/sm/core/config/smpa.properties,/sm/core/config/parametros.properties

#referencia
#http://docs.spring.io/spring-boot/docs/current/reference/html/boot-features-external-config.html

###############################################################################
CONFIGURACION RECOMENDADA
###############################################################################
Se recomienda configurar el numero de sesiones maximas de db mayor al numero de hilos del tomcat. Por ejemplo:
servlet.container.maxThreads=50
db.maxActive=5

###############################################################################
CERTIFICADO
###############################################################################
Para generar un certificado "self-signed"
keytool -genkey -alias siplex-management -storetype PKCS12 -keyalg RSA -keysize 2048 -keystore keystore.p12
