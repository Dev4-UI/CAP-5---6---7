# Tarea Final del Curso — Capítulos 5, 6 y 7
## Sistema de Gestión Escolar (POO en Java)

Proyecto que integra los temas de los capítulos indicados en la tarea:

- **Capítulo 5 — Introducción a la POO**: clases, atributos, encapsulamiento
  (`private` + getters/setters), métodos con y sin retorno, métodos con y sin
  parámetros, sobrecarga de métodos, paquetes (`package`).
- **Capítulo 6 — Constructores e instancias**: constructor por defecto,
  constructores sobrecargados, uso de `this`, variables y métodos `static`.
- **Capítulo 7 — Herencia**: `extends`, `super()`, sobrescritura de métodos
  (`@Override`) y polimorfismo.

## Estructura del proyecto

```
proyecto-final/
└── src/
    └── edu/curso/
        ├── modelo/
        │   ├── Persona.java      (clase base)
        │   ├── Estudiante.java   (hereda de Persona)
        │   ├── Profesor.java     (hereda de Persona)
        │   └── Curso.java        (composición: usa Profesor y Estudiante)
        └── app/
            └── Main.java         (clase con el método main, integra todo)
```

## Cómo compilar y ejecutar

Desde la carpeta `proyecto-final/`, en la terminal:

```bash
# Compilar todas las clases dentro de la carpeta bin
javac -d bin -sourcepath src src/edu/curso/app/Main.java

# Ejecutar
java -cp bin edu.curso.app.Main
```

## Salida esperada (resumen)

El programa crea profesores y estudiantes, los saluda de forma polimórfica,
matricula estudiantes en un curso, calcula el promedio grupal, y muestra
las estadísticas `static` (total de personas y cursos creados).

## Notas para el equipo (grupos de hasta 3 personas)

- Si necesitan ampliar el proyecto, este esqueleto es fácil de extender:
  agreguen una clase `Administrativo extends Persona`, o un `Departamento`
  que agrupe varios `Curso`.
- Recuerden documentar con comentarios `//` o `/** ... */` qué parte del
  código corresponde a cada capítulo, tal como se hizo aquí, si el profesor
  lo pide en la rúbrica.
