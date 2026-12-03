package Guthup;
//Encapsulation is bundling data (private fields) and methods (public getters/setters) inside a class while restricting direct access to internal state.   Data Protection: Validation rules in setters prevent invalid or corrupt values from being stored.   Maintainability: Internal implementation details can change without breaking external code that calls the class.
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
//Removing the setter makes name immutable after object creation, preventing accidental or unauthorized changes to a student's identity once created.