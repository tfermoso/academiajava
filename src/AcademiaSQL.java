import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class AcademiaSQL implements  IAcademia{
   private String nombre;
   private Connection con;

    public AcademiaSQL(String nombre,Connection con) {
        this.nombre = nombre;
        this.con=con;

    }

    @Override
    public String getNombre() {
        return nombre;
    }



    @Override
    public List<Persona> getPersonas() {
        List<Persona> personas = new ArrayList<>();

        try {
            // Leer alumnos
            String sqlAlumnos = "SELECT nombre, dni, edad, nota FROM alumnos";
            PreparedStatement stmAlumnos = con.prepareStatement(sqlAlumnos);
            ResultSet rsAlumnos = stmAlumnos.executeQuery();

            while (rsAlumnos.next()) {
                String nombre = rsAlumnos.getString("nombre");
                String dni = rsAlumnos.getString("dni");
                int edad = rsAlumnos.getInt("edad");
                double nota = rsAlumnos.getDouble("nota");

                Alumno alumno = new Alumno(nombre, dni, edad);
                alumno.asignarNota(nota);

                personas.add(alumno);
            }

            rsAlumnos.close();
            stmAlumnos.close();

            // Leer profesores
            String sqlProfesores = "SELECT nombre, dni, edad, sueldo FROM profesores";
            PreparedStatement stmProfesores = con.prepareStatement(sqlProfesores);
            ResultSet rsProfesores = stmProfesores.executeQuery();

            while (rsProfesores.next()) {
                String nombre = rsProfesores.getString("nombre");
                String dni = rsProfesores.getString("dni");
                int edad = rsProfesores.getInt("edad");
                double sueldo = rsProfesores.getDouble("sueldo");

                Profesor profesor = new Profesor(nombre, dni, edad);
                profesor.asignarSueldo(sueldo);

                personas.add(profesor);
            }

            rsProfesores.close();
            stmProfesores.close();

        } catch (Exception e) {
            System.out.println("Error en getPersonas(): " + e.getMessage());
            return List.of();
        }

        return personas;
    }

    @Override
    public Alumno crearAlumno(String nombre, String dni, int edad) {
        return null;
    }

    @Override
    public boolean asignarNotaAlumno(String dni, double nota) {
        return false;
    }

    @Override
    public List<Alumno> getAlumnos() {
        return List.of();
    }

    @Override
    public Profesor crearProfesor(String nombre, String dni, int edad) {
        return null;
    }

    @Override
    public boolean asignarSueldoProfesor(String dni, double sueldo) {
        return false;
    }

    @Override
    public List<Profesor> getProfesores() {
        return List.of();
    }

    @Override
    public Persona buscarPersonaPorDni(String dni) {
        return null;
    }

    @Override
    public String listarTodos() {
        return "";
    }

    @Override
    public String getEstadisticas() {
        return "";
    }
}
