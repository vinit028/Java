public class Inheritance {
    public static void main(String[] args) {
        // Fish whale = new Fish();
        // whale.eat();

        // Dog dobby = new Dog();
        // dobby.eat();
        // dobby.legs = 4;
        // System.out.println(dobby.legs);

        // Bird sparrow = new Bird();
        // sparrow.eat();


    }
}

class Animal {
    String color;

    void eat() {
        System.out.println("eats");
    }

    void breathe() {
        System.out.println("breathes");
    }
}


//single level inheritance
// class Fish extends Animal { 
//     int fins;
    
//     void swim() {
//         System.out.println("swims in water");
//     }
// }


//multi level inheritance
// class Mammal extends Animal {
//     int legs;
// }

// class Dog extends Mammal {
//     String breed;
// }


//hierarchial inheritance
// class Mammal extends Animal {
//     void walk(){
//         System.out.println("walks");
//     }
// }

// class Bird extends Animal {
//     void fly() {
//         System.out.println("fly");
//     }
// }

// class Fish extends Animal {
//     void swim() {
//         System.out.println("swim");
//     }
// }


//hybrid inheritance
class Mammal extends Animal {
    void walk(){
        System.out.println("walks");
    }
}

class Dog extends Mammal {
    void bark() {
        System.out.println("barks");
    }
}

class Cat extends Mammal {
    void meow() {
        System.out.println("meows");
    }
}

class Human extends Mammal {
    void speak() {
        System.out.println("speaks");
    }
}

class Bird extends Animal {
    void fly() {
        System.out.println("fly");
    }
}

class Fish extends Animal {
    void swim() {
        System.out.println("swim");
    }
}