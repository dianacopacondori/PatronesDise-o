/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.logger;

/**
 *
 * @author LAB-USR-AREQUIPA
 */
public class Main {

    public static void main(String[] args) {
        //Obtener la instancia única (no usar new)
        Logger l1 = Logger.getInstance();
        Logger l2 = Logger.getInstance();
        
        //Usar el logger
        l1.log("Inicio del sistema");
        l2.log("Conexión establecida");
        
        //Verificar que es el mismo objeto
        System.out.println("¿Misma instancia? " + (l1 == l2)); 
        System.out.println("Hash l1: " + l1.hashCode());
        System.out.println("Hash l2: " + l2.hashCode());

    }
}


