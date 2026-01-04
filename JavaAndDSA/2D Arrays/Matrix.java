import java.util.*;

public class Matrix {

    public static boolean search(int matrix[][], int element) {
        for(int i=0; i<matrix.length; i++) {
            for(int j=0; j<matrix[0].length; j++) {
                if (matrix[i][j] == element) {
                    System.out.print("Found at index (" + i + "," + j + ")");
                    return true;
                } 
            }
        }
        System.out.println("Element not found");
        return false;
    }

    public static void main(String[] args) {
        int matrix[][] = new int[3][3];
        int n = 3; // matrix.length
        int m = 3; // matrix[0].length

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter numbers: ");
        
        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        //output
        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        search(matrix, 5);
    }
}
