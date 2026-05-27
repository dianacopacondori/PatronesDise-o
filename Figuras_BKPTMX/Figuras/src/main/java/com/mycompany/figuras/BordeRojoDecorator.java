/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.figuras;

//Decorador concreto: añade borde rojo al dibujar
    
public class BordeRojoDecorator extends FiguraDecorator{
    
    public BordeRojoDecorator(Figura figura) {
        super(figura);
    }
    
    @Override
    public void dibujar() {
        //Comportamiento adicional ANTES
        System.out.print("[Borde Rojo] ");
        
        //Delegar al componente envuelto
        figuraDecorada.dibujar();

    }
}
