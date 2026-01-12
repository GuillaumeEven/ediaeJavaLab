package net.evendev.ediae;

import java.util.ArrayList;
import java.util.Scanner;

import net.evendev.ediae.utils.Menu;
import net.evendev.ediae.exercices.*;

public class Main {

	public static void main(String[] args) {
		
		System.out.println("Hello world");

		Scanner scan = new Scanner(System.in);
		
		// Create a menu to select one of the different exercices
		ArrayList<String> mainEntries = new ArrayList<String>();
		mainEntries.add("Explore the miscellaneous exercises completed");
		mainEntries.add("Experiment with the Munchkin application");
		mainEntries.add("Experiment with the Monopoly application");
		mainEntries.add("Quit this program");
		Menu mainMenu = new Menu(mainEntries, scan);
		int mainChoice = mainMenu.askForChoice();
		
		while (mainChoice != mainEntries.size()-1) {
			switch(mainChoice) {
			case 0:
				net.evendev.ediae.exercices.Main.main(args, scan);
				break;
			case 1:
				net.evendev.ediae.munchkin.Main.main(args, scan);
				break;
			case 2:
				// TODO fix monopoly app
				net.evendev.ediae.monopoly.Monopoly.main(args, scan);
				break;
			case 3:
				// TODO This call doesn't work
				System.out.println("Ciao");
				net.evendev.ediae.exercices.WordOccurenciesCounter.main(args, scan);
				break;
			default:
			}
			mainChoice = mainMenu.askForChoice();
		}


		// ask if go on or not
		
		System.out.println("Good bye !");
		scan.close();
		
	}
}
