package com.hazerta.data03.modelo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "alumno")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Alumnos {

    @Id
    private Long idAlumno;
    @Column(length = 60, nullable = false)
    private String  nombre;
    private String  direccion;

}
