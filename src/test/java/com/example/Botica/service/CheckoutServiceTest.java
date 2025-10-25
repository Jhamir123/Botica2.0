package com.example.Botica.service;

import com.example.Botica.cart.CarritoItem;
import com.example.Botica.domain.MetodoPago;
import com.example.Botica.domain.Producto;
import com.example.Botica.domain.Venta;
import com.example.Botica.repository.VentaRepository;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

class CheckoutServiceTest {

  @Test
  void calculaTotales_y_comprobante() {
    // Mock del repositorio para evitar NPE en save()
    VentaRepository repo = mock(VentaRepository.class);
    when(repo.existsByNumeroBoleta(anyString())).thenReturn(false);
    // retorna la misma venta que llega a save()
    when(repo.save(any(Venta.class))).thenAnswer(inv -> inv.getArgument(0));

    CheckoutService svc = new CheckoutService(repo);

    // Tu entidad Producto NO tiene stock, así que no uses .stock(...)
    Producto p1 = Producto.builder()
        .id(1L)
        .nombre("Paracetamol")
        .precio(new BigDecimal("3.50"))
        .build();

    Producto p2 = Producto.builder()
        .id(2L)
        .nombre("Ibuprofeno")
        .precio(new BigDecimal("4.00"))
        .build();

    List<CarritoItem> items = List.of(
        new CarritoItem(p1, 2),
        new CarritoItem(p2, 1)
    );

    var venta = svc.generarVenta(items, MetodoPago.EFECTIVO);

    // En tu entidad se llama numeroBoleta
    assertNotNull(venta.getNumeroBoleta(), "Debe generar número de boleta");

    // 2*3.50 + 1*4.00 = 11.00
    assertEquals(new BigDecimal("11.00"), venta.getTotal());

    assertEquals(2, venta.getDetalles().size());
  }
}
