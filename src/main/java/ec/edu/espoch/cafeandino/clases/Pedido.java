/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.cafeandino.clases;

import ec.edu.espoch.cafeandino.numeraciones.EstadoPedido;
import ec.edu.espoch.cafeandino.numeraciones.Talla;

/**
 *
 * @author Usuario
 */
public class Pedido {

   //atributos
    public int identificacion;
    public EstadoPedido estadoPedido;
    public double descuento;
    public String motivoCancelado;
    public double total = 0;
    public String fecha;
    public ItemPedido[] items = new ItemPedido[2];
//constructor

    public Pedido(EstadoPedido estadoPedido) {
        this.estadoPedido = estadoPedido;
        this.identificacion = identificacion + 1;
    }

//metodo
    public boolean agregarObservacion(String observacion) {
        if (observacion != null) {
            System.out.println("Observacion agregada: " + observacion + " al pedido " + identificacion);
            return true;
        }

        return false;
    }

    public boolean cambiarEstado(EstadoPedido estado) {
        if (estado == EstadoPedido.ENTREGADO) {
            if (estadoPedido == EstadoPedido.LISTO) {
                estadoPedido = estado;
                System.out.println("Pedido " + identificacion + " ENTREGADO");
                return true;
            }
            System.out.println("No se puede marcar ENTREGADO si el pedido no paso por LISTO");
            return false;
        }

        if (estado == EstadoPedido.CANCELADO) {
            // el motivo se registra en cancelarPedido()
            estadoPedido = estado;
            System.out.println("Pedido " + identificacion + " cambiado a CANCELADO");
            return true;
        }

        if (estado == EstadoPedido.PREPARANDO) {
            estadoPedido = estado;
            System.out.println("Pedido " + identificacion + " cambiado a PREPARANDO");
            return true;
        }

        if (estado == EstadoPedido.LISTO) {
            estadoPedido = estado;
            System.out.println("Pedido " + identificacion + " cambiado a LISTO");
            return true;
        }

        if (estado == EstadoPedido.CREADO) {
            estadoPedido = estado;
            System.out.println("Pedido " + identificacion + " cambiado a CREADO");
            return true;
        }

        return false;
    }

    public boolean cancelarPedido(String motivo) {
        if (motivo != null) {
            motivoCancelado = motivo;
        }

        if (estadoPedido != EstadoPedido.ENTREGADO) {
            estadoPedido = EstadoPedido.CANCELADO;
            System.out.println("Pedido " + identificacion + " CANCELADO. Motivo: " + motivoCancelado+ " | Hora: " + fecha);
            return true;
        }

        System.out.println("No se puede cancelar un pedido ENTREGADO");
        return false;

    }

     public double calcularDescuento(double porcentaje){
        total=calcularTotal();
        descuento=total*porcentaje;
        return this.total=total-descuento;
    }

 public double calcularTotal(){
        double total=0;
        for(int i=0;i<items.length;i++){
            total=total+this.items[i].precio;
        }
        return total;
    }

    public boolean agregarItem(ItemPedido itemPedido) {
        boolean respuesta = false;
        for (int i = 0; i < items.length; i++) {
            if (items[i] == null) {
                items[i] = itemPedido;
                respuesta = true;
                break;
            }
        }
        return respuesta;
    }

    public boolean eliminarItems(ItemPedido elimItem) {
        boolean respuesta = false;
        for (int i = 0; i < items.length; i++) {
            if (items[i] == elimItem) {
                items[i] = null;
                items[i] = null;

                respuesta = true;
                break;
            }
        }
        return respuesta;
    }

}
