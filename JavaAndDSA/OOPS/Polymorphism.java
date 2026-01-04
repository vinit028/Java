// public class Polymorphism {
//     public static void main(String[] args) {
//         Calculator calc = new Calculator();
//         System.out.println(calc.sum(1,2));
//         System.out.println(calc.sum(1,2,3));
//         System.out.println(calc.sum((float)1.5,(float)2.3));

//         Deer d1 = new Deer();
//         d1.eats();
//     }
// }

// class Calculator {
//     int sum(int a, int b) {
//         return a+b;
//     }

//     int sum(int a, int b, int c) {
//         return a+b+c;
//     }

//     float sum(float a, float b) {
//         return a+b;
//     }
// } // function overloading - compile time


// class Animal {
//     void eats() {
//         System.out.println("eats everyting");
//     }
// }

// class Deer extends Animal {
//     void eats() {
//         System.out.println("eats grass");
//     }
// }