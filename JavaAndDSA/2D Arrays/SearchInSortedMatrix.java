public class SearchInSortedMatrix {

    public static boolean search(int matrix[][], int target) {
        
        // staircase search - O(n+m)
        
        //from top-right
        // int row = 0, col = matrix[0].length-1;

        // while (row < matrix.length && col >= 0) {
        //    if(matrix[row][col] == target) {
        //        System.out.println("Target found at: (" + row + "," + col + ")");
        //        return true;
        //    } else if (target < matrix[row][col]) {
        //        col--;
        //    } else {
        //        row++;
        //    }
        // }
        // System.out.println("Target not found.");
        // return false;

        //from bottom-left
        int col = 0, row = matrix.length-1;

        while (row >= 0 && col < matrix[0].length) {
            if (matrix[row][col] == target) {
                System.out.println("Target found at: (" + row + "," + col + ")");
                return true;
            } else if (target > matrix[row][col]) {
                col++;;
            } else {
                row--;
            }
        }
        System.out.println("Target not found.");
        return false;
    }

    public static void main(String[] args) {
        int matrix [][] = {{10,20,30,40},
                           {15,25,35,45},
                           {27,29,37,48},
                           {32,33,39,50}};

        search(matrix, 29);
    }
}




// import java.util.Arrays;

// public class SearchInSortedMatrix {

//     public static int[] search(int matrix[][], int target) {
//         for(int i=0; i<matrix.length; i++){
//             for(int j=0; j<matrix[0].length; j++) {
//                 if (matrix[i][j] == target) {
//                     return new int[] {i,j};
//                 }
//             }
//         }
//         return new int[] {};
//     }
//     public static void main(String[] args) {
//         int matrix [][] = {{10,20,30,40},
//                            {15,25,35,45},
//                            {27,29,37,48},
//                            {32,33,39,50}};

//         System.out.println("Found at: " + Arrays.toString(search(matrix, 29)));
//     }
// }
