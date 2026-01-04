import java.util.*;
public class Conditional_Stmt {
    public static void main(String[] args) {
    
//_______________if-else__________
        // int age = 20;
        // if(age >= 18){
        //     System.out.println("Eligible for voting");
        // }
        // else{
        //     System.out.println("Not eligible");
        // }

        //  int a = 12;
        //  int b = 12;
        //  if (a>b) {
        //     System.out.println("a is largest");
        //  }
        //  else {
        //     System.out.println("b is largest");
        //  }

        // Scanner sc = new Scanner(System.in);
        // int num = sc.nextInt();
        // if (num%2 == 0) {
        //     System.out.println("even");
        // } else {
        //     System.out.println("odd");
        // }

//_____________if-else if-else______
        // int age = 15;
        // if (age >= 18) {
        //     System.out.println("Adult");
        // } else if(age >= 13 && age <= 18) {
        //     System.out.println("Teen");
        // } else{
        //     System.out.println("Child");
        // }

        // Scanner sc = new Scanner(System.in);
        // int Salary = sc.nextInt();
        // if (Salary < 500000) {
        //     System.out.println("No tax");
        // } else if(Salary >= 500000 && Salary <1000000){
        //     System.out.println("Tax = " + Salary * 0.2);
        // } else{
        //     System.out.println("Tax = " + Salary * 0.3);
        // }

        // Scanner sc = new Scanner(System.in);
        // int a = sc.nextInt();
        // int b = sc.nextInt();
        // int c = sc.nextInt();
        // if(a>b && a>c){
        //     System.out.println("a is largest");
        // } else if(b>c){
        //     System.out.println("b is largest");
        // } else{
        //     System.out.println("c is largest");
        // }

//___________ternary operator_______
        // int num = 3;
        // String type = ((num%2) == 0) ? "even":"odd";
        // System.out.println(type);

        // Scanner sc = new Scanner(System.in);
        // int marks = sc.nextInt();
        // String result = marks >= 33 ? "pass":"fail";
        // System.out.println(result);

//______________Switch statements____________
        // int num = 3;
        // switch(num){
        //     case 1: System.out.println("samosa");
        //     break;
        //     case 2: System.out.println("burger");
        //     break;
        //     case 3: System.err.println("milk shake");
        //     break;
        //     default: System.out.println("it's a dream");
        // }

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a day: ");
        int day = sc.nextInt();
        switch(day){
            case 1: System.out.println("Sunday");
            break;
            case 2: System.out.println("Monday");
            break;
            case 3: System.out.println("Tuesday");
            break;
            case 4: System.out.println("Wednesday");
            break;
            case 5: System.out.println("Thurday");
            break;
            case 6: System.out.println("Friday");
            break;
            case 7: System.out.println("Satday");
            break;
            default : System.out.println("Enter a valid day");
            break;
            }
    }
}
