package Guthup;
//A constructor is a special block of code invoked automatically with new to initialize an object's state.   Two key differences from an ordinary method:Name: A constructor must have the exact same name as the class, whereas an ordinary method can have any valid name.Return Type: A constructor has no return type (not even void), whereas an ordinary method must declare a return type or void.
class Rectangle {
    private double width;
    private double height;

    public Rectangle() {
        this(1.0, 1.0);
    }

    public Rectangle(double side) {
        this(side, side);
    }

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double area() {
        return width * height;
    }

    public double perimeter() {
        return 2 * (width + height);
    }

    public void scale(double factor) {
        this.width *= factor;
        this.height *= factor;
    }

    public void scale(double fx, double fy) {
        this.width *= fx;
        this.height *= fy;
    }
}