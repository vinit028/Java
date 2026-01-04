// public class Palindrome {

//     public static int palind(int n){
//         int rev = 0;
//         while (n > 0) {
//             int ld = n % 10;
//             rev = rev * 10 + ld;
//             n /= 10;
//         }
//         return rev;
//     }

//     public static void check(int n , int r){
//         if (n == r) {
//             System.out.println("Palindrome");
//         } else {                
//             System.out.println("Not Palindrome");
//         }
//     }

//     public static void main(String[] args) {
//         int num = 12321;
//         int rev = palind(num);
//         check(num, rev);
//     }
// }
