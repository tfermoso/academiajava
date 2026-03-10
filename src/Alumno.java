import java.util.ArrayList;
import java.util.List;

public class Alumno extends Persona {
    private List<Double> notas;

    public Alumno(String nombre, String dni, int edad) {
        super(nombre, dni, edad);
        this.notas = new ArrayList<>();
    }

    public void asignarNota(double nota) {
        notas.add(nota);
    }

    public List<Double> getNotas() {
        return new ArrayList<>(notas); // Devuelve copia para mantener encapsulamiento
    }

    @Override
    public String toString() {
        String baseInfo = super.toString();
        if (notas.isEmpty()) {
            return baseInfo + " | Notas: Sin notas asignadas";
        } else {
            return baseInfo + " | Notas: " + notas.toString();
        }
    }
}