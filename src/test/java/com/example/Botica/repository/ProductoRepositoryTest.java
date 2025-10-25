package com.example.Botica.repository;

import com.example.Botica.domain.Producto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class ProductoRepositoryTest {

  @Autowired
  ProductoRepository repo;

  @Test
  void guarda_y_busca_producto() {
    // Tu entidad Producto NO tiene 'stock', así que no lo seteamos
    Producto p = Producto.builder()
        .nombre("Aspirina")
        .precio(new BigDecimal("2.50"))
        .build();

    Producto saved = repo.save(p);

    assertThat(saved.getId()).isNotNull();
    assertThat(repo.findById(saved.getId())).isPresent();
  }
}
