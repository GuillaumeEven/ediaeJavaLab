package net.evendev.ediae.interfaces;


public class Circle extends GeometricFig implements IPrintable{
	
	private final double PI = Math.PI;
	private double radius;

	public Circle(double radius) {
		super(1);
		this.radius = radius;
	}

	public Circle() {
		super(1);
	}

	public double getRadius() {
		return radius;
	}

	public void setRadius(double radius) {
		this.radius = radius;
	}

	@Override
	public double perimeter() {
		return this.radius * PI * 2;
	}

	@Override
	public double area() {
		System.out.println("radius = " + Math.pow(radius, 2));
		System.out.println("Pi = " + PI);
		return PI * Math.pow(this.getRadius(),2);
	}

	@Override
	public void print() {
		System.out.println("Here is your circle: O");
		System.out.println("Its number of size: " + this.getSidesNumber());
		System.out.println("Its radius: " + this.radius);
		System.out.println("Its perimeter: " + this.perimeter());
		System.out.println("Its area: " + this.area());
	}	
}
