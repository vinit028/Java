public class Product {
    public static int product(int a, int b){
        int pro = a*b;
        return pro;
    }

    public static void main(String[] args) {
        int a = 3;
        int b = 5;
        int ans = product(a, b);
        System.out.println("a * b = " + ans);
    }
}