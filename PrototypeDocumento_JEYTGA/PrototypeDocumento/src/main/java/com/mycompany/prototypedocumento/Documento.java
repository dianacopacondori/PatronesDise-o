/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prototypedocumento;

/**
 *
 * @author LAB-USR-AREQUIPA
 */
public class Documento implements ClonableDocumento{
    private String titulo;
    private String contenido;
    
    public Documento(String titulo, String contenido) {
        this.titulo = titulo;
        this.contenido = contenido;
    }
    
    // Constructor privado para clonación interna 
    private Documento(Documento otro) {
        this.titulo = otro.titulo;
        this.contenido = otro.contenido;
    }
    
    //Implementación del método clone()
    @Override
    public ClonableDocumento clone() {
        // Clonación superficial 
        return new Documento(this);
    }
    
    // Getters 
    public String getTitulo() { return titulo; }
    public String getContenido() { return contenido; }
    
    // Setters 
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setContenido(String contenido) { this.contenido = contenido; }
    
    public void mostrar() {
        System.out.println("Título: " + titulo);
        System.out.println("Contenido: " + contenido);
        System.out.println("---");
    }
}

