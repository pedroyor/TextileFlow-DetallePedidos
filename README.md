# TextileFlow ERP - Detalle de pedidos

Evidencia GA7-220501096-AA2-EV01.

Aplicacion de consola que registra, consulta, actualiza y elimina detalles de pedidos mediante JDBC.

## Requisitos

- JDK 21.
- MySQL 8 y el esquema textileflow_erp de la Guia 6.
- MySQL Connector/J. Descarga el ZIP de https://dev.mysql.com/downloads/connector/j/
  y copia el archivo JAR en una carpeta lib junto a src.

## Ejecucion en PowerShell

Desde la carpeta del proyecto, compila y ejecuta:

    javac -encoding UTF-8 -d out src/textileflow/modelo/DetallePedido.java src/textileflow/datos/ConexionBD.java src/textileflow/datos/DetallePedidoDAO.java src/textileflow/Aplicacion.java
    $env:DB_USUARIO = Read-Host "Usuario de MySQL"
    $env:DB_CLAVE = [System.Net.NetworkCredential]::new("mysql", (Read-Host "Clave de MySQL" -AsSecureString)).Password
    java -cp "out;lib/*" textileflow.Aplicacion

La conexion usa localhost:3306 por defecto. Si tu servidor usa otra direccion
o puerto, configura DB_URL con la URL JDBC correspondiente.
