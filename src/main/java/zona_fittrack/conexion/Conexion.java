package zona_fittrack.conexion;
import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {
    public static Connection getConexion(){
        Connection conexion = null;
        var baseDatos = "zona_fittrack_db";
        var url = "jdbc:mysql://localhost:3307/" + baseDatos;
        var usuario = System.getenv().getOrDefault("DB_USER", "root");
        var password = System.getenv().getOrDefault("DB_PASSWORD", "tu_password");


        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(url, usuario, password);
        }catch (Exception e){
            System.out.println("error al conectar a db "+ e.getMessage());
        }
        return conexion;
    }

    public static void main(String[] args) {
        var conexion = Conexion.getConexion();

        if(conexion != null){
            System.out.println("conexion exitosa " + conexion);
        }else {
            System.out.println("error al conectarse");
        }
    }


}
