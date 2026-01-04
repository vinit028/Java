import java.util.*;

public class Sum {

    public static int add(int num1, int num2){ //parameters or formal parameters
        int sum = num1 + num2;
        return sum;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of a: ");
        int a = sc.nextInt();
        System.out.print("Enter value of b: ");
        int b = sc.nextInt();
        int sum = add(a, b); //arguments or actual parameters 
        System.out.println("Sum = " + sum);
    }
}