import java.util.List;

public interface IAcademia {

    String getNombre();

    List<Persona> getPersonas();

    Alumno crearAlumno(String nombre, String dni, int edad);

    boolean asignarNotaAlumno(String dni, double nota);

    List<Alumno> getAlumnos();

    Profesor crearProfesor(String nombre, String dni, int edad);

    boolean asignarSueldoProfesor(String dni, double sueldo);

    List<Profesor> getProfesores();

    Persona buscarPersonaPorDni(String dni);

    String listarTodos();

    String getEstadisticas();
}