public abstract class Persona {
    protected String nombre;
    protected String dni;
    protected int edad;

    public Persona(String nombre, String dni, int edad) {
        this.nombre = nombre;
        this.dni = dni;
        this.edad = edad;
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + " | DNI: " + dni + " | Edad: " + edad;
    }
}