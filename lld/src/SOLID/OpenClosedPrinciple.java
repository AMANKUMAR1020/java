package SOLID;

abstract class Animal {
    abstract void makeSound();
}

class Dog extends Animal {
    @Override void makeSound() { System.out.println("Woof"); }
}

class Cat extends Animal {
    @Override void makeSound() { System.out.println("Meow"); }
}

class Cow extends Animal {
    @Override void makeSound() { System.out.println("Moo"); }
}

public class OpenClosedPrinciple{

    Animal[] animals = { new Dog(), new Cat(), new Cow() };

    public void start(){
        for(int i=0; i<animals.length; i++){
            animals[i].makeSound();
        }
    }
}