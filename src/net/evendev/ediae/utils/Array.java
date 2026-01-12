package net.evendev.ediae.utils;

public class Array {
	
	public static void fibronacci() {
//		int[] myArray = {1, 2, 3, 4, 5};
//		int[] anotherArray = new int[5];
		int[] thirdArray = new int[18];
	
		System.out.println("Third Array:");
		
		for (int i = 0; i < thirdArray.length; i++) {
		    if (i == 0) {
		        thirdArray[i] = 0;
		    } else if (i == 1) {
		        thirdArray[i] = 1;
		    } else {
		        thirdArray[i] = thirdArray[i - 1] + thirdArray[i - 2];
		    }
		    System.out.println("Index: " + i + ", Value: " + thirdArray[i]);
		}
	}
	
	public static void displayArray(int[] array) {
		for (int i = 0; i < array.length; i++) {
			System.out.println(array[i]);
		}
	}
	
	public static void ordenarCresciendo () {
		int[] arrayDeNumeros = {10, 15, 22, 7, 9, 18};
		int[] copiaDelArray = new int[arrayDeNumeros.length];
		
//	hacer una copia del array
		for (int i = 0; i < arrayDeNumeros.length; i++) {
			copiaDelArray[i] = arrayDeNumeros[i];
		}
		
		for (int j = 0; j < copiaDelArray.length; j++) {
			for (int i = 1; i < copiaDelArray.length; i++) {
				// comparar el valor con el precedente,
				// si es menor, intercambiarlos
				if (copiaDelArray[i] < copiaDelArray[i-1]) {
					// intercambio
					int temp = copiaDelArray[i-1];
					copiaDelArray[i-1] = copiaDelArray[i];
					copiaDelArray[i] = temp;
				}
			}
		}
		
		// printear el array
		System.out.println("Array original");
		for (int i = 0; i < arrayDeNumeros.length; i++) {
			System.out.println(arrayDeNumeros[i]);
		}
		
		System.out.println("Nuevo array:");
		for (int i = 0; i < copiaDelArray.length; i++) {
			System.out.println(copiaDelArray[i]);
		}
		
	}
}
