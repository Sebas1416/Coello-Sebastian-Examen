package com.foodexpress.foodexpress_api.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Repartidor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String telefono;

    @OneToMany(mappedBy = "repartidor", cascade = CascadeType.ALL)
    private List<Pedido> pedidos;
}