# Día 3: Java + Maven

Proyecto Maven para el tercer día del curso, enfocado en gestión de dependencias y construcción de proyectos Java con Maven.

## Objetivos del Día

- Comprender la estructura de un proyecto Maven
- Gestionar dependencias con Maven
- Ejecutar tests unitarios con JUnit 5
- Compilar y empaquetar aplicaciones Java
- Usar Maven desde VSCode y línea de comandos

## Estructura del Proyecto

```
dia3_base/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/curso/app/
│   │   │       ├── Main.java
│   │   │       ├── model/
│   │   │       │   └── Book.java
│   │   │       └── service/
│   │   │           └── LibraryService.java
│   │   └── resources/
│   └── test/
│       └── java/
│           └── com/curso/app/
│               ├── model/
│               │   └── BookTest.java
│               └── service/
│                   └── LibraryServiceTest.java
├── pom.xml
└── README.md
```

## Comandos Maven Esenciales

```bash
# Limpiar el proyecto
mvn clean

# Compilar
mvn compile

# Ejecutar tests
mvn test

# Empaquetar (crear JAR)
mvn package

# Ejecutar la aplicación
mvn exec:java

# Ciclo completo
mvn clean package

# Ejecutar el JAR generado
java -jar target/dia3-java-maven-1.0.0.jar
```

## Dependencias del Proyecto

- **JUnit 5**: Framework de testing
- **AssertJ**: Assertions más legibles para tests

## Ejercicios

### Ejercicio 1: Añadir una Nueva Dependencia

Añade la dependencia de Gson al `pom.xml`:

```xml
<dependency>
    <groupId>com.google.code.gson</groupId>
    <artifactId>gson</artifactId>
    <version>2.10.1</version>
</dependency>
```

### Ejercicio 2: Crear un Test

Crea un test para verificar el método `addBook` de `LibraryService`.

### Ejercicio 3: Generar Documentación

```bash
mvn javadoc:javadoc
```

## Recursos

- [Maven en 5 minutos](https://maven.apache.org/guides/getting-started/maven-in-five-minutes.html)
- [Guía de POM](https://maven.apache.org/guides/introduction/introduction-to-the-pom.html)
- [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)

