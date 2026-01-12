package net.evendev.ediae.exercices;

import java.util.Scanner;

public class WordCountMain {

	public static void main(String[] args, Scanner scan) {
		System.out.println("Here you can count the number of words");
		
		String textToCount;
		
		System.out.println("Enter your text here:");
		textToCount = scan.nextLine();
		System.out.println("You text is:");
		String[]splittedText = textToCount.split(" ");
		System.out.println("Number of words in your text:");
		System.out.println(splittedText.length);
	}

}
