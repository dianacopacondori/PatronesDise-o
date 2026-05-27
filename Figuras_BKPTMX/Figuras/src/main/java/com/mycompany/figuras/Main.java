/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.figuras;

/**
 *
 * @author LAB-USR-AREQUIPA
 */
public class Main {

    public static void main(String[] args) {
        
        //Figuras base
        Figura circulo = new Circulo();
        Figura rectangulo = new Circulo();//Podría ser Rectangulo si existiera
        
        //Decorar individualmente
        Figura circuloDecorado = new BordeRojoDecorator(circulo);
        
        //Crear grupo (Composite)
        GrupoFiguras escena = new GrupoFiguras();
        escena.agregar(circuloDecorado);  // Círculo con borde
        escena.agregar(rectangulo);        // Círculo simple
        
        //Decorar el grupo completo (Decorator sobre Composite)
        Figura escenaDecorada = new BordeRojoDecorator(escena);
        
        //Dibujar toda la escena
        escenaDecorada.dibujar();
    
    }
}

