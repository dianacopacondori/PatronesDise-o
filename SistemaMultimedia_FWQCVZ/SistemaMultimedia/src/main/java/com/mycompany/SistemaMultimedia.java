/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistemamultimedia;

/**
 *
 * @author LAB-USR-AREQUIPA
 */
public class SistemaMultimedia {

    public static void main(String[] args) {
        
        //El cliente solo conoce el Facade: interfaz simple y clara
        AudioFacade audio = new AudioFacade();
        
        //Métodos intuitivos, sin preocuparse por adapters o formatos
        audio.listarFormatosSoportados();
        // Formatos: MP3
        
        audio.reproducirCancion("musica.mp3");
        // Iniciando reproducción...
        // Reproduciendo MP3: musica.mp3
        // Reproducción finalizada
        
        audio.reproducirCancion("audio.wav");
        // Iniciando reproducción...
        // Formato WAV no soportado aún
        // Reproducción finalizada
        
        audio.pausar();
        //️  Reproducción pausada
    }
}

