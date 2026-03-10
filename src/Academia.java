import java.util.ArrayList;
import java.util.List;

public class Academia implements IAcademia{
    private List<Persona> personas;
    private String nombre;

    public Academia(String nombre) {
        this.nombre = nombre;
        this.personas = new ArrayList<>();
    }

    // Getters
    public String getNombre() {
        return nombre;
    }

    public List<Persona> getPersonas() {
        return new ArrayList<>(personas); // Devuelve copia para mantener encapsulamiento
    }

    // Métodos para alumnos
    public Alumno crearAlumno(String nombre, String dni, int edad) {
        // Validar que el DNI no exista
        if (buscarPersonaPorDni(dni) != null) {
            throw new IllegalArgumentException("Ya existe una persona con ese DNI");
        }

        Alumno alumno = new Alumno(nombre, dni, edad);
        personas.add(alumno);
        return alumno;
    }

    public boolean asignarNotaAlumno(String dni, double nota) {
        Persona persona = buscarPersonaPorDni(dni);
        if (persona instanceof Alumno) {
            ((Alumno) persona).asignarNota(nota);
            return true;
        }
        return false;
    }

    public List<Alumno> getAlumnos() {
        List<Alumno> alumnos = new ArrayList<>();
        for (Persona p : personas) {
            if (p instanceof Alumno) {
                alumnos.add((Alumno) p);
            }
        }
        return alumnos;
    }

    // Métodos para profesores
    public Profesor crearProfesor(String nombre, String dni, int edad) {
        // Validar que el DNI no exista
        if (buscarPersonaPorDni(dni) != null) {
            throw new IllegalArgumentException("Ya existe una persona con ese DNI");
        }

        Profesor profesor = new Profesor(nombre, dni, edad);
        personas.add(profesor);
        return profesor;
    }

    public boolean asignarSueldoProfesor(String dni, double sueldo) {
        Persona persona = buscarPersonaPorDni(dni);
        if (persona instanceof Profesor) {
            ((Profesor) persona).asignarSueldo(sueldo);
            return true;
        }
        return false;
    }

    public List<Profesor> getProfesores() {
        List<Profesor> profesores = new ArrayList<>();
        for (Persona p : personas) {
            if (p instanceof Profesor) {
                profesores.add((Profesor) p);
            }
        }
        return profesores;
    }

    // Métodos de búsqueda
    public Persona buscarPersonaPorDni(String dni) {
        for (Persona p : personas) {
            if (p.getDni().equals(dni)) {
                return p;
            }
        }
        return null;
    }

    // Método para mostrar todas las personas (formateado)
    public String listarTodos() {
        StringBuilder sb = new StringBuilder();

        sb.append("\n=== ").append(nombre).append(" ===\n");

        sb.append("\n📚 ALUMNOS:\n");
        List<Alumno> alumnos = getAlumnos();
        if (alumnos.isEmpty()) {
            sb.append("  No hay alumnos registrados\n");
        } else {
            for (int i = 0; i < alumnos.size(); i++) {
                sb.append("  ").append(i + 1).append(". ").append(alumnos.get(i).toString()).append("\n");
            }
        }

        sb.append("\n👨‍🏫 PROFESORES:\n");
        List<Profesor> profesores = getProfesores();
        if (profesores.isEmpty()) {
            sb.append("  No hay profesores registrados\n");
        } else {
            for (int i = 0; i < profesores.size(); i++) {
                sb.append("  ").append(i + 1).append(". ").append(profesores.get(i).toString()).append("\n");
            }
        }

        return sb.toString();
    }

    // Método para obtener estadísticas
    public String getEstadisticas() {
        return String.format(
                "Total personas: %d | Alumnos: %d | Profesores: %d",
                personas.size(),
                getAlumnos().size(),
                getProfesores().size()
        );
    }
}