/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.poo_animales;
import java.util.Scanner;

/**
 *
 * @author PILARES
 */
public class Perro { //Atributos de nuestro perrito. Clase Perro
    String raza;
    String nombre;
    int edad;
    String color;
    int hambre =80;
    int sueño= 80;
    int sed;
    int aburrido=80;
    int salud;
    int amor;
    boolean dormir;
   Scanner teclado=new Scanner (System.in);
   
   
//Métodos clase perro
    //Método constructor 

    public Perro() {
       
    }
  //Aqui cremaos nuestros métodos
    //Dentro de los paréntesis llamamos a los atributos que quermos usar, debe tener el tipo de variable y el nombre del atributo.
    
    public void Jugar(int aburrido){
        System.out.println("Jugamos con el perrito");
       this.aburrido=0; //Con el this se reasigna el valor 
        System.out.println("El perrito está feliz");
        this.sueño=sueño+20;
    }
        
   public void Comer (int hambre){
       System.out.println("El perrito tiene hambre");
       System.out.println("El perrito está comiendo ... ");
       System.out.println("... ");
       hambre=0;
       System.out.println("El perrito ya no tiene hambre");
       this.sueño=sueño+20;
   }
   public boolean Dormir (int sueño){
       if(this.sueño>=100){
         System.out.println("El perrito se está durmiedo");
         System.out.println("El perrito se durmió zzz ");
         System.out.println("zzz zzz  ");
         this.dormir=false;
         }else{
               System.out.println("El perrito ya no tiene sueño");
       }
       return this.dormir;
      
   }
   public void Ladrar(){
       System.out.println("El perrito está comenzand0 a ladrar");
       this.sueño=sueño+20;
   }
   
   public void beber(){
       System.out.println("El perrito bebe agua");
       this.sueño=sueño+20;
   }
   
   public void MostrarDatos(){ //Aqui no es necesario pedir parámetros porque no voy a cambiar a mi perrito 
       System.out.println("Nombre: "+this.nombre);
       System.out.println("Raza: "+this.raza);
       System.out.println("Color: "+this.color);
       System.out.println("Edad: "+this.edad);
   }
   
   public int editarEdad(int nuevaEdad){//Aqui sí porque vamos a cambiar la edad, y nos va a regresar la nueva edad en forma de entero.
       System.out.println("Ingresa la nueva edad: ");
       nuevaEdad=teclado.nextInt();
       this.edad=nuevaEdad;
       System.out.println("Edad actualizada correctamente");
       return this.edad;
   }

   public String editarColor (String nuevoColor) {
       System.out.println("Ingresa el nuevo color");
       nuevoColor=teclado.nextLine();
       this.color=nuevoColor;
       System.out.println("Color actualizado correctamente");
       return this.color;
    }
   public String editarRaza(String nuevaRaza){
       System.out.println("Ingresa la raza correcta");
       nuevaRaza=teclado.nextLine();//nextline es para los string 
       this.raza=nuevaRaza;
       System.out.println("Raza actualizada correctamente");
       return this.raza;
       
   }
   public String editarNombre(String nuevoNombre){
       System.out.println("Ingresa el nuevo nombre");
       nuevoNombre=teclado.nextLine();
       this.nombre=nuevoNombre;
       System.out.println("Nombre actualizado correctamente");
       return this.nombre;
   }

}
