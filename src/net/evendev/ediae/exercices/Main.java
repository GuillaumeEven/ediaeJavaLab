package net.evendev.ediae.exercices;

import java.util.ArrayList;
import java.util.Scanner;

import net.evendev.ediae.utils.Menu;

public class Main {

	public static void main(String[] args, Scanner scan) {
		
//		Scanner scan = new Scanner(System.in);
		
		// Create a menu to select one of the different exercices
		ArrayList<String> mainEntries = new ArrayList<String>();
		mainEntries.add("Count the number of words in a text");
		mainEntries.add("Experiment the phone book programm");
		mainEntries.add("Sort a list of numbers");
		mainEntries.add("Count the number of occurrencies of words in a text");
		mainEntries.add("Experiment the inventory programm");
		mainEntries.add("Back to previous");
		Menu mainMenu = new Menu(mainEntries, scan);
		int mainChoice = mainMenu.askForChoice();
		System.out.println("");
		
		while (mainChoice != mainEntries.size()-1) {
			switch(mainChoice) {
			case 0:
				WordCountMain.main(args, scan);
				break;
			case 1:
				PhoneBookMain.main(args, scan);
				break;
			case 2:
				NumberSorterMain.main(args, scan);
				break;
			case 3:
				WordOccurenciesCounter.main(args, scan);
				break;
			case 4:
				InventoryMain.main(args, scan);
				break;
			default:
			}
			mainChoice = mainMenu.askForChoice();
		}

		

		// ask if go on or not
		
//		System.out.println("Good bye !");
//		scan.close();

	}

}
