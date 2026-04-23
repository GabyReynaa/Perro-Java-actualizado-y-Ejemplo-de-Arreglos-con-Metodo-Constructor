/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registroejemplo1;
import java.util.ArrayList;
/**
 *
 * @author PILARES
 */
public class RegistroEjemplo1 {

    public static void main(String[] args) {
        //Crear un arreglo dinámico de tipo <arraylist>
        ArrayList<persona_reg> ListaPersonas= new ArrayList<>(); //Aqui pongo el nombre de mi clase porque debo indicar de donde vamos  a traer los datos.
        
        //Crear una instancia de la clase persona_reg 
        
        persona_reg persona1=new persona_reg(); //Mi metodo construcctor vacio me permite crear objetos vacíos como este
        persona_reg persona2=new persona_reg("Pedro",5);//En este estamos utilizando el método predeterminado
        persona_reg persona3=new persona_reg("Ana","Reyna",20,"Femenino");//Aquí utilizamos el metodo dinamico con todos los datos que seleccionamos
        
        //Primero debo de agregar a las personas (objetos)a mi arreglo
        ListaPersonas.add(persona1);
        ListaPersonas.add(persona2);
        ListaPersonas.add(persona3);
      //Haremos un ciclo for para recorrer nuestros arreglos
        System.out.println("Lista: \n");
        for(persona_reg recorrido:ListaPersonas){
            recorrido.mostrarDatos();
        }
        System.out.println("Cantidad de personas registradas: "+ListaPersonas.size());//Aqui es donde se almacenas


        
    }
}
