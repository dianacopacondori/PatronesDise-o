/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.logger;

/**
 *
 * @author LAB-USR-AREQUIPA
 */
public class Logger {
    //Instancia única 
    private static Logger instance;
    
    // Constructor privado: evita new desde fuera
    private Logger() {}
    
    //Punto de acceso global thread-safe
    public static synchronized Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }
    //Método de negocio (sin cambios)
    public void log(String msg) {
        System.out.println("[LOG] " + msg);
    }
  
}
