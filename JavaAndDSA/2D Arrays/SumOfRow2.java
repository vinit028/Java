public class SumOfRow2 {

    public static int sum(int arr[][]) {
        int sum = 0;
            for(int j=0; j<arr[0].length; j++) {
                if ( j<=arr.length) {
                    sum += arr[1][j];
                }
            }
        return sum;
    } 
    
    public static void main(String[] args) {
        int arr[][] = { {1,4,9},{11,4,3},{2,2,3} };
        System.out.println("Sum of row 2 = " + sum(arr));
    }
}