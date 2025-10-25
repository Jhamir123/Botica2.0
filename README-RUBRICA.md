# Mejora para cumplir rúbrica (20/20)

Este documento lista cambios aplicados y cómo evidenciarlos.

## Diseño de la solución (3 pts)
- MVC: capas controller/service/repository/domain ya presentes.
- DAO: Repositorios Spring Data.
- SOLID: `CheckoutUseCase` (interfaz) implementada por `CheckoutService`.
- Seguridad: Headers fortalecidos (CSP, HSTS, XSS) en `SecurityConfig`.

## TDD (Pruebas)
- `CheckoutServiceTest` (unit test de totales/comprobante).
- `ProductoRepositoryTest` (@DataJpaTest con H2).

## Librerías Java (2 pts)
- Guava, Apache Commons Lang, Commons IO, Apache POI (exportación Excel).
- Logback configurado (`logback-spring.xml`).

## UI/UX
- Botón “Exportar Excel” en `catalogo.html`.

## Cómo ejecutar pruebas
```bash
./mvnw -q -Dtest=*Test test
```

## Evidencias para GitHub
- Commits con estos archivos nuevos y cambios en `pom.xml`.
