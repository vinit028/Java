public class Bin_to_Dec {
    public static void main(String[] args) {
        int n = 10101;
        int pow = 0;
        int dec = 0;
        while(n > 0) {
            int l = n % 10;
            dec = dec + (l * (int)Math.pow(2, pow));
            pow++;
            n = n/10;
        }
        System.out.println(dec);
    }
}