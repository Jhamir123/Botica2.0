package com.example.Botica.service;

import com.example.Botica.cart.CarritoItem;
import com.example.Botica.domain.MetodoPago;
import com.example.Botica.domain.Venta;

import java.util.List;

public interface CheckoutUseCase {
  Venta generarVenta(List<CarritoItem> items, MetodoPago metodo);
}
