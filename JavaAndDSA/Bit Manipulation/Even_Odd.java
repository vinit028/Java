public class Even_Odd {

    public static void evenodd(int n) {
        int bitmask = 1;
        if((n & bitmask) == 1) {
            System.out.println("Odd");
        } else {
            System.out.println("Even");
        }
    }
    public static void main(String[] args) {
        evenodd(3);
    }
}
