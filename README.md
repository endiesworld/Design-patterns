# OO Basics

```Java

/**
 * AnimalShowcase.java
 * Demonstrates an abstract class (Animal) with two concrete implementations (Dog and Cat).
 */

// --- 1. Abstract Class Definition ---
abstract class Animal {
    // Fields common to all animals
    protected String name;
    protected int age;

    /**
     * Constructor for the Animal class.
     * @param name The name of the animal.
     * @param age The age of the animal in years.
     */
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /**
     * Abstract method. Subclasses MUST implement this method
     * to define the specific sound the animal makes.
     */
    public abstract void makeSound();

    /**
     * Concrete method. Provides common behavior for all animals
     * to display their basic information.
     */
    public void displayInfo() {
        System.out.println("--- " + this.getClass().getSimpleName() + " Info ---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age + " years old");
    }
}

// --- 2. Concrete Implementation: Dog ---
class Dog extends Animal {

    /**
     * Constructor calls the parent (Animal) constructor.
     * @param name The name of the dog.
     * @param age The age of the dog.
     */
    public Dog(String name, int age) {
        super(name, age);
    }

    /**
     * Implementation of the abstract makeSound method.
     */
    @Override
    public void makeSound() {
        System.out.println(name + " says: Woof! Woof!");
    }

    // Example of a Dog-specific method
    public void fetch() {
        System.out.println(name + " is happily fetching a ball!");
    }
}

// --- 3. Concrete Implementation: Cat ---
class Cat extends Animal {

    /**
     * Constructor calls the parent (Animal) constructor.
     * @param name The name of the cat.
     * @param age The age of the cat.
     */
    public Cat(String name, int age) {
        super(name, age);
    }

    /**
     * Implementation of the abstract makeSound method.
     */
    @Override
    public void makeSound() {
        System.out.println(name + " says: Meeeow! Purrrrr.");
    }

    // Example of a Cat-specific method
    public void scratchPost() {
        System.out.println(name + " is sharpening claws on the scratch post.");
    }
}

// --- 4. Driver Class to Demonstrate Usage ---
public class AnimalShowcase {
    public static void main(String[] args) {
        // Create instances of the concrete classes
        Animal doggo = new Dog("Buddy", 3);
        Animal kitty = new Cat("Whiskers", 5);

        // Demonstrate the Dog object
        System.out.println("--- Demonstration Start ---");
        doggo.displayInfo(); // Uses concrete method from Animal
        doggo.makeSound();   // Uses overridden abstract method from Dog
        // Casting is required to access Dog-specific methods
        ((Dog) doggo).fetch();
        System.out.println("\n");

        // Demonstrate the Cat object
        kitty.displayInfo(); // Uses concrete method from Animal
        kitty.makeSound();   // Uses overridden abstract method from Cat
        // Casting is required to access Cat-specific methods
        ((Cat) kitty).scratchPost();
        System.out.println("--- Demonstration End ---");
    }
}



```

## Inheritance  (The Structural Foundation)

Inheritance is the mechanism where one class acquires the properties and behaviors (fields and methods) of another class. It promotes code reuse and defines a hierarchy ("is-a" relationship).

## Abstraction (The Contract)

Abstraction is the concept of showing only the essential information to the user and hiding the unnecessary implementation details. It defines a contract for subclasses.
You can achieve abstraction using abstract classes and interfaces. Then you can create concrete classes that implement the abstract methods.
You can't instantiate an abstract class directly(Hiding), but you can create objects of its subclasses. This enforces a common interface for all subclasses.
You can create abstract classes using the `abstract` keyword. Abstract classes can have both abstract methods (without implementation) and concrete methods (with implementation).
Abstract methods are declared without a body and must be implemented by subclasses.

## Polymorphism (The Behavior)

Polymorphism means "many forms." It allows you to treat objects of different classes that share a common supertype as if they were the supertype, while retaining the correct, specialized behavior.
```Java
Animal doggo = new Dog("Buddy", 3);
doggo.makeSound(); // Outputs: Woof!`
```

**Note:** Java figures out at runtime that even though doggo is an Animal reference, the underlying object is a Dog, so it executes the Dog's specific makeSound() method ("Woof! Woof!"). The single method signature (makeSound()) has many forms.

## Encapsulation (The Data Control)

Encapsulation is the practice of bundling the data (fields) and the methods that operate on that data into a single unit (the class). The main goal is to control access to the data, protecting it from unintended external modification.
You can achieve encapsulation by using access modifiers (private, protected, public) to restrict access to the class's fields and methods. Typically, fields are marked as private, and public getter and setter methods are provided to access and modify the fields.
