/** 
 * Clase GestorPedidos se encarga de gestionar la lista de pedidos
 * Permita añadir y mostrar el total de un pedido elegido.
 */
package app;

import java.util.ArrayList;

public class GestorPedidos {
/**
 * Lista que guarda los pedidos
 */
    private ArrayList<Pedido> lista = new ArrayList<>();
/**
 * Añade un pedido p
 * @param p pedido nuevo a añadir
 */
    public void añadirPedido(Pedido p) {
        lista.add(p);
    }
/**
 * Muestra todos los pedidos almacenados en lista 
 */  
    public void mostrarPedidos() {
        for (Pedido p : lista) {
            System.out.println("Pedido " + p.getId() + " Cliente: " + p.getCliente());
            if (p.isUrgente()) {
                System.out.println("URGENTE");
            }
            System.out.println("Total: " + p.calcularTotal());
            System.out.println("-----------------");
        }
    }

/**
 * Calcula el total de un pedido
 * @param idPedido es el identificador
 * @return la cantidad total del pedido
 */
    public double calcularTotalPedido(int idPedido) {
        for (Pedido p : lista) {
            if (p.getId() == idPedido) {
                return p.calcularTotal();
            }
        }
        return 0; // Pedido no encontrado
    }
}
