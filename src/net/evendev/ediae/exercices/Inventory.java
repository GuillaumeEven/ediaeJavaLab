package net.evendev.ediae.exercices;

import java.util.ArrayList;
import java.util.Scanner;

public class Inventory {

	private ArrayList<Product> products;
	private Scanner scan;
	
	public Inventory(Scanner scan) {
		this.products = new ArrayList<Product>();
		this.scan = scan;
	}

	public ArrayList<Product> getProducts() {
		return products;
	}

	public void setProducts(ArrayList<Product> products) {
		this.products = products;
	}

	@Override
	public String toString() {
		String content = "";
		for (Product product : this.products) {
			content += "------------\n";
			content += "Product: " + product.getName() + " Quantity: " + product.getQuantity() + "\n";
			content += "------------\n";
		}
		return content;
	}
	
	
	// Factice list
	public void falseList() {
		Product peaches = new Product("Peaches", 10);
		this.products.add(peaches);
		Product melocotton = new Product("melocotton", 20);
		this.products.add(melocotton);
		Product coffee = new Product("coffee", 15);
		this.products.add(coffee);
		Product paper = new Product("paper", 100);
		this.products.add(paper);
	}

	public void addProduct() {
		System.out.println("Enter the product name:");
		String name = scan.nextLine();
		System.out.println("Enter the quantity:");
		int quantity = scan.nextInt();
		Product product = new Product(name, quantity);
		this.products.add(product);
	}
	

}
