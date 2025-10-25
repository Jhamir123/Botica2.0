// src/main/java/com/example/Botica/service/CheckoutService.java
package com.example.Botica.service;

import com.example.Botica.cart.CarritoItem;
import com.example.Botica.domain.MetodoPago;
import com.example.Botica.domain.Venta;
import com.example.Botica.domain.VentaDetalle;
import com.example.Botica.repository.VentaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class CheckoutService implements CheckoutUseCase {

  private final VentaRepository ventaRepo;

  @Override
  public Venta generarVenta(List<CarritoItem> items, MetodoPago metodo) {
    return confirmarCompra(metodo, items, null);
  }

  public Venta confirmarCompra(MetodoPago metodo, List<CarritoItem> carrito, String emailCliente) {
    if (carrito == null || carrito.isEmpty()) {
      throw new IllegalArgumentException("El carrito está vacío.");
    }

    // subtotal = sum(precio * cantidad)
    BigDecimal subtotal = carrito.stream()
        .map(i -> i.getProducto().getPrecio().multiply(BigDecimal.valueOf(i.getCantidad())))
        .reduce(BigDecimal.ZERO, BigDecimal::add)
        .setScale(2, RoundingMode.HALF_UP);

    BigDecimal igv = subtotal.multiply(new BigDecimal("0.18")).setScale(2, RoundingMode.HALF_UP);
    BigDecimal total = subtotal.add(igv).setScale(2, RoundingMode.HALF_UP);

    // Construimos la venta con los nombres EXACTOS de tu entidad (metodo, emailCliente)
    Venta venta = Venta.builder()
        .numeroBoleta(generarNumeroBoleta())
        .fecha(LocalDateTime.now())
        .metodo(metodo)
        .emailCliente(emailCliente)
        .subtotal(subtotal)
        .igv(igv)
        .total(total)
        .build();

    // Agregamos los detalles
    carrito.forEach(item -> {
      BigDecimal sub = item.getProducto().getPrecio()
          .multiply(BigDecimal.valueOf(item.getCantidad()))
          .setScale(2, RoundingMode.HALF_UP);

      VentaDetalle detalle = VentaDetalle.builder()
          .venta(venta)
          .producto(item.getProducto())
          .cantidad(item.getCantidad())
          .precioUnitario(item.getProducto().getPrecio())
          .subtotal(sub)
          .build();

      venta.addDetalle(detalle);
    });

    // Gracias al cascade = ALL en Venta.detalles, se persisten también los detalles
    return ventaRepo.save(venta);
  }

  private String generarNumeroBoleta() {
    String base = LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMddHHmm"));
    String suf = String.format("%04d", new Random().nextInt(10_000));
    String nro = "BOT" + base + "-" + suf;
    if (ventaRepo.existsByNumeroBoleta(nro)) return generarNumeroBoleta();
    return nro;
  }
}
