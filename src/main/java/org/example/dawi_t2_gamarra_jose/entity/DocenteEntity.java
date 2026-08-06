package org.example.dawi_t2_gamarra_jose.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@Builder
@Entity
@Table(name = "docente")
@NoArgsConstructor
@AllArgsConstructor

public class DocenteEntity {
    @Id
    private Long id;
    private String nombres;
    private String apellidos;
    private String correo;
    private String telefono;
    private String especialidad;
    private LocalDate fechaIngreso;
}
