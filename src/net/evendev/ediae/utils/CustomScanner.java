package net.evendev.ediae.utils;

import java.util.Scanner;

public class CustomScanner {
	
	public static int leeNumero() {
		Scanner scan = new Scanner(System.in);
		System.out.println("Introduce un numero");
		int num = scan.nextInt();
		scan.close();
		return num;
	}

}
