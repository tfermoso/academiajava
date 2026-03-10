public class Profesor extends Persona {
    private double sueldo;

    public Profesor(String nombre, String dni, int edad) {
        super(nombre, dni, edad);
        this.sueldo = 0;
    }

    public void asignarSueldo(double sueldo) {
        this.sueldo = sueldo;
    }

    public double getSueldo() {
        return sueldo;
    }

    @Override
    public String toString() {
        String baseInfo = super.toString();
        if (sueldo > 0) {
            return baseInfo + " | Sueldo: $" + sueldo;
        } else {
            return baseInfo + " | Sueldo: No asignado";
        }
    }
}