/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.cafeandino.clases;

import ec.edu.espoch.cafeandino.numeraciones.TipoPago;

/**
 *
 * @author Usuario
 */
public class Factura 
{
    //metodos
    public  int id;
    public TipoPago tipoPago;
    public double pago;
    public String  RUC;
    public int idPedido;
    //constructor con parametros 
    public Factura(int id,TipoPago tipopago)
    {
        this.id=id;
        this.tipoPago=tipopago;
    }
    //metodo
    public double generarFactura(Pedido pedido,Cliente cliente)
    {
        
        double total = 0;

    if(pedido != null)
    {
        idPedido = pedido.identificacion;
        total = pedido.total;
    }

    if(cliente != null)
    {
        RUC = cliente.ruc;
    }

    pago = total;

   
    System.out.println("Factura generada correctamente");
    System.out.println("ID Factura: " + id);
    System.out.println("ID Pedido: " + idPedido);
    System.out.println("Cliente RUC: " + RUC);
    System.out.println("Tipo de pago: " + tipoPago);
    System.out.println("Total a pagar: $" + pago);
    System.out.println("---------------------------------------------------");

    return pago;
}
        
    
    
}
