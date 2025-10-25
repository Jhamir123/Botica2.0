// src/main/java/com/example/Botica/web/support/GlobalModelAttributes.java
package com.example.Botica.web.support;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class GlobalModelAttributes {

  @ModelAttribute("currentPath")
  public String currentPath(HttpServletRequest request) {
    String p = request.getRequestURI();
    return (p == null) ? "" : p;
  }

  @ModelAttribute("carritoCount")
  public int carritoCount(@org.springframework.web.bind.annotation.SessionAttribute(name="carrito", required=false)
                          java.util.List<com.example.Botica.cart.CarritoItem> carrito) {
    return (carrito == null) ? 0 : carrito.stream().mapToInt(ci -> Math.max(0, ci.getCantidad())).sum();
  }
}
