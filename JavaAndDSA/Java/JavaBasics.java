import java.util.*;

public class JavaBasics {
    public static void main(String[] args) {
        // System.out.print("Hello World");

        // System.out.println("Hello World");
        // System.out.println("Hello World");
        // System.out.println("Hello World");

        // System.out.print("Hello World\n");
        // System.out.print("Hello World\n");
        // System.out.print("Hello World\n");

        // System.out.print("Hello \n World");

//______________VARIABLES____________

        // int a = 10;
        // int b = 5;
        // System.out.println(a);
        // System.out.println(b);

        // String name = "Vinit";
        // System.out.println(name);

        // int a = 5;
        // int b = a;
        // System.out.println(a);
        // System.out.println(b);

//____________DATA TYPES_____________

        // byte a = 10;
        // System.out.println(a);

        // int num = 12;
        // System.out.println(num);

        // char b = 'a';
        // System.out.println(b);

        // boolean var = true;
        // System.out.println(var);

        // float price = 10;
        // System.out.println(price);

        // long
        // double
        // short
//_________________________________________________

        // int a = 10;
        // int b = 5;
        // int sum = a + b;
        // System.out.println(sum);

//____________USER INPUT_______________

        // Scanner sc = new Scanner(System.in);
        // String input = sc.next();
        // System.out.println(input);

        // String input = sc.nextLine();
        // System.out.println(input);

        // int num = sc.nextInt();
        // System.out.println(num);

        // float price = sc.nextFloat();
        // System.out.println(price);

        // double price = sc.nextDouble();
        // System.out.println(price);

        // boolean var = sc.nextBoolean();
        // System.out.println(var);

        // long num = sc.nextLong();
        // System.out.println(num);

        // Scanner sc = new Scanner(System.in);
        // int a = sc.nextInt();
        // int b = sc.nextInt();
        // int sum = a+b;
        // System.out.println(sum);

        Scanner sc = new Scanner(System.in);
        float r = sc.nextInt();
        float area = 3.14f * r * r;
        System.out.println(area);

//________TYPE CASTING_________narrowing/explicit conversion
        // float a = 25.12f;
        // int b = (int) a;
        // System.out.println(b);

        // char ch = 'a';
        // int num = ch;
        // System.out.println(num);

        // char a = 'a'; //97
        // char b = 'b'; //98
        // System.out.println(b-a);
        
        // byte b = 5;
        // byte a = (byte) (b * 2);
        // System.out.println(a);
    }
}