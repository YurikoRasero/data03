package com.hazerta.data03.modelo;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "orden")
@AllArgsConstructor
@NoArgsConstructor
@Data

public class Ordenes {
    @Id
    private int idOrden;
    @Column(length = 60, nullable = false)
    private LocalDate fechaEntrega;
    @Column(length = 100, nullable = false)
    private String direccionEntrega;

}


