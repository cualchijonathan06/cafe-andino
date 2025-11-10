/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.cafeandino.clases;

import ec.edu.espoch.cafeandino.numeraciones.Talla;

/**
 *
 * @author Usuario
 */
public class Promocion {
    //meotodos
    public int identificador;
    public String descripcion;
    public String nombreBebida;
    public Talla talla;
    public boolean soloUnCliente;
    public double descuento;
    public String fecha;
    //atributos

    @Override
    public String toString() {
        return "Promocion{" + "descuento=" + descuento + '}';
    }

    
    

    public Promocion(int identificador, String descripcion, String nombreBebida, Talla talla, boolean soloUnCliente, double descuento, String fecha) {
        this.descripcion=descripcion;
        this.descuento=descuento;
        this.fecha=fecha;
        this.identificador=identificador;
        this.nombreBebida=nombreBebida;
        this.soloUnCliente=soloUnCliente;
        this.talla=talla;
                
    }
}
