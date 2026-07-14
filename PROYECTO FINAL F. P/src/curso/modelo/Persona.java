package edu.curso.modelo;

/**
 * Clase base que representa a una persona dentro del sistema escolar.
 * Aplica encapsulamiento (Cap. 5), constructores sobrecargados y
 * miembros static (Cap. 6). Sirve como superclase para Estudiante
 * y Profesor (Cap. 7: Herencia).
 */
public class Persona {

    // Atributos privados -> encapsulamiento
    private String nombre;
    private String apellido;
    private int edad;
    private String correo;

    // Variable de clase (static): cuenta cuántas personas se han creado
    private static int contadorPersonas = 0;

    // Constructor por defecto (delega en el constructor con parámetros)
    public Persona() {
        this("Sin nombre", "Sin apellido", 0, "sin-correo@dominio.com");
    }

    // Constructor sobrecargado sin correo
    public Persona(String nombre, String apellido, int edad) {
        this(nombre, apellido, edad, "sin-correo@dominio.com");
    }

    // Constructor principal con todos los parámetros
    public Persona(String nombre, String apellido, int edad, String correo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.correo = correo;
        contadorPersonas++;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad >= 0) {
            this.edad = edad;
        } else {
            System.out.println("Edad inválida, se conserva el valor anterior.");
        }
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    // Método sin retorno, sin parámetros
    public void saludar() {
        System.out.println("Hola, mi nombre es " + nombre + " " + apellido);
    }

    // Método con retorno, sin parámetros
    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }

    // Sobrecarga de método (mismo nombre, distinta firma)
    public String getNombreCompleto(boolean mayusculas) {
        String completo = nombre + " " + apellido;
        return mayusculas ? completo.toUpperCase() : completo;
    }

    // Método estático: pertenece a la clase, no a una instancia
    public static int getContadorPersonas() {
        return contadorPersonas;
    }

    // Será sobrescrito (@Override) en las subclases -> polimorfismo
    @Override
    public String toString() {
        return "Persona{nombre='" + nombre + "', apellido='" + apellido
                + "', edad=" + edad + ", correo='" + correo + "'}";
    }
}
