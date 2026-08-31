package com.demografia.dao;

import java.util.List;
import com.demografia.model.Ciudad;

public interface ICiudadDAO {

    List<Ciudad> listar();

    Ciudad buscar(int id);

    boolean agregar(Ciudad c);

    boolean editar(Ciudad c);

    boolean eliminar(int id);

}
