package edu.curso.modelo;

/**
 * Clase Profesor que hereda de Persona (Cap. 7: Herencia).
 */
public class Profesor extends Persona {

    private String especialidad;
    private double salario;

    public Profesor(String nombre, String apellido, int edad, String correo,
                     String especialidad, double salario) {
        super(nombre, apellido, edad, correo);
        this.especialidad = especialidad;
        this.salario = salario;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        if (salario >= 0) {
            this.salario = salario;
        }
    }

    // Método propio de Profesor, con retorno y parámetro
    public double calcularAumento(double porcentaje) {
        return salario + (salario * porcentaje / 100);
    }

    @Override
    public void saludar() {
        System.out.println("Hola, soy el profesor " + getNombreCompleto()
                + ", especialista en " + especialidad);
    }

    @Override
    public String toString() {
        return "Profesor{" + getNombreCompleto() + ", especialidad='" + especialidad
                + "', salario=" + salario + "}";
    }
}
