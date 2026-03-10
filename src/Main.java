import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static IAcademia academia;

    public static void main(String[] args) {
        // Inicializamos la academia (ahora es reutilizable)
        academia = GeneradorAcademia.crear();

        System.out.println("🎓 SISTEMA DE GESTIÓN ACADÉMICA");
        System.out.println("Bienvenido a: " + academia.getNombre());

        mostrarMenuPrincipal();
    }

    private static void mostrarMenuPrincipal() {
        while (true) {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Alumnos");
            System.out.println("2. Profesores");
            System.out.println("3. Datos");
            System.out.println("4. Salir");
            System.out.print("Selecciona una opción: ");

            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1":
                    mostrarMenuAlumnos();
                    break;
                case "2":
                    mostrarMenuProfesores();
                    break;
                case "3":
                    mostrarMenuDatos();
                    break;
                case "4":
                    System.out.println("¡Hasta luego!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("❌ Opción no válida");
            }
        }
    }

    private static void mostrarMenuAlumnos() {
        while (true) {
            System.out.println("\n=== MENÚ ALUMNOS ===");
            System.out.println("1.1 Nuevo alumno");
            System.out.println("1.2 Asignar nota");
            System.out.println("1.3 Volver");
            System.out.print("Selecciona una opción: ");

            String opcion = scanner.nextLine();

            switch (opcion) {
                case "1.1":
                    nuevoAlumno();
                    return;
                case "1.2":
                    asignarNota();
                    return;
                case "1.3":
                    return;
                default:
                    System.out.println("❌ Opción no válida");
            }
        }
    }

    private static void mostrarMenuProfesores() {
        while (true) {
            System.out.println("\n=== MENÚ PROFESORES ===");
            System.out.println("2.1 Nuevo profesor");
            System.out.println("2.2 Asignar sueldo");
            System.out.println("2.3 Volver");
            System.out.print("Selecciona una opción: ");

            String opcion = scanner.nextLine();

            switch (opcion) {
                case "2.1":
                    nuevoProfesor();
                    return;
                case "2.2":
                    asignarSueldo();
                    return;
                case "2.3":
                    return;
                default:
                    System.out.println("❌ Opción no válida");
            }
        }
    }

    private static void mostrarMenuDatos() {
        while (true) {
            System.out.println("\n=== MENÚ DATOS ===");
            System.out.println("3.1 Buscar por DNI");
            System.out.println("3.2 Mostrar todos");
            System.out.println("3.3 Volver");
            System.out.print("Selecciona una opción: ");

            String opcion = scanner.nextLine();

            switch (opcion) {
                case "3.1":
                    buscarPorDNI();
                    return;
                case "3.2":
                    mostrarTodos();
                    return;
                case "3.3":
                    return;
                default:
                    System.out.println("❌ Opción no válida");
            }
        }
    }

    private static void nuevoAlumno() {
        System.out.println("\n--- NUEVO ALUMNO ---");
        try {
            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();
            System.out.print("DNI: ");
            String dni = scanner.nextLine();
            System.out.print("Edad: ");
            int edad = Integer.parseInt(scanner.nextLine());

            Alumno alumno = academia.crearAlumno(nombre, dni, edad);
            System.out.println("✅ Alumno creado correctamente: " + alumno.getNombre());
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ Error en los datos introducidos");
        }
    }

    private static void asignarNota() {
        System.out.println("\n--- ASIGNAR NOTA ---");

        List<Alumno> alumnos = academia.getAlumnos();

        if (alumnos.isEmpty()) {
            System.out.println("❌ No hay alumnos registrados");
            return;
        }

        System.out.println("Alumnos disponibles:");
        for (int i = 0; i < alumnos.size(); i++) {
            Alumno a = alumnos.get(i);
            System.out.println((i + 1) + ". " + a.getNombre() + " (DNI: " + a.getDni() + ")");
        }

        System.out.print("Selecciona el número del alumno: ");
        try {
            int num = Integer.parseInt(scanner.nextLine()) - 1;

            if (num >= 0 && num < alumnos.size()) {
                System.out.print("Nota a asignar: ");
                double nota = Double.parseDouble(scanner.nextLine());

                boolean asignada = academia.asignarNotaAlumno(alumnos.get(num).getDni(), nota);

                if (asignada) {
                    System.out.println("✅ Nota asignada correctamente");
                } else {
                    System.out.println("❌ No se pudo asignar la nota");
                }
            } else {
                System.out.println("❌ Selección no válida");
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Formato de número incorrecto");
        }
    }

    private static void nuevoProfesor() {
        System.out.println("\n--- NUEVO PROFESOR ---");
        try {
            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();
            System.out.print("DNI: ");
            String dni = scanner.nextLine();
            System.out.print("Edad: ");
            int edad = Integer.parseInt(scanner.nextLine());

            Profesor profesor = academia.crearProfesor(nombre, dni, edad);
            System.out.println("✅ Profesor creado correctamente: " + profesor.getNombre());
        } catch (IllegalArgumentException e) {
            System.out.println("❌ Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ Error en los datos introducidos");
        }
    }

    private static void asignarSueldo() {
        System.out.println("\n--- ASIGNAR SUELDO ---");

        List<Profesor> profesores = academia.getProfesores();

        if (profesores.isEmpty()) {
            System.out.println("❌ No hay profesores registrados");
            return;
        }

        System.out.println("Profesores disponibles:");
        for (int i = 0; i < profesores.size(); i++) {
            Profesor prof = profesores.get(i);
            System.out.println((i + 1) + ". " + prof.getNombre() + " (DNI: " + prof.getDni() + ")");
        }

        System.out.print("Selecciona el número del profesor: ");
        try {
            int num = Integer.parseInt(scanner.nextLine()) - 1;

            if (num >= 0 && num < profesores.size()) {
                System.out.print("Sueldo a asignar: $");
                double sueldo = Double.parseDouble(scanner.nextLine());

                boolean asignado = academia.asignarSueldoProfesor(profesores.get(num).getDni(), sueldo);

                if (asignado) {
                    System.out.println("✅ Sueldo asignado correctamente");
                } else {
                    System.out.println("❌ No se pudo asignar el sueldo");
                }
            } else {
                System.out.println("❌ Selección no válida");
            }
        } catch (NumberFormatException e) {
            System.out.println("❌ Formato de número incorrecto");
        }
    }

    private static void buscarPorDNI() {
        System.out.println("\n--- BUSCAR POR DNI ---");
        System.out.print("Introduce el DNI: ");
        String dni = scanner.nextLine();

        Persona persona = academia.buscarPersonaPorDni(dni);

        if (persona != null) {
            if (persona instanceof Alumno) {
                System.out.println("📚 ALUMNO encontrado:");
            } else if (persona instanceof Profesor) {
                System.out.println("👨‍🏫 PROFESOR encontrado:");
            }
            System.out.println(persona.toString());
        } else {
            System.out.println("❌ No se encontró ninguna persona con ese DNI");
        }
    }

    private static void mostrarTodos() {
        System.out.println(academia.listarTodos());
        System.out.println("\n📊 " + academia.getEstadisticas());
    }
}