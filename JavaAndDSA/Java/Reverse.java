public class Reverse {
    public static void main(String[] args) {
        int n = 12345;

        for(int i=1; i<=5; i++){
        int l = n%10;
        n = n/10;
        System.out.print(l);
        }

        // while(n>0){
        // int l = n%10;
        // n = n/10;
        // System.out.print(l);
        // }

    //     int rev = 0;
    //     while(n>0){
    //     int l = n%10;
    //     rev = (rev * 10) + l;
    //     n /= 10;
    //     }
    // System.out.println(rev);
    }
}
