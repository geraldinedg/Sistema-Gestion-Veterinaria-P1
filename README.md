[README.md](https://github.com/user-attachments/files/35819121/README.md)
# VetCare — Sistema de gestión veterinaria

Aplicación de escritorio para apoyar la gestión de un refugio veterinario y sus campañas. Está desarrollada en Java con Swing y utiliza MySQL para almacenar la información.

## Módulos

- **Inicio de sesión:** acceso según el rol del usuario.
- **Administrador:** vista general y acceso a los módulos disponibles.
- **Veterinario:** registro y búsqueda de animales, además de información de dueños.
- **Asistente:** consulta y actualización de animales, propietarios y participantes.
- **Coordinador:** gestión de campañas y participantes.

## Tecnologías

- Java 21
- Swing (interfaz gráfica)
- Maven
- MySQL Connector/J 9.5.0
- MySQL Server

## Requisitos

- JDK 21
- Maven 3.9 o posterior
- MySQL Server en ejecución
- Una base de datos llamada `sistema_refugios_campanas`

## Configuración de la base de datos

La conexión está definida en `java/Datos/Conexion.java` y apunta a MySQL local, puerto `3306`, con la base `sistema_refugios_campanas`.

Antes de iniciar la aplicación:

1. Instala e inicia MySQL Server.
2. Crea la base de datos `sistema_refugios_campanas`.
3. Crea las tablas que requiere la aplicación.
4. Configura las credenciales de conexión en `Datos/Conexion.java` para tu entorno.

El repositorio no incluye un script SQL de creación de tablas. Las credenciales no deben compartirse ni subirse al repositorio; para uso real, guárdalas fuera del código fuente.

## Ejecutar desde el IDE

1. Abre la carpeta raíz del repositorio como proyecto Maven.
2. Espera a que Maven descargue `mysql-connector-j`.
3. Verifica la conexión y la base de datos.
4. Ejecuta la clase `Principal.VistaPrincipal`.

## Compilar con Maven

Desde la carpeta que contiene `pom.xml`:

```bash
mvn clean package
```

El `pom.xml` configura `java/` como carpeta de código fuente y copia los recursos gráficos desde esa carpeta. Si los fuentes están ubicados en otro directorio en tu copia local, ajusta `sourceDirectory` y `resources` en `pom.xml` para que coincidan con la estructura real.

## Estructura principal

```text
java/
├── Controladores/   # Lógica de interacción entre vistas y datos
├── DAO/             # Acceso a datos
├── Datos/           # Conexión a MySQL
├── Modelos/         # Entidades y modelos
├── Principal/       # Punto de entrada
└── Vista/           # Ventanas Swing por módulo
```

## Notas

- La aplicación requiere que MySQL y las tablas necesarias estén disponibles para iniciar sesión y cargar datos.
- Los usuarios y contraseñas válidos dependen de los registros configurados en la base de datos.
- No se incluye información de acceso en esta documentación.
