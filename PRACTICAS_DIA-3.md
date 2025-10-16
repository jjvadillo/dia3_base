# Práctica Día 3: Java + Maven

**Duración:** 90 minutos | **Nivel:** Intermedio

## Objetivos

- Comprender la estructura de un proyecto Maven
- Gestionar dependencias
- Ejecutar tests con JUnit 5
- Compilar y empaquetar aplicaciones

## Ejercicios Principales

### Ejercicio 1: Explorar el POM (15 min)

Abre `pom.xml` y familiarízate con:
- `<dependencies>`: JUnit 5, AssertJ
- `<build><plugins>`: Compiler, Surefire, JAR, Exec

### Ejercicio 2: Comandos Maven (20 min)

Ejecuta en terminal:

```bash
mvn clean          # Limpiar
mvn compile        # Compilar
mvn test           # Ejecutar tests
mvn package        # Crear JAR
mvn exec:java      # Ejecutar aplicación
```

### Ejercicio 3: Añadir Dependencia (15 min)

Añade Gson al `pom.xml`:

```xml
<dependency>
    <groupId>com.google.code.gson</groupId>
    <artifactId>gson</artifactId>
    <version>2.10.1</version>
</dependency>
```

Crea un método para serializar `Book` a JSON.

### Ejercicio 4: Crear Tests (40 min)

Completa los tests en `BookTest.java` y `LibraryServiceTest.java`:
- Test de validaciones
- Test de préstamos
- Test de búsquedas

**Criterio de éxito:** Todos los tests pasan con `mvn test`.