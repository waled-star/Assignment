package Guthup;
//Method Overloading: Defining multiple methods with the same name in the same class (or inheritance hierarchy) with different parameter lists. Resolved at compile time.
//Method Overriding: Redefining a superclass method in a subclass with the same name, parameters, and compatible return type. Resolved at runtime based on the actual object type.
class Shape {
    public double area() {
        return 0.0;
    }

    public String name() {
        return "Shape";
    }

    public static Shape largest(Shape[] shapes) {
        if (shapes == null || shapes.length == 0) {
            return null;
        }
        Shape maxShape = shapes[0];
        for (int i = 1; i < shapes.length; i++) {
            if (shapes[i] != null && shapes[i].area() > maxShape.area()) {
                maxShape = shapes[i];
            }
        }
        return maxShape;
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public String name() {
        return "Circle";
    }
}

class Square extends Shape {
    private double side;

    public Square(double side) {
        this.side = side;
    }

    @Override
    public double area() {
        return side * side;
    }

    @Override
    public String name() {
        return "Square";
    }
}

class Triangle extends Shape {
    private double base;
    private double height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public double area() {
        return 0.5 * base * height;
    }

    @Override
    public String name() {
        return "Triangle";
    }
}
//Why largest works for future shape types: Because of polymorphism and dynamic dispatch—any new class that extends Shape and overrides area() can be placed into a Shape[] array and have its area() invoked dynamically without changing largest.