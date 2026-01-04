public class BinToDec {
    
    public static void bintodec(int n){
        int pow = 0;
        int dec = 0;

        while (n > 0) {
            int last = n % 10;
            dec = dec + (last * (int)Math.pow(2, pow));
            pow++;
            n /= 10;
        }
        System.out.println("Decimal = " + dec);
    }

    public static void main(String[] args) {
        bintodec(111);
    }
}
