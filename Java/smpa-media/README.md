# README appcode-smentity



# Ejecución

Para ejecutar el microservicio se usa el siguiente comando:

`java -jar -Dspring.profiles.active=local,nossl appcode-smentity-core-X.X.X.jar`

El atributo `-Dspring.profiles.active` determina los perfiles de ejecución activados por el microservicio. El perfil de ejecución determina la configuración del microservicio. 

**Perfiles de ejecución que definen configuración general** 
* **local**: configuración tipica para ambientes de producción
* **docker**: configuración para ejecución en cluster Kubernetes
* **development**: configuración para ambientes de desarrollo

**Perfiles de ejecución relacionados con operación multitenant**
* **multitenant**: habilita el core para operar completamente como microservicio multinenat
* **nomultitenant**: siempre direcciona al schema sm, aunque lleguen peticiones con tenantId diferentes

**Perfiles de ejecución relacionados con la seguridad**
* **nossl**: No habilita https
* **ssl**: Habilita https con certificado autogenerado


Se pueden reemplazar parámetros de configuración del perfil de ejecución agregando nuevos valores de configuración. Se usa el mismo key definido en el archivo properties antecedido de dos guiones. Por ejemplo:

`java -jar -Dspring.profiles.active=local,nossl appcode-smentity-core-X.X.X.jar --server.port=4123`

También se pueden usar archivos properties externos:

`java -jar -Dspring.profiles.active=local,nossl appcode-smentity-core-X.X.X.jar --spring.config.location=/sm/core/config/sm.properties,/sm/core/config/smentity.properties`

La configuración del logger tambien se realiza a traves de argumentos de la JVM:

`java -jar -Dspring.profiles.active=local,nossl -Dlog4j.configurationFile=log4j2-production.xml appcode-smentity-core-X.X.X.jar`

Los archivos de configuración de log disponibles son: log4j2.xml, log4j2a.xml, log4j2b.xml log4j2c.xml, log4j2-production.xml, log4j2a-production.xml, log4j2b-production.xml log4j2c-production.xml

Los archivos de log se pueden revisar en la carpeta `/sm/log`

# Configuración

Las propiedades de configuracion se pueden consultar en [WIKI Tecnica Microservicio](https://labs.ospinternational.com:3900/sm/base/appcode-smentity/-/wikis/home)

## Parámetros

| Parámetro | Valor por Defecto | Descripción |
|--|--|--|



# Documentación

- [WIKI Tecnica Microservicio](https://labs.ospinternational.com:3900/sm/base/appcode-smentity/-/wikis/home)
- [Plataforma SM](https://labs.ospinternational.com:3900/training/development2/sm)
- [Referencia SM](https://labs.ospinternational.com:3900/training/development2/referencia/-/wikis/home)




