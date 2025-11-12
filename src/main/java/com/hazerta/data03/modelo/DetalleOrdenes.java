package com.hazerta.data03.modelo;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "detalle_ordenes")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class DetalleOrdenes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idSerie;
    private int idProducto;
    @Column(length = 50, nullable = false)
    private double precio;
    private int cantidad;
    @ManyToOne
    @JoinColumn(name = "id_orden", nullable = false, foreignKey = @ForeignKey(name = "FK_detalle_ordenes_ordenes"), referencedColumnName = "idOrden")
    private Ordenes ordenes;

}
