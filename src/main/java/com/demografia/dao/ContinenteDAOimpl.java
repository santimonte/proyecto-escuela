package com.demografia.dao;

import com.demografia.config.Conexion;
import com.demografia.model.Continente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ContinenteDAOimpl implements IContinenteDAO {

    Connection con;

    @Override
    public List<Continente> listar() {

        List<Continente> lista = new ArrayList<>();

        String sql = "SELECT * FROM continentes";

        try {

            con = Conexion.getConnection();

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                lista.add(new Continente(
                        rs.getInt("id"),
                        rs.getString("nombre")));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    @Override
    public Continente buscar(int id) {

        String sql = "SELECT * FROM continentes WHERE id=?";

        try {

            con = Conexion.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new Continente(
                        rs.getInt("id"),
                        rs.getString("nombre"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public boolean agregar(Continente c) {

        String sql = "INSERT INTO continentes(nombre) VALUES(?)";

        try {

            con = Conexion.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, c.getNombre());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean editar(Continente c) {

        String sql = "UPDATE continentes SET nombre=? WHERE id=?";

        try {

            con = Conexion.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, c.getNombre());
            ps.setInt(2, c.getId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {

        String sql = "DELETE FROM continentes WHERE id=?";

        try {

            con = Conexion.getConnection();

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}