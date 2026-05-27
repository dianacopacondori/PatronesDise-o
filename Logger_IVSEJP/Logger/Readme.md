# Sistema Logger

## Patrones Implementados

### Singleton
Clase:
- `Logger.java`

Función:
Garantiza que exista una única instancia del logger en todo el sistema.

Ejemplo:
```java
Logger l1 = Logger.getInstance();
Logger l2 = Logger.getInstance();
```

---

## Evidencia del Singleton

### Constructor privado
Evita crear objetos con `new`.

```java
private Logger() {}
```

### Instancia única estática

```java
private static Logger instance;
```

### Método global de acceso

```java
public static synchronized Logger getInstance()
```


## Verificación

El programa comprueba que ambas variables apuntan al mismo objeto:

```java
System.out.println(l1 == l2);
```


## Principios SOLID

### SRP
- `Logger` administra registros del sistema
- `Main` ejecuta pruebas

---

### OCP
Se pueden agregar nuevos métodos de logging sin modificar el uso del sistema.

---

### DIP
El acceso al logger se realiza mediante el método estático `getInstance()` en lugar de crear objetos directamente.
