import java.util.*;

public class Array {
    public static void main(String[] args) {
        // int marks[] = new int[50];
        // int num[] = {1, 2, 3};
        // String fruits[] = {"apple", "mango", "orange"};

        int marks[] = new int[50];
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Marks: ");
        marks[0] = sc.nextInt();
        marks[1] = sc.nextInt();
        marks[2] = sc.nextInt();

        System.out.println("Phy: " + marks[0]);
        System.out.println("Chem: " + marks[1]);
        System.out.println("Math: " + marks[2]);

        int total = (marks[0] + marks[1] + marks[2]);
        System.out.println("Total marks = " + total);

        // marks.length
    }
}
