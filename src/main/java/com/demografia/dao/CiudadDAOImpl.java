package com.demografia.dao;

import com.demografia.config.Conexion;
import com.demografia.model.Ciudad;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CiudadDAOImpl implements ICiudadDAO {

    Connection con;

    @Override
    public List<Ciudad> listar() {

        List<Ciudad> lista = new ArrayList<>();

        String sql = "SELECT * FROM ciudades";

        try {

            con = Conexion.getConnection();

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                Ciudad c = new Ciudad();

                c.setId(rs.getInt("id"));
                c.setNombre(rs.getString("nombre"));
                c.setPais_id(rs.getInt("pais_id"));

                lista.add(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    @Override
    public Ciudad buscar(int id) {

        String sql = "SELECT * FROM ciudades WHERE id=?";

        try {

            con = Conexion.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Ciudad c = new Ciudad();

                c.setId(rs.getInt("id"));
                c.setNombre(rs.getString("nombre"));
                c.setPais_id(rs.getInt("pais_id"));

                return c;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public boolean agregar(Ciudad c) {

        String sql = "INSERT INTO ciudades(nombre, pais_id) VALUES(?,?)";

        try {

            con = Conexion.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, c.getNombre());
            ps.setInt(2, c.getPais_id());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean editar(Ciudad c) {

        String sql = "UPDATE ciudades SET nombre=?, pais_id=? WHERE id=?";

        try {

            con = Conexion.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, c.getNombre());
            ps.setInt(2, c.getPais_id());
            ps.setInt(3, c.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean eliminar(int id) {

        String sql = "DELETE FROM ciudades WHERE id=?";

        try {

            con = Conexion.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}