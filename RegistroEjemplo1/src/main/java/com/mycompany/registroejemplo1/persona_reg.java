/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.registroejemplo1;

/**
 *
 * @author PILARES
 */
public class persona_reg {
 //ATRIBUTOS
    
    String nombre;
    String apellido;
    int edad;
    String genero;
    
    //METODOS CONSTRUCTORES: puede ser con click izquierdo  insert code o alt + insert

    public persona_reg() {//Este método constructor está vacio
    }
  

    public persona_reg(String nombre, int edad) {//Aqui valores predeterminados, entonces es un método predeterminado
        this.nombre = "?";
        this.edad = 0;
    }
//Método registro
    public persona_reg(String nombre, String apellido, int edad, String genero) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.genero = genero;
    }
  //Método de la clase
    public void mostrarDatos(){//Este método lo voy a invocar dentro del ciclo for
        System.out.println("Nombre: "+nombre+" "+apellido+"\nEdad: "+edad+"\nGénero: "+genero);
        System.out.println("");
    
}
    
    
    
}
