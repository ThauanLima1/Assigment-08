package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Square adapter = new SquareToCircle(new Circle(10));
        System.out.println("Area of Circle is: " + adapter.CalculateArea());
    }
}