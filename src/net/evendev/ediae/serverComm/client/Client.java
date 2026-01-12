package net.evendev.ediae.serverComm.client;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;


public class Client {
	
	
	public static void main(String[] args) {


		try {
			// 1 CONECTAR AL SERVIDOR
			Socket socket = new Socket("172.31.100.58", 5005);

			// 2 PREPARAMOS EL OBJETO ESCRITOR PARA ENVIAR TEXTO
			PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

			// 3 LEER EL MENSAJE DEL TECLADO
			BufferedReader mensajeTeclado = new BufferedReader(new InputStreamReader(System.in));
			System.out.println("Escribe tu mensaje");
			String mensaje = mensajeTeclado.readLine();

			// 4 ENVIAMOS EL MENSAJE AL SERVIDOR
			System.out.println();
			mensaje = cifrar(mensaje, 5);
			out.println(mensaje);

			// 5 CERRAR LA CONEXION
			socket.close();


		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();


		}
	}
// metodo para cifrar el mensaje
	
	public static String cifrar(String texto, int clave) {
		char[] arrayTexto = texto.toCharArray();
		String mensajeCifrado = "";
		
		for (char c:arrayTexto) {
			int numChar = (int) c;
			numChar += clave;
			char txtChar = (char) numChar;
			mensajeCifrado += txtChar;
		}
		
		return mensajeCifrado;
	}
}

