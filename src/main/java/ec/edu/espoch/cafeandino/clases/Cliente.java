/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.cafeandino.clases;

/**
 *
 * @author Usuario
 */
public class Cliente {
    //atributos
  public  int identificador;
  public  String nombre;
  public  String direccion;
   public String ruc;
   //constructor 
   public Cliente(int  identificador ,String nombre ,String direccion,String ruc)
   {
       this.direccion=direccion;
       this.identificador=identificador;
       this.nombre=nombre;
       this.ruc=ruc;
   }
  
   
}
