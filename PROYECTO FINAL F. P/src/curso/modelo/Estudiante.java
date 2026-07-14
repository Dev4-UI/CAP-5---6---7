package edu.curso.modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase Estudiante que hereda de Persona (Cap. 7: Herencia).
 * Reutiliza atributos y métodos del padre mediante extends/super,
 * y sobrescribe comportamiento propio (saludar, toString).
 */
public class Estudiante extends Persona {

    private String matricula;
    private double promedio;
    private List<String> cursosInscritos;

    public Estudiante(String nombre, String apellido, int edad, String correo, String matricula) {
        super(nombre, apellido, edad, correo); // llamada al constructor de la clase padre
        this.matricula = matricula;
        this.promedio = 0.0;
        this.cursosInscritos = new ArrayList<>();
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double promedio) {
        if (promedio >= 0 && promedio <= 100) {
            this.promedio = promedio;
        } else {
            System.out.println("Promedio inválido, debe estar entre 0 y 100.");
        }
    }

    public void inscribirCurso(String nombreCurso) {
        cursosInscritos.add(nombreCurso);
        System.out.println(getNombreCompleto() + " se inscribió en " + nombreCurso);
    }

    public List<String> getCursosInscritos() {
        return cursosInscritos;
    }

    // Sobrescritura de método heredado (polimorfismo)
    @Override
    public void saludar() {
        System.out.println("Hola, soy el estudiante " + getNombreCompleto()
                + " con matrícula " + matricula);
    }

    @Override
    public String toString() {
        return "Estudiante{" + getNombreCompleto() + ", matricula='" + matricula
                + "', promedio=" + promedio + "}";
    }
}
