/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemamultimedia;

//Adapter: convierte Mp3Player a la interfaz MediaPlayer esperada
public class AudioAdapter implements MediaPlayer{
    
    private Mp3Player mp3Player;
    
    //Constructor por inyección de dependencias (mejor para testing)
    public AudioAdapter(Mp3Player mp3Player) {
        this.mp3Player = mp3Player;
    }
    
    //Constructor por defecto (para casos simples)
    public AudioAdapter() {
        this.mp3Player = new Mp3Player();
    }
    
    // Método de la interfaz objetivo
    @Override
    public void play(String file) {
        // Validación opcional antes de delegar
        if (file == null || !file.toLowerCase().endsWith(".mp3")) {
            System.out.println("Advertencia: El archivo podría no ser MP3");
        }
        // Delegar al adaptado (conversión de interfaz)
        mp3Player.playMp3(file);
    }
}

