package net.evendev.ediae.veterinaria;

public class Main {

	public static void main(String[] args) {
		/**
		 * Crear un sistema simple para gestionar animales que 
		 * 		pueden tener diferentes comportamientos relacionados con la atención médica.
		 * 
		 *  - Interface Citable: 
		 *  		Define un método programarCita(String fecha, String hora) que retorna un boolean.
		 *  - Clase Abstracta Animal:
		 *  - Campos protegidos: nombre, especie.
		 *  - Método concreto dormir().
		 *  - Método abstracto emitirSonido() (String).
		 *  - Clase Concreta Perro: Hereda de Animal e implementa la interfaz Citable.
		 *  - Clase Concreta Gato: Hereda de Animal.
		 * 
		 *  -- Implementación con Estructuras de Control (Main):
		 * 
		 *  	- Crea un Array de tipo Animal llamado pacientes.
		 *  	- Usa un bucle for-each para iterar sobre el array.
		 *  	- Dentro del bucle, usa una condición if/else if con instanceof para:
		 * 		- Si es Perro, invoca programarCita().
		 *  	- Si es Gato, llama al método dormir().
		 *  	- Imprime el nombre del paciente y la acción realizada en cada iteración.
		 *  
		 */
		
		Animal[] patients = {
				new Dog("Tobby", "Cocker"),
				new Dog("Max", "Labrador"),
				new Cat("Felix", "Siamois"),
				new Cat("Tintin", "De goutiere")
		};
		
		for (Animal patient:patients) {
			if (patient instanceof Dog) {
				((Dog) patient).getAppointment("Monday", "5 p.m.");
			} else {
				patient.sleep();
			}
		}
	}

}
