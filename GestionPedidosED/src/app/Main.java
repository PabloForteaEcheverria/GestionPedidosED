package app;

public class Main {
/**
 * Metodo principal que se encarga de crear pedidos
 * @param args
 */
    public static void main(String[] args) {
    
// crea gestor de pedidos
        GestorPedidos g = new GestorPedidos();
// creamos 3 pedidos
        Pedido p1 = new Pedido(1, "Laura", 30, 2, false);
        Pedido p2 = new Pedido(2, "Carlos", 60, 2, true);
        Pedido p3 = new Pedido(3, "Ana", 15, 5, false);
 // los añadimos al gestor g 
        g.añadirPedido(p1);
        g.añadirPedido(p2);
        g.añadirPedido(p3);

        g.mostrarPedidos();

       
    }
}