
package com.mycompany.proyectohotelero;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    // clase conexion, solo se encarga de abrir y cerrar conexion
    private Connection cn;
    public Connection conectar (){
        try{
            String url = "jdbc:sqlserver://localhost:1433;"
                + "databaseName=HotelDB;"
                + "user=hoteladmin;"
                + "password=Hotel123!;"
                + "encrypt=true;"
                + "trustServerCertificate=true;";
              
            cn = DriverManager.getConnection(url);
            System.out.println("Conexion exitosa");
            
        }catch(SQLException e){
            System.out.println("Error de conexión:");
            System.out.println(e.getMessage());
        }
        return cn;
    }
    
}
