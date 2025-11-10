package ec.edu.espoch.cafeandino;

import ec.edu.espoch.cafeandino.clases.Cliente;
import ec.edu.espoch.cafeandino.clases.Factura;
import ec.edu.espoch.cafeandino.clases.ItemPedido;
import ec.edu.espoch.cafeandino.clases.Pedido;
import ec.edu.espoch.cafeandino.clases.Promocion;
import ec.edu.espoch.cafeandino.numeraciones.EstadoPedido;
import ec.edu.espoch.cafeandino.numeraciones.Talla;
import ec.edu.espoch.cafeandino.numeraciones.TipoPago;

public class CafeAndino {

    public static void main(String[] args) {

        // CLIENTES DEL ENUNCIADO 
        Cliente clienteAna = new Cliente(1, "Ana", "Av. Central", "1799999999001");
        Cliente clienteAndres = new Cliente(2, "Andrés", "Calle del Parque", "");
        Cliente clienteDiana = new Cliente(3, "Diana", "Av. Central 123", "1791111111001");
        Cliente clienteFrances = new Cliente(4, "Turista francés", "Hotel Central", "0000000000");

        // PEDIDO 1: ANA         
        System.out.println("pedido de Ana ");
        System.out.println("--------------------------------------------------------------------------");
        Pedido pedidoUno = new Pedido(EstadoPedido.CREADO);
        //CAMBIAR ESTADO A CREADO 
        pedidoUno.cambiarEstado(EstadoPedido.CREADO);
        //OBJETO DEL PEDIDO1 DE  ANA 
        ItemPedido itemUno = new ItemPedido(1, "Latte", Talla.MEDIANO);
        //precio de la bebida
        itemUno.precio = 2.50;
        //mostrardatos del latte
        System.out.println(itemUno.toString());
        //objeto DE EXTRAS DE ANA 
        itemUno.agregarExtra("Avena");
        //pedido 2 de Ana
        //OBJETO DEL PEDIDO 2 DE  ANA 
        ItemPedido itemDos = new ItemPedido(2, "Espresso", Talla.PEQUENO);
        itemDos.precio = 4.50;
        System.out.println(itemDos.toString());

        //Objeto de mi promocion 
        Promocion promo1 = new Promocion(1, "pedido de Ana", "Latte", Talla.MEDIANO, true, 0.15, "25/10/2025");
        System.out.println(" tras el decuento de % " + promo1.descuento + " el nuevo costo del  latte es de : $ " + itemUno.aplicarPromocion(promo1, clienteAna));
        pedidoUno.agregarItem(itemUno);
        pedidoUno.agregarItem(itemDos);

//TOTAL DE PEDIDO
        double total = pedidoUno.calcularTotal();
        System.out.println("el total tras el cupon de descuento del latte es  de : $ " + total);
        //cafe andino otroga un descuento en general por el primer dia de su apertura ; 
        double totalFinal = pedidoUno.calcularDescuento(0.5);
        System.out.println("Total final del pedido tras cl descuento de apertura de cafe andino es de: $" + totalFinal);
        //VALENTINA PONE EN PEREPARNDO
        pedidoUno.cambiarEstado(EstadoPedido.PREPARANDO);
        //VALENTINA CAMBIA A LISTO Y PONE OBSERVACION
        pedidoUno.cambiarEstado(EstadoPedido.LISTO);
        pedidoUno.agregarObservacion("latte con avena, espresso corto");
        pedidoUno.cambiarEstado(EstadoPedido.ENTREGADO);

        //PEDIDO 2 ANDRES//
        System.out.println("------------------------------------------------------------------------------");
        System.out.println("CLIENTE ANDRES");
        Pedido pedidoDos = new Pedido(EstadoPedido.CREADO);
        //CAMBIAR ESTADO A CREADO 
        pedidoDos.cambiarEstado(EstadoPedido.CREADO);
        ItemPedido itemAndres = new ItemPedido(3, "Chocolate Caliente", Talla.GRANDE);
        itemAndres.precio = 2.50;

        pedidoDos.fecha = "07:30";
        System.out.println(itemAndres.toString());
        //agrega dos items por error y luego borra uno
        pedidoDos.agregarItem(itemAndres);
        pedidoDos.agregarItem(itemAndres);
        boolean eliminado = pedidoDos.eliminarItems(itemAndres);

        if (eliminado) {
            System.out.println(" eliminando item.");
        } else {
            System.out.println(" No se pudo eliminar el ítem");
        }
        //objeto DE EXTRAS DE  ANDRES
        itemAndres.agregarExtra("galleta de avena");
        pedidoDos.cambiarEstado(EstadoPedido.PREPARANDO);
        if (pedidoDos.estadoPedido == EstadoPedido.PREPARANDO) {
            System.out.println("No se puede cambiar la talla ni extras cuando el pedido ya esta en PREPARANDO.");
        } else {
            itemAndres.cambiarTalla(Talla.MEDIANO);
        }
        pedidoDos.cancelarPedido("Cliente cambio de idea");

        //PEDIDO OBSERVACION DE ALERGIA 
        System.out.println("------------------------------------------------------------------------------");
        System.out.println("CLIENTE DIANA (ALERGIA)");
// pedido creado
        Pedido pedidoTres = new Pedido(EstadoPedido.CREADO);
        pedidoTres.total = 6.50;
// observación de alergia
        pedidoTres.agregarObservacion("Alergia: sin trazas de nueces");
// sello de seguridad 
        System.out.println("Sello de seguridad aplicado al pedido.");
// incidencia registrada por Valentina
        pedidoTres.agregarObservacion("Incidencia: cambio de jarra y limpieza extra");
// cambio de estados
        pedidoTres.cambiarEstado(EstadoPedido.PREPARANDO);
        pedidoTres.cambiarEstado(EstadoPedido.LISTO);
        pedidoTres.cambiarEstado(EstadoPedido.ENTREGADO);
// Generar factura 
        Factura facturaDiana = new Factura(1, TipoPago.TARJEETA);
        facturaDiana.generarFactura(pedidoTres, clienteDiana);

        // PEDIDO 3: TURISTA FRANCÉS
        System.out.println("CLIENTE FRANCES");

        Pedido pedidoCuatro = new Pedido(EstadoPedido.CREADO);
        pedidoCuatro.total = 8.50;
        pedidoCuatro.cambiarEstado(EstadoPedido.CREADO);
        pedidoCuatro.cambiarEstado(EstadoPedido.PREPARANDO);
        pedidoCuatro.cambiarEstado(EstadoPedido.LISTO);

        Factura reciboFrances = new Factura(2, TipoPago.TARJEETA);
        reciboFrances.generarFactura(pedidoCuatro, clienteFrances);
        pedidoCuatro.cambiarEstado(EstadoPedido.ENTREGADO);
    }

}
