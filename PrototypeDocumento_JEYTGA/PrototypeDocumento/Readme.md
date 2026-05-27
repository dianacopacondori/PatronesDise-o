# Sistema de Documentos

## Patrones Implementados

### Prototype
Clases:
- `ClonableDocumento.java`
- `Documento.java`

Función:
Permite crear copias de objetos existentes sin construirlos nuevamente desde cero.

Ejemplo:
```java
Documento copiaContrato1 = (Documento) original.clone();
```

El sistema clona documentos base para generar nuevas variantes rápidamente.


## Evidencia del Prototype

La clase `Documento` implementa la interfaz `ClonableDocumento`:

```java
public class Documento implements ClonableDocumento
```

Implementación del método clone:

```java
@Override
public ClonableDocumento clone() {
    return new Documento(this);
}
```

Uso de constructor de copia:

```java
private Documento(Documento otro) {
    this.titulo = otro.titulo;
    this.contenido = otro.contenido;
}
```


## Principios SOLID

### SRP
Cada clase tiene una única responsabilidad:
- `Documento` maneja datos del documento
- `PrototypeDocumento` ejecuta pruebas
- `ClonableDocumento` define el contrato de clonación

---

### OCP
El sistema permite agregar nuevos tipos de documentos clonables sin modificar el código existente.

---

### DIP
El programa depende de la abstracción `ClonableDocumento` y no directamente de implementaciones concretas.

Ejemplo:
```java
ClonableDocumento clone();
```
