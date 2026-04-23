/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.poo_animales;
import java.util.Scanner;

/**
 *
 * @author PILARES
 */
public class POO_animales {

    public static void main(String[] args) {
        Perro perro1=new Perro();
        perro1.nombre="Firu";
        perro1.raza="Shibe";
        perro1.color="miel";
        perro1.edad=3;
        
        //Atributos
        perro1.hambre=10;
        perro1.aburrido=80;
        perro1.salud=90;
        perro1.amor=100;
        perro1.sueño=10;
        perro1.sed=0;
        
        
        
        //Método de la clase perro
        perro1.Jugar(80);
        System.out.println(perro1.aburrido);
        
       
        
        perro1.dormir=true;
        Scanner teclado=new Scanner(System.in);
        int select;
        
        while(perro1.dormir){
            System.out.println("");
            System.out.println("-----------------");
            System.out.println("Selecciona la acción del perrito: ");
            System.out.println("1.Jugar");
            System.out.println("2.Comer");
            System.out.println("3.Ladrar");
            System.out.println("4.Beber");
            System.out.println("5.Dormir");
            System.out.println("6.Datos de mi perrito");
            System.out.println("7.Modifica la edad de tu perrito");
            System.out.println("8. Modifica el color de tu perrito");
            System.out.println("9.Modifica la raza de tu perrito");
            System.out.println("10. Cambia el nombre de tu perrito");
            select=teclado.nextInt();
        
   
            switch(select){
                case 1:
                    perro1.Jugar(perro1.aburrido);
                    System.out.println(perro1.sueño);
                    break;
                case 2:
                    perro1.Comer(perro1.hambre);
                    System.out.println(perro1.sueño);
                    break;
                case 3:
                    perro1.Ladrar();
                    System.out.println(perro1.sueño);
                    break;
                case 4:
                    perro1.beber();
                    System.out.println(perro1.sueño);
                    break;
                case 5:
                    perro1.Dormir(perro1.sueño);
                    break;
                case 6:
                    System.out.println("Los datos de tu perrito son:");
                    perro1.MostrarDatos();
                    break;
                case 7:
                    perro1.editarEdad(perro1.edad);
                    break;
                case 8:
                    perro1.editarColor(perro1.color);
                    break;
                case 9: 
                    perro1.editarRaza(perro1.raza);
                    break;
                case 10:
                    perro1.editarNombre(perro1.nombre);
                    break;
                case 0: 
                    perro1.dormir=false;
                    break;
                
                
                    
                default:
                     System.out.println("El perrito no reonoce la orden");
          
            }
        }
    }
}
