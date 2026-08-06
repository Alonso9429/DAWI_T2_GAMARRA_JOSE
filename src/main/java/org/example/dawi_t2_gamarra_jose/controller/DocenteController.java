package org.example.dawi_t2_gamarra_jose.controller;

import org.example.dawi_t2_gamarra_jose.model.Docente;
import org.example.dawi_t2_gamarra_jose.service.IDocenteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/docente")
@RequiredArgsConstructor

public class DocenteController {
    private final IDocenteService iDocenteService;

    @PostMapping()
    public ResponseEntity<Docente> crear(@RequestBody @Valid Docente docente) {
        return ResponseEntity.ok(iDocenteService.crear(docente));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Docente> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(iDocenteService.obtener(id));
    }

    @GetMapping("/lista")
    public ResponseEntity<List<Docente>> lista(){
        return ResponseEntity.ok(iDocenteService.obtenerTodos());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Docente> eliminar(@PathVariable Long id){
        return ResponseEntity.ok(iDocenteService.eliminar(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Docente> actualizar(@PathVariable Long id, @RequestBody @Valid Docente docente) {
        docente.setId(id);
        return ResponseEntity.ok(iDocenteService.actualizar(docente));
    }



}
