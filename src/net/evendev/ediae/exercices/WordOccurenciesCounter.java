package net.evendev.ediae.exercices;

import java.util.HashMap;
import java.util.Scanner;

public class WordOccurenciesCounter {

	public static void main(String[] args, Scanner scan) {
		
		System.out.println("Please enter any sentence:");
		String sentence = scan.nextLine();
		
		HashMap<String, Integer> wordsOccurencies = new HashMap<>();
		
		String[] splittedSentence = sentence.split(" ");
		
		for (String word : splittedSentence) {
			if (wordsOccurencies.get(word) == null) {
				wordsOccurencies.put(word, 1);
			} else {
//				int newValue = wordsOccurencies.get(word).valueOf(0);
				wordsOccurencies.replace(word, wordsOccurencies.get(word) + 1);
			}
		}
		
		// Print keys and values
		for (String i : wordsOccurencies.keySet()) {
		  System.out.println("key: " + i + " value: " + wordsOccurencies.get(i));
		}

	}

}
