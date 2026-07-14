package edu.curso.app;

import edu.curso.modelo.Curso;
import edu.curso.modelo.Estudiante;
import edu.curso.modelo.Persona;
import edu.curso.modelo.Profesor;

/**
 * Clase principal: integra y demuestra los conceptos de los
 * capítulos 5 (POO), 6 (Constructores/static) y 7 (Herencia).
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GESTIÓN ESCOLAR ===\n");

        // Cap. 6: instanciación con constructores sobrecargados
        Profesor prof1 = new Profesor("Laura", "Méndez", 35, "laura.mendez@escuela.edu",
                "Programación", 15000.0);
        Profesor prof2 = new Profesor("Carlos", "Ruiz", 42, "carlos.ruiz@escuela.edu",
                "Matemáticas", 16500.0);

        Estudiante est1 = new Estudiante("Ana", "García", 20, "ana.garcia@correo.com", "A001");
        Estudiante est2 = new Estudiante("Luis", "Pérez", 21, "luis.perez@correo.com", "A002");
        Estudiante est3 = new Estudiante("María", "López", 19, "maria.lopez@correo.com", "A003");

        est1.setPromedio(90);
        est2.setPromedio(85);
        est3.setPromedio(95);

        // Cap. 7: polimorfismo -> saludar() se comporta distinto según la subclase real
        Persona[] personas = { prof1, prof2, est1, est2, est3 };
        System.out.println("--- Saludos (polimorfismo) ---");
        for (Persona p : personas) {
            p.saludar();
        }

        // Cap. 5: sobrecarga de métodos
        System.out.println("\n--- Sobrecarga de métodos ---");
        System.out.println(est1.getNombreCompleto());
        System.out.println(est1.getNombreCompleto(true));

        // Composición: Curso contiene Profesor y Estudiantes
        Curso curso1 = new Curso("Programación en Java", "JAVA-101", prof1);
        curso1.matricularEstudiante(est1);
        curso1.matricularEstudiante(est2);
        curso1.matricularEstudiante(est3);

        System.out.println("\n--- Información del curso ---");
        curso1.mostrarInformacion();
        System.out.printf("Promedio grupal: %.2f%n", curso1.calcularPromedioGrupal());

        // Cap. 6: miembros estáticos
        System.out.println("\n--- Estadísticas del sistema (static) ---");
        System.out.println("Total de personas creadas: " + Persona.getContadorPersonas());
        System.out.println("Total de cursos creados: " + Curso.getContadorCursos());

        // Método propio de Profesor
        System.out.println("\n--- Aumento de salario propuesto (10%) ---");
        System.out.printf("Nuevo salario de %s: %.2f%n",
                prof1.getNombreCompleto(), prof1.calcularAumento(10));

        // toString() sobrescrito en cada subclase
        System.out.println("\n--- toString() de cada objeto ---");
        for (Persona p : personas) {
            System.out.println(p);
        }
    }
}
