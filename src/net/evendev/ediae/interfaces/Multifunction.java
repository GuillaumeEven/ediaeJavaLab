package net.evendev.ediae.interfaces;

public class Multifunction extends Printer implements IPrinter, IScanner{

	@Override
	public void scan() {
		System.out.println("Scanning");
	}
	
	

}
