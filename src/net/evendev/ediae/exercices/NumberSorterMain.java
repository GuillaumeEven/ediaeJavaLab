package net.evendev.ediae.exercices;

import java.util.Scanner;
import java.util.TreeSet;

public class NumberSorterMain {

	public static void main(String[] args, Scanner scan) {
		
		// ask for a list of numbers
		
		TreeSet<Integer> sortedNumbers = new TreeSet<>();
		boolean validInput = false;
		while (!validInput) {
			System.out.println("Please enter a list of numbers, separated por ','");
			String strList = scan.nextLine();
            try {
            	String[] splittedStr = strList.split(",");
            	for (String strChar:splittedStr) {
            		int number = Integer.parseInt(strChar);
            		sortedNumbers.add(number);
            	}
            	validInput = true;
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid list of numbers!");
            }
        }
		
		System.out.println("Your list sorted :");
		for (int n : sortedNumbers) {
			System.out.println(n);
		}
		
		System.out.println("And the reverse:");
		for (int i : sortedNumbers.reversed()) {
			System.out.println(i);
		}


		
		
		
		
		// convert string into int[]
		

	}

}
