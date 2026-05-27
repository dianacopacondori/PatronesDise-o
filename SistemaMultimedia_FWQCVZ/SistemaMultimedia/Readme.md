Sistema Multimedia

##Patrones Implementados

### Facade
Clase:
- `AudioFacade.java`

Función:
Simplifica el uso del sistema multimedia para el cliente.

Ejemplo:
```java
audio.reproducirCancion("musica.mp3");
```

### Adapter
Clases:
- `AudioAdapter.java`
- `MediaPlayer.java`
- `Mp3Player.java`

Función:
Permite adaptar `Mp3Player` a la interfaz `MediaPlayer`.

Ejemplo:
```java
mp3Player.playMp3(file);
```

## Principios SOLID

### SRP
Cada clase tiene una única responsabilidad.

### OCP
El sistema permite agregar nuevos formatos como WAV o FLAC.

### DIP
`AudioFacade` depende de la interfaz `MediaPlayer`.

```java
private final MediaPlayer mp3Adapter;
```
