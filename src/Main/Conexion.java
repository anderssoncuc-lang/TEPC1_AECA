
package Main;

// Importa DriverManager
//Permite establecece la conexion con la base de datos 
import java.sql.DriverManager;

//Importa Conexion
// Representa la conexion activs entre java y MYSQL
import java.sql.Connection;

//Importa SQLException 
// Permite manejar errores relacionados con la base de datos 
import java.sql.SQLException;

// Declaracion de la clase Conexion
// Esta calse se encarga de conectar Java con MYSQL
public class Conexion {
    //Variables que almacena el uduario de MYSQL
    // Nuestro gestor tiene el usuario de root
    private static String User = "root";
    // Variable que almacena la contraseña del usuario de MYSQL
    private static String Password = "123456789";
    /*
    Variable que almacena la URL de conexion a la base de datos 
    jdbd:mysql:// indica que se usara MYSQL
    localhost: Indica que MYSQL esta en la misma computadora
    3306 es el puerto por defecto de MYSQL
    ejemplo1 es el nombre de la base de datos 
    */
    private static String Url = "jdbc:mysql://localhost:3306/ejemplo1";
    
    public Connection getConnection(){
        // Se declara una variable llamada conx de tipo Connection
        // Se inicia con null porque todavia no existe una conexion
        Connection conx = null;
        
        //bloque try 
        // Aqui me coloca el codigo que puede generar un error
        try {
            /*
            Driver Manager intenta establecer la conexion con MYSQL
            // Se envia tres datos:
            Url: direccion de la base de datos 
            User: usuario de MYSQL
            Password: contraseña configurada con Worbech
            */
            conx = (Connection)DriverManager.getConnection(Url, User, Password);
            // Si la conexion fue exitos
            System.out.println("Conexion establecida");
            // bloque catch 
            // Se ejecuta si ocurre un error al intentar conectar MYSQL
        }catch (SQLException e){
             // Muestra un mensaje indicando que hubo error en la conexion.
            System.out.println("Error en la conexion");
        }
        return conx;
    }
}
