package com.hazerta.data03.modelo;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "curso")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Cursos {

    @Id
    private int idCurso;
    @Column(length = 60, nullable = false)
    private String nombre;
    @Column(length = 20, nullable = false)
    private int creditos;
    @ManyToMany
    @JoinTable(
            name = "cursos_alumnos",
            joinColumns = @JoinColumn(name = "id_curso", foreignKey = @ForeignKey(name = "FK_cursos_alumnos_cursos"), referencedColumnName = "idCurso"),
            inverseJoinColumns = @JoinColumn(name = "id_alumno", foreignKey = @ForeignKey (name = "FK_cursos_alumnos_alumnos"), referencedColumnName = "idAlumno")
    )
    private List<Alumnos> alumnosList;

}
