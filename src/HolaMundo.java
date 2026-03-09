import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HolaMundo {

    public static void main(String[] args){
        Scanner leer=new Scanner(System.in);
        final String MENU_PRINCIPAL = """
            1. Alumnos
            2. Profesores
            3. Salir
            """;
        String op="";
        do{
            System.out.println(MENU_PRINCIPAL);
            op=leer.next();
            switch (op){
                case "1":
                    //Opciones alumnos
                    break;
                case "2":
                    //Opciones profesores
                    break;
                case "3":
                    break;
                default:
                    System.out.println("opción no valida");
            }

        }while (!op.equals("3"));

    }
}

