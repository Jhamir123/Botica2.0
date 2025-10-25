// src/main/java/com/example/Botica/cart/CarritoItem.java
package com.example.Botica.cart;

import com.example.Botica.domain.Producto;
import lombok.*;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CarritoItem {
  private Producto producto;
  private int cantidad;

  public BigDecimal getImporte() {
    if (producto == null || producto.getPrecio() == null) return BigDecimal.ZERO;
    return producto.getPrecio()
        .multiply(BigDecimal.valueOf(Math.max(0, cantidad)))
        .setScale(2, RoundingMode.HALF_UP);
  }
}
