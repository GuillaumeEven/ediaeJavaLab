package net.evendev.ediae.shop;

public class Main {

	public static void main(String[] args) {
		
		/**
		 * Desarrollar un sistema para procesar diferentes tipos de productos, 
		 * 	calcular su precio final, y luego gestionar un conjunto de pedidos en el Main.
		 * 
		 * - Interface Vendible: Define un método obtenerPrecioFinal() que retorna un double.
		 * - Clase Abstracta Producto:
		 * - Campos protegidos: nombre, precioBase.
		 * - Método abstracto aplicarImpuestos() que retorna un double (precio con impuestos).
	Clase Concreta Electronico: Hereda de Producto, implementa Vendible. Aplica 21% de IVA.
	 Clase Concreta Alimento: Hereda de Producto, implementa Vendible. Aplica 4% de IVA reducido.
		  
		  Implementación con Estructuras de Control (Main):
		 Crea un Array de tipo Vendible llamado listaPedidos.
		 	 - Usa un bucle for para iterar.
		   - Dentro del bucle, usa una condición if con el operador instanceof para verificar si el producto es un Electronico y, en ese caso, imprimir información especial (como la garantía).
		  - Calcula y muestra la suma total de todos los precios finales.
	*/
		
		Sellable[] command = {
				new Electronic("Ipod", 100),
				new Food("Banana", 10),
				new Food("Yogur", 15),
				new Electronic("Mobile phone", 764.45)
		};
		
		double total = 0;
		
		for (Sellable item:command) {
			System.out.println("Item: " + ((Product) item).getName() + " || Price: " + item.getFinalPrice());
			total += item.getFinalPrice();
			if (item instanceof Electronic) {
				((Electronic) item).showGuarantee();
			}
		}
		
		System.out.println("Your total : " + total);
	}

}
