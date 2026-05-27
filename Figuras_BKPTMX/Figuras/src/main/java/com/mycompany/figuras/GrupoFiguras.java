/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.figuras;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author LAB-USR-AREQUIPA
 */
public class GrupoFiguras implements Figura{
    
    private List<Figura> hijos = new ArrayList<>();
    
    //Operaciones de gestión de hijos
    public void agregar(Figura figura) {
        hijos.add(figura);
    }
    
    public void remover(Figura figura) {
        hijos.remove(figura);
    }
    
    public Figura getHijo(int indice) {
        return hijos.get(indice);
    }
    
    //Implementación del método dibujar()
    @Override
    public void dibujar() {
        System.out.println(">>> Dibujando grupo de " + hijos.size() + " figuras:");
        for (Figura figura : hijos) {
            figura.dibujar(); // polimorfismo
        }
        System.out.println("<<< Fin del grupo");
    }
}

