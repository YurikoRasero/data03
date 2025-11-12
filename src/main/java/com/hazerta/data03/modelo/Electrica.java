package com.hazerta.data03.modelo;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "electricas")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Electrica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String numSerie;
    private String tipoMotor;
    private double potencia;

    @OneToOne
    @JoinColumn(name = "numSerie",nullable = false, foreignKey = @ForeignKey(name = "FK_num_Serie"), referencedColumnName = "numSerie")
    private Bicicleta bicicleta;
}
