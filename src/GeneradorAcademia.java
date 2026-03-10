import java.sql.Connection;

public  class GeneradorAcademia {
    public static IAcademia crear(){
        try {
            Connection con=ConexionMySQL.obtenerConexion();
            return  new AcademiaSQL("Mi Academia",con);
        }catch (Exception e){
            System.out.println(e.getMessage());
            return new Academia("Mi Academia");
        }
    }
}
