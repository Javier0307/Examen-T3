/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import esamdo.Estudiante;
import esamdo.Membresia;
import esamdo.Grupo;
 
import java.sql.*;
import java.util.ArrayList;
 
/**
 * DAO de Estudiante - implementa CRUD real contra SQL Server.
 * Usa los Stored Procedures del script ESAMDO_BaseDatos.sql
 */
public class EstudianteDAO {
 
    // ----------------------------------------------------------------
    // CREATE
    // ----------------------------------------------------------------
    public boolean registrar(Estudiante e) {
        String sql = "{CALL sp_RegistrarEstudiante(?,?,?,?,?,?,?,?,?,?,?,?,?)}";
        try (Connection cn = ConexionBD.conectar();
             CallableStatement cs = cn.prepareCall(sql)) {
 
            cs.setString(1,  e.getDNI());
            cs.setString(2,  e.getNombre());
            cs.setString(3,  e.getApellidos());
            cs.setInt   (4,  e.getEdad());
            cs.setString(5,  e.getTelefono());
            cs.setString(6,  e.getDireccion());
            cs.setString(7,  e.getFoto() != null ? e.getFoto() : "");
            cs.setString(8,  e.getCategoria());
            cs.setString(9,  e.getEstado());
            cs.setString(10, e.getCorreo()     != null ? e.getCorreo()     : "");
            cs.setString(11, e.getContraseña() != null ? e.getContraseña() : "");
 
            if (e.getMembresia() != null)
                cs.setInt(12, e.getMembresia().getIdMembresia());
            else
                cs.setNull(12, Types.INTEGER);
 
            if (e.getGrupo() != null)
                cs.setInt(13, e.getGrupo().getIdGrupo());
            else
                cs.setNull(13, Types.INTEGER);
 
            ResultSet rs = cs.executeQuery();
            if (rs.next()) {
                e.setIdEstudiante(rs.getInt("idEstudiante"));
            }
            return true;
 
        } catch (SQLException ex) {
            System.err.println("Error registrar estudiante: " + ex.getMessage());
            return false;
        }
    }
 
    // ----------------------------------------------------------------
    // READ - listar todos
    // ----------------------------------------------------------------
    public ArrayList<Estudiante> listar() {
        ArrayList<Estudiante> lista = new ArrayList<>();
        String sql = "{CALL sp_ListarEstudiantes()}";
 
        try (Connection cn = ConexionBD.conectar();
             CallableStatement cs = cn.prepareCall(sql);
             ResultSet rs = cs.executeQuery()) {
 
            while (rs.next()) {
                Estudiante e = new Estudiante();
                e.setIdEstudiante(rs.getInt("idEstudiante"));
                e.setDNI        (rs.getString("DNI"));
                e.setNombre     (rs.getString("nombre"));
                e.setApellidos  (rs.getString("apellidos"));
                e.setEdad       (rs.getInt("edad"));
                e.setTelefono   (rs.getString("telefono"));
                e.setCategoria  (rs.getString("categoria"));
                e.setEstado     (rs.getString("estado"));
 
                // Membresia basica
                String tipoMem = rs.getString("tipoMembresia");
                if (tipoMem != null) {
                    Membresia m = new Membresia();
                    m.setTipo(tipoMem);
                    m.setEstado(rs.getString("estadoMembresia"));
                    e.setMembresia(m);
                }
 
                // Grupo basico
                String nomGrupo = rs.getString("nombreGrupo");
                if (nomGrupo != null) {
                    Grupo g = new Grupo();
                    g.setNombre(nomGrupo);
                    e.setGrupo(g);
                }
 
                lista.add(e);
            }
 
        } catch (SQLException ex) {
            System.err.println("Error listar estudiantes: " + ex.getMessage());
        }
        return lista;
    }
 
    // ----------------------------------------------------------------
    // SEARCH por DNI
    // ----------------------------------------------------------------
    public Estudiante buscarPorDNI(String dni) {
        String sql = "{CALL sp_BuscarEstudianteDNI(?)}";
 
        try (Connection cn = ConexionBD.conectar();
             CallableStatement cs = cn.prepareCall(sql)) {
 
            cs.setString(1, dni);
            ResultSet rs = cs.executeQuery();
 
            if (rs.next()) {
                Estudiante e = new Estudiante();
                e.setIdEstudiante(rs.getInt("idEstudiante"));
                e.setDNI        (rs.getString("DNI"));
                e.setNombre     (rs.getString("nombre"));
                e.setApellidos  (rs.getString("apellidos"));
                e.setEdad       (rs.getInt("edad"));
                e.setTelefono   (rs.getString("telefono"));
                e.setDireccion  (rs.getString("direccion"));
                e.setCategoria  (rs.getString("categoria"));
                e.setEstado     (rs.getString("estado"));
                return e;
            }
 
        } catch (SQLException ex) {
            System.err.println("Error buscar estudiante: " + ex.getMessage());
        }
        return null;
    }
 
    // ----------------------------------------------------------------
    // UPDATE
    // ----------------------------------------------------------------
    public boolean actualizar(Estudiante e) {
        String sql = "{CALL sp_ActualizarEstudiante(?,?,?,?,?,?,?,?,?)}";
 
        try (Connection cn = ConexionBD.conectar();
             CallableStatement cs = cn.prepareCall(sql)) {
 
            cs.setInt   (1, e.getIdEstudiante());
            cs.setString(2, e.getNombre());
            cs.setString(3, e.getApellidos());
            cs.setInt   (4, e.getEdad());
            cs.setString(5, e.getTelefono());
            cs.setString(6, e.getDireccion());
            cs.setString(7, e.getCategoria());
            cs.setString(8, e.getEstado());
 
            if (e.getGrupo() != null)
                cs.setInt(9, e.getGrupo().getIdGrupo());
            else
                cs.setNull(9, Types.INTEGER);
 
            cs.executeUpdate();
            return true;
 
        } catch (SQLException ex) {
            System.err.println("Error actualizar estudiante: " + ex.getMessage());
            return false;
        }
    }
 
    // ----------------------------------------------------------------
    // DELETE (baja logica)
    // ----------------------------------------------------------------
    public boolean eliminar(int idEstudiante) {
        String sql = "{CALL sp_EliminarEstudiante(?)}";
 
        try (Connection cn = ConexionBD.conectar();
             CallableStatement cs = cn.prepareCall(sql)) {
 
            cs.setInt(1, idEstudiante);
            cs.executeUpdate();
            return true;
 
        } catch (SQLException ex) {
            System.err.println("Error eliminar estudiante: " + ex.getMessage());
            return false;
        }
    }
}
