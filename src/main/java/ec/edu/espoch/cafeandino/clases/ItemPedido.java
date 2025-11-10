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
public class ItemPedido {

    //atributos 
    public int identificador;
    public String nombreBebida;
    public Talla talla;
    public String[] extra;
    public double precio;
    public double descuentoPromocion;

    
    
     // -------------------- METODOS --------------------
    @Override   
    public String toString() {
        return "ItemPedido{" + "identificador=" + identificador + ", nombreBebida=" + nombreBebida + ", talla=" + talla + ", precio=" + precio + '}';
    }

    // Constructor
    public ItemPedido(int identificador, String nombreBebida, Talla talla) {
        this.identificador = identificador;
        this.nombreBebida = nombreBebida;
        this.talla = talla;
        this.extra = new String[2]; // solo permite 3 extras
    }

   
    public boolean agregarExtra(String nombre) {
        boolean respuesta = false;
        for (int i = 0; i < extra.length; i++) {
            if (extra[i] == null) {
                this.extra[i] = nombre;
                System.out.println("extra " + nombre + " agregado al item " + identificador);
                respuesta = true;
                break;
            }
        }
        return respuesta;
    }

   public boolean eliminarExtra(String elimExtra) {
    boolean respuesta = false;
    for (int i = 0; i < extra.length; i++) {
        if (extra[i] != null) {
            // comparación manual carácter por carácter
            if (extra[i] == elimExtra) {
                extra[i] = null;
                System.out.println("extra " + elimExtra + " eliminado del item " + identificador);
                respuesta = true;
                break;
            }
        }
    }
    return respuesta;
}

    public boolean cambiarTalla(Talla talla) {
        boolean respuesta = false;
        if (talla != null) {
            this.talla = talla;
            respuesta = true;
            System.out.println("Talla cambiada a " + talla + " en el item " + identificador);
        }
        return respuesta;
    }

    public double aplicarPromocion(Promocion promocion, Cliente cliente) {
        if (promocion.nombreBebida == "Latte" && promocion.talla == Talla.MEDIANO) {
            descuentoPromocion = precio * promocion.descuento;
        }
        return precio -= descuentoPromocion;
    }

}   
