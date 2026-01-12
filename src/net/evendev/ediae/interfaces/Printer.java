package net.evendev.ediae.interfaces;

public class Printer implements IPrinter {
	
	private int paperQuantity;
	private boolean hasToner;
	
	public Printer(int paperQuantity, int tonerQuantity, boolean hasToner) {
		this.paperQuantity = paperQuantity;
		this.hasToner = hasToner;
	}
	
	public Printer() {
		// default constructor
	}
	
	@Override
	public void print() {
		System.out.println("Printer status :");
		this.checkStatus();
		if (this.paperQuantity > 0) {
			if (this.hasToner) {
				System.out.println("Printing");							
			} else {
				this.complainForToner();
			}
		} else {
			this.complainForPaper();
		}
		
	}

	@Override
	public void complainForPaper() {
		if (!this.hasToner) {
			System.out.println("Out of paper");
		}
	}

	@Override
	public void chargePaper(int quantity) {
		this.paperQuantity += quantity;
		System.out.println("Paper charged");
	}
	
	@Override
	public void chargeToner(int quantity) {
		this.hasToner = true;
		System.out.println("Toner charged");
		this.checkStatus();
	}
	
	public void complainForToner() {
		System.out.println("Toner needed");
	}
	
	public void checkStatus() {
		System.out.println("Paper quantity: " + this.paperQuantity);
		System.out.println("Toner present: " + (this.hasToner ? "Yes" : "No"));;
	}

	
	

}
