public class PowerOf2 {

    public static void power(int n) {
        if ((n & (n-1)) == 0) {
            System.out.println("Yes, Power of 2");
        } else {
            System.out.println("No");
        }
    }

    public static void main(String[] args) {
        power(16);
    }
}
