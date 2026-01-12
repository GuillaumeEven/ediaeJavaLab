package net.evendev.ediae.exercices;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class PhoneBookController {

	// Constructor

	public PhoneBookController() {
		super();
	}

	// read all contacts
	public void displayPhonebook() {
	    String line;
	    try {
	    	BufferedReader reader = new BufferedReader(new FileReader("inOutFiles/phone_book.txt"));
			while ((line = reader.readLine()) != null) {
				String[] splittedLine = line.split(";");
				System.out.println("+++++++++++++++++++++");
				System.out.println("Name: " + splittedLine[0]);
				System.out.println("Number: " + splittedLine[1]);
				System.out.println("+++++++++++++++++++++");
			}
			reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	// write a new contact
	public void addContact(String name, String number) {
		try {
			BufferedWriter writer = new BufferedWriter(new FileWriter("inOutFiles/phone_book.txt", true));
			writer.write(name + ";" + number);
			writer.newLine();
			System.out.println("Contact added");
			writer.close();
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}


	// find a contact
	public void findContact(String name) {
		String line;
	    try {
	    	BufferedReader reader = new BufferedReader(new FileReader("inOutFiles/phone_book.txt"));
	    	boolean found = false;
			while ((line = reader.readLine()) != null) {
				String[] splittedLine = line.split(";");
				System.out.println(splittedLine[0]);
				if (splittedLine[0].equals(name)) {
					System.out.println("The number of " + name + ":");
					System.out.println(splittedLine[1]);
					found = true;
				}
			}
			if (!found) {
				System.out.println("Sorry, no such a contact");
			}
			reader.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
