/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author guildoss
 */
public class Conec {
 
    public static Connection conex() 
    throws ClassNotFoundException,SQLException{
    String claseDrive = "com.mysql.cj.jdbc.Driver";  // Driver moderno
    //String claseDrive="org.gjt.mm.mysql.Driver";// Driver antiguo
    String urlJDBC="jdbc:mysql://localhost:3306/bd_uno";
    //String urlJDBC="jdbc:mysql://localhost:3306/bd_uno?zeroDateTimeBehavior=CONVERT_TO_NULL [root on Default schema]";
    String usu="root";
    String pas="";
    Connection cn=null;
    //selecion del driver
    Class.forName(claseDrive);
    //conectar
    cn=DriverManager.getConnection(urlJDBC, usu, pas);
    

  
return cn; 
}  
    
    
    
}
