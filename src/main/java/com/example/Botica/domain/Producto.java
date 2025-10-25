// src/main/java/com/example/Botica/domain/Producto.java
package com.example.Botica.domain;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name="producto")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Producto {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String nombre;
  private String categoria;
  private String descripcion;
  private String imagenUrl;

  private BigDecimal precio;
  private BigDecimal precioRegular;

  private boolean promoActiva;
  private boolean destacado;

  @Builder.Default
  private Integer stock = 0;
  
  public boolean isDestacado() { return destacado; } // por si Lombok/generics
}
