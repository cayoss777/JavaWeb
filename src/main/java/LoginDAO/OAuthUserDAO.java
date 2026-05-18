/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package LoginDAO;



import java.sql.*;

public class OAuthUserDAO {

    private Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/bd_uno?useSSL=false&serverTimezone=UTC";
        String user = "root";
        String password = "";
        return DriverManager.getConnection(url, user, password);
    }

    public User findOrCreate(String email, String name, String googleId, String pictureUrl) {
        try (Connection con = getConnection()) {
            // 1. Buscar por google_id
            String selectSql = "SELECT * FROM usuarios_oauth WHERE google_id = ?";
            try (PreparedStatement ps = con.prepareStatement(selectSql)) {
                ps.setString(1, googleId);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    return mapUser(rs);
                }
            }

            // 2. No existe: insertar
            String insertSql = "INSERT INTO usuarios_oauth (email, name, google_id, picture_url) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = con.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, email);
                ps.setString(2, name);
                ps.setString(3, googleId);
                ps.setString(4, pictureUrl);
                ps.executeUpdate();
                ResultSet generatedKeys = ps.getGeneratedKeys();
                if (generatedKeys.next()) {
                    return new User(generatedKeys.getInt(1), email, name, googleId, pictureUrl);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    private User mapUser(ResultSet rs) throws SQLException {
        User u = new User();
        u.setId(rs.getInt("id"));
        u.setEmail(rs.getString("email"));
        u.setName(rs.getString("name"));
        u.setGoogleId(rs.getString("google_id"));
        u.setPictureUrl(rs.getString("picture_url"));
        u.setCreatedAt(rs.getString("created_at"));
        return u;
    }
}