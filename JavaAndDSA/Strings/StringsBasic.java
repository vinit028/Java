import java.util.*;

public class StringsBasic {

    public static void letter(String str) {
        for(int i=0; i<str.length(); i++) {
            System.out.print(str.charAt(i) + " ");
        } 
    }

    public static void main(String[] args) {

        // strings are immutable

        // char arr[] = {'a','b','c','d'};
        // String str = "abcd";
        // String str2 = new String("xyz");

        // user input
        Scanner sc = new Scanner(System.in);
        String name;
        name = sc.nextLine();
        System.out.println(name);

        String fulName = "vinit soni";
        System.out.println(fulName.length());

        //concatenation
        String fName = "vinit";
        String lName = "soni";
        String fullName = fName + " " + lName;
        // System.out.println(fullName);
        // System.out.println(fullName.charAt(1));

        letter(fullName);
    }
}
