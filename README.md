# ZonaFitTrack — Sistema de Gestión de Membresías

Aplicación backend de consola desarrollada en **Java 21** y **MySQL 8** para la administración integral de clientes y membresías de un centro deportivo. El proyecto está diseñado bajo una **arquitectura en capas** y aplica el **patrón de diseño DAO (Data Access Object)** para desacoplar completamente la lógica de negocio de la capa de persistencia.

---

## Arquitectura y Decisiones Técnicas

El sistema separa responsabilidades en tres paquetes principales dentro de `zona_fittrack`:

* **`dominio` (`Cliente.java`):** Entidad POJO que modela el dominio del negocio, encapsulando atributos, sobrecarga de constructores (para inserción, búsqueda y actualización) y contratos `equals`/`hashCode`.
* **`datos` (`IClienteDAO.java`, `ClienteDAO.java`):** Implementación del patrón DAO. La interfaz `IClienteDAO` define el contrato de operaciones CRUD, permitiendo sustituir el motor de base de datos o migrar hacia Spring Data JPA sin alterar la capa de presentación.
* **`conexion` (`Conexion.java`):** Gestión centralizada de la conexión JDBC hacia MySQL.

### Buenas Prácticas Aplicadas
* **Prevención de Inyección SQL:** Uso estricto de `PreparedStatement` con parámetros posicionales (`?`) en todas las operaciones de lectura y escritura.
* **Integridad de Datos:** Diseño relacional con llave primaria subrogada autoincremental (`id`) y restricción de unicidad (`UNIQUE`) sobre la llave natural de negocio (`membresia`).
* **Gestión Segura de Recursos:** Cierre explícito de conexiones (`Connection`) en bloques `finally` para evitar fugas de memoria y saturación del servidor.

---

## Stack Tecnológico

* **Lenguaje:** Java 21 (JDK 21)
* **Gestión de Dependencias:** Apache Maven
* **Base de Datos:** MySQL 8.0
* **Conectividad:** MySQL Connector/J 8.3.0 (JDBC)

---

## Esquema de Base de Datos

Para ejecutar el proyecto localmente, crea la base de datos y la tabla ejecutando el siguiente script en MySQL:

```sql
CREATE DATABASE IF NOT EXISTS zona_fittrack_db;
USE zona_fittrack_db;

CREATE TABLE cliente (
    id INT NOT NULL AUTO_INCREMENT,
    nombre VARCHAR(45) NOT NULL,
    apellido VARCHAR(45) NOT NULL,
    membresia INT NOT NULL,
    PRIMARY KEY (id),
    UNIQUE INDEX membresia_UNIQUE (membresia ASC)
);