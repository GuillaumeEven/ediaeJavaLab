package net.evendev.ediae.exercices;

import java.util.ArrayList;
import java.util.Scanner;

import net.evendev.ediae.utils.Menu;


public class PhoneBookMain {

	public static void main(String[] args, Scanner scan) {
		
		// Instanciate the phone book controller
		PhoneBookController phoneBook = new PhoneBookController();
		
		System.out.println("========================================");
		System.out.println("Welcome to the phone book manager !");
		System.out.println("========================================");
		System.out.println("What do you want to do ?");

		// generate e menu
		ArrayList<String> menuEntries = new ArrayList<String>();
		
		menuEntries.add("Read the whole phone book");
		menuEntries.add("Add a new contact");
		menuEntries.add("Search a specific contact");
		menuEntries.add("Quit the phone contact manager programm");
		Menu phoneBookMenu = new Menu(menuEntries, scan);
		int choice = phoneBookMenu.askForChoice();
		
		
		while (choice != menuEntries.size()-1) {
			switch (choice) {
			case 0: {
				phoneBook.displayPhonebook();
				break;
			}
			case 1: {
				System.out.println("Please enter the name of the contact:");
				String name = scan.nextLine();
				System.out.println("Please enter the number of the contact:");
				String number = scan.nextLine();
				//TODO add a rule to strict phone number
				phoneBook.addContact(name, number);
				break;
			}
			case 2: {
				System.out.println("Please enter the name of the reached contact:");
				String name = scan.nextLine();
				phoneBook.findContact(name);
				break;
			}
			default:
				throw new IllegalArgumentException("Unexpected value: " + choice);
			}
			choice = phoneBookMenu.askForChoice();

		}
	}
}

