package com.uts.duts.dao;

import com.uts.duts.modelo.Evento;
import java.util.List;

public interface IEventoDAO {
    boolean crear(Evento e) throws Exception;
    Evento buscarPorId(int id) throws Exception;
    List<Evento> listar(String busqueda, boolean soloConDuts) throws Exception;
    boolean actualizar(Evento e) throws Exception;
    boolean eliminar(int id) throws Exception;
}
