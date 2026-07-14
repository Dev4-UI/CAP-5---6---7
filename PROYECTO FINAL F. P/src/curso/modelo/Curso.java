package edu.curso.modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase Curso: demuestra composición (un Curso "tiene" un Profesor
 * y una lista de Estudiante) además de un contador static (Cap. 6).
 */
public class Curso {

    private String nombre;
    private String codigo;
    private Profesor profesorTitular;
    private List<Estudiante> estudiantes;

    private static int contadorCursos = 0;

    public Curso(String nombre, String codigo, Profesor profesorTitular) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.profesorTitular = profesorTitular;
        this.estudiantes = new ArrayList<>();
        contadorCursos++;
    }

    public void matricularEstudiante(Estudiante estudiante) {
        estudiantes.add(estudiante);
        estudiante.inscribirCurso(this.nombre);
    }

    public double calcularPromedioGrupal() {
        if (estudiantes.isEmpty()) {
            return 0.0;
        }
        double suma = 0;
        for (Estudiante e : estudiantes) {
            suma += e.getPromedio();
        }
        return suma / estudiantes.size();
    }

    public void mostrarInformacion() {
        System.out.println("Curso: " + nombre + " (" + codigo + ")");
        System.out.println("Profesor: " + profesorTitular.getNombreCompleto());
        System.out.println("Total de estudiantes: " + estudiantes.size());
    }

    public String getNombre() {
        return nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public List<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public static int getContadorCursos() {
        return contadorCursos;
    }
}
