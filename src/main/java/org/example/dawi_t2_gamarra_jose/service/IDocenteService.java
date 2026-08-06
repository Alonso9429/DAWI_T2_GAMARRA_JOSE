package org.example.dawi_t2_gamarra_jose.service;

import org.example.dawi_t2_gamarra_jose.model.Docente;

import java.util.List;

public interface IDocenteService {
    Docente crear(Docente docente);
    Docente obtener(Long id);
    List<Docente> obtenerTodos();
    Docente eliminar(Long id);
    Docente actualizar(Docente docente);
}
