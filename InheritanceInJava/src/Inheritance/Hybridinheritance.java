package Inheritance;

class Animal {

    void eat() {
        System.out.println("This animal eats");
    }
}

class Dog extends Animal {

    void bark() {
        System.out.println("This dog barks");
    }
}

class CatAnimal extends Animal {

    void meow() {
        System.out.println("Cat can meow");
    }
}

class Puppy extends Dog {

    void weep() {
        System.out.println("Puppy weeps");
    }
}

public class Hybridinheritance {

    public static void main(String[] args) {

        Puppy p1 = new Puppy();

        p1.eat();
        p1.bark();
        p1.weep();

        CatAnimal c1 = new CatAnimal();

        c1.eat();
        c1.meow();
    }
}