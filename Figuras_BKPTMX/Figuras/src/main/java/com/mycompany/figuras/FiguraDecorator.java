/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.figuras;

/**
 *
 * @author LAB-USR-AREQUIPA
 */
public abstract class FiguraDecorator implements Figura {
    protected Figura figuraDecorada; 
    public FiguraDecorator(Figura figura) {
        this.figuraDecorada = figura;
    }

    public void dibujar() {
        figuraDecorada.dibujar();
    }
}
