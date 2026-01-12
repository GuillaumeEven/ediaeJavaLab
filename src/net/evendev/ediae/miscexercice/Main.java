package net.evendev.ediae.miscexercice;

//import java.util.Scanner;  // Import the Scanner class

public class Main {

	public static void main(String[] args) {
		System.out.println("with a for loop");
        int suma = 0;

        for (int i = 1; i < 11; i++){
            suma += i;
            System.out.println(suma);
        }

        System.out.println("with a while loop");
        int j = 1;
        suma = 0;

        while (j<11){
            suma += j;
            System.out.println(suma);
            j++;
        }
        
        
//	    Scanner myObj = new Scanner(System.in);
//	    int valor;
//	    System.out.println("Introduce un numero");
//	    int numero1 = 2;
//	    int numero2 = 5;
//	    int result;
//	    valor = myObj.nextInt();
//	    switch(valor) {
//	    case 1:
//	    	result = numero1 * numero2;
//	    	System.out.println("El resultado es " + result);
//	    	break;
//	    case 2:
//	    	result = numero1 - numero2;
//	    	System.out.println("El resultado es " + result);
//	    	break;
//	    case 3:
//	    	result = numero1 + numero2;
//	    	System.out.println("El resultado es " + result);
//	    	break;
//	    default:
//	    	result = numero1 * numero2;
//	    	System.out.println("El primer resultado es " + result);
//	    	result = numero1 - numero2;
//	    	System.out.println("El segundo resultado es " + result);
//
//
//	    	System.out.println("Un numero adecuado por favor");
//	    	break;
//	    }
//	    myObj.close();
	   
//		int a = 2;
//		int b = 3;
//		
//		int suma = net.evendev.ediae.utils.Maths.Operadora.sumar(a, b);
//		
//		System.out.println("Suma de numeros:");
//		System.out.println(suma);

        
//	    System.out.println("Enter the line's name:");
//	    String nombre_fila = myObj.nextLine();    
//	    System.out.println("Enter the first age:");
//	    double age_1 = myObj.nextDouble();
//	    System.out.println("Enter the second age:");
//	    double age_2 = myObj.nextDouble();
//	    System.out.println("Enter the third age:");
//	    double age_3 = myObj.nextDouble();
//	    System.out.println("Enter the fourth age:");
//	    double age_4 = myObj.nextDouble();

//	    int edad;
//	    boolean vip = false;
//	    boolean esEnLista = false;
//	    
//	    System.out.println("Introduce la edad");
//	    edad = myObj.nextInt();
//	    System.out.println();
//	    if (edad > 21 & edad < 70) {
//	    	System.out.println("yes");
//	    } else if (vip || esEnLista) {
//	    	System.out.println("yes");
//	    } else if (edad == 31) {
//	    	System.out.println("Doble consumicion");
//	    }
//	    else {
//	    	System.out.println("NO !");
//	    }
	    
	    
	    
//	    int valor1;
//	    int valor2;
//	    
//	    System.out.println("Enter a value");
//	    valor1 = myObj.nextInt();
//	    System.out.println("Enter another value");
//	    valor2 = myObj.nextInt();
//	    myObj.close();
//	    
//	    if (valor1 > valor2) {
//	    	System.out.println(valor1 + " es mayor que " + valor2 + ".");
//	    } else if (valor1 < valor2) {
//	    	System.out.println(valor1 + " es menor que " + valor2 + ".");
//	    } else {
//	    	System.out.println(valor1 + " es igual a " + valor2 + ".");
//	    }
	    
//		int edad_ray = 28;
//		int edad_antonio = 27;
//		int mi_edad = 43;
//		int edad_edu = 31;
//		double suma = age_1 + age_2 + age_3 + age_4;
//		double media = suma / 4;
//		String sumaStr = Double.toString(suma);
//		System.out.println("La suma de las edades de la " + nombre_fila + " es " + sumaStr);
//		System.out.println("La edad media de la " + nombre_fila + " es " + media);
        
//        System.out.println("De que tamaño sera el array ?");
//		int tamanyo = leeNumero(scan);
//		int[] arrayDelUsuario = llenarArray(tamanyo, scan);
//		displayArray(arrayDelUsuario);
//		
//		
//		int[] anArray = {1,5,2,4,-5,6,3,89,3,7,4,85,146,95, -1};
//		displayArray(anArray);
	}
}

