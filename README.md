# FrutiladoSistema

Proyecto Java correspondiente a la Evidencia GA7-220501096-AA1-EV05 del SENA.

## Descripcion

FrutiladoSistema es un modulo de gestion de productos para un sistema de facturacion electronica y gestion de inventarios de la heladeria Frutilado.

El proyecto implementa operaciones CRUD completas sobre la entidad Producto, aplicando arquitectura por capas con conexion JDBC hacia una base de datos MySQL.

## Tecnologias utilizadas

- Java JDK 17
- JDBC
- MySQL
- Maven
- Visual Studio Code
- Git

## Estructura del proyecto

```text
FrutiladoSistema/
|
+-- src/
|   +-- conexion/
|   |   +-- ConexionBD.java
|   +-- modelo/
|   |   +-- Producto.java
|   +-- dao/
|   |   +-- ProductoDAO.java
|   +-- principal/
|       +-- Main.java
+-- base_datos/
|   +-- frutilado_db.sql
+-- .gitignore
+-- README.md
+-- pom.xml
```

## Configuracion de MySQL

La aplicacion utiliza la siguiente configuracion de conexion:

- Base de datos: `frutilado_db`
- Host: `localhost`
- Puerto: `3306`
- Usuario: `root`
- Contrasena: `12345`
- Driver JDBC: `com.mysql.cj.jdbc.Driver`

Antes de ejecutar el proyecto, cree la base de datos y las tablas ejecutando el script:

```bash
mysql -u root -p < base_datos/frutilado_db.sql
```

Ingrese la contrasena `12345` cuando MySQL la solicite.

Tambien puede ejecutar el contenido del archivo `base_datos/frutilado_db.sql` desde MySQL Workbench, phpMyAdmin o la terminal de MySQL.

## Ejecucion del proyecto

Desde la carpeta raiz del proyecto, compile con Maven:

```bash
mvn clean compile
```

Ejecute la clase principal:

```bash
mvn exec:java
```

La clase `principal.Main` realiza una prueba basica del CRUD:

1. Inserta un producto.
2. Consulta los productos registrados.
3. Actualiza el producto insertado.
4. Consulta nuevamente.
5. Elimina el producto.
6. Muestra el resultado final.

## Ejecucion en Visual Studio Code

1. Abra Visual Studio Code.
2. Seleccione `File > Open Folder`.
3. Abra la carpeta `FrutiladoSistema`.
4. Instale las extensiones recomendadas para Java:
   - Extension Pack for Java
   - Maven for Java
5. Verifique que MySQL este iniciado y que exista la base de datos `frutilado_db`.
6. Abra el archivo `src/principal/Main.java`.
7. Ejecute el proyecto desde el boton `Run` o desde la terminal con:

```bash
mvn exec:java
```

## Operaciones CRUD implementadas

- Insertar producto.
- Consultar productos.
- Actualizar producto.
- Eliminar producto.

Todas las operaciones usan `PreparedStatement` para enviar consultas parametrizadas a MySQL.
