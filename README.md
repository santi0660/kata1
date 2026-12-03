# Kata 1 — Familiarización con IntelliJ IDEA y flujo básico de Git/GitHub

## 1. Objetivo

Microproyecto en Java. El objetivo de esta kata es automatizar el uso cotidiano de IntelliJ IDEA (creación de proyectos, navegación, refactorización, ejecución y depuración) y afianzar el flujo básico de trabajo con Git y GitHub mediante repetición deliberada.

## 2. Entorno, dependencias y versión de JDK

* **IDE:** IntelliJ IDEA
* **JDK:** OpenJDK 26
* **Dependencias externas:** Ninguna. Utiliza únicamente la biblioteca estándar de Java (`java.time.LocalDate`).

## 3. Estructura del proyecto y clases principales

El código fuente sigue la estructura `software.ulpgc.kata1`:

```text
kata1/
├── .gitignore
├── README.md
└── src/
    └── software/
        └── ulpgc/
            └── kata1/
                ├── Main.java
                └── Person.java
```

* **`Person` (`record`):** Clase de dominio inmutable con los atributos privados `name` (`String`) y `birthday` (`LocalDate`), junto con el método de cálculo derivado para obtener la edad actual a partir de la fecha de nacimiento.
* **`Main`:** Punto de entrada de la aplicación. Hace la ejecución instanciando un objeto `Person`, invocando sus métodos y mostrando el resultado por consola.

## 4. Cómo clonar y ejecutar

1. Clona el repositorio:
   ```bash
   git clone https://github.com/santi0660/kata1.git
   ```
2. Abre la carpeta raíz del proyecto (`kata1`) en IntelliJ IDEA.
3. Verifica que el SDK del proyecto OpenJDK 26 está asignado.
4. Abre `src/software/ulpgc/kata1/Main.java` y ejecútalo pulsando el icono de **Run** junto a `main`.

## 5. Shortcuts de IntelliJ IDEA practicados

* `Alt + Insert`: Crear nuevas clases, registros (`record`) y generar código.
* `Ctrl + Alt + C`: Extraer un valor o expresión a una constante automáticamente.
* `Shift + F10` / `Shift + F9`: Ejecutar y depurar la configuración activa.
* `Ctrl + B`: Navegar a la declaración de una clase o método.
* `Alt + 0`: Realizar commits.

## 6. Flujo Git y GitHub

* **Rama principal (`master`):** Contiene la versión final.
* **Rama de desarrollo (`develop`):** Rama utilizada para el trabajo habitual.
* **Commits progresivos:** El historial refleja la evolución paso a paso del proyecto.
* **Sincronización:** Todas las ramas se han publicado en GitHub.

## 7. Repeticiones de la kata

Para practicar la repetición, el repositorio incluye tres iteraciones separadas por ramas:

1. **Repetición 1 (`master` / `develop`) — Versión final evaluable:** Entidad `Person` (`record`) con atributos `name` y `birthday` y cálculo derivado de edad.
2. **Repetición 2 (`repeticion-2`):** Entidad `Student` con método derivado `average()` para calcular la nota media.
3. **Repetición 3 (`repeticion-3`):** Entidad `Task` con método derivado `isOverdue()` para comprobar si la tarea está vencida respecto a la fecha actual.

## 8. Vídeo explicativo

* **Enlace al vídeo:** https://youtu.be/7PLIK7GpOXk