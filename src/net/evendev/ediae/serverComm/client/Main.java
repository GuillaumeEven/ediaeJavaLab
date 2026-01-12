package net.evendev.ediae.serverComm.client;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {

	public static void main(String[] args) {
		
		try {
			ServerSocket servSocket = new ServerSocket(5000);
			System.out.println("Server on");
			
			// receive connection
			
			Socket socket = servSocket.accept();
			
			BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
			
			String response = in.readLine();
			System.out.println(response);
			
			in.close();
			socket.close();
			servSocket.close();
			

	        try (BufferedWriter writer = new BufferedWriter(new FileWriter("received_msg.txt"))) {
	            writer.write(response);
	            System.out.println("Message saved in received_msg.txt");
	        } catch (IOException e) {
	            System.out.println("Error al escribir en el archivo.");
	            e.printStackTrace();
	        }
		} catch (Exception e) {
			System.out.println("Error creating socket server");
			e.printStackTrace();
		}
		

	}

	public static String descifrar(String texto, int clave) {
		char[] arrayTexto = texto.toCharArray();
		String mensajeCifrado = "";
		
		for (char c:arrayTexto) {
			int numChar = (int) c;
			numChar -= clave;
			char txtChar = (char) numChar;
			mensajeCifrado += txtChar;
		}
		
		return mensajeCifrado;
	}
}

