package com.zeti.controlador;

import com.zeti.modelo.Usuario;
import java.sql.*;

public class UsuarioDAO {

    public static Usuario verificarLogin(String user, String pass) {
        Connection conn = Conexion.getConnection();
        try {
            String sql = "SELECT * FROM usuarios WHERE usuario = ? AND contraseña = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, user);
            stmt.setString(2, pass);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Usuario(
                    rs.getString("nombre"),
                    rs.getString("usuario"),
                    rs.getString("contraseña"),
                    rs.getString("rol")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error login: " + e.getMessage());
        }

        return null;
    }
}
