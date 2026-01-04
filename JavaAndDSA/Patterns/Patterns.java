
public class Patterns {
    public static void main(String[] args) {
        
        //square
        // for(int i=1; i<=4; i++){
        //     System.out.println("* * * *");
        // }

        // int l = 1;
        // while (l <= 4) {
        //     System.out.println("* * * *");
        //     l++;
        // }


        //star pattern
        // for(int i=1; i<=5; i++){
        //     for(int j=1; j<=i; j++){
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }


        //inverted star pattern
        // for(int i=1; i<=5; i++){
        //     for(int j=5; j>=i; j--){
        //     // for(int j=1; j<=(n-i+1); j++){ (n=5)
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }

        //half pyramid pattern
        // for(int i=1; i<=4; i++){
        //     for(int j=1; j<=i; j++){
        //         System.out.print(j);
        //     }
        //     System.out.println();
        // }


        //character pattern
        int c = 65; //char ch = 'A';
        for(int i=1; i<=4; i++){
            for(int j=1; j<=i; j++){
                System.out.print((char)(c));
                c++; //ch++;
            }
            System.out.println();
        }
    }
}
