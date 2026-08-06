package org.example.dawi_t2_gamarra_jose.service.implementation;

import lombok.RequiredArgsConstructor;
import org.example.dawi_t2_gamarra_jose.entity.DocenteEntity;
import org.example.dawi_t2_gamarra_jose.model.Docente;
import org.example.dawi_t2_gamarra_jose.repository.IDocenteRepository;
import org.example.dawi_t2_gamarra_jose.service.IDocenteService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Service
@RequiredArgsConstructor

public class DocenteService implements IDocenteService {
    private final IDocenteRepository iDocenteRepository;
    private final ObjectMapper objectMapper;

    @Override
    public Docente crear(Docente docente) {
        DocenteEntity docenteEntity = objectMapper.convertValue(docente, DocenteEntity.class);
        return objectMapper.convertValue(iDocenteRepository.save(docenteEntity), Docente.class);
    }

    @Override
    public Docente obtener(Long id) {
        return objectMapper.convertValue(iDocenteRepository.findById(id)
                        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Docente no encontrado")), Docente.class);
    }

    @Override
    public List<Docente> obtenerTodos() {
        return objectMapper.convertValue(iDocenteRepository.findAll(), new TypeReference<List<Docente>>() {
        });
    }

    @Override
    public Docente eliminar(Long id) {
        Docente docente = obtener(id);
        if (docente != null) {
            iDocenteRepository.deleteById(id);
        }
        return docente;
    }

    @Override
    public Docente actualizar(Docente docente) {
        if (docente.getId() == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Docente no encontrado");
        }
        obtener(docente.getId());
        return crear(docente);
    }
}
