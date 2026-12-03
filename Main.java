package Guthup;
public class Main {
    public static void main(String[] args) {
        System.out.println("--- Q1: BankAccount ---");
        BankAccount acc = new BankAccount("AC100", "Alice", 500.0);
        acc.deposit(200.0);
        acc.withdraw(150.0);
        acc.withdraw(1000.0); 
        acc.printDetails();

        System.out.println("\n--- Q2: Rectangle ---");
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(4.0);
        Rectangle r3 = new Rectangle(3.0, 5.0);
        r3.scale(2.0);
        r3.scale(1.5, 0.5);
        System.out.println("r1 area: " + r1.area() + ", perimeter: " + r1.perimeter());
        System.out.println("r2 area: " + r2.area() + ", perimeter: " + r2.perimeter());
        System.out.println("r3 area: " + r3.area() + ", perimeter: " + r3.perimeter());

        System.out.println("\n--- Q3: Student ---");
        Student s = new Student("Bob", 20, 14.5);
        System.out.println("Student: " + s.getName() + ", Passing: " + s.isPassing());
        try {
            s.setGrade(25.0); 
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage() + " | Kept grade: " + s.getGrade());
        }

        System.out.println("\n--- Q4: Employee Hierarchy ---");
        Employee emp = new Employee("Carol", 1000.0);
        Manager mgr = new Manager("Dave", 1500.0, 400.0);
        Intern intern = new Intern("Eve", 800.0);
        emp.describe();
        mgr.describe();
        intern.describe();

        System.out.println("\n--- Q5: Shapes ---");
        Shape[] shapes = {
            new Circle(3.0),
            new Square(6.0),
            new Triangle(10.0, 4.0)
        };
        Shape biggest = Shape.largest(shapes);
        System.out.println("Largest shape: " + biggest.name() + " with area: " + biggest.area());
    }
}

class BankAccount {
    private String accountNumber;
    private String ownerName;
    private double balance;

    public BankAccount(String accountNumber, String ownerName, double balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Insufficient funds");
        }
    }

    public void printDetails() {
        System.out.println("Account: " + accountNumber + " | Owner: " + ownerName + " | Balance: " + balance);
    }
}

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

class Student {
    private String name;
    private int age;
    private double grade;

    public Student(String name, int age, double grade) {
        setName(name);
        setAge(age);
        setGrade(grade);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be null or blank.");
        }
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age < 5 || age > 100) {
            throw new IllegalArgumentException("Age must be between 5 and 100.");
        }
        this.age = age;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        if (grade < 0 || grade > 20) {
            throw new IllegalArgumentException("Grade must be between 0 and 20.");
        }
        this.grade = grade;
    }

    public boolean isPassing() {
        return grade >= 10.0;
    }
}

class Employee {
    protected String name;
    protected double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double monthlyPay() {
        return baseSalary;
    }

    public void describe() {
        System.out.println(name + ": " + monthlyPay());
    }
}

class Manager extends Employee {
    private double bonus;

    public Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }

    @Override
    public double monthlyPay() {
        return super.monthlyPay() + bonus;
    }
}

class Intern extends Employee {
    public Intern(String name, double baseSalary) {
        super(name, baseSalary);
    }

    @Override
    public double monthlyPay() {
        return baseSalary / 2.0;
    }
}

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