package com.demografia.dao;

import com.demografia.config.Conexion;
import com.demografia.model.Pais;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PaisDAOImpl implements IPaisDAO {

    Connection con;

    @Override
    public List<Pais> listar() {

        List<Pais> lista = new ArrayList<>();

        String sql = "SELECT * FROM paises";

        try {

            con = Conexion.getConnection();

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                Pais p = new Pais();

                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setPoblacion(rs.getLong("poblacion"));
                p.setContinente_id(rs.getInt("continente_id"));

                lista.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    @Override
    public Pais buscar(int id) {

        String sql = "SELECT * FROM paises WHERE id=?";

        try {

            con = Conexion.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Pais p = new Pais();

                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setPoblacion(rs.getLong("poblacion"));
                p.setContinente_id(rs.getInt("continente_id"));

                return p;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public boolean agregar(Pais p) {

        String sql = "INSERT INTO paises(nombre,poblacion,continente_id) VALUES(?,?,?)";

        try {

            con = Conexion.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getNombre());
            ps.setLong(2, p.getPoblacion());
            ps.setInt(3, p.getContinente_id());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean editar(Pais p) {

        String sql = "UPDATE paises SET nombre=?, poblacion=?, continente_id=? WHERE id=?";

        try {

            con = Conexion.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, p.getNombre());
            ps.setLong(2, p.getPoblacion());
            ps.setInt(3, p.getContinente_id());
            ps.setInt(4, p.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public boolean eliminar(int id) {

        String sql = "DELETE FROM paises WHERE id=?";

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