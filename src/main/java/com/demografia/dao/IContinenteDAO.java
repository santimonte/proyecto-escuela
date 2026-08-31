package com.demografia.dao;

import java.util.List;
import com.demografia.model.Continente;

public interface IContinenteDAO {

    List<Continente> listar();

    Continente buscar(int id);

    boolean agregar(Continente c);

    boolean editar(Continente c);

    boolean eliminar(int id);

}
