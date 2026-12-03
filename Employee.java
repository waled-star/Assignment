package Guthup;
//Static field: Belongs to the class itself; only one shared copy exists across all objects of that class.
//Instance field: Belongs to each individual object; each instance has its own separate copy.
//In a constructor (super(...)): Calls the parent class's constructor to initialize inherited fields (must be the first statement in the subclass constructor). Example: super(name, baseSalary); inside Manager
//In a method (super.methodName()): Calls the parent class's version of a method or accesses a parent member. Example: super.monthlyPay() inside Manager to get the base pay before adding bonus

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
//Why @Override is useful: It tells the compiler to verify that the method actually overrides a superclass method with a matching signature, catching typos or wrong parameter types at compile time.