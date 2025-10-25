package com.example.Botica.repository;

import com.example.Botica.domain.Producto;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

  // Promociones activas
  List<Producto> findByPromoActivaTrueOrderByNombreAsc();

  // Filtrado por categoría y rango de precios
  List<Producto> findByCategoriaIgnoreCaseContainingAndPrecioBetweenOrderByNombreAsc(
      String categoria, BigDecimal min, BigDecimal max);

  // Búsqueda por nombre
  List<Producto> findByNombreIgnoreCaseContainingOrderByNombreAsc(String q);

  // Para listar con orden (usado en listarProductos)
  @Override
  List<Producto> findAll(Sort sort);
}
