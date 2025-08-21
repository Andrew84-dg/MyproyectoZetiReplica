package com.zeti.modelo;

import com.zeti.conexion.ConexionBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EstudianteDAO {
    public static boolean guardarEstudiante(Estudiante estudiante) {
        String sql = "INSERT INTO estudiantes (apellido1, apellido2, nombre1, nombre2, fecha_nacimiento, tipo_documento, numero_documento, "
                   + "pais_expedicion, dpto_expedicion, municipio_expedicion, nacionalidad, dpto_nacimiento, municipio_nacimiento, "
                   + "direccion, dpto_residencia, municipio_residencia, barrio, estrato, correo, celular, fijo, genero, tipo_sangre, "
                   + "acudiente_nombre, acudiente_parentesco, acudiente_fecha_nacimiento, acudiente_tipo_doc, acudiente_direccion, "
                   + "acudiente_correo, acudiente_celular, acudiente_fijo, "
                   + "ref1_nombre, ref1_parentesco, ref1_telefono, "
                   + "ref2_nombre, ref2_parentesco, ref2_telefono, "
                   + "ref3_nombre, ref3_parentesco, ref3_telefono, eps) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            // Setear todos los parámetros
            stmt.setString(1, estudiante.getApellido1());
            stmt.setString(2, estudiante.getApellido2());
            stmt.setString(3, estudiante.getNombre1());
            stmt.setString(4, estudiante.getNombre2());
            stmt.setString(5, estudiante.getFechaNacimiento());
            stmt.setString(6, estudiante.getTipoDocumento());
            stmt.setString(7, estudiante.getNumeroDocumento());
            stmt.setString(8, estudiante.getPaisExpedicion());
            stmt.setString(9, estudiante.getDptoExpedicion());
            stmt.setString(10, estudiante.getMunicipioExpedicion());
            stmt.setString(11, estudiante.getNacionalidad());
            stmt.setString(12, estudiante.getDptoNacimiento());
            stmt.setString(13, estudiante.getMunicipioNacimiento());
            stmt.setString(14, estudiante.getDireccion());
            stmt.setString(15, estudiante.getDptoResidencia());
            stmt.setString(16, estudiante.getMunicipioResidencia());
            stmt.setString(17, estudiante.getBarrio());
            stmt.setString(18, estudiante.getEstrato());
            stmt.setString(19, estudiante.getCorreo());
            stmt.setString(20, estudiante.getCelular());
            stmt.setString(21, estudiante.getFijo());
            stmt.setString(22, estudiante.getGenero());
            stmt.setString(23, estudiante.getTipoSangre());
            stmt.setString(24, estudiante.getAcudienteNombre());
            stmt.setString(25, estudiante.getAcudienteParentesco());
            stmt.setString(26, estudiante.getAcudienteFechaNacimiento());
            stmt.setString(27, estudiante.getAcudienteTipoDoc());
            stmt.setString(28, estudiante.getAcudienteDireccion());
            stmt.setString(29, estudiante.getAcudienteCorreo());
            stmt.setString(30, estudiante.getAcudienteCelular());
            stmt.setString(31, estudiante.getAcudienteFijo());
            stmt.setString(32, estudiante.getRef1Nombre());
            stmt.setString(33, estudiante.getRef1Parentesco());
            stmt.setString(34, estudiante.getRef1Telefono());
            stmt.setString(35, estudiante.getRef2Nombre());
            stmt.setString(36, estudiante.getRef2Parentesco());
            stmt.setString(37, estudiante.getRef2Telefono());
            stmt.setString(38, estudiante.getRef3Nombre());
            stmt.setString(39, estudiante.getRef3Parentesco());
            stmt.setString(40, estudiante.getRef3Telefono());
            stmt.setString(41, estudiante.getEps());

            stmt.executeUpdate();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean actualizarEstudiante(Estudiante estudiante) {
        String sql = "UPDATE estudiantes SET "
                   + "apellido1=?, apellido2=?, nombre1=?, nombre2=?, fecha_nacimiento=?, tipo_documento=?, "
                   + "pais_expedicion=?, dpto_expedicion=?, municipio_expedicion=?, nacionalidad=?, dpto_nacimiento=?, municipio_nacimiento=?, "
                   + "direccion=?, dpto_residencia=?, municipio_residencia=?, barrio=?, estrato=?, correo=?, celular=?, fijo=?, genero=?, tipo_sangre=?, "
                   + "acudiente_nombre=?, acudiente_parentesco=?, acudiente_fecha_nacimiento=?, acudiente_tipo_doc=?, acudiente_direccion=?, "
                   + "acudiente_correo=?, acudiente_celular=?, acudiente_fijo=?, "
                   + "ref1_nombre=?, ref1_parentesco=?, ref1_telefono=?, "
                   + "ref2_nombre=?, ref2_parentesco=?, ref2_telefono=?, "
                   + "ref3_nombre=?, ref3_parentesco=?, ref3_telefono=?, eps=? "
                   + "WHERE numero_documento=?";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            // Setear todos los parámetros en el mismo orden que en la consulta SQL
            int paramIndex = 1;
            stmt.setString(paramIndex++, estudiante.getApellido1());
            stmt.setString(paramIndex++, estudiante.getApellido2());
            stmt.setString(paramIndex++, estudiante.getNombre1());
            stmt.setString(paramIndex++, estudiante.getNombre2());
            stmt.setString(paramIndex++, estudiante.getFechaNacimiento());
            stmt.setString(paramIndex++, estudiante.getTipoDocumento());
            
            stmt.setString(paramIndex++, estudiante.getPaisExpedicion());
            stmt.setString(paramIndex++, estudiante.getDptoExpedicion());
            stmt.setString(paramIndex++, estudiante.getMunicipioExpedicion());
            stmt.setString(paramIndex++, estudiante.getNacionalidad());
            stmt.setString(paramIndex++, estudiante.getDptoNacimiento());
            stmt.setString(paramIndex++, estudiante.getMunicipioNacimiento());
            
            stmt.setString(paramIndex++, estudiante.getDireccion());
            stmt.setString(paramIndex++, estudiante.getDptoResidencia());
            stmt.setString(paramIndex++, estudiante.getMunicipioResidencia());
            stmt.setString(paramIndex++, estudiante.getBarrio());
            stmt.setString(paramIndex++, estudiante.getEstrato());
            stmt.setString(paramIndex++, estudiante.getCorreo());
            stmt.setString(paramIndex++, estudiante.getCelular());
            stmt.setString(paramIndex++, estudiante.getFijo());
            
            stmt.setString(paramIndex++, estudiante.getGenero());
            stmt.setString(paramIndex++, estudiante.getTipoSangre());
            
            stmt.setString(paramIndex++, estudiante.getAcudienteNombre());
            stmt.setString(paramIndex++, estudiante.getAcudienteParentesco());
            stmt.setString(paramIndex++, estudiante.getAcudienteFechaNacimiento());
            stmt.setString(paramIndex++, estudiante.getAcudienteTipoDoc());
            stmt.setString(paramIndex++, estudiante.getAcudienteDireccion());
            stmt.setString(paramIndex++, estudiante.getAcudienteCorreo());
            stmt.setString(paramIndex++, estudiante.getAcudienteCelular());
            stmt.setString(paramIndex++, estudiante.getAcudienteFijo());
            
            stmt.setString(paramIndex++, estudiante.getRef1Nombre());
            stmt.setString(paramIndex++, estudiante.getRef1Parentesco());
            stmt.setString(paramIndex++, estudiante.getRef1Telefono());
            
            stmt.setString(paramIndex++, estudiante.getRef2Nombre());
            stmt.setString(paramIndex++, estudiante.getRef2Parentesco());
            stmt.setString(paramIndex++, estudiante.getRef2Telefono());
            
            stmt.setString(paramIndex++, estudiante.getRef3Nombre());
            stmt.setString(paramIndex++, estudiante.getRef3Parentesco());
            stmt.setString(paramIndex++, estudiante.getRef3Telefono());
            
            stmt.setString(paramIndex++, estudiante.getEps());
            
            // WHERE clause - último parámetro
            stmt.setString(paramIndex, estudiante.getNumeroDocumento());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    public static List<Estudiante> obtenerTodos() {
        List<Estudiante> lista = new ArrayList<>();
        try (Connection conn = ConexionBD.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM estudiantes")) {

            while (rs.next()) {
                lista.add(mapearEstudiante(rs));
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lista;
    }

    public static Estudiante obtenerPorDocumento(String numeroDocumento) throws SQLException {
        String sql = "SELECT * FROM estudiantes WHERE numero_documento = ?";
        
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, numeroDocumento);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return mapearEstudiante(rs);
            }
        }
        return null;
    }

    private static Estudiante mapearEstudiante(ResultSet rs) throws SQLException {
        Estudiante est = new Estudiante();
        est.setApellido1(rs.getString("apellido1"));
        est.setApellido2(rs.getString("apellido2"));
        est.setNombre1(rs.getString("nombre1"));
        est.setNombre2(rs.getString("nombre2"));
        est.setFechaNacimiento(rs.getString("fecha_nacimiento"));
        est.setTipoDocumento(rs.getString("tipo_documento"));
        est.setNumeroDocumento(rs.getString("numero_documento"));
        est.setPaisExpedicion(rs.getString("pais_expedicion"));
        est.setDptoExpedicion(rs.getString("dpto_expedicion"));
        est.setMunicipioExpedicion(rs.getString("municipio_expedicion"));
        est.setNacionalidad(rs.getString("nacionalidad"));
        est.setDptoNacimiento(rs.getString("dpto_nacimiento"));
        est.setMunicipioNacimiento(rs.getString("municipio_nacimiento"));
        est.setDireccion(rs.getString("direccion"));
        est.setDptoResidencia(rs.getString("dpto_residencia"));
        est.setMunicipioResidencia(rs.getString("municipio_residencia"));
        est.setBarrio(rs.getString("barrio"));
        est.setEstrato(rs.getString("estrato"));
        est.setCorreo(rs.getString("correo"));
        est.setCelular(rs.getString("celular"));
        est.setFijo(rs.getString("fijo"));
        est.setGenero(rs.getString("genero"));
        est.setTipoSangre(rs.getString("tipo_sangre"));
        est.setAcudienteNombre(rs.getString("acudiente_nombre"));
        est.setAcudienteParentesco(rs.getString("acudiente_parentesco"));
        est.setAcudienteFechaNacimiento(rs.getString("acudiente_fecha_nacimiento"));
        est.setAcudienteTipoDoc(rs.getString("acudiente_tipo_doc"));
        est.setAcudienteDireccion(rs.getString("acudiente_direccion"));
        est.setAcudienteCorreo(rs.getString("acudiente_correo"));
        est.setAcudienteCelular(rs.getString("acudiente_celular"));
        est.setAcudienteFijo(rs.getString("acudiente_fijo"));
        est.setRef1Nombre(rs.getString("ref1_nombre"));
        est.setRef1Parentesco(rs.getString("ref1_parentesco"));
        est.setRef1Telefono(rs.getString("ref1_telefono"));
        est.setRef2Nombre(rs.getString("ref2_nombre"));
        est.setRef2Parentesco(rs.getString("ref2_parentesco"));
        est.setRef2Telefono(rs.getString("ref2_telefono"));
        est.setRef3Nombre(rs.getString("ref3_nombre"));
        est.setRef3Parentesco(rs.getString("ref3_parentesco"));
        est.setRef3Telefono(rs.getString("ref3_telefono"));
        est.setEps(rs.getString("eps"));
        
        return est;
    }

    public static boolean existeEstudiante(String numeroDocumento) {
        String sql = "SELECT COUNT(*) FROM estudiantes WHERE numero_documento = ?";
        
        try (Connection conn = ConexionBD.conectar();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, numeroDocumento);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
