/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.prototypedocumento;

/**
 *
 * @author LAB-USR-AREQUIPA
 */
public class PrototypeDocumento {

    public static void main(String[] args) {
        
        //Objeto original (costoso de crear)
        Documento original = new Documento("Contrato Base", "Cláusulas legales estándar...");
        System.out.println("=== Documento Original ===");
        original.mostrar();
        
        //Clonar para crear variantes (sin repetir parámetros)
        Documento copiaContrato1 = (Documento) original.clone();
        copiaContrato1.setTitulo("Contrato - Cliente A");
        copiaContrato1.setContenido("Cláusulas legales estándar... + Anexo A");
        
        Documento copiaContrato2 = (Documento) original.clone();
        copiaContrato2.setTitulo("Contrato - Cliente B");
        copiaContrato2.setContenido("Cláusulas legales estándar... + Anexo B");
        
        //Mostrar resultados
        System.out.println("---Copia 1---");
        copiaContrato1.mostrar();
        
        System.out.println("---Copia 2---");
        copiaContrato2.mostrar();
        
        //Verificar que son objetos distintos en memoria
        System.out.println("¿Misma referencia? " + (original == copiaContrato1)); 
        System.out.println("¿Mismo contenido inicial? " + 
            original.getContenido().equals(copiaContrato1.getContenido())); 
    }
}

