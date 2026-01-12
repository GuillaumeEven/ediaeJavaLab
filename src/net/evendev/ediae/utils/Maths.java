package net.evendev.ediae.utils;

public class Maths {

	public class Operadora {
		public static int sumar (int a, int b) {
			return (a + b);
		}
		
		public static int restar (int a, int b) {
			return (a - b);
		}
		
		public static int multiplicar (int a, int b) {
			return (a * b);
		}
		
		public static int dividir (int a, int b) {
			return (a / b);
		}
	}
	
	public static boolean esPar(int numero) {
		if (numero % 2 == 0) {
			return true; 
		} else {
			return false;
		}
	}
	
}
