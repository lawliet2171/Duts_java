package com.uts.duts.dao;

import com.uts.duts.modelo.Usuario;
import java.util.List;

public interface IUsuarioDAO {
    Usuario login(String correo, String password) throws Exception;
    boolean registrar(Usuario u) throws Exception;
    Usuario buscarPorId(int id) throws Exception;
    Usuario buscarPorCorreoOCodigo(String valor) throws Exception;
    boolean existeCorreoOCodigo(String correo, String codigo) throws Exception;
    boolean actualizar(Usuario u) throws Exception;
    boolean cambiarPassword(int id, String nuevaPassword) throws Exception;
    List<Object[]> ranking(int limite) throws Exception;
}
