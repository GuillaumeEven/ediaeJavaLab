package net.evendev.ediae.shop;

public class Electronic extends Product implements Sellable {

	public Electronic(String name, double basePrice) {
		super(name, basePrice);
	}
	
	public Electronic() {
		super();
	}

	@Override
	public double getFinalPrice() {
		return Math.round(this.applyTaxes());
//		return this.applyTaxes();
	}

	@Override
	public double applyTaxes() {
		return Tax.setHigh(this.basePrice);
	}
	
	public void showGuarantee() {
		System.out.println("Your " + this.name + " has a guarantee");
	}

}
