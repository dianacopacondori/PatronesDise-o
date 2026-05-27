# Sistema de Figuras

## Patrones Implementados

### Decorator
Clases:
- `FiguraDecorator.java`
- `BordeRojoDecorator.java`

Función:
Permite agregar funcionalidades adicionales a las figuras sin modificar sus clases originales.

Ejemplo:
```java
Figura circuloDecorado = new BordeRojoDecorator(circulo);
```

El decorador agrega un borde rojo antes de dibujar la figura.


### Composite
Clase:
- `GrupoFiguras.java`

Función:
Permite tratar grupos de figuras y figuras individuales de la misma manera.

Ejemplo:
```java
GrupoFiguras escena = new GrupoFiguras();
escena.agregar(circuloDecorado);
escena.agregar(rectangulo);
```

El grupo puede contener múltiples objetos `Figura`.


## Principios SOLID

### SRP
Cada clase tiene una única responsabilidad:
- `Circulo` dibuja figuras
- `BordeRojoDecorator` agrega decoración
- `GrupoFiguras` administra grupos

---

### OCP
El sistema permite agregar nuevos decoradores o nuevas figuras sin modificar el código existente.

---

### DIP
Las clases trabajan usando la interfaz `Figura` y no implementaciones concretas.

Ejemplo:
```java
Figura circulo = new Circulo();
```
