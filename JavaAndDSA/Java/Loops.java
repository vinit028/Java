import java.util.*;

public class Loops {
    public static void main(String[] args) {

//_______________ while loop

        // int counter = 1;
        // while (counter <= 10) {
        //     System.out.println("hi");
        //     counter++;
        // }

        // int num = 1;
        // while (num<=10) {
        //     System.out.print(num++ + " ");
        // }

        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter a number: ");
        // int num = sc.nextInt();
        // int start = 1;
        // while (start <= num) {
        //     System.out.print(start++ + " ");
        // }

        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter a number: ");
        // int num = sc.nextInt();
        // int start = 1;
        // int sum = 0;
        // while (start <= num) {
        //     sum += start;  // sum = sum + start
        //     start ++;
        // }
        // System.out.println("Sum is: " + sum);

//_______________ for loops

        // for(int i=1;i<=10;i++){
        //     System.out.println("hello world");
        // }

        // int n = 12345;
        // for(int i=0; i<=4; i++){
        // int l = n%10;
        // n = n/10;
        // System.out.print(l);
        // }

//_______________do while

        // int counter = 1;
        // do{
        //     System.out.println("hi");
        //     counter++;
        // } while(counter <= 10);

        // for(int i=1; i<=5; i++){
        //     if(i==3){
        //         break;
        //     }
        //     System.out.println(i);
        // }

        // Scanner sc = new Scanner(System.in);
        // do{
        //     System.out.print("Enter number: ");
        //     int num = sc.nextInt();
        //     if(num%10 == 0){
        //         break;
        //     }
        //     System.out.println(num);
        // } while(true);

        // for(int i=1; i<=5; i++){
        //     if(i==3){
        //         continue;
        //     }
        //     System.out.println(i);
        // }

        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter number: ");
        // int num = sc.nextInt();
        // for(int i=1; i<=num; i++){
        //     if(i%10 == 0){
        //         continue;
        //     }
        //     System.out.print(i + " ");
        // }

        Scanner sc = new Scanner(System.in);
        do{
            System.out.print("Enter a number: ");
            int num = sc.nextInt();
            if (num%10 ==0) {
                continue;
            }
            System.out.println(num);
        } while(true);
        
    }
}
