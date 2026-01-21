/**
 * Clase Pedido
 * cotiene la informacion de el pedido, id, nombre del cliente, precio, cantidad y si es urgente.
 */
package app;

public class Pedido {
		/**
		 * identificador 
		 */
		public int id;
		 /**
		 * nombre del cliente o empresa
		 */	
		private String cliente;
		/**
		 * precio por unidades 
		 */
		private double precio; 
		/**
		 * unidades solicitadas
		 */
		private int cantidad;
		/**
		 * Indicador si el pedido es urgente
		 */
		private boolean urgente;

		/**
	     * Constructor de la clase 
	     * @param id:es el identificador
	     * @param nombreCliente:es el nombre del cliente o empresa
	     * @param precio:es el precio de unidad
	     * @param cantidad:cantidad solicitada
	     * @param urgente: indica si es urgente
	     */
		public Pedido(int id, String cliente, double precio, int cantidad, boolean urgente) {
	        this.id = id;
	        this.cliente = cliente;
	        this.precio = precio;
	        this.cantidad = cantidad;
	        this.urgente = urgente;
	    }
		
		/**
		 * Metodo calcula el Total de un pedido.
		 * @return la cantidad total del pedido.
		 */
	    public double calcularTotal() {
	    	 double total = precio * cantidad;
	         if (urgente) {
	             total += 20;
	         }
	         if (total > 100) {
	             total -= (total * 0.10);
	         }
	         return total;
	    }
		public int getId() {
			return id;
		}
	
		public String getCliente() {
			return cliente;
		}
	
		public boolean isUrgente() {
			return urgente;
		}
	
	    
}

