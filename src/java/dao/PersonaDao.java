
package dao;

import config.Conexion;
import modelo.PersonaModelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PersonaDao {
    public List<PersonaModelo> listar() {
        List<PersonaModelo> lista = new ArrayList<>();
        String sql = "SELECT documento, nombre FROM persona";

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                PersonaModelo p = new PersonaModelo();
                p.setDocumento(rs.getString("documento"));
                p.setNombre(rs.getString("nombre"));
                lista.add(p);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lista;
    }

    public boolean guardar(PersonaModelo persona) {
        String sql = "INSERT INTO persona (documento, nombre) VALUES (?, ?)";

        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, persona.getDocumento());
            ps.setString(2, persona.getNombre());
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
