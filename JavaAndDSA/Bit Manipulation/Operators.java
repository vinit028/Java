public class Operators {
    public static void main(String[] args) {
        System.out.println(5 & 6);  //bitwise AND
        System.out.println(5 | 6);  //bitwise OR
        System.out.println(5 ^ 6);  //bitwise XOR
        System.out.println(~5);     //One's Complement
        System.out.println(5 << 2); //Binary left shift -> a<<b = a*2^b
        System.out.println(6 >> 1); //Binary right shift -> a>>b = a/2^b
    }
}