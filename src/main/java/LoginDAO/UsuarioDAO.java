/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LoginDAO;

import Conexion.Conec;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author USUARIO
 */
public class UsuarioDAO {
    
     // Método que obtiene la conexión usando TU clase Conec
    private Connection getConnection() throws ClassNotFoundException, SQLException {
        return Conec.conex();  // ← Llama a tu método estático
    }
    
    // Validar login - devuelve true si el usuario existe
    public boolean validarLogin(String username, String password) {
        String sql = "SELECT * FROM usuario WHERE nombre = ? AND password = ?";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return true; // ¡Aquí debe devolver true!
            }
            // antese return rs.next();  // true si encontró el usuario
            
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Error en validarLogin: " + e.getMessage());
            e.printStackTrace();
           // antes return false;
        }
        return false;
    }
  
}
