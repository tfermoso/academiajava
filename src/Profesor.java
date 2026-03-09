public class Profesor  extends Persona{
    private Double suelo;

    public Profesor(String nombre, String dni, int edad) {
        super(nombre,dni,edad);
    }

    public Double getSuelo() {
        return suelo;
    }

    public void setSuelo(Double suelo) {
        this.suelo = suelo;
    }

    @Override
    public String toString() {
        return "Profesor{" +
                super.toString()+", "+
                "suelo=" + suelo +
                '}';
    }
}
