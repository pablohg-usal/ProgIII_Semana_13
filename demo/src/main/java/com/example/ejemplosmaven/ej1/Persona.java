package com.example.ejemplosmaven.ej1;
/**
 * Representa a una persona mediante sus datos personales.
 * @author Pablo
 */
public class Persona {
    private String nombre;
    private String apellidos;
    private int edad;
    private float peso;
    /**
     * Crea una persona con todos sus datos.
     * @param nombre Nombre de la persona
     * @param apellidos Apellidos de la persona
     * @param edad Edad en años 
     * @param peso Peso en kilogramos
     */
    public Persona(String nombre, String apellidos, int edad, float peso) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
        this.peso = peso;
    }
    /**
     * Obtiene el nombre de la persona.
     * @return Nombre de la persona
     */
    public String getNombre() {
        return nombre;
    }
    /**
     * Modifica el nombre de la persona.
     * @param nombre Nuevo nombre
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    /**
     * Obtiene los apellidos de la persona.
     * @return Apellidos de la persona
     */
    public String getApellidos() {
        return apellidos;
    }
    /**
     * Modifica los apellidos de la persona.
     * @param apellidos Nuevos apellidos
     */
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }
    /**
     * Obtiene la edad de la persona.
     * @return Edad en años
     */
    public int getEdad() {
        return edad;
    }
    /**
     * Modifica la edad de la persona.
     * @param edad Nueva edad en años
     */
    public void setEdad(int edad) {
        this.edad = edad;
    }
    /**
     * Obtiene el peso de la persona.
     * @return Peso en kilogramos
     */
    public float getPeso() {
        return peso;
    }
    /**
     * Modifica el peso de la persona.
     * @param peso Nuevo peso en kilogramos
     */
    public void setPeso(float peso) {
        this.peso = peso;
    }
    /**
     * Crea una persona a partir de una cadena separada por comas.
     * @param cadena Datos con formato nombre,apellidos,edad,peso
     * @return Persona creada con los datos indicados
     * @throws IllegalArgumentException si la cadena no contiene cuatro datos o
     * los datos numéricos no son válidos
     */
    public static Persona fromString(String cadena){
        String[] chunks = cadena.split(",");
        if(chunks.length != 4)
            throw new IllegalArgumentException("Cadena no válida");
        try{
            int edad = Integer.parseInt(chunks[2]);
            float peso = Float.parseFloat(chunks[3]);
            return new Persona(chunks[0], chunks[1], edad, peso);
        }catch(ClassCastException e){
            throw new IllegalArgumentException("No se han introducido números válidos");
        }
    }
}
