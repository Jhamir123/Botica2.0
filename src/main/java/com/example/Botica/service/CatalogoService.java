package com.example.Botica.service;

import com.example.Botica.domain.Producto;
import com.example.Botica.repository.ProductoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CatalogoService {
  private final ProductoRepository repo;

  public CatalogoService(ProductoRepository repo) {
    this.repo = repo;
  }

  /** Usado por /productos.xlsx (export Excel) */
  public List<Producto> listarProductos() {
    return repo.findAll(Sort.by(Sort.Direction.ASC, "nombre"));
  }

  public List<Producto> promociones() {
    return repo.findByPromoActivaTrueOrderByNombreAsc();
  }

  public List<Producto> catalogo(String categoria, BigDecimal min, BigDecimal max) {
    String cat = (categoria == null || categoria.isBlank()) ? "" : categoria;
    var minV = (min == null) ? BigDecimal.ZERO : min;
    var maxV = (max == null) ? new BigDecimal("9999") : max;
    return repo.findByCategoriaIgnoreCaseContainingAndPrecioBetweenOrderByNombreAsc(cat, minV, maxV);
  }

  public List<Producto> buscar(String q) {
    return repo.findByNombreIgnoreCaseContainingOrderByNombreAsc(q == null ? "" : q);
  }
}
