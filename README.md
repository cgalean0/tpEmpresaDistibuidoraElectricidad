

╔╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╗
╠╬╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╬╣
╠╣                                           ╠╣
╠╣                                           ╠╣
╠╣  ╔═╗┌─┐┌─┐┌┬┐┬┌─┐┌┐┌  ╦╔═╦ ╦┌─┐┌┬┐┌┬┐┌─┐  ╠╣
╠╣  ║ ╦├┤ └─┐ │ ││ ││││  ╠╩╗║║║├─┤ │  │ └─┐  ╠╣
╠╣  ╚═╝└─┘└─┘ ┴ ┴└─┘┘└┘  ╩ ╩╚╩╝┴ ┴ ┴  ┴ └─┘  ╠╣
╠╣                                           ╠╣
╠╣                                           ╠╣
╠╬╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╬╣
╚╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╝

# Trabajo práctico Base de datos 2025
Trabajo practico donde en equipo nos centramos en resolver un problema para un empresa de distribucion electrica, donde tenemos la creacion de la base de datos y la coneccion mediante un programa Java


## Configuración
Para ejecutar el proyecto

### Importante!!
Tener `maven` instalado.

#### Paso 1: 

Cree un archivo `config.properties` en la raíz con el siguiente contenido:
```properties
db.url=jdbc:mysql://[su_host]/EmpresaDistribucionElectrica
db.user=[su_usuario]
db.password=[su_contraseña]
```

#### Paso 2:
Ejecutar el siguiente comando en la terminal

```bash
mvn compile exec:java -Dexec.mainClass="com.basededatos.App"
```