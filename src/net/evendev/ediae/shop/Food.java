package net.evendev.ediae.shop;

public class Food extends Product implements Sellable {

	public Food(String name, double basePrice) {
		super(name, basePrice);
	}
	
	@Override
	public double getFinalPrice() {
		return Math.round(this.applyTaxes());
	}

	@Override
	public double applyTaxes() {
		return Tax.setReduced(this.basePrice);
	}

	
	
}
