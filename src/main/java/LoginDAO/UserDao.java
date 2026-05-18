/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LoginDAO;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDao {

    private Connection getConnection() throws SQLException {
        // Ajusta las credenciales de tu base de datos
        String url = "jdbc:mysql://localhost:3306/bd_uno?useSSL=false&serverTimezone=UTC";
        String user = "root";      // tu usuario de MySQL
        String password = "";      // tu contraseña
        return DriverManager.getConnection(url, user, password);
    }

    public User findOrCreate(String email, String name, String googleId) {
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(
                 "INSERT INTO usuarios_oauth (email, name, google_id) VALUES (?, ?, ?) " +
                 "ON DUPLICATE KEY UPDATE name = VALUES(name), google_id = VALUES(google_id)")) {
            ps.setString(1, email);
            ps.setString(2, name);
            ps.setString(3, googleId);
            ps.executeUpdate();
            return getUserByEmail(email);  // ahora el método existe
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    // Método auxiliar para recuperar un usuario por email
    public User getUserByEmail(String email) {
        String sql = "SELECT id, email, name, google_id, created_at FROM usuarios_oauth WHERE email = ?";
        try (Connection con = getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setEmail(rs.getString("email"));
                user.setName(rs.getString("name"));
                user.setGoogleId(rs.getString("google_id"));
                user.setCreatedAt(rs.getString("created_at"));
                return user;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}