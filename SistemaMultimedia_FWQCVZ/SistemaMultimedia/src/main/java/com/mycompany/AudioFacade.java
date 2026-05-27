/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemamultimedia;

// Facade: interfaz simplificada para el cliente final
public class AudioFacade {
    
    //adapters para cada formato soportado
    private final MediaPlayer mp3Adapter;
    private final MediaPlayer wavAdapter; // Podría existir en el futuro
    private final MediaPlayer flacAdapter; // Podría existir en el futuro
    
    //Constructor inicializa los adapters necesarios
    public AudioFacade() {
        this.mp3Adapter = new AudioAdapter(); // Adapter para MP3
        this.wavAdapter = null; // Placeholder para futuros formatos
        this.flacAdapter = null;
    }
    
    //Método simplificado para el cliente (nombre en español, más intuitivo)
    public void reproducirCancion(String archivo) {
        System.out.println("Iniciando reproducción...");
        
        try {
            //Lógica de enrutamiento según extensión
            if (archivo.toLowerCase().endsWith(".mp3")) {
                mp3Adapter.play(archivo);
            } else if (archivo.toLowerCase().endsWith(".wav")) {
                if (wavAdapter != null) {
                    wavAdapter.play(archivo);
                } else {
                    System.out.println("Formato WAV no soportado aún");
                }
            } else if (archivo.toLowerCase().endsWith(".flac")) {
                if (flacAdapter != null) {
                    flacAdapter.play(archivo);
                } else {
                    System.out.println("Formato FLAC no soportado aún");
                }
            } else {
                System.out.println("Formato no reconocido: " + archivo);
            }
            
            System.out.println("Reproducción finalizada\n");
            
        } catch (Exception e) {
            System.out.println("Error al reproducir: " + e.getMessage());
        }
    }
    
    //Otros métodos de alto nivel que podría ofrecer el Facade
    public void pausar() {
        System.out.println("Reproducción pausada");
        // Lógica delegada a los adapters/subsistemas
    }
    
    public void detener() {
        System.out.println("Reproducción detenida");
    }
    
    public void listarFormatosSoportados() {
        System.out.println("Formatos: MP3" + 
            (wavAdapter != null ? ", WAV" : "") + 
            (flacAdapter != null ? ", FLAC" : ""));
    }
}

