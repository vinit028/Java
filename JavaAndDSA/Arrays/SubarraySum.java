public class SubarraySum {

    // public static void sum(int arr[]) {
    //     int curSum = 0;
    //     int maxSum = Integer.MIN_VALUE;

    //     for (int i = 0; i < arr.length; i++) {
    //         for (int j = i; j < arr.length; j++) {
    //             curSum = 0;
    //             for (int k = i; k <= j; k++) {
    //                 curSum += arr[k];
    //             }
    //             System.out.println(curSum);
    //             if (maxSum < curSum) {
    //                 maxSum = curSum;
    //             }
    //         }
    //     }
    //     System.out.println("Total subarray sum = " + maxSum);
    // }


    public static void prefixsum(int arr[]) {
        int curSum = 0;
        int maxSum = Integer.MIN_VALUE;
        int prefix[] = new int[arr.length];  
        prefix[0] = arr[0];     // 1,-2,6,-1,3

        for (int i = 1; i < prefix.length; i++) {
            prefix[i] = prefix[i-1] + arr[i];
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                
                if (i == 0) {                // curSum = i == 0 ? prefix[j] : prefix[j] - prefix[i-1];
                    curSum = prefix[j];
                } else {
                    curSum = prefix[j] - prefix[i - 1];
                }

                if (maxSum < curSum) {
                    maxSum = curSum;
                }
            }
        }
        System.out.println("Total subarray sum = " + maxSum);
    }


    // public static void kadanes(int arr[]){
    //     int maxsum = Integer.MIN_VALUE;
    //     int cursum = 0;

    //     for(int i=0; i<arr.length; i++){
    //         cursum = cursum + arr[i];
    //         if(cursum < 0){
    //             cursum = 0;
    //         }
    //         maxsum = Math.max(cursum, maxsum);
    //     }
    //     System.out.println("Max subarray sum is: " + maxsum);
    // }


    public static void main(String[] args) {
        // int arr[] = {1,-2,6,-1,3};
        //sum(arr);

        int arr[] = {1,-2,6,-1,3};
        prefixsum(arr);

        // int arr[] = {-2, -3, 4, -1, -2, 1, 5, -3};
        // kadanes(arr);    // kadane's algorithm
    }
}