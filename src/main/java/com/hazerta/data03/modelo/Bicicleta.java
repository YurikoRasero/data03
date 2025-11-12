package com.hazerta.data03.modelo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "bicicleta")
@AllArgsConstructor
@NoArgsConstructor
@Data

public class Bicicleta {
    @Id
    private String numSerie;
    @Column(length = 60, nullable = false)
    private String  marca;
    private double precio;


}
