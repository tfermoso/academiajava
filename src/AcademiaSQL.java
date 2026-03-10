import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AcademiaSQL implements IAcademia {
    private String nombre;
    private Connection con;

    public AcademiaSQL(String nombre, Connection con) {
        this.nombre = nombre;
        this.con = con;
    }

    @Override
    public String getNombre() {
        return nombre;
    }

    @Override
    public List<Persona> getPersonas() {
        List<Persona> personas = new ArrayList<>();
        personas.addAll(getAlumnos());
        personas.addAll(getProfesores());
        return personas;
    }

    @Override
    public Alumno crearAlumno(String nombre, String dni, int edad) {
        if (buscarPersonaPorDni(dni) != null) {
            throw new IllegalArgumentException("Ya existe una persona con ese DNI");
        }

        String sql = "INSERT INTO alumnos (nombre, dni, edad, nota) VALUES (?, ?, ?, ?)";

        try (PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setString(1, nombre);
            stm.setString(2, dni);
            stm.setInt(3, edad);
            stm.setDouble(4, 0.0);

            int filas = stm.executeUpdate();

            if (filas > 0) {
                return new Alumno(nombre, dni, edad);
            }
        } catch (Exception e) {
            System.out.println("Error al crear alumno: " + e.getMessage());
        }

        return null;
    }

    @Override
    public boolean asignarNotaAlumno(String dni, double nota) {
        String sql = "UPDATE alumnos SET nota = ? WHERE dni = ?";

        try (PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setDouble(1, nota);
            stm.setString(2, dni);

            return stm.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Error al asignar nota al alumno: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Alumno> getAlumnos() {
        List<Alumno> alumnos = new ArrayList<>();
        String sql = "SELECT nombre, dni, edad, nota FROM alumnos";

        try (
                PreparedStatement stm = con.prepareStatement(sql);
                ResultSet rs = stm.executeQuery()
        ) {
            while (rs.next()) {
                String nombre = rs.getString("nombre");
                String dni = rs.getString("dni");
                int edad = rs.getInt("edad");
                double nota = rs.getDouble("nota");

                Alumno alumno = new Alumno(nombre, dni, edad);
                alumno.asignarNota(nota);
                alumnos.add(alumno);
            }
        } catch (Exception e) {
            System.out.println("Error en getAlumnos(): " + e.getMessage());
        }

        return alumnos;
    }

    @Override
    public Profesor crearProfesor(String nombre, String dni, int edad) {
        if (buscarPersonaPorDni(dni) != null) {
            throw new IllegalArgumentException("Ya existe una persona con ese DNI");
        }

        String sql = "INSERT INTO profesores (nombre, dni, edad, sueldo) VALUES (?, ?, ?, ?)";

        try (PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setString(1, nombre);
            stm.setString(2, dni);
            stm.setInt(3, edad);
            stm.setDouble(4, 0.0);

            int filas = stm.executeUpdate();

            if (filas > 0) {
                return new Profesor(nombre, dni, edad);
            }
        } catch (Exception e) {
            System.out.println("Error al crear profesor: " + e.getMessage());
        }

        return null;
    }

    @Override
    public boolean asignarSueldoProfesor(String dni, double sueldo) {
        String sql = "UPDATE profesores SET sueldo = ? WHERE dni = ?";

        try (PreparedStatement stm = con.prepareStatement(sql)) {
            stm.setDouble(1, sueldo);
            stm.setString(2, dni);

            return stm.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Error al asignar sueldo al profesor: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Profesor> getProfesores() {
        List<Profesor> profesores = new ArrayList<>();
        String sql = "SELECT nombre, dni, edad, sueldo FROM profesores";

        try (
                PreparedStatement stm = con.prepareStatement(sql);
                ResultSet rs = stm.executeQuery()
        ) {
            while (rs.next()) {
                String nombre = rs.getString("nombre");
                String dni = rs.getString("dni");
                int edad = rs.getInt("edad");
                double sueldo = rs.getDouble("sueldo");

                Profesor profesor = new Profesor(nombre, dni, edad);
                profesor.asignarSueldo(sueldo);
                profesores.add(profesor);
            }
        } catch (Exception e) {
            System.out.println("Error en getProfesores(): " + e.getMessage());
        }

        return profesores;
    }

    @Override
    public Persona buscarPersonaPorDni(String dni) {
        String sqlAlumno = "SELECT nombre, dni, edad, nota FROM alumnos WHERE dni = ?";
        String sqlProfesor = "SELECT nombre, dni, edad, sueldo FROM profesores WHERE dni = ?";

        try (PreparedStatement stmAlumno = con.prepareStatement(sqlAlumno)) {
            stmAlumno.setString(1, dni);

            try (ResultSet rs = stmAlumno.executeQuery()) {
                if (rs.next()) {
                    String nombre = rs.getString("nombre");
                    int edad = rs.getInt("edad");
                    double nota = rs.getDouble("nota");

                    Alumno alumno = new Alumno(nombre, dni, edad);
                    alumno.asignarNota(nota);
                    return alumno;
                }
            }
        } catch (Exception e) {
            System.out.println("Error buscando alumno por DNI: " + e.getMessage());
        }

        try (PreparedStatement stmProfesor = con.prepareStatement(sqlProfesor)) {
            stmProfesor.setString(1, dni);

            try (ResultSet rs = stmProfesor.executeQuery()) {
                if (rs.next()) {
                    String nombre = rs.getString("nombre");
                    int edad = rs.getInt("edad");
                    double sueldo = rs.getDouble("sueldo");

                    Profesor profesor = new Profesor(nombre, dni, edad);
                    profesor.asignarSueldo(sueldo);
                    return profesor;
                }
            }
        } catch (Exception e) {
            System.out.println("Error buscando profesor por DNI: " + e.getMessage());
        }

        return null;
    }

    @Override
    public String listarTodos() {
        StringBuilder sb = new StringBuilder();

        sb.append("\n=== ").append(nombre).append(" ===\n");

        sb.append("\nALUMNOS:\n");
        List<Alumno> alumnos = getAlumnos();
        if (alumnos.isEmpty()) {
            sb.append("  No hay alumnos registrados\n");
        } else {
            for (int i = 0; i < alumnos.size(); i++) {
                sb.append("  ").append(i + 1).append(". ").append(alumnos.get(i)).append("\n");
            }
        }

        sb.append("\nPROFESORES:\n");
        List<Profesor> profesores = getProfesores();
        if (profesores.isEmpty()) {
            sb.append("  No hay profesores registrados\n");
        } else {
            for (int i = 0; i < profesores.size(); i++) {
                sb.append("  ").append(i + 1).append(". ").append(profesores.get(i)).append("\n");
            }
        }

        return sb.toString();
    }

    @Override
    public String getEstadisticas() {
        int totalAlumnos = getAlumnos().size();
        int totalProfesores = getProfesores().size();
        int total = totalAlumnos + totalProfesores;

        return String.format(
                "Total personas: %d | Alumnos: %d | Profesores: %d",
                total,
                totalAlumnos,
                totalProfesores
        );
    }
}