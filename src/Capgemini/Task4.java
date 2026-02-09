package Capgemini;
import java.util.*;
class Shape{
	double area() {
		return 0;
	}
}
class Circle extends Shape{
	double radius;
	Circle(double radius){
		this.radius=radius;
	}
	double area() {
		return Math.PI*radius*radius;
	}
}
class Rectangle extends Shape {
    double length;
    double width;
    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
    double area() {
        return length * width;
    }
}
public class Task4 {
	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		double radius=sc.nextDouble();
		Circle c=new Circle(radius);
		System.out.println(c.area());

        double length = sc.nextDouble();
        double width = sc.nextDouble();
        Rectangle r = new Rectangle(length, width);
        System.out.println(r.area());
	}
}
/*Problem Statement: Hierarchical Inheritance – Shape
Design and implement a program using hierarchical inheritance to calculate the area of different shapes.
Base Class: Shape
The class should contain:
A method named area(), which will be overridden by child classes.
You may optionally include common attributes or methods if needed.
Derived Classes:
1. Circle (inherits from Shape)
Data member:
radius
Override the area() method to compute and return the area of a circle using the formula:
Area = π × radius²
2. Rectangle (inherits from Shape)
Data members:
length, width
Override the area() method to compute and return the area of a rectangle using the formula:
Area = length × width
Requirements:
Create objects of Circle and Rectangle.
Take necessary inputs (radius, length, width).
Call the area() method for each object and display the computed area.
Demonstrate how hierarchical inheritance works through this scenario.*/