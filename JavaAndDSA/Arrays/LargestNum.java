public class LargestNum {

    public static int large(int nums[]){
        int large = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (large < nums[i]) {
                large = nums[i];
            }
        }
        return large;
    }

    public static void main(String[] args) {
        int nums[] = {1, 2, 6, 3, 5};
        System.out.println("Largest number is " + large(nums));
    }
}
