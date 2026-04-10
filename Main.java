class Animal {
    public void makeSound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Dog barks");
    }
}

public class Main{
    public static void main(String[] args) {
        Animal myAnimal = new Animal();
        myAnimal.makeSound(); // Output: Animal makes a sound

        Dog myDog = new Dog();
        myDog.makeSound();    // Output: Dog barks

        Animal polymorphicAnimal = new Dog();
        polymorphicAnimal.makeSound(); // Output: Dog barks (Runtime polymorphism in action)
    }
}