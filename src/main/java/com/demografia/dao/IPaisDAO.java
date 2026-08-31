package com.demografia.dao;

import java.util.List;
import com.demografia.model.Pais;

public interface IPaisDAO {

    List<Pais> listar();

    Pais buscar(int id);

    boolean agregar(Pais p);

    boolean editar(Pais p);

    boolean eliminar(int id);

}
