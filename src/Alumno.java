public class Alumno extends Persona {
    private  Double nota;

    public Alumno(String nombre, String dni, int edad) {
        super(nombre,dni,edad);
    }

    public Double getNota() {
        return nota;
    }

    public void setNota(Double nota) {
        this.nota = nota;
    }

    @Override
    public String toString() {
        return "Alumno{" +
                super.toString()+", "+
                "nota=" + nota +
                '}';
    }
}
