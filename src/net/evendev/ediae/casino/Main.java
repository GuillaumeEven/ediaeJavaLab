package net.evendev.ediae.casino;

import java.util.Random;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		
		System.out.println("Hello");
		
		Scanner scan = new Scanner(System.in);
//		/**
//		 * =========================================
//		 * Ejercicio Salon de juego
//		 * =========================================
//		 * 
//		 */
		Random random = new Random();
//		char[] rueda1 = {'$', '7', 'X'};
//		char[] rueda2 = {'$', '7', 'X'};
//		char[] rueda3 = {'$', '7', 'X'};
//			
//		// empezamos por saber cuantos quieres apostar
		int creditos = introducirJuego(scan);
//		
//		// Pedimos si lanzar o no
//		
		char seguimos = 's';
//		
		while (seguimos == 's') {
			// hacer tirada: tres resoluciones:
			// - bonus (suma, b)
			// - extraBonus(mulitple, e) o
			// - fracaso(f)
			// - nada(n)
			char resultado = hacerTirada2(random);
			if (resultado == 'b') {
				System.out.println("Great !! You earnt 1000 credits !");
				creditos = bonus(creditos);
				System.out.println("Now you own " + creditos + " credits");
				seguimos = pedirSiSeguimos(scan);
			} else if (resultado == 'e') {
				System.out.println("Awesome !! You just doubled your credits !!");
				creditos = extraBonus(creditos);
				System.out.println("Now you own " + creditos + " credits");
				seguimos = pedirSiSeguimos(scan);
			} else if (resultado == 'f') {
				System.out.println("Oh noooo ! You've lost everything, poor little thing");
				seguimos = finalizarJuego(scan);
				if (seguimos == 's') {
					creditos = introducirJuego(scan);
				}
			} else if (resultado == 'n') {
				creditos = restarCreditos(creditos);
				if (creditos <= 0) {
					System.out.println("Oh noooo ! You've lost everything, poor little thing");
					seguimos = finalizarJuego(scan);
					if (seguimos == 's') {
						creditos = introducirJuego(scan);
					}
			} else {
				System.out.println("Nothing interesting there...");
				System.out.println("You still own " + creditos + " credits.");
				seguimos = pedirSiSeguimos(scan);					
			}
		} else {
			seguimos = 'n';				
		}
		System.out.println("See you soon !");
	}
		
		
		char[] anArray = new char[5];
		anArray[0] = 'd';
		System.out.println("e" + anArray[1] + "e");
		displayArray(anArray);
		scan.close();
//	}
//	
	
//	

	}
	
	public static char hacerTirada(Random random) {
		char[] rueda1 = {'$', '7', 'X'};
		char[] rueda2 = {'$', '7', 'X'};
		char[] rueda3 = {'$', '7', 'X'};
		
		System.out.println("Let's go !!");
		char resolucionRueda1 = rueda1[random.nextInt(3)];
		char resolucionRueda2 = rueda2[random.nextInt(3)];
		char resolucionRueda3 = rueda3[random.nextInt(3)];
		
		String rueda1Final = colorCharacter(resolucionRueda1);
		String rueda2Final = colorCharacter(resolucionRueda2);
		String rueda3Final = colorCharacter(resolucionRueda3);
		
		System.out.println("******************************");
		System.out.println(rueda1Final + " | " + rueda2Final + " | " + rueda3Final);
		System.out.println("******************************");
		
		if (
				resolucionRueda1 == '$' &&
				resolucionRueda2 == '$' &&
				resolucionRueda3 == '$'
				) {
			return 'b';
		} else if (
				resolucionRueda1 == '7' &&
				resolucionRueda2 == '7' &&
				resolucionRueda3 == '7'
				) {
			return 'e';
		} else if (
				resolucionRueda1 == 'X' &&
				resolucionRueda2 == 'X' &&
				resolucionRueda3 == 'X'
				) {
			return 'f';
		}
		return 'n';
	}
	
	public static char hacerTirada2(Random random) {
		char[] rueda = {'$', '7', 'X'};
		
		char resolucionRueda1 = ' ';
		char resolucionRueda2 = ' ';
		char resolucionRueda3 = ' ';
		
		System.out.println("Let's go !!");
		
		
		for (int i = 0; i < random.nextInt(40); i++) {
			resolucionRueda1 = rueda[i % 3];
			System.out.println("|      " + colorCharacter(resolucionRueda1));
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		String rueda1Final = colorCharacter(resolucionRueda1);
		
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		for (int i = 0; i < random.nextInt(40); i++) {
			resolucionRueda2 = rueda[i % 3];
			System.out.println("|      " + rueda1Final + " | " + colorCharacter(resolucionRueda2));
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		String rueda2Final = colorCharacter(resolucionRueda2);
		
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		for (int i = 0; i < random.nextInt(40); i++) {
			resolucionRueda3 = rueda[i % 3];
			System.out.println("|      " + rueda1Final + " | " + rueda2Final + " | " + colorCharacter(resolucionRueda3));
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		
		String rueda3Final = colorCharacter(resolucionRueda3);
		
		System.out.println("|*********************|");
		System.out.println("|*     " + rueda1Final + " | " + rueda2Final + " | " + rueda3Final + "     *|");
		System.out.println("|*********************|");
		
		if (
				resolucionRueda1 == '$' &&
				resolucionRueda2 == '$' &&
				resolucionRueda3 == '$'
				) {
			return 'b';
		} else if (
				resolucionRueda1 == '7' &&
				resolucionRueda2 == '7' &&
				resolucionRueda3 == '7'
				) {
			return 'e';
		} else if (
				resolucionRueda1 == 'X' &&
				resolucionRueda2 == 'X' &&
				resolucionRueda3 == 'X'
				) {
			return 'f';
		}
		return 'n';
	}
	
	
	// Declaring ANSI_RESET so that we can reset the color
	public static final String ANSI_RESET = "\u001B[0m";
	
	// Declaring the color
	// Custom declaration
	public static final String ANSI_YELLOW = "\u001B[33m";
	public static final String ANSI_GREEN = "\u001B[32m";
	public static final String ANSI_RED = "\u001B[31m";
	
	public static String colorCharacter(char character) {
		if (character == '$') {
			return ANSI_YELLOW + character + ANSI_RESET;
		} else if (character == '7') {
			return ANSI_GREEN + character + ANSI_RESET;
		} else if (character == 'X') {
			return ANSI_RED + character + ANSI_RESET;
		}
		return Character.toString(character);
	}
	
	public static int bonus(int creditos) {
		return creditos + 100;
	}
	
	public static int restarCreditos(int creditos) {
		return creditos - 5;
	}
	
	public static int extraBonus(int creditos) {
		return creditos * 2;
	}
	
	public static char finalizarJuego(Scanner scan) {
		char seguimos = ' ';
		System.out.println("Do you want to bet again ? (y/n)");
		seguimos = scan.next().charAt(0);
		while (seguimos != 'y' && seguimos != 'n') {
			System.out.println("Please enter a correct answer, y or n :");
			seguimos = scan.next().charAt(0);
		}
		
		if (seguimos == 'y') {
			return 's';
		} else {
			return 'n';
		}
	}
	
	public static char pedirSiSeguimos(Scanner scan) {
		char seguimos;
		System.out.println("Do you want to continue ? (y/n)");
		seguimos = scan.next().charAt(0);
		while (seguimos != 'y' && seguimos != 'n') {
			System.out.println("Please enter a correct answer, y or n :");
			seguimos = scan.next().charAt(0);
		}
		
		if (seguimos == 'y') {
			return 's';
		} else {
			return 'n';
		}
	}
	
	public static int leeNumero(Scanner scan) {
		System.out.println("Introduce un numero");
		int num = scan.nextInt();
		return num;
	}
	
	
	public static int[] llenarArray(int tamanyo,Scanner scan) {
		int[] array = new int[tamanyo];
		for (int i = 0; i < tamanyo; i++) {
			System.out.println("Qué ponemos en posición " + i + " ?");
			array[i] = leeNumero(scan);
		}
		return array;
	}
	
	public static void displayArray(int[] array) {
		String cincoEspacios = "     |";
		String seisEspacios = "      |";
		String sieteEspacios = "       |";
		String ochoEspacios = "        |";
		System.out.println("+==========+==========+");
		System.out.println("| Array       " + ochoEspacios);
		System.out.println("+----------+----------+");
		if (array.length > 0 && array.length < 10) {
			System.out.println("| Tamaño   |  " + array.length +sieteEspacios);
		} else {
			System.out.println("| Tamaño   |  " + array.length +seisEspacios);
		}
		System.out.println("+==========+==========+");
		System.out.println("| Posición |  Valor   |");
		System.out.println("+----------+----------+");
		for (int i = 0; i < array.length; i++) {
			if (i >= 0 && i < 10) {
				if (array[i] >= 0 && array[i] < 10) {
					System.out.println("|  " + i + sieteEspacios + "  " + array[i] + sieteEspacios);									
				} else if (
						(array[i] >= 10 &&
						array[i] < 100) ||
						array[i] < 0
						) {
					System.out.println("|  " + i + sieteEspacios + "  " + array[i] + seisEspacios);									
				} else if (
						(array[i] >= 100 &&
						array[i] < 1000) ||
						array[i] < -10
						) {
					System.out.println("|  " + i + sieteEspacios + "  " + array[i] + cincoEspacios);									
				} else {
					System.out.println("|  " + i + sieteEspacios + "  " + array[i] + sieteEspacios);									
				}
			} else if (i >= 10 && i < 100) {
				if (array[i] >= 0 && array[i] < 10) {
					System.out.println("|  " + i + seisEspacios + "  " + array[i] + sieteEspacios);									
				} else if (
						(array[i] >= 10 &&
						array[i] < 100) ||
						array[i] < 0
						) {
					System.out.println("|  " + i + seisEspacios + "  " + array[i] + seisEspacios);									
				} else if (
						(array[i] >= 100 &&
						array[i] < 1000) ||
						array[i] < -10
						) {
					System.out.println("|  " + i + seisEspacios + "  " + array[i] + cincoEspacios);									
				} else {
					System.out.println("|  " + i + sieteEspacios + "  " + array[i] + sieteEspacios);									
				}
			} else {
				System.out.println("|  " + i + sieteEspacios + "  " + array[i] + sieteEspacios);									
			}
		}
		System.out.println("+==========+==========+");
		
	}
	
	public static void displayArray(char[] array) {
		System.out.println("Aqui puedes ver tu array :");
		for (int i = 0; i < array.length; i++) {
			System.out.print(array[i] + " - ");
		}
	}

	public static int introducirJuego(Scanner scan) {
		int creditos = 0;
		System.out.println("******************************");
		System.out.println("Howdy !");
		System.out.println("How much do you want to loose ?");
		try {
			creditos = scan.nextInt();			
		} catch (InstantiationError e) {
			System.out.println("I don't think this is reasonnable. Be more serious please.");
			e.printStackTrace();
		}

		return creditos;
	}
}
