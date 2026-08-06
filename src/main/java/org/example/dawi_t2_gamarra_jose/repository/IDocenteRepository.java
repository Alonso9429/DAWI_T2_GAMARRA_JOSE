package org.example.dawi_t2_gamarra_jose.repository;


import org.example.dawi_t2_gamarra_jose.entity.DocenteEntity;
import org.example.dawi_t2_gamarra_jose.model.Docente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IDocenteRepository extends JpaRepository<DocenteEntity, Long> {
}
