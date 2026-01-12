package net.evendev.ediae.exercices;

import java.util.ArrayList;
import java.util.Scanner;

import net.evendev.ediae.utils.Menu;

public class InventoryMain {

	public static void main(String[] args, Scanner scan) {
		System.out.println("*************************");
		System.out.println("Wellcome to the greatiest inventory software in the world !");
		System.out.println("*************************");

		// Instanciate a new inventory
		
		Inventory inventory = new Inventory(scan);
		
		// Generate a menu:
		// - create a false list of products
		// - Add a new product
		// - Change a product quantity
		// - See the whole inventory
		// - Remove a product
		
		ArrayList<String> menuEntries = new ArrayList<String>();
		
		menuEntries.add("See the whole inventory");
		menuEntries.add("Add a product");
		menuEntries.add("Create a false list of products");
		menuEntries.add("Quit this programm");
		
		Menu inventoryMenu = new Menu(menuEntries, scan);
		int choice = inventoryMenu.askForChoice();
		
		while (choice != menuEntries.size()-1) {
			switch (choice) {
			case 0: {
				// TODO no data displayed
				System.out.println(inventory.toString());
				break;
			}
			case 1: {
				inventory.addProduct();
				break;
			}
			case 2: {
				inventory.falseList();
				break;
			}
			default:
				throw new IllegalArgumentException("Unexpected value: " + choice);
			}
			choice = inventoryMenu.askForChoice();

		}
		
	}
}
