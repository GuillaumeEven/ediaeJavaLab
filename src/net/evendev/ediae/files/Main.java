package net.evendev.ediae.files;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		// Exercice 1
		
		System.out.println("++++++++++");
		System.out.println("Exercice 1");
		System.out.println("++++++++++");
		Path rutaArchivo = Paths.get("archivo_nio.txt");

        try {
            Files.write(rutaArchivo, "Hola, este es mi primer archivo en Java\n".getBytes());
            System.out.println("Archivo creado y escrito.");
        } catch (IOException e) {
            System.out.println("Error al crear o escribir en el archivo.");
            e.printStackTrace();
        }

        // Exercice 2
		System.out.println("++++++++++");
		System.out.println("Exercice 2");
		System.out.println("++++++++++");
        try {
            String contenido = Files.readString(rutaArchivo);
            System.out.println("Contenido del archivo:");
            System.out.println(contenido);
        } catch (IOException e) {
            System.out.println("Error al leer el archivo.");
            e.printStackTrace();
        }
		
        
        // Exercice 3
		System.out.println("++++++++++");
		System.out.println("Exercice 3");
		System.out.println("++++++++++");        
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("datos_1.txt"))) {
            writer.write("Esta es la primera línea.\n");
            writer.write("Y esta es la segunda línea.\n");
            System.out.println("Datos escritos con BufferedWriter.");
        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo.");
            e.printStackTrace();
        }
        
        // create a new file       
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("datos_2.txt"))) {
            System.out.println("Second file created.");
        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo.");
            e.printStackTrace();
        }

        // copy each line in the second file
        try (BufferedReader reader = new BufferedReader(new FileReader("datos_1.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                addToSecondFile(line);
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo.");
            e.printStackTrace();
        }
        
        try (BufferedReader reader = new BufferedReader(new FileReader("datos_2.txt"))) {
            String line;
            System.out.println("Contenido del archivo:");
            while ((line = reader.readLine()) != null) {
            	System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo.");
            e.printStackTrace();
        }
        
        
        // Exercice 4
		System.out.println("++++++++++");
		System.out.println("Exercice 4");
		System.out.println("++++++++++");
		Path filePath = Paths.get("datos_2.txt");
		readAndCount(filePath);

        // Exercice 5
		System.out.println("++++++++++");
		System.out.println("Exercice 4");
		System.out.println("++++++++++");
		Path filePath1 = Paths.get("datos_2.txt");
		readAndCount(filePath1);
		
		/**
		 * Ejercicio 1: Crear y escribir en un archivo de texto
		 * Descripción:
		 * Crea un programa que genere un archivo llamado saludo.txt y escriba en él la frase: "Hola, este es mi primer archivo en Java".
		 * Ejercicio 2: Leer desde un archivo
		 * Descripción:
		 * Escribe un programa que lea el contenido del archivo saludo.txt creado en el ejercicio anterior y lo muestre en consola.
		 * Ejercicio 3: Leer y escribir usando BufferedReader y BufferedWriter
		 * Descripción:
		 * Lee desde un archivo datos.txt y escribe cada línea en un nuevo archivo copia_datos.txt.
		 * Ejercicio 4: Contar palabras en un archivo
		 * Descripción:
		 * Crea un programa que lea un archivo texto.txt y cuente cuántas palabras contiene.
		Ejercicio 5: Gestión de estudiantes en un archivo
			Descripción:
			Crea un programa que permita:
			Agregar estudiantes (nombre y nota) al archivo estudiantes.txt.
			Leer y mostrar la lista de estudiantes desde el archivo.
		 */

	}
	
    public static void addToSecondFile(String line) {
    	try (BufferedWriter writer = new BufferedWriter(new FileWriter("datos_2.txt", true))) {
    		writer.newLine();
            writer.write(line);
        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo.");
            e.printStackTrace();
        }
    }
    
    public static void readAndCount(Path file) {
        try {
            String contenido = Files.readString(file);
            readFile(file);
            int numberOfWords = contenido.split("\\s").length;
            System.out.println("This text has " + numberOfWords + " words");
        } catch (IOException e) {
            System.out.println("Error al leer el archivo.");
            e.printStackTrace();
        }
    }
    
    public static void readFile(Path path) {
        try {
            String contenido = Files.readString(path);
            System.out.println("File's content:");
            System.out.println(contenido);
        } catch (IOException e) {
            System.out.println("Error al leer el archivo.");
            e.printStackTrace();
        }
    }
    
    public Map<String, Double> createStudentData() {
    	Scanner scan = new Scanner(System.in);
    	Map<String, Double> result = new HashMap<>();
    	boolean go_on = true;
    	while (go_on == true) {
    		// ask for name and note
    		System.out.println("What's the student's name ?");
    		String name = scan.nextLine();
    		System.out.println("What's the student's note");
    		Double note = scan.nextDouble();
    		// fill the array to return
    		// ask if we go on or not
    	}
    	
    	// TODO Resolve this method
    	
    	
    	scan.close();
    	return result;
    }

}
