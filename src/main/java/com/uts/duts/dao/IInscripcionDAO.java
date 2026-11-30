package com.uts.duts.dao;

import com.uts.duts.modelo.Evento;
import com.uts.duts.modelo.Inscripcion;
import java.util.List;

public interface IInscripcionDAO {
    boolean inscribir(int usuarioId, int eventoId) throws Exception;
    boolean darDeBaja(int usuarioId, int eventoId) throws Exception;
    boolean estaInscrito(int usuarioId, int eventoId) throws Exception;
    List<Evento> eventosDeUsuario(int usuarioId) throws Exception;
    List<Integer> idsEventosDeUsuario(int usuarioId) throws Exception;
    List<Inscripcion> inscritosDeEvento(int eventoId) throws Exception;
    boolean confirmarAsistencia(int inscripcionId) throws Exception;
}
